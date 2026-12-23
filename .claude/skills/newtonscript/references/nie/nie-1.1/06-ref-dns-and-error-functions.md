# Newton Internet Enabler 1.1 API guide — Interface Reference: DNS functions and methods; error functions

Source: nie11api.pdf (Apple Computer, Inc., 1996), PDF pages 79-85, printed pages 1-67 to 1-73. Text extracted with `pdftotext -layout`; running page headers removed, nothing else changed.

<!-- page 1-67 (pdf page 79) -->
```text
you pass nil as the value of a linkID parameter. For more information about
the default link ID, see “The Link Identifier Parameter” on page 1-48.


Domain Name Service Functions and Methods                                      1
This section describes the functions and methods that you can use to access
the domain name service.


DNSCancelRequests                                                              1
DNSCancelRequests(clientContext, clientCallback)
Cancels outstanding domain name server requests.
clientContext         The client context, as described in the section “The
                      Client Context Parameter” on page 1-49.
clientCallback        The client callback function. This function is called with
                      no parameters, in contrast to the other DNS callback
                      functions.
The DNSCancelRequests function cancels any outstanding domain name
service requests that have been made by the client with context clientContext.
You must supply the same value for clientContext as you did when you made
the DNS request.
Newton Internet Enabler will not call the callback functions for any DNS
requests that get cancelled.

WARNING
The callback function that you supply to
DNSCancelRequests does not have any parameters. This
is different from the other DNS callback functions. ◆

DNSGetAddressFromName                                                          1
DNSGetAddressFromName(nameString, clientContext,clientCallback)
Translates a domain name into its corresponding Internet address.




Newton Internet Enabler Interface Reference                                  1-67
```

<!-- page 1-68 (pdf page 80) -->
```text
       nameString            An Internet domain name string.
       clientContext         The client context, as described in the section “The
                             Client Context Parameter” on page 1-49.
       clientCallback        The client callback function, as described in the section
                             “The Domain Name Service Callback Function Format”
                             on page 1-55.
       The DNSGetAddressFromName function resolves the domain name
       nameString into an IP address. DNSGetAddressFromName fills in the
       resultIPAddress slot in a DNS results frame, as described in the section
       “The Domain Name Service Callback Function Format” beginning on
       page 1-55, and calls your callback function with the result code and that
       frame as parameters. The following is an example of a results frame for the
       DNSGetAddressFromName function:

       {
       type kDNSAddressType,
       targetDomainName "newton.apple.com.",
       resultIPAddress [155,227,54,3],
       }

       The result code is nil if the function succeeded; otherwise, the result code is
       one of the error codes described in the section “DNS Error Codes” beginning
       on page 1-32.
       If nameString ends with the period ('.') character, the string is assumed to
       be in conformance with RFC 1123. If nameString does not end with the period
       character, DNSGetAddressFromName attempts to complete the name as
       follows:
       ■   DNSGetAddressFromName first appends a period to a copy of
           nameString and attempts name resolution with that string.
       ■   If that request is not successful, DNSGetAddressFromName appends the
           local domain name and a period to a copy of nameString and attempts
           name resolution with that string.




1-68   Newton Internet Enabler Interface Reference
```

<!-- page 1-69 (pdf page 81) -->
```text
DNSGetMailAddressFromName                                                      1
DNSGetMailAddressFromName(nameString,clientContext,clientCallback)
Translates a domain name into the Internet address for a mail server that
serves that domain.
nameString            An Internet domain name string.
clientContext         The client context, as described in the section “The
                      Client Context Parameter” on page 1-49.
clientCallback        The client callback function, as described in the section
                      “The Domain Name Service Callback Function Format”
                      on page 1-55.
The DNSGetMailAddressFromName function returns the IP address of a
mail server that serves the domain specified by nameString.
DNSGetMailAddressFromName fills in the resultIPAddress slot in a
DNS results frame, as described in the section “The Domain Name Service
Callback Function Format” beginning on page 1-55, and calls your callback
function with the result code and that frame as parameters. The following is
an example of a results frame for the DNSGetMailAddressFromName
function:

{
type kDNSAddressType,
targetDomainName "mail.newton.apple.com.",
resultIPAddress [155,227,54,3],
}

The result code is nil if the function succeeded; otherwise, the result code is
one of the error codes described in the section “DNS Error Codes” beginning
on page 1-32.
If nameString ends with the period ('.') character, the string is assumed to
be in conformance with RFC 1123. If nameString does not end with the period
character, DNSGetAddressFromName attempts to complete the name as
follows:




Newton Internet Enabler Interface Reference                                  1-69
```

