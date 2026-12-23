# Newton Programmer's Guide 2.0, Chapter 13: Drawing and Graphics

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 13-1]
This chapter describes how to draw graphical objects such as lines and rectangles
in Newton applications.
You should read this chapter if you are attempting to draw complex or primitive
graphical objects in a view. Before reading this chapter, you should be familiar
with the information in Chapter 3, “Views.”
This chapter describes:
■ the types of graphical objects supported and how to draw them
■ drawing methods and functions used to perform specific tasks
■ drawing classes and protos that operate on graphics and drawing methods
and functions
About Drawing 13
The drawing interface provides a number of functions, methods, and protos that
allow you to create graphic objects in Newton applications. Objects can be shapes,
pictures, or rendered bitmaps. Additional functions and methods provide ways to
scale, transform, or rotate the images. All objects are drawn into views. See “View
Instantiation” (page 3-26) for complete details.
This section provides detailed conceptual information on drawing functions and
methods. Specifically, it covers the following:
■ supported shape objects
■ the style frame
■ new functions, methods, and messages added for Newton OS 2.0, as well as
modifications to existing pieces of the drawing code

[p. 13-2]
Note that for all of the functions described in this chapter:
■ The coordinates you specify are interpreted as local to the view in which the
object is drawn.
■ The origin of the coordinate plane (0,0) is the upper-left corner of the view in
which the object is drawn.
■ Positive values are towards the right or the bottom of the screen from the origin.
For additional information on the Newton coordinate system see “Coordinate
System” (page 3-6).
Shape-Based Graphics 13
Newton system software provides functions for drawing primitive graphic objects
in a view. These drawing functions return a data structure called a shape that is
used by the drawing system to draw an image on the screen. The drawing system
supports the following shape objects:
■ lines
■ rectangles
■ rounded rectangles
■ ovals (including circles)
■ polygons
■ wedges and arcs
■ regions
■ text
■ pictures
■ bitmaps
Complex graphics can be drawn by passing arrays of shapes to the various drawing
functions. Primitive shapes can be combined procedurally by collecting them into a
shape called a picture. The appearance will be the same except that, when drawn,
the picture will not be affected by any style specifications. The styles are recorded
into the picture when you make it with MakePict—with the exception of any
transform or clipping slot. See “Controlling Clipping” (page 13-12) and
“Transforming a Shape” (page 13-13) for more information.
Each type of shape is described in the following pages.
A line is defined by two points: the current x and y location of the graphics pen and
the x and y location of its destination. The pen hangs below the right of the defining
points, as shown in Figure 13-1, where two lines are drawn with two different
pen sizes.

[p. 13-3]
Figure 13-1 A line drawn with different bit patterns and pen sizes
A rectangle can be defined by two points—its top-left and bottom-right corners, as
shown in Figure 13-2, or by four boundaries—its upper, left, bottom, and right
sides. Rectangles are used to define active areas on the screen, to assign coordinate
systems to graphic entities, and to specify the locations and sizes for various
graphics operations.
Figure 13-2 A rectangle
Top
Bottom
Left
Right

[p. 13-4]
Drawing also provides functions that allow you to perform a variety of mathematical
calculations on rectangles—changing their sizes, shifting them around, and so on.
An oval is a circular or elliptical shape defined by the bounding rectangle that
encloses it. If the bounding rectangle is a square (that is, has equal width and
height), the oval is a circle, as shown in Figure 13-3.
Figure 13-3 An oval
An arc is a portion of the circumference of an oval bounded by a pair of radii
joining at the oval’s center; a wedge includes part of the oval’s interior. Arcs and
wedges are defined by the bounding rectangle that encloses the oval, along with a
pair of angles marking the positions of the bounding radii, as shown in Figure 13-4.
Figure 13-4 An arc and a wedge
Oval
Bounding
rectangle
Bounding
rectangle
Bounding
rectangle
An arc A wedge
Bounding
radius
Bounding
radius

[p. 13-5]
A rounded rectangle is a rectangle with rounded corners. The figure is defined by
the rectangle itself, along with the width and height of the ovals forming the
corners (called the diameters of curvature), as shown in Figure 13-5. The corner
width and corner height are limited to the width and height of the rectangle itself; if
they are larger, the rounded rectangle becomes an oval.
Figure 13-5 A rounded rectangle
A polygon is defined by a sequence of points representing the polygon’s vertices,
connected by straight lines from one point to the next. You define a polygon by
specifying an array of x and y locations in which to draw lines and passing it as a
parameter to MakePolygon. Figure 13-6 shows an example of a polygon.
Bounding
rectangle
Rounded
rectangle
Diameter
of curvature
Diameter
of curvature

