package com.daipc.assignment.controller;

import com.daipc.assignment.entity.Account;
import com.daipc.assignment.security.userdetails.UserDetailsImpl;
import com.daipc.assignment.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    @GetMapping("/account/profile")
    public String profile(Model model) {
        long userId = getCurrentUserId();
        Account account = accountService.findAccountById(userId);
        model.addAttribute("account", account);
        model.addAttribute("isAdmin", isAdmin());
        return "profile";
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

    public boolean isAdmin() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()
                && !(authentication instanceof AnonymousAuthenticationToken)) {
            UserDetailsImpl userdetails = (UserDetailsImpl) authentication.getPrincipal();
            return userdetails.getAuthorities().stream().anyMatch("ADMIN"::equals);
        }
        return false;
    }
}
