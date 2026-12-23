# Newton OS 2.1 Engineering Documents, Chapter 7: Newton OS 2.1 Sound ERS

> Source: Newton OS 2.1 Engineering Documents (Apple, preliminary draft, Oct 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 7-1]
This document describes the developer API for the Newton OS 2.1 Sound
Manager, including the sound input interface, and improvements to
playback and sound compression.
Terminology 7
channel A virtual connection to specific piece of sound hardware.
sample Sound consisting of sound (ADC) samples. The
Runt-based products use the same sample format as
Macintosh (8 bit unsigned). Voyager-based products
use 16-bit linear (signed) samples.
volume A value used to specify the loudness for a sound. The
1.x interfaces support integer volumes 0 through 4, (0 =
quiet; 4 = maximum volume). The 2.0 interfaces
support real volumes in the volume slot of a sound
frame, which correspond to dB levels. A large negative
value corresponds to silence, and 0.0 corresponds to full
volume. The Newton OS 2.1 interfaces add a dB based
system volume (Get/SetSystemVolume).

[p. 7-2]
User Interface 7
Other than support for hardware volume control, there is no direct user
interface for sounds, apart from the sound and alarms prefs panel, and the
volume control in the Extras Drawer.
Developer Interface 7
This section reprises the 2.0 sound interface and its predecessors, then
describes the Newton OS 2.1 enhancements and extensions to the 2.0
interface.
Sound Interface in 1.x Systems 7
The following functions are supported as documented in Newton
Programmer’s Reference 2.0:
PlaySound(soundFrame);
PlaySoundSync(soundFrame);
GetVolume();
SetVolume(volume);
Note
PlaySound honors user preferences settings for pen, alarm
and action sound effects by comparing the sound frame
passed as its argument to the "typical" sound effects; for
example, PlaySound(ROM_click) is silent when “pen sound
effects” are turned off. This behavior can produce
unfortunate side-effects, the most notable being that
GetRoot():SysBeep() does nothing when beepSound is the
same as alarmSound and alarm sound effects are disabled. ◆

[p. 7-3]
Sound Interface in 2.0 Systems 7
The functions described in this section can be used to overcome the
limitations described in “Sound Interface in 1.x Systems” (page 7-2). These
functions allow you to play sounds at specific volumes easily, or to play
system sounds without regard to the current user preference settings that
govern system sound effects.
PlaySoundAtVolume 7
PlaySoundAtVolume(soundFrame, volume)
Plays the soundFrame at the specified volume. If volume is nil, it uses the
current sound volume. This function calls PlaySound, so it is subject to the
same limitations as PlaySound (see Note: above).
PlaySoundIrregardless 7
PlaySoundIrregardless(soundFrame)
Plays the specified sound frame, ignoring the user sound prefs settings, thus
always using the system volume.
PlaySoundIrregardlessAtVolume 7
PlaySoundIrregardlessAtVolume(soundFrame, volume);
As PlaySoundIrregardless at the specified volume. If volume is nil, it uses
the current system volume. This function does not call PlaySound.
PlaySoundEffect 7
PlaySoundEffect(soundFrame, volume, type);
Plays the sound specified by soundFrame at the volume specified by volume
if user prefs allow the sound type. Type can be one of 'pen, 'alarm, or 'action,
checked against userConfig slots 'penSoundEffects, 'alarmSoundEffects,
'actionSoundEffects respectively. If volume is NIL, the system volume is
used. This function is preferred to all other versions of PlaySound for
playing sound effects.
If type is not 'pen, 'alarm, or 'action, then the sound is always played at the
specified volume (same as PlaySoundIrregardlessAtVolume).

