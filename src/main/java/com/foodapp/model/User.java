package com.foodapp.model;

import java.sql.Timestamp;

/*
 * ==========================================================
 * Class Name : User
 * Purpose    : POJO (Plain Old Java Object) / Entity Class
 *              This class represents one record from the
 *              'user' table in the database.
 * ==========================================================
 */
public class User {

    // ==========================
    // Data Members
    // ==========================

    // Primary Key
    private int userId;

    // User Full Name
    private String fullName;

    // User Email
    private String email;

    // User Password
    private String password;

    // User Phone Number
    private String phone;

    // User Address
    private String address;

    // Account Creation Time
    private Timestamp createdAt;

    // ==========================
    // Default Constructor
    // ==========================

    public User() {

    }

    // ==========================
    // Parameterized Constructor
    // ==========================

    public User(int userId, String fullName, String email, String password,
            String phone, String address, Timestamp createdAt) {

        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.address = address;
        this.createdAt = createdAt;
    }

    // ==========================
    // Getters and Setters
    // ==========================

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    // ==========================
    // toString()
    // ==========================

    @Override
    public String toString() {

        return "User [userId=" + userId +
                ", fullName=" + fullName +
                ", email=" + email +
                ", password=" + password +
                ", phone=" + phone +
                ", address=" + address +
                ", createdAt=" + createdAt + "]";
    }

}