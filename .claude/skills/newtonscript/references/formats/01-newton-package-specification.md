# Newton Formats 1.1, Chapter 1: Newton Package Specification

> Source: Newton Formats, version 1.1 (Apple, 1995/1997). Converted from PDF with layout kept;
> figures (Ref tag bits, object headers) are missing. `[p. N-M]` lines mark page starts.

[p. 1-1]
This document specifies the format of Newton packages, the units of application
        installation and removal.

        ▲ WA R N I N G
        The format described here is compatible with all existing versions of the
        Newton OS. However, this specification may change without notice, and
        Apple may render it incompatible in future Newton systems.

Introduction
        Newton software applications are delivered in the form of packages. A package consists
        of one or more parts—units of functionality such as a form, font, or device driver—all of
        which need to be installed and removed together.
        Packages are intended to eliminate the scattering of software components that takes
        place in many operating systems, where an installer program may place parts of an
        application in many different locations in the system, but there is no easy way to find
        and remove the parts once the application is no longer desired. Although it consists of
        many components that affect different parts of the Newton system, a package is installed
        and removed as a single unit.

        Scope of this document
        The format described in this document is used when packages are stored or transmitted.
        Packages are commonly installed by downloading them to devices running the Newton
        OS. This document specifies the data that the Newton OS expects to receive when it is
        downloading a package.
        Packages are often downloaded by “package installer” applications running on desktop
        computers. For this purpose, packages are distributed in the form of package files. A

[p. 1-2]
package file is simply meant to be downloaded as-is, so this document also specifies the
        format of a package file.
        Starting in version 2.0, the Newton OS can install a package from a binary object. Again,
        the binary object contains package data as specified in this document.
        This document first describes the package container format, which is the outer structure of
        a package—a container for various parts. This format is the same in every package.
        Within the package container format are regions for part data, one region for each part in
        the package. Each part is of a certain part type, and each part type has its own format for
        part data. This document describes the basic formats of the part types. The details of
        particular part formats are contained in their own documents.

        Data structure definitions
        Data structures defined in this document are presented as C struct definitions using the
        following types:
        ULong                 Unsigned 32-bit integer.
                              This document sometimes writes a ULong as a four-character ASCII
                              string in single quotes. The first character is the most-significant
                              byte of the integer, and so forth; for example, 'auto' corresponds
                              to the integer 0x6175746F.
        UShort                Unsigned 16-bit integer.
        Byte                  Unsigned byte (or ASCII character).
        UniChar               Two-byte Unicode character.
        Date                  Unsigned 32-bit integer representing a date and time as the number
                              of seconds since midnight, January 4, 1904.
        InfoRef               An unsigned 16-bit offset followed by an unsigned 16-bit length.
                              InfoRefs are used to refer to variable-length data items in the
                              variable-length data area of the package directory. The offset is from
                              the beginning of the data area; the length is the number of bytes in
                              the data item.
        The format is big-endian: all integers are stored most-significant-byte first. Data structure
        elements are stored in the order in which they appear, with no implicit padding for
        alignment.

The Package-Loading Process
        In order to understand the purpose of many of the fields of the package format, it is
        necessary to understand the various processes packages go through in the Newton
        operating system.
        The life cycle of a package has four stages:
        1. The package is loaded into a Newton device's object store.

[p. 1-3]
2. The package is activated, and each part is installed.
3. The package is deactivated, and each part is uninstalled.
4. The package is deleted from the object store.

Loading
When a package is loaded into the object store, it may be compressed automatically.
So-called “compressed” packages are not packages that have been compressed, but
packages that will be compressed when a Newton device loads them. A flag in the
package header signals the package loader to compress the package as it is being stored.

Activating
When a package is activated, it is mapped into virtual memory contiguously, just as it
appears in this format. However, the package is not continuously resident in physical
memory. The package is divided into pages (currently 1K in size) that are loaded into
memory on demand.
The region of virtual memory occupied by the package is allocated each time the
package is activated, so the package may be at a different location at each activation.
While the package is activated, it does not move.
As part of the activation process, each part in the package is installed. The actual
installation behavior is determined by the part kind and part type. For example, a protocol
part is registered as a P-class, a form part is installed as an icon in the Extras drawer, and
a font part is installed as a newly-available font.
Each part type may define its own mechanism for parameterizing installation behavior.
For example, form parts may specify NewtonScript methods that are run to complete the
installation. Some part, such as font parts, have no such mechanism.
Parts are normally left in virtual memory, but they may optionally be copied into
permanently-resident memory by setting kAutoCopyFlag. This is only necessary if the
part must remain accessible even if the package’s store becomes unavailable (for
example, if the package is stored on a card, and the card is removed), or if the part is
used to service page faults. Because this uses extra RAM, it should only be used when
absolutely necessary.

