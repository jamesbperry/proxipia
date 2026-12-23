# Newton Programmer's Guide 2.0, Chapter 23: Endpoint Interface

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 23-1]
This chapter describes the basic Endpoint interface in Newton system software.
The Endpoint interface allows you to perform real-time communication using any
of the communication tools available in the system. The Endpoint interface is well
suited for communication needs such as database access and terminal emulation.
You should read this chapter if your application needs to perform real-time
communications—that is, communication operations that do not use the Routing
and Transport interfaces described in the previous chapters. This chapter describes
how to
■ set options to configure the underlying communication tool
■ establish a connection
■ send and receive data
■ set up an input specification frame to control how data is received
■ cancel communication operations
This chapter describes the general approach to using the Endpoint interface, but
does not discuss details specific to using individual communication tools. For
specific details on using particular built-in communication tools, see Chapter 24,
“Built-in Communications Tools.”
About the Endpoint Interface 23
The Endpoint interface is based on a single proto—protoBasicEndpoint—
which provides a standard interface to all communication tools (serial, modem,
infrared, AppleTalk, and so on). This proto provides methods for
■ interacting with the underlying communication tool
■ setting and getting endpoint options
■ opening and closing connections
■ sending and receiving data

[p. 23-2]
The endpoint object created from this proto encapsulates and maintains the details
of the specific connection. It allows you to control the underlying communication
tool to perform your communication tasks.
The Endpoint interface uses an asynchronous, state-driven communications model.
In asynchronous operation, communication requests are queued, and control is
returned to your application after each request is made but before it is completed.
Many endpoint methods can also be called synchronously. In synchronous operation,
execution of your application is blocked until the request completes; that is, the
endpoint method does not return until the communication operation is finished.
The Endpoint interface supports multiple simultaneous connections. That is, you
can have more than one active endpoint at a time. Each endpoint object controls an
underlying communication tool, and these tools run as separate operating system
tasks. However, remember that the endpoint objects you create and control all
execute within the single Application task.
The number of simultaneously active endpoints you can use is limited in practice
by available system memory and processor speed. Each communication tool task requires significant memory and processor resources. Note that
memory for the communication tools that underlie endpoints is allocated from the
operating system domain, whereas memory for the endpoint objects is allocated
from the NewtonScript heap.
Asynchronous Operation 23
Almost all endpoint methods can be called asynchronously. This means that calling
the method queues a request for a particular operation with the underlying communication tool task, and then the method returns. When the operation completes, the
communication tool sends a callback message to notify the endpoint that the
request has been completed. The callback message is the CompletionScript
message, and it is defined by your application in a frame called the callback
specification, or callback spec. (For more details, see “Callback Spec Frame”
(page 20-9) in Newton Programmer’s Reference.)
You define the callback spec frame in your application and pass it as an argument
to each endpoint method you call asynchronously. The callback spec frame
contains slots that control how the endpoint method executes, and it contains a
CompletionScript method that is called when the endpoint operation
completes. The CompletionScript method is passed a result code parameter
that indicates if the operation completed successfully or with an error.
A special type of callback spec, called an output spec, is used with the Output
method. An output spec contains a few additional slots that allow you to pass
special protocol flags and to define how the data being sent is translated. Output
specs are described in “Output Spec Frame” (page 20-10) in Newton Programmer’s
Reference.

[p. 23-3]
This kind of asynchronous operation lends itself nicely to creating state-machine
based code, where each part of the communication process is a state that is invoked
by calling an endpoint method. The CompletionScript method of each state
invokes the next state, and the state machine automatically progresses from one
state to the next in a predefined fashion.
Synchronous Operation 23
Many endpoint methods can be called synchronously as well as asynchronously.
Synchronous operation means that invoking a method queues a request for a
particular operation with the underlying communication tool task, and the method
does not return until the operation is completed. This means that your application is
blocked from execution until the synchronous method returns.
Only a few endpoint methods must be called synchronously. Most can be called
either asynchronously or synchronously. For methods that can be called in either
mode, it is recommended that you use the asynchronous mode whenever possible.
If you call such a method synchronously, the communication system spawns a
separate task associated with the method call, while putting your application task
on hold. This results in higher system overhead and can reduce overall system
performance if you use many synchronous method calls.
Input 23
In the Endpoint interface, you receive data by defining a frame called an input
specification, or input spec, and then waiting for input. The input spec defines how
incoming data should be formatted, termination conditions that control when the
input should be stopped, data filtering options, and callback methods. The main
callback method is the InputScript method, which is passed the received data
when the input operation terminates normally. Receiving data with the Endpoint
interface is always asynchronous.
Here is an overview of the way you can use input spec methods to obtain the
received data:
■ Let the termination conditions specified in the input spec be triggered by the
received data, thus calling your InputScript method. For example, when a
particular string is received, the InputScript method is called.
■ Periodically sample incoming data by using the input spec PartialScript
method, which is called periodically at intervals you specify in the input spec.
■ Cause the system to send the InputScript callback method by using the
Input method. This immediately returns the contents of the input buffer and
clears it.
■ Immediately return the input buffer contents without terminating the active input
spec and without clearing the buffer by using the Partial method.

