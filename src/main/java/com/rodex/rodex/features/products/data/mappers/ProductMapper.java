package com.rodex.rodex.features.products.data.mappers;

import org.springframework.stereotype.Component;

import com.rodex.rodex.features.auth.data.UserEntity;
import com.rodex.rodex.features.products.data.entities.*;
import com.rodex.rodex.features.products.domain.Product;
import com.rodex.rodex.features.products.presentation.DTOs.ProductDTO;

import java.util.ArrayList;

@Component
public class ProductMapper {

    // ================= DTO → Domain =================
    public Product toDomain(ProductDTO dto) {

        Product p = new Product();

        if (dto == null) return null;

        p.setId(dto.id());
        p.setName(dto.name());
        p.setDescription(dto.description());

        p.setPrice(dto.price());
        p.setDiscountPrice(dto.discountPrice());

        p.setStock(dto.stock());

        p.setFeatured(dto.featured());
        p.setAvailable(dto.available());

        p.setImages(dto.images() != null ? dto.images() : new ArrayList<>());

        p.setCategoryId(dto.categoryId());
        p.setBrandId(dto.brandId());

        return p;
    }

    // ================= Domain → DTO =================
    public ProductDTO toDTO(Product p) {

        if (p == null) return null;

        return new ProductDTO(
                p.getId(),
                p.getName(),
                p.getDescription(),
                p.getPrice(),
                p.getDiscountPrice(),
                p.getStock(),
                p.isFeatured(),
                p.isAvailable(),
                p.getImages(),
                p.getCategoryId(),
                p.getBrandId()
        );
    }

    // ================= Entity → Domain =================
    public Product toDomain(ProductEntity e) {

        if (e == null) return null;

        Product p = new Product();

        p.setId(e.getId());
        p.setName(e.getName());
        p.setDescription(e.getDescription());

        p.setPrice(e.getPrice());
        p.setDiscountPrice(e.getDiscountPrice());

        p.setStock(e.getStock());

        p.setSoldCount(e.getSoldCount());
        p.setRating(e.getRating());
        p.setReviewCount(e.getReviewCount());

        p.setFeatured(e.isFeatured());
        p.setAvailable(e.isAvailable());

        p.setImages(e.getImages() != null ? e.getImages() : new ArrayList<>());

        if (e.getCategory() != null)
            p.setCategoryId(e.getCategory().getId());

        if (e.getBrand() != null)
            p.setBrandId(e.getBrand().getId());

        if (e.getOwner() != null)
            p.setOwnerId(e.getOwner().getId());

        p.setCreatedAt(e.getCreatedAt());
        p.setUpdatedAt(e.getUpdatedAt());

        return p;
    }

    // ================= Domain → Entity =================
    public ProductEntity toEntity(Product p,
                                  CategoryEntity category,
                                  BrandEntity brand,
                                  UserEntity owner) {

        ProductEntity e = new ProductEntity();

        e.setId(p.getId());
        e.setName(p.getName());
        e.setDescription(p.getDescription());

        e.setPrice(p.getPrice());
        e.setDiscountPrice(p.getDiscountPrice());

        e.setStock(p.getStock());

        e.setSoldCount(p.getSoldCount());
        e.setRating(p.getRating());
        e.setReviewCount(p.getReviewCount());

        e.setFeatured(p.isFeatured());
        e.setAvailable(p.isAvailable());

        e.setImages(p.getImages());

        e.setCategory(category);
        e.setBrand(brand);
        e.setOwner(owner);

        return e;
    }
}