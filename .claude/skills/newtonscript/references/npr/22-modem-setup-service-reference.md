# Newton Programmer's Reference 2.0, Chapter 22: Modem Setup Service Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 22-1]
This chapter describes the constants that you use with the modem setup
service. For more information about the modem setup service, see “Modem
Setup Service” (page 25-1) in Newton Programmer’s Guide.

[p. 22-2]
Modem Setup General Information Constants
        The following constants specify general information about the modem setup.

        Table 22-1      Constants for modem setup general information

        Constant                Description
        kModemName              The string name that identifies this modem. This string
                                is shown as the modem name in the Modem
                                Preferences picker..
        kVersion                The integer version number of this modem setup
                                package. The Newton system software prevents a
                                modem setup package with an equivalent or lower
                                version number from overwriting one with a higher
                                version number that is already installed on a Newton.
        kOrganization           A string indicating the developer of the modem setup
                                package.

[p. 22-3]
Modem Setup Preference Constants
        The following constants specify the modem setup preferences for
        configuring the modem controller. For more information about the modem
        preference option, see “Modem Preferences Option” (page 21-34)

        Table 22-2      Constants for modem setup preferences

        Constant                        Description
        kIdModem                        Set to nil to prevent the modem tool from
                                        executing a modem ID sequence and
                                        automatically setting the modem profile.
        kUseHardwareCD                  This is generally set to true for PCMCIA
                                        modems. For serial modems, a setting of true
                                        requires a special cable that connects the CD
                                        signal from the modem to the GPi serial pin on
                                        the Newton. A setting of true causes the
                                        modem tool to sense the CD line to detect loss
                                        of carrier. If this constant is set to nil, the CD
                                        line is ignored.
        kUseConfigString                Set this to true, unless the modem happens to
                                        be configured correctly when it is reset, which
                                        is very unlikely. A setting of true means that a
                                        modem configuration string is to be sent to
                                        the modem before initiating a connection. The
                                        modem configuration string is defined in
                                        the modem profile option and depends on the
                                        connection type. If this constant is set to nil,
                                        no modem configuration string is sent.

[p. 22-4]
Table 22-2      Constants for modem setup preferences (continued)

        Constant                         Description
        kUseDialOptions                  Set this to true to send the default dialing
                                         configuration string to the modem, following
                                         the configuration string. The default dialing
                                         configuration string is
                                         ATM1L2X4S7=060S8=001S6=003\n. If you
                                         specify nil, the dialing configuration string is
                                         not sent to the modem.
        kHangUpAtDisconnect              Set this to true. This setting causes a “clean”
                                         hang-up sequence to occur when the modem
                                         disconnects. If this constant is set to nil, no
                                         hang-up commands are sent to the modem on
                                         disconnect.

Modem Setup Profile Constants
        The modem profile constants describe the modem characteristics, which are
        used by the modem controller.

        Note:
        Where the backslash (\) is used in a configuration string,
        you must specify two of them together (\\), since a single
        backslash is used as the escape character in NewtonScript. ◆

[p. 22-5]
Table 22-3      Constants for the modem setup profile

Constant                          Description
kSupportsEC                       Specify true if the modem supports any error
                                  correction protocols (such as MNP 5, V.42, LAPM) and
                                  the profile contains configuration strings for error
                                  correction. Note that kDirectConnectOnly must also
                                  be nil. Specify nil if the modem does not support
                                  error correction.
kSupportsLCS                      Specify true if the modem supports LCS (Line Current
                                  Sense); otherwise, specify nil. LCS is used for
                                  determining when a user has lifted the telephone
                                  handset off the hook. Applications can take advantage
                                  of this feature by allowing the modem to determine
                                  when it should release the line for a voice telephone call.
kDirectConnectOnly                Normally this is set to nil. Set to true if the modem
                                  does not support error correction or buffering.
kConnectSpeeds                    An array indicating the speeds (in bps) at which the
                                  modem can connect. This array is not used, except by
                                  applications that want to determine the modem
                                  capabilities.
kCommandTimeout                   Indicates how long (in milliseconds) the modem tool
                                  should wait for a modem response to a command
                                  before timing out. A setting of 2000 ms is usually
                                  sufficient, though some modems may require 3000 or
                                  4000 ms.
kMaxCharsPerLine                  Indicates the maximum number of command line
                                  characters that the modem can accept, not counting the
                                  AT prefix and the ending carriage return.
