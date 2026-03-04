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
  <div class="container">
    <header class="header">
      <h1>Proctor Hub — My Bookings</h1>
      <a class="link" href="<%= request.getContextPath() %>/">← Back to Home</a>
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
      for (Exam e : exams) examMap.put(e.getId(), e);
    %>

    <section class="card">
      <h2>Student ID: <span class="pill"><%= studentId %></span></h2>

      <% if (bookings == null || bookings.isEmpty()) { %>
        <p class="muted">No bookings found.</p>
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
  </div>
</body>
</html>
