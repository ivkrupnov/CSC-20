//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
/*
 * ============================================================================
 *  Main6.java (Iteration Example 1)  -  prints 3 traversals of an array tree
 * ============================================================================
 *  FILES : Main6.java (start here), BinaryTree.java (traversals),
 *          TreeData.java (the data: {A, B, C, D, E, F, G}).
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/Iteration Example 1 - Tree Traversal in an Array"
 *    javac -d out src/*.java
 *    java -cp out Main6
 *
 *  EXPECTED OUTPUT
 *    Preorder:  A B D E C F G
 *    Inorder:   D B E A F C G
 *    Postorder: D E B F G C A
 *
 *  DESIGN : the DATA (TreeData) is separate from the ALGORITHM (BinaryTree),
 *           so you can change the letters without touching the traversal code.
 * ============================================================================
 */

public class Main6 {

    public static void main(String[] args) {              // entry point

        // Get the tree data from the separate data source
        char[] data = TreeData.tree;                      // static field: accessed through the class name

        // Create the binary tree
        BinaryTree tree = new BinaryTree(data);           // object that knows how to traverse the array

        // Run Preorder traversal
        System.out.print("Preorder:  ");
        tree.preOrder(0);                                 // start at the root (index 0)
        System.out.println();                             // end the line

        // Run Inorder traversal
        System.out.print("Inorder:   ");
        tree.inOrder(0);
        System.out.println();

        // Run Postorder traversal
        System.out.print("Postorder: ");
        tree.postOrder(0);
        System.out.println();
    }
}
