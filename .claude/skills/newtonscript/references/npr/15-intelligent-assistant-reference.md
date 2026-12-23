# Newton Programmer's Reference 2.0, Chapter 15: Intelligent Assistant Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 15-1]
This chapter describes slots, frames, templates, functions, and methods used
        by the Assistant.

Data Structures
        This section describes templates (action templates, task templates, and target
        templates) used by the Intelligent Assistant, including system-supplied
        templates for implementing Assistant support in your own application. This
        section also describes the task frame that the Assistant creates by matching
        user input strings to registered templates.

        Task Frame
        This frame, which is returned by the ParseUtter function, contains the
        following slots, as well as any created by your PostParse method:

[p. 15-2]
Slot descriptions
origPhrase              Holds the original user input phrase as an array of
                        strings. Each element of this array is a single word from
                        the user input phrase, and the words appear in the
                        array in the order in which they appeared in the user
                        input phrase.
phrases                 A simple array of strings derived from the inputString
                        string. Each element of this array is a string that
                        matches a template currently registered with the
                        Assistant. These elements may be phrases themselves;
                        under certain conditions, for example, the full name of
                        the fax recipient ("Bob Dobbs") may be stored as a single
                        element in this array. For more information, see “The
                        Phrases Slot” (page 18-11) in Newton Programmer’s Guide.
noiseWords              An array of strings derived from the inputString string.
                        Each element of this array is a string that did not match
                        any template currently registered with the Assistant.
                        Because the parser breaks unmatched phrases on word
                        delimiters such as spaces, tabs, and return characters,
                        the elements of this array are always single words.
entries                 Aliases to soup entries that were matched. Your
                        PostParse method can use these aliases to retrieve
                        matched soup entries instead of querying for them. Do
                        not access this slot directly; instead, use the
                        GetMatchedEntries function to retrieve these entries.
                        For more information about entry aliases, see
value                   An optional slot that holds formatted strings such as
                        phone numbers, currency values, and dates. The
                        Assistant typically uses the value slot to return the
                        results of a parse conducted using a lexical dictionary.
                        Your PostParse method can use the value slot for
                        this purpose as well. An example describing the use of

[p. 15-3]
the value slot appears in “The Value Slot” (page 18-12)
                        in Newton Programmer’s Guide.
PostParse               Your task template supplies this method.

Action Template
The action template defines to the Assistant a frame representing a single
action such as to call, pay, or remind. The completion of a complex task may
require the use of several action templates, each defining a discrete task that
is completed as part of the primary task. The action template also stores a list
of words or phrases, called the lexicon, that the Assistant uses to match this
template with words or phrases from user input.
The Assistant provides several predefined action templates. They are
summarized in “System-Supplied Action Templates” (page 15-4). You use the
system-supplied dyna_user_action template to define new actions to the
Assistant.
Your action template must provide the following required slots:
value                   The Assistant uses this slot only when using a lexical
                        dictionary to parse a special-format string such as a
                        phone number. You can use this slot to hold a comment
                        string that indicates the name of this template.
isa                     The value of this slot identifies the object type of the
                        frame created from this template. You must store a
                        symbol in this slot that identifies this template as being
                        an action that you defined (as opposed to one defined
                        by the system). The symbol 'dyna_user_action is
                        acceptable, as would be the symbol for any template
                        derived from a template having the value
                        'dyna_user_action in its isa slot. For more
                        information, see “Defining Your Own Frame Types to
                        the Assistant” (page 18-16) in Newton Programmer’s
                        Guide.

[p. 15-4]
lexicon                 This slot holds an array of one or more words or
                        phrases to match with this template. The Assist slip
                        displays the first value in this array as an item in the
                        Please pop-up menu when this template is matched as
                        the primary action.

System-Supplied Action Templates
This section describes the system-supplied action templates, which are the
templates at the top level of the action template hierarchy.
dyna_user_action
               Generic action template having no lexicon. All your
               action templates must descend from this template to
               enable the Assistant to resolve verb matching conflicts.
call_act                Action template for using the built-in Call application.
                        This template’s lexicon includes the strings "call",
                        "phone", "ring", and "dial".
find_act                Action template for invoking the Find service. This
                        template’s lexicon includes the strings "find",
                        "locate", "search for", and "look for".
fax_act                 Action template for faxing the target data item. This
                        template’s lexicon includes the string "fax".
