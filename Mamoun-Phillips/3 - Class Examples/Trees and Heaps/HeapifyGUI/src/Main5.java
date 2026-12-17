//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
/*
 * ============================================================================
 *  Main5.java (HeapifyGUI)  -  Step-by-step MIN-HEAP builder (Swing)
 * ============================================================================
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/3 - Class Examples/Trees and Heaps/HeapifyGUI"
 *    javac -d out src/*.java
 *    java -cp out Main5
 *
 *  DATA STRUCTURE : MIN-HEAP stored in an ARRAY (a complete binary tree).
 *    For the node at index i:
 *      left child  = 2i + 1
 *      right child = 2i + 2
 *      parent      = (i - 1) / 2   (integer division)
 *    Min-heap rule: every parent <= its children, so heap[0] is the minimum.
 *
 *  ALGORITHM
 *    buildMinHeap : call heapify on every NON-LEAF node, from the last one
 *                   (index n/2 - 1) back to the root (index 0).
 *    heapify(i)   : find the smallest of i, left, right. If a child is
 *                   smaller, swap it up and heapify that child's index again
 *                   (the swapped-down value may still be too big).
 *
 *  BIG-O : heapify O(log n) (one path down the tree);
 *          buildMinHeap O(n) overall (most nodes are near the bottom).
 *
 *  TRACE for the default array [10, 5, 20, 2, 8, 15, 30]  (n = 7, start = 2)
 *    i=2 (20): children 15, 30 -> 15 smaller -> swap -> [10,5,15,2,8,20,30]
 *    i=1 (5) : children 2, 8   -> 2 smaller  -> swap -> [10,2,15,5,8,20,30]
 *    i=0 (10): children 2, 15  -> 2 smaller  -> swap -> [2,10,15,5,8,20,30]
 *       heapify(1) (10): children 5, 8 -> 5 smaller -> swap -> [2,5,15,10,8,20,30]
 *    DONE: [2, 5, 15, 10, 8, 20, 30], minimum = 2
 *
 *  HOW THE ANIMATION WORKS
 *    The algorithm runs ONCE when you click Build. Every important moment
 *    calls record(...), which saves a Step (a COPY of the array plus which
 *    indexes to color and a message) in the 'steps' list. The buttons only
 *    move 'position' through that list and repaint.
 * ============================================================================
 */
import javax.swing.*;                                     // JFrame, JButton, JLabel, JTextArea, ...
import java.awt.*;                                        // layouts, Color, Font, Graphics2D
import java.util.*;                                       // ArrayList, Arrays
import java.util.List;                                    // explicit: java.awt also has a List class

public class Main5 extends JFrame {                        // this class IS the window
    private final JTextField input = new JTextField("10, 5, 20, 2, 8, 15, 30", 26); // array input box (default data)
    private final JLabel stepLabel = new JLabel();        // "Step x of y | Current array: ..."
    private final JTextArea explanation = new JTextArea(5, 42); // text explaining the current step
    private final TreePanel tree = new TreePanel();       // drawing area for the heap as a tree
    private final JButton previous = new JButton("◀ Previous");
    private final JButton next = new JButton("Next ▶");
    private final JButton play = new JButton("▶ Auto Play");
    private final List<Step> steps = new ArrayList<>();   // every recorded snapshot, in order
    private int position = 0;                             // index of the step on screen
    private final javax.swing.Timer timer;                // full name: java.util also has a Timer

    // One snapshot of the algorithm: array contents + highlighted indexes + message.
    static class Step {
        final int[] heap;                                 // copy of the array at this moment
        final int active, compare, swapped;               // indexes to color (-1 = none)
        final String message;                             // explanation text
        Step(int[] heap, int active, int compare, int swapped, String message) {
            this.heap = heap.clone();                     // CLONE so later swaps don't change this snapshot
            this.active = active;                         // orange: current parent
            this.compare = compare;                       // green: child being compared
            this.swapped = swapped;                       // pink: where the value moved
            this.message = message;
        }
    }

