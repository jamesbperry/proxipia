# Newton Programmer's Guide 2.0, Chapter 4: NewtApp Applications

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 4-1]
NewtApp is a collection of prototypes that work together in an application framework. Using these protos you can quickly construct a full-featured application that
includes functionality like finding and filing.
Whether or not you have written an application for the Newton platform before,
you should read this chapter. If you’re new at writing Newton applications, you’ll
find that using NewtApp is the best way to start programming for the Newton
platform. If you’ve created Newton applications before, the process of putting
together a NewtApp application will be familiar, though you’ll find the time
required is significantly less.
Newton applications can be created with the NewtApp framework protos, which
are described in this chapter, or by constructing them from protos described in
almost every other chapter of this book. Chapter 2, “Getting Started,” gives you an
overview of the process.
Before reading this chapter you should be familiar with the concepts of views,
templates, protos, soups, and stores. However, you don’t need to know the details
of the interfaces to these objects before proceeding with NewtApp. Simply read the
first part of the appropriate chapters to get a good overview of the information. These
subjects are covered in Chapter 3, “Views,” Chapter 11, “Data Storage and Retrieval,”
Chapter 16, “Find,” Chapter 15, “Filing,” and Chapter 21, “Routing Interface.”
To work with the examples in this chapter, you should also be familiar with
Newton Toolkit (NTK) which is described in the Newton Toolkit User’s Guide.
About the NewtApp Framework 4
You can construct an entire application by using the protos in the NewtApp framework, without recreating a lot of support code; that is, the code necessary for
providing date and text searching, filing, setting up and registering soups, flushing
entries, notifying the system of soup changes, formatting data for display, displaying
views, and handling write-protected cards. You set the values of a prescribed set of
slots, and the framework does the rest.

[p. 4-2]
You can create most kinds of applications with the NewtApp framework. If your
application is similar to a data browser or editor, or if it implements an automated
form, you can save yourself a significant amount of time by using the NewtApp
framework.
If you’re creating a specialized application (for example, a calculator) or if you
need to display more than one soup at a time, you shouldn’t construct it with
NewtApp, but should use the protos described in other chapters of this book. These
chapters include Chapter 3, “Views,” Chapter 6, “Pickers, Pop-up Views, and
Overviews,” Chapter 7, “Controls and Other Protos,” Chapter 8, “Text and Ink
Input and Display,” Chapter 13, “Drawing and Graphics,” Chapter 16, “Find,” and
Chapter 15, “Filing.”
Some NewtApp protos work in nonframework applications. For example, you may
want to update an existing application to take advantage of the functionality
provided by the NewtApp slot view protos. Updating requires a bit of retrofitting,
but it can be done. See “Using Slot Views in Non-NewtApp Applications”
(page 4-22) for an example.
When you use the NewtApp framework protos, your user interface is updated as
the protos change with new system software releases, thereby staying consistent
with the latest system changes. In addition, the built-in code that manages system
services for these protos is also automatically updated and maintained as the
system software advances.
A NewtApp-based application can present many different views of your data. For
example, the Show button displays different views of information; the New button
creates new formats for data input.
NewtApp applications use a programming device known as stationery—a
collective term for data definitions (known as dataDefs) and view definitions
(known as viewDefs)—to enable this feature. You should use viewDefs to add
different views of your data and dataDefs to create different data formats. Stationery
is documented in Chapter 5; its use in a NewtApp application is demonstrated in
this chapter.
The NewtApp Protos 4
When you put the application protos together in a programming environment like
Newton Toolkit and set the values of slots, the framework takes care of the rest.
Your applications automatically take advantage of extensive system management
functionality with little additional work on your part. For example, to include your
application in system-wide date searches, just set a slot in the base view of your
application called dateFindSlot. (See “newtApplication” (page 3-8) in Newton
Programmer’s Reference.)

[p. 4-3]
The parts of the NewtApp framework are designed to fit together using the
two-part NewtonScript inheritance scheme. Generally speaking, the framework is
constructed so the user interface components of your application (such as views
and buttons) use proto inheritance to make methods and application-state variables,
which are provided by NewtApp (and transparent to you), available to your
application. Parent inheritance implements slots that keep track of system details.
Because the NewtApp framework structure is dependent on both the parent and
proto structure of your application, it requires applications to be constructed in a
fairly predictable way. Children of certain NewtApp framework protos are required
to be particular protos; for example, the application base view must be a
newtApplication proto.
▲ WARNING
When you override system service methods and functions be
careful to use the conditional message send operator (:?) to avoid
inadvertently overriding built-in functionality; otherwise, your
code will break.
There may also be alternate ways to construct a NewtApp
application, other than those recommended in this chapter and in
Chapter 5, “Stationery.” Be forewarned that applications using
alternate construction methods are not guaranteed to work in
the future. ▲
Figure 4-1 shows the four conceptual layers of NewtApp protos that you use to
construct an application: the application base view, the layout view, the entry view,
and the slot views.
Figure 4-1 The main protos in a NewtApp-based application
_proto: newtStatusBar
_proto: newtApplication

title: "MyApp",
_proto: newtLayout

_proto: newtEntryView
_proto: newtLabelInputLine

path: 'name.first,

label: "First",
_proto: newtLabelInputLine

path: 'name.last,

label: "Last",
Layout View
Base View
Entry View
Slot View
_proto: newtClockShowBar

[p. 4-4]
Note
This drawing does not depict the protos as they would appear in a
Newton Toolkit layout window. ◆
The basic NewtApp protos are defined here in very general terms. Note that unlike
Figure 4-1, this list includes the proto for storing data, which does not have a visual
representation in a layout file.
■ The newtApplication proto is the application’s base view. As in
nonframework applications, the base view proto either contains or has
references to all the other application parts.
■ The newtSoup proto is used to create and manage the data storage soup for
your application; it is not displayed.
■ The newtLayout protos govern the overall look of your data.
■ The newtEntryView protos is the view associated with current soup entry and
is contained in the default layout view. A newtEntryView proto does not
display on the screen, but instead manages operations on a soup.
■ The slot views are a category of protos used to edit and/or display data from the
slots in your application’s soup entry frames.
About newtApplication 4
The newtApplication proto serves as the base view for your application; it
contains all other application protos. The allSoups slot of this proto is where you
set up the application soup (based on the newtSoup proto).
The functionality defined in this proto layer manages application-wide functions,
events, and globals. For example, the functionality for opening and registering
soups, dispatching events, and maintaining state information and application
globals is implemented in this proto layer.
Also managed by this proto layer are the application-wide user interface elements.
Application-wide Controls 4
Several control protos affect the entire application. Because of this, the protos are
generally placed in the newtApplication base view layer. The buttons include
the standard Information and Action buttons, as well as the New and Show
stationery buttons. Stationery buttons, which you can use to tie viewDefs and
dataDefs into your application, are defined in Chapter 5, “Stationery.” The
NewtApp controls that should be in the newtApplication base view include the
standard status bar, the folder tab, and the A-Z alphabet tabs.

[p. 4-5]
About newtSoup 4
Application data is stored in persistent structures known as soups in any Newton
application. In a NewtApp application, soup definitions, written in the
newtApplication.allSoups slot, must be based on the newtSoup proto.
Within a soup, data is stored in frames known as entries. In turn, entries contain the
individual slots in which you store your application’s data. The data in these slots is
accessed by using a programming construct known as a cursor.
The newtSoup proto defines its own version of a set of the data storage objects
and methods. If you are not already familiar with these concepts and objects, you
should read the introductory parts of Chapter 11, “Data Storage and Retrieval,”
before trying to use the newtSoup proto.
The Layout Protos 4
Each NewtApp application must have two basic views of the application data,
known as layouts, which are:
■ an overview—seen when the Overview button is tapped
■ a default view—seen when the application is first opened
Three kinds of layouts correspond to three basic application styles:
■ the card (see newtLayout)
■ the continuous roll (see newtRollLayout)
■ the page (see newtPageLayout)
Card-based and roll-based applications differ in the number of entries each may
have visible at one time. The built-in Names application is a card-based application.
For this type of application, only one entry is displayed at a time. In contrast, the
built-in Notes application, which is a roll-based application, can have multiple
entries visible at once. They must be separated by a header, that incorporates Action
and Filing buttons to make it obvious to which entry a button action should apply.
Examples of card-based and a roll-based applications are shown in Figure 4-2.

