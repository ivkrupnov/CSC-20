# Lab 05 - Array-Based Integer Stack

This lab implements StackInt, a fixed-capacity stack that stores integers in an array. The test program pushes values, peeks at and pops the top value, and checks the stack size and empty state.

<!-- vscode-run:start -->
## Run in VS Code

1. One-time setup: install a JDK (17 or newer) and the **Extension Pack for Java** extension. See the [VS Code guide](../../VSCODE_GUIDE.md).
2. Choose **File > Open Folder...** and open this folder, `Lab05 - Array-Based Integer Stack`. Open only this folder, not the folder above it.
3. Open `src/Main/Lab05.java` and click **Run** above `public static void main` (or press **F5**).
4. The output appears in the **TERMINAL** panel (or the **DEBUG CONSOLE**). No input is needed.

**Terminal** (in VS Code: **Terminal > New Terminal**, which opens in this folder):

```sh
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out Main.Lab05
```

The compiled `.class` files go into `out/`, which git ignores.
<!-- vscode-run:end -->
