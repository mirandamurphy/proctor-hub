package com.proctorhub.servlet;

import com.proctorhub.beans.Booking;
import com.proctorhub.store.DataStore;

import javax.servlet.ServletException;
import javax.servlet.annotation.HttpConstraint;
import javax.servlet.annotation.ServletSecurity;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(urlPatterns = {"/my-bookings"})
@ServletSecurity(
        value = @HttpConstraint(rolesAllowed = {"admin","student"})
)
public class MyBookingsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String studentId = req.getParameter("studentId");
        if (studentId == null) studentId = "";

        String sid = studentId.trim();

        List<Booking> bookings = DataStore.getBookingsForStudent(sid);

        req.setAttribute("studentId", sid);
        req.setAttribute("bookings", bookings);
        req.setAttribute("exams", DataStore.getExams());

        String flash = (String) req.getSession().getAttribute("flash");
        if (flash != null) {
            req.setAttribute("flash", flash);
            req.getSession().removeAttribute("flash");
        }

        req.getRequestDispatcher("/WEB-INF/views/bookings.jsp").forward(req, resp);
    }
}
