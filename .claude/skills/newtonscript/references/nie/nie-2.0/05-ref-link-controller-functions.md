# Newton Internet Enabler 2.0 API guide — Interface Reference: Link Controller functions and methods (InetGrabLinkVerbose, InetReleaseLinkVerbose, IP address utilities, RegInetLinkStatusChange ...)

Source: NIE2API.PDF (Apple Computer, Inc., 1997), PDF pages 79-95, printed pages 1-67 to 1-83. Text extracted with `pdftotext -layout`; Mac Roman ligature/quote glyphs that pdftotext mis-decoded (fi, fl, curly quotes) were mapped back to the intended characters; running page headers removed, nothing else changed.

<!-- page 1-67 (pdf page 79) -->
```text
using the information supplied in the newLinkInfo frame. A new linkID is
allocated for the entry. That link ID is returned as the function value.
The InetAddNewLinkEntry function adds the new entry to the soup on the
default store. In contrast, the InetAddNewLinkEntryInternal function always
adds the new entry to the soup on the internal store.

InetAddNewLinkEntryInternal                                                    1
linkID InetAddNewLinkEntryInternal(newLinkInfo)
Installs a new link information entry on the user’s Newton and returns the
ID assigned to the entry.

Note
This function is the same as the InetAddNewLinkEntry
function, except that InetAddNewLinkEntryInternal always
creates the entry on the internal store. ◆
newLinkInfo           A link entry information frame, as described in "The
                      Link Entry Information Frame".
You can use the InetAddNewLinkEntryInternal function to install a new link
information entry in the Internet setup soup. The new link entry is created in
the internal store using the information supplied in the newLinkInfo frame. A
new linkID is allocated for the entry. That link ID is returned as the function
value.
The InetAddNewLinkEntryInternal function adds the new entry to the soup
on the internal store. In contrast, the InetAddNewLinkEntryInternal function
adds the new entry to the soup on the default store.

InetBuildStatusFrame                                                           1
statusFrame InetBuildStatusFrame( linkId, infoStatus, infoError,
          infoText1, infoText2, infoText3);
Builds a status frame that you can use with the InetDisplayStatus function.
The frame is returned as the function value.
linkId                The ID of the link.




Newton Internet Enabler Interface Reference                                  1-67
```

<!-- page 1-68 (pdf page 80) -->
```text
       infoStatus            The status of the operation. This is one of the symbols
                             described in "Status Code Constants" or the symbol
                             'Error if an error occurred.

       infoError             The error that caused the operation to fail. This slot is
                             only valid if the value of infoStatus is 'Error. The value
                             can be nil, an error code, or an exception symbol.
       infoText1             A brief description of the state of the operation. This
                             description is expected to be three words or less.
       infoText2             A succinct description of the state of the operation. This
                             description is expected to be approximately ten words
                             or less.
       infoText3             A detailed description of the state of the operation. This
                             description is expected to be more than ten words long.

       InetCancelCurrentRequest                                                           1
       InetCancelCurrentRequest(linkId)
       Cancels any active request on the specified link.
       linkId                The ID of the link that you want to cancel. Specify nil to
                             use the default link ID.
       The InetCancelCurrentRequest function cancels any active requests on the
       link specified by linkId.

       InetCancelLink                                                                     1
       InetCancelLink(linkId, clientContext, clientCallback)
       Cancels an InetGrabLinkVerbose (or InetGrabLink) operation that is in
       progress.
       linkID                The ID of the link that you want to cancel. Specify nil to
                             use the default link ID.
       clientContext         The client context, as described in the section "The
                             Client Context Parameter".
       clientCallback        The client callback function, as described in the section
                             "The Link Controller Callback Function Format".



1-68   Newton Internet Enabler Interface Reference
```

