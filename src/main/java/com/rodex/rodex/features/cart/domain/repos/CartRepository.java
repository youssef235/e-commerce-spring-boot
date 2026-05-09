package com.rodex.rodex.features.cart.domain.repos;

import java.util.Optional;

import com.rodex.rodex.features.cart.data.entities.CartEntity;
import com.rodex.rodex.features.cart.domain.models.Cart;

public interface CartRepository {
    Cart getOrCreateByUserId(Long userId);
    Cart save(Cart cart);
    void clear(Long userId);
        Optional<CartEntity> findEntityByUserId(Long userId);
            CartEntity saveEntity(CartEntity cart);


}