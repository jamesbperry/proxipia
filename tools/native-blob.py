#!/usr/bin/env python3
"""Turn a compiled object file into a native function for the Newton package.

Usage: native-blob.py FILE.o FUNCTION ARGS SLOT

Reads the code out of a big-endian ARM object file (ELF) and prints NewtonScript that
puts it in ProxLogic.SLOT as a function object of class BinCFunction: the code as a
binary object, how many arguments it takes, and where in the code it starts.

Newton OS runs the code where the package lies and fixes nothing up, so the code must
stand alone. This stops, with a message, if it does not:
  - a relocation: the code calls or refers to something by address;
  - data outside the code (.data, .rodata, .bss);
  - a BX instruction, which the Newton's StrongARM does not have.
"""
import struct
import sys

SHT_SYMTAB, SHT_RELA, SHT_NOBITS, SHT_REL = 2, 4, 8, 9


def fail(message):
    sys.exit("native-blob: " + message)


def main():
    path, function, args, slot = sys.argv[1], sys.argv[2], int(sys.argv[3]), sys.argv[4]
    data = open(path, "rb").read()
    if data[:4] != b"\x7fELF" or data[4] != 1 or data[5] != 2:
        fail("not a 32-bit big-endian ELF file: " + path)
    machine = struct.unpack(">H", data[18:20])[0]
    if machine != 40:
        fail("not ARM code (machine %d)" % machine)
    shoff = struct.unpack(">I", data[32:36])[0]
    shentsize, shnum, shstrndx = struct.unpack(">HHH", data[46:52])

    sections = []
    for i in range(shnum):
        name, kind, flags, addr, offset, size, link, info, align, entsize = struct.unpack(
            ">10I", data[shoff + i * shentsize: shoff + i * shentsize + 40])
        sections.append(dict(name=name, kind=kind, offset=offset, size=size, link=link, entsize=entsize))
    strings = sections[shstrndx]

    def text_at(table, at):
        start = table["offset"] + at
        return data[start:data.index(b"\0", start)].decode()

    for s in sections:
        s["name"] = text_at(strings, s["name"])

    code = None
    for i, s in enumerate(sections):
        if s["name"] == ".text":
            code, code_index = data[s["offset"]:s["offset"] + s["size"]], i
        elif s["kind"] in (SHT_REL, SHT_RELA) and s["size"] and not s["name"].startswith((".rel.debug", ".rela.debug", ".rel.ARM", ".rela.ARM")):
            fail("the code needs relocating (%s): it calls or points at something outside itself" % s["name"])
        elif s["size"] and (s["name"].startswith((".data", ".rodata", ".bss")) or s["kind"] == SHT_NOBITS):
            fail("the code keeps data outside itself (%s, %d bytes)" % (s["name"], s["size"]))
    if not code:
        fail("no code in " + path)
    if len(code) % 4:
        fail("the code is not a whole number of words")

    start = None
    for s in sections:
        if s["kind"] != SHT_SYMTAB:
            continue
        names = sections[s["link"]]
        for at in range(s["offset"], s["offset"] + s["size"], s["entsize"]):
            name, value, size, info, other, index = struct.unpack(">IIIBBH", data[at:at + 16])
            if text_at(names, name) == function and index == code_index:
                start = value
    if start is None:
        fail("no function called %s in the code" % function)

    for at in range(0, len(code), 4):
        word = struct.unpack(">I", code[at:at + 4])[0]
        if word & 0x0FFFFFF0 == 0x012FFF10:
            fail("a BX instruction at %d: the Newton's processor does not have it" % at)

    hexed = code.hex().upper()
    lines = [hexed[i:i + 96] for i in range(0, len(hexed), 96)]
    print("// %s as machine code for the Newton's processor: %d bytes. Made by" % (function, len(code)))
    print("// tools/native-build.sh from newton/native; do not edit by hand.")
    print("ProxLogic.%s := {" % slot)
    print("\tclass: 'BinCFunction,")
    print("\tnumArgs: %d," % args)
    print("\toffset: %d," % start)
    print("\tcode: MakeBinaryFromHex(")
    print(" &\n".join('\t\t"%s"' % line for line in lines) + ", 'binary),")
    print("};")


main()
