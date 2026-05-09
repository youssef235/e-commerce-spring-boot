package com.rodex.rodex.features.banner.data;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaBannerRepository extends JpaRepository<BannerEntity, Long> {
}