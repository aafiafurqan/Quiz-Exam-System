package model;

import java.util.List;

public abstract class Question {
    private final String prompt;
    private final List<String> options;
    private final int correctOptionIndex; // 0-based
    private final Difficulty difficulty;

    protected Question(String prompt, List<String> options, int correctOptionIndex, Difficulty difficulty) {
        this.prompt = prompt;
        this.options = options;
        this.correctOptionIndex = correctOptionIndex;
        this.difficulty = difficulty;
    }

    public String getPrompt() {
        return prompt;
    }

    public List<String> getOptions() {
        return options;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public boolean isCorrect(int userChoiceIndex) {
        return userChoiceIndex == correctOptionIndex;
    }

    public abstract int getPoints();
}