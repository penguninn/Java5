package com.daipc.assignment.service;

import com.daipc.assignment.entity.CartItem;

public interface CartItemService {

    public void addItem(long userId, long productId, long quantity);

    public void updateItem(long userId, long productId, long quantity);

    public void removeItem(long userId, long productId);

    public CartItem findCartItem(long id, long productId);
}
