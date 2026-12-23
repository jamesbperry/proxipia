# Newton Programmer's Guide 2.0, Chapter 8: Text and Ink Input and Display

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 8-1]
This chapter describes how the Newton system handles text and presents interfaces
you can use to work with text in NewtonScript applications.
The material covers the following components of Newton text handling:
■ handwritten text input
■ keyboard text input
■ views for text display
■ fonts for text display
The first section of this chapter, “About Text,” describes the basic terms and
concepts needed to understand text processing on the Newton.
The second section, “Using Text,” describes how to use the various input and
display components to handle text in your applications.
For comprehensive reference information about the text-related constants, data
structures, views, methods, and functions, see “Text and Ink Input and Display
Reference” (page 7-1) in Newton Programmer’s Reference.
About Text 8
This section describes the basic concepts, terms, and processes you need to
understand to work with text in your applications.
About Text and Ink 8
The Newton allows you to process two forms of text input: ink text and
recognized text. This section describes both forms of text input.

[p. 8-2]
When the user writes a line of text on the Newton screen, the Newton system
software performs a series of operations, as follows:
■ The raw data for the input is captured as ink, which is also known as sketch ink
or raw ink.
■ Raw ink is stored as a sequence of strokes or stroke data.
■ If the view in which the ink was drawn is configured for ink text, the recognition
system groups the stroke data into a series of ink words, based on the timing
and spacing of the user’s handwriting. A user can insert, delete, and move ink
words in the same way as recognized text. Ink words can be scaled to various
sizes for display and printing. They can also be recognized at a later time, by a
process known as deferred recognition.
■ If the view in which the ink was drawn supports or is configured for text
recognition, the ink words are processed by the recognition system into
recognized text and displayed in a typeface.
The data describing the handwriting strokes of the ink word are stored as compressed
data in a binary object. This stroke data can be accessed programmatically, using
the stroke bundle methods described in “Recognition” (page 9-1) in Newton
Programmer’s Guide.
The recognition system and deferred recognition are described in “Recognition”
(page 9-1).
Note
To provide maximum user flexibility for your applications, you
are encouraged to allow ink text in all of your input views. ◆
Written Input Formats 8
Ink words can be intermixed with recognized text. This data, normally represented
as rich strings, can be used anywhere that you might expect a standard string.
Each ink word is encoded as a single character in a rich string, as described in
“Rich Strings” (page 8-22).
You should use the rich string format to store data in a soup, because of its
compact representation. You can safely use rich strings with all functions, including
the string functions, which are documented in “Utility Functions” (page 26-1).
Another data format, described in “Text and Styles” (page 8-25), pairs text strings
with style data for viewing in text views.

[p. 8-3]
Caret Insertion Writing Mode 8
Caret insertion writing mode is a text input mode that the user can enable or
disable. When caret insertion mode is disabled, handwritten text is inserted into the
view at the location where it is written. When caret insertion writing mode is
enabled, handwritten text is inserted at the location indicated by the insertion caret,
regardless of where on the screen it is drawn. Caret insertion writing mode is used
automatically for keyboard text entry.
To enable or disable caret insertion writing mode, the user selects or deselects the
“Insert new words at caret” option from the Text Editing Settings slip. You can
display this slip by tapping the Options button in the Recognition Preferences slip.
Applications do not normally need to be aware of whether caret insertion writing
mode is enabled or disabled. The one exception to this is at application startup
time, when you might want to set the initial location of the insertion point. This is
described in “Setting the Caret Insertion Point” (page 8-26).
There are a few caret insertion writing mode routines you can use to implement
your own version of this mode. They are described in “Caret Insertion Writing
Mode Functions and Methods” (page 7-47) in Newton Programmer’s Reference.
Fonts for Text and Ink Display 8
The Newton system software allows you to specify the font characteristics for
displaying text and ink in a paragraph view on the screen. The font information is
stored in a font specification structure known as a font spec. The font specification
for built-in ROM fonts can also be represented in a frame as a packed integer. Both
of these representations are described in “Using Fonts for Text and Ink Display”
(page 8-17).
The system provides a number of functions you can use to access and modify font
attributes. These are described in “Text and Styles” (page 8-25).
About Text Views and Protos 8
There are a number of views and protos to use for displaying text and for receiving
text input. For basic information about views, see “Views” (page 3-1).

[p. 8-4]
The views and protos that you use for text are listed in Table 8-1.
About Keyboard Text Input 8
Your application can provide keyboards and keypads for user text input by creating
an object from one of the keyboard view classes or protos:
■ The clKeyboardView class provides a keyboard-like array of buttons that the
user can tap with the pen to perform an action. This class is described in
“Keyboard Views” (page 8-26).
Table 8-1 Views and protos for text input and display
View or Proto Description
edit view Use the clEditView class for basic text input and display.
Objects of this class can display and/or accept text and
graphic data. The clEditView automatically creates child
clParagraphView views for text input and display and
clPolygonView views for graphic input and display. You
can also include clPictureView views in your
clEditViews.
For more information about this class, see “General Input
Views” (page 8-6).
paragraph views Use the clParagraphView class to display text or to accept
text input.
For more information about this class, see “Paragraph Views”
(page 8-10).
lightweight
paragraph views
If your paragraph view template meets certain criteria, the
Newton system automatically creates a lightweight paragraph
view for you. Lightweight paragraph views are read-only
and use only one font, although they can contain ink. These
views require significantly less memory than do standard
paragraph views.
For more information about lightweight paragraph views, see
“Lightweight Paragraph Views” (page 8-11).
input line protos You can use one of the input line protos to allow the user to
enter a single line of text, as described in “Using Input Line
Protos” (page 8-12).

[p. 8-5]
■ Use one of the keyboard protos to create keyboard views in your applications.
These protos include the protoKeyboard, which creates a keyboard view that
floats above all other views. The keyboard protos are also described in
“Keyboard Views.”
The Keyboard Registry 8
You need to register any custom keyboards or keypads that you create with the
Newton system’s keyboard registry. Caret insertion writing mode is used whenever
the user enters text from a keyboard or keypad. When a registered keyboard or keypad
is opened, the system knows to display the insertion caret at the proper location.
The Newton system also allows you to customize the behavior of the insertion
caret and key presses by calling your application-defined methods whenever an
action occurs in a registered keyboard or keypad.
For more information about the keyboard registry, see “Using the Keyboard
Registry” (page 8-36).
The Punctuation Pop-up Menu 8
The user can tap the insertion caret to display a Punctuation pop-up menu. This
menu, shown in Figure 8-1, provides an easy way to add punctuation when writing
with the stylus.
Figure 8-1 The Punctuation pop-up menu
Choosing any item on the Punctuation pop-up menu inserts the appropriate
character into the text, at the insertion caret. The bent arrow, at the top left, is a
carriage return, and the blank box at the bottom indicates a space.
You can override this menu with your own caret pop-up menu, as described in
“The Caret Pop-up Menu” (page 8-38).

[p. 8-6]
Compatibility 8
One of the significant advances in software functionality in the Newton 2.0 system
is the capacity to process ink in most views, which includes deferred recognition
and the ability to mix text and ink together in rich string. This expands the behavior
provided by Newton 1.x machines, which generally process written input
immediately for recognition and display the resulting word in a typeface.
These additional capabilities made it necessary to extend the Recognition menu.
The Newton 2.0 Recognition menu adds more input options and replaces the
toggling Recognizer buttons of the Newton 1.x status bar.
The Newton 2.0 system also behaves slightly differently when merging text into
paragraph views. When caret insertion writing mode is disabled, paragraphs no
longer automatically insert carriage returns or tabs. This is true regardless of
whether the user is entering text or ink words.
With Newton System 2.0, you can include images in your edit views. Edit views
(clEditView) can now contain picture views (clPictureView) as child views
Any ink written on a 1.x machine can be dragged into a Newton System 2.0
paragraph and automatically converted into an ink word.
Notes, text, or ink moved from a Newton 1.x to a Newton with the 2.0 system
works correctly without any intervention. However, the reverse is not true: you
cannot insert a a card with 2.0 or later data into a 1.x machine.
The expando protos have become obsolete. These are protoExpandoShell,
protoDateExpando, protoPhoneExpando, and protoTextExpando.
These protos are still supported for 1.x application compatibility, but should not be
used in new applications.
Using Text 8
This section describes how to use various features of text input and display on the
Newton and provides examples of some of these features.
Using Views and Protos for Text Input and Display 8
This section describes the different views and protos to use in your applications for
text input and display.
General Input Views 8
The clEditView view class is used for a view that can display and/or accept text
and graphic data. Views of the clEditView class contain no data directly;

