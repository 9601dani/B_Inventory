package com.danimo.inventory.stock.application.usecases.findall;

import com.danimo.inventory.common.application.annotations.UseCase;
import com.danimo.inventory.stock.application.inputports.FindAllInputPort;
import com.danimo.inventory.stock.application.outputports.persistence.FindingAllStockOutputPort;
import com.danimo.inventory.stock.domain.Stock;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@UseCase
public class FindAllStockUseCase implements FindAllInputPort {

    private final FindingAllStockOutputPort findingAllStockOutputPort;

    @Autowired
    public FindAllStockUseCase(FindingAllStockOutputPort findingAllStockOutputPort) {
        this.findingAllStockOutputPort = findingAllStockOutputPort;
    }

    @Override
    public List<Stock> findAll() {
        return this.findingAllStockOutputPort.findingAllStock();
    }
}
