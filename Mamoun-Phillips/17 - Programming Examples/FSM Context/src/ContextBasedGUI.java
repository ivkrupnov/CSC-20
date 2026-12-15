import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// ==========================================
// Context-Based GUI Demonstration
// ==========================================
public class ContextBasedGUI extends JFrame {

    private JComboBox<String> contextSelector;
    private JPanel mainPanel;
    private JLabel titleLabel;

    // Quiz questions
    private String[] questions = {
            "1. Which data structure follows FIFO?",
            "2. What is the time complexity of binary search?"
    };

    private String[][] choices = {
            {"Stack", "Queue", "Tree", "Graph"},
            {"O(n)", "O(n^2)", "O(log n)", "O(1)"}
    };

    private int[] answers = {1, 2};

    public ContextBasedGUI() {

        setTitle("Context-Based GUI Demonstration");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        // ======================================
        // TOP PANEL - Context Selection
        // ======================================

        JPanel topPanel = new JPanel(new FlowLayout());

        JLabel selectLabel = new JLabel("Select Application Context:");

        contextSelector = new JComboBox<>(
                new String[]{"Teacher", "Student", "Admin"}
        );

        topPanel.add(selectLabel);
        topPanel.add(contextSelector);

        add(topPanel, BorderLayout.NORTH);

        // ======================================
        // MAIN PANEL - Dynamic GUI
        // ======================================

        mainPanel = new JPanel(new BorderLayout(10, 10));

        add(mainPanel, BorderLayout.CENTER);

        // Change GUI when context changes
        contextSelector.addActionListener(e -> {
            String context =
                    (String) contextSelector.getSelectedItem();

            updateGUI(context);
        });

        // Initial state
        updateGUI("Teacher");

        setVisible(true);
    }

    // ==========================================
    // UPDATE GUI BASED ON CURRENT CONTEXT
    // ==========================================

    private void updateGUI(String context) {

        mainPanel.removeAll();

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        titleLabel = new JLabel(
                context.toUpperCase() + " DASHBOARD"
        );

        titleLabel.setFont(new Font("Arial", Font.BOLD, 25));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        content.add(Box.createVerticalStrut(25));
        content.add(titleLabel);
        content.add(Box.createVerticalStrut(30));

        // ======================================
        // TEACHER CONTEXT
        // ======================================

        if (context.equals("Teacher")) {

            JLabel info = new JLabel(
                    "Welcome Teacher! Manage your course."
            );

            info.setAlignmentX(Component.CENTER_ALIGNMENT);

            JButton createQuiz = new JButton("Create Quiz");
            JButton viewResults = new JButton("View Student Results");
            JButton manageQuestions = new JButton("Manage Questions");

            createQuiz.addActionListener(e ->
                    JOptionPane.showMessageDialog(
                            this, "Teacher: Create a new quiz."
                    )
            );

            viewResults.addActionListener(e ->
                    JOptionPane.showMessageDialog(
                            this, "Teacher: Display student results."
                    )
            );

            manageQuestions.addActionListener(e ->
                    JOptionPane.showMessageDialog(
                            this, "Teacher: Manage quiz questions."
                    )
            );

            content.add(info);
            content.add(Box.createVerticalStrut(20));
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

            JLabel info = new JLabel(
                    "Welcome Student! You can take your quiz."
            );

            info.setAlignmentX(Component.CENTER_ALIGNMENT);

            JButton takeQuiz = new JButton("Start Two-Question Quiz");

            takeQuiz.addActionListener(e -> startQuiz());

            content.add(info);
            content.add(Box.createVerticalStrut(25));
            content.add(takeQuiz);
        }

        // ======================================
        // ADMIN CONTEXT
        // ======================================

        else if (context.equals("Admin")) {

            JLabel info = new JLabel(
                    "Welcome Administrator! System Management."
            );

            info.setAlignmentX(Component.CENTER_ALIGNMENT);

            JButton manageUsers = new JButton("Manage Users");
            JButton systemReports = new JButton("System Reports");
            JButton settings = new JButton("System Settings");

            manageUsers.addActionListener(e ->
                    JOptionPane.showMessageDialog(
                            this, "Admin: Manage system users."
                    )
            );

            systemReports.addActionListener(e ->
                    JOptionPane.showMessageDialog(
                            this, "Admin: View system reports."
                    )
            );

            settings.addActionListener(e ->
                    JOptionPane.showMessageDialog(
                            this, "Admin: Configure system settings."
                    )
            );

            content.add(info);
            content.add(Box.createVerticalStrut(20));
            content.add(manageUsers);
            content.add(Box.createVerticalStrut(10));
            content.add(systemReports);
            content.add(Box.createVerticalStrut(10));
            content.add(settings);
        }

        content.setAlignmentX(Component.CENTER_ALIGNMENT);

        mainPanel.add(content, BorderLayout.CENTER);

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    // ==========================================
    // STUDENT QUIZ
    // ==========================================

    private void startQuiz() {

        JPanel quizPanel = new JPanel();
        quizPanel.setLayout(new BoxLayout(quizPanel, BoxLayout.Y_AXIS));

        ButtonGroup[] groups = new ButtonGroup[2];

        JRadioButton[][] options = new JRadioButton[2][4];

        for (int i = 0; i < 2; i++) {

            JLabel questionLabel = new JLabel(questions[i]);

            questionLabel.setFont(
                    new Font("Arial", Font.BOLD, 15)
            );

            quizPanel.add(questionLabel);

            groups[i] = new ButtonGroup();

            for (int j = 0; j < 4; j++) {

                options[i][j] =
                        new JRadioButton(choices[i][j]);

                groups[i].add(options[i][j]);
                quizPanel.add(options[i][j]);
            }

            quizPanel.add(Box.createVerticalStrut(15));
        }

        int result = JOptionPane.showConfirmDialog(
                this,
                new JScrollPane(quizPanel),
                "Student Quiz",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {

            int score = 0;

            for (int i = 0; i < 2; i++) {

                for (int j = 0; j < 4; j++) {

                    if (options[i][j].isSelected()
                            && j == answers[i]) {

                        score++;
                    }
                }
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Quiz Completed!\n\nYour Score: "
                            + score + " / 2"
            );
        }
    }

    // ==========================================
    // MAIN METHOD
    // ==========================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new ContextBasedGUI()
        );
    }
}

