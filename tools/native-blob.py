#!/usr/bin/env python3
"""Turn a compiled object file into a native function for the Newton package.

Usage: native-blob.py FILE.o FUNCTION ARGS SLOT

Reads the code out of a big-endian ARM object file (ELF) and prints NewtonScript that
puts it in ProxLogic.SLOT as a function object of class BinCFunction: the code as a
binary object, how many arguments it takes, and where in the code it starts.

Newton OS runs the code where the package lies and fixes nothing up, so the code must
stand alone. This stops, with a message, if it does not:
  - a relocation other than a call or branch to a function in the same code (those are
    filled in here): the code calls or refers to something outside itself;
  - data outside the code (.data, .rodata, .bss);
  - a BX instruction, which the Newton's StrongARM does not have;
  - a long multiply (UMULL and its kin), which the Einstein emulator does not run.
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
    fixups = []
    for i, s in enumerate(sections):
        if s["name"] == ".text":
            code, code_index = bytearray(data[s["offset"]:s["offset"] + s["size"]]), i
        elif s["name"] == ".rel.text":
            fixups.append(s)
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

    # Calls and branches to functions in this same code: the distance is known now.
    # (R_ARM_PC24, R_ARM_CALL, R_ARM_JUMP24: all a signed count of words from 8 past
    # the instruction, in its low 24 bits.)
    for s in fixups:
        symbols = sections[s["link"]]
        for at in range(s["offset"], s["offset"] + s["size"], 8):
            where, info = struct.unpack(">II", data[at:at + 8])
            entry = symbols["offset"] + (info >> 8) * symbols["entsize"]
            name, value, size, sinfo, other, index = struct.unpack(">IIIBBH", data[entry:entry + 16])
            if info & 0xFF not in (1, 28, 29) or index != code_index:
                fail("the code needs relocating at %d (%s): it calls or points at something outside itself"
                     % (where, text_at(sections[symbols["link"]], name) or "type %d" % (info & 0xFF)))
            word = struct.unpack(">I", code[where:where + 4])[0]
            addend = word & 0xFFFFFF
            if addend & 0x800000:
                addend -= 0x1000000
            distance = value + addend * 4 - where
            if distance % 4 or not -0x2000000 <= distance < 0x2000000:
                fail("a call at %d reaches too far" % where)
            code[where:where + 4] = struct.pack(">I", (word & 0xFF000000) | ((distance >> 2) & 0xFFFFFF))

    for at in range(0, len(code), 4):
        word = struct.unpack(">I", code[at:at + 4])[0]
        if word & 0x0FFFFFF0 == 0x012FFF10:
            fail("a BX instruction at %d: the Newton's processor does not have it" % at)
        # UMULL, UMLAL, SMULL, SMLAL. Words of data in the code can look like one: if a
        # constant is refused here, change the constant.
        if word & 0x0F8000F0 == 0x00800090:
            fail("a long multiply at %d: the Einstein emulator does not run them" % at)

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
