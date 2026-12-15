# Develop a Java application for Two-Dimensional Array Operations and Matrix Processing

This program prints both inputs and the result for each of the five examples in the [assignment](Assignment.pdf). It uses nested loops over integer arrays and leaves the inputs unchanged.

## Run the program

From this folder, use JDK 11 or newer.

```sh
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

- Run `java -cp out Main --gui` to open the Swing calculator. Choose an operation, edit the inputs, and click **Calculate**. **Reset example** restores the sample values.
- Run `java -cp out Main --menu` to use the console. Enter one row per line with spaces between integers. A blank line ends a matrix. Press Enter at the first row to use the example.

## How the operations work

[MatrixProcessing.java](src/MatrixProcessing.java) adds, subtracts, or multiplies matching cells in two equally sized matrices. Standard matrix multiplication pairs each row of A with each column of B. In the example, a 3 × 4 matrix times a 4 × 5 matrix gives a 3 × 5 result.

Convolution slides the filter one cell at a time, in the orientation shown in the handout, with no padding. The 3 × 3 filter selects the middle row of each window. Its first result is 6 + 7 + 8 = 21. The interactive modes also include a sharpening filter.

## Run the tests

After compiling the program, run the following commands to check the example results, custom inputs, and error handling.

```sh
javac -encoding UTF-8 -cp out -d out test/MatrixProcessingTest.java
java -cp out MatrixProcessingTest
```
