# Newton Programmer's Reference 2.0, Chapter 6: Controls Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 6-1]
This chapter provides reference information for the control protos that you
can use in your applications. You use the control protos to provide various
user interface and view enhancement features in your applications. This
chapter describes the following controls and other protos:
■   horizontal and vertical scrollers
■   boxes and buttons
■   alphabetical selection tabs
■   gauges and sliders
■   time-setting displays
■   special views
■   view appearance enhancements
■   status bars

[p. 6-2]
Scroller Protos
         Scrollers allow the user to move vertically or horizontally through a display
         that is bigger than the view. The Newton System Software provides a
         number of scrollers that allow users to scroll their views.
         For an overview of using the scroller protos in your applications and a
         description of how to implement a simple scroller, see “Scroller Protos”
         (page 7-2) in Newton Programmer’s Guide.

         protoHorizontal2DScroller
         This proto is used to include both left/right and up/down scrollers, centered
         at the bottom of a view. Note that most units are expressed in terms of
         scrollable items (cells, lines, and so on) rather than pixels. The following
         figure shows the possible scrolling directions.

         The viewBounds and viewJustify slots of
         protoHorizontal2DScroller are set up to center the scroller in its
         parent view. Change these slots only if you want the scroller in a different
         location.

         Slot descriptions
         scrollView            Optional. Messages are sent to this view; the default is
                               the template. You usually set this slot in the
                               ViewSetupForm script.
         scrollRect            Optional. Extent of scrollable area, in units to scroll
                               (lines, pixels, and so on).
         dataRect              Optional. Extent of data in the view. This is often the
                               same value as scrollRect.
         viewRect              Optional. Extent of visible area.

[p. 6-3]
scrollAmounts         Optional. An array of three numbers passed to you for
                      scrolling: [line, page, double-tap]. The default is [1, 1, 1].
pageThreshold         Optional. The number of lines scrolled before scrolling
                      in pages; the default is 5.
The following slots represent the current offset from the scrollable area. For
example, if you scroll to the right, xPos is a positive value.
xPos                  Current horizontal coordinate in the scrollRect.
yPos                  Current vertical coordinate in the scrollRect.
The protoHorizontal2DScroller scroll arrows are handled for you,
provided you specify scrollRect, dataRect, and viewRect correctly. If
you want to get and set the arrows state, though, you can use the GetArrow
and SetArrow methods, described on page 6-4.

ViewScroll2DScript
ScrollView:ViewScroll2DScript(direction, extras)
Is called when the user taps the scroll arrows. This method is required.
direction             A symbol indicating the direction to scroll. Use one of
                      the following values: 'left , 'right,'up, or 'down.
extras                A frame with the following slots:
                      count           The number of calls to this method.
                      amount          The amount scrolled in scrollRect.
                      axis            The axis of scrolling, which is either
                                      'horizontal or 'vertical.
                      unit            The units in which to scroll.
                      While the pen is held down, the extras frame
                      information is reused. This lets you attach state-specific
                      slots to the extras frame, which you can reference in
                      subsequent calls to this method.

Note
You usually call RefreshViews in your
ViewScroll2DScript, which forces the view
to redraw while the user has the pen down. ◆

[p. 6-4]
ViewScrollDoneScript
scroller:ViewScrollDoneScript()
Is called after the user lifts the pen.

SetArrow
scroller:SetArrow(direction, state)
Is called when the user taps the scroll arrows. Sets the feedback state of an
arrow.
direction              A symbol indicating the arrow to change. Use one of the
                       following values: 'left , 'right,'up, or 'down.
state                  A symbol indicating the state of the arrow; use one of
                       the following values: 'normal, 'more, or 'hilite.

▲ WA R N I N G
Do not set the scrollRect, viewRect, or dataRect slots
in your SetArrow method. If you do, your changes can
conflict with changes that the scroller proto is making. ▲

GetArrow
scroller:GetArrow(direction)
Returns the current state of the arrow direction.
direction              A symbol indicating the direction to scroll. Use one of
                       the following: 'left, 'right, 'up, or 'down.

▲ WA R N I N G
Do not set the scrollRect, viewRect, or dataRect slots
in your GetArrow method. If you do, your changes can
conflict with changes that the scroller proto is making. ▲

[p. 6-5]
protoLeftRightScroller
This proto is used to include left/right scrollers, which are centered at the
bottom of a view. The following is an example of a
protoLeftRightScroller view:

The viewBounds and viewJustify slots of protoLeftRightScroller
are set up to center the scroller on the bottom edge of its parent view. Change
these slots only if you want the scroller in a different location.
The slots and methods of protoLeftRightScroller are the same as those
of protoHorizontal2DScroller. For their descriptions, see
“protoHorizontal2DScroller” (page 6-2).

protoUpDownScroller
This proto is used to include up/down scrollers, centered at the right side of
a view. The following is an example of a protoUpDownScroller view:

The viewBounds and viewJustify slots of protoUpDownScroller are
automatically computed to center the scroller at the right of the view.
The slots and methods of protoUpDownScroller are the same as those of
protoHorizontal2DScroller. For their descriptions, see
“protoHorizontal2DScroller” (page 6-2).

[p. 6-6]
protoHorizontalUpDownScroller
        This proto is used to include horizontal up/down scrollers, centered at the
        right side of a view. The following is an example of a
        protoHorizontalUpDownScroller view:

        The protoHorizontalUpDownScroller automatically centers itself at the
        bottom of the view; the viewBounds and viewJustify slots are set up for
        you.
        The slots and methods of protoHorizontalUpDownScroller are the
        same as those of protoHorizontal2DScroller. For their descriptions,
        see “protoHorizontal2DScroller” (page 6-2).

Button and Box Protos
        You use the protos described in this section to display text and picture
        buttons, checkboxes, and radio buttons. The Newton System Software
        provides a variety of button and box types for use in your applications. Each
        of these protos uses specific methods to control its behavior, as described in
        the description of each proto in this section.
        For an overview of using the button and box protos in your applications and
        a description of how to implement a simple button, see “Button and Box
        Protos” (page 7-6) in Newton Programmer’s Guide.

[p. 6-7]
protoTextButton
This proto is used to create a rounded rectangle button with text inside it.
The text is centered vertically and horizontally within the rectangle. The
following is an example of a protoTextButton view:

The ViewClickScript method is used internally in the
protoTextButton and should not be overridden. To handle a tap event,
use the ButtonClickScript method; the ViewClickScript method
sends the ButtonClickScript message to allow you to handle the event.

Note
Inking is automatically turned off when the button
is tapped. ◆
The protoTextButton is based on a lightweight paragraph view, as
described in “Lightweight Paragraph Views” (page 8-11) in Newton
Programmer’s Guide.

Slot descriptions
viewBounds              Set to the size and location where you want the button
                        to appear.
viewFlags               The default setting is vVisible + vReadOnly +
                        vClickable.
text                    A string that is the text inside the button.
viewFont                Optional. The default font for the text is
                        ROM_fontSystem9Bold.
viewFormat              Optional. The default setting is vfFillWhite +
                        vfFrameBlack + vfPen(2) + vfRound(4).
viewJustify             Optional. The default setting is vjCenterH +
                        vjCenterV + oneLineOnly. To make a button with

[p. 6-8]
multiple text lines, instead of oneLineOnly, use the
               noLineLimits flag.
viewTransferMode
               Optional. The default transfer mode is modeOr.
The following is an example of a template that uses protoTextButton.
This example prints “ouch” in the Inspector window when the user taps the
button:

aButton := {...
_proto:     protoTextButton,
text:       "My Button",
ButtonClickScript: func()
   Print("ouch!");

// a handy way to fit a button around a string
ViewSetupFormScript: func()
   viewbounds := RelBounds( 150, 60,
                        StdButtonWidth(self.text), 13 );
...}

ButtonClickScript
button:ButtonClickScript()
Is called when the button is tapped. The value returned by
ButtonClickScript is ignored.

ButtonPressedScript
button:ButtonPressedScript()
Is called repeatedly as long as the button is pressed (while the pen is held
down within it). The value returned by ButtonPressedScript is ignored.

[p. 6-9]
protoPictureButton
This proto is used to create a picture that is a button; that is, the user can tap
the picture to cause an action to occur. The following is an example of a
protoPictureButton view:

