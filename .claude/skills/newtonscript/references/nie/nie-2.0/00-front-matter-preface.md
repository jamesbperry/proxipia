# Newton Internet Enabler 2.0 API guide — Front matter, contents, preface

Source: NIE2API.PDF (Apple Computer, Inc., 1997), PDF pages 1-12, printed pages - to xii. Text extracted with `pdftotext -layout`; Mac Roman ligature/quote glyphs that pdftotext mis-decoded (fi, fl, curly quotes) were mapped back to the intended characters; running page headers removed, nothing else changed.

<!-- page - (pdf page 1) -->
```text
        




Newton Internet Enabler
2.0




        

        © Apple Computer, Inc. 1997
```

<!-- page - (pdf page 2) -->
```text
                               applications only for licensed        charge to you provided you return the
 le Computer, Inc.             Newton platforms.                     item to be replaced with proof of
                                                                     purchase to APDA.
Apple Computer, Inc.           Apple Computer, Inc.
 ts reserved.                  1 Infinite Loop                        ALL IMPLIED WARRANTIES ON
  of this publication or the   Cupertino, CA 95014                   THIS MANUAL, INCLUDING
e described in it may be       408-996-1010                          IMPLIED WARRANTIES OF
 ced, stored in a retrieval                                          MERCHANTABILITY AND FITNESS
                               Apple, the Apple logo, AppleTalk,
 or transmitted, in any form                                         FOR A PARTICULAR PURPOSE, ARE
                               eMate, Espy, LaserWriter, the light
  y means, mechanical,                                               LIMITED IN DURATION TO NINETY
                               bulb logo, Macintosh, MessagePad,
 ic, photocopying,                                                   (90) DAYS FROM THE DATE OF THE
                               Newton, Newton Connection Kit,
ng, or otherwise, without                                            ORIGINAL RETAIL PURCHASE OF
                               and New York are trademarks of
ritten permission of Apple                                           THIS PRODUCT.
                               Apple Computer, Inc., registered in
ter, Inc., except in the       the United States and other           Even though Apple has reviewed this
 use of the software or to     countries.                            manual, APPLE MAKES NO
 backup copy of the                                                  WARRANTY OR REPRESENTATION,
                               Geneva, NewtonScript, Newton
e. The same proprietary                                              EITHER EXPRESS OR IMPLIED,
                               Toolkit, and QuickDraw are
 yright notices must be                                              WITH RESPECT TO THIS MANUAL,
                               trademarks of Apple Computer, Inc.
  o any permitted copies as                                          ITS QUALITY, ACCURACY,
fixed to the original. This     Acrobat, Adobe Illustrator, and
                                                                     MERCHANTABILITY, OR FITNESS
on does not allow copies to    PostScript are trademarks of Adobe
                                                                     FOR A PARTICULAR PURPOSE. AS A
e for others, whether or not   Systems Incorporated, which may
                                                                     RESULT, THIS MANUAL IS SOLD
                               b     i t di       t i
```

<!-- page ii (pdf page 3) -->
```text
            Contents



Chapter 1   Newton Internet Enabler                  1-1
            New to NIE 2.0      1-2
              New Functions        1-2
              Multicast Capability       1-3
              New Expedited Data Option          1-4
              New Setup Soup Format          1-4
            About Newton Internet Enabler         1-4
              The Inet Tool Layer       1-7
              The Link Controller       1-7
              The Domain Name Service Interface           1-9
            Using Newton Internet Enabler         1-10
              Using Endpoints With Newton Internet Enabler Links             1-11
                Using Multiple Endpoints With a Link           1-12
              Newton Internet Enabler and Callback Functions           1-12
              Using the Newton Internet Enabler Link Controller          1-14
                Grabbing a Link        1-15
                Retrieving and Displaying Link Status Information           1-17
                Configuring Newton Internet Enabler for Your Endpoint              1-19
                Binding Your Endpoint with Newton Internet Enabler             1-19
                Connecting Your Endpoint with Newton Internet Enabler              1-20
                Packet Sizes      1-21
                Sending Data       1-21
                  Sending Data With a UDP Connection 1-22
                  Sending Data With a TCP Connection 1-23
                Receiving Data       1-24
                  Receiving Data With UDP 1-24
                  Receiving Data With TCP 1-26
                Disconnecting Your Endpoint          1-27
                Releasing Your Link        1-27
                Power Management and Internet Links             1-28
                Registering Your Application for Status Change Notification            1-29
                Multicasting      1-31
              Using the Domain Name Service Interface           1-32
              Using the Newton Internet Enabler Options           1-33
              Determining if NIE Is Ready for Use         1-35
            Newton Internet Enabler Interface Reference          1-36
              Constants      1-36
                Status Code Constants        1-36



                                                                                             ii
```

