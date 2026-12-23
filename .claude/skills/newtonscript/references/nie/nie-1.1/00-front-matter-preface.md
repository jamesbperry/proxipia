# Newton Internet Enabler 1.1 API guide — Front matter, contents, preface

Source: nie11api.pdf (Apple Computer, Inc., 1996), PDF pages 1-12, printed pages - to xii. Text extracted with `pdftotext -layout`; running page headers removed, nothing else changed.

<!-- page - (pdf page 1) -->
```text
        ð




        NewtonApplication
        Development




Newton Internet Enabler




        ð
        Version 1.1
        © Apple Computer, Inc. 1996
```

<!-- page - (pdf page 2) -->
```text
 Apple Computer, Inc.                 applications only for Newton              (90) DAYS FROM THE DATE OF THE
© 1996, Apple Computer, Inc.           devices.                                  ORIGINAL RETAIL PURCHASE OF
All rights reserved.                                                             THIS PRODUCT.
                                       Apple Computer, Inc.
No part of this publication or the     1 Infinite Loop                           Even though Apple has reviewed this
software described in it may be        Cupertino, CA 95014                       manual, APPLE MAKES NO
reproduced, stored in a retrieval      408-996-1010                              WARRANTY OR REPRESENTATION,
system, or transmitted, in any form                                              EITHER EXPRESS OR IMPLIED,
                                       Apple, the Apple logo, APDA,
or by any means, mechanical,                                                     WITH RESPECT TO THIS MANUAL,
                                       AppleLink, LaserWriter,
electronic, photocopying,                                                        ITS QUALITY, ACCURACY,
                                       Macintosh, Mac, MPW,
recording, or otherwise, without                                                 MERCHANTABILITY, OR FITNESS
                                       MessagePad, and Newton are
prior written permission of Apple                                                FOR A PARTICULAR PURPOSE. AS A
                                       trademarks of Apple Computer,
Computer, Inc., except in the                                                    RESULT, THIS MANUAL IS SOLD
                                       Inc., registered in the United States
normal use of the software or to                                                 “AS IS,” AND YOU, THE
                                       and other countries.
make a backup copy of the                                                        PURCHASER, ARE ASSUMING THE
software. The same proprietary         Adobe Illustrator and PostScript          ENTIRE RISK AS TO ITS QUALITY
and copyright notices must be          are trademarks of Adobe Systems           AND ACCURACY.
affixed to any permitted copies as     Incorporated, which may be
                                       registered in certain jurisdictions.      IN NO EVENT WILL APPLE BE
were affixed to the original. This                                               LIABLE FOR DIRECT, INDIRECT,
exception does not allow copies to     FrameMaker is a registered
                                                                                 SPECIAL, INCIDENTAL, OR
be made for others, whether or not     trademark of Frame Technology
                                                                                 CONSEQUENTIAL DAMAGES
sold, but all of the material          Corporation.
                                                                                 RESULTING FROM ANY DEFECT OR
purchased (with all backup copies)     Helvetica and Palatino are                INACCURACY IN THIS MANUAL,
may be sold, given, or loaned to       registered trademarks of Linotype         even if advised of the possibility of
another person. Under the law,         Company.                                  such damages.
copying includes translating into      ITC Zapf Dingbats is a registered
another language or format. You                                                  THE WARRANTY AND REMEDIES
                                       trademark of International
may use the software on any                                                      SET FORTH ABOVE ARE EXCLUSIVE
                                       Typeface Corporation.
computer owned by you, but extra                                                 AND IN LIEU OF ALL OTHERS,
                                       Varityper is a registered trademark       ORAL OR WRITTEN, EXPRESS OR
copies cannot be made for this
                                       of Varityper, Inc.                        IMPLIED. No Apple dealer, agent, or
purpose.
                                       Windows is a trademark of                 employee is authorized to make any
Printed in the United States of
                                       Microsoft, Inc.                           modification, extension, or addition to
America.
                                                                                 this warranty.
The Apple logo is a registered         Simultaneously published in the
trademark of Apple Computer, Inc.      United States and Canada.                 Some states do not allow the exclusion
Use of the “keyboard” Apple logo                                                 or limitation of implied warranties or
                                       LIMITED WARRANTY ON MEDIA
(Option-Shift-K) for commercial                                                  liability for incidental or consequential
                                       AND REPLACEMENT
purposes without the prior written                                               damages, so the above limitation or
consent of Apple may constitute        If you discover physical defects in the   exclusion may not apply to you. This
trademark infringement and unfair      manual or in the media on which a         warranty gives you specific legal rights,
competition in violation of federal    software product is distributed, APDA     and you may also have other rights
and state laws.                        will replace the media or manual at no    which vary from state to state.
                                       charge to you provided you return the
No licenses, express or implied, are
                                       item to be replaced with proof of
granted with respect to any of the
                                       purchase to APDA.
technology described in this book.
Apple retains all intellectual         ALL IMPLIED WARRANTIES ON
property rights associated with the    THIS MANUAL, INCLUDING
technology described in this book.     IMPLIED WARRANTIES OF
This book is intended to assist        MERCHANTABILITY AND FITNESS
application developers to develop      FOR A PARTICULAR PURPOSE, ARE
                                       LIMITED IN DURATION TO NINETY
```

