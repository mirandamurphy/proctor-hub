package com.proctorhub.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/reset"})
public class ResetServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String token = req.getParameter("token");
        String user = com.proctorhub.store.DataStore.validateResetToken(token);
        if (user == null) {
            req.getSession().setAttribute("flash", "Invalid reset token.");
            resp.sendRedirect(req.getContextPath() + "/forgot");
            return;
        }
        req.setAttribute("token", token);
        req.getRequestDispatcher("/WEB-INF/views/reset.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String token = req.getParameter("token");
        String password = req.getParameter("password");
        String confirm = req.getParameter("confirm");

        if (token == null || password == null || confirm == null) {
            req.setAttribute("flash", "All fields are required.");
            req.setAttribute("token", token);
            req.getRequestDispatcher("/WEB-INF/views/reset.jsp").forward(req, resp);
            return;
        }

        if (!password.equals(confirm)) {
            req.setAttribute("flash", "Passwords do not match.");
            req.setAttribute("token", token);
            req.getRequestDispatcher("/WEB-INF/views/reset.jsp").forward(req, resp);
            return;
        }

        String err = com.proctorhub.store.DataStore.resetPassword(token, password);
        if (err != null) {
            req.setAttribute("flash", err);
            req.setAttribute("token", token);
            req.getRequestDispatcher("/WEB-INF/views/reset.jsp").forward(req, resp);
            return;
        }

        req.getSession().setAttribute("flash", "Password changed; please log in.");
        resp.sendRedirect(req.getContextPath() + "/login");
    }
}
