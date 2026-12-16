/*
 * ============================================================================
 *  CompareBinaryTrees.java  -  Are two binary trees identical? (recursion)
 * ============================================================================
 *  WHAT IT DOES
 *    Builds two trees by hand with the same shape and values, then calls
 *    compareTrees() which checks, node by node, that both the STRUCTURE and
 *    the VALUES match. Prints:
 *        Are the two trees identical?
 *        true
 *
 *  HOW TO RUN IN VS CODE
 *    1. File > Open Folder... and pick "CompareTwoTrees".
 *    2. Open src/CompareBinaryTrees.java and click "Run" above main().
 *
 *  HOW TO RUN IN A TERMINAL
 *    cd CompareTwoTrees/src
 *    javac CompareBinaryTrees.java
 *    java CompareBinaryTrees
 *
 *  BOTH TREES
 *            10
 *          /    \
 *         5      20
 *        / \    /  \
 *       3   7  15   25
 *
 *  ALGORITHM (pre-order style: check node, then left, then right)
 *    both null          -> true   (empty matches empty)
 *    exactly one null   -> false  (different shape)
 *    values differ      -> false
 *    otherwise          -> compare left subtrees AND right subtrees
 *
 *  BIG-O : O(n) time - each pair of nodes is compared once (stops early on
 *          the first difference). O(h) stack space, h = tree height.
 *
 *  TRY IT (live modification): change tree2.right.right = new Node(26);
 *    -> compare 10=10, 5=5, 3=3, 7=7, 20=20, 15=15, 25 vs 26 -> false.
 *    Or delete the tree2.left.left line -> one side null -> false.
 * ============================================================================
 */

public class CompareBinaryTrees {                         // class name = file name

    // ==========================================
    // STEP 1: Define the Binary Tree Node
    // ==========================================

    static class Node {                                   // static nested class: no outer object needed

        int data;       // Value stored in the node

        Node left;      // Reference to left child

        Node right;     // Reference to right child

        // Constructor
        Node(int data) {                                  // runs on "new Node(value)"

            this.data = data;                             // field = parameter

            left = null;                                  // no children yet

            right = null;
        }
    }

    // ==========================================
    // STEP 2: Recursive Tree Comparison
    // ==========================================

    // Input: the roots of two (sub)trees. Returns true if they are identical.
    static boolean compareTrees(Node tree1, Node tree2) {

        // STEP 2.1:
        // Base Case 1:
        // Both nodes are NULL.
        // This means both trees have no node at this position.
        // Therefore, they match.

        if (tree1 == null && tree2 == null) {

            return true;
        }

        // STEP 2.2:
        // Base Case 2:
        // Only one node is NULL.
        // The trees have different structures.
        // Therefore, they do not match.

        if (tree1 == null || tree2 == null) {             // (both-null was already handled above)

            return false;
        }

        // STEP 2.3:
        // Compare the values of the current nodes.
        // If the values are different, return false.

        if (tree1.data != tree2.data) {

            return false;
        }

        // STEP 2.4:
        // Recursively compare the LEFT subtrees.
        // The left child of Tree 1 is compared with
        // the left child of Tree 2.

        boolean leftMatch =
                compareTrees(tree1.left, tree2.left);     // recursive call on the left children

        // STEP 2.5:
        // If the left subtrees do not match,
        // there is no need to compare the right subtrees.

        if (!leftMatch) {

            return false;                                 // short-circuit: stop early
        }

        // STEP 2.6:
        // Recursively compare the RIGHT subtrees.
        // The right child of Tree 1 is compared with
        // the right child of Tree 2.

        boolean rightMatch =
                compareTrees(tree1.right, tree2.right);   // recursive call on the right children

        // STEP 2.7:
        // Both left and right subtrees must match.
        // Return the final comparison result.

        return rightMatch;                                // left already matched, so the answer = right result
    }

    // ==========================================
    // STEP 3: Main Method
    // ==========================================

    public static void main(String[] args) {              // entry point

        // --------------------------------------
        // Create Tree 1
        // --------------------------------------

        Node tree1 = new Node(10);                        // root

        tree1.left = new Node(5);                         // root's left child

        tree1.right = new Node(20);                       // root's right child

        tree1.left.left = new Node(3);                    // 5's left child

        tree1.left.right = new Node(7);                   // 5's right child

        tree1.right.left = new Node(15);                  // 20's left child

        tree1.right.right = new Node(25);                 // 20's right child


        // --------------------------------------
        // Create Tree 2
        // --------------------------------------

        Node tree2 = new Node(10);                        // separate objects, same values and shape

        tree2.left = new Node(5);

        tree2.right = new Node(20);

        tree2.left.left = new Node(3);

        tree2.left.right = new Node(7);

        tree2.right.left = new Node(15);

        tree2.right.right = new Node(25);


        // --------------------------------------
        // Compare Both Trees
        // --------------------------------------

        boolean result = compareTrees(tree1, tree2);      // start the recursion at both roots

        // Display result

        System.out.println("Are the two trees identical?");

        System.out.println(result);                       // true
    }
}

