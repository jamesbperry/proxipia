# Newton Programmer's Reference 2.0, Chapter 13: Find Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 13-1]
This describes system prototypes (protos), functions, methods, and data
        structures used by the Find service.

Finder Protos
        The system supplies two finder protos on which to base your application’s
        finders.

        ROM_SoupFinder
        System-supplied prototype that supports the enumeration of found items in
        soup-based data. If your application stores its data in soups, base the finder
        frame resulting from your search method on the ROM_SoupFinder proto.
        Your finder frame, based on this proto, must contain the slots described in
        this section. The slots in the frame returned by a date find are the same as
        those in the returned finder frame for a text find. You can also add your own
        slots to this frame; the Find service ignores them.

[p. 13-2]
Slot description
owner                  Required. Set to a view that receives the
                       ShowFoundItem message (usually your application’s
                       base view).
cursor                 Required. The cursor returned by your search method’s
                       query.
title                  Required. A string that is your application’s user-visible
                       name. The system uses this string in the Find overview
                       to separate matches found in each application when
                       conducting global or selected finds. You can omit this
                       slot if the frame referenced by owner has a title slot.
findType               Required. Specifies whether the search is for text or
                       date. The value of this slot is always one of these
                       symbols: 'text, 'dateBefore, 'dateOn, or
                       'dateAfter.
findWords              Required. A n array of strings that specify the text to
                       match or the date to compare.
The following slot is used by the system:
selected               An array of currently-selected items. The format of this
                       array is not documented. You may determine the
                       number of selected items in it by passing this array to
                       the Length function.
The following methods are defined in the ROM_SoupFinder proto.

Count
soupFinder:Count()
Returns an integer value representing the total number of found items.

Note
Do not override this method. ◆

[p. 13-3]
Delete
soupFinder:Delete()
Deletes all currently selected items from writeable stores.
If you override this method, items can still be deleted and the crumple effect
still occurs, even if your override method does not call the inherited method.

FileAndMove
soupFinder:FileAndMove(labelsChanged,newLabel,storeChanged,newStore)
Files and/or moves the selected items.
labelsChanged          When this parameter is true, it signals that a new label
                       is being assigned.
newLabel               The new value for the label slot when the
                       labelsChanged parameter has the value true. This value
                       is undefined when the value of the labelsChanged
                       parameter is not true.
storeChanged           When true, a new store is being assigned.
newStore               The new store when the storeChanged parameter has the
                       value true. This value is undefined when the value of
                       the storeChanged parameter is not true.
You can override this method to perform additional application-specific
tasks; however, it is suggested that your version of this method call the
inherited method to actually file or move items. Note that the FileAndMove
message may be sent when no items are selected; thus, your override method
must check whether any items are selected before doing any work.

[p. 13-4]
ForEachSelected
soupFinder:ForEachSelected(callbackFunction)
Calls the callback function with each of the currently selected items as a
parameter.
callbackFunction       A function object you supply. This function must accept
                       one argument that is a soup entry, as in:
                       func(soupEntry) begin ... end;

Note
Do not override this method. ◆

GetTarget
soupFinder:GetTarget()
Returns a cursor for use by routing. You may override this method.

IsSelected
soupFinder:IsSelected(item)
Returns true if the specified item is selected in the Find overview.
item                   The found item to test.

Note
Do not override this method. ◆

Reset
soupFinder:Reset()
Resets a soup finder’s cursor to the first found entry. This method performs
none of the housekeeping tasks that the ReSync method does. In general,
you should use the ReSync method for resetting a soup finder.

Note
Do not override this method. ◆

[p. 13-5]
ReSync
soupFinder:ReSync()
Returns the finder to its initial state and resets the cursor to the first entry in
the set of found items. Generally, you should use this method to reset a soup
finder, rather than using the Reset method, which only resets the soup
finder’s cursor.
Call this method when disposing of the Find overview or when the user
changes items in the Find overview, to update and redisplay the overview.
For example, you need to call this method when moving or deleting an item
from the overview. You can also use this method to recover from errors
encountered when the attempt to display an item fails, such as when
advancing the cursor to an item returns nil or the 'deleted symbol.

Note
Do not override this method. ◆

SelectItem
soupFinder:SelectItem(item)
Marks the specified item as selected in the Find overview.
Your soup finder can replace this method with a slot containing the value
nil to suppress the display of checkboxes in the Find overview.
item                   The found item to mark as selected.

