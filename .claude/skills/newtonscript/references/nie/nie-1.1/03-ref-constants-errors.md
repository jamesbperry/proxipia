# Newton Internet Enabler 1.1 API guide — Interface Reference: constants and error codes

Source: nie11api.pdf (Apple Computer, Inc., 1996), PDF pages 43-57, printed pages 1-31 to 1-45. Text extracted with `pdftotext -layout`; running page headers removed, nothing else changed.

<!-- page 1-31 (pdf page 43) -->
```text
Newton Internet Enabler Interface Reference                                          1
        This section describes the constants, data types, methods, and functions that
        you use with Newton Internet Enabler.


        Constants                                                                       1
        This section describes the constants that you use with Newton Internet
        Enabler.


        Status Code Constants                                                            1
        The Newton system software uses the following status code symbols to
        convey the status of a Newton Internet Enabler operation:
        'idle
        'initializing
        'connecting
        'login
        'connected

        Constant descriptions
        'idle                 No link is established.
        'initializing         Setting up for connecting.
        'connecting           In the process of connecting.
        'login                Performing login script.
        'connected            The link is established.

        Transport Service Type Constants                                                 1
        You can use the following constants to specify transport service types in Inet
        tool option requests:




        Newton Internet Enabler Interface Reference                                1-31
```

<!-- page 1-32 (pdf page 44) -->
```text
       constant kTCP         := 1;
       constant kUDP         := 2;

       Constant descriptions
       kTCP                  Use TCP transport service.
       kUDP                  Use UDP transport service.

       Link Controller Error Codes                                                    1
       The high-level link controller can generate the errors described in this section.

       constant kInetErrNoSuchLinkID                      := -60501;
       constant kInetErrLinkDisconnected                  := -60504;
       constant kInetErrConnectLinkFailed                 := -60505;

       Constant descriptions
       kInetErrNoSuchLinkID
                      The specified link identifier does not exist.
       kInetErrnLinkDisconnected
                      The link has been disconnected.
       kInetErrConnectLinkFailed
                      The link could not connect.

       DNS Error Codes                                                                1
       This section describes the error codes that the DNS tool can generate.

       constant kDNSErrNoAnswerFoundYet                           -60751;
       constant kDNSErrInternalErr                                -60752;
       constant kDNSErrNameSyntaxErr                              -60791;
       constant kDNSErrNoNameServer                               -60794;
       constant kDNSErrAuthNameErr                                -60795;
       constant kDNSErrNoAnswerErr                                -60796;
       constant kDNSErrNonexistentDomain                          -60797;
       constant kDNSErrOutOfMemory                                -60798;



1-32   Newton Internet Enabler Interface Reference
```

<!-- page 1-33 (pdf page 45) -->
```text
constant kDNSErrCouldNotContactServer         -60800;
constant kDNSErrNoServersAvailable            -60801;
constant kDNSErrRequestFormatErr              -60802;
constant kDNSErrServerInternalErr             -60803;
constant kDNSErrServerNotImplemented          -60804;
constant kDNSErrServerRefused                 -60805;
constant kDNSErrUnknownServerErr              -60806;
constant kDNSErrNoResponseFromServer          -60814;
constant kDNSErrNoResponseFromAnyServer       -60815;




Newton Internet Enabler Interface Reference             1-33
```

<!-- page 1-34 (pdf page 46) -->
```text
       Constant descriptions
       kDNSErrNoAnswerFoundYet
                      The answer for the question has not yet been found.
       kDNSErrInternalErr
                      Internal DNS tool error.
       kDNSErrNameSyntaxErr
                      The name in the DNS request is not valid.
       kDNSErrNoNameServer
                      The option specification does not contain a name server.
       KDNSErrAuthNameErr
                      The domain does not exist.
       kDNSErrNoAnswerErr
                      No answers available for request; this could be due to a
                      domain that does not exist.
       kDNSErrNonexistentDomain
                      The domain name does not exist.
       kDNSErrOutOfMemory
                      DNS tool out of memory.
       kDNSErrCouldNotContactServer
                      Could not connect to the current DNS server
       kDNSErrNoServersAvailable
                      Could not connect to any of the listed DNS servers.
       kDNSErrRequestFormatErr
                      The DNS server did not like the format of the request,
                      which could indicate an invalid domain name.
       kDNSErrServerInternalErr
                      An internal error occurred in the DNS server.
       kDNSErrServerNotImplemented
                      The DNS server does not support the specified type of
                      request.
       kDNSErrServerRefused
                      The DNS server refused to answer the client’s query.
       kDNSErrUnknownServerErr
                      The DNS server returned an error code that is not
                      recognized.



1-34   Newton Internet Enabler Interface Reference
```

