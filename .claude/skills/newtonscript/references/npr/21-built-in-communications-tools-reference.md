# Newton Programmer's Reference 2.0, Chapter 21: Built-in Communications Tools Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 21-1]
This chapter provides reference information for the constants, options,
methods, and functions that you use with the Newton built-in
communications tools.
When you use a built-in communications tool, you need to include a service
option in your options array. The service option must specify the service
identifier for the tool that you are using. For example, to use the built-in
serial tool with MNP, you include an option like the following:

myOptions := [
   { label:    kCMSMNPID,
     type:     'service,
     opCode: opSetRequired } ];

[p. 21-2]
Table 21-1 shows the service option label for each built-in communications
        tool.

        Table 21-1      Built-in communications tool service option labels

        Service option label                 Value          Built-in communication tool
        kCMSAsyncSerial                      "aser"         asynchronous serial
        kCMSMNPID                            "mnps"         serial with MNP
        kCMSModemID                          "mods"         modem
        kCMSSlowIR                           "slir"         infrared
        kCMSFramedAsyncSerial                "fser"         framed, asynchronous, serial
        kCMSAppleTalkID                      "atlk"         AppleTalk

        Use of the built-in communications tools is described in “Built-in
        Communications Tools” (page 24-1) in Newton Programmer’s Guide.

Options for the Standard Asynchronous Serial Tool
        This section describes the options you can use to configure the serial
        communication tool. Table 21-2 summarizes the standard serial options.

[p. 21-3]
Table 21-2      Summary of serial options

Label                                Value           Use When     Description
kCMOSerialHWChipLoc                   "schp"         Before or    Sets which serial
                                                     at binding   hardware to use.
kCMOSerialChipSpec                    "sers"         Before or    Sets which serial
                                                     at binding   hardware to use and
                                                                  returns information
                                                                  about the serial
                                                                  hardware.
kCMOSerialCircuitControl              "sctl"         After        Controls usage of the
                                                     connecting   serial interface lines.
kCMOSerialBuffers                     "sbuf"         Before or    Sets the size of the input
                                                     at binding   and output buffers.
kCMOSerialIOParms                     "siop"         Any time     Sets the bps rate, stop
                                                                  bits, data bits, and parity
                                                                  options.
kCMOSerialBitRate                     "sbps "        Any time     Changes the bps rate.
kCMOOutputFlowControlParms            "oflc"         Any time     Sets output flow control
                                                                  parameters.
kCMOInputFlowControlParms             "iflc"         Any time     Sets input flow control
                                                                  parameters.
kCMOSerialBreak                       "sbrk"         After        Sends a break.
                                                     connecting
kCMOSerialDiscard                     "sdsc"         After        Discards data in input
                                                     connecting   and/or output buffer.
kCMOSerialEventEnables                "sevt"         Any time     Configures the serial tool
                                                                  to complete an endpoint
                                                                  event on particular state
                                                                  changes.

[p. 21-4]
Table 21-2      Summary of serial options (continued)

Label                               Value           Use When      Description
kCMOSerialBytesAvailable             "sbav"         After         Read-only option returns
                                                    connecting    the number of bytes
                                                                  available in the input
                                                                  buffer.
kCMOSerialIOStats                    "sios"         After         Read-only option reports
                                                    connecting    statistics from the
                                                                  current serial connection.
kHMOSerExtClockDivide                "cdiv"         After         Used only with an
                                                    binding       external clock to set the
                                                                  clock divide factor.

          Serial Chip Location Option
          The serial chip location option, with label kCMOSerialHWChipLoc,
          specifies which serial hardware in the system to use for the endpoint. This
          option must be set during or after binding of the endpoint; however, you can
          use this option at any time to retrieve the serial chip location information.
          The following example shows the use of this option:

          local option := {
             type:     'option,
             label:    kCMOSerialHWChipLoc,
             opCode: opSetRequired,
             form:     'template,
             result: nil,                 // not needed; returned
             data : {
                arglist: [
                    kHWLocExternalSerial,
                    0
                ],
                typelist: [
                    'struct,

[p. 21-5]
['array, 'char, 4],            // location label
                'ulong                         // service ID
         ]
     }
};

The possible values for the location label field within the data slot are listed
in Table 21-3. Note that these locations are hardware platform dependent.

Table 21-3       Serial chip location labels

Constant                             Value        Description
kHWLocExternalSerial                 "extr"       Use the external serial port
                                                  (typical default).
kHWLocBuiltInIR                      "infr"       Use the built-in infrared port.
kHWLocBuiltInModem                   "mdem"       Use the built-in modem.
kHWLocPCMCIASlot1                    "slt1"       Use the application card in
                                                  slot 1.
kHWLocPCMCIASlot2                    "slt2"       Use the application card in
                                                  slot 2.

The external serial port is typically the default setting; however, this can vary
since the default is established by the communications tool.
The service ID field within the data slot specifies a four-character string
identifying a communications tool. If the location label slot is nil, the
default serial chip location for the specified communications tool is used,
regardless of whether or not this is the current tool.
The service ID field and the location label field are mutually exclusive. You
should specify an identifier in only one of these fields. If you specify both
fields, the location label field takes precedence.

[p. 21-6]
Serial Chip Specification Option
The serial chip specification option, with label kCMOSerialChipSpec, is
used to specify or return information about the current serial chip. It can be
used to select the serial hardware with which to bind and is especially useful
for selecting serial hardware on an application card device. This option is a
superset of the serial chip location option.
If you use this option to select the serial hardware with which to bind, you
must use it before or in your call to the endpoint Bind method. You can,
however, use this option at any time to retrieve serial chip information.

Note
The serial chip specification option is considered an “expert”
option. It is only useful in special circumstances. ◆
The serial chip specification option also returns information about the serial
hardware. You can use this option to retrieve information at any time.
The following example shows the use of this option to return serial hardware
information:

local option := {
   type:     'option,
   label:    kCMOSerialChipSpec,
   opCode: opSetRequired,
   form:     'template,
   result: nil, // not needed; returned
   data : {
      arglist: [
          0,       // chip location
          0,       // features supported by this chip
          0,       // output signals supported by chip
          0,       // input signals supported by chip
          0,       // parity supported
          0,       // data and stop bits supported
          0,       // serial chip type

[p. 21-7]
nil,      // chip in use
                0,        // reserved
                0,        // reserved
                0,        // application card CIS manufacturer ID
                0         // card CIS manufacturer ID info
         ],
         typelist: [
            'struct,
            'ulong, // fHWLoc
            'ulong, // fSerFeatures
            'byte,   // fSerOutSupported
            'byte,   // fSerInSupported
            'byte,   // fParitySupport
            'byte,   // fDataStopBitSupport
            'byte,   // fUARTType
            'boolean,// fChipNotInUse
            'byte,   // reserved
            'byte,   // reserved
            'short, // fCIS_ManFID
            'short   // fCIS_ManFIDInfo
         ]
     }
};

[p. 21-8]
Table 21-4 shows the fields in the serial chip specification option.

Table 21-4      Serial chip specification option fields

Option Field                        Description
fHWLoc                             Specifies the serial chip location. The default
                                   value is 0.
fSerFeatures                       Features supported by this chip. The default
                                   value is 0.
fSerOutSupported                   Output signals supported by this chip. The
                                   default value is 0.
fSerInSupported                    Input signals supported by this chip. The
                                   default value is 0.
fParitySupport                     Parity supported by this chip. See Table 21-5
                                   for the constants you can specify. The default
                                   value is 0.
fDataStopBitSupport                Number of data and stop bits supported by
                                   this chip. See Table 21-5 for the constants you
                                   can specify. The default value is 0.
fUARTType                          Type of serial chip. See Table 21-5 for the
                                   constants you can specify. The default value
                                   is 0.
fChipNotInUse                      A Boolean specifying whether or not the chip
                                   is in use (The default value is true, which
                                   means the chip is not in use).
fCIS_ManFID                        Application card Card Information Structure
                                   (CIS) manufacturer ID. The default value is 0.
fCIS_ManFIDInfo                    Application card CIS manufacturer ID
                                   information. The default value is 0.

[p. 21-9]
The constants you can use to specify various field values in the serial chip
specifications option are listed in Table 21-5.

Table 21-5      Serial chip specification option constants

Constant                              Value                  Description
Parity Support Constants
kSerCap_Parity_Space                  0x00000001             No parity
kSerCap_Parity_Mark                   0x00000002             Mark parity
kSerCap_Parity_Odd                    0x00000004             Odd parity
kSerCap_Parity_Even                   0x00000008             Even parity

Data and Stop Bits Support Constants
kSerCap_DataBits_5                    0x00000001             5 data bits
kSerCap_DataBits_6                    0x00000002             6 data bits
kSerCap_DataBits_7                    0x00000004             7 data bits
kSerCap_DataBits_8                    0x00000008             8 data bits
kSerCap_StopBits_1                    0x00000010             1 stop bit
kSerCap_StopBits_1_5                  0x00000020             1.5 stop bits

kSerCap_StopBits_2                    0x00000040             2 stop bits
kSerCap_StopBits_All                  0x00000070             Supports all stop bit
                                                             choices
kSerCap_DataBits_All                  0x0000000F             Supports all data bit
                                                             choices

Serial chip types
kSerialChip8250                       0x00                   8250 Universal
                                                             Asynchronous Receiver/
                                                             Transmitter (UART)
kSerialChip16450                      0x01                   16450 UART

[p. 21-10]
Table 21-5      Serial chip specification option constants (continued)

Constant                              Value               Description
kSerialChip16550                     0x02                 16550 UART
kSerialChip8530                      0x20                 8530 UART (SCC chip)
                                     0x21                 Reserved for future use
                                     0x22                 Reserved for future use
                                     0x23                 Reserved for future use
kSerialChipUnknown                   0x00                 Unknown type of UART

Serial Circuit Control Option
The serial circuit control option, with label kCMOSerialCircuitControl,
controls usage of the serial control lines. You can only use this option after
the endpoint is connected. When you do set it, this option returns the current
state.

Note
The serial circuit control option is considered an “expert”
option. It is only useful in special circumstances. ◆
Note that in the external serial port, DTR and RTS signals are combined on
the HSKo line, and the RTS line is used for hardware input flow control.

IMPORTANT
The RTS line should not be set or cleared if hardware input
flow control is enabled. ▲
The following example shows the use of the serial circuit control option:

local option := {
   type:    'option,
   label:   kCMOSerialCircuitControl,
   opCode: opSetRequired,
   form:    'template, // not needed

[p. 21-11]
result: nil,                     // not needed; returned
     data : {
        arglist: [
           kSerOutDTR,                // set DTR
           0,                         // use 1K byte receive buffer
           0,                         // will be set on return
           0                          // will be set on return
        ],
        typelist: [
           'struct,
           'byte,                     // fSerOutToSet
           'byte,                     // fSerOutToClear
           'byte,                     // fSerOutState
           'byte                      // fSerInState
        ]
     }
};

The fields in the serial circuit control option frame are described in Table 21-6.

Table 21-6      Serial circuit control option fields

Option field                Description
fSerOutToSet                Output lines to assert. Combine the values from
                            Table 21-7 for each output line you want to assert.
                            The default value is 0.
fSerOutToClear              Output lines to negate. Combine the values from
                            Table 21-7 for each output line you want to negate.
                            The default value is 0.
