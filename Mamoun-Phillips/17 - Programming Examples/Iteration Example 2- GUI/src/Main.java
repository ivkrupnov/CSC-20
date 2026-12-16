//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
/*
 * ============================================================================
 *  Main.java (Iteration Example 2 - GUI)  -  starts the traversal window
 * ============================================================================
 *  FILES : Main.java (start here) -> BinaryTreeGUI.java (window)
 *          -> BinaryTree.java (traversals) + TreeData.java (the letters).
 *
 *  HOW TO RUN IN VS CODE
 *    1. File > Open Folder... and pick this example's folder (with src/).
 *       Open ONE example folder at a time: several examples have a "Main".
 *    2. Open src/Main.java and click "Run" above main().
 *    3. Click Preorder / Inorder / Postorder / Reset in the window.
 *
 *  HOW TO RUN IN A TERMINAL
 *    cd src
 *    javac *.java
 *    java Main
 *
 *  NOTE for the "GUI-2" copy: its TreeData has a public field and NO
 *    getTree() method, so BinaryTreeGUI does not compile there. Fix: in
 *    BinaryTreeGUI.java replace TreeData.getTree() with TreeData.tree.
 * ============================================================================
 */

import javax.swing.SwingUtilities;                        // helper to run code on Swing's event thread

public class Main {

    public static void main(String[] args) {              // entry point

        SwingUtilities.invokeLater(() -> {                // Swing GUIs must be created on the event-dispatch thread
            BinaryTreeGUI gui = new BinaryTreeGUI();      // build the window object
            gui.setVisible(true);                         // show it
        });
    }
}