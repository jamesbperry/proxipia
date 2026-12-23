# Section index of the Newton references

Each heading is one file under `references/`. The list after it is the book's own table of
contents for that chapter, with page numbers. Grep this file for a topic (and some proto
names) to find the file, then grep that file for the page marker, for example `[p. 2-25]`.
To find a specific function or method, grep the `npr/` files instead.

Guide (`npg/`) and Reference (`npr/`) chapters are numbered differently; each heading says
which chapter of the other book goes with it. When the Guide says "page 2-25 in Newton
Programmer's Reference", open the `npr/` file for chapter 2 and grep for `[p. 2-25]`.

## nspl/01-overview.md: NewtonScript Programming Language, Chapter 1: Overview

Introduction 1-1 · Semantic Overview 1-2 · Expressions 1-2 · The Object Model 1-2 · Data Types and Classes 1-3 · Scope 1-4 · Extent 1-6 · Garbage Collection 1-6 · How Is NewtonScript Dynamic? 1-7 · Basic Syntax 1-8 · Semicolon Separators 1-8 · In-Line Object Syntax 1-9 · Character Set 1-9 · Comments 1-10 · A Code Example 1-10 · Compatibility 1-11

## nspl/02-objects-expressions-and-operators.md: NewtonScript Programming Language, Chapter 2: Objects, Expressions, and Operators

Objects and the Class System 2-1 · Classes and Subclasses 2-3 · Immediate and Reference Values 2-5 · The NewtonScript Objects 2-8 · Character 2-8 · Boolean 2-9 · Integer 2-10 · Real 2-11 · Symbol 2-12 · String 2-13 · Array 2-15 · Array Accessor 2-16 · Frame 2-17 · Frame Accessor 2-19 · Path Expression 2-20 · Expressions 2-22 · Variables 2-23 · Local 2-23 · Constants 2-26 · Constant 2-26 · Quoted Constant 2-28 · Operators 2-29 · Assignment Operator 2-29 · Arithmetic Operators 2-31 · Equality and Relational Operators 2-33 · Boolean Operators 2-34 · Unary Operators 2-35 · String Operators 2-36 · Exists 2-37 · Operator Precedence 2-38

## nspl/03-flow-of-control.md: NewtonScript Programming Language, Chapter 3: Flow of Control

Compound Expressions 3-1 · If…Then…Else 3-2 · Iterators 3-3 · For 3-4 · Foreach 3-6 · Loop 3-10 · While 3-11 · Repeat 3-12 · Break 3-13 · Exception Handling 3-13 · Working with Exceptions 3-14 · Defining Exceptions 3-15 · Exception Symbol Parts 3-16 · Exception Frames 3-16 · The Try Statement 3-18 · Throwing Exceptions 3-19 · Throwing an Exception to Another Handler 3-20 · Catching Exceptions 3-21 · Responding to Exceptions 3-24

## nspl/04-functions-and-methods.md: NewtonScript Programming Language, Chapter 4: Functions and Methods

About Functions and Methods 4-1 · Function Constructor 4-2 · Return 4-3 · Function Invocations 4-3 · Message-Send Operators 4-4 · Call With 4-6 · Global Function Declaration 4-7 · Global Function Invocation 4-8 · Passing Parameters 4-8 · Function Objects 4-9 · Function Context 4-10 · The Lexical Environment 4-10 · The Message Environment 4-11 · An Example Function Object 4-13 · Types 4-15 · Native Functions 4-16

## nspl/05-inheritance-and-lookup.md: NewtonScript Programming Language, Chapter 5: Inheritance and Lookup

Inheritance 5-2 · Prototype Inheritance 5-2 · Creating Prototype Frames 5-2 · Prototype Inheritance Rules 5-3 · Parent Inheritance 5-4 · Creating Parent Frames 5-4 · Parent Inheritance Rules 5-5 · Combining Prototype and Parent Inheritance 5-6 · Inheritance Rules for Slot and Message Lookup 5-7 · Inheritance Rules for Testing for the Existence of a Slot 5-9 · Inheritance Rules for Setting Slot Values 5-9 · An Object-Oriented Example 5-11

## nspl/06-built-in-functions.md: NewtonScript Programming Language, Chapter 6: Built-In Functions

Compatibility 6-2 · New Functions 6-2 · New Object System Functions 6-2 · New String Functions 6-3 · New Array Functions 6-3 · New Sorted Array Functions 6-3 · New Message Sending Functions 6-4 · New Data Stuffing Functions 6-4 · New Functions to Get and Set Globals 6-4 · New Miscellaneous Functions 6-4 · Obsolete Functions 6-5 · Object System Functions 6-5 · String Functions 6-16 · Bitwise Functions 6-23 · Array Functions 6-23 · Sorted Array Functions 6-36 · Integer Math Functions 6-45 · Floating Point Math Functions 6-48 · Managing the Floating Point Environment 6-65 · Financial Function 6-69 · Exception Functions 6-71 · Message Sending Functions 6-73 · Data Extraction Functions 6-77 · Data Stuffing Functions 6-81 · Getting and Setting Global Variables and Functions 6-86 · Miscellaneous Functions 6-89 · Summary of Functions and Methods 6-92

## nspl/appendix-a-reserved-words.md: NewtonScript Programming Language, Appendix A: Reserved Words

## nspl/appendix-b-special-character-codes.md: NewtonScript Programming Language, Appendix B: Special Character Codes

## nspl/appendix-c-class-based-programming.md: NewtonScript Programming Language, Appendix C: Class-Based Programming

What Are Classes Good For? C-1 · Classes: A Brief Reminder C-2 · Inheritance in NewtonScript C-3 · The Basic Idea C-3 · Practical Issues C-6 · Class Variables C-7 · Superclasses C-9 · Using Classes to Encapsulate Soup Entries C-10 · ROM Instance Prototypes C-10 · Leaving Instances Behind C-11 · Conclusion C-11

## nspl/appendix-d-newtonscript-syntax-definition.md: NewtonScript Programming Language, Appendix D: NewtonScript Syntax Definition

About the Grammar D-2 · Phrasal Grammar D-2 · Lexical Grammar D-12 · Operator Precedence D-16

## nspl/appendix-e-quick-reference-card.md: NewtonScript Programming Language, Appendix E: Quick Reference Card

## nspl/glossary.md: NewtonScript Programming Language: Glossary

## npg/01-overview.md: Newton Programmer's Guide 2.0, Chapter 1: Overview

Operating System 1-1 · Memory 1-3 · Packages 1-4 · System Services 1-4 · Object Storage System 1-5 · View System 1-6 · Text Input and Recognition 1-7 · Stationery 1-8 · Intelligent Assistant 1-8 · Imaging and Printing 1-9 · Sound 1-9 · Book Reader 1-10 · Find 1-10 · Filing 1-11 · Communications Services 1-11 · NewtonScript Application Communications 1-13 · Routing Through the In/Out Box 1-13 · Endpoint Interface 1-14 · Low-Level Communications 1-14 · Transport Interface 1-14 · Communication Tool Interface 1-15 · Application Components 1-15 · Using System Software 1-17 · The NewtonScript Language 1-18 · What’s New in Newton 2.0 1-18 · NewtApp 1-18 · Stationery 1-19 · Views 1-19 · Protos 1-20 · Data Storage 1-20 · Text Input 1-20 · Graphics and Drawing 1-21 · System Services 1-21 · Recognition 1-22 · Sound 1-22 · Built-in Applications 1-22 · Routing and Transports 1-23 · Endpoint Communication 1-23 · Utilities 1-24 · Books 1-24

## npg/02-getting-started.md: Newton Programmer's Guide 2.0, Chapter 2: Getting Started

Reference chapter: `npr/01-getting-started-reference.md`

Choosing an Application Structure 2-1 · Minimal Structure 2-1 · NewtApp Framework 2-2 · Digital Books 2-3 · Other Kinds of Software 2-4 · Package Loading, Activation, and Deactivation 2-4 · Loading 2-5 · Activation 2-5 · Deactivation 2-6 · Effects of System Resets on Application Data 2-7 · Flow of Control 2-8 · Using Memory 2-8 · Localization 2-9 · Developer Signature Guidelines 2-9 · Signature 2-9 · How to Register 2-10 · Application Name 2-10 · Application Symbol 2-11 · Package Name 2-11 · Summary 2-12 · View Classes and Protos 2-12 · Functions 2-12

## npg/03-views.md: Newton Programmer's Guide 2.0, Chapter 3: Views

Reference chapter: `npr/02-views-reference.md`

About Views 3-1 · Templates 3-2 · Views 3-4 · Coordinate System 3-6 · Defining View Characteristics 3-8 · Class 3-9 · Behavior 3-9 · Location, Size, and Alignment 3-10 · Appearance 3-20 · Opening and Closing Animation Effects 3-23 · Other Characteristics 3-24 · Inheritance Links 3-24 · Application-Defined Methods 3-26 · View Instantiation 3-26 · Declaring a View 3-27 · Creating a View 3-28 · Closing a View 3-29 · View Compatibility 3-30 · New Drag and Drop API 3-30 · New Functions and Methods 3-30 · New Messages 3-30 · New Alignment Flags 3-31 · Changes to Existing Functions and Methods 3-31 · New Warning Messages 3-32 · Obsolete Functions and Methods 3-32 · Using Views 3-32 · Getting References to Views 3-32 · Displaying, Hiding, and Redrawing Views 3-33 · Dynamically Adding Views 3-33 · Showing a Hidden View 3-34 · Adding to the stepChildren Array 3-34 · Using the AddStepView Function 3-35 · Using the BuildContext Function 3-36 · Creating Templates 3-36 · Making a Picker View 3-37 · Changing the Values in viewFormat 3-37 · Determining Which View Item Is Selected 3-37 · Complex View Effects 3-38 · Making Modal Views 3-38 · Finding the Bounds of Views 3-39 · Animating Views 3-40 · Dragging a View 3-40 · Dragging and Dropping with Views 3-40 · Scrolling View Contents 3-41 · Redirecting Scrolling Messages 3-42 · Working With View Highlighting 3-42 · Creating View Dependencies 3-43 · View Synchronization 3-43 · Laying Out Multiple Child Views 3-43 · Optimizing View Performance 3-44 · Using Drawing Functions 3-44 · View Fill 3-44 · Redrawing Views 3-44 · Memory Usage 3-45 · Scrolling 3-46 · Summary of Views 3-47 · Constants 3-47 · Functions and Methods 3-51

## npg/04-newtapp-applications.md: Newton Programmer's Guide 2.0, Chapter 4: NewtApp Applications

Reference chapter: `npr/03-newtapp-reference.md`

About the NewtApp Framework 4-1 · The NewtApp Protos 4-2 · About newtApplication 4-4 · About newtSoup 4-5 · The Layout Protos 4-5 · The Entry View Protos 4-8 · About the Slot View Protos 4-9 · Stationery 4-11 · NewtApp Compatibility 4-11 · Using NewtApp 4-12 · Constructing a NewtApp Application 4-12 · Using Application Globals 4-13 · Using newtApplication 4-14 · Using the Layout Protos 4-16 · Using Entry Views 4-19 · Using the Required NewtApp Install and Remove Scripts 4-21 · Using Slot Views in Non-NewtApp Applications 4-22 · Modifying the Base View 4-22 · Using a False Entry View 4-23 · Creating a Custom Labelled Input-Line Slot View 4-24 · Summary of the NewtApp Framework 4-25 · Required Code 4-25 · Protos 4-25

