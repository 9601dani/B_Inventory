package com.danimo.inventory.stock.domain;

import com.danimo.inventory.product.domain.ProductId;
import lombok.Value;

import java.util.UUID;

@Value
public class StockId {
    UUID id;

    public StockId(UUID id) {
        this.id = id;
    }

    public static StockId generate() { return new StockId(UUID.randomUUID()); }
    public static StockId fromUuid(UUID uuid){ return new StockId(uuid); }
}
