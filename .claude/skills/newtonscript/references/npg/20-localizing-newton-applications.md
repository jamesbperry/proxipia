# Newton Programmer's Guide 2.0, Chapter 20: Localizing Newton Applications

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 20-1]
This chapter discusses how to support multiple languages and use locale-specific user
preferences to customize the way an application handles numbers, dates, and times.
This chapter also discusses how locale settings affect the set of dictionaries the
system uses for handwriting recognition. The recognition information in this
chapter assumes a basic understanding of handwriting recognition issues. If you
need more information on this subject, you should read Chapter 9, “Recognition.”
About Localization 20
The goal of localization functions is to let you set up applications so you can build
versions in different languages without changing the source files.
There are two basic approaches to localization:
■ You can fully localize your application at compile time, replacing objects in
English with objects in other languages. This is discussed in “Defining
Language at Compile Time” (page 20-3).
■ You can check preferences that the user sets to indicate preferred formats for
output of dates and currency amounts. The next section discusses these user
settings. “Determining Language at Run Time” (page 20-6) discusses this and
related issues.
The Locale Panel and the International Frame 20
The Locale panel lets a user tell the Newton device the conventions that should be
used to interpret input and display information. The user can specify values for the
country, keyboard type, and paper size in this panel, which is shown in Figure 20-1.
The system stores the Locale panel settings in the International Frame.

[p. 20-2]
Figure 20-1 The Locale settings in Preferences
The most important of these settings is the Country pop-up menu. Every Newton
device contains a number of frames for tailoring the system’s responses to match
the conventions of a specified location. These frames are called locale bundles. At
any time, one and only one of these locale bundles is active; that is called the active
locale bundle. The user can change the active locale bundle by using the Country
pop-up menu from the Locale panel.
The values in a locale bundle specify a variety of items, such as locally popular
formats for displaying currency values and other numbers.
Each Newton device may contain different locale bundles:
■ Every Newton device contains locale bundles in its ROM, which vary depending
on what ROM the device has. For example, the German version of the Newton
MessagePad does not have the same built-in locale bundles as the English
version.
■ Applications can add locale bundles to provide locale settings for additional
countries, or to override built-in locale bundles. For information on how to do
this, see “Adding a New Bundle to the System” (page 20-8).
Locale and ROM Version 20
Newton devices are sold with ROMs in different versions, such as an English ROM
and a German ROM. However, it is the active locale, rather than the ROM version,
that controls localized information.
How Locale Affects Recognition 20
As you change settings in the Locale panel, the set of dictionaries used for word
recognition does not change. However, altering the locale changes the set of
system lexical dictionaries and change the recognizable formats for dates, times,
and numbers.
For entering dates, times, and numbers, you can think of the entry process as
consisting of three stages:
■ Recognizing the handwriting. This uses the recognition lexical dictionaries.
■ Understanding what the recognized text means. This uses the system lexical
dictionaries.

[p. 20-3]
■ Displaying the text. This uses the date, time, and number formatting attributes of
the active locale bundle.
The recognition lexical dictionaries need to be, and are, most tolerant. Because
the formats specified in these dictionaries are more loosely defined, you can actually
combine the different formats being used in different countries. These dictionaries
accept constructs such as “77/34/56”, a string that doesn't make much sense.
The system lexical dictionaries are used to interpret (that is, parse) recognized text,
so they need to be more strict about accepted formats. For example, if given the
string “12/10/96”, the parser needs to know whether the user means that to represent
December 10 or October 12. The system lexical dictionaries impose these restrictions,
and are local-specific.
For more information about dictionary-based recognition, see Chapter 9,
“Recognition.”
Using the Localization Features of the Newton 20
This section describes how to localize your applications using the built-in features
of the Newton.
Defining Language at Compile Time 20
You can write an application so that the language used in strings and other objects
is determined at compile time. There are essentially three parts to doing this:
■ You define objects called localization frames that define the objects for
different languages. “Defining a Localization Frame” (page 20-4) discusses how
to do this.
■ You use the LocObj function in place of using the language-dependent object
directly. “Using LocObj to Reference Localized Objects” (page 20-4) discusses
how to do this.
■ You define the language for a build by using the Project Settings item in the
Project menu. See the Newton Toolkit User’s Guide for information on
project settings.
When you do this, you may also want to build strings from components and
measuring the lengths of strings at compile time so that you can arrange your
displays. “Use ParamStr Rather Than “&” and “&&” Concatenation” (page 20-5)
and “Measuring String Widths at Compile Time” (page 20-6) discuss how to do
those tasks.

