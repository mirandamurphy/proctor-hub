package com.proctorhub.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(urlPatterns = {"/logout"})
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // preserve a flash message across invalidation
        HttpSession old = req.getSession(false);
        String flash = null;
        if (old != null) {
            flash = (String) old.getAttribute("flash");
            old.invalidate();
        }
        HttpSession session = req.getSession(true);
        session.setAttribute("flash", "You have been logged out.");
        if (flash != null) {
            // carry old flash if any
            session.setAttribute("flash", flash);
        }

        resp.sendRedirect(req.getContextPath() + "/");
    }
}
