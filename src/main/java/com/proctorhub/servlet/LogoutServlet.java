package com.proctorhub.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * @author Miranda
 */
@WebServlet(urlPatterns = "/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        // when logout button is clicked, data is removed from the session
        HttpSession session = request.getSession();
        // remove username attribute from session
        session.removeAttribute("username");
        // terminate user session and remove all data associated with it
        session.invalidate();
    }
}
