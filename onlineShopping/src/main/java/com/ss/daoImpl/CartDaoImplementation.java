package com.ss.daoImpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import com.ss.dao.CartDao;
import com.ss.entity.CartEntity;

public class CartDaoImplementation implements CartDao {

    private Properties props = new Properties();

    private Connection conn;

    private PreparedStatement psAddCart;
    private PreparedStatement psDeleteCart;
    private PreparedStatement psGetCart;
    private PreparedStatement psCheckProduct;

    public CartDaoImplementation() {

        try {

            props.load(getClass().getClassLoader()
                    .getResourceAsStream("application.properties"));

            String url = props.getProperty("db_url");
            String user = props.getProperty("db_root");
            String pwd = props.getProperty("db_pwd");

            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(url, user, pwd);

            psAddCart = conn.prepareStatement(
                    "INSERT INTO cart(username,productId,quantity) VALUES(?,?,?)");

            psDeleteCart = conn.prepareStatement(
                    "DELETE FROM cart WHERE cartId=?");

            psGetCart = conn.prepareStatement(
                    "SELECT * FROM cart WHERE username=?");
            psCheckProduct = conn.prepareStatement(
            	    "SELECT * FROM cart WHERE productId=? and username=?"
            	);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean addToCart(CartEntity cart) {

        try {

            psAddCart.clearParameters();

            psAddCart.setString(1, cart.getUsername());
            psAddCart.setInt(2, cart.getProductId());
            psAddCart.setInt(3, cart.getQuantity());

            return psAddCart.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean removeCartItem(int cartId) {

        try {

            psDeleteCart.clearParameters();

            psDeleteCart.setInt(1, cartId);

            return psDeleteCart.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public List<CartEntity> getCartItemsByUsername(String username) {

        List<CartEntity> cartList = new ArrayList<>();

        try {

            psGetCart.clearParameters();

            psGetCart.setString(1, username);

            ResultSet rs = psGetCart.executeQuery();

            while (rs.next()) {

                CartEntity cart = new CartEntity();

                cart.setCartId(rs.getInt("cartId"));
                cart.setUsername(rs.getString("username"));
                cart.setProductId(rs.getInt("productId"));
                cart.setQuantity(rs.getInt("quantity"));
                cart.setAddedDate(rs.getTimestamp("addedDate"));

                cartList.add(cart);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return cartList;
    }

    @Override
    public CartEntity checkProduct(String username ,int productId ) {

        try {

            psCheckProduct.clearParameters();
            psCheckProduct.setInt(1, productId);
            psCheckProduct.setString(2, username);

            ResultSet rs = psCheckProduct.executeQuery();

            if (rs.next()) {

                CartEntity cart = new CartEntity();

                cart.setCartId(rs.getInt("cartId"));
                cart.setUsername(rs.getString("username"));
                cart.setProductId(rs.getInt("productId"));
                cart.setQuantity(rs.getInt("quantity"));
                cart.setAddedDate(rs.getTimestamp("addedDate"));

                return cart;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
    public boolean updateQuantity(int cartId, int quantity) {
        try {
            PreparedStatement ps =
                conn.prepareStatement(
                    "UPDATE cart SET quantity=? WHERE cartId=?"
                );

            ps.setInt(1, quantity);
            ps.setInt(2, cartId);

            return ps.executeUpdate() > 0;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }

	
}