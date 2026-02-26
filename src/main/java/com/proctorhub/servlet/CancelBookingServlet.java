package com.proctorhub.servlet;

import com.proctorhub.store.DataStore;

import javax.servlet.ServletException;
import javax.servlet.annotation.HttpConstraint;
import javax.servlet.annotation.ServletSecurity;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(urlPatterns = {"/cancel"})
@ServletSecurity(
        value = @HttpConstraint(rolesAllowed = {"admin","student"})
)
public class CancelBookingServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String studentId = req.getParameter("studentId");
        String bookingIdStr = req.getParameter("bookingId");

        String msg;
        String sid = (studentId == null) ? "" : studentId.trim();

        if (bookingIdStr == null) {
            msg = "Invalid request.";
        } else {
            try {
                int bookingId = Integer.parseInt(bookingIdStr);
                String error = DataStore.cancel(sid, bookingId);
                msg = (error == null) ? "Cancelled successfully." : error;
            } catch (NumberFormatException nfe) {
                msg = "Invalid booking ID.";
            }
        }

        req.getSession().setAttribute("flash", msg);
        resp.sendRedirect(req.getContextPath() + "/my-bookings?studentId=" + sid);
    }
}
