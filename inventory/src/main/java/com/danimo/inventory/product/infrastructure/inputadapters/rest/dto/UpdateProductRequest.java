package com.danimo.inventory.product.infrastructure.inputadapters.rest.dto;

import com.danimo.inventory.product.application.usecases.updateproduct.UpdateProductDto;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class UpdateProductRequest {
    private UUID id;
    private String name;
    private String description;
    private String unitMeasure;
    private boolean isActive;
    private LocalDateTime createdAt;

    public UpdateProductDto toDomain(){
        return new UpdateProductDto(
                this.id,
                this.name,
                this.description,
                this.unitMeasure,
                this.isActive,
                this.createdAt
        );
    }
}
