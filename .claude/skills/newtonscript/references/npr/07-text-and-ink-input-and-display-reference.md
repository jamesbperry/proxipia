# Newton Programmer's Reference 2.0, Chapter 7: Text and Ink Input and Display Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 7-1]
This chapter provides reference information for all the constants, data
        structures, methods, and functions available for your working with text in
        your applications.

Text Constants and Data Structures
        This section describes the constants and data structures you can use in your
        applications to work with text.

[p. 7-2]
Text Flags
The text flags listed below are view flags you can use to specify information
about text in views.

Constant                           Value
vWidthIsParentWidth                (1 << 0)
vNoSpaces                          (1 << 1)
vWidthGrowsWithText                (1 << 2)
vFixedTextStyle                    (1 << 3)
vFixedInkTextSTyle                 (1 << 4)
vExpectingNumbers                  (1 << 9)

Constant descriptions
vWidthIsParentWidth
                The view’s width is the same as that of its parent view.
vNoSpaces       Do not insert spaces between words.
vWidthGrowsWithText
                Causes the right horizontal boundary of the view to
                extend only as far as the widest line of text in the
                paragraph. This flag can only be used for paragraph
                views that are children of an edit view.
vFixedTextStyle
                The font family, point size, and style of the viewFont
                are applied to all recognized text in the paragraph.
vFixedInkTextSTyle
                The font point size and style of the viewFont are
                applied to all ink words in the paragraph.
vExpectingNumbers
                Causes ink words to be scaled based on the assumption
                that they represent numbers rather than lowercase
                letters. Use for numeric fields in which the
                vNumbersAllowed flag is not set.

[p. 7-3]
Font Constants for Use in Frames
This section describes the constants you can use to specify fonts in font
frames.

Font Family Constants
Use these font family constants to specify the font family in NewtonScript
font frames.

Symbol                         Font Family
'espy                         Espy (system) font
'geneva                       Geneva font
'newYork                      New York font
'handwriting                  Casual (handwriting) font

Font Face Constants
Use these font face constants to specify the font face in NewtonScript font
frames.

Constant                       Value
kFaceNormal                   0x000
kFaceBold                     0x001
kFaceItalic                   0x002
kFaceUnderline                0x004
kFaceOutline                  0x008
kFaceSuperScript              0x080
kFaceSubScript                0x100

[p. 7-4]
Constant descriptions
kFaceNormal                   Plain font face
kFaceBold                     Bold font face
kFaceItalic                   Italic font face
kFaceUnderline                Underlined font face
kFaceOutline                  Outlined font face
kFaceSuperScript              Superscripted font face
kFaceSubScript                Subscripted font face

Font Constants for Packed Font Integer Specifications 7
This section describes the constants you can use to specify font information
in packed font integer specifications.

Built-in Fonts
The built-in font constants allow you to use a single integer value to specify
one of the fonts built into the Newton system, including the font family, font
face, and font size.

Constant                                   Value
ROM_fontsystem9                            9216
ROM_fontsystem9bold                        1057792
ROM_fontsystem9underline                   4203520
ROM_fontsystem10                           10240
ROM_fontsystem10bold                       1058816
ROM_fontsystem10underline                  4204544
ROM_fontsystem12                           12288
ROM_fontsystem12bold                       1060864
ROM_fontsystem12underline                  4206592
ROM_fontsystem14                           14336
ROM_fontsystem14bold                       1062912

[p. 7-5]
Constant                                   Value
ROM_fontsystem14underline                  4208640
ROM_fontsystem18                           18432
ROM_fontsystem18bold                       1067008
ROM_fontsystem18underline                  4212736
simpleFont9                                9218
simpleFont10                               10242
simpleFont12                               12290
simpleFont18                               18434
fancyFont9 or userFont9                    9217
fancyFont10 or userFont10                  10241
fancyFont12 or userFont12                  12289
fancyFont18 or userFont18                  18433
editFont10                                 10243
editFont12                                 12291
editFont18                                 18435

Constant descriptions
ROM_fontsystem9
               9-point, plain face, Espy font
ROM_fontsystem9bold
               9-point, boldface, Espy font
ROM_fontsystem9underline
               9-point, underline face, Espy font
ROM_fontsystem10
               10-point, plain face, Espy font
ROM_fontsystem10bold
               10-point, boldface, Espy font
ROM_fontsystem10underline
               10-point, underline face, Espy font

[p. 7-6]
ROM_fontsystem12
               12-point, plain face, Espy font
ROM_fontsystem12bold
               12-point, boldface, Espy font
ROM_fontsystem12underline
               12-point, underline face, Espy font
ROM_fontsystem14
               14-point, plain face, Espy font
ROM_fontsystem14bold
               14-point, boldface, Espy font
ROM_fontsystem14underline
               14-point, underline face, Espy font
ROM_fontsystem18
               18-point, plain face, Espy font
ROM_fontsystem18bold
               18-point, boldface, Espy font
ROM_fontsystem18underline
               18-point, underline face, Espy font
simpleFont9    9-point, plain face, Geneva font
simpleFont10   10-point, plain face, Geneva font
simpleFont12   12-point, plain face, Geneva font
simpleFont18   18-point, plain face, Geneva font
fancyFont9 (userFont9)
               9-point, plain face, New York font
fancyFont10 (userFont10)
                10-point, plain face, New York font
fancyFont12 (userFont12)
                12-point, plain face, New York font
fancyFont18 (userFont18)
                18-point, plain face, New York font
editFont10      10-point, plain face, handwriting font
editFont12      12-point, plain face, handwriting font
editFont18      18-point, plain face, handwriting font

[p. 7-7]
Font Family Constants
Use these font family constants to specify the family ID in a packed integer
font specification.

Constant descriptions
(none)                 The Espy (system) font
tsFancy                The New York font
tsSimple               The Geneva font
tsHWFont               The Casual (handwriting) font

Font Face Constants for Packed Integer Font Specifications
Use these font face constants to specify the font face in a packed integer font
specification.

Constant                 Value
tsPlain                  0
tsBold                   1048576
tsItalic                 2097152
tsUnderline              4194304
tsOutline                8388608
tsSuperScript            134217728
tsSubScript              268435456

Constant descriptions
tsPlain                Plain font face
tsBold                 Bold font face
tsItalic               Italic font face
tsUnderline            Underlined font face
tsOutline              Outlined font face
tsSuperScript          Superscripted font face
tsSubScript            Subscripted font face

[p. 7-8]
Keyboard Constants
This section describes the constants you can use with keyboard views.

Keyboard Registration Constants
When you register a keyboard, you can specify these flags to define how the
keyboard is used.

Constant                       Value
kKbdUsesKeyCodes               1
kKbdTracksCaret                2
kKbdforInput                   4

Constant descriptions
kKbdUsesKeyCodes
                The keyboard is key code–based, which means that the
                system has to redraw the view whenever the Shift,
                Option, or another modifier key is pressed on this or
                any other key code–based view. This is because a single
                key map is used for all keyboard views.
kKbdTracksCaret
                The ViewCaretChangedScript method of the
                keyboard view is called whenever the caret changes
                position.
kKbdforInput    The insertion caret is activated when this keyboard
                opens, if the caret was not already active. Use this when
                your keyboard provides input capabilities.

[p. 7-9]
Key Descriptor Constants
The key descriptor constants specify the appearance of each key in a
keyboard.

Constant                     Value
keySpacer                    (1 << 29)
keyAutoHilite                (1 << 28)
keyInsetUnit                 (1 << 25)
keyFramed                    (1 << 23)
keyRoundingUnit              (1 << 20)
keyLeftOpen                  (1 << 19)
keyTopOpen                   (1 << 18)
keyRightOpen                 (1 << 17)
keyBottomOpen                (1 << 16)
keyHUnit                     (1 << 11)
keyHHalf                     (1 << 10)
keyHQuarter                  (1 << 9)
keyHEighth                   (1 << 8)
keyVUnit                     (1 << 3)
keyVHalf                     (1 << 2)
keyVQuarter                  (1 << 1)
keyVEighth                   (1 << 0)

