package com.danimo.inventory.product.domain;

import lombok.Value;

import java.time.LocalDateTime;
@Value
public class ProductCreatedAt {
    private final LocalDateTime createdAt;
    public ProductCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public static ProductCreatedAt generate(){return new ProductCreatedAt(LocalDateTime.now());}
    public static ProductCreatedAt fromLocalDateTime(LocalDateTime createdAt) { return new ProductCreatedAt(createdAt); }
}
