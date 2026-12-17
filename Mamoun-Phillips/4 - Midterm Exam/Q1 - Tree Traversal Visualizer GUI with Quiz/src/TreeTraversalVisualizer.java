/*
 * =====================================================================================
 *  TreeTraversalVisualizer.java  -  Midterm Q1: Binary Search Tree + traversal animation + quiz
 * =====================================================================================
 *  WHAT THIS PROGRAM DOES
 *    - Build a BINARY SEARCH TREE (BST) by typing integers, or load the sample 8,3,10,1,6.
 *    - Click In-Order / Pre-Order / Post-Order to compute the visit order, then step
 *      through it (Next Step) or animate it (Play). Orange = current, green = visited.
 *    - Quiz: 7 random values; you see In-Order + Pre-Order and must work out Post-Order.
 *
 *  DATA STRUCTURE: BINARY SEARCH TREE
 *    Each Node stores key + left child + right child. BST rule: everything in the LEFT
 *    subtree is smaller than the node, everything in the RIGHT subtree is larger.
 *    Sample tree (insert 8, 3, 10, 1, 6):
 *                 8
 *               /   \
 *              3     10
 *             / \
 *            1   6
 *    In-Order   (Left, Node, Right): 1 3 6 8 10   <- always SORTED for a BST
 *    Pre-Order  (Node, Left, Right): 8 3 1 6 10
 *    Post-Order (Left, Right, Node): 1 6 3 10 8
 *    EMPTY CHILD: each traversal starts with "if (node == null) return;" - reaching an
 *    empty child just returns to the caller (the BASE CASE of the recursion).
 *
 *  TIME COMPLEXITY (n nodes, h = height)
 *    insert / contains: O(h)  -> O(log n) if balanced, O(n) worst case (a straight line)
 *    each traversal:    O(n)  (every node visited once)
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/4 - Midterm Exam/Q1 - Tree Traversal Visualizer GUI with Quiz"
 *    javac -d out src/*.java
 *    java -cp out TreeTraversalVisualizer
 * =====================================================================================
 */
import javax.swing.*;                                              // Swing widgets (JFrame, JButton, JLabel, Timer ...)
import javax.swing.border.*;                                       // EmptyBorder, LineBorder, CompoundBorder
import java.awt.*;                                                 // layouts, Color, Font, Graphics2D, Point
import java.awt.event.*;                                           // event classes
import java.util.*;                                                // ArrayList, HashSet, HashMap, Random, Collections
import java.util.List;                                             // make "List" mean java.util.List (java.awt also has a List)

// =====================================================
// TREE TRAVERSAL VISUALIZER
// =====================================================
public class TreeTraversalVisualizer extends JFrame {             // this object IS the main window

    // -------------------------------------------------
    // 1. BST NODE
    // -------------------------------------------------
    static class Node {                                            // one node of the tree
        int key;                                                   // the value stored in the node
        Node left, right;                                          // references to the children (null = no child)

        Node(int key) {                                            // constructor: new leaf node
            this.key = key;                                        // left and right start as null automatically
        }
    }

    // -------------------------------------------------
    // 2. BINARY SEARCH TREE
    // -------------------------------------------------
    static class BinarySearchTree {
        Node root;                                                 // top node; null = empty tree

        /** Adds key if it is not already there. Returns false for duplicates. O(h). */
        boolean insert(int key) {
            if (contains(key)) return false;                       // BSTs here do not allow duplicates
            root = insertRec(root, key);                           // recursive insert starting at the root
            return true;
        }

        /** Recursive insert: go left if smaller, right if larger, until an empty spot (null). */
        private Node insertRec(Node node, int key) {
            if (node == null)                                      // BASE CASE: empty spot found
                return new Node(key);                              // the new node goes here

            if (key < node.key)                                    // smaller -> belongs in the LEFT subtree
                node.left = insertRec(node.left, key);             // re-link the (possibly new) left child
            else if (key > node.key)                               // larger -> belongs in the RIGHT subtree
                node.right = insertRec(node.right, key);

            return node;                                           // return this node so the parent keeps its link
        }

        /** Iterative BST search: returns true if key is in the tree. O(h). */
        boolean contains(int key) {
            Node current = root;                                   // start at the top

            while (current != null) {                              // stop when we fall off the tree
                if (key == current.key) return true;              // found it
                current = key < current.key                        // smaller -> go left, larger -> go right
                        ? current.left : current.right;
            }
            return false;                                          // reached null -> not in the tree
        }

        void clear() {
            root = null;                                           // drop the whole tree (garbage collector frees it)
        }

