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
    <meta charset="UTF-8" />
    <title>Dashboard</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>assets/style.css" />
</head>

<body class="dashboard-page">

<nav class="navbar">
    <div class="nav-inner">
        <a href="<%= request.getContextPath() %>/" class="brand-logo">Proctor Hub</a>
        <ul class="nav-links">
            <li><a href="<%= request.getContextPath() %>/" class="nav-link nav-link--active">Home</a></li>
            <li><a href="<%= request.getContextPath() %>/logout" class="nav-link">Logout</a></li>
        </ul>
    </div>
</nav>

<div class="dashboard-wrapper">

    <div class="page-header">
        <h1 class="page-heading">Dashboard</h1>
        <p class="page-subheading">Welcome back, <%= email %>!</p>
    </div>

    <div class="dashboard-content">
        <p>Welcome! Access your role-specific features below:</p>
        <div class="feature-cards">
            <div class="card">Create Exams</div>
            <div class="card">Book Exams</div>
            <div class="card">Assign Accommodations</div>
        </div>
    </div>
</div>


<footer class="footer">
    Proctor Hub
</footer>

</body>
</html>
