/*
 * TreeTraversalExample - a Binary Search Tree with the three recursive traversals.
 * Inserts 8, 3, 10, 1, 6 (smaller keys go left, larger go right) and prints:
 * In-Order 1 3 6 8 10 (sorted), Pre-Order 8 3 1 6 10, Post-Order 1 6 3 10 8. ThisJavaExample.java (same folder) shows 'this'.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/TreeTraversalExample - Binary Search Tree and Java this"
 *   javac -d out src/*.java
 *   java -cp out TreeTraversalExample
 */

public class TreeTraversalExample {

    // ---------------------------
    // Inner Node class
    // ---------------------------
    static class Node {
        int key;
        Node left, right;                                      // children; null = no child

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
        root = insertRec(root, key);                           // save the (possibly new) root
    }

    private Node insertRec(Node root, int key) {               // this 'root' parameter hides the field
        if (root == null) {                                    // base case: empty spot found
            root = new Node(key);
            return root;
        }

        if (key < root.key)                                    // smaller -> go left
            root.left = insertRec(root.left, key);
        else if (key > root.key)                               // larger -> go right
            root.right = insertRec(root.right, key);
                                                          // equal -> duplicate, do nothing
        return root;
    }

    // ---------------------------
    // In-order Traversal (LNR)
    // ---------------------------
    // Left subtree, then the Node, then Right subtree. Prints a BST sorted.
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
    // Node first, then Left, then Right. Useful to copy or save a tree.
    public void preOrder(Node root) {
        if (root != null) {
            System.out.print(root.key + " ");                  // N first
            preOrder(root.left);
            preOrder(root.right);
        }
    }

    // ---------------------------
    // Post-order Traversal (LRN)
    // ---------------------------
    // Left, Right, then Node last. Useful to delete a tree (children first).
    public void postOrder(Node root) {
        if (root != null) {
            postOrder(root.left);
            postOrder(root.right);
            System.out.print(root.key + " ");                  // N last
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

