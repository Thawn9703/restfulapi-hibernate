package com.gahoccode.sba301.restfulapihibernate.repository;

import com.gahoccode.sba301.restfulapihibernate.entity.Category;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository {
    void save(Category category);
    Optional<Category> findById(Long id);
    List<Category> findAll();
    void update(Category category);
    void delete(Long id);

    List<Category> findAllWithProducts();
}