fSerOutState                Current output line state. This field is returned after
                            any lines you specify are set or cleared.
fSerInState                 Current input line state. This field is returned.

[p. 21-12]
The constants you can use to specify the various serial control lines are listed
in Table 21-7.

Table 21-7      Serial circuit control option constants

Constant               Value          Description
Serial Output Lines
kSerOutDTR             0x01           DTR line.
kSerOutRTS             0x02           RTS line (also known as HSKo on the
                                      external serial port).

Serial Input Lines
kSerInDSR              0x02           DSR line.
kSerInDCD              0x08           DCD line (also known as GPi on the
                                      external serial port).
kSerInRI               0x10           RI line (also known as GPi on the external
                                      serial port).
kSerInCTS              0x20           CTS line (also known as HSKi on the
                                      external serial port).
kSerInBreak            0x80           A "break" condition

When the kSerInBreak bit is on, the serial chip has detected a "break"
condition on the receive data line. Normally the line is logically high when
characters are not being sent and in between characters ("marking", binary 1,
less than -3 volts). It drops low ("spacing", binary 0, greater than +3 volts) at
the start of a character (start bit), and is high for a bit time at the end of a
character (stop bit). If the line is held low for more than a byte time, the serial
chip reports a "break" condition, and a consequent interrupt on it.
You can ask for an "event" with the serial event configuration option, which
is described in “Serial Event Configuration Option” (page 21-21). You can
use this in terminal programs as a kind of user-initiated interrupt.

[p. 21-13]
You can also send a break for a specified amount of time by using the serial
send break option, which is described in “Serial Send Break Option”
(page 21-20).

Serial Buffer Size Option
Th serial buffer size option, with label kCMOSerialBuffers, lets you
increase the size of the buffers used by the serial tool. Buffers larger than 4KB
are not supported; an error results if you specify too large a buffer. Also note
you can get an out-of-memory error at connect time if the serial tool cannot
allocate the buffers.
This option is often useful because appropriate buffer size can increase
performance and decrease overrun errors. For communications that use
packet-oriented protocols, a good buffer size is one that is a few bytes larger
than the typical packet size.
For streamed communications, output buffer size is not as important as
input buffer size and can be left at the typical output size. The input buffer
can be increased, especially for data rates above 9600 bps. If no flow control
is operating, input buffer size may be the only way to control overruns.
In addition to setting the size of the input and output buffers, this option sets
the number of received error characters to remember. The specification of
receive markers can be left at a small number like 8, since multiple errors
typically mean something is wrong with the link, and buffering more than 8
error characters won’t provide much more interesting information (data is
often flushed after errors anyway). The total size of the input buffer is
limited to 4 KB, which includes about 8 bytes per marker. Typical input
buffer size is 256 to 1024 bytes.
Note that the usable size of a buffer is usually between one and four bytes
less than the buffer size, because of DMA boundary constraints and other
considerations.
You can only set the serial buffer size option before or at connect time. You
can, however, use this option at any time to retrieve the current buffer
settings.

[p. 21-14]
The following example shows the use of the serial buffer size option:

local option := {
   type:     'option,
   label:    kCMOSerialBuffers,
   opCode: opSetRequired,
   form:     'template,// not needed
   result: nil,       // not needed; returned
   data : {
      arglist: [
          256,        // use 256 byte transmit buffer
          1024,       // use 1K byte receive buffer
          8,          // remember up to 8 error characters
      ],
      typelist: [
          'struct,
          'ulong,     // output buffer size in bytes
          'ulong,     // input buffer size in bytes
          'ulong,     // error characters to remember
      ]
   }
};

The default output buffer size is 512 bytes and the default input buffer size is
512 bytes.

Serial Configuration Option
The serial configuration option, with label kCMOSerialIOParms, specifies
the bps rate, stop bits, data bits, and parity options for the serial tool. You
typically set this option at endpoint open or connect time. You can also use
this option to change the data format after a connection has been established;
however, this might require resetting some serial chips, which can cause
problems with serial inputs.

[p. 21-15]
This option returns the actual values that were set. You can compare those
values with what you requested to see if you actually got the connection
configuration that you requested.
The following example shows the use of this option:

local option := {
   type:     'option,
   label:    kCMOSerialIOParms,
   opCode: opSetRequired,
   form:     'template, // not needed
   result: nil,          // not needed; returned
   data : {
      arglist: [
          k1StopBits,    // 1 stop bit
          kNoParity,     // no parity bit
          k8DataBits,    // 8 data bits
          k57600bps,     // date rate 57600 bps
      ],
      typelist: [
          'struct,
          'long,         // stop bits
          'long,         // parity
          'long,         // data bits
          'long,         // bps
      ]
   }
};

[p. 21-16]
In the stop bits field, you can use the following constants:

Constant                 Value            Description
k1StopBits               0                1 stop bit (default)
k1pt5StopBits            1                1.5 stop bits
k2StopBits               2                2 stop bits

In the parity field, you can use the following constants:

Constant                 Value            Description
kNoParity                0                no parity (default)
kOddParity               1                odd parity
kEvenParity              2                even parity

In the data bits field, you can use the following constants:

Constant                 Value (number of data bits)
k5DataBits               5
k6DataBits               6
k7DataBits               7
k8DataBits               8 (default)

In the bps field, you can use the following constants to specify the interface
speed:

Constant                 Value
kExternalClock           1
k300bps                  300
k600bps                  600
k1200bps                 1200
k2400bps                 2400
k4800bps                 4800
k7200bps                 7200

[p. 21-17]
Constant                 Value
k9600bps                 9600 (default)
k12000bps                12000
k14400bps                14400
k19200bps                19200
k38400bps                38400
k57600bps                57600
k115200bps               115200
k230400bps               230400

Serial Data Rate Option
The serial data rate option, with label kCMOSerialBitRate, is used for
changing the bps rate after a connection has already been made. If the data
bit, stop bit, and parity values don’t have to be changed, the serial date rate
option is a reliable way of changing the data rate.
You can use this option at any time. It returns the actual bit rate that was set.
You can compare this value with what you requested to see if you actually
got the speed that you requested.
The following example shows the use of this option:

local option := {
   type:    'option,
   label:   kCMOSerialBitRate,
   opCode: opSetRequired,
   form:    'number,
   result: nil,            // not needed; returned
   data:    k19200bps,     // change to 19200
};

[p. 21-18]
You can specify the same values in the data slot as for the bps field in the
serial configuration option, given on (page 21-16). The default value is 9600
bps.

Serial Flow Control Options
The two serial flow control options configure software and hardware flow for
input and output. Software flow control uses XON and XOFF characters to
control data flow. Hardware flow control uses the RTS line for input flow
control and the CTS line for output flow control.
The input serial flow control option has the label
kCMOInputFlowControlParms. The output serial flow control option has
the label kCMOOutputFlowControlParms. Both of these options can be
used at any time.
The following example shows the use of the
kCMOOutputFlowControlParms option. The
kCMOInputFlowControlParms option is set in an identical way.

local option := {
   type:     'option,
   label:    kCMOOutputFlowControlParms,
   opCode: opSetRequired,
   form:     'template,// not needed
   result: nil,       // not needed; returned
   data : {
      arglist: [
          unicodeDC1, // xonChar
          unicodeDC3, // xoffChar
          true,       // useSoftFlowControl
          nil,        // useHardFlowControl
          0,          // returned
          0,          // returned
      ],
      typelist: [

[p. 21-19]
'struct,
                'char,            // XON character
                'char,            // XOFF character
                'boolean,         // software flow control
                'boolean,         // hardware flow control
                'boolean,         // hardware flow blocked
                'boolean,         // software flow blocked
         ]
     }
};

The fields in the serial flow control option frame are described in Table 21-8.

Table 21-8       Serial flow control option fields

Option field                     Description
XON character                    Specifies the XON character to use for software
                                 flow control (the default value is DC1, 0x11).
XOFF character                   Specifies the XOFF character to use for software
                                 flow control (the default value is DC3, 0x13).
software flow control            To enable software flow control, specify true. To
                                 disable it, specify nil (default).
hardware flow control            To enable hardware flow control, specify true.
                                 To disable it, specify nil (default).
hardware flow blocked            Read-only. Returns true if hardware flow
                                 control is blocked.
software flow blocked            Read-only. Returns true if software flow control
                                 is blocked.

[p. 21-20]
Serial Send Break Option
You use the serial send break option, with label kCMOSerialBreak, to send
a break (string of start bits) for the amount of time specified. No
synchronization is done with output.
Use this option after the endpoint is connected. Note that you can only set
this option; you cannot read the current setting, since the option performs an
action rather than setting some kind of parameter.
The following example shows the use of this option:

local option := {
   type:    'option,
   label:   kCMOSerialBreak,
   opCode: opSetRequired,
   form:    'number,
   result: nil,                                 // not needed; returned
   data:    100*kMilliseconds,                  // send 100 ms break
};

Specify the length of time for the break (in the data slot) in milliseconds by
specifying an integer multiplied by the constant kMilliseconds. The
default value is 75 milliseconds.

Serial Discard Data Option
You use the serial discard data option, with label kCMOSerialDiscard, to
discard data in the input or output buffers. Discarding is useful after error
conditions, or before synchronization is achieved in serial communications.
Use this option after the endpoint is connected. Note that you can only set
this option; you cannot read the current setting, since the option performs an
action rather than setting some kind of parameter.
With modem endpoints, this option works only when Microcom Networking
Protocol (MNP) is not being used.

[p. 21-21]
The following example shows the use of this option:

local option := {
   type:     'option,
   label:    kCMOSerialDiscard,
   opCode: opSetRequired,
   form:     'template,     // not needed
   result: nil,             // not needed; returned
   data : {
      arglist: [
          true,             // discard input chars
          nil,              // but not output
      ],
      typelist: [
          'struct,
          'boolean,         // clear input buffer
          'boolean,         // clear output buffer
      ]
   }
};

The first data field controls the input buffer and the second data field
controls the output buffer. Specify true to discard data in a buffer, or nil to
leave it untouched.
The default for the input buffer is true, meaning discard characters. The
default for the output buffer is nil, meaning leave it untouched.

Serial Event Configuration Option
You use the serial event configuration option, with label
kCMOSerialEventEnables, to configure the serial tool to send an
EventHandler message to your endpoint when particular state changes
occur. You can use this option at any time.

[p. 21-22]
The following example shows the use of this option:

local option := {
   type:     'option,
   label:    kCMOSerialEventEnables,
   opCode: opSetRequired,
   form:     'template,// not needed
   result: nil,       // not needed; returned
   data : {
      arglist: [
          kSerialEventHSKiNegatedMask +
          kSerialEventHSKiAssertedMask,
                      // send event on CTS/HSKi changes
          0,          // no DCD event specified
      ],
      typelist: [
          'struct,
          'ulong,     // event masks
          'ulong,     // DCD down time, in microseconds
      ]
   }
};

The first data field specifies one or more event mask constants for state
changes that you want to trigger an event. Combine the constants, which are
shown in Table 21-9, to specify more than one event. The default value is
zero, for no events.
For the kSerialEventDCDNegatedMask event, you need to specify in the
second data field the amount of time, in microseconds, that DCD must be
negated before this event is reported. It’s common for the carrier to drop for
short periods of time during a connection, and this is a way to mask drops
that are not significant. The default value is zero.