Deactivating
Deactivation is similar to activation, but in reverse. Each part is uninstalled according to
its part type, which may involve part-specific behavior. The memory occupied by
autocopied parts is freed. Finally, the virtual memory occupied by the package is
released.

[p. 1-4]
Deleting
        After a package is deactivated, it may be deleted from the object store. The behavior of
        the system when deleting a package does not depend on the contents of the package.

Package Container Format
        A package consists of a package directory, optionally followed by a relocation table,
        followed by the data areas for the individual parts. The package format at this level (that
        is, ignoring the contents of the part data areas) is called the package container format.
        Figure 1-1 gives a conceptual view of the layout of a package.

        Figure 1-1           Package layout

                        Package directory
                                                          Fixed header
                         Relocation info
                           (optional)

                                                            Part entry
                              Part data

                                                            Part entry
                                                                …

                              Part data

                                                          Variable-length
                                                            data area
                                 …

        The package begins with a package directory, which contains information about the whole
        package as well as part entries describing each part in the package. There is one part
        entry per part. The part entries are followed by an area used to store variable-length data
        (such as strings) for the package directory.
        If the package needs to be relocated, an optional area containing relocation information
        follows the directory. This area is present if the package signature is "package1" and
        the flag kRelocationFlag is set.
        Finally, the part data regions complete the package. Each part data region must begin on
        a four-byte boundary. If a region’s length is not divisible by four, pad bytes must be
        inserted as necessary to move the next region to a four-byte boundary.
        The ability to process packages with relocation information is new in OS 2.0.

[p. 1-5]
Package Directory
The format of the package directory is defined as a PackageDirectory structure,
followed by zero or more PartEntry structures (one per part), followed by the
variable-length data area.

Fixed header
The package directory begins with a fixed set of fields represented by the
PackageDirectory structure.

Listing 0-1         PackageDirectory structure

struct PackageDirectory {
    Byte    signature[8];
    ULong   reserved1;
    ULong   flags;
    ULong   version;
    InfoRef copyright;
    InfoRef name;
    ULong   size;
    Date    creationDate;
    ULong   reserved2;
    ULong   reserved3;
    ULong   directorySize;
    ULong   numParts;
    /* PartEntry parts[numParts]; */
    /* Byte variableLengthData[]; */
};

Fields reserved1, reserved2, and reserved3 are reserved and must be set to zero.

signature                An eight-byte ASCII string specifying the format of the package.
                         The signature "package0" signifies a package without a relocation
                         information area; "package1" signifies a package that may contain
                         one, depending on kRelocationFlag.
                         The "package1" signature is not understood by Newton OS
                         versions before 2.0, so it can be used in packages without any
                         relocation information to prevent older systems from loading the
                         package. This is useful when the package uses other 2.0-only
                         features.
flags                    The following flags are defined. All other bits are reserved and must
                         be set to zero.
                         kAutoRemoveFlag = 0x80000000
                          Specifies that parts in the package are to be removed immediately
                         after installation. When an auto-remove package is activated, the

[p. 1-6]
system activates the parts and then deactivates them without
                          performing part-specific deactivation behavior (such as a removal
                          script). The only recommended constituent of an auto-remove
                          package is a single part of type 'auto'.
                          kCopyProtectFlag = 0x40000000
                          Marks the package as copy-protected. This field is a convention
                          recognized by software that copies packages; it is not an absolute
                          lock against copying.
                          The Newton OS refuses to beam or email a copy-protected package.
                          A copy-protected package can be backed up and synchronized to
                          the desktop, so users can copy the package using selective restore.
                          kNoCompressionFlag = 0x10000000
                          Specifies that the Newton OS should not compress the package as it
                          is stored. (The default is to compress the package.)
                          kRelocationFlag = 0x04000000
                          Specifies that the package contains a relocation information area.
                          This flag is valid only in "package1" packages.
                          kUseFasterCompressionFlag = 0x02000000
                          Specifies that the package should be compressed using a faster, but
                          less space-efficient method. This flag is valid only in "package1"
                          packages, and effective only when kNoCompressionFlag is not
                          set.
