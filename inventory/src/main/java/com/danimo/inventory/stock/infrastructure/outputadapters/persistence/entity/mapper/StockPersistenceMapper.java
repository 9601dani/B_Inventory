package com.danimo.inventory.stock.infrastructure.outputadapters.persistence.entity.mapper;

import com.danimo.inventory.stock.domain.*;
import com.danimo.inventory.stock.infrastructure.outputadapters.persistence.entity.StockDbEntity;
import org.springframework.stereotype.Component;

@Component
public class StockPersistenceMapper {
    public StockDbEntity toDbEntity(Stock stock) {
        if(stock == null) return null;

        return new StockDbEntity(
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

    public Stock toDomainEntity(StockDbEntity dbEntity){
        if(dbEntity == null) return null;

        return new Stock(
                StockId.fromUuid(dbEntity.getId()),
                StockProductId.fromUuid(dbEntity.getProductId()),
                StockLocationId.fromUUID(dbEntity.getLocationId()),
                StockCurrentStock.fromInteger(dbEntity.getCurrentStock()),
                StockMinimumStock.fromInteger(dbEntity.getMinimumStock()),
                StockMaximumStock.fromInteger(dbEntity.getMaximumStock()),
                StockReorderPoint.fromInteger(dbEntity.getReorderPoint()),
                StockLastMovementAt.fromLocalDateTime(dbEntity.getLastMovementAt()),
                StockCreateAt.fromLocalDateTime(dbEntity.getCreateAt()),
                StockUpdateAt.fromLocalDateTime(dbEntity.getUpdateAt())
        );
    }
}
