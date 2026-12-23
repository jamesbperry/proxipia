# Newton OS 2.1 Engineering Documents, Chapter 2: NewtonWorks Draw Application ERS

> Source: Newton OS 2.1 Engineering Documents (Apple, preliminary draft, Oct 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 2-1]
The NewtonWorks Draw application is built into the Apple eMate™ 300 and
runs on any platform providing appropriate hardware (eMate 300 size
screen) and software (Newton OS v. 2.1) support. Its features are similar to
those of MacDraw v. 1.0 or ClarisWorks v. 2.0. Easy document exchange with
desktop draw applications, especially those created in ClarisWorks, is a
primary feature.
Overview 2
This application uses the NewtonScript DrawShape function as its drawing
engine.
The Draw application is loosely integrated with the NewtonWorks word
processor application. The user is able to copy and paste a drawing into a
word processing document, but the word processor’s ability to edit drawings
is limited to the following operations:
■ Drawings can be moved to Quick Sketch and scaled.

[p. 2-2]
■ Drawings can be moved, cut, copied, pasted, and deleted.
■ Text from a text box can change font/size.
The design of the user interface for the Draw application tries to follow the
following (sometimes conflicting) goals:
■ Present an interface that is not dissonant with ClarisWorks.
A typical scenario is that students will use the eMate 300 to make a draw
document, and then upload the document to a Mac (or PC) and use a
desktop drawing program (such as ClarisWorks) if they want to use more
advanced features. So there should be some consistency of user interface
between the eMate 300 and the desktop. (kmc)
■ Provide Newton-like interfaces when appropriate.
Since the eMate 300 is a Newton product, its Draw application should fit
in with other applications on a Newton device. For example, the Draw
application should understand gestures that “make sense” for drawings.
Also, the pen can be a more convenient input device for drawing than a
mouse, and the Draw application should take advantage of that. (kmc)
■ Be usable on any Newton platform having an appropriate screen size.
Because the Apple eMate 300 is a Newton product, any of its applications
should in theory be usable on any other Newton product. In particular,
the Draw application should be usable without a hardware keyboard and
with handwriting recognition enabled.
Feature List 2
The initial release of the NewtonWorks Draw application provides the
features described in this section.
Drawings have fixed width/height/margins and cannot be larger than a
single page.
Creating Graphical Objects 2
The user can create the following graphical objects in the Draw application:
■ lines
■ squares/rectangles

[p. 2-3]
■ rounded rectangles
■ circles/ovals
■ freehand drawing
■ polygons (open and closed)
■ arcs
■ text frames
■ shape recognition
■ Stamps (bitmaps and PICTs)
Modifying Graphical Objects 2
The user can perform the following operations on graphical objects:
■ drag out/move
■ scale (resize)
■ cut/copy/paste/clear/duplicate/select all
■ undo (single level undo/redo)
■ fill color (16 shades of gray) and fill patterns as shown in Figure 3-1. The
current plans are for 8 shades of true gray and 18 gray patterns.
Figure 3-1 Fill/pattern palette
■ pen size (4 widths)
■ pen color (8 shades of gray)

[p. 2-4]
■ drag-and-drop (within app and via the clipboard)
■ selection
■ rotate in 90° increments
■ flip horizontal/vertical
■ group and ungroup
■ constrained drawing (e.g., constrain lines to be horizontal or vertical,
rectangles to be squares, ovals to be circles, arcs to be quadrants of circles,
images to rotate in increments of 45°, etc.)
Arranging Graphical Objects 2
The user can arrange graphical objects in the following ways:
■ front/back/forward/backward, send to front and send to back (kmc)
■ align relative to other objects
■ align left, center, right
■ align top, center, bottom
■ distribute objects evenly within selection (vertically, horizontally)
■ revert to saved state
Setting Text Attributes 2
The user can specify the following characteristics for each text object. Only
one style per text object.
■ font
■ size
■ style (face)
Setting Paragraph Rulers 2
Each text object (paragraph) optionally displays the following graphical
representations of its text layout characteristics:

