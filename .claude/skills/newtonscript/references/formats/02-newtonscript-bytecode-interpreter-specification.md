# Newton Formats 1.1, Chapter 2: NewtonScript Bytecode Interpreter Specification

> Source: Newton Formats, version 1.1 (Apple, 1995/1997). Converted from PDF with layout kept;
> figures (Ref tag bits, object headers) are missing. `[p. N-M]` lines mark page starts.

[p. 2-1]
This chapter specifies the format of NewtonScript bytecode function objects, and the
        virtual machine that interprets them. Only those parts of the format that are necessary to
        generate Newton applications are described. Other kinds of function objects that may be
        interpretable by a Newton device are not documented here.
        Some of the information in this document actually belongs in the NewtonScript Language
        Specification, which does not yet exist. It will move there in the future.
        This specification assumes familiarity with NewtonScript and the Newton object system.
        Some knowledge of language interpreter implementation is also useful.

        ▲ WA R N I N G
        The format described here is compatible with all existing Newton
        ROMs. However, this specification may change without notice, and
        Apple may render it incompatible in future Newton systems.

Introduction
        Functions are the executable objects in NewtonScript: the targets of function calls and
        message sends. The purpose of a function is to calculate a single value, given zero or
        more arguments and a runtime environment. In the process, it may cause side-effects to
        the system state (often this is more useful than the value returned).
        There are several kinds of function objects. This document specifies the format of only
        one of them, the CodeBlock, which contains a bytecode representation of a function. This
        is by far the most common kind of NewtonScript function; until NTK 1.5, it was the only
        kind NTK could generate.

[p. 2-2]
This document is descriptive, not prescriptive. It describes what the instructions do, not
        when they should be generated. It does give the conditions under which the behavior of
        an instruction is defined, and which values in a data structure have defined meanings.

        ▲ WA R N I N G
        When the effect of an operation under certain circumstances is described
        as “undefined”, it is allowed to have any effect at all, including crashing
        the interpreter. All other circumstances should produce a legal result or
        throw an exception.

        Virtual machine
        In the same way that native code consists of instructions for a hardware machine,
        bytecodes are instructions for a virtual machine. Rather than being executed directly by the
        processor, bytecodes are executed by a software implementation of the virtual machine,
        called the interpreter. Thus, a function implemented as bytecodes is independent of the
        specific hardware or operating system it is executing on.
        The operations represented by NewtonScript bytecodes are at a much higher level than
        processor instructions; they are defined in terms of NewtonScript semantics. This makes
        them much denser than the equivalent native code, which serves a more general purpose.
        This document defines the virtual machine’s characteristics, and the virtual machine
        operations that are represented by the bytecodes. It also defines the format of the
        function objects themselves.

Function objects
        Each function object has three objects associated with it that are referred to implicitly by
        the bytecodes:
        ■   The instructions object is a binary object of class instructions that contains the
            bytecode instructions for the function.
        ■   The locals frame is a frame containing the arguments and locals of the function, plus
            some extra slots. It is explained in more detail below.
        ■   The literals array contains objects that are referred to in the function. For example, the
            literals array of the function func() "hello" would contain the "hello" string.
            The literals array is optional, since not all functions require it.

        Locals frame
        Each function has a lexical environment that defines a set of named variables. The function
        itself defines a “local” environment containing names for zero or more arguments and
        zero or more local variables. If the function is nested within another function, its lexical
        environment includes the lexical environments of the outer functions. The combination
        of these environments is called the “outer” lexical environment of the function.

[p. 2-3]
Consider the following two functions:

f := func (a, b) begin
       local p;
       local g := func (d) begin
                    local r, s;
                    ...
                  end;
       ...
     end;

The lexical environment of function f consists only of its local environment: the
arguments a and b, and the local variables p and g. The lexical environment of function
g consists of a local environment (d, r, and s) plus an outer environment (the local
environment of f).
The lexical environment of a function is represented as a frame called the locals frame.
The locals frame contains one slot for each variable in the local environment of the
function, tagged with the name of the variable. It also contains a _nextArgFrame slot
that refers to the locals frame of the enclosing function, if any, and two slots (_parent
and _implementor) that are placeholders for the interpreter’s use.
The locals frame is unusual in that the order of slots is important (normally, it is incorrect
to rely on the order of the slots in a frame). The slot order has to be as follows:
■   _nextArgFrame
■   _parent
■   _implementor
■   arguments, from left to right
■   local variables
The order of the local variables is not defined, but it determines the variable indices used
by certain bytecodes.
All slots of the locals frame must contain nil, except for the _nextArgFrame slot,
which must be a reference to the locals frame of the enclosing function, or nil if the
function is at the top level.
The locals frames for the two example functions would look like this:

function g                                        function f
{_nextArgFrame:                                   {_nextArgFrame: nil,
 _parent: nil,                                     _parent: nil,
 _implementor: nil,                                _implementor: nil,
 d: nil,                                           a: nil,
 r: nil,                                           b: nil,
 s: nil}                                           p: nil,
                                                   g: nil}

[p. 2-4]
Note that g’s locals frame’s _nextArgFrame slot points to f’s locals frame.

Function frame
The function object itself is a frame. Again, the ordering of the slots is critical and must
be as follows:
class                  Must be the symbol CodeBlock.
instructions           A binary object of class instructions containing the bytecodes.
literals               An array of class literals containing the literals, or nil if no
                       literals are used.
argFrame               The locals frame for the function.
numArgs                The number of arguments the function takes.
The complete function frames for the example functions would be as follows:

