# Newton Programmer's Guide 2.0, Chapter 9: Recognition

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 9-1]
This chapter and Chapter 10, “Recognition: Advanced Topics,” describe the use of
the Newton recognition system. The recognition system accepts written input from
views and returns text, ink text, graphical objects, or sketch ink to them.
This chapter describes how to use view flags to enable the recognition of text,
shapes and gestures in views. If you are developing an application that must derive
text or graphical data from pen input, you should become familiar with the contents
of this chapter. Before reading this chapter, you should be familiar with NewtonScript
message passing among views and the use of view flags to specify the characteristics
of views, as described in Chapter 3, “Views.”
You need not read Chapter 10, “Recognition: Advanced Topics,” unless you need to
provide unusual input views or specialized recognition behavior. (See that chapter’s
first page for a complete list of its topics.)
About the Recognition System 9
The Newton recognition system enables views to convert handwritten input into
text or graphical shapes, and to take action in response to system-defined gestures
such as taps and scrubs.
Any type of view can accept pen input, and different types of views provide
different amounts of system-supplied behavior. Views based on the system-supplied
clEditView and clParagraphView classes handle most forms of pen input
automatically. Applications need not handle recognition events in these types of
views explicitly unless they need to do something unusual. The clView class, on
the other hand, provides no built-in recognition behavior. Views of this type must
provide all recognition behavior themselves.
The system provides recognizer engines (also called recognizers) that classify
pen input as clicks, strokes, gestures, shapes, or words. Each view can specify
independently which recognizers it uses and how the recognition system is to process
pen input that occurs within its boundaries. For example, you could configure a view
to recognize text and shapes, or you might enable only text recognition in a view
not intended to accept graphical input.

[p. 9-2]
Although no recognizers are associated with clicks and strokes, they do pass
through the recognition system, allowing your view to respond to them by means
of optional ViewClickScript and ViewStrokeScript methods that you
supply as necessary. The ViewClickScript method of a view that accepts pen
input takes application-specific action when the pen contacts or leaves the surface
of the screen within the view’s boundaries. The ViewStrokeScript method
performs application-specific processing of input strokes before they are passed on
to the gesture, shape, or text recognizers.
The gesture recognizer identifies system-defined gestures such as scrubbing items
on the screen, adding spaces to words, selecting items on the screen, and so on.
Views based on the clEditView and clParagraphView classes (edit views
and paragraph views, respectively) respond automatically to standard systemdefined gestures; other kinds of views do not. Your view can provide an optional
ViewGestureScript method to perform application-specific processing of
system-defined gestures. You cannot define new gestures to the system.
Only views based on the clEditView class can recognize shapes. The shape
recognizer uses symmetry found in input strokes to classify them as shapes. The
shape recognizer may make the original shape more symmetrical, straighten its
curves, or close the shape. There is no developer interface to shape recognition.
The system provides two text recognizers—one optimized for a printed handwriting
style and another optimized for a cursive handwriting style. The printed text
recognizer (also called the printed recognizer) requires that the user lift the pen
from the screen between letters. The cursive text recognizer (also called the cursive
recognizer) accepts cursive input (letters connected within a single word), printed
input (disconnected letters within a single word), or any combination of these two
kinds of input.
In views that recognize text, the system enables the printed recognizer by default
unless the cursive recognizer is enabled explicitly. The user can specify the use of a
particular text recognizer from within the Handwriting Recognition preferences
slip. This user preference slip and others that affect recognition behavior are
discussed in “User Preferences for Recognition” beginning on page 9-14.
Only one text recognizer can be active at a time—all views on the screen share the
same text recognizer—but individual views can specify options that customize its
behavior for a particular view. Individual views can also use any combination of
other recognizers in addition to the specified text recognizer. Regardless of which
text recognizer is in use, the recognition system limits the size of individual input
strings to 32 characters—longer words may not be recognized correctly.
Although the Newton platform currently supports only its built-in recognizers,
future versions of the system may permit the use of third-party recognizer engines.
The next section describes how the recognition system classifies input as text,
shapes, or gestures.

[p. 9-3]
Classifying Strokes 9
Recognition is an iterative process that compares raw input strokes with various
system-defined models to identify the best matches for further processing. When
the user writes or draws in an edit view or paragraph view that accepts user input,
the system
■ notifies the view that a pen event occurred within its boundaries.
■ provides user feedback, in the form of electronic ink drawn on the screen as the
pen moves across its surface.
■ attempts to group strokes meaningfully according to temporal and spatial data.
A view that accepts pen input is notified of pen events within its boundaries by
ViewClickScript messages that are sent when the pen contacts the screen
and when it is lifted from the screen. Views based on the clEditView and
clParagraphView classes handle these events automatically; other views may
not, depending on the type of view in which the pen event occurred. Your view can
supply an optional ViewClickScript method to take application-specific action
in response to these events as necessary.
The electronic ink displayed as the pen moves across the screen is called raw ink.
Raw ink is drawn in the same place on the screen as the original input strokes.
Views based on the clParagraphView view class can be configured to replace
the raw ink with another representation of the input strokes called ink text. Ink text
is a version of the original strokes that has been scaled for display and formatted
into paragraphs: spaces between groups of strokes are made uniform and groups of
strokes are wrapped to the margins of the screen. The size to which ink text is
scaled is specified by the user from the Text Editing Settings user preference slip.
This user preference slip and others that affect recognition behavior are discussed
in “User Preferences for Recognition” beginning on page 9-14.
The recognition system encapsulates raw input strokes in an object called a stroke
unit. Stroke units cannot be examined directly from NewtonScript; however, you
can pass them to functions that construct useful objects from them or perform
recognition using the stroke data they contain.
Views configured to image input as ink text display a scaled representation of the
original input strokes without performing any further processing; that is, they
circumvent the remainder of the recognition process described here.
When stroke units are made available to a view that performs recognition, all of
the recognizers enabled for the view compete equally to classify the input. Each
recognizer compares the input to a system-defined model; if there is a match,
the recognizer involved claims the stroke unit as its own.
Once a stroke unit is claimed by one of the recognizers, it is not returned to the
other recognizers for additional classification; however, recognizers may combine

[p. 9-4]
multiple stroke units into meaningful groups. For example, certain letters (such as
an uppercase E) might be composed of multiple strokes. The process of grouping
input strokes is influenced by the user preference settings for handwriting style and
letter styles.
The recognizer that claimed one or more stroke units returns to the view one or
more interpretations of the strokes. The gesture and shape recognizers return
only one interpretation to the view. The text recognizer usually returns multiple
interpretations to the view.
Associated with each interpretation is a value, called the score, which indicates
how well the input matched the system-defined model used by the recognizer that
interpreted it. When multiple recognizers are enabled, the system selects the best
interpretations based on their scores and the application of appropriate heuristics.
For example, the text recognizer might choose between interpreting a stroke as a
zero or as the letter O based on whether you have specified that the view accepts
numeric or alphabetic input.
The recognizer that claimed the strokes places its best interpretations in another
kind of unit that is returned to the view. The text recognizer returns word units, the
shape recognizer returns shape units, and the gesture recognizer returns gesture
units. Each of these units contains data representing one or more strokes. A word
unit represents a single recognized word, a shape unit represents a single
recognized shape, and a gesture unit represents a single recognized gesture, as
shown in Figure 9-1. The next several sections describe how the system handles
each of these units.
Gestures 9
When the recognition system returns a gesture unit to the view, the view performs
the action associated with that gesture automatically. The action taken is dependent
on the kind of view that received the gesture unit.
Edit views and paragraph views respond automatically to system-defined gestures
such as scrubbing items on the screen, adding spaces to words, selecting items on
the screen, and so on. Other kinds of views may do nothing in response to a
particular gesture.
You can provide an optional ViewGestureScript method to take action in
response to any standard gesture. For example, you can use this method to respond
to gestures in views that are not paragraph views or edit views. You can also use
this method to override or augment the standard behavior of a particular view in
response to system-defined gestures. At present, you cannot define custom gestures
to the system.

