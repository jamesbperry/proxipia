# Newton Programmer's Guide 2.0, Chapter 15: Filing

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 15-1]
This chapter describes how your application can support the Filing service. This
service allows the user to
■ associate data items with folders displayed by the user interface
■ create, edit, or delete folders at will
■ specify the store on which a soup entry is to reside when it is filed
Before reading this chapter, you should understand the use of views to image data,
as explained in Chapter 3, “Views.” You should also understand the contents of
Chapter 11, “Data Storage and Retrieval,” which describes the soup-based storage
model on which the Filing service is based. If your application does not save data
as soup entries, you need to implement mock entries and related objects to provide
soup-like access to your data, as described in Chapter 12, “Special-Purpose Objects
for Data Storage and Retrieval.”
A related service called the Soupervisor allows the user to file or move all entries
in a specified soup at once. For more information, see the description of this
service in Chapter 19, “Built-in Applications and System Data.”
About Filing 15
The Filing service enables the user to associate data items with tags that represent
folders in the user interface. In most cases, the filed items are soup entries that
reside in their respective soups, rather than in any sort of directory structure. Filing
an item displayed on the screen simply associates its corresponding soup entry
with the tag that represents a particular folder. Soup entries hold this tag in their
labels slot. The Filing service also allows the user to move entries to a specified
store when they are filed.
The currently displayed application data to be filed is referred to as the target of
the filing action. The target may consist of multiple data items; for example, most
applications provide an overview view from which the user can file and move
multiple items simultaneously.

[p. 15-2]
Your application must provide a target view that can manipulate the target. The
target view is usually the same view that images the target data. Although the
application base view is often an appropriate target view, it may not be under all
circumstances. For example, each of these common situations has specialized
targeting needs:
■ Most applications allow the user to file and move multiple data items from
within an overview view. In this situation, the target may consist of multiple
items, and the overview view is usually the appropriate target view.
■ Applications that display more than one data item at a time, such as the built-in
Notes application, may need to specify which of several equal child views is
actually the target.
■ You might want the target view to be a floating window when one is present,
and the application’s base view at all other times.
You can override the system-supplied GetTargetInfo method to vary the target
and target view according to circumstances.
Applications with less-elaborate targeting needs can use the default
GetTargetInfo method supplied by the system. To use the
default GetTargetInfo method, your application base view must supply
target and targetView slots. You are responsible for updating the values
of these slots whenever the target changes; that is, whenever the data item on
display changes.
To file the target, the user taps a file folder button you provide. This view, which is
based on the protoFilingButton system prototype, looks like a button with a
picture of a paper file folder on it. Figure 15-1 provides two examples of views
based on the protoFilingButton system prototype.
Figure 15-1 Two examples of filing button views
protoFilingButton

views

[p. 15-3]
When the user taps the protoFilingButton view, it displays the Filing slip
shown in Figure 15-2.
Figure 15-2 Filing slip
The Filing slip displays a set of categories in which the target can be filed. These
filing categories include all folders available to the application that displayed the
Filing slip, as well as the Unfiled category. This slip also provides a close box that
dismisses it without making any changes.
The user can create new folders and edit the names of existing ones by means of
buttons the Filing slip provides for this purpose. When a new folder is created, it
may be designated as visible only from within a specified application; such a folder
is said to be a local folder belonging to the application that created it. Any folder
not created as a local folder is visible from all applications, and is called a global
folder. The system permits the creation of a maximum of twelve local folders per
application and twelve global folders system-wide. The system does not permit the
creation of local and global folders having the same name.
Most applications allow the user to create and view any combination of local and
global folders; however, you can suppress the display of either kind of folder if
necessary. For example, the Extras Drawer displays only its own filing categories
because those created by other applications are not likely to be useful for
organizing the display of application packages, soups, and so on.
When the user adds, removes, or edits filing categories, the folder change
notification service executes your previously registered callback function to
respond appropriately to these changes. You use the RegFolderChanged global
function to register a callback function with this service. The companion function
UnRegFolderChanged unregisters a specified callback function.
stores
Filing slip
filing categories
File button sends FileThis message and closes slip
close box closes slip without

