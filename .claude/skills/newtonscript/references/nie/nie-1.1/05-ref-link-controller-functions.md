# Newton Internet Enabler 1.1 API guide — Interface Reference: Link Controller functions and methods

Source: nie11api.pdf (Apple Computer, Inc., 1996), PDF pages 70-78, printed pages 1-58 to 1-66. Text extracted with `pdftotext -layout`; running page headers removed, nothing else changed.

<!-- page 1-58 (pdf page 70) -->
```text
       Link Controller Functions and Methods                                          1
       This section describes the link controller functions and methods.


       InetAddNewLinkEntry                                                            1
       linkID InetAddNewLinkEntry(newLinkInfo)
       Installs a new link information entry on the user’s Newton and returns the
       ID assigned to the entry.
       newLinkInfo           A link entry information frame, as described in “The
                             Link Entry Information Frame” on page 1-51.
       You can use the InetAddNewLinkEntry function to install a new link
       information entry in the Internet setup soup. The new link entry is created
       using the information supplied in the newLinkInfo frame. A new linkID is
       allocated for the entry. That link ID is returned as the function value.
       The InetAddNewLinkEntry function adds the new entry to the soup on
       the default store. In contrast, the InetAddNewLinkEntryInternal
       function always adds the new entry to the soup on the internal store.


       InetAddNewLinkEntryInternal                                                    1
       linkID InetAddNewLinkEntryInternal(newLinkInfo)
       Installs a new link information entry on the user’s Newton and returns the
       ID assigned to the entry.

       Note
       This function is the same as the InetAddNewLinkEntry
       function, except that InetAddNewLinkEntryInternal
       always creates the entry on the internal store. ◆
       newLinkInfo           A link entry information frame, as described in “The
                             Link Entry Information Frame” on page 1-51.
       You can use the InetAddNewLinkEntryInternal function to install a
       new link information entry in the Internet setup soup. The new link entry is
       created in the internal store using the information supplied in the



1-58   Newton Internet Enabler Interface Reference
```

<!-- page 1-59 (pdf page 71) -->
```text
newLinkInfo frame. A new linkID is allocated for the entry. That link ID is
returned as the function value.
The InetAddNewLinkEntryInternal function adds the new entry to the
soup on the internal store. In contrast, the
InetAddNewLinkEntryInternal function adds the new entry to the soup
on the default store.


InetCancelCurrentRequest                                                          1
InetCancelCurrentRequest(linkId)
Cancels any active request on the specified link.
linkId                The ID of the link that you want to cancel. Specify nil
                      to use the default link ID.
The InetCancelCurrentRequest function cancels any active requests on
the link specified by linkId.


InetCancelLink                                                                    1
InetCancelLink(linkId, clientContext, clientCallback)
Cancels an InetGrabLink operation that is in progress.
linkID                The ID of the link that you want to cancel. Specify nil
                      to use the default link ID.
clientContext         The client context, as described in the section “The
                      Client Context Parameter” on page 1-49.
clientCallback        The client callback function, as described in the section
                      “The Link Controller Callback Function Format” on
                      page 1-50.
The InetCancelLink function cancels an InetGrabLink request that is in
progress.
The InetGrabLink function is described on page 1-64.




Newton Internet Enabler Interface Reference                                   1-59
```

<!-- page 1-60 (pdf page 72) -->
```text
       InetDisconnectLink                                                                1
       InetDisconnectLink(linkId, clientContext, clientCallback)
       Disconnects a link no matter how many clients are using the link.
       linkID                The ID of the link that you want to cancel. Specify nil
                             to use the default link ID.
       clientContext         The client context, as described in the section “The
                             Client Context Parameter” on page 1-49.
       clientCallback        The client callback function, as described in the section
                             “The Link Controller Callback Function Format” on
                             page 1-50.
       The InetDisconnectLink function disconnects a link directly without
       needing to close all of the applications that are using it. Note that this
       function ignores the hang-up time preference set by the user in the Internet
       Setup application.

       WARNING
       The InetDisconnectLink function is intended for use
       only by special purpose utility programs. Do not use this
       function unless you are certain that it the right thing to do.
        ▲


       InetDisplayStatus                                                                 1
       statusView InetDisplayStatus(linkId, statusView, status)
       Displays status information about a link on the user’s Newton screen.
       linkID                The ID of the link for which you want to display status
                             information. This must be an active link. Specify nil to
                             use the default link ID.
       statusView            The view to use for displaying the status. The view
                             must be based on protoStatusTemplate.

                             If you provide a template, InetDisplayStatus opens
                             the view for your. If you supply nil as the value of this


1-60   Newton Internet Enabler Interface Reference
```