[p. 9-5]
Figure 9-1 Recognizers create units from input strokes
Shapes 9
When the recognition system returns a shape unit to the view, the shape is displayed
as the clPolygonView child view of a clEditView view. The shape unit contains
a single, cleaned-up version of the original strokes. The shape recognizer may
make the original shape more symmetrical, straighten its curves, or close the shape.
There is no developer interface to shape recognition. To manipulate shapes
returned by the recognition system, you must extract polygon view children from
edit views yourself. You can do so from within an optional
ViewAddChildScript method that you supply. The system invokes this method
for each clPolygonView or clParagraphView child added to an edit view.
Pen on tablet
Stroke units
Shape

unit
Word

unit
Gesture

unit
Text Ink text Ink
Recognizers
ABC

[p. 9-6]
Text 9
When the recognition system returns a word unit to a view based on the
clParagraphView or clEditView classes, the view displays or uses the best
interpretation of the original input strokes. Paragraph views display words directly;
edit views create a clParagraphView child automatically to display text that the
recognition system returns. Additionally, the recognition system constructs a
correction information frame from the word unit and saves learning data as
appropriate. For more information, see “Correction and Learning” (page 9-13)
and “Accessing Correction Information”(page 10-23). Your view can provide an
optional ViewWordScript method to perform application-specific processing of
the word unit.
The set of possible interpretations that the text recognizer returns to a view is
affected by
■ the text recognizer that the view uses to interpret the input strokes
■ options you have specified for the text recognizer in use
■ the dictionaries that are available to the view for recognition use
A dictionary is a system construct against which the user’s input strings are
matched, as a means of ensuring the validity of the text recognizer’s output. The
system supplies dictionaries that define names, places, dates, times, phone numbers,
and commonly used words to the text recognizers. The user can expand the
system’s built-in vocabulary by adding new words to a RAM-based user dictionary
accessed from the Personal Word List slip. In addition, you can provide custom
dictionaries for the recognition system’s use. For example, you might create a
custom dictionary to supply specialized vocabulary, such as medical or legal
terminology. The section “System Dictionaries” beginning on page 9-11 describes
the system-supplied dictionaries in more detail. The use of custom dictionaries for
recognition is described in “Using Custom Dictionaries” beginning on page 10-24.
Although the interpretations returned by the printed recognizer are never limited to
dictionary words, its output is influenced strongly by the set of dictionaries
available for its use. The interpretations returned by the cursive recognizer can be
restricted to those words appearing in the set of dictionaries available for its use;
however its default behavior is to return non-dictionary words in addition to words
appearing in available dictionaries.
Options specified for the currently enabled recognizer may also influence the
interpretations it returns to the view. For example, the cursive recognizer’s default
settings enable its letter-by-letter recognition option, to increase the likelihood of
its returning strings not in the currently available set of dictionaries. The user can
control this option and others from within the Handwriting Settings preferences slip.
Note that even when the cursive and printed recognizers are configured similarly,
the results they return for the same input may differ. For example, using the cursive

[p. 9-7]
recognizer’s letter-by-letter option may produce different results than using the
printed recognizer (which always provides letter-by-letter recognition.) Options
for both recognizers are described throughout this chapter and in Chapter 10,
“Recognition: Advanced Topics.”
Unrecognized Strokes 9
If the input strokes are not recognized, the system encapsulates them in an object
known as a stroke bundle. A stroke bundle is a NewtonScript object that
encapsulates stroke data for multiple strokes. The strokes in the bundle have been
grouped by the system according to temporal and spatial data gathered when the
user first entered them on the screen. You can access the information in stroke
bundles to provide your own form of deferred recognition, or to examine or modify
stroke data before it is recognized. For information on using stroke bundles, see
Chapter 10, “Recognition: Advanced Topics.”
Stroke bundles may be returned to the view under any of the following circumstances:
■ No recognizers are enabled for the view.
■ Recognizers are enabled for the view but recognition fails.
■ The view is configured to image input as ink text.
■ The view’s vStrokesAllowed flag is set and a ViewStrokeScript method
is provided.
When the system passes a stroke bundle to a clEditView view, the view images
the strokes in the bundle as ink text or sketch ink. Other kinds of views may require
you to provide code that displays the strokes.
When no recognizers are enabled for a clEditView view, it displays input as
sketch ink. Input views for which no recognizers are enabled are not as unusual as
they might seem at first; for example, you might provide a view that accepts stroke
input without performing recognition as a means of capturing the user’s handwritten
signature. And some views, such as those used in the built-in Notepad application,
allow the user to enable and disable recognizers at will.
When recognizers are enabled for the view but recognition fails, the view may
return ink text or sketch ink. Recognition may fail if input strokes are too sloppy to
classify or if the view is not configured correctly for the intended input. For more
information, see “Recognition Failure” beginning on page 9-11.
When the view is configured to display input as ink text, the system skips the
remainder of the recognition process—it does not attempt to further classify the input
strokes as letters or words. Instead, the view simply images the strokes as ink text.
The most important difference between ink text and sketch ink has to do with how
these two forms of ink are represented. Ink text is inserted into existing text in
paragraph views in the same way as recognized words are: as the contents of a

[p. 9-8]
clParagraphView view child. Ink text automatically wraps to the paragraph
boundaries, just as recognized text does. Ink text is also usually reduced in size
when it is drawn, according to the user preference specified by the Ink Text Scaling
item in the Text Editing preferences slip. Sketch ink, on the other hand, is treated as
a graphic: it is inserted into the view as a clPolygonView view child. Sketch ink
is always drawn at full size, and in the position at which it was written on the screen.
Thus, stroke bundles are normally returned only to views that do not perform
recognition. To cause the system to always return stroke bundles to the view (in
addition to any word units, gesture units or shape units that may be passed to the
view), set the view’s vStrokesAllowed flag and provide a ViewStrokeScript
method, as described in “Customized Processing of Input Strokes” beginning on
page 10-40.
The recognition system’s classification of user input is essentially a process of
elimination. Enabling and configuring only the recognizers and dictionaries
appropriate to a particular context is the primary means by which you optimize the
recognition system’s performance within your application.
Enabling Recognizers 9
Each view has a viewFlags slot that contains a bit field. The bits in this field
specify characteristics that the view does not inherit from its view class, such as its
recognition behavior. When you set a view flag, it sets bits in this field to enable
combinations of recognizers and dictionaries suited to the input you anticipate the
view to receive.
Not all of the bits in this field affect recognition; some are used to set other
characteristics, such as the view’s placement on the screen. The bits in this field
that affect the recognition system are referred to as the view’s input mask. When
the view is constructed at run time, the system copies the input mask bits and other
view flags’ bits into the view’s viewFlags slot. shows the relationship of
recognition-related view flags to bits in the viewFlags slot.
You can set bits in the viewFlags slot from within the graphical view editor in
Newton Toolkit or you can set them programmatically from within your own
NewtonScript code. Either approach allows you to set combinations of bits to
produce a variety of behaviors.
This book uses the NewtonScript approach for all examples. For information on
using the graphical view editor in Newton Toolkit, see Newton Toolkit User’s Guide.

