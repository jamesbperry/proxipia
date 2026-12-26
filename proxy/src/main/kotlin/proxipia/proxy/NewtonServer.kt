package proxipia.proxy

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import org.slf4j.LoggerFactory
import java.io.InputStream
import java.net.InetAddress
import java.net.ServerSocket
import java.net.Socket
import java.net.URLDecoder
import java.util.Collections
import kotlin.concurrent.thread

// The Newton app's requests, one text line each. Reply: a byte count as eight decimal
// digits, then that many bytes of one streamed frame, 2048 at a time: the app sends a
// "+" line for each further piece.
//   go PART TEXT     a page; TEXT is an address, search words, or a proxipia: link
//   edit PART URL    the same page in clean-up mode
//   img WIDTH URL    a picture as a Newton bitmap; WIDTH may be WIDTH,GAMMA with the
//                    gamma in tenths (10 to 20)
class NewtonService(
    private val config: Config,
    private val renderer: Renderer,
    private val images: ImageService,
    private val rules: RuleStore,
) {
    private val log = LoggerFactory.getLogger("proxipia.newton")
    private val pages = Collections.synchronizedMap(
        object : LinkedHashMap<String, NewtonPage>(16, 0.75f, true) {
            override fun removeEldestEntry(eldest: MutableMap.MutableEntry<String, NewtonPage>) = size > 12
        },
    )

    private val leads: MutableSet<String> = Collections.synchronizedSet(HashSet())

    suspend fun handle(line: String): Map<String, Any?> {
        val words = line.trim().split(Regex("\\s+"), limit = 3)
        val verb = words[0].lowercase()
        val number = words.getOrNull(1)?.substringBefore(',')?.toIntOrNull()
        val tenths = words.getOrNull(1)?.substringAfter(',', "")?.toIntOrNull()
        val rest = words.getOrNull(2).orEmpty().trim()
        return try {
            when {
                number == null || rest.isEmpty() -> NewtonPage.errorFrame("Proxipia did not understand the request.")
                verb == "go" && rest.startsWith(NewtonPage.HIDE_PREFIX) -> hide(rest)
                verb == "go" -> page(ProxyPath.resolveInput(rest), edit = false, part = number)
                verb == "edit" -> page(ProxyPath.resolveInput(rest), edit = true, part = number)
                verb == "img" -> picture(rest, number, NewtonServer.gamma(tenths))
                else -> NewtonPage.errorFrame("Proxipia did not understand the request.")
            }
        } catch (e: Exception) {
            log.warn("newton request failed: $line: ${e.message}")
            NewtonPage.errorFrame(NewtonServer.failure(e.message ?: e.toString()))
        }
    }

    private suspend fun hide(link: String): Map<String, Any?> {
        val q = link.removePrefix(NewtonPage.HIDE_PREFIX).split('&').associate {
            it.substringBefore('=') to URLDecoder.decode(it.substringAfter('=', ""), Charsets.UTF_8)
        }
        Rule.parse(q["site"].orEmpty() + "##" + q["rule"].orEmpty())?.let { rules.add(it) }
        val back = q["back"].orEmpty()
        if (ProxyPath.fromTargetUrl(back) == null) return NewtonPage.errorFrame("That clean-up link is broken.")
        return page(back, edit = true, part = 1)
    }

    // Part 0 reads the page afresh and replies with its opening alone if it has one
    // (NewtonPage.leadFrame); the part 1 after an opening reuses that reading. Any other
    // part 1 reads the page afresh.
    private suspend fun page(target: String, edit: Boolean, part: Int): Map<String, Any?> {
        val key = "$edit $target"
        if (part > 1 || (part == 1 && leads.remove(key))) pages[key]?.let { return it.toFrame(part) }
        val started = System.currentTimeMillis()
        val active = rules.forHost(RuleStore.hostOf(target))
        val rendered = renderer.render(
            target,
            removeSelectors = active.filter { it.phrase == null }.map { it.rule },
            removePhrases = active.mapNotNull { it.phrase },
            edit = edit,
        )
        val page = NewtonPage.from(rendered.title, rendered.url, rendered.html, edit, config.maxImageWidth)
        pages[key] = page
        pages["$edit ${rendered.url}"] = page
        log.info("${System.currentTimeMillis() - started} ms, ${page.blocks.size} blocks, ${page.partCount} parts: $target")
        leads.remove(key)
        leads.remove("$edit ${rendered.url}")
        if (part == 0) page.leadFrame()?.let { lead ->
            if (leads.size > 50) leads.clear()
            leads += key
            leads += "$edit ${rendered.url}"
            return lead
        }
        return page.toFrame(part)
    }

    private suspend fun picture(url: String, width: Int, gamma: Double): Map<String, Any?> {
        if (ProxyPath.fromTargetUrl(url) == null) return NewtonPage.errorFrame("Not a picture address.")
        val image = images.load(url)
        return withContext(Dispatchers.Default) {
            Images.toNewtonBitmap(image, width.coerceIn(16, config.maxImageWidth), gamma = gamma)
        }
    }
}

