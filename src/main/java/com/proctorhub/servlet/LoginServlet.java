package com.proctorhub.servlet;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       String username = request.getParameter("username");
       String password = request.getParameter("password");

       if(username.equals("usernameindb") && password.equals("passwordindb")){

           // set data in session; username entered at login
           HttpSession session = request.getSession();
           session.setAttribute("username", username);
           // call dashboard.jsp
           response.sendRedirect("dashboard.jsp");
        } else {
           // redirect back to login.jsp if credentials are not correct
           response.sendRedirect("login.jsp");
       }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        String flash;
        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            flash = "Username and password are required.";
            req.setAttribute("flash", flash);
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
            return;
        }

        // check credentials against the simple in‑memory store
        if (!com.proctorhub.store.DataStore.validateLogin(username, password)) {
            flash = "Invalid username or password.";
            req.setAttribute("flash", flash);
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
            return;
        }

        HttpSession session = req.getSession();
        session.setAttribute("currentUser", username.trim());
        session.setAttribute("flash", "Logged in as " + username.trim());
        resp.sendRedirect(req.getContextPath() + "/");
    }
}
