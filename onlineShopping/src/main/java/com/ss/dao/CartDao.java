package com.ss.dao;

import java.util.List;

import com.ss.entity.CartEntity;

public interface CartDao {

    public boolean addToCart(CartEntity cart);

    public boolean removeCartItem(int cartId);

    public List<CartEntity> getCartItemsByUsername(String username);
    boolean updateQuantity(int cartId, int quantity);

	CartEntity checkProduct(String username ,int productId); 

}