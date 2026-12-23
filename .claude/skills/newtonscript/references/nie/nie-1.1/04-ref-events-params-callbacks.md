# Newton Internet Enabler 1.1 API guide — Interface Reference: events, function parameter information, callback formats, link entry frame, DNS results frame

Source: nie11api.pdf (Apple Computer, Inc., 1996), PDF pages 58-69, printed pages 1-46 to 1-57. Text extracted with `pdftotext -layout`; running page headers removed, nothing else changed.

<!-- page 1-46 (pdf page 58) -->
```text
                      The connection was lost due to a failure of the
                      authentication initiated by the local host..
       kInetErrConnLossFromLowerLinkFailure
                      The connection was lost due to a failure at a lower link
                      level.
       kInetErrConnLossUnspecifiedReason
                      The connection was lost for an unspecified reason.
       kInetErrConnLossFromMaxRemoteInitAuthFail
                      The connection was lost due to the remote host
                      exceeding the maximum number of authentication
                      initiations.
       kInetErrConnLossFromMaxLocalInitAuthFail
                      The connection was lost due to the local host exceeding
                      the maximum number of authentication initiations.
       kInetErrConnLossFromMngmntDeactivation
                      The connection was lost due to an internal deactivation
                      request.
       kInetErrConnLossFromNoIpAddr
                      The connection was lost because no valid IP address
                      was negotiated.
       kInetToolErrDataLinkLevel
                      A data link level error occurred.
       kInetToolErrSubsBind
                      A subtool binding error occurred.
       kInetToolErrNetDeActivateReq
                      An error occurred in the net deactivation request.
       kInetToolErrNetworkLevel
                      A network level error occurred.


       Newton Internet Enabler Events                                             1
       The Newton Internet Enabler generates some events that you can handle in
       the EventHandler method of your endpoints. The EventHandler
       method, which is described in the chapter “Endpoint Interface” of Newton




1-46   Newton Internet Enabler Interface Reference
```

<!-- page 1-47 (pdf page 59) -->
```text
             Programmer’s Guide, receives a single parameter, which is an event frame. The
             slots of the event frame are as follows:
             eventCode              An integer event code.
             data                   An integer representing event data.
             serviceId              A string representing the communication tool that
                                    originated the event. For example, "mods" identifies the
                                    modem tool.
             time                   An integer representing the time when the event
                                    occurred. This is the number of ticks since the system
                                    was last restarted, not including time when it was
                                    turned off.
             When the Newton Internet Enabler sends an event to your application, the
             serviceId is 'inet'. The event codes and data that Newton Internet
             Enabler can send are shown in Table 1-3.


             Table 1-3       Newton Internet Enabler Application Events

Event code                        Data value                          Description
kEventToolSpecific                An error code; currently, this is   Sent to your endpoint
                                  always the value:                   when the connection
                                  kInetErrStreamInoperative           becomes inoperative due
                                                                      to a fatal error.
kEventToolSpecific                A byte of data received for the     Sent to your endpoint
                                  application.                        when an expedited data
                                                                      byte arrives. This is only
                                                                      applicable to endpoints
                                                                      using TCP.
kCommToolEventDisconnected        none                                Sent to your endpoint if the
                                                                      remote side disconnects a
                                                                      TCP connection.


             Since the eventCode slot has the same value (kEventToolSpecific) in
             the first two cases shown in Table 1-3, you must check the value of the data
             slot to determine what has happened:




             Newton Internet Enabler Interface Reference                                      1-47
```

