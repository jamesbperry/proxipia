package proxipia.proxy

import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.withCharset
import io.ktor.server.application.Application
import io.ktor.server.application.ApplicationCall
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.request.uri
import io.ktor.server.response.header
import io.ktor.server.response.respondBytes
import io.ktor.server.response.respondRedirect
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.routing
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.future.await
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import java.awt.image.BufferedImage
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.time.Duration
import java.util.Collections
import kotlin.system.exitProcess

// Whether a connection from this address may use the proxy.
fun Config.allows(address: String?): Boolean {
    if (clients.isEmpty() || address == null) return clients.isEmpty()
    val plain = address.removePrefix("/").removePrefix("::ffff:")
    return plain in clients || runCatching { java.net.InetAddress.getByName(plain).isLoopbackAddress }.getOrDefault(false)
}

data class Config(
    val host: String = "127.0.0.1",
    val port: Int = 8080,
    val viewportWidth: Int = 480,
    val maxImageWidth: Int = 300,
    val newtonPort: Int = 8081,
    // "edge" or "chrome": the installed browser, with a profile of its own, that every
    // page is read through (see bin/browser).
    val browser: String = "edge",
    val attachUrl: String = "http://127.0.0.1:9222",
    // Addresses that may use the proxy besides this Mac itself; empty lets anyone in.
    val clients: List<String> = emptyList(),
    // The key the Newton app must prove it has; no file there, no key asked for.
    val keyFile: String = System.getProperty("user.home") + "/.proxipia/key",
    val newKey: Boolean = false,
    val noKey: Boolean = false,
    // Site scripts: pages laid out by hand for the Newton (SiteScripts.kt).
    val sitesDir: java.io.File = java.io.File("sites"),
    val rulesFile: String = System.getProperty("user.home") + "/.proxipia/rules.txt",
) {
    companion object {
        const val USAGE = """Usage: proxy [options]
  --host ADDR         address to listen on (default 127.0.0.1; use 0.0.0.0 to serve the network)
  --port N            port to listen on (default 8080)
  --viewport N        page layout width in pixels (default 480)
  --image-width N     widest image to send, in pixels (default 300)
  --newton-port N     port for the Newton app (default 8081; 0 turns it off)
  --edge, --chrome    the installed browser every page is read through: Microsoft Edge
                      (the default) or Google Chrome. It runs out of sight with a
                      profile of its own (see bin/browser)
  --attach URL        where that browser listens (default http://127.0.0.1:9222)
  --allow-client ADDR only this Mac and this address may use the proxy (repeatable)
  --new-key           make a new key for the Newton app, print it, and ask for it from
                      then on (kept in ~/.proxipia/key; --key-file FILE to move it)
  --no-key            do not ask for the key this time
  --rules FILE        clean-up rules file (default ~/.proxipia/rules.txt)"""

        fun parse(args: Array<String>): Config {
            var c = Config()
            var i = 0
            fun value(): String = args.getOrNull(++i) ?: fail("missing value for ${args[i - 1]}")
            while (i < args.size) {
                when (args[i]) {
                    "--host" -> c = c.copy(host = value())
                    "--port" -> c = c.copy(port = value().toIntOrNull() ?: fail("--port needs a number"))
                    "--viewport" -> c = c.copy(viewportWidth = value().toIntOrNull() ?: fail("--viewport needs a number"))
                    "--image-width" -> c = c.copy(maxImageWidth = value().toIntOrNull() ?: fail("--image-width needs a number"))
                    "--newton-port" -> c = c.copy(newtonPort = value().toIntOrNull() ?: fail("--newton-port needs a number"))
                    "--chrome" -> c = c.copy(browser = "chrome")
                    "--edge" -> c = c.copy(browser = "edge")
                    "--attach" -> c = c.copy(attachUrl = value())
                    "--allow-client" -> c = c.copy(clients = c.clients + value())
                    "--new-key" -> c = c.copy(newKey = true)
                    "--no-key" -> c = c.copy(noKey = true)
                    "--key-file" -> c = c.copy(keyFile = value())
                    "--rules" -> c = c.copy(rulesFile = value())
                    // For building the Newton app: writes the mascot as NewtonScript and stops.
                    "--write-mascot" -> { java.io.File(value()).writeText(Mascot.newtonScript()); exitProcess(0) }
                    "-h", "--help" -> { println(USAGE); exitProcess(0) }
                    else -> fail("unknown option ${args[i]}")
                }
                i++
            }
            return c
        }

        private fun fail(message: String): Nothing {
            System.err.println("$message\n$USAGE")
            exitProcess(2)
        }
    }
}

