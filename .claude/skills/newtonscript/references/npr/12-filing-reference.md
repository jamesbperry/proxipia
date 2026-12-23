# Newton Programmer's Reference 2.0, Chapter 12: Filing Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 12-1]
This section describes data structures, system prototypes, functions, and
methods your application can use to support the Filing service.

Target Information Frame
The frame returned by the GetTargetInfo method. The root view supplies
a default version of this method that returns frames used by the Filing and
Routing services. The built-in applications override this method to return
their own target information frames. You can override this method to return
your own information frame as well. In addition to any slots that you supply,
the frame your override method returns must contain the slots described
here.

Slot descriptions
target               The data item that is the object of the operation in
                     progress; that is, the item to be filed, routed, or
                     otherwise manipulated. The default version of the
                     GetTargetInfo method retrieves this value from the
                     target slot in the view that receives this message,
                     using full proto and parent inheritance to find the slot.

[p. 12-2]
targetView               The view to which the Filing service sends messages; for
                         example, the view to which Filing sends the FileThis
                         message. For Routing, this is the view that contains the
                         target item. The default version of the GetTargetInfo
                         method retrieves this value from the targetView slot
                         in the view that receives this message, using full proto
                         and parent inheritance to find the slot.
targetStore              The store selected when the Filing slip is opened. This
                         value must be the store on which the target entry
                         resides or nil. For Routing, this slot identifies the store
                         on which the target entry resides. The default version of
                         the GetTargetInfo method returns nil for this value.

Filing Protos
This section describes system-supplied button and folder tab prototypes that
you can use to implement filing support.

protoFilingButton
Used to create the filing button that appears on your application’s status bar
or title bar, as shown in Figure 12-1. This proto is used in conjunction with
the protoNewFolderTab or protoClockFolderTab system prototype to
implement filing for an application.

Figure 12-1        Two examples of filing button views

[p. 12-3]
When the user taps the filing button, the system displays a Filing slip similar
to the one shown in Figure 12-2. The Filing slip contains radio buttons that
the user can tap to specify the filing category with which the target is to be
associated. When appropriate, this slip can also display buttons that specify
the store on which a soup entry is to reside when it is filed. This slip also
contains buttons that allow the user to create new filing categories and edit
or delete existing categories. When the user taps the File button in this slip,
the system sends the FileThis message to your application’s target view.

Figure 12-2        The Filing slip

[p. 12-4]
IMPORTANT
Do not override the ViewClickScript method that the
protoFilingButton proto supplies; this method is for
system use only. Your filing button view can supply
a ButtonClickScript method instead of a
ViewClickScript method. Your filing button
view’s ButtonClickScript method must call the
inherited ButtonClickScript method that the
protoFilingButton proto supplies. ▲
The protoFilingButton uses the protoPictureButton as its proto.
The protoPictureButton proto is based on a view of the
clPictureView class.

Slot descriptions
viewBounds            Set to the size and location where you want the filing
                      button to appear. If your application provides a status
                      bar or title bar, it is recommended that you put the filing
                      button on one or both of these bars.
viewJustify           Optional. The default setting is vjCenterH +
                      vjCenterV + vjSiblingLeftH.
viewFormat            Optional. The default setting is vfFillWhite +
                      vfFrameBlack + vfPen(2) + vfRound(4).
The Filing slip provides default versions of the ViewSetupFormScript,
ButtonClickScript, and Update methods. If you provide your own
version of one of these methods, be sure that it calls the inherited method;
otherwise, the Filing slip may not work correctly. To call the inherited
method only when it is defined, use the conditional message-send operator
(:?), as shown in the following code fragment:

inherited:?ViewSetupFormScript()

protoNewFolderTab
The protoNewFolderTab proto provides a folder tab view that displays an
optional text string, as shown in Figure 12-3. This proto is used with the
protoFilingButton proto to support the Filing service.

[p. 12-5]
The folder tab view is positioned at the top of your application’s base view.
You can supply an optional text string that is displayed at the left of the
folder tab; when the user taps this text, the folder tab view sends the
TitleClickScript message to the target view.

Figure 12-3        A protoNewFolderTab view with optional title text

When the user taps the folder tab, it displays a picker that includes all
currently available filing categories (folders) as well as the “Unfiled” and
“All Items” categories. Optionally, this picker may include items allowing the
user to specify the store on which displayed items must reside. A check mark
appears next to the currently selected filing category and store in this picker,
as shown in Figure 12-4.

