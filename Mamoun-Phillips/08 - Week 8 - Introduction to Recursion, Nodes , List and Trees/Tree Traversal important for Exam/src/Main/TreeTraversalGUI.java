/*
 * ============================================================================
 *  TreeTraversalGUI.java  (package Main)  -  Animated BST traversal visualizer
 * ============================================================================
 *  HOW TO RUN IN VS CODE
 *    1. File > Open Folder... and pick "Tree Traversal important for Exam"
 *       (the folder that contains src/).
 *    2. Open src/Main/TreeTraversalGUI.java and click "Run" above main().
 *    3. A window opens with the example tree 8, 3, 10, 1, 6 already built.
 *       Click "In-order (LNR)" / "Pre-order (NLR)" / "Post-order (LRN)" to
 *       watch the nodes light up one by one.
 *
 *  HOW TO RUN IN A TERMINAL
 *    cd "Tree Traversal important for Exam/src"
 *    javac Main/TreeTraversalGUI.java
 *    java Main.TreeTraversalGUI
 *
 *  WHAT HAPPENS ON A BUTTON CLICK (common exam question)
 *    "Insert"           -> insertFromField() -> insertRec()  (new Node created)
 *    "Reset example"    -> resetExample()    -> rebuilds 8, 3, 10, 1, 6
 *    "Clear tree"       -> clearTree()       -> root = null
 *    "In-order (LNR)"   -> startTraversal("In-order")  -> inOrder() fills a
 *                          list, then the Swing Timer calls nextStep() every
 *                          650 ms to highlight one node at a time.
 *    "Stop"             -> stopAnimation()   -> timer stops
 *
 *  WHERE OBJECTS LIVE
 *    root (field)           : the BST itself (Node objects on the heap)
 *    traversalSteps (List)  : the visit order, e.g. [1, 3, 6, 8, 10]
 *    visitedKeys (Set)      : keys already highlighted blue
 *    TreePanel              : the JPanel that draws the circles and lines
 *
 *  BIG-O : insert O(h); each traversal O(n); contains O(h);
 *          countNodes / treeDepth O(n); one repaint draws all n nodes O(n).
 * ============================================================================
 */
package Main;                                             // file is in folder src/Main

// Swing provides window and UI components such as JFrame, JButton, and Timer.
import javax.swing.*;                                     // JFrame, JPanel, JButton, JLabel, Timer, ...
import javax.swing.border.EmptyBorder;                    // padding around panels
// AWT supplies layouts, fonts, colors, coordinates, and drawing tools.
import java.awt.*;                                        // BorderLayout, Color, Font, Graphics2D, Point, ...
import java.awt.event.ActionEvent;                        // the event object passed to listeners
// Collections hold the traversal order, visited numbers, and node positions.
import java.util.ArrayList;                               // resizable list (traversal order)
import java.util.HashSet;                                 // set with O(1) contains (visited keys)
import java.util.IdentityHashMap;                         // map keyed by object identity (node -> point)
import java.util.List;                                    // List interface
import java.util.Map;                                     // Map interface
import java.util.Set;                                     // Set interface

/**
 * Binary Search Tree (BST) visualizer built with Java Swing.
 *
 * What the program does:
 * 1. Stores integers in a BST (smaller numbers left, larger numbers right).
 * 2. Draws the tree in a window so you can see each parent/child connection.
 * 3. Animates the three common depth-first traversals.
 *
 * This class extends JFrame, meaning it IS the application's main window.
 * Eclipse: right-click this file and choose Run As > Java Application.
 * VS Code: click "Run" above main() at the bottom of this file.
 *
 * Note: This is a regular BST, NOT a self-balancing tree. Adding numbers in
 * sorted order can make a long chain. That is the correct BST structure.
 */
public class TreeTraversalGUI extends JFrame {            // inheritance: this class IS-A JFrame (window)
    // The same Node and BST insertion logic as the original example.
    // Each tree node contains one integer plus links to its two children.
    // A missing child is represented by null.
    static class Node {
        int key;                                          // stored number
        Node left, right;                                 // children, default null

        // Constructor: create one node holding the supplied number.
        Node(int key) {
            this.key = key;                               // left/right stay null automatically
        }
    }

