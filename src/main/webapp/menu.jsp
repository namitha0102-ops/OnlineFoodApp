<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.foodapp.model.Menu"%>

<%
    // Get menu list from MenuServlet
    List<Menu> menuList = (List<Menu>) request.getAttribute("menuList");
%>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">
<title>Restaurant Menu</title>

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

/*================ HEADER ================*/

.header{

    background:#ff4f87;

    color:white;

    padding:20px;

    display:flex;

    justify-content:space-between;

    align-items:center;

}

.header h2{

    font-size:28px;

}

.back-btn{

    text-decoration:none;

    background:white;

    color:#ff4f87;

    padding:10px 20px;

    border-radius:20px;

    font-weight:bold;

}

.back-btn:hover{

    background:#ffe3ec;

}

/*================ CONTAINER ================*/

.container{

    width:90%;

    margin:40px auto;

}

.container h2{

    color:#ff4f87;

    margin-bottom:25px;

}

/*================ MENU GRID ================*/

.menu-grid{

    display:grid;

    grid-template-columns:repeat(auto-fit,minmax(280px,1fr));

    gap:25px;

}

/*================ CARD ================*/

.card{

    background:white;

    border-radius:15px;

    overflow:hidden;

    box-shadow:0 5px 12px rgba(0,0,0,0.15);

    transition:.3s;

}

.card:hover{

    transform:translateY(-5px);

}

.card img{

    width:100%;

    height:220px;

    object-fit:cover;

}

.card-body{

    padding:20px;

}

.card-body h3{

    color:#ff4f87;

    margin-bottom:10px;

}

.info{

    margin:8px 0;

    color:#555;

}

/*================ BUTTON ================*/

.cart-btn{

    display:inline-block;

    margin-top:15px;

    background:#ff4f87;

    color:white;

    padding:10px 18px;

    text-decoration:none;

    border-radius:25px;

}

.cart-btn:hover{

    background:#ff2f73;

}
.menu-img{

    width:100%;

    height:180px;

    object-fit:cover;

    border-radius:10px;

    margin-bottom:15px;

}

</style>

</head>

<body>

<div class="header">

<h2>Restaurant Menu</h2>

<a href="restaurants" class="back-btn">

← Back

</a>

</div>

<div class="container">

<h2>Available Food Items</h2>

<div class="menu-grid">

<%

if(menuList!=null && !menuList.isEmpty()){

    for(Menu menu : menuList){

%>

<div class="card">

<img src="<%= menu.getImageUrl() %>"
     alt="<%= menu.getItemName() %>"
     class="menu-img">
<div class="card-body">

<h3>

<%= menu.getItemName() %>

</h3>

<div class="info">

<b>Description :</b>

<%= menu.getDescription() %>

</div>

<div class="info">

<b>Category :</b>

<%= menu.getCategory() %>

</div>

<div class="info">

<b>Price :</b>

₹ <%= menu.getPrice() %>

</div>

<div class="info">

<b>Status :</b>

<%

if(menu.isAvailable()){

%>

<span style="color:green;">

Available

</span>

<%

}

else{

%>

<span style="color:red;">

Not Available

</span>

<%

}

%>

</div>

<a href="addToCart?menuId=<%= menu.getMenuId() %>" class="cart-btn">
    Add to Cart
</a>
</div>

</div>

<%

    }

}
else{

%>

<h2>No Menu Items Available</h2>

<%

}

%>

</div>

</div>

</body>

</html>