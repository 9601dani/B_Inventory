package com.danimo.inventory.stock.domain;

import lombok.Value;

import java.util.UUID;

@Value
public class StockCurrentStock {
    int currentStock;

    public StockCurrentStock(Integer currentStock) {
        if(currentStock == null) {
            this.currentStock = 0;
            return;
        }

        if(currentStock < 0) {
            this.currentStock = 0;
            return;
        }

        this.currentStock = currentStock;
    }

    public static StockCurrentStock fromInteger(Integer currentStock) {
        return new StockCurrentStock(currentStock);
    }
}
