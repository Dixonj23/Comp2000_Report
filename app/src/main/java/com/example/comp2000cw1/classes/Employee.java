package com.example.comp2000cw1.classes;

import java.util.Date;

public class Employee {
    private int id;
    private String firstname;
    private String lastname;
    private String email;
    private String department;
    private int salary;
    private String joiningdate;

    public Employee(int id, String firstname, String lastname, String email, String department, int salary, String joiningdate) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.joiningdate = joiningdate;
    }


    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFirstname() { return firstname; }
    public void setFirstname(String firstname) { this.firstname = firstname; }
    public String getLastname() { return lastname; }
    public void setLastname(String lastname) { this.lastname = lastname; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email;}
    public String getDepartment() { return department;}
    public void setDepartment(String department) { this.department = department;}
    public int getSalary() { return salary;}
    public void setSalary(int salary) { this.salary = salary;}
    public String getJoiningdate() { return joiningdate;}
    public void setJoiningdate(String joiningdate) { this.joiningdate = joiningdate;}
}

