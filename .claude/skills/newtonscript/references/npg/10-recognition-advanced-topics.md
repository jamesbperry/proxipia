# Newton Programmer's Guide 2.0, Chapter 10: Recognition: Advanced Topics

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 10-1]
This chapter describes advanced uses of the Newton recognition system. If you are
developing an application that supports ink text, implements specialized recognition
system behavior, or provides unusual input views, you’ll need to understand one or
more topics presented here. This chapter describes
■ the use of recConfig frames. An individual view can use a recConfig frame
to specify its own recognition behavior, support ink text, specify baseline
information, support deferred recognition, and define input areas for single letters.
■ the use of text-corrector views and text-correction information.
■ the programmatic manipulation of system dictionaries and custom dictionaries.
Before reading this chapter, you should understand the contents of Chapter 9,
“Recognition,” which provides an overview of the recognition system and
describes how to implement its most common behaviors. Depending on your
application development goals, you may also find it helpful to be familiar with
soups, as described in Chapter 11, “Data Storage and Retrieval.”
About Advanced Topics in Recognition 10
This section provides conceptual information regarding
■ how views configure recognizers and dictionaries based on the interaction of
view flags, recConfig frames, recToggle views, and recognition-related
user preferences.
■ the use of protoCharEdit views.
■ deferred recognition.
How the System Uses Recognition Settings 10
A number of settings that control the behavior of the various recognizers are
specified by the system’s user configuration data. All views that perform recognition
inherit behavior from these values, which is why it’s rarely appropriate for individual

[p. 10-2]
applications to change these system-wide settings. Instead, individual views can
customize their own recognition behavior by using a recConfig frame or
recToggle view to override these inherited values locally.
In practice, most views’ recognition behavior is defined by a combination of
inherited and overridden values. For example, because most users tend not to
change the speed at which they write, it’s common for views to use inherited values
for the timeoutCursiveOption slot, which specifies the relative delay required
to consider a group of input strokes complete. At the same time, individual views
may customize certain recognition settings by overriding values that would
otherwise be inherited from the system’s user configuration data. For example, a
view can use a recConfig frame to disable the automatic addition of new words
to the user dictionary.
A view based on the protoRecToggle system prototype provides another way to
override inherited recognition settings. This view provides a picker that allows the
user to change recognition settings easily. Each view controlled by this picker must
provide a _recogSettings slot that the picker sets according to the user’s
current choice of recognition settings. The value in the _recogSettings slot
overrides values inherited from the system’s user configuration data.
Your application supplies only one _recogSettings slot for each recToggle
view it provides. Because views use parent inheritance to find a _recogSettings
slot, a single recToggle view and a single _recogSettings slot can control
the recognition behavior of one view or multiple views, depending on the
_recogSettings slot’s position in the view hierarchy. For more information, see
“Creating the _recogSettings Slot” beginning on page 10-20.
You can also provide an optional RecogSettingsChanged method in the
_parent chain of any view controlled by the recToggle view. If a
RecogSettingsChanged method is provided, the recToggle view sends this
message to self when the user chooses an item in the recToggle picker.Your
RecogSettingsChanged method can perform any application-specific task that
is appropriate; typically, this method reconfigures recognition settings in response
to the change in the recToggle view’s state.
Finally, any view can provide an optional recConfig frame that specifies the
view’s recognition behavior at the local level.
Although recConfig frames have thus far been presented as simply an alternate
interface to the recognition system, they are actually used internally by the system
to represent the recognition behavior of each view. When the user writes, draws, or
gestures in a view, the system builds a recConfig frame that specifies the precise
settings of all the recognizers needed for the view. If you supply a recConfig
frame for the view, the recConfig frame that the system builds is based on the
recConfig frame you have supplied and any recognition-related user preferences
that may apply.

[p. 10-3]
On the other hand, if the view does not supply a recConfig frame, the recognition
system builds one based on the set of view flags enabled for that view, the contents
of its dictionaries slot (if present) and any recognition-related user preferences
that may apply. Thus, every view that performs recognition is eventually associated
with a recConfig frame that the system uses to perform setup tasks when the
view is opened.
Note that the recConfig frame actually used to configure recognition is the one
that the system builds, not the one that you supply. The recConfig frame that
you supply is referenced by the _proto slot of the recConfig frame that the
system builds.
The recConfig frame built by the system is passed to a recognition area, which is
an object used internally by the system to describe the recognition characteristics
of one or more views. Because similar views can share an area, the use of
recognition areas minimizes the reconfiguration of the recognition system required
to respond to changes in views on the screen.
A small number of recognition areas are kept in a cache. You can change the
recognition behavior of a view dynamically by specifying new recognition settings
and invalidating the area cache. The next time the view accepts input, the system
builds a new recognition area reflecting its currently-specified recognition behavior
and the dictionaries it is to use for recognition.
In addition to providing an efficient and flexible means of configuring the
recognition system programmatically, recConfig frames provide support for
future expansion of the recognition system. The recConfig frame allows
applications to specify recognition configurations in a uniform way that is not
dependent on the use of any particular recognizer engine. Although the Newton
platform currently supports only its built-in recognizers, future versions of the
system may permit the use of third-party recognizer engines.
The system provides several standard recConfig frames that can be placed in your
view’s recConfig slot or used as a starting point for building your own
recConfig frames. For descriptions of system-supplied recConfig frames, see
“System-Supplied recConfig Frames” (page 8-18) in Newton Programmer’s
Reference.
In summary, the recognition behavior that a view exhibits is ultimately determined
by a combination of the following values:
■ values inherited from the system’s user configuration data.
■ values in the view’s viewFlags and entryFlags slots.
■ values in the view’s dictionaries slot when the vCustomDictionaries
flag is set.
■ values specified by an optional recToggle view, which may override values
inherited from user configuration data or supply additional values.

[p. 10-4]
■ values specified by an optional recConfig frame, which may override values
inherited from user configuration data, override values specified by a
recToggle view, or supply additional values.
ProtoCharEdit Views 10
The protoCharEdit system prototype provides a comb-style entry view (or
comb view) that allows the user to edit individual characters in words easily.
Figure 10-1 Example of protoCharEdit view
Individual character positions (or cells) in the comb view are delimited by vertical
dotted lines. Each cell that can be edited has a dotted line beneath it to indicate that
it can be changed. The user can edit a character by writing a new character over
one currently occupying a cell; the recognized value of the character is displayed in
the cell. When the user taps a cell, it displays a picker containing the best
interpretations of the input strokes. The user can correct the character in that
position by choosing an item from the picker.
The user can delete an individual character by tapping it and then selecting
“Delete” from the picker that is displayed. Alternatively, the user can delete one or
more characters by writing the scrub gesture over one or more cells.
The user can insert a space by tapping on the cell at the position that the new space
is to occupy and choosing Insert from the picker that is displayed.
Alternatively, the user can enter the caret gesture in a cell to perform the same
operation. When an insertion takes place in a cell already occupied by a character,
the comb view shifts that character and those comprising the rest of the word to
the right.
Tapping a blank cell before or after a word in the comb view displays a list of
punctuation characters that may be appropriate for that position.
The recognition behavior of a protoCharEdit view is controlled by values you
supply in an optional template slot. If this slot’s value is nil, the comb view is
said to be unformatted because input is not restricted in any way. The recognition
behavior of an unformatted comb view is similar to that of the text-corrector view
provided by the built-in Notepad application: all characters are allowed, insertion
and deletion are supported fully, and spaces are added at the ends of words to allow
them to be extended.

[p. 10-5]
A formatted comb view utilizes a template you define which specifies characteristics
of the view’s behavior or appearance. A comb view’s template may specify an
initial value for the string that the view displays, the editing characteristics for each
position in the comb view, and filters that restrict the values recognized in each of
these positions. The template may also define methods for initializing and postprocessing the string displayed by the comb view. These methods may be useful
when the string displayed in the comb needs to be different from the input string or
when an externally-displayed string must differ from its internal representation.
When the user taps a character in a formatted comb view, it displays the list of
characters specified by its template, if that list contains ten or fewer items. (Note
that this value may change in future platforms.) Otherwise, it displays the list of
top-ranking alternate interpretations returned by the text recognizer.
Ambiguous Characters in protoCharEdit Views 10
Because there are several characters that are ambiguous in appearance—for
example, the value zero (0) and the letter O, or the value one (1) and the letter L—
the built-in system fonts provide enhanced versions of these characters that
improve their readability. However, continuous use of these characters can be
distracting to the user. Thus, these fonts contain character codes that map to
alternate versions of the ambiguous characters, and the system provides functions
for mapping between the codes for the normal and enhanced characters. For more
information, see the descriptions of the MapAmbiguousCharacters and
UnMapAmbiguousCharacters functions under “protoCharEdit Functions and
Methods” (page 8-47) in Newton Programmer’s Reference.
Deferred Recognition 10
Deferred recognition is the ability to convert strokes to text at some time other
than when the strokes are first entered on the screen. Views that are to perform
deferred recognition must be capable of capturing ink text or ink. For example, a
view that bases its recConfig frame on the system-supplied ROM_InkOrText
frame and uses a protoRecToggle view to configure the recognition system
need not do anything more to provide the deferred recognition feature.
This section describes the user interface to deferred recognition and then provides a
programmer’s overview of this feature.
User Interface to Deferred Recognition 10
A view that performs deferred recognition uses the same settings as it would for
real-time text recognition: a combination of settings specified by user preferences
and settings specified by the view flags or recConfig frame associated with the
view in which recognition takes place.

[p. 10-6]
The user can enter unrecognized ink by enabling ink text or sketch ink. In this
mode, strokes appear as ink. To convert the ink to text, the user double-taps the ink
word; the user can cause multiple words to be recognized by selecting them
beforehand and then double-tapping the selection. The recognition system responds
by inverting the ink word or selection, as shown in Figure 10-2, and returning the
recognized text, which replaces the selection.
Figure 10-2 User interface to deferred recognition, with inverted ink
Programmer’s Overview of Deferred Recognition 10
Deferred recognition is available in views based on the clEditView class or
clParagraphView views that support ink text. This feature works with any
amount of input, from a single letter to a full page of text.
To initiate deferred recognition, the user double-taps the child views that display
the ink to be recognized. The recognized text is added to an edit view as if the user
had just written it. That is, a new clParagraphView child is added, or the
recognized text is appended to a nearby clParagraphView. After the recognized
text has been added, the original view containing the sketch ink or the ink text is
removed from its edit view parent.
Deferred recognition also invokes the ViewAddChildScript and
ViewDropChildScript methods of the recognized text and unrecognized ink
views. Words added to nearby paragraphs invoke ViewChangedScript
methods for those paragraphs, updating the text slot in those views; for some
paragraph views, the viewBounds slot is updated as well.
You can pass recConfig frames to the global functions Recognize,
RecognizePara, and RecognizePoly to implement your own form of
deferred recognition. For more information, see “Deferred Recognition Functions”
(page 8-89) in Newton Programmer’s Reference.

