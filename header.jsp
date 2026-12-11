<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Flight Reservation</title>

    <style>
        body       { margin: 0; font-family: Arial, sans-serif; }

        /* Top bar */
        .navbar    { background: #212529; color: white; padding: 12px 24px;
                     display: flex; justify-content: space-between; align-items: center; }
        .navbar a  { color: white; text-decoration: none; margin-left: 15px; }
        .brand     { font-size: 20px; font-weight: bold; }

        /* Page area */
        .container { padding: 20px; }

        /* Messages */
        .error     { color: red; font-size: 13px; }
        .success   { color: green; font-weight: bold; }

        /* Buttons */
        .btn       { background: #0d6efd; color: white; padding: 8px 16px; border: none;
                     text-decoration: none; display: inline-block; cursor: pointer; }

        /* Centred card for login / signup / dashboards */
        .form-box  { width: 360px; margin: 40px auto; padding: 20px; border: 1px solid #ccc; }
        .form-box input, .form-box select
                   { width: 100%; padding: 8px; margin: 5px 0; box-sizing: border-box; }

        /* Two side-by-side boxes on the home page */
        .box       { width: 45%; float: left; margin: 20px; }
        .box input { width: 100%; padding: 8px; margin: 5px 0; box-sizing: border-box; }

        /* Results table */
        .results   { clear: both; margin: 20px; }
        table      { width: 100%; border-collapse: collapse; }
        th, td     { border: 1px solid #ccc; padding: 8px; text-align: left; }

        /* Bottom bar */
        .footer    { background: #212529; color: white; text-align: center;
                     padding: 12px; margin-top: 40px; clear: both; }
    </style>
</head>
<body>

<div class="navbar">
    <a class="brand" href="${pageContext.request.contextPath}/home">Flight Reservation</a>

    <div>
        <!-- Not logged in: show Login and Sign Up -->
        <c:if test="${empty sessionScope.loggedInUser}">
            <a href="${pageContext.request.contextPath}/login">Login</a>
            <a href="${pageContext.request.contextPath}/signup">Sign Up</a>
        </c:if>

        <!-- Logged in: show email and Logout -->
        <c:if test="${not empty sessionScope.loggedInUser}">
            ${sessionScope.loggedInUser.email}
            <a href="${pageContext.request.contextPath}/logout">Logout</a>
        </c:if>
    </div>
</div>

<div class="container">