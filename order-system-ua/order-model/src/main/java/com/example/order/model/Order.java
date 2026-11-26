package com.example.order.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public record Order<T extends Product>(UUID id, T product, int quantity, Instant createdAt) {

    public Order {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(product, "product");
        Objects.requireNonNull(createdAt, "createdAt");
        if (quantity <= 0) {
            throw new IllegalArgumentException("Кількість має бути додатною: " + quantity);
        }
    }

    public static <T extends Product> Order<T> of(T product, int quantity) {
        return new Order<>(UUID.randomUUID(), product, quantity, Instant.now());
    }

    public BigDecimal total() {
        return product.getPrice().multiply(BigDecimal.valueOf(quantity));
    }
}
