# Newton Internet Enabler 1.1 API guide — Interface Reference: Newton Internet Enabler options (iexp, ilid, ilpt, iprf, itrs, itsv, iuds, iuss); exceptions

Source: nie11api.pdf (Apple Computer, Inc., 1996), PDF pages 85-95, printed pages 1-73 to 1-83. Text extracted with `pdftotext -layout`; running page headers removed, nothing else changed.

<!-- page 1-73 (pdf page 85) -->
```text
The InetGetErrorString function returns a message string that
corresponds to the error specified by errorNum.
If errorNum is not a Newton Internet Enabler error, this function calls the
ROM error function to retrieve the message string. If errorNum is not a
Newton Internet Enabler error and is not in the ROM error table,
InetGetErrorString returns a string containing errorNum.


InetGetExceptionError                                                           1
Integer InetGetExceptionError(exception)
Returns the error number corresponding to the exception.
exception             An exception frame.
The InetGetExceptionError function returns the error number
corresponding to the exception. You can call the InetGetErrorString
function with the returned value to convert the error code into a message
string.


Newton Internet Enabler Options                                                 1
This section describes the options that you can use to control Newton
Internet Enabler.


Inet Tool Expedited Data Transfer ('iexp') Option                               1
The Inet Tool expedited data transfer option is used for the expedited
transmission of an unsigned data byte. You can use this option with an
Output request to your endpoint to cause the data in that request to be sent
immediately. You typically use this to send a break character or a similar
indicator.
Here is an example of this option:

{
    label:            "iexp",
    type:             'option,



Newton Internet Enabler Interface Reference                                   1-73
```

<!-- page 1-74 (pdf page 86) -->
```text
           opCode:      opSetRequired,
           result:      nil,
           form:        'template,
           data:
           {
              arglist:
              [
                 15           // expeditedData byte
              ],
              typelist:
              [
                 'struct,
                 'byte
              ],
           },
       }
       The data slots in the expedited data transfer option frame are described in
       Table 1-6.


       Table 1-6       Inet tool expedited data transfer option data slots

       Option field                     Description
       expeditedData                    The data byte that was received or is to be sent.


       Inet Tool Physical Link Identifier ('ilid') Option                                 1
       The Inet physical link identifier option is used to set or retrieve the physical
       link identifier.
       Here is an example of using this option to set the physical link identifier:

       {
           label:             "ilid",
           type:              'option,


1-74   Newton Internet Enabler Interface Reference
```

<!-- page 1-75 (pdf page 87) -->
```text
    opCode:     opSetRequired,
    result:     nil,
    form:       'template,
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
Table 1-7.


Table 1-7       Inet tool physical link identifier option data slots

Option field                      Description
linkID                            The link identifier.


Inet Tool Local Port ('ilpt') Option                                             1
The Inet Tool local port option is used to set or retrieve the Internet port
number for a transport service. The rules shown in Table 1-9 apply to port
number assignments.
Here is an example of this option to set the port number:

{
    label:             "ilpt",


Newton Internet Enabler Interface Reference                                    1-75
```

<!-- page 1-76 (pdf page 88) -->
```text
           type:        'option,
           opCode:      opSetRequired,
           result:      nil,
           form:        'template,
           data:
           {
              arglist:
              [
                 7,              // inetPortNumber
                 nil,            // useDefault
              ],
              typelist:
              [
                 'struct,
                 'short,
                 'boolean
              ],
           },
       }
       The data slots in the local port option frame are described in Table 1-8.


       Table 1-8       Inet tool local port option data slots

       Option field                      Description
       inetPortNumber                    The reserved port number for this service. This
                                         value is used as described in Table 1-9
       useDefault                        A Boolean value that applies only to connect
                                         binds for the UDP transport service type. If
                                         useDefault is true, the default UDP port
                                         number is used.




1-76   Newton Internet Enabler Interface Reference
```

<!-- page 1-77 (pdf page 89) -->
```text
Table 1-9 shows the use of the inetPortNumber slot, based on the service
type and operation.


Table 1-9       Use of the port number by the Inet tool

Service type
and operation          Description
Connect over           TCP picks this port; no need to set.
TCP link
Listen over            The port on which to listen. Specify 0 to indicate
TCP link               listening on all ports or use one of the port numbers as
                       specified in IEFT Assigned Numbers RFC.
Connect over           The port to bind to locally. Specify useDefault:true
UDP link               to indicate that Newton Internet Enabler should choose
                       the port number for you, in which case the assigned
                       value will be returned in the option.
Listen over            The port on which to listen. Specify 0 to indicate
UDP link               listening on all ports or use one of the port numbers as
                       specified in IEFT Assigned Numbers RFC.


Inet Profile ('iprf') Option                                                      1
The Inet profile option is used to retrieve the the local and gateway IP
addresses used by your endpoint.
Here is an example of this option to get the IP addresses:

{
    label:      "iprf",
    type:       'option,
    opCode:     opGetCurrent,
    data:
    {
       arglist:
       [



Newton Internet Enabler Interface Reference                                  1-77
```

