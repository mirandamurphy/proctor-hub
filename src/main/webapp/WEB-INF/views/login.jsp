<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8" />
  <title>Proctor Hub - Login</title>
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/style.css" />
  </head>

<body class="auth login">
  <nav class="navbar">
    <div class="nav-container">
      <a href="<%= request.getContextPath() %>/" class="logo">
        Proctor Hub
      </a>
      <div class="nav-actions">
        <% String user = (String) session.getAttribute("currentUser");
           if (user != null) { %>
          <span class="muted">Hello, <%= user %></span>
          <a href="<%= request.getContextPath() %>/logout" class="login-btn">Logout</a>
        <% } else { %>
          <a href="<%= request.getContextPath() %>/login" class="login-btn">Login</a>
          <a href="<%= request.getContextPath() %>/register" class="login-btn" style="margin-left:8px;">Register</a>
        <% } %>
      </div>
    </div>
  </nav>

  <div class="container">
    <header class="header">
      <h1>Login</h1>
      <p class="muted-2" style="margin-top:4px;">New here? <a href="<%= request.getContextPath() %>/register" class="link">Create an account</a></p>
    </header>

    <% String flash = (String) request.getAttribute("displayMsg");
       if (flash != null) { %>
      <div class="displayMsg"><%= flash %></div>
    <% } %>

    <form method="post" action="<%= request.getContextPath() %>/login" class="card">
      <div class="row">
        <input type="text" name="username" placeholder="Username" required />
      </div>
      <div class="row">
        <input type="password" name="password" placeholder="Password" required />
      </div>
      <button type="submit">Sign In</button>
    </form>

    <p><a href="<%= request.getContextPath() %>/forgot" class="link">Forgot password?</a></p>
    <p>Don't have an account? <a href="<%= request.getContextPath() %>/register" class="link">Register</a></p>

    <footer class="footer">
      Proctor Hub (MVP base)
    </footer>
  </div>
</body>
</html>

