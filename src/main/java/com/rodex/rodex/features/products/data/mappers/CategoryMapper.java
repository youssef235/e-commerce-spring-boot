package com.rodex.rodex.features.products.data.mappers;

import org.springframework.stereotype.Component;

import com.rodex.rodex.features.products.data.entities.CategoryEntity;
import com.rodex.rodex.features.products.domain.Category;

@Component
public class CategoryMapper {

    public Category toDomain(CategoryEntity entity) {
        if (entity == null) return null;

        Category c = new Category();
        c.setId(entity.getId());
        c.setName(entity.getName());
        return c;
    }
}