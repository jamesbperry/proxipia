# Newton Programmer's Guide 2.0, Chapter 21: Routing Interface

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 21-1]
This chapter describes the Routing interface in Newton system software. The
Routing interface allows applications to send, receive, and perform other operations
on data, such as deleting or duplicating. The Routing interface provides a common
user interface mechanism that all applications should use to provide routing services.
You should read this chapter if your application needs to provide routing services
to the user. This chapter describes how to
■ route items through the Out Box using transport-supplied actions
■ route items using application-supplied actions
■ receive incoming items through the In Box
■ support viewing items in the In/Out Box
About Routing 21
Routing is a term that describes nearly any action taken on a piece of data. Some
typical routing actions include printing, faxing, mailing, beaming (infrared
communication), deleting, and duplicating. In addition to system-supplied routing
services, applications can implement their own routing actions that operate on data.
Routing also describes the process of receiving data through the In Box.
The Routing interface provides the link between an application and the In/Out Box
for sending and receiving data using transports. The Routing interface also
provides a standard mechanism for an application to make available its own routing
actions that do not use transports, such as deleting and duplicating.
The In/Out Box 21
The In/Out Box is a central repository for incoming and outgoing data handled by
the Routing and Transport interfaces. The In/Out Box application is accessed
through the In Box or Out Box icons in the Extras Drawer. The user can tap either
icon to open the In/Out Box to view and operate on its contents. Once it’s open, the

[p. 21-2]
user can switch between the In Box and the Out Box by tapping radio buttons in
the application.
When open, the In/Out Box displays either the In Box, containing incoming items,
or the Out Box, containing outgoing items. The user can choose to sort items in
both the boxes in various ways, such as by date, transport type, or status. A transport
is a type of communication service such as fax, e-mail, or beam. Figure 21-1 shows
the In Box and Out Box overviews where the items are sorted by transport type.
Figure 21-1 In Box and Out Box overviews
The In/Out Box uses the Transport interface internally to perform its operations.
The In Box 21
Incoming data items are received into the In Box and stored there. For example, the
user may receive beamed items, e-mail, or fax messages. Many kinds of In Box
items can be viewed in the In Box and then put away into another application residing
on the Newton device. For example, the user may receive an e-mail message, read
it in the In Box, and then put it away into the Notes application. The act of putting
away an item transfers it to the selected application. The user can optionally delete
the item from the In Box at the same time.
The In Box also supports an automatic “put away” feature. An application can
register to automatically receive items designated for it. In this case, as soon as the

[p. 21-3]
In Box receives such an item, it is automatically transferred from the In Box to the
application, without user intervention. For example, incoming stock quotes from a
wireless modem could be automatically transferred to a stock tracking application.
The In Box itself also supports routing certain items. For example, you can read
incoming e-mail, reply to it, print it, or fax it directly from within the In Box.
The Out Box 21
Outgoing data items are stored in the Out Box until a physical connection is
available or until the user chooses to transmit the items. For example, the user may
fax and e-mail several items while aboard an airplane. These items are stored in the
Out Box until the user reaches a destination, connects the Newton to a phone line,
and sends the items.
While items are stored in the Out Box, most can be viewed, some can be edited,
and routing or addressing information can be changed. For example, you can add
more recipients to an e-mail message or change a fax number.
Individual transports can support automatic connection features. For example, the
transport could be configured to automatically connect and send items at a certain
time each day.
The Out Box itself also supports routing actions. Items in the Out Box can be sent
through other transports directly from there. For example, if a fax is queued to
send, the user can also print it from the Out Box.
Action Picker 21
Routing actions are accessed in an application from the Action button—the small
envelope icon. When the user taps this button, a picker (pop-up menu) listing
routing actions appears, as shown in Figure 21-2. These routing actions apply to
the current target object. The target object typically consists of one or more
selected items or the data in a view, such as the current note in the Notes application.
Usually this corresponds to a soup entry or to multiple soup entries.
Figure 21-2 Action picker
Action picker
Action button

[p. 21-4]
In the user interface of your application, the Action button should be positioned
differently, depending on how your application displays individual items. If your
application can have more than one selectable item on the screen at a time (like
Notes), the Action button should be attached to the top of the view it will act on.
For example, each note in the Notes application has its own Action button, which
applies just to that note. If your application displays only one data item at a time,
the Action button must be on the status bar at the bottom of the screen.
You can add an Action button to the user interface of your application by adding a
view based on the protoActionButton proto. This proto contains the
functionality to create and pop up the picker.
The picker displayed when a user taps the Action button lists the routing actions
available for the particular type of data selected. There are two kinds of routing
actions that can appear on the Action picker:
■ routing actions that correspond to transports installed in the Newton device
■ application-defined actions that do not use the Out Box and a transport to
perform the routing operation, such as Delete and Duplicate
Transport-based actions that support the type of data being routed are shown at the
top of the Action picker. Application-defined routing actions appear at the bottom
of the picker, below a separator line.
Note that the first action listed in the Action picker has the name of the target item
appended to it (for example, “Print Note”). The Action picker obtains the name of
the item from the appObject slot. Most applications define this slot in their base
view. It holds an array of two strings, the singular and plural forms of the name of
the item (for example, ["Entry", "Entries"]).
The system builds the list of routing actions dynamically, at the time the Action
button is tapped. This allows all applications to take advantage of new transports
that are added to the system at any time. Applications and transports need know
nothing about each other; the Routing interface acts as the bridge, creating the
picker at run time.
Applications don’t specify that particular transports be included on the picker.
Instead, applications enable transports based on the class of data to route and the
types of formats available for that data class: for example, view formats (for printing
and faxing), frame formats (for beaming), text formats (for e-mail), and so on.
Here’s a summary of the main steps that occur when the user taps the Action button:
1. The system obtains the target by sending the GetTargetInfo message to the
Action button view, and then determines the class of the target.
2. Using the class of the target, the system builds a list of routing formats that can
handle that class of data by looking them up in the view definition registry using
the GetRouteFormats function. Note that only routing formats are included
in the list; other view definitions are ignored.

[p. 21-5]
3. Using the list of formats, the system builds a list of transports that can handle at
least one of the data types supported by any of the formats. The matching
transports are shown on the Action picker. Application-defined actions such as
delete or duplicate are also added to the picker.
4. If the user chooses a transport-based action from the picker, the system sends
the SetupItem message to the current (last-used) format for that transport and
the data type being routed. Then the routing slip is opened, where the user can
supply addressing information and confirm the routing action. If the user
switches formats from among those available, the SetupItem message is sent
to the new format.
5. If the user chooses an application-defined action from the picker, the system
sends the Action button view the message defined by the application for that
action (in the RouteScript slot of the routeScripts frame).
The following section describes routing formats in more detail and explains how
they’re used to determine what transport-based routing actions appear on the
Action picker. The steps in this summary are explained in greater detail in the
section “Providing Transport-Based Routing Actions” beginning on page 21-9.
Routing Formats 21
To implement the sending of data using the Routing interface and a transport, an
application uses one or more routing formats that specify how data is to be formatted
when it is routed. A routing format is a frame specifying items such as the title of
the format, a unique identifying symbol, the type of data the format handles, and
other information controlling how the data is handled. Some types of routing
formats, such as print formats, are view templates that contain child views that lay
out the data being printed. Other types of routing formats, such as frame formats,
simply control how a frame of data is sent; these have no visual representation.
Here is an example of a routing format frame:
{_proto: protoPrintFormat,// based on this proto
title: "Two-column", // name of format
symbol: '|twoColumnFormat:SIG|, // format id
// construct child views that do the actual layout
ViewSetupChildrenScript: func() begin ... end,
// handle multiple pages
PrintNextPageScript: func() begin ... end,
...}
The dataTypes slot in the format indicates the types of data handled by the
format. This slot and the class of the data object being routed are used to determine

