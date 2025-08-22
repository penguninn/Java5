package com.daipc.assignment.controller;

import com.daipc.assignment.dto.req.AccountLoginDto;
import com.daipc.assignment.dto.req.AccountRegisterDto;
import com.daipc.assignment.service.AuthService;
import com.daipc.assignment.entity.Account;
import com.daipc.assignment.entity.Role;
import com.daipc.assignment.enums.AccountStatus;
import com.daipc.assignment.enums.ERole;
import com.daipc.assignment.repository.AuthRepo;
import com.daipc.assignment.repository.RoleRepo;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final AuthRepo authRepo;
    private final RoleRepo roleRepo;

    @GetMapping("/login")
    public String login(Model model, @RequestParam(value = "error", required = false) String error,
            @RequestParam(value = "logout", required = false) String logout) {
        System.out.println("Auth controller GET /login");
        if(error != null) {
            model.addAttribute("errorMessage", "Sai ten dang nhap hoac mat khau!");
        }
        if(logout != null) {
            model.addAttribute("logoutMessage", "Dang xuat thanh cong");
        }
        return "login";
    }

    // Phương thức này để debug, Spring Security sẽ xử lý POST thực tế
    @PostMapping("/login-debug")
    public String loginPost(@RequestParam String username, @RequestParam String password, Model model) {
        System.out.println("Login debug with username: " + username);
        try {
            // Kiểm tra mật khẩu trực tiếp
            Account account = authRepo.findByUsername(username)
                    .orElseThrow(() -> new RuntimeException("Tài khoản không tồn tại"));
            
            boolean passwordMatches = passwordEncoder.matches(password, account.getPassword());
            System.out.println("Password nhập vào: " + password);
            System.out.println("Password trong DB: " + account.getPassword());
            System.out.println("Password matches: " + passwordMatches);
            
            if (passwordMatches) {
                // Cách 1: Sử dụng AuthenticationManager
                Authentication authentication = authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(username, password));
                SecurityContextHolder.getContext().setAuthentication(authentication);
                System.out.println("Manual authentication successful");
                return "redirect:/home/index";
            } else {
                // Mật khẩu không khớp
                System.out.println("Manual authentication failed: Password không khớp");
                model.addAttribute("errorMessage", "Sai ten dang nhap hoac mat khau!");
                return "login";
            }
        } catch (AuthenticationException e) {
            System.out.println("Manual authentication failed: " + e.getMessage());
            model.addAttribute("errorMessage", "Sai ten dang nhap hoac mat khau!");
            return "login";
        }
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("accountRegisterDto", new AccountRegisterDto());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute AccountRegisterDto dto, Model model) {
        try {
            authService.register(dto);
            return "redirect:/auth/login";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }
    
    // API để tạo tài khoản admin mới với mật khẩu rõ ràng
    @GetMapping("/create-admin/{username}/{password}")
    @ResponseBody
    public String createAdmin(@PathVariable String username, @PathVariable String password) {
        try {
            // Kiểm tra xem tài khoản đã tồn tại chưa
            if (authRepo.existsByUsername(username)) {
                // Cập nhật mật khẩu nếu tài khoản đã tồn tại
                Account existingAccount = authRepo.findByUsername(username).get();
                existingAccount.setPassword(passwordEncoder.encode(password));
                authRepo.save(existingAccount);
                return "Cập nhật mật khẩu cho tài khoản " + username + " thành công!";
            }
            
            // Tạo vai trò ADMIN nếu chưa có
            Role adminRole = roleRepo.findByName(ERole.ROLE_ADMIN)
                    .orElseGet(() -> {
                        Role newRole = new Role();
                        newRole.setName(ERole.ROLE_ADMIN);
                        return roleRepo.save(newRole);
                    });
            
            // Tạo tài khoản mới
            Account admin = Account.builder()
                    .username(username)
                    .displayName("Admin")
                    .email(username + "@example.com")
                    .password(passwordEncoder.encode(password))
                    .status(AccountStatus.ACTIVE)
                    .build();
            
            // Thêm vai trò ADMIN
            admin.getRoles().add(adminRole);
            
            // Lưu tài khoản
            authRepo.save(admin);
            
            return "Tạo tài khoản admin " + username + " thành công! Mật khẩu: " + password;
        } catch (Exception e) {
            return "Lỗi: " + e.getMessage();
        }
    }
}
