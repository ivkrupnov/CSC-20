# Develop a Java application for Two-Dimensional Array Operations and Matrix Processing

[Main11.java](src/Main11.java) prints the input arrays and the results of all five operations in the [assignment](../../17%20-%20Programming%20Examples/Assignment.pdf).

| Operation | Input | Result |
| --- | --- | --- |
| [Addition](src/MatrixAddition1.java) | Two 5 × 5 matrices | 5 × 5 sums |
| [Subtraction](src/MatrixSubtraction1.java) | Two 5 × 5 matrices | 5 × 5 differences |
| [Cell-by-cell multiplication](src/CellMultiplication1.java) | Two 3 × 3 matrices | 3 × 3 products of matching cells |
| [Matrix multiplication](src/MatrixMultiplication1.java) | 3 × 4 and 4 × 5 matrices | 3 × 5 row-by-column products |
| [Convolution](src/Convolution1.java) | A 5 × 5 matrix and a 3 × 3 filter | 3 × 3 filtered values |

The filter sums the middle row of each 3 × 3 window. The first window gives `6 + 7 + 8 = 21`. Moving one column to the right gives `7 + 8 + 9 = 24`.

<!-- vscode-run:start -->
## Run

Open the **CSC-20** folder in VS Code, open `src/Main11.java`, and click **Run** above `main`. Or in the terminal, from the CSC-20 folder:

```sh
cd "Mamoun-Phillips/18 - Week 16 - Final Week/MatrixProcessingExample1"
javac -d out src/*.java
java -cp out Main11
```
<!-- vscode-run:end -->
