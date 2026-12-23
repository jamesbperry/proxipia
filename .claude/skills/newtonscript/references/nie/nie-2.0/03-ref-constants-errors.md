# Newton Internet Enabler 2.0 API guide — Interface Reference: constants and error codes (incl. multicast and DHCP errors)

Source: NIE2API.PDF (Apple Computer, Inc., 1997), PDF pages 48-62, printed pages 1-36 to 1-50. Text extracted with `pdftotext -layout`; Mac Roman ligature/quote glyphs that pdftotext mis-decoded (fi, fl, curly quotes) were mapped back to the intended characters; running page headers removed, nothing else changed.

<!-- page 1-36 (pdf page 48) -->
```text
        RegInetLinkStatusChange function is the only NIE function that can be called
        in an unbalanced fashion without causing problems.
        If you use this code and want to unregister, do not do so from within the user
        configuration notification function; instead, use a deferred call or similar
        mechanism.
        Also note that the above code wastes a small amount of NewtonScript heap
        if you use it in your application part. This is because the entire
        kMyDelayedRegFunc function is run through EnsureInternal with the
        InstallScript. To avoid this problem you can place the callback into your
        application’s partFrame.theForm slot.



Newton Internet Enabler Interface Reference                                         1
        This section describes the constants, data types, methods, and functions that
        you use with Newton Internet Enabler.


        Constants                                                                       1
        This section describes the constants that you use with Newton Internet
        Enabler.

        Status Code Constants                                                           1
        The Newton system software uses the following status code symbols to
        convey the status of a Newton Internet Enabler operation:
        'idle
        'initializing
        'connecting
        'login
        'connected
        'disconnecting
        'logout
        'disconnected
        'error




1-36    Newton Internet Enabler Interface Reference
```

<!-- page 1-37 (pdf page 49) -->
```text
Constant descriptions
'idle                   No link is established.
'initializing           Setting up for connecting.
'connecting             In the process of connecting.
'login                  Performing login script.
'connected              The link is established.
'disconnecting          The link is in the process of disconnecting.
'logout                 Performing logout script.
'disconnected           The link is disconnected.
'error                  An error has occurred.

Transport Service Type Constants                                                 1
You can use the following constants to specify transport service types in Inet
tool option requests:
constant kTCP       := 1;
constant kUDP       := 2;


Constant descriptions
kTCP                    Use TCP transport service.
kUDP                    Use UDP transport service.

Domain Name Server Result Type                                                   1
You can receive the following constants that specify the result type in the
DNS results frame:
constant kDNSAddressType:= 1;
constant kDNSDomainNameType:= 2;




Newton Internet Enabler Interface Reference                                   1-37
```

<!-- page 1-38 (pdf page 50) -->
```text
       Constant descriptions
       kDNSAddressType    The operation that generated the results frame resulted
                          in an IP address. For example, the
                          DNSGetAddressFromName function.
       kDNSDomainNameType The operation that generated the result frame resulted
                          in a domain name string. For example, the
                          DNSGetNameFromAddress function.


       Link Controller Error Codes                                                    1
       The high-level link controller can generate the errors described in this section.
       constant kInetErrNoSuchLinkID       := -60501;
       constant kInetErrLinkDisconnected   := -60504;
       constant kInetErrConnectLinkFailed := -60505;
       constant kInetErrTooManyISPLinks    := -60506;
       constant kInetErrNoSuchPhysicalLayerService:= -60507;
       constant kInetErrNoSuchLinkLayerService:= -60508;
       constant kInetErrBadIPAddress       := -60509;
       constant kInetErrPowerOff           := -60510;
       constant kInetErrScriptTimeout      := -60511;
       constant kInetErrScriptCommand      := -60512;


       Constant descriptions
       kInetErrNoSuchLinkIDThe specified link identifier does not exist.
       kInetErrnLinkDisconnectedThe link has been disconnected.
       kInetErrConnectLinkFailedThe link could not connect.
       kInetErrTooManyISPLinksA request to open a new link occurred when a link
                             was already active.
       kInetErrNoSuchPhysicalLayerServiceThe physical layer service specified in
                          the link entry was not available.
       kInetErrNoSuchLinkLayerServiceThe link layer service specified in the link
                          entry was not available.
       kInetErrBadIPAddressThe link entry contained an invalid IP address.
       kInetErrPowerOff   Power off was in progress or had already occurred.
       kInetErrScriptTimeoutA step in the link script timed out.
       kInetErrScriptCommandThere was a problem with a link script command .




1-38   Newton Internet Enabler Interface Reference
```

