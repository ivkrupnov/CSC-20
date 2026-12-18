/*
 * BinaryTreeGUI1 (Iteration Example 2) - the window: draws the 7-node tree, and each button
 * shows that traversal's rule and visit order. It reads the public field TreeData2.tree (no getter in this copy).
 * No main() here: run Main8.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/Iteration Example 2 - Tree Traversal GUI-2"
 *   javac -d out src/*.java
 *   java -cp out Main8
 */

import javax.swing.*;
import java.awt.*;

public class BinaryTreeGUI1 extends JFrame {                   // this class IS the window

    private BinaryTree2 tree;
    private JTextArea outputArea;
    private JLabel statusLabel;

    public BinaryTreeGUI1() {

        // Load tree data from the separate data source
        tree = new BinaryTree2(TreeData2.tree);                // the BinaryTree2 object is created here

        setTitle("Binary Tree Traversal Application");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main layout
        setLayout(new BorderLayout(10, 10));

        // Heading
        JLabel heading = new JLabel(
                "Binary Tree Traversal",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setBorder(
                BorderFactory.createEmptyBorder(15, 10, 10, 10)
        );

        add(heading, BorderLayout.NORTH);

        // Center panel displays the tree
        JPanel treePanel = new TreeDrawingPanel();             // inner class below does the drawing
        treePanel.setPreferredSize(new Dimension(650, 220));
        treePanel.setBorder(
                BorderFactory.createTitledBorder("Tree Structure")
        );

        // Output area
        outputArea = new JTextArea(5, 40);
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.BOLD, 18));
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(
                BorderFactory.createTitledBorder("Traversal Output")
        );

        // Combine tree drawing and output
        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        centerPanel.add(treePanel, BorderLayout.CENTER);
        centerPanel.add(scrollPane, BorderLayout.SOUTH);

        add(centerPanel, BorderLayout.CENTER);

        // Buttons
        JButton preOrderButton = new JButton("Preorder");
        JButton inOrderButton = new JButton("Inorder");
        JButton postOrderButton = new JButton("Postorder");
        JButton resetButton = new JButton("Reset");

        preOrderButton.addActionListener(e ->
                showTraversal(
                        "PREORDER",
                        "Root -> Left -> Right",
                        tree.getPreOrder()
                )
        );

        inOrderButton.addActionListener(e ->
                showTraversal(
                        "INORDER",
                        "Left -> Root -> Right",
                        tree.getInOrder()
                )
        );

        postOrderButton.addActionListener(e ->
                showTraversal(
                        "POSTORDER",
                        "Left -> Right -> Root",
                        tree.getPostOrder()
                )
        );

        resetButton.addActionListener(e -> {
            outputArea.setText("");
            statusLabel.setText("Select a traversal algorithm.");
        });

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 12, 12)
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

        bottomPanel.add(statusLabel, BorderLayout.SOUTH);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    // Display the selected traversal result
    private void showTraversal(
            String name,
            String rule,
            String result
    ) {

        outputArea.setText(
                name + "\n\n" +
                        "Rule: " + rule + "\n\n" +
                        "Visit order: " + result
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
        protected void paintComponent(Graphics g) {            // Swing calls this whenever the panel needs drawing
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            try {
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                char[] data = tree.getTree();

                int width = getWidth();
                int rootX = width / 2;
                int rootY = 40;

                int[] x = {                                    // fixed x positions for indexes 0..6
                        rootX,
                        rootX - width / 4,
                        rootX + width / 4,
                        rootX - width * 3 / 8,
                        rootX - width / 8,
                        rootX + width / 8,
                        rootX + width * 3 / 8
                };

                int[] y = {                                    // levels 0, 1, 1, 2, 2, 2, 2
                        rootY, 100, 100, 165, 165, 165, 165
                };

                // Draw parent-child connections first
                g2.setColor(Color.GRAY);
                g2.setStroke(new BasicStroke(2));

                for (int i = 0; i < data.length; i++) {

                    int left = 2 * i + 1;                      // left child index
                    int right = 2 * i + 2;                     // right child index

                    if (left < data.length) {
                        g2.drawLine(
                                x[i], y[i],
                                x[left], y[left]
                        );
                    }

                    if (right < data.length) {
                        g2.drawLine(
                                x[i], y[i],
                                x[right], y[right]
                        );
                    }
                }

                // Draw the nodes
                for (int i = 0; i < data.length; i++) {        // after the lines, so circles sit on top

                    int radius = 36;                           // (really the diameter)

                    g2.setColor(new Color(219, 234, 254));
                    g2.fillOval(
                            x[i] - radius / 2,
                            y[i] - radius / 2,
                            radius,
                            radius
                    );

                    g2.setColor(new Color(37, 99, 235));
                    g2.setStroke(new BasicStroke(2));

                    g2.drawOval(
                            x[i] - radius / 2,
                            y[i] - radius / 2,
                            radius,
                            radius
                    );

                    g2.setFont(new Font("Arial", Font.BOLD, 16));
                    g2.setColor(new Color(29, 78, 216));

                    FontMetrics fm = g2.getFontMetrics();

                    g2.drawString(
                            String.valueOf(data[i]),
                            x[i] - fm.stringWidth(
                                    String.valueOf(data[i])
                            ) / 2,
                            y[i] + fm.getAscent() / 3
                    );
                }

            } finally {
                g2.dispose();
            }
        }
    }
}