<!-- page iii (pdf page 4) -->
```text
        Transport Service Type Constants         1-37
        Domain Name Server Result Type            1-37
        Link Controller Error Codes        1-38
        DNS Error Codes       1-39
        Newton Internet Enabler PPP Errors           1-40
        Newton Internet Enabler Lower-Level Tool Errors       1-41
          Inet Tool Errors 1-41
          Application-related Errors 1-43
          UDP Errors 1-46
          Inet Tool-Specific Errors 1-47
          PPP Internal Errors 1-47
          Multicast Group Errors 1-50
          DHCP Errors 1-50
      Newton Internet Enabler Events         1-51
        Handing TCP Disconnect Events           1-52
      Newton Internet Enabler Function Parameter Information       1-52
        The Address Array Parameter          1-52
        The Address String Parameter         1-52
        The Link Identifier Parameter         1-52
        The Client Context Parameter         1-53
        The Client Callback Parameter         1-53
        The Link Controller Callback Function Format       1-54
          The Link Controller Status Frame 1-54
        The Link Entry Information Frame           1-55
        Login Script Frames       1-64
        The Domain Name Service Callback Function Format         1-65
          The DNS Results Frame 1-66
      Link Controller Functions and Methods           1-67
        InetAddNewLinkEntry           1-67
        InetAddNewLinkEntryInternal            1-68
        InetBuildStatusFrame        1-68
        InetCancelCurrentRequest         1-69
        InetCancelLink      1-69
        InetDisconnectLink       1-70
        InetDisplayStatus      1-70
        InetGetAllLinksStatus       1-72
        InetGetDefaultLinkID        1-73
        InetGetIPAddress       1-73
        InetGetLinkEntry       1-73
        InetGetLinkStatus      1-74
        InetGrabLinkVerbose        1-74
        InetGrabLink      1-75
        InetIPAddressToString        1-76
        InetIPStringToAddress        1-76
        InetIsSameIPAddress        1-76
        InetIsSameIPAddressStr         1-77
        InetIsValidIPAddress       1-77



iii
```

<!-- page iv (pdf page 5) -->
```text
    InetIsValidIPAddressStr         1-78
    InetIsZeroIPAddress         1-78
    InetOpenConnectionSlip           1-78
    InetReleaseLinkVerbose          1-79
    InetReleaseLink       1-80
    InetSetDefaultLinkID         1-82
    RegInetLinkStatusChange            1-82
    UnRegInetLinkStatusChange              1-83
  Domain Name Service Functions and Methods                 1-83
    DNSCancelRequests           1-83
    DNSGetAddressFromName                1-84
    DNSGetMailAddressFromName                 1-85
    DNSGetMailServerNameFromDomainName                      1-86
    DNSGetNameFromAddress                1-87
  Newton Internet Debugging Functions              1-88
    InetObjectToString       1-88
  Newton Internet Enabler Error Functions            1-89
    InetGetErrorString       1-89
    InetGetExceptionError          1-89
  Newton Internet Enabler Options            1-90
    Inet Tool Expedited Next Byte Transfer ('iexn') Option           1-90
    Inet Tool Expedited Data Transfer ('iexp') Option           1-90
    Inet Tool Physical Link Identifier ('ilid') Option         1-91
    Inet Tool Local Port ('ilpt') Option        1-92
    Inet Profile ('iprf') Option       1-94
    Inet Tool TCP Remote Socket ('itrs') Option           1-95
    Inet Tool Transport Service Type ('itsv') Option          1-96
    Inet Tool UDP Destination Socket ('iuds') Option            1-97
    Inet Tool UDP Source Socket ('iuss') Option           1-98
    Inet Tool UDP Multicast ('iumc') Option           1-99
    Inet Tool UDP Broadcast ('iubc') Option           1-101
Summary of Newton Internet Enabler             1-102
  Link Controller Errors       1-102
  DNS Errors       1-103
  Newton Internet Enabler PPP Errors            1-103
  Newton Internet Enabler Lower-Level Tool Errors              1-103
  Link Controller Functions and Methods             1-105
  DNS Functions and Methods             1-106
  Debugging Functions and Methods              1-107
  Error-handling Functions and Methods             1-107
  The Internet Setup Soup         1-107




                                                                            iv
```