<!-- page 1-39 (pdf page 51) -->
```text
DNS Error Codes                                                            1
This section describes the error codes that the DNS tool can generate.
constant kDNSErrNoAnswerFoundYet              -60751;
constant kDNSErrInternalErr                   -60752;
constant kDNSErrNameSyntaxErr                 -60791;
constant kDNSErrNoNameServer                  -60794;
constant kDNSErrAuthNameErr                   -60795;
constant kDNSErrNoAnswerErr                   -60796;
constant kDNSErrNonexistentDomain             -60797;
constant kDNSErrOutOfMemory                   -60798;
constant kDNSErrCouldNotContactServer         -60800;
constant kDNSErrNoServersAvailable            -60801;
constant kDNSErrRequestFormatErr              -60802;
constant kDNSErrServerInternalErr             -60803;
constant kDNSErrServerNotImplemented          -60804;
constant kDNSErrServerRefused                 -60805;
constant kDNSErrUnknownServerErr              -60806;
constant kDNSErrNoResponseFromServer          -60814;
constant kDNSErrNoResponseFromAnyServer       -60815;




Newton Internet Enabler Interface Reference                              1-39
```

<!-- page 1-40 (pdf page 52) -->
```text
       Constant descriptions
       kDNSErrNoAnswerFoundYetThe answer for the question has not yet been found.
       kDNSErrInternalErr Internal DNS tool error.
       kDNSErrNameSyntaxErrThe name in the DNS request is not valid.
       kDNSErrNoNameServer The option specification does not contain a name server.
       KDNSErrAuthNameErr The domain does not exist.
       kDNSErrNoAnswerErr No answers available for request; this could be due to a
                             domain that does not exist.
       kDNSErrNonexistentDomainThe domain name does not exist.
       kDNSErrOutOfMemory DNS tool out of memory.
       kDNSErrCouldNotContactServerCould not connect to the current DNS server
       kDNSErrNoServersAvailableCould not connect to any of the listed DNS
                             servers.
       kDNSErrRequestFormatErrThe DNS server did not like the format of the
                          request, which could indicate an invalid domain name.
       kDNSErrServerInternalErrAn internal error occurred in the DNS server.
       kDNSErrServerNotImplementedThe DNS server does not support the specified
                          type of request.
       kDNSErrServerRefusedThe DNS server refused to answer the client’s query.
       kDNSErrUnknownServerErrThe DNS server returned an error code that is not
                          recognized.
       kDNSErrNoResponseFromServerNo response from the current server
       kDNSErrNoResponseFromAnyServerNo response from any of the available DNS
                          servers.

       Newton Internet Enabler PPP Errors                                            1
       This section describes the PPP errors.
       constant kInetToolErrPppAuthSetupFailed       -60084;
       constant kInetToolErrPppAuthReqFailed         -60085;




1-40   Newton Internet Enabler Interface Reference
```

<!-- page 1-41 (pdf page 53) -->
```text
Constant descriptions
kInetToolErrPppAuthSetupFailedThe authentication type was rejected,
                   probably because the remote host does not support PAP
                   or CHAP.
kInetToolErrPppAuthReqFailedThe authentication request failed, probably
                   due to incorrect user name and/or password entry.

Newton Internet Enabler Lower-Level Tool Errors                                 1
The Newton Internet Enabler lower-level errors are separated into five
sections:
■   Inet tool errors
■   application-related errors
■   UDP errors
■   Inet tool-specific errors
■   PPP internal errors
■   Multicast group errors

Inet Tool Errors                                                                1
This section describes the errors that the built-in Inet tool can generate.

Note
Some of the errors in this section are internal
communications stack configuration or operation errors. If
you receive one of these errors, please contact the Newton
Developer Technical Support team. ◆
constant kInetToolErrBindFailed                    := -60001;
constant kInetToolErrIPBindFailed                  := -60002;
constant kInetToolErrPushModule                    := -60004;
constant kInetToolErrIlink                         := -60005;
constant kInetToolErrNetActivateReq                := -60006;
constant kInetToolErrTCPBind                       := -60007;
constant kInetToolErrGetRequest                    := -60008;
constant kInetToolErrPutRequest                    := -60009;
constant kInetToolErrConnect                       := -60010;




Newton Internet Enabler Interface Reference                                   1-41
```

