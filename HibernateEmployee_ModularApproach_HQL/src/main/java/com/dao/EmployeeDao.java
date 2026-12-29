
package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

import com.entity.Employee;

public class EmployeeDao {

    public String insertData(Employee e) {

        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Employee.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();

        Transaction tr = ss.beginTransaction();

        ss.persist(e);

        tr.commit();

        ss.close();
        sf.close();

        return "Employee inserted successfully";
    }

    public List<Employee> fetchAllData() {

        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Employee.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();

        Query<Employee> query =
                ss.createQuery("from Employee", Employee.class);

        List<Employee> list = query.list();

        ss.close();
        sf.close();

        return list;
    }

    public Employee getSingleData(int empId) {

        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Employee.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();

        Query<Employee> query =
                ss.createQuery(
                        "from Employee where empId = :id",
                        Employee.class
                );

        query.setParameter("id", empId);

        Employee e = query.uniqueResult();

        ss.close();
        sf.close();

        return e;
    }

    public String updateData(Employee e, int empId) {

        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Employee.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();

        Transaction tr = ss.beginTransaction();

        MutationQuery query = ss.createMutationQuery(
                "update Employee set "
                + "firstName = :fn, "
                + "lastName = :ln, "
                + "email = :email, "
                + "phone = :phone, "
                + "gender = :gender, "
                + "dateOfBirth = :dob, "
                + "department = :dept, "
                + "designation = :desig, "
                + "salary = :salary, "
                + "joiningDate = :jdate, "
                + "employmentType = :etype, "
                + "city = :city, "
                + "state = :state, "
                + "status = :status "
                + "where empId = :id"
        );

        query.setParameter("fn", e.getFirstName());
        query.setParameter("ln", e.getLastName());
        query.setParameter("email", e.getEmail());
        query.setParameter("phone", e.getPhone());
        query.setParameter("gender", e.getGender());
        query.setParameter("dob", e.getDateOfBirth());
        query.setParameter("dept", e.getDepartment());
        query.setParameter("desig", e.getDesignation());
        query.setParameter("salary", e.getSalary());
        query.setParameter("jdate", e.getJoiningDate());
        query.setParameter("etype", e.getEmploymentType());
        query.setParameter("city", e.getCity());
        query.setParameter("state", e.getState());
        query.setParameter("status", e.getStatus());
        query.setParameter("id", empId);

        int result = query.executeUpdate();

        tr.commit();

        ss.close();
        sf.close();

        if (result > 0) {
            return "Employee updated successfully";
        } else {
            return "Employee ID not found";
        }
    }

    public String deleteData(int empId) {

        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Employee.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();

        Transaction tr = ss.beginTransaction();

        MutationQuery query = ss.createMutationQuery(
                "delete from Employee where empId = :id"
        );

        query.setParameter("id", empId);

        int result = query.executeUpdate();

        tr.commit();

        ss.close();
        sf.close();

        if (result > 0) {
            return "Employee deleted successfully";
        } else {
            return "Employee ID not found";
        }
    }
}
