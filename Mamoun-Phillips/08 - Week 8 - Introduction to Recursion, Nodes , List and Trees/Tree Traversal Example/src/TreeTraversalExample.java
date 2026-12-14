public class TreeTraversalExample {

    // ---------------------------
    // Inner Node class
    // ---------------------------
    static class Node {
        int key;
        Node left, right;

        Node(int key) {
            this.key = key;
            left = right = null;
        }
    }

    // Root of the tree
    Node root;

    // ---------------------------
    // Insert into BST
    // ---------------------------
    public void insert(int key) {
        root = insertRec(root, key);
    }

    private Node insertRec(Node root, int key) {
        if (root == null) {
            root = new Node(key);
            return root;
        }

        if (key < root.key)
            root.left = insertRec(root.left, key);
        else if (key > root.key)
            root.right = insertRec(root.right, key);

        return root;
    }

    // ---------------------------
    // In-order Traversal (LNR)
    // ---------------------------
    public void inOrder(Node root) {
        if (root != null) {
            inOrder(root.left);
            System.out.print(root.key + " ");
            inOrder(root.right);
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
            postOrder(root.left);
            postOrder(root.right);
            System.out.print(root.key + " ");
        }
    }

    // ---------------------------
    // MAIN METHOD
    // ---------------------------
    public static void main(String[] args) {

        TreeTraversalExample tree = new TreeTraversalExample();

        // Insert the keys
        int[] keys = {8, 3, 10, 1, 6};
        for (int k : keys) {
            tree.insert(k);
        }

        // Print the traversals
        System.out.println("In-Order Traversal:");
        tree.inOrder(tree.root);
        System.out.println("\n");

        System.out.println("Pre-Order Traversal:");
        tree.preOrder(tree.root);
        System.out.println("\n");

        System.out.println("Post-Order Traversal:");
        tree.postOrder(tree.root);
        System.out.println();
    }
}

