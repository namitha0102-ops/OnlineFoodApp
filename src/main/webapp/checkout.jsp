<%@ page import="com.foodapp.model.User" %>

<%
    // Get logged-in user
    User user = (User) session.getAttribute("loggedInUser");

    // Get generated Order ID
    Integer orderId = (Integer) request.getAttribute("orderId");

    if(user == null){
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Confirmation</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial, Helvetica, sans-serif;
}

body{

    background:#fff5f8;

    display:flex;

    justify-content:center;

    align-items:center;

    height:100vh;

}

.container{

    width:550px;

    background:white;

    padding:40px;

    border-radius:15px;

    text-align:center;

    box-shadow:0 5px 15px rgba(0,0,0,0.2);

}

.success{

    font-size:70px;

    color:green;

}

h1{

    color:#ff4f87;

    margin-top:10px;

    margin-bottom:20px;

}

.info{

    font-size:18px;

    margin:15px 0;

}

.label{

    font-weight:bold;

    color:#444;

}

.button{

    display:inline-block;

    margin-top:30px;

    padding:12px 30px;

    background:#ff4f87;

    color:white;

    text-decoration:none;

    border-radius:30px;

    transition:0.3s;

}

.button:hover{

    background:#ff2f73;

}

</style>

</head>

<body>

<div class="container">

<div class="success">

&#10004;

</div>

<h1>Order Confirmed!</h1>

<div class="info">

<span class="label">

Order ID :

</span>

<%= orderId %>

</div>

<div class="info">

<span class="label">

Customer :

</span>

<%= user.getFullName() %>

</div>

<div class="info">

<span class="label">

Delivery Address :

</span>

<%= user.getAddress() %>

</div>

<div class="info">

<span class="label">

Payment Mode :

</span>

Cash On Delivery

</div>

<div class="info">

<span class="label">

Order Status :

</span>

Pending

</div>

<div class="info">

<span class="label">

Estimated Delivery :

</span>

30 - 45 Minutes

</div>

<a href="restaurants" class="button">

Continue Shopping

</a>

</div>

</body>
</html>