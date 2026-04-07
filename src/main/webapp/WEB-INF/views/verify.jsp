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

        <%
            String alertMessage = (String) request.getSession().getAttribute("alertMessage");
            if (alertMessage != null && !alertMessage.isEmpty()) {
        %>
        <div class="alert-container">
            <p class="alert-message">
                <%= alertMessage %> </p>
        </div>
        <%
            }
            session.removeAttribute("token");
        %>

    <form method="post" action="<%= request.getContextPath() %>/verify" class="verify-form">

       <h2 class="form-title">Verify your account</h2>
        <p class="form-subtitle">Please enter the verification code sent to your email</p>

        <div class="form-field">
            <input type="text" name="enteredToken" placeholder="Verification Code" required />
        </div>

            <input type="hidden" name="email" value="<%= session.getAttribute("email") %>" />
            <input type="hidden" name="instId" value="<%= session.getAttribute("instId") %>" />
            <input type="hidden" name="token" value="<%= session.getAttribute("token") %>" />

        <button class="btn-submit" type="submit">Verify</button>
    </form>

    <form method="post" action="<%= request.getContextPath() %>/verify">
        <input type="hidden" name="action" value="resend">
        <button class="btn-submit" type="submit">Resend code</button>
    </form>

    <p>Already have an account? <a href="<%= request.getContextPath() %>/login" class="text-link">Login</a></p>

    </div>


<%@ include file="footer.jsp"%>

</body>
</html>

