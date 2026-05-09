package com.rodex.rodex.features.cart.presentation.DTOs;

import java.util.List;

public record CartDTO(
    Long userId,
    Double totalPrice,
    List<CartItemDTO> items
) {}