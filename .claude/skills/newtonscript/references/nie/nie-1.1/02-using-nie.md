# Newton Internet Enabler 1.1 API guide — Using Newton Internet Enabler (grab link, bind, connect, send, receive, disconnect, release, DNS, options)

Source: nie11api.pdf (Apple Computer, Inc., 1996), PDF pages 19-42, printed pages 1-7 to 1-30. Text extracted with `pdftotext -layout`; running page headers removed, nothing else changed.

<!-- page 1-7 (pdf page 19) -->
```text
        IMPORTANT
        The Newton Internet Enabler implements what is known as
        a “stub domain name service resolver.” The NIE domain
        name resolver does not re-query the server based on what
        type of response it received. This means that users must
        specify a recursive name server for their DNS server.
        The use of the domain name server functions is explained in the section
        “Using the Domain Name Service Interface” beginning on page 1-28.



Using Newton Internet Enabler                                                        1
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
        on page 1-9 describes the format and use of callback functions with Newton
        Internet Enabler.
        The section “Using the Newton Internet Enabler Link Controller” beginning
        on page 1-11 outlines the basic sequence of steps that you need to perform to
        use the link controller with a Newton communications endpoint. The
        subsections of “Using the Newton Internet Enabler Link Controller” describe
        each step in detail.
        The section “Using the Domain Name Service Interface” beginning on
        page 1-28 describes how to use the domain name service API to translate
        between Internet addresses and domain name strings.



        Using Newton Internet Enabler                                               1-7
```

<!-- page 1-8 (pdf page 20) -->
```text
      The section “Using the Newton Internet Enabler Options” beginning on
      page 1-29 provides detailed information about using Newton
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
      Newton Internet Enabler Options” beginning on page 1-29 for information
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




1-8   Using Newton Internet Enabler
```

<!-- page 1-9 (pdf page 21) -->
```text
1. Grab the link, as described in the section “Grabbing a Link” beginning on
   page 1-12.
2. Instantiate your first endpoint for use with Newton Internet Enabler. Use
   this endpoint to perform communications and then dispose of the
   endpoint.
3. Instantiate, use, and dispose of other endpoints.
4. Release your Newton Internet Enabler link, as described in the section
   “Releasing Your Link” beginning on page 1-26.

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
For example, the InetCancelLink function calls the callback function that
you provide after it finishes its operation. Your callback function for
InetCancelLink can determine if an error occurred and can determine the
current status of the link that you wanted cancelled.



Using Newton Internet Enabler                                                1-9
```

<!-- page 1-10 (pdf page 22) -->
```text
       Some operations call your callback function more than once. For example,
       the InetGrabLink function calls the callback function you provide many
       times during its operations. You can use your InetGrabLink callback
       function to monitor the progress of the grab, since each call to it provides
       you with the current status.
       When a function requires that you specify a callback function, you do so by
       providing a context frame and the symbol of the function defined in that
       frame that you want to use as the callback function. For example, the
       InetGrabLink function takes three parameters and is declared as follows:

           InetGrabLink(linkID, clientContext, clientCallback);
       When you call InetGrabLink, you must specify a frame (or your application
       frame) as the value of clientContext, and you must specify a function defined
       in the frame as the value of clientCallback.
       You might create a callback function for your InetGrabLink calls that looks
       like the following:

       myApp.GrabLinkCallback := func(linkID, stat, err)
          begin
          if err=nil and stat.linkStatus <> 'connected then
             ;     // display status
          if err then
             ;     //handle the error
          // link established, so resolve the address
          end;
       Then, when you call the InetGrabLink function in your application, you
       pass it the name of your callback function. For example:

       myApp.TestGrab := func()
          begin
          myStatusView := InetStatusDisplay(nil, nil, nil);
          InetGrabLink(nil, self, 'GrabLinkCallback);
          ...
          end;


1-10   Using Newton Internet Enabler
```