[p. 10-7]
Compatibility Information 10
The ReadDomainOptions function is obsolete. It has been replaced by the
ReadCursiveOptions function.
The AddToUserDictionary function is obsolete. It has been replaced by the
AddWord method of the review dictionary.
Two new dictionary constants, kMoneyOnlyDictionary and
kNumbersOnlyDictionary, provide access to new lexical dictionaries used for
recognizing monetary and numeric values, respectively.
Most lexical dictionaries are no longer locale-specific—aside from a few exceptions,
each lexical dictionary is used for all locales. For detailed information, see
“System-Supplied Dictionaries” (page 8-16) in Newton Programmer’s Reference.
All of the dictionary information provided by previous versions of system software
is still present in version 2.0; however, certain dictionary constants now provide a
superset of the information they previously referenced, as follows:
■ The kLastNamesDictionary is obsolete. This information is now included
in the kSharedPropersDictionary dictionary.
■ The kLocalCompaniesDictionary constant is obsolete.This information is
now included in the kSharedPropersDictionary dictionary.
■ The kLocalStatesAbbrevsDictionary constant is obsolete.This
information is now included in the kSharedPropersDictionary dictionary.
■ The kDateLexDictionary constant is obsolete. It has been replaced by the
kLocalDateDictionary constant.
■ The kTimeLexDictionary constant is obsolete. It has been replaced by the
kLocalTimeDictionary constant.
■ The kMoneyLexDictionary constant is obsolete. This information is now
included in the kLocalNumberDictionary dictionary.
■ The kNumberLexDictionary constant is obsolete. This information is now
included in the kLocalNumberDictionary dictionary.
Using Advanced Topics in Recognition 10
This section describes how to provide advanced recognition behaviors. It presumes
understanding of conceptual material provided in this and other chapters. Topics
discussed here include
■ using recConfig frames to specify recognition behavior
■ changing the recognition behavior of views dynamically

[p. 10-8]
■ using protoRecToggle views to specify recognition behavior
■ defining single-letter input areas within a view
■ accessing text correction information
■ using custom dictionaries for recognition
■ manipulating the review dictionary (includes the user dictionary, expand
dictionary, and auto-add dictionary)
■ using protoCharEdit views for correcting text
■ using stroke bundles
Using recConfig Frames 10
This section describes how to use a recConfig frame to specify a view’s
recognition behavior. Note that the use of view flags is generally the best (and
simplest) way to configure views to recognize common input such as words and
shapes. You need not use a recConfig frame unless you require some recognition
behavior that cannot be provided using the view’s viewFlags and
dictionaries slots. For example, the use of a recConfig frame is required for
views that restrict recognition of individual characters to a specified set, or
implement customized forms of deferred recognition.
This section describes the use of recConfig frames for
■ enabling recognizers
■ supporting ink text
■ fine-tuning recognition options
■ specifying the dictionaries used for recognition
A recConfig frame can be used to specify any set of recognizers and
dictionaries, including combinations not supported by the view flag model;
however, views controlled by recConfig frames are subject to the same
limitations as all views that perform recognition:
■ The text recognizer (printed or cursive) made available to all views is determined
by the value of the letterSetSelection slot in the system’s user
configuration data. Individual views cannot override this system-wide setting.
■ The system’s ability to save learning data is enabled by the value of the
learningEnabledOption slot in the system’s user configuration data.
Individual views cannot override this system-wide setting.
Do not include letterSetSelection or learningEnabledOption slots in
your recConfig frame.

[p. 10-9]
Creating a recConfig Frame 10
For any view that is to use a recConfig frame, you must supply a recConfig
slot, usually by defining it in your view’s template. The frame in your view’s
recConfig slot must be modifiable; that is, it must be RAM-based. When your
view template supplies a recConfig frame, the view system builds a RAM-based
recConfig frame along with the view—you need not do anything more to cause
the view to use the recConfig frame.
To create your own recConfig frame at run time, you need to call the
PrepRecConfig function to create a RAM-based recConfig frame that the
system can use. Although you could obtain similar results by cloning a
recConfig frame that your view template defines, using the PrepRecConfig
function is more efficient:
■ The PrepRecConfig function creates a smaller frame than that obtained by
cloning your view template’s recConfig frame.
■ The frame that the PrepRecConfig function returns can be used as it is by the
recognition system. Any other frame that you place in the view’s recConfig
slot is used by the system to create the recConfig frame actually used by the
view, with the result being the creation of two frames in RAM rather than just one.
■ Consistent use of this function to create recConfig frames saves RAM by
permitting similar recConfig frames to share the same frame map.
A function similar to the PrepRecConfig function, the BuildRecConfig
function, is provided for debugging use. Do not use the BuildRecConfig
function to create your RAM-based recConfig frame. The argument to the
BuildRecConfig function is the view itself, rather than its recConfig frame.
This function builds an appropriate recConfig frame for the specified view,
regardless of whether the view defines one. The system does not use the
recConfig frame that this function returns, however—as stated previously, this
frame is for debugging use only.
IMPORTANT
The contents of the inputMask slot in the view’s recConfig
frame must match the input mask (the recognition-related bits)
provided by the view’s viewFlags slot. For more information on
this slot and others that the recConfig frame may contain, see
“protoRecConfig” (page 8-36) in Newton Programmer’s
Reference. ▲
You can base your recConfig frame on one of the system-supplied recConfig
frames by simply placing the appropriate constant in your view template’s
recConfig slot. Alternatively, you can place in this slot a frame that uses its
_proto slot to reference one of the system-supplied recConfig frames. A third
way to define a recConfig frame is to supply all necessary values yourself. The

[p. 10-10]
exact complement of slots and values required is determined by the recognition
features your recConfig frame is intended to supply; for more information,
including complete descriptions of the system-supplied recConfig frames, see
“System-Supplied recConfig Frames” (page 8-18) in Newton Programmer’s
Reference.
Once you’ve created a RAM-based recConfig frame, you must cause the
recognition system to use it. This process is described in “Changing Recognition
Behavior Dynamically” beginning on page 10-17. For a code example showing
how to create a recConfig frame based on one of the system-supplied
prototypes, see “Creating Single-Letter Input Views” beginning on page 10-15.
Using RecConfig Frames to Enable Recognizers 10
To enable or disable recognizers unconditionally, supply appropriate values
for the doTextRecognition, doShapeRecognition, or
doInkWordRecognition slots your view’s recConfig frame provides. For
descriptions of these slots, see “protoRecConfig” (page 8-36) in Newton
Programmer’s Reference.
For some operations, you may wish to restrict the recognizers that the user can
enable in a view while still respecting the rest of the preferences indicated in the
system’s user configuration data. The optional slots allowTextRecognition
and allowShapeRecognition in the view’s recConfig frame are intended
for use with views having an input mask that is vAnythingAllowed. For
complete descriptions of these slots, see “protoRecConfig” (page 8-36) in Newton
Programmer’s Reference. Note that you can also allow the user to set the values of
these slots from a protoRecToggle view instead of setting them yourself in the
recConfig frame.
Views that use the allowSomethingRecognition slots allow the user to turn on
only the recognizers that you specify while respecting all other user preferences.
Any subset of allowSomethingRecognition slots can be specified to allow
the user to enable any appropriate combination of recognizers from the
protoRecToggle view or user preferences.
For example, setting the value of the allowTextRecognition slot to true
allows the user to enable the text recognizer in the view controlled by the
recConfig frame while the doTextRecognition slot in the system’s user
configuration data holds a non-nil value.
Returning Text, Ink Text or Sketch Ink 10
This section discusses the use of recToggle views with system-supplied view
classes and recConfig frames to provide views that can display text, ink text, or
sketch ink.

[p. 10-11]
Sketch ink, like shapes, is displayed only in views based on the clEditView
class. As a rule of thumb, consider sketch ink and ink text to be mutually exclusive
when configuring recognition in views; for best results, configure your input view
to recognize only one of these two data types.
Views based on the clEditView class handle sketch ink and ink text automatically.
For other views, the system invokes the view’s ViewInkWordScript or
ViewRawInkScript method when ink arrives. For more details, see the
descriptions of these methods in Newton Programmer’s Reference.
The system-supplied ROM_rcInkOrText constant provides a ready-to-use
recConfig frame that allows views based on the clParagraphView class to
contain ink text in addition to normal text. To use this recConfig frame to create
a view that supports ink text, you’ll need to take the following steps:
■ Create a view template that protos from the clParagraphView class.
■ In your view template, create a recConfig slot that holds the
ROM_rcInkOrText constant. For more information, see “Creating a recConfig
Frame” beginning on page 10-9.
■ Provide a protoRecToggle view that allows the user to choose text or ink
text settings; if your application provides a status bar, you need to provide the
recToggle view as one of its children. For more information, see “Creating
the recToggle View” beginning on page 10-19.
■ Provide a _recogSettings slot at an appropriate position in the recToggle
view’s _parent chain. For more information see “Creating the _recogSettings
Slot” beginning on page 10-20.
Normally, the input view tries to recognize input using all currently enabled
recognizers. If no recognizers are enabled or if recognition fails for some reason—
for example, due to messy input or some sort of error—then the view system
converts the input strokes into ink. The doInkWordRecognition slot in the
input view’s recConfig frame specifies the kind of ink that the system creates
from the input strokes.
When the doInkWordRecognition slot holds a non-nil value, the system
returns ink text; when this slot holds the nil value, the system returns sketch ink.
This slot is described fully in “protoRecConfig” (page 8-36) in Newton
Programmer’s Reference. Table 10-1 on page 10-12 summarizes the kinds of data
returned by the recognition system when recognition fails in an edit view or
paragraph view that is controlled by a recToggle view.
Note that when the input view is set to recognize shapes, the smoothed and cleaned
up ink that is returned may be ink text but is more likely to be a curve shape. Aside
from the failure of shape recognition, the only time raw ink is returned to the view
is when its associated recToggle is set to “Sketches”.

[p. 10-12]
As an alternative to using a recConfig frame to provide support for ink text, you
can set your clParagraphView view’s vAnythingAllowed mask. Although
this is truly the easiest way to support ink text, it is less-preferred because it
provides you the least control over the view’s recognition behavior. A variation on
this approach that may provide better performance is to enable an appropriate set
of view flags rather than setting the vAnythingAllowed mask. The best way to
support ink text, however, is through the use of a recConfig frame that provides
appropriate values.
Regardless of the approach you take to provide ink text support, you should test
your view’s recognition behavior under both text recognizers, and under any other
configurations your recToggle view provides.
To support both ink text and sketch ink in a single view, or to take other applicationspecific action in response to changes in the state of a recToggle view, your view
can provide a RecogSettingsChanged method that reconfigures the its
recognition behavior dynamically. For more information, see “Changing
Recognition Behavior Dynamically” beginning on page 10-17.
For more information on protoRecToggle views, see “Using protoRecToggle
Views” beginning on page 10-19. For detailed descriptions of recConfig frames,
see “protoRecConfig” (page 8-36) and “System-Supplied recConfig Frames”
(page 8-18) in Newton Programmer’s Reference.
Fine-Tuning Text Recognition 10
To fine-tune either text recognizer’s interpretation of input strokes, you can add the
optional speedCursiveOption, timeoutCursiveOption, and
letterSpaceCursiveOption slots to the recConfig frame. These
mechanisms for controlling recognizer behavior may affect various recognizers
differently. For more information, see “protoRecConfig” (page 8-36) in Newton
Programmer’s Reference. For a discussion of the dictionaries slot, see “Using
Your RAM-Based Custom Dictionary” beginning on page 10-28.
Table 10-1 Recognition failure in paragraph or edit view controlled by recToggle
Recognizer enabled
by recToggle view Returns on failure
Text Ink text
Ink text Ink text (does not fail)
Shapes Sketch ink, smoothed
Sketch ink Nothing (occurs rarely)

