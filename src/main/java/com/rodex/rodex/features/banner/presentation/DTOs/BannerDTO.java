package com.rodex.rodex.features.banner.presentation.DTOs;

public record BannerDTO(
    Long id,
    String title,
    String subTitle,
    String imageUrl
) {}