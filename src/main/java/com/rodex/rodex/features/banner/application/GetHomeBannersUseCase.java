package com.rodex.rodex.features.banner.application;
import org.springframework.stereotype.Service;

import com.rodex.rodex.features.banner.domain.Banner;
import com.rodex.rodex.features.banner.domain.BannerRepository;

import java.util.List;

@Service
public class GetHomeBannersUseCase {
    private final BannerRepository bannerRepository;

    public GetHomeBannersUseCase(BannerRepository bannerRepository) {
        this.bannerRepository = bannerRepository;
    }

    public List<Banner> execute() {
        return bannerRepository.findAll();
    }
}