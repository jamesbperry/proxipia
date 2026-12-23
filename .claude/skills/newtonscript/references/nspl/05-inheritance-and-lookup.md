# NewtonScript Programming Language, Chapter 5: Inheritance and Lookup

> Source: The NewtonScript Programming Language (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 5-1]
NewtonScript supports several object-oriented features and concepts through
its double inheritance scheme. Frames are the basic data structure in
NewtonScript. Inheritance between frames is set up through slots named
_parent and _proto. This chapter describes parent and prototype (proto)
inheritance. It also tells you
■ how to set up frames with these relationships
■ the rules associated with parent and prototype inheritance
■ how inheritance affects slot and method lookup
■ how inheritance affects setting slot values
■ the uses of parent and prototype inheritance

[p. 5-2]
Inheritance 5
There are two kinds of inheritance in NewtonScript: prototype inheritance
and parent inheritance.
Prototype Inheritance 5
A frame can have a prototype, which is simply another frame it names as the
value of a _proto slot. A frame inherits slots from its prototype if it does not
contain them in itself. If a frame contains a slot with the same name as a slot
in the prototype, it overrides the value of the prototype slot.
You use inheritance from prototype frames (abbreviated as protos) for
■ object refinement—the Newton system has many user interface elements
that are system protos you can use or modify in your own interface
■ persistent storage of data—these values are commonly stored in ROM or
on a PCMCIA card
Creating Prototype Frames 5
You create a prototype relationship between frames by using a special slot
named _proto. The value of this slot must be a reference to the frame you
intend to use as your prototype frame. For example, to use a frame called
pageTemplate as a prototype for a frame called myPage, you include a
_proto slot that evaluates to a reference to the pageTemplate frame. This
is illustrated in Figure 5-1.

[p. 5-3]
Figure 5-1 A prototype frame
Prototype Inheritance Rules 5
If a function in the frame myPage references the slot named topMargin
during run time, as shown in Figure 5-1, the interpreter looks for the value
of topMargin in the frame myPage first. It doesn’t find the slot there it
follows the _proto reference to the frame, pageTemplate. There it finds
a topMargin slot and its value, 1. In this case, the frame myPage inherits
that slot.
If a function in myPage references the slot named leftMargin, that slot is
found in the current frame and evaluates to the value 0.75. In this case, the
value in the current frame overrides the value found in the prototype.
Note that methods in frames can also be inherited and overridden.
The system obtains values during run time by following the prototype
inheritance rules for looking up slot references. NewtonScript looks first in
the current frame for a slot name. If the slot is not found, it looks at the
prototype frame, and if the slot is still not found, it looks at the prototype
frame of that frame, and so on, through all the prototypes in the chain.
pageTemplate
{topMargin:1
bottomMargin:2
leftMargin: 1.5
rightMargin:1.5
}
myPage
{_Proto: pageTemplate
leftMargin: 0.75
}
Prototype Frame

[p. 5-4]
An example of a prototype chain is shown in Figure 5-2. In this figure, the
inheritance chain starts with the current frame, myPage, and follows the
arrows to its prototype frames on the right.
Figure 5-2 A prototype chain
Parent Inheritance 5
Besides prototypical relationships between frames, you can set up hierarchical
parent-child relationships.
Inheritance from parent frames is used for
■ sharing information between objects, both behavior and data objects
■ creating hierarchies, like the view hierarchy of Newton applications
Creating Parent Frames 5
The parent-child link between frames exists by way of a special slot named
_parent, which resides in the child frame. You can set this slot directly in
your code or you can use the drawing tools in the Newton Toolkit to create
view hierarchies automatically. See the Newton Toolkit User’s Guide for more
information about how to do this. Figure 5-3 shows an example of a parentchild relationship between two frames.
Frames that serve as parents can themselves be children of other frames,
thereby forming an inheritance chain extending upwards.
myPage
{_Proto:
pageTemplate,
.
.
}
pageTemplate
{_Proto:
someFrame,
.
.
}
someOtherFrame
{
.
.
}
someFrame
{_Proto:
SomeOtherFrame,
.
.
}

