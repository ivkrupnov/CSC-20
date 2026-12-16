# Iteration Example 2- GUI-2

This version lacks `TreeData.getTree()`. Use the preceding GUI to run the example.

<!-- vscode-run:start -->
## Run in VS Code

1. One-time setup: install a JDK (17 or newer) and the **Extension Pack for Java** extension. See the [VS Code guide](../../VSCODE_GUIDE.md).
2. Choose **File > Open Folder...** and open this folder, `Iteration Example 2- GUI-2`. Open only this folder, not the folder above it.
3. Open `src/Main.java` and click **Run** above `public static void main` (or press **F5**).
4. A window opens. Close the window to stop the program.

> **This version does not compile as supplied.** `TreeData.java` here has a public `tree` field but no `getTree()` method. To run it, change `TreeData.getTree()` to `TreeData.tree` in `src/BinaryTreeGUI.java`, or run the `Iteration Example 2- GUI` folder instead.

**Terminal** (in VS Code: **Terminal > New Terminal**, which opens in this folder):

```sh
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out Main
```

The compiled `.class` files go into `out/`, which git ignores.
<!-- vscode-run:end -->
