package com.internship.grademanagement.Test;

import java.util.*;

import com.internship.grademanagement.model.Student;
import com.internship.grademanagement.service.GradeService;

public class GradeManagementTest {

	private static final Scanner sc = new Scanner(System.in);
    private static final ArrayList<Student> students = new ArrayList<>();
    private static final GradeService service = new GradeService();

    private static final String[] SUBJECTS = {
            "Mathematics", "Science", "English", "History", "Computer"
    };

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n--- GRADE MANAGEMENT SYSTEM ---");
            System.out.println("1. Add Student Marks");
            System.out.println("2. View All Students");
            System.out.println("3. Calculate Averages");
            System.out.println("4. Find Top Performers");
            System.out.println("5. Generate Report");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> showAverages();
                case 4 -> showTopPerformers();
                case 5 -> generateReport();
                case 6 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // ---------------- ADD STUDENT ----------------
    private static void addStudent() {

        System.out.println("\n=== ADD STUDENT MARKS ===");
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        int[] marks = new int[SUBJECTS.length];

        System.out.println("\nEnter marks for 5 subjects (out of 100):");
        for (int i = 0; i < SUBJECTS.length; i++) {
            while (true) {
                System.out.print(SUBJECTS[i] + ": ");
                int m = sc.nextInt();
                if (m >= 0 && m <= 100) {
                    marks[i] = m;
                    break;
                }
                System.out.println("Invalid marks! Enter between 0 and 100.");
            }
        }

        Student s = new Student(name, marks);
        double avg = service.calculateAverage(marks);
        char grade = service.determineGrade(avg);

        s.setAverage(avg);
        s.setGrade(grade);

        students.add(s);
        System.out.println("Student marks added successfully!");
    }

    // ---------------- VIEW ALL ----------------
    private static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\n=== ALL STUDENTS ===");
        System.out.printf("%-20s", "Student Name");
        for (String sub : SUBJECTS) {
            System.out.printf("%-12s", sub);
        }
        System.out.printf("%-10s%n", "Average");
        System.out.println("----------------------------------------------------------------------------------------------------");

        for (Student s : students) {
            System.out.printf("%-20s", s.getName());
            for (int m : s.getMarks()) {
                System.out.printf("%-12.2f", (double) m);
            }
            System.out.printf("%-10.2f%n", s.getAverage());
        }
    }

    // ---------------- AVERAGES ----------------
    private static void showAverages() {

        System.out.println("\n=== STUDENT AVERAGES ===");
        for (Student s : students) {
            System.out.printf("%-15s : Average = %.2f, Grade = %c%n",
                    s.getName(), s.getAverage(), s.getGrade());
        }
    }

    // ---------------- TOP PERFORMERS ----------------
    private static void showTopPerformers() {

        students.sort(Comparator.comparingDouble(Student::getAverage).reversed());

        System.out.println("\n TOP PERFORMERS:");
        int rank = 1;
        for (Student s : students) {
            System.out.printf("%d. %s - Average: %.2f%n",
                    rank++, s.getName(), s.getAverage());
        }
    }

    // ---------------- REPORT ----------------
    private static void generateReport() {

        System.out.println("\n=== PERFORMANCE REPORT ===");
        System.out.println("Total Students: " + students.size());

        double[] subjectTotals = new double[SUBJECTS.length];
        int a = 0, b = 0, c = 0, d = 0, f = 0;

        for (Student s : students) {
            for (int i = 0; i < SUBJECTS.length; i++) {
                subjectTotals[i] += s.getMarks()[i];
            }
            switch (s.getGrade()) {
                case 'A' -> a++;
                case 'B' -> b++;
                case 'C' -> c++;
                case 'D' -> d++;
                case 'F' -> f++;
            }
        }

        System.out.println("\nSUBJECT AVERAGES:");
        for (int i = 0; i < SUBJECTS.length; i++) {
            System.out.printf("• %s: %.2f%n",
                    SUBJECTS[i], subjectTotals[i] / students.size());
        }

        students.sort(Comparator.comparingDouble(Student::getAverage).reversed());

        System.out.println("\n GRADE DISTRIBUTION:");
        System.out.println(" A Grade: " + a + " students");
        System.out.println(" B Grade: " + b + " students");
        System.out.println(" C Grade: " + c + " students");
        System.out.println(" D Grade: " + d + " students");
        System.out.println(" F Grade: " + f + " students");
    }
}