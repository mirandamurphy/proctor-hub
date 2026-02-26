package com.proctorhub.servlet;
import com.proctorhub.BCrypt.BCrypt;
import com.proctorhub.beans.User;
import com.proctorhub.dao.LoginDao;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet(urlPatterns = "/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private LoginDao loginDao;

    // not keeping getting user credentials as doGet, testing if it works right now
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
       String username = request.getParameter("username");
       String password = request.getParameter("password");

       User user = loginDao.get
       // hash password for first time
       String hashedPwd = BCrypt.hashpw(password, BCrypt.gensalt());
       // check if an unencrypted password matches one that has previously been hashed
        if(BCrypt.checkpw(password, hashedPwd)){
            // it matches
            if()
            }
        } else {
            // it does not match
        }

       // replace with what is saved in db
       // User user = loginDao.validateCredentials(username, password);

       if(username.equals("dummy") && password.equals("dummy")){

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