        // IN-ORDER: Left, Node, Right
        // Fills "result" with keys in visit order. O(n).
        void inOrder(Node node, List<Integer> result) {
            if (node == null) return;                              // empty child -> nothing to visit, go back

            inOrder(node.left, result);                            // 1. whole left subtree
            result.add(node.key);                                  // 2. this node
            inOrder(node.right, result);                           // 3. whole right subtree
        }

        // PRE-ORDER: Node, Left, Right
        void preOrder(Node node, List<Integer> result) {
            if (node == null) return;                              // base case

            result.add(node.key);                                  // 1. this node FIRST
            preOrder(node.left, result);                           // 2. left subtree
            preOrder(node.right, result);                          // 3. right subtree
        }

        // POST-ORDER: Left, Right, Node
        void postOrder(Node node, List<Integer> result) {
            if (node == null) return;                              // base case

            postOrder(node.left, result);                          // 1. left subtree
            postOrder(node.right, result);                         // 2. right subtree
            result.add(node.key);                                  // 3. this node LAST
        }
    }

    // -------------------------------------------------
    // 3. GUI COMPONENTS  (fields = the state of the window object)
    // -------------------------------------------------
    private final BinarySearchTree tree = new BinarySearchTree();  // the data structure being visualized

    private final TreePanel treePanel = new TreePanel();           // custom panel that draws the tree

    private final JTextField inputField = new JTextField(9);       // where you type a value to insert

    private final JLabel statusLabel =
            new JLabel("Build a tree or select a traversal.");     // messages to the user

    // Quiz mode: students reconstruct the BST from In-Order and Pre-Order.
    private final JLabel quizInfoLabel = new JLabel("Quiz: Select New Quiz to begin.");
    private final JLabel quizPostOrderLabel = new JLabel("Post-Order: Hidden");

    private boolean quizMode = false;                              // true while a quiz is active
    private boolean quizAnswerVisible = false;                     // true after "Show Answer"

    private final List<Integer> quizInOrder = new ArrayList<>();   // the quiz's three traversal results
    private final List<Integer> quizPreOrder = new ArrayList<>();
    private final List<Integer> quizPostOrder = new ArrayList<>();

    private JButton toggleAnswerButton;                            // Show/Hide Answer button

    private final JLabel algorithmLabel =
            new JLabel("Traversal: None");                         // which traversal + its rule

    private final JLabel resultLabel =
            new JLabel("Result: ");                                // visit order so far, e.g. "1 → 3 → 6"

    private final JLabel stepLabel =
            new JLabel("Step: 0 / 0");                             // progress counter

    private final JButton nextButton =
            new JButton("Next Step");

    private final JButton playButton =
            new JButton("Play Animation");

    private final JButton stopButton =
            new JButton("Stop");

    private final List<Integer> traversalOrder =
            new ArrayList<>();                                     // full visit order of the chosen traversal

    private int currentStep = -1;                                  // index into traversalOrder (-1 = not started)

    private String currentAlgorithm = "";                          // "In-Order", "Pre-Order" or "Post-Order"

    //private Timer animationTimer;
    private javax.swing.Timer animationTimer;                      // Swing timer that calls nextStep() repeatedly

    // -------------------------------------------------
    // 4. CONSTRUCTOR
    // -------------------------------------------------
    public TreeTraversalVisualizer() {

        setTitle("CSC 2- Dr. Mamoun Class- Binary Search Tree - Traversal Visualizer");

        setSize(1050, 760);                                        // starting window size
        setMinimumSize(new Dimension(800, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);            // closing ends the program
        setLocationRelativeTo(null);                               // centre on screen

        setLayout(new BorderLayout(10, 10));                       // NORTH / CENTER / SOUTH regions

        getContentPane().setBackground(
                new Color(240, 244, 248));                         // light background

        add(createHeader(), BorderLayout.NORTH);                   // title bar area
        add(createCenterPanel(), BorderLayout.CENTER);             // tree drawing + controls
        add(createBottomPanel(), BorderLayout.SOUTH);              // result / status labels

        loadSampleTree();                                          // start with 8, 3, 10, 1, 6
    }

    // -------------------------------------------------
    // 5. HEADER  (dark banner with title + subtitle)
    // -------------------------------------------------
    private JPanel createHeader() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(30, 45, 65));                // dark blue
        panel.setBorder(new EmptyBorder(15, 20, 15, 20));          // padding

        JLabel title = new JLabel(                             // big title text at the top
                "Practice for Midterm BINARY SEARCH TREE VISUALIZER- for Dr. Mamoun's class today");

        title.setForeground(Color.WHITE);                      // white text on the dark header
        title.setFont(new Font("Arial", Font.BOLD, 23));       // bold, 23 pt