[p. 10-13]
Manipulating Dictionaries 10
You can control the view’s use of dictionaries by including in your recConfig
frame the dictionaries, rcSingleLetters, or
inhibitSymbolsDictionary slots as appropriate. These slots are described in
“protoRecConfig” (page 8-36) in Newton Programmer’s Reference.
Single-Character Input Views 10
When recognizing single characters, the recognizer sometimes has difficulty
determining individual characters’ baseline or size; for example, it can be difficult
to distinguish between an upper case P and a lower case p when relying strictly on
user input. If you know where the user will be writing with respect to a
well-defined baseline, you can provide an rcBaseInfo or rcGridInfo frame to
specify to the recognition system precisely where characters are written.
The rcBaseInfo Frame 10
 The rcBaseInfo frame is especially valuable in improving the recognition of
single characters, for which it is sometimes difficult to derive baseline or letter-size
values from user input.
Figure 10-3 depicts the editing box that an rcBaseInfo frame defines.
Figure 10-3 Single-character editing box specified by rcBaseInfo frame
The NewtonScript code used to create the baseline information for the editing box
shown in Figure 10-3 looks like the following example.
rcBaseInfo := {
base: 140,// global y-coordinate of baseline
smallHeight:15,// height of a lower case x
bigHeight:30,// height of an upper case X
descent:15,// size of descender below baseline
};
base descent
smallHeight
bigHeight

[p. 10-14]
To obtain the best performance and to conserve available memory, create your
rcBaseInfo frame by cloning the frame provided by the
ROM_canonicalBaseInfo constant. Store your frame in a slot named
rcBaseInfo in your input view’s recConfig frame.
For a detailed description of the rcBaseInfo frame, see “Data Structures Used in
recConfig Frames” (page 8-24) in Newton Programmer’s Reference.
The rcGridInfo Frame 10
The rcGridInfo frame allows you to define the position of one or more singleletter input areas within a single input view. Its purpose is to facilitate the creation
of views having multiple single-letter input areas, such as might be used by a
crossword puzzle application. Providing a separate view for each single letter input
area would be extremely inefficient; the use of an rcGridInfo frame allows you
to draw one view that provides the illusion of many input views, by defining to the
recognizer the size of an individual input area and the spacing between input areas.
Figure 10-4 depicts an example of the grid that an rcGridInfo frame defines.
The boxes shown in this figure are not views themselves, just lines on the screen
that indicate the location of the input areas to the user. The recognition behavior is
provided by the view that draws these boxes; the rcGridInfo frame helps the
recognizer determine the precise location of user input, and, consequently, where to
display its output. By providing the proper slots, you can use an rcGridInfo
frame to define a row, column, or matrix (as shown in the figure) of single-letter
input areas within a view.
Figure 10-4 Two-dimensional array of input boxes specified by rcGridInfo frame
boxRight
boxBottom
boxTop
xSpace
ySpace
boxLeft

[p. 10-15]
If you provide a grid in which the user is to write characters or words, you need to
use an rcGridInfo frame to define the grid to the text recognizer. For example,
the protoCharEdit system prototype uses an rcGridInfo frame internally to
define the input areas (cells) in the comb view it provides.
The recognizer uses the information in an rcGridInfo frame to make charactersegmentation decisions. You can use the rcGridInfo frame in conjunction with
an rcBaseInfo frame to provide more accurate recognition within boxes in a
single view. Recognition in the most recently used grid box begins as soon as the
user writes in a new box in the grid.
The NewtonScript code used to create the grid shown in Figure 10-4 looks like the
following example.
rcGridInfo := {
boxLeft: 100,// x coordinate of left of top-left box
boxRight:145,// x coordinate of right of top-left box
xSpace:55,// x distance from boxLeft to boxLeft
boxTop: 50,// y coordinate of top of top-left box
boxBottom:95,// y coordinate of bottom of top-left box
ySpace:55// y distance from boxTop to boxTop
};
To obtain the best performance and to conserve available memory, create your
rcGridInfo frame by cloning the frame provided by the
ROM_canonicalCharGrid constant. Store your frame in a slot named
rcGridInfo in your view’s recConfig frame.
For a detailed description of the rcGridInfo frame, see “Data Structures Used in
recConfig Frames” (page 8-24) in Newton Programmer’s Reference
Creating Single-Letter Input Views 10
The following code fragment creates a single-letter input view’s recConfig
frame. This frame, which includes rcBaseInfo and rcGridInfo frames, is
based on the ROM_rcSingleCharacterConfig frame supplied by the system.
// specify box (or horizontal array of boxes)
// into which character(s) are written.
myView := {
recConfig: ROM_rcsinglecharacterconfig,
…}
// height of a lowercase letter
constant kSmallHeight := 11;

[p. 10-16]
// indent from left of view to first letter
constant kBoxIndent := 4;
// width of a single box in the grid
constant kCellWidth := 24;
// create editable recConfig frame and set initial values
myView.ViewSetupDoneScript := func()
begin
// prebuild RAM copy that we can change
recConfig := PrepRecConfig(recConfig);
// set these same flags in myView.viewFlags
recConfig.inputMask :=
vClickable+vGesturesAllowed+vCustomDictionaries;
// get global bounds of enclosing view
local box := :GlobalBox();
// calc left edge of boxes in grid
local leftX := box.left + kBoxIndent;
// specify baseline and expected letter height
recConfig.rcBaseInfo :=
{
// baseline for writing
base: box.top + viewLineSpacing,
// height of a small letter
smallHeight: kSmallHeight,
};
// specify horizontal info for an array of boxes
recConfig.rcGridInfo :=
{
// left edge of first box
boxLeft: leftX,
// right edge of first box
boxRight: leftX + kCellWidth,
// width to left edge of next box
xSpace: kCellWidth,
};
// use new settings
PurgeAreaCache();
end;

[p. 10-17]
The PurgeAreaCache function causes the recognition system to adopt the
settings that the recConfig frame specifies. This function is explained in more
detail in the next section, “Changing Recognition Behavior Dynamically.”
Normally, you need not call the PurgeAreaCache function when specifying a
recConfig frame as part of a view’s template. However, you must call this
function to change a recConfig frame at run time. For example, the previous
code fragment calculates values determining the size and location of the grid view
according to the size of the enclosing parent view; thus, the parent view must
already exist before the grid view’s recConfig frame can be constructed.
Therefore, the grid view’s recConfig frame is constructed from within the
ViewSetupDoneScript method of the parent view that encloses the grid view.
At the time the viewSetupDoneScript method is executed, the system has
already used the recConfig frame supplied by the enclosing view’s template. In
order to cause the system to use the new recConfig frame—the one that defines
the grid view—the ViewSetupDoneScript method must call the
PurgeAreaCache function.
Changing Recognition Behavior Dynamically 10
To change a view’s recognition behavior dynamically, you must indicate the view’s
new configuration (by setting view flags, changing the view’s dictionaries
slot, or defining a recConfig frame) and make the recognition system use the
new settings. The system supplies three functions that you can use to make the
system adopt new recognition settings; each is appropriate for a particular situation.
The function you use to adopt new settings depends on whether you are changing
the recognition behavior of all views or just changing the behavior of individual
views. Changes to user preferences for recognition affect the recognition behavior
of all views. On the other hand, changing the value of a single view’s viewFlags
or recConfig slot affects that view only.
Note
It is recommended that you do not change any user settings
without confirmation from the user. ◆
To change the recognition behavior of a single view dynamically, use the global
function SetValue to change the value of the view’s viewFlags slot or
recConfig slot. In addition to setting the new value, the SetValue function
invalidates the area cache, which is a buffer that stores a small number of
recognition areas. Your changes to recognition behavior are incorporated when the
recognition area for your view is rebuilt.

[p. 10-18]
▲ WARNING
The SetValue function may not be appropriate for
setting the entryFlags slot in views that do not
have a viewFlags slot. In these kinds of views, set the
value of the entryFlags slot directly and then call the
PurgeAreaCache function to invalidate the area cache. If you
have changed values in the system’s user configuration data, call
the ReadCursiveOptions function instead of the
PurgeAreaCache function. ▲
You can also use the PurgeAreaCache function to invalidate the area cache. This
function provides an efficient way to force the reconstruction of recognition areas
after you’ve changed the values of slots in multiple views. Note, however, that this
function does not resynchronize the recognition system with changes in the
system’s user configuration data. Do not call PurgeAreaCache to effect changes
in user preferences for recognition.
User preferences that affect recognition behavior are saved as slot values in the
system’s user configuration data. Some of these values, such as that of the
timeoutCursiveOption slot, affect all views; others affect only views that set
the vAnythingAllowed mask. For detailed information about the slot you need
to set, see its description in “System-Wide Settings” (page 8-2) in Newton
Programmer’s Reference.
When setting user preferences for recognition, do not modify the system’s user
configuration data directly. Instead, use the GetUserConfig and
SetUserConfig global functions to manipulate user configuration values.
After calling the SetUserConfig function to set one or more new values, you
must call the ReadCursiveOptions function to cause the recognition system to
use the new values. Do not call the PurgeAreaCache function after changing
values in the system’s user configuration data—this function does not even test for
changes to user preferences. Because the ReadCursiveOptions function
invalidates the area cache, you need not call the PurgeAreaCache function after
calling the ReadCursiveOptions function.
IMPORTANT
The view’s viewFlags slot must contain the same recognition
flags as the inputMask slot in its recConfig frame. Certain
view system operations depend on the viewFlags slot being set
up properly. ▲

[p. 10-19]
Using protoRecToggle Views 10
A protoRecToggle view changes the recognition behavior of views by overriding
values inherited from the system’s user configuration data. Note that values in the
view’s recConfig frame override settings specified by the protoRecToggle view.
The protoRecToggle view is usually used with clEditView views that set the
vAnythingAllowed mask or clParagraphView views that support ink text.
Take the following steps to use a protoRecToggle view.
■ Create the recToggle view in NTK. If your application has a status bar, you
need to provide the recToggle view as a child of the status bar.
■ Configure input views appropriately to support the choices your recToggle
view provides. To do so, you need to provide an appropriate recConfig frame
or set the vAnythingAllowed mask for each view that is to be controlled by
the recToggle view.
■ Provide a _recogSettings slot at a place in the _parent chain that allows
each view controlled by the recToggle view to inherit this slot.
You can take the following optional steps to customize your recToggle view’s
appearance or behavior:
■ Provide a _recogPopup slot specifying the items to be included in the
protoRecToggle picker.
■ Implement a RecogSettingsChanged method in the _parent chain of any
view controlled by the recToggle view.
The next several sections describes these steps in detail.
Creating the recToggle View 10
To create a recToggle view, you’ll first need to sketch it out in the NTK layout
editor. When you do so, you’ll notice that regardless of where you draw it, the view
will appear in the upper-left corner of the layout. This is because the recToggle
view is intended to be displayed as a child of the status bar in applications that
have one.
When a recToggle view is a child of your application’s status bar, the view system
positions the recToggle view on the status bar automatically, ignoring the value
of the recToggle view template’s viewBounds slot in the process. When the
recToggle view is not a child of the status bar, you must create a viewBounds
slot for it and set appropriate values for this slot.

