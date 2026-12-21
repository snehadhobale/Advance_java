package com.pojo;

public class Student {

    private int id;
    private String name;
    private String email;
    private String phone;
    private int age;
    private String gender;
    private String city;
    private String state;
    private String course;
    private String department;
    private double percentage;
    private String admissionDate;

    public Student() {
    }

    public Student(int id, String name, String email, String phone, int age,
                   String gender, String city, String state, String course,
                   String department, double percentage, String admissionDate) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.age = age;
        this.gender = gender;
        this.city = city;
        this.state = state;
        this.course = course;
        this.department = department;
        this.percentage = percentage;
        this.admissionDate = admissionDate;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public double getPercentage() { return percentage; }
    public void setPercentage(double percentage) { this.percentage = percentage; }

    public String getAdmissionDate() { return admissionDate; }
    public void setAdmissionDate(String admissionDate) {
        this.admissionDate = admissionDate;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + "'" +
                ", email='" + email + "'" +
                ", phone='" + phone + "'" +
                ", age=" + age +
                ", gender='" + gender + "'" +
                ", city='" + city + "'" +
                ", state='" + state + "'" +
                ", course='" + course + "'" +
                ", department='" + department + "'" +
                ", percentage=" + percentage +
                ", admissionDate='" + admissionDate + "'" +
                '}';
    }
}
