<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8" />
  <title>Register</title>
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/style.css" />
</head>
<body class="register">
  <nav class="navbar">
    <div class="nav-container">
      <a href="<%= request.getContextPath() %>/" class="logo">Proctor Hub</a>
      <div class="nav-actions">
          <a href="<%= request.getContextPath() %>/login" class="login-btn">Login</a>
          <a href="<%= request.getContextPath() %>/register" class="register-btn" style="margin-left:8px;">Register</a>
      </div>
    </div>
  </nav>

  <div class="container">
    <header class="header">
      <h1>Create an Account</h1>
      <p class="muted-2" style="margin-top:4px;">Already have an account? <a href="<%= request.getContextPath() %>/login" class="link">Login</a></p>
    </header>

    <% String displayMsg = (String) request.getAttribute("displayMsg");
       if (displayMsg != null) { %>
      <div class="displayMsg"><%= displayMsg %></div>
    <% } %>

    <form method="post" action="<%= request.getContextPath() %>/register" class="card">
      <div class="row">
        <label>
          <input type="text" name="instId" placeholder="Institution ID" required />
        </label>
      </div>
      <div class="row">
        <label>
          <input type="text" name="firstName" placeholder="First Name" required />
        </label>
      </div>
      <div class="row">
        <label>
          <input type="text" name="lastName" placeholder="Last Name" required />
        </label>
      </div>
      <div class="row">
        <label>
          <input type="text" name="email" placeholder="Email" required />
        </label>
      </div>
      <div class="row">
        <label>
          <input type="password" name="password" placeholder="Password" required />
        </label>
      </div>
      <div class="row">
        <label>
          <input type="password" name="confirmPassword" placeholder="Confirm Password" required />
        </label>
      </div>
      <button type="submit">Register</button>
    </form>

    <p>Already have an account? <a href="<%= request.getContextPath() %>/login" class="link">Login</a></p>

    <footer class="footer">
      Proctor Hub
    </footer>
  </div>
</body>
</html>
