package com.ss.servelet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

import com.ss.daoImpl.UserDaoImplementation;
import com.ss.entity.UserEntity;
import com.ss.exception.UserException;

@WebServlet("/landingServelet")
public class MainServelet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // ✅ Create once, reuse on every request
    UserDaoImplementation userDao = new UserDaoImplementation();

    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        PrintWriter writer = res.getWriter();
        res.setContentType("text/html");

        String action = req.getParameter("action");
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        
        if (username == null || username.trim().equals("")) {
            writer.println("Username is required.");
            return; // ✅ stop here
        }

       
        if (password == null || password.trim().equals("")) {
            writer.println("Password is required.");
            return; 
        }
        HttpSession session = req.getSession();

        
        if ("login".equals(action)) {
            try {
                UserEntity user = userDao.login(username, password);
                if (user != null) {
                    writer.println("Login successful! Welcome " + user.getName());
                    session.setAttribute("user", user.getUsername());
                    
                    res.sendRedirect("CategoryServlet");
                    
                } else {
                    writer.println("Invalid username or password.");
                }
            } catch (UserException e) {
                writer.println("Login error: " + e.getMessage());
                e.printStackTrace();
            }

        
        } else if ("register".equals(action)) {
            String name  = req.getParameter("name");
            String email = req.getParameter("email");
            String city  = req.getParameter("city");

            UserEntity obj = new UserEntity();
            obj.setUsername(username);
            obj.setPassword(password);
            obj.setName(name);
            obj.setEmail(email);
            obj.setCity(city);

            try {
                boolean result = userDao.registerUser(obj);
                if (result) {
                    writer.println("Signup successful! You can now login.");
                   
                } else {
                    writer.println("Signup failed. Please try again.");
                }
            } catch (UserException e) {
                writer.println("Signup error: " + e.getMessage());
                e.printStackTrace();
            }

        } else {
            writer.println("Unknown action: " + action);
        }
    }

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.getWriter().append("Served at: ").append(request.getContextPath());
    }
}