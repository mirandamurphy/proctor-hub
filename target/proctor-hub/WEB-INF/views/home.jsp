<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*" %>
<%@ page import="com.proctorhub.model.Exam" %>

<!DOCTYPE html>
      <html>

      <head>
        <meta charset="UTF-8" />
        <title>Proctor Hub - Home</title>
        <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/style.css">
      </head>

      <body>
        <div class="container">

          <header class="header">
            <h1>Proctor Hub</h1>
            <p class="muted">Student exam booking (MVP) — Tomcat 9 + Servlets/JSP.</p>
          </header>

          <!-- Flash Message -->
          <% String flash=(String) request.getAttribute("flash"); if (flash !=null) { %>
            <div class="flash">
              <%= flash %>
            </div>
            <% } %>

              <!-- Available Exams -->
              <section class="card">
                <h2>Available Exams</h2>

                <table>
                  <thead>
                    <tr>
                      <th>Course</th>
                      <th>Title</th>
                      <th>Date</th>
                      <th>Time</th>
                      <th>Room</th>
                      <th>Seats Left</th>
                      <th>Book</th>
                    </tr>
                  </thead>

                  <tbody>
                    <% List<Exam> exams = (List<Exam>) request.getAttribute("exams");

                        if (exams != null && !exams.isEmpty()) {
                        for (Exam e : exams) {
                        %>
                        <tr>
                          <td>
                            <%= e.getCourseCode() %>
                          </td>
                          <td>
                            <%= e.getTitle() %>
                          </td>
                          <td>
                            <%= e.getDate() %>
                          </td>
                          <td>
                            <%= e.getTime() %>
                          </td>
                          <td>
                            <%= e.getRoom() %>
                          </td>
                          <td>
                            <%= e.getSeatsLeft() %>
                          </td>
                          <td>
                            <form method="post" action="<%= request.getContextPath() %>/book" class="inline">
                              <input type="hidden" name="examId" value="<%= e.getId() %>" />

                              <input type="text" name="studentId" placeholder="Student ID" required />

                              <button type="submit">Book</button>
                            </form>
                          </td>
                        </tr>
                        <% } } else { %>
                          <tr>
                            <td colspan="7">No exams available.</td>
                          </tr>
                          <% } %>
                  </tbody>
                </table>
              </section>

              <!-- View Bookings -->
              <section class="card">
                <h2>View My Bookings</h2>

                <form method="get" action="<%= request.getContextPath() %>/my-bookings" class="row">

                  <input type="text" name="studentId" placeholder="Enter Student ID" required />

                  <button type="submit">View</button>
                </form>
              </section>

              <footer class="footer muted">
                Proctor Hub (MVP base)
              </footer>

        </div>
      </body>

      </html>