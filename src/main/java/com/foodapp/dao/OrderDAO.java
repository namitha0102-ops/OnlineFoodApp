package com.foodapp.dao;

import java.util.List;

import com.foodapp.model.Order;

/*
 * ==========================================================
 * Interface Name : OrderDAO
 * Purpose        : Contains all database operations
 *                  related to the Order table.
 * ==========================================================
 */

public interface OrderDAO {

    /*
     * Add a new order into the database.
     * Returns the generated orderId.
     */
    int addOrder(Order order);

    /*
     * Get a single order using orderId.
     */
    Order getOrderById(int orderId);

    /*
     * Get all orders placed by a particular user.
     */
    List<Order> getOrdersByUserId(int userId);

    /*
     * Get all orders.
     */
    List<Order> getAllOrders();

    /*
     * Update the status of an order.
     * Example:
     * Pending -> Preparing
     */
    boolean updateOrderStatus(int orderId, String orderStatus);

    /*
     * Delete an order.
     */
    boolean deleteOrder(int orderId);

}