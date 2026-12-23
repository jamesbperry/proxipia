# Newton Internet Enabler 2.0 API guide — Interface Reference: events, function parameter information, callback formats, link entry (setup soup) frame, login script frames, DNS results frame

Source: NIE2API.PDF (Apple Computer, Inc., 1997), PDF pages 63-78, printed pages 1-51 to 1-66. Text extracted with `pdftotext -layout`; Mac Roman ligature/quote glyphs that pdftotext mis-decoded (fi, fl, curly quotes) were mapped back to the intended characters; running page headers removed, nothing else changed.

<!-- page 1-51 (pdf page 63) -->
```text
Constant descriptions
kInetToolErrDhcpReqFailed
                       The dynamic host configuration protocol request failed.


Newton Internet Enabler Events                                                        1
The Newton Internet Enabler generates some events that you can handle in
the EventHandler method of your endpoints. The EventHandler method,
which is described in the chapter “Endpoint Interface” of Newton
Programmer’s Guide, receives a single parameter, which is an event frame. The
slots of the event frame are as follows:
eventCode             An integer event code.
data                  An integer representing event data.
serviceId             A string representing the communication tool that
                      originated the event. For example, "mods" identifies the
                      modem tool.
time                  An integer representing the time when the event
                      occurred. This is the number of ticks since the system
                      was last restarted, not including time when it was
                      turned off.
When the Newton Internet Enabler sends an event to your application, the
serviceId is 'inet'. The event codes and data that Newton Internet Enabler
can send are shown in Table 1-5.


Table 1-5       Table 1-5 Newton Internet Enabler Application Events

Event code           Data value                   Description
T_SPECEVT            A byte of data received      Sent to your endpoint when an
                     for the application.         expedited data byte arrives. This
                                                  is only applicable to endpoints
                                                  using TCP.
T_DISCONNECT         none                         Sent to your endpoint if the
                                                  remote side disconnects a TCP
                                                  connection.




Newton Internet Enabler Interface Reference                                     1-51
```

<!-- page 1-52 (pdf page 64) -->
```text
       For more information on receiving expedited data, see the section “Receiving
       Data With TCP” beginning on page 1-26.

       Handing TCP Disconnect Events                                                  1
       If the remote side disconnects a TCP connection, your endpoint generates a
       disconnect event. However, you might still need to process data that has
       been received and buffered prior to the disconnect. To process the buffered
       data, you need to post input specifications until you get the error
       kCommErrNotConnected.


       Note
       You must disconnect and unbind your endpoint event if you
       receive a disconnect (kCommToolEventDisconnected) event. ◆


       Newton Internet Enabler Function Parameter Information1
       Many of the Newton Internet Enabler functions use one or more of the
       parameter types described here.

       The Address Array Parameter                                                    1
       The address array parameter is used in several of the link controller
       functions to represent an IP address as an array of four integer values. For
       example, [123, 17, 50, 100].

       The Address String Parameter                                                   1
       The address string parameter is used in several of the link controller
       functions to represent an IP address as a four-octet string of the form
       “a.b.c.d”. For example, “123.17.50.100”.

       The Link Identifier Parameter                                                  1
       The link identifier parameter, which is used by a number of the link
       controller functions, defines the link that you want to use for a link controller
       operation. If you specify nil for the link identifier, Newton Internet Enabler
       substitutes the default link identifier.


1-52   Newton Internet Enabler Interface Reference
```

<!-- page 1-53 (pdf page 65) -->
```text
Users define the default link ID to use in the Internet Setup application.
Whenever you successfully call the InetGrabLinkVerbose function, the link ID
that you supplied to that function will automatically become the default link
ID. Under most circumstances, you should specify nil as the value of the
link identifier to use the default link ID as established by the user.

The Client Context Parameter                                                      1
The client context parameter, which is used by a number of the link
controller functions, is a reference to a frame. The referenced frame must
contain the callback function that is defined in the client callback parameter.

Note
You must provide the same client context frame to some of
the Newton Internet Enabler functions that are called in
pairs. For example, the InetCancelLink function can only
cancel a link if the clientContext parameter that you pass into
InetCancelLink matches the clientContext parameter that you
previously passed into InetGrabLinkVerbose or InetGrabLink.
◆


The Client Callback Parameter                                                     1
The client callback parameter, which is used by a number of the Newton
Internet Enabler functions, is the symbol for a function. This function must
be defined in the frame that is defined by the client context parameter.
In most cases, the Newton system software calls your callback function upon
completion of its operations. In some cases, notably the InetGrabLinkVerbose
(or InetGrabLink) function, the Newton system software calls your callback
function repeatedly during the operation to keep you informed of the status.
If you are calling a link controller function, the declaration of your callback
function must match the specification described in the next section, “The
Link Controller Callback Function Format.”
If you are calling a domain name service function, the declaration of your
callback function must match the specification in the section “The Domain
Name Service Callback Function Format” beginning on page 1-65.




Newton Internet Enabler Interface Reference                                  1-53
```

