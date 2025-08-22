package com.daipc.assignment.service.implementation;

import java.util.Optional;

import jakarta.transaction.Transactional;

import com.daipc.assignment.entity.Account;
import com.daipc.assignment.entity.Cart;
import com.daipc.assignment.repository.CartItemRepo;
import com.daipc.assignment.repository.CartRepo;
import com.daipc.assignment.service.AccountService;
import com.daipc.assignment.service.CartService;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepo cartRepo;
    private final CartItemRepo cartItemRepo;
    private final AccountService accountService;

    @Override
    public Cart initalizeNewCart(long userId) {
        Cart cart = new Cart();
        Account account = accountService.findAccountById(userId);
        cart.setAccount(account);
        return cartRepo.save(cart);
    }

    @Override
    public Cart getCartById(long id) {
        Optional<Cart> cart = cartRepo.findById(id);
        return cart.orElseThrow(() -> new RuntimeException("Cart not found"));
    }

    @Override
    public Cart getCartByUserId(long userId) {
        Optional<Cart> cart = cartRepo.findByAccountId(userId);
        return cart.orElseGet(() -> initalizeNewCart(userId));
    }

    @Transactional
    @Override
    public void clearCart(long userId) {
        Cart cart = getCartByUserId(userId);
        cartItemRepo.deleteAllByCartId(cart.getId());
        cart.getCartItems().clear();
        cart.setTotalAmount(null);
        cartRepo.save(cart);
    }

}