<!-- page 1-78 (pdf page 90) -->
```text
                       [0,0,0,0],        // local host (Newton) IP address
                       [0,0,0,0],        // gateway host IP address
                ],
                typelist:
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
       you are sending a Listen request over a TCP link, you can use this option
       to retrieve the address of the sender of the data.
       Here is an example of using this option to set the TCP remote socket:

       {
           label:       "itrs",
           type:        'option,
           opCode:      opSetRequired,
           result:      nil,
           form:        'template,
           data:
           {
              arglist:
              [
                  [130,43,2,2],        // hostAddress
                  7,                   // InetPortNumber
              ],



1-78   Newton Internet Enabler Interface Reference
```

<!-- page 1-79 (pdf page 91) -->
```text
         typelist:
         [
            'struct,
            ['array, 'byte, 4],
            'short
         ]
    },
}
The data slots in the TCP remote socket option frame are described in
Table 1-10.


Table 1-10      Inet tool TCP remote socket option data slots

Option field                     Description
hostAddress                      Internet address of remote host IP address,
                                 expressed as four single-byte values.
InetPortNumber                   Reserved Internet port identifier.


Inet Tool Transport Service Type ('itsv') Option                                 1
The Inet Tool transport service type option is used to specify the transport
service type associated with a link.
Here is an example of using this option to set the transport service type:

{
    label:             "itsv",
    type:              'option,
    opCode:            opSetRequired,
    result:            nil,
    form:              'template,
    data:
    {



Newton Internet Enabler Interface Reference                                    1-79
```

<!-- page 1-80 (pdf page 92) -->
```text
                arglist:
                [
                   kTCP                      // transportService
                ],
                typelist:
                [
                   'struct,
                   'ulong
                ],
           },
       }
       The data slots in the link service type option frame are described in
       Table 1-11.


       Table 1-11      Inet tool link service type option data slots

       Option field                      Description
       transportService                  The transport service type. Use one of the
                                         constants described in the section “Transport
                                         Service Type Constants” beginning on
                                         page 1-31.


       Inet Tool UDP Destination Socket ('iuds') Option                                  1
       The Inet Tool UDP destination socket option is used to set or retrieve the
       Internet destination host Internet socket address that is used for data
       transmission over a UDP link.
       Here is an example of using this option to retrieve the current UDP
       destination address:

       {
           label:             "iuds",
           type:              'option,



1-80   Newton Internet Enabler Interface Reference
```

<!-- page 1-81 (pdf page 93) -->
```text
    opCode:     opSetRequired,
    result:     nil,
    form:       'template,
    data:
    {
       arglist:
    [
       [0,0,0,0]      // hostAddress
       0,             // InetPortNumber
    ],
       typelist:
       [
          'struct,
          ['array, 'byte, 4],
          'short
       ]
    }
}
The data slots in the UDP destination socket option frame are described in
Table 1-12.


Table 1-12      Inet tool UDP destination socket option data slots

Option field                     Description
hostAddress                      The destination IP address, expressed as four
                                 single-byte values.
InetPortNumber                   The reserved Internet port identifier.


Inet Tool UDP Source Socket ('iuss') Option                                      1
The Inet Tool UDP source socket option is used to retrieve the host Internet
socket address that sent a datagram received by your application.



Newton Internet Enabler Interface Reference                                  1-81
```

<!-- page 1-82 (pdf page 94) -->
```text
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
                  [0,0,0,0],                          // hostAddress
                  port,                               // InetPortNumber
              ],
              typelist:
              [
                  'struct,
                  ['array, 'byte, 4],
                  'short
              ]
           },
       }
       The data slots in the UDP source socket option frame are described in
       Table 1-13.


       Table 1-13      Inet tool UDP source socket option data slots

       Option field                     Description
       hostAddress                      The source IP address, expressed as four
                                        single-byte values.
       InetPortNumber                   The reserved Internet port identifier.




1-82   Newton Internet Enabler Interface Reference
```

<!-- page 1-83 (pdf page 95) -->
```text
        Newton Internet Enabler Exceptions                                            1
        Any of the Newton Internet Enabler functions that receive a link identifier as
        a parameter can throw an exception if the link ID is not valid. The exception
        frame is as follows:

        {
             type: |evt.ex.comm|,
             error: kInetErrNoSuchLinkID,
        }
        This exception is raised in response to two conditions:
        ■   You passed in a link ID that does not exist.
        ■   You passed in nil as the link ID and there are not any links defined.



Summary of Newton Internet Enabler                                                    1

        Link Controller Errors                                                        1
        constant kInetErrNoSuchLinkID                                 := -60501;
        constant kInetErrLinkDisconnected                             := -60504;
        constant kInetErrConnectLinkFailed                            := -60505;


        DNS Errors                                                                    1
        constant kDNSErrNoAnswerFoundYet                              := -60751;
        constant kDNSErrInternalErr                                   := -60752;
        constant kDNSErrNameSyntaxErr                                 := -60791;
        constant kDNSErrNoNameServer                                  := -60794;
        constant kDNSErrAuthNameErr                                   := -60795;
        constant kDNSErrNoAnswerErr                                   := -60796;
        constant kDNSErrNonexistentDomain                             := -60797;



        Summary of Newton Internet Enabler                                          1-83
```
