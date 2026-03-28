package com.danimo.inventory.stock.infrastructure.outputadapters.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "stock")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StockDbEntity {
    @Id
    @Column(columnDefinition = "CHAR(36)")
    private UUID id;

    @Column(columnDefinition = "CHAR(36)")
    private UUID productId;

    @Column(columnDefinition = "CHAR(36)")
    private UUID locationId;

    @Column
    private int currentStock;

    @Column
    private int minimumStock;

    @Column
    private int maximumStock;

    @Column
    private int reorderPoint;

    @Column
    private LocalDateTime lastMovementAt;

    @Column(name = "created_at")
    private LocalDateTime createAt;

    @Column(name = "updated_at")
    private LocalDateTime updateAt;

}
