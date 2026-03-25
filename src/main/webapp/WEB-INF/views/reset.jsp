<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8" />
  <title>Proctor Hub - Reset Password</title>
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/style.css" />
</head>
<body class="auth">
  <nav class="navbar">
    <div class="nav-container">
      <a href="<%= request.getContextPath() %>/" class="logo">Proctor Hub</a>
      <div class="nav-actions">
        <% String user = (String) session.getAttribute("currentUser");
           if (user != null) { %>
          <span class="muted">Hello, <%= user %></span>
          <a href="<%= request.getContextPath() %>/logout" class="login-btn">Logout</a>
        <% } else { %>
          <a href="<%= request.getContextPath() %>/login" class="login-btn">Login</a>
        <% } %>
      </div>
    </div>
  </nav>

  <div class="container">
    <header class="header">
      <h1>Reset Password</h1>
    </header>

    <% String flash = (String) request.getAttribute("displayMsg");
       if (flash != null) { %>
      <div class="displayMsg"><%= flash %></div>
    <% } %>

    <form method="post" action="<%= request.getContextPath() %>/reset" class="card">
      <input type="hidden" name="token" value="<%= request.getAttribute("token") %>" />
      <div class="row">
        <input type="password" name="password" placeholder="New Password" required />
      </div>
      <div class="row">
        <input type="password" name="confirm" placeholder="Confirm Password" required />
      </div>
      <button type="submit">Change Password</button>
    </form>

    <footer class="footer">
      Proctor Hub (MVP base)
    </footer>
  </div>
</body>
</html>