<!-- page iii (pdf page 3) -->
```text
Preface     About This Document                vii
            Related Books     vii
            Sample Code      viii
            Conventions Used in This Book  ix
              Special Fonts     ix
              Tap Versus Click     ix
              Frame Code       x
            Developer Products and Support   xi
            Undocumented System Software Objects           xii



Chapter 1   Newton Internet Enabler                  1-1
            About Newton Internet Enabler       1-2
              The Inet Tool Layer     1-4
              The Link Controller     1-4
              The Domain Name Service Interface         1-6
            Using Newton Internet Enabler       1-7
              Using Endpoints With Newton Internet Enabler Links           1-8
                Using Multiple Endpoints With a Link        1-9
              Newton Internet Enabler and Callback Functions         1-9
              Using the Newton Internet Enabler Link Controller        1-11
                Grabbing a Link      1-12
                Retrieving and Displaying Link Status Information         1-15
                Configuring Newton Internet Enabler for Your Endpoint           1-16
                Binding Your Endpoint with Newton Internet Enabler           1-17
                Connecting Your Endpoint with Newton Internet Enabler            1-18
                Sending Data      1-19
                  Sending Data With a UDP Connection 1-19
                  Sending Data With a TCP Connection 1-20
                Receiving Data      1-21
                  Receiving Data With UDP 1-22
                  Receiving Data With TCP 1-24
                Disconnecting Your Endpoint        1-25
                Releasing Your Link      1-26
                Power Management and Internet Links          1-27
              Using the Domain Name Service Interface        1-28
              Using the Newton Internet Enabler Options         1-29
            Newton Internet Enabler Interface Reference       1-31
              Constants      1-31
                Status Code Constants      1-31
                Transport Service Type Constants       1-31
                Link Controller Error Codes      1-32
                DNS Error Codes       1-32
                Newton Internet Enabler PPP Errors        1-35
                Newton Internet Enabler Lower-Level Tool Errors          1-35



                                                                                        iii
```

<!-- page iv (pdf page 4) -->
```text
         Inet Tool Errors 1-35
         Application-related Errors 1-38
         UDP Errors 1-41
         Inet Tool-Specific Errors 1-42
         PPP Internal Errors 1-43
     Newton Internet Enabler Events             1-46
       Handing TCP Disconnect Events                1-48
     Newton Internet Enabler Function Parameter Information                 1-48
       The Link Identifier Parameter            1-48
       The Client Context Parameter             1-49
       The Client Callback Parameter             1-49
       The Link Controller Callback Function Format                1-50
         The Link Controller Status Frame 1-50
       The Link Entry Information Frame               1-51
         Login Script Frames 1-54
       The Domain Name Service Callback Function Format                   1-55
         The DNS Results Frame 1-56
     Link Controller Functions and Methods               1-58
       InetAddNewLinkEntry               1-58
       InetAddNewLinkEntryInternal                1-58
       InetCancelCurrentRequest             1-59
       InetCancelLink          1-59
       InetDisconnectLink           1-60
       InetDisplayStatus          1-60
       InetGetAllLinksStatus           1-62
       InetGetDefaultLinkID            1-63
       InetGetLinkEntry           1-63
       InetGetLinkStatus          1-63
       InetGrabLink          1-64
       InetOpenConnectionSlip             1-64
       InetReleaseLink          1-65
       InetSetDefaultLinkID           1-66
     Domain Name Service Functions and Methods                   1-67
       DNSCancelRequests             1-67
       DNSGetAddressFromName                  1-67
       DNSGetMailAddressFromName                   1-69
       DNSGetMailServerNameFromDomainName                        1-70
       DNSGetNameFromAddress                  1-71
     Newton Internet Enabler Error Functions               1-72
       InetGetErrorString          1-72
       InetGetExceptionError            1-73
     Newton Internet Enabler Options              1-73
       Inet Tool Expedited Data Transfer ('iexp') Option             1-73
       Inet Tool Physical Link Identifier ('ilid') Option          1-74
       Inet Tool Local Port ('ilpt') Option          1-75
       Inet Profile ('iprf') Option        1-77
       Inet Tool TCP Remote Socket ('itrs') Option             1-78



iv
```

<!-- page v (pdf page 5) -->
```text
    Inet Tool Transport Service Type ('itsv') Option    1-79
    Inet Tool UDP Destination Socket ('iuds') Option       1-80
    Inet Tool UDP Source Socket ('iuss') Option      1-81
  Newton Internet Enabler Exceptions         1-83
Summary of Newton Internet Enabler         1-83
  Link Controller Errors     1-83
  DNS Errors      1-83
  Newton Internet Enabler PPP Errors         1-84
  Newton Internet Enabler Lower-Level Tool Errors         1-84
  Link Controller Functions and Methods         1-87
  DNS Functions and Methods        1-87
  Error-handling Functions and Methods          1-88
  Exceptions     1-88




                                                                  v
```

<!-- page vi (pdf page 6) -->
```text
vi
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
