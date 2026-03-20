package com.danimo.inventory.product.application.usecases.createproduct;

import com.danimo.inventory.common.application.annotations.UseCase;
import com.danimo.inventory.common.application.exceptions.EntityAlreadyExistException;
import com.danimo.inventory.product.application.inputadapters.CreatingProductInputPort;
import com.danimo.inventory.product.application.outputadapters.persistence.FindingProductByNameOutputPort;
import com.danimo.inventory.product.application.outputadapters.persistence.StoringProductOutputPort;
import com.danimo.inventory.product.domain.Product;
import org.springframework.beans.factory.annotation.Autowired;

@UseCase
public class CreateProductUseCase implements CreatingProductInputPort {

    private final FindingProductByNameOutputPort findingProductByNameOutputPort;
    private final StoringProductOutputPort storingProductOutputPort;

    @Autowired
    public CreateProductUseCase(FindingProductByNameOutputPort findingProductByNameOutputPort
    , StoringProductOutputPort storingProductOutputPort) {
        this.findingProductByNameOutputPort = findingProductByNameOutputPort;
        this.storingProductOutputPort = storingProductOutputPort;
    }

    @Override
    public Product createProduct(CreateProductDto dto) {

        if(findingProductByNameOutputPort.findProductByName(dto.getName()).isPresent()) {
            throw new EntityAlreadyExistException("El producto "+dto.getName()+" ya existe");
        }

        Product newProduct = dto.toDomain();
        return storingProductOutputPort.save(newProduct);
    }
}
