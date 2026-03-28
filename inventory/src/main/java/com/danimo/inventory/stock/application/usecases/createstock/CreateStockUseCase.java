package com.danimo.inventory.stock.application.usecases.createstock;

import com.danimo.inventory.common.application.annotations.UseCase;
import com.danimo.inventory.common.application.exceptions.EntityNotFoundException;
import com.danimo.inventory.product.application.outputports.persistence.FindingProductByIdOutputPort;
import com.danimo.inventory.stock.application.inputports.CreatingStockInputPort;
import com.danimo.inventory.stock.application.outputports.persistence.FindingByIdAndLocationOutputPort;
import com.danimo.inventory.stock.application.outputports.persistence.StoringStockOutputPort;
import com.danimo.inventory.stock.application.outputports.rest.ExistLocationOutputPort;
import com.danimo.inventory.stock.domain.Stock;
import org.springframework.beans.factory.annotation.Autowired;

@UseCase
public class CreateStockUseCase implements CreatingStockInputPort {

    private final FindingProductByIdOutputPort findingProductByIdOutputPort;
    private final StoringStockOutputPort storingStockOutputPort;
    private final ExistLocationOutputPort existLocationOutputPort;
    private final FindingByIdAndLocationOutputPort findingByIdAndLocationOutputPort;

    @Autowired
    public CreateStockUseCase(FindingProductByIdOutputPort findingProductByIdOutputPort, StoringStockOutputPort storingStockOutputPort,
                              ExistLocationOutputPort existLocationOutputPort, FindingByIdAndLocationOutputPort findingByIdAndLocationOutputPort) {
        this.findingProductByIdOutputPort = findingProductByIdOutputPort;
        this.storingStockOutputPort = storingStockOutputPort;
        this.existLocationOutputPort = existLocationOutputPort;
        this.findingByIdAndLocationOutputPort = findingByIdAndLocationOutputPort;
    }


    @Override
    public Stock createStock(CreateStockDto dto) {
        if(findingProductByIdOutputPort.findProductById(dto.getProductId()).isEmpty()) {
            throw new EntityNotFoundException("No se encontro el producto ");
        }

        if(!existLocationOutputPort.existLocation(dto.getLocationId())) {
            throw new EntityNotFoundException("La locacion no existe");
        }

        if(findingByIdAndLocationOutputPort.findByIdAndLocation(dto.getProductId(), dto.getLocationId()).isPresent()) {
            throw new EntityNotFoundException("Ya existe el producto en la locacion ");
        }

        Stock stock = dto.toDomain();

        return storingStockOutputPort.save(stock);
    }
}
