package com.examsystem.ui;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JOptionPane;

import com.examsystem.model.UserAccount;

public class MainFrame extends JFrame {
    public static final String LOGIN = "LOGIN";
    public static final String PROFILE = "PROFILE";
    public static final String EXAM = "EXAM";
    public static final String RESULT = "RESULT";

    private final CardLayout cardLayout;
    private final JPanel cardPanel;

    private final LoginPanel loginPanel;
    private final ProfilePanel profilePanel;
    private final ExamPanel examPanel;
    private final ResultPanel resultPanel;

    private UserAccount currentUser;
    private boolean examRunning;

    public MainFrame() {
        setTitle("Online Examination System");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setSize(900, 650);
        setMinimumSize(new Dimension(760, 560));
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        cardPanel.setBackground(new Color(245, 247, 250));

        loginPanel = new LoginPanel(this);
        profilePanel = new ProfilePanel(this);
        examPanel = new ExamPanel(this);
        resultPanel = new ResultPanel(this);

        cardPanel.add(loginPanel, LOGIN);
        cardPanel.add(profilePanel, PROFILE);
        cardPanel.add(examPanel, EXAM);
        cardPanel.add(resultPanel, RESULT);

        add(cardPanel);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                handleWindowClosing();
            }
        });

        showLogin();
    }

    public void showLogin() {
        examRunning = false;
        cardLayout.show(cardPanel, LOGIN);
        loginPanel.resetForm();
    }

    public void loginSuccessful(UserAccount user) {
        currentUser = user;
        profilePanel.loadUser(user);
        cardLayout.show(cardPanel, PROFILE);
    }

    public void startExam() {
        if (currentUser == null) {
            showLogin();
            return;
        }

        examRunning = true;
        examPanel.startExam(currentUser);
        cardLayout.show(cardPanel, EXAM);
    }

    public void finishExam(boolean autoSubmitted) {
        if (!examRunning) {
            return;
        }

        examRunning = false;
        ExamPanel.ExamResult examResult = examPanel.finishExam();
        resultPanel.showResult(currentUser, examResult, autoSubmitted);
        cardLayout.show(cardPanel, RESULT);
    }

    public void logout() {
        if (examRunning) {
            int answer = JOptionPane.showConfirmDialog(
                    this,
                    "An exam is currently running. Logout and lose the current attempt?",
                    "Confirm Logout",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

            if (answer != JOptionPane.YES_OPTION) {
                return;
            }

            examRunning = false;
            examPanel.stopTimer();
        }

        currentUser = null;
        resultPanel.clearResult();
        showLogin();
    }

    public UserAccount getCurrentUser() {
        return currentUser;
    }

    public boolean isExamRunning() {
        return examRunning;
    }

    private void handleWindowClosing() {
        if (examRunning) {
            int answer = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to quit?\nYour current exam attempt will be lost.",
                    "Quit Exam",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

            if (answer == JOptionPane.YES_OPTION) {
                examPanel.stopTimer();
                examRunning = false;
                dispose();
            }
        } else {
            dispose();
        }
    }

    public static Font font(int size, int style) {
        return new Font("SansSerif", style, size);
    }
}