[p. 4-6]
Figure 4-2 A roll-based application (left) versus a card-based application
The page-based application is a hybrid of the card-based and roll-based applications.
Like the card-based application, the page-based application shows only one entry
at a time. However, unlike the card-based application but like the roll-based
application, an entry may be longer than a screen’s length. The built-in Calls
application, shown in Figure 4-3, is an example of a page-based application.

[p. 4-7]
Figure 4-3 Calls is an example of a page-based application
The overview protos are also layouts; they include the newtOverLayout and
newtRollOverLayout protos.
The NewtApp framework code that governs soups, scrolling, and all the standard
view functionality, is implemented in the layout protos. A main (default) view
layout and an overview layout must be declared in the allLayouts slot of the
newtApplication base view. See “newtApplication” (page 3-8) in Newton
Programmer’s Reference for details.
Your layout can also control which buttons show on the status bar; you can set the
menuLeftButtons and menuRightButtons slots of the layout proto, along
with the statusBarSlot of the base view (newtApplication proto). This
control becomes important when more than one entry is shown on the screen, as in
a roll-style application. For example, when multiple entries are showing on one
screen, the Action and Filing buttons would not be on the status bar. Instead, they
would be on the header of each entry, so the entry on which to perform an action is
unambiguous.

[p. 4-8]
The Entry View Protos 4
The entry view is the focal point for operations that happen on one soup entry
frame at a time. These include functions such as displaying and updating data
stored in the entry’s slots.
The NewtApp framework has three entry view protos: newtEntryView,
newtRollEntryView, and newtFalseEntryView. The newtEntryView
and newtRollEntryView protos are used within a NewtApp application, while
the newtFalseEntryView and newtRollEntryView protos allows you to use
the framework’s slot views in an application that is not based on the NewtApp
framework.
The entry view also contains the user interface components that perform operations
on one entry at a time. These components include the header bars, which are used
as divider bars to separate multiple entries displayed simultaneously. This behavior
happens in the Notes application. An example of the Notes application with multiple
entries and header bars is shown in Figure 4-4.
Figure 4-4 Multiple entries visible simultaneously

[p. 4-9]
Note that the header bar contains the Action and Filing buttons on its right side.
These buttons appear on the header bar to prevent any ambiguity regarding the
entry to be acted upon by those buttons.
In addition, the header bar contains a Title and icon on the left. When the icon is
tapped, the Information slip appears, as shown in Figure 4-5. This slip is created
from a newtInfoBox proto and displays an informational string, which it obtains
from the description slot of the dataDef. See Chapter 5, “Stationery,” for more
information about dataDefs.
Figure 4-5 An Information slip
It is at the entry view level of your application that the specific slots for accessing
and displaying data in your application soup are set up. The target entry, which is
the entry to be acted on, is set in the entry view. The target view is then created by
the entry view; the view in which the data in that entry appears. Finally, the data
cursor is created by the entry view and is used to access the entries.
The entry view protos also contain important methods that act on individual
entries. These methods include functionality for managing and changing existing
data in the soup, such as the FlushData method.
About the Slot View Protos 4
The slot view protos retrieve, display, edit, and save changes to any type of data
stored in the slots of your application soup’s entry frame.
Unless they are contained by either a newtEntryView or a
newtFalseEntryView, the slot views do not work. This is because the
entry views are responsible for setting references to a specific entry. These
references are used by the slot view to display data.
Slot views exist in two varieties: simple slot views and labelled input-line slot
views. Both kinds of slot views are tailored to display and edit a particular kind of

[p. 4-10]
data which they format appropriately. For example, the number views
(newtNumberView and newtRONumberView) format number data (according to
the value of a format slot you set).
The labelled input-line slot view protos provide you with a label, which you may
specify, for the input line. Additionally, the label may include a picker (pop-up menu).
These views also format a particular kind of data. To do this they use a special
NewtApp object known as a filter to specify a value for the flavor slot of the
labelled input-line slot views.
The filter object essentially acts as a translator between the target data frame (or
more typically, a slot in that frame) and the text field visible to the user. For
example, in the newtDateInputLine proto, a filter translates the time from a
time-in-minutes value to a string, which is displayed. The filter then translates the
string back to a time-in-minutes value, which is saved in the soup.
You can create custom filters by basing them on the proto newtFilter or on the
other filters documented in Table 3-1 (page 3-60) in the Newton Programmer’s
Reference. You can also create custom labelled input-line slot views. See the example
in “Creating a Custom Labelled Input-Line Slot View,” beginning on page 4-24.
You can have your label input-line protos remember a list of recent items. To do so,
all you need do is assign a symbol to the 'memory slot of your template. This
symbol must incorporate your developer signature. The system automatically
maintains the list of recent items for your input line. To use the list, you need to
use the same symbol with the AddMemoryItem, AddMemoryItemUnique,
GetMemoryItems, and GetMemorySlot functions, which are described in
Chapter 26, “Utility Functions.”
In addition, one special slot view, called the newtSmartNameView proto, allows
the user to choose a name from the soup belonging to the built-in Names application.
It adds the pop-up menu item, Other, to the picker; when the user chooses Other
from the newtSmartNameView proto, it displays the names in the Names
application soup in a system-provided people picker.
After you choose a name and close the view displaying the Names soup, that
name is displayed on the input line. The name is also put into the Picker menu.
A newtSmartNameView proto is shown in Figure 4-6.

[p. 4-11]
Figure 4-6 The smart name view and system-provided people picker
Stationery 4
Stationery, an extension you can add to any NewtApp application, is tightly
integrated with the NewtApp framework.
Stationery consists of two components that work together: a data definition (dataDef)
and a view definition (viewDef). The dataDef provides a definition of the data to be
used in the stationery. It is registered in conjunction with its display component,
which is a viewDef.
These extensions are available to the user through the New and Show stationery
buttons in the NewtApp application. The names of the viewDefs are displayed in
the Show menu. The New button is used either to propagate the new entry defined
in the dataDef or to display the names of the dataDefs. For more detailed
information, see Chapter 5, “Stationery.”
NewtApp Compatibility 4
The NewtApp framework did not exist prior to version 2.0 of Newton system
software. Applications created with NewtApp protos will not run on previous
versions of the Newton system.

[p. 4-12]
Some NewtApp protos are usable in your non-NewtApp applications. For example,
there is a newtStatusBarNoClose proto, see page 3-29 in the Newton
Programmer’s Reference, that is unique to NewtApp, which may be used, without
special provision, in a non-NewtApp application.
Other NewtApp protos—specifically the slot views—can function only within a
simulated NewtApp environment. The mechanism for creating this setup is the
newtFalseEntryView proto, described on page 3-44 in the Newton
Programmer’s Reference.
The slot views, documented in “Slot View Protos” (page 3-49) in Newton
Programmer’s Reference, provide convenient display and data manipulation
functionality that you can use to your advantage in an existing application.
Using NewtApp 4
The protos in the NewtApp application framework can be used to
■ create an application that has one data soup and can be built as a data viewer
or editor
■ add functionality to non-NewtApp applications
■ create and incorporate stationery extensions
When you use the set of protos that make up the NewtApp application framework,
you can quickly create an application that takes full advantage of the Newton
system services.
In addition, many of the protos may be used in applications built without the
framework. In particular, the slot views, used to display data, have built-in
functionality you may wish to use.
The framework works best when used with stationery to present different views of
and formats for the application’s data. The sample application, described in the
following sections uses a single piece of stationery, which consists of a dataDef
with two viewDefs. Stationery is documented fully in Chapter 5, “Stationery.”
The sample application is built using the Newton Toolkit (NTK) development environment. See Newton Toolkit User’s Guide for more information about using NTK.
Constructing a NewtApp Application 4
The sample “starter” application presented here shows how to get a NewtApp
application underway quickly. You may incorporate this sample code into your
applications without restriction. Although every reasonable effort has been made to
make sure the application is operable, the code is provided “as is.” The

