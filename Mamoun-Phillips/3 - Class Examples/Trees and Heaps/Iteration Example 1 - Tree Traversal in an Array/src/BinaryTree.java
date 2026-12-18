/*
 * BinaryTree (Iteration Example 1) - pre-, in- and post-order traversals of a tree stored in an ARRAY.
 * No Node objects: the root is index 0, and the children of index i are 2i+1 (left) and 2i+2 (right).
 * An index past the end means an empty child (the base case). No main() here: run Main6.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/Iteration Example 1 - Tree Traversal in an Array"
 *   javac -d out src/*.java
 *   java -cp out Main6
 */

public class BinaryTree {

    private char[] tree;                                       // the tree, stored level by level

    // Constructor receives the array from TreeData
    public BinaryTree(char[] tree) {
        this.tree = tree;
    }

    // PREORDER: Root -> Left -> Right
    public void preOrder(int index) {

        if (index >= tree.length) {                            // base case: past the end = empty child
            return;
        }

        System.out.print(tree[index] + " ");                   // root first

        preOrder(2 * index + 1); // Left subtree
        preOrder(2 * index + 2); // Right subtree
    }

    // INORDER: Left -> Root -> Right
    public void inOrder(int index) {

        if (index >= tree.length) {
            return;
        }

        inOrder(2 * index + 1); // Left subtree

        System.out.print(tree[index] + " ");                   // root between the subtrees

        inOrder(2 * index + 2); // Right subtree
    }

    // POSTORDER: Left -> Right -> Root
    public void postOrder(int index) {

        if (index >= tree.length) {
            return;
        }

        postOrder(2 * index + 1); // Left subtree
        postOrder(2 * index + 2); // Right subtree

        System.out.print(tree[index] + " ");                   // root last
    }
}
