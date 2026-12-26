package proxipia.proxy

import java.net.URLEncoder

object ProxyPath {
    private val schemes = setOf("http", "https")
    private val absolute = Regex("^(https?)://([^/?#]+)(.*)$", RegexOption.IGNORE_CASE)

    fun toTargetUrl(pathAndQuery: String): String? {
        val parts = pathAndQuery.removePrefix("/").split("/", limit = 3)
        if (parts.size < 2) return null
        val (scheme, hostPart) = parts
        val host = hostPart.substringBefore('?')
        val hostQuery = hostPart.substringAfter('?', "").let { if (it.isEmpty()) "" else "?$it" }
        if (scheme !in schemes || host.isEmpty()) return null
        val rest = if (parts.size > 2) parts[2] else ""
        return "$scheme://$host/$rest$hostQuery"
    }

    fun fromTargetUrl(url: String): String? {
        val match = absolute.find(url.trim()) ?: return null
        val (scheme, host, rest) = match.destructured
        val tail = (if (rest.startsWith("/")) rest else "/$rest").substringBefore('#')
        return "/${scheme.lowercase()}/$host$tail"
    }

    // Drops the part after # where it only names a place in the page (#history). It stays
    // where a page reads it as its address (#year=2026&book=174, #/inbox, #!/a).
    fun withoutAnchor(url: String): String {
        val at = url.indexOf('#')
        if (at < 0) return url
        val fragment = url.substring(at + 1)
        return if (fragment.startsWith("/") || fragment.startsWith("!") || '=' in fragment) url else url.substring(0, at)
    }

    fun resolveInput(text: String): String {
        val t = text.trim()
        return when {
            absolute.matches(t) -> t
            t.isNotEmpty() && !t.any { it.isWhitespace() } && '.' in t -> "https://$t"
            // Chosen when DuckDuckGo and Brave refused the browser the proxy then used.
            else -> "https://www.bing.com/search?q=" + URLEncoder.encode(t, Charsets.UTF_8)
        }
    }
}
