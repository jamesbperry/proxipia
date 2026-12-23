# Newton Programmer's Reference 2.0, Chapter 18: Routing Interface Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 18-1]
Routing Interface Reference18

                      This chapter describes the routines and protos provided by the Routing
                      interface, and the data structures used when interacting with the
                      Routing interface.

              Data Structures
                      This section describes the data structures that your application uses to
                      interact with the Routing interface.

                      Item Frame
                      The item frame is the frame that encapsulates a routed (sent or received) item
                      and that is stored in the In/Out Box soup. Some slots have meaning only to
                      the application that created the item, other slots have meaning only to the In/
                      Out Box itself, and other slots are for the transport. Note that there are
                      additional slots used just by the Transport interface that are not documented
                      here. For more information, see “Item Frame” (page 22-2) in Newton
                      Programmer’s Guide.

[p. 18-2]
Slot descriptions
appSymbol              Required. This slot contains a symbol representing the
                       sending application.
destAppSymbol          Optional. A symbol identifying the application to
                       receive the item, if it is different from the sending
                       application. The receiving transport sets the
                       appSymbol slot in the received item to this value, and
                       the original value of the appSymbol slot is stored in the
                       fromAppSymbol slot in the received item frame.
body                   Required. This slot contains a NewtonScript object
                       representing the data to send. For fax and print
                       transports, this object should be referenced by the print
                       format that will draw the page. Print formats should
                       access this data using the expression target (not
                       fields.body).
                       All application-specific data and information must be
                       contained in the body slot. Do not add application-
                       specific slots to the item frame.
title                  Optional. A string to be shown in the In/Out Box’s view
                       as the item’s title. Note that you should not make this
                       string so long that it wraps to the next line in the Out
                       Box. If you don’t supply this slot, but there is a data
                       definition for the class of data being sent, the system
                       tries to obtain a title from the data definition. So, if you
                       use a data definition, you may not need to supply this
                       slot. Note that for e-mail, this string is also shown as the
                       message subject when the mail is viewed.
toRef                  Required for some transports (of the built-in transports,
                       fax and call use this slot). This slot contains an array of
                       one or more name references holding recipient address
                       information. The type of name reference information
                       differs, depending on the transport. For mail transports,
                       the name references contain names and e-mail
                       addresses; for the fax and call transports, they contain
                       names and telephone numbers. For more information
                       about creating name references, see the section
                       “Creating a Name Reference” (page 21-27) in Newton
                       Programmer’s Guide.

[p. 18-3]
cc                     Used by e-mail transports. This slot contains an array of
                       one or more name references holding e-mail addresses
                       of people who should receive copies of the mail (like the
                       “cc:” field of a memo heading).
bcc                    Used by e-mail transports. This slot contains an array of
                       one or more name references holding e-mail addresses
                       of people who should receive blind copies of the mail.
                       This means they receive copies but their names don’t
                       appear on the recipient list; they are hidden from the
                       other recipients.
fromRef                Optional. A name reference frame or other information
                       that identifies the sender. This information is usually
                       extracted from the sender’s current owner card, or
                       persona. Note that you don’t normally set this slot. It is
                       normally set by the transport in its NewItem method;
                       see the section “Obtaining an Item Frame” (page 22-13)
                       in Newton Programmer’s Guide. If the format needs to get
                       the sender name, it can do so from this name reference.
                       If you specify this slot, it overrides the one provided by
                       the transport.
currentFormat          Optional. A symbol representing the routing format to
                       use to represent this item. If this slot is not set, the
                       Routing interface uses the first format it can find that
                       handles the class of the data being sent.
connect                Optional. This slot is a Boolean. If set to true, it
                       suggests to the transport that an immediate connection
                       is appropriate. However, an immediate connection
                       cannot be guaranteed. For instance, the beaming
                       transport might observe this slot and immediately try to
                       send the beam to another Newton. Some transports may
                       disregard this slot and implement their own behavior.

[p. 18-4]
hidden                 Optional. This slot is a Boolean. If set to true, the Out
                       Box hides the entry so it can’t be seen, selected, or even
                       deleted by the user.

                       IMPORTANT
                       All applications that set hidden to true must also set
                       completionScript to true and must have an
                       ItemCompletionScript method. This allows you to
                       keep track of hidden items and delete them after they
                       are sent (since the user can’t). If you fail to supply an
                       ItemCompletionScript method in your application,
                       the hidden slot is removed from the item frame by the
                       Send function. ▲
covert         Optional. This slot is a Boolean. If set to true, the Out
               Box does not log or save this item after it is sent.
completionScript
               Optional. This slot is a Boolean. If set to true, the
               application is notified when the state of the item
               changes or when errors occur. This allows an
               application to track what happens to sent items. The
               application, identified by the appSymbol slot in the
               item frame, is sent the ItemCompletionScript
               message. This method must be defined in the
               application base view, if you want to be notified.
needsResolve   Optional. This slot is a Boolean. Set it to true if the
               body slot contains an alias, rather than the actual data.

Slot descriptions that apply to the built-in print transport only
printer                Optional. A printer frame used for printing only. This
                       frame specifies the printer to use. If this slot is omitted,
                       the last printer selected by the user is used. This is
                       obtained from the currentPrinter variable of the
                       user configuration data. For more information on how
                       to specify a printer, see the section “Specifying a
                       Printer” (page 21-28) in Newton Programmer’s Guide.

