/*
 * =====================================================================================
 *  StackGUI.java  -  a STACK of Strings with a Swing window
 * =====================================================================================
 *  WHAT THIS FILE DOES
 *    1) Type a capacity and click "Initialize Stack".
 *    2) Push values, Pop, Peek, or Clear. The right panel shows the stack TOP FIRST
 *       (the top has an arrow), and the bottom panel logs every operation with the time.
 *
 *  DATA STRUCTURE: STACK (LIFO) stored in ArrayList<String> stack.
 *    The END of the ArrayList is the TOP of the stack.
 *      push  = stack.add(value)                 O(1) amortized
 *      pop   = stack.remove(stack.size() - 1)   O(1)
 *      peek  = stack.get(stack.size() - 1)      O(1)
 *      updateStackDisplay (redraw whole list)   O(n)
 *    maxSize is the capacity chosen by the user -> "Stack Overflow" when full,
 *    "Stack Underflow" when popping an empty stack.
 *
 *  EVENT FLOW (exam talking point): click Push -> ActionListener -> pushElement()
 *    -> reads pushInput, checks edge cases, stack.add(value) (OBJECT STATE CHANGES),
 *    -> updateStackDisplay() + updateStatusLabels() + appendToLog().
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/4 - Midterm Exam/Q5 - Test Stack 2 GUI"
 *    javac -d out src/*.java
 *    java -cp out StackLauncher
 * =====================================================================================
 */
import javax.swing.*;                                              // Swing widgets
import javax.swing.border.TitledBorder;                            // border with a title
import java.awt.*;                                                 // layouts, Color, Font, Graphics2D
import java.awt.event.ActionEvent;                                 // button-click event
import java.awt.event.ActionListener;                              // interface for click handlers
import java.awt.image.BufferedImage;                               // in-memory image (for the window icon)
import java.util.ArrayList;                                        // the list that stores the stack

/**
 * Stack GUI Application - Main Implementation
 * Provides a graphical interface for stack operations
 */
public class StackGUI extends JFrame {                             // this object IS the window
    // Stack implementation
    private ArrayList<String> stack;                               // the stack data; last element = TOP
    private int maxSize;                                           // capacity set by the user
    private boolean stackInitialized = false;                      // false until "Initialize Stack" succeeds

    // GUI Components
    private JTextField sizeInput;                                  // capacity input
    private JTextField pushInput;                                  // value to push
    private JButton initButton;
    private JButton pushButton;
    private JButton popButton;
    private JButton peekButton;
    private JButton clearButton;
    private JList<String> stackDisplay;                            // visual list of the stack (top first)
    private DefaultListModel<String> listModel;                    // the data behind stackDisplay
    private JLabel statusLabel;                                    // last action / error message
    private JLabel stackInfoLabel;                                 // "Size 3/5 | Available"
    private JTextArea logArea;                                     // operation history
    private JScrollPane logScrollPane;                             // scroll bars for the log

    /**
     * Constructor - Initialize the GUI
     */
    public StackGUI() {
        initializeComponents();                                    // 1. create widgets + empty stack
        setupLayout();                                             // 2. arrange them in panels
        setupEventHandlers();                                      // 3. connect buttons to methods
        setWindowProperties();                                     // 4. title, size, icon
    }

    /**
     * Initialize all GUI components
     */
    private void initializeComponents() {
        // Initialize stack
        stack = new ArrayList<>();                                 // empty stack
        maxSize = 0;                                               // no capacity until initialized

        // Input components
        sizeInput = new JTextField(10);                            // 10 columns wide
        pushInput = new JTextField(15);

        // Buttons
        initButton = new JButton("Initialize Stack");
        pushButton = new JButton("Push");
        popButton = new JButton("Pop");
        peekButton = new JButton("Peek");
        clearButton = new JButton("Clear");

        // List for stack display
        listModel = new DefaultListModel<>();                      // model = the items; JList = how they look
        stackDisplay = new JList<>(listModel);
        stackDisplay.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        stackDisplay.setFont(new Font("Monospaced", Font.PLAIN, 14));

        // Labels
        statusLabel = new JLabel("Status: Stack not initialized");
        stackInfoLabel = new JLabel("Stack Info: Size 0/0");

        // Log area
        logArea = new JTextArea(8, 30);                            // 8 rows x 30 columns
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        logArea.setBackground(new Color(248, 248, 248));           // light grey
        logScrollPane = new JScrollPane(logArea);
        logScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        // Initially disable stack operation buttons
        setStackOperationsEnabled(false);                          // cannot push/pop before initializing

        // Add initial log message
        appendToLog("Welcome to Stack GUI! Please initialize the stack first.");
    }