[p. 23-4]
If the input operation terminates normally—that is, the InputScript method is
called—the system automatically reposts the input spec for you to receive
additional input. Of course, you can alter this process if you want to.
Data Forms 23
All NewtonScript data needs to be transformed whenever it is sent to or received
from a foreign environment. That foreign environment may be a server or host
computer at the other end of the connection, or it may even be the communication
tool that’s processing the configuration options you've passed to it. Typically,
communication tools expect C-type option data.
Whether you’re sending, receiving, or using data to set endpoint options, you can
tag the data with a data form. A data form is a symbol that describes the transformations that need to take place when data is exchanged with other environments.
When you send data or set endpoint options, the data form defines how to convert
the data from its NewtonScript format. When you receive data or get endpoint
options, the data form defines the type of data expected.
Data forms are used in output specs, input specs, and endpoint option frames. The
data form is defined by a slot named form in these frames. If you don't define the
data form in a particular case, a default data form is used, depending on the type of
operation and the type of data being handled.
Note that when sending data, you can take advantage of the default data forms by
not explicitly specifying a data form. Because NewtonScript objects have type
information embedded in their values, the system can select appropriate default
data forms for different kinds of data being sent. For example, if you send string
data and don’t specify the data form, the 'string data form is used by default.
The symbols you use to indicate data forms are 'char, 'number, 'string,
'bytes, 'binary, 'template, and 'frame. Each is best suited to certain data
and operations.:
■ For simple scalar values, use 'char for characters and 'number for integers.
■ For semi-aggregate forms of these kinds of data, use 'string for a
concatenation of characters plus a terminating byte, and use 'bytes for an
array of bytes.
■ For binary data, use 'binary. This is the fastest option for sending and
receiving, since the data processing is minimal.
■ For more complex data, there are two aggregate data forms. You may want to
use the 'template form if you're communicating with a remote procedure call
service that expects C-type data and that follows the exact same marshalling
restrictions the Newton does. The 'frame form is convenient if you're
exchanging frames with another Newton.

[p. 23-5]
The different types of data forms and the defaults are described in more detail in
“Data Form Symbols” (Table 20-1 on page 20-2) in Newton Programmer’s
Reference.
Only a subset of data form values is applicable for any particular operation.
Table 23-1 enumerates the data forms and their applicability to output specs, input
specs, and endpoint option frames.
Template Data Form 23
The 'template data form enables you to pass data as if you were passing C
structures, and is thus extremely useful in communicating with the lower level
communication tools in getting and setting endpoint options.
When you set options or send data using the 'template data form, the data is
expected to be a frame containing two slots, arglist and typelist. The
arglist slot is an array containing the data, the list of arguments. The typelist
slot is a corresponding array containing the types that describe the data.
To get endpoint options, the data in the data slot must be a frame containing the
arglist and typelist arrays. The arglist array should contain placeholder
or default values. The system supplies the actual arglist values when the option
list is returned.
In the same manner, to receive data, you must add a target slot to your input
spec containing the arglist and typelist arrays. The arglist array contains
Table 23-1 Data form applicability
Data form Output spec Input spec Option frame
'char default for characters OK OK
'number default for numbers OK OK
'string default for strings default OK
'bytes OK OK OK
'binary default for binary objects;
output spec can include
optional target slot
OK; input spec
must include
target slot
OK
'template OK OK; input spec
must include
target slot
default
'frame OK OK not applicable

