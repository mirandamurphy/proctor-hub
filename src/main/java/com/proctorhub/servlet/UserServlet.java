//package com.proctorhub.servlet;
//
//
//import com.proctorhub.service.UserService;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import java.io.IOException;
//
//@WebServlet(urlPatterns = "/register")
//public class UserServlet extends HttpServlet {
//
//
//    private static final long serialVersionUID = 1L;
//    private UserService userService;
//
//    @Override
//    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//
//        // User user = null;
//
//        // entered details at registration
//        // not sure if id is needed?? can we just use instID... if we have id in db as auto-increment
//        // can we do all our user action validations using instID? (booking exam, applying accommodation, etc.)
//        String id = req.getParameter("id");
//        String username = req.getParameter("username");
//        String password = req.getParameter("password");
//        String firstName = req.getParameter("first_name");
//        String lastName = req.getParameter("last_name");
//        String email = req.getParameter("email");
//        // student #, staff #, professor #
//        String instID = req.getParameter("instID");
//
//
//        // TODO: add validation -> validate based on instID format??
//
//
//        // if instID matches format of StudentID
//
//        // create new Student
//        // user = new StudentUser(id, username, password, firstName, lastName, email.instID);
//        // basic syntax to create record in db with user reg, need to customize
//        // userService.registerUser(user);
//
//        // else if instID matches format of ProfessorID
//        // create new professor
//
//        // else if instID matches format of StaffID
//        // create new disability counselor
//
//        // BUT then... how do you make it so in the future new roles can be added?
//        // OR if a new school buys software and has different formats?
//        // what if the school decides the change ID formats?
//        // TODO: likely need to separate format of instID to another class
//
//
//    }
//}

