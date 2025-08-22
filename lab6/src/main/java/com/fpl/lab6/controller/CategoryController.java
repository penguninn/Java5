package com.fpl.lab6.controller;

import java.util.List;

import com.fpl.lab6.dao.CategoryDAO;
import com.fpl.lab6.model.Category;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryDAO categoryDAO;

    @RequestMapping("/category/index")
    public String index(Model model) {
        Category category = new Category();
        model.addAttribute("item", category);
        List<Category> items = categoryDAO.findAll();
        model.addAttribute("items", items);
        return "category/index";
    }

    @RequestMapping("/category/edit/{id}")
    public String edit(Model model, @PathVariable("id") long id) {
        Category item = categoryDAO.findById(id).get();
        model.addAttribute("item", item);
        List<Category> items = categoryDAO.findAll();
        model.addAttribute("items", items);
        return "category/index";
    }

    @RequestMapping("/category/create")
    public String create(Category item) {
        categoryDAO.save(item);
        return "redirect:/category/index";
    }

    @RequestMapping("/category/update")
    public String update(Category item) {
        categoryDAO.save(item);
        return "redirect:/category/edit/" + item.getId();
    }

    @RequestMapping("/category/delete/{id}")
    public String create(@PathVariable("id") long id) {
        categoryDAO.deleteById(id);
        return "redirect:/category/index";
    }
}