function f
{class: 'CodeBlock,
 instructions: <instructions, length ?>,
 literals: [literals: ...],
 argFrame: {_nextArgFrame: nil,
             _parent: nil,
             _implementor: nil,
             a: nil,
             b: nil,
             p: nil,
             g: nil},
 numArgs: 2}

function g
{class: 'CodeBlock,
 instructions: <instructions, length ?>,
 literals: [literals: ...],
 argFrame: {_nextArgFrame: f.argFrame,
             _parent: nil,
             _implementor: nil,
             d: nil,
             r: nil,
             s: nil},
 numArgs: 1}

[p. 2-5]
Virtual machine specification
         The virtual machine (VM) consists of six registers and a stack of values. The virtual
         machine registers are:

         Name                   Contents
         FUNC                   Current function object
         PC                     Zero-based byte index in the instructions object of the
                                current instruction
         SP                     Index of the most-recently-pushed value on the stack
         LOCALS                 Current locals frame
         RCVR                   Current receiver (for message sends)
         IMPL                   Current implementor (for message sends)

         The values on the stack are referred to as STACK[N] where N is an integer index. Values
         pushed more recently have larger indexes, and indexes are assigned consecutively. The
         “top” of the stack is the most-recently-pushed value; that is, STACK[SP].
         The VM has two other stacks that are not explicitly represented in this specification. One
         is used implicitly by various instructions to save and restore the FUNC, PC, LOCALS,
         RCVR, and IMPL registers on function call and return. The other is used for exception
         handling (see “Exception handling” on page 2-10).
         RCVR, the current receiver, is the value of the pseudo-variable self. IMPL, the current
         implementor, is a reference to the frame in which the current method was fond (used by
         the lookup for inherited message send.) When a function is executed via a message send,
         these registers are set by the message send operation; when executed via a function call,
         these registers are set from the function being called.
         Execution proceeds by repeatedly performing the operation at offset PC of the
         instructions object of FUNC. All instructions alter PC, explicitly or implicitly. The effect of
         a PC value outside the bounds of the instructions object (that is, less than zero or greater
         than the length of the instructions object minus one) is undefined.

         Exceptions thrown by the interpreter
         When the specification requires the interpreter to throw a particular exception, it is
         described as follows:
         “Error is thrown” means an exception with name |evt.ex.fr| is thrown with error
         code kFramesErrerror.
         “Interpreter error error is thrown” means an exception with name |evt.ex.fr.intrp|
         is thrown with error code kFramesErrerror.

[p. 2-6]
Any of the above “with data” means “;type.ref.frame” is appended to the exception
name, and the exception data is a frame with slots errorcode, containing error, and
data, containing the value data.
“Bad type exception error is thrown” means an exception with name
|evt.ex.fr.type;type.ref.frame| is thrown with error code kFramesErrerror,
and the exception data is a frame with slots errorcode, containing error, and data,
containing the offending value.

Global variables and functions
The interpreter looks up global variables and global functions by name. The mechanism
by which this lookup occurs is not defined. However, there are two global variables that
affect it.
The global variable vars is required to contain a frame, each of whose slots contains the
value of a global variable whose name is the slot tag. Changing one of these slots is
required to change the value of the corresponding global variable. Creating a new slot is
required to create a corresponding global variable. However, there may be valid global
variables that do not correspond to slots in this frame; that is, the frame may contain
only a subset of the global variables. The result of an assignment to the variable vars
itself is undefined.
The global variable functions is required to contain a frame, each of whose slots
contains the value of a global function whose name is the slot tag. Creating a new slot is
required to create a corresponding global function. There may be valid global functions
that do not correspond to slots in this frame. The result of an assignment to a slot of
functions, or an assignment to the variable functions itself, is undefined.

Function call and message send
Because several bytecodes share the same call and send operations with only minor
differences, the common features are documented here.
When a function call or message send occurs, there are arguments and other values
parameterizing the operation (receiver, function name, etc.) on the stack. The function
itself should leave a result on the stack; that is, the net result of the function should be a
“push”. However, the stack contents when the function is entered are not defined. The
values used by the call or send operation itself may be removed from the stack before or
after the function executes. Thus, a function cannot rely on the stack contents when it is
entered.

Function call
Calling a function works as follows:
1. If the target is not a function object, an exception is thrown. (The exception may vary
   and is undefined.)

[p. 2-7]
2. If the number of arguments required by the function is not equal to the number of
    arguments on the stack, interpreter error WrongNumberOfArgs is thrown.
 3. The VM registers are saved (including the updated PC).
 4. FUNC is set to the new function object.
 5. PC is set to zero.
 6. The function’s locals frame (FUNC.argFrame) is cloned, and LOCALS is set to the
    cloned frame.
 7. The argument slots of LOCALS are filled with the arguments from the stack. That is, the
    arguments are put into the slots of LOCALS in left to right order, beginning with the
    fourth slot of LOCALS.
 8. RCVR is set to the value of the _parent slot of LOCALS.
 9. IMPL is set to the value of the _implementor slot of LOCALS.
10. Execution resumes.

Message send
A message is sent to a frame (the receiver). The receiver and its inheritance paths are
searched for a slot matching the message name, and a slot is found in some frame (the
implementor, which is not necessarily the same object as the receiver). The object in that
slot is the method. The message send itself proceeds as follows:
 1. If the method is not a function object, an exception is thrown. (The exception may
    vary and is undefined.)
 2. If the number of arguments required by the method is not equal to the number of
    arguments on the stack, interpreter error WrongNumberOfArgs is thrown.
 3. The VM registers are saved (including the updated PC).
 4. FUNC is set to the method.
 5. PC is set to zero.
 6. RCVR is set to the receiver.
 7. IMPL is set to the implementor.
 8. The method’s locals frame (FUNC.argFrame) is cloned, and LOCALS is set to the
    cloned frame.
 9. LOCALS._parent is set to RCVR.
