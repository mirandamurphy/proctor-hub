<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8"/>
    <title>ProctorHub</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css"/>
</head>
<body class="landing-page">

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

<section class="hero">
    <div class="announcement-wrapper">
        <div class="announcement">
            Now in beta! Your exam, your way.
        </div>
    </div>

    <p class="page-subheading">Exam booking made simple, for everyone. <br>
    <span>One platform for students, professors, and disability counselors.</span></p>
        <a href="<%= request.getContextPath() %>/register" class="btn-cta">Register now</a>

    <ul class="feature-cards">
        <li> Professors post exams</li>
        <li> Students pick their slot</li>
        <li> Counselors upload accommodations</li>
        <li> Everything auto-applied at booking</li>
    </ul>

    </section>

<div class="footer">
    <footer>
        <p>Proctor Hub</p>
    </footer>
</div>

</body>
</html>