## npg/05-stationery.md: Newton Programmer's Guide 2.0, Chapter 5: Stationery

Reference chapter: `npr/04-stationery-reference.md`

About Stationery 5-1 · The Stationery Buttons 5-2 · Stationery Registration 5-4 · Getting Information about Stationery 5-5 · Compatibility Information 5-5 · Using Stationery 5-5 · Designing Stationery 5-5 · Using FillNewEntry 5-6 · Extending the Notes Application 5-7 · Determining the SuperSymbol of the Host 5-7 · Creating a DataDef 5-8 · Defining DataDef Methods 5-9 · Creating ViewDefs 5-11 · Registering Stationery for an Auto Part 5-13 · Using the MinimalBounds ViewDef Method 5-14 · Stationery Summary 5-15 · Data Structures 5-15 · Protos 5-15 · Functions 5-17

## npg/06-pickers-pop-up-views-and-overviews.md: Newton Programmer's Guide 2.0, Chapter 6: Pickers, Pop-up Views, and Overviews

Reference chapter: `npr/05-pickers-pop-up-views-and-overviews-reference.md`

About Pickers and Pop-up Views 6-1 · Pickers and Pop-up View Compatibility 6-2 · New Pickers and Pop-up Views 6-2 · Obsolete Function 6-4 · Picker Categories 6-4 · General-Purpose Pickers 6-4 · Using protoGeneralPopup 6-7 · Map Pickers 6-8 · Text Pickers 6-10 · Date, Time, and Location Pop-up Views 6-17 · Number Pickers 6-21 · Picture Picker 6-21 · Overview Protos 6-22 · Using protoOverview 6-24 · Using protoListPicker 6-26 · Using the Data Definitions Frame in a List Picker 6-29 · Specifying Columns 6-29 · Having a Single Selection in a List Picker 6-30 · Having Preselected Items in a List Picker 6-30 · Validation and Editing in protoListPicker 6-31 · Changing the Font of protoListPicker 6-33 · Using protoSoupOverview 6-33 · Determining Which protoSoupOverview Item Is Hit 6-33 · Displaying the protoSoupOverview Vertical Divider 6-34 · Roll Protos 6-35 · View Classes 6-36 · Specifying the List of Items for a Popup 6-37 · Summary 6-41 · General Picker Protos 6-41 · Map Pickers 6-45 · Text Picker Protos 6-46 · Date, Time, and Location Pop-up Views 6-50 · Number Pickers 6-53 · Picture Picker 6-53 · Overview Protos 6-54 · Roll Protos 6-57 · View Classes 6-58 · Functions 6-59

## npg/07-controls-and-other-protos.md: Newton Programmer's Guide 2.0, Chapter 7: Controls and Other Protos

Reference chapter: `npr/06-controls-reference.md`

Controls Compatibility 7-1 · Scroller Protos 7-2 · Implementing a Minimal Scroller 7-3 · Automatic Arrow Feedback 7-3 · Scrolling Examples 7-4 · Scrolling Lines of Text 7-4 · Scrolling in the Dates Application 7-5 · Scrolling In a Graphics Application 7-5 · Scroll Amounts 7-5 · Advanced Usage 7-6 · Button and Box Protos 7-6 · Implementing a Simple Button 7-10 · Selection Tab Protos 7-11 · Gauge and Slider Protos 7-12 · Implementing a Simple Slider 7-13 · Time Protos 7-14 · Implementing a Simple Time Setter 7-15 · Special View Protos 7-16 · View Appearance Protos 7-18 · Status Bar Protos 7-19 · Summary 7-20 · Scroller Protos 7-20 · Button and Box Protos 7-22 · Selection Tab Protos 7-25 · Gauges and Slider Protos 7-25 · Time Protos 7-27 · Special View Protos 7-28 · View Appearance Protos 7-30 · Status Bar Protos 7-31

## npg/08-text-and-ink-input-and-display.md: Newton Programmer's Guide 2.0, Chapter 8: Text and Ink Input and Display

Reference chapter: `npr/07-text-and-ink-input-and-display-reference.md`

About Text 8-1 · About Text and Ink 8-1 · Written Input Formats 8-2 · Caret Insertion Writing Mode 8-3 · Fonts for Text and Ink Display 8-3 · About Text Views and Protos 8-3 · About Keyboard Text Input 8-4 · The Keyboard Registry 8-5 · The Punctuation Pop-up Menu 8-5 · Compatibility 8-6 · Using Text 8-6 · Using Views and Protos for Text Input and Display 8-6 · General Input Views 8-6 · Paragraph Views 8-10 · Lightweight Paragraph Views 8-11 · Using Input Line Protos 8-12 · Displaying Text and Ink 8-14 · Text and Ink in Views 8-14 · Using Fonts for Text and Ink Display 8-17 · Rich Strings 8-22 · Text and Styles 8-25 · Setting the Caret Insertion Point 8-26 · Using Keyboards 8-26 · Keyboard Views 8-26 · Using Keyboard Protos 8-28 · Defining Keys in a Keyboard View 8-30 · Using the Keyboard Registry 8-36 · Defining Tabbing Orders 8-36 · The Caret Pop-up Menu 8-38 · Handling Input Events 8-38 · Testing for a Selection Hit 8-38 · Summary of Text 8-39 · Text Constants and Data Structures 8-39 · Views 8-42 · Protos 8-43 · Text and Ink Display Functions and Methods 8-47 · Keyboard Functions and Methods 8-49 · Input Event Functions and Methods 8-50

## npg/09-recognition.md: Newton Programmer's Guide 2.0, Chapter 9: Recognition

Reference chapter: `npr/08-recognition-system-reference.md`

About the Recognition System 9-1 · Classifying Strokes 9-3 · Gestures 9-4 · Shapes 9-5 · Text 9-6 · Unrecognized Strokes 9-7 · Enabling Recognizers 9-8 · View Flags 9-9 · Recognition Configuration Frames 9-9 · View Flags vs. RecConfig Frames 9-10 · Where to Go From Here 9-10 · Recognition Failure 9-11 · System Dictionaries 9-11 · Correction and Learning 9-13 · User Preferences for Recognition 9-14 · Handwriting Recognition Preferences 9-15 · RecToggle Views 9-18 · Flag-Naming Conventions 9-19 · Recognition Compatibility 9-20 · Using the Recognition System 9-21 · Types of Views 9-21 · Configuring the Recognition System 9-22 · Obtaining Optimum Recognition Performance 9-23 · Accepting Pen Input 9-24 · Taps and Overlapping Views 9-24 · Recognizing Shapes 9-25 · Recognizing Standard Gestures 9-25 · Combining View Flags 9-26 · Recognizing Text 9-27 · Recognizing Punctuation 9-28 · Suppressing Spaces Between Words 9-28 · Forcing Capitalization 9-29 · Justifying to Width of Parent View 9-29 · Restricting Input to Single Lines or Single Words 9-29 · Validating Clipboard and Keyboard Input 9-29 · Using the vAnythingAllowed Mask 9-30 · Summary 9-31 · Constants 9-31 · Data Structures 9-33

## npg/10-recognition-advanced-topics.md: Newton Programmer's Guide 2.0, Chapter 10: Recognition: Advanced Topics

Reference chapter: `npr/08-recognition-system-reference.md`

About Advanced Topics in Recognition 10-1 · How the System Uses Recognition Settings 10-1 · ProtoCharEdit Views 10-4 · Ambiguous Characters in protoCharEdit Views 10-5 · Deferred Recognition 10-5 · User Interface to Deferred Recognition 10-5 · Programmer’s Overview of Deferred Recognition 10-6 · Compatibility Information 10-7 · Using Advanced Topics in Recognition 10-7 · Using recConfig Frames 10-8 · Creating a recConfig Frame 10-9 · Using RecConfig Frames to Enable Recognizers 10-10 · Returning Text, Ink Text or Sketch Ink 10-10 · Fine-Tuning Text Recognition 10-12 · Manipulating Dictionaries 10-13 · Single-Character Input Views 10-13 · Creating Single-Letter Input Views 10-15 · Changing Recognition Behavior Dynamically 10-17 · Using protoRecToggle Views 10-19 · Creating the recToggle View 10-19 · Views 10-20 · Creating the _recogSettings Slot 10-20 · Providing the _recogPopup Slot 10-22 · Accessing Correction Information 10-23 · Using Custom Dictionaries 10-24 · Creating a Custom Enumerated Dictionary 10-24 · Creating the Blank Dictionary 10-25 · Adding Words to RAM-Based Dictionaries 10-26 · Removing Words From RAM-Based Dictionaries 10-27 · Saving Dictionary Data to a Soup 10-27 · Restoring Dictionary Data From a Soup 10-28 · Using Your RAM-Based Custom Dictionary 10-28 · Removing Your RAM-Based Custom Dictionary 10-30 · Using System Dictionaries Individually 10-30 · Working With the Review Dictionary 10-30 · Retrieving the Review Dictionary 10-31 · Displaying Review Dictionary Browsers 10-31 · Adding Words to the User Dictionary 10-32 · Removing Words From the User Dictionary 10-32 · Adding Words to the Expand Dictionary 10-33 · Removing Words From the Expand Dictionary 10-34 · Retrieving Word Expansions 10-34 · Retrieving the Auto-Add Dictionary 10-34 · Disabling the Auto-Add Mechanism 10-35 · Adding Words to the Auto-Add Dictionary 10-35 · Removing Words From the Auto-Add Dictionary 10-36 · Using protoCharEdit Views 10-36 · Positioning protoCharEdit Views 10-36 · Manipulating Text in protoCharEdit Views 10-37 · Restricting Characters Returned by protoCharEdit Views 10-38 · Customized Processing of Input Strokes 10-40 · Customized Processing of Double Taps 10-41 · Changing User Preferences for Recognition 10-41 · Modifying or Replacing the Correction Picker 10-42 · Using Stroke Bundles 10-42 · Stroke Bundles Example 10-42 · Summary of Advanced Topics in Recognition 10-44 · Constants 10-44 · Data Structures 10-45 · Recognition System Prototypes 10-49 · Additional Recognition Functions and Methods 10-54

## npg/11-data-storage-and-retrieval.md: Newton Programmer's Guide 2.0, Chapter 11: Data Storage and Retrieval

Reference chapter: `npr/09-data-storage-and-retrieval-reference.md`