ShowFoundItem
soupFinder:ShowFoundItem(item, finder)
Displays the overview item passed to it as a parameter.
item                   An item returned as a result of a Find operation.
finder                 A frame that enumerates the items found via the Find
                       slip. Usually finder frames are based on the system
                       protos ROM_SoupFinder or ROM_CompatibleFinder.

[p. 13-6]
ShowEntry
soupFinder:ShowEntry(entry)
Causes the finding application to display the specified entry, opening the
application if necessary. This method does not close the Find overview.
entry                  The soup entry to display.

Note
Do not override this method. ◆

ShowOrdinalItem
soupFinder:ShowOrdinalItem(ordinal)
Shows an entry that is specified by an ordinal integer or symbol; it can be
used to scroll items in the Find overview. For example, to scroll to the next
item in the overview, you may increment or decrement the currentItem
index appropriately, call the appropriate cursor function to set the current
item to the new index, and then redisplay the overview.
ordinal                One of the symbols 'first, 'prev, or 'next, or an
                       integer; it is used to call the appropriate cursor method
                       to retrieve the specified entry.
For more information on cursor methods see “Data Storage and Retrieval”
(page 11-1) in Newton Programmer’s Guide

ZeroOneOrMore
soupFinder:ZeroOneOrMore()
Returns 0 if no entries were found, 1 if one entry was found, or another
number if more than one entry was found.

Note
Do not override this method. ◆

[p. 13-7]
ROM_CompatibleFinder
This system-supplied prototype supports finder frames for data that is not
stored in soups. If your application stores its data in arrays, for instance, you
should base your result frame on the ROM_CompatibleFinder proto. The
finder frame resulting from your searches must contain the slots described
here. You can also add your own slots to this frame; the Find service ignores
them.

Slot description
owner                  Required. The view that receives the ShowFoundItem
                       message; usually your application’s base view.
title                  Required. A string that is your application’s user-visible
                       name. In the Find overview, this string groups items
                       returned by applications that participated in a global or
                       selected find. You can omit this slot if the frame
                       referenced by owner has a title slot.
findType               Required. Specifies whether the search is for text or
                       date. The value of this slot is always one of the symbols
                       'text, 'dateBefore, 'dateOn, or 'dateAfter.
findWords              Required. A n array of strings that specify the text to
                       match or the date to compare.
items                  Required. An array of found items returned by your
                       search method.
Each frame in the items array must contain these slots:
_proto                 Optional. However, it is recommended that you
                       reference the data item rather than using the data item
                       directly, because global searches alter the items frame
                       destructively. Referencing the application data frame
                       through the _proto slot ensures that the original data
                       remains intact.
title                  Required. The string that represents this item in the
                       Find overview.

[p. 13-8]
Your items frame should look like the following code sample, which depicts
the frame returned by a search that found two items, currently stored in an
array named foundItems:

items := [
                       { // protect data by putting in proto chain
                       _proto:foundItems[0],

                       // string displayed in the Find overview
                       title:"First",

                       // create as many slots as needed for
                       // application-specific information
                       slotName: "some more data"
                       },

                       {_proto: foundItems[1],
                         title: "Second",
                         slotName: "some more data"
                       }
                ];

IMPORTANT
Global searches destructively alter the items frame. Because
your application’s Find method (the same one used for local
searches) is called by the system when the user requests a
global search, each element of your items array should use
a _proto slot to reference the data found in the search,
rather than accessing the data directly. ▲
The following slot is used by the system:
selected                  An array of currently-selected items. The format of this
                          array is not documented. You may determine the
                          number of selected items in it by passing this array to
                          the Length function.

[p. 13-9]
The following methods are defined in the ROM_CompatibleFinder proto.

ConvertToSoupEntry
compatibleFinder:ConvertToSoupEntry(item)
Returns a soup entry corresponding to the specified item from the found
items array.
item                   An element of the items array in the finder frame.

Count
compatibleFinder:Count()
Returns an integer value representing the total number of found items.

Delete
compatibleFinder:Delete()
Deletes all currently selected items from writeable stores.
You should override this method if your data is stored in anything other than
a single soup. If you do not want to override this method, you should
considering not allowing the checkbox to appear by your found items. This
is done by including a SelectItem slot set to nil in your finder frame.
If you override this method, items can still be deleted and the crumple effect
still happens, even if your override method does not call the inherited
method.

