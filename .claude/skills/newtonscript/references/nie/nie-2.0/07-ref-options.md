# Newton Internet Enabler 2.0 API guide — Interface Reference: Newton Internet Enabler options (iexn, iexp, ilid, ilpt, iprf, itrs, itsv, iuds, iuss, iumc, iubc)

Source: NIE2API.PDF (Apple Computer, Inc., 1997), PDF pages 102-113, printed pages 1-90 to 1-101. Text extracted with `pdftotext -layout`; Mac Roman ligature/quote glyphs that pdftotext mis-decoded (fi, fl, curly quotes) were mapped back to the intended characters; running page headers removed, nothing else changed.

<!-- page 1-90 (pdf page 102) -->
```text
       Here is an example of this option:
       {
           label:       "iexp",
           type:        'option,
           opCode:      opSetRequired,
           result:      nil,
           form:        'template,
           data:
           {
              arglist:
              [
                  15          // expeditedData byte
              ],
              typelist:
              [
                  'struct,
                  'byte
              ],
           },
       }

       The data slots in the expedited data transfer option frame are described in
       Table 1-8.


       Table 1-8       Table 1-8 Inet tool expedited data transfer option data slots

       Option field                     Description
       expeditedData                    The data byte that was received or is to be sent.


       Inet Tool Physical Link Identifier ('ilid') Option                                1
       The Inet physical link identifier option is used to set or retrieve the physical
       link identifier.
       Here is an example of using this option to set the physical link identifier:
       {
           label:          "ilid",
           type:           'option,
           opCode:         opSetRequired,
           result:         nil,
           form:           'template,



1-90   Newton Internet Enabler Interface Reference
```

<!-- page 1-91 (pdf page 103) -->
```text
    data:
    {
       arglist:
       [
          linkID
       ],
       typelist:
       [
          'struct,
          'ulong
       ],
    },
}

The data slots in the physical link identifier option frame are described in
Table 1-9.


Table 1-9       Table 1-9 Inet tool physical link identifier option data slots

Option field                      Description
linkID                            The link identifier.


Inet Tool Local Port ('ilpt') Option                                               1
The Inet Tool local port option is used to set or retrieve the Internet port
number for a transport service. The rules shown in Table 1-11 apply to port
number assignments.
Here is an example of this option to set the port number:
{
    label:      "ilpt",
    type:       'option,
    opCode:     opSetRequired,
    result:     nil,
    form:       'template,
    data:
    {
       arglist:
       [
           7,            // inetPortNumber
           nil,          // useDefault




Newton Internet Enabler Interface Reference                                      1-91
```

<!-- page 1-92 (pdf page 104) -->
```text
                ],
                typelist:
                [
                   'struct,
                   'short,
                   'boolean
                ],
           },
       }

       The data slots in the local port option frame are described in Table 1-10.


       Table 1-10      Table 1-10 Inet tool local port option data slots

       Option field                      Description
       inetPortNumber                    The reserved port number for this service. This
                                         value is used as described in Table 1-11
       useDefault                        A Boolean value that applies only to connect
                                         binds for the UDP transport service type. If
                                         useDefault is true, the default UDP port
                                         number is used.




1-92   Newton Internet Enabler Interface Reference
```

<!-- page 1-93 (pdf page 105) -->
```text
Table 1-11 shows the use of the inetPortNumber slot, based on the service type
and operation.


Table 1-11      Table 1-11 Use of the port number by the Inet tool

Service type
and operation          Description
Connect over           TCP picks this port; no need to set.
TCP link
Listen over            The port on which to listen. Specify 0 to indicate
TCP link               listening on all ports or use one of the port numbers as
                       specified in IEFT Assigned Numbers RFC.
Connect over           The port to bind to locally. Specify useDefault:true to
UDP link               indicate that Newton Internet Enabler should choose the
                       port number for you, in which case the assigned value
                       will be returned in the option.
Listen over            The port on which to listen. Specify 0 to indicate
UDP link               listening on all ports or use one of the port numbers as
                       specified in IEFT Assigned Numbers RFC.


Inet Profile ('iprf') Option                                                      1
The Inet profile option is used to retrieve the the local and gateway IP
addresses used by your endpoint.
Here is an example of this option to get the IP addresses:
{
    label:       "iprf",
    type:        'option,
    opCode:      opGetCurrent,
    data:
    {
       arglist:
       [
           [0,0,0,0],     // local host (Newton) IP address
           [0,0,0,0],     // gateway host IP address
       ],
       typelist:



Newton Internet Enabler Interface Reference                                  1-93
```

