# Newton Programmer's Guide 2.0, Chapter 16: Find

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 16-1]
This chapter describes how your application can support finding text, dates, or your
own data types in its data. If you want users to be able to use the system’s Find
service to locate data in your application, you should be familiar with the material
discussed in this chapter.
Before reading this chapter, you should understand the concept of the target of an
action, explained in Chapter 15, “Filing.” Familiarity with using views to image
data, covered in Chapter 3, “Views,” is also helpful. If your application stores data
as soup entries, you should understand the contents of Chapter 11, “Data Storage
and Retrieval.”
This chapter is divided into two main parts:
■ “About the Find Service” describes the core user interface to the Find service,
along with variations and optional features. A compatibility section covers
differences between the current version of the Find service and previous ones.
■ “Using the Find Service” provides a technical overview of Find operations, with
code examples to show how to implement support for this service in your
application.
In addition, the “Find Reference” (page 13-1) in Newton Programmer’s Reference
provides complete descriptions of all Find service data structures, functions,
and methods.
About the Find Service 16
The Find service searches for occurrences of data items the user specifies on a Find
slip. The Find slip may be supplied by the system or by the developer. Figure 16-1
illustrates the system-supplied Find slip.

[p. 16-2]
Figure 16-1 The system-supplied Find slip
The system-supplied Find slip contains an input line that specifies a search string,
several buttons indicate the scope of the search, and a Look For picker (pop-up
menu) that specifies the kind of search to perform. By choosing from the Look For
picker (pop-up menu) you may specify whether the search string is a text item or a
date, as shown in Figure 16-2.
Figure 16-2 Specifying text or date searches in the Find slip
Text searches are case insensitive and find only string beginnings. That is, a search
for the string “smith” may return the items “Smith” and “smithers,” but not
“blacksmith.” Date searches find items dated before, after, or on the date specified
by the search string.
From the application developer’s perspective, text finds and date finds are nearly
identical. The only significant difference between them is the test an item must
pass to be included in the result of the search.
The system-supplied Find slip always contains an Everywhere button and Selected
button. If the current application supports the Find service, a button with the
application’s name appears in this slip as well.

[p. 16-3]
Searching for data in the current application only is called a Local find operation.
Figure 16-3 depicts a Local find in the Notepad application.
Figure 16-3 A local Find operation
The Everywhere and Selected buttons specify that the system perform searches in
applications other than the currently active one. Applications must register with the
Find service to participate in such searches.
Tapping the Everywhere button tells the system to conduct searches in all currently
available applications registered with the Find service. This kind of search is called
a Global find. Applications need not be open to participate in a Global find.
A Global find is similar to a series of Local find operations initiated by the system.
When the user requests a Global find, the system executes a Local find in each
application registered with the Find service.
Tapping the Selected button causes a checklist to appear at the top of the Find slip.
The list includes all currently available applications registered with the Find
service. Tapping items in the list places a check mark next to applications in which
the system should conduct a Local find. This kind of search is called a Selected
find. The slip in Figure 16-4 depicts a search for the string "Daphne" in the Notes
and Dates applications.
Figure 16-4 Searching selected applications

[p. 16-4]
In addition, an application can support searches of multiple data sets. For example,
a personal finance program might allow you to search the check ledger, the account
list, and the credit charges list as separate searches, even though all the data resides
in a single application. For more information on how to implement this in your
application see “Adding Application Data Sets to Selected Finds” beginning on
page 16-19.
In addition, you can replace the Find slip in the currently active application.
Typically, you would do this to provide a customized user interface for specialized
searches. For more information, see “Replacing the Built-in Find Slip” beginning
on page 16-24.
After setting the parameters of the search with the Find slip, the user initiates the
search by tapping the Find button. Alternatively, the user can cancel the search by
tapping the close box to dismiss the Find slip.
While the search executes, the system provides user feedback through a Progress
slip. This slip provides a Stop button that allows the user to cancel a search in
progress. Figure 16-5 shows a typical Progress slip.
Figure 16-5 Progress slip
When the search is completed, the Find service displays an overview list of items
that match the search criteria. Figure 16-6 shows the Find overview as it might
appear after searching all applications for the string "Daphne".

[p. 16-5]
Figure 16-6 The Find overview
The user can tap items in the Find overview to display them. As items are displayed,
a status message at the top of the Find slip indicates which item is displayed and
whether there are more results to display. Figure 16-7 depicts this status message.
Figure 16-7 Find status message
When more than one item is found, the status message indicates that there are more
items to display.
Between uses, the Find service stores the setting of the Look For picker. The next
time this service is used, it reopens in the most recently set find mode. Note that in
order to conserve memory, the list of found items is not saved between finds.

