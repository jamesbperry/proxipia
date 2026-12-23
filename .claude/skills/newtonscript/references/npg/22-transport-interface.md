# Newton Programmer's Guide 2.0, Chapter 22: Transport Interface

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 22-1]
This chapter describes the Transport interface in Newton system software. The
Transport interface lets you provide additional communication services to the system.
You should read this chapter if you are writing a low-level communication tool or
special endpoint that you want to make available as a transport for applications to
use. If you are writing only an application, you need only use the Routing interface
described in Chapter 21, “Routing Interface.”
This chapter describes how to
■ create a transport and make it available to the system
■ create a routing information template, for use by the In/Out Box
■ control the built-in status templates, if you need to provide status information to
the user
■ create a routing slip template, if your transport sends data
■ create a transport preferences template, if your transport has userconfigurable options
About Transports 22
A transport is a NewtonScript object that provides a communication service to the
Newton In/Out Box. It usually interfaces between the In/Out Box and an endpoint
(see Figure 1-2 on page 1-12), moving data between the two. This chapter describes
the transport object and its interface to the In/Out Box.
Applications interact with transports through the Routing interface and the In/Out
Box. The In/Out Box serves as the bridge between applications and transports,
neither of which knows about the other.
Most transports are visible as items in the Action picker menu. The transports
available in the picker are not specified directly by an application, but consist of all
the transports found that can handle the kind of data the application routes. Because
this menu is constructed dynamically, applications can take advantage of additional

[p. 22-2]
transports that might be installed in the system at any time. An application need not
know anything about the transports available. Likewise, transports can be removed
from the system without any effect on applications.
Transport Parts 22
In writing a transport, you need to supply the following parts:
■ the transport object itself, created from protoTransport
■ an optional routing information template for the In/Out Box, created from
protoTransportHeader
■ an optional status template for displaying status information to the user, created
from protoStatusTemplate (if you don’t provide one, a default status view
is used)
■ a routing slip template for obtaining routing information from the user, created
from protoFullRouteSlip (used only for transports that send data)
■ a preferences template for user-configuration settings, created from
protoTransportPrefs (needed only for transports that have userconfigurable options that you want to store as preferences)
Item Frame 22
Anything sent or received through the In/Out Box by a transport is passed as a
single frame, called the item frame, though it may contain references to multiple
objects to send or receive. The frame can contain any number of slots. Some slots
are required, and others are optional. Some slots (body) have meaning only to the
application that created the item, others have meaning only to the In/Out Box itself,
and still others are reserved for the transport. You should ignore any slot not
documented, since it may be used internally.
The following are slots in the item frame that you should know about:
timestamp The time this item was submitted to the In/Out Box. For
e-mail transports and other kinds of transports where the sent
and received times are typically different, the transport
should set this slot to the time the item was originally sent,
for incoming items. For more information, see the section
“Setting the timeStamp Slot of an Item” (page 22-11). Other
transports or applications shouldn’t change this value.
appSymbol A symbol identifying the owner application. For an incoming
item, if this symbol is missing, or the application cannot be
located, the class slot inside the body frame is used to find
an application that can put away the item.

[p. 22-3]
destAppSymbol Optional. A symbol identifying the application to receive the
item, if it is different from the sending application.
Applications that send data should set this slot to identify the
receiving application, if it is different from the sending one.
On the receiving side, the transport method NewFromItem
copies this value into the appSymbol slot of the received
item frame.
body The frame being sent (or references to the data). This is
supplied by the application. This can be a multiple-item
target object that references more than one data object to
send. All application-specific data should be stored within the
body slot.
title Optional. This string is used in the In/Out Box as the item’s
title. The transport may provide this for received items that
do not contain a data definition. If this slot is not provided,
the transport obtains a title from the item’s data definition.
remote A value interpreted as a Boolean. Any non-nil value
indicates an item whose body is stored remotely. The
transport must set this slot if it downloads just the title of an
item but leaves the body stored remotely. When the user tries
to view the item, the In Box alerts the transport to download
the body of the item from the remote host by sending it the
ReceiveRequest message.
connect A Boolean used for items to be sent. This slot is set to true
if the user chooses to send the item immediately with the
Send button in the routing slip. If the user chooses to send the
item later, this slot is set to nil. Note that this slot can also
be set by the format method SetupItem or the Send function.
error An integer error code; non-nil indicates an error. This is
usually set by ItemCompleted.
currentFormat A symbol identifying the selected format for this item.
hidden A Boolean; if true, the item is not displayed in the In/Out
Box. If set to true, the completionScript slot must also
be set to true and the application must have an
ItemCompletionScript method.
covert A Boolean; if true, the item is not logged or saved.
state A symbol indicating status: 'ready, 'sent, 'received,
'read, 'inLog, 'outLog, or 'pending. This is usually
set by ItemCompleted. Do not set this
slot directly.

[p. 22-4]
completionScript
A Boolean; if true, the transport sends the
ItemCompletionScript message to the application when
the item’s state changes or when errors occur. For more
details on this mechanism, see the section “Completion and
Logging” beginning on page 22-16.
needsResolve A Boolean that is set to true if the body slot contains an
alias, rather than the actual data. This means that the format
method ResolveBody must be called before the item is sent.
For transports that need addressing information, this is usually encapsulated in
name references. A name reference is a frame that contains a soup entry or an
alias to one, usually from the Names soup, hence the term name reference. The
system includes built-in data definitions that can access name references, along
with associated view definitions to display the information stored in or referenced
by a name reference. For more information about using name references for
addressing information, see the section “Creating a Name Reference” beginning on
page 21-27. For more on name references in general, see “Name References”
(page 5-1) in Newton Programmer’s Reference.
The following slots in the item frame define the recipient and sender addresses:
toRef An array containing one or more name references used to
identify the recipient(s) of the item.
fromRef A frame containing a name reference that identifies the
sender. This information is usually extracted from the
sender’s current owner card, or current persona. The transport
normally sets this slot in its NewItem method. For more
information, see the section “Obtaining an Item Frame”
beginning on page 22-13.
cc An array containing one or more name references used to
identify recipients of copies of the item. Typically, this slot is
used by e-mail transports.
bcc An array containing one or more name references used to
identify recipients of blind copies of the item. Typically, this
slot is used by e-mail transports.
In addition, there may be other address slots used by some transports.
For a detailed description of all the item frame slots that are important to the Routing
interface, see “Item Frame” (page 18-1) in Newton Programmer’s Reference.

[p. 22-5]
Using the Transport Interface 22
This section describes how to use the Transport interface to perform these
specific tasks:
■ create a new transport object
■ create a routing information template, for use by the In/Out Box
■ control the built-in status template, if you need to provide status information to
the user
■ create a routing slip template, if your transport sends data
■ create a transport preferences template, if your transport has userconfigurable options
Providing a Transport Object 22
To make a new transport object, create a frame with a prototype of
protoTransport.
Transports are not built as applications, but are built as auto parts. This means that
when installed, they add their services to the system but do not add an application
to the Extras Drawer. (They are represented by an icon in the Extras Drawer, but
you can’t tap it to open it like you can an application icon.)
For a complete description of the protoTransport object, see “protoTransport”
(page 19-2) in Newton Programmer’s Reference.
The following subsections describe operations that a transport can perform, and
the methods that you must supply or call in your transport object to support
these operations.
Installing the Transport 22
To install a new transport in the system, call the RegTransport function from the
InstallScript function of your transport part and pass it the transport
appSymbol and transport template. The RegTransport function additionally
sends your transport object the InstallScript message; this message is
unrelated to the InstallScript function used by package parts. The
InstallScript message sent to your transport object lets the transport perform
initialization operations when it is installed.

