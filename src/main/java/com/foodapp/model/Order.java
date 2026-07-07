package com.foodapp.model;

import java.sql.Timestamp;

/*
 * ==========================================================
 * Class Name : Order
 * Purpose    : Represents an order placed by a user.
 *              This class matches the 'order' table.
 * ==========================================================
 */

public class Order {

    // Primary Key
    private int orderId;

    // Foreign Key (User Table)
    private int userId;

    // Date and Time of Order
    private Timestamp orderDate;

    // Total Bill Amount
    private double totalAmount;

    // Order Status
    private String orderStatus;

    // Payment Method
    private String paymentMode;

    // Delivery Address
    private String deliveryAddress;

    // ==========================
    // Default Constructor
    // ==========================

    public Order() {

    }

    // ==========================
    // Parameterized Constructor
    // ==========================

    public Order(int orderId, int userId, Timestamp orderDate,
                 double totalAmount, String orderStatus,
                 String paymentMode, String deliveryAddress) {

        this.orderId = orderId;
        this.userId = userId;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
        this.paymentMode = paymentMode;
        this.deliveryAddress = deliveryAddress;
    }

    // ==========================
    // Getter and Setter Methods
    // ==========================

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public Timestamp getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Timestamp orderDate) {
        this.orderDate = orderDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    // ==========================
    // toString() Method
    // ==========================

    @Override
    public String toString() {
        return "Order [orderId=" + orderId +
                ", userId=" + userId +
                ", orderDate=" + orderDate +
                ", totalAmount=" + totalAmount +
                ", orderStatus=" + orderStatus +
                ", paymentMode=" + paymentMode +
                ", deliveryAddress=" + deliveryAddress + "]";
    }
}