<!-- page 1-11 (pdf page 23) -->
```text
This function first calls the InetStatusDisplay function to create and
display the status view. The call to InetGrabLink uses the default link ID
and specifies self (the application frame) as the value of the clientContext
parameter, and 'GrabLinkCallback (the symbol for the callback function)
as the value of the clientCallback parameter. The GrabLinkCallback
function will be called repeatedly while the system is attempting to grab the
link, until either the status is 'connected or an error occurs.
The section “Grabbing a Link” beginning on page 1-12 provides a complete
example and explanation of a callback function for the InetGrabLink
function.
The section “Retrieving and Displaying Link Status Information” beginning
on page 1-15 describes how to use the InetStatusDisplay function to
display the progress of your InetGrabLink operation.
The section “Newton Internet Enabler Function Parameter Information”
beginning on page 1-48 provides a detailed description of the clientContext
and clientCallback parameters that you use in your Newton Internet Enabler
function calls.


Using the Newton Internet Enabler Link Controller                               1
The following is the sequence of steps that you need to perform when using
Newton Internet Enabler in your application. Each step is described in detail
in the sections that follow.
1. Grab a link by calling the InetGrabLink function. Before calling
   InetGrabLink, call InetOpenConnectionSlip to allow the user to
   modify the default link settings. While the link is being grabbed, call the
   InetDisplayStatus function to report the current link status to the
   user. After the link is grabbed, store the returned link ID into a variable for
   future access.
2. Instantiate an endpoint, passing down the Inet configuration options.
3. Bind the endpoint. The options that you pass down depend on whether
   you are using TCP or UDP, and on whether you are binding to initiate an
   outgoing connection (connect) or to wait for an incoming connection
   (listen).


Using Newton Internet Enabler                                                 1-11
```

<!-- page 1-12 (pdf page 24) -->
```text
       4. Connect the endpoint. If you are using a TCP link, pass down the TCP
          remote socket option.
       5. Set up the input spec for your endpoint.
       6. Set up the output spec for your endpoint.
       7. Send and receive data.
       8. Disconnect and dispose of your endpoint.
       9. Release the link by calling the InetReleaseLink function.

       Grabbing a Link                                                                    1
       To get started, you need to establish (grab) a link. To establish a link, you
       need to call the InetGrabLink function. Before calling InetGrabLink, you
       should call the InetOpenConnectionSlip function to allow the user to
       modify the default link settings. This function also resets the default link ID.

           InetOpenConnectionSlip(linkID, clientContext, clientSlipCallback)
       After InetOpenConnectionSlip finishes, it calls your callback function to
       let you know whether or not to proceed with the connection process.
       InetOpenConnectionSlip passes one parameter, a symbol, to your
       callback function. If the symbol is 'connect, you should proceed with the
       connection; if not, the user cancelled the connection,
       After calling InetOpenConnectionSlip, you call InetGrabLink with a
       link ID, a callback function, and a callback context frame:

           InetGrabLink(linkID, clientContext, clientCallback)
       For the linkID, you can tell InetGrabLink to use the default link by using
       nil or you can use an identifier returned by the InetAddNewLinkEntry
       function as the value of this parameter. You can also call the
       InetGetDefaultLinkID function to get the ID of the default link. When
       you specify nil, the system software uses the link ID that has been
       established as the default link ID. This is the ID established by the user in the
       connection slip. You almost always use nil as the value of this parameter to




1-12   Using Newton Internet Enabler
```

<!-- page 1-13 (pdf page 25) -->
```text
specify the default link ID, especially if you have first called
InetOpenConnectionSlip.
The InetGrabLink operation can take some time to complete. After you
call the InetGrabLink function, the Newton system software repeatedly
calls your callback function to report the current status of grabbing the link.
InetGrabLink calls your callback function until either an error occurs or
until the status becomes 'connected.
The status value in your callback is a status frame, as described in the section
“The Link Controller Status Frame” beginning on page 1-50. This frame
contains the current link status value and (possibly) other information. In
your callback, you can use the InetDisplayStatus function to show the
current status to the user. The next section, “Retrieving and Displaying Link
Status Information,” describes how to display status to the user.
Here is an example of a callback function for the InetOpenConnectionSlip
function:

mySlipCallback := func(action)
   if action = 'connect then
      InetGrabLink(nil, self, 'GrablinkCallback);
Here is an example of a callback function for the InetGrabLink function:

myApp.GrabLinkCallback := func(linkID, stat, err)
   begin
   myLinkID := linkID;
   if err then
      begin
               // handle the error
      GetRoot():Notify(kNotifyAlert, kAppName,
                       call kGetInetError with (err));
               // close the status dialog
      InetDisplayStatus(nil, myStatusView, nil);
      end
   else if status.linkStatus <> 'connected then



Using Newton Internet Enabler                                                1-13
```

