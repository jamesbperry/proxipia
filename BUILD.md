# Building Proxipia

Proxipia has three components, each built separately:

| Component | Directory | Toolchain | Output |
|---|---|---|---|
| Proxy | `proxy/` | Gradle, JDK | Run with `bin/proxy` |
| Desktop simulator | `simulator/` | Gradle, JDK | Run with `bin/sim` |
| Newton app | `newton/` | newt64 (patched) | `newton/build/Proxipia.pkg` |

The proxy and simulator are conventional Gradle projects. The Newton app has an unusual
toolchain and several pitfalls, and most of this document is about it.

## 1. Proxy and simulator

A JDK is required. On macOS with Homebrew, `brew install openjdk` is sufficient: the
scripts in `bin/` locate it automatically. Otherwise, set `JAVA_HOME`.

    ./gradlew build              # compile everything and run the tests
    ./gradlew :proxy:installDist # the distribution that bin/proxy runs
    bin/proxy --local --development   # Newton port 5450 with no key, development port 5449

If `./gradlew` cannot find Java in a new shell, run `. bin/_java.sh` first. The build runs
on JDK 27 and emits Java 21 bytecode, because Kotlin 2.4 cannot yet target 27.

The proxy requires Microsoft Edge or Google Chrome in `/Applications` and renders every
page through it. See "The browser" in the [README](README.md#the-browser).

### The development port and the simulator

For working on the proxy without a Newton, `--development` opens a second port. It serves
the site-script tools (`bin/site-*`), and each page as 1990s-style HTML with the target
URL encoded in the path:

    http://127.0.0.1:5449/https/www.example.com/path?query=1

Links and forms are rewritten to the same scheme, images are converted to 16-gray GIFs,
and every page ends with **Clean up** and **Rules** links for managing clean-up rules. The
Newton app does not use this port, and the shared key does not protect it, so it accepts
connections from the local machine only. `--development N` uses port N instead of 5449.

    bin/sim --zoom 3             # a Newton-sized window onto the development port

The simulator displays a 320 x 480 (or 480 x 320) 16-gray screen and renders pages with
Swing's HTML 3.2 engine. It is a quick preview, not the app and not an emulator: fonts and
spacing differ from a Newton's. To see the app itself, run it in Einstein (section 4).

Simulator options: `--proxy URL`, `--zoom 1..8`, `--landscape`, `--url ADDRESS`.
`--snapshot FILE [--full]` writes a PNG without opening a window, and
`--selftest FILE [--click X,Y]` drives the real window and saves a screenshot.

## 2. The Newton toolchain: newt64

The app is written in NewtonScript and compiled on the host by **newt64**, an open-source
NewtonScript interpreter and compiler. No Apple development tools and no Newton are needed
to build.

newt64 requires `cmake`, a C compiler, `bison` and `flex`. On macOS the last three ship
with the command-line tools (`xcode-select --install`), and `brew install cmake` provides
the first.

### Clone, patch and build

    git clone https://github.com/MatthiasWM/NEWT64.git ~/src/NEWT64
    cd ~/src/NEWT64
    git checkout 0f1af40a847e2e6d5a620e9f9cfcd65cf45491b6
    git apply /path/to/proxipia/tools/newt64-fixes.patch
    cmake -S . -B build -DCMAKE_BUILD_TYPE=Release
    cmake --build build

This produces `~/src/NEWT64/build/newt64`, which is where the scripts in `newton/` look
for it. To use a different location, set `NEWT64=/path/to/newt64`.

The patch was made against the commit shown. A later commit may work, but the patch may
need to be applied by hand.

### Why the patch is required

Unpatched newt64 generates bytecode in two cases that its own interpreter accepts and
Newton OS rejects. Packages build without warnings and then fail on the device.

| Defect | Symptom on the Newton | Fix in `NewtBC.c` |
|---|---|---|
| The end of every `try ... onexception` block is emitted as `07 00 01`. Newton OS accepts only `07 00 07`. | Error **-48805** whenever a `try` executes. The code is absent from Apple's error tables; it means "unknown bytecode". | `NBCGenCodeEnv`: operand 7 instead of 1 |
| An `if` without an `else`, in a position where its value is used (the last expression of a method, or the right-hand side of `:=`), pushes nothing when the condition is false. | "Sorry, a problem has occurred" with a large number, or `evt.ex.abt.bus` (a bus error), shortly after the method returns. | `NBCGenIfThenElse`: push `nil` in that case |

`newton/build.sh` checks the tool for both fixes before building and aborts with a message
if either is missing.

Two further cases of the second defect are **not** fixed in the tool and must be avoided
in source: a bare `return;` (write `return nil;`) and a function with an empty body.

## 3. The Newton app

    newton/test.sh               # logic tests; must end with ALL PASSED
    newton/build.sh              # writes newton/build/Proxipia.pkg
    newton/build.sh /some/where/Other.pkg   # or write the package elsewhere

`build.sh` concatenates `logic.ns`, `native.ns`, `mascot.ns` and `app.ns` from
`newton/src/` into `newton/build/Proxipia.ns` and passes the result to
`tools/newton-build.sh`. That script wraps it with `tools/toolkit/prelude.ns` (Newton OS
constants), `toolkit-ext.ns` and `epilogue.ns` (which writes the package), and runs newt64.

A build succeeded only if it prints `Wrote package:`. Syntax errors appear as `E:` lines
whose line numbers refer to the concatenated file, `newton/build/Proxipia.ns`, not to the
individual sources.

### What a successful build does and does not verify

- It **does** catch syntax errors, and undefined names in code that executes during the
  build (the view templates at the top level).
- It **does not** execute any method. Method bodies are only compiled, so a misspelled
  function name or a wrong argument count surfaces on the Newton, not at build time.
- `newton/test.sh` covers `logic.ns` only: the code with no views and no Newton OS calls.
  `newton/test-emulator.sh` exercises the app itself in a headless Einstein
  ([`tools/einstein-headless.md`](tools/einstein-headless.md)).

### Generated sources

Two files in `newton/src/` are generated and checked in, so a normal build needs neither
the proxy nor a C compiler:

- `mascot.ns` is the loading mascot as a bitmap, rendered from the proxy's drawing code.
  After changing `Mascot.kt`, regenerate it with
  `bin/proxy --write-mascot newton/src/mascot.ns`.
- `native.ns` is the SHA-1 block function as ARM machine code, compiled from
  `newton/native/sha1.c`. After changing the C source, regenerate it with
  `tools/native-build.sh`, which requires clang.

## 4. Installing and running

**In Einstein.** You need your own MessagePad 2x00 ROM image and, inside the emulated
Newton, Newton Internet Enabler with Einstein's network card driver. Einstein's
Help > Install Essentials provides both.

1. Start the proxy with `bin/proxy --local`, which serves the local machine without a key.
2. Delete any existing Proxipia from Extras: hold the pen on its icon, tap the Routing
   (envelope) button, and choose Delete.
3. Drag `Proxipia.pkg` onto the Einstein window.
4. Open Proxipia. On its first launch it offers Local Mode, already checked, with port
   5450 filled in. Tap Connect.

**On a MessagePad.** Start the proxy with `bin/proxy`, which prints its key at the first
start, along with the address to use. Install the package with your usual package
installer, and enter the address and the key when the app first asks.

## 5. Pitfalls

**Building**

- **Rebuilding newt64 after editing it.** `make` relies on file timestamps. After
  `git stash`, `git checkout` or applying a patch, run `touch src/newt_core/NewtBC.c`
  before building, or you may end up with a stale binary and patched source.
- **newt64 exits with status 0 on errors.** It prints the error and either continues or
  stops silently. The scripts check for `Wrote package:` and `ALL PASSED` for this reason,
  and anything you script should do the same.
- **Names that exist only at build time.** A top-level `name := value` (such as
  `kAppSymbol`) and the helper functions in `prelude.ns` (`vfPen(1)`, `vfInset(1)`,
  `vfRound(4)`) do not exist once the package is built. They are safe in a template's slot
  values. Inside a method they fail on the Newton with **-48807** (undefined variable) or
  **-48808** (undefined function). Use `constant` or a literal number there.
- **Reserved words as method names.** `Do`, `End`, `Loop` and similar are keywords even as
  slot names. The build reports a syntax error at the line that uses one.
- **Line endings.** `"\n"` is a line feed (10) when built with newt64, and the Newton
  renders it as a box. Use `unicodeCR` for a line break on screen. Either works when
  sending to the proxy.

**Installing**

- **Installing over an existing copy fails** with a "Part 0, Type form" alert. Delete the
  existing app first. If installation still fails, restart the Newton (in Einstein:
  Platform > Reset > System Reboot) and try again.
- **-48221** in Einstein's log means "reference to deactivated package": something still
  held a reference to the old copy when it was removed. A restart clears it.

**On the Newton**

- **The proxy and the app must match.** The reply format has changed several times (a
  length header, chunked delivery, then an integrity tag on each reply). An app built from
  one commit will not talk to a proxy built from another: rebuild and restart the proxy,
  and reinstall the app.
- **Do not send while a read is pending.** Calling an endpoint's `Output` from inside its
  input script, with the input spec still set, reboots the Newton. The app clears the
  spec, sends from a deferred call, and sets the spec again when the send completes.
- **Errors that are not numbers.** When the system alert shows a very large number, the
  actual error was a description rather than a code. Every button and tap in the app is
  routed through `Run`, which reports the method, the step and the actual error, and
  writes them to the Log.

## 6. Verifying a build against a known one

Two builds of the same source with a correctly patched tool are identical except for four
bytes: bytes 33 to 36 of the package hold the build time. To compare the rest:

    newton/build.sh /tmp/Check.pkg
    cmp -l /tmp/Check.pkg newton/build/Proxipia.pkg

`cmp -l` lists the bytes that differ. Differences confined to bytes 33 to 36, or none at
all, mean the builds match. Anything else means the source or the tool differs.

This document was verified that way: a fresh clone of newt64 at the commit above, patched
with `tools/newt64-fixes.patch` and built as described in section 2, produced a package
that differed from one built with the original patched tool in bytes 35 and 36 only.
