package com.gahoccode.sba301.restfulapihibernate.service;

import com.gahoccode.sba301.restfulapihibernate.entity.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    void createProduct(Product product);
    Optional<Product> getProductById(Long id);
    List<Product> getAllProducts();
    void updateProduct(Product product);
    void deleteProduct(Long id);
    long getProductCountByCategoryId(Long categoryId);

    List<Product> getProductsByCategoryName(String categoryName);
}
