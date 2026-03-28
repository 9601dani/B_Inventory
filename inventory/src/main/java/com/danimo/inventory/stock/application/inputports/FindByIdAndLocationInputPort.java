package com.danimo.inventory.stock.application.inputports;

import com.danimo.inventory.stock.domain.Stock;

import java.util.UUID;

public interface FindByIdAndLocationInputPort {
    Stock findByIdAndByLocation(UUID id, UUID locationId);
}
