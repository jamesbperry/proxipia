# Newton Internet Enabler 2.0 API guide — New to NIE 2.0; About Newton Internet Enabler (Inet tool layer, Link Controller, DNS interface)

Source: NIE2API.PDF (Apple Computer, Inc., 1997), PDF pages 13-21, printed pages 1-1 to 1-9. Text extracted with `pdftotext -layout`; Mac Roman ligature/quote glyphs that pdftotext mis-decoded (fi, fl, curly quotes) were mapped back to the intended characters; running page headers removed, nothing else changed.

<!-- page 1-1 (pdf page 13) -->
```text
Figure 1-0
Table 1-0    Newton Internet Enabler                                                      1




             This chapter describes the NewtonScript interface to Newton Internet
             Enabler (NIE), a collection of built-in software that allows Newtons to
             interface with the Internet. This chapter describes:
             ■   how the components of Newton Internet Enabler work together
             ■   how to use Newton Internet Enabler in your NewtonScript applications
             ■   the constants, protos, functions, and methods that you use with Newton
                 Internet Enabler
             ■   the options that you use to control and configure Newton Internet Enabler
             For information about the user interface to Newton Internet Enabler, see the
             User’s Guide to Newton Internet Enabler.
             To use Newton Internet Enabler, you must understand how to use endpoints
             to perform communications operations on the Newton. To learn about
             endpoints, see the chapter “Endpoint Interface” in Newton Programmer’s
             Guide.




                                                                                          1-1
```

<!-- page 1-2 (pdf page 14) -->
```text
New to NIE 2.0                                                                             1
        This section describes the changes and new features available in version 2.0
        of Newton Internet Enabler.


        New Functions                                                                      1
        Version 2.0 of NIE adds several new functions, which are summarized in
        Table 1-1 and described in detail later in this document.


        Table 1-1        Table 1-1 New functions in the NIE 2.0 API

        Function                            Description
        InetBuildStatusFrame                Builds a status frame for use with the
                                            InetDisplayStatus function. See page 1-68.

        InetGetIPAddress                    Returns an IP address as an array of 4 integer
                                            values. See page 1-73.
        InetGrabLinkVerbose                 A version of InetGrabLink that displays a
                                            progress bar while grabbing the link. See
                                            page 1-74.
        InetReleaseLinkVerbose              A version of InetReleaseLink that displays a
                                            progress bar while releasing the link. See
                                            page 1-79.
        RegInetLinkStatusChange             Registers an application for link status
                                            change notification. See page 1-82.
        UnRegInetLinkStatusChange           Unregisters an application for link status
                                            change notification. See page 1-83.
        InetIPAddressToString               Converts a 4-element IP address array into a
                                            4-octet IP address string (of format “a.b.c.d”).
                                            See page 1-76.




1-2     New to NIE 2.0
```

<!-- page 1-3 (pdf page 15) -->
```text
Table 1-1        Table 1-1 New functions in the NIE 2.0 API (continued)

Function                            Description
InetIPStringToAddress               Converts a 4-octet IP address string into a
                                    4-element IP address array. See page 1-76.
InetIsSameIPAddress                 Verifies that two 4-element array addresses
                                    are identical and valid. See page 1-76.
InetIsSameIPAddressStr              Verifies that the two by 4-octet address
                                    strings represent the same address and that
                                    the address is valid. See page 1-77.
InetIsValidIPAddress                Verfies that a 4-element address array
                                    represents a valid IP address. See page 1-77.
InetIsValidIPAddressStr             Verifies that a 4-octet address string
                                    represents a valid IP address. See page 1-78.
InetIsZeroIPAddress                 Returns true if the specified address is [0, 0,
                                    0, 0]. See page 1-78.
InetObjectToString                  A debugging function that converts an object
                                    into a string representation for display
                                    purposes. See page 1-88.


Multicast Capability                                                                 1
NIE 2.0 supports the sending and receiving of multicast datagrams, which
means that you can broadcast a packet to a group or addresses, and you can
receive packets that are sent to a group to which you have registered. For
more information about multicasting with Newton Internet Enabler, see
"Multicasting".
NIE 2.0 supports multicast capability as described in RFC 1112, “Host
Extensions for IP Multicasting.” NIE 2.0 supports multicasting using UDP
endpoints.
A new option, the multicast group option, allows you to join or leave
multicast groups. This option is described on page 1-99. To receive broadcast
and/or multicast datagrams, you must also use the UDP broadcast option,
which is described on page 1-101.



New to NIE 2.0                                                                    1-3
```