[p. 22-6]
Here is an example of installing a transport in the part InstallScript function:
InstallScript := func(partFrame,removeFrame)
begin
RegTransport(kAppSym, partFrame.partData.(kAppSym));
// assumes that partData.(kAppSym) holds the transport
end;
When your transport is removed, use the UnRegTransport function to unregister
the transport from the system. You pass the UnRegTransport function the
transport appSymbol like this:
RemoveScript := func(removeFrame)
begin
UnRegTransport(kAppSym);
end;
If your transport is scrubbed by the user from the Extras Drawer, the system
also calls the DeletionScript function in its package part. In the
DeletionScript function, you should call the DeleteTransport function,
which removes user configuration information related to the transport. Here’s an
example of a DeletionScript function:
SetPartFrameSlot('DeletionScript,func(removeFrame)
begin
// delete prefs and other temporary data
DeleteTransport(kAppSym);
end)
Setting the Address Class 22
The transport object contains a slot, addressingClass, that holds a symbol.
This symbol identifies the class of the address information used by the transport,
such as that stored in the toRef and fromRef slots of an item. (See the section
“Item Frame” beginning on page 22-2.) The In/Out Box uses this symbol to look
up and display the to and from address information based on soup entries (usually
from the Names soup).
The class of address information is defined by name reference data definitions
registered in the system. You can specify one of the following built-in name
reference data definitions in the addressingClass slot:
■ '|nameRef.email|, for use with a transport that handles e-mail
■ '|nameRef.fax|, for use with a transport that handles fax phone calls
■ '|nameRef.phone|, for use with a transport that handles other phone calls
Or you can specify a custom name reference data definition that you have created
and registered with the system. Note that all name reference data definitions must
be registered under a symbol that is a subclass of 'nameref.

[p. 22-7]
The default setting of the addressingClass slot is the symbol
'|nameRef.email|
For more information about how to use name references for addressing information,
see the section “Creating a Name Reference” beginning on page 21-27. For more
on name references in general, see “Name References” (page 5-1) in Newton
Programmer’s Reference.
Grouping Transports 22
Two or more transports can be grouped together in the Action picker under a single
action. For example, there might be several different e-mail transports grouped
together under the single action “Mail.” The user selects a particular e-mail
transport from a picker supplied by the system in the routing slip, if there are
multiple transports registered for that group. (The picker doesn’t appear if there is
only one installed transport in the group.)
Each group of transports is identified by a common symbol, called the group
symbol. You indicate that your transport should be a member of a group by
specifying its group symbol in the group slot, its title in the groupTitle slot,
and its icon in the groupIcon slot. All transports in the same group should
specify the same group icon. This icon is shown in the Action picker for that
transport group. The individual transport icon (specified in the icon slot) is shown
in the routing slip when the transport is selected from the transport group picker.
You can use the following built-in bitmaps in the groupIcon slot of your transport,
if it belongs to one of the predefined groups. Here are the magic pointer constants:
After the user chooses a particular transport in a group from the picker in the
routing slip, the system remembers the last choice and sets the routing slip to that
choice when the user later chooses the same routing action from the Action picker.
If the user changes the transport in the routing slip group picker, the system closes
and reopens the routing slip for the current target item, since the routing slip may
be different for a different transport.
Before the routing slip is closed, it is sent the TransportChanged message. This
allows the routing slip to take any necessary action such as alerting the user that
addressing information might be lost as a result of changing transports. If
TransportChanged returns a non-nil value, the transport is not changed and
Group Icon bitmap constant
'mail ROM_RouteMailIcon
'print ROM_RoutePrintIcon
'fax ROM_RouteFaxIcon
'beam ROM_RouteBeamIcon

[p. 22-8]
the routing slip is not closed. If TransportChanged returns nil, then the
transport is changed and operations continue normally.
You can use the function GetGroupTransport to determine the name of the
current (last-used for sending by the user) transport in a group. Note that when you
install a grouped transport, it becomes the current transport for that group.
Transports that are part of a group are individually selectable on the Send, Receive,
and Preferences pickers in the In/Out Box.
Sending Data 22
The Out Box sends the SendRequest message to your transport when data needs
to be sent. If your transport supports sending data, you must define this method to
actually send the data. For a complete description of the SendRequest method,
see “SendRequest” (page 19-33) in Newton Programmer’s Reference.
The Out Box puts its own query information in the request frame argument to
SendRequest. Your SendRequest method must pass this frame to the
ItemRequest message to get the item (or next item) to send. In your
SendRequest method, keep calling ItemRequest until it returns nil,
signalling no more items to send. For a complete description of the ItemRequest
method, see “ItemRequest” (page 19-26) in Newton Programmer’s Reference.
If the body slot of an item originally contained an alias, the alias is automatically
resolved by ItemRequest. That is, items returned by ItemRequest always
contain a body slot that is not an alias.
Note that you can save entry aliases to items returned by ItemRequest, if you
want. Later, when using them, make sure that ResolveEntryAlias returns a
non-nil value, and that the item state slot is set as expected.
You can choose to comply with or ignore any request to send, depending on the
communication resources available and their status. If you choose to comply, your
SendRequest method must obtain one or more items from the Out Box by using
the ItemRequest method, and send them by whatever means the transport uses
to communicate. For example, most transports use the Endpoint interface to
establish and operate a connection.
If request.cause is 'submit, the item is queued in the Out Box for later sending,
but the Out Box still notifies the transport by sending it this SendRequest
message so that the transport knows there are items waiting to be sent. Typically, a
transport doesn’t need to take any immediate action on items where request.cause
is 'submit, so you can use code like this to simply return:
If request.cause = 'submit then return nil;
The item.connect slot contains a Boolean value indicating if the user chose to
send the item now (true) or later (nil).

[p. 22-9]
After sending an item (successfully or unsuccessfully), you must call
ItemCompleted to inform the In/Out Box. If there was an error,
the ItemCompleted method informs the In/Out Box that an item was not sent.
ItemCompleted uses HandleError to inform the user of an error. If you want
to perform your own error notification, you can override the HandleError method.
Sending All Items 22
If your transport establishes a connection, and you want to take advantage of it to
send all queued items from the Out Box, you can send your transport the message
CheckOutbox. This method is defined in protoTransport and it causes the
In/Out Box to send your transport a SendRequest for all queued items waiting to
be sent. The SendRequest message sent back to your transport includes a request
argument in which the cause slot is set to 'user.
Applications can also send the CheckOutbox message directly to transports by
using the TransportNotify global function.
Note that a side effect of the CheckOutbox message is that if there is nothing to
send, an alert explaining that is displayed to the user. If you want to perform this
operation but avoid the alert in that case, you can use the function QuietSendAll.
This function causes the In/Out Box to send your transport a SendRequest for all
queued items waiting to be sent, however the cause slot of the SendRequest
request argument is set to 'periodic.
Converting an E-Mail Address to an Internet Address 22
If you are implementing a new e-mail transport that communicates with another
e-mail system, you may need to convert e-mail addresses from that system to
Internet-compatible addresses. The transport method NormalizeAddress allows
you to do this. You pass it a name reference containing an e-mail address, and it
returns a string containing an Internet-compatible e-mail address.
To register a new e-mail system so that it shows up on e-mail pickers throughout
the system and to register a conversion for Internet addresses, use the function
RegEmailSystem.
Receiving Data 22
The Out Box sends the ReceiveRequest message to your transport to request
the transport to receive items. If your transport supports receiving data, you must
define this method to receive it. For a complete description of the
ReceiveRequest method, see “ReceiveRequest” (page 19-32) in Newton
Programmer’s Reference.
The ReceiveRequest method takes one parameter, a frame containing a cause
slot whose value is a symbol.