The ViewClickScript method is used internally in the
protoPictureButton and should not be overridden. To handle a tap
event, use the ButtonClickScript method; the ViewClickScript
method sends the ButtonClickScript message to allow you to handle the
event.

Note
Inking is automatically turned off when the button
is tapped. ◆
The protoPictureButton is based on a view of the clPictureView
class.

Slot descriptions
viewBounds              Set to the size and location where you want the button
                        to appear.
viewFlags               The default is vVisible + vReadOnly +
                        vClickable.
icon                    The bitmap to be used as the button.
viewFormat              Optional. The default setting is vfFillWhite +
                        vfFrameBlack + vfPen(2) + vfRound(4). (The
                        examples in the picture above have viewFormat set to
                        zero.)
viewJustify             Optional. The default setting is vjCenterH +
                        vjCenterV.
The following is an example of a template that uses protoPictureButton:

[p. 6-10]
pictButton := {...
_proto:     protoPictureButton,
icon:       namesBitmap,
viewBounds: SetBounds( 2, 8, 34, 40 ),

ButtonClickScript: func()
   cardfile:Toggle()
...}

ButtonClickScript
button:ButtonClickScript()
Is called when the button is tapped. The value returned by
ButtonClickScript is ignored.

ButtonPressedScript
button:ButtonPressedScript()
Is called repeatedly as long as the button is pressed (while the pen is held
down within it). The value returned by ButtonPressedScript is ignored.

protoInfoButton
This proto is used to include the information button in a view. Tapping the
information button displays a picker containing information items, which
include About, Help, and Prefs. The user can tap one of these items to see
more information.
The following views show the information button with and without its
picker view displayed:

[p. 6-11]
The ViewClickScript, ViewQuitScript, PickActionScript, and
PickCancelledScript methods are used internally in the
protoInfoButton and should not be overridden.
The protoInfoButton uses the protoPictureButton as its proto.

Slot descriptions
viewFlags               The default is vVisible + vReadOnly +
                        vClickable.
viewBounds              Optional. Set to the size and location where you want
                        the information button to appear. If you do not set this
                        slot, the information button appears five pixels to the
                        right of its sibling in a 13x13 view. It is designed to be
                        placed next to another button, for example in the status
                        bar.
viewJustify             Optional. The default setting is vjParentLeftH +
                        vjParentTopV + vjSiblingRightH +
                        vjSiblingTopV + vjCenterH + vjCenterV.

DoInfoAbout
button:DoInfoAbout()
Is sent to the information button view if the user selects the About menu
item. The value returned by DoInfoAbout is ignored.

Note
The information button picker only displays the About item
if you provide the DoInfoAbout method. ◆

DoInfoHelp
button:DoInfoHelp()
Is sent to the information button view if the user selects the Help menu item.
The value returned by DoInfoHelp is ignored.

[p. 6-12]
Note
The information button picker only displays the Help item if
you provide the DoInfoHelp method. ◆
The Newton System Software also provides a number of functions for
displaying help books. The ShowManual function, which is described in
Chapter 26, “Utility Functions,” displays the system Help book. The
OpenHelpTo, OpenHelpBook, and OpenHelpBookTo display help books;
these functions are described in the Newton Book Maker User's Guide.

DoInfoPrefs
button:DoInfoPrefs()
Is sent to the information button view if the user selects the Prefs menu item.
The value returned by DoInfoPrefs is ignored.

Note
The information button picker only displays the Prefs item if
you provide the DoInfoPrefs method. ◆

GenInfoAuxItems
button:GenInfoAuxItems()
Returns an array of items to display in the information button picker. You
override this method to define the items you want to appear in the
information button picker (the auxilliary items). For more information about
the array that you return from this method, see “protoPicker” (page 5-13).

DoInfoAux
button:DoInfoAux(items, index)
Is sent to the information button view if the user selects one of the auxiliary
items defined by your GenInfoAuxItems method.
items                   The array of auxiliary items returned by the
                        GenInfoAuxItems method.
index                   The index of the selected item in the items array.

[p. 6-13]
protoOrientation
This proto is available on Newton platforms that support changing the
screen orientation so that data on the screen can be displayed facing different
ways.
The appearance and operation of this proto varies depending on the type of
Newton ROM. On Newton devices with two available orientations—
landscape and portrait—this proto presents a protoTextButton with the
label “Rotate,” which lets the user change between the two modes. On other
devices it presents a protoPopupButton offering a list of possible
orientations.
If you override the default viewBounds or viewJustify values, you
should check the protoOrientation.viewBounds value in your
ViewSetupFormScript method to ensure that the height and width are
correct.
When the user changes the orientation, the screenOrientation slot of the
user configuration that is maintained by the Newton System Software is
updated with the selected orientation. In addition, the ReOrientToScreen
message is sent to all children of the root view; this message is described in
“Views” (page 3-1).
Note that the ButtonClickScript method is used internally in the
protoOrientation and should not be overridden.
The protoOrientation uses the protoTextButton (page 6-7) as its
proto.

Slot descriptions
viewFlags               The default is vVisible + vReadOnly +
                        vClickable.
viewBounds              Set to the size and location where you want the
                        orientation button to appear.
viewJustify             Optional. The default setting is vjCenterH +
                        vjParentBottomV + vjParentCenterH.

[p. 6-14]
protoRadioCluster
This proto is used to group a series of radio buttons into a cluster where only
one can be “on” at a time. You must add the individual radio buttons as child
views to the radio cluster view.
There is no visual representation of a protoRadioCluster view by itself. It
serves only as a container for child views based on protoRadioButton or
protoPictRadioButton. See protoRadioButton (page 6-16) for an
example of what this proto looks like.
The protoRadioCluster is based on a view of the clView class. The
proto itself has no child views; instead, you add individual buttons to the
cluster as child views. You can add these buttons, which use either
protoRadioButton (page 6-16) or protoPictRadioButton (page 6-18),
by moving the buttons into the cluster.

Slot descriptions
viewBounds              Set to the size and location where you want the radio
                        button cluster to appear.
clusterValue            Optional. You can specify which button is initially
                        selected by storing its buttonValue in this slot. During
                        execution, this slot holds the current value of the radio
                        button cluster by storing the buttonValue of the
                        selected radio button. The default initial value is nil
                        (no button selected).
The following is an example of a template that uses protoRadioCluster
and three radio buttons based on protoRadioButton (page 6-16):

