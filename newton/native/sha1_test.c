// Runs sha1.c's block function on the Mac against known values. The part of sha1.c that
// reads Newton objects is left out here (it needs 32-bit pointers); the Newton-side check
// is in newton/test-emulator.sh.
#define HOST_TEST
#include "sha1.c"
#include <stdio.h>
#include <string.h>

static void sha1(const u8 *message, u32 n, char *hex)
{
    u32 s[5] = {0x67452301u, 0xEFCDAB89u, 0x98BADCFEu, 0x10325476u, 0xC3D2E1F0u};
    u8 tail[128];
    u32 whole = n / 64, rest = n % 64, total = rest + 9 <= 64 ? 64 : 128;
    int i;
    sha1_blocks(s, message, whole);
    memset(tail, 0, sizeof tail);
    memcpy(tail, message + whole * 64, rest);
    tail[rest] = 0x80;
    for (i = 0; i < 4; i++) tail[total - 1 - i] = (u8)((n * 8) >> (8 * i));
    sha1_blocks(s, tail, total / 64);
    for (i = 0; i < 5; i++) sprintf(hex + 8 * i, "%08X", s[i]);
}

static int failed;

static void check(const char *name, const u8 *message, u32 n, const char *want)
{
    char hex[41];
    sha1(message, n, hex);
    if (strcmp(hex, want)) { printf("FAIL %s\n  got:  %s\n  want: %s\n", name, hex, want); failed++; }
}

int main(void)
{
    static u8 a[1000000];
    const char *two = "abcdbcdecdefdefgefghfghighijhijkijkljklmklmnlmnomnopnopq";
    memset(a, 'a', sizeof a);
    check("empty", a, 0, "DA39A3EE5E6B4B0D3255BFEF95601890AFD80709");
    check("abc", (const u8 *)"abc", 3, "A9993E364706816ABA3E25717850C26C9CD0D89D");
    check("two blocks", (const u8 *)two, (u32)strlen(two), "84983E441C3BD26EBAAE4AA1F95129E5E54670F1");
    check("55 bytes", a, 55, "C1C8BBDC22796E28C0E15163D20899B65621D65A");
    check("56 bytes", a, 56, "C2DB330F6083854C99D4B5BFB6E8F29F201BE699");
    check("64 bytes", a, 64, "0098BA824B5C16427BD7A1122A5A442A25EC644D");
    check("a million", a, 1000000, "34AA973CD4C4DAA4F61EEB2BDBAD27316534016F");
    if (failed) return 1;
    printf("ALL PASSED\n");
    return 0;
}