About Data Storage on Newton Devices 11-1 · Introduction to Data Storage Objects 11-2 · Where to Go From Here 11-6 · Stores 11-6 · Packages 11-7 · Soups 11-7 · Indexes 11-8 · Saving User Preference Data in the System Soup 11-10 · Queries 11-10 · Querying for Indexed Values 11-10 · Begin Keys and End Keys 11-12 · Tag-based Queries 11-14 · Customized Tests 11-14 · Text Queries 11-15 · Cursors 11-16 · Entries 11-17 · Alternatives to Soup-Based Storage 11-18 · Dynamic Data 11-18 · Static Data 11-19 · Compatibility Information 11-20 · Obsolete Store Functions and Methods 11-20 · Soup Compatibility Information 11-20 · Query Compatibility Information 11-23 · Obsolete Entry Functions 11-24 · Obsolete Data Backup and Restore Functions 11-24 · Using Newton Data Storage Objects 11-25 · Programmer’s Overview 11-25 · Using Stores 11-28 · Store Object Size Limits 11-29 · Referencing Stores 11-29 · Retrieving Packages From Stores 11-29 · Testing Stores for Write-Protection 11-30 · Getting or Setting the Default Store 11-30 · Getting and Setting the Store Name 11-30 · Accessing the Store Information Frame 11-31 · Using Soups 11-31 · Naming Soups 11-31 · Registering and Unregistering Soup Definitions 11-32 · Retrieving Existing Soups 11-33 · Adding Entries to Soups 11-34 · Adding an Index to an Existing Soup 11-35 · Removing Soups 11-36 · Using Built-in Soups 11-36 · Making Changes to Other Applications’ Soups 11-37 · Adding Tags to an Existing Soup 11-37 · Using Queries 11-37 · Querying Multiple Soups 11-38 · Querying on Single-Slot Indexes 11-38 · Querying for Tags 11-41 · Querying for Text 11-43 · Internationalized Sorting Order for Text Queries 11-44 · Queries on Descending Indexes 11-45 · Querying on Multiple-Slot Indexes 11-47 · Limitations of Index Keys 11-51 · Using Cursors 11-53 · Getting a Cursor 11-53 · Testing Validity of the Cursor 11-53 · Getting the Entry Currently Referenced by the Cursor 11-54 · Moving the Cursor 11-54 · Counting the Number of Entries in Cursor Data 11-56 · Getting the Current Entry’s Index Key 11-56 · Copying Cursors 11-56 · Using Entries 11-57 · Saving Frames as Soup Entries 11-57 · Removing Entries From Soups 11-58 · Modifying Entries 11-59 · Moving Entries 11-60 · Copying Entries 11-60 · Sharing Entry Data 11-61 · Using the Entry Cache Efficiently 11-61 · Using Soup Change Notification 11-63 · Registering Your Application for Change Notification 11-63 · Unregistering Your Application for Change Notification 11-65 · Responding to Notifications 11-65 · Sending Notifications 11-66 · Summary of Data Storage 11-68 · Data Structures 11-68 · Data Storage Functions and Methods 11-71

## npg/12-special-purpose-objects-for-data-storage-and-ret.md: Newton Programmer's Guide 2.0, Chapter 12: Special-Purpose Objects for Data Storage and Retrieval

Reference chapter: `npr/09-data-storage-and-retrieval-reference.md`

About Special-Purpose Storage Objects 12-1 · Entry Aliases 12-1 · Virtual Binary Objects 12-2 · Parts 12-3 · Store Parts 12-4 · Mock Entries 12-4 · Mock Stores, Mock Soups, and Mock Cursors 12-6 · Using Special-Purpose Data Storage Objects 12-7 · Using Entry Aliases 12-7 · Using Virtual Binary Objects 12-8 · Creating Virtual Binary Objects 12-8 · Modifying VBO Data 12-10 · VBOs and String Data 12-12 · Using Store Parts 12-12 · Creating a Store Part 12-13 · Getting the Store Part 12-14 · Accessing Data in Store Parts 12-14 · Using Mock Entries 12-14 · Implementing the EntryAccess Method 12-15 · Creating a New Mock Entry 12-15 · Testing the Validity of a Mock Entry 12-16 · Getting Mock Entry Data 12-16 · Changing the Mock Entry’s Handler 12-16 · Getting the Mock Entry’s Handler 12-16 · Implementing Additional Handler Methods 12-16 · Summary of Special-Purpose Data Storage Objects 12-17 · Data Structures 12-17 · Functions and Methods 12-17

## npg/13-drawing-and-graphics.md: Newton Programmer's Guide 2.0, Chapter 13: Drawing and Graphics

Reference chapter: `npr/10-drawing-and-graphics-reference.md`

About Drawing 13-1 · Shape-Based Graphics 13-2 · Manipulating Shapes 13-7 · The Style Frame 13-7 · Drawing Compatibility 13-8 · New Functions 13-8 · New Style Attribute Slots 13-8 · Changes to Bitmaps 13-8 · Changes to the HitShape Method 13-8 · Changes to View Classes 13-9 · Using the Drawing Interface 13-9 · How to Draw 13-9 · Responding to the ViewDrawScript Message 13-9 · Drawing Immediately 13-10 · Using Nested Arrays of Shapes 13-10 · The Transform Slot in Nested Shape Arrays 13-11 · Default Transfer Mode 13-12 · Transfer Modes at Print Time 13-12 · Controlling Clipping 13-12 · Transforming a Shape 13-13 · Using Drawing View Classes and Protos 13-14 · Displaying Graphics Shapes and Ink 13-14 · Displaying Bitmaps, Pictures, and Graphics Shapes 13-15 · Displaying Pictures in a clEditView 13-15 · Displaying Scaled Images of Other Views 13-15 · Translating Data Shapes 13-16 · Finding Points Within a Shape 13-16 · Using Bitmaps 13-17 · Making CopyBits Scale Its Output Bitmap 13-18 · Storing Compressed Pictures and Bitmaps 13-18 · Capturing a Portion of a View Into a Bitmap 13-18 · Rotating or Flipping a Bitmap 13-19 · Importing Macintosh PICT Resources 13-20 · Drawing Non-Default Fonts 13-20 · PICT Swapping During Run-Time Operations 13-21 · Optimizing Drawing Performance 13-22 · Summary of Drawing 13-23 · Data Structure 13-23 · View Classes 13-23 · Protos 13-24 · Functions and Methods 13-26

## npg/14-sound.md: Newton Programmer's Guide 2.0, Chapter 14: Sound

Reference chapter: `npr/11-sound-reference.md`

About Newton Sound 14-1 · Event-related Sounds 14-2 · Sounds in ROM 14-2 · Sounds for Predefined Events 14-2 · Sound Data Structures 14-3 · Compatibility 14-3 · Using Sound 14-4 · Creating and Using Custom Sound Frames 14-4 · Creating Sound Frames Procedurally 14-5 · Cloning Sound Frames 14-5 · Playing Sound 14-5 · Using a Sound Channel to Play Sound 14-5 · Playing Sound Programmatically 14-6 · Synchronous and Asynchronous Sound 14-7 · Advanced Sound Techniques 14-8 · Pitch Shifting 14-9 · Manipulating Sample Data 14-10 · Summary of Sound 14-11 · Data Structures 14-11 · Protos 14-11 · Functions and Methods 14-12 · Sound Resources 14-12

## npg/15-filing.md: Newton Programmer's Guide 2.0, Chapter 15: Filing

Reference chapter: `npr/12-filing-reference.md`

About Filing 15-1 · Filing Compatibility Information 15-9 · Using the Filing Service 15-10 · Overview of Filing Support 15-10 · Creating the Labels Slot 15-11 · Creating the appName Slot 15-11 · Creating the appAll Slot 15-12 · Creating the appObjectFileThisIn Slot 15-12 · Creating the appObjectFileThisOn Slot 15-12 · Creating the appObjectUnfiled Slot 15-12 · Specifying the Target 15-13 · Creating the labelsFilter slot 15-14 · Creating the storesFilter slot 15-14 · Adding the Filing Button 15-14 · Adding the Folder Tab View 15-14 · Customizing Folder Tab Views 15-15 · Defining a TitleClickScript Method 15-15 · Implementing the FileThis Method 15-15 · Implementing the NewFilingFilter Method 15-16 · Using the Folder Change Notification Service 15-18 · Creating the doCardRouting slot 15-18 · Using Local or Global Folders Only 15-19 · Programmatically 15-19 · Interface to User-Visible Folder Names 15-19 · Summary 15-20 · Data Structures for Filing 15-20 · Application Base View Slots 15-20 · Filing Protos 15-21 · Filing Functions and Methods 15-22 · Application-Defined Filing Functions and Methods 15-22

## npg/16-find.md: Newton Programmer's Guide 2.0, Chapter 16: Find

Reference chapter: `npr/13-find-reference.md`

About the Find Service 16-1 · Compatibility Information 16-6 · Using the Find Service 16-6 · Technical Overview 16-6 · Global and Selected Finds 16-9 · Checklist for Adding Find Support 16-10 · Creating the title Slot 16-11 · Creating the appName Slot 16-11 · Using the Finder Protos 16-11 · Implementing Search Methods 16-14 · Using the StandardFind Method 16-15 · Using Your Own Text-Searching Method 16-16 · Finding Text With a ROM_CompatibleFinder 16-17 · Implementing the DateFind Method 16-18 · Adding Application Data Sets to Selected Finds 16-19 · Returning Search Results 16-21 · Implementing Find Overview Support 16-21 · The FindSoupExcerpt Method 16-21 · The ShowFoundItem Method 16-22 · Replacing the Built-in Find Slip 16-24 · Reporting Progress to the User 16-24 · Registering for Finds 16-25 · Summary 16-26 · Finder Protos 16-26 · Functions and Methods 16-28 · Application-Defined Methods 16-28

## npg/17-additional-system-services.md: Newton Programmer's Guide 2.0, Chapter 17: Additional System Services

Reference chapter: `npr/14-system-services-reference.md`

About Additional System Services 17-1 · Undo 17-1 · Undo Compatibility 17-2 · Idler Objects 17-2 · Change Notifications 17-2 · Online Help 17-3 · Alerts and Alarms 17-3 · User Alerts 17-3 · User Alarms 17-3 · Periodic Alarms 17-4 · Alarms Compatibility 17-5 · Progress Indicators 17-5 · Automatic Busy Cursor 17-5 · Notify Icon 17-5 · Status Slips With Progress Indicators 17-6 · Power Registry 17-7 · Power Compatibility Information 17-7 · Using Additional System Services 17-7 · Using Undo Actions 17-8 · The Various Undo Methods 17-8 · Avoiding Undo-Related “Bad Package” Errors 17-9 · Using Idler Objects 17-9 · Using Change Notification 17-10 · Using Online Help 17-10 · Using Alerts and Alarms 17-11 · Using the Notify Method to Display User Alerts 17-11 · Creating Alarms 17-11 · Obtaining Information about Alarms 17-12 · Retrieving Alarm Keys 17-12 · Removing Installed Alarms 17-13 · Common Problems With Alarms 17-13 · Using the Periodic Alarm Editor 17-14 · Using Progress Indicators 17-15 · Using the Automatic Busy Cursor 17-15 · Using the Notify Icon 17-15 · Using the DoProgress Function 17-16 · protoStatusTemplate 17-18 · Using protoStatusTemplate Views 17-18 · Using the Power Registry 17-24 · Registering Power-On Functions 17-24 · Registering Login Screen Functions 17-25 · Registering Power-Off Functions 17-25 · Using the Battery Information Functions 17-26 · Summary of Additional System Services 17-27 · Undo 17-27 · Idlers 17-27 · Notification and Alarms 17-27 · Reporting Progress 17-28 · Power Registry 17-29

