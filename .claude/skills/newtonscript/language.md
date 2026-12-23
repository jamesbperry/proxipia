# NewtonScript cheat sheet and gotchas

Condensed from *The NewtonScript Programming Language* (`references/nspl/`), the Newton Formats
bytecode spec (`references/formats/02-...`) and, for the Newton OS items, the *Newton
Programmer's Guide* and *Reference* (`references/npg/`, `references/npr/`). Each item names the
file to open for the full rules. When this sheet and a reference disagree, the reference wins.

## Syntax at a glance

```newtonscript
// Line comment          /* block comment */
local count := 0, name := "Kim";     // always declare locals
constant kMaxItems := 20;            // compile-time constant, substituted where used

x := 5;                              // := assigns
if x = 5 then Print("five") else Print("other");
if x > 3 then begin                  // begin ... end groups expressions
    x := x - 1;
    Print("big");
end;

for i := 0 to 9 do Print(i);         // both ends inclusive; "by 2" for steps
foreach slot, value in someFrame do Print(slot);
foreach item in someArray collect item * 2;   // returns a new array
while x > 0 do x := x - 1;
repeat x := x + 1 until x >= 10;
loop begin if x > 20 then break; x := x + 1; end;

f := func(a, b) begin
    return a + b;                    // or just let the last expression be the value
end;
call f with (1, 2);                  // calling a function stored in a variable
MyGlobalFn(1, 2);                    // name(args) calls a GLOBAL function only

obj := {name: "Pat", Greet: func() Print("Hi " & name)};
obj:Greet();                         // message send
obj:?Maybe();                        // send only if the method exists, else nil
self:Helper();                       // send to self (prefer this over a bare :Helper())
inherited:ViewSetupFormScript();     // call the proto's version of the current method

a := [1, 2, 3];   a[0]               // arrays are 0-based
sym := 'mySlot;   obj.(sym)          // path expression with a computed slot name
s := "a" & 1 & "b";                  // & concatenates (numbers become strings)
s2 := "a" && "b";                    // && concatenates with one space: "a b"
c := $A;          nl := $\n;         // characters
if obj.phone exists then ...;        // slot or variable existence

try
    DoRisky();
onexception |evt.ex.fr| do           // NO semicolon before onexception
    Print("failed");
```

## Gotchas, most common first

1. **`=` compares identity for strings, arrays and frames.** `"abc" = "abc"` and `[1,2] = [1,2]`
   are false; numbers, characters, symbols, `nil` and `true` compare by value. Use
   `StrEqual(a, b)` (case-insensitive) or `StrExactCompare` (case-sensitive) for strings.
   (`nspl/02-...`, "Equality and Relational Operators"; StrEqual in `nspl/06-...` and
   `npr/23-utility-functions-reference.md`)
2. **Only `nil` is false.** `0`, `""` and `[]` are all true in `if`/`while`. (`nspl/glossary.md`, Boolean)
3. **Identifiers and symbols are case-insensitive** (case is preserved for display):
   `'Foo` and `'foo` are the same symbol, so `myVar` and `MyVar` are the same variable.
   (`nspl/02-...`, "Symbol")
4. **Never put a semicolon before `onexception`.** The book warns the parser is unforgiving
   about it. A semicolon before `else` is allowed. (`nspl/03-...`, "Exception Handling")
5. **A line that starts with `:` continues the previous expression.** `:Message1()` followed by
   `:Message2()` on the next line sends Message2 to the result of Message1. Write
   `self:Message1();` or end lines with semicolons. (`nspl/05-...`, "Inheritance")
6. **Always use `local`.** Without it, assigning to a name that already exists as a global or as
   an inherited slot changes that slot instead of making a new variable. (`nspl/02-...`, "Local")
7. **Quoted literals are shared, constructors are fresh.** `'{a: 1}` and `'[1, 2]` are built once
   at compile time and every evaluation returns the same object; in a package that object is
   read-only. `{a: 1}` and `[1, 2]` build a new object each time. String literals are also
   read-only: `Clone` them before destructive calls such as `StrMunger`.
   (`nspl/01-...`, "In-Line Object Syntax"; `nspl/06-...`, IsReadOnly, StrMunger)
