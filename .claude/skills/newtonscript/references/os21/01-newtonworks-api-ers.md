# Newton OS 2.1 Engineering Documents, Chapter 1: NewtonWorks API ERS

> Source: Newton OS 2.1 Engineering Documents (Apple, preliminary draft, Oct 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 1-1]
NewtonWorks is a new built-in application that is based on the NewtApp
framework. It is shipped with two kinds of installed stationery: a word
processor (based on the new protoTXView—see the protoTXView ERS), and
a drawing application (see the Draw ERS).
In addition to the standard NewtApp methods, NewtonWorks has other
methods and slots. These are listed in the section below.
NewtonWorks allows the registration of different types of dataDefs. These
dataDefs appear in the New menu, and their corresponding default
viewDefs control the status bar as well as the scroll bars and the viewable
area. Each dataDef can have a number of print viewDefs, but only one
viewDef that the user sees, the 'default viewDef. The following sections
describe the slots and methods that NewtonWorks expects to find in
registered dataDefs and viewDefs.

[p. 1-2]
NewtonWorks-Specific slots 1
Slot descriptions
newtAppBase Contains the NewtonWorks base view.
viewDefView Contains the current viewDef view. Can be nil if no
viewDef is currently active, as in the case when the
current layout is the overview.
The following method is also provided.
UpdateStatusBar 1
newtAppBase:UpdateStatusBar()
Can be called to recreate the status bar. This will call the UpdateStatusBar
method of viewDefView , if there is a currently active viewDef.
The return value of this method is undefined and you should not rely on it.
DataDef 1
To register the dataDef, call RegDataDef with the symbol and the dataDef
frame. As in the NewtApp framework, the symbol of the dataDef is used as
the class slot of soup entries created by the dataDef.
Note that certain slots are required for all dataDefs, such as symbol, name,
description, superSymbol, icon, StringExtract, TextScript,
FillNewEntry, etc. These slots are not documented here unless their values
are NewtonWorks-specific. The slots that NewtonWorks expects are as
follows.
Slot descriptions
superSymbol Must be the symbol 'newtWorks.
The following methods are also expected in the dataDef.

[p. 1-3]
FindFn 1
dataDef:FindFn(entry, what, offset)
Called when an app-wide Find is performed. Return non-nil if the string
what is found in the document anywhere after offset. Return nil if not.
Note that if the string is in the soup entry (if FindStringInFrame returns
true) FindFn will not be called because NewtonWorks has already identified
the entry as matching the Find criteria.
FindSoupExcerpt 1
ownerView:FindSoupExcerpt(entry, finderFrame)
Called when the user performs a Find operation, to return a title for the item.
This is the standard 2.0 function FindSoupExcerpt.
Extracts the name of a specified item from the result frame and returns it as a
string. The system displays this string to identify the item in the Find
overview. If no items are found, the FindSoupExcerpt message is not sent.
ownerView The view specified by the owner slot in the result frame
returned by the search method, usually your
application’s base view. For more information, see the
section “Returning Search Results” (page 16-21) in
Newton Programmer’s Guide.
entry Soup entry whose title is needed.
finderFrame The finder frame your application added to the system’s
results array.
Info Preferences 1
The dataDef can specify extra preferences that appear in the info button
when the user is viewing an entry of that dataDef type. To do so, the dataDef
should have a slot called prefs which contains a frame with relevant
information.

[p. 1-4]
Slot descriptions
prefs A frame similar to the frames passed to PopupMenu, as
documented in the section “Specifying the List of Items
for a Popup” (page 6-37) in Newton Programmer’s Guide.
The standard slots in prefs (such as item, icon, etc.)
define the appearance of the command in the info
button. The frame must also contain a view template in
the prefsTemplate slot.
prefsTemplate
A view template for a slip that contains
the user interface elements needed for the
user to set the dataDef-specific prefs.
When the command is chosen from the info button, NewtonWorks will set
the slots target, newtAppBase, and viewDefView appropriately, and then
call BuildContext(prefsTemplate). The template must read the appropriate
slots in its ViewSetupFormScript method, and write the slots in its
ViewQuitScript method.
Note that the view must be closed by calling
newtAppBase:RememberedClose(base), or the unused view will use up RAM.
Infobox (Title slip) info 1
The dataDef can specify extra info that appears in the infobox when the user
taps to bring up the title slip. To do so, the dataDef should have a function
called InfoBoxExtract.
InfoBoxExtract 1
dataDef:InfoBoxExtract(target, boxInfo, viewDefView)
Called when the user brings up the title slip, to get the information to add to
the title slip. Return a shape which is the extra info to add to the slip, or nil
if no extra info.
target The current entry in NewtonWorks.
boxInfo A bounds frame where the text should be placed.
viewDefView The viewDef for the target.