        JLabel subtitle = new JLabel(                          // smaller line under the title
                "Understand In-Order, Pre-Order and Post-Order Traversals");

        subtitle.setForeground(new Color(200, 215, 230));      // light grey-blue text
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));   // plain, 13 pt

        JPanel textPanel = new JPanel(new GridLayout(2, 1));       // title above subtitle
        textPanel.setOpaque(false);                                // let the dark background show
        textPanel.add(title);
        textPanel.add(subtitle);

        panel.add(textPanel, BorderLayout.WEST);

        return panel;
    }

    // -------------------------------------------------
    // 6. CENTER PANEL  (tree drawing on the left, buttons on the right)
    // -------------------------------------------------
    private JPanel createCenterPanel() {

        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBackground(new Color(240, 244, 248));
        panel.setBorder(new EmptyBorder(10, 15, 10, 15));

        // Tree drawing area
        JScrollPane scrollPane = new JScrollPane(treePanel);       // scroll bars if the tree is wide

        scrollPane.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(
                        new Color(190, 200, 215)),
                "Binary Search Tree Structure"));

        panel.add(scrollPane, BorderLayout.CENTER);

        // Right-side controls
        JPanel controls = new JPanel();
        controls.setPreferredSize(new Dimension(245, 400));
        controls.setLayout(new BoxLayout(
                controls, BoxLayout.Y_AXIS));                      // one control under another

        controls.setBackground(Color.WHITE);
        controls.setBorder(new CompoundBorder(
                new LineBorder(new Color(210, 215, 225)),          // outer thin line
                new EmptyBorder(12, 12, 12, 12)));                 // inner padding

        JLabel insertTitle = sectionTitle("BUILD YOUR TREE");

        controls.add(insertTitle);
        controls.add(Box.createVerticalStrut(12));                 // 12 px gap

        controls.add(new JLabel("Enter an integer:"));         // label above the input box
        controls.add(Box.createVerticalStrut(5));
        controls.add(inputField);                              // the text box for a number
        controls.add(Box.createVerticalStrut(8));

        JButton insertButton = makeButton(                     // makeButton(text, color) builds a styled button
                "Insert Node", new Color(35, 120, 190));

        JButton sampleButton = makeButton(                     // fills in a ready-made example tree
                "Load Sample Tree", new Color(80, 110, 140));

        JButton resetButton = makeButton(                      // red: clears the whole tree
                "Reset Tree", new Color(190, 75, 75));

        controls.add(insertButton);                            // stack the three buttons with gaps
        controls.add(Box.createVerticalStrut(8));
        controls.add(sampleButton);
        controls.add(Box.createVerticalStrut(8));
        controls.add(resetButton);

        controls.add(Box.createVerticalStrut(22));             // bigger gap before the next section

        controls.add(sectionTitle("TRAVERSAL METHODS"));       // bold section heading
        controls.add(Box.createVerticalStrut(10));

        JButton inOrderButton = makeButton(
                "In-Order (LNR)", new Color(35, 145, 105));        // LNR = Left, Node, Right

        JButton preOrderButton = makeButton(
                "Pre-Order (NLR)", new Color(105, 95, 180));       // NLR = Node, Left, Right

        JButton postOrderButton = makeButton(
                "Post-Order (LRN)", new Color(200, 130, 45));      // LRN = Left, Right, Node

        controls.add(inOrderButton);                           // stack the traversal buttons
        controls.add(Box.createVerticalStrut(8));
        controls.add(preOrderButton);
        controls.add(Box.createVerticalStrut(8));
        controls.add(postOrderButton);

        controls.add(Box.createVerticalStrut(18));             // gap before the quiz section
        controls.add(sectionTitle("TRAVERSAL QUIZ"));
        controls.add(Box.createVerticalStrut(8));

        JButton newQuizButton = makeButton(                    // builds a random 7-node tree to practise on
                "New Quiz (7 Nodes)", new Color(35, 135, 145));

        toggleAnswerButton = makeButton(                       // shows / hides the quiz answer
                "Show Answer", new Color(125, 90, 165));

        controls.add(newQuizButton);                           // stack the quiz buttons
        controls.add(Box.createVerticalStrut(8));
        controls.add(toggleAnswerButton);

        controls.add(Box.createVerticalStrut(18));

        controls.add(sectionTitle("ANIMATION"));               // heading for the step-by-step controls
        controls.add(Box.createVerticalStrut(8));

        nextButton.setAlignmentX(Component.LEFT_ALIGNMENT);        // line up with the other controls
        playButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        stopButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        styleButton(nextButton, new Color(40, 125, 175));      // give each button its color
        styleButton(playButton, new Color(45, 150, 95));
        styleButton(stopButton, new Color(180, 80, 80));

        controls.add(nextButton);                              // Next = one step, Play = auto, Stop = pause
        controls.add(Box.createVerticalStrut(7));
        controls.add(playButton);
        controls.add(Box.createVerticalStrut(7));
        controls.add(stopButton);

        controls.add(Box.createVerticalStrut(12));

        JLabel legend = new JLabel(                                // Swing labels understand simple HTML
                "<html><b>Node colors</b><br><br>" +
                        "Blue: Not visited<br>" +
                        "Green: Visited node<br>" +
                        "Orange: Current node</html>");

        legend.setFont(new Font("Arial", Font.PLAIN, 12));
        controls.add(legend);

        panel.add(controls, BorderLayout.EAST);

        // Event handlers  (lambda "e -> method()" runs that method when the button is clicked)
        insertButton.addActionListener(e -> insertNode());     // Insert button -> add the typed number
        inputField.addActionListener(e -> insertNode());           // Enter key in the text box

        sampleButton.addActionListener(e -> loadSampleTree());  // build the ready-made example tree
        resetButton.addActionListener(e -> resetTree());       // empty the tree

        inOrderButton.addActionListener(                       // each traversal button starts the animation
                e -> startTraversal("In-Order"));

        preOrderButton.addActionListener(
                e -> startTraversal("Pre-Order"));

        postOrderButton.addActionListener(
                e -> startTraversal("Post-Order"));

        newQuizButton.addActionListener(e -> generateQuiz());  // random 7-node quiz tree
        toggleAnswerButton.addActionListener(e -> toggleQuizAnswer());  // show / hide the post-order answer
        toggleAnswerButton.setEnabled(false);                      // only usable during a quiz

        nextButton.addActionListener(e -> nextStep());         // one step forward
        playButton.addActionListener(e -> playAnimation());    // step automatically on a timer
        stopButton.addActionListener(e -> stopAnimation());    // pause the timer

        return panel;
    }

    // -------------------------------------------------
    // 7. BOTTOM PANEL  (six text lines: traversal, result, step, status, quiz x2)
    // -------------------------------------------------
    private JPanel createBottomPanel() {

        JPanel panel = new JPanel(new GridLayout(6, 1, 4, 4));     // 6 rows, 1 column

        panel.setBackground(Color.WHITE);                      // white box for the text lines
        panel.setBorder(new CompoundBorder(                    // thin grey line + inner padding
                new LineBorder(new Color(210, 215, 225)),
                new EmptyBorder(10, 15, 10, 15)));

        algorithmLabel.setFont(                                // name of the running traversal
                new Font("Arial", Font.BOLD, 15));

        resultLabel.setFont(                                   // the visit order so far
                new Font("Monospaced", Font.BOLD, 15));

        stepLabel.setFont(                                     // what the current step does
                new Font("Arial", Font.PLAIN, 13));

        statusLabel.setFont(                                   // hints and messages
                new Font("Arial", Font.PLAIN, 13));

        panel.add(algorithmLabel);                             // one label per row, top to bottom
        panel.add(resultLabel);
        panel.add(stepLabel);
        panel.add(statusLabel);

        quizInfoLabel.setFont(new Font("Arial", Font.BOLD, 13));  // quiz: the two given orders
        quizInfoLabel.setForeground(new Color(35, 65, 100));
        quizPostOrderLabel.setFont(new Font("Monospaced", Font.BOLD, 14));  // quiz: the hidden answer (orange)
        quizPostOrderLabel.setForeground(new Color(180, 95, 35));

        panel.add(quizInfoLabel);                              // quiz rows at the bottom
        panel.add(quizPostOrderLabel);

        return panel;
    }

    // -------------------------------------------------
    // 8. TRAVERSAL QUIZ
    // -------------------------------------------------
    /** Builds a random 7-node BST and shows its In-Order and Pre-Order; Post-Order is hidden. */
    private void generateQuiz() {
        stopAnimation();
        tree.clear();                                              // start a fresh tree

        // Generate seven distinct values, then insert them in random order.
        List<Integer> values = new ArrayList<>();
        while (values.size() < 7) {                                // keep going until we have 7 different numbers
            int value = 10 + new Random().nextInt(90);             // random number 10..99
            if (!values.contains(value)) values.add(value);        // skip duplicates
        }
        Collections.shuffle(values);                               // random insertion order -> random tree shape

        for (int value : values) {
            tree.insert(value);                                    // build the BST
        }

        quizMode = true;
        quizAnswerVisible = false;

        quizInOrder.clear();
        quizPreOrder.clear();
        quizPostOrder.clear();

        tree.inOrder(tree.root, quizInOrder);                      // compute all three traversals now
        tree.preOrder(tree.root, quizPreOrder);
        tree.postOrder(tree.root, quizPostOrder);

        clearTraversal();
        quizMode = true; // clearTraversal resets animation state, not quiz state.
        quizAnswerVisible = false;

        algorithmLabel.setText("QUIZ MODE: Reconstruct the Binary Search Tree");  // switch the text lines to quiz instructions
        resultLabel.setText("Use the two traversal sequences below.");
        stepLabel.setText("Seven distinct values are used in this challenge.");

        quizInfoLabel.setText(                                     // show In-Order and Pre-Order
                "<html><b>In-Order (Left, Node, Right):</b> "
                        + formatList(quizInOrder)
                        + "&nbsp;&nbsp;&nbsp; <b>Pre-Order (Node, Left, Right):</b> "
                        + formatList(quizPreOrder) + "</html>");
        quizPostOrderLabel.setText("Post-Order: Hidden — calculate it yourself!");  // answer starts hidden
        toggleAnswerButton.setText("Show Answer");             // reset the button text
        toggleAnswerButton.setEnabled(true);                   // button now works

        statusLabel.setText(                                   // tell the user what to do
                "Draw the tree from the two sequences, then determine its Post-Order traversal.");
        treePanel.repaint();                                       // redraw (the tree is hidden in quiz mode)
    }

    /** Show/Hide Answer button: flips quizAnswerVisible and updates the labels. */
    private void toggleQuizAnswer() {
        if (!quizMode) {                                       // button only makes sense during a quiz
            statusLabel.setText("Select New Quiz (7 Nodes) to start a quiz.");
            return;
        }

        quizAnswerVisible = !quizAnswerVisible;                    // true -> false, false -> true

        if (quizAnswerVisible) {                               // answer just turned on:
            toggleAnswerButton.setText("Hide Answer");         // button now offers to hide it
            quizPostOrderLabel.setText(                        // reveal the post-order
                    "Post-Order (Left, Right, Node): " + formatList(quizPostOrder));
            statusLabel.setText("Answer revealed. Study the tree and verify the Post-Order sequence.");
        } else {                                               // answer just turned off:
            toggleAnswerButton.setText("Show Answer");
            quizPostOrderLabel.setText("Post-Order: Hidden — calculate it yourself!");  // hide it again
            statusLabel.setText("Answer hidden. Try reconstructing the tree and Post-Order traversal.");
        }

        treePanel.repaint();                                       // show or hide the tree drawing
    }

    /** Turns [8, 3, 10] into "8  3  10". O(n). */
    private String formatList(List<Integer> values) {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < values.size(); i++) {
            if (i > 0) text.append("  ");                          // two spaces between numbers
            text.append(values.get(i));
        }
        return text.toString();
    }

    /** Turns quiz mode off and resets the quiz labels/button. */
    private void exitQuizMode() {
        quizMode = false;
        quizAnswerVisible = false;
        quizInfoLabel.setText("Quiz: Select New Quiz to begin.");
        quizPostOrderLabel.setText("Post-Order: Hidden");
        if (toggleAnswerButton != null) {                          // may still be null while the window is being built
            toggleAnswerButton.setText("Show Answer");
            toggleAnswerButton.setEnabled(false);
        }
    }

    // -------------------------------------------------
    // 9. INSERT NODE  (Insert button / Enter key)
    // -------------------------------------------------
    private void insertNode() {
        exitQuizMode();

        try {
            int value = Integer.parseInt(
                    inputField.getText().trim());                  // text -> int

            if (!tree.insert(value)) {                             // insert returns false for duplicates
                statusLabel.setText(
                        "Value " + value +
                                " already exists. Duplicates are ignored.");
                return;
            }

            clearTraversal();                                      // old traversal is no longer valid
            treePanel.repaint();                                   // draw the new node

            statusLabel.setText(
                    "Successfully inserted node: " + value);

            inputField.setText("");                                // empty the box for the next value

        } catch (NumberFormatException ex) {                       // not an integer

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid integer.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // -------------------------------------------------
    // 9. SAMPLE TREE
    // -------------------------------------------------
    private void loadSampleTree() {
        exitQuizMode();
        stopAnimation();
        tree.clear();

        int[] values = {8, 3, 10, 1, 6};                           // 8 becomes the root

        for (int value : values)
            tree.insert(value);                                    // 3 left of 8, 10 right, 1 left of 3, 6 right of 3

        clearTraversal();
        treePanel.repaint();

        statusLabel.setText(
                "Sample tree loaded: 8, 3, 10, 1, 6");
    }

    // -------------------------------------------------
    // 10. RESET
    // -------------------------------------------------
    private void resetTree() {
        exitQuizMode();
        stopAnimation();
        tree.clear();                                              // root = null
        clearTraversal();

        treePanel.repaint();

        statusLabel.setText("Tree cleared. Insert new values.");
    }

    // -------------------------------------------------
    // 11. START TRAVERSAL  (one of the three traversal buttons was clicked)
    // -------------------------------------------------
    private void startTraversal(String algorithm) {
        exitQuizMode();
        stopAnimation();

        if (tree.root == null) {                                   // edge case: empty tree
            statusLabel.setText("The tree is empty.");
            return;
        }

        traversalOrder.clear();                                    // forget the previous traversal

        currentAlgorithm = algorithm;                          // remember which traversal is running

        switch (algorithm) {                                       // fill traversalOrder with the full visit order

            case "In-Order":                                   // Left, Node, Right
                tree.inOrder(tree.root, traversalOrder);       // recursive: fills the list
                break;

            case "Pre-Order":                                  // Node, Left, Right
                tree.preOrder(tree.root, traversalOrder);
                break;

            case "Post-Order":                                 // Left, Right, Node
                tree.postOrder(tree.root, traversalOrder);
                break;
        }

        currentStep = -1;                                          // nothing shown yet

        algorithmLabel.setText(
                "Traversal: " + algorithm +
                        " | " + getRule(algorithm));               // e.g. "In-Order | Left → Node → Right"

        resultLabel.setText("Result: ");
        stepLabel.setText(
                "Step: 0 / " + traversalOrder.size());

        treePanel.setVisited(new HashSet<>());                     // all nodes blue again
        treePanel.setCurrentNode(null);

        nextStep();                                                // show the first visited node right away
    }

    // -------------------------------------------------
    // 12. NEXT STEP  (show one more node of the traversal)
    // -------------------------------------------------
    private void nextStep() {

        if (currentStep + 1 >= traversalOrder.size()) {            // no more nodes to show
            stopAnimation();
            statusLabel.setText(
                    "Traversal completed successfully.");
            return;
        }

        currentStep++;                                             // move forward one node

        int value = traversalOrder.get(currentStep);               // key of the node being visited now

        Set<Integer> visited = new HashSet<>(
                traversalOrder.subList(0, currentStep + 1));       // every key visited so far

        treePanel.setVisited(visited);                             // paint those green
        treePanel.setCurrentNode(value);                           // paint the current one orange

        resultLabel.setText(
                "Result: " + formatResults(currentStep + 1));      // e.g. "1 → 3 → 6"

        stepLabel.setText(
                "Step: " + (currentStep + 1) +
                        " / " + traversalOrder.size());

        statusLabel.setText(
                "Visiting node " + value +
                        " — " + getStepExplanation());
    }

    // -------------------------------------------------
    // 13. PLAY ANIMATION
    // -------------------------------------------------
    private void playAnimation() {

        if (traversalOrder.isEmpty()) {                            // no traversal chosen yet
            statusLabel.setText(
                    "Select a traversal method first.");
            return;
        }

        if (currentStep >= traversalOrder.size() - 1) {            // already at the end -> restart
            startTraversal(currentAlgorithm);
        }

        if (animationTimer != null &&
                animationTimer.isRunning()) return;                // already playing

        //animationTimer = new Timer(850, e -> nextStep());
        animationTimer = new javax.swing.Timer(850, e -> nextStep()); // call nextStep() every 850 ms
        animationTimer.start();
    }

    // -------------------------------------------------
    // 14. STOP ANIMATION
    // -------------------------------------------------
    private void stopAnimation() {

        if (animationTimer != null) {
            animationTimer.stop();                                 // no more ticks
            animationTimer = null;
        }
    }

    // -------------------------------------------------
    // 15. CLEAR TRAVERSAL DATA
    // -------------------------------------------------
    private void clearTraversal() {

        stopAnimation();

        traversalOrder.clear();
        currentStep = -1;

        algorithmLabel.setText("Traversal: None");
        resultLabel.setText("Result: ");
        stepLabel.setText("Step: 0 / 0");

        treePanel.setVisited(new HashSet<>());                     // all nodes back to blue
        treePanel.setCurrentNode(null);
    }

    // -------------------------------------------------
    // 16. EXPLANATIONS
    // -------------------------------------------------
    /** The visit rule shown next to the traversal name. */
    private String getRule(String algorithm) {

        switch (algorithm) {                                   // pick the rule text for this traversal
            case "In-Order":
                return "Left → Node → Right";                  // LNR

            case "Pre-Order":
                return "Node → Left → Right";                  // NLR

            default:                                           // Post-Order
                return "Left → Right → Node";                  // LRN
        }
    }

    /** One-sentence explanation shown with each step. */
    private String getStepExplanation() {

        switch (currentAlgorithm) {                            // pick the explanation for the running traversal

            case "In-Order":
                return "Left subtree, then current node, then right subtree.";

            case "Pre-Order":
                return "Visit the current node before its subtrees.";

            default:
                return "Visit the current node after both subtrees.";
        }
    }

    /** Joins the first "count" visited keys with arrows: "1 → 3 → 6". */
    private String formatResults(int count) {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < count; i++) {
            result.append(traversalOrder.get(i));

            if (i < count - 1)
                result.append(" → ");                              // arrow between items, not after the last
        }

        return result.toString();
    }

    // -------------------------------------------------
    // 17. GUI HELPERS
    // -------------------------------------------------
    /** Small bold heading for a group of controls. */
    private JLabel sectionTitle(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setForeground(new Color(35, 65, 100));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    /** Creates a button and styles it with the given colour. */
    private JButton makeButton(String text, Color color) {

        JButton button = new JButton(text);
        styleButton(button, color);

        return button;
    }

    /** Coloured background, white bold text, full width. */
    private void styleButton(JButton button, Color color) {

        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);                             // no focus rectangle
        button.setBorder(new EmptyBorder(8, 10, 8, 10));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 38));             // stretch to the panel width, 38 px tall
    }

    // =================================================
    // 18. TREE DRAWING PANEL  (inner class - can read "tree", "quizMode" from the outer window)
    // =================================================
    class TreePanel extends JPanel {

        private Set<Integer> visited = new HashSet<>();            // keys to paint green
        private Integer currentNode = null;                        // key to paint orange (null = none)

        private final int NODE_RADIUS = 24;                        // circle radius in pixels
        private final int LEVEL_HEIGHT = 85;                       // vertical distance between tree levels
        private final int HORIZONTAL_GAP = 65;                     // minimum horizontal spacing

        private final Map<Node, Point> positions = new HashMap<>(); // where each node is drawn (x, y)

        TreePanel() {
            setBackground(Color.WHITE);
            setPreferredSize(new Dimension(750, 470));
        }

        void setVisited(Set<Integer> values) {
            visited = new HashSet<>(values);                       // keep our own copy
            repaint();                                             // ask Swing to call paintComponent again
        }

        void setCurrentNode(Integer value) {
            currentNode = value;
            repaint();
        }

        /** Swing calls this whenever the panel needs to be drawn. */
        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);                               // clear the background first

            positions.clear();                                     // recompute positions every time

            if (tree.root == null) {                               // empty tree -> show a hint
                g.setFont(new Font("Arial", Font.BOLD, 18));
                g.setColor(Color.GRAY);

                g.drawString(
                        "Your Binary Search Tree will appear here.",
                        60, 100);

                return;
            }

            Graphics2D g2 = (Graphics2D) g.create();               // a copy with more drawing features

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);            // smooth circles and lines

            if (quizMode && !quizAnswerVisible) {                  // during a quiz, hide the tree
                g2.setColor(new Color(45, 65, 90));            // dark blue text
                g2.setFont(new Font("Arial", Font.BOLD, 21));  // bold, 21 pt
                String message = "QUIZ: Reconstruct the tree from the traversal sequences";
                FontMetrics fm = g2.getFontMetrics();              // used to measure text width for centring
                g2.drawString(message,                         // draw the message centred:
                        Math.max(20, (getWidth() - fm.stringWidth(message)) / 2),  // x = (panel width - text width) / 2
                        Math.max(100, getHeight() / 2 - 15));  // y = a bit above the middle

                g2.setFont(new Font("Arial", Font.PLAIN, 16));  // smaller second line
                String second = "Click 'Show Answer' when you are ready to check your work.";
                fm = g2.getFontMetrics();                      // re-measure with the new font
                g2.drawString(second,                          // centred, just below the first line
                        Math.max(20, (getWidth() - fm.stringWidth(second)) / 2),
                        Math.max(135, getHeight() / 2 + 20));
                g2.dispose();                                  // free the graphics copy
                return;                                        // skip drawing the tree
            }

            int count = countNodes(tree.root);                     // number of nodes
            int depth = height(tree.root);                         // tree height (computed but not used below)

            int spacing = Math.max(                                // horizontal space per node
                    HORIZONTAL_GAP,
                    Math.min(130,
                            getWidth() / Math.max(2, count)));

            int startX = Math.max(40,
                    (getWidth() - (count - 1) * spacing) / 2);     // left edge so the tree is centred

            int[] index = {0};                                     // 1-element array = a counter that recursive calls can share and change

            assignPositions(
                    tree.root, 0, index,
                    startX, spacing);

            // Draw branches first
            drawEdges(g2, tree.root);                              // lines first so circles cover their ends

            // Draw nodes
            drawNodes(g2, tree.root);

            g2.dispose();                                          // free the Graphics copy
        }

        // Assign horizontal positions using in-order order
        // Because in-order visits nodes left-to-right in sorted order, the k-th visited node
        // gets column k. y depends on the depth (level).
        private void assignPositions(
                Node node, int level, int[] index,
                int startX, int spacing) {

            if (node == null) return;                              // base case

            assignPositions(
                    node.left, level + 1,
                    index, startX, spacing);                       // left subtree first (Left)

            int x = startX + index[0] * spacing;                   // column = in-order position
            int y = 65 + level * LEVEL_HEIGHT;                     // row = depth

            positions.put(node, new Point(x, y));                  // remember where this node goes (Node)

            index[0]++;                                            // next column

            assignPositions(
                    node.right, level + 1,
                    index, startX, spacing);                       // then right subtree (Right)
        }

        /** Draws a line from each node to each child (pre-order walk). */
        private void drawEdges(Graphics2D g, Node node) {

            if (node == null) return;

            Point parent = positions.get(node);

            if (node.left != null) {
                Point child = positions.get(node.left);

                g.setColor(new Color(130, 145, 165));          // grey line
                g.setStroke(new BasicStroke(3));                   // 3 px thick line

                g.drawLine(parent.x, parent.y,                 // line from the parent's centre to the left child's centre
                        child.x, child.y);
            }

            if (node.right != null) {                          // same for the right child
                Point child = positions.get(node.right);

                g.setColor(new Color(130, 145, 165));          // grey line
                g.setStroke(new BasicStroke(3));

                g.drawLine(parent.x, parent.y,                 // line to the right child
                        child.x, child.y);
            }

            drawEdges(g, node.left);                               // recurse into both subtrees
            drawEdges(g, node.right);
        }

        /** Draws each node as a coloured circle with its key in the middle. */
        private void drawNodes(Graphics2D g, Node node) {

            if (node == null) return;

            Point p = positions.get(node);

            Color nodeColor;

            if (currentNode != null &&
                    currentNode == node.key) {                     // node being visited right now

                nodeColor = new Color(245, 155, 40);               // orange

            } else if (visited.contains(node.key)) {               // already visited

                nodeColor = new Color(45, 165, 105);               // green

            } else {

                nodeColor = new Color(45, 115, 190);               // blue = not visited yet
            }

            g.setColor(nodeColor);

            g.fillOval(                                            // filled circle centred on (p.x, p.y)
                    p.x - NODE_RADIUS,
                    p.y - NODE_RADIUS,
                    NODE_RADIUS * 2,
                    NODE_RADIUS * 2);

            g.setColor(Color.WHITE);                           // white outline around the node
            g.setStroke(new BasicStroke(2));

            g.drawOval(                                            // white outline
                    p.x - NODE_RADIUS,
                    p.y - NODE_RADIUS,
                    NODE_RADIUS * 2,
                    NODE_RADIUS * 2);

            String value = String.valueOf(node.key);           // the number to write inside

            FontMetrics fm = g.getFontMetrics(                 // measure the text so it can be centred
                    new Font("Arial", Font.BOLD, 15));

            g.setFont(new Font("Arial", Font.BOLD, 15));       // bold, 15 pt

            g.drawString(                                          // key text centred in the circle
                    value,
                    p.x - fm.stringWidth(value) / 2,
                    p.y + 5);

            drawNodes(g, node.left);
            drawNodes(g, node.right);
        }

        /** Recursively counts nodes: 1 (this) + left count + right count. O(n). */
        private int countNodes(Node node) {
            if (node == null) return 0;                            // empty subtree has 0 nodes

            return 1 + countNodes(node.left)
                    + countNodes(node.right);
        }

        /** Height = number of levels: 1 + taller of the two subtrees. O(n). */
        private int height(Node node) {
            if (node == null) return 0;

            return 1 + Math.max(
                    height(node.left),
                    height(node.right));
        }
    }

    // -------------------------------------------------
    // 19. MAIN METHOD
    // -------------------------------------------------
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {                         // create the GUI on the Swing thread

            TreeTraversalVisualizer app =
                    new TreeTraversalVisualizer();                 // build the window (loads the sample tree)

            app.setVisible(true);                                  // show it
        });
    }
}