
package com.controller;

import java.util.Scanner;

import com.entity.Student;
import com.service.StudentService;

public class StudentController {

    public static void main(String[] args) {

        StudentService sss = new StudentService();

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Insert Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Exit");

            System.out.println("Enter your choice:");
            choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.println("Enter your StudId:");
                int studId = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter your name:");
                String name = sc.nextLine();

                System.out.println("Enter your city:");
                String city = sc.nextLine();

                System.out.println("Enter your age:");
                int age = sc.nextInt();

                Student s = new Student(studId, name, city, age);

                System.out.println(sss.insertData(s));

                break;

            case 2:

                System.out.println("Enter Student ID to update:");
                int updateId = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter updated name:");
                String updateName = sc.nextLine();

                System.out.println("Enter updated city:");
                String updateCity = sc.nextLine();

                System.out.println("Enter updated age:");
                int updateAge = sc.nextInt();

                Student s1 = new Student(updateId, updateName,
                        updateCity, updateAge);

                System.out.println(sss.updateData(s1, updateId));

                break;

            case 3:

                System.out.println("Enter Student ID to delete:");
                int deleteId = sc.nextInt();

                System.out.println(sss.deleteData(deleteId));

                break;

            case 4:

                System.out.println("Exiting Student Management System...");
                break;

            default:

                System.out.println("Invalid choice! Please try again.");

            }

        } while (choice != 4);

        sc.close();

    }

}
