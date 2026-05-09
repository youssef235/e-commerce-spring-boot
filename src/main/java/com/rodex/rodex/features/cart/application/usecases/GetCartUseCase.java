package com.rodex.rodex.features.cart.application.usecases;

import com.rodex.rodex.features.auth.data.repos.UserJpaRepository;
import com.rodex.rodex.features.cart.data.jpa_repos.JpaCartRepository;
import com.rodex.rodex.features.cart.data.mappers.CartMapper;
import com.rodex.rodex.features.cart.domain.models.Cart;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetCartUseCase {

    private final JpaCartRepository cartRepo;
    private final UserJpaRepository userRepo;
    private final CartMapper mapper;

    @Transactional(readOnly = true)
    public Cart execute(String email) {
        var user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        var cartEntity = cartRepo.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        return mapper.toDomain(cartEntity);
    }
}