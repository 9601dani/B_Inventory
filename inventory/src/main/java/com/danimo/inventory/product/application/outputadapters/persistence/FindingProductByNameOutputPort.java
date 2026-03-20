package com.danimo.inventory.product.application.outputadapters.persistence;

import com.danimo.inventory.product.domain.Product;

import java.util.Optional;

public interface FindingProductByNameOutputPort {
    Optional<Product> findProductByName(String name);
}