[p. 9-9]
Figure 9-2 Recognition-related view flags
View Flags 9
The system supplies a number of constants, called view flags, which are used to set
bits in a view’s viewFlags slot programmatically. In general, each of these flags
activates a combination of recognizers and dictionaries suited to recognizing a
particular kind of input. Thus, a view’s view flags specify the kinds of data it is
likely to recognize successfully. For a summary of the view flags that affect
recognition, see “Constants” (page 9-31).
There are two ways to set view flags from NewtonScript: you can place view flag
constants in your view template’s viewFlags slot or you can supply a recognition
configuration (recConfig) frame for the view. Occasionally, the use of both
techniques is appropriate, but in most cases you’ll use only one or the other.
Recognition Configuration Frames 9
Recognition configuration frames (recConfig frames) provide an alternate
programmatic interface to the recognition system. They can be used to provide any
behavior that view flags provide, and can also be used to provide specialized
recognition behaviors that view flags cannot. For example, view flags generally set
vTimeField

vDateField

vPhoneField

Reserved for system use
vShapesAllowed
24 20 15 10 5 0
1111111111111111
0000000000000000
vAnythingAllowed vSingleUnit
vCustomDictionaries
vCharsAllowed

vNumbersAllowed

vLettersAllowed

vPunctuationAllowed
vClickable
vStrokesAllowed
vGesturesAllowed
vAddressField
vNameField
vCapsRequired
vNothingAllowed

[p. 9-10]
multiple bits in the input mask to produce a particular behavior. You can use a
recConfig frame to set individual bits in the input mask, allowing you to control
aspects of recognition behavior that view flags do not.
Some features of the recognition system require the use of a recConfig frame.
For example, to create a view that provides single-letter input areas suitable for
accepting pen input in a crossword puzzle application, you must supply a
recConfig frame that provides an rcGridInfo frame. The system-supplied
rcGridInfo frame is used to specify the location of one or more single-letter
input views.
This chapter focuses on the use of view flags to configure recognition. The use of
recConfig frames is described in Chapter 10, “Recognition: Advanced Topics.”
System-supplied recConfig frames are described in “System-Supplied recConfig
Frames” (page 8-18) in Newton Programmer’s Reference.
View Flags vs. RecConfig Frames 9
In most cases, view flags provide the easiest and most efficient way to configure
the recognition system. Although recConfig frames provide more flexible and
precise control over the configuration of recognition behavior, they require more
effort to use correctly.
It is recommended that you use view flags to configure recognition unless you need
some special recognition behavior that they cannot provide. Examples of such
behavior include constraining recognition on a character-by-character basis,
implementing customized forms of deferred recognition, and defining baseline or
grid information.
The rest of this chapter discusses configuration of the recognition system only in
terms of the view flag model. You need to read this material even if you plan to use
recConfig frames in your application, because the description of recConfig
frames in Chapter 10, “Recognition: Advanced Topics,” assumes an understanding
of the view flag model upon which these frames are based.
Where to Go From Here 9
If you’re anxious to begin experimenting with view flags, you can skip ahead to
“Using the Recognition System” beginning on page 9-21 and test the effects of
various flags using the viewFlags sample application provided with Newton
Toolkit. However, it is recommended that you read the rest of this section before
attempting to work with the recognition system.

[p. 9-11]
Recognition Failure 9
Recognition may fail when the handwritten input is too sloppy for the system to
make a good match against its internal handwriting model, when the view is not configured correctly for the intended input, or (in the case of dictionary-based recognition
only) when none of the interpretations of the input strokes match a dictionary entry.
In such cases, the recognition system may return sketch ink or ink text.
Ink text looks similar to sketch ink; however, ink text is scaled and placed in a
clParagraphView view as text. Sketch ink is not placed in a paragraph but
drawn in a clPolygonView view on top of anything else that appears in the
polygon view’s clEditView parent. Both ink text and sketch ink hold stroke data
that can be used to recognize the strokes at another time. Deferred recognition—
the process of recognizing saved ink at a later time—is described in more detail in
“Deferred Recognition” (page 10-5), in Chapter 10, “Recognition: Advanced
Topics.”
System Dictionaries 9
The system supplies a variety of dictionaries against which names, places, dates,
times, phone numbers, and commonly used words are matched. There are two
kinds of dictionaries used for text recognition: enumerated and lexical. An
enumerated dictionary is simply a list of strings that can be matched. A lexical
dictionary specifies a grammar or syntax that is used to classify user input. The
kind of dictionary used for a particular task is dependent upon task-specific
requirements. For example, it would be impractical to create an enumerated
dictionary of phone numbers; however, the clearly defined format imposed on these
numbers makes them ideal candidates for definition in a lexical dictionary.
The specific set of dictionaries that the system provides for a particular purpose
generally varies according to the user’s locale. For example, because currency
formats vary from country to country, the particular lexical dictionary that the
system uses for matching monetary values may change according to the current
locale. However, you usually need not be concerned with the specific set of
dictionaries used by a particular locale. For more information, see Chapter 20,
“Localizing Newton Applications.”
Dictionaries can be in ROM or in RAM (internal or card-based). Most of the systemsupplied dictionaries are in ROM; however, the user dictionary resides in RAM.
Applications must never add items to the user dictionary without the user’s
consent. The user dictionary is intended to be solely in the user’s control—adding
items to it is akin to changing the user’s handwriting preferences or Names entries.
It’s also important to leave room for users to store their own items.

[p. 9-12]
IMPORTANT
An excessively large user dictionary can slow the system when
performing searches that are not related to your application. It is
therefore recommended that applications do not add items to the
user dictionary at all. ▲
The system supports a total of about 1,000 items in the RAM-based user dictionary
(also known as the review dictionary). Note that this number may change in future
Newton devices. A persistent copy of the user word list is kept on the internal store
in the system soup. The user dictionary is loaded into system memory (not the
NewtonScript heap or store memory) when the system restarts and saved when the
user closes the Personal Word List slip. For more information, see “Working With
the Review Dictionary” (page 10-30).
A separate dictionary called the expand dictionary allows you or the user to
define word expansions that are substituted for abbreviations automatically. The
substitution takes place after the abbreviation has been recognized, but before it has
been displayed. For example, you could specify that the string w/ be expanded to
the string with, or the string appt expand to appointment. In addition to permitting
the substitution of an entirely different string for the one recognized, the expand
dictionary can be used to correct recurring recognition mistakes or misspellings
automatically.
The expand dictionary is not used directly by the recognition system. Instead, each
word to be expanded is added to both the user dictionary and the expand dictionary.
Then the user dictionary and any appropriate additional dictionaries are used to
perform stroke recognition. Before the recognizer returns the list of recognized
words to the view, it determines whether any of the items in the list are present in
the expand dictionary. If so, the expanded version of the word is inserted into the
list of recognized words before the original version of the word. The original version
is also included in the list, just in case the user doesn’t want to expand the word.
As words not present in any of the currently enabled dictionaries are recognized, the
auto-add mechanism may add them to the user dictionary automatically. This
feature is enabled when the cursive recognizer is active, but not when the printed
recognizer is active. (Although both recognizers use dictionaries to improve
accuracy, the use of dictionaries does not benefit the printed recognizer enough to
justify default use of the auto-add mechanism.) You can improve the printed
recognizer’s treatment of problematic words by making them available from a
dictionary, but it is recommended that you create a custom dictionary that provides
those words; the user dictionary is intended to be under the user’s control.
The auto-add dictionary is a list of words that have been added to the user
dictionary automatically. If the auto-add dictionary is not empty, the Recently
Written Words slip displays its contents when the user opens the Personal Word
List slip. The Recently Written Words slip prompts the user to indicate whether
each of the words it displays should remain in the user dictionary. To encourage the

