# Newton Programmer's Reference 2.0, Chapter 14: System Services Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 14-1]
This chapter describes functions, methods, and data structures that support
       the system services described in Chapter 17, “Additional System Services,”
       in Newton Programmer’s Guide. Items are grouped according to the system
       service they support; for example, all functions, methods, and data structures
       pertaining to the Undo service are described in the “Undo Reference” section.

Undo Reference
       This section describes functions and methods your application can use to
       provide Undo/Redo behavior.

       AddUndoCall
       AddUndoCall(callBackFn, argArray)
       Registers a function object to be called unconditionally when the user taps
       Undo. The return value of this function is unspecified—do not rely on it.

[p. 14-2]
callBackFn            A function object that performs the undo operation of
                      the form:

                            func ( args )
                            begin
                            //do something
                            end;

argArray              Array of arguments to pass to the function object
                      specified by the function parameter.

AddUndoSend
AddUndoSend(receiver, message, argArray)
Registers a message and arguments to be sent to a specified receiver
unconditionally when the user taps Undo. The return value of this function
is unspecified—do not rely on it.
receiver              Frame to which the specified message is sent.
message               Symbol that is the message to send.
argArray              Array of arguments to pass with the message.

AddUndoAction
view:AddUndoAction(methodName, argArray)
Registers an undo action for the specified view with the system.
view                  View for which this method is registering an undo
                      action.
methodName            A symbol (it must be preceded by a single quotation
                      mark) that is the name of the method to be called when
                      the user taps the Undo button. This method must
                      always return true.
argArray              An array of parameters to be passed to the method
                      specified by the methodName parameter.

[p. 14-3]
ClearUndoStacks
         ClearUndoStacks()
         Removes all pending undo actions from the system, including those destined
         for other applications; use this function sparingly and cautiously. It is
         recommended that applications call this method from their
         ViewQuitScript method, but only if they have previously called the
         AddUndoAction function.
         IMPORTANT
         Do not call this function from the application’s
         RemoveScript function. ▲

Idler Reference
         This section describes functions and methods you can use to perform
         periodic tasks.

         SetupIdle
         view:SetupIdle(milliseconds)
         Installs or changes an idler object for the specified view. (An idler object calls
         the specified view’s ViewIdleScript method periodically.) The
         SetupIdle method always returns nil.
         view                    The view to which an idler object is to be installed.
         milliseconds            The number of milliseconds to wait before calling the
                                 ViewIdleScript method for the first time. After the
                                 first time, the view’s ViewIdleScript method returns
                                 an integer which is the delay until this method is next
                                 called. This number should be no less than 100.
         You can call the SetupIdle method at any time to reset the idle time
         immediately.

[p. 14-4]
To remove the idler object, call this method again, passing 0 as the value of
        the milliseconds parameter. You can also remove the idler by returning nil
        from the view’s ViewIdleScript method. The idler object is removed in
        any case when the view is closed.

        Note
        When you install an idler for a view, the time the
        ViewIdleScript message is sent next is not guaranteed to
        be the exact interval you specify. This is because the idler
        may be delayed if a method is executing when the interval
        expires. The ViewIdleScript message cannot be sent until
        an executing method returns. ◆

        Note
        The clParagraphView class internally uses the idle event
        mechanism to implement some of its features.
        Unfortunately, any ViewIdleScript methods provided by
        developers also execute when the system idle events are
        processed. Only the “heavyweight” views do this,
        “lightweight” paragraph views (in other words, simple static
        text views) do not.
        There is no workaround available in the Newton 1.x OS or
        Newton 2.0 OS. You can either accept the extra idle script
        calls, or use some other non-clParagraphView based view
        to implement your idle functions. ◆

Alerts and Alarms Reference
        This section describes the alert and alarm functions, and the proto used to
        edit periodic alarms.

[p. 14-5]
Alerts and Alarms Proto
This section describes the proto used to edit periodic alarms.

protoPeriodicAlarmEditor
Provides a view used to schedule periodic (repeating) alarms. You must use
this proto to allow your application’s user to set the periodic alarms.

Slot descriptions
title                 A string displayed at the top of the view.
ownerSymbol           Your application symbol. The alarm messages are sent
                      to this frame.
ownerApp              A string that is your application’s name shown in the
                      user interface.
viewBounds            The bounds frame for the view. Do not change the size
                      of the view from what is defined in ROM, though
                      different ROMs may have different viewBounds
                      defined. You may change its position on the screen
                      while leaving the size constant. Use LocalBox to check
                      the size of the proto.

IMPORTANT
Do not add child views to any views which proto from
protoPeriodicAlarmEditor. ▲
The following application-defined methods must be included in your
application’s base view: AlarmsEnabled and PeriodicAlarm. They are
described in the following subsections.

AlarmsEnabled
myApp:AlarmsEnabled()
Return true if the PeriodicAlarm message should be sent, nil otherwise.
If the alarms are not a feature that can be disabled, you may define this
method simply as

func() true;

