package com.danimo.inventory.product.application.usecases.createproduct;

import com.danimo.inventory.product.domain.Product;
import com.danimo.inventory.product.domain.ProductCreatedAt;
import com.danimo.inventory.product.domain.ProductId;
import com.danimo.inventory.product.domain.ProductUpdateAt;
import lombok.Value;

@Value
public class CreateProductDto {
    String name;
    String description;
    String unitMeasure;

    public Product toDomain(){
        return new Product(
                ProductId.generate(),
                this.name,
                this.description,
                this.unitMeasure,
                true,
                ProductCreatedAt.generate(),
                ProductUpdateAt.generate()
        );
    }
}
