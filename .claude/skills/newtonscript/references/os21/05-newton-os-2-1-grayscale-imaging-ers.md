# Newton OS 2.1 Engineering Documents, Chapter 5: Newton OS 2.1 Grayscale Imaging ERS

> Source: Newton OS 2.1 Engineering Documents (Apple, preliminary draft, Oct 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 5-1]
Overview of Features 5-1
Newton OS 2.1 Grayscale
Imaging ERS 5
The implementation of imaging in Newon OS 2.1 allows for 1, 2, and 4 bit
output on systems that provide appropriate hardware support, allowing
developers to write applications that
■ draw gray shapes, text, and patterns.
■ display color PICTs as grayscale images on the Newton screen.
The imaging system also supports anti-aliasing for pixelmaps (i.e. received
faxes). The imaging system does not support anti-aliasing for lines, curves,
or text.
The use of grayscale imaging on hardware that predates the
MessagePad 2000 or eMate 300 is not supported.
Overview of Features 5
The software buttons, icons, and other pictures used by the system are stored
as monochrome pictures. The soft button bar and Extras Drawer now

[p. 5-2]
contain some gray icons. Gray is also used in the card slot icons when
opening the card icon, and in the eMate 300 Word Processor and Draw
stationery. (Specifically, in scrollers.)
If an application contains color pictures, the RGB values contained within
the image are not modified. However, if the user creates a new picture from
the original, the new picture is defined in terms of grayscale values.
For example, the user views color images in a Newton application on his
desktop computer. He then downloads the application, including the color
image, to the Newton. When viewing the image on the LCD, the image is
converted from RGB values to gray tones. If the user then resizes the image,
and writes a new picture out to the store, gray tones are written out, not RGB
values. If the user subsequently uploads the new resized image to the
desktop, the user will see the original color picture and a new gray resized
picture.
PICTs are highlighted as a “photographic negative.” Ink and ink text are
monochrome.
Terminology 5
PICT A Macintosh file structure containing a series of
opcodes and related data.
bitmap A data structure containing several descriptive fields
followed by raster data.
multi-bit depth The bit depth of an image determines how many tones
can be represented by each pixel. The number of tones
is 2 raised to the power of the bit depth. For example, a
4 bit depth results in 16 possible tones, including white
and black.
direct pixel format A format for PixMaps where each pixel is composed of
an RGB triplet. This pixel format can be 16 bit (5 bits for

[p. 5-3]
each red, green, and blue value, and one unused bit) or
32 bit (8 bits for each value, and 8 unused bits).
indexed pixel format
A format for PixMaps where each pixel is an index into
a color table of RGB triplets. This pixel format supports
images with 1, 2, 4, or 8 bit depths.
RGB to gray conversion
The following luminance weights are used to convert
RGB values to gray tones:
gray = (.30 * red value) +
(.59 * green value) +
(.11 blue value)
antialiasing A technique that uses gray tones in the areas of
transition between white and black as a means of
avoiding the jagged lines caused by aliasing in 1-bit
images.
Developer API 5
This section describes the developer interface to grayscale imaging; it
assumes familiarity with the contents of the “Drawing and Graphics”
chapter of Newton Programmer’s Guide.
Color definitions in graphic shapes' style frame 5
The penPattern and fillPattern slots in the styles frame accept a constant
representing 4-bit gray tones ranging from black to white:
kRGB_Gray0
kRGB_Gray1
kRGB_Gray2
...
kRGB_Gray15

