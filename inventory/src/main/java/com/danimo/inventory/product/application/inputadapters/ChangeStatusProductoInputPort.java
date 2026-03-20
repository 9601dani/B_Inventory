package com.danimo.inventory.product.application.inputadapters;

import com.danimo.inventory.product.domain.Product;

import java.util.UUID;

public interface ChangeStatusProductoInputPort {
    Product changeStatus(UUID id, boolean status);
}