    // root is the top of the tree; when null, the tree is empty.
    private Node root;
    // Components that users see in the window.
    private final TreePanel treePanel = new TreePanel();  // custom drawing area (inner class below)
    private final JTextField numberField = new JTextField(8); // input box, about 8 chars wide
    private final JTextArea outputArea = new JTextArea(3, 30); // read-only result box, 3 rows x 30 cols
    private final JLabel statusLabel = new JLabel("Choose a traversal to watch the tree being visited."); // status line
    // Animation state:
    // - visitedKeys: nodes already shown as visited (blue)
    // - traversalSteps: the complete sequence to animate, e.g. [1, 3, 6, 8, 10]
    private final Set<Integer> visitedKeys = new HashSet<>();
    private final List<Integer> traversalSteps = new ArrayList<>();
    // Swing Timer runs the next animation step after a short delay.
    // Unlike Thread.sleep(), it does not freeze the GUI between steps.
    private final Timer animationTimer;                   // assigned once in the constructor (final)
    // currentKey is the highlighted node (orange); stepIndex is our place
    // in traversalSteps; traversalName labels the current traversal.
    private Integer currentKey;                           // Integer (not int) so it can be null = none
    private int stepIndex;                                // index of the next step to show
    private String traversalName = "";                    // "In-order", "Pre-order" or "Post-order"

    /** Set up the main window, then load the original example numbers. */
    public TreeTraversalGUI() {
        // super(...) sets the title on the JFrame window.
        super("Binary Search Tree — Traversal Visualizer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   // closing the window ends the program
        setSize(1030, 680);                               // starting window size in pixels
        setMinimumSize(new Dimension(650, 480));          // user cannot shrink it below this
        setLocationRelativeTo(null);                      // null = center on the screen

        // Every 650 milliseconds, call nextStep to visit one more node.
        // this::nextStep is a method reference (a shorter event-handler form).
        animationTimer = new Timer(650, this::nextStep);
        buildInterface();                                 // create and place all components
        resetExample();                                   // build the 8, 3, 10, 1, 6 tree
    }

    /** Build the visible interface and arrange buttons, tree, and output. */
    private void buildInterface() {
        Color background = new Color(245, 248, 252);      // very light blue-gray (R, G, B)
        // BorderLayout places items in NORTH, CENTER, SOUTH, etc.
        // Here 14 is the vertical gap between those areas.
        JPanel main = new JPanel(new BorderLayout(0, 14));
        main.setBorder(new EmptyBorder(22, 22, 22, 22));  // 22 px padding on every side
        main.setBackground(background);                   // apply the background color
        setContentPane(main);                             // make this panel the window's content

        // TOP AREA: the heading and two rows of controls.
        JPanel top = new JPanel(new BorderLayout(0, 14));
        top.setOpaque(false);                             // transparent so the background shows
        main.add(top, BorderLayout.NORTH);                // put it at the top

        JLabel title = new JLabel("Binary Search Tree Visualizer"); // big heading
        title.setFont(new Font("SansSerif", Font.BOLD, 25)); // bold, 25 pt
        title.setForeground(new Color(29, 49, 76));       // dark navy text
        top.add(title, BorderLayout.NORTH);

        // FlowLayout arranges controls left to right, wrapping if needed.
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 9, 5));
        controls.setOpaque(false);
        controls.add(new JLabel("Insert number:"));       // label in front of the input box
        numberField.setFont(new Font("SansSerif", Font.PLAIN, 15));
        // Pressing Enter in the input field inserts a number.
        // e -> ... is a lambda expression for handling the user's action.
        numberField.addActionListener(e -> insertFromField());
        controls.add(numberField);
        // Each button calls its matching method when clicked.
        controls.add(button("Insert", e -> insertFromField()));     // click -> insertFromField()
        controls.add(button("Reset example", e -> resetExample())); // click -> resetExample()
        controls.add(button("Clear tree", e -> clearTree()));       // click -> clearTree()
        top.add(controls, BorderLayout.CENTER);