[p. 9-13]
user to make individual decisions about each word in the list, this slip does not
permit selection.
Although the Recently Written Words slip asks the user whether to add words to
the Personal Word List, the words have already been added to both the user
dictionary and the auto-add dictionary by the time they are displayed in this slip if
the cursive recognizer is in use. Rather than actually adding words to any
dictionaries, this slip actually removes those words that the user does not confirm
as candidates for addition to the user and auto-add dictionaries.
Note
When the printed text recognizer is in use, the automatic
addition of words to the user dictionary and the auto-add
dictionary is disabled. ◆
The size of the auto-add dictionary is limited to 100 words. A persistent copy of the
auto-add dictionary is kept on the internal store in the system soup. The auto-add
dictionary is loaded in system memory (not the NewtonScript heap or store
memory) when the system restarts and saved when the user opens or edits the
Recently Written Words slip. For more information, see “Working With the Review
Dictionary” beginning on page 10-30.
Another dictionary, the symbols dictionary, is always enabled for any view that
performs text recognition. This dictionary includes alphabetic characters, numerals,
and some punctuation marks. Use of this dictionary permits the user to correct
single characters by writing over them on the screen.
Correction and Learning 9
When the recognition system returns a word unit to the view, it constructs a
correction information frame from the word unit and may save learning data as
well. The correction information frame holds information used to correct
misrecognized words. Learning data is used by the system to improve the cursive
recognizer’s accuracy.
The system provides a developer interface to the information in the correction
information frame, as well as a user interface to a subset of this data. For complete
descriptions of the protoCorrectInfo, protoWordInfo and
protoWordInterp system prototypes that provide access to correction
information, see “Recognition System Prototypes” (page 8-31) in Newton
Programmer’s Reference
The picker (popup menu) shown in Figure 9-3 provides the user interface to
correction information. This picker is displayed automatically when the user
double-taps a previously recognized word. This picker’s items include
■ the five best interpretations returned by the recognizer.
■ the alternative capitalization of the most highly scored interpretation.

[p. 9-14]
■ the expansions of words that match entries in the expansion dictionary.
■ a graphical representation of the original input strokes as ink.
■ buttons for the soft keyboard and text-corrector views.
■ a Try Letters button when the cursive recognizer is active.
Figure 9-3 Text-corrector picker
The words in this list are one example of correction information stored by the
system as it recognizes words. In addition to word lists, correction information
includes the original stroke data and information known as learning data.
Learning data is information gathered as the user corrects misrecognized words. It
is used to modify the system’s internal handwriting model to more closely match
the way the user actually writes. This information is called learning data because
the system can be said to learn various characteristics of the user’s handwriting
style, with a resulting increase in recognition accuracy. Not all recognizers return
learning data.
User Preferences for Recognition 9
The user can specify several preferences that affect the overall configuration of the
recognition system. This information is provided for reference purposes only;
generally, you should not change the user’s recognition preferences settings.

[p. 9-15]
This section describes only those user preferences for which the system provides a
NewtonScript interface. It does not provide a comprehensive summary of the user
interface to recognition, which may vary on different Newton devices. For a
description of the user interface to a particular Newton device, see the user manual
for that device.
The user preference settings for recognition that this section describes are stored as
the values of slots in a system-maintained frame that holds user configuration data.
These slots are described in “System-Wide Settings” (page 8-2) in Newton
Programmer’s Reference.
The user preference settings described here may be affected by the setting of a
protoRecToggle view associated with the view performing recognition. For a
description of this view, see “RecToggle Views” beginning on page 9-18.
Recognition-oriented user preference settings may also be overridden by a
recConfig frame associated with the view performing recognition. For complete
information on recConfig frames, see Chapter 10, “Recognition: Advanced
Topics.”
Handwriting Recognition Preferences 9
The Handwriting Recognition preferences slip shown in Figure 9-4 specifies the
overall characteristics of the user’s handwriting. In general, you should not override
the user settings specified in this slip.
The Printing and Cursive radio buttons specify whether a printed or cursive style
of lettering is used. This system-wide setting enables either the printed or cursive
recognizer by setting the value of the letterSetSelection slot in the system’s
user configuration data. It is strongly recommended that you do not change
this setting.
The user can also specify the amount of blank space the recognizer may find
between words; this setting influences the recognition system’s initial grouping of
stroke data. The value returned by the slider control in this slip is kept in the
letterSpaceCursiveOption slot in the system’s user configuration data. This
value may be overridden by views that perform recognition.

[p. 9-16]
Figure 9-4 Handwriting Recognition preferences
Checking the “Configure for guest user” checkbox causes the system to
■ save all current recognition system settings.
■ save the owner’s learning data.
■ temporarily reset all recognition system preferences to their default values.
■ learn the guest user’s writing style as misrecognized words are corrected if the
cursive recognizer is in use. (The printed recognizer does not use learning data.)
When the user deselects the “Configure for guest user” checkbox, the guest user’s
learning data is discarded and the original user’s learning data, preferences, and
other settings are restored. Note that the system’s use of the auto-add mechanism is
not affected by the setting of this checkbox—when the cursive recognizer is
enabled, the system always adds new words to the auto-add dictionary.
The Options button displays a picker from which the user can access options for
various preferences. The items included in this picker vary according to whether
the printed or cursive recognizer is enabled. When the cursive recognizer is enabled,
this picker provides the Text Editing Settings, Handwriting Settings, Letter Shapes,
and Fine Tuning items. When the printed recognizer is enabled, this picker provides
only the Text Editing Settings and Fine Tuning items. Because the system provides
no developer interface to the Letter Shapes slip, it is not discussed here.
Figure 9-5 shows the Text Editing Settings slip that is displayed for both the
printed and cursive recognizers. Of the adjustments available from the Text Editing
Settings slip, the “Add new words to Personal Word List” checkbox is of interest to
developers. The cursive recognizer adds new words to the RAM-based user
dictionary automatically when this checkbox is selected. The printed recognizer
never adds new words automatically, regardless of the setting of this checkbox. You
Options

Button
letterSpaceCursiveOption
letterSetSelection

[p. 9-17]
can always add new words to the user dictionary programmatically, regardless of
which recognizer is enabled. To display or edit the personal word list, the user taps
the book icon on the soft keyboard.
Figure 9-5 Text Editing Settings slip
The system provides two versions of the Fine Tuning slip, one for each of the
cursive and printed text recognizers, as shown in Figure 9-6. Both slips provide a
“Transform my handwriting” slider control that allows the user to fine-tune the
system’s use of temporal cues to determine when a group of strokes is complete.
This slider sets the value of the timeoutCursiveOption slot in the system’s
user configuration data.
Figure 9-6 Fine Tuning handwriting preferences slips
The Fine Tuning slip used by the cursive recognizer includes an additional slider
that allows the user to trade some measure of accuracy for a faster response from
the recognizer. The “Recognize my handwriting” slider sets the value of the
speedCursiveOption slot in the system’s user configuration data.
When the cursive recognizer is enabled, the Options button in the Handwriting
Recognition preferences slip provides access to the Handwriting Settings slip
shown in Figure 9-7.
timeoutCursiveOption
speedCursiveOption
For cursive recognizer For printed recognizer

