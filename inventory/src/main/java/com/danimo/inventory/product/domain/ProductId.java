package com.danimo.inventory.product.domain;

import lombok.Value;

import java.util.UUID;

@Value
public class ProductId {
    UUID id;

    public ProductId(UUID id) {
        this.id = id;
    }

    public static ProductId generate() { return new ProductId(UUID.randomUUID()); }
    public static ProductId fromUuid(UUID uuid){ return new ProductId(uuid); }
}
