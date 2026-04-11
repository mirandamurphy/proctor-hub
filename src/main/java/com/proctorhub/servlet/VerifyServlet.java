package com.proctorhub.servlet;

import com.proctorhub.dao.UserDao;
import com.proctorhub.dao.UserRoleDao;
import com.proctorhub.service.EmailService;
import com.proctorhub.service.UserService;
import com.proctorhub.service.RegistrationFacade;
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
 * If they enter the correct token, their account is authenticated, and they can now log in
 * and access secure dashboard page.
 * A facade is used to simplify the interface the Servlet interacts with
 * @author Miranda
 */
@WebServlet(urlPatterns = {"/verify"})
public class VerifyServlet extends HttpServlet {

    private static final Logger LOGGER = LoggerFactory.getLogger(VerifyServlet.class);
    private RegistrationFacade facade;

    @Override
    public void init() throws ServletException {
        super.init();
        UserDao userDao = new UserDao();
        UserRoleDao userRoleDao = new UserRoleDao();
        UserService userService = new UserService(userDao, userRoleDao);
        EmailService emailService = new EmailService();
        facade = new RegistrationFacade(userService, emailService);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getSession().removeAttribute("token");
        req.getRequestDispatcher("/WEB-INF/views/verify.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String action = req.getParameter("action");
        String token = (String) req.getSession().getAttribute("token");
        String enteredToken = req.getParameter("enteredToken");
        String email = (String) req.getSession().getAttribute("email");
        String instId = (String) req.getSession().getAttribute("instId");



        try{
            if("resend".equals(action)) {
                token = facade.resendToken(email);
                req.getSession().setAttribute("token", token);
                req.setAttribute("alertMessage", "Verification code resent. Please check your email.");
                req.getRequestDispatcher("/WEB-INF/views/verify.jsp").forward(req, resp);
                return;
            }
            // normal verification
            facade.verifyAccount(instId, enteredToken, token);
            resp.sendRedirect(req.getContextPath() + "/login");
        } catch (IllegalArgumentException e) {
            LOGGER.error("IllegalArgumentException: ", e);
            req.setAttribute("alertMessage", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/verify.jsp").forward(req, resp);
        }
    }
}