version                   An arbitrary number used to identify the version of the package.
                          The Newton OS interprets higher numbers as newer versions.
copyright                 A Unicode string containing a copyright notice. (May be empty.)
name                      A Unicode string naming the package. This string is assumed to
                          uniquely identify a package. A registered developer signature is
                          normally used as a suffix to ensure uniqueness.
size                      The total size in bytes of the package, including the directory.
creationDate              The time and date the package was created.
directorySize             The size in bytes of the package directory, including the
                          PackageDirectory structure, the part entries, and the data area.
numParts                  The number of parts in the package.

Part entries
Following the PackageDirectory, each part is represented by a PartEntry structure.
Parts are often referred to by number (part 0, part 1, and so forth); the number is
determined by the order of the PartEntry structures. The first PartEntry corresponds
to part 0.

Listing 0-2         PartEntry structure

struct PartEntry {
    ULong    offset;

[p. 1-7]
ULong          size;
     ULong          size2;
     ULong          type;
     ULong          reserved1;
     ULong          flags;
     InfoRef        info;
     ULong          reserved2;
};

Fields reserved1 and reserved2 are reserved and must be set to zero.

offset                The offset in bytes of the part data from the beginning of the part
                      data section. Must be a multiple of four.
size                  The size in bytes of the part data.
size2                 Must be the same value as size.
type                  A code indicating the type of the part. (See individual part kind
                      documentation for codes.)
flags                 The following flags are defined. All other bits are reserved and must
                      be set to zero.
                      kProtocolPart = 0x00000000
                      kNOSPart = 0x00000001
                      kRawPart = 0x00000002
                      The low-order two bits of this field signify whether the part data
                      consists of a protocol (kProtocolPart), a region of NewtonScript
                      objects (kNOSPart) or raw data (kRawPart). The correct flags are
                      given in the specification of each part type.
                      kAutoLoadFlag = 0x00000010
                      Should only be set for protocol parts. Specifies that the protcol
                      should be registered automatically when the package is activated.
                      kAutoRemoveFlag = 0x00000020
                      Should only be set for protocol parts. Specifies that the protcol
                      should be unregistered automatically when the package is
                      deactivated. Normally set whenever kAutoLoadFlag is set.
                      kNotifyFlag = 0x00000080
                      Specifies that the system handler corresponding to the part’s type
                      should be notified. Should be set unless the part type specification
                      says otherwise.
                      kAutoCopyFlag = 0x00000100
                      Specifies that the part should be moved into permanently-resident
                      memory before being activated. Should be used only for parts
                      (normally protocol parts) that cannot tolerate the usual page
                      faulting mechanism.
info                  A block of data that is passed to the part type handler when the part
                      is activated. The contents of this data are specified by the part type
                      specification.

[p. 1-8]
Variable-length data area
The part entries are followed by the variable-length data area referred to by the
InfoRef values. Most data in this area consists of ASCII or Unicode strings. Note that
although the length of the string is provided in the InfoRef, null terminators are
necessary and should be included at the end of the strings.

Relocation information
If the package signature is "package1", and the package directory kRelocationFlag
is set, the package contains a relocation information area after the package directory. This
information is used to relocate package-relative addresses to compensate for the virtual
address that gets assigned to the package when it is activated. This allows native code in
the package to use absolute addresses.
Because the address of the package may change each time it is activated, the package
data is left in its original form in the object store. Relocations are applied to each page of
the package as it is demand-paged into physical memory. To make this process efficient,
the relocation information is split into “chunks” corresponding to package pages.
The format of the relocation information is shown in Figure 1-2.

Figure 1-2          Relocation information area

                                        Header

                                     Relocation set

                                     Relocation set
                                           …

The relocation information consists of a fixed header followed by a series of relocation
sets. Each relocation set contains the data needed to relocate one page of the package: a
list of the offsets of the words to be relocated in that page.
The system relocates each 4-byte word by adding to it the difference between the original
base address of the package and the virtual address assigned to the package at
activation. For example, if the package was built assuming a base address of 0x100000,
and at activation it was assigned the starting address 0x60015000, then a word would

