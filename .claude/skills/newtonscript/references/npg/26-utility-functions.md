# Newton Programmer's Guide 2.0, Chapter 26: Utility Functions

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 26-1]
This chapter provides a listing of a number of utility functions documented in the
“Utility Functions Reference” in the Newton Programmer’s Reference. The
following groups of functions are included:
■ Object system
■ String
■ Bitwise
■ Array and sorted array
■ Integer Math
■ Floating point math
■ Control of floating point math
■ Financial
■ Exception handling
■ Message sending and deferred message sending
■ Data extraction
■ Data stuffing
■ Getting and Setting Global Variables
■ Miscellaneous
Four of the functions described in the Object system section are designed to clone,
or copy, objects. These functions each behave slightly differently. Table 26-1
summarizes their actions. The “Recurs” column indicates if references within the
object are copied. The “Follows magic pointers” column indicates if objects
referenced through magic pointers are copied. The “Ensures object is internal”
column indicates if the function ensures that all parts of the object exist in internal
RAM or ROM. The “Copies object” column indicates if the object is copied.

[p. 26-2]
Compatibility 26
This section describes the changes to the utility functions for Newton System
Software 2.0.
New Functions 26
The following new functions have been added for this release.
New Object System Functions 26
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
Table 26-1 Summary of copying functions
Function name Recurs
Follows
magic pointers
Ensures object
is internal
Copies
object
Clone — — — yes
DeepClone yes yes — yes
EnsureInternal yes — yes as needed
TotalClone yes — yes yes

[p. 26-3]
New String Functions 26
The following new string functions have been added.
CharPos
LatitudeToString
LongitudeToString
StrExactCompare
StrFilled (existed in 1.0 but now documented)
StrTokenize
StyledStrTruncate
SubstituteChars
New Array Functions 26
The following new array functions have been added.
ArrayInsert
InsertionSort
LFetch
LSearch
NewWeakArray
StableSort
New Sorted Array Functions 26
The following new functions have been added that operate on sorted arrays. These
functions are based on binary search algorithms, hence the “B” prefix to the
function names.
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

[p. 26-4]
New Integer Math Functions 26
The following new functions related to integer math have been added.
GetRandomState
SetRandomState
New Financial Functions 26
The following new functions that perform operations related to the currency
exchange rate have been added.
GetExchangeRate
SetExchangeRate
GetUpdatedExchangeRates
New Exception Handling Functions 26
The following new exception handling function has been added.
RethrowWithUserMessage
New Message Sending Functions 26
The following new utility functions for sending immediate messages have
been added.
IsHalting
PerformIfDefined
ProtoPerform
ProtoPerformIfDefined
New Deferred Message Sending Functions 26
The following new utility functions for delayed and deferred actions have been added.
AddDeferredCall
AddDelayedCall
AddProcrastinatedCall
AddDeferredSend
AddDelayedSend
AddProcrastinatedSend
These new functions replace AddDelayedAction and AddDeferredAction
(although both remain in the ROM for compatibility with existing applications).
These two older functions have several problems, and you should not use them—
they will likely be removed in future versions of system software.

[p. 26-5]
New Data Stuffing Functions 26
The following new data stuffing functions have been added.
StuffCString
StuffPString
New Functions to Get and Set Globals 26
The following new functions that get, set, and check for the existence of global
variables and functions have been added.
GetGlobalFn
GetGlobalVar
GlobalFnExists
GlobalVarExists
DefGlobalFn
DefGlobalVar
UnDefGlobalFn
UnDefGlobalVar
New Debugging Functions 26
The following debugging functions have been added.
StrHexDump
TrueSize
ViewAutopsy
The following debugging functions have been changed.
StackTrace
BreakLoop
New Miscellaneous Functions 26
The following miscellaneous functions have been added.
AddMemoryItem
AddMemoryItemUnique
Backlight
BacklightStatus
BinEqual
Gestalt
GetAppName
GetAppPrefs
GetMemoryItems

[p. 26-6]
GetMemorySlot
MakePhone
MakeDisplayPhone
ParsePhone
PowerOff
Translate
Enhanced Functions 26
The following string function has been enhanced in Newton 2.0.
ParamStr has been enhanced to support conditional substitution.
Obsolete Functions 26
Some utility functions previously documented in the Newton Programmer’s Guide
are obsolete, but are still supported for compatibility with older applications. Do
not use the following utility functions, as they may not be supported in future
system software versions:
AddDeferredAction (use AddDeferredCall instead)
AddDelayedAction (use AddDelayedCall instead)
AddPowerOffHandler (use RegPowerOff instead)
ArrayPos (use LSearch instead)
GetGlobals (use GetGlobalVar or GetGlobalFn instead)
RemovePowerOffHandler (use UnRegPowerOff instead)
SmartStart (use other string manipulation functions)
SmartConcat (use other string manipulation functions)
SmartStop (use other string manipulation functions)
StrTruncate (use StyledStrTruncate instead)
StrWidth (use StrFontWidth instead)

