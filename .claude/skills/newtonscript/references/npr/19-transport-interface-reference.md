# Newton Programmer's Reference 2.0, Chapter 19: Transport Interface Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 19-1]
This chapter describes the protos and routines provided by the Transport
        interface.

Constants
        This section describes constants.

        Icon Constants
        The magic pointer constants listed here reference icons that can be used for
        the icon slot in a routeScripts frame or the groupIcon slot of a
        transport.

        ROM_RouteMailIcon             // bitmap for mail group icon
        ROM_RoutePrintIcon            // bitmap for print group icon
        ROM_RouteFaxIcon              // bitmap for fax group icon

[p. 19-2]
ROM_RouteBeamIcon    // bitmap for beam group icon
         ROM_RouteReply       // bitmap for reply action icon
         ROM_RouteForward     // bitmap for forward action icon
         ROM_RouteAddSender // bitmap for add sender to Names icon
         ROM_RoutePasteText // bitmap for copy text to Notes icon

Protos
         This section describes transport-related protos.

         protoTransport
         This is the basic transport object.

         Slot descriptions
         appSymbol              Required. A symbol that identifies this transport in In/
                                Out Box soup items and to the system. The symbol must
                                be unique, so it is recommended that you append your
                                registered developer signature.
         title                  Required. A string that is the name that identifies this
                                transport to the user.
         dataTypes              Optional. An array of symbols representing routing
                                types supported by this transport. The currently defined
                                types in the system include 'view, 'frame, 'text,
                                and 'binary. Other types may be defined, but only
                                those applications aware of them can use them. If you
                                do create a custom data type, be sure to append your
                                developer signature to make it unique. You can omit
                                this slot if your transport will not appear in the Action
                                picker.
         actionTitle            Optional. A string that is the name of the routing action
                                to take place. If you don’t provide this slot, the default is
                                “Send.” This string is displayed in the routing slip next

[p. 19-3]
to the stamp in the upper-right corner, and is used for
               the text on the Send button.
icon           Optional. The bitmap frame for an icon used for this
               transport (in the Action picker and In/Out Box), as
               returned by the NTK picture slot editor or the
               GetPictAsBits function. If this slot is not specified,
               the default icon is the one used for the Mail action. If
               your transport is a member of a group, the groupIcon
               slot specifies the icon to use in the Action picker, and the
               icon slots specifies the icon to use in the routing slip.
group          Optional. A symbol specifying which group the
               transport belongs to, if it belongs to one. The following
               group symbols are defined internally: 'mail, 'print,
               'fax, and 'beam.
groupTitle     Optional. A string that is the name to be displayed for
               this transport when it is shown in a transport group
               picker in the routing slip. The strings corresponding to
               the built-in transport groups include: “Mail,” “Print,”
               “Fax,” and “Beam”.
groupIcon      Optional. The bitmap frame for an icon used for this
               transport group (in the Action picker and In/Out Box),
               as returned by the NTK picture slot editor or the
               GetPictAsBits function. All transports in the same
               group should specify the same icon. If you specify this
               slot, you can include a unique icon for your transport in
               the icon slot. The following magic pointer constants
               reference built-in bitmaps to use with the built-in
               transport groups: ROM_RouteMailIcon,
               ROM_RoutePrintIcon, ROM_RouteFaxIcon,
               ROM_RouteBeamIcon.
routingSlip    Optional. Used for transports that send data. A template
               for the routing slip. See “Providing a Routing Slip
               Template” (page 22-26) in Newton Programmer’s Guide. If
               you don’t specify this slot, the default is
               protoFullRouteSlip.
transportInfoForm
               Optional. A template for the routing information view

[p. 19-4]
displayed in the In/Out Box. This template is created
                       using protoTransportHeader. If you don’t include
                       this slot, you get the default template that shows the
                       item title, transport, and item size. See “Providing a
                       Routing Slip Template” (page 22-26) in Newton
                       Programmer’s Guide.
preferencesForm
                       Optional. A template to use for creating a preferences
                       view for this transport. This template should be based
                       on protoTransportPrefs. Transport preferences are
                       accessed from the Info button in the In/Out Box. If you
                       don’t specify this slot, the default is
                       protoTransportPrefs. See “Providing a Preferences
                       Template” (page 22-33) in Newton Programmer’s Guide.
statusTemplate Optional. A template for the status dialog, based on
               protoStatusTemplate. Use the method
               SetStatusDialog to manipulate the contents of the
               status dialog.
statusDialog           A reference to the status dialog view (an instantiated
                       statusTemplate). When the view is not open, this
                       slot is nil.
modalStatus            Optional, a Boolean. True means that you want modal
                       status dialogs that don’t include a close box. The default
                       is nil, meaning that status dialogs are non-modal and
                       do include a close box.
dialogStatusMsgs
               Optional. A frame containing the status to status-string
               mappings. Your transport can override this if it wants
               different status to status-string mappings. You must
               keep these same slots, but you can change the strings.
               This is the default frame:
               {Idle: "",
               Connecting: "Connecting…",
               Sending: "Sending…",
               Receiving: "Receiving…",

[p. 19-5]
Confirming: "Confirming…",
                       Disconnecting: "Disconnecting…",
                       Canceling: "Canceling…",
                       Listening: "Listening…",}
itemStateMsgs          Optional. A frame containing the item status to
                       progress-string mappings. Your transport can override
                       this if you want a different set of strings. (You may also
                       add items to this frame, but do not remove any or
                       change the existing slot names.) This is the default
                       frame:
                       {Received: "New",
                       Read: "Read",
                       Ready: "Ready",
                       Sent: "Sent",
                       InLog: "Logged",
                       OutLog: "Logged",
                       Pending: "Pending",
                       Remote: "Remote",
                       Error: "Error"}
status                 A symbol that identifies the current state of the
                       transport. Do not set this slot, only read it. The possible
                       values correspond to the slot names in the
                       dialogStatusMsgs frame.
addressingClass
               A symbol specifying the class of the address
               information in the toRef and fromRef slots of an item.
               A name reference data definition for this class must be
               registered in the system. The default is
               '|nameRef.email|. The In/Out Box uses this to
               display the to/from address information. For more
               information, see “Setting the Address Class” (page 22-6)
               in Newton Programmer’s Guide.
addressSymbols An array of symbols identifying e-mail classes that do
               not need to be translated for use by this transport. For

[p. 19-6]
more information on how this slot is used, see the
               NormalizeAddress method (page 19-29).
allowBodyCursors
               A Boolean value that indicates if the transport can
               handle a multiple-item target object in the body slot of
               an item in a send request. If the transport can parse and
               handle a multiple-item target object, set this slot to
               true. If this slot is set to nil, the In/Out Box never
               sends the transport a multiple-item target object in the
               body slot; it always parses the object ahead of time and
               sends the transport multiple send requests—one for
               each item. For more information about storing
               multiple-item target objects, see “Storing Multiple
               Items” (page 21-14) in Newton Programmer’s Guide.
ownerApp       The application that is managing the transport. This slot
               is set by the system, and typically refers to the In/Out
               Box.

                       Note
                       In Newton OS version 2.0, the ownerApp slot must be
                       set up by using the NTK platform file function
                       kSetupOwnerAppFunc in the transport
                       InstallScript method. ◆
defaultConfiguration
               A frame holding values representing the initial user
               preferences for the transport. The default value of this
               slot is the frame described in Table 19-1. To override this
               frame, you must construct an identical one with
               different values, though you can add your own
               additional slots also. You can’t use a _proto slot in the
               default frame since this slot is stored in a soup and
               _proto slots aren’t stored in soup entries. Note that the
               transport preferences view based on
               protoTransportPrefs interacts with this frame
               when the user changes preferences.
                       IMPORTANT
                       Never set the defaultConfiguration slot to nil. ▲

[p. 19-7]
Table 19-1      Preferences slots

Slot                   Description
autoStatus             A Boolean. True means that you want the protoTransport to
                       open and close the status slip based on the transport’s status. Nil
                       means that the status slip stays hidden. This slot corresponds to the
                       “Show status dialogs” preferences check box. The default setting is
                       true.
