package com.danimo.inventory.stock.domain;

import lombok.Value;

@Value
public class StockReorderPoint {
    int reorderPoint;

    public StockReorderPoint(Integer reorderPoint) {
        if(reorderPoint == null){
            this.reorderPoint = 0;
            return;
        }
        this.reorderPoint = reorderPoint;
    }

    public static StockReorderPoint fromInteger(Integer reorderPoint) { return new StockReorderPoint(reorderPoint); }
}
