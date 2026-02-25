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
        if(session.getAttribute("username") == null) {
            response.sendRedirect("login.jsp");
        }
            %>
    <!--switch to first name-->
    Welcome ${username}

    <!--links to user features-->
</div>

<!-- When Logout button is clicked, it will call LogoutServlet-->
<form action="Logout">
    <input type="submit" value="logout">

</form>

</body>
</html>
