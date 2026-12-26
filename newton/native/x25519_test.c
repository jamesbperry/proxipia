// Runs x25519.c on the Mac against the values in RFC 7748. The part that reads Newton
// objects is left out here (it needs 32-bit pointers); the Newton-side check is in
// newton/tests/native-check.ns.
#define HOST_TEST
#include "x25519.c"
#include <stdio.h>
#include <string.h>

static int failed;

static void unhex(const char *hex, u8 *out)
{
    int i;
    unsigned v;
    for (i = 0; i < 32; i++) {
        sscanf(hex + 2 * i, "%2x", &v);
        out[i] = (u8)v;
    }
}

static void check(const char *name, const char *number, const char *point, const char *want)
{
    u8 n[32], p[32], q[32];
    char hex[65];
    int i;
    unhex(number, n);
    unhex(point, p);
    x25519(q, n, p);
    for (i = 0; i < 32; i++) sprintf(hex + 2 * i, "%02x", q[i]);
    if (strcmp(hex, want)) { printf("FAIL %s\n  got:  %s\n  want: %s\n", name, hex, want); failed++; }
}

int main(void)
{
    const char *nine = "0900000000000000000000000000000000000000000000000000000000000000";
    const char *alice = "77076d0a7318a57d3c16c17251b26645df4c2f87ebc0992ab177fba51db92c2a";
    const char *bob = "5dab087e624a8a4b79e17f8b83800ee66f3bb1292618b6fd1c2f8b27ff88e0eb";
    const char *alicePublic = "8520f0098930a754748b7ddcb43ef75a0dbf3a0d26381af4eba4a98eaa9b4e6a";
    const char *bobPublic = "de9edb7d7b7dc1b4d35b61c2ece435373f8343c85b78674dadfc7e146f882b4f";
    const char *shared = "4a5d9d5ba4ce2de1728e3bf480350f25e07e21c947d19e3376f09b3c1e161742";
    check("vector 1", "a546e36bf0527c9d3b16154b82465edd62144c0ac1fc5a18506a2244ba449ac4",
        "e6db6867583030db3594c1a424b15f7c726624ec26b3353b10a903a6d0ab1c4c",
        "c3da55379de9c6908e94ea4df28d084f32eccf03491c71f754b4075577a28552");
    check("vector 2", "4b66e9d4d1b4673c5ad22691957d6af5c11b6421e0ea01d42ca4169e7918ba0d",
        "e5210f12786811d3f4b7959d0538ae2c31dbe7106fc03c3efc4cd549c715a493",
        "95cbde9476e8907d7aade45cb4b873f88b595a68799fa152e6f8f7647aac7957");
    check("alice's public value", alice, nine, alicePublic);
    check("bob's public value", bob, nine, bobPublic);
    check("alice's shared value", alice, bobPublic, shared);
    check("bob's shared value", bob, alicePublic, shared);
    puts(failed ? "FAILED" : "ALL PASSED");
    return failed != 0;
}
