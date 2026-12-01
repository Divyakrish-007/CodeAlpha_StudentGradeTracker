import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    // Student class: name and grade store panna
    static class Student {
        private String name;
        private double grade;

        Student(String name, double grade) {
            this.name = name;
            this.grade = grade;
        }

        String getName() { return name; }
        double getGrade() { return grade; }
    }

    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== Student Grade Tracker =====");
            System.out.println("1. Add student");
            System.out.println("2. View summary report");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Please enter a number: ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine(); // leftover newline remove panna

            switch (choice) {
                case 1: addStudent(); break;
                case 2: showReport(); break;
                case 3: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 3);
    }

    private static void addStudent() {
        System.out.print("Student name: ");
        String name = sc.nextLine();

        double grade = -1;
        while (grade < 0 || grade > 100) {
            System.out.print("Grade (0-100): ");
            while (!sc.hasNextDouble()) {
                System.out.print("Please enter a valid number: ");
                sc.next();
            }
            grade = sc.nextDouble();
            sc.nextLine();
            if (grade < 0 || grade > 100) {
                System.out.println("Grade must be between 0 and 100.");
            }
        }

        students.add(new Student(name, grade));
        System.out.println("Student added!");
    }

    private static void showReport() {
        if (students.isEmpty()) {
            System.out.println("No students added yet.");
            return;
        }

        double total = 0;
        Student highest = students.get(0);
        Student lowest = students.get(0);

        System.out.println("\n----- Summary Report -----");
        System.out.printf("%-20s %s%n", "Name", "Grade");
        for (Student s : students) {
            System.out.printf("%-20s %.2f%n", s.getName(), s.getGrade());
            total += s.getGrade();
            if (s.getGrade() > highest.getGrade()) highest = s;
            if (s.getGrade() < lowest.getGrade()) lowest = s;
        }

        System.out.println("--------------------------");
        System.out.printf("Total students : %d%n", students.size());
        System.out.printf("Average score  : %.2f%n", total / students.size());
        System.out.printf("Highest score  : %.2f (%s)%n", highest.getGrade(), highest.getName());
        System.out.printf("Lowest score   : %.2f (%s)%n", lowest.getGrade(), lowest.getName());
    }
}