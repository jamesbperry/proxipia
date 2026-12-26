package proxipia.proxy

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class NsofTest {
    private fun hex(v: Any?) = Nsof.encode(v).joinToString("") { "%02X".format(it) }

    @Test fun immediates() {
        assertEquals("020008", hex(2))
        assertEquals("0200FF000003FC", hex(255))
        assertEquals("0200FFFFFFFFFC", hex(-1))
        assertEquals("02001A", hex(true))
        assertEquals("020A", hex(null))
        assertEquals("020A", hex(false))
    }

    @Test fun stringsAreBigEndianWithATerminator() = assertEquals("020806004100E90000", hex("A\u00E9"))

    // The start of the worked example in Newton Formats, chapter 4.
    @Test fun frameMatchesAppleExample() = assertEquals(
        "0206" + "02" + "07046E616D65" + "070463617473" +
            "081A00570061006C00740065007200200053006D0069007400680000" + "0008",
        hex(linkedMapOf("name" to "Walter Smith", "cats" to 2)),
    )

    @Test fun repeatedSymbolsBecomeReferences() = assertEquals(
        "0205" + "02" + "0601" + "070161" + "0004" + "0601" + "0902" + "0008",
        hex(listOf(linkedMapOf("a" to 1), linkedMapOf("A" to 2))),
    )

    @Test fun referencesCountStringsAndArrays() = assertEquals(
        "0205" + "03" + "0802" + "0000" + "070178" + "0902",
        hex(listOf("", NsofSymbol("x"), NsofSymbol("x"))),
    )

    @Test fun binaryCarriesItsClass() =
        assertEquals("0203" + "02" + "070462697473" + "0102", hex(NsofBinary("bits", byteArrayOf(1, 2))))

    @Test fun integersOutsideNewtonRangeAreRefused() {
        assertFailsWith<IllegalArgumentException> { Nsof.encode(Nsof.MAX_INT + 1) }
    }
}

class CheckPageTest {
    @Test
    fun aRefusalFromACheckServiceIsACheck() {
        assertEquals(true, Renderer.isCheck(403, "<script src=\"https://ct.captcha-delivery.com/c.js\"></script>"))
        assertEquals(true, Renderer.isCheck(503, "<iframe src=\"https://challenges.cloudflare.com/x\">"))
    }

    @Test
    fun anOrdinaryPageIsNotACheck() {
        assertEquals(false, Renderer.isCheck(200, "<script src=\"https://www.google.com/recaptcha/api.js\"></script>"))
        assertEquals(false, Renderer.isCheck(403, "<h1>Forbidden</h1>"))
    }
}

class ClientsTest {
    @Test
    fun onlyListedClientsAndThisMacMayConnect() {
        val open = Config()
        assertEquals(true, open.allows("192.168.8.50"))
        val closed = Config(clients = listOf("192.168.8.50"))
        assertEquals(true, closed.allows("192.168.8.50"))
        assertEquals(true, closed.allows("127.0.0.1"))
        assertEquals(false, closed.allows("192.168.8.77"))
        assertEquals(false, closed.allows(null))
    }

    @Test
    fun startupSaysWhatToEnterInSettings() {
        assertEquals("Proxipia: in the Newton's Settings, enter Proxy address 10.0.0.5 and Port 5450", settingsLine(listOf("10.0.0.5 (en0)"), 5450))
        assertEquals(true, settingsLine(listOf("10.0.0.5 (en0)", "192.168.8.2 (en7)"), 5450).endsWith("    10.0.0.5 (en0)\n    192.168.8.2 (en7)"))
        assertEquals(true, settingsLine(emptyList(), 5450).contains("no network address"))
    }

