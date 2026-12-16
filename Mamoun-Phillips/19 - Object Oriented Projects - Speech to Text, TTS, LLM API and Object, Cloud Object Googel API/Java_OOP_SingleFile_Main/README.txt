Java OOP Example - All classes in one file

Files:
- Main.java: contains Student, Teacher, CourseSection, and Main.

Compile:
    javac Main.java

Run:
    java Main

Note: Main is the only public class, so the file is named Main.java.

<!-- vscode-run:start -->
## Run in VS Code

1. One-time setup: install a JDK (17 or newer) and the **Extension Pack for Java** extension. See the [VS Code guide](../../VSCODE_GUIDE.md).
2. Choose **File > Open Folder...** and open this folder, `Java_OOP_SingleFile_Main`. Open only this folder, not the folder above it.
3. Open `Main.java` and click **Run** above `public static void main` (or press **F5**).
4. The output appears in the **TERMINAL** panel (or the **DEBUG CONSOLE**). No input is needed.

**Terminal** (in VS Code: **Terminal > New Terminal**, which opens in this folder):

```sh
javac -encoding UTF-8 -d out *.java
java -cp out Main
```

The compiled `.class` files go into `out/`, which git ignores.
<!-- vscode-run:end -->
