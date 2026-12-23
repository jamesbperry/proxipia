# Newton Internet Enabler 2.0 API guide — Interface Reference: DNS functions; debugging functions; error functions

Source: NIE2API.PDF (Apple Computer, Inc., 1997), PDF pages 95-101, printed pages 1-83 to 1-89. Text extracted with `pdftotext -layout`; Mac Roman ligature/quote glyphs that pdftotext mis-decoded (fi, fl, curly quotes) were mapped back to the intended characters; running page headers removed, nothing else changed.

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

<!-- page 1-84 (pdf page 96) -->
```text
       ■   If that request is not successful, DNSGetAddressFromName appends the local
           domain name and a period to a copy of nameString and attempts name
           resolution with that string.

       DNSGetMailAddressFromName                                                        1
       DNSGetMailAddressFromName(nameString,clientContext,clientCallback)
       Translates a domain name into the Internet address for a mail server that
       serves that domain.
       nameString            An Internet domain name string.
       clientContext         The client context, as described in the section "The
                             Client Context Parameter".
       clientCallback        The client callback function, as described in the section
                             "The Domain Name Service Callback Function Format".
       The DNSGetMailAddressFromName function returns the IP address of a mail
       server that serves the domain specified by nameString.
       DNSGetMailAddressFromName fills in the resultIPAddress slot in a DNS results
       frame, as described in the section “The Domain Name Service Callback
       Function Format” beginning on page 1-65, and calls your callback function
       with the result code and that frame as parameters. The following is an
       example of a results frame for the DNSGetMailAddressFromName function:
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




1-84   Newton Internet Enabler Interface Reference
```

<!-- page 1-85 (pdf page 97) -->
```text
■ DNSGetMailAddressFromName first appends a period to a copy of nameString
    and attempts name resolution with that string.
■   If that request is not successful, DNSGetMailAddressFromName appends the
    local domain name and a period to a copy of nameString and attempts
    mail server resolution with that string.
If there is more than one mail server for the domain specified by nameString,
the results array contains multiple resultDomainName frames, one for each
mail server. The frames are ordered in the results frame according to the
preference order of the mail exchange resource record.

DNSGetMailServerNameFromDomainName                                                1
DNSGetMailServerNameFromDomainName( nameString,
                 clientContext,clientCallback)
Translates a domain name into the domain name for a mail server that serves
that domain.
nameString            An Internet domain name string.
clientContext         The client context, as described in the section "The
                      Client Context Parameter".
clientCallback        The client callback function, as described in the section
                      "The Client Callback Parameter".
The DNSGetMailServerNameFromDomainName function returns the domain name
for a mail server that serves the domain specified by nameString.
DNSGetMailServerNameFromDomainName fills in the resultDomainName slot in a
DNS results frame, as described in the section “The Domain Name Service
Callback Function Format” beginning on page 1-65, and calls your callback
function with the result code and that frame as parameters. The following is
an example of a results frame for the DNSGetMailServerNameFromDomainName
function:
[
    {
    type kDNSDomainNameType,
    targetDomainName "newton.com.",
    resultDomainName "mail.newton.com.",
}
]




Newton Internet Enabler Interface Reference                                  1-85
```

<!-- page 1-86 (pdf page 98) -->
```text
       The result code is nil if the function succeeded; otherwise, the result code is
       one of the error codes described in the section “DNS Error Codes” beginning
       on page 1-39.
       If nameString ends with the period ('.') character, the string is assumed to be
       in conformance with RFC 1123. If nameString does not end with the period
       character, DNSGetMailServerNameFromDomainName attempts to complete the
       name as follows:
       ■ DNSGetMailServerNameFromDomainName first appends a period to a copy of
           nameString and attempts name resolution with that string.
       ■   If that request is not successful, DNSGetMailServerNameFromDomainName
           appends the local domain name and a period to a copy of nameString and
           attempts name resolution with that string.
       If there is more than one mail server for the domain specified by nameString,
       the results array contains multiple resultDomainName frames, one for each
       mail server. The frames are ordered in the results frame according to the
       preference order of the mail exchange resource record. This is the order in
       which a mail application should attempt to connect to the SMTP ports of
       these servers.

       DNSGetNameFromAddress                                                             1
       DNSGetNameFromAddress(address, clientContext,clientCallback)
       Translates an Internet address into its corresponding domain name.
       address               An Internet IP address, specified as a NewtonScript
                             array of four integer values. For example:
                            [155, 227, 54, 3].

       clientContext         The client context, as described in the section "The
                             Client Context Parameter".
       clientCallback        The client callback function, as described in the section
                             "The Client Callback Parameter".
       The DNSGetAddressFromName function finds the domain name string for the IP
       address. DNSGetNameFromAddress fills in the resultDomainName slot in a DNS
       results frame, as described in the section “The Domain Name Service
       Callback Function Format” beginning on page 1-65, and calls your callback




1-86   Newton Internet Enabler Interface Reference
```

