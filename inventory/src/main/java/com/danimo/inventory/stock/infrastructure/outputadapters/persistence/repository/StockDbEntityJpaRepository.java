package com.danimo.inventory.stock.infrastructure.outputadapters.persistence.repository;

import com.danimo.inventory.stock.infrastructure.outputadapters.persistence.entity.StockDbEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
@Repository
public interface StockDbEntityJpaRepository extends JpaRepository<StockDbEntity, UUID> {
    Optional<StockDbEntity> findByProductIdAndLocationId(UUID id, UUID locationId);
    List<StockDbEntity> findByLocationId(UUID locationId);
}
