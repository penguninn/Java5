package com.daipc.assignment.repository;

import com.daipc.assignment.entity.CartItem;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartItemRepo extends JpaRepository<CartItem, Long> {

    public void deleteAllByCartId(long id);

}