[p. 18-5]
Slot descriptions that apply to the built-in fax transport only
coverPage              Optional. This slot is a Boolean. If set to true, a cover
                       page is printed. If nil, no cover page is printed. If this
                       slot is omitted, the user preference setting is observed.
                       Don’t rely on an exact number of extra pages being
                       printed as a result of setting this slot.
faxResolution          Optional. A symbol indicating the fax resolution to use.
                       Specify either 'fine or 'normal. If this slot is omitted,
                       the default resolution is 'fine.

Slot descriptions that apply to the built-in call transport only
phoneNumber            Optional. A string that is the phone number to dial.
                       (This is required in addition to the toRef slot, if this
                       transport is being used in conjunction with the Calls
                       application.)
name                   Optional. A string that is the name of the person to call.
                       (This is required in addition to the toRef slot, if this
                       transport is being used in conjunction with the Calls
                       application.)
serviceProvider
                       Optional. A symbol identifying how the call should be
                       placed. Specify 'modem to dial it through the modem,
                       'speaker to dial it through the speaker, or nil to
                       signify that the Newton device is not dialing the call at
                       all (you’re just logging a call that the user is dialing
                       manually). If this slot is not specified, the current user
                       preference setting is used.
saveAsLog              Optional. This slot is a Boolean. If set to true, the Calls
                       application is opened when the call is placed and an
                       entry is made to log the call. If set to nil, no log entry is
                       made and the Calls application is not opened. If this slot
                       is not specified, the last user setting for the Log check
                       box in the call routing slip is used.

[p. 18-6]
RouteScripts Array
The routeScripts slot in an application contains an array of frames, where
each frame corresponds to one application-specific routing action to be
displayed on the Action picker. Each of these routeScripts frames is
defined as follows:

{
title: string,        // string name of picker item
icon: bitmap object,  // icon for picker item
appSymbol: symbol,    // used if defined in a view def
RouteScript: symbol or function,// function called if this
                                // action is chosen
GetTitle: function    // supplied instead of title slot
...
}

Slot descriptions
title                  Optional. A string that appears in the Action picker. If
                       this slot is nil or missing, the GetTitle method is
                       used to get the title for the picker.
icon                   Optional. An icon that appears to the left of the item in
                       the picker.
