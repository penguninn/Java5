package com.daipc.assignment.controller;

import com.daipc.assignment.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping("/category/list")
    public String listCategory(Model model) {
        model.addAttribute("categories", categoryService.findAllCategories());
        return "category/list";
    }
}
