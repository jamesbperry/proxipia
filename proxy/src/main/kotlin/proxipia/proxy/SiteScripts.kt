package proxipia.proxy

import java.io.File

// A site script lays one kind of page out for the Newton by hand, in place of the general
// extraction. Each is a .js file in the sites folder:
//
//   // @match ^https://www\.example\.com/$
//   (h) => { ...; return { title: "...", html: "<h1>...</h1><p>...</p>" }; }
//
// The function runs in the page and returns plain HTML (h1 to h3, p, ul/li, a, img, hr, b,
// i), or null to leave the page to the general extraction. h: SITE_HELPERS in Renderer.kt.
//   // @match REGEX  the page's address, after redirects; a file may have several
//   // @sample URL   a page it lays out that is always there (a front page): read by
//                    bin/site-check
//   // @takes URL    an address it must take (an article, which will not last)
//   // @leaves URL   an address no script may take
// The last three kinds are checked. Files are read afresh for every page.
class SiteScripts(private val dir: File) {
    class Script(val name: String, val source: String)

    fun forUrl(url: String): Script? {
        val files = dir.listFiles { f -> f.isFile && f.name.endsWith(".js") }?.sortedBy { it.name } ?: return null
        for (file in files) {
            val source = runCatching { file.readText() }.getOrNull() ?: continue
            if (matches(source, url)) return Script(file.name, source)
        }
        return null
    }

    // In the order they are tried.
    fun all(): List<Script> = (dir.listFiles { f -> f.isFile && f.name.endsWith(".js") }?.sortedBy { it.name } ?: emptyList())
        .map { Script(it.name, it.readText()) }

    companion object {
        // kind: "sample", "takes" or "leaves".
        fun named(source: String, kind: String): List<String> =
            Regex("^\\s*//\\s*@$kind\\s+(\\S+)\\s*$", RegexOption.MULTILINE).findAll(source).map { it.groupValues[1] }.toList()

        private val MATCH = Regex("""^\s*//\s*@match\s+(\S.*?)\s*$""", RegexOption.MULTILINE)

        fun matches(source: String, url: String): Boolean = MATCH.findAll(source).any { m ->
            runCatching { Regex(m.groupValues[1]).containsMatchIn(url) }.getOrDefault(false)
        }
    }
}
