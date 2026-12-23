package proxipia.proxy

import java.nio.file.Files
import java.nio.file.Path

data class Rule(val site: String, val rule: String) {
    val phrase: String? get() = if (rule.startsWith(":text(") && rule.endsWith(")")) rule.substring(6, rule.length - 1).trim() else null

    fun appliesTo(host: String): Boolean {
        val h = host.lowercase()
        return site == "*" || h == site || h.endsWith(".$site")
    }

    override fun toString() = "$site##$rule"

    companion object {
        fun parse(line: String): Rule? {
            val t = line.trim()
            if (t.isEmpty() || t.startsWith("#") || t.startsWith("!")) return null
            val i = t.indexOf("##")
            if (i <= 0) return null
            val site = t.substring(0, i).trim().lowercase()
            val rule = t.substring(i + 2).trim()
            return if (site.isEmpty() || rule.isEmpty()) null else Rule(site, rule)
        }
    }
}

class RuleStore(private val file: Path) {
    private val rules = ArrayList<Rule>()

    init {
        if (Files.exists(file)) Files.readAllLines(file).mapNotNullTo(rules) { Rule.parse(it) }
    }

    @Synchronized fun all(): List<Rule> = rules.toList()

    @Synchronized fun forHost(host: String): List<Rule> = rules.filter { it.appliesTo(host) }

    @Synchronized fun add(rule: Rule): Boolean {
        if (rule in rules) return false
        rules += rule
        save()
        return true
    }

    @Synchronized fun remove(rule: Rule): Boolean = rules.remove(rule).also { if (it) save() }

    private fun save() {
        file.parent?.let { Files.createDirectories(it) }
        val header = listOf(
            "# Proxipia clean-up rules, one per line: site##rule",
            "# A rule is a CSS selector, or :text(some phrase) to hide the block containing that phrase.",
            "# A site of * applies to every site.",
        )
        Files.write(file, header + rules.map { it.toString() })
    }

    companion object {
        private val secondLevel = setOf("co", "com", "org", "net", "ac", "gov", "edu")

        fun siteOf(host: String): String {
            val labels = host.lowercase().trim('.').split('.')
            if (labels.size <= 2 || labels.all { it.all(Char::isDigit) }) return labels.joinToString(".")
            val keep = if (labels.last().length == 2 && labels[labels.size - 2] in secondLevel) 3 else 2
            return labels.takeLast(keep).joinToString(".")
        }

        fun hostOf(url: String): String = runCatching { java.net.URI(url).host }.getOrNull().orEmpty()
    }
}