<!-- page 1-14 (pdf page 26) -->
```text
                       begin
                             // just update the status dialog
                       InetDisplayStatus(nil, myStatusView, status);
                       end
           else        begin
                             // now connected, soclose status dialog
                             // or start sending your own status
                       local myStatus := {
                             statusText:"Resolving Internet Address",};
                       InetDisplayStatus(nil, myStatusView, myStatus);
                             // resolve our host name address
                       DNSGetAddressFromName("apple.com",self,
                                                        DNSCallback);
                       end;
           end;
       The first statement, myLinkID:=linkID, saves the ID of the link that
       InetGrabLink is in the process of grabbing in one of your variables. You
       might want to store the link ID for use in other portions of your application.
       If grabbing of the link is progressing without errors, your callback function
       gets called to report the progress. You can call the InetDisplayStatus
       function, as shown in the above example. The myStatView view used in the
       this example was created before the grab of the link was initiated, as shown
       in the next section, “Retrieving and Displaying Link Status Information.”
       The grab of the link terminates when the connection is made or when an
       error occurs. In either case, you can remove the status display view at that
       point. To do so, call the InetDisplayStatus function with nil as the
       value of the status parameter.
       If InetGrabLink encounters an error, the error code will be a non-zero
       value and your application has to do something with that error. In the
       example function, a message is displayed and the connection attempt is
       terminated.
       If InetGrabLink succeeds, the callback receives 'connected as the value
       of linkStatus. At that point, you can perform any operations that are


1-14   Using Newton Internet Enabler
```

<!-- page 1-15 (pdf page 27) -->
```text
appropriate. The example function takes this opportunity to convert its
remote echo host name into an IP address, which is saved in a local variable
by the DNSCallback function. While the name resolution is taking place,
the example updates the status display with its own message.


Retrieving and Displaying Link Status Information                              1
Many applications want to display status to the user while a net connection
is being established. Newton Internet Enabler makes this easy for you with
the InetDisplayStatus function, which displays link status information
on the Newton screen. Here is the declaration of the function:

statusView InetDisplayStatus(linkID, statusView, status)
You can use the InetDisplayStatus function in three ways, as follows:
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
in myStatView for subsequent use, and then calls the InetGrabLink
function:




Using Newton Internet Enabler                                                1-15
```

<!-- page 1-16 (pdf page 28) -->
```text
       DoGrabLink := func()
          begin
          myStatView := InetDisplayStatus(nil, nil, nil);
          InetGrabLink(nil, self, 'GrabLinkCallback);
          end;
       While the grab operation is in progress, you can update the status display
       whenever your callback function gets called. For example, the following
       code segment from a grab link callback function updates the status display if
       no errors have occurred and if the link status has not yet become
       'connected:

            if err = nil and status.linkStatus <> 'connected then
               InetDisplayStatus(linkID, myStatView, stat);

       When the grab operation is done, you can remove the status display. The
       following code segment from a grab link callback function removes the
       status display when the link status becomes 'connected:

       if err = nil and status.linkStatus = 'connected then
          InetDisplayStatus(linkID, myStatView, nil);
       The view displayed by the InetDisplayStatus function contains a button
       that the user can tap to call the InetCancelLink function.


       Configuring Newton Internet Enabler for Your Endpoint                       1
       After grabbing your Newton Internet Enabler link, you need to instantiate
       your endpoint. You send the Instantiate message to your endpoint with
       the options required to configure Newton Internet Enabler for your
       application.
       You must set three options in your Instantiate message:
       ■   The 'inet service identifier option, which tells the Newton system
           software to use Newton Internet Enabler with your endpoint.




1-16   Using Newton Internet Enabler
```

<!-- page 1-17 (pdf page 29) -->
```text
■   The Inet tool physical link ('ilid') option, which tells Newton Internet
    Enabler which link ID to use for your endpoint. Use the link ID that was
    returned by the InetGrabLink function.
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
InetPortNumber, and a Boolean value, useDefaultPort. The
useDefaultPort value only applies when you are binding an endpoint to




Using Newton Internet Enabler                                              1-17
```

