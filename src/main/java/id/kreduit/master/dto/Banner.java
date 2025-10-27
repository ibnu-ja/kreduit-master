package id.kreduit.master.dto;

import id.kreduit.master.model.BannerEntity;
import internal.org.springframework.content.s3.io.S3StoreResource;
import org.springframework.core.io.Resource;
import org.springframework.util.function.ThrowingSupplier;

import java.io.Serial;
import java.io.Serializable;

public record Banner(
        String bannerId,
        String code,
        String imagePath,
        String actionDetail,
        String description,
        String imageName,
        String userId
) implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    public Banner(BannerEntity entity, Resource resource) {
        this(
                entity.getId().toString(),
                entity.getCode(),
                ThrowingSupplier.of(resource::getURL).get().toString(),
                entity.getAction(),
                entity.getDescription(),
                resource.getFilename(),
                null
        );
    }
}