[p. 26-7]
Summary of Functions and Methods 26
Object System Functions 26
ClassOf(object)
Clone(object)
DeepClone(object)
EnsureInternal(obj)
GetFunctionArgCount(function)
GetSlot(frame, slotSymbol)
GetVariable(frame, slotSymbol)
HasSlot(frame, slotSymbol)
HasVariable(frame, slotSymbol)
Intern( string )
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
IsSubclass(sub, super)
IsSymbol(obj)
MakeBinary(length, class)
Map(obj, function)
PrimClassOf(obj)
RemoveSlot(obj, slot)
ReplaceObject(originalObject, targetObject)
SetClass(obj, classSymbol)
SetVariable(frame, slotSymbol, value)
SymbolCompareLex(symbol1, symbol2)
TotalClone(obj)

[p. 26-8]
String Functions 26
BeginsWith( string, substr )
Capitalize( string )
CapitalizeWords( string )
CharPos(str, char, startpos)
Downcase( string )
EndsWith( string, substr )
EvalStringer( frame, array )
FindStringInArray( array, string )
FindStringInFrame( frame, stringArray, path )
FormattedNumberStr(number, formatString)
IsAlphaNumeric(char)
IsWhiteSpace(char)
LatitudeToString(latitude)
LongitudeToString(longitude)
NumberStr( number )
ParamStr( baseString, paramStrArray )
SPrintObject( obj )
StrCompare( a, b )
StrConcat( a, b )
StrEqual( a, b )
StrExactCompare( a, b )
StrFilled(string)
StrFontWidth( string, fontSpec)
Stringer( array )
StringFilter(str, filter, instruction)
StringToNumber( string )
StrLen( string )
StrMunger( dstString, dstStart, dstCount, srcString, srcStart, srcCount )
StrPos( string, substr, start )
StrReplace( string, substr, replacement, count )
StrTokenize(str, delimiters)
StyledStrTruncate(string, length, font)
SubstituteChars(targetStr, searchStr, replaceStr)
SubStr( string, start, count )
TrimString( string )
Upcase( string )

[p. 26-9]
Bitwise Functions 26
Band(a, b)
Bor(a, b)
Bxor(a, b)
Bnot(a)
Array Functions 26
AddArraySlot (array, value)
Array( size, initialValue )
ArrayInsert(array, element, position)
ArrayMunger( dstArray, dstStart, dstCount, srcArray, srcStart, srcCount )
ArrayRemoveCount( array, startIndex, count )
InsertionSort(array, test, key)
Length (array)
LFetch(array, item, start, test, key)
LSearch(array, item, start, test, key)
NewWeakArray(length)
SetAdd (array,value,uniqueOnly)
SetContains( array, item )
SetDifference( array1, array2 )
SetLength (array, length)
SetOverlaps( array1, array2 )
SetRemove (array, value)
SetUnion( array1, array2, uniqueFlag )
Sort( array, test, key )
StableSort(array, test, key)
Sorted Array Functions 26
BDelete(array, item, test, key, count)
BDifference(array1, array2, test, key)
BFetch(array, item, test, key)
BFetchRight(array, item, test, key)
BFind(array, item, test, key)
BFindRight(array, item, test, key)
BInsert(array, element, test, key, uniqueOnly)
BInsertRight(array, element, test, key, uniqueOnly)
BIntersect(array1, array2, test, key, uniqueOnly)

[p. 26-10]
BMerge(array1, array2, test, key, uniqueOnly)
BSearchLeft(array, item, test, key)
BSearchRight(array, item, test, key)
Integer Math Functions 26
Abs(x)
Ceiling(x)
Floor(x)
GetRandomState()
Max( a, b )
Min( a, b )
Real(x)
Random (low, high)
SetRandomSeed (seedNumber)
SetRandomState(randomState)
Floating Point Math Functions 26
Acos(x)
Acosh(x)
Asin(x)
Asinh(x)
Atan(x)
Atan2(x,y)
Atanh(x)
CopySign(x,y)
Cos(x)
Cosh(x)
Erf(x)
Erfc(x)
Exp(x)
Expm1(x)
Fabs(x)
FDim(x,y)
FMax(x,y)
FMin(x,y)
Fmod(x,y)
Gamma(x)
Hypot(x,y)

