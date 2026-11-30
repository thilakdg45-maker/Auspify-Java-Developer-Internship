package task1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Task 1: Student Management System
 * Interactive Console Application to manage student records using ArrayList.
 */
public class StudentManagementSystem {

    private final List<Student> studentList = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        StudentManagementSystem sms = new StudentManagementSystem();
        sms.seedSampleData();
        sms.run();
    }

    private void seedSampleData() {
        studentList.add(new Student(101, "Alice Johnson", 89.5));
        studentList.add(new Student(102, "Bob Smith", 74.0));
        studentList.add(new Student(103, "Charlie Brown", 92.0));
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice (1-5): ");
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> displayAllStudents();
                case 3 -> searchStudentById();
                case 4 -> deleteStudentById();
                case 5 -> {
                    System.out.println("\nThank you for using the Student Management System. Goodbye!");
                    running = false;
                }
                default -> System.out.println(" Invalid choice. Please choose an option between 1 and 5.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=============================================");
        System.out.println("       STUDENT MANAGEMENT SYSTEM           ");
        System.out.println("=============================================");
        System.out.println(" 1. Add Student Record");
        System.out.println(" 2. Display All Students");
        System.out.println(" 3. Search Student by ID");
        System.out.println(" 4. Delete Student Record");
        System.out.println(" 5. Exit");
        System.out.println("=============================================");
    }

    private void addStudent() {
        System.out.println("\n--- Add New Student ---");
        int id;
        while (true) {
            id = readInt("Enter Student ID: ");
            if (findStudentById(id) != null) {
                System.out.println(" A student with ID " + id + " already exists. Please enter a unique ID.");
            } else if (id <= 0) {
                System.out.println("Student ID must be a positive integer.");
            } else {
                break;
            }
        }

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();
        while (name.isEmpty()) {
            System.out.print(" Name cannot be empty. Enter Student Name: ");
            name = scanner.nextLine().trim();
        }

        double marks;
        while (true) {
            marks = readDouble("Enter Marks (0 - 100): ");
            if (marks < 0 || marks > 100) {
                System.out.println(" Marks must be between 0 and 100.");
            } else {
                break;
            }
        }

        Student student = new Student(id, name, marks);
        studentList.add(student);
        System.out.println(" Student added successfully!");
    }

    private void displayAllStudents() {
        System.out.println("\n--- All Student Records ---");
        if (studentList.isEmpty()) {
            System.out.println(" No student records found.");
            return;
        }

        printTableHeader();
        for (Student s : studentList) {
            System.out.println(s);
        }
        printTableFooter();
        System.out.println("Total Students: " + studentList.size());
    }

    private void searchStudentById() {
        System.out.println("\n--- Search Student by ID ---");
        if (studentList.isEmpty()) {
            System.out.println("  No student records available to search.");
            return;
        }

        int id = readInt("Enter Student ID to search: ");
        Student student = findStudentById(id);

        if (student != null) {
            System.out.println("\n Student Record Found:");
            printTableHeader();
            System.out.println(student);
            printTableFooter();
        } else {
            System.out.println(" No student found with ID: " + id);
        }
    }

    private void deleteStudentById() {
        System.out.println("\n--- Delete Student Record ---");
        if (studentList.isEmpty()) {
            System.out.println("  No student records available to delete.");
            return;
        }

        int id = readInt("Enter Student ID to delete: ");
        Student student = findStudentById(id);

        if (student != null) {
            studentList.remove(student);
            System.out.println(" Student record for ID " + id + " has been deleted.");
        } else {
            System.out.println(" No student found with ID: " + id);
        }
    }

    private Student findStudentById(int id) {
        for (Student s : studentList) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    private void printTableHeader() {
        System.out.println("+----------+------------------------+----------+-------+");
        System.out.println("| ID       | Name                   | Marks    | Grade |");
        System.out.println("+----------+------------------------+----------+-------+");
    }

    private void printTableFooter() {
        System.out.println("+----------+------------------------+----------+-------+");
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(" Invalid input! Please enter a valid whole number.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println(" Invalid input! Please enter a valid number (e.g. 85.5).");
            }
        }
    }
}