textFaceCluster := {...
_proto:     protoRadioCluster,
viewBounds: SetBounds( 70, 17, 130, 77),
ViewSetupFormScript: func()
   fontFrame := GetUserConfig('userFont);
   clusterValue := fontFrame.face;
ClusterChanged:      func()
   fontFrame.face := clusterValue;

[p. 6-15]
SetUserConfig('userFontFace, fontFrame),
...}

child1 :={
_proto:     protoRadioButton,
viewBounds: SetBounds( 0, 0, 60, 20),
text:       "Bold",
buttonValue:'bold
...}

child2 := {...
_proto:     protoRadioButton,
viewBounds: SetBounds( 0, 20, 60, 40),
text:       "Underline",
buttonValue:'underline
...}

child3 := {...
_proto:     protoRadioButton,
viewBounds: SetBounds( 0, 40, 60, 60),
text:       "Plain",
buttonValue:'plain
...}

InitClusterValue
cluster:InitClusterValue(buttonValue)
Initializes a radio button cluster. You can pass a button value to set a
particular button, or nil to initialize the cluster with no buttons set. This
method does not send the ClusterChanged method.
buttonValue             The button value, or nil for no buttons set.

[p. 6-16]
ViewSetupFormScript
cluster:ViewSetupFormScript()
Sets an initially selected item, the value of which has been calculated at run
time. You calculate the value and then set clusterValue from within this
method.

ClusterChanged
cluster:ClusterChanged()
Is called whenever the value of the radio cluster changes (that is, when a
different radio button is “turned on”) to allow you to perform any necessary
processing. The value returned by ClusterChanged is ignored.

SetClusterValue
cluster:SetClusterValue(buttonValue)
Programmatically changes the selected radio button in a cluster. This
method performs several tasks, including giving the user “undo” capability
for the change, updating the screen appropriately, and calling the
ClusterChanged method.
buttonValue             The button value of the button you want to change.

protoRadioButton
This proto creates a radio button child view of a radio button cluster. Radio
button clusters are described in “protoRadioCluster” (page 6-14). A radio
button is a small oval bitmap that is either empty or contains a solid

[p. 6-17]
bull’s-eye when it is selected. It is labeled to the right with a text label, as
shown in the following view:

The following methods are defined internally: ViewSetupDoneScript,
ViewClickScript, and RadioClickScript. If you need to use one of
these methods, you must call the inherited method also (for example,
inherited:?ViewSetupDoneScript()).

Note
Inking is automatically turned off when the button
is tapped. ◆
The protoRadioButton uses protoCheckbox as its proto. For more
information, see “protoCheckbox” (page 6-24).

IMPORTANT
A radio button based on protoRadioButton must be a
child view of a view based on protoRadioCluster. You
cannot create stand-alone buttons with this proto. ▲

Slot descriptions
viewBounds              Set to the size and location where you want the radio
                        button to appear.
viewFormat              Optional. The default setting is vfNone. You usually do
                        not want any frame or fill because the radio button
                        provides all the required visual information.
text                    A string that is the radio button text label.
buttonValue             The value of the cluster view when this radio button is
                        selected. Each button in the cluster should have a
                        unique buttonValue. When this button is selected,

[p. 6-18]
this value is stored in the clusterValue slot of the
                        parent radio button cluster.
                        You should use a symbol or immediate for this value,
                        since strings and other structured objects may fail the
                        equivalence test (because internal comparisons are
                        based on pointer equality, not content equality).
viewValue               The current value of the radio button. When the button
                        is unselected, this is set to nil. When the button is
                        selected, this is set to the value in buttonValue.
                        This slot is initialized to nil. If you want this button to
                        be initially selected, set viewValue to buttonValue.

protoPictRadioButton
This proto is used to create a picture radio button child view of a radio
button cluster. Radio button clusters are described in “protoRadioCluster”
(page 6-14). A picture radio button is a small boxed view that contains a
picture. You typically place several of these in a horizontal or vertical row,
from which the user chooses one. The following is an example of a vertical
picture radio button cluster view:

The following methods are defined internally: ViewClickScript and
UpdateBitmap. If you need to use one of these methods, you must call the
inherited method also (for example, inherited:?ViewClickScript()).
The protoPictRadioButton uses protoPictureButton as its proto.
For more information, see “protoPictureButton” (page 6-9).

[p. 6-19]
IMPORTANT
A radio button based on protoPictRadioButton must be
a child view of a view based on protoRadioCluster. You
cannot create standalone picture buttons with this proto. ▲

Slot descriptions
viewBounds              Set to the size and location where you want the picture
                        radio button to appear.
viewFormat              Optional. The default setting is vfFillWhite +
                        vfFrameBlack + vfPen(2) + vfRound(4). To
                        simply frame the view, as shown in the example
                        illustration, use this setting: vfFillWhite +
                        vfFrameBlack + vfPen(1).
viewJustify             Optional. The default setting is vjCenterH +
                        vjCenterV.
icon                    The bitmap to be used as the button picture.
buttonValue             The value of the cluster view when this picture radio
                        button is selected. Each button in the cluster should
                        have a unique buttonValue. When this button is
                        selected, this value is stored in the clusterValue slot
                        of the parent radio button cluster.
                        You should use a symbol for this value, since strings
                        and other structured objects may fail the equivalence
                        test (because internal comparisons are based on pointer
                        equality, not content equality).
viewValue               The current value of the radio button. When the button
                        is unselected, this is set to nil. When the button is
                        selected, this is set to the value in buttonValue.
                        This slot is initialized to nil. If you want this button to
                        be initially selected, set viewValue to buttonValue.

[p. 6-20]
ViewDrawScript
button:ViewDrawScript()
Highlights the radio button when the button is selected. You must supply
this method. One style of highlighting is to draw an inner black border, as
shown in the following example:

pictRadio := {...
_proto:     protoPictRadioButton,
               // override frame
viewFormat: vfFillWhite+vfFrameBlack+vfPen(1),
icon:       myPict,
buttonValue:3,
ViewDrawScript: func()
   begin       // if button is selected then highlight it
   if viewValue then
      :DrawShape(MakeRect(0,0,15,15), nil);
   end,
...}

protoCloseBox
This proto allows the user to close the view. This is the close box that you
commonly see in views on the Newton screen. When the user taps the close
box, the view is closed. The following is an example of a protoCloseBox:

Note
The protoCloseBox and protoLargeCloseBox are
similar, with two differences: 1) protoCloseBox is a
slightly smaller icon, and 2) the frame for protoCloseBox
is part of the bitmap. ◆

[p. 6-21]
The protoCloseBox uses protoPictureButton as its proto. For more
information, see “protoPictureButton” (page 6-9).

Slot descriptions
viewFlags               The default is vVisible + vReadOnly +
                        vClickable.
viewBounds              Set to the size and location where you want the close
                        box to appear. If you do not set this slot, the close box
                        defaults to the lower-right corner of its instantiator’s
                        view. (The bitmap is placed at -14, -14 from the lower-
                        right corner.)
viewJustify             Optional. The default setting is vjParentBottomV +
                        vjParentRightH.
viewFormat              Optional. The default setting is vfNone. Typically you
                        don’t use any frame or fill since the close box picture
                        provides the visual content.

IMPORTANT
The view that is to be closed by the close box must contain
the following slot:
declareSelf: 'base
This is usually the application base view. ▲
The following is an example of a template that uses protoCloseBox:

printerPicker := {...
declareSelf: 'base,
...}

child := {... // child of printPicker
_proto: protoCloseBox,

ButtonClickScript: func()
   begin
   :closeNetwork();
   inherited:?ButtonClickScript();

[p. 6-22]
end,
...}

ButtonClickScript
box:ButtonClickScript()
Sends the Close message to the view identified as base. You need to
redefine this method if you want to perform additional operations before the
view is closed. For example, you might need to close down a
communications connection when the view is closed.
If you do redefine this method, you must call the inherited method by
sending the message inherited:?ButtonClickScript().

protoLargeCloseBox
This proto is a picture button that contains an “X” icon that allows the user to
close the view. When the user taps the icon, the view is closed. The following
is an example of a protoLargeCloseBox view:

Note
The protoLargeCloseBox and protoCloseBox
(page 6-20) are very similar, with two differences: 1)
protoLargeCloseBox is a slightly larger icon, and 2) the
frame for protoLargeCloseBox is not part of the bitmap,
but is controlled by the viewFormat flags. ◆
The protoLargeCloseBox uses protoPictureButton as its proto. For
more information, see “protoPictureButton” (page 6-9).

[p. 6-23]
Slot descriptions
viewFlags               The default is vVisible + vReadOnly +
                        vClickable.
viewBounds              Set to the size and location where you want the close
                        button to appear. If you do not set this slot, the close
                        button defaults to the lower-right corner of its
                        instantiator’s view. (The bitmap is placed at -18, -18
                        from the lower-right corner.)
viewJustify             Optional. The default setting is vjParentBottomV +
                        vjParentRightH + vjCenterH + vjCenterV.
viewFormat              Optional. The default setting is vfFillWhite +
                        vfFrameBlack + vfPen(2) + vfRound(4).

IMPORTANT
The view that is to be closed by the close box must contain
the following slot:
declareSelf: 'base
This is usually the application base view. ▲
The following is an example of a template that uses protoLargeCloseBox:

closer := {...
_proto: protoLargeCloseBox,
// no need to define anything else
...}

ButtonClickScript
box:ButtonClickScript()
Sends the Close message to the view identified as base. You need to
redefine this method if you want to perform additional operations before the
view is closed. For example, you might need to close down a
communications connection when the view is closed.
If you do redefine this method, you must call the inherited method by
sending the message inherited:?ButtonClickScript().

[p. 6-24]
protoCheckbox
This proto is used to create a checkbox, which is a small dotted box that can
include a check mark. Each checkbox is labeled to the right with a text label.
When the user taps the checkbox, a check is drawn in it. If the user taps a
checked box, the check is removed. The following is an example of a
checkbox view:

The following methods are defined internally: ViewSetupDoneScript,
ViewClickScript, ViewChangedScript, and UpdateBitmap. If you
need to use one of these methods, you must call the inherited method also
(for example, inherited:?ViewSetupDoneScript()).

