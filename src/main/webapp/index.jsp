<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8"/>
    <title>ProctorHub</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/style.css"/>
</head>
<body>
<nav>
    <div class="nav-container">
        <a href="<%= request.getContextPath() %>/" class="logo">Proctor Hub</a>
    </div>
    <div class="navbar">
        <ul>
            <li><a href="<%= request.getContextPath() %>/register" class="link">Register</a></li>
            <li><a href="<%= request.getContextPath() %>/login" class="link">Login</a></li>
        </ul>
    </div>
</nav>

<div class="cta" id="Home">
    <div class="side1">
        <h1>Proctor Hub</h1>
        <h2>Making exam booking easy!</h2>
        <button>
            <a href="<%= request.getContextPath() %>/register" class="link">Register Now!</a>
        </button>
    </div>
</div>

<div class="footer">
    <footer>
        <p>Proctor Hub</p>
    </footer>
</div>

</body>
</html>


