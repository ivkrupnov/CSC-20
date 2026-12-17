//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
/*
 * ============================================================================
 *  Main8.java (Iteration Example 2 - GUI-2)  -  starts the traversal window
 * ============================================================================
 *  FILES : Main8.java (start here) -> BinaryTreeGUI1.java (window)
 *          -> BinaryTree2.java (traversals) + TreeData2.java (the letters).
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/Iteration Example 2 - Tree Traversal GUI-2"
 *    javac -d out src/*.java
 *    java -cp out Main8
 *
 *  GUI-2 vs GUI: here TreeData2 has a public field and NO getTree() method,
 *    so BinaryTreeGUI1 reads TreeData2.tree directly (fixed: the original
 *    GUI-2 file still called getTree() and did not compile).
 * ============================================================================
 */

import javax.swing.SwingUtilities;                        // helper to run code on Swing's event thread

public class Main8 {

    public static void main(String[] args) {              // entry point

        SwingUtilities.invokeLater(() -> {                // Swing GUIs must be created on the event-dispatch thread
            BinaryTreeGUI1 gui = new BinaryTreeGUI1();      // build the window object
            gui.setVisible(true);                         // show it
        });
    }
}