Note
Inking is automatically turned off when the checkbox
is tapped. ◆
The protoCheckbox implements the checkbox icon portion of the proto. It
has one child view, a lightweight paragraph view that implements the text
label portion of the proto. Lightweight paragraph views are described in
“Lightweight Paragraph Views” (page 8-11) in Newton Programmer’s Guide.
The protoCheckbox is based on the protoCheckBoxIcon internal proto,
which is based on a view of the clPictureView class. The
protoCheckBoxIcon identifies itself as the base view (declareSelf:
'base).

[p. 6-25]
Slot descriptions
viewBounds              Set to the size and location where you want the
                        checkbox to appear.
viewFormat              Optional. The default setting is vfNone. You don’t
                        typically use any frame or fill since the checkbox
                        provides all the necessary visual content.
viewFont                Optional. The default font for the text label is
                        ROM_fontSystem9.
text                    A string that is the checkbox text label.
buttonValue             Optional. The value that you want for the view when
                        the checkbox is checked. The default value is non-nil.
                        You should use a symbol or immediate value for this
                        value, since strings and other structured objects may fail
                        the equivalence test (because internal comparisons are
                        based on pointer equality, not content equality).
viewValue               The current value of the checkbox. When the button is
                        unchecked, this is set to nil. When the button is
                        selected, this is set to the value in buttonValue.
The following is an example of a template that uses protoCheckBox:

notifier :={
_proto:                 protoCheckBox,
viewBounds:             SetBounds( 40, 30, 200, 45),
buttonValue:            true,
text:                   "Play Notify Sound"
...}

ValueChanged
checkBox:ValueChanged()
Is called whenever the value of the checkbox changes, to allow you to do
additional processing. The value returned by ValueChanged is ignored.

[p. 6-26]
ToggleCheck
checkBox:ToggleCheck()
Programmatically toggles the check mark in the checkbox: if the check mark
was displayed, it is erased; if it was not shown, it is displayed. The checkbox
is redrawn appropriately. The ToggleCheck method always returns
non-nil.

protoRCheckbox
This proto creates a checkbox with label text to its left. This is exactly like
protoCheckbox, except that the protoRCheckbox places the checkbox to
the right of the text, and protoCheckbox places the checkbox to the left of
the text. The following is an example of a protoRCheckbox view:

The following methods are defined internally: ViewSetupDoneScript,
ViewClickScript, ViewChangedScript, and UpdateBitmap. If you
need to use one of these methods, you must call the inherited method also
(for example, inherited:?ViewSetupDoneScript()).

Note
Inking is automatically turned off when the checkbox
is tapped. ◆
The protoRCheckbox implements the checkbox icon portion of the proto. It
has one child view, a lightweight paragraph view that implements the text
label portion of the proto. Lightweight paragraph views are described in
“Lightweight Paragraph Views” (page 8-11) in Newton Programmer’s Guide.
The protoRCheckbox is based on the protoCheckBoxIcon internal
proto, which is based on a view of the clPictureView class. The
protoCheckBoxIcon identifies itself as the base view (declareSelf:
'base).
The following is an example of a template that uses protoRCheckBox:

[p. 6-27]
rightCheckView :={
_proto:        protoRCheckBox,
viewBounds:    SetBounds( 40, 30, 200, 45),
buttonValue:   true,
text:          "Right Checkbox"
...}

Slot descriptions
viewBounds              Set to the size and location where you want the
                        checkbox to appear.
viewFormat              Optional. The default setting is vfNone. You don’t
                        typically use any frame or fill since the checkbox
                        provides all the necessary visual content.
viewFont                Optional. The default font for the text label is
                        ROM_fontSystem9.
text                    A string that is the checkbox text label.
indent                  Optional. The number of pixels to indent the checkbox
                        to the right of the text. The default indent is 16.
buttonValue             Optional. The value that you want for the view when
                        the checkbox is checked. The default value is non-nil.
                        You should use a symbol or immediate value for this
                        value, since strings and other structured objects may fail
                        the equivalence test (because internal comparisons are
                        based on pointer equality, not content equality).
viewValue               The current value of the checkbox. When the button is
                        unchecked, this is set to nil. When the button is
                        selected, this is set to the value in buttonValue.

ValueChanged
checkBox:ValueChanged()
Is called whenever the value of the checkbox changes, to allow you to do
additional processing. The value returned by ValueChanged is ignored.

[p. 6-28]
ToggleCheck
         checkBox:ToggleCheck()
         Programmatically toggles the check mark in the checkbox. If the check mark
         was displayed, it is erased; if it was not shown, it is displayed. The checkbox
         is redrawn appropriately. The ToggleCheck method always returns
         non-nil.

Selection Tab Protos
         You can use the protos described in this section to display alphabetic
         selection tabs on the screen.
         For an overview of using the selection tab protos in your applications, see
         “Selection Tab Protos” (page 7-11) in Newton Programmer’s Guide.

         protoAZTabs
         This proto is used to include alphabetical tabs, arranged horizontally, in a
         view. The following is an example of a protoAZTabs view:

         PickLetterScript
         tabs:PickLetterScript(letter)
         Is called when the user taps a tab.
         letter                 The letter that was tapped.
         The following example shows a pickLetterScript method:

[p. 6-29]
pickLetterScript: func(theLetter)
   begin
   setValue(theText,'text);
   end

SetLetter
tabs:SetLetter(newLetter, val)
Sets which letter is the currently selected letter and updates the highlighting.
newLetter              The letter to select and highlight.
val                    Must be nil. Reserved for future use.
The following example shows a use of the SetLetter method:

   // set myProtoAZTabs to the letter "C"
myProtoAZTabs:SetLetter($c, nil);

protoAZVertTabs
This proto is used to include alphabetical tabs, arranged vertically, in a view.
The following is an example of a protoAZVertTabs view:

[p. 6-30]
PickLetterScript
        tabs:PickLetterScript(letter)
        Is called when the user taps a tab.
        letter               The letter that was tapped.

        SetLetter
        tabs:SetLetter(newLetter, val)
        Sets which letter is the currently selected letter and updates the highlighting.
        newLetter            The letter to select and highlight.
        val                  Must be nil. Reserved for future use.

Gauges and Slider Protos
        You can use the slider protos described in this section to present a gauge
        view that indicates the current progress in relation to the entire operation.
        For an overview of using the slider protos in your applications and a
        description of how to implement a simple slider, see “Gauge and Slider
        Protos” (page 7-12) in Newton Programmer’s Guide.

        clGaugeView
        The clGaugeView class is used to display objects that look like analog bar
        gauges.

        Note
        Although the clGaugeView class remains available for
        compatibility purposes, you should use the protoGauge
        instead. See “protoGauge” (page 6-35) for more information
        about protoGauge. ◆

[p. 6-31]
The following is an example of a clGaugeView view:

On interactive gauges, the end of the gauge indicator bar contains a small
diamond-shaped active area called a knob. The user can drag the knob to
move the indicator bar to a new position.
The following example is a view definition of the clGaugeView class:

soundGauge := {...
   viewClass: clGaugeView,
   viewBounds: {left:80, top:20, right:180, bottom:28},
   viewFlags: vVisible+vClickable,
   gaugeDrawLimits: true,
   minValue:   0,          // must be an integer
   maxValue:   11          // must be an integer
   viewSetupFormScript: func()
         self.viewvalue := GetVolume(),
   viewChangedScript: func(slot, context)
      begin
         SetVolume(viewValue);
         :SysBeep(); //play it so they can hear new level
      end,
...}

Slot descriptions
viewBounds           Set to the size and location where you want the view to
                     appear.
viewValue            Set this slot to give the gauge an initial value. If you
                     need to calculate the initial value at run time, set this
                     slot in your ViewSetupFormScript. This value must
                     be an integer between minValue and maxValue,
                     inclusive. During execution, the viewValue slot stores

[p. 6-32]
the current gauge setting by interpolating between
                     minValue and maxValue.
viewFlags            The default setting is vVisible + vClickable. To
                     make a gauge that is read-only, set the vReadOnly flag
                     (and not vClickable). For read-only gauges, the
                     diamond-shaped knob is not drawn on the gauge.
viewFormat           Optional. The default setting is nil.
minValue             Optional. The minimum gauge value. This is the value
                     of viewValue when the gauge reads fully to the left
                     side. The default is 0, which you can change if you wish.
maxValue             Optional. The maximum gauge value. This is the value
                     of viewValue when the gauge reads fully to the right
                     side. The default is 100, which you can change if you
                     wish.
gaugeDrawLimits
                     Optional. The default is non-nil, which displays the
                     gray background. If you set this slot to nil, the gray
                     background is not displayed.

ViewChangedScript
view:ViewChangedScript(slot, view)
Is called whenever the value of the gauge view changes. This method is
called repeatedly as the gauge knob is dragged. You can dynamically track
the changes the user is making to the gauge indicator by examining the value
of the viewValue slot in this method. The value returned by
ViewChangedScript is ignored.
slot                 The name of the slot that changed.
view                 The view.

ViewFinalChangeScript
view:ViewFinalChangeScript(valueBefore, valueAfter)
Is called after the user lifts the pen from moving the gauge knob. If the user
moved the gauge but reset it to its original value, this method is not called.
The value returned by ViewFinalChangeScript is ignored.

[p. 6-33]
valueBefore          The initial viewValue of the gauge before it was
                     changed.
valueAfter           The final viewValue of the gauge after it was changed.

protoSlider
This proto is used to create a user-settable gauge view, which looks like an
analog bar gauge with a draggable diamond-shaped knob. The following is
an example of a protoSlider view:

If you want to have a read-only gauge, use the protoGauge instead of
protoSlider.
The following methods are defined internally: ViewChangedScript and
ViewFinalChangeScript. If you need to use one of these methods, be
sure to call the inherited method also (for example,
inherited:?ViewChangedScript()).

▲ WA R N I N G
You cannot dynamically change the value of the minValue
and maxValue slots at run time, except within the
ViewSetupFormScript method. If you need to change the
value of these slots, you must close the view, change the
values, then reopen the view. ▲
The protoSlider uses the protoGauge as its proto. For more information,
see “protoGauge” (page 6-35).
The following is an example of a template that uses protoSlider:

SoundSetter := {...
_proto:        protoSlider,
viewBounds:    RelBounds( 12, -21, 65, 9),
viewJustify:   vjParentBottomV,

[p. 6-34]
maxValue:            4,              // must be an integer

ViewSetupFormScript: func()
   self.viewValue := GetVolume(),

ChangedSlider: func()
   begin
   SetVolume(viewValue);
   :SysBeep();
   end,
...}

Slot descriptions
viewBounds           Set to the size and location where you want the gauge to
                     appear.
viewValue            Set this slot to give the gauge an initial value. If you
                     need to calculate the initial value at run time, set this
                     slot in your ViewSetupFormScript. This value must
                     be an integer between minValue and maxValue,
                     inclusive. During execution, the viewValue slot stores
                     the current gauge setting by interpolating between
                     minValue and maxValue.
minValue             Optional. The minimum gauge value. This is the value
                     of viewValue when the gauge reads fully to the left
                     side. The default is 0, which you can change if you wish.
maxValue             Optional. The maximum gauge value. This is the value
                     of viewValue when the gauge reads fully to the right
                     side. The default is 100, which you can change if you
                     wish.
gaugeDrawLimits
                     Optional. The default is non-nil, which displays the
                     gray background. If you set this slot to nil, the gray
                     background is not displayed.

[p. 6-35]
ViewSetupFormScript
slider:ViewSetupFormScript()
Allows you to perform any processing that is required before the view is
instantiated, including setting the initial value of the viewValue slot. This
method is required; however, you can simply define it as nil if you do not
need to perform any actions.

ChangedSlider
slider:ChangedSlider()
Is called after the user lifts the pen from moving the slider knob. You can
access the current gauge setting in the viewValue slot. If the user moved
the gauge but reset it to its original value, this method is not called. This
method is required; however, you can simply define it as nil if you do not
need to perform any actions. The value returned by ChangedSlider is
ignored.

TrackSlider
slider:TrackSlider()
Is called whenever the value of the viewValue slot changes. It is provided
so you can dynamically track the changes as the slider is moved and take
action based on the current value. The TrackSlider method is called
repeatedly as the gauge knob is dragged. The value returned by
TrackSlider is ignored.

protoGauge
You use this proto to create a read-only gauge view, which looks like an
analog bar gauge. The following is an example of a protoGauge view:

If you want to let the user set the gauge, use the protoSlider.

[p. 6-36]
Note that you cannot change the value of the minValue and maxValue slots
at run time, except within the ViewSetupFormScript method. If you need
to change the value of these slots, you must close the view, change the
values, then reopen the view.
The protoGauge is based on a view of the clGaugeView class, which is
described in “clGaugeView” (page 6-30).
The following is an example of a template that uses protoGauge:

PercentSolvedGauge := {...
_proto:        protoGauge,
viewBounds:    RelBounds( 157, -21, 55, 9),
viewJustify:   vjParentBottomV,
maxValue:      problemsFrame.numberOfProblems,
viewvalue:     problemsFrame.numberSolved,
ViewSetupFormScript: func()
   nil,
...}

Slot descriptions
viewBounds           Set to the size and location where you want the gauge to
                     appear.
viewValue            Set this slot to give the gauge an initial value. If you
                     need to calculate the initial value at run time, set this
                     slot in your ViewSetupFormScript. This value must
                     be an integer between minValue and maxValue,
                     inclusive. During execution, the viewValue slot stores
                     the current gauge setting by interpolating between
                     minValue and maxValue.
minValue             Optional. The minimum gauge value. This is the value
                     of viewValue when the gauge reads fully to the left
                     side. The default is 0, which you can change if you wish.
maxValue             Optional. The maximum gauge value. This is the value
                     of viewValue when the gauge reads fully to the right

[p. 6-37]
side. The default is 100, which you can change if you
                     wish.
gaugeDrawLimits
                     Optional. The default is non-nil, which displays the
                     gray background. If you set this to nil, the gray
                     background is not displayed.

ViewSetupFormScript
gauge:ViewSetupFormScript()
Allows you to perform any processing that is required before the view is
instantiated, including setting the initial value of the viewValue slot. This
method is required; however, you can simply define it as nil if you do not
need to perform any actions.

protoLabeledBatteryGauge
This proto is used to create a read-only gauge view that graphically shows
the amount of power remaining in the system battery. The gauge is updated
every 10 seconds. If the Newton is plugged in and the battery is charging, a
charging symbol appears instead of the gauge. The following is an example
of a protoLabeledBatteryGauge view:

The following methods are defined internally: ViewSetupDoneScript,
ViewSetupChildrenScript, ViewIdleScript, and ReadBattery. If
you need to use one of these methods, you must call the inherited method
also (for example, inherited:?ViewSetupDoneScript()).
The protoLabeledBatteryGauge uses an internal proto,
protoBatteryGauge, as its prototype. The protoBatteryGauge is based
on a view of the clView class and has two children: the gauge or charging
symbol, and the label.

[p. 6-38]
The following is an example of a template that uses
        protoLabeledBatteryGauge:
        BatteryGauge := {
        _proto:     protolabeledbatterygauge,
        viewBounds: {left: 58, top: 106, right: 186,
                    bottom: 130},
        // no other slots needed
        };

        Slot description
        viewBounds           Set to the size and location where you want the gauge to
                             appear. The gauge fills the entire width of the view.

Time Protos
        You can allow the user to specify dates and times with the protos described
        in this section. For an overview of using the time protos in your applications
        and a description of how to implement a simple time setter, see “Time
        Protos” (page 7-14) in Newton Programmer’s Guide.

        protoDigitalClock
        This proto displays a digital clock that can be used to set the time. The user
        can change the time by tapping each digit. Tapping on the upper part of the
        digit increments it to the next number; tapping the lower part decrements it.
        The following is an example of a protoDigitalClock view:

[p. 6-39]
Slot descriptions
viewFlags            For future compatibility, you must set the vClickable
                     flag. (Note, however, that clicks are processed by the
                     children of this proto.)
viewBounds           The clock size is fixed at 119x28 pixels.
viewJustify          The default setting is vjParentLeftH +
                     vjParentTopV.
increment            The amount to increment or decrement for each tap. The
                     default is 1.
time                 Required. The time to which the clock should be set,
                     expressed in the number of minutes elapsed since
                     midnight, January 1, 1904. When the time is changed,
                     this slot is updated with the currently set time.
                     Note that a time slot must be set, either here or
                     somewhere above this proto in the inheritance hierarchy.
wrapping             Set to non-nil (the default value) to wrap around day
                     boundaries.
midnite              Set to non-nil if the value 0 should indicate midnight
                     tomorrow (in other words, the end of the current day).
                     The default value is nil, which means that 0 indicates
                     midnight today (the beginning of the current day).

Refresh
clock:Refresh()
Updates the appearance of the clock. You can call this method when the
system time is changed by some external event. For example, if there are two
clocks present and the user changes the time in one clock, you should send
the Refresh message to the second clock.

TimeChanged
clock:TimeChanged()
Is called when the time is changed, to allow you to perform any required
actions in response to that event. The value returned by TimeChanged is
ignored.

[p. 6-40]
protoNewSetClock
This proto displays an analog clock that can be used to set the time. There are
four ways to change the time with this proto:
■   Either hand can be dragged around to the correct position.
■   Tapping the rim of the clock changes the minutes. However, if the tap is
    within two degrees of the location pointed to by the minute hand, it is
    interpreted as an attempt to drag the minute hand.
■   Tapping the inner circle of dots sets the hours. If the tap is within two
    degrees of the hour hand, it is interpreted as an attempt to drag the hour
    hand.
■   A line can be drawn from the center of the clock face to either the border
    (to set the minutes) or the inner dial (to set the hours).
The following is an example of a protoNewSetClock view:

The following slots and methods are used internally:
ViewSetupFormScript, ViewSetupChildrenScript,
ViewSetupDoneScript, ViewDrawScript, ViewClickScript,
tickSound, tockSound, cuckooSound, tickTock, hours, minutes,
icon, fIconAsShape, DrawHand, diff, FastEnoughAtaN, atanTable,
sinTable, distance.
The protoNewSetClock is based on a view of the clView class.

[p. 6-41]
Slot descriptions
viewBounds     Set to the size and location where you want the clock to
               appear. By default, the bounds are {left: 30,
               top: 30, right: 146, bottom: 146}. The
               height and width should be equal and a multiple of 29
               to make the clock face appear its best.
viewJustify    The default setting is vjParentLeftH +
               vjParentTopV.
time           Optional. The time to which the clock should be set,
               expressed in the number of minutes elapsed since
               midnight, January 1, 1904. If you don’t include this slot,
               the clock is set to the current time. When the time is
               changed, this slot is updated with the currently set time.
annotations    Optional. An array of four strings to be used as minute
               annotations around the clock face, beginning with the
               number at the top of the clock and proceeding
               clockwise. For example, the strings ["N", "E", "S",
               "W"] would decorate the clock like a compass. If you
               don’t specify this slot, the following annotations are
               used: ["12", "3", "6", "9"].
suppressAnnotations
               Optional. If this slot exists (with any value), the four
               minute annotations around the clock face are not drawn.
exactHour      Optional. If non-nil, the hour hand clings exactly to the
               hour markers. If nil, the hour hand adjusts between
               the minutes appropriately, according to the minutes. By
               default, this is nil. You rarely need to set this slot.

Refresh
clock:Refresh()
Updates the appearance of the clock. You can call this method when the
system time is changed by some external event. For example, if there are two
clocks present and the user changes the time in one clock, you should send
the Refresh message to the second clock.

[p. 6-42]
TimeChanged
clock:TimeChanged()
Is called when the time is changed, to allow you to perform any actions
required to respond to that event. The value returned by TimeChanged is
ignored.

protoSetClock
This proto creates an analog clock with which the user can set a time. The
user sets the hour by tapping the location in the inner circle where the hour
hand should be positioned and the location in the outer circle where the
minute hand should be positioned.

Note
The protoSetClock has been replaced by the
protoNewSetClock, which you should use instead. The
protoSetClock remains available for compatibility of
older applications. ◆
The following is an example of a protoSetClock view:

The following methods are defined internally: ViewDrawScript,
ViewStrokeScript, Diff, Distance, DrawHand, DrawHilite, and
FastEnoughAtan. If you need to use one of these methods, you must call
the inherited method also (for example,
inherited:?ViewDrawScript()).
The protoSetClock is based on a view of the clPictureView class.
The following is an example of a template that uses protoSetClock:

[p. 6-43]
clock := {...
_proto: protoSetClock,
hours:   nil, // updated when a new time is set
minutes: nil, // updated when a new time is set

TimeChanged: func()
   begin
      // do this so the old hands are erased...
   self:Dirty();
      // insert your code in place of the following line
   print("H:" && hours && "M:" && minutes);
   end,

ViewSetupFormScript: func() // show the current time
   begin
   local t     :=Time();
   self.hours :=(t DIV 60) MOD 24;
   self.minutes:=t MOD 60;
   end,
...};

Slot descriptions
viewBounds           The clock size is fixed at 64x64 pixels.
viewFlags            The default setting is vVisible + vClickable +
                     vStrokesAllowed.
viewFormat           Optional. The default setting is vfNone.
hours                Initially set to nil. This slot is updated with the new
                     hour when the user sets the hour hand.
minutes              Initially set to nil. This slot is updated with the new
                     minute time when the user sets the minute hand.

[p. 6-44]
TimeChanged
clock:TimeChanged()
Is sent to the view when the user changes the time on the clock. To ensure
that the clock redraws properly, you should at least include the following
code:

    self:Dirty()

protoAMPMCluster
This proto is used to include A.M. and P.M. radio buttons in a view. The
following is an example of a protoAMPMCluster view:

The bounds must be 70 pixels wide and 15 pixels high. To use this proto,
define a parent (a clView, for instance), declare a protoNewSetClock to
the parent as 'setter, and add a protoAMPMCluster to the same parent.
The protoAMPMCluster uses protoRadioCluster as its proto;
protoRadioCluster is based on a view of the clView class.
The following is an example of a template that uses protoAMPMCluster:

picker := RDefChild(myTimePopup, 'setter, RDefTemplate( {
   _proto: protoNewSetClock,
   // ...
   }));

RDefChild(myTimePopup, 'ampmButtons, {
   _proto:        protoAMPMCluster,
   viewBounds:    SetBounds(0, 2, 70, 20),
   viewJustify:   vjCenterH
                  + vjSiblingCenterH + vjSiblingBottomV,

    });

