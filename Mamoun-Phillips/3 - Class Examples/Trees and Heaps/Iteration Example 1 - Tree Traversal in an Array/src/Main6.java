//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

/*
 * Main6 (Iteration Example 1) - prints the three traversals of the tree {A..G} stored in an array.
 * Preorder A B D E C F G, Inorder D B E A F C G, Postorder D E B F G C A.
 * BinaryTree.java does the traversals; TreeData.java holds the letters.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/Iteration Example 1 - Tree Traversal in an Array"
 *   javac -d out src/*.java
 *   java -cp out Main6
 */

public class Main6 {

    public static void main(String[] args) {

        // Get the tree data from the separate data source
        char[] data = TreeData.tree;                           // static field: read through the class name

        // Create the binary tree
        BinaryTree tree = new BinaryTree(data);

        // Run Preorder traversal
        System.out.print("Preorder:  ");
        tree.preOrder(0);                                      // start at the root (index 0)
        System.out.println();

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
