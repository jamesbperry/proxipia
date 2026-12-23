# Newton Programmer's Guide 2.0, Chapter 17: Additional System Services

> Source: Newton Programmer's Guide, for Newton 2.0 (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 17-1]
This chapter discusses system services not covered elsewhere in this book. The
topics covered in this chapter are
■ Providing the capability to undo and redo user actions.
■ Using idler objects to perform periodic operations.
■ Using the notification service to respond to soup, folder, or user configuration
change messages.
■ Using the alerts and alarms service to display user messages and execute
callback functions at specified times.
■ Using progress indicators to provide user feedback.
■ Using the power registry to execute callback functions when the Newton is
powered on or off.
■ Using a custom help book to provide online help to the user.
If you are developing an application that utilizes any of these objects or services,
you should familiarize yourself with the material discussed in this chapter.
About Additional System Services 17
This section briefly describes the undo, idler objects, alerts and alarms, change
notification, progress reporting, and power registry services. These are discussed in
greater detail later in this chapter.
Undo 17
The Undo service is the mechanism the system provides for undoing and redoing
the user’s most recent action. From within each function or method that must
support Undo, your application registers a function object that can reverse the
actions of that function or method. This function object is called an undo action,
and is called when the user taps the Undo button. The undo action can then register

[p. 17-2]
a function object to redo the original function or method. Thus tapping the Undo
button twice completes an undo/redo cycle.
Undo Compatibility 17
The user interface standards for version 2.0 of the Newton operating system call for
the user’s second tap on the Undo button to provide a Redo rather than a second
level of Undo. Your undo action must create an undo action for itself to implement
this interface. For more information, see the section “Using Undo Actions”
beginning on page 17-8.
The global function AddUndoAction is obsolete, replaced by the view method of
the same name that provides similar functionality. Existing code that uses the
global function can be converted by prefixing a colon to the message selector.
For example:
AddUndoAction(....)
becomes
:AddUndoAction(...)
Idler Objects 17
An idler object sends a message to your view periodically to execute the
ViewIdleScript method you provide for that view. This allows you to perform
periodic tasks from any view for which you have installed an idler object.
Note, however, that the time the ViewIdleScript message is sent is not
guaranteed to be the exact interval you specify. This is because the idler
may be delayed if a method is executing when the interval expires. The
ViewIdleScript message cannot be sent until an executing method returns.
Change Notifications 17
The system provides notification services send your application a message when a
soup, folder, or user configuration variable has been changed. These are described
in the following chapters:
■ The soup change notification service is discussed in Chapter 11, “Data Storage
and Retrieval.”
■ The folder change notification service is discussed in Chapter 15, “Filing.”
■ The user configuration change notification service is discussed in Chapter 19,
“Built-in Applications and System Data.”

[p. 17-3]
Online Help 17
Your application can provide a protoInfoButton view that displays customized
online help to the user (or a newtInfoButton if working in the NewtApp
framework). Help can also be displayed from the Intelligent Assistant. For a
complete description of how to create a help book and integrate it with your
application, see version 2.0 of the Book Maker User’s Guide. For a description of
the protoInfoButton, see Chapter 7, “Controls and Other Protos.” For a
description of the newtInfoButton proto, see Chapter 4, “NewtApp
Applications.” For information about displaying online help from the Assistant, see
Chapter 18, “Intelligent Assistant.”
Alerts and Alarms 17
The Alert service enables you to display messages to the user. The Alarms service
in addition to displaying a user alert, provides applications with a way to perform
actions at specified times.
User Alerts 17
The view method Notify displays a user alert slip similar to the one shown in
Figure 17-1. The system saves the last four alert messages. The user can scroll
through them by tapping the universal scroll arrows while the alert view is open.
Also, the user can tap the circled “i” to display the date and time of the message.
Figure 17-1 User alert
User Alarms 17
The Alarms service can be used to display an alert slip and execute a callback
function at a specified time. If the Newton is asleep at the time the alarm is to
execute, the alarm powers up the Newton and executes the callback function. The
user can temporarily dismiss the alert for a specified time period by tapping the
Snooze button included in the alarm slip, as shown in Figure 17-2.

[p. 17-4]
Figure 17-2 Alarm slip with Snooze button
Periodic Alarms 17
The periodic alarm service sends messages to your application at a specified time.
This can be used, for example, by an email client application to periodically log on
to a server to check for incoming messages.
The interface to the periodic alarm service is the system-supplied
protoPeriodicAlarmEditor, shown in Figure 17-3. You can create views
from this proto to allow the user of your application to schedule periodic alarms.
When the alarm times scheduled in this view come up, a message is sent to your
application.
Figure 17-3 A view based on protoPeriodicAlarmEditor