[p. 1-9]
be relocated by adding 0x60015000 – 0x100000, or 0x5FF15000. Only words
beginning on four-byte boundaries can be relocated.

Fixed header
The relocation information begins with a fixed set of fields represented by the
RelocationHeader structure.

Listing 0-3         RelocationHeader structure

struct RelocationHeader {
    ULong    reserved;
    ULong    relocationSize;
    ULong    pageSize;
    ULong    numEntries;
    ULong    baseAddress;
};

reserved       Must be zero.
relocationSize The total size in bytes of the relocation information area, including
               the header.
pageSize       The size in bytes of a relocation page. Must be 1024.
numEntries     The number of relocation entries following the header.
baseAddress    The original base address of the package.

Relocation sets
The RelocationHeader is followed by a series of RelocationSet structures. Each
RelocationSet must be padded to a multiple of four bytes.

Listing 0-4         RelocationSet structure

struct RelocationSet {
    UShort    pageNumber;
    UShort    offsetCount;
    /* Byte offsets[]; */
};

pageNumber               The zero-based index of the page in the package to which this set
                         applies.
offsetCount              The number of offset bytes in offsets.
offsets                  The offsets of the words to be relocated. Each byte is the zero-based
                         index of a word in the page to be relocated. For example, the offset
                         0x10 means to relocate a word 0x40 bytes into the page.

[p. 1-10]
Part Data
        After the package directory, or the relocation information if present, the remainder of the
        package contains the data for the individual parts. Each part data region must begin at a
        four-byte boundary, but is otherwise not constrained in its position. It is customary for
        the part data chunks to be adjacent in this area, and to appear in the same order as in the
        part directory, but this is not strictly required by the format.
        The format of a part data region depends on the part’s type and kind. Specific part
        formats are described elsewhere, but all parts containing NewtonScript object parts have
        a common underlying format, which is described in the following section.

NewtonScript Object Parts
        A part of the kNOSPart kind (see “Part entries” on page 1-6) contains a group of
        NewtonScript objects. The Newton OS has special support for relocating objects in
        kNOSPart parts, so this kind is always used for part types that contain NewtonScript
        objects.
        The objects in the part are rooted in a single frame, called the part frame. All other objects
        in the part must be reachable through some path from the part frame. (Technically, parts
        can contain unreachable objects, but such objects are useless.) A part type definition
        specifies the contents of the part frame.

        Basic object format
        This is a very brief introduction to the NewtonScript object system. For more
        information, see The NewtonScript Programming Language.
        The most basic element of the object format is a Ref, which is a 32-bit value that can
        either contain a small piece of data like an integer, or be a pointer to an object.
        There are three types of NewtonScript objects. Binary objects are used to store chunks of
        uninterpreted (non-pointer) data, such as strings, bitmaps, and sounds. Arrays are
        zero-based arrays of Refs. Frames are collections of name-value pairs, where the names
        are pointer Refs to symbol objects (see page 1-15) and values are Refs. Binary objects and
        arrays also contain a Ref used to refer to the “class” of the object*, which is usually a
        symbol object.
        All objects are based on the three basic types. The formats of certain kinds of objects,
        such as symbols and strings, are derived from these three. For the details of some
        derived object formats, see “Other object formats” on page 1-15.

            *   This usage of the word “class” has nothing to do with object-oriented programming. The
                “class” of a NewtonScript object is a symbol giving a semantic type to the object, so that
                objects that are otherwise just aggregations of data can contain a description of their
                contents. For example, a picture is stored as a binary object of class “PICT”. By itself, the
                data could only be interpreted in context, but with the class added, the object is
                self-describing.

[p. 1-11]
Refs
A Ref is a 32-bit value that either contains a piece of data itself (an immediate Ref) or
points to an object (a pointer Ref). The low-order bits of the Ref are used as tags to signify
the proper interpretation of the Ref.
Three of the tags are encoded in just the two low-order bits, to allow 30 bits to be used
for data. The rest of the types, which have smaller data requirements, use more bits for
the tag.
The tag values and their associated data types are shown in Figure 1-3.

Figure 1-3           Format of Refs

       Integer                           30-bit two’s-complement integer                  00

       Pointer                        High-order 30 bits of offset in package             01

   Character          000000000000                            character code            10 10

       Special                              special immediate code                        10

