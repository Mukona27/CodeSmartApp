/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.codesmartapp;

import java.util.Scanner;

// ------------------ MAIN CLASS ------------------
public class CodeSmartApp {
    public static void main(String[] args) {
        Lessons lessonsApp = new Lessons();
        lessonsApp.run();
    }
}

// ------------------ LESSONS CONTROLLER CLASS ------------------
class Lessons {
    private Scanner sc = new Scanner(System.in);

    public void run() {
        System.out.print("Enter your name: ");
        String studentName = sc.nextLine();

        Lesson[] lessons = { new JavaLesson(), new PythonLesson() };

        displayMenu(lessons);

        try {
            int choice = getUserChoice(lessons.length);

            Lesson selectedLesson = lessons[choice - 1];
            int score = selectedLesson.takeQuiz(sc);

            ReportGenerator report = new ReportGenerator();
            report.printReport(studentName, selectedLesson, score);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
        }

        sc.close();
    }

    private void displayMenu(Lesson[] lessons) {
        System.out.println("\nWelcome to Code Smart!");
        System.out.println("Choose a lesson to start:");
        for (int i = 0; i < lessons.length; i++) {
            System.out.println((i + 1) + ". " + lessons[i].getTitle());
        }
    }

    private int getUserChoice(int max) throws NumberFormatException {
        System.out.print("Enter option: ");
        int choice = Integer.parseInt(sc.nextLine());
        if (choice < 1 || choice > max) {
            System.out.println("Invalid choice. Exiting...");
            System.exit(0);
        }
        return choice;
    }
}

// ------------------ LESSON (Parent Class) ------------------
class Lesson {
    private String title;
    private String[] questions;
    private String[] correctAnswers;

    public Lesson(String title, String[] questions, String[] correctAnswers) {
        this.title = title;
        this.questions = questions;
        this.correctAnswers = correctAnswers;
    }

    public String getTitle() {
        return title;
    }

    public int takeQuiz(Scanner sc) {
        int score = 0;
        System.out.println("\n" + title + " Quiz:");
        System.out.println("--------------------");

        for (int i = 0; i < questions.length; i++) {
            System.out.println((i + 1) + ". " + questions[i]);
            System.out.print("Your answer: ");
            String answer = sc.nextLine().trim();

            if (answer.equalsIgnoreCase(correctAnswers[i])) {
                score++;
            }
        }
        return score;
    }

    public int getTotalQuestions() {
        return questions.length;
    }
}

// ------------------ JAVA LESSON (Child Class) ------------------
class JavaLesson extends Lesson {
    public JavaLesson() {
        super(
            "Java Basics",
            new String[]{
                "What keyword is used to define a class in Java?",
                "Which symbol is used to end a statement in Java?",
                "What method is the entry point of a Java program?"
            },
            new String[]{ "class", ";", "main" }
        );
    }
}

// ------------------ PYTHON LESSON (Child Class) ------------------
class PythonLesson extends Lesson {
    public PythonLesson() {
        super(
            "Python Basics",
            new String[]{
                "What keyword is used to define a function in Python?",
                "Which symbol is used for comments in Python?",
                "What data type is returned by input() function?"
            },
            new String[]{ "def", "#", "string" }
        );
    }
}

// ------------------ REPORT GENERATOR ------------------
class ReportGenerator {
    public void printReport(String studentName, Lesson lesson, int score) {
        System.out.println("\nCODE SMART REPORT");
        System.out.println("------------------------");
        System.out.println("Student: " + studentName);
        System.out.println("Lesson: " + lesson.getTitle());
        System.out.println("Score: " + score + "/" + lesson.getTotalQuestions());

        if (score >= Math.ceil(lesson.getTotalQuestions() / 2.0)) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }
    }
}
