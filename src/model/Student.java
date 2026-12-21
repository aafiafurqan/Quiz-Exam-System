package model;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person {
    private final List<ExamResult> results = new ArrayList<>();

    public Student(String id, String name) {
        super(id, name);
    }

    public void addResult(ExamResult result) {
        results.add(result);
    }

    public List<ExamResult> getResults() {
        return results;
    }

    @Override
    public String getRoleSummary() {
        return "Student [" + getId() + "] - " + getName();
    }
}