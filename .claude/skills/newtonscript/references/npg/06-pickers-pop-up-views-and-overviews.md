# Newton Programmer's Guide 2.0, Chapter 6: Pickers, Pop-up Views, and Overviews

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 6-1]
This chapter describes how to use pickers and pop-up views to present information
and choices to the user. You should read this chapter if you are
■ creating your own pickers and pop-up views
■ taking advantage of built-in picker and pop-up protos
■ presenting outlines and overviews of data
Before reading this chapter, you should be familiar with the information in
Chapter 3, “Views.”
This chapter contains:
■ an overview of pickers and pop-up views
■ descriptions of the pickers and pop-up views used to perform specific tasks
■ a summary of picker and pop-up view reference information
About Pickers and Pop-up Views 6
A picker or pop-up view is a view that pops up and presents a list of items from
which the user can make selections. The view pops up in response to a user action
such as a pen tap.
The distinction between a picker and a pop-up view is not important and has not
been maintained in naming the protos, so the terms are used somewhat
interchangeably. In the discussion that follows, picker is used for both terms.
The simplest picker protos handle the triggering and closing of the picker; for these
protos, all you need to do is provide the items in the list. When the user taps a
button, a label, or a hot spot in a picture, the picker view opens automatically.
When the user makes a selection, the view closes automatically and sends a
message with the index of the chosen item. If the user taps outside the picker, the
view closes, with no selection having been made.

[p. 6-2]
More sophisticated picker protos allow multiple selections and use a close box to
dispatch the view.
With some picker protos, you must determine when and how the picker is displayed.
You open a picker view by sending the Open message to the view, or by calling the
PopupMenu function.
Your picker views can display
■ simple text
■ bitmaps
■ icons with strings
■ separator lines
■ two-dimensional grids
The most sophisticated picker protos let you access built-in system soups as well as
your own soups. Much of the behavior of these protos is provided by data
definitions that iterate through soup entries, display a list, allow the user to see and
modify the data, and add new entries to the soup.
Pickers and Pop-up View Compatibility 6
The 2.0 release of Newton system software contains a number of new picker protos
and a replacement for the DoPopup global function.
New Pickers and Pop-up Views 6
Two new picker protos, protoPopupButton and protoPopInPlace, define
text buttons that display pickers.
A new set of map pickers allows you to display various maps from which a user
can select a location and receive information about it. The map pickers include
the following:
■ protoCountryPicker
■ protoProvincePicker
■ protoStatePicker
■ protoWorldPicker
A set of new text pickers lets you display pop-up views that show text that the
user can change by tapping the string and entering a new string. The
protoDateTextPicker, for example, lets the user change a date. The textpicker protos include the following:
■ protoTextPicker
■ protoDateTextPicker

[p. 6-3]
■ protoDateDurationTextPicker
■ protoRepeatDateDurationTextPicker
■ protoDateNTimeTextPicker
■ protoTimeTextPicker
■ protoDurationTextPicker
■ protoTimeDeltaTimePicker
■ protoMapTextPicker
■ protoCountryTextPicker
■ protoUSstatesTextPicker
■ protoCitiesTextPicker
■ protoLongLatTextPicker
New date, time, and location pop-up views let the user specify new information in
a graphical view—changing the date on a calendar, for example. These protos
include the following:
■ protoDatePopup
■ protoDatePicker
■ protoDateNTimePopup
■ protoDateIntervalPopup
■ protoMultiDatePopup
■ protoYearPopup
■ protoTimePopup
■ protoAnalogTimePopup
■ protoTimeDeltaPopup
■ protoTimeIntervalPopup
A new number picker displays pickers from which a user can select a number. The
new number picker is
■ protoNumberPicker
A set of new overview protos allows you to create overviews of data; some of the
protos are designed to display data from the Names soup. The data picker protos
include the following:
■ protoOverview
■ protoSoupOverview
■ protoListPicker
■ protoPeoplePicker

[p. 6-4]
■ protoPeoplePopup
The following two protos are data types that support the protoListPicker:
■ protoNameRefDataDef
■ protoPeopleDataDef
Obsolete Function 6
The DoPopup global function used in system software version 1.x is obsolete; it is
supported in version 2.0, but support is not guaranteed in future releases. Use the
new PopupMenu function instead.
Picker Categories 6
The remainder of this chapter divides the pickers into a number of categories. The
protos within each category operate in a related manner. General-purpose protos
are used to create simple, general-purpose pickers and pop-up views. The remaining
protos in the list are triggered by specific user actions or by events that you define:
■ general-purpose pickers
■ map pickers
■ text pickers
■ date, time, and location pickers
■ number pickers
■ picture picker
■ overview protos
■ roll protos
There is also a section discussing the view classes used with pickers.
General-Purpose Pickers 6
You use the protos described in this section to create simple, general-purpose
pickers and pop-up views. Some of the following protos are triggered by specific
user actions, while others are triggered by events that you define:
■ The protoPopupButton picker is a text button that displays a picker when
tapped. The button is highlighted while the picker is open. For information
about the slots and methods for this picker, see “protoPopupButton” (page 5-4)
in Newton Programmer’s Reference. Figure 6-1 shows an example of a
protoPopupButton.

[p. 6-5]
Figure 6-1 A protoPopupButton example
■ The protoPopInPlace picker is a text button that displays a picker when
tapped. When the user chooses an item from the picker, the text of the chosen
item appears in the button. For information about the slots and methods for this
picker, see “protoPopInPlace” (page 5-6) in Newton Programmer’s Reference.
Figure 6-2 shows an example of a protoPopInPlace.
Figure 6-2 A protoPopInPlace example
■ The protoLabelPicker is a label that displays a picker when tapped. The
currently selected item in the list is displayed next to the label. For information
about the slots and methods for this picker, see “protoLabelPicker” (page 5-8) in
Newton Programmer’s Reference. Figure 6-3 shows an example of a
protoLabelPicker.
Figure 6-3 A protoLabelPicker example
■ The protoPicker is a picker that displays anything from a simple text list to a
two-dimensional grid containing shapes and text. For information about the slots
and methods for this picker, see “protoPicker” (page 5-13) in Newton
Button After button is tapped, it is highlighted

and picker is shown to the right of it.
Button After item is chosen from

picker, it is shown in button
After button is tapped,

picker is shown on top of it.
Current choice

shown next to

label (optionally

includes icon, if

used in picker list)
Menu of choices

pops up

[p. 6-6]
Programmer’s Reference. Figure 6-4 shows the types of objects you can display
in a protoPicker.
Figure 6-4 A protoPicker example
■ The protoGeneralPopup is a pop-up view that has a close box. The view
cancels if the user taps outside it. This can use this proto to construct more
complex pickers. It is used, for example, as the basis for the duration
pickers. For information about the slots and methods for this proto, see
“protoGeneralPopup” (page 5-19) in Newton Programmer’s Reference.
Figure 6-5 shows an example of a protoGeneralPopup.
Figure 6-5 A protoGeneralPopup example
Simple string
Thin

separator line
Thick

separator line
Two-

dimensional grid
Bitmap
Icon with string
protoGeneralPopup view

[p. 6-7]
■ The protoTextList picker is a scrollable list of items. The user can scroll the
list by dragging or scrolling with the optional scroll arrows and can choose one
or more items in the list by tapping them. The scrollable list can include shapes
or text. For information about the slots and methods for this picker, see
“protoTextList” (page 5-20) in Newton Programmer’s Reference. Figure 6-6
shows an example of a protoTextList.
Figure 6-6 A protoTextList example
■ The protoTable picker is a simple one-column table of text. The user can tap
any item in the list to select it. For information about the slots and methods for
this picker, see “protoTable” (page 5-24) in Newton Programmer’s Reference.
Figure 6-7 shows an example of a protoTableList picker.
Figure 6-7 A protoTable example
You define the format of the table using a protoTableDef object; see
“protoTableDef” (page 5-27) in Newton Programmer’s Reference for
information. You define the format of each row using a protoTableEntry
object; see “protoTableEntry” (page 5-29) in Newton Programmer’s Reference
for information.
Using protoGeneralPopup 6
As with most protos, you create a protoGeneralPopup object by using the
NTK palette to draw one in your layout. After creating the object, you should
remove the context and cancelled slots. The viewBounds should be (0,
0, width, height) for the box. The New method tries to set the bounds
correctly, based on the recommended bounds passed to the call.

