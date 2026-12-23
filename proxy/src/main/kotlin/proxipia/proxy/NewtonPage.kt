package proxipia.proxy

import org.jsoup.Jsoup
import org.jsoup.nodes.Element
import org.jsoup.nodes.Node
import org.jsoup.nodes.TextNode
import java.net.URLEncoder
import kotlin.math.roundToInt

class NewtonBlock(val kind: Int) {
    val text = StringBuilder()
    val runs = ArrayList<IntArray>()
    val links = ArrayList<IntArray>()
    var src: String? = null

    // Set in the serif face, and centred on the page: for pages laid out by a site script.
    var serif = false
    var center = false
    var width = 0
    var height = 0

    // For a table: its rows of cells, how many columns it has, each column's share of the
    // width in thousandths, and whether it carries on from the table block before it.
    var rows: List<List<NewtonBlock>>? = null
    var columns = 0
    var widths: List<Int> = emptyList()
    var continues = false

    // How much text the block carries and how many views the Newton makes for it.
    val chars: Int get() = rows?.sumOf { row -> row.sumOf { it.text.length } } ?: text.length
    val views: Int get() = rows?.sumOf { it.size } ?: 1

    fun toFrame(linkNumber: (Int) -> Int = { it }): Map<String, Any?> {
        val f = LinkedHashMap<String, Any?>()
        f["k"] = kind
        if (serif) f["f"] = 1
        if (center) f["a"] = 1
        f["t"] = text.toString()
        if (runs.any { it[1] != 0 }) f["s"] = runs.flatMap { listOf(it[0], it[1]) }
        if (links.isNotEmpty()) f["l"] = links.flatMap { listOf(it[0], it[1], linkNumber(it[2])) }
        src?.let { f["src"] = it; f["w"] = width; f["h"] = height }
        rows?.let { r ->
            f["n"] = columns
            f["w"] = widths
            f["r"] = r.map { row -> row.map { it.toFrame(linkNumber) } }
            if (continues) f["c"] = true
        }
        return f
    }
}

class NewtonPage(val title: String, val url: String, val edit: Boolean, val blocks: List<NewtonBlock>, val hrefs: List<String>) {
    private val parts: List<List<NewtonBlock>> = split(blocks)

    val partCount: Int get() = parts.size

    fun toFrame(part: Int): Map<String, Any?> {
        val p = part.coerceIn(1, partCount)
        return frame(p, parts[p - 1])
    }

    // The opening of the page, for the app to show while the rest is on its way: everything
    // up to and including the first photograph, when one comes early. It goes out as part 0;
    // part 1 then repeats it and carries on. Null when no photograph comes early, or when
    // the first part has little more than that to send. A nameplate or other strip of a
    // picture on the way there is included but is not what the opening waits for.
    fun leadFrame(): Map<String, Any?>? {
        val first = parts[0]
        val at = first.indexOfFirst { it.kind == IMAGE && it.src != null && it.width >= LEAD_PICTURE && it.height >= LEAD_PICTURE }
        if (at < 0 || at >= LEAD_BLOCKS || first.size - (at + 1) < LEAD_SAVES) return null
        return frame(0, first.subList(0, at + 1))
    }

    private fun frame(p: Int, blocks: List<NewtonBlock>): Map<String, Any?> {
        // Each part carries only the addresses its own links use.
        val used = LinkedHashMap<Int, Int>()
        val blockFrames = blocks.map { b -> b.toFrame { used.getOrPut(it) { used.size } } }
        return linkedMapOf(
            "title" to title,
            "url" to url,
            "part" to p,
            "parts" to partCount,
            "edit" to edit,
            "blocks" to blockFrames,
            "hrefs" to used.keys.map { hrefs[it] },
        )
    }