        // A second row of buttons starts or stops a traversal animation.
        JPanel traversals = new JPanel(new FlowLayout(FlowLayout.LEFT, 9, 0));
        traversals.setOpaque(false);
        traversals.add(new JLabel("Traverse:"));
        traversals.add(button("In-order (LNR)", e -> startTraversal("In-order")));   // click -> startTraversal
        traversals.add(button("Pre-order (NLR)", e -> startTraversal("Pre-order")));
        traversals.add(button("Post-order (LRN)", e -> startTraversal("Post-order")));
        traversals.add(button("Stop", e -> stopAnimation()));                       // click -> stopAnimation
        top.add(traversals, BorderLayout.SOUTH);

        // CENTER AREA: draw the tree inside scrollbars, useful for large trees.
        JScrollPane treeScroll = new JScrollPane(treePanel);
        treeScroll.setBorder(BorderFactory.createLineBorder(new Color(213, 223, 235))); // thin border
        treeScroll.getVerticalScrollBar().setUnitIncrement(18);   // scroll speed (px per wheel click)
        treeScroll.getHorizontalScrollBar().setUnitIncrement(18);
        main.add(treeScroll, BorderLayout.CENTER);        // CENTER takes all remaining space

        // BOTTOM AREA: status message, sequence of visited numbers, and legend.
        JPanel bottom = new JPanel(new BorderLayout(0, 9));
        bottom.setOpaque(false);
        main.add(bottom, BorderLayout.SOUTH);

        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        statusLabel.setForeground(new Color(55, 72, 95));
        bottom.add(statusLabel, BorderLayout.NORTH);

