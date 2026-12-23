# Newton Programmer's Reference 2.0, Chapter 16: Built-in Applications and System Data Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 16-1]
This chapter describes the constants, data structures, protos, functions, and
       soup formats used to interface with the built-in applications and other
       system data.

Names Reference
       This section describes the constants, data structures, protos, methods,
       functions, and soup formats of the Names application.

       Names Constants
       The constants described in this section are used by the Names application.

[p. 16-2]
Table 16-1      Names card layouts

Constant                Value        Description
kSquiggle              0             Layout that uses squiggly line.
kPlain                 1             Plain layout.
kSeparate              2             Layout with dashed lines.
kCross                 3             Layout with crossed lines.
None Available         4             Layout with bullet holes all over.
None Available         5             Layout with dotted fading line.
None Available         6             Layout with big bullet holes in a
                                     single line.

Names Data Structures
This section describes the special slots used in Names dataDefs and
viewDefs.

Names Data Definition Frame
Names data definition frames contain the following special slots, in addition
to the standard data definition slots. For information on the standard set of
dataDef slots, see “newtStationery” (page 4-3).

Slot descriptions
overviewIcon   A tiny version of the icon in the icon slot, to use when
               displaying this kind of card in an overview. You should
               keep the icon smaller than 11x11 pixels; a larger icon
               looks awkward in the overview. Nil values are not
               allowed.
viewsToDisplay An array of symbols for the names of viewDefs
               registered for this data definition. This is needed so that
               all the viewDefs will show up in the All Info view.

[p. 16-3]
Names View Definition Frame
Names view definition frames contain a special slot called infoFrame, in
addition to the standard view definition slots; see “viewDef Frame”
(page 4-1).
The infoFrame should have the following slots:

Slot descriptions
checkPaths             An array of paths to data collected by this layout.
checkPrefix            An array of two path expressions. The first is the path
                       for the first data set, or true if the first data set should
                       be stored at the top level of the soup entry. The second
                       is the path for subsequent data sets (or nil if no
                       multiple data sets are allowed). If the second path is
                       nil, the viewDef appears in the Add picker until the
                       user chooses it and adds data to it. At that point, no
                       more data of that type can be added, and the item is
                       removed from the Add picker.
stringData             Set to true if the data sets consist of single strings. A
                       nil value means frames are created for each item rather
                       than strings.
format                 A string to be passed to the ParamStr utility function
                       along with the data set. The string returned by
                       ParamStr is used to display in the All Info view.
                       Alternatively, you can define a FormatFunc method in
                       this frame.
FormatFunc             Instead of including a format slot, you may define this
                       method, but you must do one or the other.
                       This method is passed one argument, pathArray, an
                       array of the data in the data set, corresponding to the
                       paths in the checkPaths slot. It should return a string
                       to be displayed in the All Info view.

[p. 16-4]
Names Protos
The protoPersonaPopup and protoEmporiumPopup protos provide
pickers for personae and emporia.

protoPersonaPopup
Lets the user maintain and switch between different owner cards, or
“personae.” Here’s an example:

The diamond appears only if there is more than one owner card; otherwise
you see just a name without a diamond. Tapping the name produces a picker
showing the names of all owner cards stored by the Names application in
this Newton device.
The methods JamIt and SetupText described below are defined in this
proto.

JamIt
myPersonaPopup:JamIt()
Calls SetupText and updates the screen. This method should be called if
the current settings change.

SetupText
myPersonaPopup:SetupText()
Returns a string to display as the current persona. If more than one persona
is available, a diamond is appended to the beginning of the string.

[p. 16-5]
protoEmporiumPopup
This proto is used for a picker that lets the user maintain and switch between
different information relevant to various places she may be in. Here’s an
example:

When the user chooses a different emporium or city, information like time
zone, area code, and so on is changed to reflect the different location.
Choosing “Other City” allows the user to pick a different city anywhere in
the world.
The methods JamIt and SetupText described below are defined in this
proto.

JamIt
myEmporiumPopup:JamIt()
Calls SetupText and updates the screen. This method should be called if
the current settings change.

SetupText
myEmporiumPopup:SetupText()
Returns a string to display as the current emporium. If more than one
emporium is available, a diamond is appended to the beginning of the string.

Names Functions and Methods
This section lists the Names functions and methods. To obtain a reference to
the Names application to send one of these messages, use this code:

GetRoot().cardfile

[p. 16-6]
Note that future Newton devices may not include the Names application.
You should therefore check for the existence of the Names application before
trying to access it. Use the following code to test for this:

if GetRoot().cardfile then ...

AddCard
cardfile:AddCard(dataDefType, entryFrame)
Creates a new card in the Names application.
dataDefType            A symbol giving the data definition type for the new
                       Names entry. The following symbols are allowed for the
                       built-in dataDefs: 'person, 'owner, 'group,
                       'company, or 'worksite.
entryFrame             A frame containing any number of those slots listed
                       under “Names Soup Format” (page 16-15) for the type
                       of soup entry specified in the dataDefType parameter. See
                       “Person Entries” (page 16-15), “Owner Entries”
                       (page 16-18), “Group Entries” (page 16-20), “Company
                       Entries” (page 16-21), or “Worksite Entries” (page 16-22).
This function returns the newly created entry, or nil if none was created.
(The entry is not created if dataDefType is invalid.)

AddCardData
cardfile:AddCardData(entry, layoutSym, newData)
Adds information to a Names soup entry. It allows you to specify an entry
and add a string or frame to it.
entry                  The entry in the Names soup to which you want to add
                       data.
layoutSym              A symbol giving the data definition type for the
                       additional Names layout symbol. The possible values of
                       this parameter depend on the dataDefType of entry.

[p. 16-7]
This parameter can be the name registered with the
                       Names application for a custom viewDef.
                       If the dataDefType of entry is 'person, layoutSym can be
                       'name, 'company, 'address, 'phone, 'email, 'pager,
                       or 'personal.
                       If the dataDefType of entry is 'owner, layoutSym can be
                       'name, 'company, 'address, 'phone, 'email, 'pager,
                       'personal, 'signature, 'creditCard, or
                       'bankAccount.
                       If the dataDefType of entry is 'company, layoutSym can
                       be 'name, 'address, 'phone, or 'email.
                       If the dataDefType of entry is 'worksite, layoutSym can
                       be 'connection or 'mailInfo.
newData                The data you wish to add. The type of this parameter
                       must be appropriate for the value of layoutSym. See the
                       description under the appropriate section of “Names
                       Soup Format” (page 16-15).
                       This parameter can be an object of the proper format for
                       a custom viewDef.
                       Note that some of the possible values for layoutSym do
                       not have a corresponding slot in the description of the
                       soup entries.
                       The symbols 'phone, 'pager, 'creditCard, and
                       'bankAccount are elements of the arrays described in
                       the soup format. That is, if you pass in 'phone for
                       layoutSym, newData should be an element to add to the
                       'phones array.
                       If you pass in 'personal for layoutSym, newData
                       should be a frame with either an 'anniversary or a
                       'bday slot (or both). These slots have the same
                       meaning as the soup entry slots.

[p. 16-8]
Similarly, if you pass in 'connection for layoutSym,
                       newData should be a frame with a 'connectionPhone
                       and 'connectionNetwork slots. These slots have the
                       same meaning as the soup entry slots.
                       And, if you pass in 'emailInfo for layoutSym, newData
                       should be a frame such as that returned by the
                       BcEmailNetwork method (page 16-10). That is, it
                       should have the following three slots: 'mailPhone,
                       'baud, and 'mailNetwork.
For example, to add a new affiliate to a person card:

GetRoot().cardfile:AddCardData( aPersonEntry, 'name,
      {first: "Test", last: "This"});

To add a fax number to a company:

GetRoot().cardfile:AddCardData ( aCompanyEntry, 'phone,
      SetClass( MakePhone( {areacode: "617",
      phone:"555-1212"}), 'faxPhone));

AddLayout
cardfile:AddLayout(layout)
Adds a layout to the Show picker, under a line below Card and All Info. The
layout should be based on the newtLayout proto. Remove layouts added
with this method by using the Names method SafeRemoveLayout.
layout                 The layout you want to add. This layout must have the
                       following slots:
                       name           A string shown in the Show picker.
                       symbol         A symbol, which includes your developer
                                      signature, uniquely identifying this
                                      layout. This symbol must be passed to the
                                      EnsureInternal function.
                       type           Set this slot to the symbol 'viewer.

[p. 16-9]
protection
                                      Set this slot to the symbol 'private.

BcCreditCards
cardfile:BcCreditCards(inEntry, inWhich)
Returns the frame stored in the creditCards slot (page 16-19) of an owner
soup entry.
inEntry                An owner entry in the Names soup.
inWhich                The class of the string in the
                       creditCards.creditCardName slot of owner entries
                       to find. Or an array of class symbols, in which case an
                       array of matches for each symbol is returned.
                       Phone card classes begin with a
                       '|string.card.phoneCard| prefix. Credit card
                       classes begin with a '|string.card.creditCard|
                       prefix. For a full list of the built-in classes see the
                       description of the creditCards.creditCardName
                       slot of owner entries in “Owner Entries” (page 16-18).

BcCustomFields
cardfile:BcCustomFields(inEntry, inWhich)
Returns an array containing frames with custom field information. These
frames have two slots: the label slot contains the label for the custom
field, and the value slot contains the value stored in the slot of that
custom field. The method returns nil if no frames are found.
inEntry                An entry in the Names soup.
inWhich                The name of the custom slot. Nil returns all custom
                       fields. If this parameter is an array of symbols instead of
                       a single symbol, the matches for all the symbols are
                       returned.

[p. 16-10]
BcEmailAddress
cardfile:BcEmailAddress(entry, which)
Takes a soup entry and an e-mail type, and returns an array of frames with
e-mail information. The email slot in these frames is a string representing
the e-mail address. If the entry is an owner card, the frame may also contain
an emailPassword slot, which holds the password string. The method
returns nil if no frames are found.
entry                  An entry in the Names soup.
which                 The class of the e-mail address to find. The built-in
                      e-mail address classes are listed under the email slot of
                      person entries in “Person Entries” (page 16-15).
                       If this parameter is an array of symbols instead of a
                       single symbol, matches for all symbols are returned.

BcEmailNetwork
cardfile:BcEmailNetwork(entry, type)
Takes a soup entry and the type of e-mail network, and returns information
about the entry’s e-mail network.
entry                  An entry in the Names soup.
type                   The type of network ('sprint or 'concert). If this
                       parameter is an array of symbols instead of a single
                       symbol, matches for all the symbols are returned.
This method returns an array of frames with the following slots:

Slot description
mailNetwork            A network type symbol.
mailPhone              A string for a phone number.
baud                   An integer, the baud rate.
The method returns nil if no frames are found.

[p. 16-11]
BcPhoneNumber
cardfile:BcPhoneNumber(inEntry, inWhich)
Returns an array of phone numbers, as strings, for the soup entry specified in
inEntry.
inEntry                An entry in the Names soup.
inWhich                The class of the phone numbers to return. The built-in
                       phone address classes are listed under the phones slot
                       of person entries in “Person Entries” (page 16-15). For
                       example, to get voice numbers pass in 'phone; to get
                       fax numbers, pass in 'faxPhone.

OpenTo
cardfile:OpenTo(entry,nil)
Opens the card specified by the entry parameter. This method opens the
Names application if necessary. If Names is open, you should use the
ShowFoundItem method.
entry                  The Names soup entry to show.
nil                    Always pass nil for the second parameter.
The return value of this function is undefined.

ReplaceInkData
cardfile:ReplaceInkData(entry, layoutSym, oldString, checkPath,
newString)
Replaces a specified ink string in a Names soup entry with a recognized
string.
entry                  The entry in the Names soup to which you want to add
                       data.
layoutSym              A symbol identifying the data definition of entry. See the
                       layoutSym parameter to the AddCardData method.
oldString              The ink string to replace.

[p. 16-12]
checkPath              The additional path where the data is found; see
                       “Names View Definition Frame” (page 16-3).
newString              The recognized string to replace oldString.

RegNamesRouteScript
RegNamesRouteScript(symbol, routeScriptFrame) // platform
file function
Adds an application-defined action to the Action picker in the Names
application. The companion to this function is UnRegNamesRouteScript
(page 16-14).

IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:

call kRegNamesRouteScriptFunc with (symbol, routeScriptFrame);
 ▲

symbol                 A unique symbol identifying the action you are adding.
                       You should append your developer signature to ensure
                       that this symbol is unique.
routeScriptFrame       A frame describing the routing action, as described in
                       Chapter 21, “Routing Interface,” of Newton Programmer’s
                       Guide. This frame is summarized below:

{
title: string,                 // string name of picker item
icon: bitmap object,           // icon for picker item
RouteScript: symbol,           // func called if this action chosen
appSymbol: symbol,             // symbol for context of RouteScript
GetTitle: function             // supplied instead of title slot
...                            // other slots used by your app
}

Here’s an example of using the RegNamesRouteScript function:

[p. 16-13]
call kRegNamesRouteScriptFunc with
('|EntryDumper:PIEDTS|,
   { GetTitle: func(target) begin
           if GetTargetCursor(target, nil):entry() then
              "Dump entry";
           else
              nil;// no selections, so don't show in list
       end,
       icon: nil,
       RouteScript: func(target, targetView) begin
           local curs:=GetTargetCursor(target, nil);
           local e := curs:Entry();
           while e do begin
              print(e);
              e:=curs:Next();
           end;
       end
   });

Note
The return value of this function is undefined; do not rely
on it. ◆

SafeRemoveLayout
cardfile:SafeRemoveLayout(layout) // platform file function
Safely removes a cardfile layout added by AddLayout (page 16-8) from the
Names application.

IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:

call kCardFileSafeRemoveLayoutFunc with (layout);
 ▲

[p. 16-14]
layout                 A symbol identifying the cardfile layout you want to
                       remove. This is the same symbol you passed to the
                       cardfile method AddLayout to add the layout.
The return value of this function is undefined; do not rely on it.

ShowFoundItem
cardfile:ShowFoundItem(entry,nil)
Opens the card specified by the entry parameter. This method requires that
the Names application be open. If Names is closed, you should use the
OpenTo method.
entry                  The Names soup entry to show.
nil                    Always pass nil for the second parameter.
The return value of this function is undefined.

UnRegNamesRouteScript
UnRegNamesRouteScript(symbol)// platform file function
Removes an application-defined action from the Action picker in the Names
application. It removes only actions added by RegNamesRouteScript
(page 16-12).

IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:

call kUnRegNamesRouteScriptFunc with (symbol);
 ▲

symbol                 A symbol identifying the action you are removing.

Note
The return value of this function is undefined; do not rely
on it. ◆

[p. 16-15]
Here’s an example of using the UnRegNamesRouteScript function:

call kUnRegNamesRouteScriptFunc with
('|EntryDumper:PIEDTS|);

Names Soup Format
This section describes the format of entries in the Names soup. Five different
types of entries are stored in this soup: persons, owners, groups, companies,
and worksites. You can identify an entry by calling the ClassOf function on
the entry. ClassOf(entry) returns one of the following symbols: 'person,
'owner, 'group, 'company, or 'worksite.
The slots contained in these entry frames are described in “Person Entries”
(page 16-15), “Owner Entries” (page 16-18), “Group Entries” (page 16-20),
“Company Entries” (page 16-21), and “Worksite Entries” (page 16-22).

Person Entries
Person entries consist of a frame with the following slots:

Slot descriptions
version                The version number of the Names application.
class                  The symbol 'person.
cardType               An integer; see Table 16-1 “Names card layouts.”
name                   A frame with the following slots:
                       honorific A string or rich string for an honorific
                                     title; e.g., “Ms.” or “Dr.”
                       first         A string or rich string for a first name.
                       last          A string or rich string for a last name.
                       title         A string or rich string for a job title.
names                  An array of affiliated names, such as company contacts,
                       family members, and so on, added by the user by
                       picking “Affiliate” from the “Add” picker. This array
                       contains frames such as that for the name slot.

[p. 16-16]
company                A string or rich string for the company name.
title                  A string or rich string representing this person’s title at
                       the company stored in company.
companies              An array of frames of type {company:
                       stringOrRichString, title: stringOrRichString}.
address                A string or rich string for the first line of an address.
address2               A string or rich string for the second line of an address.
addresses              An array of frames for additional addresses. These
                       frames contain the following slots: address,
                       address2, city, region, postal_code, and
                       country.
city                   A string or rich string for a city.
region                 A string or rich string for region (a state in the U.S.).
postal_code            A string or rich string for postal code (zip code in U.S.).
country                A or rich string naming the country. If this is a standard
                       (not rich) string that is recognized by the system as the
                       name of a country, it will have a class as set by
                       SetCountryClass; for more information on this, see
                       the description of SetCountryClass.
phones                 An array that contains strings or rich strings for phone
                       numbers. The user can set the class of this string by
                       picking from the Phones popup. The built-in phone
                       classes are:
                       phone
                       homePhone
                       workPhone
                       faxPhone
                       carPhone
                       mobilePhone
                       homefaxPhone

[p. 16-17]
email                  A string or rich string for an e-mail address. The user
                       can set the class of this string by picking from the Email
                       popup. The built-in e-mail classes are:
                       |string.email|
                       |string.email.internet|
                       |string.email.aol|
                       |string.email.compuserve|
                       |string.email.mcimail|
                       |string.email.attmail|
                       |string.email.easylink|
                       |string.email.prodigy|
                       |string.email.genie|
                       |string.email.delphi|
                       |string.email.msn|
                       |string.email.interchange|
                       |string.email.radiomail|
emailAddrs             An array of frames of additional e-mail addresses with
                       the following slot:
                       email           A string or rich string. The user can set
                                      the class of this string by picking from the
                                      Email popup. The built-in e-mail classes
                                      are listed under the email slot.
emailPassword          Always nil.
pagers                 An array of pager information frames. Each frame can
                       have the following slots:
                       pagerNum A string or rich string for a pager number.
                                      The user can set the class of this string by
                                      picking from the Pagers popup. The
                                      built-in pagers classes are:
                                      |string.pager|
                                      |string.pager.skytel|
                                      |string.pager.mobilcomm|
                                      |string.pager.embarc|

[p. 16-18]
pagerPIN A string or rich string for a pager PIN.
bday           Either an integer for the date the user entered for the
               birthday in the number of minutes passed since
               midnight, January 1, 1904, or a string or rich string.
bdayEvent      An alias to a Dates event. For more information on
               entry aliases, see Chapter 11, “Data Storage and
               Retrieval,” in Newton Programmer’s Guide.
anniversary    Either an integer for the date the user entered for the
               anniversary, in the number of minutes passed since
               midnight, January 1, 1904, or a string or rich string.
anniversaryEvent
               An alias to a Dates event. For more information on
               entry aliases, see Chapter 11, “Data Storage and
               Retrieval,” in Newton Programmer’s Guide.
notes          An array of note objects. Each element in this array is a
               frame with the same format as the data slot in a soup
               entry in the Notes application; see “Notes Soup Format”
               (page 16-82).
sorton         A string (not a rich string because of sorting).

Owner Entries
Owner entries consist of a frame with the same slots as in “Person Entries”
(page 16-15). However, three of the slots hold different values, and there is an
additional slot. The following three slots exist in person entries, but have
different meanings:

Slot descriptions
class                  The symbol 'owner.
emailPassword          A string for the owner’s e-mail password.
emailAddrs             An array of frames of additional e-mail addresses with
                       the following slots:
                       email           A string or rich string. The user can set
                                      the class of this string by picking from the
                                      Email popup. The built-in e-mail classes

[p. 16-19]
are listed under the email slot for person
                                 entries.
                       emailpassword
                                 A string.
There is one additional slot in owner entries:
owner                  A frame with the slots shown below.

Slot descriptions for owner frame
bankAccounts           An array of frames corresponding to bank accounts.
                       These frames contain the following slots:
                       bankAcctNum
                                     A string or rich string that contains the
                                     account number.
                       bankContactNum
                                     A phone number string or rich string for
                                     the bank account contact.
creditCards            An array of frames corresponding to credit card
                       accounts. These frames contain the following slots:
                       creditCardName
                                     A string or rich string for the credit card’s
                                     name. The user can set the class of this
                                     string by picking from the Card popup.
                                     The built-in credit card classes are:
                                |string.card|
                                |string.card.phonecard|
                                |string.card.creditcard|
                                |string.card.phonecard.att|
                                |string.card.phonecard.mci|
                                |string.card.phonecard.sprint|
                                |string.card.creditcard.visa|
                                |string.card.creditcard.mastercard|
                                |string.card.creditcard.amex|
                                 |string.card.creditcard.discover|

[p. 16-20]
creditCardNum
                                     A string or rich string for the account
                                     number.
                       creditCardExpDate
                                     Either an integer for the expiration date,
                                     in number of minutes since midnight,
                                     January 1, 1904, or a string or rich string.
                       creditCardContactNum
                                     A string or rich string for the phone
                                     number of the credit card account contact.
signature              The signature the user entered in the signature slip. It is
                       an ink frame.

Group Entries
A group entry consists of a frame with the following slots:
version                The version number of the Names application.
class                  The symbol 'group.
cardType               An integer; see Table 16-1 “Names card layouts.”
group                  A string or rich string for the group’s name.
groupInfo              Contains a frame with the following slot:
                       nowShowing Either the value 'selected or 'all.
                                      This reflects whether the user has checked
                                      the Selected Only box in the view that
                                      adds people to the group.
members                An array containing name reference frames representing
                       the members of the group. These frames are described
                       in “Name References” (page 5-1) in Newton
                       Programmer’s Reference.
notes                  An array of note objects. Each element in this array is a
                       frame with the same format as the data slot in a soup
                       entry in the Notes application; see “Notes Soup Format”
                       (page 16-82).
sorton                 A string (not a rich string because of sorting).

[p. 16-21]
Company Entries
Company entries consist of a frame with the following slots:
version                The version number of the Names application.
class                  The symbol 'company.
name                   The name the user added by picking “affiliate” from the
                       Add picker. It is a frame with the following slots:
                       honorific A string or rich string for an honorific
                                       title, e.g., “Ms.” or “Dr.”
                       first           A string or rich string for a first name.
                       last            A string or rich string for a last name.
                       title           A string or rich string for a job title.
names                  An array of affiliated names; as added by the user by
                       picking “Affiliate” from the “Add” picker, such as
                       company contacts, family members, and so on. This
                       array contains frames such as that for the name slot.
cardType               An integer; see Table 16-1 “Names card layouts.”
company                A string or rich string for the company name.
address                A string or rich string for the first line of the address.
address2               A string or rich string for the second line of the address.
addresses              An array of frames for additional addresses. These
                       frames contain the following slots: address,
                       address2, city, region, postal_code, and
                       country.
city                   A string or rich string containing the name of a city.
region                 A string or rich string for region (state in U.S., province
                       in Canada).
postal_code            A string or rich string for postal code (zip code in U.S.).
country                A or rich string naming the country. If this is a standard
                       (not rich) string that is recognized by the system as the
                       name of a country, it will have a class as set by
                       SetCountryClass; for more information on this, see
                       the description of SetCountryClass.

[p. 16-22]
phones                 An array of strings or rich strings containing phone
                       numbers. The user can set the class of these string by
                       picking from the Phone popup. The built-in phone
                       classes are listed under the phones slot for person
                       entries.
email                  A string or rich string for an e-mail address. The user
                       can set the class of this string by picking from the Email
                       popup. The built-in e-mail classes are listed under the
                       email slot for person entries.
emailAddrs             An array of frames of additional e-mail addresses of the
                       format {email:stringOrRichString}.
notes                  An array of note objects. Each element in this array is a
                       frame with the same format as the data slot in a soup
                       entry in the Notes application; see “Notes Soup Format”
                       (page 16-82).
sorton                 A string (not a rich string because of sorting).

Worksite Entries
Worksite entries consist of a frame with the following slots:
version                The version number of the Names application.
class                  The symbol 'worksite.
cardType               An integer; see Table 16-1 “Names card layouts.”
place                  A string or rich string for the place name.
dialingPrefix          A string or rich string for dialing prefix needed to get an
                       outside line from this worksite.
areaCode               A string or rich string for the area code of this worksite.
printer                A string representing the printer the user has chosen
                       from among network printers.
mailAccess             An array of frames of the following form:
                       {mailPhone:stringOrRichString,
                       mailNetwork:'concert,
                       baud:1200}

[p. 16-23]
connectionPhone A phone number string to access e-mail at this site.
        connectionNetwork
                        A string for the AppleTalk Name Binding Protocol
                        (NBP) address. The format of this string is
                        "computerName:Docker@zone".
        cityAlias        An alias to an entry from an undocumented soup
                        which contains informations about the closest city. The
                        soup entry contains slots for the city name, its country,
                        latitude and longitude, etc.
                               For more information on entry aliases, see Chapter 11,
                               “Data Storage and Retrieval,” in Newton Programmer’s
                               Guide.
        countrySymbol          A symbol representing the country.
        country                A or rich string naming the country. If this is a standard
                               (not rich) string that is recognized by the system as the
                               name of a country, it will have a class as set by
                               SetCountryClass; for more information on this, see
                               the description of SetCountryClass.
        notes                  An array of note objects. Each element in this array is a
                               frame with the same format as the data slot in a soup
                               entry in the Notes application; see “Notes Soup Format”
                               (page 16-82).
        sorton                 A string (not a rich string because of sorting).

Dates Reference
        This section describes the variables, constants, and protos used by the Dates
        application. Also covered are all the Dates methods and functions, and the
        exceptions they throw, and the Dates soup format.

[p. 16-24]
Dates Variables and Constants
This section lists two variables you may set, and the constants used by the
Dates application.

Table 16-2      Dates variables

Variable                      Description
firstDayOfWeek                Specifies what the first day of the week should be, for
                              display purposes. It holds an integer value from 0 to
                              6, where 0 means Sunday, 1 means Monday, and so
                              on. The default value is 0; that is, display all months
                              with Sunday as the first day of the week. This
                              variable is either part of the user configuration data,
                              or in the locale bundle frame.
useWeekNumber                 If non-nil, the Dates application displays the week
                              number in the upper-left corner of its view. The first
                              week of the year is number 1 and the last week is
                              number 52. This variable is a slot in the locale bundle
                              frame.

Table 16-3      Dates constants for the day of the week

Constant              Value                 Description
kSunday               0x00000800            Sunday
kMonday               0x00000400            Monday
kTuesday              0x00000200            Tuesday
kWednesday            0x00000100            Wednesday
kThursday             0x00000080            Thursday
kFriday               0x00000040            Friday
kSaturday             0x00000020            Saturday
kEveryday             0x00000FE0            Every day in the week

[p. 16-25]
Table 16-4      Dates constants for repeatType

Constant               Value       Description
kDayOfWeek             0           Meeting recurs on a specific week
                                   day of any week in the month.
kWeekInMonth           1           Meeting recurs in a specified week
                                   of the month.
kDateInMonth           2           Meeting recurs on a certain day of
                                   each month.
kDateInYear            3           Meeting recurs on a certain day of
                                   each year.
kPeriod                4           Meeting recurs on a specific day
                                   every two weeks.
kNever                 5           Meeting does not recur.
                       6           Reserved for internal use.
kWeekInYear            7           Meeting recurs in a specified week
                                   of the year.

Table 16-5      Other date constants

Constant                Value               Description
kForever                0x1FFFFFFF          A special value.
kMaxyear                2919                The largest year value handled.
kYearMissing            2920                The nearest leap year before
                                            kForever. The string parser uses it
                                            to indicate that the year is missing
                                            in the date string.

[p. 16-26]
Table 16-6      Dates constants for the weeks in a month

Constant              Value               Description
kFirstWeek            0x00000010          The first week in the month.
kSecondWeek           0x00000008          The second week in the month.
kThirdWeek            0x00000004          The third week in the month.
kFourthWeek           0x00000002          The fourth week in the month.
kLastWeek             0x00000001          The last week in the month.
kEveryWeek            0x0000001F          Any week in the month.

Table 16-7      Compatible icon and meeting/event types

Icon type                  Compatible meeting/event types
'Meeting                   Any type of meeting, but not events.
'WeeklyMeeting             Only meetings that repeat on the same day
                           each week.
'Event                     Any type of event.
'MultiDayEvent             Only events that repeat every day.
'AnnualEvent               Only events that repeat on the same day
                           each year.

Dates Protos
The Dates application uses the two protos protoRepeatPicker displays
and protoRepeatView to allow the user to pick how a meeting or event
repeats. You may wish to use these if you are creating your own meeting slip.

[p. 16-27]
protoRepeatPicker
Based on protoLabelPicker, protoRepeatPicker displays a picker of
repeating meeting types. This proto assumes the existence of a declared child
of an ancestor of the protoRepeatPicker proto named RepeatingView
that derives from protoRepeatView. Picking Other from the choice of
repeating meeting types opens the RepeatingView.
The following graphic shows this picker after it’s been tapped:

The protoRepeatPicker has the following slots:

Slot descriptions
selectedMeeting
                       Required. This slot must be in the template or inherited
                       by the template. The slot’s value is typically a meeting
                       frame; see “Meeting Frames” (page 16-57). The
                       protoRepeatPicker uses the mtgStartDate slot of
                       the meeting, and the repeatType, mtgInfo, or
                       repeatTemplate slots if they are present.
originalMtgDate
                       Required. If the selectedMeeting value is a
                       repeating Meeting soup entry, this slot must contain the
                       date of an instance of that repeating meeting; otherwise,
                       the slot is ignored. The slot should be in the template or
                       inherited by the template.

[p. 16-28]
newMtgDate             Required. The value of this slot must be the value of the
                       mtgStartDate slot of the selectedMeeting slot.
                       The slot should be in the template or inherited by the
                       template.
viewBounds             The bounds of the system prototype.
The protoRepeatPicker provides its own ViewSetupFormScript and
LabelActionScript methods. If you override these methods, be sure to
call inherited:ViewSetupFormScript() and
inherited:LabelActionScript().
In addition, protoRepeatPicker provides default TextSetup and
PickerSetup methods.

protoRepeatView
This proto displays choices like those in the protoRepeatPicker, and a
calendar that makes these choices more intuitive. The protoRepeatView is
displayed when the user chooses Other from the protoRepeatPicker. A
view that contains a protoRepeatView child should also have a
protoRepeatPicker.
This is a protoFloatNGo system prototype that is displayed in its parent to
create a draggable view. Its default justification is centered horizontally and
flush with the top of the parent. The view is 204 pixels wide by 190 pixels
high, so the parent should be at least that wide and high.
The following graphic shows a protoRepeatView:

[p. 16-29]
The protoRepeatView has the following slots:

Slot descriptions
viewFlags              Defaults to vClickable+vFloating.
viewFormat             Defaults to vfFillWhite + vfFrameDragger +
                       vfPen(7) + vfInset(1) + vfRound(5).
viewJustify            Defaults to vjParentCenterH.
viewBounds             Defaults to RelBounds(0, 0, 204, 190)
This proto contains a single method of interest, GetRepeatSpec.

GetRepeatSpec
protoRepeatView:GetRepeatSpec()
Returns a repeatTemplate containing the repeat information. In
particular, the repeatTemplate returned has the slots: mtgStartDate,
repeatType, and mtgInfo.

[p. 16-30]
If the selectedMeeting slot of protoRepeatPicker is a repeating
meeting and if the repeat settings (in the protoRepeatPicker and
protoRepeatView) have not changed, GetRepeatSpec returns the
repeatTemplate of selectedMeeting.
If selectedMeeting is a repeating meeting and the repeat settings have
been changed to “Don’t repeat,” GetRepeatSpec returns nil.

Dates Methods and Functions
This section includes a description of the methods supplied by the Dates
application, which is called calendar. To get a reference to the Dates
application, use the following code:

GetRoot().calendar
Note that future Newton devices may not include the Dates application. You
should therefore check for the existence of the Dates application before
trying to access it. Use the following code to test for this:

if GetRoot().calendar then ...

AddAppointment
calendar:AddAppointment(mtgText, mtgStartDate, mtgDuration,
repeatPeriod, repeatInfo)
Creates a meeting and adds it to the appropriate Dates soup. It also updates
the Dates display, if necessary.
mtgText                A string or rich string that is the meeting text.
mtgStartDate           An integer specifying the start date and time of the
                       meeting, in the number of minutes passed since
                       midnight, January 1, 1904. If the meeting repeats, this is
                       the start date and time of its first occurrence.
mtgDuration            A positive integer specifying the duration of the
                       meeting in minutes.

[p. 16-31]
repeatPeriod           Used to indicate a repeating meeting. Specify one of the
                       following symbols, or nil:
                       nil       Meeting is not repeating.
                       'daily    Meeting repeats daily.
                       'weekly   Meeting repeats weekly on the same day.
                       'biweekly Meeting repeats biweekly on the same day.
                       'monthly Meeting repeats monthly on the same day.
                       'monthlyByWeek
                                 Meeting repeats monthly by the week in
                                 the month.
                       'yearly   Meeting repeats yearly on the same day.
                       'yearlyByWeek
                                 Meeting repeats yearly by the week in the
                                 month.
repeatInfo             Used only if repeatPeriod is 'weekly,
                       'monthlyByWeek, or 'yearlyByWeek, to specify
                       when the meeting repeats. If not used, this parameter
                       must be set to nil.
                       If repeatPeriod is 'weekly, this parameter must be an
                       array of one or more numbers between 0 and 6 (where
                       0 = Sunday, 1 = Monday, etc.) These numbers specify on
                       which days of each week the meeting repeats. You can
                       also specify nil, which means the meeting repeats on
                       the same day in which it was originally scheduled.
                       If repeatPeriod is 'monthlyByWeek, this parameter
                       must be an array of one or more numbers between 1
                       and 5 (1 is the first week of each month, 2 is the second
                       week of each month, and so on, up to 5, which is the last
                       week of each month). These numbers specify in which
                       weeks each month the meeting repeats. You can also
                       specify nil, which means the meeting repeats on the
                       same week in which it was originally scheduled.

[p. 16-32]
If repeatPeriod is 'yearlyByWeek, you can usually
                       specify nil, since the week in the month is
                       predetermined by the date you pick for the first instance
                       of the meeting. However, if the day falls during the
                       fourth or fifth week of a month, it is not always possible
                       to determine in exactly which week subsequent
                       instances of the meeting will occur. In this case, you
                       should specify an array containing the single number 4
                       or 5, to indicate the week. For example, November 1994
                       had only four Thursdays, so Thursday, November 24th,
                       1994 could be interpreted as the fourth Thursday or as
                       the last Thursday.
This method returns the soup entry added for the new meeting.

AddEvent
calendar:AddEvent(mtgText, mtgStartDate, repeatPeriod, repeatInfo)
Creates an event and adds it to the appropriate Dates soup. It also updates
the Dates display, if necessary.
mtgText                A string or rich string that is the event text.
mtgStartDate           An integer specifying the start date of the event, in the
                       number of minutes passed since midnight, January 1,
                       1904. If the event repeats, this is the start date of its first
                       occurrence. Note that events don’t have a specific time
                       during the day, so by convention, they must always be
                       created at midnight. The Dates application expects this,
                       so don’t create events at other times.
                       AddEvent automatically sets mtgStartDate to midnight
                       at the beginning of the day.

[p. 16-33]
repeatPeriod           Used to indicate a repeating event. Specify one of the
                       following symbols, or nil:
                       nil       Event is not repeating.
                       'daily    Event repeats daily.
                       'weekly   Event repeats weekly on the same day.
                       'biweekly Event repeats biweekly on the same day.
                       'monthly Event repeats monthly on the same day.
                       'monthlyByWeek
                                 Event repeats monthly by the week in the
                                 month.
                       'yearly   Event repeats yearly on the same day.
                       'yearlyByWeek
                                 Event repeats yearly by the week in the
                                 month.
repeatInfo             Used only if repeatPeriod is 'weekly,
                       'monthlyByWeek, or 'yearlyByWeek, to specify
                       when the event repeats. If not used, this parameter must
                       be set to nil.
                       If repeatPeriod is 'weekly, this parameter must be an
                       array of one or more numbers between 0 and 6 (where
                       0 = Sunday, 1 = Monday, etc.) These numbers specify on
                       which days each week the event repeats. You can also
                       specify nil, which means the event repeats on the same
                       day on which it was originally scheduled.
                       If repeatPeriod is 'monthlyByWeek, this parameter
                       must be an array of one or more numbers between 1
                       and 5 (1 is the first week of each month, 2 is the second
                       week of each month, and so on, up to 5, which is the last
                       week of each month). These numbers specify in which
                       weeks each month or year the event repeats. You can
                       also specify nil, which means the event repeats in the
                       same week in which it was originally scheduled.

[p. 16-34]
If repeatPeriod is 'yearlyByWeek, you can usually
                       specify nil, since the week in the month is
                       predetermined by the date you pick for the first instance
                       of the event. However, if the day falls during the fourth
                       or fifth week of a month, it is not always possible to
                       determine in exactly which week subsequent instances
                       of the event will occur. In this case, you should specify
                       an array containing the single number 4 or 5 to indicate
                       the week.
This method returns the soup entry added for the new event.
Here is an example:

GetRoot().calendar:AddEvent("Mother's Day",
StringToDate("5/14/95 12:00am"), 'yearlyByWeek, nil)

DeleteAppointment
calendar:DeleteAppointment(mtgTextOrFrame, mtgStartDate,
deleteOneOnly)
Finds the meeting(s) at the given date and time, with the given meeting text,
and deletes them all. If an instance of a repeating meeting is found, only that
single instance is deleted. If a meeting frame is passed as a parameter, the
method ignores the other parameters and deletes that meeting frame.
This method updates the Dates display, if necessary.
mtgTextOrFrame         Either a string or rich string that is the meeting text of
                       the meeting you want to delete, or a meeting frame. A
                       meeting frame can be either a soup entry that contains a
                       meeting frame; see “Dates Soup Formats” (page 16-56),
                       or the frame returned by the FindAppointment or
                       FindExactlyOneAppointment method.
mtgStartDate           An integer specifying the start date and time of the
                       meeting, in the number of minutes passed since
                       midnight, January 1, 1904. If mtgTextOrFrame is a
                       meeting frame, the value of mtgStartDate is ignored.

[p. 16-35]
deleteOneOnly          A Boolean value that specifies whether to delete just one
                       or multiple meetings (if multiple meetings are found). If
                       you specify nil and more than one meeting is found,
                       all found meetings are deleted. If you specify true and
                       more than one meeting is found, this method throws an
                       exception.
This method’s return value is unspecified.

DeleteRepeatingEntry
calendar:DeleteRepeatingEntry(mtgTextOrFrame, mtgStartDate,
deleteOneOnly)
Finds the repeating meeting(s) or event(s) at the given date and time, with
the given meeting text, and deletes them all. All instances of the repeating
meeting/event are deleted, not just the instance at the given time and date. If
a meeting frame is passed as a parameter, the method ignores the other
parameters and deletes that meeting frame. This method also updates the
Dates display, if necessary.
mtgTextOrFrame         Either a string or rich string that is the meeting text of
                       the repeating meeting or event you want to delete, or a
                       meeting frame. A meeting frame can be either a soup
                       entry that contains a meeting frame; see “Dates Soup
                       Formats” (page 16-56), or the frame returned by the
                       FindAppointment or
                       FindExactlyOneAppointment method.
mtgStartDate           An integer specifying the start date and time of the
                       meeting or event, in the number of minutes passed since
                       midnight, January 1, 1904. Note that events don’t have a
                       specific time during the day, so this method finds all
                       events scheduled during the day of mtgStartDate.
deleteOneOnly          A Boolean value that specifies whether to delete just one
                       or multiple meetings/events (if multiple meetings or
                       events are found). If you specify nil and more than one
                       meeting or event is found, all found meetings/events

[p. 16-36]
are deleted. If you specify true and more than one
                       meeting or event is found, this method throws an
                       exception.
This method’s return value is unspecified.

DeleteEvent
calendar:DeleteEvent(mtgTextOrFrame, mtgStartDate, deleteOneOnly)
Finds the event(s) on the given date and time, with the given text, and
deletes them all. If an instance of a repeating event is found, only that single
instance is deleted. If a meeting frame is passed as a parameter, the method
ignores the other parameters and deletes that meeting frame. This method
updates the Dates display, if necessary.
mtgTextOrFrame         Either a string or rich string that is the meeting text of
                       the event you want to delete, or a meeting frame. A
                       meeting frame can be either a soup entry that contains a
                       meeting frame; see “Dates Soup Formats” (page 16-56),
                       or the frame returned by the FindAppointment or
                       FindExactlyOneAppointment method.
mtgStartDate           An integer specifying the start date and time of the
                       event, in the number of minutes passed since midnight,
                       January 1, 1904. Note that events don’t have a specific
                       time during the day, so this method finds all events
                       scheduled during the day of mtgStartDate.
deleteOneOnly          A Boolean value that specifies whether to delete just one
                       or multiple events (if multiple events are found). If you
                       specify nil and more than one event is found, all found
                       events are deleted. If you specify true and more than
                       one event is found, this method throws an exception.
This method’s return value is unspecified.

[p. 16-37]
DisplayDate
calendar:DisplayDate(date, format)
Displays the Dates meetings, To Do List items, or the agenda for the specified
date. Executing this method is equivalent to the user tapping that date in the
month view. Note that this method is meant to be called only when the
calendar is open.
date                   An integer specifying a date, in the number of minutes
                       passed since midnight, January 1, 1904.
format                 A symbol specifying what is to be displayed, as follows:
                       'Day           The day view.
                       'ToDoList      The To Do List.
                       'Agenda        The day’s agenda.
                       nil            The calendar continues showing the
                                      current view, after closing any overviews.
                       These views are equivalent to the similarly named
                       views listed on the Show button picker in the Dates
                       application.
This method’s return value is unspecified.

FindAppointment
calendar:FindAppointment(mtgText, findWords, dateRange, type,
maxNumberToFind)
Finds one or more meetings and/or events using the appointment title,
specific words, and/or a date range as search criteria. Note that if multiple
instances of a repeating meeting or event match the search criteria, all those
instances are returned.
mtgText                A string or rich string that is the meeting text or event
                       text of the item(s) you want to find. Specify nil to
                       match all entries satisfying the other search criteria
                       (findWords, dateRange, and type).

[p. 16-38]
findWords              An array of words or word beginnings (specified as
                       strings) used as search criteria to find meetings or
                       events. If the text of the meeting or event, or of the
                       notes, contains all the words in this array, it satisfies this
                       criterion. The words in the array can be split between
                       the meeting text and the meeting notes. The word
                       search is not case sensitive, and it searches only word
                       beginnings; it will not find a string that occurs inside a
                       word. Specify nil if you do not want to use this search
                       criterion.
dateRange              A single time, an array of two times, or nil. A time is
                       specified as the number of minutes passed since
                       midnight, January 1, 1904.
                       If you specify a single time, all meetings scheduled at
                       that time satisfy the search criteria. In the case of events,
                       all events on the day containing that time satisfy the
                       search criteria.
                       If you specify an array of two times, all meetings and
                       events between the two times satisfy the search criteria.
                       Specify nil if you do want not use this search criterion.
type                   Used to limit the found items to meetings, repeating
                       meetings, events, or repeating events. Specify one of the
                       following symbols, an array of these symbols (to
                       include multiple types), or nil:
                       nil       This search criterion is not used.
                       'Meeting Search for nonrepeating meetings.
                       'Event    Search for nonrepeating events.
                       'RepeatingMeeting
                                 Search for repeating meetings.
                       'RepeatingEvent
                                 Search for repeating events.

[p. 16-39]
maxNumberToFind
                       An integer that specifies the maximum number of items
                       to find. After this number of items is found, this method
                       stops searching and returns the results. Specify nil to
                       use the default value of 50.
This method returns an array of the resulting meeting frames for the
meetings and events. The meeting frames are soup entries in the case of
nonrepeating meetings and events, as described in “Meeting Frames”
(page 16-57). In the case of repeating meetings or events, the meeting frame
returned has the following slots:

Slot description
viewStationery The symbol 'RepeatingMeeting for a repeating
               meeting, or 'CribNote for a repeating event.
class          The symbol 'meeting.
mtgStartDate   The date and time of this instance of the repeating
               meeting in the number of minutes passed since
               midnight, January 1, 1904.
repeatTemplate The soup entry for the defining instance of the repeating
               meeting or event.
Note that even though the two senses of “meeting frame” are different for
repeating and nonrepeating meetings or events, methods that expect a
meeting frame accept either type.

FindExactlyOneAppointment
calendar:FindExactlyOneAppointment(mtgText, findWords,
dateRange, type)
Finds and returns exactly one meeting or event using specific words and/or
a date range as search criteria.
mtgText                A string or rich string that is the meeting text or event
                       text of the item you want to find. Specify nil to match
                       an entry satisfying the other search criteria (findWords,
                       dateRange, and type).

[p. 16-40]
findWords              An array of words or word beginnings (specified as
                       strings) used as search criteria to find meetings or
                       events. If the text of the meeting or event, or of the
                       notes, contains all the words in this array, it satisfies
                       these criteria. The words in the array can be split
                       between the meeting text and the meeting notes. The
                       word search is not case sensitive, and it searches only
                       word beginnings; it will not find a string that occurs
                       inside a word. Specify nil if you do want not use this
                       search criterion.
dateRange              A single time, an array of two times, or nil. A time is
                       specified as the number of minutes passed since
                       midnight, January 1, 1904.
                       If you specify a single time, all meetings scheduled at
                       that time will satisfy the search criteria. In the case of
                       events, all events on the day containing that time satisfy
                       the search criteria.
                       If you specify an array of two times, all meetings and
                       events between the two times satisfy the search criteria.
                       Specify nil if you do want not use this search criterion.
type                   Limits the found item to a meeting, repeating meeting,
                       event, or repeating event. Specify one of the following
                       symbols, an array of these symbols (to include multiple
                       types), or nil:
                       nil       This search criterion is not used.
                       'Meeting Search for a nonrepeating meeting.
                       'Event    Search for a nonrepeating event.
                       'RepeatingMeeting
                                 Search for a repeating meeting.
                       'RepeatingEvent
                                 Search for a repeating event.
This method returns the meeting frame for the meeting or event. The
meeting frame is a soup entry in the case of a nonrepeating meeting or event.

[p. 16-41]
In the case of an instance of a repeating meeting or event the meeting frame
returned is as described in FindAppointment (page 16-37).
If no entry is found, or more than one is found, this method throws an
exception (error -48418).

FindNextMeeting
calendar:FindNextMeeting(date)
Finds the first meeting after the specified date and time. This method might
be useful for an application that wants to find open time in the calendar for
scheduling a meeting.
date                   An integer specifying a date and time, in the number of
                       minutes passed since midnight, January 1, 1904.
This method returns an array containing the meeting start date as the first
element and its duration as the second element. If there is more than one
meeting scheduled at that time, the duration of the longest one is returned. If
there are no meetings scheduled after the specified date, nil is returned.

GetMeetingIconType
calendar:GetMeetingIconType(mtgTextOFrame, mtgStartDate)
Returns the type of icon used for a particular meeting or event. The
following symbols can be returned: 'Event, 'Meeting, 'WeeklyMeeting,
'MultiDayEvent, or 'AnnualEvent.
mtgTextOrFrame         Either a string or rich string that is the meeting text of
                       the meeting whose icon you want, or a meeting frame.
                       A meeting frame can be either a soup entry that
                       contains a meeting frame; see “Dates Soup Formats”
                       (page 16-56), or the frame returned by the
                       FindAppointment or
                       FindExactlyOneAppointment method.
mtgStartDate           An integer specifying the start date and time of the
                       meeting or event, in the number of minutes passed since
                       midnight, January 1, 1904. Note that events don’t have a

[p. 16-42]
specific time during the day, so this method finds an
                       event scheduled any time during the day of
                       mtgStartDate.
If the meeting or event uses a custom meeting type defined by
RegMeetingType (page 16-48), that type is not returned by
GetMeetingIconType. GetMeetingIconType returns either 'Meeting
or 'Event, depending on whether the custom meeting type is created using
AddAppointment (page 16-30) or AddEvent (page 16-32). You must look at
the meetingType slot of the custom meeting or event to determine the
unique custom meeting type defined by RegMeetingType (page 16-48).

GetCalendarMeetingType
GetCalendarMeetingType() //platform file function
Returns an array of all meeting types registered with the Dates application.
This array includes all the built-in meeting types listed in Table 16-7 as well
as any custom meeting types created by a call to RegMeetingType
(page 16-48).

IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:

call kGetCalendarMeetingTypeFunc with ();
 ▲

GetCalendarMeetingTypeInfo
GetCalendarMeetingTypeInfo(typeSymbol ) //platform file
function
Returns a frame containing information about the meeting type represented
by typeSymbol, or nil if typeSymbol has no associated meeting type.

[p. 16-43]
IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:

call kGetCalendarMeetingTypeInfoFunc with (typeSymbol);
 ▲

typeSymbol             A symbol associated with a meeting type, as returned
                       by GetCalendarMeetingType (page 16-42).
This function returns a frame with the following slots:

Slot description
label                  A string that is the text displayed in the New menu for
                       this meeting type.
icon                   A bitmap frame (of the kind returned by
                       GetPictAsBits) containing the bitmap displayed in
                       the New menu for this meeting type.
smallIcon              A bitmap frame containing the bitmap displayed in the
                       meeting slip for this meeting type.
shape                  A shape object containing the icon bitmap.
memory                 A symbol under which the most recently used meeting
                       title strings are stored. (These are stored and accessed
                       using the functions AddMemoryItem and
                       GetMemoryItems.)

GetMeetingInvitees
calendar:GetMeetingInvitees(mtgText, mtgStartDate)
Returns the list of invitees for a meeting, or returns nil if there are none.
mtgText                A string or rich string that is the meeting text of the
                       meeting for which you want to get the list of invitees.
mtgStartDate           An integer specifying the start date and time of the
                       meeting, in the number of minutes passed since
                       midnight, January 1, 1904.

[p. 16-44]
The list returned is an array of name reference frames; these frames are
described in “Name References” (page 5-1) in Newton Programmer’s Reference.

GetMeetingLocation
calendar:GetMeetingLocation(mtgText, mtgStartDate)
Returns the location for a meeting, or returns nil if there is none.
mtgText                A string or rich string that is the meeting text of the
                       meeting for which you want to get the location.
mtgStartDate           An integer specifying the start date and time of the
                       meeting, in the number of minutes passed since
                       midnight, January 1, 1904.
The meeting location is returned as a name reference frame; these frames are
described in “Name References” (page 5-1) in Newton Programmer’s Reference.

GetMeetingNotes
calendar:GetMeetingNotes(mtgText, mtgStartDate)
Returns the notes for a meeting or event, or returns nil if there are none.
mtgText                A string or rich string that is the meeting text of the
                       meeting or event for which you want to get the notes.
mtgStartDate           An integer specifying the start date and time of the
                       meeting or event, in the number of minutes passed since
                       midnight, January 1, 1904.
The notes are returned as an array of frames with the same format as the
data slot of a Notes soup entry; see “Notes Soup Format” (page 16-82).

GetSelectedDates
calendar:GetSelectedDates()
Returns an array of the currently selected and displayed dates. This array
always has at least one element. If the Dates application is closed, the
method returns nil.

[p. 16-45]
These dates are integers specifying a date and time, in the number of
minutes passed since midnight, January 1, 1904. Note that the time for each
date in the array is set to midnight at the beginning of the day.

MoveAppointment
calendar:MoveAppointment(mtgText, mtgStartDate, newStartDate,
newDuration)
Finds the unique meeting or event with the given text at the given date and
time, and changes the start date and/or the meeting duration.
mtgText                A string or rich string that is the meeting text of the
                       meeting or event you want to move.
mtgStartDate           An integer specifying the start date and time of the
                       meeting or event, in the number of minutes passed since
                       midnight, January 1, 1904. Note that events don’t have a
                       specific time during the day, so this method finds an
                       event scheduled at any time during the day of
                       mtgStartDate.
newStartDate           An integer specifying the new start date and time of the
                       meeting or event, in the number of minutes passed since
                       midnight, January 1, 1904. If nil, the start date and
                       time remain unchanged.
newDuration            A positive integer specifying the new duration of the
                       meeting in minutes. If nil, the duration is unchanged.
                       If the entry is an event, specify nil.
This method’s return value is unspecified.
If you specify a repeating meeting or event that is not an exception case, this
method changes the start time and duration of all repeating instances of the
meeting or event that are not exceptions. However, if newStartDate is not a
day that matches the original repeating pattern, this method changes
newStartDate to the first day after the one specified that does match the
repeating pattern.

[p. 16-46]
For example, if the repeating meeting normally occurs on Tuesdays and
Thursdays and you specify a newStartDate that is on a Friday, this method
changes the newStartDate to the following Tuesday.
If no meeting or event is found, or more than one is found, this method
throws an exception.

MoveOnlyOneAppointment
calendar:MoveOnlyOneAppointment(mtgText, mtgStartDate,
newStartDate, newDuration)
Finds the unique meeting or event with the given text at the given date and
time, and changes the start date and/or the meeting duration.
mtgText                A string or rich string that is the meeting text of the
                       meeting or event you want to move.
mtgStartDate           An integer specifying the start date and time of the
                       meeting or event, in the number of minutes passed since
                       midnight, January 1, 1904. Note that events don’t have a
                       specific time during the day, so this method finds an
                       event scheduled at any time during the day of
                       mtgStartDate.
newStartDate           An integer specifying the new start date and time of the
                       meeting or event, in the number of minutes passed since
                       midnight, January 1, 1904. If nil, the start date and
                       time remain unchanged.
newDuration            A positive integer specifying the new duration of the
                       meeting in minutes. If nil, the duration is unchanged.
                       If the entry is an event, specify nil.
This method’s return value is unspecified.
If you specify a repeating meeting or event that is not an exception case, this
method changes it to an exception case and applies the new start time and
duration to the new exception.
If no meeting or event is found, or more than one is found, then this method
throws an exception.

[p. 16-47]
OpenMeetingSlip
calendar:OpenMeetingSlip(meetingFrame, date, openDefaultSlip)
Opens the meeting slip for the specified meeting or event.
meetingFrame           Either a soup entry that contains a meeting frame; see
                       “Dates Soup Formats” (page 16-56), or the frame
                       returned by the FindAppointment (page 16-37) or
                       FindExactlyOneAppointment (page 16-39) method.
                       If this parameter is a soup entry for a repeating meeting
                       or event, also specify the date parameter.
date                   Used only if meetingFrame is a repeating meeting or
                       event. This parameter must be the date and time of a
                       particular instance of the repeating meeting or event.
openDefaultSlip        A Boolean. Set to true to cause the Dates application to
                       open the default meeting slip for the meeting or event.
                       Set to nil to cause the Dates application to send the
                       OpenMeeting (page 16-50) message to the frame
                       registered for this meeting type, if there is one.
This method’s return value is unspecified.

RegInfoItem
calendar:RegInfoItem(symbol, frame)
Adds an item to the end of the Info button picker in the base view of the
Dates application.
symbol                 A unique symbol identifying the item. Use your
                       developer signature in this symbol.
frame                  A frame containing two slots:
                       item           A string or a bitmap frame. This is the
                                      item to display in the picker.
                       DoAction       This method is called if the user picks this
                                      item. It is passed no parameters.
Items added by this method are not persistent across a system restart.

[p. 16-48]
This method’s return value is unspecified.
To remove the item added by this method, call UnRegInfoItem
(page 16-56).

RegMeetingType
calendar:RegMeetingType(symbol, frame)
Registers a new meeting type for the Dates application. The meeting type
appears in the New picker of the Dates application.
symbol                 A unique symbol identifying the meeting type. Use
                       your developer signature in this symbol.
frame                  A frame describing the new meeting type. The frame
                       slots are described below.
The slots in frame are as follows:

Slot description
item                   Required. A string that is the meeting-type name to
                       appear in the picker.
icon                   Required. A bitmap frame containing a bitmap to
                       appear next to the name in the picker. This bitmap is
                       also displayed in the New pickers, the day view, agenda
                       view, and overview. The bitmap must be no larger than
                       24 pixels wide by 15 pixels high.
NewMeeting             Required. A function called if the user chooses this
                       meeting type in the New picker. See the description of
                       the NewMeeting method (page 16-49).
smallicon              Optional. A bitmap frame containing a bitmap to be
                       displayed in the meeting slip. The bitmap must be no
                       more than 12 pixels high. If this slot is not included, the
                       icon in icon is used, which looks unattractive.
memory                 Optional. A symbol identifying the system storage
                       location for previous meeting titles of this new meeting
                       type. When the user makes a new meeting of this type,
                       the Title picker in the meeting slip lists previous
                       meeting titles of this meeting type as a convenience. If

[p. 16-49]
you don’t provide this slot, the Dates application uses
                       the storage location allocated for the underlying
                       meeting type (that is, as a meeting).
OpenMeeting            Optional. A function called if the user taps the icon of a
                       meeting or event whose meetingType slot matches the
                       symbol under which this meeting type was registered;
                       see OpenMeeting (page 16-50).
Meeting types added by RegMeetingType are not persistent across a
system restart.
To remove the meeting type added by RegMeetingType, call
UnRegMeetingType (page 16-56).
This method’s return value is unspecified.

NewMeeting
myMeetingType:NewMeeting(date, parentBox)
Called if the user chooses this meeting type in the New picker. It is a method
of the frame registered with RegMeetingType (page 16-48).
This method must create a meeting (or event) using AddAppointment (or
AddEvent), and must add a slot called meetingType to the appointment
created. This slot must be set to the symbol that identified the meeting type
in the call to RegMeetingType (page 16-48). Remember to call
EntryChange to save this new slot.
date                   This parameter is the current date displayed by the
                       Dates application.
parentBox              This parameter is the global viewBounds of the
                       calendar base view.
If NewMeeting returns the new meeting frame, the Dates application
performs the default action, which is to open the default meeting slip. If this
method returns nil, the Dates application does nothing and this method
should perform any necessary actions.
If this method opens its own meeting slip or other view, it should do so by
using the Dates method RememberedOpen (page 16-51). That method opens

[p. 16-50]
the view and records it so that the Dates application can close the view if the
Dates application is closed.
If you are creating a custom meeting slip, you may want to use the
protoRepeatPicker and protoRepeatView protos.

OpenMeeting
myMeetingType:OpenMeeting(meeting, date, parentBox)
Called if the user taps the icon of a meeting or event that has a
meetingType slot that matches the symbol under which this meeting type
was registered. It is a method of the frame registered with RegMeetingType.
meeting                The soup entry for the tapped item.
date                   The date and time of the meeting in number of minutes
                       since midnight, January 1, 1904.
parentBox              The global viewBounds of the calendar base view.
If OpenMeeting returns a non-nil value, the Dates application performs
the default action, which is to open the default meeting slip. If this method
returns nil, the Dates application does nothing and this method should
perform any actions necessary.
If this method opens its own meeting slip or other view, it should do so by
using the Dates method RememberedOpen (page 16-51). That method opens
the view and records it so that the Dates application can close the view if the
calendar is closed.

RememberedClose
calendar:RememberedClose(view)
Closes a view in the calendar that was opened with RememberedOpen. If the
view is closed without calling this method, the Dates application keeps a
reference to the view until the calendar is closed, which wastes memory.
view                   The view to close.
This method’s return value is unspecified.

[p. 16-51]
This method should be used to close views opened by RememberedOpen
from within the OpenMeeting (page 16-50) method of RegMeetingType
(page 16-48) and from within the DoAction method of RegInfoItem
(page 16-47).

RememberedOpen
calendar:RememberedOpen(view)
Opens a view in the Dates application and records it so that if the Dates
application is closed, that view is also closed.
view                   The view to open.
This method’s return value is unspecified.
This method should be used to open views from within the OpenMeeting
(page 16-50) method of RegMeetingType (page 16-48) and from within the
DoAction method of RegInfoItem (page 16-47).
Views opened by RememberedOpen should be closed by RememberedClose.

SetEntryAlarm
calendar:SetEntryAlarm(mtgText,mtgStartDate,minutesBefore)
Sets an alarm on the meeting with the given text at the given date and time.
If the meeting is an instance of a repeating meeting, the alarm is set for all
instances of the repeating meeting.
mtgText                A string or rich string that is the meeting text of the
                       meeting for which you want to set the alarm time.
mtgStartDate           An integer specifying the start date and time of the
                       meeting, in the number of minutes passed since
                       midnight, January 1, 1904.
minutesBefore          A non-negative integer, which specifies how far in
                       advance of the meeting or event the alarm should go
                       off. A value of 0 means the alarm goes off at the time of
                       the meeting. This integer should specify the number of
                       minutes before mtgStartDate that you want the alarm to
                       go off.

[p. 16-52]
You can specify nil to clear an alarm that is currently
                       set.
This method’s return value is unspecified.

SetMeetingIconType
calendar:SetMeetingIconType(mtgText, mtgStartDate, newIconType)
Finds a particular meeting or event and sets its icon type. If the item found is
an instance of a repeating meeting or event, the icon type is changed for all
instances in that repeating series.
mtgText                A string or rich string that is the meeting text of the
                       meeting or event for which you want to set the icon
                       type.
mtgStartDate           An integer specifying the start date and time of the
                       meeting or event, in the number of minutes passed since
                       midnight, January 1, 1904. Note that events don’t have a
                       specific time during the day, so this method finds an
                       event scheduled at any time during the day of
                       mtgStartDate.
newIconType            A symbol specifying the new icon type to set for the
                       meeting or event. You can specify the following icon
                       types: 'Event, 'Meeting, 'WeeklyMeeting,
                       'MultiDayEvent, or 'AnnualEvent.
This method’s return value is unspecified.
If the new icon type is incompatible with the type of the meeting or event,
then this method throws an exception. Table 16-7 shows the icon types and
the meeting and event types with which they are compatible.

SetMeetingInvitees
calendar:SetMeetingInvitees(mtgText, mtgStartDate, invitees)
Sets list of invitees for the meeting specified by mtgText and mtgStartDate.

[p. 16-53]
mtgText                A string or rich string that is the meeting text of the
                       meeting for which you want to set the list of invitees.
mtgStartDate           An integer specifying the start date and time of the
                       meeting, in the number of minutes passed since
                       midnight, January 1, 1904.
invitees               An array specifying the invitees to set, or nil to clear
                       the location for the meeting. The array can contain any
                       combination of the following four objects:
                       ■   a name reference; see “Name References” (page 5-1)
                           in Newton Programmer’s Reference.
                       ■   a Names soup entry
                       ■   an alias to a Names soup entry
                       ■   a frame containing first and last name strings, with
                           this format:
                       {name: {first: string,
                              last: string}}
                       In this frame, you can specify the empty string, or nil,
                       or leave the slot out if the first or last name is missing.
This method’s return value is unspecified.
If the specified meeting is a repeating meeting and not an exception meeting,
this method sets the list of invitees for all meetings in the repeating series. If
the specified meeting is a repeating meeting exception, the list of invitees
applies to that exception meeting only.

SetMeetingLocation
calendar:SetMeetingLocation(mtgText, mtgStartDate, location)
Sets the location for the meeting specified by mtgText and mtgStartDate.
mtgText                A string or rich string that is the meeting text of the
                       meeting for which you want to set the location.

[p. 16-54]
mtgStartDate           An integer specifying the start date and time of the
                       meeting, in the number of minutes passed since
                       midnight, January 1, 1904.
location               Specifies the location to be set. This parameter must be
                       one of the following objects:
                       ■   a name reference; see “Name References” (page 5-1)
                           in Newton Programmer’s Reference.
                       ■   a Names soup entry
                       ■   an alias to a Names soup entry
                       ■   a string (write-in location)
                       ■   nil, to clear the location for the meeting
This method’s return value is unspecified.
If the specified meeting is a repeating meeting and not an exception meeting,
this method sets the location for all meetings in the repeating series. If the
specified meeting is a repeating meeting exception, the location applies to
that exception meeting only.

SetMeetingNotes
calendar:SetMeetingNotes(mtgText, mtgStartDate, notes)
Sets the notes for a meeting or event specified by mtgText and mtgStartDate.
The new notes replace all existing notes.
mtgText                A string or rich string that is the meeting text of the
                       meeting or event for which you want to set the notes.
mtgStartDate           An integer specifying the start date and time of the
                       meeting or event, in the number of minutes passed since
                       midnight, January 1, 1904. Note that events don’t have a
                       specific time during the day, so this method finds an
                       event scheduled any time during the day specified by
                       mtgStartDate.

[p. 16-55]
notes                  Specifies the notes to set. This parameter must be one of
                       the following objects:
                       ■   a string
                       ■   an array of frames with the same format as the data
                           slot of a Notes soup entry; see “Notes Soup Format”
                           (page 16-82)
                       ■   nil, to clear the notes for the meeting
This method’s return value is unspecified.
If the specified meeting is a repeating meeting, this method sets the notes for
only the particular instance of the meeting identified by mtgStartDate.

SetRepeatingEntryStopDate
calendar:SetRepeatingEntryStopDate(mtgText, mtgStartDate,
mtgStopDate)
Sets the stop date for the repeating meeting or event with the given text at
the given date and time.
mtgText                A string or rich string that is the meeting text of the
                       repeating meeting or event for which you want to set
                       the stop time.
mtgStartDate           An integer specifying the start date and time of the
                       meeting or event, in the number of minutes passed since
                       midnight, January 1, 1904. Note that events don’t have a
                       specific time during the day, so this method finds an
                       event scheduled at any time during the day of
                       mtgStartDate.
mtgStopDate            An integer specifying the stop date and time of the
                       meeting or event, in the number of minutes passed since
                       midnight, January 1, 1904. The stop date is the date after
                       which the meeting or event will no longer repeat. If you
                       specify nil, the meeting or event repeats forever.
This method’s return value is unspecified.

[p. 16-56]
UnRegInfoItem
calendar:UnRegInfoItem(symbol)
Removes an item previously added by RegInfoItem (page 16-47) to the
Info picker in the base view of the Dates application.
symbol                 The symbol used to identify the item in the
                       RegInfoItem method that added the item.
This method’s return value is unspecified.

UnRegMeetingType
calendar:UnRegMeetingType(symbol)
Removes a meeting type previously added by RegMeetingType
(page 16-48) to the New picker in the base view of the Dates application.
symbol                 The symbol used to identify the item in the
                       RegMeetingType method that registered the item.
This method’s return value is unspecified.

Dates Soup Formats
This section describes the format of entries in the Dates soups, which consist
of either meeting frames or notes frames. The slots contained in these entry
frames are described in “Meeting Frames” (page 16-57) and “Notes Frames”
(page 16-62). There are four soups managed by the Dates application:

Soup (name string) description
ROM_CalendarSoupName (“Calendar”)
               Entries are meeting frames (page 16-57) for
               nonrepeating meetings.
ROM_RepeatMeetingName (“Repeat Meetings”)
               Entries are meeting frames (page 16-57) for repeating
               meetings and notes frames (page 16-62) for notes
               associated with specific instances of a repeating
               meeting. A single meeting frame entry describes all
               instances of a repeating meeting.

[p. 16-57]
ROM_CalendarNotesName (“Calendar Notes”)
               Entries are meeting frames (page 16-57) for
               nonrepeating events.
ROM_RepeatNotesName (“Repeat Notes”)
               Entries are meeting frames (page 16-57) for repeating
               events and notes frames (page 16-62) for notes
               associated with specific instances of a repeating event.

Meeting Frames
Each meeting frame contains the following required slots:

Slot descriptions
viewStationery In the Calendar soup this slot always contains the value
               'Meeting for a meeting. In the Repeat Meetings soup it
               always contains the value 'repeatingMeeting. In the
               Calendar Notes and Repeat Notes soups it always
               contains the value 'CribNote.
mtgStartDate   Contains an immediate value: the start date of the
               meeting (or date the event was entered) in the number
               of minutes passed since midnight, January 1, 1904. For
               events the time is midnight at the beginning of the day.
mtgDuration    Contains an integer; the duration of the meeting in
               minutes. For events this value is meaningless and
               should be set to zero.
mtgText        A rich string containing the meeting or event text. A
               rich string is used because the user can enter ink for the
               text of the meeting or event.
A meeting frame may also contain the following optional slots:

Slot descriptions
mtgStopDate            Used for repeating meetings and events. An immediate
                       value: the date that the meeting should stop repeating,
                       in the number of minutes passed since midnight,
                       January 1, 1904.

[p. 16-58]
repeatType             Used for repeating meetings and events. Contains one
                       of the following constants that describes how often the
                       meeting repeats: kDayofWeek (0), kWeekInMonth (1),
                       kDateInMonth (2), kDateInYear (3), kPeriod (4),
                       kNever (5), kWeekInYear (7).
mtgInfo                Used for repeating meetings and events. An immediate
                       value containing packed repeating meeting information.
                       This slot is interpreted differently, depending on the
                       value of the repeatType slot, as follows:
                       repeatType = kDayOfWeek
                                          mtgInfo is set to any combination of
                                          constants from the following two
                                          groups added together:

                                         Constants for day of week
                                         kSunday             0x00000800
                                         kMonday             0x00000400
                                         kTuesday            0x00000200
                                         kWednesday          0x00000100
                                         kThursday           0x00000080
                                         kFriday             0x00000040
                                         kSaturday           0x00000020
                                         kEveryday           0x00000FE0

                                          Constants for week in month
                                          kFirstWeek         0x00000010
                                          kSecondWeek        0x00000008
                                          kThirdWeek         0x00000004
                                          kFourthWeek        0x00000002
                                          kLastWeek          0x00000001
                                          kEveryWeek         0x0000001F

[p. 16-59]
repeatType = kWeekInMonth
           mtgInfo is set to a single constant from
           the first group above, added to any
           combination from the second group.
repeatType = kDateInMonth
           mtgInfo is set to the date in the month
           on which the meeting or event is to repeat.
repeatType = kDateInYear
           mtgInfo is set to (month<<8) + date,
           where month is the number of the month
           in the year (January = 1) and date is the
           date in the month on which the meeting is
           to repeat.
repeatType = kPeriod
           mtgInfo is set to (mtgDay<<8) + period,
           where mtgDay is the date, measured in
           days, of the meeting. This is the same as
           mtgStartDate, but in days, instead of
           minutes—that is, more simply,
           mtgStartDate DIV 1440. period is the
           number of days between meetings.
           Technically, period can range between 1
           and 255; however, the current Newton
           user interface allows the user to choose
           only every other week (14 days) for this
           kind of meeting. Opening a kPeriod
           meeting always displays it as an “Every
           other week” meeting type and resets its
           period to 14.
repeatType = kWeekInYear
           mtgInfo is set to (month<<12) plus a
           single constant from the day-of-week
           constants (for example, kThursday) plus
           a single constant from the week-in-month
           constants (for example, kThirdWeek).

[p. 16-60]
IMPORTANT
                       mtgInfo uses only the least-significant 24 bits of the
                       integer. The remaining bits are reserved for future
                       expansion. Always be sure to mask out the upper bits so
                       a future change in format will not overflow your
                       values. ▲
mtgAlarm               Contains an immediate value. For single (nonrepeating)
                       meetings or events, this value is the time when the
                       alarm should occur. This value is represented as the
                       number of minutes passed since midnight, January 1,
                       1904. For repeating meetings or events, this slot contains
                       the number of minutes before the meeting or event at
                       which the alarm should go off.
mtgIconType            This slot determines what kind of icon to display for
                       this meeting or event and what kind of slip to display
                       when the user taps the meeting marker. The valid
                       values are 'Meeting, 'WeeklyMeeting, 'Event,
                       'MultiDayEvent, and 'AnnualEvent. If the slot
                       doesn’t exist, or is nil, the icon defaults to the Meeting
                       icon or the Event icon.
mtgInvitees            If the meeting frame is for a meeting, not for an event,
                       this slot contains an array listing the invitees to the
                       meeting. The elements in the array are name references;
                       see “Name References” (page 5-1) in Newton
                       Programmer’s Reference. If the meeting has no invitees
                       specified, nil is stored in the slot. Use the methods
                       GetMeetingInvitees (page 16-43) and
                       SetMeetingInvitees (page 16-52) to read or write
                       this slot.
mtgLocation            If the meeting frame is for a meeting, not for an event,
                       this slot stores the meeting location as a name reference;
                       see “Name References” (page 5-1) in Newton
                       Programmer’s Reference. If the meeting has no location
                       specified, nil is stored in the slot. Use the methods
                       GetMeetingLocation (page 16-44) and
                       SetMeetingLocation (page 16-53) to read or write
                       this slot.

[p. 16-61]
notesData      Contains an array of meeting (or event) note objects for
               nonrepeating meetings and events. Meeting notes are
               the notes visible when the user taps the Add notes or
               Edit notes button in a meeting slip to open its notes
               view. Meeting notes can consist of text objects, polygons,
               or ink objects. These objects have the same format as
               data objects in the Notes soup. For information on the
               format of these objects, see the description of the data
               slot in “Notes Soup Format” (page 16-82). Text objects
               have, in addition, a viewFont slot specifying the font
               of the text.
               Notes for repeating meetings and events are stored in
               the instanceNotesData slot.
instanceNotesData
               Contains an array of aliases to notes for instances of
               repeating meetings and events that have notes. Each
               instance’s notes are stored as a separate soup entry in
               the Repeat Meetings soup containing the repeating
               meeting, or in the Repeat Notes soup containing the
               repeating event.
               The instanceNotesData slot is an array of pairs.
               Each pair is an array of two elements: [time, notesAlias].
               The first element, time, is the date and time of the
               meeting or event instance. The second element,
               notesAlias, is an alias to another entry in the same soup,
               that entry contains the actual notes for that instance. For
               a description of the format of a note entry see “Notes
               Frames” (page 16-62). For information on entry aliases,
               see Chapter 11, “Data Storage and Retrieval,” in Newton
               Programmer’s Guide.
               Use the methods GetMeetingNotes (page 16-44) and
               SetMeetingNotes (page 16-54) to access this slot.
               Notes for nonrepeating meetings and events are stored
               in the notesData slot.
version        Contains the integer 2 if the meeting or event was
               created by version 2.0 of the Dates application. If this
               slot is missing or its value is nil, the Dates application

[p. 16-62]
assumes the meeting or event was created by the 1.x
                       version of the application. When the Dates application
                       converts a 1.x meeting or event to 2.0 format, it sets this
                       slot to the value 2.
viewBounds             A bounds frame used only for meetings that are not at
                       the left edge of the Day view, such as double-booked
                       meetings.
exceptions             Used for repeating meetings or events. This is an array
                       of arrays representing meetings and events that are
                       exceptions to the normal repeating time; for example,
                       when a user has erased one of the instances of a meeting
                       or event or has changed the starting time or duration. It
                       would then be listed in this array as an exception.

                       ▲ WA R N I N G
                       The internal format of exception meetings is subject to
                       change, so you should treat this array as read-only, and
                       not attempt to add to it. ▲
                       Each subarray represents one exception. There are two
                       elements in each array. The first is an integer specifying
                       the normal time of the meeting or event, in the number
                       of minutes since midnight, January 1, 1904. The second
                       element is either nil, meaning the meeting or event has
                       been erased, or is an exception meeting frame that
                       contains the changed information, such as a different
                       mtgStartDate or mtgDuration.
                       Note that the viewStationery slot of an exception
                       meeting frame contains the symbol
                       'exceptionMeeting. The viewStationery slot of
                       an exception event frame contains the symbol
                       'CribNote.

Notes Frames
Notes frames occur in the Repeat Meetings and Repeat Notes soups. Notes
frames contain the notes for a specific instance of a repeating meeting or
event.

[p. 16-63]
Each notes frame contains the following required slots:

Slot descriptions
notes          An array of note objects. Notes can consist of text
               objects, polygons, or ink objects. These objects have the
               same format as data objects in the Notes soup. For
               information on the format of these objects, see the
               description of the data slot in the section “Notes Soup
               Format” (page 16-82). Text objects have, in addition, a
               viewFont slot specifying the font of the text.
repeatingMeetingAlias
               An alias to the repeating meeting or event soup entry
               with which these notes are associated. For information
               on entry aliases see Chapter 11, “Data Storage and
               Retrieval,” in Newton Programmer’s Guide.

Dates Error Codes
A list of the error codes in the Dates API follows, shown alphabetically by
the function or set of functions that throws the exception. More than one
method are grouped together if they all throw the same exceptions for the
same reasons. The method name, the name of the error, the error code
number, the value, and a text string are given. The text string is a detailed
explanation of the error, but is not displayed.

Note
A few of the functions listed are not described elsewhere.
These functions are not intended for your use. However,
since public functions call these, the exceptions they throw
are listed below. ◆
AddAppointment
Error: kFramesErrUnexpectedImmediate
Error Code: -48418
Value: 'mtgDuration argument
Message: "Expected positive integer for 'mtgDuration
argument."

[p. 16-64]
Plus all those thrown by ValidatePeriod and
ValidateTitleAndDatetimeArgs.
AddEvent
All those thrown by ValidatePeriod and
ValidateTitleAndDatetimeArgs.
DeleteAppointment, DeleteEvent, and DeleteRepeatingEntry
Error: kFramesErrNotTrueOrNil
Error Code: -48424
Value: 'deleteOneOnly argument
Message: "Expected true or nil for 'deleteOneOnly
argument."
Plus all those thrown by IdentifyAppointments.
FindAppointment
Error: kFramesErrNotAStringOrNil
Error Code: -48414
Value: 'mtgText argument
Message: "Expected string or nil for 'mtgText argument."
Error: kFramesErrNotAnArrayOrNil
Error Code: -48413
Value: 'findWords argument
Message: "Expected array of strings or nil for 'findWords
argument."
Error: kFramesErrNotAnArrayOrNil
Error Code: -48413
Value: 'dateRange argument
Message: "Expected nil or integer or array of two integers
for 'dateRange argument."
Error: kFramesErrNotAnArrayOrNil
Error Code: -48413
Value: 'type argument
Message: "Expected nil, a meeting type symbol, or an array
of meeting type symbol(s) for 'type argument. The

[p. 16-65]
possible meeting type symbols are Meeting, Event,
RepeatingMeeting, and RepeatingEvent."
Error: kFramesErrUnexpectedImmediate
Error Code: -48418
Value: maxNumberTofind argument
Message: "Expected nil or number for maxNumberTofind
argument."
FindExactlyOneAppointment
Error: kFramesErrUnexpectedImmediate
Error Code: -48418
Value: array of appointments found
Message: "More than one matching meeting/event found."
Error: kFramesErrUnexpectedImmediate
Error Code: -48418
Value: nil
Message: "No matching meeting/event found."
Plus all those thrown by FindAppointment.
GetMeetingIconType
All those thrown by IdentifyAppointments.
GetMeetingInvitees, GetMeetingLocation, and GetMeetingNotes
All those thrown by ValidateTitleAndDatetimeArgs and
FindExactlyOneAppointment.
IdentifyAppointments
Error: kFramesErrUnexpectedFrame
Error Code: -48416
Value: 'mtgTextOrFrame argument
Message: "The frame argument is not a meeting frame."
Error: kFramesErrUnexpectedImmediate
Error Code: -48418
Value: nil
Message: "No meeting/event found with that title on that
date"

[p. 16-66]
Error: kFramesErrUnexpectedImmediate
Error Code: -48418
Value: array of appointments found
Message: "More than one meeting/event found with that
title on that date."
Plus all those thrown by ValidateTitleAndDatetimeArgs and
FindAppointment.
MoveAppointment, and MoveOnlyOneAppointment
Error: kFramesErrUnexpectedImmediate
Error Code: -48418
Value: 'newDatetime argument
Message: "Expected positive integer or nil for
'newDatetime argument."
Error: kFramesErrUnexpectedImmediate
Error Code: -48418
Value: 'newDuration argument
Message: "Expected positive integer or nil for
'newDuration argument."
RegMeetingType
Error: kFramesErrUnexpectedFrame
Error Code: -48416
Value: 'frame argument
Message: "The 'frame argument to RegMeetingType is
missing the item, icon or newMeeting slots."
SetEntryAlarm
Error: kFramesErrUnexpectedImmediate
Error Code: -48418
Value: 'minutesBefore argument
Message: "Expected nil or non-negative integer for
'minutesBefore argument."
Plus all those thrown by ValidateTitleAndDatetimeArgs and
FindExactlyOneAppointment.

[p. 16-67]
SetMeetingIconType
Error: kFramesErrNotASymbol
Error Code: -48410
Value: 'newIconType argument
Message: "Expected 'Meeting, 'WeeklyMeeting, 'Event,
'MultiDayEvent, or 'AnnualEvent for 'newIconType
argument."
Error: kFramesErrUnexpectedImmediate
Error Code: -48418
Value: nil
Message: "New icon type is incompatible with old type."
Plus all those thrown by ValidateTitleAndDatetimeArgs and
FindExactlyOneAppointment.
SetMeetingInvitees, SetMeetingLocation, and SetMeetingNotes
All those thrown by ValidateTitleAndDatetimeArgs and
FindExactlyOneAppointment.
SetRepeatingEntryStopDate
Error: kFramesErrNotAnInteger
Error Code: -48406
Value: 'mtgStopDate argument
Message: "Expected non-negative integer for 'mtgStopDate
argument."
Plus all those thrown by ValidateTitleAndDatetimeArgs and
FindExactlyOneAppointment.
ValidatePeriod
Error: kFramesErrNotNil
Error Code: -48422
Value: 'repeatInfo argument
Message: "Expected nil for 'repeatInfo argument."
Error: kFramesErrUnexpectedImmediate
Error Code: -48418
Value: 'repeatPeriod argument

[p. 16-68]
Message: "Expected nil, 'daily, 'weekly, 'biweekly,
'monthlyByWeek, 'monthly, 'yearly, or 'yearlyByWeek for
'repeatPeriod argument."
Error: kFramesErrNotAnArrayOrNil
Error Code: -48413
Value: 'repeatInfo argument
Message: "Expected nil or array of integers for
'repeatInfo argument."
Error: kFramesErrNotAnArrayOrNil
Error Code: -48413
Value: 'repeatInfo argument
Message: "Since 'period is 'yearlyByWeek, expected nil or
array of one integer for 'repeatInfo argument."
Error: kFramesErrNotAnArray
Error Code: -48401
Value: 'repeatInfo argument
Message: "Expected array of integers for 'repeatInfo
argument."
Error: kFramesErrUnexpectedImmediate
Error Code: -48418
Value: 'repeatInfo argument
Message: "Since 'repeatPeriod is 'weekly, expected
integers between 0 and 6 for 'repeatInfo argument."
Error: kFramesErrUnexpectedImmediate
Error Code: -48418
Value: 'repeatInfo argument
Message: "Since 'repeatPeriod is 'monthlyByWeek or
'yearlyByWeek, expected integers between 1 and 5 for
'repeatInfo argument."
Error: kFramesErrUnexpectedImmediate
Error Code: -48418
Value: 'repeatInfo argument

[p. 16-69]
Message: "Meeting 'mtgStartDate does not fit in any value
        in 'repeatInfo argument."
        ValidateTitleAndDatetimeArgs
        Error: kFramesErrNotAString
        Error Code: -48402
        Value: 'mtgText or 'mtgTextOrFrame argument
        Message: "Expected string for meeting 'mtgText or
        'mtgTextOrFrame argument."
        Error: kFramesErrUnexpectedImmediate
        Error Code: -48418
        Value: 'mtgStartDate argument
        Message: "Expected positive integer for 'mtgStartDate
        argument."

To Do List Reference
        This sections describes the To Do List methods and soup format.

        To Do List Methods
        This section describes the methods defined by the To Do List that are
        available to you. To obtain a reference to the To Do List to send these
        messages, use the following code:
        GetRoot().calendar:GetToDo().
        Note that future Newton devices may not include the To Do List application.
        You should therefore check for the existence of the To Do List application
        before trying to access it. Use the following code for this test:

        if GetRoot().calendar then
           if GetRoot().calendar:?GetToDo() then ...

[p. 16-70]
CreateToDoItem
toDoFrame:CreateToDoItem(date, richString, reminder, frequency)
Adds a task with the specified text for the specified date. It returns an
integer, which is the index of the item made (that is, if the new task is the
second one on the specified date, CreateToDoItem returns 1).
date                   The date of the task in the number of minutes passed
                       since midnight, January 1, 1904.
richString             A string or rich string for the text associated with the task.
reminder               An integer. The number of days notice before the task,
                       or nil.
frequency              A frequency frame, or nil if the task does not repeat. A
                       frequency frame should have the following slots:

                       Slot descriptions
                       mtgStartDate
                                  An integer; the start date of the task in the
                                  number of minutes passed since
                                  midnight, January 1, 1904.
                       mtgStopDate
                                  An integer; the date that the task should
                                  stop repeating, in the number of minutes
                                  passed since midnight, January 1, 1904.
                       repeatType
                                  One of the following constants that
                                  describes how often the meeting repeats:
                                  kDayofWeek (0), kWeekInMonth (1),
                                  kDateInMonth (2), kDateInYear(3),
                                  kPeriod(4), kNever(5),
                                  kWeekInYear(7).
                       mtgInfo    An immediate value containing packed
                                  repeating task information. This slot is
                                  interpreted differently, depending on the
                                  value of the repeatType slot; see the
                                  description of the mtgInfo slot in
                                  “Meeting Frames” (page 16-57).

[p. 16-71]
CreateToDoItemAll
toDoFrame:CreateToDoItemAll(date, richString, reminder, frequency,
priority, completed)
Adds a task with the specified text for the specified date and sets the priority
and completion status. It returns an integer, which is the index of the item
made (that is, if the new task is the second one on the specified date,
CreateToDoItem returns 1).
date                   The date of the task in the number of minutes passed
                       since midnight, January 1, 1904.
richString             A string or rich string for the text associated with the
                       task.
reminder               An integer. The number of days notice before the task,
                       or nil.
frequency              A frequency frame or nil if the task does not repeat. A
                       frequency frame should have the following slots:

                       Slot descriptions
                       mtgStartDate
                                  An integer; the start date of the task in the
                                  number of minutes passed since
                                  midnight, January 1, 1904.
                       mtgStopDate
                                  An integer; the date that the task should
                                  stop repeating, in the number of minutes
                                  passed since midnight, January 1, 1904.
                       repeatType
                                  One of the following constants that
                                  describes how often the meeting repeats:
                                  kDayofWeek (0), kWeekInMonth (1),
                                  kDateInMonth (2), kDateInYear(3),
                                  kPeriod(4), kNever(5),
                                  kWeekInYear(7).
                       mtgInfo    An immediate value containing packed
                                  repeating task information. This slot is

[p. 16-72]
interpreted differently, depending on the
                                      value of the repeatType slot; see the
                                      description of the mtgInfo slot in
                                      “Meeting Frames” (page 16-57).
priority               An integer for the priority level of the task: 0 = high,
                       1 = medium, 2 = low, 3 = none.
completed              A Boolean indicating whether the task is completed or
                       not.

EnsureVisibleTopic
toDoFrame:EnsureVisibleTopic(index)
Scrolls the To Do List to make the task specified in the parameter index
visible. This method requires the To Do List to be open.
index                  An integer index referring to the position of a topic in
                       the To Do List. It is the index into the topics array of
                       tasks for the day, see “To Do List Soup Format.”
This method’s return value is unspecified.

GetToDoEntry
toDoFrame:GetToDoEntry(date, makeNewEntry)
Returns an array of soup entries containing tasks for that date. Note that
even though a particular days tasks are stored under the day of the task (or
under day 0 for repeating tasks), this array may contain more than one
element. This is because these soup entries are on different stores. This
method requires the To Do List to be open.
date                   The date to get soup entries from, in the number of
                       minutes passed since midnight, January 1, 1904.
makeNewEntry           A Boolean, if true and no soup entry exist for date, one
                       is created.
If there are no entries on the specified date, and makeNewEntry is nil, this
method returns nil.

[p. 16-73]
GetToDoItemsForRange
toDoFrame:GetToDoItemsForRange(beginDate, endDate)
Returns an array of frames for each day after beginDate and before endDate,
including the two boundary dates. These frames have the following format:

{date: aDateInTheRange,topics: anArrayOfTopicsForThatDate}
For information on the date and topics slots returned in this frame see “To
Do List Soup Format” (page 16-77).
beginDate              The date that forms the beginning boundary for the
                       range of dates, in the number of minutes passed since
                       midnight, January 1, 1904.
endDate                The date that forms the ending boundary for the range
                       of dates, in the number of minutes passed since
                       midnight, January 1, 1904.
If beginDate is larger than endDate, this method returns nil.

GetToDoItemsForThisDate

toDoFrame:GetToDoItemsForThisDate (date)
Returns an array of tasks for the date specified. This array contains frames
such as in the topics array in To Do List soup entries, see “To Do List Soup
Format” (page 16-77). It merges tasks from multiple stores, such as those
resulting from duplication on storage cards, repeating tasks, and tasks
imported from earlier versions of the software. This method has the side
effect of sorting the soup entry’s topics; it sorts them as the user sees them,
by undone and done first and then by priority.
date                   The date to get the tasks array from, in the number of
                       minutes passed since midnight, January 1, 1904.

[p. 16-74]
GetTaskShapes
toDoFrame:GetTaskShapes(originalShapes, task, yOffset, width, font)
Returns the shapes needed to draw the task. This is used in printing, and is
called by GetToDoShapes.
originalShapes         An array to which the shapes are added and returned,
                       or nil if you do not have shapes to add to. If nil, a
                       new array is created with the following style element:
                       {font: font, justification: 'left}
task                   The task specified.
yOffset                All shapes receive this vertical offset. The units are
                       pixels.
width                  The width to wrap text to, in pixels.
font                   The font you want to draw the text shapes in. If
                       originalShapes is nil, the array returned has this value
                       in its style element’s font slot.
This method returns a frame with the following slots:

Slot descriptions
shapes                 A nested array of shapes as described in “Using Nested
                       Arrays of Shapes” beginning on page 13-10 in Newton
                       Programmer’s Guide.
height                 An integer, the height of the shapes in the shapes slot.

GetToDoShapes
toDoFrame:GetToDoShapes(date, yOffset, width, font)
Returns the shapes needed to draw the tasks on the specified date. This
method is used in printing. It calls GetTaskShapes.
date                   The date to get shapes for in the number of minutes
                       passed since midnight, January 1, 1904.
yOffset                All shapes receive this vertical offset. The units are
                       pixels.

[p. 16-75]
width                  The width to wrap text to, in pixels.
font                   The font you want to draw the text shapes in. The array
                       returned has this value in its style element’s font slot.
This method returns a nested array of shapes as described in “Using Nested
Arrays of Shapes” beginning on page 13-10 in Newton Programmer’s Guide.

LastVisibleTopic
toDoFrame:LastVisibleTopic()
Returns the index to the topics array of the last task drawn in the view.
Note that this is not necessarily equal to the length of the topics array, since
there may be tasks after the last one drawn that are simply not shown at the
current scroll position. For information about the topics array, see “To Do
List Soup Format” (page 16-77).

NextToDoDate

toDoFrame:NextToDoDate(date)
Returns the date of the next task on or after the specified date, or nil if there
is none.
date                   The date of the task in the number of minutes passed
                       since midnight, January 1, 1904.

RemoveOldToDoItems
toDoFrame:RemoveOldToDoItems(beforeDate, removeWhich, nil)
Removes any To Do task dated prior to beforeDate.
beforeDate             The date of the oldest allowable To Do item, which you
                       can specify in the number of minutes passed since
                       midnight, January 1, 1904.
removeWhich            Set to 'done or nil. If removeWhich is 'done, only
                       completed tasks are removed. If removeWhich is nil,
                       every task before beforeDate is removed.

[p. 16-76]
SetDone
toDoFrame:SetDone(index, topic, done, nil, nil)
Marks the done state of a task. This method requires the To Do List to be
open.
index                  An integer index referring to the position of a topic in
                       the To Do List. It is the index into the topics array of
                       tasks for the day; see “To Do List Soup Format”
                       (page 16-77).
topic                  A topic frame, as returned by the
                       GetToDoItemsForThisDate and
                       GetToDoItemsForRange functions.
done                   A Boolean, what to set the mtgDone slot of the topic to.
nil                    Always pass nil for the fourth parameter.
nil                    Always pass nil for the fifth parameter.

SetPriority
toDoFrame:SetPriority(index, priority, undo)
Sets or undoes the setting of the priority of a task. Depending on what that
priority number is, it also re-orders the topics in the list. This method
requires the To Do List to be open.
index                  An integer index referring to the position of a topic in
                       the To Do List. It is the index into the topics array of
                       tasks for the day; see “To Do List Soup Format”
                       (page 16-77).
priority               An integer to set the priority level of the task: 0 = high,
                       1 = medium, 2 = low, 3 = none.
undo                   This value should be nil to set a topic’s priority, or
                       true if this is part of an Undo operation, as shown in
                       the following line of code:
                       AddUndoAction('SetPriority, [theIndex,
                       oldPriority, true]);

[p. 16-77]
To Do List Soup Format
This section describes the format of entries in the To Do List Soup. The To Do
List soup is called “To Do List.” In this soup each day has a single entry, and
all repeating tasks are stored under the 0 date. Each day’s frame has the
following slots:

Slot descriptions
class                  Always the symbol 'todo.
needsSort              A Boolean; whether this day needs to be sorted because
                       of a change in a task’s priority, done status, or any other
                       reason.
date                   The date of the task. All repeating tasks are stored
                       under the 0 date.
topics                 An array of tasks for this date. Each task is a frame with
                       the following slots:
                       Slot descriptions
                       text       The text of the task.
                       styles     A styles frame for the text of the task.
                       mtgDone    A Boolean, whether the task is checked off.
                       mtgPriority
                                  An integer for the priority level of the
                                  task: 0 = high, 1 = medium, 2 = low,
                                  3 = none.
                       repeatDone
                                  An array of dates of the completed
                                  repeating tasks. For example if you had a
                                  four day repeat task and day 1 and 2 were
                                  done, it would contain those two dates.
                       viewBounds A bounds frame for the task from the last
                                  time it was displayed. The To Do List
                                  recalculates this when necessary.
                       source     An integer used internally to specify what
                                  store a task is stored in.The To Do List sets
                                  this slot when necessary.

[p. 16-78]
unique     An integer which pseudo-uniquely
                                          identifies the task. The To Do List sets this
                                          slot when necessary.
                               repeatInfo A frequency frame with the following
                                          slots:
                                              Slot descriptions
                                              mtgStartDate
                                              An integer, the start date of the task in the
                                              number of minutes passed since
                                              midnight, January 1, 1904.
                                              mtgStopDate
                                              An integer, the date that the task should
                                              stop repeating, in the number of minutes
                                              passed since midnight, January 1, 1904.
                                              repeatType
                                              One of the following constants that
                                              describe how often the task repeats:
                                              kDayofWeek (0), kWeekInMonth (1),
                                              kDateInMonth (2), kDateInYear(3),
                                              kPeriod(4), kNever(5),
                                              kWeekInYear(7).
                                              mtgInfo
                                              An immediate value containing packed
                                              repeating meeting information. This slot
                                              is interpreted differently, depending on
                                              the value of the repeatType slot; see the
                                              description of the mtgInfo slot in
                                              “Meeting Frames” (page 16-57).

Time Zones Reference
        The developer’s interface to Time Zone consist of functions that retrieve
        information about a city or country, and methods that add a city and set the
        current home city.

[p. 16-79]
Time Zones Functions and Methods
This section describes the Time Zones methods.
To obtain a reference to the Time Zones application to send these messages
use the following code:

GetRoot().worldClock
Note that future Newton devices may not include the Time Zones
application. You should therefore check for the existence of the Time Zones
application before trying to access it. Use the following code to test for this:

if GetRoot().worldClock then ...

GetCityEntry
GetCityEntry(cityName)
Returns an array of frames for cities whose name slot matches cityName, i.e.
if cityName is “Portland” the routine returns an array containing both
Portland, OR and Portland, ME. If no entries match an empty array is
returned. This method may return nil if a problem has occurred.
cityName               A string for the city name to search for.
The array returned has frames that have the following slots:

Slot descriptions
name                   A string for the name of the city.
longitude              An integer for the longitude of the city; see “Using
                       Longitude and Latitude Values” beginning on
                       page 19-30 in the Newton Programmer’s Guide.
latitude               An integer for the latitude of the city; see “Using
                       Longitude and Latitude Values” beginning on
                       page 19-30 in the Newton Programmer’s Guide.
gmt                    An integer for the offset in minutes from Greenwich
                       Mean Time.
country                A symbol representing the country this city is in.

[p. 16-80]
areaCode               A string for the city’s area code.
region                 A string for the region of the city (a state in the U.S., a
                       province in Canada).
airport                A string for the airport designation of the city, or an
                       array of strings if more than one airport serves this city.

GetCountryEntry
GetCountryEntry(countryName)
Returns an array of frames for countries whose name or symbol slots
matches countryName. The countryName parameter is compared to the frames
for countries in ROM in two ways: using standard string comparison on the
name slot, and the class of the string is compared to the symbol slot. To set
the class of a string for this second test call SetCountryClass.
This method may return nil if a problem has occurred.
countryName            A string for the country name to search for.
The frames returned have the following slots:

Slot descriptions
name                   A string for the name of the country.
symbol                 A symbol for the name of the country.
longitude              An integer for the longitude of the country; see “Using
                       Longitude and Latitude Values” beginning on
                       page 19-30 in the Newton Programmer’s Guide.
latitude               An integer for the latitude of the country; see “Using
                       Longitude and Latitude Values” beginning on
                       page 19-30 in the Newton Programmer’s Guide.
currency               A string for the name of the national currency.
continent              A symbol for the continent of the country.
countryCode            A string for the country’s international telephone code.
outgoing               A string that should be dialed before making an
                       international call from this country.

[p. 16-81]
SetLocation
        worldClock:SetLocation(whichCity)
        Sets the home city in the Time Zones application.
        whichCity              A frame with the same slots as the frames returned by
                               GetCityEntry. The following slots are required in this
                               frame: name, country, longitude, latitude, and
                               gmt.

        NewCity
        worldClock:NewCity(newCityFrame, nil, makeHome)
        Adds the city specified by newCityFrame.
        newCityFrame           A frame with the same slots as the frames returned by
                               GetCityEntry. The following slots are required in this
                               frame: name, country, longitude, latitude, and
                               gmt.
        nil                    The second parameter should always be nil.
        makeHome               A Boolean, whether to make this the home city.

Notes Reference
        This section describes the Notes methods and soup format.

        Notes Methods
        The following methods let you the user about the size of a note, and create
        notes. To obtain a reference to the Notes application in order to send it
        messages, use the following code:

        GetRoot().paperroll

[p. 16-82]
Note that future Newton devices may not include the Notes application. You
should therefore check for the existence of the Notes application before
trying to access it. Use the following code to test for this:

if GetRoot().paperroll then ...

MakeTextNote
paperroll:MakeTextNote(string, addIt)
Adds a simple text note to the Notes soup. The height is calculated
automatically.
string                 The string is the text you want appear as a note.
addIt                  A Boolean. If true the note is added to the Notes soup;
                       if nil the note frame is returned.

NewNote
paperroll:NewNote(note, goto, store)
Adds a note to the Notes soup. Use this method in combination with
MakeTextNote to add an entry to the Notes soup containing more than a
simple string, as described in “Creating New Notes” beginning on
page 19-32 in Newton Programmer’s Guide.
note                   A note, as returned by MakeTextNote.
goto                   A Boolean. If true, the new note is displayed. If the
                       Notes application is not open, this parameter is ignored.
store                  The store to add this note to. A value of nil specifies
                       the default store.

Notes Soup Format
This section describes the format of entries in the Notes soup. Each entry
consists of a frame with the following slots:

[p. 16-83]
Slot descriptions
viewStationery This slot always contains the symbol 'paperroll.
class          The class symbol varies according to the type of
               stationery the user creates on the New picker, which
               may be a note (class 'paperroll), an outline (class
               'list), or a checklist (class 'checkList).
height         This slot contains an immediate value that is the height,
               in pixels, of the note.
timeStamp      Contains an immediate value: the date and time that
               this note was created, in the number of minutes passed
               since midnight, January 1, 1904. This slot must never
               contain the value nil.
labels         Optional. A symbol specified by the user as a label (file
               folder) for the note.
title          Optional. A string or rich string displayed in the status
               bar of the note. The user can change this by tapping the
               notes’s icon.
data           For notes (class 'paperroll), this slot holds an array
               of frames, which contains either text, polygon, ink, or
               image objects. For outlines and checklists (classes
               'list and 'checkList), this slot is set to nil. There
               is one frame for each text, polygon, ink, or image object
               in the note.
               The text object frames have these slots:
               viewStationery
                               Required. Always contains the symbol
                               'para.
               viewBounds Required. The bounds of the text object.
               text            Required. A string that is the text
                               contained in the paragraph.
               tabs            Optional. An array of tab stops.
               styles          Optional. An array holding font style
                               information for the text.

[p. 16-84]
For more information on the slots particular to
                       paragraph views, see “Paragraph Views” beginning on
                       page 8-10 in Newton Programmer’s Guide.
                       The polygon object frames have these slots:
                       viewStationery
                                     This slot always contains the symbol
                                     'poly.
                       viewBounds The bounds of the polygon.
                       points        Contains a binary data structure, which
                                     holds polygon data.
                       The ink object frames have these slots:
                       ink           This slot contains a binary data structure
                                     of the class 'ink that holds the ink data.
                       viewBounds The bounds of the ink object.
                       timeStamp Contains an immediate value: the date
                                     and time that this note was created, in the
                                     number of minutes passed since
                                     midnight, January 1, 1904.
                       The image object frames have these slots:
                       viewStationery
                                     This slot always contains the symbol
                                     'pict.
                       viewBounds A bounds frame.
                       icon           A bitmap frame.
topics                 This slot is present only for outline and checklist entries
                       (classes 'list and 'checkList). This slot contains an
                       array of frames with the following slots:
                       text            The text for this item.
                       styles          A styles frame for the text.
                       viewBounds The bounds frame of the text object.
                       level           The indentation level. The default value,
                                       1, specifies the left margin. This slot will
                                       always be set to 1 for checklist entries.

[p. 16-85]
hideCount Specifies how many items are hidden at
                                           level.
                                 mtgDone   This slot appears only in checklist entries.
                                           A value of true indicates that the topic
                                           has a check; nil indicates that it does not.

Icons and the Extras Drawer Reference
        This section lists the Extras Drawer constants, data structures, functions, and
        methods.

        Extras Drawer Data Constants
        The following constants are used by the Extras Drawer.

        Table 16-8      Folder symbols

        Folder                Symbol
        Unfiled               nil
        Extensions            '_extensions
        Help                  '_help
        Setup                 '_setup
        Storage               '_soups

        Extras Drawer Data Structure
        This section describes the soupervisor frame.

[p. 16-86]
The Soupervisor Frame
This frame must be in the base view of the application in order for the
soupervisor mechanism to be able to file or move its soups. It must be in a
slot named soupervisor, and must contain the following slots:

Slot descriptions
type                   Required. A symbol, either 'moveOnly, 'fileOnly, or
                       'all.
FileSoup               Optional method. Called to file an entire soup; see
                       FileSoup (page 16-86).
FileEntry              Optional method. Called to file a soup entry; see
                       FileEntry (page 16-87).
MoveEntry              Optional method. Called to move a soup entry to a
                       different store; see MoveEntry (page 16-87).

FileSoup
FileSoup(newLabels, newStore)
If you define this method you must do all the work of either moving the
soup to a different store or changing the labels slot of the entry—which is
all filing really is. Note that if you define this method, your FileEntry and
MoveEntry methods (if you defined either) will not be called by the system.
newLabels              One of the following objects:
                       ■   A symbol. This is a valid folder symbol.
                       ■   Nil. The entry should be unfiled.
                       ■   Anything else. Ignore this entry.
newStore               The store to move this soup to, or nil. A value of nil
                       signifies that the soup should stay in its present store.
It is possible for both of these values to be valid, if the user has opted both to
file this soup and change its store. Also note that in some cases the value of
the newLabels argument can be something other than a symbol or nil. You
must check for this case or the labels slot to the entries could be set to an
invalid folder, as in this code fragment:

[p. 16-87]
if (newLabels = NIL) or IsSymbol (newLabels) then
begin
    // file this soup
end
else // don’t file it

To improve performance, you should not use broadcast calls until the last
entry has been changed.

FileEntry
FileEntry(entry, newLabels)
This method is called once for each soup entry if your soupervisor frame
does not have a FileSoup method defined. It must file the entry in
newLabels.
entry                  The entry to file.
newLabels              The value to set the labels slot of entry.
In some cases the value of the newLabels argument can be something other
than a symbol or nil. You must check for this case or the labels slot to the
entries could be set to an invalid folder, as in this code fragment:

if (newLabels = NIL) or IsSymbol (newLabels) then
begin
    // file this soup
end
else // don’t file it

MoveEntry
MoveEntry(entry, newStore)
This method is called once for each soup entry if your soupervisor frame
does not have a FileSoup method defined. It must move the entry to
newStore. If the entry is currently on a write-protected store, this method
must copy the entry to newStore.

[p. 16-88]
entry                  The entry to move to a different store.
newStore               The store to move entry to.

Extras Drawer Methods
This section describes the Extras Drawer methods. Use the following code in
order to get a reference to the Extras Drawer to send it these messages:

GetRoot().extrasDrawer

AddExtraIcon
extrasDrawer:AddExtraIcon(iconType, paramFrame, pkgName, store) //
platform file function
Adds either a script or a soup icon to the specified store. See also “Adding a
Soup Icon” (page 19-40), and “Creating a Script Icon” beginning on
page 19-42 in Newton Programmer’s Guide.

IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:

call kAddExtraIconFunc with (iconType,paramFrame,pkgName,
store);
 ▲

iconType               A symbol specifying the type of icon. This can be either
                       'soupEntry or 'scriptEntry.
paramFrame             A frame containing information about the new icon. The
                       slots in this frame vary depending on the value of
                       iconType. The paramFrame frames for both types of icon
                       share these slots:
                       text           Required. A string that is shown under
                                      the icon.

[p. 16-89]
app            Recommended. A unique symbol used by
                                      SetExtrasInfo (page 16-92) to find the
                                      icon.
                       labels         Optional. A symbol designating the
                                      Extras Drawer folder to file this icon in.
                                      See “Folder symbols” (page 16-85). Do not
                                      specify nil.
                       In addition, the paramFrame of soup icons should have
                       these slots:
                       ownerApp  Optional. The appSymbol of the
                                 application that owns these soups. This is
                                 needed for the soupervisor mechanism.
                       soupNames An array of strings that are the names of
                                 the soups combined under this icon.
                       The paramFrame of script icons should have these
                       additional slots:
                       tapAction A function object that is called when the
                                 icon is tapped. It is passed no parameters.
                                 This object is stored in a soup, so you
                                 should keep it as small as possible.
                       icon      A bitmap frame containing the icon to be
                                 displayed; it should be 32x32 pixels.
pkgName                A string specifying the package this icon should be
                       associated with. For soup icons, this must be different
                       from your application’s package name. Script icons may
                       want to use the same package name. Never pass nil for
                       this argument.
store                  The store on which to keep the new icon. A value of nil
                       specifies the default store.

[p. 16-90]
GetExtraIcons
extrasDrawer:GetExtraIcons(iconType, pkgName, store)
Returns an array of all icons added by AddExtraIcon (page 16-88), of type
iconType, that are owned by the package pkgName, and are on the store store.
Do not rely on the format of the array elements returned; this may change in
future versions of the system software.
iconType               A symbol; either 'scriptEntry or 'soupEntry.
pkgName                The package name used in the call to AddExtraIcon.
store                  The store to look on.

GetPartCursor
extrasDrawer:GetPartCursor(packageName, store, folderSym) //
platform file function
Returns a cursor for entries corresponding to parts (icons) displayed in the
Extras Drawer.

IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:

call kGetPartCursorFunc with (packageName, store, folderSym);
 ▲

packageName            Specify a string naming a package, or nil. If you
                       specify a package name, the cursor returns only parts
                       from that package. To return parts from all packages,
                       specify nil.
store                  Specify a store object or nil. If you specify a store
                       object, the cursor returns parts from only that store. To
                       return parts from all stores, specify nil.
folderSym              Specify a symbol identifying a folder, or nil. If you
                       specify a folder symbol, the cursor returns only parts
                       filed within that Extras Drawer folder. To return parts

[p. 16-91]
from all folders, specify the symbol '_all. To return
                       parts from the unfiled folder, specify nil.
The structure of the entries returned by the cursor is subject to change.
Entries should be accessed only by using the functions GetPartEntryData
(page 16-91), LaunchPartEntry (page 16-92), and SetExtrasInfo
(page 16-92). Do not directly change the entries returned by
GetPartCursor.

GetPartEntryData
extrasDrawer:GetPartEntryData(entry) //platform file function
Returns a frame containing information about an Extras Drawer part entry.

IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:

call kGetPartEntryDataFunc with (entry);
 ▲

entry                  An entry obtained from a part cursor; by using
                       GetPartCursor (page 16-90).
The frame returned has the following slots:

Slot descriptions
icon                   A bitmap frame (of the kind returned by
                       GetPictAsBits) containing the bitmap for the part
                       icon displayed in the Extras Drawer.
text                   A string that is the text shown under the part icon.
labels                 A symbol identifying the Extras Drawer folder in which
                       the part is filed. For a list of these see “Folder symbols”
                       (page 16-85).
appSymbol              A symbol identifying the application, if the part frame
                       has an app slot.
packageName            A string that is the name of the package that contains
                       the part.

[p. 16-92]
LaunchPartEntry
extrasDrawer:LaunchPartEntry(entry) //platform file function
Launches the specified part. The operation is the equivalent of the user
tapping the part icon in the Extras Drawer.

IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:

call kLaunchPartEntryFunc with (entry);
 ▲

entry                  An entry obtained from a part cursor, by using
                       GetPartCursor (page 16-90).
This function returns a non-nil value if the Extras Drawer would have
closed itself after the icon was tapped. It returns nil if the Extras Drawer
would have stayed open after the icon was tapped.

RemoveExtraIcon
extrasDrawer:RemoveExtraIcon(extraIcon)
Removes an icon added by AddExtraIcon (page 16-88).
extraIcon              An element of the array returned by GetExtraIcons
                       (page 16-90).
To get a reference to the Extras Drawer use this code:
GetRoot().extrasDrawer:RemoveExtraIcon(extraIcon);

SetExtrasInfo
extrasDrawer:SetExtrasInfo(paramFrame, newInfo) //platform
file function
Changes the Extras Drawer information for the specified Extras Drawer icon.
The return value of this function is the information frame that was in effect
before this call. If the icon isn’t found, this function returns nil.

[p. 16-93]
IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:

call kSetExtrasInfoFunc with (paramFrame, newInfo);
 ▲

paramFrame             One of the following objects:
                       ■   A frame identifying the icon whose Extras Drawer
                           information you want to change. This frame can have
                           the following slots:
                           appSymbol
                                      Required. A symbol identifying the
                                      application that the icon represents.
                           store
                                      Optional. A store object identifying the
                                      store on which the icon resides.
                           packageName
                                      Optional. A string naming the package to
                                      which the icon belongs.
                       ■   An entry obtained from a part cursor; by using
                           GetPartCursor (page 16-90).
                       ■   Your appSymbol. Note that this allowed for
                           compatability reasons, it may not be supported in
                           future versions of the system software.
newInfo                A new information frame for the icon represented by
                       paramFrame. The slots in this frame are described below.
                       If you don’t specify a particular slot (or specify nil), the
                       value of the slot is not changed.
                       You can read and modify the following slots in the
                       newInfo frame:
                       icon         A bitmap frame (of the kind returned by
                                    GetPictAsBits) containing the bitmap
                                    and mask for the part icon displayed in
                                    the Extras Drawer.

[p. 16-94]
text      A string that is the text shown under the
                                         part icon.
                               labels    A symbol identifying the Extras Drawer
                                         folder in which to file the icon. See
                                         Table 16-8 “Folder symbols” (page 16-85).
                               soupNames An array of strings that are the names of
                                         soups to be associated with this icon. This
                                         slot applies to soup icons only.
                               ownerApp The appSymbol of the application that
                                         owns the soups. This slot applies to soup
                                         icons only.

Fax Soup Entries Reference
        This section describes the body slot of an In/Out Box fax soup entry.

        Body Slot of Fax Soup Entries
        This slot contains a frame with the following slots:

        Slot descriptions
        sender                 A string for the sender’s phone number.
        pages                  An array of page data. Each page is a frame with the
                               following slots:
                               image          Required. This slot contains a
                                              NewtonScript shape object (see
                                              protoImageView).
                               annotations
                                              Required. The default is nil. When not
                                              nil, this slot contains an array of shapes
                                              or paragraphs as in the Notes application.

[p. 16-95]
thumbnail Optional. A shape placed here by the Fax
                                    Viewer as a cached object. If you don’t put
                                    one in, it will be added. (See
                                    protoThumbnail.)
info                   A frame with the following slots.
                       dataRate The transmission rate of the fax in bits per
                                    second, default 2400.
                       endTime      The point at which the fax completed in
                                    the number of minutes passed since
                                    midnight, January 1, 1904, The default is 0.
                       pageCount The number of pages in the fax. The
                                    default is 0.
                       pixelWidth
                                    The default width for all pages in pixels,
                                    default 0.
                       pixelHeight
                                    The default height for all pages in pixels,
                                    default 0.
                       resolution
                                    The image in dots per inch (dpi). Like a
                                    pensize, the value of the resolution slot
                                    may be an array or a single value. If this
                                    value is an array, the two elements of the
                                    array specify the x and y values in dpi. If
                                    this slot holds a single value, the pixels
                                    are square and have the same value for x
                                    and y.
                       startTime The point at which the fax started in the
                                    number of minutes passed since
                                    midnight, January 1, 1904. The default is 0.

▲ WA R N I N G
The info slot contains internal information and is subject to
change. ▲

[p. 16-96]
Prefs and Formulas Rolls Reference
        This section describes the methods used to add (and remove) a panel from
        the Prefs and Formulas rolls. Also included is the proto on which Prefs
        panels should be based.

        Proto
        This section describes the proto used to create Prefs items.

        protoPrefsRollItem
        This proto is used to add an item to the Prefs roll.

        Slot descriptions
        overview               Required. A string displayed in the Prefs overview.
        icon                   Required. A small icon displayed in the Prefs overview
                               and as the title of the panel when it is picked. You may
                               set this to nil to not use an icon.
        viewBounds             Required. A bounds frame.
        height                 Required. The height of the panel.
        viewFlags              The default setting is vVisible.
        viewJustify            The default setting is vjParentFullH.
        viewFormat             The default setting is vfNone.

        Prefs and Formulas Functions
        This section describes the registry functions which add (or remove) Prefs and
        Formulas items.

[p. 16-97]
RegFormulas
RegFormulas(appSymbol,formulasTemplate)
Registers with the system a template used to add a view to the Formulas roll.
appSymbol              A unique symbol identifying the application adding this
                       item to the Preferences roll; normally, the value of this
                       parameter is the application symbol, which includes
                       your registered signature.
formulasTemplate       A template for the view to be added to the Formulas
                       roll. There is no particular proto on which this template
                       should be based. Instead, this template should
                       ■   use a protoFloatNGo as the a base, with formula
                           elements added to it
                       ■   include a slot named overview which contains a
                           string displayed in the Formulas overview
                       ■   viewBounds.bottom must be equal to the height of
                           the panel
                       ■   include a protoTitle whose title slot is the
                           name of the Formulas panel
This function’s return value is unspecified.

UnRegFormulas
UnRegFormulas(appSymbol)
Unregisters the specified Formulas application item.
appSymbol              A unique symbol identifying the application adding this
                       item to the Preferences roll. Normally, the value of this
                       parameter is your application symbol, which includes
                       your registered signature.
This function’s return value is unspecified.

[p. 16-98]
RegPrefs
RegPrefs(appSymbol,prefsTemplate)
Registers with the system a template used to add an item to the Preferences
roll in the Extras Drawer. The template must be based on the
protoPrefsRollItem system prototype. Note that items added to the
Preferences roll must specify system-wide preferences rather than
application-specific ones.
appSymbol              A unique symbol identifying the application adding this
                       item to the Preferences roll. Normally, the value of this
                       parameter is your application symbol, which includes
                       your registered signature.
prefsTemplate          A view template based on the protoPrefsRollItem
                       system prototype; it describes the view to add to the
                       Preferences roll. Items in the Preferences roll must be
                       used for settings that are global in nature, not for
                       application-specific settings.
This function’s return value is unspecified.

UnRegPrefs
UnRegPrefs(appSymbol)
Unregisters the specified application’s Preference roll items.
appSymbol              A unique symbol identifying the application adding this
                       item to the Preferences roll. Normally, the value of this
                       parameter is your application symbol, which includes
                       your registered signature, or some variation on it.
This function’s return value is unspecified.

[p. 16-99]
Auxiliary Button Reference
        These methods let you to add buttons to the status bars of the Notes, Names,
        and the background application, and let your applications allow themselves
        to be extended.

        Auxiliary Buttons Functions and Methods
        This section describes the functions used to install an auxiliary button, and
        the application-defined methods needed to support this mechanism.

        AddAuxButton
        app:AddAuxButton(buttonFrame)
        The AddAuxButton message is sent to your application when someone calls
        RegAuxButton, specifying your application in the destApp slot. It is also
        sent when your application is the backdrop application and RegAuxButton
        is called with the destApp slot set to nil.
        buttonFrame             A frame that contains the butt slot. This slot holds the
                               template for the button that was just added.
        This method is optional; you are not required to implement it.

        GetAuxButtons
        GetAuxButtons(appSymbol)
        Returns an array that contains the buttons specific to your application and, if
        yours is the backdrop application, any other buttons designated for
        the backdrop application. Each array element is a frame with a butt slot,
        which holds the template for the button.

[p. 16-100]
Other slots may exist in this frame, but are undefined and are subject to
change.
appSymbol              Your unique application symbol with your signature.

RegAuxButton
RegAuxButton(buttonSymbol, template)
Adds a button to the auxiliary button registry. The return value of
RegAuxButton is currently undefined.
buttonSymbol           The unique symbol for the button. This symbol should
                       include your developer signature.
template               A view template for the button to be added, with one
                       extra slot, destApp, which you should set to the
                       symbol of the application that you want to add the
                       button to. (For example, use the symbol 'paperroll
                       or 'cardfile to add the button to the Notes or the
                       Names application, respectively.) If destApp is nil,
                       this button is added to the background application, if it
                       can support it.

RemoveAuxButton
app:RemoveAuxButton(buttonSymbol)
The RemoveAuxButton message is sent to your application when someone
calls UnRegAuxButton for a button that is specific to your application. It is
also sent when your application is the backdrop application and
UnRegAuxButton is called for a button whose destApp slot is set to nil.
buttonSymbol           The symbol passed in to RegAuxButton, when the
                       button was registered.
This method is optional; you are not required to implement it.

[p. 16-101]
UnRegAuxButton
        UnRegAuxButton(buttonSymbol)
        Removes the button with the given symbol from the auxiliary button
        registry. The return value of UnRegAuxButton is currently undefined.
        buttonSymbol           The symbol passed in to RegAuxButton.

System Data Reference
        This section describes system stored user configuration data, and the
        functions used to interact with it. Also included are the functions used to
        read or write slots in the built-in application’s soups.

        User Configuration Variables
        This section describes those user configuration variables in the System soup
        that are available to your applications. Certain of these variables are closely
        associated with text and shape recognition; these are described in the section
        “Using recConfig Frames” beginning on page 10-8.
        Note that you should always use the functions GetUserConfig
        (page 16-107) and SetUserConfig (page 16-108) to access and change any
        of these variables.

        address                A string or rich string for the first line of the address of
                               the current persona.
        cityZip                A string or rich string for the second line of the address
                               of the current persona.
        company                A string or rich string for the company name of the
                               current persona.
        country                A string or rich string for the name of the country of the
                               current persona.

[p. 16-102]
countrySlot     A symbol representing the country specified by the user
                as their Country in the Locale panel in Prefs.
currentAreaCode A string for the area code of the current emporium.
currentCountry A symbol representing the country of the current
                emporium.
currentEmporium An alias to the 'worksite Names soup entry
                designated by the user as the current emporium, or nil
                if the user has picked Other City from, for example, a
                routing slip.
                Note that this is an alias, and thus needs to be resolved
                before use, as in the following code:

         ResolveEntryAlias(GetUserConfig('currentEmporium))
               For more information on entry aliases and the
               ResolveEntryAlias function, see Chapter 11, “Data
               Storage and Retrieval,” in Newton Programmer’s Guide.
               Call the UseCurrentEmporium function (page 16-109)
               after setting this variable, to force the system to update
               other user configuration variables.
currentPersona An alias to the 'owner Names soup entry that has been
               designated by the user as the current persona. Note that
               this is an alias, and thus needs to be resolved before use,
               as in the following code:

         ResolveEntryAlias(GetUserConfig('currentPersona))
               For more information on entry aliases and the
               ResolveEntryAlias function, see Chapter 11, “Data
               Storage and Retrieval,” in Newton Programmer’s Guide.
               Call the UseCurrentPersona function (page 16-110)
               after setting this variable to force the system to update
               other user configuration variables.
currentPrinter A frame describing the last printer selected for use in a
               Print slip.
dialingPrefix A string for the dialing prefix of the current emporium.

[p. 16-103]
doAutoAdd      The default value true specifies that words are
               automatically added to the user dictionary and the
               autoAdd dictionary.
doInkWordRecognition
               The value true causes the recognizer to convert strokes
               to ink words rather than sketch ink. This may occur
               when the text recognizer cannot recognize the input
               successfully or when text and shape recognition is
               disabled.
doTextRecognition
               The value true enables word recognition. The system
               sets the value of this variable to true when the user
               turns on text recognition from the protoRecToggle
               view.
doShapeRecognition.
               The value true enables shape recognition. The system
               sets the value of this variable to true when the user
               turns on shape recognition from the protoRecToggle
               view.
emailPassword A string for the current persona’s email password.
faxPhone       A string or rich string for the current persona’s fax
               phone number.
homePhone      A string or rich string for the current persona’s fax
               phone number.
leftHanded     This variable provides a single place for developers to
               look for a user’s handedness preference. A non-nil
               value indicates the user is left handed. You may
               consider placing your views differently for left-handed
               users; for example, buttons that would appear on the
               right edge of the screen might instead be placed on the
               left edge.
learningEnabledOption
               The value nil specifies that correcting misrecognized
               words in this view does not modify the system-defined
               handwriting model. Conversely, the default value true
               specifies that the system records learning data as the
               user corrects misrecognized words. Because the printed

[p. 16-104]
recognizer does not record learning data, it ignores this
               value. For more information, see the description of this
               variable in “protoRecConfig” beginning on page 8-36.
lettersCursiveOption
               The default value true enables letter-by-letter
               recognition for certain views in the built-in Names and
               Dates applications. When this variable holds the value
               true, the cursive recognizer uses letter-by-letter
               recognition for protoLabelInputLine and notes
               views in the built-in Names and Dates applications.
               (The printed recognizer always provides letter-by-letter
               recognition.) The user can set this variable to true by
               checking the “Letter-by-letter in notes” box in the
               Handwriting Settings preferences slip.
letterInFieldsOption
               The value true specifies that the cursive recognizer
               uses letter-by-letter recognition in
               protoLabelInputLine views. (The printed
               recognizer always provides letter-by-letter recognition.)
               The user can set this variable to true by checking the
               “Letter-by-letter in fields” box in the Handwriting
               Settings preferences slip.
letterSetSelection
               Sets the recognizer currently in use. This value may be
               either of the constants kStandardCharSetInfo
               (cursive recognizer) or kUCBlockCharSetInfo
               (printed recognizer). Although the recognizers built into
               Newton platforms through version 2.0 of system
               software support these values, not all recognizers are
               guaranteed to support them. This value may be set by
               the user from the Handwriting Recognition preferences
               slip or set programmatically from a recConfig frame.
               For more information, see the description of this
               variable in “protoRecConfig” beginning on page 8-36.
letterSpaceCursiveOption
               The value of this variable affects the amount of space
               required to consider sets of strokes as belonging to
               separate letters or words. This value may be set by the

[p. 16-105]
user from the Handwriting Recognition preferences slip
                       or set programmatically from a recConfig frame. For
                       more information, see the description of this variable in
                       “protoRecConfig” beginning on page 8-36.
location               A frame that holds information about the current city,
                       such as its name, the area code, and the airport
                       designation.
mailAccount            A string or rich string for the current persona’s e-mail
                       account name.
mailNetwork            A symbol representing the e-mail network for the
                       current emporium.
mailPhone              A string or rich string for the current persona’s phone
                       access number for their e-mail account.
name                   A string or rich string for the current persona’s name,
                       first and last.
paperSize              The paper size currently selected for all print jobs. It
                       contains a frame that is an element of the array in the
                       user configuration variable paperSizes. That is, the
                       paperSizes array is an array of paperSize frames.
                       This variable contains the currently selected
                       paperSize frame.
                       The only documented slot in this frame is the read-only
                       title slot, which is a user-visible string representing
                       the page size.

                       ▲ WA R N I N G
                       The value of the paperSizes array must not be
                       modified and the individual paperSize frames must
                       not be modified (they are read only). New size or
                       custom size paperSize frames may not be created nor
                       added to the paperSize or paperSizes variables. ▲
                       You can set the value of this slot (using
                       SetUserConfig) to a frame which is already an
                       element of the paperSizes array (using
                       GetUserConfig).

[p. 16-106]
Do not change this value without letting the user
               confirm this change, as it applies to all print jobs. Page
               size is used as a system global and cannot be overridden
               for individual print jobs; you cannot, for example, print
               a set of envelopes and a set of letters without changing
               the paper size globally.
paperSizes     The paper sizes currently installed in the system. They
               appear as choices for the Paper Size item in the Locale
               Preferences form. This array contains frames such as the
               user configuration variable paperSize.
               The dimensions here are independent of the current
               driver and tend to be somewhat less than the full
               printable area a driver can support. This leeway allows
               for printing to different drivers with the same word
               wrap and other format niceties.
phone          A string or rich string for the current persona’s office
               phone.
signature      The signature of the current persona. It is an ink frame.
speedCursiveOption
               The amount of time the cursive recognizer spends
               recognizing input. For more information see the
               description of this variable that begins on (page 8-39).
timeoutCursiveOption
               This value affects the amount of time the recognizer
               waits from the completion of a stroke for subsequent
               strokes that might belong to the same character or word.
               For more information, see the description of this
               variable in “protoRecConfig” beginning on page 8-36.
userFont       A font specification; this can be either a frame or a
               packed integer. The font to be used for drawing text. For
               more information on font specifications see “Using
               Fonts for Text and Ink Display” in Chapter 8, “Text and
               Ink Input and Display,” in Newton Programmer’s Guide.
               You should not set this variable.

[p. 16-107]
System Data and Utility Functions
This section includes a description of some global functions applicable to the
built-in applications and system data.

GetSysEntryData
GetSysEntryData(entry, path)
Returns the value of a slot from a built-in soup entry.
entry                  The soup entry from which you want to read a slot.
path                   A path expression specifying the data to read in the
                       entry.
Use this function whenever you want to read the value of a slot in an entry
from one of the built-in soups.

GetUserConfig
GetUserConfig(configSym)
Retrieves the value of a user configuration variable. The user configuration
variables are listed in “User Configuration Variables” (page 16-101).
configSym              A symbol naming a user configuration variable.
This function returns the value of the requested user configuration variable.
Here is an example of how to use this function:

savedPrinter := GetUserConfig('currentPrinter);

RegUserConfigChange
RegUserConfigChange(callbackID,callBackFn)
Registers a function object to be called each time a user configuration
variable changes. Note that it is up to the application that changed one of
these variables to broadcast the change. This is not something that you need
to worry about, since the SetUserConfig function will always broadcast
the change. Also note that the system may change, and broadcast the change

[p. 16-108]
of, certain undocumented user configuration variables; you should ignore
these symbols.
callbackID             A unique symbol identifying the function object to be
                       registered; normally, the value of this parameter is the
                       application symbol, which includes your registered
                       signature, or some variation on it.
callBackFn             A function object called when a user configuration
                       variable changes. It is passed one parameter, which is a
                       symbol for the user configuration variable that changed.
                       The value returned by the callBackFn function is ignored.

                       IMPORTANT
                       This callback function must not call the
                       RegUserConfigChange or
                       UnRegUserConfigChange functions. ▲
This function’s return value is unspecified.

SetSysEntryData
SetSysEntryData(entry, path, value)
Sets the value of a slot in a built-in soup entry.
entry                  The soup entry in which you want to set a slot.
path                   A path expression specifying the location to set in entry.
value                  The value you want to set in path.
Use this function whenever you want to set the value of a slot in an entry
from one of the built-in soups, unless there is a specific API function for this.

SetUserConfig
SetUserConfig(configSym, theValue)
Sets the value of a user configuration variable and writes it to the system
soup.
configSym              A symbol naming a user configuration variable.

[p. 16-109]
theValue               The new value of the user configuration variable
                       identified by configSym.
This function returns theValue.
Here is an example of how to use this function:

SetUserConfig('currentPrinter, savedPrinter);

UnRegUserConfigChange
UnRegUserConfigChange(appSymbol)
Unregisters a function object registered by the RegUserConfigChange
function.
appSymbol              A unique symbol identifying the function object to be
                       unregistered. Normally, the value of this parameter is
                       the application symbol, which includes your registered
                       signature, or some variation on it.

▲ WA R N I N G
This function’s return value is unspecified and may change
in the future; do not rely on values returned by this
function. ▲

UseCurrentEmporium
UseCurrentEmporium()
Forces the system to adjust the values of other user configuration variables to
reflect the value of the currentEmporium variable. You should call this
function after changing the value of currentEmporium. Remember to use
SetUserConfig to change any user configuration variables. Note that this
function does not broadcast the change of any user configuration variables.

[p. 16-110]
UseCurrentPersona
UseCurrentPersona()
Forces the system to adjust the values of other user configuration variables to
reflect the value of the currentPersona variable. You should call this
function after changing the value of currentPersona. Remember to use
SetUserConfig to change any user configuration variables. Note that this
function does not broadcast the change of any user configuration variables.
