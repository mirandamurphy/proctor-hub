<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8"/>
    <title>ProctorHub</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/style.css"/>
</head>
<body class="dashboard-page">

<nav class="navbar">
    <div class="nav-inner">
        <a href="<%= request.getContextPath() %>/" class="brand-logo">Proctor Hub</a>
        <ul class="nav-links">
            <li><a href="<%= request.getContextPath() %>/" class="nav-link">Home</a></li>
            <li><a href="<%= request.getContextPath() %>/login" class="nav-link nav-link">Login</a></li>
            <li><a href="<%= request.getContextPath() %>/register" class="nav-link">Register</a></li>
        </ul>
    </div>
</nav>

<div class="dashboard-wrapper">
    <div class="page-header">
        <h1 class="page-heading">Proctor Hub</h1>
        <p class="page-subheading">Making exam booking easy!</p>
    </div>

</div>

<div class="dashboard-content">
    <a href="<%= request.getContextPath() %>/register" class="nav-link">Register Now!</a>
</div>

<div class="footer">
    <footer>
        <p>Proctor Hub</p>
    </footer>
</div>

</body>
</html>


