# STI COLLEGE ID (BUT A CLI)
It is a java console application that interactively collects student records and renders it as a formatted ASCII-art STI college student ID card directly in your terminal.

## Features

- **Interactive CLI Prompts:** This is a STEP-by-STEP console prompts with ANSI screen clearing for a clean interface.
- **Input Validation:** Built-in `try-catch` and range checks to handle invalid numbers, commas, and out-of-range values and etc..,
- **Automated Calculations:**
  - Computes remaining curriculum units eg:(`Total Units - Completed Units`).
  - Evaluates academic standing based on GWA like (`President's Lister`, `Dean's Lister`, `Regular Standing`, or `Academic Probation`).
- **ASCII ID Card Renderer:** Displays a structured terminal ID card using Java text blocks and string formatting.

## Java Concepts Demonstrated

- **Primitive Data Types & Variables:** `boolean`, `char`, `byte`, `short`, `int`, `long`, `float`, `double`
- **String Methdos** `.trim()`, `.toUpperCase()`, `.charAt()`, `.isEmpty()`, `.replace()`, `.formatted()`
- **Control Flow & Selection:** `if-else-if` ladders, ternary operators, and `switch` expressions
- **Repetition & Branching:** `while` and `for` loops with `break` statements
- **Arrays:** Storing and iterating available degree programs (`BSIT`, `BSCS`, `BSCpE`, `BMMA`)
- **Packages:** Modular separation between input logic (`Peta`) and ID card display (`idsys.Id`)

## Project Structure

```text
src/
├── App.java
└── idsys/
    └── Id.java