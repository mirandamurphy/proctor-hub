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

/**
 * This Servlet allows a user to verify their account by entering the email token sent to them.
 * If they enter the correct token, their account is authenticated and they can now log in
 * and access secure dashboard page.
 * A facade is used to simplify the interface the Servlet interacts with
 * @author Miranda
 */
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
        String emailToken = req.getSession().getAttribute("emailToken").toString();
        String email = req.getSession().getAttribute("email").toString();
        String instId = req.getSession().getAttribute("instId").toString();


        try{
            facade.verifyAccount(instId, enteredEmailToken, emailToken);
            resp.sendRedirect(req.getContextPath() + "/login");
        } catch (IllegalArgumentException e) {
            LOGGER.error("IllegalArgumentException: ", e);
            req.getSession().setAttribute("displayMsg", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
        }
    }
}