[p. 8-7]
instead, they have child views that contain the individual data items. Text items
are contained in child views of the class clParagraphView and graphics are
contained in child views of the class clPolygonView.
A view of the clEditView class includes the following features:
■ Automatic creation of clParagraphView or clPolygonView children as
the user writes or draws in the view. These child views hold the data the user writes.
■ Support for inclusion of clPictureView views, which are used for images.
■ Text and shape recognition, selection, and gestures such as scrubbing, copying
to clipboard, pasting from clipboard, duplicating, and others, as controlled by
the setting of the viewFlags slot. The initial recognition is handled by the
clEditView. A child clParagraphView or clPolygonView is created
and that child view handles subsequent editing of the data.
■ Drag and drop handling. A child view can be dragged (moved or copied) out of
the clEditView and dropped into another clEditView, whose child it then
becomes. Other views can be configured to handle data dragged from a
clEditView, as described in “Views” (page 3-1).
■ Clipboard support. A clParagraphView or clPolygonView child view can
be dragged (moved or copied) to the clipboard, from which it can be pasted into
another clEditView or clView, whose child it becomes.
■ Automatic resizing of clParagraphView child views to accommodate added
input. This feature is controlled by the vCalculateBounds flag in the
viewFlags slot of those child views.
■ Automatic addition of new words to existing paragraphs when caret insertion
writing mode is disabled.
Views of the class clEditView are intended for user input of text, shape, image,
and ink data. Consequently, views of this class expect that any child views have
been defined and created at run time, not predefined by templates created in NTK.
If you need to include predefined child views in a clEditView, use the
ViewSetupChildrenScript method of the clEditView to define the child
views and set up the stepChildren array. You might need to do this, for
example, if you store the data for child views in a soup, and you need to retrieve
the data and rebuild the child views at run time. For more information, see
“Including Editable Child Views in an Input View” (page 8-9).
The default font for a clParagraphView created by a clEditView is the font
selected by the user on the Styles palette in the system.
The default pen width for a clPolygonView created by a clEditView is the
width set by the user on the Styles palette.
The slots of clEditView are described in “General Input View (clEditView)”
(page 7-12) in Newton Programmer’s Reference.

[p. 8-8]
Here is an example of a template defining a view of the clEditView class:
editor := {...
viewClass: clEditView,
viewBounds: {left:0, top:0, right:200, bottom:200},
viewFlags: vVisible+vAnythingAllowed,
viewFormat: vfFillWhite+vfFrameBlack+vfPen(1)+
vfLinesLtGray,
viewLineSpacing: 20,
// methods and other view-specific slots
viewSetupFormScript: func()...
...}
System Messages in Automatically Created Views 8
When a child view is automatically created by a clEditView, the vNoScripts
flag is set in the viewFlags slot of the child view. This flag prevents system
messages from being sent to a view.
This behavior is normally desirable for automatically created views, because they
have no system message-handling methods and the system saves time by not
sending the messages to them.
If you want to use one of these views in a manner that requires it to receive system
messages, you need to remove the vNoScripts flag from the viewFlags slot of
the view.
Creating the Lined Paper Effect in a Text View 8
A view of the clEditView class can appear simply as a blank area in which the
user writes information. However, this type of view usually contains a series of
horizontal dotted lines, like lined writing paper. The lines indicate to the user that
the view accepts input. To create the lined paper effect, you must set the following
slots appropriately:
viewFormat Must include one of the vfLines… flags. This activates the
line display.
viewLineSpacing
Sets the spacing between the lines, in pixels.
viewLinePattern
Optional. Sets a custom pattern that is used to draw the lines
in the view. In the viewFormat slot editor in NTK, you
must also set the Lines item to Custom to signal that
you are using a custom pattern. (This sets the
vfCustom<<vfLinesShift flag in the viewFormat
slot.)
Patterns are binary data structures, which are described in the
next section.

