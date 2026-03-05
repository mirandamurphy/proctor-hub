package com.proctorhub.servlet;

import javax.servlet.annotation.HttpConstraint;
import javax.servlet.annotation.HttpMethodConstraint;
import javax.servlet.annotation.ServletSecurity;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;

@WebServlet(urlPatterns = "/welcome")
@ServletSecurity(
        value = @HttpConstraint(rolesAllowed = {"admin", "disability_counselor", "professor", "student"})
)
public class DashboardServlet extends HttpServlet {

    // to prevent user from accessing this secure page w/o logging in by simply having the URl
    // check if(session.getAttribute("username") == null); // means user has not logged in
    // if == null, send back to login page ->  directly call response.sendRedirect("index.jsp")
}