<!-- page 1-61 (pdf page 73) -->
```text
                      parameter, InetDisplayStatus creates and opens a
                      new view for you.
status                A status frame, such as the one passed to your
                      InetGrabLink callback function. The format of this
                      frame is described in the section “The Link Controller
                      Status Frame” beginning on page 1-50.

                      If you supply nil as the value of this parameter and
                      statusView is not nil, InetDisplayStatus removes
                      the status display from the screen.
The InetDisplayStatus function displays link status information on the
Newton screen. The view also contains a Stop button that the user can tap to
cancel a grab link operation. If the grab gets cancelled, you can keep the view
open and continue to display your own application status. To do so, follow
these steps:
1. Set the value of the appSymbol slot in the status view to reference your
   application. For example:

    myStatusView.appSymbol := kAppSymbol;

2. Implement a cancel script in your base view. When the user taps the Stop
   button, the status view calls a 'CancelScript(reason) script in your
   base view. You can implement this script to respond to the stop button.
The InetDisplayStatus function returns the view that it used to display
the status. You can use this for future calls to this function.

Note
To create a new status view for display on the screen, specify
nil as the value of the statusView parameter. Newton Internet
Enabler will create the view and return it as the function
value.

To remove the status view from the screen, specify nil as
the value of the status parameter and specify a view (not
nil) as the value of the statusView parameter. ◆



Newton Internet Enabler Interface Reference                                1-61
```

<!-- page 1-62 (pdf page 74) -->
```text
       InetGetAllLinksStatus                                                           1
       linksStatusFrame InetGetAllLinksStatus()
       The InetGetAllLinksStatus function returns a frame that specifies the
       status of all known links. If there are no available links, the
       InetGetAllLinksStatus function returns nil or a frame containing
       empty arrays.

       WARNING
       Since the user can add or remove available links at any time
       by using the Internet Setup application, you must be careful
       about caching the results of the InetGetAllLinksStatus
       function. ▲
       The linksStatusFrame contains three slots, each of which is an array with one
       entry for each available link.

       Slot descriptions
       LinkIDS               An array that contains the ID of each available link.
       statuses              An array that contains the status code for each available
                             link. Each entry in this array is a status code value, as
                             described in the section “Status Code Constants” on
                             page 1-31.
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




1-62   Newton Internet Enabler Interface Reference
```

<!-- page 1-63 (pdf page 75) -->
```text
Note
The InetGetAllLinksStatus function is a synchronous
call that raises an exception if it encounters any problems. ◆

InetGetDefaultLinkID                                                           1
linkID InetGetDefaultLinkID()
The InetGetDefaultLinkID function returns the ID of the default link.
This is the ID that the Newton system software uses when you specify nil
as the value of the linkID parameter for one of the other link controller
functions.


InetGetLinkEntry                                                               1
linkEntry InetGetLinkEntry(linkID)
Returns the link entry information frame associated with linkId.
linkID                The ID of the link. Specify nil to use the default link ID.
The InetGetLinkEntry function returns the link entry information frame
for the link linkID. For information about the format of link entry
information frames, see “The Link Entry Information Frame” on page 1-51.


InetGetLinkStatus                                                              1
InetGetLinkStatus(linkID)
Returns the status of a link.
linkID                The ID of the link. Specify nil to use the default link ID.
The InetGetLinkStatus function returns the status of the link linkID. The
status value is one of the status code constants, as described in the section
“Status Code Constants” on page 1-31..

Note
The InetGetLinkStatus function is a synchronous
function that raises an exception if it encounters any
problems. ◆



Newton Internet Enabler Interface Reference                                  1-63
```

