# Newton Programmer's Guide 2.0, Chapter 24: Built-in Communications Tools

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 24-1]
This chapter describes the built-in communications tools provided in Newton
system software 2.0. The following tools are built into the system:
■ Serial
■ Modem
■ Infrared
■ AppleTalk
These communications tools are accessed and used through the Endpoint interface.
This chapter provides an introduction to each tool and the options that you use with
each. For detailed descriptions of the options, see “Built-in Communications Tools
Reference” (page 21-1) in Newton Programmer’s Reference.
For basic information on using communications endpoints, see “Endpoint
Interface” (page 23-1).
Serial Tool 24
Three varieties of the serial tool are built into Newton system software:
■ a standard asynchronous serial tool
■ a standard asynchronous serial tool with Microcom Networking Protocol (MNP)
compression
■ a framed asynchronous serial tool
These serial tool varieties are described in the following three subsections.
Standard Asynchronous Serial Tool 24
You use the standard asynchronous serial communications tool to perform
standard, asynchronous communications, including sending and receiving data.

[p. 24-2]
The following is an example of how to create an endpoint that uses the standard
asynchronous serial tool:
myAsyncEP := {_proto:protoBasicEndpoint};
myOptions := [
{ label: kCMSAsyncSerial,
 type: 'service,
 opCode: opSetRequired } ];
returnedOptions:= myAsyncEP:Instantiate(myAsyncEP,
myOptions);
Table 24-1 summarizes the standard serial options. Each of these options is
described in detail in “Options for the Standard Asynchronous Serial Tool”
(page 21-2) in Newton Programmer’s Referencee.
Table 24-1 Summary of serial options
Label Value Use when Description
kCMOSerialHWChipLoc "schp" Before or at
binding
Sets which serial
hardware to use.
kCMOSerialChipSpec "sers" Before or at
binding
Sets which serial
hardware to use and
returns information
about the serial
hardware.
kCMOSerialCircuitControl "sctl" After connecting Controls usage of the
serial interface lines.
kCMOSerialBuffers "sbuf" Before or at
binding
Sets the size of the
input and output
buffers.
kCMOSerialIOParms "siop" Any time Sets the bps rate, stop
bits, data bits, and
parity options.
kCMOSerialBitRate "sbps " Any time Changes the bps rate.
kCMOOutputFlowControlParms "oflc" Any time Sets output flow
control parameters.
kCMOInputFlowControlParms "iflc" Any time Sets input flow
control parameters.
continued

[p. 24-3]
You can get or set most of the standard serial options in the endpoint method that
established the state, as shown in Table 24-1. You set the endpoint options by passing
an argument to the communications tool when calling one of the endpoint methods
such as Instantiate, Bind, and Connect. For example, when you pass an
option to the Bind method, the system sets the option and then does the binding.
Many of the communications options can only be used when the communications
tool is in a certain state. For example, the first option in Table 24-1,
kCMOSerialHWChipLoc, can only be used after the endpoint has been instantiated
and before the binding is made. That means you could use it in the Instantiate
and Bind methods, but not in the Connect method.
All of these options have default values, so you may not need to use an option if
the default values provide the behavior you want. However, the default values do
not apply partially. This means that if you do use an option, you must specify a
value for each field within it.
kCMOSerialBreak "sbrk" After connecting Sends a break.
kCMOSerialDiscard "sdsc" After connecting Discards data in input
and/or output buffer.
kCMOSerialEventEnables "sevt" Any time Configures the serial
tool to complete an
endpoint event on
particular state
changes.
kCMOSerialBytesAvailable "sbav" After connecting Read-only option
returns the number of
bytes available in the
input buffer.
kCMOSerialIOStats "sios" After connecting Read-only option
reports statistics from
the current serial
connection.
kHMOSerExtClockDivide "cdiv" After binding Used only with an
external clock to set
the clock divide factor.
Table 24-1 Summary of serial options (continued)
Label Value Use when Description

