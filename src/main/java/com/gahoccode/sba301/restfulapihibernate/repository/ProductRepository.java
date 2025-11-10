package com.gahoccode.sba301.restfulapihibernate.repository;

import com.gahoccode.sba301.restfulapihibernate.entity.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    void save(Product product);
    Optional<Product> findById(Long id);
    List<Product> findAll();
    void update(Product product);
    void delete(Long id);
    long countByCategoryId(Long categoryId);
    List<Product> findByCategoryName(String categoryName);
}