making changes
Edit Folder button allows user to edit or delete filing categories
New button allows user to create new filing categories (folders)
appObjectFileThisOn string

[p. 15-4]
Filing and other system services display user messages containing a string that is
the user-visible name of your application. For example, this string is used to complete
the text displayed when the user creates a local folder. You need to create in your
application’s base view an appName slot that holds this string. Figure 15-3 depicts
the text displayed when the user creates a folder that is local to the Notepad
application.
Figure 15-3 Creating a local folder
The system determines whether to display global or local folders by testing the
values of optional slots you can supply in the application’s base view. You can set
the value of the localFoldersOnly slot to true to cause the Filing slip and
folder tab views to display only the current application’s local folders. You can set
the value of the globalFoldersOnly slot to true to cause the Filing slip and
folder tab views to display only global folders. When these slots are both nil or
missing, the Filing slip and folder tab display global folders and the current
application’s local folders.
▲ WARNING
The localFoldersOnly and globalFoldersOnly must not
both hold non-nil values at the same time. ▲
Your target view can provide an optional doCardRouting slot to control the
display of the buttons that specify the store on which to file the target. When an
external store is available and the value of the doCardRouting slot is true, the
Filing slip includes buttons that represent available stores.
You must supply the full text of the string that labels this group of store buttons.
This string is held in an appObjectFileThisOn slot that you provide. Similarly,
you must supply the full text of the string labelling the group of buttons that
represent filing categories. This string is held in an appObjectFileThisIn slot
that you provide. Figure 15-2 shows where the Filing slip displays these strings.
"Notepad" string is from appName slot

[p. 15-5]
When no external store is available or the value of the doCardRouting slot
is nil, the system displays the simplified version of the Filing slip shown in
Figure 15-4.
Figure 15-4 Filing slip without external store
This simplified version of the Filing slip does not include the buttons that allow
the user to choose a store. Note that the string labelling the group of buttons
representing filing categories differs slightly in this version of the Filing slip. This
string is provided by an appObjectFileThisIn slot that your application’s base
view supplies.
Regardless of other options you may have implemented, the Filing slip always
opens with the current filing category selected; for example, the 'business
folder is selected in Figure 15-4. If you include a non-nil
dontStartWithFolder slot in your target view, the Filing slip opens with no
default folder selected. This feature is intended for use when you cannot
necessarily determine a useful default filing category, such as when the target view
is an overview that displays the contents of multiple folders.
When the value of the doCardRouting slot is the 'onlyCardRouting symbol,
the Filing slip does not include the filing category buttons but allows the user to
move the target between available stores without changing its filing category.
Figure 15-5 shows the Filing slip when an external store is available and the value
of the target view’s doCardRouting slot is the 'onlyCardRouting symbol.
Figure 15-5 Filing slip for 'onlyCardRouting
appObjectFileThisIn string
appObjectFileThisOn

[p. 15-6]
When the user taps the File button, the system
■ invokes the GetTargetInfo method to discover the target and the target view
■ sends the FileThis message to the target view
Your target view must supply a FileThis method that performs any tasks
necessary to file the target, such as the following:
■ moving its soup entry to a different store
■ redrawing the current view
■ setting the target’s labels slot to its new value
■ performing any additional tasks that are appropriate
Your application must provide a folder tab view that
■ indicates the filing category of currently displayed data.
■ allows the user to choose a new filing category to display
The system provides protoNewFolderTab and protoClockFolderTab
system prototypes you can use to create your folder tab view. Views based on either
proto can display a title text string in the area to the left of the folder tab. The
protoNewFolderTab view displays a text string that you may supply optionally,
as shown in Figure 15-6.
Figure 15-6 A protoNewFolderTab view
data item to file
appAll string displayed by folder tab view
protoNewFolderTab view sends
NewFilingFilter
message when folder tab changes
title child view sends
TitleClickScript
message when folder user taps here
protoFilingButton view
optional
title.text
string

