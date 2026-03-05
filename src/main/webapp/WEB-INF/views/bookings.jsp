<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*" %>
<%@ page import="com.proctorhub.model.*" %>
<%@ page import="com.proctorhub.beans.Booking" %>
<%@ page import="com.proctorhub.beans.Exam" %>

<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8" />
  <title>Proctor Hub - My Bookings</title>
  <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/style.css" />
</head>

<body>

  <!-- ================= NAVBAR ================= -->
  <nav class="navbar">
    <div class="nav-container">
      <a href="<%= request.getContextPath() %>/" class="logo">
        Proctor Hub
      </a>

      <div class="nav-actions">
        <% String user = (String) session.getAttribute("currentUser");
           if (user != null) { %>
          <span class="muted">Hello, <%= user %></span>
          <a href="<%= request.getContextPath() %>/account" class="login-btn" style="margin-left:8px;">Account</a>
          <a href="<%= request.getContextPath() %>/logout" class="login-btn" style="margin-left:8px;">Logout</a>
        <% } else { %>
          <a href="<%= request.getContextPath() %>/login" class="login-btn">
            Login
          </a>
          <a href="<%= request.getContextPath() %>/register" class="login-btn" style="margin-left:8px;">
            Register
          </a>
        <% } %>
      </div>
    </div>
  </nav>

  <div class="container">

    <!-- Back Button (Top Left) -->
    <div class="top-back">
      <a href="<%= request.getContextPath() %>/" class="back-btn">
        <span class="arrow">←</span> Back to Home
      </a>
    </div>

    <header class="header">
      <h1>My Bookings</h1>
    </header>

    <% String flash = (String) request.getAttribute("flash"); %>
    <% if (flash != null) { %>
      <div class="flash"><%= flash %></div>
    <% } %>

    <%
      String studentId = (String) request.getAttribute("studentId");
      if (studentId == null) studentId = "";

      List<Booking> bookings = (List<Booking>) request.getAttribute("bookings");
      List<Exam> exams = (List<Exam>) request.getAttribute("exams");

      Map<Integer, Exam> examMap = new HashMap<>();
      if (exams != null) {
        for (Exam e : exams) examMap.put(e.getId(), e);
      }
    %>

    <section class="card">
      <h2>Student ID: <span class="pill"><%= studentId %></span></h2>

      <% if (bookings == null || bookings.isEmpty()) { %>
        <p class="muted-2">No bookings found.</p>
      <% } else { %>

        <table>
          <thead>
            <tr>
              <th>Booking #</th>
              <th>Course</th>
              <th>Title</th>
              <th>Date</th>
              <th>Time</th>
              <th>Room</th>
              <th>Cancel</th>
            </tr>
          </thead>

          <tbody>
          <% for (Booking b : bookings) {
               Exam e = examMap.get(b.getExamId());
          %>
            <tr>
              <td><%= b.getBookingId() %></td>
              <td><%= (e == null) ? "?" : e.getCourseCode() %></td>
              <td><%= (e == null) ? "?" : e.getTitle() %></td>
              <td><%= (e == null) ? "?" : e.getDate() %></td>
              <td><%= (e == null) ? "?" : e.getTime() %></td>
              <td><%= (e == null) ? "?" : e.getRoom() %></td>
              <td>
                <form method="post" action="<%= request.getContextPath() %>/cancel" class="inline">
                  <input type="hidden" name="studentId" value="<%= studentId %>" />
                  <input type="hidden" name="bookingId" value="<%= b.getBookingId() %>" />
                  <button type="submit" class="danger">Cancel</button>
                </form>
              </td>
            </tr>
          <% } %>
          </tbody>
        </table>

      <% } %>
    </section>

    <footer class="footer">
      Proctor Hub (MVP base)
    </footer>

  </div>
</body>
</html>