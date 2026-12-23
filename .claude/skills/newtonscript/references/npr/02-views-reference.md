# Newton Programmer's Reference 2.0, Chapter 2: Views Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 2-1]
This chapter describes the constants, functions, and methods used by the
        view system interface.

Constants
        The following sections contain descriptions of the constants used in the view
        interface:
        ■   view class constants
        ■   viewFlags constants
        ■   viewJustify constants
        ■   viewFormat constants
        ■   viewTransferMode constants
        ■   viewEffect constants

[p. 2-2]
View Class Constants
The view class constants are listed and described in Table 2-1.

Table 2-1       View class constants

Constant                   Value       Description
clView                     74          The base view class. This class is used for
                                       a generic view that has no special
                                       characteristics. A view of this class is
                                       generally a container view that encloses
                                       other more specialized views. Such a
                                       high-level view would include global
                                       data and methods shared by its child
                                       views. See Chapter 2, “Getting Started,”
                                       in the Newton Programmer’s Guide for
                                       more information.
clPictureView              76          Used for pictures. See Chapter 13,
                                       “Drawing and Graphics,” in the Newton
                                       Programmer’s Guide for more information.
clEditView                 77          Used for editing views that can accept
                                       both text and graphic user input. This
                                       view class typically has child views that
                                       are of class clParagraphView and
                                       clPolygonView. See Chapter 8, “Text
                                       and Ink Input and Display,” in the
                                       Newton Programmer’s Guide for more
                                       information.
clParagraphView            81          A static or editable text view. When text is
                                       recognized, it is displayed in one of these
                                       views. Text is grouped into paragraphs so
                                       that many words can be shown in a single
                                       paragraph view. See Chapter 8, “Text and
                                       Ink Input and Display,” in the Newton
                                       Programmer’s Guide for more information.

[p. 2-3]
Table 2-1       View class constants (continued)

Constant                   Value      Description
clPolygonView              82         A graphic view used in an edit view.
                                      When a shape is recognized, it is
                                      displayed in one of these graphic views.
                                      See Chapter 13, “Drawing and Graphics,”
                                      in the Newton Programmer’s Guide for
                                      more information.
clKeyboardView             79         Used to define keyboard-like arrays of
                                      buttons that can be tapped. No other
                                      forms of input recognition are available.
                                      See Chapter 8, “Text and Ink Input and
                                      Display,” in the Newton Programmer’s
                                      Guide for more information.
clMonthView                80         Used to define a calendar view of a
                                      month that lets the user select a date
                                      range. See Chapter 6, “Pickers, Pop-up
                                      Views, and Overviews,” in the Newton
                                      Programmer’s Guide for more information.
clRemoteView               88         Used for a view that displays another
                                      view as its contents. This can be used to
                                      show a page preview of a full-page view,
                                      for example. This view provides the
                                      scaling necessary to display the entire
                                      remote view. See Chapter 13, “Drawing
                                      and Graphics,” in the Newton
                                      Programmer’s Guide for more information.
clPickView                 91         Used to display a list from which you can
                                      pick an item. The list can display both
                                      text and graphic items. This view class is
                                      supported through the protoPicker
                                      view proto. See Chapter 6, “Pickers,
                                      Pop-up Views, and Overviews,” in the
                                      Newton Programmer’s Guide for more
                                      information.

[p. 2-4]
Table 2-1       View class constants (continued)

           Constant                   Value      Description
           clGaugeView                92         Used to define a gauge-like view that can
                                                 display a visual sliding bar indicator. The
                                                 view can be read-only or changeable.
                                                 With a changeable view, the user can drag
                                                 the indicator to a new position. See
                                                 Chapter 7, “Controls and Other Protos,”
                                                 in the Newton Programmer’s Guide for
                                                 more information.
           clOutline                  105        Used for a text outline with expandable
                                                 headings that have indented subheadings.
                                                 The user can tap headings to expand and
                                                 collapse them and to choose items. See
                                                 Chapter 7, “Controls and Other Protos,”
                                                 in the Newton Programmer’s Guide for more
                                                 information.

           viewFlags Constants
           The viewFlags constants are listed and described in Table 2-2. Several
           additional constants can be specified in the viewFlags slot that control
           what kinds of pen input (taps, strokes, words, letters, numbers, and so on)
           are recognized and handled by the view. These other constants are described
           in “Text and Ink Input and Display Reference” (page 7-1).

           Table 2-2       viewFlags constants

Constant               Value            Description
vVisible               1                The view is visible. (Don’t set this flag for your
                                        application base view, because you don’t want it
                                        to be shown until the user taps its icon in the
                                        Extras Drawer.) If you Show, Hide, Open, Close,
                                        or Toggle a view, this flag is changed in the view
                                        by the system to reflect the current state of the
                                        view.

[p. 2-5]
Table 2-2        viewFlags constants (continued)

Constant                Value            Description
vApplication            4                Identifies a view that should receive scrolling and
                                         other high-level events. For example, when the
                                         user taps the scroll arrows, the system searches all
                                         views to find the frontmost view that has this bit
                                         set, and then sends the scroll event to that view.
                                         Generally, this flag is set for the application base
                                         view. Views with this flag set can be found with
                                         the special view symbols 'viewFrontMost or
                                         'viewFrontMostApp.
vCalculateBounds        8                The view bounds are not fixed, but are
                                         recalculated and will grow if the user enters more
                                         information than the view can hold. Used by
                                         views of the class clParagraphView and
                                         clPolygonView only, and only when they are
                                         enclosed in a view of the class clEditView.
vClipping               32               The view’s contents, including child views, are
                                         clipped to its bounds when it is drawn. Note that
                                         the base view of all applications is automatically
                                         clipped, whether or not this flag is set.
vFloating               64               The view is a floating view; that is, it floats above
                                         its non-vFloating sibling views. A view without
                                         this flag will never come in front of a floating
                                         sibling view.
vReadOnly               2                The view cannot be changed, but it can be scaled
                                         or distorted. It is read-only.
vWriteProtected         128              The same as vReadOnly, except that this flag
                                         propagates automatically to all of the view’s child
                                         views. Additionally, scaling and distortion of the
                                         view are not allowed.

[p. 2-6]
Table 2-2        viewFlags constants (continued)

Constant                     Value           Description
vNoScripts                  134217728        Prevents the system from sending in the view any
                                             of the system messages described
                                             “Application–Defined Methods” (page 2-65)
                                             (except for the ViewChangedScript, and
                                             ViewSetupFormScript messages, which are
                                             still sent). Setting this flag speeds up the
                                             processing for a view if it has no application-
                                             defined handling methods, because the system
                                             won’t bother trying to send it messages. This flag
                                             is set internally for views of the classes
                                             clParagraphView, clPicutureView, and
                                             clPolygonView that are created dynamically as
                                             the user writes in a clEditView.
vClickable                  512              Allows the view to receive pen input. The system
                                             sends the ViewClickScript message to the
                                             view once for each pen tap (click) that occurs
                                             within the view. See to “Text and Ink Input and
                                             Display” (page 8-1) in the Newton Programmer’s
                                             Guide for more information.
vNoFlags                    0                There are no flag attributes for the view.

                viewJustify Constants
                The constants used for the viewJustify slot are listed and described in
                Table 2-3.

                Table 2-3        viewJustify constants

Constant                     Value            Description
Horizontal alignment of view contents
vjLeftH                      0                Left alignment (default).
vjCenterH                    2                Center alignment (default for clPictureView
                                              only).

[p. 2-7]
Table 2-3         viewJustify constants (continued)

Constant                       Value              Description
vjRightH                       1                 Right alignment.
vjFullH                        3                 Stretches the view contents to fill the entire view
                                                 width.

Vertical alignment of view contents1
vjTopV                         0                 Top alignment (default).
vjCenterV                      4                 Center alignment (default for clPictureView
                                                 only).
vjBottomV                      8                 Bottom alignment.
vjFullV                        12                For views of the clPictureView class only;
                                                 stretches the picture to fill the entire view height.

Horizontal alignment of the view relative to its parent or sibling view2
vjParentLeftH                  0                 The left and right view bounds are relative to the
                                                 parent’s left side (default).
vjParentCenterH                16                The difference between the left and right view
                                                 bounds is used as the width of the view. If you
                                                 specify zero for left, the view is centered in the
                                                 parent view. If you specify any other number for
                                                 left, the view is offset by that much from a centered
                                                 position (for example, specifying left = 10 and
                                                 right = width+10 offsets the view 10 pixels to the
                                                 right from a centered position).
vjParentRightH                 32                The left and right view bounds are relative to the
                                                 parent’s right side, and will usually be negative.
vjParentFullH                  48                The left bounds value is used as an offset from the
                                                 left edge of the parent and the right bounds value
                                                 as an offset from the right edge of the parent (for
                                                 example, specifying left = 10 and right = -10 leaves
                                                 a 10-pixel margin on each side).
vjSiblingNoH                   0                 (Default) Do not use sibling horizontal alignment.

[p. 2-8]
Table 2-3          viewJustify constants (continued)

Constant                        Value             Description
vjSiblingLeftH                  2048              The left and right view bounds are relative to the
                                                  sibling’s left side.
vjSiblingCenterH                512               The difference between the left and right view
                                                  bounds is used as the width of the view. If you
                                                  specify zero for left, the view is centered in relation
                                                  to the sibling view. If you specify any other number
                                                  for left, the view is offset by that much from a
                                                  centered position (for example, specifying left = 10
                                                  and right = width+10 offsets the view 10 pixels to
                                                  the right from a centered position).
vjSiblingRightH                 1024              The left and right view bounds are relative to the
                                                  sibling’s right side.
vjSiblingFullH                  1536              The left bounds value is used as an offset from the
                                                  left edge of the sibling and the right bounds value
                                                  as an offset from the right edge of the sibling (for
                                                  example, specifying left = 10 and right = -10
                                                  indents the view 10 pixels on each side relative to
                                                  its sibling).

Vertical alignment of the view relative to its parent or sibling view3
vjParentTopV                    0                 The top and bottom view bounds are relative to the
                                                  parent’s top side (default).
vjParentCenterV                 64                The difference between the top and bottom view
                                                  bounds is used as the height of the view. If you
                                                  specify zero for top, the view is centered in the
                                                  parent view. If you specify any other number for
                                                  top, the view is offset by that much from a centered
                                                  position (for example, specifying top = -10 and
                                                  bottom = height-10 offsets the view 10 pixels above
                                                  a centered position).
vjParentBottomV                 128               The top and bottom view bounds are relative to the
                                                  parent’s bottom side.

[p. 2-9]
Table 2-3         viewJustify constants (continued)

Constant                       Value            Description
vjParentFullV                  192              The top bounds value is used as an offset from the
                                                top edge of the parent and the bottom bounds
                                                value as an offset from the bottom edge of the
                                                parent (for example, specifying top = 10 and
                                                bottom = -10 leaves a 10-pixel margin on both the
                                                top and the bottom).
vjSiblingNoV                   0                (Default) Do not use sibling vertical alignment.
vjSiblingTopV                  16384            The top and bottom view bounds are relative to the
                                                sibling’s top side.
vjSiblingCenterV               4096             The difference between the top and bottom view
                                                bounds is used as the height of the view. If you
                                                specify zero for top, the view is centered in relation
                                                to the sibling view. If you specify any other number
                                                for top, the view is offset by that much from a
                                                centered position (for example, specifying top = -10
                                                and bottom = height-10 offsets the view 10 pixels
                                                above a centered position).
vjSiblingBottomV               8192             The top and bottom view bounds are relative to the
                                                sibling’s bottom side.
vjSiblingFullV                 12288            The top bounds value is used as an offset from the
                                                top edge of the sibling and the bottom bounds
                                                value as an offset from the bottom edge of the
                                                sibling (for example, specifying top = 10 and
                                                bottom = -10 indents the view 10 pixels on both the
                                                top and the bottom sides relative to its sibling).

Text limits
noLineLimits                   0                (Default) No limits, text wraps to next line.
oneLineOnly                    8388608          Allows only a single line of text, with no wrapping.
oneWordOnly                    16777216         Allows only a single word. (If the user writes
                                                another word, it replaces the first.)

Indicate that a bounds value is a ratio
vjNoRatio                      0                (Default) Do not use proportional alignment.

[p. 2-10]
Table 2-3         viewJustify constants (continued)

Constant                           Value               Description
vjLeftRatio                        67108864            The value of the slot viewBounds.left is
                                                       interpreted as a percentage of the width of the
                                                       parent or sibling view to which this view is
                                                       horizontally justified.
vjRightRatio                       134217728           The value of the slot viewBounds.right is
                                                       interpreted as a percentage of the width of the
                                                       parent or sibling view to which this view is
                                                       horizontally justified.
vjTopRatio                         268435456           The value of the slot viewBounds.top is
                                                       interpreted as a percentage of the height of the
                                                       parent or sibling view to which this view is
                                                       vertically justified.
vjBottomRatio                      -536870912          The value of the slot viewBounds.bottom is
                                                       interpreted as a percentage of the height of the
                                                       parent or sibling view to which this view is
                                                       vertically justified.
vjParentAnchored                   256                 The view is anchored at its location in its parent
                                                       view, even if the origin of the parent view is
                                                       changed. Other sibling views will be offset, but not
                                                       child views with this flag set.