[p. 15-7]
The protoClockFolderTab is a variation on protoNewFolderTab
that displays the current time as its title text. Do not attempt to replace this
text; if you want to display your own title text in a folder tab view, use a
protoNewFolderTab view rather than a protoClockFolderTab view.
Figure 15-7 depicts a typical protoClockFolderTab view.
Figure 15-7 A protoClockFolderTab view
Either kind of folder tab view sends a TitleClickScript message to your
application when the user taps its title text. The protoClockFolderTab view’s
default TitleClickScript method opens the built-in Clock application. The
protoNewFolderTab view provides no default TitleClickScript method.
Your folder tab view can provide its own TitleClickScript method to
customize the action it takes in response to a tap on its title text. Your
titleClickScript method accepts no arguments.
Both kinds of folder tab views rely on an appObjectUnfiled slot that you
provide in your application’s base view. This slot contains the full text of the string
“Unfiled items”, in which items is the plural form of the target your application
manipulates; for example, “Unfiled Notes.” This string appears in the folder tab
view when the application displays data items not associated with any filing
category. This string is also displayed in the picker that opens when the user taps
the filing tab.
Both kinds of folder tab views also rely on the use of an appAll slot that you
provide in your application’s base view. This slot contains the full text of the string
“All items” in which items is the plural form of the target your application manipulates; for example, “All Notes.” This string appears in the folder tab view when
the application displays all its data items (including those that are not filed). This
string is also displayed in the picker that opens when the user taps the folder tab.
Tapping the folder tab displays a picker from which the user can choose a filing
category. Your application must filter the display of filed items according to the
category selected in this list; hence, the value retrieved from this list is referred to
as the filing filter. A check mark appears next to the currently selected filing filter;
the user can tap an item in the list to select a new filing filter. In addition to
selecting a filing filter in this picker, the user can specify whether to display items

[p. 15-8]
on the internal store, the external store or both; that is, the user can specify a stores
filter in addition to a labels filter. Figure 15-8 shows the folder tab picker in a view
based on the protoClockFolderTab proto.
Figure 15-8 Choosing a filing filter
To display items according to the user’s choice of store, your target view must
supply a storesFilter slot. When the target view has a storesFilter slot
and more than one store is available, the folder tab views allow the user to specify a
store in addition to a folder from which data items are retrieved for display. For
example, the user might choose to display only entries in the 'business folder
on the internal store.
When the user chooses any filter from this picker, the system updates the
storesFilter or labelsFilter slot and sends the target view a
NewFilingFilter message. The argument passed to this method by the system
tells you what changed—the stores filter or the labels filter—but not its new value.
You must supply a NewFilingFilter method that examines the
storesFilter or labelsFilter slot and queries your application’s soups
appropriately. If the value of the labelsFilter slot is nil, your
NewFilingFilter method must display all target items. Similarly, if
the value of the target view’s storesFilter slot is nil, your
NewFilingFilter method must display items on all available stores.
Your NewFilingFilter method must also perform any other actions
necessary to display the appropriate data, such as redrawing views affected by
the new filter value.
You can use the RegFolderChanged function to register your own callback
function to be executed when the user adds, deletes, or edits folder names. You
cannot respond adequately to these kinds of changes from within your
NewFilingFilter or FileThis methods alone.

[p. 15-9]
Filing Compatibility Information 15
Version 2.0 of the Newton operating system supports earlier versions of the Filing
interface completely—no code modifications are required for older filing code to
continue working under the version 2.0 operating system. However, it is strongly
suggested that you update your application to the version 2.0 Filing interface to
take advantage of new features and to remain compatible with future versions of
the Newton operating system. This section provides version 2.0 compatibility
information for applications that use earlier versions of the Filing interface.
Users can now create folders visible only to a specified application; the folders are
said to be local to that application. Folders created using previous versions of the
Filing interface are visible to all applications when first read on a 2.0-based system.
Applications can now filter the display of items according to the store on which
they reside and according to whether they are filed in local or global folders.
The symbols that represent folders are no longer tied to the strings that represent
them to the user, as they were in previous versions of the Newton operating system.
This new scheme allows you to use the same folder symbol everywhere for a
particular concept, such as a business, while varying the user-visible string
representing that folder; for example the user-visible string could be localized for
various languages.
Applications can now route items directly to a specified store from the Filing slip.
In addition, registration for notification of changes to folder names has been
simplified.
The protoFolderTab proto is replaced by the protoNewFolderTab and
protoClockFolderTab protos.
The protoFilingButton proto now supplies its own borders. You do not need
to enclose the filing button in another view to produce a border around the button.
The FolderChanged and FilingChanged methods are obsolete. They are
replaced by the FileThis method and the folder change notification mechanism.
If your application supplies a FileThis method, the system does not send
FolderChanged and FilingChanged messages to your application. Instead of
supplying a FolderChanged method, your application should register a callback
function with the folder change notification mechanism to perform tasks when the
user adds, deletes, or edits folders.
The FilterChanged method is obsolete; your application should supply a
NewFilingFilter method instead. Your NewFilingFilter method must
update the query that retrieves items matching the current filing category and
perform any other actions that are appropriate, such as redrawing views affected by
the change of filing filter. If your application supplies a NewFilingFilter
method, the system does not send FilterChanged messages to your application.

