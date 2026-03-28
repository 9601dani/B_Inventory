package com.danimo.inventory.stock.application.usecases.findbyid;

import com.danimo.inventory.common.application.annotations.UseCase;
import com.danimo.inventory.common.application.exceptions.EntityNotFoundException;
import com.danimo.inventory.stock.application.inputports.FindStockByIdInputPort;
import com.danimo.inventory.stock.application.outputports.persistence.FindingStockByIdOutputPort;
import com.danimo.inventory.stock.domain.Stock;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.UUID;

@UseCase
public class FindStockByIdUseCase implements FindStockByIdInputPort {

    private final FindingStockByIdOutputPort findingStockByIdOutputPort;

    @Autowired
    public FindStockByIdUseCase(FindingStockByIdOutputPort findingStockByIdOutputPort) {
        this.findingStockByIdOutputPort = findingStockByIdOutputPort;
    }


    @Override
    public Stock findStockById(UUID id) {
        return this.findingStockByIdOutputPort.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("No se encontro el Stock"));
    }
}
