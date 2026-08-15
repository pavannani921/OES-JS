package com.examsystem.data;

import java.util.ArrayList;
import java.util.List;

import com.examsystem.model.Question;
import com.examsystem.model.UserAccount;

public final class AppData {
    private static final List<UserAccount> USERS = new ArrayList<>();

    private AppData() {
    }

    static {
        // Default login:
        // Username: student
        // Password: student123
        USERS.add(new UserAccount("student", "student123", "Student"));
    }

    public static UserAccount authenticate(String username, String password) {
        if (username == null || password == null) {
            return null;
        }

        for (UserAccount user : USERS) {
            if (user.getUsername().equals(username.trim())
                    && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }

    public static List<Question> getQuestions() {
        List<Question> questions = new ArrayList<>();

        questions.add(new Question(
                "Which keyword is used to create a class in Java?",
                new String[]{"class", "struct", "define", "object"},
                0));

        questions.add(new Question(
                "Which method is the entry point of a Java application?",
                new String[]{"start()", "run()", "main()", "init()"},
                2));

        questions.add(new Question(
                "Which package contains Swing components?",
                new String[]{"java.io", "javax.swing", "java.net", "java.sql"},
                1));

        questions.add(new Question(
                "Which layout manager places components in a row and wraps them?",
                new String[]{"BorderLayout", "GridLayout", "FlowLayout", "CardLayout"},
                2));

        questions.add(new Question(
                "Which class is used for a countdown in this application?",
                new String[]{"java.util.Timer", "javax.swing.Timer", "ThreadTimer", "CountdownTimer"},
                1));

        questions.add(new Question(
                "Which component allows only one option in a group to be selected?",
                new String[]{"JCheckBox", "JTextField", "JRadioButton", "JLabel"},
                2));

        questions.add(new Question(
                "Which Swing component is commonly used for a button?",
                new String[]{"JButton", "JWindow", "JPanel", "JFrame"},
                0));

        questions.add(new Question(
                "Which class switches between multiple panels using named cards?",
                new String[]{"GridBagLayout", "CardLayout", "BoxLayout", "FlowLayout"},
                1));

        questions.add(new Question(
                "Which keyword prevents a variable from being changed after initialization?",
                new String[]{"static", "final", "private", "const"},
                1));

        questions.add(new Question(
                "Which symbol is used to end a normal Java statement?",
                new String[]{".", ":", ";", ","},
                2));

        return questions;
    }
}