package com.rodex.rodex.features.products.data.jpa_repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rodex.rodex.features.products.data.entities.BrandEntity;

public interface JpaBrandRepository extends JpaRepository<BrandEntity, Long> {}