[p. 15-10]
The new slots appObjectFileThisIn and appObjectFileThisOn support
localization of your application’s Filing messages into languages having masculine
and feminine nouns.
The DefaultFolderChanged function is obsolete. Do not use this function.
The target and targetView slots are superseded by your override of the
GetTargetInfo method. However, if you do not override the system-supplied
GetTargetInfo method, you must include these slots in your application’s
base view.
Registration for notification of changes to folder names has been simplified. Use
the new functions RegFolderChanged and UnRegFolderChanged to register
for folder change notification.
Using the Filing Service 15
To support the Filing service, your application must
■ provide three views (a folder tab view, a filing button view, and a view that
images the filing target)
■ respond to two messages (FileThis and NewFilingFilter)
■ register a callback function with the folder change notification service
Additionally, you can
■ support the use of multiple target items
■ customize the Filing slip and folder set that your application uses
The remainder of this section describes these tasks in detail.
Overview of Filing Support 15
You need to take the following steps to support the Filing service:
■ Add a labels slot to your application’s soup entries.
■ Create in your application’s base view the slots appName, appAll,
appObjectFileThisIn, appObjectFileThisOn, and
appObjectUnfiled.
■ Supply a filing target. It is recommended that you override the GetTargetInfo
method; if you do not, your application base view must supply target and
targetView slots for use by the default method. You are responsible for
keeping the values of these slots current.
■ Create a labelsFilter slot in your application’s target view.

[p. 15-11]
■ Create a storesFilter slot in your application’s target view
■ Implement the FileThis and NewFilingFilter methods.
■ Add a filing button view and a folder tab view to your application.
■ Register a callback function with the folder change notification mechanism.
Optionally, you can
■ create a doCardRouting slot in your application’s base view
■ create a dontStartWithFolder slot in your target view
■ implement support for local or global folders only
■ customize the title text in your protoNewFolderTab view
■ provide a TitleClickScript method to customize the action your folder tab
view takes when the user taps its title text
The sections immediately following describe these tasks in detail.
Creating the Labels Slot 15
Each of your application’s soup entries must contain a labels slot. It is
recommended that you make this slot part of a default soup entry created by a
frame-constructor function you supply. (For information on the use of frameconstructor functions, see “Programmer’s Overview” on page 11-25 in Chapter 11,
“Data Storage and Retrieval.”)
When the user files a soup entry, the system stores a value in its labels slot.
Setting the value of the labels slot is really the only “filing” that is done—the
entry still resides in the soup, but your FileThis and NewFilingFilter
methods provide the user-interface illusion that the data has been put in a folder.
The labels slot can store either a symbol or the value nil. If the value stored in
this slot is nil, your FileThis method must treat the item as unfiled. If a symbol
is stored in this slot, your FileThis method must test the value of this slot to
determine whether the entry should be displayed and then redraw the display
appropriately. Similarly, your NewFilingFilter method tests the value of this
slot to determine whether to display the item when the filing filter changes.
Creating the appName Slot 15
You must create in your application’s base view an appName slot containing a
string that is the user-visible name of your application.

