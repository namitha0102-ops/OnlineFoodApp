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
 * Class Name : UpdateCartServlet
 * Purpose    : Updates the quantity of an item in the cart.
 * ==========================================================
 */

@WebServlet("/updateCart")
public class UpdateCartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Get menuId from the form
        int menuId = Integer.parseInt(request.getParameter("menuId"));

        // Get updated quantity from the form
        int quantity = Integer.parseInt(request.getParameter("quantity"));

        // Get user session
        HttpSession session = request.getSession();

        // Get cart from session
        Cart cart = (Cart) session.getAttribute("cart");

        // Update quantity if cart exists
        if (cart != null) {

            cart.updateItem(menuId, quantity);

        }

        // Redirect back to cart page
        response.sendRedirect("cart.jsp");

    }

}