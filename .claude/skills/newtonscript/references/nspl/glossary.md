# NewtonScript Programming Language: Glossary

> Source: The NewtonScript Programming Language (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

Glossary 7
Array A sequence of numerically indexed slots (also known as
the array elements) that contain objects. The first
element is indexed by zero. Like other non-immediate
objects, an array can have a user-specified class, and can
have its length changed dynamically.
Binary object A sequence of bytes that can represent any kind of data,
can be adjusted in size dynamically, and can have a
user-specified class. Examples of binary objects include
strings, real numbers, sounds, and bitmaps.
Boolean A special kind of immediate called true. Functions and
control structures use nil as false and anything else as
true. If you don't have anything else use true.
Child A frame that references another frame (its parent) from
a _parent slot.
Class A symbol that describes the data referenced by an
object. Arrays, frames, and binary objects can have
user-defined classes.
Constant A value that does not change. In NewtonScript the
value of the constant is substituted wherever the name
of the constant is used as an expression.

[p. GL-2]
Frame An unordered collection of slots, each of which consists
of a name and value pair. The value of a slot can be any
type of object, and slots can be added or removed from
frames dynamically. A frame can have a user-specified
class. Frames can be used like records in Pascal and
structs in C, but can also be used as objects which
respond to messages.
Function object Function objects are created by the function constructor:
func(args) funcBody
An executable function object includes values for its
lexical and message environment, as well as code. This
information is captured when the function constructor
is evaluated at run time.
Global A variable or function that is accessible from any
NewtonScript code.
Immediate A value that is stored directly rather than through an
indirect reference to a heap object. Immediates are
characters, integers, or Booleans. See also reference.
Implementor The frame in which a method is defined. See also
receiver.
Inheritance The mechanism by which attributes (slots or data) and
behaviors (methods) are made available to objects.
Parent inheritance allows views of dissimilar types to
share slots containing data or methods. Prototype
inheritance allows a template to base its definition on
that of another template or prototype.
Local A variable whose scope is the function within which it
is defined. You must use the local keyword to
explicitly create a local variable within a function.
Message A symbol with a set of arguments. A message is sent
using the message send syntax, frame:messageName(),
where the message, messageName, is sent to the
receiver, frame.
Method A function in a frame slot that is invoked in response to
a message.

[p. GL-3]
Object A typed piece of data that can be an immediate, array,
frame, or binary object. In NewtonScript, only frame
objects can hold methods and receive messages.
Parent A frame that is referenced through the _parent slot of
another frame.
Path expression An object that encapsulates an access path through a set
of arrays or frames.
Proto A frame that is referenced through another frame's
_proto slot.
Receiver The frame that was sent a message. The receiver for the
invocation of a function object is accessible through the
pseudo-variable self.
Reference A value that indirectly refers to an array, frame, or
binary object. See also immediate.
Self A pseudo-variable that is set to the current receiver.
Slot An element of a frame or array that can hold an
immediate or reference.
