# Newton Programmer's Reference 2.0, Chapter 4: Stationery Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 4-1]
This chapter documents the data structures, protos, and functions relevant to
        using dataDefs and viewDefs.

Data Structure
        This section documents the viewDef frame.

        viewDef Frame
        You create a viewDef by basing it on a general view proto or class, such as a
        clView, and adding the slots specified here. Note that once the viewDef has
        been created it must be added to an application by using a
        newtStationeryView proto, as described in Chapter 4, “NewtApp
        Applications,” in Newton Programmer’s Guide.

        Slot descriptions
        type                 Required. The view types 'editor, 'viewer, and
                             'routeFormat are used by the system and the built-in
                             applications to collect specific kinds of viewDefs. For

[p. 4-2]
instance, the Newton routing code collects viewDefs of
                       type 'routeFormat (and 'printFormat, for
                       compatibility) and offers them as choices in the Format
                       picker within the routing slip. You may also define
                       custom types for your application.
symbol                 Required. A symbol that identifies this view for the
                       dataDef. One viewDef for each dataDef must have the
                       symbol slot set to 'default. This symbol is saved as a
                       convenient reference by which to retrieve the view.
name                   Required. A string that is used to build menus like the
                       Show menu. An example of a suitable value is "Note".
version                Required. This integer should match the version
                       number of the dataDef.
viewDefHeight          Required, except in card-style applications. An integer
                       that specifies a default height for applications that
                       display data in a roll format. This value is not used by a
                       card-style NewtApp application.
The following methods are used with viewDefs.

MinimalBounds
myViewDef:MinimalBounds(entry)
Returns the minimal enclosing bounding box for the data in a soup entry.
entry                  A soup entry.
In a viewDef, you must use the MinimalBounds method if the height of the
entry is dynamic, as it is in a paper roll-style application. This method is not
necessary for a card-style application, which has a fixed height. If the entry
size is static, use the viewDefHeight slot instead.

SetupForm
targetViewDef:SetupForm(entry, entryView)
Allows you to modify the data displayed by a viewDef before it is displayed.
This function is called by the ViewSetupFormScript method of the entry

[p. 4-3]
view containing the viewDef to be displayed. Override this method to
         modify the data before it’s instantiated.
         entry                  The target soup entry.
         entryView              The target view, in which the soup entry is about to be
                                displayed.

Protos
         This section describes the newtStationery proto, which is used to
         construct a dataDef, and the stationery button protos.

         newtStationery
         You use this proto as the template when constructing a dataDef. Its basic
         function is to create the infrastructure for specified kinds of data; it is not a
         view proto.

         Slot descriptions
         description            Optional. A string describing this dataDef’s data entry.
                                An example is "Lined note paper". This is used in
                                the Information slip (newtInfoBox proto), which is
                                seen when the icon on the header bar is tapped.
         height                 Required, except in card-style applications. This is the
                                default height used by viewers that display the data
                                type in a paper-roll format, like the built-in Notes
                                application. This value should match the value in the
                                viewDefHeight slot of the viewDef. It is not used by a
                                card-style NewtApp application.
         icon                   Optional; a bitmap frame. If you provide an icon for this
                                dataDef, it is used in the New menu (the
                                newtNewStationeryButton proto); the header bar
                                (newtEntryRollHeader); and in the Information slip

[p. 4-4]
(newtInfoBox proto), which is seen when the icon on
                       the header bar is tapped.
name                   Required. This string appears in the New button’s
                       picker to identify the dataDef. The New button
                       (implemented by the newtNewStationeryButton
                       proto) collects all the strings from the name slots of the
                       registered dataDefs that have the same superSymbol
                       slot value and displays them as items in the New picker.
                       For example, the Notes application uses the string
                       "Note" to identify one of its dataDefs.
