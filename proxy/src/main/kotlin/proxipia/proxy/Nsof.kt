package proxipia.proxy

import java.io.ByteArrayOutputStream

class NsofSymbol(val name: String)

class NsofBinary(val className: String, val bytes: ByteArray)

// Newton Streamed Object Format, version 2: what a Newton endpoint unflattens with the 'frame data form.
// null and false become NIL, Map a frame, List a plain array.
object Nsof {
    const val MAX_INT = 536870911
    const val MIN_INT = -536870912

    fun encode(root: Any?): ByteArray = Encoder().run {
        out.write(2)
        write(root)
        out.toByteArray()
    }

    private class Encoder {
        val out = ByteArrayOutputStream()
        private val symbols = HashMap<String, Int>()
        private var nextId = 0

        fun write(v: Any?) {
            when (v) {
                null, false -> out.write(10)
                true -> { out.write(0); xlong(0x1A) }
                is Int -> {
                    require(v in MIN_INT..MAX_INT) { "integer out of Newton range: $v" }
                    out.write(0)
                    xlong(v shl 2)
                }
                is String -> {
                    nextId++
                    out.write(8)
                    xlong(v.length * 2 + 2)
                    for (c in v) { out.write(c.code shr 8); out.write(c.code and 0xFF) }
                    out.write(0); out.write(0)
                }
                is NsofSymbol -> symbol(v.name)
                is NsofBinary -> {
                    nextId++
                    out.write(3)
                    xlong(v.bytes.size)
                    symbol(v.className)
                    out.write(v.bytes)
                }
                is List<*> -> {
                    nextId++
                    out.write(5)
                    xlong(v.size)
                    v.forEach { write(it) }
                }
                is Map<*, *> -> {
                    nextId++
                    out.write(6)
                    xlong(v.size)
                    v.keys.forEach { symbol(it as String) }
                    v.values.forEach { write(it) }
                }
                else -> throw IllegalArgumentException("cannot encode ${v::class}")
            }
        }

        // An object already sent must be sent again as a reference to it.
        private fun symbol(name: String) {
            require(name.isNotEmpty() && name.all { it.code in 33..126 }) { "bad symbol: $name" }
            val key = name.lowercase()
            val seen = symbols[key]
            if (seen != null) {
                out.write(9)
                xlong(seen)
                return
            }
            symbols[key] = nextId++
            out.write(7)
            xlong(name.length)
            name.forEach { out.write(it.code) }
        }

        private fun xlong(v: Int) {
            if (v in 0..254) { out.write(v); return }
            out.write(0xFF)
            out.write(v ushr 24); out.write(v ushr 16); out.write(v ushr 8); out.write(v)
        }
    }
}
