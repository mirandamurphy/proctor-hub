package com.proctorhub.servlet;


import com.proctorhub.service.UserService;
import com.proctorhub.util.AuthTokenGenerator;
import com.proctorhub.util.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/register"})
public class RegisterServlet extends HttpServlet {

    private static final Logger LOGGER = LoggerFactory.getLogger(RegisterServlet.class);


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String instId = req.getParameter("instId");
        String email = req.getParameter("email");
        String firstName = req.getParameter("firstName");
        String lastName = req.getParameter("lastName");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");

        LOGGER.info("InstId: {}", instId);
        LOGGER.info("Email: {}", email);


        UserService userService = new UserService();

        try {
            userService.registerUser(instId, email, firstName, lastName, password, confirmPassword);
            String emailToken = EmailService.sendVerificationEmail(email);
            req.getSession().setAttribute("emailCode", emailToken);
            req.getSession().setAttribute("email", email);
            req.getSession().setAttribute("instId", instId);

            LOGGER.info("Email: {} Email Token: {}", email, emailToken);

            resp.sendRedirect(req.getContextPath() + "/account-verification");

        } catch (IllegalArgumentException e) {
            String displayMsg = "Error encountered when registering account. Please contact support.";
            req.getSession().setAttribute("displayMsg", displayMsg);
            LOGGER.error("IllegalArgumentException: ", e);
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);

        }
    }
}




