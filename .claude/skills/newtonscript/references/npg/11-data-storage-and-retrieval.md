# Newton Programmer's Guide 2.0, Chapter 11: Data Storage and Retrieval

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 11-1]
The Newton operating system supplies a suite of objects that interact with each
other to provide data storage and retrieval services. This chapter describes the use
of these objects—stores, soups, cursors, and entries—to save and retrieve data. If
you are developing an application that saves data, retrieves data, or provides
preexisting data, you should familiarize yourself with the contents of this chapter.
Before reading this chapter, you should understand the following sections in
Chapter 1, “Overview.”
■ “Memory” on page 1-3 describes the use of random access memory (RAM) by
the operating system and applications.
■ “Packages” on page 1-4 describes the object that encapsulates code, scripts, and
resources as a Newton application.
■ “Object Storage System” on page 1-5 provides a brief introduction to the most
important data storage objects provided by the Newton operating system.
About Data Storage on Newton Devices 11
This section introduces Newton data storage objects and describes their interaction
and use. Additional special-purpose data storage objects are described in Chapter 12,
“Special-Purpose Objects for Data Storage and Retrieval.”

[p. 11-2]
Introduction to Data Storage Objects 11
Newton devices represent data as objects. The NewtonScript programming
language provides four basic object types that applications can use to
represent data:
Because immediates, binaries, and arrays are object representations of data types
common to many programming languages, they are not discussed further here. For
complete descriptions of these objects, see The NewtonScript Programming
Language.
The frame is of particular interest, however, as it can contain any of the other
objects and is the only NewtonScript object to which you can send messages. In
addition, the following characteristics of frames make them a particularly flexible
and efficient way to store data:
■ Frames are sized dynamically—they grow and shrink as necessary.
■ All frames support a common set of predefined NewtonScript data types that
allows them to share most data virtually transparently.
■ Dissimilar data types can be stored in a single frame.
Like a database record, a frame stores data items. An individual data item in the
frame is held in a slot, which may be thought of as a field in the database record.
Unlike database records, however, frames need not contain the same complement
of slots.
Any slot can hold any NewtonScript data type, including strings, numeric formats,
arrays, and binary objects. Note that NewtonScript does not require that slots
declare a datatype. Slots are untyped because every NewtonScript object stores
datatype information as part of the object itself. (NewtonScript variables need not
declare a type, either, for the same reason.)
Slots can also hold other frames, as well as references to frames, slots, and
NewtonScript objects. A frame’s ability to reference other frames from its slots
allows it to inherit attributes and behaviors from ROM-based objects known as
system prototypes or “protos.” This feature of the object system also provides
dynamic slot lookup and message-passing between frames. For detailed
descriptions of NewtonScript syntax, system-supplied data types, dynamic slot
Immediate A small, immutable object such as a character, integer or
Boolean value.
Binary Raw binary data.
Array A collection of object references accessed from a
numerical index.
Frame A collection of object references accessed by name.

[p. 11-3]
lookup, message-passing, and inheritance in NewtonScript, see The NewtonScript
Programming Language.
Other than the requirement that data must reside in a slot, frames don’t impose any
structure on their data. In practical use, though, the slots in a frame tend to be
related in some way, usually holding related data and methods which operate on
that data. In this way, the frame exemplifies the classic object-oriented
programming definition of an “object.” Frames do not implement data-hiding,
however, nor do they necessarily encapsulate their data.
RAM-based frames are not persistent until they are saved in a data structure called
a soup, which is an opaque object that provides a persistent, dynamic repository
for data. Unless removed intentionally, soups remain resident on the Newton device
even when the application that owns them is removed.
The only NewtonScript object you can save in a soup is a frame; recall, however,
that any slot in the frame can hold any NewtonScript data type and multiple data
types can reside in a single frame. The object system does not impose any
limitations on the number of frames or the kinds of data that may reside in a soup.
In practical use, though, the items in a soup generally have some relationship to
one another.
Soups are made available to the system in a variety of ways. Applications may
create them on demand, they may be installed along with an application, or the user
may introduce them by inserting a storage card in the Newton device.
The soup resides on a store, which is a logical data repository on a physical storage
device. A store may be likened to a disk partition or volume on a conventional
computer system; just as a disk can be divided logically into multiple partitions, a
physical storage device can house multiple stores. The Newton platform supports a
single internal store and one or more external stores on PCMCIA devices.
Applications can use as many soups as they need, subject to the availability of
memory space on stores and in the NewtonScript heap.
Each store is identified by a name, which is not necessarily unique, though each
store has a nearly unique random number identifier called a signature. The store’s
signature is assigned by the system when the store is created.
Soups can reside on internal or external stores; a special kind of object, the union
soup, represents multiple soups as a single entity, regardless of their locations on
various physical stores. For example, when a PCMCIA card is installed, application
data may be distributed between the internal and card-based soups. The union soup
object provides a way to address multiple soups having the same name as a single
“virtual” soup. Figure 11-1 illustrates the concept of a union soup graphically.
It’s important to understand that there is only one kind of soup object in the
system; a union soup object simply represents the logical association of multiple
soup objects. In other words, aside from their logical association with other soups
in the union, a union soup’s constituent soups (also called member soups) are no

[p. 11-4]
different from soups that are not part of a union. Unless specifically noted
otherwise, anything said about soups in this text applies equally to union soups.
Figure 11-1 Stores, soups and union soups
In general, you’ll want to use union soups for most purposes, especially for saving
most data the user creates with your application. Applications must allow the user
to choose whether to save new data on the internal or external store; using union
soups makes this easy to do.
An application creates a union soup by registering a soup definition frame with the
system; registering the soup definition causes the system to return a union soup
object to which the application can send messages that save and retrieve data. This
object may represent a new soup, one created previously, or no soups (if, for some
reason, all of the union’s member soups are unavailable). For a detailed discussion
of soup creation, see “Soups” beginning on page 11-7.
All soups save frame data as objects called entries. An entry is a frame that has
been added to a soup by means of any of several system-supplied methods
provided for this purpose. Note that you cannot create a valid entry by simply
adding certain slots and values to a frame—the system must create the entry for
you from a frame presented as an argument to one of the entry-creation methods.
Returning to the database analogy, you can think of entries as individual records in
the database, and you can think of the soup as the database itself. Like a database, a
soup is opaque—you retrieve data by requesting it, rather than by examining its
records directly.
Your request for soup data takes the form of a Query message sent to the soup or
union soup object. The Query method accepts as its argument a frame known as
Internal Store
Entries
External Store aSoup
aSoup
Union Soup
{theNum:121088, ...}
{myFn:<code block>, ...}
{aSlot:"some string data", ...}
{data: , ...}

[p. 11-5]
the query specification or query spec. The query spec describes the kind of
information the query returns. The order in which soups return data items is
imposed by an index you define for a specified soup.
If you’ve ever used an array, you are already familiar with the concept of an index.
Each element of the array is associated with a unique numeric value called a key.
These key values can be sorted, thus imposing order on their associated data items
(the elements of the array). In the case of a common array, a single numeric index
sorts the array elements in ascending key order.
Key values can also be used to reference or retrieve an indexed item. For example,
arrays allow you to reference or retrieve the data at a particular position in the array
without regard to the actual content stored at that position. Soup indexes provide
similar capabilities for soup data: they allow you to find and sort soup entries
associated with specified key values without specific knowledge of the data associated
with a particular key value.
You can index soup entries on any slot value you need to use as a key for extracting
them from the soup. For example, you could retrieve entries having a certain
creation date, or entries in which a particular string is present, and so on. Soups can
be created with a set of default indexes you specify and you can also add new
indexes to existing soups. Indexes are discussed in more detail in “Indexes”
beginning on page 11-8.
A soup responds to a query by returning a cursor object that iterates over the set of
entries meeting the criteria defined by the query spec. Cursors are updated
dynamically: if soup entries meeting the search criteria are added or deleted after
the original query is made, these changes are reflected automatically in the set of
entries that the cursor returns.
The cursor responds to messages that position it within the set of entries it
references and extract individual entries from this set. Until an entry is extracted
from the cursor, its data resides in the soup that was queried to generate the cursor.
The first time a slot in the entry is referenced—whether to read its value, set its
value, or to print its value in the Inspector—the system creates a normal frame
from it that is referenced by a special area of the NewtonScript heap known as the
entry cache. Changes to the entry’s soup data are actually made in the cached
frame, not the permanent store; hence, changes to a soup entry are not persistent
until the cached frame is written back to a soup. This scheme makes it simple to
undo the changes to a soup entry—the system simply throws away the cached
frame and restores references to the original, unmodified soup entry.
Because the frame-based storage model facilitates the sharing of data, the system
provides a soup change notification mechanism that you can use to advise other
objects of changes to soups or soup data. All the methods that add, modify, or
delete soups or soup entries provide the option to execute registered callback
functions in response to changes in specified soups. Soup changes for which

[p. 11-6]
applications might require notification include creating soups; deleting soups; and
adding, removing, or changing individual soup entries. The soup change
notification mechanism is discussed in more detail in “Using Soup Change
Notification” beginning on page 11-63.
In summary, most applications that work with dynamic data perform the following
operations, which are described in this chapter:
■ creating and using frames
■ storing frames as soup entries
■ querying soups to retrieve sets of entries
■ using cursor objects to work with sets of soup entries
■ extracting individual entries from cursor objects
■ manipulating individual soup entries as frame objects
■ returning modified entries to the soup from which they came
■ notifying other applications of changes to soups
Where to Go From Here 11
You should now have a general understanding of how stores, soups, queries,
cursors, and entries interact. It is strongly recommended that you read the remainder
of this section now—it provides important details you’ll need to know in order to
work with the Newton data storage system. However, if you are anxious to begin
experimenting with Newton data storage objects, you can skip ahead to
“Programmer’s Overview” on page 11-25 and read the remainder of this section at
another time.
Stores 11
Although soups and packages reside on stores, the occasions on which you’ll need
to interact with stores directly are rare—the system manages hardware interaction
for you, creates union soups automatically as needed, and provides a programming
interface that allows you to perform most union soup operations without
manipulating the stores on which individual member soups reside. Occasionally,
you may need to message a store directly in order to create or retrieve a soup that is
not part of a union, or you may need to pass a store object as an argument to certain
methods; otherwise, most applications’ direct interaction with stores is limited.
In general, only specialized applications that back up and restore soup data need to
manipulate stores directly. However, the system provides a complete developer
interface to stores, as documented in “Data Storage and Retrieval Reference”
(page 9-1) in Newton Programmer’s Reference.

[p. 11-7]
For information on using store objects, see “Using Stores” beginning on page 11-29.
Packages 11
A package is the basic unit of downloadable Newton software: it provides a means
of loading code, resources, objects, and scripts into a Newton device. Most Newton
applications are shipped as packages that can be installed on a Newton device by
applications such as Newton Package Installer or Newton Backup Utility.
Packages can be read from a data stream or directly from memory. For example,
Newton Connection Utility uses a data stream protocol to load a package into the
Newton system from a MacOS or Windows computer. However, it is much more
common to use packages directly from memory, as the user does after the package
has been installed on the Newton device.
For a more detailed discussion of packages, see “Parts” on page 12-3 in
Chapter 12, “Special-Purpose Objects for Data Storage and Retrieval.”
Soups 11
This section provides important background information about soup objects. Topics
discussed here include
■ soups vs. union soups
■ related data structures such as soup definitions, indexes, index specification
frames, and tags
■ automatic creation of soups
■ saving user preferences in the system soup
Applications using soup-based data storage must respect the user’s default store
preferences for writing soup entries and create soups only as necessary. The use of
union soups makes it easy to observe these requirements. Union soups provide
methods that respect the user’s default store preferences automatically when adding
new entries. These ROM-based methods are also much faster than equivalent
NewtonScript code. Union soups also provide methods you can use on those
occasions when you must specify the store on which to save soup entries.
Another good reason to use union soups is that applications almost never need to
create them explicitly. Once a soup definition is registered with the system, individual
members of the union soup it defines are created automatically as needed.
A soup definition is a frame that provides information about a particular union
soup. The soup definition supplies descriptive information about the union soup
and information required to create its member soups.

[p. 11-8]
The soup definition frame specifies a name that identifies the soup to the system, a
user-visible name for the soup, a symbol identifying the application that “owns”
the soup, a user-visible string that describes the soup, and an array of index
specification frames defining the default set of indexes with which the soup is
created. For a complete description of the slots in the soup definition frame, see the
section “Soup Definition Frame” (page 9-2) in Newton Programmer’s Reference.
Methods that add an entry to a union soup use the information in its soup definition
to create a member soup to hold the new entry if the member soup is not present on
the appropriate store at the time the entry is added. If a member of the union is
present on the specified store, the new entry is added to the existing member soup
and a new soup is not created. In most cases, the store in question is specified by
the user’s preferences for the default storage of new data items; if necessary,
however, you can specify by store the member soup in which the new entry is to
reside. Note also that you can create union soup members explicitly, if necessary.
If no frames have ever been added to a particular union soup, the union’s member
soups may not exist at all. You can add entries to a union soup in this state
(member soups are created automatically), but you cannot query a union soup that
has no members.
Member soups may be unavailable for other reasons, as well. For example, the
user might have removed a member soup temporarily by ejecting the card on
which it resides or might have removed the soup permanently by scrubbing it in
the Extras Drawer.
The descriptive information in a soup definition frame can be used to supply
information about a soup for use by the system, applications, or the user. For
example, this information can be used to make the user aware of a particular soup’s
owner and function before allowing the user to delete the soup.
To make a soup definition available for use, you must first register it with the
system. For information on registering and unregistering soup definitions, see the
section “Registering and Unregistering Soup Definitions” beginning on page 11-33.
NewtApp applications also make use of soup definitions; for more information, see
Chapter 4, “NewtApp Applications.”
Indexes 11
An index is a data structure that provides random access to the entries in a soup as
well as a means of ordering those entries. A designated value extracted from each
soup entry is stored separately in the soup’s index as the index key for that entry.
Because the system can retrieve and sort index key values without reading their
associated soup entries into memory, indexes provide a fast and efficient means of
finding soup entries.
The system maintains all indexes automatically as soup entries are added, deleted,
or changed. Thus, index data is always up-to-date and readily available.

[p. 11-9]
You can create your own specialized indexes for any soup. You need to create an
index for each slot or set of slots on which the soup will be searched frequently. It
is preferable to define your indexes in the appropriate soup definition, but you can
add indexes to an existing soup if necessary.
An index generated against a single key value is called a single-slot index. A
single-slot index selects and sorts soup entries according to the value of a single
slot specified when the index is created. An index generated against multiple key
values is called a multiple-slot index. A multiple-slot index can select and sort
soup entries according to the values of multiple slots. A multiple-slot index can
associate up to a total of six key values with each entry it indexes. You can create
multiple indexes for any soup.
The characteristics of an index are specified by an index specification frame or
index spec. The values in the index spec frame indicate the kind of index to build,
which slot values to use as index data, and the kind of data stored in the indexed
slots. The precise format of the index spec frame varies according to whether it
defines a single-slot index or a multiple-slot index. For complete descriptions of
index specs, see “Single-Slot Index Specification Frame” on page 9-5 and
“Multiple-Slot Index Specification Frame” (page 9-6) in Newton Programmer’s
Reference.
A tag is an optional developer-defined symbol used to mark one or more soup
entries. Tags reside in a developer-specified slot that can be indexed, with the
results stored in a special index called the tags index.
The tags index is used to select soup entries according to their associated symbolic
values without reading the entries into memory; for example, one could select the
subset of entries tagged 'business from the ROM_CardFileSoupName soup
used by the built-in Names application. In fact, “filing” Newton data items in
“folders” is a user-interface illusion—the data really resides in soup entries and its
display is filtered for the user according to the tags associated with each soup entry.
Note that the system allows only one tags index per soup. Each soup can contain a
maximum of 624 tags. The system treats missing tags as nil values. For more
information, see “Tag-based Queries” on page 11-14.
A tags index specification frame, or tags index spec, defines the characteristics of
a soup’s tags index. Like an index spec, a tags index spec can be used to create a
default tags index on a new soup or add a tags index to an existing soup. For a
complete description of the slots in a tags index spec frame, see the section “Tags
Index Specification Frame” (page 9-8) in Newton Programmer’s Reference.
To better support the use of languages other than English, soup indexes and queries
can be made sensitive to case and diacritical marks in string values. (Normally,
string comparison in NewtonScript is insensitive to case and diacritics.) This
behavior is intended to allow applications to support the introduction of nonEnglish data easily; for example, the user might insert a PCMCIA card containing