[p. 23-6]
placeholder or default values, which the system fills in when the data is received.
For more information, see the section “Specifying the Data Form and Target”
beginning on page 23-13.
The data types that can be used in the typelist array are identified by these
symbols: 'long, 'ulong, 'short, 'byte, 'char, 'unicodechar,
'boolean, 'struct, and 'array. They are described in detail in “Data Type
Symbols” (Table 20-2 on page 20-3) in Newton Programmer’s Reference.
Note that the 'struct and 'array data types are not used alone, but in
conjunction with other elements in a typelist array. They modify how the other
elements are treated. The 'struct data type defines the array as an aggregate
structure of various data types that is padded to a long-word boundary (4 bytes in
the Newton system). Note that the whole structure is padded, not each array
element. You must specify the 'struct data type in order to include more than
one type of data in the array.
The 'array data type defines the array as an aggregate array of one or more
elements of a single data type. The 'array data type is specified as a NewtonScript
array of three items, like this:
['array, dataTypeSymbol, integer]
Replace the dataTypeSymbol with one of the other simple data types. And integer is
an integer specifying the number of units of that data type to convert. To convert an
entire string, including the terminator, specify zero for integer. A nonzero value
specifies the exact number of units to be converted, independent of a termination
character in the source string.
Here are some examples of how to use the 'array data type to represent C strings
and Unicode strings in NewtonScript. The first example shows how to convert
between a NewtonScript string of undefined length and a C string (translated
to/from Unicode):
['array, 'char, 0]
This example shows how to convert a four-character NewtonScript string to a C string:
['array, 'char, 4]
This example shows how to convert between a NewtonScript string and a
Unicode string:
['array, 'unicodechar, 0]
The 'template data form is intended primarily as a means of communicating
with the lower level communication tools in the Newton system. You can use this
data form to communicate with a remote system, however, you must be careful and
know exactly what you are doing to use it for this purpose. Remember that the
lengths of various data types and the byte order may be different in other systems
and may change in future releases of the Newton operating system.

[p. 23-7]
Endpoint Options 23
You configure the communication tool underlying an endpoint object by setting
endpoint options. An endpoint option is specified in an endpoint option frame that
is passed in an array as an argument to one of the endpoint methods. Options select
the communication tool to use, control its configuration and operation, and return
result code information from each endpoint method call. An alternative way to set
options is to directly call the endpoint Option method.
There are three kinds of options you can set, each identified by a unique symbol:
■ 'service options, which specify the kind of communication service, or tool,
to be controlled by the endpoint
■ 'option options, which control characteristics of the communication tool
■ 'address options, which specify address information used by the
communication tool
For details on the particular options you can use with the built-in communication
tools, see Chapter 24, “Built-in Communications Tools.”
Compatibility 23
The protoBasicEndpoint and protoStreamingEndpoint objects and all
the utility functions described in this chapter are new in Newton system software
version 2.0. The protoEndpoint interface used in system software version 1.x is
obsolete, but still supported for compatibility with older applications. Do not use
the protoEndpoint interface, as it will not be supported in future system
software versions.
Specific enhancements introduced by the new endpoint protos in system software
2.0 include the following:
■ Data forms. You can handle and identify many more types of data by tagging it
using data forms specified in the form slot of an option frame.
■ Asynchronous behavior and callback specs. Most endpoint methods can now
be called asynchronously.
■ Flexible input specs. Enhancements include support for time-outs and the
ability to specify multiple termination sequences.
■ Better error handling. Consistent with other system services, errors resulting
from synchronous methods are signaled by throwing an exception.
■ Binary data handling. The way binary (raw) data is handled has changed
significantly. For input, you can now target a direct data input object, which
results in significantly faster performance. For output, you can specify offsets
and lengths, which allows you to send the data in chunks.

[p. 23-8]
■ Multiple communication sessions. The system now supports multiple
simultaneous communication sessions. In other words, you can have more than
one active endpoint at a time.
Using the Endpoint Interface 23
This section describes
■ setting endpoint options
■ initializing and terminating an endpoint
■ establishing a connection
■ sending data
■ receiving data
■ sending and receiving streamed data
■ working with binary data
■ canceling operations
■ handling errors
■ linking the endpoint with an application
Setting Endpoint Options 23
Endpoint options are specified in an endpoint option frame that is passed as an
argument to an endpoint method. Typically you specify an array of option frames,
setting several options at once. Note that you cannot nest an option array inside
another one.
You must specify a single 'service option, to select a communication tool. Then
you usually specify one or more 'option options to configure the communication
tool—for example, to set the baud rate, flow control, and parity of the serial tool.
Note that if you are using the modem communication tool, you can use the utility
function MakeModemOption to return a modem dialing option for use with the
built-in modem tool.
You may also need to specify an 'address option, depending on the communication tool you are using. The only built-in tools that use an 'address option are
the modem and AppleTalk tools. Note that you should use the global functions
MakePhoneOption and MakeAppleTalkOption to construct 'address
options for the modem and AppleTalk tools.
The slots in an endpoint option frame are described in detail in “Endpoint Option
Frame” (page 20-7) in Newton Programmer’s Reference.

[p. 23-9]
All option data you set gets packed together into one block of data. Each option
within this block must be long-word aligned for the communication tools. So,
when using the 'template data form, you need to use the 'struct type (at the
beginning of the typelist array) to guarantee that the option is long-word
aligned and padded. To set the serial input/output parameters, for instance, the
option frame might look like this:
serialIOParms := {
type: 'option,
label: kCMOSerialIOParms,
opCode: opSetNegotiate,
data: {
arglist: [
kNoParity, // parity
k1StopBits, // stopBits
k8DataBits, // dataBits
k9600bps, // bps
],
typelist: [
'struct,
'uLong,
'long,
'long,
'long
]
}
};
To get the connection information, the option frame you construct might look like this:
connectInfoParms := {
type: 'option,
label: kCMOSerialIOParms,
opCode: opGetCurrent,
data: {
arglist: [
0, // parity placeholder
0, // stopBits placeholder
0, // dataBits placeholder
0, // bps placeholder
],
typelist: [
'struct,
'ulong,
'long,

[p. 23-10]
'long,
'long
]
}
};
When you set endpoint options, the cloned option frame is returned to you so that
you can check the result codes for individual options. If you set options with an
asynchronous method call, the cloned option frame is returned as a parameter to
the CompletionScript callback method. If you set options with a synchronous
method call, the cloned option frame is returned as the value of the synchronous
method itself.
The result slot in each option frame is always set for returned options. It can be
set to any of the error codes listed in “Option Error Code Constants” (Table 20-5
on page 20-5) in Newton Programmer’s Reference. If an option succeeds without
errors, the result slot is set to nil.
Exceptions are not thrown when individual options fail. This allows a request to
succeed if, for example, every specified option except one succeeds. If you need to
determine whether a particular option succeeds or fails, you must check the
result slot of the option in question.
Note that in one array of option frames, you can specify options that are of the
same type, and that seem to conflict. Since options are processed one at a time, in
order, the last option of a particular type is the one that is actually implemented by
the communication tool.
Note
When instantiating an endpoint for use with the modem tool, you
can have options specified by the options parameter to the
Instantiate method, as well as options specified by a modem
setup package (see Chapter 25, “Modem Setup Service.”). Any
options from a modem setup package are appended to those set by
the Instantiate method. ◆
For details on the specific options you can set for the built-in communication tools,
see Chapter 24, “Built-in Communications Tools.”
Initialization and Termination 23
Before using an endpoint, you must instantiate it using the Instantiate method.
This method allocates memory in the system and creates the endpoint object.
Then, you must bind the endpoint object to the communication hardware by calling
the Bind method. This allocates the communication tool resources for use by
the endpoint.

[p. 23-11]
When you are finished with an endpoint, you must unbind it using the UnBind
method, then dispose of it using the Dispose method.
Establishing a Connection 23
After instantiating and binding an endpoint, you establish a connection.
There are two ways you can create a connection. One way is to call the Connect
method. If the physical connection is serial, for instance, you don't even need to
specify an address as an option. The Connect method immediately establishes
communication with whatever is at the other end of the line.
Certain communication tools—for example, the modem and AppleTalk tools—
require you to specify an option of type 'address in order to make a connection.
The modem tool requires a phone number as an 'address option. You should
use the global function MakePhoneOption to return a proper phone number
'address option. The AppleTalk tool requires an AppleTalk Name Binding
Protocol (NBP) 'address option. You should use the global function
MakeAppleTalkOption to return a proper NBP 'address option.
To establish a connection where you expect someone else to initiate the connection,
you need to call the Listen method. Once the connection is made by using
Listen, you need to call the Accept method to accept the connection, or the
Disconnect method to reject the connection and disconnect.
Sending Data 23
To send data, use the Output method. This method is intelligent enough to figure
out the type of data you're sending and to convert it appropriately for transmission.
This is because NewtonScript objects have type information embedded in their
values, allowing the system to select appropriate default data forms for different
kinds of data being sent.
You can specify output options and a callback method by defining an output spec,
which you pass as a parameter to the Output method.
Certain communication tools may require or support the use of special flags
indicating that particular protocols are in use. For example, the built-in infrared and
AppleTalk tools expect framed (or packetized) data, and there are special flags to
indicate that this kind of protocol is in use. If you are using such a communication
tool to send data, you need to specify the sendFlags slot in the output spec
frame. In this slot, you specify one or more flag constants added together.
To send packetized data, you set sendFlags to kPacket+kMore for each packet
of data that is not the last packet. For the last packet, set sendFlags to
kPacket+kEOP.

[p. 23-12]
Receiving Data Using Input Specs 23
The most common way to receive data is to use input specs. An input spec is a
frame that defines what kind of data you are looking for, termination conditions
that control when the input should be stopped, and callback methods to notify you
when input is stopped or other conditions occur.
An input spec consists of many pieces. It contains slots that define
■ the type of data expected (form slot)
■ the input target for template and binary data (target slot)
■ the data termination conditions (termination slot)
■ protocol flags for receiving data (rcvFlags slot)
■ an inactivity time-out (reqTimeout slot)
■ the data filter options (filter slot)
■ the options associated with the receive request (rcvOptions slot)
■ a method to be called when the termination conditions are met
(InputScript method)
■ a method to be called periodically to check input as it accumulates
(PartialScript method, partialFrequency slot)
■ a method to be called if the input spec terminates unexpectedly
(CompletionScript method)
Table 23-2 summarizes the various input data forms and the input spec slots that
are applicable to them. Input spec slots not included in the table apply to all data
forms. For more details on the input spec frame, see “Input Spec Frame”
(page 20-11) in Newton Programmer’s Reference.
After you’ve connected or accepted a connection, you set up your first input spec
by calling SetInputSpec. When one input spec terminates, the system
automatically posts another input spec for you when the InputScript method
defined in the previous input spec returns. This new input spec duplicates the
one that just terminated. If you don’t want this to happen, you can call the
SetInputSpec method from within the InputScript method of your input
spec to change the input spec or terminate the input. Pass nil to SetInputSpec
to terminate the input.
You also use the SetInputSpec method if you need to set up an input spec at
some other point. Note that if you want to terminate a current input spec to set up a
new one, you must call the Cancel method before calling SetInputSpec with
your new spec. (This applies inside an InputScript that is called as a result of
calling the Input method.)

[p. 23-13]
The following sections describe how to set the various slots in the input spec to
accomplish specific tasks.
Specifying the Data Form and Target 23
You can choose how you want the received data formatted by setting the form
slot in the input spec. In this slot, you specify one of the standard data forms
described in “Data Form Symbols” (Table 20-1 on page 20-2) in Newton
Programmer’s Reference.
In preparation for receiving data, the system creates an input buffer. The buffer’s
size is based on the input spec slot termination.byteCount, on the slot
discardAfter, or on the intrinsic size of the data. The system receives all the
data in to this buffer, then translates the data into a newly created object whose type
is specified by the input spec’s form slot. It is this object that is passed back to the
InputScript method.
Table 23-2 Input spec slot applicability
Data form target slot
termination
slot
discard
After
slot*
filter
slot
partial
Frequency
and
partial
Script slots†
'char na (not applicable) determined
automatically
na OK na
'number na determined
automatically
na OK na
'string na OK OK OK OK
'bytes na OK OK OK OK
'binary data and offset
slots only
all slots except
endSequence
na na na
'template typelist and
arglist slots only
determined
automatically
na na na
'frame na determined
automatically
na na na
* discardAfter is written as one word, broken here because of space limitations.
† partialFrequency and partialScript are written as one word, broken here because of space limitations.

[p. 23-14]
If you specify the form 'template or 'binary, you also must specify a target
slot in the input spec. The target slot is a frame used to define additional
information pertaining to the data form.
If your input form is 'template, then you must set the arglist and typelist
slots in the target frame. The arglist array contains placeholder data, which
is filled in with actual data when it is received, and the typelist array contains
the template’s array of types.
If your input form is 'binary, data is written directly into the binary object that
you specify in the data slot of the target frame. You can specify a binary object,
virtual binary object, or string. Note that the binary object must be the same size as
the received data; the system will not expand or shrink the object. For information
on virtual binary objects, see Chapter 11, “Data Storage and Retrieval.”
The offset slot in the target frame allows you to specify an offset in the binary
object at which to write incoming data. For instance, if you want to write the
received data in consecutive blocks in a binary object that already exists, you must
set the data slot to the binary object, and set the offset slot to the byte offset at
which you want the new data to be written for each block.
Specifying Data Termination Conditions 23
For 'string and 'bytes data forms, you must indicate when the input
terminates by specifying a termination slot. You can terminate the input on
these conditions:
■ when a certain number of bytes has been received (set the byteCount slot)
■ when a specific set of characters in the input stream has been found (set the
endSequence slot)
■ when the communication tool returns an end-of-packet indicator (set the
useEOP slot)
Normally with the 'binary data form, the input is terminated when the target
object fills up. However, you can also use the termination slot with binary data
to specify a byte count that causes the input to terminate after a certain number of
bytes has been received. This feature is useful when you want to provide user
feedback as a large binary object is being received. Set the byteCount slot in the
termination frame, and, when the input terminates, repost the input spec with the
target.offset slot offset by the value of the termination.byteCount slot.
If you want to receive data that ends with a particular sequence of data, define
that sequence in the endSequence slot in the termination frame. The
endSequence slot allows you to terminate input based on a particular sequence
of incoming data called the termination sequence. You can specify a single

[p. 23-15]
termination sequence, or an array of items, any one of which will cause the input to
terminate. A termination sequence can be a single character, a string, a number, or
an array of bytes. If you don't want to look for a termination sequence, don't define
this slot.
For the 'binary data form, you cannot use the endSequence slot to specify a
termination condition.
Note
Note that the system executes byte-by-byte comparisons between
the termination sequence and the input stream. To facilitate this
process, the termination sequence (or elements within the
endSequence array) is converted to a byte or binary format to
speed the comparison. Internally, single characters are converted
to single bytes using the translation table specified by the
endpoint encoding slot. Numbers are converted to single bytes;
strings are converted to binary objects. An array of bytes is also
treated as a binary object. For large numbers, you must encode
your number as an array of bytes if there are significant digits
beyond the high order byte of the number. ◆
If you want to terminate input based on a transport-level end-of-packet (EOP)
indicator, then you can set the useEOP slot in the termination frame. This slot
holds a Boolean value specifying whether or not to look for EOP indicators.
Specify this slot only if the input spec rcvFlags slot includes the kPacket flag.
Moreover, if the rcvFlags slot includes the kPacket flag and you do not specify
the termination.useEOP slot, the system effectively sets useEOP to the
default value true. For more information, see the following section, “Specifying
Flags for Receiving.”
It is not appropriate to specify the termination slot for data forms other than
'string, 'bytes, and 'binary. The 'char and 'number data forms
automatically terminate after 1 and 4 bytes, respectively. The 'frame data form is
terminated automatically when a complete frame has been received, and the
'template data form terminates when the number of bytes received matches the
typelist specification in the target frame.
To limit the amount of accumulated data in the input buffer, you can define a
discardAfter slot in the input spec. You can do this only when you have not
specified a termination.byteCount slot for 'string and 'bytes data
forms. The discardAfter slot sets the input buffer size. If the buffer overflows,
older bytes are discarded in favor of more recently received bytes.

[p. 23-16]
Specifying Flags for Receiving 23
For certain communication tools, it may be necessary to use special protocol flags
when receiving data. You do this by specifying one or more flag constants in the
rcvFlags slot in the input spec. You can use such flags only if the communication
tool supports them.
For example, some of the built-in communication tools, such as the infrared and
AppleTalk tools, support only framed receiving (packetized data). In order to use
framed receiving, you must set the rcvFlags slot to the constant kPacket. With
the infrared tool, if you do not specify a rcvFlags value of kPacket, the tool
will behave unexpectedly.
Do not define the rcvFlags slot if the underlying communication tool does not
support EOP indicators. If you do so, your input will terminate after each physical
buffer of data is received. If you wish to terminate an input spec based on an EOP
indicator, set the useEOP slot in the termination frame to true.
Of the built-in communication tools, only the infrared, AppleTalk, and framed
asynchronous serial tools support framed packets and the kPacket flag.
If you set the kPacket flag and set the useEOP slot to true, you cannot also use
the byteCount slot in the termination frame—if you do, byteCount will be
ignored. In this case, only an EOP indicator will terminate input. If you do want to
use the byteCount slot with the kPacket flag, set the useEOP slot to nil. In
the latter case, the remote system should send an EOP indicator with every packet,
though input won’t terminate until the byteCount condition is met.
Specifying an Input Time-Out 23
You can specify a time-out for input in the reqTimeout slot of the input spec. In
this slot, you specify the time, in milliseconds, of inactivity to allow during input.
If there is no input for the specified interval, the time-out expires, the input is
terminated, and the CompletionScript message is sent to the input spec frame.
In this case, the result code passed with the CompletionScript message
is -16005.
Don’t specify a reqTimeout value less than 30 milliseconds.
Note that if a time-out expires for an asynchronous request such as receiving, that
request and all outstanding requests are canceled.
Specifying Data Filter Options 23
As incoming data is received in the input buffer, the data can be processed, or
filtered. This filtering can occur on all types of received data, except binary data
(defined by the 'binary data form). This filtering of data is defined by the filter

[p. 23-17]
slot in the input spec. The filter slot is a frame containing two slots, byteProxy
and sevenBit, which allow you to perform two different kinds of processing.
The byteProxy slot allows you to identify one or more characters or bytes in the
input stream to be replaced by zero or one characters. You may, for instance,
replace null characters (0x00) with spaces (0x20). Note that if your input data
form is set to 'string, you are encouraged to use this slot. Otherwise, null
characters embedded in your string may prematurely terminate that string.
(Remember, NewtonScript strings are null-terminated.)
The byteProxy slot contains an array of one or more frames. Each frame must
have a byte slot, identifying the single-byte character or byte to be replaced, and a
proxy slot, identifying the single-byte character or byte to be used instead. The
proxy slot can also be nil, meaning that the original byte is to be removed
completely from the input stream.
Note
Note that the system executes byte-by-byte comparisons and
swaps between the bytes in the input stream and the replacements
in the proxy slot. To facilitate this process, the values in the
byte and proxy slots are converted to a byte format to speed the
comparison and swap. Internally, single characters are converted
to single bytes using the translation table specified in the endpoint
encoding slot. Numbers are converted to single bytes. If a
number has significant digits beyond the high-order byte, they
will be dropped during the comparison and swap. ◆
You can also specify the sevenBit slot in the filter frame. Set this slot to
true to specify that the high-order bit of every incoming byte be stripped (“zeroed
out”). This is a convenient feature if you plan to communicate over links
(particularly private European carriers) that spuriously set the high-order bit.
Specifying Receive Options 23
You can also set communication tool options associated with the receive request.
To do this, specify an option frame or an array of option frames in the rcvOptions
slot in the input spec. The options are set when the input spec is posted by the
SetInputSpec method. The processed options are returned in the options
parameter passed to the InputScript method.
Note that the options are used only once. If your InputScript method is called,
for example, and it returns expecting the input spec to remain active, the options
are not reposted. To explicitly reset the options in this example, you must call
SetInputSpec within your InputScript method.

[p. 23-18]
Handling Normal Termination of Input 23
The InputScript message is sent to the input spec frame when one of the
termination conditions is met. You define the InputScript method in the input
spec frame.
The received data is passed as a parameter to the InputScript method. Another
parameter describes the specific condition that caused the input to terminate, in
case you had specified more than one in the input spec.
When the InputScript method returns, the system automatically posts another
receive request for you using the same input spec as the last one. You can prevent
this by calling SetInputSpec within the InputScript method. In the
SetInputSpec method, you can set a different input spec, or you can prevent a
new input spec from being posted by setting the inputSpec parameter to nil. Note
that while the input spec is nil, incoming data may be lost.
Periodically Sampling Incoming Data 23
You can sample the incoming data without meeting any of the termination
conditions by specifying a PartialScript method in the input spec. The system
sends the PartialScript message to the input spec frame periodically, at the
frequency you define in the partialFrequency slot in the input spec, as long as
there are one or more bytes of data in the input buffer. The system passes to the
PartialScript method all of the data currently in the input buffer, but the data
is not removed from the input buffer. If you want to remove this data from the input
buffer, you can call the FlushPartial method.
Note that the sending of PartialScript messages is controlled by system idle
events and is in no way triggered by receive request completions. The current input
spec remains in effect after the PartialScript method returns.
You typically would use a PartialScript method to detect abnormal or
out-of-band data not found by any of the usual input termination conditions.
You can specify PartialScript methods only for those input data forms that
allow termination conditions —specifically, the 'string and 'bytes data forms.
To use the PartialScript method, you must also include the
partialFrequency slot in the input spec. The partialFrequency slot
specifies the frequency, in milliseconds, at which the input data buffer should be
checked. If new data exists in the buffer, the PartialScript message is sent to
the input spec frame.

[p. 23-19]
Handling Unexpected Completion 23
The CompletionScript message is sent to the input spec frame when the input
spec completes unexpectedly—for example, because of a time-out expiring or a
Cancel message.
If you do not specify a CompletionScript method in your input spec frame, an
exception is forwarded to the endpoint ExceptionHandler method.
Special Considerations 23
If you want to set up an input spec, but you never want to terminate the input, you
can set up the input form to be either 'string or 'bytes data, and not define
any of the data termination conditions. In this case, it is up to you to read and flush
the input. You can do this by using a PartialScript method that calls the
FlushPartial method at the appropriate times. Note that if the input exceeds
the discardAfter size, the oldest data in the buffer is deleted to reduce the size
of the input.
Alternatively, if you omit the InputScript method, yet define the input data
form and termination conditions, the input continues to be terminated and flushed
at the appropriate times. The only difference is that without an InputScript
method, you'll never see the complete input.
Receiving Data Using Alternative Methods 23
The methods described in this section allow you to receive data in ways other than
letting an input spec terminate normally. You may not need to use these methods;
they're provided for flexibility in handling special situations.
You can force the system to send a pending input spec the InputScript message
by calling the Input method. Note that this method is appropriate to use only
when receiving data of the forms 'string and 'bytes. Also, in an InputScript
method that is called as a result of calling Input, you cannot use SetInputSpec
to change or terminate the input spec. Instead, you must first send the Cancel
message to cancel the current input spec.
You can look at incoming data outside the scope of your InputScript or
PartialScript method by calling the method Partial. This method returns
data from the input buffer but doesn’t remove it from the buffer. You can use this
method to sample incoming data without affecting the normal operation of your
input spec and its callback methods. Note that this method is appropriate to use
only when receiving data of the forms 'string and 'bytes.

[p. 23-20]
IMPORTANT
Do not call the Input or Partial methods in a polling loop to
look for incoming data. The Newton communications architecture
requires a return to the main event loop in order to process
incoming data from the endpoint’s underlying communication
tool. These methods are included as an alternate way of retrieving
data from the incoming data buffer, not as a way to implement
synchronous data receives. ▲
To flush data from the input buffer, you can use the methods FlushInput and
FlushPartial. The FlushInput method discards all data in the input buffer,
and FlushPartial discards all data read by the last call to the Partial method.
Streaming Data In and Out 23
Besides protoBasicEndpoint, there is another type of endpoint proto called
protoStreamingEndpoint. The purpose of this streaming endpoint is to
provide a way to send and receive large frames without having first to flatten or
unflatten them.
Flattening refers to the process of converting a frame object into a stream of bytes.
Unflattening refers to the process of converting those bytes back into a frame object.
With the streaming endpoint, frame data is flattened or unflattened in chunks as it is
sent or received. This allows large objects to be sent and received without causing
the NewtonScript heap to overflow as a result of having to convert an entire object
at once.
The protoStreamingEndpoint proto is based on protoBasicEndpoint
and includes a method, StreamIn, that allows you to receive streamed data. This
method automatically unflattens received data into a frame object in memory, and
can place embedded virtual binary objects directly on a store. Another method,
StreamOut, allows you to send frame data as a byte stream. Note that these two
methods are synchronous; that is, they don’t return until the operation is complete.
However, they do provide progress information during the operation by means of a
periodic callback.
Working With Binary Data 23
For receiving binary data, the data is returned as a raw byte stream. The data is not
converted and is block-moved directly into a binary object that you have
preallocated and specified as the target for the input.
To create this target object, specify a target frame in your input spec. This frame
contains a data slot and optionally an offset slot. The data slot contains the
preallocated binary (or virtual binary) object, while the offset slot is the offset

[p. 23-21]
within the binary object at which to stream data. For more information on receiving
binary data and using the target frame, see the section “Specifying the Data
Form and Target” beginning on page 23-13.
For sending data, the data is expected to be a binary object and is interpreted as a
raw byte stream. That is, the data is not converted and is passed directly to the
communication tool. This is the default data form for sending binary objects.
If you wish to send only a portion of your binary data at once, you can specify a
target frame in the output spec. Within the target frame, the offset slot
defines the offset from the beginning of the binary object at which to begin sending
data, and the length slot defines the length of the data to send.
These binary capabilities are very useful if you wish to send and receive flattened
frames “packetized” for a communication protocol. By using the global function
Translate, you can flatten a frame. Then you can packetize the transmission by
using the target frame in the output spec.
On the receiving end, you can preallocate a virtual binary object, and then assemble
the packets using the target frame in the input spec. Once all binary data has
been received, you can unflatten the frame using the Translate function again.
Canceling Operations 23
To stop endpoint operations, you can use the endpoint method Cancel or
Disconnect. Endpoint operations can also be canceled indirectly as a result of a
time-out expiring. Remember that you can set a time-out for a request in the
callback spec that you pass to most endpoint methods, and you can set a time-out
in an input spec.
Note that you cannot specify what is canceled. When you or the system cancel
operations, all outstanding synchronous and asynchronous requests are canceled.
The cancellation process proceeds differently depending on whether you are
canceling asynchronous or synchronous requests that you have previously queued.
Following a cancellation, it is safe to proceed with other endpoint operations at
different times, according to the following rules:
■ If you use only asynchronous calls in your application, you can safely proceed
after you receive the CompletionScript message resulting from the Cancel
call (or from the method whose time-out expired).
■ If you use only synchronous calls in your application, you can safely proceed
after the cancelled synchronous call throws an exception as a result of the
cancellation.
Mixing asynchronous and synchronous methods in your application is not
recommended. However, if you do so, you should treat the cancellation process as
if you had used all synchronous calls, and proceed only after an exception is thrown.

[p. 23-22]
The cancellation itself can be invoked asynchronously or synchronously, and is
handled differently in the system depending on how it’s done. The details are
explained in the following subsections.
Asynchronous Cancellation 23
Cancellation can be invoked asynchronously in the following ways:
■ calling the Cancel method asynchronously, or calling the Disconnect
method asynchronously with the cancelPending parameter set to true
■ having a time-out expire for an asynchronous request
When cancellation is invoked asynchronously, the system first cancels all pending
asynchronous requests. This means that the CompletionScript message is sent
to the callback spec for each of these requests, and the CompletionScript
result parameter is set to -16005.
Note
When calling Cancel asynchronously, it is possible that
additional asynchronous requests might be queued (by a
CompletionScript method) after the Cancel request is
queued but before it is executed. These additional requests will
fail with error -36003 since they will be processed after the
cancel process begins. In fact, any endpoint request that is made
while a cancel is in progress will fail with error -36003. ◆
Next, the cancel request itself completes by sending the CompletionScript
message. This message is sent to the callback spec passed to the Cancel (or
Disconnect) method. Or, if the cancellation was invoked as the result of a
time-out expiration, the CompletionScript message is sent to the callback spec
of whatever method timed out (or to the input spec, if input was in progress).
Finally, any pending synchronous request is canceled by throwing an exception that
contains error code -16005.
Synchronous Cancellation 23
Cancellation can be invoked synchronously in the following ways:
■ calling the Cancel method synchronously, or calling the Disconnect method
synchronously with the cancelPending parameter set to true
■ having a time-out expire for a synchronous request
When cancellation is invoked synchronously, the system first cancels any pending
asynchronous requests. This means that the CompletionScript message is sent
to the callback spec for each of these requests, and the CompletionScript
result parameter is set to -16005.

[p. 23-23]
Next, the Cancel (or Disconnect) method returns, and any pending
synchronous request is canceled by throwing an exception that contains error code
-16005. Or, if the cancellation was invoked as the result of a time-out expiration,
then whatever method timed out throws an exception containing error code -16005.
Other Operations 23
The Option method allows you to get and set options apart from the options
parameter to the Bind, Connect, Listen, Accept, and Output methods.
You can check the state of a connection by calling the State method.
Custom communication tools can return special events to the endpoint object
through the EventHandler message. This message is sent to the endpoint
whenever an event occurs that is not handled by one of the usual endpoint event
handlers. A custom communication tool and an endpoint can use this mechanism to
pass events from the communication tool up to the endpoint layer.
Error Handling 23
By specifying an ExceptionHandler method in your endpoint, you can handle
exception conditions not caught by local try...onexception clauses, as well
as exceptions not caught by CompletionScript methods.
When you call an endpoint method synchronously, and an error occurs in that
method, the system throws an exception (usually of type |evt.ex.comm|). You
can catch these exceptions in your application by using the try . . .
onexception construct. It’s a good idea to bracket every endpoint method call
with this exception catching construct.
If an error occurs as a result of an asynchronous request, no exception is thrown,
but the error is returned in the result parameter to the CompletionScript
method associated with that request. If you did not define a CompletionScript
method, or if the error is unsolicited, the error is forwarded to your
ExceptionHandler method. If you did not define an ExceptionHandler
method, then the communication system throws an exception. This exception is
caught by the operating system, which displays a warning message to the user.
Constants for error codes generated by the Endpoint interface are defined in
“Endpoint Error Code Constants” (Table 20-4 on page 20-4) in Newton
Programmer’s Reference.
When you use the Option method (or any method that takes options as a
parameter), not only can the method itself fail, but a failure can occur in processing
each of the individual option requests. If the latter happens, the result slot in the
returned option frame is set to one of the option error codes listed in “Option Error
Code Constants” (Table 20-5 on page 20-5) in Newton Programmer’s Reference. If

[p. 23-24]
an option succeeds without errors, the result slot is set to nil. For more general
information on setting options, see the section “Endpoint Options” beginning on
page 23-7.
Power-Off Handling 23
During send and receive operations, you may want to protect against the system
powering off so that the connection is not broken. The system can power-off
unexpectedly as a result of the user inadvertently turning off the power or as a
result of a low battery. If you want to be notified before the system powers off, you
can register a callback function that the system will call before the power is turned
off. Depending on the value you return from your callback function, you can
prevent, delay, or allow the power-off sequence to continue.
For details on registering power handling functions, see Chapter 17, “Additional
System Services.”
Linking the Endpoint With an Application 23
If your endpoint is going to be driven by an application, you’ll have a reference to
the endpoint frame in your application. Also, you’ll probably want to have a
reference to your application base view in the endpoint frame, so you can handle
endpoint messages in your application through inheritance.
The easiest way to link the endpoint and application together is to create a slot in
your application base view like this:
ViewSetupFormScript: func ()
begin
self.fEndPoint: {_proto: protoBasicEndpoint,
 _parent: self};
end
This creates an endpoint frame as a slot in the application base view at run time,
and makes the application base view (self here) the parent of the endpoint frame,
so it can receive endpoint messages through inheritance.

[p. 23-25]
Summary of the Endpoint Interface 23
Constants and Symbols 23
Data Form Symbols 23
'char
'number
'string
'bytes
'binary
'template
'frame
Data Type Symbols 23
'long
'ulong
'short
'byte
'char
'unicodechar
'boolean
'struct
'array
Option Opcode Constants 23
opSetNegotiate 256
opSetRequired 512
opGetDefault 768
opGetCurrent 1024

[p. 23-26]
Endpoint State Constants 23
Other Endpoint Constants 23
Data Structures 23
Option Frame 23
myOption := {
type: symbol, // option type
label: string, // 4-char option identifier
opCode: integer, // an opCode constant
form: 'template, // default form for options
result: nil, // set by the system on return
data: {
arglist: [], // array of data items
typelist:[], // array of data types
}
}
kUninit 0
kUnbnd 1
kIdle 2
kOutCon 3
kInCon 4
kDataXfer 5
kOutRel 6
kInRel 7
kInFlux 8
kOutLstn 9
kNoTimeout 0
kEOP 0
kMore 1
kPacket 2

[p. 23-27]
Callback Spec Frame 23
myCallbackSpec := {
async: Boolean, // asynch request?
reqTimeout: integer, // time-out period, or 0
CompletionScript: // called when request is done
func(endpoint, options, result)...,
}
Output Spec Frame 23
myOutputSpec := {
async: Boolean, // asynch request?
reqTimeout: integer, // time-out period, in milliseconds
sendFlags: integer, // flag constant(s)
form: symbol, // data form identifier
target: { // used for 'binary data forms
offset: integer, // offset to begin sending from
length: integer // number of bytes to send
},
CompletionScript: // called when request is done
func(endpoint, options, result)...,
}
Input Spec Frame 23
myInputSpec := {
form: symbol, // data form identifier
target: { // used with 'template and 'binary data forms
typelist: [], // array of data types
arglist: [], // array of data items
data: object, // binary object to receive data
offset: integer // offset at which to write data
},
termination: { // defines termination conditions
byteCount: integer, // number of bytes to receive
endSequence: object, // char,string,number,or byte array
useEOP: Boolean // terminate on EOP indicator?
},
discardAfter: integer, // buffer size
rcvFlags: integer, // receive flag constant(s)
reqTimeout: integer, // time-out period, in milliseconds

[p. 23-28]
filter: { // used to filter incoming data
byteProxy: [{ // an array of frames
byte: char, // char or byte to replace
proxy: char // replacement char or byte, or nil
}, ...],
sevenBit: Boolean // strip high-order bit
},
rcvOptions: [], // array of options, or a single frame
partialFrequency: integer,// freq, in milliseconds, to call
// PartialScript
InputScript: // called when input is terminated
func(endpoint, data, terminator, options)...,
PartialScript: // called at partialFrequency interval
func(endpoint, data)...,
CompletionScript: // called on unexpected completion
func(endpoint, options, result)...,
}
Protos 23
protoBasicEndpoint 23
myEndpoint := {
_proto: protoBasicEndpoint, // proto endpoint
encoding:integer,//encoding table,default=kMacRomanEncoding
Instantiate: // instantiates endpoint object
func(endpoint, options) ...,
Bind: // binds endpoint to comm tool
func(options, callbackSpec) ...,
UnBind: // unbinds endpoint from comm tool
func(options, callbackSpec) ...,
Dispose: // disposes endpoint object
func(options, callbackSpec) ...,
Connect: // establishes connection
func(options, callbackSpec) ...,
Listen: // passively listens for connection
func(options, callbackSpec) ...,
Accept: // accepts connection
func(options, callbackSpec) ...,
Disconnect: // disconnects
func(cancelPending, callbackSpec) ...,
Output: // sends data
func(data, options, outputSpec) ...,
SetInputSpec: // sets input spec
func(inputSpec)...,

[p. 23-29]
Input: // returns data from input buffer and clears it
func() ...,
Partial: // returns data from input buffer
func() ...,
FlushInput: // flushes whole input buffer
func() ...,
FlushPartial: // flushes input buffer previously read
func() ...,
Cancel: // cancels operations
func(callbackSpec) ...,
Option: // sets & gets options
func(options, callbackSpec) ...,
ExceptionHandler: // called on exceptions
func(error) ...,
EventHandler: // called on unhandled events
func(event) ...,
State: // returns endpoint state
func() ...,
...
}
protoStreamingEndpoint 23
myStreamEndpoint := {
_proto: protoStreamingEndpoint, // proto endpoint
StreamIn: // receives stream data
func({ form: 'frame, // required
reqTimeout: integer, // time-out in ms.
rcvFlags: integer, // receive flag constant(s)
target: {
store: store}, // store for VBOs
ProgressScript: // progress callback
func(bytes, totalBytes)...
}) ...,
StreamOut: // sends stream data
func(data,
 {form: 'frame, // required
reqTimeout: integer, // time-out in ms.
sendFlags: integer, // send flag constant(s)
ProgressScript: // progress callback
func(bytes, totalBytes)...
}) ...,
...
}

[p. 23-30]
Functions and Methods 23
Utility Functions 23
MakeAppleTalkOption(NBPaddressString)
MakeModemOption()
MakePhoneOption(phoneString)
Translate(data, translator, store, progressScript)

Serial Tool 24-1
