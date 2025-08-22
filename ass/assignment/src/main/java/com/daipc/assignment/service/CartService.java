package com.daipc.assignment.service;

import com.daipc.assignment.entity.Cart;

public interface CartService {

    public Cart initalizeNewCart(long userId);
    public Cart getCartById(long id);
    public Cart getCartByUserId(long userId);
    public void clearCart(long userId);
} 
