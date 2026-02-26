package com.proctorhub.servlet;

import com.sun.tools.javac.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;

@WebServlet(urlPatterns = "/students")
public class StudentServlet extends HttpServlet {

    private List<Student> students = new ArrayList<>(
            List.of(new Student(student)

            )
    ));
public List<Student> getStudents(){
    return students;
}

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //request body Student student
        // return student
    }
}