[p. 8-9]
Defining a Line Pattern 8
You can define a custom line pattern for drawing the horizontal lines in a paragraph
view. A line pattern is an eight-byte binary data structure with the class 'pattern.
To create a binary pattern data structure on the fly, use the following
NewtonScript trick:
myPattern := SetClass( Clone("\uAAAAAAAAAAAAAAAA"),
'pattern );
This code clones a string, which is already a binary object, and changes its class to
'pattern. The string is specified with hex character codes whose binary representation creates the pattern. Each two-digit hex code creates one byte of the pattern.
Including Editable Child Views in an Input View 8
For a child view of a clEditView to be editable, you need to follow certain rules:
■ The child view must reside in the viewChildren slot of the clEditView.
You cannot store a child view’s template in the stepChildren slot, as NTK
normally does.
■ The child view must contain a viewStationery slot with an appropriate
value, depending on the view class and data type. The acceptable values are
shown in Table 8-2:
■ Add the child view templates to the viewChildren array of the edit view and
open the view or send it the RedoChildren message. Alternatively, you can
add the child view with the AddView method and then send the Dirty message
to the edit view.
Table 8-2 viewStationery slot value for clEditView children
View class View data type
Value of
viewStationery slot
clParagraphView text 'para
clPolygonView recognized
graphics
'poly
clPolygonView ink 'ink
clPictureView bitmap or
picture object
'pict

[p. 8-10]
IMPORTANT
You store view templates (not view objects) in the
viewChildren array of an edit view. ▲
Paragraph Views 8
The clParagraphView class displays text or accepts text input. It includes the
following features:
■ Text recognition
■ Text correction
■ Text editing, including scrubbing, selection, copying to the clipboard, pasting
from the clipboard, and other gestures, including duplicating, as controlled by
the setting of the viewFlags slot.
■ Automatic word-wrapping.
■ Support for the caret gesture, which adds a space or splits a word.
■ Clipping of text that won’t fit in the view. (An ellipsis is shown to indicate text
beyond what is visible.)
■ Use of ink and different text fonts (styles) within the same paragraph.
■ Tab-stop alignment of text.
■ Automatic resizing to accommodate added text (when this view is enclosed in a
clEditView). This feature is controlled by the vCalculateBounds flag in
the viewFlags slot.
■ Automatic addition of new words written near the view when this view is
enclosed in a clEditView and caret insertion writing mode is disabled.
The slots of clParagraphView are described in “Paragraph View
(clParagraphView)” (page 7-15) in Newton Programmer’s Reference.
Note that you don’t need to create paragraph views yourself if you are accepting
user input inside a clEditView. Just provide a clEditView and when the user
writes in it, the view automatically creates paragraph views to hold text.
The following is an example of a template defining a view of the
clParagraphView class:
dateSample := {...
viewClass: clParagraphView,
viewBounds: {left:50, top:50, right:200, bottom:70},
viewFlags: vVisible+vReadOnly,
viewFormat: vfFillWhite,
viewJustify: oneLineOnly,
text: "January 24, 1994",

[p. 8-11]
// 8 chars of one font, 3 chars of another, 5 chars
// of another
styles: [8, 18434, 3, 12290, 5, 1060865],
...}
Paragraph views are normally lined to convey to the user that the view accepts text
input. To add the lined paper effect to paragraph views, see “Creating the Lined
Paper Effect in a Text View” (page 8-8).
Lightweight Paragraph Views 8
When you create a template using the clParagraphView class, and that
template is instantiated into a view at run time, the system may create a specialized
kind of paragraph view object, called a lightweight paragraph view. Lightweight
paragraph views have the advantage of requiring much less memory than do
standard paragraph views.
The system automatically creates a lightweight paragraph view instead of a
standard paragraph view if your template meets the following conditions:
■ The view must be read-only, which means that its viewFlags slot contains the
vReadOnly flag.
■ The view must not include any tabs, which means that the template does not
contain the tabs slot.
■ The view must not include multiple font styles, which means that the template
does not contain the styles slot; however, the view can contain a rich string in
its text slot. For information about rich strings, see “Rich Strings” (page 8-22).
■ The viewFlags slot of the view must not contain the following flags:
vGesturesAllowed, vCalculateBounds.
Note
Lightweight paragraph views can contain ink. ◆
Most paragraph views look the same after they are instantiated; that is, there is
not normally a way to tell whether a particular paragraph view is a standard or a
lightweight view. However, ink displayed in a lightweight paragraph view is
displayed in a fixed font size.
Note
When laying out text in a lightweight paragraph view, the
viewLineSpacing value is ignored. This is not generally a
problem, since the line spacing dotted lines are normally used to
indicate that the text can be edited, and text in a lightweight
paragraph cannot be edited. ◆

[p. 8-12]
Once a lightweight paragraph view has been instantiated, you cannot dynamically
change the view flags to make it an editable view, or add multistyled text by
providing a styles slot, since this type of view object doesn’t support these
features. If you need this functionality for an existing lightweight paragraph view,
you’ll have to copy the text out of it into an editable paragraph view.
Using Input Line Protos 8
Input line protos provide the user with single lines in which to enter data. There are
four input line protos available:
■ protoInputLine is a one-line input field that defines a simple paragraph
view in which the text input is left-justified.
■ protoRichInputLine is the text and ink equivalent of protoInputLine.
■ protoLabelInputLine is a one-line input field that includes a text label and
can optionally include a pop-up menu known as a picker.
■ protoRichLabelInputLine is the text and ink equivalent of
protoLabelInputLine.
protoInputLine 8
This proto defines a view that accepts any kind of text input and is left-justified.
Below is an example of a what a protoInputLine looks like on the
Newton screen:
The protoInputLine is based on a view of the clParagraphView class. It
has no child views.
The following is an example of a template using protoInputLine:
myInput := {...
_proto: protoInputLine,
viewJustify: vjParentRightH+vjParentBottomV,
viewLineSpacing: 24,
viewBounds: SetBounds( -55, -33, -3, -3),
...}
The slots of the protoInputLine are described in “protoInputLine” (page 7-17)
in Newton Programmer’s Reference.
protoRichInputLine 8
This proto works exactly like protoInputLine. The only difference is that
protoRichInputLine allows mixed ink and text input, as determined by the
current user recognition preferences.

[p. 8-13]
The slots of protoRichInputLine are described in “protoRichInputLine”
(page 7-19) in Newton Programmer’s Reference.
protoLabelInputLine 8
This proto defines a view that features a label, accepts any kind of input, and is
left-justified. The protoLabelInputLine can optionally include a picker.
When the protoLabelInputLine does include a picker, the user selects a
choice from the picker. That choice is entered as the text in the input line, and is
marked with a check mark in the picker.
Figure 8-2 shows an example of a protoLabelInputLine with and without the
picker option:
Figure 8-2 An example of a protoLabelInputLine
The protoLabelInputLine is based on a view of the clParagraphView
class. It has two child views:
■ The labelLine child view uses the protoStaticText proto to create the
static text label and to activate the picker if the proto includes one.
■ The entryLine child view uses the protoInputLine proto to create the
input field into which the user writes text. The text value entered into this field is
stored in the text slot of this view.
You can have your label input line protos remember a list of recent items. To do
this, assign a symbol that incorporates your developer signature to the 'memory
slot of your prototype. The system automatically maintains the list of recent
items for your input line. To access the list, use the same symbol with the
AddMemoryItem, AddMemoryItemUnique, GetMemoryItems, and
GetMemorySlot functions, which are described in “Utility Functions” (page 26-1).
Picker option

indicated by

diamond
Example of a picker displayed after lable is tapped.

Check mark indicates the currently selected choice.
Simple protLableInputLine (no picker option)

[p. 8-14]
IMPORTANT
You can programmatically access the value of the text slot for
the protoLabelInputLine with the expression
entryLine.text. If you update the text slot programmatically, you need to call the SetValue function to ensure that the
view is updated. Below is an example:
SetValue(entryLine, 'text, "new text")]
▲
The following is an example of a template using protoLabelInputLine:
labelLine := {...
_proto: protoLabelInputLine,
viewBounds: {top: 90, left: 42, right: 194, bottom: 114},
label: "Who",
labelCommands: ["Me", "You", "Us", 'pickseparator,
 "Them", "No one"],
curLabelCommand: 0,
...}
The slots of the protoLabelInputLine are described in “protoLabelInputLine”
(page 7-19) in Newton Programmer’s Reference.
protoRichLabelInputLine 8
This proto works exactly like protoLabelInputLine. The only difference is
that protoRichLabelInputLine allows mixed ink and text input, as
determined by the current user recognition preferences.
The slots of the protoRichLabelInputLine are described in
“protoRichLabelInputLine” (page 7-22) in Newton Programmer’s Reference.
Displaying Text and Ink 8
In addition to knowing about the views and protos that you can use for displaying
text and ink, you should understand how text and ink are displayed. This involves
the use of fonts, text styles, and rich strings. This section describes these objects
and how you can use them in your applications to control the display of text and ink.
Text and Ink in Views 8
When the user draws with the pen on the Newton screen, pen input data is captured
as ink, which is also known as sketch ink or raw ink.
What happens with the raw ink depends upon the configuration of the view in
which the input action was performed and the choices that the user made in the

[p. 8-15]
Recognition menu. The view configuration is defined by the view flags and the
(optional) recognition configuration (recConfig) frame of the view. The
Recognition menu is shown in Figure 8-3.
Figure 8-3 The Recognition menu
When the viewFlags input flags and the recConfig frame of the view are set to
accept both text and ink, the Recognition menu choices control what kind of data is
inserted into the paragraph view.
Note that you can limit the choices that are available in the Recognition menu of
your application, though this is rarely necessary or advisable.
The Recognition menu, recognition view flags, and the recognition configuration
frame are described in “Recognition” (page 9-1).
Mixing Text and Ink in Views 8
Some views require textual input and cannot accept ink words. The recognition
controls are not used by these text-only views, in which writing is always
recognized and inserted as text. If the user drops an ink word into a text-only field,
the ink word is automatically recognized before control returns to the user.
Edit views can handle both ink words and sketch ink. If an edit view receives an
ink word, it either merges that word into an existing paragraph view or creates a
new view for the ink word. If an edit view receives sketch ink, it creates a polygon
view for the ink drawing.
You can also create fields that accepts only ink words. However, if the user types or
drops recognized text into such a field, the recognized text remains recognized text.
You can set a paragraph view to accept either text or ink input with the
following settings:
viewClass: clParagraphView,
viewFlags: vVisible + vClipping + vClickable +
vGesturesAllowed + vCharsAllowed +
vNumbersAllowed,
recConfig: rcInkOrText

[p. 8-16]
Note
The view flags are described in “Views” (page 3-1). The
recognition view flags are described in “Recognition”
(page 9-1). ◆
Although raw ink is intended mostly for drawing, the user can still write with raw
ink by choosing “Sketches” from the Recognition menu. The recognizer
automatically segments raw ink into ink words. The raw ink can subsequently be
recognized, using deferred recognition. Unlike ink text, raw ink is not moved or
resized after it is written.
When raw ink from a 1.x system is dragged into a paragraph view, each piece of
ink is automatically converted into an ink word. This conversion is not reversible.
Note
You can use one of two representations for text and ink that are
mixed together. The first and more common representation is as a
rich string, as described in “Rich Strings” (page 8-22). The second
representation, used in paragraph views, is as a text string with a
corresponding series of matching style runs. This representation,
which is used for editing operations in paragraph views, is
described in “Text and Styles” (page 8-25). ◆
Ink Word Scaling and Styling 8
Ink words are drawn using the pen thickness that the user specifies in the Styles
menu. After the ink words are drawn, they are scaled by the system software. The
scaling value is specified in the Text Editing Settings menu, which the user can
access by choosing Preferences from the Recognition menu.
The standard values for scaling ink words are 50 percent, 75 percent, and 100 percent.
After the system performs scaling, it assigns a font style and size to the ink word.
The initial style is plain. The initial size is proportional to the x-height of the ink
word, as estimated by the recognizer. This size is defined so that an ink word of a
certain size will be roughly the same size as a text word displayed in a font of that
size. For example, an ink word of size 12 is drawn at roughly the same size as a
text word in a typical 12-point font, as shown in Figure 8-4. The ink words in
Figure 8-4 were first scaled to 50 percent of their written size.
Figure 8-4 Resized and recognized ink

[p. 8-17]
You can modify the size at which ink words are displayed in two ways: by
changing the scaling percentage or the font size. For example, suppose that you
draw an ink word and the system calculates its font size, as written, at 36 point. If
your ink text scaling is set to 50 percent, the ink word is displayed at half of the
written size, which makes its font size 18 point. If you subsequently change the
scaling of that ink word to 100 percent, its font size changes to 36 point.
If the user applies deferred recognition to the ink words, the recognized text is
displayed in the current font family, size, and style, as specified in the Styles menu.
Note
There is a maximum ink word size. Ink words are scaled to the
smaller of what would be produced by the selected scaling
percentage or the maximum size. ◆
Constraining Font Style in Views 8
You can override the use of styles in a paragraph view so that all of the text in the
paragraph is displayed with a certain font specification. To do this, use the
viewFont slot of the paragraph view along with two of the text view flags.
If you include vFixedTextStyle in the text flags for a paragraph view, all
recognized text in the view is displayed using the font family, point size, and
character style specified for viewFont. This is the normal behavior for input fields.
If you include vFixedInkTextStyle in the text flags for a paragraph view, all
ink words in the view are displayed using the point size and character style
specified for viewFont. Note that the font family does not affect the display of
ink words.
Note
Using the vFixedTextStyle or vFixedInkTextStyle flags
does not modify the 'styles slot of the view. However, if you
use either of these flags, the system does not allow the user to
change the text style for your paragraph view. ◆
The text view flags are described in “Text Flags” (page 7-2) in Newton
Programmer’s Reference.
Using Fonts for Text and Ink Display 8
Whenever recognized text is drawn on the Newton screen, the system software
examines the font specification associated with the text to determine how to draw
the text. The font specification includes the font family name, the font style, and
the point size for the text. You can specify a font with a font frame or with a packed
integer; both of these formats are described in this section.

[p. 8-18]
The constants you can use in font specifications are shown in “Font Constants for
Packed Font Integer Specifications” (page 7-4) in Newton Programmer’s Reference.
The Font Frame 8
A font frame has the following format:
{family: familyName, face: faceNumber, size: pointSize}
For familyName, you can specify a symbol corresponding to one of the available
built-in fonts, which are shown in Table 8-3.
For faceNumber, you can specify a combination of the values shown in Table 8-4:
Table 8-3 Font family symbols
Symbol Font Family
'espy Espy (system) font
'geneva Geneva font
'newYork New York font
'handwriting Casual (handwriting) font
Table 8-4 Font style (face) values
Constant Value Font face
kFaceNormal 0x000 Normal font
kFaceBold 0x001 Bold font
kFaceItalic 0x002 Italic font
kFaceUnderline 0x004 Underline font
kFaceOutline 0x008 Outline font
kFaceSuperScript 0x080 Superscript font
kFaceSubscript 0x100 Subscript font

[p. 8-19]
Note
Apple recommending using the normal, bold, and underline font
styles. The other styles do not necessarily display well on
Newton screens. ◆
For pointSize, use an integer that specifies the point size value.
The Packed Integer Font Specification 8
You can specify a font in one 30-bit integer. A packed integer font specification
uses the lower 10 bits for the font family, the middle 10 bits for the font size, and
the upper 10 bits for the font style. Since only the ROM fonts have predefined font
family number constants, you can only specify ROM fonts in a packed value.
Using the Built-in Fonts 8
The system provides several constants you can use to specify one of the built-in fonts.
These constants are listed in Table 8-5. The fonts shown in the table can be specified
by the constant (usable at compile time only), by their font frame, or by an integer
value that packs all of the font information into an integer (sometimes this is what
you see at run time if you examine a viewFont slot in the NTK Inspector).
Table 8-5 Built-in font constants
Constant Font frame Integer value
ROM_fontsystem9 {family:'espy,
face:0, size:9}
9216
ROM_fontsystem9bold {family:'espy,
face:1, size:9}
1057792
ROM_fontsystem9underline {family:'espy,
face:4, size:9}
4203520
ROM_fontsystem10 {family:'espy,
face:0, size:10}
10240
ROM_fontsystem10bold {family:'espy,
face:1, size:10}
1058816
ROM_fontsystem10underline {family:'espy,
face:4, size:10}
4204544
ROM_fontsystem12 {family:'espy,
face:0, size:12}
12288
ROM_fontsystem12bold {family:'espy,
face:1, size:12}
1060864
continued

[p. 8-20]
ROM_fontsystem12underline {family:'espy,
face:4, size:12}
4206592
ROM_fontsystem14 {family:'espy,
face:0, size:14}
14336
ROM_fontsystem14bold {family:'espy,
face:1, size:14}
1062912
ROM_fontsystem14underline {family:'espy,
face:4, size:14}
4208640
ROM_fontsystem18 {family:'espy,
face:0, size:18}
18432
ROM_fontsystem18bold {family:'espy,
face:1, size:18}
1067008
ROM_fontsystem18underline {family:'espy,
face:4, size:18}
4212736
simpleFont9 {family:'geneva,
face:0, size:9}
9218
simpleFont10 {family:'geneva,
face:0, size:10}
10242
simpleFont12 {family:'geneva,
face:0, size:12}
12290
simpleFont18 {family:'geneva,
face:0, size:18}
18434
fancyFont9 or
userFont9
{family:'newYork,
face:0, size:9}
9217
fancyFont10 or
userFont10
{family:'newYork,
face:0, size:10}
10241
fancyFont12 or
userFont12
{family:'newYork,
face:0, size:12}
12289
fancyFont18 or
userFont18
{family:'newYork,
face:0, size:18}
18433
continued
Table 8-5 Built-in font constants (continued)
Constant Font frame Integer value

[p. 8-21]
The integers in Table 8-5 are derived by packing font family, face, and size
information into a single integer value. Each NewtonScript integer is 30 bits in
length. In packed font specifications, the lower 10 bits hold the font family, the
middle 10 bits hold the font size, and the upper 10 bits hold the font style.
These three parts added together specify a single font in one integer value. You can
use the constants listed in Table 8-6 at compile time to specify all of the needed information. To do this, add one constant from each category together to yield a complete
font specification. At run time, of course, you’ll need to use the integer values.
editFont10 {family:'handwriting,
 face:0, size:10}
10243
editFont12 {family:'handwriting,
 face:0, size:12}
12291
editFont18 {family:'handwriting,
 face:0, size:18}
18435
Table 8-6 Font packing constants
Constant Value Description
Font Family
(none defined) 0 Identifies the System font (Espy)
tsFancy 1 Identifies the New York font
tsSimple 2 Identifies the Geneva font
tsHWFont 3 Identifies the Casual (Handwriting)
font
Font Size
tsSize(pointSize) pointSize << 10 Specify the point size of the font in
pointSize
Font Face
tsPlain 0 Normal font
tsBold 1048576 Bold font
continued
Table 8-5 Built-in font constants (continued)
Constant Font frame Integer value

[p. 8-22]
Note that the “Casual” font uses the symbol 'handwriting for its font family.
You can use the MakeCompactFont function at runtime to create a packed
integer value from a specification of the font family, font size, and font face. You
can only specify ROM fonts with the packed integer format. Here is an example:
fontValue := MakeCompactFont('tsSimple, 12, tsItalic)
If the font specified by the three parameters does not belong to a ROM font family,
MakeCompactFont returns a font frame instead.
The MakeCompactFont function is described in “MakeCompactFont”
(page 7-28) in Newton Programmer’s Reference.
Rich Strings 8
Rich strings store text strings and ink in a single string. If you application supports
user-input text or ink, you can use rich strings to represent all user data. You can
convert between the text and styles pairs in paragraph views and rich strings. Text
and styles pair are described in “Text and Styles” (page 8-25).
Rich strings are especially useful for storing text with embedded ink in a soup. You
can use the rich string functions, described in “Rich String Functions” (page 8-24),
to work with rich strings.
The system software automatically handles rich strings properly, including their
use in performing the following operations:
■ screen display
■ sorting and indexing
■ concatenation with standard functions such as StrConcat and ParamStr,
described in “Utility Functions” (page 26-1)
■ measuring
tsItalic 2097152 Italic font
tsUnderline 4194304 Underlined normal font
tsOutline 8388608 Outline font
tsSuperScript 134217728 Superscript font
tsSubScript 268435456 Subscript font
Table 8-6 Font packing constants (continued)
Constant Value Description

[p. 8-23]
Important Rich String Considerations 8
Although the Newton system software allows you to use rich strings anywhere that
plain strings are used, there are certain considerations to be aware of when using
rich strings. These include:
■ Do not use functions that are not rich-string-aware. These include the Length,
SetLength, BinaryMunger, and StuffXXX functions.
■ Use the StrLen function to find the length of a string.
■ Use the StrMunger function to perform operations that modify the length of a
string, such as appending or deleting characters.
■ Do not assume that the rich string terminator character is the last character in a
rich string object.
■ Do not truncate a rich string by inserting a string terminator character into
the string.
■ Do not assign characters into a rich string, due to the presence of ink placeholder characters. Use the SetChar function instead of direct assignment.
■ Do not use undocumented string functions, which are not guaranteed to work
with rich strings.
Using the Rich String Storage Format 8
Ink data is embedded in rich strings by inserting a placeholder character in the
string for each ink word. Data for each ink word is stored following the string
terminator character.
Each ink word is represented in the text portion of the rich string by the special
character kInkChar (0xF700), which is a reserved Unicode character value.
The ink data for all ink words in the string follows the string terminator character.
The final 32 bits in a rich string encode information about the rich string.
Note
The string in the 'text slot of a paragraph view uses the
kParaInkChar (0xF701) character as a placeholder character
instead of the kInkChar code. The 'text slot string is not a
rich string but might contain ink word placeholders. See “Text and
Styles” (page 8-25) for more information. ◆
Automatic Conversion of Rich Strings 8
Text is automatically converted from the rich string format to a text/styles pair whenever a paragraph is opened and the SetValue function is called with a rich string.
When a paragraph view is opened, the 'text slot is first examined to determine
whether or not the text contains any embedded ink. If so, new versions of the

[p. 8-24]
view’s 'text and 'styles slots are generated and placed in the context frame of
the view.
When SetValue is called with a string parameter that is a rich string, it is
automatically decoded into a text and style pair. The result is stored in the view
frame of the paragraph view.
Rich String Functions 8
You can use the rich string functions to convert and work with rich strings. Each of
these functions, shown in Table 8-7, is described in “Rich String Functions and
Methods” (page 7-31) in Newton Programmer’s Reference.
Table 8-7 Rich string functions
Function or method name Description
MakeRichString Converts the data from two slots into a rich
string. MakeRichString uses the text
from the 'text slot of the view and the
styles array from the 'styles slot of the
view.
DecodeRichString Converts a rich string into a frame containing
a 'text slot and a 'styles slot. These
slots can be placed in a paragraph view for
editing or viewing.
ExtractRangeAsRichString Returns a rich string for a range of text
from a paragraph view.
IsRichString Determines if a string is a rich string
(i.e., contains ink).
view:GetRichString Returns the text from a paragraph view as a
rich string or plain string, depending on
whether the paragraph view contains
any ink.
StripInk Strips any ink from a rich string. Either
removes the ink words or replaces each
with a specified replacement character
or string.

[p. 8-25]
Text and Styles 8
Within a paragraph view, text is represented in two slots: the 'text slot and the
'styles slot. The 'text slot contains the sequence of text characters in the
paragraph, including an instance of the kParaInkChar placeholder character
(0xF701) for each ink word.
The 'styles slot specifies how each text run is displayed in the paragraph. A
text run is a sequence of characters that are all displayed with the same font
specification. The 'styles slot consists of an array of alternating length and style
information: one length value and one style specification for each text run. For ink
words, the length value is always 1, and the style specification is a binary object
that contains the ink data.
For example, consider the paragraph text shown in Figure 8-5.
Figure 8-5 A paragraph view containing an ink word and text
In the paragraph view shown in Figure 8-5, the 'text slot contains the following
sequence of Unicode characters:
'T' 'r' 'y' ' ' 0xF701 'o' 'n' 'e'
The 'styles slot for this paragraph consists of the following array:
styles: [4, 12289, 1, <inkData, length 42>, 4, 12289]
The first pair of values in the array, (4, 12289), covers the word “Try” and the
space that follows it. The length value, 4, specifies that the text run consists of four
characters. The packed integer font specification value 12289 specifies plain,
12-point, New York.
The second pair of values in the array, (1, inkData), covers the ink word. The
length value is 1, which is always the case for ink words. The value inkData is a
binary object that contains the compressed data for the handwritten “this” that is
part of the text in the paragraph view. The data is automatically extracted from the
tablet data as part of a preliminary recognition process that precedes word recognition.
The third and final pair of values in the 'styles slot array, (4, 12289), covers
the word “one” and the space that precedes it. This text run is 4 characters long and
is displayed 12 points high in the plain version of the New York font family.
Note
The packed integer font specification values
are shown in Table 8-6 (page 8-21). ◆

[p. 8-26]
Setting the Caret Insertion Point 8
When you application starts up, you might want to establish the insertion point for
keyboard entry in caret insertion writing mode. There are three functions that you
can use for this purpose:
■ to establish the insertion point in an input field, use the SetKeyView function,
which is described in “SetKeyView” (page 7-43) in Newton Programmer’s
Reference.
■ to establish the insertion point in an edit view, use the PositionCaret
function, which is described in “PositionCaret” (page 7-49) in Newton
Programmer’s Reference.
■ to establish the insertion point in an edit view or paragraph, you can use the
SetCaretInfo function, which is described in “SetCaretInfo” (page 7-50) in
Newton Programmer’s Reference.
Using Keyboards 8
You can provide the user with on-screen keyboard input in your applications using
the built-in keyboard views. You can also define new keyboard views and register
them with the system, which will activate caret input when these views are opened.
Keyboard Views 8
There are four different floating keyboards built into the system root view. Each of
the built-in keyboards can be accessed as a child of the root with a symbol.
To use the full alphanumeric keyboard, which is shown in Figure 8-6, use the
symbol 'alphaKeyboard.
Figure 8-6 The built-in alphanumeric keyboard

[p. 8-27]
To use the numeric keyboard, which is shown in Figure 8-7, use the symbol
'numericKeyboard.
Figure 8-7 The built-in numeric keyboard
To use the phone keyboard, which is shown in Figure 8-8, use the symbol
'phoneKeyboard.
Figure 8-8 The built-in phone keyboard
To use the time and date keyboard, which is shown in Figure 8-9, use the symbol
'dateKeyboard.
Figure 8-9 The built-in time and date keyboard
An on-screen keyboard can be opened by the user with a double tap on an input
field. The kind of keyboard displayed is determined by what type of input field is
recognized. For example, a field in which only numbers are recognized would use
the numeric keyboard. The user can also open a keyboard from the corrector
pop-up list, which appears when you correct a recognized word.

[p. 8-28]
If you want to open one of these keyboards programmatically, use code like the
following to send it the Open message:
Getroot().alphaKeyboard:Open()
The keystrokes entered by the user are sent to the current key receiver view.
There can be only one key receiver at a time, and only views of the classes
clParagraphView and clEditView can be key receiver views. When a
keyboard is open, a caret is shown in the key receiver view at the location where
characters will be inserted.
The keyboard views are based on clKeyboardView, which is described in
“Keyboard View (clKeyboardView)” (page 7-35) in Newton Programmer’s
Reference.
Using Keyboard Protos 8
The keyboard protos to provide users of your applications with on-screen
keyboards with which to enter text. The following keyboard protos are available:
■ protoKeyboard provides a standard keyboard view that floats above all
other views.
■ protoKeypad allows you to define a customized floating keyboard.
■ protoKeyboardButton includes a keyboard button in a view.
■ protoSmallKeyboardButton includes a small keyboard button
in a view.
■ protoAlphaKeyboard provides an alphanumeric keyboard that you can
include in a view.
■ protoNumericKeyboard provides a numeric keyboard that you can include
in a view.
■ protoPhoneKeyboard provides a phone keyboard that you can include in
a view.
■ protoDateKeyboardButton provides a time and date keyboard that you can
include in a view.
protoKeyboard 8
This proto creates a keyboard view that floats above all other views. It is centered
within its parent view and appears in a location that won’t obscure the
key-receiving view (normally, the view to which the keystrokes from the keyboard
are to be sent). The user can drag the keyboard view by its drag-dot to a different
location, if desired. Figure 8-10 shows an example of what a protoKeyboard
looks like on the screen.

[p. 8-29]
Figure 8-10 An example of a protoKeyboard
This proto enables the caret (if it is not already visible) in the key-receiving view
while the keyboard is displayed. Characters corresponding to tapped keys are
inserted in the key-receiving view at the insertion bar location. The caret is disabled
when the keyboard view is closed.
This proto is used in conjunction with protoKeypad to implement a floating
keyboard. The protoKeyboard proto defines the parent view, and
protoKeypad is a child view that defines the key characteristics.
protoKeypad 8
This proto defines key characteristics for a keyboard view (clKeyboardView
class). It also contains functionality that automatically registers an open keyboard
view with the system. If you want to get this behavior in your custom keyboard,
use protoKeypad.
You use this proto along with protoKeyboard to implement a floating keyboard.
The view using the protoKeypad proto should be a child of the view using the
protoKeyboard proto.
protoKeyboardButton 8
This proto is used to include the keyboard button in a view. This is the same keyboard
button shown on the status bar in the notepad. Tapping the button causes the onscreen keyboard to appear. If the keyboard is already displayed, a picker listing
available keyboard types is displayed. The user can tap one to open that keyboard.
Figure 8-11 shows an example of the keyboard button.
Figure 8-11 The keyboard button

[p. 8-30]
protoSmallKeyboardButton 8
This proto is used to include a small keyboard button in a view. Tapping the button
causes the on-screen keyboard to appear. If the keyboard is already displayed, a
picker listing available keyboard types is displayed. The user can tap one to open
that keyboard.
Figure 8-12 shows an example of the small keyboard button.
Figure 8-12 The small keyboard button
protoAlphaKeyboard 8
This proto is used to include an alphanumeric keyboard in a view. This is the same
as the 'alphaKeyboard keyboard view provided in the root view, as described in
“Keyboard Views” (page 8-26). An example of protoAlphaKeyboard is shown
in Figure 8-6 (page 8-26).
protoNumericKeyboard 8
This proto is used to include a numeric keyboard in a view. This is the same as the
'numericKeyboard keyboard view provided in the root view, as described in
“Keyboard Views” (page 8-26). An example of protoNumericKeyboard is
shown in Figure 8-7 (page 8-27).
protoPhoneKeyboard 8
This proto is used to include a phone keyboard in a view. This is the same as the
'phoneKeyboard keyboard view provided in the root view, as described in
“Keyboard Views” (page 8-26). An example of protoPhoneKeyboard is shown
in Figure 8-8 (page 8-27).
protoDateKeyboard 8
This proto is used to include a time and date keyboard in a view. This is the same
as the 'dateKeyboard keyboard view provided in the root view, as described in
“Keyboard Views” (page 8-26). An example of protoDateKeyboard is shown
in Figure 8-9 (page 8-27).
Defining Keys in a Keyboard View 8
When you define a keyboard view, you need to specify the appearance and behavior
of each key in the keyboard. This section presents the definition of an example
keyboard view, which is shown in Figure 8-13 (page 8-31).

[p. 8-31]
The Key Definitions Array 8
Each keyboard view contains a key definitions array, which determines the layout
of the individual keys in the keyboard. The key definitions array is an array of rows.
Each row is an array of values that looks like this:
row0 := [ rowHeight, rowMaxKeyHeight,
 key0Legend, key0result, key0Descriptor,
 key1Legend, key1result, key1Descriptor,
 key2Legend, key2result, key2Descriptor,
 ...
 ]
The first two elements describe the height to allot for the row (rowHeight) and the
height of the tallest key in the row (rowMaxKeyHeight), in key units. These two
measurements are often the same, but they may differ. Key units are described in
“Key Dimensions” (page 8-35).
Next in the row array is a series of three elements for each key in the row:
■ keyLegend
■ keyResult
■ keyDescriptor
These values are described in the following sections.
Figure 8-13 shows the example keyboard view that is used to explain key definition
in this section.
Figure 8-13 A generic keyboard view
The following is the view definition of the keyboard shown in Figure 8-13. The
values in the row arrays are explained in the remainder of this section.
row0 := [ keyVUnit, keyVUnit,
 "1",1, keyHUnit+keyVUnit+keyFramed+2*keyInsetUnit+keyAutoHilite,
 "2",2, keyHUnit+keyVUnit+keyFramed+2*keyInsetUnit+keyAutoHilite
 "3",3, keyHUnit+keyVUnit+keyFramed+2*keyInsetUnit+keyAutoHilite ];

[p. 8-32]
row1 := [ keyVUnit, keyVUnit,
 "4",4, keyHUnit+keyVUnit+keyFramed+2*keyInsetUnit+keyAutoHilite,
 "5",5, keyHUnit+keyVUnit+keyFramed+2*keyInsetUnit+keyAutoHilite,
 "6",6, keyHUnit+keyVUnit+keyFramed+2*keyInsetUnit+keyAutoHilite ];
row2 := [ keyVUnit, keyVUnit,
 "7",7, keyHUnit+keyVUnit+keyFramed+2*keyInsetUnit+keyAutoHilite,
 "8",8, keyHUnit+keyVUnit+keyFramed+2*keyInsetUnit+keyAutoHilite,
 "9",9, keyHUnit+keyVUnit+keyFramed+2*keyInsetUnit+keyAutoHilite ];
row3 := [ keyVUnit, keyVUnit,
 "*",$*, keyHUnit+keyVUnit+keyFramed+2*keyInsetUnit+keyAutoHilite,
 "0",0, keyHUnit+keyVUnit+keyFramed+2*keyInsetUnit+keyAutoHilite,
 "#",$#, keyHUnit+keyVUnit+keyFramed+2*keyInsetUnit+keyAutoHilite ];
keypad := {...
viewClass: clKeyboardView,
viewBounds: {left:65, top:65, right:153, bottom:145},
viewFlags: vVisible+vClickable+vFloating,
viewFormat: vfFrameBlack+vfFillWhite+vfPen(1),
keyDefinitions: [ row0, row1, row2, row3 ], // defined above
keyPressScript: func (key)
begin
Print("You pressed " & key);
end,
...}
The Key Legend 8
The key legend specifies what appears on the keycap. It can be one of the following
types of data:
■ nil, in which case the key result is used as the legend.
■ A string, which is displayed centered in the keycap.
■ A character constant, which is displayed centered in the keycap.
■ A bitmap object, which is displayed centered in the keycap.
■ An integer. The number is displayed centered in the keycap and is used directly
as the key result, unless the keyResultsAreKeycodes slot is set to true, as
described in the next section.
■ A method. The method is evaluated and its result is treated as if it had been
specified as the legend.

[p. 8-33]
■ An array. An element of the array is selected and treated as one of the above
data types. The index of the array element is determined by the value of the
keyArrayIndex slot (which can be changed dynamically). Note that arrays of
arrays are not allowed here, but an array can include any combination of other
data types.
The Key Result 8
The key result is the value returned when the key is pressed. This value is passed as
a parameter to the keyPressScript method. If this method doesn’t exist, the
result is converted (if possible) into a sequence of characters that are posted as key
events to the key receiver view.
The key result element can be one of the following types of data:
■ A string, character constant, or bitmap object, which is simply returned.
■ An integer, which is returned. Alternately, if the keyResultsAreKeycodes
slot is set to true, the integer is treated as a key code. In this case, the character
corresponding to the specified key code is returned. If you are using keycodes,
make sure to register your keyboard by including the kKbdUsesKeycodes
view flag.
See Figure 8-14 (page 8-34) for the numeric key codes returned by each of the
keys on a keyboard.
■ A method. The method is evaluated and its result is treated as if it had been
specified as the result.
■ An array. An element of the array is selected and treated as one of the above
data types. The index of the array element is determined by the value of the
keyArrayIndex slot (which can be changed dynamically). Note that arrays of
arrays are not allowed, but an array can include any combination of other
data types.

[p. 8-34]
Figure 8-14 Keyboard codes
The Key Descriptor 8
The appearance of each key in a keyboard is determined by its key descriptor. The
key descriptor is a 30-bit value that determines the key size, framing, and other
characteristics. The descriptor is specified by combining any of the constants
shown in Table 8-8.
Table 8-8 Key descriptor constants
keySpacer Nothing is drawn in this space; it is a spacer, not a key.
keyAutoHilite Highlight this key when it is pressed.
keyInsetUnit Inset this key’s frame a certain number of pixels within its
space. Multiply this constant by the number of pixels you
want to inset, from 0-7 (for example, keyInsetUnit*3).
continued
F13 F14 F15 num

lock
caps

lock
scroll

lock
= /
789
456
123
0 .
_
+
num

lock
del
help
ins
home page
up
end page

down
enter
esc F1 F2 F3 F4 F9 F10 F11 F12 F5 F6 F7 F8
alt alt
234 5 6 7 89 0
@ # % ^ & ( ) +
Q W ER TY UI OP
AS DF GH J KL
ZX C VB N M
$
control
{
[ ]
}
?
, . /
=
: " ; '
control
shift
caps

lock
tab
option option
shift
delete
return
1 clear `
35 7A 78 63 76
72 73 74
75 77 79
7B 7D 7C
7E
47 51 4B 43
59 5B 5C 4E
56 57 58 45
54
41
4C
52
53 55
37 37
12 13 14 15 17 16 1A 1C 19 1D
0C 0D
 0E 0F 11 10 20 22 1F 23
00 01 02 03 05 04 26 28 25
07 08 09 0B 2D 2E 2B
21 1E
2F 2C 38
29
32 1B 33 18
30
39 27 24
38 06
31 3A
2A
3B 3A
7F7F 60 61 62 64 65 6D 67 6F 69 6B 71
3B
~ !

[p. 8-35]
Key Dimensions 8
The width and height of keys are specified in units, not pixels. A key unit is not a
fixed size, but is used to specify the size of a key relative to other keys. The width
of a unit depends on the total width of all keys in the view and on the width of the
view itself. Key widths and heights can be specified in whole units, half units,
quarter units, and eighth units.
When it is displayed, the whole keyboard is scaled to fit entirely within whatever
size view bounds you specify for it.
To fit the whole keyboard within the width of a view, the total unit widths are
summed for each row, and the scaling is determined based on the widest row. This
row is scaled to fit within the view width, giving an equal pixel width to each
whole key unit. A similar process is used to scale keys vertically to fit within the
height of a view.
Fractional key units (half, quarter, eighth), when scaled, must be rounded to an
integer number of pixels, and thus may not be exactly the indicated fraction of a
whole key unit. For example, if the keys are scaled to fit in the view bounds,
a whole key unit ends up to be 13 pixels wide. This means that a key specified to
have a width of 1 3/8 units (keyHUnit+keyHEighth*3) is rounded to 13 + 5, or
18 pixels, which is not exactly 1 3/8 *13.
keyFramed Specify the thickness of the frame around the key. Multiply
this constant by the number of pixels that you want to use
for the frame thickness, from 0-3.
keyRoundingUnit Specify the roundedness of the frame corners. Multiply this
constant by the number of pixels that you want to use for
the corner radius, from 0-15, zero being square.
keyLeftOpen No frame line is drawn along the left side of this key.
keyTopOpen No frame line is drawn along the top side of this key.
keyRightOpen No frame line is drawn along the right side of this key.
keyBottomOpen No frame line is drawn along the bottom side of this key.
keyHUnit
keyHHalf
keyHQuarter
keyHEighth
A combination of these four constants specifies the
horizontal dimension of the key in units. For details,
see the next section.
keyVUnit
keyVHalf
keyVQuarter
keyVEighth
A combination of these four constants specifies the
vertical dimension of the key in units. For details, see
the next section.
Table 8-8 Key descriptor constants (continued)

[p. 8-36]
Key dimensions are specified by summing a combination of horizontal and vertical
key unit constants within the keyDescriptor. For example, to specify a key that
is 2 3/4 units wide by 1 1/2 units high, specify these constants for
keyDescriptor:
keyHUnit*2 + keyHQuarter*3 + keyVUnit + keyVHalf
Using the Keyboard Registry 8
If your application includes its own keyboard, you need to register it with the system
keyboard registry. This makes it possible for the system to call any keyboard-related
functions that you have defined and to handle the insertion caret properly.
The RegisterOpenKeyboard method of a view is for registering a keyboard for
use with that view.
Use the UnregisterOpenKeyboard method of a view to remove the keyboard
view from the registry. If the insertion caret is visible, calling this method hides it.
Note
The system automatically unregisters the keyboard when the
registered view is hidden or closed. The protokeypad proto
also automatically handles registration for you in its
viewSetupDoneScript. You do not need to call the
UnregisterOpenKeyboard method in these cases. ◆
You can use the OpenKeypadFor function to open a context-sensitive keyboard
for a view. This function first attempts to open the keyboard defined in the view’s
_keyboard slot. If the view does not define a keyboard in that slot,
OpenKeypadFor determines if the view allows only a single type of input, such
as date, time, phone number, or numbers. If so, OpenKeypadFor opens the
appropriate built-in keyboard for that input type. If none of these other conditions
is met, OpenKeypadFor opens the alphaKeyboard keyboard for the view.
Note
The Newton System Software uses the OpenKeypadFor
function to open a context-sensitive keyboard when the user
double-taps on a view in which a _keyboard slot is defined. ◆
Theses methods and functions, as well as several others you can use with the
keyboard registry in your applications, are described in “Keyboard Registry
Functions and Methods” (page 7-44) in Newton Programmer’s Reference.
Defining Tabbing Orders 8
You can define the tabbing order for an input view with the _tabChildren slot,
which contains an array of view paths.

[p. 8-37]
Each view path must specify the actual view that accepts the input. An example of
a suitable path is shown here:
'myInputLine, 'myLabelInputLine.entryLine
When the user tabs through this list, it loops from end to beginning and, with
reverse-tabbing, from beginning to end.
You can use the _tabParent slot to inform the system that you want tabbing in a
view restricted to that view. Each view in which _tabParent is non-nil defines a
tabbing context. This makes it possible to have several views on the screen at once
with independent tabbing within each view. In this case, the user must tap in
another view to access the tabbing order in that view.
For example, in Figure 8-15, there are two independent tabbing orders. The first
consists of the input lines that contain the text “One,” “Two,” “Three,” and “Four”.
The second tabbing order consists of the input lines that contain the text “Five”
and “Six.”
Figure 8-15 Independent tabbing orders within a parent view
The user taps in any of the top four slots; thereafter, pressing the tab key on a keypad
or external keyboard moves among the four slots in that tabbing order. If the user
taps one of the bottom two slots, the tab key jumps between those two slots.
The slots _tabParent and _tabChildren can coexist in a view, but the
_tabChildren slot takes precedence in specifying the next key view. If the
current view does not define the _tabParent slot, the search moves upward from
the current view until one of the following conditions is met:
■ a view descended from protoInputLine with a _tabParent slot is found.
■ a protofloater view is found

[p. 8-38]
■ a view descended from protoInputLine with the vApplication flag set in
the viewFlags slot
The Caret Pop-up Menu 8
Normally, when the user taps the insertion caret, the system-provided Punctuation
pop-up Menu opens. However, you can override this with a pop-up menu of your
own creation.
When the user taps the insertion caret, the system starts searching for a slot named
_caretPopup. The search begins in the view owning the caret, and follows both
the proto and parent inheritance paths. The default Punctuation pop-up is stored in
the root view.
The _caretPopup slot must hold a frame containing two slots. The first slot,
pop, defines a list of pop-up items suitable for passing to DoPopup. The second
slot must contain a pickActionScript. If not, control passes to the punctuation
pop-up, which has its own version of the pickActionScript. This routine then
inserts a string, corresponding to the selected character at the caret, by using the
function PostKeyString.
Handling Input Events 8
You sometimes need to respond to input events that occur in text views. This
section describes how to test for a selection hit and respond to keystrokes and
insertion events.
Testing for a Selection Hit 8
After the user taps the screen, you can determine if the point “hits” a specific
character or word in a paragraph view.
The view:PointToCharOffset method returns the offset within the paragraph
that is closest to the point (x, y). This method is described in “PointToCharOffset”
(page 7-51) in Newton Programmer’s Reference.
The view:PointToWord method returns a frame that indicates the position of
the word within the paragraph that is closest to the point (x, y). This method is
described in “PointToWord” (page 7-52) in Newton Programmer’s Reference.
Note
Both of these functions return nil if the view is not a paragraph
view. Also, the point you are testing must correspond to a visible
position within the paragraph view; you cannot hit-test on
off-screen portions of a view. ◆

[p. 8-39]
Summary of Text 8
Text Constants and Data Structures 8
Text Flags 8
vWidthIsParentWidth (1 << 0)
vNoSpaces (1 << 1)
vWidthGrowsWithText (1 << 2)
vFixedTextStyle (1 << 3)
vFixedInkTextSTyle (1 << 4)
vExpectingNumbers (1 << 9)
Font Family Constants for Use in Frames 8
'espy
'geneva
'newYork
'handwriting
Font Face Constants for Use in Frames 8
kFaceNormal 0x000
kFaceBold 0x001
kFaceItalic 0x002
kFaceUnderline 0x004
kFaceOutline 0x008
kFaceSuperScript 0x0080
kFaceSubScript 0x100
Built-in Font Constants 8
ROM_fontsystem9 9216
ROM_fontsystem9bold 1057792
ROM_fontsystem9underline 4203520
ROM_fontsystem10 10240
ROM_fontsystem10bold 1058816

[p. 8-40]
ROM_fontsystem10underline 4204544
ROM_fontsystem12 12288
ROM_fontsystem12bold 1060864
ROM_fontsystem12underline 4206592
ROM_fontsystem14 14336
ROM_fontsystem14bold 1062912
ROM_fontsystem14underline 4208640
ROM_fontsystem18 18432
ROM_fontsystem18bold 1067008
ROM_fontsystem18underline 4212736
simpleFont9 9218
simpleFont10 10242
simpleFont12 12290
simpleFont18 18434
fancyFont9 or
userFont9 9217
fancyFont10 or
userFont10 10241
fancyFont12 or
userFont12 12289
fancyFont18 or
userFont18 18433
editFont10 10243
editFont12 12291
editFont18 18435
Font Family Constants for Packed Integer Font Specifications 8
tsFancy 1
tsSimple 2
tsHWFont 3

[p. 8-41]
Font Face Constants for Packed Integer Font Specifications 8
tsPlain 0
tsBold 1048576
tsItalic 2097152
tsUnderline 4194304
tsOutline 8388608
tsSuperScript 134217728
tsSubScript 268435456
Keyboard Registration Constants 8
kKbdUsesKeyCodes 1
kKbdTracksCaret 2
kKbdforInput 4
Key Descriptor Constants 8
keySpacer (1 << 29)
keyAutoHilite (1 << 28)
keyInsetUnit (1 << 25)
keyFramed (1 << 23)
keyRoundingUnit (1 << 20)
keyLeftOpen (1 << 19)
keyTopOpen (1 << 18)
keyRightOpen (1 << 17)
keyBottomOpen (1 << 16)
keyHUnit (1 << 11)
keyHHalf (1 << 10)
keyHQuarter (1 << 9)
keyHEighth (1 << 8)
keyVUnit (1 << 3)
keyVHalf (1 << 2)
keyVQuarter (1 << 1)
keyVEighth (1 << 0)

[p. 8-42]
Keyboard Modifier Keys 8
kIsSoftKeyboard (1 << 24)
kCommandModifier (1 << 25)
kShiftModifier (1 << 26)
kCapsLockModifier (1 << 27)
kOptionsModifier (1 << 28)
kControlModifier (1 << 29)
Views 8
clEditView 8
aClEditView:= {
viewBounds: boundsFrame,
viewFlags: constant,
viewFormat: formatFlags,
viewLineSpacing: integer,
viewLinePattern: integer,
view:EditAddWordScript(form, bounds)
NotesText(childArray)
...
}
clParagraphView 8
aClEditView:= {
viewBounds: boundsFrame,
viewFont: fontFrame,
text: string,
viewFlags: constant,
viewFormat: formatFlags,
viewJustify: constant,
tabs: array, // tab stops
styles: array, // style runs
textFlags: constant,
copyProtection: constant,
...
}

[p. 8-43]
clKeyboardView 8
aClEditView:= {
_noRepeat: constant,
viewBounds: boundsFrame,
keyDefinitions: array, // defines key layout
viewFlags: constant,
viewFormat: constant,
keyArrayIndex: array, // key legends
keyHighlightKeys: array, // keys to highlight
keyResultsAreKeycodes: Boolean,
keyReceiverView: view, // view for keystrokes
keySound: soundFrame,
keyPressScript: function
...
}
Protos 8
protoInputLine 8
aprotoInputLine:= {
_proto : protoInputLine,
viewBounds: boundsFrame,
viewFlags: constant,
text: string,
viewFont: constant,
viewJustify: constant,
viewFormat: constant,
viewTransferMode: constant,
viewLineSpacing: integer,
viewLinePattern: binary, // 8-byte pattern
memory: symbol,
viewChangedScript: function.
...
}
protoRichInputLine 8
aprotoRichInputLine:= {
_proto : protoRichInputLine,
viewBounds: boundsFrame,
viewFlags: constant,

[p. 8-44]
text: string,
viewFont: constant,
viewJustify: constant,
viewFormat: constant,
viewTransferMode: constant,
viewLineSpacing: integer,
viewLinePattern: binary, // 8-byte pattern
memory: symbol,
viewChangedScript: function,
...
}
protoLabelInputLine 8
aprotoLabelInputLine:= {
_proto : protoLabelInputLine,
viewBounds: boundsFrame,
entryFlags: constant,
label: string,
labelFont: constant,
labelCommands: array, // strings for list
curLabelCommand: integer,
indent: integer,
viewLineSpacing: integer,
viewLinePattern: binary, // 8-byte pattern
textSetup: function,
updateText: function,
textChanged: function,
setLabelText: function,
setLabelCommands: function,
labelClick: function,
labelActionScript: function,
...
}
protoRichLabelInputLine 8
aprotoRichLabelInputLine:= {
_proto : protoRichLabelInputLine,
viewBounds: boundsFrame,
entryFlags: constant,
label: string,

[p. 8-45]
labelFont: constant,
labelCommands: array, // strings for list
curLabelCommand: integer,
indent: integer,
viewLineSpacing: integer,
viewLinePattern: binary, // 8-byte pattern
textSetup: function,
updateText: function,
textChanged: function,
setLabelText: function,
setLabelCommands: function,
labelClick: function,
labelActionScript: function,
...
}
protoKeyboard 8
aprotoKeyboard:= {
_proto : protoKeyboard,
saveBounds: boundsFrame,
freeze: Boolean,
...
}
protoKeypad 8
aprotoKeypad:= {
_proto : protoKeypad,
keyDefinitions: array, // defines key layout
viewFont: constant,
viewFormat: constant,
keyArrayIndex: integer,
keyHighlightKeys: Boolean,
keyResultsAreKeycodes: Boolean,
keyReceiverView: constant,
keySound: constant,
keyPressScript: function,
...
}

[p. 8-46]
protoKeyboardButton 8
aprotoKeyboardButton:= {
_proto : protoKeyboardButton,
viewFlags: constant,
viewBounds: boundsFrame,
viewJustify: constant,
defaultKeyboard symbol,
...
}
protoSmallKeyboardButton 8
aprotoSmallKeyboardButton:= {
_proto : protoSmallKeyboardButton,
viewFlags: constant,
viewBounds: boundsFrame,
viewJustify: constant,
current: symbol,
...
}
protoAlphaKeyboard 8
aprotoAlphaKeyboard:= {
_proto : protoAlphaKeyboard,
viewBounds: boundsFrame,
viewJustify: constant,
...
}
protoNumericKeyboard 8
aprotoNumericKeyboard:= {
_proto : protoNumericKeyboard,
viewBounds: boundsFrame,
viewJustify: constant,
...
}

[p. 8-47]
protoPhoneKeyboard 8
aprotoPhoneKeyboard:= {
_proto : protoPhoneKeyboard,
viewBounds: boundsFrame,
viewJustify: constant,
...
}
protoDateKeyboard 8
aprotoDateKeyboard:= {
_proto : protoDateKeyboard,
viewBounds: boundsFrame,
viewJustify: constant,
...
}
Text and Ink Display Functions and Methods 8
This section summarizes the functions and methods you can use to work with text
and ink in your applications.
Functions and Methods for Edit Views 8
view:EditAddWordScript(form, bounds)
NotesText(childArray)
Functions and Methods for Measuring Text Views 8
TextBounds(rStr, fontSpec, viewBounds)
TotalTextBounds(paraSpec, editSpec)
Functions and Methods for Determining View Ink Types 8
AddInk(edit, poly)
ViewAllowsInk(view)
ViewAllowsInkWords(view)

[p. 8-48]
Font Attribute Functions and Methods 8
FontAscent(fontSpec)
FontDescent(fontSpec)
FontHeight(fontSpec)
FontLeading(fontSpec)
GetFontFace(fontSpec)
GetFontFamilyNum(fontSpec)
GetFontFamilySym(fontSpec)
GetFontSize(fontSpec)
MakeCompactFont(family, size, face)
SetFontFace(fontSpec, newFace)
SetFontFamily(fontSpec, newFamily)
SetFontParms (fontSpec, whichParms)
SetFontSize(fontSpec, newSize)
Rich String Functions and Methods 8
DecodeRichString(richString, defaultFontSpec)
view:ExtractRangeAsRichString(offset, length)
view:GetRichString()
IsRichString(testString)
MakeRichString(text, styleArray)
StripInk(richString, replaceString)
Functions and Methods for Accessing Ink in Views 8
GetInkAt(para, index)
NextInkIndex(para, index)
ParaContainsInk(para)
PolyContainsInk(poly)

[p. 8-49]
Keyboard Functions and Methods 8
This section summarizes the functions and methods that you can use to work with
keyboards in your applications.
General Keyboard Functions and Methods 8
GetCaretBox()
view:KeyboardInput()
KeyIn(keyCode, down)
PostKeyString(view, keyString)
SetKeyView(view, offset)
Keyboard Registry Functions and Methods 8
KeyboardConnected()
OpenKeyPadFor(view)
RegGlobalKeyboard(kbdSymbol, kbdTemplate)
view:RegisterOpenKeyboard(flags)
UnRegGlobalKeyboard(kbdSymbol)
view:UnregisterOpenKeyboard()
Caret Insertion Writing Mode Functions and Methods 8
GetRemoteWriting()
SetRemoteWriting(newSetting)
Insertion Caret Functions and Methods 8
GetCaretInfo()
GetKeyView()
view:PositionCaret(x, y, playSound)
SetCaretInfo(view, info)
Application-Defined Methods for Keyboards 8
ViewCaretChangedScript(view, offset, length)

[p. 8-50]
Input Event Functions and Methods 8
This section summarizes the functions and methods that you can use to work with
input events in your applications.
Functions and Methods for Hit-Testing 8
view:PointToCharOffset(x,y)
view:PointToWord(x,y)
Functions and Methods for Handling Insertions 8
view:HandleInsertItems(insertSpec)
InsertItemsAtCaret(insertSpec)
Functions and Methods for Handling Ink Words 8
GetInkWordInfo(inkWord)
view:HandleInkWord(strokeBundle)
view:HandleRawInk(strokeBundle)
Application-Defined Methods for Handling Ink in a View 8
view:ViewInkWordScript(strokeBundle)
view:ViewRawInkScript(strokeBundle)

About the Recognition System 9-1