[p. 7-4]
Clicker 7
Clicker()
Plays various "click" sounds. Use this for pen sounds instead of
PlaySound(ROM_click).
Sound Interface for Newton OS 2.1 7
Support for hardware volume control has been added to the system. When a
particular system has hardware volume control, the volume parameters for
all sound calls are ignored.
GetSystemVolume 7
GetSystemVolume()
Returns the system volume in decibels.
SetSystemVolume 7
SetSystemVolume(volume)
Sets the system sound output level as specified and returns the output level
that was actually set. Most hardware supports only a few distinct volume
levels. This call sets system volume to the level nearest that supported by
the current sound driver. If the hardware supports a hardware volume
control, this function returns the hardware volume control’s current setting.
(Basically it turns into a GetSystemVolume(..) call.
volume Sound output level to set, expressed in decibels.
For more information, see the descriptions of new slots added for Voyager
sound support, as described in “Sound Frame Format” (page 7-7).
For information on sound input, see “Sound Input” (page 7-12).
GetSoundFrame 7
GetSoundFrame(name)
GetSoundFrame is a new build-time function available for retrieving
sounds. The calling convention is exactly the same as GetSound and
GetSound11. GetSoundFrame returns a sound frame in whatever format is

[p. 7-5]
specified in the source sound resource. The old routines hard-wired the
sound frame to a specific sample size and sample rate. GetSoundFrame(...) is
capable of loading sounds other than 22khz and 11khz sounds. It can
theoretically load any type of sound source. The Newton, of course, will
only play certain kinds of sounds. This call should be added to the platform
file.
protoSoundChannel 7
The protoSoundChannel system prototype supplies the methods described
in this section.
Open 7
soundChannel:Open()
Open the sound channel. This method allocates the TUSoundChannel for
this channel. Throws |evt.ex.fr| if an error occurs. Returns nil.
soundChannel A frame having a _proto slot that references the
protoSoundChannel system prototype.
Close 7
soundChannel:Close()
Closes the sound channel. This method deletes the TUSoundChannel
allocated for this channel. Throws |evt.ex.fr| if an error occurs. Returns nil.
soundChannel A valid sound channel object created by the Open method
of the protoSoundChannel system prototype.
◆ WARNING
The memory allocated for a sound channel is not released
when the soundChannel frame is GC'd. You MUST call the
Close method explicitly to avoid memory leaks. ◆

[p. 7-6]
Schedule 7
soundChannel:Schedule(soundFrame)
Queues the soundFrame for play. Throws |evt.ex.fr| if an error occurs.
Returns nil. If the soundFrame defines a callback function, the sound channel
sends the callback message to the soundFrame when play completes.
Start 7
soundChannel:Start(async)
Starts the sound channel. The channel will begin playing sound frames in
the order they were scheduled (see below). Throws |evt.ex.fr| if an error
occurs. Returns nil.
async Pass non-nil to play sounds asynchronously. If this
value is nil, control does not return until the entire play
queue is empty (all scheduled sounds complete).
Stop 7
soundChannel:Stop()
Stops playing the current sound, if any, and sends a callback message (state =
1 (kSoundAborted)), if defined, to each sound frame in the specified
channel’s queue. When this method returns, all scheduled sounds will have
received a callback message, and the queue will be empty. Throws
|evt.ex.fr| if an error occurs. Returns a sound result frame (page 7-9)
indicating which sound frame was stopped, or nil if no sound was currently
playing.
Pause 7
soundChannel:Pause()
Temporarily suspends play in progress or resumes play already paused.
Throws |evt.ex.fr| if an error occurs. Returns a sound result frame
(page 7-9) indicating which sound frame was stopped, or nil if no sound was
playing when the Pause message was sent to soundChannel. Scheduled
sounds are unaffected.

[p. 7-7]
SetVolume 7
soundChannel:SetVolume(volume)
Sets playback level for the specified channel.
volume An integer or NIL. Values 0, 1, 2, 3, or 4 correspond to
decibel levels -∞ dB, -18 dB, -6 dB, -3 dB, or 0 dB (unity
gain) respectively. If volume is NIL, then the "master"
volume is set (the driver's preferred volume).
GetVolume 7
soundChannel:GetVolume()
Returns the specified channel’s current playback volume, expressed in
decibels. The integer return values 0, 1, 2, 3, and 4 correspond to decibel
levels -∞ dB, -18 dB, -6 dB, -3 dB, and 0 dB (unity gain) respectively. This
mehod returns nil when the channel does not specify its own volume but
instead inherits it from user preference settings (the default behavior).
IsPaused 7
soundChannel:IsPaused()
Returns TRUE if the channel is paused, nil otherwise.
IsActive 7
soundChannel:IsActive()
Returns TRUE if the channel is active (playing, recording or paused), nil
otherwise.
Sound Frame Format 7
A sound frame may have the following slots:

[p. 7-8]
Slot descriptions
sndFrameType Symbol specifying the type of sound frame. The
'simpleSound symbol indicates a standard sound,
while the 'codec symbol indicates a compressed sound.
samples Required. Binary of class 'samples. Contains the sound
samples.
samplingRate Optional. Real or Integer value describing the sampling
rate of data in the samples slot. (8000.0, 11013.21586,
and 22026.43172 are common values). If missing, the
sound channel assumes 22026.43172. For more
information, see the description of the
recordingQuality slot in the system’s user
configuration data.
compressionType Optional. Integer. Encoding format of samples. If
present, it must be kSampleStandard (0),
kSampleLinear (6), or kSampleMuLaw (1). If missing,
kSampleStandard is assumed.
dataType Optional. Integer value specifying the size of samples in
bits. If present, it must be 8 (k8Bit) or 16 (k16Bit). If
missing, k8Bit is assumed.
Note
Older versions of NTK generate sound frames having the
value 0 (zero) in the dataType slot. The Sound Manager
assumes 0 (zero) is the same as 8 (k8Bit). ◆
volume Optional. Integer or real value specifying the volume
level at which to play this sound. If missing, the
channel's volume setting is assumed. Note that if
volume is an integer it must have the value 0, 1, 2, 3, or
4 corresponding to decibel levels -∞ dB, -18 dB, -6 dB, -3
dB, or 0 dB (unity gain) respectively. If volume is real, it
is treated as the actual dB level, and should be negative.
This value overrides the system volume and the channel
volume—including values set by functions such as
PlaySoundAtVolume and sound channel methods such

[p. 7-9]
as SetVolume. If the system has a hardware volume
control, the hardware control overrides everything else.
start Optional. Integer value that is the index of the first
sample toplay. When this value is missing, 0 is
assumed. Omit this slot in sound frames used for
recording.
count Integer that is the number of samples to play. When this
value is missing, Length(samples) / (dataType/8)
is assumed. Omit this slot in sound frames used for
recording.
loops Optional. Integer that is the number of times to repeat
the sound. (i.e., setting loops to 3 causes the sound to
play a total of four times). When this value is missing, 0
is assumed. There is no way to specify continuous play.
Omit this slot in sound frames used for recording.
callback Optional function object executed when the sound
frame completes. This function must be of the form
func (state, result) begin ... end;
state The state of the sound channel when the
callback was executed. Values are:
0 = kSoundCompleted
1 = kSoundAborted
2 = kSoundPaused
result An integer error code, if present. For a
listing of possible values, see “Sound
Manager Error Codes” (page 7-11).
Sound Result Frame Format 7
A sound result frame holds the following slots:
Slot descriptions
sound The sound frame that was paused, stopped, or
completed.

[p. 7-10]
index Integer value that is a zero-based index into the sample
slot. This value describes where in the sample data the
sound channel was paused or stopped. The following
inequality is always true:

[p. 7-11]
soundFrame.start > soundFrame.index < (soundFrame.start + soundFrame.count).
Sound Manager Error Codes 7
This section lists error codes returned by the Sound Manager and describes
possible causes for each.
kError_Snd_Generic
Error scheduling node
Codec channel aborted
No driver found
Channel open; no sound port
Attempt to do synchronous input
kError_Snd_Bad_Msg
Internal sound manager error
kError_Snd_Not_Played
All Sound stopped (power off or other problem)
kError_Snd_Busy
Internal resource conflict
kError_Snd_Record_Busy
Internal resource conflict
kError_No_Samples_Given
Start called with nothing scheduled
Cancel called for nonexistent node
Codec called with zero-length samples
kError_Unsupported_Snd_Configuration
Unable to create codec
Bad value for sndFrameType slot
Bad value for compressionType slot
Bad value for dataType slot
Invalid samplingRate slot
Input not implemented on target hardware
Driver doesn't support output

[p. 7-12]
Driver doesn't support input
kError_Snd_Channel_Closed
Channel aborted (kChannelAborted returned to frame
callback)
Channel stopped (returned to frame callback)
Attempt to make call to closed channel
Unable to start channel
Unable to pause channel
Unable to schedule block
Unable to cancel channel
Unable to stop channel
kError_Snd_Cancelled
Channel cancelled (frame callback)
Channel aborted (frame callback)
Compatibility Information 7
No problems or issues expected. Eveything that worked on 1.x and 2.0
should work on Newton OS 2.1. Newton OS 2.1 sound frames are
backwards compatible, although sounds created using the Voyager data
format (16-bit linear) will not play on Runt-based units.
Sound Input 7
There are four main components to sound input: the NewtonScript API for
recording and storing sound; the Sound Manager and driver support that
implements the API; SoundRecorder, the UI element that lets you control
recording and playback; and SoundPaper, the UI element that lets you store
and organize pieces of recorded sound.

[p. 7-13]
NewtonScript Interface 7
The interfaces for recording are nearly identical to the sound channel
interfaces for playback. The protoSoundChannel frame and
protoSoundFrame have both been extended to support recording.
Because recording requires some UI to start and stop the recording process,
there is no simple interface for recording equivalent to PlaySound(). You
must create a new sound channel to do recording, and call open, schedule,
start and stop.
Generally, here is how you do a recording using a sound channel. First
create a new sound channel, using newRecording. Next, open the sound
channel by sending it the open message. Create a new block of memory for
it to record into by sending the newInputBlock message, which returns a
soundFrame, and then schedule it using the schedule message. Once a
soundFrame is scheduled, you can start the recording by sending the start
message to the sound channel.
After you have sent the start message, there will be about a 1/2 second delay
while the sound hardware powers up. Eventually we will probably play a
record beep during that interval.
The sound manager then records sound into the scheduled soundFrame.
Once the provided buffer is full (default size 64K), it looks to see if there is
another scheduled soundFrame to continue recording into. It calls the
callback provided by the first soundFrame, then it continues recording into
the next soundFrame. It is the application's job to ensure that enough
soundFrames are scheduled to keep up with it. In the soundRecorder, after
starting the sound channel, I schedule the second soundFrame immediately,
and then schedule one additional new one when an old one is filled up.
It is the application's responsibility to keep track of which sound frames have
been created and scheduled, and to update the size of the final sound block
when the stop button is pressed (see the return value of the stop function).

[p. 7-14]
Devices and Channels 7
We now support multiple output devices for playback, and multiple input
devices for recording. The system uses a default output device which can be
overridden by the channel. The system also uses a default input device
which can similarly be overridden by the channel.
Despite this flexibility, the hardware cannot send two simultaneous sounds
to different devices: all concurrent or overlapping output must go to the
same device(s). This means that if you have a sound playing on the external
speaker, and you request a sound on the internal speaker, it will be routed to
the external speaker instead. The same is true of input: all simultaneously
active input channels will have the same source.
The number of simultaneous sounds that can be played is limited by the
processing power of the CPU. On a 710, the number is about 4, depending
on the exact nature of the sound being played.
The current release supports the following output devices:
kDefaultDevice 0x00 // the internal speaker
kInternalSpeaker 0x01 // the internal speaker
kLineOut 0x08 // line out on the interconnect
and the following input devices:
kDefaultDevice 0x00// the internal microphone
kInternalMic 0x04// the internal microphone
kLineIn 0x10// line in on the interconnect
Notice that each device is represented by a single bit, so that the devices can
theoretically be OR'ed together. In the current release, we do not support
more than one input or output device at a time.
It is possible to have multiple recording sessions running simultaneously.

[p. 7-15]
Input Gain 7
While recording, you can specify an input gain, which is an amplification
applied to the incoming signal.
The input gain can have a value ranging from 0 to 255. If the input gain is 0,
then the incoming signal will not be amplified at all; if the input gain is 255,
then the signal will be amplified by an amount that the driver has
determined to be a maximum desirable amount. The middle value of 128 is
considered to be an "optimal" setting for normal use.
The behavior of the input gain can seem non-intuitive. The signal that comes
from the internal microphone is a very weak one, and the system relies on
the input gain to boost it to a level that you can hear. Thus, when you are
using the internal microphone and you set the input gain to 0, the recording
will be silent. The signal that comes from the line-in jack, however, is much
stronger. When the input gain is set to 0, the recording is quite loud, which
you might not expect if you think about it as an input volume instead of an
input gain. In both cases, the default value of 128 instructs the device to
amplify the signal to an "optimal" level.
We do not support a self-adjusting input gain.
ProtoSoundChannel 7
ProtoSoundChannel has been modified to support input. This section
describes the new slots and methods that have been added to
protoSoundChannel.
The following new slots have been added:
Slot descriptions
direction Indicates whether the soundChannel is to be used for
input or output. It can have two valid values: 'record or
'play. This is set to 'record by the :newRecording()
function. If this slot is invalid or nil, 'play is assumed.
outputDevice Specifies the device that is to be used for playback. If
nil, then playback is done on the device specified by the
userConfiguration slot of the same name. If that is nil,
then the internal speaker is used. The default

[p. 7-16]
outputDevice in protoSoundChannel is nil. Device
definitions are give above in the section on Devices and
Channels.
inputDevice Specifies the device that is to be used for recording. If
nil, then recording is done on the device specified by the
userConfiguration slot of the same name. If that is nil,
then the internal microphone is used. The default value
of inputDevice in protoSoundChannel is nil. Device
definitions are give above in the section on Devices and
Channels.
inputGain A value that specifies how much the input signal is to
be amplified before it is recorded. It can have a value
between 0 and 255, as described in the section on Input
Gain, above. If nil, then the inputGain specified by the
userConfiguration frame is used. If that is nil, then a
suitable default value is used. This value is used to
determine an initial value for input gain. Although the
SetInputGain functions (global and local) can change
the input gain for the channel, they will not change the
value of the inputGain slot.
inputBlockSize The allocation size used by newInputBlock when it
creates the VBO to record into. The default value is
65536. You can change the size, but the timing of the
sound manager may not work for sizes that are too
small.
The following new methods have been added to protoSoundChannel:
IsOpen 7
soundChannel:IsOpen()
IsOpen tests to see whether the sound channel is open, and returns true if it
is.

[p. 7-17]
NewRecording 7
soundChannel:NewRecording()
Creates a new protoSoundChannel frame that is properly initialized for
sound input. It is simply a protoSoundChannel that has its direction slot set
to 'record.
NewInputBlock 7
soundChannel:newInputBlock(callback)
Creates a new soundFrame, that has all its slots set up for recording speech
at an optimal combination of fidelity and compression. It allocates a VBO,
and stores it in the 'samples slot. This is where the recorded data is stored.
The size of the VBO is determined by the value of the inputBlockSize slot in
the channel, which defaults to 65536.
A newly created input block looks like this:
{
_proto: protoSoundFrame,
samples: vbo, // size determined by inputBlockSize
callback: callback, // specified by caller
dataType: k8Bit, // eight bits per sample
compressionType: kSampleMuLaw,// MuLaw encoded
samplingRate: 10800, // 10K samples per second
}
This is a reasonable default setting for voice recording. However, you
should not rely on these specific values. If you require specific settings, you
should override them yourself.
SetInputGain 7
soundChannel:setInputGain(gain)
Sets the amplification applied to the signal coming from the input device.
SetInputGain can only be called on open channels, or an error is thrown.
This method changes the input gain, in real time, of the current input
channel (and because the hardware supports only one input source at a time,
all other active input channels).

[p. 7-18]
This method does not change the value of the inputGain slot in the channel.
This value is assumed to be the default value used when the channel is
started.
gain The amplification to be applied to the input signal. For
information on values, see “Input Gain” (page 7-15).
GetInputGain 7
soundChannel:getInputGain()
Returns the gain currently used by the specified channel. The channel must
be open. For information on the meaning of values this method returns, see
“Input Gain” (page 7-15).
ProtoSoundFrame 7
ProtoSoundFrame is newly created for Newton OS 2.1. Not only does it
contain all the slots described as valid for 2.0 soundFrames, but it now has
some functions that make it easier to work with. Note that sound frames
that are not derived from ProtoSoundFrame will not support these functions.
GetSampleCount 7
soundFrame:GetSampleCount()
GetSampleCount returns the number of samples in the soundFrame. This is
based on the value of the length slot, if non-nil, or on the size of the samples
object otherwise.
GetSampleSize 7
soundFrame:GetSampleSize()
Returns the size of each sample, in bytes.

[p. 7-19]
GetSamplingRate 7
soundFrame:GetSamplingRate()
Returns the rate at which the data in the soundFrame was (or will be)
recorded.
GetPlayingTime 7
soundFrame:GetPlayingTime()
Returns the playing time of the sound, in seconds, as a floating point
number. This is useful for creating progress indicators for the sound.
SetRecordingLength 7
soundFrame:SetRecordingLength(numSamples, callback)
SetRecordingLength should be called after the user presses the stop button.
It sets the length slot to the indicated value, then it adds a deferred call to
actually set the length of the VBO. Since the functions above rely on the
length slot, and not the size, both GetPlayingTime and GetSampleCount will
both return correct values immediately after SetRecordingLength has been
called.
numSamples An integer expressing the number of samples to include
in the sound frame.
callback Callback function object executed when the SetLength
is actually completed. This may be necessary for an
interface in which the user can switch rapidly from
recording to playback. This slot may hold the value nil
or a callback function of the form
func () begin ... end;
MuLaw Compression 7
In addition to kSampleStandard (0) and kSampleLinear (6), a third
compressionType has been added: kSampleMuLaw (1). This
compressionType is used to compress voice data from 16 bits (returned by
the sound hardware) to 8 bits. When you specify kSampleMuLaw, you must
set dataType to k8Bit.

[p. 7-20]
Setting Global Sound Preferences 7
When optional override values are not specified in the sound channel,
default values are read from slots in the system’s user configuration data.
This data is soup-based, and therefore persists across application launches
and soft resets.
This section describes how to use the GetUserConfig and SetUserConfig
functions to access sound-related user configuration slots.
Getting and Setting Input Gain 7
To retrieve the global input gain value, pass the 'inputGain symbol to the
GetUserConfig function, as in the following example
GetUserConfig('inputGain)
The value returned is an integer between 0 and 255 that sound channels used
for input take as the default value of their inputGain slot. The default value
is 128.
To set the global input gain value, pass the 'inputGain symbol and the new
gain value to the SetUserConfig function, as in the following example
SetUserConfig('inputGain, gain)
This code sets the value used as the default value of inputGain slot in sound
channels used for input. If there are any active input channels, their input
gain will immediately be set to the specified value. The gain parameter must
hold an integer value between 0 and 255.
This call changes the value of the inputGain slot in the system’s user
configuration data, but not the value of the inputGain slots in any active
channels.

[p. 7-21]
Getting or Setting Default Input or Output Devices 7
GetUserConfig('inputDevice)
This code returns a constant representing the current default input device.
This default can be overridden by putting an inputDevice slot in your
protoSoundChannel. Device definitions are give above in the section on
Devices and Channels.
SetUserConfig('inputDevice, value)
This code sets a global that indicates the default input device used during
recording. It does not change the device for a currently recording input
channel.
GetUserConfig('outputDevice)
This code returns a constant representing the current default output device.
This default can be overridden by putting an outputDevice slot in your
protoSoundChannel. Device definitions are give above in the section on
Devices and Channels.
SetUserConfig('outputDevice, value)
This code sets a global that indicates the default output device used during
playback. It does not change the device for a currently playing output
channel.
UserConfiguration Slots 7
soundVolumeDb The current system sound volume, in decibels.
alarmVolumeDb The current system alarm volume, in decibels.
Rathe than accessing these slots directly, use the SetUserConfig function to
set their values. This function calls other functions necessary to make the
system use the new value.

[p. 7-22]
Sound Recorder and Player 7
The user controls recording using an on-screen recorder slip described in this
section.
The soundRecorder is a root child, so you can access it by calling
sr := getroot().soundRecorder;
If you want to open it to do a recording, call:
sr:OpenRecord(callback);
This sets up the recorder slip to do recording, and opens it on the screen.
When the user presses the close box to close the recorder, the callback is
called with a single argument, the array of soundframes that were allocated
as a result of recording.
To play a sound via the sound recorder slip, call:
sr:OpenPlay(soundFrame);
This sets up the recorder to play the specified soundFrame, and opens it on
the screen.

[p. 7-23]
After opening the recorder with either openPlay or openRecord, the
following slots in the base view can be changed to override the values in an
associated soundChannel or soundFrame.
fSoundFrameSlots may hold a frame that contains slots to be copied to the
sound frames for recording. For example:
fSoundFrameSlots:
{sndFrameType: 'simpleSound,
 samplingRate: 10800,
 compressionType: kSampleMuLaw,
 dataType: k8Bit
},
defines a frame that overrides the default values with
themselves. This frame can contain any slots that you
want copied to the sound frame.
fInputGain Sets the inputGain slot in the soundChannel
fInputDevice Sets the inputDevice slot in the soundChannel
fOutputDevice Sets the outputDevice slot in the soundChannel
ProtoRecorderEngine 7
••• to be supplied •••
This section is to contain a description of the protoRecorderEngine. This is a
base class that can be used to create custom recorders.
ProtoRecorderView 7
••• to be supplied •••
This section is to contain a description of the protoRecorderView. This proto
can be used to put an embedded recorder view within another view, as used
by SoundPaper.

[p. 7-24]
SoundPaper 7
A new type of stationery called SoundPaper provides a standard way for the
user to store and manipulate sounds. The user will create a new sheet of
SoundPaper by tapping the "New" button, and picking "Recording". This
sheet of paper displays a small microphone and some informational text, and
it also contains recorder controls. The user uses the recorder to record a
sound. The record button should be used to start a recording; the play
button is used to start playback; and the stop button is used to stop either
recording or playback. Once you start recording or playing, the record/play
button changes to a pause button. You can pause and resume recording/
playback using this button.
.
