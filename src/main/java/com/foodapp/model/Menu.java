package com.foodapp.model;

/*
 * ==========================================================
 * Class Name : Menu
 * Purpose    : POJO (Plain Old Java Object)
 *              Represents one row of the menu table.
 * ==========================================================
 */

public class Menu {

    // Primary Key
    private int menuId;

    // Foreign Key (Restaurant ID)
    private int restaurantId;

    // Name of the food item
    private String itemName;

    // Description of the food item
    private String description;

    // Price of the food item
    private double price;

    // Category of the food item
    // Example: Veg, Non-Veg, Beverages, Desserts
    private String category;

    // Availability Status
    private boolean available;

    // Food Image URL
    private String imageUrl;

    // ==========================
    // Default Constructor
    // ==========================

    public Menu() {

    }

    // ==========================
    // Parameterized Constructor
    // ==========================

    public Menu(int menuId,
                int restaurantId,
                String itemName,
                String description,
                double price,
                String category,
                boolean available,
                String imageUrl) {

        this.menuId = menuId;
        this.restaurantId = restaurantId;
        this.itemName = itemName;
        this.description = description;
        this.price = price;
        this.category = category;
        this.available = available;
        this.imageUrl = imageUrl;
    }

    // ==========================
    // Getter and Setter Methods
    // ==========================

    public int getMenuId() {
        return menuId;
    }

    public void setMenuId(int menuId) {
        this.menuId = menuId;
    }

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    // ==========================
    // toString() Method
    // ==========================

    @Override
    public String toString() {

        return "Menu [menuId=" + menuId
                + ", restaurantId=" + restaurantId
                + ", itemName=" + itemName
                + ", description=" + description
                + ", price=" + price
                + ", category=" + category
                + ", available=" + available
                + ", imageUrl=" + imageUrl + "]";
    }

}