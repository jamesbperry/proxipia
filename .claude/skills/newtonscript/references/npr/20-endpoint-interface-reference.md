# Newton Programmer's Reference 2.0, Chapter 20: Endpoint Interface Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 20-1]
EndpointInterfaceReference20

                      This chapter provides reference information for all the symbols, constants,
                      data structures, protos, methods, and global functions available for working
                      with the Endpoint interface.

              Constants and Symbols
                      This section describes constants and symbols that your application uses to
                      interact with the Endpoint interface.

                      Data Form Symbols
                      The symbols in Table 20-1 specify how data is interpreted and handled by
                      the Endpoint interface.

[p. 20-2]
Table 20-1      Data form symbols

Data form             Description
'char                 Data is converted to or from Unicode, using the endpoint
                      encoding slot.
'number               For sending or receiving data, or getting or setting endpoint
                      options, the data is interpreted as a NewtonScript 30-bit
                      integer using 4 bytes.
'string               For receiving data or getting endpoint options, the data is
                      converted to Unicode using the endpoint encoding slot
                      and returned as a NewtonScript character string with a
                      termination byte. For sending data, the NewtonScript
                      character string is converted from Unicode using the
                      encoding slot. The termination byte is not sent.
'bytes                For receiving data or getting endpoint options, the data is
                      returned as an array of unsigned single-byte values. For
                      sending data, only the low-order bytes are used (the data is
                      truncated).
'binary               No conversion done.
'template             Used to exchange data with a service that expects C-type
                      data, such as when setting communication tool options.
'frame                For output, the frame is flattened into a stream of bytes
                      prior to being sent, and for input, the byte stream is
                      unflattened and returned as a frame.

Data Type Symbols
The symbols in Table 20-2 specify the data types that can be specified in the
typelist array when using data of the 'template form.

[p. 20-3]
Table 20-2      Typelist data type symbols

Data type              Description
'long                  Signed long integer
'ulong                 Unsigned long integer
'short                 16-bit unsigned short integer
'byte                  8-bit unsigned byte
'char                  8-bit character (translated to/from Unicode)
'unicodechar           16-bit Unicode character
'boolean               8-bit plain Boolean value
'struct                An aggregate structure, padded to a long word
'array                 An aggregate array

Option Opcode Constants
The constants described in Table 20-3 are used in the opCode slot of an
endpoint option frame to specify how the option is to be set or gotten.

Table 20-3      Option opcode constants

Constant                  Value      Description
opSetNegotiate            256        Sets the option, but the system may
                                     substitute different values
opSetRequired             512        Sets the option, but fails if not possible
opGetDefault              768        Gets the default option value
opGetCurrent              1024       Gets the current option value

[p. 20-4]
Endpoint Error Code Constants
            Endpoint error code constants are described in Table 20-4.

            Table 20-4      Endpoint error code constants

Constant                                        Value       Description
kCommScriptNoActiveInputSpec                    -54000      An active input spec is required
kCommScriptBadForm                              -54001      Error in the form slot of an
                                                            input spec
kCommScriptZeroLengthData                       -54002      Trying to send zero-length data
kCommScriptExpectedSpec                         -54003      An input spec is required
kCommScriptInvalidOption                        -54004      The option you tried to set was
                                                            missing
kCommScriptInvalidEndSequence                   -54005      Error in the endSequence slot
                                                            of an input spec
kCommScriptInappropriatePartial                 -54006      Used the Partial method with
                                                            a bad input spec, or unable to
                                                            do a partial input
kCommScriptInappropriateTermination             -54007      Error in termination slot of
                                                            input spec
kCommScriptInappropriateTarget                  -54008      Error in target slot of input
                                                            spec
kCommScriptInappropriateFilter                  -54009      Error in filter slot of input
                                                            spec
kCommScriptExpectedTarget                       -54010      Attempted to receive binary
                                                            data with no target object
                                                            specified
kCommScriptExpectedTemplate                     -54011      Attempted to send or receive
                                                            template data without a
                                                            template specified

[p. 20-5]
Table 20-4      Endpoint error code constants (continued)

Constant                                        Value        Description
kCommScriptInputSpecAlreadyActive               -54012       Tried to set an input spec when
                                                             one was already active
kCommScriptInvalidProxy                         -54013       Invalid value in filter proxy of
                                                             input spec
kCommScriptNoEndpointAvailable                  -54014       Endpoint object is missing
kCommScriptInappropriateCall                    -54015       Method not supported, or called
                                                             inappropriately
kCommScriptCharNotSingleByte                    -54016       The character specified in the
                                                             filter proxy of the input spec is
                                                             more than a single byte

            Option Error Code Constants
            Option error code constants are described in Table 20-5.

            Table 20-5      Option error code constants

Constant                          Value      Description
kCommOptionFailure                -54021     Option failed
kCommOptionPartSuccess            -54022     Option set, but set value is different from
                                             requested value
kCommOptionReadOnly               -54023     Set attempted on read-only option
kCommOptionNotSupported           -54024     Option not supported
kCommOptionBadOpCode              -54025     Invalid option opcode
kCommOptionNotFound               -54026     Option not found
kCommOptionTruncated              -54027     One or more requested options missing