[p. 5-4]
kRGB_Gray0 is black, and is also defined by the kRGB_Black constant.
kRGB_Gray15 is white, and is also defined by the kRGB_White constant.
You can use the new 'graypattern class to define a gray pattern in a binary
object. The pattern can be as large as 8 pixels high by 8 pixels wide, with
each pixel represented by an RGB triplet contained within the binary object.
Each component of the triplet is a 16-bit value ranging from 0 to 65535. In
the event the developer defines less than the number of bytes needed for an 8
x 8 pattern, the pattern triplets are repeated to complete the pattern.
For example, a fillPattern in the styles frame can be defined as in the
following code fragment:
fillPattern: SetClass("\u999999999999555555555555",
 'grayPattern)}
If less than 8 RGB triplets are defined, the defined triplets are repeated until a
full 8 pixel line is completed. This line is then duplicated an additional 8
times to complete the 8 x 8 pattern.
If more than 8 RGB triplets are defined, the triplets are duplicated using a
resolution of 8 pixel multiples. In other words, if 16 triplets are defined, the
16 triplets are duplicated 4 times to complete the pattern. If 15 triplets are
defined, the last 7 triplets are ignored, and the first 8 triplets are duplicated 8
times to complete the pattern.
Dithered Patterns 5
You can define a dithered pattern as a frame having the following slots:
{class:'ditherPattern,
pattern: vfBlack, // B/W QD pattern const (vfBlack, vfGray, etc.)
// or
binaryObj,// Binary object of type 'pattern (BW 8x8 pattern)
foreground: kRGB_Gray0, // kRGB_Gray0 thru kRGB_Gray15
background: kRGB_Gray15, // kRGB_Gray0 thru kRGB_Gray15
}
This pattern uses the BW pattern with the "black" bits drawn in the
foreground color and the "white" bits drawn in the background color. This

[p. 5-5]
allows for a wide range of pattern possibilities without taking up much
space.
Text shapes 5
The new 'textPattern slot in the style frame is used to render text shapes
in gray tones. This slot makes it possible to use the same style frame for an
array containing both non-text shapes and text rendered with different tones.
Text is drawn with a single shade of gray. If a'grayPattern binary object
defines a complex pattern using more than one shade of gray, the results are
undefined.
Color PICTs and bitmaps 5
Color PICTs can be imported through the use of a variation on the
GetPictAsBits function. The format of the PICT files must be indexed pixels
with 1, 2, 4, or 8 bit depth.
The existing GetPictAsBits function converts the PICT to a bitmap frame
containing the following slots:
bounds A rectangle describing the bounds of the image.
bits A binary object containing the image data. The binary
data is in the form of a "FramBitmap":
bytes 0-3 unused baseAddr
bytes 4-5 rowBytes
bytes 6-7 unused pad generated by ARM compiler
bytes 8-11 bounds
bytes 12-end image data
mask An optional slot containing a binary object in the same
format as bits. The data is a mask that is drawn with
modeBic.

[p. 5-6]
The new function provides a frame containing the following slots:
bounds A rectangle describing the bounds of the image.
bits Optional. A binary object containing 1-bit image data.
May be nil if the image has multiple bit depths.
mask Optional. A 1-bit mask that is drawn with modeBic.
colorData Optional. A frame or an array of frames. This slot
allow you to provide images that are customized for
different bit depths. Each frame contains the
parameters and data for a particular bit depth, and has
the following slots:
cBits A binary object containing color image
data. The binary data has the same
format as the bits, although the image
data will be indices into a color table.If
this slot exists, the bits slot should be set
to nil.
bitDepth The bitDepth of the image. Valid values
are 1, 2, 4, and 8. An invalid bit depth will
throw an exception. If this slot is empty, a
1 bit depth is assumed.
colorTable A table representing the RGB triplets,
conforming to the format described in
“Color definitions in graphic shapes' style
frame” (page 5-3). If the table is not
defined, a default table is used by the
system that has 2 bitDepth colors, ranging
from white to black.
You must use the GetNamedResource global function to load 16- or 32-bit
PICT files.
Manipulating Bitmap Data 5
The GrayShrink function performs scaling, gray tone conversion, and
antialiasing operations on monochrome bitmap data.

[p. 5-7]
GrayShrink 5
GrayShrink(bitmap, style);
Converts monochrome source data to grays before sending it to the screen.
This function can be used to antialias a monochrome bitmap. In order for the
antialiasing to occur, the height or width of the source data must be smaller
than the corresponding dimensions of the destination view.
bitmap The bitmap source data, as created by any of the global
functions MakeBitmap, GetPictAsBits or
GetPictAsPixels.
style A style array containing a transform represented by a
source rect and destination rect. This array conforms to
the DrawShape interface described in Newton
Programmer’s Reference, although the transform's
source rect is ignored because the bitmap's bounds are
used for the source rect. The transform’s destination rect
is the desired size for the entire picture. If transform is
nil, the view bounds is used.
If the bitmap is not monochrome data, the data is displayed as it would if
DrawBitmap was called rather than GrayShrink.
Gray Text in clEditView Views 5
The font frame used by clEditView views has 3 slots: 'family, 'face, and
'size. You can add a 'color slot to the font frame to cause an edit view to
render text in gray tones by. The 'color slot uses the constants described in
“Color definitions in graphic shapes' style frame” (page 5-3).
Gray viewFormat 5
The viewFormat can take advantage of gray colors and patterns. This is
done by selecting and defining a custom color for frame, fill, or lines. The
gray color can be defined as in “Color definitions in graphic shapes' style
frame” (page 5-3).

[p. 5-8]
Utility Functions 5
PackRGB 5
PackRGB(red, green, blue)
Returns a packed integer in a format that can be used when drawing shapes
or text.
red A 16-bit integer, ranging from 0 to 65535
green A 16-bit integer, ranging from 0 to 65535
blue A 16-bit integer, ranging from 0 to 65535
GetRed 5
GetRed (packedRGB)
Returns the value of the packedRGB argument’s red component as a 16-bit
integer.
packedRGB A packed integer representation of an RGB color
GetGreen 5
GetGreen (packedRGB)
Returns the value of the packedRGB argument’s green component as a 16-bit
integer.
packedRGB A packed integer representation of an RGB color
GetBlue 5
GetBlue (packedRGB)
Returns the value of the packedRGB argument’s blue component as a 16-bit
integer.
packedRGB A packed integer representation of an RGB color

[p. 5-9]
GetTone 5
GetTone(packedRGB)
Returns an integer representing the 4-bit gray tone corresponding to the
packedRGB value.
packedRGB A packed integer representation of an RGB color
IsEqualTone 5
IsEqualTone(packedRGB1, packedRGB2)
Returns true when the values of its arguments map to the same gray tone.
packedRGB1 A packed integer representation of an RGB color
packedRGB2 A packed integer representation of an RGB color
PtInCPicture 5
PtInCPicture(x, y, picture)
PtInPicture returns a Boolean false when the pixel specified by the x and y
arguments is white or outside the bounds of picture. (Note: picture is a
bitmap, not a PICT.)
This function is similar to the existing PtInPicture function. PtInCpicture
returns the value of the specified pixel. This value is based on the bit depth
of the bitmap.
For bitmaps with a bit depth of 1, 2, 4, and 8, the pixel is an index. For
example, if the bitmap has a bit depth of 4, the value returned by the
function would range from 0 to 15.
If the bitmap has a bit depth of 16 or 32, the pixels have a direct format, and
the function will return the direct RGB pixel value.
When the pixel specified by the x and y coordinates lies outside the bounds
of the picture bitmap, this function returns -1.

[p. 5-10]
Compatibility Information 5
The goal of this implementation is to have complete backward compatibility
with software written for version 2.0 of the Newton operating system. If an
application contains a monochrome PICT or bitmap, it is displayed properly.
New applications that take advantage of the grayscale imaging capabilities
will not be compatible with version 2.0 of the Newton operating system. If
an application contains a color PICT, the data is thrown away by the 2.0
imaging subsystem. If an application contains a color bitmap, the 2.0
operating system displays the image incorrectly and the result is undefined.
Application that contains references to the new textColor slot causes a frames
exception on a 2.0-based system.
Note that if a 2.1-based application beams or mails a Notepad note
containing a frame that holds a 'textColor slot, the 2.0 application ignores
the and 'textColor slot. A 2.1 application that tries to use the 'textColor
symbol on a 2.0 ROM causes a frames exception.
