package com.danimo.inventory.product.infrastructure.outputadapters.persistence.entity.mapper;

import com.danimo.inventory.product.domain.Product;
import com.danimo.inventory.product.domain.ProductCreatedAt;
import com.danimo.inventory.product.domain.ProductId;
import com.danimo.inventory.product.domain.ProductUpdateAt;
import com.danimo.inventory.product.infrastructure.outputadapters.persistence.entity.ProductDbEntity;
import org.springframework.stereotype.Component;

@Component
public class ProductPersistenceMapper {

    public ProductDbEntity toDbEntity(Product product) {
        if (product == null) { return null; }

        return new ProductDbEntity(
                product.getId().getId(),
                product.getName(),
                product.getDescription(),
                product.getUnitMeasure(),
                product.getIsActive(),
                product.getCreatedAt().getCreatedAt(),
                product.getUpdatedAt().getUpdateAt()
        );
    }

    public Product toDomain(ProductDbEntity dbEntity){
        if (dbEntity == null) { return null; }
        return new Product(
                ProductId.fromUuid(dbEntity.getId()),
                dbEntity.getName(),
                dbEntity.getDescription(),
                dbEntity.getUnitMeasure(),
                dbEntity.isActive(),
                ProductCreatedAt.fromLocalDateTime(dbEntity.getCreatedAt()),
                ProductUpdateAt.fromLocalDateTime(dbEntity.getUpdatedAt())
        );
    }
}
