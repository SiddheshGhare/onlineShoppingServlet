package com.ss.servelet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.ss.daoImpl.ProductsDaoImplementation;
import com.ss.entity.ProductEntity;

@WebServlet("/ProductServlet")
public class ProductServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
	        throws ServletException, IOException {
	    
	    
	    response.setContentType("text/html");
	    PrintWriter out = response.getWriter();
	    
	   
	    String categoryId = request.getParameter("categoryId"); 
	    
	    if (categoryId != null && !categoryId.isEmpty()) {
	        try {
	            int id = Integer.parseInt(categoryId); 
	            
	            // Fetch products from database
	            ProductsDaoImplementation daoI = new ProductsDaoImplementation();
	            List<ProductEntity> productList = daoI.getCategoryProductsById(id);
	            
	            // 2. Start generating the HTML Page
	            out.println("<html>");
	            out.println("<head><title>Products List</title></head>");
	            out.println("<body>");
	            out.println("<h2>Products in this Category</h2>");
	            
	            // Check if the list is empty
	            if (productList == null || productList.isEmpty()) {
	                out.println("<p style='color:orange;'>No products available in this category.</p>");
	            } else {
	                // 3. Build the HTML Table
	                out.println("<table border='1' cellpadding='10' cellspacing='0'>");
	                out.println("  <tr bgcolor='#f2f2f2'>");
	                out.println("    <th>Product ID</th>");
	                out.println("    <th>Image</th>");
	                out.println("    <th>Product Name</th>");
	                out.println("    <th>Price</th>");
	                out.println("<th>Action</th>");
	                out.println("  </tr>");
	                
	                
	                for (ProductEntity pro : productList) {
	                    out.println("  <tr>");
	                    out.println("    <td>" + pro.getProductId() + "</td>");
	                    
	                   
	                    out.println("    <td><img src='" + pro.getProductImage() + "' width='50' height='50' alt='product'/></td>");
	                    
	                    out.println("    <td>" + pro.getProductName() + "</td>");
	                    out.println("    <td>$" + pro.getProductPrice() + "</td>");
	                    out.println("<td>");
	                    out.println("<form action='CartServlet' method='post'>");

	                    out.println("<input type='hidden' name='productId' value='" + pro.getProductId() + "'>");
	                    out.println("<input type='hidden' name='categoryId' value='" + categoryId + "'>");
	                    out.println("<input type='submit' value='Add To Cart'>");

	                    out.println("</form>");
	                    out.println("</td>");
	                    out.println("  </tr>");
	                }
	                
	                out.println("</table>");
	            }
	            out.println("<br><a href='CartServlet'>Open Cart</a>");
	            out.println("<br><a href='CategoryServlet'>Back to Home</a>");
	            out.println("</body>");
	            out.println("</html>");
	            
	        } catch (NumberFormatException e) {
	            out.println("<h3 style='color:red;'>Error: Invalid Category ID format.</h3>");
	        }
	    } else {
	        out.println("<h3 style='color:red;'>Error: No category ID provided.</h3>");
	    }
	}

}
