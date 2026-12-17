# Iteration Example 2 - Tree Traversal GUI-2

Same window as the GUI version, but [TreeData2.java](src/TreeData2.java) exposes the tree as a public field instead of a getter, so [BinaryTreeGUI1.java](src/BinaryTreeGUI1.java) reads `TreeData2.tree` directly. (The original copy still called `getTree()` and did not compile; that one line is fixed.)

<!-- vscode-run:start -->
## Run

Open the **CSC-20** folder in VS Code, open `src/Main8.java`, and click **Run** above `main`. Or in the terminal, from the CSC-20 folder:

```sh
cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/Iteration Example 2 - Tree Traversal GUI-2"
javac -d out src/*.java
java -cp out Main8
```
<!-- vscode-run:end -->
