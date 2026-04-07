<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <title>Account Verification</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css" />
</head>

<body class="verify-page">

<%@ include file="navigation.jsp"%>

<div class="verify-wrapper">

        <% String displayMsg = (String) request.getAttribute("displayMsg");
            if (displayMsg != null) {
                session.removeAttribute("displayMsg");%>
        <div class="displayMsg"><%= displayMsg %></div>
        <% } %>

    <form method="post" action="<%= request.getContextPath() %>/account-verification" class="verify-form">

       <h2 class="form-title">Verify your account</h2>
        <p class="form-subtitle">Please enter the verification code sent to your email</p>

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

