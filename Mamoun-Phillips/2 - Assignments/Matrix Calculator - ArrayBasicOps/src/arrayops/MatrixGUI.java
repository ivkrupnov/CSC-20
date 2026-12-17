/*
 * ============================================================================
 *  MatrixGUI.java  (package arrayops)  -  Swing "Matrix Calculator" (3 tabs)
 * ============================================================================
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/2 - Assignments/Matrix Calculator - ArrayBasicOps"
 *    javac -d out src/arrayops/*.java
 *    java -cp out arrayops.MatrixGUI
 *
 *  THE THREE TABS
 *    1) Numerical Matrix : type two int matrices (one row per line, numbers
 *       separated by spaces or commas), pick an operation, click Calculate.
 *       -> calculateNumerical() -> parseNumericalMatrix() -> NumericalMatrix
 *    2) String Matrix    : two grids of words, click "Combine Words".
 *       -> calculateStrings() -> StringMatrix.add() -> WordLibrary.combine()
 *    3) Word Library     : shows every known combination and lets the user
 *       add a new one. -> WordLibrary.addCombination()
 *
 *  DEFAULT DATA AND RESULTS
 *    A = -1 0 5 / 3 2 7 / 1 0 1      B = 0 1 0 (3 rows)
 *    Addition              -> -1 1 5 / 3 3 7 / 1 1 1
 *    Matrix Multiplication -> 0 4 0 / 0 12 0 / 0 2 0   (middle col = row sums)
 *    String A + B          -> Motorcycle Glass Steel / Pegasus Cyborg Dough /
 *                             Rainbow Pottery Cart
 *
 *  CLASSES USED : NumericalMatrix, StringMatrix, WordLibrary (same package,
 *                 so no import needed).
 *  ERROR HANDLING : bad input throws IllegalArgumentException in the parse
 *                 methods; it is caught and shown in a JOptionPane popup.
 *                 Size mismatches make the matrix methods return null.
 * ============================================================================
 */
package arrayops;                                         // file is in src/arrayops

import javax.swing.*;                                     // JFrame, JPanel, JTextArea, JButton, ...
import java.awt.*;                                        // BorderLayout, GridLayout, Font, Dimension

public class MatrixGUI extends JFrame {                   // this class IS the main window

    // Numerical Matrix components
    private JTextArea matrixA;                            // input box for matrix A
    private JTextArea matrixB;                            // input box for matrix B
    private JTextArea resultArea;                         // read-only output box
    private JComboBox<String> operations;                 // drop-down list of the 4 operations

    // String Matrix components
    private JTextArea stringA;                            // word grid A
    private JTextArea stringB;                            // word grid B
    private JTextArea stringResultArea;                   // combined words output

    // Word Library components
    private JTextArea libraryArea;                        // list of all known combinations

    // Constructor
    // Builds the window and its three tabs, then shows it.
    public MatrixGUI() {

        setTitle("Matrix Calculator");                    // window title bar text
        setSize(800, 550);                                // width x height in pixels
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   // closing the window ends the program
        setLocationRelativeTo(null);                      // center on screen

        // Create tabs
        JTabbedPane tabs = new JTabbedPane();             // container that shows one panel per tab

        tabs.addTab("Numerical Matrix", createNumericalPanel()); // tab 1
        tabs.addTab("String Matrix", createStringPanel());       // tab 2
        tabs.addTab("Word Library", createLibraryPanel());       // tab 3

        add(tabs);                                        // put the tabs into the window

        setVisible(true);                                 // show the window
    }


    // ==========================================
    // NUMERICAL MATRIX TAB
    // ==========================================

