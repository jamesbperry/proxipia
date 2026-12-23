# Newton Programmer's Reference 2.0, Chapter 23: Utility Functions Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 23-1]
This chapter describes a number of utility functions. The following groups of
functions are included here:
■   Object system
■   String
■   Bitwise
■   Array and sorted array
■   Integer Math
■   Floating point math
■   Control of floating point math
■   Financial
■   Exception handling
■   Message sending and deferred message sending
■   Data extraction
■   Data stuffing
■   Getting and Setting Global Variables
■   Debugging Functions
■   Miscellaneous

[p. 23-2]
Object System Functions
        The functions described in this section operate on NewtonScript objects.
        They perform operations such as getting and checking for slots, removing
        slots, cloning frames, and so forth.

        ClassOf
        ClassOf(object)
        Returns the class of an object.
        object                  The object whose class to return.
        The return value is a symbol. Some common object classes are 'int, 'char,
        'boolean, 'string, 'array, 'frame, 'function, and 'symbol. Note
        that this is not necessarily the same as the primitive class of an object. For
        binary, array, and frame objects, the class can be set differently from the
        primitive class.
        Frames or arrays without an explicitly assigned class are of the primitive
        class 'frame or 'array, respectively. If a frame has a class slot, the value of
        the class slot is returned. Here are some examples:

        f:={multiply:func(x,y) x*y};
        classof(f);
        #1294    Frame

        f:={multiply:func(x,y) x*y, class:'Arithmetic};
        classof(f);
        #1294     Arithmetic

        s:="India Joze";
        classof(s);
        #1237    String

        See also PrimClassOf.

[p. 23-3]
Clone
          Clone(object)
          Makes and returns a “shallow” copy of an object; that is, references within
          the object are copied, but the data pointed to by the references is not.
          object                  The object to copy.
          Here is an example:

SeaFrame := {Ocean: "Pacific", Size: "large" , Color: "blue"};
seaFrameCopy := clone(seaFrame);
seaFrameCopy.Deep := true;
seaFrame
#441896D {Ocean: "Pacific", size: "large", Color: "blue"}
seaFrameCopy
#4418B0D {Ocean: "Pacific", size: "large", Color: "blue",
   Deep: TRUE}

          See Table 26-1 (page 26-2) in Newton Programmer’s Guide for a comparison
          with other object copying functions.

          DeepClone
          DeepClone(object)
          Makes and returns a “deep” copy of an object; that is, all of the data
          referenced within the object is copied, including that referenced by magic
          pointers (pointers to ROM objects).
          object                  The object to copy.
          It is not guaranteed that every part of the data structure is in RAM. (Certain
          information, such as the symbols naming frame slots, may be shared with
          the original object.)
          Contrast this function with Clone, which only makes a “shallow” copy, and
          the functions TotalClone and EnsureInternal, which ensure that the
          object exists entirely in internal RAM. See Table 26-1 (page 26-2) in Newton
          Programmer’s Guide for a comparison with other object copying functions.

[p. 23-4]
EnsureInternal
EnsureInternal(obj)
Ensures that the object exists entirely in internal RAM or ROM. This function
may copy all, some, or none of the object to ensure that it exists in RAM.
Note that magic pointers are not followed; that is, objects referenced through
magic pointers are not copied.
obj                     The object to ensure exists in internal RAM.
This function returns an object, which may or may not be a copy of the
original object.
See Table 26-1 (page 26-2) in Newton Programmer’s Guide for a comparison
with other object copying functions.

GetFunctionArgCount
GetFunctionArgCount(function)
Returns the number of arguments expected by a function.
function                The function whose number of arguments to get.

GetSlot
GetSlot(frame, slotSymbol)
Returns the value of a slot in a frame. Only the frame specified is searched.
frame                   A reference to the frame in which to look for the slot.
slotSymbol              A symbol naming the slot whose value to get.
If the slot doesn’t exist, this function returns nil.
Unlike GetVariable, GetSlot searches for a slot only in the indicated
frame. Inheritance is not used to find the slot.
The use of the NewtonScript dot operator is similar to the GetSlot function
in that it also returns the value of a frame slot. For example, the expression
frame.slot returns the value of the specified slot. However, when using
the dot operator, if the slot is not found in the specified frame, proto frames
are also searched for the slot (but not parent frames).

[p. 23-5]
GetVariable
GetVariable(frame, slotSymbol)
Returns the value of a slot in a frame. If the slot is not found, returns nil.
frame                   A reference to the frame in which to begin the search for
                        the slot.
slotSymbol              A symbol naming the slot whose value to get.
This function begins its search for the slot in the specified frame and makes
use of the full proto and parent inheritance.

HasSlot
HasSlot(frame, slotSymbol)
Returns non-nil if the slot exists in the frame, otherwise returns nil.
Inheritance is not used to find the slot.
frame                   The name of the frame in which to look for the slot.
slotSymbol              A symbol naming the slot whose existence to check.

HasVariable
HasVariable(frame, slotSymbol)
Returns non-nil if the slot exists in the frame, otherwise returns nil. This
function searches proto and parent frames of the specified frame if the slot is
not found there.
frame                   The name of the frame in which to begin the search for
                        the slot.
slotSymbol              A symbol naming the slot whose existence to check. You
                        must use a single quote before the slot name because it
                        is a symbol.

[p. 23-6]
Intern
Intern( string )
May or may not create and return a symbol whose name is given as the
string parameter string. If a symbol with that name already exists, the
preexisting symbol is returned.
string                  The name of the symbol.

IsArray
IsArray(obj)
Returns non-nil if obj is an array.
obj                     The object to test.

IsBinary
IsBinary(obj)
Returns non-nil if obj is a binary object.
obj                     The object to test.

IsCharacter
IsCharacter(obj)
Returns non-nil if obj is a character, and returns nil otherwise.
obj                     The object to test.

IsFrame
IsFrame(obj)
Returns non-nil if obj is a frame.
obj                     The object to test.

[p. 23-7]
IsFunction
IsFunction(obj)
Returns non-nil if obj is a function, and returns nil otherwise.
obj                     The object to test.

IsImmediate
IsImmediate(obj)
Returns non-nil if obj is an immediate.
obj                     The object to test.

IsInstance
IsInstance(obj, class)
Returns non-nil if obj’s class symbol is the same as class or a subclass of class.
obj                     The object to test.
class                   A symbol specifying the class.
Note that this is equivalent to
IsSubclass(ClassOf(obj), class)

IsInteger
IsInteger(obj)
Returns non-nil if obj is an integer, and returns nil otherwise.
obj                     The object to test.

IsPathexpr
IsPathexpr(obj)
Returns non-nil if obj is a valid expression, and returns nil otherwise.
obj                     The object to test.

[p. 23-8]
IsNumber
IsNumber(obj)
Returns non-nil if obj is a number (integer or real), and returns nil
otherwise.
obj                     The object to test.

IsReadOnly
IsReadOnly(obj)
Returns non-nil if obj is read-only, and returns nil otherwise. You can use
IsReadOnly to determine if an array, frame, or binary object is writable.
obj                     An array, frame, or binary object to test. (Immediate
                        objects such as integers are never read-only.)
Here is an example:

if IsReadOnly(viewBounds) then
   viewBounds := Clone(viewBounds);
This function should not be used to determine the location of an object; that
is, whether it is in the heap, in ROM, or in protected memory. The
NewtonScript language permits read-only objects in the NewtonScript heap,
or writable objects that exist in other locations.

IsReal
IsReal(obj)
Returns non-nil if obj is a real number, and returns nil otherwise.
obj                     The object to test.

IsString
IsString(obj)
Returns non-nil if obj is a string, and returns nil otherwise.
obj                     The object to test.

[p. 23-9]
IsSubclass
IsSubclass(sub, super)
Checks if a class is a subclass of another class.
sub                     A class symbol to test.
super                   A class symbol.
This function returns non-nil if sub is a subclass of super, or is the same as
super. Returns nil if sub is not a subclass of super. See also the related
function IsInstance (page 23-7).

IsSymbol
IsSymbol(obj)
Returns non-nil if obj is a symbol, and returns nil otherwise.
obj                     The object to test.

MakeBinary
MakeBinary(length, class)
Allocates a new binary object of the specified length and class.
length                  The size of the binary object in bytes.
class                   A symbol specifying the class.

Map
Map(obj, function)
Applies a function to the slot name and value of each element of an array or
frame.
obj                     An array or frame.
function                Returns nil. A function to apply to the elements or
                        slots in obj. The function is passed two parameters: slot
                        and value. The slot parameter contains an integer array

[p. 23-10]
index if obj is an array, or a symbol naming a slot if obj is
                        a frame. The value parameter contains the value of the
                        array or frame slot referenced by the slot parameter.
This is equivalent to

for each slot,value in obj do call function with
(slot,value)

PrimClassOf
PrimClassOf(obj)
Returns the primitive class of an object.
obj                     The object whose primitive class to return.
Returns a symbol identifying the primitive data structure type of the object,
either: 'immediate, 'binary, 'array, or 'frame.
See also ClassOf.

RemoveSlot
RemoveSlot(obj, slot)
Removes a slot from a frame or array.
obj                     The name of the frame or array from which to remove
                        the slot.
slot                    A symbol naming the frame slot you want to remove, or
                        the index of the array slot to remove. Note that no
                        inheritance lookup is used to find this slot in obj.
This function returns the modified frame or array. If slot is not found, nothing
is done and the unmodified frame or array is returned. Note that the system
throws an exception if obj is read-only.

[p. 23-11]
ReplaceObject
ReplaceObject(originalObject, targetObject)
Causes all references to an object to be redirected to another object.
originalObject          The original object.
targetObject            The object to which you want to redirect references to
                        originalObject.
This function always returns nil.
Note that you cannot specify immediate objects as parameters to this
function.
Here is an example:

x:={name:"Star"};
y:={name:"Moon"};
replaceobject(x,y);
x;
#469E69   {name: "Moon"}

y;
#46A1E9          {name: "Moon"}

SetClass
SetClass(obj, classSymbol)
Sets the class of an object.
obj                     The object whose class to set.
classSymbol             A symbol naming the class to give to the object.
This function returns the object whose class was set.
You can set the class of the following kinds of objects: frames, arrays, and
binary objects. Note that you cannot set the class of an immediate object.

[p. 23-12]
When setting the class of a frame, if a class slot doesn’t exist, one is created
in the frame. For example:

x:={name: "Star"};
setclass(x, 'someClass);
#46ACC9   {name: "Star",
           class: someClass}

SetVariable
SetVariable(frame, slotSymbol, value)
Sets the value of a slot in a frame. The value is returned.
frame                   A reference to the frame in which to begin the search for
                        the slot.
slotSymbol              A symbol naming the slot whose value to set. If the slot
                        is not found, it is created in frame.
value                   The new value of the slot.
This function begins its search for the slot in the specified frame and makes
use of the full proto and parent inheritance.
If the slot is found in the proto chain, it is not set there, but is created and set
in frame, or in its parent chain, following the usual inheritance rules as they
apply to setting a value.

SymbolCompareLex
SymbolCompareLex(symbol1, symbol2)
Compares symbols lexically. This function returns a negative number if
symbol symbol1 is less than symbol symbol2. Returns zero if the two symbols
are equal. Returns a positive number if symbol1 is greater than symbol2. Case
is not significant (that is, 'Hello and 'hello are equal).
symbol1                 A symbol.
symbol2                 A symbol.

[p. 23-13]
TotalClone
        TotalClone(obj)
        Makes and returns a “deep” copy of an object; that is, all of the data
        referenced within the object is copied.
        obj                     The object to copy.
        This function is similar to DeepClone, except that this function guarantees
        that the object returned exists entirely in internal RAM. Also, unlike
        DeepClone, TotalClone does not follow magic pointers, so that objects
        referenced through magic pointers are not copied. See Table 26-1 (page 26-2)
        in Newton Programmer’s Guide for a comparison with other object copying
        functions.

String Functions
        These functions operate on and manipulate strings.

        BeginsWith
        BeginsWith( string, substr )
        Returns non-nil if string begins with substr, or returns nil otherwise. This
        function is case and diacritical-mark insensitive. An empty substr matches
        any string.
        string                  The string to test.
        substr                  A string.

        Capitalize
        Capitalize( string )
        Capitalizes the first character in string and returns the result. This function
        modifies string.
        string                  The string to modify.

[p. 23-14]
CapitalizeWords
CapitalizeWords( string )
Capitalizes the first character of each word in string and returns the result.
This function modifies string.
string                  The string to modify.

CharPos
CharPos(str, char, startpos)
Returns the position of the next occurrence of character in the specified
string, starting from the startPos (or nil if it’s not found).
str                     The specified string.
char                    The specified character in the string.
startpos                The starting position of the character to return.

Downcase
Downcase( string )
Changes each character in string to lowercase and returns the result. This
function modifies string.
string                  A string or character (when used to interpret code).

EndsWith
EndsWith( string, substr )
Returns non-nil if string ends with substr, or returns nil otherwise. This
function is case and diacritical-mark insensitive. An empty substr matches
any string.
string                  The string to test.
substr                  A string.

[p. 23-15]
EvalStringer
EvalStringer( frame, array )
Returns a string containing all of the elements in array concatenated. Any
symbols in array are evaluated in the context of the specified frame.
frame                   A frame used as the context for evaluating symbols in
                        array.
array                   An array.
Numbers, strings, characters, and symbols are converted to their natural
string representation. For elements that are frames, arrays, and Booleans, this
function converts them to an empty string.

FindStringInArray
FindStringInArray( array, string )
Finds a string in an array. This function compares the string to each element
of the array. If the string matches the value of an array element, the index of
that array element is returned. If the string is not found in the array, nil is
returned.
array                   An array to test.
string                  A string.
The string comparison used to find a match is case sensitive. The string in
the array must exactly match the string you specify in order for it to be
found; a partial word will not be found.

FindStringInFrame
FindStringInFrame( frame, stringArray, path )
Finds one or more strings, specified by stringArray, in a frame.
frame                   A frame to test.
stringArray             An array containing strings.
path                    A Boolean indicating whether or not to return a
                        description of the locations of successful searches.

[p. 23-16]
This function compares the strings to each slot of the frame that contains a
string. If all of the strings you specify in stringArray are found somewhere in
the frame, this function returns non-nil. This function recursively searches
arrays and frames referenced within the target frame for the strings. If all of
the specified strings are not found within the target frame, including other
frames and arrays referenced in it, nil is returned.
The string comparison used to find a match is not case sensitive (unlike
FindStringInArray). Also, the search looks for word beginnings, so it
will not find a string unless it begins a word. For example, in the string
“blackboard”, this function would find the strings “blackboard” or “black”,
but not “board”.
If path is non-nil, and the strings are found in the frame, this function
returns an array of entries describing where each occurrence of the strings
was found in the frame. A group of three entries is added to the array for
each occurrence of a found string.
The first entry in each group is the complete value of the slot where the
string was found.
The second entry is the path to the slot where the string was found (array
elements are indicated by their index). This second entry can be either a slot
access expression; that is, aSlot.anotherSlot.lastSlot, or a path
expression array; that is [pathExpr: aSlot, 3, lastSlot] if the path
includes an array.
The third entry is the offset (in characters) of the string within the slot where
it was found.
Here is an example:

myframe:={type: 'person,
             data: {name: "Christine Morrison",
                  employer: {company: "Apple",
                              years: 4,
                              boss: "John Morris"}}}
findstringinframe(myframe, ["Morris"], true)

[p. 23-17]
#52185B1        ["Christine Morrison",
                  data.name,
                  10,
                  "John Morris",
                  data.employer.boss,
                  5]

FormattedNumberStr
FormattedNumberStr(number, formatString)
Returns a formatted string representation of a real number.
number                  A real number.
formatString            A string specifying how the number should be
                        formatted.
This function works similar to (but not exactly like) the C function sprintf.
The formatString parameter specifies how the real number should be
formatted; that is, whether to use decimal or exponential notation, and how
many places to include after the decimal point. You can specify the following
formatString values:
%f                      Use decimal notation (such as "123.456000").
%e                      Use exponential notation (such as "1.234560e+02").
%E                      Use exponential notation (such as "1.234560E+02").
You can also specify a period followed by a number, after the % symbol (for
example,"%.2f") to indicate how many places to show following the decimal
point.

Note
FormattedNumberStr uses the current values of
GetLocale().numberFormat to get the separator and
decimal characters and settings. The example strings shown
above are for the US English locale. ◆

[p. 23-18]
IsAlphaNumeric
IsAlphaNumeric(char)
Returns non-nil if char is a number or a letter; otherwise, returns nil.
char                    A character to test.