[p. 2-5]
■ rulers. Support for inches and cm, set in prefs.
■ gridlines
ClipArt Stamps (bitmaps) 2
The Draw toolbar provides an icon that pops up a selection of “clip art”
bitmaps. Subsequently tapping in the draw area creates the selected bitmap.
Additional Features 2
The Draw application also provides the following additional features:
■ import from/export to PICT format with embedded information
necessary to enable a reasonable level of content preservation when
exchanging with ClarisWorks. This import/export functionality may be
provided by the Newton device, or as part of the desktop connectivity
solution.
■ printing (portrait orientation only, single page only)
■ beaming and email (mail as attachment, no visible graphics in mail
preview or I/O Box)
■ API for developers to add tools to the tools palette
Gestures 2
The Draw application recognizes the following customized gestures:
Selection 2
The usual Newton hilite gesture (press and hold down pen on any part of an
object) selects an object. A second way to select an object is to tap on the
object. Tap works in all tool modes except the polygon tool. In the polygon
tool, a tap is always interpreted as specifying a point of the polygon.
Tapping on a selected object deselects that object.

[p. 2-6]
Specifying Vertices of Polygons 2
The user specifies the vertices of a polygon by tapping out the points. After
the first tap, a small square is displayed as feedback for the location of the
first vertex. After the Nth tap, we draw the edge from the previous point to
the current point. To terminate the polygon, the user needs to tap on the first
vertex again (to terminate a closed polygon), or tap on the same point twice
in a row (to terminate an open polygon), or select another tool in the tools
palette, or tap on any button in the status bar. (kmc)
Locking Tools Palette 2
Tapping a drawing tool in the tools palette automatically locks in that tool
(unlike the spring-loaded tools palette in ClarisWorks 4.0) Tapping an
existing object will select it and switch to the "arrow" tool.
User Interface 2
This section provides a preliminary description of the Draw application’s
user interface. This interface is subject to change; for example, note that the
icons for the stamp tool and arc tool are missing from the toolbar depicted in
Figure 3-2.

[p. 2-7]
Figure 3-2 Draw application user interface
Tool Bar 2
The tool bar allows the user to select drawing tools, choose fill patterns and
and specify pen styles.
Arrow Tool 2
For shape selection and scrubbing. Icon definitely subject to change.
Text Tool 2
Tapping the text tool and then tapping in the drawing canvas places a text
insertion caret where the user can type text. Text within a caption is limited
to a single font, size, and face.

[p. 2-8]
The text tool creates a text box containing an insertion caret. Box size is
determined when the user initially taps/drags the stylus.
Line Tool 2
Tapping the line tool and then drawing in the canvas drags out a
rubber-banded line.
Rectangle Tool 2
Tapping the rectangle tool and then drawing in the canvas drags out a
rectangle.
Rounded Rectangle Tool 2
Tapping the rounded rectangle tool and then drawing in the canvas drags
out a rounded rectangle.
Oval Tool 2
Tapping the oval tool and then drawing in the canvas drags out an oval.
Arc Tool 2
Allows user to draw arcs (kmc)
Freehand Tool 2
Tapping the freehand tool and then drawing in the canvas draws an ink
sketch.
Polygon Tool 2
Tapping the polygon tool puts you in a modal state where each tap in the
canvas will layout an edge of a polygon. After tapping at least two points,
tapping on the first point again will create a closed polygon. To create an
open polygon, tap on the last point twice. Tapping on the original point
twice (without tapping any other points) is a no-op, and no polygon is
created.

[p. 2-9]
Once a polygon is completed, it is selected and the tool switches to the
"Arrow" tool for movement/manipulation.
Stamp Tool 2
Tapping the stamp tool brings up a popup of stamps to choose from. Once
selected, you can use it to create as many stamps as you like.
Shapes Tool 2
Using the Newton Shape recognizer, you can draw the shapes you'd like
directly on the screen.
Fill Pattern Palette 2
The tool bar’s fill pattern icon displays a palette from which the user can
choose a fill pattern, as shown in Figure 3-3.

[p. 2-10]
Figure 3-3 Selecting a fill pattern
Pen Pattern Palette 2
The tool bar’s pen pattern icon displays a palette from which the user can
choose a pen pattern, as shown in Figure 3-3.

[p. 2-11]
Figure 3-4 Selecting a pen pattern
Pen Size Palette 2
The tool bar’s pen size icon displays a palette from which the user can
choose a pen size, as shown in Figure 3-3.

[p. 2-12]
Figure 3-5 Selecting a pen size
New Button 2
••• to be supplied •••
Edit Button 2
The Edit button displays a picker that provides the Undo, Cut, Copy, Paste,
Clear, Select All, and Duplicate commands, as shown in Figure 3-6. The
Draw application also provides keyboard equivalents for all of the items in
this picker except the Clear command.

