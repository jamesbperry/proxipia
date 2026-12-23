# Newton Programmer's Reference 2.0, Chapter 3: NewtApp Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 3-1]
This chapter describes the NewtApp framework data types and prototypes
       (protos). The protos are divided into the following categories:
       ■   general application protos
       ■   slot view protos
       ■   labelled input-line protos

Required Code
       This section describes the required InstallScript and RemoveScript
       functions.

       Required InstallScript and RemoveScript Functions
       A NewtApp application has required InstallScript and RemoveScript
       functions that you must include in your application build so it can register

[p. 3-2]
properly for various system services. You may copy these functions directly
        from the following code:

        InstallScript := func(partFrame)
        begin
           partFrame.removeFrame := (partFrame.theForm):
                          NewtInstallScript(partFrame.theForm);
        end;

        RemoveScript := func(partFrame)
        begin
           (partFrame.removeFrame):NewtRemoveScript(removeFrame);
        end;

General Application Protos
        Included in this section are
        ■   data storage proto newtSoup
        ■   base view proto newtApplication
        ■   base view control protos
        ■   layout protos
        ■   entry view protos

        newtSoup
        This is the abstract proto (in other words, it has no visible component) that
        contains soup-handling routines. Soup definitions in a NewtApp application

[p. 3-3]
must be based on the newtSoup proto, and are set up in the
newtApplication.allSoups slot (page 3-10).

Slot descriptions
soupName              Required. This should be a string that is unique to your
                      application. If the application has only one soup, you
                      can use a string version of your application symbol, for
                      example, "MyApp:SIG".
                      For an application that uses more than one soup, you
                      can add a prefix to a string version of the application
                      symbol, so the soup name becomes something like
                      "00:MyApp:SIG".