[p. 26-11]
IsFinite(x)
IsNaN(x)
IsNormal(x)
LessEqualOrGreater(x, y)
LessOrGreater(x, y)
LGamma(x)
Log(x)
Logb(x)
Log1p(x)
Log10(x)
NearbyInt(x)
NextAfterD(x,y)
Pow(x,y)
RandomX(x)
Remainder(x,y)
RemQuo(x,y)
Rint(x)
RintToL(x)
Round(x)
Scalb(x, k)
SignBit(x)
Signum(x)
Sin(x)
Sinh(x)
Sqrt(x)
Tan(x)
Tanh(x)
Trunc(x)
Unordered(x, y)
UnorderedGreaterOrEqual(x, y)
UnorderedLessOrEqual(x, y)
UnorderedOrEqual(x, y)
UnorderedOrGreater(x, y)
UnorderedOrLess(x, y)
FeClearExcept(excepts)
FeGetEnv()
FeGetExcept(excepts)
FeHoldExcept()
FeRaiseExcept(excepts)
FeSetEnv(envObj)
FeSetExcept(flagObj, excepts)

[p. 26-12]
FeTestExcept(excepts)
FeUpdateEnv(envObj)
Financial Functions 26
Annuity(r, n)
Compound(r, n)
GetExchangeRate(country1, country2)
SetExchangeRate(country1, country2, rate)
GetUpdatedExchangeRates()
Exception Functions 26
Throw(name, data)
Rethrow()
CurrentException()
RethrowWithUserMessage(userTitle,userMessage,override)
Message Sending Functions 26
Apply(function, parameterArray)
IsHalting(functionObject, args)
Perform(frame, message, parameterArray)
PerformIfDefined(receiver,message,paramArray)
ProtoPerform(receiver,message,paramArray)
ProtoPerformIfDefined(receiver,message,paramArray)
Deferred Message Sending Functions 26
AddDeferredCall(functionObject,paramArray)
AddDelayedCall(functionObject,paramArray,delay)
AddDeferredSend(receiver,message,paramArray)
AddDelayedSend(receiver,message,paramArray,delay)
AddProcrastinatedCall(funcSymbol,functionObject,paramArray,delay)
AddProcrastinatedSend(msgSymbol,receiver,message,paramArray,delay)

[p. 26-13]
Data Extraction Functions 26
ExtractByte(data, offset)
ExtractBytes(data, offset, length, class)
ExtractChar(data, offset)
ExtractLong(data, offset)
ExtractXLong(data, offset)
ExtractWord(data, offset)
ExtractCString(data, offset)
ExtractPString(data, offset)
ExtractUniChar(data, offset)
Data Stuffing Functions 26
StuffByte(obj, offset, toInsert)
StuffChar(obj, offset, toInsert)
StuffCString(obj, offset, aString)
StuffLong(obj, offset, toInsert)
StuffPString(obj, offset, aString)
StuffUniChar(obj, offset, toInsert)
StuffWord(obj, offset, toInsert)
Getting and Setting Global Variables and Functions 26
GetGlobalFn(symbol)
GetGlobalVar(symbol)
GlobalFnExists(symbol)
GlobalVarExists(symbol)
DefGlobalFn(symbol, function)
DefGlobalVar(symbol, value)
UnDefGlobalFn(symbol)
UnDefGlobalVar(symbol)
Debugging Functions 26
BreakLoop()
DV(view)
GC()
ExitBreakLoop()
StackTrace()

[p. 26-14]
Stats()
StrHexDump(object, spaceInterval)
TrueSize(object, filter)
ViewAutopsy(functionSpec)
Miscellaneous Functions 26
AddMemoryItem(memSymbol, value)
AddMemoryItemUnique(memorySlot, value, testFunc)
Backlight()
BacklightStatus(state)
BinEqual(a, b)
BinaryMunger( dst, dstStart, dstCount, src, srcStart, srcCount )
Chr(integer)
Compile(string)
Gestalt(selector)
GetAppName(appSymbol)
GetAppParams( )
GetAppPrefs(appSymbol, defaultFrame)
GetMemoryItems(memSymbol)
GetMemorySlot(memorySlot, op)
GetPrinterName(printerFrame) //platform file function
MakePhone (phoneFrame)
MakeDisplayPhone(phoneStr)
rootView:MungePhone(inNum, country)
ParsePhone(phoneStr)
PowerOff( reason )
Ord (char)
RegEmailSystem(classSymbol, name, internet)
RegPagerType(classSymbol, name)
RegPhoneType with (classSymbol, name, number)
ShowManual()
Sleep(ticks)
rootView:SysBeep()
Translate(data, translator, store, callback)
UnRegEmailSystem(classSymbol)
UnregPagerType(classSymbol)
UnregPhoneTypeFunc(classSymbol)