<!-- page 1-54 (pdf page 66) -->
```text
       The Link Controller Callback Function Format                                       1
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
                             codes shown in the section "Newton Internet Enabler
                             Lower-Level Tool Errors".

       The Link Controller Status Frame                                                   1
       The link controller status frame contains a slot that conveys link status
       information to you. This frame is designed to work closely with views based
       on the protoStatusTemplate view, which is described in the Transport
       Interface chapter of Newton Programmer’s Guide.
       Note that the status frame can have other slots in it; however, only the
       following slots are available for application use.

       Slot descriptions
       linkId                The ID of the link that you want to cancel. Specify nil to
                             use the default link ID.
       linkStatus            A symbol that describes the current status of the link.
                             This is one of the values described in the section "Status
                             Code Constants".
       infoStatus            The status of the operation. This is one of the symbols
                             described in "Status Code Constants" or the symbol
                             'Error if an error occurred.

       infoError             The error that caused the operation to fail. This slot is
                             only valid if the value of infoStatus is 'Error. The value
                             can be nil, an error code, or an exception frame.


1-54   Newton Internet Enabler Interface Reference
```

<!-- page 1-55 (pdf page 67) -->
```text
infoText1             A brief description of the state of the operation. This
                      description is expected to be three words or less.
infoText2             A succinct description of the state of the operation. This
                      description is expected to be approximately ten words
                      or less.
infoText3             A detailed description of the state of the operation. This
                      description is expected to be more than ten words long.

The Link Entry Information Frame                                                   1
The Newton Internet Enabler accesses link entry information that is stored in
the Newton Internet Setup soup. Each entry in this soup defines link
configuration information and is represented by a link entry information
frame. This section describes the slots in the Newton Internet Setup soup.

Required slots for all soup entries
version               The integer version number, which must have a value of
                      2 or greater.
tags                  The symbol 'INET.
linkID                The link identifier (integer) generated by Newton
                      Internet Enabler.
class                 A symbol indicating the entry type. This is one of the
                      following values:
                      '|Modem:NIE|           A modem setup entry.
                      '|Serial:NIE|          A serial setup entry.
                      '|LocalTalk:NIE|       An AppleTalk setup entry.
                      '|Ethernet:NIE|        An Ethernet setup entry.

setupName             The string name of the setup that is displayed to the
                      user.




Newton Internet Enabler Interface Reference                                     1-55
```

<!-- page 1-56 (pdf page 68) -->
```text
       Slots for modem setup entries
       class                 The symbol '|Modem:NIE|.
       linkLayer             The link layer to use. Specify one of the following:
                             '|PPP:NIE|              Use the PPP link layer.
                             '|SLIP:NIE|             Use the SLIP link layer.

       physicalLayer         The symbol '|Modem:NIE|.
       configuration         Specify one of the following symbols:.
                             'Manual                 For manual connections.
                             'usingServer            For using a PPP server.

       phoneNumber           The phone number string to dial.
       userName              The user’s login name string.
       passWord              The user’s password string.
       DNSServers            An array of IP address arrays, specified in order starting
                             with the primary address. DNS queries use the
                             addresses in the order specified.
       defaultDomain         The string name of the domain for DNS searching.
       hangupDelay           Optional. An integer value or a symbol indicating the
                             amount of time that NIE stays connecting after a
                             connection is finished. Use one of the following values:
                             'NIL                  Always.
                              60000                For 1 minutes.
                             120000                For 2 minutes.
                             300000                For 5 minutes.
                             600000                For 10 minutes.
                             'never                Until the application closes.

       loginScript           A frame that contains the following slots:
                             instructions          An array of instructions.
                             interpreterSymbol     '|Script Manager:NIE|.
                             timeout                 The timeout for each step. The
                                                     default value is 60.
                             showSpy                 Optional. If true, the login script



1-56   Newton Internet Enabler Interface Reference
```