[p. 12-6]
Figure 12-4        The picker displayed by a protoNewFolderTab view

The user can tap an item in the list to display a different filing category or
store. When the user chooses a filing category or store from the picker, the
system sends the NewFilingFilter message to your application, collapses
the picker, and updates the folder tab text to display the currently selected
filing category.
To include title text in a protoNewFolderTab view, create a child view that
is declared to the folder tab view and include in the child view a title slot
containing the string that is the optional text.

▲ WA R N I N G
Do not create a title slot in your folder tab view. Optional
title text must reside in the text slot of the title child
view provided by the protoNewFolderTab view. ▲
The protoNewFolderTab proto provides the following slots of interest to
developers:

Slot descriptions
viewBounds              Optional. The default view bounds supplied by this
                        proto position it at the top of its parent. Do not set this
                        slot unless you need to change the normal positioning
                        of the protoNewFolderTab view.

[p. 12-7]
title                 Optional. Do not create this slot yourself; it holds the
                      child view that images an optional text string at the left
                      side of the protoNewFolderTab view.This view
                      contains a text slot that holds your optional title text
                      string. This view is declared to the folder tab view.
                      text           Optional. The string that is your folder tab
                                     view’s optional title text.

TitleClickScript
myFolderTabView:TitleClickScript
Optional application-defined method that is invoked when the user taps the
title text at the left of the folder tab. The default version of this method does
nothing.
myFolderTabView       A view based on the protoNewFolderTab or
                      protoClockFolderTab system prototype.

ViewDrawScript
myFolderTabView:ViewDrawScript
For internal use. If you provide your own version of this method, make sure
it calls the inherited version; otherwise the folder tab view may not work as
expected.
myFolderTabView       A view based on the protoNewFolderTab or
                      protoClockFolderTab system prototype.

protoClockFolderTab
The protoClockFolderTab proto provides a folder tab view that displays
the current time, as shown in Figure 12-5. This illustration also depicts the
built-in Clock application that is opened by this proto’s default
TitleClickScript method. This proto is used with the
protoFilingButton proto to support the Filing service.

[p. 12-8]
Figure 12-5        The protoClockFolderTab view

The folder tab view is positioned at the top of your application’s base view.
When the user taps the time displayed at the left of the folder tab, the folder
tab view sends the TitleClickScript message to the target view. The
default version of this method opens the built-in Clock application. You can

[p. 12-9]
override the TitleClickScript method to take other action in response to
this event. Do not attempt to replace the display of the current time in this
view; to provide your own text here, use a protoNewFolderTab view
(page 12-4) instead of a protoClockFolderTab view.
When the user taps the folder tab, it displays a picker that includes all
currently-available filing categories (folders) as well as the “Unfiled” and
“All Items” categories. Optionally, this picker may include items allowing the
user to specify the store on which displayed items must reside. A check mark
appears next to the currently selected filing category and store in this picker,
as shown in Figure 12-6.

Figure 12-6        Selecting a filing category and store in a protoClockFolderTab
                   view

The user can tap an item in the list to display a different filing category or
store. When the user chooses a filing category or store from the picker, the
system sends the NewFilingFilter message to your application, collapses
the picker, and updates the folder tab text to display the currently selected
filing category.

▲ WA R N I N G
Do not attempt to replace the title text that displays the
current time in protoClockFolderTab views. ▲

[p. 12-10]
The protoNewFolderTab proto provides the following slots of interest to
developers:

Slot descriptions
viewBounds            Optional. The default view bounds supplied by this
                      proto position it at the top of its parent. Do not set this
                      slot unless you need to change the normal positioning
                      of the protoNewFolderTab view.
title                 Optional. Do not create this slot yourself. The child view
                      that images an optional text string to the left of the
                      folder tab child view. This view contains a text slot
                      that holds your optional title text string.
                      text           Optional. The string that is your folder tab
                                     view’s optional title text.

TitleClickScript
myFolderTabView:TitleClickScript
Optional application-defined method invoked when the user taps the time
displayed at the left of the folder tab. The default version of this method
opens the built-in Clock application.
myFolderTabView       A view based on the protoNewFolderTab or
                      protoClockFolderTab system prototype.

ViewDrawScript
myFolderTabView:ViewDrawScript
For internal use. If you provide your own version of this method, make sure
it calls the inherited version; otherwise the folder tab view may not work as
expected.
myFolderTabView       A view based on the protoNewFolderTab or
                      protoClockFolderTab system prototype.