<!-- page 1-35 (pdf page 47) -->
```text
kDNSErrNoResponseFromServer
               No response from the current server
kDNSErrNoResponseFromAnyServer
               No response from any of the available DNS servers.

Newton Internet Enabler PPP Errors                                              1
This section describes the PPP errors.

constant kInetToolErrPppAuthSetupFailed                     -60084;
constant kInetToolErrPppAuthReqFailed                       -60085;

Constant descriptions
kInetToolErrPppAuthSetupFailed
               The authentication type was rejected, probably because
               the remote host does not support PAP or CHAP.
kInetToolErrPppAuthReqFailed
               The authentication request failed, probably due to
               incorrect user name and/or password entry.

Newton Internet Enabler Lower-Level Tool Errors                                 1
The Newton Internet Enabler lower-level errors are separated into five
sections:
■   Inet tool errors
■   application-related errors
■   UDP errors
■   Inet tool-specific errors
■   PPP internal errors

Inet Tool Errors                                                                1
This section describes the errors that the built-in Inet tool can generate.




Newton Internet Enabler Interface Reference                                   1-35
```

<!-- page 1-36 (pdf page 48) -->
```text
       Note
       Some of the errors in this section are internal
       communications stack configuration or operation errors. If
       you receive one of these errors, please contact the Newton
       Developer Technical Support team. ◆

       constant kInetToolErrBindFailed                              := -60001;
       constant kInetToolErrIPBindFailed                            := -60002;
       constant kInetToolErrPushModule                              := -60004;
       constant kInetToolErrIlink                                   := -60005;
       constant kInetToolErrNetActivateReq                          := -60006;
       constant kInetToolErrTCPBind                                 := -60007;
       constant kInetToolErrGetRequest                              := -60008;
       constant kInetToolErrPutRequest                              := -60009;
       constant kInetToolErrConnect                                 := -60010;
       constant kInetToolErrDlAttach                                := -60011;
       constant kInetToolErrBind                                    := -60012;
       constant kInetToolErrOpenLink                                := -60013;
       constant kInetToolErrUnlink                                  := -60014;
       constant kInetToolErrOutOfPhase                              := -60015;
       constant kInetToolErrAddRoute                                := -60016;
       constant kInetToolErrListen                                  := -60017;
       constant kInetToolErrLinkNotOpened                           := -60018;
       constant kInetToolErrDriverNotOpened                         := -60019;
       constant kInetToolErrStreamNotOpened                         := -60020;
       constant kInetToolErrBindReqFailed                           := -60021;
       constant kInetToolErrConnResReqFailed                        := -60022;




1-36   Newton Internet Enabler Interface Reference
```

<!-- page 1-37 (pdf page 49) -->
```text
Constant descriptions
kInetToolErrBindFailed
               The bind operation failed at the lowest level.
kInetToolErrIPBindFailed
               The IP layer bind operation failed.
kInetToolErrPushModule
               Internal communications stack configuration error.
kInetToolErrIlink
               Internal communications stack configuration error.
kInetToolErrNetActivateReq
               Internal communications stack configuration error.
kInetToolErrTCPBind
               The TCP layer bind operation failed.
kInetToolErrGetRequest
               The get request resulted in an error.
kInetToolErrPutRequest
               The put request resulted in an error.
kInetToolErrConnect
               The connect request resulted in an error.
kInetToolErrDlAttach
               Internal communications stack configuration error.
kInetToolErrBind
               Internal communications stack configuration error.
kInetToolErrOpenLink
               Internal communications stack configuration error.
kInetToolErrUnlink
               Internal communications stack configuration error.
kInetToolErrOutOfPhase
               Internal communications stack configuration error (the
               stack layers are out of sync).
kInetToolErrAddRoute
               Internal communications stack configuration error.
kInetToolErrListen
               Internal communications stack configuration error.



Newton Internet Enabler Interface Reference                        1-37
```

