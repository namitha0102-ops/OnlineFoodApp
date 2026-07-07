package com.foodapp.controller;

import java.io.IOException;
import java.sql.Timestamp;

import com.foodapp.dao.OrderDAO;
import com.foodapp.dao.OrderItemDAO;
import com.foodapp.daoimpl.OrderDAOImpl;
import com.foodapp.daoimpl.OrderItemDAOImpl;
import com.foodapp.model.Cart;
import com.foodapp.model.CartItem;
import com.foodapp.model.Order;
import com.foodapp.model.OrderItem;
import com.foodapp.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/*
 * ==========================================================
 * Class Name : CheckoutServlet
 * Purpose    : Saves the order and order items into database.
 * ==========================================================
 */

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Get session
        HttpSession session = request.getSession();

        // Get logged in user
        User user = (User) session.getAttribute("loggedInUser");

        // Get Cart
        Cart cart = (Cart) session.getAttribute("cart");

        // Check if user or cart is missing
        if (user == null || cart == null || cart.getItems().isEmpty()) {

            response.sendRedirect("login.jsp");
            return;

        }

        // ==========================
        // Create Order Object
        // ==========================

        Order order = new Order();

        order.setUserId(user.getUserId());

        order.setOrderDate(new Timestamp(System.currentTimeMillis()));

        order.setTotalAmount(cart.getTotalAmount());

        order.setOrderStatus("Pending");

        order.setPaymentMode("Cash On Delivery");

        order.setDeliveryAddress(user.getAddress());

        // Save Order
        OrderDAO orderDAO = new OrderDAOImpl();

        int orderId = orderDAO.addOrder(order);

        // ==========================
        // Save Order Items
        // ==========================

        OrderItemDAO orderItemDAO = new OrderItemDAOImpl();

        for (CartItem item : cart.getItems()) {

            OrderItem orderItem = new OrderItem();

            orderItem.setOrderId(orderId);

            orderItem.setMenuId(item.getMenu().getMenuId());

            orderItem.setQuantity(item.getQuantity());

            orderItem.setPrice(item.getMenu().getPrice());

            orderItemDAO.addOrderItem(orderItem);

        }

        // ==========================
        // Clear Cart
        // ==========================

        cart.clearCart();

        session.setAttribute("cart", cart);

        // Send orderId to JSP
        request.setAttribute("orderId", orderId);

        request.getRequestDispatcher("checkout.jsp")
               .forward(request, response);

    }

}