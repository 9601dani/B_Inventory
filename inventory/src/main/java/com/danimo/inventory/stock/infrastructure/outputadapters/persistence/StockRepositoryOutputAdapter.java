package com.danimo.inventory.stock.infrastructure.outputadapters.persistence;

import com.danimo.inventory.common.application.exceptions.EntityNotFoundException;
import com.danimo.inventory.common.infrastructure.annotations.PersistenceAdapter;
import com.danimo.inventory.stock.application.outputports.persistence.*;
import com.danimo.inventory.stock.domain.Stock;
import com.danimo.inventory.stock.infrastructure.outputadapters.persistence.entity.StockDbEntity;
import com.danimo.inventory.stock.infrastructure.outputadapters.persistence.entity.mapper.StockPersistenceMapper;
import com.danimo.inventory.stock.infrastructure.outputadapters.persistence.repository.StockDbEntityJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@PersistenceAdapter
public class StockRepositoryOutputAdapter implements FindingAllStockOutputPort,
        FindingByIdAndLocationOutputPort, FindingStockByLocationIdInputPort,
        StoringStockOutputPort, FindingStockByIdOutputPort {

    private final StockDbEntityJpaRepository stockDbEntityJpaRepository;
    private final StockPersistenceMapper stockPersistenceMapper;

    @Autowired
    public StockRepositoryOutputAdapter(StockDbEntityJpaRepository stockDbEntityJpaRepository, StockPersistenceMapper stockPersistenceMapper) {
        this.stockDbEntityJpaRepository = stockDbEntityJpaRepository;
        this.stockPersistenceMapper = stockPersistenceMapper;
    }


    @Override
    @Transactional(readOnly = true)
    public List<Stock> findingAllStock() {
       return stockDbEntityJpaRepository.findAll()
               .stream()
               .map(stockPersistenceMapper::toDomainEntity)
               .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Stock> findByIdAndLocation(UUID id, UUID locationId) {
        return stockDbEntityJpaRepository.findByProductIdAndLocationId(id,locationId)
                .map(stockPersistenceMapper::toDomainEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Stock> findByLocationId(UUID locationId) {
        return stockDbEntityJpaRepository.findByLocationId(locationId)
                .stream()
                .map(stockPersistenceMapper::toDomainEntity)
                .toList();
    }

    @Override
    @Transactional(propagation = Propagation.MANDATORY)
    public Stock save(Stock stock) {
        StockDbEntity stockDbEntity = stockPersistenceMapper.toDbEntity(stock);

        StockDbEntity saved = stockDbEntityJpaRepository.save(stockDbEntity);

        return stockPersistenceMapper.toDomainEntity(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Stock> findById(UUID id) {
        return stockDbEntityJpaRepository.findById(id)
                .map(stockPersistenceMapper::toDomainEntity);
    }
}
