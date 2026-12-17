/*
 * ============================================================================
 *  BinaryTree.java (Iteration Example 1)  -  traversals of an ARRAY-based tree
 * ============================================================================
 *  The tree is NOT made of Node objects. It is a char[] where the position
 *  of each element decides its place in the tree:
 *      root        = index 0
 *      left child  = 2 * index + 1
 *      right child = 2 * index + 2
 *  An index >= tree.length means "no child here" (the base case).
 *
 *  With TreeData.tree = {A, B, C, D, E, F, G}:
 *            A(0)
 *           /    \
 *        B(1)    C(2)
 *        /  \    /  \
 *     D(3) E(4) F(5) G(6)
 *
 *    preOrder(0)  : A B D E C F G   (Root, Left, Right)
 *    inOrder(0)   : D B E A F C G   (Left, Root, Right)
 *    postOrder(0) : D E B F G C A   (Left, Right, Root)
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/Iteration Example 1 - Tree Traversal in an Array"
 *    javac -d out src/*.java
 *    java -cp out Main6
 *  BIG-O : each traversal visits every index once -> O(n); recursion depth
 *          O(log n) because an array-stored tree is complete (balanced).
 * ============================================================================
 */

public class BinaryTree {

    private char[] tree;                                  // the tree, stored level by level

    // Constructor receives the array from TreeData
    public BinaryTree(char[] tree) {
        this.tree = tree;                                 // keep a reference to the array
    }

    // PREORDER: Root -> Left -> Right
    public void preOrder(int index) {

        if (index >= tree.length) {                       // BASE CASE: past the end = empty child
            return;
        }

        System.out.print(tree[index] + " ");              // visit the ROOT of this subtree first

        preOrder(2 * index + 1); // Left subtree
        preOrder(2 * index + 2); // Right subtree
    }

    // INORDER: Left -> Root -> Right
    public void inOrder(int index) {

        if (index >= tree.length) {                       // BASE CASE
            return;
        }

        inOrder(2 * index + 1); // Left subtree

        System.out.print(tree[index] + " ");              // visit the root BETWEEN the subtrees

        inOrder(2 * index + 2); // Right subtree
    }

    // POSTORDER: Left -> Right -> Root
    public void postOrder(int index) {

        if (index >= tree.length) {                       // BASE CASE
            return;
        }

        postOrder(2 * index + 1); // Left subtree
        postOrder(2 * index + 2); // Right subtree

        System.out.print(tree[index] + " ");              // visit the root LAST
    }
}
