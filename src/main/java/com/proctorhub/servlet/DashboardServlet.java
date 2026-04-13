package com.proctorhub.servlet;

import com.proctorhub.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Servlet for the secure dashboard page.
 * Redirects unauthenticated users to login, then forwards authenticated
 * users to the dashboard view with their profile attributes.
 *
 */
@WebServlet(urlPatterns = "/dashboard")
public class DashboardServlet extends HttpServlet {
    private static final Logger LOGGER = LoggerFactory.getLogger(DashboardServlet.class);


    /**
     * Handles GET requests to the dashboard.
     * Validates the session, sets cache headers, and forwards to the dashboard view.
     *
     * @param req  the HTTP request
     * @param resp the HTTP response
     * @throws ServletException if forwarding fails
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if ((session == null) || (session.getAttribute("user") == null)) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        resp.setHeader("Cache-Control", "no-cache, no-store, must-revalidate" );
        resp.setHeader("Pragma", "no-cache");
        resp.setHeader("Expires", "0");

        User user = (User) session.getAttribute("user");
        req.setAttribute("email", user.getEmail());
        req.setAttribute("firstName", user.getFirstName());
        LOGGER.info("First name session attribute set to: {}", user.getFirstName());
        req.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(req, resp);
    }
}