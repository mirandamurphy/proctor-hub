<%--
 Personalized landing page for registered users, allows navigation to role enabled features
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Dashboard</title>
</head>
<body>

<div class="container">
    <h2 class="addname">Dashboard</h2>
    <%
        // Check if user is logged in to access secure page (*needs to be added to every secure page*)
        String username = (String) session.getAttribute("username");
        if(username != null) {
            %>
    <p>Welcome, <%=username%>!</p>
    <p><a href="logout.jsp">Logout</a></p>

    <% } else { %>

    <p>Please login to access the ProctorHub dashboard <a href="login.jsp">Login</a></p>
    <% } %>

</div>

</body>
</html>