[p. 6-45]
Slot descriptions
        time                  Required. This slot must be set, either here or
                              somewhere above this proto in the inheritance hierarchy.

Special View Protos
        You can use the protos in this section to provide special-purpose views in
        your applications. For an overview of using the special view protos in your
        applications, see “Special View Protos” (page 7-16) in Newton Programmer’s
        Guide.

        protoDragger
        This proto creates a view that the user can move around the screen by
        dragging it with the pen. This view has a rounded matte frame with a small
        control at the top-center of the frame. The user drags the view by “grabbing”
        the small control. The view can be dragged only within the bounds of its
        parent view. The following is an example of a protoDragger view:

        The proto defines no contents for the draggable view. You need to add your
        own contents by adding child templates to it.
        By default, protoDragger does not support scrolling or overview. If you
        want the view to support scrolling or overview (that is, to handle the scroll
        arrows and overview button), set the vApplication bit in the viewFlags
        slot, and provide the appropriate methods (ViewScrollUpScript,
        ViewScrollDownScript, and ViewOverviewScript) to handle scroll
        and overview messages.

[p. 6-46]
The protoDragger is based on a view of the clView class and does not
have any child views.
The following example is a template using protoDragger:

dragger:= {...
_proto:     protoDragger,
viewBounds: {left:-5, top:104, right:168, bottom:162},
viewJustify:vjParentCenterH,
viewflags: vVisible+vClickable,
...};