<!-- page 1-18 (pdf page 30) -->
```text
       connect over a UDP link. Assign the InetPortNumber a value as shown in
       Table 1-1 when sending the local port option with a Bind request:


       Table 1-1       Local port numbers for binding with Newton Internet Enabler

                           Transport
       Bind type           service type     Local port number
       For                 TCP              The system always selects the local port
       connect                              number, so don’t set this option. You can,
                                            however, send a get (opGetCurrent) of
                                            this option with your Bind to retrieve the
                                            port number that the system assigned.
       For                 UDP              If you specify true for useDefaultPort,
       connect                              Newton Internet Enabler will select the
                                            local port to use and will return its value in
                                            the option.
                                            If you specify nil for useDefaultPort,
                                            you must supply a port number that is not
                                            in use or the Bind will fail.
       For listen          TCP              Specify a port number to listen on as
                                            defined by the IETF Assigned Numbers RFC
                                            document.
       For listen          UDP              Specify a port number to listen on as
                                            defined by the IETF Assigned Numbers RFC
                                            document.


       Connecting Your Endpoint with Newton Internet Enabler                             1
       After instantiating and binding your endpoint, you need to connect it. If you
       are using a TCP link, you need to pass the TCP remote socket ('itrs')
       option when you send the Connect message to your endpoint. This option
       sets the host address with which TCP connects. You can use the domain
       name server to get this address, as described in the section “Using the
       Domain Name Service Interface” beginning on page 1-28.




1-18   Using Newton Internet Enabler
```

<!-- page 1-19 (pdf page 31) -->
```text
If you are using a UDP link, you do not need to pass any options in your
Connect message.
If you are sending the Listen message to your endpoint, you do not need to
send any options with that message.


Sending Data                                                                 1
You use Newton Internet Enabler to send data just as you would with any
Newton communications tool. You can set up an output specification frame
and send the Output message to your endpoint after you have established a
connection.

Note
When you are sending data over the Internet, you usually
need to insert a linefeed (unicodeLF) character in your
data. Most Internet data uses linefeed-carriage return pairs,
while the Newton uses only carriage returns. ◆

Sending Data With a UDP Connection                                           1
For UDP connections, you need to include the Inet UDP destination socket
('iuds') option to establish the destination of the UDP datagram. Your
UDP output specification must include two flags in the sendFlags slot: the
kPacket and kEOP flags.

WARNING
When you send data with a UDP connection, the output
specification must not be nil. ▲


The following code segment sends the string “Hello World!” out over a UDP
link.

local myUDPstreamOutputSpec := {
   form:          'string,
   sendFlags:     'kPacket+'kEOP,
}


Using Newton Internet Enabler                                              1-19
```

<!-- page 1-20 (pdf page 32) -->
```text
       local myUDPOptions :=
       [{
           label:        "iuds",
           type:         'option,
           opCode:       opSetCurrent,
           result:       nil,
           form:         'template,
           data:
           {
              arglist:
           [
              [130,43,2,2], // host address
              7,               // destination port number
           ],
              typelist:
              [
                  'struct,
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

       Sending Data With a TCP Connection                                       1
       For TCP links, you do not need to include any options in your Output
       message, nor do you need to specify any sendFlags values in the output



1-20   Using Newton Internet Enabler
```

<!-- page 1-21 (pdf page 33) -->
```text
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
byte of data that gets sent immediately. The data byte gets inserted in front of
any data on the remote end that has been received but not yet processed. For
example, you might need to send out a break character in the middle of
transmitting a large amount of data. To do so, you use the Inet expedited
data option with your Output message. The expedited data option is
described on page 1-73.
See the chapter “Endpoint Interface” in Newton Programmer’s Guide for
detailed information about output specification frames and the Output
method.


Receiving Data                                                                 1
You use Newton Internet Enabler to receive data just as you would with any
Newton communications tool. Typically, this means that you set up an input
specification frame and send the SetInputSpec message to your endpoint.




Using Newton Internet Enabler                                               1-21
```