<!-- page 1-69 (pdf page 81) -->
```text
The InetCancelLink function cancels an InetGrabLinkVerbose (or
InetGrabLink) request that is in progress.

The InetGrabLink and InetGrabLinkVerbose functions are described on
page 1-75.

InetDisconnectLink                                                                1
InetDisconnectLink(linkId, clientContext, clientCallback)
Disconnects a link no matter how many clients are using the link.
linkID                The ID of the link that you want to cancel. Specify nil to
                      use the default link ID.
clientContext         The client context, as described in the section "The
                      Client Context Parameter".
clientCallback        The client callback function, as described in the section
                      "The Link Controller Callback Function Format".
The InetDisconnectLink function disconnects a link directly without needing
to close all of the applications that are using it. Note that this function
ignores the “stay connected” preference set by the user in the Internet Setup
application.

WARNING
The InetDisconnectLink function is intended for use only by
special purpose utility programs. Do not use this function
unless you are certain that it is the right thing to do. ◆

InetDisplayStatus                                                                 1
statusView InetDisplayStatus(linkId, statusView, status)
Displays status information about a link on the user’s Newton screen.
linkID                The ID of the link for which you want to display status
                      information. This must be an active link. Specify nil to
                      use the default link ID.
statusView            The view to use for displaying the status. The view
                      must be based on protoStatusTemplate. If you provide a
                      template, InetDisplayStatus opens the view for you. If


Newton Internet Enabler Interface Reference                                  1-69
```

<!-- page 1-70 (pdf page 82) -->
```text
                             you supply nil as the value of this parameter,
                             InetDisplayStatus creates and opens a new view for
                             you.
       status                A status frame, such as the one passed to your
                             InetGrabLinkVerbose (or InetGrabLink) callback
                             function. The format of this frame is described in the
                             section “The Link Controller Status Frame” beginning
                             on page 1-54. Also see "InetBuildStatusFrame" for more
                             information.If you supply nil as the value of this
                             parameter and statusView is not nil, InetDisplayStatus
                             removes the status display from the screen.
       The InetDisplayStatus function displays link status information on the
       Newton screen. The view also contains a Stop button that the user can tap to
       cancel a grab link operation. If the grab gets cancelled, you can keep the view
       open and continue to display your own application status. To do so, follow
       these steps:
       1. Set the value of the appSymbol slot in the status view to reference your
          application. For example:
          myStatusView.appSymbol := kAppSymbol;

       2. Implement a cancel script in your base view. When the user taps the Stop
          button, the status view calls a 'CancelScript(reason) script in your base
          view. You can implement this script to respond to the stop button.
       The InetDisplayStatus function returns the view that it used to display the
       status. You can use this for future calls to this function.

       Note
       To create a new status view for display on the screen, specify
       nil as the value of the statusView parameter. Newton Internet
       Enabler will create the view and return it as the function
       value.

       To remove the status view from the screen, specify nil as the
       value of the status parameter and specify a view (not nil) as
       the value of the statusView parameter. ◆




1-70   Newton Internet Enabler Interface Reference
```

<!-- page 1-71 (pdf page 83) -->
```text
InetGetAllLinksStatus                                                            1
linksStatusFrame InetGetAllLinksStatus()
The InetGetAllLinksStatus function returns a frame that specifies the status
of all known links. If there are no available links, the InetGetAllLinksStatus
function returns nil or a frame containing empty arrays.

WARNING
Since the user can add or remove available links at any time
by using the Internet Setup application, you must be careful
about caching the results of the InetGetAllLinksStatus
function. ◆
The linksStatusFrame contains three slots, each of which is an array with one
entry for each available link.

Slot descriptions
LinkIDS               An array that contains the ID of each available link.
statuses              An array that contains the status code for each available
                      link. Each entry in this array is a status code value, as
                      described in the section "Status Code Constants".
names                 An array that contains the name for each available link.
                      Each entry in this array is the string name that the user
                      specified when defining the link configuration in the
                      Internet Setup application.
The following is an example of the linksStatusFrame:
{
    LinkIDs [1,2,3]
    statuses ['connected, 'idle, 'idle],
    names ["Best", "Scruznet", "Compuserve"]
}

Note
The InetGetAllLinksStatus function is a synchronous call
that raises an exception if it encounters any problems. ◆




Newton Internet Enabler Interface Reference                                1-71
```

