package proxipia.sim

import java.awt.BorderLayout
import java.awt.Color
import java.awt.FlowLayout
import java.awt.GraphicsEnvironment
import java.awt.GridBagLayout
import java.awt.image.BufferedImage
import java.io.File
import javax.imageio.ImageIO
import javax.swing.BorderFactory
import javax.swing.JButton
import javax.swing.JComboBox
import javax.swing.JFrame
import javax.swing.JLabel
import javax.swing.JPanel
import javax.swing.JScrollPane
import javax.swing.JTextField
import javax.swing.SwingUtilities
import javax.swing.Timer
import javax.swing.UIManager
import javax.swing.event.HyperlinkEvent
import javax.swing.text.html.FormSubmitEvent
import kotlin.concurrent.thread
import kotlin.system.exitProcess

const val USAGE = """Usage: sim [options]
  --proxy URL        the Proxipia proxy to browse through (default http://localhost:5449)
  --zoom N           magnification, 1 to 8 (default 2)
  --landscape        start at 480 x 320 instead of 320 x 480
  --url ADDRESS      page to open at start (an address, or words to search for)
  --snapshot FILE    do not open a window: load the page, write a PNG of the screen, and exit
  --full             with --snapshot, capture the whole page height, not one screen
  --selftest FILE    open the window, load the page, click at --click, write a PNG of the window, and exit
  --click X,Y        with --selftest, a point on the Newton screen in Newton pixels"""

data class Options(
    val proxy: String = "http://localhost:5449",
    val zoom: Int = 2,
    val landscape: Boolean = false,
    val url: String? = null,
    val snapshot: String? = null,
    val full: Boolean = false,
    val selftest: String? = null,
    val click: Pair<Int, Int>? = null,
)

fun parse(args: Array<String>): Options {
    var o = Options()
    var i = 0
    fun fail(message: String): Nothing { System.err.println("$message\n$USAGE"); exitProcess(2) }
    fun value(): String = args.getOrNull(++i) ?: fail("missing value for ${args[i - 1]}")
    while (i < args.size) {
        when (args[i]) {
            "--proxy" -> o = o.copy(proxy = value().trimEnd('/'))
            "--zoom" -> o = o.copy(zoom = value().toIntOrNull()?.takeIf { it in 1..8 } ?: fail("--zoom needs a number from 1 to 8"))
            "--landscape" -> o = o.copy(landscape = true)
            "--url" -> o = o.copy(url = value())
            "--snapshot" -> o = o.copy(snapshot = value())
            "--full" -> o = o.copy(full = true)
            "--selftest" -> o = o.copy(selftest = value())
            "--click" -> o = o.copy(click = value().split(",").mapNotNull { it.trim().toIntOrNull() }
                .takeIf { it.size == 2 }?.let { it[0] to it[1] } ?: fail("--click needs X,Y"))
            "-h", "--help" -> { println(USAGE); exitProcess(0) }
            else -> fail("unknown option ${args[i]}")
        }
        i++
    }
    return o
}

fun proxied(proxy: String, typed: String?): String = when {
    typed.isNullOrBlank() -> "$proxy/"
    typed.startsWith(proxy) -> typed
    else -> "$proxy/go?url=" + BrowserView.encode(typed)
}

fun snapshot(o: Options) {
    val page = Http.get(proxied(o.proxy, o.url))
    val w = if (o.landscape) Newton.LONG_SIDE else Newton.SHORT_SIDE
    var h = if (o.landscape) Newton.SHORT_SIDE else Newton.LONG_SIDE
    val view = BrowserView(syncImages = true)
    view.show(page)
    val content = if (o.full) view.pane else view.scroll
    // Swing builds form controls only inside a real window.
    val frame = JFrame().apply { isUndecorated = true; contentPane.layout = null; contentPane.add(content); pack() }
    fun arrange() {
        content.setBounds(0, 0, w, h)
        NewtonScreen.layoutTree(content)
    }
    arrange()
    if (o.full) {
        h = view.pane.preferredSize.height.coerceIn(h, 20_000)
        arrange()
    }
    // The first paint places form controls; discard it.
    Newton.capture(content, w, h)
    arrange()
    val img = Newton.magnify(Newton.capture(content, w, h), o.zoom)
    ImageIO.write(img, "png", File(o.snapshot!!))
    frame.dispose()
    println("${page.status} ${page.url}\n${w} x ${h} at ${o.zoom}x -> ${o.snapshot}")
}

class Window(private val o: Options) {
    private val view = BrowserView(syncImages = false)
    private val screen = NewtonScreen(view.scroll, o.landscape, o.zoom)
    private val address = JTextField(30)
    private val status = JLabel(" ")
    private val history = ArrayList<String>()
    private val frame = JFrame("Proxipia simulator")

