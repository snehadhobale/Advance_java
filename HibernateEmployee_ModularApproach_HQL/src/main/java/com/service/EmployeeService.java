
package com.service;

import java.util.List;

import com.dao.EmployeeDao;
import com.entity.Employee;

public class EmployeeService {

    EmployeeDao dao = new EmployeeDao();

    public String insertData(Employee e) {

        String msg = dao.insertData(e);

        return msg;
    }
    
    public List<Employee> fetchAllData() {

        List<Employee> list = dao.fetchAllData();

        return list;
    }


    public Employee getSingleData(int empId) {

        Employee e = dao.getSingleData(empId);

        return e;
    }

    public String updateData(Employee e, int empId) {

        String msg = dao.updateData(e, empId);

        return msg;
    }


    public String deleteData(int empId) {

        String msg = dao.deleteData(empId);

        return msg;
    }
}
