# Newton Internet Enabler 1.1 API guide — About Newton Internet Enabler (Inet tool layer, Link Controller, DNS interface)

Source: nie11api.pdf (Apple Computer, Inc., 1996), PDF pages 13-18, printed pages 1-1 to 1-6. Text extracted with `pdftotext -layout`; running page headers removed, nothing else changed.

<!-- page 1-1 (pdf page 13) -->
```text
Figure 1-0
Table 1-0    Newton Internet Enabler                                                       1




             This chapter describes the NewtonScript interface to Newton Internet
             Enabler, a collection of built-in software that allows Newtons to interface
             with the Internet. This chapter describes:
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
About Newton Internet Enabler                                                            1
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
            can use standard Newton communications endpoint methods and options
            to control the operations provided by the Inet tool.
        ■   The Link Controller, which uses the Inet tool and maintains net links at a
            higher level, providing a convenient NewtonScript interface for
            applications. You use the link controller by calling the global functions
            that it provides.
        ■   The Domain Name Service interface, which provides functions for
            converting between Internet host names and their corresponding IP
            Numbers. You use the domain name service by calling the global
            functions that it provides.
        Figure 1-1 shows the relationship of the Newton Internet Enabler
        components.



1-2     About Newton Internet Enabler
```

<!-- page 1-3 (pdf page 15) -->
```text
Figure 1-1           The Newton Internet Enabler layers and components



                                              NewtonScript
                                            client applications
         Link setup
         information



                              Link                                host names,
                              Controller                          IP numbers
                              requests
configuration info



                     Link Controller                      Domain
                                                          Name
                                                          Server


                                                                                endpoint
                                                                                communications
                                                                                scripting calls
        Inet tool
        function calls                      Inet tool option requests



                 Inet tool ('inet')

                         Newton Internet Enabler communications stack

                           TCP                           UDP               transport protocols
                                          IP
                           PPP                           SLIP              link-level protocols
                                    serial stub driver

                                               physical link requests
                                               (communications tool requests,
                                               e.g. connect, get, put, etc.)


                          Lower-level Newton comm tool
                           (e.g. the built-in modem tool)


                         data out                     data in




About Newton Internet Enabler                                                                     1-3
```

<!-- page 1-4 (pdf page 16) -->
```text
      The Inet Tool Layer                                                             1
      The Inet communications tool provides a configurable stack of protocols at
      and below the TCP/IP level. The Inet tool is a standard Newton
      communications tool, which means that it provides all of the endpoint
      services that are provided by other built-in communications tools, including
      the built-in modem tool and the built-in serial tool.
      Like the other communications tools, you can control the configuration of the
      Inet tool with communications options. The options that you use with the
      Inet tool all use the 'inet' service identifier and are described in this
      chapter.
      For more information on how to use the Newton endpoint interface, Newton
      communications options, and the other built-in communications tools, see
      Newton Programmer’s Guide.
      The Inet tool supports physical links using the built-in serial tool or the
      built-in modem tool. You are currently limited to the use of one physical link
      at any point in time.
      The Inet tool can run various link-level protocols that are provided with the
      Newton system software. These currently include PPP and SLIP.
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




1-4   About Newton Internet Enabler
```

<!-- page 1-5 (pdf page 17) -->
```text
use of the link controller functions is explained in the section “Using the
Newton Internet Enabler Link Controller” beginning on page 1-11.
The first grab of a link can be expensive in terms of time: typically, the Inet
tool software dials the Newton modem and negotiates the connection to
establish an Internet session. The Inet tool then performs whatever login and
initialization procedures are required, which the user has configured with
the Internet Setup application. All of this can take a substantial amount of
time.
Since it can take so much time to grab a new link, Newton Internet Enabler
makes it easy for another application to grab a link that has already been
established. Whenever an application grabs a link, the link controller
increments its count of users of that link. The physical link is dropped only
after all users have released the link (when the count becomes 0).

Note
Dropping of the physical link is also dependent on the
hang-up time preferences set by the user with the Internet
Setup application. ◆
The following is an example of a typical flow of operations that occur during
an Internet session:
1. An application (“Application_1”) calls InetOpenConnectionSlip to
   allow the user to customize the link settings and then issues a call to the
   InetGrabLink function. The link controller dials the modem and begins
   an Internet session with an Internet provider.
2. Application_1 instantiates and binds one or more endpoints to use over
   that link. Each endpoint can use either the TCP or UDP transport services.
   And you bind each endpoint either to initiate an outgoing connection
   (connect) or to listen for an incoming connection (listen).
3. Application_1 uses its endpoint(s) to perform communications operations.
4. Another application (“Application_2”) calls InetOpenConnectionSlip
   to allow the user to customize the link settings and then issues a call to the
   InetGrabLink function to use the same service provider as
   Application_1. The Inet tool returns the same link that it established in
   step 1.


About Newton Internet Enabler                                                   1-5
```

<!-- page 1-6 (pdf page 18) -->
```text
      5. Application_2 creates and uses endpoint(s) to perform communications
         operations.
      6. Application_2 finishes its use of the link and calls the InetReleaseLink
         function. The link controller decrements its count of users of the link.
      7. Application_3 grabs the link, creates endpoints to use over the link, and
         releases the link.
      8. Application_1 finishes its use of the link and calls the InetReleaseLink
         function. The link controller decrements its count of link users. The count
         becomes 0, so the link is dropped: the Internet session ends, the modem is
         hung up, and any resources used for the link are released.

      Note
      Only one Internet session can be active at any time. This
      means that if an application requests a link to a different
      Internet service provider when a session is in progress, the
      InetGrabLink call will fail and generate an error. ◆


      The Domain Name Service Interface                                                1
      The domain name service interface builds on top of the Inet tool to provide
      Newton applications with the ability to translate Internet domain names into
      IP numbers and vice-versa. The domain name service (DNS) functions are
      also global functions in the Newton operating system. You can use these
      functions to:
      ■   translate a domain name into its corresponding Internet address
      ■   translate a a domain name into the Internet address for a mail server that
          serves that domain
      ■   translate a domain name into the domain name for a mail server that
          serves that domain
      ■   translate an Internet address into its corresponding domain name




1-6   About Newton Internet Enabler
```