[p. 14-6]
PeriodicAlarm
myApp:PeriodicAlarm(alarm)
The method that implements a periodic alarm. This method is invoked when
the alarm executes.
alarm                 A frame with information about the alarm, containing
                      the following slots:

                      Slot descriptions
                      owner     The symbol in the ownerSymbol slot of
                                the protoPeriodicAlarmEditor that
                                set this periodic alarm.
                      ownerName The string in the ownerApp slot of the
                                protoPeriodicAlarmEditor that set
                                this periodic alarm.
                      time      The time this alarm executed expressed in
                                the number of minutes since midnight,
                                January 1, 1904.
                      hours     An integer expressing the hour at which
                                this alarm executed. This number is an
                                integer in the range 0...23.
                      minutes   An integer expressing the minute at
                                which this alarm executed. This number is
                                an integer in the range 0...59.
                      name       A string (displayed in the view created
                                from protoPeriodicAlarmEditor)
                                representing the times the alarm is to go
                                execute. The format of this string is:
                                hours:minutes am|pm and a designation
                                for the days on which the alarm is set.
                                This day designator can be the strings
                                "Everyday", "Weekdays", or
                                "Weekends" if these labels apply;
                                otherwise it is either the first three letters
                                of the unique day for which it is set, or the
                                first letter of each of the multiple days for
                                which it’s set.

[p. 14-7]
Note
                      This frame may contain additional slots. Do not rely on
                      the value of any undocumented slots. ◆

Alerts and Alarm Functions
This section describes in detail the alarm and notification functions.

Notify
view:Notify(level, headerStr, messageStr)
Uses the system notification facility to display a message or otherwise notify
the user.
level                 Specifies the notification level to use; it can be one of the
                      following constants:
                      kNotifyLog
                                The notice is only entered into the
                                notification log; the user is not alerted.
                      kNotifyMessage
                                The user is alerted by blinking the notify
                                icon that a message is pending. Tapping
                                the icon causes pending messages to be
                                displayed in an alert view.
                      kNotifyAlert
                                The notice is immediately displayed to
                                the user in an alert view and the system
                                beep is played.
                      kNotifyQAlert
                                The notice is immediately displayed to
                                the user in an alert view.
headerStr             A string displayed as a title on the notification slip.
                      Usually this is the name of your application or a major
                      component of it.
messageStr            A string that is the message to the user.

[p. 14-8]
AddAlarm
AddAlarm(alarmKey,timeSpec,argsArray,cbFn,cbParms)
Registers an alarm to execute at a specified time and returns its alarm key.
When the alarm executes, it wakes the Newton if necessary, and displays a
specified notification message. You can take additional action by specifying a
callback function and its arguments.
alarmKey              A string that uniquely identifies the alarm; only the first
                      24 characters of an alarm key are significant. Use your
                      developer signature or application symbol as a suffix to
                      ensure the uniqueness of this string; for example,
                      "wakeUp2:llamaApp:NewtDTS" specifies the
                      wakeUp2 alarm set by the llamaApp application from
                      the developer NewtDTS. If an alarm having the
                      specified key already exists, this function removes it and
                      replaces it with the new alarm.
timeSpec              The time the alarm is to execute, specified as either an
                      integer or a date frame. If specified as an integer, the
                      value represents the alarm time in minutes since
                      midnight, January 1, 1904 (similar to the encoding of the
                      value returned by the Time function). To specify as a
                      date frame, use the value returned by the Date global
                      function.
argsArray             An array of either two or three arguments passed to the
                      function that actually displays the notification slip to the
                      user. Two-element arrays [title,message] are passed to
                      the AlarmUser function when the alarm goes off. See
                      the description of the AlarmUser function for details.
                      Three-element arrays [level, title,message] are passed
                      to the Notify function. See the description of the
                      Notify function for details.
                      If the value of argsArray is nil, the alarm does not call
                      the Notify or AlarmUser functions when it executes.

[p. 14-9]
cbFn                  A function object to be executed when your alarm goes
                      off. Passing nil as the value of this argument specifies
                      that no function object is to be executed.
cbParms               Arguments to be passed to cbFn. Pass nil for this
                      argument if no callback function is being used. If you
                      have a callback function that takes no arguments, pass
                      in the empty array, [], for this parameter.

AddAlarmInSeconds
AddAlarmInSeconds(alarmKey,timeSpec,argsArray,cbFn,cbParms)
Registers an alarm to execute at a specified time and returns its alarm key.
This function is the same as the AddAlarm function except that it allows you
to specify the alarm’s execution time more precisely. See the description of
the AddAlarm function for additional information.
alarmKey              A string that uniquely identifies the alarm; only the first
                      24 characters of an alarm key are significant. Use your
                      developer signature or application symbol as a suffix to
                      ensure the uniqueness of this string; for example,
                      "wakeUp2:llamaApp:NewtDTS" specifies the
                      wakeUp2 alarm set by the llamaApp application from
                      the developer NewtDTS. If an alarm having the
                      specified key already exists, this function removes it and
                      replaces it with the new alarm.
timeSpec              The time the alarm is to execute, specified as either an
                      integer or a date frame. If specified as an integer, the
                      value represents the alarm time in seconds since
                      midnight, January 1, 1993 (similar to the encoding of the
                      value returned by the TimeInSeconds function). To
                      specify this value as a date frame, use the value
                      returned by the Date global function.
argsArray             An array of either two or three arguments passed to the
                      function that actually displays the notification slip to the
                      user. Two-element arrays [title,message] are passed to

[p. 14-10]
the AlarmUser function when the alarm goes off. See
                      the description of the AlarmUser function for details.
                      Three-element arrays [level, title,message] are passed
                      to the Notify function. See the description of the
                      Notify function for details.
                      If the value of argsArray is nil, the alarm does not call
                      the Notify or AlarmUser functions when it executes.
