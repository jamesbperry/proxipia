# NewtonScript Programming Language, Chapter 2: Objects, Expressions, and Operators

> Source: The NewtonScript Programming Language (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 2-1]
This chapter discusses objects, expressions, and operators.
Objects and the Class System 2
The semantic type of an object is identified by a class. The Newton object
system has four built-in primitive classes which describe an object’s basic
type. They are:
■ Immediate
■ Binary
■ Array
■ Frame

[p. 2-2]
You can determine the primitive class of an object, obj, by executing the
expression PrimClassOf(obj). Similarly, you can determine the class of
an object, obj, by executing the expression ClassOf(obj). A number of
functions exist to check if an object is of a particular type, which are faster
than ClassOf and PrimClassOf. These are IsArray, IsFrame, IsInteger,
IsSymbol, IsCharacter, IsReal, and IsString. These and the other
Newton built-in functions are documented in Chapter 6, “Built-In Functions.”
The primitive classes are of two categories: immediates and reference objects.
The reference object category is composed of the binary, array, and frame
classes. See “Immediate and Reference Values” beginning on page 2-5 for
a more detailed discussion of the differences between these two categories
of objects.
Objects with Immediate as their primitive class can be further identified as
belonging to a class of Int, Char, or Boolean. System-defined objects with
Binary as their primitive class can also be further identified as belonging to
a class of Symbol, String, or Real. NewtonScript also allows user-defined
classes for reference objects.
The NewtonScript class structure is shown in Figure 2-1
Classes function as semantic types that inform the system about the data in a
reference object. For example, the class 'string indicates a binary object
containing a string and the class 'phoneNumber indicates a string containing
a phone number. With this knowledge, a Newton device could use phone
numbers in ways it would not use other strings (to dial a phone, for instance.)

[p. 2-3]
Figure 2-1 NewtonScript built-in classes
Classes and Subclasses 2
NewtonScript provides the SetClass(obj, classSymbol) function to assign a
class, classSymbol, to a reference object, obj. Arrays and frames also have
internal mechanisms for setting user-defined classes, but for binary objects
the SetClass function must be used. These mechanisms are described in
“Array” beginning on page 2-15, and “Frame” beginning on page 2-17.
Primitive Classes
Reference
Reference
Reference
Reference
Array
0
1
2
3
Slot1
Slot2
Slot3
Slot4
Frame
Classes
Binary
Reference
Reference
Reference
Reference
String Real
"A string" 3.14159
Int Char Boolean
42 $A true
Symbol
'someSymbol
Immediate
Value
Binary
Data

[p. 2-4]
Class symbols are arranged in a hierarchy; that is, some classes have
subclasses. This allows objects to have more precise semantic definitions,
while preserving the logical structure of these definitions.
To create a subclass add a period (.) and a symbol to the class name. For
example, '|rectangle.square| is a subclass of 'rectangle. Thus, a
class symbol X is a subclass of a class symbol Y if either X is the same as Y, or
Y is a prefix of X at a period (.) boundary. Everything is a subclass of the
empty symbol ||.
The symbol added after the period cannot, of course, itself contain a period
(.). And neither symbol can contain a semicolon (;), which is reserved for
future expansion. Furthermore, a class symbol that contains periods (.),
must be surrounded by vertical bars (|), this is required by the syntax of a
symbol which is described in “Symbol” beginning on page 2-12.
You can use the built-in function IsSubclass(x, y) to determine if x is a
subclass of y. You can determine if an object obj is of class x or any subclass
of x by using the function IsInstance(obj, x). Note that this is just
shorthand for IsSubclass(ClassOf(obj), x). For more information
about these functions see Chapter 6, “Built-In Functions.”
Note
The period method of creating subclasses is new to
NewtonScript; it is not supported by the NewtonScript
interpreter on 1.x Newton devices. If your application might
be run on a 1.x machine, do not use this mechanism. ◆
Adding classes to objects increases the complexity of your application. If you
do not need to, do not add a class to your objects.
Note also that the there is no subclass relationship in the sense being
discussed in this section between the built-in primitive classes and those
classes that are derived from them. String, for example, is not a subclass
of Binary.
The only class whose subclasses are important to the NewtonScript builtin functions is 'string. There are several string-manipulation functions
that require their arguments to have either the class 'string or a subclass
of 'string.

[p. 2-5]
A number of class symbols are automatically understood by the Newton
system to be subclasses of 'string. These are: 'company, 'address,
'title, 'name, 'phone, 'homePhone, 'workPhone, 'faxPhone,
'otherPhone, 'carPhone, 'beeperPhone, and 'mobilePhone.
To create other subclasses of 'string, e.g. 'firstName, define the class
explicitly as '|string.firstName|.
Immediate and Reference Values 2
In NewtonScript, values are stored in 32 bits, two of which are used for class
information. Immediate objects (integers, characters, and Booleans) contain
their values within the remaining 30 bits. Reference objects, (binaries, arrays,
and frames) on the other hand, contain a reference to the area of memory
where their data resides.
This is an important distinction to keep in mind when assigning values to a
variable. When a variable is assigned an immediate object, that object is
copied directly into the variable. When a variable is assigned a reference
object, on the other hand, only a reference to the object is copied in.
The behavior caused by this can be somewhat confusing. Consider, for
example the following code fragment:
local a := {x: 1, y: 3};
local b := a;
a.x := 2;
// at this point b.x = 2
The first line declares a local variable, a, and assigns to it a frame with two
slots – named x and y – whose values are 1 and 3, respectively.
The second line creates another local variable, b, and assigns to it the value
of a, which is a reference to the frame object created in the first line. Thus
both local variables a and b now refer to the same are of memory.
The third line (a.x := 2;) changes the value of the x slot. Since both
variables a and b refer to the same frame, the value of b.x now also equals

