/*
 * ============================================================================
 *  ThisJavaExample.java  -  What the 'this' keyword does
 * ============================================================================
 *  WHAT IT DOES
 *    Creates one tree Node with key 10 and prints its key, left and right.
 *    Output:
 *        10
 *        null
 *        null
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/06 - Week 6 - Creating Packages and Importing Classes/TreeTraversalExample - Binary Search Tree and Java this"
 *    javac -d out src/*.java
 *    java -cp out ThisJavaExample
 *
 *  KEY IDEA - SHADOWING
 *    Inside Node(int key), the PARAMETER 'key' hides the FIELD 'key'.
 *      this.key = key;   -> field = parameter         (correct, field becomes 10)
 *      key = key;        -> parameter = parameter     (bug, field stays 0)
 *    'this' means "the object being built right now".
 *    left and right have no parameter with the same name, so plain 'left'
 *    and 'right' already refer to the fields.
 * ============================================================================
 */
public class ThisJavaExample {                            // class name = file name
    static class Node {                                   // nested class: one binary tree node
        int key;                                          // FIELD: the value stored in the node
        Node left, right;                                 // FIELDS: child links

        Node(int key) {                                   // constructor; 'key' here is the PARAMETER
            // The parameter shadows the field. Assigning key to itself would leave the field at 0.
            this.key = key;

            // The unqualified names refer to the fields. Java assigns null to right, then left.
            left = right = null;
        }
    }

    public static void main(String[] args) {              // entry point
        Node root = new Node(10);                         // create a Node object with key 10

        System.out.println(root.key);                     // 10 (because of this.key = key)
        System.out.println(root.left);                    // null (no left child)
        System.out.println(root.right);                   // null (no right child)
    }
}
