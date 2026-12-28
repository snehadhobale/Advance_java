package com.entity;

import jakarta.persistence.*;

@Entity
public class Student {

	@Id
	private int studId;
	private String name;
	private String city;
	private int age;

	public Student() {
		super();
	}

	public Student(int studId, String name, String city, int age) {
		super();
		this.studId = studId;
		this.name = name;
		this.city = city;
		this.age = age;
	}

	public int getStudId() {
		return studId;
	}

	public void setStudId(int studId) {
		this.studId = studId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return "Student [studId=" + studId + ", name=" + name + ", city=" + city + ", age=" + age + "]";
	}

}
