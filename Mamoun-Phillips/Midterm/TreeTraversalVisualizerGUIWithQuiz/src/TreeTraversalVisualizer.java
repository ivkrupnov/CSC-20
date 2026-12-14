import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

// =====================================================
// TREE TRAVERSAL VISUALIZER
// =====================================================
public class TreeTraversalVisualizer extends JFrame {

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

    // Quiz mode: students reconstruct the BST from In-Order and Pre-Order.
    private final JLabel quizInfoLabel = new JLabel("Quiz: Select New Quiz to begin.");
    private final JLabel quizPostOrderLabel = new JLabel("Post-Order: Hidden");

    private boolean quizMode = false;
    private boolean quizAnswerVisible = false;

    private final List<Integer> quizInOrder = new ArrayList<>();
    private final List<Integer> quizPreOrder = new ArrayList<>();
    private final List<Integer> quizPostOrder = new ArrayList<>();

    private JButton toggleAnswerButton;

    private final JLabel algorithmLabel =
            new JLabel("Traversal: None");

    private final JLabel resultLabel =
            new JLabel("Result: ");

    private final JLabel stepLabel =
            new JLabel("Step: 0 / 0");

    private final JButton nextButton =
            new JButton("Next Step");

    private final JButton playButton =
            new JButton("Play Animation");

    private final JButton stopButton =
            new JButton("Stop");

    private final List<Integer> traversalOrder =
            new ArrayList<>();

    private int currentStep = -1;

    private String currentAlgorithm = "";

    //private Timer animationTimer;
    private javax.swing.Timer animationTimer;

