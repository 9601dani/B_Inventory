package com.danimo.inventory.stock.application.usecases.findbyidandlocation;

import com.danimo.inventory.common.application.annotations.UseCase;
import com.danimo.inventory.common.application.exceptions.EntityNotFoundException;
import com.danimo.inventory.stock.application.inputports.FindByIdAndLocationInputPort;
import com.danimo.inventory.stock.application.outputports.persistence.FindingByIdAndLocationOutputPort;
import com.danimo.inventory.stock.domain.Stock;

import java.util.UUID;

@UseCase
public class FindAllStockByIdAndLocationUseCase implements FindByIdAndLocationInputPort {

    private final FindingByIdAndLocationOutputPort findingByIdAndLocationOutputPort;

    public FindAllStockByIdAndLocationUseCase(FindingByIdAndLocationOutputPort findingByIdAndLocationOutputPort) {
        this.findingByIdAndLocationOutputPort = findingByIdAndLocationOutputPort;
    }

    @Override
    public Stock findByIdAndByLocation(UUID id, UUID locationId) {
        return this.findingByIdAndLocationOutputPort.findByIdAndLocation(id,locationId)
                .orElseThrow(() -> new EntityNotFoundException("Producto no encontrado"));
    }
}
