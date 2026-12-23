# NewtonScript Programming Language, Chapter 6: Built-In Functions

> Source: The NewtonScript Programming Language (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 6-1]
NewtonScript supports a number of built-in functions. The following
groups of functions are included here:
■ Object system
■ String
■ Bitwise
■ Array and sorted array
■ Math
■ Floating point math
■ Control of floating point math
■ Financial
■ Exception Handling
■ Message sending
■ Data extraction
■ Data stuffing
■ Getting and Setting Global Variables and Functions
■ Miscellaneous

[p. 6-2]
Note
The inspector examples used throughout this document
often include a number after a pound sign; for example,
#4945. This information can be ignored as it is an internal
pointer to data in the system. ◆
Compatibility 6
This section describes the changes made to the built-in functions for Newton
System Software 2.0.
New Functions 6
The following new functions have been added for this release.
New Object System Functions 6
The following new object system functions have been added.
GetFunctionArgCount
IsCharacter
IsFunction
IsInteger
IsNumber
IsReadOnly (existed in 1.0 but now documented)
IsReal
IsString
IsSubclass (existed in 1.0 but now documented)
IsSymbol
MakeBinary
SetVariable
SymbolCompareLex

[p. 6-3]
New String Functions 6
The following new string functions have been added.
CharPos
StrExactCompare
StrTokenize
StyledStrTruncate
New Array Functions 6
The following new array functions have been added.
ArrayInsert
InsertionSort
LFetch
LSearch
NewWeakArray
StableSort
New Sorted Array Functions 6
The following new functions have been added that operate on sorted arrays.
These functions are based on binary search algorithms, hence the “B” prefix
to the function names.
BDelete
BDifference
BFetch
BFetchRight
BFind
BFindRight
BInsert
BInsertRight
BIntersect
BMerge
BSearchLeft
BSearchRight

[p. 6-4]
New Message Sending Functions 6
The following new utility functions for sending immediate messages have
been added.
PerformIfDefined
ProtoPerform
ProtoPerformIfDefined
New Data Stuffing Functions 6
The following functions have been added to stuff data.
StuffCString
StuffPString
New Functions to Get and Set Globals 6
The following new functions that get, set, and check for the existence of
global variables and functions have been added.
GetGlobalFn
GetGlobalVar
GlobalFnExists
GlobalVarExists
DefGlobalFn
DefGlobalVar
UnDefGlobalFn
UnDefGlobalVar
New Miscellaneous Functions 6
The following function has been added.
BinEqual

[p. 6-5]
Obsolete Functions 6
Some built-in functions previously documented in the NewtonScript
Programming Language are obsolete, but are still supported for compatibility
with older applications. Do not use the following utility functions, as they
may not be supported in future system software versions:
ArrayPos (use LSearch instead)
StrTruncate (use StyledStrTruncate instead)
Object System Functions 6
The functions described in this section operate on NewtonScript objects. They
perform operations such as removing slots, cloning frames, and so forth.
ClassOf 6
ClassOf(object)
Returns the class of an object.
object The object whose class to return.
The return value is a symbol. Some of the common object classes are: 'int,
'char, 'boolean, 'string, 'array, 'frame, 'function, and 'symbol.
Note that this is not necessarily the same as the primitive class of an object.
For binary, array, and frame objects, the class can be set differently from the
primitive class.
Frames or arrays without an explicitly assigned class are of the primitive
class 'frame or 'array, respectively. If a frame has a class slot, the value
of the class slot will be returned. Here are some examples:
f:={multiply:func(x,y) x*y};
classof(f);
#1294 Frame

[p. 6-6]
f:={multiply:func(x,y) x*y, class:'Arithmetic};
classof(f);
#1294 Arithmetic
s:="India Joze";
classof(s);
#1237 String
See also “PrimClassOf” on page 6-13.
Clone 6
Clone(object)
Makes and returns a “shallow” copy of an object; that is, references within
the object are copied, but the data pointed to by the references is not.
object The object to copy.
Here is an example:
SeaFrame := {Ocean: "Pacific", Size: "large" , Color: "blue"};
seaFrameCopy := clone(seaFrame);
seaFrameCopy.Deep := true;
seaFrame
#441896D {Ocean: "Pacific", size: "large", Color: "blue"}
seaFrameCopy
#4418B0D {Ocean: "Pacific", size: "large", Color: "blue",
Deep: TRUE}
DeepClone 6
DeepClone(object)
Makes and returns a “deep” copy of an object; that is, all of the data
referenced within the object is copied, including that referenced by magic
pointers (pointers to ROM objects).
object The object to copy.

[p. 6-7]
It is not guaranteed that every part of the data structure is in RAM. (Certain
information, such as the symbols naming frame slots, may be shared with
the original object.)
Contrast this function with Clone that only makes a “shallow” copy, and the
EnsureInternal function that ensures that the object exists entirely in
internal RAM.
GetFunctionArgCount 6
GetFunctionArgCount(function)
Returns the number of arguments expected by a function.
function The function whose number of arguments you want
to get.
GetSlot 6
GetSlot(frame, slotSymbol)
Returns the value of a slot in a frame. Only the frame specified is searched.
frame A reference to the frame in which to look for the slot.
slotSymbol A symbol naming the slot whose value you want to get.
If the slot doesn’t exist, this function returns nil.
Unlike GetVariable, GetSlot searches for a slot only in the indicated
frame. Inheritance is not used to find the slot.
The use of the NewtonScript dot operator is similar to the GetSlot function
in that it also returns the value of a frame slot. For example, the expression
frame.slot returns the value of the specified slot. However, when using
the dot operator, if the slot is not found in the specified frame, proto frames
are also searched for the slot (but not parent frames).

[p. 6-8]
GetVariable 6
GetVariable(frame, slotSymbol)
Returns the value of a slot in a frame. If the slot is not found, nil is returned.
frame A reference to the frame in which to begin the search for
the slot.
slotSymbol A symbol naming the slot whose value you want to get.
This function begins its search for the slot in the specified frame and makes
use of the full proto and parent inheritance.
HasSlot 6
HasSlot(frame, slotSymbol)
Returns non-nil if the slot exists in the frame, otherwise, returns nil.
Inheritance is not used to find the slot.
frame The name of the frame in which to look for the slot.
slotSymbol A symbol naming the slot whose value you want to get.
This function begins its search for the slot in the specified frame and makes
use of the full proto and parent inheritance.
HasVariable 6
HasVariable(frame, slotSymbol)
Returns non-nil if the slot exists in the frame, otherwise, returns nil. This
function searches proto and parent frames of the specified frame if the slot is
not found there.
frame The name of the frame in which to begin the search for
the slot.
slotSymbol A symbol naming the slot whose existence you want to
check. You must use a single quote before the slot name
because it is a symbol.

[p. 6-9]
Intern 6
Intern( string )
Creates and returns a symbol whose name is given as the string parameter
string. If a symbol with that name already exists, the preexisting symbol
is returned.
string The name of the symbol.
IsArray 6
IsArray(obj)
Returns non-nil if obj is an array.
obj The object to test.
IsBinary 6
IsBinary(obj)
Returns non-nil if obj is a binary object.
obj The object to test.
IsCharacter 6
IsCharacter(obj)
Returns non-nil if obj is a character, and returns nil otherwise.
obj The object to test.
IsFrame 6
IsFrame(obj)
Returns non-nil if obj is a frame.
obj The object to test.

[p. 6-10]
IsFunction 6
IsFunction(obj)
Returns non-nil if obj is a function, and returns nil otherwise.
obj The object to test.
IsImmediate 6
IsImmediate(obj)
Returns non-nil if obj is an immediate.
obj The object to test.
IsInstance 6
IsInstance(obj, class)
Returns non-nil if obj’s class symbol the same as class or a subclass of class.
obj The object to test.
class A class symbol.
Note that this is equivalent to:
IsSubclass(ClassOf(obj), class)
IsInteger 6
IsInteger(obj)
Returns non-nil if obj is an integer, and returns nil otherwise.
obj The object to test.
IsNumber 6
IsNumber(obj)
Returns non-nil if obj is a number (integer or real), and returns nil
otherwise.
obj The object to test.

[p. 6-11]
IsReadOnly 6
IsReadOnly(obj)
Returns non-nil if obj is read-only, and returns nil otherwise. You can use
IsReadOnly to determine if an array, frame, or binary object is writable.
obj An array, frame, or binary object to test. (Immediate
objects such as integers are never read-only.)
Here is an example:
if IsReadOnly(viewBounds) then
viewBounds := Clone(viewBounds);
This function should not be used to determine the location of an object, that
is, whether it is in the heap, in ROM, or in protected memory. The
NewtonScript language could permit read-only objects in the NS heap, or
writable objects that exist in other locations.
IsReal 6
IsReal(obj)
Returns non-nil if obj is a real number, and returns nil otherwise.
obj The object to test.
IsString 6
IsString(obj)
Returns non-nil if obj is a string, and returns nil otherwise.
obj The object to test.
IsSubclass 6
IsSubclass(sub, super)
Checks if a class is a subclass of another class.
sub A class symbol you want to test.
super A class symbol.

[p. 6-12]
This function returns non-nil if sub is a subclass of super, or is the same as
super. Returns nil if sub is not a subclass of super. See also the related
function IsInstance on page 6-10.
IsSymbol 6
IsSymbol(obj)
Returns non-nil if obj is a symbol, and returns nil otherwise.
obj The object to test.
MakeBinary 6
MakeBinary(length, class)
Allocates a new binary object of the specified length and class.
length The size of the binary object in bytes.
class A symbol specifying the class
Map 6
Map(obj, function)
Applies a function to the slot name and value of each element of an array
or frame.
obj An array or frame.
function Returns nil. A function to apply to the elements or
slots in obj. The function is passed two parameters: slot
and value. The slot parameter contains an integer array
index if obj is an array, or it contains a symbol naming a
slot, if obj is a frame. The value parameter contains the
value of the array or frame slot referenced by the slot
parameter.
This is equivalent to:
foreach slot,value in obj do call function with (slot,value)

[p. 6-13]
PrimClassOf 6
PrimClassOf(obj)
Returns the primitive class of an object.
obj The object whose primitive class to return.
Returns a symbol identifying the primitive data structure type of the object,
one of: 'immediate, 'binary, 'array, or 'frame.
See also “ClassOf” on page 6-5.
RemoveSlot 6
RemoveSlot(obj, slot)
Removes a slot from a frame or array.
obj The name of the frame or array from which to remove
the slot.
slot A symbol naming the frame slot you want to remove, or
the index of the array slot to remove. Note that no
inheritance look-up is used to find this slot in obj.
This function returns the modified frame or array. If slot is not found, nothing
is done and the unmodified frame or array is returned. Note that the system
throws an exception if obj is read-only.
ReplaceObject 6
ReplaceObject(originalObject, targetObject)
Causes all references to an object to be redirected to another object.
originalObject The original object.
targetObject The object to which you want to redirect references
to originalObject.
This function always returns nil.
Note that you cannot specify immediate objects as parameters to
this function.

[p. 6-14]
Here is an example:
x:={name:"Star"};
y:={name:"Moon"};
replaceobject(x,y);
x;
#469E69 {name: "Moon"}
y;
#46A1E9 {name: "Moon"}
SetClass 6
SetClass(obj, classSymbol)
Sets the class of an object.
obj The object whose class to set.
classSymbol A symbol naming the class to give to the object.
This function returns the object whose class was set.
You can set the class of the following kinds of objects: frames, arrays, and
binary objects. Note that you cannot set the class of an immediate object.
When setting the class of a frame, if a class slot doesn't exist, one is created
in the frame. For example:
x:={name: "Star"};
setclass(x, 'someClass);
#46ACC9 {name: "Star",
 class: someClass}