<!-- page 1-42 (pdf page 54) -->
```text
       constant kInetToolErrDlAttach                 := -60011;
       constant kInetToolErrBind                     := -60012;
       constant kInetToolErrOpenLink                 := -60013;
       constant kInetToolErrUnlink                   := -60014;
       constant kInetToolErrOutOfPhase               := -60015;
       constant kInetToolErrAddRoute                 := -60016;
       constant kInetToolErrListen                   := -60017;
       constant kInetToolErrLinkNotOpened            := -60018;
       constant kInetToolErrDriverNotOpened          := -60019;
       constant kInetToolErrStreamNotOpened          := -60020;
       constant kInetToolErrBindReqFailed            := -60021;
       constant kInetToolErrConnResReqFailed         := -60022;




1-42   Newton Internet Enabler Interface Reference
```

<!-- page 1-43 (pdf page 55) -->
```text
Constant descriptions
kInetToolErrBindFailedThe bind operation failed at the lowest level.
kInetToolErrIPBindFailedThe IP layer bind operation failed.
kInetToolErrPushModuleInternal communications stack configuration error.
kInetToolErrIlink   Internal communications stack configuration error.
kInetToolErrNetActivateReqInternal communications stack configuration
                    error.
kInetToolErrTCPBind The TCP layer bind operation failed.
kInetToolErrGetRequestThe get request resulted in an error.
kInetToolErrPutRequestThe put request resulted in an error.
kInetToolErrConnect The connect request resulted in an error.
kInetToolErrDlAttachInternal communications stack configuration error.
kInetToolErrBind    Internal communications stack configuration error.
kInetToolErrOpenLinkInternal communications stack configuration error.
kInetToolErrUnlink Internal communications stack configuration error.
kInetToolErrOutOfPhaseInternal communications stack configuration error
                    (the stack layers are out of sync).
kInetToolErrAddRouteInternal communications stack configuration error.
kInetToolErrListen Internal communications stack configuration error.
kInetToolErrLinkNotOpenedInternal communications stack configuration
                    error.
kInetToolErrDriverNotOpenedInternal communications stack configuration
                    error.
kInetToolErrStreamNotOpenedInternal communications stack configuration
                    error.
kInetToolErrBindReqFailedThe bind request failed.
kInetToolErrConnResReqFailedInternal communications stack configuration
                    error.

Application-related Errors                                                       1
This section describes the Inet errors that are related to your application.




Newton Internet Enabler Interface Reference                                    1-43
```

<!-- page 1-44 (pdf page 56) -->
```text
       Note
       Some of the errors in this section are internal
       communications stack configuration or operation errors. If
       you receive one of these errors, please contact the Newton
       Developer Technical Support team. ◆
       constant kInetToolErrMemAlloc                   := -60023;
       constant kInetToolErrMsgType                    := -60024;
       constant kInetToolErrNoDevice                   := -60025;
       constant kInetToolErrIllegalOpenOnStream        := -60026;
       constant kInetToolErrReqInInvalidState          := -60027;
       constant kInetToolErrPrimitiveTooSmall          := -60028;
       constant kInetToolErrPrimitiveOutOfRange        := -60029;
       constant kInetToolErrPrimitiveOnInvalidStr      := -60030;
       constant kInetToolErrMessageTooLong             := -60031;
       constant kInetToolErrNetworkAlreadyActive       := -60032;
       constant kInetToolErrNetworkNumberInvalid       := -60033;
       constant kInetToolErrUnsupportedIoctl           := -60034;
       constant kInetToolErrStreamAlreadyAttached      := -60035;
       constant kInetToolErrUnknownMuxIndex            := -60036;
       constant kInetToolErrNetworkIsInactive          := -60037;
       constant kInetToolErrBogusConnection            := -60038;
       constant kInetToolErrInvalidBillingMode         := -60039;
       constant kInetToolErrNoTrigSelectedInAlarm      := -60040;
       constant kInetToolErrInvalidTrigSize            := -60041;
       constant kInetToolErrInvalidConnectionRef       := -60042;
       constant kInetToolErrIlegalMdataInPrim          := -60043;
       constant kInetToolErrMissingMdataInPrim         := -60044;
       constant kInetToolErrInvalidSegmentedPrim       := -60045;
       constant kInetToolErrInvalidNPIVersion          := -60046;
       constant kInetToolErrInvalidAddress             := -60047;
       constant kInetToolErrOutOfTCPPortNumbers        := -60048;
       constant kInetToolErrSocketInUse                := -60049;
       constant kInetToolErrReservedPortNumber         := -60050;
       constant kInetToolErrExpDataNotSupported        := -60051;




1-44   Newton Internet Enabler Interface Reference
```

