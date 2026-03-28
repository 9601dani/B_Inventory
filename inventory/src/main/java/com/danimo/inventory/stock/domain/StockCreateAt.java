package com.danimo.inventory.stock.domain;

import lombok.Value;

import java.time.LocalDateTime;

@Value
public class StockCreateAt {
    LocalDateTime stockCreateAt;

    public StockCreateAt(LocalDateTime stockCreateAt) {
        this.stockCreateAt = stockCreateAt;
    }

    public static StockCreateAt generate() { return new StockCreateAt(LocalDateTime.now()); }
    public static StockCreateAt fromLocalDateTime(LocalDateTime stockCreateAt){ return new StockCreateAt(stockCreateAt); }

}
