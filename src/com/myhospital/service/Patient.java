package com.myhospital.service;

import java.sql.Date;

public class Patient {
    private int patientID;
    private String name;
    private Date dob;
    private String gender;
    private String address;
    private String phone;
    private String email;
    private String medicalHistory;
    private String password;

    // Constructor, getters, and setters

    public Patient(int patientID, String name, Date dob, String gender, String address, String phone, String email, String medicalHistory, String password) {
        this.patientID = patientID;
        this.name = name;
        this.dob = dob;
        this.gender = gender;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.medicalHistory = medicalHistory;
        this.password = password;
    }

    public int getPatientID() { return patientID; }
    public String getName() { return name; }
    public Date getDob() { return dob; }
    public String getGender() { return gender; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getMedicalHistory() { return medicalHistory; }
    public String getPassword() { return password; }
}
