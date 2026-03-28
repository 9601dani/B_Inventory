package com.danimo.inventory.stock.domain;

import lombok.Value;

import java.time.LocalDateTime;

@Value
public class StockUpdateAt {
    LocalDateTime updateAt;

    public StockUpdateAt(LocalDateTime updateAt) {
        this.updateAt = updateAt;
    }

    public static StockUpdateAt generate() { return new StockUpdateAt(LocalDateTime.now()); }
    public static StockUpdateAt fromLocalDateTime(LocalDateTime updateAt){ return new StockUpdateAt(updateAt); }

}
