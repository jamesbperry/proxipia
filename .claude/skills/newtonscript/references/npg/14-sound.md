# Newton Programmer's Guide 2.0, Chapter 14: Sound

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 14-1]
This chapter describes how to use sound in your application and how to manipulate
Newton sound frames to produce pitch shifting and other effects.
You should read this chapter if you are attempting to use sound in an application.
This chapter provides an introduction to sound, describing:
■ sounds, sound channels, and sound frames
■ specific tasks such as creating a sound frame, playing a sound, and manipulating
sound frames
■ methods, functions, and protos that operate on sound
About Newton Sound 14
This section provides detailed conceptual information on sound functions and
methods. Specifically, it covers the following:
■ overview of sound and the sound channel
■ sounds related to user events
■ a brief description of the sound frame
■ new functions, methods, and messages added for NPG System Software 2.0, as
well as extensions to sound code
Newton devices play only sampled sounds; sound synthesis is not supported.
However, a number of built-in sounds are supplied in the Newton ROM that you
can use in your application. See “Sound Resources” (page 11-10) in the Newton
Programmer’s Reference for complete details. You can also use the Newton Toolkit
(NTK) to create custom sounds on desktop computers.
A Newton sound is represented as a sound frame. You can easily associate any
sound with a certain events or play sound frames programmatically. The system
allows you to play sound frames synchronously or asynchronously.

[p. 14-2]
All operations on sound frames are created by sending messages to a sound
channel that encapsulates the sound frame and the methods that operate on it.
Sound channels can play sampled sounds starting from any point within the data.
For more advanced uses of sound you can open a sound channel which allows
multiple channels to play simultaneously, or multiple sounds to be queued in a
single channel. You use a sound channel by sending messages to a sound channel
frame. Additionally, playback can be paused at any point in the sample data and
later resumed from that point.
Sound channels have the following characteristics:
■ There is no visual representation of a sound to the user.
■ Sound channels must explicitly be created and destroyed.
The creation and disposal of sound channels follow this model:
■ To create a sound channel, you send the Open message to a sound channel frame.
■ To dispose of the sound channel, you send the Close message to it.
Event-related Sounds 14
Views can play sounds to accompany various events. For example, the system
plays certain sounds to accompany user actions such as opening the Extras Drawer,
scrolling the Notepad, and so forth.
Sounds in ROM 14
The system provides a number of sounds in ROM that are played to accompany
various events. See “Sound Resources” (page 11-10) in the Newton Programmer’s
Reference for complete details.
Sounds for Predefined Events 14
All views recognize a set of predefined slot names that specify sounds to
accompany certain system events. To add a ROM-based sound to one of these
events, store the name of the ROM-based sound in the appropriate view slot.
The following predefined slots can be included in views to play event-related sounds:
showSound The sound is played when the view is shown.
hideSound The sound is played when the view is hidden.
scrollUpSound The sound is played when the view receives a
ViewScrollUpScript message.
scrollDownSound
The sound is played when the view receives a
ViewScrollDownScript message.

[p. 14-3]
For example, to play a sound in ROM when the view opens, place its name in the
view’s showSound slot.
In fact, all ROM_soundName constants are pointers to Newton sound frames stored
in ROM. Instead of using one of these constants; however, you can store a Newton
sound frame in a slot, causing the sound stored in that frame to play in
accompaniment to the event associated with that slot. The next section describes
the format of a Newton sound frame.
Sound Data Structures 14
Three data structures are related to sounds: a sound frame, a sound result frame,
and a protoSoundChannel.
A sound frame stores sound sample data and additional information used internally
by the system. A sound result frame returns information to the sound frame when
the sound channel stops or pauses. Like any other frame, a sound frame and sound
result frame cannot be greater than 32 KB in size. See “Sound Data Structures”
(page 11-1) in the Newton Programmer’s Reference, for a complete list of slots
required by for both types of frames.
The protoSoundChannel provides methods that implement pause and playback
of sounds and completion callbacks. It also provides query methods that return
whether the sound is running or paused.
If you are providing custom sounds, you can store them as virtual binary objects.
An example of storing a sound as a VBO is given in Chapter 11, “Data Storage and
Retrieval.”.
Compatibility 14
Sound frames have been extended so that those in version 1.x can be played
without modification by devices based on version 2.0 of the Newton ROM. Not all
Newton 2.0 sound frames can be played by older Newton devices.
Two new functions have been added: PlaySoundAtVolume and
PlaySoundIrregardless. PlaySoundAtVolume plays a sound specified by
the sound frame at a specific volume level. PlaySoundIrregardless plays a
sound no matter what the user’s settings are.

