package proxipia.proxy

import java.awt.Color
import java.awt.GradientPaint
import java.awt.image.BufferedImage
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class ImagesTest {
    private fun gradient(w: Int, h: Int) = BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB).also {
        val g = it.createGraphics()
        g.paint = GradientPaint(0f, 0f, Color.RED, w.toFloat(), h.toFloat(), Color.BLUE)
        g.fillRect(0, 0, w, h)
        g.dispose()
    }

    @Test fun gifIsScaledDownAndUsesOnlySixteenGrays() {
        val gif = Images.toNewtonGif(gradient(600, 300), maxWidth = 300)
        assertEquals("GIF8", String(gif, 0, 4, Charsets.US_ASCII))
        val back = assertNotNull(Images.decode(gif))
        assertEquals(300, back.width)
        assertEquals(150, back.height)
        val seen = HashSet<Int>()
        for (y in 0 until back.height) for (x in 0 until back.width) {
            val p = back.getRGB(x, y)
            val r = (p shr 16) and 0xFF
            assertEquals(r, (p shr 8) and 0xFF)
            assertEquals(r, p and 0xFF)
            assertEquals(0, r % 17, "gray $r is not one of the 16 levels")
            seen += r
        }
        assertTrue(seen.size in 2..16, "levels used: $seen")
    }

    @Test fun smallImagesAreNotEnlarged() {
        val back = assertNotNull(Images.decode(Images.toNewtonGif(gradient(40, 20), maxWidth = 300)))
        assertEquals(40, back.width)
        assertEquals(20, back.height)
    }

    @Test fun transparencyBecomesWhite() {
        val clear = BufferedImage(10, 10, BufferedImage.TYPE_INT_ARGB)
        val back = assertNotNull(Images.decode(Images.toNewtonGif(clear, maxWidth = 300)))
        assertEquals(0xFFFFFF, back.getRGB(5, 5) and 0xFFFFFF)
    }

    @Test fun mascotIsAGifOfTheStatedSize() {
        val back = assertNotNull(Images.decode(Mascot.gif))
        assertEquals(Mascot.WIDTH, back.width)
        assertEquals(Mascot.HEIGHT, back.height)
    }

    @Test fun ditherKeepsAverageBrightness() {
        val w = 64
        val h = 64
        val levels = Images.dither16(IntArray(w * h) { 100 }, w, h)
        val average = levels.sumOf { it.toInt() * 17 }.toDouble() / levels.size
        assertTrue(average in 98.0..102.0, "average $average")
        assertTrue(levels.toSet().size > 1, "a value between two levels should use both")
    }

    @Test
    fun brighteningLiftsMidTonesAndKeepsBlackAndWhite() {
        val all = IntArray(256) { it }
        val lifted = Images.brighten(all, 1.5)
        assertEquals(0, lifted[0])
        assertEquals(255, lifted[255])
        assertEquals(161, lifted[128])
        assertEquals(true, (16..240).all { lifted[it] > it })
        assertEquals(true, (1..255).all { lifted[it] >= lifted[it - 1] })
        assertEquals(all.toList(), Images.brighten(all, 1.0).toList())
        assertEquals(true, Images.brighten(all, 0.7)[128] < 128)
    }
}
