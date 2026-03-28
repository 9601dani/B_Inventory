package com.danimo.inventory.product.application.inputports;

import com.danimo.inventory.product.domain.Product;

import java.util.UUID;

public interface FindByIdProductInputPort {
    Product findById(UUID id);
}
