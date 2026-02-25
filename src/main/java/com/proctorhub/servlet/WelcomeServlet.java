package com.proctorhub.servlet;

import javax.servlet.annotation.WebServlet;

@WebServlet(urlPatterns = "/welcome")
public class WelcomeServlet {

    // to prevent user from accessing this secure page w/o logging in by simply having the URl
    // check if(session.getAttribute("username") == null); // means user has not logged in
    // if == null, send back to login page ->  directly call response.sendRedirect("index.jsp")
}
