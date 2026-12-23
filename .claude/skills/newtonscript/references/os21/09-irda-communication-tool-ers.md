# Newton OS 2.1 Engineering Documents, Chapter 9: IrDA Communication Tool ERS

> Source: Newton OS 2.1 Engineering Documents (Apple, preliminary draft, Oct 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 9-1]
This ERS describes the new IrDA communications tool built into the Newton
2.1 OS.
Overview 9
The IrDA Tool is a comm tool implementation of the Infrared Data
Association's standard for infrared communication. The IrDA standard
consists of a hardware serial infrared interface specification (SIR), a link
access protocol specification (IrLAP), a link management multiplexer
protocol specification (IrLMP) and a transport protocol specification
(IrTinyTP). The IrDA tool implements the IrLMP and IrLAP protocols and
communicates with a serial driver that implements the SIR protocol. The
IrDA transport protocol is not a component of the IrDA tool as it was not
necessary to satisfy marketing requirements (HP IrDA printers do not
require it). Future versions of the IrDA tool may include IrTinyTP, IrComm
and other components.

[p. 9-2]
The IrDA tool is a minimal implementation of IrLAP and IrLMP supporting
both primary (for printing) and secondary (for connection) roles. Initial uses
anticipated for the IrDA tool include printing, connection and beaming.
Printer drivers interface to the IrDA tool in the same way as the serial tool
with the additional requirement that the destination printer must be
specified with the TCMOIrDAConnectionInfo option, specifying "IrLPT" as
the peer class name.
Connection (NBU/NCU and possibly NTK) also interfaces to the IrDA tool
in the same way as the serial tool with the additional requirement of either
identifying the Newton device (for the listen case) or identifying the host
Mac/PC (for the connect case) with the TCMOIrDAConnectionInfo option.
Beaming is more complicated than printing or connection because the
architecture needs to support communication with another IrDA equipped
Newton device (MessagePad 2000 or eMate 300), with a SharpIR equipped
Newton (MessagePad 100/110/120/130) or with a Sharp Wizard. There
needs to be a way to distinguish the capabilities (beaming-wise) of the
Newton to communicate with and start the appropriate SharpIR or IrDA tool.
Beaming auto-detection is done using the ProbeIR tool. For connecting, both
protocols (SharpIR/IrDA) are tried, alternating between each. For listening,
the infrared serial tool is opened in a mode that can detect either the Newton
/ Sharp Wizard protocol or the IrDA protocol. If either protocol is received
then the appropriate tool is started.
Terminology 9
A lot of definitions and IrDA level details can be found in the IrLMP and
IrLAP specification documents.
Here is a quick list/description of the IrDA protocol levels defined to date.

[p. 9-3]
If you need more details, get the specs from the IrDA FTP/Web sites.
SIR (Serial IR), hardware protocol for 9600 - 115.2k data
transmission.
FIR (Fast serial IR), hw protocol for 115.2k - 4m data
transmission.
IrLAP (Link Access Protocol). Built on top of SIR and/or FIR.
IrLMP (Link Mgmt Protocol) - Multiplexor, Name Server,
Endpoints. Built on IrLMP.
IrTP (Transport) - Obsoleted by IrDA committee 10/95.
TinyTP (Transport) - Simplified version of IrTP. Built on IrLMP.
IrComm 3-wire/9-wire serial/parallel-like interface. Built on
TinyTP.
IrTA Terminal Adapter. Built on IrComm.
IrOBEX Object exchange protocol/API. Built on either IrComm
or IrLMP.
The only pieces that will be supported in the first implementation of the
IrDA tool are: SIR, IrLAP and IrLMP. This is the minimum required set to be
IrDA compliant.
User Interface 9
Here are the parts of the Newton system that will make use of IrDA:
■ Beaming. A user may beam to a Sharp-IR or IrDA-IR Newton. No user
interface changes are required.
■ Connection. Although the receiving end (a Macintosh or Windows-based
PC) also needs to support communicating over IrDA.
■ Printing. An IrDA capable print driver can be installed and chosen from
"Choose other printer" item of the "printer" pop-up. The print driver
interfaces to IrDA in a similar way that it interfaces to serial, with the
exception that it must specify some options (see Developer API). A
built-in IrDA printer driver for HP printers (using HPL protocol) has been
added to Newton 2.1 OS.