IsWhiteSpace
IsWhiteSpace(char)
Returns non-nil if char is a space ($\20), tab ($\09), linefeed ($\0A), or
carriage return ($\0D) character; otherwise, returns nil.
char                    A character.

LatitudeToString
LatitudeToString(latitude)
Returns a string representation of the encoded latitude value.
latitude                The latitude value.

LongitudeToString
LongitudeToString(longitude)
Returns a string representation of the encoded longitude value.
longitude               The longitude value.

NumberStr
NumberStr( number )
Returns a string representation of the number passed in.
number                  An integer or real number to convert.
For example, if you pass in the value 1234.56, you get back: "1234.56". If
you pass in an integer, the string will contain an integer, and if you pass in a
real number, the string will contain a real number.

[p. 23-19]
ParamStr
ParamStr( baseString, paramStrArray )
Returns a new string that is the result after the substitution has been
performed. The original baseString is not modified.
baseString              The base string containing substitution placeholders.
paramStrArray           An array of strings to substitute for the placeholders in
                        the base string. You can also specify numbers,
                        characters, or symbol data types to convert them to their
                        natural string representation.
This function returns the base string after the substitutions have been made.
The substitution placeholders in the base string are the following character
pairs: "^0", "^1", and so on up to "^9". There can be a maximum of 10
placeholders specified in any order in the base string. However, no numbers
can be skipped; that is, if the string contains ^2, it must also contain ^1 and
^0. The substitution is done by replacing placeholder ^0 with the first
element from the string array. Then placeholder ^1 is replaced by the second
element, and so on.
Placeholders can be nested up to three levels deep. This means that the
substitution strings can themselves contain placeholders, which are replaced
on subsequent passes up to two additional times after the initial replacement.
If you need to specify a caret (^) as part of a string, use two carets together
(^^).
ParamStr also supports conditional substitution using this syntax:

^?Xtrue|false|
The value X is an integer from 0 through 9, representing a standard
placeholder, as above. If the element in paramStrArray corresponding to this
placeholder is non-nil and not the empty string, the true characters are
interpreted. Otherwise, the true characters are skipped, and the false
characters are interpreted. The vertical bars act to delimit the true and false
portions of the string. Note that the true or false portions of the string may
contain no characters.

[p. 23-20]
Conditional operators can be nested, and any character can appear between
the delimiters. If you need to use the vertical bar character as part of a true or
false string, specify ^|.
The conditional operator is useful for avoiding the insertion of unnecessary
punctuation or spaces when building a string from elements that may
include optional or potentially empty items.
Here are some examples. If your baseString is:

"^2 ^0 of each ^1."
and your paramStrArray is

["Monday", "week", "Every"]
then ParamStr returns this string:

"Every Monday of each week."
If your baseString is

"^?0^0, ||^?1^1, ||^2"            // false branches are empty
and your paramStrArray is:

["Sarah", "", "Smith"]
then ParamStr returns this string

"Sarah, Smith"

SPrintObject
SPrintObject( obj )
Returns a string of the object passed in. Numbers, strings, characters, and
symbols are converted to their natural string representation. For frames,
arrays, and Booleans, this function returns an empty string.
To convert the contents of a frame or array into strings, use the Foreach
statement along with the Stringer function to iterate over each slot.

[p. 23-21]
To convert a Boolean into a string, you must check for non-nil or nil and
return the appropriate string.

Note
This function changes the number format depending on the
current locale setting. Real numbers may be formatted
unexpectedly. ◆

StrCompare
StrCompare( a, b )
Returns a negative number if string a is less than string b. Returns zero if
string a and b are equal. Returns a positive number if string a is greater than
string b. Case is not significant (that is, “Hello” and “hello” are equal).
a                       A string.
b                       A string.
Note that this is a content comparison of the two strings, not a pointer
comparison.
Use StrExactCompare to do a case-sensitive comparison of strings.

StrConcat
StrConcat( a, b )
Concatenates string b onto string a and returns the result as a new string.
a                       A string.
b                       A string.

StrEqual
StrEqual( a, b )
Returns non-nil if the two strings, a and b, are equal.
a                       A string.
b                       A string.

[p. 23-22]
Case is not significant. Note that this is a content comparison of the two
strings, not a pointer comparison.
Use StrExactCompare to do a case-sensitive comparison of strings.

StrExactCompare
StrExactCompare( a, b )
Returns a negative number if string a is less than string b. Returns zero if
string a and b are equal. Returns a positive number if string a is greater than
string b. Case and diacritical marks are significant (that is, “Hello” and
“hello” are not equal).
a                       A string.
b                       A string.
Note that this is a content comparison of the two strings, not a pointer
comparison.
Use StrCompare or StrEqual to do a case-insensitive comparison of
strings.

StrFilled
StrFilled(string)
Returns non-nil if the expression string evaluates to a string with a length
greater than zero. This function returns nil if the expression string is nil or
evaluates to an empty string.
string                  An expression that evaluates to a string.

StrFontWidth
StrFontWidth( string, fontSpec)
Returns the width of the string in pixels, if drawn in the specified font.
string                  A string.

[p. 23-23]
fontSpec                A frame having the following format:

                       {family:familyName,face:faceName,size:pointSize}
For more information about specifying fonts, see the section “Using Fonts for
Text and Ink Display” (page 8-17) in Newton Programmer’s Guide.

Stringer
Stringer( array )
Returns a string containing all of the elements in the array concatenated.
array                   An array.
Numbers, strings, characters, and symbols are converted to their natural
string representation. For elements that are frames, arrays, and Booleans, this
function converts them to an empty string.

StringFilter
Stringfilter(str, filter, instruction)
Returns a string filtered according to the instruction.
str                     The string to filter.
filter                  A string containing characters to filter from the string.
instruction             One of the symbols shown in Table 23-1.

Table 23-1      Instruction symbols for StringFilter

Instruction symbol             Meaning
'passAll                       Returns any letter in str that is also in filter.
'passBeginning                 Looks for any character in filter, and returns
                               everything in str after and including that
                               character.
'passOne                       Passes only the first letter of a group in the filter
                               and passes everything else. This is useful to
                               collapse an arbitrary number of spaces to one.

[p. 23-24]
Table 23-1      Instruction symbols for StringFilter (continued)

Instruction symbol            Meaning
'rejectAll                    Returns any letter in str that is not in filter.
'rejectBeginning              Rejects any letter that is in filter until it reaches a
                              letter that isn’t in filter. It returns everything past
                              that point.

StringToNumber
StringToNumber( string )
Parses a string representing a number and returns the real number value
(never an integer).
string                  A string.
The format of the real number returned by this function is determined by
values in the current locale bundle. The number of digits allowed on both
sides of the decimal is 63. Instead of simply changing the constants, a more
space-efficient way is to calculate the value. If the number of digits on either
side of the decimal point exceeds 63, StringToNumber returns nil. For
more information, see “Localizing Newton Applications” (page 20-1) in the
Newton Programmer’s Guide.
Strings with the following kinds of numbers can be parsed:

    1
    1.2
    -12,345
    (12,345.78)

StrLen
StrLen( string )
Returns the number of characters in a string, excluding the null terminator (if
one exists).
string                  A string.

[p. 23-25]
StrMunger
StrMunger( dstString, dstStart, dstCount, srcString, srcStart, srcCount )
Replaces characters in dstString with characters from srcString and returns
the destination string after munging is complete. This function is destructive
to dstString.
dstString               The destination string. The string must be writable, if
                        you specify a string literal, or an exception is thrown.
                        Use Clone (page 23-3) or a similar function to make a
                        writable copy from a string literal.
dstStart                The starting position within dstString.
dstCount                The number of characters to replace in dstString. You
                        can specify nil for dstCount to go to the end of the
                        string.
srcString               A string. This can be nil to simply delete the characters.
srcStart                The starting position in srcString from which to begin
                        taking characters to place into dstString.
srcCount                The number of characters to use from srcString. You can
                        specify nil to go to the end of srcString.
Here is an example:

StrMunger("abcdef", 2, 3, "ZYXWV", 0, nil)
"abZYXWVf"

StrMunger can also be used to concatenate large strings; for example:

StrMunger(str1, StrLen(str1)+1, nil, str2, 0, nil);

[p. 23-26]
StrPos
StrPos( string, substr, start )
Returns the position of substr in string, or nil if substr is not found. The
search begins at character position start. (The first character position in a
string is zero.) This function is not case sensitive.
string                  A string.
substr                  A string.
start                   An integer.
Here is an example:

StrPos("abcdef", "Bcd", 0)
1

StrReplace
StrReplace( string, substr, replacement, count )
Replaces each occurrence of substr in string with replacement. The integer
count is the number of replacements to perform, or nil to replace all
occurrences. This function returns the number of replacements performed.
This function is destructive to string.
string                  A string.
substr                  A string.
replacement             A string.
count                   An integer.
StrReplace positions the replacement pointer after the current replacement
for each iteration, so a three-time replacement of “a” in “aaa” with “ab”
yields “ababab, ”not “abbbaa,” as in some editors.

[p. 23-27]
StrTokenize
StrTokenize(str, delimiters)
Breaks up a string into chunks as defined by the delimiters argument. Each
time you call the closure (passing it no arguments) you get back the next
token, until there are no more tokens and it returns nil.
str                     A string to break up into tokens.
delimiters              Either a character or string (list of characters) that is the
                        delimiter separating the pieces of the string.
For example, to break a sentence into space-separated words, do something
like the following:

fn := StrTokenize("the quick green fox", $ );
#441BE8D <function, 0 arg(s) #441BE8D>
      while x := call fn with () do Print(x);
"the"
"quick"
"green"
"fox"
#2        NIL

StyledStrTruncate
StyledStrTruncate(string, length, font)
Truncates a string to the indicated length, in pixels. (Of course, the length
does not include the null terminator.) Returns the truncated string.
string                  A string.
length                  An integer specifying the length, in pixels, at which to
                        truncate the string.
font                    A font specification, which determines how many
                        characters of the string will fit in the specified length.
                        For details on specifying a font, refer to the section
                        “Using Fonts for Text and Ink Display” (page 8-17) in
                        the Newton Programmer’s Guide.

[p. 23-28]
This function adds an ellipsis (...) to the end of the truncated string.

SubstituteChars
SubstituteChars(targetStr, searchStr, replaceStr)
Substitutes characters in targetStr by searching for each character in searchStr
and replacing it by the value of string length in replaceStr. That is, for each
offset character “x” in targetStr, if it exists in searchStr, it will, in a copy of
targetStr, replace
copy[x]
with
replaceStr[y mod StrLength(replaceStr)].
If no substitutions are made, the original string is returned unmodified;
otherwise, a modified copy is returned.
For example:

SubstituteChars("Text with spaces\tand\ttabs", " \t",
"-")
creates

Text-with-spaces-and-tabs
or

