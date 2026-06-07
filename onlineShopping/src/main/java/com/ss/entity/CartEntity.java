package com.ss.entity;

import java.sql.Timestamp;

public class CartEntity {

    private int cartId;
    private String username;
    private int productId;
    private int quantity;
    private Timestamp addedDate;

    public CartEntity() {
    }

    public CartEntity(int cartId, String username, int productId,
                      int quantity, Timestamp addedDate) {
        this.cartId = cartId;
        this.username = username;
        this.productId = productId;
        this.quantity = quantity;
        this.addedDate = addedDate;
    }

    public int getCartId() {
        return cartId;
    }

    public void setCartId(int cartId) {
        this.cartId = cartId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Timestamp getAddedDate() {
        return addedDate;
    }

    public void setAddedDate(Timestamp addedDate) {
        this.addedDate = addedDate;
    }

    @Override
    public String toString() {
        return "CartEntity [cartId=" + cartId +
               ", username=" + username +
               ", productId=" + productId +
               ", quantity=" + quantity +
               ", addedDate=" + addedDate + "]";
    }
}
