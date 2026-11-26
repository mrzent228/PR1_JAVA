package com.example.order.storage.internal;

import com.example.order.model.Order;
import com.example.order.model.Product;
import com.example.order.storage.OrderRepository;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class InMemoryOrderRepository implements OrderRepository {

    private final List<Order<?>> orders = new CopyOnWriteArrayList<>();

    @Override
    public void save(Order<?> order) {
        orders.add(order);
    }

    @Override
    public List<Order<?>> findAll() {
        return List.copyOf(orders);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends Product> List<Order<T>> findByType(Class<T> type) {
        return orders.stream()
                .filter(o -> type.isInstance(o.product()))
                .map(o -> (Order<T>) o)
                .toList();
    }

    @Override
    public int count() {
        return orders.size();
    }
}
