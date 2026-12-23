# Newton Internet Enabler 2.0 API guide — Using Newton Internet Enabler (grab link, status, bind, connect, packet sizes, send, receive, disconnect, release, status-change registration, multicast, DNS, options, checking NIE is ready)

Source: NIE2API.PDF (Apple Computer, Inc., 1997), PDF pages 22-47, printed pages 1-10 to 1-35. Text extracted with `pdftotext -layout`; Mac Roman ligature/quote glyphs that pdftotext mis-decoded (fi, fl, curly quotes) were mapped back to the intended characters; running page headers removed, nothing else changed.

<!-- page 1-10 (pdf page 22) -->
```text
        IMPORTANT
        The Newton Internet Enabler implements what is known as
        a “stub domain name service resolver.” The NIE domain
        name resolver does not re-query the server based on what
        type of response it received. This means that users must
        specify a recursive name server for their DNS server.
        The use of the domain name server functions is explained in the section
        “Using the Domain Name Service Interface” beginning on page 1-32.



Using Newton Internet Enabler                                                       1
        This section helps you understand how to use Newton Internet Enabler in
        your NewtonScript application programs. To use Newton Internet Enabler,
        you need to know about the options and functions provided by the Newton
        Internet Enabler API. You also need to understand the callback functions that
        many of the functions use to communicate results back to your application.
        And finally, you need to know the proper sequence of steps to take when
        using Newton Internet Enabler.
        The next section, “Using Endpoints With Newton Internet Enabler Links,”
        describes the relationship between the links that Newton Internet Enabler
        maintains for you and Newton communications endpoints.
        The section, “Newton Internet Enabler and Callback Functions” beginning
        on page 1-12 describes the format and use of callback functions with Newton
        Internet Enabler.
        The section “Using the Newton Internet Enabler Link Controller” beginning
        on page 1-14 outlines the basic sequence of steps that you need to perform to
        use the link controller with a Newton communications endpoint. The
        subsections of “Using the Newton Internet Enabler Link Controller” describe
        each step in detail.
        The section “Using the Domain Name Service Interface” beginning on
        page 1-32 describes how to use the domain name service API to translate
        between Internet addresses and domain name strings.




1-10    Using Newton Internet Enabler
```

<!-- page 1-11 (pdf page 23) -->
```text
The section “Using the Newton Internet Enabler Options” beginning on
page 1-33 provides detailed information about using Newton
communications options to configure and control your Newton Internet
Enabler sessions.

Note
You can override the default Inet icon by defining the 'Icon
slot in your application’s base view. ◆


Using Endpoints With Newton Internet Enabler Links                            1
You use Newton Internet Enabler in your applications in much the same way
that you use the other built-in Newton communications tools: you instantiate
endpoints to use with Newton Internet Enabler and perform your
communications operations with those endpoints. To learn about endpoints,
see the chapter “Endpoint Interface” in Newton Programmer’s Guide.
You specify the Newton Internet Enabler service identifier ('inet') in your
service options, and configure Newton Internet Enabler by passing options
in options frames to your endpoint methods. See the section “Using the
Newton Internet Enabler Options” beginning on page 1-33 for information
about which options to use with each of your endpoint methods.
You can use a Newton Internet Enabler link with more than one endpoint. In
fact, it makes sense to reuse your link with multiple endpoints over the life of
your application: the first application to grab the link establishes an Internet
session by dialing a modem and negotiating the low-level connection, and
subsequent applications can use the same session without having to pay that
price.
Your application can use several endpoints with the same Newton Internet
Enabler link. Each endpoint, however, requires a significant amount of
memory. And the Newton system software restricts the total number (for all
applications) of endpoints that can be active.
To use multiple endpoints in your application, follow this sequence of
operations:
1. Grab the link, as described in the section “Grabbing a Link” beginning on
   page 1-15.



Using Newton Internet Enabler                                               1-11
```

<!-- page 1-12 (pdf page 24) -->
```text
       2. Instantiate your first endpoint for use with Newton Internet Enabler. Use
          this endpoint to perform communications and then dispose of the
          endpoint.
       3. Instantiate, use, and dispose of other endpoints.
       4. Release your Newton Internet Enabler link, as described in the section
          “Releasing Your Link” beginning on page 1-27.

       Using Multiple Endpoints With a Link                                            1
       Several Newton applications can use endpoints at the same time. In fact,
       multiple applications can use multiple endpoints with a single Newton
       Internet Enabler link. However, there are certain restrictions around
       endpoint usage that you must beware of:
       ■   Each endpoint requires a significant amount of memory
       ■   The number of endpoints that can be open on the Newton at any time is
           limited. The exact limit depends on your hardware configuration.
       ■   The limit on opened endpoints applies to the Newton as a whole. This
           means that if the machine limit is 4 endpoints and one application is using
           2 endpoints, all other applications will be restricted to the possibility of
           using 2 endpoints.


       Newton Internet Enabler and Callback Functions                                  1
       Many of the Newton Internet Enabler functions require you to provide a
       callback function, which is a function that the Inet tool calls during and/or
       after the performance of the operation that you requested. The callback
       function receives status and error information.
       For example, the InetCancelLink function calls the callback function that you
       provide after it finishes its operation. Your callback function for
       InetCancelLink can determine if an error occurred and can determine the
       current status of the link that you wanted cancelled.
       Some operations call your callback function more than once. For example,
       the InetGrabLinkVerbose function calls the callback function you provide
       many times during its operations. You can use your InetGrabLinkVerbose



1-12   Using Newton Internet Enabler
```

