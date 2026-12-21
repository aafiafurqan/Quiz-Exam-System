package ui;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import model.Difficulty;
import model.ExamResult;
import model.Student;
import model.Subject;
import service.ExamEngine;
import service.QuizBank;

public class Main {
    private static final Map<String, Student> students = new LinkedHashMap<>();

    public static void main(String[] args) {
        QuizBank bank = new QuizBank();
        ExamEngine engine = new ExamEngine();
        ResultPageView resultView = new ResultPageView();

        // Seed sample student records
        students.put("S101", new Student("S101", "Ayesha Khan"));
        students.put("S102", new Student("S102", "Bilal Ahmed"));

        try (Scanner sc = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                System.out.println("=== QUIZ / MCQS EXAM SYSTEM ===");
                System.out.println("1. Register Student");
                System.out.println("2. List Students");
                System.out.println("3. Attempt Quiz");
                System.out.println("4. View Student Results");
                System.out.println("5. Exit");
                System.out.print("Select option: ");

                String choice = sc.nextLine().trim();
                switch (choice) {
                    case "1" -> registerStudent(sc);
                    case "2" -> listStudents();
                    case "3" -> attemptQuiz(sc, bank, engine, resultView);
                    case "4" -> viewResults(sc, resultView);
                    case "5" -> running = false;
                    default -> System.out.println("Invalid option.\n");
                }
            }
        }
        System.out.println("Exited cleanly.");
    }

    private static void registerStudent(Scanner sc) {
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine().trim();
        if (id.isEmpty() || students.containsKey(id)) {
            System.out.println("ID must be non-empty and unique.\n");
            return;
        }
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine().trim();
        students.put(id, new Student(id, name.isEmpty() ? "Unnamed" : name));
        System.out.println("Student registered.\n");
    }

    private static void listStudents() {
        System.out.println("\n--- Registered Students ---");
        students.values().forEach(s -> System.out.println("  " + s.getRoleSummary()));
        System.out.println();
    }

    private static void attemptQuiz(Scanner sc, QuizBank bank, ExamEngine engine, ResultPageView view) {
        Student student = selectStudent(sc);
        if (student == null) return;

        List<Subject> subjects = bank.getSubjects();
        System.out.println("\nSelect Subject:");
        for (int i = 0; i < subjects.size(); i++) {
            Subject s = subjects.get(i);
            System.out.println("  " + (i + 1) + ". " + s.getCode() + " - " + s.getTitle());
        }
        int subIdx = parseIndex(sc, subjects.size());
        if (subIdx < 0) return;

        System.out.println("Difficulty Filter: 1. ALL  2. EASY  3. MEDIUM  4. HARD");
        String dChoice = sc.nextLine().trim();
        Difficulty filter = switch (dChoice) {
            case "2" -> Difficulty.EASY;
            case "3" -> Difficulty.MEDIUM;
            case "4" -> Difficulty.HARD;
            default -> null;
        };

        ExamResult latest = engine.conductQuiz(student, subjects.get(subIdx), filter, sc);
        view.renderLatestResult(student, latest);
    }

    private static void viewResults(Scanner sc, ResultPageView view) {
        Student student = selectStudent(sc);
        if (student == null) return;
        view.renderStudentHistory(student);
        System.out.println();
    }

    private static Student selectStudent(Scanner sc) {
        listStudents();
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine().trim();
        Student s = students.get(id);
        if (s == null) {
            System.out.println("Student not found.\n");
        }
        return s;
    }

    private static int parseIndex(Scanner sc, int size) {
        System.out.print("Choice (1-" + size + "): ");
        try {
            int idx = Integer.parseInt(sc.nextLine().trim()) - 1;
            if (idx < 0 || idx >= size) {
                System.out.println("Out of range.\n");
                return -1;
            }
            return idx;
        } catch (NumberFormatException e) {
            System.out.println("Enter a valid number.\n");
            return -1;
        }
    }
}