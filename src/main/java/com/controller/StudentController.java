package com.controller;

import java.sql.SQLException;
import java.util.List;

import com.pojo.Student;
import com.service.StudentService;

public class StudentController {

    private final StudentService service = new StudentService();

    public void insertStudent(Student student) throws SQLException {
        if (service.insertStudent(student)) {
            System.out.println("Student inserted successfully.");
        } else {
            System.out.println("Student was not inserted.");
        }
    }

    public void updateStudent(Student student) throws SQLException {
        if (service.updateStudent(student)) {
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("Student ID was not found; nothing updated.");
        }
    }

    public void deleteStudent(int id) throws SQLException {
        if (service.deleteStudent(id)) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student ID was not found.");
        }
    }

    public void getAllStudents() throws SQLException {
        List<Student> students = service.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        for (Student student : students) {
            System.out.println(student);
        }
    }

    public void getSingleStudent(int id) throws SQLException {
        Student student = service.getSingleStudent(id);
        if (student == null) {
            System.out.println("Student not found.");
        } else {
            System.out.println(student);
        }
    }
}