<!-- page 1-13 (pdf page 25) -->
```text
callback function to monitor the progress of the grab, since each call to it
provides you with the current status.
When a function requires that you specify a callback function, you do so by
providing a context frame and the symbol of the function defined in that
frame that you want to use as the callback function. For example, the
InetGrabLinkVerbose function takes three parameters and is declared as
follows:
   InetGrabLinkVerbose(linkID, clientContext, clientCallback);

When you call InetGrabLinkVerbose, you must specify a frame (or your
application frame) as the value of clientContext, and you must specify a
function defined in the frame as the value of clientCallback.
You might create a callback function for your InetGrabLinkVerbose calls that
looks like the following:
myApp.GrabLinkCallback := func(linkID, stat, err)
   begin
   if err then
      ;     //handle the error
   else if stat.linkStatus = 'connected then
   // link established, so get my IP address
   end;

Then, when you call the InetGrabLinkVerbose function in your application,
you pass it the name of your callback function. For example:
myApp.TestGrab := func()
   begin
   InetGrabLinkVerbose(nil, self, 'GrabLinkCallback);
   ...
   end;

The call to InetGrabLinkVerbose uses the default link ID and specifies self
(the application frame) as the value of the clientContext parameter, and
'GrabLinkCallback (the symbol for the callback function) as the value of the
clientCallback parameter. The GrabLinkCallback function will be called
repeatedly while the system is attempting to grab the link, until either the
status is 'connected or an error occurs.
The section “Grabbing a Link” beginning on page 1-15 provides a complete
example and explanation of a callback function for the InetGrabLinkVerbose
(or InetGrabLink) function.



Using Newton Internet Enabler                                                  1-13
```

<!-- page 1-14 (pdf page 26) -->
```text
       The section “Retrieving and Displaying Link Status Information” beginning
       on page 1-17 describes how to use the InetStatusDisplay function to display
       the progress of your InetGrabLink operation.

       Note
       You only need to use the InetDisplayStatus function to
       display status information if you use the InetGrabLink
       function. If you use the (recommended) InetGrabLinkVerbose
       function, status display is handled for you automatically. ◆
       The section “Newton Internet Enabler Function Parameter Information”
       beginning on page 1-52 provides a detailed description of the clientContext
       and clientCallback parameters that you use in your Newton Internet Enabler
       function calls.


       Using the Newton Internet Enabler Link Controller                             1
       The following is the sequence of steps that you need to perform when using
       Newton Internet Enabler in your application. Each step is described in detail
       in the sections that follow.
       1. Grab a link by calling the InetGrabLinkVerbose function. Before calling
          InetGrabLinkVerbose, call InetOpenConnectionSlip to allow the user to
          modify the default link settings. After the link is grabbed, store the
          returned link ID into a variable for future access.
       2. Instantiate an endpoint, passing down the Inet configuration options.
       3. Bind the endpoint. The options that you pass down depend on whether
          you are using TCP or UDP, and on whether you are binding to initiate an
          outgoing connection (connect) or to wait for an incoming connection
          (listen).
       4. Connect the endpoint. If you are using a TCP link, pass down the TCP
          remote socket option.
       5. Set up the input spec for your endpoint.
       6. Set up the output spec for your endpoint.
       7. Send and receive data.




1-14   Using Newton Internet Enabler
```

<!-- page 1-15 (pdf page 27) -->
```text
8. Disconnect, unbind, and dispose of your endpoint.
9. Release the link by calling the InetReleaseLinkVerbose function.

Grabbing a Link                                                                  1
To get started, you need to establish (grab) a link. To establish a link, you
need to call the InetGrabLinkVerbose function. Before calling
InetGrabLinkVerbose, you should call the InetOpenConnectionSlip function to
allow the user to modify the default link settings. This function also sets the
default link ID.
    InetOpenConnectionSlip(linkID, clientContext, clientSlipCallback)

After InetOpenConnectionSlip finishes, it calls your callback function to let
you know whether or not to proceed with the connection process.
InetOpenConnectionSlip passes one parameter, a symbol, to your callback
function. If the symbol is 'connect, you should proceed with the connection;
if not, the user cancelled the connection.
After calling InetOpenConnectionSlip, you call InetGrabLinkVerbose with a
link ID, a callback function, and a callback context frame:
   InetGrabLinkVerbose(linkID, clientContext, clientCallback)

For the linkID, you can tell InetGrabLinkVerbose to use the default link by
using nil or you can use an identifier returned by the InetAddNewLinkEntry
function as the value of this parameter. You can also call the
InetGetDefaultLinkID function to get the ID of the default link. When you
specify nil, the system software uses the link ID that has been established as
the default link ID. This is the ID established by the user in the connection
slip. You almost always use nil as the value of this parameter to specify the
default link ID, especially if you have first called InetOpenConnectionSlip.
The InetGrabLinkVerbose operation can take some time to complete. After
you call the InetGrabLinkVerbose function, the Newton system software
repeatedly calls your callback function to report the current status of
grabbing the link. InetGrabLinkVerbose calls your callback function until
either an error occurs or until the status becomes 'connected.
The status value in your callback is a status frame, as described in the section
“The Link Controller Status Frame” beginning on page 1-54. This frame
contains the current link status value and (possibly) other information. In



Using Newton Internet Enabler                                               1-15
```

