package com.dao;

import org.hibernate.cfg.Configuration;
import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.entity.Student;


public class StudentDao {
	public String InsertData(Student s) {
		
		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Student.class);
		
		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		
		ss.persist(s);
		tr.commit();
		ss.close();
		
		return "Inserted...!";
		
	}
	
	public String deleteData(int studId) {
		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Student.class);
		
		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		
		Student s = ss.get(Student.class , studId);
		ss.remove(s);
		tr.commit();
		ss.close();
		
		return "deleted...!";
	}
	
	public String updateData(Student s, int studId) {
		
		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Student.class);
		
		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		
		Student stud = ss.get(Student.class, studId);
		
		stud.setName(s.getName());
		stud.setCity(s.getCity());
		stud.setAge(s.getAge());
		
		ss.merge(s);
		tr.commit();
		ss.close();
		
		return "updated...!" ;
	}
	

}
