package com.proctorhub.servlet;

import other.DataStore;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.HttpConstraint;
import javax.servlet.annotation.ServletSecurity;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/forgot"})
@ServletSecurity(
        value = @HttpConstraint(rolesAllowed = {"admin", "disability_counselor", "professor", "student"})
)
public class ForgotPasswordServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/forgot.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String flash;
        if (username == null || username.trim().isEmpty()) {
            flash = "Username is required.";
            req.setAttribute("displayMsg", flash);
            req.getRequestDispatcher("/WEB-INF/views/forgot.jsp").forward(req, resp);
            return;
        }
        String token = DataStore.generateResetToken(username);
        if (token == null) {
            flash = "Unknown username.";
            req.setAttribute("displayMsg", flash);
            req.getRequestDispatcher("/WEB-INF/views/forgot.jsp").forward(req, resp);
            return;
        }
        String link = req.getRequestURL().toString().replace("/forgot", "/reset?token=" + token);
        // in a real system we'd email the link; here we just display it
        req.setAttribute("resetLink", link);
        req.setAttribute("displayMsg", "Password reset link generated. (shown below) ");
        req.getRequestDispatcher("/WEB-INF/views/forgot.jsp").forward(req, resp);
    }
}
