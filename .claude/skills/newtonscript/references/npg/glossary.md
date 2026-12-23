# Newton Programmer's Guide 2.0: Glossary

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

Glossary
Action button The small envelope button used
in applications to invoke routing functions.
When tapped, it displays a picker listing routing
actions available for the current item.
alias An object that consists of a reference to
another object. An alias saves space, since the
alias object is small, and can be used to
reference very large objects. Resolving an alias
refers to retrieving the object that the alias
references. See also entry alias.
application base view The topmost parent
view in an application. The application base view
typically encloses all other views that make up
the application.
arc A portion of the circumference of an oval
bounded by a pair of radii joining at the oval’s
center. Contrast a wedge, which includes part of
the oval’s interior. Arcs and wedges are defined
by the bounding rectangle that encloses the oval,
along with a pair of angles marking the
positions of the bounding radii.
array A sequence of numerically indexed
slots (also known as the array elements) that
contain objects. The first element is indexed by
zero. Like other nonimmediate objects, an array
can have a user-specified class, and can have its
length changed dynamically.
away city The emporium that’s displayed as a
counterpoint to your home city. It defines such
information as dialing area, time zone, and so
on. Sometimes it is called the “I'm here” city.
binary object A sequence of bytes that can
represent any kind of data, can be adjusted
dynamically in size, and can have a userspecified class. Examples of binary objects
include strings, real numbers, sounds, and
bitmaps.
Boolean A special kind of immediate value. In
NewtonScript, there is only one Boolean, called
true. Functions and control structures use nil
to represent false. When testing for a true/false
value, nil represents false, and any other value
is equivalent to true.
button host An application that receives
buttons from other applications (button
providers).
button provider An application that adds a
button to another application (the button host).
callback spec A frame passed as an argument
to an endpoint method. The callback spec frame
contains slots that control how the endpoint
method executes, along with a completion
method that is called when the endpoint
operation completes. See also
output spec.
card Short for a PCMCIA card. Also, a view
of information about an entry in the Names
soup, formatted as a business card.
child A frame that references another
frame (its parent) from a _parent slot. With
regard to views, a child view is enclosed by
its parent view.
class A symbol that describes the data
referenced by an object. Arrays, frames, and
binary objects can have user-defined classes.
constant A value that does not change. In
NewtonScript the value of the constant is
substituted wherever the constant is used in code.

[p. GL-2]
cursor An object returned by the Query
method. The cursor contains methods that iterate
over a set of soup entries meeting the criteria
specified in the query. The addition or deletion
of entries matching the query specification is
automatically reflected in the set of entries
referenced by the cursor, even if the changes
occur after the original query was made.
data definition A frame containing slots that
define a particular type of data and the methods
that operate on it. The entries defined are used
by an application and stored in its soup. A data
definition is registered with the system. The
shortened term dataDef is sometimes used. See
also view definition.
data form A symbol that describes the
transformations that must occur when data is
exchanged with other environments. When you
send data or set endpoint options, the data form
defines how to convert the data from its
NewtonScript format. When you receive data or
get endpoint options, the data form defines the
type of data expected.
declaring a template Registering a template
in another view (usually its parent) so that the
template’s view is preallocated when the other
view is opened. This allows access to methods
and slots in the declared view.
deferred recognition The process of
recognizing an ink word that was drawn by the
user at an earlier time. Deferred recognition is
usually initiated when the user double-taps on
an ink word. See also ink and ink word.
desktop computer Either a Mac OS or
Windows-based computer. Sometimes called
simply “desktop.”
emporium The permanent internal
descriptions of places the user works with the
Newton PDA. (Home and Office are obvious
examples, but so might be “Tokyo Office” if the
user travels a lot.) Choosing an emporium sets
up information such as local area code, dialing
prefixes, time zone, and so on. This term is
sometimes called “locale.” The plural
is “emporia.”
endpoint An object created from
protoBasicEndpoint, or one of its
derivative protos, that controls a real-time
communication session. This object
encapsulates and maintains the details of the
specific connection, and allows you to control
the underlying communication tool.
endpoint option An endpoint option is
specified in a frame passed in an array as an
argument to one of the endpoint methods.
Endpoint options select the communication tool
to use, control its configuration and operation,
and return result code information from each
endpoint method call.
entry A frame stored in a soup and accessed
through a cursor. An entry frame contains
special slots that identify it as belonging to a
soup.
entry alias An object that provides a standard
way to save a reference to a soup entry. Entry
aliases themselves may be stored in soups.
enumerated dictionary A list of words that
can be recognized when this dictionary is
enabled. See also lexical dictionary.
EOP End of packet indicator.
evaluate slot A slot that’s evaluated when
NTK (Newton Toolkit) compiles the application.
event An entry in the Dates application for a
day, but not a particular time during that day.
field An area in a view where a user can write
information.
finder A frame containing methods and/or
objects that enumerate data items found to
match criteria specified via the Find slip.

