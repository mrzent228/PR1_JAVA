package com.example.order.model;

import com.github.javafaker.Faker;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.function.Supplier;
import java.util.stream.Stream;

public final class ProductFactory {

    private static final Faker FAKER = new Faker(Locale.ENGLISH);

    private ProductFactory() {
    }

    public static synchronized Electronics randomElectronics() {
        return Electronics.builder()
                .id(UUID.randomUUID())
                .name(FAKER.commerce().productName())
                .price(randomPrice(50, 2000))
                .brand(FAKER.company().name())
                .warrantyMonths(FAKER.number().numberBetween(6, 37))
                .build();
    }

    public static synchronized Clothing randomClothing() {
        return Clothing.builder()
                .id(UUID.randomUUID())
                .name(FAKER.commerce().productName())
                .price(randomPrice(10, 300))
                .size(FAKER.options().option("XS", "S", "M", "L", "XL"))
                .material(FAKER.commerce().material())
                .build();
    }

    public static <T extends Product> List<T> generate(int count, Supplier<T> supplier) {
        return Stream.generate(supplier).limit(count).toList();
    }

    private static BigDecimal randomPrice(int min, int max) {
        return BigDecimal.valueOf(FAKER.number().randomDouble(2, min, max))
                .setScale(2, RoundingMode.HALF_UP);
    }
}
