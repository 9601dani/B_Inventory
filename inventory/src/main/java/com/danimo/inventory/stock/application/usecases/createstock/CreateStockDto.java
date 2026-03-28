package com.danimo.inventory.stock.application.usecases.createstock;

import com.danimo.inventory.stock.domain.*;
import lombok.Value;

import java.util.UUID;

@Value
public class CreateStockDto {
    UUID productId;
    UUID locationId;
    Integer currentStock;
    Integer minimumStock;
    Integer maximumStock;
    Integer reorderPoint;

    public Stock toDomain(){
        return new Stock(
                StockId.generate(),
                StockProductId.fromUuid(productId),
                StockLocationId.fromUUID(locationId),
                StockCurrentStock.fromInteger(currentStock),
                StockMinimumStock.fromInteger(minimumStock),
                StockMaximumStock.fromInteger(maximumStock),
                StockReorderPoint.fromInteger(reorderPoint),
                StockLastMovementAt.generate(),
                StockCreateAt.generate(),
                StockUpdateAt.generate()
        );
    }

}
