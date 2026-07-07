package com.foodapp.daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.foodapp.dao.OrderDAO;
import com.foodapp.dbutil.DBConnection;
import com.foodapp.model.Order;

/*
 * ==========================================================
 * Class Name : OrderDAOImpl
 * Purpose    : Implements all database operations
 *              related to the orders table.
 * ==========================================================
 */

public class OrderDAOImpl implements OrderDAO {

    // Database Connection
    private Connection con;

    // Constructor
    public OrderDAOImpl() {
        con = DBConnection.getConnection();
    }

    /*
     * Add a new Order
     */
    @Override
    public int addOrder(Order order) {

        int generatedOrderId = 0;

        String query = "INSERT INTO orders(user_id, order_date, total_amount, order_status, payment_mode, delivery_address) VALUES (?, ?, ?, ?, ?, ?)";

        try {

            PreparedStatement pstmt = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

            pstmt.setInt(1, order.getUserId());
            pstmt.setTimestamp(2, order.getOrderDate());
            pstmt.setDouble(3, order.getTotalAmount());
            pstmt.setString(4, order.getOrderStatus());
            pstmt.setString(5, order.getPaymentMode());
            pstmt.setString(6, order.getDeliveryAddress());

            int rows = pstmt.executeUpdate();

            if (rows > 0) {

                ResultSet rs = pstmt.getGeneratedKeys();

                if (rs.next()) {

                    generatedOrderId = rs.getInt(1);

                }

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return generatedOrderId;
    }

    /*
     * Get Order by ID
     */
    @Override
    public Order getOrderById(int orderId) {

        Order order = null;

        String query = "SELECT * FROM orders WHERE order_id=?";

        try {

            PreparedStatement pstmt = con.prepareStatement(query);

            pstmt.setInt(1, orderId);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                order = new Order();

                order.setOrderId(rs.getInt("order_id"));
                order.setUserId(rs.getInt("user_id"));
                order.setOrderDate(rs.getTimestamp("order_date"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setOrderStatus(rs.getString("order_status"));
                order.setPaymentMode(rs.getString("payment_mode"));
                order.setDeliveryAddress(rs.getString("delivery_address"));

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return order;
    }

    /*
     * Get Orders by User ID
     */
    @Override
    public List<Order> getOrdersByUserId(int userId) {

        List<Order> orders = new ArrayList<>();

        String query = "SELECT * FROM orders WHERE user_id=?";

        try {

            PreparedStatement pstmt = con.prepareStatement(query);

            pstmt.setInt(1, userId);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                Order order = new Order();

                order.setOrderId(rs.getInt("order_id"));
                order.setUserId(rs.getInt("user_id"));
                order.setOrderDate(rs.getTimestamp("order_date"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setOrderStatus(rs.getString("order_status"));
                order.setPaymentMode(rs.getString("payment_mode"));
                order.setDeliveryAddress(rs.getString("delivery_address"));

                orders.add(order);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return orders;
    }

    /*
     * Get All Orders
     */
    @Override
    public List<Order> getAllOrders() {

        List<Order> orders = new ArrayList<>();

        String query = "SELECT * FROM orders";

        try {

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {

                Order order = new Order();

                order.setOrderId(rs.getInt("order_id"));
                order.setUserId(rs.getInt("user_id"));
                order.setOrderDate(rs.getTimestamp("order_date"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setOrderStatus(rs.getString("order_status"));
                order.setPaymentMode(rs.getString("payment_mode"));
                order.setDeliveryAddress(rs.getString("delivery_address"));

                orders.add(order);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return orders;
    }

    /*
     * Update Order Status
     */
    @Override
    public boolean updateOrderStatus(int orderId, String orderStatus) {

        String query = "UPDATE orders SET order_status=? WHERE order_id=?";

        try {

            PreparedStatement pstmt = con.prepareStatement(query);

            pstmt.setString(1, orderStatus);

            pstmt.setInt(2, orderId);

            int rows = pstmt.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }

    /*
     * Delete Order
     */
    @Override
    public boolean deleteOrder(int orderId) {

        String query = "DELETE FROM orders WHERE order_id=?";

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