[p. 5-5]
Figure 5-3 Parent-child relationship
Parent Inheritance Rules 5
When you create parent-child hierarchies between frames, NewtonScript
uses an inheritance mechanism that works similarly to prototype inheritance.
As in prototype inheritance, a child frame inherits slots from its parent that it
does not itself contain. However, if a child frame contains a slot name that is
the same as one in a parent frame, the child slot overrides the parent.
In this sense parent inheritance rules are like prototype inheritance rules; the
same mechanism is involved. They differ, however, in that the prototype
inheritance chain is searched in some instances where the parent inheritance
chain is not, and assignment of inherited slots is handled differently in the
two types of inheritance.
myDoc
{_Proto:
.
.
}
myPage
{_parent:myDoc
.
.
}
Parent
Child

[p. 5-6]
Combining Prototype and Parent Inheritance 5
In practice, most frames have prototypes and parents. When a slot is
referenced during run time, the parent inheritance mechanism interacts
with the prototype inheritance mechanism.
The basic rules for inheritance order are
1. NewtonScript looks first in the initial frame for a referenced slot. In
variable lookup the initial frame is the current receiver; in message lookup
it is the given receiver.
2. If the slot is not found, the prototype chain of the initial frame is searched.
3. If the slot is still not found, the search moves up one level to the parent
frame. The parent and its prototype chain are searched in order. The
search then moves up another level (to the parent’s parent) and continues
in the same way until the slot is found.
The numbered arrows in Figure 5-4 indicate the order in which frames are
searched for a slot reference that is made from a function in the current
frame, when that frame has both parent and proto frames.
Basically, prototype inheritance takes precedence over parent inheritance; all
prototype frames on one level are searched before moving up to search a
parent frame and its prototypes on another level.
Remember that these rule take effect within the context of the rules for
variable lookup. When looking up the value of a variable, NewtonScript
searches for the variable first as a local, then as a global, and finally through
the inheritance structure.

[p. 5-7]
Figure 5-4 Prototype and parent inheritance interaction order
Inheritance Rules for Slot and Message Lookup 5
There are a number of ways in which a slot can be accessed in NewtonScript.
Some of these ways search both inheritance chains, some search only the
prototype chain, and some search neither.
If the slot name appears by itself, then both inheritance chains are searched.
In the following expressions, for example, the values of chapterNum, and
1
4
6 7
2
myDoc
chapTemplate
{chapterNum: nil,

header:true

}
sectionTemp
{sides: nil,

.

.

}
pageTemplate
{_proto: sectionTemp,

topMargin: 1,

bottomMargin: 2,

leftMargin: 1.5,

rightMargin: 1.5,

sides: single

}
docTemplate
{paperSize: standard

.

.

}
baseDoc
{_proto: docTemplate,

footer: 1

}
{_proto: baseDoc,

header: nil,

footer: 2

}
5
myChap
{_parent: myDoc,

_Proto: ChapTemplate,

sides: double,

chapNum: 2

}
3
myPage
{_parent: myChap,

_Proto: pageTemplate,

leftMargin: 0.75

}

[p. 5-8]
rightMargin are searched in the order shown by the arrows in Figure 5-4
(after being searched for as locals and globals, of course).
presentChapter := chapterNum;
if rightMargin > 1.0 then ...
However, if the frame.slot or frame.(pathExpression) syntax is
used, as in the following examples, then only the prototype chain will
be searched.
if myChap.header then ...
x:= self.topMargin;
A message-send searches both inheritance chains, whether the receiver
is explicitly mentioned, as in frame:Message(), or is omitted, as in
:Message(). An exception to this rule is that if the keyword inherited
is used, as in inherited:Message(), the search will begins with the
current frame’s prototype frame, and only follows the prototype chain.
Note
Arguments can be made both for and against using
self:Message() as opposed to :Message(). On the one
hand, self:Message() looks like self.slot, which does
not follow the parent inheritance chain and thus might
cause confusion. On the other hand, self:Message() is
arguably more readable, and a common bug can be avoided
by always using this format. Consider these two seemingly
correct lines of code:
:Message1()
:Message2()
This sends Message2 to whatever :Message1() evaluates
to, which is not what was intended. Including self
would have prevented this bug. Another way to avoid this
type of bug is to always include a semicolon (;) after an
expression. ◆