soupIndices           An array of frames in which you define the indices for
                      your soup. An index can be based on a single slot in the
                      entry, or multiple slots in the entry. See the “Data
                      Structures” (page 9-1) for more information about how
                      to define a valid index. Here is an example:

                     soupIndices:
                        [
                                          {structure: 'slot,
                                          path: 'title,
                                          type: 'string},

                                          {structure: 'slot,
                                          path: 'timeStamp,
                                          type: 'int},

                                          { structure: 'multislot,
                                          path: ['label1, 'label2],
                                          type: ['string, 'int] }
                                          ]
soupQuery             Required. A soup query. Currently you cannot define a
                      tags slot or a validtest method in the soup query.
                      The soup query can include everything else; that is,

[p. 3-4]
BeginKey, EndKey, indexValidTest, words, and
                      text. Here are a few examples:

                     soupQuery: {type: 'index,
                        indexPath:'title}

                     soupQuery: {type: 'index,
                        indexPath:'timeStamp,
                        BeginKey: time1, EndKey: time2}

                     soupQuery: {words: ["Newton", "NewtApp"]}

soupDescr       Optional. A string describing the soup.
defaultDataType
                Optional. (This slot pertains to applications that use
                stationery.) A unique symbol naming a data type for
                your soup entries. You may reuse your application
                signature as a value for this slot. An example is
                '|BasicCard:sig|. If an entry adopted from
                stationery does not already have a type defined (in its
                class slot) it is assigned this value.

AddEntry
myNewtSoup:AddEntry(entry, store)
Adds the entry to the specified store. If no store is given the entry is added to
the default store. The return value is unspecified.
entry                 The entry to add. The only valid entries are those
                      returned by the various cursor and entry methods.
store                 The result of a call to GetDefaultStore or
                      GetStores—naming the device on which to store data.
                      A value of nil causes the entry to be added to the
                      default store.

[p. 3-5]
AdoptEntry
myNewtSoup:AdoptEntry(entry, type)
Returns a soup entry frame with the values in the entry frame. This new
entry consists of the frame specified in the CreateBlankEntry method,
which you define in the newtApplication.allSoups slot, and—if your
application has a dataDef—an entry defined in either a FillNewEntry or
MakeNewEntry method. Note that if FillNewEntry exists,
MakeNewEntry is not called.
entry                 Required. If nil, a blank entry is created. The new entry
                      is based on this entry.
type                  Optional. Defaults to nil. If the value is true, the
                      method looks for the value of the class slot of this
                      entry. See Chapter 5, “Stationery,” in Newton
                      Programmer’s Guide, for more information on the class
                      slot.
The class slot and other slots of the dataDef entry are preserved as the
entry is added to the application soup. If an entry is provided with a class
slot, the type is automatically set to the same value as the class slot. If the
value of the type parameter is nil and there is no class slot, the value of the
defaultDataType slot, which is set in the newtSoup definition, is used to
set the type and class slots for the entry.

CreateBlankEntry
myNewtSoup:CreateBlankEntry()
Returns a blank entry. Override this method to create the necessary structure
of your soup. You may or may not want to put a class slot in your soup
entry. However, note that any routable item must have one. (For more
information about how the class slot is used, see Chapter 21, “Routing
Interface,” in Newton Programmer’s Guide.)

[p. 3-6]
DeleteEntry
myNewtSoup:DeleteEntry(entry)
Removes an entry from its soup. The entry frame is converted to a plain
frame (which is unmarked as belonging to a soup).
entry                 The entry to remove from the soup.

DuplicateEntry
myNewtSoup:DuplicateEntry(entry, store)
Clones and returns the specified entry. The duplicate entry is stored on the
specified storage device.
entry                 The entry to be duplicated.
store                 The result of a call to GetDefaultStore or
                      GetStores—naming the device on which to store data.
                      A value of nil causes the entry to be added to the
                      default store.

DoneWithSoup
myNewtSoup:DoneWithSoup(appSymbol)
Unregisters both the soup changes and the union soup to which the
newtSoup you sent this message belongs.
appSymbol             A constant value specifying a unique alphanumeric
                      symbol by which the application identifies itself to the
                      system. An example of a suitable value is '|Sample
                      newtApp:DTS|.

FillNewSoup
myNewtSoup:FillNewSoup()
Called by MakeSoup to add soup values to a new soup. The return value is
unspecified. You should define this method with soup values appropriate to
your application. A typical use of this method is to create “starter” entries for

[p. 3-7]
a new soup. If this is the desired behavior, you must create the entries and
add them to the soup.

GetAlias
myNewtSoup:GetAlias(entry)
Returns an entry alias. This alias represents the specified soup entry—for fast
access later—without holding on to the actual entry. The entry alias can be
used later as input to the GotoAlias function to retrieve the soup entry. See
“Entries” beginning on page 11-17 in Newton Programmer’s Guide for more
information.
entry                 The soup entry to which this method creates a an alias.

GetCursor
myNewtSoup:GetCursor()
Returns the cursor set up for the soup named within the allSoups slot of
the newtApplication proto.

GetCursorPosition
myNewtSoup:GetCursorPosition()
Returns an alias to the cursor entry.

GotoAlias
myNewtSoup:GotoAlias(alias)
Returns the soup entry referenced by the specified alias. Returns nil if the
entry cannot be retrieved. When this error occurs, typically it is because the
original store, the original soup, or the original entry cannot be found.
alias                 The entry alias for which this method retrieves the
                      corresponding soup entry.

[p. 3-8]
MakeSoup
myNewtSoup:MakeSoup(appSymbol)
Used by the newtApplication proto to return and register a new soup. It
assumes the soup is a standard union soup. If the soup is a new soup, it’s
filled with values by a call to FillNewSoup. Override this method to
implement different behavior.
appSymbol             A constant value specifying a unique alphanumeric
                      symbol by which the application identifies itself to the
                      system. An example of a suitable value is '|Sample
                      newtApp:PIEDTS|.

Query
myNewtSoup:Query(querySpec)
Message you send to a newtSoup to perform a query on the soup. It returns
a cursor that references a set of soup entries.
The querySpec frame may include the slots structure, path, type, and
tagSpec. For more information on queries, see “Queries” (page 11-10) in
Newton Programmer’s Guide.

SetupCursor
myNewtSoup:SetupCursor()
Creates or resets the cursor as specified by the queryspec in the
soupQuery slot.

newtApplication
The application base view template for all NewtApp applications. In an
application, this proto contains the application-wide elements like the folder
tab bar and status bar. It also contains references to all the layout protos and
sets up the application soup.

[p. 3-9]
Handlers for application-wide events like scrolling and filing are defined in
this proto. It also dispatches the information to the appropriate parts of the
application.
You must define the slots marked as required. Many of these contain strings
that describe objects for menus or are used in alerts and notification slips.

Slot descriptions
appSymbol             Required. A constant value that specifies a unique
                      alphanumeric symbol by which the application
                      identifies itself to the system. An example of a suitable
                      value is '|IOU:PIEDTS|.
                      If you use NTK as your development environment, the
                      application symbol is constructed for you from values
                      you set in the Output Settings dialog box for that
                      application.
title                 Required. A string that names your application. It is
                      used by the system. An example is "Roll Starter".
appObject             Required. An array of two strings, in both the singular
                      and plural, describing the data objects in the application
                      soup. These strings are used by the system in the filing
                      and action menus and for setting up soups. An example
                      is ["Ox", "Oxen"].
appAll                Required. A string used in the folder tab picker (pop-up
                      menu) to provide the All items option. For example, the
                      value of the appAll slot in the built-in Notes
                      application is "All Notes".
aboutInfo             Optional. Defines information about your application
                      that appears when the user chooses About from the
                      newtInfoButton (page 3-23). To use, create a slot in
                      your application’s base a called aboutInfo and place a
                      frame in this slot with the following slots:

    {
    tagLine: ““, // A tagline for your application
    version: ““, // The version number for the application
    copyright: ““, //Copyright information

[p. 3-10]
trademarks: ““, // Trademark information
    }

aboutView             Optional. Defines information about your application
                      that appears when the user chooses About from the
                      newtInfoButton (page 3-23). To use, create a slot in
                      your application’s base view called aboutView. Use the
                      GetLayout function to place a template of your view in
                      this slot. A view is then created from the specified
                      template when the user taps About in the
                      newtInfoButton.
allSoups              Required. Define the soup(s) for your application in this
                      frame. Your soup definition should consist of a frame
                      based on the newtSoup proto (page 3-2) containing the
                      slots soupName, soupIndices, and soupQuery. An
                      optional soupFilter slot supports filing.

                      Following is a sample allSoups frame:

                     allSoups: {
                                     mySoup: {
                                        _proto: newtSoup,
                                        soupName: "MySoup:SIG",
                                        soupIndices: [],
                                        soupQuery: {type: 'index},
                                        CreateBlankEntry: func()
                                           { slot1: 123,
                                               slot2: 456, }
                                        }
                                     }

                      Note that each layout is tied to one of these soups by
                      using the soup name(s) in its masterSoupSlot.
allLayouts            Required. A frame that contains references to the
                      application’s layouts. Two slots are required: default

[p. 3-11]
and overview. These slots must contain paths to
                      existing layout files.
                      A suitable definition for the allLayouts frame follows:

                     allLayouts:
                     {default:GetLayout("DefaultLayoutFile"),
                      overview:GetLayout("OverviewLayoutFile"),
                      }

scrollingEndBehavior
               Optional. Defaults to 'beepAndWrap. You may also set
               it to the values 'wrap, 'stop, 'beepNWrap, or
               'beepAndStop.
               The values select how scrolling is handled at the end of
               a view. 'wrap causes scrolling to display from the last
               entry around to the first (or vice versa). 'stop means
               that scrolling stops when the display reaches either end.
               'beepAndStop means the application will stop at the
               last entry and play a beep. 'beepNWrap means to
               continue scrolling past the last entry, and play a
               scrolling sound and "wrap" to the first entry.
               Each scrolling choice comes in a quiet and noisy form. If
               you choose the noisy version, it makes an extra scrolling
               sound.
scrollingUpBehavior
               Optional. Defaults to 'bottom. You can set it to either
               'top or 'bottom.
               These settings select how roll-style entries are displayed
               when scrolling up. For instance, say you scroll
               backwards to a note that is two screens high; you’ll see
               either the bottom or top screenful of the note. A
               roll-style application would use 'bottom, but an
               application that uses information slips would use 'top.
statusBarSlot Optional. A symbol that is the declared name of the
               status bar. It is used by the layout to govern the
               appearance/disappearance of buttons on the status bar.
               For this to work, the layouts must also have

[p. 3-12]
menuLeftButtons and menuRightButtons slots.
                      See newtStatusBarNoClose (page 3-29) and
                      newtLayout (page 3-32), for more information.

The following slots are used to create and save preferences.

Slot descriptions
prefsView             Optional. Contains a template of your preferences slip
                      and is opened when the user selects Prefs in the
                      newtApp.
theApp                Optional. Adds a reference to the application’s base
                      view, the default newtAboutBox.
The following slots are important if you are incorporating stationery into
your application:

Slot descriptions
allDataDefs           Required if your application supports stationery. A
                      frame that contains the symbol(s) identifying the
                      dataDef(s) and a reference to the file(s) containing the
                      data definition(s) for this application. Following is the
                      allDataDefs slot of the Basic Card example:

                      {|basicCard:SIG|: GetLayout("iouDataDef")}
                      The system automatically registers all dataDefs in this
                      frame when the application installs. For more
                      information about dataDefs, see Chapter 5, “Stationery,”
                      in Newton Programmer’s Guide.
allViewDefs           Required if your application supports stationery. This
                      frame contains the unique dataDef symbol(s), which
                      are registered in the base view allDataDefs slot, and
                      the references to the layout files for the viewDef(s),
                      which can display their data. The following example

[p. 3-13]
contains two viewDef template references for the
                      default and notes layout files:

                             {|IOU:SIG|:
                                   {default:
                                   GetLayout("iouDefaultViewDef"),
                                   notes:
                                   GetLayout("iouNotesViewDef"),}}

                      The system uses this slot to register the view formats for
                      each given dataDef.
superSymbol           Required for stationary. A unique symbol that identifies
                      the superset of data defs used for this application. It is
                      recommended that you set it to the value of the
                      application symbol if the application has only one
                      dataDefs. For instance, assuming one data type for the
                      application, both your application symbol and
                      superSymbol could be set to '|IOU:SIG|.
                      Note that any would-be stationery extensions to this
                      application must also have a superSymbol that
                      matches this value.
Following are the routing, filing, and find slots:

Slot descriptions
doCardRouting         Optional. Defaults to true. This enables the filing
                      interface to allow moves to and from cards. Set to
                      'onlyCardRouting for filing to cards without folders.
dateFindSlot          Optional. Enables your application to be used in a
                      dateFind query. Set it to a path expression that
                      evaluates to a slot in your soup entry that contains a
                      date. This slot must be indexed in the
                      newtApplication.allSoups slot. An appropriate
                      value is 'timeStamp.
routeScripts          Optional. Contains default route scripts for Delete and
                      Duplicate. If you do not want these options to show in

[p. 3-14]
the Action menu, you must override the default
                      routeScripts array.
The following slots are included for your information only and should not be
set by you. They are maintained automatically by the NewtApp framework
code.

Slot descriptions
labelsFilter          Created dynamically as needed by the system, it is used
                      to store filing settings by the newtApplication proto.
newtAppBase           This identifies the base view of your application. The
                      system uses the value of newtAppBase to identify, for
                      instance, which view should be closed when a close box
                      is tapped.
retargetChain         This contains a dynamically built array of views
                      contained by (or chain out from) a particular view.
                      When the base container view is changed and redrawn,
                      these views are also updated.
targetView            This is the view in which data from the target entry is
                      displayed.
target                This usually points to the entry being displayed and is
                      used by system services such as filing.
layout                This is set to the current layout.

GetAppPreferences
myNewtApplication:GetAppPreferences()
Returns a frame of preferences for the application. Use this method to add a
preference slip to your application.

[p. 3-15]
NewtApplication Stationary Methods
The following methods support adding stationary to your application.

ShowLayout
myNewtApplication:ShowLayout(layout)
Used to display a particular layout, at the appropriate time, in your
application. This method sets the current layout to the layout you specify. A
parameter value of nil sets the value of the current layout to the value of the
previous layout. You can use it to switch the display from one layout to the
other layout (for example, from the main view to the overview.)
layout                A symbol referring to a specific layout, as listed in the
                      allLayouts slot.

AddEntryFromStationery
myNewtApplication:AddEntryFromStationery(stationerySymbol)
Called by the stationery button (newtNewStationeryButton proto) to
create a blank entry and initialize its class slot with the value passed in as
stationerySymbol.
stationerySymbol      A symbol referring to the value of the stationery’s
                      symbol slot. It is used to set a class slot for the new
                      blank entry. An example of an appropriate value from
                      the built-in Notes soup is 'paperroll.

AdoptEntryFromStationery
myNewtApplication:AdoptEntryFromStationery (adoptee,
stationerySymbol, store)
Like AddEntryFromStationery, but also copies all slots from the existing
entry into the new entry. There is no protection here, so be careful it does not
overwrite existing slots.
adoptee               The data being adopted. This is usually a soup entry.

[p. 3-16]
stationerySymbol      A symbol that is the same as the stationery’s dataDef
                      symbol. It creates a new entry from an existing entry.
                      The existing entry is created on the appropriate store,
                      and then is used to set a class slot according to the
                      stationery symbol. The new entry is built using the
                      MakeNewEntry and FillNewEntry methods in the
                      stationery dataDef. After the entry is built, all slots from
                      the existing entry are copied to the new entry and the
                      new entry is added to the soup.
store                 The store on which to keep the information. If nil is
                      specified, data is stored on the internal storage device.

AdoptSoupEntryFromStationery
myNewtApplication:AdoptSoupEntryFromStationery(adoptee,
stationerySymbol, store, soup)
Copies all slots from the entry to be adopted into the new entry and sets the
class slot of that entry to the value of the stationerySymbol. You may specify
to which soup and store the entry should be added.
adoptee               The entry being adopted.
stationerySymbol      A symbol referring to the value of the stationery’s
                      symbol slot. It is used to set a class slot for the new
                      blank entry. An example of an appropriate value from
                      the built-in Notes soup is 'paperroll.
store                 The store on which to keep the information. If nil is
                      specified, data is stored on the internal storage device.
soup                  The symbol for one of the soups in the allSoups slot.
                      Use nil to indicate the current soup.

NewtApplication Filing Methods
The following methods, defined in the newtApplication proto, are used
to support filing in your application.

[p. 3-17]
FolderChanged
myNewtApplication:FolderChanged(soupName, oldFolder, newFolder)
Changes the folder tab label to the new folder name if it is different from the
old folder name, and saves the new folder information for the soup.
soupName              Required. The name of the soup.
oldFolder             Required. The folder where the document was
                      previously found.
newFolder             Optional. A missing newFolder parameter means the
                      folder was deleted.

FilterChanged
myNewtApplication:FilterChanged()
Saves the old folder name for each soup in the allSoups slot, updates it to
the new folder name, and sets the soup cursor to refer to the new folder.
Finally, it sends the FilterChanged message to the newtLayout proto so
it targets the appropriate view for the new folder.

ChainIn
myNewtApplication:ChainIn(chainSymbol)
Adds a view to an array of views to be notified when the data in a layout is
changed by sending the Retarget message. This is automatically done for
you in the newtFilingButton proto and the newtAZTabs proto.
Any time the contents of a view are changed, this method updates the
affected view(s) and change the data target entry.
chainSymbol           A symbol naming a slot that holds an array of views
                      that need to be notified when a Retarget message is
                      sent. The symbol should be 'retargetChain for the
                      retargetChain slot provided in the
                      newtApplication proto.

[p. 3-18]
ChainOut
myNewtApplication:ChainOut(chainSymbol)
Removes a view from an array of views which are to be notified when the
data in a layout is changed by sending the Retarget message. This is done
automatically for you in the newtFilingButton proto and the
newtAZTabs proto.
Any time the contents of a view are changed, this method updates the
affected view(s) and change the data target entry.
chainSymbol           A symbol naming a slot that holds an array of views
                      that need to be notified when a Retarget message is
                      sent. The symbol should be 'retargetChain for the
                      retargetChain slot provided in the
                      newtApplication proto.

GetTarget
myNewtApplication:GetTarget()
Returns the current soup entry, which is also known as the target soup entry.
The target in the application level is undefined.

GetTargetView
myNewtApplication:GetTargetView()
Returns the view in which the target soup entry is displayed. The target view
in the base application level is undefined.

newtApplication Find Methods
The following methods, defined in the newtApplication proto, are used
to add Find support to your application. You do not call any of these
methods. For more about the Find system services, see Chapter 13, “Find
Reference,” in the Newton Programmer’s Guide.

[p. 3-19]
DateFind
myNewtApplication:DateFind(date, findType, results, scope, findContext)
The default DateFind method as provided in the NewtApplication
proto. You must supply a dateFindSlot to your newtApplication proto
for your application to utilize this DateFind method.
This method searches for all items that occur on, before, or after a date,
depending on which choice the user makes from the Find dialog box.
This DateFind method displays a status view that reports where it is
currently searching for the date value. It looks for the specified date in all the
soups specified in the allSoups slot of your application and builds an array
that contains the results. You should use the ShowFoundItems method to
report the results.
date                  Specifies the date selected by the user. The date is
                      represented as an integer that is the number of minutes
                      passed since midnight, January 1, 1904.
findType              Either the symbol 'dateBefore or 'dateAfter.
                      Specifies whether the user chose to find items before or
                      after the date specified by the value of the date
                      parameter.
results               This DateFind method appends the slot myResult to
                      the results array passed to the DateFind method by the
                      system. The exact content of the myResult slot
                      depends on the kind of finder proto used to create the
                      frame returned by your search method. If you used the
                      soupFinder proto, the frame contains a cursor that
                      iterates over a list of entries returned by your search
                      method’s query on the application data soup. If you
                      used the ROM_CompatibleFinder proto, the frame
                      contains an array of found items. If a global find is in
                      progress, the results array may contain slots created by
                      other applications’ search methods.
scope                 Either 'localFind or 'globalFind. Indicates
                      whether the search is local or global, allowing you to
                      handle these two cases differently if you prefer.

[p. 3-20]
findContext           A frame to which the message SetStatus is sent. The
                      SetStatus function accepts as its sole argument a
                      string to display to the user while the search is in
                      progress.

Find
myNewtApplication:Find(text, results, scope, findContext)
Searches all the soups in the allSoups frame for the text specified by the
user. The return value of this method is ignored; the results of the search are
returned in the results parameter.
text                  Contains the user-specified string for which Find is to
                      search.
results               This Find method appends the slot myResult to the
                      results array passed to the Find method by the system.
                      The exact content of the myResult slot depends on the
                      kind of finder proto used to create the frame returned
                      by your search method. If you used the soupFinder
                      proto, the frame contains a cursor that iterates over a list
                      of entries returned by your search method’s query on
                      the application data soup. If you used the
                      ROM_CompatibleFinder proto, the frame contains an
                      array of found items. If a global find is in progress, the
                      results array may contain slots created by other
                      applications’ search methods.
scope                 Either 'localFind or 'globalFind. Indicates
                      whether the search is local or global, allowing you to
                      handle these two cases differently if you prefer.
findContext           A frame to which the message SetStatus is sent. The
                      SetStatus function accepts as its sole argument a
                      string to display to the user while the search is in
                      progress.

[p. 3-21]
ShowFoundItem
myNewtApplication:ShowFoundItem(entry, finder)
Switches folders as necessary to show the found items as they are chosen by
the user from the dialog box.
entry                 The entry in which the item is found.
finder                A NewtApp-compatible finder constructed by the
                      newtApplication proto.

newtApplication Delete and Duplicate Methods
The following methods, defined in the newtApplication proto, can be
used to delete and duplicate data items.

NewtDeleteScript
myNewtApplication:NewtDeleteScript(what, view)
Deletes the specified item(s) and removes it from the specified view. This
method displays alerts, in case someone tries to use delete when nothing is
selected or tries to delete items in the Overview. This method also saves the
item and the view for a possible undo action.
what                  A cursor or other reference to the item(s) to delete.
view                  A symbol referring to the view in which the item
                      appears.

NewtDuplicateScript
myNewtApplication:NewtDuplicateScript(what, view)
Duplicates the specified item(s) and adds the duplicate to the specified view.
This method also displays an alert which appears if someone tries to
duplicate when nothing is selected. This method saves the item and the view
for a possible undo action.
what                  A cursor or other reference to the item(s) to be
                      duplicated.

[p. 3-22]
view                   A symbol referring to the view in which the item
                       appears.

NewtApplication Status Methods
The following methods, defined in the newtApplication proto, can be
used to obtain information about and save the state of your application.

GetAppState
myNewtApplication:GetAppState()
Gets the application preferences and uses them to set the values of the labels
filter, the current and previous layouts, and the recognition settings. It then
returns a copy of the application preferences.
Your application may override GetAppState, SaveAppState, and
GetDefaultState to add your own application preferences.

GetDefaultState
myNewtApplication:GetDefaultState()
This method sets the default values for the application preferences, including
values for the labels filter, the position of the current layout, the current and
previous layouts, and the recognition settings.
Your application may override GetAppState, SaveAppState, and
GetDefaultState to add your own application preferences.

SaveAppState
myNewtApplication:SaveAppState()
Saves application status. The following is saved:
■   folder positions for each entry in each soup in the allSoups slot
■   filters used to determine filing location
■   view positions, including the current and previous layouts

[p. 3-23]
Your application may override GetAppState, SaveAppState, and
GetDefaultState to add your own application preferences.

newtInfoButton
This proto provides the standard “i” information button, which always
appears to the far left of the status bar. It is based on protoInfoButton,
discussed in Chapter 6, “Controls Reference.”
Unlike the protoInfoButton, the newtInfoButton proto provides the
default methods DoInfoAbout, DoInfoHelp, and DoInfoPrefs, which
are invoked when the user taps About, Help, or Prefs in the picker, as shown
in Figure 3-1.

Figure 3-1          The Information button and picker

The following methods provide default handling for items in the picker
menu of the newtInfoButton.

DoInfoAbout
myInfoButton:DoInfoAbout()
Closed and set to nil if an About view has been created. If no About view is
open, one is created.

DoInfoHelp
myInfoButton:DoInfoHelp()
Closed and set to nil if an on-line Help book has been created. If no Help
book is open, this method looks for an index to one in a viewHelpTopic

[p. 3-24]
slot in the base view. If one exists, the Help manual is opened to the index
location; otherwise, it is just opened.

DoInfoPrefs
myInfoButton:DoInfoPrefs()
Closed and set to nil if a Preferences view has been created. If no
Preferences view is open, one is created.

newtAboutView
This proto is the view in which information about the application is stored.
The About view is displayed when the user chooses About from the Info
(“i”) button picker, which sends the DoInfoAbout message. It appears as
shown in Figure 3-2.

[p. 3-25]
Figure 3-2          The NewtApp About view

newtPrefsView
This proto is the view in which information about the application is stored.
The Preferences view is displayed when the user chooses Prefs from the Info
(“i”) button picker and the method DoInfoPrefs is sent. It appears as
shown in Figure 3-3.

[p. 3-26]
Figure 3-3          A NewtApp Preferences view

newtActionButton
This proto provides the standard action button. If you have a card-style
application and want routing, place this in the menuRightButtons slot of
newtStatusBar (page 3-30) and the framework will place it correctly on
the status bar. The action button belongs next to the close box (to the left). It
appears as shown in Figure 3-4.

Figure 3-4          The Action button

newtFilingButton
This proto provides the standard filing button, with added functionality of
working with the NewtApp framework. If you have a card-style application
and want filing, place this in the menuRightButtons slot of
newtStatusBar (page 3-30) and the framework will place it correctly on
the status bar. The filing button belongs to the left of the action box. It
appears as shown in Figure 3-5.

[p. 3-27]
Figure 3-5          The Filing button

newtAZTabs
This proto is used to include alphabetical tabs, arranged horizontally, in a
view; it is based on the protoAZTabs but adds useful functionality to that
base. (See protoAZTabs in Chapter 6, “Controls Reference.”) The
newtAZTabs view appears as shown in Figure 3-6.

Figure 3-6          NewtApp A-Z tabs

When a view is changed and a new view is set up, as happens when
someone taps an alphabet tab, each view is automatically added to a
retargetChain array. When a view needs to update and redraw itself, the
rest of the views in the chain of views contained by it are notified, and a
Retarget message is sent to the entire chain.
Note that newtAZTabs works by using the index you have set up in an
indexPath slot of the soupQuery for your soup. (These are defined in the
newtApplication.allSoups base view slot.)
This proto defines its own versions of RetargetNotify and
PickLetterScript, which you can override to add functionality
appropriate to your application data. If you do, however, remember to call
the inherited method.

[p. 3-28]
PickLetterScript
myTabs:PickLetterScript(letter)
Called when the user taps a tab. The letter on the tab is matched to the value
set up in the indexPath slot of the soupQuery frame (in the
newtApplication.allSoups slot), and the entry and view are retargeted.
letter                    The letter that was tapped.

newtFolderTab
This is the plain folder tab. If you want filing to operate correctly in your
application, it must use either this proto or the newtClockFolderTab
proto. The newtFolderTab view is shown in Figure 3-7.

Figure 3-7          The plain folder tab

newtClockFolderTab
This folder tab incorporates a date and time indicator. It is automatically
updated if the current folder is deleted. When the user taps the folder tab, a
picker containing the list of folders available to your application displays. If
you want filing to operate correctly in your application, it must use either the
newtFolderTab proto or the newtClockFolderTab proto, shown in
Figure 3-8.

Figure 3-8          The digital clock and folder tab

[p. 3-29]
newtStatusBarNoClose
This proto is the basic component of the newtStatusBar: the bar alone,
with no buttons or close box.
This proto implements the menuLeftButtons and menuRightButtons
slots, which are placeholders for buttons you add. The slots
menuLeftButtons and menuRightButtons are arrays of buttons to be
displayed on the status bar. They are arranged at display time as
stepchildren of the menu bar.
When there is no statusBarSlot (page 3-11) set in the newtApplication
base view, the status bar figures the correct size of the buttons in the
menuLeftButtons and menuRightButtons arrays and places them
correctly. It is recommended that you use these slots to ensure the correct
justification of your status bar buttons with future enhancements.
If the statusBarSlot in the base view has been set, the appearance and
disappearance of the buttons on the status bar is governed by the values set
for the menuLeftButtons and menuRightButtons slots, at the layout
level of the application. See “newtLayout,” beginning on page 3-32.
The buttons in the menuLeftButtons array are laid out from left to right,
starting with the Info button. The buttons in the menuRightButtons array
are laid out from right to left, starting with the close box.

Slot descriptions
menuLeftButtons
                      An array of standard text buttons. The elements in the
                      array are laid out from left to right, with the first
                      element at the far left. An appropriate value is shown in
                      the following code:

                     menuLeftButtons:
                        [newtInfoButton,
                        newtNewStationeryButton,
                        newtShowStationeryButton]

[p. 3-30]
menuRightButtons
               An array of standard text buttons. The elements in the
               array are laid out from right to left, with the first
               element at the far right. An appropriate value is shown
               in the following code:

                         menuRightButtons:
                            [newtActionButton,
                            newtFilingButton,]

newtStatusBar
This proto is based on the newtStatusBarNoClose. The only difference
between the two is that this status bar includes a large close box at its far
right side, as shown in Figure 3-9. As with the newtStatusBarNoClose
proto, you may use the menuLeftButtons and menuRightButtons
arrays.

Figure 3-9          A status bar view

Slot descriptions
menuLeftButtons
                          An array of standard text buttons. The elements in the
                          array are laid out from left to right, with the first
                          element at the far left. An appropriate value is shown in
                          the following code:

                         menuLeftButtons:
                            [newtInfoButton,
                            newtNewStationeryButton,
                            newtShowStationeryButton]

[p. 3-31]
menuRightButtons
               An array of standard text buttons. The elements in the
               array are laid out from right to left, with the first
               element at the far right. An appropriate value is shown
               in the following code:

                          menuRightButtons:
                             [newtActionButton,
                             newtFilingButton,]

newtFloatingBar
This proto is like a standard newtStatusBar, but it floats at the bottom of a
view. It was originally designed for the Notes application where individual
view types such as the Outline view have their own menu buttons that are
not necessary for the main application view. Like the newtStatusBar
proto, it implements a menuButtons slot, in which you may enumerate the
buttons to appear on the floating bar. A floating bar view is shown in
Figure 3-10.

Figure 3-10         A floating bar view

Slot description
menuButtons               An array of button protos. Buttons are laid out, an equal
                          distance apart, left to right in array order on the status
                          bar.

[p. 3-32]
newtLayout
This proto must have at least one newtEntryView proto as a child view. (It
may also contain other protos.) For layouts to work correctly, you must set
the masterSoupSlot to the soup from the newtApplication.allSoups
slot to be used for this layout. In addition, you can direct your application to
force a new entry to be created (or not) when a user opens an empty folder,
by setting a layout’s forceNewEntry slot.
The menuLeftButtons and menuRightButtons slots allow you to control
which buttons appear on the status bar from the layout layer of the
application. (The statusBarSlot of the newtApplication base view
must also be set.)
The following slots originate in the newLayout proto and are inherited by
the other layout protos:

Slot descriptions
name           Optional. An example is "All Info".
masterSoupSlot Required. A symbol that refers to the soup in the
               newtApplication.allSoups frame that is the main
               soup of your application. It sets up the cursor and soup
               query for your application. An appropriate value would
               be 'mySoup.
forceNewEntry Optional. Defaults to true. Creates a blank entry for
               this layout when the application is switched to a folder
               with no entries.
               If forceNewEntry is set to nil, no blank entries are
               created. Instead, the application displays the string,
               “There are no items in this folder,” where items is
               replaced by the value of the appAll slot set in the
               newtApplication base view.
menuRightButtons
               Optional. If the statusBarSlot in the base view is set,
               this is used to replace the menuRightButtons on the
               status bar in the main layout.

[p. 3-33]
menuLeftButtons
                      Optional. If the statusBarSlot in the base view is set,
                      this is used to replace the menuLeftButtons on the
                      status bar in the main layout.
The following slots are included for your information. They are maintained
automatically, so you need not worry about setting them. The dataCursor
slot is the main cursor to your application soup.

Slot descriptions
dataSoup              Set to the soup that contains the data this layout
                      displays.
dataCursor            The main cursor to the data soup; it points to the
                      topmost visible entry.
The following methods are defined in the newtLayout proto.

FlushData
myLayout:FlushData()
Flushes all entries in the child views held by the layout view.

NewTarget
myLayout:NewTarget()
Resets the view origin and redoes the screen.

Retarget
myLayout:Retarget(setViews)
Sets the cursor (dataCursor) to the new or changed entry and redraws the
screen after the cursor is changed, if the setViews parameter is true. Note
that you should not use this method with a newtOverLayout or
newtRollOverLayout proto.
setViews              If set to true, the child views are redrawn.

[p. 3-34]
DoRetarget
myLayout:DoRetarget
If received by the entry layer, it performs a ReTarget on itself. If received by
the layout layer, it performs a ReTarget, with a non-nil value, on itself.

ScrollCursor
myLayout:ScrollCursor(delta)
Moves the cursor delta entries and resets it.
delta                 An integer which can be greater than 0 or less than or
                      equal to 0, depending on the direction for the scroll and
                      the amount to scroll.
                      If delta is not equal to 0 (and the cursor is valid), the
                      cursor is moved that number of places.
                      A value less than or equal to 0 causes the cursor to reset
                      to the end of the entries (for a scrolling end behavior of
                      'wrap or 'beepAndWrap) or to move to the next entry
                      (for a scrolling end behavior of 'stop or
                      'beepAndStop). A value greater than 0 causes the
                      cursor to reset (for a scrolling end behavior of 'wrap or
                      'beepAndWrap) or to move to the previous entry (for a
                      scrolling end behavior of 'stop or 'beepAndStop).

SetUpCursor
myLayout:SetUpCursor()
Sets the cursor to an entry in the master soup and returns the entry to which
the cursor is set. If there are no entries in the master soup and
forceNewEntry is true, this method creates a blank entry (by calling
AddBlankEntry) and sets the cursor to it.

[p. 3-35]
Scroller
myLayout:Scroller(numAndDirection)
Traverses the number of entries specified by the parameter. In addition,
depending on whether the parameter is less than or greater than 0, the
scroller scrolls either up or down.
numAndDirection       Either +n or –n, where n is the number of entries to
                      traverse. A value less than 0 is a scroll up and a value
                      greater than 0 is a scroll down.

IMPORTANT
This cannot be used in a newtOverLayout or
newtRollOverLayout. ▲

ShowFoundItem
myLayout:ShowFoundItem(entry, finder)
Uses the cursor already set up in the dataCursor slot to go to the slot in the
specified entry and conditionally sends the ShowFoundItem message to any
child views. You may choose to override the method to customize it to the
specific data.
entry                 A valid soup entry.
finder                A NewtApp-compatible finder.

ViewScrollDownScript
myLayout:ViewScrollDownScript()
Produces a visual effect and calls the scroller method with a value of 1.

ViewScrollUpScript
myLayout:ViewScrollUpScript()
Produces a visual effect and calls the scroller method with a value of -1.

[p. 3-36]
newtRollLayout
An example of this prototype can be seen in the built-in Notes application,
which it was designed to support. This proto is meant to work with
stationery-based children and does not work with other protos without a lot
of effort on your part.
A newtRollLayout calculates at run time how many children it has,
depending on the number and size of the entries in the soup. It uses the
layout file—which must contain a newtRollEntryView proto you
provided as the value of the protoChild slot—as the default child view to
use when it dynamically builds itself.

IMPORTANT
Do not place the entry view of a roll-style application inside
a layout view; instead, it must be in a layout file (in NTK)
which is declared in an expression in the protoChild slot,
as shown in the following example:

MyRollLayout.protoChild :=
GetLayout("DefaultEntryView")                   ▲

Slot description
protoChild            Required. Reference to the layout file containing the
                      view to use to lay out the child views. The child view
                      must be a newtRollEntryView. This is the most
                      important newtRollLayout slot. Do not create the
                      entry view within a layout view in a page-style
                      application. Instead, create it in a separate layout file.
                      An appropriate value for the protoChild slot of a
                      newtRollLayout is
                      GetLayout("DefaultEntryView").
There are no new methods specifically for the roll layout proto. However, it
does have its own version of the Scroller method, modified so it works
with the long pages of the newtRollLayout. See the newtLayout
Scroller method (page 3-35) for more information.

[p. 3-37]
newtPageLayout
This layout allows one entry to be visible at a time; otherwise, it acts the
same as the roll layout. The entry shown can be longer than one screenful.
A newtPageLayout, like the newtRollLayout proto, calculates at run
time how large it is, depending on the size of its child views. It uses the
layout file—which must contain a newtPageEntryView proto you
provided as the value of the protoChild slot—as the default child view to
use when it dynamically builds itself.

IMPORTANT
Do not place the entry view of a page-style application
inside a layout view; instead, it must be in a layout file (in
NTK) which is declared in an expression in the protoChild
slot, as shown in the following example:

MyPageLayout.protoChild :=
GetLayout("DefaultEntryView")                   ▲

Slot description
protoChild            Required. Reference to the layout file containing the
                      view to use to lay out the child views. The child view
                      must be a newtRollEntryView. This is the most
                      important newtRollLayout slot. Do not create the
                      entry view within a layout view in a roll-style
                      application. Instead, create it in a separate layout file.
                      An appropriate value for the protoChild slot of a
                      newtPageLayout is
                      GetLayout("DefaultEntryView").

newtOverLayout
This is the default overview. It is based on protoOverview. (See
protoOverview (page 5-85) for more information.) It is singled out by the
newtApplication proto so that overview events invoke it.

[p. 3-38]
As with the protoOverview, the newtOverLayout proto doesn’t have
view children; instead, it builds up shapes containing the overview
information and handles taps. These shapes are returned by the Abstract
method.
Because of the way the newtOverLayout proto is implemented, you should
make sure that if you override an inherited method, you include a call to that
method by using the conditional message send (:?) operator.

Slot descriptions
masterSoupSlot Required. A symbol that matches a value in the
                allSoups slot in the newtApplication base view.
dataCursor      Required. Do not set this; value is inherited from the
                parent layout proto.
name            Required. Set it to something meaningful, like
                “Overview.”
centerTarget    Optional. Defaults to nil. When set to true, the
                current entry is centered in the overview list.
forceNewEntry Optional. Defaults to true. Creates a blank entry for
                this layout when the application is switched to a folder
                with no entries.
                If forceNewEntry is set to nil, no blank entries are
                created. Instead, the application displays the string,
                “There are no items in this folder,” where items is
                replaced by the value of the appAll slot set in the
                newtApplication base view.
menuRightButtons
                Optional. If the statusBarSlot in the base view is set,
                this is used to replace the menuRightButtons in the
                newtStatusBar in the main layout.
menuLeftButtons
                Optional. If the statusBarSlot in the base view is set,
                this is used to replace the menuLeftButtons in the
                newtStatusBar in the main layout.

[p. 3-39]
nothingCheckable
               Optional. When true, the check boxes and vertical
               dotted line are suppressed.
Several methods are defined in this proto.

Abstract
myOverLayout:Abstract(targetEntry, bbox)
Returns a shape or shape list representing an item in the overview. It is
passed two parameters; the first is the target soup entry and the second a
bounds frame within which the returned shape should be placed. You should
override this method to extract text from your soup format.
It extracts an icon for the entry (if one is provided) from the icon slot of a
dataDef.
targetEntry           Required. The soup entry frame to be displayed.
bbox                  Required. The bounding box defining the shape for the
                      overview information. This includes a value for the left,
                      right, top, and bottom.
An Abstract method example follows:

Abstract:
       func(item, bbox )
       begin
       // returns a shape for one line in the overview
       MakeText(item.name, bbox.left, bbox.top,
                  bbox.right, bbox.bottom);
       end;

GetTargetInfo
myOverLayout:GetTargetInfo(targetType)
Used by several system services (such as Filing, Find, and Routing) to get
information about the currently selected item. You can override this method
if necessary.

[p. 3-40]
targetType            A symbol identifying what special kind of information
                      the view should return, besides the default frame.
                      Currently, the only symbol defined is 'filing. Any
                      other value is ignored.

Slot descriptions
This method returns a frame that has the following slots:
target                The value of the target slot in the view to which this
                      message is sent.
targetView            The value of the targetView slot in the view to which
                      this message is sent. If targetType is 'filing, this slot
                      contains the value of the targetApp slot in the current
                      view instead.
targetStore           If the target slot is a soup entry, the store on which the
                      entry resides is returned in this slot.

HitItem
myOverLayout:HitItem(index, x, y)
A method called when an item is tapped. The default method returns true if
it handled the tap; that is, if it determined the tap was within the
selectIndent margin and selected the item.
If you choose to override this method, you should check the x, y values; if
you don’t want to handle them, call inherited:HitItem. Also, be sure to
exclude the indent margin from your test.
index                 The index to the item in the list (the first one being 0).
x                     The x coordinate of the tap, relative to the left edge of
                      the item that was tapped.
y                     The y coordinate of the tap, relative to the top edge of
                      the item that was tapped.

[p. 3-41]
newtRollOverLayout
Same as the newtOverLayout proto, except that it must be used in a
roll-style application. It is based on newtOverLayout. It is singled out by
the newtApplication proto so overview events invoke it.
The newtOverLayout proto doesn’t have view children; instead, it builds
up a shape containing the overview information and handles taps. These
shapes are returned by the Abstract method.
Because of the way the newtRollOverLayout proto is implemented, you
should make sure that if you override an inherited method, you include a
call to that method by using the conditional message send (:?) operator.

Slot descriptions
masterSoupSlot Required. A symbol that matches a value in the
                allSoups slot in the newtApplication base view.
dataCursor      Required. You do not set this, it is inherited from the
                parent layout proto.
name            Required. Set it to something easy to remember, like
                “Overview.”
forceNewEntry Optional. Defaults to true. Creates a blank entry for
                this layout when the application is switched to a folder
                with no entries.
                If forceNewEntry is set to nil, no blank entries are
                created. Instead, the application displays the string,
                “There are no items in this folder,” where items is
                replaced by the value of the appAll slot set in the
                newtApplication base view.
centerTarget    Optional. Defaults to nil. When set to true, the
                current entry is centered in the overview list.
menuRightButtons
                Optional. If the statusBarSlot in the base view is set,
                this replaces the menuRightButtons in the
                newtStatusBar in the main layout.
menuLeftButtons
                Optional. If the statusBarSlot in the base view is set,

[p. 3-42]
this replaces the menuLeftButtons in the
               newtStatusBar in the main layout.
nothingCheckable
               Optional. When true, the check boxes and vertical
               dotted line are suppressed.

newtEntryView
The newtEntryView proto is the invisible container view for the protos that
allow you to view and edit data. See “Slot View Protos” (page 3-49) for
details. This proto is essential because it sets the target slot to refer to the
soup entry that contains the data for the slot views to display.
There are no unusual slots to set, just the usual bounds and justify slots, and
then only if you want to override the default settings.
The following slots are set automatically. Note that dataDefs and viewDefs
are identified and used as target entries and target views in several
newtEntryView slots.

IMPORTANT
Do not change the values of any of the following slots, or
your application will not work correctly. ▲

Slot descriptions
entryChanged   When an entry is changed in a viewDef, this is set to
               true for flushing.
entryDirtied   If the targeted viewDef was changed once and a flush
               occurred, this is set to true. When the view is closed
               down, it checks this. If set, it does a broadcast soup
               change to other applications.
target         Set to the entry that is ready to display.
viewJustify    Optional. Defaults to parent full justify for horizontal
               and vertical vjParentFullH + vjParentFullV
currentDataDef Set by the enclosed stationery view to the current
               dataDef. (See Chapter 5, “Stationery,” in Newton
               Programmer’s Guide for more information.) This is a

[p. 3-43]
convenient access point for items like the
                newtEntryRollHeader, so it can pull out the
                appropriate icon from the newtInfoBox.
currentViewDef Set by the enclosed stationery view to the current
                viewDef.
currentStatView Set by the enclosed stationery view to the current
                context of the viewDef. If the target entry has a dataDef
                displayed, this points to it.
                Internal methods need to know the context for the view
                that contains the dataDef so messages may be sent to it.
The following methods are defined for the newtEntryView proto and are
inherited by all entry views that are based on it.

StartFlush
myEntryView:StartFlush()
Starts the timer that flushes out the entry after a few seconds of inactivity.
Normally this is called automatically by a dataDef, but if you have some
other reason for causing an entry to be flushed, call this directly. Calling this
sets the entryChanged slot and begins the flush timer.

EndFlush
myEntryView:EndFlush()
Called when the flush timer fires. If you want an immediate flush, set
entryChanged to true and call this method.

EntryCool
myEntryView:EntryCool(report)
Checks to see if the target entry is on read-only media.
report                If report is a non-nil value, the notice “This is on a
                      write-protected card and cannot be changed” is
                      displayed, if the target entry in on read-only media.

[p. 3-44]
JamFromEntry
myEntryView:JamFromEntry(otherEntry)
Looks for a JamFromEntry method in each child of the entry view and
sends the same message to its childviews if appropriate. It then retargets the
view to display the changes. For more information, see the slot view’s
redefinition of JamFromEntry (page 3-50).
otherEntry            A soup entry. This is intended to be an entry other than
                      the one to which the entryView is already targeted.

Retarget
myEntryView:Retarget()
Changes the display for the viewDef(s) and dataDef(s) before conditionally
sending the Retarget message to each child view. For more information,
see the slot view’s redefinition of Retarget (page 3-59).

DoRetarget
myEntryView:DoRetarget()
If received by the entry layer, it performs a ReTarget on itself. If received by
the layout layer, it performs a ReTarget, with a non-nil value, on itself.

newtFalseEntryView
This proto, which is based on newtEntryView, allows the use of the
NewtApp framework’s slot view protos and stationary without the rest of
the NewtApp structure for updating entries. It is ideal for converting an
existing non-NewtApp application to use the NewtApp slot view protos.
When you use slot views or stationary outside a NewtApp application, you
must put them in a newtFalseEntryView proto and make sure the
target and targetView slots are set. This is accomplished by sending a
Retarget message to the newtFalseEntryView whenever entries are
changed.

[p. 3-45]
Writing a changed entry back to the soup is the responsibility of the
application. You may want to set up a flush timer, or at least write back
changes when scrolling and closing.

Slot descriptions
targetSlot     Optional. Defaults to 'target. There’s no need to reset
               it if the slot in the parent context of this view, which
               holds the current entry (or target), is named target. If
               not, set it to the symbol that refers to the slot in the
               parent context that holds the data from the target entry.
dataCursorSlot Optional. Defaults to 'dataCursor. There’s no need to
               reset it if the slot in the parent context of this view,
               which refers to the main soup cursor, is named
               dataCursor. If not, set it to the symbol that refers to
               the slot in the parent context that refers to the main
               soup cursor.
dataSoupSlot   Optional. Defaults to 'dataSoup. There’s no need to
               reset it if the slot in the parent context of this view,
               which refers to the main soup, is named dataSoup. If
               not, set it to the symbol that refers to the slot in the
               parent context that refers to the main soup.
soupQuerySlot Optional. Defaults to 'soupQuery. There’s no need to
               reset it if the slot in the parent context of this view,
               which refers to the soup query, is named soupQuery. If
               not, set it to the symbol that refers to the slot in the
               parent context that refers to the soup query.
The newtFalseEntryView inherits all the methods documented in the
newtEntryView proto, although they have been altered slightly to provide
a simulated NewtApp application environment.

newtRollEntryView
This proto is based on the newtEntryView proto and is equivalent to it,
except that it supports the roll style application (as implemented by the
newtRollEntryView proto). It dynamically sizes the entries, depending on
the size of the viewDef. You must use stationery with this proto.

[p. 3-46]
Slot descriptions
target         Set by the system to point to the current entry.
targetView     Refers to the newtRollEntryView proto itself, so that
               routing and other system services can use it.
bottomlessHeight
               Optional. Sets the height of the entry view when it is the
               last item in a roll style application. Set to the constant
               kEntryViewHeight.

newtEntryPageHeader
This proto implements the standard header/divider bar for a page entry
view. If this header is displayed in association with some stationery (a
dataDef is the current target entry) and it has an icon assigned to its icon
slot (page 3-48) that icon is used at the far left of the header. Otherwise a
default icon provided by the system is used.
When you press the header icon on the left of the bar, the newtInfoBox
proto page 3-47 is automatically opened. If your entry has a title slot, the
title is displayed in the area where the date is shown; otherwise, the date is
displayed. You can see all these features in the built-in Notes application.

Figure 3-11         A page header

newtEntryRollHeader
This proto implements the standard header/divider bar in a roll entry view.
If this header is displayed in association with some stationery (a dataDef is
the current target entry) and if the dataDef has an icon assigned to its icon
slot (page 3-48), it is used at the far left of the header. Otherwise, a default
icon provided by the system is used.

[p. 3-47]
When you tap the header icon, a newtInfoBox proto (page 3-47) is
automatically displayed. If your entry has a title slot, the title is displayed;
otherwise, the date is displayed. You can see all of these features in the
built-in Notes application. A roll header is shown in Figure 3-12.

Figure 3-12         A roll header

Slot descriptions
hasFiling                 Optional. Defaults to true. Set to nil for no Filing or
                          Action buttons.
resizable                 Optional. Defaults to true. Set to nil for no drag
                          resizing.

newtEntryViewActionButton
This is the standard Action button. It must be a child of the entry view. It
handles the usual routing actions, but in the entry view rather than the
application base view context.

newtEntryViewFilingButton
This is the standard Filing button, but it must be a child of the entry view. It
handles the usual filing actions, but in the entry view rather than the
application base view context.

newtInfoBox
This is a floating view based on protoFloatNGo. It displays informational
text including the date, the size of the target entry, and the storage location of
the entry. It also contains an input line with the label “Title.” If the text on

[p. 3-48]
that line is changed, the new text is saved automatically and displayed next
to the icon on the title bar after the proto is closed.
If your application uses stationery, the icon you declared in the icon slot is
used next to its description, which is also taken from the dataDef. You need
to add nothing to get a view that looks very similar to the one from the
built-in Notes application shown in Figure 3-13.

Figure 3-13         A NewtApp Information slip

Slot descriptions
icon                      Optional. An icon representing the object about which
                          the information is provided.
description               Optional. A string describing the entry being displayed.

[p. 3-49]
Slot View Protos

        The slot view protos include all the protos you use to view and edit the data
        held in the slots of a soup entry. The slot view protos usually have a
        one-to-one correspondence with soup slots.
        There are two categories of slot views:
        ■   Simple read-only (RO) and edit views
        ■   Labelled input-line protos
        All slot views assume a soup entry has been set by the parent proto as the
        value of the target slot. The target slot is a reference to the soup entry
        containing the data to be displayed in a slot view. This soup entry will also
        stores the user-entered data.
        This is set at run time by the NewtApp framework, where target is a slot
        defined in the newtApplication base view. The targetView is the
        newtEntryView proto that contains the slot view in which the target data is
        to be displayed.
        When slot views are used outside a NewtApp application, the target and
        targetView slots must be set by you. In this case, the slot view protos must
        be contained by a newtFalseEntryView proto (page 3-44), which must be
        the view referred to by the targetView slot.
        Slot views also require a path slot. Depending on the proto, this slot must be
        a path expression leading to a slot that holds a certain kind of data. For
        instance, the path slot of a newtROTextDateView proto must refer to a slot
        in an entry that contains dates.
        Also included in this view category are two protos: newtEntryLockedIcon,
        (page 3-59) which you can use to indicate locked media or read-only views
        and newtStationeryView (page 3-59) which provides a bounding box for
        your dataDef stationery component.

[p. 3-50]
Slot description
path                 Required for all slot views. A symbol that is a path
                     expression to the slot in the target frame where the
                     initial value for the input line resides, and in which the
                     final value is to be stored.
                     The slot identified by the path expression should
                     contain the specified data for the specific slot view.
Also defined for the slot view protos is a TextScript method that displays
the text for the target entry and a JamFromEntry method that puts the path
of a new entry into the path slot. These work for all simple slot views.

TextScript
mySlotView:TextScript()
Returns a text representation of the data at the specified path in the target
soup entry for any slot view in your application.

JamFromEntry
mySlotView:JamFromEntry(otherEntry)
Replaces the path expression in the path slot with a new path expression.
The new path is formed by appending the value of the otherEntry parameter
to the path expression that leads to the soup entry in which the slot resides,
which it obtains from the jamSlot slot (if it’s not nil).
This essentially resets the target entry to a different entry and causes the
display to change so the user is looking at the new value.
otherEntry           A soup entry. This is intended to be an entry other than
                     the one to which the entryView is already targeted.
For an example of when you might want to use this method, imagine you are
developing an order-entry system. You want the customer address stored in
the order, but it’s in the Names soup. To extract the data, you set the
jamSlot to a path expression that leads to the address in the Names soup
and send the JamFromEntry message with the Names soup entry as the
value of the otherEntry parameter.

[p. 3-51]
newtROTextView
This proto displays read-only text. It is the base proto for the rest of the
simple slot views.

Slot descriptions
path                  Required. The slot identified by this path expression is
                      the slot from which to get the initial text to display in
                      this view, and in which to store the final value.
styles                Optional. Defaults to nil.
tabs                  Optional. Defaults to nil.
jamSlot               Optional. Defaults to nil. If this view has a jamSlot
                      that is not nil, the slots from an entry passed to the
                      JamFromEntry method are placed (“jammed”) into the
                      soup slot referred to by path.
                      The jamSlot may be set to a path expression that
                      defines the path to use to extract data from a slot in an
                      entry, when the entry is not the one already targeted by
                      the entry view (which encloses the slot view).
See also the methods TextScript and JamFromEntry in “Slot View
Protos” (page 3-49).

newtTextView
This is the other base proto for the slot views; it is based on the read-only text
view (newtROTextView). Use it to display editable text that does not need a
label.

Slot descriptions
path                  Required. The slot identified by this path expression is
                      the slot from which to get the initial text to display in
                      this view, and in which to store the final value.
styles                Optional. Defaults to nil.
tabs                  Optional. Defaults to nil.

[p. 3-52]
jamSlot             Optional. Defaults to nil. If this view has a jamSlot
                    that is not nil, the slots from an entry passed to the
                    JamFromEntry method are placed (“jammed”) into the
                    soup slot referred to by path.
                    The jamSlot may be set to a path expression that
                    defines the path to use to extract data from a slot in an
                    entry, when the entry is not the one already targeted by
                    the entry view (which encloses the slot view).
See also the methods TextScript and JamFromEntry in “Slot View
Protos” (page 3-49).

newtRONumView
A read-only view for numbers, which is based on the NewtApp read-only
text view (newtROTextView). It has functionality added for number
formatting.

Slot descriptions
path                Required. The slot identified by this path expression is
                    the slot from which to get the initial text to display in
                    this view, and in which to store the final value.
format              Optional. The format string for displaying the data
                    defaults to %.10g and a 10-place decimal. See
                    FormattedNumberStr (page 23-17) for complete
                    details.
integerOnly         Optional. Defaults to true, signaling that conversion
                    from text to number should result in an integer.
See also the methods TextScript and JamFromEntry in “Slot View
Protos” (page 3-49).

newtNumView
An editable number view that is based on the read-only number view
(newtRONumView) and inherits its slots. Specify number formatting by
assigning values to the format and integerOnly slots.

[p. 3-53]
Slot descriptions
path                Required. The slot identified by this path expression is
                    the slot from which to get the initial text to display in
                    this view, and in which to store the final value.
format              Optional. The format string for displaying the data
                    defaults to %.10g and a 10-place decimal.
integerOnly         Optional. Defaults to true, signaling that conversion
                    from text to number should result in an integer. A value
                    of nil allows real (decimal) numbers.
See also the methods TextScript and JamFromEntry in “Slot View
Protos” (page 3-49).

newtROTextDateView
This proto is set to contain text and dates. Depending on which of the two
slots, longFormat or shortFormat, is non-nil, this proto displays either
long or short dates, such as February 29, 1984, or 2/29/84.

Slot descriptions
path                Required. The slot identified by this path expression is
                    the slot from which to get the initial text or date to
                    display in this view, and in which to store the final
                    value.
longFormat          Optional. Defaults to yearMonthDayStrSpec, which
                    is a format for use by the LongDateStr function
                    (page 17-23). The longdate specification is defined by
                    the system. Either this slot or the shortFormat slot
                    should not be nil, so the view can choose the format.
shortFormat         Optional. Defaults to nil. This is a format defined by
                    the system for use by the ShortDateStr function
                    (page 17-24).
See also the methods TextScript and JamFromEntry in “Slot View
Protos” (page 3-49).

[p. 3-54]
newtTextDateView
This editable view is based on its read-only version
(newtROTextDateView) and inherits its slots.

Slot descriptions
path                 Required. The slot identified by this path expression is
                     the slot from which to get the initial text or date to
                     display in this view, and in which to store the final
                     value.
longFormat           Optional. Defaults to yearMonthDayStrSpec, which
                     is a format for use by the LongDateStr function
                     (page 17-23). The longdate specification is defined by
                     the system. Either this slot or the shortFormat slot
                     should not be nil, so the view can choose the format.
shortFormat          Optional. Defaults to nil. This is a format defined by
                     the system for use by the ShortDateStr function
                     (page 17-24).
See also the methods TextScript and JamFromEntry in “Slot View
Protos” (page 3-49).

newtROTextTimeView
This proto is based on the newtROTextView proto, but has functionality
added to display and format a time string. The slot to be displayed must
contain a time or text.

Slot descriptions
path                 Required. The slot identified by this path expression is
                     the slot from which to get the initial text and/or time to
                     display in this view, and in which to store the final
                     value.
format               Optional. Defaults to ShortTimeStrSpec which is a
                     format for use by the TimeStr function (page 17-27).

[p. 3-55]
See also the methods TextScript and JamFromEntry in “Slot View
Protos” (page 3-49).

newtTextTimeView
This editable view protos from its read-only version (newtROTextTimeView)
and inherits its slots.

Slot descriptions
path                Required. The slot identified by this path expression is
                    the slot from which to get the initial text and/or time to
                    display in this view, and in which to store the final
                    value.
format              Optional. A format for use by the TimeStr function
                    (page 17-27). Defaults to ShortTimeStrSpec.
See also the methods TextScript and JamFromEntry in “Slot View
Protos” (page 3-49).

newtROTextPhoneView
This view, which is based on the newtROTextView proto, displays a
telephone number from the application soup.

Slot description
path                Required. The slot identified by this path expression is
                    the slot from which to get the initial phone number to
                    display in this view, and in which to store the final
                    value.
See also the methods TextScript and JamFromEntry in “Slot View
Protos” (page 3-49).

[p. 3-56]
newtTextPhoneView
This view, based on the newtROTextView proto, formats a number entered
into it by a user as a telephone number.

Slot description
path                 Required. The slot identified by this path expression is
                     the slot from which to get the initial numbers to display
                     in this view, and in which to store the final value.
See also the methods TextScript and JamFromEntry in “Slot View
Protos” (page 3-49).

newtROEditView
This is a fixed-size edit view that displays the application soup. It may also
be set up to have its own scrollers by setting the optionFlags slot.

Slot descriptions
doCaret              Optional. Defaults to true, which autosets the caret.
optionFlags          Optional. Defaults to kNoOptions (which has a
                     numeric value of 0) and sets the scrollers not to show.
                     The constant kHasScrollersOption (which has a
                     numeric value of 1) sets them to show.
viewLineSpacing
                     Optional. Defaults to 28.
path                 Required. The slot identified by this path expression is
                     the slot from which to get the initial numbers to display
                     in this view, and in which to store the final value.
This proto also defines the method ScrollToWord for your convenience.
See also the methods TextScript and JamFromEntry in “Slot View
Protos” (page 3-49).

[p. 3-57]
ScrollToWord
myeditView:ScrollToWord(words, hilite)
This method finds the specified word, scrolls the edit view to the found
word, and highlights it—if the hilite parameter is true. If no match is found
for the specified word in any view child of the edit view, ScrollToWord
does nothing. This method does not work in roll layouts.
words                     May be a string or an array of single words to find.
hilite                    If true, the matching text of the paragraph view is
                          highlighted.

newtEditView
This view protos is based on its read-only version (newtROEditView) and
behaves simply, somewhat like a clEditView. (See “General Input Views”
beginning on page 8-6 in Newton Programmer’s Guide.) Unlike the read-only
version, this proto accepts user-entered text. A newtEditView, with scroll
bars showing, is shown in Figure 3-14. This proto can use any of the
NewtROEditView slots (page 3-56).

Figure 3-14         A newtEditView proto

See also the methods TextScript and JamFromEntry in “Slot View
Protos” (page 3-49).

[p. 3-58]
newtCheckBox
This view is based on the protoCheckBox page 6-24. Basically, it works so
the check mark is on when the value of the target.(path) slot is equal to
the value of the assert slot. If you want more complex behavior, override
the ViewSetupFormScript and the ValueChanged method.

Slot descriptions
path                Required. The slot identified by this path expression is
                    the slot from which the initial text to display in this
                    view is gotten, and in which the final value is to be
                    stored.
assert              Optional. Defaults to true. Holds the “checked” value
negate              Optional. Defaults to nil. Holds the “unchecked” value.
The values of assert and negate are written back to and read from target.
See also the methods TextScript and JamFromEntry in “Slot View
Protos” (page 3-49).
This proto also implements the following two methods.

ViewSetupFormScript
myCheckbox:ViewSetupFormScript()
Checks the value of target.(path)for equality against the value of the
assert slot. Override this method for more complex behavior.

ValueChanged
myCheckbox:ValueChanged()
If the equality check in the ViewSetupFormScript is non-nil, the slot
target.(path) is set to the assert value; otherwise, it is set to the
negate value. Override this method for more complex behavior.

[p. 3-59]
newtStationeryView
This view holds nothing; its function is to give a viewDef its bounding box. It
contains the instantiated view of a ViewDef template. This proto is different
from the newtStationery proto, page 4-3 which you use to create a
dataDef.

newtEntryLockedIcon
You use this proto to show a lock icon if the slot is on locked media, on a
ROM card, or contained in a read-only view. The newtEntryLockedIcon
proto is set either to show or not show when your view is opened.

Slot description
icon                  Optional. Defaults to nil; it may also have the value
                      lockedIcon.
The following methods are defined internally to newtEntryLockedIcon.
They should not be changed, or the proto does not work as documented.

Retarget
myLockedIcon:Retarget()
Calls SetIcon to show either the locked or unlocked icon (according to
whether the store is locked or in ROM) and redraws the icon.

SetIcon
myEntryLockedIcon:SetIcon()
Checks the target soup entry to find out if it is or locked or in ROM. If it is,
the locked icon is displayed.

[p. 3-60]
Labelled Input-Line Slot View Protos
              The NewtApp labelled input-line protos function similarly to the
              protoLabelInputLine family of protos. (If you are not familiar with those
              protos, you may read about them in Chapter 8, “Text and Ink Input and
              Display.”)
              In addition to their label and pop-up menu capabilities, these protos include
              the flavor and access slots. The access slot limits the type of access each
              label input-line slot view allows. The flavor slots contain references to the
              NewtApp filter protos. These protos assign appropriate pickers and correct
              formatting for the intended data type. They are enumerated in Table 3-1.

              Table 3-1       The NewtApp filters used to set the flavor slot

Filter*               Description                              Slots
newtTextFilter        This is the filter the other filter      This proto contains no slots for
                      protos are based on. It allows           you to set.
                      the label input-line proto,
                      which uses it as the value of its
                      flavor slot, to accept text
                      input.
newtInteger           This filter is based on the              format: Optional. Defaults to
Filter                newtTextFilter proto. It is set          %.10g. You should change this
                      to accept only integers as input         as needed.
                      and contains a format slot,
                      which you may set.
newtNumber            This filter is based on the              format: Optional. Defaults to
Filter                newtIntegerFilter proto. It              %.10g. You should change this
                      is set to accept all numbers as          as needed.
                      input and contains a format
                      slot, which you may set.

[p. 3-61]
Table 3-1       The NewtApp filters used to set the flavor slot (continued)

Filter*              Description                              Slots
newtDateFilter       This filter is based on the              shortFormat: Optional.
                     newtTextFilter proto. It is set          Defaults to nil. May be set
                     to accept dates as input and             to a format used by the
                     contains two format slots,               ShortDateStr function.
                     which you may set; one must
                     be set to a non-nil value. This          longFormat: Optional. Defaults
                     proto specifies that the                 to yearMonthDayStrSpec, a
                     protoDatePopup picker is to              format used by the LongDateStr
                     be used.                                 function.

newtSimple           This filter is based on the              shortFormat: Optional.
DateFilter           newtDateFilter proto and, is             Defaults to nil. May be set
                     similarly set to accept and              to a format used by the
                     format dates. This filter allows         ShortDateStr function.
                     dates that look like 5/15/55 or
                     5/15 and is useful for birthday          longFormat: Optional. Defaults
                     input lines. It also contains two        to monthDayStrSpec, which is
                     format slots, one of which must          the format used by the
                     be set to a non-nil value.               LongDateStr function to
                                                              withhold the year.
newtTimeFilter       This filter is based on the              format: Optional. Defaults to
                     newtTextFilter proto. It                 shortTimeStrSpec. You should
                     contains a format and                    change this as needed.
                     increment slot, which you
                     may set. If an input line of a           increment: Optional. Defaults
                     newtTimeFilter flavor uses a             to 10.
                     pop-up menu, a
                     protoTimePopup picker is
                     specified by this proto.

[p. 3-62]
Table 3-1       The NewtApp filters used to set the flavor slot (continued)

Filter*              Description                              Slots
newtDateN            This filter is based on the              shortFormat: Optional.
TimeFilter           newtTextFilter proto. It                 Defaults to nil. May be set to a
                     contains the slots format,               format used by the
                     longFormat, and                          ShortDateStr function.
                     shortFormat, which you may
                     set. Note that of the two slots,         longFormat: Optional. Defaults
                     longFormat and                           to yearMonthDayStrSpec, the
                     shortFormat, one must be set             format used by the LongDateStr
                     to a non-nil value.                      function to withhold the year.

                     If an input line of a                    format: Optional. Defaults to
                     newtDateNTimeFilter flavor               shortTimeStrSpec. You should
                     uses a pop-up menu, a                    change this as needed.
                     protoDateNTimePopup
                     picker is specified by this proto.
newtPhoneFilter      This filter is on the                    kind: Optional. Defaults to nil.
                     newtTextFilter proto and is              The built-in types include fax,
                     used to format numbers as                home, and work, and are used
                     phone numbers.                           to change the label for the
                                                              input line.
newtCityFilter       This filter is based on the              This proto contains no slots for
                     newtTextFilter proto and is              you to set.
                     used to format text as cities.
newtStateFilter      This filter is based on the              This proto contains no slots for
                     newtTextFilter proto and is              you to set.
                     used to format text as state
                     names or abbreviations.
                     If an input line of a
                     newtStateFilter flavor
                     uses a pop-up menu, a
                     protoLocationPopup picker
                     is specified by this proto.

[p. 3-63]
Table 3-1       The NewtApp filters used to set the flavor slot (continued)

Filter*                      Description                                 Slots
newtCountry                  This filter is based on the                 This proto contains no slots for
Filter                       newtTextFilter proto and is                 you to set.
                             used to format text as country
                             names or abbreviations.
                             If an input line of a
                             newtCountryFilter flavor
                             uses a pop-up menu, a
                             protoLocationPopup picker
                             is specified by this proto.
newtSmartName                This filter is based on the                 This proto contains no slots for
Filter                       newtTextFilter proto and is                 you to set.
                             used to present the Names
                             soup to the user, who may
                             choose a name that appears on
                             the input line.
                             If an input line of a
                             newtSmartNameFilter flavor
                             uses a pop-up menu, a
                             protoPeoplePopup picker is
                             specified by this proto.
     *Filter names in the first column are all one word. They have been broken here due to space
          limitations.

                     newtProtoLine
                     The newtProtoLine is the base view for the input line protos. This proto
                     inherits behavior from both the view class clView and the proto
                     newtROTextView. In addition, it contains built-in code that creates the label
                     picker and interprets menu item commands.
                     Most of the following slots are included for your information only. The only
                     slot you should change for the built-in protos is the label slot. Do not
                     change the access or flavor of the other slots; they will not work as planned.

[p. 3-64]
Slot descriptions
label                 Optional. Defaults to the empty string. Provides a string
                      containing the text you wish to display in the input-line
                      label.
labelCommands         Optional. An array of strings that should appear in a
                      picker when the user taps the label. If this slot is
                      supplied, the picker feature is activated and the label is
                      shown with a diamond to its left to indicate that it is a
                      picker. The currently selected item in the list, if there is
                      one, is marked with a check mark to its left. A sample
                      value is

                      ["picker option one", "picker option two"]
curLabelCommand
                      Optional. If the labelCommands slot is supplied, this
                      slot specifies which item in that array should be initially
                      marked with a check mark. Specify an integer, which is
                      used as an index into the labelCommands array. If you
                      omit this slot, no item is initially marked with a check
                      mark. Note that you must update this value when a
                      different value is chosen.
usePopup              Optional. Defaults to true. When set to true and you
                      provide a labelCommands array, the input-line label
                      displays a diamond, indicating a picker (pop-up menu).
access                Optional. Defaults to 'readWrite. Valid values
                      include 'readWrite, 'readOnly, and 'pickOnly. Do
                      not change this value for the built-in protos, or they will
                      not work as expected.
flavor                Optional. Defaults to newtFilter. See Table 3-1 for a
                      list of filters. Do not change this value for the built-in
                      protos or they will not work as expected.
memory                Optional. Defaults to nil. Used to reference a list of the
                      last n items chosen. The value of this slot is a symbol
                      that names the list. The symbol must incorporate your
                      developer signature.

[p. 3-65]
This proto also contains the following methods:

ChangePopup
myProtoLine:ChangePopup(item, entry)
Allows you to change a menu item before it is displayed (assuming there is a
picker menu). For example, if you do a name query, but want to display “Bob
Johnson, Apple” instead of just “Bob,” use this method. If ChangePopup
isn’t defined, the menu just shows the original data.
item                  An item to be displayed in the picker menu.
entry                 The entry corresponding to the item selected from the
                      picker menu.

UpdateText
myProtoLine:UpdateText(newText)
Updates text for an Undo action. It changes the old text to the text passed in
as a parameter and posts that change to the Undo system service.
newText               A string to which the entry is changed, which is passed
                      in as the parameter to this method.

newtLabelInputLine
This proto is used for a one-line input field that includes a text label and can
optionally feature a pop-up menu. It is similar to protoLabelInputLine,
and can use all of the slots available to that proto. It also shares some
behavior (jamSlot, etc.) with the text view, and is based on the
newtProtoLine proto.
The newtLabelInputLine proto is a one-line input field that includes a
text label at its left. When a labelCommands array is provided, a diamond
appears to the left of the label and the contents of the array appear in a
picker menu. Without labelCommands, the newtLabelInputLine proto
appears as shown in Figure 3-15.

[p. 3-66]
Figure 3-15         A NewtApp label input line

Slot descriptions
access                    Optional. Defaults to 'readWrite. Valid values
                          include 'readWrite, 'readOnly, and 'pickOnly. Do
                          not change this value for the built-in protos, or they will
                          not work as expected.
label                     Optional. Defaults to the empty string. Set to a string
                          such as “Some Text”, which is the label text you wish
                          to display.
labelFont                 Optional. Sets the font used for the label. The default is
                          ROM_fontSystem9Bold.
labelCommands             Optional. An array of strings that should appear in a
                          picker when the user taps the label. If this slot is
                          supplied, the picker feature is activated and the label is
                          shown with a diamond to its left to indicate that it is a
                          picker. The currently selected item in the list, if there is
                          one, is marked with a check mark to its left. A sample
                          value is:
                          ["picker option one", "picker option two"]
curLabelCommand
                          Optional. If the labelCommands slot is supplied, this
                          slot specifies which item in that array should be initially
                          marked with a check mark. Specify an integer, which is
                          used as an index into the labelCommands array. If you
                          omit this slot, no item is initially marked with a check
                          mark.
usePopup                  Optional. Defaults to true. When set to true and you
                          provide a labelCommands array, the input line label
                          displays a diamond, indicating a picker (pop-up menu).
path                      Required. The path expression should identify the soup
                          slot where the text is saved. An example is
                         [pathExpr: kAppSoupSymbol, 'someText]

[p. 3-67]
flavor                Set to newtTextFilter; do not change this, or the
                      proto will not work as expected.

newtROLabelInputLine
This is the same as newtLabelInputLine, except that there is no dotted
line and the text displayed is read-only.

Slot descriptions
label                 Optional. Defaults to the empty string. Provide a string
                      containing the text you wish to display in the input-line
                      label. An example is
                      "Some Text:"
path                  Required. The path expression should identify the soup
                      slot where the text is saved. An example is
                      [pathExpr: kAppSoupSymbol, 'someText]
flavor                Set to newtNumberFilter; do not change this, or the
                      proto will not work as expected.

newtROLabelNumInputLine
This proto (the read-only version and its editable counterpart) is the numeric
equivalent of the newtLabelInputLine protos. It is based on the
newtProtoLine proto, but has a newtNumberFilter as the value of its
flavor slot, which imparts number formatting features to it.
The read-only display consists of the label designated in the label slot and
the data stored in the location specified by the path slot, but without a
dotted line for the input line. Note that it is not possible to create a picker for
a newtROLabelInputLine. An example is shown in Figure 3-16.

[p. 3-68]
Figure 3-16         A NewtApp label display line for text

Slot descriptions
label                     Optional. Defaults to the empty string. Provides a string
                          containing the text you wish to display in the input-line
                          label. An example of a valid value is

                          "A Number:"
path                      Required. A path expression of the form:

                          [pathExpr: yourSoupSymbol, 'aNumber]

newtLabelNumInputLine
This is the same as the newtROLabelNumInputLine, except that data may
be entered on the dotted input line and is saved to the data location specified
in the path slot. The proto, with a labelCommands array with the specified
value ["1","2","3","4","5"] and a true value for the usePopup slot,
is shown in Figure 3-17.

Figure 3-17         A NewtApp label number input line

[p. 3-69]
Slot descriptions
access                Optional. Defaults to 'readWrite. Valid values
                      include 'readWrite, 'readOnly, and 'pickOnly. Do
                      not change this value for the built-in protos, or they will
                      not work as expected.
label                 Optional. Defaults to the empty string. Provides a string
                      containing the text you wish to display in the input line
                      label. An example of a valid value is

                      "A Number:"
labelCommands         Optional. An array of strings that should appear in a
                      picker when the user taps the label. If this slot is
                      supplied, the picker feature is activated and the label is
                      shown with a diamond to its left to indicate that it is a
                      picker. The currently selected item in the list, if there is
                      one, is marked with a check mark to its left. A sample
                      value is: ["1","2","3","4","5"]
usePopup              Optional. Defaults to true. When set to true and you
                      provide a labelCommands array, the input-line label
                      displays a diamond, indicating a picker (pop-up menu).
path                  Required. A path expression of the form

                      [pathExpr: yourSoupSymbol, 'aNumber]
flavor                Set to newtNumberFilter; do not change this, or the
                      proto will not work as expected.

newtLabelDateInputLine
This proto allows inputs of dates through a system-provided picker or by
directly entering them on the input line. A label date input-line view is
shown in Figure 3-18.

[p. 3-70]
Figure 3-18         A NewtApp label date input line

When a date is entered on the input line, the calendar changes to match. If
the date is written in any other format than the one shown in Figure 3-18, it
is accepted and recognized but is changed automatically to the date format
shown in the figure.
Note that neither the labelCommands nor the usePopup slot is necessary
with this proto. The pop-up menu is specified in the newtDateFilter.

Slot descriptions
access                    Optional. Defaults to 'readOnly. Valid values include
                          'readWrite and 'pickOnly. Do not change this
                          value for the built-in protos, or they will not work as
                          expected.
label                     Optional. Defaults to the empty string. Provides a string
                          containing the text you wish to display in the input-line
                          label.
path                      Required. A path expression that leads to a slot with a
                          date in it, of the form

                         [pathExpr: soupSymbol, 'aDate]

[p. 3-71]
flavor                   Set to newtDateFilter; do not change this, or the
                         proto will not work as expected.

newtROLabelDateInputLine
This is the same as the newtLabelDateInputLine except that it is used to
display, not edit, a date from a soup slot. As with all the read-only input-line
protos, the dotted line disappears when it is displayed. An example is shown
in Figure 3-19.

Figure 3-19         A newtROLabelDateInputLine proto

Slot descriptions
label                    Optional. Defaults to the empty string. Provides a string
                         containing the text you wish to display in the input-line
                         label.
path                     Required. A path expression that leads to a slot with a
                         date in it, of the form

                        [pathExpr: soupSymbol, 'aDate]
flavor                   Set to newtDateFilter; do not change this, or the
                         proto will not work as expected.

newtLabelSimpleDateInputLine
This proto accepts simple dates (dates without the year, such as 7/24 and
July 24) in addition to fully specified dates (such as 7/24/88 and July 24,
1988). It is useful for birthday and anniversary fields. The
newtLableSimpleDateInputLine proto is based on the
newtProtoLine proto. It is shown in Figure 3-20.

[p. 3-72]
Figure 3-20         The simple date input line

Slot descriptions
access                    Optional. Defaults to 'readWrite. Valid values
                          include 'readOnly, and 'pickOnly. Do not change
                          this value for the built-in protos, or they will not work
                          as expected.
label                     Optional. Defaults to the empty string. Provide a string
                          containing the text you wish to display in the input-line
                          label.
path                      Required. A path expression that leads to a slot with a
                          date in it, of the form:

                          [pathExpr: soupSymbol, 'birthday]
flavor                    Set to newtSimpleDateFilter; do not change this, or
                          the proto will not work as expected.

newtNRLabelDateInputLine
This proto is based on newtProtoLine and allows date input through a
system-provided protoDatePopup picker. The initial display is simply the
label with a diamond to its left and no input line following it. Once a date

[p. 3-73]
has been displayed, any attempt to edit it causes the date picker to display. It
is shown in Figure 3-21.

Figure 3-21         Date input with picker-only access

Slot descriptions
access                    Optional. Defaults to 'pickonly. Valid values include
                          'readWrite, 'readOnly, and 'pickOnly. Do not
                          change this value for the built-in protos, or they will not
                          work as expected.
flavor                    Set to newtDateFilter; do not change this, or the
                          proto will not work as expected.
label                     Optional. Defaults to the empty string. Provides a string
                          containing the text you wish to display in the input-line
                          label.
path                      Required. A path expression that leads to a slot with a
                          date in it, of the form:

                          [pathExpr: yourSoupSymbol, 'date]

[p. 3-74]
newtROLabelTimeInputLine
This proto is based on newtProtoLine and is set to display a time. No
input or editing is recognized.

Slot descriptions
label                     Optional. A string which labels the input line.
path                      Required. A path expression, that leads to a slot with a
                          time in it, of the form

                         [pathExpr: soupSymbol, 'time]
flavor                    Set to newtTimeFilter; do not change this, or the
                          proto will not work as expected.

newtNRLabelTimeInputLine
This allows date input through a system-provided protoTimePopup picker
only. The picker is specified by the newtTimeFilter, which is the value of
its flavor slot. You should not change this or the proto will not work as
expected. It is based on newtProtoLine. It appears as shown in Figure 3-22.

Figure 3-22         Time input with picker-only access

Slot descriptions
label                     Optional. A string that labels the input line.
flavor                    Set to newtTimeFilter; do not change this, or the
                          proto will not work as expected.
access                    Defaults to 'pickOnly, can be 'readOnly.

[p. 3-75]
newtLabelTimeInputLine
This proto provides a labelled input line for a time. When it initially displays,
the line is blank and a diamond appears to the left of the label. When the
label is tapped, a time picker displays. It is shown in Figure 3-23.

Figure 3-23         A newtLabelTimeInputLine proto

Slot descriptions
label                    Optional. A string that labels the input line.
flavor                   Set to newtTimeFilter; do not change this, or the
                         proto will not work as expected.
path                     Required. Must be a path expression identifying a soup
                         slot that holds a time.

newtNRLabelDateNTimeInputLine
This proto is set up to contain times and dates, and is based on
newtProtoLine. Depending on which of the two slots, longFormat or
shortFormat, is non-nil, this proto displays either long or short dates,
such as 10:05 AM, or 10:10 AM. For more information about these formats,
which are used in calls to LongDateStr and ShortDateStr, see “Date and
Time Format Specifications” (page 17-11).

Slot descriptions
flavor                   Set to newtDateNTimeFilter; do not change this, or
                         the proto will not work as expected.
access                   Defaults to 'pickOnly can be 'readOnly.

[p. 3-76]
path                  Required. Must be a path expression identifying a soup
                      slot that holds a date and time.
longFormat            Optional. Defaults to yearMonthDayStrSpec. The
                      longdate specification as defined by the system. Either
                      this slot or the shortFormat slot should be non-nil so
                      the view can choose the format.
shortFormat           Optional. Defaults to nil. This is a shortdate
                      specification as defined by the system. Either this slot or
                      the longFormat slot should be non-nil so the view
                      can choose the format.

newtLabelPhoneInputLine
This proto formats numbers as phone numbers, just like the
newtTextPhoneView (page 3-56), except that this proto has a label. It is
based on newtProtoLine.

Slot descriptions
flavor                Set to newtPhoneFilter; do not change this, or the
                      proto will not work as expected.
access                Defaults to 'readWrite.
label                 Optional. Defaults to the empty string. Provide a string
                      containing the text you wish to display in the input-line
                      label.
usePopup              Optional. Defaults to true. When set to true, the
                      input-line label displays a diamond, indicating a picker
                      (pop-up menu).
memory                Optional. Defaults to nil. This keeps track of the most
                      recent choices and displays them as items in the picker.
                      The value of this slot is a symbol that names the list. The
                      symbol must incorporate your developer signature.

[p. 3-77]
newtAreaCodeLine
This proto is for numbers only and specifically for area codes.
Double-tapping the input line displays the phone keyboard. It is based on
newtProtoLine.

Slot description
flavor                Set to newtPhoneFilter; do not change this, or the
                      proto will not work as expected.
access                Defaults to 'readWrite.
label                 Optional. Defaults to the empty string. Provide a string
                      containing the text you wish to display in the area code
                      line label.
path                  Required. Must be a path expression identifying a soup
                      slot that holds a area code.

newtAreaCodePhoneLine
Allows area code input, as well as phone number input. It contains the basic
functionality for parsing phone numbers, and for updating, targeting,
drawing, and setting up the views in which they occur. It is based on
newtProtoLine.

Slot descriptions
path                  Required. The slot identified by this path expression is
                      the slot from which the initial text to display in this
                      view is gotten, and in which the final value is to be
                      stored.
flavor                Set to newtPhoneFilter; do not change this, or the
                      proto will not work as expected.
access                Defaults to 'query
label                 Optional. Defaults to the empty string. Provide a string
                      containing the text to display in the input-line label.

[p. 3-78]
newtSmartNameView
This proto gets names from the Names application soup. It is based on
newtProtoLine, so it also implements a label. When you use it, a tap on
the picker menu item Other displays the protoPeoplePopup picker with
the names from the Names soup. If you wish to control this behavior, you
may implement your own version of the JamFromEntry method. See the
sample in the section, “Creating a Custom Labelled Input-Line Slot View”
(page 4-24) in Newton Programmer’s Guide.

Slot descriptions
flavor                Set to newtSmartNameFilter; do not change this, or
                      the proto will not work as expected.
access                Defaults to 'readWrite.
label                 Optional. Defaults to the empty string. Provide a string
                      containing the text you wish to display in the input line
                      label.
usePopup              Optional; the default is nil. If true, the proto creates a
                      pop-up menu under the label. If the user chooses an
                      item in the pop-up menu that item is displayed on the
                      input line and the value of the target is changed to refer
                      to the chosen soup entry. If the user chooses the menu
                      item, Other, the protoPeoplePicker is displayed,
                      allowing a choice from that soup.
path                  Required. A path expression leading to the slot in the
                      application soup where data changes should be stored.