    /**
     * Setup the layout of components
     */
    private void setupLayout() {
        setLayout(new BorderLayout());                             // NORTH / WEST / CENTER / SOUTH regions

        // Top panel - Stack initialization
        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.setBorder(new TitledBorder("Stack Initialization"));
        topPanel.add(new JLabel("Stack Size:"));
        topPanel.add(sizeInput);
        topPanel.add(initButton);

        // Left panel - Stack operations
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS)); // stack children vertically
        leftPanel.setBorder(new TitledBorder("Stack Operations"));

        // Push panel
        JPanel pushPanel = new JPanel(new FlowLayout());
        pushPanel.add(new JLabel("Enter value:"));
        pushPanel.add(pushInput);
        pushPanel.add(pushButton);

        // Button panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 5, 5)); // Pop | Peek | Clear
        buttonPanel.add(popButton);
        buttonPanel.add(peekButton);
        buttonPanel.add(clearButton);

        leftPanel.add(pushPanel);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 10))); // 10 px vertical spacer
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
        initButton.addActionListener(new ActionListener() {        // anonymous class implementing ActionListener
            @Override
            public void actionPerformed(ActionEvent e) {
                initializeStack();                                 // click -> set capacity
            }
        });

        // Push button
        pushButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pushElement();                                     // click -> push
            }
        });

        // Pop button
        popButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                popElement();                                      // click -> pop
            }
        });

        // Peek button
        peekButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                peekElement();                                     // click -> peek
            }
        });

        // Clear button
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearStack();                                      // click -> clear
            }
        });

        // Enter key support for inputs
        sizeInput.addActionListener(e -> initializeStack());       // pressing Enter in a text field fires its ActionListener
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
        int size = 32;                                             // 32 x 32 pixels
        BufferedImage icon = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB); // transparent image
        Graphics2D g2d = icon.createGraphics();                    // "pen" for drawing on the image
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); // smooth edges

        // Draw stack representation
        g2d.setColor(Color.BLUE);
        for (int i = 0; i < 4; i++) {
            g2d.fillRect(4, 4 + i * 6, 24, 4);                     // four bars stacked on top of each other
        }

        g2d.dispose();                                             // release drawing resources
        return icon;
    }

    /**
     * Initialize the stack with specified size
     * Edge cases: empty input, non-number, size <= 0, size > 100.
     */
    private void initializeStack() {
        try {
            String sizeText = sizeInput.getText().trim();
            if (sizeText.isEmpty()) {
                showError("Please enter a stack size.");
                return;
            }

            int size = Integer.parseInt(sizeText);                 // throws NumberFormatException on "abc"
            if (size <= 0) {
                showError("Stack size must be greater than 0.");
                return;
            }

            if (size > 100) {
                showError("Stack size should not exceed 100 for GUI display.");
                return;
            }

            maxSize = size;                                        // STATE CHANGE: new capacity
            stack.clear();                                         // start empty
            stackInitialized = true;                               // operations now allowed

            setStackOperationsEnabled(true);                       // enable Push/Pop/Peek/Clear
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
     * Time: O(1) for the push itself (+ O(n) to redraw the list).
     */
    private void pushElement() {
        if (!stackInitialized) {                                   // guard: must initialize first
            showError("Please initialize the stack first.");
            return;
        }

        String value = pushInput.getText().trim();                 // what the user typed
        if (value.isEmpty()) {                                     // edge case: nothing typed
            showError("Please enter a value to push.");
            return;
        }

        if (stack.size() >= maxSize) {                             // edge case: OVERFLOW
            showError("Stack Overflow! Cannot push '" + value + "'. Stack is full.");
            appendToLog("PUSH FAILED: Stack overflow - " + value);
            return;
        }

        stack.add(value);                                          // PUSH: add to the end (= new top)
        pushInput.setText("");                                     // clear the input box
        updateStackDisplay();                                      // redraw
        updateStatusLabels();

        appendToLog("PUSHED: " + value + " (Size: " + stack.size() + "/" + maxSize + ")");
        statusLabel.setText("Status: Pushed '" + value + "' successfully");
        statusLabel.setForeground(Color.GREEN);
    }

    /**
     * Pop element from stack
     * Time: O(1) for the pop itself.
     */
    private void popElement() {
        if (!stackInitialized) {
            showError("Please initialize the stack first.");
            return;
        }

        if (stack.isEmpty()) {                                     // edge case: UNDERFLOW
            showError("Stack Underflow! Cannot pop from empty stack.");
            appendToLog("POP FAILED: Stack underflow - stack is empty");
            return;
        }

        String poppedValue = stack.remove(stack.size() - 1);       // POP: remove the last element (the top)
        updateStackDisplay();
        updateStatusLabels();

        appendToLog("POPPED: " + poppedValue + " (Size: " + stack.size() + "/" + maxSize + ")");
        statusLabel.setText("Status: Popped '" + poppedValue + "' successfully");
        statusLabel.setForeground(Color.ORANGE);
    }

    /**
     * Peek at top element
     * Time: O(1). The stack is NOT changed.
     */
    private void peekElement() {
        if (!stackInitialized) {                               // must press Initialize first
            showError("Please initialize the stack first.");
            return;
        }

        if (stack.isEmpty()) {                                 // nothing to look at
            showError("Stack is empty. Nothing to peek.");
            appendToLog("PEEK FAILED: Stack is empty");
            return;
        }

        String topValue = stack.get(stack.size() - 1);            // PEEK: read the top without removing
        appendToLog("PEEKED: " + topValue + " (top element)");
        statusLabel.setText("Status: Top element is '" + topValue + "'");
        statusLabel.setForeground(Color.MAGENTA);

        // Highlight the top element in the list
        stackDisplay.setSelectedIndex(0);                          // row 0 in the display is the top
    }

    /**
     * Clear the stack
     */
    private void clearStack() {
        if (!stackInitialized) {
            showError("Please initialize the stack first.");
            return;
        }

        int elementsCleared = stack.size();                        // remember how many for the log
        stack.clear();                                             // remove all elements
        updateStackDisplay();
        updateStatusLabels();

        appendToLog("CLEARED: Removed " + elementsCleared + " elements from stack");
        statusLabel.setText("Status: Stack cleared successfully");
        statusLabel.setForeground(Color.RED);
    }

    /**
     * Update the visual display of the stack
     * Walks the ArrayList BACKWARDS so the top (last index) is shown first. O(n).
     */
    private void updateStackDisplay() {
        listModel.clear();                                         // wipe the old display

        if (stack.isEmpty()) {
            listModel.addElement("(empty stack)");
        } else {
            // Display stack from top to bottom
            for (int i = stack.size() - 1; i >= 0; i--) {          // from last index down to 0
                String prefix = (i == stack.size() - 1) ? "→ " : "  "; // arrow marks the top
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
                    " | " + (stack.isEmpty() ? "Empty" :          // nested ternary: Empty / Full / Available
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
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE); // pop-up box
        statusLabel.setText("Status: " + message);
        statusLabel.setForeground(Color.RED);
    }

    /**
     * Append message to log area
     */
    private void appendToLog(String message) {
        logArea.append(java.time.LocalTime.now().toString().substring(0, 8) + " - " + message + "\n"); // "HH:MM:SS - msg"
        logArea.setCaretPosition(logArea.getDocument().getLength()); // auto-scroll to the newest line
    }

    /**
     * Get the current stack state (for testing or external access)
     */
    public ArrayList<String> getStackContents() {
        return new ArrayList<>(stack);                             // return a COPY so callers cannot change our stack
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