[p. 13-6]
Figure 13-6 A polygon
A region is an arbitrary area or set of areas, the outline of which is one or more
closed loops. One of drawing’s most powerful capabilities is the ability to work
with regions of arbitrary size, shape, and complexity. You define a region by
drawing its boundary with drawing functions. The boundary can be any set of lines
and shapes (even including other regions) forming one or more closed loops. A
region can be concave or convex, can consist of one connected area or many
separate areas. In Figure 13-7, the region consists of two unconnected areas.
Figure 13-7 A region
Your application can record a sequence of drawing operations in a picture and play
its image back later. Pictures provide a form of graphic data exchange: one program

[p. 13-7]
can draw something that was defined in another program, with great flexibility and
without having to know any details about what’s being drawn. Figure 13-8 shows
an example of a picture containing a rectangle, an oval, and a triangle.
Figure 13-8 A simple picture
Manipulating Shapes 13
In addition to drawing shapes, you can perform operations on them. You can
■ offset shapes; that is, change the location of the origin of the shape’s coordinate
plane, causing the shape to be drawn in a different location on the screen. Note
that offsetting a shape modifies it; for example, the offset shape will have
different viewBounds values than the original shape.
■ scale shapes; that is, draw the shape to fill a destination rectangle of a specified
size. The destination rectangle can be larger, smaller, or the same size as the
original shape. Note that scaling a shape modifies it; for example, the scaled
shape has different viewBounds values than the original shape.
■ hit-test shapes to determine whether a pen event occurred within the boundaries
of the shape. This operation is useful for implementing button-like behavior in
any shape.
The Style Frame 13
Any shape can optionally specify characteristics that affect the way it is imaged,
such as the size of the pen or the fill pattern to be used. These characteristics are
specified by the values of slots in a style frame associated with the shape. If the
value of the style frame is nil, the view system draws the shape using default
values for these drawing characteristics. See “Style Frame” (page 10-1) in the
Newton Programmer’s Reference for complete details.

[p. 13-8]
Drawing Compatibility 13
The following new functionality has been added for Newton OS 2.0. For complete
details on the new drawing functions, see the “Drawing and Graphics Reference”
in the Newton Programmer’s Reference.
New Functions 13
The following functions have been added:
■ GetShapeInfo—returns a frame containing slots of interest for the shape.
■ DrawIntoBitmap—draws shapes into a bitmap in the same way that the
DrawShape method draws shapes into a view.
■ MakeBitmap—returns a blank (white) bitmap shape of the specified size.
■ MungeBitmap—performs various destructive bitmap operations such as
rotating or flipping the bitmap.
■ ViewIntoBitmap—provides a screen-capture capability, writing a portion of
the specified view into the specified bitmap.
New Style Attribute Slots 13
Version 2.0 of Newton system software supports two new slots in the style frame:
clipping and the transform.
Changes to Bitmaps 13
Previous versions of Newton system software treated bitmaps statically. They were
created only from compile-time data, and the operations one could perform on
them were limited to drawing them.
Version 2.0 of Newton system software provides a more dynamic treatment of
bitmaps. You can dynamically create and destroy them, draw into them, and
perform such operations as rotating and flipping them. This more flexible treatment
of bitmaps allows you to use them as offscreen buffers as well as for storage of
documents such as fax pages.
Changes to the HitShape Method 13
Previous versions of HitShape returned a non-nil value if a specified point lies
within the boundaries of one or more shapes passed to it. Version 2.0 of the
HitShape function now returns additional information.