[p. 16-6]
Compatibility Information 16
The current version of the Find service opens in the text or date find mode last
used. The Find slip in versions of Newton System Software prior to 2.0 always
opened in text find mode, regardless of the mode last used.
Find now performs “date equal” finds, and returns control to the user more quickly
than previous versions did. The Find slip no longer displays the total number of
items in the search result; that is, instead of displaying user feedback such as “This
is item 24. There are 36 items” the Find slip displays “This is item 24. There are
(no) more items.”
The Find service now offers routines that allow you to include multiple data sets
from a single application in Selected find operations. Three new methods
support this functionality: AppFindTargets, FindTargeted, and
DateFindTargeted. You use the AppFindTargets method to add identifying
strings for the data sets to the Selected picker. The two new Find methods with
which you implement targeted finds are FindTargeted and
DateFindTargeted. They are identical to their nontargeted counterparts, except
the last parameter, indexPath, is a path to a data set within an application.
Do not modify any system data structures directly to register or unregister an
application with the Find service. Instead, use the RegFindApps and
UnRegFindApps functions provided for this purpose. Applications running
on older Newton devices can use the kRegFindAppsFunc and
kUnregFindAppsFunc functions provided by NTK for this purpose.
The ShowFoundItem method now has two parameters, a data item and a finder
frame. However, the old ShowFoundItem method, with one parameter (item) is
still supported.
The SetStatus method is obsolete; use the SetMessage method instead. In
addition, the FileAs and MoveTo methods are also obsolete; you should use
FileAndMove instead.
Using the Find Service 16
This section includes a technical overview of Find operations and describes how to
implement Find support in your application.
Technical Overview 16
When the user taps the Find button, the system invokes your application’s search
method. This can be a date find method (DateFind) or a text find method (Find).

[p. 16-7]
The only significant difference between a date find and a text find is that a different
search method locates the items that are returned. To support text searches, you
must supply a Find method. To support searching by date, you must supply a
DateFind method.
You can support any of these search methods independently of one another; for
example, you can implement the Find method without implementing the
DateFind method.
You may also customize searches by adding a subset of data items from one
application to the Selected picker menu in the Find slip. Items added here may be,
for instance, a checkbook and ledger from a personal finance program.
A finder is a frame that enumerates items resulting from a Find operation. The
general characteristics of your finder are defined by the proto it’s based on. The
system supplies two protos on which to base your finder: the ROM_SoupFinder
or the ROM_CompatibleFinder.
The ROM_SoupFinder proto supports searching soup data. The
ROM_CompatibleFinder proto provides a framework, which you should
override, that supports searching data that is not soup based. When a finder based
on the ROM_SoupFinder proto completes a search, it returns with a cursor which
is used to retrieve the found items from the application soup. When a finder based
on the ROM_CompatibleFinder proto completes a search, it returns with the
actual found items in an array (the items array).
If you store data in soups, there are standard find methods defined for the
ROM_SoupFinder proto that you can use. When you devise a different scheme,
you must use the ROM_CompatibleFinder proto and define versions of the
finder methods that are tailored to your type of data storage.
After a search method scans your application’s data and returns a finder frame, you
must append it to the system-supplied results array. Global and Selected finds
usually append more than one frame to this array, as multiple applications
complete their searches.
While a search continues, the system automatically provides user feedback on its
progress. When the search method completes, the system displays an overview list
of the items that were found.
For Global or Selected finds, each application (or data set, for a targeted data set
find) in which items were found is identified by a heading, with the found items
listed under it. The application name that appears in this heading is supplied by the
title slot each application provides in its base view.
The system sends a FindSoupExcerpt message to your application, which must
have a FindSoupExcerpt method to respond to it. This method must extract and
return a string for the Find overview to display. If no items are found, the
FindSoupExcerpt message is not sent. If you are using the

[p. 16-8]
ROM_CompatibleFinder proto, the string to display for each found item is
contained in the title slot of each of the items in the items array in your finder.
When the user taps scroll buttons to scroll through this list of found items, the
system keeps track of the user’s place in the array of found items. Figure 16-8
depicts the strings from both the title slot and the FindSoupExcerpt method
as they are used in a typical Find overview.
Figure 16-8 Strings used in a Find overview
When the user taps an item in the overview, the system sends a ShowFoundItem
message to the view specified by the owner slot in your finder frame (which you
appended to the system’s results array). In the template of the specified owner
view, you define a ShowFoundItem method that must locate the found item in
your application’s data and perform any actions necessary to display it, including
scrolling or highlighting the item as appropriate. Although the interface to the
ShowFoundItem method varies according to the finder proto your finder is based
on, you can often use the same method to display the results of both text and date
searches. If you are using a finder based on ROM_CompatibleFinder, you must
override its ShowFakeEntry method to call your ShowFoundItem method.
text from title slot
text returned by FindSoupExcerpt

