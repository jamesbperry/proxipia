# NewtonScript Programming Language, Chapter 3: Flow of Control

> Source: The NewtonScript Programming Language (Apple, 1996). Converted from PDF text: figures are missing, and some tables
> and code listings lost their layout.

[p. 3-1]
This chapter discusses the syntax and semantics of the standard flow-ofcontrol mechanisms including compound expressions, conditional
expressions and iterators.
Also included is a discussion of the non-standard flow-of-control mechanism
called exception handling that NewtonScript uses to control exceptional
situations or errors.
Compound Expressions 3
begin
expression1;
expression2;
…
expressionN[;]
end
begin expression expression ; ; end

[p. 3-2]
In NewtonScript, the keywords begin and end are used to group expressions,
not to create structured blocks that define the scope of variables, as they are
in some languages.
This construct is useful in conditional expressions, in any of the looping
expressions, and in function definitions. In fact, anywhere the syntax
specifies a single expression, you can use a compound expression instead.
The compound expression returns the result of the last expression.
expression Consists of any valid NewtonScript expression; it must
be separated from the next expression by a semicolon,
unless it is the last expression in the compound
expression. In this case, the keyword end separates it
from any following expressions.
If you want to execute more than one expression in a conditional expression,
use the keywords begin and end to group the expressions as shown in
this example:
if x=length(myArray) then
begin
result := self:read(x);
print(result)
end
If…Then…Else 3
if testExpression then expression [;]
[else alternateExpression]
The if…then…else construct allows you to dictate programmatic flow of
control using test conditions.
if testExpression then expression ; else alternateExpression

[p. 3-3]
As is standard in other programming languages, you use an if expression to
carry out one set of operations, when the condition you set up in a test
expression is true, and another set of operations when the text expression
evaluates to nil.
The if expression returns the value of its expression or alternateExpression.
clause, unless the test condition is not true and there is no else clause. In
that case, nil is returned.
testExpression Consists of an expression that tests for the truth of a
condition. If the test expression evaluates to anything
other than nil, the expression following it is executed.
expression Consists of any valid NewtonScript expression. A
compound expression may be substituted. (For more
information see the section “Compound Expressions.”)
This expression is executed if the test is true; its value is
returned as the value of the if expression.
alternateExpression Consists of any valid NewtonScript expression. A
compound expression may be substituted. (For more
information see the section “Compound Expressions.”)
The else clause, along with the alternateExpression that
follows it, is executed if the test expression evaluates
to nil.
An else clause binds to the nearest unmatched if-then clause.
Iterators 3
NewtonScript includes these iterators:
■ For
■ Foreach
■ Loop

[p. 3-4]
■ While
■ Repeat
■ Break
For 3
for counter := initialValue to finalValue [by incrValue ] do expression
The for loop performs a set of expressions repeatedly, until a loop counter
variable equals or exceeds a specified final value or a Break expression is
reached. A counter variable keeps track of the number of times the loop has
executed. You specify the initial value and final value of the counter variable.
If you choose not to specify the amount to increase (or decrease) the counter
by using the optional keyword by followed with an incremental value, the
counter gets incremented by the default value of 1.
A for loop expression returns nil (or the argument of a break expression, if
one is used to terminate the loop.)
counter This symbol is set to the value of the initialValue
expression when a for loop starts. After each repetition
of the loop, the counter variable is incremented by the
value of incrValue. or by the default value of 1 if an
incremental value is not specified.
The counter symbol is automatically declared as a local
by the NewtonScript compiler.
On loop exit the value of counter is undefined. It is an
error to change its value from within the loop body. If
you do so, loop behavior is undefined.
counter initialValue to finalValue
by incrValue
for : =
do expression

[p. 3-5]
initialValue This expression must evaluate to an integer. It is
evaluated once before the loop starts and is used as the
initial value of the counter.
finalValue This expression must evaluate to an integer. It is
evaluated once before the loop starts and is used as the
final value of the counter.
incrValue This expression follows the keyword by. It is evaluated
once before the loop starts and used throughout the
loop execution to increment (or decrement) the counter
variable.
The incremental value expression must evaluate to an
integer (either positive or negative); a value of zero
generates a run-time error. If you do not specify an
incremental expression, after the keyword by, a default
value of 1 is used to increment the counter.
expression Consists of any valid NewtonScript expression. A
compound expression may be substituted. (For more
information see the section “Compound Expressions.”)
Here is an example of a for loop.
for x:=1 to 10 by 2 do print(x);
1
3
5
7
9

