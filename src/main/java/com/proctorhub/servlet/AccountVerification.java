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

@WebServlet(name = "account-verification", urlPatterns = {"/account-verification"})
public class AccountVerification extends HttpServlet {

    private static final Logger LOG = LoggerFactory.getLogger(AccountVerification.class);


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/accountverification.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // get email code form RegisterServlet
        String enteredEmailToken = req.getSession().getAttribute("emailCode");


        String emailToken = req.getSession().getAttribute("emailToken").toString();
        String email = req.getSession().getAttribute("email").toString();

        LOG.info("Email: {} Email Token: {}", email, emailToken);

        UserDao userDao = new UserDao();



        if(userRegCode == emailToken){
            userDao.verifyUserAccount(email);
            resp.sendRedirect(req.getContextPath() + "/login");
        String email = req.getParameter("email");

        UserDao userDao = new UserDao();



        if(userRegCode == emailCode){
            userDao.verifyUserAccount(email);
            resp.sendRedirect(req.getContextPath() + "/login");

        } else {
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
        }
    }
}


