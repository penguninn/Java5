package com.daipc.assignment.service.implementation;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.daipc.assignment.entity.Category;
import com.daipc.assignment.entity.Product;
import com.daipc.assignment.repository.ProductRepo;
import com.daipc.assignment.service.ProductService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepo productRepo;

    @Override
    public List<Product> findBestSellingProducts(int pageNo, int pageSize) {
        int page = 0;
        if (pageNo > 0) {
            page = pageNo - 1;
        }
        Pageable pageable = PageRequest.of(page, pageSize);
        Page<Product> pageProduct = productRepo.findBestSellingProducts(pageable);
        return pageProduct.stream()
                .map(prod -> Product.builder()
                        .id(prod.getId())
                        .isActive(prod.isActive())
                        .name(prod.getName())
                        .price(prod.getPrice())
                        .stock(prod.getStock())
                        .category(prod.getCategory())
                        .build())
                .toList();
    }

    @Override
    public List<Product> findDiscountedProducts(int pageNo, int pageSize) {
        return List.of();
    }

    @Override
    public List<Product> findNewProducts(int pageNo, int pageSize, int days) {
        int page = 0;
        page = pageNo > 0 ? pageNo - 1 : 0;
        Pageable pageable = PageRequest.of(page, pageSize);
        Page<Product> pageProduct = productRepo.findNewProducts(LocalDateTime.now().minusDays(days), pageable);
        return pageProduct.stream()
                .map(prod -> Product.builder()
                        .id(prod.getId())
                        .isActive(prod.isActive())
                        .name(prod.getName())
                        .price(prod.getPrice())
                        .stock(prod.getStock())
                        .category(prod.getCategory())
                        .build())
                .toList();
    }

    @Override
    public Product findProductById(long id) {
        return productRepo.findById(id).orElseThrow(() -> new RuntimeException("not found product"));
    }

    @Override
    public List<Product> findSimilarProducts(int pageNo, int pageSize, Product product) {
        int page = 0;
        page = pageNo > 0 ? pageNo - 1 : 0;
        Pageable pageable = PageRequest.of(page, pageSize);
        Page<Product> pageProduct = productRepo.findSimilarProducts(product.getCategory().getId(), pageable);
        return pageProduct.stream()
                .map(prod -> Product.builder()
                        .id(prod.getId())
                        .isActive(prod.isActive())
                        .name(prod.getName())
                        .price(prod.getPrice())
                        .stock(prod.getStock())
                        .category(prod.getCategory())
                        .build())
                .toList();

    }

    @Override
    public Page<Product> findProductsByKeyword(int pageNo, int pageSize, String keyword) {
        int page = 0;
        page = pageNo > 0 ? pageNo - 1 : 0;
        Pageable pageable = PageRequest.of(page, pageSize);
        return productRepo.findByNameContaining(keyword, pageable);
    }

    @Override
    public List<Product> findProducts(int pageNo, int pageSize, String sortBy) {
        int page = 0;
        page = pageNo > 0 ? pageNo - 1 : 0;
        List<Sort.Order> orders = new ArrayList<>();
        Pattern pattern = Pattern.compile("(\\w+?)(:)(.*)");
        Matcher matcher = pattern.matcher(sortBy);
        if (matcher.find()) {
            if (matcher.group(3).equalsIgnoreCase("asc")) {
                orders.add(new Sort.Order(Sort.Direction.ASC, matcher.group(1)));
            } else if (matcher.group(3).equalsIgnoreCase("desc")) {
                orders.add(new Sort.Order(Sort.Direction.DESC, matcher.group(1)));
            }
        }

        Pageable pageable = PageRequest.of(page, pageSize, Sort.by(orders));
        Page<Product> pageProduct = productRepo.findAll(pageable);
        return pageProduct.stream()
                .map(prod -> Product.builder()
                        .id(prod.getId())
                        .isActive(prod.isActive())
                        .name(prod.getName())
                        .price(prod.getPrice())
                        .stock(prod.getStock())
                        .category(prod.getCategory())
                        .build())
                .toList();

    }

    @Override
    public Page<Product> findProductsByCategory(int pageNo, int pageSize, Category category) {
        int page = 0;
        page = pageNo > 0 ? pageNo - 1 : 0;
        Pageable pageable = PageRequest.of(page, pageSize);
        return productRepo.findByCategory(category, pageable);
    }

}
