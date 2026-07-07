<%@ page import="java.util.Collection" %>
<%@ page import="com.foodapp.model.Cart" %>
<%@ page import="com.foodapp.model.CartItem" %>

<%
    // Get Cart from Session
    Cart cart = (Cart) session.getAttribute("cart");

    Collection<CartItem> cartItems = null;

    if(cart != null){
        cartItems = cart.getItems();
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Cart</title>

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

.header{
    background:#ff4f87;
    color:white;
    padding:20px 40px;
    display:flex;
    justify-content:space-between;
    align-items:center;
}

.header a{
    text-decoration:none;
    background:white;
    color:#ff4f87;
    padding:10px 20px;
    border-radius:20px;
    font-weight:bold;
}

.container{
    width:90%;
    margin:30px auto;
}

table{

    width:100%;

    border-collapse:collapse;

    background:white;

    box-shadow:0 5px 10px rgba(0,0,0,0.2);

}

th{

    background:#ff4f87;

    color:white;

    padding:15px;

}

td{

    text-align:center;

    padding:15px;

    border-bottom:1px solid #ddd;

}

img{

    width:100px;

    height:80px;

    border-radius:10px;

    object-fit:cover;

}

input[type=number]{

    width:60px;

    padding:5px;

    text-align:center;

}

.update-btn{

    background:#2196F3;

    color:white;

    border:none;

    padding:8px 15px;

    border-radius:20px;

    cursor:pointer;

}

.remove-btn{

    background:red;

    color:white;

    text-decoration:none;

    padding:8px 15px;

    border-radius:20px;

}

.checkout{

    margin-top:30px;

    text-align:right;

}

.checkout h2{

    margin-bottom:20px;

    color:#ff4f87;

}

.checkout a{

    background:#4CAF50;

    color:white;

    text-decoration:none;

    padding:12px 25px;

    border-radius:25px;

}

.empty{

    text-align:center;

    margin-top:100px;

    color:#ff4f87;

}

</style>

</head>

<body>

<div class="header">

<h2>My Cart</h2>

<a href="restaurants">Continue Shopping</a>

</div>

<div class="container">

<%

if(cart!=null && !cartItems.isEmpty()){

%>

<table>

<tr>

<th>Image</th>

<th>Item</th>

<th>Price</th>

<th>Quantity</th>

<th>Total</th>

<th>Update</th>

<th>Remove</th>

</tr>

<%

for(CartItem item : cartItems){

%>

<tr>

<td>

<img src="<%= item.getMenu().getImageUrl()%>">

</td>

<td>

<%= item.getMenu().getItemName()%>

</td>

<td>

&#8377; <%= item.getMenu().getPrice()%>

</td>

<td>

<form action="updateCart" method="post">

<input type="hidden"
name="menuId"
value="<%= item.getMenu().getMenuId()%>">

<input
type="number"
name="quantity"
min="1"
value="<%= item.getQuantity()%>">

</td>

<td>

&#8377; <%= item.getTotalPrice()%>

</td>

<td>

<input
type="submit"
value="Update"
class="update-btn">

</form>

</td>

<td>

<a
href="removeCart?menuId=<%= item.getMenu().getMenuId()%>"
class="remove-btn">

Remove

</a>

</td>

</tr>

<%

}

%>

</table>

<div class="checkout">

<h2>

Grand Total :

&#8377; <%= cart.getTotalAmount()%>

</h2>

<a href="checkout">
    Proceed To Checkout
</a>

</div>

<%

}

else{

%>

<div class="empty">

<h1>Your Cart is Empty 🛒</h1>

<br>

<a href="restaurants">

Go Back To Restaurants

</a>

</div>

<%

}

%>

</div>

</body>
</html>