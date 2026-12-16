/*
 * =====================================================================================
 *  additionGUI.java  -  Swing window version of the calculator
 * =====================================================================================
 *  WHAT THIS PROGRAM DOES
 *    Shows two text fields, an operation drop-down, a Calculate button and a result label.
 *    When Calculate is clicked, the lambda inside addActionListener reads the fields,
 *    calls the matching static method from addition.java, and shows the answer.
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/19 - Object Oriented Projects - Speech to Text, TTS, LLM API and Object, Cloud Object Googel API/CSC-20-Calculator-Projects/CSC-20 Addition of Two Numbers Java"
 *    javac -d out *.java
 *    java -cp out additionGUI
 *
 *  EVENT FLOW (good exam answer): user clicks button -> Swing calls the listener ->
 *  listener parses the text -> calls addition.add(...) etc. -> resultLabel.setText(...)
 * =====================================================================================
 */
// Imported libraries for the GUI and button/text layout.
import java.awt.GridLayout;                                        // layout that arranges components in a grid
import javax.swing.JButton;                                        // clickable button
import javax.swing.JComboBox;                                      // drop-down list
import javax.swing.JFrame;                                         // the window
import javax.swing.JLabel;                                         // a piece of text
import javax.swing.JTextField;                                     // one-line text input
import javax.swing.SwingUtilities;                                 // helper to run code on the Swing UI thread

public class additionGUI {
    /** Constructor: builds the window and its controls, and shows it. */
    public additionGUI() {
        // Create the text fields and controls the user interacts with.
        JTextField firstNumberField = new JTextField();            // input box for the first number
        JTextField secondNumberField = new JTextField();           // input box for the second number
        JComboBox<String> operationBox = new JComboBox<>(          // drop-down with 4 choices
                new String[] { "Add", "Subtract", "Multiply", "Divide" });
        JLabel resultLabel = new JLabel("Result:");                // where the answer will appear
        JButton calculateButton = new JButton("Calculate");        // the button the user clicks

        // Create the window and make it close the program when the X is clicked.
        JFrame frame = new JFrame("Addition Calculator");          // window with a title
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);      // close button ends the program

        // Arrange the labels and controls in five rows and two columns.
        frame.setLayout(new GridLayout(5, 2, 8, 8));               // 5 rows, 2 columns, 8 px gaps

        // Add the input fields and operation selector to the window.
        frame.add(new JLabel("First number"));                     // row 1, column 1
        frame.add(firstNumberField);                               // row 1, column 2
        frame.add(new JLabel("Second number"));                    // row 2, column 1
        frame.add(secondNumberField);                              // row 2, column 2
        frame.add(new JLabel("Operation"));                        // row 3, column 1
        frame.add(operationBox);                                   // row 3, column 2

        // Add the calculate button and the area that displays the answer.
        frame.add(new JLabel());                                   // row 4, column 1 (empty spacer)
        frame.add(calculateButton);                                // row 4, column 2
        frame.add(new JLabel("Answer"));                           // row 5, column 1
        frame.add(resultLabel);                                    // row 5, column 2

        // Run this code when the Calculate button is clicked.
        calculateButton.addActionListener(event -> {               // lambda = the code to run on each click
            try {
                // Convert the text entered in both fields into integers.
                int firstNumber = Integer.parseInt(firstNumberField.getText().trim());   // "12 " -> 12
                int secondNumber = Integer.parseInt(secondNumberField.getText().trim());
                String operation = (String) operationBox.getSelectedItem();              // e.g. "Add"

                // Choose the matching calculation based on the selected operation.
                int result;                                        // will hold the answer
                if (operation.equals("Add")) {
                    result = addition.add(firstNumber, secondNumber);        // reuse the console class's method
                } else if (operation.equals("Subtract")) {
                    result = addition.substract(firstNumber, secondNumber);
                } else if (operation.equals("Multiply")) {
                    result = addition.multiply(firstNumber, secondNumber);
                } else {                                           // the only remaining choice is "Divide"
                    // Division is not allowed when the second number is zero.
                    if (secondNumber == 0) {                       // edge case: avoid ArithmeticException
                        resultLabel.setText("Cannot divide by zero");
                        return;                                    // leave the listener early
                    }
                    result = addition.divide(firstNumber, secondNumber);
                }

                // Display the calculated answer in the result label.
                resultLabel.setText(String.valueOf(result));       // int -> String, then show it
            } catch (NumberFormatException exception) {
                // This runs when the entered text is not a valid integer.
                resultLabel.setText("Enter valid integers");
            }
        });

        // Size the window to fit its controls and center it on the screen.
        frame.pack();                                              // shrink/grow the window to fit its contents
        frame.setLocationRelativeTo(null);                         // centre on screen
        frame.setVisible(true);                                    // show the window
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(additionGUI::new);              // run "new additionGUI()" on the Swing thread
    }
}