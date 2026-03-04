package com.proctorhub.servlet;

import com.proctorhub.BCrypt.BCrypt;
import com.proctorhub.beans.User;
import com.proctorhub.dao.LoginDao;
import com.proctorhub.dao.UserDao;
import com.proctorhub.dao.UserRoleDao;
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

    private UserService userService;


//    @Override
//    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
//    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = null;
        String institutionId = req.getParameter("instId");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");


        // check if institutionId exists with the school and email is not already associated with an account
        if (UserRoleDao.isValidInstitutionId(institutionId) && (!UserDao.doesEmailExist(email))) {

            if (ValidationUtils.emailPatternMatches(email) && ValidationUtils.passwordsMatch(password, confirmPassword)) {

                // discard extra password variable if validation passes
                confirmPassword = null;
                // reassign password to minimize exposure of plain text password in memory
                password = BCrypt.hashpw(password, BCrypt.gensalt());

                // create new user
                user = new User(email, password, institutionId);

                UserDao userDao = new UserDao();

                // add to db
                userDao.createUser(user);

                int emailCode = EmailVerificationCode.generateEmailToken();
                req.getSession().setAttribute("emailCode", emailCode);
                req.getSession().setAttribute("email", email);
                req.getRequestDispatcher("/account-verification").forward(req, resp);







                // TODO:  next step: send email verification

            } else {
                // handle errors: email pattern invalid and passwords do not match
                if (!ValidationUtils.emailPatternMatches(email)) {
                    String emailPatternInvalidFlash = "Email is not a valid format";
                    req.setAttribute("flash", emailPatternInvalidFlash);
                    req.getRequestDispatcher("register.jsp").forward(req, resp);
                } else {
                    String passwordsDoNotMatchFlash = "Passwords do not match";
                    req.setAttribute("flash", passwordsDoNotMatchFlash);
                    req.getRequestDispatcher("register.jsp").forward(req, resp);
                }
            }

        } else {
            // else handle errors: inst_id not in db, email already in db
            if (!UserRoleDao.isValidInstitutionId(institutionId)) {
                String institutionIdDoesNotExistFlash = "Institution Id does not exist";
                req.setAttribute("flash", institutionIdDoesNotExistFlash);
                req.getRequestDispatcher("register.jsp").forward(req, resp);
            } else {
                String emailAlreadyExistsFlash = "Email is already associated with an account";
                req.setAttribute("flash", emailAlreadyExistsFlash);
                req.getRequestDispatcher("register.jsp").forward(req, resp);
            }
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