        // Users can read the traversal result but cannot type into it.
        outputArea.setEditable(false);
        outputArea.setLineWrap(true);                     // wrap long lines
        outputArea.setWrapStyleWord(true);                // wrap at word boundaries
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 15));
        outputArea.setBackground(Color.WHITE);
        outputArea.setBorder(new EmptyBorder(10, 12, 10, 12)); // inner padding
        bottom.add(new JScrollPane(outputArea), BorderLayout.CENTER);

        JLabel legend = new JLabel("White = not visited     Blue = visited     Orange = current node");
        legend.setFont(new Font("SansSerif", Font.PLAIN, 12));
        legend.setForeground(new Color(86, 104, 127));
        bottom.add(legend, BorderLayout.SOUTH);
    }

    /** Helper: make a consistently styled button with an action to run. */
    private JButton button(String text, java.awt.event.ActionListener action) {
        JButton button = new JButton(text);               // create the button object
        button.setFont(new Font("SansSerif", Font.PLAIN, 13));
        button.setFocusPainted(false);                    // hide the focus rectangle
        button.addActionListener(action);                 // register what runs on click
        return button;                                    // caller adds it to a panel
    }

    // Original BST rule: smaller values go left, larger values go right.
    /**
     * Insert key into the subtree whose root is node.
     * Returns the subtree root so parent links can be updated recursively.
     */
    private Node insertRec(Node node, int key) {
        // Base case: found an empty position, so create the new leaf.
        if (node == null) return new Node(key);
        // Recursive case: follow the BST rule to choose left or right.
        if (key < node.key) node.left = insertRec(node.left, key);
        else if (key > node.key) node.right = insertRec(node.right, key);
        return node; // Duplicate values are ignored.
    }

    /** Check whether a number already exists, without changing the tree. */
    // Iterative BST search: O(h). Same idea as binary search on an array.
    private boolean contains(Node node, int key) {
        while (node != null) {                            // stop when we fall off the tree
            if (key == node.key) return true;             // found it
            // The ?: operator chooses left if smaller, otherwise right.
            node = key < node.key ? node.left : node.right;
        }
        return false;                                     // reached null -> not in the tree
    }

    /** Read the number box, validate it, and add a new BST node. */
    // Runs when the user clicks "Insert" or presses Enter in the box.
    private void insertFromField() {
        // trim() removes spaces before/after the user's input.
        String input = numberField.getText().trim();
        try {
            // Convert text such as "42" to int 42; invalid text throws an error.
            int key = Integer.parseInt(input);
            // Duplicate keys are not added to this BST.
            if (contains(root, key)) {
                statusLabel.setText(key + " is already in the tree (duplicates are ignored).");
                return;                                   // leave without changing the tree
            }
            // A changed tree means any previous traversal highlighting is stale.
            stopTimerAndClearHighlight();
            // Save the returned root (important when inserting into an empty tree).
            root = insertRec(root, key);
            numberField.setText("");                      // clear the input box
            outputArea.setText("");                       // clear the old traversal text
            statusLabel.setText("Inserted " + key + ". Select a traversal to see the order.");
            refreshTree();                                // resize and redraw the panel
        // Show a friendly message instead of crashing on non-integer input.
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid whole number.",
                    "Invalid number", JOptionPane.WARNING_MESSAGE); // popup warning dialog
        }
    }

    /** Replace the current tree with the original example BST. */
    private void resetExample() {
        stopTimerAndClearHighlight();                     // cancel any running animation
        root = null;                                      // drop the old tree (garbage collected)
        // Insertion order affects the shape: this is NOT auto-balanced.
        int[] values = {8, 3, 10, 1, 6};
        for (int value : values) root = insertRec(root, value); // insert each value
        numberField.setText("");
        outputArea.setText("Starting values: 8, 3, 10, 1, 6");
        statusLabel.setText("Example tree restored. Choose a traversal.");
        refreshTree();                                    // redraw
    }

    /** Remove all nodes so the user can build a new tree from scratch. */
    private void clearTree() {
        stopTimerAndClearHighlight();
        root = null;                                      // empty tree
        outputArea.setText("");
        statusLabel.setText("Tree cleared. Insert a number to get started.");
        refreshTree();                                    // panel shows "The tree is empty"
    }

    // These are the same three recursive traversal orders as in the example.
    // Instead of printing, each one ADDS the key to the 'order' list.
    /** In-order (LNR): visit LEFT subtree, NODE, then RIGHT subtree.
     * For a BST, this always produces numbers in ascending order.
     */
    private void inOrder(Node node, List<Integer> order) {
        if (node != null) {                               // base case: null -> return
            inOrder(node.left, order);                    // L
            order.add(node.key);                          // N
            inOrder(node.right, order);                   // R
        }
    }

    /** Pre-order (NLR): visit NODE, then LEFT subtree, then RIGHT subtree. */
    private void preOrder(Node node, List<Integer> order) {
        if (node != null) {
            order.add(node.key);                          // N
            preOrder(node.left, order);                   // L
            preOrder(node.right, order);                  // R
        }
    }

    /** Post-order (LRN): visit LEFT subtree, RIGHT subtree, then NODE. */
    private void postOrder(Node node, List<Integer> order) {
        if (node != null) {
            postOrder(node.left, order);                  // L
            postOrder(node.right, order);                 // R
            order.add(node.key);                          // N
        }
    }

    /** Build the sequence for the selected traversal, then animate it. */
    private void startTraversal(String name) {
        stopTimerAndClearHighlight();                     // reset colors from a previous run
        if (root == null) {                               // EDGE CASE: nothing to traverse
            statusLabel.setText("The tree is empty. Insert a number first.");
            outputArea.setText("");
            return;
        }

        traversalName = name;                             // remember which one for the status text
        // First compute the full order. The timer will reveal it one key at a time.
        traversalSteps.clear();
        // Select which recursive algorithm fills traversalSteps.
        switch (name) {
            case "In-order": inOrder(root, traversalSteps); break;
            case "Pre-order": preOrder(root, traversalSteps); break;
            case "Post-order": postOrder(root, traversalSteps); break;
            default: throw new IllegalArgumentException("Unknown traversal: " + name);
        }
        stepIndex = 0;                                    // start at the first step
        outputArea.setText(name + ": ");                  // e.g. "In-order: "
        statusLabel.setText("Starting " + name.toLowerCase() + " traversal...");
        // The first node appears on the timer's next tick.
        animationTimer.start();
    }

    /** Called automatically on every timer tick during an animation. */
    private void nextStep(ActionEvent event) {
        if (stepIndex >= traversalSteps.size()) {         // safety: nothing left to show
            animationTimer.stop();
            return;
        }
        // Read the next number from the precomputed visit order.
        int key = traversalSteps.get(stepIndex);
        currentKey = key;                                 // autoboxed int -> Integer; drawn orange
        // Mark this key visited so the drawing uses the visited color.
        visitedKeys.add(key);
        // Add the number to the on-screen sequence; arrows separate entries.
        outputArea.append((stepIndex == 0 ? "" : "  →  ") + key);
        stepIndex++;                                      // move to the next step
        statusLabel.setText(traversalName + ": visiting " + key + " (" + stepIndex
                + " of " + traversalSteps.size() + ")");
        // Ask Swing to redraw the tree using the latest highlight colors.
        treePanel.repaint();
        if (stepIndex == traversalSteps.size()) {         // that was the last node
            animationTimer.stop();
            statusLabel.setText(traversalName + " complete — " + stepIndex + " nodes visited.");
        }
    }

    /** Pause the animation when Stop is clicked; keep current highlights. */
    private void stopAnimation() {
        if (animationTimer.isRunning()) {                 // only if an animation is in progress
            animationTimer.stop();
            statusLabel.setText("Traversal stopped.");
        }
    }

    /** Cancel old animation and return every node to its default appearance. */
    private void stopTimerAndClearHighlight() {
        animationTimer.stop();                            // stop ticking
        visitedKeys.clear();                              // no node is blue
        currentKey = null;                                // no node is orange
        stepIndex = 0;
        traversalSteps.clear();
        treePanel.repaint();                              // redraw all nodes white
    }

    /** Count nodes recursively: 1 for this node plus both subtrees. */
    private int countNodes(Node node) {
        if (node == null) return 0;                       // empty subtree has 0 nodes
        return 1 + countNodes(node.left) + countNodes(node.right);
    }

    /** Find the number of levels on the longest path from this node down. */
    private int treeDepth(Node node) {
        if (node == null) return 0;                       // empty subtree has height 0
        // The deepest child determines the total height.
        return 1 + Math.max(treeDepth(node.left), treeDepth(node.right));
    }

    /** Resize the drawing area to fit more nodes/levels, then redraw it. */
    private void refreshTree() {
        int nodes = countNodes(root);                     // how many circles
        int depth = treeDepth(root);                      // how many levels
        // Width grows with the node count so adjacent circles do not overlap.
        int width = Math.max(950, 110 + Math.max(0, nodes - 1) * 82);
        // Height grows with the deepest level in the tree.
        int height = Math.max(310, 120 + Math.max(0, depth - 1) * 100);
        treePanel.setPreferredSize(new Dimension(width, height)); // tells the scroll pane the size
        treePanel.revalidate();                           // recompute layout / scrollbars
        treePanel.repaint();                              // request paintComponent()
    }

    /**
     * Custom JPanel that draws the tree. Swing calls paintComponent whenever
     * the panel is exposed, resized, or repaint() is requested.
     */
    private class TreePanel extends JPanel {              // inner (non-static) class: can read root, visitedKeys
        // Sizes in pixels: circles have diameter 48, and node centers are
        // separated by 82 pixels horizontally and 100 pixels vertically.
        private static final int NODE_RADIUS = 24;
        private static final int H_SPACING = 82;
        private static final int V_SPACING = 100;

        TreePanel() {
            setBackground(Color.WHITE);                   // white drawing canvas
        }

        // Override JPanel's standard drawing method with our tree drawing.
        @Override
        protected void paintComponent(Graphics graphics) {
            // Erase the previous frame before drawing a new one.
            super.paintComponent(graphics);
            // Create a copy of the graphics context for our own styling.
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); // smooth edges
            try {
                // Nothing to draw yet: center a short message on the panel.
                if (root == null) {
                    g.setColor(new Color(125, 140, 160));
                    g.setFont(new Font("SansSerif", Font.PLAIN, 18));
                    String message = "The tree is empty";
                    int textWidth = g.getFontMetrics().stringWidth(message); // text width in px
                    g.drawString(message, (getWidth() - textWidth) / 2, getHeight() / 2); // centered
                    return;                               // finally{} still runs
                }

                // Map each actual Node object to where its circle belongs.
                // IdentityHashMap uses object identity (not integer key equality).
                Map<Node, Point> positions = new IdentityHashMap<>();
                // A one-element array lets recursive calls share one counter.
                int[] index = {0};
                int count = countNodes(root);
                int firstX = (getWidth() - (count - 1) * H_SPACING) / 2; // center the whole row of slots
                // Step 1: calculate coordinates for every node.
                assignPositions(root, 0, index, firstX, positions);
                // Step 2: paint connecting lines BEFORE circles, keeping lines
                // behind the circles instead of crossing their labels.
                drawEdges(g, root, positions);
                drawNodes(g, root, positions);
            // Always release this copy of Graphics2D, including early returns.
            } finally {
                g.dispose();
            }
        }

        // Assign one horizontal slot per node in in-order sequence.
        // This prevents circles from overlapping, even in unbalanced trees.
        /**
         * In-order positioning: assign increasing X coordinates from left
         * to right, and a Y coordinate based on depth (root = level 0).
         * This is only a DISPLAY layout. It does not rebalance the actual BST.
         */
        private void assignPositions(Node node, int depth, int[] index,
                                     int firstX, Map<Node, Point> positions) {
            if (node == null) return;                     // base case
            // Place all smaller (left-subtree) nodes first.
            assignPositions(node.left, depth + 1, index, firstX, positions);
            // The current node gets the next horizontal slot.
            positions.put(node, new Point(firstX + index[0] * H_SPACING,
                    65 + depth * V_SPACING));             // y = 65 px top margin + one row per level
            // Move to the next slot for nodes visited after this one.
            index[0]++;
            assignPositions(node.right, depth + 1, index, firstX, positions);
        }

        /** Draw lines connecting every parent to its existing children. */
        private void drawEdges(Graphics2D g, Node node, Map<Node, Point> positions) {
            if (node == null) return;                     // base case
            Point parent = positions.get(node);           // this node's center
            g.setStroke(new BasicStroke(2.5f));           // line thickness
            g.setColor(new Color(173, 190, 210));         // light gray-blue lines
            // Draw the left branch (if present) and recurse into it.
            if (node.left != null) {
                Point child = positions.get(node.left);
                g.drawLine(parent.x, parent.y, child.x, child.y);
                drawEdges(g, node.left, positions);
            }
            // Draw the right branch (if present) and recurse into it.
            if (node.right != null) {
                Point child = positions.get(node.right);
                g.drawLine(parent.x, parent.y, child.x, child.y);
                drawEdges(g, node.right, positions);
            }
        }

        /** Draw a colored circle and centered number for each node. */
        private void drawNodes(Graphics2D g, Node node, Map<Node, Point> positions) {
            if (node == null) return;                     // base case
            Point point = positions.get(node);            // where to draw this node
            // Node colors depend on whether it is current, visited, or untouched.
            boolean isCurrent = currentKey != null && currentKey == node.key; // Integer unboxed for ==
            boolean isVisited = visitedKeys.contains(node.key);
            // Ternary expressions choose the fill and outline colors.
            // Priority: orange current node, then blue visited node, else white.
            Color fill = isCurrent ? new Color(255, 180, 77)
                    : isVisited ? new Color(85, 148, 226) : Color.WHITE;
            Color outline = isCurrent ? new Color(190, 109, 15)
                    : isVisited ? new Color(52, 112, 193) : new Color(72, 103, 147);

            g.setColor(fill);
            // Draw the filled circle, then its border.
            g.fillOval(point.x - NODE_RADIUS, point.y - NODE_RADIUS,
                    NODE_RADIUS * 2, NODE_RADIUS * 2);    // (x, y) is the top-left of the bounding box
            g.setColor(outline);
            g.setStroke(new BasicStroke(2.5f));
            g.drawOval(point.x - NODE_RADIUS, point.y - NODE_RADIUS,
                    NODE_RADIUS * 2, NODE_RADIUS * 2);

            // Convert the number to text and use font metrics to center it.
            String label = String.valueOf(node.key);
            g.setFont(new Font("SansSerif", Font.BOLD, 15));
            FontMetrics metrics = g.getFontMetrics();
            int textX = point.x - metrics.stringWidth(label) / 2;                       // center horizontally
            int textY = point.y + (metrics.getAscent() - metrics.getDescent()) / 2;     // center vertically
            g.setColor(isVisited && !isCurrent ? Color.WHITE : new Color(30, 49, 74));  // white text on blue
            g.drawString(label, textX, textY);

            // Recursively draw all descendants in the same way.
            drawNodes(g, node.left, positions);
            drawNodes(g, node.right, positions);
        }
    }

    /** Java entry point: open the Swing GUI on its event-dispatch thread. */
    public static void main(String[] args) {
        // invokeLater makes GUI creation thread-safe for Swing.
        SwingUtilities.invokeLater(() -> new TreeTraversalGUI().setVisible(true)); // create the window object, show it
    }
}
