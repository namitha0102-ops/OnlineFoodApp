package com.foodapp.model;

/*
 * ==========================================================
 * Class Name : CartItem
 * Purpose    : Represents a single item in the shopping cart.
 *              It stores the selected menu item along with
 *              its quantity.
 * ==========================================================
 */

public class CartItem {

    // Menu object containing all food details
    private Menu menu;

    // Quantity selected by the user
    private int quantity;

    // ==========================
    // Default Constructor
    // ==========================

    public CartItem() {

    }

    // ==========================
    // Parameterized Constructor
    // ==========================

    public CartItem(Menu menu, int quantity) {
        this.menu = menu;
        this.quantity = quantity;
    }

    // ==========================
    // Getter and Setter Methods
    // ==========================

    public Menu getMenu() {
        return menu;
    }

    public void setMenu(Menu menu) {
        this.menu = menu;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // ==========================
    // Calculate Total Price
    // ==========================

    public double getTotalPrice() {
        return menu.getPrice() * quantity;
    }

    // ==========================
    // toString() Method
    // ==========================

    @Override
    public String toString() {
        return "CartItem [menu=" + menu +
               ", quantity=" + quantity + "]";
    }

}