<!-- page 1-4 (pdf page 16) -->
```text
        New Expedited Data Option                                                         1
        NIE 2.0 adds an expedited next byte transfer option, which allows you to
        expedite the next byte in the output stream. Previous versions required that
        you supply the expedited data byte within the option and send expedited
        data along with normal data. For more information, see "Inet Tool Expedited
        Next Byte Transfer ('iexn') Option".


        New Setup Soup Format                                                             1
        NIE 2.0 features a new Internet Setup application soup format, named
        “Internet Setup.” For details on the format of this soup, see "The Link Entry
        Information Frame".



About Newton Internet Enabler                                                             1
        With Newton Internet Enabler, you can establish a link to the Internet to
        allow your applications to communicate over the net. Newton Internet
        Enabler supports one link to the Internet at any time; however, several
        Newton applications can use that link to perform communications.
        Newton Internet Enabler consists of an application named Internet Setup,
        with which users can configure their Internet access, and a NewtonScript
        application programming interface (API), with which you can send and
        receive data, determine status, and modify your configuration parameters.
        Underneath the NewtonScript API is the Inet tool, which is a built-in
        Newton communications tool that is used by the other Newton Internet
        Enabler components to provide the standard Newton communications
        operations.
        The Newton Internet Enabler interface components are:
        ■   The Inet communications tool, which provides the capability to establish
            and use links to the Internet via the TCP/IP family of protocols. This tool
            implements a streams interface with a communications stack, providing
            the capability to use various transport-level and link-level protocols. You




1-4     About Newton Internet Enabler
```

<!-- page 1-5 (pdf page 17) -->
```text
    can use standard Newton communications endpoint methods and options
    to control the operations provided by the Inet tool.
■   The Link Controller, which uses the Inet tool and maintains net links at a
    higher level, providing a convenient NewtonScript interface for
    applications. You use the link controller by calling the global functions
    that it provides.
■   The Domain Name Service interface, which provides functions for
    converting between Internet host names and their corresponding IP
    addresses. You use the domain name service by calling the global
    functions that it provides.
Figure 1-1 shows the relationship of the Newton Internet Enabler
components.




About Newton Internet Enabler                                                1-5
```

<!-- page 1-6 (pdf page 18) -->
```text
      Figure 1-1          The Newton Internet Enabler layers and components




1-6   About Newton Internet Enabler
```

<!-- page 1-7 (pdf page 19) -->
```text
The Inet Tool Layer                                                             1
The Inet communications tool provides a configurable stack of protocols at
and below the TCP/IP level. The Inet tool is a standard Newton
communications tool, which means that it provides all of the endpoint
services that are provided by other built-in communications tools, including
the built-in modem tool and the built-in serial tool.
Like the other communications tools, you can control the configuration of the
Inet tool with communications options. The options that you use with the
Inet tool all use the 'inet' service identifier and are described in this chapter.
For more information on how to use the Newton endpoint interface, Newton
communications options, and the other built-in communications tools, see
Newton Programmer’s Guide.
The Inet tool supports physical links using the built-in serial tool or the
built-in modem tool. You are currently limited to the use of one physical link
at any point in time.
The Inet tool can run various link-level protocols that are provided with the
Newton system software. These currently include PPP, SLIP, ELAP, and
MacIP.
The Inet tool can establish links using various low-level communications
services. Each communications service is provided by a Newton
communications tool such as the built-in modem tool.


The Link Controller                                                             1
You can use the Link Controller to create and manage a link between the
Newton and the Internet. The Link Controller can manage a single link for
multiple applications simultaneously. This means that one application
establishes the link and other applications use the same link.
The Link Controller uses and provides a higher-level interface to the link
control functions and options supported by the Inet tool. The Link Controller
functions are global functions built into the Newton operating system. The
use of the link controller functions is explained in the section “Using the
Newton Internet Enabler Link Controller” beginning on page 1-14.




About Newton Internet Enabler                                                 1-7
```

