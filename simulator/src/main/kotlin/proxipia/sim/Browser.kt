package proxipia.sim

import java.awt.Color
import java.awt.Font
import java.io.StringReader
import java.net.HttpURLConnection
import java.net.URI
import java.net.URLEncoder
import java.nio.charset.Charset
import javax.swing.BorderFactory
import javax.swing.JEditorPane
import javax.swing.JScrollPane
import javax.swing.ScrollPaneConstants
import javax.swing.text.Element
import javax.swing.text.View
import javax.swing.text.ViewFactory
import javax.swing.text.html.HTMLDocument
import javax.swing.text.html.HTMLEditorKit
import javax.swing.text.html.ImageView

data class Loaded(val url: String, val html: String, val status: Int)

object Http {
    fun get(url: String): Loaded {
        var current = url
        repeat(8) {
            val conn = URI(current).toURL().openConnection() as HttpURLConnection
            conn.instanceFollowRedirects = false
            conn.connectTimeout = 10_000
            conn.readTimeout = 90_000
            conn.setRequestProperty("User-Agent", "ProxipiaSimulator/0.1 (Newton 480x320x4)")
            val status = conn.responseCode
            val location = conn.getHeaderField("Location")
            if (status in 300..399 && location != null) {
                current = URI(current).resolve(location).toString()
                conn.disconnect()
                return@repeat
            }
            val charset = Regex("charset=([\\w-]+)", RegexOption.IGNORE_CASE).find(conn.contentType.orEmpty())
                ?.let { runCatching { Charset.forName(it.groupValues[1]) }.getOrNull() } ?: Charsets.ISO_8859_1
            val stream = if (status >= 400) conn.errorStream else conn.inputStream
            val body = stream?.use { it.readBytes() } ?: ByteArray(0)
            return Loaded(current, String(body, charset), status)
        }
        error("too many redirects")
    }
}

class BrowserView(syncImages: Boolean) {
    private val kit = object : HTMLEditorKit() {
        private val factory = object : HTMLFactory() {
            override fun create(elem: Element): View =
                super.create(elem).also { if (syncImages && it is ImageView) it.loadsSynchronously = true }
        }
        override fun getViewFactory(): ViewFactory = factory
    }

    val pane = JEditorPane().apply {
        isEditable = false
        editorKit = kit
        background = Color.WHITE
        font = Font(Font.SANS_SERIF, Font.PLAIN, 10)
        putClientProperty(JEditorPane.HONOR_DISPLAY_PROPERTIES, true)
        border = BorderFactory.createEmptyBorder(1, 2, 1, 2)
    }

    val scroll = JScrollPane(
        pane,
        ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS,
        ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER,
    ).apply {
        border = BorderFactory.createEmptyBorder()
        verticalScrollBar.unitIncrement = 12
    }

    init {
        kit.isAutoFormSubmission = false
        kit.styleSheet.addRule("body { font-family: SansSerif; font-size: 10pt; color: black; margin: 0 }")
        kit.styleSheet.addRule("h1 { font-size: 14pt; margin-top: 4px; margin-bottom: 2px }")
        kit.styleSheet.addRule("h2 { font-size: 12pt; margin-top: 4px; margin-bottom: 2px }")
        kit.styleSheet.addRule("h3, h4, h5, h6 { font-size: 10pt; margin-top: 3px; margin-bottom: 1px }")
        kit.styleSheet.addRule("p { margin-top: 3px; margin-bottom: 3px }")
        kit.styleSheet.addRule("a { color: black; text-decoration: underline }")
        kit.styleSheet.addRule("ul, ol { margin-top: 2px; margin-bottom: 2px; margin-left: 14px }")
    }

    fun show(page: Loaded) {
        val doc = kit.createDefaultDocument() as HTMLDocument
        doc.putProperty("IgnoreCharsetDirective", true)
        doc.base = URI(page.url).toURL()
        kit.read(StringReader(page.html), doc, 0)
        pane.document = doc
        pane.caretPosition = 0
    }

    companion object {
        fun encode(s: String): String = URLEncoder.encode(s, Charsets.UTF_8)
    }
}
