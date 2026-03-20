package com.danimo.inventory.product.domain;

import com.danimo.inventory.common.domain.annotations.DomainEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@DomainEntity
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    private ProductId id;
    private String name;
    private String description;
    private String unitMeasure;
    private Boolean isActive;
    private ProductCreatedAt createdAt;
    private ProductUpdateAt updatedAt;
}