<!-- page 1-8 (pdf page 20) -->
```text
      The first grab of a link can be expensive in terms of time: typically, the Inet
      tool software dials the Newton modem and negotiates the connection. The
      Inet tool then performs whatever login and initialization procedures are
      required to establish an Internet session, which the user has configured with
      the Internet Setup application. All of this can take a substantial amount of
      time.
      Since it can take so much time to grab a new link, Newton Internet Enabler
      makes it easy for another application to grab a link that has already been
      established. Whenever an application grabs a link, the link controller
      increments its count of users of that link. The physical link is dropped only
      after all users have released the link (when the count becomes 0).

      Note
      Dropping of the physical link is also dependent on the “stay
      connected” preferences set by the user with the Internet
      Setup application. ◆
      The following is an example of a typical flow of operations that occur during
      an Internet session:
      1. An application (“Application_1”) calls InetOpenConnectionSlip to allow
         the user to customize the link settings and then issues a call to the
         InetGrabLinkVerbose function. The link controller dials the modem and
         begins an Internet session with an Internet provider. Newton Internet
         Enabler displays a progress bar while the connection is being negotiated.
      2. Application_1 instantiates and binds one or more endpoints to use over
         that link. Each endpoint can use either the TCP or UDP transport services.
         And you bind each endpoint either to initiate an outgoing connection
         (connect) or to listen for an incoming connection (listen).
      3. Application_1 uses its endpoint(s) to perform communications operations.
      4. Another application (“Application_2”) calls InetOpenConnectionSlip to
         allow the user to customize the link settings and then issues a call to the
         InetGrabLinkVerbose function to use the same service provider as
         Application_1. The Inet tool returns the same link that it established in
         step 1.
      5. Application_2 creates and uses endpoint(s) to perform communications
         operations.



1-8   About Newton Internet Enabler
```

<!-- page 1-9 (pdf page 21) -->
```text
6. Application_2 finishes its use of the link and calls the InetGrabLinkVerbose
   function. The link controller decrements its count of users of the link.
   Newton Internet Enabler displays a progress bar while the link release is
   being negotiated.
7. Application_3 grabs the link, creates endpoints to use over the link, and
   releases the link.
8. Application_1 finishes its use of the link and calls the
   InetReleaseLinkVerbose function. The link controller decrements its count
   of link users. The count becomes 0, so the link is dropped: the Internet
   session ends, the modem is hung up, and any resources used for the link
   are released.

Note
Only one Internet session can be active at any time. This
means that if an application requests a link to a different
Internet service provider when a session is in progress, the
InetGrabLinkVerbose (or InetGrabLink) call will fail and
generate an error. ◆


The Domain Name Service Interface                                                1
The domain name service interface builds on top of the Inet tool to provide
Newton applications with the ability to translate Internet domain names into
IP addresses and vice-versa. The domain name service (DNS) functions are
also global functions in the Newton operating system. You can use these
functions to:
■   translate a domain name into its corresponding Internet address
■   translate a a domain name into the Internet address for a mail server that
    serves that domain
■   translate a domain name into the domain name for a mail server that
    serves that domain
■   translate an Internet address into its corresponding domain name




About Newton Internet Enabler                                                  1-9
```
