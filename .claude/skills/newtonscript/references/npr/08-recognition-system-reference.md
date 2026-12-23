# Newton Programmer's Reference 2.0, Chapter 8: Recognition System Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 8-1]
This chapter describes in detail the constants, data structures, objects,
        methods, and global functions you can use to work with the recognition
        system.

Recognition System Data Structures
        This section describes constants and data structures that you can use when
        working with the recognition system, including system-wide settings, view
        flags that control recognition behavior, system-supplied dictionaries, stroke
        bundles, word units, gesture units, shape units, point arrays, recConfig
        frames, rcBaseInfo frames, and rcGridInfo frames.

[p. 8-2]
System-Wide Settings
You can use the following slots in the system’s user configuration data to
■   specify the use of a particular recognizer.
■   enable and disable the system’s ability to modify its handwriting model.
■   enable and disable the automatic addition of words to the user dictionary
    and the auto-add dictionary.
Note that the values of most of these slots are set by the user in various
preferences slips. Others are set by a recToggle view associated with the
view performing recognition. Generally, you should not change the values of
these slots.
To access slots in the system’s user configuration data, use the
GetUserConfig and SetUserConfig functions, as described in Newton
Programmer’s Guide Chapter 19, “Built-in Applications and System Data.”
After setting the values of recognition-related slots in the system’s user
configuration data, you must call the ReadCursiveOptions function to
cause the recognition system to use the new settings.

Slot descriptions
letterSetSelection
               Sets the text recognizer currently in use. This value may
               be either of the constants kStandardCharSetInfo
               (cursive recognizer) or kUCBlockCharSetInfo
               (printed recognizer). Although the recognizers built into
               Newton platforms through version 2.0 of system
               software support these values, other recognizers are not
               guaranteed to support them. You cannot set this value
               from your view’s recConfig frame. This value is set
               by the user; for more information, see “User Preferences
               for Recognition” (page 9-14) in Newton Programmer’s
               Guide.

[p. 8-3]
learningEnabledOption
               The default value true specifies that the system records
               learning data as the user corrects misrecognized words.
               Conversely, the value nil specifies that correcting
               misrecognized words does not modify the
               system-defined handwriting model. Because the printed
               recognizer does not record learning data, it ignores this
               value. For more information, see the description of this
               slot in “protoRecConfig” beginning on page 8-36; see
               also “User Preferences for Recognition” (page 9-14) in
               Newton Programmer’s Guide.
letterSpaceCursiveOption
               The value of this slot affects the amount of space
               required to consider sets of strokes as belonging to
               separate letters or words. This value may be set by the
               user from the Handwriting Recognition preferences slip,
               or it may be set programmatically in a recConfig
               frame. For more information, see the description of this
               slot in “protoRecConfig” beginning on page 8-36; see
               also “User Preferences for Recognition” (page 9-14) in
               Newton Programmer’s Guide.
timeoutCursiveOption
               This value affects the amount of time a recognizer waits
               from the completion of a stroke for subsequent strokes
               that might belong to the same word, shape, or graphic.
               For more information, see the description of this slot in
               “protoRecConfig” beginning on page 8-36; see also
               “User Preferences for Recognition” (page 9-14) in
               Newton Programmer’s Guide.
speedCursiveOption
               The amount of time the cursive recognizer spends
               recognizing input. Not all recognizers use this value; for
               more information, see the description of this slot

[p. 8-4]
beginning on page 8-39. See also “User Preferences for
                     Recognition” (page 9-14) in Newton Programmer’s Guide.
letterInFieldsOption
               The value true specifies that, in addition to providing
               recognition behaviors specified by other settings,
               recognizers able to do so provide letter-by-letter
               recognition in protoLabelInputLine views. The
               value nil causes some recognizers to return only words
               appearing in the set of dictionaries available to the
               recognizer. On 2.0-based Newton systems, the cursive
               recognizer respects the letterInFieldsOption
               value; on the other hand, the printed recognizer always
               provides letter-by-letter recognition regardless of the
               value of this slot. The user can set this slot to true by
               selecting the “Letter-by-letter in fields” checkbox in the
               Handwriting Settings preferences slip. For more
               information, see “User Preferences for Recognition”
               (page 9-14) in Newton Programmer’s Guide.
lettersCursiveOption
               The default value true specifies that, in addition to
               providing recognition behaviors specified by other
               settings, recognizers able to do so provide
               letter-by-letter recognition in clEditView views. The
               value nil causes some recognizers to return only words
               appearing in the set of dictionaries available to the
               recognizer. On 2.0-based systems, the cursive recognizer
               respects the value of the lettersCursiveOption
               slot; on the other hand, the printed recognizer always
               provides letter-by-letter recognition regardless of the
               value of this slot. The user can set this slot to true by
               selecting the “Letter-by-letter in notes” checkbox in the
               Handwriting Settings preferences slip. For more
               information, see “User Preferences for Recognition”
               (page 9-14) in Newton Programmer’s Guide.

[p. 8-5]
doAutoAdd            The default value true specifies that new words are
                     added to the user dictionary and the auto-add
                     dictionary automatically. The value nil specifies that
                     words are not added to these dictionaries automatically.
                     For more information, see “Disabling the Auto-Add
                     Mechanism” (page 10-35) in Newton Programmer’s Guide.
doTextRecognition
               The value true enables word recognition. The system
               sets the value of this slot to true when the user selects
               the Text item from the protoRecToggle view. For
               more information, see “User Preferences for
               Recognition” (page 9-14) in Newton Programmer’s Guide
               and “Using RecConfig Frames to Enable Recognizers”
               (page 10-10) in Newton Programmer’s Guide.
doShapeRecognition
               The value true enables shape recognition. The system
               sets the value of this slot to true when the user selects
               the Shapes item from the protoRecToggle view. For
               more information, see “User Preferences for
               Recognition” (page 9-14) in Newton Programmer’s Guide
               and “Using RecConfig Frames to Enable Recognizers”
               (page 10-10) in Newton Programmer’s Guide.
doInkWordRecognition
               The value true causes the recognizer to convert strokes
               to ink text rather than sketch ink. Ink text may also be
               returned to a view when the text recognizer is enabled
               but cannot recognize the input successfully or when text
               and shape recognition is disabled. The system sets the
               value of this slot to true when the user selects the Ink
               Text item from the protoRecToggle view. For more
               information, see “User Preferences for Recognition”
               (page 9-14) in Newton Programmer’s Guide and “Using
               RecConfig Frames to Enable Recognizers” (page 10-10)
               in Newton Programmer’s Guide.

[p. 8-6]
View Flags for Recognition
This section describes flags that enable the recognizers and dictionaries used
by views for recognition. The system also provides flags that specify aspects
of the view’s appearance and drawing behavior; for information about these
additional view flags, see Chapter 2, “Views Reference.”
Note that the specific set of dictionaries enabled by a particular flag can vary
according to the user’s current location as specified in the built in Time
Zones application. The set of dictionaries used by a particular view is
specified by a combination of the default settings, the locale specified in user
preferences, and the set of view flags specified for the view. For more
information about locales, see “How Locale Affects Recognition” (page 20-2)
in Newton Programmer’s Guide.
Multiple view flags may be combined to provide a view with a particular set
of attributes; however, every option may not be available in every kind of
view. For example, a view of the clView class can accept clicks (taps) but
can’t recognize words unless you supply code that provides this behavior.
The flags described here may be specified in the viewFlags slot of the view
performing recognition or in the inputMask slot of the view’s recConfig
frame. For information on using the viewFlags slot, see “Enabling
Recognizers” (page 9-8) in Newton Programmer’s Guide. For information on
using the inputMask slot, see the following sections in Newton Programmer’s
Guide: “Creating a recConfig Frame”(page 10-9) and “Creating Single-Letter
Input Views”(page 10-15).

Note
Although the Newton Toolkit user interface distinguishes
between entry flags and view flags, this chapter refers to all
such flags as view flags. For more information, see
“Flag-Naming Conventions” (page 9-19) in Newton
Programmer’s Guide. ◆
Table 8-1 summarizes the view flags that enable text recognition using
enumerated dictionaries (including custom dictionaries).

[p. 8-7]
Table 8-1        View flags for text recognition using enumerated
                             dictionaries

Constant                    Value             Description
vCharsAllowed               1 << 12           Enables the default text recognizer and the
                            or                default dictionary set. The default text
                            0x01000           recognizer is specified as a system-wide setting
                                              by the user from within the Handwriting
                                              Recognition preferences slip. The default
                                              dictionary set for a particular view is defined
                                              according to the view class or system prototype
                                              from which it is derived, its set of view flags,
                                              and the current locale. Setting this flag enables
                                              dictionaries for common words, proper names,
                                              and the review dictionary (which contains the
                                              user, auto-add, and expand dictionaries). For
                                              more information, see “How Locale Affects
                                              Recognition” in Chapter 15, “Localizing
                                              Newton Applications.”
vLettersAllowed             1 << 14           Enables letter-by-letter text recognition. Set this
                            or                flag for views that may need to recognize
                            0x04000           words not present in the currently available set
                                              of dictionaries. Setting this flag enables the
                                              default text recognizer; if that recognizer is the
                                              cursive recognizer, it is enabled in
                                              letter-by-letter mode, which allows it to
                                              recognize combinations of letters that are not
                                              dictionary items. (Note that the printed
                                              recognizer can always recognize words that are
                                              not present in dictionaries.) For example, the
                                              cursive recognizer can return nonword
                                              combinations of characters such as “xyz” when
                                              the vLettersAllowed flag is set. Take care to
                                              use this flag only when necessary, as it can slow
                                              the performance of the cursive recognizer and
                                              make it less reliable.

[p. 8-8]
Table 8-1        View flags for text recognition using enumerated
                              dictionaries (continued)

Constant                     Value             Description
vAddressField                1 << 21           Enables recognizers and dictionaries suitable
                             or                for the input of address data in the current
                             0x0200000         locale. It is not necessary to set the
                                               vPunctuationAllowed or
                                               vNumbersAllowed flags in conjunction with
                                               this flag. The set of dictionaries this flag enables
                                               is suitable for recognizing numbers,
                                               punctuation, abbreviations, common words,
                                               and proper nouns. Words found in proper
                                               noun dictionaries are in most cases capitalized
                                               before they are returned to the view for
                                               display; thus, you need not set the
                                               vCapsRequired flag in conjunction with the
                                               vAddressField flag. At your discretion, you
                                               can set the vCapsRequired flag to force the
                                               capitalization of recognized words before they
                                               are returned to the view.
vNumbersAllowed              1 << 13           Enables the recognition of numeric characters,
                             or                monetary values (for example, $12.25), decimal
                             0x02000           points, and signs (+ or –). To recognize integer
                                               values only, set the vCustomDictionaries
                                               flag instead of setting the vNumbersAllowed
                                               flag and place only the kNumbersDict
                                               constant in the dictionaries slot of the view
                                               or its recConfig frame.
vNameField                   1 << 22           Enables text recognition optimized for name
                             or                data. This flag is usually combined with the
                             0x0400000         vCapsRequired flag. This flag does not
                                               provide access to or control of the Names
                                               application or the Names soup.

[p. 8-9]
Table 8-1        View flags for text recognition using enumerated
                             dictionaries (continued)

Constant                    Value             Description
vCustomDictionarie          1 << 24           Enables text recognition using dictionaries
s                           or                specified by values in the view’s
                            0x01000000        dictionaries slot. This flag is used for views
                                              that accept custom data such as company
                                              names, plant species, and so on. When this flag
                                              is set, the view’s template or recConfig frame
                                              must provide a dictionaries slot that
                                              contains a single dictionary identifier or an
                                              array of dictionary identifiers. These identifiers
                                              may refer to custom dictionaries you provide
                                              or to built-in dictionaries that the system
                                              provides. You need not set the
                                              vCharsAllowed flag with the
                                              vCustomDictionaries flag unless the view
                                              needs to use the system-supplied dictionaries
                                              that the vCharsAllowed flag enables.
vPunctuationAllowe          1 << 15           Enables recognition of punctuation marks by
d                           or                the cursive recognizer. (The printed recognizer
                            0x08000           always recognizes punctuation marks in any
                                              position in input strings, regardless of the
                                              setting of the vPunctuationAllowed flag.)
                                              This flag enables recognition of the following
                                              marks preceding a word: single quotation
                                              mark, double quotation mark, left parenthesis,
                                              and hyphen. This flag also enables the
                                              recognition of the following marks at the end of
                                              a word: single quotation mark, double
                                              quotation mark, right parenthesis, hyphen,
                                              period, comma, exclamation point, question
                                              mark, colon, and semicolon.

[p. 8-10]
Table 8-1        View flags for text recognition using enumerated
                               dictionaries (continued)

Constant                      Value              Description
vCapsRequired                 1 << 23            Forces capitalization of the first character of
                              or                 each recognized word before it is returned to
                              0x0800000          the view. Setting this flag reduces the view’s
                                                 ability to accept uncapitalized input. Views that
                                                 do not set this flag capitalize words according
                                                 to the size of the first letter in the word and the
                                                 capitalization requirement specified by the
                                                 dictionary used to recognize the word, if any.

              Table 8-2 describes view flags that enable text recognition using
              system-supplied lexical dictionaries.

              Table 8-2        View flags for text recognition using lexical dictionaries

Constant             Value               Description
vNumbersAllowe       1 << 13             Enables recognition of numbers, monetary values (for
d                    or                  example, $12.25), decimal points, and mathematical
                     0x02000             signs (+ and –).
vPhoneField          1 << 18             Enables recognition of phone numbers. Note that the
                     or                  set of lexical dictionaries enabled by this flag varies
                     0x040000            with the text recognizer currently in use. Most
                                         notably, views for which this flag is set can recognize
                                         phone numbers with intermixed alphabetic characters
                                         (for example, “1-800-NOOTOON”) when the printed
                                         recognizer is enabled, but not when the cursive
                                         recognizer is enabled.
vDateField           1 << 19             Enables recognition of date formats (such as “March
                     or                  3-95”), names of months, and names of days.
                     0x080000
vTimeField           1 << 20             Enables recognition of times.
                     or
                     0x0100000

[p. 8-11]
Note
            The lexical dictionaries enabled by a particular flag can vary
            according to the user’s current location as specified in the
            built in Time Zones application. For more information, see
            “How Locale Affects Recognition” (page 20-2) in Newton
            Programmer’s Guide. ◆
            Table 8-3 describes view flags that control the nontextual aspects of
            recognition system behavior.

            Table 8-3        Nontext view flags

Constant                    Value             Description
vNothingAllowed             0x00000000        The view accepts no handwritten or keyboard
                            or                input. The NTK view editor does not provide a
                            0x0000            checkbox to set this flag, as it is equivalent to
                                              turning off all of the other flags.
vAnythingAllowed            65535 << 9        Set this flag only for views derived from the
                            or                clEditView class. This flag is actually a mask
                            0x01FFFE00        that turns on all recognizers, theoretically
                                              allowing the view to accept any kind of input;
                                              however, the recognition that the view actually
                                              performs at run time is controlled by a
                                              combination of user preferences settings,
                                              recToggle settings, and recConfig settings.
                                              You must be certain that the recToggle view
                                              is visible when you use this flag, because it
                                              allows the creation of a state in which nothing
                                              is recognized. That is, if recognition is turned
                                              off and the recToggle view is not displayed,
                                              the user cannot enable recognition in the view.
                                              Note that you’ll obtain faster and more accurate
                                              recognition using the correct set of individual
                                              flags for the types of data that your view
                                              accepts. To control specific recognizers, you
                                              must use a combination of the other view flags
                                              that the system provides.

