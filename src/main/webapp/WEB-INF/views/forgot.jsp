<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>Proctor Hub - Forgot Password</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/style.css" />
</head>
<body class="auth forgot">
<nav class="navbar">
    <div class="nav-container">
        <a href="<%= request.getContextPath() %>/" class="logo">Proctor Hub</a>
        <div class="nav-actions">
            <% String user = (String) session.getAttribute("currentUser");
                if (user != null) { %>
            <span class="muted">Hello, <%= user %></span>
            <a href="<%= request.getContextPath() %>/logout" class="login-btn">Logout</a>
            <% } else { %>
            <a href="<%= request.getContextPath() %>/login" class="login-btn">Login</a>
            <a href="<%= request.getContextPath() %>/register" class="login-btn" style="margin-left:8px;">Register</a>
            <% } %>
        </div>
    </div>
</nav>

<div class="container">
    <header class="header">
        <h1>Forgot Password</h1>
        <p class="muted-2" style="margin-top:4px;">Remembered? <a href="<%= request.getContextPath() %>/login" class="link">Log in</a></p>
    </header>

    <% String flash = (String) request.getAttribute("flash");
        if (flash != null) { %>
    <div class="flash"><%= flash %></div>
    <% } %>

    <form method="post" action="<%= request.getContextPath() %>/forgot" class="card">
        <div class="row">
            <input type="text" name="username" placeholder="Username" required />
        </div>
        <button type="submit">Send reset link</button>
    </form>

    <% String resetLink = (String) request.getAttribute("resetLink");
        if (resetLink != null) { %>
    <div class="card" style="margin-top:16px;">
        <p>Reset link (for demo only):</p>
        <a href="<%= resetLink %>" class="link"><%= resetLink %></a>
    </div>
    <% } %>

    <p>Remembered? <a href="<%= request.getContextPath() %>/login" class="link">Log in</a></p>

    <footer class="footer">
        Proctor Hub (MVP base)
    </footer>
</div>
</body>
</html>