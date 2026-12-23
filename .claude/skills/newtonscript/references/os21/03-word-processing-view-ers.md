# Newton OS 2.1 Engineering Documents, Chapter 3: Word Processing View ERS

> Source: Newton OS 2.1 Engineering Documents (Apple, preliminary draft, Oct 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 3-1]
This document describes how to use word-processing views, which are
provided by protoTXView. This view supports the editing of large amounts
of text. The word processor packaged with the eMate 300 uses this view to
provide word processing operations.
About protoTXView And the View System 3
You implement word-processing views in your applications with
protoTXView. This section describes some of the non-standard view features
of protoTXView. The remainder of this document provides a reference
manual for this proto.

[p. 3-2]
Application-defined Methods 3
The protoTXView proto supports some, but not all, of the standard Newton
view system application-defined methods. Table 4-1 shows the status of
application-defined methods with protoTXView.
Table 4-1 Use of application-defined method in protoTXView
Method Use in protoTXView
ViewGestureScript Supported.
ViewClickScript Supported.
ViewStrokeScript Supported.
ViewWordScript Supported.
ViewKeyDownScript Called if you specify vSingleKeystrokes in
the textFlags slot.
ViewKeyUpScript Called if you specify vSingleKeystrokes in
the textFlags slot.
ViewScrollUpScript Use protoTXView:Scrollfor scrolling. Note,
however, that the view system does send
this message to protoTXView.
ViewScrollDownScript Use protoTXView:Scrollfor scrolling. Note,
however, that the view system does send
this message to protoTXView.
ViewOverviewScript Use protoTXView:Scrollfor scrolling. Note,
however, that the view system does send
this message to protoTXView.
ViewGetDropTypesScript Supported.
ViewGetDropDataScript Supported.
ViewHiliteScript protoTXView does its own scrolling. Note,
however, that the view system does send
this message to protoTXView.

[p. 3-3]
View Slots 3
Some of the standard view slots are used differently for protoTXView, as
shown in Table 4-2.
Other View Features 3
This section describes several characteristics of protoTXViews.
■ No child views are allowed within protoTXViews. If a child is added to a
protoTXView, it will not update correctly, since the protoTXView assumes
it has control of the entire drawing area.
■ No word or text recognition is done in protoTXView views.
■ The drag and drop hooks are all supported. Like editViews,
protoTXViews support the movement of 'text, 'ink, 'picture and
'polygon content; in addition, protoTXViews also 'shape types as well.
The formats of the first four types are the same as for editViews, and are
Table 4-2 Use of standard view system slots in protoTXView
Slot name Use in protoTXView
recConfig Ignored.
_keyboard Ignored.
textFlags Ignored except for the vSingleKeystrokes flag.
viewFont Used to determine the default font in your view. If
this slot is missing, the userFont is used as the
default font.
viewJustify Can be used to specify sibling and parent-relative
alignment, but is not used with the protoTXView
view.
viewFormat Ignored.
viewLineSpacing Ignored.

[p. 3-4]
documented in Newton Programmer’s Guide. The shape format consists of
a shape array or shape frame, which can be drawn with DrawShape. You
can override drag/drop behavior by implementing any of the view
system application-defined methods, including ViewGetDropTypesScript
and ViewGetDropDataScript.
Terminology 3
The word-processing view refers to paragraph settings as a ruler. Each
paragraph has a ruler, which defines its margins, line spacing, justification,
and tab settings.
There are also style runs in word-processing documents. Each style run
specifies font appearance attributes that apply to a range of data in the
document.
Common Parameter Descriptions 3
This section describes the parameter values that are used by a number of the
word-processing view methods.
The Range Frame 3
Several of the word-processing methods use a range parameter to specify a
range of characters in the view.
range A frame with two slots: 'first and 'last. This frame
defines a text range from 'first to 'last, inclusive.
Each slot is required. The value of each slot must be a
positive integer value.

