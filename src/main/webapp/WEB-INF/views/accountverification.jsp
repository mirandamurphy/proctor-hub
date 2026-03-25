<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>Account Verification</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/style.css" />
</head>
<body class="user-authentication">
<nav class="navbar">
    <div class="nav-container">
        <a href="<%= request.getContextPath() %>/" class="logo">Proctor Hub</a>
    </div>
</nav>

<div class="container">
    <header class="header">
        <h1>Enter verification code</h1>
    </header>

    <% String flash = (String) request.getAttribute("displayMsg");
        if (flash != null) { %>
    <div class="displayMsg"><%= flash %></div>
    <% } %>

    <form method="post" action="<%= request.getContextPath() %>/account-verification" class="card">
        <div class="row">
            <label>
                <input type="text" name="enteredEmailToken"
                       placeholder="We've sent a confirmation code to your email. Enter the code below to verify your account" required />
            </label>
            <input type="hidden" name="email" value="<%= session.getAttribute("email") %>" />
        </div>
        <button type="submit">Confirm</button>
    </form>

    <p>Already have an account? <a href="<%= request.getContextPath() %>/login" class="link">Login</a></p>

    <footer class="footer">
        Proctor Hub
    </footer>
</div>
</body>
</html>

