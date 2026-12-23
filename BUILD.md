# Building Proxipia

Proxipia has three parts that build separately:

| Part | Folder | Built with | Result |
|---|---|---|---|
| Proxy | `proxy/` | Gradle and a JDK | `bin/proxy` runs it |
| Mac test window | `simulator/` | Gradle and a JDK | `bin/sim` runs it |
| Newton app | `newton/` | newt64, with two fixes | `newton/build/Proxipia.pkg` |

The proxy and simulator are ordinary Gradle projects. The Newton app is the part with
traps, and most of this page is about it.

## 1. Proxy and simulator

You need a JDK. On a Mac with Homebrew, `brew install openjdk` is enough: the scripts in
`bin/` find it by themselves. Otherwise set `JAVA_HOME`.

    ./gradlew build              # compiles everything and runs the tests
    ./gradlew :proxy:installDist # what bin/proxy runs
    bin/proxy                    # web port 8080, Newton port 8081

If `./gradlew` cannot find Java in a fresh shell, run `. bin/_java.sh` first.

The proxy needs Microsoft Edge or Google Chrome installed in `/Applications`: it reads every
page through one of them and has no browser of its own (`RUNNING.md`, section 2).

## 2. The build tool for the Newton app: newt64

The Newton app is NewtonScript. It is compiled on the Mac by **newt64**, an open-source
NewtonScript interpreter and compiler. No Apple tool and no Newton is needed to build.

newt64 needs `cmake`, a C compiler, `bison` and `flex`. The last three come with Apple's
command-line tools (`xcode-select --install`); `brew install cmake` adds the first.

### Get it, fix it, build it

    git clone https://github.com/MatthiasWM/NEWT64.git ~/src/NEWT64
    cd ~/src/NEWT64
    git checkout 0f1af40a847e2e6d5a620e9f9cfcd65cf45491b6
    git apply /path/to/proxipia/tools/newt64-fixes.patch
    cmake -S . -B build -DCMAKE_BUILD_TYPE=Release
    cmake --build build

The result is `~/src/NEWT64/build/newt64`. The scripts in `newton/` look for it there; to
use another copy, set `NEWT64=/path/to/newt64`.

The commit above is the one the patch was made against. A newer one may work, but the
patch may then need applying by hand.

### Why the patch is not optional

Unpatched newt64 compiles two things in a way that its own interpreter accepts and Newton
OS does not. Packages build without any warning and then fail on the Newton.

| What newt64 gets wrong | What you see on the Newton | The fix in `NewtBC.c` |
|---|---|---|
| The end of every `try ... onexception` is written as bytes `07 00 01`. Newton OS only knows `07 00 07`. | Error **-48805** whenever a `try` runs. This number is missing from Apple's error tables; it means "bytecode unknown to the interpreter". | `NBCGenCodeEnv`: operand 7 in place of 1 |
| An `if` with no `else`, where the value is used (the last statement of a method, or the right side of `:=`), leaves nothing behind when the condition is false. | "Sorry, a problem has occurred" with a large number, or `evt.ex.abt.bus` (a bus error), shortly after the method returns. | `NBCGenIfThenElse`: push nil in that case |

`newton/build.sh` tests the tool for both fixes before it builds and stops with a message
if either is missing.

Two more cases of the second kind are **not** fixed in the tool, so avoid them in the
source: a bare `return;` (write `return nil;`) and a function with an empty body.

## 3. The Newton app

    newton/test.sh               # logic tests; must end with ALL PASSED
    newton/build.sh              # writes newton/build/Proxipia.pkg
    newton/build.sh /some/where/Other.pkg   # or write the package somewhere else

`build.sh` joins `newton/src/logic.ns`, `newton/src/mascot.ns` and `newton/src/app.ns` into
`newton/build/Proxipia.ns`, then hands that to `tools/newton-build.sh`, which wraps it in
`tools/toolkit/prelude.ns` (Newton OS constants), `toolkit-ext.ns` and `epilogue.ns` (which
writes the package) and runs newt64 on the result.

A build is good only if it prints `Wrote package:`. A syntax error prints `E:` lines with a
line number in the joined file, `newton/build/Proxipia.ns`, not in the source files.

