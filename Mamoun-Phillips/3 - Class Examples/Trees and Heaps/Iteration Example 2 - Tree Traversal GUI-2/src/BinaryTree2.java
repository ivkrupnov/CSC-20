/*
 * BinaryTree2 (Iteration Example 2) - the three traversals of the array tree, returned as
 * Strings ("A B D E C F G") so the window can show them. Children of index i: 2i+1 and 2i+2;
 * an index past the end means no child. No main() here: run Main8.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/Iteration Example 2 - Tree Traversal GUI-2"
 *   javac -d out src/*.java
 *   java -cp out Main8
 */

public class BinaryTree2 {

    private char[] tree;                                       // stored level by level

    public BinaryTree2(char[] tree) {
        this.tree = tree;
    }

    // PREORDER: Root -> Left -> Right
    public void preOrder(int index, StringBuilder result) {

        if (index >= tree.length) {                            // base case: no node here
            return;
        }

        result.append(tree[index]).append(" ");                // root first

        preOrder(2 * index + 1, result);
        preOrder(2 * index + 2, result);
    }

    // INORDER: Left -> Root -> Right
    public void inOrder(int index, StringBuilder result) {

        if (index >= tree.length) {
            return;
        }

        inOrder(2 * index + 1, result);

        result.append(tree[index]).append(" ");                // root in the middle

        inOrder(2 * index + 2, result);
    }

    // POSTORDER: Left -> Right -> Root
    public void postOrder(int index, StringBuilder result) {

        if (index >= tree.length) {
            return;
        }

        postOrder(2 * index + 1, result);
        postOrder(2 * index + 2, result);

        result.append(tree[index]).append(" ");                // root last
    }

    // Return the PREORDER result
    public String getPreOrder() {
        StringBuilder result = new StringBuilder();
        preOrder(0, result);
        return result.toString().trim();                       // "A B D E C F G"
    }

    // Return the INORDER result
    public String getInOrder() {
        StringBuilder result = new StringBuilder();
        inOrder(0, result);
        return result.toString().trim();                       // "D B E A F C G"
    }

    // Return the POSTORDER result
    public String getPostOrder() {
        StringBuilder result = new StringBuilder();
        postOrder(0, result);
        return result.toString().trim();                       // "D E B F G C A"
    }

    // Return the original tree array
    public char[] getTree() {                                  // the GUI uses it to draw the nodes
        return tree;
    }
}
