package com.foodapp.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.foodapp.dao.UserDAO;
import com.foodapp.dbutil.DBConnection;
import com.foodapp.model.User;

/*
 * ==========================================================
 * Class Name : UserDAOImpl
 * Purpose    : Implements all methods declared in UserDAO.
 * ==========================================================
 */

public class UserDAOImpl implements UserDAO {

    // SQL Queries
    private static final String INSERT_USER =
            "INSERT INTO user(full_name,email,password,phone,address) VALUES(?,?,?,?,?)";

    private static final String GET_USER_BY_ID =
            "SELECT * FROM user WHERE user_id=?";

    private static final String GET_USER_BY_EMAIL =
            "SELECT * FROM user WHERE email=?";

    private static final String GET_ALL_USERS =
            "SELECT * FROM user";

    private static final String UPDATE_USER =
            "UPDATE user SET full_name=?, email=?, password=?, phone=?, address=? WHERE user_id=?";

    private static final String DELETE_USER =
            "DELETE FROM user WHERE user_id=?";

    @Override
    public int addUser(User user) {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(INSERT_USER);

            ps.setString(1, user.getFullName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getPhone());
            ps.setString(5, user.getAddress());

            return ps.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }

    @Override
    public User getUserById(int userId) {

        User user = null;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(GET_USER_BY_ID);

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

        } catch (Exception e) {

            e.printStackTrace();
        }

        return user;
    }

    @Override
    public User getUserByEmail(String email) {

        User user = null;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(GET_USER_BY_EMAIL);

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

        } catch (Exception e) {

            e.printStackTrace();
        }

        return user;
    }

    @Override
    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(GET_ALL_USERS);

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

        } catch (Exception e) {

            e.printStackTrace();
        }

        return users;
    }

    @Override
    public int updateUser(User user) {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(UPDATE_USER);

            ps.setString(1, user.getFullName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getPhone());
            ps.setString(5, user.getAddress());
            ps.setInt(6, user.getUserId());

            return ps.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }

    @Override
    public int deleteUser(int userId) {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(DELETE_USER);

            ps.setInt(1, userId);

            return ps.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }

}