[p. 16-9]
Figure 16-9 The ShowFoundItem method displays the view of an overview item
The Find overview provides Routing and Filing buttons. If you are using the
ROM_SoupFinder the system will file, move, and delete your entries in
the overview of found items. In such an occurrence, the soup-change notification
mechanism notifies your application. (The soup-change notification mechanism is
described in Chapter 11, “Data Storage and Retrieval.”)
If you are using the ROM_CompatibleFinder you may either not allow your
found item to be routed or override the relevant methods.
Note that if the system routes your soup-based data, your application is notified via
the soup-change notification mechanism. For a complete description of this
mechanism, see Chapter 11, “Data Storage and Retrieval.”
Global and Selected Finds 16
When the user taps the Find button, the system invokes find methods in the
appropriate applications. For a Local find, only the currently active application is
sent a message. For a Global find, all applications registered with the Find service
are sent messages. Selected finds send messages to a user-specified subset of all
applications registered for Global finds. In terms of the messages sent, Global finds
and Selected finds are similar to Local finds; however, there are some differences in
these operations that your application needs to address.

[p. 16-10]
The most important difference between Local finds and other kinds of find
operations is that when the system invokes your search method as part of a Global
or Selected find, your application may not be open. Therefore, you must test to see
that the application soup is available before searching it.
The system informs your search method of the scope of the search through the
scope parameter. You can choose to ignore it or you can modify your application’s
actions based on whether the value of this parameter is 'localFind or
'globalFind. The system passes the 'globalFind symbol when it invokes
your search method for a Global or Selected find. The 'localFind symbol is
passed for Local find operations.
Checklist for Adding Find Support 16
To add application support for the Find service, you need to do the following:
■ Create a title slot, in the view referenced by the owner slot of your finder
frame, that contains the user-visible name of the application.
■ Create the appName slot in your application’s base view that contains the uservisible name of the application.
■ Choose a finder proto on which to base your application’s frame. You should
use ROM_SoupFinder if your data is stored in a single soup, and
ROM_CompatibleFinder otherwise.
■ Supply at least one search method (Find, DateFind).
■ Append the resultant finder frame to the system-supplied results array at the
end of your search method(s).
■ Supply a FindSoupExcerpt method that extracts strings from soup entries for
display in the Find overview. This method is required only if you use the
ROM_SoupFinder proto. If you use the ROM_CompatibleFinder proto you
must add a title slot with a string defining each found item to the frame
representing the item.
■ Supply a ShowFoundItem method that displays an individual entry from the
found items.
■ When using a ROM_CompatibleFinder proto, write a ShowFakeEntry
method to call your ShowFoundItem method.
■ When using the ROM_CompatibleFinder, you should either not allow
your found items to be selected (and thus not routed), or override the relevant
routing methods.
Optionally, you may also do the following:
■ Register and unregister for participation in Global and Selected finds.

[p. 16-11]
■ Employ multiple data sets from one application in a Selected find by adding
the method AppFindTargets, and one or both of the search methods
FindTargeted and DateFindTargeted.
■ Replace the system-supplied Find slip with one of your own by supplying a
CustomFind method in your application’s base view. This method will be
called when the user taps Find and your application is frontmost.
The sections immediately following describe these tasks in detail.
Creating the title Slot 16
A string that is your application’s user-visible name must be available in a text slot
called title. You need to create this slot in the view referenced by the owner slot
of the finder frame returned by your search method. Commonly, the owner slot
references the application’s base view and the title slot resides in this view.
The Find service uses this string in the list of application names displayed for
Selected finds as well as in the overview of found items.
Creating the appName Slot 16
Your application’s base view must contain an appName text slot. This slot holds a
string that is your application’s user-visible name. The value of this slot is used to
name the Find slip button that represents your application when it is the current
application. It is also employed by other system services to obtain a user-visible
name for your application.
Using the Finder Protos 16
You use a finder proto as the basis from which to construct the finder frame
returned by your search method. The two system-supplied finder protos are
employed according to the data type you use for your application’s data storage.
You can create your own customizations at compile time by creating an item like
the following example:
kMySoupFinder:= {
_proto: ROM_SoupFinder,
Delete: func()
begin
print("About to delete " &
Length(selected) && "items");
inherited:Delete();
end
}