[p. 8-12]
Table 8-3        Nontext view flags (continued)

Constant                     Value             Description
vClickable                   1 << 9            The system sends the ViewClickScript
                             or                message to the view once for each pen tap that
                             0x0200            occurs within the view. The unit passed as the
                                               argument to the ViewClickScript method is
                                               valid only during the recognition process—that
                                               is, while the various recognition-related scripts
                                               are being called. Do not attempt to save units
                                               for later use.
                                               You must set the vClickable flag for any
                                               view that is to accept pen input; no taps or
                                               strokes are passed to the view when this flag is
                                               not set. Views that handle taps explicitly (such
                                               as buttons) or that track the pen themselves can
                                               set this flag and use the ViewClickScript
                                               method to implement their handling of pen
                                               input. This method can track the position of the
                                               pen by calling the GetPoint function. For
                                               more information, see “GetPoint” on page 8-79.
                                               Electronic ink is turned on or off depending on
                                               the vClickable flag’s interaction with the
                                               ViewClickScript method and the settings of
                                               view flags for views in the _parent chain. If
                                               vClickable is the only view flag set for the
                                               view, inking is turned off automatically.
                                               However, if vClickable is not set for the
                                               view, any of its parent views may handle clicks
                                               or draw ink. For more information, see “Taps
                                               and Overlapping Views” (page 9-24) in Newton
                                               Programmer’s Guide.
                                               Ink is turned on in views having a
                                               ViewClickScript method. To turn off
                                               inking, the ViewClickScript method can
                                               call either of the global functions InkOff or
                                               InkOffUnHobbled. Note that the
                                               TrackHilite and TrackButton methods
                                               also disable inking.

[p. 8-13]
Table 8-3        Nontext view flags (continued)

Constant                    Value             Description
vStrokesAllowed             1 << 10           The view accepts strokes and is sent the
                            or                ViewStrokeScript message at the end of
                            0x0400            each stroke.
                                              Note that when several strokes occur within the
                                              amount of time specified by the
                                              timeoutCursiveOptions value, only the
                                              first stroke causes the ViewStrokeScript
                                              message to be sent.
                                              The only time you need to set this flag is when
                                              the view has a ViewStrokeScript method.
                                              You might use this method to do something
                                              application-specific with strokes, such as
                                              recognizing your own gestures. Don’t set this
                                              flag if your view does not have a
                                              ViewStrokeScript method—you’ll only
                                              waste battery power!
                                              You must also set the vClickable flag when
                                              using this flag; otherwise, the view accepts no
                                              input.

[p. 8-14]
Table 8-3        Nontext view flags (continued)

Constant                    Value             Description
vGesturesAllowed            1 << 11           The view accepts gesture strokes such as scrub,
                            or                highlight, tap, double tap, caret, and line. Most
                            0x0800            views that accept input also set this flag so that
                                              gestures such as scrub can be used. You must
                                              also set the vClickable flag when using the
                                              vGesturesAllowed flag; otherwise, the view
                                              accepts no pen input.
                                              Setting this flag causes the view to send the
                                              ViewGestureScript message when it
                                              recognizes a gesture that it does not handle
                                              automatically. Views based on the
                                              clEditView and clParagraphView classes
                                              handle standard gestures automatically. To
                                              interpret gestures yourself in a clView view,
                                              you must set the vGesturesAllowed flag and
                                              provide a ViewGestureScript method. See
                                              “ViewGestureScript” (page 8-71) for more
                                              information.
vShapesAllowed              1 << 16           Enables shape recognition within a view based
                            or                on the clEditView class. You must also set
                            0x010000          the vClickable flag when using this flag;
                                              otherwise, the view accepts no input.

[p. 8-15]
Table 8-3        Nontext view flags (continued)

Constant                      Value             Description
vSingleUnit                   1 << 8            Disables the recognition system’s use of spatial
                              or                cues (distance between strokes), forcing it to
                              0x0100            rely on temporal cues (time between the
                                                completion of one stroke and the beginning of
                                                another) to determine when the user has
                                                completed a group of strokes. Using this flag
                                                may result in better recognition of complex
                                                stroke groups in which users tend to put large
                                                spaces, such as phone numbers. This flag has
                                                meaning for text recognizers only.
                                                Once input has been recognized and added to
                                                the view, subsequent input is recognized as
                                                separate words. In effect, setting this flag
                                                causes the recognizer to ignore short delays,
                                                such as those that occur between writing the
                                                individual characters in a word. Longer delays
                                                cue the recognizer to group the most recently
                                                completed set of strokes as a word. The amount
                                                of time considered to be a longer delay is a
                                                function of the speed of the processor and the
                                                recognition system, as well as the value of the
                                                timeoutCursiveOption user preference.
                                                For additional information on suppressing
                                                spaces, see the description of the vNoSpaces
                                                flag.
vNoSpaces                     1 << 1            Directs a view based on the
                              or                clParagraphView class to not insert spaces
                              0x0002            between existing text and new text. This
                                                post-processing flag neither restricts the
                                                interpretation of the input strokes nor assists
                                                the recognition system in choosing between
                                                alternative interpretations of the input, as the
                                                vSingleUnit flag does.
vWidthIsParentWidt            1 << 0            The right boundary of the clParagraphView
h                             or                view is extended to match that of its parent.
                              0x0001

[p. 8-16]
System-Supplied Dictionaries
                    The system supplies various enumerated and lexical dictionaries for the
                    recognition system’s use. The set of dictionaries used by a particular view is
                    specified by a combination of the default settings, the locale specified in user
                    preferences, and the set of view flags specified for the view.
                    Table 8-4 describes the system-supplied enumerated dictionaries accessible
                    from NewtonScript. Note that the content of the dictionary represented by
                    the kLocalPropersDictionary constant may vary according to the
                    user’s locale. For information on locales, see Chapter 20, “Localizing Newton
                    Applications,” in Newton Programmer’s Guide.

                    Table 8-4       System-supplied enumerated dictionaries

Dictionary ID (constant)                     Value       Contents
kUserDictionary                              31          Words added by the user
kCommonDictionary                             0          Commonly used words
kCountriesDictionary                          8          Names of countries
kDaysMonthsDictionary                        34          Names of days and months
kFirstNamesDictionary                        48          First names
kLocalCitiesDictionary                       41          Names of cities
kLocalPropersDictionary1                      2          Proper names
kLocalStatesDictionary                       43          Names of states, provinces, etc.
kSharedPropersDictionary                      1          Proper names, company names, state or
                                                         province names, and abbreviations
1   Locale-specific dictionary

                    Note
                    Although these constants currently evaluate to integers, do
                    not rely on the integer values. Use only the appropriate
                    constant names to reference these dictionaries. ◆

[p. 8-17]
Table 8-5 lists constants representing system-supplied lexical dictionaries
that define formats for dates, times, phone numbers, postal codes, currency
values, and other numeric values. Note that most lexical dictionaries are no
longer locale-specific—each dictionary specifies lexical formats for all locales.
However, the dictionaries represented by the kLocalNumberDictionary,
kMoneyOnlyDictionary, and kNumbersOnlyDictionary constants may
vary according to the user’s locale. For information on locales, see Newton
Programmer’s Guide Chapter 20, “Localizing Newton Applications.”

Table 8-5          System-supplied lexical dictionaries

Dictionary ID (constant)                   Value          Contents
kLocalDateDictionary                       110        Date formats
kLocalNumberDictionary1                    113        Currency and numeric formats
kLocalPhoneDictionary                      112        Phone number formats
kLocalTimeDictionary                       111        Time formats
kMoneyOnlyDictionary1                      118        Currency values and formats
kNumbersOnlyDictionary1                    117        Numeric values and formats
kPostalCodeDictionary                      116        Postal code formats
1   Locale-specific dictionary

Note
Although these constants currently evaluate to integers, do
not rely on the integer values. Use only the appropriate
constant names to reference these dictionaries. ◆

Recognition Configuration Frames
Recognition configuration frames (recConfig frames) provide an alternate
interface to the recognition system. They can be used to provide any

[p. 8-18]
behavior that view flags provide, to supplement behavior provided by view
flags, or to provide specialized recognition behaviors that view flags cannot.
The use of a recConfig frame is required to support ink text, specify
baseline information, perform deferred recognition, and define grids of
single-letter input areas within a view.
For descriptions of the slots and methods in recConfig frames, see
“protoRecConfig” on page 8-36.

System-Supplied recConfig Frames
You can base your view’s recConfig frame on one of the system-supplied
recConfig frames described in this section.
The recConfig frames supplied by the constants ROM_rcInkOrText,
ROM_rcPrefsConfig, and ROM_rcRerecognizeConfig require no
modification to produce useful behavior. You must provide appropriate
initial values for some slots in the recConfig frames supplied by the
ROM_rcDefaultConfig, ROM_rcSingleCharacterConfig, and
ROM_rcTryLettersConfig constants.
For information regarding the use of the constants described in this section,
see the following sections in Newton Programmer’s Guide: “Creating a
recConfig Frame” (page 10-9) and “Changing Recognition Behavior
Dynamically”(page 10-17).
ROM_rcInkOrText
                     This general-purpose recConfig frame can be used as
                     it is for views that accept text input. It allows the user to
                     turn on text recognition only; when text recognition is
                     disabled, the system returns ink text to the view. This
                     recConfig frame is generally used with a
                     protoRecToggle view to allow the user to specify
                     whether the view displays ink text or normal text. The
                     ROM_rcInkOrText frame provides the following slots.
                     allowTextRecognition
                                     Default value of true allows user to
                                     enable the text recognizer from an
                                     associated recToggle view. See the

[p. 8-19]
description of the
                               allowTextRecognition slot
                               (page 8-37) for more information.
                     doInkWordRecognition
                               Default value of true enables recognition
                               of input as ink text when text recognizer
                               is off. See the description of the
                               doInkWordRecognition slot on
                               page 8-38 for more information.
ROM_rcPrefsConfig
               This frame can be used as is to configure views for
               performing recognition according to user preference
               settings. Views that have recognition behavior based on
               this frame permit the user to enable or disable any
               recognizer for which the system provides a user
               interface. The default recognition behavior of views that
               set the vAnythingAllowed mask is based on this
               frame.

Note
The ROM_rcPrefsConfig frame does not specify an input
mask, forcing the system to build one using settings
specified in user preferences. ◆
                     The ROM_rcPrefsConfig frame provides the
                     following slots:
                     allowTextRecognition
                                   Default value of true allows the user to
                                   enable the text recognizer from an
                                   associated protoRecToggle view. See
                                   the description of the
                                   allowTextRecognition slot
                                   (page 8-37) for more information.
                     allowShapeRecognition
                                   Default value of true allows the user to
                                   enable the shape recognizer from an
                                   associated protoRecToggle view. See

[p. 8-20]
the description of the
                                     allowShapeRecognition slot on
                                     page 8-37 for more information.
ROM_rcDefaultConfig
               The ROM_rcDefaultConfig frame can be used as a
               prototype for a generic recConfig frame; it provides a
               useful set of slots for which you must supply values.
               This frame provides the following slots:
                     punctuationCursiveOption
                                A value of true specifies that the view
                                recognizes punctuation marks. This frame
                                supplies a default value of nil.
                     dictionaries
                                The list of dictionaries to use for
                                recognition. This slot holds an array of
                                dictionary identifiers, a single dictionary
                                identifier, or the value nil. This frame
                                supplies a default value of nil. For more
                                information, see the description of the
                                dictionaries slot in the section “Using
                                Your RAM-Based Custom Dictionary”
                                (page 10-28) in Newton Programmer’s Guide.
                     rcSingleLetters
                                A value of true specifies that the view
                                recognizes single letters only, rather than
                                dictionary words. This frame supplies a
                                default value of nil.
                     rcBaseInfo
                                Holds an rcBaseInfo frame, which
                                describes the coordinates of an editable
                                view having known baselines. This frame
                                supplies a default value of nil. For more
                                information, see “rcBaseInfo” beginning
                                on page 8-25.
                     inputMask A bit field specifying the configuration of
                                the recognition system for this view. This
                                frame supplies a default value of zero

[p. 8-21]
(0x0000). For more information, see
                                     “View Flags for Recognition” beginning
                                     on page 8-6.
ROM_rcSingleCharacterConfig
               This frame can be used as it is to configure recognition
               in views accepting single-character input. For example,
               you can use this frame to configure the entry fields in a
               crossword puzzle or the entry fields in a
               single-character corrector view similar to the
               protoCharEdit system prototype. For an example of
               the use of this prototype, see “Creating Single-Letter
               Input Views” (page 10-15) in Newton Programmer’s Guide.
                     The ROM_rcSingleCharacterConfig frame
                     provides the following slots:
                     _proto    The default value of this slot is
                               ROM_rcDefaultConfig. Do not change
                               the value of this slot. For more
                               information regarding slots that this
                               frame acquires through prototype
                               inheritance, see the description of the
                               ROM_rcDefaultConfig constant
                               beginning on page 8-20.
                     letterSpaceCursiveOption
                               Indicates whether the recognition system
                               segments strokes into groups by
                               interpreting spatial and temporal cues.
                               The default value of nil specifies that the
                               system performs no segmentation, which
                               is appropriate for a field in which all
                               strokes are to be interpreted as a single
                               word.
                     rcSingleLetters
                               The default value of true indicates that
                               the text recognizer is to recognize single
                               letters rather than dictionary words.

[p. 8-22]
inputMask This view’s input mask. The default value
                               of vCustomDictionaries indicates that
                               the view uses the dictionaries specified in
                               the view’s dictionaries slot. For more
                               information, see the description of the
                               dictionaries slot in the section “Using
                               Your RAM-Based Custom Dictionary”
                               (page 10-28) in Newton Programmer’s Guide.
                     dictionaries
                               The default value of
                               kSymbolsDictionary specifies that this
                               view uses the system-supplied symbols
                               dictionary for recognition. The symbols
                               dictionary is used to recognize single
                               alphanumeric characters, punctuation
                               marks, mathematical symbols, diacritical
                               marks, and so on.
                     inhibitSymbolsDictionary
                               The default value of true specifies that
                               the system is not to use the symbols
                               dictionary in addition to the specified
                               dictionaries. (To do so would be
                               redundant: the symbols dictionary is
                               already enabled by this frame’s
                               dictionaries slot.)
ROM_rcTryLettersConfig
               This frame can be used as it is to configure a view for
               recognizing alphanumeric character combinations that
               do not appear in available dictionaries; it is intended for
               use by views that implement their own form of deferred
               recognition. For example, the system uses this
               recConfig frame when the user chooses the Try
               Letters item from the picker displayed as the result of
               double-tapping a word previously recognized by the
               cursive recognizer.

[p. 8-23]
_proto    The default value of this slot is
                               ROM_rcDefaultConfig. For more
                               information regarding slots that this
                               frame acquires through prototype
                               inheritance, see the description of the
                               ROM_rcDefaultConfig constant
                               beginning on page 8-20.
                     letterSpaceCursiveOption
                               Indicates whether the recognition system
                               segments strokes into groups by
                               interpreting spatial and temporal cues.
                               The default value of nil specifies that the
                               system performs no segmentation, which
                               is appropriate for a field in which all
                               strokes are to be interpreted as a single
                               word.
                     inputMask The default value of
                               vLettersAllowed+vNumbersAllowed
                               configures this view to recognize
                               non-dictionary words and numbers. See
                               the descriptions of these flags (page 8-6)
                               for more information. For information
                               regarding the use of the NewtonScript
                               plus (+) operator to combine view flags,
                               see “Combining View Flags” (page 9-26)
                               in Newton Programmer’s Guide.
