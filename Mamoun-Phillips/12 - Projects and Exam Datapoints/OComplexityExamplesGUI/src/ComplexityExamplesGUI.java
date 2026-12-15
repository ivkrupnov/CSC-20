import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * ComplexityExamplesGUI.java
 *
 * Swing learning tool for common time and auxiliary-space complexities.
 * Select an example to view its Java loop code, enter n/m, and run a
 * limited sample. Code and results are displayed in scrollable text areas.
 *
 * Compatible with Java 8+.
 */
public class ComplexityExamplesGUI extends JFrame {
    private static final int MAX_OUTPUT_LINES = 100;

    private final JComboBox<String> exampleChooser;
    private final JTextField nField = new JTextField("5", 7);
    private final JTextField mField = new JTextField("2", 7);
    private final JTextArea codeArea = new JTextArea();
    private final JTextArea explanationArea = new JTextArea();
    private final JTextArea outputArea = new JTextArea();

    private final Example[] examples = new Example[] {
            new Example(
                    "1. Single loop — O(n)",
                    "for (int i = 0; i < n; i++) {\n" +
                            "    System.out.println(i);\n" +
                            "}",
                    "Time: O(n)\n" +
                            "The loop executes n times.\n\n" +
                            "Auxiliary space: O(1)\n" +
                            "Only a fixed number of variables are used."
            ),
            new Example(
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
            new Example(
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
            new Example(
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
            new Example(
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
            new Example(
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
            new Example(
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
            new Example(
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

    public ComplexityExamplesGUI() {
        super("Mamoun's Examples for Time & Space Complexity Explorer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 650));
        setSize(1100, 780);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(new EmptyBorder(12, 12, 12, 12));
        setContentPane(root);

        JLabel title = new JLabel("Mamoun's Examples for Midterm CSC 20:Java Time & Space Complexity Explorer");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        root.add(title, BorderLayout.NORTH);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        exampleChooser = new JComboBox<String>(getExampleTitles());
        controls.add(new JLabel("Complexity example:"));
        exampleChooser.setPreferredSize(new Dimension(300, 28));
        controls.add(exampleChooser);
        controls.add(new JLabel("n:"));
        nField.setToolTipText("Enter n (1 to 10000)");
        controls.add(nField);
        controls.add(new JLabel("m:"));
        mField.setToolTipText("Enter m (1 to 10000); used by examples 3 and 5");
        controls.add(mField);
        JButton runButton = new JButton("Run Example");
        runButton.addActionListener(this::runSelectedExample);
        controls.add(runButton);

        JPanel top = new JPanel(new BorderLayout(4, 4));
        top.add(controls, BorderLayout.NORTH);
        JLabel tip = new JLabel("Tip: select an example to browse its code; all code, explanations, and output panels can be scrolled.");
        tip.setBorder(new EmptyBorder(2, 8, 5, 8));
        top.add(tip, BorderLayout.SOUTH);

        JPanel content = new JPanel(new GridLayout(1, 2, 10, 10));
        codeArea.setEditable(false);
        codeArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        codeArea.setTabSize(4);
        explanationArea.setEditable(false);
        explanationArea.setFont(new Font("SansSerif", Font.PLAIN, 14));
        explanationArea.setLineWrap(true);
        explanationArea.setWrapStyleWord(true);

        content.add(makePanel("Java code", codeArea));
        content.add(makePanel("Complexity explanation", explanationArea));

        outputArea.setEditable(false);
        outputArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JScrollPane outputScroll = new JScrollPane(outputArea);
        outputScroll.setPreferredSize(new Dimension(900, 190));
        JPanel outputPanel = new JPanel(new BorderLayout());
        outputPanel.setBorder(BorderFactory.createTitledBorder("Sample execution output"));
        outputPanel.add(outputScroll, BorderLayout.CENTER);

        JPanel center = new JPanel(new BorderLayout(8, 8));
        center.add(top, BorderLayout.NORTH);
        center.add(content, BorderLayout.CENTER);
        center.add(outputPanel, BorderLayout.SOUTH);
        root.add(center, BorderLayout.CENTER);

        exampleChooser.addActionListener(e -> showSelectedExample());
        showSelectedExample();
        outputArea.setText("Choose an example and click Run Example to see sample loop values.\n" +
                "Output is limited to " + MAX_OUTPUT_LINES + " lines to keep the interface responsive.");
    }

    private String[] getExampleTitles() {
        String[] titles = new String[examples.length];
        for (int i = 0; i < examples.length; i++) titles[i] = examples[i].title;
        return titles;
    }

    private JPanel makePanel(String title, JTextArea area) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(title));
        panel.add(new JScrollPane(area), BorderLayout.CENTER);
        return panel;
    }

    private void showSelectedExample() {
        int index = exampleChooser.getSelectedIndex();
        if (index < 0) return;
        Example example = examples[index];
        codeArea.setText(example.code);
        codeArea.setCaretPosition(0);
        explanationArea.setText(example.explanation);
        explanationArea.setCaretPosition(0);
    }

    private void runSelectedExample(ActionEvent event) {
        int n;
        int m;
        try {
            n = Integer.parseInt(nField.getText().trim());
            m = Integer.parseInt(mField.getText().trim());
            if (n < 1 || n > 10000 || m < 1 || m > 10000) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Enter whole numbers between 1 and 10000 for n and m.",
                    "Invalid input", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int index = exampleChooser.getSelectedIndex();
        StringBuilder out = new StringBuilder();
        out.append("Example: ").append(examples[index].title).append('\n');
        out.append("Input: n = ").append(n).append(", m = ").append(m).append('\n');
        out.append("Showing at most ").append(MAX_OUTPUT_LINES).append(" output lines.\n\n");

        Counter counter = new Counter();
        switch (index) {
            case 0:
                for (int i = 0; i < n; i++) addLine(out, counter, "i = " + i);
                out.append("\nTotal loop iterations: ").append(n);
                break;
            case 1:
                for (int i = 0; i < n && counter.count < MAX_OUTPUT_LINES; i++) {
                    for (int j = 0; j < n && counter.count < MAX_OUTPUT_LINES; j++) {
                        addLine(out, counter, "i = " + i + ", j = " + j);
                    }
                }
                out.append("\nTotal loop-body executions: ").append((long) n * n);
                break;
            case 2:
                for (int i = 0; i < n && counter.count < MAX_OUTPUT_LINES; i++) {
                    for (int j = 0; j < m && counter.count < MAX_OUTPUT_LINES; j++) {
                        addLine(out, counter, "i = " + i + ", j = " + j);
                    }
                }
                out.append("\nTotal loop-body executions: ").append((long) n * m);
                break;
            case 3:
                for (int i = 0; i < n && counter.count < MAX_OUTPUT_LINES; i++) {
                    for (int j = 0; j < n && counter.count < MAX_OUTPUT_LINES; j++) {
                        for (int k = 0; k < n && counter.count < MAX_OUTPUT_LINES; k++) {
                            addLine(out, counter, "i = " + i + ", j = " + j + ", k = " + k);
                        }
                    }
                }
                out.append("\nTotal loop-body executions: ").append((long) n * n * n);
                break;
            case 4:
                long stepCount = 0;
                for (int i = 0; i < n; i += m) {
                    stepCount++;
                    if (counter.count < MAX_OUTPUT_LINES) addLine(out, counter, "i = " + i);
                }
                out.append("\nTotal loop iterations: ").append(stepCount);
                out.append("\nApproximation: ceil(n/m) = ").append(((long) n + m - 1) / m);
                break;
            case 5:
                long nLogCount = 0;
                for (int i = 0; i < n; i++) {
                    for (long j = 1; j < n; j *= 2) {
                        nLogCount++;
                        if (counter.count < MAX_OUTPUT_LINES) addLine(out, counter, "i = " + i + ", j = " + j);
                    }
                }
                out.append("\nTotal loop-body executions: ").append(nLogCount);
                break;
            case 6:
                long squareCount = 0;
                for (int i = 0; i < n; i++) {
                    for (long j = 2; j < n; ) {
                        squareCount++;
                        if (counter.count < MAX_OUTPUT_LINES) addLine(out, counter, "i = " + i + ", j = " + j);
                        if (j > (long) n / j) break;
                        j *= j;
                    }
                }
                out.append("\nTotal loop-body executions: ").append(squareCount);
                break;
            case 7:
                for (int i = 0; i < n; i++) {
                    if (n >= 2) addLine(out, counter, "i = " + i + ", j = 1");
                }
                out.append("\nTotal loop-body executions: ").append(n >= 2 ? n : 0);
                if (n == 1) out.append("\nFor n = 1, the condition j < n is false, so the inner loop does not run.");
                break;
            default:
                out.append("No example selected.");
        }

        if (counter.count >= MAX_OUTPUT_LINES) {
            out.append("\n... sample output truncated ...");
        }
        out.append("\n\n").append(examples[index].explanation);
        outputArea.setText(out.toString());
        outputArea.setCaretPosition(0);
    }

    private void addLine(StringBuilder out, Counter counter, String line) {
        if (counter.count < MAX_OUTPUT_LINES) {
            out.append(line).append('\n');
            counter.count++;
        }
    }

    private static class Counter {
        int count = 0;
    }

    private static class Example {
        final String title;
        final String code;
        final String explanation;

        Example(String title, String code, String explanation) {
            this.title = title;
            this.code = code;
            this.explanation = explanation;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Use the default Swing look and feel if the system one is unavailable.
            }
            new ComplexityExamplesGUI().setVisible(true);
        });
    }
}