[p. 6-15]
SetVariable 6
SetVariable(frame, slotSymbol, value)
Sets the value of a slot in a frame. The value is returned.
frame A reference to the frame in which to begin the search for
the slot.
slotSymbol A symbol naming the slot whose value you want to set.
If the slot is not found, it is created in frame.
value The new value of the slot.
This function begins its search for the slot in the specified frame and makes
use of the full proto and parent inheritance.
Note that if the slot is found in the proto chain, it is not set there, but is
created and set in frame, or in its parent chain, following the usual inheritance
rules as they apply to setting a value.
SymbolCompareLex 6
SymbolCompareLex(symbol1, symbol2)
Compares symbols lexically. This function returns a negative number if
symbol symbol1 is less than symbol symbol2. Returns zero if the two symbols
are equal. Returns a positive number if symbol1 is greater than symbol2. Case
is not significant (that is, 'Hello and 'hello are equal).
symbol1 A symbol.
symbol2 A symbol.
TotalClone 6
TotalClone(obj)
Makes and returns a “deep” copy of an object; that is, all of the data
referenced within the object is copied.
obj The object to copy.
This function is similar to DeepClone, except that this function guarantees
that the object returned exists entirely in internal RAM. Also, unlike

[p. 6-16]
DeepClone, TotalClone does not follow magic pointers, so that objects
referenced through magic pointers are not copied.
String Functions 6
These functions operate on and manipulate strings.
BeginsWith 6
BeginsWith( string, substr )
Returns non-nil if string begins with substr, or returns nil otherwise. This
function is case and diacritical-mark insensitive. An empty substr matches
any string.
string The string to test.
substr A string.
Capitalize 6
Capitalize( string )
Capitalizes the first character in string and returns the result. string
is modified.
string The string to modify.
CapitalizeWords 6
CapitalizeWords( string )
Capitalizes the first character of each word in string and returns the result.
string is modified.
string The string to modify.

[p. 6-17]
CharPos 6
CharPos(str, char, startpos)
Returns the position of the next occurrence of character in the specified
string, starting from the startPos (or nil if it’s not found).
str The specified string.
char The specified character in the string.
startpos The starting position of the character to return.
Downcase 6
Downcase( string )
Changes each character in string to lowercase and returns the result. string
is modified.
string The string to modify.
EndsWith 6
EndsWith( string, substr )
Returns non-nil if string ends with substr, or returns nil otherwise. This
function is case and diacritical-mark insensitive. An empty substr matches
any string.
string The string to test.
substr A string.
IsAlphaNumeric 6
IsAlphaNumeric(char)
Returns non-nil if char is a number or a letter; otherwise, this function
returns nil.
char A character to test.

[p. 6-18]
IsWhiteSpace 6
IsWhiteSpace(char)
Returns non-nil if char is a space ($\20), tab ($\09), linefeed ($\0A), or
carriage return ($\0D) character; otherwise, this function returns nil.
char A character.
SPrintObject 6
SPrintObject( obj )
Returns a string of the object passed in. Numbers, strings, characters, and
symbols are converted to their natural string representation. For frames,
arrays, and Booleans, this function returns an empty string.
To convert a Boolean into a string, you must check for non-nil or nil and
return the appropriate string.
Note
This function changes the number format depending on the
current locale setting. Real numbers may be formatted
unexpectedly. ◆
StrCompare 6
StrCompare( a, b )
Returns a negative number if string a is less than string b. Returns zero if
string a and b are equal. Returns a positive number if string a is greater than
string b. Case is not significant (that is, “Hello” and “hello” are equal).
a A string.
b A string.
Note that this is a content comparison of the two strings, not a pointer
comparison.
Use StrExactCompare to do a case-sensitive comparison of strings.

[p. 6-19]
StrConcat 6
StrConcat( a, b )
Concatenates string b onto string a and returns the result as a new string.
a A string.
b A string.
StrEqual 6
StrEqual( a, b )
Returns non-nil if the two strings, a and b, are equal.
a A string.
b A string.
Case is not significant. Note that this is a content comparison of the two
strings, not a pointer comparison.
Use StrExactCompare to do a case-sensitive comparison of strings.
StrExactCompare 6
StrExactCompare( a, b )
Returns a negative number if string a is less than string b. Returns zero if
string a and b are equal. Returns a positive number if string a is greater than
string b. Case and diacritical marks are significant (that is, “Hello” and
“hello” are not equal).
a A string.
b A string.
Note that this is a content comparison of the two strings, not a pointer
comparison.
Use StrCompare or StrEqual to do a case-insensitive comparison
of strings.

[p. 6-20]
StrLen 6
StrLen( string )
Returns the number of characters in a string, excluding the null terminator (if
one exists).
string A string.
StrMunger 6
StrMunger( dstString, dstStart, dstCount, srcString, srcStart, srcCount )
Replaces characters in dstString using characters from srcString and returns
the destination string after munging is complete. This function is destructive
to dstString.
dstString The destination string. The string must be writable, you
can’t specify a string literal, or an exception will be
thrown. You’ll have to use Clone (page 6-6) or a similar
function to make a writable copy from a string literal.
dstStart The starting position within dstString.
dstCount The number of characters to be replaced in dstString.
You can specify nil for dstCount to go to the end of
the string.
srcString A string. This can be nil to simply delete the characters.
srcStart The starting position in srcString from which to begin
taking characters to place into dstString.
srcCount The number of characters to use from srcString. You can
specify nil to go to the end of srcString.
Here is an example:
StrMunger("abcdef", 2, 3, "ZYXWV", 0, nil)
"abZYXWVf"
StrMunger can also be used to concatenate large strings; for example:
StrMunger(str1, StrLen(str1)+1, nil, str2, 0, nil);

[p. 6-21]
StrPos 6
StrPos( string, substr, start )
Returns the position of substr in string, or nil if substr is not found. The
search begins at character position start. (The first character position in a
string is zero.) This function is not case sensitive.
string A string.
substr A string.
start An integer.
Here is an example:
StrPos("abcdef", "Bcd", 0)
1
StrTokenize 6
StrTokenize(str, delimiters)
Breaks up a string into chunks for you as defined by the delimiters argument.
Each time you call the closure (passing it no arguments) you will get back the
next token, until there are no more tokens and it returns nil.
str A string to be broken up into tokens
delimiters Either a character or string (list of characters) that are
the delimiters separating the pieces of the string.
For example, to break up a sentence into space separated words you do
something like the following:
fn := StrTokenize("the quick green fox", $ );
#441BE8D <function, 0 arg(s) #441BE8D>
 while x := call fn with () do Print(x);
"the"
"quick"
"green"
"fox"
#2 NIL

[p. 6-22]
StyledStrTruncate 6
StyledStrTruncate(string, length, font)
Truncates a string to the indicated length, in pixels. (Of course, the length
does not include the null terminator.) Returns the truncated string.
string A string.
length An integer specifying the length, in pixels, at which to
truncate the string.
font A font specification, which is used to determine how
many characters of the string will fit in the specified
length. For details on specifying a font, refer to the
section “Specifying a Font” in the chapter “Text Input
and Display,”of the Newton Programmer’s Guide.
This function adds an ellipsis (...) to the end of the truncated string.
SubStr 6
SubStr( string, start, count )
Returns a new string containing count characters from string, starting at
position start. Character positions begin with zero for the first character.
string A string.
start An integer.
count An integer.
TrimString 6
TrimString( string )
Removes any white space (spaces, tabs, and new line characters) from the
beginning and end of string and returns the result. string is modified.
string A string.

[p. 6-23]
Upcase 6
Upcase( string )
Capitalizes each character in string and returns the result. string is modified.
string A string.
Bitwise Functions 6
These functions perform logical operations on bits.
Band, Bor, Bxor, and Bnot 6
Band(a, b)
Bor(a, b)
Bxor(a, b)
Bnot(a)
These bitwise functions each return an integer result of their operation on
one or two integer parameters. They perform bitwise AND, OR, XOR, and
NOT, respectively.
a An integer.
b An integer.
Array Functions 6
These functions operate on and manipulate arrays.

[p. 6-24]
AddArraySlot 6
AddArraySlot (array, value)
Appends a new element onto an array.
array An array.
value A value to be added as new element in the array.
For example:
myArray := [123, 456]
#1634 myArray
addArraySlot (myArray, "I want chopstix")
#12 "I want chopstix"
myArray
#1634 [123, 456, "I want chopstix"]
Array 6
Array( size, initialValue )
Returns a new array with size number of elements that each contain
initialValue.
size An integer.
initialValue A value.
ArrayInsert 6
ArrayInsert(array, element, position)
Inserts an element into an array and returns the modified array.
array The array to be modified.
element The element to be inserted into the array.
position The index where the new element is to be inserted.
Specify zero to insert the element at the beginning of the
array. Specify the result of Length(array) to insert the
element at the end of the array.

[p. 6-25]
The length of the array is increased by one.
ArrayMunger 6
ArrayMunger( dstArray, dstStart, dstCount, srcArray, srcStart,
srcCount )
Replaces elements in dstArray using elements from srcArray and returns the
destination array after munging is complete. This function is destructive
to dstArray.
dstArray The destination array.
dstStart The starting element in the destination array.
dstCount The number of elements to be replaced in dstArray. You
can specify nil for dstCount to go to the end of the array.
srcArray An array. You can specify nil for srcArray to delete the
elements.
srcStart The starting position in the source array from which to
begin taking elements to place into the destination array.
srcCount The number of elements to use from the source array.
You can specify nil to go to the end of the source array.
Here is an example:
ArrayMunger([10,20,30,40,50], 2, 3, [55,66,77,88,99], 0, nil)
[10, 20, 55, 66, 77, 88, 99]
Using ArrayMunger is the most efficient way to join two arrays.
To put B at the front of A:
ArrayMunger(A, 0, 0, B, 0, nil)
To put B at the end of A:
ArrayMunger(A, Length(A), 0, B, 0, nil)

[p. 6-26]
You can also do this with SetUnion (page 6-34), which has the additional
property that it eliminates duplicates, but ArrayMunger is much faster if
you don’t need that property.
ArrayRemoveCount 6
ArrayRemoveCount( array, startIndex, count )
Removes one or more elements from an array.
array The array from which to remove elements.This
parameter is modified by this function.
startIndex An integer that is the index of the first element to
remove.
count An integer specifying the number of elements to remove.
Any elements following those removed are shifted left so that no empty
elements remain.
InsertionSort 6
InsertionSort(array, test, key)
Sorts an array, preserving the original relative ordering of equivalent
elements.
array The array to modify by sorting.
test Indicates how the array is to be sorted. See the
description of the test parameter on page 6-36.
key Defines the key within each array element. Specify
nil, a path expression, or a function that takes one
parameter. See the description of the key parameter
on page 6-37.
This sort performs very well on arrays that are nearly sorted already and on
very small arrays. This sort is an O(n2 ) sort. To sort larger arrays, use Sort
or StableSort.

[p. 6-27]
Length 6
Length (array)
Returns the number of elements in an array, the number of slots in a frame,
or the size, in bytes, of a binary object.
array An array or frame or binary object.
For example:
myArray := [123, 456, "I want chopstix"]
length (myArray)
#12 3
Note that arrays are indexed from 0, but length returns a count of the
number of characters. Therefore, the last element of this example is element 2.
Note
If you pass a string to this function, you will get the number
of bytes that a string occupies. To get the length of strings,
use StrLen instead. ◆
LFetch 6
LFetch(array, item, start, test, key)
Linearly searches an array for the specified element and returns the element,
or nil if it is not found or if start is equal to or greater than the length of the
array.
array The array in which to search.
item The key value for which to search.
start The array index at which to begin searching.

