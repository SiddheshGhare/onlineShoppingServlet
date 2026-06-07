package com.ss.servelet;



import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.ss.daoImpl.CartDaoImplementation;
import com.ss.entity.CartEntity;

@WebServlet("/CartServlet")
public class CartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CartDaoImplementation dao = new CartDaoImplementation();

    // View Cart
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        String username = (String) session.getAttribute("user");

        List<CartEntity> cartItems =
                dao.getCartItemsByUsername(username);

        out.println("<html><body>");
        out.println("<h2>My Cart</h2>");

        if(cartItems.isEmpty()) {
            out.println("<h3>Cart Empty</h3>");
        }
        else {

            out.println("<table border='1'>");
            out.println("<tr>");
            out.println("<th>Cart Id</th>");
            out.println("<th>Product Id</th>");
            out.println("<th>Quantity</th>");
            out.println("<th>Action</th>");
            out.println("</tr>");

            for(CartEntity cart : cartItems) {

                out.println("<tr>");

                out.println("<td>"+cart.getCartId()+"</td>");
                out.println("<td>"+cart.getProductId()+"</td>");
                out.println("<td>"+cart.getQuantity()+"</td>");

                out.println(
                    "<td><a href='CartServlet?action=delete"
                    + "&cartId="+cart.getCartId()
                    + "&username="+username+"'>Delete</a></td>"
                );

                out.println("</tr>");
            }

            out.println("</table>");
        }

        out.println("</body></html>");
    }

    // Add To Cart
    
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        String username = (String) session.getAttribute("user");

        int productId =
                Integer.parseInt(request.getParameter("productId"));

        String categoryId =
                request.getParameter("categoryId");

        CartEntity cartItem =
                dao.checkProduct(username, productId);

        if (cartItem != null) {

            dao.updateQuantity(
                    cartItem.getCartId(),
                    cartItem.getQuantity() + 1);

        } else {

            CartEntity cart = new CartEntity();

            cart.setUsername(username);
            cart.setProductId(productId);
            cart.setQuantity(1);

            dao.addToCart(cart);
        }

        response.sendRedirect(
                "ProductServlet?categoryId=" + categoryId);
    }
    // Delete Cart Item
    @Override
    protected void doDelete(HttpServletRequest request,
                            HttpServletResponse response)
            throws ServletException, IOException {

        int cartId =
                Integer.parseInt(request.getParameter("cartId"));

        dao.removeCartItem(cartId);
    }

    // Delete using GET
    @Override
    protected void service(HttpServletRequest req,
                           HttpServletResponse resp)
            throws ServletException, IOException {

        if("delete".equals(req.getParameter("action"))) {

            int cartId =
                    Integer.parseInt(req.getParameter("cartId"));

            String username =
                    req.getParameter("username");

            dao.removeCartItem(cartId);

            resp.sendRedirect(
                    "CartServlet?username="+username);

            return;
        }

        super.service(req, resp);
    }
}


