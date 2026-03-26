<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8" />
  <title>Register</title>
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/style.css" />
</head>

<body class="register-page">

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

  <div class="register-wrapper">
    <div class="page-header">
      <h1 class="page-heading">Proctor Hub</h1>
    </div>

    <% String displayMsg = (String) session.getAttribute("displayMsg");
       if (displayMsg != null) { %>
      <div class="displayMsg"><%= displayMsg %></div>
    <% } %>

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
