/*
 * TreeTraversalExample - a Binary Search Tree (console version).
 * Inserts 8, 3, 10, 1, 6 (smaller keys go left, larger go right) and prints the three recursive
 * traversals: In-Order 1 3 6 8 10, Pre-Order 8 3 1 6 10, Post-Order 1 6 3 10 8.
 * TreeTraversalGUI.java in this folder animates the same logic.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/2 - Assignments/Tree Traversal important for Exam"
 *   javac -d out src/Main/*.java
 *   java -cp out Main.TreeTraversalExample
 */

package Main;

public class TreeTraversalExample {
    // ---------------------------
// Inner Node class
// ---------------------------
    static class Node {
        int key;
        Node left, right;                                      // child links; null = no child
        Node(int key) {
            this.key = key;
            left = right = null;
        }
    }
    // Root of the tree
    Node root;                                                 // null = empty tree
    // ---------------------------
// Insert into BST
// ---------------------------
    public void insert(int key) {
        root = insertRec(root, key);                           // save the returned root
    }
    private Node insertRec(Node root, int key) {
        if (root == null) {                                    // base case: empty spot found
            root = new Node(key);
            return root;
        }
        if (key < root.key)                                    // smaller -> go left
            root.left = insertRec(root.left, key);
        else if (key > root.key)                               // larger -> go right
            root.right = insertRec(root.right, key);
        return root;                                           // equal keys (duplicates) are ignored
    }
    // ---------------------------
// In-order Traversal (LNR)
// ---------------------------
    public void inOrder(Node root) {
        if (root != null) {                                    // base case: stop at an empty child
            inOrder(root.left);                                // L
            System.out.print(root.key + " ");                  // N
            inOrder(root.right);                               // R
        }
    }
    // ---------------------------
// Pre-order Traversal (NLR)
// ---------------------------

    public void preOrder(Node root) {
        if (root != null) {
            System.out.print(root.key + " ");
            preOrder(root.left);                           
            preOrder(root.right);
        }
    }
    // ---------------------------
// Post-order Traversal (LRN)
// ---------------------------
    public void postOrder(Node root) {
        if (root != null) {
            postOrder(root.left);                              // L
            postOrder(root.right);                             // R
            System.out.print(root.key + " ");                  // N
        }
    }
    // ---------------------------
// MAIN METHOD
// ---------------------------
    public static void main(String[] args) {
        TreeTraversalExample tree = new TreeTraversalExample();
// Insert the keys
        int[] keys = {8, 3, 10, 1, 6};                         // this insert order gives the tree shape
        for (int k : keys) {
            tree.insert(k);
        }
// Print the traversals
        System.out.println("In-Order Traversal:");             // 1 3 6 8 10
        tree.inOrder(tree.root);
        System.out.println("\n");
        System.out.println("Pre-Order Traversal:");            // 8 3 1 6 10
        tree.preOrder(tree.root);
        System.out.println("\n");
        System.out.println("Post-Order Traversal:");           // 1 6 3 10 8
        tree.postOrder(tree.root);
        System.out.println();
    }
}