[p. 2-6]
2, though it was not explicitly assigned. You can see these results in
Figure 2-2.
Figure 2-2 NewtonScript code sample
Consider now the C code:
struct foo {
 int x,y;
 };
foo a;
foo b;
a.x = 1;
a.y = 3;
b = a;
a.x = 2;
// at this point b.x = 1
a.x : = 2;
reference
local a : = {x:1, y:3}; a
reference
a
reference
b
reference
a
reference
b
x 2
y 3
x 1
y 3
x 1
y 3
local b : = a;

[p. 2-7]
In this example there are two separate struct objects, a and b, residing in
separate areas of memory. Each struct contains two integers, x and y. The
integer a.x is assigned the value 1. The value of struct a is saved in
struct b and a.x then is set to 2. As you would expect, the value of b.x is
unchanged at this point (it is still 1.) The results of this code example are
shown in Figure 2-3.
Figure 2-3 C code sample
Note that assignments of references in NewtonScript are handled in the same
manner as assignments of arrays and strings in C, since arrays and strings in
C are pointers. Thus NewtonScript does not fundamentally differ from C in
this respect.
a.x = 2;
x 1
y 3
a
a
x 1
y 3
b
x 1
y 3
a
x 2
y 3
b
x 1
y 3
a.x = 1;
a.y = 3;
b = a;

[p. 2-8]
The NewtonScript Objects 2
This section individually discusses the objects listed in “NewtonScript
built-in classes” on page 2-3: characters, Booleans, integers, reals, symbols,
strings, arrays, and frames.
Character 2
$ { nonEscapeCharacter |\ { \ | n | t |hexDigit hexDigit |
u hexDigit hexDigit hexDigit hexDigit } }
Characters in the standard character set are specified in your code by the
dollar sign ($) and
■ a backslash escape character (\) followed by a special character
specification such as, \, n, and t, or by 2 hexadecimal digits
■ a backslash escape character (\) followed by u (for Unicode) and four
hexadecimal digits
■ a non-escape character
The character set in Newton is stored as Unicode, in two bytes, to facilitate
international conversions. By design, the first 128 characters match the ASCII
character set. You must use Unicode character codes to specify special
characters other than the ASCII character set.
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

[p. 2-9]
Characters are immediate objects. (For more information about immediate
objects see “Immediate and Reference Values” beginning on page 2-5.)
nonEscapeCharacter Consists of any ASCII character with code 32-127 except
the back slash (\).
hexDigit Consists of: {0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9| a |
b| c | d | e | f | A | B | C | D | E | F}
For example, $a or $7 represent the characters “a” and “7”, respectively.
Special characters like “π” must be specified as Unicode (16-bit) characters
by using the four-digit hex character code preceded by $\u. For example, the
Unicode equivalent of “π” is: $\u03C0.
You specify a new line by imbedding the code $\n in a string. Special
character codes are summarized in Table 2-1.
See Appendix B, “Special Character Codes,” for a list of the special
characters and their Unicode equivalents.
Boolean 2
NewtonScript defines only one Boolean constant, true. Functions and
control structures use nil as false and anything else as true. When you don't
have anything else to use as true, use the special immediate true.
Table 2-1 Characters with special meanings
Character code Meaning
$\n newline character
$\t tab character
$\\ backslash character
$\ hexDigit hexDigit hexadecimal
$\u hexDigit hexDigit hexDigit hexDigit Unicode

[p. 2-10]
Integer 2
[ - ] {[ digit ]+ | 0x [hexDigit ]+}
All integers in NewtonScript can be written in either decimal or hexadecimal.
When a digit is prefixed with zero and the letter x (0x) it signifies a
hexadecimal value. The optional minus sign (-) before a digit signifies a
negative integer. Here are some examples of integers:
13475 -86 0x56a
Integers range from 536870911 through -536870912. When that limit is
exceeded behavior is undefined.
Integers are immediate objects. (For more information about immediate
objects see “Immediate and Reference Values” beginning on page 2-5.)
digit Consists of: {0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9}
hexDigit Consists of: {digit | a | b| c | d | e | f | A | B | C | D
| E | F}
Note
The integer -536870912 can’t be specified as
a literal but it can be computed. ◆
-
x hex-digit
digit
0

