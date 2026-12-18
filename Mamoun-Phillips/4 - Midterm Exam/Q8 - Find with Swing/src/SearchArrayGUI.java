/*
 * Midterm Q8 - Find with Swing: linear search in an int array, in a window.
 * Type a number and click Search: it shows "found at position i" in green or "not found" in red.
 * O(n) worst case.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/4 - Midterm Exam/Q8 - Find with Swing"
 *   javac -d out src/*.java
 *   java -cp out SearchArrayGUI
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SearchArrayGUI extends JFrame {                   // this object IS the window
    private int[] numbers = {12, 45, 67, 23, 89, 5, 34, 78, 56, 90};  // the data to search (index 0..9)

    public SearchArrayGUI() {
        setTitle("Array Search Application");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        // Panel for layout
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 10, 10));         // 5 rows, 1 column

        // Show array elements
        JLabel arrayLabel = new JLabel("Array: " + arrayToString(numbers), JLabel.CENTER);

        // Input field
        JTextField inputField = new JTextField();
        JLabel inputLabel = new JLabel("Enter a value to search:", JLabel.CENTER);

        // Button
        JButton searchButton = new JButton("Search");

        // Result label
        JLabel resultLabel = new JLabel(" ", JLabel.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 14));

        // Button action
        searchButton.addActionListener(new ActionListener() {  // anonymous class: runs on click
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int value = Integer.parseInt(inputField.getText().trim());  // text -> int (throws if not a number)
                    int index = searchValue(numbers, value);   // index, or -1

                    if (index != -1) {
                        resultLabel.setText("Value " + value + " found at position " + index + ".");
                        resultLabel.setForeground(new Color(0, 128, 0)); // green
                    } else {
                        resultLabel.setText("Value " + value + " not found in the array.");
                        resultLabel.setForeground(Color.RED);
                    }
                } catch (NumberFormatException ex) {           // e.g. "abc" or an empty box
                    resultLabel.setText("Please enter a valid integer.");
                    resultLabel.setForeground(Color.RED);
                }
            }
        });

        // Add components to panel
        panel.add(arrayLabel);
        panel.add(inputLabel);
        panel.add(inputField);
        panel.add(searchButton);
        panel.add(resultLabel);

        add(panel);
    }

    // Helper method: convert array to string
    private String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int num : arr) {
            sb.append(num).append(" ");
        }
        return sb.toString().trim();
    }

    // Helper method: search value in array
    private int searchValue(int[] arr, int value) {
        for (int i = 0; i < arr.length; i++) {                 // left to right
            if (arr[i] == value) {
                return i; // return index if found
            }
        }
        return -1; // not found
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {                     // build the window on the Swing thread
            new SearchArrayGUI().setVisible(true);
        });
    }
}
