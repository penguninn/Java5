package com.daipc.assignment.service;

import com.daipc.assignment.entity.Account;

public interface AccountService {

    public Account findAccountById(long id);

    public Account findAccountByUsername(String username);

    public void updateAccount(Account account);
}
