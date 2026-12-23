# NewtonScript Programming Language, Appendix D: NewtonScript Syntax Definition

> Source: The NewtonScript Programming Language (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. D-1]
The definitions in this document are presented in two forms, as an extended
BNF, and as bubble diagrams, defined as follows:
Bubble
Diagram Extended BNF Description
terminal Oval boxes / courier text indicates a
word or character that must appear
exactly as shown. Ambiguous
terminal characters are enclosed in
single quotes (‘’).
nonterminal Rectangular boxes / italics indicate a
word that is defined further.
[] Dashed lines / brackets indicate that
the enclosed item is optional.
{choose|one} Forked arrows / a group of words,
separated by vertical bars (|) and
grouped with curly brackets, indicates
an either/or choice.
[]* A dashed box with a repeating arrow /
an asterik (*) indicates that the
preceding item(s), which is enclosed in
square brackets, can be repeated zero
or more times.
[]+ A solid box with a repeating arrow / a
plus sign (+) indicates that the
preceding item(s), which is enclosed in
square brackets, can be repeated one or
more times.
terminal
non-terminal
optional optional
option 1
choice
option 2
repeat/optional
repeat

[p. D-2]
About the Grammar 6
The grammar is divided into two parts: the phrasal and lexical grammars.
In the phrasal grammar, whitespace is insignificant. Space, tab, return,
and linefeed characters are considered whitespace. Comments are
effectively considered whitespace. Comments consist of the characters
between /* and */ (not nested), and between // and a return or
linefeed character.
In the lexical grammar, the nonterminals are characters rather than tokens
and whitespace is significant.
Because almost every construct of the language is an expression, many
productions ending in expression are ambiguous; the ambiguity is resolved
in favor of extending the expression as long as possible. For example, while
true do 2+2 is parsed as while true do (2+2) rather than (while
true do 2)+2. The specific productions affected by this rule are functionconstructor, assignment, iteration, if-expression, break-expression, tryexpression, initialization-clause, return-expression, and global-function-decl.
Phrasal Grammar 6
input:
[constituent [ ; constituent ]* [;] ]
constituent ; constituent ;

[p. D-3]
constituent:
{ expression | global-declaration }
expression:
{ simple-expression | compound-expression | literal | constructor | lvalue |
assignment | exists-expression | function-call | message-send | if-expression |
iteration | break-expression | try-expression | local-declaration |
constant-declaration | return-expression }
simple-expression:
{ expression binary-operator expression | unary-operator expression | (
expression ) | self }
expression global-declaration
compound-expression literal constructor lvalue assignment
exists-expression functional-call message-send if-expression iteration break-expression
try-expression local-declaration constant-declaration return-expression
simple-expression
expression
expression
expression expression
()
self
binary-operator
unary-operator

[p. D-4]
binary-operator:
{ arithmetic-operator | relational-operator | boolean-operator | string-operator }
arithmetic-operator:
{ + | - | * | / | div | mod | << | >> }
relational-operator:
{ = | <> | < | > | <= | >= }
boolean-operator:
{ and | or }
string-operator:
{ & | && }
unary-operator:
{ - | not }
arithmetic-operator relational-operator boolean-operator string-operator
+- */ div mod << >>
= <> < > <= >=
and or
& &&
- not