[p. 6-28]
test Indicates how to compare key values to test for a match.
Specify one of the following symbols for test:
'|=| If the objects being compared are
immediates and reals, their values are
compared for equivalency. For reference
objects, their identity is compared.
'|str=| For string objects, the contents of the
strings are compared for equivalency.
Alternatively, for nonstandard sorting situations, you
can specify a function object that compares two key
values and returns a Boolean or integer value indicating
whether or not they are equivalent. This function will be
called to test for matches. The function is passed two
parameters, A and B, where A is the item parameter
passed to LFetch and B is the array element being
tested.
The function must return a non-nil value (or zero) if
the items are equivalent, or nil (or a non-zero integer)
if the items are not equivalent.
Note that specifying a function object for test results
in much slower performance than using one of the
predefined symbols.
key Defines the key within each array element. Specify
nil, a path expression, or a function that takes one
parameter. See the description of the key parameter
on page 6-37.
This function works just like LSearch, except that LSearch returns the
index of the found item.
If you know that the array you are working with is sorted, you can use the
function BFetch to search for an element. This function, based on binary
search algorithms, is much faster on large arrays than LFetch or LSearch,
though it can be used only on sorted arrays.

[p. 6-29]
LSearch 6
LSearch(array, item, start, test, key)
Linearly searches an array for the specified element and returns the index of
the element, or nil if it is not found or if start is equal to or greater than the
length of the array.
array The array in which to search.
item The key value for which to search.
start The array index at which to begin searching.
test Indicates how to compare key values to test for a match.
Specify one of the following symbols for test:
'|=| If the objects being compared are
immediates and reals, their values are
compared for equivalency. For reference
objects, their identity is compared.
'|str=| For string objects, the contents of the
strings are compared for equivalency.
Alternatively, for non-standard sorting situations, you
can specify a function object that compares two key
values and returns a Boolean or integer value indicating
whether or not they are equivalent. This function will be
called to test for matches. The function is passed two
parameters, A and B, where A is the item parameter
passed to LSearch and B is the array element being
tested. The function must return a non-nil value (or
zero) if the items are equivalent, or nil (or a non-zero
integer) if the items are not equivalent. Note that
specifying a function object for test results in much
slower performance than using one of the predefined
symbols.
key Defines the key within each array element. Specify
nil, a path expression, or a function that takes one
parameter. See the description of the key parameter
on page 6-37.

[p. 6-30]
This function works just like LFetch, except that LFetch returns the found
item instead of its index.
If you know that the array you are working with is sorted, you can use the
function BFind to search for an element. This function, based on binary
search algorithms, is much faster than LSearch, though it can be used only
on sorted arrays.
NewWeakArray 6
NewWeakArray(length)
Returns a new weak array with length number of elements, which are
initialized to nil.
length An integer specifying the size of the array to create.
A weak array is an array that does not prevent the objects it refers to from
being garbage-collected. That is, if the only references to an object are from
weak arrays, the object is destroyed during the next garbage collection cycle.
When that happens, the references in the weak arrays are replaced with nil.
The purpose of weak arrays is to cache objects without preventing them from
being garbage collected. For example, if you wanted to keep an array of all
objects in existence of a certain type, you could add each object to an array as
it’s created. If you use a regular array, those objects will never be
garbage-collected, because there will always be references to them in your
array, and the system will eventually run out of memory. However, if you
use a weak array, its references don’t affect garbage collection, so the objects
will be garbage-collected normally, freeing memory when it is needed.

[p. 6-31]
SetAdd 6
SetAdd (array,value,uniqueOnly)
Appends an element to the specified array and returns the modified array, or
nil if the element was not added.
array The array to which SetAdd appends the element
in value.
value The element to append to the array specified by array.
uniqueOnly Whether only unique elements are to be added to the
array; if the value of this parameter is non-nil, SetAdd
appends value to the array only if it is not already
present in the array. If the element specified by the value
parameter is already present in the array, SetAdd
returns nil and does not append the element. If
uniqueOnly is nil, the item is appended to the array
without checking whether it is unique.
Note
The type of comparison used in this function is
pointer comparison, not content comparison. ◆
SetContains 6
SetContains( array, item )
array An array.
item An item that may be in the array.
Searches each element of an array to determine if item is equal to one of the
array elements. If a match is found, this function returns the array index of
the matching array element. If item is not found in the array, nil is returned.
Note
The type of comparison used in this function is
pointer comparison, not content comparison. ◆

[p. 6-32]
SetDifference 6
SetDifference( array1, array2 )
Returns an array that contains all of the elements in array1 that do not exist
in array2.
array1 An array.
array2 An array.
If array1 is nil, nil is returned.
Note
The type of comparison used in this function is
pointer comparison, not content comparison. ◆
SetLength 6
SetLength (array, length)
Sets the length of an array.
array An array.
length An integer.
This function is useful for increasing or decreasing the size of an array. If you
increase the size of the array, new elements are filled with a nil value.
For example:
myArray := [123, 456, "I want chopstix"]
#1634 myArray
setLength (myArray, 4)
#1634 [123, 456, "I want chopstix", NIL]
myArray [3] := 789
#3156 789
myArray
#1634 [123, 456, "I want chopstix", 789]

[p. 6-33]
SetOverlaps 6
SetOverlaps( array1, array2 )
Compares each element in array1 to each element in array2, and returns the
index of the first element in array1 that is equal to an element in array2. If no
equivalent elements are found, nil is returned.
array1 An array.
array2 An array.
Note
The type of comparison used in this function is
pointer comparison, not content comparison. ◆
SetRemove 6
SetRemove (array, value)
SetRemove removes the specified element from the specified array and
returns the modified array. The length of the array is shifted left by one and
all of the elements after the deleted element are shifted by one to the next
lowest numbered array position. If the item is not found in the array, this
function returns nil.
array The array from which SetRemove removes the
specified element.
value The element to remove from the array specified by array.
Note
The type of comparison used in this function is
identity comparison, not pointer comparison. ◆

[p. 6-34]
SetUnion 6
SetUnion( array1, array2, uniqueFlag )
Returns an array that contains all of the elements in array1 and all of the
elements in array2.
array1 An array.
array2 An array.
uniqueFlag If any non-nil value, SetUnion will not include any
duplicate items in the array it returns. If uniqueFlag is
nil, all elements from both arrays are included, even if
there are duplicates.
If both of the arrays are nil, an empty array is returned.
SetUnion can eliminate duplicates. If you do not need that property, you
can combine two arrays more efficiently using ArrayMunger (page 6-25).
Note
The type of comparison used in this function is
identity comparison, not pointer comparison. ◆
Sort 6
Sort( array, test, key )
Sorts an array and returns it after it is sorted. The sort is destructive; that is,
the array you give it is modified. The sort also is not stable; that is, elements
with equal keys won’t necessarily have the same relative order after the sort.
array An array.
test Defines the sort order. It can be a function object that
takes two parameters A and B and returns a positive
integer if A sorts after B, returns zero if A sorts
equivalently to B, and returns a negative integer if A
sorts before B.

