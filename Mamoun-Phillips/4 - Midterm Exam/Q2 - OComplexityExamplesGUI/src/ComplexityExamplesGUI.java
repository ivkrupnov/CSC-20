/*
 * =====================================================================================
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/4 - Midterm Exam/Q2 - OComplexityExamplesGUI"
 *    javac -d out src/*.java
 *    java -cp out ComplexityExamplesGUI
 *
 *  HOW IT WORKS (event flow)
 *    - The "examples" array holds 8 Example OBJECTS; each stores a title, the loop code
 *      as text, and an explanation of its Big-O.
 *    - Choosing in the drop-down -> showSelectedExample() copies that object's text into
 *      the two text areas.
 *    - Clicking "Run Example" -> runSelectedExample() reads n and m, runs the REAL loop
 *      for that example, counts the loop-body executions, and prints sample lines.
 *    See ComplexityExamples.java (console version) for the same 8 patterns.
 * =====================================================================================
 */
import javax.swing.*;                                              // JFrame, JPanel, JLabel, JButton, JTextArea ...
import javax.swing.border.EmptyBorder;                             // blank padding around a panel
import java.awt.*;                                                 // layouts, Font, Dimension
import java.awt.event.ActionEvent;                                 // event passed to button listeners
import java.util.ArrayList;                                        // (imported but not used)
import java.util.List;                                             // (imported but not used)

/**
 * ComplexityExamplesGUI.java
 *
 * Swing learning tool for common time and auxiliary-space complexities.
 * Select an example to view its Java loop code, enter n/m, and run a
 * limited sample. Code and results are displayed in scrollable text areas.
 *
 * Compatible with Java 8+.
 */
public class ComplexityExamplesGUI extends JFrame {               // this object IS the window
    private static final int MAX_OUTPUT_LINES = 100;               // cap on sample lines so huge n does not freeze the GUI

    private final JComboBox<String> exampleChooser;                // drop-down of example titles (created in the constructor)
    private final JTextField nField = new JTextField("5", 7);      // input for n, default "5", 7 columns wide
    private final JTextField mField = new JTextField("2", 7);      // input for m, default "2"
    private final JTextArea codeArea = new JTextArea();            // shows the example's Java code
    private final JTextArea explanationArea = new JTextArea();     // shows the Big-O explanation
    private final JTextArea outputArea = new JTextArea();          // shows the sample run output

