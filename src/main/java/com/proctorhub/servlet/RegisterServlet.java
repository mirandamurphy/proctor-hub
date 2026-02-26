package com.proctorhub.servlet;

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
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");

        boolean isPasswordInputValid(password, confirmPassword){
            if(!password.isEmpty() && !confirmPassword.isEmpty()){
                return true;
            }
        }

        boolean arePasswordsEqual(password, confirmPassword){
            if(!password.equals(confirmPassword)){

            }

        }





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