[p. 6-8]
The protoGeneralPopup sends a pickCancelledScript to the
callbackContext specified in the New method. However, it does not send a
pickActionScript back; instead, it sends an Affirmative message to itself.
You supply the method and decide what call to make to the context and what
information to send back.
To put other objects in the protoGeneralPopup, just drag them out in NTK. For
example, if you want a checkbox in your pop-up view, drag out a
protoCheckbox. You can put anything in the pop-up view, including your
own protos.
Since you have to assemble the information to send on an affirmative, you will
likely end up declaring your content to the general pop-up.
The only slots you really need to set are Affirmative and viewBounds.
Affirmative is a function. Here’s an example:
func()
begin
// Notify the context that the user has accepted the
// changes made in the popup
if context then
 context:?pickActionScript(changeData) ;
end
Map Pickers 6
You can use the pickers described in this section to display maps and allow the user
to select countries, U.S. states, Canadian provinces, and cities. The Newton system
software provides the following map picker protos:
■ The protoCountryPicker displays a map of the world. When the user taps a
country, the PickWorld message is sent to your view. For information about
the slots and methods for this picker, see “protoCountryPicker” (page 5-30) in
Newton Programmer’s Reference. Figure 6-8 shows an example of a
protoCountryPicker.

[p. 6-9]
Figure 6-8 A protoCountryPicker example
■ The protoProvincePicker displays a map of North America. When
the user taps a province, the PickWorld message is sent to your view.
For information about the slots and methods for this picker, see
“protoProvincePicker” (page 5-31) in Newton Programmer’s Reference.
Figure 6-9 shows an example of a protoProvincePicker.
Figure 6-9 A protoProvincePicker example
■ The protoStatePicker displays a map of North America. When the user
taps a state, the PickWorld message is sent to your view. For information
about the slots and methods for this picker, see “protoStatePicker” (page 5-32)
in Newton Programmer’s Reference. Figure 6-10 shows an example of a
protoStatePicker.
Figure 6-10 A protoStatePicker example
■ The protoWorldPicker displays a map of the world. When the user taps a
continent, the PickWorld message is sent to your view. For information about

[p. 6-10]
the slots and methods for this picker, see “protoWorldPicker” (page 5-34) in
Newton Programmer’s Reference. Figure 6-11 shows an example of a
protoWorldPicker.
Figure 6-11 A protoWorldPicker example
Text Pickers 6
Text picker protos allow the user to specify various kinds of information by
picking text representations. Each of these protos displays a label picker with
a string that shows the currently selected data value. For example,
protoDurationTextPicker, which lets the user set a duration, might have a
label of “When” followed by a duration in the form “8:26 A.M. – 10:36 P.M.”
When the user taps a text picker, the picker displays a pop-up view in which the
user can enter new information. The Newton system software provides the
following text picker protos:
■ The protoTextPicker is a label picker with a text representation of an entry.
When the user taps the picker, a customized picker is displayed. For information
about the slots and methods for this picker, see “protoTextPicker” (page 5-35) in
Newton Programmer’s Reference. Figure 6-12 shows an example of a
protoTextPicker.
Figure 6-12 A protoTextPicker example

[p. 6-11]
■ The protoDateTextPicker is a label picker with a text representation of a
date. When the user taps the picker, a protoDatePopup is displayed, which
allows the user to specify a different date. For information about the slots and
methods for this picker, see “protoDateTextPicker” (page 5-37) in Newton
Programmer’s Reference. Figure 6-13 shows an example of a
protoDateTextPicker.
Figure 6-13 A protoDateTextPicker example
■ The protoDateDurationTextPicker is a label picker with a text
representation of a range of dates. When the user taps the picker, a
protoDateIntervalPopup is displayed, which allows the user to
specify a different range. For information about the slots and methods for
this picker, see “protoDateDurationTextPicker” (page 5-40) in Newton
Programmer’s Reference. Figure 6-14 shows an example of a
protoDateDurationTextPicker.

[p. 6-12]
Figure 6-14 A protoDateDurationTextPicker example
■ The protoRepeatDateDurationTextPicker is a label picker
with a text representation of a range of dates. When the user taps the
picker, a protoDateIntervalPopup is displayed, which allows the
user to specify a different range. This proto differs from the
protoDateDurationTextPicker in that the
protoRepeatDateDurationDatePicker presents choices that are
appropriate for the repeatType slot, and the duration displayed when the user
taps a duration or stop date is given in units of the repeatType. Otherwise, it
looks like the protoDateDurationTextPicker and popup shown in Appendix
Figure 6-14. For information about the slots and methods for this picker,
see “protoRepeatDateDurationTextPicker” (page 5-43) in Newton Programmer’s
Reference.
■ The protoDateNTimeTextPicker is a label picker with a text
representation of a date and time. When the user taps the picker, a
protoDateNTimePopup is displayed, which allows the user to specify a
different date and time. For information about the slots and methods for this
picker, see “protoDateNTimeTextPicker” (page 5-46) in Newton Programmer’s
Reference. Figure 6-15 shows an example of a
protoDateNTimeTextPicker.
Before tap After tap

[p. 6-13]
Figure 6-15 A protoDateNTimeTextPicker example
■ The protoTimeTextPicker is a label picker with a text representation of a
time. When the user taps the picker, a protoTimePopup is displayed, which
allows the user to specify a different time. For information about the slots and
methods for this picker, see “A protoTimeTextPicker example”
(page 6-13) in Newton Programmer’s Reference. Figure 6-16 shows an example
of a protoTimeTextPicker.
Figure 6-16 A protoTimeTextPicker example
■ The protoDurationTextPicker is a label picker with a text representation
of a time range. When the user taps the picker, a protoTimeIntervalPopup
is displayed, which allows the user to specify a different time range. For
information about the slots and methods for this picker, see
“protoDurationTextPicker” (page 5-51) in Newton Programmer’s Reference.
Figure 6-17 shows an example of a protoDurationTextPicker.
Before tap
After tap
Before tap
After tap

[p. 6-14]
Figure 6-17 A protoDurationTextPicker example
■ The protoTimeDeltaTextPicker is a label picker with a text
representation of a time delta. When the user taps the picker, a
protoTimeDeltaPopup is displayed, which allows the user to specify a
different time delta. For information about the slots and methods for this picker,
see “protoTimeDeltaTextPicker” (page 5-53) in Newton Programmer’s
Reference. Figure 6-18 shows an example of a
protoTimeDeltaTextPicker.
Figure 6-18 A protoTimeDeltaTextPicker example
■ The protoMapTextPicker is a label picker with a text representation of a
country. When the user taps the picker, a popup displays that allows the user to
select a new country from an alphabetical list. For information about the slots
and methods for this picker, see “protoMapTextPicker” (page 5-54) in Newton
Programmer’s Reference. Figure 6-19 shows an example of a
protoMapTextPicker.
Before tap
After tap
Before tap
After tap

[p. 6-15]
Figure 6-19 A protoMapTextPicker example
■ The protoCountryTextPicker is the same as protoMapTextPicker.
■ The protoUSstatesTextPicker is a label picker with a text representation of a U.S. state. When the user taps the picker, a popup displays that allows
the user to select a new state from an alphabetical list. For information about the
slots and methods for this picker, see “protoUSstatesTextPicker” (page 5-56) in
Newton Programmer’s Reference. Figure 6-20 shows an example of a
protoUSstatesTextPicker.
Figure 6-20 A protoUSstatesTextPicker example
Before tap
After tap
Before tap
After tap