    // Constructor: builds the window, wires the buttons, and records the default heap.
    public Main5() {
        super("Min Heap - Step-by-Step Simulator");      // window title
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   // closing the window ends the program
        setLayout(new BorderLayout(10, 10));              // NORTH / CENTER / SOUTH regions
        getContentPane().setBackground(new Color(245, 247, 251));

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10)); // top row: input + button
        top.add(new JLabel("Array:"));
        top.add(input);
        JButton build = new JButton("Build / Restart");
        top.add(build);
        add(top, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(6, 6)); // tree above, explanation below
        center.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        tree.setPreferredSize(new Dimension(850, 370));
        center.add(tree, BorderLayout.CENTER);
        JPanel lower = new JPanel(new BorderLayout(6, 6));     // lower area: step title + explanation
        stepLabel.setFont(new Font("SansSerif", Font.BOLD, 15));  // bold step title
        lower.add(stepLabel, BorderLayout.NORTH);              // title above the explanation
        explanation.setEditable(false);                   // read-only text
        explanation.setLineWrap(true);                         // wrap long lines...
        explanation.setWrapStyleWord(true);                    // ...between words
        explanation.setFont(new Font("Monospaced", Font.PLAIN, 14));  // fixed-width font for the array values
        explanation.setBackground(new Color(237, 244, 255));   // light blue background
        explanation.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));  // 10-pixel padding inside the box
        lower.add(new JScrollPane(explanation), BorderLayout.CENTER);  // scrolls if the text is long
        lower.setPreferredSize(new Dimension(850, 155));       // fixed height for this area
        center.add(lower, BorderLayout.SOUTH);                 // under the drawing
        add(center, BorderLayout.CENTER);                      // all of it in the middle of the window

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10)); // navigation buttons
        bottom.add(previous);
        bottom.add(play);
        bottom.add(next);
        add(bottom, BorderLayout.SOUTH);

        timer = new javax.swing.Timer(1100, e -> {        // every 1.1 s while Auto Play is on
            if (position < steps.size() - 1) {            // more steps left?
                position++;                               // advance one step
                showStep();
            } else stopPlayback();                        // reached the end
        });
        build.addActionListener(e -> rebuild());          // CLICK "Build / Restart" -> rebuild()
        previous.addActionListener(e -> {                 // CLICK "Previous"
            stopPlayback();
            if (position > 0) position--;                 // go back one step (not below 0)
            showStep();
        });
        next.addActionListener(e -> {                     // CLICK "Next"
            stopPlayback();
            if (position < steps.size() - 1) position++;  // go forward one step (not past the end)
            showStep();
        });
        play.addActionListener(e -> {                     // CLICK "Auto Play" / "Pause" (toggle)
            if (timer.isRunning()) stopPlayback();        // playing -> pause
            else {
                if (position == steps.size() - 1) position = 0; // at the end -> restart from step 1
                play.setText("⏸ Pause");
                timer.start();
            }
        });
        rebuild();                                        // record the steps for the default array
        setSize(950, 710);
        setLocationRelativeTo(null);                      // center on screen
    }

    // Stop auto play and reset the button text.
    private void stopPlayback() {
        timer.stop();
        play.setText("▶ Auto Play");
    }

    // Save a snapshot (Step) of the current state for the animation.
    private void record(int[] heap, int active, int compare, int swapped, String message) {
        steps.add(new Step(heap, active, compare, swapped, message));
    }

    // The same min-heapify algorithm, with snapshots for teaching.
    // Input: array, index i of the subtree root, len = number of heap elements.
    // After it returns, the subtree rooted at i satisfies the min-heap rule.
    public void heapify(int[] heap, int i, int len) {
        int smallest = i;                                 // assume the parent is the smallest
        int left = 2 * i + 1;                             // left child index
        int right = 2 * i + 2;                            // right child index
        record(heap, i, -1, -1,
                "heapify(heap, " + i + ", " + len + ")\n" +
                        "Left = 2 × " + i + " + 1 = " + left +
                        "; Right = 2 × " + i + " + 2 = " + right +
                        ".\nStart with smallest = " + i + " (value " + heap[i] + ").");

        if (left < len) {                                 // left child exists (index inside the array)
            record(heap, i, left, -1,
                    "Check left child: " + left + " < " + len + " (valid).\n" +
                            "Compare heap[" + left + "] = " + heap[left] +
                            " with heap[" + smallest + "] = " + heap[smallest] + "." +
                            (heap[left] < heap[smallest] ? " Left is smaller, so smallest = " + left + "." : " Keep smallest = " + smallest + "."));
            if (heap[left] < heap[smallest]) smallest = left; // left child is smaller
        } else {
            record(heap, i, -1, -1, "Left index " + left + " >= " + len + ": no left child. Skip.");
        }

        if (right < len) {                                // right child exists
            record(heap, i, right, -1,
                    "Check right child: " + right + " < " + len + " (valid).\n" +
                            "Compare heap[" + right + "] = " + heap[right] +
                            " with heap[" + smallest + "] = " + heap[smallest] + "." +
                            (heap[right] < heap[smallest] ? " Right is smaller, so smallest = " + right + "." : " Keep smallest = " + smallest + "."));
            if (heap[right] < heap[smallest]) smallest = right; // right child is the smallest so far
        } else {
            record(heap, i, -1, -1, "Right index " + right + " >= " + len + ": no right child. Skip.");
        }

        if (smallest != i) {                              // a child is smaller than the parent -> fix it
            int a = heap[i], b = heap[smallest], destination = smallest; // values saved for the message
            int temp = heap[i];                           // classic 3-step swap
            heap[i] = heap[smallest];                     // smaller value moves UP
            heap[smallest] = temp;                        // bigger value moves DOWN
            record(heap, i, -1, destination,
                    "Swap: smallest (" + destination + ") != i (" + i + ").\n" +
                            "Swap " + a + " and " + b + ".\n" +
                            "Now recursively call heapify(heap, " + destination + ", " + len + ").");
            heapify(heap, destination, len);              // RECURSION: the moved-down value may break the rule below
        } else {                                          // BASE CASE: parent already <= children
            record(heap, i, -1, -1, "No swap: node " + i + " is already <= both existing children. This subtree satisfies the min-heap property.");
        }
    }

    // Turns any array into a min-heap, in place. O(n).
    public void buildMinHeap(int[] heap, int len) {
        int start = len / 2 - 1;                          // last non-leaf node (indexes after it are leaves)
        record(heap, -1, -1, -1,
                "Original array: " + Arrays.toString(heap) + "\n" +
                        "First non-leaf index = floor(n / 2) - 1 = floor(" + len + " / 2) - 1 = " + start + ".\n" +
                        "Process nodes from index " + start + " down to index 0.");
        for (int i = start; i >= 0; i--) {                // bottom-up: from the last parent to the root
            record(heap, i, -1, -1, "Build min heap: processing parent index " + i + ".\nCall heapify(heap, " + i + ", " + len + ").");
            heapify(heap, i, len);                        // fix the subtree rooted at i
        }
        record(heap, 0, -1, -1,
                "DONE! Min heap: " + Arrays.toString(heap) +
                        "\nEvery parent is <= its children. The minimum value is heap[0] = " + heap[0] + ".");
    }

    // Read the input box, run buildMinHeap (recording steps), and show step 1.
    private void rebuild() {
        stopPlayback();
        try {
            String[] tokens = input.getText().trim().split("[,\\s]+"); // split on commas and/or spaces
            if (tokens.length == 0 || tokens.length > 31) throw new IllegalArgumentException("Enter 1 to 31 integers."); // 31 = 5 full levels
            int[] values = new int[tokens.length];        // the array to heapify
            for (int i = 0; i < tokens.length; i++) values[i] = Integer.parseInt(tokens[i]); // text -> int (may throw)
            steps.clear();                                // forget the previous run
            buildMinHeap(values, values.length);          // run the algorithm, recording every step
            position = 0;                                 // start at the first step
            showStep();
        } catch (Exception ex) {                          // bad number, empty box, too many values
            JOptionPane.showMessageDialog(this, "Enter 1 to 31 integers separated by commas or spaces.", "Invalid array", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Display steps[position]: label, explanation, tree colors, button states.
    private void showStep() {
        if (steps.isEmpty()) return;                      // nothing recorded yet
        Step s = steps.get(position);                     // current snapshot
        stepLabel.setText("Step " + (position + 1) + " of " + steps.size() + "    |    Current array: " + Arrays.toString(s.heap));
        explanation.setText(s.message + "\n\nFORMULAS: Left = 2i + 1   |   Right = 2i + 2   |   Parent = floor((i - 1) / 2)");
        explanation.setCaretPosition(0);                  // scroll the text back to the top
        tree.step = s;                                    // give the panel the snapshot to draw
        tree.repaint();                                   // triggers paintComponent()
        previous.setEnabled(position > 0);                // grey out at the first step
        next.setEnabled(position < steps.size() - 1);     // grey out at the last step
    }

    // Draws the array as a tree: index i at level floor(log2(i + 1)).
    private static class TreePanel extends JPanel {
        Step step;                                        // snapshot to draw (null before the first build)
        TreePanel() { setBackground(Color.WHITE); }
        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);                      // clear the old drawing
            if (step == null) return;
            Graphics2D g2 = (Graphics2D) g.create();      // private copy of the graphics context
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); // smooth circles
            int n = step.heap.length;
            int levels = 32 - Integer.numberOfLeadingZeros(n); // number of tree levels = bits needed for n
            int[] xs = new int[n], ys = new int[n];       // screen position of every node
            int width = getWidth();
            for (int i = 0; i < n; i++) {
                int level = 31 - Integer.numberOfLeadingZeros(i + 1); // floor(log2(i + 1)): 0 for root, 1 for i=1..2, ...
                int first = (1 << level) - 1;             // index of the first node on this level (0, 1, 3, 7, ...)
                int slot = i - first;                     // position within the level, from the left
                int count = 1 << level;                   // slots on this level (1, 2, 4, 8, ...)
                xs[i] = (int) ((slot + 0.5) * width / count); // center of its slot
                ys[i] = 42 + level * Math.min(75, Math.max(42, (getHeight() - 95) / Math.max(1, levels - 1))); // row height between 42 and 75 px
            }
            g2.setStroke(new BasicStroke(2f));
            g2.setColor(new Color(165, 178, 198));
            for (int i = 1; i < n; i++) {                 // every node except the root has a parent
                int parent = (i - 1) / 2;                 // parent formula
                g2.drawLine(xs[parent], ys[parent], xs[i], ys[i]); // edge parent -> child
            }
            int radius = n > 15 ? 20 : 24;                // smaller circles for big heaps
            for (int i = 0; i < n; i++) {
                Color color = new Color(69, 117, 183);    // blue: normal
                if (i == step.active) color = new Color(239, 153, 44);  // orange: current parent
                if (i == step.compare) color = new Color(51, 165, 119); // green: compared child
                if (i == step.swapped) color = new Color(194, 77, 144); // pink: swap destination
                g2.setColor(color);
                g2.fillOval(xs[i] - radius, ys[i] - radius, radius * 2, radius * 2); // the node circle
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("SansSerif", Font.BOLD, 14));
                String value = Integer.toString(step.heap[i]);
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(value, xs[i] - fm.stringWidth(value) / 2, ys[i] + 5); // value centered in the circle
                g2.setColor(new Color(80, 91, 109));
                g2.setFont(new Font("SansSerif", Font.PLAIN, 11));
                String idx = "i=" + i;                    // array index label under the circle
                fm = g2.getFontMetrics();
                g2.drawString(idx, xs[i] - fm.stringWidth(idx) / 2, ys[i] + radius + 14);
            }
            g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
            g2.setColor(new Color(80, 91, 109));
            g2.drawString("Blue: normal     Orange: current parent     Green: compared child     Pink: swap destination", 12, getHeight() - 12); // legend
            g2.dispose();                                 // release the graphics copy
        }
    }

    public static void main(String[] args) {              // entry point
        SwingUtilities.invokeLater(() -> new Main5().setVisible(true)); // create and show the window on the Swing thread
    }
}