    // ARRAY OF OBJECTS: 8 Example objects, each built with new Example(title, code, explanation).
    // The strings below are just text shown in the window; "\n" makes a new line and
    // "\"" is a double-quote inside a string.
    private final Example[] examples = new Example[] {
            new Example(                                       // example 1: (title in the drop-down, code shown, Big-O explanation)
                    "1. Single loop — O(n)",                   // title
                    "for (int i = 0; i < n; i++) {\n" +        // the loop code, one string joined with +
                            "    System.out.println(i);\n" +
                            "}",
                    "Time: O(n)\n" +                           // the explanation text
                            "The loop executes n times.\n\n" +
                            "Auxiliary space: O(1)\n" +
                            "Only a fixed number of variables are used."
            ),
            new Example(                                       // example 2
                    "2. Two nested loops — O(n^2)",
                    "for (int i = 0; i < n; i++) {\n" +
                            "    for (int j = 0; j < n; j++) {\n" +
                            "        System.out.println(i + \", \" + j);\n" +
                            "    }\n" +
                            "}",
                    "Time: O(n^2)\n" +
                            "The inner loop runs n times for each of the n outer-loop iterations: n × n.\n\n" +
                            "Auxiliary space: O(1)\n" +
                            "The loop counters use constant space."
            ),
            new Example(                                       // example 3
                    "3. Nested loops n × m — O(nm)",
                    "for (int i = 0; i < n; i++) {\n" +
                            "    for (int j = 0; j < m; j++) {\n" +
                            "        System.out.println(i + \", \" + j);\n" +
                            "    }\n" +
                            "}",
                    "Time: O(nm)\n" +
                            "The outer loop runs n times and the inner loop runs m times per outer iteration.\n\n" +
                            "Auxiliary space: O(1)\n" +
                            "Only a fixed number of loop counters are used."
            ),
            new Example(                                       // example 4
                    "4. Three nested loops — O(n^3)",
                    "for (int i = 0; i < n; i++) {\n" +
                            "    for (int j = 0; j < n; j++) {\n" +
                            "        for (int k = 0; k < n; k++) {\n" +
                            "            System.out.println(i + \", \" + j + \", \" + k);\n" +
                            "        }\n" +
                            "    }\n" +
                            "}",
                    "Time: O(n^3)\n" +
                            "Three nested loops each run n times: n × n × n.\n\n" +
                            "Auxiliary space: O(1)\n" +
                            "Three counters do not grow with n."
            ),
            new Example(                                       // example 5
                    "5. Increment by m — O(n/m) iterations",
                    "for (int i = 0; i < n; i += m) {\n" +
                            "    System.out.println(i);\n" +
                            "}",
                    "Time: O(n/m) iterations when m is a variable step size.\n" +
                            "The counter advances by m each time, so there are about n/m iterations.\n" +
                            "If m is a fixed constant, this simplifies to O(n).\n\n" +
                            "Auxiliary space: O(1)\n" +
                            "Only the counter and a fixed number of variables are stored."
            ),
            new Example(                                       // example 6
                    "6. Double j — O(n log n)",
                    "for (int i = 0; i < n; i++) {\n" +
                            "    for (int j = 1; j < n; j *= 2) {\n" +
                            "        System.out.println(i + \", \" + j);\n" +
                            "    }\n" +
                            "}",
                    "Time: O(n log n)\n" +
                            "The outer loop runs n times. The inner loop visits 1, 2, 4, 8, ... and therefore runs O(log n) times.\n\n" +
                            "Auxiliary space: O(1)\n" +
                            "Only loop counters are stored."
            ),
            new Example(                                       // example 7
                    "7. Square j — O(n log log n)",
                    "for (int i = 0; i < n; i++) {\n" +
                            "    for (long j = 2; j < n; j = j * j) {\n" +
                            "        System.out.println(i + \", \" + j);\n" +
                            "    }\n" +
                            "}",
                    "Time: O(n log log n)\n" +
                            "The inner values grow 2, 4, 16, 256, ... . Repeated squaring makes the inner loop run O(log log n) times.\n\n" +
                            "Auxiliary space: O(1)\n" +
                            "Only a fixed number of variables are stored.\n\n" +
                            "Note: this is the mathematical loop pattern. The sample runner avoids numeric overflow."
            ),
            new Example(                                       // example 8
                    "8. Multiply j by n — O(n)",
                    "for (int i = 0; i < n; i++) {\n" +
                            "    for (long j = 1; j < n; j *= n) {\n" +
                            "        System.out.println(i + \", \" + j);\n" +
                            "    }\n" +
                            "}",
                    "Time: O(n), for n >= 2.\n" +
                            "The inner loop starts at j = 1. After one update, j becomes n, so j < n is false. The inner loop runs once for each outer-loop iteration.\n\n" +
                            "Auxiliary space: O(1)\n" +
                            "Only a fixed number of variables are used."
            )
    };

    /** Constructor: builds the window layout and hooks up the events. */
    public ComplexityExamplesGUI() {
        super("Mamoun's Examples for Time & Space Complexity Explorer"); // JFrame constructor sets the title
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);            // closing the window ends the program
        setMinimumSize(new Dimension(900, 650));                   // smallest allowed size
        setSize(1100, 780);                                        // starting size
        setLocationRelativeTo(null);                               // centre on screen

        JPanel root = new JPanel(new BorderLayout(10, 10));        // main container
        root.setBorder(new EmptyBorder(12, 12, 12, 12));           // padding
        setContentPane(root);                                      // use it as the window's content

        JLabel title = new JLabel("Mamoun's Examples for Midterm CSC 20:Java Time & Space Complexity Explorer");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        root.add(title, BorderLayout.NORTH);                       // title at the top

