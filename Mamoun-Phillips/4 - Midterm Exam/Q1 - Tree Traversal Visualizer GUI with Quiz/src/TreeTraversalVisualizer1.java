/*
 * TreeTraversalVisualizer1 - the bigger version of Midterm Q1 from Eclipse (class renamed so both
 * versions can run). Its quiz has three formats: Pre + In -> Post, Pre + Post -> In, and draw the BST
 * yourself, with Undo and Check buttons.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/4 - Midterm Exam/Q1 - Tree Traversal Visualizer GUI with Quiz"
 *   javac -d out src/*.java
 *   java -cp out TreeTraversalVisualizer1
 */
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;
// =====================================================
// TREE TRAVERSAL VISUALIZER
// =====================================================
public class TreeTraversalVisualizer1 extends JFrame {
    // -------------------------------------------------
    // 1. BST NODE
    // -------------------------------------------------
    static class Node {
        int key;
        Node left, right;
        Node(int key) {
            this.key = key;
        }
    }
    // -------------------------------------------------
    // 2. BINARY SEARCH TREE
    // -------------------------------------------------
    static class BinarySearchTree {
        Node root;
        boolean insert(int key) {
            if (contains(key)) return false;
            root = insertRec(root, key);
            return true;
        }
        private Node insertRec(Node node, int key) {
            if (node == null)
                return new Node(key);
            if (key < node.key)
                node.left = insertRec(node.left, key);
            else if (key > node.key)
                node.right = insertRec(node.right, key);
            return node;
        }
        boolean contains(int key) {
            Node current = root;
            while (current != null) {
                if (key == current.key) return true;
                current = key < current.key
                        ? current.left : current.right;
            }
            return false;
        }
        void clear() {
            root = null;
        }
        // IN-ORDER: Left, Node, Right
        void inOrder(Node node, List<Integer> result) {
            if (node == null) return;
            inOrder(node.left, result);
            result.add(node.key);
            inOrder(node.right, result);
        }
        // PRE-ORDER: Node, Left, Right
        void preOrder(Node node, List<Integer> result) {
            if (node == null) return;
            result.add(node.key);
            preOrder(node.left, result);
            preOrder(node.right, result);
        }
        // POST-ORDER: Left, Right, Node
        void postOrder(Node node, List<Integer> result) {
            if (node == null) return;
            postOrder(node.left, result);
            postOrder(node.right, result);
            result.add(node.key);
        }
    }
    // -------------------------------------------------
    // 3. GUI COMPONENTS
    // -------------------------------------------------
    private final BinarySearchTree tree = new BinarySearchTree();
    private final TreePanel treePanel = new TreePanel();
    private final JTextField inputField = new JTextField(9);
    private final JLabel statusLabel =
            new JLabel("Build a tree or select a traversal.");
    // Three midterm quiz formats. All quiz trees are BSTs with distinct values.
    private static final String[] QUIZ_FORMATS = {
            "Pre + In  ->  Post",
            "Pre + Post  ->  In",
            "Draw BST from two sequences"
    };
    private final Random quizRandom = new Random();
    private final JComboBox<String> quizTypeSelector = new JComboBox<>(QUIZ_FORMATS);
    private final JComboBox<Integer> quizNodeSelector = new JComboBox<>();
    private final JTextField quizSequenceField = new JTextField(20);
    private final JPanel quizWorkspace = new JPanel();
    private final JLabel quizInfoLabel = new JLabel("Quiz: Select New Quiz to begin.");
    private final JLabel quizPostOrderLabel = new JLabel("Answer: Hidden");
    private boolean quizMode = false;
    private boolean quizAnswerVisible = false;
    private boolean drawUsesPreIn = true;
    private int quizFormat = 0;
    private final List<Integer> quizInOrder = new ArrayList<>();
    private final List<Integer> quizPreOrder = new ArrayList<>();
    private final List<Integer> quizPostOrder = new ArrayList<>();
    private Node studentRoot = null;
    private final Deque<QuizPlacement> studentMoves = new ArrayDeque<>();
    private JButton toggleAnswerButton;
    private JButton undoQuizButton;
    private JButton clearQuizButton;
    private JButton checkTreeButton;
    private JButton checkSequenceButton;
    private JLabel quizWorkspaceLabel;

    static class QuizPlacement {
        final Node parent;
        final boolean left;
        QuizPlacement(Node parent, boolean left) {
            this.parent = parent;
            this.left = left;
        }
    }

    static class QuizSlot {
        final Node parent;
        final boolean left;
        final Point point;
        QuizSlot(Node parent, boolean left, Point point) {
            this.parent = parent;
            this.left = left;
            this.point = point;
        }
    }

