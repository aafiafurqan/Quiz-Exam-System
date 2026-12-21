package model;

import java.util.ArrayList;
import java.util.List;

public class Subject {
    private final String code;
    private final String title;
    private final List<Question> questions = new ArrayList<>();

    public Subject(String code, String title) {
        this.code = code;
        this.title = title;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void addQuestion(Question q) {
        questions.add(q);
    }

    public List<Question> getQuestions() {
        return questions;
    }
}