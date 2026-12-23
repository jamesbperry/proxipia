# Newton Internet Enabler 2.0 API guide — Index and colophon

Source: NIE2API.PDF (Apple Computer, Inc., 1997), PDF pages 121-124, printed pages IN-1 to -. Text extracted with `pdftotext -layout`; Mac Roman ligature/quote glyphs that pdftotext mis-decoded (fi, fl, curly quotes) were mapped back to the intended characters; running page headers removed, nothing else changed.

<!-- page IN-1 (pdf page 121) -->
```text
                            Index

A                                         DNSGetMailServerNameFromDomainName
                                                function 1-86
address array 1-52                        DNSGetNameFromAddress function 1-87
address string 1-52                       DNS results frame 1-66
application-related error codes 1-43      domain name server result type constants 1-37
                                          domain name service
                                            about 1-5, 1-9
                                            using 1-32
B
binding
  local port numbers for 1-20             E
binding endpoints with links 1-19
                                          endpoints
                                            and configuring links 1-19
                                            binding with links 1-19
C                                           connecting with links 1-20
                                            disconnecting 1-27
callback functions 1-12                     restrictions on use of 1-12
   example of 1-13, 1-32                    using several with one link 1-11, 1-12
   for DNS functions 1-65                   with links 1-11
   for link controller functions 1-54     error codes
client callback 1-53                        application-related 1-43
client context 1-28, 1-53                   DNS 1-39
configuring links for endpoints 1-19         Inet tool 1-41
constants                                   multicast 1-50
   application-related error codes 1-43     PPP 1-40
   DNS error codes 1-39                     PPP internal 1-47
   domain name server result type 1-37      tool-specific 1-47
   Inet tool error codes 1-41               UDP 1-46
   multicast error codes 1-50             events 1-51
   PPP error codes 1-40                   expedited data
   PPP internal error codes 1-47            receiving 1-27
   status code 1-36                         sending 1-23
   tool-specific error codes 1-47
   transport service type 1-37
   UDP error codes 1-46
                                          G
                                          grabbing a link 1-8, 1-15
D
default link identifier 1-15, 1-52
displaying status 1-17                    I
DNSCancelRequests function 1-32, 1-83
DNS error codes 1-39                      InetAddNewLinkEntry function 1-67
DNSGetAddressFromName function 1-84       InetAddNewLinkEntryInternal function 1-68
DNSGetMailAddressFromName function 1-85   InetBuildStatusFrame function 1-68
                                          InetCancelCurrentRequest function 1-69



                                                                                          IN-1
```

<!-- page IN-2 (pdf page 122) -->
```text
InetCancelLink function 1-69                           configuring with endpoints 1-19
Inet communications tool                               connecting to 1-20
  about 1-5                                            default identifier for 1-15
InetDisconnectLink function 1-70                       grabbing 1-8, 1-15
InetDisplayStatus function 1-17, 1-70                  releasing 1-27
InetGetAllLinksStatus function 1-72                    sending data over 1-21
InetGetDefaultLinkID function 1-73                     status of 1-17
InetGetErrorString function 1-89                       with endpoints 1-11
InetGetExceptionError function 1-89                    with multiple endpoints 1-11, 1-12
InetGetIPAddress function 1-73                       local port numbers 1-20
InetGetLinkEntry function 1-73
InetGetLinkStatus function 1-74
InetGrabLink function 1-15, 1-75
InetGrabLinkVerbose function 1-74                    M
InetIPAddressToString function 1-76
InetIPStringToAddress function 1-76                  methods and functions
InetIsSameIPAddress function 1-76                     DNSCancelRequests 1-32, 1-83
InetIsSameIPAddressStr function 1-77                  DNSGetAddressFromName 1-84
InetIsValidIPAddress function 1-77                    DNSGetMailAddressFromName 1-85
InetIsValidIPAddressStr function 1-78                 DNSGetMailServerNameFromDomainName 1-86
InetIsZeroIPAddress function 1-78                     DNSGetNameFromAddress 1-87
InetObjectToString function 1-88                      InetAddNewLinkEntry 1-67
InetOpenConnectionSlip function 1-78                  InetAddNewLinkEntryInternal 1-68
Inet profile option 1-94                               InetBuildStatusFrame 1-68
InetReleaseLink function 1-28, 1-80                   InetCancelCurrentRequest 1-69
InetReleaseLinkVerbose function 1-79                  InetCancelLink 1-69
InetSetDefaultLinkID function 1-82                    InetDisconnectLink 1-70
Inet tool                                             InetDisplayStatus 1-17, 1-70
  about 1-7                                           InetGetAllLinksStatus 1-72
Inet tool error codes 1-41                            InetGetDefaultLinkID 1-73
Inet tool expedited data transfer option 1-90         InetGetErrorString 1-89
Inet tool expedited next byte transfer option 1-90    InetGetExceptionError 1-89
Inet tool local port option 1-92                      InetGetIPAddress 1-73
Inet tool physical link identifier option 1-91         InetGetLinkEntry 1-73
Inet tool TCP remote socket option 1-95               InetGetLinkStatus 1-74
Inet tool transport service type option 1-96          InetGrabLink 1-15, 1-75
Inet tool UDP broadcast option 1-101                  InetGrabLinkVerbose 1-74
Inet tool UDP destination socket option 1-97          InetIPAddressToString 1-76
Inet tool UDP multicast option 1-99                   InetIPStringToAddress 1-76
Inet tool UDP source socket option 1-98               InetIsSameIPAddress 1-76
Internet Setup program 1-4                            InetIsSameIPAddressStr 1-77
                                                      InetIsValidIPAddress 1-77
                                                      InetIsValidIPAddressStr 1-78
                                                      InetIsZeroIPAddress 1-78
L                                                     InetObjectToString 1-88
                                                      InetOpenConnectionSlip 1-78
link controller                                       InetReleaseLink 1-28, 1-80
   about 1-5, 1-7                                     InetReleaseLinkVerbose 1-79
   using 1-14                                         InetSetDefaultLinkID 1-82
link controller status frame 1-54                     RegInetLinkStatusChange 1-82
link identifier 1-52                                   UnRegInetLinkStatusChange 1-83
linkInfo frame 1-55                                  multicast error codes 1-50
link information frame 1-55                          multicasting 1-31
links
   binding with 1-19



IN-2
```

