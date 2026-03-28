package com.danimo.inventory.stock.application.outputports.persistence;

import com.danimo.inventory.stock.domain.Stock;

import java.util.List;

public interface FindingAllStockOutputPort {
    List<Stock> findingAllStock();
}
