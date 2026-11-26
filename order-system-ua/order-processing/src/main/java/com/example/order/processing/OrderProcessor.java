package com.example.order.processing;

import com.example.order.model.Order;
import com.example.order.model.Product;
import com.example.order.model.exception.InvalidProductTypeException;
import com.example.order.processing.internal.ProcessingMetrics;
import com.example.order.storage.OrderRepository;

import java.util.Objects;

public class OrderProcessor<T extends Product> {

    private final Class<T> productType;
    private final OrderRepository repository;

    public OrderProcessor(Class<T> productType, OrderRepository repository) {
        this.productType = Objects.requireNonNull(productType, "productType");
        this.repository = Objects.requireNonNull(repository, "repository");
    }

    public Order<T> process(Order<?> order) {
        T product = checkType(order.product());
        Order<T> typed = new Order<>(order.id(), product, order.quantity(), order.createdAt());

        repository.save(typed);
        ProcessingMetrics.recordProcessed();

        System.out.printf("[%s] %s%n", Thread.currentThread().getName(), describe(typed));
        return typed;
    }

    public Class<T> getProductType() {
        return productType;
    }

    public static String describe(Order<?> order) {
        return String.format("Замовлення %s: %s x%d = %s",
                order.id().toString().substring(0, 8),
                order.product().getName(),
                order.quantity(),
                order.total());
    }

    private T checkType(Product product) {
        if (!productType.isInstance(product)) {
            throw new InvalidProductTypeException(productType, product.getClass());
        }
        return productType.cast(product);
    }
}
