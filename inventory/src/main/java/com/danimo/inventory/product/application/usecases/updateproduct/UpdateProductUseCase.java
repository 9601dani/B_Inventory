package com.danimo.inventory.product.application.usecases.updateproduct;

import com.danimo.inventory.common.application.annotations.UseCase;
import com.danimo.inventory.common.application.exceptions.EntityNotFoundException;
import com.danimo.inventory.product.application.inputadapters.UpdateProductInputPort;
import com.danimo.inventory.product.application.outputadapters.persistence.FindingProductByIdOutputPort;
import com.danimo.inventory.product.application.outputadapters.persistence.FindingProductByNameOutputPort;
import com.danimo.inventory.product.application.outputadapters.persistence.StoringProductOutputPort;
import com.danimo.inventory.product.domain.Product;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

@UseCase
public class UpdateProductUseCase implements UpdateProductInputPort {

    private final StoringProductOutputPort storingProductOutputPort;
    private final FindingProductByIdOutputPort findingProductByIdOutputPort;
    private final FindingProductByNameOutputPort findingProductByNameOutputPort;

    @Autowired
    public UpdateProductUseCase(StoringProductOutputPort storingProductOutputPort, FindingProductByIdOutputPort findingProductByIdOutputPort
                                , FindingProductByNameOutputPort findingProductByNameOutputPort){
        this.storingProductOutputPort = storingProductOutputPort;
        this.findingProductByIdOutputPort = findingProductByIdOutputPort;
        this.findingProductByNameOutputPort = findingProductByNameOutputPort;
    }
    @Override
    public Product updateProduct(UpdateProductDto dto) {
        if(dto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo");
        }

        Optional<Product> productAlready = findingProductByIdOutputPort.findProductById(dto.getId());

        if(productAlready.isEmpty()) {
            throw new EntityNotFoundException("El producto no existe");
        }

        Product updatedProduct = dto.toDomain(productAlready.get());

        storingProductOutputPort.save(updatedProduct);

        return updatedProduct;
    }
}