[p. 9-4]
Using the IrDA Tool 9
Clients of the IrDA tool access it using the Endpoint Interface. The IrDA tool
service identifier is "irda". Most clients use CMGetEndpoint to open an
Endpoint with the IrDA tool (printer drivers, beamer). NewtonScript
applications open an Endpoint using the following option.
fEndpointConfigOptions :=
[
{
label:"irda",
type: 'service,
opCode:opSetRequired,
result:nil,
},
];
Establishing a connection with an IrDA device is a multi-staged process. The
following describes each stage and the option(s) associated with that stage.
It should be noted that all IrDA options are evaluated at connect/listen time
only. For convenience to developers, the options may be specified earlier at
open or bind time, at connect/listen time, or even after a connect/listen has
been established, but they will only be processed (evaluated) at connect/
listen time. Once the connection has been established, you must disconnect
and reconnect to change the connect/listen options.
Here is an example NewtonScript option array that specifies the options
used with either a connect or listen request. Note that some fields of some
options apply only to connect while other fields apply only to listen. They
will be noted below.
Typically the only option that needs to be supplied is the ConnectionInfo
option ("irci") to either identify your Newton device or to identify the device
that you are connecting to. And even this option may be omitted if two
Newton devices are communicating peer to peer, since they both use the
default connection names.
fEndpointConnectOptions :=

[p. 9-5]
[
{
label:"irdi",// IrDA discovery information
type: 'option,
opCode:opSetRequired,
result:nil,
form: 'template,
data:
{
arglist:
[
8,
kSvcHintPDAPalmtop,
kSvcInfoHintPrinter,
0,
1,
],
typelist:
[
kStruct,
kULong,// num probe slots, default: 8
kULong,// my service hint, default: PDA
kULong,// service hint mask
kULong,// returned devAddr of peer device
kULong,// use standard media busy check?
],
},
},
{
label:"irci",// IrDA connect info
type: 'option,
opCode:opSetRequired,
result:nil,
form: 'template,
data:
{
arglist:
[
0,
0,
4, // i.e. strlen("Test")
5, // i.e. strlen("IrLPT")

[p. 9-6]
"Test",
"IrLPT",
],
typelist:
[
kStruct,
kULong,// my lsap id, default: 0
kULong,// peer lsap id, default: 0
kULong,// my name length, def: 1
kULong,// peer name length, def: 1
[kArray, kChar, 0],// my name, def: "X"
[kArray, kChar, 0],// peer name, def: "X"
],
},
},
{
label:"sbps",// serial bit rate
type: 'option,
opCode:opSetRequired,
result:nil,
form: 'template,
data:
{
arglist:
[
115200,
],
typelist:
[
kStruct,
kULong,// max negotiate speed, def: 115.2k
],
},
},
{
label:"irrb",// IrDA recv buffers info
type: 'option,
opCode:opSetRequired,
result:nil,
form: 'template,
data:
{

[p. 9-7]
arglist:
[
2048,
1,
],
typelist:
[
kStruct,
kULong,// size of ea recv buf, def: 512
kULong,// num recv bufs used, def: 1
],
},
},
{
label:"irld",// IrDA link disconnect threshold
type: 'option,
opCode:opSetRequired,
result:nil,
form: 'template,
data:
{
arglist:
[
8,
],
typelist:
[
kStruct,
kULong,// Time before disc, def: 40 secs
],
},
},
];
If the above example option is used to connect, the Newton limits discovered
devices to printers, and connects to the IrDA device with the class name
"IrLPT". The Newton will communicate (up to) 115.2k bps, and will receive

