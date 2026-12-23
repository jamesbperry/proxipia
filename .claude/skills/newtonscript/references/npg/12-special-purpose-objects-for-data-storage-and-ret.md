# Newton Programmer's Guide 2.0, Chapter 12: Special-Purpose Objects for Data Storage and Retrieval

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 12-1]
This chapter describes the use of special-purpose objects to augment or replace
the behavior of the system-supplied store, soup, cursor, and entry objects. This
chapter describes
■ the use of entry alias objects to save references to soup entries
■ the use of virtual binary objects to store large amounts of binary data
■ the use of store parts to build read-only soup data into packages
■ the use of mock entry objects to implement your own suite of objects that
provide access to nonsoup data in the same manner as the system-provided
store, soup, cursor, and entry objects.
Before reading this chapter, you should understand the contents of Chapter 11,
“Data Storage and Retrieval,” which provides an overview of the Newton data
storage system and describes how to use stores, soups, queries, cursors, and entries
to meet most applications’ data storage needs.
About Special-Purpose Storage Objects 12
The special-purpose data storage objects described here can be used to augment or
replace the behavior of stores, soups, cursors, and entries.
Entry Aliases 12
An entry alias is an object that provides a standard way to save a reference to a
soup entry. Unless it uses an entry alias to do so, a soup entry cannot save a
reference to an entry in another soup—the referenced entry is copied into the host
entry when the host entry is written back to its soup. However, entry aliases may be
saved in soup entries without causing this problem.
Entry aliases are also useful for providing convenient access to entries from
multiple soups. For example, the built-in Find service uses entry aliases to present
entries from multiple soups in a single overview view.

[p. 12-2]
Virtual Binary Objects 12
The size of any NewtonScript object is limited by the amount of memory available
in the NewtonScript heap. As a result, you cannot create binary objects larger than
the amount of available NewtonScript heap space. For similar reasons, the amount
of data that can be stored in a single soup entry is limited as well. (See “Saving
Frames as Soup Entries” beginning on page 11-58 for details.) You can use virtual
binary objects to work around these restrictions.
A virtual binary object or VBO is a special kind of object that is useful for
holding binary data larger than the available space in the NewtonScript heap. VBOs
can be used to store large amounts of raw binary data, such as large bitmaps, the
samples of large digitized sounds, fax data, packages, or application-specific binary
data. A package is actually a special kind of virtual binary object; however, a package
is read-only and is created in a slightly different manner than a normal VBO.
In the following ways, VBOs are like normal NewtonScript binary objects:
■ The VBO is not persistent until it is written to a soup. As with any soup entry data,
if a VBO in a soup entry is modified, the changes are not persistent until the
cached entry frame is written back to the soup. If a soup entry containing a VBO
is moved to another store, the binary data associated with the VBO is moved to
that store as well. For a discussion of the soup entry cache, see “Entries” on
page 11-17.
■ The space used by the VBO is made available for garbage collection when there
are no more references to the VBO.
■ Binary data—including VBO data—is not shared between soup entries, even
when their respective soups reside on the same store. As a result, you may need
to consider space issues when moving or duplicating entries that hold VBO data.
VBOs are different from normal NewtonScript binary objects in the following ways:
■ VBO data does not reside in the NewtonScript heap—it resides in store memory.
■ Store memory for VBO data is not allocated until it is needed to write data. “Using
Virtual Binary Objects” on page 12-8 discusses this important point in detail.
■ You cannot use a value stored in a virtual binary object as a soup index key.
■ VBOs can be created in compressed or uncompressed form. If the VBO is
compressed, the system compresses and decompresses its associated binary data
on demand. The fact that a VBO is compressed is normally transparent to your
code; however, the time required to compress and uncompress VBO data may
affect performance.
■ When passed a reference to a VBO residing on a store that is unavailable,
methods that write VBO data throw exceptions rather than displaying the
“Newton still needs the card” alert.