[p. 9-18]
Figure 9-7 Handwriting Settings slip
When the “Learn my handwriting” checkbox is selected, the system sets the value
of the learningEnabledOption slot in its user configuration data to true.
When this slot holds the value true, the system modifies its internal handwriting
model as the user corrects misrecognized words when the cursive recognizer is
enabled. The printed recognizer does not provide or use learning data.
The user can cause the cursive recognizer to perform character-based recognition
(rather than dictionary-based recognition) in certain kinds of views by selecting the
“Letter-by-letter in fields” or “Letter-by-letter in notes” checkboxes in the
Handwriting Settings slip. (The printed recognizer can always return character
combinations that do not appear in dictionaries.)
The “Letter-by-letter in fields” checkbox enables the cursive recognizer’s letter-byletter option in protoLabelInputLine views that use this recognizer. The
intended use of this flag is to permit the user to enable letter-by-letter recognition
automatically for views that are unlikely to find user input in dictionaries. For
example, an application that restricts the cursive recognizer to returning dictionary
words might enable this recognizer’s letter-by-letter option selectively for views
intended to accept surnames. When the “Letter-by-letter in fields” box is selected,
the value of the letterInFieldsOption slot in the system’s user configuration
data is set to true. For more information, see the description of this slot in
“System-Wide Settings” (page 8-2) in Newton Programmer’s Reference.
The “Letter-by-letter in notes” checkbox enables letter-by-letter recognition for
views based on the clEditView class that use the cursive recognizer. When the
“Letter-by-letter in notes” box is selected, the lettersCursiveOption slot in
the system’s user configuration data is set to true. The built-in Notes application
and notes associated with items in the Names and Dates applications demonstrate
this behavior. For more information, see the lettersCursiveOption description
in “System-Wide Settings” (page 8-2) in Newton Programmer’s Reference.
RecToggle Views 9
The protoRecToggle view is a button that allows the user to control the
recognition behavior of one or more views easily. This button is usually provided
as a child of your application’s status bar. When the user taps this button, it
letterInFieldsOption
lettersCursiveOption
learningEnabledOption

[p. 9-19]
displays a picker from which the user can choose recognition behaviors that you
specify. When this picker is collapsed, the appearance of the button indicates the
current recognition settings for the view or views that it controls. Figure 9-8 shows
the appearance of typical protoRecToggle view when it is collapsed and when
it is expanded to display the pick list of recognizers it can enable.
Figure 9-8 Use of protoRecToggle view in the Notes application
The default picker provides all of the items shown in Figure 9-8 in the order
illustrated. You can specify that this picker display a subset of these items in the
order you specify.
The topmost item in the picker indicates the recognizer that the recToggle view
enables by default; unless you specify otherwise, the recToggle view enables the
text recognizer by default, as shown in the figure.
You can also provide code that restores the user’s most recent recToggle setting
or initializes the recToggle to a predetermined setting each time your
application opens.
The picker’s Preferences item opens the Handwriting Recognition user preferences
slip by default.
For more information on protoRecToggle views, see Chapter 10, “Recognition:
Advanced Topics,” as well as the description of this prototype in Newton
Programmer’s Reference.
Flag-Naming Conventions 9
This section describes conventions used to name recognition-related view flags, as
well as the significance of the use of the words Field and Allowed in flag names.
The Entry Flags area of the Newton Toolkit (NTK) view editor actually sets view
flags. The distinction that Newton Toolkit makes between “view flags” and “entry
flags” is an artifact of the way certain views create child views dynamically at
run time.
For example, when the user taps a protoLabelInputLine view, it creates and
opens a clParagraphView child that is the input line view in which text
Collapsed
Expanded

[p. 9-20]
recognition takes place. The Entry Flags area of the NTK screen specifies the view
flags for this dynamically created child view separately from the view flags for the
container view in which it appears. When the system creates the child view, it
copies the Entry Flags bits into the child view’s viewFlags slot.
For simplicity’s sake, this chapter refers to all recognition-oriented flags as “view
flags.” This chapter and its corresponding section of the Newton Programmer’s
Reference document all such flags as view flags.
Although the NTK view editor describes vAnythingAllowed as a “flag” it is
actually a mask that sets all bits in a clEditView view’s input mask. This chapter
refers to this construct as the “vAnythingAllowed mask.” See (page 9-8) for a
graphical depiction of the relationships between bits in the input mask and
recognition-related view flags.
The use of Field in the names of some flags and Allowed in others is meant to
reflect these flags’ intended use, rather than a functional difference.
The “field” flags are intended for setting up input views that accept a single kind of
input, such as dates. For example, setting the vDateField flag specifies that the
view accepts numeric input in a format commonly used for dates in the current
locale. Setting this flag enables the set of dictionaries appropriate for recognizing
such input.
On the other hand, the more inclusive “allowed” flags are intended for use with
views that must recognize several kinds of input; for example, setting the
vNumbersAllowed flag specifies that the view accepts a wide range of numeric
input, such as currency values, times, and dates. Setting the vNumbersAllowed
flag alone, then, enables a more inclusive set of dictionaries than obtained by
setting the vDateField flag alone.
Despite differences in naming conventions (and despite the fact that the Field Type
popup menu in the NTK view editor considers these flags mutually exclusive), the
“field” and “allowed” flags can be mixed in any combination. Keep in mind,
though, that the more choices the recognizer has, the more opportunity it has to
make the wrong choice.
Recognition Compatibility 9
In addition to the cursive recognizer available in previous systems, version 2.0 of
system software adds a recognizer optimized for printed characters. This recognizer,
represented by the Printed radio button in the Handwriting Recognition preferences
slip, is the default text recognizer used when you or the user do not specify otherwise.
Selecting the Cursive radio button in the Handwriting Recognition preferences slip
equates to selecting the Mixed Cursive and Printed radio button available in
previous versions of this slip: the cursive recognizer is enabled, all printed and

[p. 9-21]
cursive letter styles in the system’s handwriting model are enabled, and the system
disables unused letter styles over time as the user corrects misrecognized words.
The default settings of the cursive recognizer in version 2.0 enable this recognizer’s
letter-by-letter recognition option. Previous versions of the system disabled this
option by default, causing the cursive recognizer to return only words appearing in
the set of dictionaries available to the view performing recognition.
The protoLetterByLetter prototype, which appears at the lower-left corner
of the screen in the Notepad application on the MessagePad 100 and MessagePad
110, is obsolete. It has been replaced by the protoRecToggle prototype. For
more information, see “RecToggle Views” (page 9-18).
Prior to version 2.0 of Newton system software, correction information was not
accessible from NewtonScript. Version 2.0 of Newton system software makes this
information available as frame data. For more information, see “Correction and
Learning” (page 9-13).
Combining the vLettersAllowed flag with flags used to specify recognition of
numeric values (such as vPhoneField, vNumbersAllowed, vDateField,
vTimeField, and vAddressField) produced undesirable results in system
software prior to version 2.0. System software version 2.0 supports these kinds of
view flag combinations.
Deferred recognition—the ability to convert strokes to text at some time other than
when the strokes are first entered on the screen—was introduced in Newton system
software version 1.3 with no application programming interface. Version 2.0 of
Newton system software provides a NewtonScript interface to this feature.
Using the Recognition System 9
This section describes how to use view flags to enable recognition in views. This
chapter discusses only those view flags that interact with the recognition system.
For a summary of these view flags, see “Constants” (page 9-31). For information
on other kinds of view flags, see Chapter 3, “Views.” For complete descriptions of
all view flags, see Newton Programmer’s Reference.
For information on the use of recToggle views, recConfig frames and advanced
features of the recognition system, see Chapter 10, “Recognition: Advanced
Topics.”
Types of Views 9
The kind of view that you use to recognize input affects the amount of work you’ll
have to do to support recognition. Views based on the clEditView class handle
most recognition events automatically once you’ve specified their intended

