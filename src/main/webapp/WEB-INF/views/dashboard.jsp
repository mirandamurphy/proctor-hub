<%--
Landing page for registered users
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    // prevents user from re-accessing secure page by hitting back button after logout
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate" );
    response.setHeader("Pragma", "no-cache");
    response.setHeader("Expires", "0");

    // redirect to login page if not logged in
    String email = (String) session.getAttribute("email");
    if (email == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
%>
<html>
<head>
    <title>Dashboard</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>assets/style.css" />
</head>
<body>

<nav class="navbar">
    <div class="nav-container">
        <a href="<%= request.getContextPath() %>/" class="logo">Proctor Hub</a>
    </div>
</nav>

<div class="container">
    <h2 class="addname">Dashboard</h2>
    <h2 class="mb-3">Dashboard</h2>

    <p>Welcome, <%= email %>!</p>
    <p>This is a landing page for registered users. You will be able to access role-specific features such as creating and booking exams, assigning accommodations.</p>
    <p><a href="<%= request.getContextPath() %>/logout">Logout</a></p>

    <p><a href="<%= request.getContextPath() %>/login">Please log in to access the dashboard</a></p>

</div>
</body>
</html>
