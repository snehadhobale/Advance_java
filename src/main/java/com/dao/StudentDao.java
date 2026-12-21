package com.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.db.DBConnection;
import com.pojo.Student;

public class StudentDao {

    public int insertStudent(Student student) throws SQLException {
        String sql = "INSERT INTO student1 "
                + "(id, name, email, phone, age, gender, city, state, "
                + "course, department, percentage, admissionDate) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, student.getId());
            ps.setString(2, student.getName());
            ps.setString(3, student.getEmail());
            ps.setString(4, student.getPhone());
            ps.setInt(5, student.getAge());
            ps.setString(6, student.getGender());
            ps.setString(7, student.getCity());
            ps.setString(8, student.getState());
            ps.setString(9, student.getCourse());
            ps.setString(10, student.getDepartment());
            ps.setDouble(11, student.getPercentage());
            ps.setDate(12, toSqlDate(student.getAdmissionDate()));
            return ps.executeUpdate();
        }
    }

    public int updateStudent(Student student) throws SQLException {
        String sql = "UPDATE student1 SET name=?, email=?, phone=?, age=?, "
                + "gender=?, city=?, state=?, course=?, department=?, "
                + "percentage=?, admissionDate=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getPhone());
            ps.setInt(4, student.getAge());
            ps.setString(5, student.getGender());
            ps.setString(6, student.getCity());
            ps.setString(7, student.getState());
            ps.setString(8, student.getCourse());
            ps.setString(9, student.getDepartment());
            ps.setDouble(10, student.getPercentage());
            ps.setDate(11, toSqlDate(student.getAdmissionDate()));
            ps.setInt(12, student.getId());

            return ps.executeUpdate();
        }
    }

    public int deleteStudent(int id) throws SQLException {
        String sql = "DELETE FROM student1 WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }

    public List<Student> getAllStudents() throws SQLException {
        String sql = "SELECT * FROM student1 ORDER BY id";
        List<Student> students = new ArrayList<Student>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                students.add(mapStudent(rs));
            }
        }
        return students;
    }

    public Student getSingleStudent(int id) throws SQLException {
        String sql = "SELECT * FROM student1 WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapStudent(rs);
                }
            }
        }
        return null;
    }

    private Student mapStudent(ResultSet rs) throws SQLException {
        Student student = new Student();
        student.setId(rs.getInt("id"));
        student.setName(rs.getString("name"));
        student.setEmail(rs.getString("email"));
        student.setPhone(rs.getString("phone"));
        student.setAge(rs.getInt("age"));
        student.setGender(rs.getString("gender"));
        student.setCity(rs.getString("city"));
        student.setState(rs.getString("state"));
        student.setCourse(rs.getString("course"));
        student.setDepartment(rs.getString("department"));
        student.setPercentage(rs.getDouble("percentage"));

        Date admissionDate = rs.getDate("admissionDate");
        student.setAdmissionDate(
                admissionDate == null ? null : admissionDate.toString());
        return student;
    }

    private Date toSqlDate(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return Date.valueOf(value.trim());
    }

}
