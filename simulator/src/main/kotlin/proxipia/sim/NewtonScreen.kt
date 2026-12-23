package proxipia.sim

import java.awt.Component
import java.awt.Container
import java.awt.Dimension
import java.awt.Graphics
import java.awt.Graphics2D
import java.awt.RenderingHints
import java.awt.event.MouseAdapter
import java.awt.event.MouseEvent
import java.awt.event.MouseWheelEvent
import java.awt.image.BufferedImage
import javax.swing.JComponent
import javax.swing.RepaintManager
import javax.swing.SwingUtilities

object Newton {
    const val LONG_SIDE = 480
    const val SHORT_SIDE = 320
    const val GRAYS = 16

    fun quantize(img: BufferedImage) {
        val row = IntArray(img.width)
        for (y in 0 until img.height) {
            img.getRGB(0, y, img.width, 1, row, 0, img.width)
            for (x in row.indices) {
                val p = row[x]
                val lum = (((p shr 16) and 0xFF) * 299 + ((p shr 8) and 0xFF) * 587 + (p and 0xFF) * 114) / 1000
                val g = ((lum * (GRAYS - 1) + 127) / 255) * 17
                row[x] = (0xFF shl 24) or (g shl 16) or (g shl 8) or g
            }
            img.setRGB(0, y, img.width, 1, row, 0, img.width)
        }
    }

    fun capture(content: JComponent, w: Int, h: Int): BufferedImage {
        val img = BufferedImage(w, h, BufferedImage.TYPE_INT_RGB)
        val g = img.createGraphics()
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_OFF)
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF)
        g.color = java.awt.Color.WHITE
        g.fillRect(0, 0, w, h)
        val rm = RepaintManager.currentManager(content)
        val buffered = rm.isDoubleBufferingEnabled
        rm.isDoubleBufferingEnabled = false
        try { content.paint(g) } finally { rm.isDoubleBufferingEnabled = buffered }
        g.dispose()
        quantize(img)
        return img
    }

    fun magnify(img: BufferedImage, zoom: Int): BufferedImage {
        val out = BufferedImage(img.width * zoom, img.height * zoom, BufferedImage.TYPE_INT_RGB)
        val g = out.createGraphics()
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR)
        g.drawImage(img, 0, 0, out.width, out.height, null)
        g.dispose()
        return out
    }
}

class NewtonScreen(private val content: JComponent, landscape: Boolean, zoom: Int) : JComponent() {
    var zoom: Int = zoom; private set
    var logicalWidth = 0; private set
    var logicalHeight = 0; private set
    private val glass = object : JComponent() {}
    private var pressTarget: Component? = null

    init {
        layout = null
        add(glass)
        add(content)
        val mouse = object : MouseAdapter() {
            override fun mousePressed(e: MouseEvent) = forward(e)
            override fun mouseReleased(e: MouseEvent) = forward(e)
            override fun mouseClicked(e: MouseEvent) = forward(e)
            override fun mouseMoved(e: MouseEvent) = forward(e)
            override fun mouseDragged(e: MouseEvent) = forward(e)
            override fun mouseWheelMoved(e: MouseWheelEvent) = forward(e)
        }
        glass.addMouseListener(mouse)
        glass.addMouseMotionListener(mouse)
        glass.addMouseWheelListener(mouse)
        configure(landscape, zoom)
    }

    fun configure(landscape: Boolean, zoom: Int) {
        this.zoom = zoom.coerceIn(1, 8)
        logicalWidth = if (landscape) Newton.LONG_SIDE else Newton.SHORT_SIDE
        logicalHeight = if (landscape) Newton.SHORT_SIDE else Newton.LONG_SIDE
        val size = Dimension(logicalWidth * this.zoom, logicalHeight * this.zoom)
        preferredSize = size
        minimumSize = size
        maximumSize = size
        glass.setBounds(0, 0, size.width, size.height)
        content.setBounds(0, 0, logicalWidth, logicalHeight)
        layoutTree(content)
        revalidate()
        repaint()
    }

    override fun isOptimizedDrawingEnabled() = false

    override fun paint(g: Graphics) {
        val img = Newton.capture(content, logicalWidth, logicalHeight)
        val g2 = g as Graphics2D
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR)
        g2.drawImage(img, 0, 0, logicalWidth * zoom, logicalHeight * zoom, null)
    }

    fun click(logicalX: Int, logicalY: Int) {
        val x = logicalX * zoom + zoom / 2
        val y = logicalY * zoom + zoom / 2
        val now = System.currentTimeMillis()
        for ((id, mods) in listOf(
            MouseEvent.MOUSE_MOVED to 0,
            MouseEvent.MOUSE_PRESSED to MouseEvent.BUTTON1_DOWN_MASK,
            MouseEvent.MOUSE_RELEASED to 0,
            MouseEvent.MOUSE_CLICKED to 0,
        )) {
            val button = if (id == MouseEvent.MOUSE_MOVED) MouseEvent.NOBUTTON else MouseEvent.BUTTON1
            glass.dispatchEvent(MouseEvent(glass, id, now, mods, x, y, if (button == MouseEvent.NOBUTTON) 0 else 1, false, button))
        }
    }

    private fun forward(e: MouseEvent) {
        val lx = e.x / zoom
        val ly = e.y / zoom
        val dragging = e.id == MouseEvent.MOUSE_DRAGGED || e.id == MouseEvent.MOUSE_RELEASED
        val target = (if (dragging) pressTarget else null)
            ?: SwingUtilities.getDeepestComponentAt(content, lx, ly) ?: content
        if (e.id == MouseEvent.MOUSE_PRESSED) {
            pressTarget = target
            target.requestFocusInWindow()
        }
        val p = SwingUtilities.convertPoint(content, lx, ly, target)
        val copy: MouseEvent = if (e is MouseWheelEvent) {
            MouseWheelEvent(
                target, e.id, e.`when`, e.modifiersEx, p.x, p.y, e.xOnScreen, e.yOnScreen, e.clickCount,
                e.isPopupTrigger, e.scrollType, e.scrollAmount, e.wheelRotation, e.preciseWheelRotation,
            )
        } else {
            MouseEvent(
                target, e.id, e.`when`, e.modifiersEx, p.x, p.y, e.xOnScreen, e.yOnScreen, e.clickCount,
                e.isPopupTrigger, e.button,
            )
        }
        var receiver: Component = target
        if (e is MouseWheelEvent) {
            while (receiver.mouseWheelListeners.isEmpty() && receiver.parent != null && receiver !== content) receiver = receiver.parent
            copy.source = receiver
        }
        receiver.dispatchEvent(copy)
        if (e.id == MouseEvent.MOUSE_RELEASED) pressTarget = null
        glass.cursor = target.cursor
    }

    companion object {
        fun layoutTree(c: Component) {
            c.doLayout()
            if (c is Container) for (child in c.components) layoutTree(child)
        }

        // Else Swing repaints children unmagnified, straight to the window.
        fun installRepaintManager() {
            RepaintManager.setCurrentManager(object : RepaintManager() {
                override fun addDirtyRegion(c: JComponent, x: Int, y: Int, w: Int, h: Int) {
                    val screen = SwingUtilities.getAncestorOfClass(NewtonScreen::class.java, c) as NewtonScreen?
                    if (screen != null) super.addDirtyRegion(screen, 0, 0, screen.width, screen.height)
                    else super.addDirtyRegion(c, x, y, w, h)
                }
            })
        }
    }
}
