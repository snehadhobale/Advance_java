package com.main;

import java.sql.SQLException;
import java.util.Scanner;

import com.controller.StudentController;
import com.pojo.Student;

public class MainClass {

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final StudentController CONTROLLER = new StudentController();

    public static void main(String[] args) {
        int choice = -1;

        while (choice != 0) {
            printMenu();
            choice = readInt("Enter your choice: ");

            try {
                switch (choice) {
                    case 1:
                        CONTROLLER.insertStudent(readStudent());
                        break;
                    case 2:
                        CONTROLLER.updateStudent(readStudent());
                        break;
                    case 3:
                        CONTROLLER.deleteStudent(readInt("Enter student ID: "));
                        break;
                    case 4:
                        CONTROLLER.getAllStudents();
                        break;
                    case 5:
                        CONTROLLER.getSingleStudent(readInt("Enter student ID: "));
                        break;
                    case 0:
                        System.out.println("Application closed.");
                        break;
                    default:
                        System.out.println("Please choose a valid menu option.");
                }
            } catch (SQLException ex) {
                System.out.println("Database error: " + ex.getMessage());
            } catch (IllegalArgumentException ex) {
                System.out.println("Input error: " + ex.getMessage());
            }
        }
        SCANNER.close();
    }

    private static void printMenu() {
        System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
        System.out.println("1. Insert student");
        System.out.println("2. Update student");
        System.out.println("3. Delete student");
        System.out.println("4. Display all students");
        System.out.println("5. Search student by ID");
        System.out.println("0. Exit");
    }

    private static Student readStudent() {
        int id = readInt("ID: ");
        String name = readText("Name: ");
        String email = readText("Email: ");
        String phone = readText("Phone (10-15 digits): ");
        int age = readInt("Age: ");
        String gender = readText("Gender: ");
        String city = readText("City: ");
        String state = readText("State: ");
        String course = readText("Course: ");
        String department = readText("Department: ");
        double percentage = readDouble("Percentage (0-100): ");
        String admissionDate = readText("Admission date (yyyy-MM-dd): ");

        return new Student(id, name, email, phone, age, gender, city,
                state, course, department, percentage, admissionDate);
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = SCANNER.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = SCANNER.nextLine().trim();
            try {
                return Double.parseDouble(value);
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
