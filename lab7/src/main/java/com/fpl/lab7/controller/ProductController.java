package com.fpl.lab7.controller;

import java.util.List;
import java.util.Optional;

import com.fpl.lab7.dao.ProductDAO;
import com.fpl.lab7.model.Product;
import com.fpl.lab7.model.Report;
import com.fpl.lab7.service.SessionService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ProductController {

    private final SessionService session;
    private final ProductDAO productDAO;

    @RequestMapping("/product/sort")
    public String sortByField(Model model,
            @RequestParam("field") Optional<String> field) {
        Sort sort = Sort.by(Direction.DESC, field.orElse("price"));
        model.addAttribute("field", field.orElse("price").toUpperCase());
        List<Product> items = productDAO.findAll(sort);
        model.addAttribute("items", items);
        return "product/sort";
    }

    @RequestMapping("/product/page")
    public String paginate(Model model,
            @RequestParam("p") Optional<Integer> p) {
        Pageable pageable = PageRequest.of(p.orElse(0), 5);
        Page<Product> page = productDAO.findAll(pageable);
        model.addAttribute("page", page);
        return "product/page";
    }

    @RequestMapping("/product/search")
    public String findProductByPrice(@RequestParam("min") Optional<Double> min,
            @RequestParam("max") Optional<Double> max, Model model) {
        double minPrice = min.orElse(Double.MIN_VALUE);
        double maxPrice = max.orElse(Double.MAX_VALUE);
        List<Product> products = productDAO.findByPrice(minPrice, maxPrice);
        model.addAttribute("items", products);
        return "product/search";
    }

    @RequestMapping("/product/search-and-page")
    public String findByKeyword(@RequestParam("keyword") Optional<String> kw,
            @RequestParam("p") Optional<Integer> p, Model model) {
        String keyword = kw.orElse(session.get("keyword"));
        System.out.println(keyword);
        session.set("keyword", keyword);
        Pageable pageable = PageRequest.of(p.orElse(0), 5);
        Page<Product> products = productDAO.findByKeyword("%" + keyword + "%", pageable);
        model.addAttribute("page", products);

        return "product/search-and-page";
    }

    @RequestMapping("/report/inventory-by-category")
    public String findByInventory(Model model) {
        List<Report> items = productDAO.getInventoryByCategory();
        model.addAttribute("items", items);
        return "report/inventory-by-category";
    }
}
