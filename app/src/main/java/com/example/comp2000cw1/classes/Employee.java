package com.example.comp2000cw1.classes;

import java.util.Date;

public class Employee {
    private int id;
    private int leaves;
    private String firstname;
    private String lastname;
    private String email;
    private String department;
    private String salary;
    private String joiningdate;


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
    public String getSalary() { return salary;}
    public void setSalary(String salary) { this.salary = salary;}
    public String getJoiningdate() { return joiningdate;}
    public void setJoiningdate(String joiningdate) { this.joiningdate = joiningdate;}
    public int getLeaves() {return leaves;}
    public void setLeaves(int leaves) {this.leaves = leaves;}
}

