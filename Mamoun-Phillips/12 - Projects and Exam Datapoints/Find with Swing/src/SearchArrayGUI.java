
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SearchArrayGUI extends JFrame {
    private int[] numbers = {12, 45, 67, 23, 89, 5, 34, 78, 56, 90};

    public SearchArrayGUI() {
        setTitle("Array Search Application");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        // Panel for layout
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 10, 10));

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
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int value = Integer.parseInt(inputField.getText().trim());
                    int index = searchValue(numbers, value);

                    if (index != -1) {
                        resultLabel.setText("Value " + value + " found at position " + index + ".");
                        resultLabel.setForeground(new Color(0, 128, 0)); // green
                    } else {
                        resultLabel.setText("Value " + value + " not found in the array.");
                        resultLabel.setForeground(Color.RED);
                    }
                } catch (NumberFormatException ex) {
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
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) {
                return i; // return index if found
            }
        }
        return -1; // not found
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SearchArrayGUI().setVisible(true);
        });
    }
}
