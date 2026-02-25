<%--
  Logout page
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    // Remove username from session and redirect to home.jsp to allow for login again

    // Called when every logout button is clicked
    session.removeAttribute("username");
    response.sendRedirect("index.jsp");

%>