[p. 21-23]
Table 21-9      Serial event constants

Constant                                             Value        Description
kSerialEventBreakStartedMask                         0x00000001   A serial line break
                                                                  condition is detected.
kSerialEventBreakEndedMask                           0x00000002   A serial line break
                                                                  condition ends.
kSerialEventDCDNegatedMask                           0x00000004   The DCD line is
                                                                  negated (DCD is also
                                                                  known as GPi in the
                                                                  external serial port).
kSerialEventDCDAssertedMask                          0x00000008   The DCD line is
                                                                  asserted.
kSerialEventHSKiNegatedMask                          0x00000010   The CTS line is
                                                                  negated (CTS is also
                                                                  known as HSKi in the
                                                                  external serial port).
kSerialEventHSKiAssertedMask                         0x00000020   The CTS line is
                                                                  asserted.
kSerialEventExtClkDetectEnableMask                   0x00000040   The serial tool detects
                                                                  more than 100
                                                                  transitions per second
                                                                  on the CTS line, and
                                                                  thus assumes this line
                                                                  is a clock input.

           The serial tool passes two parameters when it sends an EventHandler
           message to your endpoint. The first is the integer value 1. The second
           parameter is an integer value that indicates which event occurred, using the
           same mask bits as shown in Table 21-9. Some higher-order bits may be set as
           well, so don’t count on them being zero.
           You must provide an EventHandler method in your endpoint to receive
           the message from the serial tool. See “EventHandler” (page 20-28) for more
           information about this method.

[p. 21-24]
Serial Bytes Available Option
The serial bytes available option, with label kCMOSerialBytesAvailable,
is a read-only option that returns the number of bytes waiting to be read
from the receive buffer.
You can only use this option after the endpoint is connected.
The following example shows the use of this option:

local option := {
   type:    'option,
   label:   kCMOSerialBytesAvailable,
   opCode: opGetCurrent,
   form:    'number,
   result: nil,      // not needed; returned
   data:    0,       // returned
};

Serial Statistics Option
The serial statistics option, with label kCMOSerialIOStats, is a read-only
option that returns various software and hardware statistics related to the
serial tool.
You can only use this option after the endpoint is connected.
The following example shows the use of this option:

local option := {
   type:    'option,
   label:   kCMOSerialIOStats,
   opCode: opGetCurrent,
   form:    'template,// not needed
   result: nil,      // not needed; returned
   data : {
      arglist: [

[p. 21-25]
0,                // returned
                0,                // returned
                0,                // returned
                0,                // returned
                0,                // returned
                0,                // returned
                nil,              // returned
         ],
         typelist: [
            'struct,
            'ulong,               // parity error count
            'ulong,               // framing error count
            'ulong,               // soft overrun count
            'ulong,               // hard overrun count
            'byte,                // GPi state
            'byte,                // HSKi state
            'boolean              // external clock detect
         ]
     }
};

The fields in the serial statistics option frame are described in Table 21-10..

Table 21-10      Serial statistics option fields

Option field                      Description
parity error count                Number of parity errors encountered. Reading
                                  this value resets it to zero.1
framing error count               Number of framing errors encountered. Reading
                                  this value resets it to zero.1
soft overrun count                Number of soft overrun errors encountered.
                                  Reading this value resets it to zero.1

[p. 21-26]
Table 21-10        Serial statistics option fields (continued)

Option field                         Description
hard overrun count                   Number of hard overrun errors encountered.
                                     Reading this value resets it to zero.1
GPi state                            State of DCD (GPi) line. Zero = negated,
                                     one = asserted.
HSKi state                           State of CTS (HSKi) line. Zero = negated,
                                     one = asserted.
external clock detect                True if an external clock is detected,
                                     otherwise nil.
1   The count is cumulative from the last time the statistics were read by this option
    call, or from the time of the endpoint Open call if they haven’t been read yet.

Parity, framing, and overrun errors can all occur when receiving data. Hard
overruns occur when the serial driver doesn’t unload the data from the
hardware before it is overwritten by subsequent data. Soft overruns occur
when the endpoint doesn’t consume data fast enough and the serial tool
buffer fills up, resulting in discarded data.
Soft overruns can be avoided by using input flow control, by increasing the
serial tool’s receive buffer, and by handling the data from the serial tool in a
more efficient manner.

Serial External Clock Divide Option
The serial external clock divide option, with label
kHMOSerExtClockDivide, controls how the clock rate is divided when
using an external clock. This option is not supported by all serial chips.
You can use this option after binding your endpoint. Any changes that you
make with this option take effect at endpoint connect time. If you are already
connected and you set the clock rate with this option, you must follow the
setting of this option with the setting of the kCMOSerialIOParms
(page 21-14) and kCMOSerialBitRate (page 21-17) options.

[p. 21-27]
Note
        The serial external clock divide option is considered an
        “expert” option. ◆
        The following example shows the use of this option:

        local option := {
           type:    'option,
           label:   kHMOSerExtClockDivide,
           opCode: opSetRequired,
           form:    'byte,
           result: nil,         // not needed; returned
           data:    kSerClk_DivideBy_16,
        };

        You can use the following constants in the data slot:

        Constant                          Value            Description
        kSerClk_Default                   0x00             Use the default
        kSerClk_DivideBy_1                0x80             Divide by 1
        kSerClk_DivideBy_16               0x81             Divide by 16
        kSerClk_DivideBy_32               0x82             Divide by 32
        kSerClk_DivideBy_64               0x83             Divide by 64

Options for the Serial Tool with MNP Compression
        This section describes the options you can use to configure the serial
        communication tool with MNP compression (the MNP tool). The MNP tool
        uses all of the standard serial tool options and two additional MNP options.
        One of the MNP options, the data compression type option, is described in
        “MNP Compression Option” (page 21-61). The other is described in this
        section.

[p. 21-28]
Table 21-11 summarizes the MNP serial options.

Table 21-11     Summary of serial tool with MNP options

Label                           Value        Use when      Description
kCMOMNPCompression              "mnpc"       Before        Sets the data
                                             connecting    compression type.
kCMOMNPDataRate                 "eter"       Any time      Configures internal
                                                           MNP timers.

Serial MNP Data Rate Option
The serial MNP data rate option, with label kCMOMNPDataRate, is used by
the MNP tool to configure its internal timers. This option is required because
the serial port speed may be different than the end-to-end speed.
When using a serial MNP endpoint, you must set this option to the correct
value for MNP to function correctly. You must set this option at or before
calling your endpoint’s Connect method.
The following example shows the use of this option:

local option := {
   type:    'option,
   label:   kCMOMNPDataRate,
   opCode: opSetRequired,
   form:    'number,
   data :   2400,
};

The data slot must be set to the rate, in bps, of the raw throughput of the
serial link used by MNP. The default value is 2400 bps.

[p. 21-29]
Options for the Framed Asynchronous Serial Tool
           The framed asynchronous serial tool is a superset of the standard
           asynchronous serial tool that supports framed data. The framing is
           controlled by the two additional options used by this tool.
           Table 21-12 summarizes the additional framed asynchronous serial tool
           options.

           Table 21-12     Summary of framed serial options

Label                            Value     Use when       Description
kCMOFramingParms                 "fram"   Any time        Configures data framing
                                                          parameters.
kCMOFramedAsyncStats             "frst"   Any time        Read-only option returns the
                                                          number of bytes discarded while
                                                          looking for a valid header.

           Serial Framing Configuration Option
           The serial framing configuration option, with label kCMOFramingParms,
           configures data framing parameters. This option applies only to the framed
           asynchronous serial tool.
           The following example shows the use of this option:

           local option := {
              label: kCMOFramingParms,
              type:    'option,
              opCode: opSetRequired,
              data : {
                 arglist: [
                    unicodeDLE, // escape character

[p. 21-30]
unicodeETX, // EOM character
                true,       // syn/dle/stx header
                true,       // send crc at end
                true,       // check crc on receive
         ],
         typelist: [
            'struct,
            'char,
            'char,
            'boolean,
            'boolean,
            'boolean,
         ]
     }
};

The fields in the serial framing configuration option frame are described in
Table 21-13.

Table 21-13      Serial framing configuration option fields

Option field             Description
escape character         Specifies the character to use for escape. The
                         default value is DLE (0x10).
EOM character            Specifies the character to use for end of message.
                         The default value is ETX (0x03).
syn/dle/stx              To include the SYN/DLE/STX header, specify
header                   true. To disable this feature, specify nil.
send crc at end          To compute and send a 2-byte CRC at the end of a
                         frame, specify true. To disable this feature,
                         specify nil.
check crc on             To compute and check the 2-byte CRC at the end
receive                  of each frame, specify true. To disable this
                         feature, specify nil.

[p. 21-31]
The example above of setting the serial framing configuration option shows
        the default settings, which implement BSC framing. This kind of framing is
        shown in Figure 24-1 (page 24-5) in Newton Programmer’s Guide.

        Serial Framing Statistics Option
        The serial framing statistics option, with label kCMOFramedAsyncStats, is
        a read-only option that returns the number of bytes that have been discarded
        from the receive buffer while looking for a valid frame header. This option
        applies only to the framed asynchronous serial tool.
        The following example shows the use of this option:

        local option := {
           type:    'option,
           label:   kCMOFramedAsyncStats,
           opCode: opGetCurrent,
           form:    'number,
           result: nil, // not needed; returned
           data:    0,    // not needed; returned (# of bytes)
        };

Options for the Modem Tool
        This section describes the options that you can use with the built-in modem
        tool. Table 21-14 summarizes the modem tool options.

[p. 21-32]
Table 21-14     Summary of modem options

Label                              Value        Use When      Description
kCMOModemPrefs                     "mpre"       Any time      Configures the modem
                                                              controller.
kCMOModemProfile                   "mpro"       Any time      Override modem setup
                                                              selected in preferences.
                                                              Use when instatiating.
kCMOModemECType                    "mecp"       Any time      Specifies the type of error
                                                              control protocol to be
                                                              used in the modem
                                                              connection.
kCMOModemDialing                   "mdo"        Any time      Controls the parameters
                                                              associated with dialing.
kCMOModemConnectType               "mcto"       Any time      Configures the modem
                                                              endpoint for the type of
                                                              connection desired (voice,
                                                              fax, data, or cellular data).
kCMOModemConnectSpeed              "mspd"       After         Read-only option
                                                connecting    indicating modem to
                                                              modem raw connection
                                                              speed.
kCMOModemFaxCapabilities           "mfax"       After bind,   Read-only option
                                                before        indicating the fax service
                                                connecting    class capabilities and
                                                              modem modulation
                                                              capabilities.
kCMOModemFaxEnabledCaps            "mfec"       Any time      Determines or sets
                                                              currently enabled fax
                                                              service and modem
                                                              modulation capabilities.
kCMOModemVoiceSupport              "mvso"       After bind,   Read-only option
                                                before        indicating if the modem
                                                connecting    supports line current
                                                              sense (LCS).

[p. 21-33]
Table 21-14     Summary of modem options (continued)

Label                              Value        Use When          Description
kCMOMNPSpeedNegotiation            "mnpn"       Any time          Sets MNP data rate speed.
kCMOMNPCompression                 "mnpc"       Before            Sets the data compression
                                                connecting        type.
