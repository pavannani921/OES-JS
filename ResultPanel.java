package com.examsystem.ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import com.examsystem.model.UserAccount;
import com.examsystem.ui.ExamPanel.ExamResult;

public class ResultPanel extends JPanel {
    private final JLabel titleLabel;
    private final JLabel scoreLabel;
    private final JLabel timeLabel;
    private final JTextArea breakdownArea;

    public ResultPanel(MainFrame frame) {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        titleLabel = new JLabel("Exam Result", JLabel.CENTER);
        titleLabel.setFont(MainFrame.font(30, Font.BOLD));
        add(titleLabel, BorderLayout.NORTH);

        JPanel summary = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 10));
        scoreLabel = new JLabel("Score: 0 / 0");
        scoreLabel.setFont(MainFrame.font(22, Font.BOLD));

        timeLabel = new JLabel("Time Taken: 00:00");
        timeLabel.setFont(MainFrame.font(22, Font.BOLD));

        summary.add(scoreLabel);
        summary.add(timeLabel);

        breakdownArea = new JTextArea();
        breakdownArea.setEditable(false);
        breakdownArea.setFont(MainFrame.font(15, Font.PLAIN));
        breakdownArea.setLineWrap(true);
        breakdownArea.setWrapStyleWord(true);

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.add(summary, BorderLayout.NORTH);
        center.add(new JScrollPane(breakdownArea), BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(e -> frame.logout());

        JPanel bottom = new JPanel();
        bottom.add(logoutButton);
        add(bottom, BorderLayout.SOUTH);
    }

    

    public void clearResult() {
        scoreLabel.setText("Score: 0 / 0");
        timeLabel.setText("Time Taken: 00:00");
        breakdownArea.setText("");
        titleLabel.setText("Exam Result");
    }

    public void showResult(UserAccount currentUser, ExamResult examResult, boolean autoSubmitted) {
        throw new UnsupportedOperationException("Unimplemented method 'showResult'");
    }
}
