package com.proctorhub.servlet;

import com.proctorhub.BCrypt.BCrypt;
import com.proctorhub.dao.LoginDao;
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
        String institutionId = req.getParameter("instId");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");

        // takes inst_id and returns number based on regrex pattern
        int roleId = ValidationUtils.assignRoleById(institutionId);

        /**
         * 1. Check if inst_id entered is a valid pattern for the system
         */
        if(roleId == 0){
            // display error message; not valid inst_id can't register
        } else if(ValidationUtils.emailPatternMatches(email) && ValidationUtils.passwordsMatch(password, confirmPassword)){
            // discard extra password variable if validation passes
            confirmPassword = null;
            // reassign password to minimize exposure of plain text pswd in memory
            password =  BCrypt.hashpw(password,BCrypt.gensalt());

            LoginDao dao = new LoginDao();
            dao.set
        } {

        }

        // if registration input is valid, send user email verification link, save data to db,  register user


        // hash password for first time
        // reassign password variable
        //String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

        if(BCrypt.checkpw(password, hashedPassword)){
            // it matches
//        ValidationUtils.isPasswordNullOrEmpty(password);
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
