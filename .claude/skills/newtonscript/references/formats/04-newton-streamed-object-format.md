# Newton Formats 1.1, Chapter 4: Newton Streamed Object Format

> Source: Newton Formats, version 1.1 (Apple, 1995/1997). Converted from PDF with layout kept;
> figures (Ref tag bits, object headers) are missing. `[p. N-M]` lines mark page starts.

[p. 4-1]
This chapter describes the format of streamed Newton objects—the format used when
             streaming a DAG (Directed Acyclic Graph)* of objects over a communications link. A
             streamed object is simply a stream of byte values.
             You probably do not need to know anything about Newton Streamed Object Format
             unless you need to write your own encoder or decoder.
             This chapter assume you understand the basics of the Newton object system. See the
             NewtonScript documentation for more information.

             ▲ WA R N I N G
             The format described here is compatible with all existing Newton
             ROMs. However, this specification may change without notice, and
             Apple may render it incompatible in future Newton systems.

Introduction
             Newton Streamed Object Format (NSOF) can describe a set of objects that are all
             reachable from a “root” object. In practice, this generally means that NSOF describes a
             NewtonScript frame along with everything that it contains.
             Encoding is done by an encoder. An encoder processes an object and emits a streamed
             object.
             Decoding is done by a decoder. A decoder processes a streamed object and emits a copy
             of the original object. In general, the format insures that the decoded set of objects is
             identical to the original, including circular pointer relationships.

  * “Directed Acyclic Graph” is a computer science term for a generalized data structure. It is used here to

  make clear that the objects encoded in Newton Streamed Object Format do not have to be simple tree struc-
  tures—they can be more generalized structures that may contain internal circular references.

[p. 4-2]
Streamed Object Format
        An encoder processes an object and emits a streamed object.
        The first byte of a coded object is a version byte that refers to the NSOF version. The
        version number of the format described here is 2. (Future versions may not be backward
        compatible.)
        The rest of the coded object is a recursive description of the DAG of objects, beginning
        with the root object.
        The beginning of each object’s description is a tag byte that specifies the encoding type
        used for the object.
        The tag byte is followed an ID, called a precedent ID. The IDs are assigned
        consecutively, starting with 0 for the root object, and are used by the kPrecedent tag to
        generate backward pointer references to objects that have already been introduced. Note
        that no object may be traversed more than once; any pointers to previously traversed
        objects must be represented with kPrecedent. Immediate objects cannot be precedents;
        all precedents are heap objects (binary objects, arrays, and frames).

        Encoding
        Table 3-2 shows how objects of different types are encoded in NOSF. Data types used in
        Table 3-2 are as follows:

        Table 3-1       Data Types Used in Table 3-2

        Data Type            Meaning
        byte                 Unsigned byte
        halfword             Two bytes
        long                 Signed long
        xlong                0 ≤ value ≤ 254: unsigned byte
                             else: byte 0xFF followed by signed long
        object               This definition (recursive). Must be a kPrecedent clause if the
                             object has been assigned a precedent ID.

        Table 3-2 shows a type in the left-hand column. The right hand column shows the
        sequence of values used to represent an object of that type. The first value is a tag that
        identifies the type. Following that tag is whatever is needed to specify the value or
        values held in the object.

[p. 4-3]
Data types that are assigned precedent IDs are marked with asterisks (*).

Table 3-2       Encoding Table

Type                   Encoded Version
immediate              kImmediate=0 (byte)
                       Immediate Ref (xlong)
                       See “Immediate Objects” on page 4-4
character              kCharacter=1 (byte)
                       Character code (byte)
                       See “Special Case Types” on page 4-5
uniChar                kUnicodeCharacter=2 (byte)
                       High byte of character code (byte)
                       Low byte of character code (byte)
                       See “Special Case Types” on page 4-5
binary*                kBinaryObject=3 (byte)
                       Number of bytes of data (xlong)
                       Class (object)
                       Data
                       See “Binary Object Data” on page 4-5
array*                 kArray=4 (byte)
                       Number of slots (xlong)
                       Class (object)
                       Slot values in ascending order (objects)
plainArray*            kPlainArray=5 (byte)
                       Number of slots (xlong)
                       Slot values in ascending order (objects)
                       See “Special Case Types” on page 4-5
frame*                 kFrame=6 (byte)
                       Number of slots (xlong)
                       Slot tags in ascending order (symbol objects)
                       Slot values in ascending order (objects)
symbol*                kSymbol=7 (byte)
                       Number of characters in name (xlong)
                       Name (bytes)

[p. 4-4]
Table 3-2       Encoding Table

Type                   Encoded Version
string*                kString=8 (byte)
                       Number of bytes in string (xlong)
                       String (halfwords)
                       See “Binary Object Data” and “Special Case Types” on
                       page 4-5
precedent              kPrecedent=9 (byte)
                       Precedent ID (xlong)
nil                    kNIL=10 (byte)
                       See “Special Case Types” on page 4-5
