package com.daipc.assignment.controller;

import com.daipc.assignment.entity.Cart;
import com.daipc.assignment.entity.Category;
import com.daipc.assignment.security.userdetails.UserDetailsImpl;
import com.daipc.assignment.service.*;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class CartController {

    private final ProductService productService;
    private final CartService cartService;
    private final AccountService accountService;
    private final CategoryService categoryService;
    private final CartItemService cartItemService;

    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/cart/my-cart")
    public String getCart(Model model) {
        long userId = getCurrentUserId();
        Cart cart = cartService.getCartByUserId(userId);
        List<Category> categories = categoryService.findAllCategories();
        model.addAttribute("cart", cart);
        model.addAttribute("categories", categories);
        return "cart";
    }

    @PostMapping("/cart/add")
    public String addItemToCart(Model model, @RequestParam long productId,
            @RequestParam long quantity) {
            long userId = getCurrentUserId();
            cartItemService.addItem(userId, productId, quantity);
            return "redirect:/home/index";
    }

    @PostMapping("/cart/update")
    public String updateItem(Model model, @RequestParam long productId,
            @RequestParam long quantity) {
            long userId = getCurrentUserId();
            cartItemService.updateItem(userId, productId, quantity);
            return "redirect:/cart/my-cart";
    }

    @PostMapping("/cart/remove")
    public String removeItem(Model model, @RequestParam long productId) {
            long userId = getCurrentUserId();
            cartItemService.removeItem(userId, productId);
            return "redirect:/cart/my-cart";
    }

    @GetMapping("/cart/clear")
    public String clearItem(Model model) {
            long userId = getCurrentUserId();
            cartService.clearCart(userId);
            return "redirect:/cart/my-cart";
    }

    public Long getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()
                && !(authentication instanceof AnonymousAuthenticationToken)) {
            UserDetailsImpl userdetails = (UserDetailsImpl) authentication.getPrincipal();
            return userdetails.getId();
        }
        return null;
    }
}
