package com.rodex.rodex.features.products.application;

import org.springframework.stereotype.Service;

import com.rodex.rodex.features.products.domain.Category;
import com.rodex.rodex.features.products.domain.ProductRepository;

@Service
public class AddCategoryUseCase {
    private final ProductRepository productRepository;

    public AddCategoryUseCase(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Category execute(Category category) {
        if (category.getName() == null || category.getName().isEmpty()) {
            throw new RuntimeException("اسم القسم مطلوب");
        }
        return productRepository.saveCategory(category);
    }
}