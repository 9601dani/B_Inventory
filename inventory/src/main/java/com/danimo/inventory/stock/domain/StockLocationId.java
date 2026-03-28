package com.danimo.inventory.stock.domain;

import lombok.Value;

import java.util.UUID;

@Value
public class StockLocationId {
    UUID locationId;

    public StockLocationId(UUID locationId) {
        //TODO: Verificar la existencia de locationId
        this.locationId = locationId;
    }

    public static StockLocationId fromUUID(UUID locationId) {
        return new StockLocationId(locationId);
    }
}
