<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8" />
  <title>Login</title>
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/style.css" />
  </head>

<body class="login">
  <nav class="navbar">
    <div class="nav-container">
      <a href="<%= request.getContextPath() %>/" class="logo">
        Proctor Hub
      </a>
    </div>
    </nav>
      <div class="container">
        <%-- Check if user is logged in --%>
        <%
          String email = (String) session.getAttribute("email");
          if (email == null) {
        %>
          <% String flash = (String) request.getAttribute("displayMsg");
            if (flash != null) { %>
          <div class="displayMsg"><%= flash %></div>
          <% } %>
          <form method="post" action="<%= request.getContextPath() %>/login" class="card">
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
            <button type="submit">Login</button>
            <p>Forgot password? <a href="<%= request.getContextPath() %>/forgot" class="link">Reset Password</a></p>
            <p>Don't have an account? <a href="<%= request.getContextPath() %>/register" class="link">Register</a></p>
          </form>

        <% } else {  %>
          <form class="form-login" method="post" action="logout.jsp">
            <h2 class="mb-3">Welcome!</h2>
            <button class="btn btn-primary" type="submit">Logout</button>
          </form>
          <% } %>
      </div>
    <footer class="footer">
      Proctor Hub
    </footer>
</body>
</html>

