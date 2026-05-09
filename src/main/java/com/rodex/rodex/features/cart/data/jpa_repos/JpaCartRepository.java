package com.rodex.rodex.features.cart.data.jpa_repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rodex.rodex.features.cart.data.entities.CartEntity;

import java.util.Optional;

public interface JpaCartRepository extends JpaRepository<CartEntity, Long> {

    Optional<CartEntity> findByUserId(Long userId);
}