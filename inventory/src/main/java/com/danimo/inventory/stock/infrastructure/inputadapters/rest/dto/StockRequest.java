package com.danimo.inventory.stock.infrastructure.inputadapters.rest.dto;

import com.danimo.inventory.stock.application.usecases.createstock.CreateStockDto;
import com.danimo.inventory.stock.domain.Stock;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StockRequest {
    private UUID productId;
    private UUID locationId;
    private int currentStock;
    private int minimumStock;
    private int maximumStock;
    private int reorderPoint;

    public CreateStockDto toDomain(){
        return new CreateStockDto(productId, locationId, currentStock, minimumStock, maximumStock, reorderPoint);
    }

}
