# Newton OS 2.1 Engineering Documents, Chapter 8: Dial-In Networks ERS

> Source: Newton OS 2.1 Engineering Documents (Apple, preliminary draft, Oct 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 8-1]
The dial-in network application program interface (API) allows you to add
dial-in networks to augment the built-in SprintNet and ConcertNet networks
already in the system. A dial-in network basically provides phone numbers
for an application (or transport) to call to get access to the network.
For example, a CompuServe mail client would need to register a
CompuServe dial-in network to supply numbers for connecting to the
CompuServe network.
The primary function of a dial-in network is to supply phone numbers to call
given a particular location. It supplies these phone numbers by providing a
function to be called by elements such as the connection slip and the Internet
Enabler. This function returns the possible numbers.
Dial-in networks are stored in a registry in the system. To register a dial-in
network with the system, a developer must put a dial-in network into this
registry. A developer does this by calling the registration function
RegDialinNetwork, passing in a network frame that describes the dial-in
network; see “Network Frame” (page 8-2).

[p. 8-2]
Data Structures 8
Two data structures are used with this API: access frames (page 8-2) and
network frames (page 8-2).
Access Frame 8
An access frame contains the following slots:
Slot descriptions
mailNewtwork A symbol for the network.
mailPhone A string for the phone number.
baud An integer indicating the baud rate.
Network Frame 8
A network frame contains the following slots:
Slot descriptions
title A string describing the network, such as "SprintNet"
or "ConcertNet".
id A symbol uniquely identifying the network,
GetAccessNumbers A function described in “GetAccessNumbers”
(page 8-2).
GetAccessNumbers 8
networkFrame:GetAccessNumbers(worksiteFrame, cityFrame)
Called to retrieve an array of access numbers for a given worksite or city.
worksiteFrame A frame of the format of a Names worksite soup entry;
see “Worksite Entries” (page 16-24) in Chapter 16,

[p. 8-3]
“Built-in Applications and System Data Reference,” in
Newton Programmer’s Reference .
cityFrame A frame with the same format as the frames returned by
the GetCityEntry function; see “GetCityEntry”
(page 16-82) in Chapter 16, “Built-in Applications and
System Data Reference,” in Newton Programmer’s
Reference .
This function should return either an array of access frames, or nil if no
numbers are available; access frames are described in “Access Frame”
(page 8-2). You should never, however, return the empty array ([]).
It is up to you to implement a mechanism to store and retrieve these access
numbers. One possible implementation is to store a frame containing this
data in your package. If this data needs to be dynamic, to add new access
numbers for example, you will probably want to create a soup for this data.
Global Functions 8
The following functions are provided.
RegDialinNetwork 8
RegDialinNetwork(networkSym, networkFrame) //platform file fn.
Registers a new dial-in network with the system.
IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:
call kRegDialinNetworkFunc with (networkSym, networkFrame);
◆
networkSym A symbol uniquely identifying the network
networkFrame A network frame, as described in “Network Frame”
(page 8-2).

[p. 8-4]
This function should usually be called from your part’s InstallScript, as in
the following code sample:
DefConst ( 'dudeNetFrame,
{
title: "DudeNet",
id: 'dudeNet,
GetAccessNumbers: func(worksite,city)
begin
local result := [];
if worksite then
AddArraySlot (
result,
{
mailPhone:"111-1111",
mailNetwork: 'dudeNet,
baud: 9600
}
)
if city then
AddArraySlot (
result,
{
mailPhone:"222-2222",
mailNetwork: 'dudeNet,
baud: 2400
}
)
result;
end
}
);
partData := {};
InstallScript := func(partFrame,removeFrame) //auto part
begin
call kRegDialinNetworkFunc with ('dudeNet,dudeNetFrame);
end;

[p. 8-5]
UnRegDialinNetwork 8
UnRegDialinNetwork(networkSym) //platform file function
Unregisters a dial-in network from the system which had been registered
with a call to RegDialinNetwork.
IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:
call kUnRegDialinNetworkFunc with (networkSym);
◆
networkSym The symbol used in the call to RegDialinNetwork.
This function should usually be called from your part’s RemoveScript.
GetLocalAccessNums 8
GetLocalAccessNums(entry, which) //platform file function
Retrieves an array of access frames given a location frame and an array of
dial-in network symbols to look for; see “Access Frame” (page 8-2).
IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:
call kGetLocalAccessNumsFunc with (entry, which);
◆
entry A location frame. Can be a worksite or a city location. If
nil, GetLocalAccessNums uses the current emporium
and city location.
For information on these various entities see the
following sections of Chapter 16, “Built-in Applications

[p. 8-6]
and System Data Reference,” in Newton Programmer’s
Reference :
worksites “Worksite Entries” (page 16-24), worksite
entries are a type of Names soup entry.
cities “GetCityEntry” (page 16-82), the
GetCityEntry function returns a city
location frame.
the current emporium
“User Configuration Variables”
(page 16-105), the currentEmporium
variable contains an alias to a Names
worksite soup entry.
which An array of network symbols. Usually the transport's
networkSymbols array if the Mail Enabler is used.
Matches to all these symbols are returned.
This function returns an array of access frames; see “Access Frame”
(page 8-2).
Note
If the mail transport does not contain the networkSym for the
dial-in network within its networkSymbols slot, the network
phone numbers will not appear in the connection slip. ◆
GetAllDialinNetworks 8
GetAllDialinNetworks() //platform file function
Returns an array of all the dial-in network frames that are registered in the
system; see “Network Frame” (page 8-2).
IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:
call kGetAllDialinNetworksFunc with ();
◆

[p. 8-7]
GetDialinNetwork 8
GetDialinNetwork(networkSym) //platform file function
Returns the dial-in network frame that corresponds to networkSym; see
“Network Frame” (page 8-2).
IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:
call kGetDialinNetworkFunc with (networkSym);
◆
networkSym The symbol of the network whose frame to return.

[p. 8-8]

Overview 9-1
