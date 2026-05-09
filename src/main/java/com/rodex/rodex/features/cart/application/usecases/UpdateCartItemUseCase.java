package com.rodex.rodex.features.cart.application.usecases;

import org.springframework.stereotype.Service;
import com.rodex.rodex.features.cart.domain.repos.CartRepository;
import com.rodex.rodex.features.auth.domain.UserRepository;

@Service
public class UpdateCartItemUseCase {

    private final CartRepository cartRepository;
    private final UserRepository userRepository;

    public UpdateCartItemUseCase(
            CartRepository cartRepository,
            UserRepository userRepository
    ) {
        this.cartRepository = cartRepository;
        this.userRepository = userRepository;
    }

   public void execute(String email, Long productId, int quantity) {

    var user = userRepository.findByEmail(email)
            .orElseThrow();

    var cart = cartRepository.getOrCreateByUserId(user.getId());

    cart.updateItem(productId, quantity);

    cart.recalculateTotal(); 

    cartRepository.save(cart);
}
}