[p. 10-20]
Configuring Recognizers and Dictionaries for recToggle Views 10
Regardless of whether you use a recConfig frame or view flags to specify your
view’s recognition behavior, the view must be capable of enabling recognizers and
dictionaries appropriate for each choice in the recToggle picker. If your view
does not support all of the recognition settings provided by the default recToggle
view, you need to provide a _recogPopup slot that restricts the choices appearing
in the picker that the recToggle view displays. For more information, see
“Providing the _recogPopup Slot” beginning on page 10-22.
If you are using a recConfig frame to specify your view’s recognition behavior,
you can place the ROM_rcPrefsConfig constant in your recConfig frame’s
_proto slot to provide a general-purpose recConfig frame that allows
recognition of all forms of pen input. Note that you must also enable recognition
behavior and dictionaries as appropriate in order to produce useful behavior.
Creating the _recogSettings Slot 10
Applications that use a recToggle view must provide a _recogSettings slot
in a view that is a parent to both the recToggle view and the input view it
controls. Your view template should specify an initial value of nil for this slot.
Each time the user chooses an item from the recToggle picker, it saves a value
representing its current setting in this slot. You can preserve the user’s recognition
settings by saving the contents of this slot when your application closes and
restoring this slot’s value when your application reopens.
When a single recToggle view controls recognition for all of your application’s
views, the _recogSettings slot can reside in the application’s base view, as
shown in Figure 10-5.
This approach can be used to synchronize the recognition behavior of multiple
views; for example, the built-in Notes application uses a single recToggle view
to control the recognition behavior of all currently visible notes. All of the views
controlled by a single recToggle view must provide the same set of recognizers
and dictionaries.
When each of several recToggle views must control individual input views, you
must provide a _recogSettings slot for each recToggle view at an
appropriate place in the _parent chain of each view that performs recognition, as
shown in Figure 10-6.

[p. 10-21]
Figure 10-5 One recToggle controls all views
Figure 10-6 Each recToggle view controls a single input view
Input Strokes
recognized as
recognized as
recognized as
appBase

myRecToggle
Input Strokes
recognized as
recognized as
recognized as
appBase
recToggle3
recToggle2
recToggle1

[p. 10-22]
When the view receives input, it uses parent inheritance to find configuration
information. If a _recogSettings slot exists in the view’s _parent chain, the
view uses the value of this slot, along with values supplied by an optional
recConfig frame and values inherited from the system’s user configuration data.
The recToggle view’s ViewSetupFormScript method uses the value of the
_recogSettings slot to set the state of the recToggle view. To restore the
recognition settings that were in effect the last time your application was used, you
can save the value of the _recogSettings slot when the application closes and
restore the value of this slot when the application reopens. If you prefer that the
recToggle view always open to a default setting, rather than a saved one, you
can place the value nil in the _recogSettings slot when your application opens.
Providing the _recogPopup Slot 10
You can customize the appearance and behavior of your recToggle view by
providing a _recogPopup slot in its view template. This slot contains an array of
symbols corresponding to items included in the picker that the recToggle view
displays. The first item in the array appears at the top of the picker and specifies the
default recognizer enabled by the recToggle view. The picker includes subsequent
items in the order in which they appear in the array.
Table 10-2 summarizes the symbols that may appear in the _recogPopup slot,
along with the corresponding item each produces in the recToggle picker.
To specify that the recToggle view enable a default recognizer other than the one
specified by the first symbol in the _recogPopup array, your recToggle view’s
template can provide a defaultItem slot. This slot holds an integer value
specifying the array element to be used as the default.
Table 10-2 Symbols appearing in the _recogPopup slot
Symbol Represents Picker item
'recogText Text recognizer Text
'recogInkText Ink text Ink Text
'recogShapes Shape recognizer Shapes
'recogSketches Raw ink Sketches
'recToggleSettings Handwriting Recognition
preferences slip
Preferences
'pickSeparator No selection Dashed line

[p. 10-23]
Avoid including inappropriate items in the recToggle popup, such as an ink text
item for a view that does not support ink text. It is your responsibility to ensure that
the _recogPopup array includes only symbols representing valid choices for the
view that the recToggle configures.
Accessing Correction Information 10
As words are recognized, the system saves correction information that includes
■ the stroke bundle. (See “Unrecognized Strokes” on page 9-7.)
■ alternate interpretations returned by the recognizer. (See “Classifying Strokes”
on page 9-3.)
■ learning data. (See “Correction and Learning” on page 9-13.)
You can call the GetCorrectInfo global function at any time to obtain
correction information for recently-recognized words. This function returns a
correctInfo frame based on the protoCorrectInfo system prototype.
The info slot in the correctInfo frame holds an array of wordInfo frames
based on the protoWordInfo system prototype. Each wordInfo frame
represents a single written word.
The max slot in the correctInfo frame specifies the maximum number of words
for which it holds correction information. When adding a new element to the info
array will cause this array to exceed the size specified by the max slot, the system
removes the first element of the info array, uses its learning data if necessary, and
adds the new wordInfo frame to the info array.
The correctInfo frame provides a number of methods that you can use to
manipulate its contents; for more information, see “CorrectInfo Functions and
Methods” (page 8-54) in Newton Programmer’s Reference.
Each wordInfo frame specifies the following information:
■ the view that contains the word.
■ the position of the word within the clParagraphView view that displays it.
■ the list of alternate interpretations of the input strokes.
■ an identifier specifying the recognizer that interpreted the input.
■ a stroke bundle (optional).
■ learning data (optional).
As an alternative to obtaining wordInfo frames from the correctInfo frame,
you can extract these frames from the word unit passed to an optional
ViewWordScript method that your view provides. For a description of this
method, see “Application-Defined Recognition Methods” (page 8-66) in Newton
Programmer’s Reference.

[p. 10-24]
The wordInfo frame provides methods that you can use to manipulate its
contents; for more information, see “WordInfo Methods” (page 8-62) in Newton
Programmer’s Reference.
The alternate interpretations of a recognized word are provided as wordInterp
frames based on the protoWordInterp system prototype. An array of
wordInterp frames resides in the wordInfo frame’s words slot.
Each wordInterp frame contains the following information:
■ a string that is one interpretation of the original input strokes.
■ a score indicating the recognizer’s confidence in the accuracy of the interpretation.
■ the dictionary identifier of the recognized word (for internal use only).
■ the position occupied by this word in the original list of interpretations returned
by the recognizer.
For more information, see the descriptions of the protoCorrectInfo,
protoWordInterp, and protoWordInfo prototypes in Newton Programmer’s
Reference.
You can provide an optional ViewCorrectionPopupScript method that
modifies or replaces the picker that displays correction information when a word is
double-tapped. For a description of this method, see “Application-Defined
Recognition Methods” (page 8-66) in Newton Programmer’s Reference.
Using Custom Dictionaries 10
In addition to the system-supplied dictionaries, your application can use custom
dictionaries to facilitate the recognition of specialized vocabulary such as medical
or legal terms. It’s relatively easy to create a RAM-based enumerated dictionary at
run time; however, this approach is not recommended for dictionaries containing
more than a few words.
Note that you cannot cause the built-in applications (Names, Dates and so on) to
use custom dictionaries. The only way to enable these applications to recognize
specialized terminology is to add words to the user dictionary. However, you are
strongly discouraged from doing so, because each entry added to the user dictionary
reduces the amount of system RAM available to the user. For more information,
see “System Dictionaries” beginning on page 9-11.
Creating a Custom Enumerated Dictionary 10
To create a custom enumerated dictionary, you must populate a blank RAM-based
dictionary with your dictionary items. Dictionary items can come from a number of
places: they might be elements of your own array of strings stored in the application’s
NTK project data; they might be represented as binary resource data in your

