//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

/*
 * Main5 (HeapifyGUI) - step-by-step MIN-HEAP builder.
 * Type numbers and click Build: buildMinHeap() calls heapify() from the last parent up to the root,
 * and every compare and swap is saved as a step you can walk through (Previous / Next / Auto Play).
 * Min-heap rule: every parent <= its children; the children of index i are 2i+1 and 2i+2. O(n).
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/HeapifyGUI"
 *   javac -d out src/*.java
 *   java -cp out Main5
 */

import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;                                         // java.awt also has a List class

public class Main5 extends JFrame {                            // this class IS the window
    private final JTextField input = new JTextField("10, 5, 20, 2, 8, 15, 30", 26);
    private final JLabel stepLabel = new JLabel();
    private final JTextArea explanation = new JTextArea(5, 42);
    private final TreePanel tree = new TreePanel();
    private final JButton previous = new JButton("◀ Previous");
    private final JButton next = new JButton("Next ▶");
    private final JButton play = new JButton("▶ Auto Play");
    private final List<Step> steps = new ArrayList<>();        // every recorded snapshot, in order
    private int position = 0;
    private final javax.swing.Timer timer;                     // full name: java.util also has a Timer

    // One saved step: the array, the highlighted indexes and the message.
    static class Step {
        final int[] heap;
        final int active, compare, swapped;                    // indexes to color (-1 = none)
        final String message;
        Step(int[] heap, int active, int compare, int swapped, String message) {
            this.heap = heap.clone();                          // clone, so later swaps don't change this snapshot
            this.active = active;                              // orange: current parent
            this.compare = compare;                            // green: child being compared
            this.swapped = swapped;                            // pink: where the value moved
            this.message = message;
        }
    }