Magic pointer                         table number                              index     11

An integer Ref is a 30-bit two’s complement integer shifted left two bits, with a tag of 00.
For example, the integer 5 would be represented by a Ref of 0x14, and the integer -1
would be represented by a Ref of 0xFFFFFFFC.
A pointer Ref contains the byte offset in the package (not the part) of the object to which
the Ref points. Since all NewtonScript objects in the package are aligned to a 4-byte
boundary, the two low-order bits of the offset are always zero. Those bits are used for the
tag of 01. Thus, subtracting 1 from a pointer Ref yields the actual offset.
Non-integer immediate Refs have the tag 10. Characters have the four-bit tag 1010,
preceded by the 16-bit Unicode character code. “Special” immediate Refs are unique
values: the Ref for TRUE is 0x1A, and the Ref for NIL is 0x2. Function objects use special
immediates to identify function types; see “Function objects” on page 2-2.
A “magic” pointer is a Ref that points to an object, but does not contain the actual offset
of the object. Instead, it contains a symbolic reference to the object, in the form of a table
number and an index into the table. Magic pointers provide a means for parts to have
references to objects which are not contained within the part, or even the package. See
“Magic pointers” on page 1-16 for more information.

Objects
There are three fundamental types of objects:

[p. 1-12]
Binary object             Contains a class Ref and a region of uninterpreted (non-pointer)
                          data.
Array                     Contains a class Ref and a sequence of zero-indexed slots, which are
                          Refs.
Frame                     Contains a Ref pointing to a frame map object, and a sequence of
                          named slots, which are Refs.
All objects are padded to a multiple of four or eight bytes. All the objects in a part must
use the same padding alignment, but each part can use either four- or eight-byte
alignment. The alignment is signalled by a flag bit in the part (see “Part layout” on
page 1-16). The bytes used for padding may have any value.
Binary objects cannot contain any pointers other than the class Ref. The system ignores
the data part of a binary object when it performs pointer relocation.

Object header
Every object in the package has an 8-byte header, as shown in Figure 1-4.

Figure 1-4          An object header

                                                                       type
                         object size in bytes             010000
     00000000000000000000000000000000

The first word contains the size of the object in the upper three bytes, and flag bits in the
lower byte. The second word is always zero.
The size in the header is the logical size of the object, not including any padding that
may be necessary to reach the four- or eight-byte-aligned size.
The following object flags are defined. The other flag bits must be set to 0x40, as shown
above.
kObjSlotted = 0x01
If set, object is an array or frame; otherwise, object is a binary object.
kObjFrame = 0x02
If set, object is a frame. Cannot be set unless kObjSlotted is also set.

Object formats
The detailed formats of the three types of object are shown in Figure 1-5. The padding is
shown in the binary object case because it is more common for binary objects; arrays and
frames are always a multiple of four bytes, so they are only padded in parts with
eight-byte alignment.

[p. 1-13]
Note that binary objects and arrays have a slot for the class Ref, but frames do not.
Frames have a slot in the same place that is used for frame maps (see next section).

Figure 1-5          Object formats

    Binary object

                         object size in bytes             01000000
     00000000000000000000000000000000
                                      class (Ref)

                                          data

                                                      padding

    Array

                         object size in bytes             01000001
     00000000000000000000000000000000
                                      class (Ref)

                                      slot 0 (Ref)
                                           …

                                     slot n-1 (Ref)

    Frame

                         object size in bytes             01000011
     00000000000000000000000000000000
                                      map (Ref)

                                      slot 0 (Ref)
                                           …

                                     slot n-1 (Ref)

Frame maps
A frame is essentially the same as an array, but with an associated object, called a frame
map, that associates names (symbols) with slots.

