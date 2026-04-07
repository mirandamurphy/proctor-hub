package com.proctorhub.servlet;


import com.proctorhub.dao.UserDao;
import com.proctorhub.dao.UserRoleDao;
import com.proctorhub.service.UserService;
import com.proctorhub.service.EmailService;
import com.proctorhub.service.UserServiceFacade;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * This Servlet allows users register for an account.
 * If they have a valid institution id, they will receive an email
 * that contains a verification token.
 * If all registration inputs are valid, they will be redirected to
 * the account-verification to enter the emailed token.
 * A facade is used to simplify the interface the Servlet interacts with
 * @author Miranda
 */

@WebServlet(urlPatterns = {"/register"})
public class RegistrationServlet extends HttpServlet {

    private static final Logger LOGGER = LoggerFactory.getLogger(RegistrationServlet.class);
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
        System.out.println("registration hit");
        req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String instId = req.getParameter("instId");
        String email = req.getParameter("email");
        String firstName = req.getParameter("firstName");
        String lastName = req.getParameter("lastName");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");

        try {
            String emailToken = facade.register(instId, email, firstName, lastName, password, confirmPassword);
            req.getSession().setAttribute("emailToken", emailToken);
            req.getSession().setAttribute("email", email);
            req.getSession().setAttribute("instId", instId);

            resp.sendRedirect(req.getContextPath() + "/account-verification");

        } catch (IllegalArgumentException e) {
            req.getSession().setAttribute("displayMsg", e.getMessage());
            LOGGER.error("IllegalArgumentException: ", e);
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);

        }
    }
}




