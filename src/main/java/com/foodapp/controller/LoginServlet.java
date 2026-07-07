package com.foodapp.controller;

import java.io.IOException;

import com.foodapp.dao.UserDAO;
import com.foodapp.daoimpl.UserDAOImpl;
import com.foodapp.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get login details
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Create DAO object
        UserDAO userDAO = new UserDAOImpl();

        // Validate user
        User user = userDAO.validateUser(email, password);

        if (user != null) {

            // Create session
            HttpSession session = request.getSession();
            session.setAttribute("loggedInUser", user);

            // Redirect to home page
            response.sendRedirect("restaurants");

        } else {

            // Invalid login
            response.getWriter().println("<h3>Invalid Email or Password!</h3>");
            response.getWriter().println("<a href='login.jsp'>Try Again</a>");

        }
    }
}