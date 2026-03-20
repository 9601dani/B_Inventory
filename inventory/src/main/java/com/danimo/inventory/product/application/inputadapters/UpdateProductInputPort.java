package com.danimo.inventory.product.application.inputadapters;

import com.danimo.inventory.product.application.usecases.updateproduct.UpdateProductDto;
import com.danimo.inventory.product.domain.Product;

public interface UpdateProductInputPort {
    Product updateProduct(UpdateProductDto dto);
}
