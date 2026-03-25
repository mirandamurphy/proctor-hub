<%--

--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta charset="ISO-8859-1">
    <title>Login</title>
</head>
<body>
<div class="container">

    <%
        // Check if user is logged in
        String email = (String) session.getAttribute("email");
        if (email == null) {
    %>

    <!--Login Form-->

    <form class="form-login" action="login">
        <h2 class="addname">Login</h2>
        <% if (request.getParameter("error") != null) { %>
        <div class="alert alert-danger" role="alert">
            Invalid username or password
        </div>
        <% } %>
        <div class="addname">
            <label for="username" class="form-label">Username: </label>
            <input type="text" id="username" name="username" class="form-control" required>
        </div>
        <div class="addname">
            <label for="password" class="form-label">Password: </label>
            <input type="password" id="password" name="password" class="form-control" required>
        </div>
        <button class="button btn-primary" type="submit">Login</button>
    </form>

    <% } else { %>

    <!--Logout Form-->
    <!-- we could change this to display first name?-->

    <form class="form-loutout" method="post" action="../../webapp/WEB-INF/views/logout.jsp">
        <h2 class="addname"> Welcome, <%= username%> to Proctor Hub!</h2>
        <button class="button btn-primary" type="submit">Logout</button>
    </form>
    <% } %>
</div>
</body>
</html>





