package com.gahoccode.sba301.restfulapihibernate.service;

import com.gahoccode.sba301.restfulapihibernate.entity.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryService {
    void createCategory(Category category);
    Optional<Category> getCategoryById(Long id);
    List<Category> getAllCategories();
    void updateCategory(Category category);
    void deleteCategory(Long id);
    List<Category> getAllCategoriesWithProducts();
}
