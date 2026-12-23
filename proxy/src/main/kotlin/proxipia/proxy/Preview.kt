package proxipia.proxy

import java.awt.Color
import java.awt.Font
import java.awt.RenderingHints
import java.awt.font.LineBreakMeasurer
import java.awt.font.TextAttribute
import java.awt.image.BufferedImage
import java.text.AttributedString

// Draws a Newton page roughly as the app lays it out, for working on site scripts without
// a Newton: the same widths, type sizes and picture treatment, in a Mac font. It is a
// likeness, not the app: line breaks and heights differ a little.
object Preview {
    const val SCREEN = 320
    private const val MARGIN = 4
    private const val BODY = 10
    private const val MAX_PICTURE_HEIGHT = 360
    private const val SCALE = 2

    private fun font(kind: Int, flags: Int, serif: Boolean = false): Font {
        var points = BODY
        var style = Font.PLAIN
        when (kind) {
            NewtonPage.H1 -> { points = 18; style = Font.BOLD }
            NewtonPage.H2 -> { points = 14; style = Font.BOLD }
            NewtonPage.H3 -> { points = 12; style = Font.BOLD }
        }
        if (flags and 1 != 0) style = style or Font.BOLD
        if (flags and 2 != 0) style = style or Font.ITALIC
        return Font(if (flags and 8 != 0) "Monaco" else if (serif) "Times New Roman" else "Geneva", style, if (serif) points + 1 else points)
    }

    private fun gapBefore(kind: Int) = when (kind) {
        NewtonPage.H1, NewtonPage.H2 -> 8
        NewtonPage.H3 -> 6
        NewtonPage.ITEM -> 2
        else -> 4
    }

    // The whole page as strips of at most stripHeight Newton pixels, each drawn twice the size.
    fun draw(page: NewtonPage, picture: (String) -> BufferedImage?, gamma: Double = 1.5, stripHeight: Int = 700, maxStrips: Int = 4): List<BufferedImage> {
        val tall = BufferedImage(SCREEN, stripHeight * maxStrips, BufferedImage.TYPE_INT_RGB)
        val g = tall.createGraphics()
        g.color = Color.WHITE
        g.fillRect(0, 0, tall.width, tall.height)
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_OFF)
        g.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_OFF)
        var y = 2
        val right = SCREEN - MARGIN
        for (b in page.blocks) {
            if (y > tall.height) break
            y += if (b.continues) 0 else gapBefore(b.kind)
            when {
                b.kind == NewtonPage.RULE -> { g.color = Color.GRAY; g.drawLine(MARGIN, y, right, y); y += 1 }
                b.kind == NewtonPage.IMAGE && b.src != null -> {
                    val room = right - MARGIN
                    var w = if (b.width in 1 until room) b.width else room
                    if (w < 16) w = 16
                    var h = if (b.width > 0 && b.height > 0) b.height * w / b.width else 0
                    if (h > MAX_PICTURE_HEIGHT) { w = w * MAX_PICTURE_HEIGHT / h; h = MAX_PICTURE_HEIGHT }
                    if (h < 1) h = 40
                    val source = runCatching { picture(b.src!!) }.getOrNull()
                    val x = if (b.center) MARGIN + (room - w) / 2 else MARGIN
                    if (source != null) {
                        val (gray, gw, gh) = Images.toGray(source, w)
                        val levels = Images.dither16(Images.brighten(gray, gamma), gw, gh)
                        for (py in 0 until gh) for (px in 0 until gw) {
                            if (y + py >= tall.height) break
                            val v = levels[py * gw + px] * 17
                            tall.setRGB(x + px, y + py, (v shl 16) or (v shl 8) or v)
                        }
                        h = gh
                    } else {
                        g.color = Color.LIGHT_GRAY
                        g.drawRect(x, y, w - 1, h - 1)
                    }
                    y += h + 2
                }
                b.rows != null -> for (row in b.rows!!) {
                    y = text(g, row.joinToString("  |  ") { it.text }, emptyList(), emptyList(), NewtonPage.PARA, MARGIN, y, right, false, false)
                }
                else -> y = text(g, b.text.toString(), b.runs, b.links, b.kind, MARGIN + if (b.kind == NewtonPage.QUOTE) 14 else 0, y, right, b.serif, b.center)
            }
        }
        g.dispose()
        val used = minOf(y + 6, tall.height)
        val strips = ArrayList<BufferedImage>()
        var top = 0
        while (top < used) {
            val h = minOf(stripHeight, used - top)
            val out = BufferedImage(SCREEN * SCALE, h * SCALE, BufferedImage.TYPE_INT_RGB)
            val og = out.createGraphics()
            og.drawImage(tall.getSubimage(0, top, SCREEN, h), 0, 0, SCREEN * SCALE, h * SCALE, null)
            og.dispose()
            strips += out
            top += h
        }
        return strips
    }

    private fun text(g: java.awt.Graphics2D, t: String, runs: List<IntArray>, links: List<IntArray>, kind: Int, left: Int, top: Int, right: Int, serif: Boolean, center: Boolean): Int {
        if (t.isEmpty()) return top
        val a = AttributedString(t)
        a.addAttribute(TextAttribute.FONT, font(kind, 0, serif))
        var at = 0
        for (run in runs) {
            val end = minOf(t.length, at + run[0])
            if (end > at) {
                a.addAttribute(TextAttribute.FONT, font(kind, run[1], serif), at, end)
                if (run[1] and (4 or 16) != 0) a.addAttribute(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON, at, end)
            }
            at = end
        }
        g.color = Color.BLACK
        var y = top
        for (line in lineRanges(t)) {
            if (line.first >= line.second) { y += g.getFontMetrics(font(kind, 0)).height; continue }
            val m = LineBreakMeasurer(a.getIterator(null, line.first, line.second), g.fontRenderContext)
            while (m.position < line.second) {
                val layout = m.nextLayout((right - left).toFloat())
                y += layout.ascent.toInt() + 1
                layout.draw(g, if (center) left + (right - left - layout.advance) / 2 else left.toFloat(), y.toFloat())
                y += layout.descent.toInt() + layout.leading.toInt() + 1
            }
        }
        return y
    }

    private fun lineRanges(t: String): List<Pair<Int, Int>> {
        val out = ArrayList<Pair<Int, Int>>()
        var start = 0
        for (i in t.indices) if (t[i] == '\r' || t[i] == '\n') { out += start to i; start = i + 1 }
        out += start to t.length
        return out
    }
}
