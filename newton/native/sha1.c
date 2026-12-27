// SHA-1's block function as machine code for the Newton (StrongARM: ARMv4, big-endian).
// newton/native-build.sh compiles it into src/native.ns as a BinCFunction object.
// It must stand alone: no calls out, no outside data, nothing to relocate.
// native/sha1_test.c runs the same C on the Mac against known values.

typedef unsigned int u32;
typedef unsigned char u8;

// Rotate left.
static inline u32 rol(u32 x, int n) { return (x << n) | (x >> (32 - n)); }

// Four bytes as a big-endian word, read bytewise (no alignment or byte-order assumptions).
static inline u32 be32(const u8 *p)
{
    return ((u32)p[0] << 24) | ((u32)p[1] << 16) | ((u32)p[2] << 8) | (u32)p[3];
}

// Mixes `count` 64-byte blocks at `p` into the five-word state `s`.
// Always inlined: a real call would need relocating.
__attribute__((always_inline)) static inline void sha1_blocks(u32 *s, const u8 *p, u32 count)
{
    // The message schedule: 16 block words expanded to 80. Only the last 16 are
    // ever needed, so they live in a ring: word i is at w[i & 15].
    u32 w[16];
    u32 a, b, c, d, e, t;
    int i;

// w[i] = rol(w[i-3] ^ w[i-8] ^ w[i-14] ^ w[i-16], 1), with indices taken mod 16.
#define SCHEDULE(i) (w[(i) & 15] = rol(w[((i) + 13) & 15] ^ w[((i) + 8) & 15] ^ w[((i) + 2) & 15] ^ w[(i) & 15], 1))

// One round: f is the round's mix of b, c, d; k its constant; x its schedule word.
#define STEP(f, k, x) t = rol(a, 5) + (f) + e + (k) + (x); e = d; d = c; c = rol(b, 30); b = a; a = t

    while (count--) {
        a = s[0]; b = s[1]; c = s[2]; d = s[3]; e = s[4];

        // Rounds 0-19, choose: each bit of b picks c's bit or d's.
        // The first 16 take the block's own words.
        for (i = 0; i < 16; i++) {
            w[i] = be32(p + 4 * i);
            STEP((b & c) | (~b & d), 0x5A827999u, w[i]);
        }
        for (; i < 20; i++) { STEP((b & c) | (~b & d), 0x5A827999u, SCHEDULE(i)); }
        // Rounds 20-39, parity.
        for (; i < 40; i++) { STEP(b ^ c ^ d, 0x6ED9EBA1u, SCHEDULE(i)); }
        // Rounds 40-59, majority.
        for (; i < 60; i++) { STEP((b & c) | (b & d) | (c & d), 0x8F1BBCDCu, SCHEDULE(i)); }
        // Rounds 60-79, parity.
        for (; i < 80; i++) { STEP(b ^ c ^ d, 0xCA62C1D6u, SCHEDULE(i)); }

        // Feed forward: add the result to the state the block started from.
        s[0] += a; s[1] += b; s[2] += c; s[3] += d; s[4] += e;
        p += 64;
    }
}

#ifndef HOST_TEST

// ---- The Newton's side (layout from Apple's objects.h)
//
// Ref: 32 bits. Low bits 00 = integer (value * 4); 01 = pointer to an object, plus 1.
// Object: word 0 = size in bytes (top 24 bits) and flags (low 8); word 1 = collector's;
// word 2 = class; contents from word 3.
// Arguments arrive as RefArg, a pointer to a pointer to the Ref.

typedef u32 Ref;
typedef Ref **RefArg;

#define NILREF 2u
#define OBJ_SLOTTED 0x01u    // array or frame, not binary
#define OBJ_FRAME 0x02u      // frame, not array
#define OBJ_FORWARD 0x20u    // moved: word 2 is the Ref of the new object
#define OBJ_DIRTY 0x80u      // written to

// The object a Ref points to, following forwards; 0 if it is not a pointer.
static u32 *object(Ref r)
{
    for (;;) {
        u32 *o;
        if ((r & 3) != 1) return 0;
        o = (u32 *)(r - 1);
        if (!(o[0] & OBJ_FORWARD)) return o;
        r = o[2];
    }
}

// Sha1Blocks(state, data, offset, count): the package's entry point.
//
// state: array of ten integers, the five hash words as 16-bit halves, high half first
// (NewtonScript integers have only 30 bits). data: a binary object.
// Mixes `count` 64-byte blocks of data from `offset` into state and returns 1, or
// returns nil with nothing changed if an argument is wrong. `receiver` is unused.
Ref Sha1Blocks(RefArg receiver, RefArg state, RefArg data, RefArg offset, RefArg count)
{
    u32 *h = object(**state);
    u32 *d = object(**data);
    Ref o = **offset, c = **count;
    u32 length, start, blocks, s[5];
    int i;

    (void)receiver;

    // All checks come before the first write.
    if (!h || !d) return NILREF;
    // state: an array of at least ten slots (12-byte header, 4 bytes a slot).
    if ((h[0] & (OBJ_SLOTTED | OBJ_FRAME)) != OBJ_SLOTTED || (h[0] >> 8) < 12 + 10 * 4) return NILREF;
    // data: binary.
    if ((d[0] & OBJ_SLOTTED) || (d[0] >> 8) < 12) return NILREF;
    // offset, count: integers.
    if ((o | c) & 3) return NILREF;

    length = (d[0] >> 8) - 12;
    start = o >> 2;
    blocks = c >> 2;
    // The blocks must lie inside the data. Negatives are huge here and fail too;
    // the order of the two tests avoids overflow.
    if (start > length || blocks > (length - start) >> 6) return NILREF;

    // Ten 16-bit slots into five 32-bit words.
    h += 3;
    for (i = 0; i < 5; i++) {
        Ref hi = h[2 * i], lo = h[2 * i + 1];
        if (((hi | lo) & 3) || (hi >> 2) > 0xFFFFu || (lo >> 2) > 0xFFFFu) return NILREF;
        s[i] = ((hi >> 2) << 16) | (lo >> 2);
    }

    sha1_blocks(s, (const u8 *)(d + 3) + start, blocks);

    // And back. Integers are not pointers, so the collector need not be told.
    for (i = 0; i < 5; i++) {
        h[2 * i] = (s[i] >> 16) << 2;
        h[2 * i + 1] = (s[i] & 0xFFFFu) << 2;
    }
    h[-3] |= OBJ_DIRTY;
    return 1u << 2;                  // the integer 1
}

#endif