[p. GL-3]
flag A value that is set either on or off to
enable a feature. Typically, flag values are single
bits, though they can be groups of bits or a
whole byte.
font spec A structure used to store information
about a font, including the font family, style, and
point size.
frame An unordered collection of slots, each
of which consists of a name and value pair. The
value of a slot can be any type of object, and
slots can be added or removed from frames
dynamically. A frame can have a user-specified
class. Frames can be used like records in Pascal
and structs in C, and also as objects that respond
to messages.
free-form entry field A field of a
protoCharEdit view that accepts any
characters as user input.
function object A frame containing
executable code. Function objects are created by
the function constructor:
func(args) funcBody
An executable function object includes values
for its lexical and message environment, as well
as code. This information is captured when the
function constructor is evaluated at run time.
gesture A handwritten mark that is recognized as having a special meaning in the Newton
system, such as tap, scrub, caret, and so on.
global A variable or function that is accessible
from any NewtonScript code.
grammar A set of rules defining the format of
an entity to be recognized, such as a date, time,
phone number, or currency value. Lexical
dictionaries are composed of sets of grammars.
See also lexical dictionary.
home city The emporium the system uses to
modify dialing information, time zone, and so
on. It is usually the user’s home, but the user
may set it to another city when traveling.
immediate A value that is stored directly
rather than through an indirect reference to a
heap object. Immediates are characters, integers,
or Booleans. See also reference.
implementor The frame in which a method is
defined. See also receiver.
In/Out Box The application that serves as a
central repository for all incoming and outgoing
data handled by the Routing and Transport
interfaces.
inheritance The mechanism by which
attributes (slots or data) and behaviors (methods)
are made available to objects. Parent inheritance
allows views of dissimilar types to share slots
containing data or methods. Prototype inheritance
allows a template to base its definition on that of
another template or prototype.
ink The raw data for input drawn by the user
with the stylus. Also known as raw ink or
sketch ink.
ink word The grouping of ink data created by
the recognition system, based on the timing and
spacing of the user’s handwriting. Ink words are
created when the user has selected “Ink Text” in
the Recognition Preferences slip. Ink words can
subsequently be recognized with deferred
recognition.
input spec A frame used in receiving endpoint
data that defines how incoming data should be
formatted; termination conditions that control
when the input should be stopped; data filtering
options; and callback methods.
instantiate To make a run-time object in the
NewtonScript heap from a template. Usually
this term refers to the process of creating a view
from a template.