[p. 12-3]
Normal binary objects encapsulate their data and reside entirely in the NewtonScript
heap; thus, creating one of these objects or reading any of its data requires an
amount of heap space sufficient to hold all its data. Therefore, the size of a normal
binary object is limited by the amount of NewtonScript heap space available at the
time it is created. For example, a binary object encapsulating 5 KB of data requires
5 KB of NewtonScript heap space. If sufficient heap space is not available, the
binary object cannot be created.
In contrast, VBO data resides on a store specified when the VBO is created. The
system manages VBO data automatically, providing NewtonScript objects with
transparent access to it on demand. A VBO can hold more data than a normal
binary object because it is not limited by the amount of free space available in the
NewtonScript heap. Contrasting the previous example, a VBO holding 5 KB of
data requires a negligible amount of heap space, because its data resides in store
memory, rather than in the NewtonScript heap.
Note
The system does not allocate store memory for VBO data until it
is needed to write data to the store. Testing the amount of store
memory available when the VBO is created does not guarantee
the future availability of this memory. Thus, it is possible to fail
due to lack of store space when writing to a VBO, even though the
VBO was created successfully. The only practical solution to this
problem is to enclose in a try block any code that writes VBO
data. ◆
Parts 12
Recall that a package is the basic unit of downloadable Newton software: it
provides a means of loading code, resources, objects, and scripts into a Newton
device. A package consists of one or more constituent units called parts.
The format of a part is identified by a four-character identifier called its type or
its part code. Table 12-1 on page 12-4 lists the various kinds of parts and their
associated
type identifiers.
Some of the parts described in Table 12-1 may already be familiar to you. Form
parts are the Newton application packages you create with Newton Toolkit. Book
parts are the interactive digital books described in the Newton Book Maker User’s
Guide. Store parts (parts of type soup) are useful for the storage of read-only data
and are discussed later in this chapter. Dictionary parts (parts of type dict)
supplement the built-in word lists used by the recognition subsystem. Font parts
are used to add new typefaces to Newton devices; for more information about these
parts, contact Newton Developer Technical Support. Auto parts are described in
the Newton Toolkit User’s Guide.

[p. 12-4]
Except for soup parts, all the parts listed in Table 12-1 are called frame parts
because they include a part frame which holds the items comprising the frame part.
Such items may include icons, scripts, other parts, binary data and so on. A soup
part, on the other hand, does not have a part frame and is composed of soup data only.
When a frame part is loaded, the system disperses the contents of its part frame to
the appropriate subsystems. For example, in addition to the application itself,
which is a form part used by the Extras Drawer, the part frame in an application
package might include a custom icon used by the Extras Drawer, a custom dictionary
used by the recognition subsystem, a soup part that provides application data, and
an InstallScript function that performs application-specific setup tasks.
Store Parts 12
A store part is a part that encapsulates a read-only store. Because you can build
store parts into application packages, the store part is sometimes referred to as a
package store.
Soups can reside on package stores, just as they do on normal stores; however,
because package stores are read-only, soups residing on package stores must also
be read-only. Store parts can be used to provide soup-like access to read-only data
residing in an application package.
For more information about the characteristics of soups, see “Soups” on page 11-7
and “Using Soups” on page 11-32.
Mock Entries 12
A mock entry is a NewtonScript object that mimics the behavior of a soup entry.
The mock entry is a foundation object you can use to build up a suite of objects
that acts like the system-supplied store, soup, cursor, and entry objects. For
example, you could create a mock entry object that uses a serial communications
link to retrieve a record from a remote database; additional objects could implement
methods to provide cursor-like access to these mock entries, just as if they resided
Table 12-1 Parts and type identifiers
Part Type Description
Application form Application.
Book book Book created by Newton Book Maker or Newton Press.
Auto part auto Background application/extension.
Store part soup Read-only soup.
Dictionary dict Custom dictionary for Newton recognition subsystem.
Font font Additional font.

