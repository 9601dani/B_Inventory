package com.danimo.inventory.product.application.usecases.updateproduct;

import com.danimo.inventory.product.domain.Product;
import com.danimo.inventory.product.domain.ProductCreatedAt;
import com.danimo.inventory.product.domain.ProductId;
import com.danimo.inventory.product.domain.ProductUpdateAt;
import lombok.Value;

import java.time.LocalDateTime;
import java.util.UUID;

@Value
public class UpdateProductDto {
    UUID id;
    String name;
    String description;
    String unitMeasure;
    Boolean isActive;
    LocalDateTime createdAt;

    public Product toDomain(Product exists){
        return new Product(
                exists.getId(),
                this.name,
                this.description,
                this.unitMeasure,
                this.isActive,
                ProductCreatedAt.fromLocalDateTime(createdAt),
                ProductUpdateAt.generate()
        );
    }
}