<!-- page 1-64 (pdf page 76) -->
```text
       InetGrabLink                                                                      1
       InetGrabLink(linkId, clientContext, clientCallback)
       Provides access to a link.
       linkID                The ID of the link that you want to access. Specify nil
                             to use the default link ID.
       clientContext         The client context, as described in the section “The
                             Client Context Parameter” on page 1-49.
       clientCallback        The client callback function, as described in the section
                             “The Link Controller Callback Function Format” on
                             page 1-50.
       The InetGrabLink function attempts to access a link and calls your
       callback function with the status and error code for that operation.
       The Newton system software calls your clientCallback function repeatedly
       while attempting to connect, supplying you with the current status. The
       InetGrabLink operation does not complete until the returned status is
       'connected.
       If the InetGrabLink operation fails, the err parameter to the clientCallback
       function indicates the reason. Otherwise, the value of the err parameter is
       nil.


       InetOpenConnectionSlip                                                            1
       view InetOpenConnectionSlip(linkId, clientContext, clientCallback)
       Opens a connection slip for the link. The user can change link information
       with the slip.
       linkID                The ID of the link for which you want to open a
                             connection slip. Specify nil to use the default link ID.
       clientContext         The client context, as described in the section “The
                             Client Context Parameter” on page 1-49.




1-64   Newton Internet Enabler Interface Reference
```

<!-- page 1-65 (pdf page 77) -->
```text
clientSlipCallback    A client callback function that receives a single
                      parameter. This parameter is a symbol with one of the
                      following values: 'connect or 'close.
The InetOpenConnectionSlip function displays a connection slip on the
screen to allow the user to change to a different link or override the current
worksite or phone number information. The user can complete the slip by
tapping the Connect button or by tapping the Close box.
Your clientCallback function is called after the slip has been completed by the
user. If your callback is called with the 'close symbol, it means that the
user has canceled the connection by tapping the Close box in the slip. If your
callback is called with the 'connect symbol, it means that the user has
tapped the Connect button in the slip and that you should call
InetGrabLink to proceed with the connection process.
If the link is already open, InetOpenConnectionSlip does not open a
slip. In this case, InetOpenConnectionSlip calls your callback function
with 'connect, which means that you can proceed as if the user had tapped
the Connect button.
The InetOpenConnectionSlip function returns the open slip view or nil
if it does not open a slip.

IMPORTANT
Apple recommends that you call
InetOpenConnectionSlip before calling InetGrabLink
to allow users the opportunity to change the connection
settings. ▲

InetReleaseLink                                                                  1
InetReleaseLink(linkId, clientContext, clientCallback)
Relinquishes access to a link.
linkID                The ID of the link that you want to release. Specify nil
                      to use the default link ID.




Newton Internet Enabler Interface Reference                                 1-65
```

<!-- page 1-66 (pdf page 78) -->
```text
       clientContext         The client context, as described in the section “The
                             Client Context Parameter” on page 1-49.
       clientCallback        The client callback function, as described in the section
                             “The Link Controller Callback Function Format” on
                             page 1-50.
       The InetReleaseLink function releases your access to a link. If the link
       does not have any additional clients, it may close down.

       Note
       If the user has enabled a release link timeout in the link
       entry, then InetReleaseLink does not necessarily drop
       the link, even if it does not have any additional clients.
       When the count goes to zero and a release link timeout has
       been enabled, the Newton Internet Enabler software
       displays an indicator on the user’s screen (a blinking star at
       the top center of the screen). The user can tap that indicator
       to open a slip that can be used to release the link. If another
       InetGrabLink call is issued for the link before the timeout
       completes, the link is not released. ◆
       Your clientCallback function is called after the link has been released. The
       status of the link at that time will depend on its use by other applications.

       IMPORTANT
       Apple recommends that you call InetReleaseLink
       whenever you no longer need to perform communications
       over the link for fifteen minutes or longer. ▲

       InetSetDefaultLinkID                                                              1
       InetSetDefaultLinkID(linkId)
       Establishes which link is the default link.
       linkID                The ID of the link that you want to become the default
                             link ID.
       The InetSetDefaultLinkID function establishes linkId as the default link
       ID. The Newton Internet Enabler software uses the default link ID whenever


1-66   Newton Internet Enabler Interface Reference
```