<!-- page 1-94 (pdf page 106) -->
```text
                [
                     'struct,
                     ['array, 'byte, 4],
                     ['array, 'byte, 4],
                ],
           },
       }


       Inet Tool TCP Remote Socket ('itrs') Option                                    1
       The Inet Tool TCP remote socket option is used to set or retrieve the
       parameters of the remote host. If you are sending a Connect request over a
       TCP link, you must use this option to retrieve the remote socket address; if
       you are sending a Listen request over a TCP link, you can use this option to
       retrieve the address of the sender of the data.
       Here is an example of using this option to set the TCP remote socket:
       {
           label:        "itrs",
           type:         'option,
           opCode:       opSetRequired,
           result:       nil,
           form:         'template,
           data:
           {
              arglist:
              [
                  [130,43,2,2],         // hostAddress
                  7,                    // InetPortNumber
              ],
              typelist:
              [
                  'struct,
                  ['array, 'byte, 4],
                  'short
              ]
           },
       }




1-94   Newton Internet Enabler Interface Reference
```

<!-- page 1-95 (pdf page 107) -->
```text
The data slots in the TCP remote socket option frame are described in
Table 1-12.


Table 1-12      Table 1-12 Inet tool TCP remote socket option data slots

Option field                     Description
hostAddress                      Internet address of remote host IP address,
                                 expressed as four single-byte values.
InetPortNumber                   Reserved Internet port identifier.


Inet Tool Transport Service Type ('itsv') Option                                 1
The Inet Tool transport service type option is used to specify the transport
service type associated with a link.
Here is an example of using this option to set the transport service type:
{
    label:        "itsv",
    type:         'option,
    opCode:       opSetRequired,
    result:       nil,
    form:         'template,
    data:
    {
       arglist:
       [
           kTCP            // transportService
       ],
       typelist:
       [
           'struct,
           'ulong
       ],
    },
}




Newton Internet Enabler Interface Reference                                    1-95
```

<!-- page 1-96 (pdf page 108) -->
```text
       The data slots in the link service type option frame are described in
       Table 1-13.


       Table 1-13      Table 1-13 Inet tool link service type option data slots

       Option field                      Description
       transportService                  The transport service type. Use one of the
                                         constants described in the section “Transport
                                         Service Type Constants” beginning on
                                         page 1-37.


       Inet Tool UDP Destination Socket ('iuds') Option                                  1
       The Inet Tool UDP destination socket option is used to set or retrieve the
       Internet destination host Internet socket address that is used for data
       transmission over a UDP link.
       Here is an example of using this option to retrieve the current UDP
       destination address:
       {
           label:        "iuds",
           type:         'option,
           opCode:       opSetRequired,
           result:       nil,
           form:         'template,
           data:
           {
              arglist:
           [
              [0,0,0,0]        // hostAddress
              0,               // InetPortNumber
           ],
              typelist:
              [
                  'struct,
                  ['array, 'byte, 4],
                  'short
              ]
           }
       }




1-96   Newton Internet Enabler Interface Reference
```

<!-- page 1-97 (pdf page 109) -->
```text
The data slots in the UDP destination socket option frame are described in
Table 1-14.


Table 1-14      Table 1-14 Inet tool UDP destination socket option data slots

Option field                     Description
hostAddress                      The destination IP address, expressed as four
                                 single-byte values.
InetPortNumber                   The reserved Internet port identifier.


Inet Tool UDP Source Socket ('iuss') Option                                       1
The Inet Tool UDP source socket option is used to retrieve the host Internet
socket address that sent a datagram received by your application.
Here is an example of using this option to retrieve the UDP source socket:
{
    label:        "iuds",
    type:         'option,
    opCode:       opGetCurrent,
    result:       nil,
    form:         'template,
    data:
    {
       arglist:
       [
           [0,0,0,0],               // hostAddress
           port,                    // InetPortNumber
       ],
       typelist:
       [
           'struct,
           ['array, 'byte, 4],
           'short
       ]
    },
}




Newton Internet Enabler Interface Reference                                     1-97
```

