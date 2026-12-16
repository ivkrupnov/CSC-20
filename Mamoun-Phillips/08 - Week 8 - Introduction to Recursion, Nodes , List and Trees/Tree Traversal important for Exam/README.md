# Tree Traversal important for Exam

This [Week 8 assignment](https://github.com/ivkrupnov/CSC20-Tree-Traversal) shows how the order of visits changes when you traverse the same binary search tree three ways.

## Files

- `src/Main/TreeTraversalExample.java` builds a BST from the keys `8, 3, 10, 1, 6` and prints the in-order (LNR), pre-order (NLR) and post-order (LRN) traversals to the console.
- `src/Main/TreeTraversalGUI.java` is a Swing visualizer. It draws the tree, lets you insert numbers, and animates each traversal one node at a time.

## Running

In Eclipse, choose **File → Import → Existing Projects into Workspace**, select this folder, then right-click either file and choose **Run As → Java Application**.

To run the visualizer from this folder with Java 8 or newer, use

```bash
mkdir -p bin
javac -encoding UTF-8 -d bin src/Main/*.java
java -cp bin Main.TreeTraversalGUI
```

Run `Main.TreeTraversalExample` instead of `Main.TreeTraversalGUI` for the console version.

<!-- vscode-run:start -->
## Run in VS Code

1. One-time setup: install a JDK (17 or newer) and the **Extension Pack for Java** extension. See the [VS Code guide](../../VSCODE_GUIDE.md).
2. Choose **File > Open Folder...** and open this folder, `Tree Traversal important for Exam`. Open only this folder, not the folder above it.
3. Open one of the start files below and click **Run** above `public static void main` (or press **F5**).

| Start file | Class | What happens |
| --- | --- | --- |
| `src/Main/TreeTraversalExample.java` | `Main.TreeTraversalExample` | Prints to the terminal |
| `src/Main/TreeTraversalGUI.java` | `Main.TreeTraversalGUI` | Opens a window |

**Terminal** (in VS Code: **Terminal > New Terminal**, which opens in this folder):

```sh
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out Main.TreeTraversalExample
java -cp out Main.TreeTraversalGUI
```

The compiled `.class` files go into `out/`, which git ignores.
<!-- vscode-run:end -->