<!-- page 1-57 (pdf page 69) -->
```text
                                               window is shown during the
                                               process.
localAddress          Required for a manual configuration. The address array
                      for the local IP address of the Newton device.
gatewayAddress        Required for a manual configuration. The address array
                      for the gateway’s IP address.
altAccessNumbers      Optional. An array of alternative phone number strings.
redialSettings        Optional. A frame specifying the redial settings with the
                      following slots:
                      whichNumbers             Use 0 for off, 1 for the selected
                                               number, and 2 for all numbers.
                      times                    The number of retries. Use 1, 2, 5,
                                               or 10.
                      timeout                  The delay between retries. Use
                                               one of the following values:
                                                5000    5 seconds.
                                               10000    10 seconds.
                                               30000    30 seconds.
                                               60000    60 seconds.
modemSettings         Optional. A frame specifying the temporary modem
                      settings to use for this entry. This frame contains the
                      following slots:
                      modemSoundVolume The modem volume. The default
                                               value is NIL.
                      blinddialing             Use true for blind dialing. The
                                               default value is NIL.
                      dialing                  Used internally. The default value
                                               is NIL.
                      modemHardwareLocation
                                               Used internally. The default value
                                               is NIL.
                      currentModem             Used internally. The default value
                                               is NIL.
country               Optional. A string naming the country to use for dial



Newton Internet Enabler Interface Reference                                   1-57
```

<!-- page 1-58 (pdf page 70) -->
```text
                             assist.
       logoutScript          Optional. A frame that contains the following slots:
                             instructions          An array of instructions.
                             interpreterSymbol     '|Script Manager:NIE|.
                             timeout               The timeout for each step. Default
                                                   value is 60.
                             showSpy               Optional. If true, the logout script
                                                   window is shown during the
                                                   process.




1-58   Newton Internet Enabler Interface Reference
```

<!-- page 1-59 (pdf page 71) -->
```text
Slots for serial setup entries
class                 The symbol '|Serial:NIE|.
linkLayer             The link layer to use. Specify one of the following:
                      '|PPP:NIE|              Use the PPP link layer.
                      '|SLIP:NIE|             Use the SLIP link layer.

physicalLayer         The symbol '|Serial:NIE|.
configuration         Specify one of the following symbols:.
                      'Manual                 For manual connections.
                      'usingServer            For using a PPP server.

userName              The user’s login name string.
passWord              The user’s password string.
DNSServers            An array of IP address arrays, specified in order starting
                      with the primary address. DNS queries use the
                      addresses in the order specified.
defaultDomain         The string name of the domain for DNS searching.
hangupDelay           Optional. An integer value or a symbol indicating the
                      amount of time that NIE stays connecting after a
                      connection is finished. Use one of the following values:
                      'NIL                  Always.
                       60000                For 1 minutes.
                      120000                For 2 minutes.
                      300000                For 5 minutes.
                      600000                For 10 minutes.
                      'never                Until the application closes.

loginScript           A frame that contains the following slots:
                      instructions          An array of instructions.
                      interpreterSymbol     '|Script Manager:NIE|.
                      timeout                 The timeout for each step. The
                                              default value is 60.
                      showSpy                 Optional. If true, the login script
                                              window is shown during the



Newton Internet Enabler Interface Reference                                   1-59
```

<!-- page 1-60 (pdf page 72) -->
```text
                                                      process.
       localAddress          The address array for the local IP address of the Newton
                             device.
       gatewayAddress        The address array for the gateway’s IP address.
       advancedSettings      Optional. A frame specifying the temporary serial port
                             settings to use for this entry. This frame contains the
                             following slots:
                             serialHardwareLocation
                                                      The PC Card slot to use. You can
                                                      specify NIL, 'slt1 or 'slt2. The
                                                      default value is NIL.
                             baudrate                 The baud rate of the port. The
                                                      default value is 9600.
                             Parity                   Specify 0 for no parity, 1 for odd
                                                      parity, and 2 for even parity. The
                                                      default value is 0.
                             StopBits                 The number of stop bits. Use 1,
                                                      1.5, or 2. Default value is 1.
                             HardwareflowControl Specify NIL for no flow control or
                                                      true for hardware flow control.
                                                      The default value is NIL.. Note
                                                      that special hardware flow
                                                      control cables are required for this
                                                      feature to work properly.
       logoutScript          Optional. A frame that contains the following slots:
                             instructions             An array of instructions.
                             interpreterSymbol        '|Script Manager:NIE|.
                             timeout                  The timeout for each step. Default
                                                      value is 60.
                             showSpy                  Optional. If true, the logout script
                                                      window is shown during the
                                                      process.




1-60   Newton Internet Enabler Interface Reference
```