[p. 21-6]
which transports show up in the Action picker. The system builds a list of all
routing formats registered under the symbol matching the class of the object being
routed. This list contains all the formats that can be used with that class of object.
Remember that the class of a frame object is simply the value of the class slot in
the frame. So, to route a frame, it must have a class slot that contains a value
corresponding to one of the classes under which routing formats are registered. For
more details about registering routing formats, see the section “Registering Routing
Formats” beginning on page 21-16.
Each transport installed in the system contains a dataTypes array that indicates
the data types it can handle, for example, ['text, 'frame]. For the item being
routed, the Action picker lists every transport whose dataTypes slot includes one
of the types specified by the dataTypes slots of the routing formats associated
with that item. This selection mechanism is illustrated in Figure 21-3.
For more information about transports, see Chapter 22, “Transport Interface.”
Figure 21-3 Transport selection mechanism for action picker
Once the user chooses a transport from the Action picker, the routing slip for that
transport is displayed. All the routing formats that support the class of data being
routed and are handled by that transport are listed in the format picker in the routing
slip, as shown in Figure 21-4. The last used format for that transport in that
application is set as the current format; if no last format is found, the first format
found is used.
If there is an auxiliary view associated with a format, it is opened automatically
when that format is selected. For more details on auxiliary views, see “Displaying
an Auxiliary View” (page 21-15).
{
class: foo,
 ..
}
{foo: {
 Fmat1:{dataTypes:['view],
 ...},
 Fmat2:{dataTypes:['view],
 ...},
 Fmat3:{dataTypes:['frame],
 ...}}
baz: {
 FmatB1:{dataTypes:['view],
 ...}},
...
}
[Fax:{dataTypes:['view],
...},
Print:{dataTypes:['view],
...},
Mail1:{dataTypes:['text],
...},
Mail2:{dataTypes:
['frame,'text], ...},
...
]
Routed object Routing formats in view definition registry Installed transports
Resulting Action picker lists the
transports Fax, Print, and Mail2

[p. 21-7]
Figure 21-4 Format picker in routing slip
The built-in applications and transports support routing of the basic data types
listed in Table 21-1. Other data types may be defined by applications, but only
those transports aware of them can use them. If you do create a custom data type,
you must append your developer signature to make it unique.
Typically, an application defines multiple routing formats to allow routing that uses
different types of transports. For example, an application might define one 'frame
format, one 'text format, and two 'view formats.
An application may make use of built-in routing formats and other routing formats
that have been registered in the system, if the application sends data of the class
handled by those formats. But typically an application registers unique formats of
its own that are custom designed for its own data.
1 This column lists the built-in transports that support each of the routing data types. Note
that this information is firmware-dependent. All Newton devices may not have all these
transports built in, and some devices may have additional transports not listed here.
Table 21-1 Routing data types
Data type Description
Built-in
transport support1
'view Data is exported in page-by-page views for
operations such as printing and faxing.
print, fax
'frame Data is exported as a NewtonScript frame. beam
'text Data is exported as a string. mail
'binary Data is exported as a binary object. not applicable
Format Picker

[p. 21-8]
You must register all routing formats that you define with the system, usually in
your application part InstallScript function. Registration is discussed in the
section “Registering Routing Formats” beginning on page 21-16.
Current Format 21
The routing system maintains a “current format,” which is the last routing format
used by your application for a specific transport, or the first routing format
available otherwise. The current format sets the format picker in the routing slip the
next time the user chooses to route an item using the same transport.
The current format is saved in a slot in the application base view. It is your
responsibility to save this information to a soup if you want to preserve it. For more
information, see the section “Getting and Setting the Current Format” (page 21-11).
Routing Compatibility 21
The Routing interface described in this chapter is entirely new in system software
2.0. The previous Routing interface, documented in the original edition of Newton
Programmer’s Guide, is obsolete, but still supported for compatibility with older
applications. Do not use the old Routing interface, as it will not be supported in
future system software versions.
Note that if a Newton 1.x application that includes the routing capability is run
under system software version 2.0, the names of routing actions in the Action
pickers may appear slightly differently than they do under Newton 1.x because of
the way the picker is constructed in Newton 2.0.
Also, note that custom transports designed using the Transport interface will not be
available to Newton 1.x applications.
Print Formats 21
In the Newton 1.x system, print formats have left and right default margins of
60 pixels. In Newton 2.0, the default margins are 0. In Newton 2.0, you must let the
print format set up its own view bounds and design its child views to be positioned
relative to their parent’s bounds. In other words, do not modify the viewBounds
and viewJustify slots of the print format.
Using Routing 21
This section describes how to use the Routing interface to perform these specific tasks:
■ provide transport-based routing actions
■ provide application-specific routing actions

[p. 21-9]
■ send items programmatically
■ receive items
■ allow items to be viewed in the In/Out Box
Providing Transport-Based Routing Actions 21
Here’s a summary of the minimum things you need to do to support routing by the
Action button in an application:
■ Include the Action button in your application (or in individual views) by adding
a view based on the protoActionButton proto.
■ Supply a GetTargetInfo method in your application (or in individual views)
or ensure that the target and targetView slots are set up correctly with the
target object and target view, so the system can determine what is being routed.
■ Ensure that the target data object has a meaningful class (for frame objects, this
is the class slot). The data class is used to determine the appropriate formats,
and thus transports, available to an item.
■ Create one or more routing formats, using one of the routing format protos. Give
your formats unique symbol and title slots, and supply the SetupItem
method, if necessary. View formats may need a PrintNextPageScript
method for multiple pages, and may need a FormatInitScript method if
much preparation must be done before printing or faxing. Text formats may
need a TextScript method.
■ Register your routing formats in the application part InstallScript function
and unregister them in the RemoveScript function.
To support routing through transports, your application uses one or more routing
formats. These may be custom formats registered by your application or other
formats built into the system or installed separately. For more information about
routing formats, see the section “Routing Formats” beginning on page 21-5. There
are some prototype formats built into the system that you must use to create your
own formats:
■ To create a format for routing a 'view data type, use the
protoPrintFormat; see “Creating a Print Format” (page 21-18).
■ To create a format for routing 'frame and 'text data types, use the
protoFrameFormat; see “Creating a Frame Format” (page 21-21).
■ To create a new kind of format for data types other than 'view or 'frame, you
can use the protoRoutingFormat; see “Creating a New Type of Format”
(page 21-22).
The following sections describe the more detailed aspects of supporting transportbased routing.

[p. 21-10]
Getting and Verifying the Target Object 21
When the user first taps the Action button, but before a choice is made from the
picker, the Routing interface sends the Action button view the GetTargetInfo
message, passing the symbol 'routing as a parameter. The purpose of this
message is to get the target object to be routed and the target view in which it
resides. Usually, these items are stored in slots named target and targetView
in your application. If you set up and use such slots in your views, you don’t need
to implement the GetTargetInfo method because this is a root view method
that is found by inheritance. The root view method simply looks for the slots
target and targetView, starting from the receiver of the message, which is the
Action button view. It returns these slots in a frame called the target information
frame. If you don’t use these slots in your views, you’ll need to implement the
GetTargetInfo method to return them.
You’ll need to implement the GetTargetInfo method if the user has selected
multiple items to route. In this case, you’ll need to construct a single object that
encapsulates the multiple items selected for routing, because the target must be a
single object and it can’t be a standard cursor. In your GetTargetInfo method
you can use the function CreateTargetCursor to create a multiple-item target
object from the selected items.
Note
In most cases the target object is a frame. In some cases you
might want to route a nonframe object such as a string or binary.
The Routing interface supports nonframe target objects; however,
other system services such as Filing may require target objects
that are frames, so you may not be able to use the same target
with them. Note also that nonframe target objects must have a
meaningful class for use with the Routing interface. ◆
Once the user chooses a transport-based routing action from the Action picker, the
system creates a new item frame containing some default slots and values for the
target item. This is done by means of the transport method NewItem. One slot that
is initialized by NewItem is the appSymbol slot of the item frame. The value for
this slot is obtained from the appSymbol slot of the application doing the routing
(through inheritance from the Action button view).
Then, just before the routing slip is opened, the Routing interface sends the
message VerifyRoutingInfo to the view identified by the appSymbol slot in
the item frame. This is normally your application base view. However, if you are
doing routing from a view created by BuildContext, for example, the
appSymbol slot might be missing because such views don’t automatically include
this slot. You must include an appSymbol slot in such a view, if you need to use
the VerifyRoutingInfo message, since the appSymbol slot determines where
this message is sent.

[p. 21-11]
The VerifyRoutingInfo method is passed two parameters, the target
information frame obtained by GetTargetInfo, and the partially initialized item
frame obtained from NewItem. The VerifyRoutingInfo method allows you a
chance to verify or change the target item before the routing slip is opened.
Normally you would return the same target frame that was passed in, possibly
modified. To cancel the routing operation, you can return nil from this method.
Note that the system sends the VerifyRoutingInfo message only if it is implemented by your application; otherwise, the routing operation continues without it.
If multiple items are being routed, the target object (constructed by
CreateTargeCursor) encapsulates them all. In your VerifyRoutingInfo
method, you can use the function GetTargetCursor to return a cursor to
navigate the items. Then you can iterate through the cursor using the cursor
methods Entry, Next, and Prev, as described in Chapter 11, “Data Storage and
Retrieval.” Note that only these three cursor methods are supported for use with
cursors returned by GetTargetCursor.
Getting and Setting the Current Format 21
Next, the Routing interface sends your application base view the
GetDefaultFormat message. The purpose of this message is to get the default
format so that when the routing slip is opened, the format can be initially set to the
default. Normally, the default format for a particular transport is simply the last
format used with that transport from that application. This information is stored in
the lastFormats slot of your application base view. Unless you want to do
something special, you don’t need to implement the GetDefaultFormat method
because this is a root view method that is found by inheritance. The root view
method simply gets the default format symbol from the lastFormats slot.
The format can be changed by the user, or by the system (if no last format is found,
the default is set to the first one that is found). When the format is changed, the
Routing interface sends your application base view the SetDefaultFormat
message. The purpose of this message is to store the default format symbol for later
use. Normally, this is stored in the lastFormats slot in the application base
view. Unless you want to do something special, you don’t need to implement the
SetDefaultFormat method because this is a root view method that is found by
inheritance. The root view method simply sets the new format symbol in the
lastFormats slot of your application base view.
The lastFormats frame contains a slot for each transport that has been used
from your application. Whenever a transport is selected, the system first checks
your application for the lastFormats frame and for a slot within that frame
named with the symbol of the transport being used. If the slot is found, it contains
the symbol of the last format used by that transport. Then the system searches for a
format whose symbol slot matches it.

[p. 21-12]
If your application does not have a lastFormats slot, or if a matching format
is not found (the format was unregistered), the first format found becomes the
current format.
It is your responsibility to save the lastFormats frame to a soup if you want to
maintain it, since this information is cleared on a system reset or if your application
is uninstalled.
Supplying the Target Object 21
Next, the Routing interface sends the SetupItem message to the current format.
This message informs the format that it is selected and an item is being routed. The
SetupItem method is passed two parameters: a partially initialized item frame,
and a target information frame, as returned by GetTargetInfo. The item frame
is obtained from the transport method NewItem, which creates a new Out Box
item frame containing some default slots and values. This is the frame that is to be
stored in the Out Box. It must be filled in with the data object being sent.
The target information frame contains two important slots, target and
targetView, which define the data object to be routed and the view that contains
it, respectively. The SetupItem method must set the body slot of the item frame
to the value contained in the target slot of the target information frame. This fills
in the item frame with the actual data to be sent.
You are not required to provide a SetupItem method in routing formats since this
method is defined in the routing format protos. The SetupItem method defined in
the protos simply assigns the target slot in the target information frame to the
body slot of the item frame. You can override this method if you want to perform
additional operations and still call the inherited SetupItem method. Note that
there’s a potential problem with not copying the target object. If the object is
viewable and editable and the user edits the object in the Out Box, that potentially
changes the original object stored by the application, since there are potentially not
two separate objects, but two pointers to the same object.
If you want to modify the body slot of the item in some way, you should supply
your own SetupItem method instead of calling the inherited version. Then
in your own SetupItem method, clone the target slot of the target information
frame into the body slot of the item frame.
When sending data to another Newton device (for example, by beaming) it’s a
good idea to ensure that the sent object contains a version slot (inside the
item.body frame) that holds the current version of your application. This will help
to reduce compatibility problems in future versions of your application. If the data
format changes, your application can easily identify older and newer data formats.

[p. 21-13]
Storing an Alias to the Target Object 21
When there is a single target object, if there is not enough storage space, or the
target object is larger than a specified size, you can specify that an alias to the
target object, rather than the target object itself, be stored in the item.body slot.
This can be a soup entry alias or you can implement your own alias handling. You
enable the storing of an alias by setting the storeAlias slot in the routing format
frame to true. Additionally, you can specify a maximum size limit for target
objects by setting the sizeLimit slot in the routing format frame. If any target
object is larger than the size specified in this slot, and storeAlias is also true,
an alias to the target object is stored in the item.body slot. To store every target
as an alias, set sizeLimit to 0.
The default SetupItem method provided in the routing format protos reads the
storeAlias slot and performs the appropriate operations if this slot is true;
otherwise, it assigns the actual target object to the item.body slot, as usual. If an
alias to the target object is stored in the item.body slot, the routing interface also
sets the item.needsResolve slot to true, to signal that the body slot contains
an alias that needs to be resolved.
When it’s time to send an item, the format ResolveBody method is used to resolve
an alias before the item is sent. The item won’t be sent until the alias is resolved
(ResolveBody returns a non-nil value), since there’s no point in sending an alias.
If an alias to an item is stored, the item can still be viewed and operated upon in the
In/Out Box, just like any other item.
Note that there are some potential problems if an alias to the target object is stored.
If the target entry resides on a card store, and the card is removed before the item is
actually sent from the Out Box, the alias cannot be resolved and the send operation
on that item will fail. No matter where the original object resides, even if it is simply
deleted, the send operation on that item will fail. Therefore, whenever an alias is
stored, the user is warned by an alert slip explaining that the original item must be
available when the routed item is actually sent. You can set the routing format slot
showMessage to nil to prevent the warning message from being displayed.
Another problem with storing an alias is that the alias is just a pointer to the
original data. For example, say the user faxes a note and chooses to send it later,
and you store an alias to the note in the Out Box. Then the user opens the fax item
in the Out Box and changes the note. This actually changes the original note in the
Notes application, since the alias is a pointer to the original soup entry. Similarly, if
the user changed the original note before the fax was sent, then the fax text would
be changed without the user being aware of it.
Most target objects are soup entries, for which the routing format protos can handle
the operations of determining the object size, making an alias, and resolving the
alias when needed. However, in some cases, you may want to route objects that are
not soup entries. If you want to create custom aliases to such objects, you must

[p. 21-14]
override the routing format methods that handle the alias operations: TargetSize,
MakeBodyAlias, and ResolveBody.
The TargetSize method must determine the size of the target object passed to it.
The default method does this for soup entries, but you must override it and do it
yourself for other kinds of objects. The size of the object is used to determine if the
object is greater than the size specified by the sizeLimit slot in the routing
format, or greater than the available space on the store. If either of these conditions
is true, an alias is created for the object.
Storing Multiple Items 21
You may want to send multiple items in one routing operation. This allows you to
use a single routing slip to address several items at once, for example, if the user
selects multiple items from an overview. If you’ve constructed a multiple-item
target object for a group of items, you can specify that these items be stored as
individual items in the Out Box or that the single multiple-item target object be
stored in the Out Box. The storeCursors slot in the routing format controls this
feature, along with the transport. This feature works only if the transport
also supports it and is able to handle a multiple-item target (the transport
allowBodyCursors slot is also true). For example, the built-in beam transport
does not support the storing of a multiple-item target for multiple items, so the
storeCursors slot in the routing format is ignored for that transport.
The default value of the storeCursors slot is true.
Set the storeCursors slot to true to store a single multiple-item target object
for the items in the Out Box. When the items are sent, the cursor is resolved into its
component entries.
Set the storeCursors slot to nil to store each of the selected items as a separate
item in the Out Box. Each item can later be sent or operated on individually from
the Out Box.
Using the Built-in Overview Data Class 21
The system includes a built-in overview data class, 'newtOverview, that you can
use to simplify routing from overviews. Special formats that handle the data types
'view, 'frame, and 'text are registered under this data class. (You should not
register any other formats under the 'newtOverview class.)
At the time data is actually sent from the Out Box, these special formats handle
each item from the overview separately, looking for the first nonoverview format
registered in the system that can handle the data class of that item. At this time,
formats you have registered would be invoked separately for the individual items in
the overview selection. For example, for printing, each item would be printed on a
new page.

[p. 21-15]
If your GetTargetInfo method returns a multiple-item target object by using the
function CreateTargetCursor, you can set the class of that target object to
'newtOverview to enable this special behavior. You’d do this using code like this:
CreateTargetCursor('newtOverview, myItemArray);
There is a limitation to using the 'newtOverview data class, which is that this
data class handles data types of 'view, 'frame, and 'text only. If you want to
enable other data types, or restrict the data types to just a subset of these, you’ll
need to create your own overview data class and register formats under that class.
Note that the overview-handling code discussed here is contained in
protoRoutingFormat, so any format that you create can support this same
functionality. To use it, you must define a multiple-item data class and then register
formats under that data class.
Displaying an Auxiliary View 21
When the user chooses a format in the format picker, you may need to get
additional information from the user in the routing slip view. You can do this
by means of an auxiliary view template that you specify in the auxForm slot
of the routing format. If you specify a view template in this slot, when the format
is selected, this auxiliary view template is instantiated with the function
BuildContext and is sent an Open message.
Figure 21-5 shows an example of the auxiliary view used with the built-in Memo
format for Note stationery in the Notes application. This view gets information to
be used for the Name and Subject fields of the memo header.
Figure 21-5 Auxiliary view example
If you need access to information about the item being routed, you can access the
fields slot in the auxiliary view. The system sets the fields slot to the frame
that becomes the In/Out Box entry for the item being routed. For details on this
frame, see “Item Frame” (page 18-1) in Newton Programmer’s Reference.

[p. 21-16]
If you need to read the body slot within the fields frame, note that it might
contain an alias. In order to access it you must get the format and send it the
ResolveBody message, like this:
theFormat := GetCurrentFormat(fields);
resolvedBodySlot := theFormat:ResolveBody(fields);
The ResolveBody method returns the data in the body slot whether or not it is
referenced by an alias, so you can always use it.
You can store information you obtain from an auxiliary view in the fields frame,
preferably in the body slot (or if body contains an alias, in the entry the alias
points to). If you store data from the auxiliary view in a different slot, be sure the
slot name has your developer signature appended to avoid future slot name
conflicts.
Registering Routing Formats 21
All routing formats are specified as view definitions and are registered with the
system by means of the global function RegisterViewDef. The formats that
handle data types other than 'view are not actually views, but they are registered
as view definitions to take advantage of the central registration mechanism.
Registering formats in this way makes them available to all applications in the
system. Routing formats are specially identified in the view definition registry
because the type slot of all routing formats is set to the symbol 'routeFormat
(or 'printFormat in some ROM versions).
Register formats with the class of the object you want them to act on. Here is an
example of registering a format:
RegisterViewDef(myPrintFormat, '|myDataClass:SIG|);
This call registers the format myPrintFormat as working with data whose
class is '|myDataClass:SIG|. If the class of any target data object is
'|myDataClass:SIG|, the format myPrintFormat will be available when
that item is routed. The fact that this print format (with a 'view data type) has
been registered means that you can print and fax that class of data items. This
mechanism enables you to have separate routing formats (and thus routing actions)
for individual views, if they use different data classes for data, rather than using the
same formats (and routing actions) for all views in an application.
Typically, your application registers routing formats when it is installed, in its part
InstallScript function, and unregisters formats in its RemoveScript
function. You use the function UnRegisterViewDef to unregister routing formats.
In an application part InstallScript function, when registering your
routing formats, you must not use the Newton Toolkit function GetLayout
to obtain a reference to the routing format layout, so that you can pass it to

[p. 21-17]
RegisterViewDef. Nor should you use DefConst, or any other method
that directly references the routing format. This is because the entire
InstallScript function is passed to EnsureInternal (for application parts).
Your routing format layouts would be copied into the NewtonScript heap, wasting
precious memory.
Instead, you should use an indirect method to reference your routing format
layouts. One way is to store a reference to your routing format layouts (by using
GetLayout) in a slot in your application base view (for example,
myRoutingFormat). Then in the InstallScript function, you can reference
that slot through the expression partFrame.theForm.myRoutingFormat.
Because the reference to the layout is found at run time through an argument to
InstallScript, it is not copied into NewtonScript memory by
EnsureInternal when your application is installed.
For example, first you could store the routing format layout in an application base
view slot:
myRoutingFormat: GetLayout("MyNiceLayout");
Then in the InstallScript function, you could use code like this to register the
format:
InstallScript(partFrame)
begin
local myApp := partFrame.theForm;
...
RegisterViewDef(myApp.myRoutingFormat,
kMyMainDataClassSym);
end;
For more information about view definitions and the functions that act on them,
refer to Chapter 5, “Stationery.”
Note
If your application uses the NewtApp framework, registering
routing formats is much easier. The NewtApp framework does it
for you. All you have to do is add your formats to the
allViewDefs frame in the application base view (that is based
on the newtApplication proto). For more information, see
“Using the Required NewtApp Install and Remove Scripts”
beginning on page 4-21. ◆

[p. 21-18]
Creating a Print Format 21
You create a print format by using protoPrintFormat. This proto is required
for routing formats with a 'view data type, such as views that you would print or
fax. This proto format is actually a view template, which displays the target object
visually. The data to be displayed is laid out as child views of the
protoPrintFormat view.
Here is an example of a format based on this proto:
// in NTK you create a new layout for view formats
MyPrintFormat := {
_proto: protoPrintFormat,
symbol: '|myPrintFormat:SIG|,
title: "PrintIt",
ViewSetupChildrenScript: func() begin
// construct child views for first page here
end,
PrintNextPageScript: func() begin
nil;
// construct child views for next page here
end,
};
For more information about the slots and methods provided by this proto, see
“Routing Format Protos” (page 18-9) in Newton Programmer’s Reference.
Topics unique to protoPrintFormat are discussed in the following subsections.
Page Layout 21
The view based on the protoPrintFormat proto is automatically sized (in the
ViewSetupFormScript method) to fit the dimensions of a page on the output
device to which it is being routed. Do not change the values of the viewBounds
or viewJustify slots in the print format view.
You can increase the margins used on the page by setting the margins slot. Set
this slot to a bounds rectangle frame, like this:
{left: 25, top: 20, right: 25, bottom: 30}
Each slot in this frame is interpreted as an inset from each edge of the printable
area of the paper in pixels. You must specify only non-negative values, to make
sure that you don’t print off the page. The default value of the margins slot is
{left:0, top:0, right:0, bottom:0}.
Also, you can control the orientation of the data on the paper by setting the
orientation slot. Specify a symbol indicating whether to use the paper vertically

[p. 21-19]
in portrait mode ('portrait) or horizontally in landscape mode ('landscape).
The default value of the orientation slot is 'portrait. Your format should
always use relative view justification and/or check the actual bounds of the print
format by using the LocalBox view method. Note that you cannot change the
orientation between a series of pages being printed by a single print format.
If multiple items are being routed (as from a multiple selection in an overview), you
may want to print each item on a separate page or print the items one after another,
placing multiple items on the same page before starting a new page. You can control
this feature by setting the usesCursors slot. The default setting of this slot is nil.
If you want to lay out multiple items on a page, set the usesCursors slot of the
format to true. In this case, the target object encapsulates all the items being
routed in a single multiple-item object created by CreateTargetCursor. Your
format should call the GetTargetCursor method to return a cursor for this
object, on which you can iterate over the individual items to be routed using the
cursor methods Entry, Next, and Prev. If your format can use other print
formats, you can use the GetCursorFormat method of the
protoPrintFormat to find formats for the individual items.
If you want to lay out each item on a separate page, or if this format cannot handle
a multiple-item target object, set the usesCursors slot to nil. In this case, this
format is invoked multiple times, once for each item being routed, and each item
begins on a separate page.
Printing and Faxing 21
When an item in the Out Box is actually printed or faxed using your print format,
the view represented by the print format is instantiated and drawn to the output
device. As when any view is instantiated, the system sends the print format view
standard messages and also routing-specific messages. For optimal printing
performance, and to avoid timing out a fax connection, you need to be aware of the
sequence of events and know which operations are time-critical.
Here is the sequence of events during a printing or faxing operation:
1. The transport sends the print format the FormatInitScript message, to give
you an opportunity to perform initialization operations. You must perform any
lengthy initialization operations in this method, before the transport connection
is made. You can store initialized data in self. For more information about
using FormatInitScript, see Newton Programmer’s Reference.
2. For sending a fax only, the transport sends the print format the CountPages
message. If you can determine the number of pages in the fax ahead of time, you
should override this method in your print format and have it return the number
of pages (not including the cover page). If you don’t override this message, the
transport opens the print format view in an offscreen window and performs steps
3, 4, and 6, below, to go through each page so it can count the number of pages.

[p. 21-20]
Then the print format view is closed. Note that the ViewShowScript and
ViewDrawScript messages are not sent to the view. This takes a lot of time
for the transport to determine the number of pages, so if you can, override the
CountPages method with one of your own.
3. The transport instantiates the print format view and sends it the
ViewSetupFormScript message. Depending on certain factors, the transport
connection might be made at the beginning of this step or in step 4. You can rely
only on the connection being made sometime after step 2.
4. The transport sends the ViewSetupChildrenScript message to the print
format view, then the child views are instantiated (and sent the standard view
messages), and finally the transport sends the ViewSetupDoneScript and
ViewShowScript messages to the view.
5. The transport draws the print format view and sends the ViewDrawScript
message to the view. Note that each child view on the page is also drawn and sent
the ViewDrawScript message, in hierarchical order. The page might be printed
or faxed in “bands” (sections), so this step may repeat several times for the page.
If you need to draw something in your ViewDrawScript method, you can call
the view method GetDrawBox to determine the band that is currently being
drawn. Then you can draw just those shapes that are necessary for the current
band. The transport does not draw any views or shapes outside the current band.
Any shapes extending outside the current band are automatically clipped.
IMPORTANT
The ViewDrawScript message is sent at a time-critical point
in a fax operation. It is imperative that you do as little work as
possible in the ViewDrawScript method. ▲
6. The transport sends the PrintNextPageScript message to the print format
view. If your print format handles more than a single page of data, you must
define the PrintNextPageScript method in your print format. The transport
sends this message each time it reaches the end of a page, to allow you to
construct the next page of data. While there is more data to route, this method
should return a non-nil value; in that case, the printing process continues
with the next page at step 4. When there is no more data to route, the
PrintNextPageScript method should return nil; in that case the printing
process ends and the connection is closed.
You set up the child views containing the data for the first page in the
ViewSetupChildrenScript method of your print format. Typically, you do
this by setting the value of the stepChildren array. Don’t forget to call the
inherited method (inherited:?ViewSetupChildrenScript) so that the
proto behavior is preserved.

[p. 21-21]
The PrintNextPageScript method should construct the view for the next page
of data so that the message self:Dirty() shows the view. Typically, you do this
by keeping track of what data has been routed so far. When the format receives this
message, you select a new set of child views representing the next page of data to
send. Then you call the view method RedoChildren, which closes and then
reopens the child views. This method also causes the transport to send your print
format view the ViewSetupChildrenScript message again.
Note that in the PrintNextPageScript method, you can also change the
content of child views on the current page. For example, you might want to change
the content of a text field. To do this, use the SetValue function to pass in a new
value for the view content, like this:
SetValue(myParagraphView, 'text, newRichString);
When faxing, it’s best not to perform lengthy operations in the
PrintNextPageScript method, since the connection stays open between
pages. However, this is less time critical than the ViewDrawScript method. If
possible, execute lengthy operations in the FormatInitScript method, which
is called just once before the connection is opened.
If you need to create any custom shapes to be drawn on the page by the
ViewDrawScript method, create the shapes in the FormatInitScript
method. Alternatively, you can create shapes at compile time, if they are static.
Because of fax connection time-out issues, minimize shape creation in the
ViewDrawScript method, as shape creation takes too much time and the
connection might time out as a result.
Creating a Frame Format 21
You create a frame format by using protoFrameFormat. This is the standard
format for routing objects with 'frame or 'text data types, such as for beaming
and e-mail. To enable these types of transports for your data, you must register at least
one format based on this proto. Here is an example of a format based on this proto:
MyFrameFormat := {
_proto: protoFrameFormat,
symbol: '|myFrameFormat:SIG|,
title: "No comments",
SetupItem: func(item, targetInfoFrame) begin
local myData := clone(myTargetInfo.target);
RemoveSlot(myData, 'comments); // remove some stuff
item.body := myData;
// this item.body is not a soup entry.
// if it MIGHT be a soup entry, call
// inherited:SetupItem(item, targetInfoFrame)

[p. 21-22]
// which takes targetInfoFrame.target and makes an
// alias, if appropriate
end,
TextScript: func(item,target) begin . . . end,
...
};
Note that one application can have multiple frame formats. You would simply
supply a different SetupItem method for the different formats (as well as unique
symbol and title slots), to construct the item frame differently.
If your frame format doesn’t support the 'text data type, you should override the
dataTypes slot and set it to ['frame].
For routing formats that support the 'text data type, you must override the
default TextScript method that obtains the string data, if there are no data
definitions for the data that contain their own TextScript method.
For more information about the slots and methods provided by this proto, see
“Routing Format Protos” (page 18-9) in Newton Programmer’s Reference.
Creating a New Type of Format 21
You create a new type of routing format by using protoRoutingFormat. This is
the base routing format, which serves as a proto for the other routing format protos.
Here is an example of a format based on this proto:
MyNewFormat := {
_proto: protoRoutingformat,
dataTypes: ['binary],
symbol: '|myFormat:SIG|,
title: "Custom",
SetupItem: func(item, targetInfoFrame) begin
call kMyFunkySetup with (item, targetInfoFrame);
end,
...
};
For more information about the slots and methods provided by this proto, see
“Routing Format Protos” (page 18-9) in Newton Programmer’s Reference.
Providing Application-Specific Routing Actions 21
First, to provide the Action button in the user interface of your application, you
must include a view based on the protoActionButton proto. For details, see
protoActionButton (page 18-7) in Newton Programmer’s Reference.

[p. 21-23]
Your application can provide internal application-defined actions, such as deleting
and duplicating, that do not use the Out Box and a transport to perform the routing
operation. These routing actions appear at the bottom of the Action picker.
You define these routing actions by providing a slot named routeScripts in
your application. The Action button searches its own context for the first
routeScripts slot that it finds. Usually you define routeScripts in the base
view of your application. That way, all child views can find it by inheritance. But if
you want to have different routing actions active for different views, you can define
a routeScripts slot in each child view definition, where it will override the one
in the base view.
Alternatively, instead of defining an array of application-specific routing actions in
the routeScripts slot, you may want to build the array dynamically. To do this,
you can override the root view method GetRouteScripts, which is used by the
Routing interface to obtain the routeScripts array from your application. The
default version of this method simply returns the contents of the routeScripts
slot to the Routing interface. In the GetRouteScripts method, build and return
an array like one you would define in the routeScripts slot.
If you provide a routeScripts slot, it must contain an array of frames, one for
each routing action item, that look like this:
{title: "MyAction", // name of action
icon: GetPictAsBits("MyActionIcon",nil), // picker icon
RouteScript: 'MyActionFunc, // called if action selected
// other slots and methods you need
...}
To include a separator line in the Action picker’s list of application-specific routing
actions, include the symbol 'pickSeparator in the routeScripts array
between the two items you want to separate. Alternatively, you can include a nil
value to include a separator line.
For delete and duplicate actions, there are bitmaps available in ROM that you can
use as icons. For the icon slot of a delete action, you can specify the magic
pointer constant ROM_RouteDeleteIcon. For the icon slot of a duplicate
action, you can specify the magic pointer constant ROM_RouteDuplicateIcon.
If your application registers view definitions with the system, note that each view
definition can define its own routeScripts array. The routing action items that
apply to the individual view definition are added below those that apply to the
whole application in the Action picker. See the following section for more
information about specifying routeScripts in stationery.

[p. 21-24]
Performing the Routing Action 21
The important slot in each frame in the routeScripts array is the
RouteScript slot. This slot contains either a symbol identifying a method, or a
function directly, that is called if the user chooses this action from the Action
picker. This function is where you perform the routing action. The function you
define is passed two parameters, target and targetView, which define the data object
to be routed and the view that contains it, respectively.
The two values, target and targetView, are obtained from your application by the
Routing interface. As soon as the Action button is first tapped, the Routing interface
sends the Action button view the GetTargetInfo message to obtain these two
values. The GetTargetInfo method returns a frame containing these and other slots.
If you set up and use target and targetView slots in your views, you don’t
need to implement the GetTargetInfo method because this is a root view
method that is found by inheritance. The root view method looks for the slots
target and targetView, starting from the receiver of the message, which is the
Action button view. It returns these slots in a frame called the target information
frame. If you don’t use these slots in your views, you’ll need to implement the
GetTargetInfo method to return them.
The RouteScript slot can contain either a symbol identifying a function or it
can contain a function directly. If you are defining the routeScripts array in a
registered view definition, the RouteScript slot must contain a function directly.
Alternatively, if your view definition is used only within your application, you can
specify an appSymbol slot in the routeScripts frame and specify a symbol
for the RouteScript slot. The appSymbol slot tells the system in what
application to find the method identified by the RouteScript slot. Using the
latter alternative ties the view definition to a single application.
Here is an example of how you might define the function identified by the
RouteScript slot shown in the example frame above:
MyActionFunc: func(target,targetView) begin
targetView:DeleteStuffFunc(target);
end,
Handling Multiple Items 21
The target item, as returned by GetTargetInfo, may actually be a multiple-item
target object that encapsulates several individual items to be routed. You can check
if this is the case by using the function TargetIsCursor. If the target item is a
multiple-item target object, and you need to act separately on the individual items,
you can obtain a cursor for the items by using the function GetTargetCursor.
Then you can use the standard cursor methods Entry, Next, and Prev to iterate
over the cursor and return individual items. For more information about using

[p. 21-25]
cursors, refer to Chapter 11, “Data Storage and Retrieval.” Note that only these
three cursor methods are supported for use with cursors returned by
GetTargetCursor.
Note that GetTargetCursor works with any kind of target data, whether or not
it’s a cursor. So you don’t need to call TargetIsCursor to check before calling
GetTargetCursor.
Here’s an example of a RouteScript method that uses GetTargetCursor to
operate on multiple items:
MyActionFunc := func(target,targetView)
begin
local curs := GetTargetCursor(target,nil);
local e := curs:Entry();
while e do begin
:DoMyAction(e); // do the operation
e := curs:Next();
end;
// update display here
end;
Handling No Target Item 21
If the target item returned by GetTargetInfo is nil, this indicates that no target
item is selected or there is nothing to do when the Action button is pressed. In this
case, the system displays a warning message to inform the user of that fact. To take
advantage of this warning message feature, all application-specific routing actions
must be disabled when there is no target. (You may want to include some actions
even when there is no target; in this case, you can ignore this section.)
To disable application-specific routing actions when there is no target, you can do
one of two things:
■ Define a GetTitle method in the routeScripts frame for each action,
instead of a title slot. Then return nil from the GetTitle method to
prevent that action from showing up on the picker.
■ Define a GetRouteScripts method in your application, instead of a
routeScripts slot. Then return nil or an empty array from the
GetRouteScripts method to prevent any actions from showing up on
the picker.
Note that there are different messages displayed when there is no target item (the
target is nil) and when there are no actions available for the target item.

[p. 21-26]
Sending Items Programmatically 21
Your application can send an item programmatically, using a specific transport or
transport group, without any user intervention. The Action button is not used in this
case. This is done using the global function Send.
Here is an example of how to use the Send function:
myItem := {
toRef: [nameRefObject, ...], // array of fax name refs
title: "The Subject", // title of item
body: {class: kMyDataSym, // fax data frame
 myData: ...},
appSymbol: kAppSymbol,
currentFormat: kOtherPrintFormatSym
};
Send('fax, myItem);
You must construct an item frame containing the data and other slots that you
want to set in the item. You then pass this item frame as an argument to the
Send function.
Before calling the Send function, you may want to allow the user to choose a
format for the item being sent. To do this, you’ll need a list of formats that can
handle the item. To get a list of appropriate formats, you can use the
GetRouteFormats function. Using this list, you could display a picker from
which the user can choose a format.
You may also want to allow the user to choose a transport for the item being sent.
To do this, you’ll need a list of transports that can handle specific formats. To get a
list of appropriate transports, you can use the GetFormatTransports function.
In the Send function, it’s best to specify a transport group or let the user choose
the transport. If you specify a specific transport, it may not be installed and the
operation will fail.
In the Send function, the Routing interface obtains a default item frame from the
selected transport by sending the NewItem message to the transport. The slots you
specify in your item frame are copied into the default item frame obtained from the
transport. Note that the default frame supplied by the transport may contain other
slots used by the transport.
The slots you include in the item frame vary, depending on the transport. The In/
Out Box and transports ignore slots they don’t care about. Applications can use this
feature to communicate information to multiple transports with the same item
frame. For a comprehensive list of slots and detailed descriptions, see “Item
Frame” (page 18-1) in Newton Programmer’s Reference.

[p. 21-27]
The following frame shows a summary of the slots you can include in the item
frame. Note that some of the slots shown are specific to a particular transport, and
you should include them only if you are sending to that transport. Also, don’t include
any additional slots in the item frame unless they are specific to a particular transport.
itemFrame := {
appSymbol: symbol, // appSymbol of sender
destAppSymbol: symbol, // receiving app, if different
body: frame, // the data to send
title: string, // item title, e-mail subject
toRef: array, // array of name refs for recipients
cc: array, // array of name refs for copied recipients
bcc: array, // array of name refs for blind copies
currentFormat: symbol, // routing format to use
connect: Boolean, // try to connect immediately?
hidden: Boolean, // hide in Out Box?
covert: Boolean, // not logged or saved in Out Box?
completionScript: Boolean, // notify app of state change?
needsResolve: Boolean, // body slot contains an alias?
// transport-specific slots
printer: frame, // the printer to use for printing
coverPage: Boolean, // use a cover page for fax?
faxResolution: symbol, // 'fine or 'normal fax resolution
phoneNumber: string, // phone number, for call transport
name: string, // name, for call transport
serviceProvider: symbol, // call; 'modem, 'speaker, or nil
saveAsLog: Boolean, // log call in Calls app?
}
Note that you can set any of the Boolean slots in the SetupItem method of the
routing format.
Applications implementing their own custom sending functionality apart from the
Action button may need to open the transport routing slip view for the user. If you
need to do this, you can use the global function OpenRoutingSlip, as described
in the section “Opening a Routing Slip Programmatically” beginning on page 21-29.
Creating a Name Reference 21
For the built-in fax and call transports, and for e-mail and other transports that use
addresses, addressing information for an item to send is stored in the toRef slot of
the item frame, and certain other slots such as cc, bcc, and so on. These slots
contain arrays of one or more name reference objects. A name reference is simply a
frame that serves as a wrapper for a soup entry (often from the Names soup, thus
the term “name reference”). The name reference may contain an alias to a soup

[p. 21-28]
entry and even some of the slots from the soup entry. Note that you must use name
references; you cannot specify soup entries directly.
To create a name reference object, use name reference data definitions registered
with the system in the data definition registry. There are built-in name reference
data definitions for e-mail ('|nameRef.email|), fax ('|nameRef.fax|), and
call ('|nameRef.phone|) information associated with names from the Names
file. These data definitions contain a method, MakeNameRef, that creates and
returns a name reference.
You can pass a Names soup entry directly to MakeNameRef, or you can construct
your own simple frame of information that contains the appropriate slots. Fax and
call name references should include the slots name, phone, and country. E-mail
name references should include the slots name, email, and country. For more
information about these slots, see “Names Soup Format” (page 16-15) in Newton
Programmer’s Reference.
Here’s an example of how to create a name reference for a fax phone number or an
e-mail address:
// use a Names file entry directly
local myData := aNamesFileEntry; // entry from Names soup
// or create your own fake entry frame based on other info
local myData := {
name:{first:"Juneau", last:"Macbeth"},
phone: "408-555-1234", // fax phone string
email: "jmacbeth@acompany.com", // e-mail address string
country: "USA",
}
// then create the fax name reference
aToRef := GetDataDefs('|nameRef.fax|):MakeNameRef(myData,
'|nameRef.fax|);
// or create the e-mail name reference
aToRef := GetDataDefs('|nameRef.email|):MakeNameRef(myData,
'|nameRef.email|);
For more information about name references and the MakeNameRef method, see
the documentation of protoListPicker in Chapter 6, “Pickers, Pop-up Views,
and Overviews.”
Specifying a Printer 21
For print operations, the printer slot of the item frame specifies which printer to
use. This slot must contain a printer frame. The only valid way of obtaining a
printer frame is from the currentPrinter variable of the user configuration

[p. 21-29]
data. That variable holds the printer selected by the user as the current printer. You
can use this function to obtain the current printer for the item:
item.printer := GetUserConfig('currentPrinter);
If you want to provide a way for the user to select a different printer, you can
use the printer chooser proto, protoPrinterChooserButton. This proto
changes the setting of the current printer in the system; it actually changes the
currentPrinter variable.
If you don’t want to change the current printer in the user’s system, but just want
to let them select a printer for this one print job, then you’ll need to do the
following things:
1. Get and temporarily save the current value of the currentPrinter variable in
the user configuration data, using GetUserConfig.
2. Display the printer chooser button, allowing the user to select a printer for this
print job. When they select one, the printer chooser proto automatically changes
the currentPrinter variable to the chosen one.
3. Retrieve the new value of the currentPrinter variable, using
GetUserConfig, and use that for the printer slot in the item frame.
4. Reset the user’s original printer choice by resetting the currentPrinter
variable in the user configuration data to the value you saved in step 1. To do
this you must use the function SetUserConfig.
Opening a Routing Slip Programmatically 21
To open a routing slip programmatically for a transport, use the OpenRoutingSlip
function. First, create a new item by using the transport’s NewItem method; then
add routing information such as the recipient or other information to the new item
frame; and finally, use OpenRoutingSlip to open the routing slip for the transport.
Here’s an example of how to do these steps to open a routing slip for the built-in
Call transport:
// opening the Call Transport routing slip
local curs, item, anEntry, class, nameRef;
// get a new item frame from the transport
// '|phoneHome:Newton| identifies the Call transport
item := TransportNotify('|phoneHome:Newton|, 'NewItem, [nil]);
if item = 'noTransport or not item then
return 'noTransport;

[p. 21-30]
// get an entry from the Names soup to use for the recipient
curs:=GetUnionSoupAlways(ROM_CardfileSoupName):Query(nil);
if curs:Entry() then
begin
// set the toRef slot in the item frame
class := '|nameRef.phone|; // transport addressing class
nameRef := GetDataDefs(class):MakeNameRef(anEntry, class);
item.toRef := [nameRef];
targetInfo := {
targetView: getroot(),
target: {}, // for non-Call transports, add your data here
appsymbol: '|my:SIG|
};
// open the routing slip
OpenRoutingSlip(item, targetInfo);
// returns view (succeeded), or fails with
// nil or 'skipErrorMessage
end;
For the built-in fax and call transports, and for e-mail transports, addressing
information for an item is stored in the toRef slot of the item frame. E-mail
transports may also store addresses in additional slots such as cc and bcc. These
slots contain arrays of one or more name reference objects. The example code
above illustrates a name reference created from the data definition registered for the
addressing class of the transport (in this case the Call transport). For more
information about creating name references, see “Creating a Name Reference”
beginning on page 21-27.
For transports that handle data (unlike the Call transport example here), you must
also pass a target information frame to the OpenRoutingSlip function. The
target slot in this frame contains the data to send. Note that the target slot can
contain a multiple-item target object, which you can create using the function
CreateTargetCursor.
Supporting the Intelligent Assistant 21
Besides using the standard interface for routing (the Action button), the user can
also invoke routing actions by using the Intelligent Assistant and writing the name
of the action. In order to determine what item to route, the Intelligent Assistant
sends the GetActiveView message to your application. This method returns the
view to which the GetTargetInfo message should be sent.
The GetActiveView method is implemented by default in the root view and
simply returns self, the current receiver. If this return value is not appropriate for
your application, you must override this method in your application base view.

[p. 21-31]
Receiving Data 21
Incoming data arrives first as an entry in the In Box. If there is a public view
definition registered for the class of the entry, the item may then be viewed directly
in the In Box.
IMPORTANT
Generally, the body slot of every received item must have a
meaningful class. (This is not strictly required if the item has an
appSymbol slot.) If body contains a frame, its class slot
identifies its data class. Items received from other Newton devices
generally have a body.class slot. For items received from
other systems, the transport must assign a meaningful class
(use SetClass). ▲
An incoming item may be stored in the In Box until the user chooses to manually
put away the item into an application, or an incoming item may be transferred
automatically to an application as soon as the item arrives in the In Box. This is
controlled by the applications present on the Newton and described in detail in the
following sections.
If an In Box item contains an appSymbol slot, that slot identifies the receiving
application for the item. The system uses this slot to identify the default application
to which the item should be put away (if any). If the original item contained a
destAppSymbol slot when submitted to the In Box, that slot is copied into the
appSymbol slot to identify the application that should receive it. The receiving
transport does this before the item is passed to the In Box by using the transport
method NewFromItem.
These are the minimum steps you need to take to support receiving items through
the In/Out Box in your application:
■ Supply a PutAwayScript method in your application base view. When a user
chooses to put away an item to your application from the In/Out Box, the item is
passed to this method.
■ Register the data classes that your application can accept by using the
RegAppClasses function in the application part InstallScript function.
Unregister using UnRegTheseAppClasses or UnRegAppClasses in the
application part RemoveScript function.
Automatically Putting Away Items 21
The first thing the In Box does with an incoming item is to determine which
applications might want to accept the item immediately. The In Box does this by
checking the In Box application registry to find out if any applications have
registered to accept such items; see the section “Registering to Receive Foreign

[p. 21-32]
Data” (page 21-34). If a matching application is found in the registry, the
appSymbol slot of the item is set to the value of the appSymbol slot in the
matching application. If no matching applications are found in the registry, the item
may have a pre-existing appSymbol slot, which determines the application to
which it belongs. If no matching application is located in the registry and the item
has no existing appSymbol slot, it cannot be put away automatically.
Next, the In Box checks for an AutoPutAway method in the base view of the
application whose appSymbol slot matches that in the item. If the AutoPutAway
method exists, the In Box sends the AutoPutAway message to the application,
passing the incoming item as a parameter. In this way, items can be automatically
transferred to an application, with no user intervention.
If the AutoPutAway method returns nil, this signals that the item could not be
put away and the item is left in the In Box.
If the AutoPutAway method returns a non-nil value, it is assumed that the
application handled the item. The item is either saved in the In Box or deleted from
the In Box, depending on the user’s preference.
If your application implements the AutoPutAway method, it can inform the
system of this fact when it is installed, to receive any items that may have arrived
for it while it was uninstalled. In the application part InstallScript function,
call the global function AppInstalled to let the system know that the
application is present. The AppInstalled function prompts the In Box to send
an AutoPutAway message to the application for each In Box item that may have
arrived for the application before the application was installed. Note that you must
call the AppInstalled function using a deferred action, like this:
AddDeferredCall(GetGlobalFn('AppInstalled),[kAppSymbol]);
This feature is useful in cases where the application resides on a card that is not
always installed in the system. Messages are held in the In Box while the application
is not installed, and then when it is installed, those received messages are sent to the
application with the AutoPutAway message.
The item passed to your application’s AutoPutAway method is the entry from the
In Box. It has several slots that are used by the In Box or the transport. The data
your application uses is contained in the body slot.
If the item was sent by a custom transport that sends multiple-item target objects
(such as those created by CreateTargetCursor), you might need to check if
the body slot contains such an object by using TargetIsCursor. If so, you can
get a cursor for the object by using GetTargetCursor, and then iterate over the
cursor to handle individual items.

[p. 21-33]
Manually Putting Away Items 21
If an item is not put away automatically, it resides in the In Box until the user
chooses to put it away manually by tapping the Put Away button. When the user
taps the Put Away button, the In Box displays a slip showing to which application
the item will be put away. This application is the one that matches the appSymbol
slot in the item. The In Box sends the PutAwayScript message to the base view
of that application. The item is passed as a parameter.
The item passed to your application’s PutAwayScript method is the entry from
the In Box. It has several slots in it that are used by the In Box or the transport. The
data your application uses is contained in the body slot.
Because the item could have been sent by a custom transport that sends
multiple-item target objects (such as those created by CreateTargetCursor),
you might need to check if the body slot contains such an object by using
TargetIsCursor. If so, you can get a cursor for the object by using
GetTargetCursor, and then iterate over the cursor to handle individual items.
If the PutAwayScript method returns nil, this signals that the item could not
be put away and the In Box leaves the item in the In Box and an alert is displayed
telling the user that the item could not be put away.
If the PutAwayScript method returns a non-nil value, it is assumed that the
application handled the item. The item is either saved in the In Box or deleted from
the In Box, depending on the user’s preference as set in the Put Away slip.
If multiple applications have registered to accept data of the item’s class, the system
displays a picker listing those applications in the Put Away slip. The application
that matches the appSymbol slot of the item is listed as the default choice. If there
is no appSymbol slot, or the application is missing, then a different application is
the default choice. The user can choose the application to which the data is to be
sent, and the PutAwayScript message is sent to that application.
The registry used for this operation is called the application data class registry;
note that it is different from the In Box application registry mentioned above.
Applications can register to accept data of one or more classes by using the
RegAppClasses function.
It is recommended that all applications wanting to receive items through the In Box
register their capability to receive data of particular classes by calling the
RegAppClasses function. If your application is no longer interested in data of
these classes, or your application is being uninstalled, you can unregister to receive
these data classes by using the UnRegTheseAppClasses function.
You can check which applications can accept data of a particular class by using the
ClassAppByClass function.

[p. 21-34]
Registering to Receive Foreign Data 21
To receive data from a different application or from a non-Newton source, your
application must register its interest in such data with the In Box application
registry. To do this, use the RegInboxApp function.
If your application is no longer interested in foreign data, or is being uninstalled,
you can unregister to receive foreign data by using the UnRegInboxApp function.
Note that your application can register to receive data from a different application.
If you register a test function with RegInBoxApp, and that test function returns
true for a particular item, the Routing interface changes the value of the
appSymbol slot in the item to be the value of the appSymbol slot in
your application.
Be careful not to intercept incoming items that should be destined for other
applications when using this feature. The In Box application registry overrides the
appSymbol slot of the item. The system uses the appSymbol slot as well as the
application data class registry (RegAppClasses) to find applications to which an
incoming item can be put away. The application identified by the appSymbol slot
is used as the default for the automatic put away feature (AutoPutAway) and for
the Put Away picker.
Filing Items That Are Put Away 21
When an item is put away by an application, by default it is filed in the same folder
on the receiving Newton as it was in on the sending Newton. This often makes it
difficult for users to find new items, since they may be put away in folders that are
undefined. To alleviate this problem, it is recommended that all incoming items be
put away unfiled, so that users can more easily find items and file them where they
want to. Incoming items should be put away unfiled even if the recipient has a
folder of the same name as the sender.
For most applications, you put away an item unfiled by setting the
item.body.labels slot to nil. However, filing techniques vary, so
this may not work for all applications.
Viewing Items in the In/Out Box 21
When data is queued in the Out Box, or has been received in the In Box and not
automatically put away, the user can view the data directly in the In/Out Box.
When the user chooses to view an item in the In/Out Box by tapping the item, the
system looks for a view definition of the type 'editor or 'viewer that is
registered for the class of that item.
Your application should register such view definitions with the system if you want
users to be able to view items from your application in the In/Out Box. If you do

[p. 21-35]
not provide a view definition, and there are no other view definitions available for
that data class, the In/Out Box displays a generic blank view for the item. Items
formatted with the 'view data type do not need a separate view definition because
the In/Out Box itself provides a page preview view for these items.
Of the view definitions registered by your application, you can identify which
should be made available to the In/Out Box and which should be hidden from the
In/Out Box, by setting the protection slot in the view definition. Set the
protection slot to 'public to make the view definition available to the In/Out
Box. Set the protection slot to 'private to hide the view definition from the
In/Out Box.
If more than one view definition is available to the In/Out Box for viewing an item,
the In/Out Box lets the user choose which view they want to see.
Note that view definitions for In Box items are opened by the In Box in a read-only
state. That is, if the view definition is of the type 'editor, the user won’t be able
to edit existing fields or write in new information. In other words, all child views
based on the clParagraphView class are read-only. However, views can receive
and respond to taps; that is, ViewClickScript messages are sent. If you want to
prevent your view definition from receiving all pen input, you can place a transparent
view of the clView class over the top of it to catch any taps.
Out Box items are opened in a writable state, if they are normally writable; that is,
the Out Box does nothing special to prevent editing if the view is editable. You may
want to make your out box items writable or not, depending on whether or not you
want the user to be able to change them in the out box.
You can use the newtEntryView method EntryCool to test if an item in the
In/Out Box is writable or not. This method returns nil for all In Box items, since
they are read-only.
Note also that application view definitions used in the In/Out Box must not expect
data defined within the context of the application.
For more information about writing and registering view definitions, refer to
Chapter 5, “Stationery.” Note that the In/Out Box does not need data definitions,
only view definitions.
View Definition Slots 21
View definitions to be used by the In/Out Box have other slots of interest besides
the target slot.
One other slot of interest is named fields. When the view is open, the fields
slot contains a reference to the In/Out Box entry. If the entry has a body slot and
the body slot contains a frame with a class slot, then the In/Out Box sets
target to the body slot of the entry. This allows view definitions written for your
application to be used by the In/Out Box without modification. If you need to

[p. 21-36]
access addressing or other information in the entry besides the actual data being
routed, look at the frame in the fields slot. However, use of the fields slot is
for special cases only and is generally discouraged. This is because it works only in
the In/Out Box, and so ties your stationery to it. If you need to use the fields slot
in your stationery, you should always check for the existence of this slot before
using it, and you must be able to handle the case where it is missing.
Also, view definitions to be used by the In/Out Box can have a rollScrolling
slot. This slot contains a Boolean value. If you set this slot to true, the view is
treated as a paper roll-based view that specifies its height. In this case, the In/Out
Box handles scrolling within the view for you, when the user taps the built-in scroll
arrows. If the rollScrolling slot is set to nil, scrolling functionality must be
provided by the view definition itself, typically with scroll arrows inside the view.
If the rollScrolling slot is set to true, the target item must have a height
slot that specifies the height of the item in pixels.
Note that the newtEditView proto sets the rollScrolling slot to true, and
is useful for creating a paper roll-based view definition.
Advanced Alias Handling 21
For sending data, an application may register a routing format that stores
a sent object as an alias in the In Box. In fact, you can set a slot, storeAlias, in
the routing format that allows this to happen. When such an object is to be sent by
the transport, the Routing interface automatically resolves the alias into the actual
object that is sent.
However, in some circumstances, you might want to provide your own custom
alias handling. For example, you might want to store an object in the In Box as a
complex frame consisting of some directly stored data and some slots that contain
aliases. In this case, you would override the routing format method
MakeBodyAlias to construct your own object.
When the system needs to access the item, such as when it is viewed in the In/Out
Box, it sends the message ResolveBody to the format. You must override this
method and use it to resolve the alias you constructed in the MakeBodyAlias
method.
Note that if the send operation fails, the Out Box continues to store the original
unresolved entry.

[p. 21-37]
Summary of the Routing Interface 21
Constants 21
ROM_RouteDeleteIcon // bitmap for delete icon
ROM_RouteDuplicateIcon // bitmap for duplicate icon
Data Structures 21
Item Frame 21
itemFrame := {
appSymbol: symbol, // appSymbol of sender
destAppSymbol: symbol, // receiving app, if different
body: frame, // the data to send
title: string, // item title, e-mail subject
toRef: array, // array of name refs for recipients
cc: array, // array of name refs for copied recipients
bcc: array, // array of name refs for blind copies
fromRef: frame, // name ref for sender
currentFormat: symbol, // routing format to use
connect: Boolean, // try to connect immediately?
hidden: Boolean, // hide in Out Box?
covert: Boolean, // not logged or saved in Out Box?
completionScript: Boolean, // notify app of state change?
needsResolve: Boolean, // body slot contains an alias?
// transport-specific slots
printer: frame, // printer frame; the printer to use
coverPage: Boolean, // use a cover page for fax?
faxResolution: symbol, // 'fine or 'normal fax resolution
phoneNumber: string, // phone number, for call transport
name: string, // name, for call transport
serviceProvider: symbol, // 'modem, 'speaker, or nil
saveAsLog: Boolean, // log call in Calls app?
}

[p. 21-38]
RouteScripts Array Element 21
RouteScriptsArrayElement := {
title: string, // string name of picker item
icon: bitmap object, // icon for picker item
appSymbol: symbol, // used if defined in a view def
RouteScript: symbol or function,// function called if this
 // action is chosen
GetTitle: function, // supplied instead of title slot
...
}
Protos 21
protoActionButton 21
aProtoActionButton := {
_proto: protoActionButton,
viewBounds : boundsFrame,
...
}
protoPrinterChooserButton 21
aPrinterChooserButton := {
_proto: protoPrinterChooserButton,
viewBounds : boundsFrame,
}
protoRoutingFormat, protoPrintFormat, and protoFrameFormat 21
aFormat := {
_proto: protoRoutingFormat, // or one of the other protos
type: 'routeFormat, // some ROMs also use 'printFormat
title: string, // name of format
symbol: symbol, // unique id - include signature
dataTypes: ['frame, 'text],// supports frame & text data
version: integer, // version number
auxForm: viewTemplate, // for auxiliary view
storeAlias: Boolean, // store alias?
showMessage: Boolean, // warn user when aliasing?
sizeLimit: integer, // maximum size without aliasing
storeCursors: Boolean, // store cursor to multiple items?
SetupItem: function, // puts target into item frame

[p. 21-39]
TextScript: function, // gets text data
TargetSize: function, // determines target size
MakeBodyAlias: function, // makes an alias
ResolveBody: function, // resolves alias body slot
// for protoPrintFormat variant only
dataTypes: ['view], // print formats support view data
usesCursors: Boolean, // handles multiple items on a page?
orientation: symbol, // 'portrait or 'orientation
margins: boundsFrame, // inset from edges
pageWidth: integer, // width of view
pageHeight: integer, // height of view
ViewSetupChildrenScript: function, // set up the children
PrintNextPageScript: function, // for multiple pages
GetCursorFormat: function, //returns format for next item
FormatInitScript: function, // initialization
CountPages: function, // counts pages for a fax
...
}
Functions and Methods 21
Send-Related Functions and Methods 21
Send(transportSym, item)
GetRouteFormats(item)
GetFormatTransports(formatArray, target)
app:GetDefaultFormat(transportSym, target)
app:SetDefaultFormat(transportSym, target, formatSym)
OpenRoutingSlip(item, targetInfo)
Cursor-Related Functions 21
CreateTargetCursor(class, dataArray)
GetTargetCursor(target, param2)
TargetIsCursor(target)
Utility Functions and Methods 21
AppInstalled(appSymbol)
ClassAppByClass(dataClass)
app:GetActiveView()

[p. 21-40]
GetItemTransport(item)
view:GetRouteScripts(targetInfoFrame)
RegAppClasses(appSymbol, dataClasses)
RegInboxApp(appSymbol, test)
TransportNotify(transportSym, message, paramArray)
UnRegAppClasses(appSymbol)
UnRegInboxApp(appSymbol)
UnRegTheseAppClasses(appSymbol, dataClasses)
Application-Defined Methods 21
app:AutoPutAway(item)
app:PutAwayScript(item)
app:ItemCompletionScript(item)
app:VerifyRoutingInfo(targetInfo, item)

About Transports 22-1
