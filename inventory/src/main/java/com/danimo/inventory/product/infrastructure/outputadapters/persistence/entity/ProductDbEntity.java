package com.danimo.inventory.product.infrastructure.outputadapters.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "product")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ProductDbEntity {

    @Id
    @Column(columnDefinition = "CHAR(36)")
    private UUID id;
    private String name;
    private String description;
    private String unitMeasure;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
