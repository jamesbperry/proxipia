# Newton Formats 1.1, Chapter 3: Newton Load Package Protocol

> Source: Newton Formats, version 1.1 (Apple, 1995/1997). Converted from PDF with layout kept;
> figures (Ref tag bits, object headers) are missing. `[p. N-M]` lines mark page starts.

[p. 3-1]
This chapter describes the protocol used to transfer packages from a desktop computer
        to a Newton device.

        ▲ WA R N I N G
        The protocol described here is compatible with all existing Newton
        ROMs. However, this specification may change without notice, and
        Apple may render it incompatible in future Newton systems.

Protocol Overview
        Newton communicates with the desktop machine by exchanging Newton event
        commands. The general structure of these event commands is:

        'newt'
        'dock'
        'aaaa'      // The specific command
        length      // the length of the following command
        data        // data, if any
        In the commands described in this chapter, all data is padded with nulls to 4 byte
        boundaries. The length associated with each command is the length (in bytes) of the data
        following the length field. The length does not include any padding that might be
        added to the end of the command.

[p. 3-2]
Loading a Package
        The protocol necessary to load a package is very simple and is illustrated below.
          Desktop                            Newton
                                     <-      kDRequestToDock
          kDInitiateDocking ->
                                     <-      kDNewtonName
          kDSetTimeout               ->
                                     <-      kDResult
          kDLoadPackage              ->
                                     <-      kDResult
          kDDisconnect               ->

        The following is a summary of all the commands that can be used and their four-letter
        definition:
          kDRequestToDock            'rtdk'
          kDNewtonName               'name'
          kDInitiateDocking 'dock'
          kDSetTimeout               'stim'
          kDResult                   'dres'
          kDLoadPackage              'lpkg'
          kDDisconnect               'disc'

        All commands begin with the sequence -- 'newt', 'dock' -- as shown in the general form
        on the preceding page. For simplicity, that's not shown in the descriptions that follows.

        Newton -> Desktop
          kDRequestToDock
                            'rtdk'
                            length = 4
                            protocol version = 9
        This command is sent to the desktop after the connection is established using AppleTalk,
        serial, etc. (when the user taps the connect button). The protocol version is the version of
        the messaging protocol that's being used and should always be set to the number 9 for
        the version of the protocol defined here.

[p. 3-3]
kDNewtonName
                    'name'
                    length
                    version info
                    name
This command is sent in response to a correct kDInitiateDocking command from the
desktop. The version info includes things like machine type (for example, J1), ROM
version, and so on. There is no requirement to process this information: it can simply be
skipped when loading a package. To skip over this information, just read length bytes
from the connection and proceed to the next command. Here's a full description of
what's in the version info (each is a long):
       length of version info in bytes
       newtonUniqueID - a number uniquely identifying the newton
       manufacturer id
       machine type
       rom version
       rom stage
       ram size
       screen height
       screen width
       system update version
       Newton object system version
       signature of internal store
       vertical screen resolution
       horizontal screen resolution
       screen depth
The version info is followed by the Newton owner’s name sent as a Unicode string
including the terminating zeros at the end. The string is padded to an even 4 bytes by
adding zeros as necessary (the padding bytes are not included in the length sent as part
of the command header).

Desktop-> Newton
  kDInitiateDocking
                       'dock'
                       length = 4
                       session type = 4

[p. 3-4]
This command should be sent to the Newton in response to a kDRequestToDock
command. Session type should be 4 to load a package.
  kDSetTimeout
                    'stim'
                    length = 4
                    timeout in seconds = 30
This command sets the timeout for the connection (the time the Newton will wait to
receive data befor it disconnects). This time is usually set to 30 seconds.
  kDLoadPackage
                    'lpkg'
                    length
                    package data
This command will load a package into the Newton's default store. The package data
should be padded to an even multiple of 4 by adding zero bytes to the end of the
package data. The length should be the file length of the package file. The package data
itself should be the contents of the data fork of the package file.
  kDDisconnect
                    'disc'
                    length   = 0
This command is sent to the Newton when the load package operation is complete. Be
sure to give the Newton time to read the command before disconnecting to avoid an
error appearing on the Newton.

Desktop-> Newton or Newton<-Desktop
  kDResult
           'dres'
           length = 4
           error code
This command can be sent for two reasons: to indicate that the Newton or desktop can
proceed or to indicate an error. In the first case a 0 error code is sent to indicate that the
protocol can proceed. In the second case, the connection is dropped after the error is
processed.
