# Trace code Example

What does [Main.java](src/Main.java) print? Trace `recurse(5)` and `recurse(3)` with `?0>` between them. Each call prints the odd number or `++` for an even number, then calls itself with one less. At `x <= 1`, it prints `***` and returns.

## Output

```text
5++3++***?0>3++***
```

<!-- vscode-run:start -->
## Run in VS Code

1. One-time setup: install a JDK (17 or newer) and the **Extension Pack for Java** extension. See the [VS Code guide](../../VSCODE_GUIDE.md).
2. Choose **File > Open Folder...** and open this folder, `Trace code Example`. Open only this folder, not the folder above it.
3. Open `src/Main.java` and click **Run** above `public static void main` (or press **F5**).
4. The output appears in the **TERMINAL** panel (or the **DEBUG CONSOLE**). No input is needed.

**Terminal** (in VS Code: **Terminal > New Terminal**, which opens in this folder):

```sh
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out Main
```

The compiled `.class` files go into `out/`, which git ignores.
<!-- vscode-run:end -->