[p. 2-13]
Figure 3-6 The Edit button collapsed and expanded
Undo 2
Undo is an undo/redo command. Unlike the Mac, the Newton OS
implements a global Undo instead of a per-application Undo. As a result, if
the user makes an edit in a draw document, and then makes an edit outside
the Draw application, the change in the draw document cannot be undone.
Picking Undo from the menu, typing command-Z, or pressing the Undo key
on the eMate 300 keyboard will invoke Undo/Redo. (kmc)
Cut, Copy, Paste, Clear, Duplicate 2
Cut, Copy, Paste, Clear, and Duplicate do the usual operation on the selected
object(s). Clear deletes the selected object without putting it on the
clipboard. Duplicate makes a copy , pastes it back into the draw document
slightly offset from the original, and selects the copy without changing the
clipboard. As discussed in the “eMate 300 Word Processor ERS,” Cut and
Copy will put the cut/copied object on the visual clipboard.
If there is no selection, dragging the pen over the command does not
highlight the command (per the Newton UI Guidelines).
Select All 2
Select All selects all graphical objects in the active draw document.

[p. 2-14]
Arrange Button 2
This section describes each of the items in the Arrange picker, which
provides items for manipulating the order, alignment, orientation, and
grouping of graphical objects. This picker is displayed by the Arrange
button, as shown in Figure 3-7.
Figure 3-7 The Arrange button
Move Forward, Move Backward 2
Move Forward and Move Backward move the selected graphical object(s)
one layer forward or backward, respectively, in the stacking order.
Move to Front, Move to Back 2
Move to Front and Move to Back move the selected object(s) to the top or
bottom, respectively, in the stacking order.

[p. 2-15]
Align Objects 2
This item displays the slip shown in Figure 3-8. The user can select options in
this slip to align the selected objects in relation to each other. Following the
usual Newton convention that changes in a slip should take effect
immediately, selecting a choice from each of the pickers in this slip changes
the alignment of the selected objects immediately. Each time the slip is
opened, the initial value of each picker is “Don’t Align.”
Figure 3-8 The Align Objects slip
Rotate Right/Left 2
Rotates each selected object in 90° increments clockwise around each object's
center.

[p. 2-16]
Flip Horizontally, Flip Vertically 2
Flip Horizontally flips each selected object over, along a vertical axis through
the center of each object. Flip Vertically flips each selected object over, along
a horizontal axis through the center of each object.
Group, Ungroup 2
Group makes the selected objects into a single selectable object. Ungroup
turns a group back into individually selectable objects.
Font Button 2
••• to be supplied •••
Tools Button 2
••• to be supplied •••
Hide Grid/Show Grid 2
Hides or shows the graphics grid. The menu command toggles between the
two choices.
Hide Tools/Show Tools 2
Hides or shows the tool bar (which includes the fill and pen buttons). The
menu command toggles between the two choices.
Show Rulers/Hide Rulers 2
Hides or shows the graphics rulers. The menu command toggles between
the two choices.
Info Button 2
••• to be supplied •••