theText := {... // child of the draggable view
_proto:     protostatictext,
text:       "I'm draggable. . ",
viewBounds: {left:40, top:24, right:144, bottom:48},
viewfont:   simpleFont12+tsBold,
...};

Slot descriptions
viewBounds            Set to the size and location where you want the view to
                      appear.
viewFlags             The default setting is vClickable. Although you can
                      add other view flags, you must not remove
                      vClickable.
viewFormat            Optional. The default setting is vfFillWhite +
                      vfFrameDragger + vfPen(7) + vfInset(1) +
                      vfRound(5).
noScroll              Optional. This slot holds a message that is used in an
                      error alert if the scroll arrows are tapped and you have
                      not provided a ViewScrollUpScript or
                      ViewScrollDownScript method to handle the event.
                      This error occurs only if the vApplication flag is set
                      for this view (it is not set by default), and it is receiving
                      scroll events. The default message is, “This application

[p. 6-47]
does not support scrolling,” which you can change if
                      you want.
noOverview            Optional. This slot holds a message that appears in an
                      error alert if the overview button is tapped and you
                      have not provided a ViewOverviewScript method to
                      handle the event. This error occurs only if the
                      vApplication flag is set for this view (it is not set by
                      default), and it is receiving overview events. The default
                      message is, “This application does not support
                      Overview,” which you can change if you want.