<!-- page 1-38 (pdf page 50) -->
```text
       kInetToolErrLinkNotOpened
                      Internal communications stack configuration error.
       kInetToolErrDriverNotOpened
                      Internal communications stack configuration error.
       kInetToolErrStreamNotOpened
                      Internal communications stack configuration error.
       kInetToolErrBindReqFailed
                      The bind request failed.
       kInetToolErrConnResReqFailed
                      Internal communications stack configuration error.

       Application-related Errors                                                     1
       This section describes the Inet errors that are related to your application.

       Note
       Some of the errors in this section are internal
       communications stack configuration or operation errors. If
       you receive one of these errors, please contact the Newton
       Developer Technical Support team. ◆

       constant kInetToolErrMemAlloc                                   := -60023;
       constant kInetToolErrMsgType                                    := -60024;
       constant kInetToolErrNoDevice                                   := -60025;
       constant kInetToolErrIllegalOpenOnStream                        := -60026;
       constant kInetToolErrReqInInvalidState                          := -60027;
       constant kInetToolErrPrimitiveTooSmall                          := -60028;
       constant kInetToolErrPrimitiveOutOfRange                        := -60029;
       constant kInetToolErrPrimitiveOnInvalidStr                      := -60030;
       constant kInetToolErrMessageTooLong                             := -60031;
       constant kInetToolErrNetworkAlreadyActive                       := -60032;
       constant kInetToolErrNetworkNumberInvalid                       := -60033;
       constant kInetToolErrUnsupportedIoctl                           := -60034;
       constant kInetToolErrStreamAlreadyAttached                      := -60035;
       constant kInetToolErrUnknownMuxIndex                            := -60036;



1-38   Newton Internet Enabler Interface Reference
```

<!-- page 1-39 (pdf page 51) -->
```text
constant kInetToolErrNetworkIsInactive        := -60037;
constant kInetToolErrBogusConnection          := -60038;
constant kInetToolErrInvalidBillingMode       := -60039;
constant kInetToolErrNoTrigSelectedInAlarm    := -60040;
constant kInetToolErrInvalidTrigSize          := -60041;
constant kInetToolErrInvalidConnectionRef     := -60042;
constant kInetToolErrIlegalMdataInPrim        := -60043;
constant kInetToolErrMissingMdataInPrim       := -60044;
constant kInetToolErrInvalidSegmentedPrim     := -60045;
constant kInetToolErrInvalidNPIVersion        := -60046;
constant kInetToolErrInvalidAddress           := -60047;
constant kInetToolErrOutOfTCPPortNumbers      := -60048;
constant kInetToolErrSocketInUse              := -60049;
constant kInetToolErrReservedPortNumber       := -60050;
constant kInetToolErrExpDataNotSupported      := -60051;




Newton Internet Enabler Interface Reference            1-39
```

<!-- page 1-40 (pdf page 52) -->
```text
       Constant descriptions
       kInetToolErrMemAlloc
                      Requested memory could not be allocated.
       kInetToolErrMsgType
                      Internal communications stack configuration error.
       kInetToolErrNoDevice
                      Internal communications stack configuration error: no
                      stream available.
       kInetToolErrIllegalOpenOnStream
                      Internal communications stack configuration error.
       kInetToolErrReqInInvalidState
                      Internal communications stack configuration error.
       kInetToolErrPrimitiveTooSmall
                      Internal communications stack configuration error.
       kInetToolErrPrimitiveOutOfRange)
                      Internal communications stack configuration error.
       kInetToolErrPrimitiveOnInvalidStr
                      Internal communications stack configuration error.
       kInetToolErrMessageTooLong
                      Internal communications stack configuration error.
       kInetToolErrNetworkAlreadyActive
                      Internal communications stack configuration error.
       kInetToolErrNetworkNumberInvalid
                      Internal communications stack configuration error.
       kInetToolErrUnsupportedIoctl
                      Internal communications stack configuration error.
       kInetToolErrStreamAlreadyAttached
                      Internal communications stack configuration error.
       kInetToolErrUnknownMuxIndex
                      Internal communications stack configuration error.
       kInetToolErrNetworkIsInactive
                      Internal communications stack configuration error.
       kInetToolErrBogusConnection
                      Internal communications stack configuration error.



1-40   Newton Internet Enabler Interface Reference
```

<!-- page 1-41 (pdf page 53) -->
```text
kInetToolErrInvalidBillingMode
               Internal communications stack configuration error.
kInetToolErrNoTrigSelectedInAlarm
               Internal communications stack configuration error.
kInetToolErrInvalidTrigSize
               Internal communications stack configuration error.
kInetToolErrInvalidConnectionRef
               Internal communications stack configuration error.
kInetToolErrIlegalMdataInPrim
               Internal communications stack configuration error.
kInetToolErrMissingMdataInPrim
               Internal communications stack configuration error.
kInetToolErrInvalidSegmentedPrim
               Internal communications stack configuration error.
kInetToolErrInvalidNPIVersion
               Internal communications stack configuration error.
kInetToolErrInvalidAddress
               Internal communications stack configuration error.
kInetToolErrOutOfTCPPortNumberss
               Internal communications stack configuration error.
kInetToolErrSocketInUse
               Internal communications stack configuration error.
kInetToolErrReservedPortNumber
               Internal communications stack configuration error.
kInetToolErrExpDataNotSupported
               Internal communications stack configuration error.

UDP Errors                                                                      1
This section describes the UDP-related errors that the built-in Inet tool can
generate.




Newton Internet Enabler Interface Reference                                 1-41
```

