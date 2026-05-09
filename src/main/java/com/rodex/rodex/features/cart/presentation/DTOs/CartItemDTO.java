package com.rodex.rodex.features.cart.presentation.DTOs;

public record CartItemDTO(
    Long productId,
    Integer quantity,
    Double price
) {}