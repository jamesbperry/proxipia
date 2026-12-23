# Newton Programmer's Guide 2.0, Chapter 25: Modem Setup Service

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 25-1]
This chapter contains information about the modem setup capability in Newton
system software. You need to read this chapter if you want to define a modem setup
package for your application. The built-in modem communications tool uses these
packages for communicating with modems. For more information about the built-in
modem communications tool, see “Built-in Communications Tools” (page 24-1).
This chapter describes:
■ The modem setup service and how it works with modem setup packages.
■ The user interface for modem setup.
■ The modem characteristics required by the Newton modem tool.
■ The constants you use in defining a modem setup. These constants are described
in detail in “Modem Setup Service Reference” (page 22-1) in Newton
Programmer’s Reference.
About the Modem Setup Service 25
This section provides detailed conceptual information on the modem setup service.
Specifically, it covers the following:
■ a description of the modem setup user interface
■ the programmatic process by which a modem is setup
■ modem requirements
The modem setup service allows many different kinds of modems to be used with
Newton devices. Each kind of modem can have an associated modem setup
package, which can configure a modem endpoint to match the particular modem.
A modem setup package is installed on the Newton as an automatically loaded
package. This means that when the package is loaded, the modem setup
information is automatically stored in the system soup and then the package is
removed. No icon appears for the modem setup in the Extras Drawer. Instead,
modem setups are accessed through a picker in the Modem preferences view.

[p. 25-2]
Modem setup packages can be supplied by modem manufacturers, or can be
created by other developers.
A modem setup package can contain four parts:
■ General information. The beginning of a modem setup package specifies
general information about the modem corresponding to the package—for
example, the modem’s name and version number.
■ A modem tool preferences option. The part of the package that contains
specifications that configure the modem controller. For a description of this
option, see “Modem Preferences Option” (page 21-34) in Newton Programmer’s
Reference.
■ A modem tool profile option. This part of the package describes the
characteristics of the modem—for example, whether the modem supports error
correction protocols. For more information on this option, see the section
“Modem Profile Option” (page 21-38) in Newton Programmer’s Reference.
■ A fax profile option. This part of the package describes the characteristics of
the fax—for example, the speed at which faxes can be sent and received. This
option is particularly useful to limit fax speeds over cellular connections.
If a modem supports both cellular and landline operations and does not
automatically configure itself, you need to create a separate modem profile or setup
for each operation. If you want to give the user the option to limit fax speeds,
which is a common practice with cellular connections, you may want a third profile
that specifies the fax profile option.
Note
The constants and code shown in this chapter apply to the
NTK project that is provided by Newton Technical Support. This
project provides an easy way to create modem setups. ◆
The Modem Setup User Interface 25
The user chooses the current modem setup in the Modem preferences, as shown in
Figure 25-1 (page 25-3). The Modem Setup item is a picker, which when tapped
displays all of the modem setups installed in the system. The chosen modem setup
is the default used by all applications.

[p. 25-3]
Figure 25-1 Modem preferences view
The Modem Setup Process 25
All communication applications that use a modem endpoint make use of the
modem setup service. The current modem setup is automatically invoked when
an application calls the modem endpoint’s Instantiate method.
Note
If the modem endpoint option list includes the modem profile
option (kCMOModemProfile), the modem setup is not invoked.
This allows modem applications to override the modem setup
when configuring the modem for special purposes. ◆
Here is what happens in the Instantiate method when the modem setup
is invoked:
1. The kCMOModemPrefs option is added to the endpoint configuration options,
and the fEnablePassThru field is set to true. This enables the endpoint to
operate in pass-through mode. In this mode, the modem endpoint is functionally
equivalent to a serial endpoint for input and output.
2. The modem endpoint is instantiated and connected in pass-through mode.
3. The Newton system software sets the modem preferences (kCMOModemPrefs),
modem profile (kCMOModemProfile), and fax profile
(kCMOModemFaxCapabilities) options as defined in the modem setup.
Note
A modem setup method is executed only once—when the
endpoint is instantiated—even if the endpoint is subsequently
used for multiple connections. ◆

