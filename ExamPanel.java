package com.examsystem.ui;

import java.util.List;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.Timer;

import com.examsystem.data.AppData;
import com.examsystem.model.Question;
import com.examsystem.model.UserAccount;

public class ExamPanel<frame> extends JPanel {
    private static final int EXAM_TIME_SECONDS = 30 * 60;

    private final MainFrame frame;
    private final JLabel studentLabel;
    private final JLabel questionNumberLabel;
    private final JLabel timerLabel;
    private final JTextArea questionArea;
    private final JRadioButton[] optionButtons;
    private final ButtonGroup buttonGroup;
    private final JButton previousButton;
    private final JButton nextButton;
    private List<Question> questions;
    private int[] answers;
    private int currentIndex;
    private int remainingSeconds;
    private Timer timer;
    private int elapsedSeconds;

    

    
    public ExamPanel(MainFrame mainFrame) {
        this.frame = new MainFrame();
        this.studentLabel = new JLabel();
        this.questionNumberLabel = new JLabel();
        this.timerLabel = new JLabel();
        this.questionArea = new JTextArea();
        this.optionButtons = null;
        this.buttonGroup = new ButtonGroup();
        this.previousButton = new JButton();
        this.nextButton = new JButton();
    }



    public void startExam(UserAccount user) {
        questions = AppData.getQuestions();
        answers = new int[questions.size()];
        java.util.Arrays.fill(answers, -1);

        currentIndex = 0;
        remainingSeconds = EXAM_TIME_SECONDS;
        elapsedSeconds = 0;

        studentLabel.setText("Student: " + user.getDisplayName());
        timerLabel.setText(formatTime(remainingSeconds));

        showQuestion();

        stopTimer();
        timer = new Timer(1000, e -> tick());
        timer.start();
    }
private void tick() {
    if (remainingSeconds > 0) {
        remainingSeconds--;
        elapsedSeconds++;
        timerLabel.setText(formatTime(remainingSeconds));
    }

    if (remainingSeconds <= 0) {
        stopTimer();

        JOptionPane.showMessageDialog(
                frame,
                "Time is over. Your exam will be submitted automatically.",
                "Time Up",
                JOptionPane.INFORMATION_MESSAGE
        );

        frame.finishExam(true);
    }
}
    

    private void showQuestion() {
        if (questions == null || questions.isEmpty()) {
            return;
        }

        Question question = questions.get(currentIndex);
        questionNumberLabel.setText(
                "Question " + (currentIndex + 1) + " of " + questions.size());
        questionArea.setText(question.getText());

        String[] options = question.getOptions();
        buttonGroup.clearSelection();

        for (int i = 0; i < optionButtons.length; i++) {
            optionButtons[i].setText((char) ('A' + i) + ". " + options[i]);
            optionButtons[i].setSelected(answers[currentIndex] == i);
        }

        previousButton.setEnabled(currentIndex > 0);
        nextButton.setEnabled(currentIndex < questions.size() - 1);
    }

    private void saveCurrentAnswer() {
        for (int i = 0; i < optionButtons.length; i++) {
            if (optionButtons[i].isSelected()) {
                answers[currentIndex] = i;
                return;
            }
        }
        answers[currentIndex] = -1;
    }

    public ExamResult finishExam() {
        saveCurrentAnswer();
        stopTimer();

        int score = 0;
        for (int i = 0; i < questions.size(); i++) {
            if (answers[i] == questions.get(i).getCorrectAnswer()) {
                score++;
            }
        }

        return new ExamResult(
                questions,
                answers.clone(),
                score,
                elapsedSeconds);
    }

    public void stopTimer() {
        if (timer != null) {
            timer.stop();
            timer = null;
        }
    }

    private String formatTime(int totalSeconds) {
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        return String.format("Time: %02d:%02d", minutes, seconds);
    }

    public static class ExamResult {
        private final List<Question> questions;
        private final int[] answers;
        private final int score;
        private final int timeTakenSeconds;

        public ExamResult(List<Question> questions, int[] answers,
                          int score, int timeTakenSeconds) {
            this.questions = questions;
            this.answers = answers;
            this.score = score;
            this.timeTakenSeconds = timeTakenSeconds;
        }

        public List<Question> getQuestions() {
            return questions;
        }

        public int[] getAnswers() {
            return answers;
        }

        public int getScore() {
            return score;
        }

        public int getTimeTakenSeconds() {
            return timeTakenSeconds;
        }
    }
}
