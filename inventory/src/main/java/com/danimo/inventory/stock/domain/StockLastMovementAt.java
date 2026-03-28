package com.danimo.inventory.stock.domain;

import lombok.Value;

import java.time.LocalDateTime;
import java.util.UUID;

@Value
public class StockLastMovementAt {
    LocalDateTime lastMovementAt;

    public StockLastMovementAt(LocalDateTime lastMovementAt) {
        this.lastMovementAt = lastMovementAt;
    }

    public static StockLastMovementAt generate() { return new StockLastMovementAt(LocalDateTime.now()); }
    public static StockLastMovementAt fromLocalDateTime(LocalDateTime lastMovementAt){ return new StockLastMovementAt(lastMovementAt); }

}
