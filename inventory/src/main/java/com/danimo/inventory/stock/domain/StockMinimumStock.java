package com.danimo.inventory.stock.domain;

import lombok.Value;

@Value
public class StockMinimumStock {
    int minimumStock;

    public StockMinimumStock(Integer minimumStock) {
        if(minimumStock == null) {
            this.minimumStock = 0;
            return;
        }

        if(minimumStock < 0) {
            this.minimumStock = 0;
            return;
        }

        this.minimumStock = minimumStock;
    }

    public static StockMinimumStock fromInteger(Integer minimumStock) {
        return new StockMinimumStock(minimumStock);
    }

}