<!-- page 1-16 (pdf page 28) -->
```text
       your callback, you can use the InetDisplayStatus function to show the
       current status to the user. The next section, “Retrieving and Displaying Link
       Status Information,” describes how to display status to the user.

       Note
       You only need to use the InetDisplayStatus function to
       display status information if you use the InetGrabLink
       function. If you use the (recommended) InetGrabLinkVerbose
       function, status display is handled for you automatically. ◆
       Here is an example of a callback function for the InetOpenConnectionSlip
       function:
       mySlipCallback := func(action)
          if action = 'connect then
             InetGrabLinkVerbose(nil, self, 'GrablinkCallback);

       Here is an example of a callback function for the InetGrabLinkVerbose
       function:
       myApp.GrabLinkCallback := func(linkID, stat, err)
          begin
          myLinkID := linkID;
          if err then
             begin
                       // handle the error
             GetRoot():Notify(kNotifyAlert, kAppName,
                               call kGetInetError with (err));
             end
          else if status.linkStatus = 'connected then
                 begin
                       // now connected, so display your own status
                 local myStatus := InetBuildStatusFrame();
                 myStatus.statusText := “Resolving Internet Address”;
                 InetDisplayStatus(nil, myStatusView, myStatus);
                       // resolve our host name address
                 DNSGetAddressFromName("newton.com",self,
                                                  DNSCallback);
                 end;
          end;

       The first statement, myLinkID:=linkID, saves the ID of the link that
       InetGrabLinkVerbose is in the process of grabbing in one of your variables.
       You might want to store the link ID for use in other portions of your
       application.


1-16   Using Newton Internet Enabler
```

<!-- page 1-17 (pdf page 29) -->
```text
If grabbing of the link is progressing without errors, your callback function
gets called to report the progress. You can call the InetDisplayStatus
function, as shown in the above example. The myStatView view used in the
this example was created before the grab of the link was initiated, as shown
in the next section, “Retrieving and Displaying Link Status Information.”
The grab of the link terminates when the connection is made or when an
error occurs. Once the connection has been established, you can display your
own status view to show progress to the user.
If InetGrabLinkVerbose encounters an error, the error code will be a non-zero
value and your application has to do something with that error. In the
example function, a message is displayed and the connection attempt is
terminated.
If InetGrabLinkVerbose succeeds, the callback receives 'connected as the
value of linkStatus. At that point, you can perform any operations that are
appropriate. The example function takes this opportunity to convert its
remote echo host name into an IP address, which is saved in a local variable
by the DNSCallback function. While the name resolution is taking place, the
example updates the status display with its own message.

Retrieving and Displaying Link Status Information                               1
Many applications want to display status to the user while a net connection
is being established. Newton Internet Enabler makes this easy for you with
the InetDisplayStatus function, which displays link status information on
the Newton screen.

Note
Beginning with version 2.0, Newton Internet Enabler
includes the InetGrabLinkVerbose and
InetReleaseLinkVerbose functions. These functions
automatically display progress to the user, which relieves
you of having to display status while grabbing or releasing a
link. ◆
Here is the declaration of the InetDisplayStatus function:
statusView InetDisplayStatus(linkID, statusView, status)
You can use the InetDisplayStatus function in three ways, as follows:


Using Newton Internet Enabler                                              1-17
```

<!-- page 1-18 (pdf page 30) -->
```text
       ■   to create a new status view, pass nil as the value of each parameter:
             myStatusView := InetDisplayStatus(nil, nil, nil);

       ■   to display status for a link in an existing status view, pass in the link ID,
           the status view, and the status frame that was sent to your callback
           function:
             InetDisplayStatus(myLinkID, myStatusView, myStatus);

       ■   to remove and dispose of the status view, pass nil as the value of the
           status frame:
             InetDisplayStatus(myLinkID, myStatusView, nil);

       The InetStatusDisplay function creates and uses a view that is based on
       protoStatusTemplate. For information about this proto, see the chapter
       “Additional System Services” in Newton Programmer’s Guide.
       To initiate the status display, you need to open the status view. The most
       convenient place to do this is just before your call to the InetGrabLink
       function. For example, the following function creates the status view, stores it
       in myStatView for subsequent use, and then calls the InetGrabLink function:
       DoGrabLink := func()
          begin
          myStatView := InetDisplayStatus(nil, nil, nil);
          InetGrabLink(nil, self, 'GrabLinkCallback);
          end;

       While the grab operation is in progress, you can update the status display
       whenever your callback function gets called. For example, the following
       code segment from a grab link callback function updates the status display if
       no errors have occurred and if the link status has not yet become 'connected:
           if err = nil and status.linkStatus <> 'connected then
              InetDisplayStatus(linkID, myStatView, stat);

       When the grab operation is done, you can remove the status display. The
       following code segment from a grab link callback function removes the
       status display when the link status becomes 'connected:
       if err = nil and status.linkStatus = 'connected then
          InetDisplayStatus(linkID, myStatView, nil);

       The view displayed by the InetDisplayStatus function contains a button that
       the user can tap to call the InetCancelCurrentRequest function.




1-18   Using Newton Internet Enabler
```

