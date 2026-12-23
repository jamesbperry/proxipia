# Newton Programmer's Reference 2.0, Chapter 17: Localizing Newton Applications Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 17-1]
This chapter describes the facilities the Newton system includes for
        localizing applications.

Constants and Data Structures
        Localization information is stored in a specialized data structure called a
        locale bundle. The slots of a locale bundle are described in the next section.
        The Newton system provides constants that specify the format of date and
        time strings. These constants are described in “Date and Time Format
        Specifications” (page 17-11).

        Contents of a Locale Bundle
        This section shows the slots of a locale bundle that you can access. Slots not
        described here are for internal use; you should not change their values or
        write your application to depend on their contents or existence.

[p. 17-2]
String Slots
This section describes slots in the locale bundle that are used to display
locale-specific strings. The strings stored in these slots vary according to the
locale.
Your application can reference these slots directly to use the strings stored
here as labels for text or fields. (See “GetLocale” (page 17-19) for how to get
the current locale bundle.) You should never set the values of these slots
directly except in your own custom locale bundle.
postalCodeLabel
               A string used to label postal codes. For example, the
               built-in Names application uses this slot to display the
               string "Zip Code" in the U.S. locale and the string
               "Post Code" in the Australia locale.
longOrdinals   An array of strings intended to label items ordinally; for
               example, "First", "Second" and so on. This is not
               currently used by the system.
shortOrdinals An array of short strings intended to label items
               ordinally; for example, "1st", "2nd" and so on. This is
               not currently used by the system.
distanceLabel The string used to label distances. For example, this
               value is "miles" in the U.S. locale and "kilometers"
               in the Canadian locale.
distanceLabelShort
               The short version of the string used to label distances.
               For example, this value is "km", as opposed to the
               corresponding distanceLabelLong value of
               "kilometers".
title          A string that identifies this bundle in the Country
               pop-up menu in the Locale preference panel. You can
               also pass this string to locale functions such as
               SetLocale. This may change in the future, however so
               you should use the locale symbol to identify locale
               bundles.

[p. 17-3]
regionLabel           The string used to label regions. For example, this value
                      is "State" in the U.S. locale and "Province" in the
                      Canada locale.
cityLabel             The string used to label cities. For example, this value is
                      "City" in the U.S. locale and "Town" in the United
                      Kingdom locale.

Date Strings
These slots contain strings used by the system in the textual representation of
various date values. The strings stored in these slots vary according to the
locale.
Rather than using these values directly, you generally would employ the
appropriate dateTimeStrSpec to format the output of functions that
return date information. However, your application can reference these slots
directly to use the strings stored here as labels for text or fields in your
application. You should never set the values of these slots directly except in
your own custom locale bundle.
longDateFormat The frame containing strings for the textual
               representation of the elements of the long (verbose) date
               format. This frame contains the slots shown in
               Table 17-1 (page 17-4).
shortDateFormat
                      The frame containing strings for the textual
                      representation of the elements of all date strings other
                      than those in the longDateFormat format. This frame
                      contains the slots shown in Table 17-2 (page 17-6).

[p. 17-4]
Table 17-1      LongDateFormat slots

Slot Name                Description
longDofWeek              An array of strings representing full names of the
                         days of the week; for example, "Sunday",
                         "Monday", "Tuesday", and so on.
abbrDofWeek              An array of strings representing abbreviated names
                         of the days of the week; for example, "Sun",
                         "Mon", "Tue", and so on.
terseDofWeek             An array of strings representing shorter
                         abbreviations of names of days than are specified in
                         the abbrDofWeek slot; for example, "Su", "Mo",
                         "Tu", and so on.
shortDofWeek             An array of strings representing single-letter
                         abbreviations of names of the days of the week; for
                         example, "S", "M", "T", and so on.
longMonth                An array of strings representing full-text names of
                         the months of the year; for example, "January",
                         "February", "March", and so on.
abbrMonth                An array of strings representing abbreviated names
                         of the months of the year; for example, "Jan",
                         "Feb", "Mar" and so on.