<!-- page 1-72 (pdf page 84) -->
```text
       InetGetDefaultLinkID                                                            1
       linkID InetGetDefaultLinkID()
       The InetGetDefaultLinkID function returns the ID of the default link. This is
       the ID that the Newton system software uses when you specify nil as the
       value of the linkID parameter for one of the other link controller functions.

       InetGetIPAddress                                                                1
       addrArray InetGetIPAddress(addrSymbol);
       Returns the IP address specified by addrSymbol as an array of four integers.
       addrSymbol            A symbol defining the address that you want returned.
                             You can use one of the following symbols:
                             'localAddressSpecifies that you want the current IP
                                          address of the Newton device. If the
                                          Newton is not connected, nil is returned.
                             'gatewayAddressSpecifies that you want the current IP
                                          address of the gateway to which the
                                          Newton device is connected. If the
                                          Newton is not connected, nil is returned.
       The InetGetIPAddress function returns an address array, as described in "The
       Address Array Parameter".

       InetGetLinkEntry                                                                1
       linkEntry InetGetLinkEntry(linkID)
       Returns the link entry information frame associated with linkId.
       linkID                The ID of the link. Specify nil to use the default link ID.
       The InetGetLinkEntry function returns the link entry information frame for
       the link linkID. For information about the format of link entry information
       frames, see "The Link Entry Information Frame".




1-72   Newton Internet Enabler Interface Reference
```

<!-- page 1-73 (pdf page 85) -->
```text
InetGetLinkStatus                                                                 1
status InetGetLinkStatus(linkID)
Returns the status of a link.
linkID                The ID of the link. Specify nil to use the default link ID.
The InetGetLinkStatus function returns the status of the link linkID. The
status value is one of the status code constants, as described in the section
"Status Code Constants".

Note
The InetGetLinkStatus function is a synchronous function
that raises an exception if it encounters any problems. ◆

InetGrabLinkVerbose                                                               1
InetGrabLinkVerbose(linkId, clientContext, clientCallback)
Provides access to a link. This function is almost the same as the
InetGrabLink function, which is described in the next section.
InetGrabLinkVerbose differs from InetGrabLink in that InetGrabLinkVerbose
displays a progress bar while the connection is being established.
linkID                The ID of the link that you want to access. Specify nil to
                      use the default link ID.
clientContext         The client context, as described in the section "The
                      Client Context Parameter".
clientCallback        The client callback function, as described in the section
                      "The Link Controller Callback Function Format".
The InetGrabLinkVerbose function attempts to access a link and calls your
callback function with the status and error code for that operation. It displays
a progress bar on the Newton screen while connecting.
The Newton system software calls your clientCallback function repeatedly
while attempting to connect, supplying you with the current status. The
InetGrabLinkVerbose operation does not complete until the returned status is
'connected.




Newton Internet Enabler Interface Reference                                     1-73
```

<!-- page 1-74 (pdf page 86) -->
```text
       If the InetGrabLinkVerbose operation fails, the err parameter to the
       clientCallback function indicates the reason. Otherwise, the value of the err
       parameter is nil.

       Note
       The InetGrabLinkVerbose function is new to version 2.0 of
       Newton Internet Enabler, and is considered a replacement
       for the earlier InetGrabLink function; however, the older
       function InetGrabLink is still supported. ◆

       InetGrabLink                                                                      1
       InetGrabLink(linkId, clientContext, clientCallback)
       Provides access to a link. This function is almost the same as the
       InetGrabLinkVerbose function, which is described in the previous section.
       InetGrabLink differs from InetGrabLinkVerbose in that InetGrabLink does not
       display a progress bar while the connection is being established.
       linkID                The ID of the link that you want to access. Specify nil to
                             use the default link ID.
       clientContext         The client context, as described in the section "The
                             Client Context Parameter".
       clientCallback        The client callback function, as described in the section
                             "The Link Controller Callback Function Format".
       The InetGrabLink function attempts to access a link and calls your callback
       function with the status and error code for that operation.
       The Newton system software calls your clientCallback function repeatedly
       while attempting to connect, supplying you with the current status. The
       InetGrabLink operation does not complete until the returned status is
       'connected.

       If the InetGrabLink operation fails, the err parameter to the clientCallback
       function indicates the reason. Otherwise, the value of the err parameter is
       nil.




1-74   Newton Internet Enabler Interface Reference
```

