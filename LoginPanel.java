package com.examsystem.ui;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import com.examsystem.data.AppData;
import com.examsystem.model.UserAccount;

public class LoginPanel extends JPanel {
    private final MainFrame frame;
    private final JTextField usernameField;
    private final JPasswordField passwordField;

    public LoginPanel(MainFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(60, 80, 60, 80));

        JLabel title = new JLabel("Online Examination System", JLabel.CENTER);
        title.setFont(MainFrame.font(30, java.awt.Font.BOLD));
        add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Student Login"),
                BorderFactory.createEmptyBorder(20, 30, 20, 30)));

        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);
        JButton loginButton = new JButton("Login");

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        form.add(new JLabel("Username:"), gbc);

        gbc.gridx = 1;
        form.add(usernameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        form.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        form.add(passwordField, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        form.add(loginButton, gbc);

        JLabel hint = new JLabel(
                "<html><center>Default login: <b>student</b> / <b>student123</b></center></html>",
                JLabel.CENTER);

        JPanel center = new JPanel(new BorderLayout(10, 15));
        center.add(form, BorderLayout.CENTER);
        center.add(hint, BorderLayout.SOUTH);
        add(center, BorderLayout.CENTER);

        loginButton.addActionListener(e -> login());
        passwordField.addActionListener(e -> login());
    }

    private void login() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Please enter both username and password.",
                    "Missing Details",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        UserAccount user = AppData.authenticate(username, password);

        if (user == null) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Invalid username or password.",
                    "Access Denied",
                    JOptionPane.ERROR_MESSAGE);
            passwordField.setText("");
            return;
        }

        frame.loginSuccessful(user);
    }

    public void resetForm() {
        usernameField.setText("");
        passwordField.setText("");
        usernameField.requestFocusInWindow();
    }
}