[p. 14-4]
Using Sound 14
This section describes how to use sound to perform specific tasks. See Newton
Toolkit User’s Guide for descriptions of the functions and methods discussed in
this section.
Creating and Using Custom Sound Frames 14
The following information applies to the Mac OS version of NTK. The Windows
version differs; see the Newton Toolkit User’s Guide for details.
The compile-time functions GetSound and GetSound11 allow you to use the
Newton Toolkit to create Newton sound frames from Mac OS 'snd ' resource
data. This section summarizes the main steps required to create custom sound
frames from Mac OS'snd ' resources in NTK; for a complete discussion of this
material, see the Newton Toolkit User’s Guide.
Follow these steps to add a custom sound to your application:
1. Include the sound resource file in your application’s NTK project.
2. In your application, create an evaluate slot to reference the sound frame through
a compile-time variable.
3. In your Project Data file
n Open the sound resource file with OpenResFile or OpenResFileX.
n If using OpenResFileX, store the file reference it returns.
n Use the functions GetSound11 or GetSound to obtain the sound frame.
n Use a compile-time variable to store the sound frame returned by GetSound
or GetSound11.
n Use the function CloseResFile or CloseResFileX, as appropriate, to
close the sound resource file. If you use the CloseResFileX function, you
need to pass as its argument the saved file reference originally returned by
OpenResFileX.
4. In your application
n Set the value of the evaluate slot to the name of the compile-time variable
that stores the sound frame.
n Pass the name of the evaluate slot as the argument to the PlaySoundSync
function. These run-time functions play sound from anywhere in your code.

[p. 14-5]
Creating Sound Frames Procedurally 14
To create a sound frame, you usually need to create a copy of the sound frame you
wish to modify. Because you cannot modify sound frames in ROM, you must copy
the sound frame in order to modify the binary
sample data.
Cloning the original version of a sound frame you want to modify also allows you
to reset values to their original state and provides a means of recovering the original
sound frame easily if an operation fails.
Cloning Sound Frames 14
You can use the Clone function to make a modifiable copy of the sound frame by
passing the frame or its reference to Clone and saving the result in a variable, as in
the following example:
clonedSound := clone(ROM_simpleBeep);
This technique is an extremely efficient means of creating a modifiable sound
frame, because the copy created is a shallow clone; that is, the cloned frame
clonedSound does not actually store a copy of the ROM_simpleBeep binary
data. Instead, the clonedSound frame stores a pointer to the ROM data in its
samples slot. Thus, the clonedSound frame is fairly lightweight in terms of
overhead in the NewtonScript heap.
Playing Sound 14
Newton system software plays sound in two ways. The first is to use the global
sound functions PlaySoundAtVolume or PlaySoundIrregardless. The
other way is to instantiate a sound playback channel and send messages to it. Each
approach has benefits and drawbacks. Using the global functions is the simplest
and most efficient approach, but it offers less control than sending messages to a
sound channel.
Sound channels are appropriate for applications that require greater control over
playback, such as one that allows pausing playback and sound completion. Sound
channels are also useful for games, which might require having many sounds
available on short notice or playing multiple sounds at the same time.
Using a Sound Channel to Play Sound 14
Using a sound channel to play a sound is accomplished by creating a sound
channel and sending the Start message to it.

[p. 14-6]
Creating a Sound Channel for Playback 14
You create a sound channel by sending it the Open function.
The code that creates a sound channel for playback might look like the
following example:
mySndChn := {_proto:protoSoundChannel};
mySndChn:Open();
Playing Sounds 14
Once you create the sound channel, you can use any of the following methods to
control the sound.
Schedule—queues the sound for play.
Start—starts playing the sounds in the order that they were scheduled.
Stop—stops all scheduled sounds including currently playing sounds, if any.
Pause—temporarily stops the current playback process in the specified
sound channel.
IsPaused—checks to see if the sound channel is paused.
IsActive—checks to see if the sound channel is playing.
Deleting the Sound Channel 14
When finished with the sound channel, you need to dispose of it by sending the
Close message to it. Most applications can dispose of the sound channel as soon
as playback is completed; the callback function associated with a sound frame is an
appropriate way to send the Close message to the channel.
Note
The system sound channel is never automatically disposed of even
if the sound channel frame is garbage collected. You must send
the Close message to the channel to dispose of the system
sound channel. ◆
Playing Sound Programmatically 14
You can use any of the global functions to play sound programmatically. For
example, you might want to play a sound when the user taps a button, or when
a lengthy operation is complete. Sounds can be played synchronously or
asynchronously, as described in the following section.

