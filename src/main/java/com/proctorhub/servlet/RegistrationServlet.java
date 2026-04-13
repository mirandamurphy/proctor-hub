package com.proctorhub.servlet;


import com.proctorhub.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.inject.Inject;

/**
 * Servlet for user registration.
 * Validates input, registers the user, and redirects to account verification.
 * Uses {@link UserAccountService} as a facade for registration logic.
 */
@WebServlet(urlPatterns = {"/register"})
public class RegistrationServlet extends HttpServlet {

    @Inject
    private UserAccountService userAccountService;

    /**
     * Forwards GET requests to the registration view.
     *
     * @param req  the HTTP request
     * @param resp the HTTP response
     * @throws ServletException if forwarding fails
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
    }

    /**
     * Registers a new user and redirects to the verification page on success.
     * Re-renders the registration view with an error message on failure.
     *
     * @param req  the HTTP request containing {@code instId}, {@code email}, {@code firstName},
     *             {@code lastName}, {@code password}, and {@code confirmPassword} parameters
     * @param resp the HTTP response
     * @throws ServletException if forwarding fails
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String instId = req.getParameter("instId");
        String email = req.getParameter("email");
        String firstName = req.getParameter("firstName");
        String lastName = req.getParameter("lastName");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");

        try {
            String token = userAccountService.registerUser(email, password, confirmPassword, instId, firstName, lastName);
            req.getSession().setAttribute("token", token);
            req.getSession().setAttribute("email", email);
            req.getSession().setAttribute("instId", instId);

            resp.sendRedirect(req.getContextPath() + "/verify");

        } catch (IllegalArgumentException e) {
            req.setAttribute("alertMessage", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);

        }
    }
}