[p. 3-5]
The Font Specification Frame 3
Several of the word-processing methods use a font specification parameter to
specify the font to use for an operation.
fontSpec A font specification, used exactly as for paragraph
views. This can be an integer, frame, or binary object
specification of a font.
The Graphics Specification Frame 3
Several of the word-processing methods use a graphics specification
parameter to specify a shape object to use for an operation.
graphicsSpec A frame with two slots: class 'graphics and 'shape,
which is a shape object as described in Newton
Programmer’s Guide.
The Ruler Information Frame 3
Several of the word-processing methods use a ruler information parameter to
specify style information for a range of characters in the view.
rulerInfo A frame describing the attributes of a ruler. This frame
contains the following slots:
justification Optional. One of the symbols: 'left,
'right, 'center or 'full.
indent Optional. The indentation of the first line
of the paragraph, expressed as an integer
number of pixels measured from the left
edge of the text bounds.
leftMargin Optional. The left margin of the
paragraph, expresses as an integer
number of pixels measured from the left
edge of the text bounds.
rightMargin Optional. The right margin of the
paragraph, expresses as an integer

[p. 3-6]
number of pixels measured from the right
edge of the text bounds.
lineSpacing Optional. The number of lines between
text lines in the paragraph, expressed as
an integer number of lines. A value of 2
indicates double spacing.
tabs Optional. An array of tab frames, as
described in the next section.
Tab Frames 3
Each tab setting in a ruler is specified by a frame with two slots:
kind Required. One of the symbols: 'left, 'right, 'center
or 'decimalPoint.
value The tab value expressed as an integer number of pixels
measured from the left edge of the text bounds.
Initialization 3
This section describes the methods that you can call to set the different
storage and geometry characteristics of your word-processing views. You can
call these from your ViewSetupForm script.
SetStore 3
protoTXView:SetStore(store)
Specifies that the text in your word-processing view is to be stored as a
virtual binary object (VBO). The default is to store the text as a RAM-based
object.
store The store object to contain the text. This is usually the
same as your soup entry’s store.
Storing text as a VBO allows the text to be as large as the amount of free
space on the store. Text is swapped in and out of memory as required.

[p. 3-7]
IMPORTANT
You cannot change the storage-type of your text once your
ViewSetupDoneScript has executed. ◆
SetGeometry 3
protoTXView:SetGeometry(isPaged, width, height, margins)
Changes the geometrical characteristics of the view.
isPaged Required. Specifies whether the text is laid out in many
pages, with text flowing from one page to another, or
bounded by one box. Use true to indicate that the text
is paged, or nil to indicate that all text is contained in
one box. The default value is nil.
A page break inserted into a non-paged view has no
effect. However, the page break will have an effect if the
text is pasted into a paged view.
width Required. The width of the text bounds, or the page
width if isPaged is true. This value is expressed as an
integer number of pixels, and includes the left and right
margins. The default value is the width of the view (as
specified in the viewBounds rectangle).
height Required. The height of the text bounds, or the page
height if isPaged is true. This value is expressed as an
integer number of pixels, and includes the top and
bottom margins. The default value is the width of the
view (as specified in the viewBounds rectangle).
margins Required. A rectangle that specifies the margins of the
page or text box. The rectangle is specified as a frame
with four slots:
top The top edge of the rectangle.
left The left edge of the rectangle.
bottom The bottom edge of the rectangle.
right The right edge of the rectangle.
The default margins is a rectangle in which all four
values are 0.

[p. 3-8]
You can call this method at any time to change the geometrical characteristics
of your word-processing view.
IMPORTANT
You cannot change the isPaged characteristic once the
ViewSetupDoneScript has executed. If you attempt to
change isPaged after that time, the new setting is ignored. ◆
Getting Info 3
This section describes the methods you can use to retrieve information about
the content of a word-processing view.
GetRangeData 3
protoTXView:GetRangeData(range, which)
Returns a certain kind of data (text or styles) for the specified range in a
word-processing view.
range A frame with two slots: 'first and 'last. This frame
defines a text range from 'first to 'last, inclusive.
Each slot is required. The value of each slot must be a
positive integer value.
which Specifies the kind of data to retrieve. You can specify
one of the following values:
'text A string allocated from the NS heap.
'styles An array with two entries for each style
run in the range. The first entry specifies
the number of characters, and the second
is either a fontSpec or a graphicsSpec
frame. The run length is always 1 for
graphicsSpec objects.
See “The Font Specification Frame”
(page 3-5) for a description of fontSpecs
and “The Graphics Specification Frame”

