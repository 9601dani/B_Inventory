package com.danimo.inventory.product.infrastructure.inputadapters.rest.dto;

import com.danimo.inventory.product.domain.Product;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {
    private UUID id;
    private String name;
    private String description;
    private String unitMeasure;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static ProductResponse fromDomain(Product product) {
        return new ProductResponse(
                product.getId().getId(),
                product.getName(),
                product.getDescription(),
                product.getUnitMeasure(),
                product.getIsActive(),
                product.getCreatedAt().getCreatedAt(),
                product.getUpdatedAt().getUpdateAt()
        );
    }

}
