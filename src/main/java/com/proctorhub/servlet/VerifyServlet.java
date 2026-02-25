package com.proctorhub.servlet;


import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpSession;

/**
 * This servlet is called once the login button is clicked
 * It verifies that the entered username and password are correct
 * If correct, a request is sent to the user welcome page, /welcome , logout.jsp
 */
@WebServlet(urlPatterns = "/verify")
public class VerifyServlet {

    // get session object
    // set values, getAttribute("username", username)
    // send data to user welcome

}
