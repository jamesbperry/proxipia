package proxipia.proxy

import kotlin.concurrent.thread
import kotlin.test.Test
import kotlin.test.assertEquals

class PairingTest {
    private fun bytes(hex: String) = PairMath.publicValue(hex)!!

    // RFC 7748's example: the Newton as Alice, the proxy as Bob.
    private val newtonSecret = bytes("77076d0a7318a57d3c16c17251b26645df4c2f87ebc0992ab177fba51db92c2a")
    private val proxySecret = bytes("5dab087e624a8a4b79e17f8b83800ee66f3bb1292618b6fd1c2f8b27ff88e0eb")
    private val newtons = "8520F0098930A754748B7DDCB43EF75A0DBF3A0D26381AF4EBA4A98EAA9B4E6A"
    private val proxys = "DE9EDB7D7B7DC1B4D35B61C2ECE435373F8343C85B78674DADFC7E146F882B4F"
    private val shared = "4A5D9D5BA4CE2DE1728E3BF480350F25E07E21C947D19E3376F09B3C1E161742"

    @Test
    fun x25519MatchesTheRfc() {
        assertEquals(newtons, PairMath.hex(PairMath.publicOf(newtonSecret)))
        assertEquals(proxys, PairMath.hex(PairMath.publicOf(proxySecret)))
        assertEquals(shared, PairMath.hex(PairMath.shared(proxySecret, bytes(newtons))!!))
        assertEquals(shared, PairMath.hex(PairMath.shared(newtonSecret, bytes(proxys))!!))
        assertEquals(null, PairMath.shared(proxySecret, ByteArray(32)))
    }

    // The same values as in newton/tests/logic.newt: the two sides must agree.
    @Test
    fun theCodeAndTheHiddenKeyMatchTheNewtonSide() {
        assertEquals("059553BA952F5D09308E33CFD2E3A4E923450816", PairMath.commit(newtons))
        assertEquals("977649", PairMath.code(newtons, proxys))
        assertEquals("KAC6D4270740C725C7B9A161A370DF79857B35023553221E3636E8816C06353440F43CD5AF00BF10F25E58545C851F7728C1CA6CA53311A77C62F9842", PairMath.seal(bytes(shared), newtons, proxys, "k7mq-x3hf-2abc-9wzt-p4de"))
    }

    @Test
    fun onlyAKeyTheNewtonCanKeepIsSent() {
        assertEquals(true, PairMath.sendable(SharedKey.generate()))
        assertEquals(false, PairMath.sendable("has a space in it"))
        assertEquals(false, PairMath.sendable("x".repeat(41)))
    }

    // The Newton's side of the exchange, against a Pairing. Returns the answer to pair2.
    private fun newton(pairing: Pairing, type: (String) -> String?, lie: Boolean = false): String {
        val session = pairing.Session("10.0.0.2")
        val mine = if (lie) proxys else newtons
        val theirs = session.first(PairMath.commit(newtons))
        if (theirs == PairMath.NOT_PAIRING) return theirs
        val typist = thread {
            Thread.sleep(200)
            type(PairMath.code(mine, theirs))?.let { pairing.typed(it) }
        }
        return session.second(mine).also { typist.join() }
    }

    @Test
    fun theRightCodeSendsTheKeyAndEndsPairing() {
        val said = mutableListOf<String>()
        val pairing = Pairing("k7mq-x3hf-2abc-9wzt-p4de", { said += it })
        val session = pairing.Session("10.0.0.2")
        val theirs = session.first(PairMath.commit(newtons))
        val typist = thread {
            Thread.sleep(200)
            val code = PairMath.code(newtons, theirs)
            pairing.typed(code.take(3) + " " + code.drop(3))
        }
        val reply = session.second(newtons)
        typist.join()
        assertEquals(PairMath.REPLY, reply.length)
        assertEquals('K', reply[0])
        // The Newton opens it with what its own secret shares with the proxy's value.
        val both = PairMath.shared(newtonSecret, bytes(theirs))!!
        assertEquals(reply, PairMath.seal(both, newtons, theirs, "k7mq-x3hf-2abc-9wzt-p4de"))
        assertEquals(false, pairing.active)
        assertEquals(PairMath.NOT_PAIRING, pairing.Session("10.0.0.3").first(PairMath.commit(newtons)))
        assertEquals(true, said.last().contains("Paired"))
    }

    @Test
    fun aWrongCodeIsRefusedAndThreeEndPairing() {
        val pairing = Pairing("k7mq-x3hf-2abc-9wzt-p4de", {})
        val session = pairing.Session("10.0.0.2")
        session.first(PairMath.commit(newtons))
        val typist = thread {
            Thread.sleep(200)
            repeat(3) { pairing.typed("000000") }
        }
        // (Once in a million runs the code really is 000000.)
        assertEquals(PairMath.REFUSED, session.second(newtons))
        typist.join()
        assertEquals(false, pairing.active)
    }

    @Test
    fun aValueOtherThanThePromisedOneIsRefused() {
        val pairing = Pairing("k7mq-x3hf-2abc-9wzt-p4de", {})
        assertEquals(PairMath.REFUSED, newton(pairing, { it }, lie = true))
        assertEquals(true, pairing.active)
    }

    @Test
    fun aCodeWithNoNewtonWaitingCostsNothing() {
        val pairing = Pairing("k7mq-x3hf-2abc-9wzt-p4de", {})
        repeat(5) { assertEquals(true, pairing.typed("123456")) }
        assertEquals(false, pairing.typed("hello"))
        assertEquals(true, pairing.active)
        assertEquals('K', newton(pairing, { it })[0])
    }

    @Test
    fun pairingEndsWhenItsTimeIsUp() {
        val pairing = Pairing("k7mq-x3hf-2abc-9wzt-p4de", {}, millis = 300)
        assertEquals(PairMath.REFUSED, newton(pairing, { null }))
        assertEquals(false, pairing.active)
    }

    @Test
    fun pairGoesWithTheKeyOnly() {
        assertEquals(null, Config.conflict(Config(pair = true)))
        assertEquals(true, Config.conflict(Config(pair = true, local = true)) != null)
        assertEquals(true, Config.conflict(Config(pair = true, unsecure = true)) != null)
    }
}
