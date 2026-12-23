# Newton Internet Enabler 1.1 API guide — Summary of Newton Internet Enabler (errors, function prototypes, exceptions)

Source: nie11api.pdf (Apple Computer, Inc., 1996), PDF pages 95-100, printed pages 1-83 to 1-88. Text extracted with `pdftotext -layout`; running page headers removed, nothing else changed.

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

<!-- page 1-84 (pdf page 96) -->
```text
       constant kDNSErrOutOfMemory               := -60798;
       constant kDNSErrCouldNotContactServer     := -60800;
       constant kDNSErrNoServersAvailable        := -60801;
       constant kDNSErrRequestFormatErr          := -60802;
       constant kDNSErrServerInternalErr         := -60803;
       constant kDNSErrServerNotImplemented      := -60804;
       constant kDNSErrServerRefused             := -60805;
       constant kDNSErrUnknownServerErr          := -60806;
       constant kDNSErrNoResponseFromServer      := -60814;
       constant kDNSErrNoResponseFromAnyServer   := -60815;


       Newton Internet Enabler PPP Errors                     1
       constant kInetToolErrPppAuthSetupFailed   := -60084;
       constant kInetToolErrPppAuthReqFailed     := -60085;


       Newton Internet Enabler Lower-Level Tool Errors        1
       constant kInetToolErrBindFailed           := -60001;
       constant kInetToolErrIPBindFailed         := -60002;
       constant kInetToolErrPushModule           := -60004;
       constant kInetToolErrIlink                := -60005;
       constant kInetToolErrNetActivateReq       := -60006;
       constant kInetToolErrTCPBind              := -60007;
       constant kInetToolErrGetRequest           := -60008;
       constant kInetToolErrPutRequest           := -60009;
       constant kInetToolErrConnect              := -60010;
       constant kInetToolErrDlAttach             := -60011;
       constant kInetToolErrBind                 := -60012;
       constant kInetToolErrOpenLink             := -60013;
       constant kInetToolErrUnlink               := -60014;
       constant kInetToolErrOutOfPhase           := -60015;
       constant kInetToolErrAddRoute             := -60016;



1-84   Summary of Newton Internet Enabler
```

<!-- page 1-85 (pdf page 97) -->
```text
constant kInetToolErrListen                  := -60017;
constant kInetToolErrLinkNotOpened           := -60018;
constant kInetToolErrDriverNotOpened         := -60019;
constant kInetToolErrStreamNotOpened         := -60020;
constant kInetToolErrBindReqFailed           := -60021;
constant kInetToolErrConnResReqFailed        := -60022;

constant kInetToolErrMemAlloc                := -60023;
constant kInetToolErrMsgType                 := -60024;
constant kInetToolErrNoDevice                := -60025;
constant kInetToolErrllegalOpenOnStream      := -60026;
constant kInetToolErrReqInInvalidState       := -60027;
constant kInetToolErrPrimitiveTooSmall       := -60028;
constant kInetToolErrPrimitiveOutOfRange     := -60029;
constant kInetToolErrPrimitiveOnInvalidStr   := -60030;
constant kInetToolErrMessageTooLong          := -60031;
constant kInetToolErrNetworkAlreadyActive    := -60032;
constant kInetToolErrNetworkNumberInvalid    := -60033;
constant kInetToolErrUnsupportedIoctl        := -60034;
constant kInetToolErrStreamAlreadyAttached   := -60035;
constant kInetToolErrUnknownMuxIndex         := -60036;
constant kInetToolErrNetworkIsInactive       := -60037;
constant kInetToolErrBogusConnection         := -60038;
constant kInetToolErrInvalidBillingMode      := -60039;
constant kInetToolErrNoTrigSelectedInAlarm   := -60040;
constant kInetToolErrInvalidTrigSize         := -60041;
constant kInetToolErrInvalidConnectionRef    := -60042;
constant kInetToolErrIlegalMdataInPrim       := -60043;
constant kInetToolErrMissingMdataInPrim      := -60044;
constant kInetToolErrInvalidSegmentedPrim    := -60045;
constant kInetToolErrInvalidNPIVersion       := -60046;
constant kInetToolErrInvalidAddress          := -60047;
constant kInetToolErrOutOfTCPPortNumbers     := -60048;



Summary of Newton Internet Enabler                    1-85
```

