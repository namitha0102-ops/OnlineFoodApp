package com.foodapp.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.foodapp.dao.OrderItemDAO;
import com.foodapp.dbutil.DBConnection;
import com.foodapp.model.OrderItem;

/*
 * ==========================================================
 * Class Name : OrderItemDAOImpl
 * Purpose    : Implements all database operations
 *              related to the order_item table.
 * ==========================================================
 */

public class OrderItemDAOImpl implements OrderItemDAO {

    // Database Connection
    private Connection con;

    // Constructor
    public OrderItemDAOImpl() {

        con = DBConnection.getConnection();

    }

    /*
     * Add one item into order_item table
     */
    @Override
    public boolean addOrderItem(OrderItem orderItem) {

        String query = "INSERT INTO order_item(order_id, menu_id, quantity, price) VALUES (?, ?, ?, ?)";

        try {

            PreparedStatement pstmt = con.prepareStatement(query);

            pstmt.setInt(1, orderItem.getOrderId());
            pstmt.setInt(2, orderItem.getMenuId());
            pstmt.setInt(3, orderItem.getQuantity());
            pstmt.setDouble(4, orderItem.getPrice());

            int rows = pstmt.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }

    /*
     * Get all items of a particular order
     */
    @Override
    public List<OrderItem> getOrderItemsByOrderId(int orderId) {

        List<OrderItem> orderItems = new ArrayList<>();

        String query = "SELECT * FROM order_item WHERE order_id=?";

        try {

            PreparedStatement pstmt = con.prepareStatement(query);

            pstmt.setInt(1, orderId);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                OrderItem item = new OrderItem();

                item.setOrderItemId(rs.getInt("order_item_id"));
                item.setOrderId(rs.getInt("order_id"));
                item.setMenuId(rs.getInt("menu_id"));
                item.setQuantity(rs.getInt("quantity"));
                item.setPrice(rs.getDouble("price"));

                orderItems.add(item);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return orderItems;
    }

    /*
     * Delete all items of an order
     */
    @Override
    public boolean deleteOrderItems(int orderId) {

        String query = "DELETE FROM order_item WHERE order_id=?";

        try {

            PreparedStatement pstmt = con.prepareStatement(query);

            pstmt.setInt(1, orderId);

            int rows = pstmt.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }

}