[p. GL-4]
item frame The frame that encapsulates a
routed (sent or received) object and that is stored
in the In/Out Box soup.
lexical dictionary A list of valid grammars,
each specifying the format of an entity to be
recognized, such as a date, time, phone number
or currency value. See also enumerated
dictionary and grammar.
line A shape defined by two points: the current
x and y location of the graphics pen and the x
and y location of its destination.
local A variable whose scope is the function
within which it is defined. You use the local
keyword to explicitly create a local variable
within a function.
magic pointer A constant that represents a
special kind of reference to an object in the
Newton ROM. Magic pointer references are
resolved at run time by the operating system,
which substitutes the actual address of the ROM
object for the magic pointer reference.
meeting An entry in the Dates application for
a specific time during the day. People can be
invited and the meeting can be scheduled for a
particular location.
message A symbol with a set of arguments. A
message is sent using the message send syntax
frame:messageName(), where the message
messageName is sent to the
receiver frame.
method A function object in a frame slot that
is invoked in response to a message.
name reference A frame that contains a soup
entry or an alias to a soup entry, often, though
not necessarily, from the Names soup. The
frame may also contain some of the individual
slots from the soup entry.
NewtonScript heap An area of RAM used by
the system for dynamically allocated objects,
including NewtonScript objects.
nil A value that indicates nothing, none, no,
or anything negative or empty. It is similar to
(void*)0 in C. The value nil represents
“false” in Boolean expressions; any other value
represents “true.”
object A typed piece of data that can be an
immediate, array, frame, or binary object. In
NewtonScript, only frame objects can hold
methods and receive messages.
option frame A frame passed as a parameter
to an endpoint method that selects the
communication tool to use; controls its
configuration and operation; and returns result
code information from the endpoint method.
origin The coordinates of the top-left corner
of a view, usually (0, 0). The origin can be
shifted, for example, to scroll the contents of
a view.
output spec A special type of callback spec
used with an endpoint method. An output spec
contains a few additional slots that allow you to
pass special protocol flags and to define how the
data being sent is translated.
oval A circular or elliptical shape defined by
the bounding rectangle that encloses it.
package The unit in which software can be
installed on and removed from the Newton.
A package consists of a header containing the
package name and other information, and one or
more parts containing the software.
package file A file that contains downloadable
Newton software.
package store See store part.
parent A frame referenced through the
_parent slot of another frame. With regard to
views, a parent view encloses its child views.

[p. GL-5]
part A unit of software—either code or data—
held in a part frame. The format of the part is
identified by a four-character identifier called its
type or its part code.
part frame The top-level frame that holds an
application, book, or auto part.
PCMCIA Personal Computer Memory Card
International Association. This acronym is used
to describe the memory cards used by the
Newton PDA. Newton memory cards follow the
PCMCIA standards.
persona The permanent internal description of
an individual person that uses a particular
Newton PDA, or a particular public image of the
Newton owner. The owner is the obvious
example, but there can be many others.
Choosing a persona sets up information such as
name, title, birthday, phone numbers, e-mail
addresses, and so on. The plural is “personae.”
picker A type of Newton view that pops up
and contains a list of items. The user can select
an item by tapping it. This type of view closes
when the user taps an item or taps outside the
list without making a selection.
picture A saved sequence of drawing
operations that can be played back later.
polygon A shape defined by a sequence of
points representing the polygon’s vertices,
connected by straight lines from one point to
the next.
pop-up See picker.
project The collected files and specifications
that NTK uses to build a package that can be
downloaded and executed on
the Newton.
proto A frame referenced through another
frame’s _proto slot. With regard to views, a
proto is not intended to be directly instantiated—
you reference the proto from a template. The
system supplies several view protos, which an
application can use to implement user interface
elements such as buttons, input fields, and so on.
protocol An agreed-upon set of conventions
for communications between two computers,
such as the protocol used to communicate
between a desktop computer and a Newton device.
raw ink See ink.
receiver The frame that was sent a message.
The receiver for the invocation of a function
object is accessible through the pseudo-variable
self. See also implementor.
recognized text Ink words processed by the
recognition system. Ink drawn by the user is
converted into recognized text when the user has
selected “Text” in the Recognition Preferences
slip or after deferred recognition takes place.
See also ink word.
rectangle A shape defined by two points—its
top-left and its bottom-right corners—or by four
boundaries—its upper, left, bottom, and right
sides.
reference A value that indirectly refers to an
array, frame, or binary object. See also
immediate.
region An arbitrary area or set of areas on the
coordinate plane. The outline of a region should
be one or more closed loops.
resource Raw data—usually bitmaps or
sounds—stored on the development system and
incorporated into a Newton application during
the project build.
restore To replace all the information in
a Newton with information from a file on
the desktop.
restricted entry field A field of a
protoCharEdit view that accepts as user
input only the values specified in the view’s

