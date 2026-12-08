public class ThisJavaExample {
    static class Node {
        int key;
        Node left, right;

        Node(int key) {
            // The parameter shadows the field. Assigning key to itself would leave the field at 0.
            this.key = key;

            // The unqualified names refer to the fields. Java assigns null to right, then left.
            left = right = null;
        }
    }

    public static void main(String[] args) {
        Node root = new Node(10);

        System.out.println(root.key);
        System.out.println(root.left);
        System.out.println(root.right);
    }
}
