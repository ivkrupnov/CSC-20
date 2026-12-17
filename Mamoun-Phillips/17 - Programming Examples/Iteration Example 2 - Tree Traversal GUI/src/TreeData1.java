
/*
 * TreeData1.java (Iteration Example 2 - GUI) - the tree's letters, ENCAPSULATED.
 * The array is private, so other classes must use the getter TreeData1.getTree().
 * Index:  0  1  2  3  4  5  6       A = root, B/C = level 1, D/E/F/G = level 2
 * Value:  A  B  C  D  E  F  G
 * Keep it at 7 letters: the GUI's drawing code has positions for 7 nodes only.
 */
public class TreeData1 {

    // Data source: binary tree stored in an array
    private static final char[] tree = {                  // private: hidden; final: the reference never changes
            'A', 'B', 'C', 'D', 'E', 'F', 'G'
    };

    // Getter method to return the tree array
    public static char[] getTree() {                      // static: call as TreeData1.getTree(), no object needed
        return tree;
    }
}