[p. 12-11]
System-Supplied Filing Methods
This section describes the functions and methods you can use to provide
Filing features.

GetTargetInfo
view:GetTargetInfo(reason)
Returns a target information frame required by system services such as
Filing and Routing. The frame this method returns specifies the item that is
the object of the action (such as the item to file or route), the view to which
the system service sends messages (usually your application’s base view) or
which contains the target item and, when necessary, the store on which the
target item resides.
The default version of this method is provided by the root view; the built-in
applications override this method. You can override this method to provide
additional information in your target info frame or to define additional
values for the reason parameter. If you override this method, your override
method must call the inherited version of the GetTargetInfo method.
reason                A symbol specifying the operation for which the target
                      information is required. The default method recognizes
                      the symbols 'filing and 'routing as valid values
                      for this parameter. This parameter is useful if you
                      override this method. It is provided as a hook for you to
                      implement special behavior depending on its value.
For descriptions of the slots in the target information frame that this method
returns, see the section “Target Information Frame” beginning on page 12-1.
When using this method for routing, it must return only a single target item.
If multiple items are selected for routing, you need to create a single object
that encapsulates them. You can use the function CreateTargetCursor
(page 18-24) to create a multiple-item target object that can be stored in a
soup. (Normal soup cursors can’t be stored in a soup.)

[p. 12-12]
MoveTarget
targetView:MoveTarget(target, destStore)
Moves or copies the specified target to the specified store. If the target is an
entry in a read-only soup, its data is copied rather than moved to the
destination soup; that is, the original entry is not deleted from the source
soup.
The default version of this method moves a soup entry to the same-named
soup on the specified store; it is used by the system-supplied filing service.
You can override this method to move data other than soup entries. Your
override method should call the default method supplied by the root view to
move soup entries.
target                The target data to be moved. If this argument is not a
                      soup entry, the default MoveTarget method does
                      nothing; thus, your override method can call the default
                      MoveTarget method to handle soup entries.
destStore             The store to which this method moves the target data,
                      expressed as an index into the stores array; for example,
                      GetStores()[0]; // the internal store

RegFolderChanged
RegFolderChanged(callbackID,callBackFn)
Registers a callback function to execute when the user adds, removes, or
edits a folder. The return value of this method is unspecified; do not rely on it.
callbackID            Unique symbol identifying the callBackFn function to
                      the folder change mechanism. Because this symbol must
                      be unique among all symbols registered with the folder
                      change registry, your application’s appSymbol or some
                      variation on it is normally used as this parameter’s
                      value.
callBackFn            A function object that is executed when a folder
                      changes. The function must be of the form
                      func(oldFolder,newFolder);

[p. 12-13]
Its parameters are
                      oldFolder     A string that is the name of the folder that
                                    changed.
                      newFolder     A string that is the new name of the folder
                                    specified by the oldFolder parameter. The
                                    value of this parameter is nil if the
                                    oldFolder folder was deleted.
                      The value returned by the callBackFn function is ignored.

UnRegFolderChanged
UnRegFolderChanged(callbackID)
Unregisters the specified callback function from the folder change
notification mechanism. The value returned by this function is unspecified.
callbackID            A unique symbol identifying the closure to be
                      unregistered. This symbol was passed to the
                      RegFolderChanged function to register this callback
                      function with the folder change notification mechanism.
                      Normally, the value of this parameter is the application
                      symbol or some variation on it.

AddFolder
AddFolder(newFolderStr, appSymbol)
Creates a local folder having the specified name for the specified application,
transmits a folder change notification, and returns the tag that represents the
new folder. If a folder having the specified name already exists, this function
returns that folder’s tag without creating a new folder.
This function returns nil without creating a new folder when the addition
of another folder would exceed the number of unique folders allowed by the
system. Version 2.0 of the Newton operating system allows twelve global
folders system-wide and twelve local folders per application. Only the user
can create global folders; however, applications can use the AddFolder
function to create local folders.

[p. 12-14]
Note that the symbol this function returns may differ from the one that the
Intern global function would create from the newFolderStr string. In
particular, note that the AddFolder function accepts non-ASCII string
values, while the Intern function does not.
newFolderStr          String displayed to the user as the name of the new
                      folder.
appSymbol             Symbol of the application to which the new folder is
                      local.

