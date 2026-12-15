
public class BinaryTree {

    private char[] tree;

    // Constructor receives the array from TreeData
    public BinaryTree(char[] tree) {
        this.tree = tree;
    }

    // PREORDER: Root -> Left -> Right
    public void preOrder(int index) {

        if (index >= tree.length) {
            return;
        }

        System.out.print(tree[index] + " ");

        preOrder(2 * index + 1); // Left subtree
        preOrder(2 * index + 2); // Right subtree
    }

    // INORDER: Left -> Root -> Right
    public void inOrder(int index) {

        if (index >= tree.length) {
            return;
        }

        inOrder(2 * index + 1); // Left subtree

        System.out.print(tree[index] + " ");

        inOrder(2 * index + 2); // Right subtree
    }

    // POSTORDER: Left -> Right -> Root
    public void postOrder(int index) {

        if (index >= tree.length) {
            return;
        }

        postOrder(2 * index + 1); // Left subtree
        postOrder(2 * index + 2); // Right subtree

        System.out.print(tree[index] + " ");
    }
}