[p. 25-4]
4. The modem endpoint is reconfigured with pass-through mode disabled, and
control is returned to the client application, which can proceed with its Bind
and Connect calls.
“Defining a Modem Setup” (page 25-5) describes how to define a modem setup.
Modem Communication Tool Requirements 25
The Newton modem communication tool expects certain characteristics from a
modem. These characteristics are described here.
■ The modem tool expects a PCMCIA modem to use a 16450 or 16550 UART chip.
■ The modem tool expects hardware flow control in both serial and PCMCIA
modems. In modems not supporting hardware flow control, direct connect
support is required, and the modem profile constant kDirectConnectOnly
must be set to true. This means that the modem tool and the modem must be
running at the same bit rate, allowing for no compression or error correction
protocols to be used by the modem. (When operating in direct connect mode,
the data rate of the modem tool is automatically adjusted to the data rate stated
in the “CONNECT SEXTETS” message.)
■ The modem tool expects control signals to be used as follows:
n The modem tool uses RTS to control data flow from the modem.
n The modem uses CTS to control data flow from the modem tool.
n Support of the DCD signal is optional. In general, the modem tool expects
DCD to reflect the actual carrier state. The usage of this signal by the modem
tool is governed by the kUseHardwareCD constant.
■ The modem tool expects non-verbose textual responses from the modem.
■ The modem tool expects no echo.
■ The modem tool currently supports the Class 1 protocol for FAX connections;
under some circumstance (see the note below), the modem tool supports the
Class 2 protocol. The configuration string defined by the constant
kConfigStrNoEC is used for sending and receiving FAX documents.
Additionally, these other requirements apply to the FAX service:
n Flow control is required. In modems not supporting hardware flow control
(where kDirectConnectOnly = true), XON/XOFF software flow
control must be enabled.
n Buffering must be enabled.
n The kConfigSpeed constant must be set to higher than the highest connect
rate of which the modem is capable. For example, if the modem supports
14400, set kConfigSpeed to 19200; if the modem supports 28800, set
kConfigSpeed to 54600.

[p. 25-5]
Note
The modem tool has been upgraded to support the Class 2 and
Class 2.0 FAX protocols in release 2.1 of the Newton System
Software. This upgrade is also available in the German version
of release 2.0 of the Newton System Software. To enable the
use of these protocols, you must define the fax profile in your
modem setup. ◆
Defining a Modem Setup 25
The parts of a modem setup are specified in a Newton Toolkit (NTK) text file,
which is provided by Newton Technical Support. The modem preferences and
profile options are specified by setting constants. The following sections describe
each part of the modem setup.
Setting Up General Information 25
The beginning of a modem setup contains general information about the setup and
the modem to which it corresponds. Here is an example:
constant kModemName := "Speedy Fast XL";
constant kVersion := 1;
constant kOrganization := "Speedy Computer, Inc.";
The value of kModemName appears in the Modem preferences. It is usually the
name of the modem. The constant kVersion identifies the (integer-only) version
of the modem setup package. The constant kOrganization indicates the source
of the modem setup package. For detailed descriptions of these constants, see
“Modem Setup General Information Constants” (page 22-2) in Newton
Programmer’s Reference.
Setting the Modem Preferences Option 25
This modem option configures the modem controller. Here is an example:
constant kIdModem := nil;
constant kUseHardwareCD := true;
constant kUseConfigString := true;
constant kUseDialOptions := true;
constant kHangUpAtDisconnect := true;
For detailed descriptions of these constants, see “Modem Setup Preference
Constants” (page 22-3) in Newton Programmer’s Reference. For more information

