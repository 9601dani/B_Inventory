package com.danimo.inventory.product.application.outputadapters.persistence;

import com.danimo.inventory.product.domain.Product;

import java.util.List;
import java.util.Optional;

public interface FindingAllProductOutputPort {
    List<Product> findAllProducts();
}