longDateOrder            A dateTimeStrSpec value describing the order in
                         which the elements of a long date are to appear; for
                         example, month/day/year ("January 31,
                         1994") as opposed to day/month/year ("31
                         January 1994").

[p. 17-5]
Table 17-1      LongDateFormat slots (continued)

Slot Name                Description
longDateDelim            An array of strings that represents the character
                         separating the elements in the textual representation
                         of a long date string; for example, the string ", "
                         (comma-space) used in the long date string
                         "January 31, 1994".
                         The system automatically selects a delimiter from
                         this array according to the relative positions of the
                         string elements to be separated. The 0th array
                         element precedes the date string; the first element
                         specifies the delimiter to be placed between the first
                         and second elements in the date string; the second
                         element in the array specifies the delimiter used to
                         separate the second and third elements in the date
                         string; and so on.

[p. 17-6]
Table 17-2      ShortDateFormat slots

Slot Name                 Description
shortDateOrder            A dateTimeStrSpec value describing the order in
                          which the elements of a short date are to appear; for
                          example, day/month/year ("31/1/94") as opposed
                          to month/day/year ("1/31/94").
shortDateDelim            An array of strings that represents the character
                          separating the elements in the textual representation
                          of a short date string; for example, the string "/"
                          (forward slash) used in the short date string "1/31/
                          94".
                          The system automatically selects a delimiter from
                          this array according to the relative positions of the
                          string elements to be separated. The 0th array
                          element precedes the date string; the first element
                          specifies the delimiter to be placed between the first
                          and second elements in the date string; the second
                          element in the array specifies the delimiter used to
                          separate the second and third elements in the date
                          string; and so on.
dayLeadingZ               A value of kLeadZero specifies that a leading zero
                          is to be prefixed to representations of single-digit day
                          values in short dates; for example, the 0 in 11/01/
                          94. A value of kNoLeadZero suppresses the use of
                          the leading zero prefix.
monthLeadingZ             A value of kLeadZero specifies that a leading zero
                          is to be prefixed to representations of single-digit
                          month values in short dates; for example, the 0 in
                          01/11/94. A value of kNoLeadZero suppresses the
                          use of the leading zero prefix.
yearLeadingZ              A value of kLeadZero specifies that a leading zero
                          is to be prefixed to representations of single-digit
                          year values in short dates; for example, the 0 in 12/
                          12/04. A value of kNoLeadZero suppresses the use
                          of the leading zero prefix.

[p. 17-7]
Time Strings
These slots contain strings used by the system in the textual representation of
various time values. The strings stored in these slots vary according to the
locale.
Rather than using these values directly, you generally would use the
appropriate dateTimeStrSpec to format the output of functions that
return time information.
You should never set the values of these slots directly except in your own
custom locale bundle.
timeFormat            The frame containing strings for the textual
                      representation of the elements of time formats.
This frame contains the slots shown in Table 17-3.

Table 17-3      TimeFormat Slots

Slot Name                 Description
timeSepStr1               The string that represents the character separating
                          the first and second elements in the textual
                          representation of a time string; for example, the
                          string "." (period) used in the time string
                          "23.59:59".
timeSepStr2               The string that represents the character separating
                          the second and third elements in the textual
                          representation of a time string; for example, the
                          string ":" (colon) used in the time string
                          "23.59:59".
morningStr                The string for annotating times from midnight to just
                          before noon for a 12-hour clock cycle; for example,
                          the string " am" (space-am) used in the time string
                          "8:00 am".
eveningStr                The string for annotating times from noon to just
                          before midnight for a 12-hour clock cycle; for
                          example, the string " pm" (space-pm) used in the
                          time string "8:00 pm".

[p. 17-8]
Table 17-3      TimeFormat Slots (continued)

Slot Name                 Description
suffixStr                 The string used as a suffix for textual representations
                          of times for a 24-hour clock cycle. This slot is not
                          currently used by the MessagePad; however, it might
                          contain, for example, the string " GMT" to indicate
                          the use of Greenwich Mean Time.
hourLeadingZ              A value of kLeadZero specifies that a leading zero
                          is to be prefixed to representations of single-digit
                          hour values. A value of kNoLeadZero suppresses
                          the use of the leading zero prefix.
minuteLeadingZ            A value of kLeadZero specifies that a zero is to be
                          prefixed to representations of single-digit minute
                          values. A value of kNoLeadZero suppresses the use
                          of the leading zero prefix.
secondLeadingZ            A value of kLeadZero specifies that a zero is to be
                          prefixed to representations of single-digit second
                          values. A value of kNoLeadZero suppresses the use
                          of the leading zero prefix.
timeCycle                 A value of kCycle12 specifies the use of a
                          twelve-hour clock cycle; the value kCycle24
                          specifies the use of a 24-hour clock cycle.
midNightForm              The value kUseHourZero specifies the
                          representation of midnight as the numeric string
                          "00:00".
                          The value kUseHour12 specifies the representation
                          of midnight as the numeric string "12:00".
                          The value kUseHour24 specifies the representation
                          of midnight as the numeric string "24:00".
noonForm                  The only valid value is kUseHour12, which specifies
                          the representation of noon as the numeric string
                          "12:00".

[p. 17-9]
Numeric Strings
These slots contain strings used by the system in the formatting the text of
various numeric values. The strings stored in these slots vary according to
the locale.
You should never set the values of these slots directly except in your own
custom locale bundle.
numberformat          The frame containing strings for the textual
                      representation of the elements of numeric formats. This
                      frame contains the slots shown in Table 17-4.

Table 17-4      NumberFormat Slots

Slot Name                  Description
decimalpoint               The string that represents the decimal character in
                           the textual representation of a numeric string; for
                           example, the string "." (period) used in the
                           currency string "$123.45".
groupSepStr                The string that represents the character separating
                           the groupings of numbers in the textual
                           representation of a numeric string; for example, the
                           string "," (comma) used in the numeric string
                           "1,234".
groupWidth                 The number of characters in each grouping of
                           numeric characters separated by the groupSepStr
                           character; for example, the string "123,456,789"
                           is separated in groups of three.
minusPrefix                The string used as a prefix for textual
                           representations of negative numbers; for example,
                           the minus sign (-) in the string "-123".
minusSuffix                The string used as a suffix for textual
                           representations of negative numbers; for example,
                           the minus sign (-) in the string "123-".

[p. 17-10]
Table 17-4      NumberFormat Slots (continued)

Slot Name                  Description
currencyPrefix             The string used as a prefix for textual
                           representations of currency values; for example, the
                           dollar sign ($) in the string "$123".
currencySuffix             The string used as a suffix for textual
                           representations of currency values; for example, the
                           dollar sign ($) in the string "123$", as used for the
                           locale Canada (French locale).
decimalLeadingZ            A value of kLeadZero specifies that a zero is to be
                           prefixed to representations of single-digit decimal
                           values; for example, the 0 in the string "$0.12". A
                           value of kNoLeadZero suppresses the use of the
                           leading zero prefix.

Other Slots in Locale Bundles
The following slots are also contained in locale bundles:
_proto                The locale bundle from which this frame inherits
                      default attributes. Not all built-in locale bundles have
                      this slot, but all locale bundles that you define must
                      have it.
distanceMeasure
                      The unit of measure for distances. For example, this
                      value is miles in the U.S. locale and kilometers in
                      the Canadian locale. The built-in Time Zones
                      application employs this value to display the distance
                      between two cities in a format appropriate to the user’s
                      locale; your application can use it also.
localeSym             A symbol that uniquely identifies the locale. You must
                      have this slot in any locale bundle that you define. Use
                      this symbol to identify this locale bundle in calls to
                      locale functions such as SetLocale.
firstDayofWeek This integer value, ranging from 0 to 6, specifies the
               starting day of the week: 0 represents Sunday, 1

[p. 17-11]
represents Monday, and so on. This information is used
               by, for example, clMonthView.
postalCodeNumeric
               Has the value true if postal code field accepts numeric
               input only; for example, in the U.S. locale, postal codes
               do not include alphabetic characters.
wordBreakTable For internal use; the word-selection table used to find
               word boundaries when selecting words.
lineBreakTable For internal use; the word-selection table used to find
               word boundaries when breaking lines of text.
defaultPaperSize
               Specifies the default paper size to used when formatting
               pages for printing and faxing; valid values are
               'eightByEleven and 'a4.
keycodeMapping Specifies the Macintosh-style 'kchr' resource that
               maps keys on the floating keyboard to appropriate
               keycodes used for input via keyboard to map codes to
               characters.

Date and Time Format Specifications
Many of the functions in “Formatted Date/Time Functions” (page 17-22)
take a format specification as a parameter. You can use the pre-defined
format specifications included in the system (described in “System-Defined
Format Specifications” (page 17-11) or create your own using the constants
described in “Constants to Create Your Own Specification” (page 17-13) and
the function GetDateStringSpec.
Note that the locale changes the separators and order of elements for dates
and times even when you specify a format.

System-Defined Format Specifications
The system provides a set of date and time format specifications you can use.
They are stored in the ROM_dateTimeStrSpecs global. Table 17-5 shows
the slots of this global.

[p. 17-12]
Table 17-5       Format specifications in ROM_dateTimeStrSpecs global

Slot                                Note    Example of format
longDateStrSpec                     *      Wednesday, July 22, 1992
abbrDateStrSpec                     1      Wed, Jul 22, 1992
yearMonthDayStrSpec                 1      July 22, 1992
yearMonthStrSpec                    1      July 1992
dayStrSpec                          1      Wed, Jul 22
monthDayStrSpec                     1      July 22
numericDateStrSpec                  †      7/22/92
numericMDStrSpec                    2      7/22
numericYearStrSpec                  1,2    1992
longMonthStrSpec                    1      July
abbrMonthStrSpec                    1      Jul
numericDayStrSpec                   1,2    22
longDayOfWeekStrSpec                1      Wednesday
abbrDayOfWeekStrSpec                1      Wed
longTimeStrSpec                     ‡      10:40:59 AM
shortTimeStrSpec                    3      10:40 AM
shortestTimeStrSpec                 3      10:40
hourStrSpec                         3      10
minuteStrSpec                       3      40
secondStrSpec                       3      59
*   Argument to LongDateStr function
†   Argument to ShortDateStr function
‡   Argument to TimeStr function

[p. 17-13]
Constants to Create Your Own Specification
           This section shows the system-supplied constants available for specifying the
           elements and formats of date and time strings.
           The system-supplied constants for specifying the elements of date and time
           strings are listed in Table 17-6. These are paired with the format constants in
           Table 17-7 (page 17-15).

           Table 17-6      Elements of date strings

Constant                    Notes
kElementNothing             Prints nothing.
kElementDayOfWeek           Gives the day of the week, using the strings given in the
                            LongDateFormat slot of the active locale bundle. The slot
                            used depends on the value paired with it:
                            If paired with kformatshort, it uses
                            LongDateFormat.shortdofweek. If
                            LongDateFormat.shortdofweek is undefined then
                            LongDateFormat.tersedofweek is used.
                            If paired with kformatterse, it uses
                            LongDateFormat.tersedofweek. If
                            LongDateFormat.tersedofweek is undefined then
                            LongDateFormat.abbrdofweek is used.
                            If paired with kformataddr, it uses
                            LongDateFormat.abbrdofweek. If
                            LongDateFormat.abbrdofweek is undefined then
                            LongDateFormat.longdofweek is used.
                            If paired with kformatlong, it uses
                            LongDateFormat.longdofweek.

[p. 17-14]
Table 17-6      Elements of date strings (continued)

Constant                    Notes
kElementDay                 Gives the date of the month.
                            Can only be paired with kFormatNumeric.
                            If less than 10, the system checks in the active locale for
                            longdateformat.leadingZ or
                            shortdateformat.leadingZ to see if there should be a
                            leading zero.
kElementMonth               Gives the month, using the strings given in the
                            LongDateFormat slot of the active locale bundle. The slot
                            used depends on the value paired with it:
                            If paired with kformatshort, it uses
                            LongDateFormat.shortmonth. Currently in U.S. locale,
                            this has the same behavior as kformatabbr because
                            shortmonth is not defined in the U.S. locale bundle.
                            If paired with kformatterse, it uses
                            LongDateFormat.tersemonth. Currently in the U.S. locale
                            this has the same behavior as kformatabbr because the terse
                            month not defined in the U.S. locale bundle.
                            If paired with kformatabbr, it uses
                            LongDateFormat.abbrmonth.
                            If paired with kformatlong, it uses
                            LongDateFormat.longmonth.
                            If paired with kformatnumeric, it uses the numbers 1
                            through 12.
                            If the month number is less than 10, the system checks
                            ShortDateFormat.monthLeadingZ to see if a leading zero
                            should be used.

[p. 17-15]
Table 17-6      Elements of date strings (continued)

Constant                    Notes
kElementYear                Gives the year. The format paired with this is ignored.
                            If used used with LongDateStr, the full four digits
                            representing the year are included in the resulting string.
                            If used with ShortDateStr, then
                            LocaleBundle.ShortDateFormat.yearleading is
                            checked to see if the first two digits should be dropped.
kElementHour                Gives the hour. The format paired with this is ignored.
kElementMinute              Gives the minute. The format paired with this is ignored.
kElementSecond              Gives the second. The format paired with this is ignored.
kElementAMPM                Specifies “AM”, “PM”
kElementSuffix              Gives a 24-hour clock indicator, such as “GMT”
kIncludeAllElements         Includes the day name, month, day, and year, such as
                            Wednesday July 24, 1996.

           Table 17-7      Formats for date and time string elements

           Constant                   Element of string                Example of display
           kFormatLong                full-length                      “Wednesday”
           kFormatAbbr                abbreviated                      “Wed”
           kFormatTerse               shortened abbreviation           “We”
           kFormatShort               single-letter                    “W”
           kFormatNumeric             numeral                          “1994”
           kFormatDefault             Default from active
                                      locale bundle

[p. 17-16]
Localization Function Reference
        These functions are used for localizing Newton applications.

        Compile-Time Functions
        These functions allow you to build an application for various language
        environments. “GetDateStringSpec” (page 17-29), which is listed with the
        utility functions, is also a compile-time function.

        LocObj
        LocObj(obj, pathexpr)
        Returns the object specified by the obj parameter or, if the Language setting
        in the Project Settings dialog box is something other than English, the object
        specified by the pathname in the pathexpr parameter. It gets that object from a
        localization frame that you define. See “Defining a Localization Frame”
        (page 20-4) in Newton Programmer’s Guide for details of defining such a frame.
        obj                   The object. This must be a constant.
        pathexpr              The path to an alternative localized version of the object.
                              This also must be a constant.
        You can reference LocObj from within a function executed at run time,
        because LocObj is evaluated at compile time and replaced with the string or
        other object appropriate to the language setting.
        This is a compile-time function. Because LocObj is evaluated at compile
        time, its parameters must be constants, not references to local variables that
        are created at run time.
        See “Using LocObj to Reference Localized Objects” (page 20-4) in Newton
        Programmer’s Guide for more information.

[p. 17-17]
MeasureString
MeasureString(str, fontSpec)
Measures the length of a text string in a specified font. This is a compile-time
function; if you want to measure a string at run time, use StrFontWidth.
str                   The text to measure.
fontSpec              The font in which the text appears.
                      You can specify the font using any constant or
                      combinations of constants described in Chapter 7, “Text
                      and Ink Input and Display Reference.” If you’re using
                      your own font, you can pass a font frame.
The MeasureString function returns the length, in pixels, of the str
parameter in the font specified by the fontSpec parameter.
This is a compile-time function. Because MeasureString is evaluated at
compile time, its parameters must be constants, not references to local
variables created at run time. You can also use the LocObj function as a
parameter, since it is evaluated at compile time.
See “Measuring String Widths at Compile Time” (page 20-6) in Newton
Programmer's Guide for an example of using this function.

SetLocalizationFrame
SetLocalizationFrame(frame)
Establishes the language frame for LocObj to use when the Language
setting for a build is anything other than English.
frame                 The language frame; that is, the hierarchy of objects that
                      maps to the pathnames used by the LocObj function.
                      At its first level, the language frame contains one or
                      more slots, whose names are the Language codes that
                      can be specified through the Project Settings dialog box.
                      Each language slot contains all objects established for
                      that language.
If you call SetLocalizationFrame more than once, the most recent
language frame replaces the previous language frame.

[p. 17-18]
This is a compile-time function. Because SetLocalizationFrame is
evaluated at compile time, its parameters must be constants, not references
to local variables that are created at run time.
See “Defining a Localization Frame” (page 20-4) in Newton Programmer’s
Guide for more information on using this function.

Locale Functions
These functions manipulate locale bundles:

AddLocale
AddLocale(theLocaleBundle) // platform file function
Adds the specified frame to the available locales.

IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:

call kAddLocaleFunc with (theLocaleBundle);
 ▲

theLocaleBundle       The locale bundle to install into the system.

FindLocale
FindLocale(locSymbol) // platform file function
Returns, from the available locales, the frame that has the specified symbol in
its localeSym slot . If the symbol is not found, this function returns nil.
Use this function to get a frame to be referenced by your custom locale
bundle’s _proto slot.

IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:

call kFindLocaleFunc with (locSymbol);                  ▲

[p. 17-19]
locSymbol             The symbol of the locale bundle to retrieve, as specified
                      by the symbol in the bundle’s localeSym slot.

GetLocale
GetLocale()
Returns the current locale frame.
For more information, see the sections “Examining the Active Locale
Bundle” (page 20-6) in Newton Programmer’s Guide and “Contents of a Locale
Bundle” (page 17-1) in this reference guide.

RemoveLocale
RemoveLocale(locSymbol) // platform file function
Removes the specified locale bundle from the available locales.

IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:

call kFindLocaleFunc with (locSymbol);
 ▲

locSymbol             The symbol of the locale bundle to retrieve, as specified
                      by the symbol in the bundle’s localeSym slot.

SetLocale
SetLocale(locSymbol)
Searches the system for the specified locale bundle and, if it is found, makes
it the active locale bundle. The new active locale is returned; if no locale is
found, nil is returned.
locSymbol             The symbol of the locale bundle you want as the active
                      locale, as specified by the symbol in the bundle’s
                      localeSym slot.

[p. 17-20]
Date and Time Functions
These functions are grouped into three categories
■   Those that deal with system clock values directly
■   Those that format system clock values into strings or strings into system
    clock values
■   Those that format system clock values into date frames or date frames into
    system clock values

System Clock Functions
These functions use the system clock value, which is either the number of
minutes since midnight, January 1, 1904 or the number of seconds since
midnight, January 1, 1993. They perform the following functions:
■   Getting the current system clock value
■   Setting the system clock
■   Incrementing a system clock value on a monthly basis
■   Converting a seconds system clock value to a minute system clock value,
    or the other way around
■   Giving a value that lets you measure durations in increments of sixtieths
    of a second

IncrementMonth
IncrementMonth(time, numMonths)
Returns a time that is offset from the date of the original time by the number
of months indicated by the second parameter. The return value is the number
of minutes since midnight, January 1, 1904.
time                  An integer giving a number of minutes since midnight,
                      January 1, 1904.
numMonths             An integer that specifies a number of months.

[p. 17-21]
For example, suppose you wanted to get the day and date for two months
past February 14, 1996. You can use this code line:

ShortDate(IncrementMonth(stringtodate("2/14/96 3PM"), 2))
In the U.S. locale, this returns the string "Sun 4/14".

SetTime
SetTime(time)
Sets the time of the system clock. This function always returns nil.
time                  The time to which to set the system clock, specified as
                      the number of minutes elapsed since midnight, January
                      1, 1904.

SetTimeInSeconds
SetTimeInSeconds(time)
Sets the time of the system clock. This function always returns nil.
time                  The time to which to set the system clock, specified as
                      the number of seconds elapsed since midnight, January
                      1, 1993.

Ticks
Ticks()
Returns a number of ticks; a tick is one-sixtieth of a second. There is no
defined starting time for ticks; they are used to measure durations of time.
Typically, you would call Ticks, do something or wait, then call Ticks
again and compare the values to see how much time has passed.

Time
Time()
Returns an integer that indicates the time as the number of minutes since
midnight, January 1, 1904.

[p. 17-22]
TimeInSeconds
TimeInSeconds()
Returns the time in seconds as an integer. This is the number of seconds since
midnight, January 1, 1993.

TimeInSecondsToTime
TimeInSecondsToTime(secondsSince1993)
Returns a time in minutes since midnight, January 1, 1904 based on a time in
seconds since midnight, January 1, 1993.
secondsSince1993      A number of minutes since January 1, 1993.

TimeToTimeInSeconds
TimeToTimeInSeconds(minutesSince1904, extraSeconds)
Returns a time in seconds since midnight, January 1, 1993 based on a time in
minutes since midnight, January 1, 1904.
minutesSince1904      A number of seconds since January 1, 1904.
extraSeconds          Any extra seconds that should be added to the
                      minutesSince1904 value to increase accuracy.

Formatted Date/Time Functions
These functions return formatted date and/or time strings. Some of the
functions in this list format the string according to the active locale bundle;
others take a format specification supplied as one of their arguments. See
“Date and Time Format Specifications” (page 17-11) for details of format
specifications; see “Functions that Take Format Specifications” (page 20-11)
in Newton Programmer’s Guide for information on how to use those format
specifications.

[p. 17-23]
DateNTime
DateNTime(time)
Returns the specified time as a string with the format such as MM/DD/
YYYY HH:MM; for example, 10/23/1993 12:45. The formats used for
individual elements and delimiters in the returned string are determined by
values in the active locale bundle.
time                    The time in minutes since midnight, January 1, 1904, as
                        returned by the Time function.

HourMinute
HourMinute(time)
Returns the value of the time argument as a string in the format HH:MM; for
example, 12:45. The formats for individual elements and delimiters in the
returned string are determined by values in the active locale bundle.
time                    The time in minutes since midnight, January 1, 1904, as
                        returned by the Time function.

LongDateStr
LongDateStr(time,dateStrSpec)
Returns the date as a string in the specified format. For example:
With the U.S. locale:
LongDateStr(time(),
ROM_dateTimeStrSpecs.yearMonthDayStrSpec);
returns "April 22, 1996"
With the Canada (French) locale:
LongDateStr(time(),
ROM_dateTimeStrSpecs.yearMonthDayStrSpec);
returns "22. Avril 1996"
The active locale determines certain features of the returned string,
specifically the order of elements and the separators used.

[p. 17-24]
time                  The time in minutes since midnight, January 1, 1904, as
                      returned by the Time function.
dateStrSpec           A format specification returned by the
                      GetDateStringSpec function or one of the format
                      specifications found in ROM_dateTimeStrSpecs; see
                      Table 17-5 (page 17-12) for those specifications.

ShortDate
ShortDate(time)
Returns the date as a string in the short format specified by the active locale.
For example, in the U.S. locale "Fri 12/25"; in the German locale "Mo
22.4". The formats used for individual elements and delimiters in the
returned string are determined by values in the active locale bundle.
time                  The time in minutes since midnight, January 1, 1904, as
                      returned by the Time function.

ShortDateStr
ShortDateStr(time,dateStrSpec)
Returns the date as a string in the format specified in dateStrSpec; for
example, "5/8/93".
The active locale bundle determines certain features of the returned string,
specifically the order of elements and the separators used.
time                  The time in minutes since midnight, January 1, 1904, as
                      returned by the Time function.
dateStrSpec           A format specification returned by the
                      GetDateStringSpec function or one of the format
                      specifications found in ROM_dateTimeStrSpecs; see
                      Table 17-5 (page 17-12) for those specifications.

[p. 17-25]
StringToDate
StringToDate(dateString)
Parses a string for date or time information and returns the result as the
number of minutes passed since midnight, January 1, 1904. The formats used
for individual elements and delimiters in the input string are determined by
values in the active locale bundle.
dateString            The string to parse. If the year is omitted from the
                      string, the current year is assumed. The following types
                      of date/time strings can be parsed (the case of letters is
                      not significant):

                      "12:05 a.m. sun, jan 2, 1992"
                      "jan 2, 1992"
                      "12:05 1/2/92"
                      "1/2/92"
                      "12:05 mon,1/2"
                      "1/2"

StringToDateFrame
StringToDateFrame(str)
Returns the input string as a date frame. See Table 17-8 (page 17-27) for
details of a date frame.
This function is similar to StringToDate, with two significant differences:
■   The StringToDateFrame function returns a date frame instead of the
    number of minutes since midnight, January 1, 1904. For example, the
    StringToDateFrame function returns the following frame when passed
    the string "June 2" as its argument:

     {
     year: nil,
     month: 6,
     date: 2,
     dayOfWeek: nil,
     hour: nil,

[p. 17-26]
minute: nil,
     second: nil,
     daysInMonth: nil,
     status: 0
     }

■   The StringToDateFrame function does not supply date or time
    elements missing from the input string. In the previous example, the
    year, dayOfWeek, hour, minute, and second slots are set to nil
    because the input string does not include these values.
This behavior can be useful for determining what’s really in the input string.
If you want to make certain that you have all slots filled, you can use
StringToDate to convert the string to the number of minutes since
midnight, January 1, 1904 and Date to convert that value to a date frame.
For example:

Date(StringToDate("12:01a.m. 1/1/96")

StringToTime
StringToTime(timeString)
This function is similar StringToDate, except that it ignores any date
information that may be given in the parameter, timeString, and uses,
instead, the current date. That is, it returns the number of minutes from
midnight 1/1/1904 until a given time on the day that the call is executed. For
example, all of the following return the same value, assuming the current
date doesn’t change in between the calls:

StringToTime("12:01a.m. 1/1/96")
StringToTime("12:01a.m. 5/15/46")
StringToTime("12:01a.m.")

The formats for individual elements and delimiters in the input string are
determined by values in the active locale bundle.
timeString            The string to parse for time information; any date
                      information in this string is ignored.

[p. 17-27]
TimeStr
TimeStr(time,timeStrSpec)
Returns the specified time as a string in the specified format. The seconds
field is always 00.
The active locale bundle determines certain features of the returned string,
specifically the order of elements and the separators used.
time                   The time in minutes since midnight, January 1, 1904, as
                       returned by the Time function.
timeStrSpec            A format specification returned by the
                       GetDateStringSpec function or one of the format
                       specifications found in ROM_dateTimeStrSpecs; see
                       Table 17-5 (page 17-12) for those specifications.

Date Frame Functions
These functions use or produce a date frame with the format shown in
Table 17-8.

Table 17-8      Date frame slots and values

Slot name             Example value
year                  1993
month                 1
date                  24
dayofweek             0 (Sunday=0, Saturday=6, and so on)
hour                  15
minute                38
second                30
daysInMonth           31

[p. 17-28]
Date
Date(time)
Returns the specified time as a date frame. The second slot of the returned
frame has a random value and should not be used.
time                  The time expressed as a number of minutes since
                      midnight, January 1, 1904, such as that returned by the
                      Time function.

DateFromSeconds
DateFromSeconds(timeInSeconds)
Returns the specified time as a date frame.
timeInSeconds         The time expressed as a number of seconds since
                      midnight, January 1, 1993, such as that returned by the
                      TimeInSeconds function.

TotalMinutes
TotalMinutes(dateFrame)
Returns the time in minutes since midnight, January 1, 1904, when passed a
date frame. You must pass in a date frame, or this function returns an error.

TotalSeconds
TotalSeconds(dateFrame)
Returns the time in seconds since midnight, January 1, 1993, when passed a
date frame. You must pass in a date frame, or this function returns an error.

Utility Functions
These functions perform tasks related to the presentation of data in
regionalized formats.

[p. 17-29]
GetDateStringSpec
GetDateStringSpec(formatArray)
Returns a date or time format specification that can be passed in place of a
predefined format from ROM_datetimeStrSpecs to one of the following
built-in functions:
■   LongDateStr
■   ShortDateStr
■   TimeStr
Because the GetDateStrSpec function is available at compile time only, its
return value must be stored in a compile-time variable used to initialize an
evaluate slot at run time. The slot value is then passed to date and time
functions requiring the format spec at run time.
The order in which elements of a date or time string appear is not specified
by the format specification, but by values stored in the active locale bundle.
The delimiters that separate the various elements of the date or time string
are also not specified in the format spec, but are also retrieved from the
active locale bundle.
formatArray           An array of two-element arrays. Each two-element array
                      lists a single date or time element and a corresponding
                      format to use to display that element. For example:

                      [[kElementMonth,kFormatAbbr],
                      [kElementDay, kFormatNumeric]]

                      The two-element subarrays can appear in any order; the
                      order in which elements of the date or time string
                      appear is defined in the active locale bundle, not by the
                      format spec.
                      See the section “Constants to Create Your Own
                      Specification” (page 17-13) for a complete listing of the
                      values to use for the date or time element in each
                      subarray, and an example of each as returned by one of
                      the built-in date or time functions.

[p. 17-30]
Note
This function is available in the Newton Toolkit
development environment only at compile time; it is not
available at run time. ◆

GetLanguageEnvironment
GetLanguageEnvironment()// platform file function
Returns a value indicating the language for which the ROM in the current
Newton device is implemented. These values are summarized in Table 17-9.

IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:

call kGetLanguageEnvironmentFunc with ();
 ▲

Table 17-9      ROM language codes

Language          Value
English           0
French            1
German            2

IsValidDate
IsValidDate(date)
Returns TRUE if the object passed is a valid date. Otherwise, returns NIL.
date                  Either a string or a date frame. The date is considered
                      valid if it contains both a legal day or month. It checks
                      for leap years. If the year is missing, February can have
                      29 days.

[p. 17-31]
SetCountryClass
SetCountryClass(countryName)
Sets the class of a country name so that it can be automatically translated if it
is placed in a soup that is used on a Newton with a different country ROM.
countryName              A string that is the name of a country. This must be a
                         name that exists in the current ROM. For example, if
                         you are using a Newton device with a U.S. ROM, and
                         you use "Deutchland" as a country name, this
                         function will do nothing. You may want to check that
                         the user has entered a valid country name. You can do
                         that with this code:

                      if length ( GetCountryEntry(countryName) ) > 0
                                  then SetCountryClass(countryName)
Calling this function makes the country name universally recognizable to the
Newton system. If you store the country name in a soup and the resulting
soup entry is read on a Newton with a different ROM, the country can still
be identified when GetCountryEntry is called. You should always call this
function on a country name that you are going to store in a soup.