symbol                 Required. A unique symbol that identifies the data type
                       (also known as the class) of the entries that are created
                       using this dataDef. The example in this chapter uses the
                       constant kDataSymbol, set to the value of
                       kAppSymbol, as the value of both this slot and an
                       optional class slot within the entry template.
                       The value of the symbol slot is used by a
                       newtStationery view to select the viewDef and
                       dataDef to use for a given entry.
superSymbol            Required. A unique symbol used to identify the
                       application with which this dataDef should be
                       associated. The value of this slot must match the value
                       of a superSymbol slot in the host application.
version                Required. This integer identifies the version number of
                       the viewDef.
The following methods are defined in newtStationery.

FillNewEntry
myDataDef:FillNewEntry(newEntry)
Returns a modified soup entry when given a new entry as returned by the
CreateBlankEntry method.
newEntry               A frame that is a soup entry, as returned by the
                       CreateBlankEntry method (page 3-5), which is
                       defined in the newtApplication.allSoups slot of a
                       NewtApp application.

[p. 4-5]
You should use this method to add a class slot value and the other
application-specific data structures you require to the entry. It is
recommended that you put application-specific data structures in a slot
embedded within the entry. For an example of this, see “Using
FillNewEntry” beginning on page 5-6 in Newton Programmer’s Guide.

MakeNewEntry
myDataDef:MakeNewEntry()
Returns a frame that will be added to some soup to make an entry. This
method is used only if FillNewEntry does not exist. However, it is useful if
you are creating stationery as an auto part instead of as part of a NewtApp
application. Furthermore, if the application using this dataDef has no
CreateBlankEntry method, then MakeNewEntry is called.

StringExtract
myDataDef:StringExtract(entry, nLines)
Called by overviews and Find to get a string description of an entry for
display in an overview. You must supply a version of this method that
creates a string description from your soup entry.
entry                  A soup entry.
nLines                 An integer specifying if your method should return one
                       or two lines of text.

TextScript
myDataDef:TextScript(item, target)
Extracts a text version of an entry for use by routing (for example, as an
e-mail message).
item                   The In/Out Box item frame. The data being routed is
                       stored in the body slot of this frame. Because the body
                       slot might contain an alias constructed by the Routing
                       interface, in order to access it you should always call the
                       ResolveBody routing format method (page 18-15) on

[p. 4-6]
item. ResolveBody returns the data in the body slot
                       whether or not it is referenced by an alias.
target                 The soup entry that is being routed.
This method must return a string containing the data you want to be routed
from the soup entry.

newtStationeryPopupButton
This button proto is used as the basis for both the
newtNewStationeryButton and the newtShowStationeryButton; the
former displays a list of dataDefs, and the latter a list of viewDefs.
The newtStationeryPopupButton is based on the protoPopupButton,
thus incorporating the necessary functionality for creating a picker for the
stationery buttons. It also includes the StatScript method, which you
must define to assign an action to a picker choice, and the SetUpStatArray
method, which you may override to intercept or tweak the stationery items
before they are displayed in the picker.
The methods BuildPopup and ViewSetupFormScript are defined
internally to newtStationeryPopupButton. If you need to use one of
these methods, be sure to call the inherited method first (for example,
inherited:?ViewSetupFormScript()); otherwise the proto may not
work as expected.

▲ WA R N I N G
Do not override the internally defined methods
ButtonClickScript, PickActionScript, and
PickCancelledScript. ▲

[p. 4-7]
Slot descriptions
text                   Required. A string that is the text displayed in the
                       button. An example is "New".
form                   Required. A symbol that determines which form of
                       stationery is shown in the picker. Specify either
                       'viewDef or 'dataDef.
symbols                Optional. Specifies the list of stationery to display in the
                       picker. This slot defaults to nil, which indicates that all
                       stationery of the kind indicated in the form slot are to
                       be displayed in the picker. If you don’t want all the
                       stationery, you can specify an array of unique symbols.
                       When collecting viewDefs, specify an array of dataDef
                       symbols in this slot. All viewDefs registered for those
                       dataDefs are collected. When collecting dataDefs,
                       specify an array of superSymbol symbols. In this case,
                       all dataDefs whose superSymbol slot matches one of
                       the specified symbols are collected.
