/*
 * TreeData.java (Iteration Example 1) - the tree's data, kept apart from the code.
 * Index:  0    1    2    3    4    5    6
 * Value:  A    B    C    D    E    F    G
 * A is the root; B, C are its children; D, E are B's; F, G are C's.
 * Change the letters (or add more) and re-run Main6 to see new traversals.
 *
 *  RUN: this file has no main(); start the program from Main6.java.
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/Iteration Example 1 - Tree Traversal in an Array"
 *    javac -d out src/*.java
 *    java -cp out Main6
 */
public class TreeData {
    // Data source: binary tree stored in an array
    public static char[] tree = {                         // public static: Main6 reads it as TreeData.tree
            'A', 'B', 'C', 'D', 'E', 'F', 'G'             // level order: root, then level 1, then level 2
    };
}