[p. 2-17]
About 2
••• to be supplied •••
Help 2
••• to be supplied •••
Prefs 2
••• to be supplied •••
Developer API 2
This section describes the NewtonScript interface to the Draw application,
including how to register your own tool bar items.
Adding and Removing Custom Drawing Tools 2
The developer API allows adding addtional tools to the tool bar at the top of
the screen. Adding a tool allows the user to create new types of draw objects.
The New button is added by calling a method of the viewDef to register the
new button:
viewDef:RegTool(appSym, drawToolTemplate)
The best way to do this in an install script would be:
local viewDef := GetViewDefs('drawPaper).default;
local sym := EnsureInternal('|mySymbol:myCompany|);
if viewDef then
viewDef:RegTool(sym, drawToolTemplate)
This is normally done in the InstallScript function of an auto part. The
drawToolTemplate must be a template that uses the protoDrawTool prototype.
The RemoveScript function of the package should call:

[p. 2-18]
viewDef:UnRegTool(sym)
The draw object created must be an array of shapes which has a class that
must match the 'class slot of this tool. This array should have a style frame at
the front to make sure you get the drawing environment you want. The last
two objects in the array should be an "invisible" style and a rect. The rect
should be the size of the shape you are returning and the style should be:
{penSize: 0, fillPattern: vfNone, selection: nil }
This makes hiliting and hit testing work. This rect at the end of your shapes
array will allow the user to hit the "corners" of your shape array for resizing
(even if you don't have any real shapes in that corner)
Drawing Tool Template 2
Your custom drawing tool is defined by a template that has the following
slots:
class Required. Symbol which uniquely identifies the tool
and the objects created by this tool.
icon Required. Bitmap that represents this tool in the toolbar.
Note that the tool border is drawn for you—this bitmap
supplys only the interior bits.
makeObject Required. Function object executed when the user drags
or taps with this tool in the canvas. This function creates
a graphical object having the bounds passed in its
arguments. (These values are specified by the user when
dragging out a new shape with this tool.)
The graphical object that this function returns would
normally be an array of shapes. The array must be of the

[p. 2-19]
same class as the tool (so the draw app can call your
tool back for edit operations) See comments above.
This function must be of the form
func (left, top, right, bottom, style) begin ... end;
left x-coordinate of start point of rectangle
user dragged with this tool.
top y-coordinate of start point of rectangle
user dragged with this tool.
right x-coordinate of end point of rectangle
user dragged with this tool.
bottom y-coordinate of start point of rectangle
user dragged with this tool.
Note
If the user drags up and to the left, the values passed as the
right and bottom arguments can be less than those passed as
the left and top arguments. ◆
style The current user defaults for penSize,
penPattern, fillPattern, and font.
setAttribute Required. Function object executed when a shape is
selected (attribute = 'selection) or draw attributes are
changed (penSize, penPattern, fillPattern, font). The
return value is ignored. This function must be of the
form
func (shape, attribute, newValue) begin ... end;
createByTapping The value true specifies that the user can tap to create
an object. The default value is nil.
createByDragging The value true specifies that the user can drag out
bounds for object. The default value is true
dragARectangle The value true specifies that the user drags out a plain
rectangle when creating an object. If the value of this

[p. 2-20]
slot is nil, the template’s MakeDragObject method is
invoked. The default value is true.
currentDrawStyle
Optional. Frame containing the current (default)
drawing style.
Developer-Defined Drawing Tool Methods 2
You can further customize your drawing tool’s behavior by supplying in its
template the optional methods described in this section as appropriate. The
system supplies a default version of any method you don’t supply. The
default methods are made available to your drawing tool when its template

[p. 2-21]
is registered with the Draw application by means of the RegTool method, as
described in “Adding and Removing Custom Drawing Tools” (page 2-17).
makeDragObject Optional. Function object executed when this template’s
dragARectangle slot is nil and the user drags out an
object. This function must be of the form
func (left, top, right, bottom, style) begin ... end;
This function creates a shape to show while the user
drags out a bounding box. The default version of this
method calls your template’s MakeObject method.
left See the MakeObject method.
top See the MakeObject method.
right See the MakeObject method.
bottom See the MakeObject method.
style See the MakeObject method.
AdjustBounds Optional. Function object executed when user is
creating a bounding box or resizing an existing object.
This function must be of the form
func (shape, style, left, top, right, bottom,
constrain) begin ... end;
The default version of this method limits the bounding
box to always be square.
shape Graphical object being edited.
style See the MakeObject method.
left See the MakeObject method.
top See the MakeObject method.
right See the MakeObject method.
bottom See the MakeObject method.
constrain The value true indicates that the shift key
is pressed.
ScaleShape Optional. Function object executed when user is
resizing an existing object; this method actually resizes
the object. This function must be of the form
func (shape, oldBounds, newBounds) begin ... end;

[p. 2-22]
This function MUST return a shape (either the original
or a new one.)The default version of this function calls
the global function ScaleShape(shape, oldBounds,
newBounds)and flips the shape with MungeShape as
necessary.
CanvasClickScript
Optional. Function object executed when user taps in
the content area and the tool that defines this method is
selected. This function is intended to provide additional
control over the creation of shapes. This function must
be of the form
func (unit) begin ... end;
unit Stroke unit passed to this method by the
recognition system.
Your version of this method must return one of the
following values:
true tool has handled click completely
nil tool has punted completely, click will turn
into tap or hilite.
'continue tool wants default shape creation
behavior (i.e. tapping or draging out a
shape. All of the above methods (such as
makeObject) will be called normally)
graphicalObject
tool has created a graphical object to be
added to drawing. This is the same object
returned by the MakeObject function that
this template defines.
ToolClickScript Optional. Function object executed when user taps on
this template’s tool in the tool bar. This function must be
of the form
func (Unit) begin ... end;
This function lets the tool do its own tracking of the
click. For example, the stamps tool uses this method to
display a slip containing the stamp bitmaps. It is

[p. 2-23]
recommended that your override method call the
inherited ToolClickScript method.
unit Stroke unit passed to this method by the
recognition system.
ToolBegin Optional. Function object executed before the
ToolClickScript method. Your tool can use this
method to perform setup tasks before creating shapes.
This function must be of the form
func () begin ... end;
ToolEnd Optional. Function object executed when the user
selects a tool other than the currently active one. Your
tool can use this method to perform housekeeping tasks.
This function must be of the form
func () begin ... end;
Drawing Methods 2
This section describes methods provided by the Draw application.
GetContents 2
viewDefView:GetContents()
Returns a pointer to all the shapes. This array is always an even length of
style/shape pairs. (i.e. Every shape is proceeded by a style).
SetContents 2
viewDefView:SetContents(newShapes)
Replaces the contents of the current drawing with newShapes, an array of
shapes. The array can be any combination of styles and shapes.
GetCanvas 2
viewDefView:GetCanvas()
Returns the view which contains and edits the actual style/shape pairs in the
document. The following methods/slots all are a part of this view.

[p. 2-24]
AddShape 2
canvas:AddShape(shape, style, nil)
Adds shape to the document.
style The style to use for drawing shape. If style is nil, the
default drawing style is used.
The third argument must be nil.
AddShapeToSelection 2
canvas:AddShapeToSelection(shape)
Adds shape to the current selection.
shape an existing shape in the current document.
ClearSelection 2
canvas:ClearSelection()
Deselects the current selection.
SelectAll 2
canvas:SelectAll()
Selects all shapes. This method’s return value is unspecified.
GetSelectedShapes 2
canvas:GetSelectedShapes(makeCopy)
Returns an array of shapes in the current selection.
makeCopy True specifies that this method is to return a DeepClone of
the shapes.
◆ WARNING
If you don't work with a copy of the shapes, don't edit them
in any way. ◆

[p. 2-25]
DirtyShape 2
canvas:DirtyShape(shape)
Dirties canvas only enough to draw the area around shape'
EditGroup 2
canvas:EditGroup()
Groups the current selection
EditUnGroup 2
canvas:EditUnGroup()
Ungroups the current selection
EditCopy 2
canvas:EditCopy()
Copies the current selection to the clipboard.
EditCut 2
canvas:EditCut()
Cuts the current selection and places it on the clipboard.
EditPaste 2
canvas:EditPaste()
Replaces the current selection with the contents of the clipboard.
EditDelete 2
canvas:EditDelete()
Deletes the current selection.
EditDuplicate 2
canvas:EditDuplicate()
Duplicates the current selection.

[p. 2-26]
EditUndo 2
canvas:EditUndo()
Reverses the effects of the most recent editing operation.
Draw Patterns 2
To add patterns to the fill pattern palette, use the RegPatterns method of the
viewDef from within an InstallScript method, as shown in the following
example:
local viewDef := GetViewDefs('drawPaper).default;
local sym:= EnsureInternal('|mySymbol:myCompany|);
if viewDef then
viewDef:RegPatterns(sym, arrayOfPatterns)
The arrayOfPatterns argument is an array of any of the QD patterns or
constants such as vfBlack, kRGB_Gray5, a graypattern or a dithered Pattern.
Use the corollary method UnRegPatterns to remove patterns from the fill
palette:
viewDef:UnRegPatterns(sym)
Draw Stamps 2
To add stamps to the stamp palette, use the RegStamps method of the
viewDef from within an InstallScript method, as shown in the following
example:
local viewDef := GetViewDefs('drawPaper).default;
local sym:= EnsureInternal('|mySymbol:myCompany|);
if viewDef then
viewDef:RegStamps(sym, arrayOfStamps)
The arrayOfStamps argument is an array of bitmaps or PICTs as returned by
the GetPictAsBits, GetNamedResource, or GetPictAsPixels functions.
Use the corollary method UnRegStamps to remove stamps from the stamp
palette:

[p. 2-27]
viewDef:UnRegStamps(sym)
Note
It is recommended that each stamp be <1K in size. Stamps
groups must not exceed 4x6 arrays of stamps (24 stamps in
an array). ◆

[p. 2-28]

About protoTXView And the View System 3-1