[p. 6-16]
■ The protoCitiesTextPicker is a label picker with a text representation of
a city. When the user taps the picker, a popup displays that allows the user to
select a new city from an alphabetical list. For information about the slots and
methods for this picker, see “protoCitiesTextPicker” (page 5-58) in Newton
Programmer’s Reference. Figure 6-21 shows an example of a
protoCitiesTextPicker.
Figure 6-21 A protoCitiesTextPicker example
■ The protoLongLatTextPicker is a label picker with a text representation
of longitude and latitude values. When the user taps the picker, a
longLatPicker is displayed, which allows the user to select new longitude
and latitude values. For information about the slots and methods for this picker,
see “protoLongLatTextPicker” (page 5-61) in Newton Programmer’s Reference.
Figure 6-22 shows an example of a protoLongLatTextPicker.
Figure 6-22 A protoLongLatTextPicker example
Before tap
After tap
Before tap
After tap

[p. 6-17]
Date, Time, and Location Pop-up Views 6
You can use the protos described in this section to present pop-up views to the user
for setting or choosing specific types of values. The Newton System Software
provides the following pop-up protos for date, time, and location values:
■ The protoDatePopup allows the user to choose a single date. For information
about the slots and methods for this proto, see “protoDatePopup” (page 5-63) in
Newton Programmer’s Reference. Figure 6-23 shows an example of a
protoDatePopup.
Figure 6-23 A protoDatePopup example
■ The protoDatePicker allows the user to choose a single date when the date
is likely to be relatively close to the current date. Changing the year is not easily
done with this proto. For information about the slots and methods for this proto,
see “protoDatePicker” (page 5-64) in Newton Programmer’s Reference.
Figure 6-24 shows an example of a protoDatePicker.
Figure 6-24 A protoDatePicker example

[p. 6-18]
■ The protoDateNTimePopup allows the user to choose a single date and time.
For information about the slots and methods for this proto, see
“protoDateNTimePopup” (page 5-67) in Newton Programmer’s Reference.
Figure 6-25 shows an example of a protoDateNTimePopup.
Figure 6-25 A protoDateNTimePopup example
■ The protoDateIntervalPopup allows the user to choose an interval of
dates by specifying the start and stop dates. For information about the slots and
methods for this proto, see “protoDateIntervalPopup” (page 5-69) in Newton
Programmer’s Reference. Figure 6-26 shows an example of a
protoDateIntervalPopup.
Figure 6-26 A protoDateIntervalPopup example

[p. 6-19]
■ The protoMultiDatePopup allows the user to specify a range of dates. For
information about the slots and methods for this proto, see “protoMultiDatePopup”
(page 5-72) in Newton Programmer’s Reference. Figure 6-27 shows an example
of a protoMultiDatePopup.
Figure 6-27 A protoMultiDatePopup example
■ The protoYearPopup allows the user to choose a year. For information about
the slots and methods for this proto, see “protoYearPopup” (page 5-73) in
Newton Programmer’s Reference. Figure 6-28 shows an example of a
protoYearPopup.
Figure 6-28 A protoYearPopup example
■ The protoTimePopup allows the user to choose a time with a digital clock.
For information about the slots and methods for this proto, see
“protoTimePopup” (page 5-74) in Newton Programmer’s Reference.
Figure 6-29 shows an example of a protoTimePopup.
Figure 6-29 A protoTimePopup example

[p. 6-20]
■ The protoAnalogTimePopup allows the user to choose a time with an
analog clock. For information about the slots and methods for this proto, see
“protoAnalogTimePopup” (page 5-76) in Newton Programmer’s Reference.
Figure 6-30 shows an example of a protoAnalogTimePopup.
Figure 6-30 A protoAnalogTimePopup example
■ The protoTimeDeltaPopup allows the user to choose a time period (a delta).
For information about the slots and methods for this proto, see
“protoTimeDeltaPopup” (page 5-78) in Newton Programmer’s Reference.
Figure 6-31 shows an example of a protoTimeDeltaPopup.
Figure 6-31 A protoTimeDeltaPopup example
■ The protoTimeIntervalPopup allows the user to choose a time interval by
specifying the start and stop times. For information about the slots and methods
for this proto, see “protoTimeIntervalPopup” (page 5-79) in Newton
Programmer’s Reference. Figure 6-32 shows an example of a
protoTimeIntervalPopup.
Figure 6-32 A protoTimeIntervalPopup example

[p. 6-21]
Number Pickers 6
This section describes the protos available to allow users to pick numbers. The
Newton system software provides the following protos for picking numbers:
■ The protoNumberPicker displays a picker from which the user can select a
number. For information about the slots and methods for this picker, see
“protoNumberPicker” (page 5-81) in Newton Programmer’s Reference.
Figure 6-33 shows an example of a protoNumberPicker.
Figure 6-33 A protoNumberPicker example
Picture Picker 6
This section describes the proto you can use to create a picture as a picker.
■ The protoPictIndexer picker displays a horizontal array of pictures, from
which the user can choose. For information about the slots and methods for this
picker, see “protoPictIndexer” (page 5-82) in Newton Programmer’s Reference.
Figure 6-34 shows an example of a protoPictIndexer.
Figure 6-34 A protoPictIndexer example
protoPictIndexer view

[p. 6-22]
Overview Protos 6
You can use the protos described in this section to create overviews of data. An overview allows the user to see all of data in a soup or an array scrolling list. The user
can select individual items and open them to see the detail. Overview protos include:
■ The protoOverview provides a framework for displaying an overview of the
data in your application. Each overview item occupies one line, and the user can
scroll the list and pick individual or multiple items. “Using protoOverview”
(page 6-24) has information on using this proto. For further information about
the slots and methods of protoOverview, see “protoOverview” (page 5-85) in
Newton Programmer’s Reference. Figure 6-35 shows an example of a
protoOverview.
Figure 6-35 A protoOverview example
■ The protoSoupOverview provides a framework for displaying an overview
of soup entries in your application. For information about the slots and methods
for this proto, see “protoSoupOverview” (page 5-90) in Newton Programmer’s
Reference. Figure 6-36 shows an example of a protoSoupOverview.

[p. 6-23]
Figure 6-36 A protoSoupOverview example
■ The protoListPicker provides a scrollable list of items. Items can be from a
soup, an array, or both. The user can select any number of items in the list. For
information about the slots and methods for this proto, see “protoListPicker”
(page 5-93) in Newton Programmer’s Reference. “Using protoListPicker”
(page 6-26) has a more extensive example and discusses how to use this proto.
Figure 6-37 shows an example of a protoListPicker.

[p. 6-24]
Figure 6-37 A protoListPicker example
■ The protoPeoplePicker displays a list of names and associated information
from the Names application. For information about the slots and methods for
this proto, see “protoPeoplePicker” (page 5-110) in Newton Programmer’s
Reference.
■ The protoPeoplePopup is similar to the protoPeoplePicker, except that
protoPeoplePopup displays the picker in a pop-up view. For information
about the slots and methods for this proto, see “protoPeoplePopup” (page 5-111)
in Newton Programmer’s Reference.
Using protoOverview 6
The protoOverview was set up primarily to be the basis
for protoSoupOverview. Because of that, you need to do some extra
work to use just the protoOverview.
You need to define Abstract, HitItem, IsSelected, SelectItem, and
viewSetupChildrenScript methods in your protoOverview. See
“protoOverview” (page 5-85) in Newton Programmer’s Reference for details.

[p. 6-25]
You also need to define the following slot in your protoOverview:
cursor This should be a cursor-like object.
You use the object stored in this slot to encapsulate your data. The cursor-like
object must support the methods Entry, Next, Move, and Clone. An example is
given below.
In addition, you must provide a mechanism to find an actual data item given an
index of a displayed item. In general, you need some sort of saved index that
corresponds to the first displayed item. See the example code in “HitItem”
(page 5-88) in Newton Programmer’s Reference for an example of how this is used.
You also should provide a mechanism to track the currently highlighted item,
which is distinct from a selected item.
Since your data is probably in an array, you can use a “cursor” object like this:
{ items: nil,
index: 0,
Entry:func()
begin
if index < Length(items) then
items[index];
end,
Next: func()
if index < Length(items)-1 then
begin
index := index + 1;
items[index];
end,
Move: func(delta)
begin
index := Min(Max(index + delta, 0),
kNumItems-1) ;
items[index];
end,
Clone:func()
Clone(self)}
The methods that you need to have in the cursor-like object are:
■ Entry, which returns the item pointed to by the “cursor.”
■ Next, which moves the “cursor” to the next item and returns that item or, if
there is no next item, nil.

