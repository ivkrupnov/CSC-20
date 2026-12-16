/*
 * TreeData.java (Iteration Example 2 - GUI-2) - the tree's letters as a PUBLIC field.
 * Difference from the "GUI" version: there is no getTree() method here, so
 * BinaryTreeGUI.java's call TreeData.getTree() does NOT compile in this folder.
 * To run GUI-2: in BinaryTreeGUI.java change TreeData.getTree() to TreeData.tree
 * (or add a getTree() method to this class).
 * Index:  0  1  2  3  4  5  6       A = root, B/C = level 1, D/E/F/G = level 2
 * Value:  A  B  C  D  E  F  G
 */
public class TreeData {
    // Data source: binary tree stored in an array
    public static char[] tree = {                         // public: any class can read or even replace it
            'A', 'B', 'C', 'D', 'E', 'F', 'G'
    };
}

