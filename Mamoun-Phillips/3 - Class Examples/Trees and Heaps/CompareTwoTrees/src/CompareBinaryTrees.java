/*
 * CompareBinaryTrees - checks with recursion whether two binary trees are identical
 * (same shape and same values). Builds two equal trees by hand and prints true.
 * O(n): each pair of nodes is compared once.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/CompareTwoTrees"
 *   javac -d out src/*.java
 *   java -cp out CompareBinaryTrees
 */

public class CompareBinaryTrees {

    // ==========================================
    // STEP 1: Define the Binary Tree Node
    // ==========================================

    static class Node {                                        // static nested class: no outer object needed

        int data;       // Value stored in the node

        Node left;      // Reference to left child

        Node right;     // Reference to right child

        // Constructor
        Node(int data) {

            this.data = data;

            left = null;

            right = null;
        }
    }

    // ==========================================
    // STEP 2: Recursive Tree Comparison
    // ==========================================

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

        if (tree1 == null || tree2 == null) {                  // (both null was handled above)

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
                compareTrees(tree1.left, tree2.left);

        // STEP 2.5:
        // If the left subtrees do not match,
        // there is no need to compare the right subtrees.

        if (!leftMatch) {

            return false;                                      // left differs: stop early
        }

        // STEP 2.6:
        // Recursively compare the RIGHT subtrees.
        // The right child of Tree 1 is compared with
        // the right child of Tree 2.

        boolean rightMatch =
                compareTrees(tree1.right, tree2.right);

        // STEP 2.7:
        // Both left and right subtrees must match.
        // Return the final comparison result.

        return rightMatch;                                     // left already matched, so the answer is the right result
    }

    // ==========================================
    // STEP 3: Main Method
    // ==========================================

    public static void main(String[] args) {

        // --------------------------------------
        // Create Tree 1
        // --------------------------------------

        Node tree1 = new Node(10);

        tree1.left = new Node(5);

        tree1.right = new Node(20);

        tree1.left.left = new Node(3);

        tree1.left.right = new Node(7);

        tree1.right.left = new Node(15);

        tree1.right.right = new Node(25);


        // --------------------------------------
        // Create Tree 2
        // --------------------------------------

        Node tree2 = new Node(10);                             // separate objects, same values and shape

        tree2.left = new Node(5);

        tree2.right = new Node(20);

        tree2.left.left = new Node(3);

        tree2.left.right = new Node(7);

        tree2.right.left = new Node(15);

        tree2.right.right = new Node(25);


        // --------------------------------------
        // Compare Both Trees
        // --------------------------------------

        boolean result = compareTrees(tree1, tree2);           // start at both roots

        // Display result

        System.out.println("Are the two trees identical?");

        System.out.println(result);
    }
}

