---
name: newtonscript
description: NewtonScript and Apple Newton OS 2.0/2.1 reference, with Apple's original manuals split by chapter (language book, Programmer's Guide, Programmer's Reference, 2.1 engineering docs, package and bytecode formats). Use whenever writing, reviewing or debugging NewtonScript (.ns or .newt files), Newton packages, or code for the Einstein emulator.
---

# NewtonScript and Newton OS reference

## Start here

1. Read `language.md` (in this folder) once per session before writing NewtonScript. It lists
   the syntax and the mistakes that are easiest to make coming from modern languages.
2. **Do not guess Newton APIs.** Before using a proto, global function, method or special slot
   that you have not checked in this session, find its entry in the *Newton Programmer's
   Reference* (`references/npr/`): it gives the exact arguments, slots and return values. If
   no book has it, say so and treat it as unverified. Do not write it as if it were documented.
3. Use the chapter files as reference books: grep first, then read only the part you need.
   Many chapters are 50 to 180 KB.

## What is here

All paths below are relative to `.claude/skills/newtonscript/`.

| Path | Source | Use it for |
|---|---|---|
| `references/npr/` | *Newton Programmer's Reference*, for Newton 2.0 (Apple, 1996) | The API itself: every constant, data structure, proto (with its slots and methods), global function and method, with arguments and return values. Appendix A lists every error code. **The authority for exact API details.** |
| `references/npg/` | *Newton Programmer's Guide*, for Newton 2.0 (Apple, 1996) | How the pieces fit together, with examples: views, protos, NewtApp, stationery, text and ink, recognition, soups, drawing, sound, filing, Find, routing, transports, endpoints. |
| `references/nspl/` | *The NewtonScript Programming Language* (Apple, 1996) | Syntax, semantics, inheritance, exceptions. `06-built-in-functions.md` covers the language's built-in functions. `appendix-d-...` is the grammar. |
| `references/os21/` | *Newton OS 2.1 Engineering Documents* (preliminary drafts, Oct 1996) | What 2.1 added: NewtonWorks, `protoTXView`, keyboard commands, grayscale, new shape functions, sound input, IrDA, eMate multi-user. |
| `references/formats/` | *Newton Formats* 1.1 (Apple) | Package file format, bytecode and virtual machine, the load-package protocol, the streamed object format (NSOF). Only for low-level work. |
| `references/nie/` | *Newton Internet Enabler* API guides 1.1 and 2.0 (Apple, 1996/1997) and DTS sample code | TCP/IP: the link controller (`InetGrabLink`), DNS, the `"inet"` endpoint options, NIE error codes. Start with `nie/README.md`; the 2.0 guide is in `nie/nie-2.0/`, Apple's option builders in `nie/samples/nie11-include/InetConstants.txt`. **The authority for networking calls.** |
| `references/INDEX.md` | Built from the books' tables of contents | Which file and page covers a topic, and which Guide chapter goes with which Reference chapter. For a specific function, grep the `npr/` files instead. |
| `errors.md` | Einstein's error table | Quick lookup of an error number. The Reference's Appendix A has the official list, grouped by subsystem. |
| `examples/` | Einstein and NEWT/0 sample scripts | Known-good code to copy the shape of. |
| `../../../tools/toolkit/prelude.ns` | Newton 2.1 platform constants | Whether a proto or ROM constant exists on 2.1, and its magic pointer. |

The Guide and the Reference number their chapters differently (Views is Guide chapter 3 and
Reference chapter 2). `INDEX.md` gives the matching chapter under each heading. Every chapter
file has `[p. N-M]` lines where each printed page starts, so a cross-reference such as "see
page 2-55 in Newton Programmer's Reference" becomes `grep -n "^\[p. 2-55\]" references/npr/02-*.md`.

## How to look things up

From the project root (entries in the Reference are a line holding just the name, followed by
the call syntax):

```sh
# The Reference entry for a function, method or proto
grep -n -A25 -E "^\s*SetValue$" .claude/skills/newtonscript/references/npr/*.md

# Any mention of a name, in all the books
grep -rn "protoLabelInputLine" .claude/skills/newtonscript/references/

# Which file and page covers a topic
grep -n -i "soup change" .claude/skills/newtonscript/references/INDEX.md

# Jump to a printed page that another page refers to
grep -n "^\[p. 9-37\]" .claude/skills/newtonscript/references/npr/09-*.md

# A language built-in function
grep -n -A15 "^StrEqual" .claude/skills/newtonscript/references/nspl/06-built-in-functions.md

# Does this proto exist on Newton OS 2.1?
grep -in "constant protoDragNGo " tools/toolkit/prelude.ns

# What does error -48204 mean?
grep -n -- "-48204" .claude/skills/newtonscript/errors.md .claude/skills/newtonscript/references/npr/appendix-a-error-codes.md
```

Symbols are case-insensitive in NewtonScript, so search with `-i` when unsure of the case.

## Gaps and caveats

- The *Newton Toolkit User's Guide* is not included. It covers Apple's NTK, which this project
  replaces with Einstein's Toolkit and newt64.
- The text came from PDFs: figures are missing (for example the status view pictures in
  `npr/14-...`), and in the Guide and language book some tables and code listings lost their
  line breaks. The Reference and the Formats document kept their layout. Treat code in the books
  as illustration and check syntax against the grammar in `nspl/appendix-d-...`.
- The Guide and the Reference describe Newton OS 2.0. Einstein emulates 2.1 hardware
  (MessagePad 2x00, eMate 300), so everything in them applies, plus the 2.1 additions in `os21/`.
- The OS 2.1 documents are preliminary drafts: some sections say "to be supplied", and details
  may differ from the shipped 2.1 ROM.

## Examples

- `examples/HelloWorld.ns`, `examples/mpg.ns`: complete apps in Einstein Toolkit format. Set
  `kAppName`, `kAppSymbol` and `kAppLabel`, assign the base view template to `newt.theForm`, then
  add each child template with `AddStepForm` and `StepDeclare`. Both use `protoFloatNGo` for the
  base view; for real apps prefer `protoDragNGo` or `protoApp` (see `language.md`). `mpg.ns` uses
  `MakeIconFromFile`, which exists only inside Einstein's Toolkit, not in plain newt64.
- `examples/*.newt`: plain NewtonScript from the NEWT/0 samples (functions, inheritance,
  exceptions) that runs in newt64.
