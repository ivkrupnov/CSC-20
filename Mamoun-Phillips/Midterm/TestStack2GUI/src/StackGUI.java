import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 * Stack GUI Application - Main Implementation
 * Provides a graphical interface for stack operations
 */
public class StackGUI extends JFrame {
    // Stack implementation
    private ArrayList<String> stack;
    private int maxSize;
    private boolean stackInitialized = false;

    // GUI Components
    private JTextField sizeInput;
    private JTextField pushInput;
    private JButton initButton;
    private JButton pushButton;
    private JButton popButton;
    private JButton peekButton;
    private JButton clearButton;
    private JList<String> stackDisplay;
    private DefaultListModel<String> listModel;
    private JLabel statusLabel;
    private JLabel stackInfoLabel;
    private JTextArea logArea;
    private JScrollPane logScrollPane;

    /**
     * Constructor - Initialize the GUI
     */
    public StackGUI() {
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        setWindowProperties();
    }

    /**
     * Initialize all GUI components
     */
    private void initializeComponents() {
        // Initialize stack
        stack = new ArrayList<>();
        maxSize = 0;

        // Input components
        sizeInput = new JTextField(10);
        pushInput = new JTextField(15);

        // Buttons
        initButton = new JButton("Initialize Stack");
        pushButton = new JButton("Push");
        popButton = new JButton("Pop");
        peekButton = new JButton("Peek");
        clearButton = new JButton("Clear");

        // List for stack display
        listModel = new DefaultListModel<>();
        stackDisplay = new JList<>(listModel);
        stackDisplay.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        stackDisplay.setFont(new Font("Monospaced", Font.PLAIN, 14));

        // Labels
        statusLabel = new JLabel("Status: Stack not initialized");
        stackInfoLabel = new JLabel("Stack Info: Size 0/0");

        // Log area
        logArea = new JTextArea(8, 30);
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        logArea.setBackground(new Color(248, 248, 248));
        logScrollPane = new JScrollPane(logArea);
        logScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        // Initially disable stack operation buttons
        setStackOperationsEnabled(false);

        // Add initial log message
        appendToLog("Welcome to Stack GUI! Please initialize the stack first.");
    }

