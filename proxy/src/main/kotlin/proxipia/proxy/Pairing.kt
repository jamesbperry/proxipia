package proxipia.proxy

import java.math.BigInteger
import java.security.KeyFactory
import java.security.MessageDigest
import java.security.SecureRandom
import java.security.spec.NamedParameterSpec
import java.security.spec.XECPrivateKeySpec
import java.security.spec.XECPublicKeySpec
import java.util.concurrent.CompletableFuture
import java.util.concurrent.TimeUnit
import javax.crypto.KeyAgreement
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

// Pairing (--pair): the Newton app gets the key without anyone writing it out.
//
// Both sides make a secret number and exchange the public values that go with them
// (X25519). The Newton first sends only a hash of its value, so neither side can pick its
// value to steer the six-digit code both then work out. The person reads the code off the
// Newton and types it here; only then is the key sent, hidden under what the two secrets
// share. Someone in between would have to give each side a value of their own, and the
// two codes would then differ, except once in a million tries.
//
//   pair1 COMMIT   SHA-1 of "proxipia pair " and the Newton's public value, as hex.
//                  Reply: the proxy's public value, 64 hex digits (zeros: not pairing).
//   pair2 PUBLIC   the Newton's public value. Reply, once the code has been typed, REPLY
//                  characters: K, the key hidden as 80 hex digits and a 40-digit tag; or
//                  N and padding.
//
// Must agree with the Pair functions in newton/src/logic.ns.
object PairMath {
    const val REPLY = 121
    const val KEY_CHARS = 40
    val NOT_PAIRING = "0".repeat(64)
    val REFUSED = "N" + "0".repeat(REPLY - 1)

    private val x25519 = NamedParameterSpec.X25519
    private val nine = ByteArray(32).also { it[0] = 9 }

    fun hex(bytes: ByteArray): String = bytes.joinToString("") { "%02X".format(it.toInt() and 0xFF) }

    // Null unless it is 64 hex digits.
    fun publicValue(text: String): ByteArray? =
        text.trim().takeIf { Regex("[0-9A-Fa-f]{64}").matches(it) }?.chunked(2)?.map { it.toInt(16).toByte() }?.toByteArray()

    private fun sha1(text: String): ByteArray = MessageDigest.getInstance("SHA-1").digest(SharedKey.plain(text))

    private fun hmac(key: ByteArray, text: String): ByteArray =
        Mac.getInstance("HmacSHA1").apply { init(SecretKeySpec(key, "HmacSHA1")) }.doFinal(SharedKey.plain(text))

    fun newSecret(): ByteArray = ByteArray(32).also { SecureRandom().nextBytes(it) }

    fun publicOf(secret: ByteArray): ByteArray = shared(secret, nine)!!

    // What the two secrets share, or null if the other side's value gives nothing secret.
    fun shared(secret: ByteArray, theirs: ByteArray): ByteArray? = runCatching {
        // Public values are numbers with the low byte first; the top bit is not part of them.
        val u = BigInteger(1, theirs.reversedArray()).clearBit(255)
        val keys = KeyFactory.getInstance("X25519")
        KeyAgreement.getInstance("X25519").run {
            init(keys.generatePrivate(XECPrivateKeySpec(x25519, secret)))
            doPhase(keys.generatePublic(XECPublicKeySpec(x25519, u)), true)
            generateSecret()
        }
    }.getOrNull()?.takeIf { s -> s.any { it.toInt() != 0 } }

    fun commit(newtons: String): String = hex(sha1("proxipia pair $newtons"))

    // Six digits from both public values, the Newton's first.
    fun code(newtons: String, proxys: String): String {
        val d = sha1("proxipia code $newtons $proxys")
        val n = ((d[0].toInt() and 0xFF) shl 16) or ((d[1].toInt() and 0xFF) shl 8) or (d[2].toInt() and 0xFF)
        return (n % 1_000_000).toString().padStart(6, '0')
    }

    // The key as the Newton is to keep it: plain characters, at most KEY_CHARS.
    fun sendable(key: String): Boolean = key.length in 1..KEY_CHARS && key.all { it.code in 33..126 }

