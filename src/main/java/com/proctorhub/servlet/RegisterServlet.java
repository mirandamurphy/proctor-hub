package com.proctorhub.servlet;

import com.proctorhub.BCrypt.BCrypt;
import com.proctorhub.beans.User;
import com.proctorhub.dao.LoginDao;
import com.proctorhub.dao.UserDao;
import com.proctorhub.dao.UserRoleDao;
import com.proctorhub.util.ValidationUtils;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/register"})
public class RegisterServlet extends HttpServlet {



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


        // check if the user entered a valid institutionId
        // if true, proceed with rest of validation checks
        if(UserRoleDao.isValidInstitutionId(institutionId)) {

            if (ValidationUtils.emailPatternMatches(email) && ValidationUtils.passwordsMatch(password, confirmPassword)) {
                // discard extra password variable if validation passes
                confirmPassword = null;
                // reassign password to minimize exposure of plain text pswd in memory
                password = BCrypt.hashpw(password, BCrypt.gensalt());

                // create new user
                user = new User(email, password, institutionId);

                UserDao userDao = new UserDao();

                // add to db
                userDao.createUser(user);

            }
        } // if all validations pass, proceed with registration, next step: send email verification



            //String flash;

//        flash = "Passwords do not match.";
//        req.setAttribute("flash", flash);
//        req.getRequestDispatcher("register.jsp").forward(req, resp);






//
//        String flash;
//        if (email != null && !username.trim().isEmpty()
//                && password != null && !password.isEmpty()
//                && confirm != null && !confirm.isEmpty()) {
//            if (!password.equals(confirm)) {
//                flash = "Passwords do not match.";
//                req.setAttribute("flash", flash);
//                req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
//                return;
//            }
//
//            String err = com.proctorhub.store.DataStore.registerUser(username, password);
//            if (err != null) {
//                req.setAttribute("flash", err);
//                req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
//                return;
//            }
//
//            HttpServletRequest hreq = req;
//            hreq.getSession().setAttribute("flash", "Account created. Please log in.");
//            resp.sendRedirect(req.getContextPath() + "/login");
//        } else {
//    flash = "All fields are required.";
//    req.setAttribute("flash", flash);
//    req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
//    return;
//}
    }
}