[p. 24-4]
Serial Tool with MNP Compression 24
The asynchronous serial communications tool with MNP compression works
just like a standard asynchronous serial endpoint, except that it uses MNP data
compression.
The following is an example that shows how to create an endpoint that uses the
serial tool with MNP compression:
myMnpEP := {_proto:protoBasicEndpoint};
myOptions := [
{ label: kCMSMNPID,
 type: 'service,
 opCode: opSetRequired } ];
returnedOptions:= myMnpEP:Instantiate(myMnpEP,
myOptions);
The serial tool with MNP endpoint uses all of the standard serial options, as well as
two MNP options, which are summarized in Table 24-2. These options are
described in detail in “Options for the Serial Tool with MNP Compression”
(page 21-27) in Newton Programmer’s Reference.
Framed Asynchronous Serial Tool 24
The framed asynchronous serial communications tool is a superset of the standard
asynchronous serial communications tool. This tool supports the sending and
receiving of framed data. If you use this tool and do not specify framing for a send
or receive operation, the framed asynchronous serial tool works exactly like the
standard asynchronous serial tool.
When you use framing for input, the framed asynchronous serial tool discards
characters until a start of frame sequence is detected and terminates input with an
end-of-file (EOF) indication when the end-of-frame sequence is detected. The tool
reports an error is if a CRC error is detected.
When you use framing for output, the data is prefixed with the start-of-frame
sequence. The end-of frame-sequence and the calculated CRC are sent at the end of
the data. The escape character is used for data transparency during framed operations.
Table 24-2 Summary of serial tool with MNP options
Label Value Use when Description
kCMOMNPCompression "mnpc" Before connecting Sets the data compression type.
kCMOMNPDataRate "eter" Any time Configures internal MNP timers.

[p. 24-5]
An endpoint can include kPacket, kEOP, and kMore flags to control the sending
and receiving of framed (packetized) data with the framed asynchronous serial
tool. For more information on these flags, see “Sending Data” (page 23-11).
The following is an example that shows how to create an endpoint that uses the
framed asynchronous serial tool:
myFramedEP := {_proto:protoBasicEndpoint};
myOptions := [
{ label: kCMSFramedAsyncSerial,
 type: 'service,
 opCode: opSetRequired } ];
returnedOptions:= myFramedEP:Instantiate(myFramedEP,
myOptions);
The framed asynchronous serial tool uses the standard asynchronous serial tool
options, as well as two framing options, which are summarized in Table 24-3.
These options are described in detail in “Options for the Framed Asynchronous
Serial Tool” (page 21-29) in Newton Programmer’s Reference.
The default settings for the kCMOFramingParms option implement BSC framing,
as shown in Figure 24-1.
Figure 24-1 Default serial framing
Each packet is framed at the beginning by the 3-character SYN-DLE-STX header.
The packet data follows; if a DLE (escape character) occurs in the data stream,
Table 24-3 Summary of framed serial options
Label Value Use when Description
kCMOFramingParms "fram" Any time Configures data framing parameters.
kCMOFramedAsyncStats "frst" Any time Read-only option returns the number
of bytes discarded while looking for
a valid header.
Octet 1
SYN

Flag

0001011
DLE

Flag

0001000
STX

Flag

0000001
Message . . . DLE

Flag

0001000
ETX

Flag

0000001
Frame

Check

Sequence
2 3 . . . . . . . . . . . . . . . . . . N-3 N-2 N-1 N

