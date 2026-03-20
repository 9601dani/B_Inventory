package com.danimo.inventory.product.application.usecases.findbyid;

import com.danimo.inventory.common.application.annotations.UseCase;
import com.danimo.inventory.common.application.exceptions.EntityNotFoundException;
import com.danimo.inventory.product.application.inputadapters.FindByIdProductInputPort;
import com.danimo.inventory.product.application.outputadapters.persistence.FindingProductByIdOutputPort;
import com.danimo.inventory.product.domain.Product;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.UUID;

@UseCase
public class FindProductByIdUseCase implements FindByIdProductInputPort {

    private final FindingProductByIdOutputPort findingProductByIdOutputPort;

    @Autowired
    public FindProductByIdUseCase(FindingProductByIdOutputPort findingProductByIdOutputPort) {
        this.findingProductByIdOutputPort = findingProductByIdOutputPort;
    }

    @Override
    public Product findById(UUID id) {
        return findingProductByIdOutputPort.findProductById(id)
                .orElseThrow( () -> new EntityNotFoundException("No se encontro el producto"));
    }
}