    private final JLabel algorithmLabel =
            new JLabel("Traversal: None");
    private final JLabel resultLabel =
            new JLabel("Result: ");
    private final JLabel stepLabel =
            new JLabel("Step: 0 / 0");
    private final JButton nextButton =
            new ColorButton("Next Step");
    private final JButton playButton =
            new ColorButton("Play Animation");
    private final JButton stopButton =
            new ColorButton("Stop");
    private final List<Integer> traversalOrder =
            new ArrayList<>();
    private int currentStep = -1;
    private String currentAlgorithm = "";
    //private Timer animationTimer;
    private javax.swing.Timer animationTimer;
    // -------------------------------------------------
    // 4. CONSTRUCTOR
    // -------------------------------------------------
    public TreeTraversalVisualizer1() {
        setTitle("CSC 2- Dr. Mamoun Class- Binary Search Tree - Traversal Visualizer");
        setSize(1050, 760);
        setMinimumSize(new Dimension(800, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(
                new Color(240, 244, 248));
        add(createHeader(), BorderLayout.NORTH);
        add(createCenterPanel(), BorderLayout.CENTER);
        add(createBottomPanel(), BorderLayout.SOUTH);
        loadSampleTree();
    }
    // -------------------------------------------------
    // 5. HEADER
    // -------------------------------------------------
    private JPanel createHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(30, 45, 65));
        panel.setBorder(new EmptyBorder(15, 20, 15, 20));
        JLabel title = new JLabel("BINARY SEARCH TREE VISUALIZER");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 23));
        JLabel subtitle = new JLabel(
                "Midterm practice - Dr. Mamoun | In-Order, Pre-Order and Post-Order");
        subtitle.setForeground(new Color(200, 215, 230));
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setOpaque(false);
        textPanel.add(title);
        textPanel.add(subtitle);
        panel.add(textPanel, BorderLayout.WEST);
        return panel;
    }
    // -------------------------------------------------
    // 6. CENTER PANEL
    // -------------------------------------------------
    private JPanel createCenterPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBackground(new Color(240, 244, 248));
        panel.setBorder(new EmptyBorder(10, 15, 10, 15));
        // In quiz mode the student draws in the tree area, not on paper only.
        createQuizWorkspace();
        panel.add(quizWorkspace, BorderLayout.NORTH);
        // Tree drawing area
        JScrollPane scrollPane = new JScrollPane(treePanel);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(
                        new Color(190, 200, 215)),
                "Binary Search Tree Structure"));
        panel.add(scrollPane, BorderLayout.CENTER);
        // Right-side controls
        JPanel controls = new JPanel();
        // Let the panel use its natural height. The scroll pane below handles
        // controls that do not fit into the available window height.
        controls.setLayout(new BoxLayout(
                controls, BoxLayout.Y_AXIS));
        controls.setBackground(Color.WHITE);
        controls.setBorder(new CompoundBorder(
                new LineBorder(new Color(210, 215, 225)),
                new EmptyBorder(12, 12, 12, 12)));
        JLabel insertTitle = sectionTitle("BUILD YOUR TREE");
        controls.add(insertTitle);
        controls.add(Box.createVerticalStrut(12));
        controls.add(new JLabel("Enter an integer:"));
        controls.add(Box.createVerticalStrut(5));
        inputField.setAlignmentX(Component.LEFT_ALIGNMENT);
        inputField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        controls.add(inputField);
        controls.add(Box.createVerticalStrut(8));
        JButton insertButton = makeButton(
                "Insert Node", new Color(35, 120, 190));
        JButton sampleButton = makeButton(
                "Load Sample Tree", new Color(80, 110, 140));
        JButton resetButton = makeButton(
                "Reset Tree", new Color(190, 75, 75));
        controls.add(insertButton);
        controls.add(Box.createVerticalStrut(8));
        controls.add(sampleButton);
        controls.add(Box.createVerticalStrut(8));
        controls.add(resetButton);
        controls.add(Box.createVerticalStrut(22));
        controls.add(sectionTitle("TRAVERSAL METHODS"));
        controls.add(Box.createVerticalStrut(10));
        JButton inOrderButton = makeButton(
                "In-Order (LNR)", new Color(35, 145, 105));
        JButton preOrderButton = makeButton(
                "Pre-Order (NLR)", new Color(105, 95, 180));
        JButton postOrderButton = makeButton(
                "Post-Order (LRN)", new Color(200, 130, 45));
        controls.add(inOrderButton);
        controls.add(Box.createVerticalStrut(8));
        controls.add(preOrderButton);
        controls.add(Box.createVerticalStrut(8));
        controls.add(postOrderButton);
        controls.add(Box.createVerticalStrut(18));
        controls.add(sectionTitle("TRAVERSAL QUIZ"));
        controls.add(Box.createVerticalStrut(8));
        JLabel formatLabel = new JLabel("Question type:");
        formatLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        controls.add(formatLabel);
        controls.add(Box.createVerticalStrut(5));
        quizTypeSelector.setAlignmentX(Component.LEFT_ALIGNMENT);
        quizTypeSelector.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        quizTypeSelector.setPreferredSize(new Dimension(226, 34));
        controls.add(quizTypeSelector);
        controls.add(Box.createVerticalStrut(9));
        JButton newQuizButton = makeButton(
                "New Quiz (7 Nodes)", new Color(35, 135, 145));
        toggleAnswerButton = makeButton(
                "Show Answer", new Color(125, 90, 165));
        controls.add(newQuizButton);
        controls.add(Box.createVerticalStrut(8));
        controls.add(toggleAnswerButton);
        controls.add(Box.createVerticalStrut(18));
        controls.add(sectionTitle("ANIMATION"));
        controls.add(Box.createVerticalStrut(8));
        nextButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        playButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        stopButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        styleButton(nextButton, new Color(40, 125, 175));
        styleButton(playButton, new Color(45, 150, 95));
        styleButton(stopButton, new Color(180, 80, 80));
        controls.add(nextButton);
        controls.add(Box.createVerticalStrut(7));
        controls.add(playButton);
        controls.add(Box.createVerticalStrut(7));
        controls.add(stopButton);
        controls.add(Box.createVerticalStrut(12));
        JLabel legend = new JLabel(
                "<html><b>Node colors</b><br><br>" +
                        "Blue: Not visited<br>" +
                        "Green: Visited node<br>" +
                        "Orange: Current node</html>");
        legend.setFont(new Font("Arial", Font.PLAIN, 12));
        controls.add(legend);
        // The old layout placed the tall controls panel directly in EAST,
        // clipping its lower buttons. Scroll vertically instead.
        JScrollPane controlsScrollPane = new JScrollPane(
                controls,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        controlsScrollPane.setPreferredSize(new Dimension(255, 400));
        controlsScrollPane.setBorder(BorderFactory.createEmptyBorder());
        controlsScrollPane.getVerticalScrollBar().setUnitIncrement(18);
        controlsScrollPane.getViewport().setBackground(Color.WHITE);
        panel.add(controlsScrollPane, BorderLayout.EAST);

        // Event handlers
        insertButton.addActionListener(e -> insertNode());
        inputField.addActionListener(e -> insertNode());
        sampleButton.addActionListener(e -> loadSampleTree());
        resetButton.addActionListener(e -> resetTree());
        inOrderButton.addActionListener(
                e -> startTraversal("In-Order"));
        preOrderButton.addActionListener(
                e -> startTraversal("Pre-Order"));
        postOrderButton.addActionListener(
                e -> startTraversal("Post-Order"));
        newQuizButton.addActionListener(e -> generateQuiz());
        toggleAnswerButton.addActionListener(e -> toggleQuizAnswer());
        toggleAnswerButton.setEnabled(false);
        nextButton.addActionListener(e -> nextStep());
        playButton.addActionListener(e -> playAnimation());
        stopButton.addActionListener(e -> stopAnimation());
        return panel;
    }
    // -------------------------------------------------
    // 7. BOTTOM PANEL
    // -------------------------------------------------
    private JPanel createBottomPanel() {
        // GridLayout forced every footer row to the height of the two-line
        // sequence label, taking away room from the drawable tree.
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new CompoundBorder(
                new LineBorder(new Color(210, 215, 225)),
                new EmptyBorder(7, 13, 7, 13)));
        algorithmLabel.setFont(new Font("Arial", Font.BOLD, 14));
        resultLabel.setFont(new Font("Arial", Font.BOLD, 13));
        stepLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        quizInfoLabel.setFont(new Font("Arial", Font.BOLD, 12));
        quizInfoLabel.setForeground(new Color(35, 65, 100));
        quizPostOrderLabel.setFont(new Font("Monospaced", Font.BOLD, 12));
        quizPostOrderLabel.setForeground(new Color(180, 95, 35));
        for (JLabel label : new JLabel[] {algorithmLabel, resultLabel, stepLabel,
                statusLabel, quizInfoLabel, quizPostOrderLabel}) {
            label.setAlignmentX(Component.LEFT_ALIGNMENT);
            panel.add(label);
            panel.add(Box.createVerticalStrut(2));
        }
        return panel;
    }
    // -------------------------------------------------
    // 8. MULTI-FORMAT TRAVERSAL QUIZ
    // -------------------------------------------------
    private void createQuizWorkspace() {
        quizWorkspace.setLayout(new BoxLayout(quizWorkspace, BoxLayout.Y_AXIS));
        quizWorkspace.setBackground(new Color(235, 244, 250));
        quizWorkspace.setBorder(new CompoundBorder(
                new LineBorder(new Color(188, 208, 224)),
                new EmptyBorder(6, 8, 6, 8)));
        quizWorkspaceLabel = new JLabel("Pick a number, then click a dashed (+) position to draw your tree.");
        quizWorkspaceLabel.setFont(new Font("Arial", Font.BOLD, 12));
        quizWorkspaceLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        quizWorkspace.add(quizWorkspaceLabel);

        JPanel drawingRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 3));
        drawingRow.setOpaque(false);
        drawingRow.add(new JLabel("Node:"));
        quizNodeSelector.setPreferredSize(new Dimension(70, 30));
        drawingRow.add(quizNodeSelector);
        undoQuizButton = makeButton("Undo Node", new Color(97, 111, 142));
        clearQuizButton = makeButton("Clear Drawing", new Color(159, 90, 80));
        checkTreeButton = makeButton("Check Tree", new Color(35, 131, 101));
        setCompactQuizButton(undoQuizButton, 88);
        setCompactQuizButton(clearQuizButton, 112);
        setCompactQuizButton(checkTreeButton, 96);
        drawingRow.add(undoQuizButton);
        drawingRow.add(clearQuizButton);
        drawingRow.add(checkTreeButton);
        drawingRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        quizWorkspace.add(drawingRow);

        JPanel sequenceRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 3));
        sequenceRow.setOpaque(false);
        sequenceRow.add(new JLabel("Missing sequence:"));
        quizSequenceField.setToolTipText("Enter numbers separated by spaces or commas, e.g. 3, 1, 8");
        quizSequenceField.setPreferredSize(new Dimension(185, 30));
        sequenceRow.add(quizSequenceField);
        checkSequenceButton = makeButton("Check Sequence", new Color(40, 122, 179));
        setCompactQuizButton(checkSequenceButton, 131);
        sequenceRow.add(checkSequenceButton);
        sequenceRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        quizWorkspace.add(sequenceRow);
        quizWorkspace.setVisible(false);

        undoQuizButton.addActionListener(e -> undoQuizNode());
        clearQuizButton.addActionListener(e -> clearQuizDrawing());
        checkTreeButton.addActionListener(e -> checkQuizTree());
        checkSequenceButton.addActionListener(e -> checkQuizSequence());
        quizSequenceField.addActionListener(e -> checkQuizSequence());
    }

    private void setCompactQuizButton(JButton b, int width) {
        b.setFont(new Font("Arial", Font.BOLD, 12));
        b.setPreferredSize(new Dimension(width, 31));
        b.setMinimumSize(new Dimension(width, 31));
        b.setMaximumSize(new Dimension(width, 31));
    }

    private void generateQuiz() {
        stopAnimation();
        clearTraversal();
        tree.clear();
        quizFormat = quizTypeSelector.getSelectedIndex();
        // A single selected option "Draw BST" alternates the given pair.
        drawUsesPreIn = quizRandom.nextBoolean();

        // Avoid extremely deep random trees so drawings remain readable.
        for (int attempt = 0; attempt < 100; attempt++) {
            List<Integer> values = new ArrayList<>();
            while (values.size() < 7) {
                int value = 10 + quizRandom.nextInt(90);
                if (!values.contains(value)) values.add(value);
            }
            Collections.shuffle(values, quizRandom);
            tree.clear();
            for (int value : values) tree.insert(value);
            if (treePanel.height(tree.root) <= 5) break;
        }

        quizInOrder.clear();
        quizPreOrder.clear();
        quizPostOrder.clear();
        tree.inOrder(tree.root, quizInOrder);
        tree.preOrder(tree.root, quizPreOrder);
        tree.postOrder(tree.root, quizPostOrder);
        quizMode = true;
        quizAnswerVisible = false;
        studentRoot = null;
        studentMoves.clear();
        refreshQuizNodeChoices();
        quizNodeSelector.setEnabled(true);
        undoQuizButton.setEnabled(true);
        clearQuizButton.setEnabled(true);
        checkTreeButton.setEnabled(true);
        quizSequenceField.setText("");
        boolean onlyDrawing = quizFormat == 2;
        quizSequenceField.setEnabled(!onlyDrawing);
        checkSequenceButton.setEnabled(!onlyDrawing);
        quizWorkspaceLabel.setText("Pick a number and click a dashed (+) circle to place it. Use Undo if needed.");
        quizWorkspace.setVisible(true);

        boolean showInOrder = quizFormat == 0 || (onlyDrawing && drawUsesPreIn);
        String givenA = "Pre-Order (Node, Left, Right): " + formatList(quizPreOrder);
        String givenB = showInOrder
                ? "In-Order (Left, Node, Right): " + formatList(quizInOrder)
                : "Post-Order (Left, Right, Node): " + formatList(quizPostOrder);
        String sought = showInOrder ? "Post-Order" : "In-Order";

        algorithmLabel.setText("QUIZ MODE: " + (onlyDrawing ? "Draw the Binary Search Tree" : "Find " + sought));
        resultLabel.setText(onlyDrawing ? "Use the sequences to draw the complete tree." :
                "Draw the tree and enter the missing " + sought + " sequence above.");
        stepLabel.setText("Seven distinct numbers - click (+) positions to build the tree.");
        quizInfoLabel.setText("<html><b>" + givenA + "</b><br><b>" + givenB + "</b></html>");
        quizPostOrderLabel.setText(onlyDrawing ? "Tree answer: Hidden" : sought + ": Hidden");
        toggleAnswerButton.setText("Show Answer");
        toggleAnswerButton.setEnabled(true);
        statusLabel.setText("Question ready. Start by placing the first Pre-Order value at the root.");
        treePanel.updatePreferredSize();
        quizWorkspace.revalidate();
    }

    private void toggleQuizAnswer() {
        if (!quizMode) return;
        quizAnswerVisible = !quizAnswerVisible;
        toggleAnswerButton.setText(quizAnswerVisible ? "Hide Answer" : "Show Answer");
        quizNodeSelector.setEnabled(!quizAnswerVisible);
        undoQuizButton.setEnabled(!quizAnswerVisible);
        clearQuizButton.setEnabled(!quizAnswerVisible);
        checkTreeButton.setEnabled(!quizAnswerVisible);
        checkSequenceButton.setEnabled(!quizAnswerVisible && quizFormat != 2);
        quizSequenceField.setEnabled(!quizAnswerVisible && quizFormat != 2);
        if (quizAnswerVisible) {
            if (quizFormat == 2) {
                quizPostOrderLabel.setText("Correct tree shown above.");
            } else if (quizFormat == 0) {
                quizPostOrderLabel.setText("Post-Order: " + formatList(quizPostOrder));
            } else {
                quizPostOrderLabel.setText("In-Order: " + formatList(quizInOrder));
            }
            statusLabel.setText("Correct tree revealed. Hide Answer to return to your drawing.");
        } else {
            quizPostOrderLabel.setText(quizFormat == 2 ? "Tree answer: Hidden" :
                    (quizFormat == 0 ? "Post-Order: Hidden" : "In-Order: Hidden"));
            statusLabel.setText("Your drawing restored. Keep practicing, or check your answer.");
        }
        treePanel.updatePreferredSize();
    }

    private void refreshQuizNodeChoices() {
        Set<Integer> used = new HashSet<>();
        collectKeys(studentRoot, used);
        quizNodeSelector.removeAllItems();
        for (int value : quizInOrder) {
            if (!used.contains(value)) quizNodeSelector.addItem(value);
        }
        // Pre-Order gives the next subtree root, so select it by default.
        for (int value : quizPreOrder) {
            if (!used.contains(value)) {
                quizNodeSelector.setSelectedItem(value);
                break;
            }
        }
    }

    private void collectKeys(Node n, Set<Integer> result) {
        if (n == null) return;
        result.add(n.key);
        collectKeys(n.left, result);
        collectKeys(n.right, result);
    }

    private void placeQuizNode(QuizSlot slot) {
        if (!quizMode || quizAnswerVisible) return;
        Integer number = (Integer) quizNodeSelector.getSelectedItem();
        if (number == null) {
            statusLabel.setText("All nodes placed. Click Check Tree to see if your drawing matches.");
            return;
        }
        Node node = new Node(number);
        if (slot.parent == null) studentRoot = node;
        else if (slot.left) slot.parent.left = node;
        else slot.parent.right = node;
        studentMoves.push(new QuizPlacement(slot.parent, slot.left));
        refreshQuizNodeChoices();
        statusLabel.setText(quizNodeSelector.getItemCount() == 0
                ? "All seven nodes placed! Click Check Tree to verify your drawing."
                : "Placed " + number + ". Continue with the remaining numbers.");
        treePanel.updatePreferredSize();
    }

    private void undoQuizNode() {
        if (!quizMode || quizAnswerVisible || studentMoves.isEmpty()) {
            statusLabel.setText("No placement to undo.");
            return;
        }
        QuizPlacement last = studentMoves.pop();
        if (last.parent == null) studentRoot = null;
        else if (last.left) last.parent.left = null;
        else last.parent.right = null;
        refreshQuizNodeChoices();
        statusLabel.setText("Last placement removed.");
        treePanel.updatePreferredSize();
    }

    private void clearQuizDrawing() {
        if (!quizMode || quizAnswerVisible) return;
        studentRoot = null;
        studentMoves.clear();
        refreshQuizNodeChoices();
        statusLabel.setText("Drawing cleared. Click (+) to place the root.");
        treePanel.updatePreferredSize();
    }

    private boolean sameTree(Node first, Node second) {
        if (first == null || second == null) return first == second;
        return first.key == second.key && sameTree(first.left, second.left)
                && sameTree(first.right, second.right);
    }

    private void checkQuizTree() {
        if (!quizMode || quizAnswerVisible) return;
        if (sameTree(studentRoot, tree.root)) {
            statusLabel.setText("CORRECT TREE! Every value and left/right position matches.");
            JOptionPane.showMessageDialog(this,
                    "Correct! You reconstructed the entire BST.", "Tree checked",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            int drawn = treePanel.countNodes(studentRoot);
            statusLabel.setText("Not quite: " + drawn + "/7 nodes placed. Check your root and branches, then try again.");
            JOptionPane.showMessageDialog(this,
                    "The tree doesn't match yet. Check the root and each left/right branch.\n"
                            + "You have placed " + drawn + " of 7 nodes.",
                    "Keep trying", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void checkQuizSequence() {
        if (!quizMode || quizAnswerVisible || quizFormat == 2) return;
        String answer = quizSequenceField.getText().trim();
        if (answer.isEmpty()) {
            statusLabel.setText("Enter the missing traversal sequence first.");
            return;
        }
        String[] tokens = answer.split("[\\s,;→-]+", -1);
        List<Integer> entered = new ArrayList<>();
        try {
            for (String token : tokens) {
                if (!token.isEmpty()) entered.add(Integer.parseInt(token));
            }
        } catch (NumberFormatException ex) {
            statusLabel.setText("Use whole numbers separated by spaces or commas.");
            return;
        }
        List<Integer> expected = quizFormat == 0 ? quizPostOrder : quizInOrder;
        if (entered.equals(expected)) {
            statusLabel.setText("CORRECT SEQUENCE! Now check that you can draw the matching tree.");
            JOptionPane.showMessageDialog(this,
                    "Correct " + (quizFormat == 0 ? "Post-Order" : "In-Order") + " traversal!",
                    "Sequence checked", JOptionPane.INFORMATION_MESSAGE);
        } else {
            statusLabel.setText("Sequence isn't correct yet. Recheck the left subtree, right subtree, and root.");
            JOptionPane.showMessageDialog(this,
                    "That sequence doesn't match. Try again, or use Show Answer.",
                    "Keep trying", JOptionPane.WARNING_MESSAGE);
        }
    }

    private String formatList(List<Integer> values) {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < values.size(); i++) {
            if (i > 0) text.append("  ");
            text.append(values.get(i));
        }
        return text.toString();
    }

    private void exitQuizMode() {
        quizMode = false;
        quizAnswerVisible = false;
        studentRoot = null;
        studentMoves.clear();
        quizWorkspace.setVisible(false);
        quizInfoLabel.setText("Quiz: Select New Quiz to begin.");
        quizPostOrderLabel.setText("Answer: Hidden");
        if (toggleAnswerButton != null) {
            toggleAnswerButton.setText("Show Answer");
            toggleAnswerButton.setEnabled(false);
        }
        treePanel.updatePreferredSize();
    }
    // -------------------------------------------------
    // 9. INSERT NODE
    // -------------------------------------------------
    private void insertNode() {
        exitQuizMode();
        try {
            int value = Integer.parseInt(
                    inputField.getText().trim());
            if (!tree.insert(value)) {
                statusLabel.setText(
                        "Value " + value +
                                " already exists. Duplicates are ignored.");
                return;
            }
            clearTraversal();
            treePanel.updatePreferredSize();
            statusLabel.setText(
                    "Successfully inserted node: " + value);
            inputField.setText("");
        } catch (NumberFormatException ex) {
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
        int[] values = {8, 3, 10, 1, 6};
        for (int value : values)
            tree.insert(value);
        clearTraversal();
        treePanel.updatePreferredSize();
        statusLabel.setText(
                "Sample tree loaded: 8, 3, 10, 1, 6");
    }
    // -------------------------------------------------
    // 10. RESET
    // -------------------------------------------------
    private void resetTree() {
        exitQuizMode();
        stopAnimation();
        tree.clear();
        clearTraversal();
        treePanel.updatePreferredSize();
        statusLabel.setText("Tree cleared. Insert new values.");
    }
    // -------------------------------------------------
    // 11. START TRAVERSAL
    // -------------------------------------------------
    private void startTraversal(String algorithm) {
        exitQuizMode();
        stopAnimation();
        if (tree.root == null) {
            statusLabel.setText("The tree is empty.");
            return;
        }
        traversalOrder.clear();
        currentAlgorithm = algorithm;
        switch (algorithm) {
            case "In-Order":
                tree.inOrder(tree.root, traversalOrder);
                break;
            case "Pre-Order":
                tree.preOrder(tree.root, traversalOrder);
                break;
            case "Post-Order":
                tree.postOrder(tree.root, traversalOrder);
                break;
        }
        currentStep = -1;
        algorithmLabel.setText(
                "Traversal: " + algorithm +
                        " | " + getRule(algorithm));
        resultLabel.setText("Result: ");
        stepLabel.setText(
                "Step: 0 / " + traversalOrder.size());
        treePanel.setVisited(new HashSet<>());
        treePanel.setCurrentNode(null);
        nextStep();
    }
    // -------------------------------------------------
    // 12. NEXT STEP
    // -------------------------------------------------
    private void nextStep() {
        if (currentStep + 1 >= traversalOrder.size()) {
            stopAnimation();
            statusLabel.setText(
                    "Traversal completed successfully.");
            return;
        }
        currentStep++;
        int value = traversalOrder.get(currentStep);
        Set<Integer> visited = new HashSet<>(
                traversalOrder.subList(0, currentStep + 1));
        treePanel.setVisited(visited);
        treePanel.setCurrentNode(value);
        resultLabel.setText(
                "Result: " + formatResults(currentStep + 1));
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
        if (traversalOrder.isEmpty()) {
            statusLabel.setText(
                    "Select a traversal method first.");
            return;
        }
        if (currentStep >= traversalOrder.size() - 1) {
            startTraversal(currentAlgorithm);
        }
        if (animationTimer != null &&
                animationTimer.isRunning()) return;
        //animationTimer = new Timer(850, e -> nextStep());
        animationTimer = new javax.swing.Timer(850, e -> nextStep());
        animationTimer.start();
    }
    // -------------------------------------------------
    // 14. STOP ANIMATION
    // -------------------------------------------------
    private void stopAnimation() {
        if (animationTimer != null) {
            animationTimer.stop();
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
        treePanel.setVisited(new HashSet<>());
        treePanel.setCurrentNode(null);
    }
    // -------------------------------------------------
    // 16. EXPLANATIONS
    // -------------------------------------------------
    private String getRule(String algorithm) {
        switch (algorithm) {
            case "In-Order":
                return "Left → Node → Right";
            case "Pre-Order":
                return "Node → Left → Right";
            default:
                return "Left → Right → Node";
        }
    }
    private String getStepExplanation() {
        switch (currentAlgorithm) {
            case "In-Order":
                return "Left subtree, then current node, then right subtree.";
            case "Pre-Order":
                return "Visit the current node before its subtrees.";
            default:
                return "Visit the current node after both subtrees.";
        }
    }
    private String formatResults(int count) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < count; i++) {
            result.append(traversalOrder.get(i));
            if (i < count - 1)
                result.append(" → ");
        }
        return result.toString();
    }
    // -------------------------------------------------
    // 17. GUI HELPERS
    // -------------------------------------------------
    private JLabel sectionTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setForeground(new Color(35, 65, 100));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }
    private JButton makeButton(String text, Color color) {
        JButton button = new ColorButton(text);
        styleButton(button, color);
        return button;
    }

    private void styleButton(JButton button, Color color) {
        // Mac's Aqua Look & Feel can ignore setBackground() for native buttons.
        // When the foreground is white, this makes their labels invisible.
        // ColorButton paints both its own background and its text, on every OS.
        if (button instanceof ColorButton) {
            ((ColorButton) button).setButtonColor(color);
        }
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setPreferredSize(new Dimension(220, 38));
        button.setMinimumSize(new Dimension(100, 38));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
    }

    /**
     * Custom-painted button so text and button backgrounds remain visible on
     * macOS Aqua, Windows, and Linux Look & Feels alike.
     */
    static class ColorButton extends JButton {
        private Color buttonColor = new Color(40, 120, 180);

        ColorButton(String text) {
            super(text);
            setOpaque(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setRolloverEnabled(true);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setMargin(new Insets(0, 10, 0, 10));
        }

        void setButtonColor(Color color) {
            buttonColor = color;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            try {
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                        RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

                Color background;
                if (!isEnabled()) {
                    background = new Color(222, 226, 232);
                } else if (getModel().isPressed()) {
                    background = buttonColor.darker();
                } else if (getModel().isRollover()) {
                    background = buttonColor.brighter();
                } else {
                    background = buttonColor;
                }

                g.setColor(background);
                g.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);

                if (hasFocus()) {
                    g.setColor(new Color(22, 55, 105));
                    g.setStroke(new BasicStroke(2));
                    g.drawRoundRect(2, 2, getWidth() - 5, getHeight() - 5, 9, 9);
                }

                String label = getText();
                if (label != null) {
                    g.setFont(getFont());
                    g.setColor(isEnabled() ? Color.WHITE : new Color(90, 100, 112));
                    FontMetrics fm = g.getFontMetrics();
                    int x = (getWidth() - fm.stringWidth(label)) / 2;
                    int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                    g.drawString(label, x, y);
                }
            } finally {
                g.dispose();
            }
        }
    }

    // =================================================
    // 18. TREE DRAWING PANEL
    // =================================================
    class TreePanel extends JPanel {
        private Set<Integer> visited = new HashSet<>();
        private Integer currentNode = null;
        private final int NODE_RADIUS = 24;
        private final int LEVEL_HEIGHT = 85;
        private final int HORIZONTAL_GAP = 65;
        private final Map<Node, Point> positions = new HashMap<>();
        private final List<QuizSlot> quizSlots = new ArrayList<>();
        private final Map<Node, Point> studentPositions = new HashMap<>();
        private static final int QUIZ_GAP = 48;
        private static final int QUIZ_LEVEL_HEIGHT = 58;
        TreePanel() {
            setBackground(Color.WHITE);
            setPreferredSize(new Dimension(460, 300));
            addMouseListener(new MouseAdapter() {
                @Override public void mouseClicked(MouseEvent e) {
                    if (!quizMode || quizAnswerVisible) return;
                    for (QuizSlot slot : new ArrayList<>(quizSlots)) {
                        double dx = e.getX() - slot.point.x;
                        double dy = e.getY() - slot.point.y;
                        if (dx * dx + dy * dy <= 29 * 29) {
                            placeQuizNode(slot);
                            return;
                        }
                    }
                }
            });
        }
        void updatePreferredSize() {
            boolean drawing = quizMode && !quizAnswerVisible;
            Node active = drawing ? studentRoot : tree.root;
            int count = countNodes(active);
            int levels = height(active);
            int width = drawing ? Math.max(450, (count * 2) * QUIZ_GAP + 60)
                    : Math.max(460, Math.max(0, count - 1) * HORIZONTAL_GAP + 120);
            int panelHeight = drawing ? Math.max(300,
                    65 + (levels - (count == 7 ? 1 : 0)) * QUIZ_LEVEL_HEIGHT + 45)
                    : Math.max(300, 65 + Math.max(0, levels - 1) * LEVEL_HEIGHT
                    + NODE_RADIUS + 35);
            setPreferredSize(new Dimension(width, panelHeight));
            revalidate();
            repaint();
        }
        void setVisited(Set<Integer> values) {
            visited = new HashSet<>(values);
            repaint();
        }
        void setCurrentNode(Integer value) {
            currentNode = value;
            repaint();
        }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            positions.clear();
            if (quizMode && !quizAnswerVisible) {
                Graphics2D quizGraphics = (Graphics2D) g.create();
                quizGraphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                drawStudentTree(quizGraphics);
                quizGraphics.dispose();
                return;
            }
            quizSlots.clear();
            if (tree.root == null) {
                g.setFont(new Font("Arial", Font.BOLD, 18));
                g.setColor(Color.GRAY);
                g.drawString(
                        "Your Binary Search Tree will appear here.",
                        60, 100);
                return;
            }
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            int count = countNodes(tree.root);
            int depth = height(tree.root);
            int spacing = Math.max(
                    HORIZONTAL_GAP,
                    Math.min(130,
                            getWidth() / Math.max(2, count)));
            int startX = Math.max(40,
                    (getWidth() - (count - 1) * spacing) / 2);
            int[] index = {0};
            assignPositions(
                    tree.root, 0, index,
                    startX, spacing);
            // Draw branches first
            drawEdges(g2, tree.root);
            // Draw nodes
            drawNodes(g2, tree.root);
            g2.dispose();
        }
        // Assign horizontal positions using in-order order
        private void assignPositions(
                Node node, int level, int[] index,
                int startX, int spacing) {
            if (node == null) return;
            assignPositions(
                    node.left, level + 1,
                    index, startX, spacing);
            int x = startX + index[0] * spacing;
            int y = 65 + level * LEVEL_HEIGHT;
            positions.put(node, new Point(x, y));
            index[0]++;
            assignPositions(
                    node.right, level + 1,
                    index, startX, spacing);
        }
        // Student drawing: each empty left/right child is an interactive (+).
        // In-order placement of ALL occupied and empty slots prevents overlap.
        private void drawStudentTree(Graphics2D g) {
            studentPositions.clear();
            quizSlots.clear();
            int virtualCount = countNodes(studentRoot) * 2 + 1;
            int baseX = (getWidth() - (virtualCount - 1) * QUIZ_GAP) / 2;
            assignStudentSlots(studentRoot, null, false, 0, new int[]{0}, baseX);

            g.setStroke(new BasicStroke(2.1f));
            for (Map.Entry<Node, Point> entry : studentPositions.entrySet()) {
                Node node = entry.getKey();
                Point parent = entry.getValue();
                if (node.left != null) {
                    Point child = studentPositions.get(node.left);
                    g.setColor(new Color(150, 165, 185));
                    g.drawLine(parent.x, parent.y, child.x, child.y);
                }
                if (node.right != null) {
                    Point child = studentPositions.get(node.right);
                    g.setColor(new Color(150, 165, 185));
                    g.drawLine(parent.x, parent.y, child.x, child.y);
                }
            }
            boolean nodesRemaining = quizNodeSelector.getItemCount() > 0;
            for (QuizSlot slot : quizSlots) {
                if (nodesRemaining && slot.parent != null) {
                    Point parent = studentPositions.get(slot.parent);
                    g.setColor(new Color(202, 211, 224));
                    g.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND,
                            BasicStroke.JOIN_ROUND, 1f, new float[]{4f, 5f}, 0));
                    g.drawLine(parent.x, parent.y, slot.point.x, slot.point.y);
                }
                if (nodesRemaining) {
                    g.setStroke(new BasicStroke(2, BasicStroke.CAP_ROUND,
                            BasicStroke.JOIN_ROUND, 1f, new float[]{5f, 4f}, 0));
                    g.setColor(new Color(125, 156, 185));
                    g.drawOval(slot.point.x - 23, slot.point.y - 23, 46, 46);
                    g.setStroke(new BasicStroke(2));
                    g.setColor(new Color(76, 116, 154));
                    g.setFont(new Font("Arial", Font.BOLD, 24));
                    g.drawString("+", slot.point.x - 7, slot.point.y + 8);
                }
            }
            for (Map.Entry<Node, Point> entry : studentPositions.entrySet()) {
                Node node = entry.getKey();
                Point point = entry.getValue();
                g.setColor(new Color(39, 122, 173));
                g.fillOval(point.x - 24, point.y - 24, 48, 48);
                g.setFont(new Font("Arial", Font.BOLD, 15));
                g.setColor(Color.WHITE);
                FontMetrics fm = g.getFontMetrics();
                String text = Integer.toString(node.key);
                g.drawString(text, point.x - fm.stringWidth(text) / 2,
                        point.y + fm.getAscent() / 2 - 2);
            }
            if (studentRoot == null) {
                g.setColor(new Color(65, 84, 105));
                g.setFont(new Font("Arial", Font.BOLD, 15));
                String title = "Click (+) to place the ROOT";
                FontMetrics fm = g.getFontMetrics();
                g.drawString(title, (getWidth() - fm.stringWidth(title)) / 2, 38);
            }
        }

        private void assignStudentSlots(Node node, Node parent, boolean left,
                int level, int[] index, int baseX) {
            if (node == null) {
                quizSlots.add(new QuizSlot(parent, left,
                        new Point(baseX + index[0] * QUIZ_GAP, 65 + level * QUIZ_LEVEL_HEIGHT)));
                index[0]++;
                return;
            }
            assignStudentSlots(node.left, node, true, level + 1, index, baseX);
            studentPositions.put(node,
                    new Point(baseX + index[0] * QUIZ_GAP, 65 + level * QUIZ_LEVEL_HEIGHT));
            index[0]++;
            assignStudentSlots(node.right, node, false, level + 1, index, baseX);
        }

        private void drawEdges(Graphics2D g, Node node) {
            if (node == null) return;
            Point parent = positions.get(node);
            if (node.left != null) {
                Point child = positions.get(node.left);
                g.setColor(new Color(130, 145, 165));
                g.setStroke(new BasicStroke(3));
                g.drawLine(parent.x, parent.y,
                        child.x, child.y);
            }
            if (node.right != null) {
                Point child = positions.get(node.right);
                g.setColor(new Color(130, 145, 165));
                g.setStroke(new BasicStroke(3));
                g.drawLine(parent.x, parent.y,
                        child.x, child.y);
            }
            drawEdges(g, node.left);
            drawEdges(g, node.right);
        }
        private void drawNodes(Graphics2D g, Node node) {
            if (node == null) return;
            Point p = positions.get(node);
            Color nodeColor;
            if (currentNode != null &&
                    currentNode == node.key) {
                nodeColor = new Color(245, 155, 40);
            } else if (visited.contains(node.key)) {
                nodeColor = new Color(45, 165, 105);
            } else {
                nodeColor = new Color(45, 115, 190);
            }
            g.setColor(nodeColor);
            g.fillOval(
                    p.x - NODE_RADIUS,
                    p.y - NODE_RADIUS,
                    NODE_RADIUS * 2,
                    NODE_RADIUS * 2);
            g.setColor(Color.WHITE);
            g.setStroke(new BasicStroke(2));
            g.drawOval(
                    p.x - NODE_RADIUS,
                    p.y - NODE_RADIUS,
                    NODE_RADIUS * 2,
                    NODE_RADIUS * 2);
            String value = String.valueOf(node.key);
            FontMetrics fm = g.getFontMetrics(
                    new Font("Arial", Font.BOLD, 15));
            g.setFont(new Font("Arial", Font.BOLD, 15));
            g.drawString(
                    value,
                    p.x - fm.stringWidth(value) / 2,
                    p.y + 5);
            drawNodes(g, node.left);
            drawNodes(g, node.right);
        }
        private int countNodes(Node node) {
            if (node == null) return 0;
            return 1 + countNodes(node.left)
                    + countNodes(node.right);
        }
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
        SwingUtilities.invokeLater(() -> {
            TreeTraversalVisualizer1 app =
                    new TreeTraversalVisualizer1();
            app.setVisible(true);
        });
    }
}