kCMOMNPStatistics                  "mnps"       After             Read-only option
                                                connecting        reporting performance
                                                                  statistics from the current
                                                                  MNP connection.

           Modem Address Option
           You use the modem address option, with label kCMARouteLabel, to specify
           the address to use during the connection phase. You can specify different
           routing types in this option, one of which is kPhoneNumber. You use the
           kPhoneNumber constant with the modem tool to specify that you are
           providing a phone number.
           The following example shows the use of this option:

           local option := {
                 label: kCMARouteLabel,
                 type:   'address,
                 opCode: opSetRequired,
                 data: {
                    arglist: [
                       kPhoneNumber,                       // type
                       size,                               // phone string length
                       phoneStr,                           // the phone number
                    ],
                    typelist: [
                       'struct,
                       'long,
                       'uLong,

[p. 21-34]
['array, 'char, 0],
                ]
         }
    };

Alternatively, you can call the global function MakeModemOption to
construct an address option. This function is described in
“MakeModemOption” (page 20-33).

Modem Preferences Option
You use the modem preferences option, with label kCMOModemPrefs, to
configure the modem controller. You can enable or disable certain features of
the controller with this option, which must be set before you call your
endpoint’s Bind method.
The following example shows the use of this option:

local option := {
   type:     'option,
   label:    kCMOModemPrefs,
   opCode: opSetRequired,
   form:     'template,// not needed
   data : {
      arglist: [
          true,       // connect in direct mode
          true,       // id modem
          true,       // require positive id
          true,       // use hardware cd
          true,       // use software cd
          true,       // use config string
          true,       // use dial options
          true,       // hang up at disconnect
          true,       // enable pass thru
          true,       // enable dial out stream

[p. 21-35]
19200,         // direct mode speed
                3,             // hwcd delay low speed
                15,            // hwcd delay high speed
         ],
         typelist: [
            'struct,
            'boolean,          // fConnectInDirectMode
            'boolean,          // fIdModem
            'boolean,          // fRequirePositiveId
            'boolean,          // fUseHardwareCD
            'boolean,          // fUseSoftwareCD
            'boolean,          // fUseConfigString
            'boolean,          // fUseDialOptions
            'boolean,          // fHangUpAtDisconnect
            'boolean,          // fEnablePassThru
            'boolean,          // fEnableDialOutStream
            'ulong,            // fDirectModeSpeed
            'ulong,            // fHWCDDelayLowSpeed
            'ulong,            // fHWCDDelayHighSpeed
         ]
     }
};

The fields in the modem preferences option frame are described in
Table 21-15.

[p. 21-36]
Table 21-15     Modem preferences option fields

Option Field                         Description
fConnectInDirectMode                 If true, forces the modem to connect in direct mode (no
                                     speed buffering; DTE-DCE speed is set to match
                                     DCE-DCE speed). If nil, speed buffering is used if the
                                     modem profile indicates the modem can support speed
                                     buffering. The default value is nil.
fIdModem                             If true, the modem tool executes the ID sequence in an
                                     attempt to identify which modem is connected. If the
                                     modem is identified, the modem tool configures the
                                     active modem profile accordingly. The ID sequence is run
                                     when the Bind call is made to the modem tool. Note that
                                     the modem is reset during the ID sequence using the
                                     AT&F command.
                                     If nil, the modem tool skips the ID sequence and
                                     configures the active profile to the default. In this case,
                                     the modem is not reset. The default value is true.
fRequirePositiveId                   If true, the modem tool Bind will fail if the modem is
                                     not identified successfully. If nil, and the modem tool
                                     can not identify the modem, the default profile is used,
                                     and the Bind succeeds. The default value is nil.
fUseHardwareCD                       If true, the modem tool will sense the CD line for
                                     determining loss of carrier. External modems must use a
                                     cable that connects the CD RS-232 signal to the Newton
                                     GPi serial pin (pin 7 on MessagePads). If nil, CD is
                                     ignored. The default value is true.
fUseSoftwareCD                       Ignored.
fUseConfigString                     If true, before initiating a connection, the modem tool
                                     sends the current configuration string to the modem (as
                                     determined by active modem profile and the connection
                                     type). If nil, no configuration string is sent. The default
                                     value is true.

[p. 21-37]
Table 21-15     Modem preferences option fields (continued)

Option Field                         Description
fUseDialOptions                      If true, the modem tool sets the modem dialing
                                     configuration according to current option settings. This is
                                     done before initiating a connection and after the
                                     configuration string is sent to modem. If nil, the dial
                                     configuration string is not sent to modem. The default
                                     dial configuration string is
                                     ATM1L2X4S7=060S8=001S6=003\n. The default value
                                     is true.
fHangUpAtDisconnect                  If true, the modem tool hangs up the modem using the
                                     hang-up sequence when the modem disconnects. If nil,
                                     when the modem disconnects, the modem tool does not
                                     send any commands to the modem. The default value is
                                     true.
fEnablePassThru                      If true, the modem tool connects/disconnects in
                                     pass-through mode. In pass-through mode, all modem
                                     controller functionality is disabled, and the modem tool
                                     behaves the same as a serial endpoint. If nil, the modem
                                     tool controller is enabled for normal modem tool
                                     operation. The default value is nil.
fEnableDialOutStream                 If true, enables dialing of the output stream. After
                                     connecting, all data output by modem tool client
                                     endpoint is sent to the modem as dial commands. This
                                     feature can be used for interactive dialing. If nil, the
                                     modem handles client endpoint output as normal data.
                                     The default value is nil.

[p. 21-38]
Table 21-15     Modem preferences option fields (continued)

Option Field                         Description
fDirectModeSpeed                     The speed in bits per second (bps) at which modem tool
                                     begins direct mode connection. The default value is
                                     19200 bps.
fHWCDDelayLowSpeed                   The amount of time, in seconds, that the CD line must be
                                     deasserted before considering the line disconnected. This
                                     value is used for connection speeds less than 2400 bps.
                                     The default value is 3 seconds.
fHWCDDelayHighSpeed                  The amount of time, in seconds, that the CD line must be
                                     deasserted before considering the line disconnected. This
                                     value is used for connection speeds greater than 2400
                                     bps. The default value is 15 seconds.

               Modem Profile Option
               You use the modem profile option, with label kCMOModemProfile, to
               define the characteristics of a modem. The profile is used by the modem
               controller to configure and connect the modem.
               The modem profile option specifies a number of modem characteristics,
               including the following:
               ■   whether the modem supports asynchronous speed buffering, in which
                   case CTS flow control must be supported
               ■   whether the modem supports special cellular configuration (e.g., signal
                   attenuation)
               ■   error control types supported
               ■   possible connection speeds
               ■   the highest speed supported for the DTE-DCE interface
               ■   the maximum command processing time
               ■   the configuration strings used for various types of connections
               Applications do not usually need to set this option. The modem profile is
               usually established by the modem setup, which enables a particular modem

[p. 21-39]
to work with all applications that use a modem endpoint. Users can choose
the appropriate modem setup in the modem preferences. See Chapter 25,
“Modem Setup Service,” for a description of how to write a modem setup
package.
If your application needs to customize the active modem profile, you can set
this option in the configuration options for your endpoint. You should
disable the modem ID feature in your modem preferences option by setting
the fIdModem slot in that option to nil.
The following example shows the use of this option:

local Stuffer := func(src, dst)
begin
   local count := StrLen(src);
   local index := Length(dst);
   SetLength(dst, index + count + 1);
   for i:=0 to count-1 do
      dst[index + i] := Ord(src[i]);
   dst[index + count] := 0;
   count + 1;
end;
local data := [];
local size :=
// modem id string
call Stuffer with ("pagemodem", data) +
// config string no EC
call Stuffer with ("ATE0&C1S12=12S11=60S23=5\n", data) +
// config string EC only
call Stuffer with ("AT\n", data) +
// config string EC and fallback
call Stuffer with ("AT\n", data) +
// config string EC cellular
call Stuffer with ("AT\n", data) +
// config string direct connect
call Stuffer with ("ATE0&C1S12=12S11=60S23=5\n", data);

[p. 21-40]
local option := {
   type: 'option,
   label:kCMOModemProfile,
   opCode:opSetRequired,
   form: 'template,// not needed
   data : {
      arglist: [
         nil,        // supports Cellular
         nil,        // supports EC
         nil,        // supports LCS
         true,       // direct connect only
         255,        // connect speeds
         1200,       // config speed
         2000,       // command response timeout
         40,         // max characters per command line
         25,         // inter-command delay
         size,       // modem strings length
         data,       // the strings, packed&byte-aligned
      ],
      typelist: [
         'struct,
         'boolean,   // fSupportsCellular
         'boolean,   // fSupportsEC
         'boolean,   // fSupportsLCS
         'boolean,   // fDirectConnectOnly
         'ulong,     // fConnectSpeeds
         'ulong,     // fConfigSpeed
         'ulong,     // fCommandResponseTimeOut
         'ulong,     // fMaxCharsPerCmdLine
         'ulong,     // fInterCmdDelay
         'ulong,     // fModemStringsLen
         ['array, 'byte, size], // fModemStrings

[p. 21-41]
]
                    }
               };

               The fields in the modem profile option frame are described in Table 21-16.

               Table 21-16     Modem profile option fields

Option field                          Description
fSupportsCellular                     If true, indicates that the modem profile contains an
                                      fConfigStrCellular. This string is used for
                                      cellular type data connections (e.g., turn on MNP 10).
                                      If nil, the modem profile does not contain an
                                      fConfigStrCellular. In this case, the normal data
                                      mode configuration string is used for cellular
                                      connections. The default value is nil.
fSupportsEC                           If true, indicates that the modem supports built-in
                                      error correction, and the profile contains
                                      configuration strings for error correction. The default
                                      value is nil.
fSupportsLCS                          If true, indicates that the modem supports line
                                      current sense (LCS). LCS is used for determining
                                      when a user has lifted the phone handset off hook.
                                      Applications take advantage of this feature by
                                      allowing the modem to determine when it should
                                      release the line for a voice call. If nil, the modem
                                      does not support LCS. In this case, an application can
                                      use a dialog box and user interaction to determine
                                      when to tell the modem to release the line (command
                                      ATH). The default value is nil.
fDirectConnectOnly                    If true, indicates that the modem only supports
                                      direct connect mode and can’t support speed
                                      buffering. In this case, the DTE speed must be
                                      adjusted to the modem speed after the carrier is
                                      established. If nil, indicates that the modem
                                      supports speed buffering and the use of CTS flow
                                      control. The default value is true.

[p. 21-42]
Table 21-16     Modem profile option fields (continued)

Option field                          Description
fConnectSpeeds                        Indicates speeds (in bps) at which the modem can
                                      connect. This value does not affect the modem
                                      configuration. The intention is for the application to
                                      read this value to determine the modem capabilities.
                                      The default value is 255, which represents these
                                      speeds: 300, 1200, 2400, 4800, 7200, 9600, 12000, and
                                      14400. Here are the bit flags, which are combined to
                                      yield the final value:
                                      0x00000001            300 bps
                                      0x00000002            1,200 bps
                                      0x00000004            2,400 bps
                                      0x00000008            4,800 bps
                                      0x00000010            7,200 bps
                                      0x00000020            9,600 bps
                                      0x00000040            12,000 bps
                                      0x00000080            14,400 bps
                                      0x00000100            16,800 bps
                                      0x00000200            19,200 bps
                                      0x00000400            21,600 bps
                                      0x00000800            24,000 bps
                                      0x00001000            26,800 bps
                                      0x00002000            29,000 bps
                                      0x00004000            31,400 bps