[p. 9-22]
recognition behavior by setting view flags or providing a recConfig frame.
Specifically, clEditView views create clParagraphView or
clPolygonView child views automatically as required to display output from the
recognition system. To use other kinds of views for recognition, you may need to
provide viewXxxScript methods that create these child views and respond in
other ways to recognition system events.
Configuring the Recognition System 9
You can take the following approaches to configuring the recognition system:
■ Set view flags only. This approach works well for most applications and is
described in this chapter.
■ Set view flags and allow the user to configure recognition from a
protoRecToggle view that you provide. The easiest way to do this is by
setting the vAnythingAllowed mask, which is described in this chapter.
This approach supports the use of ink text in clEditView views. Use of
the protoRecToggle view is described in Chapter 10, “Recognition:
Advanced Topics.”
■ Set view flags and supply a recognition configuration frame based on
ROM_rcInkOrText. This approach supports ink text in clEditView views.
You should provide a protoRecToggle view as well, to allow the user to
switch easily between text and ink text.
■ Supply a recognition configuration frame of some other kind. This approach
offers you the most control and flexibility, but also requires the most work to
implement. The difficulty of enabling ink text according to the value of a
protoRecToggle view depends on the particular implementation of your
recConfig frame. Recognition configuration frames are described in
Chapter 10, “Recognition: Advanced Topics.”
■ Use the RecogSettingsChanged message sent by the protoRecToggle
view to enable recognition behaviors dynamically. This technique is described in
Chapter 10, “Recognition: Advanced Topics.”
Except where noted otherwise, all of the flags described in this chapter are set in
the view’s viewFlags slot. When setting the values of viewFlags slots,
remember that in order to produce useful behavior you may need to set other bits in
addition to the recognition-oriented ones that this chapter describes. To preserve
settings that your view’s viewFlags slot inherits from its view class, you should
logically OR changes to bits in this slot.
For information on non-recognition view flags provided by the system, see
Chapter 3, “Views.”

[p. 9-23]
Obtaining Optimum Recognition Performance 9
To obtain the most accurate results from the recognition system, you must define as
precisely as possible the type of input that the view is to recognize. Aside from
potentially introducing errors, enabling superfluous recognizers may slow the
recognition system’s performance.
The view flags that enable text recognition also enable dictionaries suited to
recognizing particular kinds of input, such as dates, phone numbers, and so on.
Some view flags activate multiple dictionaries, and the sets of dictionaries activated
by various flags may overlap. The system shows no preference towards any single
dictionary in a set except for a slight weighting of results in favor of words found
in the user dictionary, which most view flags enable.
The specific dictionaries that a particular flag enables varies according to the user’s
locale and the ROM version of the Newton device. You usually need not be
concerned with this implementation detail, nor should you rely on the presence of a
particular dictionary when setting view flags.
When you need to control precisely which dictionaries a view uses for recognition,
you can set its vCustomDictionaries flag and use a dictionaries slot to
specify explicitly which dictionaries are to be used. For information about custom
dictionaries, see “Using Your RAM-Based Custom Dictionary” (page 10-28), in
Chapter 10, “Recognition: Advanced Topics.” For information about locale and the
recognition system, see “How Locale Affects Recognition” (page 20-2), in
Chapter 20, “Localizing Newton Applications.”
For best performance, you need to specify the minimum combination of recognizers
and dictionaries required to process the kind of input you expect the view to receive.
This equates to enabling the minimum set of view flags that allow the view to
recognize appropriate input correctly. By restricting the possible interpretations
returned by the recognition system to only those that are appropriate for a particular
view, you increase the system’s chances of interpreting the input correctly. For
example, when configuring a view for the entry of numeric data, you would not
specify that the recognition system return alphabetic characters to that view.
The printed and cursive text recognizers appear nearly identical to NewtonScript
applications. The main difference between them is that while the cursive recognizer
can be made to use the value of the viewFlags slot as a strict definition of what it
can recognize, the printed recognizer uses this value as only a hint—that is, it can
always return values not specified by the input view’s view flags. When configuring
views for text recognition, you should set view flags that describe the input you
anticipate the view to receive and then verify that you obtain acceptable results
from both text recognizers.
Because the printed recognizer lets you write anything in the input view, it may be
difficult to determine whether your viewFlags settings are appropriate when this
recognizer is enabled; the cursive recognizer usually provides better feedback in

[p. 9-24]
this regard. If necessary, you can provide a ViewWordScript or
ViewChangedScript method that validates the recognizer’s output; this method
can be especially useful when working with the printed recognizer.
Accepting Pen Input 9
When setting up any view, you must specify whether it accepts pen input at all. If
you set the vNothingAllowed flag (or turn off all recognition-oriented flags), the
view does not accept pen input. If you want the view to accept pen input, you must
set the vClickable flag in its viewFlags slot. Setting this flag only causes the
view to accept pen taps and send ViewClickScript messages; it does not
enable ink handling or send messages to any of the unit-handling methods that
provide recognition behavior.
Setting the vClickable flag specifies that the view system is to send the
ViewClickScript message to the view once for each pen tap that occurs within
the view. Note that this is the case only when vClickable is the only flag set for
the view—other flags, such as the vCustomDictionaries flag, set the
vClickable bit in the view’s input mask also.
When this flag is set, the system sends additional messages to the view to signal
taps, strokes, gestures, and words. All pen input is signaled by the
ViewClickScript message, which indicates that the pen contacted the screen
or was lifted from it within the boundaries of the view. If you supply a
ViewClickScript method, it should return true to indicate that the message
was handled, or nil to pass the message on to another view. If this message is not
handled by the view and additional recognition flags are set, other messages may
be sent to the view, depending on what was written. These other messages include
ViewStrokeScript, ViewGestureScript, and ViewWordScript—in that
order, if all are sent.
Each of the corresponding input-related view methods accept as an argument a unit
object passed to it by the system. The unit contains information about the pen
input. You cannot examine the unit directly from NewtonScript, but you can pass it
to other system-supplied functions that extract information from it such as the
beginning and ending points of the stroke, an array of stroke points, the stroke
bounds, and so on.
Taps and Overlapping Views 9
When views overlap, taps can “fall through” from the top view to the one beneath,
causing unexpected results. For example, when the user taps in an area of the top
view that doesn’t handle taps, and the view beneath provides a button in the
vicinity of the tap, the button may be activated unintentionally.

