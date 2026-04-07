package com.proctorhub.servlet;
import com.proctorhub.dao.UserDao;
import com.proctorhub.dao.UserRoleDao;
import com.proctorhub.model.User;
import com.proctorhub.service.EmailService;
import com.proctorhub.service.UserService;
import com.proctorhub.service.UserServiceFacade;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * This Servlet allows users to log in to their account.
 * If they are an authenticated user, they will be redirected to the dashboard
 * A facade is used to simplify the interface the Servlet interacts with
 * @author Miranda
 */

@WebServlet(urlPatterns = "/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserServiceFacade facade;

    @Override
    public void init(){
        UserDao userDao = new UserDao();
        UserRoleDao userRoleDao = new UserRoleDao();
        UserService userService = new UserService(userDao, userRoleDao);
        EmailService emailService = new EmailService();
        facade = new UserServiceFacade(userService, emailService);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(true);
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try {
            User user = facade.login(email, password);
            session.setAttribute("user", user);
            resp.sendRedirect(req.getContextPath() + "/dashboard");
        } catch (IllegalArgumentException e) {
            req.setAttribute("alertMessage", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
        }
    }
}

