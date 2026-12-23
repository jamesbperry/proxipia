# Newton Programmer's Reference 2.0, Chapter 1: Getting Started Reference

> Source: Newton Programmer's Reference, for Newton 2.0 (Apple, 1996). Converted from PDF with
> layout kept; figures are missing. `[p. N-M]` lines mark where each book page starts.

[p. 1-1]
This chapter describes the view classes, protos, and functions useful for
        creating any application.

View Classes and Protos

        clView
        The clView view class is the base view class. It implements a generic view
        that has no special characteristics or specific kind of data associated with it.
        This view class does not support recognition, gestures, or user input of any
        kind.
        When a clView is used as the base view of an application, it typically
        includes many application-specific slots containing global data and methods
        for use by its child views (which automatically inherit parental slots if they
        are not overridden). The minimal slots of interest are listed below.

[p. 1-2]
Slot descriptions
viewBounds            Set to the size and location where you want the view to
                      appear.
viewFlags             The default setting is vVisible.
viewFormat            Optional. The default setting is nil.
Here is an example of a template defining a view of the clView class:

sampleApp := {...
   viewClass: clView,
   viewBounds: {left:0, top:0, right:200, bottom:200},
   viewFlags: vApplication+vClickable,
   viewFormat: vfFrameBlack+vfPen1+vfShadow1,
   viewJustify: vjParentCenterH,
   viewEffect: fxUp+fxSteps(8),
   declareSelf: 'base, // for closebox child

   // methods and other view-specific slots
   ViewSetupFormScript: func()...
...}

protoApp
This proto is used to create a simple application base view. It is a view with a
title at the top and a status bar at the bottom. The user can tap on the clock

[p. 1-3]
icon to see the current time, or on the close box to close the application. Here
is an example:

Slot descriptions
title                 A string that is the title. This title appears in a title bar at
                      the top of the view.
viewBounds            Set to the size and location where you want the view to
                      appear. By default it is centered horizontally within its
                      parent view.
viewFlags             The default setting is vVisible + vApplication.
                      Do not change these flags, but you can add others if you
                      wish.
viewJustify           Optional. The default setting is vjParentCenterH.

[p. 1-4]
viewFormat            Optional. The default setting is vfFillWhite +
                              vfFrameBlack + vfPen(1) + vfInset(1) +
                              vfShadow(1).
        declareSelf           Do not change. This slot is set by default to 'base. This
                              identifies the view to be closed when the user taps the
                              close box.
        The protoApp has two child views: a title and a status bar.
        Here is an example of a template using protoApp:

        myApp := {...
        _proto: protoApp,
        title: "My Application",
        // set bounds relative to screen size
        ViewSetupFormScript: func()
           begin
           local b := GetAppParams();
           self.viewBounds.top := b.appAreaTop + 2;
           self.viewBounds.left := b.appAreaLeft;
           self.viewBounds.bottom := b.appAreaHeight - 7;
           self.viewBounds.right := b.appAreaWidth - 21;
           end
        ...}

Functions

        Application-Defined Functions
        This section describes functions that are called when applications and other
        parts are installed and removed from the Newton device.

[p. 1-5]
InstallScript
InstallScript(partFrame) // for application part
InstallScript(partFrame, removeFrame) // for auto part
This function in the application or auto part is executed when the package is
activated on the Newton or when the Newton is reset.
partFrame             The part frame. For an application part, this frame
                      contains a slot named theForm, which contains a
                      reference to your application’s base template. For an
                      auto part, there is no theForm slot.
removeFrame           This parameter is passed to this function only if an auto
                      part is being installed, otherwise, only one parameter is
                      passed. The removeFrame parameter is the frame that
                      will be passed to the auto part RemoveScript
                      function. This frame contains a single slot,
                      RemoveScript, which contains a copy of the
                      RemoveScript function. Note that you can add
                      additional slots to this frame.
For application parts, the system executes a deep clone of the
InstallScript function, so you don’t normally need to use
EnsureInternal within it. It’s recommended that you keep the
InstallScript function as small as possible for application parts, because
the function is copied into the NewtonScript heap as a result of the deep
clone. If you need to execute a lot of code, you might want to make a method
in the application base template and send it a message from your
InstallScript. You can access the base template using the expression
partFrame.theForm. The code in the application method won’t be deep
cloned since it’s not part of the InstallScript function.
For auto parts, the InstallScript function is not cloned or copied. You
must use EnsureInternal within this function as appropriate, to prevent
the warning to reinsert the card.

[p. 1-6]
DeletionScript
DeletionScript()
This function in the part is executed when the package is deleted by the user
from the Extras drawer. Typically this function is used to do clean-up
operations that you might need to do when the part is deleted.
This function applies to all types of package parts, except for store parts.
After the DeletionScript function is executed, the RemoveScript
function is also executed (for application and auto parts only).

DoNotInstallScript
DoNotInstallScript()
This function in the part is executed before the package is first loaded onto a
Newton store from some external source. It gives the parts in the package a
chance to prevent installation of the package. If any part returns a non-nil
value from this function, the package is not installed.
You should provide the user with some kind of feedback if package
installation is prevented, rather than silently failing.
This function applies to all types of package parts, except for store parts.

RemoveScript
RemoveScript(frame)
This function in the application or auto part is executed when the package is
deactivated.
frame                 For an application part, this parameter is equivalent to
                      the part frame. Note that because the application has
                      been removed, the theForm slot contains an invalid
                      reference. For an auto part, this parameter is the same
                      removeFrame parameter passed to the InstallScript
                      function. Note that the InstallScript function can
                      add additional slots to this frame.

[p. 1-7]
Note that the function that is executed is actually a clone of the
RemoveScript function in your part.
If the application or auto part package is deleted by the user from the Extras
drawer, the DeletionScript function is executed before the
RemoveScript function.
