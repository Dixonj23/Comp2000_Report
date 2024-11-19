package com.example.comp2000cw1.ui.employee;

public class Employee {
        int imageResId;  // Image resource ID
        String name;    // Title text
        String jobtitle;

        String department;

        public Employee(int imageResId, String name, String jobtitle, String department){
            this.imageResId = imageResId;
            this.name = name;
            this.jobtitle = jobtitle;
            this.department = department;

        }

    public int getImageId() {
        return imageResId;
    }

    public String getName() {
        return name;
    }

    public String getJobtitle() {
        return jobtitle;
    }

    public String getDepartment() {
        return department;
    }



    }

