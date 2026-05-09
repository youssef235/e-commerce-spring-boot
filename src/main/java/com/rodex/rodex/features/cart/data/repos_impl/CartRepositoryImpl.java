package com.rodex.rodex.features.cart.data.repos_impl;

import org.springframework.stereotype.Repository;

import com.rodex.rodex.features.cart.data.entities.*;
import com.rodex.rodex.features.cart.data.jpa_repos.JpaCartRepository;
import com.rodex.rodex.features.cart.data.mappers.CartMapper;
import com.rodex.rodex.features.cart.domain.models.*;
import com.rodex.rodex.features.cart.domain.repos.CartRepository;
import com.rodex.rodex.features.auth.data.repos.UserJpaRepository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Optional;

@Repository
public class CartRepositoryImpl implements CartRepository {

    private final JpaCartRepository jpaCartRepository;
    private final UserJpaRepository userJpaRepository;
    private final CartMapper mapper;

    public CartRepositoryImpl(
            JpaCartRepository jpaCartRepository,
            UserJpaRepository userJpaRepository,
            CartMapper mapper
    ) {
        this.jpaCartRepository = jpaCartRepository;
        this.userJpaRepository = userJpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Cart getOrCreateByUserId(Long userId) {

        CartEntity entity = jpaCartRepository.findByUserId(userId)
                .orElseGet(() -> {

                    var user = userJpaRepository.findById(userId)
                            .orElseThrow(() -> new RuntimeException("User not found"));

                    CartEntity cart = new CartEntity();
                    cart.setUser(user);
                    cart.setItems(new ArrayList<>());
                    cart.setTotalPrice(BigDecimal.ZERO);

                    return jpaCartRepository.save(cart);
                });

        return mapper.toDomain(entity);
    }

    @Override
    public Cart save(Cart cart) {

        CartEntity entity = mapper.toEntity(cart);


        if (entity.getItems() == null) {
            entity.setItems(new ArrayList<>());
        }

        CartEntity saved = jpaCartRepository.save(entity);

        return mapper.toDomain(saved);
    }

    @Override
    public void clear(Long userId) {

        jpaCartRepository.findByUserId(userId).ifPresent(cart -> {

            if (cart.getItems() != null) {
                cart.getItems().clear();
            }

            cart.setTotalPrice(BigDecimal.ZERO);

            jpaCartRepository.save(cart);
        });
    }

@Override
public Optional<CartEntity> findEntityByUserId(Long userId) {
    return jpaCartRepository.findByUserId(userId);
}

@Override
public CartEntity saveEntity(CartEntity cart) {
    return jpaCartRepository.save(cart);
}

    
}