outboxLogging          One of the values 'save, 'log, or nil. This value determines
                       what’s done with an entry after the send completes successfully. The
                       value 'save means the item is saved in the Out Box; 'log means the
                       item is deleted from the Out Box and a log entry is made; and nil
                       means the item is deleted from the Out Box. The default is nil. See
                       ItemCompleted (page 19-23).
inboxFiling            A symbol indicating the In Box folder in which to file an item when it
                       is received. Specify a symbol representing a folder name, or nil to
                       file incoming items in the Untitled folder, or the symbol 'same to
                       leave the item where it is (this is essentially the same effect as nil).
                       Note that filing doesn’t occur until after the In/Out Box is closed. The
                       default is the symbol 'same.
outboxFiling           A symbol indicating the Out Box folder in which to file an item after
                       it is sent. Specify a symbol representing a folder name, or nil to file
                       sent items in the Untitled folder, or the symbol 'same to leave the
                       item where it is. Note that filing doesn’t occur until after the In/Out
                       Box is closed. The default is the symbol 'same.
noworlater             A symbol indicating what action the Send button in the routing slip
                       should take when the user taps it. Specify the symbol 'now to force
                       the button always to send items immediately (corresponds to the
                       “Send now” preferences choice). Specify the symbol 'later to force
                       the button always to send items later (corresponds to the “Send later”
                       preferences choice). Specify nil to force the button to display a
                       picker allowing the user to choose now or later each time
                       (corresponds to the “Specify when” preferences choice). The default
                       is nil.

[p. 19-8]
Note that the translate slot of protoTransport is used internally and is
reserved.
The methods that are of interest in protoTransport are described in the
following subsections, in alphabetical order.

AppClosed
transport:AppClosed(senderSym)
Notifies the transport that an application has closed. The transport owner
application sends this message to all transports when it closes.
senderSym              A symbol identifying the application that closed. The
                       sender application is usually the transport owner (In/
                       Out Box).
You should respond to this message only if the senderSym parameter
identifies the owner of your transport. Use code like the following to check
this:

If transport.ownerApp <> GetRoot().(senderSym) then
   return;

Note
In Newton OS version 2.0, the ownerApp slot must first be
set up by using the NTK platform file function
kSetupOwnerAppFunc in the transport InstallScript
method. ◆
The AppClosed method is not defined by default in protoTransport
since it’s transport-specific. If you want to respond to the AppClosed
message, you must define this method in your transport.
For more information about using the AppClosed method, see “Application
Messages” (page 22-19) in Newton Programmer’s Guide.

[p. 19-9]
AppInFront
transport:AppInFront(inFront, senderSym)
Notifies the transport that an application is or is not the frontmost
application. The transport owner sends this message to all transports when it
becomes frontmost or is no longer frontmost (but not when it is opened or
closed). You must use AppOpened and AppClosed to catch when the
transport owner opens and closes.
inFront                A Boolean. This value is set to true if the application is
                       now the frontmost application, or to nil if the
                       application is no longer frontmost.
senderSym              A symbol identifying the application whose frontmost
                       status has changed. The sender application is usually
                       the transport owner (In/Out Box).
You should respond to this message only if the senderSym parameter
identifies the owner of your transport. Use code like the following to check
this:

If transport.ownerApp <> GetRoot().(senderSym) then
   return;

Note
In Newton OS version 2.0, the ownerApp slot must first be
set up by using the NTK platform file function
kSetupOwnerAppFunc in the transport InstallScript
method. ◆
The AppInFront method is not defined by default in protoTransport
since there is no default action—it’s transport-specific. If you want to
respond to the AppInFront message, you must define this method in your
transport.
For more information about using the AppInFront method, see
“Application Messages” (page 22-19) in Newton Programmer’s Guide.

[p. 19-10]
AppOpened
transport:AppOpened(senderSym)
Notifies the transport that an application has opened and is interested in
data from the transport. The transport owner application sends this message
to all transports when it opens.
senderSym              A symbol identifying the application that opened. The
                       sender application is usually the transport owner (In/
                       Out Box).
You should respond to this message only if the senderSym parameter
identifies the owner of your transport. Use code like the following to check
this:

If transport.ownerApp <> GetRoot().(senderSym) then
   return;

Note
In Newton OS version 2.0, the ownerApp slot must first be
set up by using the NTK platform file function
kSetupOwnerAppFunc in the transport InstallScript
method. ◆
The AppOpened method is not defined by default in protoTransport
since it’s transport-specific. If you want to respond to the AppOpened
message, you must define this method in your transport.
For more information about using the AppOpened method, see “Application
Messages” (page 22-19) in Newton Programmer’s Guide.

CancelRequest
transport:CancelRequest(why)
Requests the transport to cancel the current send or receive operation. This
method must be defined by all transports.

[p. 19-11]
why                    A symbol identifying the reason why the transport
                       should cancel the current operation. The following
                       symbols are defined:
                       'powerOff The Newton is powering off.
                       'emergencyPowerOn
                                 The Newton just turned on after shutting
                                 down unexpectedly. That is, the transport
                                 was not idle but the power was lost and
                                 the shutdown was not handled cleanly.
                       'userCancel
                                 The user canceled the operation, usually
                                 by means of the Stop button in the status
                                 slip.
When it receives this message, the transport should terminate the
communication operation as soon as possible.
This method should return a non-nil value if it is OK to turn off power
immediately after the method returns, or nil if it is not. In the latter case, the
system waits until your transport returns to the idle state before turning off.
For more information about using the CancelRequest method, see
“Canceling an Operation” (page 22-13) in Newton Programmer’s Guide.

CanPutAway
transport:CanPutAway(item)
Allows your transport to add a put away option for the item. This message is
sent to your transport when the user has selected an In/Out Box item and
then taps the Tag button in the In/Out Box (the button that looks like a tag).
You don’t need to implement this method.
item                   An item frame containing the item the user requested be
                       put away from the In/Out Box.
It there are no predefined put away options for the item (no applications
have registered to handle that data class), and you do not add an option
using CanPutAway, the Put Away choice is not included in the In/Out Box
Tag picker. If there is one option, the Put Away choice appears and, if

[p. 19-12]
selected, the single option appears in the Put Away slip. If there are multiple
options, a Put Away picker is displayed in the Put Away slip.
If you want to do nothing with the item, or do not know how to put it away,
you can return nil from CanPutAway. In this case, the method adds no
options.
For an application not previously registered to handle data of the item’s
class, to put the item away, return the appSymbol of that application from
this method. This adds the application as a put away option for the user to
choose.
For the item to be put away by a particular application (or even by your
transport), and to display a different name to the user in the Put Away
picker, return a frame that looks like this:

{appName: string, // app name shown to user
appSymbol: symbol} // appSymbol of app to put away item to

The latter option lets your transport put the item away to itself and do some
special handling (it must define the PutAwayScript method), while telling
the user that the item is being put away to a different application. For
example, a transport might want to convert the item to another data type
and then internally call the PutAwayScript method of another application.
In any case, the CanPutAway method simply adds another put away
alternative to those already available to the user for the item.

CheckOutbox
transport:CheckOutbox()
Causes the In/Out Box to send your transport a SendRequest for all
queued items waiting to be sent. The SendRequest message includes a
request argument, in which the cause slot is set to 'user.
The return value of this method is unspecified. Do not rely on it.
Do not override this method.

[p. 19-13]
Note that if there are no items to send, the system displays a slip explaining
that to the user. You can use the function QuietSendAll (page 19-50) to do
the same thing but avoid the user alert if there is nothing to send.

CloseStatusDialog
transport:CloseStatusDialog(fromUser)
Closes the status slip.
fromUser               A Boolean that should be set to true if the close is a
                       result of the user tapping the status slip close box. When
                       you call this method, you should always set this
                       parameter to nil.
