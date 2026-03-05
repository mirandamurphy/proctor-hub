package com.proctorhub.servlet;
import com.proctorhub.BCrypt.BCrypt;
import com.proctorhub.beans.User;
import com.proctorhub.dao.LoginDao;
import com.proctorhub.exceptions.InvalidCredentialsException;
import com.proctorhub.service.UserService;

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


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       String email = req.getParameter("email");
       String password = req.getParameter("password");

        UserService userService = new UserService();

       try{
           User user = userService.verifyLoginCredentials(email, password);

           HttpSession session = req.getSession();
           session.setAttribute("user", user);
           // call dashboard.jsp
           resp.sendRedirect(req.getContextPath() + "/dashboard.jsp");
        } catch (InvalidCredentialsException exception) {
           req.getSession().setAttribute("flash", exception.getMessage());
           req.getRequestDispatcher("/WEB-INF/views/bookings.jsp").forward(req, resp);
       }
       }
    }

