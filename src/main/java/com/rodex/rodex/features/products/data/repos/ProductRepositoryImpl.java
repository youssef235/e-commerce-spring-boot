package com.rodex.rodex.features.products.data.repos;

import org.springframework.stereotype.Repository;

import com.rodex.rodex.features.products.data.entities.*;
import com.rodex.rodex.features.products.data.jpa_repos.*;
import com.rodex.rodex.features.products.data.mappers.CategoryMapper;
import com.rodex.rodex.features.products.data.mappers.ProductMapper;
import com.rodex.rodex.features.products.domain.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class ProductRepositoryImpl implements ProductRepository {

    private final JpaProductRepository jpaProductRepository;
    private final JpaCategoryRepository jpaCategoryRepository;
    private final JpaBrandRepository jpaBrandRepository;
    private final ProductMapper productMapper;
    private final CategoryMapper categoryMapper;

    public ProductRepositoryImpl(
            JpaProductRepository jpaProductRepository,
            JpaCategoryRepository jpaCategoryRepository,
            JpaBrandRepository jpaBrandRepository,
            ProductMapper productMapper,
            CategoryMapper categoryMapper
    ) {
        this.jpaProductRepository = jpaProductRepository;
        this.jpaCategoryRepository = jpaCategoryRepository;
        this.jpaBrandRepository = jpaBrandRepository;
        this.productMapper = productMapper;
        this.categoryMapper = categoryMapper;
    }

    // =========================
    // SAVE PRODUCT
    // =========================
    @Override
    public Product save(Product product) {

        if (product == null)
            throw new IllegalArgumentException("Product cannot be null");

        CategoryEntity category = jpaCategoryRepository.findById(product.getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));

        BrandEntity brand = null;

        if (product.getBrandId() != null) {
            brand = jpaBrandRepository.findById(product.getBrandId())
                    .orElseThrow(() -> new IllegalArgumentException("Brand not found"));
        }

        ProductEntity entity = productMapper.toEntity(product, category, brand, null);

        ProductEntity saved = jpaProductRepository.save(entity);

        return productMapper.toDomain(saved);
    }

    // =========================
    // FIND BY ID
    // =========================
    @Override
    public Optional<Product> findById(Long id) {
        return jpaProductRepository.findById(id)
                .map(productMapper::toDomain);
    }

    // =========================
    // FIND ALL PRODUCTS
    // =========================
    @Override
    public List<Product> findAll() {
        return jpaProductRepository.findAll()
                .stream()
                .map(productMapper::toDomain)
                .collect(Collectors.toList());
    }

    // =========================
    // FEATURED PRODUCTS
    // =========================
    @Override
    public List<Product> findFeatured() {
        return jpaProductRepository.findByFeaturedTrue()
                .stream()
                .map(productMapper::toDomain)
                .toList();
    }

    // =========================
    // BY CATEGORY
    // =========================
    @Override
    public List<Product> findByCategoryId(Long categoryId) {
        return jpaProductRepository.findByCategoryId(categoryId)
                .stream()
                .map(productMapper::toDomain)
                .toList();
    }

    // =========================
    // CATEGORIES
    // =========================
    @Override
    public List<Category> findAllCategories() {
        return jpaCategoryRepository.findAll()
                .stream()
                .map(categoryMapper::toDomain)
                .toList();
    }

    // =========================
    // SAVE CATEGORY
    // =========================
    @Override
    public Category saveCategory(Category category) {

        if (category == null || category.getName() == null)
            throw new IllegalArgumentException("Category name is required");

        CategoryEntity entity = new CategoryEntity();
        entity.setName(category.getName());

        CategoryEntity saved = jpaCategoryRepository.save(entity);

        return categoryMapper.toDomain(saved);
    }
}