[p. 6-26]
■ Move, which moves the “cursor” a given number of entries and returns that
entry or, if there is no item in that place, nil.
■ Clone, which returns a copy of the “cursor” that is modifiable independent of
the original “cursor.”
Using protoListPicker 6
The protoListPicker proto—documented in Newton Programmer’s Reference
(page 5-93)—provides a number of controls for finding specific entries, including
folder tabs, alphabet tabs (azTabs), and scrolling arrows; any of these controls can
be suppressed.
Like protoOverview, this proto manages an array of selected items. Any soup
that can be queried by a cursor can be displayed, or elements from an array can
be displayed.
Figure 6-38 shows a full-featured example of protoListPicker that displays a
two-column list. The first column is used to select or deselect members, and the
second column provides additional information that can be edited in place.
Figure 6-38 A ProtoListPicker example
The checkbox at the bottom-left of the slip is used to either show every eligible
item or to trim all unselected elements from the list. The New button at the bottom
allows the immediate creation of another entry to be displayed. See Figure 6-39.

[p. 6-27]
Figure 6-39 Creating a new name entry
When the pen comes down in any column, the row/column cell inverts as shown in
Figure 6-40.
Figure 6-40 Highlighted row
When the pen is released, if it is within the first column, the item is either checked
to show that it is selected or unchecked to show that it is not. See Figure 6-41.
Figure 6-41 Selected row
When the pen tap is released within the second column, what happens next
depends on the underlying data. If there are many options already available, a

[p. 6-28]
pop-up view is displayed to allow the user to select any option or enter a new one.
See Figure 6-42.
Figure 6-42 Pop-up view displayed over list
If the user selects “Add new price” (or if there were one or no options already
available to them), the user can enter a new price as shown in Figure 6-43.
Figure 6-43 Slip displayed for gathering input
The proto is driven by a frame contained in the pickerDef slot. This picker
definition frame may or may not come from the data definition registry. The
functionality it provides, however, is similar to that of any data definition: it offers
all the hooks the proto needs to interpret and display the data without the proto
itself knowing what the data is.
The chosen items are collected into an array, as described in “Name References”
(page 5-1) in Newton Programmer’s Reference, which can be stored separately
from the original entries. Each selection is represented in the array by a name
reference that contains all information needed to display or operate on the entries.
The name reference is stored as part of the selection, along with an entry alias that
refers to the original entry, if there is an original entry. (See “Entry Aliases”
beginning on page 12-1 for basic information on these objects.)

