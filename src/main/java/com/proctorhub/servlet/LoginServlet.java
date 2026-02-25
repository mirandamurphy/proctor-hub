package com.proctorhub.servlet;

import com.proctorhub.dao.LoginDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * @author Miranda
 */
@WebServlet(urlPatterns = "/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // not keeping getting user credentials as doGet, testing if it works right now
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
       String username = request.getParameter("username");
       String password = request.getParameter("password");

        LoginDao loginDao = new LoginDao();

       // if true -> set data in session and redirect to dashboard
        // if false -> redirect back to login page and do not allow in secure pages
        // TODO: update with password-hashing
       if(loginDao.validateCredentials(username, password)){

           // set data in session; username entered at login
           HttpSession session = request.getSession();
           session.setAttribute("username", username);
           // call dashboard.jsp
           response.sendRedirect("dashboard.jsp");
        } else {
           // redirect back to login.jsp if credentials are not correct
           response.sendRedirect("login.jsp");
       }
    }
}
