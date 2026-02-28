package student_performance_analyser;

import java.util.Scanner;

public class Student implements GradingSystem {

    private String name;
    private double[] marks = new double[3]; 
    private double average;
    private char grade;

    // Constructor
    public Student(String name) {
        this.name = name;
    }

    // Input marks for History, Art, Geography
    public void inputMarks(Scanner scanner) {
        System.out.println("Enter marks for " + name);

        marks[0] = readValidMark(scanner, "History");
        marks[1] = readValidMark(scanner, "Art");
        marks[2] = readValidMark(scanner, "Geography");

        calculateAverage();
        grade = determineGrade(average);
    }

    // Validate mark input
    private double readValidMark(Scanner scanner, String subject) {
        double m;
        while (true) {
            System.out.print("Enter " + subject + " mark: ");
            try {
                m = Double.parseDouble(scanner.nextLine());
                if (m >= 0 && m <= 100) {
                    return m;
                } else {
                    System.out.println("Marks must be between 0 and 100.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Enter a number.");
            }
        }
    }

    public void calculateAverage() {
        average = (marks[0] + marks[1] + marks[2]) / 3.0;
    }

    // Implement grading rules
    @Override
    public char determineGrade(double avg) {
        if (avg >= 80) return 'A';
        else if (avg >= 70) return 'B';
        else if (avg >= 60) return 'C';
        else if (avg >= 50) return 'D';
        else return 'F';
    }

    public double getAverage() {
        return average;
    }

    public void displayResults() {
        System.out.println("\n--- Student Results ---");
        System.out.println("Name: " + name);
        System.out.println("History: " + marks[0]);
        System.out.println("Art: " + marks[1]);
        System.out.println("Geography: " + marks[2]);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
        System.out.println("-------------------------");
    }
}