fConfigSpeed                          Indicates the speed at which to configure the modem,
                                      in bps. The default value is 19200.
fCommandResponseTimeOut               Indicates how long (in milliseconds) the modem
                                      command response state machine should wait for
                                      modem response to a command before timing out.
                                      The default value is 2000.

[p. 21-43]
Table 21-16     Modem profile option fields (continued)

Option field                          Description
fMaxCharsPerCmdLine                   Indicates the maximum number of characters per
                                      command line, not counting the AT prefix and the
                                      ending carriage return. The modem controller uses
                                      this number to ensure the dial string does not exceed
                                      the modem’s capability. If the number of characters in
                                      the dial string exceeds this number, the dial string
                                      will be split into multiple commands, with a
                                      semicolon (;) appended to the intermediate dial string
                                      commands. The default value is 40.
fInterCmdDelay                        Indicates the minimum amount of delay required
                                      between modem commands, in milliseconds. This is
                                      the time from last response received to next command
                                      sent. The default value is 25.
fModemStringsLen                      Indicates the length of the modem strings in the
                                      fModemStrings field (packed together byte-aligned
                                      and null terminated). This value includes the
                                      termination characters.
fModemStrings                         An array of bytes that contains the modem
                                      configuration strings shown in Table 21-17. You can
                                      create this array with the Stuffer function shown in
                                      the example.

               Table 21-17 shows the modem configuration strings in the fModemStrings
               field of the modem profile option.

               Table 21-17     Modem profile configuration strings

               Configuration string           Explanation
               Modem id string                Modem response to the ATI4 command. If the
                                              modem responds with more than one result
                                              string, you can specify only one string. The
                                              default value is unknown.

[p. 21-44]
Table 21-17     Modem profile configuration strings (continued)

Configuration string           Explanation
Config string no EC            Modem command string used to configure the
                               modem for a non-error-corrected connection.
                               Uses speed buffering. This string is used for
                               FAX connections. The default value is
                               "ATE0&C1S12=12W2&K3&Q6\n".
Config string EC only          Modem command string used to configure the
                               modem for an error corrected connection. Uses
                               speed buffering. This string should be nil for
                               modems that do not support error correction.
                               The default value is nil.
Config string EC and           Modem command string used to negotiate for
fallback                       error correction. If error-correction negotiation
                               fails, the modem falls back to a
                               non-error-corrected connection. Uses speed
                               buffering. This string should be nil for
                               modems that do not support error correction.
                               The default value is nil.
Config string EC               Modem command string used to configure the
cellular                       modem to connect over a cellular connection.
                               This command should be used to turn on MNP
                               10 and power attenuation. Uses speed buffering.
                               This string should be nil for modems that do
                               not support error correction. The default value
                               is nil.
Config string direct           Modem command string used to configure the
connect                        modem to connect in direct mode. Speed
                               buffering is disabled. After connecting in data
                               mode, the DTE speed is adjusted to match the
                               modem speed. The default value is
                               "ATE0&C1S12=12W2&K0&Q0\n"

[p. 21-45]
Modem Error Control Type Option
The modem error control type option, with label kCMOModemECType,
specifies the type of error control protocol to use in the modem connection. If
you specify more than one type of error control protocol, the modem tool
uses precedence to determine which type of error control protocol to use for
the connection.
The following pseudo-code shows how the modem tool determines which
error control protocol to use when you specify more than one:

if (External EC is enabled) then
   begin
       if (No EC is enabled) then
          use fConfigStrECAndFallback
       else
          use fConfigStrECOnly
   end
else usefConfigStrNoEC;

// attempt MNP connection
if (MNP connection fails)
   begin
       if (No EC is enabled)
          fallback to normal connection
       else
          disconnect
   end
else
   connected with MNP

[p. 21-46]
Note
           Cellular connections take precedence over external error
           control. In other words, if the connection type is cellular,
           as specified by the modem dialing option,
           fConfigStrCellular is used even if external error
           control is enabled separately. The modem dialing option is
           described in “Modem Dialing Option” (page 21-47). ◆
           You must set the modem error control option at instantiation time. The
           following example shows the use of this option:

           local option := {
              type:    'option,
              label:   kCMOModemECType,
              opCode: opSetNegotiate,
              form:    'number,
              data :   kModemECProtocolNone,
           };

           The possible values for the data slot are listed in Table 21-18. Note that these
           values can be combined together to specify multiple error control types. The
           default is kModemECProtocolMNP+kModemECProtocolNone.

           Table 21-18     Modem error control type

Constant                            Value             Description
kModemECProtocolNone                0x00000001        No error control.
kModemECProtocolMNP                 0x00000002        Use internal MNP class 4.
kModemECProtocolExternal            0x00000008        Use external modem’s built-in
                                                      error control.
kModemECInternalOnly                0x00000010        Connect with internal error control
                                                      only; overrides other settings.

[p. 21-47]
What happens when a reliable connection cannot be established depends on
which error control types you specify. If you include
kModemECProtocolNone in your specification, then the modem tool “falls
back” to a connection with no error control. If you do not include
kModemECProtocolNone in your specification and a reliable connection
cannot be established, the connection fails.
If you specify kModemECInternalOnly, the Newton’s internal error control
is used. This setting takes precedence over the other error control types.
Modem setups have two configuration strings for error control: one with
fall-back to no error control, the other with error control only. If you have
kModemECProtocolMNP or kModemECProtocolExternal specified, then
which string is used depends on whether you have
kModemECProtocolNone specified: if you do, the fallback string is used; if
you don’t, the error-control-only string is used.

Modem Dialing Option
You use the modem dialing option, with label kCMOModemDialing, to
control the parameters associated with dialing. You must set this option in
your call to the endpoint Connect method or after the endpoint is connected.
Rather than setting the modem dialing option manually, you should use the
global function MakeModemOption, which is described in
“MakeModemOption” (page 20-33). This method reads the user preferences
and builds the modem dialing option frame for you.
The following example shows the use of this option:
local option := {
   type:     'option,
   label:    kCMOModemDialing,
   opCode: opSetRequired,
   form:     'template,// not needed
   data : {
      arglist: [
          true,       // speaker on

[p. 21-48]
true,          // detect dial tone
                true,          // detect busy
                true,          // dtmf tone dialing
                nil,           // manual dial
                2,             // speaker volume
                2,             // wait for carrier in seconds
                2,             // wait for blind dial in seconds
                2,             // comma delay in seconds
                2,             // ring to answer after in rings
                10,            // the country ID
                nil,           // use fConfigStrCellular
         ],
         typelist: [
            'struct,
            'boolean,          // fSpeakerOn
            'boolean,          // fDetectDialTone
            'boolean,          // fDetectBusy
            'boolean,          // fDTMFToneDialing
            'boolean,          // fManualDial
            'char,             // fSpeakerVolume
            'byte,             // fWaitForCarrier
            'byte,             // fWaitBeforeBlindDial
            'byte,             // fCommaDelay
            'byte,             // fRingToAnswerAfter
            'ulong,            // fCountryId
            'boolean,          // fCellularConnection
         ]
     }
};

[p. 21-49]
The fields in the modem dialing option frame are described in Table 21-19.

               Table 21-19     Modem dialing option fields

Option Field                         Description
fSpeakerOn                           If true, the modem speaker is turned on during the
                                     carrier establishment (ATM1). If nil, the speaker is off
                                     (ATM0). The default value is true.
fDetectDialTone                      If true, the modem detects and requires a dial tone before
                                     dialing (ATX4 or ATX2, depending on fDetectBusy). If
                                     nil, dial tone is not detected or required. In this case, the
                                     modem waits fWaitBeforeBlindDial seconds and
                                     then dials (ATX3 or ATX1, depending on
                                     fDetectDialTone). The default value is true.
fDetectBusy                          If true, the modem detects the busy signal and reports
                                     this with the BUSY result (ATX4 or ATX3, depending on
                                     the value of fDetectDialTone). If nil, the busy signal is
                                     ignored and the BUSY result code is not used (ATX2 or
                                     ATX1, depending on value of fDetectDialTone). The
                                     default value is true.
fDTMFToneDialing                     If true, the modem uses DTMF dialing (ATDT…). If nil,
                                     the modem uses pulse dialing (ATDP…). The default value
                                     is true.
fManualDial                          If true, the modem goes off-hook to connect without
                                     dialing a number (e.g., ATDT). If nil, a phone number is
                                     required to originate a modem connection. The default
                                     value is nil.
fSpeakerVolume                       Modem speaker level. This value is used in the ATLn
                                     command. Use one of the following:
                                     kSpeakerVolumeLow              "1"
                                     kSpeakerVolumeMedium           "2"
                                     kSpeakerVolumeHigh             "3"
                                     Note that these are one-character strings. The default value
                                     is kSpeakerVolumeMedium.

[p. 21-50]
Table 21-19     Modem dialing option fields (continued)

Option Field                         Description
fWaitForCarrier                      The amount of time, in seconds, that the modem waits to
                                     establish carrier before going off-hook. This value sets
                                     modem register S7. The default value is 55.
fWaitBeforeBlindDial                 The amount of time, in seconds, that the modem waits
                                     after going off-hook until dialing when dial tone is not
                                     required (when fDetectDialTone is nil). This value
                                     sets modem register S6. The default value is 3.
fCommaDelay                          The amount of time, in seconds, that the modem pauses in
                                     dialing when a comma is encountered in the dial string.
                                     This value sets modem register S8. The default value is 1.
fRingToAnswerAfter                   The number of rings after which to answer when waiting
                                     for an incoming call. This value sets modem register S0.
                                     The default value is 2.
fCountryId                           The current location of the user, derived from the Time
                                     Zones setting. The following values are defined, based on
                                     the country codes:
                                     kUSACountryId                 1
                                     kCanadaCountryId              10
                                     kJapanCountryId               81
                                     The default value is kUSACountryId.
fCellularConnection                  Indicates that the fConfigStrCellular string from the
                                     Modem Profile Option should be used.

               ▲ WA R N I N G
               Some modem setups are written exclusively for cellular
               modems, which means that you must only set the value of
               fCellularConnection to true if you are also specifying
               your own modem profile that includes an
               fCellularConnection string. ▲

[p. 21-51]
Modem Connection Type Option
You use the modem connection type option, with label
kCMOModemConnectType, to configure the modem endpoint for the type of
connection desired. The modem tool distinguishes among voice connections,
fax connections, data connections, and cellular data connections.
For voice connections, the modem tool acts as an auto-dialer. The modem is
taken off-hook, the number is dialed, and the modem returns to command
mode without attempting to establish the carrier.
For fax connections, the modem tool configures the modem in EIA/TIA 578
Service Class One mode; Class One commands are then used to send a fax.
For data connections, the modem tool configures and connects the modem
according to the modem tool’s current configuration (for example active
modem profile, modem preferences).
If more than one type of connection is enabled, the modem tool initiates the
connection type with the highest precedence. The connection precedence
order is voice (highest), fax, and data (lowest).
When listening for a connection, voice takes precedence. If both data and fax
are enabled, the type of connection is determined by the modem
handshaking.
You must set this option before or in the call to your endpoint’s Connect
method.
The following example shows the use of the modem connection type option:

local option := {
   type:     'option,
   label:    kCMOModemConnectType,
   opCode: opSetRequired,
   form:     'template,// not needed
   data : {
      arglist: [
          nil,     // voice enabled
          nil,     // fax enabled

[p. 21-52]
true,       // data enabled
                nil,        // reserved
                nil,        // immediate connection
         ],
         typelist: [
            'struct,
            'boolean, // fVoiceEnable
            'boolean, // fFaxEnable
            'boolean, // fDataEnable
            'boolean, // reserved
            'boolean, // fImmediate
         ]
     }
};

The fields in the modem connection type option frame are described in
Table 21-20.

Table 21-20      Modem connection type option fields

Option Field            Description
fVoiceEnable            If true, enables voice connection (auto-dial with
                        modem). The default value is nil.
fFaxEnable              If true, enables fax connection. The default value
                        is nil.
fDataEnable             If true, enables data connection. The default value
                        is true.
fImmediate              If true, go off-hook immediately after configuring the
                        modem. The dialing step (or when listening, the waiting
                        for ring step) is skipped. The default value is nil.

[p. 21-53]
Modem Connection Speed Option
You use the modem connect speed option, with label
kCMOModemConnectSpeed, to retrieve the modem-to-modem raw
connection speed, in bps. This value is not a measure of throughput, which
can vary because of compression, but instead is a measure of the raw bit rate
of the modem-to-modem connection. This option is read only. The intended
use is for determining modem connection speed, while the modem is
connected. You can only use this option when the endpoint is in the
connected state.
The following example shows the use of this option:

local option := {
   type:    'option,
   label:   kCMOModemConnectSpeed,
   opCode: opGetCurrent,
   form:    'number,
   data :   0,
};

Modem Fax Capabilities Option
You use the modem fax capabilities option, with label
kCMOModemFaxCapabilities, to determine the fax service class
capabilities and modem modulation capabilities. You can only use this
option after the endpoint Bind call. This is a read-only option that returns
the values for the modem.
The following example shows the use of the modem fax capabilities option:

local option := {
   type:    'option,
   label:   kCMOModemFaxCapabilities,
   opCode: opGetCurrent,
   form:    'template,// not needed

[p. 21-54]
data : {
        arglist: [
           0,
           0,
           0,       // returned
           0,       // returned
           0,       // returned
           0,       // returned
           0,       // returned
        ],
        typelist: [
           'struct,
           'ulong, // fServiceId
           'ulong, // fExtendedResult
           'ulong, // fServiceClass
           'ulong, // fTransmitDataMod
           'ulong, // fTransmitHDLCDataMod
           'ulong, // fReceiveDataMod
           'ulong, // fReceiveHDLCDataMod
        ]
     }
};

[p. 21-55]
The fields in the modem fax capabilities option frame are described in
               Table 21-21.

               Table 21-21     Modem fax capabilities option fields

Option field                         Description
fServiceClass                        Indicates which fax service classes are supported by the
                                     modem. The following service classes can be returned:
                                     Constant                    Value            Meaning

                                     kModemFaxClass0             0x00000001       no fax service
                                     kModemFaxClass1             0x00000002       Class 1 fax
                                     kModemFaxClass2             0x00000004       Class 2 fax
                                     kModemFaxClass2_0           0x00000008       Class 2.0 fax
fTransmitDataMod                     Indicates transmit modulations supported by the
                                     AT+FTM=x command. See Table 21-22 (page 21-56) for
                                     possible return values. The array of possible values needs
                                     to be combined together.
fTransmitHDLCDataMod                 Indicates transmit HDLC modulations supported by the
                                     AT+FTH=x command. See Table 21-22 for possible return
                                     values. The array of possible values needs to be combined
                                     together.
fReceiveDataMod                      Indicates receive modulations supported by the
                                     AT+FRM=x command. See Table 21-22 for possible return
                                     values. The array of possible values needs to be combined
                                     together.
fReceiveHDLCDataMod                  Indicates receive HDLC modulations supported by the
                                     AT+FRM=x command. See Table 21-22 for possible return
                                     values. The array of possible values needs to be combined
                                     together.

[p. 21-56]
The fax modulation return values are shown in Table 21-22.

Table 21-22     Modem fax modulation return values

Constant               Value              Description
kV21Ch2Mod             0x00000001         V.21 (300 bps)
kV27Ter24Mod           0x00000002         V.27 ter (2400 bps)
kV27Ter48Mod           0x00000004         V.27 ter (4800 bps)
kV29_72Mod             0x00000008         V.29 (7200 bps)
kV17_72Mod             0x00000010         V.17 (7200 bps)
kV17st_72Mod           0x00000020         V.17 short train (7200 bps)
kV29_96Mod             0x00000040         V.29 (9600 bps)
kV17_96Mod             0x00000080         V.17 (9600 bps)
kV17st_96Mod           0x00000100         V.17 short train (9600 bps)
kV17_12Mod             0x00000200         V.17 (12000 bps)
kV17st_12Mod           0x00000400         V.17 short train (12000 bps)
kV17_14Mod             0x00000800         V.17 (14400 bps)
kV17st_14Mod           0x00001000         V.17 short train (14400 bps)

Modem Fax Enabled Capabilities Option
You use the modem fax enabled capabilities option, with label
kCMOModemFaxEnabledCaps, to determine or set which fax service class
capabilities and modem modulation capabilities are enabled. You can use
this option at any time.

Note
This option is available only with System Software
version 2.1 or later. ◆

[p. 21-57]
The slots in the modem fax enabled capabilities option are the same as the
slots in the modem fax capabilities option described in the previous section
(page 21-53). You use this option to constrain which hardware capabilities
you want used for your application or to determine which capabilities are
currently enabled.
You don’t normally need to set this option because the modem setup chosen
by the user handles it. For example the “Moto Cellular” modem setup
constrains the fax send/receive speed to 4800 baud. For information about
writing modem setup packages, see “Defining a Modem Setup” (page 25-5)
in Newton Programmer’s Guide.
The following example shows the use of the modem fax capabilities option:

local option := {
   type:     'option,
   label:    kCMOModemFaxEnabledCaps,
   opCode: opSetCurrent,
   form:     'template,// not needed
   data : {
      arglist: [
          nil,
          0,
          kModemFaxClass0 + kModemFaxClass1
             + kModemFaxClass2 + kModemFaxClass2_0,
          kV17st_14Mod + kV17_14Mod + kV17st_12Mod
             + kV17_12Mod + kV17st_96Mod + kV17_96Mod
             + kV17st_72Mod + kV17_72Mod + kV29_96Mod
             + kV29_72Mod + kV27Ter48Mod + kV27Ter24Mod,
          kV21Ch2Mod,
          kV17st_14Mod + kV17_14Mod + kV17st_12Mod
             + kV17_12Mod + kV17st_96Mod + kV17_96Mod
             + kV17st_72Mod + kV17_72Mod + kV29_96Mod
             + kV29_72Mod + kV27Ter48Mod + kV27Ter24Mod,
          kV21Ch2Mod,

[p. 21-58]
],
         typelist: [
            'struct,
            'ulong, // fServiceId
            'ulong, // fExtendedResult
            'ulong, // fServiceClass
            'ulong, // fTransmitDataMod
            'ulong, // fTransmitHDLCDataMod
            'ulong, // fReceiveDataMod
            'ulong, // fReceiveHDLCDataMod
         ]
     }
};

Modem Voice Support Option
You use the modem voice support option, with label
kCMOModemVoiceSupport, to determine if the modem supports line
current sense (LCS). If the modem is capable of supporting LCS, it
automatically releases the phone line by going on hook when the user lifts
the handset when a voice connection is made with the modem tool.
A modem that supports LCS ignores the ATH0 command when auto-dialing
for a voice connection. Instead, it waits until it senses the current draw when
the handset is lifted. If the active modem does not support LCS, the modem
goes on-hook when the modem endpoint Disconnect call is made. If the
user has not lifted the handset when the Disconnect call is made, the
phone call is terminated. This option is read-only and is valid only after the
endpoint Bind call.
The following example shows the use of this option:

local option := {
   type:    'option,
   label:   kCMOModemVoiceSupport,
   opCode: opGetCurrent,

[p. 21-59]
form:    'template,           // not needed
     data : {
        arglist: [
           true,                   // supports LCS
        ],
        typelist: [
           'boolean,               // fSupportsLCS
        ]
     }
};

The single Boolean field in the data slot returns true if the modem
supports LCS and nil if it does not.

MNP Speed Negotiation Option
You use the MNP speed negotiation option, with label
kCMOMNPSpeedNegotiation, to control the MNP speed negotiation. If you
use this option before or when connecting, the modem tool negotiates with
the remote end to change the data speed to the specified level. After
connecting, you can determine the connection speed by getting the current
value with the serial MNP data rate option, which is described in “Serial
MNP Data Rate Option” (page 21-28).

Note
You can only use this option if you are using the Newton’s
built-in MNP software, which means that you must be using
the kModemECInternalOnly error control type. ◆
You typically use the serial configuration option (page 21-14) to establish the
connection parameters and then use the serial data rate option (page 21-17)
to change speeds during later negotiations. If you use both options in the
same call, the speed ends up at the rate specified by the latter option in the
option array.

[p. 21-60]
The speed shift is negotiated in the link request (LR) packet and is fully
backwards compatible; previous implementations that don’t support this
feature simply ignore the speed negotiation LR parameter.

Note
The MNP link request packets are sent at the original
connect speed (set with either the serial configuration or
serial data rate options). When you use this MNP speed
negotiation option, it negotiates the MNP data rate speed,
and the serial port speed is set to this value. ◆
The following example shows the use of the MNP speed negotiation option:

local option := {
   type:     'option,
   label:    kCMOMNPSpeedNegotiation,
   opCode: opSetNegotiate,
   form:     'template, // not needed
   data : {
      arglist: [
          57600,         // speed in bps
      ],
      typelist: [
          'struct,
          'long,         // fSpeed
      ]
   }
};

The single integer field in the data slot specifies the desired data rate speed
in bps. The default value is 57600.

[p. 21-61]
MNP Compression Option
You use the MNP compression option, with label kCMOMNPCompression, is
to configure the data compression options in the modem tool. Data
compression can only be supported on MNP connections. The modem tool
supports V.42bis compression and MNP Class 5 compression.
The type of compression used during a connection must be negotiated with
the remote connection end. If both V.42bis and MNP Class 5 compression
types are enabled, the compression used for the connection is negotiated
with the remote end. V.42bis compression is given top priority, followed by
MNP Class 5. If neither compression scheme can be used, the connection can
be made with no compression. This option must be set at or before the
endpoint Connect call.

Note
You can only use this option if you are using the Newton’s
built-in MNP software, which means that you must be using
the kModemECInternalOnly error control type. ◆
The following example shows the use of this option:

local option := {
   type:    'option,
   label:   kCMOMNPCompression,
   opCode: opSetRequired,
   form:    'number,
   data :   kMNPCompressionNone,             // no compression
};

[p. 21-62]
The possible values for the data slot are listed in Table 21-23. Note that these
values can be combined to specify multiple compression types. The default
value is all three values combined together.

Table 21-23     MNP compression type

Constant                           Value        Description
kMNPCompressionNone                0x00000001   No compression.
kMNPCompressionMNP5                0x00000002   Use MNP class 5 compression.
kMNPCompressionV42bis              0x00000008   Use V.42bis compression.