[p. 1-5]
•••Appears to be optional.•••
Viewdefs 1
To register viewDefs, call RegisterViewDef with the dataDef symbol and
the viewDef frame. Note that certain slots are required for all viewDefs, such
as symbol, type, protection, etc. These slots are not documented here
unless their values are NewtonWorks-specific.
Printing requires the registration of a print format as documented in NPG
2.0. NewtonWorks does not expect any slots other than the ones required for
all print formats.
For the main viewDef, the slots that NewtonWorks expects are explained in
the following sections according to their function.
Find 1
This section describes the different methods supporting the various find
operations. Note that these find operations are document-specific; i.e. they
operate on the currently visible document.
The viewDef is responsible for putting the "Find" and "Find Again"
commands into the appropriate button in its statusBar. To do this, add
{keyMessage: 'NewtworksFind} and {keyMessage:
'NewtworksFindAgain} to the appropriate popup array. (NewtworksFind
and NewtworksFindAgain are defined in NewtonWorks, so the behavior will
be correct as long as these methods get called.)
NewtonWorks assumes that the viewDef defines a FindChange method. If
this method is not defined, the viewDef should not add the "Find" and "Find
Again" commands to any statusBar button, since Find will not operate within
the viewDef.

[p. 1-6]
FindChange 1
viewDef:FindChange(action, data)
Called when the user performs a Find operation from NewtonWorks Find/
Change slip.
action A symbol indicating the action the user requested:
'find, 'change, or 'changeAll.
data Varies depending on the value of action. See Table 2-1
for details.
ShowFoundItem 1
viewDef:ShowFoundItem(foundItem, finderFrame)
Called after the user performs a standard Newton Find operation (from the
Find slip that's built into ROM), to show the item that was found. This is the
same method documented in Newton Programmer’s Reference.
There is no specified return value.
Table 2-1 FindChange parameters and actions
action value data value FindChange method should do this
'find A string to find. Search for the next string that matches,
starting from the current selection. The
search should wrap if necessary. Return
true if the string is found, nil if not.
'change A frame with slots
findStr (string to find)
and changeStr (string
to replace with).
Replace the current selection with
changeStr. If findStr does not match the
current selection, this is an error condition.
Return true if the selection is replaced with
changeStr, nil if not.
'changeAll A frame with slots
findStr (string to find)
and changeStr (string
to replace with).
Replace all instances of findStr with
changeStr. Return the number of instances
replaced as an integer.

[p. 1-7]
Storage 1
This section describes the methods which support saving and retrieving
NewtonWorks documents.
The viewDef should call StartFlush when a change has been made. This
will cause SaveData to be called at idle time, which gives the view a chance
to save data to the soup. Even if StartFlush is never called, SaveData will
be called after a longer idle period, so the view gets a periodic chance to save
changes that aren't really data changes.
SaveData 1
viewDef:SaveData(target)
Called when the data is to be saved to the soup.
target The target entry to be saved.
If there is data to be saved, modify target to hold the data, and return true. If
nil is returned, the soup entry may still be saved if it has otherwise been
modified, e.g. by the NewtApp framework.
To save the data but not mark the entry as changed, for example if the hilite
location needs to be saved, return the symbol 'noRealChange, instead of
true. This will tell NewtonWorks to save the changes to the soup entry, but
not to update the modtime of the entry (as displayed in the title slip).
Scrolling 1
This section describes the methods necessary to support scrolling. Note that
the vertical scrollbar is always visible in NewtonWorks, whereas the
horizontal scroller does not appear if the document width doesn't require it.
To remove the scrollers altogether, the viewDef should supply a
GetScrollableRect method that returns nil. In this case, no other scroll
methods are required.

ViewScrollUpScript 1
viewDef:ViewScrollUpScript
Called when the scroll-up arrow is tapped. If this method is not defined, the
default behavior occurs, which is to scroll upwards by one screen in the
document.
ViewScrollDownScript 1
viewDef:ViewScrollDownScript
Called when the scroll-down arrow is tapped. If this method is not defined,
the default behavior occurs, which is to scroll downwards by one screen in
the document.
Scroll 1
viewDef:Scroll(scrollValues)
Called to scroll the view content (viewBounds minus the ruler) horizontally
and vertically as defined in scrollValues.
scrollValues A frame with x and y slots, to scroll the content by x
pixels horizontally and y pixels vertically.
The return value is not used.
Note that you must call UpdateAllScrollers from your Scroll method to
update the corresponding scroller.
GetScrollValues 1
viewDef:GetScrollValues()
Called to get the current scroll values. Return a frame with x and y slots
containing the vertical and horizontal scroll values, as integers.
GetTotalHeight 1
viewDef:GetTotalHeight()
Called to get the total height of the view. Return an integer.

[p. 1-9]
GetTotalWidth 1
viewDef:GetTotalWidth()
Called to get the total width of the view. Return an integer.
GetScrollableRect 1
viewDef:GetScrollableRect()
Called to get a rectangle that describes the scrollable area for the view.
Return a frame of integers (top, left, bottom, right) describing the
rectangle enclosing the view. If nil is returned, NewtonWorks removes the
scrollbars, and no other scroll methods are required.
UpdateAllScrollers 1
viewDef:UpdateAllScrollers(view, totalHeightChanged, scrolledV,
totalWidthChanged, scrolledH)
Unlike the other methods, you call this method. This method is internal to
NewtonWorks, and should be called when your view moves its origin, so
that the scrollers can be updated appropriately.
view The view (self).
totalHeightChanged A Boolean value indicating whether or not the
maximum value of the vertical scroller has changed.
scrolledV A Boolean value indicating whether or not the vertical
scroller thumb needs to be updated.
totalWidthChanged A Boolean value indicating whether or not the
maximum value of the horizontal scroller has changed.
scrolledH A Boolean value indicating whether or not the
horizontal scroller thumb needs to be updated.
Status Bar 1
This section describes the status bar information that NewtonWorks expects.

[p. 1-10]
Slot descriptions
statusLeftButtons
An array of button frames to put in the left portion of
the status bar, after the "New" button. The status bar
will be updated with the buttons in this array whenever
the viewDef appears. For more details on this array, see
the menuLeftButtons slot in the newtStatusBar proto
in Newton Programmer’s Reference .
statusRightButtons
An array of button frames to put in the right portion of
the status bar, before the routing and filing buttons. The
status bar will be updated with the buttons in this array
whenever the viewDef appears. For more details on this
array, see the menuRightButtons slot in the
newtStatusBar proto in Newton Programmer’s Reference .
UpdateStatusBar 1
viewDef:UpdateStatusBar()
This message is sent to the view identified by the viewDefView slot, if
NewtonWorks receives notification of an auxiliary button change. This can
occur if a package installs or removes an auxiliary button for NewtonWorks.
When this message is called, the view should update its statusLeftButtons
and statusRightButtons slots. Note that this method is optional.
The return value is not used.
Help 1
This section describes optional help settings that NewtonWorks will observe.
Slot descriptions
viewHelpTopic (optional) A string, used as the string index for the help
book to open to.
helpManual (optional) A frame defining the help manual to open.
This is the same as NewtApplication's helpManual slot.
The following help method is also supported.

[p. 1-11]
DoHelp 1
viewDef:DoHelp(entry)
If this method exists, it will be called when the user chooses Help from the
Prefs menu when the viewDef is visible, instead of the default behavior of
using the slots viewHelpTopic and helpManual to open help. If the default
behavior is desired, return 'loadHelp from this method.
Other 1
This section describes other slots and methods that NewtonWorks expects to
find in the viewDef.
Slot descriptions
symbol Must be 'default for the main viewDef.
PrefsChanged 1
viewDef:PrefsChanged(prefsFrame)
If this method is defined, it is called when the global preferences for
NewtonWorks are changed.
prefsFrame A frame containing the following slots:
metricUnits
True if using centimeters, nil if inches.
internalStore
True if always storing items on the
internal store.
ViewChangedScript 1
viewDef:ViewChangedScript(slot, view)
If this method is defined, it is called when the viewBounds of the view
changes as the result of a SetValue call.

[p. 1-12]
Registering Tools 1
This section describes how to add tools to the viewDefs that are installed in
NewtonWorks. The individual viewDefs are responsible for displaying the
tools installed for that viewDef, and for calling the tool correctly when it's
chosen from the Tools popup.
Use the method RegNewtWorksTool to register a new tool. Call
UnRegNewtWorksTool to unregister a tool. You can call GetNewtWorksTools
to return an array of registered tools.
Within the viewDef or status bar context, you can use the syntax
newtAppBase:FunctionName to call these methods. For example:
newtAppBase:GetNewtWorksTools.
RegNewtWorksTool 1
GetRoot().newtWorks:RegNewtWorksTool(toolSym, toolFrame)
Registers a tool for the viewDef identified by dataTypeSymbol slot in the
toolFrame frame. Returns nil if the tool was not successfully registered,
non-nil if it was.
toolSym A unique symbol under which to register the tool.
toolFrame A frame describing the command to appear in the Tools
popup. Each command is a frame similar to the frames
passed to PopupMenu, as documented in Newton
Programmer’s Guide. These standard slots (such as item,
icon, and all other slots supported by PopupMenu)
define the appearance of the command in the viewDef's
Tools button, but each viewDef defines the additional
slots it expects to see in this frame.
Every toolFrame must also contain the slot
dataTypeSymbol that contains a symbol identifying the
dataDef it's registered for. For example, tools for the
word processor have the symbol 'paper.
•••The Draw app may have its own registery. See the Draw ERS.•••

[p. 1-13]
For 'drawPaper (Draw) or 'paper (Word Processor) stationery, provide the
following additional slots and methods in toolFrame:
CmdFunc(viewDefView, newtAppBase)
A method called when the command is chosen from the
Tools button. viewDefView is the main viewDef.
newtAppBase is the NewtonWorks application.
keyCommand (optional) A frame with command key information,
containing the same slots as the frames used to register
command keys, as documented in the Keyboard ERS. To
register a command key that activates an item on the
Tools button, the keyCommand frame must contain the
function KeyFn(receiverView). This function is called
when the command key for this item is pressed. This
function should perform the action as if the command
were chosen from the Tools button. The return value of
this function is not used.
UnregNewtWorksTool 1
GetRoot().newtWorks:UnregNewtWorksTool(toolSym)
Unregisters a tool registered by RegNewtWorksTool.
toolSym The symbol under which the tool was originally
registered.
The return value of this method is undefined and you should not rely on it.
GetNewtWorksTools 1
GetRoot().newtWorks:GetNewtWorksTools(dataTypeSym)
Returns an array containing the tools identified by dataTypeSym. If no tools
were found, an empty array is returned.
dataTypeSym The dataTypeSymbol to look for among the registered
tools. This is used to match the dataTypeSymbol slot in
the toolFrame specified when the tool was registered. To
get all the tools registered for all data types, pass nil for
this parameter.

[p. 1-14]
NewtonWorks Word Processor Soup Format 1
NewtonWorks word processor soup entries have the following slots.
Slot descriptions
class The symbol 'paper
version Integer, the current version of the entry
title String which is the document title
timeStamp Creation date of the entry
realModTime Date the entry was most recently modified
saveData Frame returned from protoTXView Externalize call
(see protoTXView ERS)
hiliteRange Frame with the document's hilite range (see
protoTXView ERS)
margins Frame with slots top, left, bottom, right, which are
the document's margins in pixels.

Overview 2-1