    @Test
    fun theKeyAndTheNetworkAreTheDefault() {
        val plain = Config.parse(arrayOf())
        assertEquals(true, plain.keyed)
        assertEquals("0.0.0.0", plain.newtonHost)
        val local = Config.parse(arrayOf("--local"))
        assertEquals(false, local.keyed)
        assertEquals("127.0.0.1", local.newtonHost)
        val unsecure = Config.parse(arrayOf("--unsecure", "--host", "192.168.8.2"))
        assertEquals(false, unsecure.keyed)
        assertEquals("192.168.8.2", unsecure.newtonHost)
        assertEquals(null, Config.conflict(plain.copy(newKey = true)))
        assertEquals(null, plain.devPort)
        assertEquals(5449, Config.parse(arrayOf("--development")).devPort)
        assertEquals(5449, Config.parse(arrayOf("--development", "--local")).devPort)
        val moved = Config.parse(arrayOf("--development", "6000", "--local"))
        assertEquals(6000, moved.devPort)
        assertEquals(true, moved.local)
        assertEquals(true, Config.conflict(Config(port = 0)) != null)
        assertEquals(true, Config.conflict(Config(local = true, unsecure = true)) != null)
        assertEquals(true, Config.conflict(Config(local = true, host = "0.0.0.0")) != null)
        assertEquals(true, Config.conflict(Config(unsecure = true, newKey = true)) != null)
    }
}

class SharedKeyTest {
    private val key = SharedKey("K7MQ X3HF-2abc")

    // The same values as in newton/tests/logic.newt: the two sides must agree.
    @Test
    fun tagsMatchTheNewtonSide() {
        assertEquals("D792AF33CC5209266FFAB9B8843AB1DAD80E65FE", key.tag("proxy", "0011223344556677", "8899aabbccddeeff"))
        assertEquals(
            "4D981BD090F1C0229A71618D2D684DCCE1B94AF2",
            key.tag("newton", "0011223344556677", "8899aabbccddeeff", "go 1 https://example.com/"),
        )
    }

    // The same values as in newton/tests/logic.newt.
    @Test
    fun replyTagsMatchTheNewtonSide() {
        val request = "go 1 https://example.com/"
        fun tag(body: ByteArray) = key.replyTag("0011223344556677", "8899aabbccddeeff", request, body)
        assertEquals("94190BE55169B018CDE3E4C848759200E6E3BBBF", tag("abc".toByteArray()))
        assertEquals("80EFF7E68B4731C4F4F529353B68E3C6DA6F4A18", tag(ByteArray(300) { 'a'.code.toByte() }))
        assertEquals("96A05B1DB3ACB89F532282AE458DFFDB8F29D24A", tag(ByteArray(64) { 'a'.code.toByte() }))
    }

    @Test
    fun theReplyToAKeyedRequestIsTaggedOnceAndARefusalToo() {
        val handshake = Handshake(key)
        val body = byteArrayOf(2, 10, 9)
        assertNull(handshake.replyTag("go 1 x", body))        // no hello, nothing to tag with
        val mine = handshake.hello("0011223344556677").take(16)
        assertNull(handshake.replyTag("go 1 x", body))        // no request yet
        val line = "auth " + key.tag("newton", "0011223344556677", mine, "go 1 x") + " go 1 x"
        assertEquals("go 1 x", NewtonServer.request(line, handshake, keyed = true))
        val tag = key.replyTag("0011223344556677", mine, "go 1 x", body)
        assertEquals(tag, handshake.replyTag("go 1 x", body))
        assertNull(handshake.replyTag("go 1 x", body))
        // On the wire: the length, the tag, the bytes.
        val out = java.io.ByteArrayOutputStream()
        NewtonServer.send(body, "".byteInputStream(), out, tag)
        assertEquals("00000003$tag", String(out.toByteArray(), 0, 48, Charsets.US_ASCII))
        assertEquals(51, out.size())
        // A request that is refused still gets a tagged answer.
        val again = handshake.hello("0011223344556677").take(16)
        assertNull(NewtonServer.request("auth " + "0".repeat(40) + " go 1 y", handshake, keyed = true))
        assertEquals(key.replyTag("0011223344556677", again, "go 1 y", body), handshake.replyTag("go 1 y", body))
        // Without a key there is no tag.
        val open = Handshake(null)
        open.hello("0011223344556677")
        NewtonServer.request("auth ABC go 1 x", open, keyed = false)
        assertNull(open.replyTag("go 1 x", body))
    }