[p. 9-8]
data using one 2k buffer. If there is no activity from the peer device, then the
Newton will disconnect after 8 seconds.
Likewise, if the above example option is used to listen, the Newton
advertises itself as a "PDA" with the class name "Test". The Newton will
communicate (up to) 115.2k bps, and will receive data using one 2k buffer. If
there is no activity from the peer device, then the Newton will disconnect
after 8 seconds.
IrDA Tool Options 9
This section describes the IrDA communication tool options in detail.
Discovery Option 9
The first stage of the connection process is the Discovery Phase. This stage
probes and accumulates a list of other IrDA devices within beaming range of
the Newton. Each device is loosely identified by a service hints field (PDA/
Computer/Printer/etc) and a device nickname. The TCMOIrDADiscovery
option is used to specify which device to use and also how the Newton
should appear to other devices that probe the Newton.
class TCMOIrDADiscovery : public TOption
{
public:
TCMOIrDADiscovery();
ULong fProbeSlots;
ULong fMyServiceHints;
ULong fPeerServiceHints;
ULong fPeerDevAddr;
ULong fMediaBusyCheck;
};
The field fProbeSlots is used to specify the number of "slots" used during
probing. The valid choices are 1, 6, 8 and 12. The default is 8.

[p. 9-9]
The fields fMyServiceHints and fPeerServiceHints are used to specify the
category of device that you wish to discover (or specify the category of
device you wish to be discovered as). Here are the possible service hints
known to date (see latest IrDA specs for newer definitions).
#define kSvcHintPnPCompatible 0x00000001
#define kSvcHintPDAPalmtop 0x00000002
#define kSvcHintComputer 0x00000004
#define kSvcHintPrinter 0x00000008
#define kSvcHintModem 0x00000010
#define kSvcHintFAX 0x00000020
#define kSvcHintLanAccess 0x00000040
#define kSvcHintTelephony 0x00000100
#define kSvcHintFileServer 0x00000200
Note that the service hints can be bit-OR'd together to create the field. The
default for fMyServiceHints is kSvcHintPDAPalmtop and the default for
fPeerServiceHints is 0xFFFFFFFF (accept any device during discovery
phase).
The client can specify whatever it wishes for fMyServiceHints, but the
value kSvcHintPDAPalmtop will be OR'd in by the IrDA comm tool.
The field fMediaBusyCheck is used to disable the 600ms delay before
discovery begins. The default is true and is highly recommended to be left
that way. If you are using a sender/receiver model (like Newton beaming)
then you may want to set this field to nil. But beware, for this invalidates
IrDA complicancy with other IrDA devices.
The field fPeerDevAddr returns the address of the discovered device. And
the field fPeerServiceHints returns the service hints reported by the
discovered device. These can be retrieved using a get option.
Note that the device nickname always sent out is "Newton" and there is no
method to retrieve the device nickname of the discovered device. If more
than one qualified device is discovered, then the first device will be used.
Note
Fields used by connect are fProbeSlots,
fPeerServiceHints and fMediaBusyCheck. Fields used by
listen are fMyServiceHints. ◆

[p. 9-10]
Connection Info Option 9
The next stage of the connection process involves a name lookup of the
service to use, or registry of the service provided. The
TCMOIrDAConnectionInfo option is used to specify this information.
class TCMOIrDAConnectionInfo : public TOption
{
public:
TCMOIrDAConnectionInfo();
ULong fMyLSAPId;
ULong fPeerLSAPId;
ULong fMyNameLength;
ULong fPeerNameLength;
UChar fClassNames[61];
};
The field fMyLSAPId may be set to 0 and the IrDA comm tool chooses a
random LSAP id (between 1 and 31) or fMyLSAPId may be a specific value
from 1 to 31. The only reason to use a specific value would be to advertise
your service by number vs by name—and that is not recommended per IrDA
standards. (But the option is left available in case your application needs to
communicate with a dumb desktop IrDA application.)
The field fPeerLSAPId may be set to 0 to do the service lookup by name or
may be any other value from 1 to 111 (1 to 0x6f). If the value is non-zero,
then the name lookup phase is skipped and connection is made using an
LSAP id with that value. But, as noted above, per IrDA standards, services
should be identified and looked up by name, not number. (But if you need to
communicate with a dumb desktop IrDA application that only supports
access by LSAP id (no name look up) then you will be able to.)
The fields fMyNameLength and fClassNames are used to identify the service
provided by the Newton. The name is stored at fClassNames[0].
The fields fPeerNameLength and fClassNames are used to identify the
service provided by the peer device. The name is stored at
fClassNames[(fMyNameLength + 3) & ~4]. In other words, the name is
stored on a 4 byte boundary (a NewtonScript compatibility requirement).
Don't worry NewtonScript programmers—this is done automatically for you.