[p. 6-35]
For much greater speed, specify one of the following
symbols for test:
'|<| Sort in ascending numerical order
'|>| Sort in descending numerical order
'|str<| Sort in ascending string order
'|str>| Sort in descending string order
key Defines the sort key within each array element. Specify
nil to use the array elements directly as they are. You
can specify a path expression, in which case the array
elements are assumed to be frames or arrays and the
path is applied to each element to find the sort key. Or,
you can specify a function that takes one parameter and
returns the key.
This example sorts myArray in ascending numerical order according to the
timestamp slot of the entries:
Sort(myArray, '|<|, 'timestamp)
This example sorts myArray in descending string order according to the first
and last names concatenated together:
Sort(myArray, '|str>|, func (e) e.first && e.last)
StableSort 6
StableSort(array, test, key)
Sorts an array, preserving the original relative ordering of equivalent
elements.
array The array to modify by sorting.
test Indicates how the array is to be sorted. See the
description of the test parameter on page 6-36.
key Defines the key within each array element. Specify
nil, a path expression, or a function that takes one
parameter. See the description of the key parameter
on page 6-37.

[p. 6-36]
This sort requires working memory, so may not be suitable for extremely
large arrays or in low memory conditions.
Sorted Array Functions 6
This section describes new functions that operate on sorted arrays. These
functions are based on binary search algorithms, hence the “B” prefix to the
function names.
IMPORTANT
The arrays you pass to these functions must be ordered,
otherwise the results are undefined. To sort an array,
you can use the functions Sort, InsertionSort, or
StableSort. ▲
These sorted array functions each use test and key parameters to allow them
to be adapted to different data structures. Typically, these functions search,
or iterate over several items in an array. As each element in an array is
examined, the key argument is used to extract a value, called the key, from
the element. Then that key is treated as specified by the test argument.
Here’s an explanation of these parameters:
test Indicates the sort order of the array. Specify one of the
following symbols for test, to indicate how the array
is sorted:
'|<| Sorted in ascending numerical order
'|>| Sorted in descending numerical order
'|str<| Sorted in ascending string order
'|str>| Sorted in descending string order
'|sym<| Sorted in ascending symbol order, based
on lexical comparison of symbol name
'|sym>| Sorted in descending symbol order, based
on lexical comparison of symbol name

[p. 6-37]
Alternatively, for non-standard sorting situations, you
can specify a function object that compares two key
values and returns an integer that indicates how they
are sorted relative to each other. This function will be
called by any of the sorted array functions to determine
sorting relationships between elements. The function is
passed two parameters, A and B, and must return a
positive integer if A sorts after B, must return zero if A
sorts equivalently to B, and a must return a negative
integer if A sorts before B. Note that specifying a
function object for test results in much slower
performance than using one of the predefined symbols.
key Defines the key within each array element. Specify nil
to use the array elements directly as they are. You can
specify a path expression, in which case the array
elements are assumed to be frames or arrays and the
path is applied to each element to find the key. You can
also specify a function that takes one parameter (the
element) and returns the key.
BDelete 6
BDelete(array, item, test, key, count)
Deletes elements from an ordered array.
This function returns the number of elements deleted.
array The array to be modified.
item The key value for which to search. Elements with this
key are deleted.
test Indicates the sort order of the array. See the description
of the test parameter on page 6-36.
key Defines the key within each array element. Specify
nil, a path expression, or a function that takes one
parameter. See the description of the key parameter
on page 6-37.

[p. 6-38]
count The maximum number of elements to delete. Specify
nil to indicate that all matching elements are to
be deleted.
BDifference 6
BDifference(array1, array2, test, key)
Returns a new sorted array containing those elements from array1 that do not
have equivalent elements in array2.
array1 The first array. This array is not modified.
array2 The second array. This array is not modified.
test Indicates the sort order of the array. See the description
of the test parameter on page 6-36.
key Defines the key within each array element. Specify
nil, a path expression, or a function that takes one
parameter. See the description of the key parameter
on page 6-37.
BFetch 6
BFetch(array, item, test, key)
Uses a binary search to find an element in a sorted array. The leftmost found
element is returned, or nil is returned if none are found.
array The array to be searched.
item The key value for which to search.
test Indicates the sort order of the array. See the description
of the test parameter on page 6-36.
key Defines the key within each array element. Specify
nil, a path expression, or a function that takes one
parameter. See the description of the key parameter
on page 6-37.
This function works just like BFind, except that BFind returns the index of
the found item.

[p. 6-39]
BFetchRight 6
BFetchRight(array, item, test, key)
Uses a binary search to find an element in a sorted array. The rightmost
found element is returned, or nil is returned if none are found.
array The array to be searched.
item The key value for which to search.
test Indicates the sort order of the array. See the description
of the test parameter on page 6-36.
key Defines the key within each array element. Specify
nil, a path expression, or a function that takes one
parameter. See the description of the key parameter
on page 6-37.
This function works just like BFindRight, except that BFindRight returns
the index of the found item.
BFind 6
BFind(array, item, test, key)
Uses a binary search to find an element in a sorted array. The index of the
leftmost found element is returned, or nil is returned if none are found.
array The array to be searched.
item The key value for which to search.
test Indicates the sort order of the array. See the description
of the test parameter on page 6-36.
key Defines the key within each array element. Specify
nil, a path expression, or a function that takes one
parameter. See the description of the key parameter
on page 6-37.
This function works just like BFetch, except that BFetch returns the found
item instead of its index.

[p. 6-40]
BFindRight 6
BFindRight(array, item, test, key)
Uses a binary search to find an element in a sorted array. The index of the
rightmost found element is returned, or nil is returned if none are found.
array The array to be searched.
item The key value for which to search.
test Indicates the sort order of the array. See the description
of the test parameter on page 6-36.
key Defines the key within each array element. Specify
nil, a path expression, or a function that takes one
parameter. See the description of the key parameter
on page 6-37.
This function works just like BFetchRight, except that BFetchRight
returns the found item instead of its index.
BInsert 6
BInsert(array, element, test, key, uniqueOnly)
Inserts an element into the proper position in a sorted array. In the case of
equivalent elements, the element is inserted to the left of its equivalent.
array The array to be modified.
element The new element to be inserted. Note that the key
parameter is used to extract its key value.
test Indicates the sort order of the array. See the description
of the test parameter on page 6-36.
key Defines the key within each array element. Specify
nil, a path expression, or a function that takes one
parameter. See the description of the key parameter
on page 6-37.

[p. 6-41]
uniqueOnly Specify non-nil to indicate that the element is not to be
inserted if the array already contains an element with an
equivalent key value. Specify 'returnElt to indicate
the same thing, and also that this function should return
an array element. It returns either the element that was
inserted, or if a matching element is found in the array,
that element is returned. This is useful when you want
to reuse existing objects in order to conserve space or
ensure pointer equality.
Specify nil to indicate that the element is to be inserted
even if the array already contains an element with an
equivalent key. In this case, the new element is inserted
to the left of the existing equivalent elements.
This function has three possible return values, as follows:
■ It can return nil, signaling that the element was not inserted.
■ It can return an integer, which is the index at which the element was
inserted.
■ It can return an array element—either the element that was inserted (if it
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
equality works. It also allows the duplicate string to be garbage collected,
provided there are no remaining references to it.

[p. 6-42]
BInsertRight 6
BInsertRight(array, element, test, key, uniqueOnly)
Inserts an element into the proper position in a sorted array. In the case of
equivalent elements, the element is inserted to the right of its equivalent.
The index at which it was inserted is returned, or nil is returned if it was
not inserted.
array The array to be modified.
element The new element to be inserted. Note that the key
parameter is used to extract its key value.
test Indicates the sort order of the array. See the description
of the test parameter on page 6-36.
key Defines the key within each array element. Specify
nil, a path expression, or a function that takes one
parameter. See the description of the key parameter
on page 6-37.
uniqueOnly A Boolean value. Specify a non-nil value to indicate
that the element is not to be inserted if the array already
contains an element with an equivalent key value.
Specify nil to indicate that the element is to be inserted
even if the array already contains an element with an
equivalent key. In the later case, the new element is
inserted to the right of the existing equivalent elements.
BIntersect 6
BIntersect(array1, array2, test, key, uniqueOnly)
Returns a new sorted array consisting of the equivalent elements from the
two specified arrays.
array1 The first array. This array is not modified.
array2 The second array. This array is not modified.
test Indicates the sort order of the array. See the description
of the test parameter on page 6-36.

[p. 6-43]
key Defines the key within each array element. Specify
nil, a path expression, or a function that takes one
parameter. See the description of the key parameter
on page 6-37.
uniqueOnly A Boolean value. Specify a non-nil value to indicate
that elements with duplicate key values are not allowed
in the resulting array. Note that this works only if array1
and array2 are both free of equivalent elements.
Specify nil to indicate that elements with duplicate key
values are allowed in the resulting array. Note that this
guarantees that the resulting array has at least two
equivalent elements for every intersecting value, since
intersection finds equivalent elements.
If equivalent elements are found in the resulting array,
they are ordered as follows: equivalent elements from
the same source array retain their original ordering, and
equivalent elements from array1 come before those
in array2.
BMerge 6
BMerge(array1, array2, test, key, uniqueOnly)
Merges two ordered arrays into one new ordered array, which is returned.
array1 The first array. This array is not modified.
array2 The second array. This array is not modified.
test Indicates the sort order of the array. See the description
of the test parameter on page 6-36.
key Defines the key within each array element. Specify
nil, a path expression, or a function that takes one
parameter. See the description of the key parameter
on page 6-37.

[p. 6-44]
uniqueOnly A Boolean value. Specify a non-nil value to indicate
that elements with duplicate key values are not allowed
in the resulting array. Note that this works only if array1
and array2 are both free of equivalent elements.
Specify nil to indicate that elements with duplicate key
values are allowed in the resulting array.
If equivalent elements are found in the resulting array,
they are ordered as follows: equivalent elements from
the same source array retain their original ordering,
and equivalent elements from array1 come before those
in array2.
BSearchLeft 6
BSearchLeft(array, item, test, key)
Uses binary search to find an element in a sorted array. The index of the
smallest and leftmost element that is greater than or equal to item is returned.
The value Length(array) is returned if item is larger than all elements.
array The array to be searched.
item The key value for which to search.
test Indicates the sort order of the array. See the description
of the test parameter on page 6-36.
key Defines the key within each array element. Specify
nil, a path expression, or a function that takes one
parameter. See the description of the key parameter
on page 6-37.
Here is an example of how this function might be used:
// Extract all elements between "F" and "Na"
array := ["Ag","C","F","Fe","Hg","K","N","Na","Ni","Pu","Zn"];
pos1 := Min(Length(array)-1,BSearchLeft(array,"F",'|str<|,nil));
pos2 := Max(0,BSearchRight(array,"Na",'|str<|,nil));
ArrayMunger([],0,nil,array, pos1, pos2-pos1+1);

[p. 6-45]
BSearchRight 6
BSearchRight(array, item, test, key)
Uses binary search to find an element in a sorted array. The index of the
largest and rightmost element that is less than or equal to item is returned.
The value -1 is returned if all elements are larger than item.
array The array to be searched.
item The key value for which to search.
test Indicates the sort order of the array. See the description
of the test parameter on page 6-36.
key Defines the key within each array element. Specify
nil, a path expression, or a function that takes one
parameter. See the description of the key parameter
on page 6-37.
For an example of how this function might be used, see BSearchLeft.
Integer Math Functions 6
These math functions operate on or return integers. (Some of the floating
point functions can also operate on integers.)
Abs 6
Abs(x)
Returns the absolute value of an integer or real number.
x An integer or real number.

[p. 6-46]
Ceiling 6
Ceiling(x)
Returns the smallest integer not less than the specified real number. (Rounds
up the real number to an integer.)
x A real number.
Floor 6
Floor(x)
Returns the largest integer not greater than the specified real number.
(Rounds down the real number to an integer.)
x A real number.
Max 6
Max( a, b )
Returns the maximum value of the two integers a and b.
a An integer.
b An integer.
Min 6
Min( a, b )
Returns the minimum value of the two integers a and b.
a An integer.
b An integer.

[p. 6-47]
Random 6
Random (low, high)
Returns a random integer in the range between the two integers low and
high. The range is inclusive of the numbers low and high.
low An integer.
high An integer.
For example:
random (0, 100)
#120 72
Real 6
Real(x)
Converts the specified integer to a real number.
x An integer.
SetRandomSeed 6
SetRandomSeed (seedNumber)
Seeds the random number generator with the number you specify.
seedNumber An integer.
When seeded with the same number, the random number generator
(Random function) will return the same sequence of random numbers each
time you reseed it. Do not use 0 to seed the generator as it will return 0
instead of a random number.
Note
There is only one random number generator on the Newton,
so calls by other functions may interfere with your function
getting a consistent sequence of values. ◆

[p. 6-48]
Floating Point Math Functions 6
NewtonScript provides the floating point math functions documented in
this section.
The NewtonScript floating point number system is based on standards 754
and 854 adopted by the Institute of Electrical and Electronics Engineers
(IEEE). For more details on IEEE-standard arithmetic than are given here,
refer to the PowerPC Numerics volume of Inside Macintosh or to the Apple
Numerics Manual, Second Edition. These books describe SANE, the standard
Apple numeric environment. The NewtonScript environment supports many
features of SANE.
NewtonScript floating point numbers (also called real numbers) correspond
to the double format of the IEEE standards. The number system supports
representations for the following values:
■ Normal numbers—numbers with approximately 16 decimal digits of
precision, ranging from down to .
■ Subnormal numbers—numbers ranging from down to
, whose precision diminishes from approximately 16 decimal
digits down to less than one digit.
■ Signed zeros—the values +0 and -0, which compare equal, but whose
behavior differs when, for example, divided into nonzero values.
■ Signed infinities—the values +INF and -INF, which represent results too
large to represent or the result of dividing a nonzero numerator by a zero
denominator.
■ Not-a-Number symbols, or NaNs—values used to represent missing or
uninitialized data, or the results of operations, such as , which have
no meaning in the real number system.
In some application areas, you may find it useful to think of signed zeros and
infinities in terms of mathematical limits. For example, although +0 and -0
compare equal, it may be the case for a function f that ,
1.8 308×10 2.2 -308×10
2.2 -308×10
4.9 -324
×10
-3
fx() x → 0-lim fx() x → 0+≠ lim

[p. 6-49]
and you may find it useful to exploit that fact. Similarly, you may find it
useful to interpret g(+INF) as .
The functions in this section follow the model of the arithmetic operations set
forth in the IEEE standards, namely, they produce results that are exact when
the results are exactly representable in the number system, and otherwise
they deliver the nearest (or nearly so) representable number to the mathematically correct result. The IEEE standards specify that one or more
exceptions be raised when the result of an operation is different from the
mathematical result, or when the result is not defined in the real number
system. The possible exceptions are
■ Inexact—the result is rounded or otherwise altered from the mathematical result.
■ Underflow—the nonzero result is too tiny to represent except as zero or a
subnormal number, and is rounded to less precision than a normal number.
■ Overflow—the result is too huge to represent as a normal number.
■ Divide by Zero—the quotient of a nonzero value divided by zero
produces +INF or -INF, according to the arguments’ signs.
■ Invalid—the result is not mathematically defined, as is the case with 0/0.
See “Managing the Floating Point Environment” on page 6-65 for further
discussion of the handling of floating point exceptions.
One feature of the IEEE standards and SANE is the choice of rounding
direction for results not exactly representable. In NewtonScript systems,
rounding is always to the nearest representable number (with ties going to
the value whose least significant bit is zero). The IEEE standards also specify
rounding to the nearest value toward 0, toward +INF, or toward -INF. But
the standards are written as though rounding direction is determined by a
state variable in the floating point environment (see “Managing the Floating
Point Environment”), while on the ARM family of processors used by
NewtonScript systems, rounding direction is determined on an instructionby-instruction basis.
gy()
y → ∞
lim

[p. 6-50]
Acos 6
Acos(x)
Returns the inverse cosine in radians of x. Acos raises invalid for x < -1 or
x > 1. It raises inexact for all values except 1. Acos returns values between
zero and π.
x An integer or real number.
Acosh 6
Acosh(x)
Returns the inverse hyperbolic cosine of x. Acosh raises invalid for x < 1.
It raises inexact for all values except 1. Acosh(+INF) returns +INF, but
Acosh never overflows. Its value at the largest finite real number is
approximately 710.
x An integer or real number.
Asin 6
Asin(x)
Returns the inverse sine in radians of x. Asin raises invalid for x < -1 or
x > 1. It raises inexact for all values except zero and raises underflow for all
finite x near zero. Asin returns values between –π/2 and π/2.
x An integer or real number.
Asinh 6
Asinh(x)
Returns the inverse hyperbolic sine of x. Asinh raises inexact for all values
except zero. Asinh(-INF) returns -INF and Asinh(+INF) returns +INF.
Asinh raises underflow for x near zero.
x An integer or real number.

[p. 6-51]
Atan 6
Atan(x)
Returns the inverse tangent in radians of x. It raises inexact for all values
except zero. Atan(-INF) returns –π/2 and Atan(+INF) returns π/2. Atan
returns values between –π/2 and π/2. It raises inexact for all nonzero x.
x An integer or real number.
Atan2 6
Atan2(x,y)
Returns the inverse tangent in radians of x/y. Atan2 uses the algebraic signs
of x and y to determine the quadrant of the result. It returns values between
–π and π. Its special cases are those of Atan.
x An integer or real number.
y An integer or real number.
Atanh 6
Atanh(x)
Returns the inverse hyperbolic of x. Atanh raises invalid for x < -1 or x > 1.
It raises inexact for all valid arguments except zero and raises underflow
near zero.and raises underflow for all finite x near zero. Atanh(-1.0)
returns -INF and Atan(+1.0)returns +INF.
x An integer or real number.
CopySign 6
CopySign(x,y)
Returns the value with the magnitude of x and sign of y.
x An integer or real number.
y An integer or real number.

[p. 6-52]
Note
The order of the parameters for CopySign matches the
recommendation of the IEEE 754 floating point standard,
which is opposite from the SANE copysign function. ◆
Cos 6
Cos(x)
Returns the cosine of the radian value x. Cos raises inexact for all finite
arguments except zero. It is periodic with period 2π. Cos raises invalid when
x is infinite.
x An integer or real number.
Cosh 6
Cosh(x)
Returns the hyperbolic cosine of x. Cosh raises inexact for all finite
arguments except zero. Cosh(-INF) and Cosh(+INF) return +INF. Cosh
raises overflow for finite values of large magnitude.
x An integer or real number.
Erf 6
Erf(x)
Returns , the error function of x. Erf raises inexact for all
arguments except zero. It raises underflow for arguments near zero.
Erf(-INF) returns -1 and Erf(+INF) returns 1.
x An integer or real number.
Mathematically, the sum of Erf(x) and Erfc(x) should be 1, though the
relationship may not hold when roundoff or underflow affect the results
significantly.
erf() x 2
π
------- e t
2 – dt
0
x
∫ =

[p. 6-53]
Erfc 6
Erfc(x)
Returns , the complementary error function of x. Erfc raises
inexact for all arguments except zero. Erfc(-INF) returns 2 and
Erfc(+INF) returns +0.
x An integer or real number.
Exp 6
Exp(x)
Returns ex, the exponential of the x. Exp is inexact for all nonzero finite
arguments. Exp(-INF) returns +0 and Exp(+INF) returns +INF. Exp raises
overflow for large, positive, finite x, and raises underflow for negative, finite
x of large magnitude.
x An integer or real number.
Expm1 6
Expm1(x)
Returns ex – 1, one less than the exponential of x. Expm1 avoids loss of
accuracy when x is nearly zero, and the difference is nearly zero. Expm1 is
inexact for all nonzero finite arguments. Expm1(-INF) returns -1 and
Expm1(+INF) returns +INF. Expm1 raises overflow for large, positive, finite
x, and raises underflow for x near zero.
x An integer or real number.
Fabs 6
Fabs(x)
Returns the absolute value of x. It never raises an exception.
x An integer or real number.
erfc() x 2
π
------- e t
2 – dt x
∞
∫ =

[p. 6-54]
FDim 6
FDim(x,y)
Returns the positive difference between its parameters:
If x > y, FDim returns x – y
n Otherwise, if x <= y, FDim returns +0
n Otherwise, if x is a NaN, FDim returns x.
n Otherwise (y is a NaN), FDim returns y.
x An integer or real number.
y An integer or real number.
FMax 6
FMax(x,y)
Returns the maximum of its two parameters. NaN parameters are treated as
missing data:
■ If one parameter is a NaN and the other is a number, then the number
is returned.
■ Otherwise, if both are NaNs, then the first parameter is returned.
(This corresponds to the max function in FORTRAN.)
x An integer or real number.
y An integer or real number.
FMin 6
FMin(x,y)
Returns the minimum of its two parameters. NaN parameters are treated as
missing data:
■ If one parameter is a NaN and the other is a number, then the number
is returned.
■ Otherwise, if both are NaNs, then the first parameter is returned.
(This corresponds to the min function in FORTRAN.)

[p. 6-55]
x An integer or real number.
y An integer or real number.
Fmod 6
Fmod(x,y)
Returns the remainder when x is divided by y to produce a truncated
integral quotient. That is, Fmod returns the value x - y*Trunc(x/y).
x An integer or real number.
y An integer or real number.
Gamma 6
Gamma(x)
Returns Γ(x), the gamma function applied to x. Gamma raises inexact for all
non-integral x. It raises invalid for non-positive integral arguments z.
Gamma(p) returns (p-1)! for positive, integral p, with 0! defined to be 1.
Gamma(+INF) returns +INF. Gamma can raise overflow.
x An integer or real number.
Hypot 6
Hypot(x,y)
Returns the square root of the sum of the squares of x and y, avoiding the
hazards of overflow and underflow when the arguments are large or tiny in
magnitude but the result is within range.
x An integer or real number.
y An integer or real number.
IsFinite 6
IsFinite(x)
Returns true if x is finite; returns nil if x is infinite.
x An integer or real number.

[p. 6-56]
IsNaN 6
IsNaN(x)
Returns true if x is a NaN; returns nil if x is a number.
x An integer or real number.
Note
Saying that x “is a NaN” and “is not a number” are not the
same thing. A NaN is a non-numerical value in a numerical
format; on the other hand, a string such as "foo" is not a
number because it is not a numerical object. ◆
IsNormal 6
IsNormal(x)
Returns true if x is a normal number; returns nil if x is zero, subnormal,
infinite, or a NaN.
x An integer or real number.
LessEqualOrGreater 6
LessEqualOrGreater(x, y)
Returns true if neither x nor y is a NaN, and therefore the two arguments
are ordered; otherwise, returns nil.
x An integer or real number.
y An integer or real number.
LessOrGreater 6
LessOrGreater(x, y)
Returns true if either x < y or x > y; otherwise, returns nil.
x An integer or real number.
y An integer or real number.

[p. 6-57]
LGamma 6
LGamma(x)
Returns the natural logarithm of Γ(x), the gamma function applied to x.
LGamma raises inexact for all positive x. It raises invalid for negative or zero
x. LGamma(+INF) returns +INF.
x An integer or real number.
Log 6
Log(x)
Returns the natural logarithm of x. Log raises inexact for positive, finite
arguments except 1. Log(0.0) returns -INF and raises divide by zero.
Log(+INF) returns +INF. Log raises invalid for x < 0.
x An integer or real number.
Logb 6
Logb(x)
Returns the integral value k such that 1 ≤ |x|*2–k < 2, when x is finite and
nonzero. Logb(0.0) returns -INF and raises divide by zero. Logb(-INF)
and Logb(+INF) return +INF.
Log1p 6
Log1p(x)
Returns the natural logarithm of 1+x. While accurate for all arguments no
less than -1, Log1p preserves accuracy when x is nearly zero—when
computing Log(1.0 + x)would suffer from the mere addition of x to 1.
Log1p raises inexact for all finite arguments greater than -1 except 0. It raises
invalid for all x less than -1 and raises underflow for x near zero.
Log1p(-1.0) returns -INF and raises divide by zero. Log1p(+INF)
returns +INF.
x An integer or real number.

[p. 6-58]
Log10 6
Log10(x)
Returns the logarithm base 10 of x. Because of the mathematical relationship
, Log10 shares the computational properties of Log.
x An integer or real number.
NearbyInt 6
NearbyInt(x)
Returns x rounded to the nearest integral value. NearbyInt differs from
Rint only in that it does not raise the inexact exception.
x An integer or real number.
Note
NearbyInt always rounds to nearest. ◆
NextAfterD 6
NextAfterD(x,y)
Returns the next representable number after x in the direction of y.
If x and y are equal, then the result is x. If either argument is a NaN,
NextAfterD returns one of the NaN arguments. When x is finite but the
result is infinite, NextAfterD raises overflow. When the result is zero or
subnormal, NextAfterD raises underflow.
x An integer or real number.
y An integer or real number.
log10() x = log 10 () x ⁄ log()

[p. 6-59]
Pow 6
Pow(x,y)
Returns xy. When x < 0, Pow raises invalid unless y is an integral value. It can
raise inexact, overflow, underflow, and invalid.
x An integer or real number.
y An integer or real number.
RandomX 6
RandomX(x)
Returns a two-element array, based on the random seed x. The first element
of the result is a pseudo-random number that is the result of the SANE
randomx function. The second element is the new seed returned by the
randomx function. The result is an integral value between 0 and 231 – 1.
x An integer or real number.
Remainder 6
Remainder(x,y)
Returns the exact difference x – n*y, where n is a mathematical integer (as
opposed to a NewtonScript integer—n may be thousands of bits wide) to x/y
in the sense of rounding to nearest. The magnitude of the result is no greater
than half the magnitude of y. When the result is zero, it has the sign of x.
Remainder raises invalid when y is zero or x is infinite. It never raises
overflow, underflow, or inexact.
x An integer or real number.
y An integer or real number.

[p. 6-60]
RemQuo 6
RemQuo(x,y)
Returns a two-element array. The first element is Remainder(x, y). The
second element is the seven low-order bits of the quotient x / y rounded to
the nearest integer and given the sign of the quotient.
x An integer or real number.
y An integer or real number.
Rint 6
Rint(x)
Is identical to Nearbyint except that it raises inexact when its result differs
from x.
x An integer or real number.
RintToL 6
RintToL(x)
Returns an integer obtained by rounding x to an integral (real) value and
then converting that value to an integer. RintToL raises inexact when its
result differs in value from x. It raises invalid and returns an unspecified
value when the rounded value of x cannot be represented exactly as an
integer object.
x An integer or real number.
Note
RintToL always rounds to nearest. ◆

[p. 6-61]
Round 6
Round(x)
Returns the integral real number obtained from x by adding 1/2 to x and
truncating the result to the nearest integer toward 0. It raises inexact when
the result differs from x.
x An integer or real number.
Scalb 6
Scalb(x, k)
Returns x * 2k. Scalb avoids explicit computation of 2k and so avoids the
complications of overflow or underflow when 2k is out of range but the result
isn’t. Scalb can raise overflow, underflow, and inexact. Scalb and Logb are
related by the formula 1 ≤ Scalb(x, RintToL(-Logb(x))) < 2 for finite,
nonzero x.
x An integer or real number.
y An integer.
SignBit 6
SignBit(x)
Returns a nonzero integer if the sign of x is negative; otherwise (the sign of x
is positive), returns the integer 0.
x An integer or real number.
Signum 6
Signum(x)
Returns the integer value -1 if x < 0, 0 if x = 0, or 1 if x > 0. If x is an
integer, Signum returns an integer; otherwise, if x is a real, Signum returns
a real. If x is neither an integer nor a real, Signum throws the exception
kFramesErrNotANumber.
x An integer or real number.

[p. 6-62]
Sin 6
Sin(x)
Returns the sine of the radian value x. Sin raises inexact for all finite values
except zero. It is periodic with period 2π. Sin raises invalid for infinite x and
raises underflow for x near zero.
x An integer or real number.
Sinh 6
Sinh(x)
Returns the hyperbolic sine of x. Sinh raises inexact for all finite arguments
except zero. Sinh(-INF) returns -INF and Sinh(+INF) returns +INF.
Sinh raises overflow for large finite values and raises underflow near zero.
x An integer or real number.
Sqrt 6
Sqrt(x)
Returns the square root of x. It raises invalid for x < 0, and can raise inexact
for positive x.
x An integer or real number.
Tan 6
Tan(x)
Returns the tangent of the radian value x. Tan raises inexact for all finite
values except zero. It is periodic with period π. Tan raises invalid for infinite
x and raises underflow for x near zero.
x An integer or real number.

[p. 6-63]
Tanh 6
Tanh(x)
Returns the hyperbolic tangent of x. Tanh raises inexact for all finite
arguments except zero. Tanh(-INF) returns -1 and Tanh(+INF) returns
+1. Tanh raises overflow for large finite values and raises underflow
near zero.
x An integer or real number.
Trunc 6
Trunc(x)
Returns the integral real number nearest to but no larger in magnitude than x.
x An integer or real number.
Unordered 6
Unordered(x, y)
Returns true if x and y satisfy none of x < y, x = y, or x > y (because one or
both of x and y are NaNs); if neither x nor y is a NaN, they satisfy one of the
three order relations and Unordered returns nil.
x An integer or real number.
y An integer or real number.
UnorderedGreaterOrEqual 6
UnorderedGreaterOrEqual(x, y)
Returns true if x and y satisfy x ≥ y or are unordered (because one or both of
x and y are NaNs); otherwise, returns nil.
x An integer or real number.
y An integer or real number.

[p. 6-64]
UnorderedLessOrEqual 6
UnorderedLessOrEqual(x, y)
Returns true if x and y satisfy x ≤ y or are unordered (because one or both of
x and y are NaNs); otherwise, returns nil.
x An integer or real number.
y An integer or real number.
UnorderedOrEqual 6
UnorderedOrEqual(x, y)
Returns true if x and y satisfy x = y or are unordered (because one or both of
x and y are NaNs); otherwise, returns nil.
x An integer or real number.
y An integer or real number.
UnorderedOrGreater 6
UnorderedOrGreater(x, y)
Returns true if x and y satisfy x > y or are unordered (because one or both of
x and y are NaNs); otherwise, returns nil.
x An integer or real number.
y An integer or real number.
UnorderedOrLess 6
UnorderedOrLess(x, y)
Returns true if x and y satisfy x < y or are unordered (because one or both of
x and y are NaNs); otherwise, returns nil.
x An integer or real number.
y An integer or real number.

[p. 6-65]
Managing the Floating Point Environment 6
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
Table 6-1.
You can refer to multiple exceptions in a single function invocation by
forming the bitwise-OR of the predefined constants, using expressions like
Bor(Bor(fe_Invalid, fe_DivByZero), fe_Overflow).
Table 6-1 Floating point exceptions
Constant Value Meaning
fe_Inexact 0x010 inexact
fe_DivByZero 0x002 divide-by-zero
fe_Underflow 0x008 underflow
fe_Overflow 0x004 overflow
fe_Invalid 0x001 invalid
fe_All_Except 0x01F all exceptions

[p. 6-66]
Note
The representation of the floating point environment is
implementation-dependent. Functions that manipulate the
environment and its components do so without exposing
their implementation. In particular, the floating point
exception flags may or may not be implemented as
single bits. ◆
The functions that manage the floating point environment are based
on recommended numerical extensions to the ANSI C language. The
recommendations for C include functions to test and alter the direction
of rounding. Although the direction of rounding is determined by the
environment on most systems, Newton systems based on the ARM family
of processors determine the rounding direction on an instruction-byinstruction basis, so rounding is not determined by the environment.
You can pass the predefined constant fe_Dfl_Env to the functions
FeSetEnv and FeUpdateEnv, which take an environment object as a
parameter. Fe_Dfl_Env indicates the default environment, in which all
exception flags are clear.
FeClearExcept 6
FeClearExcept(excepts)
Clears the floating point exception flags indicated by excepts.
excepts The integer bitwise-OR of one or more floating point
exceptions.
FeGetEnv 6
FeGetEnv()
Returns a data object representing the current floating point environment.

[p. 6-67]
FeGetExcept 6
FeGetExcept(excepts)
Returns a data object representing the current state of the exception flags
indicated by excepts.
excepts The integer bitwise-OR of one or more floating point
exceptions.
Note
The representation of the exception flags is unspecified. ◆
FeHoldExcept 6
FeHoldExcept()
Returns a data object representing the current floating point environment,
and clears the exception flags.
FeRaiseExcept 6
FeRaiseExcept(excepts)
Raises the floating point exception flags indicated by excepts.
excepts The integer bitwise-OR of one or more floating point
exceptions.
Note
Because floating point exceptions are not tied to the general
NewtonScript exception-handling mechanism, raising a flag
merely sets an internal variable; raising a flag will not alter
the flow of control. ◆

[p. 6-68]
FeSetEnv 6
FeSetEnv(envObj)
Installs the floating point environment represented by the object envObj.
envObj Either the predefined constant fe_Dfl_Env or an
object returned by a call to FeGetEnv or
FeHoldExcept.
FeSetExcept 6
FeSetExcept(flagObj, excepts)
The parameter flagObj is an object containing an implementation-dependent
representation of one or more floating point exception flags; flagObj must
have been set by a previous call to FeGetExcept. FeSetExcept alters the
current environment so that those floating point exception flags indicated by
excepts match the corresponding values in flagObj.
flagObj An object (returned by a previous call to FeGetExcept)
containing a representation of one or more floating
point exception flags.
excepts The integer bitwise-OR of one or more floating point
exceptions.
This function does not raise exceptions; it just alters the state of the flags.
FeTestExcept 6
FeTestExcept(excepts)
Returns the bitwise-OR of the floating point exceptions indicated by excepts
whose flags are rasied in the current environment.
excepts The integer bitwise-OR of one or more floating point
exceptions.

[p. 6-69]
FeUpdateEnv 6
FeUpdateEnv(envObj)
Saves the state of the current exception flags, installs the environment
represented by envObj, and then re-raises the saved exceptions.
envObj Either the predefined constant fe_Dfl_Env or an
object returned by a call to FeGetEnv or
FeHoldExcept.
You can use FeUpdateEnv in conjunction with FeHoldExcept to write
functions which hide spurious exceptions from their callers:
func() begin
savedEnv := FeHoldExcept(); // clears flags
result := ...; // ecomputation in which underflow and
// divide by zero are benign
FeClearExcept(BOR(fe_Underflow, fe_DivByZero));
FeUpdateEnv(savedEnv); // merge old flags with new
return result
end
Financial Function 6
These functions perform financial calculations.
Annuity 6
Annuity(r, n)
Returns the value of the financial formula . When r is the
periodic interest rate and n the number of periods, p*Annuity(r, n) is the
present value of a series of n periodic payments of size p. Annuity is robust
over the entire range of r and n, whether financially meaningful or not.
11() + r –n –
r ------------------------------

[p. 6-70]
Annuity raises invalid for r < -1. When r = -1:
■ Annuity(-1, n) returns -1 for n < 0.
■ Annuity(-1, 0) returns 0.
■ Annuity(-1, n) returns +INF and raises divide by zero for n > 0.
Otherwise, r > -1. When r is nonzero, Annuity(r, 0) returns r; otherwise,
Annuity(0, n) returns n. Annuity raises inexact in all other cases, and
can raise overflow or underflow.
r An integer or real number.
n An integer or real number.
Compound 6
Compound(r, n)
Returns the value of the financial formula . When r is the periodic
interest rate and n the number of periods, P*Compound(r, n) is the future
value of a principal amount P. Compound is robust over the entire range of r
and n, whether financially meaningful or not.
Compound raises invalid for r < -1. When r = -1:
■ Compound(-1, n) returns +INF and raises divide by zero for n < 0.
■ Compound(-1, 0) returns 1.
■ Compound(-1, n) returns +0 for n > 0.
Otherwise, r > 0. Compound(r, 0) returns 1; Compound(0, n) raises
invalid when n is infinite. Compound can raise inexact, overflow or underflow.
r An integer or real number.
n An integer or real number.
() 1 + r n

[p. 6-71]
Exception Functions 6
These functions are used to raise and handle NewtonScript exceptions in an
application. For more information about exception handling and how to use
these functions, refer to the second half of Chapter 3, “Flow of Control,”
“Exception Handling” on page 3-13. For a list of system exceptions, see the
appendix “Errors” in the Newton Programmer’s Guide.
The section “Managing the Floating Point Environment” beginning on
page 6-65 describes some functions that deal with floating-point exceptions,
which are not related to NewtonScript exceptions.
Throw 6
Throw(name, data)
Raises an exception and creates an exception frame with the specified name
and data.
name An exception symbol that names the exception being
raised.
data The data for the exception. The possible values for this
parameter depend on the composition of name and are
shown inTable 6-2.
See “Exception Handling” beginning on page 3-13 for more information
on Throw.

[p. 6-72]
Rethrow 6
Rethrow()
Reraises the current exception to allow the next enclosing Try statement an
opportunity to handle it. Rethrow throws the current exception again,
passing along the same parameters are were passed with the original call to
the Throw function. This allows you to pass control from within an
exception handler to the next enclosing Try statement.
IMPORTANT
You can call the Rethrow function only from within the
dynamic extent of an onexception clause. ▲
CurrentException 6
CurrentException()
During exception processing (that is, inside the dynamic extent of an
onexception block), returns the frame that is associated with the current
exception. You can examine the frame returned by CurrentException to
determine what kind of exception you are handling. For example, you can
call the HasSlot function to determine if the frame contains a slot named
error, and take appropriate action thereafter. (The format of the frame
depends on the exception, but it always contains a name slot with the
exception symbol.)
Table 6-2 Exception frame data slot name and contents
Exception symbol Slot name Slot contents
contains part
with prefix
type.ref
data a data object, which can be any
NewtonScript object
contains part
with prefix
evt.ex.msg
message a message string
any other error an integer error code

[p. 6-73]
CurrentException gives a meaningful response only from within the
dynamic extent of an onexception clause. Outside the extent of
onexception, it returns nil.
Message Sending Functions 6
These functions send messages or execute functions.
Apply 6
Apply(function, parameterArray)
Calls a function, passing the supplied parameters. The Apply function
returns the return value of the function it called.
function The function to call.
parameterArray An array of parameters to be passed to the function. You
can specify nil if there are no parameters to be passed
(this saves allocating an empty array).
Apply respects the environment of the function object it is passed. Using
Apply is similar to using the NewtonScript call statement.
Apply is useful when you want to call a function, but don’t know until run
time the number of parameters it takes. If you do know ahead of time the
number of parameters the function takes, then you can use the NewtonScript
call statement to call the function.
Here’s an example of using this function in the Inspector:
f:=func(x,y) x*y;
Apply(f,[10,2]);
#50 20
The Apply call is equivalent to:
f(10,2);

[p. 6-74]
Perform 6
Perform(frame, message, parameterArray)
Sends a message to a frame; that is, a method with the name of the message
is executed in the frame. Both parent and proto inheritance are used to search
for the method if it does not exist in the frame. If the method is not found, an
exception is thrown.
frame The frame to which to send the message.
message A symbol naming the message to send.
parameterArray An array of parameters to be passed along with the
message. You can specify nil if there are no parameters
to be passed (this saves allocating an empty array).
The Perform function returns the return value of the message it sent.
Note that the method named by message is executed in the context of frame,
not in the context of the frame from within which Perform is called.
The Perform function is useful when you want to send a message, but you
don’t know until run time the name of the message or the number of
parameters it takes. If you do know these things ahead of time, then you can
just use the standard NewtonScript message sending syntax.
For variations of the Perform function, see PerformIfDefined,
ProtoPerform, and ProtoPerformIfDefined.
Here’s an example of using this function in the Inspector:
f:={multiply: func(x,y) x*y};
perform(f, 'multiply, [10,2]);
#50 20
Note that
f:multiply(10,2)
is equivalent to
Perform(f, 'multiply,[10,2])

[p. 6-75]
PerformIfDefined 6
PerformIfDefined(receiver,message,paramArray)
Sends a message to a frame; that is, a method with the name of the message
is executed in the frame. Both parent and proto inheritance are used to search
for the method if it does not exist in the frame. If the method is not found, an
exception is not thrown.
receiver The frame to which you want the message sent.
message A symbol that is the name of the message to send
to receiver.
paramArray An array of parameters to be passed with the message.
You can specify nil if there are no parameters to be
passed (this saves allocating an empty array).
This function returns the return value of the message it sent. If the method is
not found, this function returns nil.
Contrast this function with Perform (page 6-74), which is exactly the same,
except that Perform throws an exception if the method is not found.
Also, contrast this function with ProtoPerform and
ProtoPerformIfDefined (page 6-75), which search only the
proto chain for the method.
ProtoPerform 6
ProtoPerform(receiver,message,paramArray)
Sends a message to a frame; that is, a method with the name of the message
is executed in the frame. Only proto inheritance is used to search for the
method if it does not exist in the frame. If the method is not found, an
exception is thrown.
receiver The frame to which you want the message sent.
message A symbol that is the name of the message to send
to receiver.

[p. 6-76]
paramArray An array of parameters to be passed with the message.
You can specify nil if there are no parameters to be
passed (this saves allocating an empty array).
This function returns the return value of the message it sent.
Contrast this function with Perform (page 6-74), which is exactly the
same, except that Perform searches both the parent and proto chains
for the method.
Also, contrast this function with PerformIfDefined (page 6-75) and
ProtoPerformIfDefined , which do not throw exceptions if the method
is not found.
ProtoPerformIfDefined 6
ProtoPerformIfDefined(receiver,message,paramArray)
Sends a message to a frame; that is, a method with the name of the message
is executed in the frame. Only proto inheritance is used to search for the
method if it does not exist in the frame. If the method is not found, an
exception is not thrown.
receiver The frame to which you want the message sent.
message A symbol that is the name of the message to send
to receiver.
paramArray An array of parameters to be passed with the message.
You can specify nil if there are no parameters to be
passed (this saves allocating an empty array).
This function returns the return value of the message it sent. If the method is
not found, this function returns nil.
Contrast this function with PerformIfDefined (page 6-75), which is
exactly the same, except that PerformIfDefined searches both the parent
and proto chains for the method.
Also, contrast this function with Perform (page 6-74) and ProtoPerform
(page 6-75), which search both the parent and proto chains for the method.

[p. 6-77]
Data Extraction Functions 6
These functions are used to extract chunks of data out of other objects of
various types.
All integers are stuffed and extracted in two’s-complement big-endian form.
In this form, byte 0 is the most significant byte, as found on the Newton
and Macintosh. The opposite of this is little-endian, where byte 0 is least
significant byte, as found on Intel-based computers. For example, the
number 0x12345678 is stored as:
big-endian 12 34 56 78
little-endian 78 56 34 12
All Unicode conversions use the Macintosh extended character set for codes
greater than or equal to 128.
ExtractByte 6
ExtractByte(data, offset)
Returns one signed byte from the given offset.
data The data from which the return value is to be extracted.
offset An integer giving the position in data from which the
return value is to be extracted.
For example:
ExtractByte("\u12345678",0);
#3FC 255

[p. 6-78]
ExtractBytes 6
ExtractBytes(data, offset, length, class)
Returns a binary object of class class containing length bytes of data starting
at offset within data.
data The data from which the return value is to be extracted.
offset An integer giving the position in data from which the
return value is to be extracted.
length An integer giving the number of bytes to extract.
class A symbol specifying the class of the return value.
ExtractChar 6
ExtractChar(data, offset)
Returns a character object of the character at the given offset in the data.
data The data from which the return value is to be extracted.
offset An integer giving the position in data from which the
return value is to be extracted.
Gets one byte at the specified offset, converts it to Unicode and returns the
character it makes from it.
For example:
ExtractChar("\uFFFFFFFF",0);
//$\u02C results from a ASCII to UNICODE conversion.
#2C76 $\u02C7
//Note $a is at offset 1 in a Unicode string
ExtractChar("abc",0);
#6 $\00
ExtractChar("abc",1);
#616 $a

[p. 6-79]
ExtractLong 6
ExtractLong(data, offset)
Returns an integer object of the low 29 bits of an unsigned long at the given
offset, right-justified (that is, the low 29 bits of a four-byte value).
data The data from which the return value is to be extracted.
offset An integer giving the position in data from which the
return value is to be extracted.
Reads four bytes at the specified offset, but ignores the high-order bits (first
two). Returns a 30 bit signed value
ExtractLong("\uFFFFFFFF",0);
#FFFFFFFC -1
ExtractLong("\uC0000007",0);
#1C 7
ExtractXLong 6
ExtractXLong(data, offset)
Returns an integer object of the high 29 bits of an unsigned long at the given
offset, right-justified (that is, the high 29 bits of a four-byte value).
data The data from which the return value is to be extracted.
offset An integer giving the position in data from which the
return value is to be extracted.
For example:
ExtractXLong("\u0000000F",0);
#4 1

[p. 6-80]
ExtractWord 6
ExtractWord(data, offset)
Returns an two-byte signed integer object from the given offset.
data The data from which the return value is to be extracted.
offset An integer giving the position in data from which the
return value is to be extracted.
For example:
ExtractWord("\uFFFFFFFF",0);
#FFFFFFFC -1
//if you want unsigned use:
band(ExtractWord(-),0xFFFF);
#40004 65535
ExtractCString 6
ExtractCString(data, offset)
Returns a Unicode string object derived from the null-terminated C-style
string at the given offset.
data The data from which the return value is to be extracted.
offset An integer giving the position in data from which the
return value is to be extracted.
ExtractPString 6
ExtractPString(data, offset)
Returns a Unicode string object derived from the Pascal-style string (a length
byte followed by text) at the given offset.
data The data from which the return value is to be extracted.
offset An integer giving the position in data from which the
return value is to be extracted.

[p. 6-81]
ExtractUniChar 6
ExtractUniChar(data, offset)
Gets two bytes at the specified offset and returns the Unicode character
represented by those bytes.
data The data from which the return value is to be extracted.
offset An integer giving the position in data from which the
return value is to be extracted.
For example:
ExtractUniChar("abc",0);
#616 $a
Data Stuffing Functions 6
These functions are used to stuff chunks of data into objects of various types.
All integers are stuffed in two’s-complement big-endian form. For a
discussion of this, see “Data Extraction Functions” on page 6-77.
▲ WARNING
It is important that the destination for the data stuffing
functions is large enough to hold the data being stuffed. If
the destination is not large enough, the NewtonScript heap
may become corrupted. Be sure to take into account the
offset. Here is a formula you can use:
Length(destObj) – offset >= size of stuffed data
In this formula, destObj is the destination object and offset is
the position within the destination object where the data is
to be stuffed. ▲

[p. 6-82]
StuffByte 6
StuffByte(obj, offset, toInsert)
Writes the low order byte of toInsert, at the specified offset in obj.
obj A binary object into which data is to be stuffed.
offset The position in obj at which stuffing is to begin.
toInsert The data to be stuffed in obj.
For example:
x := "\u00000000";
StuffByte(x,0,-1);
x[0]
#FF006 $\uFF00
x := "\u00000000";
StuffByte(x,0,0xFF);
x[0]
#FF006 $\uFF00
StuffChar 6
StuffChar(obj, offset, toInsert)
Stuffs one byte into obj at the specified offset.
obj A binary object into which data is to be stuffed.
offset The position in obj at which stuffing is to begin.
toInsert A character or integer to be stuffed in obj. You pass it a
two byte Unicode value as toInsert. The function makes
a one-byte character from that value and stuffs the
one-byte character.
This accepts a character or integer as its third parameter, toInsert:
■ If toInsert: is an integer: writes the low byte of toInsert.
■ If toInsert: is a character: converts from Unicode and writes a byte.

[p. 6-83]
For example:
x := "\u00000000";
StuffChar(x,1,Ord($Z));
x[0]
#5A6 $Z
x := "\u00000000";
StuffChar(x,1,-1);
x[0]
#1A6 $\1A
ExtractByte(x,1)
#68 26
ExtractByte(x,0)
#0 0
StuffCString 6
StuffCString(obj, offset, aString)
Converts a Newton Unicode string into a null-terminated C-style string and
stuffs it at the given offset into a binary object.
obj A binary object into which data is to be stuffed.
offset The position in obj at which stuffing is to begin.
aString A Unicode string to be stuffed into obj.
The string aString is converted into ASCII format using Macintosh roman
string encoding. It is then stuffed into obj, beginning at the byte offset offset. It
is followed by a null byte terminator.
This function throws an exception if aString will not fit into obj beginning
at the given offest, or if the offset is negative. The length of obj will not
be altered.

[p. 6-84]
StuffLong 6
StuffLong(obj, offset, toInsert)
Writes four bytes at the specified offset using the 30 bit signed value you
pass it as the third parameter, and sign extends it to 32 bytes.
obj A binary object into which data is to be stuffed.
offset The position in obj at which stuffing is to begin.
toInsert The data to be stuffed in obj.
For example:
x := "\u00000000";
StuffLong(x,0,-1);
x[0]
#FFFF6 $\uFFFF
x[1]
#FFFF6 $\uFFFF
x := "\u00000000";
StuffLong(x,0,0x3FFFFFFA);
x[0]
#FFFF6 $\uFFFF
x[1]
#FFFA6 $\uFFFA
StuffPString 6
StuffPString(obj, offset, aString)
Converts a Newton Unicode string into a Pascal-style string (a length byte
followed by text) and stuffs it at the given offset into a binary object.
object A binary object into which data is to be stuffed.
offset The position in obj at which stuffing is to begin.
aString A Unicode string to be stuffed into obj. This string must
be no longer than 255 characters.

[p. 6-85]
The string aString is converted into ASCII format using Macintosh roman
string encoding. Then a length byte followed by the string is stuffed into obj,
beginning at the byte offset offset. The length byte indicates the number of
characters in the string.
This function throws an exception if aString will not fit into obj beginning
at the given offest, or if the offset is negative. The length of obj will not
be altered.
StuffUniChar 6
StuffUniChar(obj, offset, toInsert)
Stuffs the two-byte Unicode encoding for the character indicated by toInsert
into obj at the specified offset.
obj A binary object into which data is to be stuffed.
offset The position in obj at which stuffing is to begin.
toInsert A character or integer to be stuffed in obj.
For example:
x := "\u00000000";
StuffUniChar(x,0,"\uF00F"[0]);
x[0]
#F00F6 $\uF00F
x := "\u00000000";
StuffUniChar(x,0,0x0AA0);
x[0]
#AA06 $\u0AA0

[p. 6-86]
StuffWord 6
StuffWord(obj, offset, toInsert)
Writes the low order two bytes of toInsert at the specified offset.
obj A binary object into which data is to be stuffed.
offset The position in obj at which stuffing is to begin.
toInsert The data to be stuffed in obj.
For example:
x := "\u00000000";
StuffWord(x,0,0x3FFF1234);
x[0]
#12346 $\u1234
x := "\u00000000";
StuffWord(x,0,-1);
x[0]
#FFFF6 $\uFFFF
Getting and Setting Global Variables and Functions 6
These functions get, set and test for the existence of global variables
and functions.
GetGlobalFn 6
GetGlobalFn(symbol)
Returns a global function. If the function is not found, nil is returned.
symbol A symbol naming the global function you want to get.

[p. 6-87]
GetGlobalVar 6
GetGlobalVar(symbol)
Returns the value of a slot in the system globals frame. If the slot is not
found, nil is returned.
symbol A symbol naming the global variable whose value you
want to get.
GlobalFnExists 6
GlobalFnExists(symbol)
Returns non-nil if the global function identified by symbol exists, otherwise
returns nil.
symbol A symbol naming the global function whose existence
you want to check.
GlobalVarExists 6
GlobalVarExists(symbol)
Returns non-nil if the global variable identified by symbol exists, otherwise
returns nil.
symbol A symbol naming the global variable whose existence
you want to check.
DefGlobalFn 6
DefGlobalFn(symbol, function)
Defines a global function. The symbol identifying the function is returned.
symbol A symbol naming the global function you want to
define. To avoid naming conflicts with other global
functions, you should choose a name that includes your
appSymbol, which includes the developer signature
you have registered with Newton DTS.
function A function object.

[p. 6-88]
Note that the global function is destroyed if the system is reset.
It is very important to remove any global functions created by your
application when your application is removed. You can do this with
UnDefGlobalFn in the application RemoveScript function.
IMPORTANT
Do not create global functions unless it is absolutely
necessary. Global functions occupy NewtonScript heap
space. They can conflict with system global functions and
other applications’ global functions. In most cases, you can
use methods in your application base view instead of global
functions. ▲
DefGlobalVar 6
DefGlobalVar(symbol, value)
Defines a global variable—that is, a slot in the system globals frame. The
value of the variable is returned.
symbol A symbol naming the global variable you want to
define. To avoid naming conflicts with other globals,
you should choose a name that includes your
appSymbol, which includes the developer signature
you have registered with Newton DTS.
value The value you want to assign to the global variable.
The system ensures that the object created exists entirely in internal RAM (it
calls EnsureInternal on the object identified by symbol. Note that the
global variable is destroyed if the system is reset.
It is very important to remove any globals created by your application when
your application is removed. You can do this with UnDefGlobalVar in the
application RemoveScript function.

[p. 6-89]
IMPORTANT
Do not create global variables unless it is absolutely
necessary. Global variables occupy NewtonScript heap
space. They can conflict with system globals and other
applications’ globals. In most cases, you can put any
global data that you need in your application base view
or in a soup. ▲
UnDefGlobalFn 6
UnDefGlobalFn(symbol)
Removes a global function you previously defined. This function returns nil.
symbol A symbol naming the global function you want to
remove.
UnDefGlobalVar 6
UnDefGlobalVar(symbol)
Removes a global variable you previously defined. This function returns nil.
symbol A symbol naming the global variable you want to
remove.
Miscellaneous Functions 6
These are other miscellaneous functions.
BinEqual 6
BinEqual(a, b)
a A binary object
b A binary object
Compares two binary objects’ data as raw bytes. Returns non-nil if they
are identical.

[p. 6-90]
BinaryMunger 6
BinaryMunger( dst, dstStart, dstCount, src, srcStart, srcCount )
Replaces bytes in dst using bytes from src and returns dst after munging is
complete. This function is destructive to dst.
dst A value to be changed.
dstStart The starting position in dst.
dstCount The number of bytes to be replaced in dst. You can
specify nil for dstCount to go to the end of dst.
src A value. Can be nil to simply delete the contents of dst.
srcStart The starting position in the source binary from which
to begin taking elements to place into the destination
binary.
srcCount The number of bytes to use from the source binary. You
can specify nil to go to the end of the source binary.
Bytes are numbered counting from zero.
Chr 6
Chr(integer)
Converts a decimal integer to its Unicode character equivalent.
integer An integer.
Here is an example:
chr(65)
$A
Compile 6
Compile(string)
Compiles an expression sequence and returns a function that evaluates it.
string The expression to compile.

[p. 6-91]
Here are two examples. Note that, in the first example, x is a local variable.
compile("x:= {a:self.b, b:1234}")
#440F711 <CodeBlock, 0 args #440F711>
f:=compile("2+2")
f();
#440F712 4
Note
All characters used in NewtonScript code must be 7-bit
ASCII. This usually is no problem, but can create problems
with Compile in certain situations. Suppose you tried
this call:
Compile ("blah, blah, blah, \u0F0F\u")
The Unicode character is not a 7-bit character, it is 16 bits.
Therefore, you get an error. (The \u switch turns on Unicode
character mode.) You should do this instead:
Compile ("blah, blah, blah, \\u0F0F\\u")
The backslash escape character preceding the \u prevents
Unicode mode from being turned on for the compile. (The
\u is read simply as the string "\u" instead of the Unicode
switch.)
Note, also, that:
compile("func()...")
returns a function that constructs the function. The
environment is captured when the function constructor
is executed:
f := compile("func()b");
x := {a:f, b:0};
g:=x:a();
#440F713 <CodeBlock, 0 args #440F711>

[p. 6-92]
Executing the function construction captures the message
environment with x as receiver.
g();
#440F714 0
So now it can find b. ◆
Ord 6
Ord (char)
Converts a character to its Unicode decimal integer equivalent.
char A character.
Here is an example:
ord($A)
65
Summary of Functions and Methods 6
This section contains a summary of the functions and methods described
in this chapter.
Object System Functions 6
ClassOf(object)
Clone(object)
DeepClone(object)
GetFunctionArgCount(function)
GetSlot(frame, slotSymbol)
GetVariable(frame, slotSymbol)
HasSlot(frame, slotSymbol)
HasVariable(frame, slotSymbol)
Intern( string )

[p. 6-93]
IsArray(obj)
IsBinary(obj)
IsCharacter(obj)
IsFrame(obj)
IsFunction(obj)
IsImmediate(obj)
IsInstance(obj, class)
IsInteger(obj)
IsNumber(obj)
IsReadOnly(obj)
IsReal(obj)
IsString(obj)
IsSubclass(class1, class2)
IsSymbol(obj)
MakeBinary(length, class)
Map(obj, function)
PrimClassOf(object)
RemoveSlot(object, slot)
ReplaceObject(originalObject, targetObject)
SetClass(object, classSymbol)
SetVariable(frame, slotSymbol, value)
SymbolCompareLex(symbol1, symbol2)
TotalClone(object)
String Functions6
BeginsWith(string, substr )
Capitalize(string)
CapitalizeWords(string)
CharPos(str, char, startpos)
Downcase(string)
EndsWith(string, substr)
IsAlphaNumeric(char)
IsWhiteSpace(char)
SPrintObject( obj )
StrCompare(a,b)

[p. 6-94]
StrConcat(a, b)
StrEqual(a, b)
StrExactCompare( a, b )
StrLen(string)
StrMunger(dstString, dstStart, dstCount, srcString, srcStart, srcCount )
StrPos(string, substr, start)
StrReplace(string, substr, replacement, count)
StrTokenize(str, delimiters)
StyledStrTruncate(string, length, font)
SubStr(string, substr, start)
TrimString( string )
Upcase(string)
Bitwise Functions 6
Band(a, b)
Bor(a, b)
Bxor(a, b)
Bnot(a)
Array Functions 6
AddArraySlot(array, value)
Array(size, initialValue)
ArrayInsert(array, element, position)
ArrayMunger(dstArray, dstStart, dstCount, srcArray, srcStart, srcCount)
ArrayRemoveCount( array, startIndex, count )
InsertionSort(array, test, key)
Length(array)
LFetch(array, item, start, test, key)
LSearch(array, item, start, test, key)
NewWeakArray(length)
SetAdd(array, value, uniqueOnly)
SetContains(array, item)
SetDifference(array1, array2)

[p. 6-95]
SetLength(array, length)
SetOverlaps( array1, array2 )
SetRemove(array, value)
SetUnion(array1, array2, uniqueFlag)
Sort(array, test, key)
StableSort(array, test, key)
Sorted Array Functions 6
BDelete(array, item, test, key, count)
BDifference(array1, array2, test, key)
BFetch(array, item, test, key)
BFetchRight(array, item, test, key)
BFind(array, item, test, key)
BFindRight(array, item, test, key)
BInsert(array, element, test, key, uniqueOnly)
BInsertRight(array, element, test, key, uniqueOnly)
BIntersect(array1, array2, test, key, uniqueOnly)
BMerge(array1, array2, test, key, uniqueOnly)
BSearchLeft(array, item, test, key)
BSearchRight(array, item, test, key)
Integer Math Functions 6
Abs(x)
Ceiling(x)
Floor(x)
Max( a, b )
Min( a, b )
Real(x)
Random(low, high)
SetRandomSeed (seedNumber)

[p. 6-96]
Floating Point Math Functions 6
Acos(x) Logb(x)
Acosh(x) Log1p(x)
Asin(x) Log10(x)
Asinh(x) NearbyInt(x)
Atan(x) NextAfterD(x,y)
Atan2(x,y) Pow(x,y)
Atanh(x) RandomX(x)
CopySign(x,y) Remainder(x,y)
Cos(x) RemQuo(x,y)
Cosh(x) Rint(x)
Erf(x) RintToL(x)
Erfc(x) Round(x)
Exp(x) Scalb(x,y)
Expm1(x) SignBit(x)
Fabs(x) Signum(x)
FDim(x,y) Sin(x)
FMax(x,y) Sinh(x)
FMin(x,y) Sqrt(x)
Fmod(x,y) Tan(x)
Gamma(x) Tanh(x)
Hypot(x,y) Trunc(x)
IsFinite(x) Unordered(a, b)
IsNaN(x) UnorderedGreaterOrEqual(a, b)
IsNormal(x) UnorderedLessOrEqual(a, b)
LessEqualOrGreater(a, b) UnorderedOrEqual(a, b)
LessOrGreater(a, b) UnorderedOrGreater(a, b)
LGamma(x) UnorderedOrLess(a, b)
Log(x)

[p. 6-97]
Managing the Floating Point Environment 6
FeClearExcept(excepts)
FeGetEnv()
FeGetExcept(excepts)
FeHoldExcept()
FeRaiseExcept(excepts)
FeSetEnv(envObj)
FeSetExcept(flagObj, excepts)
FeTestExcept(excepts)
FeUpdateEnv(flagObj)
Financial Functions 6
Annuity(rate, periods)
Compound(rate, periods)
Exception Functions 6
Throw(name, data)
Rethrow()
CurrentException()
Message Sending Functions 6
Apply(function, parameterArray)
Perform(frame, message, parameterArray)
PerformIfDefined(receiver,message,paramArray)
ProtoPerform(receiver,message,paramArray)
ProtoPerformIfDefined(receiver,message,paramArray)
Data Extraction Functions 6
ExtractByte(data, offset)
ExtractBytes(data, offset, length, class)
ExtractChar(data, offset)
ExtractLong(data, offset)
ExtractXLong(data, offset)

[p. 6-98]
ExtractWord(data, offset)
ExtractCString(data, offset)
ExtractPString(data, offset)
ExtractUniChar(data, offset)
Data Stuffing Functions 6
StuffByte(aString, offset, toInsert)
StuffChar(aString, offset, toInsert)
StuffCString(obj, offset, aString)
StuffLong(aString, offset, toInsert)
StuffPString(obj, offset, aString)
StuffUniChar(aString, offset, toInsert)
StuffWord(aString, offset, toInsert)
Getting and Setting Global Variables and Functions 6
GetGlobalFn(symbol)
GetGlobalVar(symbol)
GlobalFnExists(symbol)
GlobalVarExists(symbol)
DefGlobalFn(symbol, function)
DefGlobalVar(symbol, value)
UnDefGlobalFn(symbol)
UnDefGlobalVar(symbol)
Miscellaneous Functions 6
BinEqual(a, b)
BinaryMunger(dst, dstStart, dstCount, src, srcStart, srcCount)
Chr(integer)
Compile(string)
Ord(char)