types                  Required when the form slot is set to 'viewDef. This
                       slot indicates which types of viewDefs are to be
                       included in the picker. This slot must contain an array of
                       viewDef type symbols, for example: ['viewer,
                       'editor, 'symbolYouDefined].
                       This slot is ignored if the form slot is set to 'dataDef.
                       The default value of this slot is nil.
sorter                 Optional. The default is the symbol '|str<| for sorting
                       in alphabetical order. Set to nil to prevent sorting.
                       This slot can be set to any of the string sort tests defined
                       for the test parameter in “Sorted Array Functions”
                       (page 23-43).
shortCircuit           Optional. A Boolean that controls the pop-up behavior
                       of the button. This slot defaults to true. When it is set
                       to true and there is only one item in the stationery
                       picker array, the diamond normally displayed to the left
                       of the text in the button is not shown. Tapping the
                       button does not display a picker but instead causes the

[p. 4-8]
action to occur with the single item. Set this slot to nil
                       if you prefer a picker list with one item.
The following methods are defined in this proto.

SetUpStatArray
popupButton:SetUpStatArray()
Returns a list of stationery to display in the picker. Override this method to
change or intercept what is displayed in the picker.
The default method returns the stationery array to be used in the picker by
calling the GetDefs function (page 4-14) with the values you provide for the
form, symbols, and types slots as its parameters.

StatScript
popupButton:StatScript(stationeryItem)
Called when an item is chosen from the stationery picker. This method
should perform an action appropriate for the chosen stationery item.
stationeryItem         The stationery that corresponds to the item chosen from
                       the popup menu. It can be either a viewDef or a
                       dataDef, depending on which is specified in the form
                       slot.

newtNewStationeryButton
This proto implements the New button. This button collects the dataDef
stationery for your application and includes them in a picker that is
displayed when the user taps the New button. If an icon exists for a dataDef,
it is also displayed in the picker list, next to the stationery name.
If there is only one dataDef for your application, the default behavior of this
button is to hide the diamond that indicates it’s a picker. If more than one
dataDef exists for the application, the diamond appears at the left of the
button. You can control this behavior by changing the shortCircuit slot
(page 4-7). An example of this can be seen in the built-in Calls application,

[p. 4-9]
where the New button is used to create a New entry and display a blank
page. The Calls application menu bar is shown in Figure 4-1.

Figure 4-1          Calls application menu bar

When a picker item is chosen, the proto (through the StatScript method)
adds a new entry (defined by the dataDef) to the application soup and
displays the blank entry. If you wish to perform other actions when the user
chooses an item, override the StatScript method (inherited from the
newtStationeryPopupButton proto) and be sure to call the inherited
method in your code.
The newtNewStationeryButton picker that appears in the built-in Names
application is shown in Figure 4-2.

Figure 4-2          newtNewStationeryButton in Names

The newtNewStationeryButton proto is based on
newtStationeryPopupButton, and thus inherits its methods and slots.

newtShowStationeryButton
This proto implements the Show button. This button collects the viewDef
stationery for your application and includes them in a picker that is

[p. 4-10]
displayed when the user taps the Show button. If an icon exists for a
viewDef, it is also displayed in the picker list, next to the stationery name.
If there is only one viewDef for your application, the default behavior of this
button is to hide the diamond that indicates it’s a picker. If more than one
viewDef exists for the application, the diamond appears at the left of the
button. You can control this behavior by changing the shortCircuit slot
(page 4-7).
You should use a Show button when you want to be able to extend your
application with multiple views of the data. For instance, you may wish to
allow a choice between an informational view and an editable view, in which
the user can enter notes, as shown in Figure 4-3.

Figure 4-3          newtShowStationeryButton