class ImageService(private val renderer: Renderer) {
    private val http = HttpClient.newBuilder()
        .followRedirects(HttpClient.Redirect.NORMAL)
        .connectTimeout(Duration.ofSeconds(10))
        .build()
    private val cache = Collections.synchronizedMap(
        object : LinkedHashMap<String, ByteArray>(64, 0.75f, true) {
            override fun removeEldestEntry(eldest: MutableMap.MutableEntry<String, ByteArray>) = size > 200
        },
    )

    suspend fun gif(url: String, width: Int): ByteArray {
        val key = "$width $url"
        cache[key]?.let { return it }
        return withContext(Dispatchers.Default) { Images.toNewtonGif(load(url), width) }.also { cache[key] = it }
    }

    suspend fun load(url: String): BufferedImage {
        if (url.startsWith(InlinePictures.PREFIX)) {
            val data = InlinePictures.dataFor(url) ?: error("that picture is no longer kept")
            return Images.decode(renderer.rasterize(data)) ?: error("not an image Proxipia can decode")
        }
        val request = HttpRequest.newBuilder(URI(url))
            .timeout(Duration.ofSeconds(20))
            .header("User-Agent", "Mozilla/5.0 (Macintosh) Proxipia")
            .header("Accept", "image/png,image/jpeg,image/gif;q=0.9,*/*;q=0.5")
            .build()
        val body = http.sendAsync(request, HttpResponse.BodyHandlers.ofByteArray()).await().body()
        return withContext(Dispatchers.Default) { Images.decode(body) }
            ?: Images.decode(renderer.rasterize(url))
            ?: error("not an image Proxipia can decode")
    }
}

private val htmlType = ContentType.Text.Html.withCharset(Charsets.ISO_8859_1)

private suspend fun ApplicationCall.html(page: String, status: HttpStatusCode = HttpStatusCode.OK) =
    respondBytes(Latin1.encode(page).toByteArray(Charsets.ISO_8859_1), htmlType, status)

