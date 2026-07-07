<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
<title>User Registration</title>
</head>

<body>

<h2>User Registration</h2>

<form action="register" method="post">

Name<br>
<input type="text" name="fullName"><br><br>

Email<br>
<input type="email" name="email"><br><br>

Password<br>
<input type="password" name="password"><br><br>

Phone<br>
<input type="text" name="phone"><br><br>

Address<br>
<textarea name="address"></textarea><br><br>

<input type="submit" value="Register">

</form>

<br>

<a href="login.jsp">Already have an account? Login</a>

</body>

</html>