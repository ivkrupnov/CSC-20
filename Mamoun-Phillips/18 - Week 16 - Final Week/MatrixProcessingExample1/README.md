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
