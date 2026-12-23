# Newton Programmer's Reference 2.0, Chapter 11: Sound Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 11-1]
This chapter describes the data structures, the protoSoundChannel, ROM
        sounds, and sound functions in Newton system software.

Sound Data Structures
        Sound has two data structures: the sound frame and the sound result frame.
        Each structure is described in the following sections.

        Sound Frame
        The sound frame defines a sound and contains one or more of the slots listed
        here. If any single slot is not provided, its default value is used.

        Slot descriptions
        sndFrameType            Specifies the format of this sound frame. Currently,
                                Newton sound frames always have the symbol
                                'simpleSound in this slot; future Newton devices may
                                store other values here. Required.

[p. 11-2]
samples                  A frame of class 'samples containing the binary
                        sound data. The sound data must have been sampled at
                        11 khz or 22 kHz. Required.
samplingRate            A floating-point or integer value specifying the rate at
                        which to play back the sample data. The constants
                        kFloat11kRate and kFloat22kRate can be used to
                        specify standard rates of 11 kHz and 22 kHz,
                        respectively. If this slot is not provided, the default
                        value of 22 kHz is used.
compressionType
                        Currently, the value of this slot is always kNone,
                        indicating no compression.
dataType                Integer. Size of samples in bits. Optional. If present, it
                        must be 1 (k8Bit). If missing, k8Bit is assumed.
start                   Integer. Index of first sample to begin play. Optional. If
                        missing, 0 is assumed.
count                   Integer. Number of samples to play. If missing,
                        Length(samples) / (dataType/8) is assumed.
loops                   Integer. Number of times to repeat the sound. For
                        example, setting loops to 3 means play the sound a total
                        of four times. Optional. If missing, 0 is assumed.
You can invoke the following method, which provides status information
about the sound that was played.

Callback
Callback(state, result)
Invoked when the sound frame completes.
state                   State is one of the following:
                        0 =kSoundCompleted
                        1 = kSoundAborted
                        2 = kSoundPaused

[p. 11-3]
result                Result is an error code, if any.

         Sound Result Frame
         A sound result frame returns status information about a sound operation. It
         has the following slots:

         Slot descriptions
         sound                 Reference to the soundFrame that was paused,
                               stopped, or completed.
         index                 Index of the sample where the sound was paused or
                               stopped. This number will be between
                               soundFrame.start and (soundFrame.start +
                               soundFrame.count).

Protos
         Sound uses one proto: protoSoundChannel.

         protoSoundChannel
         The protoSoundChannel object provides methods that implement pause,
         playback, and callback of sounds. It also provides query methods that return
         whether the sound is running or paused.

         Open
         soundChannel:Open()
         Opens the sound channel. This method throws an|evt.ex.fr| exception if
         an error occurs; otherwise, it returns nil.

[p. 11-4]
Close
soundChannel:Close()
Closes the sound channel. This method throws |evt.ex.fr| exception if
an error occurs; otherwise, it returns nil.

Note
You must call Close; because, the sound channel is not
disposed of in garbage collection. ◆

Schedule
soundChannel:Schedule(soundFrameRef)
Queues soundFrame for play. This method throws an |evt.ex.fr|
exception if an error occurs; otherwise, it returns nil. As each sound
completes, the sound channel sends the Callback message to the
soundFrame (if defined).
soundFrameRef         The sound frame to be played. See “Sound Frame”
                      (page 11-1) for a list of slots and a description of the
                      Callback function.

Start
soundChannel:Start(async)
Starts the sound channel. The channel begins playing sound frames in the
order they were scheduled (see the previous description). This method
throws an|evt.ex.fr| exception if an error occurs; otherwise it returns
nil.
async                 A Boolean value of true or nil. If async is nil, the call
                      does not return until the entire play queue is empty (all
                      scheduled sounds have completed).

