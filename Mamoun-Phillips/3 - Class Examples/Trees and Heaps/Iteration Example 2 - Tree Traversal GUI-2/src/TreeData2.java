/*
 * TreeData2 (Iteration Example 2, GUI-2) - the tree's letters A..G as a PUBLIC field,
 * read directly as TreeData2.tree (the GUI version uses a getter instead). No main() here: run Main8.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/Iteration Example 2 - Tree Traversal GUI-2"
 *   javac -d out src/*.java
 *   java -cp out Main8
 */

public class TreeData2 {
    // Data source: binary tree stored in an array
    public static char[] tree = {                              // public: any class can read (or replace) it
            'A', 'B', 'C', 'D', 'E', 'F', 'G'
    };
}