<!-- page 1-19 (pdf page 31) -->
```text
Configuring Newton Internet Enabler for Your Endpoint                            1
After grabbing your Newton Internet Enabler link, you need to instantiate
your endpoint. You send the Instantiate message to your endpoint with the
options required to configure Newton Internet Enabler for your application.
You must set three options in your Instantiate message:
■   The 'inet service identifier option, which tells the Newton system
    software to use Newton Internet Enabler with your endpoint.
■   The Inet tool physical link ('ilid') option, which tells Newton Internet
    Enabler which link ID to use for your endpoint. Use the link ID that was
    returned by the InetGrabLinkVerbose function.
■   The Inet tool transport service type ('itsv') option, which tells Newton
    Internet Enabler which transport type (for example, UDP or TCP) to use
    for your endpoint.

Binding Your Endpoint with Newton Internet Enabler                               1
After you instantiate your endpoint, you need to bind it to an address. You
either bind your endpoint to connect (initiate an outgoing connection), or to
listen for an incoming connection. If you are binding an endpoint that is
going to listen, you always need to pass the Inet local port ('ilpt') option
when you send the Bind message to your endpoint. If you are binding an
endpoint that is going to connect, you need to pass the Inet local port option
for UDP links, but not for TCP links.
The Inet local port option has two data slots that you specify: a short value,
InetPortNumber, and a Boolean value, useDefaultPort. The useDefaultPort
value only applies when you are binding an endpoint to connect over a UDP




Using Newton Internet Enabler                                              1-19
```

<!-- page 1-20 (pdf page 32) -->
```text
       link. Assign the InetPortNumber a value as shown in Table 1-2 when sending
       the local port option with a Bind request:


       Table 1-2       Table 1-2 Local port numbers for binding with Newton Internet Enabler

                           Transport
       Bind type           service type     Local port number
       For                 TCP              The system always selects the local port
       connect                              number, so don’t set this option. You can,
                                            however, send a get (opGetCurrent) of this
                                            option with your Bind to retrieve the port
                                            number that the system assigned.
       For                 UDP              If you specify true for useDefaultPort,
       connect                              Newton Internet Enabler will select the
                                            local port to use and will return its value in
                                            the option.
                                            If you specify nil for useDefaultPort, you
                                            must supply a port number that is not in
                                            use or the Bind will fail.
       For listen          TCP              Specify a port number to listen on as
                                            defined by the IETF Assigned Numbers RFC
                                            document.
       For listen          UDP              Specify a port number to listen on as
                                            defined by the IETF Assigned Numbers RFC
                                            document.


       Connecting Your Endpoint with Newton Internet Enabler                               1
       After instantiating and binding your endpoint, you need to connect it. If you
       are using a TCP link, you need to pass the TCP remote socket ('itrs') option
       when you send the Connect message to your endpoint. This option sets the
       host address with which TCP connects. You can use the domain name server
       to get this address, as described in the section “Using the Domain Name
       Service Interface” beginning on page 1-32.




1-20   Using Newton Internet Enabler
```

<!-- page 1-21 (pdf page 33) -->
```text
If you are using a UDP link, you do not need to pass any options in your
Connect message.

If you are sending the Listen message to your endpoint, you do not need to
send any options with that message.

Packet Sizes                                                                    1
Table 1-3 shows the maximum packet size allowed by NIE for each
connection type. You need to specify the appropriate value in the
discardAfter slot of your stream specification, as shown in the example in
"Receiving Data With UDP".


Table 1-3       Table 1-3 Maximum packet sizes

                          Maximum UDP             Maximum TCP
Connection Type           packet data size        packet data size
PPP                                  568                     556
MacIP                                558                     546
Ethernet                           1472                     1460


If you attempt to send or receive a packet larger than the allowable size for
your connection, a kCommErrBufferOverflow error results and some data may
be lost.

Sending Data                                                                    1
You use Newton Internet Enabler to send data just as you would with any
Newton communications tool. You can set up an output specification frame
and send the Output message to your endpoint after you have established a
connection.




Using Newton Internet Enabler                                               1-21
```

