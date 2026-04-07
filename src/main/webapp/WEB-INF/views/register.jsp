<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8" />
  <title>Register</title>
  <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css" />
</head>

<body class="register-page">

<%@ include file="navigation.jsp"%>

  <div class="register-wrapper">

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

    <form method="post" action="<%= request.getContextPath() %>/register" class="register-form">

      <h2 class="form-title">Register</h2>

      <div class="form-field">
          <input type="text" name="instId" placeholder="Institution ID" required />
      </div>
      <div class="form-field">
          <input type="text" name="firstName" placeholder="First Name" required />
      </div>
      <div class="form-field">
          <input type="text" name="lastName" placeholder="Last Name" required />
      </div>
      <div class="form-field">
          <input type="text" name="email" placeholder="Email" required />
      </div>
      <div class="form-field">
          <input type="password" name="password" placeholder="Password" required />
      </div>
      <div class="form-field">
          <input type="password" name="confirmPassword" placeholder="Confirm Password" required />
      </div>
      <button type="submit" class="btn-submit">Register</button>

    <p>Already have an account? <a href="<%= request.getContextPath() %>/login" class="text-link">Login</a></p>

    </form>
</div>

    <footer class="footer">
      Proctor Hub
    </footer>

</body>
</html>
