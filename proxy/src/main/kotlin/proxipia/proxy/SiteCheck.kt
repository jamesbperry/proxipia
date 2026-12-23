package proxipia.proxy

// For working on site scripts: what a page came to for the Newton, as text that is quick to
// read (an outline), what looks wrong with it whatever the site (warnings), and which of
// the text a reader sees on the real page it lacks (missing). bin/site-snap prints these.
object SiteCheck {
    private val KINDS = mapOf(
        NewtonPage.PARA to "p", NewtonPage.H1 to "H1", NewtonPage.H2 to "H2", NewtonPage.H3 to "H3", NewtonPage.ITEM to "li",
        NewtonPage.PRE to "pre", NewtonPage.QUOTE to "q", NewtonPage.RULE to "--", NewtonPage.IMAGE to "IMG", NewtonPage.TABLE to "TABLE",
    )

    private fun short(text: CharSequence, most: Int): String {
        val one = text.toString().replace(Regex("\\s+"), " ").trim()
        return if (one.length > most) one.take(most - 1) + "…" else one
    }

    // One line a block: its number, kind, marks (s serif, c centred, a number of links) and
    // how it begins. A long block also shows its length.
    fun outline(blocks: List<NewtonBlock>): String = buildString {
        blocks.forEachIndexed { i, b ->
            val marks = (if (b.serif) "s" else "") + (if (b.center) "c" else "") + (if (b.links.isNotEmpty()) b.links.size.toString() else "")
            append("%3d %-5s %-3s ".format(i + 1, KINDS[b.kind] ?: "?", marks))
            when (b.kind) {
                NewtonPage.IMAGE -> append("${b.width}x${b.height} ${short(b.src.orEmpty().substringAfter("://"), 70)}")
                NewtonPage.TABLE -> append("${b.columns} columns, ${b.rows?.size ?: 0} rows: ${short(b.rows?.firstOrNull()?.joinToString(" | ") { it.text } ?: "", 70)}")
                NewtonPage.RULE -> {}
                else -> append(short(b.text, 78) + if (b.text.length > 400) "  (${b.text.length} chars)" else "")
            }
            append('\n')
        }
    }

    // Things that are wrong on any site. Each is a line to read, not a verdict.
    fun warnings(blocks: List<NewtonBlock>, scripted: Boolean = true): List<String> {
        val out = ArrayList<String>()
        if (blocks.isEmpty()) return listOf("the page came to nothing")
        val texts = blocks.filter { it.kind != NewtonPage.IMAGE && it.kind != NewtonPage.RULE && it.kind != NewtonPage.TABLE }
        val number = { b: NewtonBlock -> blocks.indexOf(b) + 1 }
        texts.filter { it.text.isBlank() }.take(3).forEach { out += "block ${number(it)} is empty" }
        texts.filter { it.kind != NewtonPage.PRE && it.text.length > 1500 }.take(3)
            .forEach { out += "block ${number(it)} is ${it.text.length} characters long: paragraphs run together?" }
        texts.filter { it.kind in NewtonPage.H1..NewtonPage.H3 && it.text.length > 200 }.take(3)
            .forEach { out += "block ${number(it)} is a heading of ${it.text.length} characters: is it one?" }
        val repeated = texts.filter { it.text.length >= 45 }.groupBy { it.text.toString().trim() }.filter { it.value.size > 1 }
        if (repeated.isNotEmpty()) out += "${repeated.size} texts appear more than once, such as block ${number(repeated.values.first()[1])}: \"${short(repeated.keys.first(), 50)}\""
        for (i in 1 until blocks.size) if (blocks[i].kind == NewtonPage.RULE && blocks[i - 1].kind == NewtonPage.RULE) { out += "two rules together at block ${i + 1}"; break }
        if (blocks.last().kind == NewtonPage.RULE) out += "the page ends with a rule"
        val parts = NewtonPage.split(blocks).size
        if (scripted && parts > 12) out += "the page is $parts parts long: more than anyone pages through on a Newton. Show the first of it and say how much there is"
        if (blocks.count { it.kind == NewtonPage.H1 } > 2) out += "${blocks.count { it.kind == NewtonPage.H1 }} blocks are the largest heading: one is usual, or two with a page's name"
        val pictures = blocks.filter { it.kind == NewtonPage.IMAGE }
        pictures.filter { it.width in 1..79 && !it.center }.take(2).forEach { out += "block ${number(it)} is a picture ${it.width} wide: a thumbnail takes a row to itself" }
        pictures.filter { it.width == 0 || it.height == 0 }.take(2).forEach { out += "block ${number(it)} is a picture of unknown size" }
        pictures.groupBy { it.src }.filter { it.key != null && it.value.size > 1 }.entries.take(1)
            .forEach { out += "the picture at block ${number(it.value[0])} appears ${it.value.size} times" }
        val linked = texts.count { it.links.isNotEmpty() }
        if (texts.size >= 10 && linked == 0) out += "nothing on the page is a link"
        return out
    }

    class Missing(val percent: Int, val lines: Int, val lost: List<String>)

    private fun plain(s: String) = s.lowercase().replace(Regex("[^a-z0-9]+"), " ").trim()

    // The lines a reader sees on the real page (its innerText) that the HTML made for the
    // Newton lacks, longest first. A line counts as there if its start is: summaries are
    // often cut short on purpose. Lines shorter than least are not looked at.
    fun missing(seen: String, html: String, least: Int = 30): Missing {
        val have = plain(org.jsoup.Jsoup.parse(html).text())
        val vocabulary = have.split(' ').toHashSet()
        val lines = seen.lineSequence().map { it.trim() }.filter { it.length >= least }.distinct().toList()
        var total = 0
        var kept = 0
        val lost = ArrayList<String>()
        for (line in lines) {
            val p = plain(line)
            total += p.length
            // A short line a script has put in other words or another order (points, a
            // name and a time) is there if nearly all its words are.
            val words = p.split(' ').filter { it.length >= 2 }
            val reworded = p.length < 120 && words.size >= 3 && words.count { it in vocabulary } * 10 >= words.size * 9
            if (have.contains(p.take(60)) || reworded) kept += p.length else lost += line
        }
        return Missing(if (total == 0) 100 else 100 * kept / total, lines.size, lost.sortedByDescending { it.length })
    }
}
