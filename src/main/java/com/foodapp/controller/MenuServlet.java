package com.foodapp.controller;

import java.io.IOException;
import java.util.List;

import com.foodapp.dao.MenuDAO;
import com.foodapp.daoimpl.MenuDAOImpl;
import com.foodapp.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/*
 * ==========================================================
 * Class Name : MenuServlet
 * Purpose    : Fetches all menu items of a selected restaurant
 *              and forwards them to menu.jsp
 * ==========================================================
 */

@WebServlet("/menu")
public class MenuServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Create DAO Object
    MenuDAO menuDAO = new MenuDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Get restaurantId from URL
        String restaurantId = request.getParameter("restaurantId");

        // Convert String to int
        int id = Integer.parseInt(restaurantId);

        // Fetch menu items of the selected restaurant
        List<Menu> menuList = menuDAO.getMenuByRestaurantId(id);

        // Store menu list in request object
        request.setAttribute("menuList", menuList);

        // Forward to menu.jsp
        RequestDispatcher dispatcher =
                request.getRequestDispatcher("menu.jsp");

        dispatcher.forward(request, response);
    }

}