MNP Data Statistics Option
You use the MNP data statistics option, with label kCMOMNPStatistics, to
retrieve performance statistics from the current MNP connection. This is a
read-only option. You can use this option after your endpoint is connected.

Note
You can only use this option if you are using the Newton’s
built-in MNP software, which means that you must be using
the kModemECInternalOnly error control type. ◆
The following example shows the use of this option:

local option := {
   type:     'option,
   label:    kCMOMNPStatistics,
   opCode: opGetCurrent,
   form:     'template, // not needed
   data : {
      arglist: [
          0,             // adapt value
          0,             // lt retrans count
          0,             // lr retrans count

[p. 21-63]
0,                 // total retransmissions
        0,                 // rcv broken total
        0,                 // force ack total
        0,                 // rcv async err total
        0,                 // frames received
        0,                 // frames transmitted
        0,                 // bytes received
        0,                 // bytes transmitted
        0,                 // write bytes in
        0,                 // write bytes out
        0,                 // read bytes in
        0,                 // read bytes out
        0,                 // write flush count
],
typelist: [
   'struct,
   'ulong,                 // fAdaptValue
   'ulong,                 // fLTRetransCount
   'ulong,                 // fLRRetransCount
   'ulong,                 // fRetransTotal
   'ulong,                 // fRcvBrokenTotal
   'ulong,                 // fForceAckTotal
   'ulong,                 // fRcvAsyncErrTotal
   'ulong,                 // fFramesRcvd
   'ulong,                 // fFramesXmited
   'ulong,                 // fBytesRcvd
   'ulong,                 // fBytesXmited
   'ulong,                 // fWriteBytesIn
   'ulong,                 // fWriteBytesOut
   'ulong,                 // fReadBytesIn
   'ulong,                 // fReadBytesOut
   'ulong,                 // fWriteFlushCount
]

[p. 21-64]
}
};

The fields in the MNP data statistics option frame are described in
Table 21-24.

Table 21-24     MNP data statistics option fields

Option field                   Description
fAdaptValue                    Maximum size data packet when the connection
                               supports adaptive packet sizing (Class 4). The
                               default value is 196.
fLTRetransCount                Number of times current data packet (LT) has
                               been retransmitted. The default value is 0.
fLRRetransCount                Retransmission count for connect packet (LR -
                               link request). The default value is 0.
fRetransTotal                  Total number of LT frame retransmissions during
                               connection. The default value is 0.
fRcvBrokenTotal                Total number of broken frames received during
                               connection. The default value is 0.
fForceAckTotal                 Total number of forced acknowledgments during
                               connection. The default value is 0.
fRcvAsyncErrTotal              Total number of serial driver async errors
                               (overruns) received during connection. The
                               default value is 0.
fFramesRcvd                    Total number of frames received during
                               connection. The default value is 0.
fFramesXmited                  Total number of frames transmitted during
                               connection. The default value is 0.
fBytesRcvd                     Total number of data bytes received during
                               connection. Includes packet header/tail. The
                               default value is 0.

[p. 21-65]
Table 21-24     MNP data statistics option fields (continued)

         Option field                    Description
         fBytesXmited                    Total number of data bytes transmitted during
                                         connection. Includes packet header/tail. The
                                         default value is 0.
         fWriteBytesIn                   Total number of user data bytes transmitted
                                         during connection (before compression). The
                                         default value is 0.
         fWriteBytesOut                  Total number of user data bytes transmitted
                                         during connection (after compression). The
                                         default value is 0.
         fReadBytesIn                    Total number of user data bytes received during
                                         connection (before decompression). The default
                                         value is 0.
         fReadBytesOut                   Total number of user data bytes received during
                                         connection (after decompression). The default
                                         value is 0.
         fWriteFlushCount                Number of flush calls to V.42bis compressor
                                         during connection. The default value is 0.

Options for the Infrared Tool
         This section describes the options that you can use with the infrared (IR) tool.
         Table 21-25 summarizes the infrared tool options.

[p. 21-66]
Table 21-25     Summary of infrared options

Label                            Value       Use when          Description
kCMOSlowIRConnect                “irco”      When              Controls how the
                                             initiating,       connection is made
                                             connecting,
                                             or listening
kCMOSlowIRProtocolType           “irpt”      After             Read-only option returns
                                             connecting        the protocol and speed of
                                             or accepting      the connection
