/*
 * TreeData2.java (Iteration Example 2 - GUI-2) - the tree's letters as a PUBLIC field.
 * Difference from the "GUI" version: there is no getTree() method here, so
 * BinaryTreeGUI1.java reads the field directly: TreeData2.tree. (The original
 * GUI-2 BinaryTreeGUI1 still called getTree() and did not compile; fixed.)
 * Index:  0  1  2  3  4  5  6       A = root, B/C = level 1, D/E/F/G = level 2
 * Value:  A  B  C  D  E  F  G
 *
 *  RUN: this file has no main(); start the program from Main8.java.
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/Iteration Example 2 - Tree Traversal GUI-2"
 *    javac -d out src/*.java
 *    java -cp out Main8
 */
public class TreeData2 {
    // Data source: binary tree stored in an array
    public static char[] tree = {                         // public: any class can read or even replace it
            'A', 'B', 'C', 'D', 'E', 'F', 'G'
    };
}

