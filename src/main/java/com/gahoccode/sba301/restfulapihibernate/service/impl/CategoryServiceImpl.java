package com.gahoccode.sba301.restfulapihibernate.service.impl;

import com.gahoccode.sba301.restfulapihibernate.entity.Category;
import com.gahoccode.sba301.restfulapihibernate.repository.CategoryRepository;
import com.gahoccode.sba301.restfulapihibernate.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public void createCategory(Category category) {
        categoryRepository.save(category);
    }

    @Override
    public Optional<Category> getCategoryById(Long id) {
        return categoryRepository.findById(id);
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public void updateCategory(Category category) {
        categoryRepository.update(category);
    }

    @Override
    public void deleteCategory(Long id) {
        categoryRepository.delete(id);
    }

    @Override
    public List<Category> getAllCategoriesWithProducts() {
        return categoryRepository.findAllWithProducts();
    }
}