kCMOSlowIRStats                  “irst”      After             Read-only option returns
                                             connecting        statistics about the data
                                             or accepting      received and sent

           Infrared Connection Option
           The infrared connection option, with label kCMOSlowIRConnect, controls
           how the infrared connection is made. You can set it in the Instantiate,
           Bind, or Connect methods.
           The following example shows the use of this option:

           local option := {
              label: kCMOSlowIRConnect,                  // "irco"
              type: 'option,
              opCode: opSetNegotiate,
              data: {
                 arglist: [ connect ],
                 typelist: [ 'ulong ]
              }
           };

[p. 21-67]
The connect field is interpreted as a series of bit flags. The connect field
bit flags are as follows:

Constant                        Value     Description
kNormalConnect                  0         Normal connection, if set.
irSymmetricConnect              1         Allows symmetric connection, if set.
irActiveConnection              2         This bit is set by the infrared tool to
                                          indicate the type of connection made.

The kNormalConnect constant indicates that the infrared tool should
connect normally as controlled by the use of the Connect or Listen calls. If
you use the Connect call, the tool connects in active mode, expecting the
remote device to be listening passively. If you use the Listen call, the tool
connects in passive mode, expecting the remote device to be connecting
actively.
The irSymmetricConnect constant indicates that the tool should open in
symmetric mode; that is, the Connect call can act either as a Connect or a
Listen, depending on what the remote side is doing. If the remote side is
also attempting to open an active connection (via Connect) then the local
side opens as if Listen had been called instead.
You can determine in which state the tool was actually opened by looking at
the second bit, irActiveConnection. If this bit is set, the tool opened as
the active side (Connect). If this bit is cleared, the tool opened as the passive
side (Listen).

Infrared Protocol Type Option
The infrared protocol type option, with label kCMOSlowIRPRotocolType,
is a read-only option that reports the protocol and speed of the current
infrared connection. You can use this option after the endpoint is connected
or accepted.

[p. 21-68]
The following example shows the use of this option:

local option := {
   label:    kCMOSlowIRProtocolType,                    // "irpt"
   type:     'option,
   opCode: opGetCurrent,
   data: {
      arglist: [
          protocol,
          options
      ],
      typelist: [
          'ulong,
          'ulong
      ]
   }
};
The possible values for the protocol field are as follows:

Constant                        Value     Description
kUsingNegotiateIR               0         The tool is negotiating a connection
                                          using the negotiation protocol (Sharp
                                          protocol with Apple extensions). No
                                          connection has been made.
kUsingSharpIR                   1         A connection has been made to a
                                          Sharp OZ/IQ or similar device using
                                          the standard Sharp protocol.
kUsingNewton1                   2         A connection has been made to a
                                          Newton 1.x device using the Sharp
                                          protocol with Apple extensions.
kUsingNewton2                   4         A connection has been made to a
                                          Newton 2.x device using the Sharp
                                          protocol with Apple extensions.

[p. 21-69]
The possible values for the options field are as follows:

Constant               Value      Description
kUsing9600             1          Connection speed is 9600 bps
kUsing19200            2          Connection speed is 19200 bps
kUsing38400            4          Connection speed is 38400 bps

The infrared tool uses the Sharp Infrared protocol. Because of the
characteristics of this protocol, Apple recommends setting sendFlags to
kPacket+kEOP every time you send data. If you don’t set sendFlags to
this value, the protocol only sends after 512 bytes of data are queued up. This
queuing means input scripts do not terminate when you expect them to. For
the receiving side, the queuing means you will terminate after every output
if you set useEOP to true. If you are using byteCount, you should set
useEOP to nil if you want to trigger on byteCount instead of EOP.
For more information on sendFlags see “Output Spec Frame” (page 20-10).
For more information on useEOP and byteCount, see “Input Spec
Termination Frame” (page 20-16).

Infrared Statistics Option
The infrared statistics option, with label kCMOSlowIRStats, is a read-only
option that reports various statistics on the current infrared connection. You
can use this option after the endpoint is connected or accepted.
The following example shows the use of this option:

local option := {
   label:    kCMOSlowIRStats,              // "irst"
   type:     'option,
   opCode: opGetCurrent,
   data: {
      arglist: [
          dataPacketsIn,
          checkSumErrs,

[p. 21-70]
dataPacketsOut,
                dataRetries,
                falseStarts,
                serialErrs,
                protocolErrs
        ],
     typelist: [
        'ulong,
        'ulong,
        'ulong,
        'ulong,
        'ulong,
        'ulong,
        'ulong
        ]
     }
};

The fields in the infrared statistics option frame are described in Table 21-26.

Table 21-26      Infrared statistics option fields

Option field                Description
dataPacketsIn               Number of data packets received.
checkSumErrs                Number of checksum errors in received packets.
dataPacketsOut              Number of data packets sent.
dataRetries                 Number of retries performed while sending.

[p. 21-71]
Table 21-26     Infrared statistics option fields (continued)

           Option field               Description
           falseStarts                Not used.
           serialErrs                 Number of bytes with parity or framing errors or
                                      serial chip buffer overruns.
           protocolErrs               Number of unexpected or out-of-sequence packets.
                                      These can occur because a packet was garbled in
                                      transmission and the two sides became
                                      unsynchronized.

Options for the AppleTalk Tool
           This section describes the options that you can use with the AppleTalk tool.
           Table 21-27 summarizes the AppleTalk tool options.

           Table 21-27     Summary of AppleTalk options

Label                               Value          Use When                Description
kCMARouteLabel                      “rout”         When                    Sets an AppleTalk NBP
                                                   connecting              address.
                                                   or listening
kCMOAppleTalkBuffer                 “bsiz”         When                    Sets the size of the send,
                                                   connecting,             receive, and attention
                                                   listening, or           buffers.
                                                   accepting

[p. 21-72]
Table 21-27     Summary of AppleTalk options (continued)

Label                              Value        Use When          Description
kCMOSerialBytesAvailable           “sbav”       After             Read-only option
                                                connecting        returns the number of
                                                                  bytes available in the
                                                                  receive buffer.
kCMSAppleTalkID                    “atlk”       For               Specifies AppleTalk
                                                instantiation     tool type.
kCMOEndpointName                   “endp”       For               Specifies AppleTalk
                                                instantiation     endpoint. Must be used
                                                                  as above.

           AppleTalk Address Option
           The AppleTalk address option, with label kCMARouteLabel, specifies the
           AppleTalk NBP address. You must specify this option when connecting or
           listening.
           The following example shows the use of this option:

           local NBPStr := "PrinterName:Laserwriter@zone";// address
           local size := StrLen(NBPStr);

           local opt := {
              label:    kCMARouteLabel,
              type:     'address,
              opCode: opSetRequired,
              data: {
                 arglist: [
                     kNamedAppleTalkAddress, // type
                     kNamedAppleTalkAddress, // named addr type
                     kDefaultLink,           // = "sltk"
                     size,                   // length
                     NBPStr,                 // NBP string

[p. 21-73]
],
          typelist: [
             'struct,
             'long,
             'long,
             ['array, 'char, 4],
             'ulong,
             ['array, 'unicodeChar, 0],
          ]
     }
};

You need to set the size and the NBP string. The value of size is the length in
bytes of the NBP string that you are passing.
You must pass the kCMARouteLabel option to the ADSP's Connect and
Listen methods. For Connect, the option value specifies to whom you are
connecting. For Listen, the option value specifies who you are.
Alternatively, you can construct an address option by calling the
MakeAppletalkOption function, which is described in
“MakeAppleTalkOption” (page 20-33).

AppleTalk Buffer Size Option
The AppleTalk buffer size option, with label kCMOAppleTalkBuffer,
specifies the sizes of the send, receive, and attention buffers. You must
specify a separate option for each buffer type. You can set this option in
conjunction with the Connect, Listen, or Accept methods.
The buffer types are identified by integers, as follows:

Buffer type           Identifier     Default size
Send                  kSndbuffer     511
Receive               kRevBuffer     511
Attention             kAtnBuffer     0

[p. 21-74]
The following example shows the use of this option:

local opt := {
   label:    kCMOAppleTalkBuffer,
   type:     'option,
   opCode: opSetRequired,
   data: {
      arglist: [
          kBufferType,   // kSndbuffer, kRevBuffer,
                         // or kAtnBuffer
          kSize,         // buffer size in bytes
      ],
      typelist: [
          'struct,
          'ulong,
          'long,
      ]
   }
};

AppleTalk Bytes Available Option
The AppleTalk bytes available option, with label
kCMOSerialBytesAvailable, is a read-only option that the number of
bytes waiting to be read from the receive buffer. You can use this option after
the endpoint is connected.
The following example shows the use of this option:

local option := {
   type:    'option,
   label:   kCMOSerialBytesAvailable,
   opCode: opGetCurrent,
   form:    'number,
   result: nil,      // not needed; returned

[p. 21-75]
data:            0,         // returned
};

AppleTalk Tool Type Option
The AppleTalk tool type option, with label kCMSAppleTalkID, specifies
which AppleTalk tool to use. At the current time you must use the ADSP
tool. You must specify this option at instantiation time and you must specify
exactly as shown in the following example:

local option := {
   type:    'option,
   label:   kCMSAppleTalkID,
   type:    'option,
   opCode: opSetRequired,
   form:    'template,
   data:     {
      arglist: ["adsp"],      // or KCMOAppleTalkADSP
               typelist:[
                  'struct
                  ['array, 'char, 4]
                  ]
   },
};

▲ WA R N I N G
You must specify the AppleTalk tool type option in your
Instantiate call for the AppleTalk tool. You must specify
this option exactly as shown above for your connection to
work. ▲

[p. 21-76]
AppleTalk Endpoint Name Option
        The AppleTalk endpoint name option, with label kCMOEndpointName,
        specifies which built-in endpoint the AppleTalk tool is to use. You must
        specify this option at instantiation time and you must specify exactly as
        shown in the following example:

        local option := {
           type:    'option,
           label:   kCMOEndpointName,
           opCode: opSetRequired,
           form:    'template,
           data:    {
              arglist: [kADSPEndpoint],
              typelist: [
                       'struct
                       ['array, 'char, 0]
                       ]
              }
        };

        ▲ WA R N I N G
        You must specify the AppleTalk endpoint name option in
        your Instantiate call for the AppleTalk tool. You must
        specify this option exactly as shown above for your
        connection to work. ▲

AppleTalk Functions
        This section describes the global functions you can use to obtain the
        addresses of other devices on an AppleTalk network.

[p. 21-77]
AppleTalk Driver Functions
This section describes the functions you can use to open and close the
AppleTalk drivers. For more information about these drivers, see “AppleTalk
Functions” (page 24-12) in Newton Programmer’s Guide.

OpenAppleTalk
OpenAppleTalk()
Opens the AppleTalk drivers and returns zero if successful. You can call
OpenAppleTalk as many times are you like. Be sure to call
CloseAppleTalk at least as many times as you call OpenAppleTalk.
If AppleTalk is already open, the OpenAppleTalk function increments a
counter and returns 0.
You do not need to call OpenAppleTalk to access zone information. The
zone information function open and close AppleTalk if necessary.

CloseAppleTalk
CloseAppleTalk()
Closes the AppleTalk drivers and returns zero if successful. You can call
CloseAppleTalk as many times as you like. If AppleTalk is not open, this
call does nothing. If the open counter is 1, this call closes the AppleTalk
drivers; otherwise, it decrements the open count.
You do not need to call CloseAppleTalk to access zone information. The
zone information function open and close AppleTalk if necessary.

AppleTalkOpenCount
AppleTalkOpenCount()
Returns the open count for the AppleTalk drivers. A return value of 0 means
the drivers are closed.

[p. 21-78]
Functions for Obtaining AppleTalk Zone Information
This section describes the global functions you can use to obtain zone
information.

HaveZones
HaveZones()
Returns true if a connection exists and zones are available. Returns nil if
there are no zones available.
If the AppleTalk drivers are not opened, this function automatically opens
and then closes them.

GetMyZone
GetMyZone()
Returns a string naming the current AppleTalk zone. A return value of "*"
identifies the default zone, which usually means that no AppleTalk router
was found.
If the AppleTalk drivers are not opened, this function automatically opens
and then closes them.

GetZoneList
GetZoneList()
Returns an array containing strings of all the existing zone names, or returns
nil if no zones are available, which usually means that no AppleTalk router
was found.
If the AppleTalk drivers are not opened, this function automatically opens
and then closes them.

[p. 21-79]
GetNames
GetNames(fromWhat)
Returns a string or an array of names based on the fromWhat parameter.
fromWhat              A network address in the form name:type@zone.
If fromWhat is a string, GetNames returns a string; if fromWhat is an array,
GetNames returns an array of names.
The following example shows the use of this function:

#4415501 "Idiot Savante:LaserWriter@RD1/
NewHaven-LocalTalk"

GetNames(GetUserConfig('currentPrinter).printerName)
#4417791 "Idiot Savante"

GetZoneFromName
GetZoneFromName(fromWhat)
Returns the zone name as a string based on the fromWhat parameter
fromWhat              A network address in the form name:type@zone.
The following example shows the use of this function:

GetZoneFromName(
            GetUserConfig('currentPrinter).printerName)
#44184A9 "RD1/NewHaven-LocalTalk"

NBPStart
NBPStart(entity)
Begins a lookup of network entities, as specified by the entity parameter.
If the AppleTalk drivers are not opened, this function automatically opens
and then closes them.

[p. 21-80]
The NBPStart function returns a lookup ID that is used with the other NBP
functions described in this section. This function returns nil if the lookup
cannot be started.
entity                A string specifying the type of entity to search for and
                      the zones in which to search. The entity string must
                      have the form "name:type@zone". You can use the wild
                      card characters "*"to identify the local zone, "=" to
                      match all strings, and "≈" (Option–x) to match a
                      partially specified string. For example
                      "=:≈Laser≈@*" searches for all entities whose type
                      contains the string "Laser" in the local zone. The
                      characters ";" and "@" are reserved to separate the
                      name from the type and the type from the zone,
                      respectively.
To get the names of the entities that are found, use the NBPGetNames
function. For example, to look for LaserWriters in the current zone, use the
following code:

lookupID := NBPStart("=:LaserWriter@*");
NBPGetNames(lookupID);

NBPGetCount
NBPGetCount(lookupID)
Returns the number of entities found by the currently running NBP lookup.
lookupID              The lookup ID returned by the NBPStart function used
                      to start this lookup.
The following example shows the use of this function:

lookupID := NBPStart("=:LaserWriter@*");
NBPGetCount(lookupID);

[p. 21-81]
NBPGetNames
NBPGetNames(lookupID)
Returns an array of strings that are the names found by NBPStart.
lookupID               The lookup ID returned by the NBPStart function used
                       to start this lookup.
For an example of using this function, see NBPStart.

NBPStop
NBPStop(lookupID)
Terminates a lookup started by NBPStart, returning 0 if successful, or
-10067 if not. NBPStop automatically closes the AppleTalk drivers.
lookupID               The lookup ID returned by the NBPStart function used
                       to start this lookup.

NetChooser Methods
This section describes the methods you can use with the Net Chooser. For
more information on using the Net Chooser, see “The Net Chooser”
(page 24-13) in Newton Programmer’s Guide.

OpenNetChooser
NetChooser:OpenNetChooser(zone, lookupName, startSelection,who,
connText, headerText, lookforText)
Displays the chooser view.
zone                   A string identifying the pre-defined AppleTalk zone;
                       specify nil for the current zone.
lookupName             A string identifying the name of the entity to be looked
                       up.
startSelection         A string identifying the name of an entity to be selected
                       as the default.

[p. 21-82]
who                   An identifier naming the context that does the
                              notification; self specifies the current context.
        connText              The string to be placed in the button that will select the
                              service.
        headerText            The string to be placed in the title string, and also in
                              possible notifications.
        lookforText           A string that informs the user what the chooser is trying
                              to find. The lookforText is appended to the string
                              "Looking for". This string appears while the list is
                              being assembled, or when the user chooses Change
                              Zone.
        The following example shows the use of this method:

        GetRoot().NetChooser:openNetChooser(nil,"=:LaserWriter@",
        nil, self, "Use printer, sir", "Printer", "printers");

        NetworkChooserDone
        myChooser:NetworkChooserDone(currentSelection, currentZone)
        To obtain the user’s selection, you need to provide a method called
        NetworkChooserDone. This method must have the above format.
        currentSelection      Returns the selected entity
        currentZone           Returns the currently selected AppleTalk zone.

Options for Resource Arbitration
        This section describes the resource arbitration options. For more information
        about using these options, see “Resource Arbitration Options” (page 24-10)

[p. 21-83]
in Newton Programmer’s Guide. Table 21-28 summarizes the resource
           arbitration options.

           Table 21-28      Summary of resource arbitration options

Label                    Value        Use When           Description
kCMOPassiveClaim         "cpcm"       Before bind        Specifies whether your tool claims
                                                         resources actively or passively
kCMOPassiveState           "cpst"     Typically on       Specifies whether your tool
                                      listen             releases resources

           Passive Claim Option
           The resource-passive claim option, with label kCMOPassiveClaim, specifies
           whether or not a communications tool is claiming its resources passively.
           The following example shows the use of this option:

           {
                label:    kCMOPassiveClaim,
                type:     'option,
                opCode: opSetRequired,
                data: {
                     arglist: [
                       true,    // passively claim modem
                   ],
                   typelist: [
                       kStruct,
                       kBoolean,
                   ]
                }
           },

[p. 21-84]
If the data value is true, the communications tool is claiming its resources
passively. If the data value is nil, the tool is claiming its resources actively,
which means that another application cannot claim those resources.

Passive State Option
The resource-passive state option, with label kCMOPassiveClaim, specifies
whether or not your communications tool is currently in a state in which it
can release resources.
The following example shows the use of this option:

{
     label: kCMOPassiveState,
     type:   'option,
     opCode: opSetRequired,
     data: {
        arglist: [
           true,    // passively claim modem
        ],
        typelist: [
           kStruct,
           kBoolean,
        ]
     }
},

If the data value is true, the communications tool is willing to relinquish
use of its passively claimed resources. If the data value is nil, the
communications tool is not willing to relinquish use of its passively claimed
resources.
