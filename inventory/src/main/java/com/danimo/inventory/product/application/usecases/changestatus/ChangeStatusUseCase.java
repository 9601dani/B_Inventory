package com.danimo.inventory.product.application.usecases.changestatus;

import com.danimo.inventory.common.application.annotations.UseCase;
import com.danimo.inventory.common.application.exceptions.EntityNotFoundException;
import com.danimo.inventory.product.application.inputadapters.ChangeStatusProductoInputPort;
import com.danimo.inventory.product.application.outputadapters.persistence.FindingProductByIdOutputPort;
import com.danimo.inventory.product.application.outputadapters.persistence.StoringProductOutputPort;
import com.danimo.inventory.product.domain.Product;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;
import java.util.UUID;

@UseCase
public class ChangeStatusUseCase implements ChangeStatusProductoInputPort {

    private final FindingProductByIdOutputPort findingProductByIdOutputPort;
    private final StoringProductOutputPort storingProductOutputPort;

    @Autowired
    public ChangeStatusUseCase(FindingProductByIdOutputPort findingProductByIdOutputPort,
                               StoringProductOutputPort storingProductOutputPort) {
        this.findingProductByIdOutputPort = findingProductByIdOutputPort;
        this.storingProductOutputPort = storingProductOutputPort;

    }
    @Override
    public Product changeStatus(UUID id, boolean status) {
        Optional<Product> oldProduct = findingProductByIdOutputPort.findProductById(id);

        if(oldProduct.isEmpty()) {
            throw new EntityNotFoundException("El producto no existe");
        }

        Product product = oldProduct.get();

        Product productUpdated = new Product(status, product);

        return storingProductOutputPort.save(productUpdated);
    }
}