fun Application.proxipia(config: Config, renderer: Renderer, images: ImageService, rules: RuleStore) {
    val rewriter = Rewriter(config.maxImageWidth)
    val log = environment.log

    suspend fun servePage(call: ApplicationCall, target: String, edit: Boolean) {
        try {
            val started = System.currentTimeMillis()
            val active = rules.forHost(RuleStore.hostOf(target))
            val rendered = renderer.render(
                target,
                removeSelectors = active.filter { it.phrase == null }.map { it.rule },
                removePhrases = active.mapNotNull { it.phrase },
                edit = edit,
            )
            val page = rewriter.page(rendered.title, rendered.url, rendered.html, edit)
            log.info("${System.currentTimeMillis() - started} ms, ${page.length} chars, ${active.size} rules: $target")
            call.html(page)
        } catch (e: Exception) {
            log.warn("page failed: $target: ${e.message}")
            call.html(Rewriter.errorPage(target, e.message?.lineSequence()?.firstOrNull() ?: e.toString()), HttpStatusCode.BadGateway)
        }
    }

    intercept(io.ktor.server.application.ApplicationCallPipeline.Plugins) {
        if (!config.allows(context.request.local.remoteAddress)) {
            context.respondBytes("Not for this address.".toByteArray(), ContentType.Text.Plain, HttpStatusCode.Forbidden)
            finish()
        }
    }

    routing {
        // For working on site scripts, from this Mac only: reads a page and writes into the
        // folder given a picture of it as the browser drew it (real.png), the plain HTML made
        // from it (page.html) and a likeness of the Newton's screen (newton-1.png, ...).
        // general=1 leaves site scripts out, to compare.
        get("/_dev/snap") {
            val from = runCatching { java.net.InetAddress.getByName(call.request.local.remoteAddress) }.getOrNull()
            val target = call.request.queryParameters["u"].orEmpty()
            val out = java.io.File(call.request.queryParameters["out"].orEmpty())
            if (from?.isLoopbackAddress != true || ProxyPath.fromTargetUrl(target) == null || !out.isDirectory) {
                call.respondBytes("needs u= and out= (a folder), from this Mac".toByteArray(), ContentType.Text.Plain, HttpStatusCode.BadRequest)
                return@get
            }
            val q = call.request.queryParameters
            // script= is a script file to use for this page whatever its @match lines say;
            // quick=1 leaves out the pictures of the page, which take most of the time.
            val quick = q["quick"] == "1"
            val given = q["script"]?.let { java.io.File(it) }?.takeIf { it.isFile }?.let { SiteScripts.Script(it.name, it.readText()) }
            val started = System.currentTimeMillis()
            // The user's clean-up rules apply as they do for a reader, with any given as
            // rule= to try one before it is saved.
            val tried = q.getAll("rule").orEmpty().mapNotNull { Rule.parse("*##$it") }
            val active = rules.forHost(RuleStore.hostOf(target)) + tried
            val rendered = renderer.render(
                target, general = q["general"] == "1", shot = !quick, with = given, seen = true,
                removeSelectors = active.filter { it.phrase == null }.map { it.rule }, removePhrases = active.mapNotNull { it.phrase },
            )
            val millis = System.currentTimeMillis() - started
            val page = NewtonPage.from(rendered.title, rendered.url, rendered.html, false, config.maxImageWidth)
            out.listFiles { f -> f.name.startsWith("newton-") && f.name.endsWith(".png") }?.forEach { it.delete() }
            rendered.shot?.let { java.io.File(out, "real.png").writeBytes(it) }
            java.io.File(out, "page.html").writeText(rendered.html)
            java.io.File(out, "outline.txt").writeText(SiteCheck.outline(page.blocks))
            java.io.File(out, "seen.txt").writeText(rendered.seen.orEmpty())
            val missing = SiteCheck.missing(rendered.seen.orEmpty(), rendered.html, q["least"]?.toIntOrNull() ?: 30)
            java.io.File(out, "missing.txt").writeText(missing.lost.joinToString("\n"))
            val pictures = HashMap<String, java.awt.image.BufferedImage?>()
            var strips = emptyList<java.awt.image.BufferedImage>()
            if (!quick) {
                for (b in page.blocks) b.src?.let { src -> if (src !in pictures) pictures[src] = runCatching { images.load(src) }.getOrNull() }
                strips = withContext(Dispatchers.Default) { Preview.draw(page, { pictures[it] }) }
                strips.forEachIndexed { i, strip -> javax.imageio.ImageIO.write(strip, "png", java.io.File(out, "newton-${i + 1}.png")) }
            }
            val kinds = page.blocks.groupingBy { it.kind }.eachCount()
            val summary = buildString {
                append("by: ${rendered.by ?: "general extraction"}")
                if (rendered.by != null) append(" (${rendered.scriptMillis} ms)")
                append("\n")
                rendered.scriptError?.let {
                    if (it.startsWith(Renderer.DECLINED)) append("${it.removePrefix(Renderer.DECLINED).trim()} returned null for this page and left it to the general extraction\n")
                    else append("SCRIPT FAILED: $it\n")
                }
                if (active.isNotEmpty() && rendered.by == null) append("rules: ${active.joinToString(", ") { it.rule }}\n")
                append("title: ${rendered.title}\nurl: ${rendered.url}\n")
                append("blocks: ${page.blocks.size} (${(kinds[NewtonPage.H1] ?: 0) + (kinds[NewtonPage.H2] ?: 0) + (kinds[NewtonPage.H3] ?: 0)} headings, " +
                    "${kinds[NewtonPage.PARA] ?: 0} paragraphs, ${kinds[NewtonPage.IMAGE] ?: 0} pictures), parts: ${page.partCount}, ${millis} ms in all\n")
                if (!quick) append("pictures drawn: ${pictures.size} (${pictures.values.count { it == null }} failed), strips: ${strips.size}\n")
                SiteCheck.warnings(page.blocks, scripted = rendered.by != null).forEach { append("! $it\n") }
                append("text: ${missing.percent}% of what a reader sees is here; ${missing.lost.size} of ${missing.lines} lines are missing\n")
                val show = q["show"]?.toIntOrNull() ?: 12
                missing.lost.take(show).forEach { append("  - ${if (it.length > 140) it.take(137) + "..." else it}\n") }
                if (show in 1 until missing.lost.size) append("  (the $show longest; all ${missing.lost.size} are in missing.txt, and what the reader sees is in seen.txt)\n")
            }
            call.respondBytes(summary.toByteArray(), ContentType.Text.Plain)
        }

        get("/rules") { call.html(Rewriter.rulesPage(rules.all())) }

        get("/rules/add") {
            val q = call.request.queryParameters
            val rule = Rule.parse(q["site"].orEmpty() + "##" + q["rule"].orEmpty())
                ?: return@get call.html(Rewriter.rulesPage(rules.all(), "A rule needs a site and a selector."))
            rules.add(rule)
            // Open-redirect guard.
            val back = q["back"]?.takeIf { it.startsWith("/") && !it.startsWith("//") }
            call.respondRedirect(back ?: "/rules")
        }

        get("/rules/remove") {
            val q = call.request.queryParameters
            Rule.parse(q["site"].orEmpty() + "##" + q["rule"].orEmpty())?.let { rules.remove(it) }
            call.respondRedirect("/rules")
        }

        get("/mascot.gif") {
            call.response.header("Cache-Control", "max-age=86400")
            call.respondBytes(Mascot.gif, ContentType.Image.GIF)
        }

        get("/edit/{path...}") {
            val path = call.request.uri.removePrefix("/edit")
            if (ProxyPath.toTargetUrl(path) == null)
                return@get call.html(Rewriter.errorPage(call.request.uri, "Not a Proxipia address."), HttpStatusCode.NotFound)
            call.html(Rewriter.waitPage("/editnow" + Rewriter.escape(path)))
        }

        get("/editnow/{path...}") {
            val target = ProxyPath.toTargetUrl(call.request.uri.removePrefix("/editnow"))
                ?: return@get call.html(Rewriter.errorPage(call.request.uri, "Not a Proxipia address."), HttpStatusCode.NotFound)
            servePage(call, target, edit = true)
        }

        get("/") { call.html(Rewriter.startPage()) }

        get("/go") {
            val typed = call.request.queryParameters["url"].orEmpty()
            if (typed.isBlank()) return@get call.respondRedirect("/")
            call.respondRedirect(ProxyPath.fromTargetUrl(ProxyPath.resolveInput(typed)) ?: "/")
        }

        get("/img") {
            val url = call.request.queryParameters["u"].orEmpty()
            val width = (call.request.queryParameters["w"]?.toIntOrNull() ?: config.maxImageWidth)
                .coerceIn(1, config.maxImageWidth)
            if (ProxyPath.fromTargetUrl(url) == null) return@get call.html(Rewriter.errorPage(url, "Not an image address."), HttpStatusCode.BadRequest)
            try {
                val gif = images.gif(url, width)
                call.response.header("Cache-Control", "max-age=3600")
                call.respondBytes(gif, ContentType.Image.GIF)
            } catch (e: Exception) {
                log.warn("image failed: $url: ${e.message}")
                call.html(Rewriter.errorPage(url, e.message ?: e.toString()), HttpStatusCode.BadGateway)
            }
        }

        get("{path...}") {
            val target = ProxyPath.toTargetUrl(call.request.uri)
                ?: return@get call.html(Rewriter.errorPage(call.request.uri, "Not a Proxipia address."), HttpStatusCode.NotFound)
            servePage(call, target, edit = false)
        }

        post("{path...}") {
            call.html(
                Rewriter.errorPage(call.request.uri, "Forms that post data are not supported yet."),
                HttpStatusCode.NotImplemented,
            )
        }
    }
}

