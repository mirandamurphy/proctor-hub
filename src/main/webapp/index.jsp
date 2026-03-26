<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8"/>
    <title>ProctorHub</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/style.css"/>
</head>
<body class="landing-page">

<nav class="navbar">
    <div class="nav-inner">
        <a href="<%= request.getContextPath() %>/" class="brand-logo">Proctor Hub</a>
        <ul class="nav-links">
            <li><a href="<%= request.getContextPath() %>/" class="nav-link">Home</a></li>
            <li><a href="<%= request.getContextPath() %>/login" class="nav-link">Login</a></li>
            <li><a href="<%= request.getContextPath() %>/register" class="nav-link">Register</a></li>
        </ul>
    </div>
</nav>

<section class="hero">
    <h1 class="page-heading">Proctor Hub</h1>
    <p>Making exam booking easy! Register now!</p>
        <a href="<%= request.getContextPath() %>/register" class="btn-submit">Register Now!</a>

    <ul class="hero-features">
        <li>Easy online registration</li>
        <li>Secure exam management</li>
        <li>Streamlined accommodation management</li>
        <li>Book instantly</li>
    </ul>

</section>

<div class="dashboard-content">

</div>

<div class="footer">
    <footer>
        <p>Proctor Hub</p>
    </footer>
</div>

</body>
</html>