FileAndMove
compatibleFinder:FileAndMove(labelsChanged,newLabel,storeChanged,
newStore)
Files and/or moves the selected items.
You should override this method if your data is stored in anything other than
a single soup. If you do not want to override this method, you should
considering not allowing the checkbox to appear by your found items. This
is done by including a SelectItem slot set to nil in your finder frame.

[p. 13-10]
labelsChanged          When this parameter is true, it signals that a new label
                       is being assigned.
newLabel               The new value for the label slot when the
                       labelsChanged parameter has the value true. This value
                       is undefined when the value of the labelsChanged
                       parameter is not true.
storeChanged           When true, a new store is being assigned.
newStore               The new store when the storeChanged parameter has the
                       value true. This value is undefined when the value of
                       the storeChanged parameter is not true.
You can override this method to perform additional application-specific
tasks; however, it is suggested that your version of this method call the
inherited method to actually file or move items. Note that the FileAndMove
message may be sent when no items are selected; thus, your override method
must check whether any items are selected before doing any work.

ForEachSelected
compatibleFinder:ForEachSelected(callbackFunction)
Calls the callback function with each of the currently selected items as a
parameter. Note that for a compatible finder, you must override this method
since the callback function expects a soup entry as a parameter.
callbackFunction       A function object you supply. This function must accept
                       one argument that is a soup entry.

GetTarget
compatibleFinder:GetTarget()
Returns a cursor for use by routing. You may override this method.

[p. 13-11]
IsSelected
compatibleFinder:IsSelected(item)
Returns true if the specified item is selected in the Find overview.
item                   The found item to test.

ReSync
compatibleFinder:ReSync()
Resets the finder to its initial state. Call this method when disposing of the
Find overview or when the user changes items in the Find overview, to
update and redisplay the overview. For example, you need to call this
method when moving or deleting an item from the overview.

SelectItem
compatibleFinder:SelectItem(item)
Marks the specified item as selected in the Find overview.
Your soup finder can replace this method with a slot containing the value
nil to suppress the display of checkboxes in the Find overview. If you store
your data in something other than a single soup, you must either disable the
checkbox or override the Routing methods in your finder.
item                   The found item to mark as selected.

ShowFakeEntry
compatibleFinder:ShowFakeEntry(index)
You should override this method to show the found item referenced by the
integer value index. This method should open your application and send it a
ShowFoundItem message.
index                  An integer index that references an item returned as a
                       result of a Find operation.

[p. 13-12]
System Functions and Methods
        The following functions and methods are supplied by the system.

        RegFindApps
        RegFindApps(appSymbol)
        Registers an application for Global finds; that is, after the RegFindApps
        function executes, the Find service sends messages to the
        GetRoot().(appSymbol) view.
        appSymbol              The application symbol for the application that you
                               want to register for global finds.

        Note
        To ensure your application’s compatibility with future
        versions of Newton System Software, use this function to
        register for global and selected finds. Applications running
        on older Newton devices can use the kRegFindAppsFunc
        function provided by NTK for this purpose. ◆

        UnRegFindApps
        UnRegFindApps(appSymbol)
        Unregisters an application for global finds; that is, after the UnRegFindApps
        function executes, the system no longer sends Find messages to the view
        GetRoot().(appSymbol) when the user taps the All button in the Find slip.
        appSymbol              The application symbol for the application that you
                               want to unregister for global finds.

[p. 13-13]
Note
To ensure compatibility with future versions of Newton
System Software, use this function to unregister for Global
and Selected finds. Applications running on older Newton
devices can use the kUnregFindAppsFunc function
provided by NTK for this purpose. ◆

SetMessage
statusView:SetMessage(message);
Displays the message string in the Find Progress slip. The message string
should be similar to those displayed by the built-in applications, that is
"Searching in applicationName...".
statusView             The Find Progress slip. A reference to this view is
                       passed to your search method in the statusView
                       parameter.
message                The message string to display.

StandardFind
view:StandardFind(what,soupName,results,statusView,indexPath)
Uses a finder frame based on the ROM_SoupFinder proto to search for
strings beginning with the specified text. This method reports status to the
user and appends the finder frame resulting from the search to the
system-supplied results frame.
what                   The user-specified string for which this method is to
                       search your application’s data.
soupName               A string that is the name of your application’s data
                       soup. StandardFind uses this name to call
                       GetUnionSoup for you.
results                The system-generated results array, passed to the
                       StandardFind method by the system. The
                       StandardFind method appends the finder frame
                       resulting from your search to this array. The content of

