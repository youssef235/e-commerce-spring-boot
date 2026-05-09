package com.rodex.rodex.features.banner.application;
import org.springframework.stereotype.Service;

import com.rodex.rodex.features.banner.domain.Banner;
import com.rodex.rodex.features.banner.domain.BannerRepository;

@Service
public class UpdateBannerUseCase {
    private final BannerRepository bannerRepository;
    public UpdateBannerUseCase(BannerRepository bannerRepository) { this.bannerRepository = bannerRepository; }

    public Banner execute(Long id, Banner banner) {
        if (!bannerRepository.exists(id)) throw new RuntimeException("Banner not found");
        banner.setId(id);
        return bannerRepository.save(banner);
    }
}