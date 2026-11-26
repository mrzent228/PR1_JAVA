package com.example.order.storage;

import com.example.order.model.Order;
import com.example.order.model.Product;

import java.util.List;

public interface OrderRepository {

    void save(Order<?> order);

    List<Order<?>> findAll();

    <T extends Product> List<Order<T>> findByType(Class<T> type);

    int count();
}
