//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
/*
 * ============================================================================
 *  Main7.java (Iteration Example 2 - GUI)  -  starts the traversal window
 * ============================================================================
 *  FILES : Main7.java (start here) -> BinaryTreeGUI.java (window)
 *          -> BinaryTree1.java (traversals) + TreeData1.java (the letters).
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/Iteration Example 2 - Tree Traversal GUI"
 *    javac -d out src/*.java
 *    java -cp out Main7
 *
 *  GUI-2 copy: its TreeData2 has a public field and NO getTree() method,
 *    so its BinaryTreeGUI1 reads TreeData2.tree directly.
 * ============================================================================
 */

import javax.swing.SwingUtilities;                        // helper to run code on Swing's event thread

public class Main7 {

    public static void main(String[] args) {              // entry point

        SwingUtilities.invokeLater(() -> {                // Swing GUIs must be created on the event-dispatch thread
            BinaryTreeGUI gui = new BinaryTreeGUI();      // build the window object
            gui.setVisible(true);                         // show it
        });
    }
}