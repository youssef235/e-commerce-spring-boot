package com.rodex.rodex.features.banner.data;

import org.springframework.stereotype.Component;

import com.rodex.rodex.features.banner.domain.Banner;

@Component
public class BannerMapper {

    public Banner toDomain(BannerEntity entity) {
        if (entity == null) return null;
        Banner domain = new Banner();
        domain.setId(entity.getId());
        domain.setTitle(entity.getTitle());
        domain.setSubTitle(entity.getSubTitle());
        domain.setImageUrl(entity.getImageUrl());
        return domain;
    }

    public BannerEntity toEntity(Banner domain) {
        if (domain == null) return null;
        BannerEntity entity = new BannerEntity();
        entity.setId(domain.getId());
        entity.setTitle(domain.getTitle());
        entity.setSubTitle(domain.getSubTitle());
        entity.setImageUrl(domain.getImageUrl());
        return entity;
    }
}