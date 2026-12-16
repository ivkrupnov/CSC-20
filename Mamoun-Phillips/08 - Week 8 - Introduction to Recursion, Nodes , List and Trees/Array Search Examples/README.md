# Array Search Examples

Search one-, two-, and three-dimensional arrays.

<!-- vscode-run:start -->
## Run in VS Code

1. One-time setup: install a JDK (17 or newer) and the **Extension Pack for Java** extension. See the [VS Code guide](../../VSCODE_GUIDE.md).
2. Choose **File > Open Folder...** and open this folder, `Array Search Examples`. Open only this folder, not the folder above it.
3. Open one of the start files below and click **Run** above `public static void main` (or press **F5**).

| Start file | Class | What happens |
| --- | --- | --- |
| `src/SearchOneDimArrayExample1.java` | `SearchOneDimArrayExample1` | Reads keyboard input in the terminal |
| `src/SearchThreeDimArray.java` | `SearchThreeDimArray` | Reads keyboard input in the terminal |
| `src/SearchTwoDimArray.java` | `SearchTwoDimArray` | Reads keyboard input in the terminal |

**Terminal** (in VS Code: **Terminal > New Terminal**, which opens in this folder):

```sh
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out SearchOneDimArrayExample1
java -cp out SearchThreeDimArray
java -cp out SearchTwoDimArray
```

The compiled `.class` files go into `out/`, which git ignores.
<!-- vscode-run:end -->
