package com.rodex.rodex.features.banner.application;
import org.springframework.stereotype.Service;

import com.rodex.rodex.features.banner.domain.BannerRepository;

@Service
public class DeleteBannerUseCase {
    private final BannerRepository bannerRepository;
    public DeleteBannerUseCase(BannerRepository bannerRepository) { this.bannerRepository = bannerRepository; }
    public void execute(Long id) { bannerRepository.delete(id); }
}