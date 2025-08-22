package com.daipc.assignment.service.implementation;

import java.math.BigDecimal;
import java.util.Optional;

import com.daipc.assignment.entity.Cart;
import com.daipc.assignment.entity.CartItem;
import com.daipc.assignment.entity.Product;
import com.daipc.assignment.repository.CartItemRepo;
import com.daipc.assignment.repository.CartRepo;
import com.daipc.assignment.service.CartItemService;
import com.daipc.assignment.service.CartService;
import com.daipc.assignment.service.ProductService;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartItemServiceImpl implements CartItemService {

    private final CartItemRepo cartItemRepo;
    private final CartRepo cartRepo;
    private final CartService cartService;
    private final ProductService productService;

    @Override
    public void addItem(long userId, long productId, long quantity) {
        Cart cart = cartService.getCartByUserId(userId);
        Product product = productService.findProductById(productId);
        Optional<CartItem> existingItem = cart.getCartItems()
                .stream()
                .filter(item -> item.getProduct().getId() == productId)
                .findFirst();
        if (existingItem.isPresent()) {
            CartItem cartItem = existingItem.get();
            cartItem.setQuantity(cartItem.getQuantity() + quantity);
            cartItem.setTotalPrice(cartItem.getPrice().multiply(new BigDecimal(cartItem.getQuantity())));
        } else {
            CartItem cartItem = new CartItem();
            cartItem.setCart(cart);
            cartItem.setProduct(product);
            cartItem.setQuantity(quantity);
            cartItem.setPrice(product.getPrice());
            cartItem.setTotalPrice(cartItem.getPrice().multiply(new BigDecimal(cartItem.getQuantity())));
            cart.getCartItems().add(cartItem);
        }
        BigDecimal totalAmount = cart.getCartItems()
                .stream()
                .map(CartItem::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        cart.setTotalAmount(totalAmount);
        cartRepo.save(cart);
    }

    @Override
    public void updateItem(long userId, long productId, long quantity) {
        Cart cart = cartService.getCartByUserId(userId);
        cart.getCartItems()
                .stream()
                .filter(item -> item.getProduct().getId() == productId)
                .findFirst()
                .ifPresent(item -> {
                    item.setQuantity(quantity);
                    item.setTotalPrice(item.getPrice().multiply(new BigDecimal(quantity)));
                });
        BigDecimal totalAmount = cart.getCartItems()
                .stream()
                .map(CartItem::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        cart.setTotalAmount(totalAmount);
        cartRepo.save(cart);
    }

    @Override
    public void removeItem(long userId, long productId) {
        Cart cart = cartService.getCartByUserId(userId);
        CartItem cartItem = findCartItem(cart.getId(), productId);
        cart.getCartItems().remove(cartItem);
        BigDecimal totalAmount = cart.getCartItems()
                .stream()
                .map(CartItem::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        cart.setTotalAmount(totalAmount);
        cartRepo.save(cart);
    }

    @Override
    public CartItem findCartItem(long cartId, long productId) {
        Cart cart = cartService.getCartById(cartId);
        return cart.getCartItems()
                .stream()
                .filter(item -> item.getProduct().getId() == productId)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("not found cart item"));
    }

}
