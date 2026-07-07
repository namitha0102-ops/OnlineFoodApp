package com.foodapp.model;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/*
 * ==========================================================
 * Class Name : Cart
 * Purpose    : Represents the user's shopping cart.
 *              Stores all CartItem objects using HashMap.
 * ==========================================================
 */

public class Cart {

    // Key   -> menuId
    // Value -> CartItem
    private Map<Integer, CartItem> items;

    // ==========================
    // Default Constructor
    // ==========================

    public Cart() {

        items = new HashMap<>();

    }

    // ==========================
    // Add Item to Cart
    // ==========================

    public void addItem(Menu menu) {

        int menuId = menu.getMenuId();

        if (items.containsKey(menuId)) {

            CartItem item = items.get(menuId);

            item.setQuantity(item.getQuantity() + 1);

        } else {

            items.put(menuId, new CartItem(menu, 1));

        }

    }

    // ==========================
    // Update Quantity
    // ==========================

    public void updateItem(int menuId, int quantity) {

        if (items.containsKey(menuId)) {

            if (quantity <= 0) {

                items.remove(menuId);

            } else {

                items.get(menuId).setQuantity(quantity);

            }

        }

    }

    // ==========================
    // Remove Item
    // ==========================

    public void removeItem(int menuId) {

        items.remove(menuId);

    }

    // ==========================
    // Get All Cart Items
    // ==========================

    public Collection<CartItem> getItems() {

        return items.values();

    }

    // ==========================
    // Calculate Total Amount
    // ==========================

    public double getTotalAmount() {

        double total = 0;

        for (CartItem item : items.values()) {

            total += item.getTotalPrice();

        }

        return total;

    }

    // ==========================
    // Clear Cart
    // ==========================

    public void clearCart() {

        items.clear();

    }

}