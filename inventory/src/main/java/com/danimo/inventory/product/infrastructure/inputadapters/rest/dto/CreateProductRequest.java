package com.danimo.inventory.product.infrastructure.inputadapters.rest.dto;

import com.danimo.inventory.product.application.usecases.createproduct.CreateProductDto;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
public class CreateProductRequest {
    private String name;
    private String description;
    private String unitMeasure;

    public CreateProductDto toDomain(){
        return new CreateProductDto(
                this.name,
                this.description,
                this.unitMeasure
        );
    }
}
