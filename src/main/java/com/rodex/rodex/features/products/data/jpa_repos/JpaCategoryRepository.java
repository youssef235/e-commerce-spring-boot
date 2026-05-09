package com.rodex.rodex.features.products.data.jpa_repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rodex.rodex.features.products.data.entities.CategoryEntity;

public interface JpaCategoryRepository extends JpaRepository<CategoryEntity, Long> {
}