cbFn                  A function object to be executed when your alarm goes
                      off. Passing nil as the value of this argument specifies
                      that no function object is to be executed.
cbParms               Arguments to be passed to cbFn. Pass nil for this
                      argument if no callback function is being used. If you
                      have a callback function that takes no arguments, pass
                      in the empty array, [], for this parameter.

AlarmUser
AlarmUser(title, message)
Plays an alarm sound and displays a notification slip with a snooze button;
this notification slip is illustrated in Figure 17-2 in Newton Programmer’s Guide.
Normally, the AlarmUser function is called by the AddAlarm function
rather than the application. The AlarmUser function respects the user’s
settings for the alarm sound and volume when executing the alarm. The
return value of this function is unspecified; do not rely on it.
title                 The string that is the title of the notification slip this
                      function displays.
message               The string that is the body text of the notification slip
                      this function displays.

RemoveAlarm
RemoveAlarm(alarmKey)
Unschedules an alarm that has not yet executed. This function returns nil if
it is unable to find an alarm having the specified key. If the alarm is found

[p. 14-11]
and removed, this function returns an unspecified non-nil value. If you
want your application’s alarms to execute only when your application is
installed, you need to call this function in your application’s RemoveScript
function.
alarmKey              A string that uniquely identifies the alarm; it is passed
                      to the AddAlarm function when the alarm is created.
                      See the description of the AddAlarm function for more
                      information.

GetAlarm
GetAlarm(alarmKey)
Returns a frame containing information about the alarm associated with the
specified key; this frame and its contents must not be modified.

IMPORTANT
Do not modify the frame this function returns. ▲
alarmKey              A string that uniquely identifies the alarm; it is passed
                      to the AddAlarm function when the alarm is created.
                      See the description of the AddAlarm function for more
                      information.
The alarm frame returned by this function contains the slots described
immediately following; do not rely on the values of any other
(undocumented) slots that you may find in this frame.
key            The alarm key. For more information, see the
               description of the AddAlarm function.
time           The time at which the alarm is to execute, expressed as
               the number of minutes since midnight, January 1, 1904.
notifyArgs     Array of arguments to be passed to the Notify or
               AddAlarm functions when this alarm executes.
callBackFn     Function object specifying a callback function to be
               executed with this alarm (or nil).
callBackParams Array of arguments to this alarm’s callback function (or
               nil).

[p. 14-12]
GetAppAlarmKeys
        GetAppAlarmKeys(alarmKeySuffix)
        Returns an array of all alarm key strings having the specified suffix; if the
        alarm keys are implemented according to Newton DTS recommendations,
        this array contains all alarm keys associated with the application using the
        specified suffix. The returned keys are sorted in execution order, with the key
        representing the first alarm to execute occupying the first position in the
        array.
        alarmKeySuffix        A string used as the suffix in all alarm keys created by a
                              particular application; for example
                              ":AlarmSample1:NewtDTS" .

        RemoveAppAlarms
        RemoveAppAlarms(alarmKeySuffix)
        Removes all alarms having key strings ending in the specified suffix; if the
        alarm keys are implemented according to Newton DTS recommendations,
        this function can be used to remove all alarms created by a particular
        application. This function returns an integer value specifying the number of
        alarms it removed. If your application’s alarms can’t execute meaningfully
        when the application is not installed, you need to remove them by calling
        this function from the application’s RemoveScript function.
        alarmKeySuffix        A string used as a suffix in all alarm keys created by a
                              particular application; for example
                              ":AlarmSample1:NewtDTS".

Progress-Reporting Reference
        This section describes the protos and methods used for progress reporting.

[p. 14-13]
Progress-Reporting Proto
This section describes the protoStatusTemplate.

protoStatusTemplate
The protoStatusTemplate is a configurable status view used to report
the progress of lengthy operations to the user. You can use this proto to
create views containing animated graphical elements and status messages
similar to those used by the built-in applications and the system itself.

Note
Many applications can use the DoProgress function to report
progress to the user. The DoProgress function handles much
of the work that you must take care of yourself if creating your
own protoStatusTemplate view. For a list of criteria to use
in making this decision, see “Using DoProgress or Creating
Your Own protoStatusTemplate” beginning on page 17-18 in
Newton Programmer’s Guide. ◆
The protoStatusTemplate view is a container view based on
protoFloater that itself supplies a protoStatusIcon view and a
protoStatusCloseBox view as its view children. The system supplies
several special child protos to add graphical elements to this basic container
view, which declares itself as the base of this view hierarchy. These child
protos are described in the section “Status View Components,” immediately
following.
The protoStatusTemplate view provides two methods, ViewSet and
UpdateIndicator, that you can use to initialize or update the set of child
views displayed by a protoStatusTemplate view.

Slot description
initialSetup          A frame specifying initial values for configuring the
                      status slip and its components. For a complete
                      description this frame, see the description of the
                      ViewSet method.

[p. 14-14]
The following subsections discuss the status view components, the built-in
status view configurations, and the following methods: ViewSet,
UpdateIndicator, and CancelRequest.

Status View Components
Figure 14-1 illustrates the system-supplied protos used to add view
components to a protoStatusTemplate slip.

Figure 14-1      Status view components

[p. 14-15]
Figure 14-1      Status view components (continued)

