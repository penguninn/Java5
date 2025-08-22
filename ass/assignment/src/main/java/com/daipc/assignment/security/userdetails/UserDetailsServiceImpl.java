package com.daipc.assignment.security.userdetails;

import java.util.Collection;
import java.util.stream.Collectors;

import com.daipc.assignment.entity.Account;
import com.daipc.assignment.repository.AuthRepo;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final AuthRepo authRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("Loading user by username: " + username);
        
        Account account = authRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("account not exists with username"));

        System.out.println("Account found: " + account.getUsername());
        System.out.println("Password in DB: " + account.getPassword());
        
        Collection<? extends GrantedAuthority> authorities = account.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getName().toString()))
                .collect(Collectors.toList());

        System.out.println("Vai trò được tìm thấy:");
        authorities.forEach(auth -> System.out.println("- Authority: " + auth.getAuthority()));
        
        UserDetailsImpl userDetailsImpl = UserDetailsImpl.builder()
                .id(account.getId())
                .username(account.getUsername())
                .password(account.getPassword())
                .authorities(authorities)
                .build();
        
        System.out.println("UserDetailsImpl created successfully");
        System.out.println("Is account authenticated: đang xác thực...");
        
        return userDetailsImpl;
    }

}
