# NewtonScript Programming Language, Appendix E: Quick Reference Card

> Source: The NewtonScript Programming Language (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. E-1]
The following pages of this appendix contain a quick reference card for the
NewtonScript programming language.

. slot access left-to-right
: message send left-to-right:? conditional message send[] array element left-to-right- unary minus left-to-right<< left shift left-to-right>> right shift* multiply left-to-right/ float divisiondiv integer divisionmod remainder+ add - subtract left-to-right& concatenate (string rep ofexprs) left-to-right&& concatenate with 1 space betweenexists variable & slot existence none< less than left-to-right<= less than or equal> greater than>= greater than or equal= equal (pointer equality)<> not equal (pointer inequality)not logical not left-to-rightand logical and short left-to-right
or logical or circuit
:= assignment right-to-left
Constructs Using Inheritance Lookup proto parentslot XX
frame.slot
X
frame.(pathExpr) XGetVariable(frame,slot) XXGetSlot(frame,slot)frame:message() frame:?message()
:message() XX
inherited:message() inherited:?message()
X
symbol exists XXframe.slot exists
X
frame.(pathExpr) exists
X
frame:message exists :message exists XXHasVariable(frame,slot) XXHasSlot(frame,slot)
NewtonScript Reference Card
NewtonScript Description EvaluationOperator

pression Value
in exprList end value of last statment in exprListurn [ expr ] nil or expr
xpr then expr value of expr or nil
xpr then expr1 else expr2 value of expr1 or expr2
p expr value of break
var := expr1 to expr2 do expr nil or value of breakvar := expr1 to expr2 by step do expr
each [ slot, ] val in frameOrArray do expr nil or value of break
each [ slot, ] val deeply in frame do expr (deeply in follows _proto slots)
each [ slot, ] val in frameOrArray collect expr array of collected expr values or value of break
each [ slot, ] val deeply in frame collect expr (deeply in follows _proto slots)
le expr do expr nil or value of break expressioneat exprList until expr nil or value of break expressionak [ expr ] nil or exprl functionObject with (argList) value functionObject returns
exprList onexception exceptionSymbol do expr … value of last expr in exprList or of the executed onexception
Throw(exSym, datum), CurrentException(), Rethrow() t.ex| {name: exceptionSymbol, error: integer} t.ex.msg| {name: exceptionSymbol, message: string} t.ex;type.ref| {name: exceptionSymbol, data: datum}
Examples Comments SPrintObject ClassOf PrimClassOf
r 42, 0x5BA6, -99 -229 … 229-1 (-536870911…+536870912) base 10 Int Immediate
1000.02,-3.14,1.0e5, 1.e-12 SANE double, 15-16 digits, exponent: -308…308 1,000.02 real Binary
an nil don’t quote null string Weird_Immediate Immediate
true Boolean
cter $a, $7, $\\, $\F0, $\uF7FF $\xx for hex, $\uxxxx for unicode hex one char string Char Immediate
“abc”, “\n”,”\t”,”\””,”\\” abc, newline, tab, double quote, backslash the string String Binary
l hiho, baz_1, |evt.ex.msg| 254 chars, [a-z, A-Z, 0-9, _ ], vbars allow any char symbol name Symbol Binary
[arrayClass: e1,e2,e3] class optional, trailing comma allowed null string array class or Array Array
{slot1: val1, slot2: val2} trailing comma allowed null string class slot or Frame Frame
