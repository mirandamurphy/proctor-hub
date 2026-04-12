package com.proctorhub.servlet;

import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


/**
 * This Servlet will be used to allow a user to logout securely
 * @author Miranda
 */
@WebServlet(urlPatterns = "/logout")
public class LogoutServlet extends HttpServlet {


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws  IOException {

        HttpSession session = req.getSession(false);
        if(session != null){
            session.invalidate();
        }

        // set cache headers before forwarding
        resp.setHeader("Cache-Control", "no-cache, no-store, must-revalidate" );
        resp.setHeader("Pragma", "no-cache");
        resp.setHeader("Expires", "0");

        resp.sendRedirect(req.getContextPath()+ "/index.jsp");
       
    }

}