<!-- page 1-86 (pdf page 98) -->
```text
       constant kInetToolErrSocketInUse             := -60049;
       constant kInetToolErrReservedPortNumber      := -60050;
       constant kInetToolErrExpDataNotSupported     := -60051;

       constant kInetToolErrRedundentRequest        := -60052;
       constant kInetToolErrUnexpectedDLPrim        := -60053;
       constant kInetToolErrUnexpectedTPIPrim       := -60054;
       constant kInetToolErrUnexpectedNPIPrim       := -60055;
       constant kInetToolErrUnknownTPIErrorCode     := -60056;

       constant kInetErrStreamInoperative           := -60057;
       constant kInetErrUnexpectedMgmntEvent        := -60058;

       constant kInetErrLinkActivationNotConfirmed := -60059;
       constant kInetErrLinkDeactivationNotConfirmed:= -60060;
       constant kInetErrLinkTerminateAckNotReceived := -60061;
       constant kInetErrNetworkDifferentFromTheReq := -60062;
       constant kInetErrConnLossFromTerminateReq    := -60063;
       constant kInetErrConnLossFromConfigureRequest:= -60064;
       constant kInetErrConnLossFromConfigureReject := -60065;
       constant kInetErrConnLossFromConfigureAck    := -60066;
       constant kInetErrConnLossFromConfigureNack   := -60067;
       constant kInetErrConnLossFromCodeReject      := -60068;
       constant kInetErrConnLossFromMaxSetUpAttempts:= -60069;
       constant kInetErrConnLossFromMandatoryFrameSize:= -60070;
       constant kInetErrConnLossFromMandatoryAuthRej:= -60071;
       constant kInetErrConnLossFromRemoteInitAuthFail:= -60072;
       constant kInetErrConnLossFromLocalInitAuthFail:= -60073;
       constant kInetErrConnLossFromLowerLinkFailure:= -60074;
       constant kInetErrConnLossUnspecifiedReason   := -60075;
       constant kInetErrConnLossFromMaxRemoteInitAuthFail
                                                    := -60076;
       constant kInetErrConnLossFromMaxLocalInitAuthFail



1-86   Summary of Newton Internet Enabler
```

<!-- page 1-87 (pdf page 99) -->
```text
                                             := -60077;
constant kInetErrConnLossFromMngmntDeactivation:= -60078;
constant kInetErrConnLossFromNoIpAddr        := -60079;

constant kInetToolErrDataLinkLevel                       := -60080;
constant kInetToolErrSubsBind                            := -60081;
constant kInetToolErrNetDeActivateReq                    := -60082;
constant kInetToolErrNetworkLevel                        := -60083;




Link Controller Functions and Methods                                   1
linkId InetAddNewLinkEntry(newLinkInfo);
linkId InetAddNewLinkEntryInternal(newLinkInfo);
InetCancelCurrentRequest(linkId);
InetCancelLink(linkId, clientContext, clientCallback);
InetDisconnectLink(linkId, clientContext, clientCallback);
statusView InetDisplayStatus(linkId, statusView, status);
linksStatusFrame InetGetAllLinksStatus();
linkID InetGetDefaultLinkID();
linkEntry InetGetLinkEntry(linkID);
InetGetLinkStatus(linkID);
InetGrabLink(linkId, clientContext, clientCallback);
view InetOpenConnectionSlip(linkId, clientContext, clientCallback);
InetReleaseLink(linkId, clientContext, clientCallback);
InetSetDefaultLinkID(linkId);


DNS Functions and Methods                                               1
DNSCancelRequests(clientContext, clientCallback)
DNSGetAddressFromName(nameString, clientContext,clientCallback);
DNSGetMailAddressFromName(nameString, clientContext, clientCallback);




Summary of Newton Internet Enabler                                    1-87
```

<!-- page 1-88 (pdf page 100) -->
```text
       DNSGetMailServerNameFromDomainName(nameString,
                                             clientContext,clientCallback);
       DNSGetNameFromAddress(address, clientContext, clientCallback);


       Error-handling Functions and Methods                                   1
       String InetGetErrorString(errorNum);
       Integer InetGetExceptionError(exception);


       Exceptions                                                             1
       |evt.ex.comm|




1-88   Summary of Newton Internet Enabler
```
