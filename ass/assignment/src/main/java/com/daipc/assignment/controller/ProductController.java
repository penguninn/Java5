package com.daipc.assignment.controller;

import java.util.List;

import com.daipc.assignment.entity.Category;
import com.daipc.assignment.entity.Product;
import com.daipc.assignment.service.CategoryService;
import com.daipc.assignment.service.ProductService;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final CategoryService categoryService;

    @GetMapping("/home/index")
    public String home(@RequestParam(defaultValue = "1", required = false) int pageNo,
            @RequestParam(defaultValue = "8", required = false) int pageSize, Model model) {
        List<Product> bestSellingProducts = productService.findBestSellingProducts(pageNo, pageSize);
        List<Product> newProducts = productService.findNewProducts(pageNo, pageSize, 10);
        List<Category> categories = categoryService.findAllCategories();
        model.addAttribute("bestSellingProducts", bestSellingProducts);
        model.addAttribute("newProducts", newProducts);
        model.addAttribute("categories", categories);
        return "index";
    }

    @GetMapping("/product/search")
    public String search(@RequestParam(defaultValue = "1", required = false) int pageNo,
            @RequestParam(defaultValue = "12", required = false) int pageSize,
            @RequestParam String keyword, Model model) {
        Page<Product> page = productService.findProductsByKeyword(pageNo, pageSize, keyword);
        model.addAttribute("products", page.getContent());
        model.addAttribute("page", page);
        model.addAttribute("keyword", keyword);
        return "search-by-keyword";
    }

    @GetMapping("/product/detail/{id}")
    public String getProductDetail(@PathVariable long id,
            @RequestParam(defaultValue = "1", required = false) int pageNo,
            @RequestParam(defaultValue = "10", required = false) int pageSize, Model model) {
        Product product = productService.findProductById(id);
        List<Product> products = productService.findSimilarProducts(pageNo, pageSize, product);
        for (Product prod : products) {
            System.out.println(prod.getName());
            System.out.println(prod.getId());
        }

        return "product-detail";
    }

    @GetMapping("/product/list-by-category/{categoryId}")
    public String getProductsByCategory(@PathVariable long categoryId,
            @RequestParam(defaultValue = "1", required = false) int pageNo,
            @RequestParam(defaultValue = "12", required = false) int pageSize,
            Model model) {
        Category category = categoryService.findCategoryById(categoryId)
                .orElseThrow(() -> new RuntimeException("not found category"));
        Page<Product> page = productService.findProductsByCategory(pageNo, pageSize, category);
        List<Category> categories = categoryService.findAllCategories();
        model.addAttribute("products", page.getContent());
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("page", page);
        model.addAttribute("categories", categories);
        return "search-by-category";
    }

    @GetMapping("/product/list")
    public String getProducts(@RequestParam(defaultValue = "1", required = false) int pageNo,
            @RequestParam(defaultValue = "10", required = false) int pageSize,
            @RequestParam(required = false) String sortBy, Model model) {

        return "index";
    }

}
