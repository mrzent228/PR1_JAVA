package com.example.order.processing.internal;

import java.util.concurrent.atomic.AtomicInteger;

public final class ProcessingMetrics {

    private static final AtomicInteger PROCESSED = new AtomicInteger();

    private ProcessingMetrics() {
    }

    public static void recordProcessed() {
        PROCESSED.incrementAndGet();
    }

    public static int processed() {
        return PROCESSED.get();
    }
}
