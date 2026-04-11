package com.proctorhub.servlet;
import com.proctorhub.dao.UserDao;
import com.proctorhub.dao.UserRoleDao;
import com.proctorhub.model.User;
import com.proctorhub.service.AuthFacade;
import com.proctorhub.service.UserService;
import com.proctorhub.service.RegistrationFacade;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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
    private Logger LOGGER;
    private AuthFacade authFacade;

    @Override
    public void init() throws ServletException {
        super.init();
        UserDao userDao = new UserDao();
        UserRoleDao userRoleDao = new UserRoleDao();
        UserService userService = new UserService(userDao, userRoleDao);
        authFacade = new AuthFacade(userService);
        LOGGER = LoggerFactory.getLogger(LoginServlet.class);
        LOGGER.info("LoginServlet initialized");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LOGGER.info("LoginServlet doGet Called");
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LOGGER.info("LoginServlet doPost Called");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try {
            User user = authFacade.login(email, password);
            req.getSession().setAttribute("user", user);
            req.getSession().setAttribute("firstName", user.getFirstName());
            LOGGER.info("First name session attribute set to: {}", user.getFirstName());
            resp.sendRedirect(req.getContextPath() + "/dashboard");
        } catch (IllegalArgumentException e) {
            req.setAttribute("alertMessage", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
        }
    }
}

