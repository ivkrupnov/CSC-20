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
