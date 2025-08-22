package com.daipc.assignment.service;

import java.util.List;
import java.util.Optional;

import com.daipc.assignment.entity.Category;

public interface CategoryService {

    public Optional<Category> findCategoryById(long id);
    public List<Category> findAllCategories();
}
