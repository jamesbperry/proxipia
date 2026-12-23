Welcome to NIE 2.0 Developer Goodies!

Before installing any of these sample packages on your Newton device, make sure that you have installed NIE 2.0. These samples will not work under NIE 1.0 or NIE 1.1.

This folder contains the current revision of the 2.0 API documentation as well as the two samples illustrating the new APIs.

The samples are: Thumb-11, RFC 868 NetTime-3.

Thumb is an example of a finger protocol client, completely rewritten for 2.0.

RFC 868 NetTime is an example of an application that uses RegInetLinkStatusChange to synchronize the Newton clock with a network time server whenever a link is established.

Both samples make extensive use of protoFSM which is now included as part of NIE 2.0.

List of New API calls in NIE 2.0

InetGrabLinkVerbose    (replaces InetGrabLink)
InetReleaseLinkVerbose (replaces InetReleaseLink)
InetBuildStatusFrame
InetGetIPAddress
InetIPAddressToString
InetIPStringToAddress
InetIsSameIPAddress
InetIsSameIPAddressStr
InetIsValidIPAddress
InetIsValidIPAddressStr
InetIsZeroIPAddress
InetObjectToString
RegInetLinkStatusChange
UnRegInetLinkStatusChange

List of deprecated API calls in NIE 2.0

InetGrabLink
InetReleaseLink

List of new options

'iexn' replaces 'iexp' ('iexn' allows a single byte of expedited data, whereas 'iexp' requires at least two)

