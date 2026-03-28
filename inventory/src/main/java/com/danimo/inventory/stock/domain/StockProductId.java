package com.danimo.inventory.stock.domain;

import com.danimo.inventory.product.application.inputports.FindByIdProductInputPort;
import com.danimo.inventory.product.domain.Product;
import lombok.Value;

import java.util.UUID;

@Value
public class StockProductId {
    UUID id;

    public StockProductId(UUID id) {
        if (id == null) throw new IllegalArgumentException("ProductId cannot be null");
        this.id = id;
    }

    public static StockProductId fromUuid(UUID uuid){ return new StockProductId(uuid); }

}