1 For views of the clParagraphView class, the vertical alignment constants vjTopV, vjCenterV,
  and vjBottomV apply only to paragraphs that also have the oneLineOnly viewJustify flag set.
2 If you are applying horizontal sibling-relative alignment and the view is the first child, it is positioned
  according to the horizontal parent-relative alignment setting.
3 If you are applying vertical sibling-relative alignment and the view is the first child, it is positioned
  according to the vertical parent-relative alignment setting.

[p. 2-11]
viewFormat Constants
                  The constants used for the viewFormat slot are listed and described in
                  Table 2-4.

                  Table 2-4        viewFormat constants

Constant                   Value           Description
vfNone                     0               There are no format attributes set for the view
                                           (default).

View fill color
vfFillWhite                1               Fill view with white.
vfFillLtGray               2               Fill view with light gray.
vfFillGray                 3               Fill view with gray.
vfFillDkGray               4               Fill view with dark gray.
vfFillBlack                5               Fill view with black.
vfFillCustom               14              Fill the view with the custom pattern specified in the
                                           viewFillPattern slot.

View frame color
vfFrameWhite               16              White frame.
vfFrameLtGray              32              Light gray frame.
vfFrameGray                48              Gray frame.
vfFrameDkGray              64              Dark gray frame.
vfFrameBlack               80              Black frame.
vfFrameMatte               240             Thick gray frame bordered by a black frame, giving a
                                           matte effect.

[p. 2-12]
Table 2-4        viewFormat constants (continued)

Constant                 Value           Description
vfFrameDragger           208             Similar effect to vfFrameMatte, except that
                                         vfFrameDragger includes a small control nub in the
                                         top portion of the frame at the center. This nub
                                         indicates that the user can tap there and drag the view
                                         around.
vfFrameCustom            224             Use the custom frame pattern specified in the
                                         viewFramePattern slot.

View frame thickness
vfPen(pixels)            pixels *        Sets the frame width; pixels specifies the pen thickness
                         256             in pixels, from 0 through 15. (Note that this is a
                                         compile-time only function.)

View frame roundedness
vfRound(pixels)          pixels *        Sets the corner radius for a rounded frame. pixels
                         16777216        specifies the corner radius in pixels, from 0 through
                                         15. (Note that this is a compile-time only function.)

View frame inset
vfInset(pixels)          pixels *        Sets the inset style for the frame; that is, the amount of
                         65536           white space (in pixels) between the view bounds and
                                         the frame. pixels specifies the inset, from 0 through 3.
                                         (Note that this is a compile-time only function.)

View shadow style
vfShadow(pixels)         pixels *        Sets the shadow style for the view; pixels specifies the
                         262144          thickness of the shadow in pixels that is shown on the
                                         bottom and right sides of the view frame. Specify a
                                         number from 0 through 3. (Note that this is a
                                         compile-time only function.)

View line style (for clEditView and clParagraphView view classes only)
vfLinesWhite             4096            Draw horizontal lines in white.

[p. 2-13]
Table 2-4        viewFormat constants (continued)

Constant            Value            Description
vfLinesLtGray       8192             Draw widely dotted horizontal lines.
vfLinesGray         12288            Draw dotted horizontal lines.
vfLinesDkGray       16384            Draw dashed horizontal lines.
vfLinesBlack        20480            Draw solid black horizontal lines.
vfLinesCustom       57344            Use the custom line pattern specified in the
                                     viewLinePattern slot.

           viewTransferMode Constants
           The constants that you can specify for the viewTransferMode slot are
           listed and described in Table 2-5.

           Table 2-5        viewTransferMode constants

           Constant              Value      Description
           modeCopy              0          Replaces the pixels in the destination with the
                                            pixels in the source, “painting” over the screen
                                            without regard for what’s already there.
           modeOr                1          Replaces screen pixels under the black part of
                                            the source image with black pixels. Screen
                                            pixels under the white part of the source image
                                            are unchanged.
           modeXor               2          Inverts screen pixels under the black part of
                                            the source image. Screen pixels under the
                                            white part of the source image are unchanged.
           modeBic               3          Erases screen pixels under the black part of the
                                            source image, making them all white. Screen
                                            pixels under the white part of the source image
                                            are unchanged.

[p. 2-14]
Table 2-5        viewTransferMode constants (continued)

             Constant               Value      Description
             modeNotCopy            4          Replaces screen pixels under the black part of
                                               the source image with white pixels. Screen
                                               pixels under the white part of the source image
                                               are made black.
             modeNotOr              5          Screen pixels under the black part of the source
                                               image are unchanged. Screen pixels under the
                                               white part of the source image are made black.
             modeNotXor             6          Screen pixels under the black part of the source
                                               image are unchanged. Screen pixels under the
                                               white part of the source image are inverted.
             modeNotBic             7          Screen pixels under the black part of the source
                                               image are unchanged. Screen pixels under the
                                               white part of the source image are made white.
             modeMask               8          This is a special transfer mode used for
                                               drawing views of the clPictureView class
                                               only. It causes the picture mask image to be
                                               erased first and then the picture bit image is
                                               drawn over it using the modeOr transfer mode.

             viewEffect Constants
             Table 2-6 lists all of the constants that you can use in the viewEffect slot to
             create custom animation effects.

             Table 2-6        viewEffect constants

Constant                 Integer Value      Description
fxSteps(x)               (x-1)*             Sets the number of steps (x) that the animation
                         2097152            should take to complete. Specify an integer from 1
                                            to 15.

[p. 2-15]
Table 2-6          viewEffect constants (continued)

Constant                Integer Value      Description
fxStepTime(x)           x*33554432         Sets the amount of time (x) to take for each
                                           animation step, in ticks. There are 60 ticks per
                                           second, or 16.6 milliseconds per tick. Specify an
                                           integer from 0 to 15.
fxColumns(x)            x-1                Sets the number (x) of columns in which to divide
                                           the view for animation purposes.
fxRows(x)               (x-1)*32           Sets the number (x) of rows in which to divide the
                                           view for animation purposes.
fxMoveH                 65536              Indicates that you want the animation to include
                                           horizontal movement. (Note that you can also
                                           specify fxMoveV.)
fxHStartPhase           1024               If specified, indicates that you want the first
                                           column to begin moving towards the left. If not
                                           specified, the first column begins moving towards
                                           the right. This flag can be used only if fxMoveH is
                                           specified.
fxColAltHPhase          4096               If specified, the direction of horizontal movement
                                           alternates for each column in the view. If not
                                           specified, all columns move in the same direction
                                           (left or right) as the first column. This flag can be
                                           used only if fxMoveH is specified.
fxRowAltHPhase          16384              If specified, the direction of horizontal movement
                                           alternates for each row in the view. If not specified,
                                           all rows move in the same direction (left or right)
                                           as the first row. This flag can be used only if
                                           fxMoveH is specified.
fxMoveV                 131072             Indicates that you want the animation to include
                                           vertical movement. (Note that you can also specify
                                           fxMoveH.)
fxVStartPhase           2048               If specified, indicates that you want the first row to
                                           begin moving upwards. If not specified, the first
                                           row begins moving downwards. This flag can be
                                           used only if fxMoveV is specified.

[p. 2-16]
Table 2-6          viewEffect constants (continued)

Constant               Integer Value      Description
fxColAltVPhase         8192               If specified, the direction of vertical movement
                                          alternates for each column in the view. If not
                                          specified, all columns move in the same direction
                                          (up or down) as the first column. This flag can be
                                          used only if fxMoveV is specified.
fxRowAltVPhase         32768              If specified, the direction of vertical movement
                                          alternates for each row in the view. If not specified,
                                          all rows move in the same direction (up or down)
                                          as the first row. This flag can be used only if
                                          fxMoveV is specified.
fxLeft                 66560              Indicates that motion should be towards the left.
                                          (This flag is the same as specifying
                                          fxHStartPhase+fxMoveH.)
fxRight                65536              Indicates that motion should be towards the right.
                                          (This flag is the same as specifying fxMoveH and
                                          not specifying fxHStartPhase.)
fxUp                   133120             Indicates that motion should be towards the top.
                                          (This flag is the same as specifying
                                          fxVStartPhase+fxMoveV.)
fxDown                 131072             Indicates that motion should be towards the
                                          bottom. (This flag is the same as specifying
                                          fxMoveV and not specifying fxVStartPhase.)
fxRevealLine           262144             If specified, causes a line to be drawn at the
                                          edge(s) from which the animation is being
                                          revealed. For some types of animation, this setting
                                          improves the effect.
fxWipe                 524288             If specified, causes the view to be revealed in place
                                          rather than actually moved into place. In other
                                          words, the view is revealed just like a window is
                                          revealed by rolling a shade away. Without this
                                          flag, the view is actually moved into place.

[p. 2-17]
Table 2-6        viewEffect constants (continued)

Constant                 Integer Value    Description
fxFromEdge               1048576          If specified, causes the animation to begin at the
                                          edge of the screen, ending up at the ultimate view
                                          location. Without this flag, the entire animation
                                          occurs within the bounds of the view being
                                          animated.

fxCheckerboardEffect
                         155879           Reveals a view using a checkerboard effect, where
                                          adjoining squares move in opposite (up and
                                          down) directions.

fxBarnDoorOpenEffect
                         627713           Reveals a view from center towards left and right
                                          edges, like a barn door opening where the view is
                                          the inside of the barn.

fxBarnDoorCloseEffect
                         626689           Reveals a view from left and right edges towards
                                          the center, like a barn door closing where the view
                                          is painted on the doors.

fxVenetianBlindsEffect
                         131296           Reveals a view so that it appears behind venetian
                                          blinds that open.
fxIrisOpenEffect
                         1023009          Changes the size of an invisible “aperture”
                                          covering the view, revealing an ever-increasing
                                          portion of the full-size view as the aperture opens.
fxIrisCloseEffect
                         986145           Like fxIrisOpenEffect, but decreases the size
                                          of an invisible “aperture” covering the view, as the
                                          aperture closes.

[p. 2-18]
Table 2-6        viewEffect constants (continued)

Constant               Integer Value    Description
fxPopDownEffect
                       393216           Reveals a view as it slides down from its top
                                        boundary.
fxDrawerEffect         133120           Reveals a view as it slides up from its bottom
                                        boundary.

fxZoomOpenEffect
                       236577           Expands the image of the view from a point in the
                                        center until it fills the screen; that is, the entire
                                        view appears to grow from a point in the center of
                                        the screen.
fxZoomCloseEffect
                       199713           Opposite of fxZoomOpenEffect. This value
                                        shrinks the image of the view from a point in the
                                        center until it disappears or closes on the screen.
fxZoomVerticalEffect
                       165920           The view expands out from a horizontal line in the
                                        center of its bounds. The top half moves upward
                                        and lower half moves downward.

Functions and Methods
           The following sections describe view functions and methods.

           Getting References to Views
           The following sections describe the functions and methods used to get
           references to views.

[p. 2-19]
ChildViewFrames
view:ChildViewFrames()
Returns an array of views that correspond to the child views of the view to
which this message is sent. The views are returned in the same order they
appear in the view hierarchy, from back to front. The most recently opened
views (which appear on top of the hierarchy) will be later in the list. Views
with the vFloating flag will be located at the end of the array.

IMPORTANT
Use this method to get to the child views of a view. If you
just reference the viewChildren or stepChildren slots
in the view, you get references to the child templates, not the
views. Of course, you can also directly reference any
declared child view. ▲

Parent
view:Parent()
Returns the parent view of the view to which this message is sent. This is the
recommended method of getting a reference to a view’s parent view, rather
than directly referencing the _parent slot.

GetRoot
GetRoot()
Returns the system root view.
All applications are normally declared in the root view under their
application symbol. This means there is a slot in the root view whose name is
the application symbol and whose value is that view. You can use this code
to test if an application is open:

GetRoot().applicationSymbol.viewCObject;
If the application is open, this function returns a non-nil value; otherwise,
nil is returned. This reference is always present as long as a view is open, and
nil when a view is closed.

[p. 2-20]
GetView
GetView(symbol)
Returns the first view found that corresponds to the specified symbol. If no
view is found, nil is returned.
symbol                A symbol identifiying a view template you want to get.
                      Besides a view template name, you can pass in the
                      following special symbols (which are evaluated at run
                      time):
■   'viewFrontMost, to return the frontmost view on the screen that has the
    vApplication flag set in its viewFlags slot.
■   'viewFrontMostApp, to return the frontmost view on the screen that
    has the vApplication flag set in its viewFlags slot, but not including
    floating views (those with vFloating set in their viewFlags slot).
■   'viewFrontKey, to return the view on the screen that accepts keys (there
    can be only one view that is the key receiver) See “Text and Ink Input and
    Display” (page 8-1) in the Newton Programmer’s Guide for more
    information on key receivers.

Displaying, Hiding, and Redrawing Views
The methods and functions described in the following subsections describe
how to display, hide, and redraw views.

Open
view:Open()
Creates the graphic representation of the view. This method then plays the
“show” sound (stored in the showsound slot), brings the view to the front,
and shows it and all of its child views.
The view receives the following system messages: ViewSetupFormScript,
ViewSetupChildrenScript, ViewSetupDoneScript,
ViewShowScript, and ViewDrawScript. Note that these same system
messages (except for ViewShowScript) are sent to all visible child views of