When a picker item is chosen, that viewDef is displayed and a checkmark is
placed next to the picker item to indicate which is the current viewDef. If you
wish to perform other actions when the user chooses an item, override the
StatScript method (page 4-8) inherited from the
newtStationeryPopupButton proto, and be sure to call the inherited
method in your code.
The newtShowStationeryButton proto is based on
newtStationeryPopupButton, and thus inherits its methods and slots.
The following slot is different.

[p. 4-11]
Slot description
        types                  This slot indicates which types of viewDefs are to be
                               included in the picker. This slot must contain an array of
                               viewDef type symbols, for example: ['viewer,
                               'editor, 'symbolYouDefined].
                               The default value of this slot is ['viewer, 'editor].

        newtRollShowStationeryButton
        This Show button is based on the newtShowStationeryButton; this
        version is meant to be used within a page- or roll-style application. It has all
        the same slots and methods as newtShowStationeryButton.
        Again, if you wish to modify the StatScript method (page 4-8), make sure
        to call the inherited method.

        newtEntryShowStationeryButton
        This Show button is based on the newtShowStationeryButton; this
        version is meant to be used within the entry view of an application. Like the
        newtShowStationeryButton, it allows the user to change the viewDef
        being displayed. However, unlike that proto, this occurs for only the entry
        being displayed. This enables a different view for each entry. For instance,
        one entry might be a note, while another might be an information view.

Functions
        This section describes global functions used to register stationery
        components and retrieve information about them.

[p. 4-12]
RegDataDef
RegDataDef(dataDefSym, newDefTemplate)
Registers a dataDef with the system. The return value of this function is
undefined and you should not rely on it.
If you build an application using the NewtApp framework protos, the base
view proto, newtApplication, automatically registers any dataDefs you
create by using the values you put in its allDataDefs slot. For more
information see “Registering DataDefs and ViewDefs” beginning on
page 4-20 in Newton Programmer’s Guide.
dataDefSym             The symbol that uniquely identifies the dataDef you
                       wish to add to the system registry. The symbol is the
                       value of the dataDef’s symbol slot. An example of an
                       appropriate value is '|IOU:PIEDTS|
newDefTemplate         The dataDef template. If you’ve defined the dataDef in a
                       layout file in NTK, the template may be obtained with a
                       call like this:

                       GetLayout("iouDataDef");

UnRegDataDef
UnRegDataDef(dataDefSym)
Unregisters a dataDef registered by RegDataDef. The return value of this
function is undefined and you should not rely on it.
dataDefSym             The symbol that uniquely identifies the dataDef you
                       wish to remove from the system registry. The symbol is
                       the value of the dataDef’s symbol slot.

[p. 4-13]
RegisterViewDef
RegisterViewDef(viewDef, dataDefSym)
Registers a viewDef view template or routing format frame under the unique
identifying symbol of its corresponding dataDef in the system registry. The
return value of this function is undefined and you should not rely on it.
viewDef                The viewDef view template or routing format frame.
dataDefSym             The symbol identifying the dataDef associated with this
                       viewDef. This symbol corresponds to the class of data
                       with which this viewDef or routing format can be used.
If you build an application using the NewtApp framework protos, the base
view proto, newtApplication, automatically registers any viewDefs you
create by using the values you put in its allViewDefs slot. For more
information see “Registering DataDefs and ViewDefs” beginning on
page 4-20 in Newton Programmer’s Guide.
If you are building an auto part extension, use a line of code like the
following in its InstallScript function:

RegisterViewDef(GetLayout("defaultViewDef"),kDataSymbol);

UnRegisterViewDef
UnRegisterViewDef(viewDefSym, dataDefSym)
Removes a viewDef or routing format frame from the system registry. The
return value of this function is undefined and you should not rely on it.
viewDefSym             The symbol identifying the viewDef or routing format.
                       This is the value of the symbol slot in the viewDef or
                       routing format frame.
dataDefSym             The symbol under which the viewDef or routing format
                       was registered.