Table 14-1 names the slot each component checks to update its screen
display. To update a particular view, include the slot specified in the “Name
of slot” column in the values slot of the setup argument to the ViewSet or
UpdateIndicator methods.

Table 14-1      Status view components

Proto                             Name of slot        Description
protoStatusIcon                  icon                 An icon.
protoStatusText                  statusText           Text.
protoTitleText                   titleText            Text.
protoStatusProgress              progress             A thumbnail gauge.
protoStatusGauge                 gauge                A horizontal gauge.

[p. 14-16]
Table 14-1      Status view components (continued)

Proto                            Name of slot         Description
protoStatusButton                primary (in a        A button.
                                 vConfirm view
                                 this may be
                                 secondary)
protoStatusCloseBox              closeBox             A close box.
protoStatusBarber                barber               A horizontal animated
                                                      barber pole.

The values you supply for the slots specified by Table 14-1 must follow the
rules described here for each proto:
protoStatusIcon
                       The value in the icon slot must be a bitmap frame, as
                       returned from GetPictAsBits function. Save this
                       value in the icon slot of your values frame.
protoStatusText
                       The value in the statusText slot must be a string.
                       Save this value in the statusText slot of your values
                       frame.
protoTitleText
                       The value in the titleText slot must be a string. Save
                       this value in the titleText slot of your values frame.
protoStatusProgress
               The value in the progress slot must be either a single
               integer (for example, 50) that reflects the current value
               of the gauge, or an array of integers giving the current
               value, minimum and maximum (for example, [50, 0,
               100]). By default, the minimum value is 0 and the
               maximum value is 100. Save this value in the progress
               slot of your values frame.

[p. 14-17]
protoStatusGauge
               The value in the gauge slot must be either a single
               integer (for example, 50) that reflects the current value
               of the gauge, or an array of integers giving the current
               value, minimum and maximum (for example, [50, 0,
               100]). By default, the minimum value is 0 and the
               maximum value is 100. Save this value in the gauge slot
               of your values frame.
protoStatusBarber
               Always set the value of the barber slot to true.
protoStatusButton
               The value in the primary slot must be a frame with a
               required text slot (the button’s text) and an optional
               script slot (the button’s ButtonClickScript
               method). If only the text slot is included, the default
               ButtonClickScript method calls the status slips, or
               the application’s base view’s CancelRequest method.
                      If you specify nil, or if you specify a frame and its
                      text slot is nil, the button is not drawn.
                      Also, if you include a ShiftItem method that returns
                      another view, the button “adjusts” its view if the view
                      returned by ShiftItem is not visible.
                      Save this value in the primary slot of your values
                      frame, or in the secondary slot in vConfirm view.
protoStatusCloseBox
               The value in the closeBox slot must be either nil or
               the close box’s ButtonClickScript method. If nil,
               then the close box is not drawn. Note that the default
               behavior is base:Close. Your ButtonClickScript
               should hide the view and add an action to the notify
               icon to reopen the status view. This way the user is still
               made aware that the operation is in progress, and can
               reopen the status view to cancel the operation.

[p. 14-18]
For more information, see the sections “Notify Icon”
                                 beginning on page 17-5 and “Using the Notify Icon”
                                 beginning on page 17-15, both in the Newton
                                 Programmer’s Guide.
                                 Save this value in the closeBox slot of your values
                                 frame.

           IMPORTANT
           The templates of each component view have viewBounds
           and viewJustify slots defined. Many of these templates
           use sibling justification. This can cause views to be drawn
           improperly if they are defined in a particular order within
           the kids array of the status template. This is because the
           sibling order is determined by the position of these
           component views within this kids array.
          You may override the viewBounds and viewJustify slots
          of any component view as necessary, however. Table 14-2
          lists the internally defined viewBounds and viewJustify
          slots for each component view template. ▲

           Table 14-2      Internally defined viewBounds and viewJustify slots

proto                       viewBounds                                viewJustify
protoStatusIcon            SetBounds (3,0,35,32)                    None.
protoStatusText            RelBounds (42,4,138,25)                  vjParentLeftH+
                                                                    vjParentTopV+
                                                                    vjTopV+vjLeftH
protoTitleText             RelBounds (10,6,170,25)                  vjParentLeftH+
                                                                    vjSiblingBottomV
                                                                    +vjTopV+vjLeftH
protoStatusProgress        RelBounds (0,7,32,40)                    vjParentCenterH+
                                                                    vjSiblingBottomV

[p. 14-19]
Table 14-2      Internally defined viewBounds and viewJustify slots

proto                      viewBounds                                viewJustify
protoStatusGauge          RelBounds (0,6,166,14)                   vjParentCenterH+
                                                                   vjSiblingBottomV
protoStatusBarber         RelBounds (0,8,166,10)                   vjParentCenterH+
                                                                   vjSiblingBottomV
