<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8" />
  <title>Login</title>
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/style.css" />
  </head>

<body class="login-page">

  <nav class="navbar">
    <div class="nav-inner">

      <a href="<%= request.getContextPath() %>/" class="brand-logo">Proctor Hub</a>

      <ul class="nav-links">
        <li><a href="<%= request.getContextPath() %>/" class="nav-link">Home</a></li>
        <li><a href="<%= request.getContextPath() %>/login" class="nav-link">Login</a></li>
        <li><a href="<%= request.getContextPath() %>/register" class="nav-link">Register</a></li>
      </ul>
    </div>
    </nav>

      <div class="login-wrapper">
        <div class="page-header">
          <h1 class="page-heading">Welcome Back</h1>
        </div>

<%--        &lt;%&ndash; Check if user is logged in &ndash;%&gt;--%>
<%--        <%--%>
<%--          String email = (String) session.getAttribute("email");--%>
<%--          if (email == null) {--%>
<%--        %>--%>
          <% String displayMsg = (String) session.getAttribute("displayMsg");
            if (displayMsg != null) {
              session.removeAttribute("displayMsg");%>
          <div class="displayMsg"><%= displayMsg %></div>
          <% } %>
          <form method="post" action="<%= request.getContextPath() %>/login" class="login-form">
            <h2 class="form-title">Log In</h2>
            <div class="form-field">
                <input type="text" name="email" placeholder="Email" required />
            </div>
            <div class="form-field">
                <input type="password" name="password" placeholder="Password" required />
            </div>
            <button class="btn-submit" type="submit">Login</button>

<%--            <p>Forgot password? <a href="<%= request.getContextPath() %>/forgot" class="text-link">Reset Password</a></p>--%>
            <p>Don't have an account? <a href="<%= request.getContextPath() %>/register" class="text-link">Register</a></p>

          </form>

<%--        <% } else {  %>--%>

<%--          <form class="logout-form" method="post" action="<%= request.getContextPath() %>/logout">--%>
<%--            <h2 class="mb-3">Welcome back!</h2>--%>
<%--            <button class="btn-logout" type="submit">Logout</button>--%>
<%--          </form>--%>

<%--          <% } %>--%>
      </div>

    <footer class="footer">
      Proctor Hub
    </footer>

</body>
</html>

