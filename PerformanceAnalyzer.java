package student_performance_analyser;

import java.util.Scanner;

public class PerformanceAnalyzer {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== STUDENT PERFORMANCE ANALYSER =====");
            System.out.print("Enter number of students (max 10): ");

            int count = 0;
            while (true) {
                try {
                    count = Integer.parseInt(scanner.nextLine());
                    if (count >= 1 && count <= 10) break;
                    System.out.println("Enter a number between 1 and 10.");
                } catch (Exception e) {
                    System.out.println("Invalid input. Enter a number.");
                }
            }

            // Array of students
            Student[] students = new Student[count];

            // Input all student data
            for (int i = 0; i < count; i++) {
                System.out.print("\nEnter name of student " + (i + 1) + ": ");
                String name = scanner.nextLine();

                students[i] = new Student(name);
                students[i].inputMarks(scanner);
            }

            // Show all results
            System.out.println("\n===== STUDENT RESULTS =====");
            for (Student s : students) {
                s.displayResults();
            }

            // Class statistics
            double total = 0;
            double highest = students[0].getAverage();
            double lowest = students[0].getAverage();

            for (Student s : students) {
                double avg = s.getAverage();
                total += avg;

                if (avg > highest) highest = avg;
                if (avg < lowest) lowest = avg;
            }

            double classAverage = total / count;

            System.out.println("\n===== CLASS STATISTICS =====");
            System.out.println("Class Average: " + classAverage);
            System.out.println("Highest Average: " + highest);
            System.out.println("Lowest Average: " + lowest);

            // Repeat?
            System.out.print("\nDo you want to analyse another class? (Y/N): ");
            String choice = scanner.nextLine().trim();

            if (!choice.equalsIgnoreCase("Y")) {
                System.out.println("Exiting program. Goodbye!");
                break;
            }
        }

        scanner.close();
    }
}
