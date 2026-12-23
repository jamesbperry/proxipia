# Newton Programmer's Guide 2.0, Chapter 3: Views

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 3-1]
This chapter provides the basic information you need to know about views and how
to use them in your application.
You should start with this chapter if you are creating an application for Newton
devices, as views are the basic building blocks for most applications. Before
reading this chapter, you should be familiar with the information in Newton Toolkit
User’s Guide and The NewtonScript Programming Language.
This chapter introduces you to views and related items, describing
■ views, templates, the view coordinate system, and the instantiation process for
creating a view
■ common tasks, such as creating a template, redrawing a view, creating special
view effects, and optimizing a view’s performance
■ view constants, methods, and functions
About Views 3
Views are the basic building blocks of most applications. Nearly every individual
visual item you see on the screen—for example, a radio button, or a checkbox—is
a view, and there may even be views that are not visible. Views display information
to the user in the form of text and graphics, and the user interacts with views by
tapping them, writing in them, dragging them, and so on.
Different types of views have inherently different behavior, and you can include
your own methods in views to further enhance their behavior. The primitive view
classes provided in the Newton system are described in detail in Table 2-2 (page 2-4)
in the Newton Programmer’s Reference.
You create or lay out a view with the Newton Toolkit’s graphic editor. The Newton
Toolkit creates a template; that is, a data object that describes how the view will
look and act on the Newton. Views are then created from templates when the
application runs on the Newton.

[p. 3-2]
This section provides detailed conceptual information on views and other items
related to views. Specifically, it covers the following:
■ templates and views and how they relate to each other
■ the coordinate system used in placing views
■ components used to define views
■ application-defined methods that the system sends to views
■ the programmatic process used to create a view
■ new functions, methods, and messages added for 2.0 as well as modifications to
existing view code
Templates 3
A template is a frame containing a description of an object. (In this chapter the
objects referred to are views that can appear on the screen.) Templates contain data
descriptions of such items as fields for the user to write into, graphic objects,
buttons, and other interactive objects used to collect and display information.
Additionally, templates can include methods, which are functions that give the
view behavior.
Note
A template can also describe nongraphic objects like
communication objects. Such objects have no visual
representation and exist only as logical objects. ◆
An application exists as a collection of templates, not just a single template. There
is a parent template that defines the application window and its most basic
features. From this parent template springs a hierarchical collection of child
templates, each defining a small piece of the larger whole. Each graphic object,
button, text field, and so on is defined by a separate template. Each child template
exists within the context of its parent template and inherits characteristics from its
parent template, though it can override these inherited characteristics.
Within the Newton object system, a template for a view exists as a special kind of
frame; that is, a frame containing or inheriting a particular group of slots
(viewClass, viewBounds, viewFlags, and some other optional slots) that
define the template’s class, dimensions, appearance, and other characteristics.
Templates are no different from any other frames, except that they contain or
inherit these particular slots (in addition to others). For more information about
frames, slots, and the NewtonScript language, see The NewtonScript Programming
Language.

[p. 3-3]
Figure 3-1 shows a collection of template frames that might make up an application.
The frame at the top represents the highest-level parent template. Each template
that has children contains a viewChildren (or stepChildren) slot whose
value is an array of references to its child templates.
Figure 3-1 Template hierarchy
Arrows indicate

a reference to objects
Child Template

{Slot: data
Slot: data
.

.

.

}
Child Template

{Slot: data
Slot: data
.

.

.

}
Child Template

{Slot: data
Slot: data
.

.

.

}
Child Template

{Slot: data
Slot: data
.

.

.

viewChildren:
[frameRef, frameRef]}
Parent Template
{Slot: data
Slot: data
.

.

.

viewChildren:
[frameRef, frameRef]}

[p. 3-4]
Views 3
A template is a data description of an object. A view is the visual representation of
the object that is created when the template is instantiated. The system reads the
stored description in the template and creates a view on the screen—for example, a
framed rectangle containing a title.
Besides the graphic representation you see on the screen, a view consists of a
memory object (a frame) that contains a reference to its template and also contains
transient data used to create the graphic object. Any changes to view data that occur
during run time are stored in the view, not in its template. This is an important point—
after an application has started up (that is, once the views are instantiated from their
templates), all changes to slots occur in the view; the template is never changed.
This distinction between templates and views with respect to changing slot values
occurs because of the NewtonScript inheritance mechanism. During run time,
templates, containing static data, are prototypes for views, which contain dynamic
data. To understand this concept, it is imperative that you have a thorough
understanding of the inheritance mechanism as described in The NewtonScript
Programming Language.
You can think of a template as a computer program stored on a disk. When the
program starts up, the disk copy (the template) serves as a template; it is copied
into dynamic memory, where it begins execution. Any changes to program
variables and data occur in the copy of the program in memory (the view), not in
the original disk version.
However, the Newton system diverges from this metaphor in that the view is not
actually a copy of the template. To save RAM use, the view contains only a reference
to the template. Operations involving the reading of data are directed by reference
to the template if the data is not first found in the view. In operations in which data
is written or changed, the data is written into the view.
Because views are transient and data is disposed of when the view is closed, any
data written into a view that needs to be saved permanently must be saved elsewhere
before the view disappears.
A view is linked with its template through a _proto slot in the view. The value of
this slot is a reference to the template. Through this reference, the view can access
slots in its template. Templates may themselves contain _proto slots which
reference other templates, called protos, on which they are built.
Views are also linked to other views in a parent-child relationship. Each view
contains a _parent slot whose value is a reference to its parent view; that is, the
view that encloses it. The top-level parent view of your application is called the

[p. 3-5]
application base view. (Think of the view hierarchy as a tree structure in which
the tree is turned upside down with its root at the top. The top-level parent view is
the root view.)
Figure 3-2 shows the set of views instantiated from the templates shown in
Figure 3-1. Note that this example is simplified in that it shows a separate template
for each view. In practice, multiple views often share a single template. Also, this
example doesn’t show templates that are built on other protos.
Figure 3-2 View hierarchy
Arrows indicate a

reference to parent/child
Templates

(permanent, read-only)
Views

(transient, writable)
Arrows indicate a

reference to protos
Parent View

{_proto:

.

.

.

}
Child Template C

{

.

.

.

}
Child Template B

{

.

.

.

}
Child Template D

{

.

.

.

}
Parent Template

{

.

.

.

viewChildren:[]

}
Child Template A

{

.

.

.

viewChildren:[]

}
Child View B

{

.

_parent:

_proto:

.

}
Child View A

{_parent:

_proto:

.

.

.

}
Child View D

{

.

_parent:

_proto:

.

}
Child View C

{_parent:

_proto:

.

.

.

}

[p. 3-6]
Figure 3-3 shows an example of what this view hierarchy might represent on
the screen.
Figure 3-3 Screen representation of view hierarchy
The application base view of each application exists as a child of the system root
view. The root view is essentially the blank screen that exists before any other
views are drawn. It is the ancestor of all other views that are instantiated.
Coordinate System 3
The view coordinate system is a two-dimensional plane. The (0, 0) origin point of
the plane is assigned to the upper-left corner of the Newton screen, and coordinate
values increase to the right and (unlike a Cartesian plane) down. Any pixel on the
screen can be specified by a vertical coordinate and a horizontal coordinate.
Figure 3-4 (page 3-7) illustrates the view system coordinate plane.
Views are defined by rectangular areas that are usually subsets of the screen. The
origin of a view is usually its upper-left corner, though the origin can be changed.
The coordinates of a view are relative to the origin of its parent view—they are not
screen coordinates.
It is helpful to conceptualize the coordinate plane as a two-dimensional grid.
The intersection of a horizontal and vertical grid line marks a point on the
coordinate plane.
Note the distinction between points on the coordinate grid and pixels, the dots
that make up a visible image on the screen. Figure 3-5 illustrates the relationship
between the two: the pixel is down and to the right of the point by which it
is addressed.
Parent

View
Child B
Child A
Child C
Child D

[p. 3-7]
Figure 3-4 View system coordinate plane
Figure 3-5 Points and pixels
-6
6
5
4
3
2
1
-6 -5 -4 -3 -2 -1
1 2 3 4 5 6
-5
-4
-3
-2
-1 h
v
Grid lines
Point
Pixel

[p. 3-8]
As the grid lines are infinitely thin, so a point is infinitely small. Pixels, by contrast,
lie between the lines of the coordinate grid, not at their intersections.
This relationship gives them a definite physical extent, so that they can be seen on
the screen.
Defining View Characteristics 3
A template that describes a view is stored as a frame that has slots for view
characteristics. Here is a NewtonScript example of a template that describes a view:
{viewClass: clView,
viewBounds: RelBounds( 20, 50, 94, 142 ),
viewFlags: vNoFlags,
viewFormat:vfFillWhite+vfFrameBlack+vfPen(1),
viewJustify: vjCenterH,
viewFont: simpleFont10,
declareSelf: 'base,
debug: "dialer",
};
Briefly, the syntax for defining a frame is:
{slotName: slotValue,
slotName: slotValue,
...};
where slotName is the name of a slot, and slotValue is the value of a slot. For more
details on NewtonScript syntax, refer to The NewtonScript Programming Language.
Frames serving as view templates have slots that define the following kinds of view
characteristics:
Class The viewClass slot defines the class of graphic object from
which the view is constructed.
Behavior The viewFlags slot defines other primary view behaviors
and controls recognition behavior.
Location, size, and alignment
The viewBounds and viewJustify slots define the
location, size, and alignment of the view and its contents.
Appearance The viewFormat slot defines the frame and fill
characteristics. The viewFillPattern and
viewFramePattern slots control custom patterns.
Transfer modes used in drawing the view are controlled
by the viewTransferMode slot.