[p. 11-5]
Stop
soundChannel:Stop()
Stops the sound channel. The channel stops all scheduled sound frames,
including the currently playing one, if any. Throws an |evt.ex.fr|
exception if an error occurs. Returns a sound result frame (page 11-3)
indicating which sound frame was stopped, or nil if no sound was
currently playing. All scheduled sound frames complete (via the callback
function) with state 1 (kSoundAborted).

Pause
soundChannel:Pause()
Temporarily halts the current playback process in the specified sound
channel. If the sound channel is stopped when this message is sent, the
message starts the channel, pausing its operation at the beginning of the
sound data. If the sound channel is paused, the message resumes playback of
the sound.

IsPaused
soundChannel:IsPaused()
Returns true if the specified sound channel is paused; otherwise, returns
nil.

IsActive
soundChannel:IsActive()
Returns true if the channel is active (playing or paused); otherwise, returns
nil.

[p. 11-6]
Functions and Methods
        The functions and methods described in this section play sounds, generate
        telephone dialing tones, and allow you to get and set the playback volume.

        Dial
        Dial(numberString,where)
        Dials the specified telephone number synchronously as a deferred action,
        using the speaker or modem as specified. To dial asynchronously, use the
        global RawDial (page 11-7) function.
        This function always returns non-nil.
        numberString          A string specifying the number to dial. Acceptable
                              values for this string include only the digits 0-9, the
                              alphanumeric characters A-Z, and the special characters
                              *(asterisk), # (pound), - (dash) and, (comma). This
                              function maps alphabetic characters to the tones that a
                              standard telephone keypad generates for these
                              characters. The letters Q and Z, which are not present
                              on a standard telephone keypad, are mapped to the
                              digit 1. Note that the letters A - D do not generate the
                              specialized DTMF dialing tones used by some phone
                              systems; these letters are mapped to the tones that they
                              would produce on a standard telephone keypad. The
                              dash (-) character inserts a delay of 50 milliseconds
                              when dialing and the comma (,) character inserts a
                              delay of 500 milliseconds when dialing.
        where                 A symbol, either 'speaker or 'modem specifying
                              whether to dial through the speaker or modem,
                              respectively.
        For example:
        GetRoot():Dial("555-1212", 'modem)

[p. 11-7]
GetVolume
GetVolume()
Returns the current volume setting for sounds. This is an integer from 0-4.

PlaySoundSync
PlaySoundSync(soundFrameRef)
Plays a sound defined by the specified sound frame. The sound is played
synchronously; that is, the Newton stops everything it’s doing, plays the
sound, and then this function returns. This function always returns true.
soundFrameRef         The sound frame to be played. See “Sound Frame”
                      (page 11-1) for a list of slots.

Note
If you want to be notified when the sound completes, use the
sound channel interface instead. ◆

RawDial
RawDial(numberString, where)
Dials the specified telephone number asynchronously, using the speaker or
modem as specified.
This function always returns true.
numberString          A string specifying the number to dial. Acceptable
                      values for this string include only the digits 0-9, the
                      alphanumeric characters A-Z, and the special characters
                      *(asterisk), # (pound), - (dash), and (comma). This
                      function maps alphabetic characters to the tones that a
                      standard telephone keypad generates for these
                      characters. The letters Q and Z, which are not present
                      on a standard telephone keypad, are mapped to the
                      digit 1. Note that the letters A - D do not generate the
                      specialized DTMF dialtones used by some phone
                      systems; these letters are mapped to the tones that they

[p. 11-8]
would produce on a standard telephone keypad. The
                      dash (-) character inserts a delay of 50 milliseconds
                      when dialing and the comma (,) character inserts a
                      delay of 500 milliseconds when dialing.
where                 A symbol, either 'speaker or 'modem, specifying
                      whether to dial through the speaker or modem,
                      respectively.

SetVolume
SetVolume(volume)
Sets the output level for all sounds. The default level is 4, which is the
highest volume level. This function always returns nil.
volume                An integer value from 0 to 4, specifying the level at
                      which sound is to be played. The value 0 turns sound
                      output off completely and the value 4 specifies the
                      highest available sound output level.

PlaySoundAtVolume
PlaySoundAtVolume(soundFrameRef, volume)
Plays a sound defined by the specified sound frame. The sound is played
asynchronously; that is, this function returns immediately and the sound is
played as a background process. This function always returns true. The
sound sets the volume before playing and restores it when it is complete.
soundFrameRef         The sound frame to be played. See “Sound Frame”
                      (page 11-1) for a list of slots.
volume                An integer value from 0 to 4 specifying the level at
                      which sound is to be played. The value 0 turns sound
                      output off completely and the value 4 specifies the
                      highest available sound output level. If volume is nil,
                      the current sound volume is used.

[p. 11-9]
PlaySoundIrregardless
PlaySoundIrregardless(soundFrameRef)
Plays a sound, independent of the user sound preference settings (action and
pen sound effects). The sound is played asynchronously; that is, this function
returns immediately and the sound is played as a background process. This
function always returns true.
soundFrameRef         The sound frame to be played. See “Sound Frame”
                      (page 11-1) for a list of slots.

PlaySoundIrregardlessAtVolume
PlaySoundIrregardlessAtVolume(soundFrameRef, volume)
Plays a sound at the specified volume, independent of the user sound
preference settings (action and pen sound effects), and restores the sound
when it completes. The sound is played asynchronously; that is, this function
returns immediately and the sound is played as a background process. This
function always returns true.
soundFrameRef         The sound frame to be played. See “Sound Frame”
                      (page 11-1) for a list of slots.
volume                The volume at which to play the sound.

PlaySoundEffect
PlaySoundEffect(soundFrameRef, volume, type)
Plays the sound at the specified volume, if user preferences allow the sound,
and restores the sound volume when it completes.
volume                The volume at which to play the sound.
soundFrameRef         The sound frame to be played. See “Sound Frame”
                      (page 11-1) for a list of slots.
type                  Can be one of 'pen, 'alarm, or 'action.

[p. 11-10]
Clicker
        Clicker()
        Plays a different “click” sound each time you call it. Use this for pen sounds
        instead of PlaySound.

Sound Resources
        The system provides a number of sounds in ROM that are available to
        accompany various events; these sounds are referenced by the following
        constants.

        Note
        Don't rely on anything about these sound objects except
        being able to play them. Sound characteristics such as
        sampling rate and format, and the sounds themselves, will
        change in future system versions. ◆
        ROM_alarmWakeup
                              The sound played when the Newton powers on
                              automatically to display an alarm.
        ROM_click             The sound played when the user taps items such as
                              buttons and close boxes.
        ROM_crumple           The first sound played when deleting an item from the
                              Notepad; it accompanies an animated simulation of the
                              note being wadded into a ball.
        ROM_drawerClose
                              The sound played as the Extras Drawer closes.
        ROM_drawerOpen The sound played as the Extras Drawer opens.
        ROM_flip              The sound played when turning pages in a Book Maker
                              book.
        ROM_funBeep           The Trill sound in the user preferences Sound panel.

[p. 11-11]
ROM_hiliteSound
                      The sound played to indicate to the user that the
                      Newton device is in highlight mode, rather than inking
                      mode. This sound plays when the user presses the
                      stylus against the screen continuously; it is
                      accompanied by the display of the highlighting mark.
ROM_plinkBeep         The Xylo sound in the user preferences Sound panel.
ROM_simpleBeep The Bell sound in the user preferences Sound panel.
ROM_wakeupBeep The sound played when the Newton is powered on.
ROM_plunk             The second sound played when deleting an item from
                      the Notepad; it depicts the sound of the crumpled note
                      hitting the Trash.
ROM_poof              The sound played when an item is scrubbed; it
                      accompanies the animated cloud that depicts the item
                      “going up in smoke.”
