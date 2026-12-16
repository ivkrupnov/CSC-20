# Develop a Java application for Two-Dimensional Array Operations and Matrix Processing

[Main.java](src/Main.java) prints the input arrays and the results of all five operations in the [assignment](../../17%20-%20Programming%20Examples/Assignment.pdf).

| Operation | Input | Result |
| --- | --- | --- |
| [Addition](src/MatrixAddition.java) | Two 5 × 5 matrices | 5 × 5 sums |
| [Subtraction](src/MatrixSubtraction.java) | Two 5 × 5 matrices | 5 × 5 differences |
| [Cell-by-cell multiplication](src/CellMultiplication.java) | Two 3 × 3 matrices | 3 × 3 products of matching cells |
| [Matrix multiplication](src/MatrixMultiplication.java) | 3 × 4 and 4 × 5 matrices | 3 × 5 row-by-column products |
| [Convolution](src/Convolution.java) | A 5 × 5 matrix and a 3 × 3 filter | 3 × 3 filtered values |

Run these commands from the `MatrixProcessingExample1` folder with a JDK installed.

```sh
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

The filter sums the middle row of each 3 × 3 window. The first window gives `6 + 7 + 8 = 21`. Moving one column to the right gives `7 + 8 + 9 = 24`.

<!-- vscode-run:start -->
## Run in VS Code

1. One-time setup: install a JDK (17 or newer) and the **Extension Pack for Java** extension. See the [VS Code guide](../../VSCODE_GUIDE.md).
2. Choose **File > Open Folder...** and open this folder, `MatrixProcessingExample1`. Open only this folder, not the folder above it.
3. Open `src/Main.java` and click **Run** above `public static void main` (or press **F5**).
4. The output appears in the **TERMINAL** panel (or the **DEBUG CONSOLE**). No input is needed.

**Terminal** (in VS Code: **Terminal > New Terminal**, which opens in this folder):

```sh
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out Main
```

The compiled `.class` files go into `out/`, which git ignores.
<!-- vscode-run:end -->