[p. GL-6]
template slot. For example, a field for entering
phone numbers might restrict acceptable user
input to numerals.
rich string A string object that contains
imbedded ink words. Rich strings create a
compact representation for strings that contain
ink words and can be used with most of the
string-processing functions provided in the
system software. See also rich string format.
rich string format The internal representation
used for rich strings. Each ink word is
represented by a special placeholder character
(kInkChar) in the string. The data for each ink
word is stored after the string terminator
character. The final 32 bits in a rich string
encode information about the rich string.
root view The topmost parent view in the
view hierarchy. All other views descend from
the root view.
rounded rectangle A rectangle with rounded
corners. The shape is defined by the rectangle
itself, along with the diameter of the circles
forming the corners (called the diameter of
curvature).
routing format A frame that describes how to
format an object that is to be sent (routed).
Examples include print routing formats, which
describe how to visually format data, and frame
routing formats, which describe the internal
structure of a frame.
routing slip A view that looks like an
envelope. The transport displays this view after
the user selects a transport-based action from the
Action picker. This view is used by a transport
to collect information needed to send the item.
script icon An icon that executes a function
object when tapped.
self A pseudo-variable that is set to the current
receiver.
shape A data structure used by the drawing
system to draw an image on the screen.
siblings Child frames that have the same
parent frame.
sketch ink See ink.
slot An element of a frame or array that can
hold an immediate or reference.
soup A persistently stored object that contains
a series of frames called entries. Like a database,
a soup has indexes you can use to access entries
in a sorted order.
soupervisor mechanism The system service
that presents the user with information about a
soup when the user taps its icon in the Extras
Drawer. It allows for filing or moving all soup
entries.
soup icon An icon that represents one or more
soups, usually in the Storage folder of the Extras
Drawer.
stationery Refers to the capability of having
different kinds of data within a single
application (such as plain notes and outlines in
the Notepad) and/or to the capability of having
different ways of viewing the same data (such as
the Card and All Info views in the Names file).
Implementing stationery involves writing data
definitions and view definitions. See also data
definition and view definition.
store A physical repository that can contain
soups and packages. A store is like a volume on
a disk on a personal computer.
store part A part that encapsulates a read-only
store. This store may contain one or more soup
objects. Store parts permit soup-like access to
read-only data residing in a package. Store parts
are sometimes referred to as package stores.

[p. GL-7]
target The object being acted upon.
Sometimes the target consists of multiple items,
for example, when multiple items are selected
from an overview for sending.
template A frame that contains the data
description of an object (usually a view). A
template is intended to be instantiated at run
time. See also proto.
text run A sequence of characters that are all
displayed with the same font specification. Text
is represented in paragraph views as a series of
text runs with corresponding style (font spec)
information. See also font spec.
tick A sixtieth of a second.
transport A NewtonScript object that
provides a communication service to the
Newton In/Out Box. It interfaces between the In/
Out Box and an endpoint. Examples include the
print, fax, beam, and mail transports. See also
endpoint.
transport A special type of Newton
application used to send and/or receive data.
Transports communicate with the In/Out Box on
one end and typically to an endpoint object on
the other end. Examples include the built-in
transports such as print, fax, and beam. See also
endpoint.
user proto A proto defined by an application
developer, not supplied by the system.
view The object instantiated at run time from a
template. A view is a frame that represents a
visual object on the screen. The _proto slot of
a view references its template, which defines its
characteristics.
view class A primitive building block on
which a view is based. All view protos are based
directly or indirectly (through another proto) on
a view class. The view class of a view is
specified in the viewClass slot of its template
or proto.
view definition A view template that defines
how to display data from a particular data
definition. A view definition is registered with
the system under the name of the data definition
to which it applies. The shortened term viewDef
is sometimes used. See also data definition.
wedge A pie-shaped segment of an oval,
bounded by a pair of radii joining at the oval’s
center. Contrast with arc.
