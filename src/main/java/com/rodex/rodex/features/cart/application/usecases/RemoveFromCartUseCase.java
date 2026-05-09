package com.rodex.rodex.features.cart.application.usecases;

import org.springframework.stereotype.Service;
import com.rodex.rodex.features.cart.domain.repos.CartRepository;
import com.rodex.rodex.features.auth.domain.UserRepository;

@Service
public class RemoveFromCartUseCase {

    private final CartRepository cartRepository;
    private final UserRepository userRepository;

    public RemoveFromCartUseCase(
            CartRepository cartRepository,
            UserRepository userRepository
    ) {
        this.cartRepository = cartRepository;
        this.userRepository = userRepository;
    }
public void execute(String email, Long productId) {

    var user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    var cart = cartRepository.getOrCreateByUserId(user.getId());

    cart.removeItem(productId);

    cart.recalculateTotal();

    cartRepository.save(cart);
}
}