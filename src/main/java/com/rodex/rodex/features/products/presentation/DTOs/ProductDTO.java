package com.rodex.rodex.features.products.presentation.DTOs;

import java.math.BigDecimal;
import java.util.List;

public record ProductDTO(

        Long id,
        String name,
        String description,

        BigDecimal price,
        BigDecimal discountPrice,

        Integer stock,

        boolean featured,
        boolean available,

        List<String> images,

        Long categoryId,
        Long brandId

) {}