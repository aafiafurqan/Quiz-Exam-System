package model;

import java.util.List;

public class McqQuestion extends Question {
    public McqQuestion(String prompt, List<String> options, int correctOptionIndex, Difficulty difficulty) {
        super(prompt, options, correctOptionIndex, difficulty);
    }

    @Override
    public int getPoints() {
        return getDifficulty().getWeight();
    }
}