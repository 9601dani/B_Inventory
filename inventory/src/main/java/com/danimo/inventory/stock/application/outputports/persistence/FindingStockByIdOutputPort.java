package com.danimo.inventory.stock.application.outputports.persistence;

import com.danimo.inventory.stock.domain.Stock;

import java.util.Optional;
import java.util.UUID;

public interface FindingStockByIdOutputPort {
    Optional<Stock> findById(UUID id);
}
