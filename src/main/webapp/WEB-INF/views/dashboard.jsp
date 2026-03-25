<%--
 Personalized landing page for registered users, allows navigation to role enabled features
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Dashboard</title>
</head>
<body>
<%--resp.setHeader("Cache-Control", "no-cache, no-store, must-revalidate" );--%>
<%--resp.setHeader("Pragma", "no-cache");--%>
<%--resp.setHeader("Expires", "0");--%>

<%--if(session.getAttribute("email") == null) {--%>
<%--resp.sendRedirect("login.jsp");--%>
<%--}--%>

<div class="container">
    <h2 class="addname">Dashboard</h2>
    <h2 class="mb-3">Dashboard</h2>
    <%-- Check if user is logged in --%>
        <%
            String email = (String) session.getAttribute("email");
            if (email != null) {
        %>
    <p>Welcome!</p>
    <p><a href="logout.jsp">Logout</a></p>
        <% } else { %>
    <p>Please log in to access the dashboard.<a href="login.jsp">Login</a></p>
        <% } %>

</div>

<!-- When Logout button is clicked, it will call LogoutServlet-->
<form action="logout">
    <input type="submit" value="logout">

</form>
</body>
</html>
