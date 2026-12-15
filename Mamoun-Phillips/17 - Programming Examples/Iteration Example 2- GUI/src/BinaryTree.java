public class BinaryTree {

    private char[] tree;

    // Constructor receives data from TreeData
    public BinaryTree(char[] tree) {
        this.tree = tree;
    }

    // PREORDER: Root -> Left -> Right
    public void preOrder(int index, StringBuilder result) {

        if (index >= tree.length) {
            return;
        }

        result.append(tree[index]).append(" ");

        preOrder(2 * index + 1, result);
        preOrder(2 * index + 2, result);
    }

    // INORDER: Left -> Root -> Right
    public void inOrder(int index, StringBuilder result) {

        if (index >= tree.length) {
            return;
        }

        inOrder(2 * index + 1, result);

        result.append(tree[index]).append(" ");

        inOrder(2 * index + 2, result);
    }

    // POSTORDER: Left -> Right -> Root
    public void postOrder(int index, StringBuilder result) {

        if (index >= tree.length) {
            return;
        }

        postOrder(2 * index + 1, result);
        postOrder(2 * index + 2, result);

        result.append(tree[index]).append(" ");
    }

    // Return the PREORDER result
    public String getPreOrder() {
        StringBuilder result = new StringBuilder();
        preOrder(0, result);
        return result.toString().trim();
    }

    // Return the INORDER result
    public String getInOrder() {
        StringBuilder result = new StringBuilder();
        inOrder(0, result);
        return result.toString().trim();
    }

    // Return the POSTORDER result
    public String getPostOrder() {
        StringBuilder result = new StringBuilder();
        postOrder(0, result);
        return result.toString().trim();
    }

    // Return the original tree array
    public char[] getTree() {
        return tree;
    }
}
