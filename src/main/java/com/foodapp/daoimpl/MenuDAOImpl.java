package com.foodapp.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.foodapp.dao.MenuDAO;
import com.foodapp.dbutil.DBConnection;
import com.foodapp.model.Menu;

/*
 * ==========================================================
 * Class Name : MenuDAOImpl
 * Purpose    : Implements all methods of MenuDAO interface
 *              and performs database operations.
 * ==========================================================
 */

public class MenuDAOImpl implements MenuDAO {

    // Database Connection
    private Connection connection;

    // Constructor
    public MenuDAOImpl() {
        connection = DBConnection.getConnection();
    }

    // ==========================================================
    // SQL Queries
    // ==========================================================

    private final String INSERT_MENU =
            "INSERT INTO menu(restaurant_id,item_name,description,price,category,is_available,image_url) VALUES(?,?,?,?,?,?,?)";

    private final String GET_MENU_BY_ID =
            "SELECT * FROM menu WHERE menu_id=?";

    private final String GET_ALL_MENUS =
            "SELECT * FROM menu";

    private final String GET_MENU_BY_RESTAURANT_ID =
            "SELECT * FROM menu WHERE restaurant_id=?";

    private final String UPDATE_MENU =
            "UPDATE menu SET item_name=?, description=?, price=?, category=?, is_available=?, image_url=? WHERE menu_id=?";

    private final String DELETE_MENU =
            "DELETE FROM menu WHERE menu_id=?";

    // ==========================================================
    // Add Menu
    // ==========================================================

    @Override
    public int addMenu(Menu menu) {

        int rows = 0;

        try {

            PreparedStatement ps = connection.prepareStatement(INSERT_MENU);

            ps.setInt(1, menu.getRestaurantId());
            ps.setString(2, menu.getItemName());
            ps.setString(3, menu.getDescription());
            ps.setDouble(4, menu.getPrice());
            ps.setString(5, menu.getCategory());
            ps.setBoolean(6, menu.isAvailable());
            ps.setString(7, menu.getImageUrl());

            rows = ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rows;
    }

    // ==========================================================
    // Get Menu By ID
    // ==========================================================

    @Override
    public Menu getMenuById(int menuId) {

        Menu menu = null;

        try {

            PreparedStatement ps = connection.prepareStatement(GET_MENU_BY_ID);

            ps.setInt(1, menuId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                menu = new Menu();

                menu.setMenuId(rs.getInt("menu_id"));
                menu.setRestaurantId(rs.getInt("restaurant_id"));
                menu.setItemName(rs.getString("item_name"));
                menu.setDescription(rs.getString("description"));
                menu.setPrice(rs.getDouble("price"));
                menu.setCategory(rs.getString("category"));
                menu.setAvailable(rs.getBoolean("is_available"));
                menu.setImageUrl(rs.getString("image_url"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return menu;
    }

    // ==========================================================
    // Get All Menu Items
    // ==========================================================

    @Override
    public List<Menu> getAllMenus() {

        List<Menu> menuList = new ArrayList<>();

        try {

            PreparedStatement ps = connection.prepareStatement(GET_ALL_MENUS);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Menu menu = new Menu();

                menu.setMenuId(rs.getInt("menu_id"));
                menu.setRestaurantId(rs.getInt("restaurant_id"));
                menu.setItemName(rs.getString("item_name"));
                menu.setDescription(rs.getString("description"));
                menu.setPrice(rs.getDouble("price"));
                menu.setCategory(rs.getString("category"));
                menu.setAvailable(rs.getBoolean("is_available"));
                menu.setImageUrl(rs.getString("image_url"));

                menuList.add(menu);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return menuList;
    }

    // ==========================================================
    // Get Menu By Restaurant ID
    // ==========================================================

    @Override
    public List<Menu> getMenuByRestaurantId(int restaurantId) {

        List<Menu> menuList = new ArrayList<>();

        try {

            PreparedStatement ps = connection.prepareStatement(GET_MENU_BY_RESTAURANT_ID);

            ps.setInt(1, restaurantId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Menu menu = new Menu();

                menu.setMenuId(rs.getInt("menu_id"));
                menu.setRestaurantId(rs.getInt("restaurant_id"));
                menu.setItemName(rs.getString("item_name"));
                menu.setDescription(rs.getString("description"));
                menu.setPrice(rs.getDouble("price"));
                menu.setCategory(rs.getString("category"));
                menu.setAvailable(rs.getBoolean("is_available"));
                menu.setImageUrl(rs.getString("image_url"));

                menuList.add(menu);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return menuList;
    }

    // ==========================================================
    // Update Menu
    // ==========================================================

    @Override
    public int updateMenu(Menu menu) {

        int rows = 0;

        try {

            PreparedStatement ps = connection.prepareStatement(UPDATE_MENU);

            ps.setString(1, menu.getItemName());
            ps.setString(2, menu.getDescription());
            ps.setDouble(3, menu.getPrice());
            ps.setString(4, menu.getCategory());
            ps.setBoolean(5, menu.isAvailable());
            ps.setString(6, menu.getImageUrl());
            ps.setInt(7, menu.getMenuId());

            rows = ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rows;
    }

    // ==========================================================
    // Delete Menu
    // ==========================================================

    @Override
    public int deleteMenu(int menuId) {

        int rows = 0;

        try {

            PreparedStatement ps = connection.prepareStatement(DELETE_MENU);

            ps.setInt(1, menuId);

            rows = ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rows;
    }

}