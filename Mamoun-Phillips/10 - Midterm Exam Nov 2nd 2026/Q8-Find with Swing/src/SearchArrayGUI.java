/*
 * =====================================================================================
 *  SearchArrayGUI.java  -  LINEAR SEARCH in an int array, with a Swing window
 *  (same file as Midterm Q8 - "Find with Swing")
 * =====================================================================================
 *  WHAT THIS PROGRAM DOES
 *    Shows the array 12 45 67 23 89 5 34 78 56 90, a text box and a Search button.
 *    When the user clicks Search, it reads the number, runs searchValue() (linear
 *    search), and shows "found at position i" in green or "not found" in red.
 *
 *  DATA STRUCTURE: int[] numbers - a fixed-size array; each value has an index 0..9.
 *  ALGORITHM: LINEAR SEARCH - check index 0, 1, 2, ... until the value is found.
 *    Best case O(1) (first element), worst case O(n) (last element or missing).
 *    Works on UNSORTED data (unlike binary search).
 *  TRACE: search 23 -> i=0:12 no, i=1:45 no, i=2:67 no, i=3:23 YES -> returns 3
 *  TRACE: search 100 -> all 10 checks fail -> returns -1 -> "not found"
 *  EMPTY ARRAY: arr.length is 0, so the loop never runs and -1 ("not found") is returned.
 *
 *  HOW TO RUN IN VS CODE
 *    Open this project folder, open src/SearchArrayGUI.java, click "Run" above main().
 *  TERMINAL:  javac -d out src/*.java   then   java -cp out SearchArrayGUI
 * =====================================================================================
 */

import javax.swing.*;                                              // JFrame, JPanel, JLabel, JTextField, JButton ...
import java.awt.*;                                                 // GridLayout, Font, Color
import java.awt.event.*;                                           // ActionListener, ActionEvent

public class SearchArrayGUI extends JFrame {                       // extends JFrame: this object IS the window
    private int[] numbers = {12, 45, 67, 23, 89, 5, 34, 78, 56, 90}; // FIELD: the data to search (index 0..9)

    /** Constructor: builds the window and connects the button to the search. */
    public SearchArrayGUI() {
        setTitle("Array Search Application");                      // window title
        setSize(400, 250);                                         // width x height in pixels
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);            // closing the window ends the program
        setLocationRelativeTo(null); // Center the window

        // Panel for layout
        JPanel panel = new JPanel();                               // container for the widgets
        panel.setLayout(new GridLayout(5, 1, 10, 10));             // 5 rows, 1 column, 10 px gaps

        // Show array elements
        JLabel arrayLabel = new JLabel("Array: " + arrayToString(numbers), JLabel.CENTER); // "Array: 12 45 67 ..."

        // Input field
        JTextField inputField = new JTextField();                  // where the user types the value
        JLabel inputLabel = new JLabel("Enter a value to search:", JLabel.CENTER);

        // Button
        JButton searchButton = new JButton("Search");

        // Result label
        JLabel resultLabel = new JLabel(" ", JLabel.CENTER);       // starts blank; shows the answer later
        resultLabel.setFont(new Font("Arial", Font.BOLD, 14));     // bold 14 pt

        // Button action
        searchButton.addActionListener(new ActionListener() {      // anonymous class: code that runs on click
            @Override
            public void actionPerformed(ActionEvent e) {           // called by Swing when the button is clicked
                try {
                    int value = Integer.parseInt(inputField.getText().trim()); // text -> int (throws if not a number)
                    int index = searchValue(numbers, value);       // LINEAR SEARCH: index or -1

                    if (index != -1) {                             // -1 means "not found"
                        resultLabel.setText("Value " + value + " found at position " + index + ".");
                        resultLabel.setForeground(new Color(0, 128, 0)); // green
                    } else {
                        resultLabel.setText("Value " + value + " not found in the array.");
                        resultLabel.setForeground(Color.RED);
                    }
                } catch (NumberFormatException ex) {               // e.g. the user typed "abc" or nothing
                    resultLabel.setText("Please enter a valid integer.");
                    resultLabel.setForeground(Color.RED);
                }
            }
        });

        // Add components to panel
        panel.add(arrayLabel);                                     // row 1
        panel.add(inputLabel);                                     // row 2
        panel.add(inputField);                                     // row 3
        panel.add(searchButton);                                   // row 4
        panel.add(resultLabel);                                    // row 5

        add(panel);                                                // put the panel inside the window
    }

    // Helper method: convert array to string
    // Input: int[].  Returns: "12 45 67 ...".  Time: O(n).
    private String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder();                    // efficient string building
        for (int num : arr) {                                      // each value in the array
            sb.append(num).append(" ");                            // add the number and a space
        }
        return sb.toString().trim();                               // remove the extra space at the end
    }

    // Helper method: search value in array
    // LINEAR SEARCH. Inputs: array + value.  Returns: first index where arr[i] == value, or -1.
    // Time: O(n) worst case, O(1) best case.
    private int searchValue(int[] arr, int value) {
        for (int i = 0; i < arr.length; i++) {                     // check every index from left to right
            if (arr[i] == value) {                                 // match?
                return i; // return index if found
            }
        }
        return -1; // not found
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {                         // run GUI code on the Swing thread
            new SearchArrayGUI().setVisible(true);                 // create the window object and show it
        });
    }
}
