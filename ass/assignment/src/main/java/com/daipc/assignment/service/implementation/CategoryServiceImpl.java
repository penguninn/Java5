package com.daipc.assignment.service.implementation;

import java.util.List;
import java.util.Optional;

import com.daipc.assignment.entity.Category;
import com.daipc.assignment.repository.CategoryRepo;
import com.daipc.assignment.service.CategoryService;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepo categoryRepo; 

    @Override
    public Optional<Category> findCategoryById(long id) {
        return categoryRepo.findById(id);
    }

    @Override
    public List<Category> findAllCategories() {
        return categoryRepo.findAll();
    }
}
