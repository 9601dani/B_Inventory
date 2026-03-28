package com.danimo.inventory.stock.application.inputports;

import com.danimo.inventory.stock.application.usecases.createstock.CreateStockDto;
import com.danimo.inventory.stock.domain.Stock;

public interface CreatingStockInputPort {
    Stock createStock(CreateStockDto dto);

}
