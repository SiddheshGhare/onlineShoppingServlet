package com.ss.servelet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.ss.daoImpl.CategoryDaoImplementation;
import com.ss.entity.CategoryEntity;

@WebServlet("/CategoryServlet")
public class CategoryServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Best Practice: Ideally inject or manage lifecycle, but fine for simple DAO
    private final CategoryDaoImplementation categoryDao = new CategoryDaoImplementation();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
        // 1. FIXED: Correct session validation logic
    	 PrintWriter out = response.getWriter();
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.html");
            out.println("please login");
            return; // Stops further execution of this method
        } 

        response.setContentType("text/html");
       

        List<CategoryEntity> list = categoryDao.getAllCategory();

        // 2. Clear handling for empty states
        if (list == null || list.isEmpty()) {
            out.println("<h2>All Categories</h2>");
            out.println("<p>No categories found.</p>");
            return;
        }

        // 3. HTML output structure
        out.println("<h2>All Categories</h2>");
        out.println("<table border='1' cellpadding='5' cellspacing='0'>");
        out.println("  <tr>");
        out.println("    <th>Category ID</th>");
        out.println("    <th>Name</th>");
        out.println("    <th>Description</th>");
        out.println("  </tr>");

        for (CategoryEntity cat : list) {
            out.println("  <tr>");
            out.println("    <td>" + cat.getCategoryId() + "</td>");
            // URL parameter is correctly built here
            out.println("    <td><a href='ProductServlet?categoryId=" + cat.getCategoryId() + "'>" + cat.getName() + "</a></td>");
            out.println("    <td>" + cat.getDescription() + "</td>");
            out.println("  </tr>");
        }

        out.println("</table>");
    }
}