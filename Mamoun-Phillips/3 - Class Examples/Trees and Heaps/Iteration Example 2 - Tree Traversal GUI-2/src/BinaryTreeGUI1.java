/*
 * ============================================================================
 *  BinaryTreeGUI1.java (Iteration Example 2)  -  window that draws the tree
 *  and shows the visit order for each traversal
 * ============================================================================
 *  Start the program from Main8.java (it creates this window).
 *
 *  LAYOUT : NORTH = heading, CENTER = tree drawing + output box,
 *           SOUTH = 4 buttons + status line.
 *
 *  WHAT HAPPENS ON A BUTTON CLICK
 *    Preorder  -> showTraversal("PREORDER", rule, tree.getPreOrder())
 *    Inorder   -> showTraversal("INORDER", rule, tree.getInOrder())
 *    Postorder -> showTraversal("POSTORDER", rule, tree.getPostOrder())
 *    Reset     -> clears the output box and the status line
 *
 *  OUTPUT for {A..G}: Preorder A B D E C F G, Inorder D B E A F C G,
 *                     Postorder D E B F G C A
 *
 *  LIMITATION : TreeDrawingPanel has fixed x/y positions for exactly
 *               7 nodes (3 levels). More than 7 letters in TreeData2 would
 *               throw ArrayIndexOutOfBoundsException while drawing.
 *
 *  GUI-2 NOTE : in this copy TreeData2 has a public field and no getter, so
 *               the constructor reads TreeData2.tree directly. (The GUI copy
 *               calls TreeData1.getTree(). The original GUI-2 file still
 *               called getTree() and did not compile; that line is fixed.)
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/Iteration Example 2 - Tree Traversal GUI-2"
 *    javac -d out src/*.java
 *    java -cp out Main8
 * ============================================================================
 */
import javax.swing.*;                                     // JFrame, JPanel, JButton, JLabel, JTextArea
import java.awt.*;                                        // layouts, Color, Font, Graphics2D

public class BinaryTreeGUI1 extends JFrame {               // this class IS the window

    private BinaryTree2 tree;                              // traversal logic + data
    private JTextArea outputArea;                         // shows name, rule and visit order
    private JLabel statusLabel;                           // one-line status at the bottom

