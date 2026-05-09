package com.rodex.rodex.features.products.application;
import org.springframework.stereotype.Service;

import com.rodex.rodex.features.products.domain.Category;
import com.rodex.rodex.features.products.domain.ProductRepository;

import java.util.List;

@Service
public class GetAllCategoriesUseCase {
    private final ProductRepository productRepository;

    public GetAllCategoriesUseCase(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Category> execute() {
        return productRepository.findAllCategories();
    }
}