### What a successful build does and does not tell you

- It **does** catch syntax errors, and unknown names in the parts of the source that run
  during the build (the view templates at the top level).
- It **does not** run any method. Code inside methods is only compiled, so a misspelled
  function or a wrong argument shows up on the Newton, not here.
- `mascot.ns` is the waiting mascot as a bitmap, made from the proxy's drawing of it. It is
  kept in the repository; after changing `Mascot.kt`, make it again with
  `bin/proxy --write-mascot newton/src/mascot.ns`.
- The tests cover `logic.ns` only: the code with no views and no Newton OS calls.

## 4. Installing and running it

**In the Einstein emulator** (needs your own MessagePad 2x00 ROM image and, inside the
emulated Newton, Newton Internet Enabler with Einstein's network card driver; Einstein's
Help > Install Essentials has both):

1. Start the proxy with `bin/proxy`.
2. Delete any Proxipia already in Extras: hold the pen on its icon, tap the Routing
   (envelope) button, choose Delete.
3. Drag `Proxipia.pkg` onto the Einstein window.
4. Open Proxipia, tap Prefs, tap **Use local emulation defaults**, tap Save.

**On a MessagePad:** start the proxy with `bin/proxy --host 0.0.0.0`, install the package
with your usual package installer, and write the Mac's address in Prefs. This has not been
tried yet.

## 5. Gotchas

**Building**

- **Rebuilding newt64 after editing it.** `make` decides by file time. After `git stash`,
  `git checkout` or applying a patch, run `touch src/newt_core/NewtBC.c` before building,
  or you can end up with an old binary and a patched source.
- **newt64 exits 0 on errors.** It prints the error and carries on or stops silently. The
  scripts check for `Wrote package:` and `ALL PASSED` for that reason; do the same in
  anything you script.
- **Names that exist only during the build.** A top-level `name := value` (such as
  `kAppSymbol`) and the helper functions in `prelude.ns` (`vfPen(1)`, `vfInset(1)`,
  `vfRound(4)`) are gone once the package is made. They are fine in a template's slot
  values. Inside a method they fail on the Newton with **-48807** (undefined variable) or
  **-48808** (undefined function). Use `constant` or a plain number there.
- **Reserved words as method names.** `Do`, `End`, `Loop` and the like are keywords, even
  as slot names; the build reports a syntax error at the line that uses one.
- **Line ends.** `"\n"` is a line feed (10) when built with newt64, and the Newton draws a
  box for it. Use `unicodeCR` for a line break on screen. Towards the proxy either works.

**Installing**

- **Installing over an old copy fails** with a "Part 0, Type form" alert. Delete the old
  app first. If it still fails, restart the Newton (in Einstein: Platform > Reset >
  System Reboot) and install again.
- **-48221** in Einstein's log means "reference to deactivated package": something still
  held on to the old copy when it was removed. A restart clears it.

**On the Newton**

- **The proxy and the app change together.** The reply format has changed several times
  (length header, then sending in pieces). An app from one commit will not talk to a
  proxy from another: rebuild and restart the proxy, and reinstall the app.
- **Do not send while a read is set up.** Calling an endpoint's `Output` from inside its
  input script, with the input spec still set, restarted the Newton. The app drops the
  spec, sends from a deferred call, and listens again when the send completes.
- **Errors that are not numbers.** When the system alert shows a huge number, the real
  error was a description, not a code. Every button and tap in the app goes through
  `Run`, which shows the method, the step and the real error, and writes it to the Log.

## 6. Checking a build against a known one

Two builds of the same source with a correctly fixed tool are the same except for four
bytes: bytes 33 to 36 of the package hold the time it was built. Compare the rest:

    newton/build.sh /tmp/Check.pkg
    cmp -l /tmp/Check.pkg newton/build/Proxipia.pkg

`cmp -l` lists the bytes that differ. Lines for bytes 33 to 36 only (or no lines at all)
mean the builds match. Anything else means the source or the tool differs.

This page was checked that way: a fresh clone of newt64 at the commit above, patched with
`tools/newt64-fixes.patch` and built as in section 2, produced a package that differed
from the one built with the original patched tool in bytes 35 and 36 alone.
