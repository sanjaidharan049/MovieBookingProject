<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>User Login</title>
</head>
<body>

    <h2>User Login</h2>

    <form action="<%= request.getContextPath() %>/login" method="post">

        Username:
        <input type="text" name="username" required>
        <br><br>

        Password:
        <input type="password" name="password" required>
        <br><br>

        <input type="submit" value="Login">

    </form>

    <p>New user?
        <a href="signup.jsp">Register Here</a>
    </p>

    <hr>
    <p>Register Number: YOUR_REGISTER_NUMBER</p>
    <p>Server Time: <%= new java.util.Date() %></p>

</body>
</html>