    companion object {
        const val PARA = 0
        const val H1 = 1
        const val H2 = 2
        const val H3 = 3
        const val ITEM = 4
        const val PRE = 5
        const val QUOTE = 6
        const val RULE = 7
        const val IMAGE = 8
        const val TABLE = 9

        const val BOLD = 1
        const val ITALIC = 2
        const val UNDERLINE = 4
        const val MONO = 8
        const val LINK = 16

        const val PART_CHARS = 3500
        const val PART_BLOCKS = 40      // counted in views: a table cell is one view
        const val LEAD_BLOCKS = 10      // the opening ends at a photograph among the first so many blocks
        const val LEAD_PICTURE = 80     // a photograph is at least this wide and this tall
        const val LEAD_SAVES = 8        // and is only worth sending if this many blocks follow it
        const val TABLE_COLUMNS = 12    // wider tables become lines of text
        const val TABLE_ROWS = 10       // rows in one table block, if its cells allow
        const val TABLE_CELLS = 40      // cells in one table block
        const val TABLE_CHARS = 1200
        const val HIDE_PREFIX = "proxipia:hide?"
        const val CR = '\r'

        fun errorFrame(message: String): Map<String, Any?> = linkedMapOf("error" to Latin1.plain(message))

        fun split(blocks: List<NewtonBlock>): List<List<NewtonBlock>> {
            val parts = ArrayList<List<NewtonBlock>>()
            var current = ArrayList<NewtonBlock>()
            var chars = 0
            var views = 0
            for (b in blocks) {
                if (current.isNotEmpty() && (chars + b.chars > PART_CHARS || views + b.views > PART_BLOCKS)) {
                    parts += current
                    current = ArrayList()
                    chars = 0
                    views = 0
                }
                current += b
                chars += b.chars
                views += b.views
            }
            if (current.isNotEmpty() || parts.isEmpty()) parts += current
            return parts
        }

        fun from(title: String, url: String, simplifiedHtml: String, edit: Boolean = false, maxImageWidth: Int = 300): NewtonPage {
            val site = RuleStore.siteOf(RuleStore.hostOf(url))
            val builder = Builder(maxImageWidth, url.substringBefore('#'), if (edit) site to url else null)
            builder.walkAll(Jsoup.parseBodyFragment(simplifiedHtml).body(), 0, -1)
            builder.flush()
            if (builder.blocks.isEmpty()) builder.blocks += NewtonBlock(PARA).apply { text.append("(This page has no text.)"); runs += intArrayOf(text.length, ITALIC) }
            return NewtonPage(Latin1.plain(title).trim().ifEmpty { url }, url, edit, builder.blocks, builder.hrefs)
        }
    }

    private class Builder(val maxImageWidth: Int, val pageUrl: String, val hide: Pair<String, String>?) {
        var blocks = ArrayList<NewtonBlock>()
        val hrefs = ArrayList<String>()
        private var tableDepth = 0
        private var quoteDepth = 0
        private val hrefIndex = HashMap<String, Int>()
        private var cur = NewtonBlock(PARA)
        private var pre = false
        private var serif = 0
        private var center = 0
        private var plainLinks = 0

        fun flush(nextKind: Int = PARA) {
            val b = cur
            cur = NewtonBlock(nextKind)
            b.serif = serif > 0
            b.center = center > 0
            var end = b.text.length
            while (end > 0 && (b.text[end - 1] == ' ' || b.text[end - 1] == CR)) end--
            if (end == 0 || (b.kind == ITEM && b.text.toString() == "\u2022 ".take(end))) return
            b.text.setLength(end)
            clip(b.runs, 0, end)
            clip(b.links, 1, end)
            blocks += b
        }

        private fun clip(spans: ArrayList<IntArray>, endIndex: Int, length: Int) {
            if (endIndex == 0) {
                var at = 0
                val it = spans.iterator()
                while (it.hasNext()) {
                    val run = it.next()
                    if (at >= length) it.remove() else if (at + run[0] > length) run[0] = length - at
                    at += run[0]
                }
            } else {
                spans.removeAll { it[0] >= length }
                spans.forEach { if (it[1] > length) it[1] = length }
            }
        }

        private fun href(url: String): Int = hrefIndex.getOrPut(url) { hrefs += url; hrefs.size - 1 }

        private fun append(raw: String, flags: Int, link: Int) {
            val clean = Latin1.plain(raw)
            val sb = StringBuilder(clean.length)
            for (c in clean) {
                if (pre) {
                    when (c) {
                        '\n' -> sb.append(CR)
                        '\r' -> {}
                        '\t' -> sb.append("    ")
                        else -> sb.append(if (c.code < 32) ' ' else c)
                    }
                } else {
                    val space = c.isWhitespace() || c.code < 32 || c == '\u00A0'
                    val last = if (sb.isNotEmpty()) sb[sb.length - 1] else if (cur.text.isNotEmpty()) cur.text[cur.text.length - 1] else ' '
                    if (space) { if (last != ' ') sb.append(' ') } else sb.append(c)
                }
            }
            if (sb.isEmpty()) return
            if (cur.kind == ITEM && cur.text.isEmpty()) {
                cur.text.append("\u2022 ")
                cur.runs += intArrayOf(2, 0)
            }
            val start = cur.text.length
            cur.text.append(sb)
            val f = if (link >= 0 && plainLinks == 0) flags or LINK else flags
            val lastRun = cur.runs.lastOrNull()
            if (lastRun != null && lastRun[1] == f) lastRun[0] += sb.length else cur.runs += intArrayOf(sb.length, f)
            if (link >= 0) {
                val lastLink = cur.links.lastOrNull()
                if (lastLink != null && lastLink[2] == link && lastLink[1] == start) lastLink[1] = cur.text.length
                else cur.links += intArrayOf(start, cur.text.length, link)
            }
        }