Constant descriptions
keySpacer              Nothing is drawn in this space; it is a spacer, not a key.
keyAutoHilite          Highlight this key when it is pressed.
keyInsetUnit           Inset this key’s frame a certain number of pixels within
                       its space. Multiply this constant by the number of pixels
                       you want to inset, from 0-7.

[p. 7-10]
keyFramed              The thickness of the frame around the key. Multiply this
                       constant by the number of pixels you want to use for the
                       frame thickness, a value in the range 0-3.
keyRoundingUnit
                       The roundedness of the frame corners. Multiply this
                       constant by the number of pixels you want to use for the
                       corner radius, from 0-15, zero being square.
keyLeftOpen            No frame line is drawn along the left side of this key.
keyTopOpen             No frame line is drawn along the top side of this key.
keyRightOpen           No frame line is drawn along the right side of this key.
keyBottomOpen          No frame line is drawn along the bottom side of this key.
keyHUnit               Used in a key dimensions formula to specify horizontal
                       units.
keyHHalf               Defines a number of half-units.
keyHQuarter            Defines a number of quarter-units.
keyHEighth             Defines a number of eighth-units.
keyVUnit               Used in a key dimensions formula to specify vertical
                       units.
keyVHalf               Defines a number of half-units.
keyVQuarter            Defines a number of quarter-units.
keyVEighth             Defines a number of eighth-units.

Note
See “Defining Keys in a Keyboard View” (page 8-30) in
Newton Programmer’s Guide for more information about the
keyHUnit, keyHHalf, keyHQuarter, keyHEighth,
keyVUnit, keyVHalf, keyVQuarter, and keyVEighth
constants. ◆

[p. 7-11]
Keyboard Modifier Keys
Use the keyboard modifier key constants to determine which modifier keys
have been pressed or when a character is “delivered” from a keyboard.

Constant                         Value
kIsSoftKeyboard                  (1 << 24)
kCommandModifier                 (1 << 25)
kShiftModifier                   (1 << 26)
kCapsLockModifier                (1 << 27)
kOptionsModifier                 (1 << 28)
kControlModifier                 (1 << 29)

Constant descriptions
kIsSoftKeyboard
               If true, the character was entered on a “soft” keyboard;
               if not, the character was entered on an external
               keyboard.
kCommandModifier
               If true, the Command key was in effect.
kShiftModifier If true, the Shift key was in effect.
kCapsLockModifier
               If true, the Caps Lock key was in effect.
kOptionsModifier
               If true, the Option key was in effect.
kControlModifier
               If true, the Control key was in effect.

Line Patterns
A line pattern, which you use for customizing the display of the ruling lines
in an edit or paragraph view, is an 8-byte binary data structure with the class
'pattern.