ROM_rcRerecognizeConfig
               This frame can be used as it is by views that implement
               their own form of deferred recognition. It builds an
               input mask from user preference settings and the
               settings of an associated recToggle view.
                     allowTextRecognition
                               Default value of true causes the value of
                               the doTextRecognition slot to be used.
                               See the description of the
                               allowTextRecognition slot
                               (page 8-37) for more information.

[p. 8-24]
doTextRecognition
                               The default value true enables word
                               recognition in the view that this
                               recConfig frame controls. For more
                               information, see the protoRecConfig
                               section’s description of this slot on
                               page 8-37.
                     speedCursiveOption
                               The amount of time the cursive recognizer
                               spends recognizing input. This frame
                               provides a default value of 2. For more
                               information see the protoRecConfig
                               section’s description of this slot on
                               page 8-39.
                     letterSpaceCursiveOption
                               Indicates whether the recognition system
                               uses spatial and temporal cues to segment
                               strokes into groups. The default value of
                               nil specifies that the system performs no
                               segmentation, which is appropriate for a
                               field in which all strokes are to be
                               interpreted as a single word.
ROM_canonicalBaseInfo
               System-supplied rcBaseInfo frame. Clone this frame
               into your recConfig frame’s rcBaseInfo slot.
ROM_canonicalCharGrid
               System-supplied rcGridInfo frame. Clone this frame
               into your recConfig frame’s rcGridInfo slot.

Data Structures Used in recConfig Frames
The system-supplied rcBaseInfo and rcGridInfo frames are used within
recConfig frames to define baseline information and grids of single-letter
input views, respectively.

[p. 8-25]
rcBaseInfo
This frame specifies to the recognizer precisely where characters are written
with respect to a well-defined baseline in a view. The rcBaseInfo frame is
especially valuable in improving the recognition of single letters or letter-size
values, for which it is sometimes difficult to derive baseline information from
user input alone. For example, without adequate baseline information it is
difficult to distinguish between an upper-case letter P and a lower-case letter
p.
Figure 8-1 depicts the editing box that an rcBaseInfo frame defines.

Figure 8-1          Single-character editing box specified by rcBaseInfo frame

The rcBaseInfo frame has the following slots:

Slot descriptions
base                      The Y coordinate of the view’s baseline, expressed in
                          screen coordinates (global coordinates).
smallHeight               Positive offset, expressed in pixels, from base to the top
                          of a lowercase x. Set to nil if you aren’t sure what value
                          this slot should have.
bigHeight                 Positive offset, expressed in pixels, from base to the top
                          of an uppercase X. Set to nil if you aren’t sure what
                          value this slot should have.

[p. 8-26]
descent              Positive offset, expressed in pixels, from base to the
                     bottom of a lowercase g. Set to nil if you aren’t sure
                     what value this slot should have.
If you aren’t sure of appropriate values for the smallHeight, bigHeight,
or descent slots, it’s better to set them to nil than to provide inaccurate
values. In general, you shouldn’t specify these values unless there is a visible
guideline on the screen with which the user can align handwritten input.

Note
If the user can drag the view around on the screen, you’ll
need to offset the value of the base slot when the view
is moved. ◆

rcGridInfo
You can use the rcGridInfo frame in conjunction with an rcBaseInfo
frame to define to the recognizer the position of a single letter input area
within a specified view. The rcGridInfo frame can be used to define a
single box, a horizontal array of boxes, a vertical array of boxes, or a
two-dimensional array of boxes. For example, the system-supplied
protoCharEdit prototype uses an rcGridInfo frame to define the cells of
the comb view it provides.
If you provide a grid in which the user is to write characters or words, you
need to use an rcGridInfo frame to define the grid to the text recognizer.
The recognizer requires the information in an rcGridInfo frame in order to
make character-segmentation decisions.
Figure 8-2 depicts the grid—the two-dimensional array of boxes—that an
rcGridInfo frame can define.

[p. 8-27]
Figure 8-2          Two-dimensional array of input boxes specified by
                    rcGridInfo frame

The rcGridInfo frame has the following slots:

Slot descriptions
boxLeft                   The global (screen) coordinate of the left edge of the
                          top-left box.
boxRight                  The global (screen) coordinate of the right edge of the
                          top-left box.
xSpace                    The distance from one boxLeft coordinate to the next
                          boxLeft coordinate.
boxTop                    The global (screen) coordinate of the topmost edge of
                          the top-left box.
boxBottom                 The global (screen) coordinate of the bottom edge of the
                          top-left box.
ySpace                    The distance from one boxTop coordinate to the next
                          boxTop coordinate.

[p. 8-28]
The definition of a horizontal array requires the presence of the boxLeft,
boxRight, and xSpace slots. The definition of a vertical array requires the
presence of the boxTop, boxBottom, and ySpace slots. The definition of a
two-dimensional array requires that all six slots be defined.

Note
If the user can drag the view around on the screen, you’ll
need to offset the values of the boxLeft, boxRight,
boxTop, and boxBottom slots when the view is moved. ◆

Stroke Bundle Data Structures
This section describes the data structures that you can use to work with
stroke bundles.

The Stroke Bundle Frame
The stroke bundle frame describes the point data from an input stroke drawn
on the Newton tablet. This frame contains the following slots:

Slot descriptions
bounds               The bounding rectangle for the ink strokes in the bundle.
strokes              An array with one element for each stroke in the
                     bundle. Each element is a binary object containing tablet
                     resolution data.

Format Specification Values for Stroke Bundle Functions
Several stroke bundle functions use a format specification to determine the
resolution of point data. Some functions also use this format specification to
determine whether or not to copy duplicate point values. The format
specification values are shown in Table 8-6.

[p. 8-29]
Table 8-6       Stroke bundle data format specifications

Value       Description
0           Data in screen resolution. Filter out duplicate points.
1           Data in screen resolution. Duplicate points are allowed.
2           Data in tablet resolution. Filter out duplicate points.
3           Data in tablet resolution. Duplicate points are allowed.

Note
Points are stored in a compressed format that is based on
screen resolution. ◆
Filtering of duplicate points is irrelevant for several stroke bundle functions.
These functions use screen resolution if you supply a filter value of 0 or 1,
and tablet resolution if you supply a filter value of 2 or 3. For example, the
GetStrokePoint function (page 8-85) retrieves a specific point from a
stroke bundle, and needs to know only the resolution in which to return that
point.

Stroke, Word, and Gesture Units
The Newton recognition system uses stroke units to describe information
about pen input. You cannot examine a stroke unit directly, but some stroke
bundle and recognition functions accept this object type as an argument. The
system passes stroke units to the optional ViewStrokeScript method of a
view that performs recognition.
The Newton recognition system also uses other units. These include word
units, which are passed to a view’s optional ViewWordScript method, and
gesture units, which are passed to a view’s optional ViewGestureScript
method.
For more information about stroke, word, and gesture units, as well as the
application-defined view methods that use them, see “Customized
Processing of Input Strokes” (page 10-40) in Newton Programmer’s Guide.

[p. 8-30]
Point Arrays
Several of the stroke bundle functions use or return point arrays. This is a
single array of coordinate values, with alternating y and x coordinates.
Note that the first value in each pair is the y coordinate value, followed by
the x coordinate value.
The point array structure is the same structure type that is returned by the
GetPointsArray function, described on page 8-81.

CorrectInfo Frame
This frame, which contains correction information for recently recognized
words, is returned by the GetCorrectInfo global function (page 8-56). For
descriptions of the slots and methods in this frame, see “protoCorrectInfo”
on page 8-53.

WordInfo Frame
This frame contains stroke data, correction information, and learning data for
a single written word interpreted by the text recognizer. An array of
wordInfo frames representing recently recognized words is held by the
info slot of the correctInfo frame. Individual wordInfo frames may
also be extracted from word units passed to the optional ViewWordScript
method of the view performing text recognition. For descriptions of the slots
and methods in this frame, see “protoWordInfo” on page 8-60.

WordInterp Frame
This frame represents a single interpretation of input strokes returned by the
text recognizer. An array of wordInterp frames resides in the wordInfo
frame’s words slot. For descriptions of the slots in this frame, see
“protoWordInterp” on page 8-63.

[p. 8-31]
Recognition System Prototypes
        This section describes protos used to configure the recognition system or
        provide a user interface to it.

        protoRecToggle
        The protoRecToggle system prototype provides a picker that controls
        recognition in an associated view. This prototype is intended for use with
        views that set the vAnythingAllowed mask.
        This proto changes the recognition behavior of a view that allows recognition
        of various kinds of input. For example, the built-in Notepad application
        provides a protoRecToggle view that allows the user to change the
        recognition behavior of note views. Another common use of this proto is to
        facilitate changing between text recognition and ink text in an input view
        that supports both kinds of text.
        The protoRecToggle view is designed to be added as a child of a status
        bar view based on the protoStatus proto. When used in this way, the
        recToggle view is positioned on the status bar automatically, and the value
        of its viewBounds slot is ignored. For example, the built-in Notepad
        application positions this view immediately to the right of the
        protoInfoButton view on the status bar.
        When collapsed, the protoRecToggle view’s appearance reflects the
        current configuration of the recognition system for the view that it controls.
        Figure 8-3 shows the protoRecToggle picker (popup menu) as it appears
        when collapsed and when expanded.

[p. 8-32]
Figure 8-3          protoRecToggle picker collapsed and expanded

You can cause this view to display only those items that are appropriate for
your application. For example, applications having only text entry fields
typically display only the Text and Ink Text items. On the other hand,
applications like the built-in Notepad have views that allow several different
types of recognition within the note, and so display additional items in this
picker. For more information, see the description of the _recogPopup slot,
later in this section.
Applications that use a protoRecToggle view must provide a
_recogSettings slot. When your application closes, it can save the
contents of this slot and restore it the next time your application opens,
thereby restoring the state of the recToggle view.
The protoRecToggle prototype provides the following slots of interest to
developers:

Slot descriptions
_recogSettings Required; holds the current setting of the
               protoRecToggle view. When your application closes,
               it can save the value of this slot for use in restoring the
               state of the protoRecToggle view when the
               application opens again.
                         This slot may appear anywhere in the _parent chain of
                         the view that the recToggle controls. For more
                         information, see “Creating the _recogSettings Slot”
                         (page 10-20) in Newton Programmer’s Guide.

[p. 8-33]
defaultItem           Optional; an integer value specifying the element of the
                      _recogPopup array to be used as the recToggle
                      view’s default setting. If this slot is missing or nil, the
                      first element of the _recogPopup array specifies the
                      default setting.
_recogPopup           Optional; an array of symbols specifying the items to be
                      included in the protoRecToggle picker. If this slot is
                      missing or nil, all items specified in the _recogPopup
                      slot of the recToggle view’s template are included in
                      the picker. The first item in this array is the default
                      setting for the recToggle button.
                      The default _recogPopup slot provided by the
                      protoRecToggle system prototype contains the array
                      shown in the following code fragment:

                _recogPopup:[
                   'recogText,                 // "Text"
                   'recogInkText,              // "Ink Text"
                   'pickSeparator,             // ------------------
                   'recogShapes,               // "Shapes"
                   'recogSketches,             // "Sketches"
                   'pickSeparator,             // ------------------
                   'recToggleSettings,         // "Preferences"
                   ],

                      Your _recogPopup slot can contain any combination
                      or subset of these symbols, in any order.
                      The next several paragraphs describe each of the
                      symbols that may appear in the _recogPopup array.
                      'recogText
                                    Specifies that the Text item is to appear in
                                    the recToggle picker. When this item is
                                    chosen, it enables text recognition as
                                    specified by any view flags, recConfig

[p. 8-34]
frame, or user preference settings that
          apply to the view controlled by the
          recToggle view. In views that set the
          vAnythingAllowed mask, this item
          enables the recognition of words,
          numbers, dates, times, and letters. For all
          views controlled by this item,
          unrecognized words are returned as ink
          text if the view supports ink text.
'recogInkText
          Specifies that the Ink Text item is to
          appear in the recToggle picker. When
          this item is chosen, written words are
          returned as unrecognized ink text.
'recogShapes
          Specifies that the Shapes item is to appear
          in the recToggle picker. When this item
          is chosen, it enables shape recognition for
          the view that the recToggle view
          controls and causes unrecognized shapes
          to be returned as sketch ink.
'recogSketches
          Specifies that the Sketches item is to
          appear in the recToggle picker. When
          this item is chosen, it disables recognition
          of text and shapes, causing input to be
          returned as sketch ink.
'pickseparator
          Specifies that an unselectable dotted line
          is to appear in the recToggle picker at
          the position corresponding to this array
          element.
'recToggleSettings
          Specifies that the Preferences item is to
          appear in the recToggle picker. When
          this item is chosen, it causes the system to
          display the Handwriting Recognition

[p. 8-35]
preferences slip. Simply displaying the
                                   slip does not change any preferences.

Application-Defined recToggle Methods
The current system supports only one application-defined recToggle view
method, the RecogSettingsChanged method, which is described here.

RecogSettingsChanged
view:RecogSettingsChanged(viewFlags)
This application-defined method provides a means of taking
application-specific action in response to changes in the setting of an
associated recToggle view. This message is sent when the recToggle
picker changes if this method is defined in the recToggle view or
anywhere in its _parent chain.
Edit views that set the vAnythingAllowed mask set use the new
recognition settings automatically when this message is sent. Other kinds of
views may need to take appropriate action themselves. This message is sent
to self (which usually evaluates to the recToggle view), relying on parent
inheritance for appropriate dispatch. Therefore, your implementation of this
method must confine its actions to appropriate local changes only.
Typically, your RecogSettingsChanged method must add the value of the
viewFlags parameter to any other appropriate nonrecognition view flags and
place the resulting value in the viewFlags slot of any view that must
respond to the change in the recToggle view’s state. The new settings are
used automatically because when the recToggle picker changes, the
system calls the PurgeAreaCache function before sending the
RecogSettingsChanged message.
viewFlags            The current set of view flags to be used by the
                     associated view for recognition. This value is passed to
                     your RecogSettingsChanged method by the system.
                     Note that this value does not include view flags
                     unrelated to recognition, although the proper operation
                     of the view may require them.

[p. 8-36]
The system sets the value of the viewFlags parameter as follows:
■   If the Text or Ink Text item was chosen in the recToggle picker, then the
    value of the viewFlags parameter is set to vCharsAllowed plus additional
    text recognition flags as appropriate.
■   If the Shapes item was chosen in the recToggle picker, then the value of
    the viewFlags parameter is set to vShapesAllowed.
■   If the Sketches item was chosen in the recToggle picker, then the value
    of the viewFlags parameter is set to 0.

protoRecConfig
This prototype may be used to configure the recognition system when a
particular configuration is not available through the use of view flags. It is
also used to support features such as ink text and specialized behavior such
as limiting the set of characters recognized by a view.
Your view’s recConfig frame may be based on this proto or on one of the
system-supplied recConfig frames (all of which are also based on this
proto) described in “System-Supplied recConfig Frames” (page 8-18).
The value of the following slot affects the input mask that the view
constructs:

Input mask slots
inputMask            Required. The bit field that controls the view’s
                     recognition behavior. The recognition portion of the
                     view’s viewFlags slot should be set to the same value
                     as the inputMask slot in the recConfig frame. There
                     is one exception to this rule: to enable ink text, you can
                     put the system-supplied recConfig frame
                     ROM_rcInkOrText in your view’s recConfig slot,
                     leaving everything else the same.
