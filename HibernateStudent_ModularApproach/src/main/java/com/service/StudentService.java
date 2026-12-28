
package com.service;

import com.dao.StudentDao;
import com.entity.Student;

public class StudentService {

    // Insert Student
    public String insertData(Student s) {

        StudentDao dao = new StudentDao();

        return dao.InsertData(s);
    }

    // Delete Student
    public String deleteData(int studId) {

        StudentDao dao = new StudentDao();

        return dao.deleteData(studId);
    }

    // Update Student
    public String updateData(Student s, int studId) {

        StudentDao dao = new StudentDao();

        return dao.updateData(s, studId);
    }

}