[p. 13-14]
your finder frame depends on the kind of finder proto
                               used. If a global find is in progress, the results array
                               may contain slots created by other applications’ search
                               methods.
        statusView             The frame to which the SetMessage message should
                               be sent to.
        indexPath              The index path used in the query that this method
                               makes against your application’s soup data. Pass nil
                               for this value if you don’t want to sort the entries in the
                               cursor on this value. For more information, see “Data
                               Storage and Retrieval” (page 11-1) in Newton
                               Programmer’s Guide.
        You must call the GetUnionSoupAlways function, saving the result, before
        calling StandardFind. The following example illustrates the use of this
        method in an application’s Find method:

        MyApplicationBase.Find :=
        func(what, results, scope, statusView)
        begin
           local temp := GetUnionSoupAlways (kMySoupName);
           :StandardFind(what, kMySoupName, results,
                         statusView, nil);
        end;

Application-Defined Methods
        The following methods should be included in your application’s base view.
        you must supply at least a ShowFoundItem and either Find or DateFind.
        If you are using the ROM_SoupFinder you must also supply a
        FindSoupExerpt method. If you wish to support targeted finds, you must
        also supply an AppFindTargets and the targeted version of your search
        method (FindTargeted or DateFindTargeted). Supply a CustomFind

[p. 13-15]
method if you wish to override the system-supplied find slip when your
application is frontmost.

AppFindTargets
myAppBase.AppFindTargets()
Returns an array of frames of the form:
{name: "userVisibleText", target: thisDataForYourUse},
Each frame in this array represents an item that is displayed in the view
which allows the user to pick applications for a Selected find. The string in
the name slot is shown as thought it were an application, allowing your
application to search different data sets independently. The object in the
target slot is entirely for your use. This object will be passed to your
FindTargeted (or DateFindTargeted) method as a parameter.

DateFind
myAppBase.DateFind(findTime, compareHow, results, scope, statusView)
Appends a frame containing entries that meet the specified date comparison
criteria to the system supplied results array, which is passed in as the results
argument. If you wish to support text finds you must also supply a Find
method.
The return value of this method is ignored.
findTime               Specifies the date selected by the user. The date is
                       represented as an integer that is the number of minutes
                       passed since midnight, January 1, 1904.
compareHow             Specifies whether the user chose to find items before,
                       on, or after the date specified by the value of the
                       findTime parameter. The value of the compareHow
                       parameter is always one of the symbols 'dateBefore,
                       'dateOn, or 'dateAfter.
results                An array of frames passed to your DateFind method
                       by the system; your DateFind method appends a
                       finder frame to this array. The content of your finder

[p. 13-16]
frame depends on the kind of finder proto used to
                       create the frame returned by your search method. If you
                       used the ROM_SoupFinder proto, the frame contains a
                       cursor. If you used the ROM_CompatibleFinder
                       proto, the frame contains an array of found items. If a
                       global find is in progress, the results array may contain
                       slots created by other applications’ search methods.
scope                  Either 'localFind or 'globalFind. The value of this
                       parameter indicates whether the search is local or
                       global, allowing you to handle these two cases
                       differently, if you prefer.
statusView             A frame to which you send the message SetMessage.
                       The SetMessage method accepts as its sole argument a
                       string to display to the user while the search is in
                       progress.

DateFindTargeted
myAppBase.DateFindTargeted(findTime, compareHow, results, scope,
statusView, target)
Finds data in a particular data set, and appends a frame containing entries
that meet the specified date comparison criteria to the system supplied
results array, which is passed in as the results argument. The particular data
set to search is specified by the target parameter, which is the object your
AppFindTargets returned in the target slot. If you supply this method
you must define a DateFind method.
The return value of this method is ignored.
findTime               Specifies the date selected by the user. The date is
                       represented as an integer that is the number of minutes
                       passed since midnight, January 1, 1904.
compareHow             Specifies whether the user chose to find items before,
                       on, or after the date specified by the value of the
                       findTime parameter. The value of the compareHow

[p. 13-17]
parameter is always one of the symbols 'dateBefore,
                       'dateOn, or 'dateAfter.
results                An array of frames passed to your Find method by the
                       system; your Find method appends a finder frame to
                       this array. The content of your finder frame depends on
                       the kind of finder proto used to create the frame
                       returned by your search method. If you used the
                       ROM_SoupFinder proto, the frame contains a cursor. If
                       you used the ROM_CompatibleFinder proto, the
                       frame contains an array of found items. If a global find
                       is in progress, the results array may contain slots created
                       by other applications’ search methods.
