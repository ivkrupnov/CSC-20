# Linear Search in a 3D Array

This Java program reads a target integer and searches a sample 3D array with three nested loops. It prints the zero-based layer, row, and column of the first match or reports that the number is absent.

<!-- vscode-run:start -->
## Run in VS Code

1. One-time setup: install a JDK (17 or newer) and the **Extension Pack for Java** extension. See the [VS Code guide](../../VSCODE_GUIDE.md).
2. Choose **File > Open Folder...** and open this folder, `LinearSearch3D - 3D Array Linear Search`. Open only this folder, not the folder above it.
3. Open `src/LinearSearch3D/LinearSearch.java` and click **Run** above `public static void main` (or press **F5**).
4. The program waits for you to type: click in the **TERMINAL** panel, type your input, and press Enter.

**Terminal** (in VS Code: **Terminal > New Terminal**, which opens in this folder):

```sh
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out LinearSearch3D.LinearSearch
```

The compiled `.class` files go into `out/`, which git ignores.
<!-- vscode-run:end -->