kInterCmdDelay                    Indicates the minimum amount of delay required
                                  between modem commands, in milliseconds. This is the
                                  time from the last response received to the next
                                  command sent. A setting of 25 ms is usually sufficient,
                                  though you can adjust this to up to 40 ms if necessary.
                                  This setting should be kept as low as possible.

[p. 22-6]
Table 22-3      Constants for the modem setup profile (continued)

Constant                          Description
kModemIDString                    Normally set this to the string “unknown”. This string
                                  is used if the modem tool attempts to identify the
                                  modem using the ATI4 command. It should be set to
                                  the same string with which the modem responds.
kConfigStrNoEC                    The configuration string used for non–error–corrected
                                  data connections when kDirectConnectOnly is
                                  true, and for FAX connections. This configuration
                                  string must enable speed buffering. The default string is
                                  shown in “The No Error Control Configuration String”
                                  (page 22-7).
kConfigStrECOnly                  The configuration string used for data connections that
                                  require error correction. This configuration string must
                                  enable speed buffering and can be used only if
                                  hardware flow control can be enabled. The default
                                  string is nil. See “The Error Control Configuration
                                  String” (page 22-8) for an example of an error control
                                  configuration string.
kConfigStrECAndFallback           The configuration string used for data connections that
                                  allow error–corrected communication, and if error
                                  correction negotiation fails, the modem falls back to a
                                  non–error corrected connection. This configuration
                                  string must enable speed buffering and can be used
                                  only if hardware flow control can be enabled. The
                                  default string is nil. See “The Error Control with
                                  Fallback Configuration String” (page 22-9) for an
                                  example of a configuration string for error control with
                                  fallback.
kConfigStrDirectConnect           The configuration string used for data connections for
                                  modems that have no speed buffering, and have no
                                  error correction or compression built in
                                  (kDirectConnectOnly is set to true). The default
                                  string is shown in “The Direct Connect Configuration
                                  String” (page 22-9).

[p. 22-7]
The No Error Control Configuration String
The following is the default value for the kConfigStrNoEC configuration
string:
E0                    Echo off (always required).
&C1                   DCD indicates the true state of the remote carrier.
S12=12                Escape guard time is 240 ms (12*20). Modems usually
                      set S12 to 50.
W2                    Report connection in “CONNECT bps” format. Not all
                      modems accept this command. An alternative is to use
                      Q0 with X1 or X4, and V1.
&K3                   Enables bidirectional RTS/CTS flow control. The
                      modem uses CTS to control flow from the Newton, and
                      the Newton uses RTS to control flow from the modem.
                      This does not work on all modems. An alternate form is
                      \Q3\X0. It is possible that &R0 and \D1 will be required
                      as well.
&Q6                   Use normal buffered mode. Again, this does not work
                      on all modems. An alternate form is to use \N0, or on
                      some modems \N7.
Without hardware flow control (kDirectConnectOnly is true), software
flow control should be used for FAX connections. In this case, instead of &K3,
use the following commands:
&K4                   Enables bidirectional XON/XOFF flow control. The
                      modem and Newton halt data flow when they receive
                      XOFF (DC3) and resume data flow when they receive
                      XON (DC1). This does not work on all modems. An
                      alternate form is \Q1\X0.
&R1                   Assume RTS is always asserted. This does not work on
                      all modems.
\D0                   Force CTS on at all times. This does not work on all
                      modems.

[p. 22-8]
The Error Control Configuration String
The following is an example of a kConfigStrECOnly configuration string:
E0                    Echo off (always required).
&C1                   DCD indicates the true state of the remote carrier.
S12=12                Escape guard time is 240 ms (12*20). Modems usually
                      set S12 to 50.
W2                    Report connection in “CONNECT bps” format. Not all
                      modems accept this command. An alternative is to use
                      Q0 with X1 or X4, and V1.
&K3                   Enables bidirectional RTS/CTS flow control. The
                      modem uses CTS to control flow from the Newton, and
                      the Newton uses RTS to control flow from the modem.
                      This does not work on all modems. An alternate form is
                      \Q3\X0. It is possible that &R0 and \D1 are required as
                      well.
&Q5                   Use reliable mode. Again, this does not work on all
                      modems. An alternate form is to use &M4 or \N6.
\N6                   Try to establish a reliable LAPM link; if that fails, try to
                      establish an MNP link, and if that fails, disconnect. You
                      could also try \N4, especially for cellular connections.
%C1                   Enable bilateral MNP 5 or V.42bis data compression.
                      (Note that this can be interpreted differently on different
                      modems.)
\M1                   Enable V.42 detection phase.

