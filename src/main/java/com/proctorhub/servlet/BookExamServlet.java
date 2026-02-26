package com.proctorhub.servlet;

import com.proctorhub.store.DataStore;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(urlPatterns = {"/book"})
public class BookExamServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String studentId = req.getParameter("studentId");
        String examIdStr = req.getParameter("examId");

        String msg;
        if (examIdStr == null) {
            msg = "Invalid request.";
        } else {
            try {
                int examId = Integer.parseInt(examIdStr);
                String error = DataStore.book(studentId, examId);
                msg = (error == null) ? "Booked successfully in Proctor Hub!" : error;
            } catch (NumberFormatException nfe) {
                msg = "Invalid exam ID.";
            }
        }

        req.getSession().setAttribute("flash", msg);
        resp.sendRedirect(req.getContextPath() + "/");
    }
}
