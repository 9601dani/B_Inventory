package com.danimo.inventory.product.application.usecases.findall;

import com.danimo.inventory.common.application.annotations.UseCase;
import com.danimo.inventory.common.application.exceptions.EntityNotFoundException;
import com.danimo.inventory.product.application.inputadapters.FindAllProductInputPort;
import com.danimo.inventory.product.application.outputadapters.persistence.FindingAllProductOutputPort;
import com.danimo.inventory.product.domain.Product;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@UseCase
public class FindAllProductUseCase implements FindAllProductInputPort {
    private final FindingAllProductOutputPort findingAllProductOutputPort;

    @Autowired
    public FindAllProductUseCase(FindingAllProductOutputPort findingAllProductOutputPort) {
        this.findingAllProductOutputPort = findingAllProductOutputPort;
    }
    @Override
    public List<Product> findAll() {
        return this.findingAllProductOutputPort.findAllProducts();
    }
}
