package com.example.order.model;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@ToString(callSuper = true)
public final class Electronics extends Product {
    private final String brand;
    private final int warrantyMonths;

    @Builder
    private Electronics(UUID id, String name, BigDecimal price, String brand, int warrantyMonths) {
        super(id, name, price);
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }
}