        fun walkAll(parent: Node, flags: Int, link: Int) = parent.childNodes().forEach { walk(it, flags, link) }

        private fun block(el: Element, kind: Int, flags: Int, link: Int) {
            flush(kind)
            walkAll(el, flags, link)
            flush()
        }

        private fun walk(node: Node, flags: Int, link: Int) {
            if (node is TextNode) { append(node.wholeText, flags, link); return }
            if (node !is Element) return
            val isSerif = node.hasAttr("data-serif")
            val isCenter = node.hasAttr("data-center") || node.attr("align").equals("center", ignoreCase = true)
            // Links that are not underlined, as in a headline; they can still be tapped.
            val isPlain = node.hasAttr("data-plain-links")
            if (isPlain) plainLinks++
            try {
                if (!isSerif && !isCenter) return element(node, flags, link)
                styled(node, flags, link, isSerif, isCenter)
            } finally {
                if (isPlain) plainLinks--
            }
        }

        private fun styled(node: Element, flags: Int, link: Int, isSerif: Boolean, isCenter: Boolean) {
            // A block open before the element is not part of it.
            if (cur.text.isNotEmpty()) flush(cur.kind)
            if (isSerif) serif++
            if (isCenter) center++
            element(node, flags, link)
            if (cur.text.isNotEmpty()) flush()
            if (isSerif) serif--
            if (isCenter) center--
        }

        private fun element(node: Element, flags: Int, link: Int) {
            when (val tag = node.normalName()) {
                "br" -> if (pre) append("\n", flags, link) else flush(if (cur.kind == ITEM || cur.kind == RULE) PARA else cur.kind)
                "hr" -> {
                    flush(RULE)
                    cur.text.append("-")
                    flush()
                }
                "table" -> if (tableDepth == 0) table(node, flags, link) else block(node, PARA, flags, link)
                // Paragraphs inside a quote are set in from the margin as it is.
                "p", "div" -> block(node, if (quoteDepth > 0) QUOTE else PARA, flags, link)
                "ul", "ol", "tbody", "thead", "tfoot", "form", "center" -> block(node, PARA, flags, link)
                "h1" -> block(node, H1, flags, link)
                "h2" -> block(node, H2, flags, link)
                "h3", "h4", "h5", "h6" -> block(node, H3, flags, link)
                "li" -> block(node, ITEM, flags, link)
                "blockquote" -> { quoteDepth++; block(node, QUOTE, flags, link); quoteDepth-- }
                "tr" -> block(node, PARA, flags, link)
                "td", "th" -> {
                    if (node.previousElementSibling() != null && cur.text.isNotEmpty()) append(" | ", 0, -1)
                    walkAll(node, if (tag == "th") flags or BOLD else flags, link)
                }
                "pre" -> {
                    flush(PRE)
                    pre = true
                    walkAll(node, flags or MONO, link)
                    pre = false
                    flush()
                }
                "b", "strong" -> walkAll(node, flags or BOLD, link)
                "i", "em" -> walkAll(node, flags or ITALIC, link)
                "u" -> walkAll(node, flags or UNDERLINE, link)
                "tt", "code" -> walkAll(node, flags or MONO, link)
                "a" -> walkAll(node, flags, anchor(node, link))
                "img" -> image(node, flags, link)
                "input", "select", "textarea", "option", "button" -> {}
                else -> walkAll(node, flags, link)
            }
        }

        // The cells of one table row, each as a single block, with any pictures taken out.
        private fun rowCells(tr: Element, flags: Int, link: Int, pictures: MutableList<NewtonBlock>): List<Pair<NewtonBlock, Int>> =
            tr.children().filter { it.normalName() == "td" || it.normalName() == "th" }.map { cell ->
                val outer = blocks
                val outerCur = cur
                blocks = ArrayList()
                cur = NewtonBlock(PARA)
                walkAll(cell, if (cell.normalName() == "th") flags or BOLD else flags, link)
                flush()
                val inner = blocks
                blocks = outer
                cur = outerCur
                val merged = NewtonBlock(PARA)
                for (b in inner) {
                    if (b.kind == IMAGE) { pictures += b; continue }
                    if (b.kind == RULE) continue
                    if (merged.text.isNotEmpty()) { merged.text.append(CR); merged.runs += intArrayOf(1, 0) }
                    val at = merged.text.length
                    merged.text.append(b.text)
                    merged.runs += b.runs
                    b.links.forEach { merged.links += intArrayOf(it[0] + at, it[1] + at, it[2]) }
                }
                merged to (cell.attr("colspan").toIntOrNull() ?: 1).coerceIn(1, 50)
            }

