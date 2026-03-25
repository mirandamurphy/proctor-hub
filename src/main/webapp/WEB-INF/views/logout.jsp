<%--
  Logout page
--%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
         pageEncoding="ISO-8859-1"%>
<%
    // Invalidate the session and redirect to login.jsp
    session.invalidate();
    session.removeAttribute("email");
    response.sendRedirect("login.jsp");
%>