<!-- page 1-48 (pdf page 60) -->
```text
       ■   if the data slot value is less than zero, you know that your connection has
           closed down due to an error. The data slot value is the error code.
       ■   otherwise, you know that your application has just received a byte of
           expedited data. The data slot value is the byte of expedited data that has
           just been received.
       For more information on receiving expedited data, see the section “Receiving
       Data With TCP” beginning on page 1-24.


       Handing TCP Disconnect Events                                                    1
       If the remote side disconnects a TCP connection, your endpoint generates a
       disconnect event. However, you might still need to process data that has
       been received and buffered prior to the disconnect. To process the buffered
       data, you need to post input specifications until you get the error
       kCommErrNotConnected.

       Note
       You must disconnect and unbind your endpoint event if you
       receive a disconnect (kCommToolEventDisconnected)
       event. ◆


       Newton Internet Enabler Function Parameter Information1
       Many of the Newton Internet Enabler functions use one or more of the
       parameter types described here.


       The Link Identifier Parameter                                                    1
       The link identifier parameter, which is used by a number of the link
       controller functions, defines the link that you want to use for a link controller
       operation. If you specify nil for the link identifier, Newton Internet Enabler
       substitutes the default link identifier.
       Users define the default link ID to use in the Internet Setup application.
       Whenever you successfully call the InetGrabLink function, the link ID that
       you supplied to that function will automatically become the default link ID.



1-48   Newton Internet Enabler Interface Reference
```

<!-- page 1-49 (pdf page 61) -->
```text
Under most circumstances, you should specify nil as the value of the link
identifier to use the default link ID as established by the user.


The Client Context Parameter                                                      1
The client context parameter, which is used by a number of the link
controller functions, is a reference to a frame. The referenced frame must
contain the callback function that is defined in the client callback parameter.

Note
You must provide the same client context frame to some of
the Newton Internet Enabler functions that are called in
pairs. For example, the InetCancelLink function can only
cancel a link if the clientContext parameter that you pass into
InetCancelLink matches the clientContext parameter that
you previously passed into InetGrabLink. ◆

The Client Callback Parameter                                                     1
The client callback parameter, which is used by a number of the Newton
Internet Enabler functions, is the symbol for a function. This function must
be defined in the frame that is defined by the client context parameter.
In most cases, the Newton system software calls your callback function upon
completion of its operations. In some cases, notably the InetGrabLink
function, the Newton system software calls your callback function repeatedly
during the operation to keep you informed of the status.
If you are calling a link controller function, the declaration of your callback
function must match the specification described in the next section, “The
Link Controller Callback Function Format.”
If you are calling a domain name service function, the declaration of your
callback function must match the specification in the section “The Domain
Name Service Callback Function Format” beginning on page 1-55.




Newton Internet Enabler Interface Reference                                  1-49
```

<!-- page 1-50 (pdf page 62) -->
```text
       The Link Controller Callback Function Format                                     1
       The callback function that you supply to each link controller call must be
       declared with the following format:

       func callBackFcn(linkId, statusFrame, err);
       The system software calls callBackFcn after the Newton Internet Enabler
       function has completed.
       statusFrame           A frame with the format shown in the next section, “The
                             Link Controller Status Frame.” The statusFrame provides
                             information on the current state of the link.
       err                   The operation result. If the value is nil, the operation
                             was successful; otherwise, the value is one of the error
                             codes shown in the section “Newton Internet Enabler
                             Lower-Level Tool Errors” on page 1-35.

       The Link Controller Status Frame                                                 1
       The link controller status frame contains a slot that conveys link status
       information to you. This frame is designed to work closely with views based
       on the protoStatusTemplate view, which is described in the Transport
       Interface chapter of Newton Programmer’s Guide.
       Note that the status frame can have other slots in it; however, only the
       linkStatus slot is available for application use.

       Slot descriptions
       linkStatus            A symbol that describes the current status of the link.
                             This is one of the values described in the section “Status
                             Code Constants” on page 1-31.
       The following is an example of a link controller status frame:

       {
             linkStatus: 'connected
       }




1-50   Newton Internet Enabler Interface Reference
```

