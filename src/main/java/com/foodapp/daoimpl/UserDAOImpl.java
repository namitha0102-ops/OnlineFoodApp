package com.foodapp.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.foodapp.dao.UserDAO;
import com.foodapp.dbutil.DBConnection;
import com.foodapp.model.User;

/*
 * ==========================================================
 * Class Name : UserDAOImpl
 * Purpose    : Implements all methods of UserDAO interface.
 *              This class communicates with the MySQL database.
 * ==========================================================
 */

public class UserDAOImpl implements UserDAO {

    // Connection object used to communicate with the database
    private Connection connection;

    // Constructor
    // This constructor is automatically called whenever an object
    // of UserDAOImpl is created.
    public UserDAOImpl() {

        connection = DBConnection.getConnection();

        System.out.println("Connection object = " + connection);
    }

    // ==========================================================
    // SQL Queries
    // ==========================================================

    private final String INSERT_USER =
            "INSERT INTO user(full_name,email,password,phone,address) VALUES(?,?,?,?,?)";

    private final String GET_USER_BY_ID =
            "SELECT * FROM user WHERE user_id=?";

    private final String GET_USER_BY_EMAIL =
            "SELECT * FROM user WHERE email=?";

    private final String GET_ALL_USERS =
            "SELECT * FROM user";

    private final String UPDATE_USER =
            "UPDATE user SET full_name=?, email=?, password=?, phone=?, address=? WHERE user_id=?";

    private final String DELETE_USER =
            "DELETE FROM user WHERE user_id=?";

    private final String VALIDATE_USER =
            "SELECT * FROM user WHERE email=? AND password=?";

    // ==========================================================
    // Add User
    // ==========================================================

    @Override
    public int addUser(User user) {

        int rowsAffected = 0;

        try {

            PreparedStatement ps = connection.prepareStatement(INSERT_USER);

            ps.setString(1, user.getFullName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getPhone());
            ps.setString(5, user.getAddress());

            rowsAffected = ps.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return rowsAffected;
    }

    // ==========================================================
    // Login Validation
    // ==========================================================

    @Override
    public User validateUser(String email, String password) {

        User user = null;

        try {

            PreparedStatement ps = connection.prepareStatement(VALIDATE_USER);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                user = new User();

                user.setUserId(rs.getInt("user_id"));
                user.setFullName(rs.getString("full_name"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setPhone(rs.getString("phone"));
                user.setAddress(rs.getString("address"));
                user.setCreatedAt(rs.getTimestamp("created_at"));

            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return user;
    }

    // ==========================================================
    // Get User By ID
    // ==========================================================

    @Override
    public User getUserById(int userId) {

        User user = null;

        try {

            PreparedStatement ps = connection.prepareStatement(GET_USER_BY_ID);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                user = new User();

                user.setUserId(rs.getInt("user_id"));
                user.setFullName(rs.getString("full_name"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setPhone(rs.getString("phone"));
                user.setAddress(rs.getString("address"));
                user.setCreatedAt(rs.getTimestamp("created_at"));

            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return user;
    }

    // ==========================================================
    // Get User By Email
    // ==========================================================

    @Override
    public User getUserByEmail(String email) {

        User user = null;

        try {

            PreparedStatement ps = connection.prepareStatement(GET_USER_BY_EMAIL);

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                user = new User();

                user.setUserId(rs.getInt("user_id"));
                user.setFullName(rs.getString("full_name"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setPhone(rs.getString("phone"));
                user.setAddress(rs.getString("address"));
                user.setCreatedAt(rs.getTimestamp("created_at"));

            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return user;
    }

    // ==========================================================
    // Get All Users
    // ==========================================================

    @Override
    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();

        try {

            PreparedStatement ps = connection.prepareStatement(GET_ALL_USERS);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                User user = new User();

                user.setUserId(rs.getInt("user_id"));
                user.setFullName(rs.getString("full_name"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setPhone(rs.getString("phone"));
                user.setAddress(rs.getString("address"));
                user.setCreatedAt(rs.getTimestamp("created_at"));

                users.add(user);

            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return users;
    }

    // ==========================================================
    // Update User
    // ==========================================================

    @Override
    public int updateUser(User user) {

        int rowsAffected = 0;

        try {

            PreparedStatement ps = connection.prepareStatement(UPDATE_USER);

            ps.setString(1, user.getFullName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getPhone());
            ps.setString(5, user.getAddress());
            ps.setInt(6, user.getUserId());

            rowsAffected = ps.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return rowsAffected;
    }

    // ==========================================================
    // Delete User
    // ==========================================================

    @Override
    public int deleteUser(int userId) {

        int rowsAffected = 0;

        try {

            PreparedStatement ps = connection.prepareStatement(DELETE_USER);

            ps.setInt(1, userId);

            rowsAffected = ps.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return rowsAffected;
    }

}