protoDragNGo
This proto is identical to protoDragger, except that it includes a close box
in the lower-right corner of the view. The following is an example of a
protoDragNGo view:

The proto defines no contents for the view. You can add your own contents
by adding child templates to it.
The protoDragNGo is based on the protoDragger, which is based on a
view of the clView class. It is provided with one child view: a close box
based on the protoCloseBox proto (page 6-20).
The following example is a template using protoDragNGo:

dragngoView:= {...
_proto:     protoDragNGo,
viewBounds: {left:-2, top:98, right:158, bottom:170},
viewJustify:vjParentCenterH,
viewflags: vVisible+vClickable,

[p. 6-48]
...};

theText := {... // child of the dragngo view
_proto:     protostatictext,
text:       "Drag'n Go view",
viewBounds: {left:22, top:30, right:134, bottom:54},
viewfont:   simpleFont12+tsBold,
...};

Slot descriptions
viewBounds            Set to the size and location where you want the floater
                      to appear.
viewFlags             The default setting is vClickable. Although you can
                      add other view flags, you must not remove
                      vClickable.
viewFormat            Optional. The default setting is vfFillWhite +
                      vfFrameDragger + vfPen(7) + vfInset(1) +
                      vfRound(5).
noScroll              Optional. This slot holds a message that appears in an
                      error alert if the scroll arrows are tapped and you have
                      not provided a ViewScrollUpScript or
                      ViewScrollDownScript method to handle the event.
                      This error occurs only if the vApplication flag is set
                      for this view (it is not set by default), and it is receiving
                      scroll events. The default message is, “This application
                      does not support scrolling,” which you can change if
                      you want.
noOverview            Optional. This slot holds a message that appears in an
                      error alert if the overview button is tapped and you
                      have not provided a ViewOverviewScript method to
                      handle the event. This error occurs only if the
                      vApplication flag is set for this view (it is not set by
                      default), and it is receiving overview events. The default
                      message is, “This application does not support
                      Overview,” which you can change if you want.

[p. 6-49]
protoDrawer
This proto creates a view that acts like the Extras Drawer. When the user
opens the drawer, the view slides up from the bottom and a drawer-opening
sound plays. When the user closes the drawer, a drawer-closing sound plays.
The protoDrawer has no content defined. You must add child views to it.
This proto is based on a view of the clView class.
The following is an example of a template that uses protoDrawer:

myDrawer := {...
_proto: protoDrawer} // nothing else needed for drawer
// add children to drawer

Slot descriptions
viewBounds            Set to the size and location where you want the view to
                      appear.
viewFlags             The default setting is vFloating + vApplication.
viewFormat            Optional. The default setting is vfPen(2) +
                      vfFrameBlack.
viewEffect            Optional. The default setting is fxDrawerEffect.
showSound             Optional. The default setting is ROM_draweropen.
hideSound             Optional. The default setting is ROM_drawerclose.

protoFloater
This proto creates a draggable view that floats above all other nonfloating
sibling views within an application. This proto is identical to
protoDragger, except that protoFloater is horizontally centered within
its parent view, has an opening view effect, and has the vFloating flag set
in the viewFlags slot.

[p. 6-50]
Note
For the base view of an application, it is recommended that
you use protoDragger instead of protoFloater. The
floating property interferes with some system services for
applications. ◆
The proto defines no contents for the floating view. You can add your own
contents to the floater by adding child templates to it.
By default, protoFloater does not support scrolling or overview. If you
want your floater to support scrolling or overview (that is, to handle the
scroll arrows and overview button), set the vApplication bit in the
viewFlags slot, and provide the appropriate methods
(ViewScrollUpScript, ViewScrollDownScript, and
ViewOverviewScript) to handle scroll and overview messages.
The protoFloater is based on the protoDragger (page 6-45).

Slot descriptions
viewBounds            Set to the size and location where you want the floater
                      to appear.
viewFlags             The default setting is vFloating + vClickable.
                      Although you can add other view flags, you must not
                      remove vFloating or vClickable.
viewJustify           Optional. The default setting is vjParentCenterH.
viewFormat            Optional. The default setting is vfFillWhite +
                      vfFrameDragger + vfPen(7) + vfInset(1) +
                      vfRound(5).
viewEffect            Optional. The default effect is fxZoomOpenEffect.
noScroll              Optional. This slot holds a message that appears in an
                      error alert if the scroll arrows are tapped and you have
                      not provided a ViewScrollUpScript or
                      ViewScrollDownScript method to handle the event.
                      This error occurs only if the vApplication flag is set
                      for this view (it is not set by default), and it is receiving
                      scroll events. The default message is, “This application
                      does not support scrolling,” which you can change if
                      you want.

[p. 6-51]
noOverview            Optional. This slot holds a message that appears in an
                      error alert if the overview button is tapped and you
                      have not provided a ViewOverviewScript method to
                      handle the event. This error occurs only if the
                      vApplication flag is set for this view (it is not set by
                      default), and it is receiving overview events. The default
                      message is, “This application does not support
                      Overview,” which you can change if you want.

protoFloatNGo
This proto is identical to protoFloater, except that it includes a close box
in the lower-right corner of the floating view.

Note
For the base view of an application, it is recommended that
you use protoDragNGo instead of protoFloatNGo. The
floating property interferes with some system services for
applications. ◆
The proto defines one child, the close box, for the floating view. You can add
your own contents to the floater by adding child templates to it.
The protoFloatNGo is based on the protoFloater (page 6-49), which is
based on the protoDragger (page 6-45). It is provided with one child view
that is a close box based on the protoCloseBox (page 6-20).

Slot descriptions
viewBounds            Set to the size and location where you want the floater
                      to appear.
viewFlags             The default setting is vFloating + vClickable.
                      Although you can add other view flags, you must not
                      remove vFloating or vClickable.
viewJustify           Optional. The default setting is vjParentCenterH.
viewFormat            Optional. The default setting is vfFillWhite +
                      vfFrameDragger + vfPen(7) + vfInset(1) +
                      vfRound(5).

[p. 6-52]
viewEffect            Optional. The default effect is fxZoomOpenEffect.
noScroll              Optional. This slot holds a message that appears in an
                      error alert if the scroll arrows are tapped and you have
                      not provided a ViewScrollUpScript or
                      ViewScrollDownScript method to handle the event.
                      This error occurs only if the vApplication flag is set
                      for this view (it is not set by default), and it is receiving
                      scroll events. The default message is, “This application
                      does not support scrolling,” which you can change if
                      you want.
noOverview            Optional. This slot holds a message that appears in an
                      error alert if the overview button is tapped and you
                      have not provided a ViewOverviewScript method to
                      handle the event. This error occurs only if the
                      vApplication flag is set for this view (it is not set by
                      default), and it is receiving overview events. The default
                      message is, “This application does not support
                      Overview,” which you can change if you want.

protoGlance
This proto creates a text view that closes itself automatically after it has been
shown for a brief period of time. The protoGlance view also closes
immediately if the user taps the view. The following is an example of a
protoGlance view:

The following methods are defined internally: ViewSetupDoneScript,
ViewClickScript, and ViewIdleScript. If you need to use one of these
methods, be sure to call the inherited method also (for example,
inherited:?ViewClickScript()).
The protoGlance is based on a lightweight paragraph view, as described in
“Lightweight Paragraph Views” (page 8-11) in Newton Programmer’s Guide.

[p. 6-53]
A protoGlance view is typically hidden until the user performs an action
such as tapping a button. After the button is tapped, the Open message is
sent to the protoGlance view to cause it to show itself.
The following example is a template using protoGlance (and the button
that opens the glance view):

myGlance := {...
_proto:           protoglance,
text:             "Just a glance...",
viewIdleFrequency:5000,
viewfont:         ROM_fontSystem9Bold,
viewJustify:      vjCenterV+vjCenterH,
...};

showGlance := {... // Button that opens the glance view
_proto:           prototextbutton,
text:             "Show it",
ButtonClickScript: func()
   myGlance:Open(),
   };

Slot descriptions
viewBounds     Set to the size and location where you want the view to
               appear.
viewJustify    Optional. The default setting is vjCenterV +
               vjLeftH.
