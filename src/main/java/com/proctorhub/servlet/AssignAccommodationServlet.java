package com.proctorhub.servlet;

import javax.servlet.annotation.HttpConstraint;
import javax.servlet.annotation.ServletSecurity;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;

@WebServlet("/accommodation")
@ServletSecurity(
        value = @HttpConstraint(rolesAllowed = {"admin", "disability_counselor"})
)
public class AssignAccommodationServlet extends HttpServlet {
}
