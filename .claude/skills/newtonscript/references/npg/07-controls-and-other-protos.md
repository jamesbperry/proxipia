# Newton Programmer's Guide 2.0, Chapter 7: Controls and Other Protos

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 7-1]
Controls are software objects that provide various user interface capabilities,
including scrolling, selection buttons, and sliders. You use the controls and other
protos described in this chapter to add these features to your NewtonScript
applications.
This chapter gives a general description of the controls and related protos provided
in Newton System Software. For a detailed description of these protos, including
the slots that you use to set to implement each, see “Controls Reference”
(page 6-1) in Newton Programmer’s Reference.
This chapter provides information about the following controls and protos:
■ horizontal and vertical scrollers
■ boxes and buttons
■ alphabetical selection tabs
■ gauges and sliders
■ time-setting displays
■ special views
■ view appearance enhancements
■ status bars
Controls Compatibility 7
The 2.0 release of Newton System Software includes a number of new protos,
including:
■ four new scroller protos: protoHorizontal2DScroller,
protoLeftRightScroller, protoUpDownScroller, and
protoHorizontalUpDownScroller
■ two new buttons: protoInfoButton and protoOrientation
■ two selection tab protos: protoAZTabs and protoAZVertTabs

[p. 7-2]
■ four new date and time protos: protoDigitalClock, protoSetClock,
protoNewSetClock, and protoAMPMCluster
■ two special view protos: protoDragger and protoDragNGo
Scroller Protos 7
Scrollers allow the user to move vertically or horizontally through a display that is
bigger than the view. The Newton System Software provides a number of scrollers
to allow users to scroll their views.
All scroller protos are implemented in the same way; that is, they use the same
methods and slots. These scrollers are not linked or related to the scroll arrows on
the built-in button bar. For individual descriptions of the scroller protos, see
“Scroller Protos” (page 7-2) in Newton Programmer’s Reference. This section
describes how to implement scrollers in your applications.
The scroller protos do not perform the actual scrolling of data in a view; they
simply display and maintain the arrows as the user taps them. To scroll data in a
view, you can use the following protos in your applications:
■ The protoHorizontal2DScroller is centered at the bottom of a view and
provides both horizontal and vertical scroll arrows. For more information about
the slots and methods for this scroller, see “protoHorizontal2DScroller”
(page 6-2) in Newton Programmer’s Reference. Figure 7-1 shows an example
of a protoHorizontal2DScroller view.
Figure 7-1 A protoHorizontal2DScroller view
■ The protoLeftRightScroller is centered at the bottom of a view and
provides horizontal scroll arrows. For more information about the slots and
methods for this scroller, see “protoLeftRightScroller” (page 6-5) in Newton
Programmer’s Reference. Figure 7-2 shows an example of a
protoLeftRightScroller view.
Figure 7-2 A protoLeftRightScroller view

[p. 7-3]
■ The protoUpDownScroller is centered on the right side of a view and
provides vertical scroll arrows. For more information about the slots and
methods for this scroller, see “protoUpDownScroller” (page 6-5) in Newton
Programmer’s Reference. Figure 7-3 shows an example of a
protoHorizontal2DScroller view.
Figure 7-3 A protoUpDownScroller view
■ The protoHorizontalUpDownScroller is centered at the bottom of a
view and provides vertical scroll arrows. For more information about the slots
and methods for this scroller, see “protoHorizontalUpDownScroller” (page 6-6)
in Newton Programmer’s Reference. Figure 7-4 shows an example of a
protoHorizontalUpDownScroller view.
Figure 7-4 A protoHorizontalUpDownScroller view
Implementing a Minimal Scroller 7
To implement a minimal scroller, all that you have to define is a
ViewScroll2DScript method in your scroller template. This method is
called whenever the user taps one of the scroll arrows in the scroller view. Your
ViewScroll2DScript method must perform the actual scrolling of the contents
of some other view, which you usually do by calling the SetOrigin method.
For more information on the ViewScroll2DScript method, see
“ViewScroll2DScript” (page 6-3) in Newton Programmer’s Reference. For
more information on the SetOrigin method, see “SetOrigin” (page 2-48) in
Newton Programmer’s Reference.
Automatic Arrow Feedback 7
All of the scroller protos can provide visual feedback to the user indicating that
there is more information to see. This feedback is handled automatically for your if
you provide three additional slots in your scroller template: scrollRect,

