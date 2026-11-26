package com.example.order.processing;

import com.example.order.model.Order;
import com.example.order.model.Product;

import java.math.BigDecimal;
import java.util.function.Predicate;

public final class OrderFilters {

    private OrderFilters() {
    }

    public static Predicate<Order<?>> ofType(Class<? extends Product> type) {
        return order -> type.isInstance(order.product());
    }

    public static Predicate<Order<?>> totalAtLeast(BigDecimal min) {
        return order -> order.total().compareTo(min) >= 0;
    }
}
