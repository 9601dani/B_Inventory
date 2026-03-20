package com.danimo.inventory.product.infrastructure.outputadapters.persistence.repository;

import com.danimo.inventory.product.infrastructure.outputadapters.persistence.entity.ProductDbEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ProductDbEntityJpaRepository extends JpaRepository<ProductDbEntity, UUID> {
    Optional<ProductDbEntity> findByName(String name);
}
