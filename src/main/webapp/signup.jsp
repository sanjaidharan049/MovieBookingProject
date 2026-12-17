<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>User Signup</title>
</head>
<body>

    <h2>User Registration</h2>

    <form action="<%= request.getContextPath() %>/signup" method="post">

        Username:
        <input type="text" name="username" required>
        <br><br>

        Password:
        <input type="password" name="password" required>
        <br><br>

        Email:
        <input type="email" name="email" required>
        <br><br>

        <input type="submit" value="Sign Up">

    </form>

    <p>Already registered?
        <a href="login.jsp">Login Here</a>
    </p>

    <hr>
    <p>Register Number: YOUR_REGISTER_NUMBER</p>
    <p>Server Time: <%= new java.util.Date() %></p>

</body>
</html>