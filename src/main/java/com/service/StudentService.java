package com.service;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

import com.dao.StudentDao;
import com.pojo.Student;

public class StudentService {

    private final StudentDao dao = new StudentDao();

    public boolean insertStudent(Student student) throws SQLException {
        validateStudent(student);
        if (dao.getSingleStudent(student.getId()) != null) {
            throw new IllegalArgumentException("Student ID already exists.");
        }
        return dao.insertStudent(student) == 1;
    }

    public boolean updateStudent(Student student) throws SQLException {
        validateStudent(student);
        if (dao.getSingleStudent(student.getId()) == null) {
            return false;
        }
        return dao.updateStudent(student) == 1;
    }

    public boolean deleteStudent(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be greater than zero.");
        }
        return dao.deleteStudent(id) == 1;
    }

    public List<Student> getAllStudents() throws SQLException {
        return dao.getAllStudents();
    }

    public Student getSingleStudent(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be greater than zero.");
        }
        return dao.getSingleStudent(id);
    }

    private void validateStudent(Student s) {
        if (s == null) {
            throw new IllegalArgumentException("Student details cannot be null.");
        }
        if (s.getId() <= 0) {
            throw new IllegalArgumentException("ID must be greater than zero.");
        }
        requireText(s.getName(), "Name");
        requireText(s.getEmail(), "Email");
        requireText(s.getPhone(), "Phone");
        requireText(s.getGender(), "Gender");
        requireText(s.getCity(), "City");
        requireText(s.getState(), "State");
        requireText(s.getCourse(), "Course");
        requireText(s.getDepartment(), "Department");

        if (!s.getEmail().contains("@")) {
            throw new IllegalArgumentException("Enter a valid email address.");
        }
        if (!s.getPhone().matches("[0-9]{10,15}")) {
            throw new IllegalArgumentException("Phone must contain 10 to 15 digits.");
        }
        if (s.getAge() < 1 || s.getAge() > 120) {
            throw new IllegalArgumentException("Age must be between 1 and 120.");
        }
        if (s.getPercentage() < 0 || s.getPercentage() > 100) {
            throw new IllegalArgumentException("Percentage must be between 0 and 100.");
        }
        try {
            LocalDate.parse(s.getAdmissionDate());
        } catch (DateTimeParseException | NullPointerException ex) {
            throw new IllegalArgumentException(
                    "Admission date must use yyyy-MM-dd format.");
        }
    }

    private void requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " cannot be empty.");
        }
    }
}