[p. 11-10]
data from a different locale. To take advantage of this behavior, the application
must create an internationalized index for the soup and the query must request the
alternate sorting behavior explicitly in its query spec. For more information, see
“Internationalized Sorting Order for Text Queries” on page 11-45.
Saving User Preference Data in the System Soup 11
Most of the time you’ll want to store data in union soups, but one task for which
union soups are not suitable is the storage of your application’s user preferences
data. There are several good reasons for always saving user preferences data on the
internal store:
■ If your application is on a card that is moved from one Newton device to another,
it acts the way the users of the respective Newton devices think it should.
■ It rarely makes sense to distribute preferences data among several storage cards.
■ It’s difficult to guarantee that your application will always have access to any
particular card.
■ If your application is on the internal store and it simply adds preference data to
the default store, the preference data could be saved on an external store that
becomes unavailable to the application when a card is ejected.
Hence, the built-in ROM_SystemSoupName soup on the internal store is usually
the ideal place to keep your application’s preference data. The GetAppPrefs
function allows you to get and set your application’s preferences frame in this
soup. For more information, see the description of this function in Chapter 26,
“Utility Functions.” For more information about the ROM_SystemSoupName soup
itself, see Chapter 19, “Built-in Applications and System Data.”
Queries 11
To retrieve entries from a soup or union soup, you perform a query by sending the
Query message to the soup or union soup. The Query method accepts as its
argument a frame known as a query specification or query spec. The query spec
defines criteria for the inclusion of entries in the query result. You can think of the
query spec as a filter that the Query method uses to select a subset of the soup’s
data. Queries can test index key values or string values and perform customized
tests that you define.
A single query spec can specify multiple criteria that entries must meet in order to
be included in the result of the query. For example, you can specify that your query
return all entries created after a certain date that are tagged 'business but do not
contain the "paid" string. For instructional purposes, this chapter discusses
separately each test that a query spec may include.

[p. 11-11]
Querying for Indexed Values 11
Queries can retrieve items according to the presence of one or more index keys and
can test key values as well. A query that tests for the presence or value of an index
key is called an index query.
Soups that have single-slot indexes allow queries to use a single index key to select
soup entries. Detailed information is provided in “Querying on Single-Slot
Indexes” beginning on page 11-39.
Soups that have multiple-slot indexes allow queries to use multiple index keys to
select soup entries. Detailed information is provided in “Querying on Multiple-Slot
Indexes” beginning on page 11-47.
Index queries can be based only on slot names for which an index has been generated.
For example, to select entries according to the presence of the foo slot, the soup
that receives the Query message must be indexed on the foo slot. Entries not
having a foo slot are not included in the set of entries referenced by the foo index.
Although the entries in the soup are not actually in any particular order themselves,
the index keys associated with them can be sorted in a specific order that is defined
for each NewtonScript data type. Thus, you can envision the contents of an index
as a sequence of entries arranged in key order, as shown in Figure 11-2.
Figure 11-2 An index provides random access and imposes order
The aSoup soup shown in Figure 11-2 is indexed on the foo slot, which means
that the value of each entry’s foo slot is used as its index key. Only those entries
containing a foo slot are included in this index. By sorting key values, the index
imposes order on their corresponding soup entries, which are otherwise unordered.
2 3 4 5
Ascending key order
Descending key order
Index on foo slot
Store
Soup
4 1
2
3
5
6
{foo: , ...}
{foo: , ...}
{foo: , ...}
{foo: , ...}
{bar: , ...}
{bar: , ...}

[p. 11-12]
Indexes sort key values in ascending order unless the index spec frame used to
create a particular index specifies descending order.
Begin Keys and End Keys 11
Because index keys are sorted by value, you can improve the speed of an index
query significantly by limiting the range of index key values it tests. One way to do
this is to eliminate from the search any index key values that fall outside specified
minimum or maximum values. For example, you can specify a minimum index key
value used to select the first entry to be tested, causing the query to “skip over” all
lesser-valued index keys. A minimum value used in this way is defined in the query
spec as a beginKey value.
Similarly, you can specify a maximum index key value to be used in selecting the
last entry to be tested, causing the query to ignore entries having index keys of
greater value. A maximum value used in this way is defined in the query spec as an
endKey value.
You can use these optional beginKey and endKey values together to specify a
subrange of index key values, as shown in Figure 11-3. Note that if an endrange
value is not specified, it is unbounded; for example, if you don’t specify an endKey
value the query result potentially includes all entries through the end of the index.
Figure 11-3 Using beginKey and endKey values to specify an index subrange
You can also define a special kind of key that is itself excluded from the valid
subrange of index values. These keys are defined as beginExclKey and
endExclKey values in the query spec. Figure 11-4 depicts the use of
beginExclKey and endExclKey values to define the same index subrange
shown in Figure 11-3. Note that you cannot specify both the inclusive and
Ascending key order
Descending key order
beginKey endKey
subrange of index key values
 3 4 5

[p. 11-13]
exclusive forms of the same endrange selector; for example, a single query spec
cannot specify both a beginKey value and a beginExclKey value.
Another important point to understand is that there is only one beginKey or
beginExclKey value, and only one endKey or endExclKey value associated
with any query and the cursor it returns.
Figure 11-4 Using beginExclKey and endExclKey values to specify
a subrange
Each beginKey, beginExclKey, endKey, or endExclKey specification
evaluates to a single value that has a unique position in the sorted index key data.
This position marks one end of the range over which the cursor iterates. The cursor
never moves to a position outside the range specified by these keys.
If any endrange selectors are defined for a query, the relationship of the cursor’s
entries to the endrange selectors may be summarized as follows:
entry > beginExclKey
entry ≥ beginKey
entry ≤ endKey
entry < endExclKey
You can think of these values as being used by the system in an inequality
expression to specify the range of the cursor; for example,
beginKey ≥ entry < endExclKey
Note that if a valid entry is not found at the key value specified for an endrange
selector, the cursor is positioned on the nearest entry in index key order that falls
within the range specified by the endrange selectors. For example, if a valid entry is
not found at the key value specified for a beginKey or beginExclKey value, the
Ascending key order
Descending key order
subrange of index key values
 3 4 5
beginExclKey endExclKey

[p. 11-14]
cursor is positioned on the next valid entry in index key order. Similarly, if a valid
entry is not found at the key value specified for an endKey or endExclKey value,
the cursor is positioned on the previous valid entry in index key order. (The cursor
is never positioned beyond the endKey value or before the beginKey value.)
For information on using index queries, see “Querying on Single-Slot Indexes”
beginning on page 11-39 and “Querying on Multiple-Slot Indexes” beginning on
page 11-47.
Tag-based Queries 11
Index queries can also include or exclude entries according to the presence of one
or more tags. A tag is an optional developer-defined symbol that resides in a
specified slot in the soup entry.
The symbols used as tags are stored as the key values in the soup’s tags index. As
with any other index, the system maintains the tags index automatically and queries
can test values in this index without reading soup entries into memory. Thus, tagbased queries are quick and efficient.
Unlike other indexes, the tags index alone cannot be used as the basis of an index
query—it does not sort entries (as other indexes do), it only selects or eliminates
entries according to their associated tag values. However, you need not specify an
additional index in order to query on tag values; when a separate index is not
specified, queries on tags test all entries in the soup.
The tags for which the query tests are specified by a tags query specification
frame or tags query spec supplied as part of the query spec. The tags query spec
can specify set operators such as not, any, equal, and all to create complex
filters based on tag values. For example, you could use these operators to query for
entries having the 'USA or 'west tags that do not have the 'California tag.
The set operators used by tags query specs are described in greater detail in “Tagbased Queries” beginning on page 11-14 of this book and “Tags Query
Specification Frame” (page 9-13) in Newton Programmer’s Reference.
Customized Tests 11
The use of indexes, begin keys, end keys, and tags provides sufficient control over
query results for most uses; however, you can specify additional customized tests
when necessary. These tests take the form of an indexValidTest or
validTest function that you define in the query spec.
The indexValidTest function tests the index key values associated with each
entry in the range of values over which the cursor iterates. This function returns
nil for an entry that is to be rejected, and returns any non-nil value for an entry
that is to be included in the results of the query. Like all tests that manipulate index

[p. 11-15]
key values, indexValidTest functions are fast and efficient because index key
values are always kept in memory.
Another kind of customized test, the validTest function, works like the
indexValidTest function but tests the soup entry itself rather than its associated
index key value. To perform this test, the query must actually read the soup entry
into the NewtonScript heap, which takes more time and uses more memory than
tests which operate on index key values only. Thus, for performance reasons,
validTest functions should be used only when absolutely necessary. It is
strongly suggested that you use index-based approaches to limit the range of
entries passed to the validTest function.
For information on using indexValidTest and validTest functions, see
“Querying on Single-Slot Indexes” beginning on page 11-39.
Text Queries 11
Queries can also select entries according to the presence of one or more specified
strings. For instructional purposes, this section describes separately each of the text
searches that queries can perform—remember, though, that a single query spec can
specify multiple tests for the query to perform on each soup entry it examines.
A words query tests all strings in each soup entry for a word beginning or for an
entire word. A text query is similar to a words query but its test is not limited to
word boundaries.
The default behavior for a words query is to test for word beginnings. For example,
a words query on the string "smith" would find the words "smithe" and
"smithereens". The word "blacksmith" would not be included in the results
of the search because the string "smith" is not at a word beginning. Because
words queries are not case sensitive, the word "Smithsonian" would also be
found by this query.
If you specify that the words query match only entire words, it returns only entries
containing the entire word "smith" or "Smith" and does not return any other
variations. You can also specify explicitly that the query be sensitive to case and
diacritics, causing it to return only the "smith" entry.
A words query is slower than a similar index query because it takes some time to
test all the string values in a soup entry. For information about performing words
queries, see “Querying for Text” beginning on page 11-43.
A text query is similar to a words query but its test is not limited to word
boundaries; that is, it tests all strings in each soup entry for one or more specified
strings, regardless of where they appear in the word. For example, a words query
on the string "smith" would find the words "smithe" and "smithereens" as
well as the word "blacksmith". Because text queries are not case sensitive

[p. 11-16]
unless this behavior is requested explicitly, the words "blackSmith" and
"Smithsonian" would also be found by this query.
A text query is slower than its words query counterpart. Text queries do not require
significantly more heap space than other kinds of queries.
For more information about performing text queries, see “Querying for Text”
beginning on page 11-43.
Cursors 11
The Query method returns a cursor, which is an object that iterates over the set of
entries satisfying the query spec and returns entries in response to the messages it
receives. Cursors return entries in index key order. As entries in the soup are added,
deleted, and changed, the set of entries the cursor references is updated
dynamically, even after the original query has been performed.
Recall that after selecting a subrange of all entries in the soup, a query can use
various tests to eliminate certain entries within that range. If viewed within the
context of the entire soup index, the final set of valid entries is discontiguous—that
is, it includes gaps occupied by entries that did not meet the criteria established by
the query spec. However, the cursor presents this subset as a continuous range of
entries, as depicted in Figure 11-5.
Initially, the cursor points to the first entry in index order that satisfies the query.
The cursor supplies methods that allow you to determine its current position, retrieve
the entry referenced by its current position, or specify a new position. The cursor
may be moved incrementally, moved to the position occupied by a specified entry
or key, or reset to an initial position that is not necessarily the first entry in the valid
set. Note that it is possible to move the cursor incrementally to a position outside
the valid range of entries, in which case the cursor returns nil instead of an entry.
For information about using cursors, see “Using Cursors” beginning on page 11-53.

[p. 11-17]
Figure 11-5 Cursor presents discontiguous index key values contiguously
Entries 11
An entry is a special kind of frame that resides in a soup. Valid entries can be
created only by system-supplied methods provided for this purpose—you cannot
create an entry by creating a frame having certain slots and values. The entry that
these methods create consists of the frame presented to the entry-creation method,
along with copies of any data structures the frame references, as well as copies of
any data structures those structures reference, and so on. An exception to this rule
is that _proto slots are not saved in soup entries. Circular references within an
entry are allowed.
1 2 3 4 5 6 7 8 9
2 4 6
2 4 6
beginKey
Indexed entries
Eliminate more

entries
Valid entries

in black
Valid entries as

presented by

cursor
Select subrange

of valid entries
endExclKey
indexValidTest: func (key)
		 begin
		 (key MOD 2 = 0)
		 end
subrange of index key values
 2 3 4 5 6 7

[p. 11-18]
All frames are compressed automatically when they are stored as soup entries and
all soup entries are decompressed when they are referenced. The automatic
compression and decompression of soup data reduces the amount of storage space
and run-time memory required by Newton applications.
If you add a frame that references another entry, the referenced entry is copied as a
frame into the new soup entry that is created. Similarly, if you move that entry to
another store, any data it references is moved to the new store as well.
The only way to retrieve an entry is to send the Query message to the soup or
union soup in which the entry resides. This method returns a cursor, which is an
object that returns entries in response to messages it receives.
As first returned by the cursor, the entry is a frame that holds references to the
entry’s data. Soup data referenced by this frame is not decompressed until it is
referenced—for example, to get or set the value of one of the entry’s slots. When a
slot in the entry is referenced, the system constructs the entire entry frame in the
NewtonScript heap.
Decompressed entries are cached in RAM until they are written back to the soup.
Applications can modify these cached entry frames directly. The system supplies
functions for modifying entries, writing them back to the soup, and manipulating
them in other ways.
For information about using entries, see the section “Using Entries” beginning on
page 11-57.
Alternatives to Soup-Based Storage 11
Although soup-based data storage offers many advantages, you may improve
your application’s performance or reduce its RAM requirements by storing data
in other formats.
There are a wide variety of trade-offs to consider when choosing a structure to
represent your application data. You are strongly advised to conduct realistic tests
with the actual data set your application uses before committing to the use of a
particular data structure. It’s also recommended that you design your application in
a way that allows you to experiment with the use of various data structures at any
point in its development.
When choosing schemes for storing your application’s data, you need to consider
factors such as:
■ the kind of data to be saved
■ the quantity of data to be saved
■ how the application accesses the data

[p. 11-19]
The most important factor to consider with respect to the kind of data is whether
the data is static or dynamic. You must use soups to store dynamic data, but a
number of options are available for storing static data. You will probably find that
certain structures lend themselves more naturally than others to working with your
particular data set.
Especially for large data sets, space-efficiency may influence your choice of one
data structure over another. In some cases, you may need to consider trade-offs
between space requirements and speed or ease of access.
Data access issues include questions such as whether the data structure under
consideration facilitates searching or sorting the data. For example, soups provide
powerful and flexible mechanisms for searching and sorting soup entry data.
Dynamic Data 11
Data your application gathers from the user must be stored in soups. Within
individual soup entries, you are free to store data in whatever manner best suits
your application’s needs.
Because each entry in a soup is a frame, the price you pay for using soup-based
storage can be measured in terms of
■ the time required to find slots at run time
■ the memory space required to expand soup entries
■ the memory space required to store the expanded entry frames on the
NewtonScript heap
For many uses, the benefits offered by soups outweigh these costs; however, other
approaches may be more suitable for certain data sets, especially large sets of readonly data.
For example, a large, read-only list of provinces and postal codes is saved most
compactly as a single array, frame, or binary object residing in a slot in the
application base view’s template or in the application package itself. Information
stored in this way is compressed along with your application package and is not
brought into the NewtonScript heap when it is accessed. The primary disadvantages
of this scheme are that the data set is read-only and the conveniences provided by
soup queries are not available.
Static Data 11
Read-only or static data can be stored in packages held in protected memory on the
Newton. There are a variety of reasons you might store data in a package rather
than in a soup:
■ Storing static data in a compressed package rather than in a soup helps to
conserve store space and NewtonScript heap space.