[p. 4-14]
GetDefs
GetDefs(form, symbols, types)
Returns an array of dataDef or viewDef stationery that match the specified
criteria.
form                   This symbol determines which of the stationery forms is
                       returned. Specify either 'viewDef or 'dataDef.
symbols                Specifies the list of stationery to return. Specify either
                       nil or an array of symbols. The value nil causes this
                       function to return all stationery of the kind indicated by
                       the form parameter. If you don’t want all the stationery,
                       you can specify an array of unique symbols to select
                       particular stationery.
                       When collecting viewDefs, specify an array of dataDef
                       symbols in this slot. All viewDefs registered for those
                       dataDefs are returned. When collecting dataDefs,
                       specify an array of superSymbol symbols. In this case,
                       all dataDefs whose superSymbol slot matches one of
                       the specified symbols are returned.
types                  Indicates which types of viewDefs are to be returned.
                       This parameter is used only when the form parameter is
                       set to 'viewDef. It is ignored if the form parameter is
                       set to 'dataDef.
                       When the form parameter is set to 'viewDef, types can
                       be nil or an array of symbols identifying viewDef
                       types to return. The symbols you specify in the array
                       may be any of the built-in symbols ('viewer, 'editor,
                       or 'routeFormat), or they may include symbols you
                       define. Here is an example of a types array: ['viewer,
                       'editor, 'symbolYouDefined].
                       Specifying a nil value causes this function to return
                       viewDefs of all types.

[p. 4-15]
GetDataDefs
GetDataDefs(dataDefSym)
Returns a dataDef, given the value of its symbol slot.
dataDefSym             The value of the symbol slot of a dataDef.
The following example uses the symbol defined for the built-in Notes
application:

GetDataDefs('paperroll)

{_proto: {symbol: NIL,
         superSymbol: NIL,
         name: "",
         description: "",
         icon: {@59},
         version: 0,
         height: 200,
         metadata: NIL,
         MakeNewEntry: <function, 0 arg(s) #4277B9,
         MinimalBounds: <function, 1 arg(s) #4277D9,
         SetupForm: <function, 2 arg(s) , #4277F9
         StringExtract: <function, 2 arg(s), #427819
         textScript: <function, 2 arg(s) #427839>},
   symbol: paperroll,
   name: "Note",
   superSymbol: notes,
   description: "Note",
   icon: {bits: <bits, length 76>,
            bounds: {#37B70D}},
   version: 1,
   metadata: NIL,
   MakeNewEntry: <function, 0 arg(s) #467251>,
   StringExtract: <function, 2 arg(s) #467271>,
   textScript: <function, 2 arg(s) #467291>}

[p. 4-16]
GetAppDataDefs
GetAppDataDefs(superSymbol)
Returns an application’s dataDefs when passed the value of the
superSymbol slot of that application.
superSymbol            The value of the superSymbol slot defined in an
                       application.

GetEntryDataDef
GetEntryDataDef(soupEntry)
Returns a dataDef for a given soup entry.
soupEntry              The soup entry whose dataDef you want to get.

GetEntryDataView
GetEntryDataView(soupEntry, viewDefSym)
Returns a viewDef for a given soup entry.
soupEntry              The soup entry whose viewDef you want to get.
viewDefSym             A symbol identifying a viewDef. This is the value of the
                       symbol slot of a viewDef.

GetViewDefs
GetViewDefs(dataDefSym)
Returns a frame containing the viewDefs that are registered for a particular
dataDef. If none are found, this function returns nil.
dataDefSym             A symbol identifying a dataDef. This is the value of the
                       symbol slot of a dataDef.

[p. 4-17]
GetDataView
GetDataView(dataDefSym, viewDefSym)
Returns a specific viewDef registered for a particular dataDef.
dataDefSym             A symbol identifying a dataDef. This is the value of the
                       symbol slot of a dataDef.
viewDefSym             A symbol identifying a viewDef. This is the value of the
                       symbol slot of a viewDef.