[p. 3-9]
(page 3-5) for a description of
graphicsSpecs.
'rulers An array with two entries for each ruler.
The first entry specifies the number of
characters for the ruler, and the second
contains a rulerInfo frame.
See “The Ruler Information Frame”
(page 3-5) for a description of the
rulerInfo frames.
'all Returns all information in a frame that
contains three slots: 'text, 'styles, and
'rulers.
The GetRangeData methods returns data for a range of text within a
word-processing view.
GetCountCharacters 3
protoTXView:GetCountCharacters()
Returns the number of characters in a word-processing view.
This cannot be called before protoTXView's viewSetupDoneScript gets
called, since the document won't have been initialized yet.
FindString 3
protoTXView:FindString(str, startOffset, options)
Searches for matching text in a word-processing view.
str The string to be searched.
startOffset The offset at which the search should start.
options Must be nil. Currently the search is not case sensitive.
The FindString method searches in a word-processing view for a sequence
of characters that matches str. The search begins at startOffset from the
beginning of the view and continues until a match it made or the end of the
text is reached.

[p. 3-10]
The FindString method returns the offset of the matching string in the view.
If no match is found, FindString returns nil.
GetWordRange 3
protoTXView:GetWordRange(offset)
Returns a range frame that specifies the starting and ending offsets of the
word that follows the specified offset in a word-processing view.
offset The offset from the beginning of the text in the
word-processing view.
The GetWordRange method searches forward in the text to discover the first
character and last character of the word that follows offset. This method
considers a word to consist of alphanumeric characters delimited by white
space (tabs, returns, spaces, and graphic runs). Hyphenated words are
considered single words.
The GetWordRange method returns a range frame, as described in “The
Range Frame” (page 3-4). The GetWordRange method returns nil if it does not
find a word after offset.
CharToPoint 3
protoTXView:CharToPoint(offset)
Returns a frame that specifies the coordinates of the character at the specified
offset in a word-processing view.
offset The offset from the beginning of the text in the
word-processing view.
The CharToPoint method returns a frame with three slots:
x The horizontal coordinate of the top-left
corner of the rectangle enclosing the
character at offset.
y The vertical coordinate of the top-left
corner of the rectangle enclosing the
character at offset.
lineHeight The line height of the line that contains
the character.

[p. 3-11]
The value of each of the slots is in global coordinates, relative to the top-left
of the screen. This means that the y-value can be negative if the view has
been scrolled down.
PointToChar 3
protoTXView:PointToChar(point)
Returns a range frame for the character at the specified point.
point A point frame containing two slots:
x The horizontal coordinate, as a global
coordinate values, relative to the top-left
of the screen.
y The vertical coordinate, as a global
coordinate values, relative to the top-left
of the screen.
The PointToChar method returns a range frame for the character at the
specified point. Range frames are described in “The Range Frame” (page 3-4).
The values of the slots in the returned range frame are as follows:
■ If point is inside of a text run, the 'first and 'last slots will have the
same value.
■ If point is inside of a graphics run, the value of the 'last slot will be 1
greater than the value of the 'first slot.
GetLineRange 3
protoTXView:GetLineRange(offset)
Returns a range frame for the span of the line that contains the specified offset.
offset The offset from the beginning of the text in the
word-processing view.
The GetLineRange method returns a range frame corresponding to the span
of the line that contains offset. The returned range includes the trailing
carriage return if it exists. If the offset is on a carriage return, the range
returned is the one preceding the carriage return and including it. If the
offset is after a carriage return, the next run is returned. Page breaks are
treated the same as carriage returns.

[p. 3-12]
Editing 3
This section describes the methods that you can use to perform editing
operations in your word-processing views. Many of the editing operations
can be undone by the user without any coding effort on your part.
Note that when an editing operation crosses paragraph boundaries, the ruler
of the first paragraph is used.
Cut 3
protoTXView:Cut()
Removes the highlighted range text and copies it to the clipboard.
Copy 3
protoTXView:Copy()
Copies the highlighted range text to the clipboard.
Paste 3
protoTXView:Paste()
Replaces the highlighted range text with the clipboard content.
Clear 3
protoTXView:Clear()
Removes the highlighted range text and any included graphics, styles, and
rulers. The clipboard is not changed.

