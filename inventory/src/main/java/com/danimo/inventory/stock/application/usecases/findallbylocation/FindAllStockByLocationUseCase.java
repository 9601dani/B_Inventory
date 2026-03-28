package com.danimo.inventory.stock.application.usecases.findallbylocation;

import com.danimo.inventory.common.application.annotations.UseCase;
import com.danimo.inventory.stock.application.inputports.FindAllByLocationIdInputPort;
import com.danimo.inventory.stock.application.outputports.persistence.FindingStockByLocationIdInputPort;
import com.danimo.inventory.stock.domain.Stock;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.UUID;

@UseCase
public class FindAllStockByLocationUseCase implements FindAllByLocationIdInputPort {

    private final FindingStockByLocationIdInputPort findingStockByLocationIdInputPort;

    @Autowired
    public FindAllStockByLocationUseCase(FindingStockByLocationIdInputPort findingStockByLocationIdInputPort) {
        this.findingStockByLocationIdInputPort = findingStockByLocationIdInputPort;
    }


    @Override
    public List<Stock> findAllByLocationId(UUID locationId) {
        return this.findingStockByLocationIdInputPort.findByLocationId(locationId).
                stream()
                .toList();
    }
}