    // Constructor: loads the data and builds every component.
    public BinaryTreeGUI1() {

        // Load tree data from the separate data source
        tree = new BinaryTree2(TreeData2.tree);            // the BinaryTree2 object is created HERE (reads the public field)

        setTitle("Binary Tree Traversal Application");   // window title
        setSize(700, 600);                                // width x height
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   // closing the window ends the program
        setLocationRelativeTo(null);                      // center on screen

        // Main layout
        setLayout(new BorderLayout(10, 10));              // 10 px gaps between regions

        // Heading
        JLabel heading = new JLabel(
                "Binary Tree Traversal",
                SwingConstants.CENTER                     // center the text
        );

        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setBorder(
                BorderFactory.createEmptyBorder(15, 10, 10, 10) // padding: top, left, bottom, right
        );

        add(heading, BorderLayout.NORTH);

        // Center panel displays the tree
        JPanel treePanel = new TreeDrawingPanel();        // inner class below does the drawing
        treePanel.setPreferredSize(new Dimension(650, 220));
        treePanel.setBorder(
                BorderFactory.createTitledBorder("Tree Structure")
        );

        // Output area
        outputArea = new JTextArea(5, 40);                // 5 rows x 40 columns
        outputArea.setEditable(false);                    // read-only
        outputArea.setFont(new Font("Monospaced", Font.BOLD, 18));
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(
                BorderFactory.createTitledBorder("Traversal Output")
        );

        // Combine tree drawing and output
        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        centerPanel.add(treePanel, BorderLayout.CENTER);  // drawing on top
        centerPanel.add(scrollPane, BorderLayout.SOUTH);  // output below it

        add(centerPanel, BorderLayout.CENTER);

        // Buttons
        JButton preOrderButton = new JButton("Preorder");
        JButton inOrderButton = new JButton("Inorder");
        JButton postOrderButton = new JButton("Postorder");
        JButton resetButton = new JButton("Reset");

        preOrderButton.addActionListener(e ->             // CLICK "Preorder"
                showTraversal(
                        "PREORDER",
                        "Root -> Left -> Right",
                        tree.getPreOrder()                // "A B D E C F G"
                )
        );

        inOrderButton.addActionListener(e ->              // CLICK "Inorder"
                showTraversal(
                        "INORDER",
                        "Left -> Root -> Right",
                        tree.getInOrder()                 // "D B E A F C G"
                )
        );

        postOrderButton.addActionListener(e ->            // CLICK "Postorder"
                showTraversal(
                        "POSTORDER",
                        "Left -> Right -> Root",
                        tree.getPostOrder()               // "D E B F G C A"
                )
        );

        resetButton.addActionListener(e -> {              // CLICK "Reset"
            outputArea.setText("");                       // clear output
            statusLabel.setText("Select a traversal algorithm."); // restore status (label exists by click time)
        });

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 12, 12) // buttons in a centered row
        );

        buttonPanel.add(preOrderButton);
        buttonPanel.add(inOrderButton);
        buttonPanel.add(postOrderButton);
        buttonPanel.add(resetButton);

        // Bottom area
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(buttonPanel, BorderLayout.CENTER);

        statusLabel = new JLabel(
                "Select a traversal algorithm.",
                SwingConstants.CENTER
        );

        statusLabel.setBorder(
                BorderFactory.createEmptyBorder(5, 5, 10, 5)
        );

        bottomPanel.add(statusLabel, BorderLayout.SOUTH); // status under the buttons
        add(bottomPanel, BorderLayout.SOUTH);
    }

    // Display the selected traversal result
    // Inputs: traversal name, its rule, and the visit order string.
    private void showTraversal(
            String name,
            String rule,
            String result
    ) {

        outputArea.setText(
                name + "\n\n" +                           // e.g. "INORDER"
                        "Rule: " + rule + "\n\n" +        // e.g. "Left -> Root -> Right"
                        "Visit order: " + result          // e.g. "D B E A F C G"
        );

        statusLabel.setText(name + " traversal completed.");
    }

    // Inner class draws the binary tree
    // (inner = non-static, so it can read the outer class's 'tree' field)
    private class TreeDrawingPanel extends JPanel {

        public TreeDrawingPanel() {
            setBackground(Color.WHITE);
        }

        @Override
        protected void paintComponent(Graphics g) {       // Swing calls this whenever the panel needs drawing
            super.paintComponent(g);                      // clear the background

            Graphics2D g2 = (Graphics2D) g.create();      // private copy of the graphics context

            try {
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,  // smooth lines and circles
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                char[] data = tree.getTree();             // the letters to draw

                int width = getWidth();                   // current panel width (changes on resize)
                int rootX = width / 2;                    // root in the middle
                int rootY = 40;

                int[] x = {                               // fixed x positions for indexes 0..6
                        rootX,                            // 0: root
                        rootX - width / 4,                // 1: left child
                        rootX + width / 4,                // 2: right child
                        rootX - width * 3 / 8,            // 3..6: grandchildren
                        rootX - width / 8,
                        rootX + width / 8,
                        rootX + width * 3 / 8
                };

                int[] y = {                               // y positions: level 0, 1, 1, 2, 2, 2, 2
                        rootY, 100, 100, 165, 165, 165, 165
                };

                // Draw parent-child connections first
                g2.setColor(Color.GRAY);
                g2.setStroke(new BasicStroke(2));         // 2 px lines

                for (int i = 0; i < data.length; i++) {   // every node

                    int left = 2 * i + 1;                 // left child index
                    int right = 2 * i + 2;                // right child index

                    if (left < data.length) {             // left child exists
                        g2.drawLine(
                                x[i], y[i],
                                x[left], y[left]
                        );
                    }

                    if (right < data.length) {            // right child exists
                        g2.drawLine(
                                x[i], y[i],
                                x[right], y[right]
                        );
                    }
                }

                // Draw the nodes
                for (int i = 0; i < data.length; i++) {   // drawn AFTER the lines so circles sit on top

                    int radius = 36;                      // (actually the diameter in pixels)

                    g2.setColor(new Color(219, 234, 254)); // light blue fill
                    g2.fillOval(
                            x[i] - radius / 2,            // top-left corner so the circle is centered on (x, y)
                            y[i] - radius / 2,
                            radius,
                            radius
                    );

                    g2.setColor(new Color(37, 99, 235));  // blue outline
                    g2.setStroke(new BasicStroke(2));          // 2-pixel-thick line

                    g2.drawOval(                               // draw the circle's outline (same box as the fill)
                            x[i] - radius / 2,
                            y[i] - radius / 2,
                            radius,
                            radius
                    );

                    g2.setFont(new Font("Arial", Font.BOLD, 16));
                    g2.setColor(new Color(29, 78, 216));

                    FontMetrics fm = g2.getFontMetrics(); // measures text so it can be centered

                    g2.drawString(
                            String.valueOf(data[i]),      // char -> String, e.g. "A"
                            x[i] - fm.stringWidth(
                                    String.valueOf(data[i])
                            ) / 2,                        // center horizontally
                            y[i] + fm.getAscent() / 3     // roughly center vertically
                    );
                }

            } finally {
                g2.dispose();                             // always release the graphics copy
            }
        }
    }
}