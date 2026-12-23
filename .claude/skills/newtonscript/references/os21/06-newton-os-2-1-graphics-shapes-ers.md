# Newton OS 2.1 Engineering Documents, Chapter 6: Newton OS 2.1 Graphics Shapes ERS

> Source: Newton OS 2.1 Engineering Documents (Apple, preliminary draft, Oct 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 6-1]
Data Structures 6-1
Newton OS 2.1 Graphics
Shapes ERS 6
This document describes changes to the shape-based graphics model in the
Newton 2.1 OS. This is the primary graphics model used by applications to
draw custom items.
Data Structures 6
The style frame has changed in Newton 2.1 OS.
Modifications to the Style Frame 6
The following three changes have been made to style frames:
■ Text shapes can be rendered with gray tones by using the new
textPattern slot in the style frame. This slot can take the same values as
the style frame slot penPattern. This slot makes it possible to use the
same style frame for an array containing both non-text shapes and text
rendered with different tones.

[p. 6-2]
■ In Newton 2.0 OS, text was drawn with a dithered pattern if the
penPattern slot was set to vfGray. In Newton 2.1 OS, lines, text, and ink
use penPattern to define their rendered tone. The geometric frames
around shapes (rect, roundrects, ovals) are treated as lines. The interior of
shapes are defined with fillPattern.
■ Style frames can now include a selection slot with a numeric value. If
present, “resize handles” (like you see in most drawing programs) will be
drawn in the four corners of the shape bounds. The value is the size of the
handles; an even number is recommended as it centers the handles best
over the corners. The FindShape (page 6-3) function supports hit testing
of these handles.
Functions 6
This section describes functions which are new to the Newton 2.1 OS, and
older functions which have been changed in this OS release.
New Functions 6
The following functions are new to Newton 2.1 OS.
ConvertDropToShape 6
ConvertDropToShape(dropType, dropFrame)
Converts clipboard-format data into shape data.
dropType On of the following symbols: 'polygon, 'ink,
'picture, 'shape, or 'text.
dropFrame Clipboard data that comes into the ViewDropScript.
It returns a shape or a shape array, depending on whether there's a style that
needs specifying.

[p. 6-3]
FindShape 6
FindShape(shape,x,y,style)
Indicates whether the point (x,y) lies in the specified shape. This function
works like the HitShape function, however, the following behavior is
different:
■ Shapes are found from front to back instead of back to front. If two shapes
overlap and you call HitShape with a point that was inside both shapes,
the backmost shape was returned. FindShape returns the frontmost shape.
■ The new ink shapes are supported; see “MakeInk” (page 6-4).
■ If a shape has no fill pattern the click “falls through” and will miss, or hit a
shape below it.
■ There is “slop” built into the hit testing so clicks a few pixels from a shape
will still hit the shape.
■ If a shape is drawn with a selection style, you can “hit” these hilited
corners; see both “Modifications to the Style Frame” (page 6-1), and the
description of the vertex slot of the frame returned by this function.
■ It now takes a style frame as an argument so you can use it the same way
you do DrawShape.
shape The shape to test.
x The x coordinate of the point to be tested, in local (view)
coordinates.
y The y coordinate of the point to be tested, in local (view)
coordinates.
style A style frame. The effect of this parameter is to have this
function return nil or otherwise depending on whether
the point (x,y) would have been in shape, if shape had
been drawn with this style frame.
This function returns nil if there was no hit. Otherwise, it returns a frame
with the following slots:

[p. 6-4]
Slot Descriptions
vertex Either nil or one of the integers: 0, 1, 2, or 3. The value
nil is returned if the hit was not in the corner of a shape;
see “Modifications to the Style Frame” (page 6-1) for
more information. Otherwise, if the hit was in a corner,
the integers returned are to be interpreted as follows:
0 The northwest corner.
1 The northeast corner.
2 The southeast corner.
3 The southwest corner.
This slot will only be non-nil if you hit the corner of a
shape and the selection style is a numeric value.
path A path expression to the shape that was hit.
GetPointsArrayXY 6
GetPointsArrayXY(unit)
Returns an array of points extracted from the specified unit. The original
GetPointsArray function returned an array of points in y,x order. This
routine does the same thing but returns them in x,y order.
unit A unit passed to the ViewWordScript,
ViewShapeScript, ViewStrokeScript, and
ViewGestureScript methods.
MakeInk 6
MakeInk(inkdata,left, top, right, bottom)
Creates an ink shape in the specified bounds box.
inkdata The ink data object.
left The left boundary.
top The top boundary.
right The right boundary.
bottom The bottom boundary.

[p. 6-5]
This ink shape will work fine when passed to the various shape methods:
DrawShape, OffsetShape, IsPrimShape, ScaleShape, etc. HitShape
however does not work on these new objects. The new and improved
FindShape (page 6-3) does however.
The bounds slot doesn't scale the ink, it just tells DrawShape where to place
the upper left corner; it doesn't clip to the box.
MungeShape 6
MungeShape(shape, action, style)
Flips a shape, or rotates it to the right. It modifies the shape in-place, unless
the shape is unmodifiable. In that case, it will create a bitmap that looks like
the shape, and operate on the new bitmap.
shape A shape or shape array.
action On of the following symbols: 'rotateRight,
'flipHorizontal, or 'flipVertical.
style Style to use if shape must be converted to a bitmap.
This function returns a shape or shape array.
PictToShape 6
PictToShape(pict)
Takes a pict binary object and returns an array of shapes that will produce
the same bits on the screen.
pict The pict binary object to convert.
Changed Functions 6
The following changes have been made to functions which existed in earlier
releases.

[p. 6-6]
MakeShape now handles bitmaps with masks 6
MakeShape will now create bitmap shapes with an additional slot, mask, if
the bitmap also has a mask. This mask will not be used unless it is drawn
with the transferMode set to modeMask.
GetStrokePointsArray filters more points and swaps point
coordinates 6
In previous release this function accepted an integer format parameter. It can
now accept a frame of the following form as well as an integer:
Slot descriptions
format An integer, this integer has the same interpretation as
the format parameter of previous releases.
distance Optional. An integer, the minimum distance between
points.The default is 0. This significantly reduces the
size of the array you get back from this function. This is
handy as you don't have to munge through so much
data if you want to analyze a stroke yourself from
scripting. You can also create polygon views with
reasonable fidelity using significantly fewer points.
order Optional. One of the following symbols: 'xy or 'yx. The
default is 'yx. This slot controls the xy ordering of the
points. Normally, GetStrokePointsArray returns the
points in (y,x) order. If this slot has the value 'xy, the
points are returned in ( x,y) order.

Terminology 7-1