smallRect*             kSmallRect=11 (byte)
                       Top value (byte)
                       Left value (byte)
                       Bottom value (byte)
                       Right value (byte)
                       See “Special Case Types” on page 4-5
largeBinary*           kLargeBinary=12 (byte)
                       Class (object)
                       Compressed? (non-zero means compressed) (byte)
                       Number of bytes of data (long)
                       Number of characters in compander name (long)
                       Number of byte of compander parameters (long)
                       Reserved (encode zero, ignore when decoding) (long)
                       Compander name (bytes)
                       Compander parameters (bytes)
                       Data (bytes)
                       See “Binary Object Data” on page 4-5

Immediate Objects
Immediate objects are represented by kImmediate followed by a Ref that gives the
value of the immediate. Table 3-3 shows
■   how an encoder can generate an encoded Ref from an immediate value
■   how a decoder can test a coded Ref to determine the type

[p. 4-5]
■   how a decoder can convert the Ref into the original immediate value.
        The tests and conversions shown are C expressions.

        Table 3-3       How to Construct the Ref of an Immediate

                             How Encoders           How Decoders Can
        Type                 Generate               Test                     How Decoders Extract
        integer              (v << 2)               (r & 3) == 0             (r >> 2)
                             [arithmetic shift]

        character            (v << 4) | 6           (r & 0xF) == 6           (r >> 4) & 0xFFFF
        TRUE                 0x1A                   r == 0x1A                --

        NIL                  2                      r == 2                   --

        magicptr             (v << 2) | 3           (r & 3) == 3             --

        Binary Object Data
        All binary object data is encoded in Newton format. In particular, real numbers and
        strings are encoded in big-endian byte order, and strings include a Unicode null
        terminator.

        Special Case Types
        The formats character, uniChar, plainArray, string, nil, and smallRect are
        special cases of more general types. Although each of these could be sent using the more
        general type, encoders can use specifiers for these types in order to reduce the size of the
        streamed data.
        For example, suppose you have a rectangle specification like this:

        aRect: {left: 10, top: 14, right: 40, bottom: 100}
        This is a frame, and could be represented as a frame. The encoder would then need to
        send the name of each slot along with the slot values. On the other hand, if the encoder
        recognizes this is a rectangle specification, it can use the smallRect specifier. When
        using smallRect, the encoder does not need to send the slot names, since every
        smallRect has the same four slots.
        Decoders of this format must properly decode these cases, but encoders do not have to
        generate them.

Example of Newton Streamed Object Format
        Here is an example of a NewtonScript frame.

[p. 4-6]
x := {name: "Walter Smith",
                 cats: 2,
                 bounds: {left: 10, top: 14, right: 40, bottom: 100},
                 right: $\u2022,
                 phones: ["408-996-1010", nil]};
           x.phones[1] := SetClass("408-974-9094", 'faxPhone);
           x.nameAgain := x.name;

           The last two lines modify the frame in order to make the example more complex.
           If you print this frame it prints as:

           {   name: "Walter Smith",
               cats: 2,
               bounds: {left: 10, top: 14, right: 40, bottom: 100},
               uchar: $\u2022,
               phones: ["408-996-1010", <faxPhone, length 26>],
               nameAgain: "Walter Smith"}

           The streamed representation of this frame is:

           02060607046E616D650704636174730706626F756E6473070575636861720706
           70686F6E657307096E616D65416761696E081A00570061006C00740065007200
           200053006D006900740068000000080B0E0A64280220220502081A0034003000
           38002D003900390036002D00310030003100300000031A070866617850686F6E
           65003400300038002D003900370034002D003900300039003400000907

           This streamed representation translates as:

02—version number
06—kFrame [ID 0]
06—length, 6 slots
Slot tags:
   07 (kSymbol) 04 (length of name) 6E616D65 ("name") [ID 1]
   07 04 63617473 ("cats") [ID 2]
   07 06 626F756E6473 ("bounds") [ID 3]
   07 05 7563686172 ("uchar") [ID 4]
   07 06 70686F6E6573 ("phones") [ID 5]
   07 09 6E616D65416761696E ("nameAgain") [ID 6]
Slot values:
   08—kString [ID 7]
   1A—length, 26 bytes
   00570061006C00740065007200200053006D0069007400680000 ("Walter Smith")
   00—kImmediate
   08—Ref of the integer 2
   0B—kSmallRect [ID 8]

[p. 4-7]
0E (top=14) 0A (left=10) 64 (bottom=100) 28 (right=40)
02—kUnicodeCharacter
2022—The character code
05—kPlainArray [ID 9]
02—length, 2 slots
Slot values:
   08—kString [ID 10]
   1A—length, 26 bytes
   003400300038002D003900390036002D00310030003100300000 ("408-996-1010")
   03—kBinaryObject [ID 11]
   1A—length, 26 bytes
   Class:
      07(kSymbol) 08 (length of name) 66617850686F6E65 ("faxPhone")[ID 12]
   003400300038002D003900370034002D00390030003900340000 ("408-974-9094")
09—kPrecedent
07—ID 7 ("Walter Smith" object above)
