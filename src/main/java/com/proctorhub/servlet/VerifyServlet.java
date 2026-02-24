package com.proctorhub.servlet;


import javax.servlet.annotation.WebServlet;

/**
 * This servlet is called once the login button is clicked
 * It verifies that the entered username and password are correct
 * If correct, a request is sent to the user welcome page
 */
@WebServlet(urlPatterns = "/verify")
public class VerifyServlet {
}
