<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">
<title>User Login</title>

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

/* Login Card */

.container{

    width:400px;

    background:white;

    padding:35px;

    border-radius:15px;

    box-shadow:0 5px 15px rgba(0,0,0,0.2);

}

/* Heading */

.container h2{

    text-align:center;

    color:#ff4f87;

    margin-bottom:25px;

}

/* Labels */

label{

    font-weight:bold;

    color:#555;

}

/* Text Fields */

input[type=email],
input[type=password]{

    width:100%;

    padding:12px;

    margin-top:8px;
    margin-bottom:18px;

    border:1px solid #ccc;

    border-radius:8px;

    font-size:15px;

}

input[type=email]:focus,
input[type=password]:focus{

    border-color:#ff4f87;

    outline:none;

}

/* Login Button */

input[type=submit]{

    width:100%;

    padding:12px;

    background:#ff4f87;

    color:white;

    border:none;

    border-radius:25px;

    font-size:16px;

    cursor:pointer;

    transition:0.3s;

}

input[type=submit]:hover{

    background:#ff2f73;

}

/* Register Link */

.register{

    margin-top:20px;

    text-align:center;

}

.register a{

    color:#ff4f87;

    text-decoration:none;

    font-weight:bold;

}

.register a:hover{

    text-decoration:underline;

}

</style>

</head>

<body>

<div class="container">

<h2>User Login</h2>

<form action="login" method="post">

<label>Email</label>

<input type="email"
       name="email"
       placeholder="Enter your email"
       required>

<label>Password</label>

<input type="password"
       name="password"
       placeholder="Enter your password"
       required>

<input type="submit" value="Login">

</form>

<div class="register">

Don't have an account?

<br><br>

<a href="register.jsp">

Create New Account

</a>

</div>

</div>

</body>

</html>