[p. 14-7]
Synchronous and Asynchronous Sound 14
When a sound is played asynchronously, the playback can be intermixed with other
tasks because the system does not wait for the sound to finish before beginning
another task (such as updating the user interface, allowing user feedback; for
example with buttons, or playing a subsequent sound).
When playback must be allowed to complete, use the PlaySoundSync,
PlaySoundAtVolume, or PlaySoundIrregardless to guarantee
uninterrupted playback. Synchronous playback is generally preferred unless the
sound is so long as to be tedious or the application requires a high degree of
responsiveness to the user. The NewtonScript interpreter can do nothing else until
it completes synchronous playback.
Both approaches have benefits and drawbacks: synchronous playback can block
other NewtonScript code from running when it’s inconvenient to do so; on the
other hand, asynchronous playback is never guaranteed to complete. Your use of
synchronous or asynchronous sound playback depends on your application’s needs.
Differences Between Synchronous Asynchronous Playback 14
The following code example demonstrates the difference between asynchronous
playback and synchronous playback. To hear the demonstration of the two types
of sound playback, type following code example into the Inspector as it is shown
here, select all of these lines, and press Enter:
print ("Synchronous sound demo");
call func()
begin
for i := 0 to 20 do
PlaySoundSync(ROM_simplebeep);
end with();
print ("Async sound demo");
call func()
begin
for i := 0 to 20 do
PlaySoundSync(ROM_simplebeep);
end with();
The synchronous sound playback example plays the ROM_simplebeep sound
twenty times; the sound plays its entire length each time. Twenty repetitions may
seem a bit laborious until you hear how quickly the same calls are made in
asynchronous mode.
Note that the asynchronous version can call the sound chip so fast that the sound
does not have enough time to finish playing; as a result, part of the playback is