    fun open() {
        val back = JButton("Back")
        val reload = JButton("Reload")
        val zoom = JComboBox(arrayOf("1x", "2x", "3x", "4x", "5x", "6x")).apply { selectedIndex = (o.zoom - 1).coerceIn(0, 5) }
        val shape = JComboBox(arrayOf("Portrait 320 x 480", "Landscape 480 x 320")).apply { selectedIndex = if (o.landscape) 1 else 0 }

        back.addActionListener { if (history.size > 1) { history.removeLast(); go(history.removeLast()) } }
        reload.addActionListener { history.removeLastOrNull()?.let { go(it) } }
        address.addActionListener { go(proxied(o.proxy, address.text.trim())) }
        val resize = { screen.configure(shape.selectedIndex == 1, zoom.selectedIndex + 1); fit() }
        zoom.addActionListener { resize() }
        shape.addActionListener { resize() }

        view.pane.addHyperlinkListener { e ->
            if (e is FormSubmitEvent) {
                if (e.method == FormSubmitEvent.MethodType.GET) {
                    go(e.url.toString().substringBefore('?') + "?" + e.data)
                } else status.text = "Forms that post data are not supported yet."
            } else if (e.eventType == HyperlinkEvent.EventType.ACTIVATED && e.url != null) {
                go(e.url.toString())
            } else if (e.eventType == HyperlinkEvent.EventType.ENTERED) {
                status.text = e.url?.toString() ?: " "
            } else if (e.eventType == HyperlinkEvent.EventType.EXITED) status.text = " "
        }

        val bar = JPanel(FlowLayout(FlowLayout.LEFT, 4, 4))
        listOf(back, reload, address, zoom, shape).forEach { bar.add(it) }
        val stage = JPanel(GridBagLayout()).apply {
            background = Color(0x55, 0x60, 0x58)
            border = BorderFactory.createEmptyBorder(12, 12, 12, 12)
            add(screen)
        }
        status.border = BorderFactory.createEmptyBorder(2, 6, 2, 6)
        frame.defaultCloseOperation = JFrame.EXIT_ON_CLOSE
        frame.contentPane.add(bar, BorderLayout.NORTH)
        frame.contentPane.add(JScrollPane(stage).apply { border = null }, BorderLayout.CENTER)
        frame.contentPane.add(status, BorderLayout.SOUTH)
        fit()
        frame.setLocationRelativeTo(null)
        frame.isVisible = true
        o.selftest?.let { file -> onFirstLoad = { selfTest(file, o.click) } }
        go(proxied(o.proxy, o.url))
    }

    private fun fit() {
        frame.pack()
        val max = GraphicsEnvironment.getLocalGraphicsEnvironment().maximumWindowBounds
        frame.setSize(minOf(frame.width + 4, max.width), minOf(frame.height + 4, max.height))
    }

    private fun selfTest(file: String, click: Pair<Int, Int>?) {
        fun dump() {
            val pane = frame.contentPane
            val img = BufferedImage(pane.width, pane.height, BufferedImage.TYPE_INT_RGB)
            val g = img.createGraphics()
            pane.paint(g)
            g.dispose()
            ImageIO.write(img, "png", File(file))
            println("selftest: ${address.text} -> $file")
            exitProcess(0)
        }
        fun later(ms: Int, action: () -> Unit) = Timer(ms) { action() }.apply { isRepeats = false; start() }
        later(1500) {
            if (click == null) dump() else {
                val before = history.size
                screen.click(click.first, click.second)
                later(300) {
                    Timer(200, null).apply {
                        var waited = 0
                        addActionListener {
                            waited += 200
                            if (history.size > before || waited > 60_000) { stop(); later(1500) { dump() } }
                        }
                        start()
                    }
                }
            }
        }
    }

    private var onFirstLoad: (() -> Unit)? = null
    private val refresh = Regex("""<meta\s+http-equiv="refresh"\s+content="(\d+);\s*url=([^"]+)"""", RegexOption.IGNORE_CASE)

    private fun go(url: String) {
        status.text = "Loading $url"
        address.text = url
        thread(isDaemon = true) {
            val started = System.currentTimeMillis()
            val result = runCatching { Http.get(url) }
            SwingUtilities.invokeLater {
                result.onSuccess { page ->
                    history += page.url
                    address.text = page.url
                    view.show(page)
                    screen.configure(screen.logicalWidth > screen.logicalHeight, screen.zoom)
                    status.text = "${page.html.length} bytes in ${System.currentTimeMillis() - started} ms"
                    refresh.find(page.html)?.let { m ->
                        val next = java.net.URI(page.url).resolve(m.groupValues[2].replace("&amp;", "&")).toString()
                        Timer((m.groupValues[1].toIntOrNull() ?: 0) * 1000) {
                            if (history.lastOrNull() == page.url) { history.removeLast(); go(next) }
                        }.apply { isRepeats = false; start() }
                        return@onSuccess
                    }
                    onFirstLoad?.let { onFirstLoad = null; it() }
                }.onFailure { status.text = "Failed: ${it.message}. Is the proxy running at ${o.proxy}?" }
            }
        }
    }
}

fun main(args: Array<String>) {
    val o = parse(args)
    UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName())
    if (o.snapshot != null) {
        System.setProperty("apple.awt.UIElement", "true")
        SwingUtilities.invokeAndWait { snapshot(o) }
        exitProcess(0)
    }
    System.setProperty("apple.awt.application.name", "Proxipia simulator")
    SwingUtilities.invokeLater {
        NewtonScreen.installRepaintManager()
        Window(o).open()
    }
}
