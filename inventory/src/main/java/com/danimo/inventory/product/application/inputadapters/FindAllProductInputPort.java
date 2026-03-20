package com.danimo.inventory.product.application.inputadapters;

import com.danimo.inventory.product.domain.Product;

import java.util.List;

public interface FindAllProductInputPort {
    List<Product> findAll();
}
