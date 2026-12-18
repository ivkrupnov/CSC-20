//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

/*
 * Main7 (Iteration Example 2) - starts the tree traversal window (BinaryTreeGUI).
 * Files: BinaryTreeGUI (window), BinaryTree1 (traversals), TreeData1 (the letters).
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/Iteration Example 2 - Tree Traversal GUI"
 *   javac -d out src/*.java
 *   java -cp out Main7
 */

import javax.swing.SwingUtilities;

public class Main7 {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {                     // Swing windows are created on the event thread
            BinaryTreeGUI gui = new BinaryTreeGUI();
            gui.setVisible(true);
        });
    }
}