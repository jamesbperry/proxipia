package proxipia.proxy

import java.awt.image.BufferedImage
import java.io.ByteArrayInputStream
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class NewtonPageTest {
    private fun page(html: String, edit: Boolean = false) = NewtonPage.from("T", "https://example.com/a", html, edit)

    @Test fun blocksKeepKindsAndCollapseSpace() {
        val p = page("<h1> Big  news </h1><p>One <b>two</b>  three</p><ul><li>item</li></ul>")
        assertEquals(listOf(NewtonPage.H1, NewtonPage.PARA, NewtonPage.ITEM), p.blocks.map { it.kind })
        assertEquals(listOf("Big news", "One two three", "\u2022 item"), p.blocks.map { it.text.toString() })
    }

    @Test fun stylesCoverTheWholeText() {
        val b = page("<p>One <b>two <i>x</i></b> three</p>").blocks.single()
        assertEquals(listOf(4 to 0, 4 to 1, 1 to 3, 6 to 0), b.runs.map { it[0] to it[1] })
        assertEquals(b.text.length, b.runs.sumOf { it[0] })
    }

    @Test fun linksPointAtRealAddresses() {
        val p = page("""<p>See <a href="https://example.com/x#frag">this <b>page</b></a> or <a href="mailto:a@b.c">mail</a>.</p>""")
        val b = p.blocks.single()
        assertEquals("See this page or mail.", b.text.toString())
        assertEquals(listOf(listOf(4, 13, 0)), b.links.map { it.toList() })
        assertEquals(listOf("https://example.com/x"), p.hrefs)
        assertEquals(listOf(4, 0, 5, 16, 4, 17, 9, 0), b.toFrame()["s"])
    }

    @Test fun sameAddressIsListedOnce() {
        val p = page("""<p><a href="https://a.com/">a</a></p><p><a href="https://a.com/">b</a></p>""")
        assertEquals(1, p.hrefs.size)
        assertEquals(listOf(0, 1, 0), p.blocks[1].toFrame()["l"])
    }

    @Test fun plainBlocksOmitStylesAndLinks() {
        val f = page("<p>plain</p>").blocks.single().toFrame()
        assertNull(f["s"])
        assertNull(f["l"])
    }

    @Test fun lineBreaksSplitBlocksAndTrailingSpaceGoes() {
        val p = page("first <br>\nsecond<br>\n<br>\nthird ")
        assertEquals(listOf("first", "second", "third"), p.blocks.map { it.text.toString() })
        p.blocks.forEach { assertEquals(it.text.length, it.runs.sumOf { r -> r[0] }) }
    }

    @Test fun preformattedTextKeepsLines() {
        val b = page("<pre>a\n  b</pre>").blocks.single()
        assertEquals(NewtonPage.PRE, b.kind)
        assertEquals("a\r  b", b.text.toString())
    }

    @Test fun tableBecomesAGrid() {
        val t = page("<p>Before</p><table><tr><th>Name</th><th>Age</th></tr><tr><td>Kim <a href='https://e.com/k'>more</a></td><td>4</td></tr></table>").blocks[1]
        assertEquals(NewtonPage.TABLE, t.kind)
        assertEquals(2, t.columns)
        assertEquals(listOf(listOf("Name", "Age"), listOf("Kim more", "4")), t.rows!!.map { row -> row.map { it.text.toString() } })
        assertEquals(NewtonPage.BOLD, t.rows!![0][0].runs[0][1])
        assertEquals(listOf(4, 8, 0), t.rows!![1][0].links[0].toList())
        assertEquals(2, t.widths.size)
        val frame = t.toFrame()
        assertEquals(9, frame["k"])
        assertEquals(2, frame["n"])
        assertEquals(2, (frame["r"] as List<*>).size)
    }

    @Test fun wideTableRowsBecomeLines() {
        val cells = (1..13).joinToString("") { "<td>c$it</td>" }
        assertEquals(listOf((1..13).joinToString(" | ") { "c$it" }), page("<table><tr>$cells</tr></table>").blocks.map { it.text.toString() })
    }

    @Test fun tablesUpToTwelveColumnsStayGrids() {
        val cells = (1..8).joinToString("") { "<td>c$it</td>" }
        val blocks = page("<table>" + "<tr>$cells</tr>".repeat(12) + "</table>").blocks
        assertEquals(8, blocks[0].columns)
        // Forty cells to a block: five rows of eight.
        assertEquals(listOf(5, 5, 2), blocks.map { it.rows!!.size })
    }

    @Test fun replyGoesOutInPiecesTheAppAsksFor() {
        val bytes = ByteArray(5000) { (it % 251).toByte() }
        val out = java.io.ByteArrayOutputStream()
        val (sent, next) = NewtonServer.send(bytes, "+\r+\r".byteInputStream(), out)
        assertEquals(5000, sent)
        assertNull(next)
        assertEquals("00005000", out.toByteArray().take(8).map { it.toInt().toChar() }.joinToString(""))
        assertEquals(bytes.toList(), out.toByteArray().drop(8))
    }

    @Test fun anotherRequestEndsAReplyEarly() {
        val out = java.io.ByteArrayOutputStream()
        val (sent, next) = NewtonServer.send(ByteArray(5000), "+\rgo 1 x\r".byteInputStream(), out)
        assertEquals(4096, sent)
        assertEquals("go 1 x", next)
    }

    @Test fun oneColumnTableIsPlainText() =
        assertEquals(listOf(NewtonPage.PARA, NewtonPage.PARA), page("<table><tr><td>One</td></tr><tr><td>Two</td></tr></table>").blocks.map { it.kind })

    @Test fun picturesLeaveTheirTable() {
        val blocks = page("<table><tr><td>A</td><td>B</td></tr><tr><td colspan='2'><img src='https://e.com/p.png' data-w='200' data-h='100'></td></tr><tr><td>C</td><td>D</td></tr></table>").blocks
        assertEquals(listOf(NewtonPage.TABLE, NewtonPage.IMAGE, NewtonPage.TABLE), blocks.map { it.kind })
    }

    @Test fun longTablesAreCutIntoBlocks() {
        val rows = (1..25).joinToString("") { "<tr><td>a$it</td><td>b$it</td></tr>" }
        val blocks = page("<table>$rows</table>").blocks
        assertEquals(listOf(10, 10, 5), blocks.map { it.rows!!.size })
        assertEquals(listOf(false, true, true), blocks.map { it.continues })
    }

    @Test fun bigPicturesBecomeTheirOwnBlock() {
        val p = page("""<p>before <a href="https://example.com/"><img src="https://example.com/a.png" alt="A cat" data-w="600" data-h="400"></a> after</p>""")
        assertEquals(listOf("before", "[Picture: A cat]", "after"), p.blocks.map { it.text.toString() })
        val f = p.blocks[1].toFrame()
        assertEquals(NewtonPage.IMAGE, f["k"])
        assertEquals("https://example.com/a.png", f["src"])
        assertEquals(300, f["w"])
        assertEquals(200, f["h"])
        assertEquals(listOf(0, 16, 0), f["l"])
    }

    @Test fun smallPicturesBecomeTheirLabel() =
        assertEquals("x [logo] y", page("""<p>x <img src="https://example.com/a.png" alt="logo" data-w="40" data-h="40"> y</p>""").blocks.single().text.toString())

    @Test fun fancyCharactersAreMadePlain() =
        assertEquals("\"quoted\" - caf\u00E9...", page("<p>\u201Cquoted\u201D \u2014 caf\u00E9\u2026</p>").blocks.single().text.toString())

    @Test fun cleanUpMarksBecomeHideLinksOnlyInEditMode() {
        val html = """<a data-rule="#banner div.ad">[x #banner]</a> Buy now"""
        val edit = page(html, edit = true)
        assertEquals("proxipia:hide?site=example.com&rule=%23banner+div.ad&back=https%3A%2F%2Fexample.com%2Fa", edit.hrefs.single())
        assertTrue(page(html).hrefs.isEmpty())
    }

    @Test fun longPagesSplitIntoParts() {
        val p = page((1..30).joinToString("") { "<p>${"word ".repeat(100)}</p>" })
        assertEquals(5, p.partCount)
        val f = p.toFrame(2)
        assertEquals(2, f["part"])
        assertEquals(5, f["parts"])
        assertEquals(7, (f["blocks"] as List<*>).size)
        assertEquals(5, p.toFrame(99)["part"])
    }

    @Test fun emptyPagesSaySo() = assertEquals("(This page has no text.)", page("").blocks.single().text.toString())

    @Test fun pageFrameEncodes() {
        val bytes = Nsof.encode(page("<h1>Hi</h1><p>a <a href=\"https://a.com/\">b</a></p>").toFrame(1))
        assertEquals(2, bytes[0].toInt())
        assertEquals(6, bytes[1].toInt())
    }

    @Test fun bitmapHasHeaderAndPaddedRows() {
        val img = BufferedImage(10, 3, BufferedImage.TYPE_INT_RGB)
        for (y in 0 until 3) for (x in 0 until 10) img.setRGB(x, y, if (x == 0) 0x000000 else 0xFFFFFF)
        val f = Images.toNewtonBitmap(img, 300)
        assertEquals(mapOf("left" to 0, "top" to 0, "right" to 10, "bottom" to 3), f["bounds"])
        val data = (f["colorData"] as Map<*, *>)
        assertEquals(4, data["bitDepth"])
        val bits = (data["cBits"] as NsofBinary).bytes
        assertEquals(16 + 8 * 3, bits.size)
        assertEquals(listOf(0, 8, 0, 0, 0, 0, 0, 0, 0, 3, 0, 10), bits.slice(4 until 16).map { it.toInt() })
        assertEquals(0xF0, bits[16].toInt() and 0xFF)
        assertEquals(0, bits[17].toInt())
    }

    @Test fun tallPicturesAreScaledToFit() {
        val f = Images.toNewtonBitmap(BufferedImage(100, 4000, BufferedImage.TYPE_INT_RGB), 300, maxHeight = 600)
        assertEquals(mapOf("left" to 0, "top" to 0, "right" to 15, "bottom" to 600), f["bounds"])
    }

    @Test fun requestLinesEndAtAnyTerminator() {
        val input = ByteArrayInputStream("go 1 a b\r\nimg 300 x\u0000\n\nlast".toByteArray())
        assertEquals("go 1 a b", NewtonServer.readLine(input))
        assertEquals("img 300 x", NewtonServer.readLine(input))
        assertEquals("last", NewtonServer.readLine(input))
        assertNull(NewtonServer.readLine(input))
    }

    @Test fun repliesStartWithTheirLength() =
        assertEquals(listOf(48, 48, 48, 48, 48, 48, 48, 51, 2, 10, 9), java.io.ByteArrayOutputStream().also { NewtonServer.send(byteArrayOf(2, 10, 9), "".byteInputStream(), it) }.toByteArray().map { it.toInt() })

    @Test fun linksInsideAnApplicationKeepWhatFollowsTheHash() {
        // A page that redraws itself by the part after #: each such link is another page.
        val html = "<p><a href=\"https://example.com/app/#year=2026&book=1\">one</a> <a href=\"https://example.com/app/#year=2026&book=2\">two</a> " +
            "<a href=\"https://example.com/app/#top\">top</a></p>"
        val p = NewtonPage.from("T", "https://example.com/app/#year=2026&book=1", html)
        assertEquals(listOf("https://example.com/app/#year=2026&book=2", "https://example.com/app/"), p.hrefs)
    }

    @Test fun linksToThePageItselfAreDropped() {
        val p = page("""<p><a href="https://example.com/a#note">[1]</a> <a href="https://example.com/b">b</a></p>""")
        assertEquals(listOf("https://example.com/b"), p.hrefs)
        assertEquals(listOf(listOf(4, 5, 0)), p.blocks.single().links.map { it.toList() })
    }

    @Test fun eachPartListsOnlyItsOwnAddresses() {
        val p = page((1..30).joinToString("") { """<p><a href="https://example.com/$it">${"word ".repeat(100)}</a></p>""" })
        val f = p.toFrame(2)
        val hrefs = f["hrefs"] as List<*>
        assertEquals((8..14).map { "https://example.com/$it" }, hrefs)
        assertEquals(listOf(0, 499, 0), ((f["blocks"] as List<*>)[0] as Map<*, *>)["l"])
        assertEquals(listOf(0, 499, 6), ((f["blocks"] as List<*>)[6] as Map<*, *>)["l"])
    }

    @Test
    fun aPageThatBeginsWithAPhotographHasAnOpeningThatEndsAtIt() {
        val text = (1..12).joinToString("") { "<p>Paragraph $it</p>" }
        val logo = """<img data-block="1" src="https://a.com/logo.png" data-w="230" data-h="32">"""
        val photo = """<img data-block="1" src="https://a.com/photo.jpg" data-w="300" data-h="200">"""
        val lead = page("$logo<h1>Head</h1>$photo$text").leadFrame()!!
        // Part 0: the nameplate, the headline and the photograph, and nothing after it.
        assertEquals(0, lead["part"])
        val blocks = lead["blocks"] as List<*>
        assertEquals(listOf(NewtonPage.IMAGE, NewtonPage.H1, NewtonPage.IMAGE), blocks.map { (it as Map<*, *>)["k"] })
        assertEquals("https://a.com/photo.jpg", (blocks.last() as Map<*, *>)["src"])
        // Part 1 still begins with the same blocks.
        val first = page("$logo<h1>Head</h1>$photo$text").toFrame(1)["blocks"] as List<*>
        assertEquals(blocks, first.take(3))
        // No opening: no photograph, only a nameplate, a photograph far down, or little after it.
        assertEquals(null, page("<h1>Head</h1>$text").leadFrame())
        assertEquals(null, page("$logo<h1>Head</h1>$text").leadFrame())
        assertEquals(null, page("<h1>Head</h1>$text$photo$text").leadFrame())
        assertEquals(null, page("<h1>Head</h1>$photo<p>One</p>").leadFrame())
    }

    @Test
    fun aPageThatCouldNotBeReadIsExplainedInPlainWords() {
        val report = "Error {\n  message='net::ERR_ABORTED at https://redddit.com/r/x\n  name='Error\n  stack='Error: net::ERR_ABORTED at https://redddit.com/r/x\n"
        assertEquals("redddit.com did not answer. Check the address.", NewtonServer.failure(report))
        assertEquals("There is no site called nosuch.example. Check the address.",
            NewtonServer.failure("Error {\n  message='net::ERR_NAME_NOT_RESOLVED at https://nosuch.example/\n"))
        assertEquals("a.com could not be read (cert authority invalid).", NewtonServer.failure("net::ERR_CERT_AUTHORITY_INVALID at https://a.com/"))
        assertEquals("that picture is no longer kept", NewtonServer.failure("that picture is no longer kept"))
        assertEquals("Timeout 30000ms exceeded.", NewtonServer.failure("Error {\n  message='Timeout 30000ms exceeded.\n  name='TimeoutError\n"))
    }
}
