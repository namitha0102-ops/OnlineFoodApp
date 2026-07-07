package com.foodapp.controller;

import java.io.IOException;
import java.util.List;

import com.foodapp.dao.RestaurantDAO;
import com.foodapp.daoimpl.RestaurantDAOImpl;
import com.foodapp.model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/*
 * ==========================================================
 * Class Name : RestaurantServlet
 * Purpose    : Fetch all restaurants from database and
 *              send them to home.jsp
 * ==========================================================
 */

@WebServlet("/restaurants")
public class RestaurantServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // DAO Object
    RestaurantDAO restaurantDAO = new RestaurantDAOImpl();

    /*
     * Handles GET request
     * Example URL:
     * http://localhost:8080/OnlineFoodApp/restaurants
     */

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("RestaurantServlet Called");

        List<Restaurant> restaurantList =
                restaurantDAO.getAllRestaurants();

        System.out.println("Restaurant List Size = " + restaurantList.size());

        request.setAttribute("restaurantList", restaurantList);

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("home.jsp");

        dispatcher.forward(request, response);
    }

}