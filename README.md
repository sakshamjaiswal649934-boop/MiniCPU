# MiniCPU Lab

A small digital logic simulator written in Java. It shows how simple logic gates can be joined to do calculations.

## Features
- Logic gates: AND, OR, NOT, XOR
- 4-bit adder made from full adders
- ALU that can ADD, SUB, AND and OR
- Counter and traffic light state machine
- Truth table made using recursion
- Reads operations from `input.txt` and reports wrong lines

## How to run
    javac *.java
    java Main
    java Test

## Files
| File | What it does |
|---|---|
| Gates.java | Basic logic gates |
| Adder.java | Full adder and 4-bit adder |
| ALU.java | Calculator operations |
| Counter.java | Counts on each tick |
| TrafficLight.java | Changes light colours in order |
| TruthTable.java | Prints the full adder truth table |
| Main.java | Runs the program |
| Test.java | Checks every pair of numbers from 0 to 15 |

## Note
Numbers are 4-bit (0 to 15), so large results wrap around. For example, 9 + 9 gives 2.

## What I learned
- How logic gates join to make an adder
- How subtraction works using two's complement
- How recursion tries every combination of inputs