## npg/18-intelligent-assistant.md: Newton Programmer's Guide 2.0, Chapter 18: Intelligent Assistant

Reference chapter: `npr/15-intelligent-assistant-reference.md`

About the Assistant 18-1 · Introduction 18-1 · Input Strings 18-2 · No Verb in Input String 18-2 · Ambiguous or Missing Information 18-4 · The Task Slip 18-4 · Programmer’s Overview 18-5 · Matching Words With Templates 18-8 · The Signature and PreConditions Slots 18-10 · The Task Frame 18-11 · The Entries Slot 18-11 · The Phrases Slot 18-11 · The OrigPhrase Slot 18-12 · The Value Slot 18-12 · Resolving Template-Matching Conflicts 18-13 · Compatibility Information 18-14 · Using the Assistant 18-15 · Making Behavior Available From the Assistant 18-15 · Defining Action and Target Templates 18-15 · Defining Your Own Frame Types to the Assistant 18-16 · Implementing the PostParse Method 18-17 · Defining the Task Template 18-18 · Registering and Unregistering the Task Template 18-19 · Displaying Online Help From the Assistant 18-19 · Routing Items From the Assistant 18-20 · Summary 18-21 · Data Structures 18-21 · Templates 18-21 · Developer-Supplied Task Template 18-22 · Developer-Supplied Action Templates 18-25 · Developer-Supplied Target Templates 18-27 · Assistant Functions and Methods 18-27 · Developer-Supplied Functions and Methods 18-28 · Application Base View Slots 18-28

## npg/19-built-in-applications-and-system-data.md: Newton Programmer's Guide 2.0, Chapter 19: Built-in Applications and System Data

Reference chapter: `npr/16-built-in-applications-and-system-data-reference.md`

Names 19-2 · About the Names Application 19-2 · Names Compatibility 19-3 · Using the Names Application 19-4 · Adding a New Type of Card 19-4 · Adding a New Data Item 19-4 · Adding a New Card Layout Style 19-5 · Adding New Layouts to the Names Application 19-6 · Using the Names Methods and Functions 19-6 · Using the Names Soup 19-7 · Using the Names Protos 19-7 · Dates 19-8 · About the Dates Application 19-8 · Dates Compatibility 19-9 · Using the Dates Application 19-10 · Adding Meetings or Events 19-11 · Deleting Meetings and Events 19-12 · Finding Meetings or Events 19-13 · Moving Meetings and Events 19-14 · Getting and Setting Information for Meetings or Events 19-15 · Creating a New Meeting Type 19-17 · Examples of Creating New Meeting Types 19-19 · Miscellaneous Operations 19-20 · Controlling the Dates Display 19-21 · Using the Dates Soups 19-22 · To Do List 19-22 · About the To Do List Application 19-22 · To Do List Compatibility 19-23 · Using the To Do List Application 19-23 · Creating and Removing Tasks 19-24 · Accessing Tasks 19-24 · Checking-Off a Task 19-25 · Miscellaneous To Do List Methods 19-26 · Using the To Do List Soup 19-26 · Time Zones 19-27 · About the Time Zones Application 19-27 · Time Zone Compatibility 19-27 · Using the Time Zone Application 19-28 · Obtaining Information About a City or Country 19-28 · Adding a City to a Newton Device 19-29 · Using Longitude and Latitude Values 19-30 · Setting the Home City 19-30 · Notes 19-30 · About the Notes Application 19-31 · Notes Compatibility 19-31 · Using the Notes Application 19-32 · Creating New Notes 19-32 · Adding Stationery to the Notes Application 19-33 · Using the Notes Soup 19-33 · Fax Soup Entries 19-34 · About Fax Soup Entries 19-34 · Using Fax Soup Entries 19-34 · Prefs and Formulas Rolls 19-35 · About the Prefs and Formulas Rolls 19-35 · Prefs and Formulas Compatibility 19-36 · Using the Prefs and Formulas Interfaces 19-36 · Adding a Prefs Roll Item 19-36 · Adding a Formulas Roll Item 19-36 · Auxiliary Buttons 19-36 · About Auxiliary Buttons 19-36 · Auxiliary Buttons Compatibility 19-36 · Using Auxiliary Buttons 19-37 · Icons and the Extras Drawer 19-38 · About Icons and the Extras Drawer 19-38 · Extras Drawer Compatibility 19-39 · Using the Extras Drawer’s Interface for Icon Management 19-39 · Using Extras Drawer Cursors 19-40 · Changing Icon Information 19-40 · Adding a Soup Icon 19-40 · Removing a Soup Icon 19-41 · Creating a Script Icon 19-42 · Using the Soupervisor Mechanism 19-43 · System Data 19-44 · About System Data 19-44 · Using System Data 19-44 · Functions for Accessing User Configuration Data 19-45 · Storing Application Preferences in the System Soup 19-45 · Summary 19-46 · Constants and Variables 19-46 · User Configuration Variables 19-47 · Protos 19-48 · Soup Formats 19-49 · Functions and Methods 19-53

## npg/20-localizing-newton-applications.md: Newton Programmer's Guide 2.0, Chapter 20: Localizing Newton Applications

Reference chapter: `npr/17-localizing-newton-applications-reference.md`

About Localization 20-1 · The Locale Panel and the International Frame 20-1 · Locale and ROM Version 20-2 · How Locale Affects Recognition 20-2 · Using the Localization Features of the Newton 20-3 · Defining Language at Compile Time 20-3 · Defining a Localization Frame 20-4 · Using LocObj to Reference Localized Objects 20-4 · Use ParamStr Rather Than “&” and “&&” Concatenation 20-5 · Measuring String Widths at Compile Time 20-6 · Determining Language at Run Time 20-6 · Examining the Active Locale Bundle 20-6 · Changing Locale Settings 20-7 · Creating a Custom Locale Bundle 20-7 · Adding a New Bundle to the System 20-8 · Removing a Locale Bundle 20-8 · Changing the Active Locale 20-9 · Using a Localized Country Name 20-9 · Summary: Customizing Locale 20-9 · Localized Output 20-10 · Date and Time Values 20-10 · Currency Values 20-13 · Summary of Localization Functions 20-14 · Compile-Time Functions 20-14 · Locale Functions 20-14 · Date and Time Functions 20-14 · Utility Functions 20-15

## npg/21-routing-interface.md: Newton Programmer's Guide 2.0, Chapter 21: Routing Interface

Reference chapter: `npr/18-routing-interface-reference.md`

About Routing 21-1 · The In/Out Box 21-1 · The In Box 21-2 · The Out Box 21-3 · Action Picker 21-3 · Routing Formats 21-5 · Current Format 21-8 · Routing Compatibility 21-8 · Print Formats 21-8 · Using Routing 21-8 · Providing Transport-Based Routing Actions 21-9 · Getting and Verifying the Target Object 21-10 · Getting and Setting the Current Format 21-11 · Supplying the Target Object 21-12 · Storing an Alias to the Target Object 21-13 · Storing Multiple Items 21-14 · Using the Built-in Overview Data Class 21-14 · Displaying an Auxiliary View 21-15 · Registering Routing Formats 21-16 · Creating a Print Format 21-18 · Page Layout 21-18 · Printing and Faxing 21-19 · Creating a Frame Format 21-21 · Creating a New Type of Format 21-22 · Providing Application-Specific Routing Actions 21-22 · Performing the Routing Action 21-24 · Handling Multiple Items 21-24 · Handling No Target Item 21-25 · Sending Items Programmatically 21-26 · Creating a Name Reference 21-27 · Specifying a Printer 21-28 · Opening a Routing Slip Programmatically 21-29 · Supporting the Intelligent Assistant 21-30 · Receiving Data 21-31 · Automatically Putting Away Items 21-31 · Manually Putting Away Items 21-33 · Registering to Receive Foreign Data 21-34 · Filing Items That Are Put Away 21-34 · Viewing Items in the In/Out Box 21-34 · View Definition Slots 21-35 · Advanced Alias Handling 21-36 · Summary of the Routing Interface 21-37 · Constants 21-37 · Data Structures 21-37 · Protos 21-38 · Functions and Methods 21-39 · Application-Defined Methods 21-40

## npg/22-transport-interface.md: Newton Programmer's Guide 2.0, Chapter 22: Transport Interface

Reference chapter: `npr/19-transport-interface-reference.md`

About Transports 22-1 · Transport Parts 22-2 · Item Frame 22-2 · Using the Transport Interface 22-5 · Providing a Transport Object 22-5 · Installing the Transport 22-5 · Setting the Address Class 22-6 · Grouping Transports 22-7 · Sending Data 22-8 · Sending All Items 22-9 · Converting an E-Mail Address to an Internet Address 22-9 · Receiving Data 22-9 · Handling Requests When the Transport Is Active 22-12 · Canceling an Operation 22-13 · Obtaining an Item Frame 22-13 · Completion and Logging 22-16 · Information 22-17 · Extending the In/Out Box Interface 22-17 · Application Messages 22-19 · Error Handling 22-20 · Power-Off Handling 22-20 · Providing a Status Template 22-21 · Controlling the Status View 22-23 · Providing a Routing Information Template 22-25 · Providing a Routing Slip Template 22-26 · Using protoFullRouteSlip 22-27 · Using protoAddressPicker 22-31 · Providing a Preferences Template 22-33 · Summary of the Transport Interface 22-36 · Constants 22-36 · Protos 22-36 · Functions and Methods 22-39

## npg/23-endpoint-interface.md: Newton Programmer's Guide 2.0, Chapter 23: Endpoint Interface

Reference chapter: `npr/20-endpoint-interface-reference.md`

About the Endpoint Interface 23-1 · Asynchronous Operation 23-2 · Synchronous Operation 23-3 · Input 23-3 · Data Forms 23-4 · Template Data Form 23-5 · Endpoint Options 23-7 · Compatibility 23-7 · Using the Endpoint Interface 23-8 · Setting Endpoint Options 23-8 · Initialization and Termination 23-10 · Establishing a Connection 23-11 · Sending Data 23-11 · Receiving Data Using Input Specs 23-12 · Specifying the Data Form and Target 23-13 · Specifying Data Termination Conditions 23-14 · Specifying Flags for Receiving 23-15 · Specifying an Input Time-Out 23-16 · Specifying Data Filter Options 23-16 · Specifying Receive Options 23-17 · Handling Normal Termination of Input 23-17 · Periodically Sampling Incoming Data 23-18 · Handling Unexpected Completion 23-18 · Special Considerations 23-18 · Receiving Data Using Alternative Methods 23-19 · Streaming Data In and Out 23-20 · Working With Binary Data 23-20 · Canceling Operations 23-21 · Asynchronous Cancellation 23-21 · Synchronous Cancellation 23-22 · Other Operations 23-22 · Error Handling 23-23 · Power-Off Handling 23-23 · Linking the Endpoint With an Application 23-24 · Summary of the Endpoint Interface 23-25 · Constants and Symbols 23-25 · Data Structures 23-26 · Protos 23-28 · Functions and Methods 23-30

## npg/24-built-in-communications-tools.md: Newton Programmer's Guide 2.0, Chapter 24: Built-in Communications Tools

