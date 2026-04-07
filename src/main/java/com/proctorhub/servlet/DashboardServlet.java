package com.proctorhub.servlet;

import com.proctorhub.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/** This servlet allows authenticated users to access secure dashboard page
 * The page allows users to access the features they have permission for.
 * @author Miranda
 */

@WebServlet(urlPatterns = "/dashboard")
public class DashboardServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // check session before letting into secure page
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        // set cache headers before forwarding
        resp.setHeader("Cache-Control", "no-cache, no-store, must-revalidate" );
        resp.setHeader("Pragma", "no-cache");
        resp.setHeader("Expires", "0");

        // forward to view
        User user = (User) session.getAttribute("user");
        req.setAttribute("email", user.getEmail());
        req.setAttribute("firstName", user.getFirstName());
        req.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(req, resp);
    }
}