protoStatusButton         SetBounds (-25 -                         vjParentRightH+
                          StdButtonWidth(theStringShown),          vjParentBottomV+
                           -18,-25,-5)                             oneLineOnly+
                                                                   vjCenterV

          Built-in Status View Configurations
          There are six built-in configurations of the protoStatusTemplate:
          vGauge, vBarber, vStatus, vStatusTitle, vConfirm, and vProgress.
          Figure 14-2, “Built-in status view configurations” on page 14-20 shows each
          type of status view as it appears on a Newton device. The arrows in this
          graphic point to the name of the slot in the values frames by which you
          would refer to each particular element in a status view. The values frame is
          used in the setup parameter to the ViewSet and UpdateIndicator
          methods, or in the InitialSetup frame. For example, to set the value of
          the string in a vStatus view called myView, use the following code:

           myView:ViewSet({name:'vStatus,
                          values:{statusText:theStringToDisplay}
                          });

           To change the value of the string displayed under the gauge in a vGauge
           view called myOtherView, use the following code:

           myOtherView:ViewSet({ name:'vGauge,
                                 values:{titleText:theStringToDisplay}
                             });

[p. 14-20]
Figure 14-2      Built-in status view configurations

[p. 14-21]
Figure 14-2      Built-in status view configurations (continued)

[p. 14-22]
Figure 14-2      Built-in status view configurations (continued)

Any element not included in the initial call to ViewSet or in the
InitialSetup frame is not included in the status view. The close box is an
exception to this rule, however. It is included unless explicitly omitted (by
including a closebox slot with the value nil in the values frame).

ViewSet
statusView:ViewSet(setup)
Initializes or updates status view components and values as specified by the
setup frame. When this message is sent to a closed status view it must be
followed by the Open message to display the view. When this message is
sent to an open status view, it redraws the view hierarchy in addition to
setting up the view children.
When using this method to initialize the status view—in other words, the
first time you invoke this method, before actually opening the status view—
you must supply all the values the status view requires, including those
specifying the components of the view (such as a vGauge indicator) and any
others that are appropriate (such as the indicator’s position). Once the status
view is open, you need only pass those values you need to update, such as

[p. 14-23]
the position of the vGauge indicator—values that are not changed remain in
effect. See also the description of UpdateIndicator method on 14-24.
setup                 A frame specifying the set of view templates and other
                      values used to instantiate or update the status view.
                      This frame can contain the following slots:
                      appSymbol The application symbol of the application
                                displaying the status slip.
                      name      A symbol specifying the template that
                                provides one or more components of the
                                status view, such as a gauge, title text,
                                message text, an icon, and so on. This
                                symbol can be one of the system-supplied
                                values 'vGauge, 'vBarber, 'vStatus,
                                'vStatusTitle, 'vConfirm,
                                'vProgress, or a symbol representing
                                your own template. If you provide your
                                own template, be sure to declare all its
                                component views to the
                                protoStatusTemplate view.
                      values    A frame containing the values to be set or
                                updated in the view component specified
                                by the name slot. This frame may contain
                                slots that supply text, an icon, and other
                                configurable elements of the specified
                                view component. This frame should
                                contain a slot for each view component
                                you wish to update. The name of the slot
                                must be one of the names listed under the
                                “Name of slot” column of Table 14-1. The
                                value of this slot should be set as
                                described in the list immediately
                                following Table 14-1.
                                For example, Table 14-1 states that the
                                value of a protoStatusText view is
                                held in its statusText slot. Thus, your
                                values frame needs to contain a
                                statusText slot. The list following

[p. 14-24]
Table 14-1 states that the value stored in
                                    this slot must be a string, so your
                                    values.statusText slot must contain
                                    a string.

                      IMPORTANT
                      You cannot change the minimum and maximum values
                      of a gauge by calling ViewSet once initial values have
                      been declared. However you may use the following
                      code to convert a three element [minValue, currValue,
                      maxValue] array into an integer with the proper gauge
                      setting:
                      theInteger := Floor(((value - minValue)/
                      (maxValue - minValue)) * (oldMax - oldMin) +
                      oldMin); ▲

UpdateIndicator
statusView:UpdateIndicator(setup)
Updates values and redraws protoStatusGauge, protoStatusBarber,
and protoStatusProgress views. Using this method is faster than
performing the same action with the ViewSet method. Use this method
only on views that are already open.
setup                 See the description of the ViewSet method on
                      page 14-22. You need only include in this frame the
                      values that have changed, rather than the entire set-up
                      frame you would pass to the ViewSet method.

CancelRequest
myAppBaseOrMyStatusSlip:CancelRequest(why)
Provides an opportunity for you to perform any necessary housekeeping
when the user cancels an operation in progress. This method is only called if
you do not provide a ButtonClickScript (via the script slot) in your
protoStatusButton.

[p. 14-25]
myAppBaseOrMyStatusSlip
                 Your status slip or application base view. This method is
                 sent to your status slip if it has a CancelRequest
                 method, otherwise it is sent to your application base
                 view (or transport object).
why                   A symbol specifying why the operation was aborted. If
                      the user tapped a protoStatusButton the symbol
                      'userCancel is passed. If the operation was cancelled
                      for power-related reasons, the symbols 'powerOff or
                      'emergencyPowerOn might be sent.

Progress-Reporting Functions
This section describes the progress-reporting methods and functions.

DoProgress
DoProgress(kind, options, workFunc)
Displays a status slip, calls the function object you pass as one of its
arguments, and returns a value indicating how the slip was dismissed. The
slip can optionally include a title, message text, and an animated bar gauge
or barber pole progress indicator. This method returns the 'cancelled
symbol when the user cancels the operation; otherwise, this method returns
nil.
kind                  The kind of gauge view component to display in the
                      status slip. The 'vGauge symbol specifies that a
                      horizontal progress gauge is to be displayed. The
                      'vBarber symbol specifies that a barber pole gauge is
                      to be displayed. The value nil specifies that no gauge is
                      to be displayed.

