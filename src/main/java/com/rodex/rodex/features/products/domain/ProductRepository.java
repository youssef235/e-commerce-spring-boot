package com.rodex.rodex.features.products.domain;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    Optional<Product> findById(Long id);

    Product save(Product product);

    List<Product> findAll();

    List<Product> findFeatured();

    List<Product> findByCategoryId(Long categoryId);

    List<Category> findAllCategories();

    Category saveCategory(Category category);
}