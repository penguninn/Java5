package com.daipc.assignment.service;

import java.util.List;

import com.daipc.assignment.entity.Category;
import com.daipc.assignment.entity.Product;
import org.springframework.data.domain.Page;

public interface ProductService {

    public List<Product> findBestSellingProducts(int pageNo, int pageSize);

    public List<Product> findDiscountedProducts(int pageNo, int pageSize);

    public List<Product> findNewProducts(int pageNo, int pageSize, int days);

    public Product findProductById(long id);

    public List<Product> findSimilarProducts(int pageNo, int pageSize, Product product);

    public Page<Product> findProductsByKeyword(int pageNo, int pageSize, String keyword);

    public List<Product> findProducts(int pageNo, int pageSize, String sortBy);

    public Page<Product> findProductsByCategory(int pageNo, int pageSize, Category category);
}
