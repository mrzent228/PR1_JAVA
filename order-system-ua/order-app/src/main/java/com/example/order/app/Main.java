package com.example.order.app;

import com.example.order.model.Clothing;
import com.example.order.model.Electronics;
import com.example.order.model.Order;
import com.example.order.model.ProductFactory;
import com.example.order.model.exception.InvalidProductTypeException;
import com.example.order.processing.OrderFilters;
import com.example.order.processing.OrderProcessor;
import com.example.order.storage.OrderRepositories;
import com.example.order.storage.OrderRepository;
import com.example.order.threads.OrderDispatcher;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ThreadLocalRandom;

public class Main {

    public static void main(String[] args) {
        OrderRepository repository = OrderRepositories.inMemory();

        OrderProcessor<Electronics> electronicsProcessor = new OrderProcessor<>(Electronics.class, repository);
        OrderProcessor<Clothing> clothingProcessor = new OrderProcessor<>(Clothing.class, repository);

        List<Order<?>> incoming = new ArrayList<>();
        ProductFactory.generate(6, ProductFactory::randomElectronics).stream()
                .map(p -> Order.of(p, randomQty()))
                .forEach(incoming::add);
        ProductFactory.generate(6, ProductFactory::randomClothing).stream()
                .map(p -> Order.of(p, randomQty()))
                .forEach(incoming::add);
        Collections.shuffle(incoming);

        List<Order<?>> electronicsOrders = incoming.stream()
                .filter(OrderFilters.ofType(Electronics.class)).toList();
        List<Order<?>> clothingOrders = incoming.stream()
                .filter(OrderFilters.ofType(Clothing.class)).toList();

        System.out.println("=== Вхідні замовлення ===");
        incoming.stream().map(OrderProcessor::describe).forEach(System.out::println);

        System.out.println("\n=== Паралельна обробка ===");
        try (OrderDispatcher dispatcher = new OrderDispatcher(4)) {
            var electronicsFutures = dispatcher.submitAll(electronicsProcessor, electronicsOrders);
            var clothingFutures = dispatcher.submitAll(clothingProcessor, clothingOrders);

            OrderDispatcher.awaitAll(electronicsFutures);
            OrderDispatcher.awaitAll(clothingFutures);

            System.out.println("\n=== Демонстрація помилки типу (generics) ===");
            try {
                electronicsProcessor.process(clothingOrders.get(0));
            } catch (InvalidProductTypeException e) {
                System.out.println("Прямий виклик      -> " + e.getMessage());
            }
            try {
                dispatcher.submit(electronicsProcessor, clothingOrders.get(0)).join();
            } catch (CompletionException e) {
                System.out.println("Асинхронний виклик -> " + e.getCause().getMessage());
            }

            System.out.println("\nОброблено диспетчером: " + dispatcher.totalProcessed());
        }

        System.out.println("\n=== Підсумок зі сховища ===");
        System.out.println("Усього замовлень:    " + repository.count());
        System.out.println("Замовлень електроніки: " + repository.findByType(Electronics.class).size());
        System.out.println("Замовлень одягу:     " + repository.findByType(Clothing.class).size());
        BigDecimal revenue = repository.findAll().stream()
                .map(Order::total)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("Загальна сума:       " + revenue);
    }

    private static int randomQty() {
        return ThreadLocalRandom.current().nextInt(1, 6);
    }
}
