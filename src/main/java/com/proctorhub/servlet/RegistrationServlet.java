package com.proctorhub.servlet;

import com.proctorhub.dao.MySQLUserRepository;
import com.proctorhub.dao.UserRepository;
import com.proctorhub.dao.UserRoleRepository;
import com.proctorhub.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.inject.Inject;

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


    @Inject
    private UserAccountFacade account;

//
//    @Override
//    public void init() throws ServletException {
//        super.init();
//        UserRepository = mySQLUserRepository
//        UserRoleRepository userRoleRepository;
//        RegistrationValidator registrationValidator = new RegistrationValidator();
//        RegistrationService registrationService;
//        AccountVerificationService accountVerificationService;
//        LoginService loginService;
//        EmailService emailService;
//        PasswordService passwordService;
//        account= new UserAccountFacade(registrationValidator)
//    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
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

        LOGGER.info("Registration params inst id: {} email:{} firstName:{} lastname:{} password:{} confirmPassword:{}", instId, email, firstName, lastName, password, confirmPassword);

        try {
            String token = account.register(email, password, confirmPassword, instId, firstName, lastName);
            req.getSession().setAttribute("token", token);
            req.getSession().setAttribute("email", email);
            req.getSession().setAttribute("instId", instId);

            resp.sendRedirect(req.getContextPath() + "/verify");

        } catch (IllegalArgumentException e) {
            req.setAttribute("alertMessage", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);

        }
    }
}




