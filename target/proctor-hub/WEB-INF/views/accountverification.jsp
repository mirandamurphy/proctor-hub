<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>Account Verification</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>style.css" />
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
        <h3>We've sent a confirmation code to your email. Enter the code below to verify your account</h3>
    </header>

    <% String displayMsg = (String) request.getAttribute("displayMsg");
        if (displayMsg != null) { %>
    <div class="displayMsg"><%= displayMsg %></div>
    <% } %>

    <form method="post" action="<%= request.getContextPath() %>/account-verification" class="card">
        <div class="row">
            <label>
                <input type="text" name="enteredEmailToken"
                       placeholder="Code" required />
            </label>
            <input type="hidden" name="email" value="<%= session.getAttribute("email") %>" />
            <input type="hidden" name="instId" value="<%= session.getAttribute("instId") %>" />
            <input type="hidden" name="instId" value="<%= session.getAttribute("emailToken") %>" />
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