<!-- page 1-45 (pdf page 57) -->
```text
Constant descriptions
kInetToolErrMemAllocRequested memory could not be allocated.
kInetToolErrMsgType Internal communications stack configuration error.
kInetToolErrNoDeviceInternal communications stack configuration error: no
                   stream available.
kInetToolErrIllegalOpenOnStreamInternal communications stack
                   configuration error.
kInetToolErrReqInInvalidStateInternal communications stack configuration
                   error.
kInetToolErrPrimitiveTooSmallInternal communications stack configuration
                   error.
kInetToolErrPrimitiveOutOfRange)Internal communications stack
                   configuration error.
kInetToolErrPrimitiveOnInvalidStrInternal communications stack
                   configuration error.
kInetToolErrMessageTooLongInternal communications stack configuration
                   error.
kInetToolErrNetworkAlreadyActiveInternal communications stack
                   configuration error.
kInetToolErrNetworkNumberInvalidInternal communications stack
                   configuration error.
kInetToolErrUnsupportedIoctlInternal communications stack configuration
                   error.
kInetToolErrStreamAlreadyAttachedInternal communications stack
                   configuration error.
kInetToolErrUnknownMuxIndexInternal communications stack configuration
                   error.
kInetToolErrNetworkIsInactiveInternal communications stack configuration
                   error.
kInetToolErrBogusConnectionInternal communications stack configuration
                   error.
kInetToolErrInvalidBillingModeInternal communications stack
                   configuration error.
kInetToolErrNoTrigSelectedInAlarmInternal communications stack




Newton Internet Enabler Interface Reference                             1-45
```

<!-- page 1-46 (pdf page 58) -->
```text
                             configuration error.
       kInetToolErrInvalidTrigSizeInternal communications stack configuration
                             error.
       kInetToolErrInvalidConnectionRefInternal communications stack
                          configuration error.
       kInetToolErrIlegalMdataInPrimInternal communications stack configuration
                          error.
       kInetToolErrMissingMdataInPrimInternal communications stack
                          configuration error.
       kInetToolErrInvalidSegmentedPrimInternal communications stack
                          configuration error.
       kInetToolErrInvalidNPIVersionInternal communications stack configuration
                          error.
       kInetToolErrInvalidAddressInternal communications stack configuration
                          error.
       kInetToolErrOutOfTCPPortNumberssInternal communications stack
                          configuration error.
       kInetToolErrSocketInUseInternal communications stack configuration error.
       kInetToolErrReservedPortNumberInternal communications stack
                          configuration error.
       kInetToolErrExpDataNotSupportedInternal communications stack
                          configuration error.

       UDP Errors                                                                      1
       This section describes the UDP-related errors that the built-in Inet tool can
       generate.

       Note
       Some of the errors in this section are internal
       communications stack configuration or operation errors. If
       you receive one of these errors, please contact the Newton
       Developer Technical Support team. ◆
       constant kInetToolErrRedundentRequest             := -60052;
       constant kInetToolErrUnexpectedDLPrim             := -60053;
       constant kInetToolErrUnexpectedTPIPrim            := -60054;



1-46   Newton Internet Enabler Interface Reference
```

<!-- page 1-47 (pdf page 59) -->
```text
constant kInetToolErrUnexpectedNPIPrim             := -60055;
constant kInetToolErrUnknownTPIErrorCode           := -60056;


Constant descriptions
kInetToolErrRedundentRequestInternal communications stack configuration
                      error.
kInetToolErrUnexpectedDLPrimInternal communications stack configuration
                      error.
kInetToolErrUnexpectedTPIPrimInternal communications stack configuration
                      error.
kInetToolErrUnexpectedNPIPrimInternal communications stack configuration
                      error.
kInetToolErrUnknownTPIErrorCodeInternal communications stack
                      configuration error.

Inet Tool-Specific Errors                                                        1
This section describes the errors that relate to the Inet tool disconnecting
unexpectedly.
constant kInetErrStreamInoperative                 := -60057;
constant kInetErrUnexpectedMgmtEvent               := -60058;


Constant descriptions
kInetErrStreamInoperative
                      The communications connection shut down due to a
                      fatal error.
kInetErrUnexpectedMgmtEvent
                      The communications connection shut down due to an
                      internal error.

PPP Internal Errors                                                              1
This section describes the internal PPP errors.




Newton Internet Enabler Interface Reference                                    1-47
```

