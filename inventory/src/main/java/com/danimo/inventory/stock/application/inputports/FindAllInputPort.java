package com.danimo.inventory.stock.application.inputports;

import com.danimo.inventory.stock.domain.Stock;

import java.util.List;

public interface FindAllInputPort {
    List<Stock> findAll();
}
