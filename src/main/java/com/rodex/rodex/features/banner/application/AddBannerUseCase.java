package com.rodex.rodex.features.banner.application;
import org.springframework.stereotype.Service;

import com.rodex.rodex.features.banner.domain.Banner;
import com.rodex.rodex.features.banner.domain.BannerRepository;

@Service
public class AddBannerUseCase {
    private final BannerRepository bannerRepository;

    public AddBannerUseCase(BannerRepository bannerRepository) {
        this.bannerRepository = bannerRepository;
    }

    public Banner execute(Banner banner) {
        if (banner.getTitle() == null || banner.getImageUrl() == null) {
            throw new RuntimeException("العنوان وصورة البانر مطلوبان");
        }
        return bannerRepository.save(banner);
    }
}