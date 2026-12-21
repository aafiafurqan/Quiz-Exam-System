# Quiz-Exam-System
This is a simple Java console application for taking multiple-choice quizzes. It includes 3 subjects with questions categorized into Easy, Medium, and Hard levels, keeps track of student records, calculates scores automatically, and shows the final results on a separate result view.

# Features:
• Student Records: Register students using an ID and save their quiz history.

• 3 Subjects & Difficulty Levels: Choose from 3 subjects and filter questions by EASY, MEDIUM, or HARD.

• Automatic Scoring: Gives 1 point for Easy, 2 points for Medium, and 3 points for Hard questions.

• Result Summary: Shows total points, percentage, and whether the student passed or needs more practice.

• Safe Input Handling: Asks the user again if they enter a wrong number or invalid text so the program does not crash.

# OOP Concepts Used:
• Classes & Objects: Separate classes for Student, Subject, McqQuestion, ExamResult, QuizBank, and ExamEngine.

• Encapsulation: Used private variables (like correctOptionIndex and results) and public getter/checker methods to keep data safe.

• Inheritance: Student extends Person, McqQuestion extends Question, and InvalidInputException extends Exception.

• Polymorphism: Overrode methods like getPoints(), getRoleSummary(), and toString() to customize behavior.

• Exception Handling: Used a custom InvalidInputException and try-catch blocks to handle invalid user inputs smoothly.

# How to Run:
1. Download or clone this repository.
2. Open the project in NetBeans (or any Java IDE) and run Main.java.
3. Use the menu to register a student, pick a subject and difficulty, take the quiz, and check the results.
