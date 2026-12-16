/*
 * ============================================================================
 *  TreeTraversalExample.java  (package Main)  -  BST + recursive traversals
 *  (console version; TreeTraversalGUI.java in the same folder is the
 *   animated Swing version of the exact same logic)
 * ============================================================================
 *  WHAT IT DOES
 *    Inserts 8, 3, 10, 1, 6 into a Binary Search Tree and prints the
 *    In-Order, Pre-Order and Post-Order traversals.
 *
 *  HOW TO RUN IN VS CODE
 *    1. File > Open Folder... and pick "Tree Traversal important for Exam"
 *       (the folder that contains src/).
 *    2. Open src/Main/TreeTraversalExample.java and click "Run" above main().
 *
 *  HOW TO RUN IN A TERMINAL (package Main -> compile and run from src/)
 *    cd "Tree Traversal important for Exam/src"
 *    javac Main/TreeTraversalExample.java
 *    java Main.TreeTraversalExample
 *
 *  DATA STRUCTURE : Binary Search Tree of linked Node objects
 *                   (key, left, right). null child = empty subtree.
 *
 *  THE TREE                 EXPECTED OUTPUT
 *          8                In-Order   (L N R): 1 3 6 8 10  (sorted)
 *        /   \              Pre-Order  (N L R): 8 3 1 6 10  (root first)
 *       3     10            Post-Order (L R N): 1 6 3 10 8  (root last)
 *      / \
 *     1   6
 *
 *  TIME  : traversal O(n) (each node visited once);
 *          insert O(h): O(log n) if balanced, O(n) worst case (sorted input).
 *  SPACE : O(h) recursion stack.
 *
 *  TRACE inOrder(8):
 *    inOrder(3) -> inOrder(1) -> inOrder(null) returns, print 1,
 *    inOrder(null) returns; back in 3: print 3; inOrder(6): print 6;
 *    back in 8: print 8; inOrder(10): print 10.  => 1 3 6 8 10
 * ============================================================================
 */
package Main;                                             // file is in folder src/Main

public class TreeTraversalExample {                       // the tree class
    // ---------------------------
// Inner Node class
// ---------------------------
    static class Node {                                   // one node of the tree
        int key;                                          // the stored number
        Node left, right;                                 // child links (null = no child)
        Node(int key) {                                   // constructor, called by "new Node(key)"
            this.key = key;                               // copy parameter into the field
            left = right = null;                          // new node = leaf, no children yet
        }
    }
    // Root of the tree
    Node root;                                            // top node; null means the tree is empty
    // ---------------------------
// Insert into BST
// ---------------------------
    public void insert(int key) {                         // public entry point for inserting
        root = insertRec(root, key);                      // start at the root and save the returned root
    }
    // Recursive helper. Returns the root of the subtree after inserting key.
    private Node insertRec(Node root, int key) {
        if (root == null) {                               // BASE CASE: empty spot found
            root = new Node(key);                         // create the node here
            return root;                                  // parent links to it
        }
        if (key < root.key)                               // smaller -> left side
            root.left = insertRec(root.left, key);        // recurse into left subtree, re-link
        else if (key > root.key)                          // larger -> right side
            root.right = insertRec(root.right, key);      // recurse into right subtree, re-link
        return root;                                      // equal keys (duplicates) are ignored
    }
    // ---------------------------
// In-order Traversal (LNR)
// ---------------------------
    public void inOrder(Node root) {
        if (root != null) {                               // base case: null -> nothing to print
            inOrder(root.left);                           // L: left subtree
            System.out.print(root.key + " ");             // N: this node
            inOrder(root.right);                          // R: right subtree
        }
    }
    // ---------------------------
// Pre-order Traversal (NLR)
// ---------------------------
    public void preOrder(Node root) {
        if (root != null) {                               // stop at empty children
            System.out.print(root.key + " ");             // N: print node first
            preOrder(root.left);                          // L
            preOrder(root.right);                         // R
        }
    }
    // ---------------------------
// Post-order Traversal (LRN)
// ---------------------------
    public void postOrder(Node root) {
        if (root != null) {                               // stop at empty children
            postOrder(root.left);                         // L
            postOrder(root.right);                        // R
            System.out.print(root.key + " ");             // N: print node last
        }
    }
    // ---------------------------
// MAIN METHOD
// ---------------------------
    public static void main(String[] args) {              // entry point
        TreeTraversalExample tree = new TreeTraversalExample(); // empty tree object (root = null)
// Insert the keys
        int[] keys = {8, 3, 10, 1, 6};                    // insertion order -> tree shape above
        for (int k : keys) {                              // for each key in the array
            tree.insert(k);                               // insert it into the BST
        }
// Print the traversals
        System.out.println("In-Order Traversal:");       // 1 3 6 8 10
        tree.inOrder(tree.root);                          // recursion starts at the root
        System.out.println("\n");                        // blank line
        System.out.println("Pre-Order Traversal:");      // 8 3 1 6 10
        tree.preOrder(tree.root);
        System.out.println("\n");
        System.out.println("Post-Order Traversal:");     // 1 6 3 10 8
        tree.postOrder(tree.root);
        System.out.println();                             // final newline
    }
}