[p. 17-5]
Alarms Compatibility 17
All alarm information described here is new to the Newton 2.0 system. Alarm
functionality for 1.x devices is provided by the NTK platform file. See the platform
file release notes for the 1.x platform for important compatibility information.
Progress Indicators 17
This section describes the automatic busy cursor, the notification icon, and the status
slip, which you can use to provide feedback to the user during lengthy operations.
Automatic Busy Cursor 17
When the system is temporarily unavailable for user input, it displays the busy
cursor shown in Figure 17-4. Your application need not do anything extra to
support the busy cursor; the system displays it automatically. There is a function,
ShowBusyBox, however, which shows or hides the busy cursor.
Figure 17-4 Busy cursor
Notify Icon 17
The notify icon is a small blinking star you can display at the top of the screen to
remind the user that an operation is in progress without using the amount of screen
space a progress slip requires. The notify icon allows you to register callback
functions that are accessible to the user from a pop-up menu that the notify icon
displays. For example, you would normally register a function that allows the user
to cancel the operation in progress. Figure 17-5 illustrates the notify icon and a
menu typical of those it can display.
Figure 17-5 Notify icon
Notify icon
Notify icon’s
popup menu

[p. 17-6]
Status Slips With Progress Indicators 17
For complex operations requiring more user feedback than the automatic busy
cursor offers, you can provide a status slip. You can use the DoProgress function
to call the function that implements that operation. The DoProgress function
displays a status slip with graphical progress indicators and informative messages.
Figure 17-6 depicts a typical progress slip displayed by the DoProgress
global function.
Figure 17-6 Progress slip with barber pole gauge
The status slip that this function displays is based on the protoStatusTemplate
system prototype. You can also use this system prototype to provide your own
status slips.
Status slips based on the protoStatusTemplate may contain any of the
following optional items:
■ Title text; for example, the name of the application or the operation in progress.
■ Message text; for example, “Searching in ApplicationName...”, “Connecting to
modem…” and so on.
■ Either a bar gauge, barber pole, or progress indicator that displays relative
completeness of the current operation as a shaded portion of the entire gauge. A
bar gauge is a horizontal rectangle which is filled from left to right. A barber
pole gauge animates a set of diagonal stripes while the operation progresses but
does not indicate how much of the operation has been completed. A progress
indicator looks like a piece of paper which is progressively filled in.
■ An icon; visually identifying the application or present operation. The Find slip
in Figure 17-6 on (page 17-6) uses a custom icon.
■ A button; this is usually used to allow the user to cancel the present operation.

[p. 17-7]
Power Registry 17
The Power Registry implements a cooperative model for powering the Newton on
and off. When power is turned on or off, this service
■ notifies registered applications of the impending change in power status
■ allows applications to temporarily halt the shutdown process
■ executes registered callback functions
The Power Registry model is based on the registration of callback functions to
execute when the Newton is powered on or off. You can use the RegPowerOn
function to register a callback function for execution when the Newton is powered
on. The UnRegPowerOn function reverses the action of the RegPowerOn
function; that is, it removes the specified function from the registry of functions
called when the Newton is powered on.
Power-on functions can also be tied to the login screen. The login screen appears
when the user powers on a Newton device. Password-protected Newton devices
display the login screen until the password is correctly entered. If your power-on
function has a visible component, you should tie this function into the login screen,
instead of as a regular power-on function. The RegLogin and UnRegLogin
methods are used to register and unregister login functions respectively.
You can use the RegPowerOff function to register a callback function for
execution when the Newton is powered off. The UnRegPowerOff function
removes the specified function from the registry of functions called when the
Newton is powered off.
Note that “power-off” callback functions can delay an impending shutdown when
necessary. For example, your callback function might delay an impending poweroff operation until it can successfully tear down a communications endpoint.
Power Compatibility Information 17
Applications can now register callback functions to execute when the Newton
powers on or off. All of the functions that provide this service are new.
The BatteryLevel function is obsolete. It has been replaced by the
BatteryStatus function.
Using Additional System Services 17
This section discusses how to use the undo, idler objects, alerts and alarms, change
notification, progress reporting, and power registry services.