[p. D-5]
compound-expression:
begin expression-sequence end
expression-sequence:
[ expression [ ; expression ]* [ ; ] ]
literal:
{ simple-literal | ' object }
simple-literal:
{ string | integer | real | character | true | nil }
object:
{ simple-literal | path-expression | array | frame }
path-expression:
symbol [ . symbol ]+
begin expression-sequence end
expression expression ; ;
object
simple-literal
'
string integer real character true nil
simple-literal path-expression array frame
symbol . symbol

[p. D-6]
Note
Each dot in ' symbol . symbol ... is ambiguous: it could be a
continuation of the path expression or a slot accessor.
NewtonScript uses the first interpretation: 'x.y.z is one
long path expression and not the expression: ('x).y.z. ◆
array:
‘[’ [ symbol : ] [ object [ , object ]* [ , ] ] ‘]’
frame:
‘{’ [ frame-slot [ , frame-slot ]* [ , ] ] ‘}’
frame-slot:
symbol : object
constructor:
{ array-constructor | frame-constructor |function-constructor }
array-constructor:
‘[’ [ symbol : ] [ expression [ , expression ]* [ , ] ] ‘]’
[ symbol : object , object , ]
{ frame-slot , frame-slot , }
symbol object :
array-constructor frame-constructor function-constructor
[ symbol : expression , expression , ]

[p. D-7]
Note
'[' symbol : symbol ( … is ambiguous: the first symbol could
be a class for the array, or a variable to be used as the
receiver for a message send. NewtonScript uses the first
interpretation. ◆
frame-constructor:
‘{’ [ frame-constructor-slot [ , frame-constructor-slot ]* [ , ] ] ‘}’
frame-constructor-slot:
symbol : expression
function-constructor:
func [ native ] ( [formal-argument-list ] ) expression
formal-argument-list:
{formal-argument [ , formal-argument ]*
formal-argument:
[ [type ] symbol
{ frame-constructor-slot , frame-constructor-slot , }
symbol expression :
func native ( formal-argument-list ) expression
formal-argument , formal-argument
type symbol

[p. D-8]
type:
{ int | array }
lvalue:
{ symbol | frame-accessor | array-accessor }
frame-accessor:
expression . { symbol | ( expression ) }
array-accessor:
expression ‘[’ expression ‘]’
assignment:
lvalue := expression
exists-expression:
{ symbol | frame-accessor | [ expression ] : symbol } exists
int array
symbol frame-accesor array-accessor
expression
symbol
expression . ()
expression expression [ ]
lvalue : = expression
: symbol
exists
symbol
frame-accessor
expression

[p. D-9]
function-call:
{ symbol ( [ actual-argument-list ] ) |call expression with ( [
actual-argument-list ] ) }
actual-argument-list:
expression [ , expression ]*
message-send:
[ { expression | inherited } ] { : | :? } symbol ( [ actual-argument-list ] )
if-expression:
if expression then expression [ ; ] [ else expression ]
Note
An else clause is associated with the most
recent unmatched then clause. ◆
iteration:
{ infinite-loop | for-loop | foreach-loop | while-loop | repeat-loop }
)
( actual-argument-list )
( actual-argument-list
call with
symbol
expression
expression , expression
( :
: ?
)
inherited
expression
symbol actual-argument-list
if expression then expression ; else expression
infinite-loop for-loop foreach-loop while-loop repeat-loop

[p. D-10]
infinite-loop:
loop expression
for-loop:
for symbol := expression to expression [ by expression ] do expression
foreach-loop:
foreach symbol [ , symbol ] [ deeply ] in expression { do | collect }
expression
while-loop:
while expression do expression
repeat-loop:
repeat expression-sequence until expression
loop expression
symbol expression to expression
by expression
for : =
do expression
symbol symbol , deeply in expression
expression
foreach
do
collect
while expression expression do
repeat expression-sequence expression until

[p. D-11]
break-expression:
break [ expression ]
try-expression:
try expression-sequence [ onexception symbol do expression [ ; ] ]+
local-declaration:
local [ type-specifier ] initalization-clause [ , initalization-clause ]*
type-specifier:
{ array | int }
initialization-clause:
symbol [ := expression ]
constant-declaration:
constant constant-init-clause [ , constant-init-clause ]*
break expression
try expression sequence onexception symbol do expression ;
local type-specifier initialization-clause , initialization-clause
array int
symbol : = expression
constant constant-init-clause , constant-init-clause

[p. D-12]
constant-init-clause:
symbol := expression
return-expression:
return [ expression ]
global-declaration:
{ global initialization-clause | global-function-decl }
global-function-decl:
{ global | func } symbol ( [ formal-argument-list ] ) expression
Lexical Grammar 6
string:
" character-sequence "
symbol : = expression
return expression
global-function-decl
global initialization-clause
formal-argument-list expression
func
(
global
symbol )
"" character-sequence

[p. D-13]
character-sequence:
[ { string-character | escape-sequence } ]* [ truncated-escape ]
string-character:
<tab or any ASCII character with code 32-127 except ‘"’ or ‘\’>
escape-sequence:
{ \ { " | \ | n | t } | \ u [ hex-digit hex-digit hex-digit hex-digit ]* \ u }
truncated-escape:
\ u [ hex-digit hex-digit hex-digit hex-digit ]*
truncated-escape
escape-sequence
string-character
hex-digit hex-digit hex-digit hex-digit
\
\ u \ u
"
\
n
t
\ u hex-digit hex-digit hex-digit hex-digit

[p. D-14]
symbol:
{ { alpha | _ } [ { alpha | digit | _ } ]* |
‘|’ [ { symbol-character | \ { ‘|’ | \ } ]* ‘|’ }
Note
Reserved words are excluded from
the nonterminal symbol. ◆
symbol-character:
<any ASCII character with code 32-127 except '|' or '\'>
integer:
[ - ] { [ digit ]+ | 0x [ hex-digit ]+ }
real:
[ - ] [ digit ]+ . [ digit ]* [ { e | E } [ - ] [ digit ]+ ]
_
alpha alpha
_ digit
| |
\
|
symbol-character
\
-
x hex-digit
digit
0
- e
E
digit . digit - digit

[p. D-15]
character:
$ { non-escape-character | \ { \ | n | t | hex-digit hex-digit |u hex-digit
hex-digit hex-digit hex-digit } }
non-escape-character:
<any ASCII character with code 32-127 except '\'>
alpha:
<A–Z and a–z>
digit:
{ 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 }
hex-digit:
{ digit | a | b | c | d | e | f | A | B | C | D | E | F }
$
non-escape-character
hex-digit
hex-digit
\
t
u
n
\
hex-digit
hex-digit hex-digit hex-digit
0 2 34 1 56 789
digit abcdefA B CDE F

[p. D-16]
reserved-word:
{ and | begin | break | by | call | constant | deeply | div | do |
else | end | exists | for | foreach | func | global | if | in |
inherited | local | loop | mod | native | not | onexception | or
| repeat | return | self | then | to | try | until | while | with }
Operator Precedence 6
The precedence of operators, from highest to lowest, is shown in Table 2-5 on
page 2-39.
and break by call constant deeply begin div else end
exists for func global if in inherited local foreach loop mod
native not onexception repeat return self then to try or until while with
do