<!-- page 1-75 (pdf page 87) -->
```text
Note
As of version 2.0 of Newton Internet Enabler, the
InetGrabLinkVerbose function is preferred to InetGrabLink
because it adds a progress display during connection. ◆

InetIPAddressToString                                                            1
string InetIPAddressToString(addrArray)
Converts an array representation of an IP address into a four-octet string
representation.
addrArray             A four-integer array representation of an IP address, as
                      described in "The Address Array Parameter".
The InetIPAddressToString function converts an address array into a
four-octet string. The string representation is described in "The Address
String Parameter" and the array representation is described in "The Address
Array Parameter".

InetIPStringToAddress                                                            1
addrArray InetIPStringToAddress(str)
Converts a four-octet string representation of an IP address into a
four-element integer array representation.
str                   A four-octet string representation of an IP address, as
                      described in "The Address String Parameter".
The InetIPStringToAddress function converts an address string into an
address array. The string representation is described in "The Address String
Parameter" and the array representation is described in "The Address Array
Parameter".

InetIsSameIPAddress                                                              1
Boolean InetIsSameIPAddress(addrArray1, addrArray2)
Determines if the two addresses are equal and valid.
addrArray1            A four-integer array representation of an IP address, as
                      described in "The Address Array Parameter".



Newton Internet Enabler Interface Reference                                  1-75
```

<!-- page 1-76 (pdf page 88) -->
```text
       addrArray2            A four-integer array representation of an IP address, as
                             described in "The Address Array Parameter".
       The InetIsSameIPAddress function returns true if addrArray1 and addrArray2
       are valid and identical; otherwise, InetIsSameIPAddress returns nil.

       InetIsSameIPAddressStr                                                           1
       Boolean InetIsSameIPAddressStr(str1, str2)
       Determines if the two addresses are equal and valid.
       str1                  A four-octet string representation of an IP address, as
                             described in "The Address String Parameter".
       str2                  A four-octet string representation of an IP address, as
                             described in "The Address String Parameter".
       The InetIsSameIPAddressStr function returns true if str1 and str2 are valid
       and identical; otherwise, InetIsSameIPAddress returns nil.

       Note
       The comparison performed by InetIsSameIPAddressStr is not
       a simple string comparison. The InetIsSameIPAddressStr
       converts str1 and str2 into IP addresses before comparing.
       For example, the following two strings are considered equal
       by this function: “123.045.012.034” and “123.45.12.34”.

       InetIsValidIPAddress                                                             1
       Boolean InetIsValidIPAddress(addrArray)
       Determines if the two addresses are equal and valid.
       addrArray             A four-integer array representation of an IP address, as
                             described in "The Address Array Parameter".
       The InetIsValidIPAddress function returns true if addrArray is a valid
       four-integer address array; otherwise, InetIsValidIPAddress returns nil.




1-76   Newton Internet Enabler Interface Reference
```

<!-- page 1-77 (pdf page 89) -->
```text
InetIsValidIPAddressStr                                                          1
Boolean InetIsValidIPAddressStr(str)
Determines if the two specified address string is a valid address.
str                   A four-octet string representation of an IP address, as
                      described in "The Address String Parameter".
The InetIsValidIPAddressStr function returns true if str is a valid four-octed
IP address string; otherwise, InetIsValidIPAddressStr returns nil.

InetIsZeroIPAddress                                                              1
Boolean InetIsZeroIPAddress(addrArray)
Determines if the specified address is the zero IP address.
addrArray             A four-integer array representation of an IP address, as
                      described in "The Address Array Parameter".
The InetIsZeroIPAddress function returns true if addrArray is [0, 0, 0, 0];
otherwise, InetIsZeroIPAddress returns nil.

InetOpenConnectionSlip                                                           1
view InetOpenConnectionSlip(linkId, clientContext, clientCallback)
Opens a connection slip for the link. The user can change link information
with the slip.
linkID                The ID of the link for which you want to open a
                      connection slip. Specify nil to use the default link ID.
clientContext         The client context, as described in the section "The
                      Client Context Parameter".
clientSlipCallback    A client callback function that receives a single
                      parameter. This parameter is a symbol with one of the
                      following values: 'connect or 'close.
The InetOpenConnectionSlip function displays a connection slip on the screen
to allow the user to change to a different link or override the current
worksite or phone number information. The user can complete the slip by
tapping the Connect button or by tapping the Close box.



Newton Internet Enabler Interface Reference                                  1-77
```