Reference chapter: `npr/21-built-in-communications-tools-reference.md`

Serial Tool 24-1 · Standard Asynchronous Serial Tool 24-1 · Serial Tool with MNP Compression 24-4 · Framed Asynchronous Serial Tool 24-4 · Modem Tool 24-6 · Infrared Tool 24-8 · AppleTalk Tool 24-9 · Resource Arbitration Options 24-10 · AppleTalk Functions 24-12 · The Net Chooser 24-13 · Summary 24-16 · Built-in Communications Tool Service Option Labels 24-16 · Options 24-16 · Constants 24-18 · Functions and Methods 24-21

## npg/25-modem-setup-service.md: Newton Programmer's Guide 2.0, Chapter 25: Modem Setup Service

Reference chapter: `npr/22-modem-setup-service-reference.md`

About the Modem Setup Service 25-1 · The Modem Setup User Interface 25-2 · The Modem Setup Process 25-3 · Modem Communication Tool Requirements 25-4 · Defining a Modem Setup 25-5 · Setting Up General Information 25-5 · Setting the Modem Preferences Option 25-5 · Setting the Modem Profile Option 25-6 · Setting the Fax Profile Option 25-7 · Summary of the Modem Setup Service 25-9 · Constants 25-9

## npg/26-utility-functions.md: Newton Programmer's Guide 2.0, Chapter 26: Utility Functions

Reference chapter: `npr/23-utility-functions-reference.md`

Compatibility 26-2 · New Functions 26-2 · New Object System Functions 26-2 · New String Functions 26-3 · New Array Functions 26-3 · New Sorted Array Functions 26-3 · New Integer Math Functions 26-4 · New Financial Functions 26-4 · New Exception Handling Functions 26-4 · New Message Sending Functions 26-4 · New Deferred Message Sending Functions 26-4 · New Data Stuffing Functions 26-5 · New Functions to Get and Set Globals 26-5 · New Debugging Functions 26-5 · New Miscellaneous Functions 26-5 · Enhanced Functions 26-6 · Obsolete Functions 26-6 · Summary of Functions and Methods 26-7 · Object System Functions 26-7 · String Functions 26-8 · Bitwise Functions 26-9 · Array Functions 26-9 · Sorted Array Functions 26-9 · Integer Math Functions 26-10 · Floating Point Math Functions 26-10 · Financial Functions 26-12 · Exception Functions 26-12 · Message Sending Functions 26-12 · Deferred Message Sending Functions 26-12 · Data Extraction Functions 26-13 · Data Stuffing Functions 26-13 · Getting and Setting Global Variables and Functions 26-13 · Debugging Functions 26-13 · Miscellaneous Functions 26-14 · Appendix The Inside Story on Declare A-1 · Compile-Time Results A-1 · Run-Time Results A-2

## npg/glossary.md: Newton Programmer's Guide 2.0: Glossary

## os21/01-newtonworks-api-ers.md: Newton OS 2.1 Engineering Documents, Chapter 1: NewtonWorks API ERS

NewtonWorks-Specific slots 1-2 · UpdateStatusBar 1-2 · DataDef 1-2 · FindFn 1-3 · FindSoupExcerpt 1-3 · Info Preferences 1-3 · Infobox (Title slip) info 1-4 · InfoBoxExtract 1-4 · Viewdefs 1-5 · Find 1-5 · FindChange 1-6 · ShowFoundItem 1-6 · Storage 1-7 · SaveData 1-7 · Scrolling 1-7 · ViewScrollUpScript 1-8 · ViewScrollDownScript 1-8 · Scroll 1-8 · GetScrollValues 1-8 · GetTotalHeight 1-8 · GetTotalWidth 1-9 · GetScrollableRect 1-9 · UpdateAllScrollers 1-9 · Status Bar 1-9 · UpdateStatusBar 1-10 · Help 1-10 · DoHelp 1-11 · Other 1-11 · PrefsChanged 1-11 · ViewChangedScript 1-11 · Registering Tools 1-12 · RegNewtWorksTool 1-12 · UnregNewtWorksTool 1-13 · GetNewtWorksTools 1-13 · NewtonWorks Word Processor Soup Format 1-14

## os21/02-newtonworks-draw-application-ers.md: Newton OS 2.1 Engineering Documents, Chapter 2: NewtonWorks Draw Application ERS

Overview 2-1 · Feature List 2-2 · Creating Graphical Objects 2-2 · Modifying Graphical Objects 2-3 · Arranging Graphical Objects 2-4 · Setting Text Attributes 2-4 · Setting Paragraph Rulers 2-4 · ClipArt Stamps (bitmaps) 2-5 · Additional Features 2-5 · Gestures 2-5 · Selection 2-5 · Specifying Vertices of Polygons 2-6 · Locking Tools Palette 2-6 · User Interface 2-6 · Tool Bar 2-7 · Arrow Tool 2-7 · Text Tool 2-7 · Line Tool 2-8 · Rectangle Tool 2-8 · Rounded Rectangle Tool 2-8 · Oval Tool 2-8 · Arc Tool 2-8 · Freehand Tool 2-8 · Polygon Tool 2-8 · Stamp Tool 2-9 · Shapes Tool 2-9 · Fill Pattern Palette 2-9 · Pen Pattern Palette 2-10 · Pen Size Palette 2-11 · New Button 2-12 · Edit Button 2-12 · Undo 2-13 · Cut, Copy, Paste, Clear, Duplicate 2-13 · Select All 2-13 · Arrange Button 2-14 · Move Forward, Move Backward 2-14 · Move to Front, Move to Back 2-14 · Align Objects 2-15 · Rotate Right/Left 2-15 · Flip Horizontally, Flip Vertically 2-16 · Group, Ungroup 2-16 · Font Button 2-16 · Tools Button 2-16 · Hide Grid/Show Grid 2-16 · Hide Tools/Show Tools 2-16 · Show Rulers/Hide Rulers 2-16 · Info Button 2-16 · About 2-17 · Help 2-17 · Prefs 2-17 · Developer API 2-17 · Adding and Removing Custom Drawing Tools 2-17 · Drawing Tool Template 2-18 · Developer-Defined Drawing Tool Methods 2-20 · Drawing Methods 2-23 · GetContents 2-23 · SetContents 2-23 · GetCanvas 2-23 · AddShape 2-24 · AddShapeToSelection 2-24 · ClearSelection 2-24 · SelectAll 2-24 · GetSelectedShapes 2-24 · DirtyShape 2-25 · EditGroup 2-25 · EditUnGroup 2-25 · EditCopy 2-25 · EditCut 2-25 · EditPaste 2-25 · EditDelete 2-25 · EditDuplicate 2-25 · EditUndo 2-26 · Draw Patterns 2-26 · Draw Stamps 2-26

## os21/03-word-processing-view-ers.md: Newton OS 2.1 Engineering Documents, Chapter 3: Word Processing View ERS

About protoTXView And the View System 3-1 · Application-defined Methods 3-2 · View Slots 3-3 · Other View Features 3-3 · Terminology 3-4 · Common Parameter Descriptions 3-4 · The Range Frame 3-4 · The Font Specification Frame 3-5 · The Graphics Specification Frame 3-5 · The Ruler Information Frame 3-5 · Tab Frames 3-6 · Initialization 3-6 · SetStore 3-6 · SetGeometry 3-7 · Getting Info 3-8 · GetRangeData 3-8 · GetCountCharacters 3-9 · FindString 3-9 · GetWordRange 3-10 · CharToPoint 3-10 · PointToChar 3-11 · GetLineRange 3-11 · Editing 3-12 · Cut 3-12 · Copy 3-12 · Paste 3-12 · Clear 3-12 · ChangeRangeRuns 3-13 · ChangeRangeRulers 3-13 · Replace 3-14 · ReplaceAll 3-15 · Storage 3-16 · Externalize 3-16 · Internalize 3-16 · IsModified 3-17 · Scrolling 3-17 · Scroll 3-17 · GetScrollValues 3-18 · GetTotalHeight 3-18 · GetTotalWidth 3-18 · GetScrollableRect 3-18 · ViewUpdateScrollersScript 3-19 · Highlighting 3-19 · GetHiliteRange 3-19 · SetHiliteRange 3-19 · GetContinuousRun 3-20 · Ruler User Interface 3-20 · ShowRuler 3-21 · HideRuler 3-21 · IsRulerShown 3-21 · UpdateRulerInfo 3-22 · Pages 3-22 · GetCountPages 3-22 · InsertPageBreak 3-22 · Printing 3-22 · SetDrawOrigin 3-23 · protoTXViewFinder 3-23 · FindString 3-24 · GetCountCharacters 3-24 · GetRangeText 3-25

## os21/04-keyboard-enhancements-ers.md: Newton OS 2.1 Engineering Documents, Chapter 4: Keyboard Enhancements ERS

Terminology 4-2 · User Interface 4-2 · General Usage 4-2 · Text entry and editing 4-3 · Slips, windows, and buttons: 4-3 · Menus 4-5 · The Command-key Combination Pop-up Help Slip 4-6 · System and Built-in App Command Key Assignments 4-8 · Command-key Assignments for The NotePad Application 4-10 · Command-Key Assignments for The Names Application 4-10 · Command-Key Assignments for The Dates Application 4-11 · Command-Key Assignments for The In/Out Box 4-11 · Command-Key Assignments for The Call Log 4-12 · Command-Key Assignments for the BookPlayer 4-12 · Keyboard Reference 4-12 · Keystroke Handling 4-13 · Intercepting Keystrokes Directly 4-14 · IsCommandKeystroke 4-15 · ViewKeyDownScript 4-15 · ViewKeyUpScript 4-16 · ViewKeyRepeatScript 4-17 · Keystroke Event Sequencing 4-17 · Intercepting Grouped Keystrokes 4-19 · ViewKeyStringScript 4-19 · Typing Without a Caret 4-19 · The Caret Stack and Caret Activation 4-20 · Obtaining The State Of a Key 4-21 · IsKeyDown 4-21 · Simulating Keystrokes 4-22 · HandleKeyEvents 4-22 · Command Key Handling 4-22 · The Command-Key Mapping Frame 4-23 · Searching for Key Commands 4-26 · KeyMessage Definition and Invocation 4-28 · Adding, Blocking, and Removing Key Commands 4-28 · AddKeyCommand 4-28 · AddKeyCommands 4-28 · BlockKeyCommand 4-29 · ClearKeyCommands 4-29 · Looking Up KeyCommands 4-30 · SendKeyMessage 4-30 · FindKeyCommand 4-30 · FindKeyCommand 4-31 · CategorizeKeyCommands 4-31 · Displaying the Pop-up Command Key Help Slip 4-31 · Faking a Button Press 4-32 · PressButton 4-32 · Designating the Default Button In a Slip 4-32 · Designating a Slip’s Close Box 4-32 · Default and Close Buttons in Confirm Slips 4-33 · KeyCommands and Popup Menus 4-33 · Compatibility 4-35 · Default Buttons 4-35 · Possible Key-view Compatibility Problem 4-35

## os21/05-newton-os-2-1-grayscale-imaging-ers.md: Newton OS 2.1 Engineering Documents, Chapter 5: Newton OS 2.1 Grayscale Imaging ERS

