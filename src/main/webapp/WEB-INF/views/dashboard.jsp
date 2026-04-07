
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    // prevents user from re-accessing secure page by hitting back button after logout
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate" );
    response.setHeader("Pragma", "no-cache");
    response.setHeader("Expires", "0");

%>
<html>
<head>
    <meta charset="UTF-8" />
    <title>Dashboard</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css" />
</head>

<body class="dashboard-page">

<%@ include file="navigation.jsp"%>

<div class="dashboard-wrapper">

    <div class="page-header">
        <h1 class="page-heading">Dashboard</h1>
        <p class="welcome-message">Welcome back, <%=  request.getAttribute("firstName")  %>!</p>
    </div>

    <div class="dashboard-content">
        <p>Access your role-specific features below:</p>
        <div class="feature-cards">
            <div class="card">Create Exams</div>
            <div class="card">Book Exams</div>
            <div class="card">Assign Accommodations</div>
        </div>
    </div>
</div>


<%@ include file="footer.jsp"%>

</body>
</html>
