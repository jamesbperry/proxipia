# Newton Internet Enabler 2.0 API guide — Summary of Newton Internet Enabler (errors, function prototypes, Internet Setup soup)

Source: NIE2API.PDF (Apple Computer, Inc., 1997), PDF pages 114-120, printed pages 1-102 to 1-108. Text extracted with `pdftotext -layout`; Mac Roman ligature/quote glyphs that pdftotext mis-decoded (fi, fl, curly quotes) were mapped back to the intended characters; running page headers removed, nothing else changed.

<!-- page 1-102 (pdf page 114) -->
```text
        DNS Errors                                             1
        constant kDNSErrNoAnswerFoundYet          := -60751;
        constant kDNSErrInternalErr               := -60752;
        constant kDNSErrNameSyntaxErr             := -60791;
        constant kDNSErrNoNameServer              := -60794;
        constant kDNSErrAuthNameErr               := -60795;
        constant kDNSErrNoAnswerErr               := -60796;
        constant kDNSErrNonexistentDomain         := -60797;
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
        constant kInetToolErrListen               := -60017;
        constant kInetToolErrLinkNotOpened        := -60018;



1-102   Summary of Newton Internet Enabler
```

<!-- page 1-103 (pdf page 115) -->
```text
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




Summary of Newton Internet Enabler                        1-103
```

<!-- page 1-104 (pdf page 116) -->
```text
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
                                                     := -60077;
        constant kInetErrConnLossFromMngmntDeactivation:= -60078;
        constant kInetErrConnLossFromNoIpAddr        := -60079;

        constant kInetToolErrDataLinkLevel                 := -60080;
        constant kInetToolErrSubsBind                      := -60081;
        constant kInetToolErrNetDeActivateReq              := -60082;
        constant kInetToolErrNetworkLevel                  := -60083;

        constant kInetToolErrJoinMulticast                 := -60086;
        constant kInetToolErrLeaveMulticast                := -60087;


        constant kInetToolErrDhcpReqFailed                 := -60088;



        Link Controller Functions and Methods                                        1
        linkId InetAddNewLinkEntry(newLinkInfo);
        linkId InetAddNewLinkEntryInternal(newLinkInfo);
        statusFrame InetBuildStatusFrame(linkId, infoStatus, infoError, infoText1,
        infoText2, infoText3);
        InetCancelCurrentRequest(linkId);

        InetCancelLink(linkId, clientContext, clientCallback);




1-104   Summary of Newton Internet Enabler
```

<!-- page 1-105 (pdf page 117) -->
```text
InetDisconnectLink(linkId, clientContext, clientCallback);

statusView InetDisplayStatus(linkId, statusView, status);
linksStatusFrame InetGetAllLinksStatus();
linkID InetGetDefaultLinkID();
addrArray InetGetIPAddress(addrSymbol);
linkEntry InetGetLinkEntry(linkID);
status InetGetLinkStatus(linkID);
InetGrabLinkVerbose(linkId, clientContext, clientCallback);

InetGrabLink(linkId, clientContext, clientCallback);

string InetIPAddressToString(addrArray);
addrArray InetIPStringToAddress(string);
Boolean InetIsSameIPAddress(addrArray1, addrArray2);
Boolean InetIsSameIPAddressStr(str1, str2);
Boolean InetIsValidIPAddress(addrArray);
Boolean InetIsValidIPAddressStr(str);
Boolean InetIsZeroIPAddress(addrArray);
view InetOpenConnectionSlip(linkId, clientContext, clientCallback);
InetReleaseLinkVerbose(linkId, clientContext, clientCallback);

InetReleaseLink(linkId, clientContext, clientCallback);

InetSetDefaultLinkID(linkId);

RegInetLinkStatusChange(symbol, clientContext, clientCallback);

UnRegInetLinkStatusChange(symbol);



DNS Functions and Methods                                                1
DNSCancelRequests(clientContext, clientCallback)

DNSGetAddressFromName(nameString, clientContext,clientCallback);



Summary of Newton Internet Enabler                                    1-105
```

<!-- page 1-106 (pdf page 118) -->
```text
        DNSGetMailAddressFromName(nameString, clientContext, clientCallback);

        DNSGetMailServerNameFromDomainName(nameString,
        clientContext,clientCallback);
        DNSGetNameFromAddress(address, clientContext, clientCallback);



        Debugging Functions and Methods                                         1
        String InetObjectToString(object);


        Error-handling Functions and Methods                                    1
        String InetGetErrorString(errorNum);
        Integer InetGetExceptionError(exception);


        The Internet Setup Soup                                                 1
        Internet Setup Soup
        {
         version      : Integer
         tags       : Symbol
         linkID       : Integer
         class      : Symbol)
         setupName         : String,
         class      : Symbol
         linkLayer      : Symbol
         physicalLayer : Symbol
         configuration : Symbol
         phoneNumber : String
         userName         : String
         passWord         : String
         DNSServers : Array
         defaultDomain : String
         hangupDelay : Integer or Symbol
         loginScript : Frame,
         localAddress : Array
         gatewayaddress : Array
         altAccessNumbers: Array
         redialSettings : Frame



1-106   Summary of Newton Internet Enabler
```

<!-- page 1-107 (pdf page 119) -->
```text
    modemSettings : Frame
    logoutScript : Frame
    advancedSettings: Frame
    macIPGatewayZone: String
    cardData     : Frame
    subnetMask : Array
}




Summary of Newton Internet Enabler   1-107
```

<!-- page 1-108 (pdf page 120) -->
```text
1-108   Summary of Newton Internet Enabler
```
