package com.daipc.assignment.repository;

import java.time.LocalDateTime;

import com.daipc.assignment.entity.Category;
import com.daipc.assignment.entity.Product;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {
    @Query("SELECT p FROM Product p JOIN OrderDetail od ON p.id = od.product.id GROUP BY p.id ORDER BY SUM(od.quantity) DESC")
    Page<Product> findBestSellingProducts(Pageable pageable);

    @Query("SELECT p from Product p where p.createdDate >= :startDate ORDER BY p.createdDate DESC")
    Page<Product> findNewProducts(@Param("startDate") LocalDateTime startDate, Pageable pageable);

    @Query("SELECT p from Product p where p.category.id = :id ORDER BY p.createdDate DESC")
    Page<Product> findSimilarProducts(@Param("id") long id, Pageable pageable);

    Page<Product> findByNameContaining(String name, Pageable pageable);
    
    Page<Product> findByCategory(Category category, Pageable pageable);
}