<!-- page 1-98 (pdf page 110) -->
```text
       The data slots in the UDP source socket option frame are described in
       Table 1-15.


       Table 1-15      Table 1-15 Inet tool UDP source socket option data slots

       Option field                     Description
       hostAddress                      The source IP address, expressed as four
                                        single-byte values.
       InetPortNumber                   The reserved Internet port identifier.


       Inet Tool UDP Multicast ('iumc') Option                                         1
       You use the Inet Tool UDP multicast option to join or leave a multicast
       group. To join a multicast group, specify kJoinMulticastGroup (1) in the
       arguments list; to leave a multicast group, specify kLeaveMulticastGroup (2).

       Note
       You must send both the UDP multicast ('iumc') and UDP
       broadcast ('iubc') options if you want to receive multicast
       packets. ◆
       Here is an example of using this option to join the multicast group for
       multicast address 224.0.0.100:
       {
           label:       "iumc",
           type:        'option,
           opCode:      opSetRequired,
           result:      nil,
           form:        'template,
           data:
           {
              arglist:
              [
                  NIL,                 // the tool
                  NIL,                 // fExtendedResult
                  1                    // kMulticastRequest
                  [224,0,0,100]
              ],
              typelist:



1-98   Newton Internet Enabler Interface Reference
```

<!-- page 1-99 (pdf page 111) -->
```text
         [
             'struct,
             'long,            // particular tool
             'long,            // fExtendedResult
             'ulong            // kMulticastRequest
             ['array, 'byte, 4],
         ]
    },
}

The data slots in the UDP multicast option frame are described in Table 1-16.


Table 1-16      Table 1-16 Inet tool UDP multicast option frame slots

Option field                     Description
fExtendedResult                  The result code of the operation; this slot is
                                 valid when the result of the option request is
                                 opFailure. Table 1-17 shows the result codes
                                 that you can receive from this option.
kMulticastRequest                The operation type: use one of the following
                                 values:
                                 kJoinMulticastGroup           1
                                 kLeaveMulticastGroup          2



Table 1-17 shows the possible values of the fExtendedResult slot when your
option request returns opFailure.


Table 1-17      Table 1-17 UDP multicast option errors

Error code                           Explanation
kCommErrNotConnected                 The connection is not established.




Newton Internet Enabler Interface Reference                                   1-99
```

<!-- page 1-100 (pdf page 112) -->
```text
        Table 1-17      Table 1-17 UDP multicast option errors

        Error code                          Explanation
        kCommErrBadCommand                  The transport type is not UDP.
        kCommErrBadParameter                The kMulticastRequest slot does not contain
                                            a valid value.
        kInetToolErrLeaveMulticast          You specified kLeaveMulticastGroup for a
                                            multicast group that you had not previously
                                            joined.


        Inet Tool UDP Broadcast ('iubc') Option                                       1
        You use the Inet Tool UDP broadcast option to control receiving broadcast
        datagrams, receiving multicasted datagrams, and whether multicast
        datagrams that you send are also received by your connection end.

        Note
        You must send both the UDP multicast ('iumc') and UDP
        broadcast ('iubc') options if you want to receive multicast
        packets. ◆
        Here is an example of using this option to receive multicast datagrams:
        {
            label:       "iubc",
            type:        'option,
            opCode:      opSetRequired,
            result:      nil,
            form:        'template,
            data:
            {
               arglist:
               [
                   NIL,                 // fReceiveBroadcast
                   true,                // fReceiveMulticast
                   NIL                  // fEchoMulticast
               ],
               typelist:
               [
                   'struct,
                   'boolean,         // fReceiveBroadcast



1-100   Newton Internet Enabler Interface Reference
```

<!-- page 1-101 (pdf page 113) -->
```text
                     'boolean,          // fReceiveMulticast
                     'boolean           // fEchoMulticast
                 ]
            },
        }

        The data slots in the UDP broadcast option frame are described in Table 1-18.


        Table 1-18      Table 1-18 Inet tool UDP broadcast option frame slots

        Option field                    Description
        fReceiveBroadcast               Set to true to enable receiving of broadcasted
                                        datagrams. This slot defaults to NIL.
        fReceiveMulticast               Set to true to enable receiving of multicasted
                                        datagrams. This slot defaults to true.
        fEchoMulticast                  Set to true to enable receiving of multicast
                                        datagrams that you send. This slot defaults to
                                        NIL.




Summary of Newton Internet Enabler                                                       1

        Link Controller Errors                                                           1
        constant kInetErrNoSuchLinkID                         := -60501;
        constant kInetErrLinkDisconnected                     := -60504;
        constant kInetErrConnectLinkFailed                    := -60505;
        constant kInetErrTooManyISPLinks                      := -60506;
        constant kInetErrNoSuchPhysicalLayerService           := -60507;
        constant kInetErrNoSuchLinkLayerService               := -60508;
        constant kInetErrBadIPAddress                         := -60509;
        constant kInetErrPowerOff                             := -60510;
        constant kInetErrScriptTimeout                        := -60511;
        constant kInetErrScriptCommand                        := -60512;




        Summary of Newton Internet Enabler                                          1-101
```
