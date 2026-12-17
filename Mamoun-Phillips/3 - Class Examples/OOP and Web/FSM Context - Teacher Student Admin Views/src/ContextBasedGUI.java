/*
 * ============================================================================
 *  ContextBasedGUI.java  -  One window, three "contexts" (a simple FSM)
 * ============================================================================
 *  WHAT IT DOES
 *    A drop-down at the top picks the context: Teacher, Student or Admin.
 *    Each choice REBUILDS the center panel with different buttons. The
 *    Student view has a two-question multiple-choice quiz that is scored.
 *
 *  WHY "FSM" (Finite State Machine)
 *    STATES      : Teacher, Student, Admin (a finite set)
 *    INPUT/EVENT : the user picks a value in the drop-down
 *    TRANSITION  : updateGUI(newState) removes the old screen and draws the
 *                  screen that belongs to the new state.
 *    The program is always in exactly ONE state. It starts in "Teacher".
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/3 - Class Examples/OOP and Web/FSM Context - Teacher Student Admin Views"
 *    javac -d out src/*.java
 *    java -cp out ContextBasedGUI
 *
 *  WHAT HAPPENS ON A CLICK
 *    drop-down change      -> lambda in the constructor -> updateGUI(context)
 *    Teacher/Admin buttons -> JOptionPane message only (placeholders)
 *    "Start Two-Question Quiz" -> startQuiz() -> score shown in a popup
 *
 *  QUIZ ANSWERS (stored as INDEXES into each choices row)
 *    Q1 FIFO structure          -> answers[0] = 1 -> "Queue"
 *    Q2 binary search time      -> answers[1] = 2 -> "O(log n)"
 *
 *  DATA STRUCTURES : String[] questions, String[][] choices (2-D array:
 *    one row per question), int[] answers (parallel to questions),
 *    JRadioButton[][] options (same shape as choices).
 *  BIG-O : scoring loops over 2 x 4 options -> O(questions * choices).
 * ============================================================================
 */
import javax.swing.*;                                     // JFrame, JPanel, JComboBox, JRadioButton, ...
import java.awt.*;                                        // BorderLayout, FlowLayout, Font, Component
import java.awt.event.*;                                  // event classes (lambdas are used as listeners)

// ==========================================
// Context-Based GUI Demonstration
// ==========================================
public class ContextBasedGUI extends JFrame {             // this class IS the main window

    private JComboBox<String> contextSelector;            // drop-down: Teacher / Student / Admin
    private JPanel mainPanel;                             // center area that is rebuilt on every state change
    private JLabel titleLabel;                            // "TEACHER DASHBOARD", etc.

    // Quiz questions
    private String[] questions = {
            "1. Which data structure follows FIFO?",
            "2. What is the time complexity of binary search?"
    };

    private String[][] choices = {                        // choices[question][option]
            {"Stack", "Queue", "Tree", "Graph"},
            {"O(n)", "O(n^2)", "O(log n)", "O(1)"}
    };

    private int[] answers = {1, 2};                       // correct option index per question: Queue, O(log n)

    // Constructor: builds the window and shows the initial "Teacher" state.
    public ContextBasedGUI() {

        setTitle("Context-Based GUI Demonstration");     // window title
        setSize(750, 550);                                // width x height in pixels
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   // closing the window ends the program
        setLocationRelativeTo(null);                      // center on screen

        setLayout(new BorderLayout(10, 10));              // NORTH / CENTER regions with 10 px gaps

        // ======================================
        // TOP PANEL - Context Selection
        // ======================================

        JPanel topPanel = new JPanel(new FlowLayout());   // items left-to-right, centered

        JLabel selectLabel = new JLabel("Select Application Context:");

        contextSelector = new JComboBox<>(
                new String[]{"Teacher", "Student", "Admin"} // the three states
        );

        topPanel.add(selectLabel);
        topPanel.add(contextSelector);

        add(topPanel, BorderLayout.NORTH);                // top of the window

        // ======================================
        // MAIN PANEL - Dynamic GUI
        // ======================================

        mainPanel = new JPanel(new BorderLayout(10, 10));

        add(mainPanel, BorderLayout.CENTER);              // fills the rest of the window

        // Change GUI when context changes
        contextSelector.addActionListener(e -> {          // EVENT: user picked a new item
            String context =
                    (String) contextSelector.getSelectedItem(); // cast Object -> String

            updateGUI(context);                           // TRANSITION to the new state
        });

        // Initial state
        updateGUI("Teacher");                             // start state of the FSM

        setVisible(true);                                 // show the window
    }

    // ==========================================
    // UPDATE GUI BASED ON CURRENT CONTEXT
    // ==========================================

