Newton Internet Enabler 1.1
Bruce Thompson
Copyright 1996-1997 by Apple Computer, Inc. All Rights Reserved.

The Newton Internet Enabler 1.1 is an incremental update to NIE 1.0. The
principal new features are:

    * Support for PAP/CHAP authentication
    * Support for SecurID login
    * Bug fixes.


There are a few API changes, mostly related to improved error reporting and
authentication.

Several new errors have been defined, refer to "Newton Internet Enabler PPP
Errors" on page 1-34 of the "Newton Internet Enabler" manual for details.

The behavior when the remote side disconnects has been changed. NIE 1.0 would
send the kCommToolEventDisconnected event to the endpoint before all incoming
data has been received. Now, the endpoint will receive the event after all
incoming data has been received.

Login scripts have a new frame type: 'sendPrompt. This is used for SecureID to
allow a login script to prompt the user for data to be sent at login time.

A new link entry function "InetAddNewLinkEntryInternal" allows you to add a link
entry to the internal store regardless of the default store setting. See "Link
Controller Functions and Methods" for more information.


The Inet Errors and Inet Constants files shipped with NIE 1.0 have been updated
for use with NIE 1.1.  The following modifications have been made while
maintaining maximum backward compatibility:


Inet Constants
==============

The constant functions kNumToHostAddr, kHostAddrToNum, and kIsIPAddr have been
vastly improved:
    kNumToHostAddr -- string concatenation is more efficient
    kHostAddrToNum -- string parsing is more reliable
    kIsIPAddr -- tighter restrictions on what constitutes a valid IP string

kPortAddrStruct and kPortAddrData are now embedded directly in kTCPConnectOptions
and kTCPListenOptions, kUDPPutBytesOptions and kUDPReceiveOptions.


Inet Errors
===========

All integer error code constant declarations have been removed.  Please refer to
the NIE API Guide for a complete list of NIE error codes.

NIE 1.1 implements two new global error functions:  InetGetErrorString and
InetGetExceptionError.  These routines are intended to aid the developer in
converting NIE exceptions to localized string descriptions which can be presented
to the user.  The constant functions kGetInetErrorStr and kGetExceptionError are
aware of these new global functions and will defer to them when using NIE 1.1 or
later.



Following is a list of known limitations in NIE 1.1:

* DNS lookups must result in an Authoritative response from the DNS server. NIE
implements a "stub" resolver as defined in the RFC.

* Only one DNS server can be configured into a setup. The DNS RFC recommends at
least two.

* If the phone line drops the Inet tool may not notice. This is largely due to
the fact that modems are inconsistent in reporting that carrier has been lost.

* TCP ACK segments may not always get sent within the 200ms time frame
recommended by the TCP standard.

* If a connected application calls InetReleaseLink followed by a second
application calling InetGetLinkStatus (assume the second client has not called
InetGrabLink) the second client is incorrectly told that the link is connected.

* Idle endpoints do not necessarily get told that the link has gone down. If you
have an endpoint that isn't sending or receiving data and the link drops, the
endpoint may not be notified unless it checks the link status periodically.

* After closing an endpoint, you should do a delayed dispose on the endpoint to
ensure that the close has time to complete.

* You cannot insert entries into the login script in Internet Setup.

* Duplicating an Internet Setup twice or more yields two or more copies that are
all named the original name with the word "Copy" appended to it.   In addition,
all new Internet Setup entries created using the same template have the same
name.  To change the name to something unique, tap on it and edit the Setup Name
field in the first slip.

* T_DISCONNECT events from the Inet tool may sometimes have bogus values for the
ServiceID field. If a TCP or UDP endpoint receives a T_DISCONNECT event with a
random ServiceID field it is safe to assume that it came from the Inet tool

* Calling InetCancelRequest when no operation is in progress will cause the next
Inet API call to appear to fail with a -16005, regardless of whether or not the
call actually failed.



This NIE 1.1. developer distribution contains the following files and folders:

* NIE11API.PDF -- Adobe Acrobat file that contains the API documentation for
NIE 1.1.

* INCLDFLS -- folder containing the NTK include files, as described above.

* OTHRTMPL -- folder containing other template packages which, if
installed, will add additional ISP and Direct Serial templates to the Internet
Setup app.

* SAMPLECD -- folder containing DTS sample applications.  These applications
are provided as example code only; they may change from release to release, and
no guarantee is made as to their reliability or suitability for production use. 
This folder contains the following files:

		* ALTRDSTT -- very simple example of a Finite State Machine based
on protoFSM.
		* CMMSFSM5 -- entire endpoint lifecycle as a Finite State Machine.
		* SMPLSPTM -- how to build a link setup template package for
Internet Setup.
		* PROTOFSM6 -- engine for creating your own FSMs.  Includes complete
documentation.
		* THUMB-7 -- implements the Finger protocol using NIE and a FSM.

The NetTest application is no longer distributed as part of NIE sample code. 

* STPPCKRP -- application to allow you to establish a link to an ISP, to
test out any templates or setups you may need to write.  Note that this
application is provided for testing only;  it may change from release to release,
and no guarantee is made as to its reliability or suitability for production use.