[p. 24-6]
both that character and an additional DLE character are sent; conversely, two
consecutive DLE characters on input are turned into a single DLE data byte. The
packet is framed at the end by the 2-character DLE-ETX trailer. Finally, a
2-character frame check sequence is appended. This frame check is initialized to
zero at the beginning, and calculated on just the data bytes and the final ETX
character, ignoring the header bytes, any inserted DLE characters, and the DLE
character in the trailer.
The frame trailer is sent when an output is done that specifies end of frame.
Conversely, on input, when a trailer is detected, the input is terminated with an
end of frame indication; if a CRC error is detected, kSerErr_CRCError is
returned instead.
Modem Tool 24
The modem communications tool includes built in support of V.42 and V.42bis.
The alternate error-correcting protocol in V.42, also known as MNP, is supported
(LAPM is not implemented). V.42bis data compression and MNP Class 5 data
compression are supported.
The following is an example of how to create an endpoint that uses the built-in
modem communications tool:
myModemEP := {_proto:protoBasicEndpoint};
myOptions := [
{ label: kCMSModemID,
 type: 'service,
 opCode: opSetRequired } ];
results := myModemEP:Instantiate(myModemEP, myOptions);
Table 24-4 summarizes the modem options you can use to configure the modem
communications tool. These options are described in detail in “Options for the
Modem Tool” (page 21-31) in Newton Programmer’s Reference.

[p. 24-7]
Table 24-4 Summary of modem options
Label Value Use When Description
kCMOModemPrefs "mpre" Any time Configures the modem
controller.
kCMOModemProfile "mpro" Any time Override modem setup
selected in preferences. Use
when instatiating.
kCMOModemECType "mecp" Any time Specifies the type of error
control protocol to be used in
the modem connection.
kCMOModemDialing "mdo" Any time Controls the parameters
associated with dialing.
kCMOModemConnectType "mcto" Any time Configures the modem
endpoint for the type of
connection desired (voice,
fax, data, or cellular data).
kCMOModemConnectSpeed "mspd" After
connecting
Read-only option indicating
modem-to-modem raw
connection speed.
kCMOModemFaxCapabilities "mfax" After bind,
before
connecting
Read-only option indicating
the fax service class
capabilities and modem
modulation capabilities.
kCMOModemFaxEnabledCaps "mfec" Any time Determines or sets which
fax and modem capabilities
are enabled.
This option is available
only for System Software
version 2.1 or later.
kCMOModemVoiceSupport "mvso" After bind,
before
connecting
Read-only option indicating if
the modem supports line
current sense (LCS).
kCMOMNPSpeedNegotiation "mnpn" Any time Sets MNP data rate speed.
kCMOMNPCompression "mnpc" Before
connecting
Sets the data compression
type.
kCMOMNPStatistics "mnps" After
connecting
Read-only option reporting
performance statistics from
the current MNP connection.

[p. 24-8]
Infrared Tool 24
You use the infrared (IR) communications tool to perform half-duplex infrared
communications. Since the infrared tool does not support full-duplex communications, you cannot activate an input specification and expect to output data.
The infrared tool supports packetized data, which means that an endpoint can
include kPacket, kEOP, and kMore flags to control sending and receiving framed
(packetized) data. For more information on these flags, see “Sending Data”
(page 23-11).
The following is an example of how to create an endpoint that uses the infrared
communications tool:
myIrEP := {_proto:protoBasicEndpoint};
myOptions := [
{ label: kCMSSlowIR,
 type: 'service,
 opCode: opSetRequired }
];
returnedoptions:= myIrEP:Instantiate(myIrEP, myOptions);
The infrared tool supports three options, which are summarized in Table 24-5.
These options are described in detail in “Options for the Infrared Tool”
(page 21-65) in Newton Programmer’s Reference.
Table 24-5 Summary of Infrared Options
Label Value Use when Description
kCMOSlowIRConnect “irco” When initiating,
connecting, or
listening
Controls how the
connection is made
kCMOSlowIRProtocolType “irpt” After connecting
or accepting
Read-only option returns
the protocol and speed of
the connection
kCMOSlowIRStats “irst” After connecting
or accepting
Read-only option returns
statistics about the data
received and sent