<!-- page 1-70 (pdf page 82) -->
```text
       ■   DNSGetMailAddressFromName first appends a period to a copy of
           nameString and attempts name resolution with that string.
       ■   If that request is not successful, DNSGetMailAddressFromName
           appends the local domain name and a period to a copy of nameString and
           attempts mail server resolution with that string.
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
       clientContext         The client context, as described in the section “The
                             Client Context Parameter” on page 1-49.
       clientCallback        The client callback function, as described in the section
                             “The Client Callback Parameter” on page 1-49.
       The DNSGetMailServerNameFromDomainName function returns the
       domain name for a mail server that serves the domain specified by
       nameString. DNSGetMailServerNameFromDomainName fills in the
       resultDomainName slot in a DNS results frame, as described in the section
       “The Domain Name Service Callback Function Format” beginning on
       page 1-55, and calls your callback function with the result code and that
       frame as parameters. The following is an example of a results frame for the
       DNSGetMailServerNameFromDomainName function:

       {
       type kDNSDomainNameType,
       targetDomainName "newton.apple.com.",



1-70   Newton Internet Enabler Interface Reference
```

<!-- page 1-71 (pdf page 83) -->
```text
resultDomainName "mail.newton.apple.com.",
}

The result code is nil if the function succeeded; otherwise, the result code is
one of the error codes described in the section “DNS Error Codes” beginning
on page 1-32.
If nameString ends with the period ('.') character, the string is assumed to
be in conformance with RFC 1123. If nameString does not end with the period
character, DNSGetMailServerNameFromDomainName attempts to
complete the name as follows:
■   DNSGetMailServerNameFromDomainName first appends a period to a
    copy of nameString and attempts name resolution with that string.
■   If that request is not successful,
    DNSGetMailServerNameFromDomainName appends the local domain
    name and a period to a copy of nameString and attempts name resolution
    with that string.
If there is more than one mail server for the domain specified by nameString,
the results array contains multiple resultDomainName frames, one for each
mail server. The frames are ordered in the results frame according to the
preference order of the mail exchange resource record. This is the order in
which a mail application should attempt to connect to the SMTP ports of
these servers.


DNSGetNameFromAddress                                                          1
DNSGetNameFromAddress(address, clientContext,clientCallback)
Translates an Internet address into its corresponding domain name.
address               An Internet IP address, specified as a NewtonScript
                      array of four integer values. For example:
                          [155, 227, 54, 3].
clientContext         The client context, as described in the section “The
                      Client Context Parameter” on page 1-49.




Newton Internet Enabler Interface Reference                                  1-71
```

<!-- page 1-72 (pdf page 84) -->
```text
       clientCallback        The client callback function, as described in the section
                             “The Client Callback Parameter” on page 1-49.
       The DNSGetAddressFromName function finds the domain name string for
       the IP address. DNSGetNameFromAddress fills in the resultDomainName
       slot in a DNS results frame, as described in the section “The Domain Name
       Service Callback Function Format” beginning on page 1-55, and calls your
       callback function with the result code and that frame as parameters. The
       following is an example of a results frame for the
       DNSGetAddressFromName function:

       {
       type kDNSDomainNameType,
       targetIPAddress [155,227,54,3],
       resultDomainName "newton.apple.com.",
       }

       The result code is nil if the function succeeded; otherwise, the result code is
       one of the error codes described in the section “DNS Error Codes” beginning
       on page 1-32.
       If there is more than one domain name for the address specified by address,
       the results array contains multiple results frames, each with a
       resultDomainName slots.


       Newton Internet Enabler Error Functions                                           1
       This section describes the functions you can use to work with errors
       generated by the Newton Internet Enabler.


       InetGetErrorString                                                                1
       String InetGetErrorString(errorNum)
       Retrieves the error message string for the specified errorNum.
       errorNum              An exception frame.




1-72   Newton Internet Enabler Interface Reference
```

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