<!-- page 1-78 (pdf page 90) -->
```text
       Your clientCallback function is called after the slip has been completed by the
       user. If your callback is called with the 'close symbol, it means that the user
       has canceled the connection by tapping the Close box in the slip. If your
       callback is called with the 'connect symbol, it means that the user has tapped
       the Connect button in the slip and that you should call InetGrabLinkVerbose
       (or InetGrabLink) to proceed with the connection process.
       If the link is already open, InetOpenConnectionSlip does not open a slip. In
       this case, InetOpenConnectionSlip calls your callback function with 'connect,
       which means that you can proceed as if the user had tapped the Connect
       button.
       The InetOpenConnectionSlip function returns the open slip view or nil if it
       does not open a slip.

       IMPORTANT
       Newton recommends that you call InetOpenConnectionSlip
       before calling InetGrabLinkVerbose (or InetGrabLink) to
       allow users the opportunity to change the connection
       settings. ◆

       InetReleaseLinkVerbose                                                            1
       InetReleaseLinkVerbose(linkId, clientContext, clientCallback)
       Relinquishes access to a link. If this is the last application to release the link,
       displays a progress bar while the link is being released. This function is
       almost the same as the InetReleaseLink function, which is described in the
       next section. InetReleaseLinkVerbose differs from InetReleaseLink in that
       InetReleaseLinkVerbose displays a progress bar while the connection is being
       released.


       linkID                The ID of the link that you want to release. Specify nil
                             to use the default link ID.
       clientContext         The client context, as described in the section "The
                             Client Context Parameter".
       clientCallback        The client callback function, as described in the section
                             "The Link Controller Callback Function Format".



1-78   Newton Internet Enabler Interface Reference
```

<!-- page 1-79 (pdf page 91) -->
```text
The InetReleaseLinkVerbose function releases your access to a link and
displays a progress bar to the user while the link is being released (if the link
does not have any additional clients).

Note
If the user has enabled a “stay connected” time in the link
entry, then InetReleaseLinkVerbose does not necessarily
drop the link, even if it does not have any additional clients.
When the count goes to zero and a “stay connected” time
has been enabled, the Newton Internet Enabler software
displays an indicator on the user’s screen (a blinking star at
the top center of the screen). The user can tap that indicator
to open a slip that can be used to release the link. If another
InetGrabLinkVerbose (or InetGrabLink) call is issued for the
link before the timeout completes, the link is not released. ◆
Your clientCallback function is called after the link has been released. The
status of the link at that time will depend on its use by other applications.

Note
The InetReleaseLinkVerbose function is new to version 2.0 of
Newton Internet Enabler, and is considered a replacement
for the earlier InetReleaseLink function; however, the older
function InetReleaseLink is still supported. ◆

IMPORTANT
Newton recommends that you call InetReleaseLinkVerbose
(or InetReleaseLink) whenever you no longer need to
perform communications over the link for fifteen minutes or
longer. ◆

InetReleaseLink                                                                   1
InetReleaseLink(linkId, clientContext, clientCallback)
Relinquishes access to a link. This function is almost the same as the
InetReleaseLinkVerbose function, which is described in the previous section.
InetReleaseLink differs from InetReleaseLinkVerbose in that InetReleaseLink
does not display a progress bar while the connection is being established.



Newton Internet Enabler Interface Reference                                     1-79
```

<!-- page 1-80 (pdf page 92) -->
```text
       linkID                The ID of the link that you want to release. Specify nil
                             to use the default link ID.
       clientContext         The client context, as described in the section "The
                             Client Context Parameter".
       clientCallback        The client callback function, as described in the section
                             "The Link Controller Callback Function Format".
       The InetReleaseLink function releases your access to a link. If the link does
       not have any additional clients, it may close down.

       Note
       If the user has enabled a “stay connected” time in the link
       entry, then InetReleaseLink does not necessarily drop the
       link, even if it does not have any additional clients. When
       the count goes to zero and a “stay connected” time has been
       enabled, the Newton Internet Enabler software displays an
       indicator on the user’s screen (a blinking star at the top
       center of the screen). The user can tap that indicator to open
       a slip that can be used to release the link. If another
       InetGrabLinkVerbose (or InetGrabLink) call is issued for the
       link before the timeout completes, the link is not released. ◆
       Your clientCallback function is called after the link has been released. The
       status of the link at that time will depend on its use by other applications.

       Note
       As of version 2.0 of Newton Internet Enabler, the
       InetReleaseLinkVerbose function is preferred to
       InetReleaseLink because it adds a progress display during
       connection. ◆

       IMPORTANT
       Newton recommends that you call InetReleaseLinkVerbose
       (or InetReleaseLink) whenever you no longer need to
       perform communications over the link for fifteen minutes or
       longer. ◆




1-80   Newton Internet Enabler Interface Reference
```