[p. 20-6]
Endpoint State Constants
The constants described in Table 20-6 are the possible return values of the
endpoint State method.

Table 20-6      Endpoint state constants

Constant              Value    Description
kUninit               0        Uninitialized
kUnbnd                1        Unbound
kIdle                 2        Idle
kOutCon               3        Outgoing connection pending
kInCon                4        Incoming connection pending (Listen
                               method has completed but you have not
                               yet called Accept or Disconnect)
kDataXfer             5        Data transfer
kOutRel               6        Outgoing release pending
kInRel                7        Incoming release pending (connection
                               released by the remote side)
kInFlux               8        State is changing
kOutLstn              9        Listen method pending

Other Endpoint Constants
Additional constants used in the Endpoint interface are described in
Table 20-7.

[p. 20-7]
Table 20-7      Other endpoint constants

        Constant              Value       Description
        kNoTimeout            0           Set no time-out for a request
        kEOP                  0           Send or receive flag; marks the last packet
        kMore                 1           Send or receive flag; more data is coming
        kPacket               2           Send or receive flag; data is in packets (framed)

Data Structures
        This section describes the data structures that your application uses to
        interact with the Endpoint interface.

        Endpoint Option Frame
        An endpoint option frame selects the communication tool to use, controls its
        configuration and operation, and returns result code information from each
        endpoint method call. Note that multiple option frames can be specified
        together in an array, but arrays cannot be nested.

        Slot descriptions
        type                      The type of option, which can be 'service, 'option,
                                  or 'address.
        label                     The option identifier, which is dependent on the
                                  communication tool. Usually it is a four-character string
                                  that identifies the option. Constants are defined for all
                                  the different options for the built-in communication
                                  tools. For details, see Chapter 24, “Built-in
                                  Communications Tools.”

[p. 20-8]
opCode                A constant indicating how the tool should handle the
                      option request. Possible values include the following:
                      opSetRequired
                                      Indicates that the request must fail if the
                                      service is unable to honor it (for example,
                                      setting a bps rate of 1.2 million). Note that
                                      other options in the options array are
                                      processed even though one or more may
                                      fail.
                      opSetNegotiate
                                      Indicates that the service can substitute a
                                      “reasonable” value if the requested value
                                      is unacceptable.
                      opGetDefault
                                      Indicates that the system is to return the
                                      default settings.
                      opGetCurrent
                                      Indicates that the system is to return the
                                      current settings.
form                  A symbol identifying the data form to be used in
                      interpreting the data slot. You don’t need to specify
                      this slot because the default value 'template applies
                      to all options.
result                A result code, set on return from the endpoint method.
                      This slot is ignored if you set it; it is documented here
                      only because it is added to the option frame returned by
                      endpoint methods that can set options. The possible
                      result codes are listed in Table 20-5 (page 20-5).
data                  The option data. All the built-in communication tools
                      expect data of the 'template form. This consists of a
                      frame containing arglist and typelist arrays. For
                      more information on the template data form, see the
                      section “Template Data Form” beginning on page 23-5
                      in Newton Programmer’s Guide.

[p. 20-9]
Callback Spec Frame
A callback spec frame controls whether an endpoint method executes
synchronously or asynchronously. It also defines a time-out and contains a
CompletionScript method that is called when the endpoint operation
completes.

Slot descriptions
async                 A Boolean value. If true, then the request is posted
                      asynchronously. This slot is optional and defaults to
                      nil. It is evaluated only at the time the endpoint
                      method is called.
reqTimeout            An integer specifying the time, in milliseconds, that the
                      system should allow for the request to complete. If you
                      use this slot, specify an integer greater than 30. If a
                      time-out expires for an asynchronous request, that
                      request and all outstanding requests are canceled. This
                      slot is optional, defaults to kNoTimeout, and is
                      evaluated only at the time the method is called. This slot
                      is ignored if the callback spec is used with the Cancel
                      method, since time-outs don’t apply to Cancel.
The following method is also defined in a callback spec frame.

CompletionScript
callbackSpec:CompletionScript(endpoint, options, result)
Sent to a callback spec frame when an asynchronous request completes.
endpoint              The endpoint associated with the request.
options               A frame containing the returned options for those
                      requests that support the options parameter.
result                The result code. If no error occurred, this parameter is
                      set to nil.
The CompletionScript method's return value is not used.

[p. 20-10]
The CompletionScript slot in a callback spec is evaluated every time the
CompletionScript message is to be sent.

Output Spec Frame
An output spec frame is simply a type of callback spec frame with a few
additional slots tailored specifically for the Output method. These
additional slots allow you to pass flags and to define the output data form.
This section describes only slots that are not included in the standard
callback spec frame.

Slot descriptions
sendFlags             Special protocol flags provided for certain
                      communication tools. This slot is optional and defaults
                      to kMore. Other possible values include kPacket and
                      kEOP. (For more details, see the section “Sending Data”
                      beginning on page 23-11 in Newton Programmer’s Guide.)
