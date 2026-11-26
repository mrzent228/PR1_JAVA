package com.example.order.threads;

import com.example.order.model.Order;
import com.example.order.model.Product;
import com.example.order.processing.OrderProcessor;
import com.example.order.processing.internal.ProcessingMetrics;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class OrderDispatcher implements AutoCloseable {

    private final ExecutorService executor;

    public OrderDispatcher(int threads) {
        AtomicInteger counter = new AtomicInteger();

        ThreadFactory factory = task -> new Thread(task, "order-worker-" + counter.incrementAndGet());
        this.executor = Executors.newFixedThreadPool(threads, factory);
    }

    public <T extends Product> CompletableFuture<Order<T>> submit(OrderProcessor<T> processor, Order<?> order) {
        return CompletableFuture.supplyAsync(() -> processor.process(order), executor);
    }

    public <T extends Product> List<CompletableFuture<Order<T>>> submitAll(
            OrderProcessor<T> processor, Collection<? extends Order<?>> orders) {
        return orders.stream()
                .map(order -> submit(processor, order))
                .toList();
    }

    public static <R> List<R> awaitAll(List<CompletableFuture<R>> futures) {
        return futures.stream().map(CompletableFuture::join).toList();
    }

    public int totalProcessed() {
        return ProcessingMetrics.processed();
    }

    @Override
    public void close() {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(30, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
