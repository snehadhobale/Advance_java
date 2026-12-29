
package com.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import com.entity.Employee;
import com.service.EmployeeService;

public class EmployeeController {

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);

        EmployeeService service = new EmployeeService();

        int choice;

        do {


            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Insert Employee");
            System.out.println("2. Fetch All Employees");
            System.out.println("3. Get Single Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");


            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.print("Enter Employee ID: ");
                int empId = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter First Name: ");
                String firstName = sc.nextLine();

                System.out.print("Enter Last Name: ");
                String lastName = sc.nextLine();

                System.out.print("Enter Email: ");
                String email = sc.nextLine();

                System.out.print("Enter Phone: ");
                String phone = sc.nextLine();

                System.out.print("Enter Gender: ");
                String gender = sc.nextLine();

                System.out.print("Enter Date of Birth (YYYY-MM-DD): ");
                LocalDate dob = LocalDate.parse(sc.nextLine());

                System.out.print("Enter Department: ");
                String department = sc.nextLine();

                System.out.print("Enter Designation: ");
                String designation = sc.nextLine();

                System.out.print("Enter Salary: ");
                double salary = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter Joining Date (YYYY-MM-DD): ");
                LocalDate joiningDate = LocalDate.parse(sc.nextLine());

                System.out.print("Enter Employment Type: ");
                String employmentType = sc.nextLine();

                System.out.print("Enter City: ");
                String city = sc.nextLine();

                System.out.print("Enter State: ");
                String state = sc.nextLine();

                System.out.print("Enter Status: ");
                String status = sc.nextLine();

                Employee e = new Employee(empId, firstName, lastName, email, phone,gender, dob, department, designation, salary,joiningDate, employmentType, city, state, status);

                String insertMsg = service.insertData(e);

                System.out.println(insertMsg);

                break;


            case 2:

                List<Employee> list = service.fetchAllData();

                for (Employee emp : list) {

                    System.out.println(emp);

                }

                break;


            case 3:

                System.out.print("Enter Employee ID: ");
                int searchId = sc.nextInt();

                Employee emp = service.getSingleData(searchId);

                switch (emp == null ? 0 : 1) {

                case 0:
                    System.out.println("Employee not found.");
                    break;

                case 1:
                    System.out.println(emp);
                    break;

                }

                break;


            case 4:

                System.out.print("Enter Employee ID to update: ");
                int updateId = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter First Name: ");
                String fn = sc.nextLine();

                System.out.print("Enter Last Name: ");
                String ln = sc.nextLine();

                System.out.print("Enter Email: ");
                String em = sc.nextLine();

                System.out.print("Enter Phone: ");
                String ph = sc.nextLine();

                System.out.print("Enter Gender: ");
                String gen = sc.nextLine();

                System.out.print("Enter Date of Birth (YYYY-MM-DD): ");
                LocalDate dateOfBirth = LocalDate.parse(sc.nextLine());

                System.out.print("Enter Department: ");
                String dept = sc.nextLine();

                System.out.print("Enter Designation: ");
                String desig = sc.nextLine();

                System.out.print("Enter Salary: ");
                double sal = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter Joining Date (YYYY-MM-DD): ");
                LocalDate jdate = LocalDate.parse(sc.nextLine());

                System.out.print("Enter Employment Type: ");
                String etype = sc.nextLine();

                System.out.print("Enter City: ");
                String c = sc.nextLine();

                System.out.print("Enter State: ");
                String s = sc.nextLine();

                System.out.print("Enter Status: ");
                String st = sc.nextLine();

                Employee updatedEmp = new Employee(updateId, fn, ln, em, ph, gen,dateOfBirth, dept, desig, sal,jdate, etype, c, s, st);

                System.out.println(
                        service.updateData(updatedEmp, updateId)
                );

                break;


            case 5:

                System.out.print("Enter Employee ID to delete: ");
                int deleteId = sc.nextInt();

                String deleteMsg = service.deleteData(deleteId);

                System.out.println(deleteMsg);

                break;


            case 6:

                System.out.println("Thank you!");

                break;


            default:

                System.out.println("Invalid choice!");

            }

        } while (choice != 6);

        sc.close();

    }
}