[p. 7-4]
viewRect, and dataRect. Each of these slots is a bounds frame with the
following form:
{left: 0, top: 0, right: 10, bottom: 10}
You usually create these bounds frame slots with the utility function SetBounds,
which is described in “SetBounds” (page 2-34) in Newton Programmer’s Reference.
When you use these slots, the scroller protos highlight the scrolling arrows
automatically to indicate to the user that more data can be viewed by tapping on the
highlighted arrows.
Each of the bounds frame slots serves a specific purpose in the scroller, as shown in
Table 7-1. The next section provides several examples of setting the values of these
slots for different scrolling effects.
Scrolling Examples 7
This section presents several simple examples of setting the bounds frame slots in
your scroller to allow scrolling.
Scrolling Lines of Text 7
To scroll lines of text, you set the values of the three scroller bounds frames as
required for your application. For example, if you have 20 text items in a vertical
list and you want to show 6 of the items at a time, you need to set the slot values
as follows:
scrollRect: SetBounds(0, 0, 0, 20) // 20 possible lines
viewRect: SetBounds(0, 0, 0, 6) // show 6 at a time
dataRect: SetBounds(0, 0, 0, 20)
Table 7-1 Scroller bounds frame slots
Slot name Description
scrollRect Specifies the scrollable area, which is the total area that the
user can see, or scroll over, with the scroller.
viewRect Specifies the part of the scrollable area that the user can
see at any one time. This is usually smaller than the area
specified by scrollRect.
dataRect Specifies the portion of the scrollRect that contains
data. In simple cases, this is the same as scrollRect.

[p. 7-5]
Scrolling in the Dates Application 7
Scrolling in the Dates application allows the user to see the 24 hours in a day, 7
hours at a time. When there is only interesting data in a certain range of the day,
the application sets the dataRect for that time frame. This tells the scroller to
blacken a scroll arrow when the data time frame is not displayed in the viewRect,
providing additional visual feedback to the user.
scrollRect: SetBounds(0, 0, 0, 24) // 24 hours per day
viewRect: SetBounds(0, 0, 0, 7) // show 7 at a time
dataRect: SetBounds(0, 0, 0, 10) // meeting from 9-10
Scrolling In a Graphics Application 7
A final example shows scrolling in a graphics application. This example shows a
total scrollable area of 200 pixels by 200 pixels, of which a 50 pixel by 50 pixel
area is shown at any one time. In this example, an object of interest (data) is
located at (100,100).
// total area is 200 by 200
scrollRect: SetBounds( 0, 0, 200, 200)
// show a 50 by 50 area at a time
viewRect: SetBounds( 0, 0, 50, 50)
// there’s something at location (100,100)
dataRect: SetBounds(100, 100, 110, 110)
Scroll Amounts 7
Whenever the ViewScroll2DScript method is called, the scroller proto
increments the viewRect by 1. For example, in the Dates application example,
each time the user taps an arrow, the viewRect is moved up or down by 1 hour.
In the graphics application example, each time the user taps an arrow, the viewRect
is moved up or down by 1 pixel. Since scrolling by 1 pixel at a time is too slow,
you need to be able to adjust the scrolling amount for certain applications. To do
so, you change the value of the scrollAmounts slot, which is an array of three
values. The default value of this slot is:
[1, 1, 1]
The first value in the scrollAmounts array specifies the amount to scroll for a
single tap. The second value specifies the amount to scroll when the user holds
down on the arrow (accelerated scrolling), and the third value specifies the amount
to scroll for a double tap. For a typical graphics application, you can use values like
the following:
[10, 50, 50]

[p. 7-6]
Keep in mind that if you set scrollAmounts to values other than the default,
your method must check the value passed to it and scroll that amount.
Note
In general, you should discourage double-tapping, since
inadvertently tapping twice can cause a double-tap action
to occur. ◆
Advanced Usage 7
If you want more control over the arrow feedback, don’t use the scrollRect,
viewRect, or dataRect slots at all; instead, use the SetArrow and GetArrow
methods.
For more information about the SetArrow method, see “SetArrow” (page 6-4) in
Newton Programmer’s Reference; for more on the GetArrow method, see
“GetArrow” (page 6-4) in Newton Programmer’s Reference.
Button and Box Protos 7
You use the protos described in this section to display text and picture buttons,
checkboxes, and radio buttons. The Newton System Software provides a variety of
button and box types for use in your applications.
Each of these protos uses specific methods to control its behavior. For many of the
protos, the Newton System Software calls the ButtonClickScript when the
button is tapped. You can define or redefine this method to generate the actions that
you want associated with the button.
The Newton System Software calls certain methods for each of the protos described
here. For information about which methods you need to define for each proto, see
“Button and Box Protos” (page 6-6) in Newton Programmer’s Reference.
For information about sizing and placement recommendations for your button and
box protos, see Newton 2.0 User Interface Guidelines.
The following are the button and box protos that you can use in your applications:
■ The protoTextButton creates a rounded text button with text centered
vertically and horizontally inside it. For more information about the slots and
methods for this button, see “protoTextButton” (page 6-7) in Newton Programmer’s
Reference. Figure 7-5 shows an example of a protoTextButton view.
Figure 7-5 A protoTextButton view

