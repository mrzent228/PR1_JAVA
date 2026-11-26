package com.example.order.model;

import lombok.Getter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

@Getter
@ToString
public abstract class Product {
    private final UUID id;
    private final String name;
    private final BigDecimal price;

    protected Product(UUID id, String name, BigDecimal price) {
        this.id = Objects.requireNonNull(id, "id");
        this.name = Objects.requireNonNull(name, "name");
        this.price = Objects.requireNonNull(price, "price");
    }
}