<!-- page 1-81 (pdf page 93) -->
```text
InetSetDefaultLinkID                                                              1
InetSetDefaultLinkID(linkId)
Establishes which link is the default link.
linkID                The ID of the link that you want to become the default
                      link ID.
The InetSetDefaultLinkID function establishes linkId as the default link ID.
The Newton Internet Enabler software uses the default link ID whenever you
pass nil as the value of a linkID parameter. For more information about the
default link ID, see "The Link Identifier Parameter".

RegInetLinkStatusChange                                                           1
symbol RegInetLinkStatusChange(symbol, clientContext, clientCallback);
Registers your application for notification of link status change.
symbol                A unique symbol that identifies your application.
clientContext         The client context, as described in the section "The
                      Client Context Parameter".
clientCallback        The client callback function, as described in the section
                      "The Link Controller Callback Function Format".
You can call the RegInetLinkStatusChange function if you want your
application to be notified when a connection has been established or
released. You can call this function at any time after the Newton Internet
Enabler code has loaded. For more information on determining if NIE is
loaded, see “Determining if NIE Is Ready for Use” beginning on page 1-35.
The RegInetLinkStatusChange function returns the symbol that you passed in
to identify your application. You should use symbol as the value of the
isRegistered slot of any callback frames that you supply to NIE functions, as
the symbol notifies the system software that you have registered for change
notification.
For more information about link status change notification, see "Registering
Your Application for Status Change Notification".




Newton Internet Enabler Interface Reference                                  1-81
```

<!-- page 1-82 (pdf page 94) -->
```text
       UnRegInetLinkStatusChange                                                       1
       UnRegInetLinkStatusChange(symbol);
       Unregisters your application for receiving notification of link status change.
       symbol                A unique symbol that identifies your application. This
                             must be the same symbol as was previously passed to
                             the RegInetLinkStatusChange function.
       The UnRegInetLinkStatusChange function unregisters your application from
       receiving notification of status link changes.
       For more information about link status change notification, see "Registering
       Your Application for Status Change Notification".


       Domain Name Service Functions and Methods                                       1
       This section describes the functions and methods that you can use to access
       the domain name service (DNS).
       Each of the DNS functions returns an array of frames as its result, as
       described in "The Domain Name Service Callback Function Format".

       DNSCancelRequests                                                               1
       DNSCancelRequests(clientContext, clientCallback)
       Cancels outstanding domain name server requests.
       clientContext         The client context, as described in the section "The
                             Client Context Parameter".
       clientCallback        The client callback function. This function is called with
                             no parameters, in contrast to the other DNS callback
                             functions.
       The DNSCancelRequests function cancels any outstanding domain name
       service requests that have been made by the client with context clientContext.
       You must supply the same value for clientContext as you did when you made
       the DNS request.
       Newton Internet Enabler will not call the callback functions for any DNS
       requests that get cancelled.



1-82   Newton Internet Enabler Interface Reference
```

<!-- page 1-83 (pdf page 95) -->
```text
WARNING
The callback function that you supply to DNSCancelRequests
does not have any parameters. This is different from the
other DNS callback functions. ◆

DNSGetAddressFromName                                                           1
DNSGetAddressFromName(nameString, clientContext,clientCallback)
Translates a domain name into its corresponding Internet address.
nameString            An Internet domain name string.
clientContext         The client context, as described in the section "The
                      Client Context Parameter".
clientCallback        The client callback function, as described in the section
                      "The Domain Name Service Callback Function Format".
The DNSGetAddressFromName function resolves the domain name nameString
into an IP address. DNSGetAddressFromName fills in the resultIPAddress slot in
a DNS results frame, as described in the section “The Domain Name Service
Callback Function Format” beginning on page 1-65, and calls your callback
function with the result code and that frame as parameters. The following is
an example of a results frame for the DNSGetAddressFromName function:
[
    {
    type kDNSAddressType,
    targetDomainName "newton.com.",
    resultIPAddress [155,227,54,3],
    }
]

The result code is nil if the function succeeded; otherwise, the result code is
one of the error codes described in the section “DNS Error Codes” beginning
on page 1-39.
If nameString ends with the period ('.') character, the string is assumed to be
in conformance with RFC 1123. If nameString does not end with the period
character, DNSGetAddressFromName attempts to complete the name as follows:
■ DNSGetAddressFromName first appends a period to a copy of nameString and
    attempts name resolution with that string.



Newton Internet Enabler Interface Reference                                  1-83
```