<!-- page 1-22 (pdf page 34) -->
```text
       Note
       When you are receiving data from the Internet, you usually
       need to strip the linefeed (unicodeLF) characters from your
       data. Most Internet data uses linefeed-carriage return pairs,
       while the Newton just uses the carriage return. ◆

       Receiving Data With UDP                                                    1
       For UDP links, your input specification frame must include the kPacket
       receive flag and must include useEOP:true in the termination slot. In
       addition, you can include two options in the rcvOptions slot if you want
       to: include the UDP source socket option to retrieve the address of the
       datagram sender, and include the UDP destination socket option if you want
       to retrieve the exact address to which the packet you received was sent. The
       destination address might be other than your local address if the packet was
       sent to a broadcast address.
       The following code segment receives a datagram packet over a UDP link.

       local streamInputSpec := {
          form:          'string,
          termination:   {useEOP: true},
          discardAfter: 565,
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



1-22   Using Newton Internet Enabler
```

<!-- page 1-23 (pdf page 35) -->
```text
                                    typelist: kPortAddrStruct,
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
inputScript function to process normal completion of data reception and
the completionScript function to process unexpected termination of data


Using Newton Internet Enabler                                          1-23
```

<!-- page 1-24 (pdf page 36) -->
```text
       reception. In addition, this input spec includes a “get” of the UDP source
       socket address, which will be filled in with the IP address of the host that
       sent the datagram to your application.

       WARNING
       If you attempt to send or receive a packet larger than the
       value specified in the discardAfter slot of your input
       specification frame, a kCommErrBufferOverflow error
       results and some data may be lost. The maximum size of a
       UDP packet for Newton Internet Enabler is 565. ▲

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



1-24   Using Newton Internet Enabler
```

<!-- page 1-25 (pdf page 37) -->
```text
}

try
   ep:SetInputSpec(streamInputSpec);
onexception |evt.ex.comm| do
   return :DoDisconnect();

The example input specification frame above tells Newton Internet Enabler
to terminate input upon receiving a Unicode carriage return character and
provides two scripts: the inputScript function to process normal
completion of data reception and the completionScript function to
process unexpected termination of data reception.

WARNING
Do not use the discardAfter slot in your input
specification for TCP connections. If you want to limit the
size of the data packet, specify the byteCount value in your
termination frame. ▲
You can also receive expedited data over a TCP link. When expedited data
arrives, your application is immediately notified: the link controller sends an
application event frame. The eventCode slot of this event frame has the
value kEventToolSpecific and the data slot is the byte that was
received.
See the chapter “Endpoint Interface” in Newton Programmer’s Guide for
detailed information about input specifications, the SetInputSpec method,
handling communications events, and other styles of receiving data with an
endpoint.


Disconnecting Your Endpoint                                                   1
When you have finished using your endpoint, you need to disconnect,
unbind, and dispose of it. The following function shows you an example of
finishing your use of an endpoint.




Using Newton Internet Enabler                                              1-25
```

<!-- page 1-26 (pdf page 38) -->
```text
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


       Releasing Your Link                                                         1
       After your application is completely done with the link, or whenever you
       will not be using the link for a long period of time (approximately 15
       minutes or longer), you need to release it by calling the InetReleaseLink
       function. If no other applications are using the link, the Newton system
       software shuts it down.
       You need to provide InetReleaseLink with a link ID, a callback function,
       and a callback context frame:




1-26   Using Newton Internet Enabler
```

<!-- page 1-27 (pdf page 39) -->
```text
     InetReleaseLink(linkID, clientContext, clientCallback)

IMPORTANT
The clientContext value that you specify in your
InetReleaseLink call must match the clientContext value
that you previously specified in your call to the
InetGrabLink function for this link. Otherwise, an error
will occur. ▲
The status value in your callback is a status frame, as described in the section
“The Link Controller Status Frame” beginning on page 1-50. This frame
contains the current link status value and other information. In your
callback, you can determine the current status of the link after your release of
it has completed, which will depend upon its use by other applications.
Here is an example of a callback function for the InetReleaseLink
function:

myApp.ReleaseLinkCallback := func(linkID, stat, err)
   begin
   if stat.linkStatus = 'idle then
      ; // do something here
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




Using Newton Internet Enabler                                                1-27
```