[p. 14-8]
clipped off with each new call to the PlaySoundSync function. In fact, it’s likely
that you won’t hear twenty sounds in the asynchronous playback demo; the calls
occur faster than the Newton sound chip can respond.
About the Sound Chip 14
The Newton sound chip requires about 50 milliseconds to load a sound and begin
playing it. It also requires about 50 milliseconds to clear its registers and ready
itself for the next call after playback completes. Although most applications are not
affected by this timing information, it is included for interested developers, along
with the caveat not to rely on the ramp-up and ramp-down times specified here
because they may change in future Newton devices.
Generating Telephone Dialing Tones 14
Applications can use the Dial view method and the RawDial global function to
generate telephone dialing tones from NewtonScript. It is strongly recommended
that you use these functions rather than attempt to generate dialing tones yourself.
These functions produce dialing tones that meet the standards for all countries in
which Newton devices are available, sparing the application developer the effort of
dealing with widely varying telephone standards.
If you need to perform other actions while generating dialing tones, such as posting
status messages as various parts of the phone number are dialed, you can use the
global function RawDial to dial asynchronously. The RawDial function accepts
the same arguments as the Dial method; however, it dials asynchronously.
Note that both dialing functions map alphanumeric characters to the dialing tones
that a standard telephone keypad produces for these characters. Standard telephone
keypads do not implement the letters Q and Z; the Dial method and RawDial
function map these letters to the tone for the digit 1. Pound (#) and asterisk (*)
characters are mapped to the same tones that a standard telephone keypad provides
for these characters.
Certain phone systems, such as those used for PBX and military applications, also
generate special tones (DTMF dialing tones) for the letters A–D. Because the
Newton ROM does not generate these special tones, its dialing functions map the
characters A, B, C, and D to the tones they generate on a standard telephone keypad.
Advanced Sound Techniques 14
This section describes advanced techniques for manipulating the sound frame or its
playback. The topics discussed include pitch shifting and manipulating sample data
to produce altered sounds.

[p. 14-9]
Pitch Shifting 14
In general, you can set the value of a sound frame’s samplingRate slot to any
float value less than that specified by the kFloat22kRate constant. However, this
usually results in poor sound quality. What generally works best is to take an 11
kHz sound and play it at some higher rate. Of course, 22 kHz sound resources
cannot be played at any higher sampling rate.
You can experiment with pitch shifting by playing sounds in the Inspector using
the PlaySoundSync function. You can use any of the ROM sounds or your own
custom sounds. The following example shows how to shift a sound’s pitch by
altering the value of the sound frame’s samplingRate slot. Remember when
setting this slot that samplingRate must be a value of type float.
// keep a copy of original for future use
origSound := clone(ROM_simpleBeep);
// make a copy to modify
mySound := Clone(origSound);
// play the original sound
PlaySoundSync(mySound);
// play at half original pitch
mySound.samplingRate := origSound.samplingRate/2;
PlaySoundSync(mySound);
// note how easily we can return to normal pitch
mySound.samplingRate := origSound.samplingRate;
// play at twice speed
mySound.samplingRate := origSound.samplingRate*2;
PlaySoundSync(mySound);
By using the output from a control view to alter the value of the sound frame’s
samplingRate slot, you can allow the user to interactively modify the pitch of
playback. The following example code changes the value of the samplingRate
slot according to the setting of a protoSlider view:
theSlider.changedSlider := func()begin
if viewValue = maxValue then
mySound.samplingRate := originalRate
else mySound.samplingRate := (viewValue*1.01);
PlaySoundSync(mySound);
end

[p. 14-10]
For an example that uses output from a view based on the protoKeypad
prototype, see the Newton DTS sample code on this topic.
Manipulating Sample Data 14
This section describes how to use the utility functions ExtractByte and
StuffByte to manipulate individual bytes in sound sample data. Because of
performance considerations, you’ll want to manipulate sample data on the Newton
only when it’s absolutely necessary. Even simple operations, like the example here,
can take a long time to perform on a relatively small sound sample.
The following example, extracts bytes from the end of the sample data and adds
them to its beginning, thus reassembling the samples in reverse order to create a
“backwards” sound.
// backwardSound is a slot in the app’s base view
// if it’s nil then create the backward sound
if (not backwardSound) then
begin
// get a frame to work with
backwardSound := deepclone(ROM_funbeep);
// a var to store the modified sample data
local sampleHolder := Clone(backwardSound.samples);
local theSize := Length(sampleHolder) -1 ;
// Copy bytes from one end of the binary object
// to the other.
for i := 0 to theSize do
StuffByte(backwardSound.samples,i,
ExtractByte(sampleHolder,theSize-i));
end;
A better solution is to provide the backwards sound as a resource that can be
played just like any other sound; a number of sound editors are available to create
such a resource on a desktop computer.

[p. 14-11]
Summary of Sound 14
Data Structures 14
SndFrame Structure 14
mySndFrame := {
_proto: mySndFrame,
sndFrameType : symbol, // specifies format
samples : frame, // contains sampled binary data
samplingRate : integer /floating point, // specifies playback rate
compressionType : integer, // indicates no compression
dataType : integer, // indicates size of sample in bits
start : integer, // index of first sample to play
count : integer, // number of samples to play
loops : integer, // time to repeat sound
Callback : function, // indicates the state of the sound
SndResult Structure 14
mySndResult := {
_proto: mySndResult,
sound : integer, // reference to soundFrame that was paused
index : function, // index of sample that was paused/stopped
Protos 14
protoSoundChannel 14
aProtoSoundChannel := {
_proto: protoSoundChannel,
Open : function, // opens sound channel
Close : function, // closes sound channel
Schedule : function, // queues sound for play
Start : function, // starts sound channel
Stop : function, // stops sound channel
Pause : function, // pauses playback
IsPaused : function, // checks if sound channel is paused
IsActive : function, // checks if sound channel is active
...
}

[p. 14-12]
Functions and Methods 14
view:Dial(numberString,where)
GetVolume()
PlaySoundSync(soundFrameRef)
RawDial(number, where)
SetVolume(volume)
PlaySoundAtVolume(soundFrameRef, volume)
PlaySoundIrregardless(soundFrameRef)
PlaySoundIrregardlessAtVolume(soundFrameRef, volume)
PlaySoundEffect(soundFrameRef, volume, type)
Clicker()
Sound Resources 14
ROM_alarmWakeup // alarm sound
ROM_click // click sound
ROM_crumple // paper crumpling sound
ROM_drawerClose // drawer closing sound
ROM_drawerOpen // drawer opening sound
ROM_flip // page flipping sound
ROM_funBeep // trill sound
ROM_hiliteSound // squeek sound
ROM_plinkBeep // xylo sound
ROM_simpleBeep // bell sound
ROM_wakeupBeep // power on sound
ROM_plunk // paper hitting trash sound
ROM_poof // puff of air sound

About Filing 15-1
