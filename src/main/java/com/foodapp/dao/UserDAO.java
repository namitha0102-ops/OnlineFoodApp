package com.foodapp.dao;

import java.util.List;

import com.foodapp.model.User;

/*
 * ==========================================================
 * Interface Name : UserDAO
 * Purpose : Declares all database operations related to User.
 * ==========================================================
 */

public interface UserDAO {

    // Register a new user
    int addUser(User user);

    // Login Validation
    User validateUser(String email, String password);

    // Get user by ID
    User getUserById(int userId);

    // Get user by Email
    User getUserByEmail(String email);

    // Get all users
    List<User> getAllUsers();

    // Update user
    int updateUser(User user);

    // Delete user
    int deleteUser(int userId);

}
