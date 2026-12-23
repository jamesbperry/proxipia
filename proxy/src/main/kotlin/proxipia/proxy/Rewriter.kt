package proxipia.proxy

import org.jsoup.Jsoup
import org.jsoup.nodes.Entities
import java.net.URLEncoder
import kotlin.math.roundToInt

class Rewriter(private val maxImageWidth: Int) {

    fun rewriteBody(simplifiedHtml: String, ruleSite: String? = null, editPath: String? = null): String {
        val doc = Jsoup.parseBodyFragment(simplifiedHtml)
        doc.outputSettings().prettyPrint(false).charset(Charsets.UTF_8).escapeMode(Entities.EscapeMode.xhtml)

        for (mark in doc.select("a[data-rule]")) {
            val rule = mark.attr("data-rule")
            mark.removeAttr("data-rule")
            if (ruleSite == null || editPath == null) { mark.remove(); continue }
            mark.attr("href", "/rules/add?site=${enc(ruleSite)}&rule=${enc(rule)}&back=${enc(editPath)}")
        }
        for (a in doc.select("a[href]")) {
            if (a.attr("href").startsWith("/rules/add?")) continue
            val proxied = ProxyPath.fromTargetUrl(a.attr("href"))
            if (proxied != null) a.attr("href", proxied) else a.unwrap()
        }
        for (form in doc.select("form")) {
            val proxied = ProxyPath.fromTargetUrl(form.attr("action"))
            if (proxied != null) form.attr("action", proxied) else form.unwrap()
        }
        for (img in doc.select("img")) {
            val src = img.attr("src")
            if (ProxyPath.fromTargetUrl(src) == null) { img.remove(); continue }
            val shownW = img.attr("data-w").toDoubleOrNull() ?: 0.0
            val shownH = img.attr("data-h").toDoubleOrNull() ?: 0.0
            img.removeAttr("data-w").removeAttr("data-h")
            val w = if (shownW >= 1) minOf(shownW.roundToInt(), maxImageWidth) else maxImageWidth
            img.attr("src", "/img?w=$w&u=" + URLEncoder.encode(src, Charsets.UTF_8))
            if (shownW >= 1 && shownH >= 1) {
                img.attr("width", w.toString())
                img.attr("height", maxOf(1, (shownH * w / shownW).roundToInt()).toString())
            }
            img.attr("border", "0")
            if (w > INLINE_IMAGE_WIDTH) {
                val block = img.parent()?.takeIf { it.normalName() == "a" && it.childNodeSize() == 1 } ?: img
                if (block.previousSibling() != null && block.previousElementSibling()?.normalName() != "br") block.before("<br>")
                if (block.nextSibling() != null && block.nextElementSibling()?.normalName() != "br") block.after("<br>")
            }
        }
        return doc.body().html()
    }

    fun page(title: String, targetUrl: String, simplifiedHtml: String, edit: Boolean = false): String {
        val path = ProxyPath.fromTargetUrl(targetUrl) ?: "/"
        if (!edit) {
            return wrap(
                title,
                rewriteBody(simplifiedHtml) +
                    "\n<hr>\n<a href=\"/\">Proxipia</a> | <a href=\"/edit$path\">Clean up</a> | " +
                    "<a href=\"/rules\">Rules</a> | " + escape(targetUrl),
            )
        }
        val site = RuleStore.siteOf(RuleStore.hostOf(targetUrl))
        return wrap(
            "Clean up: $title",
            "<b>Clean up.</b> Tap an [x] to hide that block on ${escape(site)} from now on. " +
                "<a href=\"$path\">Done</a> | <a href=\"/rules\">Rules</a>\n<hr>\n" +
                rewriteBody(simplifiedHtml, site, "/editnow$path") +
                "\n<hr>\n<a href=\"$path\">Done</a>",
        )
    }

    private fun enc(s: String) = URLEncoder.encode(s, Charsets.UTF_8)

    companion object {
        const val INLINE_IMAGE_WIDTH = 100

        fun escape(s: String): String =
            s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;")

        fun wrap(title: String, body: String, head: String = ""): String =
            "<html><head><title>${escape(title)}</title>$head</head>\n<body>\n$body\n</body></html>\n"

        fun waitPage(workingPath: String): String = wrap(
            "Proxipia: cleaning up",
            """<center>
<img src="/mascot.gif" width="${Mascot.WIDTH}" height="${Mascot.HEIGHT}" alt="A puzzled light bulb"><br>
<b>It looks like you're trying to hide some junk.</b><br>
Hunting for banners. One moment...<br>
<a href="$workingPath">Continue</a> if nothing happens.
</center>""",
            head = "\n<meta http-equiv=\"refresh\" content=\"1;url=$workingPath\">",
        )

        fun startPage(): String = wrap(
            "Proxipia",
            """<h1>Proxipia</h1>
<form action="/go" method="get">
Address or search:<br>
<input type="text" name="url" size="30">
<input type="submit" value="Go">
</form>""",
        )

        fun rulesPage(rules: List<Rule>, message: String? = null): String {
            val list = if (rules.isEmpty()) "<p>No rules yet. Open a page and choose Clean up.</p>" else
                "<ul>\n" + rules.joinToString("\n") {
                    val q = "site=" + URLEncoder.encode(it.site, Charsets.UTF_8) + "&amp;rule=" + URLEncoder.encode(it.rule, Charsets.UTF_8)
                    "<li><b>${escape(it.site)}</b> ${escape(it.rule)} <a href=\"/rules/remove?$q\">[remove]</a></li>"
                } + "\n</ul>"
            return wrap(
                "Proxipia: rules",
                """<h1>Clean-up rules</h1>
${message?.let { "<p><b>${escape(it)}</b></p>" } ?: ""}$list
<h2>Add a rule</h2>
<form action="/rules/add" method="get">
Site (or * for all):<br>
<input type="text" name="site" size="24"><br>
CSS selector, or :text(a phrase):<br>
<input type="text" name="rule" size="30">
<input type="submit" value="Add">
</form>
<hr>
<a href="/">Proxipia</a>""",
            )
        }

        fun errorPage(targetUrl: String, message: String): String = wrap(
            "Proxipia: error",
            "<h1>Could not load page</h1>\n<p>${escape(targetUrl)}</p>\n<p>${escape(message)}</p>\n<hr>\n<a href=\"/\">Proxipia</a>",
        )
    }
}