[p. 15-12]
Creating the appAll Slot 15
You must create in your application’s base view an appAll slot containing a string
of the form
"All Items"
where Items is the plural for the items to be filed, such as cards, notes, and so on.
For example, when the user taps the folder tab view in the built-in Notes
application, the last item in the picker is “All Notes.”
The following code fragment defines a typical appAll slot:
myAppBase := {… appAll: "All Notes", …}
Creating the appObjectFileThisIn Slot 15
You must define the appObjectFileThisIn slot in your application’s base
view. This slot holds the full text of the message to be displayed to the user when
filing a single item; for example,
“File this widget in”
This string is shown at the top of the Filing slip pictured in Figure 15-2 (page 15-3).
Creating the appObjectFileThisOn Slot 15
You must define the appObjectFileThisOn slot in your application’s base
view. This slot holds the full text of the string labelling the group of buttons that
represent stores in the Filing slip; for example,
“File this item on”
where item is the singular case of the target your application files, such as a card, a
note, and so on.
For an example of this string, see Figure 15-5 (page 15-5).
Creating the appObjectUnfiled Slot 15
You must define an appObjectUnfiled slot in your application’s base view.
This slot holds a string of the form
"Unfiled Items"
where Items is the plural case of the items to be filed, such as cards, notes, and so
on. For example, if the user taps the folder tab view in the built-in Notes application,
the first item in the picker is “Unfiled Notes.”
The following code fragment defines a typical appObjectUnfiled slot:
myAppBase := {… appObjectUnfiled: "Unfiled Notes", …}

[p. 15-13]
Specifying the Target 15
The GetTargetInfo method identifies the current target and target view to the
system. Depending on your needs, you can use the default version of this method
or override it.
If you use the default version, your application’s base view must supply target
and targetView slots that you update whenever the target or target view
changes. If you override this method, you provide these slots in the result frame
that it returns, rather than in your application’s base view. These slots provide the
same information regardless of whether they reside in the GetTargetInfo
method’s result frame or in the application’s base view.
Creating the Target Slot 15
The target slot contains the data item with which the user is working, such as the
soup entry that represents the currently displayed note to file. If there is no active
item, this slot must have the value nil.
Your application must update the value of the target slot every time the user
views a new item. Because the selection of a new item is an application-specific
detail, it is difficult to recommend a means of updating this slot that is appropriate
for every application; however, it is common to update the value of this slot from
the ViewClickScript method of the active view.
Creating the TargetView Slot 15
The targetView slot contains the view that receives messages from the Filing
service and can manipulate the target. The application’s base view is usually an
appropriate value for this slot.
Overriding the GetTargetInfo Method 15
You can implement your own GetTargetInfo method if the default version
supplied by the system is not suitable for your application’s needs. For example, if
your application images data items in floating windows or displays more than one
data item at a time, you probably need to supply a GetTargetInfo method that
can return an appropriate target and target view in those situations.
You must override the GetTargetInfo method in order to move an item to
another store when it is filed. The result frame returned by your GetTargetInfo
override can include an optional targetStore slot that specifies the store on
which an item is to reside when it is filed.
To override this method, create in your application base view a slot named
GetTargetInfo and implement this method as specified in the description of
the GetTargetInfo method (page 12-11) in Newton Programmer’s
Reference.

[p. 15-14]
Creating the labelsFilter slot 15
Your application’s target view must supply a labelsFilter slot. This slot holds
a value indicating the current filing filter selected by the user in the picker displayed
by the folder tab view. This slot can store either a symbol indicating the currently
displayed filing category or the value nil (which specifies that the Unfiled category
is currently displayed).
The system sets the value of the labelsFilter slot for you. Your
NewFilingFilter method must update the display of your application’s
data according to the value of this slot.
To display a predetermined filing category when your application opens, you can
set an initial value for the labelsFilter slot from within the application base
view’s ViewSetupFormScript method.
Creating the storesFilter slot 15
Your application’s target view must supply a storesFilter slot. This slot stores
a value indicating the current store filter selected by the user from the picker
displayed by the folder tab view. This slot can store either a symbol or the value nil.
The system sets the value of the storesFilter slot for you. Your
NewFilingFilter method must update the display of your application’s
data according to the value of this slot.
To display items on a particular store when your application opens, you can set an
initial value for the storesFilter slot from within the application base view’s
ViewSetupFormScript method.
Adding the Filing Button 15
You need to take the following steps to add the protoFilingButton view to
your application:
■ In NTK, sketch the filing button using the protoFilingButton proto and
declare it to the application’s base view.
■ Set appropriate values for the button’s viewBounds slot.
Adding the Folder Tab View 15
Your application’s base view must provide a view that displays the currently
selected filing category and allows the user to select a new filing category. This
view is based on either the protoNewFolderTab or protoClockFolderTab
system proto.
Adding the folder tab view to your application is easy. In NTK, sketch the folder
tab in your application’s base view using the protoNewFolderTab proto and

