package com.daipc.assignment.service.implementation;

import com.daipc.assignment.dto.req.AccountLoginDto;
import com.daipc.assignment.dto.req.AccountRegisterDto;
import com.daipc.assignment.dto.res.AuthenticateResponse;
import com.daipc.assignment.dto.res.ProfileResponse;
import com.daipc.assignment.entity.Account;
import com.daipc.assignment.entity.Role;
import com.daipc.assignment.enums.AccountStatus;
import com.daipc.assignment.enums.ERole;
import com.daipc.assignment.repository.AuthRepo;
import com.daipc.assignment.repository.RoleRepo;
import com.daipc.assignment.service.AuthService;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthRepo authRepo;
    private final RoleRepo roleRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    @Override
    @Transactional
    public ProfileResponse register(AccountRegisterDto dto) {
        if (accountIsExists(dto.getUsername(), dto.getEmail())) {
            throw new RuntimeException("username or email are exists");
        }
        String encodedPassword = passwordEncoder.encode(dto.getPassword());
        Role role = roleRepo.findByName(ERole.ROLE_USER)
                .orElseThrow(() -> new RuntimeException("role not found"));
        Account account = Account.builder()
                .displayName(dto.getDisplayName())
                .username(dto.getUsername())
                .email(dto.getEmail())
                .password(encodedPassword)
                .status(AccountStatus.INACTIVE)
                .build();
        account.getRoles().add(role);
        Account res = authRepo.save(account);
        return ProfileResponse.builder()
                .displayName(res.getDisplayName())
                .username(res.getUsername())
                .email(res.getEmail())
                .build();
    }

    @Override
    public AuthenticateResponse authenticate(AccountLoginDto dto) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(dto.getUsername(), dto.getPassword()));
            SecurityContextHolder.getContext().setAuthentication(authentication);
            return AuthenticateResponse.builder()
                    .username(dto.getUsername())
                    .build();

        } catch (AuthenticationException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public boolean accountIsExists(String username, String email) {
        return authRepo.existsByUsername(username) || authRepo.existsByEmail(email);
    }

}
