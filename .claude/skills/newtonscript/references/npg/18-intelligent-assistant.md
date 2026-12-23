# Newton Programmer's Guide 2.0, Chapter 18: Intelligent Assistant

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 18-1]
The Intelligent Assistant is a system service that attempts to complete actions
specified by the user’s written input. You can think of the Assistant as an alternate
interface to Newton applications and services.
The Assistant can use the built-in applications to complete predefined tasks such as
calling, faxing, printing, scheduling, and so on. You can also program the Assistant
to execute any task that your application performs. In addition, you can display
your application’s online help from the Assistant.
This chapter describes how to make application behaviors and online help available
from the Assistant. If you want to provide a textual interface to your application or
its online help, you should become familiar with the Assistant and the concepts
discussed in this chapter.
Before reading this chapter, you should be familiar with the concept of the target of
an action, as explained in Chapter 15, “Filing,” and you should understand the
behavior or service that your application provides through the Assistant. Although
it is not essential, it is helpful if you are familiar with lexical dictionaries. Lexical
dictionaries are described in Chapter 9, “Recognition.”
About the Assistant 18
This section describes the Assistant’s behavior in a variety of user scenarios, and
then provides an overview of the templates, frames, and methods that provide
this behavior.
Introduction 18
When the user invokes the Assistant, the system passes the current text selection to
it. If no text is selected, the system passes to the Assistant the contents of a buffer
that holds the most recent text input.
The Assistant then attempts to match words in the input string with templates and
dictionaries that classify the words as actions, targets, or unknown entities. The

[p. 18-2]
templates may be supplied by the system or by your application. Some systemsupplied templates make use of lexical dictionaries, which are also supplied by the
system. For more information about lexical dictionaries, see Chapter 9,
“Recognition.”
Depending on the amount of information that parsing the input string provides, the
Assistant either attempts to complete a task or prompts the user to supply
additional information.
Input Strings 18
The Assistant is preprogrammed with a list of words representing tasks that the
built-in applications can perform. In addition to using these words, you can
program the Assistant to associate your own words with tasks your application
performs. The user cannot add words to the Assistant’s vocabulary.
You can associate multiple verbs with a single action; for example, the system
supplies a template that maps the words "call", "dial", "phone", and
"ring" to the same task.
The Assistant uses some of the same dictionaries as the recognition system when
attempting to classify items in the input string. For example, it uses the system’s
built-in lexical dictionaries to classify strings as phone numbers.
The word order in the input phrase is not significant— for example, the input
phrase "Bob fax" produces the same result as the phrase "Fax Bob". This
syntax-independent architecture allows easier localization of applications for
international audiences.
Note
The input string passed to the Assistant must not contain more
than 15 words. The Assistant does not attempt to interpret strings
containing more than 15 words. ◆
No Verb in Input String 18
If the Assistant cannot determine the user’s intended action, it displays an Assist
slip that prompts the user to tap the Please picker for more options. The Please
picker allows the user to specify an action when the Assistant cannot determine one
by parsing the input string.
For example, using the string "Bob" as partial input, the Assistant can perform a
number of actions: it can find Bob, fax Bob, call Bob, schedule a meeting with
Bob, and so on. However, this input string does not indicate which of these actions
is the user’s actual intent. Figure 18-1 shows the Assist slip as it would appear if
the string "Bob" were the only input provided to the Assistant.

[p. 18-3]
Figure 18-1 Assist slip
When prompted by the Assist slip, the user must provide additional information on
its input line or choose an action from the Please picker. The top portion of the
Please picker displays all of the actions currently registered with the Assistant. The
Please picker is shown in Figure 18-2.
Figure 18-2 The Please picker
The built-in tasks that the Assistant can complete include calling, faxing, finding,
mailing, printing, remembering (adding To Do items), scheduling (adding
meetings), getting time information from the built-in Time Zones application and
displaying online help. Note that the top portion of this menu displays only one
word for each action the Assistant can perform. For example, the word "call"
appears here but the synonyms "ring" and "phone" do not. Recently used
synonyms may appear in the bottom half of the slip, however.

[p. 18-4]
To allow the user to repeat recent actions easily, the bottom portion of the Please
picker displays the eight strings most recently passed to the Assistant. Thus, the
string "ring Maurice" appears here, even though the action of placing a phone
call is represented only by the verb "call" in the top portion of the picker.
After making corrections to the input string, the user can tap the Do button in the
Assist slip to pass the corrected string to the Assistant once again.
Ambiguous or Missing Information 18
If the input string specifies an action, the Assistant does not display the Assist slip
containing the Please picker, but may still need to obtain additional information in
order to complete the task.
When an action is specified but required information is still missing, the Assistant
tries to supply as much of the required information as possible. For example, if the
input string is "fax bob", the Assistant can query the Names soup for information
such as Bob’s name and fax number. However, the user may still need to correct
the input if the Assistant chooses the wrong Bob from the Names soup, cannot find
Bob in the Names soup, or cannot find Bob’s fax number in this soup.
The user can resolve ambiguities or provide additional information from within a
task slip that the Assistant displays for this purpose.
The Task Slip 18
The task slip provides the user with a final opportunity to correct input to the
Assistant and confirm or dismiss execution of the task before the Assistant actually
takes action. Although it’s recommended that you always provide this opportunity
to confirm, modify, or cancel the task before taking action, it’s especially important
to do so when execution of the task will open other applications or otherwise
inconvenience the user.
Figure 18-3 Calling task slip