    // Clears the center panel and builds the screen for 'context'.
    private void updateGUI(String context) {

        mainPanel.removeAll();                            // throw away the previous state's components

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS)); // stack items vertically

        titleLabel = new JLabel(
                context.toUpperCase() + " DASHBOARD"      // e.g. "STUDENT DASHBOARD"
        );

        titleLabel.setFont(new Font("Arial", Font.BOLD, 25));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT); // centered horizontally

        content.add(Box.createVerticalStrut(25));         // 25 px of empty space
        content.add(titleLabel);
        content.add(Box.createVerticalStrut(30));

        // ======================================
        // TEACHER CONTEXT
        // ======================================

        if (context.equals("Teacher")) {                  // use equals() for String content, not ==

            JLabel info = new JLabel(
                    "Welcome Teacher! Manage your course."
            );

            info.setAlignmentX(Component.CENTER_ALIGNMENT);

            JButton createQuiz = new JButton("Create Quiz");
            JButton viewResults = new JButton("View Student Results");
            JButton manageQuestions = new JButton("Manage Questions");

            createQuiz.addActionListener(e ->             // CLICK -> simple message popup
                    JOptionPane.showMessageDialog(
                            this, "Teacher: Create a new quiz."
                    )
            );

            viewResults.addActionListener(e ->                 // same idea: button -> popup
                    JOptionPane.showMessageDialog(
                            this, "Teacher: Display student results."
                    )
            );

            manageQuestions.addActionListener(e ->             // same idea: button -> popup
                    JOptionPane.showMessageDialog(
                            this, "Teacher: Manage quiz questions."
                    )
            );

            content.add(info);                            // add everything top to bottom
            content.add(Box.createVerticalStrut(20));          // invisible 20-pixel gap
            content.add(createQuiz);
            content.add(Box.createVerticalStrut(10));
            content.add(viewResults);
            content.add(Box.createVerticalStrut(10));
            content.add(manageQuestions);
        }

        // ======================================
        // STUDENT CONTEXT
        // ======================================

        else if (context.equals("Student")) {

            JLabel info = new JLabel(                          // STATE = Student: show the quiz button
                    "Welcome Student! You can take your quiz."
            );

            info.setAlignmentX(Component.CENTER_ALIGNMENT);    // center it in the column

            JButton takeQuiz = new JButton("Start Two-Question Quiz");

            takeQuiz.addActionListener(e -> startQuiz()); // CLICK -> startQuiz()

            content.add(info);                                 // add top to bottom
            content.add(Box.createVerticalStrut(25));
            content.add(takeQuiz);
        }

        // ======================================
        // ADMIN CONTEXT
        // ======================================

        else if (context.equals("Admin")) {

            JLabel info = new JLabel(                          // STATE = Admin: three admin buttons
                    "Welcome Administrator! System Management."
            );

            info.setAlignmentX(Component.CENTER_ALIGNMENT);    // center it in the column

            JButton manageUsers = new JButton("Manage Users");
            JButton systemReports = new JButton("System Reports");
            JButton settings = new JButton("System Settings");

            manageUsers.addActionListener(e ->                 // each admin button opens a popup message
                    JOptionPane.showMessageDialog(
                            this, "Admin: Manage system users."
                    )
            );

            systemReports.addActionListener(e ->               // popup message
                    JOptionPane.showMessageDialog(
                            this, "Admin: View system reports."
                    )
            );

            settings.addActionListener(e ->                    // popup message
                    JOptionPane.showMessageDialog(
                            this, "Admin: Configure system settings."
                    )
            );

            content.add(info);                                 // add top to bottom, with gaps between
            content.add(Box.createVerticalStrut(20));
            content.add(manageUsers);
            content.add(Box.createVerticalStrut(10));
            content.add(systemReports);
            content.add(Box.createVerticalStrut(10));
            content.add(settings);
        }

        content.setAlignmentX(Component.CENTER_ALIGNMENT);     // center the whole column

        mainPanel.add(content, BorderLayout.CENTER);      // put the new screen in place

        mainPanel.revalidate();                           // recompute the layout after removeAll/add
        mainPanel.repaint();                              // redraw so the change is visible
    }

    // ==========================================
    // STUDENT QUIZ
    // ==========================================

    // Shows both questions with radio buttons in a dialog and scores the answers.
    private void startQuiz() {

        JPanel quizPanel = new JPanel();
        quizPanel.setLayout(new BoxLayout(quizPanel, BoxLayout.Y_AXIS)); // vertical list

        ButtonGroup[] groups = new ButtonGroup[2];        // one group per question = only one choice selectable

        JRadioButton[][] options = new JRadioButton[2][4]; // 2 questions x 4 options

        for (int i = 0; i < 2; i++) {                     // each question

            JLabel questionLabel = new JLabel(questions[i]);

            questionLabel.setFont(
                    new Font("Arial", Font.BOLD, 15)
            );

            quizPanel.add(questionLabel);

            groups[i] = new ButtonGroup();                // new group for this question

            for (int j = 0; j < 4; j++) {                 // each option

                options[i][j] =
                        new JRadioButton(choices[i][j]);  // radio button labeled with the choice text

                groups[i].add(options[i][j]);             // makes the buttons mutually exclusive
                quizPanel.add(options[i][j]);             // show it
            }

            quizPanel.add(Box.createVerticalStrut(15));   // gap before the next question
        }

        int result = JOptionPane.showConfirmDialog(       // MODAL dialog: code waits here until OK/Cancel
                this,
                new JScrollPane(quizPanel),
                "Student Quiz",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {            // only score if the user pressed OK

            int score = 0;

            for (int i = 0; i < 2; i++) {                 // each question

                for (int j = 0; j < 4; j++) {             // each option

                    if (options[i][j].isSelected()        // this option was chosen...
                            && j == answers[i]) {         // ...and it is the correct index

                        score++;                          // one point
                    }
                }
            }

            JOptionPane.showMessageDialog(                // show the score, e.g. "2 / 2"
                    this,
                    "Quiz Completed!\n\nYour Score: "
                            + score + " / 2"
            );
        }
    }

    // ==========================================
    // MAIN METHOD
    // ==========================================

    public static void main(String[] args) {              // entry point

        SwingUtilities.invokeLater(() ->                  // build the GUI on Swing's event thread
                new ContextBasedGUI()                     // the constructor calls setVisible(true)
        );
    }
}