[p. 14-26]
options               A frame specifying optional characteristics of the
                      progress slip. This frame contains the following slots:
                      closebox      Required. You must place the value nil
                                    in this slot to hide the close box normally
                                    provided by the status slip.
                      gauge         Required when the kind parameter has the
                                    'vGauge value. An integer specifying the
                                    percentage of the operation completed.
                      barber        Required when the kind parameter has the
                                    'vBarber value. The value true
                                    specifies that the barber pole gauge is to
                                    be animated when the workFunc function
                                    calls the SetStatus method.
                      icon          Optional. A bitmap icon displayed in the
                                    upper-left corner of the status slip.
                                    Typically it identifies the operation (such
                                    as Find) or the application displaying the
                                    progress slip.
                      statusText
                                Optional. A string displayed at the top of
                                the status slip. It displays the name of the
                                operation in progress or the name of the
                                application that displays the slip. If the
                                slip displays an optional icon, the
                                statusText string is displayed to the
                                right of it.
                      titleText Optional. A string displayed at the bottom
                                of the status slip. This string can be used
                                to provide additional information
                                regarding the operation’s progress.
workFunc              A function object accepting as its sole argument the
                      view that is the status slip. This function object
                      performs the operation on which DoProgress reports
                      status. As the operation proceeds, this function updates
                      the progress slip’s gauge and title text periodically by
                      calling the SetStatus method of the object passed as

[p. 14-27]
its argument. For example, the following code fragment
                       does some work and updates the progress gauge and
                       title text with each iteration of the loop:

local myOpts :=
         {closebox:nil,
         icon: kMyIcon,
         statusText: kAppName,
         gauge: 10,
         titleText:"One moment, please…"}

                workFunc := func (contextView) begin
                   for x := 1 to 10 do begin
                      myOpts.gauge := :SomeWork();
                      contextView:SetStatus('vGauge,myOpts);
                   end; // for loop
                end; // workFunc

                       The following variation displays a barber pole gauge
                       instead of a progress gauge; the only difference is the
                       substitution of the barber slot for the gauge slot in the
                       frame passed as the second argument to the
                       SetStatus method:

                func (contextView) begin
                   for x := 1 to 10 do begin
                      local busyStr := :SomeWork();
                      contextView:SetStatus('vGauge,
                                     { titleText:busyStr,
                                         barber: True}
                   end; // loop
                end; // workFunc

                       The parameters to the SetStatus method are the same
                       as the first two parameters to the DoProgress

[p. 14-28]
function. Any slots specified in options passed to the
                      SetStatus method override the original slot values
                      passed to the DoProgress function; those that are not
                      specified remain as originally passed to the
                      DoProgress function.
                      Your workFunc function must be of the form:
                      func (contextView) begin ... end
                      contextView   The view that is the status slip containing
                                    the gauge, text, and icon displayed by the
                                    DoProgress method.

SetStatus
contextView:SetStatus(kind, options)
Updates the status view provided by the DoProgress method. The
SetStatus method must be called from within the work function passed as
an argument to the DoProgress method. If the user taps the Stop button,
the SetStatus function throws an exception. It is very important that your
own error handling code passes this exception on to the system. For details
see “Using the DoProgress Function” beginning on page 17-16 in Newton
Programmer’s Guide.
See also the description of the workFunc parameter to the DoProgress
method, beginning on page 14-25.
kind                  The kind of gauge view component being displayed in
                      the status slip. The 'vGauge symbol specifies that a
                      horizontal progress gauge is being displayed. The
                      'vBarber symbol specifies that a barber pole gauge is
                      being displayed. The value nil specifies that no gauge
                      is being displayed.

[p. 14-29]
options               A frame specifying optional characteristics of the
                      progress slip. This frame contains the following slots:
                      gauge         Required when the kind parameter has the
                                    'vGauge value. An integer specifying the
                                    percentage of the operation completed.
                      barber        Required when the kind parameter has the
                                    'vBarber value. The value true
                                    specifies that the barber pole gauge is to
                                    be animated when the workFunc function
                                    calls the SetStatus method.
                      icon          Optional. A bitmap icon displayed in the
                                    upper-left corner of the status slip.
                                    Typically it identifies the operation (such
                                    as Find) or the application displaying the
                                    progress slip.
                      statusText
                                Optional. A string displayed at the top of
                                the status slip. It displays the name of the
                                operation in progress or the name of the
                                application that displays the slip. If the
                                slip displays an optional icon, the
                                statusText string is displayed to the
                                right of it.
                      titleText Optional. A string displayed at the bottom
                                of the status slip. This string can be used
                                to provide additional information
                                regarding the operation’s progress.

ShowBusyBox
ShowBusyBox(showIt) //platform file function
Shows or hides the automatic busy cursor.

IMPORTANT
This function is not defined in all ROM versions and is
supplied by the NTK Platform file. Call it using this syntax:
call kShowBusyBoxFunc with (showIt);                  ▲

[p. 14-30]
showIt                A Boolean that specifies whether to show or hide the
                      automatic busy cursor. Specify true to show the busy
                      icon until control returns to the system. Specify nil to
                      hide the busy icon for the rest of the current iteration of
                      the system event loop.
The return value of this function is undefined; do not rely on it.

AddAction
notifyIcon:AddAction(title, cbFn, args)
Registers the specified callback function with the notify icon, adds a text item
to the notify icon’s menu and returns an object representing the callback
function that was added. Your application should save this object to pass to
the KillAction method.
If no actions were present when the AddAction method is called, the notify
icon appears. If the menu is displayed when this method is called, its
behavior is undefined. (Currently this function closes the menu but you must
not rely on this behavior.)
notifyIcon            The notify icon view. You can get a reference to this
                      view by using code similar to the following example:
                      local icon := GetRoot().notifyIcon
title                 String that appears in the notify icon’s pop-up menu.
cbFn                  Function object to be executed when the user chooses
                      the title item from the notify icon’s menu.
args                  Array of arguments to the cbFn function. Pass nil for
                      this value if the cbFn function accepts no arguments.

[p. 14-31]
KillAction
        notifyIcon:KillAction(obj)
        Removes an action from the notify icon’s menu. If the action removed is the
        last action, the notify icon disappears. If the menu is displayed when this
        method is called, its behavior is undefined.
        notifyIcon            The notify icon view. You can get a reference to this
                              view by using code similar to the following example.

                              local icon := GetRoot().notifyIcon
        obj                   Saved object returned when this action was added by
                              the AddAction method.

Power Registry Reference
        This section describes functions that provide power-management
        information and that register callback functions to be executed when the
        Newton device is powered on or off.

        BatteryCount
        BatteryCount()
        Returns the count of installed battery packs. Battery 0 is always the primary
        cell pack. Battery 1 is always the backup battery.

        BatteryStatus
        BatteryStatus(which)
        Returns a status frame for the specified battery.
        which                 An integer identifying the battery for which to return
                              status information. The value 0 specifies the primary
                              battery pack. The value 1 specifies the backup battery.

[p. 14-32]
The status frame returned contains the following slots:
batteryType     Contains one of the following symbols, or an integer:
                'alkaline Battery is standard alkaline.
                'nicd          Battery is nickel-cadmium.
                'nimh          Battery is nickel-metal hydride.
                'lithium Battery is lithium.
batteryVoltage A real number giving the current battery voltage.
batteryCapacity
                An integer, indicating the percentage of a full charge
                that the battery contains.
batteryLow      An integer, indicating the percentage of a full charge at
                which the “low battery” warning should be triggered by
                the system.
batteryDead     An integer, indicating the percentage of a full charge at
                which the “dead battery” warning should be triggered
                and the unit shut down by the system.
acPower         Contains a symbol ('yes or 'no) indicating whether or
                not the unit has AC power applied. Note that this does
                not imply that the battery is charging. See
                chargeState to determine that.
acVoltage       A real number giving the AC voltage being supplied by
                an AC adapter, or nil if AC power is not supplied.
chargeState     Contains one of the following symbols, or an integer:
                'discharging
                               The battery is not charging.
                'trickleCharging
                               The battery is trickle-charging.
                'fastCharging
                               The battery is fast-charging.
                'fullyCharged
                               The battery is fully charged.
chargeRate      An integer giving the number of minutes until the
                battery is charged or discharged, depending on
                chargeState.

[p. 14-33]
chargeCurrent         A real number indicating the current, in milliamps,
                      being supplied to charge the battery, if it is charging. If
                      the battery is discharging, this is the current supplied
                      from the battery to the system.
ambientTemp           A real number indicating the ambient temperature in
                      degrees Celsius.
batteryTemp           A real number indicating the battery temperature in
                      degrees Celsius.

Note
A nil value for a slot means the underlying hardware
cannot supply this information. The slots containing symbol
values (batteryType, chargeState, acPower) may
contain integers if the battery driver returned something
other than the values listed here. ◆

RegPowerOff
RegPowerOff(callbackID,callBackFn)
Registers a function object to be executed when the Newton powers off. The
arguments passed by the system to your callback function indicate the
reason for the shutdown operation and its current state. Your callback must
respond to all cases and must return a value indicating to the system
whether to proceed with shutdown.
The value returned by the RegPowerOff function is unspecified and may
change in the future; do not rely on values returned by this function.
callbackID            A unique symbol identifying the function object to be
                      registered; normally, the value of this parameter is the
                      application symbol or some variation on it.
callBackFn            The function object to be executed when the Newton
                      powers off. This function object accepts two arguments
                      and must be of the form

                      func(what,why) begin... end;

[p. 14-34]
IMPORTANT
                                     This callback function must not call the RegPowerOff
                                     or UnRegPowerOff functions. ▲
                                     This function object must return a value indicating
                                     whether to continue the power-off sequence or delay it.
                                     When responding to the 'okToPowerOff symbol, the
                                     value true specifies that shutdown may continue and
                                     the value nil cancels the shutdown process. Returning
                                     the value 'holdYourHorses delays the impending
                                     shutdown until you call the PowerOffResume function.
                                     what            The state of the shutdown sequence, as
                                                     indicated by the 'okToPowerOff and
                                                     'powerOff symbols. Table 14-3
                                                     summarizes the meanings of these
                                                     symbols.
                                     why             The reason for the shutdown operation, as
                                                     indicated by one of the symbols 'user,
                                                     'idle, or 'because. Table 14-4
                                                     summarizes the meanings of these
                                                     symbols.

              Table 14-3      Values for what parameter to RegPowerOff function

Argument              Meaning               Possible response       Meaning
'okToPowerOff         Shutdown             nil                      Cancel shutdown.
                      requested.
'okToPowerOff         Shutdown             true                     Continue shutting down.
                      requested.
'powerOff             Shutdown             'holdYourHorses          Delay shutdown until
                      imminent.                                     PowerOffResume is
                                                                    called.
'powerOff             Shutdown             nil                      Continue shutting down.
                      imminent.
any other value       Unspecified.         nil                      N/A

[p. 14-35]
Table 14-4      Values for why parameter to RegPowerOff function

Argument              Meaning
'user                 User cycled power switch.
'idle                 Going to sleep.
'because              Unspecified.

For more information, see “Registering Power-Off Functions” beginning on
page 17-25 in Newton Programmer’s Guide.

UnRegPowerOff
UnRegPowerOff(callBackID)
Unregisters the specified callback function from the power-off notification
mechanism. The value returned by this function is unspecified; do not rely
on it.
callbackID                A unique symbol identifying the function object to be
                          unregistered. This symbol was passed to the
                          RegPowerOff function to register this callback function
                          with the power-off notification mechanism. Normally,
                          the value of this parameter is the application symbol or
                          some variation on it.

PowerOffResume
PowerOffResume(callbackID)
Used to resume a final power-off sequence which you have temporarily
delayed. For details, see the description of the RegPowerOff function
beginning on page 14-33. The value returned by the PowerOffResume
function is unspecified and may change in the future; do not rely on values
returned by this function.
callbackID                A unique symbol identifying the power-off handler that
                          delayed the power-off sequence. This symbol was
                          passed to the RegPowerOff function to register the

[p. 14-36]
handler with the power-off notification mechanism.
                      Normally, the value of this parameter is the application
                      symbol or some variation on it.

RegPowerOn
RegPowerOn(callbackID,callBackFn)
Registers a function object to be executed when the Newton powers on. The
arguments passed by the system to your callback function indicate the
reason the Newton device was powered on.
The value returned by the RegPowerOn function is unspecified and may
change in the future; do not rely on values returned by this function.
callbackID            A unique symbol identifying the function object to be
                      registered; normally, the value of this parameter is the
                      application symbol or some variation on it.
callBackFn            The function object to be executed when the Newton
                      powers on. This function object accepts a single
                      argument and must be of the form

                      func(why) begin... end;

                      IMPORTANT
                      This callback function must not call the RegPowerOn or
                      UnRegPowerOn functions. ▲
                      why           The reason the Newton device was
                                    powered on, as indicated by one of the
                                    symbols 'user, 'emergencyPowerOn,
                                    'serialgpi, 'alarm, or 'cardlock.
                                    Table 14-5 summarizes the meanings of
                                    these symbols. For more information, see
                                    “Registering Power-On Functions”
                                    beginning on page 17-24 in Newton
                                    Programmer’s Guide.

[p. 14-37]
Table 14-5      Values for why parameter to RegPowerOn function

Symbol                         Meaning
'user                          User cycled power switch.
'emergencyPowerOn              Last shutdown did not complete correctly.
'serialgpi                     +5 volts on serial port GPI Pin (pin 7).
'alarm                         Power-on caused by alarm.
'cardlock                      Card inserted or removed.

UnRegPowerOn
UnRegPowerOn(callbackID)
Unregisters the specified callback function from the power-on notification
mechanism. The value returned by this function is unspecified; do not rely
on it.
callbackID             A unique symbol identifying the function object to be
                       unregistered. This symbol was passed to the
                       RegPowerOn function to register this callback function
                       with the power-on notification mechanism. Normally,
                       the value of this parameter is the application symbol or
                       some variation on it.

RegLogin
loginScreen:RegLogin(callbackID, callBackFn)
Registers a function object to be executed when the user gets past the login
screen—either by entering the correct password or because no password is in
use. For tasks involving human interface, use of the login screen script is
usually more appropriate than using a power-on script. The value returned
by the RegLogin method is unspecified and may change in the future; do
not rely on values returned by this function.

[p. 14-38]
For related information, see the description of the RegPowerOn function
beginning on page 14-36.
loginScreen           The view displayed just after the Newton is powered
                      on. If the Newton device is password protected, this
                      view will contain a number pad to enter the password
                      into. You can use code similar to the following fragment
                      to obtain a reference to the login screen:

                      local login := GetRoot().sleepScreen;
callbackID            A unique symbol identifying the function object to be
                      registered; normally, the value of this parameter is the
                      application symbol or some variation on it.
callBackFn            The function object to be executed when the Newton
                      powers on. This function object accepts no arguments
                      and must be of the form

                      func () begin ... end;

                      IMPORTANT
                      This callback function must not call the RegLogin or
                      UnRegLogin functions. ▲

UnRegLogin
loginScreen:UnRegLogin(callbackID)
Removes the specified callback function from the registry of functions called
by the login screen. The value returned by this function is unspecified; do not
rely on it.
loginScreen           The view that is displayed just after the splash screen
                      when the Newton is powered on. You can use code
                      similar to the following fragment to obtain a reference
                      to the login screen:

                      local login := GetRoot().sleepScreen;

[p. 14-39]
callbackID            A unique symbol identifying the function object to be
                      unregistered. This symbol was passed to the
                      RegPowerOn function to register this callback function
                      with the power-on notification mechanism. Normally,
                      the value of this parameter is the application symbol or
                      some variation on it.