Compile-Time Results A-1
APPENDIX
The Inside Story on Declare A
This appendix describes the technical details of the declare mechanism. Knowing
these technical details is not necessary to understanding what declaring a view
means; they are provided primarily for completeness and to help you when you are
debugging. You shouldn’t write code that depends on these details.
For a basic discussion of the declare mechanism, see the section “View Instantiation”
beginning on page 3-26. You should be familiar with that material before reading
this appendix.
To serve as an example here, imagine a calculator application whose base view is
named “Calculator.” It has (among others) a child view named “Display.” The
Display view is declared in the Calculator view. See Figure A-1 for an illustration
of this example.
In the following sections, we’ll explain what happens at compile time and at run
time as a result of the declare operation. A number of slots are created, which
you may see in the Newton Toolkit (NTK) Inspector if you are examining the
view templates.
Compile-Time Results 26
As a result of the declare operation, at compile time, NTK creates a slot in the place
where the view is declared—that is, in the Calculator template. The name of the slot
is the name of the declared view, Display. This slot’s value is initially set to nil.
Another slot, called stepAllocateContext, is also created in the Calculator
template. This slot holds an array of values (two for each view declared there). The
first value in each pair is a symbol used by the system at run time to identify the
name of the slot in the Calculator view that holds a reference to the declared view.
This symbol is simply the name of the declared view, Display.
The second value in each pair is a reference to the template for the declared view.
At run time, the system will preallocate a view memory object for the declared
view from this template.

APPENDIX
A-2 Run-Time Results
Note
Protos built into the system use an analogous slot called
allocateContext, that holds the same thing as
stepAllocateContext. The allocateContext slot is for
declared children from the viewChildren array and the
stepAllocateContext slot is for declared children from the
stepChildren array. ◆
Also, as a result of the declare operation, NTK creates a slot in the Display template
called preallocatedContext. This slot holds a symbol that is the name of the
template, in this case 'Display. This symbol will be used by the system when the
view is instantiated to find the preallocated view memory object for the Display view.
Run-Time Results 26
When the Calculator view is opened (even before its ViewSetupFormScript
method is executed), a view memory object is preallocated for each view declared
in Calculator. (The information required to do this is obtained from the
allocateContext and stepAllocateContext slots.) In our example, a view
memory object is created for the Display view.
The Display slot in the Calculator view is updated so that it points to the newly
allocated Display view object.
Later in the instantiation process for the Calculator view, its child views are created
and shown, including the Display view. At this time, the view system looks at the
template for the Display view, sees the preallocatedContext slot, and knows
that a view memory object has been preallocated for this view. Using this slot, the
system can find the preallocated view.
The value of the preallocatedContext slot is the name of another slot in the
Calculator view. The system locates this slot in the Calculator view, and finds there
a reference to the preallocated view object. Instead of creating a new view object
for the Display view, the system uses the preallocated view.

APPENDIX
Run-Time Results A-3
Figure A-1 Declare example
Calculator
Display Display
{
preallocatedContext:
 'Display
.
.
}
Calculator
As a result of the declare, two
slots are added to the Calculator
template. The Display slot will
eventually hold the address of the
Display view.
In the Calculator view, the
address of the newly created
Display view is stored in the
slot whose name matches the
first entry in the
stepAllocateContext
array in the Calculator
template.
Also as a result of the declare,
one slot is added to the Display
template. It holds the name of the
slot in the Calculator template
where its view address will be
stored.
Later, when the Display view is to
be shown, the system finds the
preallocated view by using the
preallocatedContext slot
(in the template) and looking for a
slot with that name in the Calculator
view. That slot holds the address of
the preallocated Display view.
Templates (compile time) Views (run time)
{
_proto:
Display: Display
.
.
}
{
Display: nil
stepAllocateContext:
 ['Display, Display]
.
.}
When the
Calculator view
is opened, this
Display view is
preallocated.
{
_proto:
.
.
}