SubstituteChars( "(800) 41PHONE",
"ADGJMPTWBEHKNRUXCFILOSVY", "23456789"
to create

(800) 4174663

[p. 23-29]
SubStr
        SubStr( string, start, count )
        Returns a new string containing count characters from string, starting at
        position start. Character positions begin with zero for the first character.
        string                  A string.
        start                   An integer.
        count                   Can be an integer or nil value. If nil, SubStr will
                                return characters in to the end of the string.

        TrimString
        TrimString( string )
        Removes any white space (spaces, tabs, and new line characters) from the
        beginning and end of string and returns the result. The string parameter is
        modified.
        string                  A string.

        Upcase
        Upcase( string )
        Capitalizes each character in string and returns the result. The string
        parameter is modified.
        string                  A string or character (when used to interpret code).

Bitwise Functions
        These functions perform logical operations on bits.

[p. 23-30]
Band
Band(a, b)
Returns an integer result of its operation on one or two integer parameters.
Performs bitwise AND.
a                       An integer.
b                       An integer.

Bor
Bor(a, b)
Returns an integer result of its operation on one or two integer parameters.
Performs bitwise OR.
a                       An integer.
b                       An integer.

Bxor
Bxor(a, b)
Returns an integer result of its operation on one or two integer parameters.
Perform bitwise XOR.
a                       An integer.
b                       An integer.

Bnot
Bnot(a)
Returns an integer result of its operation on one or two integer parameters.
Performs bitwise NOT, respectively.
a                       An integer.
b                       An integer.

[p. 23-31]
Array Functions
        These functions operate on and manipulate arrays.

        AddArraySlot
        AddArraySlot (array, value)
        Appends a new element onto an array.
        array                   An array.
        value                   A value to add as a new element in the array.
        For example:

        myArray := [123, 456]
        #1634 myArray
        addArraySlot (myArray, "I want chopstix")
        #12 "I want chopstix"
        myArray
        #1634 [123, 456, "I want chopstix"]

        Array
        Array( size, initialValue )
        Returns a new array with size number of elements that each contain
        initialValue.
        size                    An integer.
        initialValue            A value.

[p. 23-32]
ArrayInsert
ArrayInsert(array, element, position)
Inserts an element into an array and returns the modified array.
array                   The array to modify.
element                 The element to insert into the array.
position                The index where the new element is to be inserted.
                        Specify zero to insert the element at the beginning of the
                        array. Specify the result of Length(array) to insert the
                        element at the end of the array.
The length of the array increases by one.

ArrayMunger
ArrayMunger( dstArray, dstStart, dstCount, srcArray, srcStart,
srcCount )
Replaces elements in dstArray using elements from srcArray and returns the
destination array after munging is complete. This function is destructive to
dstArray.
dstArray                The destination array.
dstStart                The starting element in the destination array.
dstCount                The number of elements to replace in dstArray. You can
                        specify nil for dstCount to go to the end of the array.
srcArray                An array. You can specify nil for srcArray to delete the
                        elements.
srcStart                The starting position in the source array from which to
                        begin taking elements to place into the destination array.
srcCount                The number of elements to use from the source array.
                        You can specify nil to go to the end of the source array.

[p. 23-33]
Here is an example:

ArrayMunger([10,20,30,40,50], 2, 3, [55,66,77,88,99], 0, nil)
[10, 20, 55, 66, 77, 88, 99]

           Using ArrayMunger is the most efficient way to join two arrays.
          To put B at the front of A:

          ArrayMunger(A, 0, 0, B, 0, nil)
          To put B at the end of A:

          ArrayMunger(A, Length(A), 0, B, 0, nil)
          You can also do this with SetUnion (page 23-41), which has the additional
          property of eliminating duplicates. However, ArrayMunger is much faster if
          you don’t need to eliminate duplicates.

          ArrayRemoveCount
          ArrayRemoveCount( array, startIndex, count )
          Removes one or more elements from an array.
          array                   The array from which to remove elements.This
                                  parameter is modified by this function.
          startIndex              An integer that is the index of the first element to
                                  remove.
          count                   An integer specifying the number of elements to remove.
          Any elements following those removed are shifted left so that no empty
          elements remain.

[p. 23-34]
InsertionSort
InsertionSort(array, test, key)
Sorts an array, preserving the original relative ordering of equivalent
elements.
array                   The array to modify by sorting.
test                    Indicates how to sort the array. See the description of
                        the test parameter in “Sorted Array Functions”
                        (page 23-43).
key                     Defines the key within each array element. Specify nil,
                        a path expression, or a function that takes one
                        parameter. See the description of the key parameter in
                        “Sorted Array Functions” (page 23-43).
This sort performs well on arrays that are nearly sorted already and on very
small arrays. This sort is an O(n2 ) sort. To sort larger arrays, use Sort
(page 23-41) or StableSort (page 23-42).

Length
Length (array)
Returns the number of elements in an array, the number of slots in a frame,
or the size, in bytes, of a binary object.
array                   An array, frame, or binary object.
For example:
myArray := [123, 456, "I want chopstix"]
length (myArray)
#12    3

Note that arrays are indexed from 0, but length returns a count of the
number of characters. Therefore, the last element of this example is element 2.

[p. 23-35]
Note
If you pass a string to this function, you will get the number
of bytes a string occupies. To get the length of strings, use
StrLen instead. ◆

LFetch
LFetch(array, item, start, test, key)
Searches an array in a linear manner for the specified element. LFetch
returns the element or nil if it is not found or if start is equal to or greater
than the length of the array.
array                   The array in which to search.
item                    The key value for which to search.
start                   The array index at which to begin searching.
test                    Indicates how to compare key values to test for a match.
                        Specify one of the following symbols for test:
                        '|=|          If the objects being compared are
                                      immediates and reals, their values are
                                      compared for equivalency. For reference
                                      objects, their identity is compared.
                        '|str=|       For string objects, the contents of the
                                      strings are compared for equivalency.
                        Alternatively, for nonstandard sorting situations, you
                        can specify a function object that compares two key
                        values and returns a Boolean or integer value indicating
                        whether or not they are equivalent. This function is
                        called to test for matches. The function is passed two
                        parameters, A and B, where A is the item parameter
                        passed to LFetch and B is the array element being
                        tested.
                        The function must return a non-nil value (or zero) if
                        the items are equivalent, or nil (or a non-zero integer)
                        if the items are not equivalent.

[p. 23-36]
Note that specifying a function object for test results in
                        much slower performance than using one of the
                        predefined symbols.
key                     Defines the key within each array element. Specify nil,
                        a path expression, or a function that takes one
                        parameter. See the description of the key parameter in
                        “Sorted Array Functions” (page 23-43).
This function works just like LSearch, except that LSearch returns the
index of the found item.
If you know that the array you are working with is sorted, you can use the
function BFetch to search for an element. This function, based on binary
search algorithms, is much faster on large arrays than LFetch or LSearch,
though it can be used only on sorted arrays.

LSearch
LSearch(array, item, start, test, key)
Searches an array in a linear manner for the specified element. It returns the
index of the element, or nil if it is not found or if start is equal to or greater
than the length of the array.
array                   The array in which to search.
item                    The key value for which to search.
start                   The array index at which to begin searching.
test                    Indicates how to compare key values to test for a match.
                        Specify one of the following symbols for test:
                        '|=|          If the objects being compared are
                                      immediates and reals, their values are
                                      compared for equivalency. For reference
                                      objects, their identity is compared.
                        '|str=|       For string objects, the contents of the
                                      strings are compared for equivalency.
                        Alternatively, for nonstandard sorting situations, you
                        can specify a function object that compares two key

[p. 23-37]
values and returns a Boolean or integer value indicating
                        whether or not they are equivalent. This function is
                        called to test for matches. The function is passed two
                        parameters, A and B, where A is the item parameter
                        passed to LSearch and B is the array element being
                        tested. The function must return a non-nil value (or
                        zero) if the items are equivalent, or nil (or a non-zero
                        integer) if the items are not equivalent. Note that
                        specifying a function object for test results in much
                        slower performance than using one of the predefined
                        symbols.
key                     Defines the key within each array element. Specify nil,
                        a path expression, or a function that takes one
                        parameter. See the description of the key parameter in
                        “Sorted Array Functions” (page 23-43).
This function works just like LFetch, except that LFetch returns the found
item instead of its index.
If you know that the array you are working with is sorted, you can use the
function BFind to search for an element. This function, based on binary
search algorithms, is much faster than LSearch, though it can be used only
on sorted arrays.

NewWeakArray
NewWeakArray(length)
Returns a new weak array with length number of elements, which are
initialized to nil.
length                  An integer specifying the size of the array to create.
A weak array is an array that does not prevent the objects it refers to from
being garbage-collected. That is, if the only references to an object are from
weak arrays, the object is destroyed during the next garbage collection cycle.
When that happens, the references in the weak arrays are replaced with nil.

[p. 23-38]
The purpose of weak arrays is to cache objects without preventing them from
being garbage-collected. For example, if you want to keep an array of all
objects in existence of a certain type, you could add each object to an array as
it’s created. If you use a regular array, those objects can never be
garbage-collected, because there are always references to them in your array,
and the system eventually runs out of memory. However, if you use a weak
array, its references don’t affect garbage collection, so the objects are
garbage-collected normally, freeing memory when it is needed.

SetAdd
SetAdd (array,value,uniqueOnly)
Appends an element to the specified array and returns the modified array, or
nil if the element was not added.
array                   The array to which SetAdd appends the element in
                        value.
value                   The element to append to the array specified by array.
uniqueOnly              Whether to add only unique elements to the array; if the
                        value of this parameter is non-nil, SetAdd appends
                        value to the array only if it is not already present in the
                        array. If the element specified by the value parameter is
                        already present in the array, SetAdd returns nil and
                        does not append the element. If uniqueOnly is nil, the
                        item is appended to the array without checking whether
                        it is unique.

Note
The type of comparison used in this function is pointer
comparison, not content comparison. ◆

SetContains
SetContains( array, item )
array                   An array.
item                    An item that may be in the array.

[p. 23-39]
Searches each element of an array to determine if item is equal to one of the
array elements. If a match is found, this function returns the array index of
the matching array element. If item is not found in the array, nil is returned.

Note
The type of comparison used in this function is pointer
comparison, not content comparison. ◆

SetDifference
SetDifference( array1, array2 )
Returns an array that contains all of the elements in array1 that do not exist
in array2.
array1                  An array.
array2                  An array.
If array1 is nil, nil is returned.

Notes
The type of comparison used in this function is pointer
comparison, not content comparison.
Arguments to this function can’t contain duplicate elements (no two
elements can be the same object). If they do, the return value of the function
is undefined ◆

SetLength
SetLength (array, length)
Sets the length of an array.
array                   An array.
length                  An integer.

[p. 23-40]
This function is useful for increasing or decreasing the size of an array. If you
increase the size of the array, new elements are filled with a nil value. For
example:

myArray := [123, 456, "I want chopstix"]
#1634 myArray
setLength (myArray, 4)
#1634 [123, 456, "I want chopstix", NIL]
myArray [3] := 789
#3156 789
myArray
#1634 [123, 456, "I want chopstix", 789]

SetOverlaps
SetOverlaps( array1, array2 )
Compares each element in array1 to each element in array2, and returns the
index of the first element in array1 that is equal to an element in array2. If no
equivalent elements are found, nil is returned.
array1                  An array.
array2                  An array.

Note
The type of comparison used in this function is pointer
comparison, not content comparison. ◆

SetRemove
SetRemove (array, value)
SetRemove removes the specified element from the specified array and
returns the modified array. The length of the array shifts left by one and all
elements after the deleted element shift by one to the next lowest-numbered
array position. If the item is not found in the array, this function returns nil.
array                   The array from which SetRemove removes the
                        specified element.
value                   The element to remove from the array specified by array.

[p. 23-41]
Note
The type of comparison used in this function is identity
comparison, not pointer comparison. ◆

SetUnion
SetUnion( array1, array2, uniqueFlag )
Returns an array that contains all of the elements in array1 and array2.
array1                  An array.
array2                  An array.
uniqueFlag              If any non-nil value is found, SetUnion does not
                        include any duplicate items in the array it returns. If
                        uniqueFlag is nil, all elements from both arrays are
                        included, even if there are duplicates.
If both arrays are nil, an empty array is returned.
SetUnion can eliminate duplicates. If you do not need that property, you
can combine two arrays more efficiently using ArrayMunger (page 23-32).

Note
The type of comparison used in this function is identity
comparison, not pointer comparison. ◆

Sort
Sort( array, test, key )
Sorts an array and returns it after it is sorted. The sort is destructive; that is,
the array you give it is modified. The sort also is not stable; that is, elements
with equal keys won’t necessarily have the same relative order after the sort.
array                   An array.
test                    Indicates how to sort the array. See the description of
                        the test parameter in “Sorted Array Functions”
                        (page 23-43).

[p. 23-42]
key                     Defines the key within each array element. Specify nil,
                        a path expression, or a function that takes one
                        parameter. See the description of the key parameter in
                        “Sorted Array Functions” (page 23-43).
This example sorts myArray in ascending numerical order according to the
timestamp slot of the entries:

Sort(myArray, '|<|, 'timestamp)
This example sorts myArray in descending string order according to the first
and last names concatenated together:

Sort(myArray, '|str>|, func (e) e.first && e.last)

StableSort
StableSort(array, test, key)
Sorts an array, preserving the original relative ordering of equivalent
elements.
array                   The array to modify by sorting.
test                    Indicates how to sort the array. See the description of
                        the test parameter in “Sorted Array Functions”
                        (page 23-43).
key                     Defines the key within each array element. Specify nil,
                        a path expression, or a function that takes one
                        parameter. See the description of the key parameter in
                        “Sorted Array Functions” (page 23-43).
This sort requires working memory, so may not be suitable for extremely
large arrays or in low-memory conditions.

[p. 23-43]
Sorted Array Functions
        This section describes new functions that operate on sorted arrays. These
        functions are based on binary search algorithms, hence the “B” prefix to the
        function names.

        IMPORTANT
        The arrays you pass to these functions must be ordered,
        otherwise the results are undefined. To sort an array, you can
        use the functions Sort, InsertionSort, or
        StableSort. ▲
        These sorted array functions each use test and key parameters to allow them
        to be adapted to different data structures. Typically, these functions search, or
        iterate over several items in an array. As each element in an array is
        examined, the key argument extracts a value, called the key, from the
        element. That key is treated as specified by the test argument.
        Here’s an explanation of these parameters:
        test                    Indicates the sort order of the array. Specify one of the
                                following symbols for test, to indicate how the array is
                                sorted:
                                '|<|          Sorted in ascending numerical order.
                                '|>|          Sorted in descending numerical order.
                                '|str<|       Sorted in ascending string order, not case
                                              sensitive.
                                '|str>|       Sorted in descending string order, not
                                              case sensitive.
                                '|sym<|       Sorted in ascending symbol order, based
                                              on lexical comparison of symbol name.
                                '|sym>|       Sorted in descending symbol order, based
                                              on lexical comparison of symbol name.

[p. 23-44]
Alternatively, for nonstandard sorting situations, you
                        can specify a function object that compares two key
                        values and returns an integer that indicates how they
                        are sorted relative to each other. This function is called
                        by any of the sorted array functions to determine
                        sorting relationships between elements. The function is
                        passed two parameters, A and B, and must return a
                        positive integer if A sorts after B, must return zero if A
                        sorts equivalently to B, and a must return a negative
                        integer if A sorts before B. Note that specifying a
                        function object for test results in much slower
                        performance than using one of the predefined symbols.
key                     Defines the key within each array element. Specify nil
                        to use the array elements directly as they are. You can
                        specify a path expression, in which case the array
                        elements are assumed to be frames or arrays and the
                        path is applied to each element to find the key. You can
                        also specify a function that takes one parameter (the
                        element) and returns the key.

BDelete
BDelete(array, item, test, key, count)
Deletes elements from an ordered array.
This function returns the number of elements deleted.
array                   The array to modify.
item                    The key value for which to search. Elements with this
                        key are deleted.
test                    Indicates the sort order of the array. See the description
                        of the test parameter in “Sorted Array Functions”
                        (page 23-43).
key                     Defines the key within each array element. Specify nil,
                        a path expression, or a function that takes one

[p. 23-45]
parameter. See the description of the key parameter in
                        “Sorted Array Functions” (page 23-43).
count                   The maximum number of elements to delete. Specify
                        nil to indicate that all matching elements are to be
                        deleted.

BDifference
BDifference(array1, array2, test, key)
Returns a new sorted array containing those elements from array1 that do not
have equivalent elements in array2.
array1                  The first array. This array is not modified.
array2                  The second array. This array is not modified.
test                    Indicates the sort order of the array. See the description
                        of the test parameter in “Sorted Array Functions”
                        (page 23-43).
key                     Defines the key within each array element. Specify nil,
                        a path expression, or a function that takes one
                        parameter. See the description of the key parameter in
                        “Sorted Array Functions” (page 23-43).

BFetch
BFetch(array, item, test, key)
Uses a binary search to find an element in a sorted array. The leftmost
matching element is returned, or nil is returned if no elements are found.
array                   The array to search.
item                    The key value for which to search.
test                    Indicates the sort order of the array. See the description
                        of the test parameter in “Sorted Array Functions”
                        (page 23-43).

[p. 23-46]
key                     Defines the key within each array element. Specify nil,
                        a path expression, or a function that takes one
                        parameter. See the description of the key parameter in
                        “Sorted Array Functions” (page 23-43).
This function works just like BFind, except that BFind returns the index of
the matched item.

BFetchRight
BFetchRight(array, item, test, key)
Uses a binary search to find an element in a sorted array. The rightmost
matching element is returned, or nil is returned if no elements are found.
array                   The array to search.
item                    The key value for which to search.
test                    Indicates the sort order of the array. See the description
                        of the test parameter in “Sorted Array Functions”
                        (page 23-43).
key                     Defines the key within each array element. Specify nil,
                        a path expression, or a function that takes one
                        parameter. See the description of the key parameter in
                        “Sorted Array Functions” (page 23-43).
This function works just like BFindRight, except that BFindRight returns
the index of the matched item.

BFind
BFind(array, item, test, key)
Uses a binary search to find an element in a sorted array. The index of the
leftmost matching element is returned, or nil is returned if no elements are
matched.
array                   The array to search.
item                    The key value for which to search.

[p. 23-47]
test                    Indicates the sort order of the array. See the description
                        of the test parameter in “Sorted Array Functions”
                        (page 23-43).
key                     Defines the key within each array element. Specify nil,
                        a path expression, or a function that takes one
                        parameter. See the description of the key parameter in
                        “Sorted Array Functions” (page 23-43).
This function works just like BFetch, except that BFetch returns the
matched item instead of its index.

BFindRight
BFindRight(array, item, test, key)
Uses a binary search to find an element in a sorted array. The index of the
rightmost matching element is returned, or nil is returned if no elements
are found.
array                   The array to search.
item                    The key value for which to search.
test                    Indicates the sort order of the array. See the description
                        of the test parameter in “Sorted Array Functions”
                        (page 23-43).
key                     Defines the key within each array element. Specify nil,
                        a path expression, or a function that takes one
                        parameter. See the description of the key parameter in
                        “Sorted Array Functions” (page 23-43).
This function works just like BFetchRight, except that BFetchRight
returns the matching item instead of its index.

[p. 23-48]
BInsert
BInsert(array, element, test, key, uniqueOnly)
Inserts an element into the proper position in a sorted array. In the case of
equivalent elements, the element is inserted to the left of its equivalent.
array                   The array to modify.
element                 The new element to insert. Note that the key parameter
                        is used to extract its key value.
test                    Indicates the sort order of the array. See the description
                        of the test parameter in “Sorted Array Functions”
                        (page 23-43).
key                     Defines the key within each array element. Specify nil,
                        a path expression, or a function that takes one
                        parameter. See the description of the key parameter in
                        “Sorted Array Functions” (page 23-43).
uniqueOnly              Specify non-nil to indicate that the element is not to be
                        inserted if the array already contains an element with an
                        equivalent key value. Specify 'returnElt to indicate
                        the same thing, and also that this function should return
                        an array element. It returns either the element that was
                        inserted, or if a matching element is found in the array,
                        that element is returned. This is useful when you want
                        to maintain an object list in order to conserve space or
                        ensure pointer equality.
                        Specify nil to indicate that the element is to be inserted
                        even if the array already contains an element with an
                        equivalent key. In this case, the new element is inserted
                        to the left of the existing equivalent elements.
This function has three possible return values, as follows:
■   It can return nil, signaling that the element was not inserted.
■   It can return an integer, which is the index at which the element was
    inserted.

[p. 23-49]
■   It can return an array element—either the element that was inserted (if it
              was unique), or an element that already exists in the array, whose key
              value matches the key value of the element you wanted to insert. This
              type of return value can occur only if you specify 'returnElt for
              uniqueOnly.
          Here is an example of how you might use this function with uniqueOnly set
          to 'returnElt to ensure pointer equality:

// :GetStr() returns a string input by the user
bodyColor := BInsert(colorList,:GetStr(),'|str<|,nil,'returnElt);
interiorColor:= BInsert(colorList,:GetStr(),'|str<|,nil,'returnElt);
if bodyColor = interiorColor then Print("bad idea");

          If GetString returns a string already in colorList, this code makes sure
          that the original string is reused. This is why using the = operator to test for
          equality works. It also allows the duplicate string to be garbage-collected,
          provided there are no remaining references to it.

          BInsertRight
          BInsertRight(array, element, test, key, uniqueOnly)
          Inserts an element into the proper position in a sorted array. In the case of
          equivalent elements, the element is inserted to the right of its equivalent. The
          index at which it was inserted is returned, or nil is returned if it was not
          inserted.
          array                   The array to modify.
          element                 The new element to insert. Note that the key parameter
                                  is used to extract its key value.
           test                   Indicates the sort order of the array. See the description
                                  of the test parameter in “Sorted Array Functions”
                                  (page 23-43).
           key                    Defines the key within each array element. Specify nil,
                                  a path expression, or a function that takes one

[p. 23-50]
parameter. See the description of the key parameter in
                        “Sorted Array Functions” (page 23-43).
uniqueOnly              A Boolean value. Specify a non-nil value to indicate
                        that the element is not to be inserted if the array already
                        contains an element with an equivalent key value.
                        Specify nil to indicate that the element is to be inserted
                        even if the array already contains an element with an
                        equivalent key. In the latter case, the new element is
                        inserted to the right of the existing equivalent elements.

BIntersect
BIntersect(array1, array2, test, key, uniqueOnly)
Returns a new sorted array consisting of the equivalent elements from the
two specified arrays.
array1                  The first array.; this array is not modified.
array2                  The second array; this array is not modified.
test                    Indicates the sort order of the array. See the description
                        of the test parameter in “Sorted Array Functions”
                        (page 23-43).
key                     Defines the key within each array element. Specify nil,
                        a path expression, or a function that takes one
                        parameter. See the description of the key parameter in
                        “Sorted Array Functions” (page 23-43).
uniqueOnly              A Boolean value. Specify a non-nil value to indicate
                        that elements with duplicate key values are not allowed
                        in the resulting array. Note that this works only if array1
                        and array2 are both free of equivalent elements.
                        Specify nil to indicate that elements with duplicate key
                        values are allowed in the resulting array. Note that this
                        guarantees that the resulting array has at least two
                        equivalent elements for every intersecting value, since
                        intersection finds equivalent elements.

[p. 23-51]
If equivalent elements are found in the resulting array,
                        they are ordered as follows: equivalent elements from
                        the same source array retain their original ordering, and
                        equivalent elements from array1 come before those in
                        array2.

BMerge
BMerge(array1, array2, test, key, uniqueOnly)
Merges two ordered arrays into one new ordered array, which is returned.
array1                  The first array; this array is not modified.
array2                  The second array; this array is not modified.
test                    Indicates the sort order of the array. See the description
                        of the test parameter in “Sorted Array Functions”
                        (page 23-43).
key                     Defines the key within each array element. Specify nil,
                        a path expression, or a function that takes one
                        parameter. See the description of the key parameter in
                        “Sorted Array Functions” (page 23-43).
uniqueOnly              A Boolean value. Specify a non-nil value to indicate
                        that elements with duplicate key values are not allowed
                        in the resulting array. Note that this works only if array1
                        and array2 are both free of equivalent elements.
                        Specify nil to indicate that elements with duplicate key
                        values are allowed in the resulting array.
                        If equivalent elements are found in the resulting array,
                        they are ordered as follows: equivalent elements from
                        the same source array retain their original ordering, and
                        equivalent elements from array1 come before those in
                        array2.

[p. 23-52]
BSearchLeft
          BSearchLeft(array, item, test, key)
          Uses binary search to find an element in a sorted array. The index of the
          smallest and leftmost element that is greater than or equal to item is returned.
          The value Length(array) is returned if item is larger than all elements.
          array                   The array to search.
          item                    The key value for which to search.
          test                    Indicates the sort order of the array. See the description
                                  of the test parameter in “Sorted Array Functions”
                                  (page 23-43).
          key                     Defines the key within each array element. Specify nil,
                                  a path expression, or a function that takes one
                                  parameter. See the description of the key parameter in
                                  “Sorted Array Functions” (page 23-43).
          Here is an example of how this function might be used:

// This code extracts all elements between "F" and "Na"
array := ["Ag","C","F","Fe","Hg","K","N","Na","Ni","Pu","Zn"];
pos1   := Min(Length(array)-1,BSearchLeft(array,"F",'|str<|,nil));
pos2   := Max(0,BSearchRight(array,"Na",'|str<|,nil));
ArrayMunger([],0,nil,array, pos1, pos2-pos1+1);

          BSearchRight
          BSearchRight(array, item, test, key)
          Uses binary search to find an element in a sorted array. The index of the
          largest and rightmost element that is less than or equal to item is returned.
          The value -1 is returned if all elements are larger than item.
          array                   The array to search.
          item                    The key value for which to search.

[p. 23-53]
test                    Indicates the sort order of the array. See the description
                                of the test parameter in “Sorted Array Functions”
                                (page 23-43).
        key                     Defines the key within each array element. Specify nil,
                                a path expression, or a function that takes one
                                parameter. See the description of the key parameter in
                                “Sorted Array Functions” (page 23-43).

Integer Math Functions
        These math functions operate on or return integers. (Some of the floating
        point functions can also operate on integers.)

        Abs
        Abs(x)
        Returns the absolute value of an integer or real number.
        x                       An integer or real number.

        Ceiling
        Ceiling(x)
        Returns the smallest integer that is not less than the specified real number.
        (Rounds up the real number to an integer.)
        x                       A real number.

        Floor
        Floor(x)
        Returns the largest integer that is not greater than the specified real number.
        (Rounds down the real number to an integer.)
        x                       A real number.

[p. 23-54]
GetRandomState
GetRandomState()
Returns the current state of the random number generator as a binary object
of unspecified format. The random state object is useful only for passing to
SetRandomState.

Max
Max( a, b )
Returns the maximum value of the two integers a and b.
a                       An integer.
b                       An integer.

Min
Min( a, b )
Returns the minimum value of the two integers a and b.
a                       An integer.
b                       An integer.

Real
Real(x)
Converts the specified integer to a real number.
x                       An integer.

Random
Random (low, high)
Returns a random integer in the range between the two integers, low and
high. The range is inclusive of the numbers low and high.
low                     An integer.
high                    An integer.

[p. 23-55]
For example:

random (0, 100)
#120      72

SetRandomSeed
SetRandomSeed (seedNumber)
Seeds the random number generator with the number you specify.
seedNumber              An integer.
When seeded with the same number, the random number generator
(Random function) returns the same sequence of random numbers each time
you reseed it. Do not use 0 to seed the generator as it will return 0 instead of
a random number. To generate virtually random numbers, seed it with the
value returned from the time function Ticks, as follows:

SetRandomSeed(Ticks());

Note
There is only one random number generator on the Newton,
so calls by other functions may interfere with your function
getting a consistent sequence of values. ◆

SetRandomState
SetRandomState(randomState)
Resets the random number generator to a previously saved state.
randomState             A random state object returned by GetRandomState.
The return value of this function is unspecified.
Note that this function provides different functionality from
SetRandomSeed, which lets you conveniently initialize the random state by
providing an integer seed value.

[p. 23-56]
Floating Point Math Functions
        NewtonScript provides the floating point math functions documented in this
        section.
        The NewtonScript floating point number system is based on standards 754
        and 854, adopted by the Institute of Electrical and Electronics Engineers
        (IEEE). For more details on IEEE-standard arithmetic than are given here,
        refer to the PowerPC Numerics volume of Inside Macintosh or to the Apple
        Numerics Manual, Second Edition. These books describe SANE, the standard
        Apple numeric environment. The NewtonScript environment supports many
        features of SANE.
        NewtonScript floating point numbers (also called real numbers) correspond
        to the double format of the IEEE standards. The number system supports
        representations for the following values:
        ■   Normal numbers—numbers with approximately 16 decimal digits of
            precision, ranging from          down to            .

        ■   Subnormal numbers—numbers ranging from                  down to
                     , whose precision diminishes from approximately 16 decimal
            digits down to less than one digit.
        ■   Signed zeros—the values +0 and -0, which compare equal, but whose
            behavior differs when, for example, it is divided into nonzero values.
        ■   Signed infinities—the values +INF and -INF, which indicate results too
            large to represent or the result of dividing a nonzero numerator by a zero
            denominator.
        ■   Not-a-Number symbols, or NaNs—values used to represent missing or
            uninitialized data, or the results of operations, such as , which have
            no meaning in the real number system.
        In some application areas, you may find it useful to think of signed zeros and
        infinities in terms of mathematical limits. For example, although +0 and -0

[p. 23-57]
compare as equal, it may be the case for a function f that

                        , and you may find it useful to exploit that fact.

Similarly, you may find it useful to interpret g(+INF) as              .
The functions in this section follow the model of the arithmetic operations set
forth in the IEEE standards; namely, they produce results that are exact when
the results are exactly representable in the number system, and otherwise
deliver the nearest (or nearly so) representable number to the mathematically
correct result. The IEEE standards specify that one or more exceptions be
raised when the result of an operation is different from the mathematical
result, or when the result is not defined in the real number system. The
possible exceptions are
■   Inexact—the result is rounded or otherwise altered from the mathematical
    result.
■   Underflow—the nonzero result is too tiny to represent except as zero or a
    subnormal number, and is rounded to less precision than a normal
    number.
■   Overflow—the result is too huge to represent as a normal number.
■   Divide by zero—the quotient of a nonzero value divided by zero produces
    +INF or -INF, according to the arguments’ signs.
■   Invalid—the result is not mathematically defined, as is the case with 0/0.
See “Managing the Floating Point Environment” (page 23-73) for further
discussion of the handling of floating point exceptions.
One feature of the IEEE standards and SANE is the choice of rounding
direction for results not exactly representable. In NewtonScript systems,
rounding is always to the nearest representable number (with ties going to
the value whose least-significant bit is zero). The IEEE standards also specify
rounding to the nearest value toward 0, toward +INF, or toward -INF.
However, the standards are written as though the rounding direction is
determined by a state variable in the floating point environment (see
“Managing the Floating Point Environment” (page 23-73)), while on the
ARM family of processors used by NewtonScript systems, rounding
direction is determined on an instruction-by-instruction basis.

[p. 23-58]
Acos
Acos(x)
Returns the inverse cosine in radians of x. Acos raises invalid for x < -1 or
x > 1. It raises inexact for all values except 1. Acos returns values between
zero and π.
x                       An integer or real number.

Acosh
Acosh(x)
Returns the inverse hyperbolic cosine of x. Acosh raises invalid for x < 1. It
raises inexact for all values except 1. Acosh(+INF) returns +INF, but Acosh
never overflows. Its value at the largest finite real number is approximately
710.
x                       An integer or real number.

Asin
Asin(x)
Returns the inverse sine in radians of x. Asin raises invalid for x < -1 or
x > 1. It raises inexact for all values except zero and raises underflow for any
finite x near zero. Asin returns values between –π/2 and π/2.
x                       An integer or real number.

Asinh
Asinh(x)
Returns the inverse hyperbolic sine of x. Asinh raises inexact for any values
except zero. Asinh(-INF) returns -INF and Asinh(+INF) returns +INF.
Asinh raises underflow for x near zero.
x                       An integer or real number.

[p. 23-59]
Atan
Atan(x)
Returns the inverse tangent in radians of x. It raises inexact for any values
except zero. Atan(-INF) returns –π/2 and Atan(+INF) returns π/2. Atan
returns values between –π/2 and π/2. It raises inexact for any nonzero x.
x                       An integer or real number.

Atan2
Atan2(x,y)
Returns the inverse tangent in radians of x/y. Atan2 uses the algebraic signs
of x and y to determine the quadrant of the result. It returns values between
–π and π. Its special cases are those of Atan.
x                       An integer or real number.
y                       An integer or real number.

Atanh
Atanh(x)
Returns the inverse hyperbolic of x. Atanh raises invalid for x < -1 or x > 1.
It raises inexact for all valid arguments except zero and raises underflow for
any finite x near zero. Atanh(-1.0) returns -INF and Atan(+1.0)returns
+INF.
x                       An integer or real number.

CopySign
CopySign(x,y)
Returns the value with the magnitude of x and sign of y.
x                       An integer or real number.
y                       An integer or real number.

[p. 23-60]
Note
The order of the parameters for CopySign matches the
recommendation of the IEEE 754 floating point standard,
which is the opposite of the SANE copysign function. ◆

Cos
Cos(x)
Returns the cosine of the radian value x. Cos raises inexact for all finite
arguments except zero. It is periodic with period 2π. Cos raises invalid when
x is infinite.
x                       An integer or real number.

Cosh
Cosh(x)
Returns the hyperbolic cosine of x. Cosh raises inexact for all finite
arguments except zero. Cosh(-INF) and Cosh(+INF) return +INF. Cosh
raises overflow for finite values of large magnitude.
x                       An integer or real number.

Erf
Erf(x)

Returns                     , the error function of x. Erf raises inexact for all
arguments except zero. It raises underflow for arguments near zero.
Erf(-INF) returns -1 and Erf(+INF) returns 1.
x                       An integer or real number.
Mathematically, the sum of Erf(x) and Erfc(x) should be 1, though the
relationship may not hold when roundoff or underflow affects the results
significantly.

[p. 23-61]
Erfc
Erfc(x)

Returns                     , the complementary error function of x. Erfc raises
inexact for all arguments except zero. Erfc(-INF) returns 2 and
Erfc(+INF) returns +0.
x                       An integer or real number.

Exp
Exp(x)
Returns ex, the exponential of the x. Exp is inexact for all nonzero finite
arguments. Exp(-INF) returns +0 and Exp(+INF) returns +INF. Exp raises
overflow for large, positive, finite x, and raises underflow for negative, finite
x of large magnitude.
x                       An integer or real number.

Expm1
Expm1(x)
Returns ex – 1, one less than the exponential of x. Expm1 avoids loss of
accuracy when x is nearly zero, and the difference is nearly zero. Expm1 is
inexact for all nonzero finite arguments. Expm1(-INF) returns -1 and
Expm1(+INF) returns +INF. Expm1 raises overflow for large, positive, finite
x, and raises underflow for x near zero.
x                       An integer or real number.

Fabs
Fabs(x)
Returns the absolute value of x. It never raises an exception.
x                       An integer or real number.

[p. 23-62]
FDim
FDim(x,y)
Returns the positive difference between its parameters:
■   If x > y, FDim returns x – y
■   Otherwise, if x <= y, FDim returns +0
■   Otherwise, if x is a NaN, FDim returns x.
■   Otherwise (y is a NaN), FDim returns y.
x                       An integer or real number.
y                       An integer or real number.

FMax
FMax(x,y)
Returns the maximum of its two parameters. NaN parameters are treated as
missing data:
■   If one parameter is a NaN and the other is a number, the number is
    returned.
■   If both parameters are NaNs, the first parameter is returned.
(This corresponds to the max function in FORTRAN.)
x                       An integer or real number.
y                       An integer or real number.

FMin
FMin(x,y)
Returns the minimum of its two parameters. NaN parameters are treated as
missing data:
■   If one parameter is a NaN and the other is a number, then the number is
    returned.
■   Otherwise, if both are NaNs, the first parameter is returned.

[p. 23-63]
(This corresponds to the min function in FORTRAN.)
x                       An integer or real number.
y                       An integer or real number.

Fmod
Fmod(x,y)
Returns the remainder when x is divided by y to produce a truncated
integral quotient. That is, Fmod returns the value x - y*Trunc(x/y).
x                       An integer or real number.
y                       An integer or real number.

Gamma
Gamma(x)
Returns Γ(x), the gamma function applied to x. Gamma raises inexact for all
nonintegral x. It raises invalid for nonpositive integral arguments z.
Gamma(p) returns (p-1)! for positive, integral p, with 0! defined as 1.
Gamma(+INF) returns +INF. Gamma can raise overflow.
x                       An integer or real number.

Hypot
Hypot(x,y)
Returns the square root of the sum of the squares of x and y, avoiding the
hazards of overflow and underflow when the arguments are large or tiny in
magnitude but the result is within range.
x                       An integer or real number.
y                       An integer or real number.

[p. 23-64]
IsFinite
IsFinite(x)
Returns true if x is finite; returns nil if x is infinite.
x                       An integer or real number.

IsNaN
IsNaN(x)
Returns true if x is a NaN; returns nil if x is a number.
x                       An integer or real number.

Note
Saying that x “is a NaN” and “is not a number” are not the
same thing. A NaN is a nonnumerical value in a numerical
format; on the other hand, a string such as "foo" is not a
number because it is not a numerical object. ◆

IsNormal
IsNormal(x)
Returns true if x is a normal number; returns nil if x is zero, subnormal,
infinite, or a NaN.
x                       An integer or real number.

LessEqualOrGreater
LessEqualOrGreater(x, y)
Returns true if neither x nor y is a NaN; therefore, the two arguments are
ordered; otherwise, returns nil.
x                       An integer or real number.
y                       An integer or real number.

[p. 23-65]
LessOrGreater
LessOrGreater(x, y)
Returns true if either x < y or x > y; otherwise, returns nil.
x                       An integer or real number.
y                       An integer or real number.

LGamma
LGamma(x)
Returns the natural logarithm of Γ(x), the gamma function applied to x.
LGamma raises inexact for all positive x. It raises invalid for negative or zero
x. LGamma(+INF) returns +INF.
x                       An integer or real number.

Log
Log(x)
Returns the natural logarithm of x. Log raises inexact for positive, finite
arguments except 1. Log(0.0) returns -INF and raises divide by zero.
Log(+INF) returns +INF. Log raises invalid for x < 0.
x                       An integer or real number.

Logb
Logb(x)
Returns the integral value k such that 1 ≤ |x|*2–k < 2, when x is finite and
nonzero. Logb(0.0) returns -INF and raises divide by zero. Logb(-INF)
and Logb(+INF) return +INF.

Log1p
Log1p(x)
Returns the natural logarithm of 1+x. While accurate for all arguments no
less than -1, Log1p preserves accuracy when x is nearly zero—when

[p. 23-66]
computing Log(1.0 + x) would suffer from the mere addition of x to 1.
Log1p raises inexact for all finite arguments greater than -1 except 0. It raises
invalid for any x less than -1 and raises underflow for x near zero.
Log1p(-1.0) returns -INF and raises divide by zero. Log1p(+INF)
returns +INF.
x                       An integer or real number.

Log10
Log10(x)
Returns the logarithm base 10 of x. Because of the mathematical relationship
                              , Log10 shares the computational properties of Log.
x                       An integer or real number.

NearbyInt
NearbyInt(x)
Returns x rounded to the nearest integral value. NearbyInt differs from
Rint only in that it does not raise the inexact exception.
x                       An integer or real number.

NextAfterD
NextAfterD(x,y)
Returns the next representable number after x in the direction of y.
If x and y are equal, the result is x. If either argument is a NaN, NextAfterD
returns one of the NaN arguments. When x is finite but the result is infinite,
NextAfterD raises overflow. When the result is zero or subnormal,
NextAfterD raises underflow.
x                       An integer or real number.
y                       An integer or real number.

[p. 23-67]
Pow
Pow(x,y)
Returns xy. When x < 0, Pow raises invalid unless y is an integral value. It can
raise inexact, overflow, underflow, and invalid.
x                       An integer or real number.
y                       An integer or real number.

RandomX
RandomX(x)
Returns a two-element array, based on the random seed x. The first element
of the result is a pseudo-random number that is the result of the SANE
randomx function. The second element is the new seed returned by the
randomx function. The result is an integral value between 0 and 231 – 1.
x                       An integer or real number.

Remainder
Remainder(x,y)
Returns the exact difference x – n*y, where n is a mathematical integer (as
opposed to a NewtonScript integer—n may be thousands of bits wide)
nearest to x/y in the sense of rounding to nearest integral value. The
magnitude of the result is no greater than half the magnitude of y. When the
result is zero, it has the sign of x. Remainder raises invalid when y is zero or
x is infinite. It never raises overflow, underflow, or inexact.
x                       An integer or real number.
y                       An integer or real number.

[p. 23-68]
RemQuo
RemQuo(x,y)
Returns a two-element array. The first element is Remainder(x, y). The
second element is the seven low-order bits of the quotient x/y rounded to
the nearest integer and given the sign of the quotient.
x                       An integer or real number.
y                       An integer or real number.

Rint
Rint(x)
Is identical to Nearbyint except that it raises inexact when its result differs
from x.
x                       An integer or real number.

RintToL
RintToL(x)
Returns an integer obtained by rounding x to an integral (real) value and
then converting that value to an integer. RintToL raises inexact when its
result differs in value from x. It raises invalid and returns an unspecified
value when the rounded value of x cannot be represented exactly as an
integer object.
x                       An integer or real number.

Note
RintToL always rounds to nearest integral value. ◆

[p. 23-69]
Round
Round(x)
Returns the integral real number obtained from x by adding 1/2 to x and
truncating the result to the nearest integer toward 0. It raises inexact when
the result differs from x.
x                       An integer or real number.

Scalb
Scalb(x, k)
Returns x * 2k. Scalb avoids explicit computation of 2k and so avoids the
complications of overflow or underflow when 2k is out of range but the result
isn’t. Scalb can raise overflow, underflow, and inexact. Scalb and Logb are
related by the formula 1 ≤ Scalb(x, RintToL(-Logb(x))) < 2 for finite,
nonzero x.
x                       An integer or real number.
y                       An integer.

SignBit
SignBit(x)
Returns a nonzero integer if the sign of x is negative; otherwise (the sign of x
is positive), returns the integer 0.
x                       An integer or real number.

Signum
Signum(x)
Returns the integer value -1 if x < 0, 0 if x = 0, or 1 if x > 0. If x is an integer,
Signum returns an integer; otherwise, if x is a real number, Signum returns a
real number. If x is neither an integer nor a real, Signum throws the
exception kFramesErrNotANumber.
x                       An integer or real number.

[p. 23-70]
Sin
Sin(x)
Returns the sine of the radian value x. Sin raises inexact for all finite values
except zero. It is periodic with period 2π. Sin raises invalid for infinite x and
raises underflow for x near zero.
x                       An integer or real number.

Sinh
Sinh(x)
Returns the hyperbolic sine of x. Sinh raises inexact for all finite arguments
except zero. Sinh(-INF) returns -INF and Sinh(+INF) returns +INF.
Sinh raises overflow for large finite values and raises underflow near zero.
x                       An integer or real number.

Sqrt
Sqrt(x)
Returns the square root of x. It raises invalid for x < 0, and can raise inexact
for positive x.
x                       An integer or real number.

Tan
Tan(x)
Returns the tangent of the radian value x. Tan raises inexact for all finite
values except zero. It is periodic with period π. Tan raises invalid for infinite
x and raises underflow for x near zero.
x                       An integer or real number.

[p. 23-71]
Tanh
Tanh(x)
Returns the hyperbolic tangent of x. Tanh raises inexact for all finite
arguments except zero. Tanh(-INF) returns -1 and Tanh(+INF) returns
+1. Tanh raises overflow for large finite values and raises underflow near
zero.
x                       An integer or real number.

Trunc
Trunc(x)
Returns the integral real number nearest to but no larger in magnitude than x.
x                       An integer or real number.

Unordered
Unordered(x, y)
Returns true if x and y satisfy none of x < y, x = y, or x > y (because one or
both of x and y are NaNs); if neither x nor y is a NaN, they satisfy one of the
three order relations and Unordered returns nil.
x                       An integer or real number.
y                       An integer or real number.

UnorderedGreaterOrEqual
UnorderedGreaterOrEqual(x, y)
Returns true if x and y satisfy x ≥ y or are unordered (because one or both of
x and y are NaNs); otherwise, returns nil.
x                       An integer or real number.
y                       An integer or real number.

[p. 23-72]
UnorderedLessOrEqual
UnorderedLessOrEqual(x, y)
Returns true if x and y satisfy x ≤ y or are unordered (because one or both of
x and y are NaNs); otherwise, returns nil.
x                       An integer or real number.
y                       An integer or real number.

UnorderedOrEqual
UnorderedOrEqual(x, y)
Returns true if x and y satisfy x = y or are unordered (because one or both of
x and y are NaNs); otherwise, returns nil.
x                       An integer or real number.
y                       An integer or real number.

UnorderedOrGreater
UnorderedOrGreater(x, y)
Returns true if x and y satisfy x > y or are unordered (because one or both of
x and y are NaNs); otherwise, returns nil.
x                       An integer or real number.
y                       An integer or real number.

UnorderedOrLess
UnorderedOrLess(x, y)
Returns true if x and y satisfy x < y or are unordered (because one or both of
x and y are NaNs); otherwise, returns nil.
x                       An integer or real number.
y                       An integer or real number.

[p. 23-73]
Managing the Floating Point Environment
The floating point environment is a set of state variables maintained by the
Newton system and the underlying processor. The environment contains
information about which floating point exceptions have occurred. Floating
point exceptions are distinct from NewtonScript exceptions. When floating
point exceptions arise (for example, overflow arises when the sum of two
huge numbers is too large to represent in the number system), the system
raises an exception flag in the environment. Exception flags can be tested,
cleared, or raised by functions in this section. Once raised, an exception flag
remains raised until you clear it using calls from this section. The predefined
constants used to select the floating point exception flags are shown in
Table 23-2.

Table 23-2      Floating point exceptions

Constant                  Value       Meaning
fe_Inexact                0x010       inexact
fe_DivByZero              0x002       divide by zero
fe_Underflow              0x008       underflow
fe_Overflow               0x004       overflow
fe_Invalid                0x001       invalid
fe_All_Except             0x01F       all exceptions

You can refer to multiple exceptions in a single function invocation by
forming the bitwise-OR of the predefined constants, using expressions like
Bor(Bor(fe_Invalid, fe_DivByZero), fe_Overflow).

[p. 23-74]
Note
The representation of the floating point environment is
implementation dependent. Functions that manipulate the
environment and its components do so without exposing
their implementation. In particular, the floating point
exception flags may or may not be implemented as
single bits. ◆
The functions that manage the floating point environment are based on
recommended numerical extensions to the ANSI C language. The
recommendations for C include functions to test and alter the direction of
rounding. Although the direction of rounding is determined by the
environment on most systems, Newton systems based on the ARM family of
processors determine the rounding direction on an instruction-by-instruction
basis, so rounding is not determined by the environment.
You can pass the predefined constant fe_Dfl_Env to the functions
FeSetEnv and FeUpdateEnv, which take an environment object as a
parameter. Fe_Dfl_Env indicates the default environment, in which all
exception flags are clear.

FeClearExcept
FeClearExcept(excepts)
Clears the floating point exception flags indicated by excepts.
excepts                 The integer bitwise-OR of one or more floating point
                        exceptions.

FeGetEnv
FeGetEnv()
Returns a data object representing the current floating point environment.

[p. 23-75]
FeGetExcept
FeGetExcept(excepts)
Returns a data object representing the current state of the exception flags
indicated by excepts.
excepts                 The integer bitwise-OR of one or more floating point
                        exceptions.

Note
The representation of the exception flags is unspecified. ◆

FeHoldExcept
FeHoldExcept()
Returns a data object representing the current floating point environment,
and clears the exception flags.

FeRaiseExcept
FeRaiseExcept(excepts)
Raises the floating point exception flags indicated by excepts.
excepts                 The integer bitwise-OR of one or more floating point
                        exceptions.

Note
Because floating point exceptions are not tied to the general
NewtonScript exception-handling mechanism, raising a flag
merely sets an internal variable; raising a flag does not alter
the flow of control. ◆

[p. 23-76]
FeSetEnv
FeSetEnv(envObj)
Installs the floating point environment represented by the object envObj.
envObj                  Either the predefined constant fe_Dfl_Env or an
                        object returned by a call to FeGetEnv or
                        FeHoldExcept.

FeSetExcept
FeSetExcept(flagObj, excepts)
The parameter flagObj is an object containing an implementation-dependent
representation of one or more floating point exception flags; flagObj must be
set by a previous call to FeGetExcept. FeSetExcept alters the current
environment so that those floating point exception flags indicated by excepts
match the corresponding values in flagObj.
flagObj                 An object (returned by a previous call to FeGetExcept)
                        containing a representation of one or more floating
                        point exception flags.
excepts                 The integer bitwise-OR of one or more floating point
                        exceptions.
This function does not raise exceptions; it just alters the state of the flags.

FeTestExcept
FeTestExcept(excepts)
Returns the bitwise-OR of the floating point exceptions indicated by excepts
whose flags are raised in the current environment.
excepts                 The integer bitwise-OR of one or more floating point
                        exceptions.

[p. 23-77]
FeUpdateEnv
        FeUpdateEnv(envObj)
        Saves the state of the current exception flags, installs the environment
        represented by envObj, and then re-raises the saved exceptions.
        envObj                  Either the predefined constant fe_Dfl_Env or an
                                object returned by a call to FeGetEnv or
                                FeHoldExcept.
        You can use FeUpdateEnv in conjunction with FeHoldExcept to write
        functions that hide spurious exceptions from their callers:

        func() begin
            savedEnv := FeHoldExcept(); // clears flags
            result := ...; // ecomputation in which underflow and
                           // divide by zero are benign
            FeClearExcept(BOR(fe_Underflow, fe_DivByZero));
            FeUpdateEnv(savedEnv); // merge old flags with new
            return result
        end

Financial Functions
        These functions perform financial calculations.

        Annuity
        Annuity(r, n)

        Returns the value of the financial formula               . When r is the
        periodic interest rate and n the number of periods, p*Annuity(r, n) is the
        present value of a series of n periodic payments of size p. Annuity is robust
        over the entire range of r and n, whether financially meaningful or not.

[p. 23-78]
Annuity raises invalid for r < -1. When r = -1:
■   Annuity(-1, n) returns -1 for n < 0.
■   Annuity(-1, 0) returns 0.
■   Annuity(-1, n) returns +INF and raises divide by zero for n > 0.
Otherwise, r > -1. When r is nonzero, Annuity(r, 0) returns r; otherwise,
Annuity(0, n) returns n. Annuity raises inexact in all other cases, and
can raise overflow or underflow.
r                       An integer or real number.
n                       An integer or real number.

Compound
Compound(r, n)

Returns the value of the financial formula             . When r is the
periodic interest rate and n the number of periods, P*Compound(r, n) is
the future value of a principal amount P. Compound is robust over the entire
range of r and n, whether financially meaningful or not.
Compound raises invalid for r < -1. When r = -1:
■   Compound(-1, n) returns +INF and raises divide by zero for n < 0.
■   Compound(-1, 0) returns 1.
■   Compound(-1, n) returns +0 for n > 0.
Otherwise, r > 0. Compound(r, 0) returns 1; Compound(0, n) raises
invalid when n is infinite. Compound can raise inexact, overflow, or
underflow.
r                       An integer or real number.
n                       An integer or real number.

[p. 23-79]
GetExchangeRate
GetExchangeRate(country1, country2)
Returns the currency exchange rate between two countries as a floating point
number. This function first checks for an updated rate stored in the system
soup and then checks for the rate stored in ROM. This function returns nil if
it can’t find the rate in either place.
country1                A symbol identifying a country.
country2                A symbol identifying a country.
Here is an example:

rate := GetExchangeRate('USA, 'Japan);

Note
country1 and country2 can be any country name (with the
spaces dropped) for example; SouthKorea. ◆

SetExchangeRate
SetExchangeRate(country1, country2, rate)
Saves the currency exchange rate between any two countries as a floating
point number in the system soup. Subsequent calls to GetExchangeRate
return this value instead of the original value stored in ROM.
country1                A symbol identifying a country.
country2                A symbol identifying a country.
rate                    The currency exchange rate between country1 and
                        country2.
Here is an example:

SetExchangeRate('USA, 'Japan, 87.5);

Note
country1 and country2 can be any country name (with the
spaces dropped) for example; SouthKorea. ◆

[p. 23-80]
GetUpdatedExchangeRates
        GetUpdatedExchangeRates()
        Returns a frame containing the updated currency exchange rates that have
        been stored in the system soup by use of the SetExchangeRate function.
        The GetUpdatedExchangeRates function is called by both
        GetExchangeRate and SetExchangeRate. Normally, you do not need to
        call this function unless you want to retrieve all of the updated exchange
        rates together.

Exception Functions
        These functions raise and handle NewtonScript exceptions in an application.
        For more information about exception handling and how to use these
        functions, refer to the chapter “Flow of Control” in The NewtonScript
        Programming Language. For a list of system exceptions, see Appendix A,
        “Error Codes.”
        The section “Managing the Floating Point Environment” (page 23-73)
        describes some functions that deal with floating-point exceptions, which are
        not related to NewtonScript exceptions.

        Throw
        Throw(name, data)
        Raises an exception and creates an exception frame with the specified name
        and data.
        name                    An exception symbol that names the exception being
                                raised.
        data                    The data for the exception. The possible values for this
                                parameter depend on the composition of name and are
                                shown in Table 23-3.

[p. 23-81]
Table 23-3      Exception frame data slot name and contents

Exception symbol              Slot name     Slot contents
Contains part with            data         A data object, which can be
prefix type.ref                            any NewtonScript object
Contains part with            message      A message string
prefix evt.ex.ms|
Any other                     error        An integer error code

See the chapter “Flow of Control” in The NewtonScript Programming Language
for more information on Throw.

Rethrow
Rethrow()
Reraises the current exception to allow the next enclosing Try statement an
opportunity to handle it. Rethrow throws the current exception again,
passing along the same parameters that were passed with the original call to
the Throw function. This functionality lets you pass control from within an
exception handler to the next enclosing Try statement.

IMPORTANT
You can call the Rethrow function only from within the
dynamic extent of an onexception clause. ▲

CurrentException
CurrentException()
During exception processing (that is, inside the dynamic extent of an
onexception block), returns the frame associated with the current
exception. You can examine the frame returned by CurrentException to
determine what kind of exception you are handling. For example, you can
call the HasSlot function to determine if the frame contains a slot named
error, and take appropriate action thereafter. (The format of the frame

[p. 23-82]
depends on the exception, but it always contains a name slot with the
exception symbol.)
CurrentException gives a meaningful response only from within the
dynamic extent of an onexception clause. Outside the extent of
onexception, it returns nil.

RethrowWithUserMessage
RethrowWithUserMessage(userTitle,userMessage,override)
Unhandled exceptions currently end up displaying a Notify dialog whose
contents are sometimes not very informative to the user. This function allows
you to catch an exception, specify a more descriptive message, and then
rethrow the exception. If it remains unhandled, the system uses the userTitle
and userMessage in the Notify dialog.
userTitle               A string used as the title of the Notify dialog.
userMessage             A string used as the body text of the Notify dialog.
override                If the exception has already been annotated with a title
                        and a message, this flag controls whether or not to
                        override the existing annotations. Set this slot to
                        non-nil to override any existing annotations, or nil to
                        preserve them.
This function does not return.
If the exception has a type.ref part, the userTitle and userMessage are
added to the existing data. Otherwise, the exception that is rethrown is
changed to have a type.ref part. For example, an exception named
|evt.ex.bozo| becomes |evt.ex.bozo;type.ref|, and the error is
put into the error slot of the data frame. Because this change adds an
exception part—leaving the existing ones intact—it shouldn’t interfere with
other try blocks looking for the exception (unless they make dangerous
assumptions about the format of the exception frame).

[p. 23-83]
Note
        Exceptions of the type |evt.ex.msg| are changed to
        |evt.ex;type.ref|. You shouldn’t use exceptions of the
        type |evt.ex.msg| in final code anyway—they’re only for
        debugging. ◆

Message-Sending Functions
        These functions send messages or execute other functions.

        Apply
        Apply(function, parameterArray)
        Calls a function, passing the supplied parameters. The Apply function
        returns the return value of the function it called.
        function                The function to call.
        parameterArray          An array of parameters to pass to the function. You can
                                specify nil if there are no parameters to pass (this saves
                                allocating an empty array).
        Apply respects the environment of the function object it is passed. Using
        Apply is similar to using the NewtonScript call statement.
        Apply is useful when you want to call a function, but don’t know until run
        time the number of parameters it takes. If you know the number of
        parameters the function takes ahead of time, you can use the NewtonScript
        call statement to call the function.
        Here’s an example of using this function in the Inspector:

        f:=func(x,y) x*y;
        Apply(f, [10,2]);
        #50      20

[p. 23-84]
The Apply call is equivalent to:

f(10,2);

IsHalting
IsHalting(functionObject, args)
Returns non-nil if the function object returns. IsHalting can test a
function object before calling it with the specified arguments. It does not
actually call the function object; instead, it determines if it will ever return a
value (as opposed to getting into an infinite loop). If the function will throw
an exception, it returns the symbol 'throws.
functionObject          The function object you want to test.
args                    Array of arguments for the function object.

Perform
Perform(frame, message, parameterArray)
Sends a message to a frame; that is, a method with the name of the message
is executed in the frame. Both parent and proto inheritance search for the
method if it does not exist in the frame. If the method is not found, an
exception is thrown.
frame                   The frame to which to send the message.
message                 A symbol naming the message to send.
parameterArray          An array of parameters to pass along with the message.
                        You can specify nil if there are no parameters to pass
                        (this saves allocating an empty array).
The Perform function returns the return value of the message it sent.
Note that the method named by message is executed in the context of frame,
not in the context of the frame from within which Perform is called.
The Perform function is useful when you want to send a message, but don’t
know until run time the name of the message or the number of parameters it

[p. 23-85]
takes. If you do know these things ahead of time, you can use the standard
NewtonScript message sending syntax.
For variations of the Perform function, see PerformIfDefined,
ProtoPerform, and ProtoPerformIfDefined.
Here’s an example of using this function in the Inspector:

f:={multiply: func(x,y) x*y};
perform(f, 'multiply, [10,2]);
#50      20

Note that

f:multiply(10,2)
is equivalent to

Perform(f, 'multiply,[10,2])

PerformIfDefined
PerformIfDefined(receiver,message,paramArray)
Sends a message to a frame; that is, a method with the name of the message
is executed in the frame. Both parent and proto inheritance search for the
method if it does not exist in the frame. If the method is not found, an
exception is not thrown.
receiver                The frame to which you want to send the message.
message                 A symbol that is the name of the message to send to
                        receiver.
paramArray              An array of parameters to pass with the message. You
                        can specify nil if there are no parameters to pass (this
                        saves allocating an empty array).
This function returns the return value of the message it sent. If the method is
not found, this function returns nil.

[p. 23-86]
Contrast this function with Perform (page 23-84), which is exactly the
same, except that Perform throws an exception if the method is not found.
Also, contrast this function with ProtoPerform and
ProtoPerformIfDefined (page 23-86), which search only the proto chain
for the method.

ProtoPerform
ProtoPerform(receiver,message,paramArray)
Sends a message to a frame; that is, a method with the name of the message
is executed in the frame. Only proto inheritance searches for the method if it
does not exist in the frame. If the method is not found, an exception is
thrown.
receiver                The frame to which you want to send the message.
message                 A symbol that is the name of the message to send to
                        receiver.
paramArray              An array of parameters to pass with the message. You
                        can specify nil if there are no parameters to pass (this
                        saves allocating an empty array).
This function returns the return value of the message it sent.
Contrast this function with Perform, which is exactly the same, except that
Perform searches both the parent and proto chains for the method.
Also, contrast this function with PerformIfDefined and
ProtoPerformIfDefined , which do not throw exceptions if the method
is not found.

ProtoPerformIfDefined
ProtoPerformIfDefined(receiver,message,paramArray)
Sends a message to a frame; that is, a method with the name of the message
is executed in the frame. Only proto inheritance searches for the method if it
does not exist in the frame. If the method is not found, an exception is not
thrown.

[p. 23-87]
receiver                The frame to which you want the message sent.
        message                 A symbol that is the name of the message to send to
                                receiver.
        paramArray              An array of parameters to pass with the message. You
                                can specify nil if there are no parameters to pass (this
                                saves allocating an empty array).
        This function returns the return value of the message it sent. If the method is
        not found, this function returns nil.
        Contrast this function with PerformIfDefined (page 23-85), which is
        exactly the same, except that PerformIfDefined searches both the parent
        and proto chains for the method.
        Also, contrast this function with Perform (page 23-84) and ProtoPerform
        (page 23-86), which search both the parent and proto chains for the method.

Deferred Message Sending Functions
        This section describes utility functions for delayed and deferred actions.

        AddDeferredCall
        AddDeferredCall(functionObject,paramArray)
        Queues a function object to execute the next time the system main event loop
        is executed.
        functionObject          The function object to execute.
        paramArray              An array of parameters to pass to the functionObject. You
                                can specify nil if there are no parameters to pass (this
                                saves allocating an empty array).
        This function always returns non-nil.
        Use this function so that the currently executing method (within which this
        function is called) has a chance to finish its execution and return up the call

[p. 23-88]
chain before the deferred function object is called. The function object is
called before the next event is handled.
The AddDeferredCall function puts a type of event in a first-in-first-out
queue that also contains user actions. Normally, this means that if you call
AddDeferredCall and then the user taps, the deferred function call occurs
first. However, just because the user takes an action does not mean that it is
processed immediately. Different components of the Newton operating
system are processed in separate threads and thus, you cannot rely on events
being processed in a predictable order.
Note also that ViewIdleScript methods can be called several times before
deferred function calls are executed. Suppose you have, for example, some
networking code that initializes a view. Since this is networking code, you
have a ViewIdleScript method that’s called every 200 milliseconds to
look for new names on the network. You then have the view initialized by a
deferred function call. The ViewIdleScript method may be called two or
three times before the deferred function call is made.

AddDelayedCall
AddDelayedCall(functionObject,paramArray,delay)
Schedules a function object to execute after a specific delay.
functionObject          The function object to execute.
paramArray              An array of parameters to pass to the functionObject. You
                        can specify nil if there are no parameters to pass (this
                        saves allocating an empty array).
delay                   The time in milliseconds after which the functionObject
                        is executed
This function always returns non-nil.

[p. 23-89]
AddDeferredSend
AddDeferredSend(receiver,message,paramArray)
Queues a message to be send the next time the system main event loop
executes.
receiver                The frame to which to send the message.
message                 A symbol that is the name of the message to send to
                        receiver.
paramArray              An array of parameters to pass with the message. Specify
                        nil if there are no parameters to pass (this saves
                        allocating an empty array).
This function always returns non-nil.
Use this function so that the currently executing method (within which this
function is called) has a chance to finish its execution and return up the call
chain before the deferred message is sent. The message is sent before the next
event is handled.
The AddDeferredSend function puts a type of event in a first-in-first-out
queue that also contains user actions. Normally, this means that if you call
AddDeferredSend and then the user taps, the deferred message send
occurs first. However, just because the user takes an action does not mean
that it is processed immediately. Different components of the Newton
operating system are processed in separate threads and thus, you cannot rely
on events being processed in a predictable order.
Note also that ViewIdleScript methods can be called several times before
deferred message sends are executed. Suppose you have, for example, some
networking code that initializes a view. Since this is networking code, you
have a ViewIdleScript method that’s called every 200 milliseconds to
look for new names on the network. You then have the view initialized by a
deferred message send. The ViewIdleScript method may be called two or
three times before the deferred message send is made.

[p. 23-90]
AddDelayedSend
AddDelayedSend(receiver,message,paramArray,delay)
Schedules a message to send after a specific delay.
receiver                The frame to which to send the message.
message                 A symbol that is the name of the message to send to
                        receiver.
paramArray              An array of parameters to pass with the message. You
                        can specify nil if there are no parameters to pass (this
                        saves allocating an empty array).
delay                   The time in milliseconds after which the message is sent.
This function always returns non-nil.

AddProcrastinatedCall
AddProcrastinatedCall(funcSymbol,functionObject,paramArray,delay)
Queues a function object to execute at a later time.
funcSymbol              A unique symbol identifying the function object to
                        execute. Append your developer signature to form this
                        symbol to ensure that it is unique in the system.
functionObject          The function object to execute at a later time.
paramArray              An array of parameters to pass to the functionObject. You
                        can specify nil if there are no parameters to pass (this
                        saves allocating an empty array).
delay                   The approximate time in milliseconds after which the
                        functionObject is executed. Specify zero to cause the
                        function to execute the next time the system main event
                        loop executes. Zero does not cause immediate execution
                        of the function.
The return value of this function is undefined.
If, prior to executing functionObject, another function object with the same
identifying funcSymbol is queued, the originally queued function is cancelled.

[p. 23-91]
Similarly, the execution of this second function can be preempted by yet
another queued function with the same funcSymbol, and so on.
This function is useful for preventing lengthy operations from occurring
multiple times in a row when a single operation would suffice. For example,
you might call EntryChange in several places in your code, to flush an
entry to a soup. However, you really need to call EntryChange only once,
after the last slot changes. You could use a function call like this to help
prevent multiple calls to EntryChange from occurring one after another:

AddProcrastinatedCall('|flush:mySignature|,
                     functions.EntryChange, [entry], 0);

AddProcrastinatedSend
AddProcrastinatedSend(msgSymbol,receiver,message,paramArray,delay)
Queues a message to send at a later time.
msgSymbol               A unique symbol identifying the message to send.
                        Append your developer signature to form this symbol
                        to ensure that it is unique in the system.
receiver                The frame to which you want to send the message.
message                 A symbol that is the name of the message to send to
                        receiver.
paramArray              An array of parameters to pass with the message. You
                        can specify nil if there are no parameters to pass (this
                        saves allocating an empty array).
delay                   The approximate time in milliseconds after which the
                        message is sent. Specify zero to cause the function to
                        execute the next time the system main event loop
                        executes. Zero does not cause immediate execution of
                        the function.
The return value of this function is undefined.
If, prior to sending message, another message with the same identifying
msgSymbol is queued, the originally queued message is cancelled. Similarly,

[p. 23-92]
sending the second message can be preempted by yet another queued
        message with the same msgSymbol, and so on.
        This function is useful for preventing lengthy operations from occurring
        multiple times in a row when a single operation would suffice. Here is an
        example of calling this function:

        AddProcrastinatedSend('|update:mySignature|, base,
        'updateViews, nil, 0);

Data Extraction Functions
        These functions extract chunks of data from other objects of various types.
        All integers are stuffed and extracted in 2’s-complement big-endian form. In
        this form, byte 0 is the most significant byte, as found on the Newton and
        Macintosh. The opposite of this is little-endian, where byte 0 is least-
        significant byte, as found on Intel-based computers. For example, the
        number 0x12345678 is stored as:
        big-endian       12     34    56   78
        little-endian    78    56     34   12
        All Unicode conversions use the Macintosh extended character set for codes
        greater than or equal to 128.

        ExtractByte
        ExtractByte(data, offset)
        Returns one signed byte from the given offset.
        data                    The data from which to extract the return value.
        offset                  An integer giving the position in data from which to
                                extract the return value.

[p. 23-93]
For example:

ExtractByte("\u12345678",0);
#3FC      255

ExtractBytes
ExtractBytes(data, offset, length, class)
Returns a binary object of class class containing length bytes of data starting
at offset within data.
data                    The data from which to extract the return value.
offset                  An integer giving the position in data from which to
                        extract the return value.
length                  An integer giving the number of bytes to extract.
class                   A symbol specifying the class of the return value.

ExtractChar
ExtractChar(data, offset)
Returns a character object of the character at the given offset in the data.
data                    The data from which to extract the return value.
offset                  An integer giving the position in data from which to
                        extract the return value.
Gets one byte at the specified offset, converts it to Unicode, and returns the
character it makes from it.
For example:

ExtractChar("\uFFFFFFFF",0);
//$\u02C results from a ASCII to UNICODE conversion.
#2C76     $\u02C7
//Note $a is at offset 1 in a Unicode string
ExtractChar("abc",0);
#6        $\00

[p. 23-94]
ExtractChar("abc",1);
#616      $a

ExtractLong
ExtractLong(data, offset)
Returns an integer object of the low 29 bits of an unsigned long int at the
given offset, right-justified (that is, the low 29 bits of a 4-byte value).
data                    The data from which to extract the return value.
offset                  An integer giving the position in data from which to
                        extract the return value.
Reads four bytes at the specified offset, but ignores the high-order bits (first
two). Returns a 30-bit signed value.

ExtractLong("\uFFFFFFFF",0);
#FFFFFFFC -1
ExtractLong("\uC0000007",0);
#1C       7

ExtractXLong
ExtractXLong(data, offset)
Returns an integer object of the high 29 bits of an unsigned long int at the
given offset, right-justified (that is, the high 29 bits of a 4-byte value).
data                    The data from which to extract the return value.
offset                  An integer giving the position in data from which to
                        extract the return value.
For example:

ExtractXLong("\u0000000F",0);
#4        1

[p. 23-95]
ExtractWord
ExtractWord(data, offset)
Returns a 2-byte signed integer object from the given offset.
data                    The data from which to extract the return value.
offset                  An integer giving the position in data from which to
                        extract the return value.
For example:

ExtractWord("\uFFFFFFFF",0);
#FFFFFFFC -1
//if you want unsigned use:
band(ExtractWord(-),0xFFFF);
#40004    65535

ExtractCString
ExtractCString(data, offset)
Returns a Unicode string object derived from the null-terminated C-style
string at the given offset.
data                    The data from which to extract the return value.
offset                  An integer giving the position in data from which to
                        extract the return value.

ExtractPString
ExtractPString(data, offset)
Returns a Unicode string object derived from the Pascal-style string (a length
byte followed by text) at the given offset.
data                    The data from which to extract the return value.
offset                  An integer giving the position in data from which to
                        extract the return value.

[p. 23-96]
ExtractUniChar
        ExtractUniChar(data, offset)
        Gets two bytes at the specified offset and returns the Unicode character
        represented by those bytes.
        data                    The data from which to extract the return value.
        offset                  An integer giving the position in data from which to
                                extract the return value.
        For example:

        ExtractUniChar("abc",0);
        #616      $a

Data Stuffing Functions
        These functions are used to stuff chunks of data into objects of various types.
        All integers are stuffed in 2’s-complement big-endian form. For a discussion
        of this, see “Data Extraction Functions” (page 23-92).

        StuffByte
        StuffByte(obj, offset, toInsert)
        Writes the low-order byte of toInsert, at the specified offset in obj.
        obj                     A binary object into which to stuff the data.
        offset                  The position, in bytes, in obj at which to begin stuffing.
        toInsert                The data to stuffed into obj.
        For example:

        x := "\u00000000";
        StuffByte(x,0,-1);
        x[0]

[p. 23-97]
#FF006            $\uFF00

x := "\u00000000";
StuffByte(x,0,0xFF);
x[0]
#FF006    $\uFF00

StuffChar
StuffChar(obj, offset, toInsert)
Stuffs one byte into obj at the specified offset.
obj                       A binary object into which to stuff the data.
offset                    The position, in bytes, in obj at which to begin stuffing.
toInsert                  A character or integer to stuff into obj. You pass it a
                          two-byte Unicode value as toInsert. The function makes
                          a one-byte character from that value and stuffs the
                          one-byte character.
This accepts a character or integer as its third parameter, toInsert:
■     If toInsert: is an integer: writes the low byte of toInsert.
■     If toInsert: is a character: converts from Unicode and writes a byte.
For example:

x := "\u00000000";
StuffChar(x,1,Ord($Z));
x[0]
#5A6      $Z

x := "\u00000000";
StuffChar(x,1,-1);
x[0]
#1A6      $\1A

[p. 23-98]
ExtractByte(x,1)
#68       26
ExtractByte(x,0)
#0        0

StuffCString
StuffCString(obj, offset, aString)
Converts a Newton Unicode string into a null-terminated C-style string and
stuffs it at the given offset into a binary object.
obj                     A binary object into which to stuff the data.
offset                  The position, in bytes, in obj at which to begin stuffing.
aString                 A Unicode string to stuff into obj.
The string aString is converted into ASCII format using Macintosh roman
string encoding. It is then stuffed into obj, beginning at the byte offset offset. It
is followed by a null-byte terminator.
This function throws an exception if aString does not fit into obj beginning at
the given offset, or if the offset is negative. The length of obj is not altered.

StuffLong
StuffLong(obj, offset, toInsert)
Writes four bytes at the specified offset using the 30 bit signed value you
pass it as the third parameter, and sign extends it to 32 bytes.
obj                     A binary object into which to stuff the data.
offset                  The position, in bytes, in obj at which to begin stuffing.
toInsert                The data to stuff into obj.
For example:

x := "\u00000000";
StuffLong(x,0,-1);
x[0]

[p. 23-99]
#FFFF6    $\uFFFF
x[1]
#FFFF6    $\uFFFF
x := "\u00000000";
StuffLong(x,0,0x3FFFFFFA);
x[0]
#FFFF6    $\uFFFF
x[1]
#FFFA6    $\uFFFA

StuffPString
StuffPString(obj, offset, aString)
Converts a Newton Unicode string into a Pascal-style string (a length byte
followed by text) and stuffs it at the given offset into a binary object.
object                  A binary object into which to stuff the data.
offset                  The position, in bytes, in obj at which to begin stuffing.
aString                 A Unicode string to stuff into obj. This string must be no
                        longer than 255 characters.
The string aString is converted into ASCII format using Macintosh roman
string encoding. Then a length byte followed by the string is stuffed into obj,
beginning at the byte offset offset. The length byte indicates the number of
characters in the string.
This function throws an exception if aString does not fit into obj beginning at
the given offset, or if the offset is negative. The length of obj is not altered.

StuffUniChar
StuffUniChar(obj, offset, toInsert)
Stuffs the two-byte Unicode encoding for the character indicated by toInsert
into obj at the specified offset.
obj                     A binary object into which to stuff the data.
offset                  The position, in bytes, in obj at which to begin stuffing.

[p. 23-100]
toInsert                A character or integer to stuff into obj.
For example:

x := "\u00000000";
StuffUniChar(x,0,"\uF00F"[0]);
x[0]
#F00F6    $\uF00F

x := "\u00000000";
StuffUniChar(x,0,0x0AA0);
x[0]
#AA06     $\u0AA0

StuffWord
StuffWord(obj, offset, toInsert)
Writes the low-order two bytes of toInsert at the specified offset.
obj                     A binary object into which to stuff the data.
offset                  The position, in bytes, in obj at which to begin stuffing.
toInsert                The data to stuff into obj.
For example:

x := "\u00000000";
StuffWord(x,0,0x3FFF1234);
x[0]
#12346    $\u1234

x := "\u00000000";
StuffWord(x,0,-1);
x[0]
#FFFF6    $\uFFFF

[p. 23-101]
Getting and Setting Global Variables and Functions
        These functions get, set, and test for the existence of global variables and
        functions.

        GetGlobalFn
        GetGlobalFn(symbol)
        Returns a global function. If the function is not found, nil is returned.
        symbol                  A symbol naming the global function to get.

        GetGlobalVar
        GetGlobalVar(symbol)
        Returns the value of a slot in the system globals frame. If the slot is not
        found, nil is returned.
        symbol                  A symbol naming the global variable whose value to get.

        GlobalFnExists
        GlobalFnExists(symbol)
        Returns non-nil if the global function identified by symbol exists, otherwise
        returns nil.
        symbol                  A symbol naming the global function’s existence to
                                check.

[p. 23-102]
GlobalVarExists
GlobalVarExists(symbol)
Returns non-nil if the global variable identified by symbol exists, otherwise
returns nil.
symbol                  A symbol naming the global variable’s existence to
                        check.

DefGlobalFn
DefGlobalFn(symbol, function)
Defines a global function. The symbol identifying the function is returned.
symbol                  A symbol naming the global function to define. To
                        avoid naming conflicts with other global functions,
                        choose a name that includes your appSymbol, which
                        includes the developer signature you have registered
                        with Newton DTS.
function                A function object.
Note that the global function is destroyed if the system is reset.
You must remove any global functions created by your application when
your application is removed. You can do this with UnDefGlobalFn in the
application RemoveScript function.

IMPORTANT
Do not create global functions unless it is absolutely
necessary. Global functions occupy NewtonScript heap
space. They can conflict with system global functions and
other applications’ global functions. In most cases, you can
use methods in your application base view instead of global
functions. ▲

[p. 23-103]
DefGlobalVar
DefGlobalVar(symbol, value)
Defines a global variable—that is, a slot in the system globals frame. The
value of the variable is returned.
symbol                  A symbol naming the global variable to define. To avoid
                        naming conflicts with other globals, choose a name that
                        includes your appSymbol, which includes the
                        developer signature you have registered with Newton
                        DTS.
value                   The value to assign to the global variable.
The system ensures that the object created exists entirely in internal RAM (it
calls EnsureInternal on the object identified by symbol. Note that the
global variable is destroyed if the system is reset.
You must remove any globals created by your application when your
application is removed. You can do this with UnDefGlobalVar in the
application RemoveScript function.

IMPORTANT
Do not create global variables unless it is absolutely
necessary. Global variables occupy NewtonScript heap
space. They can conflict with system globals and other
applications’ globals. In most cases, you can put any global
data that you need in your application base view or in a
soup. ▲

UnDefGlobalFn
UnDefGlobalFn(symbol)
Removes a global function you previously defined. This function returns nil.
symbol                  A symbol naming the global function to remove.

[p. 23-104]
UnDefGlobalVar
         UnDefGlobalVar(symbol)
         Removes a previously defined global variable. This function returns nil.
         symbol                  A symbol naming the global variable to remove.

Debugging Functions
         These functions are used to debug Newton applications. See the Newton
         Toolkit User’s Guide for complete details on debugging an application.

         ▲ WA R N I N G
         Do not use these functions in release applications.   ▲

         BreakLoop
         BreakLoop()
         Halts execution and allows you to examine the state of your application on
         the Newton. You can also execute any valid NewtonScript code, including
         the functions built into the Newton, while in a break loop.
         If the Newton executes the BreakLoop function when it’s already in a break
         loop, it enters a subsidiary breakloop.
         To exit a break loop, click the Exit Break Loop button or execute the
         ExitBreakLoop function.

         DV
         DV(view)
         Displays a view and its children in the Inspector window.
         view                    The view object that you want to display.
         The DV function always returns nil.

[p. 23-105]
A quick way to display the contents of a view is to use the Debug function.
To display the view made from a template named helloBase, for example,
you would enter this text:

DV(Debug("helloBase"));
If a view is visible on the screen, DV produces a display of the view contents
in the Inspector window and, if the application was built with Compile for
Debugging in effect, flashes the view on the Newton screen. If the view is not
visible, DV returns nil.
You can also specify one of three special symbols for the view argument:
■   The 'viewFrontMost symbol returns the frontmost view on the screen
    that has the vApplication flag set in its viewFlags slot
■   The 'viewFrontMostApp symbol returns the frontmost view on the
    screen that has the vApplication flag set in its viewFlags slot, but not
    including floating views (those with vFloating set in their viewFlags
    slot)
■   The 'viewFrontKey symbol returns the view on the screen that
    currently accepts keystrokes

GC
GC()
Forces a garbage collection in the NewtonScript frames heap, a reserved area
of system memory from which the system allocates space for all
NewtonScript objects.
The GC function frees all allocated objects that are no longer referenced. The
Newton system software automatically performs a garbage collection when
memory is needed. You can call GC to ensure that unallocated space is
consolidated before you call the Stats or TrueSize functions.
The GC function always returns nil.

[p. 23-106]
ExitBreakLoop
ExitBreakLoop()
Exits a break loop.
When an Inspector connection is open, the Newton enters a break loop if
■   it executes the BreakLoop function or
■   an exception occurs while BreakOnThrows is non-nil.
If one of these conditions arises when the Newton is already in a break loop,
it enters a subsidiary break loop. Execution of the ExitBreakLoop function
exits only the current-level break loop. Program execution resumes when
you exit the first-level break loop.
The ExitBreakLoop function always returns nil.

StackTrace
StackTrace()
Prints a stack trace in the Inspector window.
The StackTrace function always returns nil.

Stats
Stats()
Returns the amount of free memory in the NewtonScript heap and displays
the amount of free memory and the size of the largest area of free memory.
The Stats function returns the amount of free memory in bytes. You can call
GC first to ensure that any space occupied by unreferenced objects has been
reclaimed.

[p. 23-107]
StrHexDump
StrHexDump(object, spaceInterval)
Returns a hexadecimal string representing the value of the object.
object                  The binary object you want to examine.
spaceInterval           An integer specifying where to put spaces in the
                        hexadecimal string output. To put spaces after every
                        four bytes, for example, specify 4. For no spaces at all,
                        specify 0.
You can use StrHexDump to examine the contents of a binary object.

Note
This function can return an extremely large string object,
depending on the length of the binary object you specify.
Use it carefully. ◆

TrueSize
TrueSize(object, filter)
Measures the total RAM requirements of an object by adding together its size
and the sizes of all objects it points to. The total does not include read-only
objects, such as objects in ROM or in the package.
object                  A reference to the object to be measured.
                        If you pass a value of nil, TrueSize looks at the root
                        frame, the global variables, and the undo-buffer frame.
                        You use this option when looking for references to an
                        object, as described in the description of the filter
                        parameter.
filter                  A filter that controls what data is collected and
                        displayed.
                        nil           Displays the summary of objects by type
                                      and the frame in which the data was
                                      collected.

[p. 23-108]
'all      Displays the summary and a list of all
                                  objects measured, sorted by the size of the
                                  objects exclusive of the objects they point
                                  to.
                        'allKids Displays the summary and a list of all
                                  objects measured, sorted by the size of the
                                  objects inclusive of the objects they point
                                  to.
                        classSymbol
                                  Displays the summary and all objects of
                                  the specified class.
                        reference Displays the summary and all paths
                                  within the specified object that point to
                                  the specified reference.
                                  To look for the reference throughout most
                                  of memory, pass a value of nil for the
                                  object parameter.
The TrueSize function summarizes the number and kinds of objects
measured and collects specific data about some or all of them.

ViewAutopsy
ViewAutopsy(functionSpec)
Provides two ways to examine how views are drawn. Supply a value of nil
to turn on and off the outlining of views, in which the boundary of each view
is marked by a gray line. Supply an integer to specify a pause (in ticks) after
each view is drawn.
functionSpec            A value that specifies which drawing option you’re
                        manipulating:
                        nil          Toggles view outlining.
                                     This option affects both the Newton
                                     screen and printed output. Use it for
                                     debugging justification and view-layering
                                     problems.

[p. 23-109]
integer      Forces a pause for the specified number of
                                             ticks after each view is drawn.
                                             This option allows you to examine the
                                             drawing of views, so you can eliminate
                                             unnecessary redrawing.
                                             A value of 0 turns off the delay option
                                             with no effect on outlining.

Miscellaneous Functions
        These functions send messages or execute functions.

        AddMemoryItem
        AddMemoryItem(memSymbol, value)
        Adds a memorized value that can be any string you want to pass as the
        second parameter to this function. Unlike AddMemoryItemUnique
        (page 23-110), this function does not test for uniqueness.
        memSymbol               An identifier symbol that names the memorized value
                                that can be retrieved later with GetMemoryItems
                                (page 23-119). Use a symbol that has your developer
                                signature appended to ensure that the symbol is unique
                                to the system.
        value                   The string to add to the memorized items.
        For example, if you call

        AddMemoryItem('|widget:MYSIG|, "Frazzle Wrench") ;
        you can later call

        GetMemoryItems('|widget:MYSIG|) ;
        to get

        [{item:"Frazzle Wrench"}]

[p. 23-110]
This function returns an array of memory items that have been added under
that memSymbol.

AddMemoryItemUnique
AddMemoryItemUnique(memorySlot, value, testFunc)
Adds a memorized value that can be any object you want to pass as the
second parameter to this function. For example, when used with a picker, the
second parameter is usually an object from the picker.
memSymbol                An identifier symbol that names the memorized value
                        to retrieve later with GetMemoryItems. You must use a
                        symbol that has your developer signature appended to
                        ensure that the symbol is unique to the system. See
                        AddMemoryItem (page 23-109) for an example.
value                   The object to add to the memorized items.
testFunc                A function object that must accept two parameters,
                        which are two memorized values. The system calls this
                        function object and compares the memorized values
                        returning non-nil if the values are equivalent and nil
                        otherwise.
                        If you pass nil for the testFunc parameter, this function
                        behaves like AddMemoryItem; that is, the item is added
                        even if it’s not unique.

BackLight
BackLight(state)
Turns the backlight on or off. The return value is unspecified.
state                   A Boolean value. If nil, the backlight is turned off; if
                        non-nil, the backlight is turned on.

Note
Use the Gestalt function to determine if the Newton has
backlighting hardware before using this function. ◆

[p. 23-111]
BackLightStatus
BackLightStatus()
Returns nil if the backlight is off and non-nil if the backlight is on.

Note
Use the Gestalt function to determine if the Newton has
backlighting hardware before using this function. ◆

BinEqual
BinEqual(a, b)
Compares two binary objects’ data as raw bytes. Returns non-nil if they are
identical.
a                       A binary object.
b                       A binary object.

BinaryMunger
BinaryMunger( dst, dstStart, dstCount, src, srcStart, srcCount )
Replaces bytes in dst using bytes from src and returns dst after munging is
complete. This function is destructive to dst.
dst                     A value to change.
dstStart                The starting position in dst.
dstCount                The number of bytes to replace in dst. You can specify
                        nil for dstCount to go to the end of dst.
src                     A value. Can be nil to simply delete the contents of dst.
srcStart                The starting position in the source binary from which to
                        begin taking elements to place into the destination
                        binary.
srcCount                The number of bytes to use from the source binary. You
                        can specify nil to go to the end of the source binary.
Bytes are numbered counting from zero.

[p. 23-112]
Chr
Chr(integer)
Converts a decimal integer to its Unicode character equivalent.
integer                 An integer.
Here is an example:

chr(65)
$A

Compile
Compile(string)
Compiles an expression sequence and returns a function that evaluates it.
string                  The expression to compile.
Here are two examples; in the first example, x is a local variable:

compile("x:= {a:self.b, b:1234}")
#440F711 <CodeBlock, 0 args #440F711>
f:=compile("2+2")
f();
#440F712 4

Note
All characters used in NewtonScript code must be 7-bit
ASCII. While this usually is no problem, it may create
problems with Compile in certain situations. Suppose you
tried this call:

Compile ("blah, blah, blah,               \u0F0F\u")
The Unicode character is not a 7-bit character; it is 16 bits.
Therefore, you get an error. (The \u switch turns on Unicode
character mode.) You should do this instead:
Compile ("blah, blah, blah,               \\u0F0F\\u")

[p. 23-113]
The backslash escape character preceding the \u prevents
Unicode mode from being turned on for the compile. (The
\u is read simply as the string "\u" instead of the Unicode
switch.)
Note, also, that

compile("func()...")
returns a function that constructs the function. The
environment is captured when the function constructor is
executed:

f := compile("func()b");
x := {a:f, b:0};
g:=x:a();
#440F713 <CodeBlock, 0 args #440F711>

Executing the function construction captures the message
environment with x as receiver.
g();
#440F714 0

Now it can find b. ◆

Gestalt
Gestalt(selector)
Returns information about the Newton System depending on the value of
the selector parameter.
selector                A constant that specifies the type of information that is
                        returned on the system. kGestalt_SystemInfo and
                        kGestalt_Backlight are the only constants
                        currently supported.

[p. 23-114]
The kGestalt_Backlight constant can be passed to
 Gestalt to determine if the unit supports backlighting.
 Gestalt will return either
 – nil, indicating the unit does not have backlight
 hardware.
  – a one element array where the value of the element
 (nil/ non-nil) indicates if backlight hardware is
 present.
 The following code correctly tests if a unit has a
 backlight:

local result:=Gestalt(kGestalt_Backlight);
   if result and result[0] then
  // unit has backlighting
   else
  // unit does not have backlighting

 kGestalt_SystemInfo, which has a value of
 0x1000003, returns a frame with the following slots:
 manufacturer
               A decimal integer indicating the
               manufacturer of the Newton Device.
 machineType
               A decimal integer indicating the
               hardware type this ROM was built for.
 ROMStage
               A decimal integer indicating the language
               (English, German, French) and the stage
               of the ROM (alpha, beta, final).
 ROMVersion
               A decimal integer indicating the major
               and minor ROM version numbers. The
               major number is in front of the decimal
               place; the minor number follows.

[p. 23-115]
Note
The Machinetype, ROMStage and ROMVersion
slots provide internal configuration information
and should not be relied on. ◆
screenWidth
               An integer representing the width of the
               screen in pixels. The width takes into
               account the current screen orientation.
               For example, on the MessagePad 120,
               because the screen width is 240 and the
               screen height is 320, in portrait orientation
               Gestalt returns a width of 240. If the
               screen is rotated, Gestalt returns a
               width of 320.
screenHeight
               An integer representing the height of the
               screen in pixels.
screenResolutionx
               An integer representing the number of
               horizontal pixels per inch. For screens
               with square pixels,
               screenResolutionx equals
               screenResolutiony. On the
               MessagePad 120, for example, both
               screenResolutionx and
               screenResolutiony equal 85.
screenResolutiony
               An integer representing the number of
               vertical pixels per inch.
screenDepth
               The bit depth of the LCD screen. For the
               MessagePad 120, the LCD supports a
               monochrome screen depth of 1.
patchVersion
               Returns 0 on an unpatched Newton and
               nonzero on a patched Newton.

[p. 23-116]
ROMVersionString
                                  The user-visible string that identifies the
                                  version of the installed ROM and the
                                  installed patch, if any.
                                  The first part of the string is a
                                  “functionality level” indicating whether
                                  the ROM has 1.x or 2.x functionality. All
                                  pre-2.x units, except the original
                                  MessagePads, have “1.3” as their
                                  functionality level. 2.x and later units
                                  have “2.0.”
                                  The second part of the string is a six-digit
                                  number in parentheses that is an encoded
                                  representation of ROM and Update
                                  information.
Here is an example of code to use to decode the value of the ROMVersion
slot in the returned frame:

global VersionDecode(ROMVersion)
begin
        local minor := BAND(ROMVersion, 0xFFFF);
        local major := BAND(ROMVersion>>16, 0xFFFF);
        [ Floor(StringToNumber(BAND(major>>12, 0xF)
                                 & BAND(major>>8, 0xF)
                                 & BAND(major>>4, 0xF)
                                 & BAND(major, 0xF))),
        Floor(StringToNumber(BAND(minor>>12, 0xF)
                                 & BAND(minor>>8, 0xF)
                                 & BAND(minor>>4, 0xF)
                                 & BAND(minor, 0xF)))];
end;
VersionDecode(Gestalt(0x1000003).ROMVersion);

[p. 23-117]
Here is another example of code to test if your Newton is running 2.0. It
returns non-nil if the major version is 2:

global VersionTwo() BAND((Gestalt(0x1000003).ROMVersion)
   >>16, 0xFFFF) = 0x0002;

IMPORTANT
Do not assume that if the Newton is running version 2.0 or
later that a particular feature exists. You still need to test the
Newton to make sure the feature exists. ▲

GetAppName
GetAppName(appSymbol)
Retrieves a user-visible application name for another application.
GetAppName returns a string that is the name of the application.
appSymbol               A symbol identifying the application whose name you
                        want.
This function looks in several places to find a string that is the application
name. Here is how it searches:
1. First, GetAppName checks in the application base view for a slot named
   appName, and if found, returns the string found therein.
2. Next, the function looks in the application base view for a title slot, and
   if found, returns the string found therein.
3. Then, the function returns the string used for the application name below
   its icon in the Extras Drawer.
4. If none of the above attempts succeeds in finding a name, the appSymbol is
   converted to a string and returned.

[p. 23-118]
GetAppParams
GetAppParams( )
Returns a frame containing information about the screen size and other
system configuration items. The frame returned contains these slots:
appAreaTop     The y coordinate of the top-left corner of the screen.
appAreaLeft    The x coordinate of the top-left corner of the screen.
appAreaWidth   The width of the screen in pixels.
appAreaHeight The height of the screen in pixels.
buttonBarPosition
               A symbol ('top, 'left, 'bottom, or 'right) indicating
               where the button bar is. This is useful if you want to
               locate your application flush against the button bar.
               (The button bar contains the Newton application/
               scroller icons.)
In order to make your applications compatible with future Newton systems,
you must compute the size and location of your application based on the
values in this frame.
This frame may be expanded to include additional slots as other system
parameters become relevant on future Newton systems.

GetAppPrefs
GetAppPrefs(appSymbol, defaultFrame)
Retrieves the preferences for an application from the system soup.
appSymbol               A symbol identifying the application whose preferences
                        you want.
defaultFrame            The default frame to use for the application preferences.
This function returns a system soup entry that is the application preferences
entry.
The appSymbol is stored in the tag slot of the entry. If no entry exists for the
specified appSymbol, a new entry is created, filled in with the contents of the
defaultFrame, entered into the system soup, and the entry is returned. If

[p. 23-119]
defaultFrame does not have a tag slot, the appSymbol is turned into a string
          and entered into the tag slot. The tag slot must contain the symbol name of
          the appSymbol; otherwise the function will not work.

          GetMemoryItems
          GetMemoryItems(memSymbol)
          Returns an array of the memory items, suitable for use in a picker, that have
          been added under memSymbol.
           memSymbol              A symbol used in your memory slot.
           For example:

self.currentMem := GetMemoryItems('|wiggys:Wiggy:PIEDTS|) ;
   if currentMem AND Length(currentMem) > 0 then
   :PopupMenu(currentMem, nil);

          GetMemorySlot
          GetMemorySlot(memorySlot, op)
           Removes the storage used for the memorized items. You should call this
           function from the DeletionScript function for your application.
           memorySlot             A symbol that identifies a group of memorized items.
           op                     The symbol, 'remove.
           For example:

           GetMemorySlot('|wiggys:Wiggy:PIEDTS|, 'remove);

          Note
          Other values of op and the return value for this function are
          undefined and subject to change. ◆

[p. 23-120]
GetPrinterName
GetPrinterName(printerFrame) //platform file function
Retrieves the name of the printer, given a printer frame object.
IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:
call kGetPrinterNameFunc with (printerFrame);
 ▲

printerFrame            A printer frame object. The only valid way to obtain a
                        printer frame object is to retrieve it from the system user
                        configuration variables with the GetUserConfig
                        function. Do not try to construct the slots of this frame
                        yourself because different types of printer drivers
                        require different slots.
This function returns a string representing the name of the printer associated
with printerFrame.
Here is an example of some code that retrieves the name of the current
printer:

printerFrame := GetUserConfig('currentPrinter);
thePrinterName := call kGetPrinterNameFunc with
(printerFrame);

MakePhone
MakePhone (phoneFrame)
Takes a phone frame and creates a phone string with the different parts
encoded. These phone strings are used in Names and in the rest of the
system. To display one of these real phone strings, call MakeDisplayPhone.
phoneFrame              A frame with optional slots: areacode, phone,
                        extension.

[p. 23-121]
For example, if you call

ParsePhone(MakePhone({areacode: "617", phone:
   "965-4322"}))
you get

back {areacode: "617", phone: "965-4322"}

MakeDisplayPhone
MakeDisplayPhone(phoneStr)
Takes a phone string or phone frame (a frame with slots areaCode, phone,
and extension), and formats it using the current phoneFormat to return
another string that is suitable for displaying to the user. The current
phoneFormat can be accessed by GetUserConfig('phoneFormat) and is
a formatting string. For example, ^0/^1x^2, displays your phone number
as 408/555-1212x111. The default is to display numbers as
408/555-1212x111.
phoneStr                A phone string or phone frame (a frame with slots
                        areacode, phone, and extension).

MungePhone
rootView:MungePhone(inNum, country)
Finds the correct dialing sequence to use in your current location. It is a
method of the root view which builds from inNum, a dialing string based on
current user-configuration settings. The returned string prefixes inNum with
an international access code, country code, and area code as appropriate.
inNum                   The phone number to convert. It should generally be of
                        the form <area-code> <phone-number>. For example:
                        415 555 1212 —a phone number in San Francisco, USA
                        81 555 1212— phone number in London, UK

[p. 23-122]
country                 A string that is the name of the country in which to dial
                        inNum. For example:
                        "USA" for "415 555 1212"
                        "UK" for "81 555 1212"
                        Note that the country must be one from the
                        ROM_countries frame, discussed below.
                        If you give nil instead of a string, MungePhone
                        assumes that the call is within the country specified in
                        the Country setting in the user’s personal preferences.
If the user stores a calling card number with inNum in the calling options in
the Names application, the calling card number is appended to the phone
dialing string.
 ROM_countries is a frame with a slot for each country for which Newton
can convert phone numbers. Each slot is a frame, though the only slot you
care about is the name slot.
You can get an array of the names of all known countries as follows:

local countryNames := foreach item in ROM_countries
                                 collect item.name ;

CallOptionsSlip is the system slip for getting and setting the user call
options. This includes the current area code, dialing prefix, long distance
access code, and user calling card numbers.
MungePhone automatically checks these user configuration items, so they
will be figured into the return string.

ParsePhone
ParsePhone(phoneStr)
Takes a phone string and parses it into a frame with the slots 'areacode,
'phone, and 'extension. The slots may be nil if there’s no corresponding
string. You should call ParsePhone if you want to get the component parts

[p. 23-123]
of the phone number. (If you just want to display the phone number, call
MakeDisplayPhone instead.)
phoneStr                Phone string to parse into a frame.

PowerOff
PowerOff( reason )
Causes the Newton device to power off. Before powering off, the system calls
each function registered with the RegPowerOff global function.
reason                  The reason for the power off operation, as indicated by
                        one of the following symbols:
                        'user          Used if the user chooses to power off the
                                       device through some user interface
                                       element.
                        'idle          Used if the Newton has been idle for a
                                       period of time.
                        'because       Used when the power-off occurs for any
                                       other reason

Ord
Ord (char)
Converts a character to its Unicode decimal integer equivalent.
char                    A character.
Here is an example:

ord($A)
65

RegEmailSystem
RegEmailSystem(classSymbol, name, internet) // platform file
function
Registers a new type of e-mail system.

[p. 23-124]
IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:
call kRegEmailSystemFunc with (classSymbol,
name, internet);
 ▲

classSymbol             A symbol identifying the class of the e-mail system. This
                        symbol must be a subclass of '|string.email| and
                        should include your registered signature. For example:
                        '|string.email.prolocommsMailSystem|.
name                    A string that is the name of the e-mail system. This
                        name shows up in pickers listing e-mail systems
                        throughout the system (in routing slips, the In/Out Box,
                        and the Names application), so it should be short.
internet                Either a string or a function object that converts an
                        e-mail address from this system into an Internet
                        address. If you specify a string, it is appended to the
                        e-mail address to make an Internet address. For
                        example, you might specify “@bobsmail.com”.
                        If you specify a function object, it is used to convert an
                        e-mail address on this system to an Internet address.
                        The function is passed one parameter, a string holding
                        an e-mail address. It should return another string, the
                        Internet address for that e-mail address. For example,
                        for CompuServe, commas in the address are changed to
                        periods and “@compuserve.com” is appended.
The transport method NormalizeAddress uses the information registered
by the internet parameter to create Internet e-mail addresses from
system-specific addresses.
Note that none of the arguments to this function is copied into memory by
EnsureInternal, so take care to ensure that the application that registers
the e-mail service can be removed without causing errors.

[p. 23-125]
To unregister an e-mail system registered by RegEmailSystem, use the
function UnRegEmailSystem.

RegPagerType
RegPagerType(classSymbol, name) // platform file function
Registers a new pager type.
IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:
call kRegPagerTypeFunc with (classSymbol, name);
 ▲

classSymbol             A symbol identifying the class of the pager type. This
                        symbol must be a subclass of '|string.pager| and
                        should include your registered signature. For
                        example: '|string.pager.prolocomm:SIG|.
pagerText               A string that is the name of the pager system; for
                        example, “ProLo’s Paging System.” This name shows
                        up in the pickers listing pager types throughout the
                        system, so it should be short.
Note that none of the arguments to this function is copied into memory by
EnsureInternal, so take care to ensure that the application that registers
the pager types can be removed without causing errors.
To unregister a pager type registered by RegPagerType, use the function
UnRegPagerType.

RegPhoneType
RegPhoneType(classSymbol, name, char) // platform file
function
Registers a new phone type.

[p. 23-126]
IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:
call kRegPhoneTypeFunc with (classSymbol, name,
char);
 ▲

classSymbol             A symbol identifying the class of the phone type. This
                        symbol must be a subclass of '|string.phone|, and
                        should include your registered signature. For example:
                        '|string.phone.prololine:SIG|.
name                    A string that is the name of the phone type. This name
                        shows up in the pickers listing phone types throughout
                        the system, so it should be short.
char                    A single character that the application will use to
                        display with the phone number in overview or card
                        views. An example of a valid character is $C.
Note that none of the arguments to this function is copied into memory by
EnsureInternal, so take care to ensure that the application that registers
the phone types can be removed without causing errors.
To unregister a phone type registered by RegPhoneType, use the function
UnRegPhoneType.

ShowManual
ShowManual()
Opens the system-supplied help browser; this has the same effect as tapping
“How Do I” in the Assist Drawer.

[p. 23-127]
Sleep
Sleep(ticks)
Puts the Newton to sleep (suspends processing) for the number of ticks given.
ticks                   An integer giving the number of ticks to sleep. A tick is
                        one-sixtieth of a second.
For example:

for i:= 5 to 1 by -1 do
begin
   SetValue(infoView, 'text,
                   "Will restart in " & i & " seconds!");
   RefreshViews();
   Sleep(60);
end;

If you leave out the RefreshViews call, the view is not updated until after
the last iteration, because calling sleep postpones the view event handling.
Notice that the screen is not updated during sleep, even if there is a
pending update.

IMPORTANT
Do not use the Sleep function to put the Newton to sleep
for very long. The Sleep function suspends the Application
task, in which all NewtonScript code runs, so the user can do
nothing else during a sleep. Occasionally, particularly
during communications, you may need to sleep for several
seconds, even half a minute, but, in general, sleeping for
more than a fraction of a second is too much. If you need a
longer delay, consider AddDeferredCall (or a related
function) or a ViewIdleScript method as alternatives.
Those methods return control to the main event loop. ▲

[p. 23-128]
SysBeep
rootView:SysBeep()
Plays the system beep sound. This message must be sent to the root view. For
example:

:SysBeep();

UnRegEmailSystem
UnRegEmailSystem(classSymbol) // platform file function
Unregisters an e-mail system registered by RegEmailSystem.
IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:
call kUnRegEmailSystemFunc with (classSymbol);
 ▲

classSymbol             A symbol identifying the class of the e-mail system to
                        unregister. This is the same symbol you passed to
                        RegEmailSystem to register the system.
Note that this function can’t be used to unregister e-mail systems that are
built-in.

UnRegPagerType
UnRegPagerType(classSymbol) // platform file function
Removes the registration of a pager class added with RegPagerType.

[p. 23-129]
IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:
call kUnRegPagerTypeFunc with (classSymbol);
 ▲

classSymbol             A symbol identifying the class of the pager type. This
                        symbol must be a subclass of '|string.pager| and
                        should include your registered signature. For
                        example: '|string.pager.prolocomm:PIEDTS|.
Note that this function can’t be used to unregister pager types that are
built-in.

UnRegPhoneType
UnRegPhoneType(classSymbol) // platform file function
Unregisters a phone type added with RegPhoneType.
IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:
call kUnRegPhoneTypeFunc with (classSymbol);
 ▲

classSymbol             A symbol identifying the class of the phone type. This
                        symbol must be a subclass of '|string.phone|, and
                        should include your registered signature. For example:
                        '|string.phone.prololine:SIG|.
