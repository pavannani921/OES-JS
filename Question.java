package com.examsystem.model;

public class Question {
    private final String text;
    private final String[] options;
    private final int correctAnswer;

    public Question(String text, String[] options, int correctAnswer) {
        if (options == null || options.length != 4) {
            throw new IllegalArgumentException("Each question must have exactly 4 options.");
        }
        if (correctAnswer < 0 || correctAnswer > 3) {
            throw new IllegalArgumentException("Correct answer must be between 0 and 3.");
        }

        this.text = text;
        this.options = options.clone();
        this.correctAnswer = correctAnswer;
    }

    public String getText() {
        return text;
    }

    public String[] getOptions() {
        return options.clone();
    }

    public int getCorrectAnswer() {
        return correctAnswer;
    }
}
