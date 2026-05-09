package com.rodex.rodex.features.cart.application.usecases;

import com.rodex.rodex.features.auth.domain.UserRepository;
import com.rodex.rodex.features.cart.data.entities.CartEntity;
import com.rodex.rodex.features.cart.data.entities.CartItemEntity;
import com.rodex.rodex.features.cart.domain.repos.CartRepository;
import com.rodex.rodex.features.products.domain.ProductRepository;
import com.rodex.rodex.features.products.data.entities.ProductEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AddToCartUseCase {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public AddToCartUseCase(
            CartRepository cartRepository,
            ProductRepository productRepository,
            UserRepository userRepository
    ) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    @Transactional
public void execute(String email, Long productId, int quantity) {

    if (quantity <= 0)
        throw new IllegalArgumentException("Quantity must be > 0");

    var user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    var product = productRepository.findById(productId)
            .orElseThrow(() -> new RuntimeException("Product not found"));

    CartEntity cart = cartRepository.findEntityByUserId(user.getId())
            .orElseThrow(() -> new RuntimeException("Cart not found"));


    CartItemEntity existingItem = cart.getItems()
            .stream()
            .filter(i -> i.getProduct().getId().equals(productId))
            .findFirst()
            .orElse(null);

    if (existingItem != null) {


        existingItem.setQuantity(existingItem.getQuantity() + quantity);

    } else {


        CartItemEntity newItem = new CartItemEntity();
        newItem.setCart(cart);

        ProductEntity productEntity = new ProductEntity();
        productEntity.setId(product.getId());

        newItem.setProduct(productEntity);
        newItem.setQuantity(quantity);
        newItem.setPrice(product.getPrice());

        cart.getItems().add(newItem);
    }


    recalculateCartTotal(cart);

    cartRepository.saveEntity(cart);
}
private void recalculateCartTotal(CartEntity cart) {

    if (cart.getItems() == null || cart.getItems().isEmpty()) {
        cart.setTotalPrice(java.math.BigDecimal.ZERO);
        return;
    }

    var total = cart.getItems()
            .stream()
            .map(i -> i.getPrice()
                    .multiply(java.math.BigDecimal.valueOf(i.getQuantity())))
            .reduce(java.math.BigDecimal.ZERO, java.math.BigDecimal::add);

    cart.setTotalPrice(total);
}
}