print_act               Action template for printing the target data item. This
                        template’s lexicon includes the string "print".
about_act               Action template for displaying the About box. This
                        template’s lexicon includes the string "about
                        newton".
time_act                Action template for retrieving time values from the
                        Time Zones application. This template’s lexicon
                        includes the strings "time", "time in", "the
                        time in", "what time is it", "what time is
                        it in", "the time in", "what time", "what is
                        the time", and "what is the time in".

[p. 15-5]
remind_act              Action template for creating To Do items. This
                        template’s lexicon includes the strings "remember",
                        "remind", "remind me", "to do", "todo",
                        "don't forget to", and "don't let me
                        forget to".
mail_act                Action template for sending electronic mail. This
                        template’s lexicon includes the strings "mail",
                        "send", and "email".
schedule_act            Action template for scheduling meetings and events in
                        the Dates application. This template’s lexicon includes
                        the string "schedule".
meet_act                Action template for scheduling meetings and events in
                        the Dates application. This template is based on the
                        schedule_act template. Its lexicon includes the
                        strings "meet", "meet me", "see", and "talk to".
meal_act                Action template for scheduling meals in the Dates
                        application. Because meals are considered meetings
                        (events with a beginning and ending time), this
                        template is based on the schedule_act template.

Meals
These system-supplied action templates are used to schedule meals in the
built-in Dates application. All of these templates provide a string (such as
"breakfast") that is used as the default title of the meeting. These templates
also define a usualTime slot that provides a default value for the starting
time of the meal. These templates are based on the meal_act template.
breakfast_act           Action template for scheduling breakfast in the Dates
                        application. Its lexicon includes the string
                        "breakfast". The default starting time for this
                        meeting is 7:00 A.M.
brunch_act              Action template for scheduling brunch in the Dates
                        application. Its lexicon includes the string "brunch".
                        The default starting time for this meeting is 10:00 A.M.

[p. 15-6]
lunch_act               Action template for scheduling lunch in the Dates
                        application. Its lexicon includes the string "lunch".
                        The default starting time for this meeting is 12:00 P.M.
                        (noon).
dinner_act              Action template for scheduling dinner in the Dates
                        application. Its lexicon includes the string "dinner".
                        The default starting time for this meeting is 7:00 P.M.

Special Events
This section describes templates that define special_event_act frames.
These action frames define methods used to schedule events in the Dates
application. With the exception of the holiday template, all these action
frames schedule events that recur annually on a specified date. The event
that the holiday template schedules does not repeat because holidays do not
necessarily fall on the same date each year. The special_event_act
template is derived from the schedule_act template.
birthday                Action template for scheduling an annual repeating
                        birthday event in the Dates application and adding this
                        information to an appropriate Names soup entry if one
                        exists. Its lexicon includes the strings "birthday",
                        "bday", and "b-day".
anniversary             Action template for scheduling an annual repeating
                        anniversary event in the Dates application and adding
                        this information to an appropriate Names soup entry if
                        one exists. Its lexicon includes the string
                        "anniversary".
holiday                 Action template for scheduling a non repeating holiday
                        event in the Dates application. Its lexicon includes the
                        string "holiday".

Developer-Supplied Action Templates
You must supply the action template specified by the value of your task
template’s primary_act slot.

[p. 15-7]
You must also supply any additional action templates specified by the
signature slot of the task template.

Target Template
The target template defines a frame that represents to the Assistant the target
of an action; targets are generally people, places, or things. The target
template also stores a list of words or phrases, called the lexicon, that the
Assistant uses to match the template with words or phrases from user input.
The Assistant provides several predefined target templates. They are
summarized in “System-Supplied Target Templates” (page 15-8). You need to
use the dyna_user_obj template to define new targets to the Assistant.
Your target template must provide the following required slots:
value                   Currently unused, but required for compatibility with
                        future versions of the Assistant. You can put a comment
                        string indicating the name of the template in this slot.
isa                     The value of this slot identifies the object type of the
                        frame created from this template. You must store a
                        symbol in this slot that identifies this template as a
                        target that you defined (as opposed to one defined by
                        the system). The symbol 'dyna_user_obj is
                        acceptable, as is the symbol for any template derived
                        from a template having the value 'dyna_user_obj in
                        its isa slot. For more information, see “Defining Your
                        Own Frame Types to the Assistant” (page 18-16) in
                        Newton Programmer’s Guide.
