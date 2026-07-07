package com.foodapp.dao;

import java.util.List;

import com.foodapp.model.Menu;

/*
 * ==========================================================
 * Interface Name : MenuDAO
 * Purpose        : Declares all database operations
 *                  related to Menu.
 * ==========================================================
 */

public interface MenuDAO {

    // Add a new menu item
    int addMenu(Menu menu);

    // Get menu item by Menu ID
    Menu getMenuById(int menuId);

    // Get all menu items
    List<Menu> getAllMenus();

    // Get menu items of a particular restaurant
    List<Menu> getMenuByRestaurantId(int restaurantId);

    // Update menu item
    int updateMenu(Menu menu);

    // Delete menu item
    int deleteMenu(int menuId);

}