    // The answer to pair2 that carries the key.
    fun seal(shared: ByteArray, newtons: String, proxys: String, key: String): String {
        require(sendable(key)) { "the key cannot be sent by pairing" }
        val plain = key.padEnd(KEY_CHARS).toByteArray(Charsets.US_ASCII)
        val mask = hmac(shared, "proxipia pair key 0 $newtons $proxys") + hmac(shared, "proxipia pair key 1 $newtons $proxys")
        val hidden = hex(ByteArray(KEY_CHARS) { (plain[it].toInt() xor mask[it].toInt()).toByte() })
        return "K" + hidden + hex(hmac(shared, "proxipia pair tag $hidden"))
    }
}

// Pair mode: from the proxy's start until a Newton has the key, the code has been typed
// wrong too often, or time is up. key: the key's text as it is to be written on the Newton.
class Pairing(
    private val key: String,
    private val say: (String) -> Unit = ::println,
    private val millis: Long = 10 * 60 * 1000L,
) {
    private class Waiting(val code: String, val from: String, val answer: CompletableFuture<Boolean>)

    private val waiting = mutableListOf<Waiting>()
    private var tries = TRIES
    private var open = true
    private val until = System.currentTimeMillis() + millis

    val active: Boolean get() = synchronized(this) { open && System.currentTimeMillis() < until }

    // One connection's part in it.
    inner class Session(private val from: String) {
        private var commit: String? = null
        private var secret: ByteArray? = null

        // Answer to "pair1 COMMIT".
        fun first(commitment: String): String {
            if (!active) return PairMath.NOT_PAIRING
            commit = commitment.trim().uppercase()
            val mine = PairMath.newSecret()
            secret = mine
            return PairMath.hex(PairMath.publicOf(mine))
        }

        // Answer to "pair2 PUBLIC": waits for the code to be typed.
        fun second(public: String): String {
            val mine = secret ?: return PairMath.REFUSED
            val promised = commit ?: return PairMath.REFUSED
            secret = null
            commit = null
            val theirs = PairMath.publicValue(public) ?: return PairMath.REFUSED
            val newtons = PairMath.hex(theirs)
            if (!SharedKey.same(PairMath.commit(newtons), promised)) return PairMath.REFUSED
            val shared = PairMath.shared(mine, theirs) ?: return PairMath.REFUSED
            val proxys = PairMath.hex(PairMath.publicOf(mine))
            val entry = Waiting(PairMath.code(newtons, proxys), from, CompletableFuture())
            synchronized(this@Pairing) {
                if (!active || waiting.size >= MAX_WAITING) return PairMath.REFUSED
                waiting += entry
            }
            say("Proxipia: A Newton at $from is showing a six-digit code. Type it here and press Return:")
            val yes = runCatching { entry.answer.get(until - System.currentTimeMillis(), TimeUnit.MILLISECONDS) }.getOrDefault(false)
            synchronized(this@Pairing) { waiting -= entry }
            return if (yes) PairMath.seal(shared, newtons, proxys, key) else PairMath.REFUSED
        }

        // The connection ended.
        fun close() {
            secret = null
        }
    }

    // A line typed at the proxy. True if it was taken as a code.
    fun typed(line: String): Boolean {
        val code = line.filter { it in '0'..'9' }
        if (code.length != 6) return false
        synchronized(this) {
            if (!active) return false
            // Only a Newton still waiting can be answered.
            waiting.removeAll { it.answer.isDone }
            val match = waiting.firstOrNull { MessageDigest.isEqual(it.code.toByteArray(), code.toByteArray()) }
            if (match != null) {
                open = false
                waiting.forEach { it.answer.complete(it === match) }
                say("Proxipia: Paired. The Newton at ${match.from} has the key.")
                return true
            }
            if (waiting.isEmpty()) {
                say("Proxipia: No Newton is waiting yet. Tap Pair there first.")
                return true
            }
            tries--
            if (tries <= 0) {
                open = false
                waiting.forEach { it.answer.complete(false) }
                say("Proxipia: That code is not the Newton's. Pairing has ended; start again with --pair.")
            } else {
                say("Proxipia: That code is not the Newton's. Read it again ($tries ${if (tries == 1) "try" else "tries"} left).")
            }
            return true
        }
    }

    // Reads codes from the terminal until pairing is over.
    fun listen(lines: Sequence<String>) {
        for (line in lines) {
            if (!active) break
            typed(line)
            if (!active) break
        }
    }

    companion object {
        const val TRIES = 3
        const val MAX_WAITING = 4
    }
}
