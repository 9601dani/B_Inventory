package com.danimo.inventory.stock.domain;

import lombok.Value;

@Value
public class StockMaximumStock {
    int maximumStock;

    public StockMaximumStock(Integer maximumStock) {
        if(maximumStock == null) {
            this.maximumStock = 0;
            return;
        }

        if(maximumStock < 0) {
            this.maximumStock = 0;
            return;
        }

        this.maximumStock = maximumStock;
    }

    public static StockMaximumStock fromInteger(Integer maximumStock) {
        return new StockMaximumStock(maximumStock);
    }
}