<!-- page v (pdf page 6) -->
```text
v
```

<!-- page vii (pdf page 7) -->
```text
                About This Document

                This document describes how to use the Newton Internet Enabler,
                a collection of built-in software that allows Newton devices to
                interface with the Internet.



Related Books
                This book is one in a set of books available for Newton
                programmers. You’ll also need to refer to these other books
                in the set:
                ■   Newton Programmer’s Guide. This book is the definitive guide to
                    Newton programming, providing conceptual information and
                    instructions for using the Newton application programming
                    interfaces.
                ■   Newton Programmer’s Reference. This online book is the
                    comprehensive reference to the Newton programming
                    interface. It documents all routines, prototypes, data structures,
                    constants, and error codes defined by the Newton system for
                    use by NewtonScript developers.
                ■   Newton Toolkit User’s Guide. This book comes with the Newton
                    Toolkit development environment. It introduces the Newton
                    development environment and shows how to develop
                    applications using Newton Toolkit. You should read this book
                    first if you are a new Newton application developer.
                ■   The NewtonScript Programming Language. This book comes with
                    the Newton Toolkit development environment. It describes the
                    NewtonScript programming language.
                ■   Newton Book Maker User’s Guide. This book comes with the
                    Newton Toolkit development environment. It describes how to


                                                                                    vii
```

<!-- page viii (pdf page 8) -->
```text
                  use Newton Book Maker and Newton Toolkit to make Newton
                  digital books and to add online help to Newton applications.
              ■   Newton 2.0 User Interface Guidelines. This book contains
                  guidelines to help you design Newton applications that
                  optimize the interaction between people and Newton devices.



Sample Code
              There is sample code that deals specifically with the Newton
              Internet Enabler.
              The Newton Toolkit development environment, from Apple
              Computer, includes many sample code projects. You can examine
              these samples, learn from them, and experiment with them. These
              sample code projects illustrate most of the topics covered in this
              book. They are an invaluable resource for understanding the
              topics discussed in this book and for making your journey into the
              world of Newton programming an easier one.
              The Newton Developer Technical Support team continually
              revises the existing samples and creates new sample code. The
              latest sample code is included each quarter on the Newton
              Developer CD, which is distributed to all Newton Developer
              Program members and to subscribers of the Newton monthly
              mailing. Sample code is updated on the Newton Development
              side on the World Wide Web (http://devworld.apple.com/
              dev/newtondev.shtml) shortly after it is released on the
              Newton Developer CD. For information about how to contact
              Apple Computer regarding the Newton Developer Program, see
              the section “Developer Products and Support,” on page xi.
              The code samples in this book show methods of using various
              routines and illustrate techniques for accomplishing particular
              tasks. All code samples have been compiled and, in most cases,




viii
```

