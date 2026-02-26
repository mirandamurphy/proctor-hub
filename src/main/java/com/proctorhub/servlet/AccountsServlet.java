package com.proctorhub.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.proctorhub.store.DataStore;

@WebServlet(urlPatterns = {"/account"})
public class AccountsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("currentUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        req.getRequestDispatcher("/WEB-INF/views/accounts.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("currentUser") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        String user = (String) session.getAttribute("currentUser");
        String oldpw = req.getParameter("oldPassword");
        String newpw = req.getParameter("newPassword");
        String confirm = req.getParameter("confirmPassword");
        String flash;
        if (oldpw == null || newpw == null || confirm == null
                || oldpw.isEmpty() || newpw.isEmpty() || confirm.isEmpty()) {
            flash = "All fields are required.";
        } else if (!newpw.equals(confirm)) {
            flash = "New passwords do not match.";
        } else {
            flash = DataStore.changePassword(user, oldpw, newpw);
            if (flash == null) {
                flash = "Password updated.";
            }
        }
        req.setAttribute("flash", flash);
        req.getRequestDispatcher("/WEB-INF/views/accounts.jsp").forward(req, resp);
    }
}
