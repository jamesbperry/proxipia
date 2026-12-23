package proxipia.proxy

import java.text.Normalizer

object Latin1 {
    private val replacements = mapOf(
        '\u2018' to "'", '\u2019' to "'", '\u201A' to "'", '\u2032' to "'",
        '\u201C' to "\"", '\u201D' to "\"", '\u201E' to "\"", '\u2033' to "\"",
        '\u2010' to "-", '\u2011' to "-", '\u2012' to "-", '\u2013' to "-", '\u2014' to "-", '\u2212' to "-",
        '\u2026' to "...", '\u2022' to "*", '\u25CF' to "*", '\u25E6' to "*", '\u2023' to "*",
        '\u2122' to "(TM)", '\u20AC' to "EUR", '\u2192' to "->", '\u2190' to "<-",
        '\u2039' to "<", '\u203A' to ">", '\u2713' to "x", '\u2714' to "x",
        '\u2002' to " ", '\u2003' to " ", '\u2009' to " ", '\u202F' to " ", '\u200A' to " ",
        '\u200B' to "", '\u200C' to "", '\u200D' to "", '\u2060' to "", '\uFEFF' to "", '\u00AD' to "",
    )
    private val combining = Regex("\\p{M}+")

    fun plain(text: String): String = encode(text, entities = false)

    fun encode(html: String, entities: Boolean = true): String {
        val sb = StringBuilder(html.length + 64)
        var i = 0
        while (i < html.length) {
            val c = html[i]
            when {
                c.code < 128 -> sb.append(c)
                c in replacements -> sb.append(replacements[c])
                c.code in 160..255 -> if (entities) sb.append("&#").append(c.code).append(';') else sb.append(c)
                c.isHighSurrogate() -> i++
                c.isLowSurrogate() -> {}
                else -> {
                    val base = combining.replace(Normalizer.normalize(c.toString(), Normalizer.Form.NFKD), "")
                    if (base.isNotEmpty() && base.all { it.code < 128 }) sb.append(base)
                    else if (c.code > 255) sb.append('?')
                }
            }
            i++
        }
        return sb.toString()
    }
}
