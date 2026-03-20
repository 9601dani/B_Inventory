package com.danimo.inventory.product.infrastructure.outputadapters.persistence;

import com.danimo.inventory.common.infrastructure.annotations.PersistenceAdapter;
import com.danimo.inventory.product.application.outputadapters.persistence.FindingAllProductOutputPort;
import com.danimo.inventory.product.application.outputadapters.persistence.FindingProductByIdOutputPort;
import com.danimo.inventory.product.application.outputadapters.persistence.FindingProductByNameOutputPort;
import com.danimo.inventory.product.application.outputadapters.persistence.StoringProductOutputPort;
import com.danimo.inventory.product.domain.Product;
import com.danimo.inventory.product.infrastructure.outputadapters.persistence.entity.ProductDbEntity;
import com.danimo.inventory.product.infrastructure.outputadapters.persistence.entity.mapper.ProductPersistenceMapper;
import com.danimo.inventory.product.infrastructure.outputadapters.persistence.repository.ProductDbEntityJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@PersistenceAdapter
public class ProductRepositoryOutputAdapter implements FindingAllProductOutputPort, FindingProductByIdOutputPort, FindingProductByNameOutputPort, StoringProductOutputPort {

    private final ProductDbEntityJpaRepository productDbEntityJpaRepository;
    private final ProductPersistenceMapper productPersistenceMapper;

    @Autowired
    public ProductRepositoryOutputAdapter(ProductDbEntityJpaRepository productDbEntityJpaRepository, ProductPersistenceMapper productPersistenceMapper) {
        this.productDbEntityJpaRepository = productDbEntityJpaRepository;
        this.productPersistenceMapper = productPersistenceMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> findAllProducts() {
       return productDbEntityJpaRepository.findAll()
               .stream()
               .map(productPersistenceMapper::toDomain)
               .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Product> findProductById(UUID id) {
        return productDbEntityJpaRepository.findById(id)
                .map(productPersistenceMapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Product> findProductByName(String name) {
        return productDbEntityJpaRepository.findByName(name)
                .map(productPersistenceMapper::toDomain);
    }

    @Override
    @Transactional(propagation = Propagation.MANDATORY)
    public Product save(Product product) {

        ProductDbEntity productDbEntity = productPersistenceMapper.toDbEntity(product);

        ProductDbEntity productSaved = productDbEntityJpaRepository.save(productDbEntity);
        return productPersistenceMapper.toDomain(productSaved);
    }
}