[p. 3-9]
Opening and closing animation effects
The viewEffect slot defines an animation to be performed
when the view is displayed or hidden.
Other attributes Some other slots define view characteristics such as font,
copy protection, and so on.
Inheritance links The _proto, _parent, viewChildren, and
stepChildren slots contain links to a view’s template,
parent view, and child views.
These different categories of view characteristics are described in the following
sections.
Class 3
The viewClass slot defines the view class. This information is used by the
system when creating a view from its template. The view class describes the type
of graphic object to be used to display the data described in the template. The view
classes built into the system serve as the primitive building blocks from which all
visible objects are constructed. The view classes are listed and described in Table 2-2
(page 2-4) in the Newton Programmer’s Reference.
Behavior 3
The viewFlags slot defines behavioral attributes of a view other than those that
are derived from the view class. Each attribute is represented by a constant defined
as a bit flag. Multiple attributes are specified by adding them together, like this:
vVisible+vFramed
Note that in the NTK viewFlags editor, multiple attributes are specified simply by
checking the appropriate boxes.
Some of the viewFlags constants are listed and described in Table 2-4 (page 2-11)
in the Newton Programmer’s Reference. There are also several additional constants
you can specify in the viewFlags slot that control what kinds of pen input (taps,
strokes, words, letters, numbers, and so on) are recognized and handled by the view.
These other constants are described in “Recognition” (page 9-1).
View behavior is also controlled through methods in the view that handle system
messages. As an application executes, its views receive messages from the system,
triggered by various events, usually the result of a user action. Views can handle
system messages by having methods that are named after the messages. You
control the behavior of views by providing such methods and including code that
operates on the receiving view or other views.
For a detailed description of the messages that views can receive, and information
on how to handle them, see “Application-Defined Methods” (page 3-26).”

[p. 3-10]
Handling Pen Input 3
The use of the vClickable viewFlags constant to control pen input is
important to understand, so it is worth covering here, even though it is discussed in
more detail in “Recognition” (page 9-1). The vClickable flag must be set for a
view to receive input. If this flag is not set for a view, that view cannot accept any
pen input.
If you have a view whose vClickable flag is not set, pen events, such as a tap,
will “fall through” that view and be registered in a background view that does
accept pen input. This can cause unexpected results if you are not careful. You
can prevent pen events from registering in the wrong view by setting the
vClickable flag for a view and providing a ViewClickScript method in the
view that returns non-nil. This causes the view to capture all pen input within
itself, instead of letting it “fall through” to a different view. If you want to capture
pen events in a view but still prevent input (and electronic ink), do not specify any
other recognition flags besides vClickable.
If you want strokes or gestures but want to prevent clicks from falling through up
the parent chain, return the symbol 'skip. This symbol tells the view system not
to allow the stroke to be processed by the parent chain, but instead allows the
stroke to be processed by the view itself for recognition behavior.
Several other viewFlags constants are used to control and constrain the recognition
of text, the recognition of shapes, the use of dictionaries, and other input-related
features of views. For more information, refer to “Recognition” (page 9-1).
Location, Size, and Alignment 3
The location and size of a view are specified in the viewBounds slot of the view
template. The viewJustify slot affects the location of a view relative to other
views. The viewJustify slot also controls how text and pictures within the view
are aligned and limits how much text can appear in the view (one line, one word,
and so on).
The viewOriginX and viewOriginY slots control the offset of child views
within a view.
View Bounds 3
The viewBounds slot defines the size and location of the view on the screen. The
value of the viewBounds slot is a frame that contains four slots giving the view
coordinates (all distances are in pixels). For example:
{left: leftValue,
 top: topValue,
 right: rightValue,
 bottom: bottomValue
}

[p. 3-11]
leftValue The distance from the left origin of the parent view to the left
edge of the view.
topValue The distance from the top origin of the parent view to the top
edge of the view.
rightValue The distance from the left origin of the parent view to the
right edge of the view.
bottomValue The distance from the top origin of the parent view to the
bottom edge of the view.
Note
The values in the viewBounds frame are interpreted as
described here only if the view alignment is set to the default
values. Otherwise, the view alignment setting changes the way
viewBounds values are used. For more information, see “View
Alignment” (page 3-13). ◆
As shown in Figure 3-6, all coordinates are relative to a view’s parent, they are not
actual screen coordinates.
Figure 3-6 Bounds parameters
When you are using the Newton Toolkit (NTK) to lay out views for your application, the viewBounds slot is set automatically when you drag out a view in the
layout window. If you are writing code in which you need to specify a viewBounds
slot, you can use one of the global functions such as SetBounds or RelBounds,
which are described in “Finding the Bounds of Views” (page 3-39).
View

Parent View

Top

Bottom

Left

Right

[p. 3-12]
View Size Relative to Parent Size 3
A view is normally entirely enclosed by its parent view. You shouldn’t create a
view whose bounds extend outside its parent’s bounds. If you do create such a view,
for example containing a picture that you want to show just part of, you need to set
the vClipping flag in the viewFlags slot of the parent view.
If you do not set the vClipping flag for the parent view, the behavior is
unpredictable. The portions of the view outside the parent’s bounds may or may
not draw properly. All pen input is clipped to the parent’s bounds.
Note that the base views of all applications (all root view children, in fact) are
automatically clipped, whether or not the vClipping flag is set.
If your application base view is very small and you need to create a larger floating
child view, for example, a slip, you should use the BuildContext function. This
function creates a special view that is a child of the root view. To open the view,
you send the Open message to it.
Using Screen-Relative Bounds 3
Newton is a family of products with varying screen sizes. If you want your
application to be compatible with a variety of individual Newton products, you
should design your application so that it sizes itself dynamically (that is, at run
time), accounting for the size of the screen on which it is running, which could be
smaller or larger than the original Newton MessagePad screen.
You may want to dynamically size the base view of your application so that it
changes for different screen sizes, or you may want it to remain a fixed size on all
platforms. In the latter case, you should still check the actual screen size at run
time to make sure there is enough room for your application.
You can use the global function GetAppParams to check the size of the screen at
run time. This function returns a frame containing the coordinates of the drawable
area of the screen, as well as other information (see “Utility Functions Reference”
(page 23-1) in the Newton Programmer’s Reference for a description). The frame
returned looks like this:
{appAreaLeft: 0,
 appAreaTop: 0,
 appAreaWidth: 240,
 appAreaHeight: 320,
...}
The following example shows how to use the ViewSetupFormScript method in
your application base view to make the application a fixed size, but no larger than
the size of the screen:

[p. 3-13]
viewSetupFormScript: func()
begin
local b := GetAppParams();
self.viewbounds := RelBounds(
b.appAreaLeft,
b.appAreaTop,
min(200, b.appAreaWidth), // 200 pixels wide max
min(300, b.appAreaHeight)); // 300 pixels high max
end
Don’t blindly size your application to the full extents of the screen. This might look
odd if your application runs on a system with a much larger screen.
Do include a border around your application base view. That way, if the application
runs on a screen that is larger than the size of your application, the user will be able
to clearly see its boundaries.
The important point is to correctly size the application base view. Child views are
positioned relative to the application base view. If you have a dynamically sizing
application base view, make sure that the child views also are sized dynamically, so
that they are laid out correctly no matter how the dimensions of the base view
change. You can ensure correct layout by using parent-relative and sibling-relative
view alignment, as explained in the next section, “View Alignment.”
One additional consideration you should note is that on a larger screen, it may be
possible for the user to move applications around. You should not rely on the
top-left coordinate of your application base view being fixed. To prevent this from
happening check your application’s current location when you work with global
coordinates. To do this, send the GlobalBox message to your application base view.
View Alignment 3
The viewJustify slot is used to set the view alignment and is closely linked in
its usage and effects with the viewBounds slot.
The viewJustify slot specifies how text and graphics are aligned within the
view and how the bounds of the view are aligned relative to its parent or sibling
views. (Sibling views are child views that have a common parent view.)
In the viewJustify slot, you can specify one or more alignment attributes,
which are represented by constants defined as bit flags. You can specify one
alignment attribute from each of the following groups:
■ horizontal alignment of view contents (applies to views of class
clParagraphView and clPictureView only)
■ vertical alignment of view contents (applies to views of class
clParagraphView and clPictureView only)

[p. 3-14]
■ horizontal alignment of the view relative to its parent or sibling view
■ vertical alignment of the view relative to its parent or sibling view
■ text limits
For example, you could specify these alignment attributes for a button view that has
its text centered within the view and is placed relative to its parent and sibling views:
vjCenterH+vjCenterV+vjSiblingRightH+vjParentBottomV+oneLineOnly
If you don’t specify an attribute from a group, the default attribute for that group
is used.
The view alignment attributes and the defaults are listed and described in Table 3-1.
The effects of these attributes are illustrated in Figure 3-7, following the table.
Sibling setting are not used if the view has not previous setting, instead the parent
settings are used.
Table 3-1 viewJustify constants
Constant Value Description
Horizontal alignment of view contents
vjLeftH 0 Left alignment (default).
vjCenterH 2 Center alignment (default for clPictureView only).
vjRightH 1 Right alignment.
vjFullH 3 Stretches the view contents to fill the entire view width.
Vertical alignment of view contents1
vjTopV 0 Top alignment (default).
vjCenterV 4 Center alignment (default for clPictureView only).
vjBottomV 8 Bottom alignment.
vjFullV 12 For views of the clPictureView class only;
stretches the picture to fill the entire view height.
Horizontal alignment of the view relative to its parent or sibling view2
vjParentLeftH 0 The left and right view bounds are relative to the
parent’s left side (default).
continued