        private fun table(el: Element, flags: Int, link: Int) {
            flush()
            tableDepth++
            val trs = el.children().flatMap { child ->
                when (child.normalName()) {
                    "tr" -> listOf(child)
                    "thead", "tbody", "tfoot" -> child.children().filter { it.normalName() == "tr" }
                    else -> emptyList()
                }
            }
            // Each row: its pictures, then its cells.
            val rows = trs.map { tr ->
                val pictures = ArrayList<NewtonBlock>()
                val cells = rowCells(tr, flags, link, pictures)
                Triple(pictures, cells.map { it.first }, cells.sumOf { it.second })
            }
            tableDepth--
            val columns = rows.maxOfOrNull { it.third } ?: 0
            val grid = columns in 2..TABLE_COLUMNS
            // A column's share of the width follows its longest cell, within limits.
            val weights = IntArray(maxOf(columns, 1)) { 10 }
            if (grid) for ((_, cells, span) in rows) if (cells.size == span) cells.forEachIndexed { i, c ->
                val longest = c.text.split(' ', CR).maxOfOrNull { it.length } ?: 0
                weights[i] = maxOf(weights[i], minOf(maxOf(longest, c.text.length / 3), 30))
            }
            val shares = weights.map { it * 1000 / weights.sum() }
            var chunk = ArrayList<List<NewtonBlock>>()
            var chunkChars = 0
            var first = true
            fun close() {
                if (chunk.isEmpty()) return
                blocks += NewtonBlock(TABLE).also {
                    it.rows = chunk
                    it.columns = columns
                    it.widths = shares
                    it.continues = !first
                }
                first = false
                chunk = ArrayList()
                chunkChars = 0
            }
            for ((pictures, cells, _) in rows) {
                if (pictures.isNotEmpty()) { close(); blocks += pictures; first = true }
                val filled = cells.filter { it.text.isNotBlank() }
                if (filled.isEmpty()) continue
                if (!grid) {
                    // One column, or too many to fit: each row is a line of text.
                    val line = NewtonBlock(PARA)
                    for (c in filled) {
                        if (line.text.isNotEmpty()) { line.text.append(" | "); line.runs += intArrayOf(3, 0) }
                        val at = line.text.length
                        line.text.append(c.text.toString().replace(CR, ' '))
                        line.runs += c.runs
                        c.links.forEach { line.links += intArrayOf(it[0] + at, it[1] + at, it[2]) }
                    }
                    blocks += line
                    continue
                }
                cells.forEach { if (it.text.isEmpty()) { it.text.append(' '); it.runs += intArrayOf(1, 0) } }
                val size = cells.sumOf { it.text.length }
                val rowLimit = minOf(TABLE_ROWS, maxOf(2, TABLE_CELLS / columns))
                if (chunk.size >= rowLimit || (chunk.isNotEmpty() && chunkChars + size > TABLE_CHARS)) close()
                chunk += cells
                chunkChars += size
            }
            close()
        }

        private fun anchor(a: Element, outer: Int): Int {
            if (a.hasAttr("data-rule")) {
                val (site, back) = hide ?: return outer
                fun enc(s: String) = URLEncoder.encode(s, Charsets.UTF_8)
                return href("${HIDE_PREFIX}site=${enc(site)}&rule=${enc(a.attr("data-rule"))}&back=${enc(back)}")
            }
            val target = a.attr("href").substringBefore('#')
            return if (target != pageUrl && ProxyPath.fromTargetUrl(target) != null) href(target) else outer
        }

        private fun image(img: Element, flags: Int, link: Int) {
            val src = img.attr("src")
            if (ProxyPath.fromTargetUrl(src) == null) return
            val alt = Latin1.plain(img.attr("alt")).replace(Regex("\\s+"), " ").trim().take(60)
            val shownW = img.attr("data-w").toDoubleOrNull() ?: 0.0
            val shownH = img.attr("data-h").toDoubleOrNull() ?: 0.0
            // A site script's pictures are blocks whatever their size.
            if (!img.hasAttr("data-block") && shownW in 1.0..Rewriter.INLINE_IMAGE_WIDTH.toDouble()) {
                if (alt.isNotEmpty()) append("[$alt]", flags, link)
                return
            }
            val kind = cur.kind
            flush(IMAGE)
            val w = if (shownW >= 1) minOf(shownW.roundToInt(), maxImageWidth) else maxImageWidth
            cur.src = src
            cur.width = w
            cur.height = if (shownW >= 1 && shownH >= 1) maxOf(1, (shownH * w / shownW).roundToInt()) else 0
            val label = if (alt.isEmpty()) "[Picture]" else "[Picture: $alt]"
            cur.text.append(label)
            cur.runs += intArrayOf(label.length, ITALIC)
            if (link >= 0) cur.links += intArrayOf(0, label.length, link)
            flush(if (kind == ITEM || kind == RULE || kind == IMAGE) PARA else kind)
        }
    }
}