<!-- page 1-48 (pdf page 60) -->
```text
       Note
       Some of the errors in this section are internal
       communications stack configuration or operation errors. If
       you receive one of these errors, please contact the Newton
       Developer Technical Support team. ◆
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
                                                    := -60077;
       constant kInetErrConnLossFromMngmntDeactivation:= -60078;
       constant kInetErrConnLossFromNoIpAddr        := -60079;

       constant kInetToolErrDataLinkLevel              := -60080;
       constant kInetToolErrSubsBind                   := -60081;
       constant kInetToolErrNetDeActivateReq           := -60082;
       constant kInetToolErrNetworkLevel               := -60083;




1-48   Newton Internet Enabler Interface Reference
```

<!-- page 1-49 (pdf page 61) -->
```text
Constant descriptions
kInetErrLinkActivationNotConfirmedLink activation not confirmed.
kInetErrLinkDeactivationNotConfirmedLink deactivation not confirmed.
kInetErrLinkTerminateAckNotReceivedTermination acknowledgment not
                      received.
kInetErrNetworkDifferentFromTheReqIllegal value fo internal network
                      parameter.
kInetErrConnLossFromTerminateReqThe connection was lost due to a
                      terminate request.
kInetErrConnLossFromConfigureRequestThe connection was lost due to a
                      configuration request.
kInetErrConnLossFromConfigureRejectThe connection was lost due to a
                   configuration rejection.
kInetErrConnLossFromConfigureAckThe connection was lost due to a
                   configuration acknowledgment.
kInetErrConnLossFromConfigureNackThe connection was lost due to a
                   configuration NACK.
kInetErrConnLossFromCodeRejectThe connection was lost due to a code
                   rejection.
kInetErrConnLossFromMaxSetUpAttemptsThe connection was lost due to
                   exceeding the maximum number of setup attempts.
kInetErrConnLossFromMandatoryFrameSizeThe connection was lost due to not
                   meeting the mandatory frame size.
kInetErrConnLossFromMandatoryAuthRejThe connection was lost due to the
                   rejection of a mandatory authentication option
                   configuration request.
kInetErrConnLossFromRemoteInitAuthFailThe connection was lost due to a
                   failure of the authentication initiated by the remote host.
kInetErrConnLossFromLocalInitAuthFailThe connection was lost due to a
                   failure of the authentication initiated by the local host..
kInetErrConnLossFromLowerLinkFailureThe connection was lost due to a
                   failure at a lower link level.
kInetErrConnLossUnspecifiedReasonThe connection was lost for an
                   unspecified reason.



Newton Internet Enabler Interface Reference                               1-49
```

<!-- page 1-50 (pdf page 62) -->
```text
       kInetErrConnLossFromMaxRemoteInitAuthFailThe connection was lost due to
                          the remote host exceeding the maximum number of
                          authentication initiations.
       kInetErrConnLossFromMaxLocalInitAuthFailThe connection was lost due to
                          the local host exceeding the maximum number of
                          authentication initiations.
       kInetErrConnLossFromMngmntDeactivationThe connection was lost due to an
                          internal deactivation request.
       kInetErrConnLossFromNoIpAddrThe connection was lost because no valid IP
                          address was negotiated.
       kInetToolErrDataLinkLevelA data link level error occurred.
       kInetToolErrSubsBindA subtool binding error occurred.
       kInetToolErrNetDeActivateReqAn error occurred in the net deactivation
                          request.
       kInetToolErrNetworkLevelA network level error occurred.


       Multicast Group Errors                                                            1
       This section describes the errors that relate to joining or leaving a multicast
       group.
       constant kInetToolErrJoinMulticast                 := -60086;
       constant kInetToolErrLeaveMulticast                := -60087;


       Constant descriptions
       kInetToolErrJoinMulticast
                             An error occurred on a request to join a multicast group.
       kInetToolErrLeaveMulticast
                             An error occurred on a request to leave a multicast
                             group.

       DHCP Errors                                                                       1
       This section describes the errors that relate to Dynamic Host Configuration
       Protocol (DHCP).
       constant kInetToolErrDhcpReqFailed                 := -60088;




1-50   Newton Internet Enabler Interface Reference
```