[p. 13-9]
Changes to View Classes 13
The icon slot of a view of the clPictureView class can now contain a graphic
shape, in addition to bitmap or picture objects.
Using the Drawing Interface 13
This section describes how to use the drawing interface to perform specific tasks.
See “Drawing and Graphics Reference” (page 10-1) in the Newton Programmer’s
Reference for descriptions of the functions and methods discussed in this section.
How to Draw 13
Drawing on the Newton screen is a two-part process. You first create a shape object
by calling one or more graphics functions, such as MakeRect, MakeLine, and so
on. You then draw the shape object by passing any of the shapes returned by the
shape-creation functions, or an array of such shapes optionally intermixed with
style frames to the DrawShape method. If a style frame is included in the shape
array, it applies to all subsequent shapes in the array, until overridden by another
style frame.
In addition to the shape object, the DrawShape method accepts a style frame
parameter. The style frame specifies certain characteristics to use when drawing the
shape, such as pen size, pen pattern, fill pattern, transfer mode, and so on.
This system is versatile because it separates the shapes from the styles with which
they are drawn. You can create a single shape and then easily draw it using different
styles at different times.
DrawShape can also accept as its argument an array of shapes instead of just a
single shape. Therefore, you can create a series of shapes and draw them all at once
with a single call to the DrawShape method. Additional style frames can be
included in the shape array to change the drawing style for the shapes that follow
them. “Using Nested Arrays of Shapes” (page 13-10), discusses the use of arrays of
shapes in more detail.
Responding to the ViewDrawScript Message 13
When the system draws a view, it sends a ViewDrawScript message to the view.
To perform your own drawing operations at this time, you must provide a
ViewDrawScript method that calls the appropriate drawing functions.
The system also sends the ViewDrawScript message to the view whenever it is
redrawn. Views may be redrawn as the result of a system notification or a user action.

[p. 13-10]
If you want to redraw a view explicitly at any particular time, you need to send it
the Dirty message. This message causes the system to add that view to the area of
the screen that it updates in the next event loop cycle. To make the update area
redraw before the next event loop cycle, you must call the RefreshViews
function after sending the Dirty message.
Drawing Immediately 13
If you want to draw in a view at times other than when the view is being opened
or redrawn automatically, you can execute drawing code outside of the
ViewDrawScript method by using DoDrawing. For example, you might need
to perform your own drawing operations immediately when the user taps in the view.
You can use the DoDrawing method for this purpose. The DoDrawing method
calls another drawing method that you supply as one of its arguments.
▲ WARNING
Do not directly use DrawShape to draw shapes outside
of your ViewDrawScript. Standard drawing in
ViewDrawScript and DoDrawing automatically set
up the drawing environment. If you use DrawShape without
setting up the drawing environment, your application could
accidentally draw on top of other applications, keyboards,
or floaters. ▲
Using Nested Arrays of Shapes 13
The DrawShape method can draw multiple shapes when passed an array of shapes
as its argument. Style frames may be included in the shape array to change the
drawing style used to image subsequent elements of the array. Each element of
the array can itself be an array as well; this section refers to such an array as a
nested array.
Styles are maintained on a per-array basis in nested arrays, and the startStyle
parameter of DrawShape is always treated as though it were the first array
element of the topmost array. Therefore, compound shapes and multiple styles
remain intact when nested arrays are combined into larger groupings.
When the DrawShape method processes a nested array, the shapes are drawn in
ascending element order and drawing begins with the style of the parent array.
Although the drawing style may change while processing the elements of an
individual array, that style applies only to the elements of that particular array.
Therefore, if an array happens to be an element of another array—that is, a nested
array—style changes in the nested array affect the processing of its subsequent
elements but the drawing style of the parent array is restored after the last element
of the nested array is processed.

[p. 13-11]
For example, you might nest arrays to create the hierarchy of shapes and styles
depicted in Figure 13-9.
Figure 13-9 Example of nested shape arrays
If the nested shape array depicted in Figure 13-9 were passed to the DrawShape
function, the results summarized in Table 13-1 would occur.
The Transform Slot in Nested Shape Arrays 13
Within a single shape array, the transform slot is treated like a style frame: only
one transform is active per array; if another transform is specified within the array,
the previous transform is overridden. Within nested arrays, however, the transform
slot is treated a little differently than most style slots. As the DrawShape method
descends into nested arrays of shapes, changes to the transform slot are
cumulative; the resulting transform is the net sum of all the transforms in the
hierarchy. For example, if in Figure 13-9 startStyle has a transform of 10,10 and
Style 3 has a transform 50,0 then shapes 2a, 2b, 1, 3a would be drawn offset by
10,10 but Shape 3b would be drawn offset by 60,10.
Table 13-1 Summary of drawing results
Shape Style
2a 2
2b 2
3a startStyle
3b 3
1 startStyle
Style 2 Shape 3a
Shape 2a Style 3
Shape 2b Shape 3b
Start Style Shape 1

