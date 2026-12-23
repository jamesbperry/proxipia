# Newton Programmer's Guide 2.0, Chapter 19: Built-in Applications and System Data

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 19-1]
This chapter describes the interfaces to the built-in applications. It also describes
the soup formats used by the built-in applications and the soup format of the
System soup.
You should read the appropriate section of this chapter if your application needs to
interact with any of the built-in applications, receive faxes, use auxiliary buttons, or
access system data. Specifically, the following areas are covered in this chapter:
■ interacting with the Names application and its soup
■ interacting with the Dates application and its soups
■ interacting with the To Do List application and its soup
■ interacting with the Time Zones application
■ interacting with the Notes application and its soup
■ retrieving entries from the Fax soup
■ adding panels to the Prefs and Formula rolls
■ adding auxiliary buttons to other applications
■ creating and managing icons in the Extras Drawer
■ accessing user configuration data and storing application preferences in the
System soup
At the end of this chapter is a summary of all the functions, methods, data
structures, protos, and soup formats that are associated with the material discussed
in this chapter. Everything listed in this summary section is described in more
detail in Newton Programmer’s Reference.

[p. 19-2]
IMPORTANT
Soup formats are subject to change. Applications that rely on soup
formats risk incompatibility with future versions of Newton
software. To avoid future compatibility problems with soup
format changes, you should use the methods provided by the
built-in applications (if any exist) or the global functions
GetSysEntryData and SetSysEntryData to get or change
entries in any of the built-in soups. They allow you to get and set
the values of slots in a soup entry. ▲
Familiarity with Chapter 1, “Overview,” Chapter 5, “Stationery,” and Chapter 11,
“Data Storage and Retrieval,” of this manual is particularly valuable in reading
this chapter.
Note
Future Newton devices may not include all the built-in
applications described in this chapter. ◆
Names 19
This section describes the application program interface (API) to the Names
application. The Names application manages a database of people and places. It
presents information either as a business card, or as a list of all the available
information. These two views are shown in Figure 19-1.
About the Names Application 19
The Names application is built with the NewtApp framework using data definitions
(commonly called “dataDefs”) and view definitions (commonly called “viewDefs”).
This architecture allows extensibility—the addition of new data views, card types,
and card layout styles—without altering the Names application itself. For more
information on dataDefs and viewDefs, see Chapter 4, “NewtApp Applications,”
and Chapter 5, “Stationery.”
The Names application interface allows you to programmatically add complete cards
and add information to an existing card. In addition, several Names methods let
you access information in a Names soup entry.
The Names application can be extended by adding auxiliary buttons, as described
in “Auxiliary Buttons” beginning on page 19-36.
The application is called Names, because that is what the user sees, but in programming the term “cardfile” is used interchangeably and appears in the code.

[p. 19-3]
Figure 19-1 Names application Card and All Info views
Names Compatibility 19
All the Names methods, variables, and constants are new in this version. The
'group, 'owner, and 'worksite types are new. The 'person and 'company
types include many new slots.
The Names application converts incoming soup entries that contain 1.x data into
soup entries that conform to the 2.0 data format. Conversion includes adding
particular slots to soup entries and, in some cases, removing slots. The data
conversion occurs when the Newton receives 1.x entries by beaming, synchronizing
using Newton Connection, restoring from a backup, or updating a 1.x card to 2.0.
A user can beam a card created in version 2.0 to a Newton running an earlier
version of the system and it will read and edit the card, and vice versa.
In addition to changes in the programmatic interface, the 2.0 version has extensive
changes in the user interface to accommodate the increased number of card types,
layout styles, and data.

[p. 19-4]
Using the Names Application 19
This section describes
■ adding a new type of card to the Names application
■ adding a new data item to a card
■ adding a new card layout style
■ using the Names methods
■ using the Names soup
■ using two protos with pickers for personae and emporia
Adding a New Type of Card 19
The New button on the Names status bar creates its picker by looking at the
registered dataDefs for the Names application. All dataDefs whose superSymbol
slot is set to 'Names show up in the New picker. When the user picks a choice, the
MakeNewEntry routine defined for that dataDef is called.
Built-in choices on the New picker include Person, Company, and Group. You
can create a new type of card for the Names application by supplying a new
data definition.
In addition to the usual slots found in a dataDef frame, Names dataDefs contain
two special slots, overviewIcon and viewsToDisplay.
These slots are described in “Names Data Definition Frame” (page 16-2) in Newton
Programmer’s Reference. For information on dataDefs in particular, and stationery
in general, see Chapter 5, “Stationery.”
Adding a New Data Item 19
The Add button on the Names status bar allows the user to add new items of
information to a card, such as a phone number or an address for a person. There is
a Custom choice on the Add picker (pop-up menu), through which the user can
create special data items that contain a simple text field. However, you can
programmatically add new choices to the picker by creating and registering new
view definitions with the Names application.
The Add button creates its picker from the viewDefs registered for the card type of
the current card. Of these, only viewDefs whose type slot is set to 'editor show
up in the Add picker.
Names viewDefs must contain a special slot called infoFrame, in addition to
those slots required of all viewDefs. The infoFrame slot is described in “Names
View Definition Frame” (page 16-3), and the slots common to all viewDefs are
described in “viewDef Frame” (page 4-1) in Newton Programmer’s Reference.

[p. 19-5]
Here is an example of an infoFrame for a Names viewDef defining a view that
has two fields, Make and Model:
infoFrame:{checkPaths: '[carMake, carModel],
 checkPrefix: '[true, [pathExpr: carInfo]],
 stringData: nil,
 format: "^?0Make: ^0\n||^?1Model: ^1||" }
When chosen from the Add picker the first time, this view initially fills in the
carMake and carModel slots in the soup entry with the user’s entries. If chosen
again, this view creates an array called carInfo containing one frame for each
additional data set. These frames would look like this:
{carMake: make, carModel: model}
The reason this is necessary is that after information for the first car is entered, the
soup entry will contain the slots carMake and carModel. The information for the
second car could not also be stored in the carMake and carModel slots of the
soup entry. Instead a carInfo slot is added to the soup entry, this slot holds a
frame containing carMake and carModel slots.
When a view from the Add picker is instantiated, the system creates a slot called
selectedPath in the view that was instantiated. This slot is set to the path
expression where data should be entered (or to nil if the data should be entered
directly into the soup entry). For example, when chosen from the Add picker the
first time, the view in this example would have its selectedPath slot set to nil,
meaning that the information should be put directly into the soup entry. When
chosen from the picker the second time, the selectedPath slot is set to
[pathExpr: carInfo, 0], to indicate that the new car information should go
into the first frame in the carInfo array. The third time, selectedPath is set to
[pathExpr: carInfo, 1], and so on.
Adding a New Card Layout Style 19
When the “Card” layout is selected in the Show picker, the Names application
looks at the cardType slot of the current card to determine which kind of business
card layout to use for that card. You can create new viewDefs and register them
with the Names application to use a custom card layouts. Card viewDefs must have
the type slot set to 'bizcard, and must contain a bizCardNum slot and a
bizCardIcon slot.
The bizCardNum slot contains an integer that corresponds to the value stored in
the cardType slot of the card entries. The values 0-6 correspond to the business
card layouts that are built into the system. You should pick integers over 1,000 to
use as a bizCardNum, and register your number with Newton DTS.

[p. 19-6]
The bizCardIcon slot contains an icon representing the new layout, to be shown
in the Card Style view, where the user can change the type of card layout to use for
a particular card. This icon should be 38x23 since this is the size of the built-in icons.
Adding New Layouts to the Names Application 19
The Show picker allows the user to chose from the two built-in layouts: Card and
All Info. You can programmatically add a new layout by calling the Names method
AddLayout. It takes a single parameter, which is the layout to add. This layout
should be based on the newtLayout proto, and must include the following slots:
name A string shown in the Show picker.
symbol A symbol, which includes your developer signature, uniquely
identifying this layout. This symbol must be passed to the
EnsureInternal function.
type Set this slot to the symbol 'viewer.
protection Set this slot to the symbol 'private.
For more details see AddLayout (page 16-8), and its counterpart function
SafeRemoveLayout (page 16-13) in Newton Programmer’s Reference.
Using the Names Methods and Functions 19
There are a number of methods provided by the Names application. To obtain a
reference to the Names application in order to send these methods, use the
following code:
GetRoot().cardfile
Note that future Newton devices may not include the Names application. You should
therefore check for the existence of the Names application before trying to access
it. Use the following code to test for this:
if GetRoot().cardfile then ...
The methods provided allow you to
■ add a new card (AddCard)
■ add data to an existing card (AddCardData)
■ turn to a particular card if Names is open (ShowFoundItem)
■ open the Names application to a particular card (OpenTo)
■ replace ink data in a card with a string (ReplaceInkData)
■ add an action to the Action picker (RegNamesRouteScript)

[p. 19-7]
■ get information from Names soup entries
n for credit/phone card information (BcCreditCards)
n for custom fields information (BcCustomFields)
n for e-mail address information (BcEmailAddress)
n for e-mail network information (BcEmailNetwork)
n for phone number information (BcPhoneNumber)
These functions and methods are all described in Newton Programmer’s Reference.
Using the Names Soup 19
The Names application stores its data in the ROM_CardFileSoupName (“Names”)
soup. Entries in this soup are frames for either a person, an owner, a group, a
company, or a worksite card.
The soup formats for each of these types of entries are described in “Names Soup
Format” (page 16-15) in Newton Programmer’s Reference. A list of these frames is
available in the Summary; see “Names Soup” (page 19-49).
To avoid future compatibility problems with soup format changes, you should use
the Names methods provided for getting or setting information in the Names soup.
If none is available for getting the information you want, use the global functions
GetSysEntryData and SetSysEntryData to get or change entries in any of
the built-in soups. They allow you to get and set the values of slots in a soup entry.
If you don’t use these functions to get and set entry slots in the built-in soups, your
application may break under future versions of system software.
Using the Names Protos 19
The Names application uses two protos which are available to you:
protoPersonaPopup and protoEmporiumPopup. These protos provide
pickers that maintain lists of personae and emporia. Personae are people who use
the Newton device, and emporia are places where the Newton device is used.
Note that you can get the information on the current owner and worksite from
the user configuration data stored by the system. This data is described in
“System Data” beginning on page 19-44.
protoPersonaPopup 19
This proto is used for a picker that lets the user maintain and switch between
different owner cards, or “personae.” Here’s an example:

[p. 19-8]
The diamond appears only if there is more than one owner card; otherwise you see
just a name without a diamond. Tapping the name produces a picker showing the
names of all owner cards stored by the Names application in this Newton device.
protoEmporiumPopup 19
This proto is used for a picker that lets the user maintain and switch between different
information relevant to various locations where she may be. Here’s an example:
When the user chooses a different city, information like time zone, area code, and
so on is changed to reflect the different location. Choosing “Other City” allows the
user to pick a different city anywhere in the world.
Dates 19
This section describes the Dates API. The Dates application manages meetings and
events, and is closely integrated with the To Do List application. Dates can display
the user’s schedule by day, week, month, and year. It also integrates its information
with the To Do List in the Day’s Agenda view. Figure 19-2 shows the Day and the
Day’s Agenda views.
About the Dates Application 19
The Dates application interface consists of many methods of the calendar object
(for a list, see “Summary” beginning on page 19-46). Always use these methods to
access or modify Dates application data. Even though the soup format is
documented for your information, do not directly modify Dates soup entries,
except for any special slots that you might want to add and maintain yourself.
The Dates application can schedule meetings and events.
■ A meeting is an entry for a specific time during the day. People can be invited
and the meeting can be scheduled for a particular location. Note that meetings
use two kinds of icons, one for regular meetings and a special icon for weekly
meetings (meetings that repeat at the same time each week).
■ An event is an entry for a day but not for a particular time during that day.
Examples include a birthday, an anniversary, or a vacation. Events are entered
into the blank space at the top of the Dates application while in the Day view.
Events use three kinds of icons: one for single-day events, one for multiday
events, and one for annual events (such as birthdays).

[p. 19-9]
Figure 19-2 Dates application Day and Day’s Agenda views
Meetings and events can repeat. That is, they can recur on one or more days in
addition to the original meeting or event date.
The application is called Dates, because that is what the user sees, but in
programming the term “calendar” is used interchangeably and appears in the code.
Dates Compatibility 19
This section describes Dates features that are new, changed, or obsolete in system
software version 2.0, compared to 1.x versions.
■ All the Dates methods, variables, and constants described in this chapter are new.
■ The following slots are new in Dates soup meeting frames: class,
instanceNotesData, mtgIconType, mtgInvitees, mtgLocation, and
version. In addition, the mtgText slot may contain a rich string instead of a
plain string.
■ Dates soup notes frames are new; see “Notes Frames” (page 16-62) in Newton
Programmer’s Reference.
■ The Dates application converts incoming soup entries that contain 1.x data into
soup entries that conform to the 2.0 data format. Conversion includes adding
particular slots to soup entries and, in some cases, removing slots. The data
conversion occurs when the Newton receives 1.x entries by beaming,
synchronizing using the Newton Connection Kit, or restoring from a backup.

[p. 19-10]
■ In addition to changes in the programmatic interface, the 2.0 version has
extensive changes in the user interface.
■ In system software version 1.x, the Dates application allowed notes (text and
graphics) to be written without an associated meeting marker. In system
software 2.0, such notes, previously called annotations, cannot be written.
Annotations imported via Newton Connection Kit from a 1.x system are still
visible and editable, however. As in version 1.x, these objects are stored in the
ROM_CalendarSoupName soup.
■ In 1.x versions, all instances of a repeating meeting or repeating events share the
same set of notes. A repeating meeting is one that recurs at a periodic time
interval. In 2.0, notes of a repeating meeting and repeating events are local to
each occurrence of the meeting. When a 1.x repeating meeting is converted to
2.0 format, all the notes are typically added to the meeting instance whose
meeting slip the user opens first.
Using the Dates Application 19
This section describes
■ adding meetings or events
■ deleting meeting or events
■ finding meetings or events
■ moving meetings or events
■ getting and setting information for meetings or events
■ creating and using a new meeting type
■ performing miscellaneous operations
■ controlling the Dates display
■ using the Dates soups
To get a reference to the Dates application, in order to send it the messages
described in this section, use this code:
GetRoot().calendar;
Note that future Newton devices may not include the Dates application. You should
therefore check for the existence of the Dates application before trying to access it.
Use the following code to test for this:
if GetRoot().calendar then ...