The values of the following slots specify the choices that an associated
protoRecToggle view provides to the user:

[p. 8-37]
recToggle configuration slots
allowTextRecognition
               A value of true specifies that text recognition is
               enabled when the value of the doTextRecognition
               slot in the system’s user configuration data is true.
               (The system sets the doTextRecognition user
               configuration slot to true when the user chooses the
               Text item from the associated recToggle picker.) You
               might set this value to implement deferred recognition
               in a view that disables text recognition. User preferences
               not related to recognizer settings are not affected by the
               value of this slot.
allowShapeRecognition
               A value of true specifies that shape recognition is
               enabled when the value of the doShapeRecognition
               slot in the system’s user configuration data is true.
               (The system sets the doShapeRecognition user
               configuration slot to true when the user chooses the
               Shapes item from the associated recToggle picker.)
               User preferences not related to recognizer settings are
               not affected by the value of this slot.
The values of the following slots (or their inherited values) enable the use of
a particular recognizer in views that set the vAnythingAllowed mask.
Note that these slots are used rarely; normally, the bits in the viewFlags
slot control the view’s recognition behavior. The values of these slots can be
used to override values inherited from system-wide settings or an associated
recToggle view. These slots enable specified recognizers unconditionally—
as opposed to the allowXxxRecognition slots, which enable a specified
recognizer only when the appropriate slot in user configuration data holds
the value true.)

Recognizer configuration slots
doTextRecognition
               The value true enables word recognition in the view
               that this recConfig frame controls. This slot is usually

[p. 8-38]
used only with views that set the vAnythingAllowed
                     mask. When the user turns on text recognition from the
                     protoRecToggle view associated with the view this
                     recConfig frame controls, the system sets the value of
                     the doTextRecognition slot in the system’s user
                     configuration data to true. This recConfig slot can be
                     used to override values inherited from a
                     protoRecToggle view or user configuration settings.
doShapeRecognition
               The value true enables shape recognition in the view
               that this recConfig frame controls. This slot is usually
               used only with views that set the vAnythingAllowed
               mask. When the user turns on shape recognition from
               the protoRecToggle view associated with the view
               this recConfig frame controls, the system sets the
               value of the doShapeRecognition slot in the system’s
               user configuration data to true. This recConfig slot
               can be used to override values inherited from a
               protoRecToggle view or user configuration settings.
doInkWordRecognition
               The value true causes the recognizer to convert strokes
               to ink text rather than sketch ink. If the value of this slot
               is nil or the slot is absent, the view turns unrecognized
               ink into sketch ink. When the user turns on text or ink
               text recognition from the protoRecToggle view
               associated with the view this recConfig frame
               controls, the system sets the value of the
               doInkWordRecognition slot in the system’s user
               configuration data to true. This recConfig slot can be
               used to override values inherited from a
               protoRecToggle view or user configuration settings.
               Note that the system may also return ink text to the
               view when the text recognizer cannot recognize the
               input successfully or when text and shape recognition
               are both disabled.

[p. 8-39]
Do not attempt to include letterSetSelection or
learningEnabledOption slots in your recConfig frame, for the
following reasons:
■   The text recognizer (printed or cursive) made available to all views is
    determined by the value of the letterSetSelection slot in the
    system’s user configuration data. Individual views cannot override this
    system-wide setting.
■   The system’s ability to save learning data is enabled by the value of the
    learningEnabledOption slot in the system’s user configuration data.
    Individual views cannot override this system-wide setting.
The following slots modify the behavior of the text recognizer:

Text recognizer configuration slots
speedCursiveOption
               This value affects the amount of time the cursive
               recognizer spends analyzing input. This value does not
               affect the printed recognizer. The user's preference (set
               by a slider in the Fine Tuning preferences slip) is used as
               the default value of this slot. This value ranges from 0 to
               9, with 0 representing the slowest and most accurate
               recognition, and 9 representing the fastest and least
               accurate recognition.

Note
These slots are not guaranteed to affect all recognizers
available in future versions of the system. ◆
timeoutCursiveOption
               This value affects the amount of time the recognizer
               waits from the completion of a stroke for subsequent
               strokes that might belong to the same character, word or
               shape. The value of this slot is a delay expressed in ticks
               (60ths of a second). The “Transform my handwriting”
               slider in the Fine Tuning user preferences slip sets
               values for this slot ranging from 15 ticks (.25 second) to

[p. 8-40]
60 ticks (1 second). Your view can use larger or smaller
                     values, although it is not recommended.
letterSpaceCursiveOption
               The value of this slot affects the amount of horizontal
               space required to consider sets of strokes as belonging
               to separate letters or words. The user's preference (set
               by a slider in the Handwriting Recognition preferences
               slip), is used as the default value of this slot. This value
               ranges from 0 to 9, with 0 representing widely spaced
               words or characters, and 9 representing closely spaced
               words or characters. If the value of this slot is nil, the
               recognizer performs no segmentation.
The following slots affect the view’s use of dictionaries for recognition.

Dictionary configuration slots
dictionaries         Specifies custom dictionaries to be used by the view.
                     This slot may contain a single dictionary identifier or an
                     array of dictionary identifiers. When this slot is present,
                     the view’s dictionaries slot is ignored. Although not
                     always necessary, it is still a good idea to set the
                     vCustomDictionaries bit in the recConfig frame’s
                     inputMask slot when the recConfig frame provides
                     a dictionaries slot.
rcSingleLetters
                     Set the value of this slot to true for a view that is to
                     recognize only single letters. For example, this feature
                     would be useful in a corrector view, in a crossword
                     puzzle view, or when letters in a previously recognized
                     word are overwritten. Note that you still need to
                     provide a dictionary—in this case, one having entries
                     that are single letters.
inhibitSymbolsDictionary
               Set the value of this slot to true when the symbols
               dictionary is not to be included in the set of dictionaries

[p. 8-41]
used by the view for text recognition. The symbols
                          dictionary contains single letters, punctuation marks,
                          and miscellaneous characters, and is normally enabled.
                          It is used by the recognition system when the user
                          overwrites single characters in a misrecognized word.

protoCharEdit
The protoCharEdit system prototype provides a comb-style entry view in
which the user can edit text. The recognition system uses this proto as a
means of allowing the user to correct single letters in a misrecognized word.
The protoCharEdit system prototype is shown in Figure 8-4.

Figure 8-4          Typical protoCharEdit comb view and text to correct

In a protoCharEdit view, each character position that can be edited has a
dotted line beneath it to indicate that it can be changed. The user can edit a
character by overwriting it, causing the recognized value of the new
character to be displayed in that position. When the user taps a cell in the
comb view, it displays a picker containing alternate interpretations of the
strokes which produced the character occupying that cell.
The user can delete one or more characters with the scrub gesture.
Alternatively, the user can delete an individual character by tapping it and
selecting the Delete item from the alternate interpretations picker that the
comb view displays.
The user can insert a space for a new character with the caret gesture.
Alternatively, the user can insert a space by tapping the position that the
space is to occupy in the comb view and selecting the Insert item from the
alternate interpretations picker that the comb view displays.

[p. 8-42]
In addition to these gestures, the user can tap any blank space to display a
list of punctuation marks that may be inserted at that position.
The comb view provided by the protoCharEdit view may be formatted or
unformatted. In unformatted comb views, the word in the comb is of
variable length. The user can delete any character, or insert new spaces
anywhere. When a character is deleted, the surrounding characters move to
close up the space formerly occupied by the deleted character. Although
unformatted comb views usually accept any characters as input, it is possible
to restrict input to a specified set of characters.
Words displayed in formatted comb views are restricted to a fixed length,
and inserting additional characters is not allowed. Scrubbing characters in a
formatted comb view clears them rather than deletes them; that is, the
scrubbed character is replaced by a space. The set of characters recognized in
each position may be restricted to a specified set. For example, a
protoCharEdit view that holds a phone number is likely to restrict to
numeric values the set of characters it returns.
The protoCharEdit prototype provides the following slots of interest to
application developers. These slots are normally defined in your view
template, used during initialization, and not changed subsequently:

Slot descriptions
top                  The screen coordinates of the top edge of the comb
                     view; required when no viewBounds value is
                     provided. If you provide the value of the top slot, you
                     must also provide values for the maxChars and left
                     slots.
left                 The screen coordinates of the left edge of the comb
                     view; required when no viewBounds value is
                     provided. If you provide the value of the left slot, you
                     must also provide values for the maxChars and top
                     slots.
viewBounds           A standard viewBounds frame that specifies the
                     dimensions of the comb view; required when the top

[p. 8-43]
and left values are not provided. If you provide the
                     value of the viewBounds slot, the system provides the
                     value of the maxChars slot for you.
maxChars             The number of character positions to display in the
                     comb view. The default value is 8. If you specify the
                     values of the top and left slots, then you'll also need
                     to specify the value of the maxChars slot. If instead you
                     specify the value of the viewBounds slot, the value of
                     the maxChars slot is calculated for you, based on the
                     width of the view. In formatted comb views, the value
                     of maxChars cannot be greater than the maximum
                     number of characters allowed by the template.
frameCells           Optional. The value true specifies that the comb view
                     displays gray divider lines between cells. The default
                     value is nil.
cellWidth            The width of each cell in the comb view, expressed in
                     pixels. This value must be an even number. The default
                     value is 24. If you specify the values of the top and
                     left slots, then the width of the view is calculated as
                     the value (cellWidth*maxChars)+1, and is set for
                     you.
cellGap              The number of pixels of blank space between cells in the
                     comb view. This value must be an even number. The
                     default value is 6. This value is used for drawing the
                     cells and for determining the cells covered by a scrub
                     gesture.
viewLineSpacing
                     The distance in pixels from the top of the viewBounds
                     to the dotted line on which the user enters written
                     input. The default value is 30.
cellHeight           The total height of the cell, expressed in pixels. The
                     default value is 50. If you specify the values of the top
                     and left slots, then the height of the view as expressed

[p. 8-44]
by its viewBounds value is set to the value of the
                     cellHeight slot. If you specify the value of the
                     viewBounds slot explicitly, the value of the
                     cellHeight slot is set to the height expressed by the
                     value of the viewBounds slot.
recConfig            The recognition configuration frame that specifies the
                     recognition behavior of the comb view. The same
                     recognition setting is used for all cells in the comb view.
                     The default recConfig frame supplied as the value of
                     this slot allows all standard characters to be recognized.
                     To improve the speed and accuracy of a numbers-only
                     comb view, you could change the recConfig frame in
                     this slot appropriately. (For example, you might supply
                     a custom dictionary containing only those digits that
                     represent valid values.) If you change the value of this
                     slot, you must ensure that the ViewSetupDoneScript
                     method of the view is invoked afterward.
template             Optional frame used to customize the appearance and
                     behavior of the comb view. For more information, see
                     the section “Template Used by ProtoCharEdit Views”
                     beginning on page 8-45.
text                 The string to be displayed in the comb view. Initially,
                     this slot contains the string to be displayed; after the
                     ViewSetupFormScript method executes, this string
                     may contain leading and trailing spaces.
wordLeft             The index of the leftmost character in the comb view
                     that is not a space.
wordRight            The index of the cell to the right of the rightmost
                     character in the comb view that is not a space.
dispLeft             In the text slot, the index of the character occupying
                     the leftmost position in the comb view. The dispLeft

[p. 8-45]
slot normally has the value 0, but after scrolling it may
                     have values greater than zero.
dispIndent           The offset from the leftmost edge of the comb view to
                     the leftmost edge of the first character position
                     displayed, expressed in pixels.

Template Used by ProtoCharEdit Views
System-supplied templates for restricting input in protoCharEdit views to
numbers, dates, phone numbers or times are described in “System-Supplied
protoCharEdit Templates” beginning on page 8-46.
The optional template residing in your protoCharEdit view’s template
slot is a frame that may contain the following slots:

Slot descriptions
filters              Required when a format slot is provided. An array of
                     one or more strings specifying characters that may be
                     entered in cells of the protoCharEdit view. If your
                     template does not provide a format slot, this array
                     holds a single element that filters input for all cells in
                     the protoCharEdit view. If you provide a format
                     slot, this array can contain multiple elements. The
                     format slot specifies indexes into this array that
                     associate cells in the protoCharEdit view with
                     elements of this array.
format               Optional. A string having one character for each
                     position in the protoCharEdit view. Each ordinal
                     position in this string specifies an index into the
                     filters array to define permissible input in the
                     corresponding ordinal position in the protoCharEdit
                     view; any position holding an underscore specifies that
                     the corresponding position in the protoCharEdit
                     view cannot be edited.

[p. 8-46]
The presence of the format slot specifies that the
                     protoCharEdit view is a formatted comb view: it
                     permits only a fixed number of characters; cells cannot
                     be inserted or deleted; and scrubbing clears a cell in the
                     comb rather than deleting it. If the format slot is
                     missing or if its value is nil, the comb field is an
                     unformatted comb view, like the corrector in the built-in
                     Notepad application.
                     If the template has a format slot, then it must also
                     provide a filters slot.
text                 Optional. This string is used by the SetupString and
                     CleanupString methods.
SetupString          Optional method you supply that provides a string
                     value for the template’s text slot. For more
                     information, see this method’s description in
                     “Application-Defined protoCharEdit Template
                     Methods” beginning on page 8-52.
CleanupString        Optional method you provide that processes the string
                     obtained from the text slot before it is displayed in the
                     comb view. For more information, see this method’s
                     description in “Application-Defined protoCharEdit
                     Template Methods” beginning on page 8-52.

System-Supplied protoCharEdit Templates
This section describes system-supplied templates that can be used to filter
input in protoCharEdit views. Place the appropriate template in your
protoCharEdit view’s template slot to restrict input to phone numbers,
dates, times, or numeric values in general.
Note that the specific templates provided for filtering dates, times, or phone
numbers may change according to the user’s locale.

[p. 8-47]
Phone Number Template
The template for phone numbers is stored in GetLocale().phoneFilter.
This template lets the user enter phone numbers (excluding area code) in a
format acceptable for the current locale. The area code must be entered in a
separate input view.

Date Template
The template for dates is stored in GetLocale().dateFilter. This
template lets you enter a date in mm/dd/yy format, with the specific order of
these elements determined by the current locale bundle.
m                    A digit representing the month.
d                    A digit representing the day of the month.
y                    A digit representing the year.

Time Template
The template for times is stored in GetLocale().timeFilter. This
template lets you enter a time in HH:MM [AM|PM] format. For locales that
use 24-hour time, the format is simply HH:MM.
H                    A digit representing the hour.
M                    A digit representing the minute.

Number Template
A general-purpose numeric template is defined in ROM_numberFilter.
This template allows the user to enter a variable length integer containing
only digits.

protoCharEdit Functions and Methods
The system provides the protoCharEdit functions and methods described
here. Additionally, you can provide the optional methods described in
“Application-Defined protoCharEdit Template Methods” on page 8-52, as

[p. 8-48]
well as the protoCharEdit template methods described in
“Application-Defined protoCharEdit Template Methods” on page 8-52.

GetWordForDisplay
charEditView:GetWordForDisplay()
Returns a cleaned-up version of the string currently displayed by the comb
view.
This is the best method to invoke to obtain a readable version of the string
for external display—if the protoCharEdit view’s template defines a
CleanupString method, this function uses it to further modify the string
returned by the CurrentWord method.

