//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

/*
 * Main8 (Iteration Example 2) - starts the tree traversal window (BinaryTreeGUI1).
 * Files: BinaryTreeGUI1 (window), BinaryTree2 (traversals), TreeData2 (the letters).
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/Iteration Example 2 - Tree Traversal GUI-2"
 *   javac -d out src/*.java
 *   java -cp out Main8
 */

import javax.swing.SwingUtilities;

public class Main8 {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {                     // Swing windows are created on the event thread
            BinaryTreeGUI1 gui = new BinaryTreeGUI1();
            gui.setVisible(true);
        });
    }
}