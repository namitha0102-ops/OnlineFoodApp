package com.foodapp.model;

/*
 * ==========================================================
 * Class Name : OrderItem
 * Purpose    : Represents one item in an order.
 *              This class matches the order_item table.
 * ==========================================================
 */

public class OrderItem {

    // Primary Key
    private int orderItemId;

    // Foreign Key -> Orders Table
    private int orderId;

    // Foreign Key -> Menu Table
    private int menuId;

    // Quantity Ordered
    private int quantity;

    // Price of One Item
    private double price;

    // ==========================
    // Default Constructor
    // ==========================

    public OrderItem() {

    }

    // ==========================
    // Parameterized Constructor
    // ==========================

    public OrderItem(int orderItemId, int orderId, int menuId,
            int quantity, double price) {

        this.orderItemId = orderItemId;
        this.orderId = orderId;
        this.menuId = menuId;
        this.quantity = quantity;
        this.price = price;
    }

    // ==========================
    // Getters and Setters
    // ==========================

    public int getOrderItemId() {
        return orderItemId;
    }

    public void setOrderItemId(int orderItemId) {
        this.orderItemId = orderItemId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getMenuId() {
        return menuId;
    }

    public void setMenuId(int menuId) {
        this.menuId = menuId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // ==========================
    // toString()
    // ==========================

    @Override
    public String toString() {

        return "OrderItem [orderItemId=" + orderItemId
                + ", orderId=" + orderId
                + ", menuId=" + menuId
                + ", quantity=" + quantity
                + ", price=" + price + "]";
    }

}