[p. 9-11]
Note
Fields used by connect are fPeerLSAPId, fPeerNameLength
and fClassNames. Fields used by listen are fMyLSAPId,
fMyNameLength and fClassNames. ◆
Serial Bit Rate Option 9
The final stage of the connection process is to make a connection. At this
point a negotiation phase takes place between the Newton and the other
IrDA device. The negotiation parameters are baud rate, data size (receive
buffer size), window size (number of receive buffers), and link disconnect
time.
The TCMOSerialBitRate and the following two options
(TCMOIrDAReceiveBuffers and TCMOIrDALinkDisconnect) are used to
define these negotiation parameters.
class TCMOSerialBitRate : public TOption
{
public:
TCMOSerialBitRate();
BitRatefBitsPerSecond;
};
The field fBitsPerSecond specifies the maximum speed that the Newton is
willing to communicate at. The default is 115200, which is the maximum
possible on the Newton. Here are the other choices:
#define k9600bps 9600
#define k19200bps 19200
#define k38400bps 38400
#define k57600bps 57600
#define k115200bps 115200
For convenience and future compatibility, the known higher FIR speeds
defined for IrDA of 576000, 1152000 and 4000000 will be accepted but treated
as k115200bps (the highest possible speed currently supported by the
hardware).

[p. 9-12]
Receive Buffers Option 9
class TCMOIrDAReceiveBuffers : public TOption
{
public:
TCMOIrDAReceiveBuffers();
ULong fSize;
ULong fCount;
};
The field fSize specifies the size of the receive buffer(s) used by the IrDA
driver. The default is 512 bytes. Valid choices are 64, 128, 256, 512, 1024 and
2048.
The field fCount specifies the number of receive buffers used by the IrDA
comm tool (window size in IrDA-speak). The default is 1. Valid choices
range from 1 to 7.
Note that you may request a large buffer (and/or a large number of buffers),
but the actual size of buffer and number of buffers may be less if the
negotiated speed is less than the maximum that you request.
Link Disconnect Option 9
class TCMOIrDALinkDisconnect : public TOption
{
public:
TCMOIrDALinkDisconnect();
ULong fTimeout;
};
The field fTimeout specifies the time (in seconds) before communication is
terminated, if no activity is received from the peer device. Proper
communication protocol between IrDA devices is to either send data or a
"ready to receive" packet every 500ms (minimum). If no such activity is
detected for fTimeout seconds, then the IrDA comm tool is disconnected.
The default value is 40. Valid choices are 3, 8, 12, 16, 20, 25, 30 and 40.

[p. 9-13]
Note that after 3 seconds of non-activity a disconnect warning event is sent
from the IrDA comm tool.
// Event codes used by system
#define kEventToolSpecific1
#define kEventDisconnect2
#define kEventRelease3
// IrDATool specific event data
#define kDisconnectWarningEvent1// no resp for 3+ secs
Note
All of the negotiation option fields are used by both connect
and listen. ◆
Connect User Data Option 9
There is a rarely used option that may be needed for comm tools that wish to
build upon the base IrDA comm tool. This is the
TCMOIrDAConnectUserData option, which is used during connect time to
send/receive "out of band" data. See IrDA documentation to get an idea of
how this would be used (specifically IrTinyTP and IrComm).
class TCMOIrDAConnectUserData : public TOption
{
public:
TCMOIrDAConnectUserData();
ULong fDataLength;
UChar fData[60];
};
The fields fDataLength and fData used together describe data to be sent/
received during connect/listen.
The option TCMOIrDAConnectAttrName is intended for comm tools (built
upon the IrDA comm tool) that are implementing higher layers of the IrDA
stack (IrComm for example) and want to register their LSAP ids with a
different attribute name. This option defines the IAS attribute string for the
LSAP selector that is registered or looked up by the comm tool. The default

