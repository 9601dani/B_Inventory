package com.danimo.inventory.stock.application.inputports;

import com.danimo.inventory.stock.domain.Stock;

import java.util.List;
import java.util.UUID;

public interface FindAllByLocationIdInputPort {
    List<Stock> findAllByLocationId(UUID locationId);
}
