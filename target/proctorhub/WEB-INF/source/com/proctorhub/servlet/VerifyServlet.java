package com.proctorhub.servlet;

import com.proctorhub.service.UserAccountService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet for user account verification.
 * Validates token input, verifies account, and redirects to log in.
 * Uses {@link UserAccountService} as a facade for verification logic.
 */
@WebServlet(urlPatterns = {"/verify"})
public class VerifyServlet extends HttpServlet {

    private static final Logger LOGGER = LoggerFactory.getLogger(VerifyServlet.class);

    @Inject
    private UserAccountService userAccountService;


    /**
     * Forwards GET requests to the verification view.
     *
     * @param req  the HTTP request
     * @param resp the HTTP response
     * @throws ServletException if forwarding fails
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/verify.jsp").forward(req, resp);
    }

    /**
     * Verifies user account and redirects to the login page on success.
     * Re-renders the verification view with an error message on failure or resend.
     *
     * @param req  the HTTP request containing {@code action} and {@code enteredToken} parameters,
     *             and session attributes {@code token}, {@code email}, and {@code instId}
     * @param resp the HTTP response
     * @throws ServletException if forwarding fails
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String action = req.getParameter("action");
        String token = (String) req.getSession().getAttribute("token");
        String enteredToken = req.getParameter("enteredToken");
        String email = (String) req.getSession().getAttribute("email");
        String instId = (String) req.getSession().getAttribute("instId");

        try{
            if("resend".equals(action)) {
                token = userAccountService.resendVerificationEmail(email);
                req.getSession().setAttribute("token", token);
                req.setAttribute("alertMessage", "Verification code resent. Please check your email.");
                req.getRequestDispatcher("/WEB-INF/views/verify.jsp").forward(req, resp);
                return;
            }
            // normal verification
            userAccountService.verifyAccount(instId, enteredToken, token);
            req.getSession().removeAttribute("token");
            req.getSession().removeAttribute("email");
            req.getSession().removeAttribute("instId");
            resp.sendRedirect(req.getContextPath() + "/login");
        } catch (IllegalArgumentException e) {
            LOGGER.error("IllegalArgumentException: ", e);
            req.setAttribute("alertMessage", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/verify.jsp").forward(req, resp);
        }
    }
}


