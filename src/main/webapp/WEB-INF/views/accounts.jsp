<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8" />
  <title>Proctor Hub - Account Settings</title>
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/style.css" />
</head>
<body class="auth account">
  <nav class="navbar">
    <div class="nav-container">
      <a href="<%= request.getContextPath() %>/" class="logo">Proctor Hub</a>
      <div class="nav-actions">
        <% String user = (String) session.getAttribute("currentUser");
           if (user != null) { %>
          <a href="<%= request.getContextPath() %>/account" class="login-btn">Account</a>
          <a href="<%= request.getContextPath() %>/logout" class="login-btn" style="margin-left:8px;">Logout</a>
        <% } else { %>
          <a href="<%= request.getContextPath() %>/login" class="login-btn">Login</a>
          <a href="<%= request.getContextPath() %>/register" class="login-btn" style="margin-left:8px;">Register</a>
        <% } %>
      </div>
    </div>
  </nav>

  <div class="container">
    <header class="header">
      <h1>Account Settings</h1>
    </header>

    <% String flash = (String) request.getAttribute("displayMsg");
       if (flash != null) { %>
      <div class="displayMsg"><%= flash %></div>
    <% } %>

    <form method="post" action="<%= request.getContextPath() %>/account" class="card">
      <div class="row">
        <input type="password" name="oldPassword" placeholder="Current Password" required />
      </div>
      <div class="row">
        <input type="password" name="newPassword" placeholder="New Password" required />
      </div>
      <div class="row">
        <input type="password" name="confirmPassword" placeholder="Confirm New Password" required />
      </div>
      <button type="submit">Change Password</button>
    </form>

    <p><a href="<%= request.getContextPath() %>/forgot" class="link">Forgot password?</a></p>

    <footer class="footer">Proctor Hub (MVP base)</footer>
  </div>
</body>
</html>
