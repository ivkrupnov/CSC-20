# Java Local Function Example

This example uses a local Java method only; it does not make HTTP requests.

Compile and run:
```bash
javac LocalFunctionExample.java
java LocalFunctionExample
```

<!-- vscode-run:start -->
## Run in VS Code

1. One-time setup: install a JDK (17 or newer) and the **Extension Pack for Java** extension. See the [VS Code guide](../../VSCODE_GUIDE.md).
2. Choose **File > Open Folder...** and open this folder, `Java_Local_Function`. Open only this folder, not the folder above it.
3. Open `LocalFunctionExample.java` and click **Run** above `public static void main` (or press **F5**).
4. The output appears in the **TERMINAL** panel (or the **DEBUG CONSOLE**). No input is needed.

**Terminal** (in VS Code: **Terminal > New Terminal**, which opens in this folder):

```sh
javac -encoding UTF-8 -d out *.java
java -cp out LocalFunctionExample
```

The compiled `.class` files go into `out/`, which git ignores.
<!-- vscode-run:end -->
