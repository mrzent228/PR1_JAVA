package com.example.order.storage;

import com.example.order.storage.internal.InMemoryOrderRepository;

public final class OrderRepositories {

    private OrderRepositories() {
    }

    public static OrderRepository inMemory() {
        return new InMemoryOrderRepository();
    }
}
