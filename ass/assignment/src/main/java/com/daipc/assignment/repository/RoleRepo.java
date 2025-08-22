package com.daipc.assignment.repository;

import java.util.Optional;

import com.daipc.assignment.entity.Role;
import com.daipc.assignment.enums.ERole;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepo extends JpaRepository<Role, Long> {
    public Optional<Role> findByName(ERole name);
}