[p. 25-6]
about the modem preferences option, see “Modem Preferences Option”
(page 21-34) in Newton Programmer’s Reference.
Setting the Modem Profile Option 25
This modem profile option describes the modem characteristics, to be used by the
modem controller. Here is an example:
constant kSupportsEC := true;
constant kSupportsLCS := nil;
constant kDirectConnectOnly:= nil;
constant kConnectSpeeds := '[300, 1200, 2400, 4800,
7200, 9600, 12000, 14400];
constant kConfigSpeed := 38400;
constant kCommandTimeout := 2000;
constant kMaxCharsPerLine := 40;
constant kInterCmdDelay := 25;
constant kModemIDString := "unknown";
constant kConfigStrNoEC :=
"ATE0&A0&B1&C1&H1&M0S12=12\n";
constant kConfigStrECOnly :=
"ATE0&A0&B1&C1&H1&M5S12=12\n";
constant kConfigStrECAndFallbac :=
"ATE0&A0&B1&C1&H1&M4S12=12\n";
constant kConfigStrDirectConnec :=
"ATE0&A0&B0&C1&H0&M0S12=12\n";
For detailed descriptions of these constants, see “Modem Setup Profile Constants”
(page 22-4) in Newton Programmer’s Reference. For more information about the
modem preferences option, see “Modem Profile Option” (page 21-38) in Newton
Programmer’s Reference.
When the modem tool establishes communication with a modem through an
endpoint, the tool normally sends a configuration string to the modem (as long as
kUseConfigString is true). Several configuration strings are defined in a
typical modem profile; the one that is sent depends on the type of connection
requested and other parameters set in the modem profile. Table 25-1 summarizes
when each kind of configuration string is used:

[p. 25-7]
Setting the Fax Profile Option 25
The fax profile option describes the fax characteristics to be used by the fax tool.
Here is an example:
constant kTransmitDataMod :=
kV21Ch2Mod + KV27Ter24Mod+ kV27Ter48Mod;
constant kReceiveDataMod:=
kV21Ch2Mod + KV27Ter24Mod + kV27Ter48Mod;
constant kServiceClass :=
kModemFaxClass1 + kModemFaxClass2;
This example limits the faxing to 4800 bps for both send and receive messages. If
neither of these constants is defined, then the fax send and receive speeds are not
restricted.
Table 25-1 Summary of configuration string usage
Configuration string When used
kConfigStrNoEC The default configuration used for data
connections when kDirectConnectOnly is
nil. Also used for FAX connections. See
“The No Error Control Configuration String”
(page 22-7) in Newton Programmer’s Reference
for an example.
kConfigStrECOnly Used for data connections that require error
correction. This configuration string is used
only if requested by an application. The
constant kSupportsEC must be true for this
configuration string to be used. See “The Error
Control Configuration String” (page 22-8) in
Newton Programmer’s Reference for an example.
kConfigStrECAndFallback Used for data connections that allow error
correction, but that can fall back to non-errorcorrected mode. This configuration string is
used only if requested by an application. See
“The Error Control with Fallback Configuration
String” (page 22-9) in Newton Programmer’s
Reference for an example.
kConfigStrDirectConnect The default configuration used for data
connections when kDirectConnectOnly is
true. See “The Direct Connect Configuration
String” (page 22-9) in Newton Programmer’s
Reference for an example.

[p. 25-8]
Note
You can only set the service class (use the kServiceClass
constant) for versions of the software that support the Class 2 fax
protocol. Newton System Software version 2.1 and the German
version of Newton System Software version 2.0 support the Class
2 fax protocol. ◆
For detailed descriptions of these constants, see “Fax Profile Constants”
(page 22-10) in Newton Programmer’s Reference.
The constants that you can use to specify speeds in defining your fax profile values
are shown in Table 22-5 (page 22-11) in Newton Programmer’s Reference.

[p. 25-9]
Summary of the Modem Setup Service 25
Constants 25
Constants for Modem Setup General Information 25
kModemName
kVersion
kOrganization
Constants for Modem Setup Preferences 25
kIdModem
kUseHardwareCD
kUseConfigString
kUseDialOptions
kHangUpAtDisconnect
Constants for the Modem Setup Profile 25
kSupportsEC
kSupportsLCS
kDirectConnectOnly
kXonnectSpeeds
kXommandTimeout
kMaxCharsPerLine
kInterCmdDelay
kModemIDString
kConfigStrNoEC
kConfigStrECOnly
kConfigStrECAndFallback
kConfigStrDirectConnect
Constants for the fax profile 25
kTransmitDataMod
kReceiveDataMod
kServiceClass

[p. 25-10]
Fax Speed Constants 25
kV21Ch2Mod
kv27Ter24Mod
kV27Ter48Mod
kV29_72Mod
kV17_72Mod
kV17st_72Mod
kV29_96Mod
kV17_96Mod
kV17st_96Mod
kV17_12Mod
kV17st_12Mod
kV17st_14Mod
Fax Class Constants 25
kModemFaxClass0
kModemFaxClass1
kModemFaxClass2
kModemFaxClass2_0