[p. 9-25]
You can solve this problem by setting the top view’s vClickable flag without
providing a ViewClickScript method. (The top view need not handle the taps,
only prevent them from being passed on to the other view.)
Recognizing Shapes 9
The vShapesAllowed flag enables the recognition of geometric shapes such as
circles, straight lines, polygons, and so on. Do not set this flag for views that
handle text input only. This flag is intended for use only in views based on the
clEditView class. The clEditView class provides the built-in Notepad
application’s note stationery with much of its recognition behavior.
The shapes displayed on the screen are clPolygon views returned as the children
of the clEditView that accepted the input strokes. There is no developer
interface to shape recognition; to manipulate shapes returned by the recognition
system, you must extract the polygon views from the edit view yourself. In some
cases, you may find the ViewAddChildScript method useful for this purpose.
The ViewAddChildScript message is sent when a child view is added to a view.
When multiple shapes are returned to an edit view, its ViewAddChildScript
method is called once for each shape.
When multiple ink text words are returned to an edit view, the
ViewAddChildScript method is invoked when the clParagraphView that
holds the ink text is added as the child of the edit view, but this method is not
invoked as ink text words are added to the paragraph view.
In views not based on the clEditView class, the arrival of each ink word is
signalled by a ViewInkWordScript message.
Recognizing Standard Gestures 9
Setting the vGesturesAllowed flag supplies system-defined behavior for the
gestures tap, double tap, highlight, scrub, line, caret, and caret-drag. Most input
views set the vGesturesAllowed flag, as they need to respond to standard
gestures such as scrubbing to delete text or ink. At present, you cannot define new
gestures to the system.
When the vGesturesAllowed flag is set, the gesture recognizer invokes the
view’s ViewGestureScript method before handling the gesture. Normally,
you don’t need to supply a ViewGestureScript method for clEditView or
clParagraphView views. These views handle all system-defined gestures
automatically.
Your ViewGestureScript method is invoked only for gestures that the view
system does not handle automatically. For information on intercepting standard
gestures before the view system handles them, see “Customized Processing of

[p. 9-26]
Double Taps” beginning on page 10-41. See also “ViewGestureScript” (page 8-71)
in Newton Programmer’s Reference.
Combining View Flags 9
Generally, you must combine multiple view flags to produce useful recognition
behavior. For example, most views that accept user input set the vClickable flag
to enable pen input and the vGesturesAllowed flag to enable recognition of
standard gestures such scrubbing and inserting spaces.
Except where noted otherwise, the NewtonScript “plus” operator (+) is used to
combine view flags, as in the following code fragment.
myViewTemplate :=
{
// recognize taps, gestures, and shapes
viewFlags: vClickable+vGesturesAllowed+vShapesAllowed,
…}
Note
Most combinations of view flags include the vClickable flag.
If you do not set the vClickable flag, the view does not accept
pen input at all. ◆
Sometimes a particular combination of view flags produces results that seem
incorrect. For example, you might be surprised to discover that a view setting only
the flags vClickable+vLettersAllowed can occasionally recognize numeric
values. (The vLettersAllowed flag enables the recognition of single text
characters by the cursive recognizer.) This behavior is caused by the presence of
the symbols dictionary in the set of dictionaries available to the view. The symbols
dictionary includes alphabetic characters, numerals and some punctuation marks.
Most view flags enable this dictionary to support the correction of single letters or
numerals by overwriting. As a side effect, it becomes possible to recognize
extraneous characters or numerals in fields that ostensibly should not support such
input. This behavior is rarely a problem, however, because the recognition system
is designed to show a strong preference for “appropriate” interpretations of input as
defined by the view flags set for the view.
Although you might expect that the presence of the symbols dictionary would
allow a view setting only the flags vClickable+vNumbersAllowed to return
alphabetic characters, this behavior is quite difficult to produce. Views that set the
vNumbersAllowed flag show a much stronger preference for single-digit
numbers than single alphabetic characters. However, letters that do not look similar
to numeric values—for example, the letter W—may produce this particular form of
misrecognition.

[p. 9-27]
When troubleshooting recognition errors, remember that view flags may enable
multiple dictionaries and that the sets of dictionaries enabled by various flags
may overlap.
As a general rule, the fastest and most accurate recognition occurs when the fewest
recognizers and dictionaries necessary to successfully analyze the input are
enabled. Enabling unnecessary recognizers and dictionaries may decrease the
speed and accuracy with which recognition is performed.
Recognizing Text 9
The vCharsAllowed and vLettersAllowed flags enable text recognition in
views that accept pen input. Either flag enables the text recognizer specified by the
Handwriting Recognition preferences slip.
Each of these flags specifies different recognition options and dictionary sets. The
unique behaviors associated with each flag are demonstrated most clearly by the
cursive recognizer. The cursive recognizer can be made to return only words
present in the set of dictionaries available to the view performing recognition. In
contrast, the printed recognizer can always return words or letter combinations that
are not present in dictionaries.
The vCharsAllowed flag enables a default set of dictionaries that provide
vocabulary used in common speech, names of days, names of months, proper
names, and words in the user dictionary. When the vCharsAllowed flag is set
and the vLettersAllowed flag is not, the cursive recognizer returns only words
that appear in the set of dictionaries available to the view performing recognition.
Note that the complete set of dictionaries available to the view may include those
enabled by other flags. For example, the NTK view editor provides a Field Type
popup menu that allows you to specify whether the view is to accept phone, date,
time, address or name data. The choices in this menu set the vPhoneField,
vDateField, vTimeField, vAddressField and vNameField flags,
respectively. Each of these flags enables one or more dictionaries suited to
recognizing the specified input data. Custom dictionaries may also be made
available to the view performing recognition by setting the
vCustomDictionaries flag and providing a valid dictionaries slot in the
view that performs recognition.
The vLettersAllowed flag enables the cursive recognizer’s letter-by-letter
recognition option. When the vLettersAllowed flag is set, the cursive recognizer
may return words not appearing in dictionaries as well as nonword letter
combinations. Note that this configuration increases the cursive recognizer’s chances
of misrecognizing words that appear in the set of dictionaries available to it.
Although both text recognizers provide a letter-based recognition feature, the two
recognition engines are completely distinct. Consequently, the results produced by

[p. 9-28]
the cursive recognizer’s letter-by-letter option may be different from those returned
by the printed recognizer for the same input data.
Although the printed recognizer can always return non-dictionary words, it does
make extensive use of the dictionaries available to the view for recognition. Users
may improve the printed recognizer’s accuracy for problematic non-dictionary
words by adding them to the user dictionary. You can supply custom dictionaries to
improve the recognition of specialized vocabulary. It is recommended that
applications do not add words to the user dictionary.
Recognizing Punctuation 9
The vPunctuationAllowed flag permits the cursive recognizer to return
common punctuation marks such as the period (.); comma (,); question mark (?);
single quotation marks (‘ and ’); double quotation marks (“ and ”); and so on. The
printed recognizer can always return these characters, regardless of whether this
flag is set.
Views restricted to the entry of phone numbers, dates, or times need not set the
vPunctuationAllowed flag because the vPhoneField, vDateField, and
vTimeField flags already allow the entry of appropriate punctuation.
The cursive recognizer can also apply some simple rules when deciphering
ambiguous input; for example, it can make use of the fact that most punctuation
marks follow rather than precede words.
Suppressing Spaces Between Words 9
Setting the vSingleUnit flag causes the recognition system to ignore spatial
information when grouping input strokes as words; instead, the system relies on
temporal cues to determine when the user has finished writing a word. When this
flag is set, the recognizer ignores short delays, such as those that occur between
writing the individual characters in a word. Longer delays cue the recognizer to group
the most recently completed set of strokes as a word. The amount of time considered
to be a longer delay is a function of the speed of the processor and the recognition
system, as well as the value of the timeoutCursiveOption user preference.
The vSingleUnit flag is useful for views in which the presence of gratuitous
spaces may confuse the recognizer; for example, phone number entry fields usually
suppress the recognition of spaces. If you want to suppress all spaces in the displayed
text, you can use the vNoSpaces flag in conjunction with the vSingleUnit flag.
Rather than suppressing the input of spatial cues, the vNoSpaces flag suppresses
the insertion of spaces between groups of strokes or recognized text in views based
on the clParagraphView class. This post-processing flag does not restrict the
interpretation of the input strokes or affect word segmentation, as the vSingleUnit
flag does.