    // Builds tab 1: two input boxes side by side, a drop-down, a button and a result box.
    private JPanel createNumericalPanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 10)); // 10 px gaps between regions

        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // padding

        // Input areas
        matrixA = new JTextArea("-1 0 5\n3 2 7\n1 0 1"); // default A (3x3), \n = new row
        matrixB = new JTextArea("0 1 0\n0 1 0\n0 1 0");  // default B (3x3)

        matrixA.setFont(new Font("Monospaced", Font.PLAIN, 16)); // fixed-width font keeps columns aligned
        matrixB.setFont(new Font("Monospaced", Font.PLAIN, 16));

        JScrollPane scrollA = new JScrollPane(matrixA);   // add scrollbars around each box
        JScrollPane scrollB = new JScrollPane(matrixB);

        scrollA.setBorder(
            BorderFactory.createTitledBorder("Matrix A")  // border with a caption
        );

        scrollB.setBorder(
            BorderFactory.createTitledBorder("Matrix B")
        );

        JPanel inputPanel = new JPanel(new GridLayout(1, 2, 10, 10)); // 1 row, 2 equal columns

        inputPanel.add(scrollA);                          // left
        inputPanel.add(scrollB);                          // right

        panel.add(inputPanel, BorderLayout.CENTER);       // inputs fill the middle

        // Operations
        String[] choices = {                              // index 0..3 used in calculateNumerical()
            "Addition",
            "Subtraction",
            "Element-wise Multiplication",
            "Matrix Multiplication"
        };

        operations = new JComboBox<>(choices);            // drop-down built from the array

        JButton calculateButton = new JButton("Calculate");

        JPanel controlPanel = new JPanel();               // default FlowLayout: left to right

        controlPanel.add(new JLabel("Operation:"));
        controlPanel.add(operations);
        controlPanel.add(calculateButton);

        // Result area
        resultArea = new JTextArea();
        resultArea.setEditable(false);                    // user can read but not type
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 16));

        JScrollPane resultScroll = new JScrollPane(resultArea);

        resultScroll.setPreferredSize(new Dimension(600, 140)); // give the result box some height

        resultScroll.setBorder(
            BorderFactory.createTitledBorder("Result")
        );

        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));

        bottomPanel.add(controlPanel, BorderLayout.NORTH); // controls above...
        bottomPanel.add(resultScroll, BorderLayout.CENTER); // ...the result box

        panel.add(bottomPanel, BorderLayout.SOUTH);       // bottom of the tab

        // Calculate button
        calculateButton.addActionListener(e -> calculateNumerical()); // CLICK -> calculateNumerical()

        return panel;                                     // the constructor adds it as a tab
    }


    // ==========================================
    // STRING MATRIX TAB
    // ==========================================

    // Builds tab 2: two word grids, a "Combine Words" button and a result box.
    private JPanel createStringPanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // String input areas
        stringA = new JTextArea(
            "Bicycle Sand Iron\nHorse Human Flour\nSun Clay Wood"     // default grid A (3x3 words)
        );

        stringB = new JTextArea(
            "Engine Heat Carbon\nWings Machine Water\nRain Fire Wheels" // default grid B (3x3 words)
        );

        stringA.setFont(new Font("Monospaced", Font.PLAIN, 16));  // monospaced font keeps the columns lined up
        stringB.setFont(new Font("Monospaced", Font.PLAIN, 16));

        JScrollPane scrollA = new JScrollPane(stringA);        // scroll bars appear when the text is too big
        JScrollPane scrollB = new JScrollPane(stringB);

        scrollA.setBorder(                                     // titled frame around grid A
            BorderFactory.createTitledBorder("String Matrix A")
        );

        scrollB.setBorder(                                     // titled frame around grid B
            BorderFactory.createTitledBorder("String Matrix B")
        );

        JPanel inputPanel = new JPanel(new GridLayout(1, 2, 10, 10)); // side by side

        inputPanel.add(scrollA);                               // left: grid A
        inputPanel.add(scrollB);                               // right: grid B

        panel.add(inputPanel, BorderLayout.CENTER);            // inputs in the middle of the tab

        // Combine button
        JButton combineButton = new JButton("Combine Words");  // runs StringMatrix.add() when clicked

        JPanel controlPanel = new JPanel();                    // FlowLayout panel just for the button
        controlPanel.add(combineButton);

        // Result area
        stringResultArea = new JTextArea();                    // where the combined grid is shown
        stringResultArea.setEditable(false);              // output only
        stringResultArea.setFont(                              // same monospaced font as the inputs
            new Font("Monospaced", Font.PLAIN, 16)
        );

        JScrollPane resultScroll = new JScrollPane(stringResultArea);  // scrollable result box

        resultScroll.setPreferredSize(new Dimension(600, 140));  // fixed height so the inputs keep their space

        resultScroll.setBorder(                                // titled frame around the result
            BorderFactory.createTitledBorder("Combined String Matrix")
        );

        JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));  // button on top, result below it

        bottomPanel.add(controlPanel, BorderLayout.NORTH);     // NORTH = top
        bottomPanel.add(resultScroll, BorderLayout.CENTER);    // CENTER = takes the rest

        panel.add(bottomPanel, BorderLayout.SOUTH);            // put it at the bottom of the tab

        // Combine button action
        combineButton.addActionListener(e -> calculateStrings()); // CLICK -> calculateStrings()

        return panel;
    }


    // ==========================================
    // WORD LIBRARY TAB
    // ==========================================

    // Builds tab 3: three text fields + "Add Combination" button, and the list of combinations.
    private JPanel createLibraryPanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Input fields
        JTextField firstWord = new JTextField();          // one-line text boxes
        JTextField secondWord = new JTextField();
        JTextField resultWord = new JTextField();

        // Input panel
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10)); // 4 rows x 2 columns (label | field)

        inputPanel.add(new JLabel("First Word:"));
        inputPanel.add(firstWord);

        inputPanel.add(new JLabel("Second Word:"));
        inputPanel.add(secondWord);

        inputPanel.add(new JLabel("Result:"));
        inputPanel.add(resultWord);

        // Add combination button
        JButton addButton = new JButton("Add Combination");

        inputPanel.add(addButton);                        // row 4, column 1
        inputPanel.add(new JLabel(""));                   // empty filler for row 4, column 2

        panel.add(inputPanel, BorderLayout.NORTH);

        // Library display
        libraryArea = new JTextArea();

        libraryArea.setEditable(false);
        libraryArea.setFont(
            new Font("Monospaced", Font.PLAIN, 14)
        );

        // Display existing combinations
        libraryArea.setText(WordLibrary.getAllCombinations()); // static call, one line per pair

        JScrollPane scrollPane = new JScrollPane(libraryArea);

        scrollPane.setBorder(
            BorderFactory.createTitledBorder("Available Combinations")
        );

        panel.add(scrollPane, BorderLayout.CENTER);

        // Add combination button action
        addButton.addActionListener(e -> {                // CLICK -> this lambda runs

            String first = firstWord.getText().trim();    // read the three fields
            String second = secondWord.getText().trim();
            String result = resultWord.getText().trim();

            try {

                // Add the combination to WordLibrary
                WordLibrary.addCombination(first, second, result); // throws if any field is blank

                // Refresh the displayed library
                libraryArea.setText(
                    WordLibrary.getAllCombinations()
                );

                // Clear input fields
                firstWord.setText("");
                secondWord.setText("");
                resultWord.setText("");

                JOptionPane.showMessageDialog(            // success popup
                    this,
                    "Combination added successfully!"
                );

            } catch (IllegalArgumentException ex) {       // blank field -> show the error text

                JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),                      // "All three fields must contain text."
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        return panel;
    }


    // ==========================================
    // NUMERICAL CALCULATIONS
    // ==========================================

    // Runs when "Calculate" is clicked: parse both boxes, run the chosen operation, show it.
    private void calculateNumerical() {

        resultArea.setText("");                           // clear the old result

        try {

            int[][] array1 = parseNumericalMatrix(matrixA.getText()); // text -> int[][]
            int[][] array2 = parseNumericalMatrix(matrixB.getText());

            NumericalMatrix a = new NumericalMatrix(array1); // wrap in objects
            NumericalMatrix b = new NumericalMatrix(array2);

            NumericalMatrix result = null;                // filled by the switch

            int selected = operations.getSelectedIndex(); // 0..3, matches the choices array

            switch (selected) {

                case 0:
                    result = a.add(b);                    // A + B
                    break;

                case 1:
                    result = a.subtract(b);               // A - B
                    break;

                case 2:
                    result = a.multiplyWise(b);           // element-wise A .* B
                    break;

                case 3:
                    result = a.multiply(b);               // true matrix product A x B
                    break;
            }

            // Check incompatible dimensions
            if (result == null) {                         // the matrix methods return null on a size mismatch

                String message;

                if (selected == 3) {                      // multiplication has a different size rule
                    message = "Columns of A must equal rows of B.";
                } else {
                    message = "Matrices must have the same dimensions.";
                }

                JOptionPane.showMessageDialog(            // error popup
                    this,
                    message,
                    "Matrix Error",
                    JOptionPane.ERROR_MESSAGE
                );

                return;                                   // stop here
            }

            resultArea.setText(result.toString());        // show the result matrix

        } catch (IllegalArgumentException e) {            // thrown by parseNumericalMatrix (empty / ragged / not a number)

            JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Input Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // ==========================================
    // STRING MATRIX CALCULATIONS
    // ==========================================

    // Runs when "Combine Words" is clicked.
    private void calculateStrings() {

        stringResultArea.setText("");                     // clear the old result

        try {

            String[][] array1 = parseStringMatrix(stringA.getText()); // text -> String[][]
            String[][] array2 = parseStringMatrix(stringB.getText());

            StringMatrix a = new StringMatrix(array1);
            StringMatrix b = new StringMatrix(array2);

            // Uses WordLibrary through StringMatrix.add()
            StringMatrix result = a.add(b);

            if (result == null) {                         // grids are different sizes

                JOptionPane.showMessageDialog(
                    this,
                    "String matrices must have the same dimensions.",
                    "Matrix Error",
                    JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            stringResultArea.setText(result.toString());  // show the combined words

        } catch (IllegalArgumentException e) {            // bad input from parseStringMatrix

            JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Input Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // ==========================================
    // PARSE NUMERICAL MATRIX
    // ==========================================

    // Converts text like "1 2\n3 4" into int[][] {{1,2},{3,4}}.
    // Throws IllegalArgumentException for empty text, uneven rows, or non-integers.
    private int[][] parseNumericalMatrix(String text) {

        if (text == null || text.trim().isEmpty()) {      // EDGE CASE: nothing typed
            throw new IllegalArgumentException(
                "Matrix cannot be empty."
            );
        }

        String[] rows = text.trim().split("\\R");         // split into lines (regex \R = any line break)

        int[][] result = new int[rows.length][];          // one int[] per row, filled below

        int columnCount = -1;                             // -1 = not known yet; set from the first row

        for (int i = 0; i < rows.length; i++) {           // each line of text

            String[] values = rows[i].trim().split("[,\\s]+"); // split on commas and/or whitespace

            if (columnCount == -1) {                      // first row decides the column count
                columnCount = values.length;
            }

            if (values.length != columnCount) {           // every row must match
                throw new IllegalArgumentException(
                    "All rows must have the same number of columns."
                );
            }

            result[i] = new int[values.length];           // allocate this row

            for (int j = 0; j < values.length; j++) {     // each number in the row

                try {
                    result[i][j] = Integer.parseInt(values[j]); // "7" -> 7

                } catch (NumberFormatException e) {       // "abc" or "2.5" are not ints

                    throw new IllegalArgumentException(   // re-throw as the type the caller catches
                        "Please enter valid integers."
                    );
                }
            }
        }

        return result;
    }


    // ==========================================
    // PARSE STRING MATRIX
    // ==========================================

    // Same as parseNumericalMatrix but keeps the words as Strings.
    private String[][] parseStringMatrix(String text) {

        if (text == null || text.trim().isEmpty()) {      // EDGE CASE: nothing typed
            throw new IllegalArgumentException(
                "String matrix cannot be empty."
            );
        }

        String[] rows = text.trim().split("\\R");         // one entry per line

        String[][] result = new String[rows.length][];

        int columnCount = -1;

        for (int i = 0; i < rows.length; i++) {

            if (rows[i].trim().isEmpty()) {               // a blank line in the middle
                throw new IllegalArgumentException(
                    "Matrix rows cannot be empty."
                );
            }

            String[] values = rows[i].trim().split("[,\\s]+"); // words separated by spaces/commas

            if (columnCount == -1) {
                columnCount = values.length;
            }

            if (values.length != columnCount) {           // rows must all have the same width
                throw new IllegalArgumentException(
                    "All rows must have the same number of columns."
                );
            }

            result[i] = new String[values.length];

            for (int j = 0; j < values.length; j++) {
                result[i][j] = values[j];                 // copy each word into the grid
            }
        }

        return result;
    }


    // ==========================================
    // MAIN METHOD
    // ==========================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new MatrixGUI()); // build the GUI on Swing's event thread

    }
}