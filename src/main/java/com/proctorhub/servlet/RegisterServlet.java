package com.proctorhub.servlet;

import com.proctorhub.exceptions.DataAccessException;
import com.proctorhub.exceptions.InvalidCredentialsException;
import com.proctorhub.service.UserService;
import com.proctorhub.util.AuthTokenGenerator;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/register"})
public class RegisterServlet extends HttpServlet {


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String institutionId = req.getParameter("instId");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");


        UserService userService = new UserService();

        try {
            userService.registerUser(institutionId, email, password, confirmPassword);
            String emailToken = AuthTokenGenerator.generateEmailToken();
            req.getSession().setAttribute("emailCode", emailToken);
            req.getSession().setAttribute("email", email);

            // redirect to account verification page
            resp.sendRedirect(req.getContextPath() + "/account-verification");

        } catch (IllegalArgumentException exception) {
            req.getSession().setAttribute("flash", exception.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);

    }
}
}