[p. 22-10]
Some transports may ignore the ReceiveRequest message, since they receive
data continuously. Others may use this message as a trigger to initiate a connection.
You can choose to comply with or ignore any request to receive, depending on the
communication resources available and their status. If you choose to comply, the
ReceiveRequest method should establish a connection and begin receiving by
whatever means the transport uses to communicate. For example, many transports
use the Endpoint interface to establish and operate a connection. After receiving the
item, you should call the transport method NewFromItem to copy it into a
standard item frame used by the In/Out Box. Finally, you must call
ItemCompleted to write the item to the In Box.
If your transport creates virtual binary objects, you must use the method
GetDefaultOwnerStore to determine on which store to create them.
Note
The body slot within every received item must have a class slot
to identify its data class. Data objects received from other Newton
devices always have a class slot. For data received from other
systems, your transport must assign a meaningful class to the
item.body object. ◆
Deferring Reception of the Item Data 22
Some transports might want to download just part of an item initially, such as its
title, then download the actual item data when a user requests it. For example, upon
connection an e-mail transport might download just the titles of messages or other
data objects. When the user attempts to view one of these items in the In Box, the
transport then downloads the body of the item from the remote host.
This feature is accomplished by the use of the cause slot in the parameter passed
to the ReceiveRequest method, and by the use of a remote slot in the item frame.
If a transport initially downloads just a part of each item, such as its title, it must
insert a slot called remote, whose value is true in the item frame of those items.
This slot serves as a flag to tell the In/Out Box that the body of the item is stored
remotely and has not yet been downloaded.
When the user attempts to view one of these items in the In Box, the In Box sees
the remote slot, and sends the transport the ReceiveRequest message with the
'remote cause. This alerts the transport to download the body of the item from
the remote host. If the user selected multiple remote items for downloading, you
must use the ItemRequest method to retrieve subsequent requested items and
download them. Keep calling ItemRequest until it returns nil, which signals
that there are no more items to retrieve.

[p. 22-11]
After downloading all the remote data, you must refresh the In Box view, so the
items are updated. To do so, send the Refresh message to the application
identified by the ownerApp slot in the transport, like this:
ownerApp:Refresh();
Note
In Newton OS version 2.0, the ownerApp slot in the transport
must first be set up by using the NTK platform file function
kSetupOwnerAppFunc in the transport InstallScript
method. ◆
To delete partially downloaded (remote) items from the In Box, send the
RemoveTempItems message to the application identified by the ownerApp slot
in the transport, like this:
ownerApp:RemoveTempItems(transportSym);
// then refresh the in box view
ownerApp:Refresh();
Typically, after disconnecting, transports that handle remote items delete those
items from the In Box that the user has not chosen to fully download. Also, you
must send the Refresh message following RemoveTempItems.
Setting the timeStamp Slot of an Item 22
The timeStamp slot of the item frame holds the time that an item was submitted
to the In/Out Box. This slot is ordinarily set by the In/Out Box when an item is
received or submitted for sending. Many transports won’t need to do anything
special, but some transports must set this slot themselves. Such transports include
those that receive data that contains internal information about when an item was
sent, and where the time the item was sent typically differs from the time it was
received by the transport.
For example, this applies to most e-mail transports. Typically an e-mail message is
sent by a user to a mail system where it waits to be downloaded by a client transport
running on a Newton device. The time the item was originally sent always differs
from the time the item is eventually received by the Newton transport.
In this case, your transport will need to set the item.timeStamp slot to the time
the original mail was sent. You must decode this information however it is stored in
the mail message and set it in the item.timeStamp slot before you call the
ItemCompleted method. The timeStamp slot must contain the time in the
same format as returned by the Time function; that is, the number of minutes since
midnight, January 1, 1904.
If your transport sets the timeStamp slot, the In/Out Box does not override it.

[p. 22-12]
Handling Requests When the Transport Is Active 22
While the transport is actively sending or receiving data in the background, the user
might request another send or receive operation from the In/Out Box. One way to
handle such requests is to queue them up and append them to the current communication transaction or to start another connection when the transport is finished.
You can use the transport method QueueRequest to queue up requests for
sending or receiving, if the transport already has an active communication session
in progress. Call QueueRequest from the SendRequest or ReceiveRequest
method, whichever one you receive as a result of a user request.
Depending on how you call it, you can make QueueRequest append the new
request to a request in progress or start another connection when the current
request is finished. To append the new request to one in progress, for the first
parameter, specify the request frame of a request already in progress. A request
frame is the frame passed to SendRequest or ReceiveRequest to begin the
request in progress. The second parameter is the new request frame.
The following is an example of a SendRequest method in which
QueueRequest is called to append the new request to the one in progress.
// SendRequest method
func (newRequest)
begin
if status <> 'idle then // check if I’m active
// append to current request
:QueueRequest(currentRequest, newRequest);
else
// do a normal send here
end,
When a new request is appended to an in-progress request, items from the new
request are returned from the ItemRequest method after all items from the
in-progress request are exhausted. In this way, new items are sent as part of the
current communication session.
To queue a new request so that the transport finishes its current transaction before
beginning a new one, specify a symbol for the first parameter of QueueRequest.
The symbol should be the name of a method that you want the system to call when
the transport state returns to idle. Usually this is another SendRequest or
ReceiveRequest method. The following is an example of a SendRequest
method in which QueueRequest is called to defer a new request until the
transport returns to the idle state.

