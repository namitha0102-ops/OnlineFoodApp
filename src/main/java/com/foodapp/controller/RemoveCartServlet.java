package com.foodapp.controller;

import java.io.IOException;

import com.foodapp.model.Cart;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/*
 * ==========================================================
 * Class Name : RemoveCartServlet
 * Purpose    : Removes a selected item from the shopping cart.
 * ==========================================================
 */

@WebServlet("/removeCart")
public class RemoveCartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Get menuId from URL
        int menuId = Integer.parseInt(request.getParameter("menuId"));

        // Get the current session
        HttpSession session = request.getSession();

        // Get cart from session
        Cart cart = (Cart) session.getAttribute("cart");

        // Remove item if cart exists
        if (cart != null) {

            cart.removeItem(menuId);

        }

        // Redirect back to cart page
        response.sendRedirect("cart.jsp");
    }
}