[p. 7-7]
■ The protoPictureButton creates a picture that is a button. For more
information about the slots and methods for this button, see “protoPictureButton”
(page 6-9) in Newton Programmer’s Reference. Figure 7-6 shows an example of
a protoPictureButton view.
Figure 7-6 A protoPictureButton view
■ The protoInfoButton includes an information button in a view. When the
user taps this button, a picker containing information items appears. The picker
includes the About, Help, and Prefs items. For more information about the slots
and methods for this button, see “protoInfoButton” (page 6-10) in Newton
Programmer’s Reference. Figure 7-7 shows an example of a
protoInfoButton view.
Figure 7-7 A protoInfoButton view
■ The protoOrientation is a text button that changes the screen orientation so
that data on the screen can be displayed facing different directions. This proto is
available only on Newton platforms that support changing the screen
orientation. For more information about the slots and methods for this button,
see “protoOrientation” (page 6-13) in Newton Programmer’s Reference.
Figure 7-8 shows an example of a protoOrientation view.
Figure 7-8 A protoOrientation view
■ The protoRadioCluster groups a series of radio buttons into a cluster in
which only one can be “on” at a time. For more information about the slots and
methods for this proto, see “protoRadioCluster” (page 6-14) in Newton
Programmer’s Reference. This proto has no visual representation.
Picture Buttons
Information

Button
Picker displayed when

button is tapped

[p. 7-8]
■ The protoRadioButton creates a radio button child view of a radio button
cluster (based on protoRadioCluster). Each radio button is a small oval
bitmap that is labeled with text. For more information about the slots and
methods for this button, see “protoPictRadioButton” (page 6-18) in Newton
Programmer’s Reference. Figure 7-9 shows an example of several radio buttons
in a cluster.
Figure 7-9 A cluster of protoRadioButtons
■ The protoPictRadioButton creates a child view of a radio button cluster
(based on protoRadioCluster). For more information about the slots
and methods for this button, see “protoPictureButton” (page 6-9) in Newton
Programmer’s Reference. Figure 7-10 shows a cluster of
protoPictRadioButtons.
Figure 7-10 A cluster of protoPictRadioButtons
■ The protoCloseBox allows the user to close the view. For more information
about the slots and methods for this box, see “protoCloseBox” (page 6-20) in
Newton Programmer’s Reference. Figure 7-11 shows an example of a
protoCloseBox view.
Figure 7-11 A protoCloseBox view

[p. 7-9]
■ The protoLargeCloseBox creates a picture button with an “X” icon that is
used to close the view. For more information about the slots and methods for
this box, see “protoLargeCloseBox” (page 6-22) in Newton Programmer’s
Reference. Figure 7-12 shows an example of a protoLargeCloseBox view.
Figure 7-12 A protoLargeCloseBox view
Note
See Newton 2.0 User Interface Guidelines for information about
when to use protoCloseBox and when to use
protoLargeCloseBox. ◆
■ The protoCheckBox creates a labeled checkbox with the label text to the right
of the box. When the user taps the checkbox, a checkmark is drawn in it. For
more information about the slots and methods for this box, see
“protoCheckbox” (page 6-24) in Newton Programmer’s Reference. Figure 7-13
shows an example of a protoCheckBox view.
Figure 7-13 A protoCheckBox view
■ The protoRCheckBox creates a labeled checkbox with the text to the left of
the checkbox. When the user taps the checkbox, a checkmark is drawn in it. For
more information about the slots and methods for this box, see “protoRCheckbox”
(page 6-26) in Newton Programmer’s Reference. Figure 7-14 shows an example
of a protoRCheckBox view.
Figure 7-14 A protoRCheckBox view
Large Close Box

[p. 7-10]
Implementing a Simple Button 7
To provide a simple button in your application, pick a button proto to use, set the
appropriate slots in the button object, and (in most cases) define one or more
scripts for the button.
The following is an example of a template that includes protoTextButton:
aButton := {...
_proto: protoTextButton,
viewFont: ROM_fontSystem12Bold,
text: "My Button",
ButtonClickScript: func()
Print("ouch!");
// a handy way to fit a button around a string
ViewSetupFormScript: func()
viewbounds := RelBounds(10, 60,
StdButtonWidth(self.text), 13);
...}
The above example creates the following button on the Newton screen:
When the user taps this button in the Inspector, “ouch” is printed to the Inspector.
You implement a picture button with a similar template, as shown in the
following example:
pictButton := {...
_proto: protoPictureButton,
icon: namesBitmap,
viewBounds: SetBounds( 2, 8, 34, 40 ),
ButtonClickScript: func()
cardfile:Toggle()
...}
For more information on implementing specific button and box protos, see “Button
and Box Protos” (page 7-6) in Newton Programmer’s Reference.