[p. 12-5]
in a local soup. Your mock entry could reside in a mock soup, which, in turn, could
reside on a mock store.
The mock entry counterparts to the system-supplied EntryXxx functions are
implemented as the methods of a NewtonScript frame known as the mock entry’s
handler. You supply this frame, which implements these methods as well as any it
requires for its own purposes. The handler may also hold information local to a
specific mock entry or information required to retrieve the mock entry’s data.
Like a normal soup entry, the mock entry caches its data in the NewtonScript heap
when the entry is accessed; thus, the data associated with a mock entry is called its
cached frame. As with normal soup entries, the cached frame appears to be the
mock entry itself when accessed by other NewtonScript objects. Your handler
provides an EntryAccess method that creates this frame in response to messages
from the system.
The cached frame must be self-contained, just as a normal soup entry is. Therefore,
the cached frame must not use _proto and _parent inheritance.
To create a mock entry, you call the NewMockEntry global function. Depending
on your needs, you can create the mock entry with or without its associated cached
frame. Either way, the mock entry object returned by this function manages other
objects’ access to its cached frame.
When the mock entry’s cached frame is present, the system forwards entry
accesses to it transparently. When the cached frame is not present, the system calls
the handler’s EntryAccess method to generate a cached frame before forwarding
the access. You must supply this method, which creates and installs the cached
frame in the mock entry.
The handler’s EntryAccess method is called only when a slot in the mock entry
is accessed. Simply referencing the mock entry does not cause the cached entry to
be created. For example, in the following code fragment, assigning m to x does not
create a cached entry—it just creates another reference to the mock entry. However,
accessing the mock entry’s foo slot from either of the variables m or x may cause
the EntryAccess method of myHandler to be invoked.
local myHandler := {
object: {foo: 'bar},
EntryAccess: func (mockEntry)
begin
// install cached obj & notify system
EntrySetCachedObject(mockEntry, object);
// return cached obj
object;
end,
// your additional slots and methods here
…}

[p. 12-6]
// create new mock entry w/ no cached frame
local m := NewMockEntry(myHandler, nil);
// referencing m doesn’t create cached frame
local x := m;
// either statement could invoke myHandler:EntryAccess()
local a := x.foo;
local b := m.foo;
To almost all of the system, the mock entry appears to be a normal soup entry;
for example:
■ m.foo evaluates to 'bar
■ ClassOf(m) is 'frame
■ m.baz := 42 adds a slot to the handler.object frame and this modified
frame is returned the next time the mock entry is accessed.
Only the IsMockEntry global function can determine that m is a mock entry,
rather than a soup entry. Note that the IsSoupEntry function returns true for
both mock entries and normal soup entries.
Mock Stores, Mock Soups, and Mock Cursors 12
The current implementation of the Newton object system provides only mock
entries; you must implement appropriate mock cursors, mock soups, and mock
stores as required.
The mock store is a frame you supply which responds appropriately to all the
messages that might normally be sent to a store object. For example, when the
mock store’s GetSoup method is invoked, it should return a mock soup.
The mock soup is a frame you supply which responds appropriately to all the
messages that might normally be sent to a soup object. For example, when the
mock soup’s Query method is called, the mock soup should return a mock cursor.
Mock soups cannot participate in union soups; however, you can implement your
own mock union soup objects that manage the interaction of your mock soups with
normal soups or union soups.
A mock cursor is a frame you supply that can respond appropriately to all the
messages that might normally be sent to a cursor object. For example, when the
mock cursor’s Entry method is invoked, it should return a mock entry.

[p. 12-7]
Using Special-Purpose Data Storage Objects 12
This section describes how to use entry aliases, virtual binary objects (VBOs),
store parts, and mock entries. This section presumes understanding of the
conceptual material presented in preceding sections.
Using Entry Aliases 12
This section describes how to create entry aliases, how to save them, and how to
resolve them.
Aliases can be created for any entry that resides in a soup or union soup. Aliases
cannot be created for mock entry objects.
You must not assume that an entry alias is valid. When the entry to which it refers
is deleted or is moved to another store, an entry alias becomes invalid. Renaming a
store renders invalid all aliases to entries residing on that store.
The MakeEntryAlias function returns an alias to a soup entry, as shown in the
following code fragment:
// return entries that contain "bob" and "Apple"
local myCurs:= namesSoup:Query({ entireWords: true,
words:["Bob", "Apple"]});
// keep an alias to bob around
local bobAlias := MakeEntryAlias(myCurs:Entry());
// but get rid of the cursor
myCurs := nil;
To save an entry alias, simply save it in a soup entry.
You can use the ResolveEntryAlias function to obtain the entry to which the
alias refers, as shown in the following code fragment:
// continued from previous example
local bobEntry := ResolveEntryAlias(bobAlias);
Note that the ResolveEntryAlias function returns nil if the original store,
soup, or entry to which the alias refers is unavailable.

[p. 12-8]
You can use the IsSameEntry function to compare entries and aliases to each
other; this function returns true for any two aliases or references to the same
entry. For example:
// return entries that contain "bob" and "Apple"
local myCurs:= namesSoup:Query({ entireWords: true,
words:["Bob", "Apple"]});
local aBob:= myCurs:Entry();
// keep an alias to bob around
local bobAlias := MakeEntryAlias(aBob);
// the following comparison returns true
IsSameEntry(aBob, bobAlias)
The IsEntryAlias function returns true if its argument is an entry alias, as
shown in the following example:
// return entries that contain "bob" and "Apple"
local myCurs:= namesSoup:Query({ entireWords: true,
words:["Bob", "Apple"]});
// keep an alias to bob around
local bobAlias := MakeEntryAlias(myCurs:Entry());
// the following test returns true
IsEntryAlias(bobAlias);
Using Virtual Binary Objects 12
This section describes how to use a virtual binary object to store binary data that is
too large to fit into the NewtonScript heap. Topics discussed include:
■ creating compressed or uncompressed VBOs
■ saving VBOs in soup entries
■ adding data to VBOs
■ undoing changes to VBO data
In addition to the subjects discussed here, see “VBO Functions and Methods”
(page 9-74) in Newton Programmer’s Reference for descriptions of VBO utility
functions.
Creating Virtual Binary Objects 12
When you create a VBO, you specify whether its associated binary data is to be
stored in compressed or uncompressed format. Whether you create compressed or
uncompressed VBO objects is a question of space versus speed: uncompressed
data provides faster access, but requires more store space than the equivalent
compressed data.

[p. 12-9]
The NewVBO and NewCompressedVBO store methods create virtual binary
objects. Both methods require that you specify the class of the binary object to be
created, as well as the store on which VBO data is to reside.
The following code fragment uses the store method NewVBO to create a new,
uncompressed, “blank” virtual binary object on the default store:
// create new uncompressed VBO of size 5 KB and class 'samples
local binData := GetDefaultStore():NewVBO('samples,5000);
Another way to create an uncompressed VBO is to pass nil as the
values of the companderName and companderData parameters to the
NewCompressedVBO method, as the following code fragment shows:
// create new uncompressed VBO of size 5 KB and class 'samples
local binData := GetDefaultStore():NewCompressedVBO('samples, 5000,
 nil, nil);
When you create a compressed VBO, you need to specify how the system is to
expand and compress data moved to and from the store associated with the VBO.
The system provides two compressor-expanders (also known as companders),
which compress and expand raw binary data on demand. The companderName
parameter to the NewCompressedVBO method indicates the compander to be used
for that particular VBO’s data.
The Lempel-Ziv compander is a suitable for most data types; its use is specified by
passing the string "TLZStoreCompander" as the value of the companderName
parameter to the NewCompressedVBO method. The pixel map compander is
specialized for use with pixel map data; its use is specified by passing the string
"TPixelMapCompander" as the value of the companderName parameter to the
NewCompressedVBO method.
▲ WARNING
The pixel map compander makes certain assumptions about the
data passed to it; do not use it for any kind of data other than pixel
maps. For more information, see the description of the
NewCompressedVBO method (page 9-75) in Newton
Programmer’s Reference. ▲
Because both of the companders provided by the current implementation of the
system initialize themselves automatically, you must always pass nil as the value
of the companderArgs parameter to the NewCompressedVBO method.
To create a new compressed VBO, specify a compander and a store in the arguments
to the NewCompressedVBO method, as shown in the following example:
// create new compressed VBO of size 5 KB and class 'pixMap
local binData := GetDefaultStore():NewCompressedVBO('pixMap,
5000,"TPixelMapCompander", nil);

[p. 12-10]
A VBO becomes permanent only when it is written to a soup entry, and its associated
binary data always resides on the same store as the entry. Thus, when creating a
VBO, it’s usually best to specify that it use the same store as the soup entry into
which you’ll save the VBO. If you try to put the same VBO in two different soup
entries, a duplicate VBO is created, even if both entries reside on the same store.
It is recommended that you enclose in a try block any code that writes VBO data.
Store memory for VBO data is not allocated when the VBO is created; rather, it is
allocated as needed to write VBO data. Thus, when writing an entry containing a
VBO back to its soup, it is possible to fail due to lack of store space for new or
changed VBO data, even though the VBO was created successfully.
Because the system manages store-backed VBO data transparently, calling a
function such as StuffByte on a VBO does not necessarily cause the system to
write new VBO data to the store. For similar reasons, VBOs may raise exceptions
at seemingly unusual times, as the system moves VBO data to and from store
memory as required to accommodate various objects’ needs.
Finally, you may need to consider store space requirements when copying soup
entries that hold VBOs. When moving or copying a soup entry containing a VBO,
another copy of the VBO data is made by the destination soup’s Add method
because VBO data is not shared between entries.
For a short code example that creates a VBO, saves data in it, and writes the VBO
to a soup, see the conclusion of the “Modifying VBO Data” section, immediately
following.
Modifying VBO Data 12
Recall that examining or modifying any slot in a soup entry causes the entire entry
to be read into the entry cache. When an entry containing a VBO is read into the
entry cache, the VBO data is not read into the entry cache, but made available to
the entry transparently.
Subsequently modifying the entry changes the cached data while leaving the
original soup entry untouched. The changes to the entry (and any VBOs residing in
it) are not saved until the entry is written back to the soup; for example, as the
result of an EntryChangedXmit call.
Note
Because store space for VBO data is not allocated until the data is
actually written, it’s recommended that you enclose VBO write
operations in exception handling code. ◆
To undo changes to binary data associated with a VBO that resides in a cached
soup entry, call the EntryUndoChanges function. This function disposes of the
cached soup entry and restores references to the original, untouched soup entry; it
also undoes changes to VBO data referenced by the entry.

[p. 12-11]
The following code fragment adds sound sample data to an empty VBO and
demonstrates the use of the EntryUndoChanges function to undo those changes:
// create a temporary soup
mySoup := RegUnionSoup('|foo:myApp:mySig|,
 {name: "foo:myApp:mySig", indexes: '[]}) ;
// get a soup entry that is a sound
anEntry := mySoup:AddToDefaultStoreXmit('{sndFrameType: nil,
samples:nil,
samplingRate:nil,
dataType:nil,
compressionType: nil,
userName: nil}, nil) ;
// make a VBO to use for the samples
myVBO := GetDefaultStore():NewCompressedVBO('samples,5000,nil, nil);
// grab some samples from ROM and fill in most of sound frame
romSound := Clone(ROM_FunBeep) ;
anEntry.sndFrameType := romSound.sndFrameType ;
anEntry.samplingRate := romSound.samplingRate ;
anEntry.dataType := romSound.dataType ;
anEntry.compressionType := romSound.compressionType ;
anEntry.samples := myVBO ;
// put the samples in the VBO
BinaryMunger(myVBO, 0, nil, romSound.samples, 0, nil) ;
// write the VBO to the soup
try
EntryChangeXmit(anEntry, nil);
onException |evt.ex.fr.store| do
:Notify(kNotifyAlert, "My App", "Sorry, can’t save changes.");
// listen to the sound to verify change
PlaySound(anEntry);
// change the sound
BinaryMunger(anEntry.samples,0, nil, ROM_PlinkBeep.samples, 0, nil);
PlaySound(anEntry) ;

[p. 12-12]
// decide to go back to the original
EntryUndoChanges(anEntry);
PlaySound(anEntry);
// clean up
foreach store in GetStores() do
begin
 mySoup := store:GetSoup("foo:myApp:mySig") ;
 if mySoup then
 mySoup:RemoveFromStoreXmit(nil);
end ;
UnregUnionSoup("foo:myApp:mySig", '|foo:myApp:mySig|);
VBOs and String Data 12
In most cases, you should avoid using the & and && string-concatenation operators
with VBO-based strings. These operators work by allocating a new string in the
NewtonScript heap and copying data from its arguments into the new object. You
can run out of heap space easily when attempting this operation with large strings.
Instead, use the StrMunger global function to concatenate two strings. The
following code fragment appends the str2 string to the str1 string, increasing
the size of str1 as necessary, regardless of whether str1 is VBO data or resident
in the NewtonScript heap.
StrMunger(str1, MAXINT, nil, str2, 0, nil);
The value of MAXINT is 1<<29-1 or 536870911; however, any number larger
than StrLen(str1) works adequately.
Using Store Parts 12
This section describes how to create a store part and add soup data to it. This
discussion is followed by a description of how to access the store part’s soups
from your application.
Note that other representations may provide better space efficiency or faster access
to data. Store parts are useful when you wish to avoid recoding soup data in a more
efficient representation, or when you need multiple indexes or some other
convenience that soup-based queries provide.

[p. 12-13]
Creating a Store Part 12
To create a store part, take the following steps using Newton Toolkit version 1.5
or greater:
■ Create a new project.
■ Select the Store Part radio button in the Output Settings dialog box. NTK disables
all other settings in this dialog box when the Store Part option is selected.
■ Configure the Package Settings dialog box as you normally would. The name
specified in this dialog box identifies the store part to the system in much the
same way that a package name identifies a package; thus, you need to ensure the
uniqueness of this identifier by basing it on your developer signature in some way.
■ Add a new text file to the project. You’ll add to this document the NewtonScript
code that creates one or more soups to reside on the store part.
At compile time, NTK provides a global variable named theStore, which
represents the store part (package store) you are building. Any changes made to
this variable are reflected in the store part that is produced as the output of the build
cycle. Thus, to create your read-only soup, you can add to the text file some
NewtonScript code similar to the following example:
// some useful consts; note use of developer signature
constant kStoreName := "MyStore:MYSIG" ;
constant kSoupName := "MySoup:MYSIG" ;
constant kSoupIndices := '[] ;
// theStore is a global var provided by NTK
theStore:SetName(kStoreName) ;
// create the soup but don’t xmit at build time
local soup:=theStore:CreateSoupXmit(kSoupName,
kSoupIndices, nil);
// add a couple entries
soup:Add({anInteger: 1}) ;
soup:Add({anInteger: 2}) ;
When the package is built, NTK incorporates the store part in it.

[p. 12-14]
Getting the Store Part 12
Store parts (also known as package stores) are made available by the
GetPackageStore function. Package stores do not appear in the GetStores
result array, which is reserved for normal store objects.
The GetPackageStore function retrieves the store by name, so each package
store must be given a unique name when it is built. Generally, this is ensured by
including the unique package symbol in the store name.
Accessing Data in Store Parts 12
Although store parts support most of the messages that normal soups do, remember
that store parts are read-only. Sending to a store part those messages that would
normally change a soup or its store (such as CreateSoupXmit, SetName and so
on) throws an exception.
Another thing to keep in mind is that soups on store parts do not participate in
union soups. You need to check explicitly for the presence of your store and soup.
The GetPackageStore and GetPackageStores functions provide two
different ways to find a store part. Usually, you use the global function
GetPackageStore and pass the name of the store part you created as its
argument. Assuming the example code shown in “Creating a Store Part” on
page 12-13 was used to create the store part, you could use code similar to the
following example to check for the existence of the read-only soup residing on the
store part:
local pStore := GetPackageStore(kStoreName) ;
if pStore then
local pSoup := pStore:GetSoup(kSoupName) ;
Using Mock Entries 12
A mock entry has two parts: one is a cached frame, which the NewtonScript
interpreter treats as the entry when doing assignment, slot lookup, and so on; the
other is the handler frame that retrieves the actual entry data and implements a
suite of methods that manipulate it.
Topics discussed in this section include
■ implementing the EntryAccess method
■ creating a mock entry
■ testing the validity of a mock entry
■ getting entry cache data
■ getting and setting mock entry handlers
■ implementing additional handler methods

[p. 12-15]
Implementing the EntryAccess Method 12
Each of your mock entry handler frames must supply an EntryAccess method
that creates a cached frame containing the mock entry’s data, installs the cached
frame in the mock entry, and returns the cached frame. This method is called when
the system attempts to access a cached frame that is not present.
The system passes the mock entry to your EntryAccess method when it is
invoked. This method calls the EntrySetCachedObject function to install the
cached frame in the mock entry and then returns the cached frame.
The following code fragment provides a simple example of an
EntryAccess method:
myHandler := {
object: {foo: 'bar},
EntryAccess: func (mockEntry)
begin
// install cached frame
EntrySetCachedObject(mockEntry, object);
// return cached frame
object;
end,
// your additional slots and methods here
…}
Creating a New Mock Entry 12
The NewMockEntry global function creates a new mock entry object having a
specified handler and cached frame. Your application can use this method to create
a new mock entry; for example, in response to a mockSoup:Add() message.
The handler frame you pass to the NewMockEntry function must define an
EntryAccess method, as described in “Implementing the EntryAccess Method”
on page 12-15. The handler may also contain supporting methods or data used by
the mock entry; for example, it might hold information local to a specific mock
entry or information required to retrieve the mock entry’s data.
Depending on your needs, you can create new mock entries with or without their
corresponding cached frames. To create a mock entry with its cached frame already
installed, pass both the handler and the cached frame to this function.
To create a mock entry without a cached frame, pass nil as the value of the
cachedObject parameter to the NewMockEntry function. When a slot in the
returned mock entry is accessed, the handler’s EntryAccess method is invoked
to create the cached entry if it is not present.

[p. 12-16]
Testing the Validity of a Mock Entry 12
The IsMockEntry global function returns the value true for objects that are valid
mock entries. You can use this function to distinguish between mock entry objects
and other objects such as cache frames or soup entries. Note that the IsSoupEntry
function returns true for both mock entries and normal soup entries.
Getting Mock Entry Data 12
The EntryCachedObject global function returns the cached frame associated
with a specified mock entry. You can call this function to retrieve the cached frame
associated with a specified mock entry. For example, your handler frame’s
EntryChange method must retrieve the cached frame in order to write it back to
a mock soup.
Changing the Mock Entry’s Handler 12
The EntrySetHandler function is a special-purpose function that you can use to
replace a mock entry’s handler. For example, you can use this function to install a
handler that implements debug versions of methods present in the mock entry’s
original handler frame. Such methods might include breakpoints and print
statements that would not be present in the commercial version of an application.
Getting the Mock Entry’s Handler 12
The system supplies the EntryHandler function for debugging purposes. The
EntryHandler function returns a reference to the handler frame associated with
the mock entry specified by the value of the mockEntry parameter.
Implementing Additional Handler Methods 12
Your handler needs to provide additional methods that are the mock entry counterparts to system-supplied entry functions, such as EntryUndoChangesXmit, and
others. For a list of suggested methods that your handler may implement, see
“Application-Defined Mock Entry Handler Methods” on page 12-19.

[p. 12-17]
Summary of Special-Purpose Data Storage Objects 12
This section summarizes data structures, objects, methods and global functions
used by Newton devices for specialized data storage purposes.
Data Structures 12
Package Reference Information Frame 12
{
size: nBytes, // pkg’s uncompressed size in bytes
store: aStore, // store on which pkg resides
title: string,// user-visible package name string
version: int, // version number
timeStamp: int,// date and time pkg was loaded
creationDate: int, // date pkg created
copyProtection: value, Non-nil means protected.
dispatchOnly: value, // Non-nil means dispatch-only pkg.
copyright: string, // copyright information string
compressed:value, // Non-nil value means pkg is compressed
cmprsdSz: int,// compressed size of pkg in bytes
numParts: int, // number of parts in pkg
parts: [p1, p2, … pN], // parts comprising this package.
partTypes:[sym1, sym2, … symN] // parallel to parts array.
Functions and Methods 12
Packages 12
GetPackageNames(store)
GetPackages()
GetPkgRef(name, store)
GetPkgRefInfo(pkgRef)
IsValid(obj)
IsPackage(obj)
IsPackageActive(pkgRef)
MarkPackageBusy(pkgRef, appName, reason)
MarkPackageNotBusy(pkgRef)
ObjectPkgRef(obj)

[p. 12-18]
SafeFreezePackage(pkgRef)
SafeMovePackage(pkgRef, destStore)
SafeRemovePackage(pkgRef)
store:SuckPackageFromBinary(binary, paramFrame)
store:SuckPackageFromEndpoint(endPoint, paramFrame)
ThawPackage(pkgRef)
Store Parts (Package Stores) 12
GetPackageStore(name)
GetPackageStores()
Entry Aliases 12
IsEntryAlias(object)
MakeEntryAlias(entry)
ResolveEntryAlias(alias)
IsSameEntry(entryOralias1, entryOralias2)
Virtual Binary Objects (VBOs) 12
store:NewVBO(class, size)
store:NewCompressedVBO(class, size, companderName, companderArgs)
IsVBO(vbo)
GetVBOStore(vbo)
GetVBOStoredSize(vbo)
GetVBOCompander(vbo)
Mock Entries 12
EntryCachedObject(mockEntry)
EntryHandler(mockEntry)
EntrySetCachedObject(mockEntry, newCachedObj)
EntrySetHandler(mockEntry, newHandler)
IsMockEntry(object)
NewMockEntry(handler, cachedObj)
NewWeakArray(length)

[p. 12-19]
Application-Defined Mock Entry Handler Methods 12
handler:EntryAccess(mockEntry)
handler:EntryChange(mockEntry)
handler:EntryChangeWithModTime(mockEntry)
handler:EntryCopy(mockEntry, newSoup)
handler:EntryModTime(mockEntry)
handler:EntryMove(mockEntry, newSoup)
handler:EntryRemoveFromSoup(mockEntry)
handler:EntryReplace(original, replacement)
handler:EntryReplaceWithModTime(original, replacement)
handler:EntrySize(mockEntry)
handler:EntrySoup(mockEntry)
handler:EntryStore(mockEntry)
handler:EntryTextSize(mockEntry)
handler:EntryUndoChanges(mockEntry)
handler:EntryUniqueID(mockEntry)
handler:EntryValid(mockEntry)

About Drawing 13-1
