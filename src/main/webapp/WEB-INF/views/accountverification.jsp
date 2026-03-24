<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>Account Verification</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/style.css" />
</head>
<body class="auth-register">
<nav class="navbar">
    <div class="nav-container">
        <a href="<%= request.getContextPath() %>/" class="logo">Proctor Hub</a>
        <div class="nav-actions">
<%--            <% String user = (String) session.getAttribute("currentUser");--%>
<%--            %>if (user != null) {--%>
<%--            <span class="muted">Hello, <%= user %></span>--%>
<%--            <a href="<%= request.getContextPath() %>/logout" class="login-btn">Logout</a>--%>
<%--            } else {--%>
            <a href="<%= request.getContextPath() %>/login" class="login-btn">Login</a>
            <a href="<%= request.getContextPath() %>/register" class="login-btn" style="margin-left:8px;">Register</a>
            }<% %>
        </div>
    </div>
</nav>

<div class="container">
    <header class="header">
        <h1>Create an Account</h1>
        <p class="muted-2" style="margin-top:4px;">Already have an account? <a href="<%= request.getContextPath() %>/login" class="link">Login</a></p>
    </header>

    <% String flash = (String) request.getAttribute("flash");
        if (flash != null) { %>
    <div class="flash"><%= flash %></div>
    <% } %>

    <form method="post" action="<%= request.getContextPath() %>/account-verification" class="card">
        <div class="row">
            <label>
                <input type="text" name="enteredEmailToken" placeholder="Verification Code" required />
            </label>
            <input type="hidden" name="email" value="<%= session.getAttribute("email") %>" />
        </div>

        <button type="submit">Submit</button>
    </form>

    <p>Already have an account? <a href="<%= request.getContextPath() %>/login" class="link">Login</a></p>

    <footer class="footer">
        Proctor Hub
    </footer>
</div>
</body>
</html>

