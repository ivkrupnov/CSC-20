
/*
 * TreeData1 (Iteration Example 2) - the tree's letters A..G in level order (A = root).
 * The array is private, so other classes read it with the getter TreeData1.getTree(). No main() here: run Main7.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/Iteration Example 2 - Tree Traversal GUI"
 *   javac -d out src/*.java
 *   java -cp out Main7
 */

public class TreeData1 {

    // Data source: binary tree stored in an array
    private static final char[] tree = {                       // private: hidden; final: never replaced
            'A', 'B', 'C', 'D', 'E', 'F', 'G'
    };

    // Getter method to return the tree array
    public static char[] getTree() {                           // static: TreeData1.getTree(), no object needed
        return tree;
    }
}


