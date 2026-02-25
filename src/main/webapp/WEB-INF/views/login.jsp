<%--

--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    // Get entered username and password
    String enteredUsername = request.getParameter("username");
    String enteredPassword = request.getParameter("password");

    String username = // username from db
    //password from db

    if{

    // Validate entered username exists in database
    // If username !exist, display message, prompt user to register
    // If username exists, validate enteredPassword equals userPassword

    // If authentication is successful, set username in session and redirect to dashboard.jsp
    session.setAttribute("username", username);
    response.sendRedirect("dashboard.jsp");
    } else {
    // If authentication fails, redirect back to index.jsp (jsp name to change) with an error parameter
    response.sendRedirect("userloginpage.jsp?error=1");
    }
%>
