import java.awt.*;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/** Edit a pair of matrices and calculate with the same methods as the console. */
public final class MatrixGUI extends JPanel {
    private static final long serialVersionUID = 1L;
    private static final Color INK = new Color(27, 46, 59);
    private static final Color GREEN = new Color(0, 97, 77);
    private static final Color PAPER = new Color(243, 246, 247);
    private static final Color ERROR = new Color(165, 48, 35);

    private final JComboBox<Main.Operation> operation = new JComboBox<>(Main.Operation.values());
    private final JTextArea left = new JTextArea();
    private final JTextArea right = new JTextArea();
    private final JTextArea result = new JTextArea();
    private final JLabel rightTitle = new JLabel();
    private final JLabel resultTitle = new JLabel("Result");
    private final JLabel status = new JLabel(" ");
    private final JButton calculate = new JButton("Calculate");

    public MatrixGUI() {
        super(new BorderLayout(0, 18));
        setBackground(PAPER);
        setBorder(BorderFactory.createEmptyBorder(24, 26, 20, 26));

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

        JPanel matrices = new JPanel(new GridLayout(1, 3, 14, 0));
        matrices.setOpaque(false);
        matrices.add(panel(new JLabel("Matrix A"), left, Color.WHITE));
        matrices.add(panel(rightTitle, right, Color.WHITE));
        result.setEditable(false);
        matrices.add(panel(resultTitle, result, new Color(221, 242, 233)));
        add(matrices, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout(12, 0));
        bottom.setOpaque(false);
        bottom.add(status, BorderLayout.CENTER);
        bottom.add(calculate, BorderLayout.EAST);
        add(bottom, BorderLayout.SOUTH);

        // Clearing stale results keeps the displayed answer tied to the current inputs.
        DocumentListener edits = new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { clearResult(); }
            public void removeUpdate(DocumentEvent e) { clearResult(); }
            public void changedUpdate(DocumentEvent e) { clearResult(); }
        };
        left.getDocument().addDocumentListener(edits);
        right.getDocument().addDocumentListener(edits);
        operation.addActionListener(e -> loadExample());
        reset.addActionListener(e -> loadExample());
        calculate.addActionListener(e -> calculateResult());
        loadExample();
    }

    private JPanel panel(JLabel label, JTextArea area, Color background) {
        JPanel panel = new JPanel(new BorderLayout(0, 14));
        panel.setBackground(background);
        panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        label.setLabelFor(area);
        label.setForeground(area.isEditable() ? INK : GREEN);
        label.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        panel.add(label, BorderLayout.NORTH);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 18));
        area.setBackground(background);
        area.setForeground(label.getForeground());
        area.setCaretColor(GREEN);
        JScrollPane scroll = new JScrollPane(area);
        scroll.setBorder(null);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private Main.Operation selected() {
        return (Main.Operation) operation.getSelectedItem();
    }

    private void loadExample() {
        Main.Operation op = selected();
        rightTitle.setText(op.secondLabel());
        left.setText(MatrixProcessing.formatMatrix(op.first));
        right.setText(MatrixProcessing.formatMatrix(op.second));
        left.setCaretPosition(0);
        right.setCaretPosition(0);
        calculateResult();
    }

    private void clearResult() {
        result.setText("");
        resultTitle.setText("Result");
        status.setForeground(INK);
        status.setText("Select Calculate to update the result.");
    }

    private void calculateResult() {
        clearResult();
        String input = "Matrix A";
        try {
            int[][] a = Main.parseMatrix(left.getText());
            input = rightTitle.getText();
            int[][] b = Main.parseMatrix(right.getText());
            input = "Dimensions";
            int[][] answer = selected().calculate(a, b);
            result.setText(MatrixProcessing.formatMatrix(answer));
            result.setCaretPosition(0);
            resultTitle.setText("Result   " + Main.size(answer));
            status.setForeground(GREEN);
            status.setText("Matrix A   " + Main.size(a) + "       " + rightTitle.getText()
                    + "   " + Main.size(b) + "       Result   " + Main.size(answer));
        } catch (IllegalArgumentException ex) {
            status.setForeground(ERROR);
            status.setText(input + "  —  " + ex.getMessage());
        } catch (ArithmeticException ex) {
            status.setForeground(ERROR);
            status.setText("The calculation overflowed. Try smaller integers.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MatrixGUI calculator = new MatrixGUI();
            JFrame window = new JFrame("CSC 20  |  Matrix calculator");
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setContentPane(calculator);
            window.getRootPane().setDefaultButton(calculator.calculate);
            window.setMinimumSize(new Dimension(810, 390));
            window.setSize(960, 440);
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });
    }
}