[p. 22-13]
// SendRequest method
func (newRequest)
begin
if status <> 'idle then // check if I’m active
// wait for idle and then call SendRequest again
:QueueRequest('SendRequest, newRequest);
else
// do a normal send here
end,
Canceling an Operation 22
The system sends the CancelRequest message to the transport when the user
cancels the current transaction or for other reasons, such as when the system wants
to turn off. This method must be defined by all transports.
When a transport receives this message, it must terminate the communication
operation as soon as possible.
The CancelRequest method should return non-nil if it is OK to turn off power
immediately after this method returns, or nil if it is not OK to turn off power
immediately. In the latter case, the system waits until your transport returns to the
idle state before turning off. This allows you to send an asynchronous cancel
request to your communication endpoint, for example, and still return immediately
from the CancelRequest method. When you receive the callback message from
your endpoint cancel request confirming cancellation, use the SetStatusDialog
method to set the transport status to idle to alert the system that it is OK to turn off.
Obtaining an Item Frame 22
The system sends the NewItem message to the transport to obtain a new item
frame to make a new In/Out Box entry.
This method is supplied by the protoTransport, but should be overridden by
your transport to fill in extra values your transport uses. If you override this
method, you must first call the inherited NewItem method, as shown in the
example below. The item frame returned by the NewItem method should contain
default values for your transport.
The item frame returned by the default method supplied in protoTransport is
not yet a soup entry. The item.category slot is initialized to the appSymbol
slot in your transport. For more information on the item frame, see the section
“Item Frame” beginning on page 22-2.
The NewItem message is sent to your transport during both send and receive
operations. When the user sends an item, the system sends the NewItem message
to the transport to create a new In/Out Box entry before opening a routing slip

[p. 22-14]
for the item. This allows the transport an opportunity to add its own slots to the
item frame.
Most transports will want to add a fromRef slot to the item frame. This slot must
contain a name reference that identifies the sender. This information is usually
extracted from the sender’s current owner card, or persona. You shouldn’t just use
the value of GetUserConfig('currentPersona) because it is simply an alias
to a names file entry. Instead, construct a name reference from this value. For example:
persona := GetUserConfig('currentPersona);
dataDef := GetDataDefs(addressingClass);
fromRef := dataDef:MakeNameRef(persona,addressingClass);
Most transports will want to extract and send only the needed information from the
fromRef name reference. For example, an e-mail transport would typically just
extract the sender name and e-mail address from the name reference and send them
as strings. One method of name reference data definitions that you can use to
extract useful information from a name card includes GetRoutingInfo. Here is
an example of using this method:
// extract just routing info using GetRoutingInfo
routeInfo:= datadef:GetRoutingInfo(fromRef);
// returns an array like this:
[{name: "Chris Smith", email: "cbsmith@apple.test.com"}]
The GetRoutingInfo method returns an array of at least one frame that has at
least a name slot containing a string. Depending on the addressingClass slot
passed to the GetDataDefs function, the returned frame also contains other
information particular to the type of address used for the transport. In the example
above, the frame also contains an email slot with an e-mail address.
If you want to add other slots to the fromRef frame, you can either define your
own name reference data definition and override the method
GetItemRoutingFrame (called by GetRoutingInfo), or add the slots you
want to the fromRef frame by extracting them from the original name reference
with the Get method. For example:
// use Get to extract info from certain slots
fromRef.myInfo := dataDef:Get(fromRef,'myInfo,nil);
Note that a sender may have multiple e-mail addresses and the transport should set
the e-mail address in the fromRef frame to the one that is appropriate to itself. For
example, for an internet e-mail transport, you would typically set the fromRef

[p. 22-15]
e-mail address to the sender’s internet address. Here’s an example of code that sets
the appropriate e-mail address in the fromRef object:
owner:=ResolveEntryAlias(GetUserConfig('currentPersona));
if owner and GetRoot().cardfile then begin
addrs := GetRoot().cardfile:BcEmailAddress(owner,
['|string.email.internet|]);
if addrs then
fromRef := clone(addrs[0]);
end
You can find a description of BcEmailAddress and other similar functions that
extract information from Names soup entries in “Names Functions and Methods”
(page 16-5) in Newton Programmer’s Reference.
If, instead of extracting the address and sending it as a string, your transport sends
addressing information as a frame, like the beam transport, you must remove any
soup entry aliases from the name reference before it is transmitted. You can do
this by using the name reference data definition method PrepareForRouting,
as follows:
// strip the aliases from a name ref
fromRef := datadef:PrepareForRouting(fromRef);
In general, however, you should not send all the information in a user’s persona
with a message, since it can include personal or confidential information such as
credit card numbers.
For more information about name references and the methods of name reference
data definitions, see the section “Creating a Name Reference” beginning on
page 21-27, and “Name References” (page 5-1) in Newton Programmer’s
Reference.
The following is an example of how to override the NewItem method during a
send operation to add a fromRef slot:
// a sample overridden NewItem method
mytransport.NewItem := func(context) begin
// first call inherited method to get default frame
local item := inherited:NewItem(context);
// get sender info and insert fromRef slot
local persona:= GetUserConfig('currentPersona);
local dataDef := GetDataDefs(addressingClass);

[p. 22-16]
if dataDef then
begin
item.fromRef := dataDef:MakeNameRef(persona,
addressingClass);
// add other slots or extract routing info here
end;
item;
end;
During a receive operation, the transport itself must invoke the NewFromItem
method to get a new In/Out Box item frame. This method copies most slots from
the received item to the new In/Out Box item frame. Additionally, it inserts the
destAppSymbol slot value (if included) in the received frame into the appSymbol
slot in the new frame.
Finally, the transport should call ItemCompleted to register the item in the In
Box (see the following section).
Completion and Logging 22
After your transport finishes processing an item (either sending or receiving, with
or without errors), you must send the transport the message ItemCompleted.
This method must be used when an item is altered in any way. It performs several
operations, including setting the state and error status of the item; sending the
ItemCompletionScript callback message to the application; handling error
conditions; and saving, logging, or deleting the item, depending on the logging
preferences.
Send the ItemCompleted message only after your transport has completely
processed an item. If you send this message before you know that the item was
delivered successfully, for example, there’s a possibility that the item will be lost.
If ItemCompleted was called as the result of an error, it calls HandleError to
translate the error code and notify the user. If you want to perform your own error
notification, you can override the HandleError method.
Note that the ItemCompleted method in protoTransport sends the
ItemCompletionScript callback message to the application only if the item
contains a completionScript slot that is set to true. You must set this slot
if you want the callback message to be sent. For more information on
ItemCompletionScript see Newton Programmer’s Reference (page 18-33).
To perform logging, ItemCompleted sends your transport the message
MakeLogEntry, passing a log entry to which you can add slots. The
protoTransport object includes a default MakeLogEntry method, but you
should override this method to add transport-specific slots to the log entry.
The default method simply adds a title slot to the log entry. The
GetItemTitle transport method is called to get the title.

[p. 22-17]
Storing Transport Preferences and Configuration Information 22
Transports can store user-configurable preferences and other configuration
information. Typically, you store several chunks of data that correspond to
individual preferences or other kinds of configuration information that you want to
save for your transport. You must use the transport methods GetConfig and
SetConfig to retrieve and set configuration information for your transport.
Default preferences for a transport are set by the defaultConfiguration slot
in the transport object. This slot holds a frame containing values that correspond to
items in a preferences slip that lets the user set preferences for your transport. For
more information about displaying a preferences slip to the user, see the section
“Providing a Preferences Template” beginning on page 22-33.
If you don’t want to use this preferences dialog or the setting of the
defaultConfiguration slot in protoTransport, override the initial
setting by creating your own default preferences frame and including it in the
defaultConfiguration slot of your transport object. Note that you can’t
use a _proto slot in the default frame since the contents of the
defaultConfiguration slot are stored in a soup and _proto slots can’t be
stored in soup entries.
Extending the In/Out Box Interface 22
Your transport can extend the In/Out Box interface if items the transport handles
can be viewed in the In/Out Box. You can add additional actions to the In/Out Box
Tag picker in the In/Out Box. The In/Out Box Tag picker is displayed when the
user taps the Tag button in the In/Out Box, as shown here:
The In/Out Box Tag picker includes only the Put Away and Log items by default.
You can add other transport-dependent items by implementing the
GetTransportScripts method. For example, the picker shown above includes
Reply and Forward items added by an e-mail transport to let the user perform those
operations on e-mail directly in the In/Out Box.
When the user taps the Tag button, the system sends your transport the
GetTransportScripts message, if you’ve implemented it. This method must
return an array of frames that describe new items to be added to the In/Out Box Tag
picker. The array is exactly the same as the routeScripts array that adds items
Tag button
In/Out Box
Tag picker

[p. 22-18]
to the Action picker in an application. Here is an example of a return value that
adds two items to the picker:
[ {title: "Reply", // name of action
icon: ROM_RouteReply, // picker icon
// called if action selected
RouteScript: func(target, targetView) begin ... end,
},
{title: "Forward", // name of action
icon: ROM_RouteForward, // picker icon
// called if action selected
RouteScript: func(target, targetView) begin ... end,
} ]
The RouteScript slot contains a method that is called if the user selects that
item from the picker. Alternatively, in the RouteScript slot you can specify a
symbol identifying a transport method, and then supply your transport symbol in
another slot named appSymbol.
For more detailed information about the items in the array, see the section
“Providing Application-Specific Routing Actions” beginning on page 21-22.
For the icon slot of each frame in the array, you can specify an icon that appears
next to the name of the action in the picker. There are standard bitmaps available in
the ROM for the following actions:
■ reply, ROM_RouteReply
■ forward, ROM_RouteForward
■ add sender to the Names application, ROM_RouteAddSender
■ copy text to Notes application, ROM_RoutePasteText
If you are adding one of these actions, use the indicated magic pointer constant for
the standard bitmap, to keep the interface consistent among transports.
Also, when the user taps the Tag button, the system sends your transport the
CanPutAway message, if you’ve implemented it. This method allows your
transport to add a put away option for the item to the Put Away picker. This hook
allows a transport to put away items that could not otherwise be put away.
Remember that applications (or transports) that need to put away items must
implement the PutAwayScript method.
Whenever an item belonging to your transport is displayed in the In/Out Box, the
In/Out Box also sends your transport the IOBoxExtensions message. This hook
lets your transport add functionality to items in the In/Out Box by adding to the list
of view definitions available for an item.

[p. 22-19]
Application Messages 22
Applications can send messages directly to a single transport or to all transports by
using the TransportNotify global function. This mechanism serves as a
general way for applications to communicate with transports. Here is an example
of using this function:
TransportNotify('_all,'AppOpened,[appSymbol])
The In/Out Box uses this mechanism to send three different messages to transports:
AppOpened, AppClosed, and AppInFront. The AppOpened message notifies
the transport that an application has opened and is interested in data from the
transport. The In/Out Box sends this message to all transports when it opens. This
method is not defined by default in protoTransport since it’s transport-specific.
If you want to respond to the AppOpened message, you must define this method in
your transport.
This message is designed to support applications that might poll for data, such as a
pager. For example, when the application is open, it can notify the transport with
this message so that the transport can poll more frequently (and use more power)
than when the application is closed. Another use might be for an application to
notify a transport that automatically makes a connection whenever the application
is open.
The AppClosed message notifies the transport that an application has closed. The
In/Out Box sends this message to all transports when it closes. Again, this method
is not defined by default in protoTransport since there is no default action—
it’s transport-specific. If you want to respond to the AppClosed message, you
must define this method in your transport.
Note that more than one application can be open at a time in the system. If you
want your transport to do something like disconnect when it receives this message,
keep track of how many times it’s received the AppOpened message and don’t
actually disconnect until it receives the same number of AppClosed messages.
The AppInFront message notifies the transport of a change in the frontmost
status of an application—either the application is no longer frontmost, or it now is.
The In/Out Box sends this message to all transports when another application is
opened in front of the In/Out Box view, or when the In/Out Box view is brought to
the front. Note that the AppInFront message is not sent when an application is
opened or closed, so you need to check for the AppOpened and AppClosed
messages to catch those occurrences.
Again, this method is not defined by default in protoTransport since there is
no default action—it’s transport-specific. If you want to respond to the AppInFront
message, you must define this method in your transport. Not that this method is
used only in special circumstances and is not needed by most transports.

[p. 22-20]
Error Handling 22
The default exception handling method implemented by protoTransport is
HandleThrow, which catches and handles exceptions resulting from any supplied
transport methods such as SendRequest and ReceiveRequest. You must
provide your own exception handler for any methods that you define, or you can
pass them to HandleThrow, as follows:
try begin
... // do something
Throw();
onException |evt.ex| do
:HandleThrow();
end
When handling an exception, HandleThrow first calls IgnoreError to give
your transport a chance to screen out benign errors. If IgnoreError returns
true, HandleThrow returns nil and stops.
Assuming the error is not rejected by IgnoreError, HandleThrow next checks
to see if an item is currently being processed. If so, it sends your transport the
ItemCompleted message and returns true. Note that ItemCompleted calls
HandleError to display an error alert to the user. If no item is currently being
processed, HandleThrow sends the HandleError message itself to display an
error alert.
The HandleError method calls TranslateError to give your transport a
chance to translate an error code into an error message that can be displayed to the
user. If your transport can’t translate the error (for example, because it’s a
system-defined error) you should simply call the inherited TranslateError
method, which handles system-defined errors.
Power-Off Handling 22
The protoTransport object registers a power-off handler with the system
whenever the transport is not in the idle state. If the system is about to power off,
this power-off handler sends the transport the PowerOffCheck message.
The default PowerOffCheck method in protoTransport displays a slip
asking the user to confirm that it is OK to break the connection. Then, when the
power is about to be turned off, the system sends the transport the
CancelRequest message and waits until the transport is idle before turning the
power off.
You can override the default PowerOffCheck method if you wish.
There is also a power-on handler that sends a CancelRequest message to the
transport when the system turns on after shutting down unexpectedly while
the transport is active.

[p. 22-21]
Providing a Status Template 22
A status template for a transport is based on the proto protoStatusTemplate.
The status template displays status information to the user. A transport should
generally display a status view whenever it is sent the ReceiveRequest or
SendRequest messages.
You probably won’t need to create your own status template. The protoTransport
is defined with a default status template named statusTemplate (based on
protoStatusTemplate), which includes six predefined subtypes, described in
Table 22-1 and shown in Figure 22-1. Each subtype consists of a set of child views
that are added to the base status view. The base status view includes a transport
icon and a close box, to which different child views are added, depending on the
specified subtype name.
Table 22-1 Status view subtypes
Subtype name Important values Description
vStatus statusText (top string) A view that incorporates a status line.
This is the default subview created by
SetStatusDialog.
vStatusTitle statusText (top string),
titleText (lower string)
A view that incorporates a status line and
a line for the item’s title.
vConfirm statusText (top string),
primary (lower-button text
and method: {text:
string, script:
function}), secondary
(upper-button text and
method: {text: string,
script: function})
A view that has space for three lines of
text, and two buttons. This view is
suitable for situations where the user
must choose between two options.
vProgress statusText (top string),
titleText (lower string),
progress (integer,
percentage completed)
A view that incorporates status and title
lines, as well as a dog-eared page image
that fills from top to bottom, based on the
progress of the transfer.
vGauge statusText (top string),
titleText (lower string),
gauge (integer, percentage
completed)
A view that incorporates status and title
lines, as well as a horizontal gauge that
fills from left to right, based on the
progress of the transfer.
vBarber statusText (top string),
titleText (lower string),
barber (set to true)
A view that incorporates status and title
lines, as well as a horizontal barber
pole-like image that can be made to
appear to move from left to right.

[p. 22-22]
Figure 22-1 Status view subtypes
Each child view included in a subtype has one important value that controls the
appearance of that child element. For example, the vProgress subtype consists of
three child views that have these important values: statusText (the string
displayed at the top of the view), titleText (the string displayed at the bottom of
the view), and progress (an integer indicating the percentage of the page that
should be shown filled with black). The important values for each subtype appear in
Table 22-1. This information is necessary for use in the SetStatusDialog method.
A transport specifies the use of a subtype in the status view by passing the subtype
name in the name parameter to the SetStatusDialog transport method.
Transports can dynamically switch from one status subtype to another without
closing the status view, and can easily update the contents of the status view as well
(for example, updating the progress indicator).
vStatus
vStatusTitle
vProgress
vGauge
vConfirm
vBarber

[p. 22-23]
Using this set of predefined status templates gives all transports a similar user
interface and matches the use of other status views throughout the system.
For more detailed information on protoStatusTemplate and the predefined
subtypes, refer to Chapter 17, “Additional System Services.”
Controlling the Status View 22
Your transport should display a status view to the user whenever it is engaged in
a lengthy activity such as sending or receiving data. In general, this means you
must display a status view as part of the processing you do whenever you receive
a SendRequest or ReceiveRequest message that results in the transmission
of data.
To display a status view, use the transport method SetStatusDialog. If the
autoStatus slot of the transport preferences frame is true, the status view
opens automatically when you send the SetStatusDialog message with a
status other than 'idle as the first parameter. If the status view is already open,
SetStatusDialog updates the status view with the new status information you
pass to it. If autoStatus is nil, the status view does not open because the user
has set a preference that it not be shown.
Here is an example of how to use the SetStatusDialog method:
:SetStatusDialog('Connecting, 'vStatus, "Looking for host...");
The SetStatusDialog method takes three parameters. The first is a symbol
indicating what the new transport status is. This is typically one of the slots in
the dialogStatusMsgs frame, such as 'Connecting, or 'Idle. The
second parameter is the name of the status subtype you want to use. You can
specify one of the built-in subtypes described in the previous section, or the
name of a custom subtype that you have constructed. (You specify the value of
the name slot in the subtype template.) For information on constructing
custom protoStatusTemplate view subtypes, see Chapter 17, “Additional
System Services.”
The third parameter is typically a frame that contains one or more slots of values.
Each slot corresponds to a single child view within the subtype you are using, and
it sets the value of that child view. A slot name is the value of the name slot in the
child view you are setting, and the value is whatever important value that type of
view uses. The slot names and the expected values for the predefined status
subtypes are listed in the “Important values” column in Table 22-1.
The following examples show how you’d use the SetStatusDialog method to
set the different status subtypes to create the status views shown in Figure 22-1.

[p. 22-24]
// vStatus subtype
:SetStatusDialog('Connecting, 'vStatus, "Looking for host...");
// vStatusTitle subtype
:SetStatusDialog('Connecting, 'vStatusTitle, {statusText: "Connecting
to host...", titleText: "Data set 4"});
// vConfirm subtype
:SetStatusDialog('Confirming, 'vConfirm, {statusText: "The host has a
new data set for you. Do you want to receive it now?",
secondary:{text:"Receive Data Set", script: func() ... },
primary:{text:"Disconnect Now", script: func() ... }});
// vProgress subtype
:SetStatusDialog('Sending, 'vProgress, {statusText: "Sending data
set...", titleText: "Data set 4", progress:40});
// vGauge subtype
:SetStatusDialog('Sending, 'vGauge, {statusText: "Sending data
set...", titleText: "Data set 4", gauge:40});
// vBarber subtype
:SetStatusDialog('Sending, 'vBarber, {statusText: "Sending data
set...", titleText:"Data set 4", barber:true});
Once the status view is open, each time you call SetStatusDialog, the system
closes and reopens all its child views. This is fairly fast, but if you just want to
update a progress indicator that is already visible in the subtypes vProgress,
vGauge, or vBarber, you can use the alternate method UpdateIndicator.
This protoStatusTemplate method updates the progress indicator child of the
status view: the page image for the vProgress subtype, the horizontal bar for the
vGauge subtype, and animation of the barber pole for the vBarber subtype.
For example, you’d use UpdateIndicator to update the vGauge subtype
as follows:
statusDialog:UpdateIndicator({name:'vGauge, values:{gauge: 50,}});
Note that the frame of data you pass to UpdateIndicator consists of two slots,
name and values, that hold the name of the subtype and the value(s) you want to
set, respectively. The values slot is specified just like the values parameter to
SetStatusDialog.
Also, note that UpdateIndicator is a method of protoStatusTemplate,
and you need to send this message to the open status view. A reference to the open
status view is stored in the statusDialog slot of the transport frame, so you can
send the message to the value of that slot, as shown above.

[p. 22-25]
The vBarber subtype shows a barber pole-like image, but it doesn’t animate
automatically. To make it appear to move, use the UpdateIndicator method in
a ViewIdleScript method, as shown here:
// create the initial vBarber status view
:SetStatusDialog('Sending, 'vBarber, {statusText: "Sending data
set...", titleText:"Data set 1", barber:true});
...
// set up the status view data frame
statusDialog.barberValueFrame:={name:'vBarber,values:{barber:true}};
...
// set up the idle script
statusDialog.ViewIdleScript:= func()
begin
:UpdateIndicator(barberValueFrame); // spin the barber
return 500; // idle for 0.5 seconds
end;
...
// start the idler
statusDialog:Setupidle(500);
If the autoStatus slot of the transport preferences frame is true, the status
view closes automatically when you send the SetStatusDialog message with
'idle as the first parameter.
You can force the status view to close manually by sending the transport the
message CloseStatusDialog. However, the next time you send the message
SetStatusDialog with a state other than 'idle as the first parameter, the
dialog reopens.
Providing a Routing Information Template 22
When viewing an item in the In/Out Box, the user can tap the transport icon to the
left of the item title to display a view that gives routing information about the item.
For example, for a fax item, the fax phone number is displayed; for a mail item, the
e-mail header is shown. Figure 22-2 (page 22-26) shows an example of a routing
information view.
You should create a template for a routing information view for your transport,
using protoTransportHeader. If you don’t specify a header view, your
transport uses the default view, which displays the item title, the transport icon and
name, and the item’s size in the In/Out Box soup (the first three elements in the
picture above).

[p. 22-26]
Figure 22-2 Routing information view
In your transport object, store a reference to your routing information template in
the transportInfoForm slot.
To add your own information to the routing information view, you can supply a
BuildText method. From BuildText, call the AddText method for each
additional line of text you want to add below the existing elements. Alternatively,
you can add child views to the routing information view.
If you do add additional lines or views to the routing information view that cause it
to increase in height, you must also set the addedHeight slot in the routing
information view or in your BuildText method (or anywhere before the inherited
ViewSetupFormScript method is called). In this slot, specify the number of
pixels by which you are increasing the height of the view.
The header view may include editable fields. If the user changes something in an
editable field, you probably want to know about it so that you can save the new
information or perform other operations. The InfoChanged message is provided
for this purpose. This message is sent to whatever object you designate when the
header view is closed.
Providing a Routing Slip Template 22
A transport uses a routing slip when sending an item in order to get all the information necessary to transmit the item. Since the user interface for the routing slip is
provided by the transport, the application does not need to know anything about
what is required to send the item.
Tap
transport
icon next to
Routing
information
view is

[p. 22-27]
Store a reference to your routing slip template in the routingSlip slot in your
transport object.
Use the protoFullRouteSlip template, described in the following section, to
create a routing slip.
One additional proto for use in routing slips is described in the section “Using
protoAddressPicker” (page 22-31).
Using protoFullRouteSlip 22
This routing slip proto already includes most of the elements required in a routing
slip. Figure 22-3 shows an example of this proto. For a complete description of the
slots and methods in this proto, see “protoFullRouteSlip” (page 19-38) in Newton
Programmer’s Reference.
Figure 22-3 protoFullRouteSlip view
The transport name and stamp icon in the upper-right corner of the routing slip are
automatically supplied. They are based on the transport.actionTitle and
transport.icon slots.
The format picker child in protoFullRouteSlip provides the picker list for
choosing among multiple formats. The current format is initially displayed. The
picker provides for opening an auxiliary view if one is associated with the current
format. This child view uses the currentFormat slot in the item (the
fields.currentFormat slot in the routing slip), a list of routing formats
compatible with the item, and the activeFormat slot in the routing slip to set up
the picker with the correct choices. These slots are set up by the system.
When the user picks another format, the activeFormat slot is updated, which
changes the format choice shown next to the label. Additionally, the
SetDefaultFormat message is sent to the application, and currentFormat in
Sender pop-up
Format picker
Send button
Cancel button
(Appears only if there are multiple formats)
This is a picker if there are multiple
transports in the group

[p. 22-28]
the item is updated. The format picker also sends the SetupItem message to the
format itself. If the format contains an auxForm slot, the view specified in the
auxForm slot opens when the format is selected.
The sender pop-up child view allows the sender of the item to select a different
owner persona or worksite from a picker, which might affect how the owner’s name
and address appear and how the item is sent. For example, if you choose a worksite
location with a different area code from your company worksite, and send a fax to
your company, the system automatically inserts a “1” and the company area code
before the phone number, which it wouldn’t do if you told the system you were at a
location in that area code.
The default owner name (or persona as it is sometimes called) shown by this picker
is the one corresponding to the last-used owner name for a routing operation. The
default worksite for the owner is the one corresponding to the last worksite used for
a routing operation, or the setting of the home location in the Time Zones
application (whichever was done last). Note that additional owner names and
worksites can be created by users in the Owner Info application.
The Send button child in protoFullRouteSlip provides the button that
actually sends the item to the Out Box, and can also activate the transport. When
tapped, the button may display a picker with the choices “Now” and “Later,” or it
may immediately send the item now or later. Its operation depends on the user
preference setting of the nowOrLater slot in the preferences configuration frame
described in Table 19-1 (page 19-7) in Newton Programmer’s Reference, and on
the return value of the transport ConnectionDetect method, which can force
the button to send now or later without displaying a picker.
The Send button also handles submitting multiple items to the Out Box when the
user has selected many entries from an overview. If the user has selected multiple
items but the transport cannot handle cursors (the allowBodyCursors transport
slot is nil), the system sends the transport the VerifyRoutingInfo method.
This method allows the transport to modify the individual items, if necessary.
When only a single item (not a multiple-item target object) is submitted to the Out
Box, VerifyRoutingInfo is not called. In this case, if you need to modify the
item before it is sent, you can do this in the routing slip method PrepareToSend.
The function of the Send button is to submit the contents of the fields slot in the
routing slip to the Out Box. (The fields slot holds the item being routed and
other information about it.) After the item is submitted, the Out Box sends the
transport the SendRequest message to alert it that an item is waiting to be sent. If
the cause slot in the request argument to SendRequest is set to 'submit, this
indicates the user chose to send the item later from the Send button. If the cause
slot is 'item, this indicates the user chose to send the item immediately.
Additionally, the connect slot in the item contains a Boolean value indicating if
the user chose to send the item now (true) or later (nil).

[p. 22-29]
The name of the current transport appears in the upper-right corner of the
protoFullRouteSlip view. If that transport belongs to a group, the transport
name is actually a picker, from which the user can choose any of the other
transports in the group. The picker is displayed only if there is more than one
transport that belongs to the group. If the user changes the transport, the system
closes and reopens the routing slip for the current target item, since the routing slip
may be different for a different transport. Before the routing slip is closed, it is sent
the TransportChanged message. This allows the routing slip to take such
necessary action as alerting the user that addressing information might be lost as a
result of changing transports. For more information on grouped transports, see the
section “Grouping Transports” beginning on page 22-7.
Besides the supplied elements, your transport needs to add additional
transport-specific elements to the routing slip view. For example, transports are
responsible for adding the views that occupy the middle of the envelope area, to
obtain routing or addressing information for the item. And transports typically add
other elements to the area below the envelope. Figure 22-4 shows what a complete
routing slip might look like, after you add transport-specific items.
Figure 22-4 Complete routing slip
The middle of the envelope portion of a routing slip template typically includes a
view that gathers and displays recipient information for the item being sent. You’ll
probably want to use the protoAddressPicker to allow the user to choose
recipients for the item. For details on how to use this proto, see the section “Using
protoAddressPicker” beginning on page 22-31.
protoAddressPicker

[p. 22-30]
Positioning Elements in the Lower Portion of the Routing Slip 22
The height of the lower portion of the routing slip is controlled by the
bottomIndent slot. Placing your own user interface elements in this portion of
the routing slip is complicated by the fact that the format picker may or may not be
inserted by the system. It is included only if there is more than one format for the
item. Also, the system performs animation on the routing slip, changing the
location of the bottom bounds.
Any user interface elements you add to this portion of the routing slip must be
positioned relative to the bottom of the slip dynamically, at run time. You can
determine the position of the bottom of the slip by calling the routing slip method
BottomOfSlip. An alternative method of positioning elements dynamically is to
make them sibling bottom-relative to the last child of the routing slip proto, which
is the Send button.
Note that only the first child element you add needs to follow these rules.
Additional elements can be positioned sibling-relative to it.
Using Owner Information 22
The protoFullRouteSlip view sends the OwnerInfoChanged callback
method to itself if the user changes the selection of owner name or worksite
location in the sender pop-up view. The OwnerInfoChanged method provides
the chance to update any information in the routing slip that depends on data in the
sender’s current owner card or worksite. In addition, the fromRef slot in the item
will probably need to be updated with new sender information. For more information about setting the fromRef slot, see the section “Obtaining an Item Frame”
beginning on page 22-13.
In your OwnerInfoChanged method, you can obtain any changes by checking
variables in which you are interested in the user configuration data, using the
GetUserConfig function. For example, the area code at the user’s location can
be found by using this code:
GetUserConfig('currentAreaCode);
For a list of variables in the user configuration data, see “User Configuration
Variables” (page 16-101) in Newton Programmer’s Reference.
One issue to consider when saving items in the Out Box for later transmission is
when to read the sender’s owner card and worksite information. In general, data
from the owner card should be obtained from the current persona at the time the
item is queued by the user. Such information might include the sender’s name,
return address, credit card information, and so on.
However, if you use worksite information (for example, for addressing), you may
want to wait until the item is actually transmitted to obtain the most current
information based on the user’s current worksite setting, and modify addressing

[p. 22-31]
information at that time. For example, if a user queued several fax items from
home but didn’t send them until she got to work, the area code information for
telephone numbers might need to be changed.
Using protoAddressPicker 22
This proto consists of a labeled field that you can use in the routing slip to allow
the user to choose the recipient(s) of the item being sent. The first time the user
taps on the address picker, it opens a view that displays a list of names from the
Names file, from which the user can choose one or more recipients (Figure 22-5).
Figure 22-5 protoPeoplePicker view
This view uses the protoPeoplePicker to provide the name picking facility. The
address picker is customizable so that you can substitute a name picking service
other than protoPeoplePicker by setting the _picker slot. For example, an
e-mail transport might use this facility to provide an alternate directory service.
When the user picks a name, the information is saved, and the next time the address
picker opens, it displays a small picker with the saved name and the choice “Other
Names.” The user can choose “Other Names” to reopen the protoPeoplePicker
view and select from the comprehensive list of names. Each time a new name is
selected, it is saved and added to the initial address picker list, giving the user a
convenient way to select from recently used addresses, as shown in Figure 22-6.
The address picker remembers the last eight names selected.

[p. 22-32]
Figure 22-6 Address picker with remembered names
The Intelligent Assistant also interacts with the address picker. If the user invokes a
routing action such as “fax Bob” with the Intelligent Assistant, the Intelligent
Assistant sets up the address picker with a list of alternatives from the Names file,
as shown in Figure 22-7.
Figure 22-7 Address picker set up by Intelligent Assistant
The protoAddressPicker uses name references to refer to individual names. A
name reference is a frame that contains a soup entry or an alias to a soup entry,
usually from the Names soup, hence the term name reference. The system includes
built-in data definitions that can access name references and has associated view
definitions that can display the information stored in or referenced by a name
reference. The built-in data definitions and view definitions are registered under
subclasses of the symbol 'nameRef. For more information about name references,
see “Name References” (page 5-1) in Newton Programmer’s Reference.

[p. 22-33]
Most transports can use the built-in name reference data and view definitions to
handle and display name references. For example, one place you might need to use
these is if you need to build a string representing the address or addresses chosen in
the protoAddressPicker. The selected slot of the protoAddressPicker
contains an array of name references for the names selected by the user in the picker.
You can use the name reference data definition method GetRoutingTitle to
return a string representing all the selected addresses, truncated to the length you
specify. Alternately, you can use the transport method GetNameText to do the
same thing.
Providing a Preferences Template 22
Transport preferences are accessed and changed from the information button in the
In/Out Box. (The information button is the small button with an “i” in it.) Each
transport with a preferences view is listed in the information picker, as shown in
Figure 22-8.
Figure 22-8 Information picker and preferences view
To make a preferences view for a transport, create a template with a prototype of
protoTransportPrefs. In your transport object, store a reference to your
preferences view template in the preferencesForm slot. When the information
picker is displayed, it automatically includes an item for each transport that has a
preferences template registered in the transport’s preferencesForm slot.
Each transport may add its own preferences view for configuring any options that
apply to that transport. Some common options include
■ enable/disable logging
■ deferred/immediate send
■ enable/disable listening
Information picker Preferences view

[p. 22-34]
■ default folders for new and read or sent items
■ show/hide status and progress dialogs
The protoTransportPrefs proto provides a dialog containing the preferences
items shown in Figure 22-9.
Figure 22-9 protoTransportPrefs view
You can selectively remove any of the elements shown above by setting the
corresponding slot to nil in the protoTransportPrefs view. To include
additional items in your preferences view, add child views to the
protoTransportPrefs view. The default child elements positioned in the center
of the view are added from the bottom up and are justified relative to the bottom of
the preferences view or to the top of their preceding sibling view. To add other
child elements, increase the height of the view and add your elements above the
existing ones, except for the title.
The protoTransportPrefs template also automatically checks your transport
and displays or hides the In/Out Box preference elements. If your transport does
not contain a SendRequest method, the Out Box preference element is not
displayed; if your transport does not contain a ReceiveRequest method, the In
Box preference element is not displayed. If the latter element is missing, the Out
Box element is automatically drawn at the bottom of the preferences view.
Controlled by 'silentPrefs slot
Controlled by 'sendPrefs slot
Controlled by 'outboxPrefs slot
Controlled by 'inboxPrefs slot
Controlled by 'infoPrefs slot

[p. 22-35]
For example, the built-in Print transport uses the protoTransportPrefs proto
for its preferences view. Since the ReceiveRequest method does not exist in
the Print transport, the In Box preference element is not displayed, as shown in
Figure 22-10.
Figure 22-10 Print preferences
The Info button is included in the protoTransportPrefs template so you can
give the user access to About and Help views for the transport. The button is built
from the standard protoInfoButton proto. To include items on the Info picker,
you must provide handler methods in the infoPrefs slot of your transport
preferences view. The protoTransportPrefs template includes a handler for
the “Help” item that displays the system help book, open to the routing section.
You’ll need to override this method if you want to provide your own help information.
You can add custom items to the Info picker by supplying GenInfoAuxItems
and DoInfoAux methods in the infoPrefs frame. For more information about
these methods and how the Info button works, see “protoInfoButton” (page 6-10)
in Newton Programmer’s Reference.
The defaultConfiguration slot in the protoTransport holds the initial
preferences associated with the transport. This slot is set up by default with a frame
holding an initial selection of preferences items. The child views of the
protoTransportPrefs proto are designed to manipulate the slots in this frame.
If you want to override the default preferences frame, you need to construct an
identical one with different values. You can’t use a _proto slot in your default
frame since the contents of the defaultConfiguration slot are stored in a
soup and _proto slots can’t be stored in soup entries.

[p. 22-36]
Summary of the Transport Interface 22
Constants 22
ROM_RouteMailIcon // bitmap for mail group icon
ROM_RoutePrintIcon // bitmap for print group icon
ROM_RouteFaxIcon // bitmap for fax group icon
ROM_RouteBeamIcon // bitmap for beam group icon
ROM_RouteReply // bitmap for reply action icon
ROM_RouteForward // bitmap for forward action icon
ROM_RouteAddSender // bitmap for add sender to Names icon
ROM_RoutePasteText // bitmap for copy text to Notes icon
Protos 22
protoTransport 22
myTransport := {
_proto: protoTransport, // proto transport object
appSymbol: symbol, // transport symbol
title: string, // transport name
dataTypes: array, // symbols for routing types supported
actionTitle: string, // name of transport action
icon: bitmapFrame, // transport icon
group: symbol, // transport group symbol
groupTitle: string, // group name
groupIcon: bitmapFrame, // group icon
routingSlip: viewTemplate, // routing slip template
transportInfoForm: viewTemplate, // routing info template
preferencesForm: viewTemplate, // preferences template
statusTemplate: viewTemplate, // status template
statusDialog: view, // status view
modalStatus: Boolean, // modal status dialogs?
dialogStatusMsgs: frame, // status strings
status: symbol, // current status
addressingClass: symbol, // name reference symbol
addressSymbols: array, // don’t translate e-mail classes
allowBodyCursors: Boolean, // allow cursors in body slot?
defaultConfiguration: frame, // user preferences defaults
AppClosed: function, // notifies transport of app closing

[p. 22-37]
AppInFront: function, // notifies transport of change in
app frontmost status
AppOpened: function, // notifies transport of app opening
CancelRequest: function, // cancels in-progress operation
CanPutAway: function, // put away hook for transport
CheckOutbox: function, // invokes SendRequest operation
CloseStatusDialog: function, // closes status dialog
ConnectionDetect: function, // force send now or later
GetConfig: function, // returns a prefs value
GetDefaultOwnerStore: function, // returns default store
GetFolderName: function, // gets folder name for item
GetFromText: function, // hook to supply item sender
GetItemInfo: function, // returns item to or from info
GetItemStateString: function, // returns item status string
GetItemTime: function, // returns item time stamp info
GetItemTitle: function, // returns item title
GetNameText: function, // returns name string from namerefs
GetStatusString: function, // returns transport status
GetTitleInfoShape: function, // returns info shape
GetToText: function, // hook to supply item recipient(s)
GetTransportScripts: function,// extends In/Out Box actions
HandleError: function, // displays error alert
HandleThrow: function, // handles exceptions
IgnoreError: function, // screens errors
InstallScript: function, // notification of installation
IOBoxExtensions: function, // extends In/Out Box view defs
IsInItem: function, // is item in the In or Out Box?
IsLogItem: function, // has item been logged?
ItemCompleted: function, // processes an item
ItemDeleted: function, // called when item is deleted
ItemDuplicated: function, // called when item is duplicated
ItemPutAway: function, // called after item is put away
ItemRequest: function, // gets next queued item
MakeLogEntry: function, // makes log entry
MissingTarget: function, // notification of missing target
NewFromItem: function, // gets item frame for received data
NewItem: function, // gets new item frame
NormalizeAddress: function, // translates e-mail address
PowerOffCheck: function, // notification of power-off
QueueRequest: function, // queues item for later handling
ReceiveRequest: function, // receives data
SendRequest: function, // sends data
SetConfig: function, // sets a prefs value
SetStatusDialog: function, // opens/updates status dialog

[p. 22-38]
TranslateError: function, // returns a string translation
VerifyRoutingInfo: function, // called on send of multiple
// item target that is being split
...
}
protoTransportHeader 22
aHeader := {
_proto: protoTransportHeader, // proto header object
transport: frame, // transport object
target: frame, // target object
addedHeight: integer, // height you’re adding to header
context: view, // view to notify with InfoChanged msg
changed: Boolean, // user changed a field?
BuildText: function, // builds additional header lines
AddText: function, // adds lines to header
InfoChanged: function, // notifies view of changed field
...
}
protoFullRouteSlip 22
aFullRoutingSlip := {
_proto: protoFullRouteSlip, // proto full routing slip
viewJustify: integer, // viewJustify flags
envelopeHeight: integer, // height of envelope portion
envelopeWidth: integer, // width of envelope portion
bottomIndent: integer, // height of lower portion
fields: frame, // item frame
target: frame, // target object
activeFormat: frame, // currently selected format
transport: frame, // transport object
formatPicker: frame, // the format picker child view
sendButton: frame, // the send button child view
BottomOfSlip: function, // returns bottom of slip
FormatChanged: function, // notifies slip of new format
OwnerInfoChanged: function, // notifies slip of new sender
PrepareToSend: function, // notifies slip when item is sent
ContinueSend: function, // continues send process
TransportChanged: function, // notifies of transport change
...
}

[p. 22-39]
protoAddressPicker 22
anAddressPicker := {
_proto: protoAddressPicker, // address picker
viewBounds: boundsFrame, // location and size
text: string, // picker label
otherText: string, // last item (pops up people picker)
selected: array, // name refs to be initially selected
alternatives: array, // name refs to be shown in picker
class: symbol, // name ref data def class
_picker: viewTemplate, // picker for other addresses
...
}
protoTransportPrefs 22
myTransportPrefs := {
_proto: protoTransportPrefs, // transport prefs proto
viewBounds: boundsFrame, // location and size
title: string, // transport name
appSymbol: symbol, // transport appSymbol
silentPrefs: frame, // controls checkbox element in prefs
sendPrefs: frame, // controls send element in prefs
outboxPrefs: frame, // controls out box prefs element
inboxPrefs: frame, // controls in box prefs element
infoPrefs: frame, // defines more info button choices
...
}
Functions and Methods 22
Utility Functions 22
RegTransport(symbol, transport)
UnRegTransport(symbol)
DeleteTransport(symbol)
GetCurrentFormat(item)
GetGroupTransport(groupSymbol)
QuietSendAll(transportSym) // platform file function
ownerApp:Refresh()
ownerApp:RemoveTempItems(transportSym)

About the Endpoint Interface 23-1