lexicon                 Required unless your template is derived from a
                        system-supplied template, in which case your template
                        can use the system-supplied lexicon. This slot holds an
                        array of one or more words or phrases to match with
                        this template.

[p. 15-8]
System-Supplied Target Templates
The Assistant provides the predefined target templates described in this
section. You use the dyna_user_obj template to define new targets to the
Assistant.

Places
The following system-supplied templates define where_obj templates:
address, city, region, country, postal_code, phone,
parsed_phone, phone_tag, faxPhone, homePhone, workPhone,
carPhone, mobilePhone, beeper, places, company, city,
county, state, country, town, and province
No lexicons are associated with these templates because the Assistant uses
lexical dictionaries to match them. The where_obj template is derived from
the user_obj template.
Note that in addition to the items you would expect to be treated as places
(such as postal codes and the names of cities, states, and provinces), the
Assistant treats phone numbers as places.

Times
The templates described here define when_obj frames. The when_obj
template is derived from the parsed_number template.

time, date

User Object Template
The system-supplied user object template provides the basis for the
Assistant’s conflict resolution mechanism. This section describes
system-supplied templates for persons, groups, titles, and custom targets, all
of which are based on the user object template. You must use the
dyna_user_obj template to define new targets to the Assistant.
For more information, see “Resolving Template-Matching Conflicts”
(page 18-13) in Newton Programmer’s Guide.

[p. 15-9]
dyna_user_obj           Generic target template having no lexicon. All of your
                        target templates must descend from this template to
                        enable the Assistant to resolve conflicts. This template is
                        derived from the system-supplied user object template.
who_obj                 Abstract target template having no lexicon, descended
                        from the system-supplied user object template. Do not
                        base your templates on the who_obj template. Instead,
                        base your target templates on the dyna_user_obj
                        template.
what_obj                Abstract target template having no lexicon, descended
                        from the system-supplied user object template. Do not
                        base your templates on the what_obj template. Instead
                        base your target templates on the dyna_user_obj
                        template.
where_obj               Abstract target template having no lexicon, descended
                        from the system-supplied user object template. Do not
                        base your templates on the where_obj template.
                        Instead, base your target templates on the
                        dyna_user_obj template.

People
The system-supplied person template defines a who_obj frame. The
title, affiliate, custom, and group templates are based on the
person template. These templates have no lexicons associated with them
because they are the equivalent of abstract classes—you do not instantiate
frames based on these templates but derive your own templates from them
or use system-supplied templates derived from them.
person                  Target template for frames representing an individual
                        person. You can base your own templates representing
                        individual persons on this template.
title                   Target template for frames representing the title of an
                        individual person, such as "Manager", "Owner", and
                        so on. You can base your own templates representing
                        titles of individual persons on this template.

[p. 15-10]
affiliate               Target template for frames representing a person
                        affiliated with an individual, such as a friend,
                        co-worker, and so on. You can use this template to
                        create your own templates representing affiliated
                        persons.
group                   Target template for frames representing groups of
                        people, such as "writers", "engineers", and so on.
                        You can base your own templates representing groups
                        of people on this template.
custom                  Target template for frames representing customized
                        categories of persons, such as those taller than a
                        specified height. You can base your own customized
                        categories of individual persons on this template.

Miscellaneous Templates
This section describes the salutationPrefix template, which is derived
from the system-supplied parser_obj template.
salutationPrefix
               Action template for creating parser_obj frames.
               These frames are used to assign meaning to words that
               would normally be parsed as noise words. This
               template’s lexicon includes the strings "dear", "to",
               "attention", "attn", "attn.", and "hey".

Developer-Supplied Target Templates
You must supply any required target template not supplied by the system.
Required target templates are specified by the task template’s signature
slot.

[p. 15-11]
Task Template
The task template defines an application behavior to the Assistant. A
behavior consists of an action, such as "call", "pay", or "remind", that is
generally directed at a target, such as "Bob" or "Apple". An action and its
target are defined by an action template and a target template, respectively.
All task templates must define the following required slots:

Slot descriptions
isa                     This slot identifies the object type of the frame created
                        from this template. Task templates must store only the
                        value 'task_template in this slot. You cannot use the
                        symbol for another template derived from this one
                        instead.
