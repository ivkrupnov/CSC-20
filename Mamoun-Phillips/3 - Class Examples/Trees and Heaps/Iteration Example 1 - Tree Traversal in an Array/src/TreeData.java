/*
 * TreeData (Iteration Example 1) - the tree's letters, kept apart from the code.
 * Index 0..6 = A..G: A is the root, B and C its children, D and E under B, F and G under C.
 * No main() here: run Main6.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/Iteration Example 1 - Tree Traversal in an Array"
 *   javac -d out src/*.java
 *   java -cp out Main6
 */

public class TreeData {
    // Data source: binary tree stored in an array
    public static char[] tree = {                              // public static: Main6 reads it as TreeData.tree
            'A', 'B', 'C', 'D', 'E', 'F', 'G'                  // level order
    };
}
