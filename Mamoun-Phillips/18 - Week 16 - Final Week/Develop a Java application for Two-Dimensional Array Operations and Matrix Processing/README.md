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

<!-- vscode-run:start -->
## Run in VS Code

1. One-time setup: install a JDK (17 or newer) and the **Extension Pack for Java** extension. See the [VS Code guide](../../VSCODE_GUIDE.md).
2. Choose **File > Open Folder...** and open this folder, `Develop a Java application for Two-Dimensional Array Operations and Matrix Processing`. Open only this folder, not the folder above it.
3. Open one of the start files below and click **Run** above `public static void main` (or press **F5**).

| Start file | Class | What happens |
| --- | --- | --- |
| `src/Main.java` | `Main` | Prints the five handout examples (add `--menu` for the console menu, `--gui` for the window) |
| `src/MatrixGUI.java` | `MatrixGUI` | Opens a window |

To run with arguments, open **Run and Debug** (Ctrl/Cmd+Shift+D), pick **Main --menu** (console menu) or **Main --gui** (Swing calculator) in the drop-down, and press the green arrow. **MatrixProcessingTest** runs the tests. These launch configurations are in `.vscode/launch.json`.

**Terminal** (in VS Code: **Terminal > New Terminal**, which opens in this folder):

```sh
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out Main
java -cp out MatrixGUI
javac -encoding UTF-8 -cp out -d out test/*.java
java -cp out MatrixProcessingTest
```

The compiled `.class` files go into `out/`, which git ignores.
<!-- vscode-run:end -->