[p. 5-9]
NewtonScript also has two built-in functions that can be used for accessing
frame slots: GetVariable and GetSlot. GetVariable searches both
inheritance chains, and GetSlot searches neither. See Chapter 6, “Built-In
Functions,” for a description of these functions.
Appendix E, “Quick Reference Card,” summarizes the information in
this section.
Inheritance Rules for Testing for the Existence of a Slot 5
Inheritance rules for testing for the existence of a slot are basically the same
as those for slot lookup. When the slot name appears by itself, as in slot
exists, the full inheritance chain is searched. If a frame is explicitly
mentioned however, as in frame.slot exists or self.slot exists,
only the prototype chain is searched.
A method is searched in both inheritance chains, whether a frame appears
before the colon, as in frame:Message exists, or not, as in :Message
exists.
NewtonScript also provides two built-in functions for testing whether a slot
exists: HasVariable, and HasSlot. HasVariable searches both parent
and prototype chains, and HasSlot searches neither. See Chapter 6,
“Built-In Functions,” for a description of these functions
Appendix E, “Quick Reference Card,” summarizes the information in
this section.
Inheritance Rules for Setting Slot Values 5
Inheritance rules apply not only when a slot is referenced, but also when
its value is set. However, the rules are slightly different for setting the value
of a slot.
The basic difference is that slot values are changed in parent frames only
during run time. One reason for this is that prototype frames often exist in
ROM and, therefore, cannot be changed. (Of course, when you first create
the prototype frames their slots can be set, but not when the application
is running.)

[p. 5-10]
When setting a slot, the inheritance search is the same as for slot lookup,
except that the slot is not always set where it is found.
These are the rules for where a slot is set:
1. If a slot exists in the currently executing frame, its value is set there.
2. If the slot exists in the prototype chain of the current frame, a new slot is
made in the currently executing frame and its value is set there.
3. If the slot exists in the parent of the currently executing frame, its value is
set in that parent frame.
4. If the slot exists in the prototype chain of the parent, a new slot is made in
the parent frame at the same level at which it was found, and its value is
set in that parent frame.
Note that if you create a variable from within a function, it is created as a
local variable that is restricted to the scope of the function. If you want to
make sure the slot is made in the receiver, you must specify that by using
self, in an expression like self.slotName := aValue;
If you want to set the value of a slot explicitly in the parent of the current
frame, you can use the expression self._parent.theSlot to force the
slot to be created there.
Note
It is unsafe to reference the _parent slot directly as a
simple expression. A few work arounds are available,
however. You can use the view system message :Parent(),
which returns the current receiver’s parent frame. Also,
using frame._parent or self._parent avoids this
problem. In summary:
_parent is risky
frame:Parent() is OK
self._parent is OK (and should be the same as :Parent())
frame._parent is OK (and should be the same as frame:Parent())
See the Newton Programmer’s Guide for more information on
:Parent() method. ◆

[p. 5-11]
An Object-Oriented Example 5
You may understand inheritance better if you construct an inheritance
structure on which to experiment. You can use the following code:
frame1 := {
slot1: "slot1 from frame1",
slot6: 99};
frame2 := {
_parent: frame1,
slot1: "slot1 from frame2",
slot2: "slot2 from frame2"};
frame3 := {
slot3: "slot3 from frame3",
slot5: 42};
frame4 := {
_parent: frame2,
_proto: frame3,
msg1: func()
begin
//show slot from parent inheritance
Print(slot1);
//show slot from proto inheritance
Print(slot3);

//show slot from parent inheritance - again -
//but doesn't work because
 // self.slot1 only searches proto chain
Print(self.slot1);

//show slot from proto inheritance - again
Print(self.slot3);
end }

[p. 5-12]
This produces the inheritance structure shown in Figure 5-5. When the
message frame4:msg1() is sent, the following output is produced:
"slot1 from frame2"
"slot3 from frame3"
NIL
"slot3 from frame3"
Figure 5-5 An inheritance structure
frame1
{
slot1:"slot1 from frame1"
slot6:99
}
frame3
{
slot3."slot3 from frame3"
slot5:42
}
frame2
{
_parent:frame1
slot1:"slot1 from frame2"
slot2:"slot2 from frame2"
}
frame4
{
_parent:frame2
_proto:frame3
msg1:func()...
}
Prototype frame
Parent frame
Parent frame