[p. 7-12]
The bit pattern of the bytes defines which pixels are turned on in the line. A
        typical line pattern is defined as shown here:

        myPattern := SetClass( Clone("\uAAAAAAAAAAAAAAAA"),
                                'pattern );
        This code clones a string, which is already a binary object, and changes its
        class to 'pattern. The string is specified with hex character codes whose
        binary representation creates the pattern. Each 2-digit hex code creates one
        byte of the pattern.
        When the line is drawn, the first bit of the pattern is aligned with the first
        pixel of the line. The pattern is repeated as necessary.

        The Rich String Format
        The rich string format lets you embed ink data in a text string. The location
        of each ink word in the string is indicated by a placeholder character
        (0xF700 or 0xF701), and the data for each ink word is stored after the string
        terminator character at the end of the string. The final 32 bits in a rich string
        also have special meaning.

Text Views and Protos
        This section describes the views and protos that you can use to display text
        and receive text input.

        General Input View (clEditView)
        The clEditView class is used to accept text input. The clEditView class
        contains no data. When it receives input it creates child views—a
        clParagraphView to hold text or ink text and a clPolygonView to hold
        graphics or raw ink.

[p. 7-13]
You can also add pictures to clEditView views. To add a picture to a
clEditView, you need to create an appropriate template and add that
template to the view’s viewChildren.
For a list of the features provided by clEditView, see “General Input
Views” (page 8-6) in Newton Programmer’s Guide. The same section provides
an example of a template that defines a view of the clEditView class.

Slot descriptions
viewBounds              Set to the size and location where you want the view to
                        appear.
viewFlags               The default setting is vVisible. You will most likely
                        want to set additional flags to control the recognition
                        behavior of the view.
viewFormat              Optional. The default setting is:
                        vfFillWhite + vfFrameBlack + vfPen(1).
viewLineSpacing
                        Sets the spacing between the lines, in pixels.
viewLinePattern
                        Optional. Sets a custom pattern that is used to draw the
                        lines in the view. In the viewFormat slot editor in
                        NTK, you must also set the Lines item to Custom to
                        signal that you are using a custom pattern. (This sets the
                        vfCustom<<vfLinesShift flag in the viewFormat
                        slot.)
                        Patterns are binary data structures, which are described
                        in “Line Patterns” (page 7-11).
A view of this class can appear as a blank space. Normally, you want the
view to contain a series of horizontal dotted lines, like lined writing paper, to
show that the view accepts input. For information on how to create this
effect, see “Creating the Lined Paper Effect in a Text View” (page 8-8) in
Newton Programmer’s Guide.
Child views that are automatically created by a clEditView have the
vNoScripts flag set in their viewFlags slot, as described in “System

[p. 7-14]
Messages in Automatically Created Views” (page 8-8) in Newton
Programmer’s Guide.

Functions and Methods for Edit Views
This section describes the messages that are sent to edit views. You can
define methods for these messages.

EditAddWordScript
view:EditAddWordScript(form, bounds)
Is sent to an edit view when a new paragraph is about to be added to the edit
view.
form                    The paragraph template that is about to be added to the
                        edit view.
bounds                  The bounds of the written ink or typewritten character
                        that has caused the new paragraph to be added.
You can use this script to modify the paragraph that is about to be added to
the edit view. Your method must return the template to be added.
If you do not provide this method, or if you return form unchanged, the
default action is taken: the system adds the paragraph view to the edit view
in the usual manner at the usual location.

NotesText
NotesText(childArray)
Returns a string that represents all of the text in an edit view.
childArray              An array of child views of an edit view. You should use
                        the editView.viewChildren slot.
The NotesText function creates a string in which distinct paragraphs are
separated by carriage return characters. The NotesText function uses the
location of each child view within the edit view to determine the order in
which the strings are output.

[p. 7-15]
If any of the child views contains ink, NotesText returns a rich string. If
none of the views contains ink, NotesText returns a plain string.
You can use the NotesText function to export edit view text to a
non-Newton computer or e-mail system.

Paragraph View (clParagraphView)
The clParagraphView class displays text or accepts text input. For a list of
the features provided by clParagraphView, see “Paragraph Views”
(page 8-10) in Newton Programmer’s Guide. The same section provides an
example of a template that defines a view of the clParagraphView class.

Slot descriptions
viewBounds              Set to the size and location where you want the view to
                        appear.
text                    A string that is the text currently contained in the view.
viewFont                Required, unless the styles slot is specified. The
                        viewFont slot sets the font used to display text in the
                        view. Note that if the view template itself does not
                        contain this slot, it is inherited through proto
                        inheritance only, not parent inheritance. See “Using
                        Fonts for Text and Ink Display” (page 8-17) in Newton
                        Programmer’s Guide for a detailed description of how to
                        specify a font. If the text in the view has multiple fonts,
                        the styles slot is used to specify the font, instead of
                        the viewFont slot.
viewFlags               The default setting is vVisible. You will most likely
                        want to set additional flags to control the recognition
                        behavior of the view. See the discussion of recognition
                        flags in “Recognition” (page 9-1) in Newton
                        Programmer’s Guide.
viewFormat              Optional. The default setting is vfFillWhite+
                        vfFrameBlack+vfPen(1)+vfLinesGray.
viewJustify             Optional. The default setting is vjLeftH+vjTopV+
                        vjParentLeftH+vjParentTopV+noLineLimits.

[p. 7-16]
Note that this view class does not support vertical
               justification of the view text for multiline text views.
               Therefore, the vertical justification flags (vjCenterV,
               vjBottomV, and vjFullV) apply only if the
               oneLineOnly flag is also set.
tabs           Optional. An array of up to eight tab-stop positions, in
               pixels. For example: [10, 20, 30, 40]. These positions are
               pixel values, relative to the left boundary of the view.
styles         Optional. An array of alternating run lengths and font
               information, if multiple font styles are used. The first
               element is the run length (in characters) of the first style
               run, and the second element is the font style of the first
               run. The third element is the run length of the second
               style run, and so on. For ink words, the length value is
               always 1, and the style specification is a binary object
               that contains the ink data. All of the run lengths must
               add up to the total text length. If the text is all in a single
               font, the font in the viewFont slot specifies the font
               style, and the styles slot is not needed. For
               information on how to specify a font in the styles
               array, see “Text and Styles” (page 8-25) in Newton
               Programmer’s Guide.
textFlags      Optional. Can contain one or more of the text flags
               described in “Text Flags” (page 7-2).
copyProtection Specifies restrictions on copying the view by dragging it
               into another view or by using the clipboard. This slot
               applies only to views of the class clParagraphView. If
               this slot is not present, there are no copy restrictions. In
               this slot you can specify one or more copy protection
               attributes, which are represented by constants defined
               as bit flags. The copy protection attributes are listed and
               described in Table 7-1.

[p. 7-17]
Table 7-1       CopyProtection constants

Constant                           Value    Description
cpNoCopies                           1      The view cannot be copied.
cpReadOnlyCopies                     2      The view can be copied, but the
                                            copy cannot be modified.
cpOriginalOnlyCopies                 4      The original view can be copied,
                                            but copies of it cannot. When a
                                            copy is made, the its
                                            copyProtection slot is changed
                                            to 1 (cpNoCopies) to prevent
                                            further copying.
cpNewtonOnlyCopies                   8      The view can be copied, but on one
                                            Newton device only. Copies cannot
                                            be exported to a different Newton
                                            device.

Input Line Protos
An input line is just that, a single line in which the user can enter data. Protos
are provided for input lines with and without an identifying label, and for
regular and rich-text input. The use of input line protos is described in
“Using Input Line Protos” (page 8-12) in Newton Programmer’s Guide.

protoInputLine
This proto is used for a one-line input field that is indicated by a dotted line
to write on. It defines a simple paragraph view that accepts any kind of text
input and is left-justified, as described in “protoInputLine” (page 8-12) in
Newton Programmer’s Guide. The same section provides an example of a
template using protoInputLine.

[p. 7-18]
Slot descriptions
viewBounds      Set to the location where you want the input field to
                appear.
viewFlags       Set particular view flags to limit recognition, if desired.
                The default setting is vVisible + vClickable +
                vGesturesAllowed + vCharsAllowed +
                vNumbersAllowed. For more information about the
                recognition view flags, see “Recognition” (page 9-1) in
                Newton Programmer’s Guide.
text            Optional. Set to a string that is the initial text, if any, to
                be shown in the input field. The default is no text.
                During run time, this slot holds the current text that
                exists in the input field.
viewFont        Optional. This sets the font for text the user writes in the
                input field. The default is editFont12.
viewJustify     Optional. The default setting is vjLeftH +
                oneLineOnly.
viewFormat      Optional. The default setting is vfLinesGray.
viewTransferMode
                Optional. The default mode is modeOr.
viewLineSpacing
                Optional. The line spacing is the height of the input line
                in pixels and it defaults to the setting of the parent view,
                or to 20, if there is no parent setting.
viewLinePattern
                Optional. Sets a custom pattern for drawing the line in
                the view. A pattern is an 8-byte binary data structure
                with the class 'pattern. For information about
                specifying a line pattern, see “Defining a Line Pattern”
                (page 8-9) in Newton Programmer’s Guide.
viewChangedScript
                Optional. This method is called whenever the value of
                the input field is changed.
memory          Used to reference a list of the last n items chosen. The
                value of this slot is a symbol that names the list. The
                symbol must incorporate your developer signature, as

[p. 7-19]
described in “protoLabelInputLine” (page 8-13) in
                        Newton Programmer’s Guide.
The following additional methods are defined internally:
ViewSetupFormScript and ViewSetupDoneScript. If you need to use
one of these methods, be sure to call the inherited method also (for example,
inherited:?ViewSetupFormScript()), otherwise the proto may not
work as expected.

protoRichInputLine
This proto is the text and ink equivalent of the protoInputLine. The slot
descriptions and discussion are exactly the same as for protoInputLine.

protoLabelInputLine
This proto is used for a one-line input field that includes a text label and can
optionally feature a pop-up menu. See “protoLabelInputLine” (page 8-13) in
Newton Programmer’s Guide for a description of how to use this proto.

Slot descriptions
viewBounds              Set to the location where you want the view to appear.
                        Note that the view should have a height equal to or
                        greater than the value set for viewLineSpacing.
entryFlags              Set particular flags to limit recognition, if desired. The
                        setting you specify in this slot is used for the
                        viewFlags slot of the input field. The default setting is
                        vVisible + vClickable + vGesturesAllowed
                        + vCharsAllowed + vNumbersAllowed. For more
                        information about the recognition view flags, see
                        “Recognition” (page 9-1) in Newton Programmer’s Guide.
label                   Set to a string that is the label text.
labelFont               Optional. Sets the font used for the label. The default is
                        ROM_fontSystem9Bold.
labelCommands           Optional. If this slot is supplied, the picker feature is
                        activated and the label is shown with a diamond to its
                        left to indicate that it is a picker.

[p. 7-20]
Specify an array of strings that should appear in a
                        picker when the user taps the label. To include a thin,
                        gray separator line, specify the symbol
                        'pickSeparator. For a thicker black line, specify the
                        symbol 'pickSolidSeparator.
                        The currently selected item in the list, if there is one, is
                        marked with a check mark to its left.
curLabelCommand
                        Optional. If the labelCommands slot is supplied, this
                        slot specifies which item in that array should be initially
                        marked with a check mark. Specify an integer, which is
                        used as an index into the labelCommands array. If you
                        omit this slot, no item is initially marked with a check
                        mark.
indent                  Optional. Set to the distance from the left edge of the
                        view where the dotted input line should begin. The
                        default is 4 pixels to the right of the label text. This slot
                        is useful if you are specifying several labeled input
                        fields in a column, and want all the dotted input lines to
                        line up beneath one another. If you specify this slot, be
                        sure to leave enough room for the label text.
viewLineSpacing
                        Optional. The line spacing is the height of the input line
                        in pixels and it defaults to the setting of the parent view,
                        or to 20, if there is no parent setting.
viewLinePattern
                        Optional. Sets a custom pattern that is used to draw the
                        line in the view. A pattern is an 8-byte binary data
                        structure with the class 'pattern. For information
                        about specifying a line pattern, see “Defining a Line
                        Pattern” (page 8-9) in Newton Programmer’s Guide.
textSetup               Optional. This method is called when the view is
                        instantiated to set an initial value in the input field. This
                        method is passed no parameters and should return a
                        string, which is set as the initial value in the input field.

[p. 7-21]
If you don’t supply this method, the input field is
               initially empty.
updateText     Optional. You can call this method to programmatically
               change the value of the text in the input field. This
               action is reversible by the user with the Undo button.
               This method takes one parameter, a string that is the
               new value of the input field. Note that you don’t
               normally need to call this method; the input field is
               updated automatically when the user writes in it.
textChanged    Optional. This method is called whenever the value of
               the input field is changed. It is passed no parameters. If
               you don’t supply this method, no default action occurs.
setLabelText   Optional. You can call this method to dynamically
               change the label text after the view has already been
               opened. This method takes one parameter, a string that
               is the new label text.
setLabelCommands
               Optional. You can call this method to dynamically set
               the labelCommands array. This method takes one
               parameter, an array of strings that should appear in the
               picker.
labelClick     Optional. This method is called when the user taps the
               label. It is passed one parameter, the stroke unit that
               was passed to the viewClickScript method of the
               label. This message notifies the view, which gives you a
               chance to handle the event when the label is tapped. If
               you don’t supply this method or choose not to handle
               the event, the default action is to display the picker, get
               the user’s choice, enter the chosen text into the input
               line, and dirty the input line to cause a redraw.
               This function must return either true or nil. If it
               returns true, the default action is not finished; the
               assumption is that you have handled the event yourself.
               If it returns nil, the default action is still performed
               after this method returns.
labelActionScript
               Optional. This method is called when an item is chosen

[p. 7-22]
from the picker. It is passed one parameter, which is the
                               index of the item selected from the labelCommands
                               array. This message notifies the view, which gives you a
                               chance to handle the event when an item is chosen from
                               the picker. If you don’t supply this method or choose
                               not to handle the event, the default action is to set the
                               text in the input line to the string that was chosen from
                               the picker.
                               This function must return either true or nil. If it
                               returns true, the default action is not finished; the
                               assumption is that you have handled the event yourself.
                               If it returns nil, the default action is still performed
                               after this method returns.
        Note that inking is automatically turned off when the label is tapped.
        The protoLabelInputLine is based on a view of the clView class, and
        includes two child views: labelLine and entryLine. These views are
        described in “protoLabelInputLine” (page 8-13) in Newton Programmer’s
        Guide.

        protoRichLabelInputLine
        This proto is the text and ink equivalent of the protoLabelInputLine.
        The slot descriptions and discussion are exactly the same as for
        protoLabelInputLine.

Text and Ink Display Functions and Methods
        This section describes the functions and methods you can use in applications
        to display text and ink in views. For more information, see “Text and Ink in
        Views” (page 8-14) in Newton Programmer’s Guide.

[p. 7-23]
Functions and Methods for Measuring Text Views
This section describes the functions you can use to measure or predict the
bounds of a text view.
There are two measurement functions: TextBounds and
TotalTextBounds. The TextBounds function is more efficient, but is
accurate only in limited circumstances. You can use the TextBounds
function if the view meets the following conditions:
■   it contains no tabs
■   it uses a single font
■   it uses fixed line spacing
If your view does not meet these conditions, use the TotalTextBounds
function for measuring the bounds of the view.

TextBounds
TextBounds(rStr, fontFrame, viewBounds)
Computes the bounds of a text string within a view.
rStr                      A string or rich string that does not contain any tabs or
                          line breaks.
fontFrame                 Either a standard font specification, or a frame that
                          contains the following two slots:
                          font      A font specification.
                          justification
                                    Optional. The text justification, which
                                    must be : 'left, 'center, or 'right.
                                    The default value is 'left.
viewBounds                A bounds frame in which either the right or bottom
                          slot has a value of 0.
The TextBounds function computes the bounds frame for a text string that
is drawn using the supplied font specification. The TextBounds function
modifies the slots in viewBounds to specify the bounds for rStr.

[p. 7-24]
If the right value of the original bounds frame is 0, TextBounds computes
how wide the bounds box needs to be for the text to fit into a specified height
value, and stores that value into the right slot.
If the bottom value of the original bounds frame is 0, TextBounds
computes how tall the bounds box needs to be for the text to fit into a
specified width value, and stores that value into the bottom slot.
If both the right and bottom values of the original bounds frame are 0, the
width and height slots are modified based on the explicit line breaks in
rStr.

TotalTextBounds
TotalTextBounds(paraSpec, editSpec)
Predicts the bounds of a complex paragraph view, based on the text in the
view.
paraSpec               A paragraph view template that must contain the
                       following slots: text, viewFont, and viewBounds.
                       The bottom slot in viewBounds should have a value
                       of 0.
editSpec               A template for the edit view in which the paragraph is
                       to be enclosed. This can be nil.
                       You should include this parameter if you are going to
                       create a paragraph view as the child of a clEditView,
                       since the properties of the edit view affect the
                       computation.
The TotalTextBounds function returns a bounds frame for a
clParagraphView that encloses the specified text. The returned bounds
frame contains the same left, right, and top values as the viewBounds
slot of paraSpec. The bottom slot of the returned bounds frame is filled in
with the appropriate height value for the paragraph view.
The text slot of the paragraph view can contain plain strings or rich strings.

[p. 7-25]
Functions and Methods for Determining View Ink Types7
This section describes the functions and methods you can use to determine
whether a view accepts raw ink or ink words as input.

AddInk
AddInk(edit, poly)
Adds ink to an edit view.
edit                   An edit view object.
poly                   A polygon frame that can be expanded into a
                       clPolygonView object. This frame contains two slots:
                       ink        The ink data.
                       viewBounds
                                  The bounds box for the ink.
The AddInk function adds ink to an edit view. The ink is stored within the
edit view as a polygon view.

ViewAllowsInk
ViewAllowsInk(view)
Determines if view accepts raw ink as input.
view                   A view object.
The ViewAllowsInk function returns a non-nil value if view accepts raw
ink as input. This function uses the view’s recognition configuration and
view flags to determine the return value.

Note
The value returned by the ViewAllowsInk function is not
necessarily the same as the state of the Recognition menu.
This is because a view that does not receive ink due to the
Recognition menu setting can allow ink. ◆

[p. 7-26]
ViewAllowsInkWords
ViewAllowsInkWords(view)
Determines if view accepts raw ink as input.
view                   A view object.
The ViewAllowsInkWords function returns a non-nil value if the view
accepts ink words as input. This function uses the view’s recognition
configuration and view flags to determine the return value.

Font Attribute Functions and Methods
You can use the font attribute functions and methods to store or retrieve the
settings stored in a font specification. For more information about using fonts
in your text views, see “Using Fonts for Text and Ink Display” (page 8-17) in
Newton Programmer’s Guide.

FontAscent
FontAscent(fontSpec)
Returns the ascent, in pixels, of the font specified by fontSpec. The ascent is
the vertical distance from the font baseline to the font ascent line.
fontSpec               A font specification. This can be an integer, frame, or
                       binary object specification of a font.

FontDescent
FontDescent(fontSpec)
Returns the descent, in pixels, of the font specified by fontSpec. The descent is
the vertical distance from the font baseline to the font descent line.
fontSpec               A font specification. This can be an integer, frame, or
                       binary object specification of a font.

[p. 7-27]
FontHeight
FontHeight(fontSpec)
Returns the maximum height, in pixels, of the font specified by fontSpec. This
equals the font ascent plus the descent plus the leading.
fontSpec               A font specification. This can be an integer, frame, or
                       binary object specification of a font.

FontLeading
FontLeading(fontSpec)
Returns the font leading, in pixels, of the font specified by fontSpec. This is
the vertical distance from the font descent line to the ascent line of the next
text line below it.
fontSpec               A font specification. This can be an integer, frame, or
                       binary object specification of a font.

GetFontFace
GetFontFace(fontSpec)
Returns the face of the font specified by fontSpec. The face is returned as an
integer value.
fontSpec               A font specification. This can be an integer, frame, or
                       binary object specification of a font.

GetFontFamilyNum
GetFontFamilyNum(fontSpec)
Returns the family number for the font specified by fontSpec. Only the Espy,
Geneva, Handwriting (Casual), and New York font families currently have
numbers.
Returns nil if no number is available or if the font is an ink font.
fontSpec               A font specification. This can be an integer, frame, or
                       binary object specification of a font.

[p. 7-28]
GetFontFamilySym
GetFontFamilySym(fontSpec)
Returns the symbol representing the typeface of the font specified by
fontSpec. The returned value is one of the font family symbols, as shown in
Table 8-3 (page 8-18) in Newton Programmer’s Guide.
Returns nil if the fontSpec is an ink font binary object.
fontSpec               A font specification. This can be an integer, frame, or
                       binary object specification of a font.

GetFontSize
GetFontSize(fontSpec)
Returns the size of the font specified by fontSpec.
fontSpec               A font specification. This can be an integer, frame, or
                       binary object specification of a font.

MakeCompactFont
MakeCompactFont(family, size, face)
Makes a new font specification from the supplied components.
family                 Can be either a symbol or integer that specifies a font
                       family.
size                   The point size as an integer value.
face                   The font face as an integer value.
Returns a font specification. If the font is a ROM font, a packed integer is
returned.

[p. 7-29]
SetFontFace
SetFontFace(fontSpec, newFace)
Sets the face of the font specified by fontSpec to the face specified by newFace
and returns the altered fontSpec.
fontSpec               A font specification. This can be an integer, frame, or
                       binary object specification of a font.
newFace                An integer, which specifies a font face.
Returns the altered fontSpec. If the font is a ROM font, a packed integer is
returned.
If you specify the fontSpec as a frame, the returned frame is cloned from the
input parameter fontSpec. If you specify the fontSpec as a binary object, the
binary object itself is modified.

Note
You can replace the current values in a fontSpec only with
your input specification. You cannot supplement the current
values. For example, you cannot add the bold attribute to a
font that already uses the underline attribute; instead, you
must specify both attributes in your input specification. To
combine existing values with new values, call the
appropriate font attribute retrieval function (e.g.,
GetFontFace) and add in your new value(s). ◆

SetFontFamily
SetFontFamily(fontSpec, newFamily)
Sets the family of the font specified by fontSpec to the family specified by
newFamily and returns the altered fontSpec.
fontSpec               A font specification. This can be an integer, frame, or
                       binary object specification of a font.
newFamily              Can be either a symbol or integer that specifies a font
                       family.

[p. 7-30]
Returns the altered fontSpec. If the font is a ROM font, a packed integer is
returned.
If you specify the fontSpec as a frame, the returned frame is cloned from the
input parameter fontSpec. If you specify the fontSpec as a binary object, the
binary object itself is modified.

SetFontParms
SetFontParms (fontSpec, whichParms)
Alters one or more components of a font specification. The whichParms
parameter specifies which components of the fontSpec to alter.
SetFontParms returns a modified version of the font specification. If the
specification can be packed into an integer (if the font is a ROM font), it
returns a packed integer.
The returned value may be a modified version of the font passed in, or may
be a modified clone of the original fontSpec. If possible, a packed integer is
returned.
fontSpec               A font specification. This can be an integer, frame, or
                       binary object specification of a font.
whichParms              A frame that specifies which components of the font
                       spec to alter. The slots that can be used individually or
                       in combination in this frame include:
                       size            An integer representing the point size of
                                       the type. Usual values include: 9,10,12,14,
                                       and 18.
                       face            An integer representing the font style
                                       attribute. The constants that you can use
                                       for font face values are shown in “Font
                                       Face Constants for Packed Integer Font
                                       Specifications” (page 7-7).
                       family          A symbol or integer representing the
                                       typeface. Note that you cannot change the
                                       family of an ink font. The constants that
                                       you can use for font family numbers are

[p. 7-31]
shown in “Font Family Constants”
                                       (page 7-7)
                       scale           Applies only to ink fonts. An integer
                                       percentage of the original written ink size.
                                       When this slot is present, the size slot is
                                       ignored.
                       penSize         Applies only to ink fonts. An integer
                                       between 1 and 4.
If you specify the fontSpec as a frame, the returned frame is cloned from the
input parameter fontSpec. If you specify the fontSpec as a binary object, the
binary object itself is modified.

SetFontSize
SetFontSize(fontSpec, newSize)
Sets the size of the font specified by fontSpec to the size specified by newSize
and returns the altered fontSpec.
fontSpec               A font specification. This can be an integer, frame, or
                       binary object specification of a font.
newSize                The new font size, specified as an integer value.
Returns the altered fontSpec. If the font is a ROM font, a packed integer is
returned.
If you specify the fontSpec as a frame, the returned frame is cloned from the
input parameter fontSpec. If you specify the fontSpec as a binary object, the
binary object itself is modified.

Rich String Functions and Methods
This section describes the functions and methods you can use to operate with
rich strings. For a description of rich strings and the rich string format, see
“Rich Strings” (page 8-22) in Newton Programmer’s Guide.

[p. 7-32]
DecodeRichString
DecodeRichString(richString, defaultFontSpec)
Returns a frame containing two slots: text and a styles. These slots can be
placed in a paragraph view for editing or viewing.
richString             A rich string that can contain text and ink words.
defaultFontSpec        The font specification for the text in richString. This is
                       usually the same as the viewFont slot of the view in
                       which the text is displayed.

Note
The SetValue function, which also decodes a rich string, is
more efficient than the DecodeRichString function. ◆

ExtractRangeAsRichString
view:ExtractRangeAsRichString(offset, length)
Returns a rich string for the range of text specified from a paragraph view.
This method can be used only on paragraph views.
offset                 The beginning offset of the text range, specified as an
                       integer value.
length                 The number of characters in the range of text, specified
                       as an integer value. Each ink word in the rich string
                       counts as a single character.

GetRichString
view:GetRichString()
Returns either a rich string or a plain string that represents the text in the
paragraph view to which the GetRichString message is sent. If the
paragraph contains ink, GetRichString returns a rich string; if not,
GetRichString returns a plain string.

[p. 7-33]
IsRichString
IsRichString(testString)
Returns non-nil if the testString parameter is a rich string containing ink.
testString             A rich string that can contain text and ink words.

MakeRichString
MakeRichString(text, styleArray)
Encodes the data from the text and styleArray parameters into a rich string.
text                   The text from the text slot of a paragraph view.
styleArray             The array found in the styles slot of a view. The
                       format of this array is described in the section “Text and
                       Styles” (page 8-25) in Newton Programmer’s Guide.
Returns a rich string that has the encoded information for the text and style
array parameters.

StripInk
StripInk(richString, replaceChar)
Modifies richString, replacing every ink word placeholder in the string with
replaceChar. If replaceChar is nil, the ink words are deleted.
richString             The rich string to strip of ink word placeholders.
replaceChar            The character to insert into richString in place of the ink
                       word placeholders. Use nil to delete all ink words
                       from the rich string.
Returns the modified string.

▲ WA R N I N G
The StripInk function destructively modifies richString.        ▲

[p. 7-34]
Functions and Methods for Accessing Ink in Views
This section describes the functions you can use to determine if a view has
ink in it and to access the ink in a paragraph view.

GetInkAt
GetInkAt(para, index)
Returns the next ink in the paragraph view specified by para.
para                   A paragraph view.
index                  The starting position of the search. If this value is nil,
                       GetInkAt starts searching at the beginning of the
                       paragraph text. If this value is an integer, GetInkAt
                       starts searching at the next position after index.
The GetInkAt function returns a polygon view that contains the ink.

NextInkIndex
NextInkIndex(para, index)
Finds the next piece of ink within the paragraph view specified by para.
para                   A paragraph view.
index                  The starting position of the search. If this value is nil,
                       NextInkIndex starts searching at the beginning of the
                       paragraph text. If this value is an integer,
                       NextInkIndex starts searching at the next position
                       after index.
Returns the offset of the next ink in the paragraph. If NextInkIndex does
not find ink, it returns nil.
To start checking at the beginning of the text, use nil as the value of index.
To start checking for ink at offset i, use i-1 as the value of index. To start
checking at the next location in the text, use the value returned by the
previous call to NextInkIndex.

[p. 7-35]
ParaContainsInk
       ParaContainsInk(para)
       Determines if the paragraph view specified by para contains ink.
       para                   A paragraph view.
       If the paragraph view contains ink, ParaContainsInk returns the offset
       within the paragraph of the first piece of ink. If the paragraph view does not
       contain ink, ParaContainsInk returns nil.

       PolyContainsInk
       PolyContainsInk(poly)
       Determines if the polygon specified by poly contains ink.
       poly                   A polygon view.
       Returns true if the polygon contains ink and nil if not.

Keyboards
       This section describes the views, protos, and functions you can use in your
       applications to work with on-screen keyboards.

       Keyboard View (clKeyboardView)
       The clKeyboardView class displays keyboard-like arrays of buttons that
       can be pressed (tapped with the pen) to perform an action. To read about
       how to use this class, see “Keyboard Views” (page 8-26) in Newton
       Programmer’s Guide.

[p. 7-36]
Slot descriptions
_noRepeat       If present, indicates that keys do not repeat while held
                down.
viewBounds      Set to the size and location where you want the view to
                appear.
keyDefinitions An array that defines the layout of the keys, as
                described in “The Key Definitions Array” (page 8-31) in
                Newton Programmer’s Guide.
viewFlags       The default setting is vVisible + vClickable.
viewFormat      Optional. The default setting is nil.
keyArrayIndex Optional. Determines the array element to use for a key
                legend or result, allowing dynamic indexing into an
                array for legends or results. See “The Key Definitions
                Array” (page 8-31) in Newton Programmer’s Guide.
keyHighlightKeys
                Optional. An array of keys that to highlight on the
                displayed keyboard. Specify an array of keyResult
                items, as described in “The Key Definitions Array”
                (page 8-31) in Newton Programmer’s Guide
keyResultsAreKeycodes
                Optional. If true, indicates that integers specified as
                results are to be interpreted as key codes, and the
                corresponding character is returned. If nil (the
                default), integers are not converted to characters.
keyReceiverView
                Optional. The view to which key commands (as a result
                of key presses) should be posted if no keyPressScript
                method exists. If the keyReceiverView slot is not
                found, the view identified by the symbol
                'viewFrontKey is used. This symbol evaluates at run
                time to the current key receiver view.
keySound        Optional. A reference to a sound frame. The sound is
                played whenever a key is pressed. The default is no
                sound.
keyPressScript Optional. This method is called whenever a key is
                pressed. The key result of the key pressed is passed as a

[p. 7-37]
parameter to this method. If this method is not
                       supplied, the key result is converted (if possible) into a
                       sequence of characters, which are posted as key events
                       to the key receiver view.
An example of a view definition of the clKeyboardView class, including
the key definitions for the view, is shown in “Defining Keys in a Keyboard
View” (page 8-30) in Newton Programmer’s Guide.

Keyboard Protos
This section provides reference information for the keyboard protos.

protoKeyboard
This proto creates a keyboard view that floats above all other views. It is
centered within its parent view and appears in a location that won’t obscure
the key-receiving view. For a description of how to use this proto, see
“protoKeyboard” (page 8-28) in Newton Programmer’s Guide.

Slot descriptions
saveBounds             Set to the size and location where you want the
                       keyboard view to appear. (This is used as the
                       viewBounds value for the keyboard view.) Note that
                       the keyboard view may be displayed above or below
                       the location you specify, if it must be moved so as not to
                       obscure the key-receiving view. (You can “freeze” it in
                       place by using the freeze slot.)
freeze                 Optional. If set to true, prevents automatic movement
                       of the keyboard view. This slot is set to nil by default,
                       allowing movement of the keyboard view so as not to
                       obscure the key-receiving view, if it would be blocked
                       by the bounds you specified for the keyboard.
The following additional methods are defined internally:
ViewSetupFormScript, ViewClickScript, and ViewQuitScript. If
you need to use one of these methods, be sure to call the inherited method

[p. 7-38]
also (for example, inherited:?ViewClickScript()), otherwise the
proto may not work as expected.
This proto is used in conjunction with protoKeypad to implement a
floating keyboard. It defines the parent view, and protoKeypad is a child
view that defines the key characteristics.
The protoKeyboard itself uses the protoFloater proto, which is
described in “Controls and Other Protos” (page 7-1) in Newton Programmer’s
Guide.

protoKeypad
This proto defines key characteristics for a keyboard view
(clKeyboardView class). For a description of how to use this proto, see
“protoKeypad” (page 8-29) in Newton Programmer’s Guide.

Slot descriptions
keyDefinitions An array that defines the layout of the keys. Refer to the
                clKeyboardView description in “The Key Definitions
                Array” (page 8-31) in Newton Programmer’s Guide.
viewFont        Optional. The default font is ROM_fontSystem9Bold.
viewFormat      Optional. The default setting is vfFillWhite.
keyArrayIndex Optional. Set by this proto to zero.
keyHighlightKeys
                Optional. Set by this proto to nil.
keyResultsAreKeycodes
                Optional. Set by this proto to true.
keyReceiverView
                Optional. Set by this proto to 'viewFrontKey.
keySound        Optional. Set by this proto to typewriter.
keyPressScript Optional. This method is called whenever a key is
                pressed. The result of the key press is passed as a
                parameter to this method. If this method is not
                supplied, the key result is converted (if possible) into a
                sequence of characters that are posted as key events to
                the key receiver view.

[p. 7-39]
The protoKeypad is based on a view of the class clKeyboardView. For
more information about the key slots listed above, refer to “Keyboard View
(clKeyboardView)” (page 7-35).
Use this proto along with protoKeyboard to implement a floating
keyboard. The view using the protoKeypad proto should be a child of the
view using the protoKeyboard proto.

protoKeyboardButton
This proto is used to include the keyboard button in a view. For a description
of how to use this proto, see “protoKeyboardButton” (page 8-29) in Newton
Programmer’s Guide.

Slot descriptions
viewFlags              The default is vVisible + vReadOnly +
                       vClickable.
viewBounds             Set to the size and location where you want the
                       keyboard to appear.
viewJustify            Optional. The default setting is vjCenterH +
                       vjCenterV.
defaultKeyboard
                       Required. The symbol of the default keyboard to open.
                       This value is not actually in the button view frame, but
                       is found by inheritance.
Note that the ViewClickScript, ButtonClickScript, and
PickActionScript methods are used internally in the
protoPictureButton and should not be overridden.
The protoKeyboardButton uses the protoPictureButton as its proto;
and protoPictureButton is based on a view of the clPictureView
class.

[p. 7-40]
protoSmallKeyboardButton
This proto is used to include the small keyboard button in a view. For a
description of how to use this proto, see “protoSmallKeyboardButton”
(page 8-30) in Newton Programmer’s Guide.

Slot descriptions
viewFlags              The default is vVisible + vReadOnly +
                       vClickable.
viewBounds             Set to the size and location where you want the
                       keyboard to appear.
viewJustify            Optional. The default setting is vjCenterH +
                       vjCenterV.
current                Required. The symbol of the default keyboard to open.
                       This value is not actually in the button view frame, but
                       is found by inheritance.
The protoSmallKeyboardButton uses the protoKeyboardButton as
its proto, and protoKeyboardButton uses the protoPictureButton as
its proto.
Note that the ViewClickScript, ButtonClickScript, and
PickActionScript methods are used internally in the
protoPictureButton and should not be overridden.

protoAlphaKeyboard
This proto is used to include an alphanumeric keyboard in a view. For a
description of how to use this proto, see “protoAlphaKeyboard” (page 8-30)
in Newton Programmer’s Guide.

Slot descriptions
viewBounds             Set to the size and location where you want the
                       keyboard to appear.
viewJustify            Optional. The default setting is vjCenterH +
                       vjCenterV.

[p. 7-41]
protoNumericKeyboard
This proto is used to include a numeric keyboard in a view. For a description
of how to use this proto, see “protoNumericKeyboard” (page 8-30) in Newton
Programmer’s Guide.

Slot descriptions
viewBounds             Set to the size and location where you want the
                       keyboard to appear.
viewJustify            Optional. The default setting is vjCenterH +
                       vjCenterV.

protoPhoneKeyboard
This proto is used to include a phone keyboard in a view. For a description of
how to use this proto, see “protoPhoneKeyboard” (page 8-30) in Newton
Programmer’s Guide.

Slot descriptions
viewBounds             Set to the size and location where you want the
                       keyboard to appear.
viewJustify            Optional. The default setting is vjCenterH +
                       vjCenterV.

protoDateKeyboard
This proto is used to include a time and date keyboard in a view. For a
description of how to use this proto, see “protoDateKeyboard” (page 8-30) in
Newton Programmer’s Guide.

Slot descriptions
viewBounds             Set to the size and location where you want the
                       keyboard to appear.
viewJustify            Optional. The default setting is vjCenterH +
                       vjCenterV.

[p. 7-42]
Keyboard Functions and Methods
This section describes the functions and methods you can use with
keyboards in your Newton applications.

GetCaretBox
GetCaretBox()
Returns a bounds frame containing the global coordinates of the text
insertion caret, if it is displayed. If there is a text selection in a view, the caret
is positioned before the first character of the selection, though it may not be
visible. If there is no text selection and the caret is not displayed, this
function may still return a bounds frame giving the virtual position of the
text caret. This is the last position of the caret when it was displayed, or the
position where handwritten text would be inserted (usually immediately
following existing text).
If there is no key-receiving view, nil is returned.

KeyboardInput
view:KeyboardInput()
Returns true if the view is the current key view (the view receiving
keystrokes) and the keyboard is enabled (visible). Otherwise, this function
returns nil.
This method applies only to views of the class clEditView and
clParagraphView.

[p. 7-43]
KeyIn
KeyIn(keyCode, down)
Allows you to programmatically change the state of the modifier keys (Caps
Lock, Shift, and Option) on the alpha keyboard.
keyCode                The physical keycode of the key whose state you want
                       to change. Caps Lock is 0x39, Shift is 0x38, and Option
                       is 0x3A.
down                   Specify true to cause the equivalent of a key press.
                       Specify nil to release the key.
The key is highlighted on the alpha keyboard when it is pressed (down =
true), and unhighlighted when it is released (down = nil). Note that if the
keyboard is open, you must send it the Dirty message after changing the
key state in order for the visual change to occur. This is not necessary if you
use the KeyIn function to change the key state before opening the keyboard.

PostKeyString
PostKeyString(view, keyString)
Sends keystrokes to a view, as if they had been entered on a keyboard.
view                   The view to which to send keystrokes.
keyString              A string containing the keystrokes to send.
This function always returns nil.

SetKeyView
SetKeyView(view, offset)
Sets the view that is to receive keyboard input from an on-screen keyboard
and positions the caret at the specified offset in that view. Note that this

[p. 7-44]
function is only guaranteed to work with a clParagraphView. To place the
caret in an edit view, you should use SetCaretInfo or PositionCaret.
view                   The view to receive keyboard input. This must be a
                       clParagraphView. Using nil for this value makes the
                       caret disappear.
offset                 The text caret is displayed at this character location. An
                       offset of zero indicates the beginning of the view, an
                       offset of one is after the first character, and so on.
Note that you may also call this function with only nil as the argument, to
make the caret disappear. This function always returns nil.

Keyboard Registry Functions and Methods
If your application includes its own keyboard, you may need to use these
functions. The system needs to know when keyboards are open, both for the
purposes of the insertion caret and for keyboard-related callbacks.

KeyboardConnected
KeyboardConnected()
Returns non-nil if a keyboard is connected to the Newton.

OpenKeyPadFor
OpenKeyPadFor(view)
Opens a context-sensitive keyboard for the specified view.
The OpenKeyPadFor function first searches the proto chain to see if the
view defines a keyboard in a _keyboard slot. If so, it opens the keyboard
specified by that slot.
If the view does not define a keyboard, OpenKeyPadFor checks to see if the
view allows only a single type of input for which the Newton system has a
corresponding keyboard: date, time, phone number, or number. If so, it
opens the appropriate keyboard.

[p. 7-45]
If none of these other constraints is met, OpenKeyPadFor opens the
alphaKeyboard.
view                   A view for which a context-sensitive keypad exists.
                       Generally this should be the view that is returned by
                       GetKeyView.

Note
The Newton System Software uses the OpenKeypadFor
function to open a context-sensitive keyboard when the user
double-taps on a view in which a _keyboard slot is
defined. ◆

RegGlobalKeyboard
RegGlobalKeyboard(kbdSymbol, kbdTemplate) // platform file
function
Installs a keyboard as the only alphanumeric keyboard. This replaces the
built-in alpha keyboard view.

IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:

call kRegGlobalKeyboardFunc with (kbdSymbol, kbdTemplate);
 ▲

kbdSymbol              A unique identifier symbol for the keyboard view.
kbdTemplate            A view template used to create the new keyboard. This
                       template must include the the following slot:
                       preAllocatedContext
                                 This slot must have the value
                                 'alphaKeyboard.

[p. 7-46]
RegisterOpenKeyboard
view:RegisterOpenKeyboard(flags)
Notifies the system that a keyboard view is open and displays the insertion
caret if necessary. You should call this method in your
ViewSetupDoneScript.
flags                  Specifies how the keyboard is used. You can use a
                       combination of the constants shown in the section
                       “Keyboard Registration Constants” (page 7-8).

Note
Each keyboard prototype automatically calls the
RegisterOpenKeyboard method. If you are using a
keyboard prototype, you need not call this method. ◆

UnRegGlobalKeyboard
UnRegGlobalKeyboard(kbdSymbol, kbdTemplate) // platform file
function
De-installs a keyboard that was installed by the RegGlobalKeyboard
functions. This restores the built-in alpha keyboard view.

IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:

call kUnRegGlobalKeyabordFunc with (kbdSymbol, kbdTemplate);
 ▲

kbdSymbol              A unique identifier symbol for the keyboard view.

UnregisterOpenKeyboard
view:UnregisterOpenKeyboard()
Notifies the system that a keyboard view is no longer visible, which causes
the insertion caret to be hidden, if necessary.

[p. 7-47]
Note
The system automatically unregisters a keyboard when it is
hidden or closed. ◆

Caret Insertion Writing Mode Functions and Methods 7
Use these functions to determine the setting of caret insertion writing mode
or to set it yourself.

GetRemoteWriting
GetRemoteWriting()
Returns non-nil if caret insertion writing mode is currently enabled.

SetRemoteWriting
SetRemoteWriting(newSetting)
Sets the caret insertion writing mode preference. If newSetting is nil, caret
insertion writing mode is disabled; otherwise, caret insertion writing mode is
enabled.
newSetting             Indicates the new setting (enabled or disabled) for caret
                       insertion writing mode. If newSetting is nil, caret
                       insertion writing mode is disabled; otherwise, it is
                       enabled.

IMPORTANT
The caret insertion writing mode is a user preference that
you should rarely change. The SetRemoteWriting method
is meant to be called only from preferences or applications
that serve a similar purpose. ▲

[p. 7-48]
Insertion Caret Functions and Methods
This section describes the functions and methods you can use to retrieve
information about or manipulate the insertion caret.

GetCaretInfo
GetCaretInfo()
Returns nil if there is no insertion caret. If there is an insertion caret, returns
a frame with the following two slots:
view                   The view that owns the insertion caret. This can be
                       either a clParagraphView or a clEditView.
info                   A frame whose contents depend on the type of view in
                       which the caret is positioned.
                       If the caret is in a paragraph view, the slots are
                       class           'paraCaret
                       offset          The offset in characters of the caret
                                       position or the start of the selection, if
                                       there is one.
                       length          The length of the selection. The value of
                                       this slot is 0 if there is no selection.
                       If the caret is in an edit view and not inside any existing
                       text, the slots are
                       class           'editCaret
                       x               The x-coordinate of the caret, in local
                                       coordinates.
                       y               The y-coordinate of the caret, in local
                                       coordinates.
                       If the caret is in a view that is more complex than a
                       single paragraph, the slots are
                       class           'hilite

[p. 7-49]
GetKeyView
GetKeyView()
Returns the view that owns the insertion caret.
Returns nil if there is no insertion caret.

Note
The insertion caret may have a defined view and offset even
if it is not visible. The insertion caret is shown only when
caret insertion writing mode is on, a keyboard is connected,
or one or more keyboards are open on the screen. ◆

PositionCaret
view:PositionCaret(x, y, playSound)
Positions the caret at local coordinates within the view. You can use this
method in an edit view.
x                      The x position of the insertion caret in coordinates local
                       to the view.
y                      The y position of the insertion caret in coordinates local
                       to the view.
playSound              If this value is non-nil, the system plays a sound when
                       the caret is positioned.

▲ WA R N I N G
You can use the PositionCaret method only with an
edit view. ▲

[p. 7-50]
SetCaretInfo
SetCaretInfo(view, info)
Restores the position of the insertion caret in a custom view that performs its
own caret location management.
view                   The view in which you want to modify the insertion
                       caret information.
info                   A frame in which you have specified the insertion caret
                       information, using the same value types as are returned
                       in the info parameter of the GetCaretInfo function, as
                       described in “GetCaretInfo” (page 7-48).

▲ WA R N I N G
You can use the SetCaretInfo function to restore the caret
information for caret classes 'paraCaret or 'editCaret.
You cannot use this function to restore caret information for
caret class 'hilite. The caret classes are described in
“GetCaretInfo” (page 7-48). ▲

Application-Defined Methods for Keyboards
This section describes the keyboard-related methods you can define in order
to perform keyboard-related actions at certain times.

ViewCaretChangedScript
view:ViewCaretChangedScript(view, offset, length)
Is sent to a registered keyboard view whenever the caret position or text
selection has changed. Implement this method for a registered keyboard if
you need to respond in some way to a change in the caret position or text
selection.
view                   The view in which the caret appears.
offset                 Character offset of the insertion caret within the view,
                       beginning with zero.

[p. 7-51]
length                 The length of the text selection. If this value is 0, there is
                               no selection.

Input Event Functions and Methods
        This section describes the methods that can use to handle and respond to
        input events in your applications.

        Functions and Methods for Hit-Testing
        This section describes the methods you can use to gather information about
        the location of user input in a paragraph view.

        PointToCharOffset
        view:PointToCharOffset(x,y)
        Performs hit-testing for the character closest to the point specified by x and y
        in a paragraph view. The x and y values are specified as global point
        coordinates.
        x,y                    Global point coordinates.
        If the point (x,y) is within the paragraph margins, PointToCharOffset
        finds the character nearest to the point and returns its offset, measured from
        the beginning of the paragraph. If PointToCharOffset cannot find a
        character, it returns -1.

        Note
        This method works only for visible points in a paragraph
        view. You cannot hit-test an off-screen or clipped point. ◆

[p. 7-52]
PointToWord
view:PointToWord(x,y)
Performs hit-testing for the word closest to the point specified by x and y.
The x and y values are specified as global point coordinates.
x,y                    Global point coordinates.
If the point (x,y) is within the paragraph margins, PointToWord finds the
word nearest to the point and returns a frame with two slots: start and
end. The start slot specifies the offset from the beginning of the paragraph
to the start of the word. The end slot specifies the offset from the beginning
of the paragraph to the end of the word.
If PointToWord cannot find a word, it returns nil.

Note
This method works only for visible points in a paragraph
view. You cannot hit-test an off-screen or clipped point. ◆

Functions and Methods for Handling Insertions
This section describes the methods and functions you can use to handle
insertion events.

The Insert Specification Frame
Several methods in this section receive an input parameter that is an insert
specification frame. This frame contains the following six slots:
insertItems            The items to be inserted. This can be a single item or an
                       array of items. Each item must be one of the valid item
                       forms shown in Table 7-2 (page 7-53).
addSpace               Optional. The value true adds a space between items
                       unless vNoSpaces is set.
undoable               Optional. If true, indicates that the insertion can be
                       undone; otherwise, the insertion cannot be undone. The
                       default value is true.

[p. 7-53]
insertOffset            Optional. The number of characters to offset the
                                          insertion from the beginning of the paragraph.
                  replaceChars            Optional. Replaces this number of characters, starting at
                                          the insert offset. If no insert offset is specified, replaces
                                          the selection (if there is one).
                  moveCaret               Optional. If true, indicates that the insertion caret
                                          should be moved to the position following the insertion;
                                          otherwise, the insertion caret is not moved. The default
                                          value is true.

                  Table 7-2       Valid items in an insert specification

Item type               Description                             Example
string                  Used for keyboard and plain             "hello"
                        text insertions.
text and styles         Used for styled text.                   {
frame                                                           text: "hi there"
                        Note that if styles is not              styles: [len, fontSpec,
                        an array, it is assumed to be                    len, fontSpec, ...]
                        a single fontSpec that                  }
                        applies to all text.
rich string             Used for rich string
                        insertions.
ink binary              Used for ink words (class
object                  'inkWord).
correctInfo             Used for handwritten words.
frames

                  For more information about correctInfo frames, see “Recognition”
                  (page 9-1) in Newton Programmer’s Guide.

[p. 7-54]
HandleInsertItems
view:HandleInsertItems(insertSpec)
Inserts one or more items into a paragraph.
You usually implement this method for paragraph views; however, you can
implement it for a clView that has scripts set up to handle the
InsertItems event.
insertSpec             An insert specification frame, as described in the section
                       “The Insert Specification Frame” (page 7-52).
Returns nil.

InsertItemsAtCaret
InsertItemsAtCaret(insertSpec)
Inserts one or more items into a paragraph at the caret position. The inserted
items replace the selection, if there is one.
You usually implement this method for paragraph views; however, you can
implement it for a clView that has scripts set up to handle the
InsertItems event.
insertSpec             An insert specification frame, as described in the section
                       “The Insert Specification Frame” (page 7-52).

Note
You should not use the following insert specification frame
slots for this method: replaceChars, insertOffset, and
moveCaret. ◆

Functions and Methods for Handling Ink Words
This section describes the functions and methods you can use to work with
ink words in your applications.

[p. 7-55]
GetInkWordInfo
GetInkWordInfo(inkWord)
Returns information about an ink word.
inkWord                An ink word.
Returns a frame with the following slots:
origWidth              The width of the originally written ink word.
origAscent             The ascent of the originally written ink word.
origDescent            The descent of the originally written ink word.
origXHeight            The x-height of the originally written ink word.
fontFace               The font style of the ink word.
scale                  The scaling percentage for the ink word.
origPenSize            The pen width used to display the word. This is the
                       value defined in the Styles menu.
origFontSize           The font size of the originally written ink word.
curFontSize            The current font size of the ink word.
curPenSize             Unused. Do not rely on this value.
curWidth               The current (scaled) width of the ink word.
curHeight              The current (scaled) height of the ink word.
curAscent              The current (scaled) ascent of the ink word.
curXHeight             The current (scaled) x-height of the ink word.
curDescent             The current (scaled) descent of the ink word.

HandleInkWord
view:HandleInkWord(strokeBundle)
Hands a stroke bundle off to a view for processing.

[p. 7-56]
strokeBundle           Raw stroke data for the ink word. You need to convert
                       this data to an ink word by calling the
                       StrokeBundleToInkWord method, which is
                       described in “StrokeBundleToInkWord” (page 8-89).
The view’s ViewInkWordScript, if any, is called as if the ink had been
written by the user.

HandleRawInk
view:HandleRawInk(strokeBundle)
Sends a stroke bundle to a view for handling.
strokeBundle           Raw data for the sketch ink, as described in
                       “Recognition: Advanced Topics” (page 10-1).
The view’s ViewRawInkScript, if any, is called.

Application-Defined Methods for Handling Ink in a View 7
This section describes the messages that are sent for handling ink in a view.

ViewInkWordScript
view:ViewInkWordScript(strokeBundle)
Is sent when an ink word is recognized and sent to a view. The system
searches for this method in the current view and its protos.
strokeBundle           Stroke data for the ink word.
Returns true if your method handles the incoming ink word and nil if not.
If you do not handle the ink word, the edit and paragraph view default
handlers are used. Note that views other than edit and paragraph views do
not have default handlers.

[p. 7-57]
ViewRawInkScript
view:ViewRawInkScript(strokeBundle)
Is sent when sketch ink is passed to a view. The system searches for this
method in the current view and its protos.
strokeBundle           Stroke data for the sketch ink.
Returns true if your method handles the incoming sketch ink and nil if not.
If you do not handle the sketch ink, the edit and paragraph view default
handlers are used. Note that views other than edit and paragraph views do
not have default handlers.
