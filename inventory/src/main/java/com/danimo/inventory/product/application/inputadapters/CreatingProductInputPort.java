package com.danimo.inventory.product.application.inputadapters;

import com.danimo.inventory.product.application.usecases.createproduct.CreateProductDto;
import com.danimo.inventory.product.domain.Product;

public interface CreatingProductInputPort {
    Product createProduct(CreateProductDto dto);
}
