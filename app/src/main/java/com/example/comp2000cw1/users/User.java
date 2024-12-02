package com.example.comp2000cw1.users;

public class User {
    int UserID;
    String Username;
    String Password;
    int EmployeeID;

    public User(int userid, String username, String password, int employeeid) {
        this.UserID = userid;
        this.Username = username;
        this.Password = password;
        this.EmployeeID = employeeid;
    }

    public int getUserID() {return UserID;}
    public void setUserID(int userID) {UserID = userID;}
    public String getUsername() {return Username;}
    public void setUsername(String username) {Username = username;}
    public String getPassword() {return Password;}
    public void setPassword(String password) {Password = password;}
    public int getEmployeeID() {return EmployeeID;}
    public void setEmployeeID(int employeeID) {EmployeeID = employeeID;}
}
