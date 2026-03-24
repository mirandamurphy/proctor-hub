package com.proctorhub.servlet;


import com.proctorhub.service.UserService;
import com.proctorhub.util.AuthTokenGenerator;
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

    private static final Logger LOG = LoggerFactory.getLogger(RegisterServlet.class);


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String instId = req.getParameter("instId");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");

        LOG.info("InstId: {}", instId);
        LOG.info("Email: {}", email);


        UserService userService = new UserService();

        try {
            userService.registerUser(instId, email, password, confirmPassword);
            String emailToken = AuthTokenGenerator.generateEmailToken();
            req.getSession().setAttribute("emailCode", emailToken);
            req.getSession().setAttribute("email", email);

            LOG.info("Email: {} Email Token: {}", email, emailToken);

            resp.sendRedirect(req.getContextPath() + "/account-verification");

        } catch (IllegalArgumentException exception) {
            req.getSession().setAttribute("flash", exception.getMessage());
            LOG.error("IllegalArgumentException: ", exception);
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);

        }
    }
}




