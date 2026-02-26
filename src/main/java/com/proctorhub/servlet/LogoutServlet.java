package com.proctorhub.servlet;


import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
/**
 * @author Miranda
 *
 * Called when logout button is clicked on Dashboard
 * Removes username attribute from session (to prevent hitting backspace and accessing secure page when logged out)
 * And invalidates session by removing all data associated with it
 * Once logged out, it redirects back to the login page
 */
@WebServlet(urlPatterns = "/logout")
public class git LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        // when logout button is clicked, data is removed from the session
        HttpSession session = request.getSession();
        // remove username attribute from session
        session.removeAttribute("username");
        // terminate user session and remove all data associated with it
        session.invalidate();
        // once logged out, go back to login page
        response.sendRedirect("login.jsp");
    }
}
