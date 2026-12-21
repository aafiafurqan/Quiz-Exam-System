package service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import model.Difficulty;
import model.McqQuestion;
import model.Subject;

public class QuizBank {
    private final List<Subject> subjects = new ArrayList<>();

    public QuizBank() {
        seedData();
    }

    public List<Subject> getSubjects() {
        return subjects;
    }

    private void seedData() {
        // 1. OOP in Java (5 MCQs)
        Subject oop = new Subject("CS201", "Object-Oriented Programming");
        oop.addQuestion(new McqQuestion(
                "Which keyword is used to inherit a class in Java?",
                Arrays.asList("implements", "extends", "inherits", "super"),
                1, Difficulty.EASY));
        oop.addQuestion(new McqQuestion(
                "Which mechanism hides internal state behind getters/setters?",
                Arrays.asList("Polymorphism", "Encapsulation", "Overloading", "Compilation"),
                1, Difficulty.EASY));
        oop.addQuestion(new McqQuestion(
                "What happens when a subclass overrides a superclass method?",
                Arrays.asList("Compile error", "Runtime polymorphism", "Static binding", "Memory leak"),
                1, Difficulty.MEDIUM));
        oop.addQuestion(new McqQuestion(
                "Can an abstract class be instantiated directly with 'new'?",
                Arrays.asList("Yes", "Only in main", "No", "Only with final"),
                2, Difficulty.MEDIUM));
        oop.addQuestion(new McqQuestion(
                "Which statement about static methods is TRUE in Java?",
                Arrays.asList("They can use 'this'", "They are overridden dynamically",
                        "They belong to the class, not an instance", "They cannot be overloaded"),
                2, Difficulty.HARD));

        // 2. Digital Logic Design (5 MCQs)
        Subject dld = new Subject("EE202", "Digital Logic Design");
        dld.addQuestion(new McqQuestion(
                "How many values can a binary bit represent?",
                Arrays.asList("1", "2", "8", "10"),
                1, Difficulty.EASY));
        dld.addQuestion(new McqQuestion(
                "Which gate outputs 1 only when all inputs are 1?",
                Arrays.asList("OR", "XOR", "AND", "NOR"),
                2, Difficulty.EASY));
        dld.addQuestion(new McqQuestion(
                "SOP stands for:",
                Arrays.asList("Sum of Products", "Set of Primes", "Series of Paths", "Sign of Parity"),
                0, Difficulty.MEDIUM));
        dld.addQuestion(new McqQuestion(
                "By De Morgan's law, (A + B)' equals:",
                Arrays.asList("A' + B'", "A' . B'", "A . B", "A' ^ B'"),
                1, Difficulty.MEDIUM));
        dld.addQuestion(new McqQuestion(
                "A Karnaugh map with 4 variables has how many cells?",
                Arrays.asList("4", "8", "12", "16"),
                3, Difficulty.HARD));

        // 3. Cyber Security Basics (5 MCQs)
        Subject sec = new Subject("CY101", "Cyber Security Fundamentals");
        sec.addQuestion(new McqQuestion(
                "What does MFA stand for?",
                Arrays.asList("Main File Access", "Multi-Factor Authentication", "Malware Filter App", "Memory Frame Area"),
                1, Difficulty.EASY));
        sec.addQuestion(new McqQuestion(
                "Which CIA triad pillar ensures data has not been altered?",
                Arrays.asList("Confidentiality", "Integrity", "Availability", "Authorization"),
                1, Difficulty.EASY));
        sec.addQuestion(new McqQuestion(
                "Phishing primarily relies on:",
                Arrays.asList("Kernel exploits", "Social engineering", "RAM overclocking", "DNSSEC"),
                1, Difficulty.MEDIUM));
        sec.addQuestion(new McqQuestion(
                "Which protocol encrypts web traffic?",
                Arrays.asList("HTTP", "FTP", "HTTPS", "Telnet"),
                2, Difficulty.MEDIUM));
        sec.addQuestion(new McqQuestion(
                "Salting passwords mainly defends against:",
                Arrays.asList("DDoS floods", "Rainbow table attacks", "SQL syntax errors", "ARP spoofing"),
                1, Difficulty.HARD));

        subjects.addAll(Arrays.asList(oop, dld, sec));
    }
}