<!-- page 1-51 (pdf page 63) -->
```text
The Link Entry Information Frame                                            1
The Newton Internet Enabler accesses link entry information that is stored in
an internal soup. Each entry in this soup defines link configuration
information and is represented by a link entry information frame. An
example of a link entry information frame follows:

{
    linkID:              0,
    tags:                ['Inet],
    setupName:           "My dial-up",
    physicalLayer:       'modem,
    linkLayer:           'PPP,
    localAddress:        [205,149,167,179],
    localAddressFixed:   nil,
    gatewayAddress:      [204,156,128,1],
    gatewayAddressFixed: nil,
    phoneNumber:         "(408) 555-1234",
    userName:            "",
    passWord:            "",
    dnsServerAddress:    [204,156,128,1],
    defaultDomain:       ".",
    loginInfo:           {interpreterSymbol: 'default,
                          loginScriptTimeout: 60,
                          loginInstructions: [
                             {type: 'waitFor, data: "ogin:"},
                             {type: 'userName},
                             {type: 'sendCR},
                             {type: 'waitFor, data: "word"},
                             {type: 'password},
                             {type: 'sendCR},
                            {type: 'waitFor, data:"ing..."},
                            ],
                         }



Newton Internet Enabler Interface Reference                              1-51
```

<!-- page 1-52 (pdf page 64) -->
```text
       }




1-52   Newton Internet Enabler Interface Reference
```

<!-- page 1-53 (pdf page 65) -->
```text
Slot descriptions
linkID                The (integer) ID for this link. This ID is generated by the
                      link controller.
tags                  Reserved for internal use. Do not modify.
setupName             The name of this link setup entry.
physicalLayer         The symbol for which physical layer to use when
                      connecting. Use either 'modem or 'serial.
linkLayer             The symbol for which link-layer protocol to use for this
                      link. Use either 'PPP or 'SLIP.
localAddress          Optional. The manually-entered local IP address of the
                      Newton.
localAddressFixed     True if a fixed local address is required, nil if not.
gatewayAddress        Optional. The IP address of the gateway host to which
                      the Inet tool connects.
gatewayAddressFixed
                      True if a fixed host address is required, nil if not.
phoneNumber           Optional. The phone number for the modem to dial.
userName              Optional. The user name to use as the account name for
                      login scripts.
passWord              Optional. The password to use as the account password
                      for login scripts.
dnsServerAddress      The DNS server IP address.
defaultDomain         Optional. The default DNS domain
loginInfo             A frame specifying the login information. This frame
                      contains the following three slots:
                      interpreterSymbol     A symbol identifying which
                                            interpreter to use. Use 'default
                                            for the default interpreter.
                      loginScriptTimeout The number of seconds to wait for
                                            input.
                      loginInstructions     An array of frames interpreted by
                                            the default interpreter. The frames
                                            are described in the next section.




Newton Internet Enabler Interface Reference                                  1-53
```

<!-- page 1-54 (pdf page 66) -->
```text
               Login Script Frames                                                                 1
               The default login script interpreter accepts an array of frames, each of which
               must have a 'type slot that specifies the type of information contained in
               the frame. Table 1-4 shows the frame types that you can use in your login
               scripts.


               Table 1-4       Login script frames

Frame format                               Description
{type: 'waitFor,                           Waits for the string in the data slot. The string can
 data: "data to wait for"}                 contain any Unicode character. The string is
                                           converted to ASCII using the standard Macintosh
                                           encoding.
{type: 'send,                              Sends the string specified in the data slot. The
 data: "data to send"}                     string can contain any Unicode character. The string
                                           is converted to ASCII using the standard Macintosh
                                           encoding. Note that a newline is not automatically
                                           sent.
{type: 'sendCR}                            Sends a newline (0x10).
{type: 'pause, data:1}                     Pauses the input script for the number of seconds
                                           specified in the data slot.
{type: 'userName}                          Sends the string in the userName slot of the link
                                           entry information frame. Note that a newline is not
                                           automatically sent.
{type: 'password}                          Sends the string in the password slot of the link
                                           entry information frame. Note that a newline is not
                                           automatically sent.




1-54           Newton Internet Enabler Interface Reference
```