[p. 11-20]
■ Although the user might enter data dynamically, there might be a large initial set
of data your application needs to provide. Again, it’s more efficient to supply
this as package data rather than as soup data.
■ You can supply multiple static data sets as separate packages to allow the user to
load some subset of that data. For example, a travel guide application might
keep data for individual countries in separate packages.
If your application makes use of a large initial data set to which the user can make
additions, you might consider a hybrid approach: keep the initial data set in your
base view’s template and use a soup only for the user’s additions.
A special-purpose object called a store part allows you to provide read-only soups
as package data; however, a soup residing on a store part cannot participate in a
union. For information about store parts, see Chapter 12, “Special-Purpose Objects
for Data Storage and Retrieval.”
If you decide not to store your data in a soup, consider the following points:
■ Don’t be too quick to discount frames as your data structure of choice—slot
lookup is very fast.
■ Storing data as a binary object can help you avoid some of the overhead associated
with array and frame data structures. In general, binary objects may let you store
your data more compactly, but make it more difficult to access: you’ll need to
use the various ExtractDataType functions to retrieve items. Note that the
ExtractCString and ExtractPString functions create a string object in
the NewtonScript heap for each string extracted from a binary object.
■ Consider storing symbols for repeated strings rather than storing the strings
themselves. When you define a symbol for an object (such as a string or frame),
only one instance of the object is stored in the application package, and all the
symbols reference that instance. Remember that symbols are limited to 7-bit
ASCII values. Symbols (slot names) can include nonalphanumeric ASCII
characters if the name is enclosed by vertical bars; for example, the space in the
symbol '|Chicken Little| would normally be illegal syntax, but the
vertical bars suppress the usual evaluation of all characters they enclose.
Compatibility Information 11
This section provides version 2.0 compatibility information for applications that
use earlier versions of the data storage and retrieval interface.
Obsolete Store Functions and Methods 11
The following store methods and functions are obsolete:
store:CreateSoup (soupName, indexArray) // use CreateSoupFromSoupDef
RemovePackage(pkgFrmOrID) // use SafeRemovePackage instead
store:RestorePackage(packageObject) // use SuckPackageFromBinary instead

[p. 11-21]
Soup Compatibility Information 11
This section contains compatibility information regarding
■ the new soup format introduced with version 2.0 of the Newton operating system
■ obsolete soup functions and methods
■ the new soup change notification mechanism introduced in version 2.0 of the
Newton operating system
■ soup information frame changes
■ null union soups on Newton 1.x devices
New Soup Format 11
Because 2.0 soup formats are incompatible with earlier versions of the Newton
data storage model, the system implements the following soup-conversion strategy:
■ When a 1.x data set is introduced to a Newton 2.0 system, the system allows the
user to choose read-only access or permanent conversion of the 1.x soup data to
the Newton 2.0 format.
■ Older systems display a slip that says “This card is too new. Do you want to
erase it?” when a Newton 2.0 soup is introduced to the system.
Obsolete Soup Methods and Functions 11
The system’s approach to creating soups automatically has changed with version
2.0 of Newton system software. In previous versions of the system, any soup
registered by the RegCardSoups method was created automatically on any
PCMCIA card lacking that soup, even when the user specified that new items be
written by default to the internal store. The result was a proliferation of unused,
“empty” soups on any PCMCIA card introduced to the system.
Version 2.0 of Newton system software creates the members of union soups
automatically only when they are actually needed to store data. Thus, the
RegCardSoups, SetupCardSoups, RegisterCardSoup, and
UnRegisterCardSoup functions have been made obsolete by the
RegUnionSoup and UnRegUnionSoup functions. Similarly, the CreateSoup
store method has been made obsolete by the RegUnionSoup function. For more
information, see “Soups” beginning on page 11-7.

[p. 11-22]
The following soup methods and functions are obsolete:
SetupCardSoups() // use RegUnionSoup instead
RegisterCardSoup(soupName,indexArray,
appSymbol,appObject) // useRegUnionSoup instead
UnRegisterCardSoup(soupName)// use UnRegUnionSoup instead
BroadcastSoupChange(soupNameString) // use -xmit methods or
// XmitSoupChange fn instead
UnionSoupIsNull(unionSoup)// no null uSoups from GetUnionSoupAlways
GetUnionSoup(soupNameString)// use GetUnionSoupAlways instead
soup:Add(frame) // use -xmit version instead
soup:AddIndex(indexSpec) // use -xmit version instead
soupOrUSoup:AddTags(tagsToAdd)// use -xmit version instead
unionSoup:AddToDefaultStore(frame)// use -xmit version instead
soup:AddWithUniqueId(frame)// use -xmit version instead
sourceSoup:CopyEntries(destSoup)// use -xmit version instead
soup:RemoveAllEntries() // use -xmit version instead
soup:RemoveFromStore() // use -xmit version instead
soup:RemoveIndex(indexPath) // use -xmit version instead
soupOrUSoup:RemoveTags(tagsToRemove)// use -xmit version instead
soup:SetInfo(slotSymbol) // use -xmit version instead
New Soup Change Notification Mechanism 11
Applications no longer modify system data structures directly to register and
unregister with the soup change notification mechanism. Instead, they use the
RegSoupChange and UnRegSoupChange global functions provided for
this purpose.
In addition to the new registration and unregistration functions, the soup change
mechanism provides additional information about the nature of the change and
allows applications to register callback functions to be executed whenever a particular
soup changes. Consequently, the global function BroadcastSoupChange
is obsolete.
For more details, see the section “Using Soup Change Notification” beginning on
page 11-63.
Soup Information Frame 11
Soups created from a soup definition frame carry a default soup information frame
that holds a copy of the soup definition frame. Soups created by the obsolete global
function RegisterCardSoup have a default soup information frame that
contains only the slots applications and itemNames.
Soups created by the obsolete store method CreateSoup do not contain a default
soup information frame.

[p. 11-23]
Null Union Soups 11
Under unusual circumstances a 1.x application may encounter a union soup that
doesn’t contain any member soups. A soup in this state is referred to as a null
union soup. Queries on a null union soup fail. Attempts to add entries to a missing
member soup also fail if a soup definition for that soup has not been registered.
Null union soups should not normally occur with 1.x applications and cannot occur
with applications that use the 2.0 union soup interface correctly.
Null union soups are most often found in the aftermath of a debugging session—
for example, if in the NTK Inspector you have deleted various soups (to test the
cases in which your application needs to create its own soups) and neglected to
restore things to their normal state.
Null union soups can also occur as a result of the application soup not being
created properly. Normally, when a card is ejected, the internal store member of a
union soup is left behind or a soup definition for creating that soup is available.
When this is not the case, the union soup reference to the internal store member is
null when the card is ejected. If you follow the guidelines outlined in “Registering
and Unregistering Soup Definitions” on page 11-33 this problem does not occur.
Null union soups can also occur when another application deletes one or more
soups that your application uses. Any application that deletes soups should at least
transmit a soup change notification, thereby allowing your application to deal with
the change appropriately.
When your application is running on a 1.x unit or when no soup definition exists
for a union soup, it is appropriate to test for a constituent soup’s validity before
trying to add an entry to it. Simply loop through the array of stores returned by the
GetStores function, sending the IsValid message to each of the constituent
soups in the union.
Query Compatibility Information 11
Version 2.0 of Newton system software provides a more powerful query mechanism
while at the same time simplifying the syntax of queries. Although old-style query
syntax is still supported, you’ll probably want to revise your application code to
take advantage of the features new-style queries provide. The following list
summarizes changes to queries. The remainder of this section explores query
compatibility issues in more detail.
Query (soupOrUSoup, querySpec) // use soupOrUSoup:Query(querySpec) instead
querySpec := {type : symbol, // obsolete, do not use
startKey: keyValue, // use beginKey or beginExclKey
endTest: keyValue, // endKey or endExclKey instead
… }

[p. 11-24]
Query Global Function Is Obsolete 11
Queries are now performed by the Query method of soups or union soups;
however, the Query global function still exists for compatibility with applications
using version 1.x of the Newton application programming interface. The Query
method accepts the same query specification frame argument that the Query
global function did; however, version 2.0 query specs provide additional features
that 1.x queries do not. For examples of the use of the Query method, see “Using
Queries” beginning on page 11-38. For a complete description of the query spec
frame and its slots, see “Query Specification Frame” (page 9-9) in Newton
Programmer’s Reference.
Query Types Obsolete 11
Query specs no longer require a type slot; if this slot is present, it is ignored.
StartKey and EndTest Obsolete 11
Because the order in which the cursor returns entries is determined entirely by
index values, specifying key values is sufficient to determine a range. Hence, the
use of an endTest function in a query spec is always unnecessary. Instead, your
query spec should specify an endKey or endExclKey value.
The endTest function was sometimes used for other purposes, such as stopping
the cursor after the visible portion of a list had been filled; however, this sort of test
is best performed outside the cursor to optimize performance. The caller of the
cursor’s Next method should be able to determine when to stop retrieving soup
entries without resorting to the use of an endTest function.
When a cursor is generated initially and when it is reset, it references the entry
having the lowest index value in the set of entries in the selected subset. Thus, it is
usually unnecessary to use a start key, although this operation still works as in
earlier versions of system software. For those occasions when it is necessary to
start the cursor somewhere in the middle of the range, the use of a start key can be
simulated easily by invoking the cursor’s GotoKey method immediately after
generating or resetting the cursor.
Queries on Nil-Value Slots Unsupported 11
In Newton system software prior to version 1.05, storing a value of nil in the
indexed slot of an entry returns nil to the query for that entry; that is, the query
fails to find the entry. To work around this problem in older Newton systems, make
sure your indexed slots store appropriate values.
In Newton system software version 2.0, the behavior of queries on nil-value slots
is unspecified. For best performance, make sure your indexed slots store
appropriate values.

[p. 11-25]
Heap Space Requirements of Words and Text Queries 11
On systems prior to version 2.0, words and text queries generally require more
memory than index queries, because each entry to be tested must first be read into
the NewtonScript heap. System software version 2.0 uses virtual binary objects to
reduce the memory requirements of words and text queries significantly; however,
you need not be familiar with these objects yourself in order to query on string
values. Virtual binary objects are described in Chapter 12, “Special-Purpose
Objects for Data Storage and Retrieval.”
Obsolete Entry Functions 11
The following entry functions are obsolete:
EntryChange(entry) // use -xmit version instead
EntryCopy(entry, newSoup) // use -xmit version instead
EntryMove(entry, newSoup)// use -xmit version instead
EntryRemoveFromSoup(entry)// use -xmit version instead
EntryReplace(oldEntry, newEntry)// use -xmit version instead
EntryUndoChanges(entry)// use -xmit version instead
Obsolete Data Backup and Restore Functions 11
The utility functions and methods in the following list are obsolete. Note that these
functions and methods are intended for use only by utility programs that back up
and restore Newton data.
soup:AddWithUniqueId (entry)// use -xmit version instead
soup:SetAllInfo (frame)// use -xmit version instead
EntryChangeWithModTime(entry)// use -xmit version instead
EntryReplaceWithModTime(original, replacement)// use -xmit version
Using Newton Data Storage Objects 11
This section describes how to use the most common Newton data storage objects
and methods. It presumes knowledge of the material in preceding sections. This
section begins with a programmer’s overview, which is followed by sections
providing detailed explanations of the use of stores, soups, queries, cursors,
and entries.
Programmer’s Overview 11
This section provides a code-level overview of common objects, methods, and
functions that provide data storage and retrieval services to Newton applications.

