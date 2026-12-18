/*
 * MatrixGUI - the Swing window for the Week 16 matrix calculator.
 * Pick an operation, edit Matrix A and Matrix B (or the filter), and click Calculate.
 * It uses the same parsing and math as the console version (Main10 + MatrixProcessing).
 * Start it with: java -cp out Main10 --gui  (or run this file's main).
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/2 - Assignments/2D Array and Matrix Processing"
 *   javac -d out src/*.java
 *   java -cp out MatrixGUI
 */

import java.awt.*;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/** Edit a pair of matrices and calculate with the same methods as the console. */
public final class MatrixGUI extends JPanel {                  // extends JPanel: this class IS a panel
    private static final long serialVersionUID = 1L;
    private static final Color INK = new Color(27, 46, 59);
    private static final Color GREEN = new Color(0, 97, 77);
    private static final Color PAPER = new Color(243, 246, 247);
    private static final Color ERROR = new Color(165, 48, 35);

    private final JComboBox<Main10.Operation> operation = new JComboBox<>(Main10.Operation.values());  // drop-down of the 6 operations
    private final JTextArea left = new JTextArea();            // Matrix A box
    private final JTextArea right = new JTextArea();           // Matrix B or filter box
    private final JTextArea result = new JTextArea();          // read-only answer box
    private final JLabel rightTitle = new JLabel();
    private final JLabel resultTitle = new JLabel("Result");
    private final JLabel status = new JLabel(" ");
    private final JButton calculate = new JButton("Calculate");

    /** Constructor: builds the whole layout and wires up the event listeners. */
    public MatrixGUI() {
        super(new BorderLayout(0, 18));                        // JPanel's constructor: BorderLayout with an 18 px gap
        setBackground(PAPER);
        setBorder(BorderFactory.createEmptyBorder(24, 26, 20, 26));

        // Header: title on the left, drop-down and Reset on the right, hint below.
        JPanel header = new JPanel(new BorderLayout(0, 10));
        header.setOpaque(false);
        JLabel title = new JLabel("Matrix calculator");
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 27));
        title.setForeground(INK);
        header.add(title, BorderLayout.WEST);
        JButton reset = new JButton("Reset example");
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        controls.setOpaque(false);
        operation.getAccessibleContext().setAccessibleName("Operation");
        controls.add(operation);
        controls.add(reset);
        header.add(controls, BorderLayout.EAST);
        JLabel hint = new JLabel("Choose an example or edit the inputs. Use spaces between integers and one line per row.");
        hint.setForeground(INK);
        header.add(hint, BorderLayout.SOUTH);
        add(header, BorderLayout.NORTH);

        // Middle: Matrix A | Matrix B or Filter | Result.
        JPanel matrices = new JPanel(new GridLayout(1, 3, 14, 0));  // three boxes side by side
        matrices.setOpaque(false);
        matrices.add(panel(new JLabel("Matrix A"), left, Color.WHITE));
        matrices.add(panel(rightTitle, right, Color.WHITE));
        result.setEditable(false);                             // read-only
        matrices.add(panel(resultTitle, result, new Color(221, 242, 233)));
        add(matrices, BorderLayout.CENTER);

        // Bottom: status text and the Calculate button.
        JPanel bottom = new JPanel(new BorderLayout(12, 0));
        bottom.setOpaque(false);
        bottom.add(status, BorderLayout.CENTER);
        bottom.add(calculate, BorderLayout.EAST);
        add(bottom, BorderLayout.SOUTH);

        // Events.
        // Clearing stale results keeps the displayed answer tied to the current inputs.
        DocumentListener edits = new DocumentListener() {      // anonymous class: any edit clears the old result
            public void insertUpdate(DocumentEvent e) { clearResult(); }
            public void removeUpdate(DocumentEvent e) { clearResult(); }
            public void changedUpdate(DocumentEvent e) { clearResult(); }
        };
        left.getDocument().addDocumentListener(edits);
        right.getDocument().addDocumentListener(edits);
        operation.addActionListener(e -> loadExample());       // new choice -> load its example
        reset.addActionListener(e -> loadExample());           // reload the example
        calculate.addActionListener(e -> calculateResult());   // run the math
        loadExample();                                         // fill the boxes at start-up
    }

    // One card: a label on top and a scrollable text box below.
    private JPanel panel(JLabel label, JTextArea area, Color background) {
        JPanel panel = new JPanel(new BorderLayout(0, 14));
        panel.setBackground(background);
        panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        label.setLabelFor(area);
        label.setForeground(area.isEditable() ? INK : GREEN);  // dark text for inputs, green for the result
        label.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        panel.add(label, BorderLayout.NORTH);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 18));  // monospaced so the numbers line up
        area.setBackground(background);
        area.setForeground(label.getForeground());
        area.setCaretColor(GREEN);
        JScrollPane scroll = new JScrollPane(area);            // scroll bars for big matrices
        scroll.setBorder(null);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    /** Returns the Operation object currently picked in the drop-down. */
    private Main10.Operation selected() {
        return (Main10.Operation) operation.getSelectedItem();  // cast: getSelectedItem() returns Object
    }

    /** Puts the chosen operation's example matrices into the boxes and calculates them. */
    private void loadExample() {
        Main10.Operation op = selected();
        rightTitle.setText(op.secondLabel());
        left.setText(MatrixProcessing.formatMatrix(op.first));
        right.setText(MatrixProcessing.formatMatrix(op.second));
        left.setCaretPosition(0);
        right.setCaretPosition(0);
        calculateResult();
    }

    /** Empties the result box and resets the status message (called whenever input changes). */
    private void clearResult() {
        result.setText("");
        resultTitle.setText("Result");
        status.setForeground(INK);
        status.setText("Select Calculate to update the result.");
    }

    // Runs on Calculate: parse both boxes, run the operation, show the result (or the error in red).
    private void calculateResult() {
        clearResult();
        String input = "Matrix A";                             // which box is being read, for the error message
        try {
            int[][] a = Main10.parseMatrix(left.getText());    // text -> int[][]
            input = rightTitle.getText();
            int[][] b = Main10.parseMatrix(right.getText());
            input = "Dimensions";
            int[][] answer = selected().calculate(a, b);       // run the chosen operation
            result.setText(MatrixProcessing.formatMatrix(answer));
            result.setCaretPosition(0);
            resultTitle.setText("Result   " + Main10.size(answer));
            status.setForeground(GREEN);
            status.setText("Matrix A   " + Main10.size(a) + "       " + rightTitle.getText()
                    + "   " + Main10.size(b) + "       Result   " + Main10.size(answer));
        } catch (IllegalArgumentException ex) {                // bad number, uneven rows or wrong sizes
            status.setForeground(ERROR);
            status.setText(input + "  —  " + ex.getMessage());
        } catch (ArithmeticException ex) {                     // int overflow
            status.setForeground(ERROR);
            status.setText("The calculation overflowed. Try smaller integers.");
        }
    }

    /** Entry point for the window. Swing code must run on the Event Dispatch Thread. */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {                     // Swing code runs on the UI thread
            MatrixGUI calculator = new MatrixGUI();            // the object is created here
            JFrame window = new JFrame("CSC 20  |  Matrix calculator");
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setContentPane(calculator);
            window.getRootPane().setDefaultButton(calculator.calculate);  // Enter = click Calculate
            window.setMinimumSize(new Dimension(810, 390));
            window.setSize(960, 440);
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });
    }
}
