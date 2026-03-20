package com.danimo.inventory.product.application.outputadapters.persistence;

import com.danimo.inventory.product.domain.Product;

import java.util.Optional;
import java.util.UUID;

public interface FindingProductByIdOutputPort {
    Optional<Product> findProductById(UUID id);
}