<!-- page ix (pdf page 9) -->
```text
              tested. However, Apple Computer does not intend that you use
              these code samples in your application.
              To make the code samples in this book more readable, only
              limited error handling is shown. You need to develop your own
              techniques for detecting and handling errors.



Conventions Used in This Book
              This book uses the following conventions to present various kinds
              of information.


              Special Fonts
              This book uses the following special fonts:
              ■   Boldface. Key terms and concepts appear in boldface on first
                  use.
              ■   Courier typeface. Code listings, code snippets, and special
                  identifiers in the text such as predefined system frame names,
                  slot names, function names, method names, symbols, and
                  constants are shown in the Courier typeface to distinguish
                  them from regular body text. If you are programming, items
                  that appear in Courier should be typed exactly as shown.
              ■   Italic typeface. Italic typeface is used in code to indicate replace-
                  able items, such as the names of function parameters, which
                  you must replace with your own names. The names of other
                  books are also shown in italic type, and rarely, this style is used
                  for emphasis.


              Tap Versus Click
              Throughout the Newton software system and in this book, the
              word “click” sometimes appears as part of the name of a method
              or variable, as in ViewClickScript or ButtonClickScript.
              This may lead you to believe that the text refers to mouse clicks. It


                                                                                      ix
```

<!-- page x (pdf page 10) -->
```text
    does not. Wherever you see the word “click” used this way, it
    refers to a tap of the pen on the Newton screen (which is some-
    what similar to the click of a mouse on a desktop computer).


    Frame Code
    If you are using the Newton Toolkit (NTK) development environ-
    ment in conjunction with this book, you may notice that this book
    displays the code for a frame (such as a view) differently than
    NTK does.
    In NTK, you can see the code for only a single frame slot at a time.
    In this book, the code for a frame is presented all at once, so you
    can see all of the slots in the frame, like this:

    {   viewClass: clView,
        viewBounds: RelBounds( 20, 50, 94, 142 ),
        viewFlags: vNoFlags,
        viewFormat: vfFillWhite+vfFrameBlack+vfPen(1),
        viewJustify: vjCenterH,

        ViewSetupDoneScript: func()
           :UpdateDisplay(),

        UpdateDisplay: func()
           SetValue(display, 'text, value);
        };

    If while working in NTK, you want to create a frame that you see
    in the book, follow these steps:
    1. On the NTK template palette, find the view class or proto
       shown in the book. Draw out a view using that template. If the
       frame shown in the book contains a _proto slot, use the
       corresponding proto from the NTK template palette. If the
       frame shown in the book contains a viewClass slot instead of




x
```

<!-- page xi (pdf page 11) -->
```text
                a _proto slot, use the corresponding view class from the NTK
                template palette.
              2. Edit the viewBounds slot to match the values shown in
                 the book.
              3. Add each of the other slots you see listed in the frame, setting
                 their values to the values shown in the book. Slots that have
                 values are attribute slots, and those that contain functions are
                 method slots.



Developer Products and Support
              The Apple Developer Catalog (ADC) is Apple Computer’s
              worldwide source for hundreds of development tools, technical
              resources, training products, and information for anyone
              interested in developing applications on Apple computer
              platforms. Customers receive the Apple Developer Catalog featuring
              all current versions of Apple development tools and the most
              popular third-party development tools. ADC offers convenient
              payment and shipping options, including site licensing.
              To order product or to request a complimentary copy of the Apple
              Developer Catalog contact
              Apple Developer Catalog
              Apple Computer, Inc.
              P.O. Box 319
              Buffalo, NY 14207-0319
              Telephone              1-800-282-2732 (United States)
                                     1-800-637-0029 (Canada)
                                     716-871-6555 (International)
              Fax                    716-871-6511
              AppleLink              ORDER.ADC
              Internet               order.adc@applelink.apple.com
              World Wide Web         http://www.devcatalog.apple.com



                                                                                    xi
```

<!-- page xii (pdf page 12) -->
```text
             If you provide commercial products and services, call
             408-974-4897 for information on the developer support programs
             available from Apple.
             For Newton-specific information, see the Newton developer
             World Wide Web page at:
             http://devworld.apple.com/dev/newtondev.shtml



Undocumented System Software Objects
             When browsing in the NTK Inspector window, you may see
             functions, methods, and data objects that are not documented in
             this book. Undocumented functions, methods, and data objects
             are not supported, nor are they guaranteed to work in future
             Newton devices. Using them may produce undesirable effects on
             current and future Newton devices.




xii
```
