package com.daipc.assignment.security;

import com.daipc.assignment.security.userdetails.UserDetailsServiceImpl;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final UserDetailsServiceImpl userDetailsServiceImpl;
    private String[] WHITE_LIST = { "/auth/**", "/home/index", "/product/search" };

    @Bean
    public PasswordEncoder getPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Debug filter để ghi nhật ký thông tin xác thực
    public class DebugFilter extends OncePerRequestFilter {
        @Override
        protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
                throws ServletException, IOException {
            System.out.println("================ DEBUG FILTER ================");
            System.out.println("Request URI: " + request.getRequestURI());
            System.out.println("Method: " + request.getMethod());
            System.out.println("Authentication: " + request.getUserPrincipal());
            filterChain.doFilter(request, response);
            System.out.println("Response status: " + response.getStatus());
            System.out.println("=============================================");
        }
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.addFilterBefore(new DebugFilter(), BasicAuthenticationFilter.class);
        
        http.formLogin(login -> login
                .loginPage("/auth/login")
                        .defaultSuccessUrl("/home/index", true)
                        .failureUrl("/auth/login?error=true")
                        .permitAll())
                .logout(logout -> logout
                        .logoutUrl("/auth/logout")
                        .logoutSuccessUrl("/auth/login?logout=true")
                        .permitAll());
        http.csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(req -> req
                        .requestMatchers(WHITE_LIST).permitAll()
                        .requestMatchers("/cart/**").hasAnyRole("ADMIN", "USER")
                        .anyRequest().authenticated());
        http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED));
        http.authenticationProvider(provider());
        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config)
            throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public AuthenticationProvider provider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider() {
            @Override
            public Authentication authenticate(Authentication authentication) throws AuthenticationException {
                System.out.println("Trying to authenticate: " + authentication.getName());
                try {
                    Authentication result = super.authenticate(authentication);
                    System.out.println("Authentication successful: " + result.getName());
                    return result;
                } catch (AuthenticationException e) {
                    System.out.println("Authentication failed: " + e.getMessage());
                    System.out.println("Exception class: " + e.getClass().getName());
                    throw e;
                }
            }
        };
        provider.setUserDetailsService(userDetailsServiceImpl);
        provider.setPasswordEncoder(getPasswordEncoder());
        System.out.println("Authentication provider created with encoder: " + getPasswordEncoder());
        return provider;
    }
}