<!-- page 1-42 (pdf page 54) -->
```text
       Note
       Some of the errors in this section are internal
       communications stack configuration or operation errors. If
       you receive one of these errors, please contact the Newton
       Developer Technical Support team. ◆

       constant kInetToolErrRedundentRequest                           := -60052;
       constant kInetToolErrUnexpectedDLPrim                           := -60053;
       constant kInetToolErrUnexpectedTPIPrim                          := -60054;
       constant kInetToolErrUnexpectedNPIPrim                          := -60055;
       constant kInetToolErrUnknownTPIErrorCode                        := -60056;

       Constant descriptions
       kInetToolErrRedundentRequest
                      Internal communications stack configuration error.
       kInetToolErrUnexpectedDLPrim
                      Internal communications stack configuration error.
       kInetToolErrUnexpectedTPIPrim
                      Internal communications stack configuration error.
       kInetToolErrUnexpectedNPIPrim
                      Internal communications stack configuration error.
       kInetToolErrUnknownTPIErrorCode
                      Internal communications stack configuration error.

       Inet Tool-Specific Errors                                                      1
       This section describes the errors that relate to the Inet tool disconnecting
       unexpectedly.

       constant kInetErrStreamInoperative                              := -60057;
       constant kInetErrUnexpectedMgmtEvent                            := -60058;




1-42   Newton Internet Enabler Interface Reference
```

<!-- page 1-43 (pdf page 55) -->
```text
Constant descriptions
kInetErrStreamInoperative
               The communications connection shut down due to a
               fatal error.
kInetErrUnexpectedMgmtEvent
               The communications connection shut down due to an
               internal error.

PPP Internal Errors                                                1
This section describes the internal PPP errors.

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


Newton Internet Enabler Interface Reference                    1-43
```

<!-- page 1-44 (pdf page 56) -->
```text
                                                    := -60076;
       constant kInetErrConnLossFromMaxLocalInitAuthFail
                                                    := -60077;
       constant kInetErrConnLossFromMngmntDeactivation:= -60078;
       constant kInetErrConnLossFromNoIpAddr        := -60079;

       constant kInetToolErrDataLinkLevel            := -60080;
       constant kInetToolErrSubsBind                 := -60081;
       constant kInetToolErrNetDeActivateReq         := -60082;
       constant kInetToolErrNetworkLevel             := -60083;




1-44   Newton Internet Enabler Interface Reference
```

<!-- page 1-45 (pdf page 57) -->
```text
Constant descriptions
kInetErrLinkActivationNotConfirmed
               Link activation not confirmed.
kInetErrLinkDeactivationNotConfirmed
               Link deactivation not confirmed.
kInetErrLinkTerminateAckNotReceived
               Termination acknowledgment not received.
kInetErrNetworkDifferentFromTheReq
               Illegal value fo internal network parameter.
kInetErrConnLossFromTerminateReq
               The connection was lost due to a terminate request.
kInetErrConnLossFromConfigureRequest
               The connection was lost due to a configuration request.
kInetErrConnLossFromConfigureReject
               The connection was lost due to a configuration rejection.
kInetErrConnLossFromConfigureAck
               The connection was lost due to a configuration
               acknowledgment.
kInetErrConnLossFromConfigureNack
               The connection was lost due to a configuration NACK.
kInetErrConnLossFromCodeReject
               The connection was lost due to a code rejection.
kInetErrConnLossFromMaxSetUpAttempts
               The connection was lost due to exceeding the maximum
               number of setup attempts.
kInetErrConnLossFromMandatoryFrameSize
               The connection was lost due to not meeting the
               mandatory frame size.
kInetErrConnLossFromMandatoryAuthRej
               The connection was lost due to the rejection of a
               mandatory authentication option configuration request.
kInetErrConnLossFromRemoteInitAuthFail
               The connection was lost due to a failure of the
               authentication initiated by the remote host.
kInetErrConnLossFromLocalInitAuthFail



Newton Internet Enabler Interface Reference                         1-45
```
