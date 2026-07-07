package com.foodapp.controller;

import java.io.IOException;

import com.foodapp.dao.MenuDAO;
import com.foodapp.daoimpl.MenuDAOImpl;
import com.foodapp.model.Cart;
import com.foodapp.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/*
 * ==========================================================
 * Class Name : AddToCartServlet
 * Purpose    : Adds a selected menu item to the user's cart.
 * ==========================================================
 */

@WebServlet("/addToCart")
public class AddToCartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Create DAO object
    MenuDAO menuDAO = new MenuDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Get menuId from URL
        int menuId = Integer.parseInt(request.getParameter("menuId"));

        // Fetch menu item from database
        Menu menu = menuDAO.getMenuById(menuId);

        // Get user session
        HttpSession session = request.getSession();

        // Get cart from session
        Cart cart = (Cart) session.getAttribute("cart");

        // If cart doesn't exist, create a new one
        if (cart == null) {

            cart = new Cart();

            session.setAttribute("cart", cart);
        }

        // Add menu item to cart
        cart.addItem(menu);

        // Redirect to cart page
        response.sendRedirect("cart.jsp");

    }

}