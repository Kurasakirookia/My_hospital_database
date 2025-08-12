package com.myhospital.service;

import java.sql.Date;

public class Admin {
    private int adminID;
    private String name;
    private Date dob;
    private String email;
    private String password;

    public Admin(int adminID, String name, Date dob, String email, String password) {
        this.adminID = adminID;
        this.name = name;
        this.dob = dob;
        this.email = email;
        this.password = password;
    }

    // Getters and Setters
    public int getAdminID() {
        return adminID;
    }

    public void setAdminID(int adminID) {
        this.adminID = adminID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getDob() {
        return dob;
    }

    public void setDob(Date dob) {
        this.dob = dob;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
