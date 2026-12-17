package com.janitha.studentmanagement;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();

    public static void main(String[] args) {
        System.out.println("==================================");
        System.out.println("     STUDENT MANAGEMENT SYSTEM");
        System.out.println("==================================");

        boolean running = true;

        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            try {
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> viewAllStudents();
                    case 3 -> searchStudent();
                    case 4 -> updateStudent();
                    case 5 -> deleteStudent();
                    case 0 -> {
                        running = false;
                        System.out.println("Thank you. Program closed.");
                    }
                    default -> System.out.println("Invalid choice. Try again.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
                System.out.println("Check that MySQL is running and DB settings are correct.");
            }
        }
        input.close();
    }

    private static void showMenu() {
        System.out.println("\n----------- MAIN MENU -----------");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("0. Exit");
        System.out.println("---------------------------------");
    }

    private static void addStudent() throws SQLException {
        System.out.println("\n--- Add Student ---");
        String name = readRequiredText("Full name: ");
        String email = readRequiredText("Email: ");
        String phone = readText("Phone: ");
        String course = readRequiredText("Course: ");

        Student student = new Student(name, email, phone, course);
        if (studentDAO.addStudent(student)) {
            System.out.println("Student added successfully.");
        }
    }

    private static void viewAllStudents() throws SQLException {
        System.out.println("\n--- Student List ---");
        List<Student> students = studentDAO.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.printf("%-5s | %-22s | %-28s | %-13s | %s%n",
                "ID", "NAME", "EMAIL", "PHONE", "COURSE");
        System.out.println("--------------------------------------------------------------------------------------");
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static void searchStudent() throws SQLException {
        System.out.println("\n--- Search Student ---");
        int id = readInt("Enter student ID: ");
        Student student = studentDAO.findStudentById(id);

        if (student == null) {
            System.out.println("Student not found.");
        } else {
            System.out.println("ID | NAME | EMAIL | PHONE | COURSE");
            System.out.println(student);
        }
    }

    private static void updateStudent() throws SQLException {
        System.out.println("\n--- Update Student ---");
        int id = readInt("Enter student ID to update: ");
        Student oldStudent = studentDAO.findStudentById(id);

        if (oldStudent == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Enter the new details:");
        String name = readRequiredText("Full name: ");
        String email = readRequiredText("Email: ");
        String phone = readText("Phone: ");
        String course = readRequiredText("Course: ");

        Student updated = new Student(id, name, email, phone, course);
        if (studentDAO.updateStudent(updated)) {
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("Update was not completed.");
        }
    }

    private static void deleteStudent() throws SQLException {
        System.out.println("\n--- Delete Student ---");
        int id = readInt("Enter student ID to delete: ");
        Student student = studentDAO.findStudentById(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Selected: " + student.getFullName());
        String confirm = readText("Are you sure? (Y/N): ");

        if (confirm.equalsIgnoreCase("Y")) {
            if (studentDAO.deleteStudent(id)) {
                System.out.println("Student deleted successfully.");
            }
        } else {
            System.out.println("Delete cancelled.");
        }
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String value = input.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readText(String message) {
        System.out.print(message);
        return input.nextLine().trim();
    }

    private static String readRequiredText(String message) {
        while (true) {
            String value = readText(message);
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field cannot be empty.");
        }
    }
}