[p. 13-12]
Default Transfer Mode 13
The default transfer mode is actually a split state: bitmaps and text are drawn with
a modeOR transfer mode, but other items (geometric shapes, pens, and fill patterns)
are drawn with a modeCOPY transfer mode. However, when you actually specify a
transfer mode (with a non-nil value in the transferMode slot of the style
frame), all drawing uses the specified mode.
Transfer Modes at Print Time 13
Only a few transfer modes are supported for printing. Only modeCOPY, modeOR,
and modeBIC may be used; other modes may produce
unexpected results.
Note
Most problems occur when using PostScript
printers, so you should test your code on
LaserWriters as well as StyleWriters. ◆
Controlling Clipping 13
When the system draws a shape in a view for which the vClipping flag is set, it
draws only the part that fits inside the view in which drawing takes place. Any parts
of the shape that fall outside the boundaries of that view are not drawn, as if they
have been cut off or clipped. The term clipping refers to this view system behavior;
in common usage, the shape is said to have been “clipped to the destination view.”
Note
Although the view system allows drawing outside the boundaries
of a view for which the vClipping flag is not set, it does not
guarantee that drawing outside the boundaries of the view will
occur reliably. You need to make your destination view large
enough to completely enclose the shapes you want to draw. You
could also set the destination view’s vClipping flag to clip
drawing to the bounds of the destination view. Note also that an
application base view that is a child of the root view always clips
drawing to its boundaries. ◆
When no other clipping region is specified and vClipping is set, the boundaries
of the destination view define the region outside of which drawing does not occur.
This area is known as the clipping region. If you want to specify different clipping
regions, you can use the style frame’s clipping slot to do so. Because drawing is
always clipped to the boundaries of the destination view, regardless of any other
clipping region you specify, you cannot use the clipping slot to force drawing
outside the boundaries of a view.

[p. 13-13]
If the style frame includes a clipping slot, the drawing of all shapes affected by
this style frame is clipped according to the value of the clipping slot. If the
value of the clipping slot is nil or if the clipping slot is not supplied, the
clipping behavior of the destination view is used.
If the clipping slot contains a region shape, that region is used as the clipping
boundary for drawing operations affected by this style frame. If the clipping slot
contains an array of shapes or regions, the system passes the contents of the
clipping slot to the MakeRegion function to automatically create a new
clipping region from the contents of this slot.
Note
Although putting an array of shapes in the clipping slot may
seem convenient, it significantly increases the time required to
process the style frame. For best performance from the view
system, do not use this shortcut in style frames that are used
repeatedly. ◆
Transforming a Shape 13
The transform slot changes the size or location of a shape without altering the
shape itself. It accepts an array specifying an x, y coordinate pair or a pair of
rectangles. The x, y coordinate arguments relocate a shape by specifying an offset
from the origin of the destination view’s coordinate plane. The rectangle arguments
specify a mapping of the source and destination views that alters both the size and
location (offset) of the source view when it is drawn in the destination view.
The rectangle arguments work the same way as the parameters to the
ScaleShape function (although transforms won’t accept nil for the boundaries
of the source rectangle): the size of the shape is changed proportionately according
to the dimensions of the destination rectangle, and the coordinates of the
destination rectangle can also be used to draw the shape in a new location.
The following code fragments demonstrate the use of offset coordinates and
mapping rectangles as the value of the transform slot:
transform: [30,50],// offset shapes by 30 h and 50 v
or
transform:
[SetBounds(0,0,100,100),SetBounds(25,25,75,75)],
// half width and height, centered in relation to
// the original object(not the view) assuming that
// the first rect actually specified correct bounds

[p. 13-14]
Using Drawing View Classes and Protos 13
Four view classes and three protos, which you can use to create your own templates,
are built into the system. The view classes include:
■ clPolygonView —displays polygons or ink, or accepts graphic or ink input.
■ clPictureView—displays a bitmap or picture object shape.
■ clEditView—edits views that can accept both text and graphic user input.
■ clRemoteView—displays a scaled image of another view.
The protos include:
■ protoImageView—provides a view in which you can display, magnify, scroll,
and annotate images.
■ protoThumbnail—is used in conjunction with a protoImageView. It
displays a small copy of the image with a rectangle representing the location and
panel in the image.
■ protoThumbnailFloater—provides a way to use a thumbnail, but also
adjusts the thumbnail’s size to reflect the aspect ratio of the image that it contains.
Displaying Graphics Shapes and Ink 13
Use the clPolygonView class to display polygons and ink, or to accept graphic
or ink input. The clPolygonView class includes these features:
■ Shape recognition and editing, such as stretching of shapes from their vertices,
view resizing, scrubbing, selection, copying to clipboard, duplicating, and other
gestures, as controlled by the setting of the viewFlags slot.
■ Snapping of new line endpoints to nearby vertices and midpoints of existing shapes.
■ Automatic resizing to accommodate enlarged shapes (when the view is enclosed
in a clEditView). This feature is controlled by the vCalculateBounds flag
in the viewFlags slot.
Views of the clPolygonView class are supported only as children of views of the
clEditView class. In other words, you can put a clPolygonView only inside a
clEditView.
You don’t need to create polygon views yourself if you are accepting user input
inside a clEditView. You simply provide a clEditView and when the user
draws in it, the view automatically creates polygon views to hold shapes.