<!-- page 1-22 (pdf page 34) -->
```text
       Note
       When you are sending data over the Internet, you usually
       need to insert a linefeed (unicodeLF) character in your data.
       Most Internet data uses linefeed-carriage return pairs, while
       the Newton uses only carriage returns. ◆

       Sending Data With a UDP Connection                                             1
       For UDP connections, you need to include the Inet UDP destination socket
       ('iuds') option to establish the destination of the UDP datagram. Your UDP
       output specification must include two flags in the sendFlags slot: the kPacket
       and kEOP flags.

       WARNING
       When you send data with a UDP connection, the output
       specification must not be nil. ◆


       The following code segment sends the string “Hello World!” out over a UDP
       link.
       local myUDPstreamOutputSpec := {
          form:          'string,
          sendFlags:     'kPacket+'kEOP,
       }

       local myUDPOptions :=
       [{
          label:       "iuds",
          type:        'option,
          opCode:      opSetCurrent,
          result:      nil,
          form:        'template,
          data:
          {
             arglist:
          [
             [130,43,2,2], // host address
             7,              // destination port number
          ],
             typelist:
             [
                 'struct,



1-22   Using Newton Internet Enabler
```

<!-- page 1-23 (pdf page 35) -->
```text
           ['array, 'byte, 4],
           'short
       ]
   }
}];

try
   ep:Output("Hello World!", myUDPOptions,
                                 myUDPstreamOutputSpec);
onexception |evt.ex.comm| do
   return :DoDisconnect();


Sending Data With a TCP Connection                                           1
For TCP links, you do not need to include any options in your Output
message, nor do you need to specify any sendFlags values in the output
specification frame. For example, the following code segment sends the
string “Hello World!” out over a TCP link.
local myTCPstreamOutputSpec := {
   form:          'string,
}

try
   ep:Output("Hello World!", nil, myTCPstreamOutputSpec);
onexception |evt.ex.comm| do
   return :DoDisconnect();

The above example calls the application’s DoDisconnect function if any
communication exception occurs while sending the data.
You can also send expedited data over a TCP link. Expedited data is a single
byte of data that gets sent immediately. For example, you might need to send
out a break character in the middle of transmitting a large amount of data. To
do so, you use the Inet expedited data option with your Output message. The
expedited data option is described on page 1-90.
See the chapter “Endpoint Interface” in Newton Programmer’s Guide for
detailed information about output specification frames and the Output
method.




Using Newton Internet Enabler                                             1-23
```

<!-- page 1-24 (pdf page 36) -->
```text
       Receiving Data                                                               1
       You use Newton Internet Enabler to receive data just as you would with any
       Newton communications tool. Typically, this means that you set up an input
       specification frame and send the SetInputSpec message to your endpoint.

       Note
       When you are receiving data from the Internet, you usually
       need to strip the linefeed (unicodeLF) characters from your
       data. Most Internet data uses linefeed-carriage return pairs,
       while the Newton just uses the carriage return. ◆

       Receiving Data With UDP                                                      1
       For UDP links, your input specification frame must include the kPacket
       receive flag and must include useEOP:true in the termination slot. In
       addition, you can include two options in the rcvOptions slot if you want to:
       include the UDP source socket option to retrieve the address of the datagram
       sender, and include the UDP destination socket option if you want to retrieve
       the exact address to which the packet you received was sent. The destination
       address might be other than your local address if the packet was sent to a
       broadcast address.
       The following code segment receives a datagram packet over a UDP link.
       local streamInputSpec := {
          form:          'string,
          termination:   {useEOP: true},
          discardAfter: 568,
          rcvFlags:      kPacket,
          rcvOptions:    {
                            label:    "iuss",
                            type:     'option,
                            opCode: opGetCurrent,
                            result: nil,
                            form:     'template,
                            data: {
                                   arglist:
                                   [
                                      [0,0,0,0], // host address
                                      0, // host port number
                                   ],
                                   typelist: kPortAddrStruct,



1-24   Using Newton Internet Enabler
```

<!-- page 1-25 (pdf page 37) -->
```text
                                [
                                    'struct,
                                    ['array, 'byte, 4],
                                    'short
                                ]
                          }
                     },

    inputScript: func(ep, data, terminator, options)
       begin
       // do something with data
       end,

    completionScript: func(ep, options, result)
       begin
          // skip error handling for cancelled requests
       if result <> kCommAbortErr then
          begin
          print("Error: " && result);
          ep:DoDisconnect();
          end;
       end,
}

try
   ep:SetInputSpec(streamInputSpec);
onexception |evt.ex.comm| do
   return :DoDisconnect();

The example input specification frame above tells Newton Internet Enabler
to receive a packet of data from the UDP link and provides two scripts: the
inputScript function to process normal completion of data reception and the
completionScript function to process unexpected termination of data
reception. In addition, this input spec includes a “get” of the UDP source
socket address, which will be filled in with the IP address of the host that
sent the datagram to your application.

WARNING
If you attempt to receive a packet larger than the value
specified in the discardAfter slot of your input specification
frame, a kCommErrBufferOverflow error results and some data
may be lost. ◆




Using Newton Internet Enabler                                           1-25
```

