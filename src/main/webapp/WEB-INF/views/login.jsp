<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8" />
  <title>Login</title>
  <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css" />
  </head>

<body class="login-page">

 <%@ include file="navigation.jsp"%>

      <div class="login-wrapper">

          <%
              String alertMessage = (String) request.getAttribute("alertMessage");
              if (alertMessage != null && !alertMessage.isEmpty()) {
          %>
          <div class="alert-container">
              <p class="alert-message">
                  <%= alertMessage %> </p>
          </div>
          <%
              }
          %>

          <form method="post" action="<%= request.getContextPath() %>/login" class="login-form">
            <h2 class="form-title">Log In</h2>
            <div class="form-field">
                <input type="text" name="email" placeholder="Email" required />
            </div>
            <div class="form-field">
                <input type="password" name="password" placeholder="Password" required />
            </div>
            <button class="btn-submit" type="submit">Login</button>

            <p>Don't have an account? <a href="<%= request.getContextPath() %>/register" class="text-link">Register</a></p>

          </form>
      </div>

    <footer class="footer">
      Proctor Hub
    </footer>

</body>
</html>

