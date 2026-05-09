package com.rodex.rodex.features.products.presentation;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rodex.rodex.features.products.application.*;
import com.rodex.rodex.features.products.domain.*;
import com.rodex.rodex.features.products.presentation.DTOs.ProductDTO;
import com.rodex.rodex.features.products.data.mappers.ProductMapper;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final GetAllCategoriesUseCase getAllCategoriesUseCase;
    private final GetProductsByCategoryUseCase getProductsByCategoryUseCase;
    private final GetFeaturedProductsUseCase getFeaturedProductsUseCase;
    private final AddProductUseCase addProductUseCase;
    private final AddCategoryUseCase addCategoryUseCase;

    private final ProductMapper productMapper;

    public ProductController(
            GetAllCategoriesUseCase getAllCategoriesUseCase,
            GetProductsByCategoryUseCase getProductsByCategoryUseCase,
            GetFeaturedProductsUseCase getFeaturedProductsUseCase,
            AddProductUseCase addProductUseCase,
            AddCategoryUseCase addCategoryUseCase,
            ProductMapper productMapper
    ) {
        this.getAllCategoriesUseCase = getAllCategoriesUseCase;
        this.getProductsByCategoryUseCase = getProductsByCategoryUseCase;
        this.getFeaturedProductsUseCase = getFeaturedProductsUseCase;
        this.addProductUseCase = addProductUseCase;
        this.addCategoryUseCase = addCategoryUseCase;
        this.productMapper = productMapper;
    }

    // =========================
    // CATEGORIES
    // =========================

    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getCategories() {
        return ResponseEntity.ok(getAllCategoriesUseCase.execute());
    }

    @PostMapping("/categories/add")
    public ResponseEntity<Category> addCategory(@RequestBody Category category) {
        return ResponseEntity.ok(addCategoryUseCase.execute(category));
    }

    // =========================
    // PRODUCTS
    // =========================

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<ProductDTO>> getByCategory(@PathVariable Long categoryId) {

        List<ProductDTO> result = getProductsByCategoryUseCase.execute(categoryId)
                .stream()
                .map(productMapper::toDTO)
                .toList();

        return ResponseEntity.ok(result);
    }

    @GetMapping("/featured")
    public ResponseEntity<List<ProductDTO>> getFeatured() {

        List<ProductDTO> result = getFeaturedProductsUseCase.execute()
                .stream()
                .map(productMapper::toDTO)
                .toList();

        return ResponseEntity.ok(result);
    }

    @PostMapping("/add")
    public ResponseEntity<ProductDTO> addProduct(@RequestBody ProductDTO dto) {

        // 🔥 Mapping ONLY via mapper (no manual logic)
        Product product = productMapper.toDomain(dto);

        Product saved = addProductUseCase.execute(product);

        return ResponseEntity.ok(productMapper.toDTO(saved));
    }
}