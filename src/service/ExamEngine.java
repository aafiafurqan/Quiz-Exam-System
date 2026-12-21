package service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import model.Difficulty;
import model.ExamResult;
import model.Question;
import model.Student;
import model.Subject;

public class ExamEngine {
    public ExamResult conductQuiz(Student student, Subject subject, Difficulty filter, Scanner sc) {
        List<Question> pool = new ArrayList<>();
        for (Question q : subject.getQuestions()) {
            if (filter == null || q.getDifficulty() == filter) {
                pool.add(q);
            }
        }

        if (pool.isEmpty()) {
            System.out.println("No questions found for " + filter + ". Running all questions in subject.");
            pool.addAll(subject.getQuestions());
        }

        int earned = 0;
        int max = 0;
        int correct = 0;

        System.out.println("\n--- Starting Quiz: " + subject.getTitle() + " ---");
        for (int i = 0; i < pool.size(); i++) {
            Question q = pool.get(i);
            max += q.getPoints();

            System.out.println("\nQ" + (i + 1) + " [" + q.getDifficulty() + ", " + q.getPoints() + " pts]: " + q.getPrompt());
            List<String> opts = q.getOptions();
            for (int j = 0; j < opts.size(); j++) {
                System.out.println("  " + (j + 1) + ". " + opts.get(j));
            }

            int choice = readOption(sc, opts.size()) - 1;
            if (q.isCorrect(choice)) {
                earned += q.getPoints();
                correct++;
                System.out.println("Correct!");
            } else {
                System.out.println("Incorrect.");
            }
        }

        ExamResult result = new ExamResult(subject.getTitle(), filter, earned, max, correct, pool.size());
        student.addResult(result);
        return result;
    }

    private int readOption(Scanner sc, int maxOpt) {
        while (true) {
            System.out.print("Your answer (1-" + maxOpt + "): ");
            try {
                String line = sc.nextLine().trim();
                int val = Integer.parseInt(line);
                if (val < 1 || val > maxOpt) {
                    throw new InvalidInputException("Choose a number between 1 and " + maxOpt + ".");
                }
                return val;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: enter digits only.");
            } catch (InvalidInputException e) {
                System.out.println("Invalid input: " + e.getMessage());
            }
        }
    }
}