//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
/*
 * ============================================================================
 *  Main.java (Iteration Example 1)  -  prints 3 traversals of an array tree
 * ============================================================================
 *  FILES : Main.java (start here), BinaryTree.java (traversals),
 *          TreeData.java (the data: {A, B, C, D, E, F, G}).
 *
 *  HOW TO RUN IN VS CODE
 *    1. File > Open Folder... and pick "Iteration Example 1" (with src/).
 *       Open THIS folder only: other examples also have a class named Main.
 *    2. Open src/Main.java and click "Run" above main().
 *
 *  HOW TO RUN IN A TERMINAL
 *    cd "Iteration Example 1/src"
 *    javac Main.java BinaryTree.java TreeData.java
 *    java Main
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

public class Main {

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
