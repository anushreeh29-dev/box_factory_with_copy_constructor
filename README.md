# Box Factory with Copy Constructor (Statement 19)

## Student
| Name | USN | GitHub username |
|---|---|---|
| ANUSHREE S HIREMATH | 2BL25CS020 | anushreeh29-dev |

## Problem statement
Create boxes with default dimensions, given dimensions, or as a copy of another box. Find volumes, return the bigger of two boxes and reject non-positive dimensions.

## OOP concepts
| Concept | File / class |
|---|---|
| Encapsulation | src/Box.java |
| Constructor overloading, copy constructor, this | src/Box.java |
| Object as parameter and return value | Box.bigger() |
| Exception handling | Box.java, Main.java |

## Compile and run
    javac -d out src/*.java
    java -cp out Main

## Sample input and output
Input: none

```
Default: 1.0 x 1.0 x 1.0 (volume 1.0)
Parameterized: 2.0 x 3.0 x 4.0 (volume 24.0)
Copy: 2.0 x 3.0 x 4.0 (volume 24.0)
Separate object? true
Bigger of a and b: 2.0 x 3.0 x 4.0 (volume 24.0)
Error: Dimensions must be positive
```