<!-- page 1-26 (pdf page 38) -->
```text
       Receiving Data With TCP                                                        1
       For TCP links, you do not need to include any options or specify any receive
       flags in your input specification frame. For example, the following code
       segment receives a carriage return-terminated string from a TCP connection.
       local streamInputSpec := {
          form:          'string,
          termination:   {endSequence: UnicodeCR},

           inputScript: func(ep, data, terminator, options)
              begin
              // do something with data
              end,

           completionScript: func(ep, options, result)
              begin
                 // skip error handling for cancelled requests
              if result <> kCommAbortErr then
                 begin
                 print("Error: " && result);
                 ep:DoDisconnect();
                 end;
              end,
       }

       try
          ep:SetInputSpec(streamInputSpec);
       onexception |evt.ex.comm| do
          return :DoDisconnect();

       The example input specification frame above tells Newton Internet Enabler
       to terminate input upon receiving a Unicode carriage return character and
       provides two scripts: the inputScript function to process normal completion
       of data reception and the completionScript function to process unexpected
       termination of data reception.

       WARNING
       Do not use the discardAfter slot in your input specification
       for TCP connections. If you want to limit the size of the data
       packet, specify the byteCount value in your termination
       frame. ◆




1-26   Using Newton Internet Enabler
```

<!-- page 1-27 (pdf page 39) -->
```text
You can also receive expedited data over a TCP link. When expedited data
arrives, your application is immediately notified: the link controller sends an
application event frame. The eventCode slot of this event frame has the value
T_SPECEVT, the ID is 'inet', and the data slot is the byte that was received.

See the chapter “Endpoint Interface” in Newton Programmer’s Guide for
detailed information about input specifications, the SetInputSpec method,
handling communications events, and other styles of receiving data with an
endpoint.

Disconnecting Your Endpoint                                                     1
When you have finished using your endpoint, you need to disconnect,
unbind, and dispose of it. The following function shows you an example of
finishing your use of an endpoint.
MyApp.DoDisconnect := func()
   begin
   if ep then begin// ignore all disconnect errors
      try
            ep:Disconnect(true, nil);
      onexception |evt.ex.comm| do
            nil;

       try
             ep:UnBind(nil)
       onexception |evt.ex.comm| do
             nil;

       try
            ep:Dispose()
      onexception |evt.ex.comm| do
            nil;
      end;
   end;


Releasing Your Link                                                             1
After your application is completely done with the link, or whenever you
will not be using the link for a long period of time (approximately 15
minutes or longer), you should release it by calling the
InetReleaseLinkVerbose function. If no other applications are using the link,
the Newton system software shuts it down.


Using Newton Internet Enabler                                              1-27
```

<!-- page 1-28 (pdf page 40) -->
```text
       You need to provide InetReleaseLinkVerbose with a link ID, a callback
       function, and a callback context frame:
           InetReleaseLinkVerbose(linkID, clientContext, clientCallback)

       IMPORTANT
       The clientContext value that you specify in your
       InetReleaseLinkVerbose call must match the clientContext
       value that you previously specified in your call to the
       InetGrabLinkVerbose (or InetGrabLink) function for this link.
       ◆
       The status value in your callback is a status frame, as described in the section
       “The Link Controller Status Frame” beginning on page 1-54. This frame
       contains the current link status value and other information. In your
       callback, you can determine the current status of the link after your release of
       it has completed, which will depend upon its use by other applications.
       Here is an example of a callback function for the InetReleaseLinkVerbose
       function:
       myApp.ReleaseLinkCallback := func(linkID, stat, err)
          begin
             // the app has disconnected the link
             // note that the link may still be active to other applications
          end;


       Power Management and Internet Links                                            1
       Whenever a link is active or a grablink is in progress, the Newton Internet
       Enabler modifies the handling of power-down requests in the following two
       ways:
       ■   The standard “power-down when idle” feature of the Newton is disabled.
       ■   If the user tries to power down with the power switch, the Newton
           Internet Enabler displays a dialog asking the user if he or she really wants
           to drop the link. If the user taps OK, the link is dropped and the Newton
           is powered down. If the user taps Cancel, the link is retained and the
           Newton remains powered.




1-28   Using Newton Internet Enabler
```

<!-- page 1-29 (pdf page 41) -->
```text
Registering Your Application for Status Change Notification                  1
Beginning with Newton Internet Enabler 2.0, you can register your
application to receive notification of status changes. This provides a
mechanism for two-way communications with the Internet manager, and
allows your application to take action when a link has been established or
released.
For example, every time an ISP connection is established, your application
could receive notification and then check for e-mail or synchronize the
Newton’s clock to a network time server. Your application could perform
these actions even when another application initiates the connection.
To create a notification-based NIE application, you need to follow these steps:
1. Register for link status change notification using the
   RegInetLinkStatusChange function. For example:

   callbackFrame := { isRegistered: kAppSymbol,
                   statChgFcn: func(linkId, statusFrame)
                   ...
                };

   RegInetLinkStatusChange(kAppSymbol, callbackFrame, 'statChgFcn);



Note
You should use the same symbol to register your application
for status change notification as you use in the isRegistered
slot of your callback frames. This notifies the system
software that you have registered for change notification. ◆
2. When your callback function receives notification of a connection event,
   you can request Internet services in the same manner as any other NIE
   application.
   The callback frame that you receive contains an additional slot named
   isRegistered. The value of this slot is the symbol that you supplied in
   your call to RegInetLinkStatusChange function. For example,
   callbackFrame := { isRegistered:kAppSymbol,
                  grablinkCallback:func(linkId, statusFrame, err)
                  ...
                  };




Using Newton Internet Enabler                                             1-29
```