10. LOCALS._implementor is set to IMPL.
11. The argument slots of LOCALS are filled with the arguments from the stack. That is, the
    arguments are put into the slots of LOCALS in left to right order, beginning with the
    fourth slot of LOCALS.
12. Execution resumes.

[p. 2-8]
Inheritance
The interpreter implements inheritance by looking up variables, slots, and messages
along the NewtonScript inheritance paths. There are three lookup algorithms and two
assignment algorithms, which are presented here in NewtonScript form. Three frame
access functions are used:
■   HasSlot(frame, name) returns true if frame contains a slot with the tag name,
    or nil if it does not.
■   GetSlot(frame, name) returns the value of the slot with tag name in frame. If
    there is no such slot, it returns nil.
■   SetSlot(frame, name, value) sets the value of the slot with tag name in frame
    to value. If there is no such slot, it creates one with that value.
The use of these functions is for pedagogical purposes only. There is no requirement that
these algorithms actually be implemented by calls to such functions.
Each of these algorithms may succeed (by reaching the point marked “success”) or fail
(by reaching the point marked “failure”). Operations that use the algorithms will refer to
their “success” or “failure”. If the algorithm fails, its return value is not important.

Proto Lookup
A “proto lookup” follows only the _proto inheritance path to find a value.

func ProtoLookup(start, name) begin
     local current := start;
     while current <> nil do begin
             if HasSlot(current, name) then
                 return GetSlot(current, name); // success
             current := GetSlot(current, '_proto);
     end;
     // failure
end;

Lexical lookup
A “lexical lookup” is exactly the same as a “proto lookup”, except substituting the
symbol _nextArgFrame for the symbol _proto. It is referred to as the pseudo-function
LexicalLookup(start, name).

Full lookup
A “full lookup” follows both the _proto and _parent inheritance paths to find a value.

func FullLookup(start, name) begin
    local left := start;
    while left <> nil do begin
        local current := left;

[p. 2-9]
while current <> nil do begin
                 if HasSlot(current, name) then
                     return GetSlot(current, name); // success
                 current := GetSlot(current, '_proto);
            end;
            left := GetSlot(left, '_parent);
      end;
      // failure
end;

Assignment
An “assignment” finds the location of a variable by searching the _proto and _parent
inheritance paths. If a slot with the given name is found in a frame in the _parent
chain, the value of that slot is changed. If the slot is found in the _proto chain of a
frame in the _parent chain, a slot with the given name and value is created in the
_parent frame.

func Assignment(start, name, value) begin
     local left := start;
     while left <> nil do begin
             local current := left;
             while current <> nil do begin
                  if HasSlot(current, name) then begin
                       SetSlot(left, name, value); // success
                       return;
                  end;
                  current := GetSlot(current, '_proto);
             end;
             left := GetSlot(left, '_parent);
     end;
     // failure
end;

Lexical assignment
A “lexical assignment” find the location of a lexical variable by searching the
_nextArgFrame chain and setting the value of the slot found.

func LexicalAssignment(start, name, value) begin
    local current := start;
    while current <> nil do begin
        if HasSlot(current, name) then begin
            SetSlot(current, name, value); // success
            return;

[p. 2-10]
end;
            current := GetSlot(current, '_nextArgFrame);
      end;
      // failure
end;

Exception handling
The interpreter maintains a stack of exception handler contexts, each of which represents
the dynamic scope of a try/onexception statement. A context contains the saved
state of the virtual machine registers (except for PC) and the function call stack. It also
contains a mapping from exception names to PC values.
A context may be “used” or “unused”. Contexts are created in the “unused” state. When
a context is selected to catch an exception, it is set to the “used” state, and the exception
name and data are stored in the context.
The new-handlers instruction (see page 2-20) creates an exception handler context
containing the current VM state and pushes it on the handler stack. It takes exception
names and PC values from the value stack to produce the mapping saved in the
exception handler context.
The pop-handlers instruction (see page 2-13) removes the most recent context from
the handler stack.
When an exception is thrown, the handler stack is searched for unused contexts with
matching exception names.
If such a context is found, the following actions occur:
■   All more recent contexts are popped from the handler stack (that is, the matching
    context becomes the top of the stack).
■   The context is marked “used”, and the exception name and data are stored in it.
■   The VM state is restored from the context
■   PC is set to the PC value in the context corresponding to the exception name.
■   Execution continues.
If no matching context is found, the effect is undefined.
The name and data of the “current” exception may be obtained by calling the global
function CurrentException. If there are no used contexts on the handler stack, its
result is nil. Otherwise, it returns the name and data of the most recent used context on
the stack.

[p. 2-11]
Structure of instructions
Each instruction in the bytecode stream is either one or three bytes long. An instruction
contains two fields, A and B.

                    A      B

one-byte
                    A                        B

three-byte               111

■   The A field is the most significant five bits of the first byte of the instruction.
■   The B field has two formats, depending on the size of the value:
    n If the value can be represented in three bits, it is stored in the least significant three
      bits of the first byte. The instruction is one byte long.
    n Otherwise, the least significant three bits of the first byte are set to all ones, and the
      value is stored in the following two bytes, with the most-significant byte of the
      value first. The instruction is three bytes long.
Depending on the instruction, the B field may be signed or unsigned. That is, a B field of
0xFFFF may be interpreted as -1 or as 65535.

▲ WA R N I N G
The interpreter in Newton in ROM versions prior to 2.0 incorrectly
interprets the B field values of all three-byte instructions as signed.
There are two kinds of instructions:
■   In simple instructions, the A field is fixed, and the B field gives the operation to be
    performed.
■   In parameterized instructions the A-field gives the operation to be performed, and the
    B-field is a parameter to the operation.

NOTE
A parameterized instruction may use the three-byte format even with
B-field values that would fit into three bits. This makes generating
backpatched branch instructions easier. Simple instructions must use the
one-byte format when possible.
Each instruction has a mnemonic name. The name is used only for documentation
purposes; it has no significance to the format.

Instruction definitions
Each instruction definition includes a line describing the values expected on the stack
when it is encountered and the values it leaves on the stack after it executes. For example:
arg1 arg2 -- arg1 ret1

[p. 2-12]
This indicates that the instruction expects arg1 as STACK[SP-1] and arg2 as STACK[SP].
It will leave arg1 on the stack and push ret1. That is, on exit, STACK[SP-1] will be arg1
and STACK[SP] will be ret1. If the stack contents on entry are not relevant, the left side
will be empty. If all the items on the left side are popped from the stack, the right side
will be empty.
In an instruction description, “pushing X onto the stack” means, in pseudocode:

SP := SP + 1; STACK[SP] := X
“Popping X from the stack” means, in pseudocode:

X := STACK[SP]; SP := SP - 1
All instructions except branch, branch-if-true, and branch-if-false implicitly
increment PC by the size of the instruction.

▲ WA R N I N G
Any instruction not defined here is reserved for use by Apple and must
not occur. The behavior of all such instructions is undefined.

Simple instructions
All of the simple instructions have an A-field of zero. They are distinguished by the
B-field. All but one (pop-handlers) is a one-byte instruction.

pop (B = 0)
x --
Removes the top element from the stack.
The effect when the stack is empty is undefined.

dup (B = 1)
x -- x x
Duplicates the top element of the stack.
The effect when the stack is empty is undefined.

return (B = 2)
--
Returns from the current function. The VM registers are restored from the most recently
saved state, and execution continues. By convention, the value left in STACK[SP] is the
return value of the function.
The effect when no state has been saved is undefined.

[p. 2-13]
push-self (B = 3)
-- RCVR
Pushes RCVR onto the stack.

set-lex-scope (B = 4)
func -- closure
Pops a function object from the stack, constructs a closure from the function object, and
pushes the closure onto the stack.
A closure is a function object with saved values for the outer lexical environment, the
current receiver, and the current implementor. These values are saved in the locals frame
of the function object in the _nextArgFrame, _parent, and _implementor slots. The
original function object and its locals frame are cloned, and the values are filled in. In
pseudocode, the operation looks like:

fn := Clone(Pop());
af := Clone(fn.argFrame);
af._nextArgFrame := LOCALS;
af._parent := RCVR;
af._implementor := IMPL;
fn.argFrame := af;
Push(fn);

If func is not a CodeBlock, the behavior is undefined.

iter-next (B = 5)
iterator --
Pops a reference to an iterator from the stack and advances it to the next slot. See
“Iterators” on page 2-25.
If iterator is not an iterator object, the behavior is undefined.

iter-done (B = 6)
iterator -- done?
Pops a reference to an iterator from the stack. If iterator is exhausted, pushes true
onto the stack; otherwise, pushes nil onto the stack.
If iterator is not an iterator object, the behavior is undefined.

pop-handlers (B = 7)
--
Removes the most recent exception handler context.
See “Exception handling” on page 2-10 for more information on exception handlers.
If no exception handler context is in effect, the behavior is undefined.

[p. 2-14]
Parameterized instructions
Unless otherwise specified, the B field is interpreted as an unsigned integer.

push (A = 3)
-- literal
Pushes an element of the literals array (FUNC.literals). The B field is the zero-based
index in the literals array of the element to push.
If FUNC.literals is nil, the behavior is undefined. The effect of a B field value outside
the bounds of the literals array is undefined.

push-constant (A = 4, B is signed)
-- value
Pushes the B field onto the stack as a literal value.
The B field must be an immediate value (that is, the low-order bits must be 00 or 10), or
a magic pointer whose index is between 0 and 4095, inclusive. Otherwise, the effect is
undefined.

NOTE
The B field is interpreted as a signed value in this instruction.

call (A = 5)
arg1 arg2 ... argN name -- result
Calls a global function. The function arguments (if any) are on the stack in left-to-right
order, followed by a symbol giving the name of the function to call. The B field contains
the number of arguments on the stack.
The point at which the arguments and function name are removed from the stack is
undefined, but when control returns to the instruction following the call, they are gone.
1. The global function named by name is looked up. If there is no such function,
   interpreter error UndefinedGlobalFunction is thrown with the unresolved name.
2. Function call proceeds as in “Function call” on page 2-6.

invoke (A = 6)
arg1 arg2 ... argN func -- result
Performs a function call. The function arguments (if any) are on the stack in left-to-right
order, followed by the function object to call. The B field contains the number of
arguments on the stack.
The point at which the arguments and function object are removed from the stack is
undefined, but when control returns to the instruction following the call, they are gone.
The function call itself is described in “Function call” on page 2-6.

[p. 2-15]
send (A = 7)
arg1 arg2 ... argN name receiver -- result
Performs a message send. The function arguments (if any) are on the stack in left-to-right
order, followed by the message name (a symbol), followed by the receiver. The B field
contains the number of arguments on the stack.
The point at which the arguments, message name, and receiver are removed from the
stack is undefined, but when control returns to the instruction following the send, they
are gone.
1. The method is looked up using FullLookup(receiver, name). If the lookup fails,
   interpreter error UndefinedMethod is thrown with the unresolved name.
2. Message send proceeds as in “Message send” on page 2-7.

send-if-defined (A = 8)
arg1 arg2 ... argN name receiver -- result
Performs a conditional message send. The function arguments (if any) are on the stack in
left-to-right order, followed by the message name (a symbol), followed by the receiver.
The B field contains the number of arguments on the stack.
The point at which the arguments, message name, and receiver are removed from the
stack is undefined, but when control returns to the instruction following the send, they
are gone.
1. The method is looked up using FullLookup(receiver, name). If the lookup fails,
   nil is pushed onto the stack (as result), and execution continues with the next
   instruction.
2. If the lookup succeeds, message send proceeds as in “Message send” on page 2-7.

resend (A = 9)
arg1 arg2 ... argN name -- result
Performs an inherited message send. The function arguments (if any) are on the stack in
left-to-right order, followed by the message name (a symbol). The B field contains the
number of arguments on the stack.
The point at which the arguments and receiver are removed from the stack is undefined,
but when control returns to the instruction following the send, they are gone.
1. If IMPL has no _proto slot, interpreter error UndefinedMethod is thrown with the
   unresolved name.
2. The method is looked up using ProtoLookup(IMPL._proto, name). If the lookup
   fails, interpreter error UndefinedMethod is thrown with the unresolved name.
3. Message send proceeds as in “Message send” on page 2-7 using RCVR as the receiver.

[p. 2-16]
resend-if-defined (A = 10)

Performs a conditional inherited message send. The function arguments (if any) are on
the stack in left-to-right order, followed by the message name (a symbol). The B field
contains the number of arguments on the stack.
The point at which the arguments and receiver are removed from the stack is undefined,
but when control returns to the instruction following the send, they are gone.
1. If IMPL has no _proto slot, nil is pushed onto the stack (as result), and execution
   continues with the next instruction.
2. The method is looked up using ProtoLookup(IMPL._proto, name). If the lookup
   fails, nil is pushed onto the stack (as result), and execution continues with the next
   instruction.
3. Message send proceeds as in “Message send” on page 2-7 using RCVR as the receiver.

branch (A = 11)
--
PC is set to the B field value.

branch-if-true (A = 12)
value --
A value is popped from the stack. If it is nil, execution continues with the next
instruction. Otherwise, PC is set to the B field value.
The effect when the stack is empty is undefined.

branch-if-false (A = 13)
value --
A value is popped from the stack. If it is nil, PC is set to the B field value. Otherwise,
execution continues with the next instruction.
The effect when the stack is empty is undefined.

find-var (A = 14)
-- value
Performs a variable lookup. The B field is the zero-based index in the literals array of a
symbol (here called name) naming the variable.
1. The symbol is looked up in the lexical environment using
   LexicalLookup(LOCALS, name). If the lookup succeeds, the result is pushed onto
   the stack and execution continues with the next instruction.
2. Otherwise, the symbol is looked up using FullLookup(RCVR, name). If the lookup
   succeeds, the result is pushed onto the stack and execution continues with the next
   instruction.
3. Otherwise, if there is a global variable called name, its value is returned.

[p. 2-17]
4. Otherwise, interpreter error UndefinedVariable is thrown with the name of the
   unresolved variable.
If LITERALS is nil, or the B field is not a valid index into the literals array, or the element
of the literals array it references is not a symbol, the effect is undefined.

get-var (A = 15)
-- value
Gets a value from LOCALS. The B field is the zero-based index of a slot in LOCALS, whose
value is pushed on the stack.
The effect of a B field value outside the bounds of LOCALS is undefined.

make-frame (A = 16)
val1 val2 ... valN map -- frame
Makes a frame and fills in its slots using values from the stack. The B field contains the
number of slot values on the stack. The slot values are on the stack in index order,
followed by the map to use for the frame. The slot values and map are removed from the
stack, and a reference to the newly-allocated frame is pushed onto the stack.
The B field may contain a number less than the number of slots in the frame, in which
case the remaining slots at the end of the frame are set to nil.
For more information about frame maps, see
.
The effect is undefined if any of the following occur:
■   The B field value is greater than the number of slots in the frame.
■   There are fewer slot values on the stack than the B field specifies.
■   Map is not a valid frame map.

make-array (A = 17)
B = 0xFFFF: size class -- array
B < 0xFFFF: val1 val2 ... valN class -- array
Makes an array, and optionally fills in its slots using values from the stack.
The class for the array is popped from the stack. The rest of the operation depends on the
B field:
■   If the B field contains the value 0xFFFF, an integer size is popped from the stack. An
    array of length size and class class is allocated, all of whose slots are nil, and a
    reference to it is pushed onto the stack.
■   Otherwise, the B field contains the size of the array. An array of that size and class
    class is allocated. The values for the array slots, on the stack in index order, are
    copied into the slots of the array. The values are removed from the stack, and a
    reference to the array is pushed onto the stack.
If there are not enough values on the stack, the effect is undefined.

[p. 2-18]
get-path (A = 18)
object pathExpr -- value
Retrieves the value corresponding to pathExpr in the frame or array object. The B
field may be zero or one.
1. The object and path are popped from the stack.
2. If object is nil, the operation depends on the B field.
   n  If the B field is zero, nil is pushed onto the stack, and execution continues with the
      next instruction.
   n  If the B field is one, error PathFailed is thrown.
3. Otherwise, the the value corresponding to pathExpr in the frame or array object is
   pushed onto the stack.
The value corresponding to a path expression is the value that would be found by doing
array and frame accesses corresponding to each element of the path expression. Integers
represent array accesses to the given array index; symbols represent frame accesses to
the given frame slot.
If the B field is neither zero nor one, the effect is undefined.

set-path (A = 19)
B = 0: object pathExpr value --
B = 1: object pathExpr value -- value
Sets the value corresponding to pathExpr in the frame or array object to value.The
B field may be zero or one.
The object, path, and value are popped from the stack. If the B field is one, the value is
pushed back onto the stack.
If the B field is neither zero nor one, the effect is undefined.

set-var (A = 20)
value --
Sets a slot in LOCALS. The B field is the zero-based index of a slot in LOCALS, whose value
is set to a value popped from the stack.
If the stack is empty, or the B field value is outside the bounds of LOCALS, the effect is
undefined.

find-and-set-var (A = 21)
value --
Performs a variable assignment. The B field is the zero-based index in the literals array of
a symbol (here called name) naming the variable.
1. The assignment is attempted in the lexical environment using
   LexicalAssignment(LOCALS, name, value). If the lookup succeeds, execution
   continues with the next instruction.

[p. 2-19]
2. Otherwise, the assignment is attempted using Assignment(RCVR, name, value).
   If the lookup succeeds, execution continues with the next instruction.
3. Otherwise, if there is a global variable called name, its value is set to value.
4. Otherwise, a slot is added to LOCALS with the tag name and the value value.
If the B field is not a valid index into the literals array, or the element of the literals array
it references is not a symbol, or LITERALS is nil,the effect is undefined.

incr-var (A = 22)
addend -- addend value
Increments a slot of Locals. The B field is the zero-based index of a slot in LOCALS. The
value in this slot is added to the value in STACK[SP] and the result is stored into this slot.
The result is also pushed onto the stack.
If either the LOCALS slot value or addend is not an integer, bad type error
NotAnInteger is thrown with the bad value. If neither value is an integer, the value
which will be used is not defined.
If the stack is empty, or the B field value is outside the bounds of LOCALS, the effect is
undefined.

branch-if-loop-not-done (A = 23)
incr index limit --
Branch if a for loop is not done. The B field contains the PC of the loop start.
1. The three values are popped from the stack.
2. If any of incr, index, or limit is not an integer value, bad type error
   NotAnInteger is thrown with the bad value. If multiple values are not integers, the
   value which will be used is not defined.
3. If incr is zero, interpreter error ZeroForLoopIncr is thrown.
4. If incr > 0 and index <= limit, set PC to the B field value.
5. If incr < 0 and index >= limit, set PC to the B field value.
6. Otherwise, execution continues with the next instruction.

freq-func (A = 24)
arg1 arg2 ... argN -- result
Calls a primitive function. The B field contains the index of the primitive function to be
called. The primitive functions are described in the section “Primitive functions” on
page 2-20.
If the B field does not contain a valid primitive function index, or if the number of
arguments on the stack is not that expected by the primitive function, the effect is
undefined.

[p. 2-20]
new-handlers (A = 25)
sym1 pc1 sym2 pc2 ... symN pcN --
Sets up an exception handler context. The B field contains the number of exception
names matched by the handler context. Each name (a symbol) and the offset of the first
instruction of its handler (an integer) is on the stack. All these values are popped from
the stack, and the handler context is set up.
See “Exception handling” on page 2-10 for more information on exception handlers.
If there are fewer slot values on the stack than the B field specifies, or the values are
invalid, the effect is undefined.

Primitive functions
Some NewtonScript operations are not implemented directly as bytecode instructions.
Instead, they are defined as primitive functions.
A primitive function is an operation that is performed like a function call: its arguments
are pushed on the stack, and it pops them and pushes a result onto the stack. However, it
is not required to be implemented as a function call.
Some primitive functions have corresponding global functions that perform the same
operations. Redefining the global function that corresponds to a primitive function is not
required to alter the behavior of the primitive function.
Primitive functions are invoked by the freq-func instruction (see page 2-19). They are
selected by an index number in the B field of the instruction. They are presented here
grouped by functionality, not by index number.
Table 1-2 on page 2-27 lists the primitive functions by index number and gives their
corresponding global function names.

Arithmetic operations
The primitive arithmetic operations operate only on “numbers”; that is, integers or reals.
An argument of any other type causes the function to throw bad type error
kFramesErrNotANumber.
Unless otherwise specified, operations with integer arguments produce integer results.
Operations with real or mixed arguments produce real results.

add (index = 0)
num1 num2 -- result
Adds num1 and num2. If both arguments are integers, the result is an integer. Otherwise,
any integer argument is converted to a real, and the result is a real.
If both arguments are integers and their sum cannot be represented as an integer, the
result is an undefined but valid number.

[p. 2-21]
subtract (index = 1)
num1 num2 -- result
Subtracts num2 from num1. If both arguments are integers, the result is an integer.
Otherwise, any integer argument is converted to a real, and the result is a real.
If both arguments are integers and their difference cannot be represented as an integer,
the result is an undefined but valid number.

multiply (index = 7)
num1 num2 -- result
Multiplies num1 by num2. If both arguments are integers, the result is an integer.
Otherwise, any integer argument is converted to a real, and the result is a real.
If both arguments are integers and their product cannot be represented as an integer, the
result is an undefined but valid number.

divide (index = 8)
num1 num2 -- result
Divides num1 by num2.
■   If num2 is the integer zero, the exception |evt.ex.div0| is thrown.
■   If both arguments are integers, and num2 divides evenly into num1, the result is an
    integer.
■   Otherwise, any integer argument is converted to a real, and the result is a real.

NOTE
If num2 is the real number 0.0, a normal floating-point division occurs.

div (index = 9)
int1 int2 -- result
Divides int1 by int2. If either argument is not an integer, bad type error
NotAnInteger is thrown with one of the bad arguments. The result is the integer
quotient, rounded towards zero.

Array/string functions
Some of the following functions may throw “out of bounds” errors. This means an
exception with name |evt.ex.fr;type.ref.frame| is thrown with error code
kFramesErrOutOfBounds, and the exception data is a frame with slots errorcode,
containing error, data, containing the array/string object, and index, containing the
offending index value.

[p. 2-22]
aref (index = 2)
object index -- element
Gets an element from an array or string.
■   If object is an array, the result is the value of the slot at zero-based offset index in
    the array. If index is less than zero, or greater than or equal to the number of slots in
    the array, an out of bounds error is thrown.
■   If object is a string, the result is the character at zero-based offset index in the
    string. If index is less than zero, or greater than or equal to the number of characters in
    the string, an out of bounds error is thrown.
■   If array is neither an array nor a string, bad type error ArrayOrString is thrown.

set-aref (index = 3)
object index element -- element
Sets an element of an array or string.
■   If object is an array, the slot at zero-based offset index is set to element. If index is
    less than zero, or greater than or equal to the number of slots in the array, an out of
    bounds error is thrown.
■   If object is a string, the character at zero-based offset index is set to element. If
    index is less than zero, or greater than or equal to the number of characters in the
    string, an out of bounds error is thrown. If element is not a character,
    kFramesErrNotACharacter is thrown. Note that element must not be $\u0000 or
    a character whose code is in the range 0xF700 to 0xF7FF, inclusive.
■   If array is neither an array nor a string, bad type error NotAnArrayOrString is
    thrown.

new-iterator (index = 17)
object deeply -- iterator
Creates an iterator (see “Iterators” on page 2-25) for object. If object is a frame and
deeply is non-nil, the iterator will follow _proto links in object.
If object is not a frame or array, bad type error NotAFrameOrArray is thrown.

length (index = 18)
object -- length
Gets the length of the array, frame, or binary object object. This is the same as the
built-in function Length (see The NewtonScript Programming Language).

add-array-slot (index = 21)
array object -- object
Adds one slot, containing object, to the end of array. This is the same as the built-in
function AddArraySlot (see The NewtonScript Programming Language).

[p. 2-23]
Comparison functions
The comparison functions operate on integers, reals, characters, and strings. The
arguments to equals and not-equals may be of any type. The types of the arguments
to the ordered comparisons must be the same, except that integers and reals may be
mixed in any combination; in other cases an exception is thrown.
The result of all comparisons is either nil or true.

equals (index = 4)
obj1 obj2 -- result
Compare objects for identity or numeric equality.
■   If the arguments are numbers, compare their numeric values. (An integer-valued real
    is equal to the corresponding integer.)
■   If the arguments are immediates, compare their values directly.
■   If the arguments are pointers, compare object identities.

not-equals (index = 6)
obj1 obj2 -- result
The opposite of equals. The result is nil when equals would be true, and vice versa.

less-than (index = 10)
obj1 obj2 -- result

greater-than (index = 11)
obj1 obj2 -- result

less-or-equal (index = 13)
obj1 obj2 -- result

greater-or-equal (index = 12)
obj1 obj2 -- result
Compare two values.
■   If both values are numbers, compare their numeric values.
■   If both values are characters, compare their character codes numerically,
■   If both values are strings, use a case- and diacritical-insensitive lexicographic ordering
    to compare. Character codes between 32 and 126, inclusive, are compared numerically
    by character code, after mapping lowercase letters (97-122) to their uppercase
    equivalents.

[p. 2-24]
NOTE
Comparison of strings containing characters outside the range 32-126 is
implementation-dependent.

Logical operations

not (index = 5)
value -- result
Logical negation. If value is nil, result is true. Otherwise, result is nil.

bit-and (index = 14)
int1 int2 -- result
Bitwise logical AND of two integers. The result is an integer whose two’s-complement
representation is the bitwise logical AND of the two’s-complement representations of
int1 and int2.
If either argument is not an integer, the bad type exception NotAnInteger is thrown.

bit-or (index = 15)
int1 int2 -- result
Bitwise logical OR of two integers. The result is an integer whose two’s-complement
representation is the bitwise logical OR of the two’s-complement representations of
int1 and int2.
If either argument is not an integer, the bad type exception NotAnInteger is thrown.

bit-not (index = 16)
int -- result
Bitwise complement of an integer. The result is an integer whose two’s-complement
representation is the bitwise logical complement of the two’s-complement representation
of int.
If the argument is not an integer, the bad type exception NotAnInteger is thrown.

Miscellaneous

set-class (index = 20)
object class -- object
Sets the class of object to class. This is the same as the built-in function SetClass
(see The NewtonScript Programming Language).

[p. 2-25]
class-of (index = 24)
        object -- class
        Gets the class of object. This is the same as the built-in function ClassOf (see The
        NewtonScript Programming Language).

        clone (index = 19)
        object -- clone
        Clones object. This is the same as the built-in function Clone (see The NewtonScript
        Programming Language).

        stringer (index = 22)
        array -- string
        Converts each element of array to a string and returns the concatenation of those strings.
        This is the same as the NewtonScript infix & operator (see The NewtonScript Programming
        Language).
        If the argument is not an array, an exception is thrown.

        has-path (index = 23)
        object pathExpr -- result
        Returns true if there is a slot corresponding to the path expression pathExpr beginning
        at object. See the get-path instruction on page 2-18.

Support objects
        The virtual machine definition assumes the existence of certain support objects that must
        be provided by the interpreter.

        Iterators
        NewtonScript’s foreach construct iterates through the slots of an array or frame. In the
        interpreter, the state of a foreach loop is maintained by an iterator object.

        Operation
        An iterator is created on an array or frame (the “target”) by the new-iterator
        primitive function (see page 2-22). It is advanced by the iter-next instruction (see
        page 2-13), and tested for completion by the iter-done instruction (see page 2-13).
        At any given time, an iterator is either “done” (finished iterating), or has a “current” slot.
        The iter-next instruction changes the current slot to the next slot in the object. An

[p. 2-26]
iterator on an array visits the slots in order, starting at slot zero. An iterator on a frame
        visits the slots in an arbitrary order. In either case, each slot is visited exactly once.
        If the second argument to new-iterator is not nil, the iterator will follow _proto
        links. All of the slots in each frame, including the _proto slot, appear together in the
        iteration sequence, followed by all the slots of the frame referred to by the _proto slot,
        and so forth. If object is not a frame, or the value of a _proto slot is not a frame, an
        exception is thrown by new-iterator.
        When all slots have been visited, iter-done returns true, and the result of
        iter-next on that iterator is undefined.
        Within a foreach loop (that is, while iter-next and iter-done may still be called on
        the iterator), the current slot may be removed. Adding or removing any other slot will
        cause an exception to be thrown. Modifying the value of any slot is permitted, however.

        Access
        The state of an iterator object is accessed using the aref bytecode. The following aref
        indexes may be used:
        0       The tag of the current slot
        1       The value of the current slot
        3       If the second argument to new-iterator is true, the total number of
                slots that will be visited by the iterator
        5       The number of slots in object

        NOTE
        Although aref is used to access the state of the iterator, it is not
        required be an actual array. No operations may be performed on an
        iterator other than iter-next, iter-done, and aref with one of the
        above indexes.

Reference

        Table 1-1       Bytecodes by encoding
        Bytecode encodings are given in octal for convenience. An “x” as the last digit indicates
        that either a one- or three-byte encoding may be used, depending on the B field. Note
        that the B field of some bytecodes is restricted; see the detailed descriptions.

        Encoding                 Name
        000                      pop
        001                      dup
        002                      return
        003                      push-self

[p. 2-27]
Encoding                 Name
004                      set-lex-scope
005                      iter-next
006                      iter-done
007 000 001              pop-handlers
03x                      push
04x (B signed)           push-constant
05x                      call
06x                      invoke
07x                      send
10x                      send-if-defined
11x                      resend
12x                      resend-if-defined
13x                      branch
14x                      branch-if-true
15x                      branch-if-false
16x                      find-var
17x                      get-var
20x                      make-frame
21x                      make-array
220/221                  get-path
230/231                  set-path
24x                      set-var
25x                      find-and-set-var
26x                      incr-var
27x                      branch-if-loop-not-done
30x                      freq-func
31x                      new-handlers

Table 1-2        Bytecodes by name

Name                                       Encoding
branch                                     13x
branch-if-false                            15x
branch-if-loop-not-done                    27x
branch-if-true                             14x
call                                       05x

[p. 2-28]
Name                                        Encoding
dup                                         001
find-and-set-var                            25x
find-var                                    16x
freq-func                                   30x
get-path                                    220/221
get-var                                     17x
incr-var                                    26x
invoke                                      06x
iter-done                                   006
iter-next                                   005
make-array                                  21x
make-frame                                  20x
new-handlers                                31x
pop                                         000
pop-handlers                                007 000 001
push                                        03x
push-constant                               04x (B signed)
push-self                                   003
resend                                      11x
resend-if-defined                           12x
return                                      002
send                                        07x
send-if-defined                             10x
set-lex-scope                               004
set-path                                    230/231
set-var                                     24x

Table 1-3         Primitive functions by index

Index       Name                        Global function name
0           add                         |+|
1           subtract                    |-|
2           aref                        aref
3           set-aref                    setAref
4           equals                      |=|
5           not                         |not|

[p. 2-29]
Index       Name                       Global function name
6           not-equals                 |<>|
7           multiply                   |*|
8           divide                     |/|
9           div                        |div|
10          less-than                  |<|
11          greater-than               |>|
12          greater-or-equal           |>=|
13          less-or-equal              |<=|
14          bit-and                    BAnd
15          bit-or                     BOr
16          bit-not                    BNot
17          new-iterator               newIterator
18          length                     Length
19          clone                      Clone
20          set-class                  SetClass
21          add-array-slot             AddArraySlot
22          stringer                   Stringer
23          has-path                   none
24          class-of                   ClassOf

Table 1-4         Primitive functions by name

Name                        Index
add                         0
add-array-slot              21
aref
bit-and                     14
bit-not                     16
bit-or                      15
class-of                    24
clone                       19
div                         9
divide                      8
equals                      4
greater-or-equal            12
greater-than                11

[p. 2-30]
Name                      Index
has-path                  23
length                    18
less-or-equal             13
less-than                 10
multiply                  7
new-iterator              17
not                       5
not-equals                6
set-aref                  3
set-class                 20
stringer                  22
subtract                  1
