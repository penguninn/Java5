package com.daipc.assignment.repository;

import java.util.Optional;

import com.daipc.assignment.entity.Account;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepo extends JpaRepository<Account, Long> {

    public Optional<Account> findByUsername(String username);

}
