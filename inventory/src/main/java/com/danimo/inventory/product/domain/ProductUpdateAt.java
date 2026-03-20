package com.danimo.inventory.product.domain;

import lombok.Value;

import java.time.LocalDateTime;
@Value
public class ProductUpdateAt {
    private final LocalDateTime updateAt;
    
    public ProductUpdateAt(LocalDateTime updateAt) {
        this.updateAt = updateAt;
    }
    
    public static ProductUpdateAt generate() { return new ProductUpdateAt(LocalDateTime.now()); }
    public static ProductUpdateAt fromLocalDateTime(LocalDateTime updateAt) { return new ProductUpdateAt(updateAt); }
}