<!-- page 1-87 (pdf page 99) -->
```text
function with the result code and that frame as parameters. The following is
an example of a results frame for the DNSGetAddressFromName function:
[
    {
    type kDNSDomainNameType,
    targetIPAddress [155,227,54,3],
    resultDomainName "newton.com.",
    }
]

The result code is nil if the function succeeded; otherwise, the result code is
one of the error codes described in the section “DNS Error Codes” beginning
on page 1-39.
If there is more than one domain name for the address specified by address,
the results array contains multiple results frames, each with a
resultDomainName slots.



Newton Internet Debugging Functions                                                1
This section describes the functions you can use to help in debugging
Newton Internet Enabler applications.

InetObjectToString                                                                 1
string InetObjectToString(object)
Converts an object into a string representation for debugging purposes.
object                A NewtonScript object.
The InetObjectToString function is similar to the SPrintObject function,
except that InetObjectToString handles a larger number of object types,
relevant to debugging Newton Internet Enabler applications.
The InetObjectToString function has the following characteristics:
■   it respects the printDepth global variable, with a printDepth of less than 0
    considered “infinite depth”
■   it respects the printLength global variable, with a printLength of less than
    0 considered “infinite length”




Newton Internet Enabler Interface Reference                                  1-87
```

<!-- page 1-88 (pdf page 100) -->
```text
       ■   it follows _proto pointers if the global variable printProto is true
       ■   it follows _parent pointers if the global variable printParent is true
       ■   it traps recursive references, thus avoiding endless loops
       ■   it prints a reference number for each frame and array to make back
           pointer references sensible
       ■   it prints real numbers according to the format specified in the global string
           variable printReal (for example, “%.2f”)
       ■   it prints an informational string for any exceptions, rather than a string
           version of the actual object


       Newton Internet Enabler Error Functions                                          1
       This section describes the functions you can use to work with errors
       generated by the Newton Internet Enabler.

       InetGetErrorString                                                               1
       String InetGetErrorString(errorNum)
       Retrieves the error message string for the specified errorNum.
       errorNum               An exception frame.
       The InetGetErrorString function returns a message string that corresponds
       to the error specified by errorNum.
       If errorNum is not a Newton Internet Enabler error, this function calls the
       ROM error function to retrieve the message string. If errorNum is not a
       Newton Internet Enabler error and is not in the ROM error table,
       InetGetErrorString returns a string containing errorNum.


       InetGetExceptionError                                                            1
       Integer InetGetExceptionError(exception)
       Returns the error number corresponding to the exception.
       exception              An exception frame.




1-88   Newton Internet Enabler Interface Reference
```

<!-- page 1-89 (pdf page 101) -->
```text
The InetGetExceptionError function returns the error number corresponding
to the exception. You can call the InetGetErrorString function with the
returned value to convert the error code into a message string.


Newton Internet Enabler Options                                                1
This section describes the options that you can use to control Newton
Internet Enabler.

Inet Tool Expedited Next Byte Transfer ('iexn') Option                         1
The Inet Tool expedited next byte transfer option allows you to immediately
transfer a byte of data over a TCP connection without specifying the data in
the option; instead, the next byte of data in the output data stream is
expedited.
This option contains no fields. It must accompany an output (PutBytes
option) request. When the expedited next byte option accompanies an output
request, the system software sends the first byte in the output data stream as
TCP expedited data.
This option is new in Newton Internet Enabler version 2.0.

Note
You can only use this option with TCP connections. ◆

Inet Tool Expedited Data Transfer ('iexp') Option                              1
The Inet Tool expedited data transfer option is used for the expedited
transmission of an unsigned data byte. You can use this option with an
Output request to your endpoint to cause the data in that request to be sent
immediately. You typically use this to send a break character or a similar
indicator.

WARNING
This option is still available; however, it has been deprecated
and my not be available in future releases. Use the expedited
next byte option, as described on page 1-90. ◆



Newton Internet Enabler Interface Reference                                1-89
```