[p. 7-11]
Selection Tab Protos 7
You can use the protos described in this section to display alphabetic selection tabs
on the screen. There are two tab protos that you can use:
■ The protoAZTabs displays alphabetical tabs arranged horizontally in a view.
For more information about the slots and methods for this proto, see
“protoAZTabs” (page 6-28) in Newton Programmer’s Reference. Figure 7-15
shows an example of a protoAZTabs view.
Figure 7-15 A protoAZTabs view
■ The protoAZVertTabs displays alphabetical tabs arranged vertically in a
view. For more information about the slots and methods for this proto, see
“protoAZVertTabs” (page 6-29) in Newton Programmer’s Reference.
Figure 7-16 shows an example of a protoAZVertTabs view.
Figure 7-16 A protoAZVertTabs view
When the user taps in either of the tab protos, the proto calls the
PickLetterScript method, passing in the letter that was tapped. The tabs
protos and the PickLetterScript method are described in “Selection Tab
Protos” (page 6-28) in Newton Programmer’s Reference.

[p. 7-12]
Gauge and Slider Protos 7
You can use the gauge and slider protos described in this section to display gauges.
Each slider presents a gauge view that indicates the current progress in relation to
the entire operation. There are three protos and one view class available for
defining sliders:
■ The protoSlider creates a user-settable gauge view, which looks like an
analog bar gauge with a draggable diamond-shaped knob. For more information
about the slots and methods for this proto, see “protoSlider” (page 6-33) in
Newton Programmer’s Reference. Figure 7-17 shows an example of a
protoSlider view.
Figure 7-17 A protoSlider view
■ The protoGauge creates a read-only gauge view. For more information about
the slots and methods for this proto, see “protoGauge” (page 6-35) in Newton
Programmer’s Reference. Figure 7-18 shows an example of a protoGauge
view.
Figure 7-18 A protoGauge view
■ The protoLabeledBatteryGauge creates a read-only gauge view that
periodically samples the system battery and graphically shows the amount of
power left. For more information about the slots and methods for this proto, see
“protoLabeledBatteryGauge” (page 6-37) in Newton Programmer’s Reference.
Figure 7-19 shows an example of a protoLabeledBatteryGauge view.
Figure 7-19 A protoLabeledBatteryGauge view
Large Close Box
Battery gauge Battery charging

