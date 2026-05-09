package com.rodex.rodex.features.products.data.jpa_repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rodex.rodex.features.products.data.entities.ProductEntity;

import java.util.List;

public interface JpaProductRepository extends JpaRepository<ProductEntity, Long> {
    List<ProductEntity> findByFeaturedTrue();
    List<ProductEntity> findByCategoryId(Long categoryId);
}