primary_act             This slot stores the name of the action template that
                        defines an application behavior to the Assistant. The
                        action template that this slot identifies may itself require
                        the use of additional action templates and target
                        templates.
preConditions           This slot stores an array of symbols specifying the
                        names of slots that the Assistant creates to store action
                        frames and target frames. The preConditions array
                        must have the same number of elements as the
                        signature array because the Assistant uses these two
                        arrays in parallel. For more details, see “The Signature
                        and PreConditions Slots” (page 18-10) in Newton
                        Programmer’s Guide.
signature               This slot holds an array of frame types that may be
                        stored in the slots specified by the preConditions
                        array. The signature array must hold the frame type
                        of at least one action frame and zero or more target
                        frames. The signature array must have the same
                        number of elements as the preConditions array
                        because the Assistant uses these two arrays in parallel.

[p. 15-12]
For more details, see “The Signature and PreConditions
                        Slots” (page 18-10) in Newton Programmer’s Guide.
PostParse               The method to be invoked after the Assistant parses the
                        user input. Frequently, the task template’s primary
                        action is actually invoked by the PostParse method—
                        for example, if the user asks to "fax Bob" and Newton
                        cannot do so until the Assistant has retrieved Bob’s fax
                        number, the primary action of sending the fax would
                        correctly be invoked after the ParseUtter function
                        returns the task frame.
                        Another common use for the PostParse method is to
                        display a task slip view that provides the user with an
                        opportunity to confirm, modify, or dismiss the primary
                        action before it is executed.
taskslip                Optional. This slot holds a view template associated
                        with the task template. Commonly this view is a task
                        slip that displays information about the primary action
                        for confirmation or editing by the user.
score                   Used internally by the Assistant. Place the value nil in
                        this slot.

Developer-Supplied Task Template
You must always supply a task template, which defines the application
behavior made available through the Assistant.

Help Topic Slot
Your application’s base view can supply a viewHelpTopic slot that the
Assistant uses to open a help book to the appropriate topic.

viewHelpTopic: // slot specifying your app’s help topic

[p. 15-13]
Assistant Functions and Methods
        This section describes functions and methods used by the assistant. The first
        part of this section describes system-supplied functions and methods. The
        second part describes application-defined functions and methods.

        RegTaskTemplate
        RegTaskTemplate(theTemplate)
        Registers a specified task template with the Assistant.
        theTemplate             The template to register.

        UnRegTaskTemplate
        UnRegTaskTemplate(theTemplate)
        Unregisters a specified task template with the Assistant.
        theTemplate             The template to unregister.

        ParseUtter
        ParseUtter(inputString);
        This function takes the following actions and calls your PostParse method:
        ■   parses the input string passed as its argument. If this string contains more
            than 15 words, the ParseUtter function returns nil and takes no further
            action.
        ■   matches words and phrases in the input string to templates currently
            registered with the Assistant
        ■   creates action frames and target frames from the matched templates
        ■   creates a task frame based on matching an action frame to a task template
        ■   creates slots holding action frames and target frames in the task frame

[p. 15-14]
■   as necessary, creates the origPhrase, phrases, noiseWords, entries,
    and value slots in the task frame
See “Programmer’s Overview” (page 18-5) in Newton Programmer’s Guide for
a detailed description of these tasks.
inputString             The string this function attempts to match with
                        registered templates.

GetMatchedEntries
GetMatchedEntries(which, entries);
Returns an array of entry aliases to soup entries that were matched by the
Assistant.
which                   Symbol specifying a subset of entries to return.
                        Acceptable values are any of the 'person, 'places, or
                        'allEntries symbols.
entries                 The entries slot from the result frame returned by the
                        Assistant.
Typically you would call this function from your PostParse method,
passing to it the entries slot of the result frame as in the following code
fragment.

// self is the task frame
local candidates := GetMatchedEntries('allEntries,
                                          self.entries);

Developer-Supplied Assistant Functions and Methods 15
This section describes functions, methods, and templates that you must
supply.

[p. 15-15]
PostParse
taskFrame:PostParse();
Your PostParse method must do anything necessary to perform the action
specified by the frame in the primary_act slot of taskFrame, such as
handling error conditions, extracting further information from the result
frame returned by the ParseUtter function or displaying a task slip to the
user. The Assistant calls your PostParse function after matching all the
templates specified by the task template.
taskFrame               The frame created by the Assistant from the task
                        template.