<!-- page 1-30 (pdf page 42) -->
```text
          InetGrabLinkVerbose(nil, callbackFrame, 'grabLinkCallback);


       3. When your callback function receives notification of a 'okToDisconnect
          event, the function must return true if it is ok to drop the link, and nil if it
          is not okay to drop the link.
          For example, if you have instantiated an endpoint and are busy
          communicating with a remote service, return nil when you receive the
          'okToDisconnect event. If this happens, you should finish up your work as
          soon as possible and dispose of the endpoint.
          Your callback function must return nil for any unknown events that might
          be added in the future. The following shows an example of a callback
          function.
       func(linkID, statusFrame)
       begin
          local what := statusFrame.infoStatus;
          local base := GetRoot().(kAppSymbol);
          local busy := base.fBusyFlag;

          if what = 'okToDisconnect then
             begin
                if busy then         // begin disconnect process
                   AddDeferredSend(base, 'MAutoDisconnect, nil);
                return not busy;
             end;
          else if what = 'connected then// begin connect process
             AddDeferredSend(base, 'MAutoConnect, nil);
          nil;
       end;



       4. If you are holding the connection active after a request to disconnect, or if
          your application requested the connection, you need to release it. To do so,
          call the InetReleaseLinkVerbose function. For example:
          callbackFrame := { isRegistered:kAppSymbol,
                         relLinkCallback:func(linkId, statusFrame, err)
                         ...
                         };

          InetGrabLinkVerbose(nil, callbackFrame, 'relLinkCallback);




1-30   Using Newton Internet Enabler
```

<!-- page 1-31 (pdf page 43) -->
```text
5. Finally, unregister your application from receiving link status change
   notification by calling the UnRegInetLinkStatusChange function. For
   example:
    UnRegInetLinkStatusChange(kAppSymbol);


Multicasting                                                                  1
You can use multicasting to send or receive a limited broadcast, which means
that only the hosts that have joined a particular multicast group will receive
the broadcast. Multicast addresses are in the range 224.0.0.0 to
239.255.255.255, with addresses 224.0.0.0 and 224.0.0.1 reserved for
special use.
For a complete description of multicasting, see RFC 1112. Newton Internet
Enabler supports level 2 of IP multicasting.

IMPORTANT
Multicasting is only supported for UDP connections. ◆
To receive multicasts in your application, you need to send two options:
■   First, join a multicast group with the UDP multicast option, which is
    described in "Inet Tool UDP Multicast ('iumc') Option". You can use this
    option to “subscribe” to between one and four multicast groups. You also
    use this option to leave a multicast group.
    When you join a multicast group, Newton Internet Enabler sets up the
    TCP/IP stack to recognize (receive) packets sent to the specified multicast
    address. To enable receipt of the multicast packet by your endpoint, you
    must send the UDP broadcast option.
    You can only join multicast groups after the UDP connection is established.
■   To enable the receipt of multicast datagrams, send the UDP broadcast
    option, which is described in "Inet Tool UDP Broadcast ('iubc') Option".
    You use this option to specify whether or not you want to receive
    broadcasted datagrams and/or multicast datagrams. You can also use this
    option to specify that you want to receive copies of multicast datagrams
    that you send.




Using Newton Internet Enabler                                               1-31
```

<!-- page 1-32 (pdf page 44) -->
```text
       Using the Domain Name Service Interface                                          1
       You can use the Newton Internet Enabler domain name service functions to
       translate between host name and Internet address representations. Newton
       Internet Enabler provides the following domain name service global
       functions:
       ■   the DNSCancelRequests function cancels any pending DNS requests.
       ■   the DNSGetAddressFromName function translates a domain name into its
           corresponding Internet address.
       ■   the DNSGetMailAddress function translates a domain name into the Internet
           address for a mail server that serves that domain.
       ■   the DNSGetMailServerNameFromDomainName function translates a domain
           name into the domain name for a mail server that serves that domain.
       ■   the DSNGetNameFromAddress function translates an Internet address into its
           corresponding domain nam.
       Each of the DNS global functions is described in the section “Domain Name
       Service Functions and Methods” beginning on page 1-83.
       You must supply a clientContext and clientCallback parameter to each of the
       DNS functions, just as you do for the link controller functions. However, the
       DNS callback functions are called with different parameters than are the link
       controller functions.
       The callback function for DNSCancelRequests receives no parameters.
       The callback function for all of the other DNS functions receives two
       parameters: an array of DNS results frames and a result code. Each results
       frame contains a number of slots that describe the DNS operation that was
       performed. The format of these parameters is described in the section “The
       Domain Name Service Callback Function Format” beginning on page 1-65.
       For example, the DNSGetAddressFromName function is declared as follows:
       DNSGetAddressFromName(addr, clientContext, clientCallback)

       An example of a callback for this function is shown here:
       myApp.DNSGetAddrcallback := func(results, error)
          begin
          if error or length(results) < 1 then




1-32   Using Newton Internet Enabler
```