class NewtonServer(
    private val service: NewtonService,
    private val key: SharedKey? = null,
    private val allows: (String?) -> Boolean = { true },
    // --pair: hands the key to a Newton that asks with pair1 and pair2 (Pairing.kt).
    private val pairing: Pairing? = null,
) {
    private val log = LoggerFactory.getLogger("proxipia.newton")

    fun start(host: String, port: Int): ServerSocket {
        val server = ServerSocket(port, 16, InetAddress.getByName(host))
        thread(name = "newton-accept", isDaemon = true) {
            while (!server.isClosed) {
                val socket = try { server.accept() } catch (e: Exception) { break }
                if (!allows(socket.inetAddress?.hostAddress)) {
                    log.warn("newton connection refused from ${socket.inetAddress?.hostAddress}")
                    runCatching { socket.close() }
                    continue
                }
                thread(name = "newton-client", isDaemon = true) { serve(socket) }
            }
        }
        return server
    }

    private fun serve(socket: Socket) {
        try {
            socket.use {
                it.soTimeout = IDLE_MILLIS
                it.tcpNoDelay = true
                val input = it.getInputStream()
                val output = it.getOutputStream()
                var pending: String? = null
                val handshake = Handshake(key)
                val pair = pairing?.Session(it.inetAddress?.hostAddress ?: "an unknown address")
                while (true) {
                    val received = pending ?: readLine(input) ?: break
                    pending = null
                    // Pairing needs no key: it is how the Newton comes by it.
                    if (received.startsWith("pair1 ") || received.startsWith("pair2 ")) {
                        val rest = received.substring(6)
                        val answer = if (received.startsWith("pair1 ")) pair?.first(rest) ?: PairMath.NOT_PAIRING
                        else pair?.second(rest) ?: PairMath.REFUSED
                        log.info("newton pairing from ${it.inetAddress?.hostAddress}: ${received.take(5)}")
                        output.write(answer.toByteArray(Charsets.US_ASCII))
                        output.flush()
                        continue
                    }
                    if (received.startsWith("hello ")) {
                        output.write(handshake.hello(received.removePrefix("hello ")).toByteArray(Charsets.US_ASCII))
                        output.flush()
                        continue
                    }
                    val started = System.currentTimeMillis()
                    // With a key, only a request that proves it is carried out.
                    val line = request(received, handshake, key != null)
                    log.info("newton request from ${it.inetAddress.hostAddress}: ${line ?: "refused: " + received.take(40)}")
                    val reply = if (line == null) NewtonPage.errorFrame(REFUSED) else runBlocking { service.handle(line) }
                    val bytes = Nsof.encode(reply)
                    val kind = (reply as? Map<*, *>)?.get("error")?.let { e -> "error: ${e.toString().lineSequence().first()}" } ?: "ok"
                    val head = bytes.take(16).joinToString(" ") { b -> "%02X".format(b.toInt() and 0xFF) }
                    val tail = bytes.takeLast(8).joinToString(" ") { b -> "%02X".format(b.toInt() and 0xFF) }
                    log.info("newton reply: ${bytes.size} bytes after ${System.currentTimeMillis() - started} ms, $kind; first bytes $head; last bytes $tail")
                    // The reply to an "auth" request carries a tag of its own.
                    val tag = if (received.startsWith("auth ")) {
                        handshake.replyTag(received.removePrefix("auth ").substringAfter(' ', ""), bytes)
                    } else null
                    val (sent, next) = send(bytes, input, output, tag)
                    log.info("newton reply: sent $sent of ${bytes.size} bytes in ${System.currentTimeMillis() - started} ms" + if (sent < bytes.size) ", not finished" else "")
                    if (sent < bytes.size && next == null) break
                    pending = next
                }
            }
        } catch (e: Exception) {
            log.info("newton connection ended: ${e.message}")
        }
    }

    companion object {
        const val IDLE_MILLIS = 10 * 60 * 1000
        // Mid-tone lift in tenths, 10 (none) to 20: what an app that sends none gets.
        const val DEFAULT_GAMMA_TENTHS = 15
        // The browser's report begins "Error {"; only its net::ERR_ code and address matter.
        fun failure(message: String): String {
            val net = Regex("""net::ERR_([A-Z_]+) at (\S+)""").find(message)
                ?: return message.lineSequence().map { it.trim() }.firstOrNull { it.isNotEmpty() && it != "Error {" }
                    ?.removePrefix("message='")?.take(200) ?: "The page could not be read."
            val host = runCatching { java.net.URI(net.groupValues[2]).host }.getOrNull() ?: net.groupValues[2]
            return when (net.groupValues[1]) {
                "NAME_NOT_RESOLVED" -> "There is no site called $host. Check the address."
                "ABORTED", "CONNECTION_REFUSED", "CONNECTION_RESET", "CONNECTION_CLOSED", "ADDRESS_UNREACHABLE", "EMPTY_RESPONSE" ->
                    "$host did not answer. Check the address."
                "TIMED_OUT", "CONNECTION_TIMED_OUT" -> "$host took too long to answer."
                "INTERNET_DISCONNECTED", "NETWORK_CHANGED" -> "The Mac running the proxy is not on the internet."
                else -> "$host could not be read (${net.groupValues[1].lowercase().replace('_', ' ')})."
            }
        }

        fun gamma(tenths: Int?): Double = (tenths ?: DEFAULT_GAMMA_TENTHS).coerceIn(10, 20) / 10.0

        const val REFUSED = "This proxy asks for a key, and the request did not have the right one. Write the proxy's key in Settings, or start the proxy with --pair and tap Pair there."

        // Null to refuse. With a key, only "auth TAG REQUEST" with a tag that proves it passes.
        fun request(received: String, handshake: Handshake, keyed: Boolean): String? {
            if (received.startsWith("auth ")) {
                val tag = received.removePrefix("auth ").substringBefore(' ')
                val rest = received.removePrefix("auth ").substringAfter(' ', "")
                return if (handshake.allows(tag, rest) || !keyed) rest else null
            }
            return if (keyed) null else received
        }
        const val MAX_LINE = 4096

        // Fixed width, so the Newton reads the whole reply by byte count: reading the length
        // as a text line there lost bytes that arrived behind it.
        const val HEADER_DIGITS = 8

        // A whole picture sent at once stalled short of its end in Einstein, so the app asks
        // for each further piece with a "+" line. Must equal kChunkBytes in app.ns.
        const val CHUNK_BYTES = 2048
        const val MORE = "+"

        // Returns the bytes sent, and the line that ended sending early if the app asked for
        // something else. With a tag (SharedKey.replyTag, 40 hex digits) the header is length
        // then tag; the app checks it before reading anything in the bytes.
        fun send(bytes: ByteArray, input: InputStream, output: java.io.OutputStream, tag: String? = null): Pair<Int, String?> {
            output.write((bytes.size.toString().padStart(HEADER_DIGITS, '0') + tag.orEmpty()).toByteArray(Charsets.US_ASCII))
            var sent = 0
            while (true) {
                val n = minOf(CHUNK_BYTES, bytes.size - sent)
                output.write(bytes, sent, n)
                output.flush()
                sent += n
                if (sent >= bytes.size) return sent to null
                val line = readLine(input) ?: return sent to null
                if (line != MORE) return sent to line
            }
        }

        // A line ends at CR, LF or NUL: a Newton string may arrive with any of them.
        fun readLine(input: InputStream): String? {
            val sb = StringBuilder()
            while (true) {
                val b = input.read()
                if (b < 0) return if (sb.isEmpty()) null else sb.toString()
                if (b == 0 || b == 10 || b == 13) {
                    if (sb.isNotEmpty()) return sb.toString()
                } else if (sb.length < MAX_LINE) sb.append(b.toChar())
            }
        }
    }
}
