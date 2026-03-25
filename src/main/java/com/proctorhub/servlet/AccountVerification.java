package com.proctorhub.servlet;

import com.proctorhub.dao.UserDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Objects;

@WebServlet(name = "account-verification", urlPatterns = {"/account-verification"})
public class AccountVerification extends HttpServlet {

    private static final Logger LOGGER = LoggerFactory.getLogger(AccountVerification.class);


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/accountverification.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String enteredEmailToken = req.getSession().getAttribute("enteredEmailToken").toString();

        String emailToken = req.getSession().getAttribute("emailToken").toString();
        String email = req.getSession().getAttribute("email").toString();
        String instId = req.getSession().getAttribute("instId").toString();

        LOGGER.info("Email: {} Email Token: {}", email, emailToken);

        UserDao userDao = new UserDao();

        if(Objects.equals(enteredEmailToken, emailToken)){
            LOGGER.info("[EMAIL TOKENS MATCH]: Email: {} Email Token: {} ", email, emailToken);
            userDao.updateVerificationStatus(instId);
            LOGGER.info("Verifying user with instId: {} and email: {} ", instId, email);
            resp.sendRedirect(req.getContextPath() + "/login");
            LOGGER.info("[REDIRECT] to LoginServlet");
        } else {
            String displayMessage = "Invalid code";
            req.getSession().setAttribute("displayMsg", displayMessage);
            // TODO: something to generate new email token, button to click maybe?
            // String newEmailToken = AuthTokenGenerator.generateEmailToken();
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
        }
    }
}


