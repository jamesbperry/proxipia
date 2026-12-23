package proxipia.proxy

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class Latin1Test {
    @Test fun asciiIsUntouched() = assertEquals("<p>Hello & goodbye</p>", Latin1.encode("<p>Hello & goodbye</p>"))

    @Test fun typographyBecomesAscii() =
        assertEquals("\"It's\" - done...", Latin1.encode("\u201CIt\u2019s\u201D \u2014 done\u2026"))

    @Test fun latin1BecomesDecimalEntities() = assertEquals("caf&#233; &#169;", Latin1.encode("caf\u00E9 \u00A9"))

    @Test fun otherLettersLoseTheirAccents() = assertEquals("Dvorak, Zizek", Latin1.encode("Dvo\u0159ak, \u017Di\u017Eek"))

    @Test fun emojiAndUnknownScriptsNeverLeak() {
        val out = Latin1.encode("ok \uD83D\uDE00 \u4E2D\u6587 end")
        assertTrue(out.all { it.code < 128 }, out)
        assertEquals("ok  ?? end", out)
    }
}
