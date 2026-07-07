package com.foodapp.dao;

import java.util.List;

import com.foodapp.model.OrderItem;

/*
 * ==========================================================
 * Interface Name : OrderItemDAO
 * Purpose        : Contains all database operations
 *                  related to the order_item table.
 * ==========================================================
 */

public interface OrderItemDAO {

    /*
     * Add a new order item.
     */
    boolean addOrderItem(OrderItem orderItem);

    /*
     * Get all items belonging to a particular order.
     */
    List<OrderItem> getOrderItemsByOrderId(int orderId);

    /*
     * Delete all items of an order.
     */
    boolean deleteOrderItems(int orderId);

}