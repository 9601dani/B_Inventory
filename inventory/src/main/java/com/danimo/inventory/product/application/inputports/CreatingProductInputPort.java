package com.danimo.inventory.product.application.inputports;

import com.danimo.inventory.product.application.usecases.createproduct.CreateProductDto;
import com.danimo.inventory.product.domain.Product;

public interface CreatingProductInputPort {
    Product createProduct(CreateProductDto dto);
}