    /**
     * Setup the layout of components
     */
    private void setupLayout() {
        setLayout(new BorderLayout());

        // Top panel - Stack initialization
        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.setBorder(new TitledBorder("Stack Initialization"));
        topPanel.add(new JLabel("Stack Size:"));
        topPanel.add(sizeInput);
        topPanel.add(initButton);

        // Left panel - Stack operations
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(new TitledBorder("Stack Operations"));

        // Push panel
        JPanel pushPanel = new JPanel(new FlowLayout());
        pushPanel.add(new JLabel("Enter value:"));
        pushPanel.add(pushInput);
        pushPanel.add(pushButton);

        // Button panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 5, 5));
        buttonPanel.add(popButton);
        buttonPanel.add(peekButton);
        buttonPanel.add(clearButton);

        leftPanel.add(pushPanel);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        leftPanel.add(buttonPanel);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        // Status panel
        JPanel statusPanel = new JPanel(new GridLayout(2, 1));
        statusLabel.setForeground(Color.BLUE);
        stackInfoLabel.setForeground(Color.DARK_GRAY);
        statusPanel.add(statusLabel);
        statusPanel.add(stackInfoLabel);
        leftPanel.add(statusPanel);

        // Right panel - Stack display
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBorder(new TitledBorder("Stack Contents (Top to Bottom)"));

        JScrollPane stackScrollPane = new JScrollPane(stackDisplay);
        stackScrollPane.setPreferredSize(new Dimension(200, 250));
        rightPanel.add(stackScrollPane, BorderLayout.CENTER);

        // Bottom panel - Log area
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBorder(new TitledBorder("Operation Log"));
        bottomPanel.add(logScrollPane, BorderLayout.CENTER);

        // Add panels to main frame
        add(topPanel, BorderLayout.NORTH);
        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    /**
     * Setup event handlers for buttons
     */
    private void setupEventHandlers() {
        // Initialize button
        initButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                initializeStack();
            }
        });

        // Push button
        pushButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pushElement();
            }
        });

        // Pop button
        popButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                popElement();
            }
        });

        // Peek button
        peekButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                peekElement();
            }
        });

        // Clear button
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearStack();
            }
        });

        // Enter key support for inputs
        sizeInput.addActionListener(e -> initializeStack());
        pushInput.addActionListener(e -> pushElement());
    }

    /**
     * Set window properties
     */
    private void setWindowProperties() {
        setTitle("Stack Data Structure - GUI Implementation");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null); // Center the window
        setResizable(true);

        // Set minimum size
        setMinimumSize(new Dimension(700, 500));

        // Set icon (optional)
        try {
            setIconImage(createStackIcon());
        } catch (Exception e) {
            // Icon creation failed, continue without icon
        }
    }

    /**
     * Create a simple stack icon
     */
    private Image createStackIcon() {
        int size = 32;
        BufferedImage icon = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = icon.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw stack representation
        g2d.setColor(Color.BLUE);
        for (int i = 0; i < 4; i++) {
            g2d.fillRect(4, 4 + i * 6, 24, 4);
        }

        g2d.dispose();
        return icon;
    }

    /**
     * Initialize the stack with specified size
     */
    private void initializeStack() {
        try {
            String sizeText = sizeInput.getText().trim();
            if (sizeText.isEmpty()) {
                showError("Please enter a stack size.");
                return;
            }

            int size = Integer.parseInt(sizeText);
            if (size <= 0) {
                showError("Stack size must be greater than 0.");
                return;
            }

            if (size > 100) {
                showError("Stack size should not exceed 100 for GUI display.");
                return;
            }

            maxSize = size;
            stack.clear();
            stackInitialized = true;

            setStackOperationsEnabled(true);
            updateStackDisplay();
            updateStatusLabels();

            appendToLog("Stack initialized with size: " + maxSize);
            statusLabel.setText("Status: Stack initialized and ready");
            statusLabel.setForeground(Color.GREEN);

        } catch (NumberFormatException e) {
            showError("Please enter a valid number for stack size.");
        }
    }

    /**
     * Push element to stack
     */
    private void pushElement() {
        if (!stackInitialized) {
            showError("Please initialize the stack first.");
            return;
        }

        String value = pushInput.getText().trim();
        if (value.isEmpty()) {
            showError("Please enter a value to push.");
            return;
        }

        if (stack.size() >= maxSize) {
            showError("Stack Overflow! Cannot push '" + value + "'. Stack is full.");
            appendToLog("PUSH FAILED: Stack overflow - " + value);
            return;
        }

        stack.add(value);
        pushInput.setText("");
        updateStackDisplay();
        updateStatusLabels();

        appendToLog("PUSHED: " + value + " (Size: " + stack.size() + "/" + maxSize + ")");
        statusLabel.setText("Status: Pushed '" + value + "' successfully");
        statusLabel.setForeground(Color.GREEN);
    }

    /**
     * Pop element from stack
     */
    private void popElement() {
        if (!stackInitialized) {
            showError("Please initialize the stack first.");
            return;
        }

        if (stack.isEmpty()) {
            showError("Stack Underflow! Cannot pop from empty stack.");
            appendToLog("POP FAILED: Stack underflow - stack is empty");
            return;
        }

        String poppedValue = stack.remove(stack.size() - 1);
        updateStackDisplay();
        updateStatusLabels();

        appendToLog("POPPED: " + poppedValue + " (Size: " + stack.size() + "/" + maxSize + ")");
        statusLabel.setText("Status: Popped '" + poppedValue + "' successfully");
        statusLabel.setForeground(Color.ORANGE);
    }

    /**
     * Peek at top element
     */
    private void peekElement() {
        if (!stackInitialized) {
            showError("Please initialize the stack first.");
            return;
        }

        if (stack.isEmpty()) {
            showError("Stack is empty. Nothing to peek.");
            appendToLog("PEEK FAILED: Stack is empty");
            return;
        }

        String topValue = stack.get(stack.size() - 1);
        appendToLog("PEEKED: " + topValue + " (top element)");
        statusLabel.setText("Status: Top element is '" + topValue + "'");
        statusLabel.setForeground(Color.MAGENTA);

        // Highlight the top element in the list
        stackDisplay.setSelectedIndex(0);
    }

    /**
     * Clear the stack
     */
    private void clearStack() {
        if (!stackInitialized) {
            showError("Please initialize the stack first.");
            return;
        }

        int elementsCleared = stack.size();
        stack.clear();
        updateStackDisplay();
        updateStatusLabels();

        appendToLog("CLEARED: Removed " + elementsCleared + " elements from stack");
        statusLabel.setText("Status: Stack cleared successfully");
        statusLabel.setForeground(Color.RED);
    }

    /**
     * Update the visual display of the stack
     */
    private void updateStackDisplay() {
        listModel.clear();

        if (stack.isEmpty()) {
            listModel.addElement("(empty stack)");
        } else {
            // Display stack from top to bottom
            for (int i = stack.size() - 1; i >= 0; i--) {
                String prefix = (i == stack.size() - 1) ? "→ " : "  ";
                listModel.addElement(prefix + stack.get(i));
            }
        }
    }

    /**
     * Update status labels
     */
    private void updateStatusLabels() {
        if (stackInitialized) {
            stackInfoLabel.setText("Stack Info: Size " + stack.size() + "/" + maxSize +
                    " | " + (stack.isEmpty() ? "Empty" :
                    stack.size() == maxSize ? "Full" : "Available"));
        }
    }

    /**
     * Enable/disable stack operation buttons
     */
    private void setStackOperationsEnabled(boolean enabled) {
        pushButton.setEnabled(enabled);
        popButton.setEnabled(enabled);
        peekButton.setEnabled(enabled);
        clearButton.setEnabled(enabled);
        pushInput.setEnabled(enabled);
    }

    /**
     * Show error message
     */
    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
        statusLabel.setText("Status: " + message);
        statusLabel.setForeground(Color.RED);
    }

    /**
     * Append message to log area
     */
    private void appendToLog(String message) {
        logArea.append(java.time.LocalTime.now().toString().substring(0, 8) + " - " + message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    /**
     * Get the current stack state (for testing or external access)
     */
    public ArrayList<String> getStackContents() {
        return new ArrayList<>(stack);
    }

    /**
     * Get current stack size
     */
    public int getCurrentSize() {
        return stack.size();
    }

    /**
     * Get maximum stack size
     */
    public int getMaxSize() {
        return maxSize;
    }

    /**
     * Check if stack is initialized
     */
    public boolean isStackInitialized() {
        return stackInitialized;
    }
}