    @Test
    fun aRequestWithTheRightTagIsCarriedOutOnce() {
        val handshake = Handshake(key)
        val answer = handshake.hello("0011223344556677")
        val mine = answer.take(16)
        assertEquals(56, answer.length)
        assertEquals(key.tag("proxy", "0011223344556677", mine), answer.drop(16))
        val line = "auth " + key.tag("newton", "0011223344556677", mine, "go 1 caf\u00e9") + " go 1 caf\u00e9"
        assertEquals("go 1 caf\u00e9", NewtonServer.request(line, handshake, keyed = true))
        // The same line again: its random values are used up.
        assertNull(NewtonServer.request(line, handshake, keyed = true))
    }

    @Test
    fun withAKeyEverythingElseIsRefused() {
        val handshake = Handshake(key)
        assertNull(NewtonServer.request("go 1 https://example.com/", handshake, keyed = true))
        assertNull(NewtonServer.request("auth " + "0".repeat(40) + " go 1 x", handshake, keyed = true))
        handshake.hello("0011223344556677")
        assertNull(NewtonServer.request("auth " + "0".repeat(40) + " go 1 x", handshake, keyed = true))
        val other = SharedKey("another-key-entirely")
        val answer = handshake.hello("0011223344556677")
        val wrong = "auth " + other.tag("newton", "0011223344556677", answer.take(16), "go 1 x") + " go 1 x"
        assertNull(NewtonServer.request(wrong, handshake, keyed = true))
    }

    @Test
    fun withoutAKeyRequestsGoThroughAndHelloGetsNoTag() {
        val handshake = Handshake(null)
        assertEquals("go 1 x", NewtonServer.request("go 1 x", handshake, keyed = false))
        assertEquals("0".repeat(40), handshake.hello("0011223344556677").drop(16))
        assertEquals("go 1 x", NewtonServer.request("auth ABC go 1 x", handshake, keyed = false))
    }

    @Test
    fun newKeysAreLongEnoughAndDiffer() {
        val a = SharedKey.generate()
        assertEquals(24, a.length)
        assertEquals(false, a == SharedKey.generate())
        SharedKey(a)
    }
}

class PictureGammaTest {
    @Test
    fun theAppsTenthsBecomeAGammaFromOneToTwo() {
        assertEquals(1.0, NewtonServer.gamma(10))
        assertEquals(1.7, NewtonServer.gamma(17))
        assertEquals(2.0, NewtonServer.gamma(35))
        assertEquals(1.0, NewtonServer.gamma(3))
        assertEquals(1.5, NewtonServer.gamma(null))
    }
}

class SiteScriptsTest {
    private val script = """
        // A front page.
        // @match ^https://www\.example\.com/(\?.*)?$
        // @match ^https://www\.example\.com/section/
        (h) => null
    """.trimIndent()

    @Test
    fun aScriptIsChosenByItsMatchLines() {
        assertTrue(SiteScripts.matches(script, "https://www.example.com/"))
        assertTrue(SiteScripts.matches(script, "https://www.example.com/section/world"))
        assertFalse(SiteScripts.matches(script, "https://www.example.com/2026/story.html"))
        assertFalse(SiteScripts.matches("(h) => null", "https://www.example.com/"))
        assertFalse(SiteScripts.matches("// @match ^https://(broken", "https://broken/"))
    }