    public Main5() {
        super("Min Heap - Step-by-Step Simulator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(245, 247, 251));

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        top.add(new JLabel("Array:"));
        top.add(input);
        JButton build = new JButton("Build / Restart");
        top.add(build);
        add(top, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(6, 6));
        center.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        tree.setPreferredSize(new Dimension(850, 370));
        center.add(tree, BorderLayout.CENTER);
        JPanel lower = new JPanel(new BorderLayout(6, 6));
        stepLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        lower.add(stepLabel, BorderLayout.NORTH);
        explanation.setEditable(false);
        explanation.setLineWrap(true);
        explanation.setWrapStyleWord(true);
        explanation.setFont(new Font("Monospaced", Font.PLAIN, 14));
        explanation.setBackground(new Color(237, 244, 255));
        explanation.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        lower.add(new JScrollPane(explanation), BorderLayout.CENTER);
        lower.setPreferredSize(new Dimension(850, 155));
        center.add(lower, BorderLayout.SOUTH);
        add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        bottom.add(previous);
        bottom.add(play);
        bottom.add(next);
        add(bottom, BorderLayout.SOUTH);

        timer = new javax.swing.Timer(1100, e -> {             // every 1.1 s while Auto Play is on
            if (position < steps.size() - 1) {
                position++;
                showStep();
            } else stopPlayback();
        });
        build.addActionListener(e -> rebuild());
        previous.addActionListener(e -> {
            stopPlayback();
            if (position > 0) position--;
            showStep();
        });
        next.addActionListener(e -> {
            stopPlayback();
            if (position < steps.size() - 1) position++;
            showStep();
        });
        play.addActionListener(e -> {
            if (timer.isRunning()) stopPlayback();
            else {
                if (position == steps.size() - 1) position = 0;
                play.setText("⏸ Pause");
                timer.start();
            }
        });
        rebuild();
        setSize(950, 710);
        setLocationRelativeTo(null);
    }

    private void stopPlayback() {
        timer.stop();
        play.setText("▶ Auto Play");
    }

    private void record(int[] heap, int active, int compare, int swapped, String message) {
        steps.add(new Step(heap, active, compare, swapped, message));
    }

    // The same min-heapify algorithm, with snapshots for teaching.
    public void heapify(int[] heap, int i, int len) {
        int smallest = i;                                      // assume the parent is the smallest
        int left = 2 * i + 1;                                  // left child
        int right = 2 * i + 2;                                 // right child
        record(heap, i, -1, -1,
                "heapify(heap, " + i + ", " + len + ")\n" +
                        "Left = 2 × " + i + " + 1 = " + left +
                        "; Right = 2 × " + i + " + 2 = " + right +
                        ".\nStart with smallest = " + i + " (value " + heap[i] + ").");

        if (left < len) {                                      // left child exists
            record(heap, i, left, -1,
                    "Check left child: " + left + " < " + len + " (valid).\n" +
                            "Compare heap[" + left + "] = " + heap[left] +
                            " with heap[" + smallest + "] = " + heap[smallest] + "." +
                            (heap[left] < heap[smallest] ? " Left is smaller, so smallest = " + left + "." : " Keep smallest = " + smallest + "."));
            if (heap[left] < heap[smallest]) smallest = left;
        } else {
            record(heap, i, -1, -1, "Left index " + left + " >= " + len + ": no left child. Skip.");
        }

        if (right < len) {
            record(heap, i, right, -1,
                    "Check right child: " + right + " < " + len + " (valid).\n" +
                            "Compare heap[" + right + "] = " + heap[right] +
                            " with heap[" + smallest + "] = " + heap[smallest] + "." +
                            (heap[right] < heap[smallest] ? " Right is smaller, so smallest = " + right + "." : " Keep smallest = " + smallest + "."));
            if (heap[right] < heap[smallest]) smallest = right;
        } else {
            record(heap, i, -1, -1, "Right index " + right + " >= " + len + ": no right child. Skip.");
        }

        if (smallest != i) {                                   // a child is smaller: swap
            int a = heap[i], b = heap[smallest], destination = smallest;
            int temp = heap[i];
            heap[i] = heap[smallest];                          // smaller value moves up
            heap[smallest] = temp;                             // bigger value moves down
            record(heap, i, -1, destination,
                    "Swap: smallest (" + destination + ") != i (" + i + ").\n" +
                            "Swap " + a + " and " + b + ".\n" +
                            "Now recursively call heapify(heap, " + destination + ", " + len + ").");
            heapify(heap, destination, len);                   // recursion: the moved value may break the rule below
        } else {                                               // base case: parent <= children
            record(heap, i, -1, -1, "No swap: node " + i + " is already <= both existing children. This subtree satisfies the min-heap property.");
        }
    }

    // Turns any array into a min-heap, in place. O(n).
    public void buildMinHeap(int[] heap, int len) {
        int start = len / 2 - 1;                               // last parent; everything after it is a leaf
        record(heap, -1, -1, -1,
                "Original array: " + Arrays.toString(heap) + "\n" +
                        "First non-leaf index = floor(n / 2) - 1 = floor(" + len + " / 2) - 1 = " + start + ".\n" +
                        "Process nodes from index " + start + " down to index 0.");
        for (int i = start; i >= 0; i--) {                     // bottom-up, from the last parent to the root
            record(heap, i, -1, -1, "Build min heap: processing parent index " + i + ".\nCall heapify(heap, " + i + ", " + len + ").");
            heapify(heap, i, len);
        }
        record(heap, 0, -1, -1,
                "DONE! Min heap: " + Arrays.toString(heap) +
                        "\nEvery parent is <= its children. The minimum value is heap[0] = " + heap[0] + ".");
    }

    private void rebuild() {
        stopPlayback();
        try {
            String[] tokens = input.getText().trim().split("[,\\s]+");
            if (tokens.length == 0 || tokens.length > 31) throw new IllegalArgumentException("Enter 1 to 31 integers.");  // 31 values = 5 full levels
            int[] values = new int[tokens.length];
            for (int i = 0; i < tokens.length; i++) values[i] = Integer.parseInt(tokens[i]);
            steps.clear();
            buildMinHeap(values, values.length);
            position = 0;
            showStep();
        } catch (Exception ex) {                               // bad number, empty box or too many values
            JOptionPane.showMessageDialog(this, "Enter 1 to 31 integers separated by commas or spaces.", "Invalid array", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showStep() {
        if (steps.isEmpty()) return;
        Step s = steps.get(position);
        stepLabel.setText("Step " + (position + 1) + " of " + steps.size() + "    |    Current array: " + Arrays.toString(s.heap));
        explanation.setText(s.message + "\n\nFORMULAS: Left = 2i + 1   |   Right = 2i + 2   |   Parent = floor((i - 1) / 2)");
        explanation.setCaretPosition(0);
        tree.step = s;
        tree.repaint();
        previous.setEnabled(position > 0);
        next.setEnabled(position < steps.size() - 1);
    }

    // Draws the array as a tree: index i goes on level floor(log2(i + 1)).
    private static class TreePanel extends JPanel {
        Step step;
        TreePanel() { setBackground(Color.WHITE); }
        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (step == null) return;
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int n = step.heap.length;
            int levels = 32 - Integer.numberOfLeadingZeros(n);  // levels = bits needed for n
            int[] xs = new int[n], ys = new int[n];
            int width = getWidth();
            for (int i = 0; i < n; i++) {
                int level = 31 - Integer.numberOfLeadingZeros(i + 1);  // floor(log2(i + 1)): the level of index i
                int first = (1 << level) - 1;
                int slot = i - first;
                int count = 1 << level;
                xs[i] = (int) ((slot + 0.5) * width / count);
                ys[i] = 42 + level * Math.min(75, Math.max(42, (getHeight() - 95) / Math.max(1, levels - 1)));
            }
            g2.setStroke(new BasicStroke(2f));
            g2.setColor(new Color(165, 178, 198));
            for (int i = 1; i < n; i++) {
                int parent = (i - 1) / 2;                      // parent of i
                g2.drawLine(xs[parent], ys[parent], xs[i], ys[i]);
            }
            int radius = n > 15 ? 20 : 24;
            for (int i = 0; i < n; i++) {
                Color color = new Color(69, 117, 183);
                if (i == step.active) color = new Color(239, 153, 44);
                if (i == step.compare) color = new Color(51, 165, 119);
                if (i == step.swapped) color = new Color(194, 77, 144);
                g2.setColor(color);
                g2.fillOval(xs[i] - radius, ys[i] - radius, radius * 2, radius * 2);
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("SansSerif", Font.BOLD, 14));
                String value = Integer.toString(step.heap[i]);
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(value, xs[i] - fm.stringWidth(value) / 2, ys[i] + 5);
                g2.setColor(new Color(80, 91, 109));
                g2.setFont(new Font("SansSerif", Font.PLAIN, 11));
                String idx = "i=" + i;
                fm = g2.getFontMetrics();
                g2.drawString(idx, xs[i] - fm.stringWidth(idx) / 2, ys[i] + radius + 14);
            }
            g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
            g2.setColor(new Color(80, 91, 109));
            g2.drawString("Blue: normal     Orange: current parent     Green: compared child     Pink: swap destination", 12, getHeight() - 12);
            g2.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main5().setVisible(true));  // create and show the window on the Swing thread
    }
}