[p. 3-6]
Foreach 3
foreach [slot,] value [deeply] in {frame | array}
{collect | do} expression
Using the foreach iterator is one way you can access data stored in frames
or arrays. This iterator executes once for each element in an array or frame
allowing you to either iterate an expression over each value stored in an
array or frame, or to collect data during each iteration.
In an array, iteration begins with the first element of the array, element 0. In a
frame the starting point and subsequent order of iteration is unpredictable
since frame slots are not stored in any particular order.
This iterator also has a special option, deeply, for frame iteration over
values in the target frame and in its proto chain of frames as well. For information on prototype inheritance see Chapter 5, “Inheritance and Lookup.”
A foreach expression returns nil (or the argument of a break expression,
if one is used to terminate the loop.)
slot This symbol is set to the name or index of the next slot
on each loop iteration over the elements of an array or
frame. The value of this variable is undefined on loop
exit. Using the slot variable is optional. If you specify
just one variable of the slot, value pair, it’s assumed to
be as the value.
The slot symbol is automatically declared as a local by
the NewtonScript compiler.
, value deeply in
frame
array
expression
foreach
do
collect
slot

[p. 3-7]
value Set to the value of the next array element or frame slot
on each loop iteration over the elements of an array or
frame. The value of this variable is undefined on loop
exit. Using the value variable is mandatory. If you
specify just one variable, of the slot, value pair, it’s value
is assigned as the element value.
The value symbol is automatically declared as a local by
the NewtonScript compiler.
array An expression that evaluates to an array.
frame An expression that evaluates to a frame.
expression Consists of any valid NewtonScript expression. A
compound expression may be substituted. (For more
information see the section “Compound Expressions”
beginning on page 3-1)
deeply Optional. If this keyword is included, iteration occurs
over values in the immediate frame first and then in the
_proto frame(s) as well. (For information on prototype
inheritance see Chapter 5, “Inheritance and Lookup.”) If
you specify the deeply option and the frame you are
concerned with does not have a _proto frame, no error
is produced. Instead, the slot values evaluate to those of
the current frame.
You use foreach to access data stored in a frame that functions like a Pascal
record or a C struct. The data used in the following example is the
nameFrame frame, defined as:
nameFrame := { name:"Carol",
office:"San Diego",
phone:"123-4567"};

[p. 3-8]
You can use the foreach do loop to access and print the slot names and
values stored in a nameFrame by writing a method like reportIt:
report:= { reportIt: func(frameName)
foreach slot, value in frameName do
print(slot && “:” && value);
}
When you send the message reportIt with the argument nameFrame to
the report object, as shown here:
report:reportIt(nameFrame);
this is the output produced:
"name : Carol"
"office : San Diego"
"phone : 123-4567"
Using collect with the foreach iterator makes it easy to collect the data
and manipulate it. Consider a dataFrame which is defined as:
dataFrame := {1,3,5,7,9}
You can collect the squares of each value in dataFrame and print the results,
with the code shown here:
result := foreach value in dataFrame collect value*value;
print(result);
The values are collected in an array, as shown in the output:
[1,9,25,49,81]
Note
The behavior of foreach is undefined when the array or
frame is modified inside the loop body, except for the specific
case of deleting the current element. In this specific case, the
loop will continue on to the next element as expected. ◆

[p. 3-9]
If you want the foreach iterator to look up slot values in the prototype
frame in addition to the current frame, use the deeply option. To make use
of the deeply option with this iterator, your data set must include a frame
that references a prototype frame. For purposes of example we can use the
data defined here as:
x := {one:1, two:2, three:3};
y := {four:4, five:5, combo:x};
z := {six:6, _proto:y};
You can consult the picture of this data, shown in Figure 3-1, while looking at
the accompanying table, Table 3-1, which shows the different results
produced by using foreach both alone and with the deeply option.
Figure 3-1 Data objects and their relationships
Table 3-1 allows you to compare the results produced by two functions,
normalList and deeplyList, as applied to the data in Figure 3-1.
Test Data
 x