[p. 3-15]
vjParentCenterH 16 The difference between the left and right view bounds
is used as the width of the view. If you specify zero
for left, the view is centered in the parent view. If you
specify any other number for left, the view is offset
by that much from a centered position (for example,
specifying left = 10 and right = width+10 offsets the
view 10 pixels to the right from a centered position).
vjParentRightH 32 The left and right view bounds are relative to the
parent’s right side, and will usually be negative.
vjParentFullH 48 The left bounds value is used as an offset from the left
edge of the parent and the right bounds value as an
offset from the right edge of the parent (for example,
specifying left = 10 and right = -10 leaves a 10-pixel
margin on each side).
vjSiblingNoH 0 (Default) Do not use sibling horizontal alignment.
vjSiblingLeftH 2048 The left and right view bounds are relative to the
sibling’s left side.
vjSiblingCenterH 512 The difference between the left and right view bounds
is used as the width of the view. If you specify zero
for left, the view is centered in relation to the sibling
view. If you specify any other number for left,
the view is offset by that much from a centered
position (for example, specifying left = 10 and
right = width+10 offsets the view 10 pixels to the
right from a centered position).
vjSiblingRightH 1024 The left and right view bounds are relative to the
sibling’s right side.
vjSiblingFullH 1536 The left bounds value is used as an offset from the left
edge of the sibling and the right bounds value as an
offset from the right edge of the sibling (for example,
specifying left = 10 and right = -10 indents the view
10 pixels on each side relative to its sibling).
Vertical alignment of the view relative to its parent or sibling view3
vjParentTopV 0 The top and bottom view bounds are relative to the
parent’s top side (default).
continued
Table 3-1 viewJustify constants (continued)
Constant Value Description

[p. 3-16]
vjParentCenterV 64 The difference between the top and bottom view
bounds is used as the height of the view. If you
specify zero for top, the view is centered in the parent
view. If you specify any other number for top,
the view is offset by that much from a centered
position (for example, specifying top = -10 and
bottom = height-10 offsets the view 10 pixels above
a centered position).
vjParentBottomV 128 The top and bottom view bounds are relative to the
parent’s bottom side.
vjParentFullV 192 The top bounds value is used as an offset from the top
edge of the parent and the bottom bounds value as an
offset from the bottom edge of the parent (for
example, specifying top = 10 and bottom = -10 leaves
a 10-pixel margin on both the top and the bottom).
vjSiblingNoV 0 (Default) Do not use sibling vertical alignment.
vjSiblingTopV 16384 The top and bottom view bounds are relative to the
sibling’s top side.
vjSiblingCenterV 4096 The difference between the top and bottom view
bounds is used as the height of the view. If you
specify zero for top, the view is centered in relation to
the sibling view. If you specify any other number for
top, the view is offset by that much from a centered
position (for example, specifying top = -10 and
bottom = height-10 offsets the view 10 pixels above a
centered position).
vjSiblingBottomV 8192 The top and bottom view bounds are relative to the
sibling’s bottom side.
vjSiblingFullV 12288 The top bounds value is used as an offset from the top
edge of the sibling and the bottom bounds value as an
offset from the bottom edge of the sibling (for
example, specifying top = 10 and bottom = -10
indents the view 10 pixels on both the top and the
bottom sides relative to its sibling).
continued
Table 3-1 viewJustify constants (continued)
Constant Value Description

[p. 3-17]
1 For views of the clParagraphView class, the vertical alignment constants vjTopV, vjCenterV, and
vjBottomV apply only to paragraphs that also have the oneLineOnly viewJustify flag set. 2 If you are applying horizontal sibling-relative alignment and the view is the first child, it is positioned according
to the horizontal parent-relative alignment setting. 3 If you are applying vertical sibling-relative alignment and the view is the first child, it is positioned according to
the vertical parent-relative alignment setting.
Text limits
noLineLimits 0 (Default) No limits, text wraps to next line.
oneLineOnly 8388608 Allows only a single line of text, with no wrapping.
oneWordOnly 16777216 Allows only a single word. (If the user writes another
word, it replaces the first.)
Indicate that a bounds value is a ratio
vjNoRatio 0 (Default) Do not use proportional alignment.
vjLeftRatio 67108864 The value of the slot viewBounds.left is
interpreted as a percentage of the width of the parent
or sibling view to which this view is horizontally
justified.
vjRightRatio 134217728 The value of the slot viewBounds.right is
interpreted as a percentage of the width of the parent
or sibling view to which this view is horizontally
justified.
vjTopRatio 268435456 The value of the slot viewBounds.top is
interpreted as a percentage of the height of the parent
or sibling view to which this view is vertically
justified.
vjBottomRatio -536870912 The value of the slot viewBounds.bottom is
interpreted as a percentage of the height of the parent
or sibling view to which this view is vertically
justified.
vjParentAnchored 256 The view is anchored at its location in its parent view,
even if the origin of the parent view is changed. Other
sibling views will be offset, but not child views with
this flag set.
Table 3-1 viewJustify constants (continued)
Constant Value Description

[p. 3-18]
Figure 3-7 View alignment effects
Horizontal alignment of view contents Vertical alignment of view contents
Justify v jFullV

[p. 3-19]
Figure 3-7 View alignment effects (continued)
View Alignment effects2
Figure 3-7 continued
Basic Views / Newton Programmer's Guide
Frame size 410 points wide, 200 points deep.
Apple Computer Inc.
Peggy Kunz, Illustrator
Adobe Illustrator 5.0
Horizontal alignment of the view

relative to its parent view
Horizontal alignment of the view

relative to its sibling view
Parent
viewBounds:
{left:0. Top:25,

Right:175,

Bottom:75}
viewBounds:
{left:0. Top:100,

Right:175,

Bottom:150}
viewBounds:
{left:175.

Top:175, Right:0,

Bottom:225}
viewBounds:
{left:0. Top:250,

Right:0,

Bottom:300}
Sibling View
Each of the

paragraph views

has the same

viewBounds:
{Left:0,

Top:23,

Right:185,

Bottom:43}
Vertical alignment of the view

relative to its parent view
Vertical alignment of the view

relative to its sibling view
Parent View
vjParentTopV

viewBounds:
{left:5. Top:0,

Right:45,

Bottom:40}
vjParentCenterV

viewBounds:
{left:0. Top:100,

Right:175,

Bottom:150}
vjParentBottomV

viewBounds:
{left:105.

Top:40,

Right:145,

Bottom:0}
vjParentFullV

viewBounds:
{left:165.

Top:40,

Right:205,

Bottom:40}
Sibling View
Each of the

paragraph views

has the same

viewBounds:
{Left:31,

Top:0,

Right:215,

Bottom:20}

[p. 3-20]
viewOriginX and viewOriginY Slots 3
These slots can be read but not written or set. Instead, use Setorigin to set the
origin offset for a view. For more information, see “Scrolling View Contents”
(page 3-41).
If you use these slots to specify an offset, the point you specify becomes the new
origin. Child views are drawn offset by this amount. This is useful for displaying
different portions of a view whose content area is larger than its visible area.
Appearance 3
The viewFormat slot defines view attributes such as its fill pattern, frame pattern,
frame type, and so on. Custom fill and frame patterns are defined using the
viewFillPattern and viewFramePattern slots.
The viewTransferMode slot controls the appearance of the view when it is drawn
on the screen; that is, how the bits being drawn interact with bits on the screen.
View Format 3
The viewFormat slot defines visible attributes of a view such as its fill pattern,
frame type, and so on. In the viewFormat slot, you can specify one or more
format attributes, which are represented by constants defined as bit flags. You can
specify one format attribute from each of the following groups:
■ view fill pattern
■ view frame pattern
■ view frame thickness
■ view frame roundness
■ view frame inset (this is the white space between the view bounds and view frame)
■ view shadow style
■ view line style (these are solid or dotted lines drawn in the view to make it look
like lined paper)
Multiple attributes are specified by adding them together like this:
vfFillWhite+vfFrameBlack+vfPen(2)+vfLinesGray
Note that the frame of a view is drawn just outside of the view bounding box, not
within it.
The fill for a view is drawn before the view contents and the frame is drawn after
the contents.