[p. 10-25]
application’s NTK project; they might be supplied by the user in an input line
view; they might even arrive as serial data. Because dictionary items can originate
from a number of sources, the example here presumes that you know how to store
your word strings and pass them, one at a time, to the AddWordToDictionary
function. This function adds its argument to the specified custom dictionary.
The AddWordToDictionary function does not place any restrictions on the
strings to be entered in the dictionary; however, your intended use of the dictionary
entry may influence its content. For nonrecognition purposes, such as validating
input to a field, any string is a valid dictionary entry. For use in stroke recognition,
strings in enumerated dictionaries must not include spaces. The printed recognizer
accepts the full set of ASCII characters; the cursive recognizer does not. Digits
or non-alphabetic characters in dictionary entries used by the cursive recognizer
must appear in the input string in order to be recognized. Do not use the
AddWordToDictionary function to add items to the review dictionary; use the
appropriate reviewDict methods instead.
You can take the following steps to create a RAM-based enumerated dictionary at
run time:
1. Use the global function NewDictionary to create a new empty dictionary.
2. Use the global function AddWordToDictionary to add dictionary items to
the new dictionary.
3. Use the global function GetDictionaryData to create a binary
representation of the completed dictionary, which can then be stored in a soup.
Another way to do this is to create a new dictionary and restore its data from a soup.
The next several sections describe the numbered steps in greater detail. Following
this discussion, the section “Restoring Dictionary Data From a Soup” (page 10-28),
describes how to restore an existing dictionary from soup data.
Creating the Blank Dictionary 10
You can create a blank RAM-based dictionary anywhere in your application that
makes sense; a common approach is to take care of this in the
ViewSetupFormScript method of the application’s base view. You must also
create a slot in which to store the RAM-based dictionary. The following code
fragment creates a dictionary in the mySpecialDictionary slot.
ViewSetupFormScript := func()
begin
mySpecialDictionary := NewDictionary('custom);
end
This code example uses the NewDictionary function to create a blank dictionary
in the mySpecialDictionary slot. The NewDictionary function accepts the

[p. 10-26]
symbol 'custom as its argument, which specifies that the new dictionary is for
this application’s use only.
Note
Although the token returned by the NewDictionary function
currently evaluates to an integer in the NTK Inspector, the type of
value returned by this function may change on future Newton
devices. Do not rely on the NewDictionary function returning
an integer. ◆
Adding Words to RAM-Based Dictionaries 10
Once you have created a blank dictionary, you need to populate it with your
dictionary items. You can use the AddWordToDictionary function to add a
specified string to a specified RAM-based dictionary.
The first argument to this function is the identifier of the dictionary to which the
string is to be added; this identifier is returned by the NewDictionary function. The
previous code example stored this identifier in the mySpecialDictionary slot.
The second argument to this function is the string to be added to the dictionary. If
this argument is not a string, the AddWordToDictionary function throws an
exception. If the word is added successfully, this function returns true. If the
specified word cannot be added, this function returns nil.
The AddWordToDictionary function may return nil when the word to be
added is already present in the specified dictionary, or it may return nil because of
resource limitations. It is possible to run out of system memory for dictionaries,
with potentially serious consequences. Do not rely on a specific number of
dictionary entries as the maximum amount that may be added safely. It is strongly
recommended that you use custom dictionaries sparingly and keep them as small as
possible, taking into account the possibility that other applications may require
system memory for their own dictionaries or for other uses.
To populate the dictionary, you need to call the AddWordToDictionary
function once for each item to be added. There are many ways to call a function
iteratively; the best approach for your needs is an application-specific detail that
cannot be anticipated here. The following code example shows one way to populate
a blank dictionary.
myAdder:= func()
begin
local element;
// items slot contains an array of dictionary strings
foreach element in items do
AddWordToDictionary(mySpecialDictionary, element);
end

[p. 10-27]
This approach works well for small dictionaries; for most large dictionaries,
however, it is far more efficient to populate the dictionary from saved soup data.
You should store custom dictionary data in a soup so that it is safely stored and
persistent across soft resets.
IMPORTANT
Do not use the AddWordToDictionary global function to add
words to the review dictionary; instead, use the appropriate review
dictionary methods. ▲
Removing Words From RAM-Based Dictionaries 10
You can use the DeleteWordFromDictionary function to remove a specified
word from a specified RAM-based dictionary. Note that this function does not
make permanent changes to soups. After calling this function you must write your
changes to the appropriate soup.
IMPORTANT
Do not use the DeleteWordFromDictionary function to
remove words from the review dictionary; instead, use the
appropriate review dictionary methods. ▲
Saving Dictionary Data to a Soup 10
Once you have added all of your dictionary entries, your RAM-based custom
dictionary is ready for use. However, it would be inefficient to build it from scratch
each time you need it, especially if it is large. Instead, you can store a binary
representation of the dictionary data in a soup and use this soup data to restore the
custom dictionary.
The NewDictionary function returns an identifier used to reference the
dictionary; in the previous example, this identifier was stored in the
mySpecialDictionary slot defined in the base view of the application. You can
pass this identifier as the GetDictionaryData function’s argument. This
function returns a binary representation of the dictionary data (the words or items).
You can then place this binary object in a slot in a frame and add the frame to a
soup. The following code fragment assumes that the soup kSoupName is a valid
soup created according to the Newton DTS soup-creation guidelines.
// get a soup in which to save the data
mySoup := GetUnionSoupAlways (kSoupName);
// create binary representation of dictionary data
local dict := GetRoot().appSym.mySpecialDictionary;
local theObj:= GetDictionaryData(dict);

[p. 10-28]
// store the dictionary data
dictData := {data:theObj};
mySoup:AddXmit(dictData, nil);
Restoring Dictionary Data From a Soup 10
To use the dictionary, your application needs to retrieve the dictionary data object
from the soup and use the global function SetDictionaryData to install the
data in an empty dictionary. This is typically done in the application part’s
InstallScript function or in the ViewSetupFormScript method of the
view that uses the custom dictionary, as shown in the following code example:
// make new blank dictionary
mySpecialDictionary := NewDictionary('custom);
// get the dictionary data from the soup
// structure of query depends on how you store data
dataCursor:= dictDataSoup:Query(querySpec);
// how you get entry depends on how you store data
myBinaryData := dataCursor:entry();
// put data in dictionary
SetDictionaryData(mySpecialDictionary, myBinaryData);
Note that RAM-based dictionaries are lost when the system resets. However, the
system calls your application part's InstallScript function after a reset. This
function can determine whether the dictionary exists and recreate it if necessary.
Because this function is also called when a card with your application on it is
inserted, as well as when the application is installed initially, it provides an ideal
place from which to install your custom dictionary.
Using Your RAM-Based Custom Dictionary 10
Take the following steps to make your RAM-based dictionary available to each
view that is to use it for recognition:
1. Set the view’s vCustomDictionaries flag.
2. Create a dictionaries slot. You can create this slot in the view itself or in its
recConfig frame.
3. Place your dictionary’s identifier in the dictionaries slot.
To enable the use of custom dictionaries, you must set the vCustomDictionaries
flag for the view that is to use the custom dictionary. This flag indicates that the
view has access to a slot named dictionaries that specifies dictionaries to be
used for recognition. The dictionaries specified in this slot are used in conjunction
with any other dictionaries that may be specified for this view’s use.

[p. 10-29]
In addition to setting the view’s vCustomDictionaries flag, you need to create
a dictionaries slot in either the view or its recConfig frame. The
dictionaries slot stores a single dictionary identifier or an array of dictionary
identifiers. You need to install the custom dictionary in this slot using code similar
to the following example.
// vCustomDictionaries flag already set
dictionaries := mySpecialDictionary;
To use system-supplied dictionaries in addition to your custom dictionary, you can
enable additional view flags in the Entry Flags editor in NTK or set these
additional flags procedurally. If you prefer to set view flags procedurally, you must
use the Bor function to bitwise OR the vCustomDictionaries flag with any
bits already set in the viewFlags slot. In either case, your custom dictionary must
still be specified in the dictionaries slot.
Note that some view flags enable combinations of system dictionaries. If you want
to specify explicitly which system dictionaries the view can use, set no dictionaryenabling flags other than the vCustomDictionaries flag and use systemsupplied dictionary ID constants to add specific dictionaries to the dictionaries
slot. For descriptions of the system-supplied dictionary ID constants, see
“System-Supplied Dictionaries” (page 8-16) in Newton Programmer’s Reference.
The following code fragment shows how you can specify dictionaries explicitly
by including the appropriate constants as elements of the array in the
dictionaries slot.
dictionaries :=[mySpecialDictionary, kUserDictionary,
 kCommonDictionary]
Regardless of the order of elements in the dictionaries array, the system
always searches the user dictionary first. The system then searches all of the
specified dictionaries in the order that they appear in the dictionaries array. In
general, the order in which this array’s items appear is not critical, except in the
case of conflicting capitalization information for representations of the same word
in multiple dictionaries. When multiple dictionary entries match the input, the
system uses the first dictionary entry that was matched.
Note that the printed recognizer can always return words not present in
dictionaries. Only the cursive recognizer may be restricted to returning only words
present in dictionaries (and then only when letter-by-letter recognition is not
enabled). To test your dictionary settings, use the cursive recognizer while its
letter-by-letter option is disabled.

[p. 10-30]
Removing Your RAM-Based Custom Dictionary 10
It is recommended that you remove your custom dictionary when it is no longer
needed, such as when your application is removed. The DisposeDictionary
function removes a specified RAM-based dictionary.
The DisposeDictionary function accepts one argument, the dictionary identifier
returned by NewDictionary. If this identifier was stored in a slot named
mySpecialDictionary, a line of code similar to the following example would
be used to remove the custom dictionary.
DisposeDictionary(mySpecialDictionary);
Using System Dictionaries Individually 10
The system provides several constants that you can use to refer to system
dictionaries conveniently; see “System-Supplied Dictionaries” (page 8-16) in
Newton Programmer’s Reference. You can set the vCustomDictionaries flag
and place one or more of these constants in your view’s dictionaries slot to
specify explicitly the vocabulary it can recognize, such as first names only or
names of days and months only. Note that a single constant may represent multiple
dictionaries; for example, when the kCommonDictionary constant is specified,
the system may actually add several dictionaries to the set that the view uses for
recognition. The rest of this section describes the use of individual system dictionaries.
The vNumbersAllowed flag enables both the numeric lexical dictionary and the
monetary lexical dictionary. To create a view that recognizes numeric values but
not monetary values, set the vCustomDictionaries flag and place the
kNumbersOnlyDictionary constant in the view’s dictionaries slot.
Note that both the vCustomDictionaries and vCharsAllowed flags enable
text recognition. The difference between these flags is in the set of dictionaries they
enable. The vCustomDictionaries flag enables only those dictionaries specified
by the dictionaries slot of the view performing recognition. The
vCharsAllowed flag, on the other hand, enables several system-supplied
dictionaries. To avoid unexpected results when working with custom dictionaries,
be aware that setting other flags may enable additional dictionaries. Remember,
also, that the printed recognizer can always return words not appearing in dictionaries.
Working With the Review Dictionary 10
The review dictionary object provides methods for manipulating the contents of the
user dictionary (personal word list), and the expand dictionary. Although the
auto-add dictionary is also part of the review dictionary, the auto-add dictionary
has its own interface.

[p. 10-31]
Do not use the global functions AddWordToDictionary and
RemoveWordFromDictionary to make changes to the review dictionary;
instead, use the appropriate review dictionary methods.
The dictionaries themselves are stored as entries in the system soup. This section
describes how to manipulate these dictionaries programmatically. All of the
functions and methods named in this section are described completely in “User
Dictionary Functions and Methods” beginning on page 10-54.
Retrieving the Review Dictionary 10
To manipulate the contents of the user dictionary or expand dictionary, you send
messages to the reviewDict object, which resides in the root view.
To obtain a reference to the reviewDict object, you can use code similar to the
following example.
local reviewDict := GetRoot().reviewDict;
Note
Future versions of the system are not guaranteed to have the
ReviewDict slot. You must verify that the returned value is
non-nil before using it. ◆
You usually do not need to load the review dictionary into RAM yourself—the
system does so automatically when it is reset and most flags that enable text
recognition include the user dictionary automatically in the set of dictionaries they
enable. You usually do not need to load the auto-add or expand dictionaries explicitly,
either—the user dictionary consults these additional dictionaries automatically.
However, the LoadUserDictionary, LoadExpandDictionary, and
LoadAutoAddDictionary functions are provided for your convenience.
For general information about the user dictionary, expand dictionary and auto-add
dictionary, see “System Dictionaries” beginning on page 9-11.
Displaying Review Dictionary Browsers 10
You can send the Open message to the reviewDict object to display the Personal
Word List slip. If words have been added to the auto-add dictionary, this function
displays the Recently Written Words slip automatically as well.
To display the Recently Written Words slip alone, send the Open message to
the autoAdd object residing in the system’s root view, as shown in the
following example.
local auto := GetRoot().autoAdd:Open();
if auto then auto:Open();

[p. 10-32]
Note
Future versions of the system are not guaranteed to have the
autoAdd slot. You must verify that the returned value is non-nil
before using it. ◆
Adding Words to the User Dictionary 10
The following code fragment uses the AddWord method of the reviewDict
object to add words to the user dictionary. After adding one or more words, you
must call the SaveUserDictionary function to make your changes to the user
dictionary’s system soup entry persistent.
local reviewDict := GetRoot().reviewDict;
if reviewDict then
begin
reviewDict:AddWord("myWord");
reviewDict:AddWord("myOtherWord");
SaveUserDictionary();
end;
The AddWord method returns true if the word was added successfully and
returns nil if the word was not added; however, this function may also return nil
due to resource limitations.
It is possible to run out of system memory for dictionaries, with potentially serious
consequences. Do not rely on a specific number as the maximum amount of
dictionary entries that may be added safely.
If the Personal Word List slip is open when you add words to the user dictionary,
its display is updated automatically. An undo action is posted for this update.
IMPORTANT
Do not use the AddWordToDictionary global function to add
words to the review dictionary. ▲
Removing Words From the User Dictionary 10
The following code fragment uses the RemoveWord method of the reviewDict
object to remove a word from the user dictionary. After deleting the word, you
must call the SaveUserDictionary function to write the changes to the user
dictionary’s system soup entry.
local reviewDict := GetRoot().ReviewDict;
if reviewDict then
begin
reviewDict:RemoveWord("myWord");
reviewDict:RemoveWord("myOtherWord");
SaveUserDictionary();
end;

[p. 10-33]
The RemoveWord method returns true if the word was removed successfully and
returns nil if the word was not removed. This method returns nil and does not
remove the specified word if there are differences in case between the word in the
dictionary and the word passed as the argument to the RemoveWord method. This
method also returns nil when the word to be removed is not present in the
review dictionary.
IMPORTANT
Do not use the RemoveWordFromDictionary global function
to make changes to the review dictionary; instead, use the
appropriate review dictionary methods. ▲
Adding Words to the Expand Dictionary 10
The expand dictionary (the dictionary that defines word expansions) is kept in RAM,
and its size is limited to 256 words. To manipulate the expand dictionary, you send
messages to the reviewDict object residing in the root view. The system provides
methods for adding words and their associated expansions to this dictionary;
retrieving the expansions associated with words; removing words and expansions
from this dictionary; and saving expansion dictionary changes to the system soup.
To add a word and its expansion to the expand dictionary, you must send the
AddExpandWord message to the reviewDict object. Words added to the
expand dictionary must first be recognized and present in the user dictionary. If
necessary, you can use the AddWord method of the reviewDict object to add
the word to the user dictionary before adding it to the expand dictionary. After
adding one or more words to the expand dictionary, you must call the
SaveExpandDictionary function to write your changes to the system soup, as
the following code fragment illustrates.
local reviewDict := GetRoot().ReviewDict;
// word must be present in user dict before adding to expand dict
if reviewDict then
begin
if not LookupWordInDictionary(reviewDict, “BTW”) then
begin
reviewDict:AddWord(“BTW”);
SaveUserDictionary();
end;
reviewDict:AddExpandWord(“BTW”, “by the way”);
// write changes to system soup
SaveExpandDictionary();
end;

[p. 10-34]
Removing Words From the Expand Dictionary 10
Normally, words are added to both the expand dictionary and the user dictionary
simultaneously. As a result, words removed from the expand dictionary generally
must also be removed from the user dictionary. The following code fragment uses
the RemoveWord method to remove a word from both the expand and the user
dictionaries. After deleting the word, you must call the SaveUserDictionary
function to write the changes to the system soup.
local reviewDict := GetRoot().ReviewDict;
if reviewDict then
begin
// remove word & expansion from dictionaries
reviewDict:RemoveWord("BTW");
SaveUserDictionary();
end;
Retrieving Word Expansions 10
The following code fragment uses the GetExpandedWord method of the
reviewDict object to retrieve the expansion associated with a specified word.
This method returns nil if the specified word is not found in the expand dictionary.
local reviewDict := GetRoot().ReviewDict;
if reviewDict then
local theExpansion := reviewDict:GetExpandedWord("BTW");
Retrieving the Auto-Add Dictionary 10
The auto-add dictionary (the list of new words to add to the user dictionary
automatically) resides in RAM and its size is limited to 100 words. The system
adds new words to this dictionary automatically when the cursive recognizer is
enabled and the Add New Words to Personal Word List checkbox in the Text
Editing Settings preferences slip is selected.
The Recently Added Words slip provides the NewtonScript interface to the
auto-add dictionary. You can use code similar to the following example to obtain a
reference to the RecentlyAdded Words slip.
local autoAddDict := GetRoot().AutoAdd;
Note
Future versions of the system are not guaranteed to have this
slot. You must verify that the returned value is non-nil before
using it. ◆

[p. 10-35]
Usually, you do not need to load the auto-add dictionary into RAM yourself—the
system does so automatically whenever the Personal Word List slip is opened or
the system is reset. However, the system provides the LoadAutoAddDictionary
function for your convenience.
Disabling the Auto-Add Mechanism 10
When the cursive recognizer is enabled, words not appearing in any of the
currently enabled dictionaries are added to the auto-add and user dictionaries
automatically as they are recognized or corrected. The value of the doAutoAdd
slot in the system’s user configuration data controls this default behavior.
However, not all input to a view is appropriate to add to dictionaries; for example,
consider a spreadsheet that allows the user to select cells by entering row and
column numbers—you wouldn’t want to add these strings to the dictionaries as
they are recognized. To disable the automatic addition of new words to the user and
auto-add dictionaries, you can use either of the following techniques:
■ Set the _noautoadd slot in the view or its recConfig frame to a
non-nil value.
■ Set the _noautoadd slot in the word’s wordInfo frame to a non-nil
value. You can get a word’s wordInfo frame by calling the
GetCorrectionWordInfo function from within the view’s
ViewWordScript method.
Alternatively, you can set the value of the doAutoAdd slot in the system’s user
configuration data to nil and call the ReadCursiveOptions function; however,
it is not recommended that you change user configuration settings without first
obtaining confirmation from the user.
Adding Words to the Auto-Add Dictionary 10
The AddAutoAdd function adds a specified word to both the user and auto-add
dictionaries. This function returns the value true after adding the word
successfully. The word is not added if its unpunctuated form is present in the
standard set of dictionaries enabled by the vCharsAllowed flag.
If the auto-add dictionary already contains its maximum of 100 words, this
function does not add the new word but displays the notify icon instead. When the
user taps the notify icon, it posts a notify action that displays the Recently Written
Words slip. The user can then edit the Recently Written Words slip before
attempting to add more words; if the user responds immediately, no new words are
lost. For more information on the notify icon and notify actions, see Chapter 17,
“Additional System Services.”

[p. 10-36]
Removing Words From the Auto-Add Dictionary 10
The RemoveAutoAdd function deletes a specified word from both the user and
auto-add dictionaries. This function returns true if the word was removed and
returns nil if the word was not removed. This method does not remove the word if
it is not present in the auto-add dictionary or if there are case inconsistencies
between the argument to this function and the word actually found in the dictionary.
Using protoCharEdit Views 10
The protoCharEdit proto provides a comb-style view that facilitates the
correction of individual characters in misrecognized words. The view provided by
this proto uses an rcGridInfo frame internally to provide a horizontal row of
single-character input areas. The system-supplied corrector available from the
picker displayed when the user taps a recognized word makes use of this view.
Figure 10-7 illustrates a typical protoCharEdit view.
Figure 10-7 Example of a protoCharEdit view
This section describes how to position a protoCharEdit view, how to manipulate
the text string it displays, and how to restrict its input to a specified set of characters.
Positioning protoCharEdit Views 10
There are two ways to position a protoCharEdit view within its parent view.
You can set the values of its top and left slots to values that position it at the top
left corner of the view, or you can provide a similar value for its viewBounds slot.
If you specify the values of the top and left slots, then the
ViewSetupFormScript method of the protoCharEdit view supplies an
appropriate value for the viewBounds slot based on the values of the
cellHeight, cellWidth, and maxChars slots. On the other hand, if you
provide the values of the viewBounds and cellWidth slots, then this view
supplies appropriate values for the maxChars and cellHeight slots for you.
This proto provides useful default values for the cellWidth and cellHeight
slots; it is recommended that you do not change these values.
The technique you use depends on how you want to set the slots that this proto
provides. For detailed information, see “protoCharEdit” (page 8-41) in Newton
Programmer’s Reference.

[p. 10-37]
Manipulating Text in protoCharEdit Views 10
The default view provided by the protoCharEdit proto is an unformatted comb
view (see page 10-4). You can provide an optional template that customizes this
view’s appearance and behavior. The template itself is a frame residing in the view’s
template slot. This frame may provide the following slots and methods:
■ The template’s filter slot defines a set of permissible input values. For
example, a view for correcting phone numbers might restrict the set of
permissible characters to numerals.
■ The template’s format slot can specify the length of the comb view and the
editing characteristics of its entry fields. For example, the phone number
correction view might use a format template to restrict input to a fixed number
of characters and make certain entry fields non-editable. When the comb view
erases invalid characters it displays the animated cloud and plays the ROM_poof
sound that normally accompanies the scrub gesture.
■ The template’s text slot supplies a string to be displayed initially when the
comb view opens. The comb view retrieves this value when its
ViewSetupFormScript is executed.
■ You can also supply optional SetupString and CleanupString functions
that manipulate the string in the text slot.
For complete descriptions of these slots, see “Template Used by ProtoCharEdit
Views”(page 8-45) and “Application-Defined protoCharEdit Template Methods”
(page 8-52) in Newton Programmer’s Reference.
The system also provides several global functions that are useful for manipulating
protoCharEdit views and the strings they display.
To change the comb view’s text string or template dynamically, call the
UseTextAndTemplate function after setting appropriate values for the
text or template slots. Alternatively, you can use the SetNewWord or
SetNewTemplate and UseNewWord or UseNewTemplate functions to perform
the same operations; in fact, calling these functions yourself is faster than calling
the UseTextAndTemplate function.
To get the current value of the text in the comb view, you can send the
CurrentWord message to the view. You must not use the value of the text slot
directly, because unformatted comb views may add extra spaces to the string in this
slot. To get a special version of the text that is formatted for display in a view other
than the comb view, use the GetWordForDisplay function. If you are using a
template, this function may return the string in a more standardized format,
because it calls the template’s optional CleanupString function before returning
the string.

[p. 10-38]
You may also need to know the boundaries of the word in the text slot when
working with certain protoCharEdit methods and functions. The
protoCharEdit view’s wordLeft and wordRight slots provide indexes into
the text string that you can use to determine the boundaries of a substring suitable
for external display or for use as an argument to these routines. The wordLeft
slot contains the index of the first externally-displayed character in the text slot.
The wordRight slot contains the index of the position immediately following the
last externally-displayed character in the text slot. For example, when the text
slot holds the "one "string, 1 is the value of the wordLeft slot and 4 is the value
of the wordRight slot. The dispLeft slot contains the index of the first
character in the text slot that is displayed—this character occupies the leftmost
position in the comb view. The dispLeft slot normally has the value 0, but after
scrolling it may have values greater than 0. The dispIndent slot is the offset
from the leftmost edge of the view to the leftmost edge of the first character displayed.
For more information, see “protoCharEdit Functions and Methods” (page 8-47) in
Newton Programmer’s Reference.
Restricting Characters Returned by protoCharEdit Views 10
This section provides code examples illustrating the use of templates to restrict the
set of characters that may appear in a comb view. Note that templates post-process
the characters returned by the recognition system before the view displays them,
rather than limiting the set of characters that the view can recognize.
The templates defined by the following code fragments are intended to serve as
examples only. The system provides templates that handle formatting conventions
for dates, times, phone numbers, and numeric values properly according to the
user’s locale. For complete descriptions of these templates, see “System-Supplied
protoCharEdit Templates” (page 8-46) in Newton Programmer’s Reference.
The following code example defines a template for a date field:
digits := "0123456789";// filters[0]
digits1 := "01"; // filters[1]
digits3 := "0123"; // filters[2]
dateTemplate := {
string:" / / ",// slashes locked by "_" in format
format:"10_20_00",// indexes into filters array
filters:[digits, digits1, digits3],
};
This example template is used in a protoCharEdit view that specifies a value of
8 or more for its maxChars slot; hence, the eight-character strings in the format
and string slots.

[p. 10-39]
The cells in this example template use filters defined by the format and filters
slots to restrict input to valid values.
The format slot specifies the valid input for each position in the comb view. Each
character in the format string is an index into the filters array. In this example,
the first position in the comb view is filtered by the element 1 of the filters
array, which is the digits1 template; the second position is filtered by element 0
of the filters array, which is the digits template.
You can write-protect any position in the comb view by placing an underscore (_)
in the appropriate position in the format string. In this example, the string positions
that display slashes between the digits of the date field do not allow input. These
are indicated by the underscores at corresponding positions in the format string.
The text slot is not used by protoCharEdit views, but may be used as a
default value by optional SetupString and CleanupString methods that your
template supplies.
Note that the template itself does not restrict any values unnecessarily. For example,
it is not wise to restrict date values according to the value of the month, because the
user might enter the date before the month or the month value might not be
recognized correctly. Instead, you can define a CleanupString function that
examines the input string and indicates an error condition or modifies the string.
The following code fragment provides examples of typical SetupString and
CleanupString functions.
myTemplate := {
format:"0000001",
string:" 0",
filters: [kMyDigitsOrSpace, kMyDigits],
SetupString: func(str) begin
// pad string to 5 digits
if StrLen(str) < 7 then
StrMunger(str,0,0,string,0,7-StrLen(str));
str;
end,
CleanupString: func(str) begin
// replace spaces with zeros
StrReplace(str, " ", "0", nil);
// trim leading zeros
str := NumberStr(StringToNumber(str));
str;
end,
};

[p. 10-40]
Customized Processing of Input Strokes 10
Setting the vStrokesAllowed flag provides the view with a means of intercepting
raw input data for application-specific processing. If this flag is set, strokes are
passed one at a time as the argument to the view’s ViewStrokeScript method.
Your ViewStrokeScript method can then process the strokes in any manner
that is appropriate. The view’s ViewStrokeScript method is invoked when the
user lifts the pen from the screen at the end of each input stroke.
Both the vGesturesAllowed and vStrokesAllowed flags invoke methods
that can be used to provide application-specific handling of gestures. However, the
vGesturesAllowed flag supplies system-defined behavior for the gestures tap,
double-tap, highlight, and scrub in clEditView and clParagraphView views,
while the vStrokesAllowed flag does not provide any behavior that you don’t
implement yourself, regardless of the kind of view performing recognition.
For example, clEditView and clParagraphView views handle systemdefined gestures automatically. Thus, scrubbing in a clParagraphView view that
sets the vGesturesAllowed flag does not invoke the ViewGestureScript
method because the view handles this gesture automatically. On the other hand, a
clView view would need to supply a ViewGestureScript method to process
the scrub gesture because this kind of view does not provide any gesture-handling
behavior of its own. Finally, remember that any view setting the vStrokesAllowed
flag must also supply a ViewStrokeScript method.
Setting these flags causes the recognition system to send messages such as
ViewClickScript or ViewStrokeScript, passing a unit (an object that
describes the interaction of the pen with the tablet) as the argument to the
corresponding methods. Units are only valid when accessed from within the
methods invoked during the recognition process—you cannot save them for later
use. However, you can distribute the processing of unit data as appropriate; for
example, you might call the GetPointsArray function from within your
ViewClickScript method and use the result later in your ViewIdleScript
method.
IMPORTANT
Do not save units for later use—they are valid only during the
recognition process. After the user interaction is complete and the
various scripts utilizing a particular unit have returned, the
memory allocated for that unit is freed explicitly. Subsequent use
of the unit may produce bus errors or loss of significant data. ▲

[p. 10-41]
Customized Processing of Double Taps 10
To process double taps reliably, your view’s ViewGestureScript method can
test for the presence of the aeDoubleTap gesture. The gesture recognizer
measures time between pen events reliably even when the main NewtonScript
thread is busy.
The recognition system considers a second tap to be part of a double tap when it
occurs within a specified amount of time and distance relative to the first tap.
The second tap must be within 6 pixels of the first to be considered part of a double
tap. Any stroke longer than 6 pixels is not recognized as a tap (or as the second
tap). Measurement of the distance between taps is based on the midpoint of the
start and end points of the stroke.
The amount of time that determines whether a second tap is considered part of a
double tap is specified by the value of the timeoutCursiveOption slot in the
system’s user configuration data. This value ranges between 15 and 60 ticks, with a
default value of 45 ticks. The user sets the value of this slot by moving the
“Transform my handwriting” slider in the Fine Tuning slip. The Fine Tuning slip is
available from the picker displayed by the Options button in the Handwriting
Recognition preferences slip.
Your ViewGestureScript method is called only if the view does not handle the
gesture automatically. Your ViewGestureScript method should return the
value true to avoid passing the gesture unit to other ViewGestureScript
methods, such as those supplied by views in the _parent chain. If you do want to
pass the gesture unit to other views, your method should return the value nil.
Changing User Preferences for Recognition 10
When you must make system-wide changes in recognition behavior, you can set
the values of slots in the system’s user configuration data to do so. However, in
most cases it is more appropriate to change the behavior of individual views, rather
than system-wide settings. For information on using recConfig frames to specify
the recognition behavior of individual views, see “Using recConfig Frames”
beginning on page 10-8.
Take the following steps to change recognition settings used by all views:
1. Call the SetUserConfig function to set the values of one or more slots in the
system’s user configuration data. For a complete listing of the recognitionrelated slots, see “System-Wide Settings” (page 8-2) in Newton Programmer’s
Reference.
2. Call the ReadCursiveOptions function to cause the system to use the
new settings.

[p. 10-42]
Note
Normally, slot values in the system’s user configuration
data are set by the user from various preference slips.
It is strongly recommended that you do not change any
user preferences without first obtaining confirmation from
the user. ◆
Modifying or Replacing the Correction Picker 10
Views that recognize text can provide an optional ViewCorrectionPopupScript
method that modifies or replaces the picker displayed when a recognized word is
double-tapped. For more information, see “ViewCorrectionPopupScript” (page 8-75)
in Newton Programmer’s Reference.
Using Stroke Bundles 10
The system provides functions that allow you to retrieve or manipulate stroke data,
such as the tablet points from each stroke. You can access these points in one of
two resolutions: screen resolution or tablet resolution. In screen resolution, each
coordinate value is rounded to the nearest screen pixel. In tablet resolution, each
coordinate has an additional three bits of data.
To access the ink in a view, use one of the functions documented in “Text and Ink
Input and Display Reference” (page 7-1) in Newton Programmer’s Reference.
Functions that allow you to manipulate ink include the ParaContainsInk,
PolyContainsInk, and GetInkAt functions.
To perform deferred recognition on the strokes in a stroke bundle, pass the stroke
bundle to one of the Recognize, RecognizePara or RecognizePoly
functions. For more information, see “Deferred Recognition” on page 10-5.
The system software provides a number of functions for working with stroke
bundles. These functions allow you to extract information from a stroke bundle and
convert the information in stroke bundles into other forms. The stroke bundle
functions are documented in “Stroke Bundle Functions and Methods” (page 8-83)
in Newton Programmer’s Reference.
Stroke Bundles Example 10
This section shows an example of working with stroke bundles before they are
passed to the view performing recognition. One way to do this, as shown in the
following code fragment, is to implement the ViewInkWordScript method
of an input view. The ViewInkWordScript method is described in
“ViewInkWordScript” (page 7-56) in Newton Programmer’s Reference.

[p. 10-43]
GetKeyView().viewInkWordScript := func(strokeBundle) begin
// convert the stroke bundle into an ink word
local inkPoly := CompressStrokes(strokeBundle);
local inkWord := inkPoly.ink;
local textSlot := "\uF701";
local stylesSlot := [1, inkWord];
local root := GetRoot();
// create a rich string with the ink word in it
local appendString := MakeRichString(textSlot,
stylesSlot);
// append the rich string to myRichString
if root.myRichString then
root.myRichString := root.myRichString && appendString;
else
root.myRichString := appendString;
// return nil so default handling still happens
nil;
end;
This implementation converts the stroke bundle into an ink word, creates a rich
string that includes the ink word, and appends that rich string to a rich string that is
stored in the root (myRichString). The method then returns nil, which allows
the built-in handling of the stroke bundle to occur.

[p. 10-44]
Summary of Advanced Topics in Recognition 10
See also “Summary” beginning on page 9-31 in Chapter 9, “Recognition.”
Constants 10
See also Chapter 9, “Recognition,” which includes the following summaries: “Text
Recognition View Flags” on page 9-31; “Non-Text Recognition View Flags” on
page 9-32; and “View Flags Enabling Lexical Dictionaries” on page 9-33.
kStandardCharSetInfo // cursive recognizer
kUCBlockCharSetInfo // printed recognizer
ROM_canonicalBaseInfo // System-supplied rcBaseInfo frame
ROM_canonicalCharGrid // System-supplied rcGridInfo frame
Enumerated Dictionaries 10
1 Locale-specific dictionary
Dictionary ID Constant Value Contents
kUserDictionary 31 Words added by the user.
kCommonDictionary 0 Commonly-used words.
kCountriesDictionary 8 Names of countries.
kDaysMonthsDictionary 34 Names of days and months.
kFirstNamesDictionary 48 First names.
kLocalCitiesDictionary 41 Names of cities.
kLocalPropersDictionary1 2 Proper names.
kLocalStatesDictionary 43 Names of states, provinces, etc.
kSharedPropersDictionary 1 Proper names, company names, state or
province names and abbreviations.

[p. 10-45]
Lexical Dictionaries 10
System-Supplied RecConfig Frames 10
Data Structures 10
See also Chapter 9, “Recognition,” which includes the following summaries:
“Recognition-Related User Configuration Slots” on page 9-33;
RecConfig Frame 10
See protoRecConfig in “Recognition System Prototypes” beginning on
page 10-49.
1 Locale-specific dictionary
Dictionary ID Constant Value Contents
kLocalDateDictionary 110 Date formats.
kLocalNumberDictionary1 113 Currency and numeric formats.
kLocalPhoneDictionary 112 Phone number formats.
kLocalTimeDictionary 111 Time formats.
kMoneyOnlyDictionary1 118 Currency values and formats.
kNumbersOnlyDictionary1 117 Numeric values and formats.
kPostalCodeDictionary 116 Postal code formats.
RecConfig Constant Behavior of recConfig frame
ROM_rcInkOrText Recognize ink text or text.
ROM_rcPrefsConfig Recognize according to user settings.
ROM_rcDefaultConfig None; you supply slot values.
ROM_rcSingleCharacterConfig Recognize single characters.
ROM_rcTryLettersConfig Recognize letter-by-letter.
ROM_rcRerecognizeConfig Deferred recognition.
rcBaseInfo Defines baseline.
rcGridInfo Defines single-letter input view.

[p. 10-46]
System-Supplied RecConfig Frames 10
// recognize ink or text
ROM_rcInkOrText :=
{
// allow user to enable text recog from recToggle
allowTextRecognition: true, // default
// return ink text when text recognizer disabled
doInkWordRecognition: true, // default
…}
// recognize according to user prefs
ROM_rcPrefsConfig :=
{
// allow user to enable text recog from recToggle
allowTextRecognition: true, // default
// allow user to enable shape recog from recToggle
allowShapeRecognition: true, // default
…}
// generic recConfig frame - you supply useful values
ROM_rcDefaultConfig :=
{
// true enables recognition of punctuation marks
punctuationCursiveOption: nil, // default
// list of dictionaries used for recognition
dictionaries: nil, // default
// true enables letter-by-letter option
rcSingleLetters: nil, // default
// Holds an rcBaseInfo frame
rcBaseInfo: nil, // default
// bitfield specifying recognition configuration
inputMask: 0x0000, // default
…}
// use as-is to configure single-character input views
ROM_rcSingleCharacterConfig :=
{
// do not change value of this slot
_proto: ROM_rcDefaultConfig, // default
//interpret all input strokes as a single word
letterSpaceCursiveOption: nil, // default
// enable letter-by-letter option
rcSingleLetters: true, // default

[p. 10-47]
// use custom dictionaries only
inputMask: vCustomDictionaries, // default
// dictionaries to use for recognition
dictionaries: kSymbolsDictionary, // default
// don’t enable symbols dictionary twice
inhibitSymbolsDictionary: true // default
…}
// recognize letter-by-letter instead of w/ dictionaries
ROM_rcTryLettersConfig :=
{
// do not change value of this slot
_proto: ROM_rcDefaultConfig, // default
//interpret all input strokes as a single word
letterSpaceCursiveOption: nil, // default
// recognize non-dictionary words and numbers
inputMask: vLettersAllowed+vNumbersAllowed, // default
…}
// use as-is to implement your own form of deferred recog
ROM_rcRerecognizeConfig :=
{
// use value of doTextRecognition slot
allowTextRecognition: true, // default
// text recognition enabled
doTextRecognition: true, // default
// amount of time to spend analyzing input
speedCursiveOption: 2, // default
// do not segment strokes
letterSpaceCursiveOption: nil, // default
…}
Supporting Frames Used In RecConfig Frames 10
// specifies baseline info to recognizer
rcBaseInfo :=
{
// y-coordinate of the view’s baseline
// in screen coords (global coords).
base: int,
// Positive offset (in pixels) from base
// to the top of a lowercase “x”
smallHeight: int,

[p. 10-48]
// Positive offset (in pixels) from base
// to the top of an uppercase “X”
bigHeight: int,
// Positive offset (in pixels) from base
// to the bottom of a lowercase “g”
descent: int,
…}
// use w/ rcBaseInfo to define grids of input cells
rcGridInfo :=
{// all coordinates are global (screen) coordinates
// coord of left edge of upper-left box in grid
boxLeft: int,
// coord of right edge of upper-left box in grid
boxRight: int,
// distance in pixels from one boxLeft to next boxLeft
xSpace: int,
// coord of topmost edge of upper-left box in grid
boxTop: int,
// coord of bottom edge of upper-left box in grid
boxBottom: int,
// distance in pixels from one boxTop to next boxTop
ySpace: int
}
ProtoCharEdit Template 10
aCharEditTemplate :=
{
format: string, // string array indexes or underscores
filters: [str1, str2, … strN], // valid input values
string: string // initial string to display
// optional method you supply
// sets value of charEditView.text slot
SetupString: func (str) begin … end,
// optional method you supply
// formats charEditView.text string for ext display
CleanupString: func (str)begin … end
}

[p. 10-49]
System-Supplied ProtoCharEdit Templates 10
GetLocale().phoneFilter // phone number template
GetLocale().dateFilter // date template
GetLocale().timeFilter // time template
ROM_numberFilter // general-purpose integer template
Stroke Bundle Frame 10
aStrokeBundle :=
{
//bounding rectangle of ink strokes
bounds: {top, left, right, bottom},
// strokes in the bundle
strokes: [ binaryObj1, binaryObj2, … binaryObjN]
}
Recognition System Prototypes 10
protoRecConfig 10
aRecConfigFrame := {
// enabled recognizers and dicts
inputMask: bitField,
// true enables text recog if doTextRecognition
// is also true
allowTextRecognition: Boolean,
// true enables shape recog if doShapeRecognition
// is also true
allowShapeRecognition:Boolean,
// true enables text recognition unconditionally
doTextRecognition:Boolean,
// true enables shape recognition unconditionally
doShapeRecognition:Boolean,
// true enables ink text unconditionally
doInkWordRecognition:Boolean,
// amount of time to spend recognizing input
speedCursiveOption:int,
// relative amount of time between distinct strokes
timeoutCursiveOption:int,
// true enables letter-by-letter option
letterSpaceCursiveOption:Boolean,

[p. 10-50]
// dictionaries to use when vCustomDictionaries is set
// single values need not reside in an array
dictionaries: [dictId1, dictID2, … dictIdN],
// optional baseline info
rcGridInfo: frame,
// optional single-letter input view info
rcSingleLetters: frame,
// true disables symbols dictionary
inhibitSymbolsDictionary: Boolean,
…}
protoRecToggle 10
aRecToggleView :=
{
// current setting of recToggle view
// this slot may be provided by _parent chain
_recogSettings: systemSuppliedValue,
// order of items in recToggle picker
_recogPopup: [sym1, sym2 … symN],
// optional index into _recogPopup array
defaultItem: int,
…}
protoCharEdit 10
aCharEditView :=
{
// screen coordinates of top edge of comb view
top:int, // Required when viewBounds not provided
// screen coordinates of left edge of comb view
left: int, // Required when viewBounds not provided
// dimensions & placement of comb view
viewBounds: frame, // Required when top & left not provided
// maximum number of cells in comb view; default value is 8
maxChars: int, // Required; sys provides if you provide viewBounds
// true causes comb view to display divider lines between cells
frameCells: Boolean,// Optional; default value is nil
// width of a cell in pixels; must be even number; default is 12
cellWidth: int, // system calculates from your top & left values
// pixels of blank space between cells in comb view
cellGap: int, // system-provided default value is 6
// pixels from top of viewBounds to dotted line at bottom of comb
viewLineSpacing: int, // system-provided default is 30

[p. 10-51]
// height of cells in pixels
cellHeight: int, // system-provided default is 50
// recConfig frame specifying this view’s recog behavior
recConfig: frame, // system provides default
// specifies appearance & behavior of formatted comb view
template: frame, // optional protoCharEdit template
// string displayed when view opens; arg to SetupString method
text: string, // optional
// index of leftmost non-space character in comb view
wordLeft: int, // system-provided value
// index of cell to the right of rightmost non-space character
wordRight: int, // system-provided value
// index into text slot of character occupying leftmost cell
dispLeft: int, // system-provided value; changes after scrolling
// offset in pixels from leftmost edge of comb view
// to leftmost edge of first cell displayed
dispIndent: int,
// return word from comb view w/out leading/trailing spaces
CurrentWord: function,
// return cleaned-up version of word suitable for ext display
GetWordForDisplay: function, // calls CleanupString if provided
// deletes specified text from comb view
DeleteText: function,
// scrolls contents of comb view left or right as specified
Scroll: function,
// makes comb view use current values of text & template slots
UseTextAndTemplate: function,
// Sets the string displayed by the comb view
SetNewWord: function,
// performs internal initialization using current values of
// text and template slot; call after calling SetNewWord
UseNewWord: function,
// Returns true when template’s format slot is non-nil
FixedWord: function,
// Returns number of chars residing in templates format slot
FixedWordLength: function,
// optional app-defined methods
// you supply optional fn to update external display
DisplayExternal: function, // message sent when comb view changes
// you supply optional fn to save your undo info
SaveUndoState: function, // message sent when comb view changes
// you supply optional fn to do app-specific tasks for undo
RestoreUndoState: function, // msg sent to undo comb view changes
…}

[p. 10-52]
protoCharEdit Templates 10
ROM_numberFilter // general-purpose numeric template
GetLocale().timeFilter // time template
GetLocale().dateFilter// date template
GetLocale().phoneFilter // phone numnber template
ProtoCharEdit Functions 10
MapAmbiguousCharacters(str)
UnmapAmbiguousCharacters(str)
ProtoCorrectInfo 10
aCorrectInfoFrame :=
{
info: [frame1, frame2 … frameMax] // wordInfo frames
// maximum number of frames in info array
max: 10, // default value
// system-supplied methods
Offset: function, // move, merge or delete wordInfo
// remove view’s wordInfo from correctInfo
RemoveView: function,
// return wordInfo frame at specified offset
Find: function,
// return wordInfo frame at specified offset,
// creating one if none found
FindNew: function,
// extract wordInfo from unit & add to correctInfo
AddUnit: function,
// add specified wordInfo to correctInfo
AddWord: function,
// delete range of wordInfo frames from correctInfo
Clear: function,
// copy range of wordInfo frames from view
// into a new correctInfo frame
Extract: function,
// copy range of wordInfo frames from source
// correctInfo frame into dest correctInfo frame
Insert: function,
…}

[p. 10-53]
ProtoWordInfo 10
aWordInfoFrame :=
{
// ID of view that owns this data; returned by GetViewID
id: int,
// first char’s offset into clParagraphView view
Start: int,
// last char’s offset into clParagraphView view
Stop: int,
flags: forSystemUseOnly, // do not use this slot
unitID: forSystemUseOnly, // do not use this slot
// array of wordInterp frames; see page 10-53
words: [wordInterp1, wordInterp2, … wordInterpN]
// stroke data from original input
strokes: strokeBundleFrame, // see page 10-49
unitData: forSystemUseOnly, // do not use this slot
// sets list of words held by this wordInfo frame
SetWords: function,
// returns array of strings held by wordInterp frames
GetWords: function,
// Adds first word in this word list to auto-add and user dicts
AutoAdd: function,
// Removes first word in this list from auto-add and user dicts
AutoRemove: function,
}
protoWordInterp 10
aWordInterpFrame :=
{
// one interpretation of input strokes
word: string,
// recognizer’s confidence in this interpretation
score: int, // 0 is good score, 1000 is bad score
// dictionary id of recognized word
label: int, // internal use only
// this word’s rank in orig list of interpretations
index:int, // internal use only
}

[p. 10-54]
Additional Recognition Functions and Methods 10
Dictionary Functions 10
AddWordToDictionary(dictionary, wordString)
DeleteWordFromDictionary(dictID,word)
DisposeDictionary(dictionary)
GetDictionaryData(dictionary)
GetRandomWord(minLength, maxLength)
LookupWordInDictionary(dictID,word)
NewDictionary(dictionaryKind)
SaveUserDictionary()
SetDictionaryData(dictionary, binaryObject)
User Dictionary Functions and Methods 10
AddAutoAdd(word)
RemoveAutoAdd(word)
reviewDict:AddWord(word)
reviewDict:RemoveWord(word)
LoadUserDictionary()
SaveUserDictionary()
reviewDict:AddExpandWord(word, expandedWord)
reviewDict:GetExpandedWord(word)
reviewDict:RemoveExpandedWord(word)
LoadExpandDictionary()
SaveExpandDictionary()
Recognition Functions 10
BuildRecConfig(viewRef)
GetPoint(selector, unit)
GetPointsArray(unit)
GetScoreArray(unit)
GetViewID(viewRef)
GetWordArray(unit)
StrokeBounds(unit)
StrokeDone(unit)
PurgeAreaCache()

[p. 10-55]
Deferred Recognition Functions 10
Recognize(strokes, config, doGroup)
RecognizePara(para, start, end, hilite, config)
RecognizePoly(poly, hilite, config)
Application-Defined Methods 10
view:ViewClickScript(stroke)
view:ViewStrokeScript(stroke)
view:ViewGestureScript(stroke, gesture)
view:ViewWordScript(stroke)
CorrectInfo Functions 10
GetCorrectInfo() // return correctInfo frame
// return view identifier for use w/ correctInfo methods
GetViewID(view)
// extract wordInfo from word unit
GetCorrectionWordInfo(wordUnit) // call in ViewWordScript
Inker Functions 10
InkOff(unit)
InkOffUnHobbled(unit)
SetInkerPenSize(size)
Stroke Bundle Functions and Methods 10
CompressStrokes(strokeBundle)
CountPoints(stroke)
CountStrokes(strokeBundle)
ExpandInk(poly, format)
ExpandUnit(unit)
GetStroke(strokeBundle, index)
GetStrokeBounds(stroke)
GetStrokePoint(stroke, index, point, format)
GetStrokePointsArray(stroke, format)
InkConvert(ink, outputFormat)
MakeStrokeBundle(strokes, format)
MergeInk(poly1, poly2)
PointsArrayToStroke(pointsArray, format)
SplitInkAt(poly, x, slop)
StrokeBundleToInkWord(strokeBundle)

About Data Storage on Newton Devices 11-1