[p. 3-13]
ChangeRangeRuns 3
protoTXView:ChangeRangeRuns(range, fontSpec, toggleFace, undoable)
Changes the font attributes for a range of text in a word-processing view.
range A range frame defining the text range that you want to
change. See “The Range Frame” (page 3-4).
fontSpec A font specification frame that can contain nil slots. Any
non-nil slots in this frame indicate new text attributes
for the range. Use nil slots to indicate that the
corresponding attribute is not to change. See “The Font
Specification Frame” (page 3-5).
toggleFace If this value is nil, the font face attribute used for all
text in the range is changed to the value of the face slot
in fontSpec, unless the face slot is nil.
If this value is non-nil, the font face used for all text in
the range is toggled: if one of the font face values
specified in the face slot in fontSpec is used across the
entire range, ChangeRangeRuns turns off that attribute.
Otherwise, that attribute is applied to all of the text in
range.
undoable If non-nil, the operation is undoable.
ChangeRangeRulers 3
protoTXView:ChangeRangeRulers(range, ruler, undoable)
Changes the attributes of the rulers in a range of text.
range The rulers in this range are changed. Note that the range
is grown to enclose entire paragraphs.
ruler A rulerInfo frame. Any non-nil slots in this frame
indicate new text attributes for the range. Use nil slots
to indicate that the corresponding attribute is not to
change. See “The Ruler Information Frame” (page 3-5).
undoable If non-nil, the operation is undoable.

[p. 3-14]
Replace 3
protoTXView:Replace(range, data, undoable)
Replaces the data inside of the specified range with the specified data. You
can replace text and/or graphics with this method.
range A range frame defining the text range that you want to
change. See “The Range Frame” (page 3-4).
data A frame describing the new data. This can be a graphics
specification frame, as described in “The Graphics
Specification Frame” (page 3-5). Or data can be a frame
with the following slots:
'text If this slot is nil, style runs are replaced,
but the text remains the same. If non-nil,
this is the new text.
'styles If this slot is nil, the new text uses the
style attributes at the start of the range.
If non-nil, this is an array with two
entries for each style run in the range. The
first entry specifies the number of
characters, and the second is either a
fontSpec or a graphicsSpec frame. The
run length is always 1 for graphicsSpec
objects.
See “The Font Specification Frame”
(page 3-5) for a description of fontSpecs
and “The Graphics Specification Frame”
(page 3-5) for a description of
graphicsSpecs.
undoable If non-nil, the operation is undoable.
The following call to the Replace method changes the first ten characters to
the word “any” using the system font, bold face, point size 9:
myTxView:Replace( {first:0, last:10},
{text:"any", styles: [3, tsSystem+tsSize(10)+tsBold]} );

