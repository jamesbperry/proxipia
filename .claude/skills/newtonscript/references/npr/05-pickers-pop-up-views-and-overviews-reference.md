# Newton Programmer's Reference 2.0, Chapter 5: Pickers, Pop-up Views, and Overviews Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 5-1]
Data Structures
        The protoListPicker uses a specialized data structure called a name
        reference and also has an array of column specification frames.

        Name References
        A name reference is a wrapper for a soup entry. A name reference has the
        following structure:

        local aNameRef := {
           class: dataClass, usually a subclass of 'nameRef
           _unselected: true or nil,
           <application defined slots>,
        };

[p. 5-2]
Slot descriptions
class                 A symbol specifying a registered data definition that
                      can interpret the name reference. This is usually just
                      'nameRef or a subclass of a name reference.
_unselected           A Boolean that determines whether an item is displayed
                      as selected (in other words, checked) or not. By default,
                      adding a name reference to the array of selections
                      causes the name reference to be displayed as selected.
                      However, if this slot is present and non-nil, the name
                      reference is displayed with its checkbox unchecked.
                      This slot is useful if items are displayed for which no
                      entry exists in the soup, and which should not be
                      selected. For example, the system uses this slot when
                      there are several possible locations for a meeting but
                      only one can be chosen (singleSelect is true), and
                      an item must be added to the list for each person
                      attending the meeting. See the description of the
                      selected slot in the description of
                      protoPeoplePicker for more details.
Name references also have several global functions:
■   The IsNameRef function determines whether a given item is a name
    reference.
■   The AliasFromObj function returns an entry alias for an object.
■   The EntryFromObj function returns the entry.
■   The ObjEntryClass function returns the class of an entry (returned by
    the EntryFromObj function).
All these functions can be passed an alias, an entry, or a name reference. (If
you pass any other type of object, the result is nil.)
To make a name reference, you can use the MakeNameRef method, as shown
in the following example:

pickerDef.MakeNameRef := func(item, dataClass) begin
  local nameRef:= :MakeCanonicalNameRef(item,dataClass);

