# Box Factory with Copy Constructor (Statement 19)

A Java program that creates boxes in three ways, calculates their volumes and finds the bigger one.

## Student
| Name | USN | GitHub username |
|---|---|---|
| Anushree S. Hiremath | 2BL25CS020 | anushreeh29-dev |

## Problem statement
Create boxes with default dimensions, given dimensions, or as a copy of another box. Find volumes, return the bigger of two boxes and reject non-positive dimensions.

## Features
- Three overloaded constructors: default, parameterized and copy
- Volume calculation
- Comparison of two boxes
- Error message for zero or negative dimensions

## Project structure
    src/       Box.java, Main.java
    output/    output.txt
    report/    project report (PDF)

## Class design
| Member of Box | Purpose |
|---|---|
| length, width, height | Private dimensions |
| Box() | Creates a 1 x 1 x 1 box |
| Box(length, width, height) | Creates a box of the given size |
| Box(Box other) | Copies another box |
| volume() | Returns the volume |
| bigger(Box other) | Returns the box with the larger volume |
| toString() | Formats the box for printing |

## OOP concepts
| Concept | File / class |
|---|---|
| Encapsulation | src/Box.java |
| Constructor overloading, copy constructor, this | src/Box.java |
| Object as parameter and return value | Box.bigger() |
| Method overriding | Box.toString() |
| Exception handling | Box.java, Main.java |

## Compile and run
    javac -d out src/*.java
    java -cp out Main

## Sample input and output
No keyboard input. The values are set in Main.java.

```
Default: 1.0 x 1.0 x 1.0 (volume 1.0)
Parameterized: 2.0 x 3.0 x 4.0 (volume 24.0)
Copy: 2.0 x 3.0 x 4.0 (volume 24.0)
Separate object? true
Bigger of a and b: 2.0 x 3.0 x 4.0 (volume 24.0)
Error: Dimensions must be positive
```

## Possible extension
Read dimensions from the user and find the biggest box in an array.

## Acknowledgement
Claude (AI assistant by Anthropic) was used for help with the code, report and GitHub steps.

## How it works
The default and copy constructors use `this(...)` to call the parameterized constructor, so the size check is written only once. A copied box has the same values but is a separate object. `bigger()` compares the two volumes and returns the current box if they are equal.