[p. 22-9]
The Error Control with Fallback Configuration String
The following is an example of a kConfigStrECAndFallback
configuration string:
E0                    Echo off (always required).
&C1                   DCD indicates the true state of the remote carrier.
S12=12                Escape guard time is 240 ms (12*20). Modems usually
                      set S12 to 50.
W2                    Report connection in “CONNECT bps” format. Not all
                      modems accept this command. An alternative is to use
                      Q0 with X1 or X4, and V1.
&K3                   Enables bidirectional RTS/CTS flow control. The
                      modem uses CTS to control flow from the Newton, and
                      the Newton uses RTS to control flow from the modem.
                      This does not work on all modems. An alternate form is
                      \Q3\X0. It is possible that &R0 and \D1 are required as
                      well.
&Q5                   Use reliable mode and fall back depending on the value
                      in register S36. Again, this does not work on all
                      modems. An alternate form is to use &Q9, &M4, or \N7.
%C1                   Enable bilateral MNP 5 or V.42bis data compression.
                      (Note that this can be interpreted differently on different
                      modems.)
\M1                   Enable V.42 detection phase.

The Direct Connect Configuration String
The following is the default value for the kConfigStrDirectConnect
configuration string:
E0                    Echo off (always required)
&C1                   DCD indicates the true state of the remote carrier.

[p. 22-10]
S12=12                  Escape guard time is 240 ms (12*20). Modems usually
                                 set S12 to 50.
         W2                      Report connection in “CONNECT bps” format. Not all
                                 modems accept this command. An alternative is to use
                                 Q0 with X1 or X4, and V1.
         &K0                     Disable serial port flow control. The Newton must be
                                 dynamically configured to match speeds with the
                                 modem’s negotiated speed. This does not work on all
                                 modems. An alternate form is \Q0\X0.
         &Q0                     Use direct connect mode. Again, this does not work on
                                 all modems. An alternate form is to use \N1.
         %C0                     Disable data compression. (Note that this can be
                                 interpreted differently on different modems.)

Fax Profile Constants
         The following constants specify the fax setup preferences for configuring the
         modem controller.

         Table 22-4      Constants for the fax profile

         Constant                       Description
         kTransmitDataMod               Specifies the set of speeds at which the fax can
                                        be sent. If this constant isn’t defined, then the
                                        fax send speed isn’t restricted. The available
                                        speeds are shown in Table 22-5 (page 22-11).
         kReceiveDataMod                Specifies the set of speeds at which the fax can
                                        be received. If this constant isn’t defined, then
                                        the fax receive speed isn’t restricted. The
                                        available speeds are shown in Table 22-5
                                        (page 22-11).

[p. 22-11]
Table 22-4      Constants for the fax profile (continued)

Constant                       Description
kServiceClass                  Specifies which fax protocols are supported.
                               The available service classes are shown in
                               Table 22-6 (page 22-12).
                               You can only set the service class (use the
                               kServiceClass constant) for versions of the
                               software that support the Class 2 fax protocol.
                               Newton System Software version 2.1 and the
                               German version of Newton System Software
                               version 2.0 support the Class 2 fax protocol.

The speeds at which faxes are sent and received are specified by a bit table.
The individual on bits in the value indicate the available fax speeds. For
example:

kV21Ch2Mod + KV27Ter24Mod + kV27Ter48Mod.
Table 22-5 lists the strings available for these two constants.

Table 22-5      Available fax speeds

Configuration string       Value              Bits per second
kV21Ch2Mod                 0x00000001         300
kv27Ter24Mod               0x00000002         2400
kV27Ter48Mod               0x00000004         4800
kV29_72Mod                 0x00000008         7200
kV17_72Mod                 0x00000010         7200
kV17st_72Mod               0x00000020         7200
kV29_96Mod                 0x00000040         9600
kV17_96Mod                 0x00000080         9600
kV17st_96Mod               0x00000100         9600

[p. 22-12]
Table 22-5      Available fax speeds (continued)

Configuration string       Value                Bits per second
kV17_12Mod                 0x00000200           12000
kV17st_12Mod               0x00000400           12000
kV17st_14Mod               0x00001000           14400

Table 22-6 lists the fax service classes.

Table 22-6      Available fax service classes

Configuration string           Value               Fax protocol
kModemFaxClass0                0x00000001          no fax service
kModemFaxClass1                0x00000002          Class 1 fax
kModemFaxClass2                0x00000004          Class 2 fax
kModemFaxClass2_0              0x00000008          Class 2.0 fax