Overview of Features 5-1 · Terminology 5-2 · Developer API 5-3 · Color definitions in graphic shapes' style frame 5-3 · Dithered Patterns 5-4 · Text shapes 5-5 · Color PICTs and bitmaps 5-5 · Manipulating Bitmap Data 5-6 · GrayShrink 5-7 · Gray Text in clEditView Views 5-7 · Gray viewFormat 5-7 · Utility Functions 5-8 · PackRGB 5-8 · GetRed 5-8 · GetGreen 5-8 · GetBlue 5-8 · GetTone 5-9 · IsEqualTone 5-9 · PtInCPicture 5-9 · Compatibility Information 5-10

## os21/06-newton-os-2-1-graphics-shapes-ers.md: Newton OS 2.1 Engineering Documents, Chapter 6: Newton OS 2.1 Graphics Shapes ERS

Data Structures 6-1 · Modifications to the Style Frame 6-1 · Functions 6-2 · New Functions 6-2 · ConvertDropToShape 6-2 · FindShape 6-3 · GetPointsArrayXY 6-4 · MakeInk 6-4 · MungeShape 6-5 · PictToShape 6-5 · Changed Functions 6-5 · MakeShape now handles bitmaps with masks 6-6 · coordinates 6-6

## os21/07-newton-os-2-1-sound-ers.md: Newton OS 2.1 Engineering Documents, Chapter 7: Newton OS 2.1 Sound ERS

Terminology 7-1 · User Interface 7-2 · Developer Interface 7-2 · Sound Interface in 1.x Systems 7-2 · Sound Interface in 2.0 Systems 7-3 · PlaySoundAtVolume 7-3 · PlaySoundIrregardless 7-3 · PlaySoundIrregardlessAtVolume 7-3 · PlaySoundEffect 7-3 · Clicker 7-4 · Sound Interface for Newton OS 2.1 7-4 · GetSystemVolume 7-4 · SetSystemVolume 7-4 · GetSoundFrame 7-4 · protoSoundChannel 7-5 · Open 7-5 · Close 7-5 · Schedule 7-6 · Start 7-6 · Stop 7-6 · Pause 7-6 · SetVolume 7-7 · GetVolume 7-7 · IsPaused 7-7 · IsActive 7-7 · Sound Frame Format 7-7 · Sound Result Frame Format 7-9 · Sound Manager Error Codes 7-11 · Compatibility Information 7-12 · Sound Input 7-12 · NewtonScript Interface 7-13 · Devices and Channels 7-14 · Input Gain 7-15 · ProtoSoundChannel 7-15 · IsOpen 7-16 · NewRecording 7-17 · NewInputBlock 7-17 · SetInputGain 7-17 · GetInputGain 7-18 · ProtoSoundFrame 7-18 · GetSampleCount 7-18 · GetSampleSize 7-18 · GetSamplingRate 7-19 · GetPlayingTime 7-19 · SetRecordingLength 7-19 · MuLaw Compression 7-19 · Setting Global Sound Preferences 7-20 · Getting and Setting Input Gain 7-20 · Getting or Setting Default Input or Output Devices 7-21 · UserConfiguration Slots 7-21 · Sound Recorder and Player 7-22 · ProtoRecorderEngine 7-23 · ProtoRecorderView 7-23 · SoundPaper 7-24

## os21/08-dial-in-networks-ers.md: Newton OS 2.1 Engineering Documents, Chapter 8: Dial-In Networks ERS

Data Structures 8-2 · Access Frame 8-2 · Network Frame 8-2 · GetAccessNumbers 8-2 · Global Functions 8-3 · RegDialinNetwork 8-3 · UnRegDialinNetwork 8-5 · GetLocalAccessNums 8-5 · GetAllDialinNetworks 8-6 · GetDialinNetwork 8-7

## os21/09-irda-communication-tool-ers.md: Newton OS 2.1 Engineering Documents, Chapter 9: IrDA Communication Tool ERS

Overview 9-1 · Terminology 9-2 · User Interface 9-3 · Using the IrDA Tool 9-4 · IrDA Tool Options 9-8 · Discovery Option 9-8 · Connection Info Option 9-10 · Serial Bit Rate Option 9-11 · Receive Buffers Option 9-12 · Link Disconnect Option 9-12 · Connect User Data Option 9-13 · Getting IrDa Tool Information 9-14 · Slow IR Connect Option 9-17 · IrDA Statistics Option 9-18

## os21/10-emate-300-multi-user-ers.md: Newton OS 2.1 Engineering Documents, Chapter 10: eMate 300 Multi-user ERS

Configuration UI 10-1 · User Login Interface 10-7 · Developer API 10-10 · GetBackupSoupNames 10-10 · MultiUserSwitch 10-10 · GetUserConfig 10-11 · GenSoupName 10-11 · KClassroomAware slot 10-11 · Compatibility Information 10-11

## npr/01-getting-started-reference.md: Newton Programmer's Reference 2.0, Chapter 1: Getting Started Reference

Guide chapters: Chapter 2 (files `npg/02-*`)

View Classes and Protos 1-1 · clView 1-1 · protoApp 1-2 · Functions 1-4 · Application-Defined Functions 1-4

## npr/02-views-reference.md: Newton Programmer's Reference 2.0, Chapter 2: Views Reference

Guide chapters: Chapter 3 (files `npg/03-*`)

Constants 2-1 · View Class Constants 2-2 · viewFlags Constants 2-4 · viewJustify Constants 2-6 · viewFormat Constants 2-11 · viewTransferMode Constants 2-13 · viewEffect Constants 2-14 · Functions and Methods 2-18 · Getting References to Views 2-18 · Displaying, Hiding, and Redrawing Views 2-20 · Dynamically Adding Views 2-27 · Making Modal Views 2-31 · Setting the Bounds of Views 2-34 · Animating Views 2-38 · Dragging a View 2-45 · Dragging and Dropping a Item 2-46 · Scrolling View Contents 2-48 · Working With View Highlighting 2-52 · Creating View Dependencies 2-55 · Synchronizing Views 2-57 · Laying Out Multiple Child Views 2-59 · Miscellaneous View Operations 2-63 · Application–Defined Methods 2-65 · View Warning Messages 2-86

## npr/03-newtapp-reference.md: Newton Programmer's Reference 2.0, Chapter 3: NewtApp Reference

Guide chapters: Chapter 4 (files `npg/04-*`)

Required Code 3-1 · Required InstallScript and RemoveScript Functions 3-1 · General Application Protos 3-2 · newtSoup 3-2 · newtApplication 3-8 · NewtApplication Stationary Methods 3-15 · NewtApplication Filing Methods 3-16 · newtApplication Find Methods 3-18 · newtApplication Delete and Duplicate Methods 3-21 · NewtApplication Status Methods 3-22 · newtInfoButton 3-23 · newtAboutView 3-24 · newtPrefsView 3-25 · newtActionButton 3-26 · newtFilingButton 3-26 · newtAZTabs 3-27 · newtFolderTab 3-28 · newtClockFolderTab 3-28 · newtStatusBarNoClose 3-29 · newtStatusBar 3-30 · newtFloatingBar 3-31 · newtLayout 3-32 · newtRollLayout 3-36 · newtPageLayout 3-37 · newtOverLayout 3-37 · newtRollOverLayout 3-41 · newtEntryView 3-42 · newtFalseEntryView 3-44 · newtRollEntryView 3-45 · newtEntryPageHeader 3-46 · newtEntryRollHeader 3-46 · newtEntryViewActionButton 3-47 · newtEntryViewFilingButton 3-47 · newtInfoBox 3-47 · Slot View Protos 3-49 · newtROTextView 3-51 · newtTextView 3-51 · newtRONumView 3-52 · newtNumView 3-52 · newtROTextDateView 3-53 · newtTextDateView 3-54 · newtROTextTimeView 3-54 · newtTextTimeView 3-55 · newtROTextPhoneView 3-55 · newtTextPhoneView 3-56 · newtROEditView 3-56 · newtEditView 3-57 · newtCheckBox 3-58 · newtStationeryView 3-59 · newtEntryLockedIcon 3-59 · Labelled Input-Line Slot View Protos 3-60 · newtProtoLine 3-63 · newtLabelInputLine 3-65 · newtROLabelInputLine 3-67 · newtROLabelNumInputLine 3-67 · newtLabelNumInputLine 3-68 · newtLabelDateInputLine 3-69 · newtROLabelDateInputLine 3-71 · newtLabelSimpleDateInputLine 3-71 · newtNRLabelDateInputLine 3-72 · newtROLabelTimeInputLine 3-74 · newtNRLabelTimeInputLine 3-74 · newtLabelTimeInputLine 3-75 · newtNRLabelDateNTimeInputLine 3-75 · newtLabelPhoneInputLine 3-76 · newtAreaCodeLine 3-77 · newtAreaCodePhoneLine 3-77 · newtSmartNameView 3-78

## npr/04-stationery-reference.md: Newton Programmer's Reference 2.0, Chapter 4: Stationery Reference

Guide chapters: Chapter 5 (files `npg/05-*`)

Data Structure 4-1 · viewDef Frame 4-1 · Protos 4-3 · newtStationery 4-3 · newtStationeryPopupButton 4-6 · newtNewStationeryButton 4-8 · newtShowStationeryButton 4-9 · newtRollShowStationeryButton 4-11 · newtEntryShowStationeryButton 4-11 · Functions 4-11

## npr/05-pickers-pop-up-views-and-overviews-reference.md: Newton Programmer's Reference 2.0, Chapter 5: Pickers, Pop-up Views, and Overviews Reference

Guide chapters: Chapter 6 (files `npg/06-*`)

Data Structures 5-1 · Name References 5-1 · Column Specifications 5-3 · General Pickers 5-4 · protoPopupButton 5-4 · protoPopInPlace 5-6 · protoLabelPicker 5-8 · protoPicker 5-13 · protoGeneralPopup 5-19 · protoTextList 5-20 · protoTable 5-24 · protoTableDef 5-27 · protoTableEntry 5-29 · Map Pickers 5-30 · protoCountryPicker 5-30 · protoProvincePicker 5-31 · protoStatePicker 5-32 · protoWorldPicker 5-34 · Text Pickers 5-35 · protoTextPicker 5-35 · protoDateTextPicker 5-37 · protoDateDurationTextPicker 5-40 · protoRepeatDateDurationTextPicker 5-43 · protoDateNTimeTextPicker 5-46 · protoTimeTextPicker 5-49 · protoDurationTextPicker 5-51 · protoTimeDeltaTextPicker 5-53 · protoMapTextPicker 5-54 · protoCountryTextPicker 5-56 · protoUSstatesTextPicker 5-56 · protoCitiesTextPicker 5-58 · protoLongLatTextPicker 5-61 · Date, Time, and Location Pop-up Views 5-63 · protoDatePopup 5-63 · protoDatePicker 5-64 · protoDateNTimePopup 5-67 · protoDateIntervalPopup 5-69 · protoMultiDatePopup 5-72 · protoYearPopup 5-73 · protoTimePopup 5-74 · protoAnalogTimePopup 5-76 · protoTimeDeltaPopup 5-78 · protoTimeIntervalPopup 5-79 · Number Pickers 5-81 · protoNumberPicker 5-81 · Picture Picker 5-82 · protoPictIndexer 5-82 · Overview Protos 5-85 · protoOverview 5-85 · protoSoupOverview 5-90 · protoListPicker 5-93 · protoNameRefDataDef 5-97 · protoPeopleDataDef 5-105 · protoPeoplePicker 5-110 · protoPeoplePopup 5-111 · Roll Protos 5-112 · protoRoll 5-112 · protoRollBrowser 5-116 · protoRollItem 5-119 · View Classes 5-121 · Outline View (clOutline) 5-121 · Monthly Calendar View (clMonthView) 5-123 · Pop-up Functions and Methods 5-126 · Name Reference Functions 5-129