[p. 24-9]
The infrared tool uses the Sharp Infrared protocol. Because of the characteristics of
this protocol, Apple recommends setting sendFlags to kPacket and to kEOP
every time you send data. For more information on sendFlags see, “Sending
Data” (page 23-11).
If you don’t set sendFlags as recommended above, the tool only sends data after
it queues 512 bytes of data, which means that input scripts do not terminate as you
might expect. On the receiving side, the queuing means you terminate after every
output if you set useEOP to true. If you are using byteCount, you should set
useEOP to nil to trigger on byteCount instead of EOP. For more information on
useEOP and byteCount, see “Specifying Data Termination Conditions”
(page 23-14).
AppleTalk Tool 24
The AppleTalk tool enables access to the ADSP (Apple Data Stream Protocol
component of the AppleTalk protocol stack.
The following is an example of how to create an AppleTalk endpoint:
myATalkEP := {_proto:protoBasicEndpoint};
myOptions := [
{ label: kCMSAppleTalkID,
 type: 'service,
 opCode: opSetRequired
},
{ label: kCMSAppleTalkID,
 type: 'option,
 opCode: opSetRequired,
 data: { arglist: ["adsp"],// or KCMOAppleTalkADSP
typelist:[
'struct
['array, 'char, 4]
]
 }
},
{ label: kCMOEndpointName,
 type: 'option,
 opCode: opSetRequired,
 data: { arglist: [kADSPEndpoint],
typelist:[
'struct
['array, 'char, 0]
]

[p. 24-10]
 }
} ];
results := myATalkEP:Instantiate(myATalkEP, myOptions);
The AppleTalk tool options are summarized in Table 24-6. These options are
described in detail in “Options for the AppleTalk Tool” (page 21-71) in Newton
Programmer’s Reference.
Resource Arbitration Options 24
You can construct a communications tool to share its resources with other
communications tools. For example, you might need to use a hardware port that
other tools want to use. This section describes how you can implement resource
sharing in your communications tool.
The communications tool base provides a default implementation of resource
arbitration that uses two options to control the release of a tool’s resources:
■ The resource-passive claim option (kCMOPassiveClaim) has a Boolean
value that specifies whether or not a communications tool is claiming its
resources passively or actively. If this value is true, the communications tool is
Table 24-6 Summary of AppleTalk options
Label Value Use When Description
kCMARouteLabel “rout” When connecting
or listening
Sets an AppleTalk
NBP address.
kCMOAppleTalkBuffer “bsiz” When connecting,
listening, or
accepting
Sets the size of the
send, receive, and
attention buffers.
kCMOSerialBytesAvailable “sbav” After connecting Read-only option
returns the number of
bytes available in the
receive buffer.
kCMSAppleTalkID “atlk” For instantiation Specifies AppleTalk
tool type.
kCMOEndpointName “endp” For instantiation Specifies AppleTalk
endpoint. Must be used
as above.

[p. 24-11]
claiming its resources passively and will allow another tool to claim it. If this
value is nil, the communications tool is claiming its resources actively and will
not allow another tool to claim it.
■ The resource-passive state option (kCMOPassiveState) has a Boolean value
that specifies whether or not the current state of the communications tool
supports releasing resources. If this value is set, and kCMOPassiveClaim is
true, your communications tool is willing to relinquish use of its passively
claimed resources. If this value is nil, the communications tool is not willing to
relinquish use of its passively claimed resources.
Table 24-7 shows the resource arbitration options. These options are described in
detail in “Options for Resource Arbitration” (page 21-82) in Newton Programmer’s
Reference.
The following example demonstrates how to instruct a communications tool to
claim its resources passively. You must do this before binding the tool. By default
all tools are claimed actively.
{
label: kCMOPassiveClaim,
 type: 'option,
opCode: opSetRequired,
data: {
 arglist: [
true, // passively claim modem
],
typelist: [
kStruct,
kBoolean,
]
}
}
Table 24-7 Resource arbitration options
Label Value Use when Description
kCMOPassiveClaim "cpcm" Before bind Specifies whether your tool claims
resources actively or passively
kCMOPassiveState "cpst" Typically
on listen
Specifies whether your tool releases
resources

[p. 24-12]
The following example shows how to instruct a communications tool to allow its
resources to be claimed by another tool. For instance, you might send this option
with an arglist value of true if you are listening for an incoming connection.
The default for all tools is to be in an active state.
{
label: kCMOPassiveState,
type: 'option,
opCode: opSetRequired,
data: {
arglist: [
true, // passively claim modem
},
typelist: [
 kStruct,
kBoolean,
]
}
AppleTalk Functions 24
The Newton system software provides a number of global functions for obtaining
the addresses of other devices on the network.
If you are using an endpoint with the AppleTalk tool, the AppleTalk drivers are
opened automatically when you call the endpoint Bind method. The drivers are
closed when you call the endpoint UnBind method.
To manually open the AppleTalk drivers, you need to call the OpenAppleTalk
function. When you are done with AppleTalk, call the CloseAppleTalk function
to close the drivers.
Note that you call the AppleTalk zone access functions without first calling
OpenAppleTalk. Each of the AppleTalk zone access functions opens the drivers
(if necessary), performs its operations, and closes the drivers (if necessary). If you
are making multiple AppleTalk calls, it is more efficient for you to manually open
the drivers, make your calls, and then close the drivers.
Table 24-8 summarizes the AppleTalk functions. These functions are described in
detail in “AppleTalk Functions” (page 21-76) in Newton Programmer’s Reference.

[p. 24-13]
The Net Chooser 24
The Newton system provides a NetChooser as part of the root view. The Net
Chooser is similar in operation to the Mac OS Chooser. You can use the function
GetRoot().NetChooser:OpenNetChooser to display a list of network entities
from which the user can make a selection. This function is declared as follows:
NetChooser:OpenNetChooser(zone, lookupName, startSelection,
who, connText, headerText, lookforText)
The OpenNetChooser method displays the NetChooser view on the user’s
screen. The following is an example that shows the use of this function:
GetRoot().NetChooser:openNetChooser(nil,"=:LaserWriter@",ni
l, self, "Use printer, sir", "Printer", "printers");
This example opens the NetChooser view and displays the lookforText string while
the search is in progress, as shown in Figure 24-2 (page 24-14).
Table 24-8 AppleTalk functions
Function Description
OpenAppleTalk Opens the AppleTalk drivers.
CloseAppleTalk Closes the AppleTalk drivers.
AppleTalkOpenCount Returns the open count for the AppleTalk drivers.
HaveZones Returns true if a connection exists and zones are
available. Returns nil if there are no zones.
GetMyZone Returns a string naming the current AppleTalk zone.
GetZoneList Returns an array containing strings of all the existing
zone names
GetNames Returns the name for a network address or an array
of names for an array of network addresses.
GetZoneFromName Returns the zone name for a network address.
NBPStart Begins a lookup of network entities.
NBPGetCount Returns the number of entities the currently running
NBP lookup has found.
NBPGetNames Returns an array of names found by NBPStart.
NBPStop Terminates a lookup started by NBPStart.

[p. 24-14]
Figure 24-2 NetChooser view while searching
When the search has been completed, the NetChooser fills in the available choices
and allows the user to make a selection, as shown in Figure 24-3.
Figure 24-3 NetChooser view displaying printers
After the user has made a selection, the system calls a method that you provide
named NetworkChooserDone. The system fills in the parameters to this
method with the name of the selection and zone chosen by the user. The
NetworkChooserDone method must have the following format:
myChooser:NetworkChooserDone(currentSelection, currentZone)
The two parameters, currentSelection and currentZone, are filled in by the system
after the user makes a choice.

[p. 24-15]
The following is an example that shows the use of this function:
ChooserSample := {
// open network connection
openNetworkScript: func()
begin
GetRoot().NetChooser:openNetChooser(nil,"=:LaserWriter@",ni
l, self, "Use printer, sir", "Printer", "printers");
end,
// called when the user selects an item
networkChooserDone: func(currentSelection, currentZone)
begin
Print("Current Selection =" && currentSelection);
Print("Current Zone =" && currentZone);
end
};
The following is an example of running this code in the inspector:
ChooserSample:OpenNetworkScript()
#1A TRUE
// select the network entity, close the Chooser
"Current Selection = Idiot Savante"
"Current Zone = RD1/NewHaven-LocalTalk"
The NetChooser methods are described in detail in “NetChooser Methods”
(page 21-81) in Newton Programmer’s Reference.

[p. 24-16]
Summary 24
Built-in Communications Tool Service Option Labels 24
kCMSAsyncSerial "aser"
kCMSMNPID "mnps"
kCMSModemID "mods"
kCMSSlowIR "slir"
kCMSFramedAsyncSerial "fser"
kCMSAppleTalkID "atlk"
Options 24
Asynchronous Serial Tool Options 24
kCMOSerialHWChipLoc "schp"
kCMOSerialChipSpec "sers"
kCMOSerialCircuitControl "sctl"
kCMOSerialBuffers "sbuf"
kCMOSerialIOParms "siop"
kCMOSerialBitRate "sbps "
kCMOOutputFlowControlParms "oflc"
kCMOInputFlowControlParms "iflc"
kCMOSerialBreak "sbrk"
kCMOSerialDiscard "sdsc"
kCMOSerialEventEnables "sevt"
kCMOSerialBytesAvailable "sbav"
kCMOSerialIOStats "sios"
kHMOSerExtClockDivide "cdiv"
Serial with MNP Tool Options 24
kCMOMNPCompression "mnpc"
kCMOMNPDataRate "eter"

[p. 24-17]
Framed Serial Tool Options 24
kCMOFramingParms "fram"
kCMOFramedAsyncStats "frst"
Modem Options 24
kCMOModemPrefs "mpre"
kCMOModemProfile "mpro"
kCMOModemECType "mecp"
kCMOModemDialing "mdo"
kCMOModemConnectType "mcto"
kCMOModemConnectSpeed "mspd"
kCMOModemFaxCapabilities "mfax"
kCMOModemFaxEnabledCaps "mfec"
kCMOModemVoiceSupport "mvso"
kCMOMNPSpeedNegotiation "mnpn"
kCMOMNPCompression "mnpc"
kCMOMNPStatistics "mnps"
Infrared Tool Options 24
kCMOSlowIRConnect "irco"
kCMOSlowIRProtocolType "irpt"
kCMOSlowIRStats "irst"
AppleTalk Tool Options 24
kCMARouteLabel "rout"
kCMOAppleTalkBuffer "bsiz"
kCMOSerialBytesAvailable "sbav"
kCMSAppleTalkID "atlk"
kCMOEndpointName "endp"
Resource Arbitration Options 24
kCMOPassiveClaim "cpcm"
kCMOPassiveState "cpst"

[p. 24-18]
Constants 24
Serial Chip Location Option Constants 24
kHWLocExternalSerial "extr"
kHWLocBuiltInIR "infr"
kHWLocBuiltInModem "mdem"
kHWLocPCMCIASlot1 "slt1"
kHWLocPCMCIASlot2 "slt2"
Serial Chip Specification Option Constants 24
kSerCap_Parity_Space 0x00000001
kSerCap_Parity_Mark 0x00000002
kSerCap_Parity_Odd 0x00000004
kSerCap_Parity_Even 0x00000008
kSerCap_DataBits_5 0x00000001
kSerCap_DataBits_6 0x00000002
kSerCap_DataBits_7 0x00000004
kSerCap_DataBits_8 0x00000008
kSerCap_DataBits_All 0x0000000F
kSerCap_StopBits_1 0x00000010
kSerCap_StopBits_1_5 0x00000020
kSerCap_StopBits_2 0x00000040
kSerCap_DataBits_All 0x00000070
kSerialChip8250 0x00
kSerialChip16450 0x01
kSerialChip16550 0x02
kSerialChip8530 0x20
kSerialChip6850 0x21
kSerialChip6402 0x22
kSerialChipUnknown 0x00

[p. 24-19]
Serial Circuit Control Option Constants 24
kSerOutDTR 0x01
kSerOutRTS 0x02
kSerInDSR 0x02
kSerInDCD 0x08
kSerInRI 0x10
kSerInCTS 0x20
kSerInBreak 0x80
Serial Configuration Option Constants 24
k1StopBits 0
k1pt5StopBits 1
k2StopBits 2
kNoParity 0
kOddParity 1
kEvenParity 2
k5DataBits 5
k6DataBits 6
k7DataBits 7
k8DataBits 8
kExternalClock 1
k300bps 300
k600bps 600
k1200bps 1200
k2400bps 2400
k4800bps 4800
k7200bps 7200
k9600bps 9600
k12000bps 12000
k14400bps 14400
k19200bps 19200
k38400bps 38400
k57600bps 57600
k115200bps 115200
k230400bps 230400

[p. 24-20]
Serial Event Configuration Option Constants 24
kSerialEventBreakStartedMask 0x00000001
kSerialEventBreakEndedMask 0x00000002
kSerialEventDCDNegatedMask 0x00000004
kSerialEventDCDAssertedMask 0x00000008
kSerialEventHSKiNegatedMask 0x00000010
kSerialEventHSKiAssertedMask 0x00000020
kSerialEventExtClkDetectEnableMask 0x00000040
Serial External Clock Divide Option Constants 24
kSerClk_Default 0x00
kSerClk_DivideBy_1 0x80
kSerClk_DivideBy_16 0x81
kSerClk_DivideBy_32 0x82
kSerClk_DivideBy_64 0x83
Modem Error Control Type Option Constants 24
kModemECProtocolNone 0x00000001
kModemECProtocolMNP 0x00000002
kModemECProtocolExternal 0x00000008
Modem Fax Capabilities Option Constants 24
kModemFaxClass0 0x00000001
kModemFaxClass1 0x00000002
kModemFaxClass2 0x00000004
kModemFaxClass2_0 0x00000008
kV21Ch2Mod 0x00000001
kV27Ter24Mod 0x00000002
kV27Ter48Mod 0x00000004
kV29_72Mod 0x00000008
kV17_72Mod 0x00000010
kV17st_72Mod 0x00000020
kV29_96Mod 0x00000040
kV17_96Mod 0x00000080
kV17st_96Mod 0x00000100

[p. 24-21]
kV17_12Mod 0x00000200
kV17st_12Mod 0x00000400
kV17_14Mod 0x00000800
kV17st_14Mod 0x00001000
MNP Compression Option Constants 24
kMNPCompressionNone 0x00000001
kMNPCompressionMNP5 0x00000002
kMNPCompressionV42bis 0x00000008
Infrared Protocol Type Option Constants 24
kUsingNegotiateIR 0
kUsingSharpIR 1
kUsingNewton1 2
kUsingNewton2 4
kUsing9600 1
kUsing19200 2
kUsing38400 4
Functions and Methods 24
AppleTalk Driver Functions 24
OpenAppleTalk()
CloseAppleTalk()
AppleTalkOpenCount()
AppleTalk Zone Information Methods 24
HaveZones()
GetMyZone()
GetZoneList()
GetNames(fromWhat)
GetZoneFromName(fromWhat)
NBPStart(entity)
NBPGetCount(lookupID)
NBPGetNames(lookupID)
NBPStop(lookupID)

[p. 24-22]
NetChooser Function 24
NetChooser:OpenNetChooser(zone, lookupName, startSelection,
who, connText, headerText, lookforText)

About the Modem Setup Service 25-1