[p. 4-13]
responsibility for its operation is 100% yours. If you are going to redistribute it,
you must make it clear in your source files that the code descended from
Apple-provided sample code and you have made changes.
The sample is an application for gathering data that supports the system services
routing, filing, and finding. It presents two views of the data to be collected: a
required default view; “IOU Info” (and an alternate “IOU Notes” view); and a
required overview. IOU Info and IOU Notes are stationery and appear as items in
the Show button’s picker. In addition, it shows how to implement the application in
the three styles of NewtApp applications: card, page, and roll. See the DTS sample
code for details.
The application starts with three basic NTK layout files:
■ The application base view—a newtApplication proto.
■ A default layout—one of the layout protos.
■ An overview layout—either the newtOverLayout or
newtRollOverLayout proto.
The application also contains the NTK layout files for the stationery, a dataDef,
and its two corresponding viewDefs:
■ iouDataDef
■ iouDefaultViewDef
■ iouNotesViewDef
The creation of these files is shown in Chapter 5, “Stationery.”
A NewtApp application must include standard InstallScript and
RemoveScript functions. Any icons must be included with a resource file; the
example uses CardStarter.rsrc. In the example, there is also a text file,
Definitions.f, in which application globals are defined. Neither the resource
file nor the text file is required.
The basic view slots, viewBounds, viewFlags, and viewJustify,
are discussed in Chapter 3, “Views,” and are called out in the samples only
when there is something unusual about them.
Using Application Globals 4
These samples use several application globals. When you use NTK as your
development system, they are defined in a definitions file, which we named
Definitions.f.
The values of the constants kSuperSymbol and kDataSymbol are set to the
application symbol. They are used to set slots that must have unique identifying
symbols. You are not required to use the application symbol for this purpose, but it
is a good idea, because the application symbol is known to be unique.

[p. 4-14]
One other global, unique to this application, is set. It is the constant kAppTitle,
set to the string "Card Starter".
Using newtApplication 4
This proto serves as the template for the application base view. This section shows
you how to use it to set up the
■ application base view
■ application soup
■ status bar; for layout-level control of the appearance and disappearance of
its buttons.
■ layout slots
■ stationery slots
Setting Up the Application Base View 4
The application base view template, newtApplication, should contain the basic
application element protos. When you use NTK to create the layout for the
newtApplication proto, you add to it a newtStatusBar proto (the status bar
at the bottom of the application) and a newtClockShowBar (the folder tab across
the top of the application).
Follow these steps to create the application base view:
1. Create a new layout and draw a newtApplication proto in it.
2. Place a newtStatusBar across the bottom of the layout.
3. Name the newtStatusBar proto status.
4. Place a newtClockShowBar proto across the top of the layout.
5. Save the layout file as baseView.t.
6. Name the layout frame baseView.
There are more than a dozen slots that need to be set in a newtApplication
proto. Several of the newtApplication slots can be set quickly. Set these slots
as follows:
■ Set the title slot to kAppTitle. Note that you must define this constant.
■ Set the appSymbol slot to kAppSymbol. This constant is automatically
defined by NTK.
■ Set the appObject slot to ["Item", "Items"].
■ Set the appAll slot to "All Items". Note that you’ll see this displayed on a
folder tab.

[p. 4-15]
■ Optional. Set the statusBarSlot to contain the declared name of the status
bar so layouts can use it to control the buttons displayed on it. Use the symbol
'status to set it.
If you wish to override a system message like ViewSetupFormScript, which is
called before a view is displayed on the screen, make sure to call the inherited
method at the end of your own ViewSetupFormScript method. Also, you may
wish to add a ReOrientToScreen method to the newtApplication base
view so your application can rotate to a landscape display. This message is sent to
each child of the root view when the screen orientation is changed. See
ReOrientToScreen (page 2-73) in Newton Programmer’s Reference for details.
Finally, be sure to add the layout file baseView.t to your project and mark it as
the application base view.
Tying Layouts Into the Main Application 4
The allLayouts slot in the newtApplication proto is a frame that contains
symbols for the application’s layout files. It must contain two slots, named
default and overview, that refer to the two layout files used for those
respective views.
The section “Using the Layout Protos,” beginning on page 4-16, shows how to use
the NewtApp layout protos to construct these files. Assume they are named Default
Layout and Overview Layout for the purpose of setting the references to them in
the allLayouts slot. The following code segment sets the allLayouts slot
appropriately:
allLayouts:= {
default: GetLayout("Default Layout"),
overview: GetLayout("Overview Layout"),
}
Setting Up the Application Soup 4
The newtApplication proto uses the values in its allSoups slot to set up and
register your soup with the system.
The framework also looks in the allSoups slot to get the appropriate
soup information for each layout. It does this by matching the value of
the layout’s masterSoupSlot to the name of a frame contained in the
newtApplication.allSoups slot. See the section “Using the Layout Protos,”
following this one.
This application contains only one soup, though a NewtApp application can
contain more than one. Each soup defined for a NewtApp application must be
based on the newtSoup proto. The slots soupName, soupIndices, and
soupQuery must be defined within the allSoups soup definition frame.

