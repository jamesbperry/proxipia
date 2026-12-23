package proxipia.proxy

import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.attribute.PosixFilePermissions
import java.security.MessageDigest
import java.security.SecureRandom
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

// A key the proxy and the Newton app both hold, given to the Newton by hand. Each side
// proves to the other that it knows it, with a random value from each so that nothing
// heard on the network can be used again. The Newton's half is in newton/src/logic.ns
// (Sha1, Hmac, Tag), and the two must agree byte for byte.
class SharedKey(text: String) {
    // As on the Newton: letters and digits only, in lower case, so that spacing, dashes
    // and capitals do not matter when it is written in by hand.
    private val bytes = text.lowercase().filter { it in 'a'..'z' || it in '0'..'9' }.toByteArray(Charsets.US_ASCII)

    init {
        require(bytes.size >= 12) { "the key is too short" }
    }

    // HMAC-SHA1, as 40 upper-case hex digits, over: who is speaking, the Newton's random
    // value, the proxy's, and for the Newton the request itself.
    fun tag(who: String, newtonNonce: String, proxyNonce: String, request: String? = null): String {
        val message = "$who $newtonNonce $proxyNonce" + (request?.let { " $it" } ?: "")
        val mac = Mac.getInstance("HmacSHA1").apply { init(SecretKeySpec(bytes, "HmacSHA1")) }
        return mac.doFinal(plain(message)).joinToString("") { "%02X".format(it.toInt() and 0xFF) }
    }

    companion object {
        // No letters or digits that look alike when written by hand.
        private const val ALPHABET = "abcdefghjkmnpqrstuvwxyz23456789"
        private val random = SecureRandom()

        // Twenty characters, about 99 bits, in groups of four.
        fun generate(): String = (1..20).map { ALPHABET[random.nextInt(ALPHABET.length)] }
            .joinToString("").chunked(4).joinToString("-")

        fun nonce(): String = ByteArray(8).also { random.nextBytes(it) }.joinToString("") { "%02X".format(it.toInt() and 0xFF) }

        // The text as both sides hash it, whatever happened to its characters on the way:
        // control characters left out, anything outside plain ASCII as a question mark.
        fun plain(text: String): ByteArray =
            text.filter { it.code >= 32 }.map { if (it.code > 126) '?'.code.toByte() else it.code.toByte() }.toByteArray()

        fun same(a: String, b: String): Boolean =
            MessageDigest.isEqual(a.uppercase().toByteArray(), b.uppercase().toByteArray())

        fun load(file: Path): SharedKey? =
            if (Files.isReadable(file)) Files.readString(file).trim().takeIf { it.isNotEmpty() }?.let { SharedKey(it) } else null

        // Writes a new key where only the user can read it, and returns its text.
        fun create(file: Path): String {
            val text = generate()
            file.parent?.let { Files.createDirectories(it) }
            Files.deleteIfExists(file)
            runCatching {
                Files.createFile(file, PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------")))
            }
            Files.writeString(file, text + "\n")
            return text
        }
    }
}

// One connection's exchange. "hello" sets a pair of random values; one "auth" request may
// then use them, once.
class Handshake(private val key: SharedKey?) {
    private var nonces: Pair<String, String>? = null

    // The answer to "hello NONCE": 16 hex digits of ours and a 40-digit tag. A proxy with
    // no key answers with a tag of zeros, which no key matches.
    fun hello(newtonNonce: String): String {
        val mine = SharedKey.nonce()
        val theirs = newtonNonce.trim().take(64)
        nonces = theirs to mine
        return mine + (key?.tag("proxy", theirs, mine) ?: "0".repeat(40))
    }

    // Whether "auth TAG REQUEST" proves the key for this request.
    fun allows(tag: String, request: String): Boolean {
        val (theirs, mine) = nonces ?: return false
        nonces = null
        return key != null && SharedKey.same(tag, key.tag("newton", theirs, mine, request))
    }
}