    @Test
    fun theScriptsInTheProjectTakeThePagesTheyAreFor() {
        // Each script says in its own header which addresses it takes and which it leaves.
        val sites = SiteScripts(java.io.File("../sites"))
        val scripts = sites.all()
        assertEquals(true, scripts.size >= 4)
        for (script in scripts) {
            val takes = SiteScripts.named(script.source, "sample") + SiteScripts.named(script.source, "takes")
            assertEquals(true, takes.isNotEmpty(), "${script.name} names no page it takes")
            for (url in takes) assertEquals(script.name, sites.forUrl(url)?.name, url)
            for (url in SiteScripts.named(script.source, "leaves")) assertEquals(null, sites.forUrl(url)?.name, url)
        }
        assertEquals(null, sites.forUrl("https://en.wikipedia.org/wiki/Apple_Newton")?.name)
    }

    @Test
    fun aScriptCanSetBlocksInSerifCentreThemAndLeaveHeadlineLinksPlain() {
        val html = "<div data-serif=\"1\"><img data-center=\"1\" data-block=\"1\" src=\"https://a.com/logo.png\" data-w=\"60\" data-h=\"10\">" +
            "<p data-center=\"1\">Monday</p><h2 data-plain-links=\"1\"><a href=\"https://a.com/1\">Head</a></h2><p>Body <a href=\"https://a.com/2\">link</a></p></div><p>After</p>"
        val blocks = NewtonPage.from("t", "https://a.com/", html).blocks
        assertEquals(listOf(NewtonPage.IMAGE, NewtonPage.PARA, NewtonPage.H2, NewtonPage.PARA, NewtonPage.PARA), blocks.map { it.kind })
        assertEquals(listOf(true, true, true, true, false), blocks.map { it.serif })
        assertEquals(listOf(true, true, false, false, false), blocks.map { it.center })
        // A small picture from a script is still a picture, not its alt text.
        assertEquals(60, blocks[0].width)
        // The headline can be tapped but is not underlined; the link in the text is.
        assertEquals(1, blocks[2].links.size)
        assertEquals(0, blocks[2].runs.sumOf { it[1] and NewtonPage.LINK })
        assertTrue(blocks[3].runs.any { it[1] and NewtonPage.LINK != 0 })
        assertEquals(1, blocks[0].toFrame()["f"])
        assertEquals(null, blocks[4].toFrame()["f"])
    }

    @Test
    fun picturesMadeInThePageAreGivenAnAddress() {
        val html = InlinePictures.takeOut("<img src=\"data:image/svg+xml;charset=utf-8,%3Csvg%3E\" data-w=\"10\">")
        val src = Regex("src=\"([^\"]+)\"").find(html)!!.groupValues[1]
        assertTrue(src.startsWith(InlinePictures.PREFIX))
        assertEquals("data:image/svg+xml;charset=utf-8,%3Csvg%3E", InlinePictures.dataFor(src))
        assertNotNull(ProxyPath.fromTargetUrl(src))
    }

    @Test
    fun aPageForTheNewtonIsOutlinedCheckedAndComparedWithWhatAReaderSees() {
        val html = "<h1>Head</h1><p>A first paragraph of some length, with <a href=\"https://a.com/1\">a link</a>.</p><hr><hr>" +
            "<img data-block=\"1\" src=\"https://a.com/p.jpg\" data-w=\"40\" data-h=\"40\"><p>A first paragraph of some length, with a link.</p>"
        val blocks = NewtonPage.from("t", "https://a.com/", html).blocks
        val outline = SiteCheck.outline(blocks).lines()
        assertEquals(true, outline[0].contains("H1") && outline[0].endsWith("Head"))
        assertEquals(true, outline[1].contains(" 1 ") && outline[1].contains("A first paragraph"))
        val warnings = SiteCheck.warnings(blocks).joinToString("\n")
        for (part in listOf("two rules together", "appear more than once", "a picture 40 wide"))
            assertEquals(true, warnings.contains(part), "$part in:\n$warnings")
        val missing = SiteCheck.missing("Head\nA first paragraph of some length, with a link.\nSomething the page says that we do not have at all.\nshort", html)
        assertEquals(listOf("Something the page says that we do not have at all."), missing.lost)
        assertEquals(2, missing.lines)
    }
}