CurrentWord
charEditView:CurrentWord()
Returns the word currently displayed in the comb view, with leading and
trailing spaces removed. Because unformatted comb views may add leading
and trailing spaces to display strings, the string returned by this method may
not be precisely the same as that residing in the text slot of charEditView.
Always use this method or the GetWordForDisplay function to retrieve
the text from the comb view. The difference between these routines is that the
GetWordForDisplay function calls the associated template’s optional
CleanupString method if it is provided.

DeleteText
charEditView:DeleteText(left, right)
Deletes the specified text from the comb view.
left                 The index of the leftmost character to be deleted. This
                     value may be obtained from the protoCharEdit
                     view’s wordLeft slot.
right                The index of the cell to the right of the rightmost
                     character to be deleted. This value may be obtained
                     from the protoCharEdit view’s wordRight slot.

[p. 8-49]
Normally, text is deleted from a protoCharEdit view when the user scrubs
the text or chooses an item from the picker displayed when a character is
tapped. To clear the entire view programmatically, you can use the
DeleteText method as shown in the following code fragment.

view:DeleteText(view.wordLeft, view.wordRight);

Scroll
charEditView:Scroll(direction)
Scrolls the comb view left or right as specified. This function returns the
value true when scrolling occurs.
direction            Integer indicating the direction to scroll. When this
                     value is greater than zero, characters to the right of
                     those currently displayed in the comb view are shown
                     as necessary. When this value is less than zero, the
                     display scrolls back to the beginning of the word (not to
                     the next chunk to the left), as necessary.

UseTextAndTemplate
charEditView:UseTextAndTemplate()
Causes the comb view to use the current values of the text and template
slots. Before using this method, you must set the protoCharEdit view’s
text and template slots to their new values.
You can use this method to change the text or template used by the comb
view. It is not necessary to invoke this method when first opening the comb
view, as its ViewSetupFormScript method provides equivalent
initialization.
To change an already open comb view’s text without changing its template,
invoke the SetNewWord method, followed by the UseNewWord method.
This approach provides better performance than the UseTextAndTemplate
method does.

[p. 8-50]
SetNewWord
charEditView:SetNewWord(str, nil)
Sets the string displayed in the comb view. This method is intended to be
called after the protoCharEdit view’s ViewSetupFormScript method
has executed. After calling this method, you must call the UseNewWord
method to make the comb view display the new string.
Because the SetNewWord method performs no reformatting, the string
passed as its argument must be of the appropriate length and format. For
example, you cannot clear a formatted comb view properly by passing nil
as the value of the str parameter to this method.
For more information on clearing text from comb views, see the description
of the DeleteText method. To change both the text and the template used
by the comb view, call the UseTextAndTemplate method instead of the
SetNewWord method.
str                  The new text to be displayed. This string must not
                     contain leading or trailing spaces. If this string is to be
                     displayed in a formatted comb view, it must be of the
                     appropriate length and format—this method performs
                     no reformatting.
nil                  For system use only; always set this value to nil.

UseNewWord
charEditView:UseNewWord()
Initializes the internal parameters of the protoCharEdit view as specified
by the current values of its text and template slots. You must invoke this
method after using the SetNewWord method to make the protoCharEdit
view use new values for the text or template slots.

FixedWord
charEditView:FixedWord()
Returns true when the comb view’s template slot holds a template that
has a non-nil format slot. When this function returns true, characters are

[p. 8-51]
cleared rather than deleted; when it returns false, leading and trailing
spaces are added to the displayed word, as necessary.

FixedWordLength
charEditView:FixedWordLength()
Returns the number of characters in the template's format slot. If this slot
does not specify a format (specifically, when the FixedWord method returns
nil) the FixedWordLength method returns nil.

MapAmbiguousCharacters
MapAmbiguousCharacters(str)
Replaces character codes for easily-misread glyphs (zero vs. letter O, numeric
value 1 vs. letter l) in the str string with character codes that map to more
readable glyphs.
IMPORTANT
This operation modifies the str argument directly. The
modified str object is intended for display use only. The rest
of the system is not notified of the modifications to this
object. Do not rely on the remapped character codes in
any way. ▲
str                  The string to modify; after this function returns, this
                     parameter holds the modified string.

UnmapAmbiguousCharacters
UnmapAmbiguousCharacters(str)
Restores the str string modified by the MapAmbiguousCharacters
function to its original, unmodified state.
str                  The string to unmap; after this function returns, this
                     parameter holds the restored string.

[p. 8-52]
Application-Defined protoCharEdit View Methods
This section describes the optional DisplayExternal and
SaveUndoState methods that take application-specific action when the
user edits text in the comb view or undoes edits to comb view text.

DisplayExternal
charEditView:DisplayExternal(doIt)
This message is sent when the text in the comb view is edited, either by
overwriting a cell or by picking an alternate value from a cell's picker.
Applications that maintain an externally-displayed view of the comb view’s
contents can use this method to respond to changes in the comb view.
doIt                 When this value is nil, you should not need to redraw.

SaveUndoState
charEditView:SaveUndoState(appState)
Called by the system to save the state of the comb view for undo operations.
You can override this method to provide application-specific undo
information. Your override must call the inherited SaveUndoState method,
passing a frame holding your undo information as its argument; for example,

myCharEditView.SaveUndoState := func (appState)
begin
   local savedState := {myInfo : aValue, ...}
    inherited:SaveUndoState(savedState);
end

appState             Frame containing your application’s saved undo
                     information.

Application-Defined protoCharEdit Template Methods
Your template can provide optional SetupString and CleanupString
methods to manipulate the string the comb view displays.

[p. 8-53]
SetupString
charEditTemplate:SetupString(str)
Optional method you provide which preprocesses the string in the comb
view’s text slot. This method formats the string passed as its argument as
required for display in the comb view and then sets the value of the comb
view’s text slot to the newly formatted string.
If you provide this method, it is invoked when the protoCharEdit view
opens and when the SetTextAndTemplate method is called.
str                  The string on which this method operates. The system
                     obtains this value from the text slot before this method
                     is invoked.

CleanupString
charEditTemplate:CleanupString(str)
Optional method you provide which postprocesses the string in the comb
view’s text slot. For example, you can use this method to strip extraneous
spaces or leading zeros from the string before it is displayed in the comb
view.
If you provide this method, it is called by the GetWordForDisplay or
UseTextAndTemplate methods when the text in the comb view changes.
str                  The string on which this method operates. The system
                     obtains this value from the text slot before this method
                     is invoked.

protoCorrectInfo
The system holds correction information for recently-recognized words in a
frame that you obtain by calling the GetCorrectInfo global function
(page 8-56). You can send messages to this frame to retrieve and manipulate
correction information for individual words. The methods described in this
section use the correctInfo metasymbol to represent this frame, which is based
on the protoCorrectInfo system prototype.

[p. 8-54]
The correctInfo frame contains the following slots of interest to developers:

Slot descriptions
info                 An array of wordInfo frames based on the
                     protoWordInfo system prototype. Each frame stores
                     the correction information for a recognized word. For
                     more information, see “WordInfo Frame” beginning on
                     page 8-30.
max                  The maximum number of items for which the system
                     stores correctInfo frames. Currently, the maximum
                     value for this slot is 10; it may change in the future.
As words are recognized, the system creates wordInfo frames and saves
them in the info slot of the correctInfo frame. The current version of the
system saves up to ten wordInfo frames at a time (as specified by the
correctInfo frame’s max slot). When the system must add an eleventh frame to
this array, it extracts learning data from the oldest frame as necessary before
discarding the oldest wordInfo frame.
The correctInfo frame provides the following methods of interest to
developers. You do not need to call any of these methods yourself for views
based on the clParagraphView class—such views provide all of these
behaviors automatically. These methods are provided for the implementation
of text support in views not descended from the clParagraphView class.

CorrectInfo Functions and Methods
These functions allow you to obtain and manipulate correction information
for recognized words.

Offset
correctInfo:Offset(view, start, oldSize, newSize);
Repositions wordInfo frames in the correctInfo.info array. Usually, you do
not need to call this method when view is based on the clParagraphView
class; these kinds of views update the system’s correctInfo frame for you
automatically as the user edits text in the paragraph view.

[p. 8-55]
When replacing, inserting, or deleting a range of text in a view not derived
from the clParagraphView class, you may need to add, remove, or delete
wordInfo frames from the correctInfo frame yourself. This method
repositions existing wordInfo frames in the correctInfo frame to make room
for your changes to the correctInfo frame.
view                 The view in which text is being replaced. For purposes
                     of moving correctInfo from one view to another—for
                     example, during a drag and drop operation on some
                     text—you can set this value to 0 to offset all the
                     wordInfo frames in the correctInfo frame
                     regardless of source view.
start                Offset into the text of the beginning of the range of text
                     to replace.
oldSize              Size of the text to replace.
newSize              Size of the text to insert.
When you are inserting text in view, the value of oldSize is less than that of
newSize. In this situation, the Offset method moves wordInfo frames
associated with words to the right of the insertion point to the right within
the correctInfo.info array—that is, it makes room in the array for the
subsequent insertion of wordInfo frames associated with the inserted text.
When you are deleting text from view, the value of newSize is less than that of
oldSize. In this situation, the Offset method moves wordInfo frames
associated with words to the right of the deletion to the left within the
correctInfo.info array—that is, it shifts existing array elements to close
up empty space created by the removal of wordInfo frames associated with
the deleted text.
When the range being replaced overlaps existing wordInfo elements, those
elements are deleted.
When you delete a single space that lies between two words, this method
merges the corresponding wordInfo frames.
When the value of the view parameter is 0, all wordInfo frames in the
correctInfo frame are offset, regardless of their source view.

[p. 8-56]
GetCorrectInfo
GetCorrectInfo()
Returns the system-maintained correction information frame.

GetViewID
GetViewID(view)
Returns the specified view’s unique identifier. This value is used to identify
source and destination views when copying correction information between
views.
view                 The view for which this function returns the identifier.

GetCorrectionWordInfo
GetCorrectionWordInfo(wordUnit)
Returns a wordInfo frame extracted from the word unit passed as its
argument. You can use this function to inspect or alter the wordInfo frame
from within your ViewWordScript method before a word is actually added
to the paragraph view that provides the ViewWordScript method. This
function creates a new wordInfo frame and caches it in the wordUnit, so
that the same wordInfo frame can be used later to add wordInfo to the
paragraph.
wordUnit             The word unit passed to the ViewWordScript
                     method. This object is valid only while the various
                     recognition-related ViewXxxScript methods are being
                     called. Do not attempt to save units for later use.

RemoveView
correctInfo:RemoveView(view);
Deletes from correctInfo all frames having the same viewID value as view.
This method is useful when an entire view is being deleted, and you want to
delete all correctInfo information corresponding to that view.

[p. 8-57]
view                 The view from which this method extracts a viewID
                     value. This value is the same one returned by the
                     GetViewID function.

Find
correctInfo:Find(view, offset);
Returns the wordInfo frame at the specified offset in the specified view.
view                 The view from which to extract a wordInfo frame. This
                     view must contain a text slot holding the word to
                     which the value of the offset parameter refers.
offset               The number of characters from the beginning of the
                     view.text slot to the first character of the word for
                     which this method extracts a wordInfo frame.

FindNew
correctInfo:FindNew(view, offset, length);
Returns the wordInfo frame at the specified offset in the specified view. If
this method does not find a wordInfo frame at the specified location, it
creates a new wordInfo frame for the word, adds it to the correctInfo frame,
and returns the new wordInfo frame.
view                 The view that performs text recognition, from which
                     this method extracts a wordInfo frame. This view must
                     contain a text slot holding the word referred to by the
                     value of the offset parameter.
offset               The number of characters from the beginning of the
                     view.text slot to the first character of the word for
                     which this method extracts a wordInfo frame.
length               The number of characters in the word.

[p. 8-58]
AddUnit
correctInfo:AddUnit(view, start, stop, unit);
Extracts the wordInfo frame from the specified unit and adds it to the
correctInfo frame. This method does not move existing elements. If you are
inserting or replacing text, you need to invoke the Offset method to adjust
correctInfo before using the AddUnit method to add wordInfo frames to it.
The AddUnit method can be called from the ViewWordScript method of
view to write the word unit’s wordInfo frame into the correctInfo frame.
view                 The view into which text is being inserted. This view
                     must contain a text slot holding the word referred to
                     by the value of the offset parameter.
start                The number of characters from the beginning of the
                     view.text slot to the first character of the word being
                     inserted.
stop                 The number of characters from the beginning of the
                     view.text slot to the end of the word being inserted.
                     This value is equal to the sum of start plus the length of
                     the word.
unit                 The word unit from which the wordInfo frame is
                     extracted. This object is valid only during the
                     recognition process—that is, while the various
                     recognition-related scripts are being called. Do not
                     attempt to save units for later use.

AddWord
correctInfo:AddWord(wordInfo);
Adds the specified wordInfo frame to the correctInfo.info array. This method
doesn't do anything to the wordInfo or correctInfo frames—it just adds the
wordInfo frame to the correctInfo.info array.
wordInfo             The wordInfo frame to add.

[p. 8-59]
Clear
correctInfo:Clear(view, offset, length);
Deletes all wordInfo frames that overlap the specified range. If view is nil,
this method removes any wordInfo frames that overlap the range,
regardless of their originating view.
view                 The view from which text is being deleted. This view
                     contains a text slot that holds the word referred to by
                     the value of the offset parameter.
offset               The number of characters from the beginning of the
                     view.text slot to the first character of the word being
                     deleted.
length               The number of characters in the word being deleted.

Extract
correctInfo:Extract(view, start, stop);
Creates a new correction information frame, copies all wordInfo frames
overlapping the specified range in view into it, and returns the resulting
frame. This method does not remove wordInfo frames from the correctInfo
frame—normally, you use the Offset and Clear methods to do so when
necessary.
The Extract method clones the entries that are copied, in case the receiver
wants to offset them. This method is useful for supporting undo or drag and
drop operations. For example, you could use it to copy correction
information when dragging a text selection to a new view.
view                 The view from which to extract text.
start                Offset to the beginning of the range of text to copy,
                     expressed in characters from the beginning of the string
                     in the view.text slot.
stop                 Offset to the end of the range of text to copy, expressed
                     in characters from the beginning of the string in the
                     view.text slot.

[p. 8-60]
Insert
destCorrectInfo:Insert(srcCorrectInfo, destView);
Inserts copies of all wordInfo frames in srcCorrectInfo into the destCorrectInfo
frame.
destCorrectInfo      The correctInfo frame that is to hold the copied entries.
srcCorrectInfo       The correctInfo frame that holds the wordInfo frames to
                     copy.
destView             The view into which text is being inserted.
In typical usage of this method, you would take the following steps:
1. Call the Offset method of the destCorrectInfo frame to create space to
   hold the new wordInfo frames.
2. Call the Offset method of the srcCorrectInfo frame to specify the range of
   text for which this method copies wordInfo frames.
3. Call the Insert method of the destCorrectInfo frame to copy the specified
   set of wordInfo frames

protoWordInfo
The protoWordInfo frame holds the correction information for a
recognized word. This frame contains slots specifying the
clParagraphView view that contains the word, the position of the word in
its view, the alternate interpretations of the original input strokes that
produced the word, and a reference to the recognizer that recognized the
word. Optionally, this frame can also contain strokes, ink, and learning data.
Each protoWordInfo frame contains the following slots of interest to
developers:

Slot descriptions
ID                   For system use only. An integer used by
                     protoWordInfo methods to identify the
                     clParagraphView view in which the recognized word

[p. 8-61]
appears; this is the same value returned by the
                     GetViewID function. Do not rely on this value for any
                     operations not performed by protoWordInfo methods.
