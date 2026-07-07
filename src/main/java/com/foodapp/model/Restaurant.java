package com.foodapp.model;



/*
 * ==========================================================
 * Class Name : Restaurant
 * Purpose    : POJO (Plain Old Java Object)
 *              This class represents one row of the
 *              restaurant table in the database.
 * ==========================================================
 */

public class Restaurant {

    // Primary Key
    private int restaurantId;

    // Restaurant Name
    private String restaurantName;

    // Cuisine Type
    private String cuisineType;

    // Restaurant Address
    private String address;

    // Restaurant Phone Number
    private String phone;

    // Restaurant Rating
    private double rating;

   

    // Restaurant Image URL
    private String imageUrl;

    // Restaurant Status
    private boolean active;

  

    // ==========================
    // Default Constructor
    // ==========================

    public Restaurant() {

    }

    // ==========================
    // Parameterized Constructor
    // ==========================

    public Restaurant(int restaurantId,
                      String restaurantName,
                      String cuisineType,
                      String address,
                      String phone,
                      double rating,
                      String imageUrl,
                      boolean active) {

        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
        this.cuisineType = cuisineType;
        this.address = address;
        this.phone = phone;
        this.rating = rating;
       
        this.imageUrl = imageUrl;
        this.active = active;
        
    }

    // ==========================
    // Getter and Setter Methods
    // ==========================

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    public String getCuisineType() {
        return cuisineType;
    }

    public void setCuisineType(String cuisineType) {
        this.cuisineType = cuisineType;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

   

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    
    // ==========================
    // toString() Method
    // ==========================

    @Override
    public String toString() {

        return "Restaurant [restaurantId=" + restaurantId
                + ", restaurantName=" + restaurantName
                + ", cuisineType=" + cuisineType
                + ", address=" + address
                + ", phone=" + phone
                + ", rating=" + rating
                + ", imageUrl=" + imageUrl
                + ", active=" + active + "]";
    }

}