        // --- controls row: drop-down, n, m, Run button ---
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4)); // left-to-right row
        exampleChooser = new JComboBox<String>(getExampleTitles()); // fill the drop-down with the 8 titles
        controls.add(new JLabel("Complexity example:"));
        exampleChooser.setPreferredSize(new Dimension(300, 28));
        controls.add(exampleChooser);
        controls.add(new JLabel("n:"));
        nField.setToolTipText("Enter n (1 to 10000)");             // hover help
        controls.add(nField);
        controls.add(new JLabel("m:"));
        mField.setToolTipText("Enter m (1 to 10000); used by examples 3 and 5");
        controls.add(mField);
        JButton runButton = new JButton("Run Example");
        runButton.addActionListener(this::runSelectedExample);     // method reference: click -> runSelectedExample(event)
        controls.add(runButton);

        JPanel top = new JPanel(new BorderLayout(4, 4));
        top.add(controls, BorderLayout.NORTH);
        JLabel tip = new JLabel("Tip: select an example to browse its code; all code, explanations, and output panels can be scrolled.");
        tip.setBorder(new EmptyBorder(2, 8, 5, 8));
        top.add(tip, BorderLayout.SOUTH);

        // --- middle: code on the left, explanation on the right ---
        JPanel content = new JPanel(new GridLayout(1, 2, 10, 10)); // two equal columns
        codeArea.setEditable(false);                               // read-only
        codeArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14)); // code font
        codeArea.setTabSize(4);
        explanationArea.setEditable(false);
        explanationArea.setFont(new Font("SansSerif", Font.PLAIN, 14));
        explanationArea.setLineWrap(true);                         // wrap long lines
        explanationArea.setWrapStyleWord(true);                    // wrap at word boundaries

        content.add(makePanel("Java code", codeArea));
        content.add(makePanel("Complexity explanation", explanationArea));

        // --- bottom: sample output ---
        outputArea.setEditable(false);
        outputArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JScrollPane outputScroll = new JScrollPane(outputArea);    // scroll bars for long output
        outputScroll.setPreferredSize(new Dimension(900, 190));
        JPanel outputPanel = new JPanel(new BorderLayout());
        outputPanel.setBorder(BorderFactory.createTitledBorder("Sample execution output"));
        outputPanel.add(outputScroll, BorderLayout.CENTER);

        JPanel center = new JPanel(new BorderLayout(8, 8));        // stack: controls / content / output
        center.add(top, BorderLayout.NORTH);
        center.add(content, BorderLayout.CENTER);
        center.add(outputPanel, BorderLayout.SOUTH);
        root.add(center, BorderLayout.CENTER);

        exampleChooser.addActionListener(e -> showSelectedExample()); // new selection -> show its code/explanation
        showSelectedExample();                                     // show example 1 at start
        outputArea.setText("Choose an example and click Run Example to see sample loop values.\n" +
                "Output is limited to " + MAX_OUTPUT_LINES + " lines to keep the interface responsive.");
    }

    /** Builds a String[] of the example titles for the drop-down. O(8). */
    private String[] getExampleTitles() {
        String[] titles = new String[examples.length];             // same length as the examples array
        for (int i = 0; i < examples.length; i++) titles[i] = examples[i].title; // copy each title
        return titles;
    }

    /** Wraps a text area in a titled, scrollable panel. */
    private JPanel makePanel(String title, JTextArea area) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(title));  // border with a title
        panel.add(new JScrollPane(area), BorderLayout.CENTER);
        return panel;
    }

    /** EVENT: drop-down changed -> show that Example object's code and explanation. */
    private void showSelectedExample() {
        int index = exampleChooser.getSelectedIndex();             // 0..7 (or -1 if nothing selected)
        if (index < 0) return;
        Example example = examples[index];                         // look up the object in the array - O(1)
        codeArea.setText(example.code);                            // read the object's stored data
        codeArea.setCaretPosition(0);                              // scroll to the top
        explanationArea.setText(example.explanation);
        explanationArea.setCaretPosition(0);
    }

    /** EVENT: Run Example clicked -> validate n/m, run the chosen loop, show sample output and counts. */
    private void runSelectedExample(ActionEvent event) {
        int n;
        int m;
        try {
            n = Integer.parseInt(nField.getText().trim());         // text -> int
            m = Integer.parseInt(mField.getText().trim());
            if (n < 1 || n > 10000 || m < 1 || m > 10000) {        // keep inputs in a safe range
                throw new NumberFormatException();                 // treat out-of-range like bad input
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,                    // pop-up warning box
                    "Enter whole numbers between 1 and 10000 for n and m.",
                    "Invalid input", JOptionPane.WARNING_MESSAGE);
            return;                                                // stop - do not run anything
        }

        int index = exampleChooser.getSelectedIndex();             // which example?
        StringBuilder out = new StringBuilder();                   // collects the output text
        out.append("Example: ").append(examples[index].title).append('\n');
        out.append("Input: n = ").append(n).append(", m = ").append(m).append('\n');
        out.append("Showing at most ").append(MAX_OUTPUT_LINES).append(" output lines.\n\n");

        Counter counter = new Counter();                           // small object that counts printed lines
        switch (index) {
            case 0:                                                // O(n)
                for (int i = 0; i < n; i++) addLine(out, counter, "i = " + i);
                out.append("\nTotal loop iterations: ").append(n);
                break;
            case 1:                                                // O(n^2) - loops stop early once 100 lines are shown
                for (int i = 0; i < n && counter.count < MAX_OUTPUT_LINES; i++) {
                    for (int j = 0; j < n && counter.count < MAX_OUTPUT_LINES; j++) {
                        addLine(out, counter, "i = " + i + ", j = " + j);
                    }
                }
                out.append("\nTotal loop-body executions: ").append((long) n * n); // the real total is computed by formula
                break;
            case 2:                                                // O(n*m)
                for (int i = 0; i < n && counter.count < MAX_OUTPUT_LINES; i++) {
                    for (int j = 0; j < m && counter.count < MAX_OUTPUT_LINES; j++) {
                        addLine(out, counter, "i = " + i + ", j = " + j);
                    }
                }
                out.append("\nTotal loop-body executions: ").append((long) n * m);
                break;
            case 3:                                                // O(n^3)
                for (int i = 0; i < n && counter.count < MAX_OUTPUT_LINES; i++) {
                    for (int j = 0; j < n && counter.count < MAX_OUTPUT_LINES; j++) {
                        for (int k = 0; k < n && counter.count < MAX_OUTPUT_LINES; k++) {
                            addLine(out, counter, "i = " + i + ", j = " + j + ", k = " + k);
                        }
                    }
                }
                out.append("\nTotal loop-body executions: ").append((long) n * n * n);
                break;
            case 4:                                                // O(n/m): i jumps by m
                long stepCount = 0;
                for (int i = 0; i < n; i += m) {
                    stepCount++;                                   // count every iteration (even unprinted ones)
                    if (counter.count < MAX_OUTPUT_LINES) addLine(out, counter, "i = " + i);
                }
                out.append("\nTotal loop iterations: ").append(stepCount);
                out.append("\nApproximation: ceil(n/m) = ").append(((long) n + m - 1) / m); // integer ceiling trick
                break;
            case 5:                                                // O(n log n): j doubles
                long nLogCount = 0;
                for (int i = 0; i < n; i++) {
                    for (long j = 1; j < n; j *= 2) {
                        nLogCount++;
                        if (counter.count < MAX_OUTPUT_LINES) addLine(out, counter, "i = " + i + ", j = " + j);
                    }
                }
                out.append("\nTotal loop-body executions: ").append(nLogCount);
                break;
            case 6:                                                // O(n log log n): j squares
                long squareCount = 0;
                for (int i = 0; i < n; i++) {
                    for (long j = 2; j < n; ) {
                        squareCount++;
                        if (counter.count < MAX_OUTPUT_LINES) addLine(out, counter, "i = " + i + ", j = " + j);
                        if (j > (long) n / j) break;               // j*j would pass n -> stop (avoids overflow)
                        j *= j;
                    }
                }
                out.append("\nTotal loop-body executions: ").append(squareCount);
                break;
            case 7:                                                // O(n): inner loop runs once (j: 1 -> n)
                for (int i = 0; i < n; i++) {
                    if (n >= 2) addLine(out, counter, "i = " + i + ", j = 1");
                }
                out.append("\nTotal loop-body executions: ").append(n >= 2 ? n : 0);
                if (n == 1) out.append("\nFor n = 1, the condition j < n is false, so the inner loop does not run.");
                break;
            default:
                out.append("No example selected.");
        }

        if (counter.count >= MAX_OUTPUT_LINES) {                   // we hit the 100-line cap
            out.append("\n... sample output truncated ...");
        }
        out.append("\n\n").append(examples[index].explanation);    // repeat the explanation under the output
        outputArea.setText(out.toString());                        // show everything
        outputArea.setCaretPosition(0);
    }

    /** Adds one line to the output if we are still under the 100-line cap. */
    private void addLine(StringBuilder out, Counter counter, String line) {
        if (counter.count < MAX_OUTPUT_LINES) {
            out.append(line).append('\n');
            counter.count++;                                       // changes the Counter object's state
        }
    }

    /** Tiny mutable object so addLine can update the count (an int parameter alone would be a copy). */
    private static class Counter {
        int count = 0;
    }

    /** Data object for one example: title, code text, explanation text. */
    private static class Example {
        final String title;                                        // final = set once in the constructor
        final String code;
        final String explanation;

        Example(String title, String code, String explanation) {
            this.title = title;
            this.code = code;
            this.explanation = explanation;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {                         // GUI work on the Swing thread
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); // look like a native Mac/Windows app
            } catch (Exception ignored) {
                // Use the default Swing look and feel if the system one is unavailable.
            }
            new ComplexityExamplesGUI().setVisible(true);          // create and show the window
        });
    }
}
