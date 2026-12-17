/*
 * ============================================================================
 *  BinaryTree2.java (Iteration Example 2 - GUI)  -  array tree traversals
 *  that RETURN Strings instead of printing (so the GUI can display them)
 * ============================================================================
 *  Array layout: root = index 0, left = 2i + 1, right = 2i + 2,
 *  index >= tree.length means "no child".
 *
 *  With {A, B, C, D, E, F, G}:
 *    getPreOrder()  -> "A B D E C F G"
 *    getInOrder()   -> "D B E A F C G"
 *    getPostOrder() -> "D E B F G C A"
 *
 *  PATTERN : each public getXxx() creates ONE StringBuilder and passes it to
 *            the recursive helper, which appends to it (an "accumulator").
 *            trim() removes the trailing space.
 *  BIG-O   : O(n) per traversal.
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/Iteration Example 2 - Tree Traversal GUI-2"
 *    javac -d out src/*.java
 *    java -cp out Main8
 * ============================================================================
 */
public class BinaryTree2 {

    private char[] tree;                                  // the tree stored level by level

    // Constructor receives data from TreeData2
    public BinaryTree2(char[] tree) {
        this.tree = tree;
    }

    // PREORDER: Root -> Left -> Right
    public void preOrder(int index, StringBuilder result) {

        if (index >= tree.length) {                       // BASE CASE: no node at this index
            return;
        }

        result.append(tree[index]).append(" ");           // visit root first

        preOrder(2 * index + 1, result);                  // left subtree
        preOrder(2 * index + 2, result);                  // right subtree
    }

    // INORDER: Left -> Root -> Right
    public void inOrder(int index, StringBuilder result) {

        if (index >= tree.length) {                       // BASE CASE
            return;
        }

        inOrder(2 * index + 1, result);                   // left subtree

        result.append(tree[index]).append(" ");           // visit root in the middle

        inOrder(2 * index + 2, result);                   // right subtree
    }

    // POSTORDER: Left -> Right -> Root
    public void postOrder(int index, StringBuilder result) {

        if (index >= tree.length) {                       // BASE CASE
            return;
        }

        postOrder(2 * index + 1, result);                 // left subtree
        postOrder(2 * index + 2, result);                 // right subtree

        result.append(tree[index]).append(" ");           // visit root last
    }

    // Return the PREORDER result
    public String getPreOrder() {
        StringBuilder result = new StringBuilder();       // empty accumulator
        preOrder(0, result);                              // fill it starting at the root
        return result.toString().trim();                  // "A B D E C F G"
    }

    // Return the INORDER result
    public String getInOrder() {
        StringBuilder result = new StringBuilder();
        inOrder(0, result);
        return result.toString().trim();                  // "D B E A F C G"
    }

    // Return the POSTORDER result
    public String getPostOrder() {
        StringBuilder result = new StringBuilder();
        postOrder(0, result);
        return result.toString().trim();                  // "D E B F G C A"
    }

    // Return the original tree array
    public char[] getTree() {                             // used by the GUI to draw the nodes
        return tree;
    }
}
