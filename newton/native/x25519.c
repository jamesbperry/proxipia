// X25519 (RFC 7748) as machine code for the Newton (StrongARM: ARMv4, big-endian), for
// pairing: tools/native-build.sh compiles it into src/native.ns as a BinCFunction object.
// It must stand alone: no calls out and no outside data. Calls within this file are
// allowed (tools/native-blob.py resolves them). native/x25519_test.c runs the same C on
// the Mac against the RFC's values.
//
// Numbers modulo 2^255 - 19 are twenty 13-bit limbs, lowest first, in 32-bit words.
// Thirteen bits so that the product of two limbs, even after an addition or subtraction
// that has not been carried, fits in 32 bits: the code may use only the plain 32-bit
// multiply. A StrongARM has the long multiplies too, but the Einstein emulator does not
// run them, and tools/native-blob.py refuses them. The ladder follows TweetNaCl (public
// domain).
//
// "Carried" below means: every limb at most 8191, but for the lowest, at most 8799.

typedef unsigned int u32;
typedef unsigned char u8;
typedef unsigned long long u64;
typedef u32 gf[20];

#define FOR(i, n) for (i = 0; i < n; ++i)
#define INLINE static inline __attribute__((always_inline))
#define MASK 0x1FFFu
// 2^260, one past the top limb, is 2^5 * 19 = 608 modulo 2^255 - 19.
#define WRAP 608u

// Swaps p and q if b is 1, in the same time either way.
INLINE void swap(gf p, gf q, u32 b)
{
    u32 t, c = 0u - b;
    int i;
    FOR(i, 20) {
        t = c & (p[i] ^ q[i]);
        p[i] ^= t;
        q[i] ^= t;
    }
}

// From 32 bytes, lowest first; the top bit is not part of the number.
INLINE void unpack(gf o, const u8 *n)
{
    u32 acc = 0;
    int i, bits = 0, k = 0;
    FOR(i, 32) {
        acc |= (u32)(i == 31 ? n[i] & 127 : n[i]) << bits;
        bits += 8;
        // (Written without an inner loop: the compiler counted one's turns with a
        // long multiply.)
        if (bits >= 13) {
            o[k++] = acc & MASK;
            acc >>= 13;
            bits -= 13;
        }
    }
    o[19] = acc;
}

// A carried number as 32 bytes, lowest first, fully reduced.
INLINE void pack(u8 *o, const gf n)
{
    u32 t[20], m[20], c, acc = 0;
    int i, j, bits = 0, k = 0;
    FOR(i, 20) t[i] = n[i];
    // Bits from 255 up come back in at the bottom, times 19.
    FOR(j, 3) {
        t[0] += 19 * (t[19] >> 8);
        t[19] &= 255;
        c = 0;
        FOR(i, 20) {
            t[i] += c;
            c = t[i] >> 13;
            t[i] &= MASK;
        }
    }
    // Now below 2^255: take 2^255 - 19 off if that leaves it at least zero.
    FOR(j, 2) {
        c = 0;                       // the borrow
        FOR(i, 20) {
            m[i] = t[i] - (i == 0 ? 0x1FEDu : i == 19 ? 255u : MASK) - c;
            c = m[i] >> 31;
            m[i] &= MASK;
        }
        swap(t, m, 1 - c);
    }
    FOR(i, 20) {
        acc |= t[i] << bits;
        bits += 13;
        // Thirteen more bits: one byte or two.
        FOR(j, 2) {
            if (bits >= 8 && k < 32) {
                o[k++] = (u8)acc;
                acc >>= 8;
                bits -= 8;
            }
        }
    }
}

// The sum of two carried numbers: limbs up to 17598.
INLINE void add(gf o, const gf a, const gf b)
{
    int i;
    FOR(i, 20) o[i] = a[i] + b[i];
}

// a - b for carried numbers, kept at least zero by adding 64 * (2^255 - 19), whose limbs
// can be written as 15168 and nineteen of 16382: limbs up to 25181.
INLINE void sub(gf o, const gf a, const gf b)
{
    int i;
    FOR(i, 20) o[i] = a[i] + (i ? 16382u : 15168u) - b[i];
}

