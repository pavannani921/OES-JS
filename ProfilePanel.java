package com.examsystem.ui;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import com.examsystem.model.UserAccount;

public class ProfilePanel extends JPanel {
    private final MainFrame frame;
    private final JLabel welcomeLabel;
    private final JTextField displayNameField;
    private final JPasswordField passwordField;
    private final JPasswordField confirmPasswordField;

    private UserAccount user;

    public ProfilePanel(MainFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(40, 80, 40, 80));

        welcomeLabel = new JLabel("Profile", JLabel.CENTER);
        welcomeLabel.setFont(MainFrame.font(28, java.awt.Font.BOLD));
        add(welcomeLabel, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Update Profile Before Exam"),
                BorderFactory.createEmptyBorder(20, 30, 20, 30)));

        displayNameField = new JTextField(22);
        passwordField = new JPasswordField(22);
        confirmPasswordField = new JPasswordField(22);

        JButton startButton = new JButton("Save & Start Exam");
        JButton logoutButton = new JButton("Logout");

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        addRow(form, gbc, 0, "Display Name:", displayNameField);
        addRow(form, gbc, 1, "New Password:", passwordField);
        addRow(form, gbc, 2, "Confirm Password:", confirmPasswordField);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        JPanel buttons = new JPanel();
        buttons.add(startButton);
        buttons.add(logoutButton);
        form.add(buttons, gbc);

        add(form, BorderLayout.CENTER);

        startButton.addActionListener(e -> saveAndStart());
        logoutButton.addActionListener(e -> frame.logout());
    }

    private void addRow(JPanel panel, GridBagConstraints gbc, int row,
                        String labelText, JComponent field) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        panel.add(new JLabel(labelText), gbc);

        gbc.gridx = 1;
        panel.add(field, gbc);
    }

    public void loadUser(UserAccount user) {
        this.user = user;
        welcomeLabel.setText("Welcome, " + user.getDisplayName());
        displayNameField.setText(user.getDisplayName());
        passwordField.setText("");
        confirmPasswordField.setText("");
    }

    private void saveAndStart() {
        if (user == null) {
            return;
        }

        String displayName = displayNameField.getText().trim();
        String newPassword = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());

        if (displayName.isEmpty()) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Display name cannot be empty.",
                    "Invalid Profile",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!newPassword.isEmpty() && !newPassword.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Passwords do not match.",
                    "Invalid Password",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        user.updateProfile(
                displayName,
                newPassword.isEmpty() ? user.getPassword() : newPassword);

        JOptionPane.showMessageDialog(
                frame,
                "Profile saved. The exam will now start.",
                "Profile Updated",
                JOptionPane.INFORMATION_MESSAGE);

        frame.startExam();
    }
}