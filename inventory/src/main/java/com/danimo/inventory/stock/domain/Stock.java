package com.danimo.inventory.stock.domain;

import com.danimo.inventory.common.domain.annotations.DomainEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;


@DomainEntity
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Stock {
    private StockId id;
    private StockProductId productId;
    private StockLocationId locationId;
    private StockCurrentStock currentStock;
    private StockMinimumStock minimumStock;
    private StockMaximumStock maximumStock;
    private StockReorderPoint reorderPoint;
    private StockLastMovementAt lastMovementAt;
    private StockCreateAt createAt;
    private StockUpdateAt updateAt;


}