form                  A symbol defining how to translate the data being sent.
                      The value can be 'string, 'bytes, 'binary,
                      'number, 'frame, or 'template. By default, this slot
                      is set to 'string, 'bytes, or 'binary, depending on
                      the embedded NewtonScript type information. For
                      more information, see the section “Data Forms”
                      beginning on page 23-4 in Newton Programmer’s Guide.
target                A slot used only when form is set to 'binary. This slot
                      contains a frame with the following two slots:
                      offset          An integer that is the offset from the
                                      beginning of the binary object at which to
                                      begin sending data.
                      length          An integer specifying the length of the
                                      data to send, in bytes.
                      For more information on sending binary data and using
                      this slot, see the section “Working With Binary Data”
                      beginning on page 23-20 in Newton Programmer’s Guide.

[p. 20-11]
Input Spec Frame
The input spec frame defines what kind of data you are looking for,
termination conditions that control when the input should be stopped, and
callback methods to notify you when input is stopped or other conditions
occur.

Slot descriptions
form                  A symbol identifying the input data form. This slot
                      defaults to 'string, and is evaluated when the input
                      spec is set. You can override the default setting by using
                      these other values: 'char, 'number, 'bytes,
                      'binary, 'template, or 'frame. For more
                      information on these data forms, see the section “Data
                      Forms” beginning on page 23-4 in Newton Programmer’s
                      Guide.
target                A frame defining additional information pertaining to
                      'template and 'binary data forms. This frame is
                      described in the section “Input Spec Target Frame”
                      (page 20-15).
termination           A frame defining input termination conditions. This
                      frame is described in the section “Input Spec
                      Termination Frame” (page 20-16).
discardAfter          An integer that sets the input buffer size. If this buffer
                      overflows, then the oldest bytes are discarded. The
                      default value of this slot is 1024. Note that if you have
                      set the termination.byteCount slot, or if the byte
                      count is determined automatically, the value of this slot
                      is ignored. This slot is evaluated only at the time the
                      input spec is set.
rcvFlags              Certain communication tools require framed receiving.
                      To use framed receiving, you must set this slot to
                      kPacket; otherwise, set this slot to nil or don’t
                      include it at all.
reqTimeout            An integer specifying the time, in milliseconds, of
                      inactivity to allow during input. If there is no input for
                      the specified interval, the time-out expires, the input is

[p. 20-12]
terminated, and the CompletionScript message is
               sent to the input spec frame. This slot is optional,
               defaults to kNoTimeout, and is evaluated only at the
               time the SetInputSpec method is called. If you use
               this slot, specify an integer greater than 30.
filter         A frame defining how incoming data is to be processed.
               This frame is described in the section “Input Spec Filter
               Frame” (page 20-17).
rcvOptions     An array of one or more communication tool options
               associated with the receive request. If you have just one
               option frame, you can specify it directly, without
               enclosing it in an array.
partialFrequency
               An integer specifying the frequency, in milliseconds, at
               which the input data buffer should be checked. If new
               data exists in the buffer, the PartialScript message
               is sent. You must set this slot if you wish to use the
               PartialScript method, as the default value is 0. This
               slot is evaluated only at the time the input spec is set.
In addition to the slots listed here, you can define the following methods in
the input spec frame:
■   InputScript, which is called when one of the data input termination
    conditions is met
■   PartialScript, which is called periodically at the frequency defined by
    the partialFrequency slot to allow you to sample the incoming data
■   CompletionScript, which is called when the input is terminated
    unexpectedly
These methods are described in the following subsections.

[p. 20-13]
InputScript
inputSpec:InputScript(endpoint, data, terminator, options)
Sent to the input spec frame when one of the data termination conditions has
been met, or when the Input method is called.
endpoint              The endpoint associated with the receive request.
data                  The data that meets the input conditions is returned in
                      this parameter, formatted as specified by the form slot
                      of the input spec. Note that if you had set the target
                      slot of the input spec, data would be the target frame’s
                      data object.
