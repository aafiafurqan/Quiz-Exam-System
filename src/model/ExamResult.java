package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ExamResult {
    private final String subjectTitle;
    private final Difficulty difficultyFilter; // null means mixed/all
    private final int earnedPoints;
    private final int maxPoints;
    private final int correctCount;
    private final int totalQuestions;
    private final String timestamp;

    public ExamResult(String subjectTitle, Difficulty difficultyFilter, int earnedPoints,
                      int maxPoints, int correctCount, int totalQuestions) {
        this.subjectTitle = subjectTitle;
        this.difficultyFilter = difficultyFilter;
        this.earnedPoints = earnedPoints;
        this.maxPoints = maxPoints;
        this.correctCount = correctCount;
        this.totalQuestions = totalQuestions;
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }

    public double getPercentage() {
        return maxPoints == 0 ? 0.0 : (earnedPoints * 100.0) / maxPoints;
    }

    @Override
    public String toString() {
        String level = (difficultyFilter == null) ? "ALL LEVELS" : difficultyFilter.name();
        return String.format("[%s] %s (%s): %d/%d pts | %d/%d correct | %.1f%%",
                timestamp, subjectTitle, level, earnedPoints, maxPoints,
                correctCount, totalQuestions, getPercentage());
    }
}