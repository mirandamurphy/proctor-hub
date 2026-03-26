<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>Account Verification</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>style.css" />
</head>

<body class="verify-page">
<nav class="navbar">
    <div class="nav-container">
        <a href="<%= request.getContextPath() %>/" class="brand-logo">Proctor Hub</a>
    </div>
</nav>

<nav class="navbar">
    <div class="nav-inner">
        <a href="<%= request.getContextPath() %>/" class="brand-logo">Proctor Hub</a>
<%--        <ul class="nav-links">--%>
<%--            <li><a href="<%= request.getContextPath() %>/" class="nav-link">Home</a></li>--%>
<%--            <li><a href="<%= request.getContextPath() %>/login" class="nav-link">Login</a></li>--%>
<%--            <li><a href="<%= request.getContextPath() %>/register" class="nav-link">Register</a></li>--%>
<%--        </ul>--%>
    </div>
</nav>

<div class="verify-wrapper">
    <div class="page-header">
        <h1 class="page-heading">Proctor Hub</h1>
    </div>

        <% String displayMsg = (String) request.getAttribute("displayMsg");
            if (displayMsg != null) { %>
        <div class="displayMsg"><%= displayMsg %></div>
        <% } %>

    <form method="post" action="<%= request.getContextPath() %>/account-verification" class="verify-form">

       <h2 class="form-title">Verify your account</h2>
        <p class="form-subtitle">We sent a confirmation code to your email. Enter it below.</p>

        <div class="form-field">

            <input type="text" name="enteredEmailToken" placeholder="Verification Code" required />

        </div>

            <input type="hidden" name="email" value="<%= session.getAttribute("email") %>" />
            <input type="hidden" name="instId" value="<%= session.getAttribute("instId") %>" />
            <input type="hidden" name="instId" value="<%= session.getAttribute("emailToken") %>" />

        <button class="btn-submit" type="submit">Confirm</button>

        <p>Already have an account? <a href="<%= request.getContextPath() %>/login" class="text-link">Login</a></p>
    </form>

    </div>

    <footer class="footer">
        Proctor Hub
    </footer>

</body>
</html>