scope                  Always the symbol 'globalFind.
statusView             A frame to which you send the message SetMessage.
                       The SetMessage method accepts as its sole argument a
                       string to display to the user while the search is in
                       progress.
target                 The object your AppFindTargets returned in the
                       target slot.

Find
myAppBase.Find(what,results,scope,statusView)
Appends a frame containing instances of the specified string beginning to
the array passed in the results argument.
The system supplies the global function, StandardFind, that you can use to
implement your application’s Find method for soup-based text data. If you
want to support date finds, you must implement your application’s
DateFind method yourself.

[p. 13-18]
The return value of this method is ignored.
what                   Contains the user-specified string for which to search
                       your application’s data.
results                An array of frames passed to your Find method by the
                       system; your Find method appends a finder frame to
                       this array. The content of your finder frame depends on
                       the kind of finder proto used to create the frame
                       returned by your search method. If you used the
                       ROM_SoupFinder proto, the frame contains a cursor. If
                       you used the ROM_CompatibleFinder proto, the
                       frame contains an array of found items. If a global find
                       is in progress, the results array may contain slots created
                       by other applications’ search methods.
scope                  Either 'localFind or 'globalFind. The value of this
                       parameter indicates whether the search is local or
                       global, allowing you to handle these two cases
                       differently, if you prefer.
statusView             A frame to which you send the message SetMessage.
                       The SetMessage method accepts as its sole argument a
                       string to display to the user while the search is in
                       progress.

FindTargeted
myAppBase.FindTargeted(what, results, scope, statusView, target)
Finds text data in a particular data set, and appends a frame containing
entries that meet the specified date comparison criteria to the system
supplied results array, which is passed in as the results argument. The
particular data set to search is specified by the target parameter, which is the
object your AppFindTargets returned in the target slot. If you supply
this method you must define a Find method.

[p. 13-19]
The return value of this method is ignored.
what                   Contains the user-specified string for which this method
                       is to search your application’s data.
results                An array of frames passed to your Find method by the
                       system; your Find method appends a finder frame to
                       this array. The content of your finder frame depends on
                       the kind of finder proto used to create the frame
                       returned by your search method. If you used the
                       ROM_SoupFinder proto, the frame contains a cursor. If
                       you used the ROM_CompatibleFinder proto, the
                       frame contains an array of found items. If a global find
                       is in progress, the results array may contain slots created
                       by other applications’ search methods.
scope                  Always the symbol 'globalFind.
statusView             A frame to which you send the message SetMessage.
                       The SetMessage method accepts as its sole argument a
                       string to display to the user while the search is in
                       progress.
target                 The object your AppFindTargets returned in the
                       target slot.

FindSoupExcerpt
ownerView.FindSoupExcerpt(entry,finderFrame) // for
ROM_SoupFinder
Extracts the name of a specified item from the result frame and returns it as a
string. The system displays this string to identify the item in the Find
overview. If no items are found, the FindSoupExcerpt message is not sent.
ownerView              The view specified by the owner slot in the result frame
                       returned by the search method, usually your
                       application’s base view. For more information, see the

[p. 13-20]
section “Returning Search Results” (page 16-21) in
                       Newton Programmer’s Guide.
entry                  Soup entry whose title is needed.
finderFrame            The finder frame your application added to the system’s
                       results array.

ShowFoundItem
ownerView.ShowFoundItem(foundItem,finderFrame)
Locates the specified item in your application’s data and displays it,
performing any scrolling or highlighting that is appropriate. A typical
ShowFoundItem method may need to do the following:
■   open a view appropriate for displaying the target
■   set the cursor or the target slot to reference the target
■   scroll the contents of the display view to make the target visible
■   highlight the target in the display view
ownerView              The view specified by the owner slot in the result frame
                       returned by the search method, usually your
                       application’s base view. For more information, see the
                       section “Returning Search Results” (page 16-21) in
                       Newton Programmer’s Guide.
foundItem              Found item to display. This is a soup entry if using
                       ROM_SoupFinder, and an element of the items array
                       if using ROM_CompatibleFinder.
finderFrame            Finder frame your application added to the system’s
                       results array.

CustomFind
myAppBase.CustomFind()
Application-defined method that opens your own customized Find slip and
does anything else required to implement a customized search and display
its results.