## npr/06-controls-reference.md: Newton Programmer's Reference 2.0, Chapter 6: Controls Reference

Guide chapters: Chapter 7 (files `npg/07-*`)

Scroller Protos 6-2 · protoHorizontal2DScroller 6-2 · protoLeftRightScroller 6-5 · protoUpDownScroller 6-5 · protoHorizontalUpDownScroller 6-6 · Button and Box Protos 6-6 · protoTextButton 6-7 · protoPictureButton 6-9 · protoInfoButton 6-10 · protoOrientation 6-13 · protoRadioCluster 6-14 · protoRadioButton 6-16 · protoPictRadioButton 6-18 · protoCloseBox 6-20 · protoLargeCloseBox 6-22 · protoCheckbox 6-24 · protoRCheckbox 6-26 · Selection Tab Protos 6-28 · protoAZTabs 6-28 · protoAZVertTabs 6-29 · Gauges and Slider Protos 6-30 · clGaugeView 6-30 · protoSlider 6-33 · protoGauge 6-35 · protoLabeledBatteryGauge 6-37 · Time Protos 6-38 · protoDigitalClock 6-38 · protoNewSetClock 6-40 · protoSetClock 6-42 · protoAMPMCluster 6-44 · Special View Protos 6-45 · protoDragger 6-45 · protoDragNGo 6-47 · protoDrawer 6-49 · protoFloater 6-49 · protoFloatNGo 6-51 · protoGlance 6-52 · protoStaticText 6-54 · View Appearance Protos 6-55 · protoBorder 6-56 · protoDivider 6-56 · protoTitle 6-58 · Status Bar Protos 6-59 · protoStatus 6-59 · protoStatusBar 6-60

## npr/07-text-and-ink-input-and-display-reference.md: Newton Programmer's Reference 2.0, Chapter 7: Text and Ink Input and Display Reference

Guide chapters: Chapter 8 (files `npg/08-*`)

Text Constants and Data Structures 7-1 · Text Flags 7-2 · Font Constants for Use in Frames 7-3 · Font Family Constants 7-3 · Font Face Constants 7-3 · Font Constants for Packed Font Integer Specifications 7-4 · Built-in Fonts 7-4 · Font Family Constants 7-7 · Specifications 7-7 · Keyboard Constants 7-8 · Keyboard Registration Constants 7-8 · Key Descriptor Constants 7-9 · Keyboard Modifier Keys 7-11 · Line Patterns 7-11 · The Rich String Format 7-12 · Text Views and Protos 7-12 · General Input View (clEditView) 7-12 · Functions and Methods for Edit Views 7-14 · Paragraph View (clParagraphView) 7-15 · Input Line Protos 7-17 · protoInputLine 7-17 · protoRichInputLine 7-19 · protoLabelInputLine 7-19 · protoRichLabelInputLine 7-22 · Text and Ink Display Functions and Methods 7-22 · Functions and Methods for Measuring Text Views 7-23 · Types 7-25 · Font Attribute Functions and Methods 7-26 · Rich String Functions and Methods 7-31 · Functions and Methods for Accessing Ink in Views 7-34 · Keyboards 7-35 · Keyboard View (clKeyboardView) 7-35 · Keyboard Protos 7-37 · protoKeyboard 7-37 · protoKeypad 7-38 · protoKeyboardButton 7-39 · protoSmallKeyboardButton 7-40 · protoAlphaKeyboard 7-40 · protoNumericKeyboard 7-41 · protoPhoneKeyboard 7-41 · protoDateKeyboard 7-41 · Keyboard Functions and Methods 7-42 · Keyboard Registry Functions and Methods 7-44 · Caret Insertion Writing Mode Functions and Methods 7-47 · Insertion Caret Functions and Methods 7-48 · Application-Defined Methods for Keyboards 7-50 · Input Event Functions and Methods 7-51 · Functions and Methods for Hit-Testing 7-51 · Functions and Methods for Handling Insertions 7-52 · The Insert Specification Frame 7-52 · Functions and Methods for Handling Ink Words 7-54 · View 7-56

## npr/08-recognition-system-reference.md: Newton Programmer's Reference 2.0, Chapter 8: Recognition System Reference

Guide chapters: Chapter 9, Chapter 10 (files `npg/09-*, npg/10-*`)

Recognition System Data Structures 8-1 · System-Wide Settings 8-2 · View Flags for Recognition 8-6 · System-Supplied Dictionaries 8-16 · Recognition Configuration Frames 8-17 · System-Supplied recConfig Frames 8-18 · Data Structures Used in recConfig Frames 8-24 · Stroke Bundle Data Structures 8-28 · The Stroke Bundle Frame 8-28 · Functions 8-28 · Stroke, Word, and Gesture Units 8-29 · Point Arrays 8-30 · CorrectInfo Frame 8-30 · WordInfo Frame 8-30 · WordInterp Frame 8-30 · Recognition System Prototypes 8-31 · protoRecToggle 8-31 · protoRecConfig 8-36 · protoCharEdit 8-41 · Application-Defined protoCharEdit View Methods 8-52 · Methods 8-52 · protoCorrectInfo 8-53 · protoWordInfo 8-60 · protoWordInterp 8-63 · Recognition Functions 8-64 · Recognition Configuration Functions 8-65 · Application-Defined Recognition Methods 8-66 · Inker Functions 8-76 · Stroke Unit Functions 8-78 · Stroke Bundle Functions and Methods 8-83 · Deferred Recognition Functions 8-89 · Dictionary Functions 8-91 · User Dictionary Functions and Methods 8-94 · Auto-Add Dictionary Functions and Methods 8-97 · User Configuration Functions 8-98

## npr/09-data-storage-and-retrieval-reference.md: Newton Programmer's Reference 2.0, Chapter 9: Data Storage and Retrieval Reference

Guide chapters: Chapter 11, Chapter 12 (files `npg/11-*, npg/12-*`)

Data Structures 9-1 · Soup Definition Frame 9-2 · Single-Slot Index Specification Frame 9-5 · Multiple-Slot Index Specification Frame 9-6 · Tags Index Specification Frame 9-8 · Query Specification Frame 9-9 · Tags Query Specification Frame 9-13 · Callback Functions for Soup Change Notification 9-14 · Package Reference Information Frame 9-18 · Data Storage Functions and Methods 9-19 · Package Functions and Methods 9-19 · Store Functions and Methods 9-28 · Soup Functions and Methods 9-35 · Soup Change Notification Functions 9-54 · Store Part Functions 9-56 · Methods for Manipulating Tags 9-56 · Query and Cursor Methods 9-60 · Entry Functions 9-65 · Entry Alias Functions 9-72 · VBO Functions and Methods 9-74 · Mock Entry Functions 9-77 · Developer-Defined Entry Handler Methods 9-79

## npr/10-drawing-and-graphics-reference.md: Newton Programmer's Reference 2.0, Chapter 10: Drawing and Graphics Reference

Guide chapters: Chapter 13 (files `npg/13-*`)

Data Structure 10-1 · Style Frame 10-1 · View Classes 10-3 · Shape View (clPolygonView) 10-4 · Picture View (clPictureView) 10-4 · Scaled View (clRemoteView) 10-5 · Graphics and Drawing Protos 10-5 · protoImageView 10-6 · protoThumbnail 10-14 · protoThumbnailFloater 10-18 · Functions and Methods 10-18 · Bitmap Functions 10-19 · Hit-Testing Functions 10-24 · Shape-Creation Functions 10-26 · Shape Operation Functions and Methods 10-33 · Utility Functions 10-40

## npr/11-sound-reference.md: Newton Programmer's Reference 2.0, Chapter 11: Sound Reference

Guide chapters: Chapter 14 (files `npg/14-*`)

Sound Data Structures 11-1 · Sound Frame 11-1 · Sound Result Frame 11-3 · Protos 11-3 · protoSoundChannel 11-3 · Functions and Methods 11-6 · Sound Resources 11-10

## npr/12-filing-reference.md: Newton Programmer's Reference 2.0, Chapter 12: Filing Reference

Guide chapters: Chapter 15 (files `npg/15-*`)

Target Information Frame 12-1 · Filing Protos 12-2 · protoFilingButton 12-2 · protoNewFolderTab 12-4 · protoClockFolderTab 12-7 · System-Supplied Filing Methods 12-11 · Application-Defined Filing Methods 12-16

## npr/13-find-reference.md: Newton Programmer's Reference 2.0, Chapter 13: Find Reference

Guide chapters: Chapter 16 (files `npg/16-*`)

Finder Protos 13-1 · ROM_SoupFinder 13-1 · ROM_CompatibleFinder 13-7 · System Functions and Methods 13-12 · Application-Defined Methods 13-14

## npr/14-system-services-reference.md: Newton Programmer's Reference 2.0, Chapter 14: System Services Reference

Guide chapters: Chapter 17 (files `npg/17-*`)

Undo Reference 14-1 · Idler Reference 14-3 · Alerts and Alarms Reference 14-4 · Alerts and Alarms Proto 14-5 · protoPeriodicAlarmEditor 14-5 · Alerts and Alarm Functions 14-7 · Progress-Reporting Reference 14-12 · Progress-Reporting Proto 14-13 · protoStatusTemplate 14-13 · Progress-Reporting Functions 14-25 · Power Registry Reference 14-31

## npr/15-intelligent-assistant-reference.md: Newton Programmer's Reference 2.0, Chapter 15: Intelligent Assistant Reference

Guide chapters: Chapter 18 (files `npg/18-*`)

Data Structures 15-1 · Task Frame 15-1 · Action Template 15-3 · Target Template 15-7 · Task Template 15-11 · Developer-Supplied Task Template 15-12 · Help Topic Slot 15-12 · Assistant Functions and Methods 15-13 · Developer-Supplied Assistant Functions and Methods 15-14

## npr/16-built-in-applications-and-system-data-reference.md: Newton Programmer's Reference 2.0, Chapter 16: Built-in Applications and System Data Reference

Guide chapters: Chapter 19 (files `npg/19-*`)

