package com.rodex.rodex.features.cart.presentation.DTOs;

public class RemoveFromCartRequest {

    private Long productId;

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }
}