[p. 9-29]
The vNoSpaces flag must appear in an evaluate slot named textFlags that you
create in the view. The vSingleUnit flag appears in the view’s viewFlags slot,
as usual.
Forcing Capitalization 9
The vCapsRequired flag directs the system to capitalize the first letter of each
word returned by the recognizer before displaying the text in the view.
Setting the vCapsRequired flag does not affect the recognizer’s behavior—it
affects post-processing performed on the recognizer’s output before it is returned to
the view.
Justifying to Width of Parent View 9
Setting the vWidthIsParentWidth flag for a view based on the
clParagraphView class causes the view to extend its right boundary to match
that of its parent automatically.
The vWidthIsParentWidth flag must appear in an evaluate slot named
textFlags that you create in the view.
Like other flags set in the textFlags slot, the vWidthIsParentWidth flag
does not affect the recognizer’s behavior—it affects post-processing performed on
the recognizer’s output before it is returned to the view.
Restricting Input to Single Lines or Single Words 9
Including the oneLineOnly flag in your view’s viewJustify slot causes the
view to accept only a single line of text input, with no word wrapping provided.
You can restrict input to a single word by including the oneWordOnly flag in the
view’s viewJustify slot. If this flag is set, the view replaces the currently
displayed word with the new one when the user writes in the view. You can also
restrict input to single characters by using this flag in conjunction with a custom
dictionary of single letters.
For more information on these flags, see their descriptions in Chapter 3, “Views.”
For information on the use of custom dictionaries, see “Using Custom
Dictionaries” beginning on page 10-24.
Validating Clipboard and Keyboard Input 9
It is possible for the user to enter invalid values in fields by dragging text from the
Clipboard or by using a keyboard to type in the field. For example, setting the
vPhoneField flag normally restricts input to numeric values in phone number
formats; however, the user can still enter invalid values in such a field by dragging

[p. 9-30]
or typing them. To prevent invalid input by these means, you can implement a
ViewChangedScript method that validates its view’s input.
Using the vAnythingAllowed Mask 9
The vAnythingAllowed mask can be used only with views based on the
clEditView class. When used by itself, this mask sets all of the bits in the view’s
input mask, potentially enabling all of the system-supplied recognizers and
dictionaries. However, the actual recognition behavior of views that use this mask
varies according to current user preference settings.
For a view that sets the vAnythingAllowed mask, the recognition system
replaces the set of view flags you’ve specified with a set of flags derived from the
current settings of user preferences that affect recognition.The actual set of
recognizers enabled for the view is controlled by
■ user preferences specified in the system’s user configuration data.
■ the application’s protoRecToggle view, if it has one.
■ the view’s recConfig frame, if it has one.
Slots in the system’s user configuration data specify recognition behaviors that all
views inherit. However, an optional protoRecToggle view can specify different
behaviors for individual views by overriding values inherited from user configuration
data. Similarly, each view can provide a recConfig frame that overrides settings
specified by the protoRecToggle view or the system’s user configuration data.
Thus, in practice, the vAnythingAllowed mask usually is not what its name
implies: if any bit in this mask is turned off (by another flag, or by a recToggle
view, for example), the input mask is no longer vAnythingAllowed.
The built-in Notepad application provides a good example of the behavior of views
that use the vAnythingAllowed mask, including the use of a
protoRecToggle view to change recognition settings.

[p. 9-31]
Summary 9
Constants 9
Text Recognition View Flags 9
Constant Value Description
vCharsAllowed 1 << 12
or
0x01000
Enables default text recognizer and default
dictionary set.
vLettersAllowed 1 << 14
or
0x04000
Enables letter-by-letter text recognition.
vAddressField 1 << 21
or
0x0200000
Enables recognizers and dictionaries suitable for
the input of address data in the current locale.
vNumbersAllowed 1 << 13
or
0x02000
Enables the recognition of numeric characters,
monetary values (for example, $12.25), decimal
points, and signs (+ or –).
vNameField 1 << 22
or
0x0400000
Enables text recognition optimized for name
data; usually combined w/ vCapsRequired.
vCustomDictionaries 1 << 24
or
0x01000000
Enables text recognition using dictionaries
specified by the view’s dictionaries slot.
vPunctuationAllowed 1 << 15
or
0x08000
Enables recognition of punctuation marks by the
cursive recognizer. (Printed recognizer always
recognizes punctuation marks.)
vCapsRequired 1 << 23
or
0x0800000
Forces capitalization of the first character of
each recognized word.

[p. 9-32]
Non-Text Recognition View Flags 9
Constant Value Description
vNothingAllowed 0x00000000
or
0x0000
The view accepts no handwritten or keyboard input.
vAnythingAllowed 65535 << 9
or
0x01FFFE00
Recognize any input. Use only for views based on
the clEditView class.
vClickable 1 << 9
or
0x0200
Accept taps and send ViewClickScript
message to the view once for each tap that
occurs within the view.
vStrokesAllowed 1 << 10
or
0x0400
Accept stroke input and send the
ViewStrokeScript message at the end
of each stroke.
vGesturesAllowed 1 << 11
or
0x0800
Recognize gesture strokes such as scrub, highlight,
tap, double tap, caret, caret-drag, and line. Send
the ViewGestureScript message when the
view recognizes a gesture that it does not handle
automatically.
vShapesAllowed 1 << 16
or
0x010000
Enables shape recognition. Use only for views
based on the clEditView class.
vSingleUnit 1 << 8
or
0x0100
Disable the use of spatial cues (distance between
strokes). Meaningful for text recognizers only.
vNoSpaces 1 << 1
or
0x0002
Directs a view based on the clParagraphView
class to not insert spaces between existing text and
new text.
vWidthIsParentWidth 1 << 0
or
0x0001
Extend right boundary of clParagraphView
view to match that of its parent.

[p. 9-33]
View Flags Enabling Lexical Dictionaries 9
Data Structures 9
Recognition-Related User Configuration Slots 9
Use the GetUserConfig and SetUserConfig global functions to access
these slots.
Constant Value Description
vNumbersAllowed 1 << 13
or
0x02000
Enables recognition of numbers, monetary values (for
example, $12.25), decimal points, and mathematical
signs (+ and –).
vPhoneField 1 << 18
or
0x040000
Enables recognition of phone numbers. Note that the
set of lexical dictionaries enabled by this flag varies
with the text recognizer currently in use.
vDateField 1 << 19
or
0x080000
Enables recognition of date formats (such as March
3-95), names of months, and names of days.
vTimeField 1 << 20
or
0x0100000
Enables recognition of times.
Slot name Notes
letterSetSelection Text recognizer in use.
learningEnabledOption true enables cursive learning.
letterSpaceCursiveOption Space between stroke groups.
timeoutCursiveOption Time between individual strokes.
speedCursiveOption Time spent analyzing input.
letterInFieldsOption true enables cursive recognizer’s
letter-by-letter option in
protoLabelInputLine views.
lettersCursiveOption true enables cursive recognizer’s
letter-by-letter option in built-in Names
and Dates applications’
protoLabelInputLine views.
doAutoAdd true adds new words to user dictionary and
auto-add dictionary automatically.
continued

[p. 9-34]
doTextRecognition true enables text recognition
unconditionally.
doShapeRecognition true enables shape recognition
unconditionally.
doInkWordRecognition true causes text recognizer to return ink
text rather than sketch ink.
Slot name Notes

About Advanced Topics in Recognition 10-1