[p. 18-5]
Programmer’s Overview 18
This section describes how the templates, frames and methods used by the
Assistant interact to provide services to the user.
You can think of any user operation as a set of one or more actions to complete. A
single action is represented to the Assistant by an action template. You can use
action templates supplied by the system and you can also define your own action
templates.
Some actions require data or objects on which to operate. For example, a
phone-dialing action requires a phone number to dial. The data or object on which
an action operates is represented to the Assistant by a target template. The system
provides a variety of target templates, and you can define your own as well.
Each action template or target template defines a set of one or more strings known
as its lexicon. In general, an action template’s lexicon slot holds one or more
verbs, while the lexicon slot of a target template holds one or more nouns.
When any of the words in a template’s lexicon appear in the input string passed to
the Assistant, the Assistant builds a frame based on that template. For example, the
lexicon for the built-in call_act template includes the strings "call", "ring",
and "dial". When any of these strings appear in the Assistant’s input string, the
Assistant builds a frame based on the call_act template. Frames created from
action templates are called action frames; frames created from target templates are
called target frames.
A task is a behavior (such as calling, printing, faxing, and so on) that is made
available to the user by the Assistant. Usually a task consists of multiple actions
and targets, although a task can be as simple as a single action having no target.
You define a task to the Assistant by using the RegTaskTemplate function to
register a task template with the system. A task template is like a recipe: it
specifies everything required to perform a particular task, including
■ the actions and targets required to provide a specified behavior
■ the behavior to provide
■ supporting methods and data structures
The task template must specify all of the actions and targets required to perform
the task it defines. You provide this information as an array of action templates and
target templates residing in your task template’s signature slot. When the task
template is registered with the Assistant, all of the templates in the signature
slot are registered as well. Once your task template is registered, the Assistant can
match user input with words in any of the lexicons of templates specified in the
task template’s signature slot.

[p. 18-6]
Your task template designates one action template as its primary action. The
primary action is the one that the Assistant associates with a specified verb in its
input string. The primary action is represented by an action template that resides in
the task template’s primary_act slot. Because task templates do not provide
lexicons, the designation of a primary action provides the Assistant with a way to
associate a verb in the input string with a task template.
In addition to items required by the Assistant, your task template can hold any
additional methods or data structures you require to perform the task.
Recall that the Assistant creates an action frame or target frame for each word in
the input string that matches a lexicon item in a registered template. If the Assistant
can match an action frame with the primary_act slot in a task template, it uses
that template to create a task frame. The task frame holds all the information defined
in the task template, as well as some additional slots that the Assistant provides.
The Assistant creates slots in the task frame to hold action frames and task frames
that are created as templates in the signature slot are matched. These slots are
named using symbols that reside in a preConditions slot that your task
template provides.
Each element of the preConditions array specifies the name of the slot that is
to hold the frame created from the template in the corresponding element of
the signature array. For example, presume that the fourth element of the
signature array holds the call_act template and the fourth element of the
preConditions array holds the 'myCallAction symbol. When the
call_act template is matched, the Assistant creates in a slot named
'myCallAction in the task frame and places in that slot the action frame created
from the call_act template. Later in this chapter, the section “The Signature and
PreConditions Slots” (page 18-10) discusses this process in more detail.
If the Assistant cannot match an action frame with any of the task templates
currently registered, it displays the Assist slip, which prompts the user to specify
an action.
If the Assistant matches more than one action frame with a currently registered task
template’s primary_act slot, it attempts to resolve the conflict by determining
whether additional frames required by the task template are present. The conflict
resolution process is described in “Resolving Template-Matching Conflicts”
(page 18-13).
Once the Assistant has matched as many templates as possible and stored the
resulting frames in the task frame, it sends the PostParse message to the
task frame.
Figure 18-4 illustrates a simple example of how the Assistant builds a task frame
by matching user input strings with registered templates.

[p. 18-7]
Figure 18-4 Simplified overview of the Assistant’s matching process
Action Template
call_act := {
 isa: 'action,
 value: "call action",
 Lexicon: ["yo", "call",
 "phone", "ring"],
 …}
Target Template
Parse raw input
person := {
 isa: 'who_obj,
 value: "person",
 …}