<!-- page 1-28 (pdf page 40) -->
```text
       Using the Domain Name Service Interface                                      1
       You can use the Newton Internet Enabler domain name service functions to
       translate between host name and Internet address representations. Newton
       Internet Enabler provides the following domain name service global
       functions:
       ■   the DNSCancelRequests function cancels any pending DNS requests.
       ■   the DNSGetAddressFromName function translates a domain name into
           its corresponding Internet address.
       ■   the DNSGetMailAddress function translates a domain name into the
           Internet address for a mail server that serves that domain.
       ■   the DNSGetMailServerNameFromDomainName function translates a
           domain name into the domain name for a mail server that serves that
           domain.
       ■   the DSNGetNameFromAddress function translates an Internet address
           into its corresponding domain nam.
       Each of the DNS global functions is described in the section “Domain Name
       Service Functions and Methods” beginning on page 1-67.
       You must supply a clientContext and clientCallback parameter to each of the
       DNS functions, just as you do for the link controller functions. However, the
       DNS callback functions are called with different parameters than are the link
       controller functions.
       The callback function for DNSCancelRequests receives no parameters.
       The callback function for all of the other DNS functions receives two
       parameters: an array of DNS results frames and a result code. Each results
       frame contains a number of slots that describe the DNS operation that was
       performed. The format of these parameters is described in the section “The
       Domain Name Service Callback Function Format” beginning on page 1-55.
       For example, the DNSGetAddressFromName function is declared as follows:

       DNSGetAddressFromName(addr, clientContext, clientCallback)
       An example of a callback for this function is shown here:



1-28   Using Newton Internet Enabler
```

<!-- page 1-29 (pdf page 41) -->
```text
               myApp.DNSGetAddrcallback := func(results, error)
                  begin
                  if error or length(results) < 1 then
                     begin
                     print("DNS error: " && error);
                     // do something with the error
                     return;
                     end;

                       // save the resolved address
                    myRemoteIpAddr := results[0].resultIPAddress;
                    end;


               Using the Newton Internet Enabler Options                                         1
               Table 1-2 describes the Newton Internet Enabler options. Each of these
               options is described in detail in the section “Newton Internet Enabler
               Options” beginning on page 1-73.


               Table 1-2       Newton Internet Enabler options

Option name                        Description                   When to use
Expedited data transfer            For expedited                 Set this option with an Output
('iexp')                           transmission of data          call to transfer data on a TCP
                                   over a TCP link.              endpoint.
Physical link identifier           To identify the link          Set this option at endpoint
('ilid')                           ID to use.                    instantiation time.
Local port                         To set the local port         Set this option if you are
('ilpt')                           number for TCP                binding to do a Listen (at
                                   binds.                        endpoint instantiation or bind
                                                                 time). You don’t need to set this
                                                                 option for a Connect.




               Using Newton Internet Enabler                                                   1-29
```

<!-- page 1-30 (pdf page 42) -->
```text
               Table 1-2       Newton Internet Enabler options (continued)

Option name                        Description                  When to use
                                   To set the local port        Set this option at endpoint
                                   number for UDP               instantiation or bind time.
                                   binds.
                                   To retrieve the local        Retrieve the value of this option
                                   port number used for         when you are connecting,
                                   TCP or UDP.                  sending, or receiving data.
Inet profile                       To retrieve the local        At any time after the link is
('iprf')                           host and gateway             established.
                                   host IP addresses.
TCP remote socket                  To set the socket to         Set the value of this option at
('itrs')                           which TCP connects.          before using the connection (at
                                                                endpoint instantiation, bind, or
                                                                connect time).
                                   To retrieve the sender       Get the value of this option
                                   address for data             when listening for data on a
                                   received over a TCP          TCP connection.
                                   link.
Transport service type             To set the transport         Set this option at endpoint
('itsv')                           service type (TCP or         instantiation time.
                                   UDP).
UDP destination socket             To set the destination       Set this option when sending
('iuds')                           address for data             data with a UDP connection.
                                   being sent over a
                                   UDP link.
                                   To retrieve the              Get this option when listening
                                   destination address          for data on a UDP connection.
                                   for data received
                                   over a UDP link.
UDP source socket                  To retrieve the source       Get the value of this option
('iuss')                           address for data             when listening for data on a
                                   received over a UDP          UDP connection.
                                   link.




1-30           Using Newton Internet Enabler
```
