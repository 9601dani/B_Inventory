package com.danimo.inventory.stock.application.outputports.persistence;

import com.danimo.inventory.stock.domain.Stock;

public interface StoringStockOutputPort {
    Stock save(Stock stock);
}