viewFormat     Optional. The default setting is vfFillWhite +
               vfPen(2) + vfFrameBlack + vfInset(1).
viewFont       Optional. The default font is ROM_fontSystem9Bold.
viewEffect     Optional. The default effect is fxRight +
               fxRevealLine.
viewIdleFrequency
               Optional. The length of time that the view is to remain
               open, in milliseconds. The default is 3000 milliseconds
               (three seconds). Specify an integer greater than zero.

[p. 6-54]
text                  The text string to display in the view.

protoStaticText
This proto is used for static text. It defines a one-line paragraph view that is
read-only and left-justified. The following is an example of a
protoStaticText view:

The protoStaticText is based on a view of the clParagraphView class.
The following is an example of a template that uses protoStaticText:

heading := {...
_proto:         protoStaticText,
viewbounds:     RelBounds( 30, 15, 170, 50),
viewJustify:    vjCenterH+vjTopV,
viewFont:       ROM_fontSystem10,
text:           "Pick your favorite color:",
...}

Slot descriptions
viewBounds            Set to the location where you want the text to appear.
viewFlags             The default setting is vVisible + vReadOnly. You
                      do not usually need to change this setting.
text                  A string that is the text you want to display.

[p. 6-55]
viewFont       Optional. The default font is ROM_fontSystem9Bold.
                       This slot is ignored if the styles slot is present.
        viewJustify    Optional. The default setting is vjLeftH +
                       oneLineOnly.
        viewFormat     Optional. The default is vfNone.
        viewTransferMode
                       Optional. The default transfer mode is modeOr.
        tabs           Optional. An array of as many as eight tab-stop
                       positions, in pixels. For example: [10, 20, 30, 40].
        styles         Optional. If multiple font styles are used for the text,
                       this is an array of alternating run lengths and font
                       information. The first element is the run length (in
                       characters) of the first style run, and the second element
                       is the font style of that run. The third element is the run
                       length of the second style run, and so on. All the run
                       lengths must add up to the total text length. If the text is
                       all in a single font, the font in the viewFont slot
                       specifies the font style, and the styles slot is not
                       needed. For information on how to specify a font in the
                       styles array, see the section “Specifying a Font” in
                       Chapter 8, “Text and Ink Input and Display.”

View Appearance Protos
        You can use the protos described in this section to add to the appearance of
        your views in certain ways. For an overview of using the view appearance
        protos in your applications, see “View Appearance Protos” (page 7-18) in
        Newton Programmer’s Guide.

[p. 6-56]
protoBorder
This is simply a view filled with black, to use as a border, a line, or a black
rectangle. The following is an example of a protoBorder view:

The protoBorder is based on a view of the clView class.
The following is an example of a template that uses protoBorder:

theBorder := {...
_proto:     protoBorder,
viewBounds: SetBounds( 0, 0, 0, 2 ), // 2-pixel high line
viewJustify:vjParentFullH,
...}

Slot descriptions
viewBounds            Set to the size and location where you want the border
                      to appear.
viewFlags             The default setting is vVisible.
viewFormat            Optional. The default setting is vfFillBlack.

protoDivider
This proto is used to create a divider bar that extends the whole width of its
parent view. The divider bar consists of a text string near the left end of a
thick line, as shown in the view below:

The ViewSetupChildrenScript method is defined internally. If you need
to use this method, you must call the inherited method also (for example,
inherited:?ViewSetupChildrenScript()).

[p. 6-57]
The protoDivider is based on a view of the clView class. It has the
following two child views declared in itself:
■   divider. This child view uses the protoBorder (page 6-56). It is used
    for the solid black line.
■   dividerText. The text label on the divider bar. This child view is based
    on a lightweight paragraph view, as described in “Lightweight Paragraph
    Views” (page 8-11) in Newton Programmer’s Guide.
The following is an example of a template that uses protoDivider:

protoCoverBorder := {...
_proto:     protoDivider,
viewFont:   ROM_fontSystem18Bold,
title:      "COVER SHEET",
}

Slot descriptions
viewBounds           Set to the size and location where you want the divider
                     bar to appear. By default, the divider extends the entire
                     width of its parent view (see viewJustify).
viewFlags            The default setting is vVisible + vReadOnly. You
                     do not usually need to change this setting.
viewFont             Optional. The default font is ROM_fontSystem9Bold.
viewJustify          Optional. The default setting is vjParentFullH.
viewFormat           Optional. The default setting is vfNone. In most cases
                     you won’t need to change this.
title                A string that is the text on the divider bar.
titleHeight          Optional. The height of the divider view defaults to the
                     height of the font used. For a taller divider view, set this
                     slot to a greater value.

[p. 6-58]
protoTitle
This proto is used to create a title centered at the top of a view. The following
view shows a protoTitle that has its titleIcon slot filled in:

The ViewSetupFormScript method is defined internally. If you need to
use this method, you must call the inherited method also (for example,
inherited:?ViewSetupFormScript()).
The protoTitle is based on a lightweight paragraph view, as described in
“Lightweight Paragraph Views” (page 8-11) in Newton Programmer’s Guide.
The following is an example of a template that uses protoTitle:

myTitle := {...
_proto:         protoTitle,
titleHeight:    18,
title:          "Preferences"
...}

Slot descriptions
viewJustify          Optional. The default setting is vjParentCenterH +
                     vjParentTopV + vjCenterV + vjCenterH.
viewFormat           Optional. The default setting is vfFillBlack +
                     vfRound(3).
viewFont             Optional. The default font is ROM_fontSystem10Bold.
title                A string that is the title.
titleIcon            Optional. A bitmap frame (like the frame returned from
                     GetPictAsBits). See Newton 2.0 User Interface
                     Guidelines for icon size guidelines.
titleHeight          Optional. The height of the title view (black rectangle)
                     defaults to the height of the font used. If you want a
                     taller title view, set this slot to a greater value.

[p. 6-59]
viewTransferMode
                        Optional. The default transfer mode is modeBic.

Status Bar Protos
         You can use the protos described in this section to display a status bar at the
         bottom of a view. For an overview of using the status bar protos in your
         applications, see “Status Bar Protos” (page 7-19) in Newton Programmer’s
         Guide.

         protoStatus
         This proto is used to create a status bar at the bottom of a view. The status
         bar includes a large close button at the right side and an analog clock at the
         left side. If the user taps the analog clock, a digital clock is displayed for
         three seconds. The following is an example of a protoStatus view:

         Note
         The new status bar protos newtStatusBarNoClose and
         newtStatusBar, are the preferred way to add a status bar
         to your applications. These protos, which are described in
         “NewtApp Reference” (page 3-1), simplify adding buttons
         and automate hiding the close box when your application is
         moved into the background. ◆
         The viewJustify flags for this view are set so that the status bar always
         appears at the bottom of its parent view and always occupies the full width
         of the parent view. Instantiators are not required to set any slots. However,
         the application base view in which the protoStatus view is included must
         include the following slot:

         declareSelf: 'base

[p. 6-60]
This identifies the view that gets closed when the close box in the status bar
is tapped.
The protoStatus is based on another proto called protoStatusBar,
described in the next section, which contains two child views.
The protoStatus itself has one child view, the close button that appears at
the right side of the view. The close button is based on the
protoLargeCloseBox (page 6-22).
The following is an example of a template that uses protoStatus:

theStatus := {_proto: protostatus} // nothing else needed

// base app must include this slot:
declareSelf: 'base

protoStatusBar
This proto is used to create a status bar at the bottom of a view. It is identical
to protoStatus, except that it does not include a close button. The
following is an example of a protoStatusBar view:

Note
The new status bar protos newtStatusBarNoClose and
newtStatusBar, are the preferred way to add a status bar
to your applications. These protos, which are described in
“NewtApp Reference” (page 3-1), simplify adding buttons
and automate hiding the close box when your application is
moved into the background. ◆
The viewJustify flags for this view are set so that the status bar always
appears at the bottom of its parent view and always occupies the full width
of the parent view. Instantiators are not required to set any slots.

[p. 6-61]
The protoStatusBar is based on a view of the clView class. The
protoStatusBar contains the following two child views:
■   A small round analog clock that appears at the left side of the view. The
    clock is based on a view of the clView class.
■   A digital clock display that slides out from the analog clock when the user
    taps the analog clock. This view is hidden automatically after three
    seconds. This view is based on the protoGlance proto (page 6-52).
