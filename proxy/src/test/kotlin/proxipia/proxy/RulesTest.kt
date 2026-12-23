package proxipia.proxy

import java.nio.file.Files
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class RulesTest {
    @Test fun linesAreParsed() {
        assertEquals(Rule("wikipedia.org", "#frb-inline"), Rule.parse(" Wikipedia.org## #frb-inline "))
        assertEquals("please donate", Rule.parse("*##:text(please donate)")!!.phrase)
        assertNull(Rule.parse("wikipedia.org###frb")!!.phrase)
        assertNull(Rule.parse("# a comment"))
        assertNull(Rule.parse("no separator"))
        assertNull(Rule.parse("##.orphan"))
    }

    @Test fun rulesCoverSubdomainsButNotLookalikes() {
        val rule = Rule("wikipedia.org", ".x")
        assertTrue(rule.appliesTo("wikipedia.org"))
        assertTrue(rule.appliesTo("en.m.Wikipedia.org"))
        assertFalse(rule.appliesTo("notwikipedia.org"))
        assertTrue(Rule("*", ".x").appliesTo("anything.example"))
    }

    @Test fun siteIsTheRegisteredDomain() {
        assertEquals("wikipedia.org", RuleStore.siteOf("en.m.wikipedia.org"))
        assertEquals("bbc.co.uk", RuleStore.siteOf("www.bbc.co.uk"))
        assertEquals("example.com", RuleStore.siteOf("example.com"))
        assertEquals("192.168.8.1", RuleStore.siteOf("192.168.8.1"))
        assertEquals("localhost", RuleStore.siteOf("localhost"))
    }

    @Test fun storeSavesAndReloads() {
        val file = Files.createTempDirectory("proxipia-rules").resolve("sub/rules.txt")
        val store = RuleStore(file)
        assertTrue(store.add(Rule("wikipedia.org", "#frb-inline")))
        assertFalse(store.add(Rule("wikipedia.org", "#frb-inline")), "duplicates are ignored")
        store.add(Rule("*", ":text(accept all cookies)"))
        store.add(Rule("example.com", "div.ad"))
        assertTrue(store.remove(Rule("example.com", "div.ad")))

        val reloaded = RuleStore(file)
        assertEquals(listOf(Rule("wikipedia.org", "#frb-inline"), Rule("*", ":text(accept all cookies)")), reloaded.all())
        assertEquals(2, reloaded.forHost("en.wikipedia.org").size)
        assertEquals(1, reloaded.forHost("example.com").size)
    }
}