[p. 5-3]
if IsFrame(item) AND IsArray(nameRef.otherPrices) then
      Sort(nameRef.otherPrices, '|<|, nil);
nameRef;
end;

Column Specifications
A picker list for a protoListPicker is defined by an array of column
specifications; each specification is a frame with the following slots.

Slot descriptions
tapWidth              Required. An integer that specifies the width of the
                      column. If this value is zero or negative, it’s interpreted
                      as a distance from the right margin of the view; if
                      positive, it’s considered a true width.
fieldPath             Required. A symbol uniquely identifying the field that
                      should be displayed in this column. This list picker uses
                      this symbol to retrieve the data, and (in most cases,
                      including the default case) is the actual path in the entry
                      to the data field desired. However, it is possible to use
                      the symbol purely as a marker—for example if the
                      particular data required is a calculated aggregate of a
                      number of data fields—as long as all the routines in the
                      data definition that use this symbol are overridden to
                      recognize this usage.
optional              Optional. This slot tells the list picker that the contents
                      of this field must be non-nil before the item may be
                      selected. If optional is not set and the data specified
                      by the fieldPath is nil, when an attempt to select the
                      item is detected, the user is given the opportunity to fill
                      in this field.

[p. 5-4]
General Pickers
        This section describes general-purpose pickers and pop-up views.

        protoPopupButton
        This proto is a text button that displays a picker when tapped. The button is
        highlighted while the picker is open. The picker appears to the right of the
        button if there’s room; otherwise it appears to the left or slightly overlapping
        the button.
        Figure 5-1 illustrates a pop-up button, without and with a picker.

        Figure 5-1          Pop-up button and picker

        The ViewClickScript method is used internally in the
        protoPopupButton and should not be overridden.
        The protoPopupButton uses protoTextButton as its proto;
        protoTextButton is based on a view of the clTextView class.

        Slot descriptions
        viewFlags                 The default is vVisible + vReadOnly +
                                  vClickable.

[p. 5-5]
viewBounds            Set to the size and location where you want the button
                      to appear. If you do not set this slot, the button appears
                      seven pixels to the right of its sibling. It is designed to
                      be placed next to another button—in the status bar, for
                      example.
viewJustify           Optional. The default setting is vjSiblingRightH +
                      vjCenterH + vjCenterV + oneLineOnly.
text                  A string that is the text inside the button.
popup                 An array of items to be displayed in the picker list. See
                      “Specifying the List of Items for a Popup” (page 6-37) in
                      Newton Programmer’s Guide for more information.

ButtonClickScript
picker:ButtonClickScript()
This method is called when the button is tapped. You can use this method if
you want to construct the popup array dynamically. After setting the value
of the popup slot, call the inherited buttonClickScript to preserve the
pop-up behavior of the view. For example,
inherited:buttonClickScript().

PickActionScript
picker:PickActionScript(index)
This method is called when an item is selected from the picker list.
index                 The index of the item that was chosen from the popup
                      array.
If you don’t supply this method, the button is simply unhighlighted. If you
do supply this method, call the inherited method to unhighlight the button.
For example, inherited:PickActionScript(index).
If no item is selected because the user taps outside the list, the
PickCancelledScript method is called instead.

[p. 5-6]
PickCancelledScript
picker:PickCancelledScript()
This method is called if the picker is cancelled by a tap outside it. If you
don’t supply this method, the button is unhighlighted. If you do supply this
method, call the inherited method to unhighlight the button. For example,
inherited:PickCancelledScript().

protoPopInPlace
This proto is a text button that displays a picker when it is tapped. When an
item is chosen from the picker, the text of the chosen item appears in the
button. Figure 5-2 shows an example of a protoPopInPlace text button.

Figure 5-2          A protoPopInPlace text button

Note that the ViewSetupFormScript is called multiple times; use the
ViewSetupDoneScript to provide the initial text.
Also note that the ViewClickScript and ButtonClickScript methods
are used internally; if you need to use one of these methods, be sure to call
the inherited method.
The protoPopInPlace proto uses the protoTextButton as its proto;
protoTextButton is based on a view of the clTextView class.

[p. 5-7]
Slot descriptions
viewBounds            Set to the size and location where you want the button
                      to appear. Note that the right bounds value is set
                      automatically, based on the length of the text.
viewFlags             The default is vVisible + vReadOnly +
                      vClickable.
viewJustify           Optional. The default setting is vjCenterH +
                      vjCenterV + noLineLimits.
text                  A string that is the text inside the button. This string
                      must not begin with a space. Note that this string will
                      be modified.
popup                 An array of items to be displayed in the picker list. See
                      “Specifying the List of Items for a Popup” (page 6-37) in
                      Newton Programmer’s Guide for more information.

PickActionScript
picker:PickActionScript(index)
This method is called when an item is selected from the picker list.
index                 The index of the item that was chosen from the popup
                      array.
If you don’t supply this method, the button is unhighlighted. If you do
supply this method, call the inherited method to unhighlight the button. For
example, inherited:PickActionScript(indes).
If no item is selected because the user taps outside the list, the
PickCancelledScript method is called instead.

PickCancelledScript
picker:PickCancelledScript()
This method is called if the picker is cancelled by a tap outside it. If you
don’t supply this method, the button is unhighlighted. If you do supply this
method, call the inherited method to unhighlight the button. For example,
inherited:PickCancelledScript().

[p. 5-8]
protoLabelPicker
This proto is a label that displays a picker when it is tapped. The picker list
can consist of simple strings, icons with strings, bit maps, or a
two-dimensional grid (see “Specifying the List of Items for a Popup”
(page 6-37) in Newton Programmer’s Guide). If the items are simple strings, the
currently selected item is shown with a check mark next to it. The user can
select a different item from the picker and that choice appears next to the
label. Figure 5-3 shows an example.

Figure 5-3          A ProtoLabelPicker

The following methods are defined internally: ViewSetupFormScript,
ViewHiliteScript, ViewClickScript, PickActionScript, and
PickCancelledScript. If you need to use one of these methods, be sure
to call the inherited method also (for example,

[p. 5-9]
inherited:ViewSetupFormScript()), otherwise the proto may not
work as expected.
Note that inking is automatically turned off when the view based on this
proto is tapped.
The protoLabelPicker uses protoStaticText as its proto;
protoStaticText is based on a view of the clParagraphView class. The
protoLabelPicker itself implements the label portion of the proto. It has
one child view, also a protoStaticText view, that implements the text
value portion of the proto. This child view is named entryLine.
Here is an example of a template using protoLabelPicker:

myPicker := {...
_proto: protoLabelPicker,
viewBounds: RelBounds(10, 60, screenWidth-100, 16),
text: "Folder or file:",
lastchoice: nil,
labelCommands: [
   {item:"Serendipity", icon:folder, indent:25},
   {item:"Surreptitious", icon:folder},
   'pickSeparator,
   {item:"Subterranean", icon:doc},
   {item:"Sunny", icon:doc},
   {item:"Surly", icon:doc} ],

textSetup: func()
   lastChoice.item, // retrieve the last choice

iconSetup: func()
   lastChoice.icon,

LabelActionScript: func(index)
   lastchoice:=labelCommands[index].item,//store choice
...}

[p. 5-10]
Slot descriptions
viewBounds     Set to the size and location where you want the label
               with its item to appear. Note that if you use horizontal
               sibling-relative justification, you normally would
               specify relative values for the left and right bounds. For
               this proto, however, you must specify left and right
               bounds values whose difference equals the actual view
               width. The bounds values are used to calculate the
               width of the view that holds the text item.
text           A string that is the text label. The label is drawn with a
               diamond to its left, to indicate to the user that this is a
               picker.
labelCommands An array of items that are the choices to be displayed in
               the picker. You can specify an array of strings, or you
               can specify an array of frames if you want the list items
               to appear as icons with strings. In the latter case, each
               frame represents one list item. See “Specifying the List
               of Items for a Popup” (page 6-37) in Newton
               Programmer’s Guide for more information on specifying
               this list.
               When labelCommands is an array of frames, you may
               want to provide the methods TextSetup and
               IconSetup. If labelCommands is an array of strings,
               you need only provide TextSetup.
               To include a thin gray separator line, specify the symbol
               'pickSeparator. For a thicker black line, specify the
               symbol 'pickSolidSeparator.
iconBounds     Optional. Provide this bounds frame if you want the
               icon to appear next to the chosen item when the picker
               is not popped up (as in Figure 5-3). Specify the bounds
               of the largest icon in the list.
iconIndent     Optional. The distance between the icon and the text
               when an icon/string item is shown next to the label. If
               you don’t specify this slot, the default is 3 pixels.
checkCurrentItem
               Optional. If non-nil, the currently selected item in the
               list, if there is one, is marked with a check mark to its

[p. 5-11]
left. If nil, check marks are not shown. Note that check
               marks are not shown for list items that are icons with
               strings.
indent         Optional. The distance, in pixels, to indent the picker
               from the beginning of the line (the beginning of the text
               label). If you don’t include this slot, the picker is placed
               6 pixels to the right of the text label by default.
textIndent     The distance from the left side of the view to the text in
               the picker list. This is set in the
               ViewSetupChildrenScript method of the proto.
viewFont       Optional. The font for the text label. The default is
               ROM_fontSystem9Bold.
entryLine.viewFont
               Optional. This is the viewFont slot in the entryLine
               child of the protoLabelPicker. It sets the font for the
               text field to the right of the label. The default font is
               editFont10. This value is valid only at runtime, so if
               you want to change it, you need to do so in the
               ViewSetupFormScript.

LabelActionScript
picker:LabelActionScript(index)
When the user chooses an item from the picker, the new item is displayed
next to the label and this method is called to allow additional processing.
index                 The index of the item that was chosen from the
                      labelCommands array.

TextSetup
picker:TextSetup()
This method is called to get the initial choice that should be shown next to
the label when the view is being created. This method is passed no
parameters and must return a text string (not a frame). It you don’t include
this method, the first item from the labelCommands array is used as the
initial item.

[p. 5-12]
IconSetup
picker:IconSetup()
This method is called to get the initial icon to display next to the label when
the view is being created. This method is passed no parameters and must
return an icon (not a frame). It you don’t include this method, the icon
associated with the first item from the labelCommands array is displayed.

TextChanged
picker:TextChanged()
This method is called whenever the value of the item is changed. If you don’t
supply this method, no default action occurs.

UpdateText
picker:UpdateText(newItem)
You can call this method to programmatically change the value of the text
item. Note that you don’t normally need to call this method; the text item is
updated automatically when the user makes a selection from the picker.
newItem               A string that is the new value for the text item.

UpdateIcon
picker:UpdateIcon(newIcon)
You can call this method to programmatically change the icon. Note that you
don’t normally need to call this method; the icon is updated automatically
when the user makes a selection from the picker.
newIcon               A bitmap for the new icon.

PickerSetup
picker:PickerSetup()
This method is called when the user taps the label; it gives you a chance to
do your own processing, including setting up the labelCommands array.

[p. 5-13]
This method should return non-nil if you want the default action to occur;
that is, for the picker to pop up. If you return nil, the picker is not popped
up. You must use this method or something else on your own. If you omit
this method, non-nil is returned and the default action occurs.

PopIt
picker:PopIt(position)
You can send this message to programmatically pop up the picker.
position              The horizontal position of the picker; you should pass
                      (indent-2) for this parameter.

protoPicker
The picker is a list of items (simple strings, bitmaps, two-dimensional grids,
icons with strings, and separator lines) from which the user can choose one
item by tapping it. Figure 5-4 illustrates different kinds of objects displayed
in a picker.

[p. 5-14]
Figure 5-4          Selection of items to choose

The ViewSetupDoneScript method is defined internally. If you need to
use this method, be sure to call the inherited method also (for example,
inherited:?ViewSetupDoneScript()), otherwise the proto may not
work as expected.
The protoPicker is based on a view of the clPickView class.
Here is an example of a template using protoPicker:

picker := {...
   _proto: protoPicker,
   bounds: {left:34, top:66, right:96, bottom:96},
   viewFlags: vFloating+vReadOnly+vClickable,
   viewFormat: vfPen(2)+vfRound(4)+vfFrameBlack+
               vfFillWhite,
   pickItems: ["one",
      "two",
      'pickseparator,

[p. 5-15]
"three",
      'picksolidseparator,
      {bits:punctpict.bits, bounds:punctpict.bounds,
         width:3,height:3,cellFrame:1,outerFrame:2},
      'picksolidSeparator,
      {item:"four", icon:icon1, indent:15},
      {item:"five", icon:icon2},
      {item:keys}],
   PickActionScript: func(item)
      begin ...end,
   PickCancelledScript: func()
      Print("PickCancelledScript");
...}

Slot descriptions
bounds                Must contain a viewBounds-like frame specifying a
                      rectangle. The picker view is created so that one of its
                      corners corresponds to one of the corners of the
                      rectangle you specify. However, the system figures out
                      exactly where to position the view, depending on how
                      large it is and how much space is available around it.
                      For example, it would normally be positioned so that its
                      top-left corner corresponds to the top-left corner of the
                      rectangle you specify. However, if you specify a location
                      in the lower-right corner of the screen, where there
                      won’t be enough room for the picker, it will be
                      positioned with its lower-right corner corresponding to
                      the lower-right corner of the rectangle you specify.
                      Generally, a picker view appears as a result of tapping a
                      button, word, or some other visible element. In most
                      cases, simply specify the viewBounds slot of that
                      element as the value of the bounds slot.
viewBounds            This slot is ignored. Any value you place here is
                      overwritten by the system, which calculates the value of
                      this slot when the view is opened. The bounds slot
                      controls the position of the view. The size of the view is

[p. 5-16]
determined by the width of the widest item and the
                total height of all items.
viewFlags       The default is vFloating + vReadOnly +
                vClickable.
viewFormat      Optional. The default setting is vfFrameBlack +
                vfPen(2) + vfRound(4).
viewJustify     Optional. The default setting is vjCenterH +
                vjCenterV.
viewFont        Optional. The default font for text items in the list is
                ROM_fontSystem10Bold.
viewEffect      Optional. The default view effect is fxPopDownEffect.
pickItems       An array of items to be displayed in the picker list.
                There are many options, as described in “Specifying the
                List of Items for a Popup” (page 6-37) in Newton
                Programmer’s Guide.
pickTextItemHeight
                Optional. The height in pixels that should be reserved
                for each text item in the picker list. Note that each text
                item may actually occupy a height that is less than this
                amount. In this case, the item is vertically centered
                within the space. The default setting is 13 pixels.
pickLeftMargin Optional. The margin of blank space, in pixels, between
                the list entries and the view boundary on the left side.
                The default is 4.
pickRightMargin
                Optional. The margin of blank space, in pixels, between
                the list entries and the view boundary on the right side.
                The default is 5.
pickTopMargin Optional. The margin of blank space, in pixels, above
                each bitmap item in the list. The default is 2.
pickBottomMargin
                Optional. The margin of blank space, in pixels, below
                each bitmap item in the list. The default is 2.
pickAutoClose Optional. If the value of this slot is non-nil (the
                default), the picker is automatically hidden after the
                user selects an item by tapping it. If this slot is nil, the

[p. 5-17]
picker is not hidden after a selection is made. If you
                want to hide the view in this case, you must explicitly
                send it the Hide message. Regardless of the setting of
                this slot, the picker is automatically closed if the user
                cancels the list by clicking outside it.
pickItemsMarkable
                Optional. If the value of this slot is non-nil, space for
                marks is reserved at the left side of the list. If this slot is
                nil (the default), no space for marks is reserved. Note
                that space is reserved for marks if any of the list items
                has a mark specified, regardless of the setting of this slot.
pickMarkWidth Optional. The number of pixels of space to reserve for
                marks at the left side of the list. If you don’t specify this
                value and marks are used, the space defaults to 10
                pixels. All items are indented this amount.
callbackContext
                Optional. The view containing the PickActionScript
                and PickCancelledScript methods. If this slot is
                omitted, the picker view looks in itself for these
                methods.

PickActionScript
picker:PickActionScript(itemPicked)
This method is called when an item is selected from the picker list. If you
don’t supply this method, there is no default action. If no item is selected
because the user taps outside the list, the PickCancelledScript method
is called instead. Note that the PickActionScript method can be in the
picker view itself or in a different view. If this method is in a different view,
that view should be stored in the callbackContext slot.
itemPicked            For a simple list, an integer that is the index of the
                      selected item in the pickItems array is passed as a
                      parameter to this method. For two-dimensional grids, a
                      frame with three slots:
                      index          The index of the grid item in the
                                     pickItems array.

[p. 5-18]
x              The column index (zero-based) of the
                                     selected cell in the grid.
                      y              The row index (zero-based) of the selected
                                     cell in the grid.

PickCancelledScript
picker:PickCancelledScript()
This method is called if the picker is cancelled by a tap outside it and
pickAutoClose is set to non-nil. If you don’t supply this method, there is
no default action. Note that the PickCancelledScript method can be in
the picker view itself or in a different view. If this method is in a different
view, that view should be stored in the callbackContext slot.

SetItemMark
picker:SetItemMark(index, mark)
You can call this method to set the mark character for an item in the list.
index                 The integer index of the item whose mark you want to
                      set.
mark                  The character you want to set as the mark. Do not
                      specify a string; you must specify a character (for
                      example, $>). To set no mark for an item, specify nil
                      for the character.

GetItemMark
picker:GetItemMark(index)
You can call this method to get the mark character for an item in the list. This
method returns the character, or nil if the item has no mark character set.
index                 The index of the item whose mark you want to get.

[p. 5-19]
protoGeneralPopup
This proto provides a way to display a pop-up view that has a close box. You
add your own custom children that also appear in the view. The pop-up
view goes away (cancels) if a user taps outside of or taps the close box.
The protoGeneralPopup must have a viewBounds frame that is set to 0
width and 0 height. In addition, the protoGeneralPopup can have an
Affirmative method that’s called if the pop-up view is closed but not
cancelled. The script takes no arguments.
Figure 5-5 shows an example of protoGeneralPopup. Notice that the close
box is included by protoGeneralPopup.
ViewQuitScript is called by protoGeneralPopup and you should not
override it.

Figure 5-5          Example of a pop-up view with a close box

Slot descriptions
viewFlags                 The default value is vClickable + vFloating +
                          vClipping.

[p. 5-20]
cancelled             Don’t modify this slot. A Boolean indicating whether
                      the user has cancelled the pop-up view; the default
                      value is non-nil.
context               Don’t modify this slot. The callback context. You do not
                      need to change this slot; instead let inherited?:New
                      handle the call back.

Affirmative
popup:Affirmative()
This method is called when the user closes the pop-up view without
cancelling it, that is, using the close box, which accepts the changes.

New
popup:New(bbox, callbackContext)
You call this method to open the pop-up view.
bbox                  A bounding box for the pop-up view. This box is only
                      suggested; generally, you would use :GlobalBox().
callbackContext       The name of the view to which callback messages
                      should be sent. Specify self if you define these
                      methods in the initiating pop-up view.

PickCancelledScript
callbackContext:PickCancelledScript()
This method is called if the pop-up view is cancelled by tapping outside it.
Take care when accessing your data.

protoTextList
This proto creates a scrollable list of items from which the user can choose
one or more items by tapping. The selected items are highlighted in the list.
The user scrolls the list by tapping the optional scroll arrows or tapping and
dragging the pen either above or below the list.

[p. 5-21]
You can specify an array of strings as shown in Figure 5-6.

Figure 5-6          Scrollable list of items

Alternatively, you can specify an array of shapes that include both shapes
and text as shown in Figure 5-7.

Figure 5-7          Scrollable list of shapes and text

The following methods are defined internally: ViewClickScript,
ViewSetupChildrenScript, ViewScrollDownScript,
ViewScrollUpScript, DoScrollScript, HiliteLine, DrawHilite,
SetChild, GetTotalLines, GetVisibleLines, GetViewHeight,
GetViewWidth, GetLineHeight, ShowScrollers, SetViewHeight,

[p. 5-22]
SetupList, InvertLine, and ButtonClickScript. If you need to use
one of these methods, be sure to call the inherited method (for example,
inherited:?ViewClickScript()) to retain full functionality.
The protoTextList is based on a view of the clView class. The
protoTextList has a single child view (or more if scrollers are on), based
on a view of the clTextView class (or clPictureView if shapes are
shown), that displays the items in the list.
You can add or remove items from the list during run time by adding or
removing items from the listItems array and then sending the view the
SetupList and RedoChildren messages, in that order.

Slot descriptions
viewBounds            Set to the size and location where you want the list to
                      appear. The value you set for the bottom bound is
                      ignored. The bottom bound setting is calculated based
                      on viewLines and viewFont unless viewLines is 0.
viewFont              Optional. The default font is ROM_fontSystem9.
viewFormat            Optional. The default setting is vfFillWhite +
                      vfFrameBlack + vfPen(1).
viewLines             The number of lines to show in the list. This controls the
                      height of the list view. If you don’t specify viewLines,
                      or if you specify 0, the number of lines that will fit in the
                      bounds rectangle are calculated for you.
selection             Optional. This slot controls what is highlighted when
                      the list is first displayed. On input, if you set selection
                      to nil or -1, nothing is highlighted. You can set
                      selection to the index of an item in the listItems
                      array to highlight that item. The default setting is zero,
                      highlighting the first item. On output, and while the
                      protoTextList is displayed, selection contains the
                      current selection. If the user doesn’t select anything,
                      selection is left as whatever the default was.
selectedItems         Optional. An array of selected items if multiple selection
                      is enabled. Also contains the selected items when the
                      user finishes making the selection.

[p. 5-23]
listItems      An array of strings or an array of shapes that are the list
               items. Each item in the array corresponds to one line in
               the list. If you specify an array of shapes, each shape
               must be the same size. For shapes, the size of the
               selection highlight is based on the height of the shape.
               For text, the size of the selection highlight is based on
               the line height of the text. See “Specifying the List of
               Items for a Popup” (page 6-37) in Newton Programmer’s
               Guide for more information.
lineHeight     The height of each line in pixels. Set by setupList.
isShapeList    Optional. Default is nil. Set to non-nil if using picts
               instead of text.
useMultipleSelections
               Optional. Default is nil. Set to non-nil to allow
               multiple selections.
useScrollers   Optional. Default is nil. Set to non-nil to include
               scrollers.
scrollAmounts If useScrollers is non-nil, you can specify an array
               of three integers representing lines, pages, and
               double-clicks. Default is nil.
The protoTextList scrolls using the SetOrigin method. Therefore, the
slot viewOriginY contains the number of pixels the view is scrolled (and
viewOriginY DIV lineHeight specifies the line number of the top
displayed line). In addition, the DoScrollScript method scrolls the list by
a specified offset.

DoScrollScript
list:DoScrollScript(offset)
This method scrolls the list by the specified offset.
offset                The offset, in pixels, by which to scroll.

[p. 5-24]
ViewSetupFormScript
list:ViewSetupFormScript()
In this method, you must do two things: set the value of the listItems slot
and call the internal method SetupList.

ButtonClickScript
list:ButtonClickScript(index)
This method is called after the pen is placed down and then lifted within the
list. It is not called if the pen is lifted outside the bounds of the list.
index                     The index of the selected item in the listItems array.
Note that the selected item is kept in the selection slot. If
multipleSelection is enabled, the selected items are stored in the
selectedItems slot. In that case, you may not need to supply a
ButtonClickScript.

protoTable
This proto is used to create a simple one-column table of text. Each of the
table items can be selected (highlighted) by tapping it. Figure 5-8 shows an
example:

Figure 5-8          One-column table of text

[p. 5-25]
The following methods are defined internally:
ViewSetupChildrenScript, ViewScrollDownScript,
ViewScrollUpScript, and UpdateSelection. If you need to use one of
these methods, be sure to call the inherited method also (for example,
inherited:?ViewSetupChildrenScript()), otherwise the proto may
not work as expected.
The protoTable includes ViewScrollUpScript and
ViewScrollDownScript methods to handle scrolling. However, a view
based on protoTable won’t receive these system messages directly. To
support scrolling, your application base view (which typically receives these
messages from the system) should pass them along to the protoTable view.

Slot descriptions
viewBounds     Set to the size and location where you want the table to
               appear.
def            The table definition frame. Initially, you should set this
               to protoTableDef, which is the proto frame. Then in
               the ViewSetupFormScript method, you can change
               individual items. An example of the protoTableDef
               frame is shown in “protoTableDef” (page 5-27).
scrollAmount   Optional. The table scrolls one row at a time when the
               user taps a scroll button. If you want it to scroll more
               rows at a time, specify the number of rows here.
viewFormat     Optional. The default setting is vfFillWhite +
               vfPen(1) + vfFrameBlack.
currentSelection
               Contains a string that is the text of the currently selected
               cell. If multiple selections are allowed, this string is the
               text of the last cell selected.
selectedCells An array of indexes of selected cells. These are indexes
               into the def.tabValues array.
declareSelf    Do not change. This slot is set by default to 'base. This
               symbol identifies the view for scrolling and other
               internal purposes.

[p. 5-26]
ViewSetupFormScript
table:ViewSetupFormScript()
Use this method to clone the table definition frame, def, if you want to
change any of the values in the frame at run time.
For example:

ViewSetupFormScript: func()
   begin
   def := Clone (def);
   def.tabValues := ["foo", "bar", "baz", "qux", "4",
                      "5", "6", "7", "8", "9"];
   // tabWidths must be =< the view width-2
   def.tabWidths := self; LocalBox() .right -2;
   def.tabDown := 10;
   end,

SelectThisCell
table:SelectThisCell(cell)
This method is defined internally and is called when the user taps a cell in
the table. If you want to be notified whenever the user taps a cell, you can
override this method. However, you must call the inherited method before
doing anything else in your own method. For example:

selectThisCell: func(viewTapped)
   begin
   // first you MUST call the inherited method
   inherited:selectThisCell(viewTapped);
   // here you can do your own things
   ...
   end,

cell                  The child view representing the cell that was tapped.

[p. 5-27]
protoTableDef
This proto defines the format of the table. You use it by setting the
protoTable slot def to protoTableDef. You change individual items in
the ViewSetupFormScript method. See protoTable for details.
Here is an example of protoTableDef:

protoTableDef := {
tabAcross: 1,
tabDown: 0,
tabWidths: 50,
tabHeights: 0,
tabProtos: protoTableEntry,
tabValues: nil,
tabValueSlot: 'text,
tabSetup: func(childView, hIndex, vIndex)
   begin
   childView.hIndex := hIndex - 1;// Save for selection
   childView.vIndex := vIndex - 1;
   end,
tabUniqueSelection: true, //use false for mult. selection
indentX: 2,
}

Slot descriptions
tabAcross             The number of columns in the table. This must be set to
                      one (1). Multicolumn tables are not supported by
                      protoTable.
tabDown               The number of rows in the table.
tabWidths             An integer giving the width of the single table column,
                      in pixels.
tabHeights            An integer giving the height of a row, in pixels (constant
                      for all rows).

[p. 5-28]
tabProtos      Each row in the table is child view of the table. This slot
               holds either a reference to a template used to create the
               child views, or an array of references to templates. For
               the slots for the default, see “protoTableEntry”
               (page 5-29).
tabValues      A value used as the value of each child view.
               Alternately, an array of values mapped to table cells.
tabValueSlot   A symbol naming the slot in each child view where that
               child’s view value (specified in tabValues) is stored.
               (Remember to quote the symbol, as in, 'text.) For
               example, if the table consists of child views based on the
               clParagraphView class (the default), you would
               specify 'text for this slot, since the value of a
               clParagraphView is stored in its text slot.
tabUniqueSelection
               A Boolean value. Set to non-nil to select only a single
               cell. Set to nil to select multiple cells.
indentX        Reserved for internal use. Do not change.

IMPORTANT
If you allow multiple cell selection, your program will fail
unless you ensure that the selectedCells slot is in RAM,
since the proto attempts to add to this array. To make sure
the slot is in RAM, use the following code in the
ViewSetupFormScript method:
self.selectedCells:=Clone(selectedCells); ▲

TabSetup
table:TabSetup(view, column, row)
This method is called before each of the child views is instantiated. It allows
you to do special initialization operations to each child view before it is
instantiated. If you choose to override this method, call the inherited method
also: inherited:?TabSetup(childView, hIndex, vIndex).
view                  A reference to the child view.
column                The column number of the child within the table.

[p. 5-29]
row                   The row number of the child within the table.

protoTableEntry
This proto controls how the text in each row of the table appears; for
example text justification and type of text selection. You use it by setting the
tabProtos slot to protoTableEntry in protoTableDef. You change
individual items in the ViewSetupFormScript method. See protoTable
and protoTableDef for details.
Here is a list of the important slots in protoTableEntry:

Slot descriptions
viewClass      clTextView is a read-only clParagraphView; it
               supports no tabs or multistyled text.
viewFlags      vVisible + vClickable + vReadOnly
viewJustify    vjLeftH + vjCenterV + oneLineOnly
viewTransferMode
               modeOr
text           Holds the text shown in this view.

ViewClickScript
entry:ViewClickScript()
This method sets currentSelection in the parent view (the table) to the
value of the text slot. It also sends the SelectThisCell message.

ViewHiliteScript
entry:ViewHiliteScript()
This method highlights itself.

[p. 5-30]
Map Pickers
        These protos display various maps, let the user select a place, and return
        information about the location selected.

        protoCountryPicker
        This proto displays a picker from which a user can select a country, as shown
        in Figure 5-9.

        Figure 5-9          Example of a country picker

        You specify a viewBounds; the proto scales the picture to fit within it.
        The picker behavior is automatic. On a tap, a picker listing nearby countries
        pops up. If the user selects a country, the PickWorld message is sent to your
        country picker view with one parameter, a frame containing information
        about the country picked.

        Slot descriptions
        autoClose                 Optional. Set to non-nil to force the
                                  protoCountryPicker view to close when the user

[p. 5-31]
chooses an item from a picker on the map. Set to nil to
                          disable this autoclosing behavior. The default is nil.
listLimit                 Optional. Set to the maximum number of items to be
                          listed in one of the pickers that pops up when a user
                          taps the map. The default value is 12.

PickWorld
picker:PickWorld(info)
This message is sent when the user picks a country.
info                      A frame describing the country picked. The following
                          example shows the information returned (from the
                          Inspector output):

{name:"Guatemala", outgoing: s00, countryCode: 502,
latitude: 23363826, longitude: 401907529, continent:
'centralAmerica, currency: "Quetzal" },

protoProvincePicker
This proto is used to display a picker from which a user can select a
Canadian province, as shown in Figure 5-10.

Figure 5-10         Example of a province picker

[p. 5-32]
You specify a viewBounds, and the proto scales the picture to fit within it.
The picker behavior is automatic. On a tap, a picker listing nearby provinces
pops up; if the user selects one, the PickWorld message is sent to your
province picker view with one parameter, a frame containing information
about the province picked.

Slot descriptions
viewFlags             Optional. Should you override this slot, you must set
                      vClipping because this proto draws outside of its
                      bounds.
autoClose             Optional. Set to non-nil to force the
                      protoProvincePicker view to close when the user
                      chooses an item from a picker on the map. Set to nil to
                      disable this autoclosing behavior. The default is nil.
listLimit             Optional. Set to the maximum number of items to be
                      listed in one of the pickers that pops up when a user
                      taps the map. The default value is 12.

PickWorld
picker:PickWorld(info)
This message is sent when the user picks a province.
info                  A frame describing the province picked. The following
                      is an example of the information returned (from the
                      Inspector output):

{name: "Nova Scotia", latitude: 67357415,
longitude:442918502},

protoStatePicker
This proto is used to display a picker from which a user can select a U.S.
state, as shown in Figure 5-11.

[p. 5-33]
Figure 5-11         Example of a state picker

You specify a viewBounds, and the proto scales the picture to fit within it.
The picker behavior is automatic. On a tap, a picker listing nearby states
pops up; if the user selects one, the PickWorld message is sent to your state
picker view with one parameter, a frame containing information about the
state picked.

Slot descriptions
viewFlags                 Optional. Should you override this slot, you must set
                          vClipping because this proto draws outside its
                          bounds.
autoClose                 Optional. Set to non-nil to force the
                          protoStatePicker view to close when the user
                          chooses an item from a picker on the map. Set to nil to
                          disable this autoclosing behavior. The default is nil.
listLimit                 Optional. Set to the maximum number of items to be
                          listed in one of the pickers that pops up when a user
                          taps the map. The default value is 12.

[p. 5-34]
PickWorld
picker:PickWorld(info)
This message is sent when the user picks a state.
info                      A frame describing the state picked. Here’s an example
                          of the information returned (from the Inspector output):

{name: "Florida", latitude: 42502280,
longitude: 414583648},

protoWorldPicker
This proto is used to display a picker from which a user can select a
continent, as shown in Figure 5-12.

Figure 5-12         Example of a world picker

You specify a viewBounds frame, and the proto scales the world map
picture to fit within it.
The picker behavior is automatic. On a tap, a picker listing nearby continents
pops up. If the user selects one, the PickWorld message is sent to your
world picker view with one parameter, a frame containing information about
the continent picked.

[p. 5-35]
Slot descriptions
         autoClose             Optional. Set to non-nil to force the
                               protoWorldPicker view to close when the user
                               chooses an item from a picker on the map. Set to nil to
                               disable this autoclosing behavior. The default is nil.
         listLimit             Optional. Set to the maximum number of items to be
                               listed in one of the pickers that pops up when a user
                               taps the map. The default value is 12.

         PickWorld
         picker:PickWorld(info)
         This message is sent when the user picks a continent.
         info                  A frame describing the continent picked. Here’s an
                               example of the information returned (from the
                               Inspector output):

         { name: "Europe", topLatitude: 104391566,
         leftLongitude:499588209, bottomLatitude: 49213166,
         rightLongitude: 59652323},

Text Pickers
         These protos allow the user to specify various kinds of information by
         picking text representations.

         protoTextPicker
         This proto displays a label picker with a text representation of an item. When
         the user taps the picker, the PopIt method, which allows a customized
         picker to be displayed, is executed. If the user picks an item, the
         PickActionScript is called. If you provide a customized picker, you must
         call PickActionScript with a correct itemSelected number.

[p. 5-36]
Figure 5-13 shows an example of a slip that contains a protoTextPicker
with its label preceded by kPopChar.

Figure 5-13         Example of a text picker

Slot descriptions
label                     The constant kPopChar & is a string to be displayed as
                          the picker label.
indent                    You can specify an indent; otherwise, it’s calculated for
                          you.
labelFont                 Optional. The font for the label; the default setting is
                          tsSize(10) + tsBold.
entryFont                 Optional. The font for the text picker line; the default
                          setting is editFont10.

PopIt
picker:PopIt(x)
This method is called when the user taps the picker.
x                         A value equal to (indent - 2).

[p. 5-37]
PickActionScript
picker:PickActionScript(item)
This method is called after the user picks an item from the view displayed in
PopIt.
item                  The item passed by PopIt.

PickCancelledScript
picker:PickCancelledScript()
This method is called if the pop-up view is cancelled by a tap outside it; if
you don’t supply this method, there is no default action.

TextSetup
picker:TextSetup()
This method returns a text string to be displayed in the entry part of the
picker display.

protoDateTextPicker
This proto displays a label picker with a text representation of a date; for
example “June 22, 1995”. When the user taps the picker, the
protoDatePopup is displayed, allowing the user to specify a different date.
When the user taps the close box of the pop-up view, the text next to the label
is updated with the new date. Figure 5-14 shows an example.

[p. 5-38]
Figure 5-14         Example of a date text pop-up view

The PopIt and TextSetup methods are defined internally; you shouldn’t
need to override them.
The protoDateTextPicker uses the protoTextPicker as its proto;
protoTextPicker is based on a view of the clView class.

Slot descriptions
label                     A string to be displayed as the picker label.
labelFont                 Optional. The font for the label; the default setting is
                          tsSize(10) + tsBold.
entryFont                 Optional. The font for the text picker line; the default
                          setting is editFont10.
date                      An initial date to display (as returned by the Time
                          function). If you don’t specify a date, the current date
                          appears by default. This slot is also updated with the
                          new date when the user closes the pop-up view.
longFormat                A symbol specifying the format in which to display the
                          date; the default is 'yearMonthDayStrSpec. See
                          Chapter 17, “Localizing Newton Applications

[p. 5-39]
Reference,” Table 17-1 (page 17-4), for a complete list of
                      symbols for longFormat.
shortFormat           A symbol specifying the format in which to display the
                      date. Use shortFormat only if you have a nil value
                      for longFormat. See Chapter 17, “Localizing Newton
                      Applications Reference,” Table 17-2 (page 17-6), for a
                      complete list of symbols for shortFormat.

Notes
Both longFormat and shortFormat must be present if
you plan to use shortFormat. If you use shortFormat,
longFormat must be set to nil.
If you implement PickActionScript, the parameter
newDate is an array containing a single element of integer;
it’s the selected date in terms of minutes passed since
midnight, 1/1/1904.
The slot date always contains the selected date (in terms of
minutes passed since midnight, 1/1/1904 12:00). ◆

PickActionScript
picker:PickActionScript(newDate)
This method is called when the user taps the close box of the pop-up view. If
you don’t supply this method, there is no default action. If no item is selected
because the user taps outside the list, the PickCancelledScript method
is called instead.
newDate               The new date selected by the user.

PickCancelledScript
picker:PickCancelledScript()
This method is called if the pop-up view is cancelled by a tap outside it; if
you don’t supply this method, there is no default action.

[p. 5-40]
protoDateDurationTextPicker
This proto displays a label picker with a text representation of a date range;
for instance “January 5, 1974 – February 7, 1975”. When the user taps the
picker, the protoDateIntervalPopup is displayed, allowing the user to
specify a different range. When the user taps the close box of the pop-up
view, the text next to the label is updated with the new date range.
Figure 5-15 shows an example of a protoDateDurationTextPicker with
slot shortFormat = 'numericDateStrSpec. Notice the label is
proceeded by kPopChar.

[p. 5-41]
Figure 5-15         Example of date picker before and after it is tapped

The PopIt and TextSetup methods are defined internally; you shouldn’t
need to override them.
The protoDateDurationTextPicker uses the protoTextPicker as its
proto; protoTextPicker is based on a view of the clView class.

[p. 5-42]
Slot descriptions
label                 A string to be displayed as the picker label.
labelFont             Optional. Font used to display the label; the default is
                      ROM_fontsystem10bold.
entryFont             Optional. Font used to display the picked entry; the
                      default is 10243 (= editFont10 ?).
indent                Optional. If not supplied,
                      protoDateDurationTextPicker calculates the
                      indent based on the length of label.
startTime             An initial start date to display (as returned by the Time
                      function).
stopTime              An initial end date to display (as returned by the Time
                      function).
longFormat            A symbol specifying the format in which to display the
                      time; the default is 'yearMonthDayStrSpec.
shortFormat           A symbol specifying the format in which to display the
                      time; the default is nil.

Note
Both longFormat and shortFormat must be present if
you plan to use shortFormat. If you use shortFormat,
longFormat must be set to nil.
You can provide a value for either a longFormat slot or a
shortFormat slot, but not both, to specify the format in
which to display the date range. ◆

PickActionScript
picker:PickActionScript(startTime, stopTime)
This method is called when the user taps the pop-up’s close box. If you
don’t supply this method, there is no default action. If no item is selected
because the user taps outside the list, the PickCancelledScript method
is called instead.
startTime             The new starting time selected by the user.
stopTime              The new ending time selected by the user.

[p. 5-43]
PickCancelledScript
picker:PickCancelledScript()
This method is called if the pop-up view is cancelled by a tap outside it; if
you don’t supply this method, there is no default action.

protoRepeatDateDurationTextPicker
This proto displays a label picker with a text representation of a date range;
for example, “January 5, 1974 - February 7, 1975”. When the user taps the
picker, the protoDateIntervalPopup is displayed, allowing the user to
specify a different range. When the user taps the close box, the text next to
the label is updated with the new date range. This looks essentially the same
as Figure 5-15 (page 5-41). Figure 5-16 shows how the popup for this picker
looks.

[p. 5-44]
Figure 5-16         Example label picker with text representation

Unlike protoDateDurationTextPicker,
protoRepeatDateDurationTextPicker’s
protoDateIntervalPopup’s duration picker shows choices that are
appropriate for the repeatType slot, and the duration displayed when the
user taps a duration or stop date is given in units of the repeatType. For
example, if the repeatType slot specifies monthly, the duration picker
shows the choices for two months, three months, and so on, and the duration
value string is in units of months. In contrast, a

[p. 5-45]
protoDateDurationTextPicker would always show choices for one
week, two weeks, and so on and would display the duration value in units of
weeks and days.
The ViewSetupFormScript, PopIt, TextSetup, and GetDuration
methods are defined internally; you shouldn’t need to override them. If you
do override them, make sure to call the inherited method.
The protoRepeatDateDurationTextPicker uses
protoDateDurationTextPicker as its proto;
protoDateDurationTextPicker is based on protoTextPicker, which
in turn is based on a view of the clView class.

Slot descriptions
label                 A string to be displayed as the picker label.
labelFont             Optional. The font for the label; the default setting is
                      tsSize(10) + tsBold.
entryFont             Optional. The font for the text picker line; the default
                      setting is editFont10.
startTime             An initial start date to display (as returned by the Time
                      function).
stopTime              An initial ending date to display (as returned by the
                      Time function).
You can provide a value for either a longFormat slot or a shortFormat
slot, but not both, to specify the format in which to display the date range.
longFormat            A symbol specifying the format in which to display the
                      time; the default is nil.
shortFormat           A symbol specifying the format in which to display the
                      time; the default is 'numericDateStrSpec.
repeatType            The repeatType slot contains one of the following
                      constants that describe how often the meeting repeats:
                      kDayofWeek, kWeekInMonth (1), kDateInMonth
                      (2), kDateInYear(3), kPeriod(4), kNever(5),
                      kWeekInYear(7).
mtgInfo               Used for repeating meetings and events. An immediate
                      value containing packed repeating meeting information.

[p. 5-46]
This slot is interpreted differently, depending on the
                      value of the repeatType slot. For a complete list of
                      values, see the description of the mtgInfo slot in
                      Chapter 16, “Built-in Applications and System Data
                      Reference,” “Meeting Frames” (page 16-57).

PickActionScript
picker:PickActionScript(startTime, stopTime)
This method is called when the user taps the close box of the pop-up view. If
you don’t supply this method, there is no default action. If no item is selected
because the user taps outside the list, the PickCancelledScript method
is called instead.
startTime             The new starting time selected by the user.
stopTime              The new ending time selected by the user.

PickCancelledScript
picker:PickCancelledScript()
This method is called if the pop-up view is cancelled by a tap outside it; if
you don’t supply this method, there is no default action.

protoDateNTimeTextPicker
This proto displays a label picker with a text representation of a date and
time; for example, “6/22/95 2:11 pm”. When the user taps the picker, the
protoDateNTimePopup is displayed, allowing the user to specify a
different date and time. When the user taps the pop-up’s close box, the text
next to the label is updated with the new date and time.
Figure 5-17 shows an example of a date and time label picker before and
after it is tapped.

[p. 5-47]
Figure 5-17         Example of a date and time pop-up view

The PopIt and TextSetup methods are defined internally; you shouldn’t
need to override them.
The protoDateNTimeTextPicker uses the protoTextPicker as its
proto; protoTextPicker is based on a view of the clView class.

Slot descriptions
label                     Optional. A string to be displayed as the picker label.
labelFont                 Optional. The font for the label; the default setting is
                          tsSize(10) + tsBold.
entryFont                 Optional. The font for the text picker line; the default
                          setting is editFont10.
date                      Optional. An initial date/time to display (as returned by
                          the Time function). If you don’t specify a date, the
                          current date and time are used by default.
format                    Optional. A symbol specifying the format in which to
                          display the time; for example, “2:15 pm”. The default

[p. 5-48]
value is 'shortTimeStrSpec. See Chapter 17,
                      “Localizing Newton Applications Reference,” “Date and
                      Time Format Specifications” (page 17-11) for
                      information on specifying formats.
longFormat            Optional. A symbol specifying the format in which to
                      display the date; for example, “September 27, 1995”.
                      The default is nil.
shortFormat           Optional. A symbol specifying the format in which to
                      display the date; for example, “9/27/95”. The default is
                      'numericDateStrSpec.
increment             Optional. An integer representing the increment by
                      which to change the time when the user taps the time
                      picker portion of the pop-up view; a value of 15, for
                      example, causes the time to change in 15 minute
                      increments.

Note
You can provide a value for either a longFormat slot or a
shortFormat slot, but not both, to specify the format in
which to display the date and time. Because the default
value of longFormat is nil, you can use shortFormat
without providing a longFormat slot. ◆

PickActionScript
picker:PickActionScript(newDate)
This method is called when the user taps the pop-up’s close box. If you
don’t supply this method, there is no default action. If no item is selected
because the user taps outside the list, the PickCancelledScript method
is called instead.
startTime             The new date and time selected by the user.

[p. 5-49]
PickCancelledScript
picker:PickCancelledScript()
This method is called if the pop-up view is cancelled if the user taps outside
it; if you don’t supply this method, there is no default action.

protoTimeTextPicker
This proto displays a label picker with a text representation of a time; for
example, “2:56 pm”. When the user taps the picker, the protoTimePopup is
displayed, allowing the user to specify a different time. When the user taps
the pop-up’s close box, the text next to the label is updated with the new
time.
Figure 5-18 shows an example of a protoTimeTextPicker before and after
it has been tapped.

Figure 5-18         Example of a label picker with a text representation of a time

The PopIt and TextSetup methods are defined internally; you shouldn’t
need to override them.
The protoTimeTextPicker uses the protoTextPicker as its proto;
protoTextPicker is based on a view of the clView class.

Slot descriptions
label                     A string to be displayed as the picker label.

[p. 5-50]
labelFont             Optional. The font for the label; the default setting is
                      tsSize(10) + tsBold.
entryFont             Optional. The font for the text picker line; the default
                      setting is editFont10.
indent                Optional. If not supplied,
                      protoDateDurationTextPicker calculates the
                      indent based on the length of label.
time                  The initial time (in number of minutes since midnight,
                      1/1/1904). This value is updated by the picker as the
                      user picks a new value.
format                Optional. A symbol specifying the format in which to
                      display the time; the default is 'shortTimeStrSpec.
                      See Chapter 17, “Localizing Newton Applications
                      Reference,” “Date and Time Format Specifications”
                      (page 17-11) for information on specifying formats.
increment             Optional. An integer representing the increment by
                      which to change the time when the user taps the pop-up
                      view; the default value is 12, meaning that the time
                      changes twelve minutes for each tap.

PickActionScript
picker:PickActionScript(newTime)
This method is called when the user taps the pop-up’s close box. If you don’t
supply this method, there is no default action. If no item is selected because
the user taps outside the pop-up view, the PickCancelledScript method
is called instead.
newTime               The new time selected by the user.

PickCancelledScript
picker:PickCancelledScript()
This method is called if the pop-up view is cancelled by a tap outside it; if
you don’t supply this method, there is no default action.

[p. 5-51]
protoDurationTextPicker
This proto displays a label picker with a text representation of a time range;
for example, “2:33 pm – 5:54 am”. When the user taps the picker, the
protoTimeIntervalPopup is displayed, allowing the user to specify a
different range. When the user taps the pop-up’s close box, the text next to
the label is updated with the new time range.
Figure 5-19 shows an example protoDurationTextPicker before and
after the user taps the picker.

Figure 5-19         Example label picker with a text representation of a time range

The PopIt and TextSetup methods are defined internally; you shouldn’t
need to override them.
The protoDurationTextPicker uses the protoTextPicker as its proto;
protoTextPicker is based on a view of the clView class.

Slot descriptions
label                     A string to be displayed as the picker label.

[p. 5-52]
labelFont             Optional. The font for the label; the default setting is
                      tsSize(10) + tsBold.
entryFont             Optional. The font for the text picker line; the default
                      setting is editFont10.
startTime             An initial start time to display (as returned by the Time
                      function).
stopTime              An initial ending time to display (as returned by the
                      Time function).
format                A symbol specifying the format in which to display the
                      time; the default is 'shortTimeStrSpec. See
                      Chapter 17, “Localizing Newton Applications
                      Reference,” “Date and Time Format Specifications”
                      (page 17-11) for information on specifying formats.
increment             An integer representing the increment by which to
                      change the time when the user taps the pop-up view;
                      the default value is 1, meaning that the time changes
                      one minute for each tap.

PickActionScript
picker:PickActionScript(startTime, stopTime)
This method is called when the user taps the pop-up’s close box. If you don’t
supply this method, there is no default action. If no item is selected because
the user taps outside the pop-up view, the PickCancelledScript method
is called instead.
startTime             The start time selected by the user.
stopTime              The end time selected by the user.

PickCancelledScript
picker:PickCancelledScript()
This method is called if the pop-up view is cancelled if a user taps outside it;
if you don’t supply this method, there is no default action.

[p. 5-53]
protoTimeDeltaTextPicker
This proto displays a label picker with a text representation of a time delta.
When the user taps the picker, the protoTimeDeltaPopup is displayed,
allowing the user to specify a new time delta. When the user taps the
pop-up’s close box, the text next to the label is updated with the new time
delta.
Figure 5-20 shows an example of a protoTimeDeltaTextPicker before
and after it is tapped.

Figure 5-20         Example of a label picker with a text representation of a time delta

The PopIt and TextSetup methods are defined internally; you shouldn’t
need to override them.
The protoTimeDeltaTextPicker uses the protoTextPicker as its
proto; protoTextPicker is based on a view of the clView class.

Slot descriptions
label                     The constant kPopChar & is a string to be displayed
                          as the picker label.
time                      An initial time (in number of minutes), which is then
                          updated by the picker as a new value has been picked.
labelFont                 Optional. The font for the label; the default setting is
                          tsSize(10) + tsBold.
entryFont                 Optional. The font for the text picker line; the default
                          setting is editFont10.

[p. 5-54]
indent                Optional. If not supplied,
                      protoDateDurationTextPicker calculates the
                      indent based on the length of label.
minValue              Optional. An integer specifying a minimum delta value.

PickActionScript
picker:PickActionScript(newDuration)
This method is called when the user taps the pop-up’s close box. If you don’t
supply this method, there is no default action. If no item is selected because
the user taps outside the list, the PickCancelledScript method is called
instead.
newDuration           The number of minutes the user picked.

PickCancelledScript
picker:PickCancelledScript()
This method is called if the pop-up is cancelled by a tap outside it; if you
don’t supply this method, there is no default action.

protoMapTextPicker
This proto displays a label picker with a text representation of a country; for
example, “Afghanistan”. When the user taps the picker, a popup displays
that allows the user to select a new country from an alphabetical list. When
the user taps the pop-ups close box, the text next to the label is updated with
the new country name.
Figure 5-21 shows an example of a protoMapTextPicker before and after
it is tapped.

[p. 5-55]
Figure 5-21         Example of a map text label picker

The PopIt and TextSetup methods are defined internally; you shouldn’t
need to override them.
The protoMapTextPicker uses the protoTextPicker as its proto;
protoTextPicker is based on a view of the clView class.

Slot descriptions
label                     A string to be displayed as the picker label.
labelFont                 Optional. The font for the label; the default setting is
                          tsSize(10) + tsBold.
entryFont                 Optional. The font for the text picker line; the default
                          setting is editFont10.
indent                    Optional. If not supplied, the proto calculates it based
                          on the length of label.

PickActionScript
picker:PickActionScript(newName)
This method is called when the user taps the pop-up’s close box. If you don’t
supply this method, there is no default action. If no item is selected because

[p. 5-56]
the user taps outside the list, the PickCancelledScript method is called
instead.
newName               The new country name selected by the user.

PickCancelledScript
picker:PickCancelledScript()
This method is called if the pop-up view is cancelled by a tap outside it; if
you don’t supply this method, there is no default action.

protoCountryTextPicker
The protoCountryTextPicker is the same as protoMapTextPicker
(which it uses as its proto).

protoUSstatesTextPicker
This proto displays a label picker with a text representation of a U.S. state; for
example, “Ohio”. When the user taps the picker, a popup displays that allows
the user to select a new state from an alphabetical list. When the user taps the
pop-up’s close box, the text next to the label is updated with the new state
name.
Figure 5-22 shows an example of protoUSstatesTextPicker before and
after it has been tapped.

[p. 5-57]
Figure 5-22         Example of a label picker with a text representation of a U.S. state

The PopIt and TextSetup methods are defined internally; you shouldn’t
need to override them.
The protoUSstatesTextPicker uses the protoMapTextPicker as its
proto.

Slot descriptions
label                     A string to be displayed as the picker label.
labelFont                 Optional. The font for the label; the default setting is
                          tsSize(10) + tsBold.
entryFont                 Optional. The font for the text picker line; the default
                          setting is editFont10.
indent                    Optional. If not supplied,
                          protoDateDurationTextPicker calculates the
                          indent based on the length of label.
params                    A frame with the following slot:
                          result         The default value is 'name. You can
                                         change it to 'abbrev in your
                                         ViewSetupFormScript if you want to
                                         get an abbreviated form of the name. For

[p. 5-58]
example, give your
                                     protoUSStatesTextPicker the
                                     following ViewSetupFormScript:
                      func()
                      begin
                                  self.params := Clone(params) ;
                                  params.result := 'abbrev ;
                                  inherited:?viewSetupFormScript();
                      end
                                     That will make the result an abbreviation
                                     and will change the picker label to an
                                     abbreviation as well.

PickActionScript
picker:PickActionScript(newName)
This method is called when the user taps the pop-up’s close box. If you
don’t supply this method, there is no default action. If no item is selected
because the user taps outside the list, the PickCancelledScript method
is called instead.
newName               The new state name selected by the user.

PickCancelledScript
picker:PickCancelledScript()
This method is called if the pop-up is cancelled by a tap outside it; if you
don’t supply this method, there is no default action.

protoCitiesTextPicker
This proto displays a label picker with a text representation of a city; for
example, “Albany”. When the user taps the picker, a popup displays that
allows the user to select a new city from an alphabetical list. When the user
taps the pop-up’s close box, the text next to the label is updated with the new
city name.

[p. 5-59]
Figure 5-23 shows an example of a protoCitiesTextPicker before and
after a tap is made.

Figure 5-23         Example of a city picker

The PopIt and TextSetup methods are defined internally; you shouldn’t
need to override them.
The protoCitiesTextPicker uses the protoMapTextPicker as its
proto.

Slot descriptions
label                     A string to be displayed as the picker label.
labelFont                 Optional. The font for the label; the default setting is
                          tsSize(10) + tsBold.
entryFont                 Optional. The font for the text picker line; the default
                          setting is editFont10.

[p. 5-60]
indent                Optional. If not supplied, protoCitiesTextPicker
                      calculates it based on the length of label.
params                A frame with slots that are used internally.
                      In order to choose a default city specify a default slot in
                      the params frame of the form:
                      default        Optional. Specifies a default city with a
                                     value of the form:
                                     [country-symbol, city-name]
                                     For example:

                                       ['Canada, "Calgary"]
                                     You can find the appropriate symbol and
                                     name by using GetCityEntry to find
                                     the entry for the appropriate city, then
                                     using the country slot for the country
                                     symbol and the name slot for the city
                                     name. For example:

                          local c := GetCityEntry("Calgary")[0] ;
                          params.default := [c.countr, c.name] ;

PickActionScript
picker:PickActionScript(newName)
This method is called when the user taps the pop-up’s close box. If you don’t
supply this method, there is no default action. If no item is selected because
the user taps outside the list, the PickCancelledScript method is called
instead.
newName               The new city name selected by the user.

PickCancelledScript
picker:PickCancelledScript()
This method is called if the pop-up is cancelled when the user taps outside it;
if you don’t supply this method, there is no default action.

[p. 5-61]
protoLongLatTextPicker
This proto displays a label picker with a text representation of longitude and
latitude values. When the user taps the picker, the longLatPicker is
displayed, allowing the user to select new values for longitude and latitude.
When the user taps the pop-up’s close box, the text next to the label is
updated with the new values.
Figure 5-24 shows an example of protoLongLatTextPicker before and
after it has been tapped.

Figure 5-24         Example of a text representation of longitude and latitude values

The PopIt and TextSetup methods are defined internally; you shouldn’t
need to override them.
The protoLongLatTextPicker uses the protoTextPicker as its proto;
protoTextPicker is based on a view of the clView class.

Slot descriptions
label                     The constant kPopChar followed by a string to be
                          displayed as the picker label; “Where” is the default.
latitude                  An integer specifying the latitude to display initially.
                          See Chapter 19, “Built-in Applications and
                          System Data,”“Using Longitude and Latitude Values”

[p. 5-62]
(page 19-30) in Newton Programmer’s Guide for
                      information calculating this value.
longitude             An integer specifying the longitude to display initially.
labelFont             Optional. The font for the label; the default setting is
                      tsSize(10) + tsBold.
entryFont             Optional. The font for the text picker line; the default
                      setting is editFont10.
indent                Optional. The distance, in pixels, to indent the picker
                      from the beginning of the line (the beginning of the text
                      label). If you don’t include this slot, the picker is placed
                      6 pixels to the right of the text label by default.
worldClock            A Boolean, must be non-nil.

PickActionScript
picker:PickActionScript(long, lat)
This method is called when an item is selected from the pop-up view. If you
don’t supply this method, there is no default action. If no item is selected
because the user taps outside the pop-up view, the PickCancelledScript
method is called instead.
long                  The new longitude selected by the user.
lat                   The new latitude selected by the user.
When the user picks new longitude or latitude value, the slots longitude
and latitude are automatically updated.

PickCancelledScript
picker:PickCancelledScript()
This method is called if the pop-up view is cancelled when the user taps
outside it; if you don’t supply this method, there is no default action.

[p. 5-63]
Date, Time, and Location Pop-up Views
        These protos let the user specify dates, times, and locations using graphical
        pop-up views.

        protoDatePopup
        This proto lets the user choose a single date. To provide selection of multiple
        dates, use the protoMultiDatePopup proto. The user confirms the selected
        date by tapping the close box; tapping outside the pop-up view cancels the
        pop-up view.
        Figure 5-25 shows the result of a single-date selection.

        Figure 5-25         Example of a single date selection

[p. 5-64]
New
popup:New(initialDate, bbox, callbackContext)
This method is called to open the pop-up view.
initialDate           An array containing one element, an integer
                      representing the initial date to display as selected (as
                      returned by the Time function).
bbox                  A bounding box for the pop-up view. This box is only
                      suggested; generally, you would use :GlobalBox().
callbackContext       The name of the view to which callback messages
                      should be sent. Specify self if you define these
                      methods in the pop-up view

PickActionScript
callbackContext:PickActionScript(selectedDate)
This method is called when the user taps the close box.
selectedDate          An array containing a single date.

PickCancelledScript
callbackContext:PickCancelledScript()
This method is called if the pop-up view is cancelled by tapping outside it.

protoDatePicker
This proto facilitates the selection of a date. Use this proto when the desired
date is likely to be relatively close to the current date, because it’s not easy to
change the year quickly. Figure 5-26 shows a date picker.

[p. 5-65]
Figure 5-26         Example of a date picker

Tapping either arrow scrolls to the prior/next month; tapping a day selects
the day; tapping the spaces before the first or after the last day of a month
selects the appropriate day in the prior/next month; and tapping the month/
year banner at the top displays a pop-up menu to change the month. The
pop-up menu appears in Figure 5-27.

[p. 5-66]
Figure 5-27         Example of a pop-up menu

The following slots and methods are used internally:
MonthChangedScript, SetTitle, ViewSetupDoneScript
These are listed so that you don’t inadvertently override them.

Slot description
selectedDates            An array containing one element, an integer
                         representing the selected date (as returned by the Time
                         function). You can supply an initial date to display here
                         as well; if you don’t, the current date is used.
                         To change the selected date programmatically, supply
                         the new date in this slot and call the Refresh method.

[p. 5-67]
DateChanged
picker:DateChanged(array)
This method is called when a date is selected, to give you a chance to take
some action. The return value is ignored.
array                 An array containing a single element, the selected date.

Refresh
picker:Refresh()
To change the selected date programmatically, supply a new date in the
selectedDates slot and call this method to update the view.

protoDateNTimePopup
This proto lets the user choose a single date and time. The user confirms the
selection by tapping the close box; tapping outside the pop-up view cancels
it.
Figure 5-28 shows the result of a date and time selection.

[p. 5-68]
Figure 5-28         Example of a single date and time selection

New
popup:New(dateNTime, increment, bbox, callbackContext)
This method is called to open the pop-up view.
dateNTime                 An array containing one element, an integer,
                          representing the initial date and time to display as
                          selected (as returned by the Time function).
increment                 An increment value that determines the granularity for
                          the pop-up view. The value “1” specifies one minute; try
                          “15”, “30”, and “60”.
bbox                      A bounding box for the pop-up view. This box is only
                          suggested; generally, you would use :GlobalBox().
callbackContext           The name of the view to which callback messages
                          should be sent. Specify self if you define these
                          methods in the pop-up view.

[p. 5-69]
NewTime
callbackContext:NewTime(dateNTime)
This method is called whenever the time is changed.
dateNTime             The new date and time.

PickActionScript
callbackContext:PickActionScript(dateNTime)
This method is called when the user taps the close box.
dateNTime             The selected date and time.

PickCancelledScript
callbackContext:PickCancelledScript()
This method is called if the pop-up view is cancelled when the user taps
outside it; if you don’t supply this method, there is no default action.

protoDateIntervalPopup
This proto lets the user specify an interval of dates by selecting a start and
stop date. The user confirms the selection by tapping the close box; tapping
outside the pop-up view cancels it.
Figure 5-29 shows the result of selecting a start and stop date.

[p. 5-70]
Figure 5-29         Example of a date interval pop-up view

The protoDateIntervalPopup is based on the protoGeneralPopup
proto. It has the following two child views declared in itself:
■   start uses the protoDatePicker proto and implements the starting
    date section of the pop-up view.
■   stop uses the protoDatePicker proto and implements the ending date
    section of the pop-up view.

[p. 5-71]
New
popup:New(initialDates, bbox, callbackContext)
This method is called to open the pop-up view.
initialDates          An array with two values (as returned by the Time
                      function) specifying the initial range of dates to display
                      as selected.
bbox                  A bounding box for the pop-up view. This box is only
                      suggested; generally you would use:GlobalBox().
callbackContext       The name of the view to which callback messages
                      should be sent. Specify self if you define these
                      methods in the pop-up view.

NewTime
callbackContext:NewTime(startDate, stopOrMax)
This method is called each time the user changes the selection.
startDate             The new start date.
stopOrMax             The new stop date, or the maximum time if ongoing.
                      Note that the maximum time is defined as the constant
                      kMaximumTime := 0x1FFFFFFF.

PickActionScript
callbackContext:PickActionScript(startDate, stopOrMax)
This method is called when the user taps the close box.
startDate             The new start date.
stopOrMax             The new stop date, or the maximum time if ongoing.
                      Note that the maximum time is defined as the constant
                      kMaximumTime := 0x1FFFFFFF.

[p. 5-72]
PickCancelledScript
callbackContext:PickCancelledScript()
This method is called if the pop-up view is cancelled by tapping outside it.

protoMultiDatePopup
This proto lets the user specify a range of dates. To select a single date, use
the protoDatePopup. The user confirms the selected range by tapping the
close box; tapping outside the pop-up view cancels it.
Figure 5-30 shows the result of selecting a range of dates.

Figure 5-30         Example of a multidate pop-up view

New
popup:New(initialDates, bbox, callbackContext)
This method is called to open the pop-up view.
initialDates              An array specifying a range of dates to display as
                          selected. These dates have to be in sequence. For

[p. 5-73]
example, one day after another (for example, Tuesday,
                          Wednesday, and Thursday) or the same day of the week
                          (for example, first, second, and third Tuesday of the
                          month).
bbox                      A bounding box for the pop-up view. This box is only
                          suggested; generally, you would use :GlobalBox().
callbackContext           The name of the view to which callback messages
                          should be sent. Specify self if you define these
                          methods in the pop-up view.

PickActionScript
callbackContext:PickActionScript(selectedDates)
This method is called when the user taps the close box.
selectedDates             An array containing the selected range of dates.

PickCancelledScript
callbackContext:PickCancelledScript()
This method is called if the pop-up view is cancelled when the user taps
outside it; if you don’t supply this method, there is no default action.

protoYearPopup
This proto lets the user specify a year. The user confirms the selected range
by tapping the close box; tapping outside the pop-up view cancels it.
Figure 5-31 shows the result of selecting a year.

Figure 5-31         Example of a year pop-up view

[p. 5-74]
New
popup:New(initialYear, bbox, callbackContext)
This method is called to open the pop-up view.
initialYear           The year to display initially, specified as an integer (for
                      example, “1995”).
bbox                  A bounding box for the pop-up view. This box is only
                      suggested; generally, you would use :GlobalBox().
callbackContext       The name of the view to which callback messages
                      should be sent. Specify self if you define these
                      methods in the pop-up view.

NewYear
callbackContext:NewYear(year)
This method is called each time the user changes the selection.
year                  The new year, specified as a year.

DoneYear
callbackContext:DoneYear(year)
This method is called when the user taps the close box.
year                  The selected year, specified as a year.

PickCancelledScript
callbackContext:PickCancelledScript()
This method is called if the pop-up view is cancelled when the user taps
outside of it; if you don’t supply this method, there is no default action.

protoTimePopup
This proto permits setting a time with a digital clock. The user confirms the
selection by tapping the close box; tapping outside the pop-up view cancels
it.

[p. 5-75]
Figure 5-32 shows how the digital clock appears.

Figure 5-32         Example of a time pop-up view

New
popup:New(time, increment, bbox, callbackContext)
This method is called to open the pop-up view.
time                      An array containing one element, an integer
                          representing the initial time to display as selected (as
                          returned by the Time function).
increment                 An increment for the pop-up view that determines the
                          granularity for the pop-up view. The value “1” specifies
                          one minute; try “15”, “30”, and “60”.
bbox                      A bounding box for the pop-up view. This box is only
                          suggested; generally, you would use :GlobalBox().
callbackContext           The name of the view to which callback messages
                          should be sent. Specify self if you define these
                          methods in the pop-up view.

NewTime
callbackContext:NewTime(time)
This method is called whenever the time is changed.
time                      The new time.

[p. 5-76]
PickActionScript
callbackContext:PickActionScript(time)
This method is called when the user taps the close box.
time                      The selected time.

PickCancelledScript
callbackContext:PickCancelledScript()
This method is called if the pop-up view is cancelled by tapping outside
it.This method is called if the pop-up view is cancelled by tapping outside it.

protoAnalogTimePopup
This proto permits setting a time with an analog clock. The user confirms the
selection by tapping the close box; tapping outside the pop-up view cancels
it.
Figure 5-33 shows how the analog clock appears.

Figure 5-33         Example of an analog time pop-up view

[p. 5-77]
New
popup:New(time, increment, bbox, callbackContext)
This method is called to open the pop-up view.
time                  An array containing one element, an integer representing
                      the initial time to display as selected (as returned by the
                      Time function).
increment             An increment for the pop-up view that determines the
                      granularity for it. The value “1” specifies one minute;
                      try “15”, “30”, and “60”.
bbox                  A bounding box for the pop-up view. This box is only
                      suggested; generally, you would use :GlobalBox().
callbackContext       The name of the view to which callback messages
                      should be sent. Specify self if you define these
                      methods in the pop-up view.

NewTime
callbackContext:NewTime(time)
This method is called whenever the time is changed.
time                  The new time.

PickActionScript
callbackContext:PickActionScript(time)
This method is called when the user taps the close box.
time                  The selected time.

PickCancelledScript
callbackContext:PickCancelledScript()
This method is called if the pop-up view is cancelled when the user taps
outside it; if you don’t supply this method, there is no default action.

[p. 5-78]
protoTimeDeltaPopup
This proto lets the user choose a time period, or delta. The user confirms the
selection by tapping the close box; tapping outside the pop-up view cancels
it.
Figure 5-34 illustrates this time choice option.

Figure 5-34         Example of a time delta pop-up view

New
popup:New(initialDelta, params, bbox, callbackContext)
This method is called to open the pop-up view.
initialDelta              An integer representing the initial delta time. A value of
                          “1” specifies one minute, and the sign of the value
                          specifies whether the delta is positive (+) or negative (–).
params                    A frame containing the following slots:
                          increment An increment value that determines the
                                    granularity for the pop-up view. The
                                    value “1” specifies one minute; try “15”,
                                    “30”, and “60”.
                          minValue       Optional. A minimum delta value.
                          maxValue       Optional. A maximum delta value.
bbox                      A bounding box for the pop-up view. This box is only
                          suggested; generally, you would use :GlobalBox().
callbackContext           The name of the view to which callback messages
                          should be sent. Specify self if you define these
                          methods in the pop-up view.

[p. 5-79]
PickActionScript
callbackContext:PickActionScript(delta)
This method is called when the user taps the close box.
delta                     The selected delta time.

PickCancelledScript
callbackContext:PickCancelledScript()
This method is called if the pop-up view is cancelled by tapping outside it.

protoTimeIntervalPopup
This proto lets the user choose a time interval by specifying a start and stop
time. The user confirms the selection by tapping the close box; tapping
outside the pop-up view cancels it.
Figure 5-35 illustrates a time interval selection.

Figure 5-35         Example of a time interval pop-up view

[p. 5-80]
New
popup:New(initialTimes, increment, bbox, callbackContext)
This method is called to open the pop-up view.
initialTimes          An array with two values (as returned by the Time
                      function) specifying the initial range of start and stop
                      times.
increment             An increment value that determines the granularity for
                      the pop-up view. The value “1” specifies one minute; try
                      “15”, “30”, and “60”.
bbox                  A bounding box for the pop-up view. This box is only
                      suggested; generally, you would use :GlobalBox().
callbackContext       The name of the view to which callback messages
                      should be sent. Specify self if you define these
                      methods in the pop-up view.

PickActionScript
callbackContext:PickActionScript(startTime, stopTime)
This method is called when the user taps the close box.
startTime             The selected start time.
stopTime              The selected stop time.

PickCancelledScript
callbackContext:PickCancelledScript()
This method is called if the pop-up view is cancelled by tapping outside it.

[p. 5-81]
Number Pickers
       This section describes the protos used to display pickers with numbers.

       protoNumberPicker
       This proto is used to display a picker from which the user can select a
       number. Figure 5-36 shows an example.

       Figure 5-36         Example of a number picker

       The following slots are of interest:

       Slot descriptions
       minValue       Required. The minimum value in the list.
       maxValue       Required. The maximum value in the list.
       value          Required. The initial and currently selected value.
       showLeadingZeros
                      Optional. Set this slot to non-nil to show leading zeros;
                      for example, to show “007” with the two leading zeros.
       This proto is based on a view of the clPictureView class. It has one child
       view, for each digit in the number; these views implement the picker
       functionality of the proto.

[p. 5-82]
PrepareForClick
         picker:PrepareForClick()
         This method is called before a click on an individual digit is processed. The
         value slot is updated accordingly.

         ClickDone
         picker:ClickDone()
         This method is called after a click on an individual digit is processed. The
         value slot is updated accordingly. You can override this method and check
         the value slot to determine the selected value.

Picture Picker
         This section describes the protos used to create a picture as a picker.

         protoPictIndexer
         This proto is used to create a view with a horizontal array of pictures, one of
         which the user can tap. When the user taps a picture, it is highlighted, and
         the system sends the IndexClickScript to signal which picture was
         selected. Figure 5-37 shows a typical array of pictures from which a user
         might make a selection.

[p. 5-83]
Figure 5-37          Example of an indexed array of pictures

The following methods are defined internally: ViewSetupDoneScript,
ViewDrawScript, ViewClickScript, Hilite, Unhilite, and
TrackPictHilite. If you need to use one of these methods, be sure to call
the inherited method also; for example,

inherited:?ViewSetupDoneScript()
or the proto may not work as expected.
The protoPictIndexer is based on a view of the clPictureView class.

Slot descriptions
viewBounds                 Set to the size and location in which you want the view
                           to appear.
viewJustify                Optional. The default setting is vjCenterH +
                           vjCenterV + vjParentFullH +
                           vjParentBottomV.
viewFormat                 Optional. The default setting is vfFillWhite.
icon                       The bitmap serving as the picture. This picture should
                           be a single bitmap containing multiple objects or
                           symbols that are all of the same width and arranged
                           next to each other in a vertical row.

[p. 5-84]
iconBBox              A bounds frame giving the bounds of the bitmap within
                      the view. (The view can be bigger than the bitmap.) The
                      width is the only important dimension calculated from
                      the bounds frame. The width is used to calculate the
                      size of the active rectangle; that is, the rectangle used to
                      differentiate and highlight each of the objects in the
                      bitmap. The width of the bitmap is divided into equal
                      rectangles (width÷numIndices) that extend the full
                      height of the view.
numIndices            The number of objects or symbols in the bitmap.
curIndex              This slot is set to the index of the currently selected item
                      in the bitmap. Note that the first item has an index of
                      zero. This slot must initially be set to an integer.

IndexClickScript
picker:IndexClickScript(index)
This method is called whenever the user taps the bitmap.
index               The index of the item that was chosen from the pop-up
                    array. Note that the first item has an index of zero.
Here is an example of a template using IndexClickScript:

indexView := {...
_proto: protopictindexer,
viewBounds: {top: -25, left: 0, right: 0, bottom: 0},
viewJustify: vjCenterH+vjCenterV+vjParentFullH+
             vjParentBottomV,
viewFormat: vfFillWhite+vfPen(1)+vfFrameBlack,
icon: shapesBitmap, //square, roundrect, circle, triangle
iconBBox: {top: 0, left: 0, right: 100, bottom: 0},
numIndices: 4,
IndexClickScript: func(currIndex)
   begin
   SetValue(theText, 'text, shapeNameArray[currIndex]);
   end,

[p. 5-85]
// set highlight to first item on entry
        curIndex: 0,
        shapeNameArray: ‘["Square", "Oval", "Circle", "Triangle"]
        ...}

Overview Protos
        The protos in this section are used to create overviews of data; they include
        some protos specifically designed to display names from the Names soup.

        protoOverview
        This proto provides a framework for doing an overview view of data in an
        application. Each item in the overview has one line; the user can scroll the
        list and pick individual items or multiple items in the list.
        Each entry in the list is a set of shapes is created by the client application.
        Figure 5-38 is an example of a protoOverview list.

[p. 5-86]
Figure 5-38         Example of an overview list

Note that the ViewClickScript and ViewDrawScript methods are used
internally in the protoOverview and should not be overridden.

Slot descriptions
autoDeselect              Optional. If you set this to true, the item the user picks
                          in the overview does not remain highlighted when the
                          pen leaves it. Otherwise, when the pen leaves the item,
                          it remains highlighted.
viewBounds                Set to the size and location where you want the
                          overview to appear.
viewFlags                 The default is vVisible + vApplication +
                          vClickable.
cursor                    Optional. You probably need this if you want to use
                          protoOverview directly, rather than using
                          protoSoupOverview. This contains a cursor-like
                          object that performs the same functions as a soup
                          cursor. See “Using protoOverview” (page 6-24) in
                          Newton Programmer’s Guide for details.

[p. 5-87]
lineHeight     Optional. The default is 32, which specifies the height in
               pixels of each item in the overview.
selectIndent   Optional. Specifies the left margin within which
               selection highlighting and behavior occur. If an item is
               tapped within this margin, the default HitItem
               method calls the SelectItem method with the item
               index. The default, if you don’t supply this slot, is 18.
viewFont       Optional. The default setting is systemFont10Bold.
nothingCheckable
               Optional. If you don’t want checkboxes at all, set this
               slot to non-nil. None of the list items will be indented
               and the vertical line down the left side of the list will be
               removed.

SetupAbstracts
overview:SetupAbstracts(cursor)
A method that should be called from the ViewSetupChildrenScript as
the instantiator.
cursor                A cursor or cursor-like object.

Abstract
overview:Abstract(item, bounds)
This method should return a shape or shape list representing an item in the
overview. It is passed two parameters, the first an item obtained from the
cursor-like object passed to SetupAbstracts, the second a bounds frame
within which the returned shape should be placed.
The bounds value is not automatically offset by the selectIndent value.
Therefore, you should use selectIndent rather than bounds.left to make
certain that the shape returned fits in the frame.
item                  The item returned from the cursor-like object that was
                      passed to the SetupAbstracts method.
bounds                A bounds frame within which the returned shape
                      should be placed.

[p. 5-88]
CheckState
overview:CheckState(entry)
If the nothingCheckable slot is set to nil, the SetUpAbstracts method
calls CheckState for each entry. You can override CheckState to return
one of the following values:

Value                    Meaning
'notCheckable            Cannot be checked; don’t put a checkbox here.
nil                      Can be checked, but isn’t.
true                     Can be checked, and is.

CheckState returns nil by default (checkable, but not checked). If
checkboxes are specified, they are centered vertically based on the value in
the lineHeight slot.
entry                 A soup entry.

HitItem
overview:HitItem(hitIndex, xcoord, ycoord)
A method that is called when an item is tapped. The default method returns
non-nil if it handled the tap; that is, if it determined it should select the item
(if the tap was within the selectIndent margin). In general, you should
first call inherited:?HitItem, and handle the tap yourself only if the
inherited method returns nil.
hitIndex              The index to the item in the list (the first one being zero).
xcoord                The X coordinate of the tap, relative to the left edge of
                      the item that was tapped.
ycoord                The Y coordinate of the tap, relative to the top edge of
                      the item that was tapped.
Note that hitIndex is relative to the displayed items, not the total items. You
need to track what the real “top” index is, as shown in the following example:

[p. 5-89]
func(hitIndex, xcoord, ycoord)
begin
    if xcoord < selectIndent then
    inherited:HitItem(hitIndex, xcoord, ycoord) ;
    else begin
       hitIndex := hitIndex + saveIndex;
       print("hit item: " & hitIndex) ;
       :Dirty(); // refresh the view
    end ;
end

Notice that this code assumes you have a value saveIndex that can be
added to the the hitIndex to find the index of the actual item.

IsSelected
overview:IsSelected(item)
item                  The entry that the user tapped.
Return true if the item is selected (the checkbox is checked in the overview).
Note that selected is different from highlighted or hit.

Scroller
overview:Scroller(numItems)
Scrolls the contents of the overview. The default method does nothing. If
overridden, Scroller should cause the SetupAbstracts method to be
called again, for example, by calling RedoChildren.
numItems              The number of items to scroll; a negative value means
                      “scroll upwards.”

SelectItem
overview:SelectItem(hitIndex)
SelectItem is called each time the checkbox for an item is tapped. You
must provide this method if SelectIndent is greater than 0. It should

[p. 5-90]
implement a way of remembering selected items, so the user can file or route
the selected items at a later time and also perform whatever record keeping
is required to toggle the selected state of the item at hitIndex. The hitIndex is
relative to the displayed items, not the total items; you need to track what the
real “top” index is.
hitIndex              An integer identifying an item relative to top of
                      displayed items.

ViewSetupChildrenScript
overview:ViewSetupChildrenScript()
You must provide this method. You must send the SetupAbstracts
message from this script. Note that SetupAbstracts is expecting a cursor
or cursor-like object. See “Using protoOverview” (page 6-24) in Newton
Programmer’s Guide, for a discussion of how to create a cursor-like object.

protoSoupOverview
This proto is similar to protoOverview, but is designed to work with data
that consists of soup entries. It expects each overview item to be a soup entry
whether or not the cursor itself is an ordinary soup cursor. Figure 5-39 shows
an example of this proto.

[p. 5-91]
Figure 5-39         Example of a soup entry proto

A default ViewSetupChildrenScript method calls SetupAbstracts,
passing the cursor in the cursor slot. If you override this method, you
should call the inherited method once you’ve set up the cursor slot.

Slot descriptions
cursor                    Required. Set this slot to a cursor describing your
                          entries. Initialized in ViewSetupFormScript.

[p. 5-92]
All other slots in protoSoupOverview are the same as in protoOverview.

Scroller
overview:Scroller(numItems)
This optional method scrolls the overview, with respect to the specified
cursor (in the cursor slot). The default is to take an integer and move the
cursor forward (positive) or backward (negative). If you try to move the
cursor forward past the end, the last item is returned. If you try to move the
cursor backward before the first item, the first item is returned.
numItems              The number of items to scroll; a negative value means to
                      scroll upwards.

SelectItem
overview:SelectItem(index)
This method remembers selected items, doing the right thing with respect to
the specified cursor (in the cursor slot). It keeps a list of the selected items
by getting entry aliases for them, hence the need for the items to be real soup
entries.
index                 The index of an item in the overview. The first item is 0.

Abstract
overview:Abstract(entry, bounds)
This required method should return a shape or shape list representing an
item in the overview.
entry                 The entry returned from the cursor that was passed to
                      the SetupAbstracts method.
bounds                A bounds frame within which the returned shape
                      should be placed.

[p. 5-93]
IsSelected
overview:IsSelected(entry)
This method returns non-nil if the specified entry is currently selected.
entry                 An entry from the cursor.

ForEachSelected
overview:ForEachSelected(function)
This method calls the specified function once for each entry that is currently
selected. The function is passed one argument, the entry.
function              A function object.

protoListPicker
This proto provides a scrollable list of items, from either a soup or an array
(or both), from which one or many items may be chosen. The list is built from
a soup, using a cursor. By default, this proto queries the “Names” soup, but
you can change it to query a different soup.
The selections are intended to be persistent, so enough information from
soup entries is maintained to allow the selection to be displayed even if the
soup is removed.
The protoListPicker proto is based on a view of the clView class.
The viewFlags, viewBounds, viewJustify, and viewFormat slots can
be overridden at will. The ViewScrollUpScript and
ViewScrollDownScript methods are provided for the developer to
invoke.
The following slots and methods are used internally:
ViewSetupChildrenScript, ViewDrawScript, ViewQuitScript,
fOpenEditView, nowShowing, fBorder, cursor, myQuerySpec,
fCurrentKey, MarkCursorPosition, filterLabels,
SetupFiltering, SetupCursor, RedoCursor, GetTargetInfo,
FilterChanged, folderTabs, AZtabs, and listBase.

[p. 5-94]
See “Using protoListPicker” (page 6-26) in Newton Programmer’s Guide for an
example of this proto and a discussion of using it.

Slot descriptions
declareSelf    Set to 'pickBase.
defaultJustification
               The default is vjParentFullH + vjParentTopV
viewFlags      The default is vVisible + vApplication
               +vClickable.
viewBounds     Set to the size and location where you want the list of
               scrollable items to appear.
lineHeight     Optional. Set to the height, in pixels, of each line in the
               list. The default setting is the maximum of the font
               height and the checkmark height.
listFormat     Optional. Specify viewFormat flags to be used for the
               viewFormat slot of the list child view. The default
               setting is vfFrameGray + vfPen(1).
pickerDef      Required. A frame used to determine the overall
               behavior of the list picker. This frame should be based
               on protoNameRefDataDef or
               protoPeopleDataDef. For an example, see “Using
               the Data Definitions Frame in a List Picker” (page 6-29)
               in Newton Programmer’s Guide
selected       Required. An array of references. Set this slot in the
               ViewSetupFormScript method if you want the list to
               be displayed with one or more items preselected.
               Note that the name reference data definition contains
               the _unselected slot, which can be used to override
               the preselection of individual items (even though they
               are in the selected array).
               While the list picker is open, the selected list is not valid
               until the picker’s ViewQuitScript has run. Any
               operations on the data should be postponed, either by
               using the 'postQuit deferral mechanism, or by calling
               the inherited ViewQuitScript method before your
               own operations.

[p. 5-95]
soupToQuery     Optional. A string specifying the union soup to query,
                or a function that returns a soup. This slot overrides any
                soup specified in the data definition. By default, no
                soup is queried.
querySpec       Passed to the query routine. The tagSpec slot is
                replaced internally, and the validTest may be
                enhanced internally to allow the checkbox filtering and
                folder support. This slot overrides any querySpec
                specified in the data definition.
suppressNew     Optional. If this slot is present and its value is non-nil,
                the New button is not drawn.
suppressScrollers
                Optional. If this slot is present and its value is non-nil,
                the up and down scroll arrows are not drawn.
suppressAZTabs Optional. If this slot is present and its value is non-nil,
                the a-z tabs are not drawn.
suppressFolderTabs
                Optional. If this slot is present and its value is non-nil,
                the folder tabs are not drawn.
suppressSelOnlyCheckbox
                Optional. If this slot is present and its value is non-nil,
                the Selected Only checkbox is not drawn.
suppressCloseBox
                Optional. If this slot is present and its value is non-nil,
                the close box is not drawn.
suppressCounter
                Optional. Suppresses the text at the bottom right
                indicating how many items are selected
reviewSelections
                Optional. If present and non-nil, and if
                singleSelect is nil, when the picker is opened with
                preselected items, the Selected Only checkbox is
                checked.
readOnly        Optional. If present and non-nil, constrains the
                interface so that the currently selected list can be
                viewed but not changed. All taps in the body of the

[p. 5-96]
picker are ignored, the New button and Selected Only
               checkbox are hidden, and the checkboxes are
               suppressed.
dontPurge      Optional. If present and non-nil, prevents unselected
               name references from being stripped out of the selected
               array when the picker is closed. You may also specify
               this slot in the data definition.
soupChangeSymbol
               The symbol to use in the RegSoupChange message; by
               default, its 'listpicker.
The list picker automatically registers notification of soup change in the soup
it will query. By default, only the SoupEnters and SoupLeaves messages
are handled. To handle any other messages, or to override the default
behavior for the SoupEnters or SoupLeaves change types, add a slot
whose name is the changeType you wish to support, and make its value a
function of a soupName and the changeData. This function will be called
when the soup notification is received with that changeType.See Table 9-1
(page 9-15) for a list of available changeType values.

SoupEnters
picker:SoupEnters(soupName, changeData)
Called when the list picker is notified that the soup has changed and the
changeType is 'soupEnters. This means that the soup has become available.
By default, redisplays the cursor contents.
soupName              The name of the soup that has become available.
changeData            The soup itself.

SoupLeaves
picker:SoupLeaves(soupName, changeData)
Called when a soup becomes unavailable. This method synchronizes the
cursor in case it was pointing to an entry removed with a soup and then
refreshes the list.
soupName              The name of the soup that has become unavailable.

[p. 5-97]
changeData            The soup itself. Note that you shouldn’t use this soup,
                      since this message means it is no longer available.

SetNowShowing
picker:SetNowShowing(value)
Sending this message is equivalent to tapping the Selected Only button.
value                 A symbol, where 'all means show all entries and
                      'selected means show only selected entries.

GetSelected
picker:GetSelected(activeOnly)
This method returns a clone of the selected array.
activeOnly            A Boolean which, if non-nil, returns an array that is
                      stripped of any _unselected name references.

protoNameRefDataDef
The protoListPicker proto is driven in large part by the data definition
specified in the pickerDef slot. The protoNameRefDataDef proto is
provided for creating your own data definitions.
Figure 5-40 (page 5-106) shows an example of a protoListPicker whose
data definition is based on protoPeopleDataDef.
All calls to methods in the pickerDef slot are handled by sending the
message to the frame itself, so the methods described below can use
inherited functions and store data in the frame as needed.

Slot descriptions
name                  The name that appears in the top-left corner of the
                      picker. The default value in Newton devices with
                      English ROMs is “Names”.
class                 A symbol specifying the class to which all name
                      references should be set; the default value is 'nameRef.

[p. 5-98]
entryType             When a soup entry is created, its class should be set to
                      this type. The makeNameRef routine should respect
                      this slot.
columns               An array of column specifications; for details, see
                      “Column Specifications” (page 5-3); for an example, see
                      “Specifying Columns” (page 6-29) in Newton
                      Programmer’s Guide. The default is a single, full-width
                      column whose fieldPath is 'name.
singleSelect          Optional. If this slot is present and its value is non-nil,
                      only a single item at a time can be selected from the list.
                      (Selecting additional items deselects the original.)
                      Do not pre-load the selected slot with multiple
                      selected name references and then specify
                      singleSelect.
soupToQuery           A string specifying the union soup to query or a
                      function returning a soup. All data displayed is
                      retrieved from this soup.
querySpec             Passed to the query routine. The tagSpec slot is
                      replaced internally, and the validTest may be
                      enhanced internally to allow the checkbox filtering and
                      folder support. By default all Names entries are
                      displayed.
validationFrame
                      A validation frame acceptable to the ValidityCheck
                      system global function. Used by the default
                      ValidityCheck method. The default value is nil.

MakeCanonicalNameRef
dataDef:MakeCanonicalNameRef(object, dataClass)
Creates and returns a name reference with no application-specific slots. This
method should not be overridden, but can be called if needed.
object                An entry, an alias, a name reference, a frame, or nil.
dataClass             Optional. The class of the entry.

[p. 5-99]
MakeNameRef
dataDef:MakeNameRef(object, dataClass)
Creates a name reference with one additional slot name (by calling
MakeCanonicalNameRef). Overrides of this method should generally call
MakeCanonicalNameRef and fill in the slots that are needed.
If you are using protoListPicker to browse an array, this method should
be overridden to add the slots returned by MakeCanonicalNameRef to the
items in the array. To remove these slots, use the PrepareToAdd method.
object                An entry, an alias, a name reference, a frame, or nil.
dataClass             Optional. The class of the entry. If this is not specified,
                      it’s taken from the data definition.

Get
dataDef:Get(object, fieldPath, format)
Returns a value from the specified object, retrieved from the column
specification.
object                An entry, an alias, a name reference, a frame, or nil.
fieldPath             A symbol uniquely identifying the field that should be
                      displayed in this column. This symbol is used by the list
                      picker to retrieve the data, and (in most cases and
                      certainly the default case) is the actual path in the entry
                      to the data field desired. However, it is possible to use
                      the symbol purely as a marker—for example if the
                      particular data required is a calculated aggregate of a
                      number of data fields—as long as all the routines in the
                      data definition that use this symbol are overridden to
                      recognize this usage.
format                Determines the value returned; possible values are
                      'text, 'sortText, or nil. If nil, the actual field is
                      desired. If 'text, a text representation is requested. The
                      value'sortText should be used only for the first

[p. 5-100]
column in the columns array. For example, assume the
                      following is defined:

local aName := '{first: "Cindy", last: "Peters"};
The result of calling the default Get method

[:Get(aName, 'name, format)]
depends on the value of the format parameter:
'text                 "Cindy Peters"
'sortText             "Peters, Cindy"
nil                   {first: "Cindy", last: "Peters"}
If the first column specification has fieldPath = 'fruitType, the
overridden Get function should support 'sortText for 'fruitType, but
all other fields need only support nil and 'text.

GetPrimaryValue
dataDef:GetPrimaryValue(object, format)
Called by the default Get method to retrieve the data. The default method
returns nil.
object                An entry, an alias, a name reference, a frame, or nil.
format                Determines the value returned; see Get method for
                      details.

HitItem
dataDef:HitItem(tapInfo, context)
Called when the user taps in the picker. This method should return either a
reference to a view opened as a result of the tap, or nil. If a view is opened,
all tap processing by the list picker is suppressed until the data definition
passes control back to the list picker by calling context:Tapped(action);
described on page 5-102.

[p. 5-101]
tapInfo               A frame containing the following slots:
                      nameRef   The name reference that was tapped.
                      tapIndex  The visible index of the name reference, or
                                nil for “new.”
                      bbox      The bounding box for the cell that was
                                tapped.
                      fieldPath The fieldPath for the column tapped,
                                or 'new if it was the New button.
                      editPaths All columns for this list.
                      popup     Used in pop-up processing.
context               The view handling the tap.

MakePopup
dataDef:MakePopup(object, fieldPath)
Returns nil or an array suitable for passing to the PopupMenu method. If
the value of an item in the pop-up view is different from the item slot, the
slot value should hold the proper value. If the item is to open the editor, the
value slot should be the symbol 'openeditor. This method is called by
the list picker to determine when to precede a column with a diamond
character. If you override the default HitItem method, this method should
return non-nil to get the diamond character.
If an array is returned, it is popped up by PopupMenu. If nil is returned, the
HandleTap method is called.
object                An entry, alias, a name reference, a frame, or nil.
fieldPath             A symbol uniquely identifying the field that should be
                      displayed in this column. This symbol is used by the list
                      picker to retrieve the data, and (in most cases and
                      certainly the default case) is the actual path in the entry
                      to the data field desired.

[p. 5-102]
Tapped
context:Tapped(action)
Call this method from the HitItem method to indicate that a tap has been
handled.
action                A symbol indicating what action to take in response to a
                      tap. The following values can be specified:
                      'select        Select the item.
                      'toggle        Toggle between selected and unselected
                                     state.
                      nil            Do nothing.

New
dataDef:New(tapInfo, context)
Called when the user taps the New button. This method should return either
a reference to a view opened as a result of the tap, or nil. If a view is
opened, all tap processing by the list picker is suppressed until the data
definition passes control back to the list picker by calling
context:Tapped(action).
If a validationFrame slot is provided, the default New method opens a
label input line slip (as in the default editing for an item) allowing editing of
a new entry with one child view for each column in the picker.
tapInfo               A frame containing the following slots:
                      nameRef   The name reference that was tapped.
                      tapIndex  The visible index of the name reference, or
                                nil for “new.”
                      bbox      The bounding box for the cell that was
                                tapped.
                      fieldPath The field path for the column tapped, or
                                'new if it was the New button.
                      editPaths All columns for this list.
                      popup     Used in pop-up processing.

[p. 5-103]
context               The view handling the tap.

DefaultOpenEditor
dataDef:DefaultOpenEditor(tapInfo, context, why)
You can call this method to open an edit view, for editing an existing record
or in response to a tap on the New button.
The DefaultOpenEditor method causes a call to either
DefaultEditDone or DefaultNewDone when the edit slip is closed.
tapInfo               A frame containing the following slots:
                      nameRef   The name reference that was tapped.
                      tapIndex  The visible index of the name reference, or
                                nil for 'new.
                      bbox      The bounding box for the cell that was
                                tapped.
                      fieldPath The field path for the column tapped,
                                or'new if it was the New button.
                      editPaths All columns for this list.
                      popup     Used in pop-up processing.
context               The view handling the tap.
why                   A symbol that can be either 'edit or 'new.

OpenEditor
dataDef:OpenEditor(tapInfo, context, why)
You can add this method and call it instead of DefaultOpenEditor if you
need more flexibility than is provided by DefaultOpenEditor. You also
need to draw the layout for each editor you need.
The arguments and return value are as per DefaultOpenEditor. See
“Validation and Editing in protoListPicker” (page 6-31) in Newton
Programmer’s Guide for an example.
tapInfo               A frame containing the following slots:
                      nameRef        The name reference that was tapped.

[p. 5-104]
tapIndex  The visible index of the name reference, or
                                nil for “new.”
                      bbox      The bounding box for the cell that was
                                tapped.
                      fieldPath The field path for the column tapped,
                                or'new if it was the New button.
                      editPaths All columns for this list.
                      popup     Used in pop-up processing.
context               The view handling the tap.
why                   A symbol that can be either 'edit or 'new.

NewEntry
dataDef:NewEntry(nameRef, label)
Returns a new soup entry, filled in as much as possible from the name
reference passed in, and with the tags slot set appropriately so that the entry
is in the current folder. The new entry’s class slot is given the value specified
by the cardType slot in the data definition.
nameRef               Holds the new soup information.
context               The view handling the tap.

Note
If the soup doesn’t exist, this method fails silently. ◆

ModifyEntry
dataDef:ModifyEntry(nameRef, fieldPath)
Returns the modified entry. Sets the field named by fieldPath in the
underlying soup entry for the name reference. It then calls
EntryChangeXmit on the entry.
nameRef               The name reference for the entry that underwent the
                      modifications.
fieldPath             The array of the paths into the nameRef that changed.

[p. 5-105]
Validate
dataDef:Validate(nameRef, pathArray)
You can add this method if you want to deal with nested soups or otherwise
need more flexibility than you get when you use the ValidateFrame slot.
This should return an array of paths that failed, or an empty array.
nameRef               Name reference to validate.
pathArray             Array of paths to validate in the name reference.
Validate each path in pathArray in the given nameRef. Accumulate a list of
paths that are not valid and return them. See “Validation and Editing in
protoListPicker” (page 6-31) in Newton Programmer’s Guide for an example.

protoPeopleDataDef
The protoPeopleDataDef, which is based on the
protoNameRefDataDef, is the basis of the built-in data definitions used by
protoPeoplePicker and protoMeetingplacePicker.
Figure 5-40 shows an example of a protoListPicker whose data
definition is based on protoPeopleDataDef.

[p. 5-106]
Figure 5-40         A protoListPicker based on protoPeopleDataDef

Slot descriptions
entryType               When a soup entry is created, its class should be set to
                        this type. The makeNameRef routine should respect this
                        slot. The default value is 'person.
soupToQuery             A string specifying the union soup to query or a
                        function returning a soup. All data displayed is

[p. 5-107]
retrieved from this soup. By default the Names soup is
               queried.
primaryPath    Optional. Symbol used to indicate that a specific column
               is the primary path. The primary path is treated
               specially in that the data displayed can be retrieved
               from multiple source slots; that is, the primary path for
               a card is the name, but for a company card the name
               data comes from the company slot. The mapping of
               where the data comes from is specified by the
               primaryPathMapper.
primaryPathMapper
               Optional. A frame where each slot maps an entry class
               to the slot from which the data for the primary path
               should be retrieved. So, for example, the
               primaryPathMapper for the cardfile is
               {person: name,
               owner: name,
               company: company,
               group: group,
               worksite: place,}
superSymbol    (Used exclusively to support routing.) Used as usual for
               dataDefs. However, if the superSymbol is
               'groupTransport, the list picker type defined by this
               nameRef is available as one of the routing choices in the
               group card in the Names application. The name
               displayed in that application is the value of the name
               slot in the data definition.
routePath      (Used exclusively to support routing.) Used by the
               GetRoutingInfo function to determine which
               nameRef slot contains the routing information.
The protoPeopleDataDef uses the methods described in the following
sections. The additional methods GetRoutingInfo,
GetItemRoutingFrame, GetRoutingTitle, and PrepareForRouting
are used exclusively to support routing. They can be ignored if the data
definition is not intended for routing or can be overridden if necessary.

[p. 5-108]
Equivalent
dataDef:Equivalent(nameRef1, nameRef2, pathArray)
This method compares the data in two name references and returns an array
of all paths that contain nonequivalent (in terms of what is displayed) values.
The default method handles strings and immediates; anything more
sophisticated should be overridden here.
nameRef1              A name reference.
nameRef2              A name reference.
pathArray             An array of paths.
If you are using the default editing methods with a slot containing a frame,
you need to override this method as well as provide a validationFrame
(or override the Validate method). The ModifyEntry method is not
responsible for deciding if an entry should be modified; when it is called, all
the paths specified in the fieldPath parameters have been changed and
should be entered properly in the appropriate Names soup entry.

Validate
dataDef:Validate(nameRef, pathArray)
This method returns an array of invalid paths.
nameRef               A name reference.
pathArray             An array of paths.

ModifyEntryPath
dataDef:ModifyEntryPath(nameRef, entry, path)
This method handles the modification of currently defined Names soup
entries. For nonprimary paths, it sets
entry.(path) := nameRef.(path). For the primary path (phone
numbers, e-mail addresses and so on), it sets the sortOn and class slots
correctly.

[p. 5-109]
In other words, you should override ModifyEntry as appropriate, iterate
across the paths, write through those for which entry.(path) :=
nameRef.(path) isn’t sufficient (other than the primary path), and call the
inherited ModifyEntryPath for all the others.
nameRef               A name reference.
entry                 A Names soup entry.
nameRef               A field path.

GetRoutingInfo
dataDef:GetRoutingInfo(object)
This method retrieves all the routing information for an item. By default, this
method just calls GetRoutingFrame on the item. However, if the item is a
group, this method iterates across each member, as returned by Get(item,
routePath, nil), and recursively calls GetRoutingInfo for each member.
object                An entry, alias, name reference, frame, or nil.

GetItemRoutingFrame
dataDef:GetItemRoutingFrame(item)
This method is required for transport name references. It is called by the
GetRoutingInfo method to convert the specific routing information into a
form acceptable by the transport.
entry                 The name reference of the entry from which to get the
                      routing information.

GetRoutingTitle
dataDef:GetRoutingTitle(objects, width, font)
Similar to the GetRoutingInfo method, GetRoutingTitle is called by
the transport code to create a string to display as the target of the transport.
The string that is displayed is retrieved from the primaryPath slot.
objects               A name reference, an array of name references, or nil.

[p. 5-110]
width                 The maximum length of the string, as specified in
                      number of pixels.
font                  The font in which the string is rendered.

PrepareForRouting
dataDef:PrepareForRouting(nameRef, fieldPath, format)
This method is called to strip any information that is context specific (aliases,
for instance) from the specified name reference.
object                A name reference.

protoPeoplePicker
This proto implements a picker showing names from the Names application,
along with associated phone numbers, fax numbers, or email addresses. In
cases where several choices are possible, the picker allows selection using a
pop-up selector. The proto also allows the user to add new entries, or
additional information for existing entries.
This proto works with the data definition registry, using predefined data
definitions to implement the picker behavior.

Slot descriptions
class                 A symbol specifying the type of data to display, and the
                      data definition used to display it. You can specify the
                      following values:
                      |nameRef.people|             names
                      |nameRef.phone|              phone numbers
                      |nameRef.fax|                fax numbers
                      |nameRef.email|              e-mail addresses
selected              This slot is inherited by protoListPicker and
                      contains an array of name references for selected items.
                      These items may have been selected from the picker or
                      added by the user. Note that some clean-up is
                      conducted when the ViewQuitScript of
                      protoListPicker is called, so the selected array

[p. 5-111]
should be used only after this executes (in other words,
                      in a deferred send).
                      An array of name references may be passed in to the
                      picker when it is first opened to establish defaults for
                      the current item selections.
All other behavior is provided by the data definition; see
protoNameRefDataDef for details.

protoPeoplePopup
This proto is similar to protoPeoplePicker, but opens a pop-up view
containing the picker (instead of having the picker embedded in the
application).

Slot descriptions
class                 A symbol specifying the type of data to display, and the
                      data definition used to display it. You can specify the
                      following values:
                      |nameRef.people|             names
                      |nameRef.phone|              phone numbers
                      |nameRef.fax|                fax numbers
                      |nameRef.email|              e-mail addresses
selected              This slot is inherited by protoListPicker and
                      contains an array of name references for selected items.
                      These items may have been selected from the picker, or
                      added by the user. Note that some cleanup is conducted
                      when the ViewQuitScript of protoListPicker is
                      called, so the selected array should only be used after
                      this executes (in other words, in a deferred send or
                      'postQuit operation).
                      An array of name references may be passed into the
                      picker when it is first opened to establish defaults for
                      the current item selections.
context               Optional. The name of the view containing the
                      PickActionScript method.

[p. 5-112]
options               All slots in this frame are copied to the
                               protoListPicker view, so anything that can be
                               specified to protoListPicker can be specified in the
                               options slot. You can override any slot in the pop-up
                               view; for instance, the suppressNew slot.

         PickActionScript
         picker:PickActionScript(selected)
         This method is called when the pop-up view is closed.
         selected              The selected array.
         All other behavior is provided by the data definition; see
         protoNameRefDataDef for details.

Roll Protos
         These protos are used to implement roll views. A roll view consists of several
         discrete subviews, arranged vertically, one above the other. The roll can be
         viewed in overview mode, where each subview is represented by a
         single-line description. Any single view or all views can be expanded to full
         size.

         protoRoll
         This proto is used to create a roll-like view that includes a series of
         individual items (other views) that the user can see either as a collapsed list
         of one-line overview descriptions or as full-size views. When an overview
         line is tapped, all the full-size views are displayed, with the one that was
         tapped shown at the top of the protoRoll view. Each view occupies the full
         width of the protoRoll and the views are arranged one above the other.
         The user can then scroll through all the expanded views by using the
         universal scrollers (up and down arrows). The user can also tap the

[p. 5-113]
Overview button (the dot between the up and down arrows) to get back to
the overview list to select another item.
In the collapsed view, the items in the overview list are preceded by bullets.
Figure 5-41 shows an example of this type of view.

Figure 5-41         Example of a rolled list of items

The following protoRoll methods are defined internally:
ViewSetupChildrenScript, ViewScrollUpScript,
ViewScrollDownScript, ViewOverviewScript, GetOverview, and
ShowItem. If you need to use one of these methods, be sure to call the
inherited method also (for example,
inherited:?ViewSetupChildrenScript()), otherwise the proto may
not work as expected.
The protoRoll is based on a view of the clView class. It has no predefined
child views, though they are dynamically created at run time from the view
templates you place in the items slot.

Slot descriptions
viewFlags                 The default setting is vApplication + vClipping.
viewBounds                By default, the bounds are set to the entire screen,
                          beginning 16 pixel lines down from the top. This would
                          leave room for a title at the top if the protoRoll was
                          placed inside a protoApp.
items                     An array of templates that correspond to the items in
                          the list. Each of these should use protoRollItem as

[p. 5-114]
its proto. For details, see “protoRollItem” (page 5-119).
                      Because this slot cannot usually be set until run time,
                      you should set it in the ViewSetupFormScript
                      method.
allCollapsed          Optional. If this slot is set to a non-nil value, the roll is
                      initially displayed in a collapsed state; that is, only the
                      list of one-line overviews is displayed. If this slot is nil,
                      the roll is initially displayed in an expanded state. The
                      default is nil.
index                 This slot is used only when allCollapsed is set to
                      nil; that is, when the roll is initially displayed in an
                      expanded state. Items from the items array are
                      displayed in the roll beginning with the item at this
                      index.
declareSelf           Must be set to 'roll. This identifies the view that
                      should receive scroll and overview events. This view
                      must also be immediately enclosed by a parent view
                      that has the vApplication view flag set, in order for
                      scrolling and overview handling to operate properly.
Here is an example of a template using protoRoll:

myRoll := {...
_proto: protoRoll,
declareSelf: 'roll,
allCollapsed: true,
index: 0,
items: [
{_proto:protoRollItem,
height:50,
overview:"Overview of item 1",
viewBounds:{left:0,top:0,right:0,bottom:50},
stepChildren:[{_proto:protoStaticText,
            text:"This is the first test roll item",
            viewJustify: vjParentFullH + vjParentFullV,
            viewBounds:{left:0,top:0,right:0,bottom:0},

[p. 5-115]
viewfont:ROM_fontSystem12 }],
},
{_proto:protoRollItem,
height:200,
overview:"Overview of item 2",
viewBounds:{left:0,top:0,right:0,bottom:200},
stepChildren:[{_proto:protoStaticText,
            text:"This is the second test roll item",
            viewBounds:{left:0,top:0,right:0,bottom:0}
}],
},
{_proto:protoRollItem,
height:200,
overview:"Overview of item 3",
viewBounds:{left:0,top:0,right:0,bottom:200},
stepChildren:[{_proto:protoStaticText,
            text:"This is the third test roll item",
            viewBounds:{left:0,top:0,right:0,bottom:0}
}],
},
{_proto:protoRollItem,
height:50,
overview:"Overview of item 4",
viewBounds:{left:0,top:0,right:0,bottom:50},
stepChildren:[{_proto:protoStaticText,
            text:"This is the fourth test roll item",
            viewBounds:{left:0,top:0,right:0,bottom:0}
}],
}],
...};

[p. 5-116]
protoRollBrowser
This proto is similar to protoRoll, except that the protoRollBrowser is
an entirely self-contained application. It is based on the protoApp proto, so
it has a title and a status bar. Also, it need not be contained in another view.
The protoRollBrowser works exactly like the protoRoll in other
respects. Figure 5-42 shows an example of a protoRollBrowser view in its
collapsed and expanded states:

[p. 5-117]
Figure 5-42         Example of a collapsed and expanded rolled list of items

[p. 5-118]
The protoRollBrowser uses the protoApp proto. A protoRollBrowser
has the following three child views:
■   A roll view, based on protoRoll. This view occupies most of the parent
    view, except for the title and status bar areas.
■   A title, based on protoTitle.
■   A status bar, based on protoStatus.

Slot descriptions
viewBounds            Set to the size and location where you want the roll to
                      appear. By default it is centered horizontally within its
                      parent view.
viewJustify           Optional. The default setting is vjParentCenterH.
viewFormat            Optional. The default setting is vfFillWhite +
                      vfFrameBlack + vfPen(1) + vfInset(1) +
                      vfShadow(1).
title                 A string that is the title. This title appears in a title bar
                      at the top of the roll. (It uses protoTitle to create the
                      title.)
rollItems             An array of templates that correspond to the items in
                      the list. Each of these should use protoRollItem as its
                      proto. Because this slot cannot usually be set until run
                      time, you should set it in the ViewSetupFormScript
                      method.
rollCollapsed         Optional. If this slot is set to a non-nil value, the roll is
                      initially displayed in a collapsed state; that is, only the
                      list of one-line overviews is displayed. If this slot is nil,
                      the roll is initially displayed in an expanded state. The
                      default is non-nil.
rollIndex             This slot is used only when rollCollapsed is set to
                      nil; that is, when the roll is initially displayed in an
                      expanded state. Items from the items array are
                      displayed in the roll beginning with the item at this
                      index.

[p. 5-119]
declareSelf           Do not change. This slot is set by default to 'base. This
                      identifies the view to be closed when the user taps the
                      close box.
Here is an example of a template using protoRollBrowser:

myRollBrowser := {...
_proto: protoRollBrowser,
title: "My RollBrowser",
rollCollapsed: true,
declareSelf: 'base,
rollitems: [
{_proto:protoRollItem,
height:50,
overview:"Overview of item 1",
viewBounds:{left:0,top:0,right:0,bottom:50},
stepChildren:[{_proto:protoStaticText,
             text:"This is the first test roll item",
             viewJustify: vjParentFullH + vjParentFullV,
             viewBounds:{left:0,top:0,right:0,bottom:0},
             viewfont:ROM_fontSystem12 }],
}, // ... and so on
],
...};

protoRollItem
This proto is used for one of the views in a roll (based on protoRoll or
protoRollBrowser). You should specify an array containing one or more
views based on protoRollItem. Each item in the array represents one of
the views in the roll.
The protoRollItem is based on a view of the class clView.
Note that the protoRollItem proto is not used by picking it from the view
palette in NTK. You use this proto by writing a textual description of your
template, referring to this proto in the _proto slot of your template frame.

[p. 5-120]
You write one template frame for each item to be shown in the roll, and
place them all in an array in the items slot of the roll. See protoRoll for an
example.

Slot descriptions
viewBounds            Typically, you set the bounds to 0, 0, 0, height. The
                      first three bounds parameters are not needed because
                      the view is positioned below the previous child and
                      fully horizontally justified within the roll. However,
                      you can specify values other than zero to indent the
                      view from the sides of its parent or to separate it from
                      its preceding sibling, but keep in mind how the
                      viewJustify setting affects the interpretation of the
                      viewBounds values. For more information on the
                      viewJustify slot, see “View Alignment” (page 3-13)
                      in Newton Programmer’s Guide.
viewFormat            Optional. The default setting is vfFillWhite +
                      vfFrameBlack + vfPen(1).
viewJustify           Optional. The default setting is vjSiblingBottomV
                      + vjParentFullH.
overview              A string that is the one-line overview to be displayed
                      for this view when the roll is collapsed and only the
                      overview list is shown.
height                Set to the height of the view, in pixels.
stepChildren          An array containing one or more child views that
                      belong to the view that is this particular roll item. These
                      are shown when this item is expanded (tapped by the
                      user, or scrolled to after the roll has already been
                      expanded). Typically, each child view uses a proto and
                      can include whatever slots are important for use with its
                      particular proto.

[p. 5-121]
View Classes
        The following view class is used to display an expandable text outline.

        Outline View (clOutline)
        The clOutline view class is used to display an expandable text outline.
        Figure 5-43 shows an example.

        Figure 5-43         Example of an expandable text outline

        The clOutline view class includes these features:
        ■   Multilevel outline (up to 15 levels), with each outline level indented from
            the previous one.
        ■   Headings that can be expanded (those that contain subheadings) are
            shown in bold automatically.
        ■   Headings the user can expand to show subheadings by tapping the
            heading. Another tap on the heading collapses it, hiding its subheadings.
        ■   Only one main heading can be expanded at a time. If the user taps a
            different heading, any other expanded heading is automatically collapsed,
            and the new heading is expanded.

[p. 5-122]
Slot descriptions
viewBounds            Set to the size and location where you want the view to
                      appear.
browsers              An array containing one frame item, List, which is
                      itself an array of the items to be shown in the outline.
                      Each outline item is a frame containing these slots:
                      level           The outline level of this item. “1” specifies
                                      a top-level heading, “2” specifies a
                                      second-level heading, and so on. This slot
                                      can be omitted for top-level items; it
                                      defaults to level 1. You can use up to 15
                                      levels.
                      name            A string that is the text to be shown in the
                                      outline. Tabs are not allowed in the text.
viewFont              Specify the font to be used for the text in the outline. It’s
                      best not to specify a bold font since bold is added
                      automatically for headings that have subheadings. If
                      you specify bold, all the text will be bold. The default
                      font is ROM_fontSystem10.
viewFlags             The default setting is vVisible + vClickable +
                      vReadOnly.
viewFormat            Optional. The default setting is nil.
clickSound            Optional. Specify a sound frame. This sound is played
                      when the user taps any item in the outline.

OutlineClickScript
outline:OutlineClickScript(index, unused)
This method is called whenever the user taps an item in the outline. This
function must return non-nil.
index                 The index of the outline item in the List array (inside
                      the browsers slot).
unused                Unused.

[p. 5-123]
Here is an example of a view definition of the clOutline class:

myOutline := {...
   viewclass: clOutline,
   viewFlags: vVisible+vClickable+vReadOnly,
   viewBounds: {left: 25, top: 56, right: 220,
               bottom: 232},
   viewFont: ROM_fontsystem12,
   clickSound: ROM_flip,
   browsers: [{list: [
      {level:1, name:"My First Heading"},
      {level:2, name:"First level 2 head"},
      {level:2, name:"Another level 2 head"},
      {level:3, name:"Wow—a third level!"},
      {level:1, name:"Second main heading"},
      {level:2, name:"Section 2 subhead 1"},
      {level:2, name:"Section 2 subhead1"},
      {level:1, name:"Third main heading"},
      {level:2, name:"Last subhead"},
      ] }],
   OutlineClickScript: func(index, dummy)
      begin
      Print("You picked browser item " & index);
      true;
      end,
...};

Monthly Calendar View (clMonthView)
The clMonthView view class is used to display a monthly calendar.
Figure 5-44 shows an example of a monthly calendar view.

[p. 5-124]
Figure 5-44         Monthly calendar view

Selected days are highlighted with an inverted rounded rectangle. The
current day is shown in bold, if it appears in the month that is displayed.
Here is an example of a view definition of the clMonthView class:

theMonth := {...
   viewclass: clMonthView,
   viewBounds: {left: 58, top: 82, right: 186,
               bottom: 178},
   viewflags: vVisible+vClickable,
   labelFont: ROM_fontSystem9Bold,
   datesFont: ROM_fontSystem9,
   selectedDates: nil,
   ViewSetupFormScript: func()
      begin
      self.selectedDates := [Time()];
      end,
...}

These slots are of interest for a view of the clMonthView class:

Slot descriptions
viewBounds                Set to the size and location where you want the view to
                          appear.
selectedDates             Required. Initially, this slot must be set to an array
                          containing a single element that is a time value. (For

[p. 5-125]
example, you can use the Time function to return the
                      current time.) The month displayed is the month in
                      which this time value occurs. If the user makes a
                      selection of days in the month, this slot holds an array
                      of time values, one for each of the days selected. All
                      time values are represented as the number of minutes
                      passed since midnight, January 1, 1904.
year                  A read-only slot that holds an integer that is the year of
                      the month shown.
month                 A read-only slot that holds an integer that is the number
                      of the month shown (January=1, . . . , December=12).
viewFlags             The default setting is vVisible+vClickable.
viewFormat            Optional. The default setting is nil.
datesFont             Optional. The font used for the day numbers. The
                      current day’s date is shown in bold. The default font is
                      ROM_fontSystem9.
labelFont             Optional. The font used to label the days above the
                      dates. If you omit this slot or set it to nil, the day
                      labels are not shown. The default font from NTK is
                      ROM_fontSystem9Bold.
noSelection           Optional. You should set this slot to true if you do not
                      want the initial date highlighted (selected) when the
                      month view is first displayed. The default is nil.
singleDay             Optional. You should set this slot to true to force
                      single-day selection only (in which the user cannot
                      select multiple days). The default is nil, meaning that
                      multiple day selection is allowed.
Typically, the selectedDates slot resides in the parent view of the month
view and is found through inheritance when the month view is instantiated.
This allows the parent and its other child views to have access to the date
selection from the month view.
The following methods are of interest in clMonthView.

[p. 5-126]
MonthChangedScript
        monthView:MonthChangedScript()
        Called when the date selection changes.
        This method lets you take an action when the date selection changes. The
        new selected dates are stored in an array in the selectedDates slot.
        The return value of this method is ignored.

        ViewSetupFormScript
        monthView:ViewSetupFormScript()
        Called before the month view is opened.
        This method is set by default in NTK to the following line of code:

        self.selectedDates := [Time()];
        This code causes the view to display the current month when it is opened.

Pop-up Functions and Methods
        The following functions and methods are used in creating pop-up views.

        PopupMenu
        view:PopupMenu(pickItems, options)
        Creates a dynamic pop-up list view, or picker, from which one item can be
        selected.
        PopupMenu returns the picker view that it creates.
        pickItems             An array of items that you want to appear in the picker
                              list. The elements in the array appear with the first item
                              at the top of the list, continuing down to the last item. If
                              the list contains more items than can be shown on the
                              screen at one time, the user can scroll it to see more

[p. 5-127]
items. For more details on the items you can specify in
              the picker list, see the section “Specifying the List of
              Items for a Popup” (page 6-37) in Newton Programmer’s
              Guide.
              Often this is simply an array of strings to appear in the
              list.
              If you list items that include icons, be aware that
              PopupMenu scales the items to the maximum of the icon
              height and text height. You can force this to a desired
              value (for all items, except separators) by adding this
              option slot to the first item:

view:PopupMenu([{item: "first one", fixedheight:
               22}...)

              If you use icons in a list that can become large enough to
              scroll, you should specify the fixedHeight slot for
              every item.
              If you find the indentation and placement of your icons
              and text are ragged, you can provide an indent slot for
              the first item, which forces every item to be indented
              correctly; for example:

view:PopupMenu([{item: "first one", indent: 28}...)
              To insert a light or dark separator line between two
              items, place 'pickseparator or
              'picksolidseparator in the item list.
              To add a nonpickable item or place a mark next to an
              item, specify the item as a frame containing the
              following slots:
              item           The item string.
              pickable Specify non-nil if you want the item to
                             be pickable, or nil for not pickable.
                             Nonpickable items appear in the list but
                             are not highlighted and can’t be selected.
              mark           A character to be displayed next to the
                             item. You can specify a character with

[p. 5-128]
either a dollar sign followed by the
                                     character code ($\uFC0B, for example,
                                     produces the check mark symbol in the
                                     Espy font) or one of the character
                                     constants (kCheckMarkChar, for
                                     example).
options               A value that specifies where the pop-up menu appears.
                      There are a number of possible options. For button
                      pop-up views, specify nil; the pop-up view is placed
                      adjoining the view to which the PopupMenu message is
                      sent (not obscuring the button).
                      You can also specify a frame with two slots—left and
                      top—which define the top-left corner of the pop-up
                      view. The new view is placed relative to the view from
                      which PopupMenu is called (the parent). The left edge
                      of the new rectangle is inset left pixels from the left
                      side of the parent, and the top edge is inset top pixels
                      from the top edge of the parent.
                      You can also provide a 'bounds slot that is a bounds
                      frame that specifies, in local coordinates, the rectangle
                      next to which the pop-up view should appear.
When an item in a picker is selected, the system sends the
PickActionScript message to the view identified by self (the view
from which PopupMenu was called). You must define PickActionScript
as a method that accepts one parameter. The parameter passed to
PickActionScript is the array index of the item number selected in the
list (the first item has an index of zero).
If no item is selected—that is, if the user taps outside the picker to close it—
the PickCancelledScript message is sent to the view identified by self.
If you want to handle this message, define a method that accepts no
parameters, since none is passed.
SetItemMark and GetItemMark are two methods provided for picker
views. You can use them within the PickActionScript method (or

[p. 5-129]
elsewhere) to set and get the mark for an item. You call these methods as
follows:

popupView:SetItemMark()
popupView:GetItemMark()

where popupView is the view returned by the PopupMenu method. For
details on these methods, see protoPicker.
The picker view created by PopupMenu is automatically closed after the user
selects an item or taps outside the view.

Name Reference Functions
The following global routines are provided for working with name
references.

IsNameRef
IsNameRef(item)
This function returns non-nil if the specified item is a name reference (as
determined by the presence of an _alias slot).

AliasFromObj
AliasFromObj(item)
This function returns an alias, if possible. If the item is an alias, it is simply
returned. If the item is a soup entry, an alias to it is created and returned. If
the entry is a name reference, the alias to its entry is returned. In all other
cases, nil is returned.

EntryFromObj
EntryFromObj(item)
This function returns an entry if possible. Basically, it looks for an entry alias
and then tries to resolve the entry from it.

[p. 5-130]
ObjEntryClass
ObjEntryClass(item)
This function returns the class of the entry returned by the EntryFromObj
function.