<!-- page 1-55 (pdf page 67) -->
```text
               Table 1-4       Login script frames (continued)

Frame format                               Description
{type: 'localAddress}                      Waits for and reads in an IP address. The value of
                                           the link entry frame’s localAddress slot is
                                           overridden with this address value. Use with SLIP
                                           connections to obtain the dynamically assigned
                                           address.
{type: 'gatewayAddress}                    Waits for and reads in an IP address. The value of
                                           the link entry frame’s gatewayAddress slot is
                                           overridden with this address value. Use with SLIP
                                           connections to obtain the dynamically assigned
                                           address.
{type: 'sendPrompt                         Prompts the user to enter a string, such as a
 data: "prompt to user"}                   SecurID number, which is then sent. The prompt
                                           slip displays the string that you pass in as data.


               The Domain Name Service Callback Function Format                                 1
               The callback function for the DNSCancelRequests function does not
               receive any parameter values.
               The callback function that you supply to each of the other domain name
               service calls must be declared with the following format:

               func callBackFcn(resultsArray, resultCode);
               The system software calls callBackFcn after the Newton Internet Enabler
               function has completed.
               resultsArray           An array of zero or more DNS results frames. The
                                      format of a DNS results frame is described in the next
                                      section, “The DNS Results Frame.”
               resultCode             One of the result codes described in the section “DNS
                                      Error Codes” on page 1-32.




               Newton Internet Enabler Interface Reference                                  1-55
```

<!-- page 1-56 (pdf page 68) -->
```text
       The DNS Results Frame                                                            1
       The DNS results frame contains a number of slots that describe the DNS
       operation. Different slot values are filled in by each of the DNS operations.
       The possible slot types are shown here:

       {
           type resultType,
           targetDomainName domainNameString,
           resultDomainName domainNameString,
           targetIPAddress addressArray,
           resultIPAddress addressArray
       }

       Each results frame contains a type slot and at least one result slot. Most
       results frames contain the targetDomainName slot; however, this is not
       guaranteed. Table 1-5 shows which slot is guaranteed to be valid for each
       DNS operation.


       Table 1-5       Result slots for each DNS operation

       DNS operation                                         Results frame slot
       DNSGetAddressFromName                                 resultIPAddress
       DNSGetNameFromAddress                                 resultDomainName
       DNSGetMailServerNameFromDomainName                    resultDomainName
       DNSGetMailAddressFromName                             resultIPAddress


       As you can see in Table 1-5, if the operation results in a domain name, the
       results frame contains one or more resultDomainName slots. If the
       operation results in an IP address, the results frame will instead contain one
       or more resultIPAddress slots.
       For example, the DNSGetAddressFromName function returns a results array
       that looks something like this:



1-56   Newton Internet Enabler Interface Reference
```

<!-- page 1-57 (pdf page 69) -->
```text
[ {
type kDNSAddressType,
targetDomainName "newton.apple.com.",
resultIPAddress [155,227,54,3]
} ]

In contrast, the DNSGetNameFromAddress function returns a results array
that looks something like this

[{
type kDNSDomainNameType,
targetDomainName "newton.apple.com.",
resultIPAddress [155,227,54,3]
} ]

Some DNS operations return a results array that contains more than one
results frame. For example, a mail exchange operation can generate multiple
mail exchange results frames.
The value types for each frame type are described below.

Slot descriptions
resultType            The type of result contained in the frame. This is either
                      kDNSAddressType or kDNSDomainNameType.

                      If the value is kDNSAddressType, the operation that
                      generated this result frame resulted in an IP address; for
                      example, the DNSGetAddressFromName function.

                      If the value is kDNSDomainNameType, the operation
                      that generated this result frame resulted in a domain
                      name string; for example, the
                      DNSGetNameFromAddress function.
domainNameString      The domain name used or resulting from the operation.
                      For example "newton.apple.com.".
addressArray          The IP address, specified as an array of four bytes. For
                      example, [155,227,54,3].


Newton Internet Enabler Interface Reference                                  1-57
```