<!-- page 1-33 (pdf page 45) -->
```text
                      begin
                      print("DNS error: " && error);
                      // do something with the error
                      return;
                      end;

                     // save the resolved address
                  myRemoteIpAddr := results[0].resultIPAddress;
                  end;



               Using the Newton Internet Enabler Options                                         1
               Table 1-4 describes the Newton Internet Enabler options. Each of these
               options is described in detail in the section “Newton Internet Enabler
               Options” beginning on page 1-90.


               Table 1-4       Table 1-4 Newton Internet Enabler options

Option name                        Description                  When to use
Expedited data transfer            For expedited                Set this option with an Output
('iexp')                           transmission of data         call to transfer data on a TCP
                                   over a TCP link.             endpoint.
Expedited next byte                To expedite the next         Set this option with an Output
('iexn')                           byte in the output           call to transfer data on a TCP
                                   stream.                      endpoint.
Physical link identifier            To identify the link         Set this option at endpoint
('ilid')                           ID to use.                   instantiation time.
Local port                         To set the local port        Set this option if you are
('ilpt')                           number for TCP               binding to do a Listen (at
                                   binds.                       endpoint instantiation or bind
                                                                time). You don’t need to set this
                                                                option for a Connect.
                                   To set the local port        Set this option at endpoint
                                   number for UDP               instantiation or bind time.
                                   binds.




               Using Newton Internet Enabler                                                  1-33
```

<!-- page 1-34 (pdf page 46) -->
```text
              Table 1-4       Table 1-4 Newton Internet Enabler options (continued)

Option name                       Description                   When to use
                                  To retrieve the local         Retrieve the value of this option
                                  port number used for          when you are connecting,
                                  TCP or UDP.                   sending, or receiving data.
Inet profile                       To retrieve the local         At any time after the link is
('iprf')                          host and gateway              established.
                                  host IP addresses.
                                  For Ethernet
                                  connections, you can
                                  also retrieve the
                                  subnet mask.
TCP remote socket                 To set the socket to          Set the value of this option at
('itrs')                          which TCP connects.           before using the connection (at
                                                                endpoint instantiation, bind, or
                                                                connect time).
                                  To retrieve the sender        Get the value of this option
                                  address for data              when listening for data on a
                                  received over a TCP           TCP connection.
                                  link.
Transport service type            To set the transport          Set this option at endpoint
('itsv')                          service type (TCP or          instantiation time.
                                  UDP).
UDP destination socket            To set the destination        Set this option when sending
('iuds')                          address for data              data with a UDP connection.
                                  being sent over a
                                  UDP link.
                                  To retrieve the               Get this option when listening
                                  destination address           for data on a UDP connection.
                                  for data received
                                  over a UDP link.
UDP source socket                 To retrieve the source        Get the value of this option
('iuss')                          address for data              when listening for data on a
                                  received over a UDP           UDP connection.
                                  link.




1-34          Using Newton Internet Enabler
```

<!-- page 1-35 (pdf page 47) -->
```text
Determining if NIE Is Ready for Use                                              1
The Newton Internet Enabler software actually consists of a number of
independent services or modules. These modules load into memory in a
delayed manner and in an indeterminate order. You need to know that NIE is
fully loaded before calling the RegInetLinkStatusChange function. This
section explains how to determine if NIE is fully loaded and ready for use.
Whenever an NIE service is added or removed from the internal NIE
registry, the user configuration slot |InetServices:NIE| is updated. You can
thus use this as a trigger testing the availability of the NIE global API that
you need. The following code segment shows how to use user configuration
notification to test for the availability of an NIE function.
constant kInetServicesSymbol     := '|InetServices:NIE|;

DefineGlobalConstant('kMyDelayedRegFunc, func(what)
    if what = kInetServicesSymbol and
                       GlobalFnExists('RegInetLinkStatusChange) then
        RegInetLinkStatusChange(kAppSymbol, GetRoot().(kAppSymbol),
                                      'MLinkStatusChangeCallback)
);

InstallScript := func(partFrame, removeFrame)
    begin
    RegUserConfigChange(kAppSymbol, kMyDelayedRegFunc);
    AddDeferredCall(kMyDelayedRegFunc, [kInetServicesSymbol]);
    end;

RemoveScript := func(removeFrame)
    begin
    UnRegUserConfigChange(kAppSymbol);
    if GlobalFnExists('UnRegInetLinkStatusChange) then
        UnRegInetLinkStatusChange(kAppSymbol);
    end;

Note that this code segment does not unregister user configuration change
notification after the API becomes available. This allows your application to
be notified when a new version of NIE is installed without requiring a reboot
of the device.
However, you need to be aware that the code does assume that
RegInetLinkStatusChange can be called several times without balanced calls
to UnRegInetLinkStatusChange (which is true). In fact, the



Using Newton Internet Enabler                                              1-35
```
