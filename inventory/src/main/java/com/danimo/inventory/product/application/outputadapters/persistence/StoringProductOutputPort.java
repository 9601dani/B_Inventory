package com.danimo.inventory.product.application.outputadapters.persistence;

import com.danimo.inventory.product.domain.Product;

public interface StoringProductOutputPort {
    Product save(Product product);
}
