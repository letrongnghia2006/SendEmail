<%--
  Created by IntelliJ IDEA.
  User: ASUS NK
  Date: 12/10/2026
  Time: 9:53 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <meta CHARSET="UTF-8">
    <title>Murach java servlet Connection pool</title>
    <link rel="stylesheet" href = "style.css">

</head>
<body>
<main>
    <h1>Join Email List</h1>
    <p>To join our email list, enter your name and email address below</p>
    <p><i>${message}</i></p>

    <form action = "EmailList" method = "post">
        <input type = "hidden" name = "action" value = add>
        <label>Email :</label>
        <input type = "email" name = "email" value = "${User.email}" required><br>

        <label>First Name: </label>
        <input type = "text" name = "firstName" value = "${User.firstName}" required><br>

        <label>Last Name: </label>
        <input type = "text" name = "lastName" value = "${User.lastName}" required><br>

        <label>&nbsp;</label>

        <input type = "submit" Value = "Join Now" class = "margin left">
    </form>
</main>

</body>
</html>
