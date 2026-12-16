# Develop a Java application for Two-Dimensional Array Operations and Matrix Processing

This program prints both inputs and the result for each of the five examples in the [assignment](Assignment.pdf). It uses nested loops over integer arrays and leaves the inputs unchanged.

## Modes

- `Main10` with no arguments prints the five handout examples.
- `Main10 --gui` opens the Swing calculator. Choose an operation, edit the inputs, and click **Calculate**. **Reset example** restores the sample values.
- `Main10 --menu` uses the console. Enter one row per line with spaces between integers. A blank line ends a matrix. Press Enter at the first row to use the example.

## How the operations work

[MatrixProcessing.java](src/MatrixProcessing.java) adds, subtracts, or multiplies matching cells in two equally sized matrices. Standard matrix multiplication pairs each row of A with each column of B. In the example, a 3 × 4 matrix times a 4 × 5 matrix gives a 3 × 5 result.

Convolution slides the filter one cell at a time, in the orientation shown in the handout, with no padding. The 3 × 3 filter selects the middle row of each window. Its first result is 6 + 7 + 8 = 21. The interactive modes also include a sharpening filter.

## Tests

[MatrixProcessingTest.java](test/MatrixProcessingTest.java) checks the example results, custom inputs, and error handling (commands below).

<!-- vscode-run:start -->
## Run

Open the **CSC-20** folder in VS Code, open one of `src/Main10.java`, `src/MatrixGUI.java`, and click **Run** above `main`. Or in the terminal, from the CSC-20 folder:

```sh
cd "Mamoun-Phillips/18 - Week 16 - Final Week/Develop a Java application for Two-Dimensional Array Operations and Matrix Processing"
javac -d out src/*.java
java -cp out Main10
java -cp out Main10 --menu
java -cp out Main10 --gui
java -cp out MatrixGUI
```

Tests:

```sh
javac -d out src/*.java test/*.java
java -cp out MatrixProcessingTest
```

In **Run and Debug** (Ctrl/Cmd+Shift+D) you can also pick **Week 16 Main10 --menu**, **Week 16 Main10 --gui** or **Week 16 MatrixProcessingTest**.
<!-- vscode-run:end -->
