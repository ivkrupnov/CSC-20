/*
 * ThisJavaExample - what the 'this' keyword does. In the Node constructor, the parameter
 * 'key' hides the field 'key', so this.key = key is needed to set the field. Prints 10, null, null.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/TreeTraversalExample - Binary Search Tree and Java this"
 *   javac -d out src/*.java
 *   java -cp out ThisJavaExample
 */

public class ThisJavaExample {
    static class Node {
        int key;
        Node left, right;

        Node(int key) {                                        // 'key' here is the PARAMETER
            // The parameter shadows the field. Assigning key to itself would leave the field at 0.
            this.key = key;

            // The unqualified names refer to the fields. Java assigns null to right, then left.
            left = right = null;
        }
    }

    public static void main(String[] args) {
        Node root = new Node(10);

        System.out.println(root.key);                          // 10, because of this.key = key
        System.out.println(root.left);                         // null: no left child
        System.out.println(root.right);                        // null: no right child
    }
}