[p. 20-4]
Defining a Localization Frame 20
You define the alternative language frames with the SetLocalizationFrame
function in a text file included in the project. Here is an example:
SetLocalizationFrame({
Swedish: {
find: {
searchFor:
"Söker efter ^0…", // "Searching for ^0…"
. . .}},
French: {
find: {
searchFor:
"Recherche dans ^0…",// "Searching for ^0…"
. . .}}
});
When the Language setting in the Project Settings dialog box is English, NTK uses
the string included in the code itself (“Searching for name”). When the Language
setting is Swedish, NTK looks for the string contained in the slot
Swedish.find.searchFor in the language frame.
You can place other kinds of objects in localization frames. For example, suppose
that you have an integer value that varies by language:
SetLocalizationFrame({
French: {
languageInt: 1,
},
Swedish: {
languageInt: 2,
},
German: {
languageInt: 3.
}
});
To avoid name collisions, it’s a good idea to use at least one extra naming level,
such as in the first example, which uses find. You can set up data objects in as
complex a hierarchy as you need within the language frame.
Using LocObj to Reference Localized Objects 20
The LocObj function takes two parameters:
■ A string or other object; this is used in the English-language version of the
application.

[p. 20-5]
■ A frames path the compiler uses to find the alternative object when the
Language setting in the Project Settings dialog box is for anything other than
English. You should avoid having reserved words in the path—refer to Appendix
A of The NewtonScript Programming Language for a complete list of reserved
words in NewtonScript.
If you display a message while searching for an object, for example, you can set up
the message for any language by wrapping the string in the LocObj function:
msg := LocObj("Searching for ^0…", 'find.searchfor)
When an English-language version of the application is compiled, the LocObj
function simply returns its first argument; this implementation helps keep code
readable by allowing you to use English strings in your code. For non-English
versions of the application, the LocObj function uses the value of the language
slot in NTK Package Settings and the path expression passed as its second
argument to return the appropriate object from the localization frame.
As another example, an application that is not localized might provide user feedback
by passing the string "Not found." to the SetStatus function, as in the
following code fragment:
:SetStatus("Not found.");
The localized version of the same code uses the LocObj function to return a path
expression based on the 'find.nope argument and the language for which the
application is compiled. The SetStatus function then uses this path expression
to reference the localized string. Because the LocObj function returns this path
expression as its result, the argument to SetStatus can be “wrapped” in a call to
the LocObj function, as in the following line of code:
:SetStatus( LocObj("Not found", 'find.nope) );
The object passed to the LocObj method doesn’t have to be a string; it can be an
array or an immediate value.
The path expression that references the object must be unique across the entire
system. Thus, to avoid name collisions, it’s recommended that you use additional
naming levels based on your application symbol; for example,
'myApp.find.nope introduces a third naming level to the path expression.
Use ParamStr Rather Than “&” and “&&” Concatenation 20
While it is often convenient to use the ampersand string concatenators & and &&,
the ParamStr function provides a much more flexible and powerful way to
parameterize the construction of strings, which helps you customize your strings
for different languages by, for example, varying word order.

[p. 20-6]
Measuring String Widths at Compile Time 20
When the size of a screen element depends on the size of associated text, you can
use the MeasureString function to determine, at compile time, how big to make
the screen element. If you want to determine the size at runtime, use
StrFontWidth.
You could establish the width of the search message, for example, by using
MeasureString and LocObj together.
MeasureString(LocObj("What is your name?",
'find.nameQ), simpleFont12);
At compile time, the MeasureString call is replaced with a constant as long as
the arguments to MeasureString are also constant. (LocObj produces a
constant result at compile time.) You could access the width at run time from the
view’s ViewDrawScript method with this function:
func()
begin
local newBounds := deepClone(viewBounds);
newBounds.right := newBounds.left +
MeasureString("This is a string", simpleFont12);
SetValue(self, 'viewBounds, newBounds);
end
Determining Language at Run Time 20
You can determine the language at run time, and your program can use that
information to modify its behavior.
There are two ways to determine the current language:
■ Examine the active locale bundle. You can also add new locale bundles to give
the user new locale options and can set the locale from within your program.
The sections that follow discuss how to examine the active locale bundle.
■ Use the GetLanguageEnvironment function to find out the native language
for which the ROMs on the Newton device are implemented.
Note that you need to decide which of these methods your application should use
in order to determine its behavior.
Examining the Active Locale Bundle 20
The global function GetLocale returns the active locale bundle, which is the
locale bundle that the Country pop-up is currently set to. Use this function rather
than accessing the frame directly.

[p. 20-7]
For example:
activeLocale:=GetLocale();
Once you’ve obtained a bundle, you can examine it to see how your application
should interpret user input or display output.
See “Contents of a Locale Bundle” (page 17-1) in Newton Programmer’s
Reference for information on the slots of a locale bundle.
Changing Locale Settings 20
You cannot change settings in the active locale bundle. To change locale settings,
you need to create a new locale bundle that has the values you want and make it the
active locale. This is called a custom locale bundle. See the next section for
information on how to create on of those.
Creating a Custom Locale Bundle 20
Every custom locale bundle has a _proto slot that references another locale
bundle. To create your application’s custom locale bundle, use the FindLocale
function to get the frame to be referenced by your custom locale bundle’s
_proto slot.
IMPORTANT
Your custom bundle’s _proto slot must ultimately reference a
system-supplied locale bundle. That does not have to be direct—
you can reference a custom bundle that you know references a
system-supplied bundle, for example. ▲
Your custom locale bundle is simply a frame that includes this _proto reference
and any additional slots you wish to define to override the values of those inherited
from the prototype. Your custom locale bundle should look like the code in the
following example:
usLocaleBundle := FindLocale('usa);
myLocaleBundle :=
{
_proto: usLocaleBundle,
// add slots to be modified
title: "myLocaleBundle:PIEDTS",
localeSym: '|myLocaleBundle:PIEDTS|,
};
The FindLocale function accepts as its argument a symbol specifying the locale
bundle it is to return. This function returns the locale bundle that has this value in
its localeSym slot.

[p. 20-8]
In the preceding code example the myLocaleBundle frame is based on the U.S.
locale bundle. It gives a new title and localeSym value, as it must, but
implements no functional changes to the locale. To make changes to the locale
bundle, you can add your own slots in place of the comment that says
// add slots to be modified
Your custom locale bundle must have a localeSym slot of its own, as well as a
title slot that gives the string that you want to appear in the Country pop-up
menu. Since there can’t be another locale bundle in the system with the same
symbol as your new bundle, and shouldn’t be one with the same title, be careful to
avoid name clashes when creating your bundle’s title and localeSym values.
The problems associated with creating a unique name string for a locale bundle are
similar to those you might encounter when creating a name for a soup; for
suggestions regarding the creation of unique name strings, see “Naming Soups”
(page 11-32). Basically, you should incorporate your developer or application
symbol in the bundle’s title and symbol slots.
Adding a New Bundle to the System 20
Once you have created a locale bundle, you need to make it available to the system
by using the AddLocale function. The following code sample shows how to pass
the previously created locale bundle myLocaleBundle to this function:
Call kAddLocaleFunc with (myLocaleBundle);
(You call this function in this way because it is a platform file function.)
If the localeSym slot in myLocaleBundle is not unique, the new locale
overrides the existing locale with the same symbol. You can override a built-in
locale bundle.
Removing a Locale Bundle 20
To remove the custom locale bundle you have installed use the system-supplied
RemoveLocale function.
As with any shared data, the appropriate time to remove your locale bundle is left
up to you because it can be difficult to determine whether other applications are
using a bundle. Even if your own application is the only one using the custom
locale bundle, it can be difficult to decide whether to remove it. You wouldn’t
necessarily want to install it every time the application opened and remove it every
time the application closed.
If you remove the active locale bundle, RemoveLocale makes one of the built-in
locales the active locale; the locale it chooses depends on the ROM version. If your
application makes a new bundle active, you may want to save the symbol of the
previously active bundle, so that you can reset the value before you remove your
locale bundle.

[p. 20-9]
The RemoveLocale function accepts as its argument a symbol specifying the
locale bundle it is to remove. The following code shows how to pass the locale
bundle’s symbol to this function:
RemoveLocale('|myLocaleBundle:PIEDTS|);
Changing the Active Locale 20
The SetLocale function searches for a specified locale bundle and makes that
bundle the active locale bundle. This is equivalent to the user setting the Country
value from the Country pop-up menu, and overrides the user’s action. You should,
therefore, save the previous setting and reset it when you finish using your locale.
This function accepts as its argument a symbol identifying the bundle to install.
The following code example shows how to use the SetLocale function to install
the custom locale frame created in “Defining a Localization Frame” (page 20-4):
SetLocale('|myLocaleBundle:PIEDTS|);
Using a Localized Country Name 20
When the name of a country is stored in a soup, the program that stores it should
call SetCountryClass on the name string. That function sets the string to a
class that represents the country so that if the soup entry is read on a Newton with a
different ROM, a program can use GetCountryEntry to get the name of the
country in that ROM’s language. See “Obtaining Information About a City or
Country” (page 19-28) for information on using GetCountryEntry.
Summary: Customizing Locale 20
The following code sample summarizes the information discussed in the
preceding sections:
// get a bundle to use as a proto
usLocaleBundle := FindLocale('usa);
// define your custom locale bundle
myLocaleBundle :=
{
_proto: usLocaleBundle,
// add slots to be modified here
title: "myLocaleBundle:PIEDTS",
localeSym: '|myLocaleBundle:PIEDTS|,
}
// add myLocaleBundle to the system
AddLocale(myLocaleBundle);

[p. 20-10]
//save the current locale setting
previousLocale:=GetLocale().localeSym;
//install myLocaleBundle as the active locale bundle
SetLocale('|myLocaleBundle:PIEDTS|);
//reset the previous locale setting
SetLocale(previousLocale);
//remove your locale
RemoveLocale('|myLocaleBundle:PIEDTS|);
Localized Output 20
Your application should employ locale-specific user preferences to customize its
handling of numbers, dates, and times. In addition to information available from
the active locale bundle, your application should use the utility functions described
here to display localized strings representing dates, times, and monetary values.
Date and Time Values 20
The Newton system deals with dates and times as either the number of minutes
since midnight, January 1, 1904 or the number of seconds since midnight, January
1, 1993. Those functions are listed in “System Clock Functions” (page 20-15) in
this manual and detailed in “System Clock Functions” (page 17-20) in Newton
Programmer’s Reference.
Obviously, you generally need date and time values in formatted strings that the
user can enter or read. The system has several ways of helping you get these strings:
■ Some functions use the current locale setting to determine the proper format
■ Some functions take a format specification as a parameter; in this case, some of
the output (such as the words used for days of the week) are still determined by
the locale setting)
■ Some functions convert system clock values to and from date frames that have
the pieces of date and time information broken into individual slots
Some parts of the strings returned are always determined by the locale bundle. In
particular, the active locale bundle determines:
■ The order in which date elements appear
■ The delimiters that separate the various elements of the date or time string
■ Words used for months and days of the week
Times always appear in hour/minute/seconds order, although you can use format specifications to vary the display of individual elements and delimiters in the time string.

[p. 20-11]
Functions that Use the Locale Setting To Determine Format 20
These functions are quite simple. You pass in a system clock value or a string, and
the function uses the date and time format information in the current locale bundle
to produce a string or a system clock value. Here are the functions of this type:
DateNTime(time)
HourMinute(time)
ShortDate(time)
StringToDate(dateString)
StringToTime(timeString)
For example:
DateNTime(Time());
Depending on the locale, this might return the string:
"04/17/1996 10:53am"
See the Newton Programmer’s Reference for more information on these functions.
Functions that Take Format Specifications 20
These functions take a time value and a string format specification and return a
string formatted accordingly:
LongDateStr(time, dateStrSpec)
ShortDateStr(time, dateStrSpec)
TimeStr(time, timeStrSpec)
You can pass three kinds of format specifications:
■ You can use one of the pre-defined format specifications in
ROM_dateTimeStrSpecs
■ You can use the GetDateStringSpec function to create a new format
specification
■ You can use the kIncludeAllElements constant, which tells the functions
to use the format in the active locale
In all cases, the active locale bundle determines certain features of date and time
strings, specifically the order of elements and the separators used.
Using Formats from ROM_dateTimeStrSpecs 20
For commonly used format specifications, the system defines formats that can be
passed directly to the functions that accept format specifications. These formats are
stored in ROM_dateTimeStrSpecs. See Table 17-5 (page 17-12) in Newton
Programmer’s Reference for the list of available formats.

[p. 20-12]
To use one of these values, access the appropriate slot by dereferencing
ROM_dateTimeStrSpecs with a dot operator, as in the following example:
LongDateStr(Time(),ROM_datetimestrspecs.longDateStrSpec);
Using these predefined format specifications also saves the trouble of defining them
at compile time and initializing slots with the compile-time variables at run time.
Format specifications available from the ROM_dateTimeStrSpecs object are
listed in “System-Defined Format Specifications” (page 17-11) in Newton
Programmer’s Reference
Using GetDateStringSpec 20
A date or time format specification is an array, the elements of which are
themselves two-element arrays. The first element in each two-element array is a
constant specifying the item to display. The second element is a constant specifying
the format in which to display that item.
The complete set of constants is listed in “Constants to Create Your Own
Specification” (page 17-13) in Newton Programmer’s Reference.
For example, the two-element array [kElementDayOfWeek, kFormatAbbr]
specifies that the day in a date string is to be displayed in abbreviated format, such
as “Wed”. On the other hand, the two-element array [kElementDayOfWeek,
kFormatLong] specifies that the day of the week is to be displayed in long
format, such as “Wednesday”.
The following code example uses system-supplied constants to build an array of
[element, format] pairs specifying the output of a date string. This array is
supplied as the argument to the GetDateStringSpec function, which returns the
format specification passed to the LongDateStr function. The LongDateStr
function returns a string with the current time (returned by the Time function)
formatted as specified by the format specification:
// at compile time, define my array of
// element and format pairs
DefConst('myArray,
[
[kElementYear, kFormatNumeric],// year
[kElementDay, kFormatNumeric],// day of month
[kElementMonth, kFormatLong],// name of month
[kElementDayOfWeek, kFormatLong]// day of week
]);
// create the formatSpec
// this spec returns a string such as “February 1, 1994”
DefConst('kmyDateSpec, GetDateStringSpec(myArray));

[p. 20-13]
// get the current time
theTime:= Time();
// pass the time and the format to LongDateStr
LongDateStr(theTime,kmyDateSpec);
This example is deliberately verbose for purposes of illustrating how to build a
format specification array.
The kIncludeAllElements Constant 20
If you want to use the default format for time or date strings as specified by the
active locale bundle, you can pass the kIncludeAllElements constant to the
functions LongDateStr, ShortDateStr, and TimeStr. You’ll get the results
summarized inTable 20-1.
Currency Values 20
Currency strings reflect localized formatting characteristics that distinguish them
from other number strings. They
■ typically display a prefix or suffix indicating their denomination
■ may require an additional prefix and/or suffix that indicates whether the amount
is negative.
Currency strings must also adhere to regional conventions for
■ grouping numbers
■ the delimiter that indicates these groupings
■ the character that represents the decimal point
These values are stored in a frame in the active locale bundle’s numberFormat slot.
For example, the currencyPrefix slot stores the value "$" for the U.S. locale
and "£" for the United Kingdom locale, while in the French Canadian locale, the
currencyPrefix slot has no value and the currencySuffix slot stores the
value "$".
Table 20-1 Using the kIncludeAllElements constant
Function Format of output
LongDateStr day of week, month, day, year in locale’s default format
ShortDateStr year, month, day in locale’s default short date format
TimeStr hour, minute, second, AM/PM, and suffix

[p. 20-14]
Summary of Localization Functions 20
This section categorizes the date, time, locale, and utility functions in this chapter
according to task.
Compile-Time Functions 20
These functions allow you to build an application for various language environments.
LocObj(obj, pathexpr)
MeasureString(str, fontSpec)
Locale Functions 20
These functions manipulate locale bundles:
AddLocale(theLocaleBundle) // platform file function
FindLocale(locSymbol) // platform file function
GetLocale()
RemoveLocale(locSymbol) // platform file function
SetLocale(locSymbol)
SetLocalizationFrame(frame)
Date and Time Functions 20
These functions return date or time information from the system clock. They are
grouped into two categories: those that return formatted strings and those that do not.
Formatted Date/Time Functions 20
These functions return formatted date or time strings. Some of the functions in this
list format the string according to a format specification supplied as one of their
arguments; others format the string according to values stored in the active locale
bundle. See the descriptions of individual functions for more information.
DateNTime(time)
HourMinute(time)
LongDateStr(time, dateStrSpec)
ShortDate(time)
ShortDateStr(time, dateStrSpec)
StringToDate(dateString)
StringToDateFrame(str)

[p. 20-15]
StringToTime(timeString)
TimeStr(time, timeStrSpec)
Date Frame Functions 20
These functions convert system clock values to or from date frames. A system
clock value is an integer giving the number of minutes since midnight, January 1,
1904 or the number of seconds since midnight, January 1, 1993; a date frame has
slots with day, date, year, and so on. See Table 17-8 (page 17-27) in Newton
Programmer’s Reference for details of a date frame.
Date(time)
DateFromSeconds(timeInSeconds)
TotalMinutes(dateFrame)
TotalSeconds(dateFrame)
System Clock Functions 20
These functions get and set system clock values, and convert those values between
seconds and minutes.
IncrementMonth(time, numMonths)
SetTime(time)
SetTimeInSeconds(time)
Ticks()
Time()
TimeInSeconds()
TimeInSecondsToTime(seconds)
TimeToTimeInSeconds(minutes, extraSeconds)
Utility Functions 20
These functions perform tasks related to the presentation of data in regionalized
formats.
GetDateStringSpec(formatArray)
GetLanguageEnvironment() // platform file function
IsValidDate(date)
SetCountryClass(countryName)

About Routing 21-1