start                A zero-based index into the text slot of the
                     clParagraphView view. This value specifies the
                     position of the word’s first character. You can determine
                     the number of characters in the word by subtracting the
                     value of the stop slot from the value of the start slot.
stop                 A zero-based index into the text slot of the
                     clParagraphView view. This value specifies the
                     position of the space after the word’s last character. You
                     can determine the number of characters in the word by
                     subtracting the value of the stop slot from the value of
                     the start slot.
flags                Not documented; for system use only.
unitID               Not documented; for system use only.
words                The list of words returned by the recognition system as
                     an array of protoWordInterp frames. The
                     protoWordInterp system prototype is described in
                     “protoWordInterp” beginning on page 8-63.
strokes              The stroke bundle associated with the word. This value
                     is nil when no stroke data is present. For more
                     information, see “The Stroke Bundle Frame” on
                     page 8-28.
ink                  The compressed ink representing the written word. This
                     value is nil when no ink is present for the word. This
                     slot is used rarely and this information is provided for
                     debugging use only; commercial applications must not
                     rely on this value.
unitData             Not documented; for system use only.

[p. 8-62]
A typical protoWordInfo frame looks like the following code example.

[{id: 267, // ID of view that owns this data
   Start: 0, // first char’s offset into clParagraphView view
   Stop: 5, // last char’s offset into clParagraphView view
   flags: forSystemUseOnly, // do not use this slot
   unitID: forSystemUseOnly, // do not use this slot
// list of words & associated data returned by recognition system
   words: [ {word: "Lunch", score: 130, label: -1, index: 0},
             {word: "lunch", score: 0, label: -1, index: -2},
             {word: "Lunar", score: 290, label: -1, index: 1},
             {word: "Sundv", score: 300, label: -1, index: 2}],
// the original input’s stroke data
   strokes: {class: strokeBundle,
              bounds: {left: 176, top: 289, right: 338, bottom: 336},
              strokes: [<stroke, length 2040>]},
   unitData: forSystemUseOnly}, // do not use this slot
           Note the negative values in the second interpretation of the word lunch. The
           -1 value is the default value of the label slot and the -2 value in the index
           slot indicates that the word was synthesized by the system; in other words,
           it’s an alternate capitalization, or something similar. Use these values for
           debugging purposes only; commercial applications must not rely on them.

           WordInfo Methods
           You can use the following methods to manipulate correction information
           encoded as wordInfo frames.

[p. 8-63]
SetWords
wordInfo:SetWords(words)
Sets the list of words held in a wordInfo frame. For each element in the
words array, this method clones the protoWordInterp frame and sets its
word slot to the value of that array element.
words                An array of strings.

GetWords
wordInfo:GetWords()
Returns an array of strings, one for each wordInterp frame stored in the
wordInfo.words array.

AutoAdd
wordInfo:AutoAdd()
Adds the first item in the wordInfo frame's word list to the auto-add
dictionary and the user dictionary. If the wordInfo frame has a non-nil
_noAutoAdd slot, this method does nothing.

AutoRemove
wordInfo:AutoRemove()
Removes the first word in the wordInfo frame’s word list from the user
dictionary if that word was previously added by the AutoAdd method.

protoWordInterp
The words slot in the protoCorrectInfo frame stores an array of
protoWordInterp frames returned by the recognition system. Each
protoWordInterp frame contains data associated with a possible
interpretation of the original stroke data. For an example of a typical
protoWordInterp frame, see the words slot in the protoWordInfo code
listing on page 8-62.

[p. 8-64]
Each protoWordInterp frame containing the following slots:

        Slot descriptions
        word                    The text string to which the values of the other slots in
                                this frame apply.
        score                   An integer indicating the accuracy level of the match
                                between this word and the original ink. A low score
                                indicates a good match; conversely, a higher score
                                indicates a poorer match.
        label                   For system use only. The default value is -1. Use this
                                value for debugging purposes only; commercial
                                applications must not rely on it.
        index                   An integer indicating the position of this word in the
                                original list of matches returned by the recognition
                                system. The word having the lowest index value is
                                displayed at the top of the text-correction picker. This
                                value is initialized to -1. A value of -2 indicates that
                                the word was synthesized by the system; in other
                                words, it’s an alternate capitalization or something
                                similar. Use these values for debugging purposes only;
                                commercial applications must not rely on them.

Recognition Functions
        This section describes functions that you can use to configure the recognition
        system, control the display of electronic ink, access information in objects
        such as units and stroke bundles, manipulate various dictionaries, and
        implement your own form of deferred recognition.

[p. 8-65]
Recognition Configuration Functions
These functions allow you to configure the recognition system dynamically.

ReadCursiveOptions
ReadCursiveOptions()
Reconfigures the recognition system dynamically, using the current values of
user preferences for handwriting recognition. You must call this function to
cause the recognition system to use the current settings after changing values
in the system’s user configuration data. You can also call this function after
changing a view’s view flags, entry flags, or recConfig frame; however, it’s
not absolutely necessary to do so: calling the PurgeAreaCache function is
sufficient when user preferences have not changed.

PurgeAreaCache
PurgeAreaCache()
Recalculates recognition behavior for all views. Call this function when you
have changed your view’s recConfig frame, view flags, entry flags, or
dictionaries slot. This function does not affect stroke recognition that
began before it was called.

PrepRecConfig
PrepRecConfig(recConfigFrame)
Returns a RAM frame that references the specified template from its _proto
slot and references recognition-related user configuration data from its
_parent slot.
recConfigFrame          The view’s recognition configuration frame.
You can use this function to create a recConfig frame that can be modified
at run time by placing the following code fragment in your view’s
ViewSetupFormScript method:

// prebuild editable recConfig frame
recConfig := PrepRecConfig(recConfig);

[p. 8-66]
BuildRecConfig
BuildRecConfig(view)
Returns a recConfig frame that is configured exactly like the one used for
recognition in the specified view. The frame that this function returns is
intended for debugging use only—any changes you make to it are not
applied to the view.
view                    The view from which this function builds a recConfig
                        frame.

Application-Defined Recognition Methods
These messages are sent to your view during pen input. Your view can
supply the following optional methods to take action in response to these
messages.

ViewClickScript
view:ViewClickScript(unit)
This message is sent when the user places the pen on the screen within the
bounds of a view that has the vClickable flag set. This message is sent
before the view system does any processing of the pen input.
The system does not necessarily send this message for every single pen tap.
When recognizers that group strokes are enabled, this message is sent only
once for each group.
unit                    The unit (word unit, stroke unit, gesture unit, or shape
                        unit) passed to the ViewClickScript method. This
                        object is valid only while the various recognition-related
                        ViewXxxScript methods are being called. Do not
                        attempt to save units for later use.
If the ViewClickScript method returns true, the pen interaction is
considered to be complete: the system performs no further processing of the
pen input and no other stroke-related messages are sent to the view (for
example, ViewStrokeScript, ViewGestureScript, and so on).

[p. 8-67]
If the ViewClickScript method returns the 'skip symbol, the view does
not pass the ViewClickScript message up the _parent chain but sends
all other messages that it normally would. You can return this symbol when
you want to prevent clicks from falling through to other views while still
passing strokes or gestures along. For information on how views handle pen
input in general (rather than for recognition purposes) see “Handling Pen
Input” (page 3-10) in Newton Programmer’s Guide.
If the ViewClickScript method returns nil, the system continues to
process the pen input. The message is passed up the parent view chain, until
it is handled by a ViewClickScript method or ignored. If the
ViewClickScript message is not handled and there are other recognition
flags set, then additional system messages may be sent to the view. For
example, if the vStrokesAllowed flag is set, then the ViewStrokeScript
message may be sent; this may be followed by the ViewGestureScript
message, if the vGesturesAllowed flag is set; and this may be followed by
the ViewWordScript message, if word recognition is enabled.
You can determine the coordinates of the pen-down location by calling the
GetPoint function from within your ViewClickScript method. To
prevent the display of electronic ink in the view while tracking the pen, you
can call the view methods TrackHilite or TrackButton or the global
functions InkOff or InkOffUnHobbled.
Note that calling the Ticks function from within your ViewClickScript
method provides the time when the ViewClickScript method was
invoked instead of the time when the stroke began. To obtain accurate times
for the beginning and the end of a stroke, your ViewClickScript method
can call the GetUnitStartTime and GetUnitEndTime functions,
respectively.
Attempting to use the GetUnitEndTime function before input is complete
can produce unpredictable behavior—most often, a bus error. Your
ViewClickScript method can use the StrokeDone function to determine
whether the user has finished making the stroke. The following example uses
the result returned by the StrokeDone function to condition its call to the
Drag method. The Drag method tracks the pen on the screen automatically
and drags the view to where the pen is lifted.

[p. 8-68]
ViewClickScript := func(unit)
   begin
       startTicks := GetUnitStartTime(unit);
       while not StrokeDone(unit) do
           begin
              // drag the view when it’s tapped
              :Drag(unit, nil);
              // important to sleep in tight loops see note
              Sleep(1);
       end
       // do what you need to do with times here
       endTicks := GetUnitEndTime(unit);
   end

Note
Tight loops use power more heavily than normal operation
does. To reduce power consumption significantly without
sacrificing responsiveness, your loop can call the Sleep
function with a value of 1 to 10 ticks as its argument. ◆
Here is another example; this code fragment captures all of the points in the
stroke. Note that the ViewStrokeScript method is not suitable for such
use, because it is not called until after a short delay; see “ViewStrokeScript”
(page 8-69) for more information.

ViewClickScript: func(unit)
   begin
   // track the click until the stroke is finished
   loop
      begin
         while not StrokeDone(unit) do
            // sleep a little to save battery
            Sleep(10);
      end;

[p. 8-69]
// use GetPointsArray(unit) to get points
       // and save them somewhere
       local points := GetPointsArray(unit);

       // yes, we handled the click, so erase the ink
       // and stop recognition for this stroke
       true;
       end,

ViewStrokeScript
view:ViewStrokeScript(unit)
This message is sent when the pen is first lifted after contacting the screen
within the boundaries of the specified view (assuming the view has the
vStrokesAllowed flag set). You can do any processing you want as a result
of this event. The view system does no default processing as a result of this
event.
The ViewStrokeScript message is sent to the view only the first time the
pen is lifted during a stroke. If the pen is lifted more than once during a
single stroke, only one ViewStrokeScript message is sent for that stroke.
The system does not necessarily send this message for every single pen tap.
The system treats multiple pen-down/pen-up events that are close together
in time as a single stroke (for writing letters and words); as a result, this
message may not be sent for every stroke when the delay between strokes is
not sufficient for the system to consider the strokes to be separate events. The
amount of time required to consider strokes separate is a function of the
speed of the processor and the recognition system, as well as the value of the
timeoutCursiveOption user preference.
unit                    The stroke unit passed to the ViewStrokeScript
                        method. This object is valid only while the various
                        recognition-related ViewXxxScript methods are being
                        called. Do not attempt to save units for later use.
If the ViewStrokeScript method returns true, the pen interaction is
considered complete: the system performs no further processing of the pen

[p. 8-70]
input, and no other stroke-related messages are sent to the view (for
example, ViewGestureScript, ViewWordScript, and so on).
If the ViewStrokeScript method returns nil, the system continues to
process the pen input. The message is passed up the parent view chain, until
it is handled by a ViewStrokeScript method or discarded. If the stroke is
not handled and other recognition flags are set for the view, then additional
system messages may be sent to the view. For example, if the
vGesturesAllowed flag is set, then the ViewGestureScript message
may be sent. This message may be followed by the ViewWordScript
message, if word recognition is enabled.
Note that this message is preceded by a ViewClickScript message if the
view has defined such a method. To capture all of the points in a stroke, you
need to use the ViewClickScript method, rather than the
ViewStrokeScript method, because the ViewClickScript message is
sent immediately when the pen is placed on the screen, whereas the
ViewStrokeScript message is not sent until the stroke is complete. For a
code example, see “ViewClickScript” beginning on page 8-66.
You can determine the coordinates of the stroke using the function
GetPointsArray, as shown in the following code example. For more
examples of the use of stroke units, see the description of the
ViewClickScript method beginning on page 8-66.

ViewStrokeScript: func(unit)
   begin
       local bounds, points;
       bounds := StrokeBounds(unit);
       print("Bounds of stroke are "); print(bounds);
       points := GetPointsArray(unit);
       print("Points are "); print(points);
       true;
   end

[p. 8-71]
ViewGestureScript
view:ViewGestureScript(unit, gesture)
When the vGesturesAllowed flag is set for a view, this message is sent
when the user writes a recognizable gesture inside the view that the view
does not handle automatically. Views based on the clEditView and
clParagraphView classes handle standard gestures automatically; other
kinds of views do not. Standard gestures include scrub, highlight, tap,
double tap, caret, and line. To interpret gestures yourself in a clView view,
you must set its vGesturesAllowed flag and provide a
ViewGestureScript method.
Gestures are returned only for strokes that are temporally isolated from other
strokes—that is, the system does not recognize strokes within a word as
gestures. Similarly, strokes that immediately precede or follow other strokes
are not recognized as gestures, either.
unit                    The gesture unit passed to the ViewGestureScript
                        method. This object is valid only while the various
                        recognition-related ViewXxxScript methods are being
                        called. Do not attempt to save units for later use.
gesture                 An integer code that identifies the gesture that was
                        recognized. The following gestures are supported:

                        Gesture          Constant            Integer value
                        Tap              aeTap               49
                        Double tap       aeDoubleTap         50
                        Scrub            aeScrub             13
                        Highlight        aeHilite            47
                        Caret            aeCaret             15
                        Line             aeLine              16

This message is sent after the view system recognizes the gesture, and only if
the gesture is one not normally handled by the view. For example, views of
the clParagraphView class handle all gestures except a tap, so for this
kind of view, the ViewGestureScript message will not usually be sent

[p. 8-72]
(except for pen taps). However, if you set the vReadOnly flag in the
viewFlags slot, the ViewGestureScript message will be sent for all
gestures except the highlight gesture.

Note
You can work around the limitation that this message is
sometimes not sent. For example, you may want a view to
receive this message regardless of what kind of view it is or
what kinds of input it handles. To do this, create a child view
of the clView class that is transparent and the same size as
the input view. If you set the appropriate input flags for the
clView view, it will receive the input-related messages first.
For any particular message, the clView view can take some
action and return true to prevent the message from being
passed to the parent, or it can return nil to pass the
message on to the parent. ◆
If the ViewGestureScript method returns true, the recognition system
performs no further processing of this pen input and sends no additional
recognition-related messages (for example, ViewWordScript) to the view .
If the ViewGestureScript method returns nil, the system continues to
process the pen input. The message is passed up the parent view chain, until
it is handled by a ViewGestureScript method or discarded. If the stroke
is not handled and other recognition flags are set for the view, then
additional system messages may be sent to the view. For example, if the
vGesturesAllowed flag is set, the ViewGestureScript message may be
sent. This message may be followed by the ViewWordScript message,
when word recognition is enabled for the view.
Note that the ViewGestureScript message is preceded by a
ViewStrokeScript message if the view has defined that method. The
ViewStrokeScript message may be preceded by a ViewClickScript
message if the view has defined such a method.
Here is an example of the use of the ViewGestureScript method. For
more examples of the use of stroke units, see the description of the
ViewClickScript method beginning on page 8-66.

[p. 8-73]
ViewGestureScript: func(unit, gestureKind)
   begin
   if gestureKind = aeLine then // If it was a line
       begin
       // Make a new data item in our app
       end;
   end

ViewWordScript
view:ViewWordScript(stroke)
This message is sent to the view performing text recognition when a word is
recognized.
unit                    The word unit passed to the ViewWordScript
                        method. This object is valid only while the various
                        recognition-related ViewXxxScript methods are being
                        called. Do not attempt to save units for later use.
You can get the word that was recognized by calling the function
GetWordArray. The first string in the array that the GetWordArray
function returns is the interpretation in which the recognizer has the highest
confidence.
The ViewWordScript message is sent after the system recognizes the word,
and only if the view is not one that normally supports word recognition. For
example, views of the clParagraphView and clEditView class support
word recognition, so they do not normally receive this message.

[p. 8-74]
Note
You can work around the limitation that this message is
sometimes not sent. For example, you may want a view to
receive this message regardless of what kind of view it is, or
what kinds of input it handles. To do this, create a child view
of the clView class that is transparent and the same size as
the input view. If you set the appropriate input flags for the
clView view, it receives the input-related messages first. For
any particular message, the clView view can take some
action and return true to prevent the message from being
passed to its parent, or it can return nil to pass the message
on to its parent. ◆
If the ViewWordScript method returns true, the event is considered to be
handled. If the ViewWordScript method returns nil, the message is
passed up the parent view chain until it is handled by a ViewWordScript
method or discarded. If no method handles the event, the unrecognized
strokes are grouped into words and passed to the ViewInkWordScript or
ViewRawInkScript methods.
Here is an example of the use of this method. For more examples of the use
of stroke units, see the description of the ViewClickScript method
beginning on page 8-66.

ViewWordScript: func(unit)
   begin
   local matchedWords, recognizedWord;
   matchedWords := GetWordArray(unit);
   recognizedWord := matchedWords[0];
   print("The recognized word was " & recognizedWord);
   true;
   end

Note
The system searches for this method only in the current view
and its protos. The parent chain is not searched for the
ViewWordScript method. ◆

[p. 8-75]
ViewCorrectionPopupScript
textView:ViewCorrectionPopupScript(pickForm)
The ViewCorrectionPopupScript method provides a means of
modifying or replacing the picker displayed when the user double-taps a
previously recognized word. This method is not invoked if it has not been
defined or if a keyboard view is open when the user double-taps the
recognized word.
Your ViewCorrectionPopupScript method must return nil to cause the
system to display the picker. For example, your method could insert or
remove items in the list of alternate interpretations of the recognized word
and return nil to display the modified picker.
Your ViewCorrectionPopupScript method can return true to suppress
the display of the picker. For example, your method could provide an
alternative user interface to correction information and return true to
suppress the display of the picker that the system provides.
pickForm                A frame containing information about the recognized
                        word on which the user double tapped. The system
                        builds this frame and passes it to your
                        ViewCorrectionPopupScript method.
                        The pickForm frame contains the following slots:
                        bounds    The viewBounds of the refCon.form
                                  view. (see below)
                        wordInfo The wordInfo frame for the originally
                                  recognized word. For more information,
                                  see “protoWordInfo” beginning on
                                  page 8-60.
                        pickItems Alternate interpretations of the
                                  recognized word.
                        refCon    A frame describing the view that contains
                                  the word that was double-tapped.
                        The refCon frame contains the following slots:
                        form          The view containing the word that was
                                      double-tapped.

[p. 8-76]
wordOffset
                                     Offset of the beginning of the recognized
                                     word, expressed as the number of 2-byte
                                     characters from the beginning of the form
                                     view’s text slot. This value is similar to
                                     the offsets used for other text-related
                                     functions and methods.
                        wordLength
                                     The number of characters in the word.
The following code fragments illustrate typical pickForm and refCon
frames.

pickForm := {
        bounds: nil,    // bounding box for word
        wordInfo: nil, // wordInfo frame for word
        pickItems: nil, // array of words from wordInfo
        refCon: nil,    // frame describing view
         };

refCon := // frame describing view containing word
         {
        form:   nil,       // view containing word
        wordOffset: nil,   // offset of word within form
        wordLength: nil,   // length of word
};

Inker Functions
These functions allow you to control the display of electronic ink.

InkOff
InkOff(unit)
Turns off the display of electronic ink for the current stroke, which is
referenced by the specified unit. This function’s return value is unspecified.

[p. 8-77]
This function is usually called from within a view’s ViewClickScript
method. You cannot call this function successfully from within a
ViewStrokeScript method because the ViewStrokeScript message is
not sent until the stroke is completed.

Note
This function reduces the tablet’s sampling rate to conserve
battery power and provide better performance in scrolling
views. As a result, stroke information obtained after calling
this function is inconsistent with that normally returned by
the tablet; however, the reduced sampling rate is suitable for
tracking the pen in most situations. If you need
high-resolution point data, use the InkOffUnHobbled
function to disable the inker. ◆
unit                    The unit (word unit, stroke unit, gesture unit, or shape
                        unit) passed to the ViewClickScript method when
                        the user touches the pen to the screen. This object is
                        valid only during the recognition process—that is, while
                        the various recognition-related scripts are being called.
                        Do not attempt to save units for later use.

InkOffUnHobbled
InkOffUnHobbled(unit)
Turns off the display of electronic ink for the stroke contained in the specified
unit. This function does not reduce the tablet hardware’s sampling rate. It is
intended for use in situations requiring the suppression of inking while
tracking the pen with a high degree of precision. This function’s return value
is unspecified.
This function is usually called from within a view’s ViewClickScript
method. You cannot call this function successfully from within a
ViewStrokeScript method because the ViewStrokeScript message is
not sent until the stroke is completed.
unit                    The unit (word unit, stroke unit, gesture unit, or shape
                        unit) passed to the ViewClickScript method when

[p. 8-78]
the user touches the pen to the screen. This object is
                        valid only during the recognition process—that is, while
                        the various recognition-related scripts are being called.
                        Do not attempt to save units for later use.

SetInkerPenSize
SetInkerPenSize(size)
size                    The width of the pen, in pixels.
Sets the thickness of the electronic ink drawn on the screen. The pen size can
range from 1 to 4 pixels wide; the system default is 2.
This function returns nil if the pen size was set successfully; otherwise, it
returns an error code.

Note
This function only changes the width of ink as it is drawn by
the system. To ensure that ink is properly displayed and
updated under all circumstances, you must use the
SetUserConfig function to set an appropriate value for
the userPenSize slot in the system’s user configuration
data. After doing so, you need to pass this value as the
argument to the SetInkerPenSize global function. ◆
The following code example sets the size of the pen to four pixels:

SetUserConfig('userPenSize, 4);
SetInkerPenSize(4);

Stroke Unit Functions
These functions operate on the objects passed to the ViewClickScript,
ViewStrokeScript, ViewGestureScript, and ViewWordScript
methods. These objects include stroke units, word units, gesture units, and
shape units.

[p. 8-79]
GetPoint
GetPoint(selector, unit)
Returns the specified point coordinates from the stroke contained in the
specified unit. All points returned are in global (screen) coordinates.
If the stroke is in progress when this function is called, the coordinate of the
last point read by the system (finalX, finalY, or finalXY) may not be the
last point in the stroke. You can call the StrokeDone function to determine
whether the stroke is complete.
selector                Specifies which point coordinate is returned. This
                        parameter may hold any of the following predefined
                        values:
                        firstX        The X coordinate of the first point in the
                                      stroke.
                        firstY        The Y coordinate of the first point in the
                                      stroke.
                        firstXY       The X and Y coordinates of the first point
                                      in the stroke.
                        finalX        The X coordinate of the last read point in
                                      the stroke.
                        finalY        The Y coordinate of the last read point in
                                      the stroke.
                        finalXY       The X and Y coordinates of the last read
                                      point in the stroke
unit                    The unit passed to the ViewClickScript or
                        ViewStrokeScript methods. This object is valid only
                        during the recognition process—that is, while the
                        various recognition-related scripts are being called. Do
                        not attempt to save units for later use.

[p. 8-80]
GetUnitStartTime
GetUnitStartTime(unit)
Returns the time, expressed in ticks, when the strokes comprising the object
(word unit, shape unit, stroke unit, or gesture unit) encapsulated by the
specified unit began.
unit                    The unit passed to the ViewWordScript,
                        ViewStrokeScript, and ViewGestureScript
                        methods. This object is valid only while the various
                        recognition-related ViewXxxScript methods are being
                        called. Do not attempt to save units for later use.

GetUnitEndTime
GetUnitEndTime(unit)
Returns the time, expressed in ticks, when the strokes comprising the object
(word unit, shape unit, stroke unit, or gesture unit) encapsulated by the
specified unit ended.
unit                    The unit passed to the ViewWordScript,
                        ViewStrokeScript, and ViewGestureScript
                        methods. This object is valid only while the various
                        recognition-related ViewXxxScript methods are being
                        called. Do not attempt to save units for later use.

StrokeDone
StrokeDone(unit)
Returns true if the stroke contained in the specified unit has been
completed by the user (the pen has been lifted from the screen). Returns nil
if the stroke is not yet completed.
unit                    The stroke unit passed to the ViewClickScript
                        method. This object is valid only while the various
                        recognition-related ViewXxxScript methods are being
                        called. Do not attempt to save units for later use.

[p. 8-81]
The following code fragment uses the StrokeDone function to determine
whether the user has finished the current input stroke:

ViewClickScript : func(unit)
   begin
       while not StrokeDone(unit) do
       // do something here
       // important to sleep in tight loops - see note
       Sleep(1);
   end

Note
Tight loops use power more heavily than normal operation.
To reduce power consumption significantly without
sacrificing responsiveness, your loop can call the Sleep
function with a value of 1 to 10 ticks as its argument. ◆

StrokeBounds
StrokeBounds (unit)
Returns a viewBounds frame describing the boundaries of the unit in its
view. A viewBounds frame has this structure:

{left: n1, top: n2, right: n3, bottom: n4}
unit                    The unit passed to the ViewWordScript,
                        ViewStrokeScript, and ViewGestureScript
                        methods. This object is valid only while the various
                        recognition-related ViewXxxScript methods are being
                        called. Do not attempt to save units for later use.

GetPointsArray
GetPointsArray(unit)
Returns an array of points extracted from the specified unit. If the unit
encapsulates multiple strokes, this function returns points from the first
stroke.

[p. 8-82]
The array that this function returns consists of coordinate pairs describing
the points. The first element contains the Y coordinate of the first point, the
second element contains the X coordinate, and so on. (Note that this is the
reverse of the usual way that coordinate pairs are written.) Coordinates are
global; that is, they are relative to the upper-left corner (0, 0) of the screen.
unit                    The unit passed to the ViewWordScript,
                        ViewStrokeScript, and ViewGestureScript
                        methods. This object is valid only while the various
                        recognition-related ViewXxxScript methods are being
                        called. Do not attempt to save units for later use.

GetWordArray
GetWordArray(unit)
Returns an array of strings that are the recognition choices for the unit
passed as its argument. The first element in the array is the word with the
highest probability of matching the stroke that the user wrote (the highest
score). The subsequent elements are alternate choices in descending order of
matching confidence. Note that the “words” returned aren't necessarily
alphabetical. They can be numbers, phone numbers, times, or any other kind
of recognized characters.
unit                    The word unit passed to the ViewWordScript
                        method. This object is valid only while the various
                        recognition-related ViewXxxScript methods are being
                        called. Do not attempt to save units for later use.

GetScoreArray
GetScoreArray(unit)
Returns an array of numbers that are the recognition confidence scores for
each of the words returned by GetWordArray. There is one score for each
word. A score can range from 1 to 1000, with a lower number representing a
higher recognition confidence.
unit                    The word unit passed to the ViewWordScript
                        method. This object is valid only while the various

[p. 8-83]
recognition-related ViewXxxScript methods are being
                        called. Do not attempt to save units for later use.

Stroke Bundle Functions and Methods
This section describes the functions and methods you can use to work with
stroke bundles.

ExpandInk
ExpandInk(poly, format)
Decompresses the ink in a polygon view and returns it as a stroke bundle.
poly                    A clPolygonView, which is stored as a child of a
                        clEditView and has an ink slot. You can test this by
                        calling the PolyContainsInk function, which is
                        described in “PolyContainsInk” on page 7-35.
format                  The data resolution and filtering value. Use one of the
                        values shown in Table 8-6 on page 8-29.
The stroke bundle returned by ExpandInk uses the same coordinate system
and has the same bounds as the polygon view. Every point within the
returned stroke bundle falls within those bounds.
If you expand ink at tablet resolution, the returned stroke bundle contains
points that are at the highest resolution that can be derived from the
compressed ink. If you expand ink at screen resolution, the points in the
stroke bundle are spaced at a resolution approximately equal to screen
resolution. The former expansion is suitable for recognition; the latter for
display.

ExpandUnit
ExpandUnit(unit)
Creates a stroke bundle from information in unit and returns the stroke
bundle, which uses global coordinate values.

[p. 8-84]
unit                    An object that describes pen input information, as
                        discussed in “Stroke, Word, and Gesture Units” on
                        page 8-29. This is the object passed to one of the
                        following application-defined view methods:
                        the ViewStrokeScript method (stroke units),
                        the ViewWordScript method (word units),
                        or the ViewGestureScript method (gesture units).
Note that if you want a reference to the stroke bundle that is cached in a
word unit, you should use the GetCorrectionWordInfo function, which
returns a frame that contains the stroke bundle in a slot named strokes. For
more information, see “GetCorrectionWordInfo” on page 8-56.

CompressStrokes
CompressStrokes(strokeBundle)
Compresses the strokeBundle and returns a polygon view.
strokeBundle            A stroke bundle frame, as described in “The Stroke
                        Bundle Frame” on page 8-28.

CountPoints
CountPoints(stroke)
Returns the number of points in stroke as an integer value.
stroke                  A binary object representing an ink stroke.

CountStrokes
CountStrokes(strokeBundle)
Returns the number of strokes in the stroke bundle as an integer value.
strokeBundle            A stroke bundle frame, as described in “The Stroke
                        Bundle Frame” on page 8-28.

[p. 8-85]
GetStroke
GetStroke(strokeBundle, index)
Returns the stroke binary object specified by index from the strokes array in
the strokeBundle frame.
strokeBundle            A stroke bundle frame, as described in “The Stroke
                        Bundle Frame” on page 8-28.
index                   An integer specifying a stroke in the stroke bundle array.

GetStrokeBounds
GetStrokeBounds(stroke)
Calculates the bounding rectangle for the specified stroke, and returns it as a
frame.
stroke                  A binary object representing an ink stroke.

GetStrokePoint
GetStrokePoint(stroke, index, point, format)
Copies the data from a specified point in a stroke into a new point.
stroke                  A binary object representing an ink stroke.
index                   An integer specifying the point in the stroke to copy.
point                   A frame containing slots named x and y.
format                  The data resolution and filtering value. Use one of the
                        values shown in Table 8-6 on page 8-29. Note that the
                        duplication filter is ignored by this function.
The GetStrokePoint function copies the data for the point in stroke
specified by index. The data is copied into the point frame, using the
resolution specified by format.

[p. 8-86]
GetStrokePointsArray
GetStrokePointsArray(stroke, format)
Copies the data for all the points in stroke into an array. The points are
filtered and scaled according to the value of the format parameter.
stroke                  A binary object representing an ink stroke.
format                  The data resolution and filtering value. Use one of the
                        values shown in Table 8-6 on page 8-29.
The GetStrokePointsArray function returns a point array, as described
in “Point Arrays” on page 8-30.

InkConvert
InkConvert(ink, outputFormat)
Converts the input ink to the specified format and returns the converted ink
as a binary object. If ink is not a valid ink object, this function returns nil.
ink                     A binary object that contains the ink to be converted.
outputFormat            A symbol that defines the conversion type. Use one of
                        the following values:
                        'ink            The ink is converted to 1.x-compatible
                                        ink.
                        'ink2           The ink is converted to 2.x sketching ink.
                        'inkword        The ink is converted to 2.x ink text.

MakeStrokeBundle
MakeStrokeBundle(strokes, format)
Creates a stroke bundle from an array of points.
strokes                 An array of point arrays. The structure of each point
                        array is described in “Point Arrays” on page 8-30. Each
                        point array represents the coordinate data for a single
                        stroke in the stroke bundle.

[p. 8-87]
format                  The data resolution and filtering value for the point
                        values in the strokes array. Use one of the values shown
                        in Table 8-6 on page 8-29.
The MakeStrokeBundle function uses the coordinate data in strokes to
create a stroke bundle and it returns that bundle. The input data is assumed
to be in the resolution specified by format.
You can use the MakeStrokeBundle function to synthesize ink text for
recognition; however, the quality of recognition is uncertain for such data.
The recognizer generally requires high-quality, tablet-resolution data in order
to produce accurate results.

MergeInk
MergeInk(poly1, poly2)
Decompresses the ink text in two polygons, recompresses them as a union of
the original two polygons, and returns the resulting polygon. If a memory
error occurs, MergeInk returns nil.
poly1, poly2            A clPolygonView, which is stored as a child of a
                        clEditView and has an ink slot. Test this by using the
                        method PolyContainsInk, which is described in
                        “PolyContainsInk” on page 7-35.
The MergeInk function assumes that both of its arguments are polygon
views containing ink text and that these views are horizontally adjacent with
no intervening space.

PointsArrayToStroke
PointsArrayToStroke(pointsArray, format)
Creates a stroke from a point array.
pointsArray             A point array, as described in the section “Point Arrays”
                        on page 8-30.
format                  The data resolution and filtering value for the point
                        values in the strokes array. Use one of the values shown
                        in Table 8-6 on page 8-29.

[p. 8-88]
The PointsArrayToStroke function creates a stroke from the coordinate
data in pointsArray and returns the stroke object. The resolution of the input
points is specified by format.
Note that the PointsArrayToStroke function is the inverse of the
GetStrokePointsArray function, which is described in
“GetStrokePointsArray” on page 8-86.

SplitInkAt
SplitInkAt(poly, x, slop)
Examines a polygon containing ink for a word break, splits the polygon at
that word break, and returns an array of two polygons, each of which
contains an ink word. The first array element is a polygon containing the first
word, and the second element is a polygon containing the second word. If
SplitInkAt cannot find a reasonable break, it returns nil.

Note
The SplitInkAt function never finds a word break in the
middle of a stroke. ◆
poly                    A clPolygonView, which is stored as a child of a
                        clEditView and has an ink slot. Test this by using the
                        method PolyContainsInk, which is described in
                        “PolyContainsInk” on page 7-35.
x                       An integer specifying the horizontal position near
                        which this function looks for a word break.
slop                    An integer specifying how far in either direction (from
                        x) to search for a word break. The recommended value
                        for slop is somewhere between xHeight and xHeight/
                        2 for the word.

[p. 8-89]
StrokeBundleToInkWord
StrokeBundleToInkWord(strokeBundle)
Converts the stroke bundle to an ink word. You can pass the resulting ink
word object to the HandleInsertItems function, which is described in
“HandleInsertItems” on page 7-54.
strokeBundle            A stroke bundle frame, as described in the section “The
                        Stroke Bundle Frame” on page 8-28.

Deferred Recognition Functions
These functions allow you to implement your own form of deferred text
recognition.

RecognizePara
RecognizePara(para, start, end, hilite, config)
Recognizes ink in the paragraph view from the start index to the end index,
replacing the ink with the recognized text. All ink within the range is
converted. All text within the range is left as it is. This function returns an
integer that indicates the new end value for the range.
para                    The clParagraphView view containing the ink to be
                        recognized.
start                   Zero-based offset from the beginning of the paragraph
                        to the first ink character to be recognized.
end                     Zero-based offset from the beginning of the paragraph
                        to the last ink character to be recognized.
hilite                  The value true specifies that the view is to highlight
                        each ink word as it is passed to the recognition system.
                        If this value is nil, the words are not highlighted as
                        they are recognized.
config                  A recConfig frame or nil. When a recConfig frame
                        is passed as this value, view uses it to recognize the

[p. 8-90]
specified strokes. When this value is nil, this method
                        uses the para view’s default recognition settings.

RecognizePoly
RecognizePoly(poly, hilite, config)
Recognizes the ink in the poly view and replaces it in its parent view with the
text returned by the recognition system.
poly                    The clPolygon view containing the ink to be
                        recognized.
hilite                  A nonzero integer value specifies that the view is to
                        highlight each ink shape as it is passed to the
                        recognition system. If this value is zero, the shapes are
                        not highlighted as they are recognized.
config                  A recConfig frame or nil. When a recConfig frame
                        is passed as this value, view uses it to recognize the
                        specified strokes. When this value is nil, this method
                        uses the poly view’s default recognition settings.

Recognize
Recognize(strokes, config, doGroup)
Recognizes the strokes using the specified recConfig frame and returns a
correction information frame.
strokes                 An array of stroke bundles (as returned by the
                        ExpandUnit function), or compressed ink (as returned
                        by the GetInkAt function), in which each element of
                        the array contains the strokes for a single word.
config                  The recConfig frame to be used by this function.
doGroup                 The value true specifies that the strokes are to be
                        regrouped as part of the recognition process. The value
                        nil specifies that the grouping specified by the stroke
                        bundle or ink bundle is to be retained.

[p. 8-91]
Dictionary Functions
These functions allow you to look up words in the built-in dictionaries, to
manipulate the review dictionary, and to work with your own custom
dictionaries.

GetRandomWord
GetRandomWord(minLength, maxLength)
Returns a string that is a word chosen at random from the common word
dictionary. The string returned by this function is at least minLength
characters long but not more than maxLength characters long. This function
does not return any word longer than 20 characters.
The GetRandomWord function uses random numbers generated by the
system to select words from the dictionary. To begin a new sequence of
random words, you must first initialize the random number generator using
the SetRandomSeed function. To repeat a sequence of words, pass to the
SetRandomSeed function the same argument that was used to generate the
original sequence of random words. You need only call SetRandomSeed
once to begin a new sequence of random words. For more information, see
the discussion of the SetRandomSeed function in Chapter 26, “Utility
Functions,” in Newton Programmer’s Guide.
minLength               The minimum number of characters in words returned
                        by this function.
maxLength               The maximum number of characters in words returned
                        by this function. This function does not return words
                        longer than 20 characters, regardless of the value
                        specified by this argument.

LookupWordInDictionary
LookupWordInDictionary(dictID, word)
Returns true if the specified word or an alternate capitalization form of the
word is present in the specified dictionary. This function returns nil if
the word is not found.

[p. 8-92]
Note
This function does not strip punctuation from word before
searching for it in the specified dictionary. ◆
dictID                  The dictionary identifier specifying the dictionary to be
                        searched.
word                    The string to be found in the specified dictionary. This
                        string must not contain more than 32 characters.

DeleteWordFromDictionary
DeleteWordFromDictionary(dictID, word)
Removes the specified word from the RAM-based dictionary indicated by
dictID, returning true if the word is removed and nil if it is not. A nil
result usually indicates that the specified word was not found in the
specified dictionary, but it also may indicate an error. For example, it is an
error to call this function on a static dictionary.
dictID                  The dictionary identifier specifying the dictionary to be
                        searched.
word                    The string to be removed from the specified dictionary.

NewDictionary
NewDictionary(dictionaryKind)
Creates a new RAM-based dictionary and returns a dictionary ID for it. The
dictionary ID is used in the other custom dictionary functions.
dictionaryKind          Specifies how the dictionary is to be used. Currently,
                        only the symbol 'custom has any meaning as an
                        argument to this function. If you pass 'custom, the
                        dictionary is used for recognition only in views where it
                        is specified in a dictionaries slot in conjunction with
                        the vCustomDictionaries view flag. For more
                        information, see “Using Your RAM-Based Custom
                        Dictionary” (page 10-28) in Newton Programmer’s Guide.

[p. 8-93]
Note
Although the token returned by the NewDictionary
function currently evaluates to an integer in the NTK
Inspector, the type of value returned by this function may
change on future Newton devices. Do not rely on the
NewDictionary function returning an integer. ◆

DisposeDictionary
DisposeDictionary(dictionary)
Deletes the specified RAM-based dictionary. This function’s return value is
unspecified.
dictionary              The dictionary to be deleted

AddWordToDictionary
AddWordToDictionary(dictionary, wordString)
Adds the specified word to the specified RAM-based dictionary, returning
true if the word was added successfully. If the word could not be added,
this function returns nil. This function does not strip punctuation before
adding wordString to dictionary.

IMPORTANT
Do not use the AddWordToDictionary function to add
words to the personal word list or user dictionary. Instead,
use the AddWord method of the ReviewDict object for this
purpose. ▲
dictionary              The dictionary to which this function adds the specified
                        string.
wordString              The string to be added to the specified dictionary. This
                        string must not contain more than 32 characters.

[p. 8-94]
GetDictionaryData
GetDictionaryData(dictionary)
Returns a binary object or virtual binary object representing the specified
dictionary’s word list. To save dictionary data in a soup, place the object that
this function returns in a slot in a frame that you add to a soup. For a code
example, see “Saving Dictionary Data to a Soup” (page 10-27) in Newton
Programmer’s Guide.
dictionary              The dictionary from which this function extracts data.

SetDictionaryData
SetDictionaryData(dictionary, binaryObject)
Retrieves dictionary data (words) from the specified binary object and loads
them into the specified dictionary. You can use this function to populate a
blank dictionary with dictionary items stored in a soup. This function’s
return value is unspecified.
dictionary              The dictionary into which this function loads data.
binaryObject            The binary object or virtual binary object from which
                        this function extracts data.

User Dictionary Functions and Methods
This section describes methods available from the review dictionary object in
the root view. You can send messages to this object to manipulate the user
dictionary and the expand dictionary.
You can use code similar to the following to get a reference to the review
dictionary object:

local reviewDict := GetRoot().reviewDict;

Note
Future versions of the system are not guaranteed to have
this slot. You must verify that the returned value is non-nil
before using it. ◆

[p. 8-95]
Open
reviewDict:Open()
Displays the Personal Word List slip. If there are items in the auto-add
dictionary, this method displays the Recently Written Words slip along with
the Personal Word List slip.

AddWord
reviewDict:AddWord(word)
Adds the specified word to the user dictionary. If the word is added
successfully, this method returns the value true. You must call the
SaveUserDictionary method to make changes persistent. If the word is
already in the user dictionary or one of the standard system dictionaries,
then the word is not added and the return value of this method is
unspecified.
This method updates the display in the Personal Word List slip automatically
if it is open. An undo action is posted for this operation. For performance
reasons, the dictionary is not flushed to the internal store for each word that
is added.
word                    The string to be added to the user dictionary. This string
                        may be capitalized or contain punctuation.

RemoveWord
reviewDict:RemoveWord(word)
Removes the specified word from the user dictionary. This method returns
true if the word was removed successfully; otherwise it returns nil. If the
Personal Word List is open, the display is updated automatically. An undo
action is posted for this operation. For performance reasons, the changed
dictionary is not written to the system soup; after calling this function, you
must call the SaveUserDictionary function to make dictionary changes
persist.

[p. 8-96]
word                    The word to be removed from the user dictionary. If this
                        string’s case does not match that of the string in the user
                        dictionary exactly the dictionary entry is not removed.

LoadUserDictionary
LoadUserDictionary()
Loads the review dictionary into RAM from the system soup.
Most flags that enable text recognition include this dictionary automatically
in the set of dictionaries available to the view performing text recognition.
Therefore, you usually do not need to call this function yourself—the system
calls it whenever the Personal Word List slip is opened or the system is reset.

SaveUserDictionary
SaveUserDictionary()
Writes the user dictionary to the system soup, saving any changes that have
been made to the dictionary. You must call this function to make review
dictionary changes persistent.

AddExpandWord
reviewDict:AddExpandWord(word, expandedWord)
Adds a word and its expanded version to the expand dictionary. The word
must be recognized before it can be expanded, so you must first invoke the
AddWord method to add the word to the user dictionary. If the word is not
already in the expand dictionary and can be successfully added, the
AddExpandWord method returns the value true; otherwise, its return value
is unspecified. If the Personal Word List slip is open, the display is updated
automatically. An undo action is posted for this operation. For performance
reasons, this method does not write the changed dictionary to the internal
store.
word                    The abbreviated version of expandedWord to be added to
                        the expand dictionary.
expandedWord            The word to be added to the user dictionary.

[p. 8-97]
GetExpandedWord
reviewDict:GetExpandedWord(word)
Looks for the specified word in the expand dictionary and returns the
expansion if the word is found. If the word is not found in the expand
dictionary, the return value of this method is unspecified.
word                    The word to be found in the expand dictionary.

LoadExpandDictionary
LoadExpandDictionary()
Loads the expand dictionary from the internal store into RAM.

SaveExpandDictionary
SaveExpandDictionary()
Writes the expand dictionary from RAM into the internal store.

Auto-Add Dictionary Functions and Methods
This section describes functions and methods you can use to manipulate the
auto-add dictionary. This dictionary is accessible from the root view. You can
use code similar to the following example to get a reference to this object:

local autoAdd:= GetRoot().autoAdd;

Note
Future versions of the system are not guaranteed to have
this slot. You must verify that the returned value is non-nil
before using it. ◆
This section describes messages you can send to this object to manipulate the
auto-add dictionary.

[p. 8-98]
Open
autoAdd:Open()
Displays the Recently Written Words slip.

AddAutoAdd
AddAutoAdd(word)
Adds the specified word to the auto-add and user dictionaries if the base
word (word without punctuation) is not present in the set of dictionaries
enabled by the vCharsAllowed flag. This function returns true when the
word is added successfully. You can determine the base word by passing
word to the LookupWord global function.
If the auto-add dictionary already contains the maximum number of words
allowed (currently 100), this function displays the notify icon, posts a notify
action and does not add the new word. For information about the notify icon
and notify actions, see “Additional System Services” (page 17-1) in Newton
Programmer’s Guide

Note
When the printed recognizer is enabled, new words are not
added to the user dictionary automatically. ◆

RemoveAutoAdd
RemoveAutoAdd(word)
Removes the specified word from the user and auto-add dictionaries.

User Configuration Functions
These functions allow you to manipulate recognition-related user
preferences data; for example, your application can use these functions to
save and manage recognition settings for multiple users. These functions are
supported only on version 2.0 of the Newton OS. These functions manage
only recognition-related user preference settings; they have no effect on any
other user preferences.

[p. 8-99]
GetUserSettings
GetUserSettings ()
Returns a frame containing the current user recognition settings. The frame
this function returns is suitable for use as the argument to the
SetUserSettings function. Do not modify the frame this function returns,
or rely on any values you may find in it. The format and vlaues in this frame
may change in future versions of the system.

SetDefaultUserSettings
SetDefaultUserSettings ()
Sets recognition-related user preference settings to their default
values.

SetUserSettings
SetUserSettings (savedSettings)
Sets user preferences for recognition as specified.
savedSettings           Recognition preferences frame returned by the
                        GetUserSettings function.
