package com.foodapp.dao;

import java.util.List;

import com.foodapp.model.Restaurant;

/*
 * ==========================================================
 * Interface Name : RestaurantDAO
 * Purpose : Declares all database operations
 *           related to Restaurant.
 * ==========================================================
 */

public interface RestaurantDAO {

    // Add a new restaurant
    int addRestaurant(Restaurant restaurant);

    // Get restaurant by restaurant ID
    Restaurant getRestaurantById(int restaurantId);

    // Get all restaurants
    List<Restaurant> getAllRestaurants();

    // Update restaurant details
    int updateRestaurant(Restaurant restaurant);

    // Delete restaurant
    int deleteRestaurant(int restaurantId);

}