fun main(args: Array<String>) {
    val config = Config.parse(args)
    // Every page is read through an installed browser; bin/browser starts it, out of
    // sight, if it is not running.
    val renderer = Renderer(
        config.viewportWidth,
        attachUrl = config.attachUrl,
        sites = SiteScripts(config.sitesDir),
        startBrowser = {
            println("Proxipia: starting the browser (bin/browser ${config.browser} --hidden)")
            runCatching { ProcessBuilder("bin/browser", config.browser, "--hidden").inheritIO().start().waitFor() == 0 }.getOrDefault(false)
        },
    )
    Runtime.getRuntime().addShutdownHook(Thread { runCatching { renderer.close() } })
    println("Proxipia: pages are read through the browser at ${config.attachUrl}")
    if (config.clients.isNotEmpty()) println("Proxipia: only this Mac and ${config.clients.joinToString()} may connect")
    println("Proxipia: looking for the browser...")
    runBlocking { renderer.warmUp() }
    val images = ImageService(renderer)
    val rules = RuleStore(java.nio.file.Path.of(config.rulesFile))
    if (config.newtonPort > 0) {
        val keyPath = java.nio.file.Path.of(config.keyFile)
        if (config.newKey) {
            println("Proxipia: new key for the Newton app. Write it in Prefs there, under Key:\n\n    ${SharedKey.create(keyPath)}\n")
        }
        val key = if (config.noKey) null else SharedKey.load(keyPath)
        println(if (key != null) "Proxipia: the Newton port asks for the key in ${config.keyFile}" else "Proxipia: the Newton port asks for no key")
        NewtonServer(NewtonService(config, renderer, images, rules), key) { config.allows(it) }.start(config.host, config.newtonPort)
        println("Proxipia: Newton app port ${config.host}:${config.newtonPort}")
    }
    println("Proxipia: listening on http://${config.host}:${config.port}/")
    embeddedServer(Netty, port = config.port, host = config.host) {
        proxipia(config, renderer, images, rules)
    }.start(wait = true)
}
