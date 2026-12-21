package ui;

import model.ExamResult;
import model.Student;

public class ResultPageView {
    public void renderLatestResult(Student student, ExamResult latest) {
        System.out.println("\n==========================================");
        System.out.println("              RESULT SUMMARY              ");
        System.out.println("==========================================");
        System.out.println(student.getRoleSummary());
        System.out.println(latest);
        double pct = latest.getPercentage();
        String status = pct >= 50.0 ? "PASS" : "NEEDS PRACTICE";
        System.out.println("Status: " + status);
        System.out.println("==========================================\n");
    }

    public void renderStudentHistory(Student student) {
        System.out.println("\n--- History for " + student.getRoleSummary() + " ---");
        if (student.getResults().isEmpty()) {
            System.out.println("No attempts yet.");
            return;
        }
        for (ExamResult r : student.getResults()) {
            System.out.println("  • " + r);
        }
    }
}