package com.rodex.rodex.features.banner.domain;

import java.util.List;

public interface BannerRepository {
    List<Banner> findAll();
    Banner save(Banner banner);
    void delete(Long id);
    boolean exists(Long id);
}