RouteScript            Required. A symbol identifying a function that is called
                       if this routing action is selected from the picker.
                       (Alternately, you can include the function directly in
                       this slot.) The specified function is passed two
                       arguments, the target and targetView slots
                       returned by the message
                       self:GetTargetInfo('routing). Note that self
                       evaluates to the Action button view, where the lookup
                       for these two slots begins.
appSymbol              Optional. A symbol identifying an application in the
                       root view where the function identified by the
                       RouteScript symbol can be found. This slot is used
                       only if the RouteScript slot contains a symbol and

[p. 18-7]
this frame is defined in a view definition rather than in
                                an application.
         GetTitle               Optional. If the title slot is nil or missing, this
                                method is used to obtain the title. This method takes
                                one parameter, the target slot of the item being
                                routed. (This slot is obtained by the system sending the
                                message self:GetTargetInfo('routing).)
                                The GetTitle method must return a title string, nil,
                                or the symbol 'pickSeparator. If this method returns
                                nil, the action does not show up in the picker. If this
                                method returns the symbol 'pickSeparator, it
                                includes a separator line in the list of actions. The
                                GetTitle method allows you to return different titles,
                                depending on the target item.
         Note that your application can override the GetTargetInfo method
         (page 12-11) to return custom data.

Protos
         This section describes protos used in the Routing interface.

         protoActionButton
         This proto is used to include the Action button in a view. The context in
         which the Action button is placed establishes the context for routing actions.
         When the user taps the Action button, a picker is dynamically created and
         displayed. The picker lists actions that the current application has
         implemented and that are supplied by transports that can handle the target
         data. When an item from the picker is selected, a routing slip may be
         displayed, and if confirmed, the target item selected in the application is
         routed.

[p. 18-8]
Here is an example of the Action button and picker:

Slot descriptions
viewBounds             By default, the Action button is placed in the upper-
                       right corner of its parent view. The default top-left
                       coordinate is (-42, 2). Set this slot if you want to change
                       the icon's location. It is recommended that you put the
                       Action button with other buttons on a status bar, if you
                       have one.
The following additional methods are defined internally:
ViewClickScript, ButtonClickScript, PickActionScript, and
PickCancelledScript. If you need to use one of these methods, be sure
to call the inherited method also (for example,
inherited:?ViewClickScript(unit)), otherwise the proto may not
work as expected.

protoPrinterChooserButton
This proto is used to include the printer chooser button in a view. When the
user taps the button, a picker is displayed. The picker lists recent printers
that the user has chosen, along with items that allow the user to choose
another built-in printer or a network printer. If the user selects a network
printer and is connected to a network, a scrollable list of printers found on

[p. 18-9]
the network is displayed. Here is an example of the printer chooser button
and picker:

Slot descriptions
viewBounds             Set to the location where you want the printer chooser
                       button to appear.
viewJustify            Optional. The default setting is vjLeftH +
                       oneLineOnly.
The protoPrinterChooserButton uses the protoLabelPicker as its
proto.

Routing Format Protos
The three routing format protos, protoRoutingFormat,
protoPrintFormat, and protoFrameFormat, are used to create routing
formats. They are described together in this section because they share many
common slots and methods. In fact, protoRoutingFormat serves as a
proto to the other two. The common information is labeled as such, and is
followed by the information that applies to the individual protos.

Slot descriptions common to all proto routing formats
type                   Required. This slot is set to 'routeFormat. You
                       shouldn’t change it. (Note that some ROM versions use
                       the symbol 'printFormat.)
title                  Required. A string identifying this format. This string is
                       displayed in the picker listing formats in the routing slip.
symbol                 Required. A symbol that uniquely identifies this format
                       from all others. This is used to save the current format.

[p. 18-10]
Be sure to append your developer signature (for
                       example, '|aFormat:mySIG|).
dataTypes              Required. An array of symbols set to the data types that
                       this format supports. The currently defined types in the
                       system include 'view, 'frame, 'text, and 'binary.
                       For more information about these types, see Table 21-1
                       (page 21-7) in Newton Programmer’s Guide. The default
                       value of this slot in protoRoutingFormat and
                       protoFrameFormat is ['frame,'text]. The default
                       value in protoPrintFormat is ['view].
version                Optional. An integer identifying the version of this
                       format.
auxForm                Optional. A view template. This optional auxiliary view
                       is for gathering extra information from the user in the
                       routing slip view. If this slot is provided, the auxiliary
                       view is opened when the format is selected.
storeAlias             Optional. If you set this slot to true, and the target is
                       larger than sizeLimit or there is not enough storage
                       space for it, an alias to the target object is assigned to the
                       body slot of the item frame in the default SetupItem
                       method. The default value of this slot is nil. For more
                       information, see the SetupItem method.
showMessage            Optional. When an alias to the target object is stored, the
                       system warns the user that the original item must be
                       available when the routed item is sent. The display of
                       that message is controlled by this slot. When set to
                       true, this slot enables the message; when set to nil,
                       this slot suppresses the message. The default value of
                       this slot is true.
sizeLimit              Optional. An integer specifying a number of bytes. If
                       storeAlias is true and the target object exceeds this
                       number of bytes (or there is not enough storage space
                       for it), an alias to the target object is assigned to the
                       body slot of the item frame. The default value of this
                       slot is nil (meaning there is no limit).

[p. 18-11]
storeCursors           Optional. This slot controls how a selection of multiple
                       items from an overview is handled. If you set this slot to
                       true, and the transport also handles cursors, a selection
                       of multiple items is stored in the Out Box as a multiple-
                       item target object (created by CreateTargetCursor)
                       that is later resolved into its component entries. If you
                       set this slot to nil, a selection of multiple items is
                       resolved into separate entries that are stored
                       individually in the Out Box. The default value of this
                       slot is true.
                       Note that the transport slot allowBodyCursors must
                       also be set to true for a cursor to be used. If this is not
                       the case, a cursor will not be used, even if
                       storeCursors is set to true. Instead, each item will
                       be stored separately in the Out Box. Of the built-in
                       transports, only the print and fax transports handle
                       cursors.

Slot descriptions for the protoPrintFormat variant
usesCursors            Optional. Set this slot to true if this format can handle
                       laying out multiple items on the same page when
                       multiple items are being routed. In this case, the format
                       is passed a single cursor to the items being routed. If
                       you want each item to be printed on a separate page or
                       if this format cannot handle a cursor, set this slot to nil.
                       In this case, the format is called multiple times, once for
                       each item being routed. The default setting of this slot is
                       nil.
orientation            Optional. A symbol indicating whether this format
                       should use the paper in portrait mode ('portrait), or
                       horizontally in landscape mode ('landscape). The
                       default is 'portrait.
margins                Optional. A bounds rectangle giving the margins to use
                       when laying out the items on the page. The value of
                       each slot (left, top, right, bottom) in this frame is
                       interpreted as an inset from the edge of the paper in
                       pixels. You must specify only non-negative values, to

[p. 18-12]
make sure that you don’t print off the page. The default
                       is {left:0, top:0, right:0, bottom:0}.
viewFlags              Optional. The default setting is vVisible +
                       vReadOnly.
viewBounds             Do not modify this slot.
viewJustify            Do not modify this slot.
viewFont               Optional. The default font is userFont12.
pageWidth              The ViewSetupChildrenScript method of the proto
                       sets this slot to the width, in pixels, of the view.
pageHeight             The ViewSetupChildrenScript method of the proto
                       sets this slot to the height, in pixels, of the view.
The methods that are of interest in these three routing format protos are
described in the following subsections. The common methods are described
first, followed by the methods that apply to the individual protos. The
following methods apply to all routing format protos:
SetupItem
TextScript
TargetSize
MakeBodyAlias
ResolveBody
The following methods apply only to protoPrintFormat:
ViewSetupChildrenScript
PrintNextPageScript
GetCursorFormat
FormatInitScript
CountPages
Note also that the following methods are defined internally in
protoPrintFormat: ViewSetupFormScript and
ViewSetupChildrenScript. If you need to use one of these methods, be
sure to call the inherited method also (for example,
inherited:?ViewSetupFormScript()), otherwise the proto may not
work as expected.

[p. 18-13]
SetupItem
format:SetupItem(item, targetInfoFrame)
Called if this format is selected from the picker listing formats in the routing
slip. This method must set the body slot of the item frame to the data to be
routed. Additionally, you can use this method to initialize other slots in the
item frame; however, do not put any application-specific data into other slots,
as they are not guaranteed to be preserved. For instance, they won’t be
copied if the item is rerouted from the In/Out Box.
item                   An item frame, as obtained from the transport method
                       NewItem (page 19-28). For more information about the
                       item frame, see the section “Item Frame” (page 22-2) in
                       Newton Programmer’s Guide.
targetInfoFrame        The target information frame returned by the method
                       GetTargetInfo (page 12-11).
The routing format protos provide a default SetupItem method that assigns
the target slot in targetInfoFrame to the body slot of item. You can override
this method if you want to perform additional operations and then call the
inherited SetupItem method. For more information on using this method,
see the section “Supplying the Target Object” (page 21-12) in Newton
Programmer’s Guide.
The default SetupItem method returns item, after the body slot in it has
been set. If it returns nil, the item won’t be routed and the user is notified
by the system that the item could not be sent.

IMPORTANT
The SetupItem method should not assume that the
application associated with the item is open. The In/Out Box
might be rerouting the item, separate from the application.
In this case, the application gets a chance to modify the item
in its VerifyRoutingInfo method, which the In/Out Box
calls in the application that owns the item. ▲
You can use the storeAlias slot in the routing format frame to specify that
an alias to the target soup entry is to be stored in the body slot. The default

[p. 18-14]
SetupItem method also handles creating and storing an alias if the
storeAlias slot is true, and handles the sizeLimit slot.

TextScript
format:TextScript(item, reserved)
Returns a textual representation of the data to be routed. This method is
typically called by transports that handle text-type data, such as e-mail
transports.
item                   The item frame. The data being routed is stored in the
                       body slot of this frame. Because the body slot might
                       contain an alias, in order to access it you should always
                       call the ResolveBody format method on item.
                       ResolveBody returns the data in the body slot
                       whether or not it is referenced by an alias.
reserved               Ignore this parameter.
The routing format protos provide a default TextScript method that
attempts to get the textual representation of the data from the data definition
registered with the system. First it calls the TextScript method of the data
definition, then it looks in the description slot of the data definition, and
lastly it tries the name slot of the data definition. If no text is found by any of
these methods, a string is returned that says no text is available for the item.
You can override this behavior by providing your own TextScript method.
Note that the TextScript method is not guaranteed to be called by a
transport if the transport does not support the 'text data type or if
item.body is a subclass of 'string or 'text. (If item.body is a subclass of
'string or 'text, the transport may use the string data in item.body
directly, rather than using the TextScript method to obtain it.)

[p. 18-15]
TargetSize
format:TargetSize(targetInfoFrame)
Returns the size of the target object. You must override this method if you
need to determine the size of a target object that is not a soup entry. This
method must return an integer that is the size of the target object in bytes.
targetInfoFrame        The target information frame passed to the method
                       SetupItem.
If you can’t determine the size of the target object, return nil from this
method.
The proto provides a default TargetSize method that works for soup
entries. It uses the EntrySize function to determine the size of the object.

MakeBodyAlias
format:MakeBodyAlias(targetInfoFrame)
Returns an alias for the target object. You must override this method if you
need to make an alias for some special target object that is not a soup entry.
In this method, you must make an alias object (in whatever way you want)
and return it.
targetInfoFrame        The target information frame passed to the method
                       SetupItem.
The alias object that you return must have two slots:
■   a class slot whose value is the class of the target object
■   an _ioalias slot whose value is the alias you’ve constructed
Note that if you provide this method, you must also provide a
ResolveBody method that can resolve the alias.

ResolveBody
format:ResolveBody(item)
Resolves an alias created by MakeBodyAlias. You must override this
method if you have provided a MakeBodyAlias method. ResolveBody

[p. 18-16]
must resolve and return the body slot of item. This method is called by the
system whenever it needs to access the original target item.
item                   The item frame.
The default ResolveBody method returns the body slot of item, resolving
an alias stored there, if necessary. Note that this method works whether or
not the body slot of item is an alias.
If the body slot contains an alias that cannot be resolved, ResolveBody
returns nil.

ViewSetupChildrenScript
format:ViewSetupChildrenScript()
Sets up the child views containing the data to be routed. When this method
is called initially, you should set up the child views for the first page to be
routed, typically by setting the value of the stepChildren array. If you
follow the guidelines for the PrintNextPageScript method by using the
view method RedoChildren, the ViewSetupChildrenScript method is
called for each subsequent page as well.
At the beginning of this method, don’t forget to call the inherited method
(inherited:?ViewSetupChildrenScript) so that the proto behavior is
preserved before your own code is executed.

PrintNextPageScript
format:PrintNextPageScript()
Sets up the print view for the next page of data. You must define this method
of the protoPrintFormat if your print format handles more than a single
page of data. The system calls this method each time it reaches the end of a
page to allow you to construct the next page of data. This method should
construct the view for the next page of data so that the message
self:Dirty() shows the view.
Typically, you do this by keeping track of what data has been routed so far.
When the format receives this message, you set up child views representing
the next page of data to send, and send the RedoChildren message (which

[p. 18-17]
sends the ViewSetupChildrenScript message) to create the new child
views representing the next page of data to route. For information on
RedoChildren and other view methods, refer to Chapter 2, “Views
Reference.”
Instead of setting up a new group of child views and calling
RedoChildren, you might want to change the contents in the existing
views. Use the SetValue function to change the values in individual views.
While there is more data to route, PrintNextPageScript should return a
non-nil value. When there is no more data to route, this method should
return nil.
Note that some transports (for example, fax) might call this method before
the data is actually printed, to determine the page count.
For more information on using this method, see the section “Printing and
Faxing” (page 21-19) in Newton Programmer’s Guide.

GetCursorFormat
format:GetCursorFormat(target)
Returns a format for a given target object. This method is useful for getting
formats for the individual items described by the cursor as you iterate
through them.
target                 The target object to be routed in the application.
This method looks for a format registered as a view definition for the data
class of the target object whose symbol slot matches the symbol slot of the
view format in which this method is called. If no matching format is found,
this function returns the first format registered for the data class of the target
object that is for the 'view data type and whose usesCursors slot is nil.
If no format is found, nil is returned.

[p. 18-18]
FormatInitScript
format:FormatInitScript(item, reserved)
Allows the print format to perform initialization operations. You can supply
this method in your print format to perform any lengthy initialization
operations that you want to do before a connection is made. This method is
guaranteed to be called before a connection is made. This is helpful for
reducing the chance of a fax timeout.
item                   The Out Box item frame. The data being routed is stored
                       in the body slot of this frame. Because the body slot
                       might contain an alias, in order to access it you should
                       always call the ResolveBody method on item.
                       ResolveBody returns the data in the body slot
                       whether or not it is referenced by an alias.
reserved               Ignore this parameter.
When the FormatInitScript message is sent, the message receiver is not
the format frame itself. The pseudo-variable self references a temporary
frame based on your registered format. The print format view is based on
this temporary frame that is based on your registered format frame. Your
FormatInitScript method can store data in self for use in the
ViewSetupFormScript method or other view methods. Your format's
view methods will be able to access those slots using prototype inheritance.
For more information on using this method and faxing, see the section
“Printing and Faxing” (page 21-19) in Newton Programmer’s Guide.

CountPages
format:CountPages(item, target)
Returns the number of pages. If possible, you should override this method of
protoPrintFormat to return the number of pages in the fax (not including
the cover page, if present).
item                   The Out Box entry.
target                 The data object to be faxed. This is usually the contents
                       of the item.body slot.

[p. 18-19]
The default CountPages method of the protoPrintFormat opens the
        print format view in an offscreen view and causes each page to be
        constructed in turn so it can count the number of pages (not including the
        cover page). The PrintNextPageScript message is sent to the print
        format after each page is done. Then the print format view is closed. This is a
        lot of work for the system to do just to determine the number of pages, so if
        you can, it’s a good idea to override the CountPages method with one of
        your own.
        For more information on using this method and on faxing, see the section
        “Printing and Faxing” (page 21-19) in Newton Programmer’s Guide.

Functions and Methods
        This section describes send-related and utility functions and methods for the
        Routing interface.

        Send-Related Functions and Methods
        This section describes functions and methods used when an application
        sends an item programmatically.

        Send
        Send(transportSym, item)
        Stores an item in the Out Box and routes it to the indicated transport.
        transportSym           A symbol representing the transport (or transport
                               group) to which the item should be routed. You must
                               specify an installed transport that supports sending, or
                               a transport group symbol (built-in groups include 'fax,
                               'beam, 'mail, and 'print). If you specify a group
                               symbol, the last-used (for sending, by the user)
                               transport from that group is used to send the item. To
                               obtain a list of valid transports for the item you are

[p. 18-20]
sending, you can use the functions GetRouteFormats
                       and then GetFormatTransports.
item                   A frame containing slots that you want added to the
                       item frame posted to the Out Box. This must include
                       routing information and data to be sent. For a
                       discussion on how to construct this frame and detailed
                       descriptions of the slots, see the section “Sending Items
                       Programmatically” (page 21-26) in Newton Programmer’s
                       Guide. The slots are described briefly here.
If successful, this function returns the item stored in the Out Box soup,
otherwise it returns nil.
Here’s a summary of the slots you can include in the item frame:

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
printer: frame, // a printer frame; the printer to use
coverPage: Boolean, // use a cover page for fax?
faxResolution: symbol, // 'fine or 'normal fax resolution
phoneNumber: string, // phone number, for call transport
name: string, // name, for call transport

[p. 18-21]
serviceProvider: symbol, // 'modem, 'speaker, or nil
saveAsLog: Boolean, // log call in Calls app?
}

Some of the slots in the item frame shown here are transport-specific. Other
transports may define additional slots. For more details, see “Item Frame”
(page 18-1).

GetRouteFormats
GetRouteFormats(item)
Returns an array of routing formats registered in the system that can handle
the class of the specified item. If no formats are found that can handle the
item, nil is returned.
item                   The item to be routed. The item is used only to obtain a
                       class symbol.
Note that this function returns an array of actual format frames, not just
symbols identifying formats.
You can pass the return value from this function to the
GetFormatTransports function to get a list of transports that can send an
item.

GetFormatTransports
GetFormatTransports(formatArray, target)
Returns an array of transports that can send data using the specified formats.
If no transports are found that can handle the specified formats, an empty
array is returned.
formatArray            An array of routing format frames. You can obtain this
                       array from the GetRouteFormats function.
target                 A frame, which is the target slot from the target
                       information frame returned by the GetTargetInfo
                       method (page 12-11).

[p. 18-22]
Note that this function returns an array of actual transport frames, not just
symbols identifying transports.

GetDefaultFormat
app:GetDefaultFormat(transportSym, target)
Gets the default format symbol for a given transport (and target item).
transportSym           A symbol identifying a transport.
target                 A frame, which is the target slot from the target
                       information frame returned by the GetTargetInfo
                       method (page 12-11) and verified by the
                       VerifyRoutingInfo method.
This method is used to get the default format symbol for a transport and
target item. It should return a format symbol or nil, if none is found or
appropriate.
You do not need to implement this method because there is a default method
implemented in the root view. The default method looks in the
lastFormats slot of self (the application base view) to find a transport
matching transportSym. If the transport is found, it returns the format symbol
stored in that slot, which is the last format used with that transport.
The GetDefaultFormat method is called only if a routed item’s
appSymbol slot is appropriately set and the application is present.
If you implement this method in your application base view, you can use the
target parameter to base the format you return on the target item in addition
to the transport. The target parameter is ignored by the default method. Also,
note that the variable self evaluates to the application base view of the
application that sent the item.

[p. 18-23]
SetDefaultFormat
app:SetDefaultFormat(transportSym, target, formatSym)
Sets the default format symbol for a given transport (and target item).
transportSym           A symbol identifying a transport.
target                 A frame, which is the target slot from the target
                       information frame returned by the GetTargetInfo
                       method (page 12-11) and verified by the
                       VerifyRoutingInfo method.
formatSym              A routing format symbol. This is the value of the
                       symbol slot in the format frame.
This method is used to set the default format for a transport and target item.
The SetDefaultFormat method is called only if a routed item’s
appSymbol slot is appropriately set and the application is present.
You do not need to implement this method because there is a default method
implemented in the root view. The default method stores formatSym in this
slot in self (the application base view):

lastFormats.transportSym
If you implement this method in your application base view, you can use the
target parameter in addition to the transport to do something different. The
target parameter is ignored by the default method. Also, note that the
variable self evaluates to the application base view of the application that
sent the item.

OpenRoutingSlip
OpenRoutingSlip(item, targetInfo)
Opens the routing slip for a transport.
item                   An item frame as returned by the transport NewItem
                       method (page 19-28).

[p. 18-24]
targetInfo             This parameter must be a frame, containing target
                       and targetView slots, as returned by the
                       GetTargetInfo method (page 12-11).
If successful, this function returns the routing slip view, otherwise it returns
nil. The routing slip view is returned to you so that you can close it if you
need to; for example, if your application is closed.
In certain error conditions, this function can also return the symbol
'skipErrorMessage. This return value means that the routing slip did not
open because of an error, but the user has already been alerted by a warning
message, so you don’t need to display another message.
Your application can call this function to open the transport routing slip
directly, bypassing the Action button, which would normally be used to
open it automatically.
This function does much of the work in the Routing interface, performing
initialization operations and calling the SetupItem method defined in the
routing format.
Note that if the item.state slot is non-nil, OpenRoutingSlip does no
initialization operations, nor does it call the SetupItem method. In this case,
the assumption is that since the state of the item is non-nil, it has already
been initialized.

Cursor-Related Functions
This section describes functions related to creating and testing for cursor
objects.

CreateTargetCursor
CreateTargetCursor(class, dataArray)
Creates and returns a frame that encapsulates an array holding multiple
target items.

[p. 18-25]
class                  A symbol identifying the data class to be used for the
                                 returned object. Only routing formats registered under
                                 this class symbol can route this object.
          dataArray              An array of items for which a multiple-item target
                                 object is to be created. These can be soup entries, soup
                                 aliases, or any kind of NewtonScript object. The array
                                 items can be of mixed types.
          The object returned is a frame that encapsulates multiple target objects and
          can be stored in a soup. If you want to navigate the individual target items
          with a cursor, you can get a cursor by calling GetTargetCursor and
          passing it the object returned by CreateTargetCursor. For example:

multiItemTarget := CreateTargetCursor('|myClass:SIG|, anArray);
aCursor := GetTargetCursor(multiItemTarget, nil);
           Note that the built-in routing format protos are designed to handle multiple-
           item target objects by finding a format for each item. You can override this
           behavior if you design your own format to handle multiple-item target
           objects. For more information about handling multiple-item target objects,
           see “Using the Built-in Overview Data Class” (page 21-14) in Newton
           Programmer’s Guide.

          GetTargetCursor
          GetTargetCursor(target, param2)
          Returns a cursor for the target object.
          target                 The target object to be routed.
          param2                 Reserved for future use. Always set this parameter to
                                 nil.
          Note that this function always returns a cursor, regardless of whether the
          target parameter is multiple-item target object, a single target object, or nil.
          Of course, in the latter case, the cursor object will not point to any objects.
          Note that the object returned by the cursor method Entry may not always
          be a soup entry—it can be any NewtonScript object. If a cursor entry is a

[p. 18-26]
soup alias, it is automatically resolved when you access it by using one of the
cursor methods. If the alias cannot be resolved, the cursor method might
return the symbol 'deleted (if the item is removed while you are iterating
over the cursor), but usually it just skips over the unresolved item.
Subsequent calls to the cursor methods Next and Prev skip over the
unresolved item.
The cursor object returned by this function is not the same as a standard
soup cursor returned by the soup Query method. However, the cursor object
returned by this function can be used like a standard cursor in that it
responds to the cursor methods Entry (page 9-61), Next (page 9-63), and
Prev (page 9-64), described in Chapter 9, “Data Storage and Retrieval
Reference.” The use of other cursor methods is not supported.

TargetIsCursor
TargetIsCursor(target)
Returns true if the target object to be routed is a multiple-item target object,
or returns nil if it’s not.
target                 The target object to be routed.
You can use the function GetTargetCursor to obtain the cursor, even if
TargetIsCursor returns nil.
The TargetIsCursor method returns true for the multiple-item target
objects created by CreateTargetCursor, since these objects represent
flattened cursors.

Utility Functions and Methods
This section describes utility functions and methods used in the Routing
interface, in alphabetical order.

[p. 18-27]
AppInstalled
AppInstalled(appSymbol)
Informs the system that your application implements the AutoPutAway
method and wants to receive any messages that arrived for it before it was
installed. If your application uses an AutoPutAway method, you can call the
AppInstalled function from your application part InstallScript
function to let the system know that the application is present.
appSymbol              A symbol identifying your application.
The AppInstalled function prompts the In Box to send an AutoPutAway
message to the application for each In Box item that may have arrived for the
application before the application was installed.
Note that you must call the AppInstalled function using a deferred action,
like this:

AddDeferredCall(GetGlobalFn('AppInstalled),[kAppSymbol]);

ClassAppByClass
ClassAppByClass(dataClass)
Returns an array of application symbols corresponding to applications that
are registered to accept items of the specified data class. If no applications are
found with the specified data class, nil is returned.
dataClass              A symbol identifying a data class.

GetActiveView
app:GetActiveView()
Returns the view to which the GetTargetInfo message (page 12-11)
should be sent.
The Intelligent Assistant sends this message when the user initiates a routing
action through it. The message is sent to the frontmost view on the screen
that has the vApplication flag set in its viewFlags slot (not including
floating views, as indicated by the vFloating flag). The purpose of this

[p. 18-28]
method is to return the view to which the GetTargetInfo message should
be sent by the Intelligent Assistant, so that it can determine what object to
route. This is useful if there is more than one routing slip displayed, or if the
GetTargetInfo method must be executed in a specific context.
The default GetActiveView method implemented in the root view returns
the current receiver (self), which is the view to which this message is sent.
If this is not appropriate for your application, you should override this view
method in your application base view. This method should return the view
to which the GetTargetInfo message should be sent by the Intelligent
Assistant, so that it can determine what object to route.

GetItemTransport
GetItemTransport(item)
Returns the transport used for an item being sent or received.
item                   The item for which you want to get the transport.

GetRouteScripts
view:GetRouteScripts(targetInfoFrame)
Returns the value of the routeScripts slot, using full proto and parent
inheritance and starting in the context of self.
targetInfoFrame        The target information frame returned by the method
                       GetTargetInfo (page 12-11).
The system calls this method to build the list of application-specific routing
actions to show in the Action picker. When this method is called, self is the
Action button view.
You might want to override this method in your application if you decide to
build the routeScripts array dynamically. For more information, see the
section “Providing Application-Specific Routing Actions” (page 21-22) in
Newton Programmer’s Guide.

[p. 18-29]
RegAppClasses
RegAppClasses(appSymbol, dataClasses)
Registers an application to accept data of the specified classes.
appSymbol              A symbol identifying your application or transport that
                       is registering to handle this data. Specify the value of
                       the appSymbol slot of the application or transport.
dataClasses            An array of symbols identifying data classes that your
                       application can accept.
This registry is used when the user chooses to put away an In Box item. The
In Box displays a picker listing all the applications that have registered to
handle items with that data class. The user can choose which application the
item should be put away to. If the user chooses your application, it is sent the
PutAwayScript message, with the item to put away. The PutAwayScript
method should be able to handle data of all the classes for which you have
registered with RegAppClasses.

RegInboxApp
RegInboxApp(appSymbol, test)
Registers an application with the In Box to receive data from other
applications or non-Newton sources. Whenever a new item is added to the
In Box, the In Box checks the registered applications to find an owner for the
new item.
appSymbol              A symbol identifying your application.
test                   A string or a function object used to match an incoming
                       item with an application. If you specify a string, it is
                       compared with the title slot in the incoming item. If
                       the string in the title slot begins with the test string,
                       the item’s appSymbol slot is set to the value in your
                       application’s appSymbol slot.
                       If you specify a function object for test, the function is
                       called with the incoming item as its parameter. If the

[p. 18-30]
function returns true, the item’s appSymbol slot is set
                       to the value in your application’s appSymbol slot.

TransportNotify
TransportNotify(transportSym, message, paramArray)
Sends a message to a transport or to all transports.
transportSym           A symbol identifying the transport to which you want
                       to send a message. You can specify a transport group
                       symbol to send the message to the current (last-used for
                       sending, by the user) transport in that group. Specify
                       the symbol '_all to send the message to all transports.
message                A symbol that is the name of the message to send.
paramArray             An array of parameters to be passed with the message.
The TransportNotify function returns the return value of the message it
sent. If it is broadcasting to all transports, it returns the return value of the
last message it sent.
If transportSym is not the symbol '_all and the method does not exist in the
transport, the symbol 'NoMethod is returned.
If transportSym is not found, the symbol 'noTransport is returned.
The TransportNotify function is a mechanism that can be used by
applications to communicate directly to any number of transports without
making specific calls to a single transport.
There are three messages that the system currently sends to transports by
using TransportNotify. They are AppOpened (page 19-10), AppClosed
(page 19-8), and AppInFront (page 19-9).

[p. 18-31]
UnRegAppClasses
UnRegAppClasses(appSymbol)
Unregisters an application (and all its data classes) that had previously been
registered by the function RegAppClasses.
appSymbol              A symbol identifying your application.

▲ WA R N I N G
This function unregisters all data classes registered for the
application—even those that may have been registered by
other formats. ▲
It is recommended that you use UnRegTheseAppClasses instead of this
function in most cases.

UnRegInboxApp
UnRegInboxApp(appSymbol)
Unregisters an application that had previously been registered by the
function RegInboxApp.
appSymbol              A symbol identifying your application.

UnRegTheseAppClasses
UnRegTheseAppClasses(appSymbol, dataClasses)
Unregisters specific classes that an application had previously registered
with the function RegAppClasses. If all classes registered by an application
are unregistered, this function also unregisters the application.
appSymbol              A symbol identifying your application.
dataClasses            An array of symbols identifying data classes that you
                       want to unregister.

[p. 18-32]
Application-Defined Methods
        This section describes methods defined in an application to implement
        particular features.

        AutoPutAway
        app:AutoPutAway(item)
        Lets an application automatically put away a received item.
        When an item is received by the In Box, and the In Box can identify an
        application that can receive the item, the In Box sends the base view of
        the application the AutoPutAway message. This gives an application the
        opportunity to immediately receive and do something with an incoming
        item.
        item                   A frame that is the incoming In Box item.
        If the AutoPutAway method returns a non-nil value, it is assumed that the
        application handled the item and it may be deleted from the In Box,
        depending on the user’s preference.
        If nil is returned, the item is saved in the In Box.

        PutAwayScript
        app:PutAwayScript(item)
        Lets an application put away a received item as a result of the user choosing
        to put it away.
        When the user is viewing an In Box item and taps the Put Away button, and
        the In Box can identify one or more applications that can receive the item, the
        user is allowed to choose the application to which it is sent. The In Box sends
        the base view of that application the PutAwayScript message. This gives
        an application the opportunity to do something with the item.

[p. 18-33]
item                   A frame that is the In Box entry. Usually, you will be
                       interested only in the body slot of this frame; other slots
                       contain routing and transport information.
If the PutAwayScript method returns a non-nil value, it is assumed that
the application handled the item and it may be saved or deleted from the In
Box, depending on the user’s preference as set in the Put Away slip.
If nil is returned, the item is saved in the In Box and an alert is displayed
telling the user that the item could not be put away.
If your application defines this method, it must support putting away data of
all the classes for which it registered with the RegAppClasses function. If it
registers to handle multiple data classes and data of different classes needs to
be handled differently, it should check the class of the data it receives.
Some transports send multiple-item target objects. You might need to check
if the body slot contains such an object by using TargetIsCursor. If so,
you can get a cursor for the object by using GetTargetCursor, and then
iterate over the cursor to handle individual items.

ItemCompletionScript
app:ItemCompletionScript(item)
Alerts an application when an item’s state changes or when errors occur
while the item is being sent.
item                   The In/Out Box item whose state changed.
This message is sent to the base view of an application. It is sent only if the
completionScript slot in the item frame is set to true. To take advantage
of this callback mechanism, you must set the completionScript slot.

VerifyRoutingInfo
app:VerifyRoutingInfo(targetInfo, item)
The system sends this message to the base view of your application when the
routing slip is opened after the user chooses an action. This method gives
your application a chance to make modifications to the target object before it
is passed to the transport.

[p. 18-34]
targetInfo             A frame, containing target and targetView slots, as
                       returned by the GetTargetInfo method (page 12-11).
item                   An item frame, as obtained from the transport method
                       NewItem (page 19-28). From this frame you can derive
                       other information you might need, such as the transport
                       name. For more information about the item frame, see
                       the section “Item Frame” (page 22-2) in Newton
                       Programmer’s Guide.
This method should return targetInfo, modified if you want. If you return
nil from this function, the routing action is canceled without notice to the
user. (The OpenRoutingSlip function returns 'skipErrorMessage.)
Note that the VerifyRoutingInfo method is executed before the format’s
SetupItem method is executed, so you can make changes to the targetInfo
frame before it gets passed to SetupItem.
