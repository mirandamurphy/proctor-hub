<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8" />
  <title>Proctor Hub - Register</title>
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/style.css" />
</head>
<body class="auth register">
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
          <a href="<%= request.getContextPath() %>/register" class="login-btn" style="margin-left:8px;">Register</a>
        <% } %>
      </div>
    </div>
  </nav>

  <div class="container">
    <header class="header">
      <h1>Create an Account</h1>
      <p class="muted-2" style="margin-top:4px;">Already have an account? <a href="<%= request.getContextPath() %>/login" class="link">Log in</a></p>
    </header>

    <% String flash = (String) request.getAttribute("flash");
       if (flash != null) { %>
      <div class="flash"><%= flash %></div>
    <% } %>

    <form method="post" action="<%= request.getContextPath() %>/register" class="card">
      <div class="row">
        <input type="text" name="instId" placeholder="Institution ID" required />
      </div>
      <div class="row">
        <input type="text" name="firstName" placeholder="First Name" required />
      </div>
      <div class="row">
        <input type="text" name="lastName" placeholder="Last Name" required />
      </div>
      <div class="row">
        <input type="text" name="email" placeholder="Email" required />
      </div>
      <div class="row">
        <input type="password" name="password" placeholder="Password" required />
      </div>
      <div class="row">
        <input type="password" name="confirmPassword" placeholder="Confirm Password" required />
      </div>
      <button type="submit">Register</button>
    </form>

    <p>Already have an account? <a href="<%= request.getContextPath() %>/login" class="link">Log in</a></p>

    <footer class="footer">
      Proctor Hub (MVP base)
    </footer>
  </div>
</body>
</html>
