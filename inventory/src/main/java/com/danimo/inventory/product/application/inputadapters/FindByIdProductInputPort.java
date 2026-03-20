package com.danimo.inventory.product.application.inputadapters;

import com.danimo.inventory.product.domain.Product;

import java.util.List;
import java.util.UUID;

public interface FindByIdProductInputPort {
    Product findById(UUID id);
}
