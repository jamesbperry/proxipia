# Newton Programmer's Reference 2.0, Chapter 9: Data Storage and Retrieval Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 9-1]
This chapter describes objects, data structures, functions, and methods used
        for data storage and retrieval on Newton devices. This chapter begins with a
        description of important data structures, including soup definition frames,
        index specification frames, query specification frames, soup change
        notification callback functions, and package reference information frames.
        Subsequent sections provide descriptions of functions and methods grouped
        according to the topic with which they are most closely associated, such as
        stores, virtual binary objects (VBOs), soups or union soups, tags, soup
        changes, queries, cursors, soup entries, and mock entries.

Data Structures
        This section describes data structures related to the Newton data storage
        system, including soup definitions and specification frames for single-slot
        indexes, multiple-slot indexes, and tags indexes. This section also describes
        query specification frames, tags query specification frames, callback
        functions for change notification, and package reference information frames.

[p. 9-2]
Soup Definition Frame
Soup definition frames are used to create soups on demand and to provide
information about soups to the system, to other applications, and to the user.
This section describes the slots present in soup definition frames. For a
description of how to use soup definitions, see “Registering and
Unregistering Soup Definitions” (page 11-33) in Newton Programmer’s Guide.
The soup definition frame specifies the soup’s name, its user-visible name,
the application to which it belongs, descriptive strings used to present
information to the user, and a default set of indexes to be created along with
any soup created from this definition.
The soup definition frame contains the following slots:

Slot descriptions
name                  Required. A string that identifies the soup to the system.
                      This string must be unique among the names of all
                      soups on the store. For more information about naming
                      soups, see “Naming Soups” (page 11-32) in Newton
                      Programmer’s Guide.
userName              Required. A string that is the user-visible name for this
                      soup; for example, this string is displayed as the soup’s
                      name in the Extras Drawer.
ownerApp              Required. The application symbol identifying the
                      application to which this soup belongs. For more
                      information about application symbols, see
                      “Application Symbol” (page 2-11) in Newton
                      Programmer’s Guide
ownerAppName          Required. The user-visible string identifying the
                      application to which this soup belongs.
userDescr             Required. A string that is the user-visible description of
                      this soup. This string provides information about the
                      purpose of the soup and the data it contains; for
                      example, this string might advise the user not to delete
                      the soup accidentally.

[p. 9-3]
indexes               Required. An array of index specification frames. Each
                      frame in this array describes one index in the default set
                      of indexes with which this soup is created. For detailed
                      descriptions of index spec frames, see “Single-Slot Index
                      Specification Frame” (page 9-5) and “Multiple-Slot
                      Index Specification Frame” (page 9-6).
initHook              Optional. Any time this soup definition is used to create
                      a member of a union soup, the system executes the
                      initHook function specified by this slot. This slot can
                      hold a symbol or a callback function object. If this slot
                      holds a function object, the function is executed directly;
                      otherwise, the symbol it contains is sent to the base
                      view of the application specified by the value of the
                      ownerApp slot of the soup definition. That application
                      must define in its base view a slot containing a function
                      to be executed when this message is sent.
                      The initHook function is meant to provide a means of
                      seeding a new soup with initial values. If your
                      initHook function uses auto-transmit methods such as
                      AddXmit, it must pass nil as the second argument to
                      these functions to suppress the transmission of soup
                      change notification messages. Note that the system
                      sends a 'soupCreated notification after it executes
                      your initHook function.
                      Regardless of whether the function resides in the
                      initHook slot or the application’s base view, it must be
                      of the following form:
                      myFn := func (soup, soupDef) begin … end
                      soup             The soup on which this function operates.
                                       This value is always a single soup, not a
                                       union soup; thus your initHook
                                       function should not invoke union soup
                                       methods.

[p. 9-4]
soupDef          The soup definition from which soup was
                                       created; also, the soup definition that
                                       defines this initHook function.
                      The following code fragment provides an example of a
                      typical initHook function:

MyInitHookCallback: func( soup, soupDef )
   begin
      soup:AddFlushedXmit( {aSlot: "Entry A"}, nil );
      soup:AddFlushedXmit( {aSlot: "Entry B"}, nil );
   end;

                      For related information, see the description of the
                      NewtApp framework’s newtSoup object, which
                      provides methods for creating soups and filling them
                      with entries.
A typical soup definition looks like the following code fragment:

local aSlotIndexSpec := {structure: 'slot, path: 'aSlot,
                        type: 'string};
local bSlotIndexSpec := {structure: 'slot, path: 'bSlot,
                        type: 'int};

local mySoupDef :=
{ // string that identifies this soup to the system
   name: "myApp:mySig",
   // string that is user visible name
   userName: "My Application soup",
   // application symbol
   ownerApp: '|myApp:mySig|,
   // user-visible name of app that owns this soup
   ownerAppName: "My Application",
   // user-visible string describing soup
   userDescr: "This soup is used by My Application.",

[p. 9-5]
// array of indexSpec frames - default indexes
    indexes: [aSlotIndexSpec, bSlotIndexSpec, … ]
    // optional function used to initialize the soup
    initHook: symbolOrCallBackFn
}

Single-Slot Index Specification Frame
This section describes the slots present in single-slot index specification
frames. For general information about index specification frames, see
“Indexes” (page 11-8) in Newton Programmer’s Guide. For a description of how
to use index specification frames, see “Registering and Unregistering Soup
Definitions” (page 11-33) and “Adding an Index to an Existing Soup”
(page 11-36), in Newton Programmer’s Guide.
The index specification frame specifies the kind of index to create, the slot
from which to extract index key values, and the type of data found in the
index key slot.
The index spec frame contains the following slots:

Slot descriptions
structure             Required. Specifies whether the soup is indexed on a
                      single slot or on multiple slots. For a single-slot index,
                      this value must be the 'slot symbol.
path                  Required. A path expression specifying the slot from
                      which index key values are extracted. For a complete
                      explanation of path expressions, see The NewtonScript
                      Programming Language.
IMPORTANT
You cannot use a value stored in a virtual binary object as an
index key. ▲
type                  Required. A symbol specifying the type of data stored in
                      the index key slot. For integer values, specify 'int; for
                      string values, specify 'string; for character values,

[p. 9-6]
specify 'char; for real number values, specify 'real;
                      and for symbolic values, specify 'symbol.
order                 Optional. Specifies the sorting order for the index; the
                      only permissible value is either the 'ascending or
                      'descending symbol. If this slot is missing or has the
                      value nil, the index keys are assumed to be in
                      ascending order.
sortID                Optional. The value 1 specifies the use of the alternate
                      sort table in ROM, which provides a case and diacritic
                      sensitive sort order suitable for non-English language
                      strings. If this slot is missing or has the value nil, the
                      default sort table is used. For more information, see
                      “Indexes” (page 11-8) in Newton Programmer’s Guide.
A typical single-slot index spec looks like the following code fragment:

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

Multiple-Slot Index Specification Frame
This section describes the index description frame for a multiple-slot index.
Each multiple-slot index can index soup entries on a total of up to six key
values. For more information about multiple-slot indexes, see “Querying on
Multiple-Slot Indexes” (page 11-47) in Newton Programmer’s Guide. For

[p. 9-7]
descriptions of how to use index specification frames to create soup indexes,
see “Using Soups” (page 11-32) and “Adding an Index to an Existing Soup”
(page 11-36), in Newton Programmer’s Guide.
The multiple-slot index specification frame specifies the kind of index to
create, the slots from which to extract index key values, and the types of data
found in those slots.
The multiple-slot index spec frame contains the following slots:

Slot descriptions
structure             Required. Specifies whether the soup is indexed on a
                      single slot or on multiple slots. For a multiple-slot
                      index, this value must be the 'multiSlot symbol.
path                  Required. An array of path expressions specifying the
                      slots from which index key values are extracted. The
                      first element in the array contains the path to the
                      primary key, the second element contains the path to the
                      secondary key, and so on. Each multiple-slot index
                      allows a total of 6 index paths.

Note
The path and type arrays must have the same number
of elements. ◆
type                  Required. An array having any of the symbols
                      'string, 'char, 'int, 'real or 'symbol as its
                      elements. Each element of this array specifies the type
                      of the data stored in the slot specified by the
                      corresponding element of the path array in this index
                      spec frame.
order                 Optional. An array of any of the possible values
                      'ascending or 'descending. Each element of this
                      array specifies the sorting order for the key stored in the
                      corresponding element of the path array in this index
                      description frame. If the order array is missing, all
                      index keys are assumed to be in ascending order.

[p. 9-8]
sortID                Optional. The value 1 specifies the use of the alternate
                      sort table in ROM, which provides a case- and
                      diacritic-sensitive ranking suitable for non-English
                      languages. If this slot is missing or has the value nil,
                      the default sort table is used. For more information, see
                      “Indexes” (page 11-8) in Newton Programmer’s Guide.
A typical multiple-slot index spec looks like the following code fragment.

{
    // index keys are multiple slot values
    structure: 'multiSlot, // must use this value
    // up to six path expressions specifying indexed slots
    path: [pathExpr1, pathExpr2, … , pathExpr6],
    // data type found in each indexed slot
    type: [sym1, sym2, … sym6]
    // optional. 'ascending or 'descending
    order: [sym1, sym2, … , sym6 ]
    // optional. pass 1 to use alternate sort table
    sortID: nil
}

Tags Index Specification Frame
The tags index stores the tag symbols associated with the entries in a soup.
This index is defined by the tags index specification frame described here.
The tags index specification frame specifies the kind of data to index (in this
case, symbols used as tags), the slot from which to extract this data, and the
kind of index to create (in this case, a tags index.)

▲ WA R N I N G
Each soup has only one tags index; if you add a tags index to
a soup or union soup that already has one, it replaces the
original tags index. ▲

[p. 9-9]
The tags index spec frame contains the following slots:

Slot descriptions
structure             Required. Specifies whether the soup is indexed on a
                      single slot or on multiple slots. For a tags index, this
                      value must be the 'slot symbol.
path                  Required. A path expression specifying the slot from
                      which index key values are extracted. In this case, the
                      index key values are tags, so this expression specifies
                      the slot in which this soup stores its tags.
type                  Required. A symbol specifying the type of the data
                      stored in the index key slot. For a tags index, this value
                      must be the 'tags symbol.
A typical tags index spec frame looks like the following code fragment:

{
    // must use this value - tags are slot values
    structure: 'slot,
    // index values (tags) extracted from this slot
    path: pathExpr,
    // must use this value
    type: 'tags,
}

Query Specification Frame
A query specification frame (or query spec) is passed as the argument to the
Query method of soups or union soups. The query spec describes the criteria
that soup entries must meet to be included in the set of entries returned by
the cursor that this query generates. To retrieve every entry in a soup, pass
nil as the argument to the Query method instead of passing a query spec
frame. For more information regarding queries and their results, see
“Queries” (page 11-10) in Newton Programmer’s Guide.

[p. 9-10]
A query spec frame includes the following slots; missing slots or missing
elements in a slot are presumed to be nil values:

Slot descriptions
indexPath             Required. This value specifies the path to the slot in
                      each entry that holds its index key value. Search results
                      are sorted according to the value of the slot specified by
                      this value.
beginKey              Optional. Specifies the key value defining the beginning
                      of the range over which the cursor generated by this
                      query iterates. Each end of the range may be inclusive
                      or exclusive of a given key value; that is, you can
                      specify key >= beginKey, key > beginExclKey,
                      key <= endKey, or key < endExclKey. Either end of
                      the range may be unspecified, in which case the range
                      extends all the way to that end of the index. You can't
                      specify both the inclusive and exclusive forms of the
                      same end of the range.
beginExclKey          Optional. This value specifies a key value to exclude
                      from the beginning of the range over which the cursor
                      generated by this query iterates. This slot specifies the
                      beginning of a range of key values, just as the
                      beginKey slot does, but the value of the
                      beginExclKey slot is not included in the range of key
                      values over which the query searches. For more
                      information, see the description of the beginKey slot
                      on page 9-10.
endKey                Optional. Specifies the key value at the end of the range
                      over which the cursor generated by this query iterates.
                      For more information, see the description of the
                      beginKey slot on page 9-10.
endExclKey            Optional. This value specifies a key value to exclude
                      from the end of the range over which the cursor
                      generated by this query iterates. This slot specifies the

[p. 9-11]
end of a range of key values, just as the endKey slot
                      does, but the value of the endExclKey slot is not
                      included in the range of key values over which the
                      query searches. For more information, see the
                      description of the beginKey slot on page 9-10.
tagSpec               Optional. Contains a tags query specification frame as
                      described in “Tags Query Specification Frame”
                      (page 9-13)
words                 Optional. One or more strings to match with word
                      beginnings in any slot in an entry. Single strings can be
                      passed as they are or as the sole element of an array.
                      Multiple strings must be passed as the elements of an
                      array. This query does not match any strings in the
                      middle of a word. Because each element in the array is a
                      string, each “word” in a words query can actually
                      contain multiple words and punctuation. A words
                      query is not case sensitive. If you specify multiple array
                      elements, each string in the words array must appear
                      somewhere in the entry for it to be included in the
                      query result.
entireWords           Optional. The value true specifies that the query is to
                      match the entire string in the words slot instead of
                      matching strings beginning with the string in the words
                      slot.
text                  Optional. A string for which the query searches. This
                      search is not confined to word boundaries; that is, the
                      search string is found if it appears anywhere in any
                      string in any slot in an entry.

[p. 9-12]
indexValidTest Optional. A developer-supplied function that tests key
               values passed to it and returns a non-nil value if the
               corresponding entry is to be included in the query
               result. The indexValidTest slot contains a function of
               the form
                      indexValidTest:= func (args) begin … end;
                      args             This value is a single index key for
                                       queries on single-slot indexes. This value
                                       is an array of keys for queries on
                                       multiple-slot indexes.
                      The system invokes the indexValidTest method
                      before the validTest method.
                      Note that in the following situations the input to the
                      IndexValidTest function may not exactly match the
                      entry’s actual index key:
                      Keys of type 'string are truncated after 39 Unicode
                      characters (80 bytes, 2 of which are used internally).
                      Ink data is stripped from 'string keys.
                      Subkeys in multiple-slot indexes may be truncated or
                      missing when the total key size is greater than 80 bytes.
                      For more information, see “Limitations of Index Keys”
                      (page 11-52) in Newton Programmer’s Guide.
validTest             Optional. A developer-supplied function accepting a
                      soup entry as its argument. The function must return
                      any non-nil value for an entry that is to be included in
                      the set of entries returned by the cursor, and return nil
                      for an entry that is not to be included in the set of
                      entries returned by the cursor. The use of an
                      indexValidTest is preferable to the use of a
                      validTest, for performance reasons.

[p. 9-13]
The validTest slot contains a function of the form
                      validTest:= func (entry) begin … end;
                      entry            The entry to be tested.
secOrder              When the soup being queried has an index that
                      provides internationalized sorting order, the value True
                      specifies that cursor find operations such as GoToKey
                      are sensitive to case and diacritical values in strings. For
                      more information, see “Indexes” (page 11-8) in Newton
                      Programmer’s Guide.
The following code fragments provide examples of typical query spec frames:

myQSpec := nil // return all entries

// return entries having a name slot
myQSpec := { indexPath : 'name}

// return entries with both "Bob" and "Apple" in any slot
myQSpec := {words : ["Bob","Apple"]}

// return (10 ≥ entry.myIntegerSlot < 190) entries
myQSpec := {indexPath : 'myIntegerSlot}
            beginKey : 10,
            endExclKey : 190}

// return entries having even values in 'myIntegerSlot
myQSpec := {indexPath : 'myIntegerSlot}
            indexValidTest: func (key) (key MOD 2) = 0}

Tags Query Specification Frame
The tags query specification frame or tags query spec described here
specifies the use of tags by the Query method of soups or union soups. This
frame is placed in the tagSpec slot of the query spec frame presented as the
argument to the Query method. In addition to specifying the tags on which

[p. 9-14]
to test, the tagSpec frame specifies how the query is to use the specified
tags; for example, whether the query includes or excludes entries having the
specified tags.
The tagSpec slot contains a frame holding one or more of the following
slots, each of which contains a symbol, an array of symbols, or the value nil.
The order in which symbols appear in the array is unimportant.

Slot descriptions
equal                 The entry’s tags must equal the set of tags specified by
                      this slot. Entries with additional tags or missing tags are
                      not matched. Note that equal: [] returns all
                      nontagged entries.
all                   The entry’s tags must include all tags specified by this
                      slot. Entries having additional tags are included in the
                      query result as well.
none                  Entries having none of the tags specified in this slot
                      (including entries that have no tags) are included in the
                      query result.
any                   Entries having one or more of the tags specified in this
                      slot are included in the query result.
The following code fragment illustrates the use of a simple tags query spec.
For additional examples of the use of tags query specs, see “Querying for
Tags” (page 11-42) in Newton Programmer’s Guide.

// match ("my text") AND ('tree OR 'flower)
soup:Query({text:"my text",
            tagSpec: {any:['tree, 'flower]}});

Callback Functions for Soup Change Notification
This section describes the callback function that your application can register
with the soup change notification mechanism. For more information about
soup change notification, see “Introduction to Data Storage Objects”

[p. 9-15]
(page 11-2) and “Using Soup Change Notification” (page 11-63), in Newton
              Programmer’s Guide.
            Your callback function is passed as the value of the callBackFn parameter to
            the RegSoupChange global function. The RegSoupChange global function
            registers this callback to be executed in response to changes in a specified
            soup. Note that your callback function must not call the RegSoupChange or
            UnRegSoupChange functions.The value your callback function returns is
            ignored by the current system.
            Your callback function must be of the form

            func(soupNameString,appSymbol,changeTypeSymbol,changeData);

            IMPORTANT
            This callback function must not call the RegSoupChange or
            UnRegSoupChange functions. ▲
            soupNameString         A string that is the name of the soup that changed.
            appSymbol              A unique symbol identifying the application that caused
                                   the change. If this information is not available, the
                                   system passes the '_unknown symbol to your callback
                                   function.
              changeTypeSymbol     A symbol indicating the kind of change that occurred;
                                   for possible values, see Table 9-1, immediately following.
              changeData           The data that changed. The data passed as this
                                   argument varies according to the value of the
                                   changeType parameter; for more information, see
                                   Table 9-1, immediately following.

            Table 9-1        Change messages and associated change data

changeTypeSymbol            When sent         changeData
'entryAdded                 Entry added       The new entry added to the soup.
                            to soup or
                            union soup.

[p. 9-16]
Table 9-1        Change messages and associated change data (continued)

changeTypeSymbol            When sent         changeData
'entryRemoved               Entry deleted     A frame having the soup the entry came
                            from soup or      from in its oldSoup slot and the (former)
                            union soup.       entry that was removed in its entry slot. For
                                              example:
                                              {oldSoup:theSoup,entry:theEntry};
'entryChanged               Any change        The changed soup entry.
                            to entry data.
'entryMoved                 Entry moved       A frame having the soup the entry came
                            from one          from in its oldSoup slot and the entry that
                            soup to           moved in its entry slot. For example:
                            another.
                                              {oldSoup:theSoup,entry:theEntry}
'entryReplaced              Entry             A frame holding the entry that was replaced
                            replaced with     in its oldEntry slot and the replacement
                            another.          entry in its entry slot. For example:
                                              {oldEntry:oldOne,entry:newOne}
'soupInfoChanged            Any change        The soup that changed.
                            to soup
                            information
                            frame.
'soupEnters*                Soup              The soup that became available to the
                            becomes           union soup.
                            available to
                            union soup;
                            for example,
                            because card
                            inserted.

[p. 9-17]
Table 9-1        Change messages and associated change data (continued)

changeTypeSymbol            When sent         changeData
'soupLeaves*                Soup              The soup that is no longer available; don’t
                            becomes           use this soup, as it is invalid when this
                            unavailable       message is sent.
                            to union
                            soup; for
                            example,
                            because card
                            removed.
'soupCreated                New soup          The soup that was created.
                            created.
'soupDeleted                Existing soup     The store from which the soup was removed.
                            deleted.
'soupTagsChanged            Several tags      The soup that changed.
                            changed.
                            Send only
                            when tags are
                            added by the
                            AddTags
                            method;
                            otherwise,
                            it’s
                            unnecessary.
'soupIndexAdded             New soup          A frame having the new version of the soup
                            index or tags     in its soup slot and the new index path in its
                            index added.      index slot; for example,
                                              {soup:reIndexedSoup,index:newIndexPath}
'soupIndexRemoved           Existing soup     A frame having the new version of the soup
                            index or tags     in its soup slot and the removed index path
                            index             in its index slot; for example,
                            removed.
                                              {soup:reIndexedSoup,index:indexPath}

[p. 9-18]
Table 9-1        Change messages and associated change data (continued)

changeTypeSymbol                    When sent               changeData
'whatThe                            Multiple                Value is unspecified. Used when it’s
                                    changes to              impractical to report all of the individual
                                    soup, or 1.x            changes to a soup; also used by 1.x
                                    application             applications that still use the obsolete
                                    made change.            BroadCastSoupChange function.
       * This message may not be sent for soups that are not in use. For example, if no cursor object
         references the soup, this message may not be sent.

                    Package Reference Information Frame
                    The GetPkgRefInfo function provides information about a specified
                    package by returning an information frame containing the following slots of
                    interest to NewtonScript developers. Do not rely on the values of any slots in
                    this frame that are not documented here; they are for system use only and
                    subject to change without notice.

                    Slot descriptions
                    size                      An integer specifying the package’s uncompressed size,
                                              expressed in bytes.
                    store                     The store on which the package resides.
                    title                     The string that is the name of the package.
                    version                   The integer that is the version number of the package.
                    timeStamp                 The date and time the package was installed, expressed
                                              as an integer returned by the Time global function.
                    creationDate              An integer specifying the date the package was created.
                    copyProtection Non-nil value specifies that the package is copy
                                   protected.
                    dispatchOnly              Non-nil value specifies that this package is a
                                              dispatch-only package.
                    copyright                 Copyright information string.

[p. 9-19]
compressed            Non-nil value specifies that the package is compressed.
        cmprsdSz              Integer specifying the compressed size of package,
                              expressed in bytes.
        numParts              Integer specifying the number of parts in the package.
        parts                 Array of parts comprising this package. If the package is
                              not active, references to these parts (or objects in them)
                              may be invalid. Do not access parts of inactive packages.
        partTypes             Array of part type symbols; each element in this array
                              specifies the part type of the corresponding element in
                              the parts array.

Data Storage Functions and Methods
        This section describes all Newton data storage functions and methods.
        Methods are listed under the object that defines them or the object on which
        they operate. Global functions are listed under the object on which they
        operate.

        Package Functions and Methods
        A package is an object that encapsulates code, scripts, and resources as a
        Newton application; for more information, see “Packages” (page 11-7) in
        Newton Programmer’s Guide.
        The following functions and methods allow you to work with packages.

        GetPackageNames
        GetPackageNames(store)
        Returns an array having elements that are the names of all packages present
        on the specified store, including inactive (frozen) packages.
        store                 The store this function tests.

[p. 9-20]
GetPackages
GetPackages()
Returns an array of packages currently active in the Newton system. Each
array element is a frame containing the following slots:

Slot descriptions
id                    An integer that identifies this package to the system.
size                  An integer that is the uncompressed size of the package,
                      expressed in bytes.
title                 A string that is the name of the package.
store                 The store on which the package resides.
version               An integer that is the package’s version number.
timeStamp             The time the package was installed, expressed as an
                      integer returned by the Time global function.
copyProtection Non-nil value specifies that this package is not to be
               replicated by the Newton system.

IMPORTANT
Because the current package installation process is not
reentrant, you cannot call the GetPackages function from
your part’s InstallScript function or RemoveScript
function. (The system calls these functions in the process of
installing or removing a package.) ▲

GetPkgRef
GetPkgRef(name, store)
Returns a pkgRef reference to the specified package on the specified store.
name                  The string that is the name of the package.
store                 The store on which the package resides.

[p. 9-21]
GetPkgRefInfo
GetPkgRefInfo(pkgRef)
Returns a frame containing information about the specified package. For a
complete description of this frame, see “Package Reference Information
Frame” (page 9-18).
pkgRef                Package reference specifying the package for which this
                      function returns information.

SuckPackageFromBinary
store:SuckPackageFromBinary(binary, paramFrame)
Creates a package from the specified binary object’s data and installs the new
package on the specified store.
binary                The binary object supplying this package’s data.
paramFrame            The value nil or a frame containing information used
                      to build the package. When this value is non-nil it is a
                      frame that may contain the following slots and values:
                      callbackFrequency
                                The number of bytes to read before
                                executing the callback function again; set
                                to 0 when no callback function is supplied.
                      callback Optional callback routine; set to nil if no
                                callback is supplied. This callback is
                                commonly used for the implementation of
                                a progress indicator. The callback function
                                must be a function object of the form
                                  func(callbackInfo)
                                  begin
                                      //do something w/callbackInfo
                                  end

[p. 9-22]
callbackInfo
                                       A frame containing the following slots:
                                       packageSize
                                                    Number of bytes in the
                                                    package.
                                       numberOfParts
                                                    Number of parts in the
                                                    package.
                                       packageName
                                                    Name of the package.
                                       currentPartNumber
                                                    Index of the part currently
                                                    being read.
                                       amountRead
                                                    Number of bytes of the
                                                    package total read so far.

SuckPackageFromEndpoint
store:SuckPackageFromEndpoint(endPoint, paramFrame)
Creates a package using data read from the specified endpoint and installs
the new package on the specified store.
endPoint              The endpoint supplying this package’s data.
paramFrame            The value nil or a frame containing information used
                      to build the package. This frame may contain the
                      following slots and values:
                      callbackFrequency
                                The number of bytes to read before
                                executing the callback function again; set
                                to 0 when no callback function is supplied.
                      callback Optional callback routine; set to nil if no
                                callback is supplied. This callback is
                                commonly used for the implementation of

[p. 9-23]
a progress indicator. The callback function
                                       must be a function object of the form
                                         func(callbackInfo)
                                         begin
                                             //do something w/callbackInfo
                                         end
                                       callbackInfo
                                       A frame containing the following slots:
                                       packageSize
                                                    Number of bytes in the
                                                    package.
                                       numberOfParts
                                                    Number of parts in the
                                                    package.
                                       packageName
                                                    Name of the package.
                                       currentPartNumber
                                                    Index of the part currently
                                                    being read.
                                       amountRead
                                                    Number of bytes of the
                                                    package total read so far.

IsPackage
IsPackage(obj)
Returns a non-nil value if the object to be tested is a package reference;
otherwise, returns nil.
obj                   The object to be tested.

[p. 9-24]
IsPackageActive
IsPackageActive(pkgRef)
Returns a non-nil value when the specified package is active; otherwise,
returns nil.
pkgRef                A pkgRef reference, as returned by the GetPkgRef
                      global function.

IsValid
IsValid(obj)
Returns the value true if its argument references an object in valid memory.
Returns nil for invalid objects such as references to objects residing on a
card that is no longer available. This function always returns the value true
for immediate objects. (For a complete list of NewtonScript immediate
objects, see The NewtonScript Programming Language.) Note that soup and
store objects supply their own IsValid methods; do not use the global
function IsValid to test these kinds of objects.
obj                   The object to be tested.
▲ WA R N I N G
This function tests only whether the object passed as its
argument resides in valid memory; it does not follow
references that the object may contain. Thus, its use does not
cause the display of the “Newton needs the card” slip.
However, if the object to be tested is a frame containing a
slot that references an object on a storage card that has been
removed, the frame itself may test valid even though it
contains an invalid reference. In this situation, you would
need to use the IsValid function to test each slot in the
frame recursively to find the slot containing the invalid
reference. ▲

[p. 9-25]
ObjectPkgRef
ObjectPkgRef(obj)
Returns a package reference to the package containing the specified object.
This function returns nil if the object does not reside in a package or the
object is a NewtonScript immediate. (For a complete list of NewtonScript
immediate objects, see The NewtonScript Programming Language.)
obj                   The NewtonScript object to be tested.

MarkPackageBusy
MarkPackageBusy(pkgRef, appName, reason)
Marks the specified package as busy. Any attempt to perform an operation
that deactivates a busy package (such as moving or removing it) causes the
display of a warning that allows the user to cancel the operation before the
package is deactivated. However, if the user proceeds with the operation that
deactivates the busy package, your application must handle resultant error
conditions gracefully. This function’s return value is unspecified.
You should mark a package as busy if its deactivation will cause serious
problems; for example, a store part that provides critical data may be marked
busy while it is in use. To avoid inconveniencing the user, you must call the
MarkPackageNotBusy function as soon as possible after calling the
MarkPackageBusy function.
pkgRef                The package on which this function operates. This value
                      is a package reference returned by the GetPkgRef
                      global function.
appName               String describing the entity requiring the package.
                      Usually this value is the string returned by the
                      GetAppName function.
reason                Warning string displayed to the user.

[p. 9-26]
MarkPackageNotBusy
MarkPackageNotBusy(pkgRef)
Reverses the effects of the MarkPackageBusy function. This function’s
return value is unspecified. To avoid inconveniencing the user, you must call
the MarkPackageNotBusy function as soon as possible after calling the
MarkPackageBusy function.
pkgRef                The package on which this function operates. This value
                      is a package reference returned by the GetPkgRef
                      global function.

SafeMovePackage
SafeMovePackage(pkgRef, destStore)
Moves the specified package to the specified store. If the package is busy, this
function warns the user to cancel the operation before deactivating the
package. (Moving a package requires that it be deactivated, moved, then
reactivated.) This function’s return value is unspecified.
pkgRef                The package on which this function operates. This value
                      is a package reference returned by the GetPkgRef
                      global function.
destStore             The store to which the specified package is moved.

▲ WA R N I N G
Do not call this function from your application part’s
InstallScript function or RemoveScript function. ▲

SafeRemovePackage
SafeRemovePackage(pkgRef)
Removes the specified package. If the package is busy, this function warns
the user to cancel the operation before deactivating the package. (Removing
a package requires that it be deactivated first.) This function’s return value is
unspecified.

[p. 9-27]
▲ WA R N I N G
Do not call this function from your application part’s
InstallScript function or RemoveScript function. ▲
pkgRef                The package on which this function operates. This value
                      is a package reference returned by the GetPkgRef
                      global function.

SafeFreezePackage
SafeFreezePackage(pkgRef)
Deactivates the specified package until it is activated by the ThawPackage
function. The SafeFreezePackage function’s return value is unspecified.

▲ WA R N I N G
Do not call this function from your application part’s
InstallScript function or RemoveScript function. ▲
pkgRef                The package on which this function operates. This value
                      is a package reference returned by the GetPkgRef
                      global function.

ThawPackage
ThawPackage(pkgRef)
Reverses the effects of the SafeFreezePackage function. The
ThawPackage function’s return value is unspecified.
pkgRef                The package on which this function operates. This value
                      is a package reference returned by the GetPkgRef
                      global function. The package this value represents must
                      have been deactivated previously by the
                      SafeFreezePackage function.

[p. 9-28]
Store Functions and Methods
A store is a logical data repository on a physical storage device. For more
information, see “Introduction to Data Storage Objects” (page 11-2) and
“Stores” (page 11-6) in Newton Programmer’s Guide.
You can use the functions and methods described in this section to
■   get information about currently available stores
■   get and set the information frame that describes the store and its contents
■   create soups
■   write soups and packages to a store
■   get lists of soups present on a store
■   execute multiple operations as a single transaction with respect to a store

AtomicAction
store:AtomicAction(myAction)
Executes the myAction function as a transaction, meaning that if its
operations do not all succeed, the changes to store caused by myAction are
undone and the store is returned to the state it was in before the myAction
function executed.
In order to provide this service, the system caches the changes made by the
myAction function before making them permanent. Therefore, you must
avoid doing large amounts of work from within the myAction function or the
AtomicAction method will fail due to insufficient cache space.
Changing a small number of logically related entries falls within this
method’s intended use, while changing every entry in a soup does not. For
example, you might change the Names soup entries for the company name
of all the members of a company as an atomic action—that way, if an error
occurs, you are ensured that the entries are not left in an inconsistent state
(where some members of the company have the old name and some have the
new name).

[p. 9-29]
myAction              Application-defined function object accepting no
                      arguments.

BusyAction
store:BusyAction(appSymbol, appName, myAction)
Calls the myAction function object with the store marked busy until the
myAction function returns. Unlocking the card switch on a store marked busy
causes the “Newton needs the card…” slip to be displayed. The
BusyAction method returns the result of the action function.
appSymbol             Unique symbol identifying the application that posted
                      the busy action.
appName               String displayed in the “Newton needs the card…” slip
                      as the user-visible name of the application that posted
                      the busy action.
myAction              Application-defined function object accepting no
                      arguments. The system calls this function with the store
                      marked busy until the function returns.

CheckWriteProtect
store:CheckWriteProtect()
Throws an exception if the store is locked or in ROM. The return value of this
method is unspecified.
This method throws |evt.ex.fr.store|(-48020) when the store is in
ROM. If the store is not in ROM, but is write protected, this method throws
|evt.ex.fr.store|(-10605). Contrast with the IsReadOnly store
method, which returns a non-nil value when a specified store can’t be
written.
You can use this function to test whether the store can be written before
executing lengthy operations. For an operation that completes quickly, you
may prefer to attempt the operation and catch exceptions as they occur. The
following code fragment provides an example of the use of this function:

[p. 9-30]
//exit if we can’t write
myStore:CheckWriteProtect();
// perform potentially lengthy operation
local mySpecialFn := func ()
   begin
      myUSoup := GetUnionSoupAlways(ROM_CardfileSoupName);
      myCurs := myUsoup:Query({beginKey: "Apple", endKey:"Apple");
      while e := myCurs:Entry() do
         // do something to every "Apple" entry here
   end;
myStore:BusyAction('|myApp:mySig|,
                     GetAppName('|myApp:mySig|),
                     mySpecialFn);

           CreateSoupXmit
           store:CreateSoupXmit(soupName, indexArray, changeSym)
          Creates a soup called soupName on the specified store, returns a reference to
          the newly created soup object, and transmits a soup change notification. Any
          existing union soups with the same name are updated to include the newly
          created soup, as are any existing cursors. The soup this method creates does
          not have a soup information frame.
          soupName               A case-insensitive string up to 39 characters long that
                                 specifies the name with which the soup is to be created.
                                 This name must be unique among all soups on the store.
          indexArray             An array of index specification frames or nil. For more
                                 information, see “Indexes” (page 11-8) in Newton
                                 Programmer’s Guide, For detailed descriptions of various
                                 kinds of index spec frames, see “Single-Slot Index
                                 Specification Frame” (page 9-5), “Multiple-Slot Index
                                 Specification Frame” (page 9-6), and “Tags Index
                                 Specification Frame” (page 9-8) in Newton Programmer’s
                                 Reference.

[p. 9-31]
changeSym             A unique symbol identifying the application that
                      created the soup; usually this value is the application
                      symbol or some variation on it. Pass nil as the value of
                      this parameter to avoid transmitting a soup change
                      notification.

Erase
store:Erase()
Erases all contents of the specified store. This method’s return value is
unspecified.

GetAllInfo
store:GetAllInfo()
Returns the store’s information frame. This special-purpose method is
intended for use by backup/restore applications only; most applications
need not use it. Unless an application stores data in this frame, it may not
exist on every store. Applications can use the GetInfo store method to get
their own slot from the store’s information frame. For more information, see
the description of the GetInfo method.

GetInfo
store:GetInfo(slotSymbol)
Returns the contents of the specified slot in the store’s information frame.
Unless an application stores data in it, the information frame may not exist
on every store. This function returns nil if the store information frame does
not exist. Applications can create a slot in the information frame to store card
data, such as the last time the application encountered a particular card. For
more information, see the description of the store:SetInfo method.
slotSymbol            The slot to be returned. This value must be a symbol.
                      Applications should create only a single slot in the store
                      information frame and should store minimal amounts
                      of data in it.

[p. 9-32]
GetDefaultStore
GetDefaultStore()
Returns a reference to the store on which new items are created by default.
The default store is specified by the user.

GetSignature
store:GetSignature()
Returns an integer that is the store’s signature. The store signature is a
pseudo-random integer assigned by the system when the store object is
created.

GetName
store:GetName()
Returns the name of the specified store as a string value.

GetSoup
store:GetSoup(soupNameString)
Returns the specified soup object from the specified store. If the soup doesn’t
exist, this method returns the value nil. You can use this method to retrieve
a union soup’s members one at a time but you cannot use this method to
retrieve a union soup object; use the GetUnionSoupAlways method for this
purpose.
soupNameString        The name of the soup to retrieve, as specified by the
                      name slot of the soup definition frame used to create the
                      soup.
The following code fragment uses the GetSoup method to retrieve the
"mySoup:mySig" soup from the internal store:

local mySoup := GetStores()[0]:GetSoup("mySoup:mySig");
// make sure result is a valid soup
if mySoup:IsValid() then
   // do something

[p. 9-33]
GetSoupNames
store:GetSoupNames()
Returns an array of strings that are the names of the soups on the specified
store.

GetStores
GetStores()
Returns an array containing references to all existing stores. Do not modify
this array. The elements of this array are store objects to which you can send
the messages described in the rest of this section. The element occupying the
first position in the array this function returns (GetStores()[0]) is always
the internal store; however, the meaning of the positions occupied by other
stores in this array cannot be relied upon.

HasSoup
store:HasSoup(soupName)
Returns a non-nil value if the store specified by store contains the soup
having the name specified by soupName; otherwise, returns nil.
soupName              A string that is the name of the soup for which this
                      method tests.

IsReadOnly
store:IsReadOnly()
Returns a non-nil value if the specified store cannot be written (it could be
on a card that is write protected), and returns nil if the store can be written.

IsValid
store:IsValid()
Returns true if the store can be used. A store becomes invalid when it is
removed, such as when the storage card on which it resides is removed.

[p. 9-34]
SetDefaultStore
SetDefaultStore(newDefaultStore)// platform file function
Sets the default store as specified and returns a reference to the new default
store. Applications should respect the user’s default store preferences rather
than change them. Do not change any user preferences without obtaining
confirmation from the user.

IMPORTANT
This function is not defined in all ROM versions and may be
supplied by the NTK Platform file. Call it using this syntax:
call kSetDefaultStoreFunc with (newDefaultStore);
 ▲

newDefaultStore       A reference to the store to be set as default.

SetInfo
store:SetInfo(slotSymbol,value)
Sets the value of the specified slot in the store’s information frame. If the slot
does not exist, this function creates it and sets it to the specified value. This
method’s return value is unspecified.
Applications can create a slot in the information frame to store card data,
such as the last time the application encountered a particular card. Because
the store information frame is shared by all applications, it is strongly
recommended that your application follow the same guidelines for creating
its slot in the store information frame as for creating a slot in another
application’s soup.

IMPORTANT
Values passed to this function must be wrapped in calls to
the EnsureInternal function to avoid unnecessary
appearances of the “Newton need the card…” slip. ▲
slotSymbol            The slot to be set (or created if necessary). This value
                      must be a symbol. Applications should create only a

[p. 9-35]
single slot in the store information frame and should
                      store minimal amounts of data in it. To help avoid
                      name-space collisions with other slots in the store
                      information frame, the name of this slot must be
                      suffixed with your developer signature.
value                 The value to be stored in the specified slot.

SetName
store:SetName(storeNameString)
Sets the name of the specified store to the storeNameString value and returns
the new name of the store. This special-purpose method is intended for use
only by backup/restore applications. This method’s return value is
unspecified.
storeNameString       String that is the store’s new name.

TotalSize
store:TotalSize()
Returns the total size in bytes of the physical medium on which the specified
store resides.

UsedSize
store:UsedSize()
Returns the number of bytes used in the store.

Soup Functions and Methods
A soup is an opaque object that provides a persistent, dynamic repository for
data. Unless removed intentionally, soups remain resident on the Newton
device even when the application that owns them is removed. A union soup
object represents multiple same-named soups as a single entity, regardless of
their locations on various physical stores.

[p. 9-36]
The only NewtonScript object you can save in a soup is a frame; however,
any slot in a frame can hold any NewtonScript data type and multiple data
types can reside in a single frame. The system does not impose any
limitations on the number of frames or the kinds of data that may reside in a
soup. Frames added to soups must be self-contained; that is, they should not
hold references to other data structures.
For more information, see the following sections in Newton Programmer’s
Guide: “Introduction to Data Storage Objects” (page 11-2), “Soups”
(page 11-7), and “Entries” (page 11-17).
The functions and methods described in this section allow you to
■   obtain a list of soups present on a specified store
■   create soups and union soups
■   make copies of soups
■   write soups and packages to a specified store.
■   get information about currently available soups and union soups
■   get and set the information frame that describes a soup

RegUnionSoup
RegUnionSoup(appSymbol, soupDef);
Registers the specified soup definition for use by union soup methods that
create soups automatically. This method returns the union soup named by
the soupDef soup definition or creates a new union soup from that definition,
as necessary.
appSymbol              Unique symbol identifying the application to which this
                       soup belongs.
soupDef                A soup definition frame, as specified in “Soup
                       Definition Frame” beginning on page 9-2.

[p. 9-37]
UnRegUnionSoup
UnRegUnionSoup(name, appSymbol);
Unregisters the specified soup definition with the system. The return value
of this method is unspecified; do not rely on this value.
name                   The name of the soup to unregister.
appSymbol             Unique symbol identifying the application to which this
                      soup belongs.

GetUnionSoupAlways
GetUnionSoupAlways(soupNameString)
Returns the union soup object named by the value of the soupNameString
parameter. This function never returns nil; if necessary, it creates a new
union soup from the registered soup definition that has soupNameString in its
name slot. For more information, see “Using Newton Data Storage Objects”
(page 11-25) in Newton Programmer’s Guide.
soupNameString        The name of the union soup to be retrieved, as specified
                      by the name slot in its soup definition frame.

Query
soupOrUSoup:Query(querySpec)
Returns a cursor that iterates over the set of soupOrUSoup entries satisfying
the querySpec query specification.
soupOrUSoup           A valid reference to a soup object as returned by the
                      GetSoup store method or a union soup object as
                      returned by the RegUnionSoup or
                      GetUnionSoupAlways global functions.
querySpec             A query specification frame, as described in “Query
                      Specification Frame” beginning on page 9-9.

[p. 9-38]
AddToDefaultStoreXmit
uSoup:AddToDefaultStoreXmit(frame, changeSym)
Adds the specified frame to the specified union soup and transmits a soup
change notification message. If necessary, this method creates the member
soup to which the frame is added. This method returns the new entry it
creates when the frame is added successfully and throws an exception if the
frame cannot be added. The frame is added to the appropriate member of the
specified union soup according to the user’s default store preferences. (The
user can specify either the internal store or a store on a storage card as the
default store.)

IMPORTANT
The AddToDefaultStoreXmit method modifies the frame
argument destructively. For more information, see “Adding
Entries to Soups” (page 11-35) in Newton Programmer’s
Guide. ▲
frame                 The frame to be made into an entry in the specified
                      union soup. This frame must be not be read-only.
changeSym             A unique symbol specifying the application that added
                      the entry; usually this value is the application symbol or
                      some variation on it. Pass nil as the value of this
                      parameter to avoid transmitting a soup change
                      notification.

AddToStoreXmit
uSoup:AddToStoreXmit(frame, store, changeSym)
Adds the specified frame to the member of the specified union soup on the
specified store and transmits a soup change notification message. If
necessary, this method creates the member soup to which the frame is added.

[p. 9-39]
This method returns the new entry it creates when the frame is added
successfully and throws an exception if the frame cannot be added.
frame                 The frame to be made into an entry in the specified soup.
store                 The store containing the union soup member to which
                      this method adds the specified frame as an entry.
changeSym             A unique symbol specifying the application that added
                      the entry; usually this value is the application symbol or
                      some variation on it. Pass nil for the value of this
                      parameter to avoid transmitting a soup change
                      notification.

IMPORTANT
The AddToStoreXmit method modifies the frame argument
destructively. For more information, see “Adding Entries to
Soups” (page 11-35) in Newton Programmer’s Guide. ▲

AddFlushedXmit
soupOrUSoup:AddFlushedXmit(frameOrEntry, changeSym)
Adds the specified frame or entry to the specified soup, returns the newly
added entry, and transmits a soup change notification message. The
AddFlushedXmit method is similar to the AddXmit soup method, except
that the AddFlushedXmit method does not create a cached entry. This
method is intended for use in adding entries that won’t be accessed again for
awhile (accessing the entry creates the cached entry). For example, you could
seed a soup with initial values by calling the AddFlushedXmit method
from within a loop in your soup’s optional initHook method.
frameOrEntry          The frame or entry to be added to the specified soup as
                      an entry.
changeSym             A unique symbol specifying the application that added
                      the entry; usually this value is the application symbol or
                      some variation on it. Pass nil for the value of this
                      parameter to avoid transmitting a soup change
                      notification.

[p. 9-40]
AddToStoreFlushedXmit
uSoup:AddToStoreFlushedXmit(frameOrEntry, store, changeSym)
Adds the specified frame or entry to the member of the specified union soup
on the specified store, returns the newly added entry, and transmits a soup
change notification message. The AddToStoreFlushedXmit method is
similar to the AddToStoreXmit soup method; however, the
AddToStoreFlushedXmit method does not create a cached entry, nor does
it EnsureInternal the frame presented as its argument.
This method is intended for use in adding entries that won’t be accessed for
awhile (accessing the entry creates the cached entry). For example, you could
seed a soup on a specified store with initial values by calling the
AddToStoreFlushedXmit method from within a loop in your soup’s
optional initHook method.

IMPORTANT
The AddToStoreFlushedXmit method modifies the frame
argument destructively. For more information, see “Adding
Entries to Soups” (page 11-35) in Newton Programmer’s
Guide. ▲
frameOrEntry          The frame or entry to be added to the specified soup as
                      an entry.
store                 The store containing the union soup member to which
                      this method adds the specified frame as an entry.
changeSym             A unique symbol specifying the application that added
                      the entry; usually this value is the application symbol or
                      some variation on it. Pass nil as this parameter’s value
                      to avoid transmitting a soup change notification.

AddXmit
soup:AddXmit(frame, changeSym)
Adds the specified frame to the specified soup, returns the new entry created
from this frame, and transmits a change notification.

[p. 9-41]
IMPORTANT
The AddXmit method modifies the frame argument
destructively. For more information, see “Adding Entries to
Soups” (page 11-35) in Newton Programmer’s Guide. ▲
frame                 The frame to be made into an entry in the specified soup.
changeSym             A unique symbol specifying the application that added
                      the entry; usually this value is the application symbol or
                      some variation on it. Pass nil as this parameter’s value
                      to avoid transmitting a soup change notification.

GetMember
uSoup:GetMember(store)
Returns the specified union soup member (single soup) from the specified
store, creating that soup if it doesn’t already exist.

IsValid
soup:IsValid()
Returns true if the soup can be used. A soup object becomes invalid when
the store on which it resides is removed, such as when a card is removed, or
when the soup itself is deleted.

GetSoupList
uSoup:GetSoupList()
Returns an array of soups comprising the specified union soup.

GetSoupDef
GetSoupDef(soupOrUSoupName)
Returns the soup definition frame for the specified soup.
soupOrUSoupName The name of the soup or union soup for which this
                function retrieves the soup definition.

[p. 9-42]
CopyEntriesXmit
soup:CopyEntriesXmit(destSoup, changeSym)
Copies the entries in the source soup to the destination soup and transmits a
change notification. The copied entries preserve the values of the original
entries’ unique identifiers. This method’s return value is unspecified.
destSoup              The soup in which the copied entries are written. This
                      soup must be empty; this function does not check for
                      duplicate entries in this soup. This soup must not be a
                      union soup; if it is, this method throws a “cant copy to
                      union soup” exception
                      |evt.ex.fr.store|(-48015).
changeSym             A unique symbol identifying the application that copied
                      the entries; usually this value is the application symbol
                      or some variation on it. Pass nil for the value of this
                      parameter to avoid transmitting a soup change
                      notification.

AddIndexXmit
soupOrUsoup:AddIndexXmit(indexSpec, changeSym)
Adds an index to the specified soup or union soup and transmits a soup
change notification. If this message is sent to a union soup, the index is
added to all soups in the union. If the specified soup or union soup resides
on a read-only store, this method throws a “store is in ROM” exception
|evt.ex.fr.store|( -48020). This method’s return value is unspecified.

[p. 9-43]
▲ WA R N I N G
Each soup has only one tags index; if you add a tags index to
a soup or union soup that already has one, it replaces the
original tags index.
You cannot query a union soup on an index not present in all
its member soups. Sending the AddIndexXmit message to a
union soup adds the specified index to all soups currently
available to the union; however, any soup introduced to the
union subsequently has only its original complement of
indexes, which may not include the index this method
added. Similarly, any member soup created by the system
has only the indexes specified by its soup definition, which
may not include the index this method added. ▲
indexSpec             An index specification frame. For detailed descriptions
                      of various kinds of index spec frames, see “Data
                      Structures” beginning on page 9-1.
changeSym             A unique symbol identifying the application that added
                      the index; usually this value is the application symbol
                      or some variation on it. Pass nil as the value of this
                      parameter to avoid transmitting a soup change
                      notification.

GetAllInfo
soup:GetAllInfo()
Returns the soup’s information frame. Unless an application stores data in
this frame, it may not exist in every soup. This special-purpose method is
intended for use by backup/restore applications only; most applications
need not use it. Applications can use the GetInfo method to get their own
slot from the soup information frame. For more information, see the
description of the GetInfo method on page 9-44. See also “Soup
Compatibility Information” (page 11-21) in Newton Programmer’s Guide.

[p. 9-44]
GetIndexes
soup:GetIndexes()
Returns an array of index specification frames corresponding to the indexes
that exist in the soup.

GetInfo
soup:GetInfo(slotSymbol)
Returns the contents of the specified slot in the soup’s information frame;
this function returns nil if the slot does not exist.
soup                  The soup having the information frame to be returned;
                      it must be a single soup, not a union soup. This method
                      is undefined for union soups.
slotSymbol            The slot to be returned. This value must be a symbol.

GetName
soupOrUsoup:GetName()
Returns a string that is the name of the soup or union soup object to which
this message is sent.

GetNextUid
soup:GetNextUid()
Returns the unique identifier to be assigned to the next entry added to the
soup. This special-purpose method is intended for use by backup/restore
applications. Because the methods that add entries to soups or union soups
assign these identifiers automatically, most applications do not need to use
the GetNextUid method.

GetSignature
soup:GetSignature()
Returns an integer that is the signature for the soup. The signature is a
random integer that identifies the soup uniquely to the system; it is assigned

[p. 9-45]
by the system when the soup is created. You can use this value to determine
whether a soup was replaced with another having the same name.

GetSize
soupOrUsoup:GetSize()
Returns the size of the specified soup, expressed in bytes.

GetStore
soup:GetStore()
Returns a reference to the store on which the specified soup resides.

IsSoupEntry
IsSoupEntry(object)
Returns true if the data object passed to this function is a soup entry;
otherwise, returns nil.
object                The object to be tested.

MakeKey
soup:MakeKey(string, indexPath)
Constructs the index key that would be used for one or more specified values.
You can use this method to determine precisely the index key used for a
specified string; under the following conditions, a string may not match its
key exactly:
■   Keys of type 'string are truncated after 39 Unicode characters.
■   Ink data is stripped from 'string keys.
■   Subkeys in multiple-slot indexes may be truncated or missing when the
    total key size is greater than 80 bytes.

[p. 9-46]
For code examples, see “Limitations of Index Keys” (page 11-52) in Newton
Programmer’s Guide.
string                The string for which this method constructs an index
                      key. This string need not exist in the soup to which the
                      MakeKey message is sent. When soup has a multiple-slot
                      index, the value of this parameter can be an array of
                      strings; otherwise, this value must be a single string.
                      Missing elements are presumed to be nil values. When
                      the value of this parameter is an array, each of its
                      elements must hold the data type specified by the
                      corresponding element of the indexPath array.
indexPath             The index path associated with the key value specified
                      by the value of the string parameter. This value must
                      represent a valid index path in the soup to which the
                      MakeKey message is sent. When soup has a multiple-slot
                      index, the value of the indexPath parameter can be an
                      array of index paths corresponding to the elements of
                      the array passed as the value of the string parameter;
                      otherwise, the value of the indexPath parameter must be
                      a single index path. When making a key for use with a
                      multiple-slot index, the indexPath parameter must
                      specify all the slots indexed by a particular multiple-slot
                      index in the same order as used to generate the index. If
                      the value of this parameter is missing any of the paths
                      indexed by a multiple-slot index on the soup, or any of
                      the paths do not appear in the same order as in the
                      index spec used to generate the multiple-slot index, this
                      method throws the “Soup index does not
                      exist”|evt.ex.fr.store|(-48013) exception.

RemoveAllEntriesXmit
soup:RemoveAllEntriesXmit(changeSym)
Deletes all entries from the specified soup and transmits a change
notification. The soup object to which this message is sent must be a single

[p. 9-47]
soup; this method is not implemented for union soups. This method’s return
value is unspecified.
changeSym             A unique symbol identifying the application that
                      removed the entries; usually this value is the application
                      symbol or some variation on it. Pass nil for the value
                      of this parameter to avoid transmitting a soup change
                      notification.

RemoveFromStoreXmit
soup:RemoveFromStoreXmit(changeSym)
Removes the specified soup from its store, deletes all of its entries, and sends
a soup change notification. This method cannot be used on a union soup.
This method’s return value is unspecified.
changeSym             A unique symbol identifying the application that
                      removed the soup; usually this value is the application
                      symbol or some variation on it. Pass nil for the value
                      of this parameter to avoid transmitting a soup change
                      notification.

RemoveIndexXmit
soupOrUsoup:RemoveIndexXmit(indexPath, changeSym)
Removes an index from the specified soup or union soup object and
transmits a soup change notification. This method’s return value is
unspecified.

[p. 9-48]
▲ WA R N I N G
You cannot query a union soup on an index that is not
present in all of its member soups. Sending the
RemoveIndexXmit message to a union soup removes the
specified index from all soups currently in the union.
However, any soup introduced subsequently to the union
has its original complement of indexes, which may include
the one this method removed. Similarly, any member soup
created subsequently by the system is created with the
indexes specified in its soup definition, which may include
the index this method removed from other members. ▲
indexPath             The path expression on which the index to remove was
                      generated; that is, the same index path used to create
                      the index.
changeSym             A unique symbol identifying the application that
                      removed the index; usually this value is the application
                      symbol or some variation on it. Pass nil for the value
                      of this parameter to avoid transmitting a soup change
                      notification.

AddWithUniqueIDXmit
soup:AddWithUniqueIDXmit(entry, changeSym)
Adds the entry frame to the specified soup as a soup entry having the unique
identifier specified in the entry frame, returns the newly added entry, and
transmits a soup change notification. This method throws an exception if the
specified unique identifier is already used by an entry in the destination
soup.
This special-purpose function is intended only for restoration of soup
data; most applications should not use it. Normally, applications use
the soup:AddXmit method to add a frame to a specified soup. The
soup:AddXmit method generates a new unique identifier for the entry
it adds.

[p. 9-49]
entry                 The entry to be added to the specified soup. This value
                      must be a soup entry rather than a normal frame.
changeSym             A unique symbol identifying the application that added
                      the entry; usually this value is the application symbol or
                      some variation on it. Pass nil for the value of this
                      parameter to avoid transmitting a soup change
                      notification.

SetAllInfoXmit
soup:SetAllInfoXmit(frame, changeSym)
Writes the specified frame as the soup’s information frame and transmits a
soup change notification. This method’s return value is unspecified.
This special-purpose method is intended for use by backup/restore
applications only; most applications need not use it. Instead, applications
should use the soup:SetInfoXmit method to store data in a single slot in
the soup information frame. For more information, see the description of the
SetInfoXmit method (page 9-50).
▲ WA R N I N G
The soup information frame holds the soup definition frame
used to create the soup. Loss of the soup definition frame
can lead to the presence of a null union soup. For more
information, see “Null Union Soups” (page 11-23) in Newton
Programmer’s Guide. ▲
frame                 The frame to be written as the soup’s information frame.
changeSym             A unique symbol identifying the application that
                      changed the soup information frame; usually this value
                      is the application symbol or some variation on it. Pass
                      nil for the value of this parameter to avoid
                      transmitting a soup change notification.

[p. 9-50]
SetInfoXmit
soup:SetInfoXmit(slotSymbol, value, changeSym)
Sets the value of the specified slot in the soup information frame and
transmits a soup change notification. If the slot does not exist, this function
creates it and sets it to the specified value. This method’s return value is
unspecified.
slotSymbol            The slot to be set (or created if necessary). This value
                      must be a symbol. Applications should create only a
                      single slot in the soup information frame and should
                      store minimal amounts of data in this slot. To avoid
                      name-space collisions with other slots in the soup
                      information frame, it is strongly recommended that you
                      incorporate your unique developer signature in this
                      name.
                      For more information, see “Soup Information Frame”
                      (page 11-22) and “Making Changes to Other
                      Applications’ Soups” (page 11-37) in Newton
                      Programmer’s Guide.
value                 The value to be stored in the specified slot.
changeSym             A unique symbol identifying the application that
                      changed the soup information frame; usually this value
                      is the application symbol or some variation on it. Pass
                      nil for the value of this parameter to avoid
                      transmitting a soup change notification.

SetName
soup:SetName(soupNameString)
Sets the name of the soup to the soupNameString string. This method’s return
value is unspecified. If you try to set the name to an invalid value (for
example, one already in use) this method throws an exception. Generally,
you should avoid changing the names of soups (even your own), because
other applications may be using them.
soupNameString        The string that is the soup’s new name.

[p. 9-51]
▲ WA R N I N G
Do not under any circumstances change the names of the
built-in soups. ▲

CreateSoupFromSoupDef
CreateSoupFromSoupDef(soupDef, store, changeSym)
Creates a single soup on the specified store using the specified soup
definition, transmits a 'soupChanged notification and returns a reference to
the new soup. Normally, plain soups like the one returned by this function
are created by methods that add entries to union soups.
soupDef                The soup definition used to create the new soup.
store                 The store on which to create the new soup.
changeSym             A unique symbol identifying the application that
                      created the new soup; usually this value is the
                      application symbol or some variation on it. Pass nil as
                      the value of this parameter to avoid transmitting a soup
                      change notification.

SupplantSoupDef
SupplantSoupDef(soup, soupDef)// platform file function
Installs the specified soup definition in the specified single soup. This
method’s return value is unspecified.

▲ WA R N I N G
Changing a soup definition frame is not recommended. Use
this function only if you know that what you are attempting
to do will not cause errors or undesirable side effects. ▲

[p. 9-52]
IMPORTANT
This function is not defined in all ROM versions and may be
supplied by the NTK Platform file. Call it using this syntax:
call kSupplantSoupDefFunc with (soup, soupDef) ;
 ▲

soup                  The soup on which this method operates. This object
                      must be a soup, not a union soup.
soupDef               The soup definition frame this method installs.
The SupplantSoupDef function works on single soups only, not on union
soups. You can use the union soup method GetSoupList to retrieve a list of
the member soups currently available to a specified union soup.
You can use the SupplantSoupDef function to
■   Change the user-visible information for a specified soup. For example,
    you could use this function to change the string that the Extras Drawer
    displays as the soup’s name.
■   Add a soup definition frame to a soup that lacks one. For example, soups
    created by system software prior to version 2.0 do not have soup
    definition frames.
■   Replace the soup definition frame in a soup that already has one. Note
    that this may cause inconsistencies with other soups in the union that can
    lead to unstable behavior.

Note
This function does not change the soup definition currently
registered with the system—it changes only the local copy of
the definition held by a soup created from that definition. To
change a soup definition registered with the system, you
must replace it completely. To do so, first call the
UnRegUnionSoup function to unregister the current soup
definition, and then call the RegUnionSoup function to
register the new soup definition. ◆
Because most of the information in a soup definition frame is used only
when the system creates a new soup, the appropriate usage of the
SupplantSoupDef function is limited. For example, although you can use

[p. 9-53]
this method to change the indexes a soup definition specifies for new soups,
           the actual indexes in existing soups are not updated by this method. Soups
           created subsequently from this definition may not have the same
           complement of indexes as other soups in their union, which may cause
           operations on the union soup to fail. Exercise extreme caution when using
           this method for any purpose.
           The following code fragment provides an example of the proper use of this
           function. Note that because this function is supplied by the Newton 2.0
           platform file, it must be called using the call kFnNameFunc with ()
           syntax shown in the example:

// unregister old definition
UnRegUnionSoup("mySoup:mySig",'|MyApp:MySig|);
// register new version of soup definition
// assume myNewSoupDef is valid
local uSoup := RegUnionSoup('|MyApp:MySig|, myNewSoupDef);
// update existing soups
foreach member in uSoup:GetSoupList() do
   begin
      call kSupplantSoupDefFunc with (member, myNewSoupDef);
   // perform other housekeeping such as adding or removing indexes
   end;

          GetIndexesModTime
          soup:GetIndexesModTime()
          Returns the time when the soup indexes were last changed, expressed in the
          system’s internal time format as returned by the Time function. Soup index
          information is set when the soup is created or restored; when indexes are
          added or removed; and when indexed soup entries are added, deleted, or
          changed.

[p. 9-54]
GetInfoModTime
soup:GetInfoModTime()
Returns the time when the soup info was last changed. Values in the soup
information frame are set when the soup is created or restored. These values
may also be changed by the SetInfoXmit and SetAllInfoXmit soup
methods.

Soup Change Notification Functions
These functions allow you to register and unregister callback functions that
the system executes when a specified soup changes in some way; for
example, when soup entries are added or removed, when the soup itself is
created or removed, and so on.

RegSoupChange
RegSoupChange(soupName,callbackID,callBackFn)
Registers a callback function to be executed whenever the specified soup
changes. This function’s return value is unspecified.
soupName              A string that is the name of the soup that changed.
callbackID            A unique symbol identifying the callBackFn function to
                      the soup change mechanism. Because this symbol must
                      be unique among the symbols registered with this soup,
                      this value normally includes your application’s
                      application symbol or some variation on it.

▲ WA R N I N G
The callBackFn function must not call the RegSoupChange
or UnRegSoupChange functions. ▲
callBackFn            A function executed when the specified soup changes.
                      The current system ignores the value this function
                      returns; however, it is recommended that this function
                      return the value nil. This function must not call either
                      of the RegSoupChange or UnRegSoupChange

[p. 9-55]
functions. For a detailed description of this function, see
                      “Callback Functions for Soup Change Notification”
                      beginning on page 9-14.

UnRegSoupChange
UnRegSoupChange(soupName,callbackID)
Unregisters the specified callback function with the soup change notification
service for the specified soup only. This function’s return value is unspecified.
soupName              A string that is the name of the soup that changed.
callbackID            A unique symbol identifying the callBackFn function to
                      the soup change mechanism. Because this symbol must
                      be unique among the symbols registered with this soup,
                      this value normally includes your application’s
                      application symbol or some variation on it.

XmitSoupChange
XmitSoupChange(soupName,appSymbol,changeType,changeData)
Notifies applications registered with the soup change mechanism that the
specified soup has changed. Use this function when you don’t want to
transmit separate notifications for every change to a soup, or to send change
notifications on older Newton devices.
soupName              A string that is the name of the soup that changed.
appSymbol             Unique symbol identifying the application that caused
                      the change.
changeType            A symbol indicating the kind of change that occurred;
                      this value must be one of the symbols listed in Table 9-1
                      (page 9-15).
changeData            The data that changed. The data passed as this
                      argument varies according to the value of the
                      changeType parameter; see Table 9-1 (page 9-15) for more
                      information.

[p. 9-56]
Store Part Functions
A store part is an object that encapsulates a read-only store. Because you can
build store parts into application packages, a store part is sometimes referred
to as a package store. For more information, see “Parts” (page 12-3) in
Newton Programmer’s Guide.
This section describes functions that can be used to work with store parts.

GetPackageStore
GetPackageStore(name)
Returns the package store having the specified name; otherwise, returns nil.
As always in NewtonScript, string comparison is not case sensitive. When
more than one currently available store has the specified name, this
function’s behavior is unspecified.
name                  String that is the name of the package store to retrieve.

GetPackageStores
GetPackageStores()
Returns an array of all available package stores.
▲ WA R N I N G
Do not modify the array this function returns. ▲

Methods for Manipulating Tags
A tag is an optional developer-defined symbol used to mark one or more
soup entries. Each soup can contain a maximum of 624 tags. The system
treats missing tags as nil values.
Tags reside in a developer-specified slot that can be indexed, with the results
stored in a special index called the tags index. The tags index is used to select
soup entries according to their associated symbolic values without reading
the entries themselves into memory; for example, one could select the subset
of entries tagged 'business from the ROM_CardfileSoupName soup.
Note that the system allows only one tags index per soup.

[p. 9-57]
For more information, see “Indexes” (page 11-8) in Newton Programmer’s
Guide.
The methods described here allow you to add, remove, and modify tags in
soups and union soups as well as get information on the currently existing
tags in a specified soup. Methods that modify soups can transmit change
notifications automatically.

AddTagsXmit
soupOrUsoup:AddTagsXmit(tags, changeSym)
Adds the specified tags to the soup’s tags index as necessary and transmits a
soup change notification. This method requires that the soup already have a
tags index. If this message is sent to a union soup, the tags are added to each
soup in the union. Note that the soup entries themselves are not changed by
this method. This method’s return value is unspecified.
Normally you do not need to add tags to a soup explicitly; when you add an
entry that uses new tags, the system adds them to the tags index
automatically. You should use the AddTagsXmit method only when unused
tags must be added to the tags index for some reason. For example, if you
wanted to allow the user to file items in a folder category that was not yet
used, you could use the AddTagsXmit method to add the unused tag to the
tags index. Subsequently, you could use the GetTags method to retrieve all
the currently available tags (including unused tags) for display to the user.
This method throws the “no tags” exception |evt.ex.fr.store|
(-48027) when the soup has no tags index. When executing this method
causes the maximum number of tags for the specified soup to be exceeded,
this method throws the “invalid tags count” exception
|evt.ex.fr.store|(-48026) and does not add any of the new tags.

Note
Most applications do not need to use this method. When an
entry with one or more new tags is added to the soup, the
new tags are added to the tags index automatically. ◆
tagsToAdd             An array of symbols or a single symbol.

[p. 9-58]
changeSym             A unique symbol identifying the application that added
                      the tag(s); usually this value is the application symbol or
                      some variation on it. Pass nil for the value of this
                      parameter to avoid transmitting a soup change
                      notification.

GetTags
soupOrUSoup:GetTags()
Returns an array containing the specified soup’s tags. Returns nil if the
soup does not have a tags index. If the specified soup is a union soup, the
array returned by this method contains the tags for all soups in the union.
soupOrUSoup           The soup or union soup from which this method
                      retrieves tags.

HasTags
soupOrUSoup:HasTags()
Returns true if the specified soup has a tags index. If the specified soup is a
union soup, this method returns true only if each of the union’s member
soups has a tags index.
soupOrUSoup           The soup or union soup to be tested.

ModifyTagXmit
soupOrUsoup:ModifyTagXmit(oldTag, newTag, changeSym)
Changes the symbol specified by oldTag to that specified by newTag, updates
the soup entries, and transmits a soup change notification. If this message is
sent to a union soup, the specified tag is modified in all soups in the union.
This method returns the value nil if successful. This method returns nil
and does nothing if oldTag is not one of the tags in the specified soup.

[p. 9-59]
Note
If the only difference between oldTag and newTag is case, this
method does nothing because symbolic values are case
insensitive. For example, changing a tag from 'foo to 'Foo
has no effect. ◆
This method throws the “no tags” |evt.ex.fr.store|(-48027)
exception when the soupOrUsoup soup has no tags index. If the newTag tag is
already present in the soupOrUsoup soup’s tags index, this method throws an
“invalid tag spec” exception |evt.ex.fr.store|( -48028).
soupOrUSoup           The soup or union soup for which this method modifies
                      the specified tag.
oldTag                A symbol specifying an existing soup tag.
newTag                The new symbol for the tag specified by the oldTag
                      argument.
changeSym             A unique symbol identifying the application that
                      invoked this method; usually this value is the
                      application symbol or some variation on it. Pass nil for
                      the value of this parameter to avoid transmitting a soup
                      change notification.

RemoveTagsXmit
soupOrUsoup:RemoveTagsXmit(tagsToRemove, changeSym)
Removes the specified tags as necessary from the specified soup, updates the
soup entries, and transmits a soup change notification. If this message is sent
to a union soup, the specified tags are removed from all soups in the union.
This method’s return value is unspecified.
This method throws the “no tags” |evt.ex.fr.store|(-48027)
exception when the soup has no tags index.
soupOrUSoup           The soup or union soup from which this method
                      removes the specified tags.
tagsToRemove          An array of symbols or a single symbol.

[p. 9-60]
changeSym             A unique symbol identifying the application that
                      removed the tag(s); usually this value is the application
                      symbol or some variation on it. Pass nil for the value
                      of this parameter to avoid transmitting a soup change
                      notification.

Query and Cursor Methods
This section describes the Query method of soups and union soups. This
method retrieves soup data according to criteria specified by a query
specification frame or query spec passed as its argument. This method
returns a cursor, which is an object that iterates over the set of soup entries
meeting the criteria defined by the query spec. A soup entry is a frame that
has been saved in a soup. For more information, see the following sections in
Newton Programmer’s Guide: “Introduction to Data Storage Objects”
(page 11-2), “Queries” (page 11-10), and “Cursors” (page 11-16).
In addition to describing the Query method of soups and union soups, this
section describes methods that manipulate the cursor to obtain individual
soup entries.

Clone
cursor:Clone()
This method makes a copy of the specified cursor and returns the copy.

Note
Do not use the global functions Clone or DeepClone to
clone cursors. Instead, use the Clone method for cursors, as
described here. ◆

CountEntries
cursor:CountEntries()
Returns the number of entries matching the query specification that
generated the cursor cursor. If the query spec used to generate the cursor

[p. 9-61]
specifies endrange values (includes any of the beginKey, beginExclKey,
endKey, or endExclKey slots), this method counts only the entries within
the range over which the cursor iterates.
cursor                Soup cursor returned by the Query function.

Note
Use this method only when necessary—counting a large
number of entries may be time-consuming and may require
relatively large amounts of heap space. ◆

Entry
cursor:Entry()
Returns the current soup entry referenced by cursor.
If the current entry is deleted from the soup, the entry reverts to a plain
frame (rather than a soup entry), and the method cursor:Entry returns the
symbol 'deleted. Make sure your code can handle gracefully a return
value of 'deleted from the cursor:Entry method.
If the cursor is advanced past the last entry or moved before the first entry in
the set, the current entry pointed to by the cursor has the value nil. Make
sure your code can also handle gracefully a nil value returned from the
cursor:Entry method.
If the current entry is altered in a way that causes it to move to a different
index position, the cursor moves with it.

EntryKey
cursor:EntryKey()
Returns the current entry key without reading the entry into memory.

[p. 9-62]
Note
The value this method returns may be different from the
actual index key value for a particular entry; for more
information, see the description of the indexValidTest
function in “Query Specification Frame” beginning on
page 9-9. ◆

GoTo
cursor:GoTo(entry)
If the specified entry is valid, this method moves the cursor to the specified
entry and returns true. If the specified entry is not valid, the cursor does not
move and this method throws an exception.
entry                 The entry to which this method moves the cursor. You
                      cannot create an entry procedurally by creating a frame
                      having certain slots and values. The only valid entries
                      are those returned by the various cursor and entry
                      methods.

GoToKey
cursor:GoToKey(key)
Moves the cursor to the first valid entry having the specified key value, or to
the next entry in index order if no entry has the specified key value, and
returns the entry. If no entries have the specified key value, or the specified
key value is invalid, the cursor tests each entry until it runs out of entries, at
which point this method returns nil.
key                   For soups indexed on a single slot, a single index key
                      value; for soups having a multiple-slot index, an array
                      of these values. The data type must be that specified by
                      the soup index used to generate the cursor object that
                      received the GoToKey message.

[p. 9-63]
MapCursor
MapCursor(cursor, function)
Applies the specified function to each of the cursor’s entries in turn and
returns an array of the results. If function is nil, the returned array consists
of the entries themselves.
cursor                The cursor supplying the entries against which this
                      method executes the specified function.
function              The function that is to be mapped to the cursor’s
                      entries. This function must accept a single entry as its
                      argument.
                      If this function returns a nil result for an entry, that
                      entry is not added to the return array. nil results are
                      discarded.

Move
cursor:Move(n)
Moves the cursor n entries forward from its current position and returns that
entry. If n is negative, the cursor is moved backwards. If the cursor is
advanced past the last entry or moved before the first entry in the set of
entries it references, this method returns the value nil.
n                     Number of positions (entries) to move the cursor.

Next
cursor:Next()
Moves the cursor to the next entry in the query result and returns the entry.
If the cursor is advanced past the last entry in the set of entries it references,
this method returns the value nil.

[p. 9-64]
Prev
cursor:Prev()
Moves the cursor to the previous entry in the set of entries referenced by the
cursor and returns the entry. If the cursor is moved before the first entry in
the set of entries it references, this method returns the value nil.

Reset
cursor:Reset()
Resets the cursor to the entry at the beginning of the range over which it
iterates.

ResetToEnd
cursor:ResetToEnd()
Resets the cursor to the entry at the end of the range over which it iterates.

Status
cursor:Status()
Returns a symbol describing the validity of the cursor. Cursors on union
soups become invalid when a soup missing an index common to the rest of
the union is included in the union. For more information, see “Testing
Validity of the Cursor” (page 11-54) in Newton Programmer’s Guide.
This method returns the following symbols:
'valid                No problems with the soups or indexes used by this
                      cursor.
'missingIndex         At least one soup referenced by this cursor is missing
                      one or more indexes common to the other soups in the
                      union. The missing index may have been specified in
                      the indexPath or tagsSpec slot of the query spec
                      used to generate the cursor.

[p. 9-65]
WhichEnd
cursor:WhichEnd()
Returns 'begin or 'end when the cursor’s position is outside the range of
valid entries. When the cursor is within the valid range of entries, this
function’s return value is nil.

Entry Functions
An entry is a frame added to a soup by any of several soup or union soup
methods provided for this purpose. A valid entry can be obtained only as the
result of a cursor method or a method that adds a frame to a soup or union
soup. You cannot create a valid entry by adding certain slots and values to a
frame—the system must create the entry for you from the frame presented to
an entry creation method such as the AddToDefaultStoreXmit union
soup method. For more information, see the following sections in Newton
Programmer’s Guide: “Introduction to Data Storage Objects” (page 11-2) and
“Entries” (page 11-17).
This section describes functions used to work with individual soup entries.

EntryChangeXmit
EntryChangeXmit(entry, changeSym)
Writes a cached entry back to its soup and transmits a change notification.
Returns an error if entry is not a valid soup entry; otherwise, this function’s
return value is unspecified.
entry                 The cached entry this method writes back to its soup.
changeSym             A unique symbol identifying the application that
                      changed the entry; usually this value is the application
                      symbol or some variation on it. Pass nil for the value
                      of this parameter to avoid transmitting a soup change
                      notification.

[p. 9-66]
EntryUndoChanges
EntryUndoChanges(entry)
Disposes of the cached entry frame. Any changes made to the cached entry
are lost and the entry reverts to the version stored in the soup. This
function’s return value is unspecified.
entry                 The soup entry. If this entry contains VBO data, this
                      function undoes its changes also.

EntryFlushXmit
EntryFlushXmit(entry, changeSym)
Writes the entry cache back to the specified soup entry and transmits a
change notification. This function’s return value is unspecified.
This function is intended for use in changing entries that won’t be accessed
for awhile (accessing the entry creates the cached entry). Use of this function
can result in dramatic savings of time and heap space when writing a large
frame or many smaller frames to a soup. For example, you might call this
function from within a loop that changes a slot in every entry in a soup.
The EntryFlushXmit function is similar to the EntryChangeXmit
function; however, the EntryFlushXmit function clears the entry cache
instead of updating it.
entry                 The entry from which the cached frame was originally
                      extracted.
changeSym             A unique symbol identifying the application that
                      changed the entry; usually this value is the application
                      symbol or some variation on it. Pass nil for the value
                      of this parameter to avoid transmitting a soup change
                      notification.

[p. 9-67]
EntryIsResident
EntryIsResident(entry)
Returns true if the specified entry is cached; otherwise, returns nil. For
more information about the entry cache, see “Entries” (page 11-17) in Newton
Programmer’s Guide.
entry                 The entry to be tested.

EntryCopyXmit
EntryCopyXmit(entry,newSoup,changeSym)
Copies the specified entry into the specified soup, returns the copy of entry,
and transmits a change notification.

Note
This function copies the cached entry frame—not the
original soup entry—into the new soup. ◆
entry                 The entry to be copied.
newSoup               The soup into which the specified entry is to be copied.
changeSym             A unique symbol identifying the application that copied
                      the entry; usually this value is the application symbol or
                      some variation on it. Pass nil for the value of this
                      parameter to avoid transmitting a soup change
                      notification.

EntryMoveXmit
EntryMoveXmit(entry,newSoup,changeSym)
Moves the specified entry into the specified soup and transmits a soup
change notification message. This function copies the cached entry into the
new soup, verifies the integrity of the duplicate entry, and deletes the
original soup entry. This function’s return value is unspecified.
entry                 The soup entry to be moved.
newSoup               The soup into which the specified entry is to be moved.

[p. 9-68]
changeSym             A unique symbol identifying the application that
                      moved the entry; usually this value is the application
                      symbol or some variation on it. Pass nil for the value
                      of this parameter to avoid transmitting a soup change
                      notification.

EntryReplaceXmit
EntryReplaceXmit(original,replacement,changeSym)
Replaces the contents of the original soup entry with the replacement entry
and transmits a soup change notification. This function’s return value is
unspecified.
original              The soup entry to be replaced. This value must be a
                      soup entry, not a normal frame.
replacement           The soup entry to be added. This value can be an entry
                      or a normal frame. In the latter case, this function makes
                      the frame into a soup entry and adds the new entry to
                      the soup.
changeSym             A unique symbol identifying the application that
                      replaced the entry; usually this value is the application
                      symbol or some variation on it. Pass nil for the value
                      of this parameter to avoid transmitting a soup change
                      notification.

EntryRemoveFromSoupXmit
EntryRemoveFromSoupXmit(entry, changeSym)
Removes entry from its soup and transmits a soup change notification. The
entry frame is converted to a plain frame (unmarked as belonging to a soup).
The return value of this function is unspecified.
entry                 The soup entry to be removed and converted to a plain
                      frame.
changeSym             A unique symbol identifying the application that
                      removed the entry; usually this value is the application

[p. 9-69]
symbol or some variation on it. Pass nil for the value
                      of this parameter to avoid transmitting a soup change
                      notification.

EntrySize
EntrySize(entry)
Returns the number of bytes that entry occupies on the store. Note that
entries are compressed when resident on a store, and decompressed
automatically when they are read into the NewtonScript heap.
entry                 The soup entry on which this function operates.

EntrySoup
EntrySoup(entry)
Returns a reference to the soup in which entry resides.
entry                 The soup entry on which this function operates.

EntryStore
EntryStore(entry)
Returns a reference to the store on which entry resides.
entry                 The soup entry on which this function operates.

EntryTextSize
EntryTextSize(entry)
Returns the number of bytes of entry that are occupied by text.
entry                 The soup entry on which this function operates.

FrameDirty
FrameDirty(frameOrEntry)
Returns true if the specified frame in memory has been modified since it
was retrieved from its soup; otherwise, returns nil. Although this function

[p. 9-70]
detects changes to nested frames, it does not discern changes to bytes within
binary objects. Because strings are implemented as binary objects, this
function does not detect changes to individual characters in a string.
frameOrEntry          The frame or soup entry to be tested.
The FrameDirty function may not detect changes caused by editing string
data in clParagraphView views because these views manipulate
characters within strings as much as possible in lieu of creating new strings.
The following code fragment demonstrates this problem in the NTK
Inspector:

s := GetStores()[0]:CreateSoup("Test:NewtonDTS", []);
e := s:Add({slot: 'value, string: "A test entry",
nested: {slot: 'notherValue}})
#4410B69 {slot: value,
           String: "A test entry",
           nested: {slot: notherValue},
           _uniqueID: 0}
// the unmodified entry tests clean
FrameDirty(e)
#2        NIL
// Modify the string without changing its reference
e.string[0] := $a;
// FrameDirty doesn’t detect in-place changes to binaries
FrameDirty(e)
#2        NIL

// writing the cached entry marks it as unchanged
EntryChange(e);
// change the string reference
e.string := "A new string";
// FrameDirty detects this kind of change successfully
FrameDirty(e)
#1A       TRUE

[p. 9-71]
// FrameDirty also detects nested changes successfully
EntryChange(e);
e.nested.slot := 'newValue;
FrameDirty(e)
#1A       TRUE

// cleanup
s:RemoveFromStore()

EntryModTime
EntryModTime(entry)
Returns the time when the specified entry was last modified. The time is
expressed as an integer that is the number of minutes passed since midnight,
January 1, 1904. This function gets this information directly from the soup,
which is faster than referencing the entry; the latter approach would require
that the entire entry frame be constructed.
entry                 The soup entry on which this function operates.

EntryChangeWithModTimeXmit
EntryChangeWithModTimeXmit(entry, changeSym)
Writes a cached entry back to its soup using the modification time you
specify, and transmits a soup change notification. This function’s return
value is unspecified. This special-purpose function is intended for use by
backup/restore applications only; most applications need not use it.
entry                 The cached entry this method writes back to its soup.
changeSym             A unique symbol identifying the application that
                      changed the entry; usually this value is the application
                      symbol or some variation on it. Pass nil for the value
                      of this parameter to avoid transmitting a soup change
                      notification.

[p. 9-72]
EntryReplaceWithModTimeXmit
EntryReplaceWithModTimeXmit(original,replacement,changeSym)
Replaces the original entry with the replacement entry, sets the modification
time of the replacement entry to match that of the original entry, and transmits
a soup change notification. This function’s return value is unspecified.
This special-purpose method is intended for use by backup/restore
applications only; most applications need not use it.
original              The soup entry to be replaced. This value must be an
                      entry, not a normal frame.
replacement           The soup entry to be added. This value can be an entry
                      or a normal frame. In the latter case, this function makes
                      the frame into a soup entry and adds the new entry to
                      the soup.
changeSym             A unique symbol identifying the application that
                      replaced the entry; usually this value is the application
                      symbol or some variation on it. Pass nil for the value
                      of this parameter to avoid transmitting a soup change
                      notification.

EntryUniqueID
EntryUniqueID(entry)
Returns the value that identifies the specified entry to the system. This
function gets this information without reading the entry into the cache.

Entry Alias Functions
An entry alias is an object that provides a standard way to save a reference
to a soup entry. A soup entry cannot save a reference to an entry that resides
in another soup, but entry aliases themselves may be stored in soups.
The functions described here allow you to work with entry aliases.

[p. 9-73]
MakeEntryAlias
MakeEntryAlias(entry)
Returns an entry alias object representing the specified soup entry. This
object can be saved in a soup and later used as input to the
ResolveEntryAlias function to retrieve the soup entry.
entry                 The soup entry to which this method creates a reference.

ResolveEntryAlias
ResolveEntryAlias(alias)
Returns the soup entry referenced by the specified alias. Returns nil if the
entry cannot be retrieved—typically because the original store, the original
soup, or the original entry is not found.
alias                 The alias for which this method retrieves the
                      corresponding soup entry.

IsEntryAlias
IsEntryAlias(object)
Returns true if the specified object is an entry alias.
object                The object to be tested.

IsSameEntry
IsSameEntry(entryOralias1, entryOralias2)
This method returns the value true only if its arguments evaluate to the
same soup entry. Passing two distinct entries with identical content to this
function does not cause it to return the value true. This method can
compare soup entries, entry aliases, or combinations of the two.
entryOralias1         The soup entry or entry alias to be compared to the
                      value of the entryOralias2 parameter.
entryOralias2         The soup entry or entry alias to be compared to the
                      value of the entryOralias1 parameter.

[p. 9-74]
VBO Functions and Methods
A virtual binary object or VBO is a special kind of object used to hold
binary data larger than the available space in the NewtonScript heap. For
more information, see “Virtual Binary Objects” (page 12-2) in Newton
Programmer’s Guide.
In addition to the functions described in this section, VBOs support all
standard object system functions such as ClassOf, SetClass, Length,
SetLength, Clone, BinaryMunger, and so on. VBO data is not persistent
until the VBO is put in a soup entry and the entry is written to a soup.
IMPORTANT
Store memory for VBO data is not allocated until the VBO is
written to a soup. It is strongly recommended that you
enclose in a try block any code that writes VBO data. For
more information, see “Using Virtual Binary Objects”
(page 12-8) in Newton Programmer’s Guide. ▲

NewVBO
store:NewVBO(class, size)
Creates on the specified store a virtual binary object of the specified class
large enough to store the specified number of bytes. This function returns a
reference to the object it creates.
IMPORTANT
Store memory for VBO data is not allocated when the VBO is
created—it is allocated when the VBO is written to a soup.
For more information, see “Using Virtual Binary Objects”
(page 12-8) in Newton Programmer’s Guide. ▲
class                 A symbol specifying the class of the virtual binary
                      object this method creates.
size                  The initial size of the VBO, expressed in bytes.

[p. 9-75]
NewCompressedVBO
store:NewCompressedVBO(class, size, companderName, companderArgs)
Creates on the specified store a virtual binary object large enough to store the
specified number of bytes. This function returns a reference to the object it
creates. Normally, the object returned by this function compresses and
decompresses its associated binary data on demand; however, this method
creates an object that saves binary data in uncompressed form when nil is
specified as the value of the companderName parameter.
A compander (compressor-expander) is an object that transparently
compresses data as it is stored and expands data as it is read. The compander
specified by the value of the companderName parameter is instantiated using
the values specified by the companderArgs parameter. Because both
companders provided by the current system initialize themselves
automatically, you must always pass nil as the value of the companderArgs
parameter.
IMPORTANT
Store memory for VBO data is not allocated when the VBO is
created—it is allocated when the VBO is written to a soup.
For more information, see “Using Virtual Binary Objects”
(page 12-8) in Newton Programmer’s Guide. ▲
class                 A symbol specifying the class of the binary object that
                      this method creates.
size                  The initial size of the VBO, expressed in bytes.
companderName         A string value specifying the implementation of the
                      store compander protocol used when the VBO created
                      by this object is written to or read from a soup entry. If
                      the value of this parameter is nil, an uncompressed
                      object is created. The following strings are valid values
                      for this parameter:
                      "TLZStoreCompander"
                                Specifies the use of the Lempel-Ziv
                                compressor-expander.

[p. 9-76]
"TPixelMapCompander"
                                Specifies the use of a compander
                                specialized for pixel map data. (A bitmap
                                is a pixel map having a bit depth of 1.)
                                This compander assumes that the data in
                                the VBO is a pixel map and that the pixel
                                map data is 32-bit aligned; that is, the
                                length of the rows in the pixel map is an
                                even multiple of 4 bytes.
                                For a description of the Newton bitmap
                                format, see “MakeBitmap” (page 10-19).
companderArgs         Arguments for instantiating the specified compander. In
                      the current implementation, always pass nil as the
                      value of this parameter.

IsVBO
IsVBO(vbo)
Returns a non-nil value if the object to be tested is a virtual binary object;
otherwise, returns nil.
vbo                   The object to be tested.

GetVBOStore
GetVBOStore(vbo)
Returns the store object on which the specified virtual binary object resides.
This function returns nil if its argument is not a VBO.
vbo                   The virtual binary object to be tested.

[p. 9-77]
GetVBOStoredSize
GetVBOStoredSize(vbo)
Returns the number of bytes the specified VBO actually uses in the store; for
example, if the VBO is compressed, this function returns its compressed size.
vbo                   The VBO to be tested. Do not use objects other than
                      VBOs as the value of this parameter.

GetVBOCompander
GetVBOCompander(vbo)
Return the name of the compander used for the specified object. If the object
is not a VBO, this function returns an unspecified value.
vbo                   The VBO to be tested.

Mock Entry Functions
A mock entry is a NewtonScript object that mimics the behavior of a soup
entry. The mock entry is a foundation object you can use to build up a suite
of objects that acts like the system-supplied store, soup, cursor, and entry
objects. For example, you could create a mock entry object that uses a serial
communications link to retrieve a record from a remote database; additional
objects could implement methods to provide cursor-like access to these mock
entries, just as if they resided in a local soup.
The current implementation of the Newton object system provides only
mock entries; you must implement appropriate mock cursors, mock soups,
and mock stores as required.
For more information, see “Mock Entries” (page 12-4) in Newton
Programmer’s Guide.
The global functions described here create and manipulate mock entries.
They do not work on normal soup entries.
See also Chapter 23, “Utility Functions Reference,” for a description of the
NewWeakArray function.

[p. 9-78]
NewMockEntry
NewMockEntry(handler, cachedFrame)
Creates a new mock entry having the specified handler and cached frame.
handler               The frame implementing this mock entry’s methods.
cachedFrame           The frame containing the mock entry’s data. You can
                      pass nil for this value and fill in the entry data later
                      from the EntryAccess method of this mock entry’s
                      handler frame.

IsMockEntry
IsMockEntry(object)
Returns a non-nil value if the specified object is a mock entry; otherwise,
returns nil. This function returns the value nil when the object to be tested
is a normal soup entry; in contrast, the IsSoupEntry function returns true
for mock entries and for normal soup entries.
object                The object to be tested.

EntrySetCachedObject
EntrySetCachedObject(mockEntry, newCachedFrame)
Installs the specified cached frame in the specified mock entry. The cached
frame is the frame that holds the mock entry’s data— the system forwards
accesses of the specified mock entry to this frame transparently.
mockEntry             The mock entry object for which the newCachedFrame
                      frame is to be entry data. If the value of this parameter
                      is not a mock entry (as created by the NewMockEntry
                      function), an error is signalled.
newCachedFrame        The frame to be installed as the entry data for the
                      specified mock entry.

[p. 9-79]
EntryCachedObject
EntryCachedObject(mockEntry)
Returns the specified mock entry’s cached frame.

EntrySetHandler
EntrySetHandler(mockEntry, newHandler)
Installs the specified frame as the handler for the specified mock entry.
mockEntry             The mock entry in which the newHandler frame is
                      installed.
newHandler            The handler frame to install in the mockEntry object.

EntryHandler
EntryHandler(mockEntry)
Returns the specified mock entry’s handler frame. This special-purpose
method is intended for debugging purposes only.
mockEntry             The mock entry object to be tested.

Developer-Defined Entry Handler Methods
You must implement the methods described here in order to use mock
entries.

EntryAccess
handler:EntryAccess(mockEntry)
You supply this method, which is called when the frame system needs to
access a slot in a mock entry and the mock entry’s cached frame is not
present. This method must create a frame representing the entry and use the
EntrySetCachedObject function to assign that frame to the mockEntry
object.
handler               The handler frame for the specified mock entry.

[p. 9-80]
mockEntry             The mock entry being accessed. Do not rely on this
                      value—it is not always passed.

Optional Developer-Defined Entry Handler Methods
Your mock entry handler should also implement the following methods as
necessary. These methods are the mock entry counterparts to
system-supplied entry functions.

handler:EntrySoup(mockEntry)
handler:EntryStore(mockEntry)
handler:EntrySize(mockEntry)
handler:EntryTextSize(mockEntry)
handler:EntryUniqueID(mockEntry)
handler:EntryModTime(mockEntry)
handler:EntryChange(mockEntry)
handler:EntryChangeWithModTime(mockEntry)
handler:EntryRemoveFromSoup(mockEntry)
handler:EntryReplace(original, replacement)
handler:EntryReplaceWithModTime(original, replacement)
handler:EntryUndoChanges(mockEntry)
handler:EntryCopy(mockEntry, newSoup)
handler:EntryMove(mockEntry, newSoup)
handler:EntryValid(mockEntry)
