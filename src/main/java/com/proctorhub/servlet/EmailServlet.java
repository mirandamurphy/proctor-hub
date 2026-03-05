package com.proctorhub.servlet;

import com.proctorhub.beans.User;
import com.proctorhub.dao.UserDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "/account-verification", urlPatterns = {"/account-verification"})
public class EmailServlet extends HttpServlet {


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int userRegCode = Integer.parseInt(req.getParameter("userRegCode"));
        String email = req.getParameter("email");

        UserDao userDao = new UserDao();

        // get email code form RegisterServlet
        int emailCode = (int) req.getSession().getAttribute("emailCode");

        if(userRegCode == emailCode){
            userDao.verifyUserAccount(email);

        }
    }
}