[p. 9-14]
value for the IrDA comm tool (which is implemented at the IrLMP level) is
"IrDA:IrLMP:LsapSel". For example, a comm tool that implements TinyTP
would supply a value of "IrDA:TinyTP:LsapSel", per the TinyTP spec.
class TCMOIrDAConnectAttrName : public TOption
{
public:
TCMOIrDAConnectAttrName();
ULong fNameLength;
UChar fName[60];
};
The fields fNameLength and fName used together describe the LSAP id
attribute name registered for listen/connect or looked up for connect.
Getting IrDa Tool Information 9
After a connection has been made, you may want to know various results of
the connection. Such as, what speed am I communicating, etc. The
following NewtonScript option can be used with the endpoint Option
method to get this information. The fields are described in the previous
sections.
local connectedOptions :=
[
{
label:"irdi",// IrDA discovery information
type: 'option,
opCode:opGetCurrent,
result:nil,
form: 'template,
data:
{
arglist:
[
0,
0,
0, // service hints of discovered dev
0, // dev addr of discovered device

[p. 9-15]
0,
],
typelist:
[
kStruct,
kULong,// num probe slots, def:8
kULong,// my service hint, default: PDA
kULong,// service hint mask
kULong,// returned devAddr of peer device
kULong,// use standard media busy check?
],
},
},
{
label:"sbps",// serial bit rate
type: 'option,
opCode:opGetCurrent,
result:nil,
form: 'template,
data:
{
arglist:
[
0, // negotiated speed
],
typelist:
[
kStruct,
kULong,// max negotiate speed, def: 115.2k
],
},
},
{
label:"irrb",// IrDA recv buffers info
type: 'option,
opCode:opGetCurrent,
result:nil,
form: 'template,
data:
{
arglist:
[

[p. 9-16]
0, // negotiated buffer size
0, // negotiated max buffers in use
],
typelist:
[
kStruct,
kULong,// size of ea recv buf, def: 512
kULong,// num recv bufs used, def: 1
],
},
},
{
label:"irld",// IrDA link disconnect threshold
type: 'option,
opCode:opGetCurrent,
result:nil,
form: 'template,
data:
{
arglist:
[
0, // negotiated disconnect timeout
],
typelist:
[
kStruct,
kULong,// Time before disc, def: 40 secs
],
},
},
{
label:"irco",// "SlowIR" connect info
type: 'option,
opCode:opGetCurrent,
result:nil,
form: 'template,
data:
{
arglist:
[
0, // connectOptions results
],

[p. 9-17]
typelist:
[
kStruct,
kULong,// How did we connect?
],
},
},
];
Slow IR Connect Option 9
A note about the last option in the example above. Typically, one comm tool
listens while the other connects. But, IrDA has the capability to connect if
both devices are connecting (called symmetric connections here). Both
connect and listen options must be specified for this to work and they both
need to have and look for the same class names. But, after the connection is
established, one of the two devices has (invisibly to the comm tool client)
taken the role of the listener. The return value from the last option above lets
you know if you are the connecter or the "listener".
class TCMOSlowIRConnect : public TOption
{
public:
TCMOSlowIRConnect();
ULong connectOptions;// connect-time options.
};
#defineirActiveConnection(0x02)
If the flag irActiveConnection is set in connectOptions, then comm tool
takes role of connecter. If flag is not set then comm tool takes role of listener.

[p. 9-18]
Note
SlowIR required passing the TCMOSlowIRConnect option
with irSymmetricConnect set in connectOptions to
request "symmetric connecting." But, IrDA does not—the
concept is part of IrDA. And a more important note: Don't
confuse the old SlowIR TCMOSlowIRConnect option and the
new IrDA TCMOIrDAConnectInfo option. They are two
completely different things. ◆
IrDA Statistics Option 9
At any time, you may want to know the status of the connection, in terms of
error/retry rates. The following Newton Script option can be used with the
endpoint Option method to get this information.
local statsOption :=
[
{
label:"irst",// IrDA/(slowIR) stats info
type: 'option,
opCode:opGetCurrent,
result:nil,
form: 'template,
data:
{
arglist:
[
0, // Packets received
0, // CRC errors detected
0, // Packets sent out
0, // Retries
0,
0, // Serial errors detected
0, // Protocol errors
],
typelist:
[
kStruct,
kULong,
kULong,

[p. 9-19]
kULong,
kULong,
kULong,
kULong,
kULong,
],
},
},
];

[p. 9-20]
