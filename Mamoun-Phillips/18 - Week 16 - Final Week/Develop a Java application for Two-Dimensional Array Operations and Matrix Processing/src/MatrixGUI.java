/*
 * =====================================================================================
 *  MatrixGUI.java  -  Week 16 Final: Swing window for the matrix calculator
 * =====================================================================================
 *  WHAT THIS FILE DOES
 *    Shows a window with: an Operation drop-down, two editable text boxes (Matrix A and
 *    Matrix B / Filter), a read-only Result box, and a Calculate button.
 *    When the user clicks Calculate, calculateResult() reads the two text boxes, turns
 *    them into int[][] with Main10.parseMatrix, runs the chosen Main10.Operation, and shows
 *    the answer. It uses the SAME math as the console version (MatrixProcessing).
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/18 - Week 16 - Final Week/Develop a Java application for Two-Dimensional Array Operations and Matrix Processing"
 *    javac -d out src/*.java
 *    java -cp out MatrixGUI
 *
 *  OOP / EVENT CONCEPTS (good exam talking points)
 *    - MatrixGUI "extends JPanel": it IS a panel (inheritance), so it can be put in a window.
 *    - The object STORES its state in fields: the text areas, the labels, the combo box.
 *    - addActionListener(e -> calculateResult()): when the button is clicked, Swing calls
 *      calculateResult() on this object. That method reads the fields, computes, and
 *      updates the "result" and "status" fields -> the object's state changes.
 * =====================================================================================
 */
import java.awt.*;                                                 // layouts (BorderLayout...), Color, Font, Dimension
import javax.swing.*;                                              // Swing widgets: JPanel, JLabel, JButton, JTextArea, JFrame...
import javax.swing.event.DocumentEvent;                            // event object sent when text in a box changes
import javax.swing.event.DocumentListener;                         // interface for "text changed" callbacks

/** Edit a pair of matrices and calculate with the same methods as the console. */
public final class MatrixGUI extends JPanel {                      // final = no class can extend this one; extends JPanel = it is a panel
    private static final long serialVersionUID = 1L;               // required id for Serializable Swing classes (silences a warning)
    private static final Color INK = new Color(27, 46, 59);        // dark blue-grey text colour (R, G, B)
    private static final Color GREEN = new Color(0, 97, 77);       // green used for results / success
    private static final Color PAPER = new Color(243, 246, 247);   // light grey window background
    private static final Color ERROR = new Color(165, 48, 35);     // red used for error messages

    // ---------- FIELDS: the widgets this object owns (its "state") ----------
    private final JComboBox<Main10.Operation> operation = new JComboBox<>(Main10.Operation.values()); // drop-down listing all 6 operations
    private final JTextArea left = new JTextArea();                // editable box for Matrix A
    private final JTextArea right = new JTextArea();               // editable box for Matrix B or the filter
    private final JTextArea result = new JTextArea();              // read-only box that shows the answer
    private final JLabel rightTitle = new JLabel();                // title above the right box ("Matrix B" or "Filter")
    private final JLabel resultTitle = new JLabel("Result");       // title above the result box
    private final JLabel status = new JLabel(" ");                 // status / error line at the bottom
    private final JButton calculate = new JButton("Calculate");    // the button that runs the math