[p. 3-21]
IMPORTANT
Many views need no fill pattern, so you may be inclined to set the
fill pattern to “none” when you create such a view. However, it’s
best to fill the view with white, if the view may be explicitly
dirtied (in need of redrawing) and if you don’t need a transparent
view. This increases the performance of your application because
when the system is redrawing the screen, it doesn’t have to update
views behind those filled with a solid color such as white.
However, don’t fill all views with white, since there is some small
overhead associated with fills; only use this technique if the view
is one that is usually dirtied.
Also, note that the application base view always appears opaque,
as do all child views of the root view. That is, if no fill is set for
the application base view, it automatically appears to be filled
with white. ▲
The view format attributes are listed and described in Table 2-5 (page 2-13) in the
Newton Programmer’s Reference.
Custom Fill and Frame Patterns 3
Custom fill and custom view frame patterns are set for a view by using the
vfCustom flag, as shown in Table 2-5 (page 2-13) in the Newton Programmer’s
Reference, and by using following two slots:
viewFillPattern
Sets a custom fill pattern that is used to fill the view.
viewFramePattern
Sets a custom pattern that is used to draw the frame lines
around the view, if the view has a frame.
You can use custom fill and frame patterns by setting the value of the
viewFillPattern and viewFramePattern slots to a binary data structure
containing a custom pattern. A pattern is simply an eight-byte binary data structure
with the class 'pattern.
You can use this NewtonScript trick to create binary pattern data structures “on
the fly”:
DefineGlobalConstant('myPat,SetLength(SetClass(Clone
 ("\uAAAAAAAAAAAAAAAA"),'pattern), 8));
This code clones a string, which is already a binary object, and changes its class to
'pattern. The string is specified with hexadecimal character codes whose binary
representation is used to create the pattern. Each two-digit hex code creates one
byte of the pattern.

[p. 3-22]
Drawing Transfer Mode for Views 3
The viewTransferMode slot specifies the transfer mode to be used for
drawing in the view. The transfer mode controls how bits being drawn are placed
over existing bits on the screen. The constants that you can specify for the
viewTransferMode slot are listed and described in Table 2-6 (page 2-14) in
the Newton Programmer’s Reference.
The transfer mode is used to specify how bits are copied onto the screen when
something is drawn in a view. For each bit in the item to be drawn, the system finds
the existing bit on the screen, performs a Boolean operation on the pair of bits, and
displays the resulting bit.
The first eight transfer modes are illustrated in Figure 3-8. The last transfer mode,
in addition to those shown, modeMask, is a special one, and its effects are
dependent on the particular picture being drawn and its mask.
Figure 3-8 Transfer modes
In Figure 3-8, the Source item represents something being drawn on the screen.
The Destination item represents the existing bits on the screen. The eight patterns
below these two represent the results for each of the standard transfer modes.
modesNotCopy modesNotOr modesNotXor modesNotBic
Source
modeCopy modeOr modeXor modeBic
Destination (Screen)

[p. 3-23]
Opening and Closing Animation Effects 3
Another attribute of a view that you can specify is an animation that occurs when
the view is opened or closed on the screen. If an effect is defined for a view, it occurs
whenever the view is sent an Open, Close, Show, Hide, or Toggle message.
Use the viewEffect slot to give the view an opening or closing animation.
Alternately, you can perform one-time effects on a view by sending it one of these
view messages: Effect, SlideEffect, RevealEffect, or Delete. These
methods are described in “Animating Views” (page 3-40).
The viewEffect slot specifies an animation that occurs when a view is shown or
hidden. If this slot is not present, the view will not animate at these times. There
are several predefined animation types. You can also create a custom effect using a
combination of viewEffect flags from Table 2-7 (page 2-86) in Newton
Programmer’s Reference. To use one of the predefined animation types, specify the
number of animation steps, the time per step, and the animation type, with the
following values:
fxSteps(x) In x specify the number of steps you want, from 1 to 15.
fxStepTime(x) In x specify the number of ticks that you want each step to
take, from zero to 15 (there are 60 ticks per second).
Specify one of the following values to select the type of animation effect desired:
■ fxCheckerboardEffect—reveals a view using a checkerboard effect, where
adjoining squares move in opposite (up and down) directions.
■ fxBarnDoorOpenEffect—reveals a view from center towards left and right
edges, like a barn door opening where the view is the inside of the barn.
■ fxBarnDoorCloseEffect—reveals a view from left and right edges towards
the center, like a barn door closing where the view is painted on the doors.
■ fxVenetianBlindsEffect—reveals a view so that it appears behind
venetian blinds that open.
■ fxIrisOpenEffect—changes the size of an invisible “aperture” covering the
view, revealing an ever-increasing portion of the full-size view as the aperture
opens.
■ fxIrisCloseEffect—like fxIrisOpenEffect, except that it decreases
the size of an invisible “aperture” covering the view, as the aperture closes.
■ fxPopDownEffect—reveals a view as it slides down from its top boundary.
■ fxDrawerEffect—reveals a view as it slides up from its bottom boundary.
■ fxZoomOpenEffect—expands the image of the view from a point in the
center until it fills the screen; that is, the entire view appears to grow from a
point in the center of the screen.

[p. 3-24]
■ fxZoomCloseEffect—opposite of fxZoomOpenEffect. This value
shrinks the image of the view from a point in the center until it disappears or
closes on the screen.
■ fxZoomVerticalEffect—the view expands out from a horizontal line in the
center of its bounds. The top half moves upward and lower half moves
downward.
A complete viewEffect specification might look like this:
fxVenetianBlindsEffect+fxSteps(6)+fxStepTime(8)
You can omit the fxSteps and fxStepTime constants and appropriate defaults
will be used, depending on the type of the effect.
Table 2-7 (page 2-86) in Newton Programmer’s Reference lists the constants that
you can use in the viewEffect slot to create custom animation effects. You
combine these constants in different ways to create different effects. For example,
the predefined animation type fxCheckerboardEffect is defined as:
fxColumns(8)+fxRows(8)+fxColAltPhase+fxRowAltPhase+fxDown
It is difficult to envision what the different effects will look like in combination, so it
is best to experiment with various combinations until you achieve the effect you want.
Other Characteristics 3
Other view characteristics are controlled by the following slots:
viewFont Specifies the font used in the view. This slot applies only to
views that hold text, that is, views of the class
clParagraphView. For more information about how to
specify the font, see the section “Using Fonts for Text and
Ink Display” (page 8-17) in “Text and Ink Input and Display”
declareSelf When the template is instantiated, a slot named with the
value of this slot is added to the view. Its value is a reference
to itself. For example, if you specify declareSelf:'base,
a slot named base is added to the view and its value is set to
a reference to itself. Note that this slot is not inherited by the
children of a view; it applies only to the view within which
it exists.
Inheritance Links 3
These slots describe the template’s location in the inheritance chain, including
references to its proto, parent, and children. The following slots are not inherited
by children of the template.
_proto Contains a reference to a proto template. This slot is created
when the view opens.

[p. 3-25]
_parent Contains a reference to the parent template. This slot is
created when the view opens. Note that it’s best to use the
Parent function to access the parent view at run time, rather
than directly referencing the _parent slot.
stepChildren Contains an array that holds references to each of the
template’s child templates. This slot is created and set
automatically when you graphically create child views in
NTK. This slot is for children that you add to a template.
viewChildren Contains an array that holds references to each of a system
proto’s child templates. Because this slot is used by system
protos, you should never modify it or create a new one with
this name. If you do so, you may be inadvertently overriding
the children of a system proto. An exception to this rule
occurs for clEditView; you might want to edit the
viewChildren slot of a clEditView. See Table 2-1, “View
class constants,” (page 2-2) in Newton Programmer’s Guide
for details.
The reason for the dual child view slots is that the viewChildren slot is used by
the system protos to store their child templates. If you create a view derived from
one of the system protos and change the viewChildren slot (for example, to add
your own child templates programmatically), you would actually be creating a new
viewChildren slot that would override the one in the proto, and the child
templates of the proto would be ignored.
The stepChildren slot has been provided instead as a place for you to put your
child templates, if you need to do so from within a method. By adding your
templates to this slot, the viewChildren slot of the proto is not overridden. Both
groups of child views are created when the parent view is instantiated.
If you are only creating views graphically using the Newton Toolkit palette, you don’t
need to worry about these internal details. The Newton Toolkit always uses the
stepChildren slot for you.
You may see either viewChildren, stepChildren, or both slots when you
examine a template at run time in the Newton Toolkit Inspector window. Child
templates can be listed in either slot, or both. When a view is instantiated, all the
child views from both of these two slots are also created. Note that the templates in
the viewChildren slot are instantiated first, followed by the templates in the
stepChildren slot.
If you are adding child views in a method that will not be executed until run time,
you need to use the stepChildren slot to do this. If there isn’t a
stepChildren slot, create one and put your views there.

[p. 3-26]
IMPORTANT
Remember that the viewChildren and stepChildren arrays
contain templates, not views. If you try to send a message like
Hide to one of the objects listed in this array, the system will
probably throw an exception because it is not a view.
During run time, if you want to obtain references to the child
views of a particular view, you must use the ChildViewFrames
method. This method returns views from both the
viewChildren and stepChildren slots. This method is
described in “Getting References to Views” (page 3-32). ▲
Application-Defined Methods 3
As your application executes, it receives messages from the system that you can
choose to handle by providing methods that are named after the messages. These
messages give you a chance to perform your own processing as particular events
are occurring.
For example, with views, the system performs default initialization operations
when a view is instantiated. It also sends a view a ViewSetupFormScript
message. If you provide a method to handle this message, you can perform your
own initialization operations in the method. However, handling system messages in
your application is optional.
The system usually performs its own actions to handle each event for which it
sends your view messages. Your system message-handling methods do not override
these system actions. You cannot change, delete, or substitute for the default system
event-handling actions. Your system message-handling methods augment the
system actions.
For example, when the view system receives a Show command for a view, it
displays the view. It also sends the view the ViewShowScript message. If you
have provided a ViewShowScript method, you can perform any special
processing that you need to do when the view is displayed.
The system sends messages to your application at specific times during its handling
of an event. Some messages are sent before the system does anything to respond to
the event, and some are sent after the system has already performed its actions. The
timing is explained in each of the message descriptions in “Application–Defined
Methods” (page 2-65) in the Newton Programmer’s Reference.
View Instantiation 3
View instantiation refers to the act of creating a view from its template. The process
of view instantiation includes several steps and it is important to understand when
and in what order the steps occur.

[p. 3-27]
Declaring a View 3
Before diving into the discussion of view instantiation, it is important to understand
the term declaring. Declaring a view is something you do during the application
development process using the Newton Toolkit (NTK). Declaring a view allows it
to be accessed symbolically from another view.
In NTK, you declare a view using the Template Info command. (Although the
phrase “declaring a view” is being used here, at development time, you’re really
just dealing with the view template.) In the Template Info dialog, you declare a
view by checking the box entitled “Declare To,” and then choosing another view in
which to declare the selected view. The name you give your view must be a valid
symbol, and not a reserved word or the name of a system method.
You always declare a view in its parent or in some other view farther up the parent
chain. It’s best, for efficiency and speed, to declare a view in the lowest level
possible in the view hierarchy; that is, in its parent view or as close to it as possible.
If you declare a view in a view other than the parent view, it may get the wrong
parent view. Because the view’s parent is wrong, its coordinates will be wrong as
well, so it will show up at the wrong position on screen.
Declaring a view simply puts the declared view in the named slot. See Appendix A,
“The Inside Story on Declare,” for a complete description. The slot name is the
name of the view you are declaring. The slot value, at run time, will hold a
reference to the declared view.
The base view of your application is always declared in the system root view. Note
that the application base view is declared in a slot named with its application symbol,
specified in the Application Symbol field of the Project Settings slip in NTK.
Why would you want to declare a view? When a view is declared in another view,
it can be accessed symbolically from that other view. The NewtonScript inheritance
rules already allow access from a view to its parent view, but there is no direct
access from a parent view to its child views, or between child views of a common
parent. Declaring a view provides this access.
For example, if you have two child views of a common parent, and they need to
send messages to each other, you need to declare each of them in the common
parent view. Or, if a parent view needs to send messages to one of its child views,
the child view must be declared in the parent view.
One key situation requiring a declared view is when you want to send the Open
message to show a nonvisible view. The Open message can only be sent to a
declared view.
Declaring a view has a small amount of system overhead associated with it. This is
why the system doesn’t just automatically declare every view you create. You
should only declare views that you need to access from other views.

[p. 3-28]
For a more detailed technical description of the inner workings of declaring a view,
see Appendix A, “The Inside Story on Declare.”
Creating a View 3
A view is created in two stages. First, a view memory object (a frame) is created in
RAM. This view memory object contains a reference to its template, along with
other transient run-time information. In the following discussion, the phrase,
“creating the view” is used to describe just this part of the process. Second, the
graphic representation of the view is created and shown on the screen. In the
following discussion, the phrase, “showing the view” is used to describe just this
part of the process.
A view is created and shown at different times, depending on whether or not it is a
declared view.
■ If the view is declared in another open (shown) view, it is created when the view
in which it is declared is sent the Open message. For example, a child view
declared in the parent of its parent view is created when that “grandparent” view
is opened. Note, however, that the child view is not necessarily shown at the
same time it is created.
■ If the view is not declared in any view, it is created and also shown when its
immediate parent view is sent the Open message. (Note that if a nondeclared
view’s vVisible flag is not set, that view can never be created.)
Here is the view creation sequence for a typical application installed in the Newton
Extras Drawer and declared in the system root view:
1. When your application is installed on the Newton device, its base view is
automatically created, but not shown.
2. When the user taps on the icon representing your application in the Extras
Drawer, the system sends the ButtonToggleScript message to the
application’s base view.
3. When the application is launched from the Extras Drawer, a view is created (but
not shown yet) for each template declared in the base view. Slots with the names
of these views are created in the base view. These slots contain references to
their corresponding views.
4. The ViewSetupFormScript message is sent to the base view, viewFlags,
viewFormat, viewBounds, viewJustify, and declareSelf slots, and so
on, are read from the view template. The global bounds of the view are adjusted
to reflect the effects of the viewJustifyflags, but the viewBounds values
are not changed, and the ViewSetupChildrenScript message is sent to
the base view.

[p. 3-29]
5. The viewChildren and stepChildren slots are read and the child views
are instantiated using this same process. As part of the process, the following
messages are sent to each child view, in this order: ViewSetupFormScript,
ViewSetupChildrenScript, and ViewSetupDoneScript.
6. The ViewSetupDoneScript message is sent to the view.
7. The view is displayed if its vVisible viewFlags bit is set.
8. The ViewShowScript message is sent to the view and then the
ViewDrawScript message is sent to the view. (Note that the
ViewShowScript message is not sent to any child views, however.)
9. Each of the child views is drawn, in hierarchical order, and the
ViewDrawScript message is sent to each of these views, immediately
after it is drawn.
As you can see from step 5, when a view is opened, all child views in the hierarchy
under it are also shown (as long as they are flagged as visible). A nonvisible child
view can be subsequently shown by sending it the Open message—as long as it
has been declared.
Closing a View 3
When you send a view the Close message, the graphic representation of the view
(and of all of its child views) is destroyed, but the view memory object is not
necessarily destroyed. There are two possibilities:
■ If the view was declared, and the view in which it was declared is still open, the
frame is preserved. You can send the view another Open or Toggle message to
reopen it at a later time.
A view memory object is finally destroyed when the view in which it was
declared is closed. That is, when a view is closed, all views declared in it are
made available for garbage collection.
■ If the view being closed was not declared, both its graphic representation and its
view memory object are made available for garbage collection when it is closed.
When a view is closed, the following steps occur:
1. If the view is closing because it was directly sent the Close or Toggle
message, the system sends it the ViewHideScript message. (If the view
is closing because it is a child of a view being closed directly, the
ViewHideScript message is not sent to it.)
2. The graphic representation of the view is removed from the screen.
3. The view is sent the ViewQuitScript message.
The view itself may or may not be marked for garbage collection, depending on
whether or not it was declared.

[p. 3-30]
View Compatibility 3
The following new functionality has been added for the 2.0 release of Newton
System Software. See the Newton Programmer’s Reference for complete
descriptions on each new function and method.
New Drag and Drop API 3
A drag and drop API has been added. This API now lets users drag a view, or part
of a view, and drop it into another view. See “Dragging and Dropping with Views”
(page 3-40) for details.
New Functions and Methods 3
The following functions and methods have been added.
■ AsyncConfirm creates and displays a slip that the user must dismiss before
continuing.
■ ButtonToggleScript lets the application perform special handling when its
icon is tapped in the Extras Drawer.
■ DirtyBox marks a portion of a view (or views) as needing redrawing.
■ GetDrawBox returns the bounds of the area on the screen that needs redrawing.
■ GlobalOuterBox returns the rectangle, in global coordinates, of the specified
view, including any frame that is drawn around the view.
■ ModalConfirm creates and displays a slip.
■ MoveBehind moves a view behind another view, redrawing the screen as
appropriate.
■ StdButtonWidth returns the size that a button needs to be in order to fit some
specified text.
New Messages 3
The following messages have been added.
■ ReorientToScreen is sent to each child of the root view when the screen
orientation is changed.
■ ViewPostQuitScript is sent to a view following the ViewQuitScript
message and after all of the view’s child views have been destroyed.

[p. 3-31]
New Alignment Flags 3
The viewJustify slot contains new constants that allow you to specify that a
view is sized proportionally to its sibling or parent view, both horizontally and/or
vertically.
A change to the way existing viewJustify constants work is that when you are
using sibling-relative alignment, the first sibling uses the parent alignment settings
(since it has no sibling to which to justify itself).
Changes to Existing Functions and Methods 3
The following changes have been made to existing functions and methods for 2.0.
■ RemoveStepView. This function now removes the view template from the
stepChildren array of the parent view. You do not need to remove the
template yourself.
■ SetValue. You can now use this global function to change the recognition
behavior of a view at run time by setting new recognition flags in the
viewFlags slot. The new recognition behavior takes effect immediately
following the SetValue call.
■ GlobalBox. This method now works properly when called from the
ViewSetupFormScript method of a view. If called from the
ViewSetupFormScript method, GlobalBox gets the viewBounds and
ViewJustify slots from the view, calculates the effects of the sibling and
parent alignment on the view bounds, and then returns the resulting bounds
frame in global coordinates.
■ LocalBox. This method now works properly when called from
the ViewSetupFormScript method of a view. If called from the
ViewSetupFormScript method, LocalBox gets the viewBounds and
ViewJustify slots from the view, calculates the effects of the sibling and
parent alignment on the view bounds, and then returns the resulting bounds
frame in local coordinates.
■ ViewQuitScript. When this message is sent to a view, it propagates down to
child views of that view. In system software version 1.0, the order in which child
views received this message and were closed was undefined.
In system software version 2.0, the order in which this message is sent to
child views is top-down. Also, each view has the option of having
ViewPostQuitScript called in child-first order. The return value of
the ViewQuitScript method determines whether or not the
ViewPostQuitScript message is sent.

[p. 3-32]
New Warning Messages 3
Warning messages are now printed to the inspector when a NewtonScript
application calls a view method in situations where the requested operation is
unwise, unnecessary, ambiguous, invalid, or just a bad idea.
Obsolete Functions and Methods 3
The following functions and methods are obsolete with version 2.0 of the Newton
System Software:
■ Confirm, which created and displayed an OK/Cancel slip. Use
AsyncConfirm instead.
■ DeferredConfirmedCall and DeferredConfirmedSend have both been
replaced by AsyncConfirm.
Using Views 3
This section describes how to use the view functions and methods to perform
specific tasks. See “Summary of Views” (page 3-47) for descriptions of the
functions and methods discussed in this section.
Getting References to Views 3
Frequently, when performing view operations, you need access to the child or
parent views of a view, or to the root view in the system. You need to use the
ChildViewFrames and Parent methods as well as the GetRoot and GetView
functions to return references to these “related” views.
To test whether an application is open or not, for example, you can use the
GetRoot function and the application’s signature, together with the global
function kViewIsOpenFunc:
call kViewIsOpenFunc with (GetRoot().appsignature)
The ChildViewFrames method is an important method you must use if you need
access to the child views of a view. It returns the views in the same order in which
they appear in the view hierarchy, from back to front. The most recently opened
views (which appear on top of the hierarchy) will appear later in the list. Views
with the vFloating flag (which always appear above nonfloating views) will be
at the end of the array.

[p. 3-33]
Displaying, Hiding, and Redrawing Views 3
To display a view (and its visible child views), send it one of the following
view messages:
■ Open—to open the view
■ Toggle—to open or close the view
■ Show—to show the view if it had previously been opened, then hidden
■ To hide a view (and its child views), send it one of the following view messages:
■ Close—to hide and possibly delete it from memory
■ Toggle—to close or open the view
■ Hide—to hide it temporarily
You can cause a view (and its child views) to be redrawn by using one of the
following view messages or global functions:
■ Dirty—flags the view as “dirty” so it is redrawn during the next system
idle loop
■ RefreshViews—redraws all dirty views immediately
■ SetValue—sets the value of a slot and possibly dirties the view
■ SyncView—redraws the view if its bounds have changed
Dynamically Adding Views 3
Creating a view dynamically (that is, at run time) is a complex issue that has
multiple solutions. Depending on what you really need to do, you can use one of
the following solutions:
■ Don’t create the view dynamically because it’s easier to accomplish what you
want by creating an invisible view and opening it later.
■ Create the view by adding a new template to its parent view’s stepChildren
array in the ViewSetupChildrenScript method.
■ Create the template and the view at run time by using the AddStepView
function.
■ Create the template and the view at run time by using the BuildContext
function.
■ If you want a pop-up list view, called a picker, use the PopupMenu function to
create and manage the view.
These techniques are discussed in the following sections. The first four techniques
are listed in order from easiest to most complex (and error prone). You should use
the easiest solution that accomplishes what you want. The last technique, for
creating a picker view, should be used if you want that kind of view.

[p. 3-34]
Showing a Hidden View 3
In many cases, you might think that you need to create a view dynamically. However,
if the template can be defined at compile time, it’s easier to do that and flag the
view as not visible. At the appropriate time, send it the Open message to show it.
The typical example of this is a slip, which you can usually define at compile time.
Using the Newton Toolkit (NTK), simply do not check the vVisible flag in the
viewFlags slot of the view template. This will keep the view hidden when the
application is opened.
Also, it is important to declare this view in your application base view. For
information on declaring a view, see the section “View Instantiation” (page 3-26).
When you need to display the view, send it the Open message using the name
under which you have declared it (for example, myView:Open()).
This solution even works in cases where some template slots cannot be set until run
time. You can dynamically set slot values during view instantiation in any of the
following view methods: ViewSetupFormScript,
ViewSetupChildrenScript, and ViewSetupDoneScript. You can also set
values in a declared view before sending it the Open message.
Adding to the stepChildren Array 3
If it is not possible to define the template for a view at compile time, the next best
solution is to create the template (either at compile time or run time) and add it to
the stepChildren array of the parent view using the
ViewSetupChildrenScript method. This way, the view system takes care of
creating the view at the appropriate time (when the child views are shown).
For example, if you want to dynamically create a child view, you first define the
view template as a frame. Then, in the ViewSetupChildrenScript method of
its parent view, you add this frame to the stepChildren array of the parent view.
To ensure that the stepChildren array is in RAM, use this code:
if not HasSlot(self, 'stepChildren) then
self.stepChildren := Clone(self.stepChildren);
AddArraySlot(self.stepChildren, myDynamicTemplate);
The if statement checks whether the stepChildren slot already exists in the
current view (in RAM). If it does not, it is copied out of the template (in ROM)
into RAM. Then the new template is appended to the array.
All of this takes place in the ViewSetupChildrenScript method of the parent
view, which is before the stepChildren array is read and the child views are
created.

[p. 3-35]
If at some point after the child views have been created you want to modify the
contents of the stepChildren array and build new child views from it, you can
use the RedoChildren view method. First, make any changes you desire to the
stepChildren array, then send your view the RedoChildren message. All of
the view’s current children will be closed and removed. A new set of child views
will then be recreated from the stepChildren array.
Also, note that reordering the stepChildren array and then calling
RedoChildren or MoveBehind is the way to reorder the child views of a
view dynamically.
For details on an easy way to create a template dynamically, see “Creating
Templates” (page 3-36).
Using the AddStepView Function 3
If you need to create a template and add a view yourself at run time, use the
function AddStepView. This function takes two parameters: the parent view to
which you want to add a view, and the template for the view you want to create.
The function returns a reference to the view it creates. Be sure to save this return
value so you can access the view later.
The AddStepView function also adds the template to the parent’s
stepChildren array. This means that the stepChildren array needs to be
modifiable, or AddStepView will fail. See the code in the previous section for an
example of how to ensure that the stepChildren array is modifiable.
The AddStepView function doesn’t force a redraw when the view is created, so
you must take one of the following actions yourself:
■ Send the new view a Dirty message.
■ Send the new view’s parent view a Dirty message. This is useful if you’re
using AddStepView to create several views and you want to show them all at
the same time.
■ If you created the view template with the vVisible bit cleared, the new view
will remain hidden and you must send it the Show message to make it visible.
This technique is useful if you want the view to appear with an animation effect
(specified in the viewEffect slot in the template).
Do not use the AddStepView function in a ViewSetupFormScript method or
a ViewSetupChildrenScript method—it won’t work because that’s too early
in the view creation process of the parent for child views to be created. If you are
tempted to do this, you should instead use the second method of dynamic view
creation, in which you add your template to the stepChildren array and let the
view system create the view for you.

[p. 3-36]
To remove a view created by AddStepView, use the RemoveStepView function.
This function takes two parameters: the parent view from which you want to
remove the child view, and the view (not its template) that you want to remove.
For details on an easy way to create a template dynamically, see “Creating
Templates” (page 3-36).
Using the BuildContext Function 3
Another function that is occasionally useful is BuildContext. It takes one
parameter, a template. It makes a view from the template and returns it. The view’s
parent is the root view. The template is not added to any viewChildren or
stepChildren array. Basically, you get a free-agent view.
Normally, you won’t need to use BuildContext. It’s useful when you need to
create a view from code that isn’t part of an application (that is, there’s no base
view to use as a parent). For instance, if your InstallScript or
RemoveScript needs to prompt the user with a slip, you use BuildContext to
create the slip.
BuildContext is also useful for creating a view, such as a slip, that is larger than
your application base view.
For details on an easy way to create a template dynamically, see the next section,
“Creating Templates”
Creating Templates 3
The three immediately preceding techniques require you to create templates. You
can do this using NewtonScript to define a frame, but then you have to remember
which slots to include and what kinds of values they can have. It’s easy to make
a mistake.
A simple way of creating a template is to make a user proto in NTK and then use it
as a template. That allows you to take advantage of the slot editors in NTK.
If there are slots whose values you can’t compute ahead of time, it doesn’t matter.
Leave them out of the user proto, and then at run time, create a frame with those
slots set properly and include a _proto slot pointing to the user proto. A typical
example might be needing to compute the bounds of a view at run time. If you
defined all the static slots in a user proto in the file called dynoTemplate, you
could create the template you need using code like this:
template := {viewBounds: RelBounds(x, y, width, height),
_proto: GetLayout("DynoTemplate"),
}
This really shows off the advantage of a prototype-based object system. You create
a small object “on the fly” and the system uses inheritance to get the rest of the

[p. 3-37]
needed values. Your template is only a two-slot object in RAM. The user proto
resides in the package with the rest of your application. The conventional, RAMwasting alternative would have been:
template := Clone(PT_dynoTemplate);
template.viewBounds := RelBounds(x, y, width, height);
Note that for creating views arranged in a table, there is a function called
LayoutTable that calculates all the bounds. It returns an array of templates.
Making a Picker View 3
To create a transient pop-up list view, or picker, you can use the function
PopupMenu. This kind of view pops up on the screen and is a list from which the
user can make a choice by tapping it. As soon as the user chooses an item, the
picker view is closed.
You can also create a picker view by defining a template using the protoPicker
view proto. See “Pickers, Pop-up Views, and Overviews” (page 6-1) for
information on protoPicker and PopupMenu.
Changing the Values in viewFormat 3
You can change the values in the viewFormat slot of a view without closing and
reopening a view. Use the SetValue function to update the view with new
settings. For example:
SetValue(myView, ‘viewFormat, 337)
// 337 = vfFillWhite + vfFrameBlack+vfPen(1)
SetValue, among other things, calls Dirty if necessary, so you don’t need to
call it to do a task that the view system already knows about, such as changing
viewBounds or text slots in a view.
Determining Which View Item Is Selected 3
To determine which view item is selected in a view call GetHiliteOffsets.
You must call this function in combination with the HiliteOwner function.
When you call GetHiliteOffsets, it returns an array of arrays. Each item in
the outer array represents selected subviews, as in the following example:
x:= gethiliteoffsets()
#440CA69 [[{#4414991}, 0, 2],
 [{#4417B01}, 0, 5],
 [{#4418029}, 1, 3]}

[p. 3-38]
Each of the three return values contains three elements:
■ Element 0: the subview that is highlighted. This subview is usually
a clParagraphView, but you need to check to make sure. A
clPolygonView is not returned here even if HiliteOwner returns a
clEditView when a clPolygonView child is highlighted.
■ Element 1: the start position of the text found in the text slot of a
clParagraphView.
■ Element 2: the end position of the text found in the text slot of a
clParagraphView.
To verify that your view is a clParagraphView, check the viewClass slot of
the view. The value returned (dynamically) sometimes has a high bit set so you
need to take it into consideration using a mask constant, vcClassMask:
theviews.viewClass=clParagraphView OR
theView.viewClass - vcClassMask=clParagraphView
BAnd(thViews.viewClass, BNot(vcClassMask))=clParagraphView
If a graphic is highlighted and HiliteOwner returns a clEditView, check its
view children for non-nil values of the 'hilites slot (the 'hilites slot is for
use in any view but its contents are private).
Complex View Effects 3
If you have an application that uses ViewQuitScript in numerous places, your
view may close immediately, but to the user the Newton may appear to be hung
during the long calculations. A way to avoid this is to have the view appear open
until the close completes.
You can accomplish this effect in one of two ways. First, put your code in
ViewHideScript instead of ViewCloseScript. Second, remove the view’s
ViewEffect and manually force the effect at the end of ViewQuitScript
using the Effect method.
Making Modal Views 3
A modal view is one that primarily restricts the user to interacting with that view.
All taps outside the modal view are ignored while the modal view is open.
In the interest of good user interface design, you should avoid using modal views
unless they are absolutely necessary. However, there are occasions when you may
need one.

[p. 3-39]
Typically, modal views are used for slips. For example, if the user was going to
delete some data in your application, you might want to display a slip asking them
to confirm or cancel the operation. The slip would prevent them from going to
another operation until they provide an answer.
Use AsyncConfirm to create and display a slip that the user must dismiss before
continuing. The slip is created at a deferred time, so the call to AsyncConfirm
returns immediately, allowing the currently executing NewtonScript code to finish.
You can also use ModalConfirm but this method causes a separate OS task to be
created and doesn’t return until after the slip is closed. It is less efficient and takes
more system overhead.
Once you’ve created a modal view, you can use the FilterDialog or
ModalDialog to open it. Using FilterDialog is the preferred method as it
returns immediately. As with ModalConfirm, ModalDialog causes a separate
OS task to be created.
Finding the Bounds of Views 3
The following functions and view methods calculate and return a viewBounds
frame.
Run-time functions:
■ RelBounds— calculates the right and bottom values of a view and returns a
bounds frame.
■ SetBounds—returns a frame when the left, top, right, and bottom coordinates
are given.
■ GlobalBox—returns the rectangle, in coordinates, of a specified view.
■ GlobalOuterBox—returns the rectangle, in coordinates, of a specified view
including any frame that is drawn around a view.
■ LocalBox—returns a frame containing the view bounds relative to the view itself.
■ MoveBehind— moves a view behind another view.
■ DirtyBox— marks a portion of a view as needing redrawing.
■ GetDrawBox— returns the bounds of an area on the screen that needs redrawing.
Compile-time functions:
■ ButtonBounds—returns a frame when supplied with the width of a button to
be placed in the status bar.
■ PictBounds— finds the width and height of a picture and returns the proper
bounds frame.

[p. 3-40]
Animating Views 3
There are four view methods that perform special animation effects on views. They
are summarized here:
■ Effect—performs any animation that can be specified in the viewEffect slot.
■ SlideEffect—slides a whole view or its contents up or down.
■ RevealEffect—slides part of a view up or down.
■ Delete—crumples a view and tosses it into a trash can.
Note that these animation methods only move bits around on the screen. They do
not change the actual bounds of a view, or do anything to a view that would change
its contents. When you use any of these methods, you are responsible for supplying
another method that actually changes the view bounds or contents. Your method is
called just before the animation occurs.
Dragging a View 3
Dragging a view means allowing the user to move the view by tapping on it,
holding the pen down, and dragging it to a new location on the screen. To drag a
view, send the view a Drag message.
Dragging and Dropping with Views 3
Dragging and dropping a view means allowing a user to drag an item and drop it
into another view.
To enable dragging and dropping capability, you must first create a frame that
contains slots that specify how the drop will behave. For example, you specify the
types of objects that can be dropped into a view, if any. Examples include 'text
or 'picture. See the dragInfo parameter to the DragAndDrop method
(page 2-46) in the Newton Programmer’s Reference for a complete description
of the slots.
You must set up code to handle a drag and drop in one of two ways: either add
code to create a frame and code to call DragAndDrop’s view method in each
source and destination view that accepts a drag and drop message, or you can
create a proto and use it as a template for each view.
Each view must also have the following methods. The system calls these methods
in the order listed.
■ ViewGetDropTypesScript— is sent to the destination view. It is called
repeatedly while the pen is down. ViewGetDropTypesScript is passed the
current location as the dragged item is moved from its source location to its
destination location. An array of object types is also returned. In this method,
you must return an array of object types that can be accepted by that location.

[p. 3-41]
■ GetDropDataScript— is sent to the source view when the destination view
is found.
■ ViewDropScript— is sent to the destination view. You must add the object to
the destination view.
■ ViewDropMoveScript— is sent to the source view. It is used when dragging
an object within the same view. ViewDropRemoveScript and
ViewDropScript are not called in this case.
■ ViewDropRemoveScript — is sent to the source view. It is used when
dragging an object from one view to another. You must delete the original from
the source view when the drag completes.
Additional optional methods can also be added. If you do not include these, the
default behavior occurs.
■ ViewDrawDragDataScript — is sent to the source view. It draws the image
that will be dragged. If you don’t specify an image, the area inside the rectangle
specified by the DragAndDrop bounds parameter is used.
■ ViewDrawDragBackgroundScript— is sent to the source view. It draws
the image that will appear behind the dragged image.
■ ViewFindTargetScript— is sent to the destination view. It lets the
destination view change the drop point to a different view.
■ ViewDragFeedbackScript— is sent to the destination view. It provides
visual feedback while items are dragged.
■ ViewDropDoneScript— is sent to the destination view to tell it that the
object has been dropped.
Scrolling View Contents 3
There are different methods of scrolling a view, supported by view methods you
call to do the work. Both methods described here operate on the child views of the
view to which you send a scroll message.
One method is used to scroll all the children of a view any incremental amount in
any direction, within the parent view. Use the SetOrigin method to perform this
kind of scrolling. This method changes the view origin by setting the values of the
viewOriginX and viewOriginY slots in the view.
Another kind of scrolling is used for a situation in which there is a parent view
containing a number of child views positioned vertically, one below the other. The
SyncScroll method provides the ability to scroll the child views up or down the
height of one of the views. This is the kind of scrolling you see on the built-in
Notepad application.

[p. 3-42]
In the latter kind of scrolling, the child views are moved within the parent view by
changing their view bounds. Newly visible views will be opened for the first time,
and views which have scrolled completely out-of-view will be closed. The
viewOriginX and viewOriginY slots are not used.
For information about techniques you can use to optimize scrolling so that it
happens as fast as possible, see “Scrolling” (page 3-46), and “Optimizing View
Performance” (page 3-44).
Redirecting Scrolling Messages 3
You can redirect scrolling messages from the base view to another view. Scrolling
and overview messages are sent to the frontmost view; this is the same view that is
returned if you call GetView('viewFrontMost).
The viewFrontMost view is found by looking recursively at views that have
both the vVisible and vApplication bits set in their viewFlags. This
means that you can set the vApplication bit in a descendant of your base view,
and as long as vApplication is set in all of the views in the parent chain for that
view, the scrolling messages will go directly to that view. The vApplication bit
is not just for base views, despite what the name might suggest.
If your situation is more complex, where the view that needs to be scrolled cannot
have vApplication set or is not a descendant of your base view, you can have the
base view’s scrolling scripts call the appropriate scripts in the view you wish scrolled.
Working With View Highlighting 3
A highlighted view is identified visually by being inverted. That is, black and white
are reversed.
To highlight or unhighlight a view, send the view the Hilite message.
To highlight or unhighlight a single view from a group, send the view the
HiliteUnique message. (The group is defined as all of the child views of one
parent view.)
To highlight a view when the current pen position is within it, send the view the
TrackHilite message. The view is unhighlighted when the pen moves outside
the view bounds. If the view is a button, you can send the view the TrackButton
message to accomplish the same task.
To get the view containing highlighted data, you can call the global function
HiliteOwner; to get the highlighted text use GetHiliteOffsets.
To highlight some or all of the text in a paragraph, you can use the SetHilite
method.

[p. 3-43]
To determine if a given view is highlighted, check the vSelected bit in the
viewFlags. vSelected should not be set by your application, but you can test it
to see if a view is currently selected (that is, highlighted.) If
BAND(viewflags,vSelected) <> 0 is non-nil, the view is selected.
Creating View Dependencies 3
You can make one view dependent upon another by using the global function
TieViews. The dependent view is notified whenever the view it is dependent
on changes.
This dependency relationship is set up outside the normal inheritance hierarchy.
That is, the views don’t have to be related to each other in any particular way in the
hierarchy. The views must be able to access each other, and so need references to
each other. Declaring them to a common parent view is one way to accomplish this.
View Synchronization 3
View synchronization refers to the process of synchronizing the graphic representation of the view with its internal data description. You need to do this when you
add, delete, or modify the children of a view, in order to update the screen.
Typically you would add or remove elements from the stepChildren array of a
parent view, and then call one of the view synchronization functions to cause the
child views to be redrawn, created, or closed, as appropriate. Remember that if you
need to modify the stepChildren array of a view, the array must be copied into
RAM; you can’t modify the array in the view template, since that is usually stored
in ROM or in a package. To ensure that the stepChildren array is in RAM, use
this code:
if not HasSlot(self, 'stepChildren) then
self.stepChildren := Clone(self.stepChildren);
To redraw all the child views of a view, you can send two different messages to a
view: RedoChildren or SyncChildren. These work similarly, except that
RedoChildren closes and reopens all child views, while SyncChildren only
closes obsolete child views and opens new child views.
Laying Out Multiple Child Views 3
Two different methods are provided to help lay out a view that is a table or consists
of some other group of child views.
To lay out a view containing a table in which each cell is a child view, send the
view the message LayoutTable.

[p. 3-44]
To lay out a view containing a vertical column of child views, send the view the
message LayoutColumn.
Optimizing View Performance 3
Drawing, updating, scrolling, and performing other view operations can account
for a significant amount of time used during the execution of your application.
Here are some techniques that can help speed up the view performance of your
application.
Using Drawing Functions 3
Use the drawing functions to draw lines, rectangles, polygons, and even text in a
single view, rather than creating these objects as several separate specialized views.
This technique increases drawing performance and reduces the system overhead
used for each view you create. The drawing functions are described in “Drawing
and Graphics” (page 13-1)
View Fill 3
Many views need no fill color, so you may be inclined to set the fill color to “none”
when you create such a view. However, it’s best to fill the view with white, if it
may be individually dirtied and you don’t need a transparent view. This increases
the performance of your application because when the system is redrawing the
screen, it doesn’t have to update views behind those filled with a solid color such as
white. However, don’t fill all views with white, since there is some small overhead
associated with fills; use this technique only if the view is one that is usually dirtied.
Redrawing Views 3
A view is flagged as dirty (needing redrawing) if you send it the Dirty message,
or as a result of some other operation, such as calling the SetValue function for a
view. All dirty views are redrawn the next time the system event loop executes.
Often this redrawing speed is sufficient since the system event loop usually
executes several times a second (unless a lengthy or slow method is executing).
However, sometimes you want to be able to redraw a view immediately. The fastest
way to update a single view immediately is to send it the Dirty message and then
call the global function RefreshViews. In most cases, only the view you dirtied
will be redrawn.
If you call RefreshViews and there are multiple dirty views, performance can be
significantly slower, depending on where the dirty views are on the screen and how
many other views are between them. In this case, what is redrawn is the rectangle
that is the union of all the dirty views (which might include many other nondirty

[p. 3-45]
views). Also, if there are multiple dirty views that are in different view hierarchies,
their closest common ancestor view is redrawn, potentially causing many other
views to be redrawn needlessly.
If you want to dirty and redraw more than one view at a time, it may be faster to
send the Dirty message to the first view, then call RefreshViews, send the
Dirty message to the second view, then call RefreshViews, and so on, rather
than just calling RefreshViews once after all views are dirtied. The performance
is highly dependent on the number of views visible on the screen, the location of
the dirty views, and their positions in the view hierarchy, so it’s best to experiment
to find the solution that gives you the best performance.
Memory Usage 3
Each view that you create has a certain amount of system overhead associated with
it. This overhead exists in the form of frame objects allocated in a reserved area of
system memory called the NewtonScript heap. The amount of space that a frame
occupies is entirely dependent on the complexity and content of the view to which
it corresponds. As more and more views are created, more of the NewtonScript
heap is used, and overall system performance may begin to suffer as a result.
This is not usually an issue with relatively simple applications. However, complex
applications that have dozens of views open simultaneously may cause the system
to slow down. If your application fits this description, try to combine and eliminate
views wherever possible. Try to design your application so that it has as few views
as possible open at once. This can increase system performance.
You should also be aware of some important information regarding hidden and
closed views and the use of memory. This information applies to any view that is
hidden, it has been sent the Hide message, or to any declared view that is closed
but where the view it is declared in is still open. In these cases, the view memory
object for the view still exists, even though the view is not visible on the screen. If
the hidden or closed view contains large data objects, these objects continue to
occupy space in the NewtonScript heap.
You can reduce memory usage in the NewtonScript heap by setting to nil those
slots that contain large objects and that you don’t need when the view is hidden or
closed. You can do this in the ViewHideScript or ViewQuitScript methods,
and then reload these slots with data when the view is shown or opened again,
using the ViewShowScript or ViewSetupFormScript methods. Again, the
performance impact of these techniques is highly application-dependent and you
should experiment to see what works best.
Note that this information applies to the base view of your application, since it is
automatically declared in the system root view. As long as it is installed in the
Newton, slots that you set in the base view of your application will continue to
exist, even after the application is closed. If you store large data objects in the base

[p. 3-46]
view of your application, you should set to nil those slots that aren’t needed when
the application is closed, since they are wasting space in the NewtonScript heap. It
is especially important to set to nil slots that reference soups and cursors, if they
are not needed, since they use relatively much space.
If your application is gathering data from the user that needs to be stored, store the
data in a soup, rather than in slots in one of the application views. Data stored in
soups is protected, while slots in views are transient and will be lost during a
system restart.
For information on declaring views, see “View Instantiation” (page 3-26). For
information on storing data in soups, see Chapter 11, “Data Storage and Retrieval.”
Scrolling 3
Scrolling the contents of a view can sometimes seem slow. Here are some techniques
you can use to improve the speed:
■ Scroll multiple lines at a time, rather than just a single line at a time, when the
user taps a scroll arrow.
■ In general, reduce the number of child views that need to be redrawn, if
possible. For example, make a list that is implemented as several paragraphs
(separate views) into a single paragraph.
■ Set the view fill to white. For more information, see “View Fill” (page 3-44).

[p. 3-47]
Summary of Views 3
Constants 3
Class Constants
viewFlags Constants
Constant Value
clView 74
clPictureView 76
clEditView 77
clKeyboardView 79
clMonthView 80
clParagraphView 81
clPolygonView 82
clRemoteView 88
clPickView 91
clGaugeView 92
clOutline 105
Constant Value
vNoFlags 0
vVisible 1
vReadOnly 2
vApplication 4
vCalculateBounds 8
vClipping 32
vFloating 64
vWriteProtected 128
vClickable 512
vNoScripts 134217728

[p. 3-48]
viewFormat Constants
Constant Value
vfNone 0
vfFillWhite 1
vfFillLtGray 2
vfFillGray 3
vfFillDkGray 4
vfFillBlack 5
vfFillCustom 14
vfFrameWhite 16
vfFrameLtGray 32
vfFrameGray 48
vfFrameDkGray 64
vfFrameBlack 80
vfFrameDragger 208
vfFrameCustom 224
vfFrameMatte 240
vfPen(pixels) pixels
256
vfLinesWhite 4096
vfLinesLtGray 8192
vfLinesGray 12288
vfLinesDkGray 16384
vfLinesBlack 20480
vfInset(pixels) pixels
65536
vfLinesCustom 57344
vfShadow(pixels) pixels
262144
vfRound(pixels) pixels
16777216

[p. 3-49]
viewTransferMode Constants
viewEffect Constants
Constant Value
modeCopy 0
modeOr 1
modeXor 2
modeBic 3
modeNotCopy 4
modeNotOr 5
modeNotXor 6
modeNotBic 7
modeMask 8
Constant Bit Flag Integer Value
fxColumns(x) ((x-1) << fxColumnsShift) x-1
fxRows(x) ((x-1) << fxRowsShift) (x-1)*32
fxHStartPhase (1 << fxHStartPhaseShift) 1024
fxVStartPhase (1 << fxVStartPhaseShift) 2048
fxColAltHPhase (1 << fxColAltHPhaseShift) 4096
fxColAltVPhase (1 << fxColAltVPhaseShift) 8192
fxRowAltHPhase (1 << fxRowAltHPhaseShift) 16384
fxRowAltVPhase (1 << fxRowAltVPhaseShift) 32768
fxMoveH (1 << fxMoveHShift) 65536
fxRight fxMoveH 65536
fxLeft fxHStartPhase+fxMoveH 66560
fxUp fxVStartPhase+fxMoveV 133120
fxDown fxMoveV 131072
fxMoveV (1 << fxMoveVShift) 131072
fxVenetianBlindsEffect
fxRows(8)+fxDown 131296
fxDrawerEffect fxUp 133120
continued

[p. 3-50]
fxCheckerboardEffect
fxColumns(8)+fxRows(8)+fxColAltVPhase+
fxRowAltHPhase+fxDown
155879
fxZoomVerticalEffect
fxColumns(1)+fxRows(2)+fxUp+
fxRowAltVPhase
165920
fxZoomCloseEffect
fxColumns(2)+fxRows(2)+fxUp+fxLeft 199713
fxZoomOpenEffect
fxColumns(2)+fxRows(2)+fxUp+fxLeft+
fxColAltHPhase+fxRowAltVPhase
236577
fxRevealLine (1 << fxRevealLineShift) 262144
fxPopDownEffect
fxDown+fxRevealLine 393216
fxWipe 1 << fxWipeShift) 524288
fxBarnDoorCloseEffect
fxColumns(2)+fxColAltHPhase+
fxRowAltVPhase+fxRight+fxWipe
626689
fxBarnDoorOpenEffect
fxColumns(2)+fxColAltHPhase+
fxRowAltVPhase+fxLeft+fxWipe
627713
fxIrisCloseEffect
fxColumns(2)+fxRows(2)+fxUp+fxLeft+
fxRevealLine+fxWipe
986145
fxIrisOpenEffect
fxColumns(2)+fxRows(2)+fxUp+fxLeft+
fxColAltHPhase+fxRowAltVPhase+
fxRevealLine+fxWipe
1023009
fxFromEdge (1 << fxFromEdgeShift) 1048576
fxSteps(x) ((num-1) << fxStepsShift) (x-1)*
2097152
fxStepTime(x) ((num) << fxStepTimeShift) x*33554432
Constant Bit Flag Integer Value

[p. 3-51]
Functions and Methods 3
Getting References to Views
view:ChildViewFrames()
view:Parent()
GetRoot()
GetView(symbol)
Displaying, Hiding, and Redrawing Views
view:Open()
view:Close()
view:Toggle()
view:Show()
view:Hide()
view:Dirty()
RefreshViews()
SetValue(view, slotSymbol, value)
view:SyncView()
viewToMove:MoveBehind(view)
Dynamically Adding Views
AddStepView(parentView, childTemplate)
RemoveStepView(parentView, childView)
AddView(parentView, childTemplate)
BuildContext(template)
Making Modal Views
AsyncConfirm(confirmMessage, buttonList, fn)
ModalConfirm(confirmMessage, buttonList)
view:ModalDialog()
view:FilterDialog()
Setting the Bounds of Views
RelBounds(left, top, width, height)
SetBounds(left, top, right, bottom)
view:GlobalBox()
view:GlobalOuterBox()
view:LocalBox()
viewToMove:MoveBehind(view)
view:DirtyBox(boundsFrame)
view:GetDrawBox()
ButtonBounds(width)
PictBounds(name, left, top)
Animating Views
view:Effect(effect, offScreen, sound, methodName, methodParameters)
view:SlideEffect(contentOffset, viewOffset, sound, methodName,
 methodParameters)

[p. 3-52]
view:RevealEffect(distance, bounds, sound, methodName,
 methodParameters)
view:Delete(methodName, methodParameters)
Dragging a View
view:Drag(unit, dragBounds)
Dragging and Dropping an Item
view:DragAndDrop(unit, bounds, limitBounds, copy, dragInfo)
Scrolling View Contents
view:SetOrigin(originX, originY)
view:SyncScroll(What, index, upDown)
Working With View Highlighting
view:Hilite(on)
view:HiliteUnique(on)
view:TrackHilite(unit)
view:TrackButton(unit)
HiliteOwner()
GetHiliteOffsets()
view:SetHilite(start, end, unique)
Creating View Dependencies
TieViews(mainView, dependentView, methodName)
Synchronizing Views
view:RedoChildren()
view:SyncChildren()
Laying Out Multiple Child Views
view:LayoutTable(tableDefinition, columnStart, rowStart)
view:LayoutColumn(childViews, index)
Miscellaneous View Operations
view:SetPopup()
GetViewFlags(template)
Visible(view)
ViewIsOpen(view) //platform file function
Application-Defined Methods
ViewSetupFormScript()
ViewSetupChildrenScript()
ViewSetupDoneScript()
ViewQuitScript()
ViewPostQuitScript()
ViewShowScript()
ViewHideScript()
ViewDrawScript()
ViewHiliteScript(on)
ViewScrollDownScript()

[p. 3-53]
ViewScrollUpScript()
ViewOverviewScript()
ViewAddChildScript(child)
ViewChangedScript(slot, view)
ViewDropChildScript(child)
ViewIdleScript()
sourceView:ViewDrawDragDataScript(bounds)
sourceView:ViewDrawDragBackgroundScript(bounds, copy)
destView:ViewGetDropTypesScript(currentPoint)
src: ViewGetDropDataScript(dragType, dragRef)
destView:ViewDragFeedbackScript(dragInfo, currentPoint, show)
sourceView:ViewDropApproveScript(destView)
sourceView:ViewGetDropDataScript(dragType, dragRef)
destView:ViewDropScript(dropType, dropData, dropPt)
sourceView:ViewDropMoveScript(dragRef, offset, lastDragPt, copy)
destView:ViewFindTargetScript(dragInfo)
sourceView:ViewDropRemoveScript(dragRef)
destView:ViewDropDoneScript()

About the NewtApp Framework 4-1