[p. 17-8]
Using Undo Actions 17
The following code example shows how to provide undo capability in a view.
Imagine you have a view that uses cards. The view has a particular method,
DeleteCard, that it uses to delete a card. Within the DeleteCard method, you
call the AddUndoAction method, passing as its arguments the name of the card
deleted and a different method that will add the card (thereby undoing the delete
operation). Your call to view:AddUndoAction would look like the one in the
following code fragment:
DeleteCard: func(theCard)
begin
// statements that delete a card
...
// call AddCard as an undo action
:AddUndoAction ('AddCard, [theCard])
end,
You also need to supply the AddCard method, which would look similar to the
following example. It too provides an undo action—one that calls the original
action, thereby completing the Undo/Redo cycle.
AddCard: func(theCard)
 begin
// statements that add a card
 . . .
// call DeleteCard as an undo action
:AddUndoAction ('DeleteCard, [theCard])
 end,
The Various Undo Methods 17
The AddUndoAction method ties an undo action to a specific view. If that view is
no longer open when the user taps Undo, the action does not take place. Because
an undo action should generally cause a visible change, it is often desirable to tie
the undo actions to views.
When it is not desirable or feasible to tie an undo action to an open view, you can
use the AddUndoCall or AddUndoSend functions to execute the undo action
unconditionally. For example, view methods usually use the AddUndoAction
view method to post their undo action; however, if the view will not be open when
the user taps Undo, you may need to use the AddUndoCall or AddUndoSend
functions to post the undo action. If your action relies on the view being open or
some other condition, it must test that condition explicitly.

[p. 17-9]
Avoiding Undo-Related “Bad Package” Errors 17
The AddUndoAction method saves the current context (self) so that later it can
send the “redo” message (the argument to the methodName parameter of the
AddUndoAction method) to the appropriate object. As a result, it is possible that
references to your application can stay in the system inside the Undo mechanism’s
data structures after the application has been removed. These references can cause
-10401 (bad package) errors when the user taps Undo after ejecting the card on
which the application resides. Using the EnsureInternal function on all
parameters passed to the AddUndoAction function does not remedy this problem.
You can use the ClearUndoStacks function to clean up dangling references
to self that are left behind by the AddUndoAction method. The
ClearUndoStacks function is generally called from the ViewQuitScript
method of the application base view. You can call this function elsewhere as
necessary but you must do so very cautiously to avoid damaging other
applications’ undo actions.
Note
The ClearUndoStacks function deletes all pending undo
actions—including those posted by other applications. Use this
function cautiously. ◆
Using Idler Objects 17
This section describes how to install an idler object for a specified view. An idler
object sends ViewIdleScript messages to the view periodically.
Note that an idler object cannot guarantee its ViewIdleScript message to be
sent at precisely the time you specify. The ViewIdleScript message cannot be
sent until an executing method returns; thus the idler’s message may be delayed if a
method is executing when the interval expires.
Using an idler object is straightforward; you need to
■ Send the SetUpIdle message to the view that is to receive the
ViewIdleScript message. This message takes a single parameter: the
number of milliseconds to wait before sending the first ViewIdleScript
message.
■ Implement the ViewIdleScript method that is to be executed. This method
should return the number of milliseconds before the next ViewIdleScript
message is sent.
■ Call SetUpIdle again, this time passing in the value 0, or return nil from
your ViewIdleScript. This removes the idler object.
The idler object is removed in any case when the view is closed.

[p. 17-10]
Note
Do not install idler objects having idle time intervals of
less than 100 milliseconds. ◆
The following example prints a random five-letter word in the Inspector until the
view is closed:
myButton := {
_proto : protoTextButton,
ButtonClickScript : func() :SetUpIdle(100);//start the
//cycle
text : "Print silly words",
ViewIdleScript: func()
begin
print( GetRandomWord (5,5) );
//this function’s return value
//determines when it is called next
2 * 1000; //come back in 2 secs.
end;
...
}
Using Change Notification 17
For a complete description of these services, see the appropriate chapter:
■ For information on soup change notification, see Chapter 11, “Data Storage
and Retrieval.”
■ For information on folder change notification, see Chapter 15, “Filing.”
■ For information on user configuration change notification, see Chapter 19,
“Built-in Applications and System Data.”
Using Online Help 17
You create online help by creating a help book using Newton Book Maker. For
information on how to do this see version 2.0 of the Book Maker User’s Guide. The
help book can then be displayed from the information (“i”) button. This button is
based on protoInfoButton, or newtInfoButton if you are working within
the NewtApp framework. For a description of the protoInfoButton proto, see
Chapter 7, “Controls and Other Protos.” For a description of the newtInfoButton
proto, see Chapter 4, “NewtApp Applications.”
Help can also be displayed from the Intelligent Assistant. For information about
this, see Chapter 18, “Intelligent Assistant.”

[p. 17-11]
Using Alerts and Alarms 17
This section describes the use of functions and methods that provide alerts and
alarms, and the protoPeriodicAlarmEditor.
Using the Notify Method to Display User Alerts 17
The Notify method offers a simple way to display a message to the user. This
method takes three arguments. The first specifies which type of alert is displayed;
some alerts beep, some only log their notice instead of displaying it, and so on. The
other two arguments are strings shown to the user in the alert.
The following code fragment creates the slip shown in Figure 17-7:
:Notify(kNotifyAlert,"LlamaCalc",
"You’ve run out of Llamas!");
Figure 17-7 A user alert
Creating Alarms 17
The AddAlarm and AddAlarmInSeconds functions are used to schedule a new
alarm. You can also use these functions to substitute a new alarm for one that is
currently scheduled but has not yet executed.
The AddAlarm function creates each new alarm as a soup entry (thus, alarms
persist across restarts) and returns an alarm key that uniquely identifies the new
alarm. This alarm key is a string you provide as one of the arguments to the
function that creates the alarm; it includes your developer signature as a suffix. For
example, a typical alarm key might be the string "lunch:myApp:mySig" or
something similar. Note that only the first 24 characters of an alarm key are
significant.
IMPORTANT
Do not manipulate the alarm soup or its entries directly. Use only
the interface described in this chapter to manipulate alarms. ▲

[p. 17-12]
The following code example adds an alarm set to execute in five minutes:
AddAlarm("Alarm1:MyApp:MySig", Time()+5,
["Title String","Message String"], nil, nil);
The first argument is the alarm key (which this function call returns). The second is
when the alarm is to execute. The third is an array of strings to use as arguments to
the AlarmUser function that displays the alarm slip. If a three-element array is
passed in as AddAlarm’s third argument, these array elements are used as
arguments to the Notify function that is used to display the slip. The fourth and
fifth arguments are a callback function, and its arguments, which is executed when
the alarm executes.
If an installed alarm has the key specified in the call to AddAlarm, the installed
alarm is removed, and the new alarm is installed.
After an alarm executes, it is made available for garbage collection; thus, alarms
that have already executed may no longer exist. For this reason, it is unwise to store
references to alarms or try to manipulate them by any means other than the
interface the system provides.
Obtaining Information about Alarms 17
The GetAlarm function returns a frame with information about an alarm. The
alarm is identified by its key. The frame returned has the following slots:
key The alarm key.
time The time at which the alarm is to execute.
notifyArgs The array of arguments to pass to Notify or AlarmUser.
callBackFunc The function object to execute, or nil.
callBackParams Array of arguments to callBackFunc, or nil.
This frame may contain other slots; do not rely on the values (or future existence)
of these slots. You must also not modify this frame in any way.
Retrieving Alarm Keys 17
The GetAppAlarmKeys function returns an array containing the alarm keys of all
alarms installed by an application. These keys can be used to pass to the
AddAlarm, GetAlarm, and RemoveAlarm functions.
This function relies on all of your application’s alarms ending with the same suffix.
For this reason it is important for all alarms created by a particular application to
use alarm keys ending with the same suffix.

[p. 17-13]
The following code example removes all alarms an application has scheduled for
the next five minutes:
foreach alarmKey in GetAppAlarmKeys(":MyApp:MySig") do
if not (GetAlarm(alarmKey).time > Time() + 5) then
RemoveAlarm (alarmKey);
Removing Installed Alarms 17
The functions RemoveAlarm and RemoveAppAlarms remove a particular alarm
and all of an application’s alarms, respectively. The RemoveAlarm function takes
the alarm key of the alarm to remove as its single argument. Use of this function is
demonstrated in the code example in “Retrieving Alarm Keys” beginning on
page 17-12.
The RemoveAppAlarms function takes an alarm key suffix as an argument and
removes all alarms whose key ends with this suffix. For this reason it is important
for all alarms created by a particular application to use alarm keys ending with the
same suffix. If your application’s alarm are not meaningful if your application is
not installed, you should call this function in your application’s RemoveScript
function.
Common Problems With Alarms 17
This section describes common problems encountered with use of the alarm service.
Problems With Alarm Callback Functions 17
Alarms are kept in a soup; thus, they persist across restarts and installation or
removal of packages. This means that the arguments you pass to your callback
function are also stored in a soup; hence, these arguments are also copied deeply.
(See the description of the DeepClone function in Newton Programmer’s
Reference.) Therefore, you must avoid indirectly referencing large objects lest
they unnecessarily inflate the size of your entries in the alarm soup.
A classic example of accidentally referencing a large object is in dynamically
creating the function object executed with the alarm. Function objects may contain
references to the lexical environment and the current receiver (self) at the time
they are created. For example, function objects created from a view method reference
the root view through their parent chain. If you pass such a function object to the
AddAlarm function, the system attempts to copy the entire root view into the
alarm soup. One way to minimize the size of your callback function object is to
pass as your callback a one-line function that invokes a method in your application
package to actually do the work.

[p. 17-14]
In any case, debugging your callback function is difficult because any exceptions it
raises are caught and ignored by the alarm mechanism. Thus, you need to debug
your callback functions thoroughly before passing them to the AddAlarm function.
Since your application may not be open, or even installed when its alarm executes,
your code needs to handle these eventualities appropriately. The following code
fragment shows how to test for the presence of an application before sending a
message to it:
if GetRoot().(kAppSymbol) then
GetRoot().(kAppSymbol):DoSomething()
else
GetRoot():Notify(...)
Alarms and Sound 17
The Alarm panel in user preferences controls the volume of alarm sounds. Do not
change preferences without the user’s knowledge.
Courteous Use of Alarms 17
Each alarm you schedule uses space in the internal store. You need to exercise
reasonable judgment when creating multiple alarms. Your application needs to
schedule and use alarms in a way that does not hamper the activities of other
applications residing on the user’s Newton. While limiting your application to a
single alarm might be too restrictive, scheduling a daily wake-up alarm for the next
year by creating 365 different alarms would use up a lot of the internal store.
Similarly, your alarm actions should be brief, so they don’t interfere with other
alarms. If you need to do something time consuming or repetitive, use a deferred
action or set up a ViewIdleScript.
Using the Periodic Alarm Editor 17
There is no way to set a periodic alarm programmatically. You can, however, create
a view from protoPeriodicAlarmEditor, and allow your application’s users
to set periodic alarms. To attain the functionality of periodic alarms without using
the protoPeriodicAlarmEditor, you would need to programmatically add
new alarms from the callback functions executed when your alarms go off.
There are three steps required to support the alarm editor:
1. Add a method in your application’s base view called AlarmsEnabled. This
method takes no arguments, and should return a Boolean indicating whether
your application should be sent the PeriodicAlarm message (see next item).
If the alarms are not a feature that can be disabled, you can simply define your
AlarmsEnabled method as:
func() true;

[p. 17-15]
2. Define another method in your application’s base view named PeriodicAlarm.
This method is called whenever the alarm “goes off.” This method is passed a
single parameter, alarm, that contains information about the present alarm. For
information on the alarm parameter, see PeriodicAlarm in Newton
Programmer’s Reference.
3. Create a view that is based on protoPeriodicAlarmEditor. You need to
set three slots in this view:
n A title slot set to a string that is displayed at the top of the view.
n An ownerSymbol slot set to your application symbol. The system sends
PeriodicAlarm messages are sent to GetRoot().(ownerSymbol).
n An ownerApp slot set to a string that names of your application.
IMPORTANT
Do not add child views to a view that is based on
protoPeriodicAlarmEditor. ▲
Using Progress Indicators 17
This section describes how to use the automatic busy cursor, the notify icon, the
DoProgress function, and protoStatusTemplate views.
Using the Automatic Busy Cursor 17
Your application need not do anything extra to support the busy cursor; it
is displayed automatically when the system is temporarily unavailable for user
input. If you want the busy cursor to appear, or to suppress it’s appearance, you
may call the ShowBusyBox function. This global function takes one parameter,
showIt, which is a Boolean that determines whether the busy cursor is shown.
Using the Notify Icon 17
To report progress to the user, most applications display a status slip based on
protoStatusTemplate. Normally, this slip includes a close box you can use to
hide the status slip and add an action to the notify icon. The action shows the status
slip again.
Note
Status views that use the DoProgress function are an exception
to this rule. Do not include a close box in these views. ◆
The notify icon maintains a list of these actions. When the user taps the notify icon,
a pop-up menu of actions appears. Choosing an item from the menu invokes that
action and removes it.

[p. 17-16]
To add an action to the notify icon and display it, call the AddAction method as
in the following example:
myFunc := func() GetRoot():SysBeep();
theAct := GetRoot().notifyIcon:AddAction("Beep", myFunc,
nil);
You can remove an action by calling the KillAction method—for example, if
your task in progress completes while the protoStatusTemplate view is
hidden, you should close the status view and remove the action from the notify
icon's menu. You need to save the result the AddAction method returns. Pass this
object to the KillAction method to remove the action from the notify icon’s list
of actions, as in the following example:
GetRoot().notifyIcon:KillAction(theAct);
Using the DoProgress Function 17
To provide user feedback during a lengthy operation, you can use the DoProgress
function to display a status view and call the function that implements that operation.
The DoProgress function is suitable only for tasks that complete synchronously.
To report the progress of asynchronous work, you must display your own
protoStatusTemplate view and update it yourself, as described in “Using
protoStatusTemplate Views” beginning on page 17-18.
The DoProgress function accepts as its arguments a symbol specifying the kind
of progress indicator to display (a thermometer gauge or a barber pole), an options
frame that allows you to customize the progress-reporting view further, and a
function that actually performs the operation on which you are reporting progress.
You must not allow the user to close the progress slip without cancelling the
progress-reporting operation—if the DoProgress method sends status messages
to a nonexistent view, the Newton hangs. You must hide the Close button normally
provided by the DoProgress method. You can do this by including a closebox
slot having the value nil, in the options frame that you pass to DoProgress as
shown in the following code fragment:
local myOpts := { closebox:nil,
icon: kMyIcon,
statusText: kAppName,
gauge: 10,
titleText:"One moment, please…"}
The function you pass to DoProgress must accept as its sole argument the view
that displays SetStatus strings to the user. For example, to report status while

[p. 17-17]
performing the myFunc function, pass it as the value of the workFunc parameter to
the DoProgress function, as illustrated in the following code fragment:
// options and data are accessible from workFunc because
// the workFunc "closes over" this context
myOpts := { wFnData:"Confabulating",
closebox:nil,
icon: kMyIcon,
statusText: kAppName,
gauge: 10,
titleText:"One moment, please."};
workFunc := func (theContextView)
begin
for x := 1 to 10 do
begin
myOpts.titleText:= :SomeWork(myOpts.wFnData);
myOpts.gauge := x * 10;
try
theContextView:SetStatus('vGauge,myOpts);
// handle any exceptions you anticipate
onexception |evt.ex.foo| do
// handle & possibly rethrow if it's fatal
onexception |evt.ex.bar| do
// handle & possibly rethrow if it's fatal
onexception |evt.ex| do
// either an unexpected exception has been
// thrown or the user has canceled our
// operation. Perform any cleanup
// necessary, and be sure to rethrow..
ReThrow();
end; // for loop
end; // workFunc
progress := DoProgress('vGauge, myOpts, workFunc);
if progress = 'cancelled then
// this is another place to clean up after being
// cancelled
The workFunc function’s argument, theContextView, is the status slip that
contains the gauge. A reference to this view is passed to your work function so that
you can send it SetStatus messages. Note that workFunc is structured in a way
that permits it to call the progress slip’s SetStatus method at regular intervals,
passing values used to update the progress slip’s gauge and message string.

[p. 17-18]
The code above shows the two ways in which your code can respond when the user
cancels the operation. If the user taps the Stop button an exception is thrown by
SetStatus. You may catch this exception and perform any clean-up necessary.
(In the code above the all-inclusive |evt.ex| onexception clause catches this
exception.) You must, however, rethrow this exception so the system can perform
its own cleanup, otherwise the Newton device appears to hang. You must ensure
that any exceptions you do not specifically anticipate are rethrown by your
exception-handling code.
You may also perform any necessary housecleaning after an uncompleted operation
by comparing the result of the DoProgress function. If the user tapped the Stop
button, DoProgress returns the symbol 'cancelled.
Using DoProgress or Creating Your Own protoStatusTemplate 17
The DoProgress function creates a view based on the protoStatusTemplate
to report progress to the user. Using this function is the simplest way to create a
protoStatusTemplate view. However, it is not suitable for all applications.
You should use DoProgress if
■ Your code is structured synchronously; that is, DoProgress does not return
until the workFunc function has completed or the user cancels the operation.
■ The built-in bar gauge or barber pole status slips which DoProgress uses are
suitable for your needs.
■ The action is modal; that is, the user cannot do anything until the action finishes
or is canceled.
If any of these is not true, use protoStatusTemplate; that is you should create
your own protoStatusTemplate if
■ Your code is structured asynchronously; that is, it allows user events to be
processed normally.
■ Your code uses communications; these usually have asynchronous components.
■ Your code requires a custom status template type; possibly for a transport.
■ Your actions are not modal; that is, the user could proceed in your application or
other applications while the action is in progress.
Using protoStatusTemplate Views 17
You need to take the following steps to use a protoStatusTemplate view to
report progress to the user:
1. Specify the components of the status slip and their initial values. You can use
one of the system-supplied templates or create your own template.

[p. 17-19]
2. Open the status slip. There are three parts to this process:
n Instantiate your status view by passing its template to the BuildContext
function.
n Initialize the status slip by passing the template’s setup frame to the status
slip’s ViewSet method.
n Invoke the status slip’s Open method to display the slip.
3. Perform the operation on which you are reporting progress, updating the status
slip periodically by invoking the status view’s UpdateIndicator or
ViewSet method.
4. Write a CancelRequest method which is executed when the user cancels
your operation with a “Cancel” or “Stop” button. If your action cannot be
cancelled, do not provide such a button.
Each of these steps is described in detail in the following sections.
Defining Status View and Component View Templates 17
You can create a status slip view from the system-supplied templates vStatus,
vGauge, vBarber, vConfirm, vProgress, or vStatusTitle (shown in
Figure 17-8), or you can create your own template for this view.
Your status view template must have a _proto slot that holds the value
protoStatusTemplate. It may also include
■ Methods and data that must be available to the status view or its child views.
■ An optional initialSetup slot. If this slot is present, the view system uses its
contents to initialize the status slip automatically when the slip is opened.
■ A frame describing a custom component template. This is needed only if you do
not wish to use one of the built-in templates. This frame must contain the
following slots:
height Height of the status slip, (not the component view) expressed
in pixels. Making this value part of the component view
template allows status slips to resize themselves based on the
height specified by their component views.
name A symbol representing this template to the ViewSet
method. For example, if the name of your component
template is 'vMyBarber, this slot should hold the
'vMyBarber symbol.
kids Array of frames specifying the view templates used to
instantiate the components of this view. These templates
should be based on one of the protos described in “Status
View Components” (page 14-14) in Newton Programmer’s
Reference.

[p. 17-20]
Figure 17-8 Built-in status view configurations
If you want to use a system-supplied template, you can simply define your status
template as
myStatusTemplate := {_proto : protoStatusTemplate};
The definition of myStatusTemplate above does not include an
initialSetup slot, so it is necessary to call the ViewSet method to initialize
the view when it is instantiated. (This is discussed in “Opening the Status Slip”
beginning on page 17-23.)
The following status template defines a more complicated, self-animating, custom
barber pole gauge. The myStatusTemplate template defined in this example
vStatus
vStatusTitle
vConfirm
vProgress
vGauge
vBarber
icon
statusText
icon
titleText
progress
primary
icon
primary
titleText
primary
closeBox closeBox
closeBox closeBox
closeBox closeBox
statusText
icon
secondary
primary
statusText
statusText
icon
titleText
gauge
primary
statusText
icon
titleText
barber
primary
statusText

[p. 17-21]
includes an InitialSetup frame initializes this view automatically before
it opens.
myStatusTemplate := {
_proto: protoStatusTemplate,
// custom self-animating barber pole
vMyBarber:
{
height:105,
name:'vMyBarber,
kids:
[
protoStatusText,
{ _proto: protoStatusBarber,
//we animate ourself in this script
ViewIdleScript: func()
begin
// if hidden, don't bother with updating barber
if Visible(self) then
// animate barber pole
base:UpdateIndicator({name: 'vMyBarber,
values: {barber: true}});
// return number of ticks to wait
// before returning to ViewIdleScript
300;
end,
ViewSetupDoneScript: func()
begin
inherited:?ViewSetupDoneScript();
:SetupIdle(100);// kick off idle script
end,
},
{ _proto: protoStatusButton,
text: "Stop",
// ButtonClickScript: func() ...
// default is statusView:CancelRequest()...
},
//Note that we do not need to include a closebox or an
//icon these are provided by the protoStatusTemplate,
//All views created from protoStatusTemplate have
//these two children.
],

[p. 17-22]
initialSetup: // used to initialize view automatically
{
name: 'vMyBarber,
appSymbol: kAppSymbol,
values:
{
icon: kDummyActionIcon,
statusText: "Computing IsHalting…",
closeBox: func()
begin
base:Hide(); //close the status view
//add an action to the Notify Icon, this allows
//the user to reopen the status view, which is
//necessary to allow the user to cancel the
//operation... (we save a reference to the
//action in the app base view to kill later)
GetRoot().(kAppSymbol).theNotifyIconAction :=
GetRoot().notifyIcon:AddAction(
"IsHalting",kNotifyCallbackFunc,nil)
//the notify icon will need this reference to
//the status slip
GetRoot().(kAppSymbol).theStatusSlip := base;
end;
}, //values
}, //initialSetup
} //myStatusTemplate
We defined kNotifyCallbackFunc at compile time, so as to avoid creating
run-time functions (closures) as:
DefConst ('kNotifyCallbackFunc,
func()
begin
if not Visible ( GetRoot().(kAppSymbol) ) then
GetRoot().(kAppSymbol):Open();
GetRoot().(kAppSymbol).theStatusView:Show();
//won't need any more
GetRoot().(kAppSymbol).theStatusView := nil;
end);

[p. 17-23]
And be sure to include this in your application’s ViewQuitScript to get rid of
the notify icon’s action:
if theNotifyIconAction then
begin
GetRoot().notifyIcon:KillAction(theNotifyIconAction);
theNotifyIconAction := nil;
end;
Opening the Status Slip 17
To instantiate a status slip view from its template, pass the template to the
BuildContext function, as shown in the following code fragment:
statusView := BuildContext(myStatusTemplate);
You should use only the BuildContext function to instantiate this template.
Next, you need to initialize the view. If your status view template provided an
initialSetup slot containing a setup frame, the system uses the frame in this
slot to perform this initialization automatically. Otherwise, you need to set some
initial values for the status view from within its ViewSetupDoneScript
method. Pass the ViewSet method a setup frame, as described in ViewSet in
Newton Programmer’s Reference.
Once the view has been initialized, send it the Open message to display it, as in the
following code fragment:
statusView:Open();
Reporting Progress 17
Once your status slip is open you can perform the task on which you report
progress. You should structure the task to alternate between performing some work
and updating the status slip.
You can use the status slip’s UpdateIndicator method to update the gauge
view only, as in the following example:
statusView:UpdateIndicator({values:{gauge: 50}});
To update other items in the status slip, you need to use the ViewSet method.
Although you can use the ViewSet method to initialize all the status slip’s
components, you need not always pass all of these values. Once the status slip is
open you need only pass to this method the values to be changed.
statusView:ViewSet({
name: 'vGauge,
values: {statusText: "Waiting for host...",
gauge: 30} // 30% filled
});

[p. 17-24]
Because the ViewSet method rebuilds and updates all the status slip’s child views,
you’ll obtain better performance by calling UpdateIndicator
rather than ViewSet when you just need to update the gauge view. The
UpdateIndicator method rebuilds and updates only the gauge, barber pole, and
progress sheet views.
Implementing a CancelRequest Method 17
If your status slip provides a “Stop” or “Cancel” button, you may include a
ButtonClickScript with the button or write a CancelRequest method to
handle the necessary housekeeping. The CancelRequest method can be
implemented either in the status slip or in the application (or transport) base view.
The system checks if the status slip has a CancelRequest method, and if not
sends this message to the application (or transport) base view.
Using the Power Registry 17
This section describes the cooperative model that Newton devices use to turn
power on and off, and the battery information functions.
Registering Power-On Functions 17
You may register functions to be called when a Newton device is powered on with
the RegPowerOn function. When the Newton device is powered on, the system
calls your “power-on” callback function passing it a symbol indicating the reason it
was called. This allows your code to condition its actions accordingly. For example,
you might perform one set of actions when the user presses the power switch and
another set of actions when the device is powered on by the execution of an alarm.
The 'user symbol indicates that the user pressed the power switch. The
'emergencyPowerOn symbol is passed any time the Newton device is powered
up after an emergency power-off. An emergency power-off is any shutdown in
which one or more power-off scripts did not execute. The 'serialgpi symbol
indicates the presence of +5 volts on the serial port general-purpose input pin (pin
7). The 'alarm symbol indicates that the power-on was caused by the execution
of an alarm. The 'cardlock symbol indicates that a PCMCIA card was inserted
or removed.
The UnRegPowerOn function unregisters functions added with RegPowerOn.
IMPORTANT
The callback function registered with RegPowerOn must not
itself call RegPowerOn nor UnRegPowerOn. ▲

[p. 17-25]
Registering Login Screen Functions 17
If you want a power-on function that brings up some sort of visible component,
you should register that function as login function. These functions are only called
after the login screen has been displayed and the password entered (if the user has
installed a password). Note that future Newton devices may not support the login
screen. In this case the login functions will still be executed.
The methods that register login functions are defined in the sleepScreen view,
to get a reference to the sleepScreen view to send it RegLogin and
UnRegLogin messages, use code such as:
 GetRoot().sleepScreen:RegLogin(callBackFn,callBackFnArgs);
IMPORTANT
The callback function registered with RegLogin must not itself
call RegLogin nor UnRegLogin. ▲
Registering Power-Off Functions 17
You may register callback functions to be called when a Newton device is powered
off with the RegPowerOff function. As with power-on functions, when the
Newton is powered off, the system passes a symbol to your “shutdown” callback
function indicating the reason it was called. This symbol, passed as the value of
your callback’s why parameter, allows it to condition its actions according to the
way the system was powered off. The 'user symbol indicates that the user
initiated the shutdown. The 'idle symbol indicates the system initiated shutdown
after the Newton was left idle for the period of time specified by the user’s Sleep
preferences. The 'because symbol indicates that the Newton powered off for
some other unspecified reason.
The system also passes a symbol to your callback function indicating the current
status of the shutdown operation. This symbol is passed as the value of your
callback’s what parameter. The value of this parameter is used as the basis for
the cooperative shutdown process. Your callback function must return a value
indicating whether to continue the power-off sequence or delay it. This value is
passed to all registered shutdown functions, allowing each to indicate whether it is
ready to shut down or needs time to complete a task.
The 'okToPowerOff symbol indicates that the system has received a request to
shut down. In response to the 'okToPowerOff symbol, your callback can return
true to specify that shutdown may continue, or it can return nil to cancel the
shutdown process. Note that an 'okToPowerOff symbol does not guarantee that
shutdown will occur—another callback function may cancel the power-off sequence.
The 'powerOff symbol indicates that shutdown is imminent. If the callback
function must first perform an operation asynchronously, such as the disposal of a

[p. 17-26]
communications endpoint, it can return the 'holdYourHorses symbol to delay
shutdown. After completing the task for which you delayed shutdown, you must
call the PowerOffResume function as soon as possible to resume the poweroff sequence.
Returning nil in response to the 'powerOff symbol allows the power-off
sequence to continue. Your callback function must return the value nil in response
to any symbols other than those described here.
The UnRegPowerOff function unregisters functions added with RegPowerOff.
IMPORTANT
The callback function registered with RegPowerOff must not
itself call RegPowerOff nor UnRegPowerOff. ▲
Using the Battery Information Functions 17
Two functions return battery-related information. The BatteryCount function
returns the count of installed battery packs. The BatteryStatus function returns
a frame with information about the status of a battery pack. This frame contains
information about the battery type and charge status, whether the Newton device is
plugged in, and other power-related data. Note that the contents of this frame differ
depending on the hardware responsible for the battery’s operation.

[p. 17-27]
Summary of Additional System Services 17
This section summarizes the services documented in this chapter.
Undo 17
Functions and Methods 17
AddUndoCall(callBackFn, argArray) //registers a function to
//call for Undo
AddUndoSend(receiver, message, argArray) //registers a message
//to be sent for Undo
view:AddUndoAction(methodName, argArray) //registers an Undo
//action for a specific view
ClearUndoStacks() // clears Undo stack
Idlers 17
Method 17
view:SetupIdle(milliseconds) //sets up an idler object
Notification and Alarms 17
Proto 17
aProtoPeriodicAlarmEditor := { //creates periodic alarms
_proto: protoPeriodicAlarmEditor,
title : string, //text at top of view
ownerSymbol : symbol, //your appSymbol
ownerApp : string, //your app’s name
viewBounds : frame, //bounds frame
//don’t add child views
...
}

[p. 17-28]
Functions and Methods 17
myApp:AlarmsEnabled() //call PeriodicAlarms?
myApp:PeriodicAlarms(alarm) //called when periodic alarm
 //triggers
AddAlarm(alarmKey,time,argsArray,callBackFn,callBackParams) //adds
//an alarm
AlarmUser(title, message) //brings up slip
RemoveAlarm(alarmKey) //removes alarms
GetAlarm(alarmKey) //gets an alarm
GetAppAlarmKeys(alarmKeySuffix) //gets an app’s alarm keys
RemoveAppAlarms(alarmKeySuffix) //removes an app’s alarms
view:Notify(level, headerStr, messageStr) //brings up slip
Reporting Progress 17
Proto 17
aProtoStatusTemplate := { // report asynch task progress
_proto: protoStatusTemplate,
viewBounds : boundsFrame, //bounds of slip
initialSetup: frame, // initial setup values frame
ViewSet: func(setup), // update the view
UpdateIndicator: func(setup), // change progress indicator
CancelRequest: func(why), // called on cancel
...
}
Functions and Methods 17
contextView:SetMessage(msgText)// for user msgs in find slip
DoProgress(kind, options, workFunc) // for synchronous tasks
notifyIcon:AddAction(title, cbFn, args) //adds action to notify
 //icon
notifyIcon:KillAction(obj) //removes action from notify icon
ShowBusyBox(showIt) //shows/hides busy box - Platform file
//function

[p. 17-29]
Power Registry 17
Functions and Methods 17
BatteryCount() //returns battery count
BatteryStatus(which) //returns info about battery
RegPowerOff(callbackID,callBackFn) //registers a power-off
 //callback fn.
UnRegPowerOff(callBackID) //unregisters a power-off
//callback fn.
PowerOffResume(appSymbol) //resumes power-off sequence
RegPowerOn(callbackID,callBackFn) //registers a power-on
//callback fn.
UnRegPowerOn(callbackID) //unregisters a power-on handler
loginScreen:RegLogin(appSymbol,callBackFn) //registers a login
//screen callback fn.
loginScreen:UnRegLogin(callbackID) //unregisters a login
 //screen callback fn.

About the Assistant 18-1
