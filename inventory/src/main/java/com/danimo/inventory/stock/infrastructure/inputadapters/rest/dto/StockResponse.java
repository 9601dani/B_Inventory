package com.danimo.inventory.stock.infrastructure.inputadapters.rest.dto;

import com.danimo.inventory.stock.domain.Stock;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StockResponse {
    private UUID id;
    private UUID productId;
    private UUID locationId;
    private int currentStock;
    private int minimumStock;
    private int maximumStock;
    private int reorderPoint;
    private LocalDateTime lastMovementAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static StockResponse fromDomain(Stock stock) {
        if (stock == null) { return null; }

        return new StockResponse(
                stock.getId().getId(),
                stock.getProductId().getId(),
                stock.getLocationId().getLocationId(),
                stock.getCurrentStock().getCurrentStock(),
                stock.getMinimumStock().getMinimumStock(),
                stock.getMaximumStock().getMaximumStock(),
                stock.getReorderPoint().getReorderPoint(),
                stock.getLastMovementAt().getLastMovementAt(),
                stock.getCreateAt().getStockCreateAt(),
                stock.getUpdateAt().getUpdateAt()
        );
    }
}
