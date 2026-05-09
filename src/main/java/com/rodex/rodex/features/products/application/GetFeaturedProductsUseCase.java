package com.rodex.rodex.features.products.application;
import org.springframework.stereotype.Service;

import com.rodex.rodex.features.products.domain.Product;
import com.rodex.rodex.features.products.domain.ProductRepository;

import java.util.List;

@Service
public class GetFeaturedProductsUseCase {
    private final ProductRepository productRepository;

    public GetFeaturedProductsUseCase(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> execute() {
        return productRepository.findFeatured();
    }
}