package com.danimo.inventory.stock.application.outputports.persistence;

import com.danimo.inventory.stock.domain.Stock;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FindingStockByLocationIdInputPort {
    List<Stock> findByLocationId(UUID locationId);
}