terminator            A frame specifying the condition that caused the input
                      to terminate. Note that this data is irrelevant for the data
                      forms 'frame and 'template, since input terminates
                      automatically for them. If this argument is nil, it
                      indicates that the InputScript message was sent as a
                      result of invoking the Input method. The following
                      slots are included:
                      condition A symbol specifying the name of the slot
                                     in the input spec termination frame
                                     that caused the input to terminate (for
                                     example, 'byteCount). If input was
                                     terminated by the Input method, this slot
                                     is set to nil.
                      index          The value of the index into the
                                     termination.endSequence array, if
                                     this was the condition that caused
                                     termination.
                      byteCount The number of bytes received.
options               The processed options originally set in the rcvOptions
                      slot of the input spec. This parameter is nil if the
                      rcvOptions slot is nil. For more information on the
                      rcvOptions slot, see the section “Specifying Receive
                      Options” beginning on page 23-17 in Newton
                      Programmer’s Guide.

[p. 20-14]
The return value of the InputScript method is ignored by the system.
In the input spec, the InputScript slot is evaluated when the
SetInputSpec message is sent to the endpoint, and every time the
InputScript message is sent to the input spec.
If the terminator argument is nil, it indicates that the InputScript
message was sent as a result of invoking the Input method. In this case, the
input spec is still active and you cannot set another one by calling
SetInputSpec. If you want to cancel the current input spec, you must use
Cancel to do so.
The current input spec (and therefore, the current InputScript method)
remains in effect after the InputScript method returns, unless you call
SetInputSpec to change the input spec. This feature maximizes
performance if the same input spec can be used for each receive.

PartialScript
inputSpec:PartialScript(endpoint, data)
Sent to the input spec frame periodically, at the interval defined by the
partialFrequency slot.
endpoint              The endpoint associated with the receive request.
data                  All of the data currently in the input buffer is returned
                      in this parameter, formatted as specified by the form
                      slot of the input spec.
In the input spec, the PartialScript slot is evaluated every time the
PartialScript message is sent.
This method can be used only for data formatted with the input data forms
'string or 'bytes.

[p. 20-15]
CompletionScript
inputSpec:CompletionScript(endpoint, options, result)
Sent to an input spec frame when the input spec completes in an unexpected
manner (for example, as a result of a time-out expiring or the Cancel
method).
endpoint              The endpoint associated with the request.
options               This parameter is not currently used; you can ignore it.
result                The result code.
The CompletionScript method's return value is not used.
The CompletionScript slot in an input spec is evaluated every time the
CompletionScript message is to be sent.

Input Spec Target Frame
This section describes in detail the target slot of an input spec frame. The
target slot itself contains a frame defining additional information
pertaining to the data form of the input.

Slot descriptions
arglist               The arglist array specification for the template. This
                      slot must be defined only for 'template data forms.
                      You provide placeholder values in the array, which is
                      filled in with actual data when it is received.
typelist              The typelist array specification for the template. This
                      slot must be defined only for 'template data forms.
                      This slot is evaluated as needed.
data                  The binary object, virtual binary object, or string into
                      which received data is placed. This slot must be defined
                      for 'binary data forms only. It is evaluated as needed
                      and is modified based on the received data.
offset                An integer specifying the offset within the binary object
                      at which the received binary data is to be written. The
                      offset is 0 by default. This slot is used only for binary
                      data and is evaluated when the input spec is set.

[p. 20-16]
Input Spec Termination Frame
This section describes in detail the termination slot of an input spec
frame. The termination slot itself contains a frame defining input
termination conditions.
The slots are listed here in order of precedence. They are evaluated only at
the time the input spec is set.

Slot descriptions
byteCount             An integer indicating a number of bytes. If you know
                      how many bytes you’re expecting, specify that number
                      here. Don't define this slot if you don't want to
                      terminate input after a specified number of bytes.
endSequence           One or more objects, known as a termination sequence,
                      to look for in the incoming data stream. This slot can
                      hold a single character, a string, a number, or an array of
                      bytes. Or, you can specify an array of these elements,
                      where each element in the array defines a separate
                      termination sequence.
useEOP                Set this slot to true to terminate input based on a
                      transport-level end-of-packet (EOP) indicator;
                      otherwise, set it to nil. If this slot is set to true, and an
                      EOP indicator is detected, input is terminated. Specify
                      this slot only if the input spec rcvFlags slot includes
                      the kPacket flag. Moreover, if the rcvFlags slot
                      includes the kPacket flag and you do not specify the
                      useEOP slot, the system effectively sets useEOP to the
                      default value true.

                      Note
                      If you set the kPacket flag and set the useEOP slot to
                      true, you cannot also use the byteCount slot in the
                      termination frame—if you do, byteCount will be
                      ignored. In this case, only an EOP indicator will
                      terminate input. If you do want to use the byteCount

[p. 20-17]
slot with the kPacket flag, set the useEOP slot to nil.
                      In the latter case, the remote system should send an
                      EOP indicator with every packet, though input won’t
                      terminate until the byteCount condition is met. ◆

Input Spec Filter Frame
This section describes in detail the filter slot of an input spec frame. The
filter slot itself contains a frame defining how incoming data is to be
processed, or filtered.

Slot descriptions
byteProxy             One or more characters or bytes in the input stream to
                      be replaced by zero or one characters. This slot is
                      evaluated only at the time the input spec is set. Specify
                      an array of one or more frames. Each frame must have
                      the following slots:
                      byte          The single-byte character or byte to be
                                    replaced.
                      proxy         The single-byte character or byte to be
                                    used instead. This slot can also be nil,
                                    meaning that the original byte is to be
                                    removed completely from the input
                                    stream.
sevenBit              Set to true to specify that the high-order bit of every
                      incoming byte be stripped (“zeroed out”). This slot is
                      evaluated only at the time the input spec is set, and its
                      default value is nil.

Note
An input spec filter can be used with all data forms except
'binary. ◆

[p. 20-18]
Protos
         This section describes endpoint protos.

         protoBasicEndpoint
         This is the basic endpoint object that encapsulates the details of a connection
         and contains methods that perform communication operations.

         Slot descriptions
         encoding              A constant specifying a translation table to be used for
                               the translation of all data to and from Unicode (the data
                               representation on Newton). By default, this slot is set to
                               kMacRomanEncoding. This slot is evaluated only
                               when the endpoint is instantiated.
         The methods in protoBasicEndpoint are described in the following
         subsections.

         Instantiate
         endpoint:Instantiate(endpoint, options)
         Instantiates an endpoint.
         endpoint              A reference to the endpoint you’ve defined.
         options               An array containing a complete set of endpoint option
                               frames. For more information, see the section “Endpoint
                               Options” beginning on page 23-7 in Newton
                               Programmer’s Guide.
         The return value of this method is a clone of the array passed in the options
         parameter. The result slot in each option frame is set with a result code for
         the option.
         This method is synchronous.

[p. 20-19]
Bind
endpoint:Bind(options, bindCallback)
Binds the endpoint to its local address and claims the needed system
resources. When used synchronously, this method waits for the binding to be
made before returning. When used asynchronously, this method posts the
binding request and then returns. After the binding is made or fails, the
system calls your callback method.
options               An array of one or more option frames.
bindCallback          A callback spec frame containing a method to be called
                      when the request completes. Both the callback spec and
                      the async slot within it must be defined if you want the
                      Bind method to complete asynchronously. If you want
                      to use this method synchronously, without a callback,
                      specify nil for this parameter. For details on callback
                      spec frames, see “Callback Spec Frame” (page 20-9).
When this method is called synchronously, its return value is a clone of the
array passed in the options parameter. The result slot in each option frame
is set with a result code for the option.

UnBind
endpoint:UnBind(unbindCallback)
Releases the system resources and local address. When used synchronously,
this method waits for the unbinding to complete before returning. When
used asynchronously, this method posts the unbinding request and then
returns. After the unbinding is complete or fails, the system calls your
callback method.
unbindCallback        A callback spec frame containing a method to be called
                      when the request completes. Both the callback spec and
                      the async slot within it must be defined if you want the
                      UnBind method to complete asynchronously. If you
                      want to use this method synchronously, without a
                      callback, specify nil for this parameter. For details on

[p. 20-20]
callback spec frames, see “Callback Spec Frame”
                      (page 20-9).
You must disconnect the endpoint before sending this message to unbind it.

Dispose
endpoint:Dispose()
Closes the endpoint and deallocates the underlying endpoint structures. This
method is synchronous.
You must disconnect and unbind the endpoint before sending this message
to dispose it.

Connect
endpoint:Connect(options, connectCallback)
Initiates a connection to the remote system. When used synchronously, this
method waits for the connection to be made before returning. When used
asynchronously, this method posts the connection request and then returns.
After the connection is made or fails, the system calls your callback method.
options               An array of one or more option frames.
connectCallback       A callback spec frame containing a method to be called
                      when the request completes. Both the callback spec and
                      the async slot within it must be defined if you want the
                      Connect method to complete asynchronously. If you
                      want to use this method synchronously, without a
                      callback, specify nil for this parameter. For details on
                      callback spec frames, see “Callback Spec Frame”
                      (page 20-9).
When this method is called synchronously, its return value is a clone of the
array passed in the options parameter. The result slot in each option frame
is set with a result code for the option.
Note that if you are connecting to receive data, you must set up your first
input spec by calling SetInputSpec after a connection has been established
(either by Connect or Accept).

[p. 20-21]
Listen
endpoint:Listen(options, listenCallback)
Listens for a connection request from the remote system.
After the connection request is received, you must call the Accept or
Disconnect method to accept or reject the connection. When used
synchronously, this method waits for the connection request to be received
before returning. When used asynchronously, this method posts the listen
request and then returns. After the connection request is received or this
method fails, the system calls your callback method.
options                An array of one or more option frames.
listenCallback         A callback spec frame containing a method to be called
                       when the request completes. Both the callback spec and
                       the async slot within it must be defined if you want the
                       Listen method to complete asynchronously. If you
                       want to use this method synchronously, without a
                       callback, specify nil for this parameter. For details on
                       callback spec frames, see “Callback Spec Frame”
                       (page 20-9).
When this method is called synchronously, its return value is a clone of the
array passed in the options parameter. The result slot in each option frame
is set with a result code for the option.

Accept
endpoint:Accept(options, acceptCallback)
Accepts a connection after a connection request was received by the Listen
method.
When used synchronously, this method waits for the connection to be
established before returning. When used asynchronously, this method posts
a request to establish a connection and then returns. After the connection is
established or this fails, the system calls your callback method.
options                An array of one or more option frames.

[p. 20-22]
acceptCallback         A callback spec frame containing a method to be called
                       when the request completes. Both the callback spec and
                       the async slot within it must be defined if you want the
                       Accept method to complete asynchronously. If you
                       want to use this method synchronously, without a
                       callback, specify nil for this parameter. For details on
                       callback spec frames, see “Callback Spec Frame”
                       (page 20-9).
When this method is called synchronously, its return value is a clone of the
array passed in the options parameter. The result slot in each option frame
is set with a result code for the option.
Note that if you are accepting a connection to receive data, you must set up
your first input spec by calling SetInputSpec after you have accepted the
connection.

Disconnect
endpoint:Disconnect(cancelPending, disconnectCallback)
Disconnects a connection.
When used synchronously, this method waits for the connection to be
disconnected before returning. When used asynchronously, this method
posts a request to disconnect a connection and then returns. After the
connection is disconnected or this fails, the system calls your callback
method.
cancelPending          Set to true to specify that all outstanding requests
                       should be canceled. Set to nil to wait for all pending
                       output requests to complete before disconnecting. Note
                       that if you set this parameter to nil, and an input spec
                       is pending after all other requests have completed, the
                       input spec is then canceled.
disconnectCallback     A callback spec frame containing a method to be called
                       when the request completes. Both the callback spec and
                       the async slot within it must be defined if you want the
                       Disconnect method to complete asynchronously. If

[p. 20-23]
you want to use this method synchronously, without a
                      callback, specify nil for this parameter. For details on
                      callback spec frames, see “Callback Spec Frame”
                      (page 20-9).
For more discussion on canceling, see the section “Canceling Operations”
beginning on page 23-21 in Newton Programmer’s Guide.

Note
This method incorporates both the Disconnect and
Release methods from system software version 1. When
the cancelPending parameter is set to true, this method is
similar to the old Disconnect method. When the
cancelPending parameter is set to nil, this method is similar
to the old Release method. ◆

Output
endpoint:Output(data, options, outputSpec)
Sends the specified data.
data                  The data to be sent.
options               An array of one or more option frames.
outputSpec            An output spec containing a method to be called when
                      the Output method completes, as well as other options.
                      Both the output spec and the async slot within it must
                      be defined if you want the Output method to complete
                      asynchronously. If you want to use this method
                      synchronously, without a callback, specify nil for this
                      parameter. For details on output spec frames, see
                      “Output Spec Frame” (page 20-10).
When this method is called synchronously, its return value is a clone of the
array passed in the options parameter. The result slot in each option frame
is set with a result code for the option.
Note that when sending data with the Output method, you can take
advantage of the default data forms by not explicitly specifying a data form

[p. 20-24]
in the output spec. NewtonScript objects have type information embedded in
their values, allowing the system to select appropriate default data forms for
different kinds of data being sent. For example, if you are sending string data
and you don’t specify the data form, the 'string data form is used by
default.
The Output method also lets you specify the data as an array. For instance, if
you specify a 'number data form, you can specify the data parameter as an
array whose elements are numbers. Other forms you can send as arrays are
'string, 'template, 'char, and 'binary. (You cannot send arrays of
arrays or arrays of the form 'frame.)
If you do not specify the form slot (to use the default form), you can specify
the data parameter as a heterogeneous array whose elements are characters,
strings, numbers, or binary objects. This is a convenient way for you to
concatenate similar calls to the Output method into a single call.

SetInputSpec
endpoint:SetInputSpec(inputSpec)
Sets the specified input spec as the active input spec.
inputSpec             The input spec frame to be set as active. Specifying nil
                      indicates you don’t want to post a new input spec. For
                      details on input spec frames, see “Input Spec Frame”
                      (page 20-11).
If you call the SetInputSpec method and an input spec is already active, a
kCommScriptInputSpecAlreadyActive error results. To prevent this
error, you must first call the Cancel method to cancel the current input spec.

▲ WA R N I N G
The Cancel method aborts all pending asynchronous
operations on the endpoint. Use it with caution. ▲

[p. 20-25]
Input
endpoint:Input()
Causes the InputScript message to be sent to the current input spec. All
data in the input buffer is formatted and passed to the InputScript
method, and the input buffer is cleared. Note that the input spec is not
terminated.
You use this method only when receiving data of the forms 'string and
'bytes.
An input spec must be active at the time this method is called, or the method
throws an exception with the error kCommScriptNoActiveInputSpec.

IMPORTANT
Do not call this method in a polling loop to look for
incoming data. The Newton communications architecture
requires a return to the main event loop in order to process
incoming data from the endpoint’s underlying
communication tool. The Input method is included as an
alternate way of retrieving data from the incoming data
buffer, not as a way to implement synchronous data
receives. ▲

Partial
endpoint:Partial()
Returns all data in the input buffer, formatted according to the input data
form specified in the input spec. The data is not removed from the input
buffer. Use FlushPartial if you want to clear the input buffer.
You use this method only when receiving data of the forms 'string and
'bytes.
An input spec must be active at the time this method is called, or the method
throws an exception with the error kCommScriptNoActiveInputSpec.

[p. 20-26]
IMPORTANT
Do not call this method in a polling loop to look for
incoming data. The Newton communications architecture
requires a return to the main event loop in order to process
incoming data from the endpoint’s underlying
communication tool. The Partial method is included as an
alternate way of retrieving data from the incoming data
buffer, not as a way to implement synchronous data
receives. ▲

FlushInput
endpoint:FlushInput()
Discards all bytes in the input buffer.

FlushPartial
endpoint:FlushPartial()
Discards all bytes in the input buffer through the last partial data read (see
the Partial method).

Cancel
endpoint:Cancel(cancelCallback)
Cancels all pending requests, synchronous or asynchronous.
cancelCallback         A callback spec frame containing a
                       CompletionScript method to be called when the
                       request completes. Both the callback spec and the
                       async slot within it must be defined if you want the
                       Cancel method to complete asynchronously. This
                       callback spec is slightly different from a standard
                       callback spec in that you cannot set a request time-out—
                       the reqTimeout slot is ignored. If you want to use this
                       method synchronously, without a callback, specify nil
                       for this parameter. For details on callback spec frames,
                       see “Callback Spec Frame” (page 20-9).

[p. 20-27]
If the Cancel method throws an exception with error -36003, that means
that a cancel operation is already in progress. In this case, you can probably
ignore the exception, but you might want to re-examine the program logic
that caused this double cancel.
If there is nothing to cancel, the Cancel method has no effect.

IMPORTANT
For more information on canceling asynchronous
operations, see the section “Canceling Operations”
beginning on page 23-21 in Newton Programmer’s Guide. ▲

Option
endpoint:Option(options, optionCallback)
Sets and/or returns the specified options, depending on the setting of the
opCode slot in each of the option frames in the options array.
options                An array of one or more option frames.
optionCallback         A callback spec frame containing a method to be called
                       when the request completes. Both the callback spec and
                       the async slot within it must be defined if you want the
                       Option method to complete asynchronously. If you
                       want to use this method synchronously, without a
                       callback, specify nil for this parameter. For details on
                       callback spec frames, see “Callback Spec Frame”
                       (page 20-9).
When this method is called synchronously, its return value is a clone of the
array passed in the options parameter. The result slot in each option frame
is set with a result code for the option.
It is possible to specify options in the same array that are of the same type
and seem to conflict. Since options are processed one at a time, in order, the
last option of a particular type is the one that is actually implemented. This is
generally considered inappropriate and should be avoided, if possible. For
more information on option processing, see the section “Setting Endpoint
Options” beginning on page 23-8 in Newton Programmer’s Guide.

[p. 20-28]
ExceptionHandler
endpoint:ExceptionHandler(error)
The system sends your endpoint this message (if you provide it) whenever
an exception is thrown and a corresponding CompletionScript method
does not exist.
error                 A frame (set by the system) describing the exception.
                      The following slots are included:
                      name          A string specifying the exception name
                                    (usually |evt.ex.comm|).
                      data          An integer error code.
                      debug         A symbol. This slot is used in the special
                                    case where a callback can’t be called. It is
                                    described in more detail below. This kind
                                    of an error usually results in error -48803.
The debug slot of the error parameter is used in the special case where a
callback can’t be called. This slot can have one of the following symbol
values: 'inputscript, 'completionscript, 'eventhandler, or
'partialscript. The value corresponds to the type of callback that
caused the error. For example, if you defined an InputScript method with
only one argument (an error), your ExceptionHandler method will be
called with the debug slot of the error parameter set to 'inputscript.
Since this kind of error does not cause a break, you should check the debug
slot for callback errors. This does not apply to the ProgressScript method
used with the protoStreamingEndpoint.
You can think of exceptions as unsolicited events. If no ExceptionHandler
method is specified, the exception is passed up the handler chain. Exceptions
that are not caught are displayed as warning messages to the user.

EventHandler
endpoint:EventHandler(event)
The system sends your endpoint this message (if you provide it) whenever
an event occurs that is not handled by the default endpoint event handlers.

[p. 20-29]
Generally, you can catch events specific to a particular communication tool
by using this method.
event                 A frame (set by the system) describing the event. The
                      following slots are included:
                      eventCode An integer event code.
                      data      An integer representing event data.
                      serviceId A string representing the communication
                                tool that originated the event. For
                                example, "mods" identifies the modem
                                tool.
                      time      An integer representing the time when the
                                event occurred. This is the number of
                                ticks since the system was last restarted,
                                not including time when it was turned off.

State
endpoint:State()
This synchronous method returns the state of an endpoint. The possible
return values are listed in Table 20-6 (page 20-6).

Note
The endpoint State method returns information about the
state of the NewtonScript endpoint, but does not necessarily
indicate the true state of the communication tool(s) in use by
the endpoint. Do not rely on the value returned by the
State method to determine a course of action for the
endpoint; it is intended for debugging only. ◆

protoStreamingEndpoint
The protoStreamingEndpoint proto uses the protoBasicEndpoint as
its proto. Besides all of the slots and methods included in
protoBasicEndpoint, protoStreamingEndpoint includes two
additional methods: StreamIn and StreamOut. These methods are
described in this section.

[p. 20-30]
StreamIn
streamingEndpoint:StreamIn(streamSpec)
Posts a receive request to the communication tool. As data arrives, it is
unflattened into a frame and collected in memory.
This synchronous method does not return until after the receive operation
terminates.
streamSpec            You may specify a frame that controls the receive
                      operation, or if you don’t need to, specify nil.
The streamSpec frame can have the following slots:
form                  Optional. This slot must be set to the symbol 'frame,
                      which is the default setting.
reqTimeout            Optional. An integer specifying the time, in
                      milliseconds, that the system should allow for each
                      chunk to be received. If a time-out expires, the receive
                      operation and all outstanding requests are canceled.
                      This slot defaults to kNoTimeout and is evaluated only
                      at the time the method is called. If you use this slot,
                      specify an integer greater than 30.
rcvFlags              Optional. This slot can contain flags provided for certain
                      transport-level protocols. For more information, see the
                      section “Specifying Flags for Receiving” beginning on
                      page 23-15 in Newton Programmer’s Guide.
target                Optional. If you are receiving a frame containing
                      embedded virtual binary objects, this slot specifies on
                      which store to place the objects. This slot must contain a
                      frame with a single slot, store. The store slot must
                      contain a reference to the store on which virtual binary
                      objects are to be created.
The ProgressScript method (page 20-32) can also be defined in the
streamSpec frame.
Virtual binary objects embedded in a received frame are not copied into the
NewtonScript heap along with the rest of the frame, if you specify a store to
receive them in the target slot of the streamSpec frame. Use this technique
to avoid overflowing the NewtonScript heap when receiving such objects.

[p. 20-31]
Note
The StreamIn method cannot receive version 1
flattened frames. ◆

StreamOut
streamingEndpoint:StreamOut(data, streamSpec)
Takes a frame and sends it in chunks while flattening it.
This synchronous method does not return until after the send operation
completes.
data                  The data to send. This object must be a frame.
streamSpec            You may specify a frame that controls the send
                      operation, or if you don’t need to, specify nil.
The streamSpec frame has the following slots:
form                  Optional. This slot must be set to the symbol 'frame,
                      which is the default setting.
reqTimeout            Optional. An integer specifying the time, in
                      milliseconds, that the system should allow for each
                      chunk to be sent. If a time-out expires, the send
                      operation and all outstanding requests are canceled.
                      This slot defaults to kNoTimeout and is evaluated only
                      at the time the method is called. If you use this slot,
                      specify an integer greater than 30.
sendFlags             Optional. This slot can contain protocol flags provided
                      for certain communication tools. For more details, see
                      the section “Sending Data” beginning on page 23-11 in
                      Newton Programmer’s Guide.
The ProgressScript method, described next, can also be defined in the
streamSpec frame.

Note
The StreamOut method sends data using version 2
(or later) of the flattened frame format. ◆

[p. 20-32]
ProgressScript
        streamSpec:ProgressScript(bytes, totalBytes)
        Informs your application of StreamOut or StreamIn progress.
        The system sends this message periodically to your streamSpec frame during
        the sending (StreamOut) or receiving (StreamIn) process to inform your
        application of progress.
        bytes                 The number of bytes that have been sent (or received) so
                              far.
        totalBytes            The total number of bytes that are to be sent (or
                              received).
        A value of nil in either of these parameters signifies that the number is
        unknown.
        This method must return a Boolean value. A return value of non-nil tells
        the system to continue sending (or receiving), and nil tells it to cancel the
        send (or receive) operation. Stopping the operation in this way is a “clean”
        cancel; that is, no errors are returned and no exceptions occur.
        Depending on the size of the data being sent or received, and the amount of
        time used to perform the operation, the ProgressScript message may
        never be sent if the operation completes before it can be triggered.

Functions and Methods

        Utility Functions
        This section includes a description of some global functions applicable to
        endpoint communications.

[p. 20-33]
MakeAppleTalkOption
MakeAppleTalkOption(NBPaddressString)
Places the specified NBP (Name Binding Protocol) address string in an
option frame that is usable by the Connect method. The option frame is
returned.
NBPaddressString      A string containing an AppleTalk NBP address of the
                      form "name:type@zone".

MakeModemOption
MakeModemOption()
Returns an option frame of the 'template form. This frame contains the
modem kCMOModemDialing option, and the values are extracted from the
user preferences stored in the system soup. The option frame is usable by the
endpoint Option method or as an argument to any other endpoint method
that takes an option frame as an argument.

MakePhoneOption
MakePhoneOption(phoneString)
Places the specified phone number string in an option frame of the
'address type that is usable by the Connect method. The option frame is
returned.
phoneString           A string containing a phone number.

Translate
Translate(data, translator, store, progressScript)
Translates data using the specified translation engine. This function returns
the translated data.
data                  The data to be translated. The type of this object
                      depends on the translator used.
translator            A symbol indicating the type of translator to use.
                      Table 20-8 lists the translators available, and the

[p. 20-34]
corresponding type of the data object to be used with
                        each.
store                   Specifies the store on which you want the translated
                        object to be created. If you specify a valid store, the
                        translated object is created as a virtual binary object on
                        that store. This is recommended for large objects. If you
                        specify nil, a normal object is created on the
                        NewtonScript heap. Specify nil if this parameter does
                        not apply to a particular translation (for example
                        flattened frame to frame).
progressScript          A function object that may be called periodically during
                        the translation process to inform your application of
                        progress. This function is passed two parameters: the
                        first is the number of bytes that have been translated
                        thus far, and the second is the total number of bytes that
                        are to be translated. If either of these parameters is nil,
                        that signifies that the number is unknown.
                        This callback function must return a Boolean value. A
                        return value of non-nil tells the system to continue
                        translation, and nil tells the system to cancel the
                        translation.
                        Note that this callback feature is not implemented by
                        either of the two existing translators, so this parameter
                        is currently ignored.

Table 20-8       Data translators

Translator               Data type            Description
'flattener               Frame                Translates a frame into a binary
                                              object containing a flattened frame.
'unflattener             Binary object        Translates a binary object
                                              containing a flattened frame into a
                                              frame.
