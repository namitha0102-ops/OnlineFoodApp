<%@ page import="java.util.List" %>
<%@ page import="com.foodapp.model.Restaurant" %>
<%@ page import="com.foodapp.model.User" %>

<%
    // Get logged-in user from session
    User user = (User) session.getAttribute("loggedInUser");

    // If user is not logged in, redirect to login page
    if(user == null){
        response.sendRedirect("login.jsp");
        return;
    }

    // Get restaurant list from RestaurantServlet
    List<Restaurant> restaurantList =
            (List<Restaurant>) request.getAttribute("restaurantList");
%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">
<title>Home</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial, Helvetica, sans-serif;
}

body{
    background:#fff5f8;
}

/* ================= HEADER ================= */

.header{

    background:#ff4f87;
    color:white;

    padding:18px 40px;

    display:flex;
    justify-content:space-between;
    align-items:center;

}

.logo{

    font-size:28px;
    font-weight:bold;

}

.user{

    font-size:18px;

}

.logout{

    background:white;
    color:#ff4f87;

    padding:10px 20px;

    border-radius:20px;

    text-decoration:none;

    font-weight:bold;

}

.logout:hover{

    background:#ffe0ea;

}

/* ================= RESTAURANT GRID ================= */

.container{

    width:90%;

    margin:40px auto;

}

.container h2{

    color:#ff4f87;

    margin-bottom:30px;

}

.restaurant-grid{

    display:grid;

    grid-template-columns:repeat(auto-fit,minmax(280px,1fr));

    gap:25px;

}

.card{

    background:white;

    border-radius:15px;

    overflow:hidden;

    box-shadow:0px 5px 15px rgba(0,0,0,.15);

    transition:.3s;

}

.card:hover{

    transform:translateY(-5px);

}

.card img{

    width:100%;

    height:200px;

    object-fit:cover;

}

.card-body{

    padding:20px;

}

.card-body h3{

    color:#ff4f87;

    margin-bottom:12px;

}

.info{

    margin:8px 0;

    color:#555;

}

.menu-btn{

    display:inline-block;

    margin-top:15px;

    background:#ff4f87;

    color:white;

    padding:10px 18px;

    border-radius:25px;

    text-decoration:none;

}

.menu-btn:hover{

    background:#ff2f73;

}
.restaurant-img{

    width:100%;

    height:220px;

    object-fit:cover;

    border-radius:10px;

    margin-bottom:15px;

}

</style>

</head>

<body>

<!-- ================= HEADER ================= -->

<div class="header">

<div class="logo">

Online Food Delivery

</div>

<div class="user">

Welcome,
<b><%= user.getFullName() %></b>

</div>

<a href="login.jsp" class="logout">

Logout

</a>

</div>

<!-- ================= RESTAURANTS ================= -->

<div class="container">

<h2>Restaurants Near You</h2>

<div class="restaurant-grid">

<%

if(restaurantList!=null){

    for(Restaurant restaurant : restaurantList){

%>

<div class="card">

<img src="<%= restaurant.getImageUrl() %>"
     alt="<%= restaurant.getRestaurantName() %>"
     class="restaurant-img">

<div class="card-body">

<h3>

<%= restaurant.getRestaurantName() %>

</h3>

<div class="info">

<p>&#127869;<i class="fa-solid fa-utensils"></i> Cuisine : <%= restaurant.getCuisineType() %></p>

</div>

<div class="info">

<p>&#11088;<i class="fa-solid fa-star" style="color:gold;"></i> Rating : <%= restaurant.getRating() %></p>

</div>



<div class="info">

<p>&#128205;<i class="fa-solid fa-location-dot"></i> <%= restaurant.getAddress() %></p>

</div>

<a href="menu?restaurantId=<%= restaurant.getRestaurantId() %>"

class="menu-btn">

View Menu

</a>

</div>

</div>

<%

    }

}

else{

%>

<h2>No Restaurants Available.</h2>

<%

}

%>

</div>

</div>

</body>

</html>