[p. 1-14]
It is possible for each frame to have its own map. To save space, however, two or more
frames may share the same map if they have the same slots in the same order. As a
further optimization, a frame can use a map to name a subset of its slots. Each map may
refer to another map, called its supermap, whose slots are included by reference. For
example, a frame with six slots could have a map [D,E,F] with supermap [A,B,C],
with the same effect as if it had one map [A,B,C,D,E,F]. Of course, a supermap may
itself have a supermap.
Supermaps allow frames to share one map for their common slots without losing the
ability to have their own unique slots added. When a slot is added to a frame with a
shared map, a new map containing the new slot name can be created for the frame, with
the original shared map as its supermap.
A map may be sorted, which improves search speed for sufficiently-large maps. The
usual threshold for sorting a map is a length of 20. Symbols in a sorted map are arranged
in increasing hash value order; symbols with equal hash values are arranged in
increasing case-insensitive ASCII lexicographical order. A sorted map has the
kMapSorted bit set in its class. Note that each individual map object may be sorted or
unsorted, so a frame with multiple maps may have maps of both types.
A map is an array object. Slot 0 points to the supermap, or is NIL if there is no supermap.
The remaining slots point to symbols naming the slots in the frame that correspond to
the map. The class of the array is an integer Ref containing bit flags as follows:
kMapSorted = 1 The map is sorted.
kMapProto = 4 The map, or one of its supermaps, contains the symbol _proto.
               This bit must be set if this condition is true.
The example in Figure 1-6 shows three frames sharing two maps. For simplicity, object
headers and pointers to symbols are not shown in the figure.

Figure 1-6          Maps and frames

                                      NIL
                                                      map
                                       A
                    map                B                         {A: 4,
                                       C                4         B: 5,
                                                        5         C: 6}
     {A: 1,
      B: 2,             1                 supermap      6
      C: 3}             2
                        3
                                      D
                                                       map
                                      E
                                      F
                                                                {A: 1,
                                                        1        B: 2,
                                                        2        C: 3,
                                                                 D: 4,
                                                        3        E: 5,
                                                        4        F: 6}
                                                        5
                                                        6

[p. 1-15]
Other object formats
The formats of all objects in the package are based on the three major object formats
above. The formats for certain derived object types used by the system are specified here.

Symbol
Symbol objects are used as classes and as names for frame slots. They are represented as
binary objects.
The class of a symbol is the special immediate 0x55552 (kSymbolClass). The data for
a symbol consists of a 4-byte hash value followed by a null-terminated ASCII string
giving the symbol’s name. Only character codes 32-127 are allowed in the symbol name.
The hash value for a symbol is calculated as follows:

Listing 0-5         Symbol hash function

/* Assumes ASCII character set and 32-bit longs */
unsigned long SymbolHashFunction(char* name)
{
   unsigned long result = 0;
   char c;
   while (*name) {
      c = *name;
      if (c >= 'a' && c <= 'z')
         result = result + c - ('a' - 'A');
      else
         result = result + c;
   }
   return result * 2654435769;
}

String
String objects represent Unicode strings. They are represented as binary objects whose
class is the symbol 'string (or, in OS 2.0, a subclass thereof), and whose data consists
of a null-terminated Unicode string.

Real
Reals are represented as binary objects whose class is the symbol 'real, and whose data
consists of an IEEE standard double-precision floating point number.

[p. 1-16]
Part layout
   The part consists of objects concatenated together. There must be no space before, after,
   or between the objects in the part, other than the pad bytes following the last object in
   the part.
   The first object in the part is used to locate the part frame. (SeeFigure 1-7.) It is required
   to be an array of class NIL with one slot, which points to the part frame.
   In OS 2.0, the low-order bit of the second long of this array—normally set to zero in all
   objects—is used as an alignment flag. If the bit is set, the objects in the part are padded to
   four-byte boundaries. Otherwise, the objects are padded to eight-byte boundaries. Only
   eight-byte-aligned parts can be used on Newton OS versions prior to 2.0.

   Figure 1-7          First object’s format

0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 1 0 0 0 0 0 1 0 0 0 0 0 1 (array, size=16)
0000000000000000000000000000000                                          alignment flag

0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 1 0 (class = NIL)

                                 (points to part frame)

   Magic pointers
   Magic pointers contain a table number and an index. The table number is used to select a
   particular set of objects, and the index is used to select one object from the set.
   Table 0 is used to refer to objects within a Newton ROM. The index numbers for the
   objects in a particular version of the Newton OS may be found in the Newton
   Programmers Guide covering that version.
   Table 1 is undefined, and should not be used in packages.
   In OS 2.0, higher-numbered tables are used for the unit import mechanism. Tables 2 and
   above refer, in order, to units which are imported by the package in which the magic
   pointer appears. That is, objects from the first imported unit are accessed by magic
   pointers for table number 2, objects from the next imported unit by magic pointers for
   table number 3, and so on.