    /** Constructor: builds the whole layout and wires up the event listeners. */
    public MatrixGUI() {
        super(new BorderLayout(0, 18));                            // call JPanel's constructor with a BorderLayout (18 px vertical gap)
        setBackground(PAPER);                                      // panel background colour
        setBorder(BorderFactory.createEmptyBorder(24, 26, 20, 26)); // inner padding: top, left, bottom, right

        // ----- HEADER (top): title on the left, drop-down + reset on the right, hint below -----
        JPanel header = new JPanel(new BorderLayout(0, 10));       // a sub-panel for the top area
        header.setOpaque(false);                                   // transparent so the PAPER colour shows through
        JLabel title = new JLabel("Matrix calculator");            // big heading text
        title.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 27));   // bold, 27 pt
        title.setForeground(INK);                                  // text colour
        header.add(title, BorderLayout.WEST);                      // place heading on the left
        JButton reset = new JButton("Reset example");              // button that reloads the example inputs
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0)); // row of controls, right-aligned
        controls.setOpaque(false);                                 // transparent
        operation.getAccessibleContext().setAccessibleName("Operation"); // name read out by screen readers
        controls.add(operation);                                   // add drop-down
        controls.add(reset);                                       // add reset button
        header.add(controls, BorderLayout.EAST);                   // place controls on the right
        JLabel hint = new JLabel("Choose an example or edit the inputs. Use spaces between integers and one line per row.");
        hint.setForeground(INK);                                   // hint text colour
        header.add(hint, BorderLayout.SOUTH);                      // hint under the title row
        add(header, BorderLayout.NORTH);                           // put the header at the top of this panel

        // ----- CENTER: three boxes side by side (A | B or Filter | Result) -----
        JPanel matrices = new JPanel(new GridLayout(1, 3, 14, 0)); // 1 row, 3 equal columns, 14 px gap
        matrices.setOpaque(false);
        matrices.add(panel(new JLabel("Matrix A"), left, Color.WHITE));     // card for Matrix A
        matrices.add(panel(rightTitle, right, Color.WHITE));                // card for Matrix B / Filter
        result.setEditable(false);                                 // the user cannot type in the result box
        matrices.add(panel(resultTitle, result, new Color(221, 242, 233))); // light-green card for the result
        add(matrices, BorderLayout.CENTER);                        // the three cards fill the middle

        // ----- BOTTOM: status text on the left, Calculate button on the right -----
        JPanel bottom = new JPanel(new BorderLayout(12, 0));
        bottom.setOpaque(false);
        bottom.add(status, BorderLayout.CENTER);                   // status text takes the remaining width
        bottom.add(calculate, BorderLayout.EAST);                  // button on the right
        add(bottom, BorderLayout.SOUTH);                           // bottom row of the window

        // ----- EVENTS: what happens when the user does something -----
        // Clearing stale results keeps the displayed answer tied to the current inputs.
        DocumentListener edits = new DocumentListener() {          // anonymous class implementing the interface
            public void insertUpdate(DocumentEvent e) { clearResult(); }   // text typed  -> clear old result
            public void removeUpdate(DocumentEvent e) { clearResult(); }   // text deleted -> clear old result
            public void changedUpdate(DocumentEvent e) { clearResult(); }  // style changed -> clear old result
        };
        left.getDocument().addDocumentListener(edits);             // watch the Matrix A box
        right.getDocument().addDocumentListener(edits);            // watch the Matrix B box
        operation.addActionListener(e -> loadExample());           // new drop-down choice -> load that example (lambda = short listener)
        reset.addActionListener(e -> loadExample());               // Reset button -> reload the example
        calculate.addActionListener(e -> calculateResult());       // Calculate button -> do the math
        loadExample();                                             // fill the boxes for the first operation at start-up
    }

    /**
     * Helper that builds one "card": a label on top and a scrollable text area below.
     * Inputs: the label, the text area, the background colour.  Returns: the finished panel.
     */
    private JPanel panel(JLabel label, JTextArea area, Color background) {
        JPanel panel = new JPanel(new BorderLayout(0, 14));        // label on top, text area in the middle
        panel.setBackground(background);                           // card colour
        panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16)); // padding inside the card
        label.setLabelFor(area);                                   // accessibility: this label describes that text area
        label.setForeground(area.isEditable() ? INK : GREEN);      // editable boxes get dark text, result gets green
        label.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));   // bold 16 pt label
        panel.add(label, BorderLayout.NORTH);                      // label at the top
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 18));   // monospaced so numbers line up in columns
        area.setBackground(background);                            // same colour as the card
        area.setForeground(label.getForeground());                 // same text colour as the label
        area.setCaretColor(GREEN);                                 // colour of the blinking cursor
        JScrollPane scroll = new JScrollPane(area);                // adds scroll bars if the matrix is big
        scroll.setBorder(null);                                    // no border around the scroll pane
        panel.add(scroll, BorderLayout.CENTER);                    // text area fills the card
        return panel;                                              // give the card back to the caller
    }

    /** Returns the Operation object currently picked in the drop-down. */
    private Main10.Operation selected() {
        return (Main10.Operation) operation.getSelectedItem();       // getSelectedItem() returns Object, so cast it
    }

    /** Puts the chosen operation's example matrices into the boxes and calculates them. */
    private void loadExample() {
        Main10.Operation op = selected();                            // which operation is selected?
        rightTitle.setText(op.secondLabel());                      // "Matrix B" or "Filter"
        left.setText(MatrixProcessing.formatMatrix(op.first));     // show example A as text
        right.setText(MatrixProcessing.formatMatrix(op.second));   // show example B / filter as text
        left.setCaretPosition(0);                                  // scroll the A box back to the top
        right.setCaretPosition(0);                                 // scroll the B box back to the top
        calculateResult();                                         // show the answer straight away
    }

    /** Empties the result box and resets the status message (called whenever input changes). */
    private void clearResult() {
        result.setText("");                                        // no stale answer
        resultTitle.setText("Result");                             // remove the old size from the title
        status.setForeground(INK);                                 // normal text colour
        status.setText("Select Calculate to update the result.");  // tell the user what to do
    }

    /**
     * THE MAIN EVENT HANDLER - runs when Calculate is clicked.
     * 1) parse both text boxes into int[][]  2) run the selected operation
     * 3) show the result and sizes, or show an error message in red.
     */
    private void calculateResult() {
        clearResult();                                             // start from a clean state
        String input = "Matrix A";                                 // remembers which step we are on, for error messages
        try {
            int[][] a = Main10.parseMatrix(left.getText());          // text in the left box -> 2-D array
            input = rightTitle.getText();                          // now we are parsing the right box
            int[][] b = Main10.parseMatrix(right.getText());         // text in the right box -> 2-D array
            input = "Dimensions";                                  // now any error is about mismatched sizes
            int[][] answer = selected().calculate(a, b);           // run add / subtract / multiply / convolution
            result.setText(MatrixProcessing.formatMatrix(answer)); // show the answer as a lined-up grid
            result.setCaretPosition(0);                            // scroll result to the top
            resultTitle.setText("Result   " + Main10.size(answer));  // e.g. "Result   3 x 3"
            status.setForeground(GREEN);                           // success colour
            status.setText("Matrix A   " + Main10.size(a) + "       " + rightTitle.getText()
                    + "   " + Main10.size(b) + "       Result   " + Main10.size(answer)); // summary of all sizes
        } catch (IllegalArgumentException ex) {                    // bad number, uneven rows, or wrong sizes
            status.setForeground(ERROR);                           // red
            status.setText(input + "  —  " + ex.getMessage());     // e.g. "Matrix A - Row 2 needs 3 values."
        } catch (ArithmeticException ex) {                         // the math overflowed an int
            status.setForeground(ERROR);
            status.setText("The calculation overflowed. Try smaller integers.");
        }
    }

    /** Entry point for the window. Swing code must run on the Event Dispatch Thread. */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {                         // schedule the code below on Swing's UI thread
            MatrixGUI calculator = new MatrixGUI();                // OBJECT CREATED HERE: build the panel
            JFrame window = new JFrame("CSC 20  |  Matrix calculator"); // the top-level window with a title bar
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // closing the window ends the program
            window.setContentPane(calculator);                     // put our panel inside the window
            window.getRootPane().setDefaultButton(calculator.calculate); // pressing Enter clicks Calculate
            window.setMinimumSize(new Dimension(810, 390));        // smallest allowed size
            window.setSize(960, 440);                              // starting size
            window.setLocationRelativeTo(null);                    // centre on screen
            window.setVisible(true);                               // show it
        });
    }
}