Do not override this method.
If you close the status slip programmatically (fromUser is nil), the next call
to SetStatusDialog with a status other than 'idle reopens the status
slip. If the user closes the status slip, it remains closed for the remainder of
the current communication transaction.

ConnectionDetect
transport:ConnectionDetect()
Lets the transport control the operation of the Send button in the routing slip.
This message is sent to a transport when the routing slip is displayed.
In most transports, the Send button contains a picker with the choices
“Now” and “Later.” From this picker, the user can choose whether to send
the item immediately or queue it in the In/Out Box to send later. The default
transport preferences interface also allows the user to set a preference for the
Send button. The user can make this button always send now, later, or
display a picker for choosing between now or later.
To force the Send button to send now or later, you can implement the
ConnectionDetect method. Return the symbol 'now or 'later to
specify when the item should be sent (no picker is displayed). You can also
return nil, which causes the “Now/Later” picker to be displayed.

[p. 19-14]
The default version of this method implemented in protoTransport
returns the value stored in the nowOrLater slot (page 19-7) from the
transport configuration frame, obeying the user preference setting. You can
override this method to force a different behavior.

GetConfig
transport:GetConfig(prefName)
Returns a value from the transport preferences.
prefName               A symbol identifying a transport preferences item.

GetDefaultOwnerStore
transport:GetDefaultOwnerStore()
Returns the default store for the transport owner application (the In/Out
Box). If your transport creates virtual binary objects, you must use this
method to determine the store on which to create a virtual binary object.