    // -------------------------------------------------
    // 4. CONSTRUCTOR
    // -------------------------------------------------
    public TreeTraversalVisualizer() {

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

        JLabel title = new JLabel(
                "Practice for Midterm BINARY SEARCH TREE VISUALIZER- for Dr. Mamoun's class today");

        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 23));

        JLabel subtitle = new JLabel(
                "Understand In-Order, Pre-Order and Post-Order Traversals");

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

        // Tree drawing area
        JScrollPane scrollPane = new JScrollPane(treePanel);

        scrollPane.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(
                        new Color(190, 200, 215)),
                "Binary Search Tree Structure"));

        panel.add(scrollPane, BorderLayout.CENTER);

        // Right-side controls
        JPanel controls = new JPanel();
        controls.setPreferredSize(new Dimension(245, 400));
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

        panel.add(controls, BorderLayout.EAST);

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

        JPanel panel = new JPanel(new GridLayout(6, 1, 4, 4));

        panel.setBackground(Color.WHITE);
        panel.setBorder(new CompoundBorder(
                new LineBorder(new Color(210, 215, 225)),
                new EmptyBorder(10, 15, 10, 15)));

        algorithmLabel.setFont(
                new Font("Arial", Font.BOLD, 15));

        resultLabel.setFont(
                new Font("Monospaced", Font.BOLD, 15));

        stepLabel.setFont(
                new Font("Arial", Font.PLAIN, 13));

        statusLabel.setFont(
                new Font("Arial", Font.PLAIN, 13));

        panel.add(algorithmLabel);
        panel.add(resultLabel);
        panel.add(stepLabel);
        panel.add(statusLabel);

        quizInfoLabel.setFont(new Font("Arial", Font.BOLD, 13));
        quizInfoLabel.setForeground(new Color(35, 65, 100));
        quizPostOrderLabel.setFont(new Font("Monospaced", Font.BOLD, 14));
        quizPostOrderLabel.setForeground(new Color(180, 95, 35));

        panel.add(quizInfoLabel);
        panel.add(quizPostOrderLabel);

        return panel;
    }

    // -------------------------------------------------
    // 8. TRAVERSAL QUIZ
    // -------------------------------------------------
    private void generateQuiz() {
        stopAnimation();
        tree.clear();

        // Generate seven distinct values, then insert them in random order.
        List<Integer> values = new ArrayList<>();
        while (values.size() < 7) {
            int value = 10 + new Random().nextInt(90);
            if (!values.contains(value)) values.add(value);
        }
        Collections.shuffle(values);

        for (int value : values) {
            tree.insert(value);
        }

        quizMode = true;
        quizAnswerVisible = false;

        quizInOrder.clear();
        quizPreOrder.clear();
        quizPostOrder.clear();

        tree.inOrder(tree.root, quizInOrder);
        tree.preOrder(tree.root, quizPreOrder);
        tree.postOrder(tree.root, quizPostOrder);

        clearTraversal();
        quizMode = true; // clearTraversal resets animation state, not quiz state.
        quizAnswerVisible = false;

        algorithmLabel.setText("QUIZ MODE: Reconstruct the Binary Search Tree");
        resultLabel.setText("Use the two traversal sequences below.");
        stepLabel.setText("Seven distinct values are used in this challenge.");

        quizInfoLabel.setText(
                "<html><b>In-Order (Left, Node, Right):</b> "
                        + formatList(quizInOrder)
                        + "&nbsp;&nbsp;&nbsp; <b>Pre-Order (Node, Left, Right):</b> "
                        + formatList(quizPreOrder) + "</html>");
        quizPostOrderLabel.setText("Post-Order: Hidden — calculate it yourself!");
        toggleAnswerButton.setText("Show Answer");
        toggleAnswerButton.setEnabled(true);

        statusLabel.setText(
                "Draw the tree from the two sequences, then determine its Post-Order traversal.");
        treePanel.repaint();
    }

    private void toggleQuizAnswer() {
        if (!quizMode) {
            statusLabel.setText("Select New Quiz (7 Nodes) to start a quiz.");
            return;
        }

        quizAnswerVisible = !quizAnswerVisible;

        if (quizAnswerVisible) {
            toggleAnswerButton.setText("Hide Answer");
            quizPostOrderLabel.setText(
                    "Post-Order (Left, Right, Node): " + formatList(quizPostOrder));
            statusLabel.setText("Answer revealed. Study the tree and verify the Post-Order sequence.");
        } else {
            toggleAnswerButton.setText("Show Answer");
            quizPostOrderLabel.setText("Post-Order: Hidden — calculate it yourself!");
            statusLabel.setText("Answer hidden. Try reconstructing the tree and Post-Order traversal.");
        }

        treePanel.repaint();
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
        quizInfoLabel.setText("Quiz: Select New Quiz to begin.");
        quizPostOrderLabel.setText("Post-Order: Hidden");
        if (toggleAnswerButton != null) {
            toggleAnswerButton.setText("Show Answer");
            toggleAnswerButton.setEnabled(false);
        }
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
            treePanel.repaint();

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
        tree.clear();
        clearTraversal();

        treePanel.repaint();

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

        JButton button = new JButton(text);
        styleButton(button, color);

        return button;
    }

    private void styleButton(JButton button, Color color) {

        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(8, 10, 8, 10));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 38));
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

        TreePanel() {
            setBackground(Color.WHITE);
            setPreferredSize(new Dimension(750, 470));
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

            if (quizMode && !quizAnswerVisible) {
                g2.setColor(new Color(45, 65, 90));
                g2.setFont(new Font("Arial", Font.BOLD, 21));
                String message = "QUIZ: Reconstruct the tree from the traversal sequences";
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(message,
                        Math.max(20, (getWidth() - fm.stringWidth(message)) / 2),
                        Math.max(100, getHeight() / 2 - 15));

                g2.setFont(new Font("Arial", Font.PLAIN, 16));
                String second = "Click 'Show Answer' when you are ready to check your work.";
                fm = g2.getFontMetrics();
                g2.drawString(second,
                        Math.max(20, (getWidth() - fm.stringWidth(second)) / 2),
                        Math.max(135, getHeight() / 2 + 20));
                g2.dispose();
                return;
            }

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

            TreeTraversalVisualizer app =
                    new TreeTraversalVisualizer();

            app.setVisible(true);
        });
    }
}