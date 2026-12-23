# Newton Programmer's Reference 2.0, Chapter 10: Drawing and Graphics Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 10-1]
This chapter describes the protos, functions, and methods used by the
        drawing interface.

Data Structure
        The Drawing interface uses the following structure.

        Style Frame
        The style frame is used to specify characteristics that affect the way the shape
        is imaged, such as the size of the pen or the fill pattern to be used. These
        characteristics are specified by the values of slots in a style frame associated
        with the shape. If the value of the style frame is nil, the view system draws
        the shape using default values for these drawing characteristics.

[p. 10-2]
Slot descriptions
The style frame contains one or more of the slots listed here. If any single slot
is not provided, the default value for that slot is used.
transferMode           The drawing transfer mode for the pen (or for the text, if
                       text is being drawn). Specify one of these standard
                       constants: modeCopy, modeOr, modeXor, modeBic,
                       modeNotCopy, modeNotOr, modeNotXor,
                       modeNotBic. See “viewTransferMode Constants”
                       (page 2-13) for a description of these constants. The
                       default transfer mode is a split state: bitmaps and text
                       are drawn with a modeOr transfer mode, but other
                       items (geometric shapes, pens, and fill patterns) are
                       drawn with a modeCopy transfer mode. However,
                       when you actually specify a transfer mode (by placing a
                       non-nil value in the transferMode slot of the style
                       frame), all drawing uses the specified mode.
penSize                The size of the pen in pixels. You can specify a single
                       integer to indicate a square pen of the specified size, or
                       you can specify an array giving the pen width and
                       height (for example, [1, 2]). This value is not used for
                       drawing text. The minimum and default pen size is 1.
                       However, no frame will be drawn for a shape if
                       penPattern is set to vfNone (the default
                       penPattern is vfBlack).
penPattern             The pen pattern. You can specify the following patterns:
                       vfNone, vfWhite, vfLtGray, vfGray, vfDkGray, and
                       vfBlack. The default value is vfBlack.
                       To use a custom pen pattern, store a binary object of
                       class 'pattern in this slot. An easy way to create such
                       an object is to clone a binary string containing 16
                       Unicode hexadecimal digits, set the class of the clone to
                       'pattern and store the result in this slot. For more
                       information, see “Custom Fill and Frame Patterns”
                       (page 3-21) in the Newton Programmer’s Guide.

[p. 10-3]
fillPattern           The fill pattern. You can specify the same patterns as for
                              the penPattern slot. This value is not used for
                              drawing text. The default value is vfNone.
                              To use a custom fill pattern, store a binary object of class
                              'pattern in this slot. For more information, see
                              “Custom Fill and Frame Patterns” (page 3-21) in the
                              Newton Programmer’s Guide.
        font                  The font to use for drawing text. The default is the font
                              selected by the user in the Styles palette. See “Fonts for
                              Text and Ink Display” (page 8-3) in Newton Programmer’s
                              Guide for details on specifying a font.
        justification         The alignment of text in the rectangle specified for it.
                              Specify one of the following symbols: 'left, 'right,
                              'center. The default value is 'left.
        clipping              Specifies a clipping region to which all drawing is
                              clipped in addition to the default clipping. The value of
                              this slot can be a primitive shape, a region, or an array
                              of shapes (from which a new clipping region is
                              constructed automatically by the system). For more
                              information see “Controlling Clipping” (page 13-12) in
                              the Newton Programmer’s Guide.
        transform             Used to offset or scale the shape. The value of this slot is
                              an array that can hold a coordinate pair or a pair of
                              source and destination rectangles. For more
                              information, see “Transforming a Shape” (page 13-13) in
                              the Newton Programmer’s Guide.

View Classes
        The following view classes are used to display objects in views.

[p. 10-4]
Shape View (clPolygonView)
Displays polygons or ink, or accepts graphic or ink input.

Slot descriptions
viewBounds            Set to the size of the view and the view location where
                      you want it to appear.
points                If the view contains a polygon shape, this slot contains a
                      binary data structure of the type 'polygonShape,
                      which holds the polygon data.
ink                   If the view contains ink, this slot contains a binary data
                      structure of the type 'ink, which holds the ink data.
viewFlags             The default setting is vVisible. You will most likely
                      want to set additional flags to control the recognition
                      behavior of the view; for example, vShapesAllowed.
viewFormat            Optional. The default setting is vfPen(2). The vfPen
                      setting controls the thickness of polygon lines.

Picture View (clPictureView)
Displays a picture. A picture can be a bitmap, graphic shape, or picture object.

Slot descriptions
icon                  A bitmap, graphic shape, or picture object to be
                      displayed in the view. A bitmap is selected from a
                      resource file by using the icon slot editor in NTK. A
                      picture object is obtained from a resource file by using
                      the GetResource or GetNamedResource
                      compile-time functions in NTK.
viewBounds            Set to the size of the view and the location where you
                      want it to appear.
viewFlags             The default setting is vVisible.
viewFormat            Optional. The default setting is nil.
A picture object is simply a binary object with the class 'picture.

[p. 10-5]
If the contents of the icon slot is a graphic shape, the style frame for
        drawing the shape in the view contains the single slot transferMode. The
        transferMode slot is set to the same value as the viewTransferMode slot
        of the view (if this slot exists), or to the default value modeCopy if there is no
        viewTransferMode slot in the view.
        Your graphic shape can provide a different set of styles by including a
        style frame in the shape array. In this case, any transferMode slot in
        the style frame that you specify overrides the viewTransferMode setting
        for the view.

        Scaled View (clRemoteView)
        Displays a scaled image of another view.

        Slot descriptions
        stepChildren          Specify a single child view in this array. This child view
                              is scaled to fit inside the clRemoteView. Typically, you
                              set this slot at run time in the ViewSetupFormScript
                              method.
        viewBounds            Set to the size of the view and the location where it is to
                              appear.
        viewFlags             The default setting is nil.
        viewFormat            Optional. The default setting is nil.

Graphics and Drawing Protos
        This section describes the protos that work with graphics and drawing. The
        protos include:
        ■   protoImageView
        ■   protoThumbnail
        ■   protoThumbnailFloater

[p. 10-6]
protoImageView
This proto provides a view in which you can display, magnify, scroll, and
annotate images. However, it depends on the use of protoThumbnail and
protoThumbnailFloater to provide controls for magnifying, scrolling,
and paging. The structure of the protoImageView is shown in Figure 10-1.

Figure 10-1      protoImageView Structure

The annotations can be selected and modified when the image is shown at
full size. The image and annotations are clipped so that only the portion of
their contents that falls within the bounds of their parent view is shown.
Annotations scroll along with the image.
In general, in this discussion, a reference to the “image” means both the
image and the annotation, while the “image plane” refers only to the image.
Also, references to the “pane” refer to the bounding box of the
protoImageView, under the assumption that the image is larger than can
be displayed in the box, so the protoImageView is a window, or pane, into
the larger image. Finally, scaling frequently refers to both size and position of
the pane in the image.

