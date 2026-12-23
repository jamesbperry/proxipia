package proxipia.proxy

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class RewriterTest {
    private val rewriter = Rewriter(maxImageWidth = 300)

    @Test fun linksPointBackAtTheProxy() = assertEquals(
        """<p><a href="/https/example.com/a?b=c">go</a></p>""",
        rewriter.rewriteBody("""<p><a href="https://example.com/a?b=c">go</a></p>"""),
    )

    @Test fun nonWebLinksKeepOnlyTheirText() =
        assertEquals("<p>mail me</p>", rewriter.rewriteBody("""<p><a href="mailto:a@b.c">mail me</a></p>"""))

    @Test fun formsPointBackAtTheProxy() {
        val out = rewriter.rewriteBody("""<form action="https://example.com/search" method="get"><input type="text" name="q"></form>""")
        assertTrue("""action="/https/example.com/search"""" in out, out)
        assertTrue("""name="q"""" in out, out)
    }

    @Test fun wideImagesAreCappedAndKeepTheirShape() {
        val out = rewriter.rewriteBody("""<img src="https://example.com/a.jpg?x=1&y=2" alt="A" data-w="600" data-h="400">""")
        assertTrue("""src="/img?w=300&amp;u=https%3A%2F%2Fexample.com%2Fa.jpg%3Fx%3D1%26y%3D2"""" in out, out)
        assertTrue("""width="300"""" in out && """height="200"""" in out, out)
        assertFalse("data-w" in out, out)
    }

    @Test fun smallImagesKeepTheirSize() {
        val out = rewriter.rewriteBody("""<img src="https://example.com/a.png" data-w="120" data-h="60">""")
        assertTrue("/img?w=120&amp;u=" in out && """width="120"""" in out && """height="60"""" in out, out)
    }

    @Test fun largeImagesGetTheirOwnLine() {
        val out = rewriter.rewriteBody("""<p>before <a href="https://example.com/"><img src="https://example.com/a.png" data-w="250" data-h="100"></a> after</p>""")
        assertTrue(Regex("""before <br><a href="/https/example.com/"><img [^>]*></a><br> after""").containsMatchIn(out), out)
        val small = rewriter.rewriteBody("""<p>before <img src="https://example.com/a.png" data-w="40" data-h="40"> after</p>""")
        assertFalse("<br>" in small, small)
    }

    @Test fun imagesThatAreNotOnTheWebAreDropped() =
        assertEquals("<p>x</p>", rewriter.rewriteBody("""<p>x<img src="data:image/png;base64,AAAA"></p>"""))

    @Test fun cleanUpMarkersBecomeAddRuleLinks() {
        val html = """<a data-rule="#banner div.ad">[x #banner div.ad]</a> Buy now"""
        val out = rewriter.rewriteBody(html, ruleSite = "example.com", editPath = "/edit/https/example.com/a")
        assertTrue("""href="/rules/add?site=example.com&amp;rule=%23banner+div.ad&amp;back=%2Fedit%2Fhttps%2Fexample.com%2Fa"""" in out, out)
        assertFalse("data-rule" in out, out)
        assertEquals("Buy now", rewriter.rewriteBody(html).trim())
    }

    @Test fun cleanUpPageNamesTheSiteAndLinksBack() {
        val page = rewriter.page("T", "https://en.wikipedia.org/wiki/X", "<p>hi</p>", edit = true)
        assertTrue("on wikipedia.org from now on" in page, page)
        assertTrue("""<a href="/https/en.wikipedia.org/wiki/X">Done</a>""" in page, page)
    }

    @Test fun waitPageShowsTheMascotAndMovesOn() {
        val page = Rewriter.waitPage("/editnow/https/example.com/a?b=1")
        assertTrue("""<meta http-equiv="refresh" content="1;url=/editnow/https/example.com/a?b=1">""" in page, page)
        assertTrue("""<img src="/mascot.gif" width="128" height="160"""" in page, page)
        assertTrue("""<a href="/editnow/https/example.com/a?b=1">Continue</a>""" in page, page)
    }

    @Test fun pageHasTitleAndFooter() {
        val page = rewriter.page("A <b> title", "https://example.com/", "<p>hi</p>")
        assertTrue("<title>A &lt;b&gt; title</title>" in page, page)
        assertTrue("""<a href="/">Proxipia</a> | <a href="/edit/https/example.com/">Clean up</a> | <a href="/rules">Rules</a> | https://example.com/""" in page, page)
    }
}