[p. 11-26]
This section presumes understanding of the material in “About Data Storage on
Newton Devices” beginning on page 11-1.
Most applications store data as frames that reside in soup entries. You can create a
frame by simply defining it and saving it in a variable, a constant, or a slot in
another frame. For example, the following code fragment defines a frame
containing the aSlot and otherSlot slots. The frame itself is stored in the
myFrame variable. For all practical purposes you can treat variables that hold
NewtonScript objects as the objects themselves; hence, the following discussion
refers to the frame saved in the myFrame variable as the myFrame frame.
myFrame := {aSlot: "some string data", otherSlot: 9258};
The myFrame frame contains two slots: the aSlot slot stores the "some
string data" string and the otherSlot slot stores the 9258 integer value.
Because every NewtonScript object encapsulates its own class data, you need not
declare types for NewtonScript data structures, including slots.
Frames are not persistent unless stored as soup entries. To add the myFrame frame
to a soup, you must send a message to the appropriate soup object. You can obtain
a soup or union soup object by creating a new one or by retrieving a reference to
one that is already present.
To create a new union soup, use the RegUnionSoup function to register its soup
definition with the system. The system uses this definition to create the union’s
member soups as needed to store soup entries.
The following code fragment saves the union soup object RegUnionSoup returns
in the myUSoup local variable. You might place code like this example in your
application (form) part’s InstallScript function or your application base
view’s ViewSetupFormScript method:
local aSlotIndexSpec := {structure: 'slot, path: 'aSlot,
type: 'string};
local otherSlotIndexSpec := {structure: 'slot, path: 'otherSlot,
type: 'int};
local mySoupDef := {name: "mySoup:mySig",
userName: "My Soup",
ownerApp: '|MyApp:MySig|,
ownerAppName : "My Application",
userDescr: "This is the My Application soup.",
indexes: [aSlotIndexSpec,otherSlotIndexSpec]
};
local myUsoup := RegUnionSoup('|MyApp:MySig|,mySoupDef);
Note the use of the mySig developer signature as a suffix to ensure the uniqueness
of the values of the name and ownerApp slots. For more information regarding
developer signatures, see Chapter 2, “Getting Started.”

[p. 11-27]
When creating soups from within your application (form) part’s InstallScript
function, remember that this function calls the EnsureInternal function on
all values it uses. Thus, instead of passing references such as
partFrame.theForm.myMainSoupDef to the RegUnionSoup function, paste
a local copy of your soup definition into your application part’s InstallScript
function for its use.
The RegUnionSoup function uses the value of your soup definition’s name slot to
determine whether a particular soup definition has already been registered. You
need not be concerned with registering a soup definition twice as long as you don’t
register different soup definitions that have the same name. An application that
registers a soup definition when it opens can always use the union soup object
returned by the RegUnionSoup function—if the union soup named by the soup
definition exists, this function returns it; otherwise, this function uses the specified
soup definition to create and return a new union soup.
The next code fragment uses the AddToDefaultStoreXmit function to add the
myFrame frame to the myUSoup union soup. This function creates a new member
soup to hold the entry if necessary. The soup is created on the store indicated by the
user preference specifying where new items are kept.
myUSoup:AddToDefaultStoreXmit(myFrame, '|MyApp:MySig|);
At this point, we have created a soup on the store specified by the user and added
an entry to that soup without ever manipulating the store directly.
Because you’ll often need to notify other applications—or even your own
application—when you make changes to soups, all the methods that modify
soups or soup entries are capable of broadcasting an appropriate soup change
notification message automatically. In the preceding example, the
AddToDefaultStoreXmit method notifies applications registered for changes
to the myUSoup union soup that the '|MyApp:MySig| application added an
entry to this union soup. For more information, see “Callback Functions for Soup
Change Notification” (page 9-14) in Newton Programmer’s Reference.
Most of the time, your application needs to work with existing soups rather than
create new ones. You can use the GetUnionSoupAlways function to retrieve an
existing soup by name.
Once you have a valid soup object, you can send the Query message to it to
retrieve soup entries. The Query method accepts a query specification frame as its
argument. This frame defines the criteria soup entries must meet in order to be
retrieved by this query. Although you can pass nil as the query spec in order to
retrieve all the entries in a soup, usually you’ll want to retrieve some useful subset
of all entries. For example, the following code fragment retrieves from myUsoup
all entries having an aSlot slot. For an overview of the use of query specifications,
see “Using Queries” beginning on page 11-38.

[p. 11-28]
// get from myUSoup all entries having an aSlot slot
local myCursor := myUSoup:Query({indexPath: 'aSlot});
The Query method returns a cursor object that iterates over the set of soup entries
satisfying the query specification passed as its argument. You can send messages to
the cursor to change its position and to retrieve specified entries, as shown in the
following example. For an overview of cursor-manipulation functions, see
“Moving the Cursor” beginning on page 11-55.
// move the cursor two positions ahead in index order
myCursor:Move(2);
// retrieve the entry at the cursor’s current position
local myEntry := myCursor:Entry();
For the purposes of discussion, assume that the cursor returned the entry holding
the myFrame frame. When accessing this frame, use the NewtonScript dot
operator (.) to dereference any of its slots. In the current example, the expression
myEntry.aSlot evaluates to the "some string data" value and the
expression myEntry.otherSlot evaluates to the 9258 value.
As soon as any slot in the entry is referenced, the system reads entry data into a
cache in memory and sets the myEntry variable to reference the cache, rather than
the soup entry. This is important to understand for the following reasons:
■ Referencing a single slot in an entry costs you time and memory space, even if
you only examine or print the slot’s value without modifying it.
■ Changing the value of a slot in the entry really changes the cached entry frame,
not the original soup entry; changes to the soup entry are not persistent until the
cached entry frame is written back to the soup, where it takes the place of the
original entry.
You can treat the cached entry frame as the myFrame frame and assign a new
value to the aSlot slot directly, as shown in the following code fragment:
myEntry.aSlot := "new and improved string data";
To make the changes permanent, you must use EntryChangeXmit or a similar
function to write the cached entry frame back to the soup, as in the following example:
EntryChangeXmit(myEntry, '|MyApp:MySig| );
Like the other functions and methods that make changes to soups, the
EntryChangeXmit function transmits an appropriate soup change notification
message after writing the entry back to its soup; in this case, the notification
specifies that the '|MyApp:MySig| application made an 'entryChanged
change to the soup. (All entries store a reference to the soup in which they reside,
which is how the EntryChangeXmit method determines which soup changed.)

[p. 11-29]
You can use the EntryUndoChangesXmit function to undo the changes to the
soup entry if you have not yet written the cached entry back to the soup. Because
this function throws away the contents of the entry cache, referencing a slot in the
entry after calling the EntryUndoChangesXmit function causes entry data to be
read into the cache again.
Most applications unregister their soup definitions when they are closed or
removed. To facilitate the automatic creation of soups when the user files or moves
soup entries in the Extras drawer, you may want your soup definition to remain
registered while your application is closed—to unregister only when your
application is removed, call the UnRegUnionSoup function from your application
(form) part’s DeletionScript function.
The following code example uses the UnRegUnionSoup function to unregister a
soup definition. Because a single application can create multiple soups and soup
definitions, soup definitions are unregistered by name and application symbol:
// usually in your app part’s DeletionScript fn
UnRegUnionSoup("mySoup:mySig",'|MyApp:MySig|);
Using Stores 11
Because the system manages stores automatically, most NewtonScript applications’
direct interaction with store objects is limited. This section describes the use of
system-supplied functions and methods for
■ getting store objects
■ retrieving packages from stores
■ testing stores for write protection
■ getting and setting store information
Procedures for manipulating other objects that reside on stores (such as soups,
store parts and virtual binary objects) are described in “Using” sections for each of
these objects; for detailed information, see “Using Soups” on page 11-32; “Using
Virtual Binary Objects” on page 12-8; and “Using Store Parts” on page 12-12.
Store Object Size Limits 11
The system imposes a hard upper limit of 64 KB on store object sizes for any kind
of store. SRAM-based stores impose a further limitation of 32 KB on block size.
Trying to create an entry larger than 32 KB causes the system to throw
|evt.ex.fr.store| exceptions. These limits apply to the encoded form the
data takes when written to a soup, which varies from the object’s size in the
NewtonScript heap.

[p. 11-30]
Referencing Stores 11
The GetStores global function returns an array of references to all currently
available stores. You can send the messages described in this section to any of the
store objects in this array.
local allStores := GetStores();
▲ WARNING
Do not modify the array that the GetStores
function returns. ▲
You can reference individual stores in the array by appending an array index value
to the GetStores call, as in the following code example:
local internalStore := GetStores()[0];
The first element of the array returned by the GetStores function is always the
internal store; however, the ordering of subsequent elements in this array cannot be
relied upon, as it may vary on different Newton devices.
IMPORTANT
Don’t call the GetStores function from your application’s
RemoveScript method, or you may find yourself looking at the
“Newton needs the card…” slip. You can avoid this situation by
using the IsValid store method to test the validity of a store
object before sending messages to it. ▲
Retrieving Packages From Stores 11
The GetPackages global function returns an array of packages currently available
to the system; this array contains packages that reside on any currently available store.
To determine the store on which a specified package resides, test the value of the
store slot in the package reference information frame associated with the
package. This frame is returned by the GetPkgRefInfo function.
To load a package procedurally, use either of the store methods
SuckPackageFromBinary or SuckPackageFromEndpoint. For more
information, see the descriptions of these methods in “Data Storage and Retrieval
Reference” (page 9-1) in Newton Programmer’s Reference.
Testing Stores for Write-Protection 11
The store methods CheckWriteProtect and IsReadOnly determine whether a
store is write-protected. The former throws an exception when it is passed a
reference to a write-protected store, while the latter simply returns the value nil

[p. 11-31]
for such stores. Do not use the global function IsReadOnly to test store objects;
use only the IsReadOnly store method for this purpose.
Getting or Setting the Default Store 11
The default store is that store designated by the user as the one on which new data
items are created. Normally, applications using union soups do not need to get or
set the default store. The system-supplied functions that accept union-soup
arguments handle the details of saving and retrieving soup data according to
preferences specified by the user.
If for some reason you need to get or set the default store yourself, you can utilize
the GetDefaultStore and SetDefaultStore global functions.
Note
Do not change the default store without
first notifying the user. ◆
Getting and Setting the Store Name 11
Normal NewtonScript applications rarely need to get or set store names. A store’s
name is the string that identifies the store in slips displayed to the user. The default
name for the internal store is “Internal” and a PCMCIA store is named “Card” by
default. The store methods GetName and SetName are used to get and set the
names of stores.
The following example uses the GetName method to obtain a string that is the
name of the internal store:
//returns the string "Internal"
GetStores()[0]:GetName();
Before attempting to set the store’s name or write any other data to it, you can use
the store methods IsReadOnly or CheckWriteProtect to determine whether
the store can be written.
▲ WARNING
Renaming a store renders invalid all aliases to entries residing on
that store. See “Using Entry Aliases” on page 12-7. ▲
Accessing the Store Information Frame 11
Each store may hold an optional information frame that applications can use to
save information associated with the store itself. Note that unless an application
stores data in this frame, it may not exist on every store.
The GetInfo and SetInfo store methods are intended for use by backup/restore
applications only; most applications need not use them at all. The GetInfo store

[p. 11-32]
method retrieves the value of a specified slot in the store information frame. Its
corollary, the SetInfo store method, writes the value of a specified slot in this frame.
Using Soups 11
This section discusses the functions and methods used to work with soup objects.
Individual entries in soups and union soups are manipulated by means of queries,
cursors, and entry functions, as described in subsequent sections of this chapter.
This section describes procedures for
■ creating soups and indexes
■ retrieving existing soups
■ indexing existing soups
■ reading and writing soup data
■ accessing information about the soup itself and the store on which it resides
■ removing soups
Naming Soups 11
When creating soups, you need to follow certain naming conventions in order to
avoid name collisions with other applications’ soups. Following these conventions
also makes your own soups more easily identifiable.
If your application creates only one soup, you can use your package name as the
name of its soup. Your package name is created by using a colon (:) to append
your package’s Extras Drawer name to your unique developer signature. For
example, if your developer signature is "myCompany" and you are creating a
package that appears in the Extras Drawer with the name "foo", concatenating
these two values produces the "foo:myCompany" package name.
If your application creates multiple soups, use another colon, followed by your
package name, as a suffix to a descriptive soup name. For example,
"soup1:foo:myCompany" and "soup2:foo:myCompany" would be
acceptable soup names unlikely to duplicate those used by other applications.
Normally, each soup appears under its own icon in the Extras Drawer. If your
application creates multiple soups, it is recommended that you group them under a
single Extras Drawer icon. For more information, see “About Icons and the Extras
Drawer” on page 19-38 in Chapter 19, “Built-in Applications and System Data.”
For additional information regarding naming conventions for your developer
signature and other items, see “Developer Signature Guidelines” on page 2-9 in
Chapter 2, “Getting Started.”

[p. 11-33]
Registering and Unregistering Soup Definitions 11
The RegUnionSoup global function registers a soup definition with the system
and returns a union soup object to which you can send messages. Once the soup
definition is registered, various union soup methods create the union’s member
soups as needed to save entries. A corollary function, UnRegUnionSoup,
unregisters a specified soup definition.
You can register a soup definition with the system any time before your application
needs to access the soup it defines. If your application is the only one using your
soup, you need only ensure that its definition is registered while the application is
actually open. Normally, code that registers soup definitions is provided by your
application part’s InstallScript function or your application base view’s
ViewSetupFormScript method. You need not be concerned with registering a
soup definition twice as long as you don’t register different soup definitions that
have the same name.
Code to unregister soup definitions is usually provided either by your application
base view’s ViewQuitScript method (to unregister when the application closes)
or your application part’s DeletionScript function (to unregister only when the
application is removed.) An application that allows the user to file or move data
items from the Extras Drawer should allow its soup definitions to remain registered
while the application is closed, unregistering them only when the application is
removed. For more information on manipulating soup entries from the Extras
Drawer, see “About Icons and the Extras Drawer” on page 19-38 in Chapter 19,
“Built-in Applications and System Data.”
Your application can also call the RegUnionSoup function to retrieve its own
union soups that already exist. If you call RegUnionSoup on a soup definition
that is already registered, this function replaces the currently registered soup
definition with the new one and returns the union soup named by the soup
definition passed as its argument; if that union soup does not exist, this method
uses the soup definition passed as its argument to create a new union soup that it
returns. Alternatively, you can call the GetUnionSoupAlways global function to
retrieve any extant union soup, not just those your application registers. For more
information, see “Retrieving Existing Soups” beginning on page 11-34.
To use the RegUnionSoup function, you might put code like the following
example in the ViewSetupFormScript method of your application’s base view:
local mySoupDef := {name: "mySoup:mySig",
userName: "My Soup",
ownerApp: '|MyApp:MySig|,
ownerAppName : "My Application",
userDescr: "This is the My Application soup.",

[p. 11-34]
indexes: [{structure: 'slot, path: 'aSlot,
type: 'string}]
};
// register soup or retrieve already-registered soup
local myUsoup := RegUnionSoup('|myApp:mySig|, mySoupDef);
You can unregister a soup definition whenever you no longer need to create the
soup it defines. If your application is the only one that uses your soup, you need
only ensure that its definition is registered while the application is actually open. If
other applications use your soup, you may wish to leave its definition registered
even after your application is closed or removed; however, most applications
unregister their soup definitions at one of these times, if only to make that much
more memory available to other applications.
The following code fragment illustrates the use of the UnRegUnionSoup function:
// unregister my soup def
UnRegUnionSoup (mySoupDef.Name, '|myApp:mySig|);
// don’t forget to set all unused references to nil
myUsoup := nil;
Retrieving Existing Soups 11
To retrieve your own union soups, you can use the RegUnionSoup function as
described in “Registering and Unregistering Soup Definitions” beginning on
page 11-33. Alternatively, you can call the GetUnionSoupAlways global
function to retrieve any union soup by name.
Use of the GetUnionSoupAlways global function is straightforward, as the
following example shows. Note that you can pass system-supplied constants to this
function to retrieve soups used by the system and the built-in applications. For
more information, see Chapter 19, “Built-in Applications and System Data.”
// retrieve "mySoup:mySig" union soup by name
local myUSoup := GetUnionSoupAlways("mySoup:mySig");
// retrieve soup used by built-in Names application
local names := GetUnionSoupAlways(ROM_CardFileSoupName);
Note that you can use the IsInstance utility function to determine whether a
specified soup is a union soup. Pass either of the symbols 'PlainSoup or
'UnionSoup as the value of the class parameter to this function, as shown in the
following code fragment.
IsInstance(mySoup, 'UnionSoup);

[p. 11-35]
Adding Entries to Soups 11
This section describes how to add a frame to a union soup or a specified member
soup in a union. For information on creating union soups, see “Registering and
Unregistering Soup Definitions” on page 11-33. For information on retrieving
union soups, see “Retrieving Existing Soups” on page 11-34.
You can use either of the AddToDefaultStoreXmit or AddToStoreXmit
methods to save frames as soup entries. Both of these methods create a single soup
in which to save the new entry when the appropriate member of the union is not
already present on the store. The AddToDefaultStoreXmit method adds its
entry to the member soup on the store specified by the user as the destination for
new entries. The AddToStoreXmit method allows you to specify according to
store the member soup to which it adds the new entry.
Methods that create soup entries—such as the AddToDefaultStoreXmit,
AddToStoreXmit, and AddXmit methods—destructively modify the frame
presented as their argument to transform it into a soup entry. Thus, any frame
passed to these methods must allow write access. If the original frame must remain
unmodified, pass a copy of it to these methods.
The following code fragment saves a frame in the default store member of the
myUsoup union by sending the AddToDefaultStoreXmit message to the
union soup object that the RegUnionSoup function returns:
// register soup def’n or get reference to already registered soup
local myUsoup := RegUnionSoup('|myApp:mySig|, mySoupDef);
// add the entry and transmit notification
local myEntry := myUSoup:AddToDefaultStoreXmit(
{aSlot:"my data"}, // frame to add to soup
'|myApp:mySig|); // app that changed soup
The following code fragment saves a frame in the internal store member of the
myUsoup union by sending the AddToStoreXmit message to the union soup
object that the GetUnionSoupAlways function returns:
// get pre-existing uSoup by name
local myUSoup := GetUnionSoupAlways("mySoup:mySig");
// add entry to member on internal store and transmit notification
local myEntry := myUSoup:AddToStoreXmit(
{aSlot:"my data"}, // frame to add to soup
(GetStores()[0]), // add to member on internal store
'|myApp:mySig|); // app that changed soup

[p. 11-36]
After creating the new soup entry, these methods transmit a soup change
notification message. To suppress the soup change notification message that -Xmit
functions and methods transmit, pass nil as the value of their changeSym
argument. For more information, see “Using Soup Change Notification” beginning
on page 11-63; also see the descriptions of the AddToDefaultStoreXmit and
AddToStoreXmit methods in “Soup Functions and Methods” (page 9-35) in
Newton Programmer’s Reference.
Normally the member soups in a union are created automatically by the system as
needed to save frames as soup entries. If you need to force the creation of a union
soup member on a specified store without adding an entry to the new member soup,
use the GetMember union soup method to do so. For more information, see the
description of this method in “Soup Functions and Methods” (page 9-35) in
Newton Programmer’s Reference.
Adding an Index to an Existing Soup 11
Normally, applications create an index for each slot or set of slots on which a soup
may be searched frequently. Although the soup’s indexes are usually created along
with the soup itself, you may occasionally need to use the AddIndexXmit method
to add an index to an already existing soup and transmit a soup change notification
message. Indexes must be added individually—you can’t pass arrays of index specs
to the AddIndexXmit method.
▲ WARNING
You cannot query a union soup on an index that is not present in
all its member soups. Sending the AddIndexXmit message to a
union soup adds the specified index to all soups currently
available to the union; however, any soup introduced to the union
subsequently has only its original complement of indexes, which
may not include the index this method added. Similarly, any
member soup created by the system has only the indexes specified
by its soup definition, which may not include the index this
method added. ▲
The following code fragment adds an index to the "mySoup:myApp" union soup,
enabling queries to search for integer data in that soup’s mySlot slot:
// get my union soup
local myUSoup := GetUnionSoupAlways("mySoup:mySig");
// add a new single-slot index on the'mySlot slot
local myISpec := {structure:'slot, path:'mySlot, type:'int};
local myUSoup:AddIndexXmit(myISpec,'|myApp:mySig|);

[p. 11-37]
▲ WARNING
Each soup has only one tags index; if you add a tags index to a
soup that already has one, it replaces the original tags index. For
more information, see the description of the AddIndexXmit
method (page 9-42) in Newton Programmer’s Reference. ▲
Removing Soups 11
When the user scrubs your application’s icon in the Extras Drawer, the system
sends a DeletionScript message to your application. The DeletionScript
function is an optional function that you supply in your application’s form part.
This function accepts no arguments. You can remove your application’s soups from
within this function by invoking the RemoveFromStoreXmit soup method. The
RemoveFromStoreXmit method is defined only for single soups; in other words,
you must remove each member of a union soup separately.
For more information on the DeletionScript method, see the Newton Toolkit
User’s Guide. See also “RemoveFromStoreXmit” (page 9-47) in Newton
Programmer’s Reference.
Do not delete soups from within your application’s viewQuitScript method—
user data needs to be preserved until the next time the application is run. For
similar reasons, do not remove soups from within your application’s
RemoveScript method. This method does not distinguish between removing
software permanently (scrubbing its icon in the Extras Drawer) and removing
software temporarily (ejecting the PCMCIA card.)
Using Built-in Soups 11
The soup-based data storage model makes it easy for applications to reuse existing
system-supplied soups for their own needs and to share their own soups with other
applications. Refer to Chapter 19, “Built-in Applications and System Data,” to see
descriptions of the soups used by the applications built into the Newton ROM. You
can also use these descriptions as a model for documenting the structure of your
application’s shared soups.
Making Changes to Other Applications’ Soups 11
You should avoid changing other applications’ soups if at all possible. If you must
make changes to another application’s soup, be sure to respect the format of that
soup as documented by its creator. When possible, confine your changes to a single
slot that you create in any soup entry you modify.
When naming slots you add to other applications’ soups, exercise the same caution
you would in naming soups themselves—use your application name and developer
signature in the slot name to avoid name-space conflicts.

[p. 11-38]
This approach provides the following benefits:
■ It prevents your application from inadvertently damaging another
application’s data.
■ It helps your application avoid name conflicts with other applications’ slots.
■ It prevents soups from becoming cluttered with excessive numbers of entries.
■ It facilitates removal of your application’s data.
Note that when you makes changes to other applications’ soups you should
transmit notification of the changes by means of the mechanism described in
“Using Soup Change Notification” beginning on page 11-63.
Adding Tags to an Existing Soup 11
You can add tags only to a soup that has a tags index. To add new tags to a soup
that already has a tags index, simply add to the soup an entry that uses the new
tags—the tags index is updated automatically to include the new tags.
Adding a tags index to an existing soup is like adding any other kind of index:
simply pass the appropriate index spec to the soup’s AddIndexXmit method.
Remember, however, that the system allows only one tags index per soup. If you try
to add another tags index to that soup, you’ll replace the original tags index. It’s
quite easy to add new tags to a soup that already has a tags index, so you’ll rarely
need to replace a soup’s tags index.
Using Queries 11
To retrieve soup entries, you need to query a soup or union soup object by sending
the Query message to it. The Query method accepts a query specification frame,
or query spec, as its argument. The query spec specifies the characteristics that
soup entries must have in order to be included in the query result.
Note
For instructional purposes, this section describes each item that
may appear in a query specification separately. Normally, a single
query spec defines multiple criteria that soup entries must meet to
be included in the results of the query; for example, you can
create a single query spec that specifies tests of index key values,
string values, and tags. ◆
This section describes how to perform various queries to retrieve soup data. It
includes examples of
■ simple queries on index values, tags, or text
■ the use of ascending and descending indexes

[p. 11-39]
■ the use of internationalized sorting order
■ queries on multiple-slot indexes
Querying Multiple Soups 11
Soups having the same name can be associated logically by a union soup object. To
retrieve entries from all the available soups in a union, just send the Query
message to the union soup object.
You must query differently named soups separately, however. For example, before
scheduling a meeting, you might send the Query message to the
ROM_CardfileSoup soup for information regarding its participants, and send
another Query message to the ROM_CalendarSoupName soup to determine
whether you have conflicting appointments at the proposed meeting time.
Entry aliases provide a handy way to save references to soup entries. You can use
entry aliases to reference entries from different soups more easily. For more
information, see “Using Entry Aliases” on page 12-7.
Querying on Single-Slot Indexes 11
This section provides code examples illustrating a variety of queries on single-slot
indexes. For more information on indexes, see “Introduction to Data Storage
Objects” on page 11-2 and “Indexes” on page 11-8.
The following code fragment presents an example of the simplest kind of index
query—it returns all entries in the soup:
local myUSoup := GetUnionSoupAlways("mySoup:mySig");
local allEntriesCursor := myUSoup:Query(nil);
When nil is passed as the query spec, as in the example above, the query result
potentially includes all entries in the soup. The cursor generated by such a query
returns entries in roughly the same order that they were added to the soup;
however, this sorting order is not guaranteed because the system recycles the values
it uses to identify entries internally. The only way to guarantee that entries are
sorted in the order they were added to a soup is to index them on your own time
stamp slot.
Most situations will require that you query for a subset of a soup’s entries, rather
than for all of its entries. That is, you’ll want to include or exclude entries
according to criteria you define. For example, you might want to find only entries
that have a certain slot, or entries in which the value of a specified slot falls within
a certain range. The next several examples illustrate the use of single-slot index
queries for these kinds of operations.
To find all entries that have a particular slot, specify a path to that slot as the query
spec’s indexPath value. Note that in order to query on the presence of a

[p. 11-40]
particular slot, the soup must be indexed on that slot. For example, the following
example of a query returns a cursor to all soup entries that have a name slot. The
cursor sorts the entries according to the value of this slot. As first returned by the
query, the cursor points to the first entry in index order.
// mySoup is a valid soup indexed on the 'name slot
nameCursor:= mySoup:Query({indexPath:'name});
You can also use the cursor method GoToKey to go directly to the first entry
holding a specified name or value in an indexed slot. For examples of the use of
this method, see “Moving the Cursor” beginning on page 11-55.
Using beginKey and endKey values to limit your search can improve query
performance significantly. The following example is an index query that uses
a beginKey value and an endKey value to return entries for which
(11 ≥ entry.number ≤ 27 ).
// mySoup is indexed on the 'number slot
local numCursor := mySoup:Query({indexPath: 'number,
beginKey: 11,
endKey: 27});
The index on the number slot potentially includes all entries that have a number
slot. The index sorts entries on their index key values; unless otherwise specified,
the default index order is ascending. Thus, the query can use a beginKey value of
11 to skip over entries holding a value less than 11 in the number slot. The test
can be concluded quickly by specifying a maximum value beyond which the cursor
generated by this query does not proceed. In this case, the endKey value specifies
that the query result does not include entries having values greater than 27 in the
number slot. When multiple entries hold a specified endrange value, all of them
are included in the result of a query that specifies that endrange value; for example,
if multiple entries in the mySoup soup hold the value 27 in their number slot, the
previous example includes all of these entries in its result.
The beginKey specification evaluates to a value that occupies a unique position in
the sorted index data for the soup. If no entry is associated with this value, the
cursor is positioned at the next valid entry in index order. For example, if the mySoup
soup in the previous code fragment does not contain an entry having a number slot
that holds the value 11, the next valid entry in index order is the first entry in the
range over which the cursor iterates.
Similarly, the endKey specification evaluates to a value that occupies a unique
position in the sorted index data for the soup. If no entry is associated with this
value, the cursor stops on the first valid entry in index order before the endKey
value. For example, if the mySoup soup in the previous code fragment does not
contain an entry having a number slot that holds the value 27, the last valid entry

[p. 11-41]
at or before the position that would be occupied by 27 in the index is the last entry
in the range over which the cursor iterates.
To conduct the same query while excluding the endrange values, specify a
beginExclKey value instead of a beginKey value, and specify an endExclKey
value instead of an endKey value, as shown in the following code fragment:
// mySoup is indexed on the 'number slot
// return entries for which (11 > entry.number < 27 )
local numCursor := mySoup:Query({indexPath: 'number,
beginExclKey: 11,
endExclKey: 27});
Note that a query spec cannot include both the inclusive and exclusive forms of the
same endrange selector; for example, you cannot specify beginKey and a
beginExclKey values in the same query spec. However, you can specify, for
example, a beginKey value and an endExclKey value in the same query spec.
Because the index sorts entries according to key values, a beginKey on a soup
indexed in descending key order may appear to act like an endKey on a soup
indexed in ascending order, and vice versa. For more information, see “Queries on
Descending Indexes” beginning on page 11-46.
Another way to find all entries having a particular value in a specified slot is to use
an indexValidTest method, which can test any index key value without reading
its corresponding entry into the NewtonScript heap. The system passes index key
values to this function as the cursor moves. Your indexValidTest must return a
non-nil value if the entry associated with the key value should be included in the
query result. For example, you could use an indexValidTest method to select
entries that hold even-number values in a specified slot, as shown in the following
code fragment:
// mySoup indexed on 'number slot
// select entries having a 'number slot that holds
// an even value between 19 and 58
local myCursor :=
mySoup:Query({ beginKey: 19, endExclKey: 58,
indexValidTest: func (key)
(key MOD 2 = 0)});
A less-preferred way to test entries is to provide a validTest function to test
entries individually. The use of a validTest increases the memory requirements
of the search because the system must read soup entries into the NewtonScript heap
in order to pass them to the validTest function. Whenever possible, you should
avoid using validTest methods in favor of using indexValidTest methods.
Generally, you need not use a validTest method unless you must read the
entry’s data to determine whether to include it in the query result.

[p. 11-42]
The query passes the entire entry to the validTest method, rather than just the
value of the indexed slot. The next code example reads the entry’s aSlot and
otherSlot slots in order to compare their values:
// select entries for which aSlot > otherSlot
local myCursor :=
mySoup:Query({endKey: aKeyValue,
validTest: func (entry)
begin
entry.aSlot > entry.otherSlot
end});
Querying for Tags 11
In order to select soup entries according to their associated tag values, you need to
include a tags query spec frame in the tagSpec slot of the query specification
frame passed to the Query method. In addition to specifying one or more tags used
to select entries, the tags query spec can specify set operators such as not, any,
equal, and all to create complex filters based on tag values. For a complete
description of the tags query spec frame, see “Tags Query Specification Frame”
(page 9-13) in Newton Programmer’s Reference.
You cannot query for tags on a soup that does not have a tags index. This index is
usually specified by your soup definition and created along with the soup, but it can
be added to an existing soup if necessary. Note that each soup or union soup has
only one tags index; if you add a tags index to a soup that already has one, it
replaces the original tags index. For more information, see “Tags Index
Specification Frame” (page 9-8) in Newton Programmer’s Reference.
The next several examples presume that the mySoup soup has a tags index on the
labels slot. Note that queries need not specify the path to the slot from which tag
values are extracted—in this case, the labels slot—because each soup has only
one tags index and its index path is specified when the tags index is created.
However, because a soup or union soup is allowed to have multiple soup indexes,
queries must specify a path to the indexed slot; hence, these examples also presume
that the mySoup soup has a soup index on the name slot.
The presence of any tag specified by the any set operator is sufficient to include its
entry in the results of the query that uses this operator. For example, the following
query selects entries having either the symbol 'flower or 'tall in the labels
slot. Entries not marked with at least one of these symbols are not included in the
query result.
local myCurs := mySoup:Query({indexPath:'name,
tagSpec: {any:['tall, 'flower]}});
The equal set operator specifies a set of tags an entry must match exactly to be
included in the query result. The query in the following example uses the equal

[p. 11-43]
set operator to select entries marked with only the 'flower and 'tall tags; this
query does not select entries missing either tag, nor does it select entries marked
with additional tags:
local myCurs := mySoup:Query({indexPath:'name,
tagSpec: {equal: ['tall, 'flower]}});
Like the equal set operator, the all set operator specifies a set of tags that entries
must have to be selected; however, the all set operator does not exclude entries
marked with additional tags. For example, the query in the following example uses
the all set operator to select entries marked with both the 'flower and 'tall
tags. This query excludes entries missing either of these tags but includes entries
marked with a superset of the 'flower and 'tall tags:
local myCurs := mySoup:Query({indexPath:'name,
tagSpec: {all: ['tall, 'flower]}});
The presence of any tag specified by the none set operator is sufficient to exclude
that entry from the query result. For example, the following query matches entries
having both of the tags 'flower and 'tall but excludes any entry marked with
the 'thorns tag:
local myCurs := mySoup:Query({indexPath:'name,
tagSpec: {all:['flower, 'tall],
none:['thorns]}});
The following exceptions may be thrown when attempting to query using a tag
spec. If the soup does not have a tags index, a “no tags” exception
|evt.ex.fr.store| -48027 is thrown. If the tag spec passed as an argument to
the Query method has none of the slots equal, any, all, or none, an “invalid
tag spec” exception |evt.ex.fr.store| -48028 is thrown.
Querying for Text 11
This section describes how to select entries according to the presence of one or
more strings in any slot. The current system allows you to search entries for string
beginnings, entire strings, or substrings of larger strings.
To select entries according to the presence of one or more specified string
beginnings, add to your query spec a words slot containing an array of string
beginnings to be matched. For example, the following code fragment illustrates a
query that returns entries having strings beginning with "bob":
// find words beginning with "bob"
local myCurs := mySoup:Query({words: ["bob"]});

[p. 11-44]
This query finds entries containing the words "Bob", "Bobby", and so forth, but
not words such as "JoeBob". Text queries are not case sensitive—even though the
original query spec is all lower case, this query finds entries such as "Bob" or "BOB".
Because the words slot contains an array, it can be used to search for multiple
string beginnings. For example, the following code fragment returns entries that
contain both of the string beginnings "Bob" and "Apple". Thus, an entry
containing the strings "Bobby" and "Applegate" would be included in the
results of the search, but an entry missing either of the word beginnings "Bob" or
"Apple" is not included.
// find entries holding "bob" and "apple" word beginnings
// won’t find entries having only one of these beginnings
local myCurs := mySoup:Query({words: ["bob", "apple"]});
Because each element in the array is a string, each “word” to be matched can
actually contain multiple words and punctuation. For example, the following code
fragment returns entries that contain both of the string beginnings "Bob" and
"Apple Computer, Inc.":
// find word beginnings "bob" and "Apple Computer, Inc."
local myCursor := mySoup:Query({words: ["bob",
"Apple Computer, Inc."]});
Note
The more unique the search string is, the more quickly a words
search proceeds. Thus, words queries are slow for search words
that have only one or two characters in them. ◆
To search for entire strings, rather than string beginnings, the query spec must
include an entireWords slot that holds the value true, as shown in the
following code fragment:
// return entries holding entire words "bob" and "Apple Computer"
local myCursor := mySoup:Query({words: ["bob", "Apple Computer"],
entireWords: true });
This query returns entries that contain both of the strings "Bob" and "Apple
Computer". Because the entireWords slot holds the value true, this query
does not match strings such as "Apple Computer, Inc." or "Bobby".
Entries containing only one of the specified words are not included in the results of
the search.
To conduct a text search that is not constrained by word boundaries, add to your
query spec a text slot containing a single string to be matched. For example, the

[p. 11-45]
following code fragment illustrates a query that returns entries having strings that
contain the substring "Bob":
// find strings containing the substring "Bob"
local myCursor := mySoup:Query({text: "bob"});
This query finds entries containing words such as "JoeBob", as well as those
containing words such as "bob" and "Bobby".
Internationalized Sorting Order for Text Queries 11
Indexes are not normally sensitive to case, diacritical marks, or ligatures in string
values; however, index and query specifications can request this behavior
specifically. When internationalized index ordering is used, uppercase letters sort
first, followed by lowercase letters, diacritical marks, and ligatures. Thus, the letter
A sorts before the letter a, which sorts before the letter å, which sorts before the
letter á, which sorts before the ligature æ.
To index string values in internationalized order, include an optional sortID slot
holding the value 1 in the index specification frame used to build a soup’s index. A
cursor subsequently generated against that soup returns entries holding the
following strings in the order listed here:
"AA", "aa", "åå", "EE", "ÉÉ", "ee"
This internationalized indexing order is available only for indexes on string values.
When the sortID slot is missing from the index spec or this slot’s value is nil,
the index generated is not sensitive to case, diacritics, or ligatures; in other words,
the index may not necessarily sort "AA" before "aa", and so on.
If an index has internationalized ordering, find operations performed by cursors
generated against that index can be made sensitive to case and diacritics. To request
this behavior, include a non-nil secOrder slot in the query spec passed to the
Query method of an internationally-indexed soup.
The value of the secOrder slot affects the use of the beginKey, beginExclKey,
endKey, and endExclKey slots, as well as the GoToKey cursor method. For
example, sending the GoToKey("åå") message to the cursor generated by this
query returns the first entry found at or after the "åå" index value but does not
return entries holding values that vary in case, diacritics, and so on.
When the secOrder slot is missing or holds the value nil, find operations
carried out by cursor methods such as GoToKey ignore case and diacritics; that is,
they may return entries holding case and diacritic variations on the requested value.
For example, sending the myCursor:GoToKey("åå") message returns the first
entry found that holds any of the "AA", "aa", or "åå" values. However, the
cursor generated by this query still uses the sorting order provided by the

[p. 11-46]
internationalized index: cursor methods such as Next and Prev return entries in
the internationally-indexed order.
Queries on Descending Indexes 11
Even though queries and cursors based on descending order indexes work just like
normal queries and cursors, their behavior can seem confusing if you forget that it
is a function of index order. It is always helpful to remember the following points
when working with queries and cursors—especially when using descending indexes:
■ The “beginning” and “end” of a range of index values is a function of index
key order.
■ The cursor navigates entries in index key order.
This section provides examples of the behavior of cursors that use descending
indexes. These examples are based on a soup containing the entries shown in the
following code fragment; although this example uses string values, any kind of
index key value may be sorted in descending order.
{data: "able", …};
{data: "axe", …};
{data: "name", …};
{data: "noun", …};
Soup indexes normally sort string data in ascending alphabetical order; for example,
"able", "axe", "name", "noun". A descending index sorts the same data in
reverse alphabetical order; for example, "noun", "name", "axe", "able".
Figure 11-6 depicts the reversed ordering that a descending index provides, with
examples of cursor behavior that is a function of index ordering.
Figure 11-6 Cursor operations on descending index
Descending key order
cursor:Reset(); cursor:GoToKey("az"); cursor:GoToKey("a");
Valid subrange
Z "noun" "name" "az" "axe" "able" A

[p. 11-47]
Sending the Reset message to the cursor positions it at the first valid entry in
index order. In this case, the first entry is "noun" because the entries are sorted in
descending alphabetical order.
The GoToKey cursor method steps through the set of valid entries in index order
until it finds the first entry having a specified key value. If the specified key value is
not found, this method returns the next valid entry found after the specified index
position. Thus, sending the GotoKey("az") message to this cursor returns the
value "axe" because it’s the first valid entry that appears in the index after the
unoccupied "az" position.
Sending the GotoKey("a") message to this cursor returns the value nil because
this message positions the cursor beyond the end of the range of valid entries
defined by the query that generated the cursor.
Figure 11-7 illustrates that specifying a beginExclKey value of "b" excludes
from consideration every entry beginning with a letter that comes after "b" in the
reverse alphabet; that is, this beginExclKey value causes the valid range of
entries to include only entries beginning with "a". As a result, sending the
GotoKey("n") message causes this cursor to return the value "axe" because it
is the first valid entry appearing in the index after the "n" position.
Note
The sort order for symbol-based indexes is the ASCII order of the
symbol’s lexical form. This sorting behavior is made available in
NewtonScript by the SymbolCompareLex global function. ◆
Figure 11-7 Specifying ends of a descending index
Querying on Multiple-Slot Indexes 11
Before reading this section, you should understand the contents of “Querying on
Single-Slot Indexes” beginning on page 11-39.
Descending key order
beginExclKey cursor:GoToKey("n");
Valid subrange
Z "noun" "name" N B "axe" "able" A

[p. 11-48]
A multiple-slot query can be performed only on a soup that has a multiple-slot
index generated against the same set of keys in the same order as the query spec.
For information on creating an index, see “Registering and Unregistering Soup
Definitions” beginning on page 11-33 and “Adding an Index to an Existing Soup”
beginning on page 11-36. For a description of the data structure that defines a
multiple-slot index, see “Multiple-Slot Index Specification Frame” (page 9-6) in
Newton Programmer’s Reference.
In a general sense, queries on multiple-slot indexes are specified like queries on
single-slot indexes and behave the same way. The “differences” you’ll encounter
are usually the result of misunderstanding how multiple index keys are used to sort
and select indexed entries.
For purposes of discussion, assume that you have a soup containing the entries in
the following code fragment, and that you want to sort these entries alphabetically
by last name and then by first name:
// entries used for all examples in this section
{last: "Perry", first: "Bruce", num: 1}
{last: "Perry", first: "Ralph", num: 2}
{last: "Perry", first: "Barbara", num: 3}
{last: "Perry", first: "John", num: 4}
{last: "Bates", first: "Carol", num: 5}
{last: "Perry", first: "Daphne", num: 7}
A single-slot index sorts entries according to the value held in a single slot that you
specify when the index is created. In contrast, a multiple-slot index may consider
the values of multiple slots when sorting entries. It’s important to understand that
either kind of index imposes only one sort order on the indexed data, regardless of
the number of slots examined to arrive at that order. A query on index values
evaluates its associated entries in this order, and the cursor generated by this query
iterates over its entries in this order, as well.
The first example illustrates how the entries in the example data could be sorted by
a single-slot index. For purposes of discussion, assume that these entries are
indexed on the value that each holds in its last slot, as specified by the single-slot
index spec in the following code fragment:
// single-slot index on string data from 'last slot
{structure:'slot, path: 'last, type:'string}
Sorting the entries according to the value each holds in its last slot isn’t very
useful because all of the entries except one hold an identical value in this slot.
Unfortunately, sorting the entries on the value of another slot does not produce a
useful ordering, either: an index on any other single slot sorts the "Bates" entry
in the midst of all the "Perry" entries.

[p. 11-49]
A multiple-slot index solves this problem by sorting entries according to multiple
key values. The key values are extracted from up to six index paths specified by the
path array of the index specification frame. For example, the following code
fragment specifies a multiple-slot index that sorts entries according to the values
each holds in its 'last, 'first, and 'num slots:
// multiple-slot index on data from three slots
myMultiSlotSpec :=
{structure:'multiSlot,
path: ['last,'first,'num],
type: ['string, 'string, 'int }
The first key in the path array is called the primary key; subsequent lower-order
keys, if they are present, are the secondary key, tertiary key, and so on, up to a total
of six keys per array.
The primary key specifies a minimum criterion for inclusion in the index and
provides a value used to sort the indexed entries initially. In the example, only
entries having a last slot are indexed, and the value of the last slot is used to
impose an initial ordering on the indexed entries. Thus, the multiple-slot index in
the previous example sorts the "Bates" entry before all of the "Perry" entries.
The secondary key, if it is present, is used to sort entries having identical primary
keys. In the previous example, the multiple-slot index imposes a secondary
ordering on all "Perry" entries, according to the value each holds in its first
slot. Similarly, the tertiary key, if present, is used to sort further any entries having
identical secondary key values. Because none of the entries in the example have
identical secondary key values (none of the first slots hold identical values), the
value of each entry’s num slot has no effect on how the index sorts the entries.
Thus, the multiple-slot index shown previously sorts the set of sample entries in the
following order:
{last: "Bates", first: "Carol", num: 5}
{last: "Perry", first: "Barbara", num: 3}
{last: "Perry", first: "Bruce", num: 1}
{last: "Perry", first: "Daphne", num: 7}
{last: "Perry", first: "John", num: 4}
{last: "Perry", first: "Ralph", num: 2}
Now that you’re familiar with the manner in which multiple-slot indexes sort entries,
let’s look at the way the Query method uses a multiple-slot index to select entries.
Missing slots in a multiple-slot query spec are treated as nil values, just as they
are when querying on single-slot indexes. For example, if the query spec is missing
an endKey slot, the upper end of the range of entries examined by the query is
unbounded, just as it would be for a query on a single-slot index.

[p. 11-50]
Instead of using single values for the indexPath, beginKey, beginExclKey,
endKey, and endExclKey slots in the query spec, the Query method accepts
arrays of keys or values as these arguments when it works with a soup having a
multiple-slot index. The first key in the array is the primary key; subsequent lowerorder keys, if they are present, are the secondary key, tertiary key, and so on, up to
a total of six keys per array.
To get a better idea of how queries evaluate multiple-slot key selectors, consider
how the beginKey value in the following code fragment would work with the
example data:
myQSpec := {indexPath: ['last,'first,'num],
beginKey:["Perry","Bruce",5]}
Querying the example data using this specification returns a cursor that initially
references the following entry:
{last: "Perry", first: "Daphne", num: 7}
First, the query finds the primary key value of "Perry" in the index, skipping
over the "Bates" entry in the process of doing so. Next, the query searches for an
index value identical to the secondary key "Bruce", skipping over the
"Barbara" entry in the process of doing so. Finally, the query searches for an
index value identical to the tertiary key value 5. Because an entry having this value
is not found, the cursor is positioned on the next valid entry in index order, which
has the tertiary key value 7.
When specifying strings as bounding values for queries, don’t forget that the
beginKey, beginExclKey, endKey, and endExclKey slots in a query spec
specify identical matches only. For example, the key value "P" is not identical to
the key value "Perry".
When an identical index value cannot be found for a key specification, subordinate
key values have no effect. For example, if the primary key value is not matched, the
secondary and tertiary key values have no effect.
To demonstrate these points, imagine that you wrote the query spec in the previous
example a bit differently. Instead of specifying a value of "Perry" for the primary
element in the beginKey array, assume you specified a value of "P". This change
would make the query spec look like the following code fragment:
myQSpec := {indexPath: ['last,'first,'num],
beginKey:["P","Bruce",5]}
Querying our example data using this specification returns a cursor that initially
references the following entry:
{last: "Perry", first: "Barbara", num: 3}

[p. 11-51]
This time around, the query again skips over the "Bates" entry in the process of
positioning the cursor at index value "P". However, because no entry holds a
primary index key value of "P", the cursor stops at the next valid entry in index
order. Further, because an identical index value was not found for the primary key
specification, the secondary and tertiary key selectors have no effect at all. Thus
the cursor stops on the first index value found after the position that
["P","Bruce",5] would occupy if it were present in the index data.
When an element of an array in a query spec is missing or nil, the Query method
does not test subordinate key values specified by the array. For example, the
presence of the nil value in the endKey specification {endKey : ["bob",
nil, 55]} makes it equivalent to the {endKey : ["bob"]} specification.
One result of this behavior is that it is impossible to make a query ignore higherorder sort keys while still testing on lower-order keys. For example, it is meaningless
to specify a value such as [nil, validKey, …] for the beginKey, beginExclKey,
endKey, or endExclKey slot in a query spec—the nil-value primary element
specifies that the query is to ignore subsequent elements of the array.
If you want to be able to ignore key specifiers in a query spec selectively, you need
to define for your entries a default “nil-equivalent” value that does have a position
in index order. For example, you could use the empty string ("") for string key
values, either of the values 0 or MININT for integer key values, and the null
symbol ('||) for symbolic key values.
Further, the presence of a nil-value index key in an entry suppresses the
evaluation of lower-order keys in that entry for sorting in the multiple-slot index.
For example, the entries in the following code fragment sort to the same position in
the multiple-slot index because as soon as the system encounters the nil key value
in each entry’s secondary slot, it does not attempt to sort that entry any further:
{primary: "foo", secondary: nil, tertiary: "bar"}
{primary: "foo", secondary: nil, tertiary: "qux"}
Querying explicitly for nil key values (nil-value slots) is not supported. Your
entries’ indexed slots must hold non-nil values to participate in queries.
For cursors generated against multiple-slot indexes, the cursor method GoToKey
accepts arrays of keys as its argument. You can use this method to experiment with
multiple-slot key specifications.
Similarly, for queries on multiple-slot indexes, the input passed to the
indexValidTest function is an array of key values, with the first key in the
array being the primary key, followed by any subordinate key values held by the
entry being tested.

[p. 11-52]
▲ WARNING
Index keys are limited to a total of 39 unicode characters (80
bytes, 2 of which are used internally) per soup entry. Keys that
exceed this limit may be truncated when passed to an
indexValidTest function. This 80-byte limit applies to the
entire key space allocated for an entry, not for individual keys. As
a result, subordinate keys in multiple-slot indexes may be
truncated or missing when the total key size for the entry is
greater than 80 bytes. For more information, see the description of
the indexValidTest function in “Query Specification Frame”
(page 9-9) in Newton Programmer’s Reference. See also the
description of the MakeKey method (page 9-45) in Newton
Programmer’s Reference. ▲
Limitations of Index Keys 11
Under the following conditions, a string may not match its index key exactly:
■ Keys of type 'string are truncated after 39 unicode characters.
■ Ink data is stripped from 'string keys.
■ Subkeys in multiple-slot indexes may be truncated or missing when the total key
size is greater than 80 bytes.
You can use the MakeKey function to determine precisely the index key that the
system generates for a particular string. The interface to this function looks like the
following code fragment:
soup:MakeKey(string, indexPath)
The following examples presume that mySoup is a valid soup (not a union soup)
having the multiple-slot index specified by the following code fragment:
myMultiSlotIndexSpec := {structure: ' multislot,
path: ['name.first,
'cardType,
'name.last],
type : ['string, 'int, 'string]};
Each of the soup’s entries has a name slot and a cardType slot. The name slot
holds a frame containing the slots first and last, which contain string data. The
cardType slot holds integer data.
The first example illustrates the truncation of string keys longer than 39 characters.
Evaluating the following code fragment in the Inspector

[p. 11-53]
mySoup:MakeKey(["12345678901234567890", 3,
"ABCDEFGHIJKLMNOPQRSTUVWXYZ"],
['name.first, 'cardType, 'name.last] )
returns the key value
["12345678901234567890", 3, "ABCDEFGHIJKLMNO"]
The next example illustrates the truncation of subkeys when the total key size is
greater than 80 bytes. In this example, the first string in the string array is so long
that it uses up the entire 80 bytes allocated for the key, with the result that the first
string is truncated and the remaining key values are nil. Evaluating the following
code fragment in the Inspector
mySoup:MakeKey(["12345678901234567890abcdefghijjlmnopqrstuvwxyz",
3, "ABCDEFGHIJKLMNOPQRSTUVWXYZ12345678901234567890"],
['name.first, 'cardType, 'name.last] )
returns the key value
["12345678901234567890abcdefghijjlmnopqr", NIL, NIL]
Missing elements in the string array are treated as nil values. For example, the
following code fragment is missing the second two elements of the string array:
mySoup:MakeKey(["12345678901234567890],
['name.first, 'cardType, 'name.last] )
Evaluating this code fragment in the Inspector returns the key value
["12345678901234567890", NIL, NIL]
On the other hand, missing index paths cause this method to throw an exception. If
one of the index paths in a multiple-slot index is missing from the array passed as
the value of the indexPath parameter, the MakeKey method throws a “soup index
does not exist” evt.ex.fr.store -48013 exception.
Using Cursors 11
This section discusses the functions and methods used to work with cursor objects
returned by the Query method of soups or union soups. Individual entries in soups
and union soups are manipulated by the entry functions described in the section
“Using Entries,” later in this chapter. This section describes
■ getting the cursor
■ testing validity of the cursor
■ getting the currently referenced soup entry from the cursor
■ moving the cursor

[p. 11-54]
■ getting the number of entries in cursor data
■ getting an index key from the cursor
■ copying the cursor
Getting a Cursor 11
Cursor objects are returned by the Query method. For more information, see
“Using Queries” beginning on page 11-38.
Testing Validity of the Cursor 11
When a storage card is inserted or a soup is created, union soups include new soups
in the union automatically as is appropriate. A cursor on a union soup may not be
able to include a new soup when the new soup’s indexes do not match those present
for the other soups in the union. In particular, this situation can occur when
■ The new soup does not have the index specified in the indexPath of the query
spec used to generate the cursor.
■ The query spec used to generate the cursor included a tagSpec and the new
soup does not have the correct tags index.
In such cases, the cursor becomes invalid. An invalid cursor returns nil when sent
messages such as Next, Prev, Entry, and so on. Note that a valid cursor returns
nil when it receives a message that positions it outside of the range of valid
entries. (For an example, see the text accompanying Figure 11-6 on page 11-46.)
You can test the cursor’s validity by invoking the Status cursor method. This
method returns the 'valid symbol for cursors that are valid and returns the
'missingIndex symbol when a soup referenced by the cursor is missing an
index. Your application needs to call this method when it receives either of the
'soupEnters or 'soupCreated soup change notification messages. If the
Status method does not return the 'valid symbol, the application must correct
the situation and recreate the cursor.
For a detailed description of the Status cursor method, see the section “Query
and Cursor Methods” (page 9-60) in Newton Programmer’s Reference. For a
discussion of soup change notification messages, see the section “Callback
Functions for Soup Change Notification” (page 9-14) in Newton Programmer’s
Reference.
Getting the Entry Currently Referenced by the Cursor 11
To obtain the entry currently referenced by the cursor, send the Entry message to
the cursor, as shown in the following code fragment:
// assume myCursor is valid cursor returned from a query
local theEntry := myCursor:Entry();

[p. 11-55]
Moving the Cursor 11
This section describes various ways to position the cursor within the range of
entries it references.
Sometimes the following discussion refers to the “first” entry in a cursor. As you
know, the order imposed on cursor data is defined by the soup index used by the
query that generated the cursor. When you see mentions of the “first” entry in a
cursor, be aware that this phrasing really means “the first entry as defined by index
order (ascending or descending order).”
When first returned by a query, the cursor points to the first entry in the data set
that satisfies the query. Thus, to obtain the first entry in the data set referenced by a
newly created cursor, just send the Entry message to the cursor.
You can also position the cursor on the first entry in its data set by sending the
Reset message. The Reset method moves the cursor to the first valid entry in the
query result and returns that entry. For example:
local cursor := mySoup:Query(nil);
// move the cursor ahead a bit
local anEntry := cursor:Move(3);
// go back to first entry
local firstEntry := cursor:Reset();
Note that if the query spec includes a beginKey value, the Reset method returns
the first valid entry at or after the beginKey value in index order.
To obtain the last entry in the set of entries referenced by the cursor, send the
ResetToEnd cursor message, as shown in the following example:
local cursor := mySoup: Query({indexPath: 'name,
endKey: "ZZ"});
local lastCursorEntry := cursor:ResetToEnd();
Note that if the query spec includes an endKey value, the ResetToEnd method
positions the cursor on the last valid entry in index order at or before the specified
endKey value. For example, if you specify an endKey value of "Z" but the last
valid entry previous to that in index order has the key value "gardenia", the
entry associated with the "gardenia" key value is returned.
The cursor can be advanced to the next entry in index order or moved back to the
previous entry by the Next and Prev methods, respectively. After these methods
move the cursor, they return the current entry. If sending either of these messages
positions the cursor outside of the range of valid entries, it returns nil.

[p. 11-56]
You can use the Move method to move the cursor multiple positions. For example,
instead of coding incremental cursor movement as in the following example,
for i := 1 to 5 do myCursor:Next();
you can obtain faster results by using the Move method. The following code
fragment depicts a typical call to this method. After positioning the cursor, the
Move method returns the current entry.
// skip next four entries and return the fifth one or nil
local theEntry := myCursor:Move(5);
To move the cursor in large increments, it’s faster to use the GoTo and GoToKey
methods to position the cursor directly. You can use the GoToKey method to go
directly to the first indexed slot that has a particular value and return the entry
containing that slot, as shown in the following example:
// index spec for soup that generated myCursor
indxSpec: {structure: 'slot, path: 'name, type: 'string};
// go to the first entry that has
// the value "Nige" in the name slot
local theEntry := myCursor:GotoKey("Nige");
If the argument to the GoToKey method is not of the type specified by the soup’s
index spec, this method throws an exception. For example, the index spec in the
previous example specifies that the name slot holds string data. If you pass a
symbol to the GoToKey method, it signals an error because this soup’s index holds
string data:
// throws exception - arg doesn’t match index data type
myCursor:GotoKey('name);
Counting the Number of Entries in Cursor Data 11
Because the user can add or delete entries at any time, it’s difficult to determine
with absolute certainty the number of entries referenced by a cursor. With that in
mind, you can use the CountEntries cursor method to discover the number of
entries present in the set referenced by the cursor at the time the CountEntries
method executes.
To discover the number of entries in the entire soup, you can execute a very broad
query that includes all soup entries in the set referenced by the cursor and then
send a CountEntries message to that cursor. For example:
local allEntriesCursor := mySoup:Query(nil);
local numEntries := allEntriesCursor:CountEntries();

[p. 11-57]
Note that if the query used to generate the cursor specifies a beginKey value, the
CountEntries method starts counting at the first valid entry having an index key
value equal to or greater than the beginKey value. Similarly, if the query that
generated the cursor used an endKey value, the CountEntries method stops
counting at the last valid entry having an index key value equal to or less than the
endKey value.
Note that the use of the CountEntries method is somewhat time-consuming and
may increase your application’s heap space requirements; for performance reasons,
use this method only when necessary.
Getting the Current Entry’s Index Key 11
The EntryKey cursor method returns the index key data associated with the
current cursor entry without reading the entry into the NewtonScript heap. Note,
however, that under certain circumstances the value returned by this method does
not match the entry’s index key data exactly. For more information, see “Limitations
of Index Keys” on page 11-52.
Copying Cursors 11
You can clone a cursor to use for browsing soup entries without disturbing the
original cursor. Do not use the global functions Clone or DeepClone to clone
cursors. Instead, use the Clone method of the cursor to be copied, as shown in the
following code fragment:
local namesUSoup:= GetUnionSoupAlways(ROM_CardFileSoupName);
local namesCursor := namesUSoup:Query(nil);
local cursorCopy:= namesCursor:Clone();
Using Entries 11
This section discusses the functions and methods that work with soup entry objects
returned by cursors. This section describes
■ adding entries to soups
■ removing entries from soups
■ saving references to entries
■ modifying entries
■ replacing entries
■ sharing entry data
■ copying entry data
■ using the entry cache effectively

[p. 11-58]
Saving Frames as Soup Entries 11
To save a frame as a soup entry, pass the frame to either of the union soup methods
AddToDefaultStoreXmit or AddToStoreXmit, or pass it to the AddXmit
soup method. Each of these methods transforms the frame presented as its
argument into a soup entry, returns the entry, and transmits a change notification
message. The following code example illustrates the use of the
AddToDefaultStoreXmit method:
local myFrame := {text: "Some info", color: 'blue};
// assume mySoupDef is a valid soup definition
local myUSoup := RegUnionSoup(mySoupDef)
myUSoup:AddToDefaultStoreXmit(myFrame,'|MyApp:MySig|);
The new soup entry that these methods create consists of the frame presented to the
entry-creation method, along with copies of any data structures the frame
references, as well as copies of any data structures those structures reference, and
so on. Thus, you must be very cautious about making soup entries out of frames
that include references to other data structures. In general, this practice is to be
avoided—it can result in the creation of extremely large entries or entries missing
slots that were present in the original frame.
For example, the presence of a _parent slot in the frame presented as an
argument to these methods causes the whole _parent frame (and its parent, and
so on) to be stored in the resulting entry, potentially making it extremely large. An
alternative approach is to store a key symbol in the data and find the parent object
in a frame of templates at run time.
Do not include _proto slots in frames presented to methods that create soup
entries. These slots are not written to the soup entry and are missing when the entry
is read from the soup.
Do not save magic pointers in soup entries. Because the objects they reference are
always available in ROM, saving magic pointers is unnecessary and may cause the
entries to exceed the maximum permissible size.
Circular pointers within an entry are supported, and an entry can refer to another
by using an entry alias.
The size of an individual entry is not limited by the NewtonScript language; however,
due to various practical limitations, entries larger than about 16 KB can impact
application performance significantly. For best performance, it is recommended
that you limit the size of individual entries to 8 KB or less. Note that this total does
not include data held by virtual binary objects that the entry references; virtual
binary objects save their data separately on a store specified when the virtual binary
object is created. For more information, see “Virtual Binary Objects” on page 12-2
in Chapter 12, “Special-Purpose Objects for Data Storage and Retrieval.”

[p. 11-59]
No more than 32 KB of text (total of all strings, keeping in mind that one character
is 2 bytes) can reside in any soup entry. Another practical limitation is that there
must be space in the NewtonScript heap to hold the entire soup entry. You should
also be aware that Newton Backup Utility and Newton Connection Kit do not
support entries larger than 32K.
Keeping these limitations in mind, you can put any slots you need into your soup
entries. Entries within the same soup need not have the same set of slots. The only
slots to which you must pay special attention are those that are indexed. When you
create a soup, you specify which of its entries’ slots to index. Indexed slots must
contain data of the type specified by the index. For example, if you specify that an
index is to be built on slot foo and that foo contains a text string, it’s important
that every foo slot in every entry in the indexed soup contains a text string or nil.
Entries that do not have a foo slot will not be found in queries on the foo index.
Entries having a foo slot that contains data of some type other than text cause
various exceptions. For example, if you should try to add this kind of frame to an
indexed soup, the method that attempts to add the frame throws an exception; if
you try to add a new index on a slot that varies in data type from entry to entry, the
AddIndex method throws an exception, and so on. Soup entries can contain nilvalue slots, but querying for such slots is not supported; that is, you can query only
for slots that hold non-nil values.
Removing Entries From Soups 11
To remove an entry, pass it to the EntryRemoveFromSoupXmit function, as
shown in the following code fragment. If you try to remove an invalid entry, this
function throws an exception. An entry can become invalid when, for example, the
user ejects the storage card on which it resides.
local myCursor := Query(nil);
local theEntry := myCursor:Entry();
if theEntry then
EntryRemoveFromSoup(theEntry, '|MyApp:MySig|);
Modifying Entries 11
Only one instance of a particular entry exists at any time, regardless of how the
entry was obtained. That is, if two cursors from two different queries on a
particular soup happen to be pointing at identical entries, they are actually both
pointing at the same entry.
When first retrieved from a soup, an entry is just an identifier. When the entry is
accessed as a frame (by getting or setting one of its slots), the complete entry frame
is constructed in the NewtonScript heap. The frame is marked to identify it as a
member of the soup from which it came.

[p. 11-60]
When the frame is constructed from the entry, it is cached in memory. At this point,
you can add, modify, and delete slots just as you would in any other frame;
however, the changes do not persist until the EntryChangeXmit function is
called for that particular entry. The EntryChangeXmit function writes the cached
entry frame back to the soup, replacing the original entry with the changed one.
If the EntryUndoChangesXmit function is called, the changes are thrown out
and the entry is restored to its original state. This function disposes of the cached
entry frame and restores the reference to the original uncached entry, just as if the
original entry was never referenced. Note that you can use the FrameDirty
function to determine whether a cached entry has been modified since it was read
into the NewtonScript heap; however, this function does not detect changes to
individual characters in a string (a common operation for clParagraphView
views). For more information, see “FrameDirty” (page 9-69) in Newton
Programmer’s Reference.
The following code example gets an entry from the namesUSoup union soup,
changes it, and writes the changed entry back to the soup:
local namesUSoup := GetUnionSoupAlways(ROM_CardFileSoupName);
local namesCursor := namesUSoup:Query(nil);
local theEntry := namesCursor:Entry();
if theEntry then
begin
theEntry.cardType := 4;
EntryChangeXmit(theEntry, '|MyApp:MySig|);
end;
It’s not always easy to determine the best time to write a cached entry back to its
soup. For example, it would be inappropriate to call a function like
EntryChangeXmit from the ViewChangedScript method of a
protoLabelInputLine view. When the user enters data on the input line with
the keyboard, the ViewChangedScript is called after every key press. Calling
the EntryChangeXmit function for every key press would be noticeably slow.
In some situations, the appropriate time to call EntryChangeXmit is more
obvious. For example, a natural time to call EntryChangeXmit would be when
the user dismisses an input slip.
Moving Entries 11
You can use the MoveTarget method of the root view to move (not copy) an
entry into the same-named soup on another store. For example, you would use
this method to move entries from one union soup member to another. For more
information, see “System-Supplied Filing Methods” (page 12-11) in Newton
Programmer’s Reference.

[p. 11-61]
Copying Entries 11
The EntryCopyXmit global function and the CopyEntriesXmit soup method
enable you to copy entries from one soup to another and transmit appropriate
change notifications.
The following code fragment uses the CopyEntriesXmit soup method to copy
all the entries from a specified source soup into a specified destination soup. Note
that this method is defined only for soups, not for union soups. The following code
fragment uses the GetMember union soup method to retrieve the plain soup
constituent of a union soup from a specified store. The GetMember method never
returns nil; instead, it creates an empty member soup on the specified store if one
does not already exist:
// myUsoup member on internal store is the source soup
local myUSoup := GetUnionSoupAlways("myUSoup:mySig");
local sourceSoup := myUSoup:GetMember(GetStores()[0])
// myUsoup member on another store is the destination soup
local destSoup := myUSoup:GetMember(GetStores()[1]);
// copy all entries from source soup to dest soup
local cursor := sourceSoup:Query(nil);
if (cursor:CountEntries() <> 0) then
sourceSoup:CopyEntriesXmit(destSoup, '|MyApp:MySig|);
You can use the EntryCopyXmit function to copy an entry from a specified
source soup to a specified destination soup and transmit a soup change notification
message. Note that this function is defined only for soups, not for union soups. The
following code fragment uses the GetSoup store method to retrieve a specified
soup from its store. Because the GetSoup method returns nil when the soup to
be retrieved is not available, you must at least ensure that this result is non-nil
before using it. The following code fragment actually goes one step further and
uses the IsValid soup method to test the validity of the destSoup soup in
additional ways:
local myUSoup := GetUnionSoupAlways("myUSoup:mySig");
// get all entries having 'hot in 'temperature slot
local cursor := myUSoup:Query({indexPath: 'temperature,
beginKey: 'hot
endKey: 'hot});
local destSoup := GetStores()[0]:GetSoup("mySoup:mySig");
// make sure we actually got a valid soup
if destSoup:IsValid() then
begin
// xmit a single notification after all changes are made
while e := cursor:Entry() do EntryCopyXmit(e,destSoup,nil);
XmitSoupChange(destSoup, '|MyApp:MySig|, 'whatThe, nil);
end;

[p. 11-62]
Note
The EntryCopyXmit method copies the cached entry—not the
original soup entry—into the destination soup. ◆
Sharing Entry Data 11
Shared soups and shared entries need to be in a well-documented format to allow
other applications to use them. For an example of how to document the structure of
your soup entries, refer to Chapter 19, “Built-in Applications and System Data.”
There you will see descriptions of the soups used by the built-in applications on
Newton devices produced by Apple Computer, Inc.
Using the Entry Cache Efficiently 11
Whenever you access a slot in a soup entry, the system reads the entire entry into
the NewtonScript heap if it is not already present. That is, simply testing or
printing the value of a single slot causes the entire soup entry in which it resides to
be read into the entry cache. For best performance, avoid creating cached entries
when you don’t need them, and flush the entry cache as soon as is appropriate. This
section describes how you can avoid unnecessary caching and how you can reclaim
cache memory explicitly. Table 11-1 on page 11-63 summarizes the use of the
entry cache by the functions and methods described in this discussion.
Reading a soup entry into memory requires more heap space than testing tag or
index values does. Whenever possible, work with index keys and tags rather than
the contents of soup entries. Some suggested techniques for doing so include
the following:
■ Avoid using validTest functions in favor of using indexValidTest
functions in your queries, as the latter can be performed without reading soup
entries into memory.
■ Query on index key values or tag values rather than on values that require
reading soup entries into the NewtonScript heap.
■ Use the cursor method EntryKey to retrieve an entry’s key value without
reading the entry into the NewtonScript heap.
Normally, adding or changing a soup entry creates a cached entry. If you do not
plan on working further with an entry’s data after you’ve added or modified it, you
can reclaim heap space by releasing the memory used by the entry cache. You can
use the AddFlushedXmit soup method to add a soup entry without creating a
cached entry at all; in addition to saving heap space, this method saves you the time
normally required to create the cached entry. When working with a cached entry,
you can use the EntryFlushXmit function to write it back to its soup and clear
the entry cache.

[p. 11-63]
In contrast, the EntryUndoChanges function clears the entry cache without writing
the cached entry to the soup. This function makes references to the entry point to
the original, unmodified entry residing in the soup, instead of the cached entry.
Note that reading, printing, or modifying any slot in the entry after calling
EntryFlushXmit, EntryUndoChanges, or AddFlushedXmit causes the
entire entry to be read back into the NewtonScript heap; thus, use these functions
only when you’re sure you won’t need to access the entry in the near future.
If you do need to work with the entry data after you’ve written it to the soup, you’ll
want to use functions and methods that don’t clear the entry cache after writing the
soup entry. The AddToDefaultStoreXmit and AddToStoreXmit union soup
methods save frames as soup entries without clearing the entry cache afterward.
When adding frames to single soups, you can use the AddXmit soup method for
the same purpose. The EntryChangeXmit function also writes the cached entry
back to its soup without flushing the cache afterward. Contrast this function with
the EntryFlushXmit function, which clears the entry cache after writing the
cached entry back to its soup. Table 11-1 summarizes the caching behavior of all
methods that write entries to soups or union soups.
Using Soup Change Notification 11
When your application changes an entry in a shared soup, the system executes
callback functions registered by applications using that soup, allowing them to take
action in response to the change. The system-supplied soup change notification
service allows applications to
■ notify each other when they make changes to soup entries
■ respond to notifications precisely
Table 11-1 Effect of functions and methods on entry cache
Function or method Cached entry
uSoup:AddToDefaultStoreXmit(frame, changeSym) Creates and returns
uSoup:AddToStoreXmit(frame, changeSym) Creates and returns
soup:AddXmit(frame, changeSym) Creates and returns
soup:AddFlushedXmit(frame, changeSym) Does not create or return
EntryFlushXmit(entry) Returns existing
EntryChangeXmit(entry) Returns existing
EntryUndoChanges(entry) Throws away existing

[p. 11-64]
■ control how and when notifications are sent
The first part of this section describes how to register and unregister a callback
function for execution in response to changes in a particular soup. The next part
describes the various notifications that may be sent. The last part of this section
describes how applications send soup change notifications.
Registering Your Application for Change Notification 11
The RegSoupChange global function registers a callback function for execution
in response to changes in a particular soup. Note that this callback function must
not call either of the RegSoupChange or UnRegSoupChange functions.
If your application needs to respond to changes in more than one soup, you’ll need
to call the RegSoupChange function once on each soup for which your
application requires change notification. This approach is valid for any systemsupplied soup except that used by the built-in Preferences application. For
notification of changes to user preferences, you must call the
RegUserConfigChange function.
You can call the RegSoupChange function at any time that makes sense for your
application. For example, you might do so from within your base view’s
viewSetupDoneScript method; however, this is only a suggested guideline. In
order to conserve available memory, your application should minimize the amount
of time callback functions remain registered.
The following code example shows how to register your application for notification
of changes to the soup used by the built-in Names application:
local myFn := func (soupName, appSym, changeType, changeData)
begin
if (changeType) then
begin
if (changeType <> 'whatThe) then
print (changeType && "in the" && soupName &&
"soup by the" && GetAppName(appSym) &&
"application.");
 else
print ("Unspecified changes occurred in the" &&
soupName && "soup.");
end;
end;
// register for changes to soup used by built-in "Names" app
RegSoupChange(ROM_CardFileSoupName, '|myFn1:MyApp:MySig|, myFn);

[p. 11-65]
▲ WARNING
Any callback function registered by the RegSoupChange
function must not call either of the RegSoupChange or
UnRegSoupChange functions. ▲
The second argument to the RegSoupChange function can be any unique symbol
that identifies the callback to be registered. If your application registers only one
callback function, you can just use your application symbol as the callback
identifier (ID). A callback ID need only be unique within the registry that uses it.
For example, no two power registry callback functions can share the same callback
ID; on the other hand, your application’s power registry callback can use the same
ID as your application’s login screen callback. Thus, if your application only
registers one callback function with each of the various registries, all of your
callback functions can use your application symbol (with developer signature) as
their callback ID.
To generate unique identifiers for multiple callbacks within the same registry, you
can prefix an additional identifier to your application symbol. For example, the
symbol '|myFn1:MyApp:MySig| could be used to identify one of several
callback functions registered by the MyApp:MySig application.
Unregistering Your Application for Change Notification 11
When your application no longer needs to be notified of changes to a particular
soup, it needs to call the UnRegSoupChange function to unregister its callback
function for that soup.
// unregister my app’s Names soup callback
UnRegSoupChange(ROM_CardFileSoupName, '|myFn1:MyApp:MySig|);
Normally, you can unregister your soup change callbacks in the viewQuitScript
method of your application’s base view.
Responding to Notifications 11
When a soup changes in some way, the system executes the callback functions
registered for that soup. Note that the system does not consider the soup to have
changed until an entry is written to the soup. Thus, changing a cached entry is not
considered a change to the soup until the EntryChangeXmit function writes the
cached entry back to the soup.
Note
The system-supplied Preferences application sends
soup change notifications only if your application
uses the RegUserConfigChange function to register
for such notifications. ◆

[p. 11-66]
Your callback function must take any action that is appropriate to respond to the
change. Most applications have no need to respond to soup changes unless they are
open, which is why it is recommended that you register your callbacks when your
application opens and unregister them when it closes.
The arguments passed to your callback function include the name of the soup that
changed, the symbol identifying the callback function to execute, the kind of
change that occurred, and optional data such as changed soup entries. For a simple
code example, see “Registering Your Application for Change Notification”
beginning on page 11-64. For a complete description of the callback function and
its parameters, see the section “Callback Functions for Soup Change Notification”
(page 9-14) in Newton Programmer’s Reference.
▲ WARNING
The 'soupEnters and 'soupLeaves messages are guaranteed
to be sent only when a reference to the changed soup exists. These
messages may not be sent for soups that are not in use. For
example, if no cursor object references the soup, this message
may not be sent. ▲
Sending Notifications 11
When your application alters a soup, it may need to notify other applications that
the soup has changed. The best means of doing so depends on the exact nature
of the change.
The system provides functions and methods that transmit change notification
messages automatically after altering soups, union soups, or entries. The names of
these auto-transmit routines end with the -Xmit suffix. They are described
throughout this chapter in sections pertaining to the main behaviors they provide,
such as adding frames to soups as entries, changing entries, and so on.
The auto-transmit (fnOrMethodNameXmit) routines provide the easiest and best
way to send notifications when making a limited number of changes to a soup. For
example, to save a frame in a union soup and transmit an appropriate notification
message, use the AddToDefaultStoreXmit method as shown in the following
code fragment:
// get soup in which to save the new entry
local myUSoup := GetUnionSoupAlways("myUSoup:mySig");
// frame to add as new entry
local myFrame := {name: Daphne, color: tabby};
// add the entry and transmit change notification
local ent := myUSoup:AddToDefaultStoreXmit(myFrame,'|MyApp:MySig|);
The auto-transmit methods and functions accept a changeSym parameter identifying
the application that changed the soup. If you pass nil for the value of the

[p. 11-67]
changeSym parameter, the change notification is not sent, but the function or
method does everything else its description specifies.
Sometimes it may not be not desirable to send notifications immediately after
making each change to a soup; for example, when changing a large number of soup
entries, you might want to wait until after you’ve finished making all the changes to
transmit notification messages. You can use the XmitSoupChange global function
to send soup change notifications explicitly, as shown in the following code example:
// assume cursor and destSoup are valid
// xmit a single notification after all changes are made
while e := cursor:Entry() do EntryCopyXmit(e,destSoup,nil);
XmitSoupChange("mySoup:mySig", '|MyApp:MySig|, 'whatThe, nil);
The first argument to the XmitSoupChange function specifies the name of the
soup that has changed and the second argument specifies the application making
the change. The third argument is a predefined symbol specifying the kind of
change that was made, such as whether an entry was added, deleted, or changed.
Where appropriate, the final argument is change data, such as the new version of
the entry that was changed. Because this particular example makes multiple
changes to the destSoup soup, it passes the 'whatThe symbol to indicate
unspecified changes, and passes nil as the change data. For a more detailed
discussion of change type and change data, see the section “Callback Functions for
Soup Change Notification” (page 9-14) in Newton Programmer’s Reference.
Soup change notification messages are sent on a deferred basis. In most situations,
this implementation detail has no practical impact; however, you should be aware
that soup change messages are not sent until after the method that sends them
returns. For example, if your ButtonClickScript method causes a soup
change, the change notification message is not sent until after the
ButtonClickScript method returns.

[p. 11-68]
Summary of Data Storage 11
This section summarizes data structures, functions, objects and methods used for
data storage on Newton devices.
Data Structures 11
Soup Definition Frame 11
mySoupDef :=
{ // string that identifies this soup to the system
name: "appName:appSym",
// string that is user visible name
userName: "My Application soup",
// application symbol
ownerApp: '|myApp:mySig|,
// user-visible name of app that owns this soup
ownerAppName: "My Application",
// user-visible string describing soup
userDescr: "This soup is used by
My Application.",
// array of indexSpecs - default indexes
indexes: [anIndexSpec, anotherIndexSpec]
// optional function used to initialize the soup
initHook: symbolOrCallBackFn
}
Single-Slot Index Specification Frame 11
{
// must use this value - index keys are slot values
structure:'slot,
// entries indexed on this slot
path: pathExpr,
// data type found in the indexed slot
type: symbol,
// optional. 'ascending or 'descending
order: symbol,
// optional. pass 1 to use alternate sort table
sortID: nil
}

[p. 11-69]
Multiple-Slot Index Specification Frame 11
{
// index keys may be multiple slot values
structure: 'multiSlot, // must use this value
// up to six path expressions specifying indexed slots
path:[pathExpr1, pathExpr2, … , pathExpr6],
// data type found in each indexed slot
type:[sym1, sym2, … sym6]
// optional. 'ascending or 'descending
order: [sym1, sym2, … sym6 ]
// optional. pass 1 to use alternate sort table
sortID: nil
}
Tags Index Specification Frame 11
{
// must use this value - tags are slot values
structure:'slot,
// index values (tags) extracted from this slot
path:'slotName,
// must use this value
type:'tags,
}
Query Specification Frame 11
// pass nil instead of a query spec frame
// to retrieve all entries in the soup
// this frame used for queries on single-slot indexes
// see next example for multiple-slot query spec frame
{
// use the specified single-slot index for this query
// required when querying for index values
indexPath : 'pathExpr,
// minimum index key value examined by this query
// for all entries, (beginKey ≤ entry.indexPath)
beginKey : keyValue, // optional
// excluded lower boundary of key range examined by query
// for all entries, (beginExclKey < entry.indexPath)
beginExclKey : keyValue, // optional

[p. 11-70]
// maximum index key value examined by this query
// for all entries, (entry.indexPath ≤ endKey)
endKey: keyValue, // optional
// excluded upper boundary of key range examined by query
// for all entries, (beginExclKey < entry.indexPath)
endExclKey : keyValue, // optional
// returns non-nil to include entry in result
indexValidTest: func (keyValue) begin … end;, // optional
// returns non-nil to include entry in result
validTest: func (entry) begin … end; // optional
// optional tags query spec frame; see page 11-71
tagSpec: {equal:[t1, t2, …tN], all:[t1, t2, …tN],
any:[t1, t2, …tN],none:[t1, t2, …tN]},
// when non-nil, match entire string in 'words slot
entireWords: Boolean, // optional
// string(s) to match w/ word beginnings in entries
words: string|[str1, str2, … , strN], // optional
// string to match w/ any substring in entries
text: string, // optional
}
// this frame used for queries on multiple-slot indexes
// see previous example for single-slot query spec frame
{
// use the specified multiple-slot index for this query
indexPath : ['pathExpr1, 'pathExpr2, …'pathExpr6], // required
// minimum index key value examined by this query
// for all entries, (beginKey ≤ entry.indexPath)
beginKey : [keyValue1,keyValue2 … keyValue6], // optional
// excluded lower boundary of key range examined by query
// for all entries, (beginExclKey < entry.indexPath)
beginExclKey : [keyValue1,keyValue2 … keyValue6], // optional
// maximum index key value examined by this query
// for all entries, (entry.indexPath ≤ endKey)
endKey: [keyValue1,keyValue2 … keyValue6], // optional
// excluded upper boundary of key range examined by query
// for all entries, (beginExclKey < entry.indexPath)
endExclKey : [keyValue1,keyValue2 … keyValue6], // optional
// optional; returns non-nil to include entry in result
indexValidTest: func ([keyValue1,keyValue2 … keyValue6])
begin … end;,
// optional; returns non-nil to include entry in result
validTest: func (entry) begin … end;

[p. 11-71]
// optional tags query spec frame; see page 11-71
tagSpec: {equal:[t1, t2, …tN], all:[t1, t2, …tN],
any:[t1, t2, …tN],none:[t1, t2, …tN]},
// when non-nil, match entire string in 'words slot
entireWords: Boolean, // optional
// string(s) to match w/ word beginnings in entries
words: string|[str1, str2, … , strN], // optional
// string to match w/ any substring in entries
text: string, // optional
}
Tags Query Specification Frame 11
// this frame resides in tagSpec slot of query spec frame
// at least one of these slots must appear
// select only entries having identical set of tags
{equal:[t1, t2, …tN],
// select only entries having identical tags or superset
all:[t1, t2, …tN],
// select entries having any of these tags
any:[t1, t2, …tN],
// select entries having none of these tags
none:[t1, t2, …tN]}
Callback Functions for Soup Change Notification 11
func(soupNameString,appSymbol,changeTypeSymbol,changeData);
Data Storage Functions and Methods 11
Stores 11
store:AtomicAction(function)
store:BusyAction(appSymbol, appName, action)
store:CheckWriteProtect()
GetDefaultStore()
store:GetInfo(slotSymbol)
store:GetName()
store:GetSoup(soupNameString)
store:GetSoupNames()
GetStores()
store:HasSoup(soupName)
store:IsReadOnly()

[p. 11-72]
store:IsValid()
SetDefaultStore(newDefaultStore)
store:SetInfo(slotSymbol,value)
store:TotalSize()
store:UsedSize()
Soups 11
These functions and methods allow you to work with soup-level data such as
frames, soup indexes, soup information frames, and soup signatures.
Creating Soups
RegUnionSoup(appSymbol, soupDef);
UnRegUnionSoup(name, appSymbol);
store:CreateSoupXmit(soupName, indexArray, changeSym)
CreateSoupFromSoupDef(soupDef, store, changeSym)
uSoup:GetMember(store)
Adding and Copying Entries
uSoup:AddToDefaultStoreXmit(frame, changeSym)
uSoup:AddToStoreXmit(frame, store, changeSym)
soupOrUsoup:AddFlushedXmit(frameOrEntry, changeSym)
soup:AddXmit(frame, changeSym)
soup:CopyEntriesXmit(destSoup, changeSym)
Retrieving Entries
soupOrUSoup:Query(querySpec)
Change Notification
RegSoupChange(soupName,callbackID,callBackFn)
UnRegSoupChange(soupName,callbackID)
XmitSoupChange(soupName,appSymbol,changeType,changeData)
Manipulating Tags
soup:HasTags()
soup:GetTags()
soupOrUsoup:ModifyTagXmit(oldTag, newTag, changeSym)
soupOrUsoup:RemoveTagsXmit(tags, changeSym)
soupOrUsoup:AddTagsXmit(tags, changeSym)
Additional Functions and Methods
soupOrUsoup:AddIndexXmit(indexSpec, changeSym)
soup:GetIndexes()
soup:GetInfo(slotSymbol)
soupOrUsoup:GetName()
soup:GetSignature()

[p. 11-73]
soupOrUsoup:GetSize()
uSoup:GetSoupList()
soup:GetStore()
GetUnionSoupAlways(soupNameString)
soup:MakeKey(string, indexPath)
IsSoupEntry(object)
soup:IsValid()
soup:RemoveAllEntriesXmit(changeSym)
soup:RemoveFromStoreXmit(changeSym)
soupOrUsoup:RemoveIndexXmit(indexPath, changeSym)
soup:SetInfoXmit(slotSymbol, value, changeSym)
soup:SetName(soupNameString)
Cursors 11
These functions and methods work with the cursor object returned by the
Query method.
Cursor Validity
cursor:Status()
Retrieving Entries and Manipulating the Cursor
cursor:Entry()
cursor:Next()
cursor:Prev()
cursor:Move(n)
cursor:EntryKey()
cursor:GoToKey(key)
cursor:GoTo(entry)
cursor:Reset()
cursor:ResetToEnd()
cursor:WhichEnd()
Additional Functions and Methods
MapCursor(cursor, function)
cursor:CountEntries()
cursor:Clone()
Entries 11
These functions allow you to work with individual soup entries returned by the
cursor object.
EntryChangeXmit(entry, changeSym)
EntryCopyXmit(entry, newSoup, changeSym)
EntryFlushXmit(entry, changeSym)

[p. 11-74]
EntryIsResident(entry)
EntryModTime(entry)
EntryMoveXmit(entry, newSoup, changeSym)
EntryRemoveFromSoupXmit(entry, changeSym)
EntryReplaceXmit(original, replacement, changeSym)
EntrySize(entry)
EntrySoup(entry)
EntryStore(entry)
EntryTextSize(entry)
EntryUndoChangesXmit(entry, changeSym)
EntryUniqueId(entry)
FrameDirty(frame)
IsSameEntry(entryOralias1, entryOralias2)
Data Backup and Restore Functions 11
These functions are intended for use by special-purpose data backup and
restoration programs only. Many of them intentionally defeat the errorchecking features upon which the system relies to maintain values that identify
entries to the system and specify when they were last modified.
store:Erase()
store:GetAllInfo()
store:GetSignature()
store:SetName(storeNameString)
soup:AddWithUniqueIdXmit(entry, changeSym)
soup:GetAllInfo()
soup:GetIndexesModTime()
soup:GetInfoModTime()
soup:GetNextUid()
soup:SetSignature(signature)
soup:SetAllInfoXmit (frame, changeSym)
EntryChangeWithModTimeXmit(entry, changeSym)
EntryReplaceWithModTimeXmit (original, replacement, changeSym)

About Special-Purpose Storage Objects 12-1