aCall_act := {
 isa: "action,
 lexicon: ["call",
 …}
calling_task:=
{
name: "Calling Task",
isa:task_template,
primary_act:call_act,
signature: [call_act,
	 who_obj,
	 where_obj],
preconditions:['action,
		 'who,
		 'where],
score:nil,
postParse:func () begin … end,
taskslip:mySlip,// view templt
}
aCalling_task :=
{isa:'action,
score:nil
raw:[...], // for internal use
phrases:[Call", "Bob"],
noisewords: ["for"]
origphrase: [Call for Bob"],
postparse:<function, 0 args>,
action:aCall_act
who:aPerson
// more template info,
}
aPerson :=
 {isa: 'person,
 value: "Bob",
 …}
Call For Bob
Matching "fax" in lexicon
of fax_action template
causes action frame to be
created from this template
Matching call_act template with the
primary action in calling_task template
causes the Assitant to use the calling_task
template to create the task frame
Matching "Bob" in
lexicon of person
template causes
target frame to be
created from this
template
Because "for" is not matched,
it is added to the noisewords
array. If a target is not found in
the original parse, your
PostParse method can try to
extract it from the task frame or
the appropiate soup.
Lexical matching & tokenization
Create frames from
registered templates
that match input
Create the task frame
Store action and target frames in
slots specified by preconditions
Invoke post parse task

[p. 18-8]
You define the PostParse method in your task template. Your PostParse
method must perform any actions required to complete the primary task. The
PostParse method usually acts as a dispatching method that executes the
subtasks comprising the primary action. In doing so, the PostParse method may
validate data and retrieve information that the Assistant was unable to find on its own.
IMPORTANT
Once your PostParse method is invoked, it is in complete
control of the error-handling and user interface on the Newton.
Your PostParse method must include any code necessary to
complete the primary action, such as code required to display a
task slip, validate input, and handle errors. ▲
Matching Words With Templates 18
This section discusses the process of extracting words or phrases from user input
and matching them to templates registered with the Assistant. In particular, this
section provides more detail regarding unmatched words, partially matched
phrases, and words that match multiple templates.
When the user taps the Assist button, the system passes the current input string to
the ParseUtter function, which matches words in the input string with elements
in the lexicons of templates currently registered with the Assistant. Normally, you
do not need to call the ParseUtter function yourself; however, you can
experiment with the Assistant by passing strings to this function in the NTK
Inspector window.
When parsing the input string, the ParseUtter function matches entire words only.
For example if the word "telephone" appears in a template’s lexicon slot,
that template is not matched when the word "phone" appears in the input string.
The Assistant’s matching process is case insensitive; thus, if the word "phone"
appears in a registered template’s lexicon slot, that template is matched when
"Phone" or "phone" appears in the input string.
If absolutely nothing in the input string is matched, the return result of the
ParseUtter function is unspecified. However, if any word in the input string is
matched, the ParseUtter function returns a frame containing frames created
from the appropriate templates and additional information about the matched
words. For more information about the result frame returned by the ParseUtter
function, see the description of this function in Newton Programmer’s Reference.
When none of the words in the input string matches an action template, the
Assistant may use the information it did match to try to determine a likely action.
For example, when the user enters the phrase "buzz 555-1234", the Assistant
does not match the word "buzz" to an action template but it can identify

[p. 18-9]
"555-1234" as having the format of a telephone number. Based on that
information, the Assistant creates a task frame from the built-in call_act
template and displays a call slip to prompt the user for additional information.
When no action template is matched, or more than one is matched, the Assistant
compares the number of matched target templates for each task with the total
number of targets for that task. The Assistant creates the task frame from the task
template having the highest percentage of targets matched and then invokes that
task frame’s PostParse method.
If two or more tasks have the same percentage of matched target templates, then
the Assistant displays the slip containing the Please picker and prompts the user to
choose an action. Under these circumstances, the Please picker contains only words
representing the candidate templates.
To permit more natural interaction, the Assistant ignores words that do not appear
in any registered template’s lexicon. Rather than limiting the user to terse
commands, the Assistant extracts meaningful words from phrases such as "Make
a call to Bob at work" and ignores the others. For example, the words
"call", "Bob" and "work" are meaningful to the Assistant because they appear
in the lexicons of registered templates. (In this case, the templates are supplied and
registered by the system.) On the other hand, because the words "a", "to", and
"at" do not appear in the lexicons of any registered templates, they are not
matched and are therefore ignored.
Unmatched words appear in the noiseWords slot of the frame that the
ParseUtter function returns. Your PostParse method may be able to use the
contents of this array to determine further information about the user’s intended
action. For example, if there are no entries for Bob in the Names soup, the word
"bob" is not matched and is returned as an element of the noiseWords array.
The word "to" is also likely to show up in this array. Because words are added to
this array in the order they were parsed, your PostParse method can extract the
word following "to" from the noiseWords array and attempt to use it as a
target. The recommended action in this situation is to use this information to fill out
a task slip that is displayed to the user for confirmation.
When a word appears in the lexicon of more than one template, it can cause the
Assistant to match the wrong template. For example, two games might both
register action templates having the word "play" in their lexicon, or you might
attempt to register a template that duplicates a word in the lexicon of one of the
system-supplied templates. A strategy for resolving these kinds of conflicts is
described in “Resolving Template-Matching Conflicts” (page 18-13).

[p. 18-10]
The Signature and PreConditions Slots 18
Your task template must define two slots, called signature and
preConditions, which store arrays of templates and symbols, respectively.
The signature slot holds action templates and target templates that must be
matched to complete the primary action. The preConditions slot specifies the
names of slots that the Assistant creates in the task frame as templates in the
signature slot are matched.
Each element of the preConditions array is related to the corresponding
element of the signature array. Specifically, an element of the preConditions
array specifies the name of the slot that the Assistant creates in the task frame when
the template in the corresponding element of the signature array is matched.
For example, to send a fax the Assistant needs frames representing the action of
faxing, a fax number, the name of the person to whom the fax is sent, and the time
at which the fax is to be sent. The signature slot in the following code fragment
specifies by name the templates required to create these frames.
{...
// example: when fax_number is matched, Assistant creates
// a 'number slot in task frame & puts target frame in it
signature: [fax_action, fax_number, who_obj, when_obj],
preConditions: ['action, 'number, 'recipient, 'when],
...}
The corresponding elements of the preConditions slot specify the names of
slots that the Assistant creates in the task frame to hold the frames created as the
templates in the signature slot are matched. For example, the preConditions
array in the previous code fragment specifies that the Assistant creates slots named
action, number, recipient and when in the task frame as necessary.
Continuing with the example based on the previous code fragment, when the
Assistant parses the input phrase "fax Bob", it matches the word "fax" to the
fax_action template in the first element of the signature array and creates an
action frame from this template. The Assistant places this action frame in an
action slot (named for the symbol in the first element of the preConditions
array) that it creates in the task frame. Similarly, the Assistant creates a target
frame when the word "Bob" is matched to the who_obj template in the third
element of the signature array. The Assistant places this target frame in a
recipient slot (named for the symbol in the third element of the
preConditions array) that it creates in the task frame.
Words representing elements of the signature array do not necessarily need to
appear in the input string in order to be matched to a template; for example, your
PostParse method might supply Bob’s fax number by finding it in the
Names soup.

[p. 18-11]
The Assistant creates a slot in the task frame only when a template is matched. For
example, if the when_obj template is not matched, the when slot is not created.
If any frame represented in the signature array is not present (that is, if its
lexicon was not matched) the Assistant may still call your PostParse method
if it can match an action frame with your task template’s primary action. Your
PostParse method must validate all input and deal with missing objects
appropriately. For example, if your PostParse method cannot obtain the missing
information by parsing the task frame or looking elsewhere for it (such as in the
appropriate soup), it can display a task slip to solicit further input from the user.
The Task Frame 18
When your PostParse method is called, the ParseUtter function will have
added slots to the task frame. You can use the information in these slots for your
own purposes. For example, your PostParse method can extract additional
information for use in displaying a task slip.
This section describes the entries, phrases, noiseWords, value and
origPhrase slots that the ParseUtter function adds to the task frame. These
slots are added only when they are needed to hold information. For example, if no
soup entries are matched in the parsing process, the entries slot is not added to
the task frame.
The Entries Slot 18
If a template matches a soup entry, an alias to that entry is returned as an element
of the array residing in the entries slot of the task frame. To retrieve an entry
from this array, use the GetMatchedEntries global function.
The Phrases Slot 18
The result frame returned by the ParseUtter function contains a phrases slot
that holds an array of strings. Each word in the input phrase that matches a template
is returned as an element of the phrases array.
For example the following code fragment depicts the phrases array that might be
returned after parsing the input string "call Bob".
// input string is "call Bob"
{…
phrases: ["call", "Bob"],
…}
Elements of the phrases array can store more than a single word. For example, if
the parser searches the Names soup for an object of the type who_obj having the

[p. 18-12]
value "Bob Anderson", that element of the phrases array stores the entire
string "Bob Anderson", as the following code fragment shows:
// input string is "call bob anderson"
{…
phrases: ["bob anderson", "call"],
…}
Note that strings may appear in the phrases array in a different order than they
did in the original input to the Assistant.
The OrigPhrase Slot 18
The original input phrase is returned as a single string that resides in the task
frame’s origPhrase slot. You can examine this slot to determine the number and
ordering of words in the original input string.
The Value Slot 18
Some values can be parsed correctly only by using a lexical dictionary that
describes their format. These values include formatted numbers such as phone
numbers, currency values, dates, and times.
When the Assistant uses a lexical dictionary to parse an object, it returns the parsed
phrase as a single string in the value slot. For example, if the user had entered the
phrase "Call 555-1212" the Assistant would store the phone number in the
value slot, as shown in the following example:
{...
input: [{isa: {value: "action"},
Lexicon: [["call", "phone", "ring", "dial"]],
value: "call"},
{isa: {isa: {isa: {#4B9F1D},
 value: NIL,
 Lexicon: [#4B9FA1]}},
value: "555-1212"}],
...}
Note that the value slot is created only when the Assistant uses a lexical
dictionary to parse a formatted string such as a time, date, phone number, or
monetary value.

[p. 18-13]
Resolving Template-Matching Conflicts 18
Template matching conflicts may arise when a template’s lexicon includes a word
that appears in the lexicon of another registered template. This section describes
the means by which the Assistant attempts to resolve such conflicts.
When a verb matches more than one action template, the Assistant must choose the
appropriate action template. For example, imagine that two games, Chess and
Checkers, are currently loaded in the Extras Drawer. If both games specify the
word "play" in their action template’s lexicon, the Assistant cannot open the
correct application by simply matching this verb; the correct game to open must be
determined by some other means. For example, the code fragment below shows the
template for an action, play_act, that might conceivably be defined by both games:
play_act := { value: "play action",
 isa: 'dyna_user_action,
 lexicon: [ "play" ]
 }
The task templates for each of these games might look like the following example.
Note that both templates define play_act as the primary action:
chessTemplate := {
value: "Chess Template",
isa: 'task_template,
primary_act: play_act,
preConditions: ['generic_action,'action, 'game],
signature: ['dyna_user_action, play_act,
chess_obj],
PostParse: func()
begin
print("we made it, chess!");
end,
score: nil},
checkersTemplate := { value: "Checkers Template",
isa: 'task_template,
primary_act: play_act,
preConditions: ['generic_action, 'action,
'game],
signature: ['dyna_user_action, play_act,
chkrs_obj],
PostParse: func()
begin
print("we made it, checkers!");
end,
score: nil},

[p. 18-14]
If you specify the 'dyna_user_action symbol as the first element of your task
template’s signature slot, any target that distinguishes one template from
another enables the Assistant to select the correct template. For example, the two
target templates in the following code fragment represent the games Chess and
Checkers, respectively:
chess_obj := {value: "chess obj",
isa: 'dyna_user_obj,
lexicon: [ "chess" ]
}
chkrs_obj := {value: "checkers obj",
isa: 'dyna_user_obj,
lexicon: [ "checkers" ]
}
The fact that the lexicons in these templates do not match allows the Assistant to
resolve the ambiguity. When the string "play chess" is passed to the Assistant,
the word "play" is matched to the play_act template and the Assistant creates
an action frame from that template. Similarly, the Assistant matches the word
"chess" with the chess_obj template’s lexicon and creates a target frame from
that template.
Note that the play_act action frame can be matched to the primary_act of
either the chess_Template or the checkers_Template. Because the
signatures of both of these templates specify the dyna_user_action and
play_act frame types as their first two elements, the conflict is not resolved until
the third element of one of these signature arrays is matched.
The chess_obj target frame matches the third element of the signature for the
chess_template. It does not match any elements of the signature in the
checkers_Template. Thus, matching the word "chess" resolves the conflict
because the only signature array that has been matched completely is that of the
chess_Template.
Compatibility Information 18
The Assistant now matches entire words only, instead of allowing partial matches.
The Assistant no longer uppercases the words that it returns.
The Assistant now adds the eight most recently parsed phrases to the bottom of the
Please pop-up menu. Phrases do not need to be interpreted successfully by the
Assistant to be included in this list.
The result frame returned by the ParseUtter function contains a new slot named
entries, which holds an array of aliases to soup entries that were matched when
parsing the input string. To retrieve these entries, you must use the new
GetMatchedEntries global function.

[p. 18-15]
Using the Assistant 18
This section describes how to make an application behavior available through the
Assistant, as well as how to display online help from the Assistant. This material
presumes understanding of the conceptual material provided in previous section.
Making Behavior Available From the Assistant 18
You need to take the following steps to make an application behavior available
through the Assistant:
1. Create an action template for your primary action. If necessary, create additional
action templates that define subtasks of the primary action.
2. Create zero or more target templates. (Some actions require no target; others
may use system-supplied target templates.)
3. Implement your PostParse method.
4. Create a task template.
5. Register and unregister your task template with the Assistant at the
appropriate times.
The sections immediately following describe these tasks in detail.
It is recommended that you begin by defining the action and target templates
required to complete the primary action. After doing so, you will have a better idea
of the tasks your PostParse method needs to handle. After creating all the
necessary templates and writing a suitable PostParse method, defining the task
template itself is likely to be a trivial chore.
Defining Action and Target Templates 18
Action templates and target templates are simply frames that contain a specified set of
slots and values. You need to define templates for all the actions and targets required
to complete a task. One of the action templates must define the primary action.
Take the following steps to define an action template or a target template:
1. Define a frame containing the value, isa and lexicon slots.
2. Assign the frame to a slot or variable that is the name of the template.
3. Place in the value slot a string that identifies the action or target that this
template defines.
4. If the template defines an action, place the symbol 'dyna_user_action in its
isa slot. If the template defines a target, place the symbol 'dyna_user_obj
in its isa slot.

[p. 18-16]
5. Define the words or phrases this template is to match as an array of strings in its
lexicon slot. If you place the name of a system-supplied template in your
template’s isa slot, your template inherits its lexicon from the system-supplied
template. You should be aware, however that isa slot values other than the
symbols 'dyna_user_action and 'dyna_user_obj may interfere
with the system’s ability to match your template successfully. For more
information, see the section “Defining Your Own Frame Types to the Assistant,”
immediately following.
Sample Action Template 18
The following code fragment defines an action template called myPayAction that
might be used by a home banking application:
myPayAction := {
value: "Pay Action", // name of action
isa: 'dyna_user_action // must use this value
lexicon: ["pay", "paid"] // words to match
}
Sample Target Template 18
The following code fragment defines a target template called cbPayee that a
home banking application might use:
myPayee := {
value: "Who Object", // name of target
isa: 'dyna_user_obj // must use this value
lexicon: ["to", "Bob"] // words to match
}
Defining Your Own Frame Types to the Assistant 18
The conflict resolution mechanism relies on the use of system-supplied dynamic
user object templates. You can define your own symbol for your template’s
isa slot as long as it ultimately refers to a template with the symbol
'dyna_user_action or 'dyna_user_obj as the value of its isa
slot. For example, you can define a my_action template that is a
'dyna_user_action , as shown in the following code fragment:
my_action := {
value: "my action" // name of this action
isa: 'dyna_user_action, // must use this value
lexicon: ["jump", "hop"] // words to match action
}

[p. 18-17]
Based on the definition above, you can derive a my_other_action template that
holds the value 'my_action in its isa slot, as in the following example:
my_other_action := {
// name of this action
value: "my other action",
// subclass of 'dyna_user_action
isa: 'my_action,
// words matching this action
lexicon: ["leap", "lunge"]
}
You can take a similar approach to define your own target object types by placing
the 'dyna_user_obj symbol in your target template’s isa slot. For example,
you can define a template my_target that is a dyna_user_obj and use its
symbol in this slot also, as in the following code fragment:
my_target := {
value: "my target" // name of this target
isa: 'dyna_user_obj // must use this value
}
Based on the definition above, you can derive another target template from
my_target, and store the value 'my_target in its isa slot, as in the following
example:
my_other_target := {
value:"my other target",// name of this targe
isa: 'my_target, // subclass of 'dyna_user_obj
}
Implementing the PostParse Method 18
Your PostParse method implements the behavior your application provides
through the Assistant. This method resides in the PostParse slot of your
task template. It is called after all the templates in the signature slot have
been matched.
Your PostParse method must provide any behavior required to complete the
specified task, such as obtaining additional information from the ParseUtter
result frame as necessary, and handling error conditions.

[p. 18-18]
Sample PostParse Method 18
The following code fragment is an example of a PostParse method that tests for
the existence of the value slot and accesses its content:
PostParse: func()
begin
 local thePhraseText;
// self is the task frame
 if hasSlot(self, 'value) then
thePhraseText := self.value;
 else
// handle missing input
end;
// display phrase text in task slip
 end;
end;
Defining the Task Template 18
Your task template defines a primary action and its supporting data structures.
Take the following steps to define a task template:
1. Define a frame containing the value, isa, primary_act, PostParse,
signature, preConditions, and score slots. Subsequent bullet items in
this section describe the contents of these slots.
2. Assign the frame to a slot, variable, or constant that is the name of the task
template.
3. Place a string in the value slot that identifies the task that this template defines.
4. Place the 'task_template symbol in the isa slot.
5. Place the name of the slot or variable defining your primary action in the
primary_act slot.
6. Place the name of the slot, variable or constant defining your PostParse
method in the PostParse slot.
7. Place in the signature slot an array of the names of all action and target
templates required to complete this task.
8. Place an array of symbols in the preConditions slot that specifies the names
of slots the Assistant must create to hold frames built from the templates
specified in the signature array. The preConditions and signature
arrays must have the same number of elements. Furthermore, the symbols in the
preConditions array must appear in the same ordinal position as their
counterparts in the signature array; that is, the first element of the

[p. 18-19]
preConditions array is related to the first element of the signature array,
the second element of the preConditions array is related to the second
element of the signature array, and so on. For more information, see the
section “The Signature and PreConditions Slots” (page 18-10).
9. Place the value nil in the score slot. This slot is used internally by the Assistant.
Sample Task Template 18
The following code fragment is an example of a task template. This template might
be used to implement an action in a home banking application:
payTemplate := {
value: "Pay Template", // name of this template
isa: 'task_template, // must use this value
primary_act: myPayAction, // primary action
PostParse: func () begin … end, // PostParse method
// required templates
signature: [myPayAction, myWho, myAmount, myWhen],
// slots to create as required templates are matched
preConditions: ['action, 'name, 'amount, 'when],
score: nil // for internal use
}
Registering and Unregistering the Task Template 18
To register your task template, call the RegTaskTemplate function from your
application part’s InstallScript function. When the task template is registered
successfully, the value returned by RegTaskTemplate is a reference to the task
frame. You need to save a reference to the value returned by this function, because
you’ll need that value later to unregister the task template. If RegTaskTemplate
returns nil, the template was not registered successfully.
To unregister your task template, call the UnRegTaskTemplate function, passing
as its argument the result that was returned by RegTaskTemplate when you first
registered the task template. It is recommended that you call the
UnRegTaskTemplate function from your application part’s RemoveScript
method.
Displaying Online Help From the Assistant 18
Application help takes the form of a help book created with Newton Book Maker.
You need to take the following steps to open a help book from the Assistant:
1. In your application’s base view, define a viewHelpTopic slot. The value of
this slot is a string that is the name of a topic in the help book to be opened.

[p. 18-20]
2. Define an action template for opening the appropriate help book. The global
functions ShowManual and OpenHelpTo open the system-supplied help
book. The OpenHelpBook and OpenHelpBookTo functions open a help book
that you supply. The ShowManual function is described in “Utility Functions”
(page 26-1). All of these functions are described in version 1.1 of the Newton
Book Maker User’s Guide .
3. Define a task template that holds the name of your action template as the value
of its primary_act slot.
4. Register and unregister the task template at the appropriate times.
For information on defining, registering, and unregistering templates, see the
preceding section, “Making Behavior Available From the Assistant” (page 18-15).
For information on displaying online help from an information button that
your application provides, see “protoInfoButton” (page 6-10) in Newton
Programmer’s Reference.
Routing Items From the Assistant 18
When routing an item from the Assistant—for example, when filing, faxing,
printing, or mailing the item—the Assistant sends a GetTargetInfo message to
your application. The root view supplies a default GetTargetInfo method that
returns information such as the item to be routed and the view that is able to
manipulate it. This method relies on target and targetView slots supplied by
your application’s base view. You can define your own GetTargetInfo method
if you need to supply different target information. For more information, see
“Specifying the Target” (page 15-13). For detailed information on supporting
routing in your application, see “Routing Interface” (page 21-1).
Normally the GetTargetInfo message is sent to the application’s base view;
however, such behavior may not be appropriate for applications having more than
one view with user data. For example, the built-in Notepad application can display
multiple active Notes.
To specify that the GetTargetInfo message be sent to a view other than your
application base view, your application’s base view must provide a
GetActiveView method that returns the view to which the GetTargetInfo
message is sent. The GetTargetInfo message is sent to the view specified by
the return result of the GetActiveView method.

[p. 18-21]
Summary 18
Data Structures 18
Task Frame 18
// Returned by ParseUtter function
{
// original user input phrase
origphrase: ["str1", "str2", … "strN"],
// strings that matched registered templates
phrases: ["aStr1", "aStr2", … "aStrN"],
// strings that did not match registered templates
noisewords: ["noiseStr1", "noiseStr2", … "noiseStrN"],
// Aliases to soup entries that were matched
// You must use GetMatchedEntries fn to retrieve
entries: [alias1, alias2, … aliasN],
// formatted strings returned by lexical parse, if any
value : ["lexStr1", "lexStr2", … "lexStrN"],
// method that performs primary act
PostParse : func() begin … end,
// additional slots & methods defined in task template
…}
Templates 18
Task Template 18
// defines task and provides supporting objects & methods
myTask := {
isa: 'task_template, // Required. Must use this value
// Action template that defines lexicon for this task
primary_act: myAct, // Required.
// Required. Templates used by this task
signature: [myTarget1, myAct1, … , myTargetN, myActN],
// Required. Names of slots created in the task frame
// as templates are matched
preconditions : ['mySlot1, 'mySlot2, … 'mySlotN],
// Required. Method that performs the task
PostParse: func() begin … end,

[p. 18-22]
// Optional. View template that defines task slip
taskslip : myTaskSlipView,
// internal use only - always put nil in this slot
score: nil,
// your additional slots and methods
…}
Action Template 18
// defines action words to Assistant
my_act := {
// string may be replaced in lexical parse
value: string , //Required.
// object type that this template creates
// must use this value or one descended from it
isa: 'dyna_user_action, // Required.
// Words or phrases to match with this template
lexicon: [string1, string2,…stringN],// Required.
}
Target Template 18
// defines object of an action to Assistant
my_Target := {
// string may be replaced in lexical parse
value: string , //Required.
// object type that this template creates
// must use this value or one descended from it
isa: 'dyna_user_obj, // Required.
// Words or phrases to match with this template
lexicon: [string1, string2,…stringN],// Required.
// your template can include your own slots as well
…}
Developer-Supplied Task Template 18
You must always supply a task template, which defines the application behavior
made available through the Assistant.

[p. 18-23]
System-Supplied Action Templates 18
// base your action templates on this generic action
dyna_user_action:= {
// this template has no lexicon
…}
// Action template for dialing the telephone
call_act:= {
// Words or phrases to match with this template
// lexicon: ["call", "phone", "ring","dial"],
…}
// Action template for using the Find service.
find_act := {
lexicon :["find", "locate", "search for", "look for"],
…}
//Action template for faxing the target data item
fax_act:= {
lexicon: ["fax"],
…}
//Action template for printing the target data item
print_act:= {
lexicon: ["print"],
…}
// Action template for displaying the About box
about_act := {
lexicon: ["about newton"],
…}
// Action template for retrieving time values
// from the Time Zones application
time_act := {
lexicon: ["time", "time in","the time in",
"what time is it", "what time is it in",
"the time in", "what time",
"what is the time", "what is the time in"],
…}

[p. 18-24]
// Action template for creating To Do items
remind_act := {
lexicon: ["remember", "remind", "remind me",
"to do", "todo", "don't forget to",
"don't let me forget to"],
…}
// Action template for sending electronic mail
mail_act := {
lexicon: ["mail", "send", "email"],
…}
// Action template for scheduling meetings
// and events in the Dates application
schedule_act := {
lexicon: ["schedule"],
…}
// Action template for scheduling meetings
// and events in the Dates application
meet_act := {
lexicon: ["meet", "meet me", "see", "talk to"],
…}
// Action template for scheduling meals in Dates app
meal_act := {…}
Meals 18
// Action template for scheduling breakfast in Dates app
breakfast_act := {
isa: 'meal_act,
usualTime:"7:00 am",
lexicon: ["breakfast"],
…}
// Action template for scheduling brunch in Dates app
brunch_act := {
isa: 'meal_act,
usualTime:"10:00 am",
lexicon: ["brunch"],
…}

[p. 18-25]
// Action template for scheduling lunch in Dates app
lunch_act := {
isa: 'meal_act,
usualTime:"12:00 pm",
lexicon: ["lunch"],
…}
// Action template for scheduling dinner in Dates app
dinner_act := {
isa: 'meal_act,
usualTime:"7:00 pm",
lexicon: ["dinner"],
…}
Special Events 18
birthday := {
isa: 'special_event_act,
Lexicon: ["birthday","bday","b-day"],
…}
anniversary := {
isa: 'special_event_act,
Lexicon: ["anniversary"],
…}
holiday := {
isa: 'special_event_act,
Lexicon: ["holiday"],
…}
Developer-Supplied Action Templates 18
You must supply the action template specified by the value of your task template’s
primary_act slot.
You must supply any additional templates specified by the signature slot of the
task template.

[p. 18-26]
System-Supplied Target Templates 18
Places 18
// list of system-supplied where_obj target templates
// system uses lexical dictionaries to match these
// templates so they do not provide lexicons
address, city, region, country, postal_code,
phone,parsed_phone, phone_tag, faxPhone, homePhone,
workPhone, carPhone, mobilePhone, beeper, places, company,
city, county, state, country, town, province
Times 18
// list of system supplied when_obj frames
// system uses lexical dictionaries to match these
// templates so they do not provide lexicons
time, date
User Objects 18
// System supplied generic target template has no lexicon
// your target templates must be based on this template
dyna_user_obj:= {
isa: 'user_obj
…}
// System supplied generic person template has no lexicon
// do not base your target templates on this template
who_obj:= {
isa: 'user_obj
…}
// System supplied generic object template has no lexicon
// do not base your target templates on this template
what_obj:= {
isa: 'user_obj
…}
// System supplied generic place template has no lexicon
// do not base your target templates on this template
where_obj:= {
isa: 'user_obj
…}

[p. 18-27]
People 18
person := { // generic person template
isa: 'who_obj,
value: nil // system use only
…}
title := { // "owner", "manager", and so on
isa: 'who_obj,
…}
affiliate:= { // "friend", "brother", "sister", and so on
isa: 'person,
…}
group := { // "Engineering", "Marketing", and so on
isa: 'person,
…}
custom := { // customized 'person template
isa: 'person,
…}
Miscellaneous 18
salutationPrefix := {
ISA: 'parser_obj,
Lexicon: ["dear", "to", "attention", "attn",
"attn." , "hey"],
…}
Developer-Supplied Target Templates 18
You must supply any target template your task template requires that is not
supplied by the system. Required target templates are specified by the task
template’s signature slot.
Assistant Functions and Methods 18
ParseUtter(inputString) // matches input to templates
tmpltRef := RegTaskTemplate(myTemplt)//register w/ Assistant
UnRegTaskTemplate(tmpltRef) // unregister task template
GetMatchedEntries(which, entries) // returns array of aliases

[p. 18-28]
Developer-Supplied Functions and Methods 18
taskFrame:PostParse() // called after input is parsed
Application Base View Slots 18
viewHelpTopic // topic in help book
