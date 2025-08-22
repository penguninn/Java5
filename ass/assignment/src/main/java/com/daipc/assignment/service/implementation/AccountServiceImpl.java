package com.daipc.assignment.service.implementation;

import com.daipc.assignment.entity.Account;
import com.daipc.assignment.repository.AccountRepo;
import com.daipc.assignment.service.AccountService;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepo accountRepo;

    @Override
    public Account findAccountById(long id) {
        return accountRepo.findById(id).orElseThrow(() -> new RuntimeException("not found account"));
    }

    @Override
    public Account findAccountByUsername(String username) {
        return accountRepo.findByUsername(username).orElseThrow(() -> new RuntimeException("not found account"));
    }

    @Override
    public void updateAccount(Account account) {
        accountRepo.save(account);
    }

}
