package com.proctorhub.servlet;

import com.proctorhub.model.User;
import com.proctorhub.service.UserAccountService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet for user login.
 * Redirects authenticated users to the dashboard.
 * Uses {@link UserAccountService} as a facade for authentication logic.
 */
@WebServlet(urlPatterns = "/login")
public class LoginServlet extends HttpServlet {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoginServlet.class);

   @Inject
    private UserAccountService userAccountService;

    /**
     * Forwards GET requests to the login view.
     *
     * @param req  the HTTP request
     * @param resp the HTTP response
     * @throws ServletException if forwarding fails
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    /**
     * Authenticates the user and redirects to the dashboard on success.
     * Re-renders the login view with an error message on failure.
     *
     * @param req  the HTTP request containing {@code email} and {@code password} parameters
     * @param resp the HTTP response
     * @throws ServletException if forwarding fails
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LOGGER.info("LoginServlet doPost Called");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try {
            User user = userAccountService.login(email, password);
            req.getSession().setAttribute("user", user);
            req.getSession().setAttribute("firstName", user.getFirstName());
            LOGGER.info("First name session attribute set to: {}", user.getFirstName());
            resp.sendRedirect(req.getContextPath() + "/dashboard");
        } catch (IllegalArgumentException e) {
            req.setAttribute("alertMessage", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
        }
    }
}