// o = a * b, carried. a and b may be sums or differences as above: 25181 squared is
// below 2^32. Not inlined: it is most of the code and is used fifteen times.
static __attribute__((noinline)) void mul(gf o, const gf a, const gf b)
{
    u64 t[39], c;
    u32 r[40], v[20], w;
    int i, j;
    FOR(i, 39) t[i] = 0;
    FOR(i, 20) FOR(j, 20) t[i + j] += (u32)(a[i] * b[j]);
    // To forty limbs of 13 bits (the last may be longer).
    c = 0;
    FOR(i, 39) {
        c += t[i];
        r[i] = (u32)c & MASK;
        c >>= 13;
    }
    r[39] = (u32)c;
    // The upper twenty come back in at the bottom.
    FOR(i, 20) v[i] = r[i] + WRAP * r[i + 20];
    FOR(j, 2) {
        w = 0;
        FOR(i, 20) {
            v[i] += w;
            w = v[i] >> 13;
            v[i] &= MASK;
        }
        v[0] += WRAP * w;
    }
    FOR(i, 20) o[i] = v[i];
}

// q = n * p on the curve: n the secret number (clamped here), p a point's u coordinate.
static void x25519(u8 *q, const u8 *n, const u8 *p)
{
    u8 z[32];
    gf x, a, b, c, d, e, f, k;
    int i;
    u32 r;

    FOR(i, 20) k[i] = 0;
    k[0] = 6977;                     // 121665, the curve's constant: 14 * 8192 + 6977
    k[1] = 14;
    FOR(i, 31) z[i] = n[i];
    z[31] = (u8)((n[31] & 127) | 64);
    z[0] &= 248;
    unpack(x, p);
    FOR(i, 20) {
        b[i] = x[i];
        d[i] = a[i] = c[i] = 0;
    }
    a[0] = d[0] = 1;
    // The Montgomery ladder: one step for each bit of the number, highest first.
    // Everything subtracted is carried: it comes from mul or from the start.
    for (i = 254; i >= 0; --i) {
        r = (z[i >> 3] >> (i & 7)) & 1;
        swap(a, b, r);
        swap(c, d, r);
        add(e, a, c);
        sub(a, a, c);
        add(c, b, d);
        sub(b, b, d);
        mul(d, e, e);
        mul(f, a, a);
        mul(a, c, a);
        mul(c, b, e);
        add(e, a, c);
        sub(a, a, c);
        mul(b, a, a);
        sub(c, d, f);
        mul(a, c, k);
        add(a, a, d);
        mul(c, c, a);
        mul(a, d, f);
        mul(d, b, x);
        mul(b, e, e);
        swap(a, b, r);
        swap(c, d, r);
    }
    // The answer is a / c: 1 / c is c to the power 2^255 - 21.
    FOR(i, 20) e[i] = c[i];
    for (i = 253; i >= 0; i--) {
        mul(e, e, e);
        if (i != 2 && i != 4) mul(e, e, c);
    }
    mul(a, a, e);
    pack(q, a);
}

#ifndef HOST_TEST

// ---- The Newton's side (layout from Apple's objects.h; see sha1.c)

typedef u32 Ref;
typedef Ref **RefArg;

#define NILREF 2u
#define OBJ_SLOTTED 0x01u    // array or frame, not binary
#define OBJ_FORWARD 0x20u    // moved: word 2 is the Ref of the new object
#define OBJ_DIRTY 0x80u      // written to

// The 32 bytes of a binary object of exactly that length, following forwards; 0 if the
// Ref is anything else.
INLINE u8 *bytes32(Ref r)
{
    for (;;) {
        u32 *o;
        if ((r & 3) != 1) return 0;
        o = (u32 *)(r - 1);
        if (o[0] & OBJ_FORWARD) {
            r = o[2];
            continue;
        }
        if ((o[0] & OBJ_SLOTTED) || (o[0] >> 8) != 12 + 32) return 0;
        return (u8 *)(o + 3);
    }
}

// X25519(out, number, point): the package's entry point. All three are binary objects
// of 32 bytes. Writes number * point into out and returns 1, or returns nil with nothing
// changed if an argument is wrong. `receiver` is unused.
Ref X25519(RefArg receiver, RefArg out, RefArg number, RefArg point)
{
    u8 *o = bytes32(**out);
    u8 *n = bytes32(**number);
    u8 *p = bytes32(**point);
    u8 q[32];
    int i;

    (void)receiver;
    if (!o || !n || !p) return NILREF;
    x25519(q, n, p);
    FOR(i, 32) o[i] = q[i];
    ((u32 *)o)[-3] |= OBJ_DIRTY;
    return 1u << 2;                  // the integer 1
}

#endif
