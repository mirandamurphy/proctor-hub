
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css" />
    <title></title>
</head>
<body>

<nav class="navbar">
    <div class="nav-inner">
<%--        <a href="<%= request.getContextPath() %>/" class="brand-logo">Proctor Hub</a>--%>
        <h1 class="brand-logo">Proctor Hub</h1>
        <ul class="nav-links">
            <li><a href="<%= request.getContextPath() %>/" class="nav-link">Home</a></li>
            <li><a href="<%= request.getContextPath() %>/login" class="nav-link">Login</a></li>
            <li><a href="<%= request.getContextPath() %>/register" class="nav-link">Register</a></li>
        </ul>
    </div>
</nav>

</body>
</html>