Slot descriptions
You may provide the following slots:
Image                 This slot should contain a NewtonScript shape. It will
                      be rendered by the image plane and can be provided
                      either by proto or parent inheritance. This slot is

[p. 10-7]
required if the image viewer is not opened with
                      OpenImage or ToggleImage.
Annotations           This slot should either be nil, or should contain an
                      array of views appropriate to be added as
                      viewChildren to a clEditView. This slot can be
                      provided either by proto or parent inheritance.

                      Note
                      Annotations is referenced during view setup (see
                      Setup (page 10-9) for details) and is not maintained
                      afterwards; to retrieve user annotations, call the
                      GetAnnotations method. ◆
scalingInfo           This slot should either be nil or should contain a slot
                      similar to that returned by GetScalingInfo
                      (page 10-11). The scalingInfo slot can be provided by
                      either proto or parent inheritance.
You can override the following slots:
viewBounds            The default is {top: 88, left: 0, right: 0,
                      bottom: -24}.
viewJustify           The default setting is vjParentFullH +
                      vjParentFullV.
viewFlags             The default setting is vfLtGray + vfFillShift.
viewFormat            The default setting is vfPen(1).
zoomStops             An array specifying an ordered set of zoom stops,
                      smallest to largest, used by the ZoomBy method. If this
                      slot is not provided, it is initialized to the default set.
                      Each item in the set should be either a number or a
                      symbol. If a number, zoomStops specifies the fractional
                      size to be displayed, where 1.0 is the size of the original
                      image based on the resolution. If zoomStops is a
                      symbol it may be 'fitInWindow, 'fullSize,
                      'fullResolution, or 'twiceFullResolution. The
                      minimal default set is ['fullSize,
                      'twiceFullResolution]. The symbol 'fullSize
                      should always be a member of the array.

[p. 10-8]
dragCorridor          An integer. When dragging the image, clinging to the
                      closest axis when within a specific corridor smooths
                      linear scrolling considerably. The dragCorridor slot
                      specifies the distance from the closest axis the user must
                      move the pen to break out of that corridor and scroll
                      diagonally. The default value is 7 (resulting in a 14-pixel
                      corridor along both axes).
grabbyHand            When appropriate, a picture is painted under the pen
                      while pendown is executing to indicate that the image
                      can be dragged. The grabbyHand slot contains the
                      appropriate shape to render. It should have top-left
                      = 0, 0. The picture is automatically centered under
                      the pen.
                      Note
                      This slot can only be generated dynamically and must
                      be generated before ViewSetupDone is called. ◆
Do not change the following slot:
declareSelf           This slot is set by default to 'imagebase. Do not
                      change it.
The following additional slots and methods are used internally. They are
listed here so that you don’t inadvertently override them.

System slots:
viewClass, declareSelf, and ViewSetupDoneScript

Additional slots:
myImage, tempImage, tempAnnotes, tempScales, tempOpen,
fXOffset, fYOffset, fMaxX, fMaxY, cHorMult, cVertMult,
fAnnotateMode, handShape, usefulSizes, currentSize,
fullSize, fZoomedTo, quiet, CalculateUsefulSizes,
SetupZoomStops, SetupSizes, ZoomByDest, DoUndo.
The following sections describe the methods of protoImageView that you
may need to use.

[p. 10-9]
PenDown
myImageView:PenDown(strokeUnit)
Used to drag an image.
Called by the image view’s ViewClickScript to handle taps (except when
in 'edit mode, see “SetAnnotationMode” (page 10-12). The default script
drags the image. You can override the default to handle the click. Keep in
mind that it is not possible to override ViewClickScript as
protoImageView is composed of multiple views, any one of which can be
handling the tap.
strokeUnit            Unit from the ViewClickScript method; contains
                      information describing the interaction of the pen with
                      the display.

ScalingInfoChanged
myImageView:ScalingInfoChanged(slot)
Called whenever a frame returned by GetScalingInfo would change due
to some programmatic action; for example, a call to ZoomTo, ScrollBy, and
so on.
slot                  Value varies depending on the event causing the
                      GetScalingInfo call:
                      'zoom         The magnification of the image changed.
                      'scroll       The image was scrolled.
                      'dragging     The image is being dragged by the pen.
                      'dragDone     The image is finished being dragged by
                                    the pen.

Setup
myImageView:Setup(image, annotations, scalingInfo)
Performs appropriate initialization to display the specified image. This
method is typically used after the view is opened to let another image be
displayed (for example, when switching pages in a fax). (Note that the
ViewSetupDoneScript method calls Setup automatically.)

[p. 10-10]
image                 Contains a NewtonScript shape which is rendered by
                      the image plane.
annotations           Is either nil or contains an array of views appropriate
                      to add as viewChildren to a clEditView.
scalingInfo           If specified, scalingInfo sets the image to the appropriate
                      magnification and offset.

Note
You can define your own Setup method; however, you
must then call the inherited method
(inherited:Setup();) from your own method. ◆

OpenImage
myImageView:OpenImage(image, annotations, scalingInfo)
Opens and initializes the view displaying the image, annotations, and
whatever scaling it was set to. If scalingInfo is nil, the image size does not
change; however the annotation may change. Otherwise, the image sets the
scaling according to the specified scaling information. If the image is already
open the imagery, annotations, and scaling (if specified) are set.
image                 Contains a NewtonScript shape which is rendered by
                      the image plane.
annotations           Is either nil or contains an array of views appropriate
                      to add as viewChildren to a clEditView.
scalingInfo           If specified, scalingInfo sets the image to the appropriate
                      magnification and offset.

ToggleImage
myImageView:ToggleImage(image, annotations, scalingInfo)
Opens or closes the view and sets the image, annotations, and scaling
information (if specified). If scalingInfo is nil, the image size does not
change. If the image is already open, the image, annotations, and scaling
information are set.

[p. 10-11]
image                 Contains a NewtonScript shape which is rendered by
                      the image plane.
annotations           Is either nil or contains an array of views appropriate
                      to add as viewChildren to a clEditView.
scalingInfo           If specified, scalingInfo sets the image to the appropriate
                      magnification and offset.

GetScalingInfo
myImageView:GetScalingInfo()
Returns a frame of scaling information. The returned frame has the following
slots:
offsetX               The horizontal offset of the pane within the image
                      (positive).
offsetY               The vertical offset of the pane within the image
                      (positive).
zoomedTo              The symbol or number representing the current zoom.
extent                The bounding box of the image at the current scale.
viewBox               The (localbox) bounding box of the pane (never
                      changes).

HasAnnotations
myImageView:HasAnnotations()
Returns non-nil if the displayed image has annotations, nil otherwise.

GetAnnotations
myImageView:GetAnnotations()
Returns an array of views appropriate to become clEditView children.
This array represents the current annotations drawn on the clEditView
annotation layer.

[p. 10-12]
SetAnnotationMode
myImageView:SetAnnotationMode(theMode)
Sets the annotation display behavior and the pen behavior when it is tapped.
theMode               Specifies the mode as follows:
                      'hide         Annotations are not visible and a pen tap
                                    results in a drag.
                      'show         Annotations are made visible, and a pen
                                    tap drags.
                      'edit         Annotations are visible and editable.

Note
Due to system limitations, it is not possible to edit
annotations at any magnification other than 'fullSize. If
you attempt to SetAnnotationMode('edit) while at any
other magnification, an exception is thrown. ◆

GetAnnotationMode
myImageView:GetAnnotationMode()
Returns the symbol representing the current annotation mode.

TargetChanged
myImageView:TargetChanged()
Called when any annotation is added or edited.

CanScroll
myImageView:CanScroll()
Returns a frame indicating the direction ('left, 'right, 'up, and 'down)
in which scrolling is possible. If scrolling is not possible nil is returned.

[p. 10-13]
ScrollT0
myImageView:ScrollTo(x, y)
Scrolls the scaled image within the clipping window. This method returns a
non-nil value if the image was moved or nil if it was not moved (either it
was already there, or doing so would have moved the pane past the edge of
the image). ScrollTo does not scroll the image away from the edge of the
view.
x, y                  The offset of the top-left corner of the pane from the top
                      left corner of the image.

Note
Zooming the image changes the size (and content) of the
image window, but doesn’t change the scrolling behavior.      ◆

ScrollBy
myImageView:ScrollBy(x, y)
Scrolls the image by the specified offset amount, where deltaX and deltaY
indicate how far to move the pane within the image. This method returns a
non-nil value if the image was moved or nil if it was not moved.
ScrollBy does not scroll the image away from the edge of the view.
x                     The horizontal distance in which to scroll the image.
y                     The vertical distance in which to scroll the image.

ZoomBy
myImageView:ZoomBy(direction)
Makes an image larger or smaller as specified by the sizes in the zoomStops
array. If the current zoom is a number between a pair of stops, the image
increases to the nearest stop in the direction specified (where a positive
number enlarges the image; a negative number shrinks the image).
The following example shows the use of zoomStops:
['fitInWindow, 0.24, 0.5, 'fullSize, 2, 4,
'fullResolution, 'twiceFullResolution]

[p. 10-14]
The current zoom is 0.35, ZoomBy(1) increases the image by 0.5 (that is, half
size), ZoomBy(2) makes the image 'fullSize, and so on. ZoomBy returns
non-nil if the zooming was changed.
direction             A number of discrete steps by which to zoom the image.

ZoomTo
myImageView:ZoomTo(imageSize)
Changes the size of the image.
imageSize             An positive number or symbol as described in the
                      scalingInfo slot on (page 10-7).

CanZoomBy
myImageView:CanZoomBy(imageSize)
Returns nil if ZoomBy would change the size of the image. Returns non-nil
otherwise.
imageSize             A number of discrete steps by which to zoom the image.

ZoomToBox
myImageView:ZoomToBox(boundsFrame)
Resizes the image to the size specified with the boundsFrame parameter. Note
that you don’t need to specify the same aspect ratio as the original image;
this method allows you to stretch the image in either dimension.
boundsFrame           Specifies the size to which you want the image to resize.

protoThumbnail
This proto is designed to be used in conjunction with protoImageView. It
displays a small copy of the image (a “thumbnail” sketch), with a rectangle
representing the location of the pane in the image.

[p. 10-15]
In this discussion, the grey box refers to the rectangle representing the
location of the pane in the image. Scaling frequently refers to both the size
and position of the grey box in the thumbnail.

Slot descriptions
You may provide the following slots:
ImageTarget           This slot should point to a view capable of responding
                      to both the GetScalingInfo and the ScrollTo
                      methods. If this slot is defined, the thumbnail proto
                      does not need to provide these two methods.
Image                 If this slot is present when the image is opened, it is
                      expected to contain a graphic shape or bitmap that is
                      used to render the background shape—the thumbnail
                      sketch—in the view. If this slot is present, it must not be
                      nil.
You can override the following slots to modify the appearance of the grey
box or thumbnail:
viewBounds     The default is {top: 12, left: -50,
               right: -2, bottom: -23}.
viewJustify    The default setting is vjParentRightH +
               vjParentFullV.
trackWhileScrolling
               If non-nil, this slot causes intermediary calls to
               ScrollTo while the grey box is being dragged around
               the thumbnail. If nil, ScrollTo is called only when
               the pen is lifted.
The following additional slots and methods are used internally. They are
listed so that you don’t inadvertently override them.

System slots:
viewClass, viewFlags, viewFormat, ViewClickScript,
ViewSetupDoneScript, ViewDrawScript

[p. 10-16]
Additional slots:
tempImage, thumbnail, thumbnailBounds, greyBox,
greyBounds, theShape, needToUpdate, RelocateGreyBox
You can invoke the protoThumbnail methods described in the following
sections.

Setup
myThumbnail:Setup(image)
Prepares the thumbnail to show a new image created from
protoThumbnail. The image is scaled and rendered into an internal bitmap
image. This is useful for large images, as it reduces memory paging.
image                 The image to be scaled.

OpenThumbnail
myThumbnail:OpenThumbnail(image)
Convenience routine to open thumbnails. If image is specified and an image
slot is available, the parameter takes precedence. OpenThumbnail internally
calls Setup.
image                 The image to display.

ToggleThumbnail
myThumbnail:ToggleThumbnail(image)
Opens or closes the image. If the image is open, it is closed. If the image is
closed, ToggleThumbnail calls OpenThumbnail.
image                 The image to open or close.

Update
myThumbnail:Update()
Re-renders the thumbnail view, which can be a fairly slow process, as the
grey box is rescaled. This slot is necessary only if the scaling information (the

[p. 10-17]
location or magnification) of the source image has changed; generally the
standard Dirty call should suffice.

GetScalingInfo
myThumbnail:GetScalingInfo()
Must return a frame of scaling information like that returned by the
GetScalingInfo method of protoImageView. The easiest way to do this
is simply to call the GetScalingInfo method of an instance of a
protoImageView.

PrepareToScroll
myThumbnail:PrepareToScroll()
Called immediately before any scrolling is performed to allow you to
perform any necessary preparation.

ScrollTo
myThumbnail:ScrollTo(x, y)
Called to scroll the view if a pen down event causes scrolling (the usual
case). Again, the easiest way to scroll is to call the ScrollTo method of an
instance of a protoImageView. This method must be provided if the view
can be clicked on.
x, y                  The position of the pen in the thumbnail scaled to the
                      size and extent slot in the frame returned by
                      GetScalingInfo. For example, if the thumbnail is
                      10x10 and the extent is 100x100, a pen down at
                      position 3,5 in the thumbnail results in a call to
                      ScrollTo(30, 50).

DoneScrolling
myThumbnail:DoneScrolling()
Called following the scroll operation to allow any necessary clean-up to be
performed.

[p. 10-18]
protoThumbnailFloater
        This proto provides a convenient way to use a thumbnail. It follows the same
        basic conventions as the protoThumbnail, with the added benefit of being
        based on the protoFloatNGo proto so that it adjusts its size to reflect the
        aspect ratio of the image it contains. It is always as large as possible without
        getting any larger in either dimension than the original viewBounds.
        Furthermore, it adjusts its bounds so that only the edges farthest away from
        the parent’s closest edge move. In other words, if the floater is dragged to the
        top-left, the bottom-right corner moves, if it is at the bottom-right corner of
        the parent, only its top-left corner changes.

        ▲ WA R N I N G
        This proto should not be parent full-justified, as this will
        break the code that adjusts its size. ▲
        All of the slots are defined and used identically to the protoThumbnail,
        with the following additions that are used internally:
        maxW, maxH, ViewSetupFormScript

Functions and Methods
        This section describes drawing functions and methods. It contains the
        following topics:
        ■   Functions to handle bitmaps
        ■   Functions to handle hit-testing
        ■   Functions to handle creating shapes
        ■   Functions that operate on shapes
        ■   General utility functions

[p. 10-19]
Bitmap Functions
This section describes the bitmap functions and methods.

MakeBitmap
MakeBitmap(widthInPixels, heightInPixels, optionsFrame)
Returns a blank (white) bitmap shape of the specified size. The origin of the
bitmap returned is at (0,0); however, you can subsequently use the
OffsetShape function to modify the returned bitmap’s origin.
widthInPixels          Width of the bitmap shape.
heightInPixels         Height of the bitmap shape.
optionsFrame           An optional frame specifying additional characteristics
                       of the bitmap shape created by this method. It can
                       contain any of the slots specified here. If this frame is
                       not used, the value of the optionsFrame parameter must
                       be nil.
                       rowBytes      Specifies the number of bytes per row of
                                     the bitmap; use only for a data source that
                                     creates scan lines longer than the default
                                     value. An exMakeBitmapBadArgs
                                     exception is thrown if the value of
                                     rowBytes is not a multiple of 32 bits or is
                                     too narrow for the bitmap’s width as
                                     specified by the widthInPixels parameter.
                                     When no other value is specified, this slot
                                     has the default value
                                     BAND(widthInPixels + 31, -32) / 8.
                       resolution
                                     Specifies high- or low-resolution images.
                                     Like a pen size, the value of the
                                     resolution slot may be an array or a
                                     single value. If this value is an array, the
                                     elements of the array specify the x and y
                                     dimensions of the pixels comprising the
                                     bitmap. If this slot stores a single value, it

[p. 10-20]
specifies that the pixels are square, having
             equal values for their x and y dimensions.
             Applications that display or otherwise
             manipulate bitmap documents (for
             example, fax pages) need to use this slot
             to control scaling functionality. This slot’s
             default value is [72,72] when no other
             value is specified.
store        By specifying a store, the bitmap is
             created as a VBO (virtual binary object).
             To applications, VBOs appear to be
             NewtonScript binaries, but they are
             actually handled directly by the system,
             using automatic compression and
             decompression to allow these objects to be
             much larger than the available heap
             space. If you are going to create a bitmap,
             and you know that it will ultimately wind
             up in a soup on a particular store, you can
             increase the system efficiency by using
             this slot to specify the store on which to
             create the object.
             If this slot is nil, the NewtonScript heap
             is used, and the bitmap will not be a VBO.
             You need to limit the use of the
             NewtonScript heap to small bitmaps only.
          A throw occurs in the event the
          NewtonScript heap or store does not have
          enough space for the bitmap.
companderName
          When a VBO is written to the store, the
          system uses a compander, or
          compression-decompression utility. This
          slot is a string that represents the name of
          the compander to use when writing or
          reading this bitmap from the store.

[p. 10-21]
The default compander is
                                  TPixelMapCompander, which is efficient
                                  for monochrome images. During
                                  compression, the data is preprocessed by
                                  XORing scan lines. It is then passed on to
                                  the Lempel Ziv implementation contained
                                  in the ROM.
                                  You can supply your own compander as a
                                  protocol. If you don’t want to compress
                                  the data when written out to the store you
                                  would need to supply an appropriate
                                  protocol. If you are not writing to the
                                  store (default), then there is no
                                  compression, no VBO, and the data is
                                  written out to the frames heap.
                        companderData
                                  This slot is intended for optional
                                  arguments that would be passed to the
                                  compander. The default is nil.

DrawIntoBitmap
DrawIntoBitmap(shape, styleFrame, destBitmap)
Draws shapes into a bitmap in the same way that the DrawShape method
(page 10-35) draws shapes into a view. Drawing is clipped to the boundaries
of the destination bitmap.
shape                 Any of the shapes returned by the shape-creation
                      functions, or an array of such shapes intermixed with
                      optional style frames. If a style frame is included in the
                      shape array, the style frame applies to all subsequent
                      shapes in the array, until overridden by another style
                      frame.
styleFrame            A style frame as specified in the description of the
                      DrawShape method (page 10-35).
destBitmap            The bitmap in which drawing takes place.

[p. 10-22]
To perform offscreen buffering, your application’s ViewDrawScript
method can use the DrawIntoBitmap function to create a bitmap and then
draw that bitmap into the final onscreen view by sending the DrawShape
message to the view.

MungeBitmap
MungeBitmap(bitmap, operator, options)
Performs various bitmap operations such as rotating or flipping the bitmap.
These operations are destructive to the bitmap passed as an argument to this
function; the bitmap is modified in place and the modified bitmap shape is
returned.
bitmap                A bitmap shape on which this function operates. For
                      convenience, the bitmap shape is modified in place and
                      the modified bitmap shape is returned in this slot.
operator              A symbol specifying the bitmap modification to
                      perform; it may have any of the following values:
                      'flipHorizontal
                                 Flips the image bitwise horizontally
                                 (mirror image).
                      'flipVertical
                                 Flips the image bitwise vertically (mirror
                                 image).
                      'rotateLeft
                                 Rotates the image 90 degrees left.
                      'rotateRight
                                 Rotates the image 90 degrees right.
                      'rotate180
                                 Rotates the image 180 degrees; unlike
                                 'flipHorizontal, the image is not
                                 mirrored.
                      The 'flipDirection operators return a shape having the
                      same dimensions as the source bitmap; no view bounds
                      or other rectangles are changed.

[p. 10-23]
The 'rotateDirection operators, however, change the
                      dimensions of the object; therefore, they change the
                      returned bitmap’s bounds rectangle to reflect the new
                      size and shape.
                      If the source bitmap has been offset, the coordinates of
                      the upper-left corner of the returned object are the same
                      as those of the source bitmap and the coordinates of the
                      bottom-right corner of the returned bitmap are changed.
                      See the Newton Programmer’s Guide, Figure 13-11
                      (page 13-19) for an illustration of the relationships
                      between the coordinates of the source bitmap and those
                      of the returned bitmap.
options               The options frame contains slots for the support of
                      future munge operations. Only one slot is supported at
                      this time:
                      callBack      A callback function provided by you to
                                    allow display of the progress of the three
                                    rotation operations to the user. The
                                    munge operations call this function with
                                    an array argument, ranging from 0 to 100
                                    inclusive, representing the completion
                                    percentage of the rotation operation.

ViewIntoBitmap
view:ViewIntoBitmap( srcRect, destRect, destBitmap)
Writes a portion of the specified view into the specified bitmap. This function
always returns nil. This function does not provide a scaling capability,
although scaling can be accomplished by passing the destBitmap bitmap
returned by this method to the DrawIntoBitmap function as the value of its
shape parameter. See the Newton Programmer’s Guide, Figure 13-10
(page 13-19) for a graphical depiction of the relationships between the view
to be captured, the source rectangle, the destination bitmap, and the
destination rectangle.

[p. 10-24]
srcRect               The portion of the view that is to be captured, specified
                      as a rectangle in the local coordinate system of the
                      source view. A value of nil causes this function to use
                      the view bounds of the source view as the dimensions
                      of the source rectangle. The size of the source rectangle
                      is clipped to the intersection of destRect and the bounds
                      of the destination bitmap.
                      Because srcRect expects local coordinates, you may need
                      to call myview: localBox() to get correct coordinates
                      of srcRect if myView is justified relative to other views.
destRect              Defines the bounds of the portion of the bitmap into
                      which the image is drawn. A value of nil causes the
                      view bounds of srcRect to be used as the default value of
                      destRect. The bounds of destRect are clipped to stay
                      within the bounds of the destination bitmap.
destBitmap            The bitmap shape into which the captured view image
                      is written. You can use the MakeBitmap function to
                      create this shape.

Hit-Testing Functions
The following functions allow you to determine whether a point or stroke
lies within a specified shape.

HitShape
HitShape(shape, x, y)
Indicates whether the point described by the x and y coordinate parameters
lies within the shape.
x                     The x coordinate of the point to be tested, in local (view)
                      coordinates.
y                     The y coordinate of the point to be tested, in local (view)
                      coordinates.

[p. 10-25]
shape                 A shape returned by one of the routines that creates
                      shapes (such as MakeRect, MakeOval, MakeRegion,
                      MakePolygon, and so on.) You can specify an array of
                      shapes for shape, and in this case, each shape in the
                      array is hit-tested with the point. If a hit is found, the
                      function returns immediately and subsequent shapes in
                      the array are not tested.
When a single shape is passed to this function, it returns non-nil if the
specified point lies within the boundaries of the shape and nil if the
specified point does not lie within the boundaries of any shape passed to it.
For unclosed polygons, the result of this function is undefined. When passed
an array of shapes, this function returns an “array path” indicating the shape
within which the point lies. The “array path” is an array in which each
element represents an index into the nested array of shapes passed to
HitShape.

PtInPicture
PtInPicture(x, y, bitmap)
Returns non-nil if the point described by the x and y coordinates lies at a
black pixel. If no mask is defined for the specified bitmap, this function tests
whether the point lies within the bitmap itself. This function returns nil if
the point is outside the test area.
PtInPicture supports bitmaps loaded from resources using the
compile-time function GetPictAsBits or those created using MakeBitmap.
x                     The x coordinate of the point to be tested, in local (view)
                      coordinates.
y                     The y coordinate of the point to be tested, in local (view)
                      coordinates.
bitmap                The bitmap object associated with the mask to be tested.
Returns non-nil if the point described by the x and y coordinates lies within
the mask associated with the specified bitmap object. If no mask is defined
for the specified bitmap, this function tests whether the point lies within the
bitmap itself. This function returns nil if the point is outside the test area.

[p. 10-26]
Shape-Creation Functions
These global functions create shape objects which you can draw using the
DrawShape method.

MakeLine
MakeLine(x1, y1, x2, y2)
Creates and returns the specified line shape.
x1                    The x coordinate of the first point drawn.
y1                    The y coordinate of the first point drawn.
x2                    The x coordinate of the last point drawn.
y2                    The y coordinate of the last point drawn.

MakeRect
MakeRect(left, top, right, bottom)
Creates and returns the specified rectangle shape.
left                  The x coordinate of the top-left corner of the rectangle.
top                   The y coordinate of the top-left corner of the rectangle.
right                 The x-coordinate of the bottom-right corner of the
                      rectangle’s enclosing rectangle.
bottom                The y-coordinate of the bottom-right corner of the
                      rectangle’s enclosing rectangle.

Note
If a rectangle is drawn with four line calls, the bottom and
right sides of the rectangle will lie outside the bottom right
line coordinates by the amount of the pen width and
height. ◆

[p. 10-27]
MakeRoundRect
MakeRoundRect(left, top, right, bottom, diameter)
Creates and returns a rounded rectangle shape (a rectangle having rounded
corners).
left                  The x coordinate of the top-left corner of the rectangle.
top                   The y coordinate of the top-left corner of the rectangle.
right                 The x-coordinate of the bottom-right corner of the
                      rounded rectangle’s enclosing rectangle.
bottom                The y-coordinate of the bottom-right corner of the
                      rounded rectangle’s enclosing rectangle.
diameter              The curvature of the rectangle’s corners, specified as if a
                      circle of the given diameter, in pixels, were placed in
                      each of the rectangle’s corners.

Note
If a rectangle is drawn with four line calls, the bottom and
right sides of the rectangle will lie outside the bottom right
line coordinates by the amount of the pen width and
height. ◆

MakeOval
MakeOval(left, top, right, bottom)
Creates and returns an oval shape. The oval is drawn to fit just inside the
specified rectangle. If you specify a rectangle that is square, this method
draws a circle.
left                  The x coordinate of the top-left corner of the oval’s
                      enclosing rectangle.
top                   The y coordinate of the top-left corner of the oval’s
                      enclosing rectangle.
right                 The x-coordinate of the bottom-right corner of the oval’s
                      enclosing rectangle.

[p. 10-28]
bottom                The y-coordinate of the bottom-right corner of the oval’s
                      enclosing rectangle.

MakeWedge
MakeWedge(left, top, right, bottom, startAngle, arcAngle)
Draws an arc as a part of an oval that fits just within the specified rectangle.
If you draw the wedge with no fill, you see just the arc line. If you draw the
shape with a visible fill pattern, you see a solid wedge shape.
left                  The x coordinate of the top-left corner of the arc’s
                      enclosing rectangle.
top                   The y coordinate of the top-left corner of the arc’s
                      enclosing rectangle.
right                 The x coordinate of the bottom-right corner of the
                      wedge’s enclosing rectangle.
bottom                The y coordinate of the bottom-right corner of the
                      wedge’s enclosing rectangle.
startAngle            The angle at which the arc begins, in positive
                      (clockwise) or negative (counterclockwise) degree
                      values.
arcAngle              The angle through which the arc extends, in positive
                      (clockwise) or negative (counterclockwise) degree
                      values.
The angles are given in positive or negative degrees; a positive angle goes
clockwise, while a negative angle goes counterclockwise. Zero degrees is at
12 o’clock high, 90 (or -270) is at 3 o’clock, 180 (or -180) is at 6 o’clock, and
270 (or -90) is at 9 o'clock. Other angles are measured relative to the enclosing
rectangle: a line from the center of the rectangle through its top-right corner
is 45 degrees, even if the rectangle isn’t square; a line through the
bottom-right corner is at 135 degrees, and so on.

[p. 10-29]
Figure 10-2      Angles for arcs and wedges

MakePolygon
MakePolygon(pointArray)
Creates and returns the specified polygon graphic object.
pointArray             An array of x and y coordinate pairs specifying the
                       vertices of the polygon.

MakeShape
MakeShape(object)
Creates and returns a shape based on object. MakeShape may return a shape
that is smaller in size than what you would get if you did the equivalent
capture of a view into a bitmap with ViewIntoBitmap.
Object                 The following kinds of shapes are created, depending
                       on what kind of object is passed in object:
                       rectangle     You can pass in a bounds frame
                                     describing a rectangle. A bounds frame
                                     has the following slots: left, top,
                                     right, bottom. A rectangle shape is
                                     created and returned.
                       points        You can pass in the value stored in the
                                     points slot in a view of class
                                     clPolygonView. This is a binary data
                                     structure that has a class of

[p. 10-30]
'polygonShape and contains data
                                    describing a polygon shape.
                                    A polygon shape is created and returned.

                      Note
                      This option is intended to create a shape from data you
                      retrieve from a clPolygonView. However, you can
                      manually create the points data structure by using the
                      ArrayToPoints routine. ◆
                      bitmap        You can pass in a bitmap frame object. A
                                    bitmap shape is created and returned. You
                                    can use the compile-time function
                                    GetPictAsBits to create a bitmap from
                                    a PICT resource; for more information,
                                    see Newton Toolkit User's Guide.
                      picture       You can pass in a picture. A picture shape
                                    is created and returned.
                      view          You can pass in a view. A picture shape is
                                    created and returned.

MakeRegion
MakeRegion(shapeArray)
Creates and returns a region of arbitrary size, shape, and complexity. You
define a region by defining its boundary with other shape-drawing
functions. The boundary can be any set of lines and shapes (even including
other regions) forming one or more closed loops. A region can be concave or
convex, can consist of one connected area or many separate areas.
shapeArray            An array of shapes returned by any of the
                      shape-making functions described in this section.

MakePict
MakePict(shapeArray, styleFrame)
Creates and returns a picture shape that is made by recording a sequence of
drawing operations. This groups several drawn shapes into a single

[p. 10-31]
graphical entity which is easier, smaller, and faster to use in subsequent
drawing operations than drawing each shape individually every time.
This function works exactly like the DrawShape method except that the
shapes are not drawn on the screen, but are instead drawn into a picture
shape object that is returned.
shapeArray            An array of shapes to draw using the characteristics
                      specified in styleFrame. The shapes can be any of those
                      returned by the shape-creation functions, and the shape
                      array can include other style frames intermixed with the
                      shapes. If a style frame is included in the shape array, it
                      applies to all subsequent shapes in the array, until
                      overridden by another style frame.
styleFrame            A frame having one or more of the slots “Style Frame”
                      (page 10-1). If this frame is nil, the default values are
                      used. If any single slot is not provided, the default value
                      for that slot is used.

MakeText
MakeText(string, left, top, right, bottom)
Creates and returns a text shape drawn within the specified rectangle. The
font used for the text is specified as the value of a slot in the style frame.
MakeText can create only one line of text at a time.
string                The text string to be drawn.
left                  The x coordinate of the top-left corner of the text’s
                      enclosing rectangle.
top                   The y coordinate of the top-left corner of the text’s
                      enclosing rectangle.
right                 The x coordinate of the bottom-right corner of the text’s
                      enclosing rectangle.
bottom                The y coordinate of the bottom-right corner of the text’s
                      enclosing rectangle.

[p. 10-32]
When drawn, the baseline of the text is placed at the bottom of the rectangle
you specify as an argument to the DrawShape method. The text is clipped
horizontally to the nearest letter boundary within the rectangle, but it is not
clipped vertically. The text is aligned to the left, right, or center of the
rectangle you specify, as controlled by the justification slot in the style
frame associated with the text shape.

MakeTextLines
MakeTextLines(string, bounds, lineheight, font)
Creates and returns a text shape drawn within the specified rectangle. The
text shapes are made and wrapped in relation to the dimensions of the
bounds frame specified by the value of the box parameter. Words are scanned
in until the end of a line is reached, as determined by the width of box. The
location of the next line is determined by the value of lineheight. Text shapes
are made until either the string terminates or the limits of the box are
reached. In the event that the first word on a line is longer than the width of
the box, a partial word is made on the line.
string                The text string to be drawn.
bounds                The dimension of the bounds frame.
lineheight            The location of the next text line to be drawn, in pixels,
                      before the current line.
font                  The the font used to draw the text.

TextBox
TextBox(text, fontFrame, bounds)
Draws text on the screen without using shapes or creating a view for the
drawing. You generally use this call during a ViewDrawScript.
text                  The string to draw.

[p. 10-33]
fontFrame             A frame contains both a font specification and,
                      optionally, a justification.
                      The format is:

                      {
                          font: <font-spec>,
                          justification: <justification>
                      }
                      font-spec can be a font frame or an integer
                                specification.
                      justification
                                a slot that is either:
                                ['left|'center|'right]. If the slot is
                                not present or the slot is nil, it defaults to
                                'left.
bounds                The bounds frame in which to draw.
TextBox is used for single-font text or single-font text with ink; that is, you
can pass it a rich string. Multi-style text must be drawn differently, usually
with a clParagraphView.
Unlike MakeText, which can only be used for a single line of text TextBox
wraps the text within specified box. Also, unlike MakeText, it doesn't
consume frames heap space, because no shape object is created.

Note
The bounds are in local coordinates of the view that makes
the TextBox call. See the text sample code on this subject
for an example. ◆

Shape Operation Functions and Methods
These methods and global functions operate on shapes returned from the
shape-creation functions described in the previous section.
You also can do hit-testing on shapes using the HitShape method
(page 10-24).

[p. 10-34]
GetShapeInfo
GetShapeInfo(shape)
Returns a frame containing information about certain kinds of graphics
shapes.
shape                 Any of the shapes returned by the shape-creation
                      functions, or an array of such shapes intermixed with
                      optional style frames. If a style frame is included in the
                      shape array, it applies to all subsequent shapes in the
                      array, until overridden by another style frame.
For all shapes, the returned frame contains a bounds slot. For text shapes,
the returned frame additionally contains a text slot; modifying this string
does not affect the text shape. For bitmaps created using MakeBitmap, the
frame contains the following slots.

▲ WA R N I N G
Do not rely on GetShapeInfo or the following slots for
shape created by other applications, images stored in the
Newton ROM, images created with functions other than
MakeBitmap, or images with a depth other than 1. ▲
bits                  The binary object containing bitmap data. The bitmap
                      data can be manipulated at run time (or copied for
                      non-Newton use) using the other slots in the return
                      value of GetShapeInfo to interpret the bitmap binary
                      object: scanOffset, bitBounds, and rowBytes.
bitsBounds            The size of the bitmap itself, expressed as the
                      boundaries of a rectangle having a (0,0) origin.
bounds                The boundaries of the scaled and offset bitmap.
depth                 An integer expressing the number of bits per pixel.
                      Newton 2.0 OS currently supports only the value 1. See
                      MakeBitmap (page 10-19) for storage details.
resolution            An integer specifying the resolution of the bitmap,
                      expressed in dots per inch. For example, the built-in fax

[p. 10-35]
viewer application uses this slot to store the resolution
                              of the fax image.
        rowBytes              An integer specifying the number of bytes per
                              horizontal row in the bitmap image.
        scanOffset            An offset into the bits slots that specifies where
                              bitmap image data begins, expressed as the number of
                              bytes from the beginning of the bitmap.
        store                 The store on which a virtual binary object’s soup
                              resides. The value of this slot is nil for shapes that are
                              in the NewtonScript heap. See “MakeBitmap”
                              (page 10-19) for storage details.
        The following code example shows how the first bit of an image created with
        MakeBitmap (with depth equal to 1) can be obtained:

bitmapInfo := GetShapeInfo(theBitmap);
firstByte := ExtractByte(bitmapInfo.bits, bitmapInfo.scanOffset);
firstBit := firstByte >> 7; // 1 or 0, representing on or off.

       Note that rowBytes will always be 32-bit aligned. For example, a bitmap
       with depth equal to 1 with a bitBounds slot having a width of 33 pixels,
       rowBytes will be 8 to indicate 8-byte offsets per horizontal line and 31 bits
       of unused data at the end of every horizontal line.

        DrawShape
        view:DrawShape (shape, styleFrame)
        Draws the specified shape (or shapes) in the view using the characteristics
        specified in styleFrame.
        shape                 Any of the shapes returned by the shape-creation
                              functions, or an array of such shapes intermixed with
                              optional style frames. If a style frame is included in the
                              shape array, it applies to all subsequent shapes in the
                              array, until overridden by another style frame.

[p. 10-36]
styleFrame            A frame having one or more of the slots listed in “Style
                      Frame” (page 10-1). If this frame is nil, the default
                      values are used. If any single slot is not provided, the
                      default value for that slot is used.
Note that style frame values don’t apply to drawing shapes that are pictures;
they are drawn as is. When drawing bitmaps, only the transferMode slot
is used; the other slots in the style frame don’t apply.

OffsetShape
OffsetShape (shape, deltaH, deltaV)
Returns the shape with its bounds offset from the original bounds as
specified.
shape                 The shape to be offset.
deltaH                The horizontal amount by which to offset the specified
                      shape from its original bounds.
deltaV                The vertical amount by which to offset the specified
                      shape from its original bounds.
You can specify an array of shapes for shape in which case each shape in the
array will be offset. This function is destructive to the shape you pass it; that
is, it modifies and returns that shape.

ScaleShape
ScaleShape (shape, srcRect, dstRect)
Enlarges or reduces one or more shapes from the size specified by the
rectangle srcRect to the size specified by the rectangle dstRect and returns the
scaled shape(s). This function is destructive to the shape argument; that is, it
modifies and returns its value.
shape                 A shape or array of shapes to be scaled.
srcRect               A view bounds frame defining a rectangle that encloses
                      the shape at its original size. The frame has the slots
                      left, top, right, bottom. If this frame is nil, the

[p. 10-37]
shape’s original bounds are used as the source
                      rectangle, effectively scaling the shape from its current
                      size to the size of the destination rectangle.
dstRect               A view bounds frame defining a rectangle that encloses
                      the shape at its modified size. The frame has the slots
                      left, top, right, bottom.

Note
If the widths and heights of the source and destination
rectangles are not proportionate, the returned shape is
distorted to fit exactly within the destination rectangle, even
if this means that the width and height of the shape are
scaled unequally. ◆

ShapeBounds
ShapeBounds (shape)
shape                 A shape or array of shapes.
Returns a bounds frame describing the rectangle that encloses the shape. The
bounds frame has the following slots: left, top, right, bottom. You can
specify an array of shapes for shape, and in this case, this function returns the
rectangle that encloses the entire group of shapes.

InvertRect
view:InvertRect(left, top, right, bottom)
Inverts the specified rectangle in the current view. It is important to send this
message to a particular view so that the inversion display can be clipped
properly.
left, top             Defines the left-top corner of the rectangle, relative to
                      the local view.
right, bottom         Defines the right-bottom corner of the rectangle, relative
                      to the local view.

[p. 10-38]
InsetRect
InsetRect(rect, deltax, deltay)
Shrinks or expands the rectangle you specify with the rect frame: the left and
right sides are moved in by the amount you specify in the deltax parameter;
the top and bottom are moved toward the center by the amount you specify
in the deltay parameter. If the value you pass in deltax or deltay is negative,
the appropriate pair of sides is moved outward instead of inward. The effect
is to alter the size by 2*deltax horizontally and 2*deltay vertically, with the
rectangle remaining centered in the same place in the coordinate pair.
aBounds               The bounds of the rectangle to alter.
deltax                The horizontal distance to move the left and right sides
                      in toward or outward from the center of the rectangle.
deltay                The vertical distance to move the top and bottom sides
                      in toward or outward from the center of the rectangle.

IsPtInRect
IsPtInRect(x, y, bounds)
Checks to see if the point specified by x and y is in the bounds of the
rectangle. Returns non-nil if the point (x, y) is inside bounds. Otherwise, it
returns nil.
bounds                The bounds of the rectangle to check.
x                     The horizontal distance to check.
y                     The vertical distance to check.

FitToBox
FitToBox(sourceBox, boundingBox, justify)
Makes a box fit into another box while maintaining the source box’s original
aspect ratio and justifying that resulting box to boundingBox’s original aspect
ratio, and justifying that resulting box to boundingBox according to the justify
parameter. The result is a bounds rectangle.

[p. 10-39]
sourceBox             The bounds rectangle you’re trying to fit into
                      boundingBox.
boundingBox           The area you have to display in, that is, the local box of
                      a view.
justify               An integer encoded the same way as a viewJustify
                      slot.
The constants vjCenterH, vjLeftH, vjRightH, vjCenterV, vjTopV, and
vjBottomV are supported.

OffsetRect
OffsetRect(rect, deltaX, deltaY)
Returns a bounds frame that is rect moved to the right by deltaX and down
by deltaY.
rect                  The size of the rectangle and location where you want it
                      to appear.
deltaX                How much to offset the horizontal coordinates in the
                      frame.
deltaY                How much to offset the vertical coordinates in the frame.

SectRect
SectRect(rect1, rect2)
Returns a bounds frame that is the intersection of rect1 and rect2. For
example, if you pass rect1 and rect2, you get a result frame similar to {
left: 15, top: 25, right: 100, bottom: 50 }. If rect1 and rect2
do not intersect, an empty bounds frame is returned, for example:

rect1 := SetBounds(0, 0, 50, 50)
      rect2 := SetBounds(100, 100, 150, 150)
      sect := sectRect(rect1, rect2)
      {left: 0, top: 0, right: 0, bottom: 0}
rect1 and rect2       The rectangles of which to find the intersection.

[p. 10-40]
UnionRect
UnionRect(rect1, rect2)
Returns a bounds frame that is determined by the smallest rectangle that
encloses both rect1 and rect2. If rect1 is nil, a bounds frame with the same
coordinates as rect2 is returned.
rect1                 A bounds frame describing the first rectangle.
rect2                 A bounds frame describing the second rectangle.

RectsOverlap
RectsOverlap(rect1, rect2)
Checks to see if there is an overlap between two specified rectangles. Returns
non-nil if the two rectangles overlap, otherwise it returns nil.
rect1                 A bounds frame describing the first rectangle.
rect2                 A bounds frame describing the second rectangle.

Utility Functions
This section describes additional drawing functions and methods.

DoDrawing
view:DoDrawing(drawMethodSym, parameters)
Ensures that any drawing done by the drawMethodSym method does not
overwrite other obscuring views (such as floating views that may be partially
obscuring the view in which this method draws). Using the DoDrawing
method is the preferred way to draw objects other than in a view’s
ViewDrawScript method.
DoDrawing sets the clipping according to the setting of the vClipping flag
for the specified view, invokes the view’s drawMethodSym method, and
restores clipping to what it was before the drawMethodSym method was
called. DoDrawing passes through the return value of the method called.

[p. 10-41]
drawMethodSym         Quoted symbol specifying the method that performs
                      drawing operations; for example, to indicate use of the
                      DrawShape method, pass the symbol 'DrawShape as
                      the value of this parameter.
parameters            An array of parameters to pass to the drawMethodSym
                      method. Set the value of this argument to nil if the
                      drawMethodSym method accepts no arguments.

Note
If the view’s vClipping flag is not set, drawing is not
clipped to the view’s bounds but to the view bounds of the
hierarchically closest parent view having its vClipping
flag set. ◆

CopyBits
view:CopyBits(picture, x, y, mode)
Draws a bitmap in the specified location in the view using the specified
transfer mode.
picture               A reference to the bitmap object to be drawn. You can
                      use the compile-time function GetPictAsBits to
                      create a bitmap from a PICT resource; for more
                      information, see the Newton Toolkit User's Guide.
x                     The x coordinate of the top-left corner of the bitmap.
y                     The y coordinate of the top-left corner of the bitmap.
mode                  One of the standard drawing transfer modes:
                      modeCopy, modeOr, modeXor, modeBic,
                      modeNotCopy, modeNotOr, modeNotXor,
                      modeNotBic. If you pass nil for mode, the default,
                      modeCopy, is used. These constants are described in
                      “viewTransferMode Constants” (page 2-13).

[p. 10-42]
Note
CopyBits uses the bitmap’s bounds slot to scale the
bitmap. So, by changing the bounds of a bitmap (or more
likely, a clone of a bitmap), you can perform scaling. ◆

DrawXBitmap
DrawXBitmap(bounds,picture,index,mode)
Draws a bitmap extracted from the specified portion of a larger bitmap
composed of a horizontal row of equal width bitmaps.
bounds                The size of the bitmap and the location in which it is to
                      be drawn in the current view.
picture               A reference to the bitmap object to be drawn. You can
                      use the compile-time function GetPictAsBits to
                      create a bitmap from a PICT resource; for more
                      information, see Newton Toolkit User's Guide.
index                 The index in the bitmap resource of the particular
                      bitmap that is to be drawn.
mode                  One of the standard drawing transfer modes:
                      modeCopy, modeOr, modeXor, modeBic,
                      modeNotCopy, modeNotOr, modeNotXor,
                      modeNotBic. These constants are described in
                      “viewTransferMode Constants” (page 2-13).
The width of each row in the picture bitmap is assumed to be the width as
specified in the bounds parameter; thus, if you specify a width of 20 pixels
and an index of 2, the chunk of picture beginning at pixel 40 and extending
horizontally through pixel 59 will be extracted and drawn:

[p. 10-43]
Figure 10-3      Row width of picture bitmap

IsPrimShape
IsPrimShape(shape)
Returns non-nil if the object passed in is a primitive shape (not an array of
shapes). Because a shape can have many different internal structures, this
procedure is the only way to reliably verify that an object is a shape. If the
object is not a shape, this function returns nil.
shape                  Any shape returned by one of the shape-creation
                       functions.

Note
This object fails on an array of shapes—it returns non-nil
only if the object is a single shape. ◆

LockScreen
view:LockScreen(lock)
Prevents the screen from updating, or reverses the effect of a previous call to
the LockScreen method.
lock                   A Boolean value; when set to true, the screen is locked
                       and no updates can occur. To unlock the screen, call the
                       LockScreen method again with lock set to nil.
                       Normally, all drawing occurs in off-screen memory and
                       the system periodically updates the screen bits from the
                       off-screen memory. This function prevents the copying

[p. 10-44]
of bits to update the screen. This allows you to make
                      drawing calls, or erase and redraw things without an
                      accompanying flicker if the screen happens to update
                      during your drawing sequence. When you finish
                      drawing, call LockScreen(nil) to unlock the screen.
Here’s how you would typically use LockScreen:

...
:LockScreen(TRUE);
:DoDrawing(myDrawFnSym, nil)
:LockScreen(nil);
...

Note
The system automatically calls LockScreen before sending
a view the ViewDrawScript message, and unlocks the
screen afterwards. Therefore, you don’t have to call
LockScreen in your ViewDrawScript method, but only
when you want to draw at some other time. ◆

PointsToArray
PointsToArray(polygonShape)
Converts the points data in a polygon shape between the binary data
structure in the shape view and an array. Returns an array defining the
polygon.
polygonShape          A binary object of the class 'polygonShape (from the
                      points slot of a clPolygonView).
The first element in the returned array is an integer identifying the shape
type). The second element in the array is the number of points. Beginning
with the third array element, the remainder of the array consists of
coordinate pairs describing the points. The third element contains the x
coordinate of the first polygon point and the fourth element contains the y
coordinate, and so on. Coordinates are relative to the top-left corner (0, 0) of
the clPolygonView.

[p. 10-45]
Here is an example of an array returned from a rectangle shape:

[11, 5, 0, 0, 0, 29, 40, 29, 40, 0, 0, 0]
The first element, 11, describes the array as a rectangle; the second element,
5, indicates that there are five points in the shape; and the remaining
elements describe the five points—(0, 0), (0, 29), (29, 40), (40, 0), and (0, 0).

ArrayToPoints
ArrayToPoints(pointsArray)
Converts an array of points to a binary object of the class 'polygonShape
(as found in the points slot of a clPolygonView). The binary object is
returned. The shape type (element 1 of the array) can be either 4 for a closed
polygon (the ending point is the same as the starting point) and 5 if it is an
open polygon (different starting and ending points).
pointsArray           An array of points in the same format as returned by
                      PointsToArray.
