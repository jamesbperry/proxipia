package proxipia.proxy

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class ProxyPathTest {
    @Test fun pathBecomesTargetUrl() {
        assertEquals("https://www.foo.com/bar?baz=true", ProxyPath.toTargetUrl("/https/www.foo.com/bar?baz=true"))
        assertEquals("http://example.com/", ProxyPath.toTargetUrl("/http/example.com"))
        assertEquals("https://example.com/a/b/", ProxyPath.toTargetUrl("/https/example.com/a/b/"))
        assertEquals("https://example.com/?q=1", ProxyPath.toTargetUrl("/https/example.com?q=1"))
        assertEquals("https://example.com/s?u=http://x/y", ProxyPath.toTargetUrl("/https/example.com/s?u=http://x/y"))
    }

    @Test fun nonProxyPathsAreRejected() {
        assertNull(ProxyPath.toTargetUrl("/"))
        assertNull(ProxyPath.toTargetUrl("/favicon.ico"))
        assertNull(ProxyPath.toTargetUrl("/ftp/example.com/x"))
        assertNull(ProxyPath.toTargetUrl("/https/"))
    }

    @Test fun targetUrlBecomesPath() {
        assertEquals("/https/www.foo.com/bar?baz=true", ProxyPath.fromTargetUrl("https://www.foo.com/bar?baz=true"))
        assertEquals("/http/example.com/", ProxyPath.fromTargetUrl("HTTP://example.com"))
        assertEquals("/https/example.com/?q=1", ProxyPath.fromTargetUrl("https://example.com?q=1"))
        assertEquals("/https/example.com/a", ProxyPath.fromTargetUrl("https://example.com/a#section"))
        assertNull(ProxyPath.fromTargetUrl("mailto:someone@example.com"))
        assertNull(ProxyPath.fromTargetUrl("javascript:void(0)"))
    }

    @Test fun aPlaceInThePageIsDroppedAndAnApplicationsAddressKept() {
        assertEquals("https://example.com/a", ProxyPath.withoutAnchor("https://example.com/a#section"))
        assertEquals("https://example.com/a?b=c", ProxyPath.withoutAnchor("https://example.com/a?b=c#top"))
        assertEquals("https://example.com/a", ProxyPath.withoutAnchor("https://example.com/a"))
        assertEquals("https://example.com/app/#year=2026&book=174", ProxyPath.withoutAnchor("https://example.com/app/#year=2026&book=174"))
        assertEquals("https://example.com/#/inbox", ProxyPath.withoutAnchor("https://example.com/#/inbox"))
        assertEquals("https://example.com/#!/a", ProxyPath.withoutAnchor("https://example.com/#!/a"))
    }

    @Test fun roundTrip() {
        val url = "https://example.com/a/b?c=d&e=f"
        assertEquals(url, ProxyPath.toTargetUrl(ProxyPath.fromTargetUrl(url)!!))
    }

    @Test fun typedInputIsResolved() {
        assertEquals("http://example.com/x", ProxyPath.resolveInput(" http://example.com/x "))
        assertEquals("https://example.com", ProxyPath.resolveInput("example.com"))
        assertEquals("https://www.bing.com/search?q=apple+newton", ProxyPath.resolveInput("apple newton"))
        assertEquals("https://www.bing.com/search?q=newton", ProxyPath.resolveInput("newton"))
    }
}
