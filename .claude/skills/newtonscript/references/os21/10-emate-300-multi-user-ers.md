# Newton OS 2.1 Engineering Documents, Chapter 10: eMate 300 Multi-user ERS

> Source: Newton OS 2.1 Engineering Documents (Apple, preliminary draft, Oct 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 10-1]
eMate 300 Multi-user ERS 10
In some classrooms eMate 300 units will be assigned to particular students
who will keep their work on the eMate 300 for several days or longer. The
eMate 300 unit will be used by several different people over the course of the
day. This requires the ability to protect one students data from other
students. When a user wakes up the eMate 300 they will be asked for a user
name and if applicable, a password. Applications designed to be used with
eMate 300, including our own NewtonWorks, will create a separate soup for
each student. The connection application will only backup the work (soups)
of the currently signed in student.
3rd party applications not modified to work with eMate 300 will work just as
they do on other Newtons--all users will see all data.
Configuration UI 10
The Teacher Setup application appears in both the Extras drawer (in the
Unfiled Icons folder), and the Easy Extras drawer. The first time this
application is opened, it prompts the user to specify a password. Figure 8-1
depicts the slip in which the user sets the password to be used.

[p. 10-2]
Figure 8-1 The set password slip
When the application is opened subsequently, it displays the get password
slip shown in Figure 8-2. The user can also change the current password
from within this slip.
Figure 8-2 The get password slip
Once the password slip has been navigated successfully, the application
displays the Teacher Setup slip, shown in Figure 8-3. This slip specifies
whether the eMate 300 is to operate in a limited-access Classroom Mode or in
Full Newton System mode.

[p. 10-3]
Figure 8-3 The Teacher Setup slip
The Classroom Options button in the Teacher Setup slip displays the
Classroom Options slip shown in Figure 8-4.
Figure 8-4 The Classroom Options slip

[p. 10-4]
The Classroom Options slip specifies the following configuration options,
which apply to Classroom mode as well as to Full Newton System mode:
■ select the printer with which the eMate 300 is to connect automatically on
demand.
■ select the desktop computer with which the eMate 300 is to connect
automatically on demand.
■ disable automatic spell-checking
■ specify password and user login behaviors avaliable in multi-user mode.
When the “Require password for each user” checkbox is selected,the
eMate 300 holds a separate password for each of multiple users. When the
“Allow only listed users” checkbox is selected, the eMate 300 does not
permit the creation of new users at login time.
Additionally, the Classroom Options slip provides the Edit Extras and Edit
Users buttons, described immediately following.
 The Edit Extras button, shown inFigure 8-5, displays a slip that specifies the
applications visible to Classroom mode users of the Extras Drawer. Selecting
the checkbox next to an item in this slip makes the corresponding application
visible in the Extras Drawer while in Classroom mode.

[p. 10-5]
Figure 8-5 The ExtrasApplications slip
When the user taps the "Select Recommended Apps" button, the list is
refreshed to show only the default applications that should appear in
Classroom Extras.
The Edit Users button displays a Users slip similar to the one pictured in
Figure 8-6. From this slip, the teacher can add, delete, or edit users and their
associated passwords.

[p. 10-6]
Figure 8-6 The Users slip
The “Delete” button removes the user account information (name and
password) associated with one or more users selected in the Users slip.
Before deleting this information, the Delete button warns of the destructive
nature of this action by displaying an alert similar to those shown in
Figure 8-7.

[p. 10-7]
Figure 8-7 User-deletion alerts
User Login Interface 10
Whenever the eMate 300 wakes, it displays a login slip similar to the one
shown in Figure 8-8. The Name picker in this slip is used to specify a user
name. If the “Allow only listed users to login” option in the Teacher Setup
application’s Classroom Options slip is selected(page 10-3), the Name picker
does not include the “New User” item.

[p. 10-8]
Figure 8-8 User login slip
Password-protected units also require the user to enter a password in the
login slip. The Password line also accepts the Teacher Setup password in
lieu of an individual user’s password. If the “Require Password for each
user” checkbox in the Classroom Options slip is not selected, the Password
line does not appear in the login slip.
The Change Password button displays the set password slip (page 10-2),
which requires entry of the valid password before a change is allowed. This
slip also accepts the Teacher Setup password in lieu of an individual user’s
password.
The New User item in the Names picker displays the New User slip shown
in Figure 8-9. The New User slip is also displayed by the New User button
on the Users slip (page 10-6) made available by the Edit Users button in the
Classroom Options slip (page 10-3).

[p. 10-9]
Figure 8-9 New user slip
Note that here, too, if "Require Password" is not on, the password line does
not appear in the slip.
After logging in, the user is in the eMate 300 and can begin work. For all
applications that have been written to work with eMate 300, the user will
only see the data that has been created by the current user. For other
applications (including all of the built-in applications) the user will see all of
the data.
The data will be hidden by creating a separate soup for each user. The name
of the user will be saved in the soup info in a userName slot. Each "aware"
application will use the correct soup based on the current user. Each
application will also register for changes to the current user slot in
userconfiguration so that it can change users after the eMate 300 wakes up.
The eMate 300 connection application will know to look into the soup's info
and only backup and restore the data for the current user.
If the user switches to single-user mode from multi-user mode, the generic
(e.g. "NewtonWorks") soup will be shown.

[p. 10-10]
Developer API 10
Applications will have to do a few special things to work in "multi-user"
mode:
■ When the application opens, check the current user and open the
appropriate soup. Your application can name its soups anything you want
(soup1, soup2, etc.). The only requirement is that your application provide
a GetBackupSoupNames method that returns an array of the names of the
soups for the current user, so Connection for the classroom can work
properly.
GetBackupSoupNames 10
GetBackupSoupNames()
Returns an array of strings corresponding to the names of this application's
soups for the current user.
■ The application must also be aware that the current user can change while
the application is open. To handle this, the application can register for
userconfiguration changes while it's open. Here's an example of how the
method that responds to userconfig changes should look:
func(changeSym) begin
if changeSym = 'KCurrentUser then
GetRoot().HomePage:MultiUserSwitch('newtWorks);
end
MultiUserSwitch(appSymbol) handles the regular case, by closing and
reopening the application when the user changes.
MultiUserSwitch 10
MultiUserSwitch(appSymbol)
Performs setup and housekeeping tasks required to change users.

[p. 10-11]
GetUserConfig 10
GetUserConfig(userSym)
Returns a string corresponding to the name of the specified user, or nil if the
unit is not in multi-user mode.
userSym Symbol specifying the current user. The only valid value
for this argument is the 'KCurrentUser symbol
GenSoupName 10
GetRoot().HomePage:GenSoupName(soupName, currentUser)
Returns a string that can be used as the soup name for a given user.
GenSoupName concatenates the soupName and the userName, putting a
colon in between. If the userName is nil (indicating that the unit is not in
multi-user mode), the soupName is returned without being modified.
The userName is limited to 19 characters. You must ensure that the user’s
soup name doesn't exceed 19 characters if it will be used in multi-user mode.
KClassroomAware slot 10
An application that works in Classroom mode can set the
'KClassroomAware slot in its base view, causing the application to be
checked by default in the Edit Extras slip.
Compatibility Information 10
For applications to be compatible with multi-user mode, they must meet
several requirements:
1. There should be no folder tab in the application. Because folders are
stored on a per-application basis, one user could delete a folder that another
user needs, which would be very confusing.
2. The application must follow the rules in the Developer API section above.

[p. 10-12]
Applications that don't meet these requirements should not set the
'KClassroomAware slot. These applications still appear in the Edit Extras
slip, but are not selected by default.