<!-- page 1-61 (pdf page 73) -->
```text
Slots for LocalTalk setup entries
class                 The symbol '|LocalTalk:NIE|.
linkLayer             The installed link layer (MacIP) to use. Specify the
                      symbol '|MacIP:NIE|.


physicalLayer         The symbol '|LocalTalk:NIE|.
configuration         Specify one of the following symbols:.
                      'Manual                 For manual connections.
                      'usingServer            For using a MacIP server.

macIPGatewayZone      .The string name of the zone where the IP server is
                      located. The default value is “*”.
DNSServers            An array of IP address arrays, specified in order starting
                      with the primary address. DNS queries use the
                      addresses in the order specified.
localAddress          The address array for the local IP address of the Newton
                      device.
gatewayAddress        The address array for the gateway’s IP address.
hangupDelay           Optional. An integer value or a symbol indicating the
                      amount of time that NIE stays connected after a
                      connection is finished. Use one of the following values:
                      'NIL                  Always.
                       60000                For 1 minutes.
                      120000                For 2 minutes.
                      300000                For 5 minutes.
                      600000                For 10 minutes.
                      'never                Until the application closes.




Newton Internet Enabler Interface Reference                                  1-61
```

<!-- page 1-62 (pdf page 74) -->
```text
       Slots for Ethernet setup entries
       class                 The symbol '|Ethernet:NIE|.
       linkLayer             The installed link layer (DHCP) to use. Specify the
                             symbol '|DHCP:NIE|.


       physicalLayer         The symbol '|Ethernet:NIE|.
       configuration         Specify one of the following symbols:.
                             'Manual                 The gateway and local addresses
                                                     need to be filled in.
                             'usingServer            The connection will be set up
                                                     automatically using the DHCP
                                                     server.

       cardData              A frame specifying the name and location of the card to
                             use for the connection. This frame currently has one slot:
                             device                 The name of the card, as specified
                                                    in the CIS Name field. The default
                                                    value is "".
       defaultDomain         The name used for DNS searching.
       localAddress          The address array for the local IP address of the Newton
                             device.
       gatewayAddress        The address array for the gateway’s IP address.
       subnetMask            The subnet mask used to calculate IP addresses.
       DNSServers            An array of IP address arrays, specified in order starting
                             with the primary address. DNS queries use the
                             addresses in the order specified.
       hangupDelay           Optional. An integer value or a symbol indicating the
                             amount of time that NIE stays connecting after a
                             connection is finished. Use one of the following values:
                             'NIL                   Always.
                              60000                 For 1 minutes.
                             120000                 For 2 minutes.
                             300000                 For 5 minutes.
                             600000                 For 10 minutes.
                             'never                 Until the application closes.



1-62   Newton Internet Enabler Interface Reference
```

<!-- page 1-63 (pdf page 75) -->
```text
Login Script Frames                                                                 1
The default login script interpreter accepts an array of frames, each of which
must have a 'type slot that specifies the type of information contained in the
frame. Table 1-6 shows the frame types that you can use in your login scripts.


Table 1-6       Table 1-6 Login script frames

Frame format                         Description
{type: 'waitFor,                     Waits for the string in the data slot. The
 data: "data to wait for"}           string can contain any Unicode character.
                                     The string is converted to ASCII using the
                                     standard Macintosh encoding.
{type: 'send,                        Sends the string specified in the data slot.
 data: "data to send"}               The string can contain any Unicode
                                     character. The string is converted to ASCII
                                     using the standard Macintosh encoding.
                                     Note that a newline is not automatically
                                     sent.
{type: 'sendCR}                      Sends a carriage return (0x0D).
{type: 'pause, data:1}               Pauses the input script for the number of
                                     seconds specified in the data slot.
{type: 'userName}                    Sends the string in the userName slot of the
                                     link entry information frame. Note that a
                                     carriage return is not automatically sent.
{type: 'password}                    Sends the string in the password slot of the
                                     link entry information frame. Note that a
                                     carriage return is not automatically sent.
{type: 'localAddress}                Waits for and reads in an IP address. The
                                     value of the link entry frame’s localAddress
                                     slot is overridden with this address value.
                                     Use with SLIP connections to obtain the
                                     dynamically assigned address.




Newton Internet Enabler Interface Reference                                    1-63
```