[p. 19-11]
Adding Meetings or Events 19
You can programmatically add meetings and events by using the
AddAppointment and AddEvent methods. You should use these methods rather
than adding entries in the Dates soups directly.
Here are some examples of adding meetings. Note that the parameters to
AddAppointment are (mtgText, mtgStartDate, mtgDuration,
repeatPeriod, repeatInfo).
■ To schedule a one-hour lunch appointment:
GetRoot().calendar:AddAppointment("lunch with Ellen",
StringToDate("6/30/95 11:30am"), 60, nil, nil);
■ To schedule a twice weekly meeting on Mondays and Wednesdays:
GetRoot().calendar:AddAppointment("design meeting",
StringToDate("11/6/95 10:30am"), 60, 'weekly, [1, 3]);
■ To schedule a yearly party engagement at New Year’s Eve:
GetRoot().calendar:AddAppointment("New Year’s Eve Party",
StringToDate("12/31/96 9:00pm"), 120, 'yearly, nil);
Here are some examples of adding events; note that the parameters to AddEvent
are: (mtgText, mtgStartDate, repeatPeriod, repeatInfo).
■ To schedule an event:
GetRoot().calendar:AddEvent("buy flowers",
StringToDate("6/30/95"), nil, nil);
■ To schedule a birthday that repeats yearly:
GetRoot().calendar:AddEvent("George's birthday",
StringToDate("2/22/95"), 'yearly, nil);
■ To schedule Mother’s Day:
GetRoot().calendar:AddEvent("Mother's Day",
StringToDate("5/14/95"), 'yearlyByWeek, nil);

[p. 19-12]
Deleting Meetings and Events 19
The Dates application provides three methods for deleting meetings or events:
DeleteAppointment, DeleteRepeatingEntry, and DeleteEvent.
These three methods all take the same parameters, as in
DeleteAppointment(mtgTextOrFrame,mtgStartDate,deleteOneOnly). The
meeting or event to be deleted can be identified in one of two ways:
■ By matching the title (in the mtgTextOrFrame parameter) and the start date (in
the mtgStartDate parameter) of the meeting or event.
■ By passing in a meeting frame for the mtgTextOrFrame parameter. A meeting
frame can be obtained either by calling one of two searching methods
(FindAppointment or FindExactlyOneAppointment) described in
“Finding Meetings or Events” (page 19-13), or by querying one of the Dates
soups, described in “Dates Soup Formats” (page 16-56) in Newton
Programmer’s Reference.
As is explained in “Using the Dates Soups” (page 19-22), repeating meetings and
events are stored as a single soup entry (meeting frame) in either the “Repeat
Meetings” or “Repeat Notes” soups. Calling DeleteAppointment or
DeleteEvent with a meeting title and start date (as in the first bullet above)
deletes only that instance of a repeating meeting or event. However, calling one of
these methods with a meeting frame (as in the second bullet above) stored in one of
these two soups deletes the entire series. DeleteRepeatingEntry deletes the
entire series of repeating events or meetings, regardless of whether a meeting frame
or the title and start date of an event or meeting is used.
Here are some examples of deleting meetings or events of different types:
■ To delete a meeting by title/start time:
GetRoot().calendar:DeleteAppointment ("lunch with Ellen",
StringToDate("6/30/95 11:30am"), true);
■ To delete the same meeting passing in a meeting frame returned by
FindExactlyOneAppointment:
GetRoot().calendar:DeleteAppointment
(GetRoot().calendar:FindExactlyOneAppointment
("lunch with Ellen",
nil,
StringToDate("6/30/95 11:30am"),
'Meeting),
nil, // these last two params. are ignored when
nil); // supplying a meeting frame.

[p. 19-13]
■ To delete a single instance of the repeating event created in “Adding Meetings
or Events”:
GetRoot().calendar:DeleteEvent ("George's birthday",
StringToDate("2/22/95"), true);
■ To delete the whole series of George’s birthdays by passing in a meeting frame
for a repeating meeting:
GetRoot().calendar:DeleteEvent
( GetRoot().calendar:FindAppointment
("George's birthday",
nil,
StringToDate("2/22/95"),
'RepeatingEvent,
nil)
[0], //FindAppointment returns an array
nil, // again, these two params. are ignored
nil);
■ The preferred way to delete the repeating event series is by calling
DeleteRepeatingEntry:
GetRoot().calendar:DeleteRepeatingEntry
("George's birthday", StringToDate("2/22/95"), true);
Finding Meetings or Events 19
The Dates application provides two methods to find meetings or events in one of
the Dates soups: FindAppointment and FindExactlyOneAppointment.
The FindAppointment method takes the following parameters:
FindAppointment(mtgText, findWords, dateRange, type,
maxNumberToFind). The FindExactlyOneAppointment method shares the
same first four parameters, but (not surprisingly) does not use a maxNumberToFind
parameter. The FindExactlyOneAppointment method functions exactly like
FindAppointment, except that if more than one meeting or event fits the search
criteria, an exception (error -48418) is thrown.
The following examples show how to find meetings with these two methods:
■ To find all meetings in the month of June 1995 with the word “lunch” in the title
or the notes:
GetRoot().calendar:FindAppointment
(nil,
'["lunch"],

[p. 19-14]
[StringToDate("6/1/95 12:00am"),
StringToDate ("6/30/95 11:59pm")],
nil,
nil);
■ To find the unique meeting in the month of June with the word “lunch” in the
title or the notes, and handle the possibility of an exception being thrown if this
criterion is not unique:
try
GetRoot().calendar:FindExactlyOneAppointment
(nil,
'["lunch"],
[StringToDate("6/1/95 12:00am"),
StringToDate("6/30/95 11:59pm")],
nil);
onexception |evt.ex| do
if CurrentException().data.errorCode = -48418
then //handle this case
else Rethrow()
The Dates application also provides a method, FindNextMeeting, which returns
an array with the meeting start date and duration, for the first meeting after a
specified time. The FindNextMeeting method is thus particularly useful for
finding an open time slot in the user’s schedule.
■ Here is an example, which finds the next meeting after 2 P.M. on November 1, 1996:
GetRoot().calendar:FindNextMeeting
(StringToDate("11/1/96 2pm"));
Moving Meetings and Events 19
To move an appointment programmatically you employ the MoveAppointment
method.
■ Here is an example; note that the parameters to MoveAppointment are:
(mtgText,mtgStartDate,newStartDate,newDuration).
GetRoot().calendar:MoveAppointment(
"Job Review",
StringToDate("9/1/96 9:30am"),
StringToDate("9/8/96 4:00pm"),
nil //do not change duration
);

[p. 19-15]
■ To move a meeting half an hour earlier and give it a different (90 minute)
duration:
GetRoot().calendar:MoveAppointment(
"lunch with Ellen",
StringToDate("6/30/95 12:00pm"),
StringToDate("6/30/95 11:30am"),
90);
MoveOnlyOneAppointment works just like MoveAppointment except that if
it finds a nonexception instance of a repeating meeting or event that fits the criteria,
it moves only that instance. MoveAppointment would move all the
nonexceptions in that case.
■ To move a single occurrence of a repeating meeting:
GetRoot().calendar:MoveOnlyOneAppointment(
"design meeting",
StringToDate("11/13/95 10:30am"),
StringToDate("11/14/95 2:00pm"),
nil);
The IncrementMonth function can be especially useful when moving
appointments.
■ This example moves an appointment two months ahead:
GetRoot().calendar:MoveAppointment(
"lunch with Ellen",
StringToDate("6/30/95 12:00pm"),
IncrementMonth(StringToDate("6/30/95 11:30am"),2),
nil);
Getting and Setting Information for Meetings or Events 19
There are a number of Dates methods that get/set information stored in the
Dates soups:
■ Set a stop date for a repeating meeting with SetRepeatingEntryStopDate.
■ Set an alarm for a meeting with SetEntryAlarm.
■ Get or set the meeting invitees with GetMeetingInvitees and
SetMeetingInvitees.
■ Get or set a meeting location with GetMeetingLocation and
SetMeetingLocation.
■ Get or set the meeting notes with GetMeetingNotes and
SetMeetingNotes.

[p. 19-16]
■ Get or set the meeting icon type with GetMeetingIconType and
SetMeetingIconType.
The remainder of this section presents sample code that uses these methods. You
may wish to look at the summary section at the end of this chapter to see what the
parameters to these methods are.
// useful abbreviations
cal := GetRoot().calendar;
mtgName := "App Design Mtg";
mtgDur := 60;
startDate := StringToDate("2/20/96 12:00pm");
appDueDate := StringToDate("7/23/96 12:00pm");
// schedule a weekly meeting at noon Tuesdays (2/20/96
// falls on a Tuesday)
cal:AddAppointment(mtgName,startDate,mtgDur,'weekly,nil);
// we stop having these meetings when app is due
cal:SetRepeatingEntryStopDate(mtgName,startDate,
appDueDate);
// set a 15-minute advance notice alarm for the meeting
cal:SetEntryAlarm (mtgName, startDate, 15);
// Add an invitee to the meeting. We know that there are
// presently no invitees, since we have just created this
// meeting. But in general, you would add to the present
// list of invitees. Here we add to the (empty) array.
invitees := cal:GetMeetingInvitees(mtgName,startDate);
AddArraySlot(invitees,{name:{first:"Jan",last:"Smith"}});
cal:SetMeetingInvitees(mtgName, startDate, invitees);
// set the location of a meeting to a place not in the
// Names soup
cal:SetMeetingLocation(mtgName, startDate, "Blue Room");
// if the meeting is not in the Blue Room beep
theRoom = cal:GetMeetingLocation(mtgName, startDate)
if not strEqual ("Blue Room", theRoom.company)
then GetRoot():SysBeep();

[p. 19-17]
// get the notes of the last meeting. If there are no
// meeting notes, GetMeetingNotes returns nil
meetingNotes := cal:GetMeetingNotes(mtgName, appDueDate);
// add a paragraph to these notes, then set the meeting
// notes to this new array. Note, how care is taken
// not to overwrite any existing notes.
newNote := {viewStationery : 'para,
 text : "Last Design Meeting",
 viewBounds : SetBounds(5, 5, 10, 10)
 }; //Bounds will be expanded
//by system
if meetingNotes then
begin
lowestBottom := 0;
foreach elem in meetingNotes do
if elem.viewBounds.bottom > lowestBottom then
lowestBottom := elem.viewBounds.bottom;
newNote.viewBounds.top := lowestBottom + 5;
newNote.viewBounds.bottom := lowestBottom + 50;
AddArraySlot(meetingNotes, newNote);
end;
else
meetingNotes := [newNote];
// Now add the new note array to the meeting
cal:SetMeetingNotes (mtgName,AppDueDate,meetingNotes);
// check if the icon is of type 'WeeklyMeeting
// if it isn’t make it so
if NOT (cal:GetMeetingIconType( mtgName, startDate)
= 'WeeklyMeeting)
then cal:SetMeetingIconType(mtgName, startDate,
'WeeklyMeeting);
Creating a New Meeting Type 19
You can programmatically add new meeting types by calling the Dates method
RegMeetingType. The meeting type will appear in the New picker in the Dates
status bar. The RegMeetingType method takes two parameters, a symbol
identifying the meeting type—which should include your developer signature—

[p. 19-18]
and a frame containing the definition of the new meeting type. This frame has the
following slots; see “RegMeetingType” (page 16-48) in Newton Programmer’s
Reference for full details:
Slot description
item Required. A string that is the meeting type name to appear in
the New picker.
icon Required. The icon shown in the New picker. It should be no
larger than 24x15 pixels.
NewMeeting Required. Method called if the user chooses this meeting type
in the New picker.
smallIcon Optional. The icon displayed in the meeting slip. It should be
no more than 12 pixels high. If this icon is not provided,
icon is used, which may look ugly.
OpenMeeting Optional. Method called when user taps an icon for a
meeting or event of this type. If this method is not provided,
Dates opens the default meeting slip.
memory Optional. Where to store meeting titles of this type.
The NewMeeting method is passed in the date and time the note was created and
the viewBounds of the Dates application. It must create a meeting (or event)
using either AddAppointment (or AddEvent), and must add a slot to the
appointment created called meetingType. This slot must be set to the symbol
that identified the meeting type in the call to RegMeetingType. Remember to
call EntryChange to save this new slot.
If NewMeeting returns the meeting (or event) created, Dates then opens the
default meeting slip. You may also return nil from NewMeeting, in which case
you must have already opened the meeting slip from within NewMeeting. The
meeting slip should be opened by using the Dates method RememberedOpen,
which records this so that Dates can close the view, if Dates is closed. Use
RememberedClose to close this view.
If you do define a custom meeting slip, you should also define an OpenMeeting
method. This method is called when the user taps an icon of the type you have
created. For more information see OpenMeeting (page 16-50) in Newton
Programmer’s Reference.

[p. 19-19]
Examples of Creating New Meeting Types 19
The following example code registers a new meeting type for a monthly meeting:
GetRoot().calendar:RegMeetingType (
'|MonthlyMeeting:MySig|,
{ item: "Monthly Meeting",
icon: myIcon,
smallicon: mySmallIcon,
NewMeeting: func(date, parentBox)
begin
local appt:= GetRoot().calendar
:AddAppointment ("",date, 60,
'monthly, nil);
appt.meetingType:=
'|MonthlyMeeting:MySig|;
EntryChange(appt);
appt; // the calendar will open the
// default meeting slip if we
// return the new appointment
end,
});
To register a new meeting type for a monthly event with a custom meeting slip:
GetRoot().calendar:RegMeetingType (
'|Monthly Event:MySig|,
{ item: "Monthly Event",
icon: myIcon,
smallicon: mySmallIcon,
NewMeeting: func(date, parentBox)
begin
local appt := GetRoot().calendar
:AddEvent("", date, 'monthly, nil);
appt.meetingType := '|MonthlyEvent:MySig|;
EntryChange(appt);
:OpenMeeting(appt,date,cal:GlobalBox());
nil; // tells calendar not to open
// default meeting slip
end,
OpenMeeting: func(meeting, date, parentBox)
begin
local cal := GetRoot().calendar;

[p. 19-20]
local slip :=
BuildContext(
{_proto: protoFloater
viewFlags:vClickable + vFloating +
vApplication + vClipping,
viewJustify:0,
viewBounds:SetBounds (
parentBox.left+40,
parentBox.top+40,
parentBox.right-40,
parentBox.bottom-100),
declareSelf:'base,
stepChildren:
[
{viewStationery: 'para,
text: "test slip",
viewBounds:RelBounds(10, 10,50, 20)
},
{_proto: protoCancelButton,
buttonClickScript: func()
//closes the view and tells
//calendar the view was closed
AddDeferredSend(
cal,
'RememberedClose,
[base]),
}
],
});
// open the view and tell Dates it was opened
GetRoot().calendar:RememberedOpen(slip);
nil; // tells Dates not to open
// default meeting slip
end,
});
Miscellaneous Operations 19
Dates provides a number of methods that have not been mentioned elsewhere:
■ DisplayDate displays meetings in the Dates application, To Do items, or the
agenda for a specified date.
■ GetSelectedDates returns an array of the currently selected and
displayed dates.

[p. 19-21]
■ OpenMeetingSlip opens the meeting slip for a specific meeting or event.
■ RegInfoItem adds and UnRegInfoItem or deletes an item in the Info picker
in the base view of the Dates application. This example shows how to add a
command that displays the next day’s To Do List to the Info button:
GetRoot().calendar:RegInfoItem('|NextDayToDo:MyApp|,
 { item: "Next Day's To Do",
doAction: func()
begin
local cal := GetRoot().calendar;
cal:DisplayDate
(cal:GetSelectedDates() [0]
+(24*60),'ToDoList);
end;
});
Controlling the Dates Display 19
There are two system variables you can set to control specific features of the Dates
display: firstDayOfWeek and useWeekNumber.
The Dates variable firstDayOfWeek specifies what the first day of the week
should be, for display purposes. It holds an integer value from 0 to 6, where 0
means Sunday, 1 means Monday, and so on. The default value is 0, which means
that by default all months show Sunday as the first day of the week.
Once this value has been set, all new views of the class clMonthView and views
that display meeting frequency reflect the new value, but existing views must be
closed and reopened to reflect the new value. This variable is part of the
system-stored user configuration data (the Dates application checks there first), or
in the locale bundle frame (Dates checks there next).
The Dates variable useWeekNumber controls display of a week number in the
upper-left corner of the Dates view. If this slot is non-nil, the Dates application
displays the week number there. The first week of the year is number 1 and the last
week is number 52. This variable is a slot in the locale bundle frame.
To get and set the value of user configuration variables, use the functions
GetUserConfig and SetUserConfig; this frame and the two functions are
described in “System Data” (page 19-44). To return the current locale bundle
frame, use the global function GetLocale.

[p. 19-22]
Using the Dates Soups 19
The Dates application stores meeting and event information and notes in the
following soups:
The slot structures of meeting frames and note frames are described in “Meeting
Frames” (page 16-57) and “Notes Frames” (page 16-62) in Newton Programmer’s
Reference. A list of these frames is available in the Summary; see “Dates Soups”
(page 19-52).
Although the format of the various Dates soups is documented in this section, you
should not directly change entries. It is best to use the methods supplied by the
Dates application to get and set entries.
To Do List 19
This section describes the To Do List API. The To Do List application is integrated
into the Dates application; it is accessed through the Dates Show button. The To Do
List is shown in Figure 19-3.
About the To Do List Application 19
The To Do List API allows you to create To Do List items programmatically, check
them off, obtain them according to date and other criteria, and remove them by date
and other criteria.
Soup (name string) Description
ROM_CalendarSoupName
(“Calendar”)
Entries are meeting frames for nonrepeating
meetings.
ROM_RepeatMeetingName
(“Repeat Meetings”)
Entries are meeting frames for repeating
meetings and notes frames for notes associated
with specific instances of a repeating meeting. A
single meeting frame entry describes all the
instances of a repeating meeting.
ROM_CalendarNotesName
 (“Calendar Notes”)
Entries are meeting frames for nonrepeating
events.
ROM_RepeatNotesName
(“Repeat Notes”)
Entries are meeting frames for repeating events
and notes frames for notes associated with
specific instances of a repeating event.

[p. 19-23]
Figure 19-3 The To Do List application
To Do List Compatibility 19
Version 2.0 reads and converts all 1.x To Do List soups. It does not reproduce
styling of text, because 2.0 doesn’t support styling. It does not allow shapes and
sketches in a task, so shapes and sketches are thrown away.
Because the internal structure of the 2.0 To Do List soup is completely different
from that of the 1.x version, when you transmit a 2.0 soup to a 1.x system it creates
a 1.x entry.
Using the To Do List Application 19
This section provides information about the use of the To Do List soup and
methods. To obtain a reference to the To Do List in order to send it messages, use
the following code:
GetRoot().calendar:GetToDo();
Note that future Newton devices may not include the To Do List application. You
should therefore check for the existence of the To Do List application before trying
to access it. Use the following code for this test:
if GetRoot().calendar then
if GetRoot().calendar:?GetToDo() then ...

[p. 19-24]
Also, note that some of these methods only work when the To Do List is open. You
can ensure the To Do List is open by calling the Dates method DisplayDate
passing in 'toDoList for the format parameter as in the following code:
//open Dates and make it show today’s To Do List
GetRoot().calendar:Open();
GetRoot().calendar:DisplayDate(time(),'toDoList);
This section describes
■ creating and removing To Do tasks
■ accessing tasks
■ checking-off tasks
■ using miscellaneous To Do List methods
■ using the To Do List soup
Creating and Removing Tasks 19
There are two To Do List methods that add a task: CreateToDoItem and
CreateToDoItemAll. The CreateToDoItem method takes four parameters, as
in CreateToDoItem(date,richString,reminder,frequency). The
CreateToDoItemAll method takes two additional parameters, priority and
completed, which set the priority and completion status of the new task.
The following code example adds a task to today’s To Do List:
GetRoot().calendar:GetToDo():CreateToDoItem (time(),
"test", nil, nil);
The To Do List GetToDoEntry method (discussed in “Accessing Tasks” beginning
on page 19-24) will also create a soup entry if one does not exist for that date.
To remove tasks, use the To Do List method RemoveOldToDoItems, which
removes either all or those tasks that have been marked-off before a specific date.
The following code sample removes all the nonrepeating To Do List tasks in the
twentieth century:
GetRoot().calendar:GetToDo():
RemoveOldToDoItems(StringToDate("1/1/2000"),'all,nil);
Accessing Tasks 19
The To Do List provides three methods for accessing tasks:
■ GetToDoItemsForThisDate
■ GetToDoEntry
■ GetToDoItemsForRange.

[p. 19-25]
GetToDoItemsForThisDate returns an array of tasks. Tasks are elements of
the array stored in the topics slot of a day’s soup entry. For the structure of these
frames, see “To Do List Soup Format” (page 16-77) in Newton Programmer’s
Reference. The following code example obtains today’s tasks:
todaysTasksArray := GetRoot().calendar:GetToDo():
GetToDoItemsForThisDate(time());
GetToDoEntry returns an array of soup entries for a specific day. Since the To
Do List stores tasks in a soup entry for each day, this array will contain an element
for each store that has a task stored under that day. The following code example
obtains today’s soup entries:
todaysEntries := GetRoot().calendar:GetToDo():
GetToDoEntry(time(),nil);
Note
The GetToDoEntry method requires that the To Do
List be open. ◆
GetToDoItemsForRange returns an array of frames for each day in the range
passed in. The following code example retrieves the tasks for the next seven days:
nextWeeksTasks := GetRoot().calendar:GetToDo():
GetToDoItemsForRange(time(), time() + 7*24*60);
There is also a To Do List method, NextToDoDate(date), which returns the
date of the next task on or after date. This method can be useful in this context.
Checking-Off a Task 19
A tasks is marked as completed with the To Do List method SetDone. This
method requires the To Do List to be open; you can make sure the To Do List is
open by calling the Dates method DisplayDate. The following code sample
marks off a task:
//open Dates and make it show today’s To Do List
GetRoot().calendar:Open();
GetRoot().calendar:DisplayDate(time(),'toDoList);
//get a reference to today’s tasks
todaysTasksArray := GetRoot().calendar:GetToDo():
GetToDoItemsForThisDate(time());
//find a task that says "test"
for i := 0 to length(todaysTasksArray) - 1 do
if StrEqual (todaysTasksArray[i].text, "test") then

[p. 19-26]
begin
theTask := todaysTasksArray[i];
theIndex := i;
end;
//and mark it as done
GetRoot().calendar:GetToDo():
SetDone(theIndex,theTask,true,nil,nil);
The third parameter to SetDone determines whether a task is checked off; passing
nil unchecks it.
Miscellaneous To Do List Methods 19
The To Do List also provides the following methods:
■ GetTaskShapes and GetToDoShapes return the shapes necessary to draw
tasks, which are used for printing.
■ LastVisibleTopic returns the index in the topics array of the last
task drawn.
■ SetPriority sets the priority of a task. (This method requires the To Do List
to be open.)
■ EnsureVisibleTopic scrolls the To Do List as necessary to ensure that a
task is visible. (This method requires the To Do List to be open.)
Using the To Do List Soup 19
The To Do List stores its data in the “To Do List” soup. Entries in this soup are
frames for either a particular day, or for all repeating to do items.
In this soup, each day has a single entry that includes a topics slot, which is an
array of tasks for that day. All repeating tasks are saved in a single entry, with a
date slot of 0.
If one day is represented by an entry on each of several stores of the soup—for
example, if there was one entry in internal store and one on a storage card—the To
Do List merges the entries for display purposes. The entries are not actually moved
from one store to another in this process.
For information about the structure of entries in this soup, see “To Do List Soup
Format” (page 16-77) in Newton Programmer’s Reference. A list of these frames is
available in the Summary; see “To Do List Soup” (page 19-53).
To avoid future compatibility problems with soup format changes, you should use
the global functions GetSysEntryData and SetSysEntryData to get or
change entries in any of the built-in soups. They allow you to get and set the values

[p. 19-27]
of slots in a soup entry. If you don’t use these functions to get and set entry slots
in the built-in soups, your application may break under future versions of
system software.
Time Zones 19
This section describes the Time Zones API. The Time Zones application is shown
in Figure 19-4.
Figure 19-4 The Time Zones application
About the Time Zones Application 19
The Time Zone application lets the user access information about locations, which
may come from the system, the user, or from another application. The user can
browse the cities of the world for the time and other travel information, such as
network access phone numbers. The user can define a Home City, an Away City,
and other locations of interest (emporia). Information the user specifies is
available to your application. When the user specifies that the Newton device is in a
new location, local information, such as network phone numbers, is available to
your application. For more information on localization, see Chapter 20,
“Localizing Newton Applications.”
Time Zone Compatibility 19
The Time Zone application runs only on version 2.0, and is fully compatible with
older versions back to 1.3.

[p. 19-28]
Using the Time Zone Application 19
The application program interface provides functions for retrieving information
about cities and countries, a method to add a city to a Newton device’s list of cities,
and a method to set the home city. To call a Time Zones method, you need a
reference to the application. To obtain this reference, use the following code:
GetRoot().worldClock
Note that future Newton devices may not include the Time Zones application. You
should therefore check for the existence of the Time Zones application before
trying to access it. Use the following code to test for this:
if GetRoot().worldClock then ...
Obtaining Information About a City or Country 19
The GetCityEntry and GetCountryEntry global functions return information
about a number of cities and countries around the world. This information is
available to the user by picking All Info from the Show picker, shown in Figure 19-5.
Figure 19-5 Time Zones application’s All Info view
Both these functions take a string as an argument for the city or country to return
information about. The search is conducted by string comparison with this
argument. You should be aware that although there may be variations of the name
of a city or country, only one name is stored on the Newton device. For example,
GetCityEntry("Los Angeles") returns a frame with information about Los
Angeles, but GetCityEntry("LA") does not. You should check the spelling in
the Time Zones application of city or country names you wish to use. Keep in mind

[p. 19-29]
though that the list of cities and countries is not necessarily the same on your
Newton device and the user of your application. Your application should also check
string names for cities and countries entered by the user.
The GetCountryEntry function performs an additional search based on the
class of the string passed in. This is done in order to take into account the language
of the ROM used; the symbols are all in English. To set the class of a string, use the
SetCountryClass function, described in Chapter 20, “Localizing Newton
Applications.”
The frame returned by the GetCityEntry function is the same as the
newCityFrame parameter to the NewCity function described in “Adding a City to
a Newton Device” beginning on page 19-29. For information on the frame returned
by the GetCountryEntry function see the description of this function in Newton
Programmer’s Reference.
Adding a City to a Newton Device 19
The Time Zones NewCity method adds a city to a Newton device. It takes a
newCityFrame parameter which is a frame with the following slots:
Slot descriptions
name Required. A string containing the name of the location.
longitude Required. The longitude of the location. The formula for
generating this value appears in “Using Longitude and
Latitude Values” beginning on page 19-30.
latitude Required. The latitude of the location.
gmt Required. The offset in minutes from Greenwich Mean Time.
country Required. A symbol representing the country in which the
city is located.
areaCode Optional. A string for the area code of the location.
region Optional. A string for the region of the location. For cities
in the U.S. this should be the state; for cities in Canada
the province.
airport Optional. A string for the airport designation for the city, or
an array of strings if the city is served by multiple airports.
Here is an example of such a frame:
{name:"Portland",
longitude:354036540,
latitude:67929083,
gmt: -28800,
country:'USA,

[p. 19-30]
areaCode: "503",
region:"OR",
airport:"PDX"}
Using Longitude and Latitude Values 19
To calculate the latitude or longitude of a location, create and use the
following function:
CalcLngLat := func(dgrs, min, secs, westOrSouth) begin
local loc;
loc := dgrs / 180 + min / (180 * 60) + secs
/ (180 * 60 * 60);
loc := rinttol(loc * 0x10000000);
if westOrSouth then
loc := 0x20000000 - loc;
loc;
end;
The built-in utility functions LatitudeToString and LongitudeToString
return a string representation of an encoded integer latitude or longitude value. For
information on these functions see Newton Programmer’s Reference.
Setting the Home City 19
The SetLocation method sets the home city. It takes a single parameter
whichCity which is the same as the newCityFrame parameter of the NewCity
method; see “Adding a City to a Newton Device” beginning on page 19-29. The
following code makes Los Angeles the home city:
GetRoot().worldClock:SetLocation( GetCityEntry
("Los Angeles") [0] );
Notes 19
This section describes the Notes API. The Notes application uses three types of
stationery: regular notes, checklists, and outlines. Figure 19-6 shows a note and a
checklist; an outline (not shown) is like the checklist without the checkboxes.

[p. 19-31]
Figure 19-6 Notes note and Checklist views
About the Notes Application 19
Notes is a simple application based on NewtApp that allows the user to create new
stationery, scroll up and down, route and file notes, and scan an overview.
The Notes API is limited to a few methods which allow you to create new notes.
The Notes application can be extended by adding auxiliary buttons, as described in
“Auxiliary Buttons” beginning on page 19-36.
The name of the application is Notes, which is what the user sees, but in
programming the term paperroll is also used and appears in the code.
Notes Compatibility 19
There are some anomalies in converting ink from system software 2.0 to earlier
versions of the system. Version 2.0 ink text is converted to straight ink when
viewed in 1.x versions. Paragraphs with mixed regular and ink text are converted so
that the regular text loses any styles; for example in 1.x versions, it becomes
18-point user font. Any paragraph that contains ink text is reflowed in 1.x versions
so that line layouts (breaks) are different from the original. This means that the
paragraph may grow taller. Ink works converted from 2.0 to 1.x straight ink appear
in the size originally drawn, not in the 2.0 scaled size.

[p. 19-32]
Using the Notes Application 19
This section describes the methods that add new notes, and the Notes soup format.
To obtain a reference to the Notes application in order to send it messages, use the
following code:
GetRoot().paperroll
Note that future Newton devices may not include the Notes application. You should
therefore check for the existence of the Notes application before trying to access it.
Use the following code to test for this:
if GetRoot().paperroll then ...
Creating New Notes 19
The Notes method MakeTextNote(string,addIt) creates a note that consists of a
single string. The addIt parameter is a Boolean; pass true for addIt to add the note
to the Notes soup. The following code adds a note programmatically:
GetRoot().paperroll:MakeTextNote
("Isn’t this easy?",true);
If you want to add a more sophisticated note, follow these steps:
1. Create a note with MakeTextNote, but pass nil for the addIt parameter.
MakeTextNote returns a note frame.
2. Modify the data slot of the frame returned by MakeTextNote. The data slot
must be an array of frames that have the format described in “Notes Soup
Format” (page 16-82) in Newton Programmer’s Reference.
3. Call the Notes method NewNote with the modified note frame.
Below is an example of this procedure:
// create a note frame
notes := GetRoot().paperroll;
theNote := notes:MakeTextNote ( "", nil);
// modify the data slot. Note that the data array now
// contains a frame for the empty string.
theNote.data :=
[{viewStationery :'para, // a text object
 viewBounds : {top:3, left:3, right:97, bottom:97},
 text : "I’m just a string."},
{viewStationery :'poly, //a polygon object

[p. 19-33]
 points :ArrayToPoints ([11, // a rectangle
5, //how many points
0,0, //first point
0,25, //second
150,25,//third
150,0,//fourth
0,0]),//back home
 viewBounds : {top:0, left:0, right:100, bottom:100}}
];
//Add the note to the Notes application
notes:NewNote ( theNote, true, nil);
This creates the note shown in Figure 19-7.
Figure 19-7 Note added using NewNote method
Adding Stationery to the Notes Application 19
The Notes application includes three types of built-in stationery: notes, outlines,
and checklists. In addition, you can create your own stationery. For information on
how to do this see Chapter 5, “Stationery,” which includes an extended example of
adding stationery to the Notes application.
Using the Notes Soup 19
The Notes soup holds individual entries for the different kinds of built-in stationery
as follows:
■ note—the lined paper used for the Notes
■ outline—paper with automated outlining
■ checklist—outline paper with a box to check off completed items

[p. 19-34]
Detailed information on the data structures that support these stationeries is provided
in “Notes Soup Format” (page 16-82) in Newton Programmer’s Reference. A list of
these frames is available in the Summary; see “Notes Soup” (page 19-53).
To avoid future compatibility problems with soup format changes, you should use
the global functions GetSysEntryData and SetSysEntryData to make
change entries in any of the built-in soups. These allow you to get and set the
values of slots in a soup entry. If you don’t use these functions to get and set entry
slots in the built-in soups, your application may break under future versions of
system software.
Fax Soup Entries 19
This section describes Fax soup entries.
About Fax Soup Entries 19
If you want to use a received fax in your application, you can find it in the In/Out
Box soup or set up a process to route it to your application by means of the
PutAwayScript or the AutoPutAway messages, both described in Newton
Programmer’s Reference.
The PutAwayScript message results from a user action. An application can
register to handle putting away fax data by using the RegAppClasses function,
see RegAppClasses in Newton Programmer’s Reference.
The AutoPutAway message requires no user action. The In Box checks for an
AutoPutAway method in the base view of the application whose appSymbol slot
matches that in the item. If the AutoPutAway method exists, the In Box sends the
AutoPutAway message to the application, passing the incoming item as a
parameter.
In either case, the body slot from the In/Out Box entry is passed to the application.
All the fax data that an application needs is embedded within the body slot; see
“Using Fax Soup Entries” (page 19-34).
You may also want to use the system prototypes that relate to viewing and
manipulating images with your fax data. They are protoImageView,
protoThumbnail, and protoThumnailFloater.
Using Fax Soup Entries 19
When an entry is submitted to the In/Out Box from a transport such as fax receive,
or from an application, the fax is stored in the body slot of the In/Out Box soup
entry. The In/Out Box stores the original application soup entry in a frame called

[p. 19-35]
body within the In/Out Box soup entry, where a user can view it. Applications may
be passed an In/Out Box soup entry as part of the putting away process. For more
information on handling items coming from the In/Out Box, see “Receiving Data”
beginning on page 21-31 in Newton Programmer’s Guide.
The structure of the body frame is described in “Fax Soup Entries Reference”
(page 16-94) in Newton Programmer’s Reference.
Prefs and Formulas Rolls 19
This section describes the Prefs and Formulas API’s. Figure 19-8 shows custom
panels added to these two applications by DTS sample code.
Figure 19-8 Custom Prefs and Formulas Panels
About the Prefs and Formulas Rolls 19
The Prefs application presents the user with a list of items for which such preferences
as handwriting recognition and sound levels can be set. These are system-wide or
system-level preferences, do not add application-specific preferences to the Prefs
roll. The Formulas application contains a list of items that perform some sort of
calculation for the user.
You can extend the Prefs and Formulas rolls through the registry functions:
RegPrefs and RegFormulas.

[p. 19-36]
Prefs and Formulas Compatibility 19
The functions RegPrefs, UnRegPrefs, RegFormulas, and UnRegFormulas
are new to the 2.0 system.
Using the Prefs and Formulas Interfaces 19
This section describes how to add panels to the Prefs and Formulas rolls.
Adding a Prefs Roll Item 19
The RegPrefs function adds a panel to the Prefs rolls. This roll is not intended for
application-specific preferences, but rather for system-wide preferences.
Application-specific preferences should be set through an information button (an
“i” button) in the application base view’s status bar. For more on the information
button, see newtInfoButton or protoInfoButton, depending on whether
you are working in the NewtApp framework or not.
The item added to the Prefs roll should be based on protoPrefsRollItem. The
UnRegPrefs function reverses the effects of the RegPrefs function.
Adding a Formulas Roll Item 19
The RegFormulas function adds a panel to the Formulas roll. There is no proto
tailored for use as a Formulas panel. Instead, you should attempt to make your
panel look and act like the system-supplied panels. For an example of a template
with the look of the built-in Formulas panels, see the DTS sample code related to
the Prefs and Formulas rolls.
The UnRegFormulas function reverses the effects of the RegFormulas function.
Auxiliary Buttons 19
This section describes the use of auxiliary buttons. Figure 19-9 shows the effect of
adding an auxiliary button to the Notes application.
About Auxiliary Buttons 19
A set of functions allow you to add buttons to the status bars of the Notes and
Names applications. Third-party applications can use this mechanism to allow
themselves to be extended.
Auxiliary Buttons Compatibility 19
The auxiliary buttons mechanism is new to the Newton 2.0 system.

[p. 19-37]
Figure 19-9 The Notes application with and without an auxiliary button
Using Auxiliary Buttons 19
You can add buttons to the status bars or other locations in the Notes and Names
applications. Your application may also use this mechanism to allow itself to be
extended.
RegAuxButton and UnRegAuxButton are the functions that add and remove a
button from the auxiliary button registry; they are called by button providers.
Button providers can ignore the descriptions of the other functions, which are
called by button hosts.
Here is an example of registering a button with the Notes application:
RegAuxButton('|smileButton:PIEDTS|,
 {destApp: 'paperroll,// Add buttons to Notes
_proto: protoTextButton,
text: "Smile!",
viewBounds: RelBounds(0,0,40,10),
buttonClickScript: func() print("Cheese!")
});
This code added the auxiliary button shown in Figure 19-9.
The following code shows how this button should be removed:
UnRegAuxButton('|smileButton:PIEDTS|);
You should be careful what assumptions you make about the environment where
the button will appear. The buttons may not be on a protoStatusBar or have a
base slot available by inheritance, and the implementation details of the built-in
applications may well change in the future. Remember to check your assumptions
and catch exceptions.

[p. 19-38]
Any application that adds buttons to another application should provide a preference
that allows the user to enable or disable the display of the source application buttons
in the destination application. The user may want to suppress buttons because the
buttons from several source applications may be too many to fit in a single destination
application. The user should be able to choose which should appear, and the
preference should normally default to not registering the button.
Note that a button you register might not appear at all if too many buttons are
already registered in the destination application, so you must ensure alternative
access to your application through conventional means, such as the Extras Drawer.
Also note that packages that install buttons into other applications may cause the
system to display the card reinsertion warning if they are on a card that has been
ejected. It is wise to advise or require users to install packages on the internal store
if they are going to register buttons in other applications.
The functions GetAuxButtons, AddAuxButton, and RemoveAuxButton are
for use by button hosts that are adding the buttons to their own status bars (or
wherever is appropriate). You should call GetAuxButtons in your base view’s
ViewSetupChildrenScript and merge the resulting array with the buttons
that always appear on your status bar. You should probably also override the
viewBounds or viewJustify slots of the buttons, to place them correctly.
If your application is the backdrop application, this array contains both the buttons
specific to your application and any designated for the backdrop application. You
do not need to write any special code to detect whether your application is the
backdrop application.
Icons and the Extras Drawer 19
This section describes the Extras Drawer’s API for icon management.
About Icons and the Extras Drawer 19
As you may know, you can design custom icons for your application in NTK.
Information on how to do this is provided in the Newton Toolkit User’s Guide. You
can also programmatically change the picture of the icon and the text displayed
under it.
There are two special purpose icons you can add to the Extras Drawer—script
icons and soup icons. A script icon is an icon that executes a function object when
tapped. A soup icon acts as a container, under which the icons of various soups are
combined. You should create a soup icon if your application creates more than one
soup, since this will unclutter the Extras Drawer. You also need to create soup icons
to support the soupervisor mechanism (described later in this section).

[p. 19-39]
This section also covers creating a cursor that iterates over icons in the Extras
Drawer, and a number of functions that manipulate the entries these cursors iterate
over. With these functions you can programmatically open an icon (which has the
same effect as a user tapping the icon), and get information about the package the
icon represents.
In addition, the Newton 2.0 system creates an icon for any soup on a mounted store
in the Storage folder of the Extras Drawer. Tapping this icon brings up a slip that
displays information about the memory consumption of the soup (see Figure 19-10).
It also provides a delete button, which can delete the soup. And, without too much
work, you can provide a filing button that allows the user to move the soup to a
different store or folder. This is accomplished through what is called the
soupervisor mechanism.
Figure 19-10 The information slips for an application’s soup that do and do not
support the soupervisor mechanism (note extra filing button)
Extras Drawer Compatibility 19
Everything described in this section is new to the Newton 2.0 system.
Using the Extras Drawer’s Interface for Icon Management19
This section covers the following topics:
■ creating cursors that iterate over the icons in the Extras Drawer
■ changing an icon’s information
■ creating script and soup icons
■ supporting the soupervisor mechanism
To accomplish some of these tasks, you need to send messages to the Extras
Drawer. Use this code to get a reference to the Extras Drawer:
GetRoot().extrasDrawer

[p. 19-40]
Using Extras Drawer Cursors 19
The Extras Drawer method GetPartCursor creates a cursor that can iterate over
parts (icons) in the Extras Drawer. You can create a cursor that iterates over parts in
a specific store, a particular folder of the Extras Drawer, a particular package, or a
combination of these criteria. This cursor is a normal soup cursor, as described in
Chapter 11, “Data Storage and Retrieval.”
Entries returned by part cursors are subject to change. These entries should be
manipulated only with one of the following three Extras Drawer methods:
■ GetPartEntryData returns information about a part.
■ LaunchPartEntry has the same effect as the user tapping the icon.
■ SetExtrasInfo sets data in a part entry; see “Changing Icon Information.”
Changing Icon Information 19
The Extras Drawer method SetExtrasInfo can be used to change the icon or
text under an icon. It can also change the labels slot of an icon, which has the
effect of filing the icon. If the icon is a soup icon, you may also change the array of
soups that this icon represents and the application that owns these soups.
Adding a Soup Icon 19
If your application uses more than one soup or you want to file or move entire
soups through the soupervisor mechanism, you should consider using a soup icon,
so that only one icon appears in the Extras Drawer. You should store this icon in the
internal store, otherwise all the component soups will reappear when the external
store is removed. Also, you should give the icon a different package name from
your application in your call to AddExtraIcon, both as the pkgName parameter
and in the app slot of the paramFrame parameter. Again, this is so that it is not
removed when your application is.
You add a soup icon to the Extras Drawer by calling its AddExtraIcon method.
Passing the symbol 'soupEntry for the first parameter specifies that the icon to
add is a soup icon.
The rest of this section provides sample code for installing a soup icon. Before
trying to understand this code, you should read the description of AddExtraIcon
(page 16-88) in Newton Programmer’s Reference.
//Useful constants
constant kMySoupNamesArray := '["soup1:NDTS",
"soup2:NDTS", "soup3:NDTS" ];
constant kMySoupUserName := "Souper Thing";
DefConst('kSoupPackageName, "Soups:" & kPackageName);

[p. 19-41]
InstallScript := func (partFrame)
begin
local ed := GetRoot().extrasDrawer;
local iStore := GetStores()[0];
//check if our icon is already installed
if Length (ed:GetExtraIcons ('soupEntry,
kSoupPackageName, iStore)) = 0 then
call kAddExtraIconFunc with
('soupEntry,
{ //soups we are combining
soupNames: kMySoupNamesArray,
//title shown under the icon
text : kMySoupUserName,
//for the soupervisor mechanism
ownerApp : kAppSymbol,
//for access via SetExtrasInfo
app : kSoupPackageName,
}
//Note, we do not use kPackageName since
//we don’t want the icon moved when the
//package is moved.
kSoupPackageName,
iStore);
end;
The Extras Drawer method GetExtraIcons used in the above code to obtain an
array of soup icons that match the package name is described in GetExtraIcons
(page 16-90) in Newton Programmer’s Reference.
Removing a Soup Icon 19
Use the Extras Drawer method RemoveExtraIcon to remove your soup icon, as
in the following code:
//A good place for this would be in a DeletionScript
local ed := GetRoot().extrasDrawer;
foreach icon in ed:GetExtraIcons ('soupEntry,
kSoupPackageName, GetStores()[0]) do
ed:RemoveExtraIcon (icon);

[p. 19-42]
Creating a Script Icon 19
Installation of a script icon is basically the same as that for a soup icon. The two
main differences are that the symbol 'scriptEntry is passed in for the iconType
parameter of AddExtraIcon, and the paramFrame argument contains different
slots. However, with a script icon it is not important to keep this icon in the internal
store. Instead, you should ensure that the icon is installed on the same store as the
package with which it is associated.
The most likely use for a script icon is for a transport to bring up an interface for
user preferences. The code sample shown below brings up a such a slip:
//Useful constants.
DefConst('kMyConfigSlipSym,
Intern("configSlip:" & kAppSymbol));
constant kScriptIconName := "ScriptIcon Slip";
constant kScriptIconPkgName:= Intern ("Script:" &
kAppSymbol);
// get the icon picture
r := OpenResFileX(HOME & "pictures");
DefConst('kMyScriptIcon, GetPictAsBits("TARDIS", nil));
CloseResFileX(r);
// the tap action, small and simple
DefConst('kTapScript, func()
 GetGlobalVar(kMyConfigSlipSym):Open() );
DefConst('kScriptIconParamFrame,
{
// name in the Extras Drawer
text: kScriptIconName,
 // icon in the Extras Drawer
icon: kMyScriptIcon,
// to allow access via SetExtrasInfo
app:kScriptIconPkgName,
// function to call when icon is tapped
tapAction: kTapScript
 }
);

[p. 19-43]
InstallScript := func(partFrame, removeFrame)
begin
local mySlip := GetLayout("MySlip.t") ;
// install the slip
DefGlobalVar (kMyConfigSlipSym, BuildContext(mySlip));
local ed := GetRoot().extrasDrawer;
//Figure out which store our package is in. This code
//will work for a form part, as long as the argument
//to ObjectPkgRef is a reference type (i.e., a
// pointer).
local myStore := GetVBOStore(ObjectPkgRef(mySlip));
//check if our icon is already installed
if Length(ed:GetExtraIcons('ScriptEntry, kPackageName,
myStore)) = 0 then
call kAddExtraIconFunc with
('ScriptEntry,
 kScriptIconParamFrame,
 kPackageName,
 myStore);
end;
RemoveScript := func(removeFrame)
// remove the slip
UnDefGlobalVar(kMyConfigSlipSym);
Note that you do not have to remove the script icon, since it is associated with your
package. When the package is removed, the icon is removed as well. But if you
wish to remove it at some other time, you can do so with a call to the Extras
Drawer method RemoveExtraIcon.
Using the Soupervisor Mechanism 19
In order to take advantage of the soupervisor mechanism, you need to do
the following:
1. At build time, add an ownerApp slot to your part frame. This slot should be set
to your application symbol. You can do this with a call to SetPartFrameSlot,
as in the following code:
call SetPartFrameSlot with ('ownerApp, kAppSymbol);

[p. 19-44]
2. Add a frame called soupervisor to your application’s base view. Note that
this means you cannot add a soupervisor frame to an autopart unless
GetRoot.(kAppSymbol) exists. This frame must have a slot called type.
The possible values for the type slot are
'moveOnly Allows a user to move all soup entries to a different store.
'fileOnly Allows a user to file all soup entries to a different folder.
'all Allows a user to move and file all soup entries.
3. Create a soup icon whose ownerApp slot is your application’s application
symbol; see “Adding a Soup Icon” beginning on page 19-40.
If you wish to gain control over this process (or some part of it), you may define
one or more of the following optional methods in your soupervisor frame:
FileSoup, FileEntry, and MoveEntry. These three methods are described in
“The Soupervisor Frame” (page 16-86) in Newton Programmer’s Reference.
System Data 19
This section describes the API to system stored data and how to store application
preferences in the system soup.
About System Data 19
The system stores user preferences and other system information in a soup called
“System,” which you should reference with the constant ROM_SystemSoupName.
This soup holds information such as the user’s address and phone number, the
currently selected printer, and handwriting recognition settings.
Your application can use this data to customize itself to the user’s current situation,
and save the user some writing or tapping. Your application can be registered to be
notified when changes are made to this data.
You may also store a single entry in this soup with application-specific preferences.
Using System Data 19
This section describes
■ The functions used to access user configuration data, and to register an
application to be notified of changes to this data.
■ How to create an entry in the system soup for your application’s preferences.

[p. 19-45]
Functions for Accessing User Configuration Data 19
The global functions GetUserConfig and SetUserConfig get and set the
values of user configuration variables in the system soup. These variables, see
“User Configuration Variables” (page 16-101) in Newton Programmer’s Reference.
A list of these variables is available in the Summary; see 19 “User Configuration
Variables.”
Your application can also register with the system to receive notification of changes
to these variables. To do this, use the functions RegUserConfigChange and
UnRegUserConfigChange described in Newton Programmer’s Reference.
IMPORTANT
The RegUserConfigChange global function registers a
callback function for execution in response to changes the user
configuration variables. This callback function must not call
RegUserConfigChange or UnRegUserConfigChange. ▲
Storing Application Preferences in the System Soup 19
Each application that needs to save user preference or state information should
create a single entry in the system soup to store its data. Each entry in the system
soup must contain a slot named tag whose value is a string uniquely identifying
the application to which the entry belongs. The system soup is indexed on the tag
slot, allowing quick access to your application’s entry.
Use the utility function GetAppPrefs to add your application’s preferences entry
to the system soup. GetAppPrefs takes a default frame as a parameter, so you do
not need to create an entry in the system soup. The default is used if one doesn’t
already exist. The following sample code illustrates how this is done:
//define a default frame
constant kDefaultPrefs :=
'{curCity : "Cupertino",
//... and other application specific slots.
// Note: we do not include a 'tag slot,
// this will be added by GetAppPrefs.
}
// then when we have information to store...
ourPrefsEntry := GetAppPrefs(kAppSymbol, kDefaultPrefs);
ourPrefsEntry.curCity := newCity;
EntryChange(ourPrefsEntry);
The GetAppPrefs function is described in Newton Programmer’s Reference.

[p. 19-46]
Summary 19
Constants and Variables 19
Names Card Layouts 19
Dates Variables 19
firstDayOfWeek
useWeekNumber
Dates Constants for the Day of the Week 19
Constant Value
kSquiggle 0
kPlain 1
kSeparate 2
kCross 3
Constant Value
kSunday 0x00000800
kMonday 0x00000400
kTuesday 0x00000200
kWednesday 0x00000100
kThursday 0x00000080
kFriday 0x00000040
kSaturday 0x00000020
kEveryday 0x00000FE0

[p. 19-47]
Dates Constants for repeatType 19
Other Date Constants 19
Dates Constants for the Weeks in a Month 19
User Configuration Variables 19
address
cityZip
company
country
countrySlot
currentAreaCode
Constant Value
kDayOfWeek 0
kWeekInMonth 1
kDateInMonth 2
kDateInYear 3
kPeriod 4
kNever 5
kWeekInYear 7
Constant Value
kForever 0x1FFFFFFF
kMaxyear 2919
kYearMissing 2920
Constant Value
kFirstWeek 0x00000010
kSecondWeek 0x00000008
kThirdWeek 0x00000004
kFourthWeek 0x00000002
kLastWeek 0x00000001
kEveryWeek 0x0000001F

[p. 19-48]
currentCountry
currentEmporium
currentPersona
currentPrinter
dialingPrefix
doAutoAdd
doInkWordRecognition
doTextRecognition
doShapeRecognition
emailPassword
faxPhone
homePhone
leftHanded
learningEnabledOption
lettersCursiveOption
letterInFieldsOption
letterSetSelection
letterSpaceCursiveOption
location
mailAccount
mailNetwork
mailPhone
name
paperSize
paperSizes
phone
signature
speedCursiveOption
timeoutCursiveOption
userFont
Protos 19
protoPersonaPopup 19
myPersonaPopup := {
_proto: protoPersonaPopup,
SetUpText: function,// returns string to display as current
// persona
JamIt: function, // calls SetUpText and updates screen
...}

[p. 19-49]
protoEmporiumPopup 19
myEmporiumPopup := {
_proto: protoEmporiumPopup,
SetUpText: function,// returns string to display as current
// emporium
JamIt: function, // calls SetUpText and updates screen
...}
protoRepeatPicker 19
myRepeatPicker := {
_proto: protoRepeatPicker,
selectedMeeting: meetingFrame, // the selected meeting
originalMtgDate: date, // if a repeating meeting, date of
 // instance, else ignored
newMtgDate: date, // the mtgStartDate of the selected
// meeting
viewBounds: boundsFrame, // the bounds frame
...}
protoRepeatView 19
myRepeatView := {
_proto: protoRepeatView,
viewFlags: integer, // defaults to vClickable+vFloating
viewFormat: integer, // defaults to vfFillWhite +
// vfFrameDragger + vfPen(7) +
// vfInset(1) + vfRound(5)
viewJustify: integer, // defaults to vjParentCenterH
viewBounds: boundsFrame , // defaults to RelBounds
// (0, 0, 204, 190)
GetRepeatSpec: function, // returns a frame with repeating
// info
...}
Soup Formats 19
Names Soup 19
Person Entries 19
aPersonEntry := {
version: integer,
class: symbol,

[p. 19-50]
cardType: integer,
name: frame,
names: array,
company: stringOrRichString,
title: stringOrRichString,
companies: array,
address: stringOrRichString,
address2: stringOrRichString,
addresses: array,
city: stringOrRichString,
region: stringOrRichString,
postal_code: stringOrRichString,
country: stringOrRichString,
phones: array,
email: stringOrRichString,
emailAddrs: array,
emailPassword: nil,
pagers: array,
bday: integerOrStringOrRichString,
bdayEvent: entryAlias,
anniversary: integerOrStringOrRichString,
anniversaryEvent: entryAlias,
notes: array,
sorton: string,
...}
Owner Entries 19
anOwnerEntry := {
version: integer,
class: symbol,
cardType: integer,
name: frame,
names: array,
company: stringOrRichString,
title: stringOrRichString,
companies: array,
address: stringOrRichString,
address2: stringOrRichString,
addresses: array,
city: stringOrRichString,
region: stringOrRichString,
postal_code: stringOrRichString,
country: stringOrRichString,

[p. 19-51]
phones: array,
email: stringOrRichString,
emailAddrs: array,
emailPassword: string,
pagers: array,
bday: integerOrStringOrRichString,
bdayEvent: entryAlias,
anniversary: integerOrStringOrRichString,
anniversaryEvent: entryAlias,
notes: array,
sorton: string,
owner: frame,
...}
Group Entries 19
aGroupEntry := {
version: integer,
class: symbol,
cardType: integer,
group: stringOrRichString,
goupInfo: frame,
members: array,
notes: array,
sorton: string,
...}
Company Entries 19
aCompanyEntry := {
version: integer,
class: symbol,
cardType: integer,
name: frame,
names: array,
company: stringOrRichString,
address: stringOrRichString,
address2: stringOrRichString,
addresses: array,
city: stringOrRichString,
region: stringOrRichString,
postal_code: stringOrRichString,
country: stringOrRichString,
phones: array,

[p. 19-52]
email: stringOrRichString,
emailAddrs: array,
notes: array,
sorton: string,
...}
Worksite Entries 19
aWorksiteEntry := {
version: integer,
class: symbol,
cardType: integer,
place: stringOrRichString,
dialingPrefix: stringOrRichString,
areaCode: stringOrRichString,
printer: string,
mailAccess: array,
connectionPhone: string,
connectionNetwork: string,
cityAlias: entryAlias,
countrySymbol: symbol,
country: stringOrRichString,
notes: array,
sorton: string,
...}
Dates Soups 19
Meeting Frames 19
aMeetingFrame := {
viewStationery: symbol,
mtgStartDate: integer,
mtgDuration: integer,
mtgText: stringOrRichString,
mtgStopDate: integer,
repeatType: integer,
mtgInfo: frame,
mtgAlarm: integer,
mtgIconType: symbol,
mtgInvitees: array,
mtgLocation: nameReference,
notesData: array,
instanceNotesData: array,

[p. 19-53]
version: integer,
viewBounds: frame,
exceptions: array,
...}
Notes Frames 19
aNotesFrame := {
notes: array,
repeatingMeetingAlias: entryAlias,
...}
To Do List Soup 19
aToDoListEntry := {
class: symbol,
needsSort: Boolean,
date: integer,
topics: array,
...}
Notes Soup 19
aNotesEntry := {
viewStationery: symbol,
class: symbol,
height: integer,
timeStamp: integer,
labels: symbol,
data: array,
topics: array,
...}
Functions and Methods 19
Names Application Methods 19
cardfile:AddCard(dataDefType, entryFrame) // creates a new
// card in the Names application
cardfile:AddCardData(entry, layoutSym, newData) // adds data
// to an existing card
cardfile:AddLayout(layout) // adds a view definition to
// the Show picker

[p. 19-54]
cardfile:BcCreditCards(inEntry, inWhich) // returns the
// credit card information
cardfile:BcCustomFields(inEntry, inWhich) // returns custom
// field information
cardfile:BcEmailAddress(entry, which) // returns e-mail
// information
cardfile:BcEmailNetwork(entry, type)// returns e-mail
// network information
cardfile:BcPhoneNumbers(inEntry, inWhich) // returns an
// array of phone numbers
cardfile:OpenTo(entry, nil) // opens Names to a card
cardfile:ReplaceInkData(entry, layoutSym, oldString, checkPath,
newString) // replaces a specified ink string with a
// recognized string
RegNamesRouteScript(symbol, routeScriptFrame) // adds an
// action to the Action picker (platform file func)
cardfile:SafeRemoveLayout(layout) // removes a layout added
// with AddLayout (platform file function)
cardfile:ShowFoundItem(entry, nil) // opens a card if Names
// is open
UnRegNamesRouteScript(symbol) // removes an action added
// with RegNamesRouteScript (platform file function)
Dates Application Methods 19
calendar:AddAppointment(mtgText, mtgStartDate, mtgDuration,
repeatPeriod, repeatInfo) // adds a meeting to a Dates soup
calendar:AddEvent(mtgText, mtgStartDate, repeatPeriod, repeatInfo)
// adds an event to a Dates soup
calendar:DeleteAppointment(mtgTextOrFrame, mtgStartDate,
deleteOneOnly) // deletes specified meeting(s)
calendar:DeleteEvent(mtgTextOrFrame, mtgStartDate,
deleteOneOnly) // deletes specifed event
calendar:DeleteRepeatingEntry(mtgTextOrFrame, mtgStartDate,
deleteOneOnly) // deletes specified repeating meeting or
// event series
calendar:DisplayDate(date, format)// displays meetings,
// events, or To Do tasks for a date
calendar:FindAppointment(mtgText, findWords, dateRange, type,
maxNumberToFind) // returns specified mtgs or events
calendar:FindExactlyOneAppointment(mtgText, findWords,
dateRange, type) // returns a specified mtg or event
calendar:FindNextMeeting(date) // returns startDate and
// duration of next meeting after a date

[p. 19-55]
calendar:GetMeetingIconType(mtgTextOFrame, mtgStartDate)
// returns the type of icon of a meeting or event
GetCalendarMeetingType() // returns an array of meeting
// types registered with Dates (platform file func)
GetCalendarMeetingTypeInfo(typeSymbol ) // returns
// information about a meeting type registered with
// Dates (platform file function)
calendar:GetMeetingInvitees(mtgText, mtgStartDate) // returns
// list of invitees
calendar:GetMeetingLocation(mtgText, mtgStartDate) // returns
// meeting location
calendar:GetMeetingNotes(mtgText, mtgStartDate) // returns
// notes for a meeting
calendar:GetSelectedDates() // returns currently selected
// date(s)
calendar:MoveAppointment(mtgText, mtgStartDate, newStartDate,
newDuration) // changes date or duration of specified
// meetings or events or repeating series
calendar:MoveOnlyOneAppointment(mtgText, mtgStartDate,
newStartDate, newDuration) // changes date or duration of
// a specified meeting or event or repeating meeting
// or event instance
calendar:OpenMeetingSlip(meetingFrame, date, openDefaultSlip)
// opens slip for specified meeting
calendar:RegInfoItem(symbol, frame) // adds item to info
// picker
calendar:RegMeetingType(symbol, frame) // adds meeting type
// to New picker
myMeetingType:NewMeeting (date, parentBox) // creates a new
// meeting for custom meeting type
myMeetingType:OpenMeeting(meeting, date, parentBox) // opens
// meeting slip for custom meeting type
calendar:RememberedClose(view)// closes view opened with
// RememberedOpen
calendar:RememberedOpen(view) // opens view and sets up
// closing of view with calendar
calendar:SetEntryAlarm(mtgText,mtgStartDate,minutesBefore)
// sets alarm for specified meeting
calendar:SetMeetingIconType(mtgText,mtgStartDate,newIconType)
// sets icon type for specified meeting or event
calendar:SetMeetingInvitees(mtgText, mtgStartDate, invitees)
// sets list of invitees for specified meeting
calendar:SetMeetingLocation(mtgText, mtgStartDate, location)
// sets location for specified meeting

[p. 19-56]
calendar:SetMeetingNotes(mtgText, mtgStartDate, notes)
// sets notes for specified meeting or event
calendar:SetRepeatingEntryStopDate(mtgText, mtgStartDate, mtgStopDate)
// sets last date for specified repeating
// meeting or event
calendar:UnRegInfoItem(symbol) // removes item from info
// picker
calendar:UnRegMeetingType(symbol) // removes meeting type
// from New picker
To Do List Methods 19
toDoFrame:CreateToDoItem(date, richString, reminder, frequency)
// adds a task on specified date
toDoFrame:CreateToDoItemAll(date, richString, reminder, frequency,
priority, completed) // Adds a task with
// priority and completion information
toDoFrame:EnsureVisibleTopic(index) // Scrolls the To Do
// List as necessary to display a task
toDoFrame:GetToDoItemsForRange (beginDate, endDate) //Returns
// topics for a range of dates
toDoFrame:GetToDoItemsForThisDate (date) // Returns
// topics for date
toDoFrame:GetTaskShapes (originalShapes, task, yOffset, width, font)
// Returns an array of shapes for the task
toDoFrame:GetToDoShapes (date, yOffset, width, font) // Returns
// an array of shapes for the task
toDoFrame:LastVisibleTopic() // Returns the index of the
// last topic drawn in the view
toDoFrame:NextToDoDate(date) // Returns the date of the
// next task
toDoFrame:RemoveOldTodoItems(beforeDate, removeWhich, nil)
// Removes tasks from before a sppecified date
toDoFrame:SetDone(index, topic, done, nil, nil) // Marks a task
// completed
SetPriority(index, priority, undo) //Sets the priority of a task

[p. 19-57]
Time Zone Functions 19
GetCityEntry(name) // returns information about the
// specified city
GetCountryEntry(name) // returns information about the
// specified country
worldClock:SetLocation(whichCity) // sets the current city
worldClock:NewCity(newCity, nil, makeHome) // adds a city
Notes Methods 19
paperroll:MakeTextNote(string, addIt) // adds a text note to
 // Notes soup
paperroll:NewNote(note, goto, store) // adds a note to
 // Notes soup
Prefs and Formulas Functions 19
RegFormulas(appSymbol,formulasTemplate) //registers a template
// to be added to the Formulas roll
UnRegFormulas(appSymbol) //unregisters a template added
// with RegFormulas
RegPrefs(appSymbol,prefsTemplate) //registers a template
// to be added to the Prefs roll
UnRegPrefs(appSymbol) //unregisters a template added
// with RegPrefs
Auxiliary Button Functions 19
app:AddAuxButton(buttonFrame) // message sent when
// RegAuxButton is called with your app as destApp
GetAuxButtons(appSymbol) // returns array of your app’s
// buttons
RegAuxButton(buttonSymbol, template) // registers a button to
// be added to another application
app:RemoveAuxButton(buttonSymbol) // message sent when
// UnRegAuxButton is called for one of your app’s
// buttons
UnRegAuxButton(buttonSymbol) // removes an auxilary button
// added with RegAuxButton

[p. 19-58]
Extras Drawer Functions and Methods 19
extrasDrawer:AddExtraIcon(iconType, paramFrame, pkgName, store)
// adds an icon (platform file function)
extrasDrawer:GetExtraIcons(iconType, pkgName, store)
// returns array of icons added with AddExtraIcon
extrasDrawer:GetPartCursor(packageName, store, folderSym)
// returns cursor that iterates over parts (icons)
// (platform file function)
extrasDrawer:GetPartEntryData(entry) // returns information
// about a part (platform file function)
extrasDrawer:LaunchPartEntry(entry) // launches a part entry
// (platform file function)
extrasDrawer:RemoveExtraIcon(extraIcon) // removes an icon
// added with AddExtraIcon
extrasDrawer:SetExtrasInfo(paramFrame, newInfo) //changes
// information about an icon (platform file function)
System Data and Utility Functions 19
GetSysEntryData(entry, path) // returns the value of a
// specifed slot in a built-in soup entry
GetUserConfig(configSym) // returns the value of a user
// configuration variable
RegUserConfigChange(callbackID,callBackFn) // registers
// a function called when a user configuration
// variable changes
SetSysEntryData(entry, path, value) // sets the value of a
// specifed slot in a built-in soup entry
SetUserConfig(configSym, theValue) // sets the value of a
// user configuration variable
UnRegUserConfigChange(appSymbol) // unregisters a
// function registered by RegUserConfigChange
UseCurrentEmporium() //makes system update user
// configuration variables based on the value of the
// currentEmporium variable
UseCurrentPersona() //makes system update user
// configuration variables based on the value of the
// currentPersona variable

About Localization 20-1