Names Reference 16-1 · Names Constants 16-1 · Names Data Structures 16-2 · Names Data Definition Frame 16-2 · Names View Definition Frame 16-3 · Names Protos 16-4 · protoPersonaPopup 16-4 · protoEmporiumPopup 16-5 · Names Functions and Methods 16-5 · Names Soup Format 16-15 · Person Entries 16-15 · Owner Entries 16-18 · Group Entries 16-20 · Company Entries 16-21 · Worksite Entries 16-22 · Dates Reference 16-23 · Dates Variables and Constants 16-24 · Dates Protos 16-26 · protoRepeatPicker 16-27 · protoRepeatView 16-28 · Dates Methods and Functions 16-30 · Dates Soup Formats 16-56 · Meeting Frames 16-57 · Notes Frames 16-62 · Dates Error Codes 16-63 · To Do List Reference 16-69 · To Do List Methods 16-69 · To Do List Soup Format 16-77 · Time Zones Reference 16-78 · Time Zones Functions and Methods 16-79 · Notes Reference 16-81 · Notes Methods 16-81 · Notes Soup Format 16-82 · Icons and the Extras Drawer Reference 16-85 · Extras Drawer Data Constants 16-85 · Extras Drawer Data Structure 16-85 · The Soupervisor Frame 16-86 · Extras Drawer Methods 16-88 · Fax Soup Entries Reference 16-94 · Body Slot of Fax Soup Entries 16-94 · Prefs and Formulas Rolls Reference 16-96 · Proto 16-96 · protoPrefsRollItem 16-96 · Prefs and Formulas Functions 16-96 · Auxiliary Button Reference 16-99 · Auxiliary Buttons Functions and Methods 16-99 · System Data Reference 16-101 · User Configuration Variables 16-101 · System Data and Utility Functions 16-107

## npr/17-localizing-newton-applications-reference.md: Newton Programmer's Reference 2.0, Chapter 17: Localizing Newton Applications Reference

Guide chapters: Chapter 20 (files `npg/20-*`)

Constants and Data Structures 17-1 · Contents of a Locale Bundle 17-1 · String Slots 17-2 · Other Slots in Locale Bundles 17-10 · Date and Time Format Specifications 17-11 · System-Defined Format Specifications 17-11 · Constants to Create Your Own Specification 17-13 · Localization Function Reference 17-16 · Compile-Time Functions 17-16 · Locale Functions 17-18 · Date and Time Functions 17-20 · System Clock Functions 17-20 · Formatted Date/Time Functions 17-22 · Date Frame Functions 17-27 · Utility Functions 17-28

## npr/18-routing-interface-reference.md: Newton Programmer's Reference 2.0, Chapter 18: Routing Interface Reference

Guide chapters: Chapter 21 (files `npg/21-*`)

Data Structures 18-1 · Item Frame 18-1 · RouteScripts Array 18-6 · Protos 18-7 · protoActionButton 18-7 · protoPrinterChooserButton 18-8 · Routing Format Protos 18-9 · Functions and Methods 18-19 · Send-Related Functions and Methods 18-19 · Cursor-Related Functions 18-24 · Utility Functions and Methods 18-26 · Application-Defined Methods 18-32

## npr/19-transport-interface-reference.md: Newton Programmer's Reference 2.0, Chapter 19: Transport Interface Reference

Guide chapters: Chapter 22 (files `npg/22-*`)

Constants 19-1 · Icon Constants 19-1 · Protos 19-2 · protoTransport 19-2 · protoTransportHeader 19-37 · protoFullRouteSlip 19-38 · protoAddressPicker 19-43 · protoTransportPrefs 19-44 · Functions and Methods 19-48 · Utility Functions 19-48

## npr/20-endpoint-interface-reference.md: Newton Programmer's Reference 2.0, Chapter 20: Endpoint Interface Reference

Guide chapters: Chapter 23 (files `npg/23-*`)

Constants and Symbols 20-1 · Data Form Symbols 20-1 · Data Type Symbols 20-2 · Option Opcode Constants 20-3 · Endpoint Error Code Constants 20-4 · Option Error Code Constants 20-5 · Endpoint State Constants 20-6 · Other Endpoint Constants 20-6 · Data Structures 20-7 · Endpoint Option Frame 20-7 · Callback Spec Frame 20-9 · Output Spec Frame 20-10 · Input Spec Frame 20-11 · Input Spec Target Frame 20-15 · Input Spec Termination Frame 20-16 · Input Spec Filter Frame 20-17 · Protos 20-18 · protoBasicEndpoint 20-18 · protoStreamingEndpoint 20-29 · Functions and Methods 20-32 · Utility Functions 20-32

## npr/21-built-in-communications-tools-reference.md: Newton Programmer's Reference 2.0, Chapter 21: Built-in Communications Tools Reference

Guide chapters: Chapter 24 (files `npg/24-*`)

Options for the Standard Asynchronous Serial Tool 21-2 · Serial Chip Location Option 21-4 · Serial Chip Specification Option 21-6 · Serial Circuit Control Option 21-10 · Serial Buffer Size Option 21-13 · Serial Configuration Option 21-14 · Serial Data Rate Option 21-17 · Serial Flow Control Options 21-18 · Serial Send Break Option 21-20 · Serial Discard Data Option 21-20 · Serial Event Configuration Option 21-21 · Serial Bytes Available Option 21-24 · Serial Statistics Option 21-24 · Serial External Clock Divide Option 21-26 · Options for the Serial Tool with MNP Compression 21-27 · Serial MNP Data Rate Option 21-28 · Options for the Framed Asynchronous Serial Tool 21-29 · Serial Framing Configuration Option 21-29 · Serial Framing Statistics Option 21-31 · Options for the Modem Tool 21-31 · Modem Address Option 21-33 · Modem Preferences Option 21-34 · Modem Profile Option 21-38 · Modem Error Control Type Option 21-45 · Modem Dialing Option 21-47 · Modem Connection Type Option 21-51 · Modem Connection Speed Option 21-53 · Modem Fax Capabilities Option 21-53 · Modem Fax Enabled Capabilities Option 21-56 · Modem Voice Support Option 21-58 · MNP Speed Negotiation Option 21-59 · MNP Compression Option 21-61 · MNP Data Statistics Option 21-62 · Options for the Infrared Tool 21-65 · Infrared Connection Option 21-66 · Infrared Protocol Type Option 21-67 · Infrared Statistics Option 21-69 · Options for the AppleTalk Tool 21-71 · AppleTalk Address Option 21-72 · AppleTalk Buffer Size Option 21-73 · AppleTalk Bytes Available Option 21-74 · AppleTalk Tool Type Option 21-75 · AppleTalk Endpoint Name Option 21-76 · AppleTalk Functions 21-76 · AppleTalk Driver Functions 21-77 · Functions for Obtaining AppleTalk Zone Information 21-78 · NetChooser Methods 21-81 · Options for Resource Arbitration 21-82 · Passive Claim Option 21-83 · Passive State Option 21-84

## npr/22-modem-setup-service-reference.md: Newton Programmer's Reference 2.0, Chapter 22: Modem Setup Service Reference

Guide chapters: Chapter 25 (files `npg/25-*`)

Modem Setup General Information Constants 22-2 · Modem Setup Preference Constants 22-3 · Modem Setup Profile Constants 22-4 · The No Error Control Configuration String 22-7 · The Error Control Configuration String 22-8 · The Error Control with Fallback Configuration String 22-9 · The Direct Connect Configuration String 22-9 · Fax Profile Constants 22-10

## npr/23-utility-functions-reference.md: Newton Programmer's Reference 2.0, Chapter 23: Utility Functions Reference

Guide chapters: Chapter 26 (files `npg/26-*`)

Object System Functions 23-2 · String Functions 23-13 · Bitwise Functions 23-29 · Array Functions 23-31 · Sorted Array Functions 23-43 · Integer Math Functions 23-53 · Floating Point Math Functions 23-56 · Managing the Floating Point Environment 23-73 · Financial Functions 23-77 · Exception Functions 23-80 · Message-Sending Functions 23-83 · Deferred Message Sending Functions 23-87 · Data Extraction Functions 23-92 · Data Stuffing Functions 23-96 · Getting and Setting Global Variables and Functions 23-101 · Debugging Functions 23-104 · Miscellaneous Functions 23-109

## npr/appendix-a-error-codes.md: Newton Programmer's Reference 2.0, Appendix A: Error Codes

System Exceptions A-1 · System Errors A-2 · Common Errors A-2 · Application Errors A-2 · I/O Box Errors A-3 · View System Errors A-3 · State Machine Errors A-4 · Operating System Errors A-4 · Stack Errors A-7 · Package Errors A-8 · Newton Hardware Errors A-8 · PCMCIA Card Errors A-8 · Flash Card Errors A-10 · Card Store Errors A-10 · DMA Errors A-11 · Heap Errors A-12 · Communications Errors A-12 · Generic AppleTalk Errors A-12 · LAP Protocol Errors A-13 · DDP Protocol Errors A-13 · NBP Protocol Errors A-14 · AEP Protocol Errors A-15 · RTMP Protocol Errors A-15 · ATP Protocol Errors A-15 · PAP Protocol Errors A-16 · ZIP Protocol Errors A-17 · ADSP Protocol Errors A-17 · Utility Class Errors A-17 · Communications Tool Errors A-18 · Serial Tool Errors A-19 · MNP Tool Errors A-20 · FAX Tool Errors A-20 · Modem Tool Errors A-21 · Communications Manager Errors A-21 · Docker Errors A-22 · Docker Import and Export Errors A-24 · Docker Disk Errors A-24 · Docker Desktop DIL Errors A-25 · System Services Errors A-25 · Sound Errors A-25 · Compression Errors A-26 · Memory Errors A-27 · Communications Transport Errors A-28 · Sharp IR Errors A-28 · Online Service Errors A-29 · Printing Errors A-29 · Newton Connection Errors A-30 · NewtonScript Environment Errors A-30 · Store and Soup Errors A-30 · Object System Errors A-32 · Bad Type Errors A-33 · Compiler Errors A-34 · Interpreter Errors A-35 · Communications Endpoint Errors A-35 · Device Driver Errors A-37 · Tablet Driver Errors A-37 · Battery Driver Errors A-37 · Other Services Errors A-38 · Alien Store Errors A-38

## formats/01-newton-package-specification.md: Newton Formats 1.1, Chapter 1: Newton Package Specification

Introduction · The Package-Loading Process · Package Container Format · Package Directory · Part entries · Relocation information · Part Data · NewtonScript Object Parts · Refs · Object header · Frame maps · Symbol hash function · Part layout · Magic pointers

## formats/02-newtonscript-bytecode-interpreter-specification.md: Newton Formats 1.1, Chapter 2: NewtonScript Bytecode Interpreter Specification

Function objects · Locals frame · Function frame · Virtual machine specification · Exceptions thrown by the interpreter · Function call and message send · Inheritance · Proto/lexical/full lookup · Assignment · Exception handling · Structure of instructions · Simple instructions · Parameterized instructions · Primitive functions · Iterators · Bytecodes by encoding/name · Primitive functions by index/name

## formats/03-newton-load-package-protocol.md: Newton Formats 1.1, Chapter 3: Newton Load Package Protocol

Protocol Overview · Loading a Package · kDRequestToDock · kDNewtonName · kDInitiateDocking · kDSetTimeout · kDLoadPackage · kDDisconnect · kDResult

## formats/04-newton-streamed-object-format.md: Newton Formats 1.1, Chapter 4: Newton Streamed Object Format

Streamed Object Format · Encoding table · Immediate Objects · Binary Object Data · Special Case Types · Example of Newton Streamed Object Format

