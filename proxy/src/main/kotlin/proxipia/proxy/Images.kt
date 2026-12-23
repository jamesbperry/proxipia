package proxipia.proxy

import java.awt.Color
import java.awt.Image
import java.awt.image.BufferedImage
import java.awt.image.IndexColorModel
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import javax.imageio.ImageIO
import kotlin.math.roundToInt

object Images {
    const val LEVELS = 16

    val palette: IndexColorModel = ByteArray(LEVELS) { (it * 17).toByte() }.let { IndexColorModel(4, LEVELS, it, it, it) }

    fun decode(bytes: ByteArray): BufferedImage? =
        try { ImageIO.read(ByteArrayInputStream(bytes)) } catch (e: Exception) { null }

    fun toGray(src: BufferedImage, maxWidth: Int): Triple<IntArray, Int, Int> {
        val w = minOf(src.width, maxOf(1, maxWidth))
        val h = maxOf(1, (src.height.toDouble() * w / src.width).roundToInt())
        val rgb = BufferedImage(w, h, BufferedImage.TYPE_INT_RGB)
        val g = rgb.createGraphics()
        g.color = Color.WHITE
        g.fillRect(0, 0, w, h)
        val scaled: Image = if (w == src.width) src else src.getScaledInstance(w, h, Image.SCALE_AREA_AVERAGING)
        g.drawImage(scaled, 0, 0, null)
        g.dispose()
        val gray = IntArray(w * h)
        for (y in 0 until h) for (x in 0 until w) {
            val p = rgb.getRGB(x, y)
            gray[y * w + x] = (((p shr 16) and 0xFF) * 299 + ((p shr 8) and 0xFF) * 587 + (p and 0xFF) * 114) / 1000
        }
        return Triple(gray, w, h)
    }

    // Lifts the mid-tones: photographs come out dark on the Newton's screen. Each gray
    // (0 black to 255 white) becomes 255 * (gray / 255) ^ (1 / gamma), so black and white
    // stay where they are and everything between gets lighter as gamma rises above 1.
    fun brighten(gray: IntArray, gamma: Double): IntArray {
        if (gamma == 1.0 || gamma <= 0.0) return gray
        val curve = IntArray(256) { (255.0 * Math.pow(it / 255.0, 1.0 / gamma)).roundToInt().coerceIn(0, 255) }
        return IntArray(gray.size) { curve[gray[it].coerceIn(0, 255)] }
    }

    fun dither16(gray: IntArray, w: Int, h: Int): ByteArray {
        val err = FloatArray(gray.size) { gray[it].toFloat() }
        val out = ByteArray(gray.size)
        for (y in 0 until h) for (x in 0 until w) {
            val i = y * w + x
            val old = err[i].coerceIn(0f, 255f)
            val level = (old / 17f).roundToInt().coerceIn(0, LEVELS - 1)
            out[i] = level.toByte()
            val e = old - level * 17
            if (x + 1 < w) err[i + 1] += e * 7 / 16
            if (y + 1 < h) {
                if (x > 0) err[i + w - 1] += e * 3 / 16
                err[i + w] += e * 5 / 16
                if (x + 1 < w) err[i + w + 1] += e * 1 / 16
            }
        }
        return out
    }

    fun toNewtonGif(src: BufferedImage, maxWidth: Int): ByteArray {
        val (gray, w, h) = toGray(src, maxWidth)
        val indexed = BufferedImage(w, h, BufferedImage.TYPE_BYTE_BINARY, palette)
        val levels = dither16(gray, w, h)
        val row = IntArray(w)
        for (y in 0 until h) {
            for (x in 0 until w) row[x] = levels[y * w + x].toInt()
            indexed.raster.setPixels(0, y, w, 1, row)
        }
        val out = ByteArrayOutputStream()
        check(ImageIO.write(indexed, "gif", out)) { "no GIF writer" }
        return out.toByteArray()
    }

    // Newton OS 2.1 gray bitmap: 16-byte header, rows padded to 4 bytes, 4 bits a pixel, 0 = white.
    fun toNewtonBitmap(
        src: BufferedImage,
        maxWidth: Int,
        maxHeight: Int = MAX_BITMAP_HEIGHT,
        gamma: Double = 1.0,
    ): Map<String, Any?> {
        val fit = if (src.height.toLong() * minOf(src.width, maxWidth) > maxHeight.toLong() * src.width)
            maxOf(1, src.width * maxHeight / src.height) else maxWidth
        val (gray, w, h) = toGray(src, fit)
        val levels = dither16(brighten(gray, gamma), w, h)
        val rowBytes = (w * 4 + 31) / 32 * 4
        val bits = ByteArray(16 + rowBytes * h)
        fun short(at: Int, v: Int) { bits[at] = (v shr 8).toByte(); bits[at + 1] = v.toByte() }
        short(4, rowBytes)
        short(12, h)
        short(14, w)
        for (y in 0 until h) for (x in 0 until w) {
            val ink = 15 - levels[y * w + x]
            val at = 16 + y * rowBytes + x / 2
            bits[at] = (bits[at].toInt() or if (x % 2 == 0) ink shl 4 else ink).toByte()
        }
        return linkedMapOf(
            "bounds" to linkedMapOf("left" to 0, "top" to 0, "right" to w, "bottom" to h),
            "colorData" to linkedMapOf("cBits" to NsofBinary("cbits", bits), "bitDepth" to 4),
        )
    }

    const val MAX_BITMAP_HEIGHT = 360
}
