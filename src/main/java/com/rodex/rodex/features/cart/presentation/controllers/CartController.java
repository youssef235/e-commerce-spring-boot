package com.rodex.rodex.features.cart.presentation.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.rodex.rodex.features.cart.application.usecases.*;
import com.rodex.rodex.features.cart.domain.models.Cart;
import com.rodex.rodex.features.cart.presentation.DTOs.*;

@RestController
@RequestMapping("/api/v1/cart")
public class CartController {

    private final AddToCartUseCase addToCartUseCase;
    private final GetCartUseCase getCartUseCase;
    private final RemoveFromCartUseCase removeFromCartUseCase;
    private final UpdateCartItemUseCase updateCartItemUseCase;
    private final ClearCartUseCase clearCartUseCase;
    public CartController(
            AddToCartUseCase addToCartUseCase,
            GetCartUseCase getCartUseCase,
            RemoveFromCartUseCase removeFromCartUseCase,
            UpdateCartItemUseCase updateCartItemUseCase,
            ClearCartUseCase clearCartUseCase
    ) {
        this.addToCartUseCase = addToCartUseCase;
        this.getCartUseCase = getCartUseCase;
        this.removeFromCartUseCase = removeFromCartUseCase;
        this.updateCartItemUseCase = updateCartItemUseCase;
        this.clearCartUseCase = clearCartUseCase;
    }




    @PostMapping("/add")
    public ResponseEntity<Void> add(
            @RequestBody AddToCartRequest request,
            Authentication auth
    ) {

        addToCartUseCase.execute(
                auth.getName(),
                request.getProductId(),
                request.getQuantity()
        );

        return ResponseEntity.ok().build();
    }




    @GetMapping
    public ResponseEntity<Cart> get(Authentication auth) {

        return ResponseEntity.ok(
                getCartUseCase.execute(auth.getName())
        );
    }




    @DeleteMapping("/remove")
    public ResponseEntity<Void> remove(
            @RequestBody RemoveFromCartRequest request,
            Authentication auth
    ) {

        removeFromCartUseCase.execute(
                auth.getName(),
                request.getProductId()
        );

        return ResponseEntity.ok().build();
    }




    @PutMapping("/update")
    public ResponseEntity<Void> update(
            @RequestBody UpdateCartRequest request,
            Authentication auth
    ) {

        updateCartItemUseCase.execute(
                auth.getName(),
                request.getProductId(),
                request.getQuantity()
        );

        return ResponseEntity.ok().build();
    }


    @DeleteMapping("/clear")
public ResponseEntity<Void> clear(Authentication auth) {

    var userEmail = auth.getName();

     clearCartUseCase.execute(userEmail);

    return ResponseEntity.ok().build();
}
}