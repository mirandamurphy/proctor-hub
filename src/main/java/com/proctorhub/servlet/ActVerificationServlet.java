package com.proctorhub.servlet;

import com.proctorhub.dao.UserDao;
import com.proctorhub.dao.UserRoleDao;
import com.proctorhub.service.EmailService;
import com.proctorhub.service.UserService;
import com.proctorhub.service.UserServiceFacade;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "account-verification", urlPatterns = {"/account-verification"})
public class ActVerificationServlet extends HttpServlet {

    private static final Logger LOGGER = LoggerFactory.getLogger(ActVerificationServlet.class);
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
        req.getRequestDispatcher("/WEB-INF/views/accountverification.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String enteredEmailToken = req.getParameter("enteredEmailToken");
        LOGGER.info("Email token entered from form {}", enteredEmailToken);
        String emailToken = req.getSession().getAttribute("emailToken").toString();
        LOGGER.info("Email token from session attribute {}",  emailToken);
        String email = req.getSession().getAttribute("email").toString();
        LOGGER.info("Email from session attribute {}",  email);
        String instId = req.getSession().getAttribute("instId").toString();
        LOGGER.info("InstId from session attribute {}",  instId);

        LOGGER.info("Email: {} Token emailed to User: {} Token user entered in form: {}", email, emailToken, enteredEmailToken);

        try{
            facade.verifyAccount(instId, enteredEmailToken, emailToken);
            LOGGER.info("InstId: {} Entered Email Token: {} Email Token Sent to User: {} ", email, enteredEmailToken, emailToken);
            resp.sendRedirect(req.getContextPath() + "/login");
        } catch (IllegalArgumentException e) {
            LOGGER.error("IllegalArgumentException: ", e);
            req.getSession().setAttribute("displayMsg", e.getMessage());
            // TODO: something to generate new email token, button to click maybe?
            // String newEmailToken = AuthTokenGenerator.generateEmailToken();
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
        }
    }
}