one
two

three

1

2

3

x:={one:1,two:2,three:3};

#440F2D9 {One:1,

 two:2,

 three:3}

y:={four:4,five:5,combo:x};

#440F891 {four:4,

 five:5,

 combo:{One:1,

 two:2,

 three:3}

z:={six:6,_proto:y};

#440FE61 {six:6,

 _proto:{four:4,

 five:5,

 combo:{#440F2D9}}}

z

four
five

combo

4

5

x

y

six
_proto

6

y

[p. 3-10]
Table 3-1 Result comparison for the iterators foreach and foreach deeply
Loop 3
loop expression
This mechanism simply repeats any expressions that occur within the loop
expression until a break expression is encountered; if no break expression
is reached the loop never ends.
foreach foreach deeply
normallist := func (param) begin
 foreach tempItem in param
 collect tempItem;
 end;
deeplylist := func (param) begin
 foreach tempItem deeply in param
 collect tempItem;
 end;
:normallist(x)
#4413441 [1, 2, 3]
:deeplylist(x)
#44137D9 [1, 2, 3]
:normallist(y) // same
#4413A11 [4,
 5,
 {One: 1,
 two: 2,
 three: 3}]
:deeplylist(y)
#4413C49 [4,
 5,
 {One: 1,
 two: 2,
 three: 3}]