GetFolderName
transport:GetFolderName(item)
Returns the name of the folder where an item should be filed. This message
is sent to a transport by the In/Out Box when an item’s status changes such
that it can be filed. This occurs after an item is sent or put away.
item                   A frame that is the item to file.
This function returns a string or a symbol indicating the folder in which to
file the item. The folder returned is based on the user preferences set for the
In/Out Box. The default is the current folder (the symbol 'same).
Note that the item is not actually filed until after the In/Out Box closes. The
item appears filed in its new location the next time the In/Out Box opens.
You probably won’t need to override this method.

[p. 19-15]
GetFromText
transport:GetFromText(item)
Returns a string representing the sender of the item.
Define this method to override the default method of obtaining a string that
represents the sender of the item, for display in the In Box item header.
item                   A frame that is the item from which the system needs to
                       obtain sender information.
When the system is constructing the header information for an item in the In
Box, it sends your transport this message to let you provide a string for the
sender. You should return a string representing the sender’s name, address,
and/or other information.
If you don’t define this method, or it returns nil, the system obtains the
sender information from the fromRef slot of the item, using the
GetRoutingTitle method of the name reference data definition.
This method is called by GetItemInfo.
Supply this method only if the default behavior doesn’t suit your needs.

GetItemInfo
transport:GetItemInfo(item, length, fontInfo)
Returns a string that is used as the second line of information when the item
header is displayed.
item                   A frame that is the item for which you want to retrieve
                       an informational string.
length                 An integer specifying the maximum length, in pixels, of
                       the string that is returned.
fontInfo               A font specification, used to determine how many
                       characters of the string will fit in the specified length, so
                       it can be truncated appropriately.
This methods builds a string containing the name of the sender or recipient
concatenated with the date and time the item was sent or received. It calls

[p. 19-16]
GetItemTime and GetToText (for Out Box items) or GetFromText (for In
Box items) to let your transport customize the sender or recipient
information.
Internally, GetItemInfo calls StyledStrTruncate to truncate the string
returned by these methods.

GetItemStateString
transport:GetItemStateString(item)
Returns a status string based on the state of the specified item.
item                   A frame that is the item for which you want to retrieve a
                       status string.
This method first checks if the item has an error, then it checks if the item is a
remote item, and finally it checks the item.state slot. It fetches the
appropriate string from the itemStateMsgs frame, which is
itemStateMsgs.error if the item has an error,
itemStateMsgs.remote, if the item is remote, and otherwise is based on
the value of the item.state slot.

GetItemTime
transport:GetItemTime(item)
Returns a string containing time and date information for the item.
Define this method to override the default method of obtaining a string that
represents the time and date stamp of the item, for display in the item header
in the In/Out Box.
item                   A frame that is the item from which the system needs to
                       obtain time and date information.
If you decide to override this method, you should return a string containing
time and date information for the item.
The default method extracts the time and date from the timeStamp slot in
the item frame. Supply this method only if the default behavior doesn’t suit
your needs.

[p. 19-17]
This method is called by GetItemInfo.

GetItemTitle
transport:GetItemTitle(item)
Returns a string that is the title of the item. This method gets the string by
calling the StringExtract method of the item data definition, if one exists,
or from the title slot in the item. The In/Out Box also calls this method to
get a title for the overview and the item view.
item                   A frame that is the item for which you want to retrieve a
                       title string.

GetNameText
transport:GetNameText(nameRef, length, fontInfo)
Returns a string representation of the names contained in one or more name
references.
nameRef                A name reference or an array of name references.
length                 An integer specifying the maximum length, in pixels, of
                       the string that is returned.
fontInfo               A font specification, used to determine how many
                       characters of the string will fit in the specified length, so
                       it can be truncated appropriately.
This method returns a string containing the name or names extracted from
the name reference, as you would normally see them displayed in the
routing slip. If you specify an array for nameRef, the returned string contains
the names concatenated, with commas between each name. The string is
truncated as specified by the length and fontInfo parameters.

GetStatusString
transport:GetStatusString()
Returns the status string based on the current status. This method fetches the
string from the dialogStatusMsgs frame.

[p. 19-18]
GetTitleInfoShape
transport:GetTitleInfoShape(item, bounds)
Returns a shape that fills the area of the item header to the right of the
transport icon. This shape contains a title that identifies the item, the item’s
status, information about the sender or recipient, and a time stamp.
item                   A frame that is the In/Out Box item.
bounds                 A bounds frame describing the area of the item header
                       that the shapes must fit into.
The exact area of the shape is shown shaded here:

The item header appears in both the In/Out Box overview and the
individual item view. The GetTitleInfoShape method calls
GetItemTitle and GetItemInfo to generate text shapes for the two lines
of the default item header. It also calls GetItemStateString to obtain the
item status string, which is placed at the far right of the view.
If you want to change the contents of the header, it’s recommended that you
use the methods GetItemTitle, GetItemInfo, and
GetItemStateString. You can override GetTitleInfoShape to do
something different, such as add special graphics to the header, but this will
change the user interface in a nonstandard way.
If you override GetTitleInfoShape, it’s not recommended that you
return a shape that looks radically different from the existing design of the
item header. Your header should conform as closely as possible to the
existing item header to keep the user experience similar.

[p. 19-19]
GetToText
transport:GetToText(item)
Returns a string representing the recipient’s name, address, and/or other
information.
Define this method to override the default method of obtaining a string that
represents the recipient of the item, for display in the Out Box item header.
item                   A frame that is the item from which the system needs to
                       obtain recipient information.
When the system is constructing the header information for an item in the
Out Box, it sends your transport this message to let you supply a string for
the recipient. You should return a string representing the recipient’s name,
address, and/or other information.
If you don’t define this method, or it returns nil, the system obtains the
recipient information from the toRef slot of the item, using the
GetRoutingTitle method of the name reference data definition.
This method is called by GetItemInfo.
Provide this method only if the default behavior doesn’t suit your needs.

GetTransportScripts
transport:GetTransportScripts(target)
Lets your transport add items to the In/Out Box Tag picker.
This message is sent to your transport when the user selects an In/Out Box
item and taps the Tag button in the In/Out Box (the button that looks like a
tag). You don’t need to implement this method.
target                 The In/Out box entry that is selected. Note that this
                       could consist of a multiple-item target object, if multiple
                       items were selected from the In/Out Box overview.
You can use the global function GetTargetCursor (page 18-25) to return a
cursor to target in case it is a multiple-item target object.

[p. 19-20]
The GetTransportScripts method must return an array of frames that
describe new items to add to the In/Out Box Tag picker. The array is exactly
the same as the routeScripts array (page 18-6) that adds items to the
Action picker in an application. Each frame in the array should include these
slots:
title                  A string that is the name of the action you want to add.
icon                   A bitmap that is the icon that appears next to the name
                       in the picker.
routeScript            A function that is called if this action is selected by the
                       user. It is passed two parameters, the target item (the In/
                       Out Box entry) and the target view (the view displaying
                       that entry), respectively. Again, note that the target item
                       passed to this function might be a multiple-item target
                       object, so the function should be able to handle that.
                       Alternatively, in this slot you can specify a symbol
                       identifying a transport method. If you do this, you must
                       also include an appSymbol slot in this frame that
                       contains your transport symbol.
appSymbol              Your transport symbol. This slot is needed only if you
                       specify a symbol in the routeScript slot.
GetTitle               If the title slot is nil or missing, this method is used
                       to obtain the title. This method takes one parameter, the
                       target slot of the item being routed. (This slot is
                       obtained by the system sending the message
                       self:GetTargetInfo('routing).)
                       The GetTitle method must return a title string, nil,
                       or the symbol 'pickSeparator. If this method returns
                       nil, the action does not show up in the picker. If this
                       method returns the symbol 'pickSeparator, it
                       includes a separator line in the list of actions. The
                       GetTitle method allows you to return different titles,
                       depending on the target item.
For more detailed information about the items in the array, see “Providing
Application-Specific Routing Actions” (page 21-22) in Newton Programmer’s
Guide.

[p. 19-21]
HandleError
transport:HandleError(error)
Translates an error code into an error string and displays an alert to the user
with the transport title and the error string.
error                  An integer error code.
This method calls TranslateError to translate the error code and then
Notify to display the alert. You can override HandleError to do your own
error handling, if you wish.
This method is called by HandleThrow and ItemCompleted when errors
occur.

HandleThrow
transport:HandleThrow()
Catches exceptions on standard transport methods. This method is the
default exception handler for transports. It calls CurrentException to
obtain the current exception.
This method calls IgnoreError to screen out benign errors. If there is an
item being processed, ItemCompleted is called for the item. Then
HandleError is called to translate the error code and display an alert to the
user.
HandleThrow returns true if it handled the error (that is, did not ignore it).
This gives the transport a chance to close things down cleanly on an error.
HandleThrow returns nil if it ignored the error.
If you want to, you can override the HandleThrow method to implement a
different way of handling exceptions.
Also, HandleThrow calls other functions that you can override to modify its
functionality, including IgnoreError and HandleError.

[p. 19-22]
IgnoreError
transport:IgnoreError(error)
Lets your transport specify that a particular error is benign, when an error
condition occurs.
error                  An integer error code.
If this method returns true, no error alert is displayed; if it returns nil, an
error alert is displayed by the protoTransport.
This method handles several benign errors. If you want to override it, be sure
to call the inherited method first.
This method is called by HandleThrow and ItemCompleted when errors
occur.

InstallScript
transport:InstallScript(symbol)
Performs transport initialization operations that you define.
symbol                 The transport appSymbol that was passed to
                       RegTransport.
This message is sent to the transport when it is registered in the system by
RegTransport. The InstallScript method lets the transport perform
any necessary initialization operations.
If you define this method, within it you must call the inherited method, like
this:

inherited:?InstallScript(kAppSymbol);

IOBoxExtensions
transport:IOBoxExtensions(item, target, viewDefs, reserved)
Lets your transport add functionality to items in the In/Out Box by
modifying the list of view definitions available for an item. This message is
sent to your transport when an item belonging to the transport is displayed
in the In/Out Box.

[p. 19-23]
item                   A frame that is the In/Out Box entry.
target                 The target frame within item (usually the body slot).
viewDefs               A frame containing view definitions found by the
                       system for the current data definition.
reserved               Ignore the data passed in this parameter.
Your transport can add to or delete from the viewDefs frame. Do not replace
this frame.
If you want to change the view definition the item uses, return that view
definition from this function. If you don’t want to change the item’s current
view definition, return nil.

IsInItem
transport:IsInItem(item)
Returns true if the item is in the In Box (it’s been received, read, or logged),
or nil if it is in the Out Box. If the item is not an In/Out Box entry, the
return value is undefined.
item                   An item frame.

IsLogItem
transport:IsLogItem(item)
Returns true if the item has been logged, or nil otherwise.
item                   An item frame.

ItemCompleted
transport:ItemCompleted(item, state, error)
Processes an item after the transport finishes with it.
Send this message after the transport finishes operating on an item, whether
sending or receiving, with or without errors. Use this method when an item
is altered in any way.
item                   A frame that is the item sent or received.

[p. 19-24]
state                  The new state to set for the item. For the state, specify a
                       symbol identifying one of the slot names listed in the
                       itemStateMsgs frame (page 19-5). Generally you
                       specify 'sent for sent items and 'received for
                       received items. You can specify nil to leave the item
                       state unchanged from its current value.
error                  An error to set for the item. Specify nil for no error.
This method returns the item if state is 'received. In all other cases, the
return value of this method is undefined; do not rely on it.
The ItemCompleted method first sets the state and error of the item. Next,
if the item’s completionScript slot is set to true, this method sends the
ItemCompletionScript message (page 18-33) to the base view of the
application identified by the item’s appSymbol slot. The item is passed as a
parameter.
If the completionScript slot is nil, and if error is not nil and
IgnoreError returns nil, ItemCompleted calls HandleError to display
an error alert showing the error. Then, for items whose state is 'sent,
ItemCompleted writes the updated item entry back to the Out Box soup,
turns the item into a log entry (calls MakeLogEntry), or deletes the item
from the Out Box, depending on the error conditions and the setting of the
outboxLogging slot.
An item whose state is 'pending is added to the Out Box and is made the
active view; that is, the item view is displayed for the user in the Out Box.
This is used for replying to a received item. To reply to an item, change the
status to 'pending and call ItemCompleted; the item is created in the Out
Box and displayed to the user for editing.
For items with other kinds of status values, the item is written to the In Box
soup.
Do not override this method.

[p. 19-25]
ItemDeleted
transport:ItemDeleted(item)
Alerts a transport that an item is about to be deleted. This message is sent to
a transport by the In/Out Box just before an item belonging to that transport
is deleted from the In/Out Box.
item                   The In/Out Box entry to be deleted. This is always a
                       single item, not a multiple-item target object.
If many items are being deleted, this method is called many times in
succession.
The return value of this method is ignored.
This method is not implemented in protoTransport. If you want to take
some action as a result of the item being deleted, you can implement this
method to do so; however, you cannot prevent the item from being deleted.

ItemDuplicated
transport:ItemDuplicated(item)
Alerts a transport that an item has been duplicated. This message is sent to a
transport by the In/Out Box just after an item belonging to that transport is
duplicated from within the In/Out Box.
item                   The duplicate In/Out Box entry. This is always a single
                       item, not a multiple-item target object. You can modify
                       this object to modify the duplicate entry.
If many items are being duplicated, this method is called many times in
succession.
The return value of this method is ignored.
This method is not implemented in protoTransport. If you want to take
some action as a result of the item being duplicated, you can implement this
method to do so; however, you cannot prevent the item from being
duplicated.

[p. 19-26]
ItemPutAway
transport:ItemPutAway(item)
Alerts the transport that an item has been put away by an application.
This message is sent to a transport by the In/Out Box right after an item has
been put away by an application. It provides an opportunity for the
transport to take some action.
item                   A frame that is the item put away.

ItemRequest
transport:ItemRequest(request)
Gets an item, or the next item in the queue, from the In/Out Box.
You call this method from SendRequest or ReceiveRequest to get an
item. If there is an item frame to be sent or a remote item to be received, the
item is returned; otherwise a nil return signals the end of the current
request.
request                Pass the request frame received in the SendRequest or
                       ReceiveRequest message that was sent to the
                       transport.
Do not override this method.
If you have set the allowBodyCursors slot in your transport to true, then
during a send operation this method might return an item whose body slot
contains a multiple-item target object. It’s up to the transport to check if the
body slot contains such an object and resolve the individual items
appropriately before sending them. You can use the global functions
TargetIsCursor (page 18-26) and GetTargetCursor (page 18-25) to
check for a multiple-item target object and iterate over it. This is important
because the items in such an object can be aliases, which must be resolved
before trying to send them. After resolving each item but before sending it,
you should send the message SetupItem to the item’s format.
If your transport cannot handle body data that consists of multiple items,
you must set the allowBodyCursors slot to nil.

[p. 19-27]
If the body slot of an item originally contained an alias to a single item, the
alias is automatically resolved by ItemRequest. That is, single items
returned by ItemRequest always contain a body slot that is not an alias.
Note that you can save aliases to entries returned by ItemRequest. Later,
when using them, make sure that ResolveEntryAlias returns a non-nil
value, and that the item state slot is set as expected.

MakeLogEntry
transport:MakeLogEntry(logItem, item)
Lets your transport make a log entry for an item.
This message is sent to your transport by the In/Out Box when
ItemCompleted is called and a log entry needs to be made. You should
override this method to add transport-specific slots to the log entry.
logItem                The log entry to which you can add slots. This is already
                       set up with the appSymbol, title, error, and
                       labels slots from the item frame, as well as the correct
                       new log state in the state slot.
item                   A frame that is the item sent or received.
This method should return the modified logItem frame.
The default MakeLogEntry method sets the title slot of logItem to the
value returned by transport:GetItemTitle(item).

MissingTarget
transport:MissingTarget(reserved)
Notifies the user that there is nothing to send. This message is sent to the
transport when the user requests a routing action and there is no target to be
sent. The default operation is to display an alert notifying the user, “Nothing
to Send.”
If you want, you can override this method to display a different message or
to do something different.
reserved               Ignore this parameter.

[p. 19-28]
NewFromItem
transport:NewFromItem(item)
Returns a new item frame based on a received item.
item                   An item received.
This method returns a new item frame, containing all but a few slots from
the item parameter.
This method is useful for transports that receive frame data. It first sends the
message transport:NewItem(nil) to obtain a new item frame. Then it
copies all slots from the frame passed in the item parameter into the new item
frame, except for these slots: category, connect, completionScript,
and remote.
If a destAppSymbol slot exists in the item frame, it is copied to the
appSymbol slot in the new item frame, and the appSymbol slot in the item
frame is copied to the fromAppSymbol slot in the new item frame. In this
way, you can set the target application differently from the originating
application.
For more information about using the NewFromItem method, see
“Obtaining an Item Frame” (page 22-13) in Newton Programmer’s Guide.

NewItem
transport:NewItem(context)
Returns a new item frame for the In/Out Box. The item frame returned by
this method should contain default values for the transport.
context                A frame defining the context from which to get the
                       application symbol, or nil. During a send operation,
                       the In/Out Box sets this argument to the application
                       base view of the sending application, or to nil. If
                       context is not nil, NewItem sets the item.appSymbol
                       slot to the appSymbol found in context.
For more information about using the NewItem method, see “Obtaining an
Item Frame” (page 22-13) in Newton Programmer’s Guide.

[p. 19-29]
If you override this method, be sure to call the inherited method first, in your
version.

NormalizeAddress
transport:NormalizeAddress(nameFrame)
Converts a Names soup entry or name reference that contains an e-mail
address into a string representation of the Internet e-mail address.
nameFrame              A Names soup entry, a pseudo-entry, or a name
                       reference that contains an email slot. A pseudo-entry
                       refers to a simple frame that contains at least an email
                       slot, for example: {name:{first:"Juneau",
                       last:"Macbeth"}, email:
                       "jmacbeth@acompany.com",}.
Normally, this method returns a string. However, if the value of the email
slot in nameFrame is not a string, that value is returned with no conversion.
The class of the email slot in nameFrame determines how the address is
converted, if at all. NormalizeAddress uses the Get method of the built-in
'|nameRef.email| name reference data definition to extract the e-mail
address string from the email slot.
After extracting the address string, the NormalizeAddress method uses
the transport slot addressSymbols to determine if the e-mail address
should be translated or not. If the class of the e-mail address contained in
nameFrame is listed in the addressSymbols slot, then no translation is
done—the system assumes that the transport knows how to handle the
address as is. The address string is returned exactly as extracted from the
nameFrame. Only addresses whose classes do not appear in the
addressSymbols slot are translated.
For an address that is to be translated, the translation is controlled by a frame
registered with the system for that class of e-mail address. New classes of
e-mail addresses can be registered by the RegEmailSystem function. The
translation can consist either of appending a string to the given address or of
passing it to a function object that returns a translated string. Most of the
built-in translations consist simply of appending a string (such as

[p. 19-30]
“@eworld.com”) to the given address, if it is not already part of the address.
After translation, any spaces are removed from the resulting string before it
is returned.
Table 19-2 lists the built-in e-mail classes and the kind of translation done for
each. If a string is listed as the translation, that string is appended to the
given e-mail address, if it is not already part of that address.

Table 19-2      E-mail address translations

E-mail class                             Translation done
string                                   nothing done
|string.email|                           nothing done
|string.email.internet|                  nothing done
|string.email.aol|                       “@aol.com”
|string.email.mcimail|                   “@mcimail.com”
|string.email.attmail|                   “@attmail.com”
|string.email.easylink|                  “@eln.attmail.com”
|string.email.prodigy|                   “@prodigy.com”
|string.email.genie|                     “@genie.geis.com”
|string.email.delphi|                    “@delphi.com”
|string.email.msn|                       “@msn.com”
|string.email.interchange|               “@ichange.com”
|string.email.radiomail|                 “@radiomail.net”
|string.email.compuserve|                Any comma (,) in the address is
                                         changed to a period (.), and the string
                                         “@compuserve.com” is appended to
                                         the address if it is not already part of it.
|string.email.eworld|                    “@eworld.com”

[p. 19-31]
PowerOffCheck
transport:PowerOffCheck(why)
Displays an alert to the user that the system wants to power off. The system
sends this message to the transport when it wants to power off and the
transport is not in the idle state.
why                    A symbol indicating why the system is powering off.
                       The values are as follows:
                       'user         The user turned off the unit.
                       'idle         The unit is going to sleep because it has
                                     been idle.
                       'because      Reason is unknown.
The default PowerOffCheck method displays a modal slip asking the user
to confirm that the unit can be turned off. If the user taps OK, the unit is
turned off. If the user taps Cancel, the power-off sequence is canceled. You
can override this method if you want different behavior.
If the PowerOffCheck method returns true, the system power-off
sequence proceeds normally. If it returns nil, the power-off sequence is
canceled.
For more information, see “Power-Off Handling” (page 22-20) in Newton
Programmer’s Guide.

QueueRequest
transport:QueueRequest(doWhat, newRequest)
Queues a send or receive request made by the user while the transport is
already sending or receiving.
doWhat                 Either a symbol, or the request frame for a send or
                       receive request already in progress. If you specify a
                       symbol, it must name a transport method that the
                       system calls when the state of the transport returns to
                       idle. It passes newRequest as a parameter to this method.
                       This defers the new request until after the current one
                       finishes and then invokes a new request.

[p. 19-32]
If you specify a request frame, newRequest is appended
                       to it, so that the ItemRequest method eventually
                       returns items from newRequest during the same
                       communication session. The request frame is the frame
                       passed into a previous SendRequest or
                       ReceiveRequest method.
newRequest             The request frame describing the new request that you
                       want to queue. This is the parameter passed to the
                       SendRequest or ReceiveRequest method from
                       which you called QueueRequest.
For more information about using the QueueRequest method, see
“Handling Requests When the Transport Is Active” (page 22-12) in Newton
Programmer’s Guide.

ReceiveRequest
transport:ReceiveRequest(request)
Requests the transport to receive items. The In Box sends this message to the
transport. Define this method if receiving is supported by the transport.
request                A frame identifying the cause of the receive request.
                       There is one important slot:
                       cause         A symbol indicating the cause of the
                                     receive request. The symbol 'user
                                     indicates that the user tapped the Receive
                                     button in the In/Out Box. The symbol
                                     'remote indicates a user request that the
                                     text of one or more remotely stored
                                     messages be retrieved.
Note that if the cause slot is set to 'remote, the user might have requested
that multiple remote items be downloaded. In this case, use the
ItemRequest method to retrieve subsequent requested items and
download them.
For more information about using the ReceiveRequest method, see
“Receiving Data” (page 22-9) in Newton Programmer’s Guide.

[p. 19-33]
SendRequest
transport:SendRequest(request)
Requests the transport to send items. The Out Box sends this message to the
transport. Define this method if sending is supported by the transport.
request                  A frame identifying the data to be transmitted and the
                         cause of the send request. There is one important slot in
                         this frame that you might need:
                         cause          A symbol indicating the cause of the send
                                        request, as described in Table 19-3.

Table 19-3      Causes of a send request

Symbol                Description of cause
'user                 The user selected the item and tapped the Send button
                      in the In/Out Box.
'item                 The user chose to send the item immediately in the
                      routing slip (the connect slot is set to true).
'submit               The user chose to send the item later in the routing slip.
'remote               The user has requested that the text of a remotely stored
                      sent message be retrieved. This could be used in a
                      system in which sent items were stored remotely to
                      retrieve the text of one of those items.
'periodic             The item was sent by a transport as a result of a
                      scheduled action.

Your SendRequest method must use the ItemRequest method
(page 19-26) to get the item (or next item) to send. In your SendRequest
method, keep calling ItemRequest until it returns nil, signaling no more
items to send.
If you encounter an error in your SendRequest method, you must call
ItemCompleted to inform the In/Out Box that an item was not sent.

[p. 19-34]
For more information about using the SendRequest method, see “Sending
Data” (page 22-8) in Newton Programmer’s Guide.

SetConfig
transport:SetConfig(prefName, value)
Sets a value for the transport preferences.
prefName               A symbol identifying a transport preferences item.
value                  A value to set in the prefName slot.

SetStatusDialog
transport:SetStatusDialog(newStatus, name, values)
Sets the current state of the transport and displays a status view to the user.
newStatus              Can be any symbol, such as 'Disconnected,
                       'Connecting, 'Connected, 'Sending,
                       'Receiving, 'Disconnecting, or 'Listening. If
                       status is nil, the status is not modified. This parameter
                       sets the current state of the transport.
name                   A symbol identifying the status view subtype template
                       to use for determining which child views to add to the
                       status view. This is the value of the name slot in the
                       subtype template. For more details on the status
                       subtypes, see “Providing a Status Template”
                       (page 22-21) in Newton Programmer’s Guide. If you
                       specify nil, the last symbol used is assumed; if you
                       haven’t called this function before, the default value
                       'vStatus is used.
values                 A string giving the current status message (if that’s the
                       only element you’re using or changing). Alternately,
                       you can specify a frame of values, one for each subtype
                       child item you want set.
                       Each child template contains a name slot that identifies
                       the name of the important slot that controls the

[p. 19-35]
appearance of that child view. You specify a slot in this
                       frame for each child item that you want to set. The
                       name of each slot you specify is the value of the
                       corresponding name slot in the child template. The
                       value of the slot is the value you want to give to that
                       child element.
                       For example, if a child view of the specified subtype has
                       a name slot of 'foo and the foo slot in that child
                       template is expected to be a string, then in values you
                       would specify a slot named foo whose value was a
                       string. For more details, see “Providing a Status
                       Template” (page 22-21) in Newton Programmer’s Guide.
                       If you don’t pass the string in this parameter, there must
                       be an entry in the dialogStatusMsgs frame that
                       corresponds to the status symbol, for string display
                       purposes.
The return value of this method is always nil.
Do not override this method.
If a status slip is already open when this method is called, it is updated with
the new status information (the child views are closed and reopened). If a
status slip is not already open, and the autoStatus slot of the transport
user preferences frame is true, and the transport is not idle, this method
opens a status slip and sets it as specified.

TranslateError
transport:TranslateError(error)
Lets your transport translate an error code into a string error message, when
an error condition occurs.
error                  An integer error code.
The string equivalent of the error code should be returned. If your transport
does not know how to translate the error, call the inherited function to do the
translation (for example, inherited:TranslateError(error)).

[p. 19-36]
VerifyRoutingInfo
transport:VerifyRoutingInfo(item, multiItem, entry, format)
Lets the transport modify each item within a multiple-item target object,
during a send operation.
This message is sent to a transport when a multiple-item target object is
submitted to the Out Box as a result of the user tapping the Send button in
the routing slip. This message is only sent if the transport cannot handle a
cursor in the body slot of an item (the transport slot allowBodyCursors is
set to nil). It is sent repeatedly—once for each item in the multiple target
object.
item                   An item submitted for sending, after it has been passed
                       to the SetupItem method of the routing format. This is
                       always a single item from the multiple-item target
                       object. You can modify or add slots to this item frame to
                       change the item before it is stored in the Out Box.
multiItem              The original item frame that was submitted for sending,
                       which contains a multiple-item target object in its body
                       slot.
entry                  A resolved entry from multiItem, before it was passed to
                       the routing format’s SetupItem method.
format                 The routing format associated with the item.
The return value of this method is ignored.
This method is not implemented in protoTransport. If you want to take
some action as a result of a multiple-item target object being submitted to the
Out Box and being broken into its individual items, you can implement this
method to do so.
When only a single item (not a multiple-item target object) is submitted to
the Out Box, VerifyRoutingInfo is not called. In this case, if you need to
modify the item before it is sent, you can do this in the routing slip method
PrepareToSend.

[p. 19-37]
protoTransportHeader
This proto provides a template for the routing information view. For more
information about creating a routing information view, see “Providing a
Routing Information Template” (page 22-25) in Newton Programmer’s Guide.

Slot descriptions
transport              The transport object to which this information view
                       belongs. This is set up automatically by the In/Out Box.
target                 A reference to the In/Out Box item. This object is found
                       automatically in context.
addedHeight            Optional. An integer representing the additional height
                       you are adding to the view, in pixels. The default is 0.
                       You must specify this slot if you are adding additional
                       child views to the routing information view. Note that
                       you can specify this slot dynamically, in the BuildText
                       method or before the inherited
                       ViewSetupFormScript method is called.
context                Optional. The view to which the InfoChanged
                       message should be sent. Defaults to nil, meaning the
                       message won’t be sent.
changed                This slot is set to true if the user changes an entry field
                       in the view, otherwise it is set to nil.
The protoTransportHeader is based on the newtInfoBox proto.
The following methods are of interest.

BuildText
headerView:BuildText()
Adds lines of text to the header view.
Provide this method in your header view in order to add additional lines of
text to the header view, below the existing elements. This method is called by
the header view, before the view is opened. For each line you want to add,
call the AddText method, passing in the string for that line.

[p. 19-38]
The return value of the BuildText method is not used.

AddText
headerView:AddText(string)
Constructs a line of text to add to the header view. You can call this method of
protoTransportHeader from your BuildText method to construct a line
of text, which is added to the header view, below the existing elements.
string                 A string of text to add to the header.
The string is given the proper font for the header view, and truncated, if
necessary, to fit within the header view.
The return value of the AddText method is unspecified. Do not rely on it.

InfoChanged
context:InfoChanged(changed)
Notifies another view when the routing information view is closed. This
message is sent to the view identified by the context slot in the routing
information view (see the slot description above) when the routing
information view is closed.
changed                The value of the changed slot in the routing
                       information view. This is true if the user changed a
                       value in the view, or nil if nothing was changed.

protoFullRouteSlip
This proto provides a template for a full-featured routing slip view. For more
information about creating a routing slip, see “Providing a Routing Slip
Template” (page 22-26) in Newton Programmer’s Guide.
The following slots in the routing slip template are set by the system before
the routing slip view is opened.

[p. 19-39]
Slot descriptions
fields                 The item frame returned by the transport NewItem
                       method. This frame eventually becomes the In/Out Box
                       soup entry for the item. Note that
                       fields.currentFormat is set to the last routing
                       format used for this transport by this application. The
                       SetupItem method of the routing format sets the
                       fields.body slot to the target object.
target                 The target frame returned by the application’s
                       GetTargetInfo method. (GetTargetInfo is called
                       with the 'routing symbol as its argument.) This target
                       frame is the data being routed from the application
                       (usually the current or selected object). The system
                       looks at the data class of the target object to determine
                       the list of available routing formats, but no other
                       assumptions are made about what target contains.

                       IMPORTANT
                       The target object is always a frame; it is never an alias
                       that needs to be resolved. In some cases, this object may
                       be supplied by the In/Out Box, and not by an
                       application. In those cases, it may have been processed
                       somehow by the In/Out Box. Do not modify the
                       target frame; it is for read-only use. ▲
activeFormat           The currently selected routing format.
transport              The transport object.
editing                A Boolean. This slot is set to true if the slip is opened
                       for editing. This occurs when the user readdresses an
                       item in the Out Box or when the slip is reopened after a
                       “send now” operation fails with an error. In the editing
                       state, the format picker and Send button are hidden,
                       and the user cannot select a different transport from the
                       transport picker in the routing slip (if there are multiple
                       transports in the same group).

[p. 19-40]
You may want to set these other slots in the routing slip template.

Slot descriptions
viewJustify            Optional. The default setting is vjParentFullH +
                       vjParentCenterV.
envelopeHeight Optional. An integer that specifies the height of the
               envelope image, in pixels. The default is 115, which you
               should generally leave as is. This value is
               platform-specific and may vary according to the current
               screen orientation.
envelopeWidth          Optional. An integer that specifies the width of the
                       envelope image, in pixels. The default is 230, which you
                       should generally leave as is. This value is
                       platform-specific and may vary according to the current
                       screen orientation.
bottomIndent           Optional. An integer that is the space below the
                       envelope image, in pixels. The default is 28, or 49 if
                       there is more than one routing format (then the routing
                       format picker is included). This leaves space for you to
                       include interface elements specific to your transport.
                       Note that this space is taken out of the overall height of
                       the routing slip, which is used for both the envelope
                       portion and the other portion below it.
Note that the ViewSetupFormScript, ViewSetupChildrenScript,
ViewDrawScript, ViewHideScript, and ViewQuitScript methods are
used internally in protoFullRouteSlip . If you need to override one of
these methods, be sure to call the inherited method also.
The following methods of protoFullRouteSlip are of interest.

BottomOfSlip
routingSlip:BottomOfSlip()
Returns the vertical coordinate of the bottom of the routing slip—that is, the
very bottom of the lower portion of the slip below the envelope image. You

[p. 19-41]
must use this method to determine the bottom of the slip so that you can
correctly position interface elements in the lower portion of the routing slip.
All items in the lower portion of the routing slip must be positioned relative
to the bottom of the slip or sibling bottom-relative to the last child of the
routing slip proto, which is the Send button.

FormatChanged
routingSlip:FormatChanged(format)
Notifies the routing slip view that the user chose a new routing format in the
format picker.
format                 The new routing format chosen by the user.
If you want to receive this message, define a method to handle it.
Usually, you should return nil from this method. This allows the format
picker to proceed with executing its normal code, which means closing an
auxiliary view for the old routing format, if one is open, setting the
currentFormat slot in the item, calling the routing format’s SetupItem
method, opening an auxiliary view, if one is defined in the routing format,
and saving the chosen routing format in the application base view.
If the FormatChanged method returns true, the default code stops. The
assumption in the latter case is that you’ve done all the necessary processing
in your FormatChanged method.

OwnerInfoChanged
routingSlip:OwnerInfoChanged()
Notifies the routing slip view that the sender pop-up view changed, so you
can catch any changes. The sender pop-up view is the sender’s name and
worksite location, shown in the upper-left corner of the envelope.
If your routing slip depends on data in the sender’s current owner card or
worksite, you should define this method so that you can update addressing
or other information when changes occur. For example, you’ll probably want
to update the fromRef slot in the item frame if the owner persona changes.
To do that, you must implement this method.

[p. 19-42]
In the OwnerInfoChanged method, you can obtain any changes by
checking slots in which you are interested in the user configuration frame,
using the GetUserConfig function. For example, the area code at the user’s
location can be found in the currentAreaCode slot. For a list of slots in the
user configuration frame, see “User Configuration Variables” (page 16-101).

PrepareToSend
routingSlip:PrepareToSend(when)
Notifies the routing slip view that the user selected Now or Later from the
Send picker.
when                   A symbol, 'Now or 'Later, indicating when the user
                       chose to send the item from the Send button picker.
If you want to do anything to the item before it is sent, you must define this
method. For example, you might want to validate the entries in the routing
slip or check something in the item itself before sending it.
Your PrepareToSend method should send the message ContinueSend to
the routing slip view if you want to continue the submission process. If, as a
result of your PrepareToSend method, you do not want to submit the item
to the Out Box, do not send the ContinueSend message, and the process
will be canceled.
The PrepareToSend method is defined in the protoFullRouteSlip
template. The default version simply sends the ContinueSend message to
itself to continue the submission process.

ContinueSend
routingSlip:ContinueSend(when)
Continues the process of submitting an item to the Out Box. Send this
message to the routing slip view from your PrepareToSend method if you
want to continue with the process of submitting the item. If you don’t want
to submit the item, don’t send this message.
when                   A symbol, 'Now or 'Later, indicating when the user
                       chose to send the item from the Send button picker.

[p. 19-43]
TransportChanged
routingSlip:TransportChanged(newSymbol)
Notifies the routing slip view if the transport is a member of a group and the
user changes the transport to a different member of the group.
newSymbol              The appSymbol of the new transport chosen by the
                       user.
This message lets you take such necessary action as alerting the user that
addressing information might be lost as a result of changing transports. If
TransportChanged returns a non-nil value, the transport is not changed
and the routing slip is not closed. If it returns nil, the transport is changed
and the routing slip is closed and reopened.
You don’t need to supply this method.

protoAddressPicker
This proto provides a picker list to use in the routing slip for choosing an
address from the Names file. The protoAddressPicker is based on the
protoLabelPicker and protoPeoplePopup. For more information on
these protos, see Chapter 6, “Pickers, Pop-up Views, and Overviews,” in
Newton Programmer’s Guide.

Slot descriptions
viewBounds             Set to the size and location you want for the picker.
text                   A string that is the picker label. The default is “Name”.
otherText              A string that is the last item to be shown in the picker,
                       below the separator line. The default is “Other Names”.
selected               An array of initially selected name references, or nil, to
                       select none initially. You will probably want to set this
                       slot to the toRef array in the item frame. When the
                       picker is closed, this array contains the name references
                       selected from the picker.
alternatives           An array of alternative name references to show in the
                       picker. This is set up by the Intelligent Assistant.

[p. 19-44]
class                  A symbol identifying a data definition for a name
                       reference object. This symbol identifies the type of name
                       reference object to use in creating the list, and
                       determines the information displayed in each column of
                       the list. The following name reference data definitions
                       are built into the system:
                       '|nameRef.email|
                                       Lists names and e-mail addresses.
                       '|nameRef.fax|
                                       Lists names and fax phone numbers.
                       '|nameRef.phone|
                                       Lists names and voice phone numbers.
_picker                A view template defining the picker to display when the
                       user wants to choose other recipients. The default is
                       protoPeoplePopup, which provides a name picker
                       based on protoPeoplePicker. Setting this slot allows
                       you to substitute an alternative directory service that
                       has the same interface as the protoPeoplePopup.

protoTransportPrefs
This proto provides a template for a preferences view for your transport. It is
based on the protoFloater. For more information about creating a
preferences view, see “Providing a Preferences Template” (page 22-33) in
Newton Programmer’s Guide.

Slot descriptions
viewBounds             The size of the view and location where it should appear.
title                  Optional. A string that is the title of this transport,
                       displayed as part of the title at the top of the preferences
                       view, if you include it.
appSymbol              Required. The transport appSymbol.
transport              This slot is set at run-time with the transport to which
                       this preferences view belongs.

[p. 19-45]
silentPrefs            A frame defining the text of the checkbox that controls
                       whether or not to show status dialogs. This frame has as
                       its default value the slots described in Table 19-4
                       (page 19-46). If you don’t want to include this item in
                       your preferences dialog, set this slot to nil.
sendPrefs              A frame defining the choices applicable to when an item
                       is sent. This frame has as its default value the slots
                       described in Table 19-5 (page 19-46). If you don’t want
                       to include this item in your preferences dialog, set this
                       slot to nil.
outboxPrefs            A frame defining the preference item applicable to the
                       Out Box. This frame has as its default value the slots
                       described in Table 19-6 (page 19-47). If you don’t want
                       to include this item in your preferences dialog, set this
                       slot to nil.
inboxPrefs             A frame defining the preference item applicable to the
                       In Box. This frame has as its default value the slots
                       described in Table 19-7 (page 19-47). If you don’t want
                       to include this item in your preferences dialog, set this
                       slot to nil.
infoPrefs              A frame defining functions that handle Info button
                       choices. The default frame defines one method,
                       DoInfoHelp, that opens the system help book. This
                       function is called if the user selects the Help item from
                       the Info menu. You may want to define the
                       DoInfoAbout, GenInfoAuxItems, and DoInfoAux
                       methods to include your own items on the Info button
                       menu. For details on methods that support the Info
                       button, see the description of protoInfoButton
                       (page 6-10).
The following four tables describe the default frames for the silentPrefs,
sendPrefs, outboxPrefs, and inboxPrefs slots. To override any of the
default slots in a frame, you must specify a new frame with all the slots
shown.

[p. 19-46]
Table 19-4      Slots in silentPrefs frame

Slot                      Description
text                      A string that is the text shown next to the checkbox.
                          The default value is a localized version of the string,
                          “Show status dialogs.”
configuration             A symbol identifying the slot in the transport’s
                          configuration frame in which this user preference item
                          is stored. The default value is 'autoStatus.

Table 19-5      Slots in sendPrefs frame

Slot                   Description
routeText              A string that is the text labeling the preference item that
                       controls when sending occurs. The default value is a
                       localized version of the string, “When sending.”
routeChoices           An array of strings to use for the picker that lists
                       choices. The default array is a localized version of this:
                       ["Send now", "Send later", "Specify
                       when"].
testMethod             A symbol identifying a sending method for which to
                       test in the transport object. If this method is not found in
                       the transport object, the “When sending” view element
                       is not automatically displayed in the preferences view.
                       The default value is 'SendRequest. In other words, if
                       the transport does not support sending, the “When
                       sending” view element won’t be included.

[p. 19-47]
Table 19-6      Slots in outboxPrefs frame

Slot                  Description
logText               A string that is the text labeling the Out Box preference
                      item, which controls logging. The default value is a
                      localized version of the string, “After sending.”
logChoices            An array of strings to use for the picker that lists logging
                      choices. The default array is a localized version of this:
                      ["File", "Log", "Delete"].
testMethod            A symbol identifying a sending method for which to test
                      in the transport object. If this method is not found in the
                      transport object, the view element controlling Out Box
                      logging is not automatically displayed in the preferences
                      view. The default value is 'SendRequest. In other
                      words, if the transport does not support sending, this
                      view element won’t be included.

Table 19-7      Slots in inboxPrefs frame

Slot                  Description
logText               A string that is the text shown next to the In Box
                      preference item, which controls where items are filed
                      after being read. The default value is a localized version
                      of the string, “File read items in.”
testMethod            A symbol identifying a receiving method for which to
                      test in the transport object. If this method is not found in
                      the transport object, the view element controlling In Box
                      logging is not automatically displayed in the preferences
                      view. The default value is 'ReceiveRequest. In other
                      words, if the transport does not support receiving, this
                      view element won’t be included.

[p. 19-48]
Functions and Methods

        Utility Functions
        This section describes utility functions used in the Transport interface.

        RegTransport
        RegTransport(symbol, transport)
        Registers a new transport in the system. Call RegTransport from the
        InstallScript function in your transport part.
        symbol                 The transport appSymbol.
        transport              The transport template. This template must be based on
                               protoTransport.
        The return value of this function is undefined.
        RegTransport sends the InstallScript message to the transport, if this
        message is defined in the transport. The InstallScript message is a hook
        that allows the transport to do other initialization when it is installed. Note
        that the InstallScript method of the transport is not related to the
        InstallScript function in the part frame.

        UnRegTransport
        UnRegTransport(symbol)
        Unregisters a transport from the system. Usually you would call this
        function from the RemoveScript function in your transport part.
        symbol                 The transport appSymbol passed to RegTransport.
        The return value of this function is undefined.

[p. 19-49]
DeleteTransport
DeleteTransport(symbol)
Removes transport-related information stored in the system, for example, the
user preferences for the transport. Usually you would call this function from
the DeletionScript function in your transport part.
symbol                 The transport appSymbol passed to RegTransport.
The return value of this function is undefined.
Note that the RemoveScript function in the transport part is also called,
following the DeletionScript function.

GetCurrentFormat
GetCurrentFormat(item)
Returns the routing format frame (not the format symbol) for an item from
the In or Out Box soup, or returns nil if a routing format cannot be found
for the item.
item                   The In/Out Box item whose routing format you want to
                       get.

GetGroupTransport
GetGroupTransport(groupSymbol)
Returns a symbol identifying the current (last-used) transport within a
transport group. If the current transport is no longer available, this function
returns a different one from the same group, if there is one. If there is no
current transport and none can be found in the group, it returns nil.
groupSymbol            A symbol identifying a transport group. The following
                       group symbols are defined: 'print, 'fax, 'beam, and
                       'mail.

[p. 19-50]
QuietSendAll
QuietSendAll(transportSym) // platform file function
Causes the In/Out Box to send a transport the SendRequest message for all
queued items waiting to be sent by that transport. The SendRequest
message includes a request argument, in which the cause slot is set to
'periodic.

IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:

call kQuietSendAllFunc with (transportSym);
 ▲

transportSym           A symbol identifying the transport that is to send
                       queued items.
If the specified transport is not found, this function returns the symbol
'noTransport. If this function completes normally, the return value is
unspecified.
Note that if there are no items to send, the system does not display an alert,
as with CheckOutbox.

Refresh
ownerApp:Refresh()
Causes the application that manages transports (typically the In/Out Box) to
refresh the view of the in box.
You must send the Refresh message to the ownerApp slot in the transport.

Note
In Newton OS version 2.0, the ownerApp slot must first be
set up by using the NTK platform file function
kSetupOwnerAppFunc in the transport InstallScript
method. ◆

[p. 19-51]
You use Refresh to refresh the in box view after remote items are fully
retrieved and after remote items that are not fully retrieved are deleted. For
more information about handling remote items, see “Deferring Reception of
the Item Data” (page 22-10) in Newton Programmer’s Guide.

RemoveTempItems
ownerApp:RemoveTempItems(transportSym)
Causes the application that manages transports (typically the In/Out Box) to
delete all remote items from the specified transport that have not been fully
downloaded.
transportSym           The transport symbol (from the appSymbol slot of the
                       transport).
After this message, you must send the Refresh message to the ownerApp
slot in the transport.

Note
In Newton OS version 2.0, the ownerApp slot must first be
set up by using the NTK platform file function
kSetupOwnerAppFunc in the transport InstallScript
method. ◆
Typically, you use the RemoveTempItems method after the transport
disconnects, to remove all remote items that the user chose not to retrieve
fully. For more information about handling remote items, see “Deferring
Reception of the Item Data” (page 22-10) in Newton Programmer’s Guide.