[p. 6-29]
The picker definition (described in the next section) is a data definition frame that
is provides the routines to create a name reference from an entry, an entry alias,
another name reference, a straight frame, or just to create a canonical empty name
reference (if no data is provided). It also retrieves the data from a name reference.
Finally, it provides some information about the name reference to support actions
like tapping and highlighting.
You also need to define the soup to query. Both this and the query specification can
be defined either in the data definition or in the list picker.
Using the Data Definitions Frame in a List Picker 6
The pickerDef slot of the list picker holds a data definition frame that determines
the overall behavior of the list picker. This frame should be based on
protoNameRefDataDef or protoPeopleDataDef, or at should least support
the required slots.
Here is an example:
pickerDef:= {
_proto: protoNameRefDataDef,
name: "Widgets",
class: '|nameRef.widget|,
entryType: 'widget,
soupToQuery:"Widgets",
querySpec: {indexPath: 'name},
columns: kColumns,
};
Specifying Columns 6
The columns slot hold an array that determines how the columns in the list picker
are displayed. Here’s an example of column specification array:
columns:= [{
fieldPath:'name,// path for field to display in column
optional:true,// not required -- unnamed widget
tapWidth:155},// width for checkbox & name combined
{
fieldPath:'price,// path for field to display
 in column
optional:nil,// price is required
tapWidth:0}];// width -- to right end of view

[p. 6-30]
See “Column Specifications” (page 5-3) in Newton Programmer’s Reference for
details of the slots.
Having a Single Selection in a List Picker 6
The key to getting single selection is that single selection is part of the picker
definition and not an option of protoListPicker. That means the particular
class of nameRef you use must include single selection. In general, this requires
creating your own subclass of the particular name reference class.
The basic solution is to create a data definition that is a subclass of the particular
class your protoListPicker variant will view. That data definition will include
the singleSelect slot. As an example, suppose you want to use a
protoPeoplePopup that just picks individual people. You could use the
following code to bring up a protoPeoplePopup that allows selecting only one
individual at a time:
// register the modified data definition
RegDataDef('|nameref.people.single:SIG|,
 {_proto: GetDataDefs('|nameRef.people|), singleSelect:
true});
// then pop the thing
protoPeoplePopup:New('|nameref.people.single:SIG|,[],self,[
]);
// sometime later
UnRegDataDef('|nameref.people.single:SIG|);
For other types of protoListPickers and classes, create the appropriate
subclass. For example, a transport that uses protoAddressPicker for e-mail
messages might create a subclass of '|nameRef.email| and put that subclass
symbol in the class slot of the protoAddressPicker.
Since many applications are likely to do this, you may cut down on code in your
installScript and removeScript by registering your dataDef only for the
duration of the picker. That would mean registering the class just before you pop
the picker and unregistering after the picker has closed. You can use the
pickActionScript and pickCanceledScript methods to be notified when
to unregister the dataDef.
Having Preselected Items in a List Picker 6
If you want to have items that are initially selected in a list picker, use the
viewSetupDoneScript to set up the selected array, rather than setting up
the selected array in your viewSetupFormScript or
viewSetupChildrenScript, then send the Update message to
protoListPicker to tell it to update the display.

[p. 6-31]
Validation and Editing in protoListPicker 6
The built-in validation mechanism is not designed to deal with nested soup
information. In general, you gain more flexibility by not using a
validationFrame in your pickerDef, even if you have no nested entries.
Instead, you can provide your own validation mechanism and editors:
■ define a Validate method in your picker definition
■ define an OpenEditor method in your picker definition
■ draw a layout for each editor you require
Here is how your Validate method should work. The following example
assumes that pickerDef.ValidateName and pickerDef.ValidatePager have
been implemented:
pickerDef.Validate := func(nameRef, pathArray)
begin
// keep track of any paths that fail
local failedPaths := [];
for each index, path in pathArray do
begin
if path = 'name then
begin
// check if name validation fails
if NOT :ValidateName(nameRef) then
// if so, add it to array of failures
AddArraySlot(failedPaths, path);
end;
else begin
if NOT :ValidatePager(nameRef) then
AddArraySlot(failedPaths, path);
end;
end;
// return failed paths or empty array
failedPaths;
end;
Here is how your OpenEditor method should work:
pickerDef.OpenEditor := func(tapInfo, context, why)
begin
 local valid = :Validate(tapInfo.nameRef,
tapInfo.editPaths) ;
if (Length(valid) > 0) then
// if not valid, open the editor

[p. 6-32]
// NOTE: returns the edit slip that is opened
GetLayout("editor.t"):new(tapInfo.nameRef,
tapInfo.editPaths, why, self, 'EditDone, context);
else
begin
// the item is valid, so just toggle the selection
context:Tapped('toggle);
nil; // Return <nil>.
end;..
end;
The example above assumes that the base view of the layout editor.t has a New
method that opens the editor and returns the associated view.
The editor can be designed to fit your data. However, we suggest that you use a
protoFloatNGo that is attached to the root view using BuildContext. You are
also likely to need a callback to the pickderDef so it can appropriately update
the edited or new item. Finally, your editor needs to update your data soup using an
Xmit soup method so that the list picker updates.
In the OpenEditor example above, the last three arguments are used by the editor
to send a callback to the pickerDef from the viewQuitScript. The design of
the callback function is up to you. Here is an example:
pickerDef.EditDone := func(nameRef, context)
begin
 local valid = :Validate(tapInfo.nameRef, tapInfo.editPaths) ;
if (Length(valid) > 0) then
begin
// Something failed. Try and revert back to original
if NOT :ValidatePager(nameRef) AND
self.('[pathExpr: savedPagerValue, nameRef]) = nameRef then
nameRef.pager := savedPagerValue.pager;
context:Tapped(nil);// Remove the checkmark
end;
else
// The nameRef is valid, so select it.
context:Tapped('select);
// Clear the saved value for next time.
savedPagerValue := nil;
end;

[p. 6-33]
Changing the Font of protoListPicker 6
The mechanism described here will probably change in the future. Eventually you
may be able to set a viewFont slot in the list picker itself, just as you can set
viewLineSpacing now. In the meantime, you need a piece of workaround code.
You must set the viewFont of the list picker and also include this workaround
code.
Give the list picker the following viewSetupDoneScript:
func()
begin
 if listBase then
 SetValue(listBase, 'viewFont, viewFont) ;
 inherited:?viewSetupDoneScript();
end;
This sets the viewFont of the listbase view to the view font of the list picker.
You cannot rely on the listbase view always being there (hence the test).
Using protoSoupOverview 6
For the most part, you use this proto like protoOverview, except that it is set up
to use a soup cursor, and, so, is easier to use. See “Using protoOverview” (page 6-24)
for information.
Determining Which protoSoupOverview Item Is Hit 6
There is a method of protoSoupOverview called HitItem that is called
whenever an item is tapped. The method is defined by the overview and you should
call the inherited method. Also note that HitItem gets called regardless of where
in the line a tap occurs. If the tap occurs in the checkbox (that is, if x is less than
selectIndent), you should do nothing other than calling the inherited functions,
because the inherited function will handle the tap, otherwise you should do
something appropriate.
The method is passed the index of the item that is hit. The index is relative to the
item displayed at the top of the displayed list. This item is always the current entry
of the cursor used by protoSoupOverview, so you can find the actual soup entry
by cloning the cursor and moving it.
func(itemIndex, x, y)
begin
// MUST call the inherited method for bookkeeping
inherited:HitItem(itemIndex, x, y);

[p. 6-34]
if x > selectIndent then
begin
 // get a temporary cursor based on the cursor used
 // by soup overview
local tCursor := cursor:Clone();
 // move it to the selected item
tCursor:Move(itemIndex) ;
 // move the application’s detail cursor to the
 // selected entry
myBaseApp.detailCursor:Goto(tCursor:Entry());
 // usually you will close the overview and switch to
 // some other view
self:Close();
end;
// otherwise, just let them check/uncheck
// which is the default behavior
end
Displaying the protoSoupOverview Vertical Divider 6
The mechanism for bringing up the vertical divider line was not correctly
implemented in protoSoupOverview. You can draw one in as follows:
// set up a cached shape for efficiency
mySoupOverview.cachedLine := nil;
mySoupOverview.viewSetupDoneScript := func()
begin
 inherited:?viewSetupDoneScript();
 local bounds := :LocalBox();
 cachedLine := MakeRect(selectIndent - 2, 0,
 selectIndent - 1, bounds.bottom);
end;
mySoupOverview.viewDrawScript := func()
begin
 // MUST call inherited script
 inherited:?viewDrawScript();
 :DrawShape(cachedLine,
{penPattern: vfNone, fillPattern: vfGray});
end;

[p. 6-35]
Roll Protos 6
You can use the protos described in this section to present roll views in your
applications. A roll view is one that contains several discrete subviews that are
arranged vertically. The roll can be viewed in overview mode, in which each
subview is represented by a one-line description. Any or all of the subviews can be
expanded to full size. The individual subviews are contained in objects based on
protoRollItem.
The Newton system software provides the following roll protos:
■ The protoRoll provides a roll-like view that includes a series of individual
items. The user can see the items either as a collapsed list of one-line overviews
or as full-size views. When the user taps an overview line, all the full-size views
are displayed, with the tapped view shown at the top of the roll. For information
about the slots and methods for this proto, see “protoRoll” (page 5-112) in
Newton Programmer’s Reference. Figure 6-44 shows an example of a
protoRoll.
Figure 6-44 A protoRoll example
■ The protoRollBrowser is similar to protoRoll, except that
protoRollBrowser creates a self-contained application based on the
protoApp, described in “protoApp” (page 1-2) in Newton Programmer’s
Reference. See “protoRollBrowser” (page 5-116) in Newton Programmer’s
Reference for information about the slots and methods for this proto.
Figure 6-45 shows an example of a protoRollBrowser:

[p. 6-36]
Figure 6-45 A protoRollBrowser example
View Classes 6
There are two view classes that you use for pickers:
■ The clOutline view class displays an expandable text outline. Figure 6-46
shows an example.
Figure 6-46 Example of an expandable text outline
Collapsed View Expanded View

[p. 6-37]
■ The clMonthView view class displays a monthly calendar. Figure 6-47 shows
an example.
Figure 6-47 Example of a month view
Specifying the List of Items for a Popup 6
You specify the item list for protoPicker, protoTextList,
protoPopUpButton, proptoPopupInPlace, and PopUpMenu in
an array. In the simplest case, this is an array of strings, but it can contain
different kinds of items:
simple string A string. You can control the pickability of a text item or add
a mark to the display by specifying the text in a frame, as
described in Table 6-1 (page 6-38).
bitmap A bitmap frame or a NewtonScript frame, as returned from
the GetPictAsBits compile-time function. You can
control the pickability of the item or add a mark to the
display by placing the bitmap in a frame, as described in
Table 6-1 (page 6-38).
icon with string A frame that specifies both a string and an icon, as described
in Table 6-2 (page 6-38).
separator line An instruction to display a line that runs the width of the
picker. To display a dashed gray line, specify the symbol
'pickSeparator. For a solid black line, specify the
symbol 'pickSolidSeparator.
two-dimensional grid
A frame describing the grid item, as described in Table 6-3
(page 6-39).
If all the items in the picker list cannot fit into the view, the user can scroll the list
to see more items.
Table 6-1 describes the frame used to specify simple string and bitmap items in the
picker list.
Current day
Selected day

[p. 6-38]
Table 6-2 describes the frame used to specify a string with an icon in the picker list.
Table 6-1 Item frame for strings and bitmaps
Slot name Description
item The item string or bitmap reference.
pickable A flag that determines whether the item is pickable.
Specify non-nil if you want the item to be pickable, or
nil if you don’t want the item pickable. Not-pickable
items appear in the list but are not highlighted and can’t be
selected.
mark A character displayed next to an item when it’s chosen.
Specify a dollar sign followed by the character you want to
use to mark this item if it is chosen. For example,
$\uFC0B
specifies the check mark symbol. (You can use the constant
kCheckMarkChar to specify the check mark character.)
fixedHeight When you give a bitmap, you can give this slot for the first
item in order to force all items to be the same size. If you
use bitmaps in a list that can become large enough to
scroll, you should specify the fixedHeight slot for
every item. You can also use slot this for any item to
specify a height different from other items.
Table 6-2 Item frame for string with icon
Slot name Description
item The item string.
icon A bitmap frame, as returned from the compile-time function
GetPictAsBits. The bitmap is displayed to the left of the
text, and the text is drawn flush against it, unless the
indent slot is specified.
continued

[p. 6-39]
Table 6-3 describes the frame required to specify a two-dimensional grid item in
the picker list.
indent An integer that defines a text indent to use for this item and
subsequent icon/string items. This integer specifies the
number of pixels to indent the text from the left side of the
picker view. You can use it to line up a number of text items
that may have icons of varying width. Specify -1 to cancel
the indent effect for the current and subsequent text items.
The icon is always centered within the indent width.
fixedHeight You can give this slot for the first item in order to force all
items to be the same size. If you use icons in a list that can
become large enough to scroll, you should specify the
fixedHeight slot for every item. You can also use this
slot for any item to specify a height different from other
items. (When you use PopupMenu, you must specify a
fixedHeight slot for the first item, because PopupMenu
ignores the height of the icon.)
Table 6-3 Item frame for two-dimensional grid
Slot Name Description
bits A binary object representing the bitmap of the grid item. A
bitmap is returned in the bits slot in the frame returned by
the compile-time function GetPictAsBits.
The bitmap is a complete picture of the grid item, including
the lines between cells and the border around the outside of the
cells. There must be no extra white space outside the border.
Each cell must be the same size and must be symmetrical.
bounds The bitmap bounds frame, from the bounds slot in the frame
returned by GetPictAsBits.
width The number of columns in the grid (must be non-zero).
height The number of rows in the grid (must be non-zero).
continued
Table 6-2 Item frame for string with icon (continued)
Slot name Description

[p. 6-40]
Note
Picker items can include 1.x bitmaps but not 2.0 shapes. ◆
When a cell is highlighted in a two-dimensional picker item, only the part of the
cell inside the cell frame lines is inverted. You can vary the highlighting effect by
changing the values of the cellFrame and outerFrame slots, which control
how much unhighlighted space to leave for the cell frame lines. An example of how
these values affect cell highlighting is shown in Figure 6-48.
Figure 6-48 Cell highlighting example for protoPicker
cellFrame Optional. The width of the separator line between cells, used
for highlighting purposes. If you don’t specify this slot, the
default is 1 pixel.
outerFrame Optional. The width of the border line around the cells, used
for highlighting purposes. If you don’t specify this slot, the
default is 2 pixels.
mask Optional. A binary object representing the bits for a bitmap
mask. This mask is used to restrict highlighting, or for special
hit-testing. The mask must be exactly the same size as the
bitmap. Cells in the grid are highlighted only if the position
tapped is “black” in the mask.
Table 6-3 Item frame for two-dimensional grid (continued)
Slot Name Description
cellFrame=1

outerFrame=2
cellFrame=3

outerFrame=3
cellFrame=0

outerFrame=0

[p. 6-41]
Summary 6
The following sections summarize the reference information in this chapter.
General Picker Protos 6
protoPopupButton 6
aProtoPopupButton := {
_proto: protoPopupButton,
viewFlags: flags,
viewBounds: boundsFrame,
viewJustify: justificationFlags,
text: string, // text inside button
popup: array, // items in list
ButtonClickScript: function, // called on button tap
PickActionScript: function, // returns item selected
PickCancelledScript: function, // user cancelled
...
}
protoPopInPlace 6
aProtoPopInPlace := {
_proto: protoPopInPlace,
viewBounds: boundsFrame,
viewFlags: constant,
viewJustify: justificationFlags,
text: string, // text inside button
popup: array, // items in list
PickActionScript: function, // returns selected item
PickCancelledScript: function, // user cancelled
...
}
protoLabelPicker 6
aProtoLabelPicker := {
_proto: protoLabelPicker,
viewBounds: boundsFrame,
viewFont: fontSpec,

[p. 6-42]
iconSetup: icon frame,
labelCommands: array, // items in list
iconBounds: boundsFrame, // bounds of largest icon
iconIndent: integer, // indent of text from icon
checkCurrentItem: Boolean, // true to check selected item
indent: integer, // indent of picker from label
textIndent: integer, // indent of text
LabelActionScript:function, // returns selected item
TextSetup: function, // gets initial item
TextChanged: function, // called upon item value change
UpdateText: function, // call to change selected item
PickerSetup: function, // called when user taps label
Popit: function, // call to programmatically
// pop up picker
...
}
protoPicker 6
aProtoPicker := {
_proto: protoPicker,
bounds: boundsFrame,
viewBounds: boundsFrame, // ignored
viewFlags: constant,
viewFormat: formatFlags,
viewJustify: justificationFlags,
viewFont: fontSpec,
viewEffect: effectFlag,
pickItems: array, // items in list
pickTextItemHeight:integer, // height reserved for items
pickLeftMargin: integer, // margin from left of view
pickRightMargin: integer, // margin from right of view
pickTopMargin: integer, // margin above each item in
 // list
pickAutoClose: Boolean, // true to close list after pick
pickItemsMarkable:Boolean, // true to reserve space for
 // check mark before item
pickMarkWidth: integer, // space to reserve for marks
callbackContext: view, // view with pick scripts
PickActionScript: function, // returns selected item
PickCancelledScript:function, // user cancelled
SetItemMark: function, // sets char for check marks
GetItemMark: function, // gets char for check marks
...
}

[p. 6-43]
protoGeneralPopup 6
aProtoGeneralPopup := {
_proto: protoGeneralPopup,
viewBounds: boundsFrame,
viewFlags: constant,
cancelled: Boolean, // true if user cancelled
// pop-up view
context: view, // view with pick scripts
New: // open pop-up view
Affirmative: function, // user taps pop-up view
PickCancelledScript:function, // called in pop-up view
// cancelled
...
}
protoTextList 6
aProtoTextList := {
_proto: protoTextList,
viewBounds: boundsFrame,
viewFont: fontSpec,
viewFormat: formatFlags,
viewLines: integer, // number of lines to show
selection: integer, // index of selected item
selectedItems: arrary, // items in list
listItems: array, // strings or shapes in list
lineHeight: array, // height of lines in list
isShapeList: Boolean, // true if picts instead of text
useMultipleSelections:
Boolean, // true for multiple select
useScroller: Boolean, // true to include scrollers
scrollAmounts: array, // units to scroll
DoScrollScript: function, // scrolls list by offset
ViewSetupFormScript: function, // set up list
ButtonClickScript: function, // returns selected item
...
}
protoTable 6
aProtoTable := {
_proto: protoTable,
viewBounds: boundsFrame,

[p. 6-44]
viewFormat: formatFlags,
def: frame, // protoTableDef table
// definition frame
scrollAmount: integer, // number of rows to scroll
currentSelection: string, // text of selected item
selectedCells: array, // selected cell indexes
declareSelf: symbol, // 'tabbase; do not change
ViewSetupFormScript: function, // set up table
SelectThisCell: function, // called when cell is
selected
...
}
protoTableDef 6
aProtoTableDef := {
_proto: protoTableDef,
tabAcross: integer, // number of columns - must be 1
tabDown: integer, // number of rows in table
tabWidths: integer, // width of table
tabHeight: integer, // height of rows
tabProtos: frame, // references to row templates
tabValues: integer/array, // value/array of values for
// rows
tabValueSlot: symbol, // slot to store tabValues in
tabUniqueSelection:Boolean, // true for single selection
indentX: integer, // do not change: used internally
TabSetUp: function, // called before each row set up
...
}
protoTableEntry 6
aProtoTableEntry := {
_proto: protoTableEntry,
viewClass: clTextView,
viewFlags: flags,
viewJustify: justificationFlags,
viewTransferMode: modeOr,
text: string, // text inside table
ViewClickScript: function, // sets current selection
ViewHiliteScript: function, // highlights selection
...
}

[p. 6-45]
Map Pickers 6
protoCountryPicker 6
aProtoCountryPicker := {
_proto: protoCountryPicker,
viewBounds: boundsFrame,
autoClose: Boolean, // true to close picker on selection
listLimit: integer, // maximum items listed
PickWorld: function, // called when selection is made
...
}
protoProvincePicker 6
aProtoProvincePicker := {
_proto: protoProvincePicker,
viewFlags: constant,
autoClose: Boolean, // true to close picker on selection
listLimit: integer, // maximum items listed
PickWorld: function, // called when selection is made
...
}
protoStatePicker 6
aProtoStatePicker := {
_proto: protoStatePicker,
viewFlags: constant,
autoClose: Boolean, // true to close picker on selection
PickWorld: function, // called when selection is made
listLimit: integer, // maximum items listed
...
}
protoWorldPicker 6
aProtoWorldPicker := {
_proto: protoWorldPicker,
viewBounds: boundsFrame,
autoClose: Boolean, // true to close picker on selection
listLimit: integer, // maximum items listed
PickWorld: function, // called when selection is made
...
}

[p. 6-46]
Text Picker Protos 6
protoTextPicker 6
aProtoTextPicker := {
_proto: protoTextPicker,
label: string, // picker label
indent: integer, // indent
labelFont: fontSpec, // font for label
entryFont: fontSpec, // font for picker line
Popit: function, // user tapped picker
PickActionScript: function, // returns selected item
PickCancelledScript: function, // user cancelled picker
TextSetup: function, // returns text string
...
}
protoDateTextPicker 6
aProtoDateTextPicker := {
_proto: protoDateTextPicker,
label: string, // picker label
date: integer, // initial and currently
// selected date
longFormat: symbol, // format to display date
shortFormat: symbol, // format to display date
PickActionScript: function, // returns selected item
PickCancelledScript:function, // user cancelled picker
...
}
protoDateDurationTextPicker 6
aProtoDateDurationTextPicker := {
_proto: protoDateDurationTextPicker,
label: string, // picker label
labelFont: fontSpec, // display font
entryFont: fontSpec, // picked entry font
startTime: integer, // initial start date
stopTime: integer, // initial end date
longFormat: symbol, // format to display date
shortFormat: symbol, // format to display date

[p. 6-47]
PickActionScript: function, // returns selected item
PickCancelledScript: function, // user cancelled picker
...
}
protoRepeatDateDurationTextPicker 6
aProtoRepeatDateDurationTextPicker := {
_proto: protoRepeatDateDurationTextPicker,
label: string, // picker label
startTime: integer, // initial start date
stopTime: integer, // initial end date
longFormat: symbol, // format to display date
shortFormat: symbol, // format to display date
repeatType: constant, // how often meeting meets
mtgInfo: constant, // repeating meetings
PickActionScript: function, // returns selected item
PickCancelledScript:function, // user cancelled picker
...
}
protoDateNTimeTextPicker 6
aProtoDateNTimeTextPicker := {
_proto: protoDateNTimeTextPicker,
label: string, // picker label
date: integer, // initial date/time
format: symbol, // format to display time
longFormat: symbol, // format to display date
shortFormat: symbol, // format to display date
increment: integer // amount to change time
PickActionScript: function, // returns selected item
PickCancelledScript: function, // user cancelled picker
...
}
protoTimeTextPicker 6
aProtoTimeTextPicker := {
_proto: protoTimeTextPicker,
label: string, // picker label
labelFont: fontSpec, // label display font
entryFont: fontSpec, // picked entry font
indent: integer, // amount to indent text

[p. 6-48]
time: integer, // initial start time
format: symbol, // format to display time
increment: integer, // increment to change
// time for taps
PickActionScript: function, // returns selected item
PickCancelledScript: function, // user cancelled picker
...
}
protoDurationTextPicker 6
aProtoDurationTextPicker := {
_proto: protoDurationTextPicker,
label: string, // picker label
startTime: integer, // initial start time
stopTime: integer, // initial end time
format: symbol, // format to display time
increment: integer, // increment to change
// time for taps
PickActionScript: function, // returns selected item
PickCancelledScript: function, // user cancelled picker
...
}
protoTimeDeltaTextPicker 6
aProtoTimeDeltaTextPicker := {
_proto: protoTimeDeltaTextPicker,
label: string, // picker label
time: integer, // initial time
labelFont: fontSpec, // label display font
entryFont: fontSpec, // picked entry font
indent: integer, //amount to indent text
increment: integer, // increment to change
// time for taps
minValue: integer, // minimum delta value
PickActionScript: function, // returns selected item
PickCancelledScript: function, // user cancelled picker
...
}

[p. 6-49]
protoMapTextPicker 6
aProtoMapTextPicker := {
_proto: protoMapTextPicker,
label: string, // picker label
labelFont: fontSpec, // label display font
entryFont: fontSpec, // picked entry font
indent: integer, // amount to indent text
params: frame,
PickActionScript: function, // returns selected item
PickCancelledScript: function, // user cancelled picker
...
}
protoCountryTextPicker 6
aProtoCountryTextPicker := {
_proto: protoCountryTextPicker,
label: string, // picker label
labelFont: fontSpec, // label display font
entryFont: fontSpec, // picked entry font
indent: integer, // amount to indent text
params: frame,
PickActionScript: function, // returns selected item
PickCancelledScript: function, // user cancelled picker
...
}
protoUSstatesTextPicker 6
aProtoUSstatesTextPicker := {
_proto: protoUSstatesTextPicker,
label: string, // picker label
labelFont: fontSpec, // label display font
entryFont: fontSpec, // picked entry font
indent: integer, // amount to indent text
params: frame,
PickActionScript: function, // returns selected item
PickCancelledScript: function, // user cancelled picker
...
}

[p. 6-50]
protoCitiesTextPicker 6
aProtoCitiesTextPicker := {
_proto: protoCitiesTextPicker,
label: string, // picker label
labelFont: fontSpec, // label display font
entryFont: fontSpec, // picked entry font
indent: integer, // amount to indent text
params: frame,
PickActionScript: function, // returns selected item
PickCancelledScript: function, // user cancelled picker
...
}
protoLongLatTextPicker 6
aProtoLongLatTextPicker := {
_proto: protoLongLatTextPicker,
label: string, // picker label
latitude: integer, // initial latitude
longitude: integer, // initial longitude
labelFont: fontSpec, // label display font
entryFont: fontSpec, // picked entry font
indent: integer, // amount to indent text
PickActionScript: function, // returns selected item
PickCancelledScript: function, // user cancelled picker
worldClock: boolean // do not change
...
}
Date, Time, and Location Pop-up Views 6
protoDatePopup 6
aProtoDatePopup := {
_proto: protoDatePopup,
New: function, // creates pop-up view
PickActionScript: function, // returns selected item
PickCancelledScript: function, // user cancelled picker
...
}

[p. 6-51]
protoDatePicker 6
aProtoDatePicker := {
_proto: protoDatePicker,
selectedDates: array, // selected date
DateChanged: function, // called when date is selected
Refresh: function, // update view with new dates
...
}
protoDateNTimePopup 6
protoDateNTimePopup := {
_proto: protoDateNTimePopup,
New: function, // creates pop-up view
NewTime: function, // called when time changes
PickActionScript: function, // returns selected item
PickCancelledScript: function, // user cancelled picker
...
}
protoDateIntervalPopup 6
protoDateIntervalPopup := {
_proto: protoDateIntervalPopup,
New: function, // creates pop-up view
NewTime: function, // called when time changes
PickActionScript: function, // returns selected item
PickCancelledScript: function, // user cancelled picker
...
}
protoMultiDatePopup 6
protoMultiDatePopup := {
_proto: protoMultiDatePopup,
New: function, // creates pop-up view
PickActionScript: function, // returns selected item
PickCancelledScript: function, // user cancelled picker
...
}

[p. 6-52]
protoYearPopup 6
protoYearPopup := {
_proto: protoYearPopup,
New: function, // creates pop-up view
NewYear: function, // called when year changes
DoneYear: function, // called on close box tap
PickCancelledScript: function, // user cancelled picker
...
}
protoTimePopup 6
protoTimePopup := {
_proto: protoTimePopup,
New: function, // creates pop-up view
NewTime: function, // called when time changes
PickActionScript: function, // returns selected item
PickCancelledScript: function, // user cancelled picker
...
}
protoAnalogTimePopup 6
protoAnalogTimePopup := {
_proto: protoAnalogTimePopup,
New: function, // creates pop-up view
NewTime: function, // called when time changes
PickActionScript: function, // returns selected item
PickCancelledScript: function, // user cancelled picker
...
}
protoTimeDeltaPopup 6
protoTimeDeltaPopup := {
_proto: protoTimeDeltaPopup,
New: function, // creates pop-up view
PickActionScript: function, // returns selected item
PickCancelledScript: function, // user cancelled picker
...
}

[p. 6-53]
protoTimeIntervalPopup 6
protoTimeIntervalPopup := {
_proto: protoTimeIntervalPopup,
New: function, // creates pop-up view
PickActionScript: function, // returns selected item
PickCancelledScript: function, // user cancelled picker
...
}
Number Pickers 6
protoNumberPicker 6
aProtoNumberPicker := {
_proto: protoNumberPicker,
minValue: integer, // minimum value in list
maxValue: integer, // maximum value in list
value: integer, // currently selected value
showLeadingZeros: Boolean, // true to show leading zeros
prepareForClick: function, // called after click is
// processed
ClickDone: function, // called after click is
// processed
...
}
Picture Picker 6
protoPictIndexer 6
aProtoPictIndexer := {
_proto: protoPictIndexer,
viewBounds : boundsFrame,
viewJustify: justificationFlags,
viewFormat : formatFlags,
icon: bitmap, // bitmap with objects
// arranged vertically
iconBBox: boundsFrame, // bitmap bounds within view
numIndices: integer, // # of objects in bitmap
curIndex: integer, // index of current item
IndexClickScript: function, // user taps bitmap
...
}

[p. 6-54]
Overview Protos 6
protoOverview 6
aProtoOverview := {
_proto: protoOverview,
viewBounds : boundsFrame,
viewFlags : constant,
viewFont : fontSpec,
lineHeight: integer, // height of items in pixels
selectIndent: integer, // specifies left margin
nothingCheckable: Boolean, // true for no checkboxes
SelectItem: function, // to record selected items
SetupAbstracts: function, // set up entry
Abstract: function, // return shape given entry
HitItem: function, // called when item is tapped
IsSelected: function // Return true if the item is
// selected
cursor: cursor, // cursor for the items
CheckState: function, // determines if selectable
Scroller: function, // implement scrolling here
SelectItem: function, // records selected items
viewSetupChildrenScript:
function, // Calls SetupAbstracts
...
}
protoSoupOverview 6
aProtoSoupOverview := {
_proto: protoSoupOverview,
autoDeselect: Boolean, // whether to deselect when
// the pen leaves an item
cursor: cursor, // cursor for the entries
Scroller: function, // implement scrolling here
SelectItem: function, // records selected items
Abstract: function, // return shape given entry
IsSelected: function, // returns true if selected
ForEachSelected: function, // called for each selected
// item
...
}

[p. 6-55]
protoListPicker 6
aProtoListPicker := {
_proto: protoListPicker,
declareSelf : symbol, // Set to 'pickBase
defaultJustification :constant,
viewFlags : constant,
viewBounds : boundsFrame,
lineHeight: integer, // height of items in pixels
listFormat: formatFlags,
pickerDef: frame, // defines list behavior
selected: array, // references to selected items
soupToQuery: string, // union soup to query
querySpec: frame, // query to use
selected: array, // modified as user selects
// and deselects item
singleSelect: Boolean, // single selection if non-nil
suppressNew: Boolean, // suppress New button if non-nil
suppressScrollers:Boolean, // suppress scroller if
// non-nil
suppressAZTabs: Boolean, // suppress tabs if non-nil
suppressFolderTabs:Boolean, // suppress if non-nil
suppressSelOnlyCheckbox:Boolean,// suppress if non-nil
suppressCloseBox: Boolean, // suppress if non-nil
suppressCounter: Boolean, // suppress if non-nil
reviewSelections: Boolean, // Selected Only if non-nil
readOnly: Boolean, // items are read-only if
// non-nil
dontPurge: Boolean, // keep unselected refs if
// non-nil
soupChangeSymbol: symbol, // for RegSoupChange method
SoupEnters: function, // syncs up changed soup
SoupLeaves: function, // syncs up changed soup
SetNowShowing: function, // set Selected Only
AddFakeItem: function, // add item to array; update
// screen
GetSelected: function, // returns clone of selected
// array
...
}

[p. 6-56]
protoNameRefDataDef 6
aProtoNameRefDataDef := {
_proto: protoNameRefDataDef,
name: string, // name to identify picker in
// top left corner
class: symbol, // specify class for new name
// references
entryType: symbol, // class for new soup entries
columns: array, // column specifications
singleSelect: Boolean, // single selection if non-nil
soupToQuery: string, // union soup to query
querySpec: frame, // query to use
validationFrame:frame, // checks validity of entry
MakeCanonicalNameRef:function,// make blank name ref
MakeNameRef: function, // make name reference
Get: function, // returns data from specified
// object
GetPrimaryValue:function, // retrieves data from object
HitItem: function, // called when item tapped
MakePopup: function, // called before making pop-up
// view
Tapped: function, // called when tap has been
// handled
New: function, // called when tap on New button
DefaultOpenEditor:function,// open an edit view
OpenEditor: function, // open an custom edit view
NewEntry: function, // returns a new soup entry
ModifyEntry: function, // returns a modified soup entry
Validate: function, // validates paths
...
}
protoPeopleDataDef 6
aProtoPeopleDataDef := {
_proto: protoPeopleDataDef,
entryType: symbol, // class for new soup entries
soupToQuery: string, // union soup to query
primaryPath: symbol, // the primary path column
primaryPathMapper:frame, // maps entry class to data
Equivalent: function, // compares two name refs

[p. 6-57]
Validate: function, // returns array of invalid
// refs
ModifyEntryPath: function, // entry modification of Names
GetRoutingInfo: function, // retrieves routing info
GetItemRoutingFrame:function, // converts routing info
GetRoutingTitle: function, // creates target string
PrepareForRouting:function, // strips extra info
...
}
protoPeoplePicker 6
aProtoPeoplePicker := {
_proto: protoPeoplePicker,
class: symbol, // type of data to display
selected: array, // references to selected items
...
}
protoPeoplePopup 6
aProtoPeoplePicker := {
_proto: protoPeoplePicker,
class: symbol, // type of data to display
selected: array, // references to selected items
context: symbol, // view with PickActionScript
// method
options: array, // options for protoListPicker
PickActionScript: function,
// called when pop-up is closed
...
}
Roll Protos 6
protoRoll 6
aProtoRoll := {
_proto: protoRoll,
viewFlags: constant,
viewBounds: boundsFrame,
items: array, // templates for roll items

[p. 6-58]
allCollapsed: Boolean, // roll collapsed if non-nil
index: integer, // index of item to start
// display at
declareSelf: symbol, // 'roll — do not change
...
}
protoRollBrowser 6
aProtoRollBrowser := {
_proto: protoRollBrowser,
viewBounds: boundsFrame,
viewJustify: justificationFlags,
viewFormat: formatFlags,
title: string, // text for title at top of roll
rollItems: array, // templates for roll items
rollCollapsed: Boolean, // roll collapsed if non-nil
rollIndex: integer, // index of item to start
// display at
declareSelf: symbol, // 'base — do not change
...
}
protoRollItem 6
aProtoRollItem := {
_proto: protoRollItem,
viewBounds: boundsFrame,
viewJustify: justificationFlags,
viewFormat: formatFlags,
overview: string, // text for one-line overview
height: integer, // height of the view in pixels
stepChildren: Boolean, // child views for this roll item
...
}
View Classes 6
clOutlineView 6
myOutline:= {...
viewClass: clOutline,
viewBounds: boundsFrame,

[p. 6-59]
browsers: array, // frame with array of outline
// items
viewFont: fontSpec,
viewFlags : constant,
viewFormat: formatFlags,
clickSound: frame, // sound frame for taps
OutlineClickScript:function, //called when user taps item
...
}
clMonthView 6
theMonth := {...
viewclass: clMonthView,
viewBounds: boundsFrame,
viewflags: constant,
labelFont: fontSpec,
dateFont: fontSpec,
selectedDates: array,
viewSetupFormScript: function,
...
}
Functions 6
PopupMenu(list, options)
IsNameRef(item)
AliasFromObj(item)
EntryFromObj(item)
ObjEntryClass(item)
