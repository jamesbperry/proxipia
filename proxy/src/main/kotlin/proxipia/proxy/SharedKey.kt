package proxipia.proxy

import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.attribute.PosixFilePermissions
import java.security.MessageDigest
import java.security.SecureRandom
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

// Key shared by hand with the Newton app. Each side proves it holds it, with a random
// value from each against replay. Must agree byte for byte with newton/src/logic.ns
// (Sha1, Hmac, Tag).
class SharedKey(text: String) {
    // As on the Newton: letters and digits only, in lower case.
    private val bytes = text.lowercase().filter { it in 'a'..'z' || it in '0'..'9' }.toByteArray(Charsets.US_ASCII)

    init {
        require(bytes.size >= 12) { "the key is too short" }
    }

    // HMAC-SHA1 as 40 upper-case hex digits over: who is speaking, the Newton's random
    // value, the proxy's, and for the Newton the request.
    fun tag(who: String, newtonNonce: String, proxyNonce: String, request: String? = null): String {
        val message = "$who $newtonNonce $proxyNonce" + (request?.let { " $it" } ?: "")
        val mac = Mac.getInstance("HmacSHA1").apply { init(SecretKeySpec(bytes, "HmacSHA1")) }
        return mac.doFinal(plain(message)).joinToString("") { "%02X".format(it.toInt() and 0xFF) }
    }

    // HMAC-SHA1 over the reply's bytes, then "reply", both random values, the length as
    // eight digits and the request. Must match ReplyTag in logic.ns: bytes first, and a
    // fixed-width length so where they end is not in doubt.
    fun replyTag(newtonNonce: String, proxyNonce: String, request: String, body: ByteArray): String {
        val mac = Mac.getInstance("HmacSHA1").apply { init(SecretKeySpec(bytes, "HmacSHA1")) }
        mac.update(body)
        val words = "reply $newtonNonce $proxyNonce ${body.size.toString().padStart(8, '0')} $request"
        return mac.doFinal(plain(words)).joinToString("") { "%02X".format(it.toInt() and 0xFF) }
    }

    companion object {
        // No letters or digits that look alike when written by hand.
        private const val ALPHABET = "abcdefghjkmnpqrstuvwxyz23456789"
        private val random = SecureRandom()

        // Twenty characters, about 99 bits, in groups of four.
        fun generate(): String = (1..20).map { ALPHABET[random.nextInt(ALPHABET.length)] }
            .joinToString("").chunked(4).joinToString("-")

        fun nonce(): String = ByteArray(8).also { random.nextBytes(it) }.joinToString("") { "%02X".format(it.toInt() and 0xFF) }

        // As both sides hash it: control characters left out, non-ASCII as a question mark.
        fun plain(text: String): ByteArray =
            text.filter { it.code >= 32 }.map { if (it.code > 126) '?'.code.toByte() else it.code.toByte() }.toByteArray()

        fun same(a: String, b: String): Boolean =
            MessageDigest.isEqual(a.uppercase().toByteArray(), b.uppercase().toByteArray())

        fun load(file: Path): SharedKey? =
            if (Files.isReadable(file)) Files.readString(file).trim().takeIf { it.isNotEmpty() }?.let { SharedKey(it) } else null

        // Readable only by the user. Returns the key's text.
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

// One connection's exchange. "hello" sets a pair of random values: good for one "auth"
// request and the tag on its reply, once each.
class Handshake(private val key: SharedKey?) {
    private var nonces: Pair<String, String>? = null
    private var answering: Pair<String, String>? = null

    // Answer to "hello NONCE": 16 hex digits of ours and a 40-digit tag. With no key the
    // tag is zeros, which no key matches.
    fun hello(newtonNonce: String): String {
        val mine = SharedKey.nonce()
        val theirs = newtonNonce.trim().take(64)
        nonces = theirs to mine
        return mine + (key?.tag("proxy", theirs, mine) ?: "0".repeat(40))
    }

    fun allows(tag: String, request: String): Boolean {
        val (theirs, mine) = nonces ?: return false
        nonces = null
        answering = theirs to mine
        return key != null && SharedKey.same(tag, key.tag("newton", theirs, mine, request))
    }

    // Null with no key, or no "hello" before. A refusal is tagged too, over the request
    // as it arrived: one changed on the way finds the tag wrong.
    fun replyTag(request: String, body: ByteArray): String? {
        val (theirs, mine) = answering ?: return null
        answering = null
        return key?.replyTag(theirs, mine, request, body)
    }
}
