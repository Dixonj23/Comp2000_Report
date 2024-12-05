package com.example.comp2000cw1.users;

public class User {
    int UserID;
    String Username;
    String Password;
    String Role;
    int notifications;
    int EmployeeID;

    public User(String username, String password, String role, int notif, int employeeid) {
        this.Username = username;
        this.Password = password;
        this.Role = role;
        this.notifications = notif;
        this.EmployeeID = employeeid;
    }

    public int getUserID() {return UserID;}
    public void setUserID(int userID) {UserID = userID;}
    public String getUsername() {return Username;}
    public void setUsername(String username) {Username = username;}
    public String getPassword() {return Password;}
    public void setPassword(String password) {Password = password;}
    public String getRole() {return Role;}
    public void setRole(String role) {Role = role;}
    public int getNotifications() {return notifications;}
    public void setNotifications(int notifications) {this.notifications = notifications;}

    public int getEmployeeID() {return EmployeeID;}
    public void setEmployeeID(int employeeID) {EmployeeID = employeeID;}
}
