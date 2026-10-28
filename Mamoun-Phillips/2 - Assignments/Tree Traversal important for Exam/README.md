# Tree Traversal

A Java (Eclipse) project for Binary Search Tree traversals.

## Files

- `src/Main/TreeTraversalExample.java` builds a BST from the keys `8, 3, 10, 1, 6` and prints the in-order (LNR), pre-order (NLR) and post-order (LRN) traversals to the console.
- `src/Main/TreeTraversalGUI.java` is a Swing visualizer. It draws the tree, lets you insert numbers, and animates each traversal one node at a time.

## Running

In Eclipse: **File → Import → Existing Projects into Workspace**, pick this folder, then right-click either file and choose **Run As → Java Application**.

From the command line (Java 8 or newer):

```bash
javac -d bin src/Main/*.java
java -cp bin Main.TreeTraversalGUI
```

Run `Main.TreeTraversalExample` instead of `Main.TreeTraversalGUI` for the console version.