[p. 13-15]
Displaying Bitmaps, Pictures, and Graphics Shapes 13
You can use a view of the clPictureView class to display a bitmap, picture, or
graphic shape (polygon). The icon slot in this view can contain a bitmap, a picture
object, or a graphic shape.
Displaying Pictures in a clEditView 13
Use the clEditView view class to display and accept text and graphic data in a
view. Views of the clEditView class contain no data directly; instead, they have
child views that contain the individual data items. Pictures are contained in child
views of the class clPictureView. For details on displaying text, see “Using
Views and Protos for Text Input and Display” (page 8-6).
To add a picture to a clEditView, you need to create an appropriate template of
the clPictureView class, add the template to the viewChildren array, and
then open the view or call RedoChildren. You can also use the AddView
method to add the picture to an existing view, and then mark the view as dirty so
that it will be redrawn.
The template holding the PICT items must contain the following slots:
■ viewStationery—which must have the symbol 'pict
■ viewBounds—which is a bounds frame; for example,
RelBounds(0,0,40,40)
■ icon—which is a bitmap frame, a picture object, or a graphic shape
Displaying Scaled Images of Other Views 13
Use the clRemoteView view class to display a scaled image of another view.
This class can be used to show a page preview of a full-page view in a smaller
window, for example.
The view that you want to display inside the remote view should be specified as the
single child of the remote view. This child is always hidden, and is used internally
by the remote view to construct the scaled image.
A clRemoteView should never have more than one view, the scaled view,
otherwise the results are undefined and subject to change.
Here is an example of a view definition of the clRemoteView class:
myRemoteView := {...
viewclass: clRemoteView,
viewBounds: {left: 75, top: 203, right: 178,
bottom: 322},
viewFlags: vVisible+vReadOnly,

[p. 13-16]
viewFormat: nil,
ViewSetupFormScript: func()
begin
// aView is the view to be scaled
self.stepchildren := [aView];
end,
...};
Translating Data Shapes 13
You can use the global functions PointsToArray and ArrayToPoints to
translate points data between a polygon shape ('polygonShape) and a
NewtonScript array.
Finding Points Within a Shape 13
Use the HitShape function to determine whether a pen event occurred within the
boundaries of the shape. This operation is useful for implementing button-like
behavior in any shape. Possible results returned by the HitShape function include:
nil // nothing hit
true // the primitive shape passed was hit
[2,5] // X marks the shape hit in the following array
// shape := [s,s,[s,s,s,s,s,X,s],s,s]
You can retrieve the shape by using the value returned by the HitShape method
as a path expression, as in the following code fragment:
result := HitShape(shape,x,y);
if result then // make sure non-nil
begin
if IsArray(result) then // its an array path
thingHit := shape.(result);
else
thingHit := shape;// its a simple shape
end
Although the expression shape.(result) may look unusual, it is perfectly
legitimate NewtonScript. For further explanation of this syntax, see the “Array
Accessor” discussion in The NewtonScript Programming Language.

[p. 13-17]
Using Bitmaps 13
You can dynamically create and destroy bitmaps, draw into them, and perform
operations on them such as rotating, flipping, and sizing. This flexible treatment of
bitmaps allows you to use them as offscreen buffers and for storage of documents
such as fax pages.
You can create and use bitmap images with the drawing bitmap functions. To create
a bitmap you first allocate a bitmap that will contain the drawing with the
MakeBitmap function. Then create a shape with the MakeShape function.
DrawIntoBitmap takes the drawing and draws it into the bitmap. The final step
is to draw the bitmap on the Newton screen with the DrawShape function.
The following example shows how to draw a bitmap. It creates a bitmap by drawing
a shape and draws it onto the screen. This example then rotates the shape, scales it,
and redraws it on the Newton:
bitmapWidth := 90;
bitmapHeight := 120;
vfBlack := 5;
// allocate a new bitmap
bitmap := MakeBitmap(bitmapWidth, bitmapHeight, nil);
// make a shape and draw it into the bitmap
shapes := MakeOval(0, 0, 50, 75);
DrawIntoBitmap(shapes, {fillPattern: vfBlack}, bitmap);
// draw the bitmap
GetRoot():DrawShape(bitmap, {transform: [100, 100]});
// Rotation is a destructive operation: it replaces the
// old bitmap with the new rotated bitmap.
MungeBitmap(bitmap, 'rotateRight, nil);
// translate and scale the bitmap
fromRect := SetBounds(0, 0, bitmapWidth, bitmapHeight);
toRight := 100 + floor(bitmapWidth * 1.25);
toBottom := 200 + floor(bitmapHeight * 1.25);
toRight := 100 + bitmapWidth * 5 div 4;
toBottom := 200 + bitmapHeight * 5 div 4;
toRect := SetBounds(100, 200, toRight, toBottom);
// draw the bitmap again
GetRoot():DrawShape(bitmap, {transform: [fromRect,
toRect]});

[p. 13-18]
Making CopyBits Scale Its Output Bitmap 13
CopyBits uses the bounds of the bitmap passed to it to scale the bitmap that it
draws; so, by changing the bounds of the bitmap passed to CopyBits, you can
make this method scale the bitmap it draws. If you want to scale the output bitmap
without changing the bounds of the original, call ScaleShape on a clone of the
original bitmap and pass the modified clone bitmap to the CopyBits method.
Storing Compressed Pictures and Bitmaps 13
NTK supports limited compression of pictures and bitmaps. If you store your
package compressed (using the “optimize for space” setting), all items in your
package are compressed in small (approximately 1 KB) pages, rather than object
by object.
You can use the NTK compile-time function GetNamedResource to get a
Macintosh PICT resource that can be drawn on the Newton in a view of the
clPictureView class. PICT resources are generally smaller than bitmap
frames because each bitmap within the PICT resource contains compressed
bitmap data.
Note
This information applies to the Mac OS version of NTK; the
Windows version differs. See the Newton Toolkit User’s Guide
for details. ◆
Capturing a Portion of a View Into a Bitmap 13
Use the ViewIntoBitmap method to capture a portion of a specified view into a
specified bitmap. This function does not provide scaling capability, although
scaling can be accomplished by passing the destBitmap bitmap returned by this
method to the DrawIntoBitmap function as the value of its shape parameter.
Figure 13-10 shows the relationships between the view to be captured, the source
rectangle, the destination bitmap, and the destination rectangle.

[p. 13-19]
Figure 13-10 Example of ViewIntoBitmap method
Rotating or Flipping a Bitmap 13
Use the MungeBitmap function (page 10-22) to perform various bitmap operations
such as rotating or flipping the bitmap. These operations are destructive to the bitmap
passed as an argument to this function; the bitmap is modified in place and the
modified bitmap shape is returned. Figure 13-11 illustrates how the MungeBitmap
function works. See “Using Bitmaps” (page 13-17) for a code example.
Figure 13-11 Example of MungeBitmap method
(0, 0)
(0, 0)
(50, 100)
(10, 10)
srcRect
destBitmap destRect
view to capture
(115, 310)
(15, 10)
myBitmap
myBitmap

after calling

MungeBitmap (myBitmap, 'rotateLeft);
(315,110)
(15, 10)

[p. 13-20]
Importing Macintosh PICT Resources 13
The following information applies to the Mac OS version of NTK; the Windows
version differs. See the Newton Toolkit User’s Guide for details.
A Macintosh PICT resource can be imported into the Newton in two ways: as a
bitmap or as a picture object. A Macintosh PICT resource is stored much more
compactly on the Newton as a picture object; however, it may be slower to draw
than a bitmap. The same Macintosh PICT resource may occupy much more space
when imported as a bitmap, but may draw significantly faster. The method you
should use depends on whether you want to optimize for space or speed.
A Macintosh PICT resource is imported as a bitmap by using the slot editor for the
icon slot (an editor of the picture type). Alternatively, the resource can be
imported as a picture object by using the GetResource or GetNamedResource
compile-time functions available in NTK. In this case, you must use an
AfterScript slot to set the value of the icon slot to the picture object obtained
by one of these resource functions.
Note
The constant clIconView can also be used to indicate a
view of the clPictureView class. These two constants
have identical values. ◆
Here is an example of a template defining a view of the clPictureView class:
aPicture := {...
viewClass: clPictureView,
viewBounds: {left:0, top:75, right:150, bottom:175},
viewFlags: vVisible+vClickable,
icon: myPicture,
...}
Drawing Non-Default Fonts 13
You can draw a font other than the default font by putting the font specifier style
frame close to the text shape so that another style frame won’t override it. Use
either DrawShape or MakePict.
There are several places where it might seem reasonable to put the style frame with
the font specifier. DrawShape takes a style argument, so you could place it there:
:DrawShape(myText, {font: '{family: someFont,
face: 0, size: 9 }});
You can embed a style frame in an array of shapes:
:DrawShape ([{font: ...}, myText, shape ], nil);

[p. 13-21]
You can also use MakePict:
myText := MakePict([{penpattern: 0, font: ...}, rect,
{font: ...}, txtshape], {font: ...});
You can set the font in locations with MakePict. In this case the font gets
“encapsulated” into the PICT.
If the {penpattern} frame was not present in the picture shape, any of the above
places should suffice to set the font.
PICT Swapping During Run-Time Operations 13
To set a default picture for a clPictureView, use NTK’s picture slot editor to set
the icon slot of the clPictureView. You may select a PICT resource from any
resource file that has been added to your project. The picture will be converted on
the Macintosh from a type 1 or 2 PICT into a bitmap, and stored in your package at
compile time. To change this picture at run time, you need to keep a reference to
each alternate picture or bitmap. This is done using DefConst at compile time in
a text file as follows:
OpenResFile(HOME & "Photos Of Ralph.rsrc");
// Here we convert a PICT 1 or PICT 2 into a BitMap.
// This is what NTK's picture slot editor does.
DefConst('kPictureAsBitMap,
GetPictAsBits("Ralph", nil));
// Here the picture is assumed to be in PICT 1 format.
// If it is not, the picture will not draw and you may
// throw exceptions when attempting to draw the object.
DefConst('kPictureAsPict,
GetNamedResource("PICT", "Ralph", 'picture));
// Verify this is a Format 1 PICT object!
if ExtractWord('kPictureAsPict, 10) <> 0x1101 then
print("WARNING: Ralph is not a Format 1 PICT
resource!");
// This is one way to get the picture's bounds
// information. You can also extract it from the
// picture's own bounds rectangle at either compile time
// or run time, by using ExtractWord to construct each
// slot of a bounds frame.
DefConst('kPictureAsPictBounds,
PictBounds("Ralph", 0, 0));
CloseResFile();

[p. 13-22]
Notice that there are two types of pictures: bitmaps (a frame with bits, a
bounds, and mask slots) and Format 1 PICTs (binary objects of class picture).
clPictureView can draw both of these types of objects,
so you just need to choose a format and use SetValue on the icon slot,
as follows:
SetValue(myView, 'icon, kPictureAsBitMap);
or
SetValue(myView, 'icon, kPictureAsPict);
Optimizing Drawing Performance 13
You can use several methods to make drawing functions execute faster.
If you have a fairly static background picture, you can use a predefined PICT
resource. Create the PICT in your favorite drawing program, and use the PICT as
the background (clIconView). The graphics system also has a picture-making
function that enables you to create pictures that you can draw over and over again.
If you want to improve hit-testing of objects, use a larger view in combination with
a ViewDrawScript or a ViewClickScript rather than using smaller views
with an individual ViewClickScript. This is especially true of a view that
consists of regular smaller views.

[p. 13-23]
Summary of Drawing 13
Data Structure 13
Style Frame 13
aStyle := {
transferMode : constant, // transfer mode for the pen
penSize : integer, // size of the pen in pixels
penPattern : constant, // the pen pattern
fillPattern : constant, // the fill pattern
font : string, // font to use for drawing text
justification : symbol, // alignment of text
clipping : shape, region, or array of shapes, // specifies clipping
transform : array, // offsets or scales the shape
View Classes 13
clPolygonView 13
clPolygonView := {
viewbounds : int, // size of view and location
points : struct, // binary data structure containing
polygon data
ink : struct, // binary data structure containing ink data
viewFlags : const, // controls the recognition behavior of
the view
viewFormat : const, // controls appearance of the view
clPictureView 13
clPictureView := {
icon : bitmap, graphic shape, picture, // icon to display
viewBounds: int, // size and location of the view
viewFlags : const, // controls the recognition behavior of
the view
viewFormat : const, // controls appearance of the view

[p. 13-24]
clRemoteView 13
clRemoteView := {
stepChildren : int, // specifies a single view
viewBounds: int, // size and location of the view
viewFlags : const, // controls the recognition behavior of
the view
viewFormat : const, // controls appearance of the view
Protos 13
protoImageView 13
aProtoImageView := {
_proto: ProtoImageView,
Image : shape,
Annotations : array,
scalingInfo : frame,
viewBounds : boundsFrame,
viewJustify: justificationFlags,
viewFormat : formatFlags,
zoomStops : array,
dragCorridor : integer,
grabbyHand : shape,
myImageView:penDown : function, // drags image
myImageView:ScalingInfoChanged : function, // called when
scaling changes
myImageView:Setup : function, // initializes the image
myImageView:OpenImage : function, // opens image
myImageView:ToggleImage : function, // closes image
myImageView:GetScalingInfo : function, // returns scaling
information
myImageView:HasAnnotations : function, // returns annotation
information
myImageView:GetAnnotations : function, // returns an array of
 views
myImageView:SetAnnotationMode : function, // sets display
behavior
myImageView:GetAnnotationMode : function, // returns a symbol
myImageView:TargetChanged : function, // called when
annotation is changed
myImageView:CanScroll : function, // returns scrolling
 information
myImageView:ScrollTo : function, // scrolls an image

[p. 13-25]
myImageView:ScrollBy : function, // scrolls an image
myImageView:ZoomBy : function, // makes an image larger
or smaller
myImageView:ZoomTo : function, // changes the size of
the image
myImageView:CanZoomBy : function, // changes the size of
 the image
myImageView:ZoomToBox : function, // resizes the image
...
}
protoThumbnail 13
protoThumbnail : = {
_proto: protoThumbnail,
ImageTarget : view,
Image : shape or bitmap,
viewBounds : boundsFrame,
viewJustify : justificationFlags,
trackWhileScrolling : integer, // tracks the grey box
myThumbnail:Setup : function, // prepares thumbnail
myThumbnail:OpenThumbnail : function, // opens thumbnail
myThumbnail:ToggleThumbnail : function, // opens or closes
thumbnail
myThumbnail:Update : function, // renders thumbnail view
myThumbnail:GetScalingInfo : function, // returns scaling
information
myThumbnail:PrepareToScroll : function, // prepares for
scrolling
myThumbnail:ScrollTo : function, // scrolls a view
myThumbnail:DoneScrolling : function, // cleans up a scroll
operation
...
}
protoThumbnailPointer 13
protoThumbnailPointer : = {
_proto: protoThumbnailPointer,
ImageTarget : view,
Image : shape,
viewBounds : boundsFrame,
viewJustify : justificationFlags,

[p. 13-26]
trackWhileScrolling : integer, // tracks the grey box
...
}
Functions and Methods 13
Bitmap Functions 13
MakeBitmap(widthInPixels, heightInPixels, optionsFrame)
DrawIntoBitmap(shape, styleFrame, destBitmap)
MungeBitmap(bitmap, operator, options)
view:ViewIntoBitmap(view, srcRect, destRect, destBitmap)
Hit-Testing Functions 13
HitShape(shape,x,y)
PtInPicture(x,y,bitmap)
Shape-Creation Functions 13
MakeLine (x1, y1, x2, y2)
MakeRect (left, top, right, bottom)
MakeRoundRect (left, top, right, bottom, diameter)
MakeOval (left, top, right, bottom)
MakeWedge (left, top, right, bottom, startAngle, arcAngle)
MakePolygon (pointArray)
MakeShape (object)
MakeRegion (shapeArray)
MakePict (shapeArray, styleFrame)
MakeText (string, left, top, right, bottom)
MakeTextLines(string, bounds, lineheight, font)
TextBox(text, fontFrame, bounds)
Shape Operation Functions and Methods 13
GetShapeInfo(shape)
view:DrawShape (shape, styleFrame)
OffsetShape (shape, deltaH, deltaV)
ScaleShape (shape, srcRect, dstRect)
ShapeBounds (shape)
InvertRect(left, top, right, bottom)
InsetRect(rect, deltax, deltay)

[p. 13-27]
IsPtInRect(x, y, bounds)
FitToBox(sourceBox, boundingBox, justify)
OffsetRect(rect, deltaX, deltaY)
SectRect(rect1, rect2)
UnionRect(rect1, rect2)
RectsOverlap(rect1, rect2)
Utility Functions 13
view:DoDrawing(drawMethodSym,parameters)
view:CopyBits(picture, x, y, mode)
DrawXBitmap(bounds,picture,index,mode)
view:LockScreen(lock)
IsPrimShape(shape)
PointsToArray(polygonShape)
ArrayToPoints(pointsArray)

About Newton Sound 14-1