[p. 15-15]
declare your folder tab view to the application’s base view. The system sets the
folder tab view’s bounds for you at run time, positioning the folder tab relative to
its parent, near the top of the screen.
Customizing Folder Tab Views 15
The protoNewFolderTab proto supplies a child view named title that images
a string that you may supply optionally. To display your own string as the title text
in a protoNewFolderTab view, use the global function SetValue to set the
value of the text slot in the title view child of your folder tab view.
For example,
SetValue(myNewFolderTab.title, 'text, "My text");
▲ WARNING
Do not create a title slot in any folder tab view. Do not replace
the title text in a protoClockFolderTab view. ▲
Defining a TitleClickScript Method 15
The folder tab view’s TitleClickScript method is invoked when the user taps
the title text in a protoNewFolderTab view or the time displayed as title text in
a protoClockFolderTab view. The default TitleClickScript method
provided for protoNewFolderTab views does nothing. The default
TitleClickScript method provided by the protoClockFolderTab view
displays the built-in Clock application.
You can provide your own TitleClickScript method to customize the action
your folder tab views take when the user taps them.
Implementing the FileThis Method 15
When the user taps the File button in the Filing slip, the system sends the
FileThis message to the target view. Your FileThis method must perform any
actions necessary to file the target and redraw the current display appropriately.
For example, if your application is displaying an overview list of unfiled items
when it receives this message, your FileThis method needs to redraw the list
without the newly filed item in it, providing the user-interface illusion that the item
has been moved.
Your FileThis method must also handle the case in which the user re-files an
item in the category under which it already resides. In this case, the appropriate
response is to do nothing; unnecessarily redrawing views that have not changed
makes the screen appear to flicker or flash. Because the value of the target’s
labels slot does not change unless you change it, you can test this slot’s current
value to determine whether the new value is different.

[p. 15-16]
The arguments to the FileThis method supply all the information necessary to file
a soup entry, including the item to file (the target), the category under which to file
it (the value to which you set the target’s labels slot), and the store on which to
file it.
If the value of the labelsChanged parameter to the FileThis method is true,
your FileThis method must use the value of the newLabels parameter to
update the value of the target’s labels slot. However, if the value of the
labelsChanged parameter is nil, the value of the newLabels parameter is
undefined—don’t use it!
Similarly, if the value of the storesChanged parameter is true, your
FileThis method must move the target to the new store. However, if the value of
the storesChanged parameter is nil, the value of the destStore parameter
is undefined.
The following code example shows the implementation of a typical FileThis
method. Remember to call EntryChangeXmit from this method so your changes
to filed entries are saved!
FileThis: // example code - your mileage may vary
func(target, labelsChanged, newLabels, storesChanged, destStore)
begin
if labelsChanged AND target.labels <> newLabels then
begin
target.labels := newLabels;
EntryChangeXmit(target, kAppSymbol);
end // labelsChanged
if storesChanged and (EntryStore(target) <> destStore) and
not destStore:IsReadOnly() then
begin
// move the entry to the new store & xmit change
// make sure you handle locked stores too
if EntryStore(target):IsReadOnly() then
EntryCopyXmit(target, destStore, kAppSymbol);
else
EntryMoveXmit(target, destStore, kAppSymbol);
end; //storesChanged
end; // FileThis
Implementing the NewFilingFilter Method 15
When the user changes the current filing filter in the folder tab view, the system
calls your application’s NewFilingFilter method. You need to define this
method in your application’s base view. Your NewFilingFilter method must
update the query that retrieves items matching the current filing category and

[p. 15-17]
perform any other actions that are appropriate, such as redrawing views affected by
the change in filing filter.
The symbol passed as the sole argument to your NewFilingFilter method
specifies which of the storesFilter or labelsFilter slots changed in value.
This argument does not specify the slot’s new value, however. Your
NewFilingFilter method must use the current value of the specified slot to
retrieve those soup entries that fall into the new filing category.
The following code example shows the implementation of a typical
NewFilingFilter method, which queries the application soup for the entries
that match the current filing category and then redraws views affected by the
change in filing category.
NewFilingFilter: func(newFilterPath)
begin
// first figure out if query should be done on
// a union soup or on a specific store soup
// this is to make filter by store more efficient
local querySoup := GetUnionSoupAlways(kSoupName) ;
if storesFilter and storesFilter:IsValid() then
querySoup := querySoup:GetMember(storesFilter) ;
// now construct the query based on the labelsFilter
// and set my application cursor (called myCursor)
// to the new query
// the default is to show all items, i.e.,
// labelsFilter is '_all
local theQuery := nil ;
if NOT labelsFilter then
// labelsFilter is NIL, so show only those entries
// that do not have a valid tag in the labels
// slot
theQuery := {none: GetFolderList(appSymbol, nil)};
else if labelsFilter <> '_all then
// labelsFilter is some specific folder
theQuery := {all: labelsFilter} ;
myCursor := querySoup:Query(theQuery) ;

[p. 15-18]
// now redraw views affected by the change
// NOTE: You could keep track of the original
// labelsFilter and storesFilter to see
// whether you need to actually do work.
end
Using the Folder Change Notification Service 15
You can use the RegFolderChanged global function to register callback
functions that are executed when the user adds, removes, or edits folders. Most
applications register these functions only while the application is actually open, so
the application base view’s ViewSetupFormScript is an ideal place from which
to call the RegFolderChanged function. For example,
myCallback1 := func(oldFolder,newFolder);
begin
// retag entries
end;
myAppBase.viewSetupFormScript := func ()begin
RegFolderChanged('|myFnId1:myApp:mySig|, myCallback1);
end;
The UnRegFolderChanged function removes a specified callback from use by
the folder change mechanism. Most applications unregister their folder change
callback functions when they close, making the application base view’s
ViewQuitScript method an appropriate place to unregister folder change
callback functions. For example,
myAppBase.viewQuitScript := func ()begin
UnRegFolderChanged('|myFnId1:myApp:mySig|);
end;
Creating the doCardRouting slot 15
If you want to move items between stores from within the Filing slip, you need to
create a doCardRouting slot in your application’s base view. When an external
store is available and the value of this slot is non-nil, the Filing slip displays
buttons allowing the user to route the target to a specified destination store. If this
slot has a non-nil value but no external store is available, these “card-routing”
buttons are not displayed.

[p. 15-19]
Using Local or Global Folders Only 15
To suppress the display of either local or global folders in the Filing slip and the
folder tab views, you can set the values of optional localFoldersOnly and
globalFoldersOnly slots that you supply in your application’s base view. Note
that the use of local or global folders only is intended to be an application design
decision that is made once, rather than a user preference that can change.
When the localFoldersOnly slot holds the value true, the Filing slip and
folder tab views do not display the names of global folders. When the
globalFoldersOnly slot holds the value true, the Filing slip and folder tab
views do not display the names of local folders.
▲ WARNING
The localFoldersOnly and globalFoldersOnly must not
both hold non-nil values at the same time. ▲
Adding and Removing Filing Categories Programmatically 15
You can use the AddFolder and RemoveFolder global functions to modify the
set of folders (filing categories) available to your application. Note that the
RemoveFolder function does not remove any folder that is also used by other
applications. For more information, see the descriptions of these methods in the
Newton Programmer’s Reference.
Interface to User-Visible Folder Names 15
Symbols that represent folders are not tied to the strings that represent those folders
to the user. As a result, you can use the same folder symbol everywhere for a
particular concept, such as a business, while varying the user-visible string
representing that folder; for example the user-visible string could be localized for
various languages.
You can use the GetFolderStr function to retrieve the user-visible string
associated with a folder symbol.

[p. 15-20]
Summary 15
This section summarizes the data structures, protos, functions, and methods used
by the Filing service.
Data Structures for Filing 15
Application Base View Slots 15
myAppBaseView :=
{_parent: {…},// root view
_proto: {// myAppBaseViewTemplate
 _proto: {…}, // protoApp,
// slots you supply in myAppBaseViewTemplate
appObjectUnfiled: "Unfiled Items",
appAll: "All Items",
appObjectFileThisOn: "File this item on",
storesFilter: NIL,
doCardRouting: 1,
GetTargetInfo: <function, 1 arg(s) #6000F951>,
labelsFilter: NIL,
appObjectFileThisIn: "File this item in",
appSymbol: |myApp:mySig|,
…},
// my filing button template, defined in app base view
myfilingButton: {_parent: <2> // myAppBaseView,
 _proto: protoFilingButton, …},
// my new folder tab template, defined in app base view
myNewFolderTab: {…}, // see summary on page 15-21
…}
Target Information Frame 15
// returned by the GetTargetInfo method
{target: item,// the item to file or route
targetView: view, // filing messages are sent to this view
targetStore: store, // store on which target resides
// this frame may also include your own slots
…}

[p. 15-21]
Filing Protos 15
protoFilingButton 15
myFilingButtonView :=
// do not override ViewClickScript; use ButtonClickScript instead
{ _parent:{ // MyAppBaseView
 _parent: {…}, // root view
 _proto: {…}, // myAppBaseViewTemplate
…},
_proto: {// myFilingButtonTemplate
 // set your own viewBounds in NTK view editor
 viewBounds: {left: 10, top: 250,
 right: 27, bottom: 263},
 _proto: {// protoFilingButton
 _proto: {…}, // protoPictureButton
// your ButtonClickScript must call inherited
ButtonClickScript:<function, 0 arg(s) …>,
// your Update must call inherited
 Update: <function, 0 arg(s) …>,
// your viewSetupFormScript must call inherited
 viewSetupFormScript:<function, 0 arg(s)…>
…},
 …},
…}
protoNewFolderTab 15
myNewFolderTabView := {
{_parent: myAppBaseView, // see summary on page 15-20
_proto: { protoNewFolderTab,
// your folder tab’s viewSetupFormScript must
// call this inherited method using conditional send
viewSetupFormScript: <function, 0 arg(s) …>,
…},
// do not alter this slot; set only the text slot
title: {_parent: <2> // myNewFolderTabView,
_proto: {viewClass: clTextView, …},
// string displayed at left of newFolderTab view
text: "My Text",
…},
}

[p. 15-22]
protoClockFolderTab 15
myClockFolderTabView := {
{_parent: myAppBaseView, // see page 15-20
_proto: { protoClockFolderTab,
// your folder tab’s viewSetupFormScript must
// call inherited:?viewSetupFormScript()
viewSetupFormScript: <function, 0 arg(s) …>, …},
// do not attempt to alter the time display text
…}
Filing Functions and Methods 15
view:GetTargetInfo(reason) // override for multiple targets
view:MoveTarget (target, destStore) // move target between stores
RegFolderChanged(callbackID,callBackFn)// register folder change callback
UnRegFolderChanged(callbackID) // unregister folder change callback
AddFolder(newFolderStr, appSymbol) // add local folder
RemoveFolder(folderSym, appSymbol) // remove local folder
GetFolderStr(folderSym) // get user-visible folder name from app sym
RemoveAppFolders(appSym) // remove specified app’s local folders
GetFolderList(appSymbol, localOnly) // list the app’s local folders
Application-Defined Filing Functions and Methods 15
// Optional. Specify filing target, target view, target store
GetTargetInfo(reason)
// Required. Respond to changes in filing filter or store filter
targetView:NewFilingFilter(newFilter)
// Required. File the item as specified
targetView:FileThis (target,labelsChanged, newLabels, storesChanged, newStore)

About the Find Service 16-1
