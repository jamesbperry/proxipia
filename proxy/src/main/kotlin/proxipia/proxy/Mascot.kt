package proxipia.proxy

import java.awt.BasicStroke
import java.awt.Color
import java.awt.RenderingHints
import java.awt.geom.Ellipse2D
import java.awt.geom.Line2D
import java.awt.geom.Path2D
import java.awt.geom.QuadCurve2D
import java.awt.image.BufferedImage
import kotlin.math.cos
import kotlin.math.sin

object Mascot {
    const val WIDTH = 128
    const val HEIGHT = 160

    val gif: ByteArray by lazy { Images.toNewtonGif(draw(), WIDTH) }

    // The same drawing as NewtonScript, for the Newton app to carry in its package
    // (newton/src/mascot.ns; see `proxy --write-mascot`): a bitmap in 16 grays, in the form
    // the app is sent its pictures in.
    // Half the size of the drawing: it sits in the middle of a 320-pixel screen.
    const val NEWTON_WIDTH = WIDTH / 2
    const val NEWTON_HEIGHT = HEIGHT / 2

    fun newtonScript(): String {
        val bitmap = Images.toNewtonBitmap(draw(), NEWTON_WIDTH, NEWTON_HEIGHT)
        val bits = ((bitmap["colorData"] as Map<*, *>)["cBits"] as NsofBinary).bytes
        val hex = bits.joinToString("") { "%02X".format(it.toInt() and 0xFF) }.chunked(96).joinToString("\n") { "\t\t\"$it\"" }
        return "// The mascot shown while a page is on its way. Made by `bin/proxy --write-mascot`\n" +
            "// from Mascot.kt; do not edit by hand.\n" +
            "ProxMascot := {\n\tbounds: {left: 0, top: 0, right: $NEWTON_WIDTH, bottom: $NEWTON_HEIGHT},\n" +
            "\tcolorData: {bitDepth: 4, cBits: MakeBinaryFromHex(\n" + hex.replace("\"\n\t\t\"", "\" &\n\t\t\"") + ", 'cbits)},\n};\n"
    }

    fun draw(): BufferedImage {
        val img = BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB)
        val g = img.createGraphics()
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON)
        g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE)
        g.color = Color.WHITE
        g.fillRect(0, 0, WIDTH, HEIGHT)
        val ink = Color(0x11, 0x11, 0x11)
        fun round(w: Float) = BasicStroke(w, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND)

        g.color = ink
        for (i in 0..5) {
            val a = Math.toRadians(205.0 + i * 26.0)
            val near = 45.0 + (i % 2) * 3
            g.stroke = round(if (i % 2 == 0) 5f else 4f)
            g.draw(Line2D.Double(CX + cos(a) * near, CY + sin(a) * near, CX + cos(a) * (near + 10), CY + sin(a) * (near + 10)))
        }

        val wire = Path2D.Double()
        for (deg in 150..410 step 5) {
            val a = Math.toRadians(deg.toDouble())
            val x = CX + cos(a) * R
            val y = CY + sin(a) * R
            if (deg == 150) wire.moveTo(x, y) else wire.lineTo(x, y)
        }
        wire.quadTo(80.0, 98.0, 74.0, 106.0)
        wire.quadTo(48.0, 106.0, 52.0, 112.0)
        wire.quadTo(80.0, 114.0, 76.0, 120.0)
        wire.quadTo(50.0, 121.0, 54.0, 127.0)
        wire.quadTo(76.0, 129.0, 72.0, 134.0)
        wire.quadTo(60.0, 135.0, 63.0, 140.0)
        for ((width, shade) in listOf(9f to ink, 5.5f to Color(0x88, 0x88, 0x88), 2f to Color(0xDD, 0xDD, 0xDD))) {
            g.stroke = round(width)
            g.color = shade
            g.draw(wire)
        }
        val dot = Ellipse2D.Double(57.0, 146.0, 12.0, 12.0)
        g.color = Color(0x88, 0x88, 0x88)
        g.fill(dot)
        g.color = ink
        g.stroke = round(2.5f)
        g.draw(dot)

        for (x in listOf(37.0, 67.0)) {
            val eye = Ellipse2D.Double(x, 54.0, 24.0, 30.0)
            g.color = Color.WHITE
            g.fill(eye)
            g.color = ink
            g.stroke = round(2.5f)
            g.draw(eye)
            g.fill(Ellipse2D.Double(x + 11.0, 66.0, 10.0, 12.0))
            g.color = Color.WHITE
            g.fill(Ellipse2D.Double(x + 16.0, 68.0, 3.0, 3.0))
        }
        g.color = ink
        g.stroke = round(5f)
        g.draw(QuadCurve2D.Double(38.0, 50.0, 48.0, 44.0, 60.0, 48.0))
        g.draw(QuadCurve2D.Double(68.0, 43.0, 80.0, 36.0, 91.0, 43.0))
        g.dispose()
        return img
    }

    private const val CX = 64.0
    private const val CY = 62.0
    private const val R = 36.0
}
