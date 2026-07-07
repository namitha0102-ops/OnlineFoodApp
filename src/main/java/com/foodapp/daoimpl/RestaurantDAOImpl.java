package com.foodapp.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.foodapp.dao.RestaurantDAO;
import com.foodapp.dbutil.DBConnection;
import com.foodapp.model.Restaurant;

/*
 * ==========================================================
 * Class Name : RestaurantDAOImpl
 * Purpose    : Implements all methods of RestaurantDAO
 *              and communicates with MySQL database.
 * ==========================================================
 */

public class RestaurantDAOImpl implements RestaurantDAO {

    // Database Connection
    private Connection connection;

    // Constructor
    public RestaurantDAOImpl() {
        connection = DBConnection.getConnection();
    }

    // ===========================
    // SQL Queries
    // ===========================

    private final String INSERT_RESTAURANT =
            "INSERT INTO restaurant(restaurant_name,cuisine_type,address,phone,rating,delivery_time,image_url,is_active) VALUES(?,?,?,?,?,?,?,?)";

    private final String GET_RESTAURANT_BY_ID =
            "SELECT * FROM restaurant WHERE restaurant_id=?";

    private final String GET_ALL_RESTAURANTS =
            "SELECT * FROM restaurant";

    private final String UPDATE_RESTAURANT =
            "UPDATE restaurant SET restaurant_name=?, cuisine_type=?, address=?, phone=?, rating=?, delivery_time=?, image_url=?, is_active=? WHERE restaurant_id=?";

    private final String DELETE_RESTAURANT =
            "DELETE FROM restaurant WHERE restaurant_id=?";

    // ==========================================================
    // Add Restaurant
    // ==========================================================

    @Override
    public int addRestaurant(Restaurant restaurant) {

        int rows = 0;

        try {

            PreparedStatement ps = connection.prepareStatement(INSERT_RESTAURANT);

            ps.setString(1, restaurant.getRestaurantName());
            ps.setString(2, restaurant.getCuisineType());
            ps.setString(3, restaurant.getAddress());
            ps.setString(4, restaurant.getPhone());
            ps.setDouble(5, restaurant.getRating());
            ps.setString(7, restaurant.getImageUrl());
            ps.setBoolean(8, restaurant.isActive());

            rows = ps.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return rows;
    }

    // ==========================================================
    // Get Restaurant By ID
    // ==========================================================

    @Override
    public Restaurant getRestaurantById(int restaurantId) {

        Restaurant restaurant = null;

        try {

            PreparedStatement ps = connection.prepareStatement(GET_RESTAURANT_BY_ID);

            ps.setInt(1, restaurantId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                restaurant = new Restaurant();

                restaurant.setRestaurantId(rs.getInt("restaurant_id"));
                restaurant.setRestaurantName(rs.getString("restaurant_name"));
                restaurant.setCuisineType(rs.getString("cuisine_type"));
                restaurant.setAddress(rs.getString("address"));
                restaurant.setPhone(rs.getString("phone"));
                restaurant.setRating(rs.getDouble("rating"));
                restaurant.setImageUrl(rs.getString("image_url"));
                restaurant.setActive(rs.getBoolean("is_active"));

            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return restaurant;
    }

    // ==========================================================
    // Get All Restaurants
    // ==========================================================

    @Override
    public List<Restaurant> getAllRestaurants() {

        List<Restaurant> restaurantList = new ArrayList<>();

        try {

            PreparedStatement ps = connection.prepareStatement(GET_ALL_RESTAURANTS);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Restaurant restaurant = new Restaurant();

                restaurant.setRestaurantId(rs.getInt("restaurant_id"));
                restaurant.setRestaurantName(rs.getString("restaurant_name"));
                restaurant.setCuisineType(rs.getString("cuisine_type"));
                restaurant.setAddress(rs.getString("address"));
                restaurant.setPhone(rs.getString("phone"));
                restaurant.setRating(rs.getDouble("rating"));
                restaurant.setImageUrl(rs.getString("image_url"));
                restaurant.setActive(rs.getBoolean("is_active"));

                restaurantList.add(restaurant);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return restaurantList;
    }

    // ==========================================================
    // Update Restaurant
    // ==========================================================

    @Override
    public int updateRestaurant(Restaurant restaurant) {

        int rows = 0;

        try {

            PreparedStatement ps = connection.prepareStatement(UPDATE_RESTAURANT);

            ps.setString(1, restaurant.getRestaurantName());
            ps.setString(2, restaurant.getCuisineType());
            ps.setString(3, restaurant.getAddress());
            ps.setString(4, restaurant.getPhone());
            ps.setDouble(5, restaurant.getRating());
            ps.setString(7, restaurant.getImageUrl());
            ps.setBoolean(8, restaurant.isActive());
            ps.setInt(9, restaurant.getRestaurantId());

            rows = ps.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return rows;
    }

    // ==========================================================
    // Delete Restaurant
    // ==========================================================

    @Override
    public int deleteRestaurant(int restaurantId) {

        int rows = 0;

        try {

            PreparedStatement ps = connection.prepareStatement(DELETE_RESTAURANT);

            ps.setInt(1, restaurantId);

            rows = ps.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return rows;
    }

}