<!-- page IN-3 (pdf page 123) -->
```text
N                                                        S
Newton Internet Enabler                                  sending data 1-21
 about 1-4                                                  expedited data 1-23
 and communications endpoints 1-11                          with TCP 1-23
 callback functions 1-12                                    with UDP 1-22
 components 1-6                                          status change notification 1-29
 components of 1-4                                       status code constants 1-36
 events 1-51                                             status frame 1-54
 options for 1-33                                        status information 1-17
 using 1-10


                                                         T
O
                                                         TCP
options                                                     receiving data with 1-26
  for each endpoint call 1-33                               sending data with 1-23
  for Newton Internet Enabler 1-90                       tool-specific error codes 1-47
  Inet profile ('iprf') 1-94                              transport service type constants 1-37
  Inet tool expedited data transfer ('iexp') 1-90
  Inet tool expedited next byte transfer ('iexp') 1-90
  Inet tool local port ('ilpt') 1-92
  Inet tool physical link identifier ('ilid') 1-91        U
  Inet tool TCP remote socket ('itrs') 1-95
  Inet tool transport service type ('itsv') 1-96         UDP
  Inet tool UDP broadcast ('iubc') 1-101                  receiving data with 1-24
  Inet tool UDP destination socket ('iuds') 1-97          sending data with 1-22
  Inet tool UDP multicast ('iumc') 1-99                  UDP error codes 1-46
  Inet tool UDP source socket ('iuss') 1-98              UnRegInetLinkStatusChange function 1-83
  using 1-33



P
packet sizes 1-21
power management 1-28
PPP error codes 1-40
PPP internal error codes 1-47



R
receiving data 1-24
  expedited 1-27
  with TCP 1-26
  with UDP 1-24
RegInetLinkStatusChange function 1-82
releasing links 1-27
results frame 1-66




                                                                                                   IN-3
```

<!-- page - (pdf page 124) -->
```text
T H E   A P P L E   P U B L I S H I N G     S Y S T E M




This Apple manual was written, edited, and        Special thanks to Dan Chernikoff, Rob
composed on a desktop publishing system           Sirota, and Bruce Thompson.
using Apple Macintosh computers and
FrameMaker software. Proof pages were
created on an Apple LaserWriter Pro 630
printer. Final page negatives were output
directly from the text and graphics files. Line
art was created using Adobe™ Illustrator.
PostScript™, the page-description language
for the LaserWriter, was developed by Adobe
Systems Incorporated.
Text type is Palatino® and display type is
Helvetica®. Bullets are ITC Zapf Dingbats®.


LEAD WRITER
Gary Hillerson
PROJECT LEADER
Christopher Bey
ILLUSTRATOR
Peggy Kunz
EDITOR
M.P. McKowen
PROJECT MANAGER
Gerry Kane
```
