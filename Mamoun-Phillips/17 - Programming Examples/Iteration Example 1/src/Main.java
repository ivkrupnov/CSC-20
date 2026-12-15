//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {

    public static void main(String[] args) {

        // Get the tree data from the separate data source
        char[] data = TreeData.tree;

        // Create the binary tree
        BinaryTree tree = new BinaryTree(data);

        // Run Preorder traversal
        System.out.print("Preorder:  ");
        tree.preOrder(0);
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
