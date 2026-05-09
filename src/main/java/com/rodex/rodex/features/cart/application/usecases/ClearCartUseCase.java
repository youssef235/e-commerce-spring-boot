package com.rodex.rodex.features.cart.application.usecases;

import com.rodex.rodex.features.auth.domain.UserRepository;
import com.rodex.rodex.features.cart.data.jpa_repos.JpaCartRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClearCartUseCase {

    private final JpaCartRepository cartRepository;
    private final UserRepository userRepository;

    public ClearCartUseCase(
            JpaCartRepository cartRepository,
            UserRepository userRepository
    ) {
        this.cartRepository = cartRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public void execute(String email) {

        var user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        var cart = cartRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Cart not found"));


        if (cart.getItems() != null) {
            cart.getItems().clear();
        }


        cart.setTotalPrice(java.math.BigDecimal.ZERO);


        cartRepository.save(cart);
    }
}