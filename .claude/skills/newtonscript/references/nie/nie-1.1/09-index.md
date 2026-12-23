# Newton Internet Enabler 1.1 API guide — Index and colophon

Source: nie11api.pdf (Apple Computer, Inc., 1996), PDF pages 101-105, printed pages IN-1 to -. Text extracted with `pdftotext -layout`; running page headers removed, nothing else changed.

<!-- page IN-1 (pdf page 101) -->
```text
                             Index

A                                         domain name service
                                            about 1-2, 1-6
application-related error codes 1-38        using 1-28




B                                         E
binding                                   endpoints
  local port numbers for 1-18               and configuring links 1-16
binding endpoints with links 1-17           binding with links 1-17
                                            connecting with links 1-18
                                            disconnecting 1-25
                                            restrictions on use of 1-9
C                                           using several with one link 1-8, 1-9
                                            with links 1-8
callback functions 1-9                    error codes
   example of 1-10, 1-28                    application-related 1-38
   for DNS functions 1-55                   DNS 1-32
   for link controller functions 1-50       Inet tool 1-35
client callback 1-49                        PPP 1-35
client context 1-27, 1-49                   PPP internal 1-43
configuring links for endpoints 1-16        tool-specific 1-42
constants                                   UDP 1-41
   application-related error codes 1-38   events 1-46
   DNS error codes 1-32                     kEventToolSpecific 1-47
   Inet tool error codes 1-35             expedited data
   kEventToolSpecific 1-47                  receiving 1-25
   PPP error codes 1-35                     sending 1-21
   PPP internal error codes 1-43
   status code 1-31
   tool-specific error codes 1-42
   transport service type 1-31            G
   UDP error codes 1-41
                                          grabbing a link 1-5, 1-12


D
                                          I
default link identifier 1-13, 1-48
displaying status 1-15                    InetAddNewLinkEntry function 1-58
DNSCancelRequests function 1-28, 1-67     InetAddNewLinkEntryInternal function 1-58
DNS error codes 1-32                      InetCancelCurrentRequest function 1-59
DNSGetAddressFromName function 1-67       InetCancelLink function 1-59
DNSGetMailAddressFromName function 1-69   Inet communications tool
DNSGetMailServerNameFromDomainName          about 1-2
       function 1-70                      InetDisconnectLink function 1-60
DNSGetNameFromAddress function 1-71       InetDisplayStatus function 1-15, 1-60
DNS results frame 1-56                    InetGetAllLinksStatus function 1-62



                                                                                      IN-1
```

<!-- page IN-2 (pdf page 102) -->
```text
InetGetDefaultLinkID function 1-63               M
InetGetErrorString function 1-72
InetGetExceptionError function 1-73              methods and functions
InetGetLinkEntry function 1-63                    DNSCancelRequests 1-28, 1-67
InetGetLinkStatus function 1-63                   DNSGetAddressFromName 1-67
InetGrabLink function 1-12, 1-64                  DNSGetMailAddressFromName 1-69
InetOpenConnectionSlip function 1-64              DNSGetMailServerNameFromDomainName 1-70
Inet profile option 1-77                          DNSGetNameFromAddress 1-71
InetReleaseLink function 1-26, 1-65               InetAddNewLinkEntry 1-58
InetSetDefaultLinkID function 1-66                InetAddNewLinkEntryInternal 1-58
Inet tool                                         InetCancelCurrentRequest 1-59
  about 1-4                                       InetCancelLink 1-59
Inet tool error codes 1-35                        InetDisconnectLink 1-60
Inet tool expedited data transfer option 1-73     InetDisplayStatus 1-15, 1-60
Inet tool local port option 1-75                  InetGetAllLinksStatus 1-62
Inet tool physical link identifier option 1-74    InetGetDefaultLinkID 1-63
Inet tool TCP remote socket option 1-78           InetGetErrorString 1-72
Inet tool transport service type option 1-79      InetGetExceptionError 1-73
Inet tool UDP destination socket option 1-80      InetGetLinkEntry 1-63
Inet tool UDP source socket option 1-81           InetGetLinkStatus 1-63
Internet Setup program 1-2                        InetGrabLink 1-12, 1-64
                                                  InetOpenConnectionSlip 1-64
                                                  InetReleaseLink 1-26, 1-65
                                                  InetSetDefaultLinkID 1-66
K
kEventToolSpecific event 1-47
                                                 N
                                                 Newton Internet Enabler
L                                                 about 1-2
                                                  and communications endpoints 1-8
link controller                                   callback functions 1-9
   about 1-2, 1-4                                 components 1-3
   using 1-11                                     components of 1-2
link controller status frame 1-50                 events 1-46
link identifier 1-48                              options for 1-29
linkInfo frame 1-51                               using 1-7
link information frame 1-51
links
   binding with 1-17
   configuring with endpoints 1-16               O
   connecting to 1-18
   default identifier for 1-13                   options
   grabbing 1-5, 1-12                              for each endpoint call 1-29
   releasing 1-26                                  for Newton Internet Enabler 1-73
   sending data over 1-19                          Inet profile ('iprf') 1-77
   status of 1-15                                  Inet tool expedited data transfer ('iexp') 1-73
   with endpoints 1-8                              Inet tool local port ('ilpt') 1-75
   with multiple endpoints 1-8, 1-9                Inet tool physical link identifier ('ilid') 1-74
local port numbers 1-18                            Inet tool TCP remote socket ('itrs') 1-78
                                                   Inet tool transport service type ('itsv') 1-79
                                                   Inet tool UDP destination socket ('iuds') 1-80
                                                   Inet tool UDP source socket ('iuss') 1-81
                                                   using 1-29



IN-2
```

<!-- page IN-3 (pdf page 103) -->
```text
P
power management 1-27
PPP error codes 1-35
PPP internal error codes 1-43



R
receiving data 1-21
  expedited 1-25
  with TCP 1-24
  with UDP 1-22
releasing links 1-26
results frame 1-56



S
sending data 1-19
   expedited data 1-21
   with TCP 1-20
   with UDP 1-19
status code constants 1-31
status frame 1-50
status information 1-15



T
TCP
   receiving data with 1-24
   sending data with 1-20
tool-specific error codes 1-42
transport service type constants 1-31



U
UDP
 receiving data with 1-22
 sending data with 1-19
UDP error codes 1-41




                                         IN-3
```

<!-- page IN-4 (pdf page 104) -->
```text
IN-4
```

<!-- page - (pdf page 105) -->
```text
T H E   A P P L E   P U B L I S H I N G     S Y S T E M




This Apple manual was written, edited, and        Special thanks to Dan Chernikoff and Bruce
composed on a desktop publishing system           Thompson.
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
EDITORS
Linda Ackerman, Anne Szabla
PROJECT MANAGER
Gerry Kane
```