[p. 2-21]
the view as they are created and shown as well. For information about these
system messages, refer to “Application–Defined Methods” (page 2-65).
This method always returns true.
Note that this message must be sent to a view, not to a template. To ensure
that a view exists for the template, you must have declared it. For details on
declaring a view, see “View Instantiation” (page 3-26) in Newton
Programmer’s Guide.
You can use this code to test if a view is open:

view.viewCObject;
If the view is open, this code returns a non-nil value; otherwise, nil is
returned. This reference is always present as long as a view is open, and is
always nil when a view is closed.

Close
view:Close()
Closes the specified view. This means that if the view is currently visible, this
method plays the “hide” sound (stored in the hidesound slot), calls
ViewHideScript, hides the view and all of its child views, calls
ViewQuitScript, and then deletes the view from memory. This method
always returns non-nil.
Note that if the view is hidden (it was opened and then sent the Hide
message), and you send it the Close message, it will be closed. This is
because the view is still considered open even when it is hidden. You won’t
see anything change on the screen since the view is already not visible, but
the view will be deleted from memory. Also, in this case, the “hide” sound is
not played and the ViewHideScript message is not sent.
If the view has already been closed, nothing happens.
If the view is a declared view, the view memory object is not deleted as a
result of the Close message, as long as the view it is declared in is still open.
Only the graphic representation of the view is deleted. If you want to reopen
the view, send it an Open or a Toggle message.

[p. 2-22]
Note
If you need to close a view from a method within the view
itself, you may want to send the Close message using the
function AddDeferredCall so that the Close message is
delayed until after the currently executing method finishes.
For example, you could use code like this:

begin
local me := self;
AddDeferredCall (func() me:close(), '[]);
end
 ◆

Toggle
view:Toggle()
If the view is currently closed, this method performs the same operations as
if the view had been sent the Open message.
If the view is currently open, this method performs the same operations as if
the view had been sent the Close message.
Note that if the view is hidden (it was opened and then sent the Hide
message), and you send it the Toggle message, it will be closed. This is
because the view is still considered open even when it is hidden. You won’t
see anything change on the screen since the view is already invisible, but the
view will be deleted from memory. Also, in this case, the “hide” sound is not
played.
Toggle returns non-nil if the view is to be opened, or nil if the view is to
be closed, as a result of calling this method.
Note that this message must be sent to a view, not to a template. To ensure
that a view exists for the template, you must have declared it. For details on
declaring a view, see “View Instantiation” (page 3-26) in Newton
Programmer’s Guide.

[p. 2-23]
Note that Toggle actually creates and destroys view objects (like Open and
Close), while Show and Hide simply make existing views visible or
invisible.

Show
view:Show()
If the view is currently hidden, this method plays the “show” sound (stored
in the showsound slot), brings the view to the front, shows it and all of its
visible child views, and calls the ViewShowScript. Note that you must
specify a view. The return value is unspecified.
You can use this method only if the view has previously been opened (you
have sent it the Open or Toggle message) and then hidden (you have sent it
the Hide message).
Even though all children of the view being shown are also shown, the child
views are not sent the ViewShowScript message. This message is sent only
to the view on which you use the Show method directly.

Hide
view:Hide()
If the view is currently shown, this method plays the “hide” sound (stored in
the hidesound slot), calls the ViewHideScript, and hides the view and all
of its child views. The return values is unspecified.
Even though all children of the view being hidden are also hidden, the child
views are not sent the ViewHideScript message. This message is sent only
to the view on which you use the Hide method directly.
To show the view again, send it the Show message.
Note that when a view is hidden, the view in memory is not destroyed. All
that actually happens is the bits are removed from the screen. The view is
still considered open. This allows fast performance when the view is
subsequently shown again.

[p. 2-24]
Dirty
view:Dirty()
Marks the view as needing redrawing. The view (and its visible child views)
will be redrawn the next time the system idle task is executed. This method
always returns non-nil.
The system tries to handle redrawing only the parts of the view hierarchy
that have been dirtied, but it has a limited cache of update nodes (places in
the view hierarchy where it starts drawing from). If you dirty several views,
the update nodes may merge by remembering a common ancestor of two
dirty views and starting the redrawing from there when the time comes to
update. To flush out the updates, call RefreshViews, which sometimes
may be more efficient since the update is more precise.
When a view is redrawn as a result of the Dirty method, the system does
not necessarily reread all of the slots in the view. For example, slots
describing the view contents are not read—the contents are assumed to have
not changed. If you were to directly change the text slot of a
clParagraphView and then send it the Dirty message, you would not see
the text in the view change.
Usually, you want a view to redraw with its new contents, if the contents
change. To do this, use the global function SetValue (page 2-25) to change
the contents of slots in the view. The SetValue function causes the system
to reread the changed slots in the view before it is redrawn, and it
automatically dirties the view so you don’t have to send it the Dirty
message.
If you change the bounds of a view directly, Dirty does not cause the view
to be redrawn with new bounds. To do that, send the view the SyncView
(page 2-26) message.

OffsetView
view:OffsetView( dx, dy )
Offsets a view by dx horizontally and dy vertically. The return values is
unspecified.

[p. 2-25]
dx                    The x coordinate of amount you want to offset the view.
dy                    The y coordinate of amount you want to offset the view.
OffsetView does the redraw faster and more easily than SetOrigin.
OffsetView changes where a view is within its parent, SetOrigin
changes the locatin of the children/contents of a view.

RefreshViews
RefreshViews()
Redraws all views immediately, if they need to be updated. This function
always returns non-nil.

SetValue
SetValue(view, slotSymbol, value)
Sets the value of a slot in a view. The view is flagged as dirty, so it will be
redrawn using the new information.
view                  The view in which you want to change a slot value.
slotSymbol            A symbol naming the slot whose value you want to
                      change. Note that you must specify a symbol (quoted
                      identifier), for example, 'mySlot.
value                 The new value of the slot.
This function always returns nil.
You can pass in the following special symbols (which are evaluated at run
time) for the view parameter:
■    'viewFrontMost, to indicate the frontmost view on the screen that has
     the vApplication flag set in its viewFlags slot.
■    'viewFrontMostApp, to indicate the frontmost view on the screen that
     has the vApplication flag set in its viewFlags slot, but not including
     floating views (those with vFloating set in their viewFlags slot).
■    'viewFrontKey, to indicate the view on the screen that accepts keys
     (there can be only one view that is the key receiver).

[p. 2-26]
As expected, the view is redrawn immediately with its new settings if you
set the value of one of the following slots: viewBounds, viewFormat,
viewJustify, viewFont, viewFlags. Additionally, for these slots, the
effect is as if you had sent the SyncView message to the view, including
calling the ViewSetupFormScript method (see the SyncView method,
next).
If the view exists, any dependent views (see the TieViews function on
(page 2-55)) are notified, and the ViewChangedScript message is sent to
the view.
If you specify a slot that does not exist in the view, the slot is created in the
view.

Note
SetValue now changes the recognition behavior of a view
at run time by setting new recognition flags in the
viewFlags slot. The new recognition behavior takes effect
immediately following the SetValue call. See the 1.0
Newton Programmer’s Guide for details on this call’s previous
behavior. ◆

SyncView
view:SyncView()
Redraws a view after you change its viewBounds slot. Before the view is
redrawn with new bounds, the ViewSetupFormScript message is sent to
the view. SyncView always returns true.

MoveBehind
viewToMove:MoveBehind(view)
Moves a view behind another view, redrawing the screen as appropriate.
view                  The view identified by viewToMove is moved behind
                      this view. If the view parameter is nil, viewToMove is
                      brought to the front.

[p. 2-27]
If the view is a floating view (has the vFloating viewFlags bit set), it can
be moved behind only another floating sibling view, because floating views
cannot appear behind nonfloating views.
The return value of this method is undefined.

Dynamically Adding Views
The following functions are useful for creating and removing views at run
time.

AddStepView
AddStepView(parentView, childTemplate)
Dynamically instantiates a new view based on the specified child template
and adds it to the parent’s stepChildren array. You must send the Dirty
message to the new view or to its parent view to cause the new view to be
drawn. See “Using the AddStepView Function” (page 3-35) in Newton
Programmer’s Guide for information on using this function.
parentView           The parent view to which you want to add the new
                     view.
childTemplate        A template describing the new view you want to add.
This function returns the view if it was successfully created; otherwise, nil
is returned.
You can pass in the following special symbols (which are evaluated at run
time) for the parentView parameter:
■   'viewFrontMost, to indicate the frontmost view on the screen that has
    the vApplication flag set in its viewFlags slot.
■   'viewFrontMostApp, to indicate the frontmost view on the screen that
    has the vApplication flag set in its viewFlags slot, but not including
    floating views (those with vFloating set in their viewFlags slot).
■   'viewFrontKey, to indicate the view on the screen that accepts keys
    (there can be only one view that is the key receiver).

[p. 2-28]
Because this function adds an item to the parent’s stepChildren array, you
must ensure that the array is in RAM, or AddStepView will fail. You can use
this code:

if not HasSlot(parentView, 'stepChildren) then
   parentView.stepChildren := Clone(parentView.stepChildren);

The if statement checks if the stepChildren slot already exists in the
parent view (in RAM). If it does not, it is copied out of the template in your
package into RAM.
Note that you can add an invisible view; that is, one with its vVisible flag
not set. You might want to do this if you want the view to show itself with an
effect. First add it invisibly, then send it the Show message. (If you just add it
as a visible view, any view effect you specify is not done when it is first
displayed.)

RemoveStepView
RemoveStepView(parentView, childView)
Removes a child view from its parent view. The child view is closed, if visible.
parentView            The parent view from which you want to remove the
                      child view.
childView             The child view you want to remove.
This function always returns nil.
You can pass in the following special symbols (which are evaluated at run
time) for either the parentView or childView parameters:
■   'viewFrontMost, to indicate the frontmost view on the screen that has
    the vApplication flag set in its viewFlags slot.
■   'viewFrontMostApp, to indicate the frontmost view on the screen that
    has the vApplication flag set in its viewFlags slot, but not including
    floating views (those with vFloating set in their viewFlags slot).
■   'viewFrontKey, to indicate the view on the screen that accepts keys
    (there can be only one view that is the key receiver).

[p. 2-29]
If the specified child view is a root-level view (a child of the root view), this
function plays the “hide” sound (stored in the hidesound slot in the view),
sends the view a ViewHideScript message, sends the view a
ViewQuitScript message, and hides the view (and all of its child views).
If the specified child view is not a child of the root view, the same operations
occur, except that the hide sound is not played and the ViewHideScript
message is not sent.

Note
This function removes the view template from the
stepChildren array of the parent view. You do not need to
remove the template yourself. For a description of how this
function worked in the previous release, see “Views” in the
1.0 Newton Programmer’s Guide. ◆

AddView
AddView(parentView, childTemplate)
Dynamically instantiates a new view based on the specified child template
and adds it to the parent’s viewChildren array. You must send the Dirty
message to the new view or to its parent view to cause the new view to be
drawn.
parentView            The parent view to which you want to add the new
                      view.
childTemplate         A template describing the new view you want to add.
This function returns the view if it was successfully created; otherwise, it
returns nil.
You can pass in the following special symbols (which are evaluated at run
time) for the parentView parameter:
■   'viewFrontMost, to indicate the frontmost view on the screen that has
    the vApplication flag set in its viewFlags slot.
■   'viewFrontMostApp, to indicate the frontmost view on the screen that
    has the vApplication flag set in its viewFlags slot, but not including
    floating views (those with vFloating set in their viewFlags slot).

[p. 2-30]
■   'viewFrontKey, to indicate the view on the screen that accepts keys
    (there can be only one view that is the key receiver).
Because this function adds an item to the parent’s viewChildren array, you
must ensure that the array is in RAM, or AddStepView will fail. You can use
this code:

if not HasSlot(parentView, 'viewChildren) then
   parentView.viewChildren := Clone(parentView.viewChildren);

The if statement checks if the viewChildren slot already exists in the
parent view (in RAM). If it does not, it is copied out of the template in your
package into RAM.
Note that you can add an invisible view; that is, one with its vVisible flag
not set. You might do this if you want the view to show itself with an effect.
First add it invisibly, then send it the Show message. (If you just add it as a
visible view, any view effect you specify is not done when it is first
displayed.)

RemoveView
RemoveView(parentView, childView)
Removes a child view from its parent view. The child view is closed, if visible.
parentView           The parent view from which you want to remove the
                     child view.
childTemplate        The child view you want to remove.
This function always returns nil.
You can pass in the following special symbols (which are evaluated at run
time) for the either the parentView or childView parameters:
■   'viewFrontMost, to indicate the frontmost view on the screen that has
    the vApplication flag set in its viewFlags slot.
■   'viewFrontMostApp, to indicate the frontmost view on the screen that
    has the vApplication flag set in its viewFlags slot, but not including
    floating views (those with vFloating set in their viewFlags slot).

[p. 2-31]
■   'viewFrontKey, to indicate the view on the screen that accepts keys
    (there can be only one view that is the key receiver).
If the specified child view is a root-level view (a child of the root view), this
function plays the “hide” sound (stored in the hidesound slot in the view),
sends the view a ViewHideScript message, sends the view a
ViewQuitScript message, and hides the view (and all of its child views).
If the specified child view is not a child of the root view, the same operations
occur, except that the hide sound is not played and the ViewHideScript
message is not sent.

BuildContext
BuildContext(template)
Dynamically instantiates a new view based on the specified template and
adds it to the root view.
template              A template describing the new view you want to add.
This function returns the view that it creates.
To display the newly created view, send it the Open message. The viewFlags
slot must not have the vVisible flag set. It’s best if you don’t set the
vVisible flag in the template; that way you can display the view with a
simple Open message, and this also allows any view effect you specify to be
done when the view is first shown.
The parent of the new view is set to the root view. The template is not added
to the viewChildren or stepChildren array of any view. The _proto
slot of the new view is set to the template that it was created from.

Making Modal Views
The following methods are used to make modal views.

[p. 2-32]
AsyncConfirm
AsyncConfirm(confirmMessage, buttonList, fn)
This method creates and displays a slip that the user must dismiss before
continuing. The slip is created at a deferred time, so the call to
AsyncConfirm returns immediately, allowing the currently executing
NewtonScript code to finish. AsyncConfirm’s return value is unspecified.
confirmMessage       A string to be displayed to the user.
buttonList           A symbol ('okCancel, 'yesNo), an array of strings,
                     for example ["Three", "Two", "One"], or an array
                     of frames; each frame has two slots, 'value and
                     'text. The slot 'text holds the value for the button, a
                     string. The slot 'value holds the result that tapping the
                     button generates.
                     If a symbol was passed, the result is non-nil for the
                     “OK” and “Yes” buttons, and nil for the “Cancel” and
                     “No” buttons. If an array of strings was passed, the
                     result is the index into the array of the item that was
                     chosen. If an array of frames was passed, the result is
                     the contents of the value slot for the item that was
                     chosen.
fn                   A closure to be called when the slip is dismissed. It is
                     passed as one argument, the value of the button tapped.

ModalConfirm
ModalConfirm(confirmMessage, buttonList)
This method creates and displays a slip that returns the result of the user’s
choice. Because this method causes a new task to be spawned, it is less
efficient and takes more system overhead, so you should use
AsyncConfirm in most cases.

[p. 2-33]
For example:

if ModalConfirm("Do you want to erase?", 'okCancel) then
     ...
confirmMessage      A string to be displayed to the user.
buttonList          See AsyncConfirm for a list of symbols and arrays that
                    you can pass in for the buttonList.

FilterDialog
view:FilterDialog()
This method opens a view and returns true immediately after opening.
FilterDialog is the same as Open except that the view is modal. This
means that all taps outside the modal view are ignored while the modal view
is open. The modal state is exited when the modal view is closed.
FilterDialog is preferred over ModalDialog as it does not spawn a new
task when it is used.
Like Open, the FilterDialog method creates the graphic representation of
the view. It then plays the “show” sound (stored in the showsound slot),
brings the view to the front, and shows it (and all of its child views). The
view receives the following system messages: ViewSetupFormScript,
ViewSetupChildrenScript, ViewSetupDoneScript,
ViewDrawScript, and ViewShowScript. For information about these
system messages, refer to “Application–Defined Methods” (page 2-65).
Note that the FilterDialog message must be sent to a view, not to a
template. To ensure that a view exists for the template, you must have
declared it. For details on declaring a view, see “View Instantiation”
(page 3-26) in Newton Programmer’s Guide..

ModalDialog
view:ModalDialog()
This method is the same as FilterDialog, except that it spawns a separate
OS task and doesn’t return until after the dialog is closed.

[p. 2-34]
This method always returns true.

Note
ModalDialog will not work correctly if it is sent to a
non-root child. ◆

Setting the Bounds of Views
The following functions and view methods calculate and return a
viewBounds frame.

RelBounds
RelBounds(left, top, width, height)
Returns a bounds frame, if you know the top-left coordinate and the width
and height of the view. This function calculates the right and bottom values
and returns a bounds frame. The value returned can be used for the value of
the viewBounds slot in a template.
left                 The left coordinate of the view.
top                  The top coordinate of the view.
width                The width of the view.
height               The height of the view.

SetBounds
SetBounds(left, top, right, bottom)
Returns a bounds frame when supplied with the four bounds values. The
value returned can be used for the value of the viewBounds slot in a
template.
left                 The left coordinate of the view.
top                  The top coordinate of the view.
right                The right coordinate of the view.
bottom               The bottom coordinate of the view.

[p. 2-35]
GlobalBox
view:GlobalBox()
Returns the rectangle, in global coordinates, of the specified view. The
rectangle is returned as a bounds frame. If a valid view is not found, this
method throws an exception.

Note
If called from the ViewSetupFormScript method,
GlobalBox gets the viewBounds and viewJustify slots
from the view, calculates the effects of the sibling and parent
alignment on the view bounds, and then returns the
resulting bounds frame in global coordinates. ◆

GlobalOuterBox
view:GlobalOuterBox()
Returns the rectangle, in global coordinates, of the specified view, including
any frame that is drawn around the view. The rectangle is returned as a
bounds frame. If a valid view is not found, this method returns nil.
This method is just like GlobalBox, except that GlobalOuterBox includes
the frame around the view.

Note
If called from the ViewSetupFormScript method,
GlobalOuterBox gets the viewBounds and
viewJustify slots from the view, calculates the effects of
the sibling and parent alignment on the view bounds, and
then returns the resulting bounds frame in global
coordinates. ◆

[p. 2-36]
LocalBox
view:LocalBox()
Returns a viewBounds frame containing the view bounds relative to the
view itself. That is, the top-left coordinates are both zero, the right coordinate
is the width of the view, and the bottom coordinate is the height of the view.
If a valid view is not found, this method throws an exception.

Note
If called from the ViewSetupFormScript method,
LocalBox gets the viewBounds and viewJustify slots
from the view, calculates the effects of the sibling and parent
alignment on the view bounds, and then returns the
resulting bounds frame in local coordinates. ◆

DirtyBox
view:DirtyBox(boundsFrame)
Marks a portion of a view (or views) as needing redrawing. The view (and its
visible child views) is redrawn the next time the system idle task is executed.
boundsFrame           A bounds frame describing the area of the screen to be
                      dirtied, in global coordinates.
The return value of this method is undefined.
This method may save screen update time if only a portion of a view needs
redrawing, rather than the whole view.
You can use the DirtyBox method anywhere you would use the Dirty
method.

GetDrawBox
view:GetDrawBox()
Returns the bounds of the area on the screen that needs redrawing (the area
marked as dirty). The dirty area is always non-nil. This method returns a
bounds frame containing global coordinates.

[p. 2-37]
Note
GetDrawBox will provide meaningful results only when
called from ViewDrawScript. ◆

ButtonBounds
ButtonBounds(width)
Returns a viewBounds frame when supplied with the width of a button to
be placed in the status bar. You can use this return value for the value of the
button viewBounds slot.
width                 The width of the button to place in the status bar.
For the first button you place in the status bar, specify the width as a
negative number. For example, if you want the button to be 30 pixels wide,
specify -30. This signals that this is the first button, and the bounds are
calculated to place it at a standard offset (36 pixels) from the left side of the
status bar.
For subsequent buttons that you place in the same status bar, specify the
width as a positive number. For subsequent buttons, you must also use the
viewJustify flag vjSiblingRightH.

Note
This function is available in the Newton Toolkit
development environment at compile time only. It is not
available at run time. ◆

StdButtonWidth
StdButtonWidth(str)
Returns the button size necessary to fit a string of specified text.
str                   A string that contains the button name.
This function internally calls StrFontWidth.

[p. 2-38]
PictBounds
PictBounds(name, left, top)
Returns a viewBounds frame for views containing pictures. This function
opens the picture resource, finds the width and height of the picture, and
returns the proper bounds frame. The value returned is used for the value of
the viewBounds slot in a template.
name                 A string that is the name of a PICT resource.
left                 The left coordinate of the view.
top                  The top coordinate of the view.

Note
This function is available in the Newton Toolkit
development environment at compile time only. It is not
available at run time. ◆

Animating Views
There are four view methods that perform special animation effects on views.

Effect
view:Effect(effect, offScreen, sound, methodName, methodParameters)
Posts a message to the specified view to redraw it with an animation.
However, the system does not actually do the animation until after it calls
the method that you specify, in which you can do any operations required
before the animation is done. For example, you might want to animate a
view as you change its contents.
effect               Specifies an animation effect. You can specify any of the
                     effect constants that are used in the viewEffect slot
                     (see “Opening and Closing Animation Effects”
                     (page 3-23) in Newton Progammer’s Guide).
offScreen            Specifies whether or not the view should appear to
                     animate off or onto the screen. Specify non-nil to make

[p. 2-39]
the animation appear as if the view is moving off the
                    screen (for example, closing). Specify nil to make the
                    animation appear as if the view is moving onto the
                    screen (for example, opening).
sound               A sound frame containing a sound that you want
                    played concurrently with the animation. (If you don’t
                    want a sound, specify nil.)
methodName          This method changes the state of your view (the two
                    states that the effect transitions between). You must
                    specify a symbol (for example, 'myScript). Do not
                    change the state of your view before calling Effect.
                    This method must be accessible from the view to which
                    the Effect message is sent; that is, this method must
                    reside in that view or be accessible from that view
                    through inheritance.
methodParameters    An array of parameters that are passed to your method.
The Effect method always returns nil.
Here is an example using this method:

aView := {...
doEffect: func()
   begin
   view1:Effect(fxZoomVerticalEffect, nil, ROM_plunk,
               'effectScript,[]);
   end,
...}

view1 := {...
text: "",
effectScript: func()
   begin
   SetValue(view1, 'text, "This is a paragraph view...");

[p. 2-40]
end,
...}

SlideEffect
view:SlideEffect(contentOffset, viewOffset, sound, methodName,
methodParameters)
Posts a message to the specified view to perform a vertical sliding animation
on it. However, the system does not actually do the animation until after it
calls the method that you specify, in which you must do any operations that
change the state of your view.
contentOffset       The number of pixels to animate the view contents
                    scrolling in a vertical direction. A positive number
                    makes the view contents appear to move downwards. A
                    negative number makes the view contents appear to
                    move upwards. Note that only the bits on the screen are
                    moved; the location of the actual view data is not
                    affected.
viewOffset          The number of pixels to animate the whole view
                    moving up or down on the screen. Specify a positive
                    number to make the view appear to move up on the
                    screen. To make the view appear to move down, specify
                    a negative number.
                    If you don’t want to make the view appear to move, but
                    just want to scroll its contents, specify zero.
sound               A sound frame containing a sound that you want
                    played concurrently with the animation. (If you don’t
                    want a sound, specify nil.)
methodName          The method that you want called before the animation
                    occurs. You must specify a symbol (for example,
                    'myScript). This method must be accessible from the
                    view to which the SlideEffect message is sent; that

[p. 2-41]
is, this method must reside in that view or be accessible
                      from that view through inheritance.
methodParameters      An array of parameters that are passed to your method.
The SlideEffect method always returns nil.
Note that this method does not actually change the bounds of the view or the
position of its contents. The bits are moved on the screen, but that is all that
occurs.
If you want to change the bounds or the position of the contents, you must
do so in the method that you supply, appropriately to correspond to the
visual effect that you specified in this call.
To animate a view scrolling in place, without changing its size, specify a
positive or negative contentOffset and zero for viewOffset (for example, -50, 0).
To slide a view up from the bottom, showing more of it, but keeping the data
that was near the top still near the top, specify a negative contentOffset and a
viewOffset that is the same as contentOffset, but positive (for example, -50, 50).
To shrink the view back down, specify a positive contentOffset and a negative
viewOffset (for example, 50, -50).
Here is an example of this method:

aView := {...
slideUp: func()
   begin
   local amount := 100;
   view1:SlideEffect(-amount, amount, ROM_flip,
                     'myEffect, ['up, amount]);
   end,
slideDown: func()
   begin
   local amount := 100;
   view1:SlideEffect(amount, -amount, ROM_flip,
                     'myEffect, ['down, -amount]);
   end,
...}

[p. 2-42]
view1 := {...
myEffect: func(direction, amount)
   begin
   local bounds := self.viewbounds; //copy viewbounds
   If direction = 'up then
      begin // only top needs changing
      bounds.top := bounds.top-amount;
      SetValue(view1, 'viewbounds, bounds);
      end
   Else // direction is down
      begin // only top needs changing
      bounds.top := bounds.top-amount;
      SetValue(view1, 'viewbounds, bounds);
      end
   end,
...}

RevealEffect
view:RevealEffect(distance, bounds, sound, methodName,
methodParameters)
Posts a message to the specified view to perform a revealing animation on it.
However, the system does not actually do the animation until after it calls
the method that you specify, in which you must perform any operations
required before the animation is done.
distance            The number of pixels to animate a portion of the view
                    moving up or down on the screen. Specify a positive
                    number to make the view portion appear to move
                    upward on the screen this number of pixels. To make
                    the view portion appear to move downward, specify a
                    negative number. The distance parameter should be the
                    height of the view content you want to reveal (or hide).
bounds              The partial area of the view that you want to animate
                    moving up or down. You should specify a viewBounds

[p. 2-43]
frame using coordinates local to the view to which you
                      are sending this message. The portion of the view that
                      you specify is copied above or below its present
                      position, depending on the setting of distance.
sound                 A sound frame containing a sound that you want
                      played concurrently with the animation. (If you don’t
                      want a sound, specify nil.)
methodName            The method that you want called before the animation
                      occurs. You must specify a symbol (for example,
                      'myScript). This method must be accessible from the
                      view to which the RevealEffect message is sent; that
                      is, this method must reside in that view or be accessible
                      from that view through inheritance.
methodParameters      An array of parameters that are passed to your method.
A revealing effect is like a slide effect, except that it slides just a portion of
the view either up or down, while leaving the rest of the view in place. This
can be used to create an effect that reveals new information where the
portion of the view moved from. The method you specify as a parameter
should set up the new information to be revealed so that when the view is
redrawn, the new information is visible.
The RevealEffect method always returns nil.
Here is an example of this method:

aView := {...
revealMore: func() // move view portion downwards
   begin
   local vb := view1:LocalBox();
   vb.top := 60; vb.bottom := 80;
   view1:RevealEffect(40,vb,ROM_flip,'myEffect,['dn]);
   end,
closeUp: func() // move view portion upwards
   begin
   local vb := view1:LocalBox();
   vb.top := 60; vb.bottom := 120;

[p. 2-44]
view1:RevealEffect(-40,vb,ROM_flip,'myEffect,['up]);
   end,
...}

view1 := {...
myEffect: func(direction)
   begin
   If direction = 'up then // revealing less
      begin
      // Here you would change the view contents so it
      // removes that portion being hidden ...
      end
   Else // revealing more
      begin
      // Here you would change the view contents so it
      // includes the "revealed" information ...
      end
   end,
...}

Delete
view:Delete(methodName, methodParameters)
Posts a message to the specified view to perform an animation on it that
crumples the view and tosses it into a trash can that appears on the screen.
The view is not actually deleted—only the animation is done.
methodName           The method that actually removes the view or changes
                     it to make it appear deleted. You must specify a symbol
                     (for example, 'myScript). This method must be
                     accessible from the view to which the Delete message
                     is sent; that is, this method must reside in that view or
                     be accessible from that view through inheritance.
methodParameters     An array of parameters that are passed to your method.
The Delete method always returns nil.
If you want to delete the view or remove the data shown in it, you must do
these things yourself in the method you supply. For example, the view may

[p. 2-45]
be showing an item from a soup. When the Delete animation is performed,
you would typically want to clear the data from the view and possibly delete
the data from the soup also. Alternatively, you might want to close the view.
Here is an example of this method:

aView := {...
// call Delete method
doDeleteEffect: func(whatData)
   textView:Delete('myDelete, [whatData]);
...}

parent_of_textView := {...
myDelete: func(what)
   begin
   //remove data from soup
   EntryRemoveFromSoupXmit(what, kAppSymbol);
   textview:Close(); // close the view being deleted
   end,
...}

Dragging a View
Dragging a view means allowing the user to move the view by tapping it,
holding the pen down, and dragging it to a new location on the screen. To
drag a view, send the view a Drag message.

Drag
view:Drag(unit, dragBounds)
This method is typically called from within a ViewClickScript method. It
tracks the pen on the display, and drags the view to follow it.
unit                The current stroke unit passed by the
                    ViewClickScript message.

[p. 2-46]
dragBounds           A bounds frame describing the area, relative to the root
                     view, within which the view can be dragged. If
                     dragBounds is nil, the bounds of the entire screen limit
                     the dragging area.
The return values is unspecified.
The display of electronic ink is turned off during the dragging operation.
Here is an example of this view method:

draggableView :={...
viewFlags: vVisible + vClickable,
viewClickScript: func(unit)
   begin
   local limits;
   limits := SetBounds(5,50, 230, 305);
   :Drag(unit, limits);

   true;        // return true because we’ve handled the tap
   end,
...}

Dragging and Dropping a Item
The following method is used to drag and drop an item.

DragAndDrop
view:DragAndDrop(unit, bounds, limitBounds, copy, dragInfo)
This method is typically sent from the ViewClickScript. It starts the drag
and drop process and returns when the dragged item(s) is dropped into a
view or into the clipboard.
unit                 The stroke unit received by the ViewClickScript
                     method.
bounds               The bounds of the item to be dragged, in global
                     coordinates. The bitmap enclosed by the bounds is the
                     bitmap used by the clipboard.

[p. 2-47]
limitBounds          Lets you pass in a bounds frame, in global coordinates,
                     whose boundaries limit the dragging, so the object
                     cannot be dragged outside of the specified bounds.
                     limitBounds has a value of nil or a bounds frame. A
                     value of nil means don’t limit the bounds. A bounds
                     frame specifies the bounds limits.
copy                 A Boolean value indicating whether to drag a copy or
                     the original items. Specify non-nil to drag a copy or
                     nil to move the original items.
dragInfo             An array of frames (one frame per dragged item). Each
                     frame has the following slots:
                     types        An array of symbols of the types to which
                                  an item can be converted.
                     view         A view object type if the dragged item is a
                                  view with a symbol type of 'paragraph,
                                  'polygon, 'picture, and so on).
                     dragRef      Any value that will be passed to other
                                  methods.
                     label        An optional string used when the drop is
                                  to the Clipboard; it is used as the
                                  Clipboard label. If this slot is missing and
                                  the item has a 'text type, the text data is
                                  used as the label; otherwise a default label
                                  is used.
DragAndDrop’s return value can be one of the following:
■   kDragNot = 0 indicates whether the item was actually dragged at all.
■   kDragged = 1 indicates that the item was dragged, but was rejected by
    the destination.
■   kDragNDropped = 2 indicates that the view was dropped into another
    container (view).
If you want other views to be able to accept data, these views must
implement all of the destination methods. If you have more than one view

[p. 2-48]
that can receive a drop, it is easier if you make one drop-aware proto and use
it for your other views.
The DragAndDrop method sends several messages to both the source view
(the view to which DragAndDrop was sent) and the destination view (the
view that will receive the items). These messages are documented in
“Application–Defined Methods” (page 2-65).

Scrolling View Contents
The following methods are used to scroll a view’s contents.

SetOrigin
view:SetOrigin(originX, originY)
Changes the view bounds offset to reflect the new origin point, if it is
different from the current origin, and “dirties” the view (so you don’t have to
send it the Dirty message). SetOrigin works only on view children.
originX                The x coordinate of the new view origin.
originY                The y coordinate of the new view origin.
This method always returns nil.
This method scrolls the child views of the view to which you send the
SetOrigin message. The following table shows what parameters to pass to
SetOrigin to scroll the child views in different directions:

originX         originY        Visual direction    Scroll direction
zero            positive       Up                 Down
zero            negative       Down               Up
positive        zero           Left               Right
negative        zero           Right              Left

This method sets the viewOriginX and viewOriginY slots in the view to
the new values you specify.

[p. 2-49]
The view origin determines where, within the view bounds, the actual view
contents (child views) are displayed. Initially, the view origin is set to (0, 0).
This means that the top-left corner of the view contents (point (0, 0)) is
positioned at the top-left corner of the view bounds. If you change the view
origin, the view contents are positioned so that the point you specify as the
origin is placed at the top-left corner of the view bounds. Thus, the contents
are offset within the view. The current view origin coordinates are stored in
the slots viewOriginX and viewOriginY within the view.
When using SetOrigin to scroll a view, you typically want the contents of
the view to be clipped to some particular area. For example, you might want
to scroll a large map around within a view so that the user can see different
parts of the map within the same view. To get this effect, make the parent
view smaller than the child (the map, for example) that you want to scroll.
The parent view should be as big as the part of the child you want to show at
one time.
Set the vClipping flag in the viewFlags slot of the parent view. When you
send the SetOrigin message to the parent view, the child view will scroll
and be clipped to the bounds of its parent view.
Figure 2-1 shows an example of a world map before and after it has been
scrolled. The map is enclosed in a parent view, which is the rectangle around
the map. The map was scrolled to the right with this code:

parentView:SetOrigin(40,0)

Figure 2-1          SetOrigin example

[p. 2-50]
Here is an example of using this view method:

ParentView := {...
viewFlags: vVisible+vClipping,
viewOriginX: 0,
viewOriginY: 0,
...}
ScrollRightButton := {...
buttonPressedScript: func()
   begin
   parentView:SetOrigin(parentView.viewOriginX+20, 0);
   RefreshViews();
   end,
...}

SyncScroll
view:SyncScroll(what, index, upDown)
Scrolls the child views of a view vertically the increment of one child view in
the direction indicated.
what                 You can specify either an array of view templates or a
                     soup cursor, depending on what kind of data is
                     contained in the view you want to scroll. If all view
                     children are contained in an array, specify the array. If
                     your view data consists of child views created from
                     soup entries, specify the soup cursor.
index                Only used if you specify an array of view templates for
                     what. This is the index of the child view template that is
                     currently displayed at the top of the parent view.
upDown               Set to -1 to scroll up (visually, the views move
                     downward on the screen), or set to 1 to scroll down
                     (visually, the views move upward on the screen).
This method has different return values, depending on what you specify for
what. If you specify an array, this method returns a new array of the child

[p. 2-51]
views that are visible within the parent view after scrolling; or, if there is
nothing to scroll, nil is returned. If you specify a cursor, this method always
returns nil.
This method plays a “scroll up” or a “scroll down” sound effect, depending
on which way the views are scrolling. The sound effect should be stored in
the scrollUpSound or scrollDownSound slot of the view, respectively.
A slot named height is required in each of the child views (or soup entries,
if you are working with a cursor). This slot should contain the height of the
view in its normal (expanded) state.
A slot named index is required in the view that receives the SyncScroll
message (the parent view). Initialize the index slot to the index of the child
template that is at the top of the parent view when the view is first
displayed. Pass the index slot for the index parameter to SyncScroll. The
SyncScroll method modifies this slot when it scrolls the views, so you
don’t need to keep track of the index. On each subsequent call to
SyncScroll, pass the index slot for the index parameter.
The following information applies only if you specify an array for what.
■   This method uses two optional slots in the parent view: allCollapsed
    and collapsedHeight. These slots control scrolling when the child
    views have both expanded and collapsed modes. The allCollapsed slot
    should hold a true value if all child views are in the collapsed mode, or a
    nil value if all child views are not collapsed. The collapsedHeight
    slot holds the standard, height, in pixels of a collapsed view.
■   This method also uses one specific slot in each of the child views:
    collapsed. If there is a collapsed slot in a child view, and it holds a
    true value, the individual child view is assumed to be in the collapsed
    state.
The following information applies only if you specify a soup cursor for what.
■   This method may or may not move the cursor forward or backward in the
    soup. Scrolling does not always require advancing to the next or previous
    view, in which case the cursor would not be changed. For example, a
    single data item may be longer than the screen space allocated for it in a
    view, and so tapping the scroll arrow should scroll the view rather than

[p. 2-52]
advance to the next data item. In this case, the soup cursor would not be
     advanced since a new item need not be retrieved from the soup as a result
     of scrolling.
■    Before the scrolling animation is done and the views are redrawn, the
     ViewSetupChildrenScript message is sent to the view that is being
     scrolled. The view being scrolled must use the
     ViewSetupChildrenScript method to recalculate its stepChildren
     array so that the correct views are displayed when they are redrawn by
     the SyncScroll method.

Working With View Highlighting
These methods and functions are used to highlight a view.

Hilite
view:Hilite(on)
Highlights or unhighlights a view.
on                    If non-nil, the view is highlighted if it is not already
                      highlighted; if nil, the view is unhighlighted.
This method always returns true.

HiliteUnique
view:HiliteUnique(on)
Highlights or unhighlights a single view in a group of views.
on                    If non-nil, highlights the view; if nil, the view is
                      unhighlighted.
This method always returns true.
The view you specify will be the only view highlighted in its sibling group.
That is, any other child views of the same parent that happen to be
highlighted are unhighlighted, so that only a single view is highlighted at a
time.

[p. 2-53]
TrackHilite
view:TrackHilite(unit)
This method is typically called from within a ViewClickScript method. It
tracks the pen on the display, highlighting the view when the pen is within
its bounds, and unhighlighting the view when the pen is outside it.
unit                 The current stroke unit passed to the
                     ViewClickScript method.
This method returns true if the pen is lifted within the view bounds or nil
if the pen is lifted outside the view bounds.
This method repeatedly sends the ButtonPressedScript message to the
view while the pen is down and within the view bounds.
The display of electronic ink is turned off while the pen is tracked.

TrackButton
view:TrackButton(unit)
Performs the same operations as TrackHilite, but protects against leaving
the button highlighted if an error occurs. (The button is unhighlighted if an
error occurs during the tracking.)
unit                 The current stroke unit passed to the
                     ViewClickScript method.
This function internally calls TrackHilite. It returns non-nil if the pen is
lifted within the view bounds or nil if the pen is lifted outside the view
bounds.
Unlike TrackHilite, however, this function sends the
ButtonClickScript message to the view if the pen is lifted within the
view bounds of the button.

[p. 2-54]
HiliteOwner
HiliteOwner()
Returns the view containing highlighted data. If there is more than one view
containing highlighted data, the common parent of those views is returned.
However, only one application at a time can have highlighted data. This
function returns nil if no views contain highlighted data. See “Determining
Which View Item Is Selected” (page 3-37) in Newton Programmer’s Guide for
information on using this function.
This function works only returns views of the class clEditView or
clParagraphView.

GetHiliteOffsets
GetHiliteOffsets()
Returns an array of arrays, containing information about views that have
highlighted data, even if only text from a single paragraph is selected. If you
have a mixed selection; that is, some shapes or sketches and some
paragraphs, this function returns nil.
The format is as follows:

[[view1, startpos1, endpos1], [view2, startpos2, endpos2], ...]
In the above example, text from the first two paragraphs view1 and view2
have been selected. The views in this array are always clParagraphViews.
In addition, you don’t need to use HiliteOwner in conjunction with
GetHiliteOffsets.
A view can have only one range of highlighted characters. Discontiguous
highlighting within a view is not supported. Only one application at a time
can have views with highlighted data; so all views returned by this function
belong to the same application.
This function works only with views of the class clParagraphView. Other
kinds of views containing highlighted data (views of the class
clPolygonView, for example) are not returned.

[p. 2-55]
SetHilite
view:SetHilite(start, end, unique)
Highlights some or all of the text in a view of the class clParagraphView.
start                The starting character position of the highlighting. A
                     character position of zero indicates the beginning of the
                     view, a position of 1 is after the first character, and so on.
end                  The ending character position of the highlighting.
unique               A Boolean value. Specify non-nil to make the specified
                     text the only highlighted text in the view; any other
                     highlighted text is unhighlighted. Specify nil to allow
                     previously highlighted text to stay highlighted. In the
                     later case, the highlighting is extended to include the
                     newly specified highlighted text. Discontiguous
                     highlighting is not allowed.
This function returns true, unless view is invalid, in which case nil is
returned.

Creating View Dependencies
The following functions are used to make one view dependent on another.

TieViews
TieViews(mainView, dependentView, methodName)
Makes one view dependent on another so that when the main view changes,
it notifies the dependent view by sending a message to the dependent view.
mainView             The main view.
dependentView        The view that you want to be notified when mainView
                     changes.
methodName           A symbol that is the name of the method to call in
                     dependentView when mainView changes. This method is
                     passed two parameters when it is called. The first

[p. 2-56]
parameter is a reference to the view that changed and
                     the second parameter is a symbol that is the name of the
                     slot that changed.
This function returns non-nil if it successfully registers the dependent view
with the main view; otherwise, it returns nil.
You can pass in the following special symbols (which are evaluated at run
time) for either the mainView or dependentView parameters:
■   'viewFrontMost, indicates the frontmost view on the screen that has the
    vApplication flag set in its viewFlags slot.
■   'viewFrontMostApp, indicates the frontmost view on the screen that
    has the vApplication flag set in its viewFlags slot, but not including
    floating views (those with vFloating set in their viewFlags slot).
■   'viewFrontKey, indicates the view on the screen that accepts keys (there
    can be only one view that is the key receiver).
Here is an example of two views of the clParagraphView class. Any text
entered in the first view is duplicated in the second:

mainView := {...
viewClass: clParagraphView,
viewFlags: vVisible+vClickable+vStrokesAllowed+
           vGesturesAllowed+vCharsAllowed,
ViewSetupFormScript: func()
   begin
   TieViews(mainView, tieView, 'ItChanged);
   end,
...}
tieView := {...
viewClass: clParagraphView,
viewFlags: vVisible,
ItChanged: func(view, slot)
   begin
   local newtext := view.text;
   setvalue(self, 'text, newtext);
   end,
...}

[p. 2-57]
Synchronizing Views
The following two methods are used to synchronize views.

RedoChildren
view:RedoChildren()
Closes, then reopens and redraws, all of a view’s child views. This method
always returns true.
As a result of the RedoChildren message, the following system actions
occur:
1. The child views are sent ViewQuitScript messages, and then they are
   closed.
2. The parent view (the view to which you sent the RedoChildren
   message) is sent the ViewSetupChildrenScript message, and the
   child templates are reread from the viewChildren and stepChildren
   slots of the parent view.
3. The child views are reopened, and in this process are sent the following
   messages: ViewSetupFormScript, ViewSetupChildrenScript,
   ViewSetupDoneScript.
4. The parent view, and then the child views, are drawn and sent the
   ViewDrawScript message.
For more information about system messages, refer to “Application–Defined
Methods” (page 2-65).
Note that because the RedoChildren method closes child views, any new
data that you have stored in those views during run time will be lost. For
example, if you have created a slot in a child view and stored a value in it,
that slot and value will be lost when the view is closed and reopened. The
view is reopened directly from its template, so of course, any data that was in
the view memory object in RAM is lost.
However, if a child view is declared in a view that is still open (typically the
parent view), then, even though the child view is closed, its view memory
object is not destroyed and any data stored in the view is preserved. This is
the same as when you send the Close message to a declared view. For more

[p. 2-58]
information about declared views, see “View Instantiation” (page 3-26) in
Newton Programmer’s Guide.
Because the RedoChildren method closes and reopens all child views, it is
relatively slow. If you know that some of the child views are still visible
within the parent, you can use SyncChildren instead, which gives better
performance since it doesn’t close views that are still visible.

SyncChildren
view:SyncChildren()
Redraws all of a view’s child views, with their new bounds, if the bounds
have changed. This method always returns true.
As a result of the SyncChildren message, the following system actions
occur:
1. The ViewSetupChildrenScript message is sent to the view to which
   the SyncChildren message was sent.
2. The child views are synchronized with the stepChildren and
   viewChildren arrays of the parent view to which this message was sent.
   If a view is no longer listed in the stepChildren or viewChildren
   array, then the ViewQuitScript message is sent to it and it is closed. If a
   new view template is listed in one of these arrays, the new child view is
   created and opened. As a result of its opening, the new view is sent the
   usual messages: ViewSetupFormScript,
   ViewSetupChildrenScript, and ViewSetupDoneScript.
3. Internally, the system does a SyncView for each of the child views. As a
   result, the ViewSetupFormScript message is sent to each child view,
   and each view whose bounds has changed is redrawn.
Note that if a new child view is created, it receives the
ViewSetupFormScript message twice, once in step 2 and once in step 3.
The view to which you send the SyncChildren message is not dirtied.
Usually this is not a problem, except in one case, in which you must send the
view the Dirty message to cause it to be redrawn. If a child view is closed in
step 2 and another child view is not drawn completely over it, the old child
view will still be visible.

[p. 2-59]
Here is an example of using the SyncChildren method:

{...
addOneChild: func(childTemplate)
   begin
   // ensure that stepChildren array is in RAM
   if not HasSlot(self, 'stepChildren) then
       self.stepChildren := Clone(self.stepChildren);
   // add new template into the array
   AddArraySlot(self.stepChildren, childTemplate);
   // sync up the views
   self:SyncChildren();
   end
...}

Laying Out Multiple Child Views
The following methods are used to layout multiple child views.

LayoutTable
view:LayoutTable(tableDefinition, columnStart, rowStart)
Generates a table where each cell is a child of the parent view to which this
message is sent. This method essentially calculates the bounds for each child
view so that the children are laid out in a table-like format in the parent.
tableDefinition       A frame describing the table. The slots are described
                      later in this method description.
columnStart           The column number of the cell that should be placed in
                      the upper-left corner of the parent view. Specify an
                      integer from zero (for the first column) to one less than
                      the total number of columns.
rowStart              The row number of the cell that should be placed in the
                      upper-left corner of the parent view. Specify an integer
                      from zero (for the first row) to one less than the total
                      number of rows.

[p. 2-60]
This method returns an array of child templates that can be used as the value
of the stepChildren slot in the parent template.
The viewBounds slots of the children are calculated so that the first child is
placed in the upper-left corner of the parent view. You can use the
columnStart and rowStart parameters to change which child is the first child.
By using these parameters to specify a different upper-left cell, you can
display just a portion of the entire table.
For example, to generate templates for all cells in a table, specify 0, 0 for
columnStart and rowStart. This places the top-left cell in the table in the
top-left corner of the parent view. This is illustrated in the first view shown
in Figure 2-2.
To offset the table upward and to the left, specify 1, 1. This places the second
cell in the second row in the top-left corner of the parent view. This is
illustrated in the second view shown in Figure 2-2. Note, however, that cells
are laid out sequentially beginning with the indicated cell. That is, cells 5
through 10 are all shown. The table isn’t simply shifted up and to the right.
Templates are not generated for cells that precede the starting cell. The first
template in the array returned by LayoutTable is the template for the first
cell indicated by columnStart and rowStart.

Figure 2-2          LayoutTable results

[p. 2-61]
TableDefinition slots
tabAcross               The number of columns in the table.
tabDown                 The number of rows in the table.
tabWidths               An integer giving the fixed width of the columns, in
                        pixels, or an array of column widths.
tabHeights              An integer giving the fixed height of the rows, in pixels,
                        or an array of row heights.
tabProtos               A reference to a template used in creating the child
                        views, or an array of references to templates. The array
                        elements are mapped to the table of views beginning at
                        the top-left cell of the table and continuing down the
                        first column, and then down the second column, and so
                        on. If there are fewer array elements than table cells,
                        after the last array element is mapped, the mapping
                        continues with the first element.
tabValues               A value that is used as the value of each of the child
                        views. Alternately, an array of values that are mapped
                        to table cells as above.
tabValueSlot            A symbol naming the slot in each of the child views
                        where its view value (specified in tabValues) is
                        stored. (Remember to quote the symbol; as with
                        'text.) For example, if the table consists of child views
                        based on the clParagraphView class, you would
                        specify 'text for this slot, since the value of a
                        clParagraphView is stored in the text slot.
tabSetup                A method that is called before each of the child views is
                        instantiated. It is passed three parameters: a reference to
                        the child template, its column number in the table, and
                        its row number in the table. This allows you to do
                        special initialization operations to each child view
                        before it is instantiated. This method must be passed the
                        context with the call.

[p. 2-62]
The following example of LayoutTable method shows the code used to
generate the first table in Figure 2-2:

{...
viewclass: clView,
viewBounds: {left: 42, top: 26, right: 193, bottom: 129},

tabAcross: 3,
tabDown: 4,
tabWidths: nil,
tabHeights: nil,
tabProtos:{viewclass: clParagraphView,
   viewBounds: nil,
   viewJustify: vjLeftH+vjCenterV+oneLineOnly,
   viewFlags: vVisible+vClickable,
   viewFormat: vfFillWhite+vfFrameBlack+vfPen(1),
   text:nil,
   viewFont: simpleFont10},
tabValues: nil,
tabValueSlot: nil,

ViewSetupChildrenScript: func()
   begin
   local box, cells;
   box := self:localBox();
   viewWidth := box.right - box.left;
   tabWidths := viewWidth DIV tabAcross;
   tabHeights := FontHeight(tabProtos.viewFont);
   tabValues := ["1", "2", "3", "4", "5", "6", "7", "8",
                "9", "10", "11", "12"];
   tabValueSlot := 'text;
   self.stepChildren := self:LayoutTable(self, 0, 0);
   end,
...};

[p. 2-63]
LayoutColumn
view:LayoutColumn(childViews, index)
In the view to which this message is sent (the main view), LayoutColumn
displays a subset of views from a larger array of views.
childViews           The array of views from which you want to display a
                     subset.
index                The index of the view in the childViews array that you
                     want to display at the top of the view to which you send
                     this message.
This method returns a reference to an array of child views that fill the
bounds of the main view, beginning with the view at index and containing as
many subsequent views as it takes to fill the main view to the bottom. Each
child view must have a height slot that is set to the height of the view in
pixels.

Miscellaneous View Operations
This section describes other miscellaneous view methods and functions.

SetPopup
view:SetPopup()
After a view is shown, call this method to make the view a pop-up view (a
picker); that is, a view that gets closed on the next pen tap (whether inside or
outside of it). An example of using this feature is in the protoPicker view
proto (page 5-13).
This method always returns nil.
Here’s how you would typically call this method in your view template:

viewSetupDoneScript: func()
   self:SetPopup();

[p. 2-64]
GetViewFlags
GetViewFlags(template)
Returns the value of the viewFlags slot in the view corresponding to the
specified template, or in the template itself, if its view has not yet been
instantiated.
template              The template or view whose viewFlags slot you want
                      to get.
You can pass in the following special symbols for the template parameter:
■   'viewFrontMost, indicates the frontmost view on the screen that has the
    vApplication flag set in its viewFlags slot.
■   'viewFrontMostApp, indicates the frontmost view on the screen that
    has the vApplication flag set in its viewFlags slot, but not including
    floating views (those with vFloating set in their viewFlags slot).
■   'viewFrontKey, indicates the view on the screen that accepts keys (there
    can be only one view that is the key receiver).
These symbols are evaluated at run time.

Visible
Visible(view)
This function tests a view to see if it is visible or not. This function returns
non-nil if the view is visible or nil if the view is not visible. Note that a
view can be open but not visible, so this function is not a valid test of
whether a view is open.
view                  The view that should be tested to see if it is visible.
You can pass in the following special symbols for the view parameter:
■   'viewFrontMost, indicates the frontmost view on the screen that has the
    vApplication flag set in its viewFlags slot.
■   'viewFrontMostApp, indicates the frontmost view on the screen that
    has the vApplication flag set in its viewFlags slot, but not including
    floating views (those with vFloating set in their viewFlags slot).

[p. 2-65]
■   'viewFrontKey, indicates the view on the screen that accepts keys (there
    can be only one view that is the key receiver).
These symbols are evaluated at run time.

ViewIsOpen
ViewIsOpen(view) //platform file function
Returns true if the view is open and nil if it is not.
IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:
call kViewIsOpenFunc with (view);
 ▲

view                 The view you wish to check.
Note that a view can be open but not visible (if it is hidden).
This function is a better way to check if a view is open, rather than checking
if the viewCObject slot is non-nil.

Application–Defined Methods
The following subsections describe application-defined methods. When
using any of these methods, always call inherited:?ViewXXXScript
when using protos or in case the present or future system software provides
such a method.

ButtonToggleScript
view:ButtonToggleScript(frontmostApp)
Lets the application perform special handling when its icon is tapped in the
Extras Drawer.
frontmostApp         The base view of the application that is frontmost on the
                     screen.

[p. 2-66]
The value that the application returns from the ButtonToggleScript
method is important. It can return either nil or non-nil. A return value of
nil means that the system should proceed with the normal operations that it
does when an icon is tapped. A value of non-nil means that the system
should do nothing — the assumption being that the application handled the
icon tap in whatever way it wanted to itself.

ViewSetupFormScript
view:ViewSetupFormScript()
During view creation, this message is sent before any slots in the view
template are read. In this method, you can do any special initialization that
your view needs, including setting the value of any slots other than the
viewClass slot. For example, you can dynamically change the
viewBounds slot, the viewFlags slot, the viewFont slot, and so on. Note
that you cannot perform any operations involving child views of your view
since they haven’t yet been instantiated at this point. (However, you can
manipulate the stepChildren array at this point.) The return values is
unspecified.
This message is also sent during execution of the system view method
SyncView, before it begins its operations. It is sent during execution of the
global function SetValue (it calls SyncView internally), if you set the value
of one of these slots: viewBounds, viewFormat, viewJustify, or
viewFont.
Here is an example of using this method:

ViewSetupFormScript: func()
   begin
   self.viewBounds := SetBounds(0, 15, 200, 180);
   end

Note
The system searches for this method only in the current view
and its protos. The parent chain is not searched for the
method. ◆

[p. 2-67]
ViewSetupChildrenScript
view:ViewSetupChildrenScript()
This message is sent after a view is created but before its children are
instantiated. In this method, you can do any special initialization that you
need to do before the child views are instantiated. For example, you might
want to dynamically set up the stepChildren array, which controls what
child views are to be created. The return values is unspecified.
This message is also sent during execution of the following system view
methods before the child views are redrawn: SyncChildren,
RedoChildren, and SyncScroll (only if you pass a soup cursor for the
first parameter in SyncScroll).
Here is an example of using this method:

ViewSetupChildrenScript: func()
   begin
   self.stepChildren := [pg4, pg5]; // child templates
   end

Note
The system searches for this method only in the current view
and its protos. The parent chain is not searched for the
method. ◆

ViewSetupDoneScript
view:ViewSetupDoneScript()
This message is sent after all of the child views of the view are instantiated,
just before the view is displayed. ViewSetupDoneScript is sent for
children before it is sent for the parents of the children. The return values is
unspecified.
Here is an example of using this method:

ViewSetupDoneScript: func()
   begin
   self:SetPopup();
   end

[p. 2-68]
Note
The system searches for this method only in the current view
and its protos. The parent chain is not searched for the
method. ◆

ViewQuitScript
view:ViewQuitScript()
This message is sent just before the view is closed. It gives you a chance to do
any processing or clean-up that you need to just before the view is closed.
Note that an undeclared view is destroyed when it is closed. A declared view
still exists, if the view in which it is declared is still open. A view can get
control after all of its children have been destroyed.
When a view is closing, this message is sent to the topmost view that is
closing as well as to all of the children of that view, since they too are closing
with it. That is, the first child view receives this message, then all of its
children, in order, and then the second child view receives this message, and
so on. For each child view, the message is sent recursively to all of its
children before the next top-level child is notified.
The child views are closed in reverse order. That is, the views at the bottom
of the hierarchy are closed first, then those above them, and so on, until the
original view receiving the ViewQuitScript message is closed last.
If you return the symbol 'postQuit from the ViewQuitScript method of
a view, that same view will then be sent the ViewPostQuitScript
message after all of its child views have been destroyed. This allows you an
opportunity to do extra clean-up, if necessary. See ViewPostQuitScript
(page 2-69) for additional details.
Note that you can’t send any view messages to a view whose
ViewQuitScript has already executed. If you do, the system throws an
exception.

[p. 2-69]
IMPORTANT
If you override the ViewQuitScript of any proto, you
must return the value of the expression
inherited:?ViewQuitScript. Otherwise, if there is a
ViewPostQuitScript method in the proto, it may not be
executed. Even if current protos don’t use the
ViewPostQuitScript feature, they may in the future. ▲
Here is an example of this method:

ViewQuitScript: func()
   begin
   RemoveSlot(GetRoot(), 'businessFormat);
   RemoveSlot(GetRoot(), 'myAuxFormat);
   inherited:?viewQuitScript();
   end

Note
The system searches for this method only in the current view
and its protos. The parent chain is not searched for the
method. ◆

ViewPostQuitScript
view:ViewPostQuitScript()
This message is sent to a view following the ViewQuitScript message and
after all of the view’s child views have been destroyed. This message is not
automatically sent to all views, but is sent only if the ViewQuitScript
method returns the symbol 'postQuit. See ViewQuitScript (page 2-68)
for more information.
Note that when a view receives the ViewPostQuitScript message, it is
not actually a full-fledged view anymore, but only the remnants of its view
frame. This means that from within the ViewPostQuitScript method,
you can’t send any view messages to self; however, the parent view is still
valid, so the children can still send messages to the parent view.

[p. 2-70]
ViewShowScript
view:ViewShowScript()
This message is sent when the view is instructed to show itself; it is not sent
to any child views. This can occur as a result of the Show, Open, or Toggle
messages. When showing a view, the view system first shows the view and
then sends this message to allow you to perform any additional operations.
The return value is ignored.
Here is an example of using this method:

ViewShowScript: func()
   begin
   // idle method will close view after 5 seconds
   :SetupIdle(5000);
   end

ViewHideScript
view:ViewHideScript()
This message is sent when the view is instructed to hide itself. This can occur
as a result of the Hide, Close, or Toggle view methods. When hiding a
view, the view system first sends this message, then hides the view and all of
its child views. However, this message is not sent to any of the child views.
The return value is ignored.
This message is not always sent when a view is closed. Do not use this
method to do clean-up when a view is closing—use the ViewQuitScript
method instead. The ViewQuitScript message is sent immediately after
the ViewHideScript message when a view is being closed.
Here is an example of this method:

ViewHideScript: func()
   begin
   // open anotherView when this one is hidden
   anotherView:Open();
   end

[p. 2-71]
ViewDrawScript
view:ViewDrawScript()
This message is sent when the view is drawn. First the view system draws
the view, this message is sent, and the view frame and view highlighting (if
any) are drawn. This message is sent before any child views are drawn. If
you wish to augment the drawing done by the view system or to perform
other operations whenever the view is drawn, do it in this method.
If you want to draw in a view other than when the ViewDrawScript
message is sent, use the DoDrawing view method, documented in “Drawing
and Graphics Reference” (page 10-1)

▲ WA R N I N G
All coordinates in the viewBounds slot and the global
coordinates of the bounds, such as returned by GlobalBox,
of a view must be within the range -32768 to 32767. If this is
not the case, the behavior of the views and view scripts are
undefined. ▲
Here is an example of using this method:

ViewSetupFormScript: func()
   // set up line objects and save them in the lines slot
   begin
   local box;
   box := self:LocalBox();
   self.lines[MakeLine(0, 0, box.right, box.bottom),
   MakeLine(0, box.bottom, box.right, 0)];
   end

ViewDrawScript: func()
   // draw an X in the view
   begin
   :DrawShape(self.lines, nil);
   end

[p. 2-72]
Note
The system searches for this method only in the current view
and its protos. The parent chain is not searched for the
method. ◆

ViewHiliteScript
view:ViewHiliteScript(on)
This message is sent just before the system is about to highlight or
unhighlight the view.
on                   A Boolean value that is non-nil if the view is to be
                     highlighted or nil if the view is to be unhighlighted.
The return values is unspecified, it is assumed that you have handled the
highlighting or unhighlighting operation, and the system won’t do it. If this
method returns nil, the system performs the operation.
Note that you don’t have to use the DoDrawing method to draw in your
ViewHiliteScript method.
Here is an example of this method:

ViewHiliteScript: func(on)
   begin
   local box;
   box := self:LocalBox();
   r := MakeRoundRect(box.left+3, 0, box.right-3,
                     box.bottom, 4);
   :DrawShape(r, {transferMode: modeXor,
                  fillPattern: vfBlack});
   true;
   end

Note
The system searches for this method only in the current view
and its protos. The parent chain is not searched for the
method. ◆

[p. 2-73]
ReorientToScreen
view:ReorientToScreen()
This message is sent to each child of the root view when the screen
orientation changes. It is sent to validate a view as supporting landscape or
rotation or it is sent to a view during rotation so that the view can adjust
itself appropriately. The return values is unspecified.

▲ WA R N I N G
An application must have a ReorientToScreen method in
order to be opened on a landscape screen. If a user tries to
open an application that doesn’t have this method, a slip is
displayed to give the user the option of not opening the
application at all or rotating the screen back to portrait
before it is opened. ▲
When the screen orientation changes, the system checks each child of the
root view to see if the ReorientToScreen method exists. If this slot exists,
ReorientToScreen is sent to each child view and the rotation occurs. If it
doesn’t exist, a slip appears warning the user that some functions will not
show after rotation because they can’t operate while rotated. The slip
contains a “Cancel” and “OK” button. If the user taps “Cancel” the rotation
is cancelled and nothing happens. If the user taps “OK,” any view that
doesn’t implement the ReorientToScreen method is closed and the
rotation occurs.
To support rotation, your application should implement this method in its
base view or any other view that will be a child of the root view.
ReorientToScreen should resize, move, or close your application. The
easiest way to implement this behavior is take advantage of the default
function provided by the ROM by placing the function
ROM_DefRotateFunc in your ReorientToScreen slot as in this example:

ReorientToScreen: ROM_DefRotateFunc
If the view is offscreen, any viewbounds slot in the view frame is also
removed. This behavior restores the view to its default position if the user
has dragged it.

[p. 2-74]
A more sophisticated way of handling rotation in the ReorientToScreen
method is to use the GetAppParams function to check the new screen
dimensions, and then resize and redisplay the base application view and all
child views, if necessary.

ViewScrollDownScript
view:ViewScrollDownScript()
This message is sent when the view system receives a scroll down event,
which occurs when the user taps the downward-pointing scroll arrow. There
is no default view-system operation that occurs as a result of this event—
only this message is sent. Note that “scrolling down” means that visually the
items on the screen move upward, showing you new items that were
previously hidden “below” the bottom of the view.
Only a view with the vApplication flag set in its viewFlags slot can
receive this message.
Here is an example of this method:

ViewScrollDownScript: func()
   begin
   if index < length(notes)-1 then
       begin
       roll:SyncScroll(notes, index, 1);                // 1 = down
       index := index + 1;
       end
   end

ViewScrollUpScript
view:ViewScrollUpScript()
This message is sent when the view system receives a scroll up event, which
occurs when the user taps the upward-pointing scroll arrow. There is no
default view-system operation that occurs as a result of this event—only this
message is sent. Note that “scrolling up” means that visually the items on the

[p. 2-75]
screen move downward, showing you new items that were previously
hidden “above” the top of the view. The return values is unspecified.
Only a view with the vApplication flag set in its viewFlags slot can
receive this message.
Here is an example of this method:

ViewScrollUpScript: func()
   begin
   if index > 0 then
       begin
       roll:SyncScroll(notes, index, -1);              // -1 = up
       index := index - 1;
       end
   end

ViewOverviewScript
view:ViewOverviewScript()
This message is sent when the view system receives an overview event,
which occurs when the user taps the overview dot between the scroll arrows.
There is no default view-system operation that occurs as a result of this
event—only this message is sent. The return values is unspecified.
Usually the overview button is used to toggle between two views of the data
in an application: a close-up (normal) view, and an overview view.
Only a view with the vApplication flag set in its viewFlags slot will be
sent this message.
Here is an example of this method:

ViewOverviewScript: func()
   begin
   if (cardPrefs.mode = modeCloseUp) then
      cardPrefs.mode := modeOverview

[p. 2-76]
else
        cardPrefs.mode := modeCloseUp;
    closeUp:Toggle();
    overView:Toggle();
    status:RedoChildren();
    end

ViewAddChildScript
view:ViewAddChildScript(child)
This message is sent when a child is about to be added to a view of the
clEditView class.
child                The child template to use to create the child view.
This method gives you a chance to create and add the child view, or to do
some other processing before the view is created and added automatically.
If this method returns non-nil, it is assumed that you have added the child
view entry to your view’s stepChildren array and have created the child
view. If this method returns nil, these things are done for you.
In any case, a view must be instantiated from the template passed to this
method—either by you or by the system. If you return non-nil, and fail to
instantiate the view, the system displays an error message, because it expects
the view to exist.
Here is an example of using this method:

ViewAddChildScript: func(child)
   begin
   AddToDefaultStore(mySoup, child);
   AddUndoAction(KillAddition, [child]);
   AddView(myView, child);
   end

[p. 2-77]
Note
The system searches for this method only in the current view
and its protos. The parent chain is not searched for the
method. ◆
Use this method if you have a clEditView that is creating paragraph and
polygon child views with the vNoScripts flag set, and you want to
override the viewFlags slot to remove the vNoScripts flag.

ViewChangedScript
view:ViewChangedScript(slot, view)
This message is sent when the value of a slot in the view is changed as a
result of the SetValue function, or as a result of other view operations such
as changing the bounds, changing the contents or the text style, and so on.
The return values is unspecified.
slot                A symbol that is the name of the slot whose value
                    changed.
view                The view that slot resides in.
Here is an example of this method:

ViewChangedScript: func(slot, view)
   begin
   if slot = 'text then
       textChanged := true; //set flag if text was changed
   end

ViewDropChildScript
view:ViewDropChildScript(child)
This message is sent when a view of the clEditView class is about to
remove a child view.
child               The child view to remove.

[p. 2-78]
This method gives you a chance to remove the child view entry from your
view’s viewChildren array, or to do some other processing before the view
is removed.
The return values is unspecified, it is assumed that you have removed the
child view entry from your viewChildren array. If this method returns
nil, this is not assumed and it is done for you. In either case, the child view
itself is deleted for you by the system. (Note that you can use the
RemoveView function to delete the view yourself.)
Here is an example of this method:

ViewDropChildScript: func(child)
   begin
   EntryRemoveFromSoupXmit(child, kAppSymbol);
   base:RedoChildren();
   nil;
   end

Note
The system searches for this method only in the current view
and its protos. The parent chain is not searched for the
method. ◆

ViewIdleScript
view:ViewIdleScript()
When an idler is installed for a view, this message is sent repeatedly and at
regular intervals when the view is open, to allow you to do periodic tasks
such as polling a network for information or updating a clock on the display.
You install an idler for a view by sending it the SetupIdle message, which
specifies an initial delay after which the ViewIdleScript message is sent.
The ViewIdleScript method returns an integer which specifies the delay,
in milliseconds, until it is called again. For example, to have the system call
this method every second, you should return 1000.

[p. 2-79]
To stop idling, you can return the value nil, or you can send the view the
SetupIdle message with a value of zero.
There is no default view-system operation that occurs during idling—only
the ViewIdleScript message is sent.

Note
When you install an idler for a view, the time that the
ViewIdleScript message will next be sent is not
guaranteed to be the exact interval you specify. This is
because the idler may be delayed if a method is executing
when the interval expires. The ViewIdleScript message
cannot be sent until an executing method returns.
Do not install idlers that use repeated intervals of less than
100 milliseconds. ◆
Here is an example of this method:

ViewShowScript: func() // initialize blinking sequence
   begin
   icon := onBitmap;
   self.numBlinks := 0;
   self:SetupIdle (750); // start in 3/4 second
   end

ViewIdleScript: func()
   begin
   if icon = onBitmap then
      icon := offBitmap;
   else begin
      icon := onBitmap;
      numBlinks := numBlinks + 1;
   end;
   self:Dirty();
   if numBlinks < 4 then // blink 4 times
      return 750; // return time until next blink

[p. 2-80]
numBlinks := 0; // else return 0 to stop blinking
    end

This example blinks an icon in a view of the clPictureView class when the
view is shown.
Be careful not to send this message too frequently for long periods of time
(for example, many times each second for a few minutes). This causes the
Newton hardware to consume significantly more power than usual and
reduces battery life.

Note
The system searches for this method only in the current view and its protos.
The parent chain is not searched for the method. ◆

ViewDrawDragDataScript
sourceView:ViewDrawDragDataScript(bounds)
bounds                The bounds that were passed to DragAndDrop.
If supplied, this method draws the image that will be dragged. The default
(if this method is missing) is to use the area of the screen inside the rectangle
defined by bounds parameter to DragAndDrop.
This method returns a Boolean value. Returning non-nil means that this
method handled the drawing. Returning nil means that the default
behavior should take place.

ViewDrawDragBackgroundScript
sourceView:ViewDrawDragBackgroundScript(bounds, copy)
bounds                The bounds parameter as passed to DragAndDrop.
copy                  The copy parameter as passed to DragAndDrop.
If supplied, this method draws the image that appears behind the dragged
data. The default (if this method is missing or if it returns nil) is to use the
bitmap of the area inside the rectangle defined by bounds XORed with the

[p. 2-81]
bitmap from ViewDrawDragDataScript. Note that the XOR happens only
if copy is nil.
This method returns a Boolean value. Returning non-nil means that this
method handled the drawing. Returning nil means that the default
behavior should take place.

ViewGetDropTypesScript
destView:ViewGetDropTypesScript(currentPoint)
Returns an array of symbols; that is, the data types accepted by the view at
the location currentPoint. For example, 'text or 'picture. The array is
sorted by priority (preferred type first). This method can return nil,
meaning no drop is allowed at the current point.
currentPoint         The current pen position in global coordinates (a frame
                     containing x and y slots).

ViewFindTargetScript
destView:ViewFindTargetScript(dragInfo)
Lets the destination view redirect the drop to a different view.
ViewFindTargetScript returns a view frame of the view that gets the
drop messages. It is called right after the ViewGetDropTypesScript.
dragInfo             An array of frames (one frame per dragged item). See
                     DragAndDrop (page 2-46) for a list of approved slots.

ViewDropApproveScript
sourceView:ViewDropApproveScript(destView)
Provides a way for the sourceview to disallow dropping onto a particular
view. ViewDropApproveScript returns nil if the drop shouldn’t happen,
and non-nil if the drop should happen. It is called only if the drop types
match up with the dragged data and the destView, and is called right before
the ViewDropScript, ViewDropMoveScript and/or
ViewDropRemoveScript methods are called.
destView             Destination view in which the dropping will occur.

[p. 2-82]
ViewDragFeedbackScript
destView:ViewDragFeedbackScript(dragInfo, currentPoint, show)
Allows a view to give visual feedback while items are dragged over it.
dragInfo             The same parameter passed to DragAndDrop
                     (page 2-46).
currentPoint         The current pen position in global coordinates (a frame
                     containing x and y slots).
show                 A Boolean value indicating whether to show or hide the
                     feedback. Specify non-nil to show the feedback or nil
                     to hide it. Hiding the feedback means erasing any
                     highlighting drawn when show is non-nil, so the view
                     appears normally.
This method returns a Boolean value. Returning non-nil means that the
method did draw. Returning nil means that no feedback was drawn, so this
method does not need to be called again with show nil at the point
dragPoint. The return value is ignored if show is nil.
This method is always called with show set to nil after it’s called with show
set to non-nil. This action ensures that your function is called twice for
every “point” being dragged. An example use is drawing your drag
feedback with the XOR drawing mode. By calling
ViewDragFeedbackScript a second time, the view can ensure that it was
using the dragPoint when drawing and can XOR the exact image onto the
screen again. The screen will then show the original pixels.
Alternately, if no “drawing” occurred during ViewDragFeedbackScript,
return nil and the script won’t be called again.
Note that XORing is not required as a draw mechanism. The view might be
saving part of the screen to an offscreen bitmap and drawing feedback. Then
when asked to hide the feedback (show is set to nil), it could restore the
original image from the offscreen bitmap.

[p. 2-83]
ViewGetDropDataScript
src: ViewGetDropDataScript(dragType, dragRef)
Called when a destination view that accepts all the dragged items is found.
ViewGetDropDataScript is called for each item being dragged.
dragType                The type accepted by the destination view for this
                        particular item as passed to DragAndDrop in the
                        dragInfo array.
dragRef                 The drag reference for this item as passed to
                        DragAndDrop in the dragInfo array.
ViewGetDropDataScript returns a frame containing the actual data to be
dropped into the destination view. This data could be any frame (not
necessarily a view). The frame should contain a text slot if the required
type is 'text, a points slot if the required type is 'polygon, an ink slot if
the required type is 'ink, or an icon slot if the required type is 'picture.
For polygon, ink, or picture types, the frame should also contain a
viewBounds slot in the src view coordinates.
If the dragged item is a view—that is, the view slot was set in the dragType
array element passed to DragAndDrop—the default behavior occurs by
returning a frame with the necessary slots unless the
ViewGetDropDataScript returns a non-nil value.
If you want to drag system data types to or from a plain view, use these
formats for the built in types:

dragType            RequiredSlots     Optional slots
'text               text              any other clParagraphView slots
                    viewBounds
'polygon            points            any other clPolygonView slots
                    viewBounds
'ink                ink               any other clPolygonView slots
                    viewBounds
'picture            icon              any other clPictureView slots
                    viewBounds

[p. 2-84]
Note
The viewBounds slot is no longer necessary for text type.
However, if the viewBounds slot exists, it will be used. ◆

ViewDropScript
destView:ViewDropScript(dropType, dropData, dropPt)
This message is sent to the destination view for each dragged item.
dropType             One of the types that the destination view returns from
                     the ViewGetDropTypesScript method.
dropData             The frame that the source view returns from the
                     ViewGetDropDataScript method. If this frame has a
                     viewBounds slot, this slot is converted to be in
                     destination view coordinates before calling
                     ViewDropScript.
dropPt               The last stroke point in global coordinates (a frame
                     containing x and y slots).
This method returns a Boolean value. Returning non-nil means that this
method handled the drop. Returning nil means that the drop is not
accepted.
Note that this method posts an undo action, if necessary.

ViewDropMoveScript
sourceView:ViewDropMoveScript(dragRef, offset, lastDragPt, copy)
This message is sent for each dragged item when dragging and dropping in
the same view. (In this case, ViewGetDropDataScript and
ViewDropScript messages are not sent.)
dragRef              The drag reference for this item (as passed to
                     DragAndDrop in the dragInfo array).
offset               A frame with x and y slots indicating the horizontal and
                     vertical offsets of the item.

[p. 2-85]
lastDragPt          The last stroke point in global coordinates (a frame
                    containing x and y slots).
copy                The copy parameter as passed to DragAndDrop.
This method returns a Boolean value. Returning non-nil means that this
method handled the move. Returning nil means that the move was not
done.
Note that this method posts an undo action if necessary.

ViewDropRemoveScript
sourceView:ViewDropRemoveScript(dragRef)
This message is sent for each dragged item when the copy parameter to
DragAndDrop is nil.
This method removes the item from the source view.
dragRef             The drag reference for this item (as passed to
                    DragAndDrop in the dragInfo array).
This method returns a Boolean value. Returning non-nil means that this
method handled removing the item. Returning nil means that the remove
operation was not done.
Note that if you are using your own drop types and your own scripts, an
undo action must be added to this method for this part of the operation.

ViewDropDoneScript
destView:ViewDropDoneScript()
Sent at the very end of each drag and drop to let the destination view know
that all specified items have been dropped or moved.

[p. 2-86]
View Warning Messages
               The warnings in Table 2-7 are printed to the inspector when a NewtonScript
               application calls a view method in situations where the requested operation
               is unwise, unnecessary, ambiguous, invalid, or just a bad idea. The function
               or method typically does nothing other than print this warning message, but
               such messages point out situations where code needs to be changed since
               these calls may very well not be supported in the future.
               In the future, you might get an exception thrown instead of just this error
               message, or something more serious could occur since the problem might not
               be detected.
               If the global variable noEvilLiveOn is set to true, a breakloop is entered,
               which helps to find out exactly which view is causing the problem. Setting
               noEvilLiveOn also causes other “incompatibility” errors to enter a
               breakloop.

               Table 2-7       View warning messages

Error number      Message
4711              Remove[Step]View was called while the parent view
                  was being opened or closed
4712              Remove[Step]View was called with a template instead
                  of a view frame
4713              Remove[Step]View was called on a view which was
                  being opened or closed
4714              Remove[Step]View was called with a read-only
                  stepChildren array   (i.e., the view wasn't
                  previously added with AddView)
4715              Close() was sent to a view which was opening or
                  closing

[p. 2-87]
Table 2-7       View warning messages

Error number      Message
4716              Toggle() was sent to a view which was opening or
                  closing
4717              Toggle() was sent to a view whose parent was being
                  opened or closed
4718              Show() was sent to a view which was opening or
                  closing
4719              Hide() was sent to a view which was opening or
                  closing
4720              RedoChildren() was sent to a view which was opening
                  or closing
4721              SyncChildren() was sent to a view which was opening
                  or closing
4722              SetKeyView() was sent to a view that wasn't a
                  clParagraphView
