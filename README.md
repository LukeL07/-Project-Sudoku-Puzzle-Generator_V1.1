# AP CSA Sudoku Generator

**Student Name: Chen Lin**

## Project Description:
This is a Java program that generates a correctly solved 9x9 Sudoku puzzle. Every time the program runs, it creates a unique board using algorithmic logic rather than a hard-coded solution.

## How to Run the Program:
1) Ensure you have Java installed on your computer.
2) Open your terminal or command prompt.
3) Compile the program by typing: "javac Sudoku.java".
4) Run the program by typing: "java Sudoku".

## How the Board is Generated:
The program generates the board by first randomizing a base row of numbers 1 through 9 using the built-in Java randomizer. By shifting the starting index of the base row and using modulo arithmetic "% 9", the program ensures that the puzzle follows all Sudoku rules (rows, columns, and 3x3 subgrids).

## Files Included in this Repository:
- DesignDocument.pdf: The document outlining the data structures, algorithm design, and testing plan.
- README.md: This file provides an overview and run instructions of this project.
- Sudoku.java: The main Java source code containing the generator and formatting logics.
