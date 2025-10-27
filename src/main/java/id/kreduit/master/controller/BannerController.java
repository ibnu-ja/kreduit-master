package id.kreduit.master.controller;

import id.kreduit.common.dto.v1.BaseResponse;
import id.kreduit.common.v1.V1Components;
import id.kreduit.master.dto.Banner;
import id.kreduit.master.model.BannerContentStore;
import id.kreduit.master.model.BannerRepository;
import internal.org.springframework.content.s3.io.S3StoreResource;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/master")
@V1Components
@RequiredArgsConstructor
public class BannerController {

    private final BannerRepository bannerRepository;
    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    private final BannerContentStore bannerContentStore;

    @GetMapping("/getListBanner")
    public BaseResponse<List<Banner>> getListBanner() {
        List<Banner> banners = bannerRepository.findAllByCodeAndActiveIsTrue("HOME").stream().map(entity -> {
            Resource resource = bannerContentStore.getResource(entity);
            return new Banner(entity, resource);
        }).toList();

        return BaseResponse.ok(banners);
    }

}