[p. 2-11]
Real 2
[-] [digit ]+.[ digit ]* [ { e | E } [ - ] [ digit ]+
A real number consists of one or more digits followed by a decimal point
with zero or more additional digits. The optional minus (-) at the start
indicates a negative number. You can specify scientific notation by placing
the letter e (upper or lower case) directly after the last digit and following
it with a negative or positive digit in the range of -308 to +308.
digit Consists of: {0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9}
NewtonScript floating point real numbers are represented internally in
double precision; 64 bits. They have approximately 15 decimal digits of
precision. Some examples of real numbers include:
-0.587 123.9 3.141592653589
Here are some examples of exponential notation used to represent
real numbers:
763.112e4 87.3789E-45 -34.2e6 69.e-5
Real numbers are stored as binary objects and have the class Real.
- e
E
digit . digit - digit

[p. 2-12]
Symbol 2
{ { alpha | _ } [ { alpha | digit | _ } ]* |
'|' [ { symbolChar| \ { '|' | \ } ]* '|'}
A symbol is an object used as an identifier. NewtonScript uses symbols to
name variables, classes, messages, and frame slots. You can also use symbols
as simple identifying values, as you would use enumerated types in other
languages.
Symbol names may be up to 254 characters long and may include any
printable ASCII character; for instance, |Weird%Symbol!| is valid. A
symbol can be written by itself, without being enclosed in vertical bars, if it
begins with an alphabetic character or an underscore and contains only
alphabetic characters, underscores, and digits. NewtonScript is case
insensitive, though it preserves case.
alpha Consists of: {A–Z and a–z}.
digit Consists of: {0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9}.
symbolChar Consists of any ASCII character with code 32-127
except | or \.
One place where the Newton system requires symbols is in exception
handling. An example of an exception symbol is: |evt.ex.fr.intrp|
Note that vertical bars are required because of the dots in the symbol. You
can read more about them in “Defining Exceptions” beginning on page 3-15.
_
alpha alpha
_ digit
| |
\
|
symbolChar
\

[p. 2-13]
Symbols appearing in expressions are normally evaluated as variable
references. You can prevent this by preceding the symbol with a single quote
('). The quoted symbol evaluates to the symbol itself. See also “Quoted
Constant” beginning on page 2-28.
String 2
" [ { stringChar | escSeq } ]* [ truncEscape ] ] "
A string constant is written as a sequence of characters enclosed in
double-quotation marks.
stringChar Consists of a tab character or any ASCII character with
code 32-127 except the double quote (") or backslash (\).
escSeq Consists of either a special character specification
sequence or a unicode specification sequence.The
special character specification sequence is: backslash (\)
followed by a quote ("), backslash (\), the letter n or
the letter t. The escape sequence for specifying
Unicode begins with backslash-u (\u), is followed by
any number of groups of four hexDigits, and ends
with backslash-u (\u).
truncEscape Consists of the shortened unicode specification
sequence. It is: backslash-u (\u), is followed by
any number of groups of four hexDigits.
Here are some simple examples of strings:
"pqr" "Now is the time" ""
Within strings you can include Unicode characters that are not in the
standard character set by inserting the escape code, \u, to toggle on the
Unicode hex mode. Follow the \u with any number of groups of four-
" truncEscape "
escSeq
stringChar

[p. 2-14]
number codes specifying the special character. You can add another \u to
toggle the Unicode hex mode off and return to the regular character set,
though, you are not required to toggle the hex mode off. (See Appendix B,
“Special Character Codes,” for a list of these characters.)
For example, you could specify the French phrase, “Garçon, l’addition, s’il
vous plaît!”, by embedding Unicode in the string to specify the special
characters as follows:
"Gar\u00e7\uon, l’addition, s’il vous pla\u00ee\ut!"
Other codes you use within strings to specify special characters are
summarized in Table 2-2.
You can also use array accessor syntax to refer to a character in a string. See
“Array Accessor” beginning on page 2-16 for more information. For
example, you can define a string
aString := "ABCDE";
and then refer to the B by using an array accessor
aLetter := aString[1];
Note that the index to aString is one, because array indices are numbered
beginning with zero.
Table 2-2 Codes for specifying special characters within strings
Character code Meaning
\n newline character
\t tab character
\u toggles Unicode on and off
\\ backslash character
\" double quote character

[p. 2-15]
Array 2
‘[’ [ symbol : ] [ object [ , object]* [ , ] ] ‘]’
An array is a collection of zero or more objects enclosed in square brackets
([]) and separated by commas. The user-defined class for the array may
optionally be specified by beginning the array with a symbol followed by
a colon (:).
symbol Consists of an identifier that is syntactically a symbol. If
present, sets a user-specified class for the array. See the
section “Symbol” beginning on page 2-12, for more
information about their syntax.
object May consist of any NewtonScript object. NewtonScript
numbers the elements in an array by beginning with
zero for the first element. Objects are separated by
commas if there are more than one in the array.
Note
The syntax [symbol: object (…)] is ambiguous; the first
symbol could be either a class for an array, or a variable to be
used as the receiver for a message send. NewtonScript uses
the first interpretation. (Message sends are described
inChapter 4, “Functions and Methods.”) ◆
Semantically, the array is an ordered collection of objects which are indexed
numerically, beginning with zero. As with frames, the array can hold any
type of object, including methods, frames, and arrays. Like other nonimmediate objects, arrays can have a user-specified class, and can have their
size changed dynamically.
Here is a simple example of an array literal:
[1,2,3]
[ symbol : object , object , ]

[p. 2-16]
You can specify a class name for an array by preceding the first array element
with any arbitrary identifier that specifies a class and a trailing colon, as
shown here:
[RandomData: [1,2,3], 0, "Last element"]
Note that this array, which has the class RandomData, holds a mixture of
objects. It contains another array as its first element, the integer zero as the
second element, and a string as the third element.
Note
NewtonScript allows an optional trailing comma after the
last array element. The trailing comma can be useful if you
are going to add more elements to the array, or move
elements around within an array, when editing source code.
The presence or absence of this comma, does not affect
the program. ◆
Array Accessor 2
arrayExpression ‘[’ indexEpression ‘]’
Array elements are accessed with an expression, that evaluates to an array,
and an index expression, that evaluates to an integer and is enclosed in
square brackets.
arrayExpression An expression that evaluates to an array.
indexEpression An expression that evaluates to an integer. The
indexExpression corresponds to the element of the array
you wish to access. Note that arrays are indexed starting
with zero.
For example, with the array myArray, which is defined as
myArray := [123, [4,5,6], "Alice's Restaurant"];
arrayExpression indexExpression [ ]

[p. 2-17]
you access the second element in the array by using the expression:
myArray[1];
This expression evaluates to [4,5,6].
You can also access array elements by using a path expression. Read about
these in the section “Path Expression” beginning on page 2-20.
Note that array accessors are actually operators and are included here for
your convenience. The rest of the NewtonScript operators are documented in
“Operators” beginning on page 2-29.
Frame 2
‘{’ [ symbol : value [ , symbol : value ]* [ , ] ] ‘}’
A frame is a collection of zero or more slots enclosed in curly brackets and
separated by commas. A slot consists of a symbol followed by a colon (:)
and a slot expression. The symbol refers to the value of the slot expression.
symbol A symbol giving the name of the slot. Note that slot
symbols beginning with the underscore character (_) are
reserved for system use; do not begin your slot symbol
with the underscore character.
value Can be any object, including another frame or a method.
A frame is an unordered collection of slots which consist of a name and
value pair. As with arrays, the value of a slot can be any type of object,
including methods and even other frames and arrays.
Frames can be used as repositories for data, like records in Pascal and structs
in C, but can also be used as objects which respond to messages. As such, the
frame is the basic programming unit in NewtonScript.
{ symbol value : , symbol : value , }

[p. 2-18]
A simple record-like frame containing names and phone numbers might
appear as
{name:"Joe Bob", phone:"4-5678", employee:12345}
Here is an example frame that contains integers in the first three slots, and a
method in the fourth slot:
Jupiter := {size:491,
distance:8110,
speed: 34,
position: func(foo) speed*foo/3.1416}
You may specify an optional class name for a frame by using the slot name
class. Inserting the class slot:
class : 'planet
into the Jupiter frame gives it an appropriate class name. Just as for array
classes, the class of a frame gives it a type, not special properties. However, if
you wanted to give all objects of class planet special characteristics and
functionality you could use the NewtonScript inheritance structure to set up
relationships that allow objects to inherit data from other objects. (See
Chapter 5, “Inheritance and Lookup.”)
You specify these relationships to other frames by referencing them from
slots named _proto and _parent. The relationships these slots establish
allow you to take advantage of the NewtonScript double inheritance scheme
to construct object-oriented applications. Chapter 5, “Inheritance and
Lookup,” describes these concepts.
There are several slot names which are recognized by the system and used
for special purposes. All these slots are optional. They are described in
Table 2-3.

[p. 2-19]
Frame Accessor 2
frameExpr. {symbol | ( pathExpr )}
Frame values are accessed with an expression–that evaluates to a frame–and
either a symbol, or an expression enclosed in parentheses, that evaluates to a
path expression.
A frame accessor expression returns the contents of the specified slot, or if
the slot does not exist the expression evaluates to nil.
frameExpr Any expression that evaluates to a frame.
symbol A symbol reference to a slot. See “Symbol” beginning on
page 2-12 for the syntax of symbols.
Table 2-3 Special slot names and their specifications
Slot Name Specification
class: identifier You use the special slot name class to specify a
semantic type for your frame. The class of your
object must be a symbol.
_parent: frame You use the special slot name _parent to designate
another frame as a parent frame to this frame. You can
repeat this process, as necessary with other frames, to
construct a parent inheritance chain. For information
about inheritance see Chapter 5, “Inheritance and
Lookup.”
_proto: frame You use the special slot name _proto to designate
another frame as a prototype frame to this frame.
Repeat this process, as necessary with other frames,
to construct a prototype inheritance chain. For
information about inheritance see Chapter 5,
“Inheritance and Lookup.”
pathExpr
symbol
frameExpr . ()

[p. 2-20]
pathExpr Any expression that evaluates to a path expression
object. The pathExpr corresponds to the slot of the frame
you wish to access. Note that arrays are indexed starting
with zero. See also “Path Expression” on page 2-20.
Slots in a particular frame can be accessed by using a dot (.) followed by a
symbol. For example, the expression:
myFrame.name;
evaluates to the contents of the name slot from the frame referenced by the
variable myFrame.
If the slot is not found in the specified frame using this syntax, the search for
the slot continues through the inheritance chain. The next place NewtonScript
looks is in the prototype frame and then in any of the prototype frame’s
prototypes until the end of the prototype chain is reached. If the slot is not
found, the search stops; it does not continue up through the parent frames. If
the slot does not exist the expression evaluates to nil.
The built-in functions GetVariable and GetSlot provide similar kinds of
slot access but with different inheritance behavior. For more information see
Chapter 6, “Built-In Functions.”
For more information about the inheritance mechanism see Chapter 5,
“Inheritance and Lookup.”
Note that frame accessors are actually operators; they are included here for
your convenience. The rest of the NewtonScript operators are documented in
“Operators” beginning on page 2-29.
You can also access frame slots by using a path expression. Read about these
in the section “Path Expression.”
Path Expression 2
A path expression object encapsulates an access path through a set of
objects. These objects are necessarily arrays or frames, since these are the
only objects in NewtonScript that can contain other objects.

[p. 2-21]
A path expression can take one of three forms:
■ an integer
■ a symbol
■ an array of class pathExpr
A path expression which is an integer necessarily refers to an array element,
since frame slot names must be symbols. The following code sample shows
how an integer path expression can be used to refer to an array element.
anArray := ["zero", "one", "two"];
aPathExpression := 1;
anArray.(aPathExpression);
"one"
Similarly, a symbol path expression necessarily refers to a frame slot, as in
this code fragment:
aFrame := {name: "Fred", height: 6.0, weight: 150};
aPathExpression := 'height;
aFrame.(aPathExpression);
6.0
The third kind of path expression can refer to any object, whether it is nested
in arrays, frames, or both. The following code sample shows how a path
expression can encapsulate an access path to an object within both arrays
and frames:
myFrame:={name:"Matt",info:{grade:"B",tests:[87,96,73]}};
myPath:='[pathExpr: info,tests,1];
myFrame.(myPath);
96

[p. 2-22]
If a path expression consists entirely of symbols, then the following syntax
can be used:
symbol[.symbol]+
symbol Any valid NewtonScript symbol.
This syntax will actually create an array of class pathExpr, and a path
expression written in this syntax will be printed out in the Inspector as an
array of class pathExpr. The following code sample illustrates how this
syntax is used.
myFrame := {kind:"Cat",type:{hair:"Long",color:"Black"}};
myPath := 'type.color;
myFrame.(myPath);
"Black"
Note that you can also use path expressions to set the value of a slot. For
instance, to change the color of the cat, use an expression like:
myFrame.(myPath):= "White";
Expressions 2
A simple expression consists of values and an operator, as shown in the code:
12 + 3;
The values (12 and 3) and the infix operator plus (+), that appears in the line
between them, are evaluated to return the value 15.
symbol . symbol

[p. 2-23]
Variables are often used in expressions as named containers in which to store
values. For example, you can use a variable on the left side of an assignment
expression, as in
currentScore := 12;
to store a value. The variable currentScore then becomes the identifier for
the value. For more information about the assignment operator (:=), see the
section “Operators,” in this chapter.
Variables 2
A variable is named by a symbol. You can use this symbol to refer to any
kind of value; from numbers to frames.
When a method is executing and a variable reference is encountered, the
system evaluates the value of the variable. This is done following the
variable lookup rules of NewtonScript’s double inheritance scheme. Variable
lookup is discussed in Chapter 5, “Inheritance and Lookup.”
The next section discusses the use of the local keyword to declare
local variables.
Local 2
local [typeIdentifier]varSymbol1 [:= expression ]
[, varSymbol2 [:= expression] ]*
The local declaration consists of the keyword local, and any number of
initialization clauses – an optional type identifier, a symbol, and optionally
an assignment operator (:=), followed by an expression.
varSymbol1 := expression
, varSymbol2 := expression
local type-specifier

[p. 2-24]
varSymbol Consists of an identifier that is, syntactically, a symbol.
The symbol names a variable that may be initialized
with the optional expression. For more information on
symbols see the section “Symbol” beginning on
page 2-12.
typeIdentifier Either of the keywords int or array. It is important to
include a typeIdentifier when declaring local arrays or
integers in a native function, since this will improve
performance. For more information on native functions,
see “Native Functions” on page 4-16.
expression Consists of any valid NewtonScript expression. If a local
variable is not explicitly initialized, NewtonScript will
initialize it to nil.
Use of the local keyword is optional. If it is omitted the variables are still
declared and initialized—so long as no other variables have these names.
This keyword should never be omitted, however, for the following reasons:
■ Performance is improved; the system has to search globals and the
inheritance structure before declaring the local variable.
■ Possible hard-to-find bugs are avoided. If a global variable or an inherited
slot has this name, that variable will have its value changed; a new
variable will not be declared. When the value of the global variable or
inherited slot is then accessed, unexpected results might occur.
■ Explicitly declaring local variables makes code easier to read and maintain.
■ The native compiler cannot handle undeclared locals.
The scope of a local variable is restricted to the function definition in which it
is declared. You can refer to it only within that function.

[p. 2-25]
You may use the local expression to identify a variable as local without
initializing it as in the example:
myFunc: func (x)
begin
local myVar, counter;
...
end
This example declares the variables myVar and counter as local variables
and initializes them to nil. Then, each time the function definition for
myFunc is executed, new local variables are created that are unique to
that function.
You may optionally use a local expression with one or multiple assignment
clauses to assign a value to a variable or variables, as shown in the
expression:
local x:=3, y:=2+2, z;
This expression creates three local variables, x, y, and z, and initializes them
to the values of 3, 4, and nil, respectively.
The declaration of the local variable is processed at compile time but the
values are assigned at run time, when the expression is encountered. For
example, the expressions
x := 10;
local x, y := 20;
result in a value of 10 for x and a value of 20 for y. This works because
local definitions work anywhere in the function.
By contrast, a run-time error is produced by the following code fragment:
x := y + 10;
local x, y := 20;

[p. 2-26]
This is because at compile time x and y are declared and initialized to nil.
When the assignments are made at run time, y evaluates to nil, and an error
is produced in the computation of nil+10.
Constants 2
There are several ways to get unchangeable objects in NewtonScript. You can
■ use the keyword constant
■ put a single quote character (') before an object literal
■ initialize a variable to a literal value
Constant 2
constant constSymbol1 := expression [, constSymbol2 := expression ]*
The constant declaration consists of the keyword constant and one or
more initialization clauses consisting of a symbol, assignment operator (:=),
and expression.
constSymbol Consists of an identifier that is, syntactically, a symbol.
For more information see the section “Symbol”
beginning on page 2-12.
expression Any expression consisting of operators and constants.
The value of this expression becomes the value of
constSymbol.
When a constants is used as a value, NewtonScript effectively substitutes
literal values for the constant. This means that if you declare a constant, as in
the expression
constant kConst := 32;
constant constSymbol1 := expression , constSymbol2 := expression

[p. 2-27]
then when you use kConst as a value in your code, NewtonScript automatically substitutes the value 32. If you write
sum := kConst + 10;
it’s exactly as if you had written
sum := 32 + 10;
However, if you use the same identifier as anything other than a value, as in
the expressions:
x:kConst(42);
kConst(42);
x.kConst;
the value you defined is not substituted. This can be a problem if you define
a constant to have a function or method as its value. For these cases there are
built-in functions you can use as work-arounds, as shown in Table 2-4.
You should also note that the constant value you assign does not get
substituted when used in a quoted expressions like:
'{foo: kConst};
'[kConst];
See the next section to learn more about the single quote syntax.
Table 2-4 Constant substitution work-arounds
No Substitution Work-around
x:kConst(42); Perform(x,kConst,[42]);
kConst(42); call kConst with (42);
x.kConst; x.(kConst);

[p. 2-28]
▲ WARNING
You can create local constants by putting the declaration in a
function. Since they are in the same name space of the
compiler as local variables, a local variable with the same
name can override constants and vice versa. ▲
Quoted Constant 2
'object
The single quote character (') begins a kind of expression called a
 quoted constant.
You use the quote to create a literal object. The object is constructed at
compile time, and a reference to the same object results each time the object
literal is evaluated.
Here are several examples of literal objects formed with the quoted
constant syntax:
'{name: "Joe Bob", income: yearTotal};
'myFrame.someSlot;
'[foo, 1234, "a string"];
When a quote appears outside of the brackets or braces, it applies to every
element in the array or frame, and symbols within the array or frame do not
need individual quotes. For instance, if you try to create this seemingly
correct frame:
storyFrame := {Bear1: Mama, Bear2: Papa, Bear3: Baby};
you find that an error is caused when the value Mama gets interpreted as
an undefined variable. One way to fix this is to put quotes before each name,
or more simply to put one quote before the whole frame, as shown in
the expression:
storyFrame := '{Bear1: Mama, Bear2: Papa, Bear3:Baby};
' object

[p. 2-29]
You can pass a quoted frame literal as a parameter to apply the object
as needed.
Operators 2
The NewtonScript operators are:
■ assignment
■ arithmetic
■ Boolean
■ equality
■ relational
■ unary
■ message-send
■ array and frame accessors
All NewtonScript operators, except the message-send operators and array
and frame accessors are discussed in this section. The message-send operators are described in Chapter 4, “Functions and Methods.” The access
operators are described in “Frame Accessor” beginning on page 2-19 and
“Array Accessor” beginning on page 2-16.
Assignment Operator 2
lvalue:= expression
In an assignment expression, the symbol, frame accessor, or array accessor
that is the left-hand value for the assignment operator (:=), is assigned the
value of the expression appearing to the right of assignment operator. An
lvalue : = expression

[p. 2-30]
assignment expression evaluates to the expression on the right-hand side of
the assignment operator (:=).
lvalue Consists of a symbol, a reference to an array element, or
a reference to a frame slot.
expression Consists of any valid NewtonScript expression.
You use assignment expressions to change the value of variables and slots. A
simple assignment expression looks like this:
a := 10;
However, you can use any NewtonScript expression on the right-hand side
of an assignment expression; when it is evaluated its value is assigned to the
lvalue. For example, the variable x is set to refer to the value of the if
expression in this assignment expression:
x := if a > b then a else b;
Here is an example of the assignment of a frame to a variable:
myFrame := {name: "", phone: "123-4567"}
Now you can assign a value to the name like this:
myFrame.name := "Julia"
Note that the NewtonScript inheritance rules affect the ultimate behavior of
assignment expressions in frames. For more information about inheritance
and setting slot values see “Inheritance Rules for Setting Slot Values,” in
Chapter 5.
You can assign values to array slots in a similar manner. The second line of
this code fragment changes the value 789 to 987.
myArray := [123, 456, 789, "a string"];
myArray [2] := 987;
Note that assignments of reference objects to variables will only copy a
pointer to the object into the variable, see “Immediate and Reference Values”
beginning on page 2-5. The built in functions Clone, DeepClone, and

[p. 2-31]
TotalClone allow you to work around this behavior. See Chapter 6,
“Built-In Functions” for an explanation of how these functions work.
An assignment expression, lvalue := expression, evaluates to the value of
expression. Furthermore, the assignment operator associates right-to-left.
Thus, you can write an expression such as:
aVariable := anotherVariable := anExpression;
This will parse as:
aVariable := (anotherVariable := anExpression);
The (anotherVariable := anExpression) part will evaluate to
anExpression, and both aVariable and anotherVariable will be set
to the value of anExpression.
Note
If you accidentally write an equality operator (=) in an
assignment expression as rather than the assignment
operator (:=), your expression becomes a simple relational
expression. For example, the expression x = 5;
evaluates to true or nil and leaves the value of x
unchanged. ◆
Arithmetic Operators 2
{ + | - | * | / | div | mod | << | >> }
NewtonScript provides the standard set of binary arithmetic operators. They
are: the addition (+) and subtraction (-) operators, the multiplication (*) and
+- */ div mod << >>

[p. 2-32]
division (/) operators, the truncating operators div and mod, and the bitwise
shift operators, bitwise left shift (<<) and bitwise right shift (>>).
+ The plus operator adds the two numbers it appears
between.
- The minus operator subtracts the number to its right
from the number to its left. Note that minus can also be
used as a unary operator to negate an expression. See
“Unary Operators” beginning on page 2-35.
* The multiply operator multiplies the two numbers it
appears between.
/ The division operator divides the number to its left by
the number to its right.
div The divide and truncate operator divides the number to
its left by the number to its right and truncates the
remainder so that a whole number is returned.
mod The modulo operator divides the number to its left by
the number to its right and returns only the remainder.
<< The bitwise shift left operator is an infix operator. In
the expression:
x << y ;
x is shifted left by y bits.
>> The bitwise shift right operator is an infix operator. In
the expression:
x >> y ;
x is shifted right by y bits. The most significant bit is
duplicated in the shift operation.
See Table 2-5 on page 2-39 for a summary of operator precedence.

[p. 2-33]
Equality and Relational Operators 2
{ = | <> | < | > | <= | >=}
NewtonScript provides the standard set of binary equality and relational
operators. The equality operators are: equal (=) and not equal (<>). The
relational operators are less than (<), greater than (>), less than or equal to
(<=), and greater than or equal to (>=).
= The equal operator tests the value of immediates and
reals, and the identity of references; returning true if
they are equal and nil if they are not equal.
<> The not equal operator tests the value of immediates
and reals, and the identity of references; returning true
if they not equal and nil if they are equal.
< The less than operator compares the values of numbers,
characters, and strings; returning true if the operand
on the left of the operator is less than the operand on its
right and nil otherwise. An error is signalled if you try
to compare arrays or frames.
> The greater than operator compares the values of
numbers, characters, and strings; returning true if the
operand on the left of the operator is greater than the
operand on its right and nil otherwise. An error is
signalled if you try to compare arrays or frames.
<= The less than or equal to operator compares the values
of numbers, characters, and strings; returning true if
the operand on the left of the operator is less than or
equal to the operand on its right and nil otherwise. An
error is signalled if you try to compare arrays or frames.
= <> < > <= >=

[p. 2-34]
>= The greater than or equal to operator compares the
values of numbers, characters, and strings; returning
true if the operand on the left of the operator is greater
than or equal to the operand on its right and nil
otherwise. An error is signalled if you try to compare
arrays or frames.
This expression tests the identity of two reference objects:
"abc"<> [1, 2];
It evaluates to true because the two objects are not the same object.
In the same way, the equality operator (=), when applied to two array
objects, compares their identity, as shown when you execute the code:
[1,2] = [1,2];
This expression evaluates to nil even though at first glance it looks as
though it should be true. This is because each time the [1,2] expression is
evaluated a new object is created.
The relational operators work with numbers, characters, and strings. If you
try to use these operators with arguments that are arrays or frames, an error
is signalled.
Boolean Operators 2
 { and | or }
The Boolean operators, and and or, are binary logical operators that
compare two expressions.
and The and operator tests the logical truth of its two
operands; returning true if both expressions are true
and nil otherwise.
and or

[p. 2-35]
or The or operator tests the logical truth of its two
operands; returning true if either expression is true
and nil if both expressions are false.
Expressions involving the Boolean operators, and and or, like their
counterparts, && and ||, in the C programming language, short circuit or
stop evaluation as soon as the truth of an expression is determined. For
instance, if
x < length(someArray)
evaluates to nil in a conditional expression like
if x < length(someArray) and someArray[x]
then doSomething
else doSomethingElse;
processing is stopped immediately and goes on to the else clause. If one
part of an and operation is not true, the whole and expression is not true.
Therefore, it is not necessary to evaluate the second half of the and
expression when the first half is not true. When this occurs it is said that
execution is short-circuited. Similarly, if the first part of an or operation
is true, than the whole or expression is true, and the second part is
not evaluated.
The return value of an expression using any of the logical operators is either
nil, which is false, or anything other than nil, which is true.
Unary Operators 2
{ - | not }
The unary prefix operators, minus (-) and not, precede any single expression.
- not

[p. 2-36]
- The minus (-) operator returns the additive inverse of
the expression it precedes.
not The not operator is used before an expression to
perform a logical negation of that expression.
Here are some examples of these operators in use:
-x; not x; -(1 + 5);
not(a and -f(12) > 3);
Exists is another NewtonScript unary (but postfix) operator. It is described
in the section“Exists” beginning on page 2-37.
String Operators 2
string1 { & | && } string2
The two string operators, && and &, create a new string from the contents of
two strings you provide. The single & operator creates a new string that has
no spaces between the two objects, while the double && operator adds a
space between the two strings in the new string.
If you use an object that is not a string in an && or & expression, NewtonScript
converts the object to a string and uses it to construct a new string. This works
for symbols, characters, and numbers.
An & and && expression returns a new string.
& An & expression concatenates the string yielded by the
expression on its left to the string yielded by the
expression on its right.
&& An && expression creates a new string by concatenating,
with a space, the string yielded by the expression on its
left to the string yielded by the expression on its right.
& &&

[p. 2-37]
The single & operator concatenates the two strings by leaving no space, in the
new string, between what was the second string and the first string. For
instance, the expression:
"foo" & 17
creates the new string:
"foo17"
In contrast, the && operator creates a new string by copying the first string,
adding a space, and then copying the second string, as you can see, in the
following expression and its result:
"happy" && "days"
"happy days"
Exists 2
lValue exists
The exists operator is a special postfix operator that follows a single
variable that can be a symbol, a frame accessor, or a message send.
The exists operator is used to check for the existence of variables, slots, or
methods. When you apply the exists operator to an identifier, such as a
variable, it returns true if the variable is defined in the current context and
nil otherwise. (For more information about the scope of variables see
“Scope” beginning on page 1-4.)
lValue Consists of an expression that evaluates to a symbol,
frame accessor, or a message-send.
All of these are legal forms for an exists expression to take:
x exists;
x.y exists;
lvalue exists

[p. 2-38]
x.(y) exists;
x:m exists;
Here is an example of a simple if…then structure that uses exists:
if myVar exists then myVar else 0;
When you apply exists to a frame accessor, exists returns true if the
slot exists in the frame or in any of its prototype frames, and nil otherwise.
(For more information about prototype frames and inheritance, see
Chapter 5, “Inheritance and Lookup.”) If…then expressions are described
in Chapter 3, “Flow of Control.”
This operator can be useful if you want to check for the existence of a slot
that may or may not be in a proto frame.
if myFrame.aSlot exists then
 if not hasSlot(myFrame, 'aSlot) then
print("'aSlot slot is in a prototype of myFrame")
The built-in function HasSlot provides similar functionality to the exists
operator though they differ in the type of inheritance that is used to search
for slots. See also “Inheritance Rules for Testing for the Existence of a Slot,”
in Chapter 5, and Chapter 6, “Built-In Functions.”
Note
The exists operator is not guaranteed
to work for local variables. ◆
Operator Precedence 2
In case it is not inherently apparent in an expression, a set of ratings tells
the compiler which operator to evaluate first (or which operator takes
precedence). Table 2-5 lists the order of precedence of all the NewtonScript
operators in order from top to bottom. Note that operators grouped together
in the table are of equal precedence.

[p. 2-39]
Table 2-5 Operator precedence and associativity
Operator Action Associativity
. slot access left-to-right
:
:?
message send
conditional message send
left-to-right
[] array element left-to-right
- unary minus left-to-right
<<
>>
left shift
right shift
left-to-right
*
/
div
mod
multiply
float division
integer division
remainder
left-to-right
+
-
add
subtract
left-to-right
&
&&
concatenate (string copy
of expression value)
concatenate with 1 space
between
left-to-right
exists variable & slot existence none
<
<=
>
>=
=
<>
less than
less than or equal
greater than
greater than or equal
equal
not equal
left-to-right
not logical not left-to-right
and
or
logical and
logical or
left-to-right
:= assignment right-to-left

Compound Expressions 3-1