8. **`f(x)` only calls global functions.** For a function object held in a variable or slot,
   use `call f with (x)`, or send it as a message if it is a method. (`nspl/04-...`, "Call With")
9. **Integers are 30-bit**: −536870912 to 536870911. Overflow gives an undefined result, not an
   error. `/` returns an integer only when the division is exact, otherwise a real; use `div`
   for integer division and `mod` for the remainder.
   (`nspl/02-...`, "Integer"; `formats/02-...`, divide and div)
10. **Assigning to an inherited slot copies it.** Assigning to a slot found through `_proto`
    creates a new slot in the frame you assigned through; the proto (often a read-only template
    in the package) is untouched. (`formats/02-...`, "Assignment"; `nspl/05-...`)
11. **`for` loop counters** are declared automatically and must not be changed in the loop body;
    their value after the loop is undefined. (`nspl/03-...`, "For")
12. **Lookup order**: variables are found lexically first (locals, then enclosing functions),
    then through `self` along `_proto` and then `_parent`, then globals.
    (`formats/02-...`, find-var; `nspl/05-...`)
13. **Global function definitions in a package** (`global f(x) ...` or `func f(x) ...` at top level)
    exist only at build time in NTK-style tools; on the device they are "unknown global
    function". Put functions in your app's frames instead. (`nspl/04-...`, "Global Function Declaration")

## Newton OS habits that matter

- **Templates are read-only; views are writable.** A view is created from its template and
  inherits from it through `_proto`. Change what is on screen with `SetValue(view, 'slot, value)`:
  it marks the view for redrawing, redraws at once for `viewBounds`, `viewFormat`,
  `viewJustify`, `viewFont` and `viewFlags`, and creates the slot if the view lacks it. Plain
  assignment changes the slot without redrawing. (`npg/03-views.md`; SetValue in
  `npr/02-views-reference.md`)
- **Application base view**: use `protoApp` (title bar and status bar) or `protoDragNGo` (movable,
  with a close box). The Reference recommends `protoDragNGo` over `protoFloatNGo` for a base
  view because floating interferes with some system services, even though Einstein's sample
  scripts use `protoFloatNGo`. (`npr/01-getting-started-reference.md`, protoApp;
  `npr/06-controls-reference.md`, protoFloatNGo)
- **Application symbol**: `'|AppName:SIGNATURE|`, with vertical bars because of the colon.
  Use the same signature suffix for your soups and global slots. (`npg/02-getting-started.md`,
  "Developer Signature Guidelines")
- **Soups**: use union soups (`RegUnionSoup`, `GetUnionSoupAlways`) and the *Xmit* calls
  (`uSoup:AddToDefaultStoreXmit`, `EntryChangeXmit`, ...) so other apps are notified of
  changes. To keep the soup definition while the app is closed, call `UnRegUnionSoup` only from
  your `RemoveScript`. (`npg/11-data-storage-and-retrieval.md`; the entries in
  `npr/09-data-storage-and-retrieval-reference.md`)
- **Install and remove**: `InstallScript` and `RemoveScript` run when the package is activated
  and removed; clean up anything you registered. (`npg/02-getting-started.md`;
  `npr/01-getting-started-reference.md`)
- **Newton OS 2.1 additions** (grayscale, keyboard commands, `protoTXView`, sound input) are in
  `references/os21/`. They do not exist on 2.0 devices and some cause exceptions there.

## Not in standard NewtonScript (NEWT/0 and Toolkit extras)

newt64 accepts some syntax a Newton does not, such as binary literals, variable-length
arguments, and `#UNBIND`. Running `newt64 --newton` rejects them. It also has helper functions
(file I/O, regular expressions, `MakeBinaryFromHex`, `MakePkg`, `SaveBinary`) that exist only on
the desktop. Use those helpers only in build scripts, never in code that runs on the Newton.
Einstein's Toolkit adds `MakeIconFromFile`, `AddStepForm` and `StepDeclare` (the last two are
original NTK build-time functions).
