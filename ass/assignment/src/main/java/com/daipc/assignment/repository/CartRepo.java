package com.daipc.assignment.repository;

import java.util.Optional;

import com.daipc.assignment.entity.Cart;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepo extends JpaRepository<Cart, Long> {

    public Optional<Cart> findByAccountId(long userId);

}
