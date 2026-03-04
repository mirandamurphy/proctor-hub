package com.proctorhub.servlet;

import com.proctorhub.BCrypt.BCrypt;
import com.proctorhub.beans.User;
import com.proctorhub.dao.LoginDao;
import com.proctorhub.dao.UserDao;
import com.proctorhub.dao.UserRoleDao;
import com.proctorhub.exceptions.DataAccessException;
import com.proctorhub.exceptions.InvalidCredentialsException;
import com.proctorhub.service.UserService;
import com.proctorhub.util.EmailVerificationCode;
import com.proctorhub.util.ValidationUtils;

import java.io.IOException;
import java.util.Random;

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
            int emailCode = EmailVerificationCode.generateEmailToken();
            req.getSession().setAttribute("emailCode", emailCode);
            req.getSession().setAttribute("email", email);

            // redirect to account verification page
            resp.sendRedirect(req.getContextPath() + "/account-verification");

        } catch (InvalidCredentialsException exception) {
            req.getSession().setAttribute("flash", exception.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
    }
}
}












//            HttpServletRequest hreq = req;
//            hreq.getSession().setAttribute("flash", "Account created. Please log in.");
//            resp.sendRedirect(req.getContextPath() + "/login");
//        } else {
//    flash = "All fields are required.";
//    req.setAttribute("flash", flash);
//    req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
//    return;
//}


