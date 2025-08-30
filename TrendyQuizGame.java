import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TrendyQuizGame {
    private JFrame frame;
    private JLabel questionLabel, feedbackLabel, scoreLabel, progressLabel;
    private JButton[] optionButtons;
    private int currentQuestionIndex = 0;
    private int score = 0;

    private String[] questions = {
            "What is the capital of France?",
            "Who developed Java?",
            "Which data structure uses LIFO?",
            "What does JVM stand for?",
            "Largest planet in the solar system?"
    };

    private String[][] options = {
            {"Paris", "London", "Berlin", "Madrid"},
            {"James Gosling", "Dennis Ritchie", "Guido van Rossum", "Bjarne Stroustrup"},
            {"Stack", "Queue", "Linked List", "Array"},
            {"Java Virtual Machine", "Java Visual Model", "Java Value Manager", "Java Version Manager"},
            {"Mars", "Earth", "Jupiter", "Saturn"}
    };

    private int[] answers = {0, 0, 0, 0, 2}; // Correct answers

    public TrendyQuizGame() {
        frame = new JFrame("Trendy Quiz Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLayout(new BorderLayout());

        // Set a colorful gradient background
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gradient = new GradientPaint(0, 0, Color.CYAN, getWidth(), getHeight(), Color.MAGENTA);
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        backgroundPanel.setLayout(new BorderLayout());
        frame.setContentPane(backgroundPanel);

        // Question Panel
        questionLabel = new JLabel("", JLabel.CENTER);
        questionLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 24));
        questionLabel.setForeground(Color.WHITE);
        backgroundPanel.add(questionLabel, BorderLayout.NORTH);

        // Options Panel
        JPanel optionsPanel = new JPanel();
        optionsPanel.setOpaque(false);
        optionsPanel.setLayout(new GridLayout(2, 2, 20, 20));
        optionButtons = new JButton[4];
        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JButton();
            optionButtons[i].setFont(new Font("Arial", Font.BOLD, 18));
            optionButtons[i].setBackground(Color.WHITE);
            optionButtons[i].setForeground(Color.BLACK);
            optionButtons[i].setFocusPainted(false);
            optionButtons[i].addActionListener(new OptionButtonListener(i));
            optionsPanel.add(optionButtons[i]);
        }
        backgroundPanel.add(optionsPanel, BorderLayout.CENTER);

        // Feedback Panel
        JPanel feedbackPanel = new JPanel(new BorderLayout());
        feedbackPanel.setOpaque(false);

        feedbackLabel = new JLabel("", JLabel.CENTER);
        feedbackLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        feedbackLabel.setForeground(Color.YELLOW);
        feedbackPanel.add(feedbackLabel, BorderLayout.NORTH);

        scoreLabel = new JLabel("Score: 0", JLabel.CENTER);
        scoreLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        scoreLabel.setForeground(Color.WHITE);
        feedbackPanel.add(scoreLabel, BorderLayout.SOUTH);

        backgroundPanel.add(feedbackPanel, BorderLayout.SOUTH);

        // Progress Label
        progressLabel = new JLabel("Question 1 of 5", JLabel.CENTER);
        progressLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
        progressLabel.setForeground(Color.WHITE);
        backgroundPanel.add(progressLabel, BorderLayout.SOUTH);

        // Start the quiz
        loadNextQuestion();
        frame.setVisible(true);
    }

    private void loadNextQuestion() {
        if (currentQuestionIndex < questions.length) {
            questionLabel.setText(questions[currentQuestionIndex]);
            progressLabel.setText("Question " + (currentQuestionIndex + 1) + " of " + questions.length);
            for (int i = 0; i < 4; i++) {
                optionButtons[i].setText(options[currentQuestionIndex][i]);
                optionButtons[i].setEnabled(true);
            }
            feedbackLabel.setText("");
        } else {
            // End of quiz
            JOptionPane.showMessageDialog(frame, "Quiz Over! Your score is " + score + "/" + questions.length);
            frame.dispose();
        }
    }

    private class OptionButtonListener implements ActionListener {
        private int optionIndex;

        public OptionButtonListener(int optionIndex) {
            this.optionIndex = optionIndex;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (optionIndex == answers[currentQuestionIndex]) {
                score++;
                feedbackLabel.setText("Correct! 🎉");
            } else {
                feedbackLabel.setText("Wrong! 😢 Correct answer: " + options[currentQuestionIndex][answers[currentQuestionIndex]]);
            }
            scoreLabel.setText("Score: " + score);

            for (JButton button : optionButtons) {
                button.setEnabled(false);
            }

            Timer delay = new Timer(1500, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    currentQuestionIndex++;
                    loadNextQuestion();
                }
            });
            delay.setRepeats(false);
            delay.start();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TrendyQuizGame::new);
    }
}
