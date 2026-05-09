package com.rodex.rodex.features.banner.data;

import org.springframework.stereotype.Repository;

import com.rodex.rodex.features.banner.domain.Banner;
import com.rodex.rodex.features.banner.domain.BannerRepository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class BannerRepositoryImpl implements BannerRepository {

    private final JpaBannerRepository jpaBannerRepository;
    private final BannerMapper bannerMapper;

    public BannerRepositoryImpl(JpaBannerRepository jpaBannerRepository, BannerMapper bannerMapper) {
        this.jpaBannerRepository = jpaBannerRepository;
        this.bannerMapper = bannerMapper;
    }

    @Override
    public List<Banner> findAll() {

        return jpaBannerRepository.findAll()
                .stream()
                .map(bannerMapper::toDomain)
                .collect(Collectors.toList());
    }

 @Override
    public Banner save(Banner banner) {
        BannerEntity entity = bannerMapper.toEntity(banner);
        return bannerMapper.toDomain(jpaBannerRepository.save(entity));
    }

    @Override
    public void delete(Long id) {
        jpaBannerRepository.deleteById(id);
    }

    @Override
    public boolean exists(Long id) {
        return jpaBannerRepository.existsById(id);
    }
}