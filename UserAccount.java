package com.examsystem.model;

public class UserAccount {
    private String username;
    private String password;
    private String displayName;

    public UserAccount(String username, String password, String displayName) {
        this.username = username;
        this.password = password;
        this.displayName = displayName;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void updateProfile(String newDisplayName, String newPassword) {
        if (newDisplayName != null && !newDisplayName.trim().isEmpty()) {
            displayName = newDisplayName.trim();
        }

        if (newPassword != null && !newPassword.isEmpty()) {
            password = newPassword;
        }
    }
}