[p. 4-16]
Use code similar to the following example to set the allSoups slot:
allSoups:=
{ IOUSoup: {_proto: newtSoup,
soupName: "IOU:PIEDTS",
soupIndices: [
{structure: 'slot,
path: 'title,
type: 'string},
{structure: 'slot,
path: 'timeStamp,
type: 'int},
{ structure: 'slot,
path: 'labels,
type: 'tags }
],
soupQuery: {type: 'index, indexPath:
'timeStamp},
soupDescr: "The IOU soup.",
defaultDataType: '|BasicCard:sig|,}
}
Using the Layout Protos 4
Each NewtApp Application requires exactly two layouts: a default layout,
displayed when the application is opened, and an overview layout, displayed when
the Overview button is tapped.
The NewtApp framework layout proto you choose for your default view, sets up
your application as either a card-, roll-, or page-style application.
Unique slots in the layout protos include:
■ masterSoupSlot
■ forceNewEntry
The masterSoupSlot is the most important. It contains a reference to the
application soup in the newtApplication.allSoups slot, from which the
layout gets its data.
■ The forceNewEntry slot allows your application to deal gracefully with
the situation created when someone opens a folder that is empty. If the
forceNewEntry slot is set to true in that situation, an entry is automatically
created. Otherwise, an alert slip announces that there are no items in this list,

[p. 4-17]
where items is replaced by the value of the appObject slot set in the
newtApplication base view. An example of this message from the Names
application is shown in Figure 4-7.
Figure 4-7 The message resulting from a nil value for forceNewEntry
Using newtOverLayout 4
The slots you must set for an overview are shown in the Overview Layout browser
in Figure 4-8.
Figure 4-8 The overview slots
Follow these steps to create the required overview layout:
1. Open a new layout window and drag out a newtOverLayout proto.
2. Name it Overview Layout.

[p. 4-18]
3. Set the masterSoupSlot to the symbol 'IOUSoup. This correlates to the
name of the soup as it is set up in the newtApplication.allSoups slot.
See “Setting Up the Application Soup,” beginning on page 4-15.
4. Add the forceNewEntry slot. Leave it with the default value true.
This causes a new entry to be created if a user tries to open an empty folder.
5. Add a viewFormat slot and set the Fill value to White. This makes the data
it displays look better and keeps anything from inadvertently showing through.
In addition, the white fill improves the speed of the display and enhances view
performance.
6. Set the name slot to a string like “Overview”.
7. Add a centerTarget slot and set it to true. This assures that the entries are
centered for display in the Overview.
Controlling Menu Buttons From Layouts 4
Once the name of the status bar is declared to the application base view (in the
newtApplication.statusBarSlot), you may control the appearance and
disappearance of buttons on the status bar, from the layout view, as needed.
To do this, you must specify which buttons should appear on the status bar by
using the slots menuLeftButtons and menuRightButtons. Each of these is
an array that must contain the name of the button proto(s) that you wish to appear
on the menu bar’s left and right sides. When you use these arrays, the button protos
listed in them are automatically placed correctly on the status bar, according to the
current human interface guidelines.
To appropriately set up the appearance of the status bar for display in the Overview,
first add the optional slots menuLeftButtons and menuRightButtons. The
buttons you name in these slots replace the menu bar buttons from the main layout,
since the statusBarSlot is set there.
Set the menuLeftButtons slot to an array that includes the protos for the
Information and New buttons. These buttons are automatically laid out on the
status bar, going from left to right.
menuLeftButtons:=[
newtInfoButton,
newtNewStationeryButton,
]
Set the menuRightButtons slot to an array that includes the protos for the
Action and Filing buttons. These buttons are automatically laid out on the status
bar from right to left.

[p. 4-19]
menuRightButtons:=[
newtActionButton,
newtFilingButton,
]
Be sure to add the Overview Layout template file to your NTK Project window.
Creating the Default Layout 4
This is the view you see upon opening the application. Since it will eventually
contain views that display the data, it needs to know about the application soup.
The masterSoupSlot identifies the application soup to the layout proto. The
symbol in this slot must match the name of a soup declared in the allSoups slot
of the newtApplication base view, which was IOUSoup. In the layout it is
used as a symbol to set the value of the masterSoupSlot.
Follow these steps to create the required default layout:
1. Open a new layout window in NTK and drag out a newtLayout proto.
2. Name it default.
3. Set the masterSoupSlot to the symbol 'IOUSoup. This correlates to the
name of the soup as it is set up in the newtApplication.allSoups slot.
See “Setting Up the Application Soup,” beginning on page 4-15.
4. Add a forceNewEntry slot.Leave the default value true. This causes a new
entry to be created when a user tries to open an empty folder.
5. Set the viewFormat slot’s Fill value to White. This makes the data it displays
look better and keeps anything from inadvertently showing through. In addition,
the white fill improves the speed of the display and enhances view performance.
Be sure to add the default template file to your NTK Project window.
Using Entry Views 4
Entry views are used as containers for the slot views that display data from the
slots in the target entry of the application soup. They are also the containers for the
different header bars. Note that entry views are not necessary in the overview
layout, since the overview layout displays items as shapes.
The entry view sets values needed to locate the data to be displayed in the slot
views it will contain. These values include references to the data cursor (the
dataCursor slot), the soup entry that contains the stored data (the target slot),
and the view to display data (the targetView slot).

[p. 4-20]
Follow these steps to ready your application for the slot views:
1. Drag out a newtEntryView proto on top of the newtLayout proto.
2. Optional. Name it theEntry.
There are no unusual slots to set in an entry view. Therefore, you are ready to add
the header and slot view protos.
3. Drag out a newtEntryPageHeader across the top of the newtEntryView.
4. Under the header, drag out a newtStationeryView proto that covers the rest
of the entry view. This special view is not be visible; its function is to provide a
bounding box for the viewDef that will eventually be displayed.
The layout should look like the screen shot shown in Figure 4-9.
Figure 4-9 The information button and picker.
Registering DataDefs and ViewDefs 4
Several slots in the newtApplication base view enable you to identify the
stationery in your application. These slots include the allViewDefs,
allDataDefs, and superSymbol slots.
Note
To see how to create the stationery used as part of this application,
consult Chapter 5, “Stationery.” The allDataDefs and
allViewDefs slots, which are discussed here, contain
references to those dataDefs and viewDefs. ◆
The allDataDefs and allViewDefs slots are assigned references to the NTK
layout files containing your dataDefs and viewDefs. Once this is done, the
NewtApp framework automatically registers your stationery with the Newton
system registry when your application is installed on a Newton device.
Each allDataDefs and allViewDefs slot contains frames that are required to
contain slots with identical names, to indicate the dataDefs and viewDefs that work
together. (A dataDef must be registered with its set of viewDefs because dataDefs
use viewDefs to display their data.)
In the allDataDefs slot is a frame containing a reference to the NTK layout
template for a single dataDef. In the frame within the allViewDefs slot is the

[p. 4-21]
frame containing slots with references to all the viewDef layout templates that
work with that dataDef.
The recommended way to name the corresponding allDataDefs and
allViewDefs slots is to set the slot names to the data symbol constant,
as shown in the following code examples.
Set the allDataDefs slot to return a frame with references to all the application’s
dataDefs, as follows:
result := {};
result.(kDataSymbol) := GetLayout("IOUDataDef");
// result.(kData2Symbol) := ... to add a 2nd DataDef
result;
Set the allViewDefs slot to return a frame with references to all the application’s
viewDefs, in a parallel manner, as shown in the following code:
result := {};
result.(kDataSymbol) := {
default: GetLayout("IOUDefaultViewDef"),
notes: GetLayout("IOUNotesViewDef"),
iouPrintFormat: GetLayout("IOUPrintFormat"),
// Use for routing (beaming, mailing, transports):
frameFormat: {_proto: protoFrameFormat},
};
// Use to add a 2nd DataDef:
// result.(kData2Symbol) := {...}
result;
A NewtApp application only accepts stationery when a dataDef has a
superSymbol with a value matching the value of the newtApplication
base view’s superSymbol slot. For this reason you want the value of the
superSymbol slot to be a unique symbol. This sample application uses
the constant kSuperSymbol, which is set to the application symbol
'|IOU:PIEDTS|, to set the superSymbol slot.
Using the Required NewtApp Install and Remove Scripts 4
An InstallScript function and RemoveScript function are required to
register your NewtApp application with the system for the various system services.
These scripts are boilerplate functions you should copy unaltered.

[p. 4-22]
You should create a text file, which you save as Install&Remove.f, into which
to copy the functions:
InstallScript := func(partFrame)
begin
partFrame.removeFrame :=
(partFrame.theForm):NewtInstallScript(partFrame.theForm);
end;
RemoveScript := func(partFrame)
begin
(partFrame.removeFrame):NewtRemoveScript(removeFrame);
end;
This file should be the last one processed when your application is built. (In NTK
this means that it should appear at the bottom of the Project file list.)
If you have included the stationery files built in Chapter 5, “Stationery,” you may
now build, download, and run your NewtApp application.
Using Slot Views in Non-NewtApp Applications 4
The NewtApp slot view protos have a lot of functionality built into them which you
may want to use in a non-NewtApp application. You can do this by keeping your
existing application base view, removing the existing entry view layer and its
contents, replacing it with a newtFalseEntryView proto, and placing the slot
views in the newtFalseEntryView.
The following requirements must be satisfied for slot views to work outside a
NewtApp application:
■ The parent of the newtFalseEntryView must have the following slots:
n target
n targetView
■ The slot views must be contained in a newtFalseEntryView proto.
■ The newtFalseEntryView must receive a Retarget message whenever
entries are changed.
Modifying the Base View 4
This discussion assumes that you already have a base view set up as part of your
NTK project and that a newtFalseEntryView will be added to it later. If that is
the case, you already have slots set with specifications for a soup name, soup
indices, a soup query, and a soup cursor (among numerous others.)

[p. 4-23]
Certain slots must be added to these base view slots for your application to be able
to utilize the false entry view and the slot views. First, you must be sure to add a
target slot and targetView slot, so that the false entry view can set them when
an entry is changed. Second, you should include a method that sends the
Retarget message to the false entry view when an entry is changed. As an
example, you may wish to implement the following method, or one like it:
baseView.DoReTargeting := func()
theFalseEntryView:Retarget()
There are several places in your code where this message could be sent. For
instance, if your application scrolls through entries, you should send the
DoReTargeting message, defined above, to ViewScrollUpScript
and ViewScrollDownScript. Following is an example of a
ViewScrollUpScript method that scrolls through soup entries:
func()
begin
EntryChange(target);
cardSoupCursor:Prev();
:ResetTarget();
:DoRetargeting();
end
Other places where you may want to send the Retarget message include a
delete action method, a ViewSetupDoneScript method (which executes
immediately before a view is displayed or redisplayed), or even the
ButtonClickScript method of a button that generates new entries and
thus changes the soup and its display.
Using a False Entry View 4
The example used here, in which the newtFalseEntryView is implemented, is
a non-NewtApp application that supports the use of slot views. If you want to adopt
slot views into an existing application, you must use newtFalseEntryView.
Once you have an application base view set up, you may add the following slots to
your newtFalseEntryView:
■ Add a dataCursorSlot and set it to the symbol 'cardSoupCursor. This
symbol should match a slot defined in your application base view. The slot may
be omitted if your base application view’s cursor slot is set to the default name
dataCursor.
■ Add a dataSoupSlot and set it to the symbol 'cardSoup. This symbol
should match a slot defined in your application base view. The slot may be

[p. 4-24]
omitted if your base application view’s soup slot is set to the default name
dataSoup.
■ Add a soupQuerySlot and set it to the symbol 'cardSoupQuerySpec.
This symbol should match a slot defined in your application base view. The slot
may be omitted if your base application view’s soup query slot is set to the
default name soupQuery.
Finally, you should make sure to declare the newtFalseEntryView to the
application base view so the base view can send Retarget messages to the false
entry view when data is changed.
For more information about the newtFalseEntryView see the Newton
Programmer’s Reference.
Creating a Custom Labelled Input-Line Slot View 4
You may find situations in which you need to create a custom slot view to get one
that does exactly what your application requires. For example, the NewtApp
framework does not yet contain a slot view that can display a picture. This is
possible after you know more about how the slot views work.
In general, a slot view performs the following functions:
■ Target data; that is, updates a soup entry from its contents and vice versa.
■ Format data by using a filter.
■ Allow you to place (“jam”) the data from another soup entry in this slot view. Of
the built-in slot views, the newtSmartName proto does this.
All slot views assume a soup entry has been set by the parent view as the value of
the target slot. The target slot contains a reference to the soup entry. The soup
entry contains the slot with the data to be displayed in a given slot view and stores
the new data.
Slot views also require a path slot which refers to the specific slot within the
target entry. The path expression must lead to a slot that holds the correct
kind of data for a given slot view. For instance, the path slot of a
newtROTextDateView proto must refer to a slot in an entry that contain a
integer date.
In the label input-line slot view protos, formatting is accomplished by selecting the
correct NewtApp data filter as the value of the slot view’s flavor slot. Note that
some of the NewtApp data filters also specify a particular system picker which will
be available when you use the popup option for your slot view. See the DTS
sample code to see how to create a new newt proto.

[p. 4-25]
Summary of the NewtApp Framework 4
Required Code 4
Required InstallScript 4
InstallScript := func(partFrame)
begin
partFrame.removeFrame := (partFrame.theForm):
NewtInstallScript(partFrame.theForm);
end;
Required RemoveScript 4
RemoveScript := func(partFrame)
begin
(partFrame.removeFrame):NewtRemoveScript(removeFrame);
end;
Protos 4
newtSoup 4
myNewtSoup := {
_proto: newtSoup, // NewtApp soup proto
soupName: "MyApp:SIG", // a string unique to your app.
soupIndices: [ //soup particulars, may vary
{structure: 'slot, //describing a slot
path: 'title, // named “title” which
type: 'string}, //contains a string
...], // more descriptions may follow
soupQuery: { // a soup query
type: 'index,
indexPath:'timeStamp}, // slot to use as index
soupDescr:"The Widget soup."//string describing the soup
defaultDataType:'soupType , //type for your soup entry

[p. 4-26]
AddEntry: //Adds the entry to the specified store
func(entry, store) ...
AdoptEntry: // Adds entry to the application soup while
func(entry, type)... // preserving dataDef entry slots
CreateBlankEntry: // Returns a blank entry
func() ...
DeleteEntry: // Removes an entry from its soup
func(entry) ...
DuplicateEntry: // Clones and returns entry
func(entry) ...
DoneWithSoup: // Unregisters soup changes and soup
func(appSymbol) ...
FillNewSoup: // Called by MakeSoup to add soup
func() ...// values to a new soup
MakeSoup: // Used by the newtApplication proto
func(appSymbol)... // to return and register a new soup
GetCursor: // Returns the cursor
func() ...
SetupCursor: // Sets the cursor to an entry in the
func(querySpec) ... // master soup
Query: // Performs a query on a newtSoup
func(querySpec) ...
GetAlias: // Returns an entry alias.
func(entry)...
GetCursorPosition: // Returns an entry alias.
func() ...
GoToAlias: // Returns entry referenced by the alias.
func(alias)...
}

[p. 4-27]
newtApplication 4
myNewtAppBaseView := {
_proto: newtapplication, // Application base view proto
appSymbol: '|IOU:DTS| //Unique application symbol
title: "Roll Starter" // A string naming the app
appObject: ["Ox", "Oxen"]// Array with singular and
// plural strings describing application’s data
appAll: "All Notes" // Displayed in folder tab picker
allSoups: { //Frame defining all known soups for app
mySoup: {
 _proto: newtSoup,
 ... }
}
allLayouts: {
// Frame with references to layout files;
// both default and overview required.
default:GetLayout("DefaultLayoutFile"),
 overview:GetLayout("OverviewLayoutFile"),
 }
scrollingEndBehavior:'beepAndWrap // How scrolling is
// handled at end of view; can also be 'wrap, 'stop, or
// 'beepAndStop.
scrollingUpBehavior: 'bottom //Either 'top or 'bottom
statusBarSlot: 'myStatusBar //Declare name to base so
//layouts may send messages
allDataDefs: {'|appName:SIG|:GetLayout("yourDataDef")}
//Frame with dataDef symbols as slot names. Slot
// values are references to dataDef layout files.
allViewDefs:
{'|appName:SIG|: {default:GetLayout("yourViewDef")}}
// Frame with dataDef symbols as slot names. Slot
// values are references to frames of viewDef
// layout files.
superSymbol: '|appName:SIG| //Unique symbol identifying
//superSet of application’s soups
doCardRouting:true or 'onlyCardRouting //Enables
// filing and routing

[p. 4-28]
dateFindSlot: pathExpression // Enables dateFind for your
// app. Path must lead to a slot containing a date.
routeScripts: //Contains default Delete and Duplicate
//route scripts.
labelsFilter: //Set dynamically for filing settings
layout: // Set to the current layout
newtAppBase: //Set dynamically to identify, for
//instance, view to be closed when close box tapped
retargetChain: // Dynamically set array of views
// to update.
targetView: // Dynamically set to the view where
// target soup entry is displayed
target: // Set to the soup entry to be displayed
AddEntryFromStationery: //Returns blank entry with class
func(stationerySymbol)....// slot set to stationerySymbol
AdoptEntryFromStationery: // Returns entry with all slots
func(adoptee, stationerySymbol, store)...// from adopted frame
//and class slot set to stationerySymbol
AdoptSoupEntryFromStationery: //Same as above plus
func(adoptee, stationerySymbol, store, soup)... // you specify
//soup & store
FolderChanged: //Changes folder tab to new value
func(soupName, oldFolder, newFolder)....
FilterChanged: //Updates folder labels for each soup
func() .... //in the allSoups frame.
ChainIn: //Adds views needing to be notified for
func(chainSymbol) .... //retargeting to chainSymbol array.
ChainOut: //Removes views from
func(chainSymbol) .... //chainSymbol array.
GetTarget: //Returns current soup entry.
func() ....
GetTargetView: //Returns view in which the
func() .... // target entry is displayed.
DateFind: // Default DateFind method defined in framework.
 // Set dateFindSlot in base view to enable it.
func(date, findType, results, scope, findContext)....

[p. 4-29]
Find: // Default Find method as defined in framework.
func(text, results, scope, findContext)...
ShowLayout:// Switches display to specified layout.
func(layout)...
NewtDeleteScript:// Deletes entry.
func(entry, view)... // Referenced in routeScripts array
NewtDuplicateScript:// Duplicates entry.
func(entry, view)... // Referenced in routeScripts array
GetAppState:// Gets app preferences, sets app, & returns
func()... // prefs. Override to add own app prefs.
GetDefaultState:// Sets default app preferences.
func()... // Override to add own app prefs.
SaveAppState:// Sets default app preferences.
func()... // Override to add own app prefs.
newtInfoButton 4
infoButton := { // The standard “i” info button
_proto: newtInfoButton,// Place proto in menuLeftButtons
DoInfoHelp: //Opens online help book
func()...,
DoInfoAbout: //Either opens or closes an
func()..., // About view
DoInfoPrefs: //Either opens or closes a
func()...,} // Preferences view
newtActionButton 4
actionButton := { // the standard action button
_proto: newtActionButton } // place in menuRightButtons
newtFilingButton 4
filingButton := { // the standard filing button
_proto: newtFilingButton } // place in menuRightButtons

[p. 4-30]
newtAZTabs 4
myAZTab:= { // the standard A-Z tabs
_proto: newtAZTabs,
PickActionScript: //Default definition keys to
func(letter)...} // 'indexPath of allSoups soup query
newtFolderTab 4
myFolderTab:= { // the plain folder tab
_proto: newtFolderTab }
newtClockFolderTab 4
myClockFolderTab:= { // digital clock and folder tabs
_proto: newtClockFolderTab }
newtStatusBarNoClose 4
aStatusBarNoClose:= { // status bar with no close box
_proto: newtStatusBarNoClose,
menuLeftButtons: [], //array of button protos
// laid out left to right
menuRightButtons: [], // array of button protos laid out
// right to left
newtStatusBar 4
aStatusBar:= { // status bar with close box
_proto: newtStatusBar
menuLeftButtons: [], //array of button protos
// laid out left to right
menuRightButtons: [], // array of button protos laid out
// right to left }
newtFloatingBar 4
aFloatingBar:= { // status bar with close box
_proto: newtFloatingBar,
menuButtons: [], // array of button protos }
newtAboutView 4
anAboutView:= { // The about view
_proto: newtAboutView }

[p. 4-31]
newtPrefsView 4
aPrefsView:= { // The preferences view
_proto: newtPrefsView }
newtLayout 4
aBasicLayout:= { // The basic layout view
_proto: newtLayout,
name: "", // Optional.
masterSoupSlot: 'mainSoup, // Required.
// Symbol referring to soup from allSoups slot
forceNewEntry: true, //Forces new entry when empty
//folder opened.
menuRightButtons:[], //Replaces slot in status bar
menuLeftButtons:[], //Replaces slot in status bar
dataSoup: 'soupSymbol,//Set to soup for this layout
dataCursor: ,// Set to top visible entry; main cursor
FlushData: //Flushes all children’s entries
func(),
NewTarget: //Utility resets origin and
func(), // resets screen
ReTarget: //Sets the dataCursor slot and resets
func(setViews),// screen if setViews is true
ScrollCursor: //Moves cursor delta entries and resets it.
func(delta),
SetUpCursor: //Sets cursor and returns entry.
func(),
Scroller: //Moves numAndDirection entries. Scrolls
func(numAndDirection)...,//up if numAndDirection <0.
ViewScrollDownScript: // Calls scroller with the
func()..., //value of 1.
ViewScrollUpScript: // Calls scroller with the
func()..., //value of -1.
DoRetarget(): // Calls the “right” retarget
func()...,
}

[p. 4-32]
newtRollLayout 4
myRollLayout:= { // Dynamically lays out child views
_proto: newtRollLayout, // using protoChild as default
protoChild: GetLayout("DefaultEntryView"), // Default view
name: "", // Optional.
masterSoupSlot: 'mainSoup, // Required.
// Symbol referring to soup from allSoups slot
forceNewEntry: true, //Forces new entry when empty
//folder opened.
menuRightButtons:[], //Replaces slot in status bar
menuLeftButtons:[], //Replaces slot in status bar
dataSoup: 'soupSymbol,//Set to soup for this layout
dataCursor: ,// Set to top visible entry; main cursor
// All newtLayout methods are inherited.
}
newtPageLayout 4
myPageLayout:= { // Dynamically lays out child views
_proto: newtPageLayout, // using protoChild as default
protoChild: GetLayout("DefaultEntryView"), // Default view
name: "", // Optional.
masterSoupSlot: 'mainSoup, // Required.
// Symbol referring to soup from allSoups slot
forceNewEntry: true, //Forces new entry when empty
//folder opened.
menuRightButtons:[], //Replaces slot in status bar
menuLeftButtons:[], //Replaces slot in status bar
dataSoup: 'soupSymbol,//Set to soup for this layout
dataCursor: ,// Set to top visible entry; main cursor
// All newtLayout methods are inherited.
}
newtOverLayout 4
myOverLayout:= { // Overview for page and card type layout
_proto: newtOverLayout
centerTarget: nil, // True centers entry in overview
masterSoupSlot: 'mainSoup, // Required.
// Symbol referring to soup from allSoups slot
name: "", // Required but not used.

[p. 4-33]
forceNewEntry: true, //Creates blank entry for layout
menuRightButtons:[], //Replaces slot in status bar
menuLeftButtons:[], //Replaces slot in status bar
nothingCheckable: nil, //True suppresses checkboxes
Abstract: //Returns shapes for items in overviews
func(targetEntry, bbox)..., //Override to extract text
GetTargetInfo: //Returns frame with target information
func(targetType)...,
HitItem: //Called when overview item is tapped.
func(index, x, y)...,
// All newtLayout methods are inherited.
}
newtRollOverLayout 4
myOverLayout:= { // Overview for roll-type application
_proto: newtRollOverLayout //Same as newtOverLayout
centerTarget: nil, // True centers entry in overview
masterSoupSlot: 'mainSoup, // Required.
// Symbol referring to soup from allSoups slot
name: "", // Required but not used.
menuRightButtons:[], //Replaces slot in status bar
menuLeftButtons:[], //Replaces slot in status bar
forceNewEntry: true, //Creates blank entry for layout
nothingCheckable: nil, //True suppresses checkboxes
Abstract: //Returns shapes for items in overviews
func(targetEntry, bbox)..., //Override to extract text
GetTargetInfo: //Returns frame with target information
func(targetType)...,
HitItem: //Called when overview item is tapped.
func(index, x, y)...,
// All newtLayout methods are inherited.
}
newtEntryView 4
anEntryView:= { // Invisible container for slot views
_proto: newtEntryView
entryChanged: //Set to true for flushing
entryDirtied: //Set to true if flush occurred
target: //Set to entry for display
currentDataDef: //Set to current dataDef

[p. 4-34]
currentViewDef: //Set to current viewDef
currentStatView: //Set to current context of viewDef
StartFlush: // Starts timer that flushes entry
func()...,
EndFlush: // Called when flush timer fires
func()...,
EntryCool: // Is target read-only? True report
func(report)..., //displays write-protected message
JamFromEntry: // Finds children’s jamFromEntry and sends
func(otherEntry)..., // message if found, then retargets
Retarget: // Changes stationery’s display then sends
func()...,//message on to child views
DoRetarget: // Calls the “right” retarget
func()...,//
}
newtFalseEntryView 4
aFalseEntryView:= {// Use as container for slot views in
_proto: newtFalseEntryView, // non-NewtApp applications.
targetSlot: 'target, //Parent needs to have slots
dataCursorSlot: 'dataCursor, //with names
targetSlot: 'dataSoup, //that match each of
dataSoup: 'soupQuery // these symbols.
// newtFalseEntryView inherits all newtEntryView methods.
}
newtRollEntryView 4
aRollEntryView:= { // Entry view for paper roll-style apps
_proto: newtRollEntryView, //stationery required.
bottomlessHeight: kEntryViewHeight, //Optional
// Inherits slots and methods from newtEntryView.
}
newtEntryPageHeader 4
aPageHeader:= { // Header bar for card or page-style apps
_proto: newtEntryPageHeader,
// contains no additional slots or methods
}

[p. 4-35]
newtEntryRollHeader 4
aRollHeader:= { // Header/divider bar for page or
// roll-style apps
_proto: newtEntryRollHeader,
hasFiling: true // Nil is no filing or action buttons
isResizable: true // Nil is no drag resizing
}
newtEntryViewActionButton 4
anEntryActionButton:= {// Action button to use on headers
// and within entry views
_proto: newtEntryViewActionButton
}
newtEntryViewFilingButton 4
anEntryFilingButton:= {// Filing button to use on headers
// and within entry views
_proto: newtEntryViewFilingButton
}
newtInfoBox 4
anInfoBox:= { // Floating view displayed when header
_proto: newtInfoBox, //icon tapped
icon: ,// Optional, default provided.
description: "",// Displayed in view next to icon.
}
newtROTextView 4
readOnlyTextView:= {// All simple slot views based on this
_proto: newtROTextView,
path: 'pathExpr,// Text stored and retrieved from here
styles: nil,// Plain text.
tabs: nil,// Tabs not enabled.
jamSlot: 'jamPathExpr,// New path for JamFromEntry.
TextScript: // Returns a text representation of data
func()..., //
JamFromEntry: // Retargets to jamPathExpr if not nil
func(jamPathExpr)..., //
}

[p. 4-36]
newtTextView 4
editableTextView:= {// This is the editable text view
_proto: newtTextView,
path: 'pathExpr,// Text stored/retrieved from here
styles: nil,// Plain text.
tabs: nil,// Tabs not enabled.
jamSlot: 'jamPathExpr,// New path for JamFromEntry.
TextScript: // Returns a text representation of data
func()..., //
JamFromEntry: // Retargets to jamPathExpr if not nil
func(jamPathExpr)..., //
}
newtRONumView 4
readOnlyNumberView:= {// Read-only number view
_proto: newtRONumView,
path: 'pathExpr,// Numbers stored/retrieved from here
format: %.10g,// For 10-place decimal; you may change
integerOnly: true,// Text to num conversion is int
TextScript: // Returns a text representation of data
func()..., //
JamFromEntry: // Retargets to jamPathExpr if not nil
func(jamPathExpr)..., //
}
newtNumView 4
editableNumberView:= {// Editable number view
_proto: newtNumView,
path: 'pathExpr,// Numbers stored/retrieved from here
format: %.10g,// For 10-place decimal; you may change
integerOnly: true,// Text to num conversion is int
TextScript: // Returns a text representation of data
func()..., //
JamFromEntry: // Retargets to jamPathExpr if not nil
func(jamPathExpr)..., //
}
newtROTextDateView 4
readOnlyTextDateView:= {// Read-only text and date view. One
_proto: newtROTextDateView, //format slot must be non-nil
path: 'pathExpr,// Data stored/retrieved from here

[p. 4-37]
longFormat: yearMonthDayStrSpec,// for LongDateStr
shortFormat: nil, // for ShortDateStr function
TextScript: // Returns a text representation of data
func()..., //
JamFromEntry: // Retargets to jamPathExpr if not nil
func(jamPathExpr)..., //
}
newtTextDateView 4
editableTextDateView:= {// Editable text and date view. One
_proto: newtTextDateView, //format slot must be non-nil
path: 'pathExpr,// Data stored/retrieved from here
longFormat: yearMonthDayStrSpec,// for LongDateStr
shortFormat: nil, // for ShortDateStr function
TextScript: // Returns a text representation of data
func()..., //
JamFromEntry: // Retargets to jamPathExpr if not nil
func(jamPathExpr)..., //
}
newtROTextTimeView 4
readOnlyTextTimeView:= {// Displays and formats time text
_proto: newtROTextTimeView,
path: 'pathExpr,// Data stored/retrieved from here
format: ShortTimeStrSpec,// for TimeStr function
TextScript: // Returns a text representation of data
func()..., //
JamFromEntry: // Retargets to jamPathExpr if not nil
func(jamPathExpr)..., //
}
newtTextTimeView 4
editableTextTimeView:= {// Editable time text
_proto: newtTextTimeView,
path: 'pathExpr,// Data stored/retrieved from here
format: ShortTimeStrSpec,// for TimeStr function
TextScript: // Returns a text representation of data
func()..., //
JamFromEntry: // Retargets to jamPathExpr if not nil
func(jamPathExpr)..., //
}

[p. 4-38]
newtROTextPhoneView 4
readOnlyTextPhoneView:= {// Displays phone numbers
_proto: newtROTextPhoneView,
path: 'pathExpr,// Data stored/retrieved from here
TextScript: // Returns a text representation of data
func()..., //
JamFromEntry: // Retargets to jamPathExpr if not nil
func(jamPathExpr)..., //
}
newtTextPhoneView 4
EditableTextPhoneView:= {// Displays editable phone numbers
_proto: newtTextPhoneView,
path: 'pathExpr,// Data stored/retrieved from here
TextScript: // Returns a text representation of data
func()..., //
JamFromEntry: // Retargets to jamPathExpr if not nil
func(jamPathExpr)..., //
}
newtAreaCodeLine 4
protonewtAreaCodeLine : = {
_proto: protonewtAreaCodeLine,
flavor: newtPhoneFilter
access: 'query
label: string //text to display in the highlight window
path: 'pathExpr,// Data stored/retrieved from here
}
newtAreaCodePhoneLine 4
protonewtAreaCodeLine : = {
_proto: protonewtAreaCodeLine,
flavor: newtPhoneFilter
access: 'query
label: string //text to display in the highlight window
path: 'pathExpr,// Data stored/retrieved from here
}

[p. 4-39]
newtROEditView 4
readOnlyEditView:= { // A text display view, which
// may have scrollers
_proto: newtROEditView,
optionFlags: kNoOptions, // disables scroller
//kHasScrollersOption enables scroller
doCaret: true, //caret is autoset
viewLineSpacing: 28,
path: 'pathExpr,// Data stored/retrieved from here
ScrolltoWord: // Finds words, scrolls to it, and highfunc(words, hilite)..., // lights it (if hilite is true)
}
newteditView 4
editView:= { // A text edit view, which
// may have scrollers
_proto: newtEditView,
optionFlags: kNoOptions, // disables scroller
//kHasScrollersOption enables scroller
doCaret: true, //caret is autoset
viewLineSpacing: 28,
path: 'pathExpr,// Data stored/retrieved from here
ScrolltoWord: // Finds words, scrolls to it, and highfunc(words, hilite)..., // lights it (if hilite is true)
}
newtCheckBox 4
checkBoxView:= { // A checkbox
_proto: newtCheckBox
assert: true,// Data stored/retrieved from here
negate: nil,// Data stored/retrieved from here
path: 'pathExpr,// Data stored/retrieved from here
ViewSetupForm: // Is target.(path)= assert?
func()..., //
ValueChanged: // Changes target.(path) value to its
func()..., // opposite either true or false
}

[p. 4-40]
newtStationeryView 4
stationeryView:= { // Used as bounding box and container
// view for viewDef
_proto: newtStationeryView
}
newtEntryLockedIcon 4
entryLockedIcon:= { //Shows lock if slot is on locked media
_proto: newtEntryLockedIcon
icon: nil,// Can also be: lockedIcon
Retarget : // displays either lock or unlocked icon
func()...,
SetIcon: // Changes target.(path) value to its
func()..., // opposite either true or false
}
newtProtoLine 4
basicInputLine:= { // Base for input line protos
_proto: newtProtoLine,
label: "",// Text for input line label
labelCommands: ["", "",],// Picker options
curLabelCommand: 1,// Integer for current command
usePopup: true,// When true with labelCommands array
// picker is enabled
path: 'pathExpr,// Data stored/retrieved from here
access: 'readWrite,// Could be 'readOnly or 'pickOnly
flavor: newtFilter,// Don’t change
memory: nil, // most recent picker choices
ChangePopup: // change picker items before they display
func(item, entry)..., //
UpdateText: // Used with Undo to update text to new text
func(newText)..., //
}
newtLabelInputLine 4
aLabelInputLine:= { // Labelled input line for text
_proto: newtLabelInputLine,
label: "",// Text for input line label
labelCommands: ["", "",],// Picker options
curLabelCommand: integer,// Integer for current command

[p. 4-41]
usePopup: true,// When true with labelCommands array
// picker is enabled
access: 'readWrite,// Could be 'readOnly or 'pickOnly
flavor: newtTextFilter,//
memory: nil, // most recent picker choices
path: 'pathExpr,// Data stored/retrieved from here
ChangePopup: // change picker items before they display
func(item, entry)..., //
UpdateText: // Used with Undo to update text to new text
func(newText)..., //
}
newtROLabelInputLine 4
aLabelInputLine:= { // Labelled display line for text
_proto: newtROLabelInputLine,
label: "",// Text for input line label
flavor: newtTextFilter,//
memory: nil, // most recent picker choices
path: 'pathExpr,// Data stored/retrieved from here
ChangePopup: // change picker items before they display
func(item, entry)..., //
UpdateText: // Used with Undo to update text to new text
func(newText)..., //
}
newtLabelNumInputLine 4
aLabelNumberInputLine:= { // Labelled number input line
_proto: newtLabelNumInputLine,
label: "",// Text for input line label
labelCommands: ["", "",],// Picker options
curLabelCommand: integer,// Integer for current command
usePopup: true,// When true with labelCommands array
// picker is enabled
access: 'readWrite,// Could be 'readOnly or 'pickOnly
flavor: newtNumberFilter,//
memory: nil, // most recent picker choices
path: 'pathExpr,// Data stored/retrieved from here
ChangePopup: // change picker items before they display
func(item, entry)..., //
UpdateText: // Used with Undo to update text to new text
func(newText)..., //
}

[p. 4-42]
newtROLabelNumInputLine 4
aDisplayLabelNumberInputLine:= {// Labelled number display line
_proto: newtROLabelNumInputLine,
label: "",// Text for input line label
flavor: newtNumberFilter,//
path: 'pathExpr,// Data stored/retrieved from here
UpdateText: // Used with Undo to update text to new text
func(newText)..., //
}
newtLabelDateInputLine 4
editableLabelNumberInputLine:= {// Labelled date input line
_proto: newtLabelDateInputLine,
label: "",// Text for input line label
labelCommands: ["", "",],// Picker options
curLabelCommand: integer,// Integer for current command
memory: nil, // most recent picker choices
usePopup: true,// When true with labelCommands array
// picker is enabled
access: 'readWrite,// Could be 'readOnly or 'pickOnly
flavor: newtDateFilter,//
path: 'pathExpr,// Data stored/retrieved from here
ChangePopup: // change picker items before they display
func(item, entry)..., //
UpdateText: // Used with Undo to update text to new text
func(newText)..., //
}
newtROLabelDateInputLine 4
displayLabelDateLine:= { // Labelled number display line
_proto: newtROLabelDateInputLine,
label: "",// Text for input line label
flavor: newtDateFilter,// Don’t change
path: 'pathExpr,// Data stored/retrieved from here
UpdateText: // Used with Undo to update text to new text
func(newText)..., //
}
newtLabelSimpleDateInputLine 4
editableLabelSimpleDateLine:= {// Labelled date display line
// accepts dates like 9/15 or 9/15/95

[p. 4-43]
_proto: newtLabelSimpleDateInputLine,
label: "",// Text for input line label
access: 'readWrite,// Could be 'readOnly or 'pickOnly
flavor: newtSimpleDateFilter,//
path: 'pathExpr,// Data stored/retrieved from here
UpdateText: // Used with Undo to update text to new text
func(newText)..., //
}
newtNRLabelDateInputLine 4
pickerLabelDateInputLine:= { // Input through DatePopup picker
_proto: newtNRLabelDateInputLine,
label: "",// Text for input line label
access: 'pickOnly,// Could be 'readOnly
flavor: newtDateFilter,//
path: 'pathExpr,// Data stored/retrieved from here
UpdateText: // Used with Undo to update text to new text
func(newText)..., //
}
newtROLabelTimeInputLine 4
displayLabelTimeLine:= { // Labelled time display line
_proto: newtROLabelTimeInputLine,
label: "",// Text for input line label
flavor: newtTimeFilter,// Don’t change
path: 'pathExpr,// Data stored/retrieved from here
}
newtLabelTimeInputLine 4
aLabelTimeInputLine:= { // Labelled time input line
_proto: newtLabelTimeInputLine,
label: "",// Text for input line label
labelCommands: ["", "",],// Picker options
curLabelCommand: integer,// Integer for current command
usePopup: true,// When true with labelCommands array
// picker is enabled
access: 'readWrite,// Could be 'readOnly or 'pickOnly
flavor: newtTimeFilter,// Don’t change
memory: nil, // most recent picker choices
path: 'pathExpr,// Data stored/retrieved from here
ChangePopup: // change picker items before they display
func(item, entry)..., //

[p. 4-44]
UpdateText: // Used with Undo to update text to new text
func(newText)..., //
}
newtNRLabelTimeInputLine 4
pickerLabelTimeInputLine:= { // Input through TimePopup picker
_proto: newtNRLabelTimeInputLine,
label: "",// Text for input line label
access: 'pickOnly,// Could be 'readOnly
flavor: newtTimeFilter,// Don’t change
path: 'pathExpr,// Data stored/retrieved from here
UpdateText: // Used with Undo to update text to new text
func(newText)..., //
}
newtLabelPhoneInputLine 4
aLabelPhoneInputLine:= { // Labelled phone input line
_proto: newtLabelPhoneInputLine,
label: "",// Text for input line label
usePopup: true,// When true with labelCommands array
// picker is enabled
access: 'readWrite,// Could be 'readOnly or 'pickOnly
flavor: newtPhoneFilter,// Don’t change
memory: nil, // most recent picker choices
path: 'pathExpr,// Data stored/retrieved from here
ChangePopup: // change picker items before they display
func(item, entry)..., //
UpdateText: // Used with Undo to update text to new text
func(newText)..., //
}
newtSmartNameView 4
smartNameLine:= { // protoPeoplePicker Input
_proto: newtSmartNameView, // from Names soup
label: "",// Text for input line label
access: 'readWrite,// Could be 'readOnly or 'pickOnly
flavor: newtSmartNameFilter,// Don’t change
path: 'pathExpr,// Data stored/retrieved from here
UpdateText: // Used with Undo to update text to new text
func(newText)...,
}

About Stationery 5-1