RemoveFolder
RemoveFolder(folderSym, appSymbol)
Removes the specified folder from the specified application’s list of local
folders. Items formerly filed in the removed folder are marked as unfiled.
Such items may be viewed by selecting “All Items” or “Unfiled Items” from
the folder list displayed by a protoNewFolderTab or
protoClockFolderTab view.
The return value of this function is unspecified; do not rely on it.
folderSym             Symbol identifying the folder to delete
appSymbol             Symbol of the application to which the removed folder
                      is local.

GetFolderStr
GetFolderStr(folderSym)
Returns the user-visible string associated with the specified symbol. Returns
nil when passed a symbol not associated with a folder or a symbol that is
not found. Returns the string "Unfiled" when passed nil as its argument.
folderSym             The symbol for which this function returns a folder
                      name string.

[p. 12-15]
RemoveAppFolders
RemoveAppFolders(appSym)
Removes all folders local to the specified application. Any folder used by an
application other than the specified application is untouched. Items filed in
the removed folders are subsequently considered unfiled; however, no
change notification message is broadcast because the change presumably
affects only the caller of this function. Unless your application uses global
folders only, you normally call this function from your application’s
DeletionScript method. (The DeletionScript method is invoked
when the application package is scrubbed from the Extras Drawer; for more
information, see the description of this method in Chapter 2, “Getting
Started,”in Newton Programmer’s Guide.)

GetFolderList
GetFolderList(appSymbol, localOnly)
Returns an array of symbols representing the folders available for use by the
specified application; the symbols are ordered according to an alphabetic sort
of the user-visible folder strings associated with them. The localOnly
parameter can be used to specify whether this function includes global
folders in its result.
appSymbol             Symbol identifying the application for which this
                      function returns local folders.
localOnly             Set to true to specify that this function not return the
                      symbols of global folders.

RenameFolder
RenameFolder(folderSym,newFolderStr)
Generates a new folder symbol from the specified string, associates this
string with the specified folder, and notifies applications of the change.
Returns the new folder symbol if successful; otherwise, returns the value
nil.
folderSym             Symbol identifying the folder to rename.

[p. 12-16]
newFolderStr          String specifying the folder’s new user-visible name.

Application-Defined Filing Methods
You must provide these methods to support the Filing service.

FileThis
targetView:FileThis(target, labelsChanged, newLabels, storesChanged,
newStore)
This developer-defined method must do everything required to file the
current data item. This message is sent to the view specified by the
GetTargetInfo method when an item is filed or moved to another store by
the Filing service.
target                The item(s) to be filed, as specified by your application’s
                      GetTargetInfo method.
labelsChanged         This value is non-nil when the target’s filing category
                      has changed. When the value of this parameter is nil,
                      the value of the newLabels parameter is undefined.
newLabels             When the value of the labelsChanged parameter is
                      non-nil, this argument is the symbol that is the new
                      value of the target’s labels slot. When the value of the
                      labelsChanged parameter is nil, the value of the
                      newLabels parameter is undefined.
storesChanged         This value is non-nil when the store specified for filing
                      the target has changed. When the value of this
                      parameter is nil, the value of the newStore parameter is
                      undefined.
newStore              The new store only when the value of the storesChanged
                      parameter is non-nil; otherwise, this value is
                      undefined.

[p. 12-17]
IMPORTANT
If you support FileThis you are responsible for
performing all tasks necessary to file the entry. That is, you
must change the value of its labels slot and move the entry
to the new store as necessary. The Filing service does not
handle these changes for you. ▲

NewFilingFilter
targetView:NewFilingFilter(newFilterPath)
The system sends the NewFilingFilter message to the target view when
the user picks a new category of items in a folder tab. This
developer-supplied method must perform any actions necessary to display
items in the filing category specified by the labelsFilter and
storesFilter slots. Typically, this method queries the application’s soups
for items in the new filing category and then redraws views affected by the
change in the filing filter.
The value of the newFilterPath parameter specifies which of the
storesFilter or labelsFilter slots changed, but does not provide the
new value of the specified slot. Your implementation of this method must
test the value of the appropriate slot for use in the construction of a query
spec.
This method replaces the FilterChanged method. If the
NewFilingFilter method is defined, the FilterChanged message is not
sent at all. If the NewFilingFilter method is not defined, the
FilterChanged message is sent to the target view. The system uses proto
and parent inheritance to find your implementation of the
NewFilingFilter method.
newFilterPath         The filter path that changed, as specified by either
                      the'storesChanged or 'labelsChanged symbol.
