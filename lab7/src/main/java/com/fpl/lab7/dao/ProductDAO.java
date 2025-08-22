package com.fpl.lab7.dao;

import java.util.List;

import com.fpl.lab7.model.Product;
import com.fpl.lab7.model.Report;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductDAO extends JpaRepository<Product, Long> {

    @Query("from Product p where p.price between :minPrice and :maxPrice")
    List<Product> findByPrice(@Param("minPrice") double minPrice, @Param("maxPrice") double maxPrice);

    @Query("from Product p where p.name like :keyword")
    Page<Product> findByKeyword(@Param("keyword") String keyword, Pageable pageable);

    @Query("select p.category as group, sum(p.price) as sum, count(p) as count from Product p group by p.category order by sum(p.price) desc")
    List<Report> getInventoryByCategory();

    List<Product> findByPriceBetween(double minPrice, double maxPrice);

    Page<Product> findAllByNameLike(String keyword, Pageable pageable);
}
