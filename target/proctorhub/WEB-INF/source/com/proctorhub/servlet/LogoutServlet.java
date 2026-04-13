package com.proctorhub.servlet;

import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet for secure use logout.
 */
@WebServlet(urlPatterns = "/logout")
public class LogoutServlet extends HttpServlet {


    /**
     * Logs out the current user by invalidating the session and clearing cache.
     * Redirects to the home page after logout.
     *
     * @param req  the HTTP request
     * @param resp the HTTP response
     * @throws IOException if an I/O error occurs during redirect
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws  IOException {

        HttpSession session = req.getSession(false);
        if(session != null){
            session.invalidate();
        }

        resp.setHeader("Cache-Control", "no-cache, no-store, must-revalidate" );
        resp.setHeader("Pragma", "no-cache");
        resp.setHeader("Expires", "0");

        resp.sendRedirect(req.getContextPath()+ "/index.jsp");
    }

}
