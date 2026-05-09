package com.rodex.rodex.features.banner.presentation;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rodex.rodex.features.banner.application.AddBannerUseCase;
import com.rodex.rodex.features.banner.application.DeleteBannerUseCase;
import com.rodex.rodex.features.banner.application.GetHomeBannersUseCase;
import com.rodex.rodex.features.banner.application.UpdateBannerUseCase;
import com.rodex.rodex.features.banner.domain.Banner;

import java.util.List;

@RestController
@RequestMapping("/api/v1/banners")
public class BannerController {
    private final GetHomeBannersUseCase getBannersUseCase;
    private final AddBannerUseCase addBannerUseCase;
    private final UpdateBannerUseCase updateBannerUseCase;
    private final DeleteBannerUseCase deleteBannerUseCase;

    public BannerController(GetHomeBannersUseCase getBannersUseCase, AddBannerUseCase addBannerUseCase,
                            UpdateBannerUseCase updateBannerUseCase, DeleteBannerUseCase deleteBannerUseCase) {
        this.getBannersUseCase = getBannersUseCase;
        this.addBannerUseCase = addBannerUseCase;
        this.updateBannerUseCase = updateBannerUseCase;
        this.deleteBannerUseCase = deleteBannerUseCase;
    }

    @GetMapping
    public ResponseEntity<List<Banner>> getAll() {
        return ResponseEntity.ok(getBannersUseCase.execute());
    }


    @PostMapping
    public ResponseEntity<Banner> add(@RequestBody Banner banner) {
        return ResponseEntity.ok(addBannerUseCase.execute(banner));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Banner> update(@PathVariable Long id, @RequestBody Banner banner) {
        return ResponseEntity.ok(updateBannerUseCase.execute(id, banner));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deleteBannerUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}