[p. 7-13]
■ The clGaugeView class is used to display objects that look like analog bar
gauges. Although the clGaugeView class is available, you should use the
protoGauge to display bar gauges. purpose as is the protoGauge proto. For
more information about the slots and methods for the protoGauge proto, see
“protoGauge” (page 6-35) in Newton Programmer’s Reference.
Figure 7-20 A clGaugeView view
Implementing a Simple Slider 7
The clGaugeView class and the slider protos all have several slots to define the
appearance and range of the slider:
■ The viewBounds slot specifies the size and location of the slider.
■ The viewValue slot specifies the current value of the slider.
■ The minValue slot specifies the minimum value of the slider, with a default
value of 0.
■ The maxValue slot specifies the maximum value of the slider, with a default
value of 100.
You can specify the initial value of a slider in the viewValue slot. However, you
often need to look up the initial value; when this is the case, set the initial value of
the slider in the ViewSetupFormScript method.
To implement a slider, define your template with the proto that you want to use,
specify the appearance and range slots, and (optionally) assign an initial value in
the ViewSetupFormScript method of the proto. For some protos, you need to
define additional methods that respond to the user modifying the slider.
The following example is a template that uses protoSlider to allow adjustment
of the current system volume:
SoundSetter := {...
_proto: protoSlider,
viewBounds: RelBounds( 12, -21, 65, 9),
viewJustify: vjParentBottomV,
maxValue: 4,
ViewSetupFormScript: func()
self.viewValue := GetUserConfig('soundVolume);
Knob

[p. 7-14]
ChangedSlider: func()
begin
SetVolume(viewValue);
:SysBeep();
end,
...}
The example above initializes the slider gauge to indicate the current system
volume, which it retrieves from the user configuration that is maintained by the
Newton System Software. The range of allowable volume values is from 0
(the default for minValue) to 4.
Whenever the user moves the slider and lifts the pen, the viewValue slot is
updated and the ChangedSlider method is called. In the example, the
ChangedSlider method resets the system volume to the new value chosen by
the user and sounds a beep to provide the user with audible feedback.
For more information on the protoSlider and the ChangedSlider method,
see “protoSlider” (page 6-33) in Newton Programmer’s Reference.
Time Protos 7
You can use the time protos to allow the user to set time and date values. There are
four time protos:
■ The protoDigitalClock time proto displays a digital clock with which the
user can set a time value. For more information about the slots and methods for
this proto, see “protoDigitalClock” (page 6-38) in Newton Programmer’s
Reference. Figure 7-21 shows an example of a protoDigitalClock view.
Figure 7-21 A protoDigitalClock view
■ The protoNewSetClock time proto displays an analog clock with which the
user can set a time value. For more information about the slots and methods for
this proto, see “protoNewSetClock” (page 6-40) in Newton Programmer’s
Reference. Figure 7-22 shows an example of a protoNewSetClock view.

[p. 7-15]
Figure 7-22 A protoNewSetClock view
■ The protoSetClock time proto also displays an analog clock with which the
user can set a time value. Although this proto is still available for use, it has
been updated to the protoNewSetClock, which you should use instead.
■ The protoAMPMCluster time proto displays A.M. and P.M. radio buttons in a
protoNewSetClock view. For more information about the slots and methods
for this proto, see “protoAMPMCluster” (page 6-44) in Newton Programmer’s
Reference. Figure 7-23 shows an example of a protoAMPMCluster view.
Figure 7-23 A protoAMPMCluster view
Implementing a Simple Time Setter 7
To implement a time setter, define your template with the proto that you want
to use, specify the initial time value to show in the clock, and define the
TimeChanged method. You might also need to define additional slots or messages,
as described in “Time Protos” (page 6-38) in Newton Programmer’s Reference.
The following example is a template that uses protoDigitalClock to allow the
user to specify a time:
clock := {...
 _proto: protoDigitalClock,
time: 0,
TimeChanged: func()
begin
// add your code to respond to time change
print(time);
end,

[p. 7-16]
// initialize with current time
ViewSetupFormScript: func()
begin
time := time();
end,
...};
Special View Protos 7
You can use the protos described in this section to provide special-purpose views in
your applications. There are seven special view protos:
■ The protoDragger creates a view that can be dragged around the screen with
the pen. For more information about the slots and methods for this proto, see
“protoDragger” (page 6-45) in Newton Programmer’s Reference. Figure 7-22
shows an example of a protoDragger view.
Figure 7-24 A protoDragger view
■ The protoDragNGo creates a view that can be dragged around the screen with
the pen. This is identical to protoDragger, except that protoDragNGo
includes a close box in the lower-right corner of the view. For more information
about the slots and methods for this proto, see “protoDragNGo” (page 6-47) in
Newton Programmer’s Reference. Figure 7-25 shows an example of a
protoDragNGo view.
Figure 7-25 A protoDragNGo view

[p. 7-17]
■ The protoDrawer creates a view that looks and acts like the base view of the
Extras Drawer. For more information about the slots and methods for this proto,
see “protoDrawer” (page 6-49) in Newton Programmer’s Reference.
■ The protoFloater creates a draggable view that is horizontally centered
within its parent view and floats above all other nonfloating sibling views within
an application. For more information about the slots and methods for this proto,
see “protoFloater” (page 6-49) in Newton Programmer’s Reference.
■ The protoFloatNGo creates a draggable view that is horizontally centered
within its parent view and floats above all other nonfloating sibling views
within an application. This is identical to protoFloater, except that
protoFloatNGo includes a close box in the lower-right corner of the view. For
more information about the slots and methods for this proto, see
“protoFloatNGo” (page 6-51) in Newton Programmer’s Reference.
■ The protoGlance creates a text view that automatically closes itself after
displaying for a brief period. For more information about the slots and methods
for this proto, see “protoGlance” (page 6-52) in Newton Programmer’s
Reference. Figure 7-26 shows an example of a protoGlance view.
Figure 7-26 A protoGlance view
■ The protoStaticText creates a one-line paragraph view that is read-only
and left-justified. For more information about the slots and methods for this, see
“protoStaticText” (page 6-54) in Newton Programmer’s Reference. Figure 7-22
shows an example of a protoStaticText view.
Figure 7-27 A protoStaticText view
Static text

[p. 7-18]
View Appearance Protos 7
You can use the protos described in this section to add to the appearance of your
views in certain ways. There are three view appearance protos:
■ The protoBorder is a view filled with black. You can use this proto as a
border, a line, or a black rectangle. For more information about the slots and
methods for this proto, see “protoBorder” (page 6-56) in Newton Programmer’s
Reference. Figure 7-28 shows an example of a protoBorder view.
Figure 7-28 A protoBorder view
■ The protoDivider creates a divider bar that extends the whole width of
its parent view. This proto also includes a text label. For more information
about the slots and methods for this proto, see “protoDivider” (page 6-56) in
Newton Programmer’s Reference. Figure 7-29 shows an example of a
protoDivider view.
Figure 7-29 A protoDivider view
■ The protoTitle creates a title centered above a heavy black line at the top of
a view. You can optionally include an icon that appears to the left of the title
text. For more information about the slots and methods for this proto, see
“protoTitle” (page 6-58) in Newton Programmer’s Reference. Figure 7-30
shows an example of a protoTitle view.
Figure 7-30 A protoTitle view
Icon Title

[p. 7-19]
Status Bar Protos 7
You can use the protos described in this section to display a status bar at the bottom
of a view. There are two status bar protos:
■ The protoStatus creates a status bar, which includes a close button and an
analog clock, at the bottom of a view. For more information about the slots and
methods for this proto, see “protoStatus” (page 6-59) in Newton Programmer’s
Reference. Figure 7-31 shows an example of a protoStatus view.
Figure 7-31 A protoStatus view
■ The protoStatusBar creates a status bar, which includes an analog clock,
at the bottom of a view. This is identical to protoStatus, except that
protoStatusBar does not include a close button. For more information about
the slots and methods for this proto, see “protoStatusBar” (page 6-60) in Newton
Programmer’s Reference. Figure 7-32 shows an example of a
protoStatusBar view.
Figure 7-32 A protoStatusBar view
Note
The new status bar protos newtStatusBarNoClose and
newtStatusBar, are the preferred way to add a status bar to
your applications. These protos, which are described in
“NewtApp Applications” (page 4-1), simplify adding buttons and
automate hiding the close box when your application is moved
into the background. ◆

[p. 7-20]
Summary 7
Scroller Protos 7
protoLeftRightScroller 7
aProtoLeftRightScroller := {
_proto: protoLeftRightScroller,
scrollView: viewTemplate,
scrollRect: boundsFrame, // extent of scrollable area
dataRect: boundsFrame, // extent of data in the view
viewRect: boundsFrame, // extent of visible area
xPos: integer, // initial x-coord in scrollRect
yPos: integer, // initial y-coord in scrollRect
scrollAmounts: array, // line, page, dbl-click values
pageThreshhold:integer, // lines before page scrolling
ViewScroll2DScript: function, // called when arrows tapped
ViewScrollDoneScript:function, // called when scroll done
SetArrow: function, // set scroll direction
GetArrow: function, // returns scroll direction
...
}
protoUpDownScroller 7
aProtoUpDownScroller := {
_proto: protoUpDownScroller,
scrollView: viewTemplate,
scrollRect: boundsFrame,// extent of scrollable area
dataRect: boundsFrame,// extent of data in the view
viewRect: boundsFrame,// extent of visible area
xPos: integer, // initial x-coord in scrollRect
yPos: integer, // initial y-coord in scrollRect
scrollAmounts: array, // line, page, dbl-click values
pageThreshhold:integer, // lines before page scrolling
ViewScroll2DScript: function, // called when arrows tapped
ViewScrollDoneScript:function, // called when scroll done
SetArrow: function, // set scroll direction
GetArrow: function, // returns scroll direction
...
}

[p. 7-21]
protoHorizontal2DScroller 7
aProtoHorizontal2DScroller := {
_proto: protoHorizontal2DScroller,
scrollView: viewTemplate,
scrollRect: boundsFrame,// extent of scrollable area
dataRect: boundsFrame,// extent of data in the view
viewRect: boundsFrame,// extent of visible area
xPos: integer, // initial x-coord in scrollRect
yPos: integer, // initial y-coord in scrollRect
scrollAmounts: array, // line, page, dbl-click values
pageThreshhold:integer, // lines before page scrolling
ViewScroll2DScript: function, // called when arrows tapped
ViewScrollDoneScript:function, // called when scroll done
SetArrow: function, // set scroll direction
GetArrow: function, // returns scroll direction
...
}
protoHorizontalUpDownScroller 7
aProtoHorizontalUpDownScroller := {
_proto: protoHorizontalUpDownScroller,
scrollView: viewTemplate,
scrollRect: boundsFrame,// extent of scrollable area
dataRect: boundsFrame,// extent of data in the view
viewRect: boundsFrame,// extent of visible area
xPos: integer, // initial x-coord in scrollRect
yPos: integer, // initial y-coord in scrollRect
scrollAmounts: array, // line, page, dbl-click values
pageThreshhold:integer, // lines before page scrolling
ViewScroll2DScript: function, // called when arrows tapped
ViewScrollDoneScript:function, // called when scroll done
SetArrow: function, // set scroll direction
GetArrow: function, // returns scroll direction
...
}

[p. 7-22]
Button and Box Protos 7
protoTextButton 7
aProtoTextButton := {
_proto: protoTextButton,
viewBounds: boundsFrame,
viewFlags: integer, // viewFlags constants
text: string, // text inside the button
viewFont: fontFlags,
viewFormat: formatFlags,
viewJustify: justificationFlags,
viewTransferMode: integer, // view transfer constants
ButtonClickScript: function, // when button is tapped
ButtonPressedScript: function, // while button is pressed
...
}
protoPictureButton 7
aProtoTextButton := {
_proto: protoPictureButton,
viewBounds: boundsFrame,
viewFlags: integer, // viewFlags constants
icon: bitmap, // bitmap to use for button
viewFormat: formatFlags,
viewJustify: justificationFlags,
ButtonClickScript: function, // when button is tapped
ButtonPressedScript: function, // while button is pressed
...
}
protoInfoButton 7
aProtoInfoButton := {
_proto: protoInfoButton,
viewFlags: integer, // viewFlags constants
viewBounds: boundsFrame,
viewJustify: justificationFlags,
...
}

[p. 7-23]
protoOrientation 7
aProtoOrientation := {
_proto: protoOrientation,
viewFlags: integer, // viewFlags constants
viewBounds: boundsFrame,
viewJustify: justificationFlags,
...
}
protoRadioCluster 7
aProtoRadioCluster := {
_proto: protoRadioCluster,
viewBounds: boundsFrame,
clusterValue: integer, // value of selected button
InitClusterValue: function, // initialize cluster
ViewSetupFormScript: function, // set initial button
ClusterChanged: function, // called upon value change
SetClusterValue: function, // change selected button
...
}
protoRadioButton 7
aProtoRadioButton := {
_proto: protoRadioButton,
viewBounds: boundsFrame,
viewFormat: formatFlags,
text: string, // radio button text label
buttonValue: integer, // identifies button
viewValue: integer, // current value of radio button
...
}
protoPictRadioButton 7
aProtoPictRadioButton := {
_proto: protoPictRadioButton,
viewBounds: boundsFrame,
viewFormat: formatFlags,
viewJustify: justificationFlags,
icon: bitmap, // bitmap for picture button
buttonValue: integer, // identifies button

[p. 7-24]
viewValue: integer, // current value of radio button
ViewDrawScript:function, // to highlight button
...
}
protoCloseBox 7
aProtoCloseBox := {
_proto: protoCloseBox,
viewFlags: integer, // viewFlags constants
viewBounds: boundsFrame,
viewJustify: justificationFlags,
viewFormat: formatFlags,
ButtonClickScript:function, // called before closing
...
}
protoLargeCloseBox 7
aProtoLargeCloseBox := {
_proto: protoLargeCloseBox,
viewFlags: integer, // viewFlags constants
viewBounds: boundsFrame,
viewJustify: justificationFlags,
viewFormat: formatFlags,
ButtonClickScript:function, // called before closing
...
}
protoCheckbox 7
aProtoCheckbox := {
_proto: protoCheckbox,
viewBounds: boundsFrame,
viewFormat: formatFlags,
viewFont: fontFlags, // font for text label
text: string, // the checkbox label
buttonValue: value, // value when box is checked
viewValue: value, // current value (nil=unchecked)
ValueChanged: function, // checkbox value changed
ToggleCheck: function, // toggles checkbox state
...
}

[p. 7-25]
protoRCheckbox 7
aProtoRCheckbox := {
_proto: protoRCheckbox,
viewBounds: boundsFrame,
viewFormat: formatFlags,
viewFont: fontFlags, // font for text label
text: string, // the checkbox label
indent: integer, // pixels to indent box
buttonValue: value, // value when box is checked
viewValue: value, // current value (nil=unchecked)
ValueChanged: function, // checkbox value changed
ToggleCheck: function, // toggles checkbox state
...
}
Selection Tab Protos 7
protoAZTabs 7
aProtoAZTabs := {
_proto: protoAZTabs,
PickLetterScript: function, // tab is tapped
SetLetter: function, // sets tab letter
...
}
protoAZVertTabs 7
aProtoAZVertTabs := {
_proto: protoAZVertTabs,
PickLetterScript: function, // tab is tapped
SetLetter: function, // sets tab letter
...
}
Gauges and Slider Protos 7
protoSlider 7
aProtoSlider := {
_proto: protoSlider,
viewBounds: boundsFrame,

[p. 7-26]
viewValue: integer, // gauge value
minValue: integer, // minimum gauge value
maxValue: integer, // maximum gauge value
ViewSetupFormScript: function, // set initial gauge value
ChangedSlider: function, // slider moved
TrackSlider: function, // viewValue changed
...
}
protoGauge 7
aProtoGauge := {
_proto: protoGauge,
viewBounds: boundsFrame,
viewValue: integer, // gauge value
minValue: integer, // minimum gauge value
maxValue: integer, // maximum gauge value
gaugeDrawLimits: Boolean, // non-nil for gray bg
ViewSetupFormScript: function, // set initial gauge value
...
}
protoLabeledBatteryGauge 7
aProtoLabeledBatteryGauge:= {
_proto: protoLabeledBatteryGauge,
viewBounds: boundsFrame,
...
}
clGaugeView 7
aClGaugeView:= {
viewBounds: boundsFrame,
viewClass: clGaugeView,
viewValue: integer, // value of gauge
viewFlags: integer, // viewFlags constants
viewFormat: formatFlags,
minValue: integer, // min value of gauge
maxValue: integer, // max value of gauge
gaugeDrawLimits: Boolean, // non-nil for gray bg
ViewChangedScript: function, // gauge dragged
ViewFinalChangeScript: function, // gauge changed
...
}

[p. 7-27]
Time Protos 7
protoDigitalClock 7
aProtoDigitalClock := {
_proto: protoDigitalClock,
viewFlags: integer, // viewFlags constants
viewBounds: boundsFrame,
viewJustify: justificationFlags,
increment: integer, // minutes to change on tap
time: integer, // initial or current time
wrapping: Boolean, // non-nil to wrap around day
// boundaries
midnite: Boolean, // non-nil if 0 means midnight
// tomorrow
Refresh: function, // update clock
TimeChanged: function, // called when time is changed
...
}
protoSetClock 7
aProtoSetClock := {
_proto: protoSetClock,
viewBounds: boundsFrame,
viewFlags: integer, // viewFlags constants
viewFormat: formatFlags,
hours: integer, // value set by hour hand
minutes: integer, // value set by minute hand
TimeChanged: function, // called when time is changed
...
}
protoNewSetClock 7
aProtoNewSetClock := {
_proto: protoNewSetClock,
viewBounds: boundsFrame,
viewJustify: justificationFlags,
time: integer, // initial or current time
annotations: array, // four strings to annotate
// the clock face
supressAnnotations:Boolean, // if slot exists, suppress
exactHour: Boolean, // adjust hour markers

[p. 7-28]
Refresh: function, // update clock
TimeChanged: function, // called when time is changed
...
}
protoAMPMCluster 7
aProtoAMPMCluster := {
_proto: protoAMPMCluster,
viewBounds: boundsFrame,
viewJustify: justificationFlags,
time: integer, // specify time--required
...
}
Special View Protos 7
protoDragger 7
aProtoDragger := {
_proto: protoDragger,
viewBounds : boundsFrame,
viewFlags: integer, // viewFlags constants
viewFormat: formatFlags,
noScroll: string, // msg to display if no scrolling
noOverview: string, // msg to display if no overview
...
}
protoDragNGo 7
aProtoDragNGo := {
_proto: protoDragNGo,
viewBounds: boundsFrame,
viewFlags: integer, // viewFlags constants
viewJustify: justificationFlags,
viewFormat: formatFlags,
noScroll: string, // msg to display if no scrolling
noOverview: string, // msg to display if no overview
...
}

[p. 7-29]
protoDrawer 7
aProtoDrawer := {
_proto: protoDrawer,
viewFlags: integer, // viewFlags constants
viewBounds: boundsFrame,
viewFormat: formatFlags,
viewEffect: effectFlags,
showSound: soundFrame,// sound when drawer opens
hideSound: soundFrame,// sound when drawer closes
...
}
protoFloater 7
aProtoFloater := {
_proto: protoFloater,
viewBounds: boundsFrame,
viewFlags: integer, // viewFlags constants
viewJustify:justificationFlags,
viewFormat: formatFlags,
viewEffect: effectFlags,
noScroll: string, // msg to display if no scrolling
noOverview: string, // msg to display if no overview
...
}
protoFloatNGo 7
aProtoFloatNGo := {
_proto: protoFloatNGo,
viewFlags: integer, // viewFlags constants
viewBounds: boundsFrame,
viewJustify: justificationFlags,
viewFormat: formatFlags,
viewEffect: effectFlags,
noScroll: string, // msg to display if no scrolling
noOverview: string, // msg to display if no overview
...
}

[p. 7-30]
protoGlance 7
aProtoGlance := {
_proto: protoGlance,
viewBounds: boundsFrame,
viewJustify: justificationFlags,
viewFormat: formatFlags,
viewFont: fontFlags, // font for text
viewEffect: effectFlags,
viewIdleFrequency: integer, // time view to remain open
text: string, // text to appear in view
...
}
protoStaticText 7
aProtoStaticText:= {
_proto: protoStaticText,
viewBounds: boundsFrame,
viewFlags: integer, // viewFlags constants
text: string, // text to display
viewFont: fontFlags,
viewJustify: justificationFlags,
viewFormat: formatFlags,
viewTransferMode: integer, // view transfer constants
tabs: array, // up to eight tab-stop positions
styles: array, // font information
...
}
View Appearance Protos 7
protoBorder 7
aProtoBorder := {
_proto: protoBorder,
viewBounds: boundsFrame,
viewFlags: integer, // viewFlags constants
viewFormat: formatFlags,
...
}

[p. 7-31]
protoDivider 7
aProtoDivider:= {
_proto: protoDivider,
viewBounds: boundsFrame,
viewFlags: integer, // viewFlags constants
viewFont: fontFlags, // font for text
viewJustify: justificationFlags,
viewFormat: formatFlags,
title: string, // text on divider bar
titleHeight: integer, // height of divider
...
}
protoTitle 7
aProtoTitle := {
_proto: protoTitle,
viewJustify: justificationFlags,
viewFormat: formatFlags,
viewFont: fontFlags,
title: string, // text of title
titleIcon: bitMapFrame,
titleHeight: integer, // height of title
viewTransferMode: integer, // view transfer constants
...
}
Status Bar Protos 7
protoStatus 7
aProtoStatus := {
_proto: protoStatus,
...
}
protoStatusBar 7
aProtoStatusBar := {
_proto: protoStatusBar,
...
}

About Text 8-1
