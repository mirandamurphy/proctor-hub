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
 * This Servlet allows users to log in to their account.
 * If they are an authenticated user, they will be redirected to the dashboard.
 * A facade is used to simplify the interface the Servlet interacts with
 * @author Miranda
 */

@WebServlet(urlPatterns = "/login")
public class LoginServlet extends HttpServlet {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoginServlet.class);

   @Inject
    private UserAccountService userAccountService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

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

