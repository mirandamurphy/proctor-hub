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
        /*
        TODO: This should be added to ALL secure pages:

        label = Cache-Control
        instructions: no-cache, no-store, must-revalidate
        no-cache = allows cache to store a response but requires revalidation before reuse
        no-store = prevents response from being stored in any cache
        must-revalidate = prevents reuse of stale request when they are disconnected from origin server
                          - action is dependent on stored HTTP response state,
                          - state is determined by age (time elapsed since the response was generated)
                          while fresh: response can be stored in caches and reused
                          if stale: response must be revalidated by origin server before reuse
        */
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate" ); // works on HTTP 1.1
        response.setHeader("Pragma", "no-cache"); // works on HTTP 1.0
        response.setHeader("Expires", "0"); // works on proxy server

        // Check if user is logged in to access secure page (*needs to be added to every secure page*)
        // Verifies for 1 browser(session): if logged in on Chrome and user goes to Safari, will need to login again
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