:normallist(z)
#4416E29 [6,
 {four: 4,
 five: 5,
 combo: {#4415D79}}]
:deeplylist(z)
 #4416FE1 [6,
 4,
 5,
 {One: 1,
 two: 2,
 three: 3}]
loop expression

[p. 3-11]
The loop expression returns the argument of the break expression that is
used to terminate the loop.
expression Consists of any valid NewtonScript expression. A
compound expression may be substituted. (For more
information see the section “Compound Expressions”
beginning on page 3-1) This expression is evaluated
during each loop iteration.
This example prints the value of the variable x until it reaches the value of 0
and the break expression is executed.
local x:=4;
loop
if x = 0 then
break
else
begin
print(x);
x:=x-1
end
4
3
2
1
While 3
while condition do expression
The while loop evaluates the conditional expression first. If it evaluates to a
non-nil value (true or any other value that is not nil) the expression after
the keyword do executes. This sequence repeats until the conditional
expression evaluates to nil and ends loop execution.
while condition expression do

[p. 3-12]
A while expression returns nil (or the argument of a break expression, if
one is used to terminate the loop.)
condition Consists of an expression that tests for the truth of a
condition. If the test expression evaluates to nil, loop
execution ends.
expression Consists of any valid NewtonScript expression. A
compound expression may be substituted. (For more
information see the section “Compound Expressions”
beginning on page 3-1) This expression is evaluated
during each loop iteration.
Repeat 3
repeat
expression1;
expression2;
…
expressionN[;]
until condition
The repeat loop executes the expression(s) inside the loop first and then
evaluates the test expression. If the expression at the end of the loop
evaluates to nil, the expressions repeat and the test expression is evaluated
again. This continues until the expression evaluates to non-nil, at which
point the loop ends.
repeat expression expression ; ; until condition

[p. 3-13]
A repeat expression returns nil (or the argument of a break expression, if
one is used to terminate the loop.)
condition Consists of an expression that tests for the truth of a
condition. If the conditional expression evaluates to
anything other than nil, loop execution ends.
expression Consists of any valid NewtonScript expression.
Break 3
break [expression ];
While not an iterator itself, the Break expression interrupts the execution of
any of the iterative structures. You must use the Break expression to stop the
simple Loop structure, which has no built-in constructs to stop it.
If a expression follows Break, it is evaluated and returned as the value of the
loop. If you use the Break with no expression following it, the loop returns
the value nil.
expression Consists of any valid NewtonScript expression. A
compound expression may be substituted. (For more
information see the section “Compound Expressions”
beginning on page 3-1) The value of this expression is
returned as the value of the Break expression.
Exception Handling 3
This section describes exception handling in NewtonScript. Exception
handling is a non-standard flow-of-control mechanism that NewtonScript
inherits from Newton system software.
NewtonScript exception handling allows you to respond to exceptional
conditions that arise during the execution of your program. An exceptional
condition, or exception, is a condition that either the Newton system
break expression

[p. 3-14]
software or your own code raises when something unexpected or erroneous
happens at run time.
When an exception is raised at run time, the system can transfer control to an
exception handler, which is a block of code that attempts to handle the
condition gracefully, rather than allowing the application to crash. An
exception handler can respond by displaying an error message, reverting the
state of a computation, or taking some other action or actions.
The act of raising an exception is known as throwing an exception. An
exception handler catches the exception and responds in some manner. Each
exception has a unique name and each exception handler responds to a
specific exception or class of exceptions.
Newton system software throws and catches a number of built-in exceptions.
You can define, throw, and catch your own exceptions, and you can also
catch and handle the built-in exceptions.
Working with Exceptions 3
Working with exceptions in NewtonScript involves a number of entities. You
can perform the following actions to work with exceptions:
■ define an exception symbol for a specific exception or class of exceptions
■ enclose a list of statements within a try statement to catch any exceptions
that occur during execution of those statements
■ catch a specific exception or class of exceptions with an onexception
statement
■ use the CurrentException function to examine the frame associated
with the exception that you are handling
■ throw an exception when you detect a condition that request handling
■ rethrow an exception from within your exception-handling code to allow
the next handler for the exception to respond to it
You can provide exception handling for any list of statements in your
NewtonScript programs. You can also nest an exception-handling block

[p. 3-15]
of code inside of another exception-handling block of code to provide a
hierarchical chain of exception handlers.
Each exception handler can specify which exception or class of exceptions
it processes by naming the symbol or symbol prefix that it handles. An
exception handler can also reraise (rethrow) the exception that it is handling
to allow other exception handlers in the chain an opportunity to process
the exception.
The basic process for implementing exception handling is as follows:
1. Decide on a name for the exceptions that you are going to define and how
you are going to respond when each exception is raised.
2. Write your code and use the Throw function to raise exceptions where
appropriate.
3. Write an onexception clause for each exception. Each clause names an
exception and provides a statement to handle that exception.
4. Enclose the list of statements in which you are raising and handling
exceptions with a Try statement.
Defining Exceptions 3
Each exception is named with an exception symbol. You must adhere to the
following format rules when defining an exception symbol. Each symbol
■ must be enclosed in vertical bars (|)
■ must contain at least one part that begins with the prefix evt.ex
■ can contain up to 127 characters
■ can contain multiple parts that are separated by semicolons (;)
A few example of exception symbols are shown in Listing 3-1.

[p. 3-16]
Listing 3-1 Exception symbols
|evt.ex|
|evt.ex.fr.intrp|
|evt.ex.div0|
|evt.ex.msg;type.ref.frame|
IMPORTANT
Do not leave a space between the parts of exception
symbols, since the vertical bars make the space part of the
exception symbol. ◆
The prefixes contained in the exception symbols are used to define the
hierarchy of exception handlers, as described in the section “Catching
Exceptions” beginning on page 3-21. These prefixes are also important
for defining exception types, as described in the section “Exception Frames”
on page 3-16.
Exception Symbol Parts 3
Each exception symbol can contain multiple parts, enclosed in vertical bars
and named as described earlier in this section. For example, the symbol
|evt.ex;type.ref.something|
contains two parts. The parts of an exception symbol must be separated by
a semicolon.
When an exception symbol contains multiple parts, the exception is still
processed as a single exception. This means that the first exception handler
to catch any part of the exception symbol handles the exception. That
handler can rethrow the exception to allow other handlers to catch it.
Exception Frames 3
A frame is associated with each exception. This exception frame contains
two slots: a name slot and a data slot. The name slot is always named name
and always contains the exception symbol. The name and contents of the

[p. 3-17]
other slot, which contains the data, depend on the composition of the
exception symbol, as shown in Table 3-2.
Table 3-3 shows several examples of exceptions and the frames associated
with them.
You can access the frame that is associated with an exception from within
your exception handler by calling the built-in function CurrentException,
described in Chapter 6, “Built-In Functions.”
Table 3-2 Exception frame data slot name and contents
Exception
symbol
Slot
name Slot contents
contains part
with prefix
type.ref
data a data object, which can be any
NewtonScript object
contains part
with prefix
evt.ex.msg
message a message string
any other error an integer error code
Table 3-3 Exception frame examples
Exception symbol Exception frame
|evt.ex;type.ref| {name: '|evt.ex;type.ref|, data:
{type: 'inka, size: 42, weight:
177}}
|evt.ex.msg| {name: '|evt.ex.msg|, message:
"there seems to be a problem"}
|evt.ex| {name: '|evt.ex|, error: -48666}

[p. 3-18]
The CurrentException function returns the frame that is associated with
the current exception. You can examine the frame returned by
CurrentException to determine what kind of exception you are handling.
For example, you can call the HasSlot function to determine if the frame
contains a slot named error and you can then take appropriate action.
The Try Statement 3
You use the try statement to enclose a list of statements in which you want
to handle exceptions. The syntax of a try statement is
try
expression1;
expression2;
…
expressionN
onexception exceptionSymbol do
statement
onexception exceptionSymbol do
statement...
The try statement encloses statement1 through statementN and transfers
control to one of the onexception clauses when an exception is raised. If
no exceptions are raised, the value of the try statement is the value of its
final statement. If an exception is raised and an onexception clause
handles that exception, the value of the try statement is the value of the
executed onexception clause’s statement.
exeptionSymbol do statement
try
onexception
expression expression ; ;

[p. 3-19]
expression Any valid NewtonScript expression.
exceptionSymbol An exception symbol that can contain multiple parts
separated by semicolons. The symbol is enclosed in
vertical bars and can contain up 127 characters.
Exception symbols are described in “Exception Symbol Parts” beginning on
page 3-16. Examples of the try statement and onexception clauses are
found in Listing 3-4 on page 3-22.
Throwing Exceptions 3
To raise an exception in NewtonScript, you need to call the Throw function
and to include the exception name and data as parameters. The form of the
data that you send as a parameter must match the type of exception you
are throwing.
The Throw(name,data) function raises an exception and creates an exception
frame with the specified name and data. The possible values for the data
parameter depend on the composition of name, and are shown in Table 3-2 on
page 3-17. The Throw function is described in Chapter 6, “Built-In Functions.”
You call the Throw function from within a list of statements that are enclosed
by a Try statement. NewtonScript transfers control to the onexception
clause whose symbol matches name. Listing 3-2 shows several examples of
calls to the Throw function.
Listing 3-2 The Throw function
Throw('|evt.ex.foo|, -12345);
Throw('|evt.ex.msg|, "This is my message");
Throw('|evt.ex;type.ref.something|, ["a", "b", "c"]);

[p. 3-20]
Note that the composition of the exception symbol that you pass as the first
parameter to the Throw function defines the kind of data that you pass as the
second parameter:
■ The first statement in Listing 3-2 requires an error number as its second
parameter.
■ The second statement in Listing 3-2 contains the prefix evt.ex.msg and
thus requires a message string as its second parameter.
■ The third statement in Listing 3-2 contains the prefix type.ref and thus
requires a data object (in this case, an array) as its second parameter.
Throwing an Exception to Another Handler 3
You can pass control from within an exception handler to the next enclosing
Try statement by reraising the exception. To do this, you call the Rethrow
function. This function is described in Chapter 6, “Built-In Functions.”
The Rethrow function reraises the current exception to allow the next
enclosing Try statement an opportunity to handle it. The Rethrow function
also passes along the same parameters as were passed with the original call
to the Throw function. The following example illustrates the use of Rethrow:
onexception |evt.ex.msg| do
if StrEqual (CurrentException().message, someString)
then self:doSomething();
else Rethrow()
IMPORTANT
You can call the Rethrow function only from within an
onexception clause. ▲

[p. 3-21]
Catching Exceptions 3
When an exception is thrown during the execution of a list of statements,
execution of that list of statements is terminated and control is transferred
to the first exception handler that matches the exception. Each exception
handler is an onexception clause enclosed within a try statement, as
shown in Listing 3-3 and Listing 3-4.
Each onexception clause specifies the symbol of the exception or the class
of exceptions that it handles. The first exception handler that matches the
symbol of the exception that has been raised is the handler that is invoked.
This happens as follows:
1. When an exception is raised, Newton system software examines the
onexception clauses of the try statement that is currently active.
The onexception clauses are examined in order, from first defined to
last defined.
2. The first matching onexception clause is executed and the value of the
clause becomes the value of the try statement. A matching onexception
clause is one whose exception symbol is a prefix of any of the parts of the
exception that was raised.
3. If the active try statement does not contain a matching onexception
clause, the exception is passed onto the next enclosing try statement.
4. The exception is passed along to enclosing try statements until it is
handled. If no onexception clause in your application handles it, the
exception will be handled by the system, which responds by displaying an
error alert.
There are two logical points that should be considered in structuring code
with exception handlers.
First, since exceptions are handled by the first onexception clause that
contains a prefix of a part of the exception symbol, you need to order your
onexception clauses from most specific to least specific. For example, the
code in Listing 3-3 contains three onexception clauses ordered improperly.

[p. 3-22]
Listing 3-3 Several onexception clauses ordered improperly
try
c := x:myFunc(p, q);
:anotherFunc(c)
onexception |evt.ex.pgm.fnerr| do
begin
print(“function error”);
c := nil;
end
onexception |evt.ex.pgm| do
print(“program error”)
onexception |evt.ex.pgm.dataerr| do
print(“data error”);
The final onexception clause in Listing 3-3 will never be executed because
the second onexception clause catches any exceptions that contain the
evt.ex.pgm prefix. Changing the order of the clauses to make the least
specific (the |evt.ex.pgm| symbol) clause last fixes the problem. This
improved version of the code is shown in Listing 3-4.
Listing 3-4 The onexception clauses properly ordered
try
c := x:myFunc(p, q);
:anotherFunc(c)
onexception |evt.ex.pgm.fnerr| do
begin
print(“function error”); do
c := nil;
end
onexception |evt.ex.pgm.dataerr| do
print(“data error”)
onexception |evt.ex.pgm| do
print(“program error”);

[p. 3-23]
Second, an onexception clause is matched with the nearest try statement,
just as an else clause is matched to the nearest if-then clause. However,
unlike the if-then case, a single try statement can bind to multiple
onexception clauses. Listing 3-5 illustrates how this can cause problems
when nesting try blocks. Listing 3-6 then shows how this problem can be
avoided by explicitly declaring try blocks with the keywords begin and end.
Listing 3-5 Improperly nested try blocks
func f()
begin
try
try
self:doSomething()
onexception |evt.ex| do
print( CurrentException() );
self:doSomethingElse()
onexception |evt.ex| do
print( “There was a problem.” );
end
Listing 3-6 Nested try block problem fixed using begin and end (shown
in bold)
func f()
begin
try
try
begin
self:doSomething()
onexception |evt.ex| do
print( CurrentException() );
end

[p. 3-24]
self:doSomethingElse()
onexception |evt.ex| do
print( “There was a problem.” );
end
IMPORTANT
The onexception syntax is not forgiving about extra
semicolons. Never include a semicolon (;) before an
onexception clause. ▲
Responding to Exceptions 3
This section shows and describes several examples of using exception
handling in a NewtonScript application program.
Listing 3-7 shows an exception handler that catches the exception raised by
the Newton system software when there is not enough memory to store a
new date in the Datebook soup.
Listing 3-7 Handling a soup store exception
onException |evt.ex.fr.store| do
:Notify(kNotifyAlert, "Dates",
 "Not enough memory to save changes.");
Listing 3-8 shows an exception handler that examines the exception frame to
determine if the exception represents a certain error. If so, the handler takes
an action; otherwise, the handler rethrows the exception so that it can be
caught by another handler.

[p. 3-25]
Listing 3-8 An exception handler checking the exception frame
onException |evt.ex| do
if HasSlot(CurrentException(), 'error) then
begin
if CurrentException().error = -48211 then
Print(“The string you entered is too large”)
else Rethrow();
end
else Rethrow();

About Functions and Methods 4-1
