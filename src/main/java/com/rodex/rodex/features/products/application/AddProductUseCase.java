package com.rodex.rodex.features.products.application;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.rodex.rodex.features.products.domain.Product;
import com.rodex.rodex.features.products.domain.ProductRepository;

@Service
public class AddProductUseCase {
    private final ProductRepository productRepository;

    public AddProductUseCase(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product execute(Product product) {
        // التحقق من صحة البيانات (Business Validation)
        if (product.getName() == null || product.getName().isEmpty()) {
            throw new RuntimeException("اسم المنتج مطلوب");
        }
        
        if (product.getPrice() == null || product.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
    throw new RuntimeException("سعر المنتج يجب أن يكون أكبر من صفر");
}

        // حفظ المنتج عبر الـ Repository
        return productRepository.save(product);
    }
}