[p. 16-12]
The full complement of slots in the finder frame resulting from your searches
varies according to the finder proto it’s based on. A finder frame based on the
ROM_SoupFinder proto returns a finder containing a cursor with which to
retrieve found items from the application soup. A finder frame based on the
ROM_CompatibleFinder proto results in a frame containing an array of the
actual found items.
The ROM_CompatibleFinder proto is meant to serve as a guideline for creating
a finder that works on a data storage set that does not use soups. The methods
included must be overridden to fit the data type in which your application data
is stored.
Several methods and slots are included by both system protos; they include:
■ The selected array stores selected items from the Find overview in an
internal format. All you can do is pass the array to the Length function to
determine the number of selected items.
■ The Count method returns an integer with the total number of found items.
■ The Resync method resets the finder to the first found item.
■ The ShowFoundItem method displays the overview data item that resides in
the overview’s items array.
■ The ShowOrdinalItem method displays an item based on the ordinal number
or symbol ('first, 'prev, or 'next) passed to it.
Whenever possible, you should store your application’s data in soups and use the
ROM_SoupFinder proto to support the Find service, as shown in the following
code fragment:
if cursor:Entry() then begin
myFinder := {
_proto: ROM_SoupFinder,
owner: self,
title:"My Application",
findType:'text, //other possible values are
 //'dateBefore,'dateOn, and 'dateAfter
findWords: [searchedForTheseStrings],
cursor: myCursor,};
Table 16-1 provides quick reference descriptions of the ROM_SoupFinder
methods. Most should not be overridden, but those that may be are indicated.

[p. 16-13]
Note
The ROM_SoupFinder and ROM_CompatibleFinder
methods MakeFoundItem and AddFoundItem are internal
methods, which should not be called or overridden under any
circumstances. ◆
Table 16-1 Overview of ROM_SoupFinder methods
Method Description Override?
Reset Resets cursor to first found entry. In
general you should use ReSync to reset
a finder.
No
ZeroOneOrMore Returns 0 if no found entries, 1 for one
found entry, or other number for more.
No
ShowEntry Causes the finding application to display
entry, which is passed to it as an argument.
Does not close the Find overview.
No
SelectItem Marks the item, passed in as an argument,
as selected. If this method is set to nil a
checkbox does not appear in front of
the item.
No
IsSelected Returns true if the item, passed in as an
argument, is selected.
No
ForEachSelected Calls the callback function, passed in as an
argument, with each selected item. The
function has one argument: the entry from
the cursor.
No
FileAndMove File and/or move the selected items. Has
four arguments: labelsChanged, newLabel,
storeChanged, newStore. If labelsChanged
or storeChanged, is true newLabel and
newStore indicate the new label and store.
If overridden you must check for selected
items as in
if selected then // do work;
Yes, but
should call
inherited
method to
do work.
Delete Deletes all selected items from
writeable stores.
Yes, but
crumple
effect still
occurs.
GetTarget Returns cursor for routing. Yes

[p. 16-14]
If your application does not store data as soup entries, you can use the
ROM_CompatibleFinder proto as the framework from which to create your
finder frame. Although ROM_CompatibleFinder provides most of the services
that ROM_SoupFinder does, it does not respond to messages sent by the system
when the user files, deletes, or moves items in the Find overview. The following
methods have the same definitions in the ROM_CompatibleFinder as they have
in the ROM_SoupFinder. If you use ROM_CompatibleFinder proto, in most
cases, you must define the following methods to work on your data structures:
■ FileAndMove
■ Delete
■ IsSelected
■ SelectItem
■ ForEachSelected
■ GetTarget
The commonality of definition between these methods causes problems in some
cases. For instance, when used with the ROM_CompatibleFinder proto, the
ForEachSelected method must be overridden because it is expected to return
an array of soup entries.
The ROM_CompatibleFinder proto has the two following methods which are
not found in the ROM_SoupFinder proto:
■ ShowFakeEntry
■ ConvertToSoupEntry
When you use the ROM_CompatibleFinder proto, you should define a
ShowFakeEntry method that makes sure your application is open, and calls your
ShowFoundItem method.
The convenience method, ConvertToSoupEntry, returns a soup entry when
given a data item as a parameter.
Implementing Search Methods 16
Your application conducts searches in response to messages that it receives from
the system. You must supply a search method for each message that your application
supports. These methods are usually defined in your application’s base view;
they include:
■ Find
■ DateFind
■ FindTargeted
■ DateFindTargeted

[p. 16-15]
Although the implementation of a search method is for the most part application
specific, some general requirements apply to all search methods. This section
describes these requirements and advises you of potential problems your search
methods may need to handle.
Your search method must be able to search for data in internal RAM as well as in
RAM or ROM on a PCMCIA card. Using union soups, which allow you to treat
multiple soups as a single soup regardless of physical location, to store your data
makes it easier to solve this problem.
As a search method proceeds through the application data, it must test items
against criteria specified in the Find slip and collect the ones meeting the test
criteria. It also needs to call the SetMessage method to provide a status string
that the system displays to the user while the search is in progress. Each of the
code examples included later in this section shows how to do this.
When the search is completed, it must append its finder frame to the systemsupplied results array. This task is described in detail in “Returning Search
Results” (page 16-21).
If your application registers for participation in Global finds, your search methods
may be invoked when your application is not open. Thus, your search methods
must not rely on your application being open when they are invoked.
Using the StandardFind Method 16
You can use the system-supplied StandardFind method to search for text in
soup-based application data. This method makes the necessary calls to display the
status message, gather matching data items, and to append the finder frame that
contains the cursor with which to fetch found items to the system’s results
array. The parameters are described in detail in “StandardFind” (page 13-13) in
Newton Programmer’s Reference.
You must call the GetUnionSoupAlways function, saving the result, before
calling StandardFind. Note that your Find method must be defined in your
application’s base view. Its use is illustrated in the following code example:
MyApplicationBase.Find :=
func(what, results, scope, statusView)
begin
// The following assignment forces the existence of
// a union soup. Always all GetUnionSoupAlways
//(saving the result in a local variable) before
// calling StandardFind.
local temp := GetUnionSoupAlways (kMySoupName);
:StandardFind(what, kMySoupName, results,
 statusView, nil);
end;

[p. 16-16]
Using Your Own Text-Searching Method 16
The following code example illustrates the kinds of tasks you must perform when
the StandardFind method is not used. (However, it is strongly suggested that
you use the StandardFind method to implement your Find routine, if possible.)
This example searches for text in soup-based application data using the
ROM_SoupFinder proto:
// This routine MUST be named Find; it is called by
// the system when the user chooses Find.
MyApplicationBase.Find :=
func(what, results, scope, statusView)
begin
local myFinder;
// Report status to the user;
// note use of GetAppName and Unicode ellipsis.
if statusView then
statusView:SetMessage("Searching in " &
GetAppName(kAppSymbol)& $\u2026);
// Presume our soup def is registered,
// however, app may be closed so get our own soup.
local mySoup:= GetUnionSoupAlways("My Soup");
// Make sure a member soup exists so query won’t
// fail (GetMember creates the soup if necessary).
mySoup:GetMember(GetDefaultStore());
//Retrieve entries with strings beginning with "what".
local myCursor := mySoup: Query({text: what});
// Append finder to system-supplied results array
if cursor:Entry() then
begin
myFinder :=
{
_proto: ROM_SoupFinder,
owner: self,
title:"My Application",
findType: 'text,
findWords: :MyStringSplittingFn(what),
cursor: myCursor,
};
AddArraySlot(results, myFinder);
end;
end;

[p. 16-17]
Finding Text With a ROM_CompatibleFinder 16
The following example shows how to use the ROM_CompatibleFinder proto to
search for text in application data that is not soup based. The sample code
immediately following doesn’t contain code that actually searches application data,
because the implementation of such a search would be specific to the data type
used to store the application data.
MyAppplicationBase.Find:=
func(what, results, scope, statusView)
begin
local item, foundItems, massagedFoundItems, myFinder;
// Set the message in the Find slip.
if statusView then
 statusView:SetMessage("Searching in " &
GetAppName(kAppSymbol) & $\u2026);
// MyFindMethod does the actual searching, since
// this is too app-specific to do here. It returns
// an array of all the data items that match 'what.
foundItems := MyFindMethod(what);
// Now we create an array with frames of the form
// mandated for ROM_CompatibleFinder.
massagedFoundItems :=
foreach item in foundItems collect
{
// Use proto inheritance to protect data
_proto : item,
// This is seen by the user in the Overview
// (pretend our data is frames w/'name slots)
title : item.name,
// We may add any other slots here our
// methods may want later
};
// Construct the finder frame.
myFinder :=
{_proto: ROM_CompatibleFinder, // For non-soup data
owner: self,// View receiving ShowFoundItem message
title: "My App",
items: massagedFoundItems,
findType : 'text,
findWords: :MyStringSplittingFn(what),

[p. 16-18]
// We may also add slots here...
};
// Append myFinder frame to system’s results array
AddArraySlot(results, myFinder);
end;
Implementing the DateFind Method 16
Date-based searches have a lot in common with their text-based counterparts; in
fact the only significant difference between these two operations is the search
criteria. Rather than matching a text string, the DateFind method tests items
against a time value according to the value of the findType parameter. This
parameter indicates whether the search should include results for items dated on,
after, or before a specified date.
You can simplify the implementation of date-based searches by time-stamping your
application’s data when it is stored. If you store application data as frames that hold
the time they were created or modified in a particular slot, the DateFind method
simply tests the value of this slot to accept or reject the entry.
The sample code immediately following shows the implementation of a typical
DateFind method using the ROM_SoupFinder proto. This code assumes that
soup entries have a timeStamp slot:
MyApplicationBase.DateFind :=
func(findTime, findType, results, scope, statusView)
begin
local myCursor ;
local querySpecFrame;
local querySpec;
local ourFinder;
local mySoup;
constant kOneDay := 60*24;
// report status to the user
if statusView then
statusView:SetMessage("Searching in " &
GetAppName(kAppSymbol) & $\u2026);
// Get the soup
mySoup:= RegUnionSoup(kAppSymbol, kSoupDef);

[p. 16-19]
querySpecFrame :=
{
dateBefore : {
indexPath : 'timeStamp,
endKey: findTime,
},
dateAfter : {
indexPath : 'timeStamp,
beginKey: findTime,
},
dateOn : {
indexPath : 'timeStamp,
beginKey: kOneDay *
(findTime div kOneDay) ,
endKey: kOneDay + kOneDay *
(findTime div kOneDay) ,
}
};
local querySpec := querySpecFrame.(findType);
// Get the cursor.
myCursor := mySoup:Query(querySpec);
// Set up finder frame and add it to the results
// array.
if myCursor:Entry() then
begin
ourFinder := {
_proto: ROM_SoupFinder,
owner: self,
title: "My Application",
findType: findType,
findWords: [DateNTime(findTime)],
cursor: myCursor
};
AddArraySlot(results, ourFinder);
end;
end;
Adding Application Data Sets to Selected Finds 16
You can allow users to choose data sets in an application to search by adding the
AppFindTargets method and either or both of the FindTargeted or
DateFindTargeted methods. This functionality is useful when you want to

[p. 16-20]
limit a Find operation to certain data sets of an application. For example, a personal
finance program may have a check ledger, an account list, and a credit card charges
list. Another example is an online sales catalog program that could allow users to
separately search different catalogs. Even though a single application is receiving
the Find message, a Selected find operation from the Find slip allows the user to
designate any or all of the associated data sets for the Find operation.
To enable multiple data sets in a find operation, first add the method
AppFindTargets to your application’s base view. This method must return an
array of frames that specify the data sets for the application. These data set frames
consist of a name and target pair of slots for each data set, in the following form:
[{name: "userVisibleText", target: thisDataForYourUse}, {...}]
The name slot of the data set frame holds the string to be displayed in the picker
which displays when the Find slip’s Selected button is tapped. The target slot, of
the data set frame, can be set to anything; it is passed to your FindTargeted (or
DateFindTargeted) method. There may be any number of these data set frames
included.
An example AppFindTargets method may be defined as follows:
MyApplicationBase.AppFindTargets: func()
begin
[{name:"Check Book", target:'check},
{name:"Accounts", target: 'accounts},
{name "Credit Cards", target:'credit}];
end;
You must then add the search methods to your finder frame. These methods
leverage from the built-in Find and DateFind methods, adding the data set you
refer to in the target slot as an additional parameter. You define a
FindTargeted method as shown in the following example:
MyApplicationBase.FindTargeted:
func (what,sysResultArray,scope, statusView,target)
// N.B. Scope for Selected find is always 'globalFind
begin
local mySoup;
// Assume the target parameter is the name of the
// soup to search... (We provided this value in
// base.AppFindTargets.)
// Must include the following line... See “Using the
// StandardFind Method.”
local temp := GetUnionSoupAlways(target)
:StandardFind( what, target, sysResultArray,
statusView, 'text);
end;

[p. 16-21]
Note
Applications implementing these methods must also implement
the usual Find and DateFind methods since a find operation
may be dispatched as other than a Selected find. ◆
Returning Search Results 16
After constructing the finder frame, your search method needs to append it to the
system-supplied results array. Each element in this array is a finder frame. In
the case of a finder based on the ROM_SoupFinder, the array the frame has a
cursor for obtaining the items found in the search. In the case of a finder based on
the ROM_CompatibleFinder proto, your finder frame contains an array of the
found items themselves. You need to use the global function AddArraySlot to
append your finder frame to the results array.
The following example shows a line of code that would be placed at the end of
your application’s search method to store the results of the search. In this code
fragment, the results parameter is the system-supplied array passed to the Find
method, and the myFinder parameter is the finder frame resulting from the
search. The following call to AddArraySlot places the finder frame, myFinder,
at the end of the results array:
AddArraySlot(results, myFinder);
Note that the system’s results array is cleared when the Find slip closes.
Implementing Find Overview Support 16
The messages described in this section are sent to your application when the user
taps buttons in the Find overview. These include:
■ the FindSoupExcerpt message
■ the ShowFoundItem message
If your finder frame is based on ROM_CompatibleFinder, you do not need to
write a FindSoupExcerpt method, but you must also write a ShowFakeEntry
method to call your ShowFoundItem method.
The FindSoupExcerpt Method 16
If you use the ROM_SoupFinder proto to construct a finder frame, your
application must supply a FindSoupExcerpt method. This methods must extract
the name of a found item when it is given the soup entry and the finder frame, and
return it to the system as a string to display in the Find overview.

[p. 16-22]
Your FindSoupExcerpt method may also extract extra information if the finder
frame has been set up to hold additional data. For example, if the date associated
with each found item was saved, you could use this information to build more
descriptive titles for overview items.
The following example shows the implementation of a simple
FindSoupExcerpt method:
myApplication.FindSoupExcerpt:=
func(entry, myFinder)
begin
//We simply return the string in our entry’s name slot
entry.name;
end
For a complete description of the FindSoupExcerpt method, see
“FindSoupExcerpt” (page 13-19) in Newton Programmer’s Reference.
If you are using the ROM_CompatibleFinder proto, this finder must contain the
strings that a ROM_SoupFinder’s FindSoupExcerpt method would return. For
more information see the description of the items array in
“ROM_CompatibleFinder” (page 13-7) in Newton Programmer’s Reference.
The ShowFoundItem Method 16
This method locates the specified item in your application’s data and displays it,
performing any scrolling or highlighting that is appropriate. A typical
ShowFoundItem method may need to
■ open a view appropriate for displaying the target
■ set the cursor or the target slot to reference the target
■ scroll the contents of the display view to make the target visible
■ highlight the target in the display view
The implementation of a ShowFoundItem method depends on which finder proto
you use. This section describes an example ShowFoundItem method suitable for
use with the ROM_SoupFinder proto.
If you’ve based your finder frame on the ROM_SoupFinder proto, the
ShowFoundItem method is passed two arguments: the soup entry that
the user tapped in the Find overview, and the finder frame your application
added to the results array of finder frames.
The system expects your application’s ShowFoundItem method to look like the
following example:
ShowFoundItem: func(myEntry, myFinder) begin . . . end

[p. 16-23]
In the body of this method, you need to do whatever is necessary to display the
soup entry myEntry. Typically, you first send a Close message to the Overview
and then open the view that displays the entry. The following code fragment shows
the implementation of a typical ShowFoundItem method.
// For use with ROM_SoupFinder proto
myApplication.ShowFoundItem:=
func(entry, myFinder)
begin // close my overview if it’s open
 if currentView = myOverview then begin
 myOverView:Close();
 myDisplayView:Open();
// open view that displays the entry
 end;
 // scroll, highlight, etc. as necessary
// to display the entry
myDisplayView:DisplayEntry(entry, cursor);
end
Your application is always open when the ShowFoundItem message is sent to it.
For example, this message is sent when the user scrolls between found items from
within the Find slip. The system also invokes this method when the user taps an
item in the Find overview. In this case, the system opens your application, if
necessary, before sending the ShowFoundItem message to it.
Note that if no items are found this message is never sent.
Using ShowFoundItem with ROM_CompatibleFinder 16
If you are using a finder based on ROM_CompatibleFinder, you still need to
implement a ShowFoundItem in your application’s base view. Your finder also
needs to override the ShowFakeEntry method. Your ShowFakeEntry method
needs to call your ShowFoundItem method, making sure that your application is
open first. Your ShowFoundItem method should accept an element of the finder’s
items array as its first parameter, instead of a soup entry. It should perform the
same actions as a ShowFoundItem method that expects a soup entry, as described
in “The ShowFoundItem Method” (page 16-22).
The following example demonstrates a typical ShowFakeEntry method:
myFinder :=
{
_proto : ROM_CompatibleFinder,
ShowFakeEntry : func (index)
begin
local myApp;
if myApp := GetRoot.(kAppSymbol) then

[p. 16-24]
begin
myApp:Open();
myApp:ShowFoundItem (items[index], self);
end;
end,
....
}
Replacing the Built-in Find Slip 16
Applications can replace the system-supplied Find slip with a customized version,
which is called when the application is frontmost. To implement a custom Find slip
that displays in your application, include a method named CustomFind in the
application’s base view. This CustomFind method must open the Find slip you
constructed and do anything else that’s appropriate, including displaying found items.
Reporting Progress to the User 16
It is strongly recommended that your status messages be consistent with those that
the built-in Newton applications display while a Find operation is in progress; for
example, you can use a message such as “Searching in appName.”
Your search method is passed a statusView parameter which is the view the system
is using to report progress. You can display a string in this view, by calling its
SetMessage method. Figure 16-10 depicts a typical status message from the Find
service.
Figure 16-10 Typical status message

[p. 16-25]
The following code fragment shows how to use the statusView parameter to
display a progress message to the user:
MyAppplicationBase.Find:=
func(what, results, scope, statusView)
begin
if statusView then
statusView:SetMessage("Searching in" &
GetAppName(kAppSymbol)&
$/u2026);
...
end;
There are several ways to obtain the application name string that replaces the
appName variable; they are listed here in order of recommended use:
■ You can retrieve this string from the appName slot in your application’s base view.
■ You can retrieve this string from the title slot in your finder frame.
■ You can retrieve this string by calling GetAppName(kAppSymbol);
Registering for Finds 16
Applications registered with the Find service participate in Global finds; they also
participate in selective finds when specified by the user.
You do not need to register with the Find service to support Local finds. Global
and Local find support use the same mechanism, which relies on the Find and
ShowFoundItem methods that your application supplies. A Global find is simply
a series of Local finds initiated by the system in applications that have registered
for participation in Global finds.
Use the RegFindApps function to register your application with the Find service
and its counterpart, the UnRegFindApps function, to reverse the effect. You
should call these functions from your application part’s InstallScript and
RemoveScript functions.

[p. 16-26]
Summary 16
Finder Protos 16
mySoupFinder:= { // Use to find soup entries.
_proto: ROM_SoupFinder,
owner:self, // View that gets ShowFoundItem message
// usually your app's base view
title: "My Application",// Displayed in Find overview
// usually inherited from owner
cursor:myCursor,// Returned by search method's query
findType:'text// Must use this value for text search
findWords:[search strings] // Array of words to match
selected: [], // Internal array of selected items
Count: func(),//Returns # found items; don’t override
Delete: func(), // Deletes all selected items
FileAndMove: func
(labelsChanged,newLabel,storeChanged,newStore),
// Files and/or moves selected items
ForEachSelected: func(callbackFunction), // Calls callback
// func for each selected found item; dont override
GetTarget: func(), //Returns target frame; for routing
IsSelected: func(item), // Returns true if item
// selected; don’t override.
Reset: func(), // Resets cursor; don’t override.
ReSync: func(), // Resets soupFinder; do not override.
SelectItem: func(item), // Marks item as selected
ShowFoundItem:func(item, finder),
ShowEntry: func(entry), // Displays entry;
// don’t override
ShowOrdinalItem: func(ordinal), //Shows found item
// specified by integer
ZeroOneOrMore: func(), // Returns number of items;
// don’t override
}

[p. 16-27]
myCompatibleFinder:= {// Use to find data stored in
// non-soup data structures.
//Override most to fit your data.
_proto: ROM_CompatibleFinder,
owner:self, // Required. View that gets ShowFoundItem
// message;usually your app's base view.
title: "My Application",// Displayed in Find overview;
// usually inherited from owner.
findType:'text// Can also be 'dateBefore,
 //'dateOn, or 'dateAfter.
findWords:[textOrDate]// Text or date to find.
items:[// Array of the items found by your search.
{_proto: myFoundItem, //Optional; but better
//to reference data as it
 //gets altered destructively.
title: "My Application",//String displayed in
//Find overview.
},
{ /* and other such frames... */ },
]
selected: [], // Internal array of selected items.
ConvertToSoupEntry: func(item),//Return a soup entry
//corresponding to data item.
Count: func(),//Returns number of found items;
// don’t override.
Delete: func(), // Deletes all selected items.
FileAndMove: func(labelsChanged,newLabel,
storeChanged,newStore),
// Files and/or moves selected items
ForEachSelected: (callbackFunction), // Calls callback
// function for each selected
// found item; don’t override.
GetTarget: func(), //Returns target frame; for routing
IsSelected: func(item), // Returns true if item is
// selected; don’t override.
ReSync: func(), // Resets finder to its initial
// state; do not override.
SelectItem: func(item), // Marks item as selected
ShowFakeEntry: func(index), // Displays the index(th)
// number found item. Replaces
// ShowFoundItem in compatabile finder.
}

[p. 16-28]
Functions and Methods 16
RegFindApps(appSymbol) //registers app. for global &
//selected finds
UnRegFindApps(appSymbol) //unregs. app for non-local finds
statusView:SetMessage(msg)//sets string in progress view
view:StandardFind (what,soupName,results,statusView,indexPath)
//searches soups
Application-Defined Methods 16
appBase:Find (what,results,scope,statusView) //text find
appBase:FindTargeted (what,results,scope,statusView, target)
// targeted text find
appBase:DateFind (findTime,compareHow,results,scope,statusView)
// date find
appBase:DateFindTargeted (what,results,scope,statusView, target)
// targeted date find
appBase:AppFindTargets ()//sets targets for targeted finds
targetView:FindSoupExcerpt(entry,resultFrame)// returns string
// to display in find overview
targetView:ShowFoundItem (foundItem, myFinder) //show found
 //item
appBase:CustomFind() //Does all find work

About Additional System Services 17-1