<!-- page 1-64 (pdf page 76) -->
```text
       Table 1-6       Table 1-6 Login script frames (continued)

       Frame format                         Description
       {type: 'gatewayAddress}              Waits for and reads in an IP address. The
                                            value of the link entry frame’s
                                            gatewayAddress slot is overridden with this
                                            address value. Use with SLIP connections to
                                            obtain the dynamically assigned address.
       {type: 'sendPrompt                   Prompts the user to enter a string, such as a
        data: "prompt to user"}             SecurID number, which is then sent. The
                                            prompt slip displays the string that you
                                            pass in as data.
       {type: 'secureRequest,               Similar to 'sendPrompt. The difference is that
        data: "data to wait for"}           characters entered by the user into the slip
                                            are echoed as bullets. Used for entry of
                                            secure information such as passwords.The
                                            prompt slip displays the string that you
                                            pass in as data.
       {type: 'beep}                        Sounds a beep on the Newton device.


       The Domain Name Service Callback Function Format                                 1
       The callback function for the DNSCancelRequests function does not receive
       any parameter values.
       The callback function that you supply to each of the other domain name
       service calls must be declared with the following format:
       func callBackFcn(resultsArray, resultCode);

       The system software calls callBackFcn after the Newton Internet Enabler
       function has completed.
       resultsArray           An array of zero to four DNS results frames. The format
                              of each DNS results frame is described in the next
                              section, “The DNS Results Frame.”
       resultCode             One of the result codes described in the section "DNS
                              Error Codes".




1-64   Newton Internet Enabler Interface Reference
```

<!-- page 1-65 (pdf page 77) -->
```text
The DNS Results Frame                                                          1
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
guaranteed. Table 1-7 shows which slot is guaranteed to be valid for each
DNS operation.


Table 1-7       Table 1-7 Result slots for each DNS operation

DNS operation                                           Results frame slot
DNSGetAddressFromName                                   resultIPAddress

DNSGetNameFromAddress                                   resultDomainName

DNSGetMailServerNameFromDomainName                      resultDomainName

DNSGetMailAddressFromName                               resultIPAddress



As you can see in Table 1-7, if the operation results in a domain name, the
results frame contains one or more resultDomainName slots. If the operation
results in an IP address, the results frame will instead contain one or more
resultIPAddress slots.

For example, the DNSGetAddressFromName function returns a results array that
looks something like this:
[ {
type kDNSAddressType,
targetDomainName "newton.com.",
resultIPAddress [155,227,54,3]
} ]



Newton Internet Enabler Interface Reference                                  1-65
```

<!-- page 1-66 (pdf page 78) -->
```text
       In contrast, the DNSGetNameFromAddress function returns a results array that
       looks something like this
       [{
       type kDNSDomainNameType,
       targetDomainName "newton.com.",
       resultIPAddress [155,227,54,3]
       } ]

       Some DNS operations return a results array that contains more than one
       results frame. For example, a mail exchange operation can generate multiple
       mail exchange results frames.
       The value types for each frame type are described below.

       Slot descriptions
       resultType            The type of result contained in the frame. This is either
                             kDNSAddressType or kDNSDomainNameType. These constants
                             are described in "Domain Name Server Result Type".
       domainNameString      The domain name used or resulting from the operation.
                             For example "newton.com.".
       addressArray          The IP address, specified as an array of four bytes. For
                             example, [155,227,54,3].


       Link Controller Functions and Methods                                          1
       This section describes the link controller functions and methods.

       InetAddNewLinkEntry                                                            1
       linkID InetAddNewLinkEntry(newLinkInfo)
       Installs a new link information entry on the user’s Newton and returns the
       ID assigned to the entry.
       newLinkInfo           A link entry information frame, as described in "The
                             Link Entry Information Frame".
       You can use the InetAddNewLinkEntry function to install a new link
       information entry in the Internet setup soup. The new link entry is created




1-66   Newton Internet Enabler Interface Reference
```