[p. 3-15]
The following call to the Replace method changes the first ten characters of
the range to a rounded rectangle:
myShape:= makeroundrect(0, 0, 50, 50, 16);
myTxView:Replace({first:0, last:10},
{class: 'graphics, shape: myShape})
ReplaceAll 3
protoTXView:ReplaceAll(str, startOffset, options, data)
Searches the text in the view, starting at the specified startOffset, and replaces
all occurrences of str with data.
str The string to be replaced
startOffset The starting offset of the search in the text.
options Must be nil.
data A frame describing the new data. This can be a graphics
specification frame, as described in “The Graphics
Specification Frame” (page 3-5). Or data can be a frame
with the following slots:
'text If this slot is nil, style runs are replaced,
but the text remains the same. If non-nil,
this is the new text.
'styles If this slot is nil, the new text uses the
style attributes at the start of the range.
If non-nil, this is an array with two
entries for each style run in the range. The
first entry specifies the number of
characters, and the second is either a
fontSpec or a graphicsSpec frame. The
run length is always 1 for graphicsSpec
objects.
See “The Font Specification Frame”
(page 3-5) for a description of fontSpecs
and “The Graphics Specification Frame”

[p. 3-16]
(page 3-5) for a description of
graphicsSpecs.
The ReplaceAll method returns a count of the replacements that it made.
WARNING
This operation can not be undone. ◆
Storage 3
This section describes the methods that you can use to save and retrieve
word-processing documents. What you normally do with these documents is
to put the protoTXView data frame in a soup entry slot and then use the
standard soup methods to store or modify it.
Externalize 3
protoTXView:Externalize()
Returns a reference to an object that contains all of the data for the document,
including the text, style runs, and rulers. The object is allocated from the NS
heap.
Note
The object referenced by this method is intended for use as a
block box, which means that you can only use it for two
purposes: to save it into a soup or as input to the
Internalize method. ◆
Internalize 3
protoTXView:Internalize(object)
Replaces the current content of the view with the data in object.
object A reference to an object, as returned by the
Externalize method.

[p. 3-17]
The Internalize method replaces the contents of a protoTXView view with
the data retrieved by a previous call to the Externalize method and resets
the highlight range to (0,0).
IsModified 3
protoTXView:IsModified()
Returns a non-nil value if the contents of the view have changed since the
last call to Externalize or Internalize.
Note
For improved performance, you should only call the
Externalize method when IsModified returns true. ◆
Scrolling 3
This section describes the methods that you can use for scrolling your
word-processing views.
Note
The protoTXView has built-in automatic scrolling. You
usually only have to call the methods described in this
section if you have scrollers attached to your view. ◆
Scroll 3
protoTXView:Scroll(scrollValues)
Scrolls the content of the view vertically and/or horizontally, as defined in
scrollValues.
scrollValues A frame with 'x and 'y slots. The content is scrolled by
x pixels horizontally and y pixels vertically.
For example, to scroll from page 1 to page 2, use the following:
Scroll({x:0, y:pageHt});

[p. 3-18]
GetScrollValues 3
protoTXView:GetScrollValues()
Returns a frame with 'x and 'y slots containing the current scroll values.
You can use call this method and then use the returned values to position
your the thumbs on your scrollers.
GetTotalHeight 3
protoTXView:GetTotalHeight()
Returns the current total text height. You can use this value to set the
maximum value of a vertical scroller.
If the view is non-paged, GetTotalHeight returns the height of the entire
view, as set with the SetGeometry method. If the view is paged,
GetTotalHeight returns the height of the entire view (as specified in
SetGeometry) multiplied by the total number of pages.
GetTotalWidth 3
protoTXView:GetTotalWidth()
Returns the current total text width. You can use this value to set the
maximum value of a horizontal scroller.
The GetTotalWidth method returns the width of the view, as set with the
SetGeometry method.
GetScrollableRect 3
protoTXView:GetScrollableRect()
Returns a rectangle frame describing the global coordinates of the rectangle
in which text is displayed. This is normally equal to the view bounds minus
the ruler area. The returned frame has four slots: 'top, 'left, 'bottom, and
'right.

[p. 3-19]
ViewUpdateScrollersScript 3
protoTXView:ViewUpdateScrollersScript(updateMaxVal, scrolled)
Is called to notify you that the scrollers need to be updated.
updateMaxVal A Boolean value indicating whether you need to update
the maximum value of the vertical scroller.
scrolled A Boolean value indicating whether you need to update
the scroller thumb values (of both the horizontal and
vertical scroller).
Highlighting 3
This section describes the methods that you can use to work with the
currently highlighted (selected) range of text in your word-processing view.
Note that protoTXView does not support discontinous highlights.
If there is currently an insertion point, the highlight range has a length of 0.
GetHiliteRange 3
protoTXView:GetHiliteRange()
Returns a range frame describing the current highlight range. Range frames
are described in “The Range Frame” (page 3-4).
SetHiliteRange 3
protoTXView:SetHiliteRange(newRange, showHilite, setKeyView)
Changes the current highlight range to newRange.
newRange A range frame that specifies the new highlight range.
Range frames are described in “The Range Frame”
(page 3-4).
showHilite A Boolean value. If this is true, the content of the view
is scrolled as necessary to display the new range. If the

[p. 3-20]
range is larger than the screen, the start of the range is
displayed.
setKeyView A Boolean value. If this is true, the view becomes the
current key view, which activates the view for keyboard
input. If this is nil, the highight range is shown as an
inactive selection.
GetContinuousRun 3
protoTXView:GetContinuousRun()
Returns a frame that specifies the style run containing the current highlight
range.
If the current highlight range contains only one graphics object,
GetContinuousRun returns a graphics specification frame, as described in
“The Graphics Specification Frame” (page 3-5) .
Otherwise, GetContinuousRun returns a font specification frame, as
described in “The Font Specification Frame” (page 3-5). Any non-nil values
in the font specification frame indicate values that are continous for the
highlight range.
Note
You can use this method to check the appropriate items in
the style menu(s). ◆
Ruler User Interface 3
This section describes the methods you can use to work with the ruler user
interface that is built into protoTXView. When the ruler is displayed, it
always appears at the top of the view, as shown in Figure 4-1.

[p. 3-21]
Figure 4-1 The displayed ruler
Whether or not the ruler is shown affects the values returned by the
GetTextViewRect method, since the operational area for text editing is
smaller if the ruler takes up space.
ShowRuler 3
protoTXView:ShowRuler(rulerSettings)
Shows the ruler if it is not currently shown. The ruler is hidden by default.
rulerSettings A frame with one slot, 'type. The value of this slot can
be either 'metric or 'inches. If this parameter is nil,
'inches is used.
HideRuler 3
protoTXView:HideRuler()
Hides the ruler if it is currently shown.
IsRulerShown 3
protoTXView:IsRulerShown()
Returns nil if the ruler is currently hidden, non-nil if the ruler is currently
visible.

[p. 3-22]
UpdateRulerInfo 3
protoTXView:UpdateRulerInfo(rulerSettings)
Changes the ruler display settings and updates the ruler display.
rulerSettings A frame with one slot, 'type. The value of this slot can
be either 'metric or 'inches.
Pages 3
This section describes the methods you can use to work with pages in your
word-processing view.
GetCountPages 3
protoTXView:GetCountPages()
Returns the number of pages. GetCountPages returns 0 if the view is not
using a paged layout.
InsertPageBreak 3
protoTXView:InsertPageBreak(range)
Replaces the text inside of the specified range with a page break.
range A range frame, as described in “The Range Frame”
(page 3-4).
The page break is a real character with character code $\u000A. This
character can be copied, pasted, and searched for (with the FindString
method).
Printing 3
This section describes the SetDrawOrigin method, which you can use to
reconfigure your view for printing.

[p. 3-23]
fferent methods that support printing. You can call SetGeometry to
reconfigure your view when printing, but it's nicer to keep the current
margin settings so the view stays WYSIWYG.
SetDrawOrigin 3
protoTXView:SetDrawOrigin(origin):
Reconfigures a view for printing.
origin A point frame with the following two slots:
x The horizontal margin, in pixels.
y The vertical margin, in pixels.
For paged layouts, the margins are used for each page. The default margin is
(0, 0).
Note
You can call SetGeometry to reconfigure your view for
printing; however, doing so changes your margin settings. If
you use SetDrawOrigin, your margin settings are not
affected. ◆
For example, to print the page number n for a view with page height h
(including margins) in your PrintNextPageScript, you can call
SetDrawOrigin as follows and the draw the view:
SetDrawOrigin( {x:0, y:n*h} )
protoTXViewFinder 3
This section describes the methods of protoTXViewFinder. You can use the
protoTXViewFinder to search a protoTXView document in a soup without
incurring the overhead of creating a word-processing view. This proto allows
you to search the data returned by the Externalize method of protoTXView.

[p. 3-24]
Note
At this time, you cannot use NTK to create a
protoTXViewFinder; instead, you can create an instance of
this proto with the following call:
txFinder := {_proto:@827};
◆
FindString 3
protoTXViewFinder:FindString(object, str, startOffset, options)
Searches for matching text in the data object returned by a call to the
protoTXView:Externalize method.
object A data object returned from the Externalize method.
str The string to be searched.
startOffset The offset at which the search should start.
options Must be nil. Currently the search is not case sensitive.
The FindString method searches in a word-processing view for a sequence
of characters that matches str. The search begins at startOffset from the
beginning of the view and continues until a match it made or the end of the
text is reached.
The FindString method returns the offset of the matching string in the view.
If no match is found, FindString returns nil.
Note
This method is the same as the protoTXView:FindString
method, except that the protoTXViewFinder version has an
additional parameter: object. ◆
GetCountCharacters 3
protoTXViewFinder:GetCountCharacters()
Returns the total number of characters.

[p. 3-25]
IMPORTANT
You must call the protoTXViewFinder:FindString method
before calling protoTXViewFinder:GetCountCharacters. ◆
GetRangeText 3
protoTXViewFinder:GetRangeText(range)
Returns a string containing the characters in range.
range A range frame, as described in “The Range Frame”
(page 3-4).
IMPORTANT
You must call the protoTXViewFinder:FindString method
before calling protoTXViewFinder:GetRangeText. ◆

[p. 3-26]
