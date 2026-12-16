/*
 * ============================================================================
 *  TreeTraversalExample.java  -  Binary Search Tree + 3 recursive traversals
 * ============================================================================
 *  WHAT IT DOES
 *    Inserts the keys 8, 3, 10, 1, 6 into a Binary Search Tree (BST), then
 *    prints the tree in In-Order, Pre-Order and Post-Order.
 *
 *  HOW TO RUN IN VS CODE
 *    1. File > Open Folder... and pick this project folder (the one with src/).
 *    2. Open src/TreeTraversalExample.java and click "Run" above main().
 *    3. Output appears in the TERMINAL / DEBUG CONSOLE (no input needed).
 *
 *  HOW TO RUN IN A TERMINAL
 *    cd src
 *    javac TreeTraversalExample.java
 *    java TreeTraversalExample
 *
 *  DATA STRUCTURE : Binary Search Tree made of linked Node objects.
 *    Each Node stores: key (int), left (Node), right (Node).
 *    BST rule: everything in the LEFT subtree < node.key < everything in the
 *    RIGHT subtree. An empty child is just null (that is the base case).
 *
 *  THE TREE BUILT BY main()          INSERT ORDER: 8, 3, 10, 1, 6
 *              8                     8  -> tree empty, becomes the root
 *            /   \                   3  -> 3 < 8, go left (null) -> 8.left
 *           3     10                 10 -> 10 > 8, go right       -> 8.right
 *          / \                       1  -> 1 < 8 left, 1 < 3 left -> 3.left
 *         1   6                      6  -> 6 < 8 left, 6 > 3 right-> 3.right
 *
 *  EXPECTED OUTPUT
 *    In-Order   (Left, Node, Right): 1 3 6 8 10   <- sorted order for a BST
 *    Pre-Order  (Node, Left, Right): 8 3 1 6 10   <- root printed first
 *    Post-Order (Left, Right, Node): 1 6 3 10 8   <- root printed last
 *
 *  TIME COMPLEXITY
 *    Each traversal visits every node once           : O(n)
 *    insert: O(h), h = tree height. Balanced tree O(log n); worst case
 *            (keys inserted already sorted, tree becomes a "linked list") O(n).
 *  SPACE : recursion uses O(h) stack frames.
 *  DUPLICATES : a key equal to an existing key is ignored (neither < nor >).
 * ============================================================================
 */
public class TreeTraversalExample {                       // outer class holds the tree

    // ---------------------------
    // Inner Node class
    // ---------------------------
    static class Node {                                   // static nested class: one tree node
        int key;                                          // the value stored in this node
        Node left, right;                                 // links to the two children (null = no child)

        Node(int key) {                                   // constructor runs on "new Node(key)"
            this.key = key;                               // 'this.key' = field, 'key' = parameter
            left = right = null;                          // a new node starts as a leaf (no children)
        }
    }

    // Root of the tree
    Node root;                                            // null until the first insert (empty tree)

    // ---------------------------
    // Insert into BST
    // ---------------------------
    // Public helper: callers only pass the key; we start at the root.
    public void insert(int key) {
        root = insertRec(root, key);                      // the (possibly new) root comes back and is saved
    }

    // Recursive insert. Input: subtree root + key. Returns the subtree root
    // after inserting, so the parent can re-link its child pointer.
    private Node insertRec(Node root, int key) {          // NOTE: this 'root' parameter hides the field
        if (root == null) {                               // BASE CASE: found an empty spot
            root = new Node(key);                         // create the new node HERE (object created on the heap)
            return root;                                  // hand it back to be linked by the parent
        }

        if (key < root.key)                               // smaller -> belongs in the left subtree
            root.left = insertRec(root.left, key);        // recurse left, re-attach the result
        else if (key > root.key)                          // larger -> belongs in the right subtree
            root.right = insertRec(root.right, key);      // recurse right, re-attach the result
                                                          // equal -> duplicate, do nothing
        return root;                                      // this node is unchanged, return it
    }

    // ---------------------------
    // In-order Traversal (LNR)
    // ---------------------------
    // Left subtree, then the Node, then Right subtree. Prints a BST sorted.
    public void inOrder(Node root) {
        if (root != null) {                               // base case: null = empty subtree -> do nothing
            inOrder(root.left);                           // L: everything smaller first
            System.out.print(root.key + " ");             // N: then this node
            inOrder(root.right);                          // R: then everything larger
        }
    }

    // ---------------------------
    // Pre-order Traversal (NLR)
    // ---------------------------
    // Node first, then Left, then Right. Useful to copy or save a tree.
    public void preOrder(Node root) {
        if (root != null) {                               // stop at null children
            System.out.print(root.key + " ");             // N: visit this node FIRST
            preOrder(root.left);                          // L
            preOrder(root.right);                         // R
        }
    }

    // ---------------------------
    // Post-order Traversal (LRN)
    // ---------------------------
    // Left, Right, then Node last. Useful to delete a tree (children first).
    public void postOrder(Node root) {
        if (root != null) {                               // stop at null children
            postOrder(root.left);                         // L
            postOrder(root.right);                        // R
            System.out.print(root.key + " ");             // N: visit this node LAST
        }
    }

    // ---------------------------
    // MAIN METHOD
    // ---------------------------
    public static void main(String[] args) {              // entry point

        TreeTraversalExample tree = new TreeTraversalExample(); // create the tree object (root = null)

        // Insert the keys
        int[] keys = {8, 3, 10, 1, 6};                    // insertion order decides the tree shape
        for (int k : keys) {                              // enhanced for: k takes each value in turn
            tree.insert(k);                               // add k to the BST
        }

        // Print the traversals
        System.out.println("In-Order Traversal:");       // expected: 1 3 6 8 10
        tree.inOrder(tree.root);                          // start the recursion at the root
        System.out.println("\n");                        // println adds 1 newline + "\n" = blank line

        System.out.println("Pre-Order Traversal:");      // expected: 8 3 1 6 10
        tree.preOrder(tree.root);
        System.out.println("\n");

        System.out.println("Post-Order Traversal:");     // expected: 1 6 3 10 8
        tree.postOrder(tree.root);
        System.out.println();                             // final newline
    }
}

